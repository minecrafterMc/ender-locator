package com.minecraftermc.enderlocator.item;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import com.minecraftermc.enderlocator.spacetimeInstability;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class enderDust extends abstractWaterEventItem {
    public enderDust(Properties properties) {
        super(properties);
    }

    @Override
    public boolean onEnterWater(ItemEntity item) {
        spacetimeInstability.destablilize(item.blockPosition(),item.level(),-10 * item.getItem().getCount());
        return true;
    }

    @Override
    public void onDestroyed(ItemEntity itemEntity, DamageSource damageSource) {
        spacetimeInstability.destablilize(itemEntity.blockPosition(),itemEntity.level(),-5 * itemEntity.getItem().getCount());
    }
    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        if (Screen.hasShiftDown())
            tooltipComponents.add(Component.translatable("tooltip.enderlocator.ender_dust"));
        else
            tooltipComponents.add(Component.translatable("tooltip.enderlocator.pressShift"));
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
