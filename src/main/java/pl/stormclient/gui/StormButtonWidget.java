package pl.stormclient.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import pl.stormclient.config.StormConfig;

public class StormButtonWidget extends ButtonWidget {
    private boolean activeHighlight = false;

    public StormButtonWidget(int x, int y, int width, int height, Text message, PressAction onPress) {
        super(x, y, width, height, message, onPress, DEFAULT_NARRATION_SUPPLIER);
    }

    public void setActiveHighlight(boolean activeHighlight) {
        this.activeHighlight = activeHighlight;
    }

    @Override
    protected void renderWidget(DrawContext context, int mouseX, int mouseY, float delta) {
        int x = this.getX();
        int y = this.getY();
        int w = this.getWidth();
        int h = this.getHeight();

        boolean hovered = this.isHovered();
        int bg = activeHighlight ? 0xE628154A : (hovered ? 0xE621133D : 0xD9140E24);
        int border = (hovered || activeHighlight) ? StormConfig.ACCENT_BRIGHT : 0x887B2CBF;

        context.fill(x, y, x + w, y + h, bg);
        context.fill(x, y, x + w, y + 1, border);
        context.fill(x, y + h - 1, x + w, y + h, border);
        context.fill(x, y, x + 1, y + h, border);
        context.fill(x + w - 1, y, x + w, y + h, border);

        if (activeHighlight || hovered) {
            context.fill(x + 1, y + 1, x + 3, y + h - 1, StormConfig.ACCENT_PRIMARY);
        }

        MinecraftClient mc = MinecraftClient.getInstance();
        context.drawCenteredTextWithShadow(mc.textRenderer, this.getMessage(), x + w / 2, y + (h - 8) / 2, 0xFFFFFFFF);
    }
}
