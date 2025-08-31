package com.github.herrchaos.spbrflsam.network.C2S;

import com.github.herrchaos.spbrflsam.cca.InitializeComponents;
import com.github.herrchaos.spbrflsam.cca.PlayerComponent;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;

public class SyncServerComponent {

    public static void receive(MinecraftServer server, ServerPlayerEntity player, ServerPlayNetworkHandler handler, PacketByteBuf buf, PacketSender responseSender){
        boolean readBoolean = buf.readBoolean();
        String component = buf.readString();

        server.execute(()->{
            PlayerComponent playerComponent = InitializeComponents.PLAYER.get(player);

            switch (component) {
                case "flashlight": playerComponent.setFlashLightOn(readBoolean); break;
            }

            playerComponent.sync();
        });
    }

}
