package com.example.fogtoggle;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

public class FogConfigScreen extends Screen {
    private final Screen parent;

    public FogConfigScreen(Screen parent) {
        super(Component.literal("Fog Toggle"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        addRenderableWidget(Button.builder(label(), button -> {
            FogState.set(!FogState.isEnabled());
            button.setMessage(label());
        }).pos(width / 2 - 100, height / 2 - 24).size(200, 20).build());

        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> onClose())
                .pos(width / 2 - 100, height / 2 + 4).size(200, 20).build());
    }

    private static Component label() {
        return Component.literal(FogState.isEnabled() ? "Fog: ON" : "Fog: OFF");
    }

    @Override
    public void onClose() {
        minecraft.gui.setScreen(parent);
    }
}
