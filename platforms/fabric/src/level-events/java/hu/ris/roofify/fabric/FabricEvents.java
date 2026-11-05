package hu.ris.roofify.fabric;

import hu.ris.roofify.client.RoofifyClient;
import hu.ris.roofify.client.SubmittedRoofLabels;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;

final class FabricEvents {
    static void register() {
        KeyMappingHelper.registerKeyMapping(RoofifyClient.TOGGLE);
        KeyMappingHelper.registerKeyMapping(RoofifyClient.MODE);
        LevelRenderEvents.END_EXTRACTION.register(context -> LabelSnapshot.extract(context.levelState()));
        LevelRenderEvents.COLLECT_SUBMITS.register(context -> {
            var state = context.levelState();
            var camera = state.cameraRenderState;
            SubmittedRoofLabels.draw(context.poseStack(), camera.pos, camera.orientation, context.submitNodeCollector(), LabelSnapshot.get(state));
        });
    }
}
