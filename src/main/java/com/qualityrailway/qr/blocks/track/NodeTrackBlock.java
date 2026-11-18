package com.qualityrailway.qr.blocks.track;

import java.util.List;

import com.simibubi.create.content.trains.track.TrackBlock;
import com.simibubi.create.content.trains.track.TrackMaterial;
import com.simibubi.create.foundation.utility.VecHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class NodeTrackBlock extends TrackBlock {

    // ✅ 新增：用来记录是否已经连接固化
    public static final BooleanProperty LOCKED = BooleanProperty.create("locked");

    private static final VoxelShape NODE_SHAPE = Block.box(0, 0, 0, 16, 2, 16);

    public NodeTrackBlock(Properties p, TrackMaterial material) {
        super(p, material);
        // 默认未锁定
        this.registerDefaultState(this.defaultBlockState().setValue(LOCKED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder.add(LOCKED));
    }

    // ✅ 核心：根据 LOCKED 状态决定模型是否消失
    @Override
    public RenderShape getRenderShape(BlockState state) {
        return state.getValue(LOCKED) ? RenderShape.INVISIBLE : super.getRenderShape(state);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return NODE_SHAPE;
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    public List<Vec3> getTrackAxes(BlockGetter world, BlockPos pos, BlockState state) {
        if (world.getBlockEntity(pos) instanceof NodeTrackBlockEntity be) {
            return List.of(be.getAxis());
        }
        return super.getTrackAxes(world, pos, state);
    }

    @Override
    public Vec3 getCurveStart(BlockGetter world, BlockPos pos, BlockState state, Vec3 axis) {
        return VecHelper.getCenterOf(pos).add(0, -0.5f, 0);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return super.getStateForPlacement(ctx)
                .setValue(TrackBlock.HAS_BE, true)
                .setValue(LOCKED, false); // 放置时是未锁定状态，模型可见
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return AllTracks.NODE_TRACK_BE.get().create(pos, state);
    }

    @Override
    public InteractionResult onWrenched(BlockState state, UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();

        if (level.getBlockEntity(pos) instanceof NodeTrackBlockEntity be) {
            // 双重保险：既查 BE 也查 BlockState
            if (be.isLocked || state.getValue(LOCKED)) {
                if (!level.isClientSide && player != null) {
                    player.displayClientMessage(Component.literal("§c节点已连接固化，无法调节！"), true);
                }
                return InteractionResult.FAIL;
            }

            if (!level.isClientSide && player != null) {
                float delta = player.isShiftKeyDown() ? -22.5f : 22.5f;
                if (net.minecraft.client.gui.screens.Screen.hasControlDown()) {
                    delta = player.isShiftKeyDown() ? -5.625f : 5.625f;
                }

                be.setAngle(be.getAngle() + delta);

                String angleStr = String.format("%.3f", be.getAngle());
                player.displayClientMessage(
                        Component.literal("§e当前轴线角度: §a" + angleStr + "°"),
                        true
                );
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        // 只有在彻底被破坏（变成了其他方块）时，才移除 BE
        if (state.getBlock() != newState.getBlock() && !(newState.getBlock() instanceof TrackBlock)) {
            if (level.getBlockEntity(pos) instanceof NodeTrackBlockEntity) {
                level.removeBlockEntity(pos);
            }
        }
        super.onRemove(state, level, pos, newState, isMoving);
    }
}