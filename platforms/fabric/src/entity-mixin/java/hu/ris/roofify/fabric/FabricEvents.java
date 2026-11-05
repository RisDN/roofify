package hu.ris.roofify.fabric;

// Fabric API for 1.21.9 has no world-render events. LevelRendererMixin submits the labels.
final class FabricEvents {
    static void register() {
        LegacyKeys.register();
    }
}
