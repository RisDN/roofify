package hu.ris.roofify.client;

import net.minecraft.client.KeyMapping;

final class RoofKeys {
    static KeyMapping create(String translation, int key) {
        return new KeyMapping(translation, key, "category.roofify.keybindings");
    }
}
