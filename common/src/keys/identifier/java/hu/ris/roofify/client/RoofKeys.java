package hu.ris.roofify.client;

import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

final class RoofKeys {
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("roofify", "keybindings"));

    static KeyMapping create(String translation, int key) {
        return new KeyMapping(translation, key, CATEGORY);
    }
}
