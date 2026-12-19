package com.yourname.expantacoords.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WorldBorder.class)
public abstract class WorldBorderUnclampMixin {
    @Inject(method = "isInsideCloseToBorder", at = @At("HEAD"), cancellable = true, require = 0)
    private void neverCloseToBorder(Entity entity, AABB box, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }

    @Inject(method = "getCollisionShape", at = @At("HEAD"), cancellable = true, require = 0)
    private void noBorderCollision(CallbackInfoReturnable<VoxelShape> cir) {
        cir.setReturnValue(Shapes.empty());
    }

    @Inject(method = "getSize", at = @At("HEAD"), cancellable = true, require = 0)
    private void infiniteBorderSize(CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue(1.0e305);
    }

    @Inject(method = "isWithinBounds(Lnet/minecraft/core/BlockPos;)Z", at = @At("HEAD"), cancellable = true)
    private void allowAllBlocks(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }

    @Inject(method = "isWithinBounds(Lnet/minecraft/world/level/ChunkPos;)Z", at = @At("HEAD"), cancellable = true)
    private void allowAllChunks(ChunkPos pos, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }

    @Inject(method = "isWithinBounds(Lnet/minecraft/world/phys/AABB;)Z", at = @At("HEAD"), cancellable = true)
    private void allowAllBoxes(AABB box, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }

    @Inject(method = "isWithinBounds(DD)Z", at = @At("HEAD"), cancellable = true)
    private void allowAllCoords(double x, double z, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }

    @Inject(method = "getMinX", at = @At("HEAD"), cancellable = true)
    private void uncapMinX(CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue(-1.0e305);
    }

    @Inject(method = "getMaxX", at = @At("HEAD"), cancellable = true)
    private void uncapMaxX(CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue(1.0e305);
    }

    @Inject(method = "getMinZ", at = @At("HEAD"), cancellable = true)
    private void uncapMinZ(CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue(-1.0e305);
    }

    @Inject(method = "getMaxZ", at = @At("HEAD"), cancellable = true)
    private void uncapMaxZ(CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue(1.0e305);
    }

    @Inject(method = "getDistanceToBorder(DD)D", at = @At("HEAD"), cancellable = true)
    private void infiniteDistance(double x, double z, CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue(1.0e305);
    }

    @Inject(method = "clampToBounds(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/core/BlockPos;", at = @At("HEAD"), cancellable = true)
    private void unclampBlockPos(BlockPos pos, CallbackInfoReturnable<BlockPos> cir) {
        cir.setReturnValue(pos);
    }
}
