package hu.ris.roofify.neoforge;

import hu.ris.roofify.client.BufferedRoofLabels;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

final class RenderEvents {
    static void register(IEventBus bus) {
        bus.addListener(LabelExtraction::extract);
        bus.addListener(RenderEvents::render);
    }

    private static void render(RenderLevelStageEvent.AfterEntities event) {
        var state = event.getLevelRenderState();
        var camera = state.cameraRenderState;
        BufferedRoofLabels.draw(event.getPoseStack(), camera.pos, camera.orientation,
                Minecraft.getInstance().renderBuffers().bufferSource(),
                state.getRenderDataOrDefault(LabelExtraction.LABELS, List.of()));
    }
}
