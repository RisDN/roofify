package hu.ris.roofify.fabric;

import hu.ris.roofify.client.BufferedRoofLabels;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;

final class FabricEvents {
    static void register() {
        LegacyKeys.register();
        WorldRenderEvents.AFTER_ENTITIES.register(context -> {
            var camera = context.camera();
            BufferedRoofLabels.draw(context.matrixStack(), camera.getPosition(), camera.rotation(), context.consumers());
        });
    }
}
