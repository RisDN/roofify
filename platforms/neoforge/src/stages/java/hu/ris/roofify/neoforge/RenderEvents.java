package hu.ris.roofify.neoforge;

import hu.ris.roofify.client.BufferedRoofLabels;
import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

final class RenderEvents {
    static void register(IEventBus bus) {
        bus.addListener(RenderEvents::render);
    }

    private static void render(RenderLevelStageEvent event) {
        if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_ENTITIES) {
            var camera = event.getCamera();
            BufferedRoofLabels.draw(event.getPoseStack(), camera.getPosition(), camera.rotation(),
                    Minecraft.getInstance().renderBuffers().bufferSource());
        }
    }
}
