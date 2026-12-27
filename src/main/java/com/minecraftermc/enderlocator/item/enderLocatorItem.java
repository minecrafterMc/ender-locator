package com.minecraftermc.enderlocator.item;

import com.minecraftermc.enderlocator.EnderLocator;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.monster.Endermite;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.item.BrushItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import com.minecraftermc.enderlocator.spacetimeInstability;

import java.util.List;

public class enderLocatorItem extends Item {
    public enderLocatorItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand){
        if (!level.isClientSide()){
            spacetimeInstability instability = com.minecraftermc.enderlocator.spacetimeInstability.create(level.getServer().getLevel(level.dimension()));
//            EnderLocator.LOGGER.debug(String.valueOf(instability.getStability(player.position())));
            player.displayClientMessage(Component.literal(
                    ("Ender energy between x {1} and {2}, z {3} and {4}: {5}")
                            .replace("{1}", String.valueOf(getSquareCoordinates((int)player.position().x)))
                            .replace("{2}", String.valueOf(getSquareCoordinates((int)player.position().x,1)))
                            .replace ("{3}",String.valueOf(getSquareCoordinates((int)player.position().z)))
                            .replace("{4}",String.valueOf(getSquareCoordinates((int)player.position().z,1)))
                            .replace("{5}",String.valueOf(instability.getStability(player.position())))
                    ),true);
            player.getItemInHand(usedHand).hurtAndBreak(1,player,player.getEquipmentSlotForItem(player.getItemInHand(usedHand)));
        }
        return InteractionResultHolder.success(player.getItemInHand(usedHand));
    }
    public static int getSquareCoordinates(double x){
        return (int) (x - (x % spacetimeInstability.squareSize));
    }
    public static int getSquareCoordinates(double x,int additional){
        if (x > 0.0)
            return (int) (x - (x % spacetimeInstability.squareSize) + additional * spacetimeInstability.squareSize);
        else
            return (int) (x - (x % spacetimeInstability.squareSize) - additional * spacetimeInstability.squareSize);
    }
    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        if (Screen.hasShiftDown())
            tooltipComponents.add(Component.translatable("tooltip.enderlocator.ender_locator"));
        else
            tooltipComponents.add(Component.translatable("tooltip.enderlocator.pressShift"));
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
