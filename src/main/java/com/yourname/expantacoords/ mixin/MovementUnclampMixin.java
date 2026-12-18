package com.yourname.expantacoords.mixin;

import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerGamePacketListenerImpl.class)
public abstract class MovementUnclampMixin {
    @Inject(method = "clampHorizontal", at = @At("HEAD"), cancellable = true)
    private static void unclampHorizontal(double d, CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue(Double.isFinite(d) ? d : 0.0);
    }
}
