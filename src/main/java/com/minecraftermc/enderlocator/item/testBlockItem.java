package com.minecraftermc.enderlocator.item;

import com.minecraftermc.enderlocator.EnderLocator;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class testBlockItem extends BlockItem {
    public testBlockItem(Block block, Properties properties) {
        super(block, properties);
    }
    @Override
    protected boolean placeBlock(BlockPlaceContext context, BlockState state) {
        return context.getLevel().setBlock(context.getClickedPos(), Blocks.DIAMOND_BLOCK.defaultBlockState(), 11);
    }
}
