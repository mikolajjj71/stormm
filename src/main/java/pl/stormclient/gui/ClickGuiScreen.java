package pl.stormclient.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import pl.stormclient.StormClient;
import pl.stormclient.config.StormConfig;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public class ClickGuiScreen extends Screen {
    public ClickGuiScreen() {
        super(Text.literal("STORM CLIENT"));
    }

    @Override
    protected void init() {
        int guiW = 360;
        int guiH = 266;
        int x = (this.width - guiW) / 2;
        int y = (this.height - guiH) / 2;

        addModuleToggle(x + 16, y + 56, "Licznik FPS", () -> StormConfig.showFps, v -> StormConfig.showFps = v);
        addModuleToggle(x + 186, y + 56, "Licznik CPS (LMB/RMB)", () -> StormConfig.showCps, v -> StormConfig.showCps = v);

        addModuleToggle(x + 16, y + 86, "Koordynaty XYZ", () -> StormConfig.showCoords, v -> StormConfig.showCoords = v);
        addModuleToggle(x + 186, y + 86, "Keystrokes (WASD)", () -> StormConfig.showKeystrokes, v -> StormConfig.showKeystrokes = v);

        addModuleToggle(x + 16, y + 116, "Logo w rogu ekranu", () -> StormConfig.showWatermark, v -> StormConfig.showWatermark = v);
        addModuleToggle(x + 186, y + 116, "Fullbright (Jasność)", () -> StormConfig.fullbright, v -> StormConfig.fullbright = v);

        addModuleToggle(x + 16, y + 146, "ToggleSprint", () -> StormConfig.toggleSprint, v -> StormConfig.toggleSprint = v);
        addModuleToggle(x + 186, y + 146, "FPS Boost (Optymalizacja)", () -> StormConfig.fpsBoost, v -> StormConfig.fpsBoost = v);

        // Przycisk natychmiastowej optymalizacji ustawień pod FPS (styl One Client)
        this.addDrawableChild(new StormButtonWidget(
                x + 16, y + 178, guiW - 32, 22,
                Text.literal("§d⚡ ZASTOSUJ PRESET FPS BOOST (CHMURY/CIENIE/GRAFIKA)"),
                btn -> {
                    StormConfig.fpsBoost = true;
                    StormConfig.applyFpsBoostPreset();
                    StormConfig.save();
                    btn.setMessage(Text.literal("§a✔ ZASTOSOWANO PRESET FPS BOOST!"));
                }
        ));

        // Przycisk edycji HUD
        this.addDrawableChild(new StormButtonWidget(
                x + 16, y + guiH - 36, guiW - 32, 24,
                Text.literal("§d✥ EDYTUJ POZYCJE HUD NA EKRANIE"),
                btn -> this.client.setScreen(new HudEditorScreen())
        ));
    }

    private void addModuleToggle(int x, int y, String name, BooleanSupplier getter, Consumer<Boolean> setter) {
        StormButtonWidget button = new StormButtonWidget(x, y, 158, 24, getToggleLabel(name, getter.getAsBoolean()), btn -> {
            boolean next = !getter.getAsBoolean();
            setter.accept(next);
            btn.setMessage(getToggleLabel(name, next));
            ((StormButtonWidget) btn).setActiveHighlight(next);
            StormConfig.save();
        });
        button.setActiveHighlight(getter.getAsBoolean());
        this.addDrawableChild(button);
    }

    private Text getToggleLabel(String name, boolean enabled) {
        return Text.literal((enabled ? "§d● " : "§8○ ") + "§f" + name);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0x8807040F);

        int guiW = 360;
        int guiH = 266;
        int x = (this.width - guiW) / 2;
        int y = (this.height - guiH) / 2;

        context.fill(x - 2, y - 2, x + guiW + 2, y + guiH + 2, StormConfig.ACCENT_PRIMARY);
        context.fill(x, y, x + guiW, y + guiH, StormConfig.PANEL_BG);

        context.fill(x, y, x + guiW, y + 44, 0xFF140D26);
        context.fill(x, y + 44, x + guiW, y + 45, StormConfig.ACCENT_PRIMARY);

        int logoW = 92;
        int logoH = 26;
        context.drawTexture(StormClient.LOGO_TEXTURE, x + 10, y + 9, 0, 0, logoW, logoH, logoW, logoH);

        context.drawTextWithShadow(this.textRenderer, Text.literal("§fPANEL MODUŁÓW §7(1.21.10)"), x + 110, y + 18, 0xFFFFFFFF);
        context.drawTextWithShadow(this.textRenderer, Text.literal("§dRSHIFT"), x + guiW - 46, y + 18, 0xFFFFFFFF);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
