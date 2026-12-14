package pl.stormclient.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.stormclient.StormClient;
import pl.stormclient.config.StormConfig;
import pl.stormclient.gui.StormButtonWidget;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {
    protected TitleScreenMixin(Text title) {
        super(title);
    }

    @Inject(method = "init", at = @At("HEAD"), cancellable = true)
    private void onInit(CallbackInfo ci) {
        ci.cancel();
        this.clearChildren();

        int centerX = this.width / 2;
        int startY = this.height / 2 + 12;
        int btnW = 190;
        int btnH = 24;

        this.addDrawableChild(new StormButtonWidget(centerX - btnW / 2, startY, btnW, btnH,
                Text.literal("GRA JEDNOOSOBOWA"), btn -> this.client.setScreen(new SelectWorldScreen(this))));

        this.addDrawableChild(new StormButtonWidget(centerX - btnW / 2, startY + 29, btnW, btnH,
                Text.literal("TRYB WIELOOSOBOWY"), btn -> this.client.setScreen(new MultiplayerScreen(this))));

        this.addDrawableChild(new StormButtonWidget(centerX - btnW / 2, startY + 58, btnW / 2 - 3, btnH,
                Text.literal("OPCJE"), btn -> this.client.setScreen(new OptionsScreen(this, this.client.options))));

        this.addDrawableChild(new StormButtonWidget(centerX + 3, startY + 58, btnW / 2 - 3, btnH,
                Text.literal("WYJDŹ"), btn -> this.client.scheduleStop()));
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void onRender(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        ci.cancel();

        context.fillGradient(0, 0, this.width, this.height, 0xFF090512, 0xFF1F0D3D);

        int centerX = this.width / 2;
        int logoW = 280;
        int logoH = 80;
        int logoY = this.height / 2 - 92;

        context.fill(centerX - 148, logoY - 6, centerX + 148, logoY + logoH + 6, 0x1E9D4EDD);

        context.drawTexture(StormClient.LOGO_TEXTURE, centerX - logoW / 2, logoY, 0, 0, logoW, logoH, logoW, logoH);

        context.fill(0, this.height - 22, this.width, this.height, 0x990A0614);
        context.fill(0, this.height - 23, this.width, this.height - 22, StormConfig.ACCENT_PRIMARY);
        context.drawCenteredTextWithShadow(this.textRenderer,
                Text.literal("§dSTORM CLIENT 1.21.10 §8| §fNaciśnij §dPRAWY SHIFT §fw grze, aby otworzyć menu"),
                centerX, this.height - 15, 0xFFFFFFFF);

        super.render(context, mouseX, mouseY, delta);
    }
}
