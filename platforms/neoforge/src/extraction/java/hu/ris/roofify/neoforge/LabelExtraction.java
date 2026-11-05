package hu.ris.roofify.neoforge;

import hu.ris.roofify.RoofLabel;
import hu.ris.roofify.client.RoofifyClient;
import java.util.List;
import net.minecraft.util.context.ContextKey;
import net.neoforged.neoforge.client.event.ExtractLevelRenderStateEvent;

final class LabelExtraction {
    static final ContextKey<List<RoofLabel>> LABELS = new ContextKey<>(
            RoofifyClient.TOGGLE.getCategory().id().withPath("roof_labels"));

    static void extract(ExtractLevelRenderStateEvent event) {
        event.getRenderState().setRenderData(LABELS, RoofifyClient.labels());
    }
}
