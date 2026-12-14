package pl.stormclient.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import pl.stormclient.StormClient;
import pl.stormclient.config.StormConfig;

public class StormHudRenderer {
    public static void renderHud(DrawContext context, boolean editMode) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;

        if (StormConfig.showFps) {
            String text = "§dFPS §8| §f" + mc.getCurrentFps();
            drawCard(context, mc, StormConfig.fpsX, StormConfig.fpsY, 72, 18, text, editMode);
        }

        if (StormConfig.showCps) {
            String text = "§dCPS §8| §f" + StormClient.getLeftCps() + " §7| §f" + StormClient.getRightCps();
            drawCard(context, mc, StormConfig.cpsX, StormConfig.cpsY, 84, 18, text, editMode);
        }

        if (StormConfig.showCoords) {
            String text = String.format("§dXYZ §8| §f%d %d %d",
                    (int) mc.player.getX(), (int) mc.player.getY(), (int) mc.player.getZ());
            drawCard(context, mc, StormConfig.coordsX, StormConfig.coordsY, 120, 18, text, editMode);
        }

        if (StormConfig.showKeystrokes) {
            renderKeystrokes(context, mc, StormConfig.keystrokesX, StormConfig.keystrokesY, editMode);
        }

        if (StormConfig.showWatermark) {
            int sw = mc.getWindow().getScaledWidth();
            int sh = mc.getWindow().getScaledHeight();
            int logoW = 112;
            int logoH = 32;
            context.drawTexture(StormClient.LOGO_TEXTURE, sw - logoW - 8, sh - logoH - 8, 0, 0, logoW, logoH, logoW, logoH);
        }
    }

    private static void renderKeystrokes(DrawContext context, MinecraftClient mc, int x, int y, boolean editMode) {
        int keySize = 20;
        int gap = 2;

        drawKey(context, mc, x + keySize + gap, y, keySize, keySize, "W", mc.options.forwardKey.isPressed());
        drawKey(context, mc, x, y + keySize + gap, keySize, keySize, "A", mc.options.leftKey.isPressed());
        drawKey(context, mc, x + keySize + gap, y + keySize + gap, keySize, keySize, "S", mc.options.backKey.isPressed());
        drawKey(context, mc, x + (keySize + gap) * 2, y + keySize + gap, keySize, keySize, "D", mc.options.rightKey.isPressed());

        if (editMode) {
            int totalW = keySize * 3 + gap * 2;
            int totalH = keySize * 2 + gap;
            drawOutline(context, x - 1, y - 1, totalW + 2, totalH + 2, StormConfig.ACCENT_BRIGHT);
        }
    }

    private static void drawKey(DrawContext context, MinecraftClient mc, int x, int y, int w, int h, String label, boolean pressed) {
        int bg = pressed ? 0xCC9D4EDD : StormConfig.CARD_BG;
        context.fill(x, y, x + w, y + h, bg);
        drawOutline(context, x, y, w, h, pressed ? 0xFFFFFFFF : 0x669D4EDD);
        context.drawCenteredTextWithShadow(mc.textRenderer, Text.literal(label), x + w / 2, y + (h - 8) / 2, 0xFFFFFFFF);
    }

    private static void drawCard(DrawContext context, MinecraftClient mc, int x, int y, int w, int h, String text, boolean editMode) {
        context.fill(x, y, x + w, y + h, StormConfig.CARD_BG);
        context.fill(x, y, x + 2, y + h, StormConfig.ACCENT_PRIMARY);
        if (editMode) {
            drawOutline(context, x - 1, y - 1, w + 2, h + 2, StormConfig.ACCENT_BRIGHT);
        }
        context.drawTextWithShadow(mc.textRenderer, Text.literal(text), x + 6, y + 5, 0xFFFFFFFF);
    }

    private static void drawOutline(DrawContext context, int x, int y, int w, int h, int color) {
        context.fill(x, y, x + w, y + 1, color);
        context.fill(x, y + h - 1, x + w, y + h, color);
        context.fill(x, y, x + 1, y + h, color);
        context.fill(x + w - 1, y, x + w, y + h, color);
    }
}
