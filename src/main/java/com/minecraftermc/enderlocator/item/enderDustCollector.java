package com.minecraftermc.enderlocator.item;

import com.minecraftermc.enderlocator.EnderLocator;
import net.minecraft.commands.Commands;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class enderDustCollector extends Item {
    public enderDustCollector(Properties properties) {
        super(properties);
    }
    @Override
    public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
        BlockState targetedBlock = context.getLevel().getBlockState(context.getClickedPos());
        if (targetedBlock.is(Blocks.END_PORTAL_FRAME)){
            if (!context.getLevel().isClientSide()){
                ItemStack dust = new ItemStack((ItemLike) EnderLocator.ENDER_DUST);
                dust.setCount(Mth.nextInt(RandomSource.create(),1,4));
                net.neoforged.neoforge.items.ItemHandlerHelper.giveItemToPlayer(context.getPlayer(), dust);
                context.getItemInHand().hurtAndBreak(1,context.getPlayer(),context.getPlayer().getEquipmentSlotForItem(context.getItemInHand()));
            }
            return InteractionResult.SUCCESS;
        }
        else{
            return InteractionResult.PASS;
        }
    }
}
