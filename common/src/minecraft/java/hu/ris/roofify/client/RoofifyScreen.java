package hu.ris.roofify.client;

import hu.ris.roofify.RoofConfig;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.function.IntConsumer;
import java.util.function.Supplier;

public final class RoofifyScreen extends Screen {
    private static final int WIDTH = 200;
    private static final int HEIGHT = 20;
    private final Screen parent;

    public RoofifyScreen(Screen parent) {
        super(Component.translatable("roofify.modmenu.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        RoofConfig config = RoofifyClient.config();
        int x = (width - WIDTH) / 2;
        int y = Math.max(2, (height - 177) / 2);
        addRenderableWidget(new StringWidget(x, y, WIDTH, HEIGHT, getTitle(), font));
        option(x, y + 24, "toggle", () -> onOff(config.enabled()), config::toggleEnabled,
                () -> "roofify.modmenu.toggle_tooltip");
        option(x, y + 48, "include_roof_level", () -> onOff(config.includeRoof()), config::toggleRoof,
                () -> "roofify.modmenu.include_roof_level_tooltip");
        option(x, y + 72, "cycle_render_mode", RoofifyClient::modeName, config::cycleMode,
                () -> "roofify.modmenu.cycle_render_mode.tooltip." + config.mode().id());
        addRenderableWidget(new RadiusSlider(x, y + 96, "horizontal", config.horizontalRadius(), config::setHorizontalRadius));
        addRenderableWidget(new RadiusSlider(x, y + 120, "vertical", config.verticalRadius(), config::setVerticalRadius));
        addRenderableWidget(Button.builder(Component.translatable("gui.back"), button -> onClose())
                .bounds(x, y + 154, WIDTH, HEIGHT).build());
    }

    private void option(int x, int y, String option, Supplier<Component> value,
                        Runnable change, Supplier<String> tooltipKey) {
        String key = "roofify.modmenu." + option;
        Button button = Button.builder(Component.translatable(key, value.get()), pressed -> {
            change.run();
            pressed.setMessage(Component.translatable(key, value.get()));
            pressed.setTooltip(Tooltip.create(Component.translatable(tooltipKey.get())));
        }).bounds(x, y, WIDTH, HEIGHT).build();
        button.setTooltip(Tooltip.create(Component.translatable(tooltipKey.get())));
        addRenderableWidget(button);
    }

    private static Component onOff(boolean enabled) {
        return Component.translatable(enabled ? "options.on" : "options.off");
    }

    @Override
    public void onClose() {
        RoofGui.open(parent);
    }

    private static final class RadiusSlider extends AbstractSliderButton {
        private static final int RANGE = RoofConfig.MAX_RADIUS - RoofConfig.MIN_RADIUS;
        private final String key;
        private final IntConsumer change;

        RadiusSlider(int x, int y, String axis, int radius, IntConsumer change) {
            super(x, y, WIDTH, HEIGHT, Component.empty(), (radius - RoofConfig.MIN_RADIUS) / (double) RANGE);
            this.key = "roofify.modmenu.radius." + axis;
            this.change = change;
            updateMessage();
            setTooltip(Tooltip.create(Component.translatable(key + "_tooltip")));
        }

        private int radius() {
            return RoofConfig.MIN_RADIUS + (int) Math.round(value * RANGE);
        }

        @Override
        protected void updateMessage() {
            setMessage(Component.translatable(key, radius()));
        }

        @Override
        protected void applyValue() {
            change.accept(radius());
        }
    }
}
