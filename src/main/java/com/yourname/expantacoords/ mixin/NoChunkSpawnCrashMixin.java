package com.yourname.expantacoords.mixin;

import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WorldGenRegion.class)
public abstract class NoChunkSpawnCrashMixin {
    @Shadow @Final private ChunkAccess center;
    @Shadow public abstract boolean hasChunk(int x, int z);

    @Inject(method = "getChunk(IILnet/minecraft/world/level/chunk/status/ChunkStatus;Z)Lnet/minecraft/world/level/chunk/ChunkAccess;", at = @At("HEAD"), cancellable = true)
    private void preventOutOfBoundsCrash(int x, int z, ChunkStatus status, boolean nonNull, CallbackInfoReturnable<ChunkAccess> cir) {
        if (nonNull && !this.hasChunk(x, z)) {
            cir.setReturnValue(this.center);
        }
    }
}
