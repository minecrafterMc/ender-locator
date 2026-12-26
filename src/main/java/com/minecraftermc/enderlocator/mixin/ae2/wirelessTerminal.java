package com.minecraftermc.enderlocator.mixin.ae2;

import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.menu.locator.ItemMenuHostLocator;
import com.minecraftermc.enderlocator.EnderLocator;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.minecraftermc.enderlocator.spacetimeInstability;

@Mixin(WirelessTerminalItem.class)
public class wirelessTerminal {
    @Inject(method = "use", at = @At(value = "RETURN"))
    private void use(Level level, Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir){
        if (cir.getReturnValue().getResult() == InteractionResult.CONSUME){
            spacetimeInstability.destablilize(player.position(),level,5);
        }
    }

    @Inject(method = "Lappeng/items/tools/powered/WirelessTerminalItem;openFromInventory(Lnet/minecraft/world/entity/player/Player;Lappeng/menu/locator/ItemMenuHostLocator;Z)Z", at = @At(value = "RETURN"))
    private void openFromInventory(Player player, ItemMenuHostLocator locator, boolean returningFromSubmenu, CallbackInfoReturnable<Boolean> cir){
        if (cir.getReturnValue()){
            spacetimeInstability.destablilize(player.position(),player.level(),5);
        }
    }
}
