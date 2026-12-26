package com.minecraftermc.enderlocator.mixin.fluxnetworks;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.gen.Accessor;
import sonar.fluxnetworks.common.connection.FluxNetwork;
import sonar.fluxnetworks.common.device.TileFluxDevice;

@Mixin(TileFluxDevice.class)
public interface tileFluxDeviceAccessor {

    @Accessor("mNetwork")
    public FluxNetwork network();
}
