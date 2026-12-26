package com.minecraftermc.enderlocator.mixin.tinkers;


import net.neoforged.neoforge.event.entity.EntityTeleportEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import slimeknights.mantle.client.screen.book.ArrowButton;
import slimeknights.tconstruct.library.utils.TeleportHelper;
import com.minecraftermc.enderlocator.spacetimeInstability;

@Mixin(TeleportHelper.class)
public class enderPearlArrow {
    @Inject(method = "tryTeleport", at = @At(value = "RETURN"))
    private static void tryTeleport(EntityTeleportEvent event, CallbackInfoReturnable<Boolean> cir){
        if (cir.getReturnValue()){
            spacetimeInstability.destablilize(event.getTarget(),event.getEntity().level(), 3);
        }
    }
}
