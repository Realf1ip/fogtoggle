package com.example.fogtoggle;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.renderer.fog.FogRenderer;

/** Remembers whether fog is on, and saves it between game launches. */
public final class FogState {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("fogtoggle.txt");
    private static boolean enabled = true;

    private FogState() {}

    public static boolean isEnabled() {
        return enabled;
    }

    public static void load() {
        try {
            if (Files.exists(FILE) && Files.readString(FILE).trim().equals("off")) {
                set(false);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void set(boolean value) {
        // toggleFog() flips the game's fog switch and returns the new value
        if (FogRenderer.toggleFog() != value) {
            FogRenderer.toggleFog();
        }
        enabled = value;
        try {
            Files.writeString(FILE, value ? "on" : "off");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
