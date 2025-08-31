package com.github.herrchaos.spbrflsam.cca;

import com.github.herrchaos.spbrflsam.ModKeyBinds;
import com.github.herrchaos.spbrflsam.ModSounds;
import com.github.herrchaos.spbrflsam.client.SpbrflsamClient;
import com.github.herrchaos.spbrflsam.network.InitializePackets;
import dev.onyxstudios.cca.api.v3.component.ComponentProvider;
import dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent;
import dev.onyxstudios.cca.api.v3.component.tick.ClientTickingComponent;
import dev.onyxstudios.cca.api.v3.component.tick.ServerTickingComponent;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.dimension.v1.FabricDimensions;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.block.Blocks;
import net.minecraft.client.sound.MovingSoundInstance;
import net.minecraft.entity.Entity;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.s2c.play.StopSoundS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;
import net.minecraft.world.TeleportTarget;
import net.minecraft.world.World;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@SuppressWarnings("DataFlowIssue")
public class PlayerComponent implements AutoSyncedComponent, ClientTickingComponent, ServerTickingComponent {
    public final PlayerEntity player;
    private final Random random = new Random();

    private boolean flashLightOn;
    private boolean prevFlashLightOn;

    public PlayerComponent(PlayerEntity player){
        this.player = player;
        this.flashLightOn = false;
    }

    public void setFlashLightOn(boolean set){
        this.flashLightOn = set;
    }
    public boolean isFlashLightOn() {
        return flashLightOn;
    }

    @Override
    public void readFromNbt(NbtCompound tag) {
        this.flashLightOn = tag.getBoolean("flashLightOn");
    }

    @Override
    public void writeToNbt(NbtCompound tag) {
        tag.putBoolean("flashLightOn", this.flashLightOn);
    }

    public void sync() {
        InitializeComponents.PLAYER.sync(this.player);
    }

    @Override
    public void clientTick() {
        //Flashlight
        if (ModKeyBinds.toggleFlashlight.wasPressed()) {
            this.player.playSound(ModSounds.FLASHLIGHT_CLICK, 0.5f, 1);
            this.setFlashLightOn(!this.isFlashLightOn());

            if (!this.player.isSpectator()) {
                sendComponentSyncPacket(this.isFlashLightOn(), "flashlight");
            }
        }
    }

    public static void sendComponentSyncPacket(boolean writeBoolean, String component) {
        PacketByteBuf buffer = PacketByteBufs.create();
        buffer.writeBoolean(writeBoolean);
        buffer.writeString(component);
        ClientPlayNetworking.send(InitializePackets.COMPONENT_SYNC, buffer);
    }

    @Override
    public void serverTick() {
        getPrevSettings();

        shouldSync();
    }

    private void shouldSync() {
        boolean sync = this.prevFlashLightOn != this.flashLightOn;

        if (sync) {
            this.sync();
        }
    }

    private void getPrevSettings() {
        this.prevFlashLightOn = this.flashLightOn;
    }
}
