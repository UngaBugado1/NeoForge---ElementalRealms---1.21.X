
package net.matos.elementalrealms.client.renderer.blockentity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.matos.elementalrealms.block.entity.AncientLightBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;

public class AncientLightBlockEntityRenderer implements BlockEntityRenderer<AncientLightBlockEntity> {

    public AncientLightBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(AncientLightBlockEntity light, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight, int packedOverlay) {

        if (light.getLevel() == null) {
            return;
        }

        float time = light.getLevel().getGameTime() + partialTick;

        float rotation = light.getRotationOffset() + time * light.getRotationSpeed() * 0.35F;
        float pulse = 0.9F + (float) Math.sin(time * 0.08F) * 0.1F;

        poseStack.pushPose();
        poseStack.translate(0.5F, 0.5F, 0.5F);
        poseStack.mulPose(Minecraft.getInstance().getEntityRenderDispatcher().cameraOrientation());

        VertexConsumer vertices = buffer.getBuffer(RenderType.lightning());

        int rayCount = light.getRayCount();

        for (int i = 0; i < rayCount; i++) {
            float wave = (float) Math.sin(time * 0.06F + i * 1.9F);

            float length = (3.2F + wave * 0.8F) * pulse;
            float width = (0.30F + 0.08F * Math.abs((float) Math.cos(time * 0.04F + i))) * pulse;

            float angle = rotation + i * (360.0F / rayCount);

            poseStack.pushPose();
            poseStack.mulPose(Axis.ZN.rotationDegrees(angle));

            PoseStack.Pose pose = poseStack.last();

            vertices.addVertex(pose, 0.0F, 0.0F, 0.0F)
                    .setColor(255, 247, 205, 245);

            vertices.addVertex(pose, -width, length, 0.0F)
                    .setColor(222, 166, 65, 0);

            vertices.addVertex(pose, width, length, 0.0F)
                    .setColor(222, 166, 65, 0);

            vertices.addVertex(pose, -width, length, 0.0F)
                    .setColor(222, 166, 65, 0);

            poseStack.popPose();
        }

        poseStack.popPose();
    }

    @Override
    public boolean shouldRenderOffScreen(AncientLightBlockEntity blockEntity) {
        return true;
    }

    @Override
    public int getViewDistance() {
        return 128;
    }
}
