package hu.ris.roofify.fabric;

import hu.ris.roofify.client.RoofifyClient;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;

final class LegacyKeys {
    static void register() {
        KeyBindingHelper.registerKeyBinding(RoofifyClient.TOGGLE);
        KeyBindingHelper.registerKeyBinding(RoofifyClient.MODE);
    }
}
