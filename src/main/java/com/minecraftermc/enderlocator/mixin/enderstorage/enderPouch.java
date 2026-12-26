package com.minecraftermc.enderlocator.mixin.enderstorage;

import codechicken.enderstorage.item.ItemEnderPouch;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.minecraftermc.enderlocator.spacetimeInstability;

@Mixin(ItemEnderPouch.class)
public class enderPouch {
    @Inject(method = "use", at = @At(value = "INVOKE", target = "Lcodechicken/enderstorage/manager/EnderStorageManager;getStorage(Lcodechicken/enderstorage/api/Frequency;Lcodechicken/enderstorage/api/StorageType;)Lcodechicken/enderstorage/api/AbstractEnderStorage;"))
    private void use(Level world, Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir){
        spacetimeInstability.destablilize(player.position(),world,5);
    }
}
