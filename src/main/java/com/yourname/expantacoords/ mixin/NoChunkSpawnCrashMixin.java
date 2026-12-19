package com.yourname.expantacoords.mixin;

import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(NoiseBasedChunkGenerator.class)
public abstract class NoChunkSpawnCrashMixin {
    @Inject(method = "spawnOriginalMobs", at = @At("HEAD"), cancellable = true)
    private void skipFarMobSpawns(WorldGenRegion region, CallbackInfo ci) {
        if (Math.abs(region.getCenter().x()) > 1800000 || Math.abs(region.getCenter().z()) > 1800000) {
            ci.cancel();
        }
    }
}
