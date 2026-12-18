
package net.matos.elementalrealms.worldgen.feature;

import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.WorldGenLevel;

import java.util.HashSet;
import java.util.Set;

public class AncientRootsFeature extends Feature<NoneFeatureConfiguration> {

    private static final int MIN_STRANDS = 4;
    private static final int MAX_STRANDS = 7;

    private static final int MIN_HEIGHT = 2;
    private static final int MAX_HEIGHT = 7;

    private static final int SPREAD = 3;

    public AncientRootsFeature(
            com.mojang.serialization.Codec<NoneFeatureConfiguration> codec
    ) {
        super(codec);
    }

    @Override
    public boolean place(
            FeaturePlaceContext<NoneFeatureConfiguration> context
    ) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();

        var random = context.random();

        if (random.nextFloat() > 0.25F) {
            return false;
        }

        int strandAttempts =
                MIN_STRANDS + random.nextInt(MAX_STRANDS - MIN_STRANDS + 1);

        Set<BlockPos> usedPositions = new HashSet<>();

        int placed = 0;

        for (int i = 0; i < strandAttempts; i++) {

            int offsetX = random.nextInt(SPREAD * 2 + 1) - SPREAD;
            int offsetZ = random.nextInt(SPREAD * 2 + 1) - SPREAD;

            BlockPos base = origin.offset(offsetX, 0, offsetZ);

            // Never place two strands in the same position.
            if (!usedPositions.add(base)) {
                continue;
            }

            // Ancient Roots must grow above moss.
            if (!level.getBlockState(base.below()).is(Blocks.MOSS_BLOCK)) {
                continue;
            }

            int height =
                    MIN_HEIGHT + random.nextInt(MAX_HEIGHT - MIN_HEIGHT + 1);

            // Check that the entire strand has room.
            boolean canPlace = true;

            for (int y = 0; y < height; y++) {
                if (!level.isEmptyBlock(base.above(y))) {
                    canPlace = false;
                    break;
                }
            }

            if (!canPlace) {
                continue;
            }

            // Place body blocks.
            for (int y = 0; y < height - 1; y++) {
                level.setBlock(
                        base.above(y),
                        ModBlocks.ANCIENT_ROOTS_PLANT.get().defaultBlockState(),
                        2
                );
            }

            // Place the growing head at the top.
            level.setBlock(
                    base.above(height - 1),
                    ModBlocks.ANCIENT_ROOTS.get().defaultBlockState(),
                    2
            );

            placed++;
        }

        return placed > 0;
    }
}
