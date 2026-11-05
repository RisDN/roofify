package hu.ris.roofify.fabric.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import hu.ris.roofify.client.SubmittedRoofLabels;
import hu.ris.roofify.fabric.LabelSnapshot;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.state.LevelRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
abstract class LevelRendererMixin {
    @Inject(method = "extractVisibleEntities", at = @At("HEAD"))
    private void roofify$extract(Camera camera, Frustum frustum, DeltaTracker ticks, LevelRenderState state, CallbackInfo ci) {
        LabelSnapshot.extract(state);
    }

    @Inject(method = "submitEntities", at = @At("HEAD"))
    private void roofify$submit(PoseStack poses, LevelRenderState state, SubmitNodeCollector nodes, CallbackInfo ci) {
        var camera = state.cameraRenderState;
        SubmittedRoofLabels.draw(poses, camera.pos, camera.orientation, nodes, LabelSnapshot.get(state));
    }
}
