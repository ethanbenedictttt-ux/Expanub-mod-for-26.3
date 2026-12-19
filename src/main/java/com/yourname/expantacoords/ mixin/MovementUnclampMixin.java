package com.yourname.expantacoords.mixin;

import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ServerGamePacketListenerImpl.class)
public abstract class MovementUnclampMixin {
    @Redirect(
        method = "handleMovePlayer",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/server/network/ServerGamePacketListenerImpl;clampHorizontal(D)D"),
        require = 0
    )
    private double noHorizontalClamp(double val) {
        return Double.isFinite(val) ? val : 0.0;
    }

    @Redirect(
        method = "handleMovePlayer",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;clamp(DDD)D"),
        require = 0
    )
    private double noMthClamp(double val, double min, double max) {
        return (min <= -2.999998E7 && max >= 2.999998E7) ? (Double.isFinite(val) ? val : 0.0) : Math.max(min, Math.min(max, val));
    }
}
