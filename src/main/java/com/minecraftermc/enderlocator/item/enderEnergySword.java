package com.minecraftermc.enderlocator.item;

import com.minecraftermc.enderlocator.EnderLocator;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import com.minecraftermc.enderlocator.spacetimeInstability;
import net.neoforged.neoforge.common.SimpleTier;
import net.neoforged.neoforge.common.Tags;

import java.util.List;

public class enderEnergySword extends SwordItem {
    private final float maxBonusDamage = 17;
    private final float minEnergy = 5000;
    private final float maxEnergy = 20000;

    public enderEnergySword(Properties properties) {
        super(new SimpleTier(
                Tags.Blocks.COBBLESTONES, 2000, 2.4f, 1, 1, () -> Ingredient.of(EnderLocator.ENDER_DUST)
        ), properties);
    }

    public static ItemAttributeModifiers createAttributes() {
        return ItemAttributeModifiers.builder().add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, (double)5.0F, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND).add(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, (double)-2.4F, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND).build();
    }

    public static Tool createToolProperties() {
        return new Tool(List.of(), 1.0F, 2);
    }

    public boolean canAttackBlock(BlockState state, Level level, BlockPos pos, Player player) {
        return !player.isCreative();
    }

    @Override
    public float getAttackDamageBonus(Entity target, float damage, DamageSource damageSource) {
        if (target.level().isClientSide()){
            return 0f;
        }
        float energy = spacetimeInstability.getStability(target.position(), (ServerLevel) target.level());
        float bonus = 0;
        float energyFactor = (energy - minEnergy) / (maxEnergy - minEnergy);
        if (energy > minEnergy && energy < maxEnergy){
            bonus += energyFactor * maxBonusDamage;
        }
        else if (energy > maxEnergy) {
            bonus = maxBonusDamage;
        }
        if (damageSource.getDirectEntity() instanceof ServerPlayer player){
            bonus *= player.getAttackStrengthScale(1);
            
        }
        return bonus;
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
