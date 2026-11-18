package com.qualityrailway.qr.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.qualityrailway.qr.blocks.track.NodeTrackBlock;
import com.simibubi.create.content.trains.track.TrackPlacement;
import com.simibubi.create.foundation.utility.VecHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = TrackPlacement.class, remap = false)
public class TrackPlacementMixin {

    // 1. 放宽角度限制
    @ModifyConstant(method = "tryConnect", constant = @Constant(floatValue = 60.0f))
    private static float qr$minAngle(float original) { return 1.0f; }

    @ModifyConstant(method = "tryConnect", constant = @Constant(floatValue = 300.0f))
    private static float qr$maxAngle(float original) { return 359.0f; }

    // 2. 强制走曲线 (只对节点生效)
    @ModifyVariable(
            method = "tryConnect",
            at = @At(value = "STORE", ordinal = 1),
            name = "skipCurve"
    )
    private static boolean qr$forceBezierForNodeOnly(
            boolean original,
            @Local(argsOnly = true) Level level,
            @Local(argsOnly = true) BlockState state2,
            @Local(argsOnly = true) ItemStack stack
    ) {
        if (level == null || stack == null) return original;

        CompoundTag itemTag = stack.getTag();
        if (itemTag == null || !itemTag.contains("ConnectingFrom")) return original;
        BlockPos pos1 = NbtUtils.readBlockPos(itemTag.getCompound("ConnectingFrom").getCompound("Pos"));
        BlockState state1 = level.getBlockState(pos1);

        if (state1.getBlock() instanceof NodeTrackBlock || state2.getBlock() instanceof NodeTrackBlock) {
            return false; // 强制曲线
        }
        return original;
    }

    // 3. 锁定起点坐标
    @ModifyVariable(method = "placeTracks", at = @At("HEAD"), ordinal = 0)
    private static BlockPos qr$fixTargetPos1(BlockPos original, Level level, TrackPlacement.PlacementInfo info) {
        if (info == null || level == null) return original;
        PlacementInfoAccessor accessor = (PlacementInfoAccessor) (Object) info;
        BlockPos pos1 = accessor.getPos1();
        if (pos1 != null && level.getBlockState(pos1).getBlock() instanceof NodeTrackBlock) {
            if (accessor.getCurve() != null) {
                accessor.getCurve().tePositions.setFirst(pos1);
                accessor.getCurve().starts.setFirst(VecHelper.getCenterOf(pos1).add(0, -0.5, 0));
            }
            return pos1;
        }
        return original;
    }

    // 4. 锁定终点坐标
    @ModifyVariable(method = "placeTracks", at = @At("HEAD"), ordinal = 1)
    private static BlockPos qr$fixTargetPos2(BlockPos original, Level level, TrackPlacement.PlacementInfo info) {
        if (info == null || level == null) return original;
        PlacementInfoAccessor accessor = (PlacementInfoAccessor) (Object) info;
        BlockPos pos2 = accessor.getPos2();
        if (pos2 != null && level.getBlockState(pos2).getBlock() instanceof NodeTrackBlock) {
            if (accessor.getCurve() != null) {
                accessor.getCurve().tePositions.setSecond(pos2);
                accessor.getCurve().starts.setSecond(VecHelper.getCenterOf(pos2).add(0, -0.5, 0));
            }
            return pos2;
        }
        return original;
    }
}