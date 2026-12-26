package com.minecraftermc.enderlocator.mixin.tinkers;


import com.minecraftermc.enderlocator.EnderLocator;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.hook.interaction.GeneralInteractionModifierHook;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;
import slimeknights.tconstruct.tools.modules.interaction.sling.SlingTeleportModule;
import com.minecraftermc.enderlocator.spacetimeInstability;

@Mixin(SlingTeleportModule.class)
public class slingTeleportModule {
    @Inject(method = "sling", at = @At(value = "INVOKE", target = "Lslimeknights/tconstruct/library/modifiers/hook/interaction/GeneralInteractionModifierHook;getToolCharge(Lslimeknights/tconstruct/library/tools/nbt/IToolStackView;F)F"))
    private void sling(IToolStackView tool, ModifierEntry modifier, LivingEntity entity, int chargeTime, ModifierEntry activeModifier, CallbackInfo ci){
        if (GeneralInteractionModifierHook.getToolCharge(tool, (float)chargeTime) > 0.1)
            spacetimeInstability.destablilize(entity.position(),entity.level(),2);
    }
}
