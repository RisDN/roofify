package hu.ris.roofify.client;

import net.minecraft.client.KeyMapping;
import net.minecraft.resources.ResourceLocation;

final class RoofKeys {
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            ResourceLocation.fromNamespaceAndPath("roofify", "keybindings"));

    static KeyMapping create(String translation, int key) {
        return new KeyMapping(translation, key, CATEGORY);
    }
}
