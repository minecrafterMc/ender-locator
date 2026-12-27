package com.minecraftermc.enderlocator.mixin.waystones;

import net.blay09.mods.waystones.api.EntityTeleportResult;
import net.blay09.mods.waystones.api.TeleportDestination;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.material.WaterFluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.minecraftermc.enderlocator.spacetimeInstability;

@Mixin(EntityTeleportResult.class)
public class entityTeleportResult {
    @Inject(method = "success", at = @At(value = "HEAD"))
    private static void success(Entity entity, TeleportDestination originalDestination, TeleportDestination resolvedDestination, CallbackInfoReturnable<EntityTeleportResult> cir){
        spacetimeInstability.destablilize(originalDestination.location(),originalDestination.level(),2);
        spacetimeInstability.destablilize(resolvedDestination.location(),resolvedDestination.level(),2);
    }
}
