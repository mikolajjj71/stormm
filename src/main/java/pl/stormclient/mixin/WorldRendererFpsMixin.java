package pl.stormclient.mixin;

import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.stormclient.config.StormConfig;

@Mixin(WorldRenderer.class)
public class WorldRendererFpsMixin {
    @Inject(method = "renderWeather", at = @At("HEAD"), cancellable = true)
    private void skipWeatherWhenFpsBoost(CallbackInfo ci) {
        if (StormConfig.fpsBoost) {
            ci.cancel();
        }
    }
}
