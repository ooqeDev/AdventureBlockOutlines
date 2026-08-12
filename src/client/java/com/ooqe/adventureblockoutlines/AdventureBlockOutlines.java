package com.ooqe.adventureblockoutlines;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class AdventureBlockOutlines implements ClientModInitializer {
    public static KeyBinding Key;
    public static boolean Toggled = true;
    @Override
    public void onInitializeClient() {
        KeyBinding.Category category = KeyBinding.Category.create(Identifier.of("adventureblockoutlines"));
        Key = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.category.minecraft.toggle", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN, category));
        ClientTickEvents.END_CLIENT_TICK.register((client) -> {
            if (Key.wasPressed()) {
                Toggled = !Toggled;
                if (Toggled) {
                    MinecraftClient.getInstance().inGameHud.setOverlayMessage(Text.translatable("key.text.on"), false);
                } else {
                    MinecraftClient.getInstance().inGameHud.setOverlayMessage(Text.translatable("key.text.off"), false);
                }
            }
        });
    }
}
