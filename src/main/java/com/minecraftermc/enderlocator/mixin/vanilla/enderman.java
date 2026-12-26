package com.minecraftermc.enderlocator.mixin.vanilla;

import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.minecraftermc.enderlocator.spacetimeInstability;
@Mixin(EnderMan.class)
public class enderman {
    @Inject(method = "Lnet/minecraft/world/entity/monster/EnderMan;teleport(DDD)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/EnderMan;randomTeleport(DDDZ)Z", ordinal = 0))
    public void endermanTeleport(double x, double y, double z, CallbackInfoReturnable<Boolean> cir){
        EnderMan enderMan = (EnderMan) (Object) this;
        if (!enderMan.level().isClientSide())
            spacetimeInstability.destablilize(new Vec3(x,y,z),enderMan.level(),1);
    }
}
