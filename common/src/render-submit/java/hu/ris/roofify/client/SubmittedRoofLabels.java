package hu.ris.roofify.client;

import com.mojang.blaze3d.vertex.PoseStack;
import hu.ris.roofify.RoofLabel;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;

import java.util.List;

public final class SubmittedRoofLabels {
    public static void draw(PoseStack poses, Vec3 camera, Quaternionf rotation, OrderedSubmitNodeCollector collector,
                            List<RoofLabel> labels) {
        RoofLabels.draw(poses, camera, rotation, labels, (font, text, x, y) ->
                collector.submitText(poses, x, y, text, true, Font.DisplayMode.NORMAL,
                        RoofLabels.FULL_BRIGHT, RoofLabels.GREEN, 0, 0));
    }

    private SubmittedRoofLabels() {}
}
