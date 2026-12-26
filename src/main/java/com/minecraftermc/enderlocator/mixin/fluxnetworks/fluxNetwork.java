package com.minecraftermc.enderlocator.mixin.fluxnetworks;

import com.minecraftermc.enderlocator.EnderLocator;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sonar.fluxnetworks.api.device.IFluxDevice;
import sonar.fluxnetworks.common.connection.FluxNetwork;
import com.minecraftermc.enderlocator.spacetimeInstability;
import sonar.fluxnetworks.common.device.TileFluxDevice;
@Mixin(TileFluxDevice.class)
public class fluxNetwork {
    @Unique
    private static final long RFInterval = 1000000;
    private long PassedRF = 0;
    @Inject(method = "onServerTick", at = @At(value = "HEAD"))
    private void onEndServerTick(CallbackInfo ci){
        TileFluxDevice tDevice = (TileFluxDevice) (Object) this;
        FluxNetwork network = ((tileFluxDeviceAccessor) tDevice).network();
        PassedRF += network.getStatistics().energyInput;
        if (PassedRF >= RFInterval){
            PassedRF = 0;
            for (int i = 0; i < network.getAllConnections().size(); i++) {
                IFluxDevice device = (IFluxDevice) network.getAllConnections().toArray()[i];
                spacetimeInstability.destablilize(device.getGlobalPos().pos(), ServerLifecycleHooks.getCurrentServer().getLevel(device.getGlobalPos().dimension()),1);
            }

        }
    }
}
