package hu.ris.roofify.fabric;

import hu.ris.roofify.RoofLabel;
import hu.ris.roofify.client.RoofifyClient;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.FabricRenderState;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;

public final class LabelSnapshot {
    private static final RenderStateDataKey<List<RoofLabel>> LABELS = RenderStateDataKey.create();

    public static void extract(FabricRenderState state) {
        state.setData(LABELS, RoofifyClient.labels());
    }

    public static List<RoofLabel> get(FabricRenderState state) {
        var labels = state.getData(LABELS);
        return labels == null ? List.of() : labels;
    }
}
