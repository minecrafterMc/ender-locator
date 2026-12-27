package com.minecraftermc.enderlocator.item;

import com.minecraftermc.enderlocator.EnderLocator;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import com.minecraftermc.enderlocator.spacetimeInstability;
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
}
