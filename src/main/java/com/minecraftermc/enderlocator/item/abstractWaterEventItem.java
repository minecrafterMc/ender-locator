package com.minecraftermc.enderlocator.item;

import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;

public abstract class abstractWaterEventItem extends Item {
    public abstractWaterEventItem(Properties properties) {
        super(properties);
    }
    public abstract boolean onEnterWater(ItemEntity item);
}
