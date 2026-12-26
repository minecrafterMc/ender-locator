package com.minecraftermc.enderlocator.mixin.tinkers;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.fluids.FluidStack;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import slimeknights.tconstruct.smeltery.block.AbstractCastingBlock;
import slimeknights.tconstruct.smeltery.block.entity.CastingBlockEntity;

@Debug(export = true)
@Mixin(AbstractCastingBlock.class)
public class clearCastingBlock {
    @Inject(method = "useWithoutItem", at = @At(value = "RETURN", ordinal = 0))
    void clearFluid(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult rayTraceResult, CallbackInfoReturnable<InteractionResult> cir){
        BlockEntity te = world.getBlockEntity(pos);
        if (te instanceof CastingBlockEntity) {
            ((CastingBlockEntity)te).getTank().setFluid(new FluidStack(Fluids.EMPTY,0));
        }
    }
}
