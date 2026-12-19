package com.yourname.expantacoords.mixin;

import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ServerGamePacketListenerImpl.class)
public abstract class MovementUnclampMixin {
    @Redirect(
        method = "*",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;clamp(DDD)D"),
        require = 0
    )
    private double unclampMthServer(double value, double min, double max) {
        if (min <= -2.9999984E7 && max >= 2.9999984E7) {
            return Double.isFinite(value) ? value : 0.0;
        }
        return Math.max(min, Math.min(max, value));
    }

    @Redirect(
        method = "*",
        at = @At(value = "INVOKE", target = "Ljava/lang/Math;clamp(DDD)D"),
        require = 0
    )
    private double unclampMathServer(double value, double min, double max) {
        if (min <= -2.9999984E7 && max >= 2.9999984E7) {
            return Double.isFinite(value) ? value : 0.0;
        }
        return Math.max(min, Math.min(max, value));
    }
}
