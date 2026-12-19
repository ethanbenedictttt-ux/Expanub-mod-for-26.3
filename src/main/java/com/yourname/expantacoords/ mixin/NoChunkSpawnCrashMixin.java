package com.yourname.expantacoords.mixin;

import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.NaturalSpawner;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(NaturalSpawner.class)
public abstract class NoChunkSpawnCrashMixin {
    @Inject(method = "spawnMobsForChunkGeneration", at = @At("HEAD"), cancellable = true)
    private static void skipFarChunkSpawns(WorldGenRegion region, net.minecraft.core.Holder<?> biome, net.minecraft.world.level.ChunkPos pos, net.minecraft.util.RandomSource random, CallbackInfo ci) {
        if (Math.abs(pos.x()) > 1800000 || Math.abs(pos.z()) > 1800000) {
            ci.cancel();
        }
    }
}
