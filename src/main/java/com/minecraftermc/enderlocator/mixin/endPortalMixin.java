package com.minecraftermc.enderlocator.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.EndPortalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.minecraftermc.enderlocator.spacetimeInstability;
@Mixin(EndPortalBlock.class)
public class endPortalMixin {
    @Inject(method = "entityInside", at = @At("HEAD"), cancellable = true)
    private void disableEndPortal(BlockState state, Level level, BlockPos pos, Entity entity, CallbackInfo ci){
        spacetimeInstability instability = spacetimeInstability.createOverworld();
        instability.destabilize(pos,1);
        if (!instability.endPortalEnabled){
            ci.cancel();
        }
    }
}
