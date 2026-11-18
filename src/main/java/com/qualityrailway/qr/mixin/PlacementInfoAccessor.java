package com.qualityrailway.qr.mixin;

import com.simibubi.create.content.trains.track.BezierConnection;
import com.simibubi.create.content.trains.track.TrackPlacement;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(TrackPlacement.PlacementInfo.class)
public interface PlacementInfoAccessor {
    @Accessor("pos1")
    BlockPos getPos1();

    @Accessor("pos1")
    void setPos1(BlockPos pos1);

    @Accessor("pos2")
    BlockPos getPos2();

    @Accessor("pos2")
    void setPos2(BlockPos pos2);

    @Accessor("curve")
    BezierConnection getCurve();
}