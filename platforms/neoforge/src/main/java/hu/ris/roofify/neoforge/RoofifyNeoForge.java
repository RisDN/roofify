package hu.ris.roofify.neoforge;

import hu.ris.roofify.client.RoofifyClient;
import hu.ris.roofify.client.RoofifyScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = "roofify", dist = Dist.CLIENT)
public final class RoofifyNeoForge {
    public RoofifyNeoForge(IEventBus modBus, ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, (mod, parent) -> new RoofifyScreen(parent));
        modBus.addListener(RoofifyNeoForge::registerKeys);
        NeoForge.EVENT_BUS.addListener(RoofifyNeoForge::tick);
        RenderEvents.register(NeoForge.EVENT_BUS);
    }

    private static void registerKeys(RegisterKeyMappingsEvent event) {
        RoofifyClient.init(FMLPaths.CONFIGDIR.get());
        event.register(RoofifyClient.TOGGLE);
        event.register(RoofifyClient.MODE);
    }

    private static void tick(ClientTickEvent.Post event) {
        RoofifyClient.tick();
    }
}
