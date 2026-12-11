package net.matos.elementalrealms.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.entity.custom.MossbackToadEntity;
import net.matos.elementalrealms.entity.custom.TectoraxEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class TectoraxRenderer extends MobRenderer<TectoraxEntity, TectoraxModel> {
    public TectoraxRenderer(EntityRendererProvider.Context context) {
        super(context, new TectoraxModel(context.bakeLayer(ModModelLayers.TECTORAX)), 0.8f);
    }

    @Override
    public ResourceLocation getTextureLocation(TectoraxEntity pEntity) {
        return ResourceLocation.fromNamespaceAndPath(ElementalRealms.MOD_ID, "textures/entity/tectorax/tectorax.png");
    }

    @Override
    public void render(TectoraxEntity entity, float entityYaw, float partialTicks, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight) {
        if(entity.isBaby())
        {
            poseStack.scale(0.5f,0.5f, 0.5f);
        }

        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }
}
