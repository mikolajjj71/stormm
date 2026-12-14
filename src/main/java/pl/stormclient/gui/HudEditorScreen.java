package pl.stormclient.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import pl.stormclient.config.StormConfig;
import pl.stormclient.hud.StormHudRenderer;

public class HudEditorScreen extends Screen {
    private String dragging = null;
    private int offsetX, offsetY;

    public HudEditorScreen() {
        super(Text.literal("Edytor HUD"));
    }

    @Override
    protected void init() {
        this.addDrawableChild(new StormButtonWidget(
                this.width / 2 - 70, this.height - 34, 140, 22,
                Text.literal("§d✔ ZAPISZ I WRÓĆ"),
                btn -> {
                    StormConfig.save();
                    this.client.setScreen(new ClickGuiScreen());
                }
        ));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0x77080512);
        StormHudRenderer.renderHud(context, true);

        context.drawCenteredTextWithShadow(this.textRenderer,
                Text.literal("§dEDYTOR HUD §8| §fChwyć i przeciągnij dowolny element myszką"),
                this.width / 2, 14, 0xFFFFFFFF);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            if (StormConfig.showFps && isInside(mouseX, mouseY, StormConfig.fpsX, StormConfig.fpsY, 72, 18)) {
                startDrag("FPS", mouseX, mouseY, StormConfig.fpsX, StormConfig.fpsY);
                return true;
            }
            if (StormConfig.showCps && isInside(mouseX, mouseY, StormConfig.cpsX, StormConfig.cpsY, 84, 18)) {
                startDrag("CPS", mouseX, mouseY, StormConfig.cpsX, StormConfig.cpsY);
                return true;
            }
            if (StormConfig.showCoords && isInside(mouseX, mouseY, StormConfig.coordsX, StormConfig.coordsY, 120, 18)) {
                startDrag("COORDS", mouseX, mouseY, StormConfig.coordsX, StormConfig.coordsY);
                return true;
            }
            if (StormConfig.showKeystrokes && isInside(mouseX, mouseY, StormConfig.keystrokesX, StormConfig.keystrokesY, 64, 42)) {
                startDrag("KEYS", mouseX, mouseY, StormConfig.keystrokesX, StormConfig.keystrokesY);
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (dragging != null) {
            int nx = Math.max(2, Math.min(this.width - 40, (int) mouseX - offsetX));
            int ny = Math.max(2, Math.min(this.height - 20, (int) mouseY - offsetY));
            switch (dragging) {
                case "FPS" -> { StormConfig.fpsX = nx; StormConfig.fpsY = ny; }
                case "CPS" -> { StormConfig.cpsX = nx; StormConfig.cpsY = ny; }
                case "COORDS" -> { StormConfig.coordsX = nx; StormConfig.coordsY = ny; }
                case "KEYS" -> { StormConfig.keystrokesX = nx; StormConfig.keystrokesY = ny; }
            }
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        dragging = null;
        return super.mouseReleased(mouseX, mouseY, button);
    }

    private void startDrag(String id, double mx, double my, int ex, int ey) {
        dragging = id;
        offsetX = (int) mx - ex;
        offsetY = (int) my - ey;
    }

    private boolean isInside(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
