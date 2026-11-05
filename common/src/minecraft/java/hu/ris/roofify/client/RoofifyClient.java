package hu.ris.roofify.client;

import com.mojang.blaze3d.platform.InputConstants;
import hu.ris.roofify.RoofConfig;
import hu.ris.roofify.RoofLabel;
import hu.ris.roofify.RoofScanner;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

import java.nio.file.Path;
import java.util.List;

public final class RoofifyClient {
    public static final KeyMapping TOGGLE = RoofKeys.create("key.roofify.toggle_roofify", InputConstants.KEY_B);
    public static final KeyMapping MODE = RoofKeys.create("key.roofify.cycle_render_mode", InputConstants.KEY_N);

    private static RoofConfig config;
    private static ClientLevel cachedLevel;
    private static int cachedRevision;
    private static int framesRemaining;
    private static List<RoofLabel> cachedLabels = List.of();

    private RoofifyClient() {}

    public static void init(Path configDirectory) {
        config = RoofConfig.load(configDirectory);
        clearCache();
    }

    static RoofConfig config() {
        return config;
    }

    public static void tick() {
        Minecraft client = Minecraft.getInstance();
        if (cachedLevel != null && client.level != cachedLevel) clearCache();
        while (TOGGLE.consumeClick()) {
            config.toggleEnabled();
            RoofGui.message(Component.translatable(config.enabled() ? "roofify.keybind.enabled" : "roofify.keybind.disabled"));
        }
        while (MODE.consumeClick()) {
            config.cycleMode();
            RoofGui.message(Component.translatable("roofify.render_mode.switched", modeName()));
        }
    }

    static Component modeName() {
        return Component.translatable("roofify.render_mode." + config.mode().id());
    }

    /** Called once per frame, on the client thread during world extraction. */
    public static List<RoofLabel> labels() {
        Minecraft client = Minecraft.getInstance();
        ClientLevel level = client.level;
        if (config == null || !config.enabled() || level == null || client.player == null
                || !Level.NETHER.equals(level.dimension()) || client.player.getY() < 125) {
            clearCache();
            return cachedLabels;
        }
        BlockPos player = client.player.blockPosition();
        if (Math.abs(player.getY() - RoofScanner.ROOF_Y) > config.verticalRadius()) {
            clearCache();
            return cachedLabels;
        }
        if (level != cachedLevel || config.revision() != cachedRevision || framesRemaining == 0) {
            var pos = new BlockPos.MutableBlockPos();
            cachedLabels = RoofScanner.scan(player.getX(), player.getY(), player.getZ(), config,
                    (x, y, z) -> level.getBlockState(pos.set(x, y, z)).getBlock() == Blocks.BEDROCK);
            cachedLevel = level;
            cachedRevision = config.revision();
            framesRemaining = config.interval();
        }
        framesRemaining--;
        return cachedLabels;
    }

    private static void clearCache() {
        cachedLevel = null;
        cachedLabels = List.of();
        framesRemaining = 0;
    }
}
