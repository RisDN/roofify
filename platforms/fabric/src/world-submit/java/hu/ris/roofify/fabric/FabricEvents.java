package hu.ris.roofify.fabric;

import hu.ris.roofify.client.SubmittedRoofLabels;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;

final class FabricEvents {
    static void register() {
        LegacyKeys.register();
        WorldRenderEvents.END_EXTRACTION.register(context -> LabelSnapshot.extract(context.worldState()));
        WorldRenderEvents.BEFORE_ENTITIES.register(context -> {
            var state = context.worldState();
            var camera = state.cameraRenderState;
            SubmittedRoofLabels.draw(context.matrices(), camera.pos, camera.orientation, context.commandQueue(), LabelSnapshot.get(state));
        });
    }
}
