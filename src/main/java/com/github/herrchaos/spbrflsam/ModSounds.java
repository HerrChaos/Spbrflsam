package com.github.herrchaos.spbrflsam;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds {
    public static final SoundEvent FLASHLIGHT_CLICK = registerSoundEvent("flashlight_click");

    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = new Identifier(Spbrflsam.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void registerSounds() {
    }
}
