
package net.matos.elementalrealms.worldgen.feature;

import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class DenseTerraiteFormationFeature extends Feature<NoneFeatureConfiguration> {

    public DenseTerraiteFormationFeature(
            com.mojang.serialization.Codec<NoneFeatureConfiguration> codec
    ) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        // Formations must generate directly above moss.
        if (!level.getBlockState(origin.below()).is(Blocks.MOSS_BLOCK)) {
            return false;
        }

        if (!level.isEmptyBlock(origin)) {
            return false;
        }

        // Boulders are more common than spires.
        if (random.nextFloat() < 0.65F) {
            return placeBoulder(level, origin, random);
        }

        return placeSpire(level, origin, random);
    }

    private boolean placeBoulder(
            WorldGenLevel level,
            BlockPos origin,
            RandomSource random
    ) {
        int radiusX = 2 + random.nextInt(2);
        int radiusZ = 2 + random.nextInt(2);
        int height = 2 + random.nextInt(2);

        boolean placed = false;

        for (int y = 0; y <= height; y++) {
            float normalizedY = (y + 0.35F) / (height + 0.65F);

            float layerRadius = (float) Math.sqrt(
                    Math.max(0.0F, 1.0F - normalizedY * normalizedY)
            );

            float variation = 0.85F + random.nextFloat() * 0.3F;

            float currentRadiusX = radiusX * layerRadius * variation;
            float currentRadiusZ = radiusZ * layerRadius * variation;

            for (int x = -radiusX; x <= radiusX; x++) {
                for (int z = -radiusZ; z <= radiusZ; z++) {

                    float distance =
                            (x * x) / (currentRadiusX * currentRadiusX)
                                    + (z * z) / (currentRadiusZ * currentRadiusZ);

                    if (distance > 1.0F) {
                        continue;
                    }

                    BlockPos target = origin.offset(x, y, z);

                    if (level.isEmptyBlock(target)) {
                        level.setBlock(
                                target,
                                ModBlocks.DENSE_TERRAITE.get().defaultBlockState(),
                                2
                        );

                        placed = true;
                    }
                }
            }
        }

        return placed;
    }

    private boolean placeSpire(
            WorldGenLevel level,
            BlockPos origin,
            RandomSource random
    ) {
        int height = 5 + random.nextInt(5);
        int baseRadius = 2 + random.nextInt(2);

        int directionX = random.nextInt(3) - 1;
        int directionZ = random.nextInt(3) - 1;

        boolean placed = false;

        for (int y = 0; y <= height; y++) {
            float taper = 1.0F - (float) y / (height + 1);
            float radius = Math.max(0.65F, baseRadius * taper);

            float variation = 0.85F + random.nextFloat() * 0.3F;
            float currentRadius = radius * variation;

            int offsetX = (y / 3) * directionX;
            int offsetZ = (y / 3) * directionZ;

            for (int x = -baseRadius; x <= baseRadius; x++) {
                for (int z = -baseRadius; z <= baseRadius; z++) {

                    float distance =
                            (x * x + z * z)
                                    / (currentRadius * currentRadius);

                    if (distance > 1.0F) {
                        continue;
                    }

                    BlockPos target = origin.offset(
                            x + offsetX,
                            y,
                            z + offsetZ
                    );

                    if (level.isEmptyBlock(target)) {
                        level.setBlock(
                                target,
                                ModBlocks.DENSE_TERRAITE.get().defaultBlockState(),
                                2
                        );

                        placed = true;
                    }
                }
            }
        }

        return placed;
    }
}
