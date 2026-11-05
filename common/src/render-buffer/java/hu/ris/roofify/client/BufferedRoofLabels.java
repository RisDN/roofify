package hu.ris.roofify.client;

import com.mojang.blaze3d.vertex.PoseStack;
import hu.ris.roofify.RoofLabel;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;

import java.util.List;

public final class BufferedRoofLabels {
    public static void draw(PoseStack poses, Vec3 camera, Quaternionf rotation, MultiBufferSource buffers) {
        draw(poses, camera, rotation, buffers, RoofifyClient.labels());
    }

    public static void draw(PoseStack poses, Vec3 camera, Quaternionf rotation, MultiBufferSource buffers,
                            List<RoofLabel> labels) {
        RoofLabels.draw(poses, camera, rotation, labels, (font, text, x, y) ->
                font.drawInBatch(text, x, y, RoofLabels.GREEN, true, poses.last().pose(), buffers,
                        Font.DisplayMode.NORMAL, 0, RoofLabels.FULL_BRIGHT));
    }

    private BufferedRoofLabels() {}
}
