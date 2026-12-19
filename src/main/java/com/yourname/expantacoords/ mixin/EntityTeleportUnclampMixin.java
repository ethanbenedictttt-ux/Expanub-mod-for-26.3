package com.yourname.expantacoords.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Entity.class)
public abstract class EntityTeleportUnclampMixin {
    @Shadow private Vec3 position;

    @Redirect(
        method = "setPosRaw",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;clamp(DDD)D"),
        require = 0
    )
    private double unclampRawMth(double value, double min, double max) {
        return Double.isFinite(value) ? value : 0.0;
    }

    @Redirect(
        method = "setPosRaw",
        at = @At(value = "INVOKE", target = "Ljava/lang/Math;clamp(DDD)D"),
        require = 0
    )
    private double unclampRawMath(double value, double min, double max) {
        return Double.isFinite(value) ? value : 0.0;
    }
}
