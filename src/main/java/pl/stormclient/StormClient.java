package pl.stormclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import pl.stormclient.config.StormConfig;
import pl.stormclient.gui.ClickGuiScreen;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StormClient implements ClientModInitializer {
    public static final String MOD_ID = "stormclient";
    public static final Identifier LOGO_TEXTURE = Identifier.of(MOD_ID, "textures/logo.png");
    public static KeyBinding openGuiKey;

    private static final List<Long> leftClicks = new ArrayList<>();
    private static final List<Long> rightClicks = new ArrayList<>();

    @Override
    public void onInitializeClient() {
        StormConfig.load();

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.stormclient.open_gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.stormclient"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new ClickGuiScreen());
                } else if (client.currentScreen instanceof ClickGuiScreen) {
                    client.setScreen(null);
                }
            }

            if (StormConfig.toggleSprint && client.player != null && client.options.forwardKey.isPressed() && !client.player.isSneaking()) {
                client.player.setSprinting(true);
            }
        });
    }

    public static void registerLeftClick() {
        leftClicks.add(System.currentTimeMillis());
    }

    public static void registerRightClick() {
        rightClicks.add(System.currentTimeMillis());
    }

    public static int getLeftCps() {
        cleanOldClicks(leftClicks);
        return leftClicks.size();
    }

    public static int getRightCps() {
        cleanOldClicks(rightClicks);
        return rightClicks.size();
    }

    private static void cleanOldClicks(List<Long> list) {
        long now = System.currentTimeMillis();
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            if (now - it.next() > 1000L) {
                it.remove();
            }
        }
    }
}
