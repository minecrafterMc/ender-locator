package com.minecraftermc.enderlocator.mixin.vanilla;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.minecraftermc.enderlocator.spacetimeInstability;

@Mixin(EndCrystal.class)
public class endCrystal {
    @Inject(method = "hurt", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;explode(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/damagesource/DamageSource;Lnet/minecraft/world/level/ExplosionDamageCalculator;DDDFZLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;"))
    void exposion(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir){
        EndCrystal crystal = (EndCrystal) (Object) this;
        spacetimeInstability.destablilize(crystal.position(),crystal.level(),20);
    }
}
