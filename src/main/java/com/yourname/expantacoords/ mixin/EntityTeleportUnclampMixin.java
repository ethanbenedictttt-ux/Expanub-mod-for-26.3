package com.yourname.expantacoords.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityTeleportUnclampMixin {
    @Shadow private Vec3 position;
    @Shadow private BlockPos blockPosition;
    @Shadow private ChunkPos chunkPosition;
    @Shadow public abstract void setBoundingBox(AABB box);
    @Shadow protected abstract AABB makeBoundingBox();

    @Inject(method = "setPosRaw", at = @At("TAIL"))
    private void unclampSetPosRawTail(double x, double y, double z, CallbackInfo ci) {
        if (Double.isFinite(x) && Double.isFinite(z) && (Math.abs(x) >= 2.999998E7 || Math.abs(z) >= 2.999998E7)) {
            this.position = new Vec3(x, y, z);
            this.blockPosition = BlockPos.containing(x, y, z);
            this.chunkPosition = new ChunkPos(this.blockPosition.getX() >> 4, this.blockPosition.getZ() >> 4);
            this.setBoundingBox(this.makeBoundingBox());
        }
    }
}
