package com.github.herrchaos.spbrflsam.network;

import com.github.herrchaos.spbrflsam.Spbrflsam;
import com.github.herrchaos.spbrflsam.network.C2S.SyncServerComponent;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.util.Identifier;

public class InitializePackets {
    public static final Identifier COMPONENT_SYNC = new Identifier(Spbrflsam.MOD_ID, "comp_sync");

    public static void registerC2SPackets() {
        ServerPlayNetworking.registerGlobalReceiver(COMPONENT_SYNC, SyncServerComponent::receive);
    }

    public static void registerS2CPackets() {

    }
}
