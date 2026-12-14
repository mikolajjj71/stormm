package pl.stormclient.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.stormclient.StormClient;
import pl.stormclient.config.StormConfig;
import pl.stormclient.gui.ClickGuiScreen;
import pl.stormclient.gui.HudEditorScreen;
import pl.stormclient.gui.StormButtonWidget;

@Mixin(GameMenuScreen.class)
public abstract class GameMenuScreenMixin extends Screen {
    protected GameMenuScreenMixin(Text title) {
        super(title);
    }

    @Inject(method = "initWidgets", at = @At("TAIL"))
    private void addStormButtons(CallbackInfo ci) {
        int centerX = this.width / 2;
        int topY = this.height / 4 + 132;

        this.addDrawableChild(new StormButtonWidget(centerX - 102, topY, 98, 20,
                Text.literal("§d⚡ STORM MENU"), btn -> this.client.setScreen(new ClickGuiScreen())));

        this.addDrawableChild(new StormButtonWidget(centerX + 4, topY, 98, 20,
                Text.literal("§d✥ EDYTUJ HUD"), btn -> this.client.setScreen(new HudEditorScreen())));
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void renderPurplePauseOverlay(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        context.fillGradient(0, 0, this.width, this.height, 0xAA0A0517, 0xCC1E0C3D);

        int panelW = 240;
        int panelH = 225;
        int x = this.width / 2 - panelW / 2;
        int y = this.height / 4 - 34;

        context.fill(x - 2, y - 2, x + panelW + 2, y + panelH + 2, StormConfig.ACCENT_PRIMARY);
        context.fill(x, y, x + panelW, y + panelH, StormConfig.PANEL_BG);

        int logoW = 120;
        int logoH = 34;
        context.drawTexture(StormClient.LOGO_TEXTURE, this.width / 2 - logoW / 2, y + 8, 0, 0, logoW, logoH, logoW, logoH);
    }
}
