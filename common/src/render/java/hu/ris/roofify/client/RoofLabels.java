package hu.ris.roofify.client;

import com.mojang.blaze3d.vertex.PoseStack;
import hu.ris.roofify.RoofLabel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.StringDecomposer;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

import java.util.List;

/** Camera-facing roof labels, adapted from dark-lion-jp's Light Level 2025. */
final class RoofLabels {
    static final int GREEN = 0xff00ff00;
    static final int FULL_BRIGHT = 0x00f000f0;

    interface TextDrawer {
        void draw(Font font, FormattedCharSequence text, float x, float y);
    }

    static void draw(PoseStack poses, Vec3 camera, Quaternionf rotation, List<RoofLabel> labels, TextDrawer drawer) {
        if (labels.isEmpty()) return;
        Font font = Minecraft.getInstance().font;
        Matrix4f billboard = new Matrix4f().rotation(rotation);
        for (RoofLabel label : labels) {
            poses.pushPose();
            poses.translate(label.x() + 0.5 - camera.x, 128.1 - camera.y, label.z() + 0.5 - camera.z);
            poses.mulPose(billboard);
            poses.scale(label.scale(), -label.scale(), label.scale());
            FormattedCharSequence text = sink -> StringDecomposer.iterateFormatted(label.text(), Style.EMPTY, sink);
            drawer.draw(font, text, -font.width(text) / 2f, -font.lineHeight / 2f);
            poses.popPose();
        }
    }

    private RoofLabels() {}
}
