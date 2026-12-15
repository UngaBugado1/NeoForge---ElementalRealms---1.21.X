
package net.matos.elementalrealms.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.matos.elementalrealms.worldgen.biome.ModBiomes;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FogRenderer.class)
public abstract class MixinFogRenderer {

    private static final int TERRAVALE_FOG_COLOR = 0xE5F084;

    private static final int BLEND_GRID_SIZE = 16;

    @Shadow
    private static float fogRed;

    @Shadow
    private static float fogGreen;

    @Shadow
    private static float fogBlue;

    @Inject(
            method = "setupColor",
            at = @At("TAIL")
    )
    private static void elementalrealms$changeTerravaleFogColor(
            Camera camera,
            float partialTicks,
            ClientLevel level,
            int renderDistanceChunks,
            float bossColorModifier,
            CallbackInfo ci
    ) {
        if (camera.getFluidInCamera() != FogType.NONE) {
            return;
        }

        double biomeBlend = elementalrealms$getBiomeBlend(
                level,
                camera.getPosition()
        );

        if (biomeBlend <= 0.0D) {
            return;
        }

        float targetRed =
                ((TERRAVALE_FOG_COLOR >> 16) & 0xFF) / 255.0F;

        float targetGreen =
                ((TERRAVALE_FOG_COLOR >> 8) & 0xFF) / 255.0F;

        float targetBlue =
                (TERRAVALE_FOG_COLOR & 0xFF) / 255.0F;

        // Gradually blend vanilla fog into Terravale fog.
        fogRed = Mth.lerp(
                (float) biomeBlend,
                fogRed,
                targetRed
        );

        fogGreen = Mth.lerp(
                (float) biomeBlend,
                fogGreen,
                targetGreen
        );

        fogBlue = Mth.lerp(
                (float) biomeBlend,
                fogBlue,
                targetBlue
        );

        RenderSystem.clearColor(
                fogRed,
                fogGreen,
                fogBlue,
                0.0F
        );
    }

    private static double elementalrealms$getBiomeBlend(
            ClientLevel level,
            Vec3 position
    ) {
        double gridX =
                (position.x - BLEND_GRID_SIZE / 2.0D)
                        / BLEND_GRID_SIZE;

        double gridZ =
                (position.z - BLEND_GRID_SIZE / 2.0D)
                        / BLEND_GRID_SIZE;

        int x0 = (int) Math.floor(gridX);
        int z0 = (int) Math.floor(gridZ);

        double xBlend = gridX - x0;
        double zBlend = gridZ - z0;

        xBlend = xBlend * xBlend * (3.0D - 2.0D * xBlend);
        zBlend = zBlend * zBlend * (3.0D - 2.0D * zBlend);

        double bottomLeft =
                elementalrealms$isTerravale(level, x0, z0, position.y);

        double bottomRight =
                elementalrealms$isTerravale(level, x0 + 1, z0, position.y);

        double topLeft =
                elementalrealms$isTerravale(level, x0, z0 + 1, position.y);

        double topRight =
                elementalrealms$isTerravale(level, x0 + 1, z0 + 1, position.y);

        double bottom = Mth.lerp(xBlend, bottomLeft, bottomRight);
        double top = Mth.lerp(xBlend, topLeft, topRight);

        return Mth.clamp(
                Mth.lerp(zBlend, bottom, top),
                0.0D,
                1.0D
        );
    }

    private static double elementalrealms$isTerravale(
            ClientLevel level,
            int gridX,
            int gridZ,
            double y
    ) {
        int sampleX =
                gridX * BLEND_GRID_SIZE + BLEND_GRID_SIZE / 2;

        int sampleZ =
                gridZ * BLEND_GRID_SIZE + BLEND_GRID_SIZE / 2;

        return level.getBiome(
                BlockPos.containing(sampleX, y, sampleZ)
        ).is(ModBiomes.TERRAVALE) ? 1.0D : 0.0D;
    }
}
