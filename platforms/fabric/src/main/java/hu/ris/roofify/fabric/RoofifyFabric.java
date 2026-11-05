package hu.ris.roofify.fabric;

import hu.ris.roofify.client.RoofifyClient;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.loader.api.FabricLoader;

public final class RoofifyFabric implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        RoofifyClient.init(FabricLoader.getInstance().getConfigDir());
        FabricEvents.register();
        ClientTickEvents.END_CLIENT_TICK.register(client -> RoofifyClient.tick());
    }
}
