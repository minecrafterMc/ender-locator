package com.minecraftermc.enderlocator.mixin.aeroWarptics;

import com.minecraftermc.enderlocator.EnderLocator;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3dc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import uk.co.iceconchy.aerowarptics.airship.Airship;
import uk.co.iceconchy.aerowarptics.warp.WarpFlight;
import com.minecraftermc.enderlocator.spacetimeInstability;

@Mixin(WarpFlight.class)
public class warpFlight {
    @Inject(method = "plan", at = @At(value = "HEAD"))
    private static void plan(Airship airship, ServerLevel destination, BlockPos anchorPos, Vector3dc bowDirection, int corridorTicks, int emergeTicks, CallbackInfoReturnable<WarpFlight> cir){
        spacetimeInstability.destablilize(new Vec3(airship.position().x(),airship.position().y(),airship.position().z()),airship.level(),20);
        spacetimeInstability.destablilize(anchorPos,destination,20);
    }

}
