package com.yourname.expantacoords.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityTeleportUnclampMixin {
    @Shadow private Vec3 position;

    @Inject(method = "setPos(DDD)V", at = @At("RETURN"))
    private void forceUnclampedPos(double x, double y, double z, CallbackInfo ci) {
        if (Double.isFinite(x) && Double.isFinite(z) && (Math.abs(x) >= 2.999998E7 || Math.abs(z) >= 2.999998E7)) {
            this.position = new Vec3(x, y, z);
        }
    }
}
