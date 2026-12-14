package pl.stormclient.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.GraphicsMode;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class StormConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "stormclient.json");

    public static boolean showFps = true;
    public static boolean showCps = true;
    public static boolean showCoords = true;
    public static boolean showKeystrokes = true;
    public static boolean showWatermark = true;
    public static boolean fullbright = true;
    public static boolean toggleSprint = true;
    public static boolean fpsBoost = true;

    public static int fpsX = 12, fpsY = 12;
    public static int cpsX = 12, cpsY = 34;
    public static int coordsX = 12, coordsY = 56;
    public static int keystrokesX = 12, keystrokesY = 82;

    public static final int ACCENT_PRIMARY = 0xFF9D4EDD;
    public static final int ACCENT_BRIGHT = 0xFFC77DFF;
    public static final int ACCENT_DARK = 0xFF3C096C;
    public static final int PANEL_BG = 0xE60D0918;
    public static final int CARD_BG = 0xD9150F26;

    private static class ConfigData {
        boolean showFps = true;
        boolean showCps = true;
        boolean showCoords = true;
        boolean showKeystrokes = true;
        boolean showWatermark = true;
        boolean fullbright = true;
        boolean toggleSprint = true;
        boolean fpsBoost = true;
        int fpsX = 12, fpsY = 12;
        int cpsX = 12, cpsY = 34;
        int coordsX = 12, coordsY = 56;
        int keystrokesX = 12, keystrokesY = 82;
    }

    public static void applyFpsBoostPreset() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.options == null) return;
        try {
            mc.options.getGraphicsMode().setValue(GraphicsMode.FAST);
            mc.options.getCloudRenderMode().setValue(CloudRenderMode.OFF);
            mc.options.getEntityShadows().setValue(false);
            mc.options.getBobView().setValue(false);
            mc.options.getDistortionEffectScale().setValue(0.0);
            mc.options.getFovEffectScale().setValue(0.0);
            if (mc.options.getViewDistance().getValue() > 10) {
                mc.options.getViewDistance().setValue(10);
            }
            if (mc.options.getSimulationDistance().getValue() > 8) {
                mc.options.getSimulationDistance().setValue(8);
            }
            mc.options.write();
        } catch (Exception ignored) {
        }
    }

    public static void load() {
        if (!CONFIG_FILE.exists()) {
            save();
            return;
        }
        try (FileReader reader = new FileReader(CONFIG_FILE)) {
            ConfigData data = GSON.fromJson(reader, ConfigData.class);
            if (data != null) {
                showFps = data.showFps;
                showCps = data.showCps;
                showCoords = data.showCoords;
                showKeystrokes = data.showKeystrokes;
                showWatermark = data.showWatermark;
                fullbright = data.fullbright;
                toggleSprint = data.toggleSprint;
                fpsBoost = data.fpsBoost;
                fpsX = data.fpsX;
                fpsY = data.fpsY;
                cpsX = data.cpsX;
                cpsY = data.cpsY;
                coordsX = data.coordsX;
                coordsY = data.coordsY;
                keystrokesX = data.keystrokesX;
                keystrokesY = data.keystrokesY;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void save() {
        try {
            ConfigData data = new ConfigData();
            data.showFps = showFps;
            data.showCps = showCps;
            data.showCoords = showCoords;
            data.showKeystrokes = showKeystrokes;
            data.showWatermark = showWatermark;
            data.fullbright = fullbright;
            data.toggleSprint = toggleSprint;
            data.fpsBoost = fpsBoost;
            data.fpsX = fpsX;
            data.fpsY = fpsY;
            data.cpsX = cpsX;
            data.cpsY = cpsY;
            data.coordsX = coordsX;
            data.coordsY = coordsY;
            data.keystrokesX = keystrokesX;
            data.keystrokesY = keystrokesY;
            try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
                GSON.toJson(data, writer);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
