package com.minecraftermc.enderlocator.item;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import com.minecraftermc.enderlocator.spacetimeInstability;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class sunArtifact extends abstractWaterEventItem {
    public sunArtifact(Properties properties) {
        super(properties);
    }

    @Override
    public boolean onEnterWater(ItemEntity item) {
        if (item.level() instanceof ServerLevel serverLevel){
            if (spacetimeInstability.getStability(item.position(),serverLevel) > 5000){
                serverLevel.setDayTime(serverLevel.dayTime()+10000);
                spacetimeInstability.destablilize(item.position(),serverLevel,-50);
                return true;
            }
            else{
                return false;
            }
        }
        return false;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        if (Screen.hasShiftDown())
            tooltipComponents.add(Component.translatable("tooltip.enderlocator.sun_artifact"));
        else
            tooltipComponents.add(Component.translatable("tooltip.enderlocator.pressShift"));
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
