package hu.ris.roofify.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

final class RoofGui {
    static void message(Component text) {
        Minecraft.getInstance().gui.hud.setOverlayMessage(text, false);
    }

    static void open(Screen screen) {
        Minecraft.getInstance().gui.setScreen(screen);
    }
}
