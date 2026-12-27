package com.minecraftermc.enderlocator.item;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import com.minecraftermc.enderlocator.spacetimeInstability;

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
}
