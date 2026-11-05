# Roofify

Roofify shows what lies under the Nether roof. Each bedrock block at Y 127 gets a label when you stand nearby at Y 125 or higher. Install it on your client. Other players and the server do not need the mod.

![Roofify showing bedrock columns in the Nether](https://cdn.modrinth.com/data/cached_images/947309e012126629801d1d8992bd6adeadf15f09.png)

## Installation

Open the [latest GitHub Release](https://github.com/RisDN/roofify/releases/latest). Choose the JAR for your **exact Minecraft Java Edition version** and loader, then put it in your instance's `mods` folder.

| Loader | File ending | Required dependency |
| --- | --- | --- |
| Fabric | `-fabric-quilt.jar` | Fabric API for your Minecraft version |
| Quilt | `-fabric-quilt.jar` | Fabric API for your Minecraft version |
| NeoForge | `-neoforge.jar` | NeoForge for your Minecraft version |

For example, Quilt on Minecraft 26.3 uses `roofify-2.0.0-mc26.3-fabric-quilt.jar`. Use Fabric Loader 0.19.5 or Quilt Loader 0.30.2 with the matching Fabric API. Quilt loads the same JAR through its Fabric compatibility support. The release covers every stable Java Edition version from 1.21 through 26.3, including patch releases. Use Java 21 for 1.21.x and Java 25 for 26.x.

NeoForge published only beta builds for Minecraft 1.21.2, 1.21.6, 1.21.7, 1.21.9, 26.1, and 26.1.1. The [NeoForge version list](platforms/neoforge/versions.properties) gives the build for each target.

## Controls and settings

Press **B** to toggle the overlay and **N** to switch modes. Rebind either key under **Options → Controls → Key Binds → Roofify**.

| Mode | What each label shows |
| --- | --- |
| Checkmarks | A green ✔ for each non-bedrock block and a red ✖ for bedrock, read left to right from top to bottom. |
| Count Bedrocks | The total number of bedrock blocks in the column. |
| Count Bedrocks Break | The number of consecutive bedrock blocks before the first gap. |

By default, labels describe layers Y 126 through Y 123. Turn on **Include Roof Level** to start at Y 127. Adjust the horizontal and vertical radii in the settings screen. Open it through **Mod Menu** on Fabric or Quilt, or through **Mods → Roofify → Config** on NeoForge. Settings persist in `config/roofify.yaml`, including settings created by Roofify 1.x.

![Roofify settings](docs/roofify_modmenu.png)

## Building

Install JDK 21 and JDK 25. From the repository root, run:

```sh
./gradlew build                                  # both loader JARs for the latest supported release + common tests
./gradlew build "-Pminecraft=1.21.8"             # both loader JARs for a specific release
./gradlew -p platforms/fabric "-Pminecraft=26.3" build
./gradlew -p platforms/neoforge "-Pminecraft=26.3" build
```

On Windows, use `gradlew.bat`. Production JARs are in `platforms/<platform>/build/<minecraft>/libs/`. The version list lives in `gradle/minecraft-versions.txt`. Each loader project pins dependencies in its `versions.properties`. Both compile the same scanner, configuration, settings screen, and label renderer from `common/`.

GitHub Actions builds both loader targets for every listed version and checks each JAR's contents. To publish, update `mod_version` and the release notes, then run **Build Roofify** on `main` with **Publish every verified JAR in one GitHub Release** enabled.

## Multiplayer and credits

Check the server's rules before using Roofify in multiplayer. Some servers restrict bedrock-finding overlays.

The billboard renderer is adapted from **dark-lion-jp**'s [Light Level 2025](https://modrinth.com/mod/light-level-2025). Contributions are welcome through [issues](https://github.com/RisDN/roofify/issues) and [pull requests](https://github.com/RisDN/roofify/pulls).

[MIT License](LICENSE)
