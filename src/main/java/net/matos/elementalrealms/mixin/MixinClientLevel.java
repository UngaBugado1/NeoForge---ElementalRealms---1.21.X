
package net.matos.elementalrealms.mixin;

import net.matos.elementalrealms.worldgen.biome.ModBiomes;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientLevel.class)
public abstract class MixinClientLevel {

    private static final int TERRAVALE_SKY_COLOR = 0xf5bf5b;

    private static final int BLEND_GRID_SIZE = 16;

    @Inject(
            method = "getSkyColor",
            at = @At("RETURN"),
            cancellable = true
    )
    private void elementalrealms$changeTerravaleSkyColor(
            Vec3 position,
            float partialTick,
            CallbackInfoReturnable<Vec3> cir
    ) {
        ClientLevel level = (ClientLevel) (Object) this;

        Vec3 vanillaSkyColor = cir.getReturnValue();

        double biomeBlend = elementalrealms$getBiomeBlend(
                level,
                position
        );

        if (biomeBlend <= 0.0D) {
            return;
        }

        double skyDarkness = level.getSkyDarken(partialTick);

        // Day = green, night = black.
        double daylight = Mth.clamp(
                (skyDarkness - 0.2D) / 0.8D,
                0.0D,
                1.0D
        );

        Vec3 terravaleSkyColor = new Vec3(
                ((TERRAVALE_SKY_COLOR >> 16) & 0xFF)
                        / 255.0D * daylight,

                ((TERRAVALE_SKY_COLOR >> 8) & 0xFF)
                        / 255.0D * daylight,

                (TERRAVALE_SKY_COLOR & 0xFF)
                        / 255.0D * daylight
        );

        cir.setReturnValue(
                new Vec3(
                        Mth.lerp(
                                biomeBlend,
                                vanillaSkyColor.x,
                                terravaleSkyColor.x
                        ),
                        Mth.lerp(
                                biomeBlend,
                                vanillaSkyColor.y,
                                terravaleSkyColor.y
                        ),
                        Mth.lerp(
                                biomeBlend,
                                vanillaSkyColor.z,
                                terravaleSkyColor.z
                        )
                )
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

        double bottomLeft = elementalrealms$isTerravale(
                level, x0, z0, position.y
        );

        double bottomRight = elementalrealms$isTerravale(
                level, x0 + 1, z0, position.y
        );

        double topLeft = elementalrealms$isTerravale(
                level, x0, z0 + 1, position.y
        );

        double topRight = elementalrealms$isTerravale(
                level, x0 + 1, z0 + 1, position.y
        );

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
