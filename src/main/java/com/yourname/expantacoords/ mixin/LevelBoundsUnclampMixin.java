package com.yourname.expantacoords.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Level.class)
public abstract class LevelBoundsUnclampMixin {
    @Inject(method = "isInWorldBounds", at = @At("HEAD"), cancellable = true)
    private static void unclampWorldBounds(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(pos.getY() >= -20000000 && pos.getY() <= 20000000);
    }

    @Inject(method = "isInWorldBoundsHorizontal", at = @At("HEAD"), cancellable = true)
    private static void unclampHorizontalBounds(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }
}
