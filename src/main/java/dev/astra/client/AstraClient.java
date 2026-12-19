package dev.astra.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AstraClient implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("ASTRA");
    public static final ModuleManager MODULES = new ModuleManager();

    private static KeyBinding menuKey;
    private static KeyBinding recordKey;
    private static boolean rightShiftWasDown;
    private static boolean f8WasDown;
    private static boolean oWasDown;

    @Override
    public void onInitializeClient() {
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.astra.open_gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.MISC
        ));

        recordKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.astra.record_rotation",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_O,
                KeyBinding.Category.MISC
        ));

        LOGGER.info("ASTRA client initialized; ClickGUI fallback keys: Right Shift and F8.");

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            // Keep normal Minecraft keybindings, but also poll GLFW directly.
            // This fallback helps when a launcher does not dispatch registered
            // keybindings correctly to the mod.
            boolean rightShiftDown = InputUtil.isKeyPressed(
                    client.getWindow().getHandle(), GLFW.GLFW_KEY_RIGHT_SHIFT);
            boolean f8Down = InputUtil.isKeyPressed(
                    client.getWindow().getHandle(), GLFW.GLFW_KEY_F8);
            boolean oDown = InputUtil.isKeyPressed(
                    client.getWindow().getHandle(), GLFW.GLFW_KEY_O);

            boolean menuPressed = menuKey.wasPressed()
                    || (rightShiftDown && !rightShiftWasDown)
                    || (f8Down && !f8WasDown);

            if (menuPressed && client.player != null) {
                if (client.currentScreen instanceof AstraScreen) {
                    client.setScreen(null);
                } else if (client.currentScreen == null) {
                    client.setScreen(new AstraScreen());
                }
            }

            boolean recordPressed = recordKey.wasPressed() || (oDown && !oWasDown);
            if (recordPressed) {
                MODULES.rotationRecorder().toggle(client);
            }

            rightShiftWasDown = rightShiftDown;
            f8WasDown = f8Down;
            oWasDown = oDown;
            MODULES.tick(client);
        });
    }
}
