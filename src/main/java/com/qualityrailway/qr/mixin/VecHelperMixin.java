package com.qualityrailway.qr.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.simibubi.create.foundation.utility.VecHelper;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = VecHelper.class, remap = false)
public class VecHelperMixin {

    // 拦截原版的交点计算
    @ModifyReturnValue(
            method = "intersect(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/core/Direction$Axis;)[D",
            at = @At("RETURN")
    )
    private static double[] qr$forceParallelWhenNegative(double[] original, Vec3 p1, Vec3 p2, Vec3 d1, Vec3 d2, Axis axis) {
        // 如果交点算出来是负数，说明轨道太近或者角度太偏
        // 我们直接返回 null，骗原版说“没算出交点，它们平行了！”
        if (original != null) {
            if (original[0] < 0 || original[1] < 0) {
                return null;
            }
        }
        return original;
    }
}