package hu.ris.roofify.neoforge;

import hu.ris.roofify.client.SubmittedRoofLabels;
import java.util.List;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;

final class RenderEvents {
    static void register(IEventBus bus) {
        bus.addListener(LabelExtraction::extract);
        bus.addListener(RenderEvents::submit);
    }

    private static void submit(SubmitCustomGeometryEvent event) {
        var state = event.getLevelRenderState();
        var camera = state.cameraRenderState;
        SubmittedRoofLabels.draw(event.getPoseStack(), camera.pos, camera.orientation,
                event.getSubmitNodeCollector(), state.getRenderDataOrDefault(LabelExtraction.LABELS, List.of()));
    }
}
