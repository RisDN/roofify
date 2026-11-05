package hu.ris.roofify.fabric;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import hu.ris.roofify.client.RoofifyScreen;

public final class RoofifyModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return RoofifyScreen::new;
    }
}
