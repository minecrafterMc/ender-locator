package com.minecraftermc.enderlocator.mixin.ae2;

import appeng.block.qnb.QuantumLinkChamberBlock;
import appeng.blockentity.qnb.QuantumBridgeBlockEntity;
import appeng.util.inv.AppEngInternalInventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.minecraftermc.enderlocator.spacetimeInstability;

@Mixin(QuantumBridgeBlockEntity.class)
public class quantumLinkChamber {
    @Inject(method = "onChangeInventory", at = @At(value = "HEAD"))
    private void onChangeInventory(AppEngInternalInventory inv, int slot, CallbackInfo ci){
        QuantumBridgeBlockEntity qbbe = (QuantumBridgeBlockEntity) (Object) this;
        spacetimeInstability.destablilize(qbbe.getBlockPos(),qbbe.getLevel(),50);
    }
}
