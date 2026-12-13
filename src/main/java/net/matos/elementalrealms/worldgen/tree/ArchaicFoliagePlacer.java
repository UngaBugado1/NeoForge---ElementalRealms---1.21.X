
package net.matos.elementalrealms.worldgen.tree;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;

public class ArchaicFoliagePlacer extends FoliagePlacer {

    public static final MapCodec<ArchaicFoliagePlacer> CODEC =
            RecordCodecBuilder.mapCodec(instance ->
                    foliagePlacerParts(instance).apply(instance, ArchaicFoliagePlacer::new));

    public ArchaicFoliagePlacer(IntProvider radius, IntProvider offset) {
        super(radius, offset);
    }

    @Override
    protected FoliagePlacerType<?> type() {
        return ModFoliagePlacers.ARCHAIC_FOLIAGE_PLACER.get();
    }

    @Override
    protected void createFoliage(
            LevelSimulatedReader level,
            FoliageSetter foliageSetter,
            RandomSource random,
            TreeConfiguration config,
            int maxFreeTreeHeight,
            FoliageAttachment attachment,
            int foliageHeight,
            int foliageRadius,
            int offset
    ) {
        // Move the foliage slightly closer to the branch.
        BlockPos center = attachment.pos().above(offset);

        int radiusX = Math.max(2, foliageRadius + 1);
        int radiusZ = Math.max(2, foliageRadius);

        double stretchX = 0.85 + random.nextDouble() * 0.3;
        double stretchZ = 0.85 + random.nextDouble() * 0.3;

        int actualRadiusX = Math.max(2, (int) Math.round(radiusX * stretchX));
        int actualRadiusZ = Math.max(2, (int) Math.round(radiusZ * stretchZ));

        // Three layers, with a slightly fuller underside.
        for (int layer = -1; layer <= 1; layer++) {

            int layerRadiusX = layer == 0
                    ? actualRadiusX
                    : Math.max(1, actualRadiusX - 1);

            int layerRadiusZ = layer == 0
                    ? actualRadiusZ
                    : Math.max(1, actualRadiusZ - 1);

            for (int x = -layerRadiusX; x <= layerRadiusX; x++) {
                for (int z = -layerRadiusZ; z <= layerRadiusZ; z++) {

                    double ellipse =
                            (x * x) / (double) (layerRadiusX * layerRadiusX)
                                    + (z * z) / (double) (layerRadiusZ * layerRadiusZ);

                    if (ellipse > 1.0 + random.nextDouble() * 0.12) {
                        continue;
                    }

                    // Keep the outline irregular, but reduce gaps slightly.
                    if (ellipse > 0.70 && random.nextFloat() < 0.12) {
                        continue;
                    }

                    // Keep the upper layer a little less dense.
                    if (layer == 1 && random.nextFloat() < 0.12) {
                        continue;
                    }

                    // Slightly extend the lower foliage towards the branches.
                    int verticalOffset = layer;

                    tryPlaceLeaf(
                            level,
                            foliageSetter,
                            random,
                            config,
                            center.offset(x, verticalOffset, z)
                    );
                }
            }
        }
    }

    @Override
    public int foliageHeight(
            RandomSource random,
            int height,
            TreeConfiguration config
    ) {
        return 3;
    }

    @Override
    protected boolean shouldSkipLocation(
            RandomSource random,
            int localX,
            int localY,
            int localZ,
            int range,
            boolean large
    ) {
        return false;
    }
}
