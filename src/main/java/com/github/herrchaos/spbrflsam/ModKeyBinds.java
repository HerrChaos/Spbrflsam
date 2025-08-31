package com.github.herrchaos.spbrflsam;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class ModKeyBinds {
    public static KeyBinding toggleFlashlight;

    public static void initializeKeyBinds() {
        toggleFlashlight = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.spbrflsam.toggle_flashlight", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_R, "spbrflsam.keybinds"));
    }
}
