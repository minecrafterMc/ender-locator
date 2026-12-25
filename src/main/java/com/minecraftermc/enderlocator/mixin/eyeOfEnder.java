package com.minecraftermc.enderlocator.mixin;

import com.minecraftermc.enderlocator.EnderLocator;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.projectile.EyeOfEnder;
import net.minecraft.world.item.EnderEyeItem;
import net.minecraft.world.item.context.UseOnContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.minecraftermc.enderlocator.spacetimeInstability;
@Mixin(EnderEyeItem.class)
public class eyeOfEnder {
    @Inject(method = "useOn",at = @At(value = "INVOKE",target = "Lnet/minecraft/world/level/Level;globalLevelEvent(ILnet/minecraft/core/BlockPos;I)V", ordinal = 0))
    public void endPortalComplete(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir){
        spacetimeInstability.destablilize(context.getClickedPos(),context.getLevel(),100);
    }
    @Inject(method = "useOn",at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;setValue(Lnet/minecraft/world/level/block/state/properties/Property;Ljava/lang/Comparable;)Ljava/lang/Object;", ordinal = 0))
    public void endPortal(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir){
        spacetimeInstability.destablilize(context.getClickedPos(),context.getLevel(),5);
    }
}
