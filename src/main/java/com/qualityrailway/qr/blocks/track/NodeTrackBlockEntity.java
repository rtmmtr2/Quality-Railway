package com.qualityrailway.qr.blocks.track;

import com.simibubi.create.content.trains.track.BezierConnection;
import com.simibubi.create.content.trains.track.TrackBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class NodeTrackBlockEntity extends TrackBlockEntity {

    private float angle = 0f;
    public boolean isLocked = false;

    public NodeTrackBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public Vec3 getAxis() {
        double rad = Math.toRadians(angle);
        return new Vec3(Math.cos(rad), 0, Math.sin(rad)).normalize();
    }

    public float getAngle() {
        return angle;
    }

    public void setAngle(float angle) {
        this.angle = angle % 360;
        if (this.angle < 0) this.angle += 360;
        this.setChanged();
        this.notifyUpdate();
    }

    @Override
    public void addConnection(BezierConnection connection) {
        super.addConnection(connection);

        if (!isLocked) {
            isLocked = true;
            this.setChanged();

            // ✅ 核心：将方块的 LOCKED 属性设为 true，触发客户端模型瞬间消失
            BlockState state = this.getBlockState();
            if (state.hasProperty(NodeTrackBlock.LOCKED) && !state.getValue(NodeTrackBlock.LOCKED)) {
                this.level.setBlockAndUpdate(this.worldPosition, state.setValue(NodeTrackBlock.LOCKED, true));
            }

            this.notifyUpdate();
        }
    }

    @Override
    protected void write(CompoundTag tag, boolean clientPacket) {
        super.write(tag, clientPacket);
        tag.putFloat("TangentAngle", angle);
        tag.putBoolean("IsLocked", isLocked);
    }

    @Override
    protected void read(CompoundTag tag, boolean clientPacket) {
        super.read(tag, clientPacket);
        if (tag.contains("TangentAngle")) {
            angle = tag.getFloat("TangentAngle");
        }
        if (tag.contains("IsLocked")) {
            isLocked = tag.getBoolean("IsLocked");
        }
    }
}