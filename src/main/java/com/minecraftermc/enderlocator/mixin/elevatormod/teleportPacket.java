package com.minecraftermc.enderlocator.mixin.elevatormod;

import com.vsngarcia.network.TeleportPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.minecraftermc.enderlocator.spacetimeInstability;

@Mixin(TeleportPacket.class)
public class teleportPacket {
    @Inject(method = "handle", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;teleportTo(Lnet/minecraft/server/level/ServerLevel;DDDLjava/util/Set;FF)Z"))
    private static void handle(TeleportPacket message, ServerPlayer player, SoundEvent soundEvent, CallbackInfo ci){
        spacetimeInstability.destablilize(message.to(), player.level(), 1);
    }
}
