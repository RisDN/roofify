"""Verify every expected production JAR before publishing the release."""
import hashlib
import json
from pathlib import Path
import sys
import tomllib
import zipfile

ROOT = Path(__file__).resolve().parents[2]
VERSIONS = (ROOT / "gradle/minecraft-versions.txt").read_text().splitlines()
VERSION = next(line.split("=", 1)[1] for line in (ROOT / "gradle.properties").read_text().splitlines()
               if line.startswith("mod_version="))


def verify(jar, minecraft, platform):
    def require(condition, detail):
        if not condition:
            raise ValueError(f"{jar.name}: {detail}")

    with zipfile.ZipFile(jar) as archive:
        require(archive.testzip() is None, "invalid ZIP")
        names = set(archive.namelist())
        required = {"LICENSE-roofify", "assets/roofify/roofify_icon.png", "assets/roofify/lang/en_us.json",
                    "hu/ris/roofify/RoofScanner.class", "hu/ris/roofify/client/RoofifyClient.class"}
        require(required <= names, f"missing {required - names}")
        require(not any(p.startswith("net/minecraft/") for p in names), "bundled Minecraft classes")
        major = int.from_bytes(archive.read("hu/ris/roofify/RoofScanner.class")[6:8], "big")
        require(major == (65 if minecraft.startswith("1.21") else 69), f"unexpected class version {major}")
        if platform == "fabric-quilt":
            meta = json.loads(archive.read("fabric.mod.json"))
            require(meta["id"] == "roofify" and meta["version"] == VERSION, "wrong Fabric mod or version")
            require(meta["environment"] == "client", "wrong environment")
            require(meta["depends"]["minecraft"] == f"={minecraft}", "wrong Minecraft dependency")
            for entrypoint in meta["entrypoints"]["client"] + meta["entrypoints"]["modmenu"]:
                require(entrypoint.replace(".", "/") + ".class" in names, f"missing {entrypoint}")
            for mixin in meta.get("mixins", []):
                require(mixin in names, f"missing {mixin}")
        else:
            meta = tomllib.loads(archive.read("META-INF/neoforge.mods.toml").decode())
            require(meta["mods"][0]["modId"] == "roofify" and meta["mods"][0]["version"] == VERSION,
                    "wrong NeoForge mod or version")
            deps = {dep["modId"]: dep for dep in meta["dependencies"]["roofify"]}
            require(deps["minecraft"]["versionRange"] == f"[{minecraft}]", "wrong Minecraft dependency")
            require("hu/ris/roofify/neoforge/RoofifyNeoForge.class" in names, "missing NeoForge entrypoint")


def main(directory):
    expected = {f"roofify-{VERSION}-mc{mc}-{platform}.jar": (mc, platform)
                for mc in VERSIONS for platform in ("fabric-quilt", "neoforge")}
    actual = {jar.name for jar in directory.glob("*.jar")}
    if actual != expected.keys():
        sys.exit(f"Missing JARs: {expected.keys() - actual}; unexpected JARs: {actual - expected.keys()}")
    checksums = []
    for name, target in sorted(expected.items()):
        jar = directory / name
        verify(jar, *target)
        checksums.append(f"{hashlib.sha256(jar.read_bytes()).hexdigest()}  {name}\n")
    (directory / "SHA256SUMS").write_text("".join(checksums), encoding="ascii", newline="\n")
    print(f"Verified {len(expected)} JARs across {len(VERSIONS)} Minecraft releases.")


if __name__ == "__main__":
    main(Path(sys.argv[1]))
