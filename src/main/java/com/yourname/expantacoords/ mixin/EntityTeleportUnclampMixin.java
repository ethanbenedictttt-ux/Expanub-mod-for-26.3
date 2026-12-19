package com.yourname.expantacoords.mixin;

import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityTeleportUnclampMixin {
    @Inject(method = "setPos(DDD)V", at = @At("HEAD"), cancellable = true)
    private void bypassSetPosClamp(double x, double y, double z, CallbackInfo ci) {
        if (Math.abs(x) > 2.999998E7 || Math.abs(z) > 2.999998E7) {
            ((Entity) (Object) this).setPosRaw(
                Double.isFinite(x) ? x : 0.0,
                Double.isFinite(y) ? y : 0.0,
                Double.isFinite(z) ? z : 0.0
            );
            ci.cancel();
        }
    }
}
