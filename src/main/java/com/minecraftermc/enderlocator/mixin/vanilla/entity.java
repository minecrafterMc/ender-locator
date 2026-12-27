package com.minecraftermc.enderlocator.mixin.vanilla;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.minecraftermc.enderlocator.item.abstractWaterEventItem;

@Mixin(Entity.class)
public class entity {
    @Inject(method = "updateInWaterStateAndDoWaterCurrentPushing", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;clearFire()V"))
    private void updateInWaterStateAndDoWaterCurrentPushing(CallbackInfo ci){
        Entity entity = (Entity) (Object) this;
        if (entity instanceof ItemEntity itemEntity){
            if (itemEntity.getItem().getItem() instanceof abstractWaterEventItem item){
                if (item.onEnterWater(itemEntity))
                    itemEntity.kill();
            }
        }
    }
}
