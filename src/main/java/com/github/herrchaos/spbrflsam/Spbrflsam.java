package com.github.herrchaos.spbrflsam;

import com.github.herrchaos.spbrflsam.network.InitializePackets;
import net.fabricmc.api.ModInitializer;

public class Spbrflsam implements ModInitializer {

    public static final String MOD_ID = "spbrflsam";

    @Override
    public void onInitialize() {
        ModSounds.registerSounds();
        InitializePackets.registerC2SPackets();
    }
}
