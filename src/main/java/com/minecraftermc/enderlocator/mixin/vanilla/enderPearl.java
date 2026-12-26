package com.minecraftermc.enderlocator.mixin.vanilla;

import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.minecraftermc.enderlocator.spacetimeInstability;
@Mixin(ThrownEnderpearl.class)
public class enderPearl {
    @Inject(method = "onHit", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/projectile/ThrownEnderpearl;getX()D", ordinal = 1))
    public void enderPearlHit(HitResult result, CallbackInfo ci){
        ThrownEnderpearl enderpearl = (ThrownEnderpearl) (Object) this;
        if (!enderpearl.level().isClientSide())
            spacetimeInstability.destablilize(result.getLocation(),enderpearl.level(),3);
    }
}
