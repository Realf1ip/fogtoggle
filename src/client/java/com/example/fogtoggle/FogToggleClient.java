package com.example.fogtoggle;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.network.chat.Component;

public class FogToggleClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        KeyMapping key = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.fogtoggle.toggle",
                InputConstants.Type.KEYSYM,
                InputConstants.KEY_H,
                KeyMapping.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (key.consumeClick()) {
                boolean enabled = FogRenderer.toggleFog();
                if (client.player != null) {
                    client.player.sendOverlayMessage(
                            Component.literal(enabled ? "Fog: ON" : "Fog: OFF"));
                }
            }
        });
    }
}
