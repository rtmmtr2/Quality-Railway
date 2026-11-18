package com.qualityrailway.qr.blocks.track;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.simibubi.create.content.trains.track.BezierConnection;
import com.simibubi.create.content.trains.track.TrackRenderer;
import com.simibubi.create.foundation.blockEntity.renderer.SafeBlockEntityRenderer;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class NodeTrackRenderer extends SafeBlockEntityRenderer<NodeTrackBlockEntity> {

    public NodeTrackRenderer(BlockEntityRendererProvider.Context ctx) {}

    @Override
    protected void renderSafe(NodeTrackBlockEntity be, float partialTicks, PoseStack ms,
                              MultiBufferSource buffer, int light, int overlay) {
        Level level = be.getLevel();
        if (level == null) return;

        // 1. 强行接管渲染
        VertexConsumer vb = buffer.getBuffer(RenderType.cutoutMipped());
        for (BezierConnection bc : be.getConnections().values()) {
            // 原版会自动跳过 secondary，绝不会重复渲染
            TrackRenderer.renderBezierTurn(level, bc, ms, vb);
        }

        // 2. 未锁定时画双头箭头
        if (!be.isLocked) {
            VertexConsumer vc = buffer.getBuffer(RenderType.lines());
            Vec3 center = new Vec3(0.5, 0.6, 0.5);
            double len = 2.0;
            Vec3 axis = be.getAxis();

            // 主干光柱
            drawLine(ms, vc, center.subtract(axis.scale(len)), center.add(axis.scale(len)), 1.0f, 1.0f, 1.0f);

            // 两端的箭头
            Vec3 up = new Vec3(0, 0.15, 0);
            Vec3 perp = axis.cross(new Vec3(0, 1, 0)).normalize().scale(0.2);

            Vec3 posEnd = center.add(axis.scale(len));
            drawLine(ms, vc, posEnd, posEnd.subtract(axis.scale(0.4)).add(perp).add(up), 1.0f, 1.0f, 1.0f);
            drawLine(ms, vc, posEnd, posEnd.subtract(axis.scale(0.4)).subtract(perp).add(up), 1.0f, 1.0f, 1.0f);

            Vec3 negEnd = center.subtract(axis.scale(len));
            drawLine(ms, vc, negEnd, negEnd.add(axis.scale(0.4)).add(perp).add(up), 1.0f, 1.0f, 1.0f);
            drawLine(ms, vc, negEnd, negEnd.add(axis.scale(0.4)).subtract(perp).add(up), 1.0f, 1.0f, 1.0f);
        }
    }

    private void drawLine(PoseStack ms, VertexConsumer vc, Vec3 start, Vec3 end, float r, float g, float b) {
        Vec3 dir = end.subtract(start).normalize();
        vc.vertex(ms.last().pose(), (float) start.x, (float) start.y, (float) start.z)
                .color(r, g, b, 1.0f).normal(ms.last().normal(), (float) dir.x, (float) dir.y, (float) dir.z).endVertex();
        vc.vertex(ms.last().pose(), (float) end.x, (float) end.y, (float) end.z)
                .color(r, g, b, 1.0f).normal(ms.last().normal(), (float) dir.x, (float) dir.y, (float) dir.z).endVertex();
    }

    @Override
    public boolean shouldRenderOffScreen(NodeTrackBlockEntity be) { return true; }

    @Override
    public int getViewDistance() { return 96 * 2; }
}