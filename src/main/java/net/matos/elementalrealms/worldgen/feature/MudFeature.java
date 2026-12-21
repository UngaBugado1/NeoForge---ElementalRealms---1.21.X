
package net.matos.elementalrealms.worldgen.feature;

import net.matos.elementalrealms.worldgen.biome.ModBiomes;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class MudFeature extends Feature<NoneFeatureConfiguration> {

    private static final int MIN_MUD_WIDTH = 1;
    private static final int MAX_MUD_WIDTH = 5;

    private static final int MIN_PACKED_MUD_EXTRA_WIDTH = 1;
    private static final int MAX_PACKED_MUD_EXTRA_WIDTH = 3;

    private static final int PACKED_MUD_EDGE_VARIATION = 1;

    public MudFeature(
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

        int chunkMinX = origin.getX() & -16;
        int chunkMinZ = origin.getZ() & -16;

        int maxSearchWidth = MAX_MUD_WIDTH
                + MAX_PACKED_MUD_EXTRA_WIDTH
                + PACKED_MUD_EDGE_VARIATION;

        boolean placedBlocks = false;

        for (int x = chunkMinX; x < chunkMinX + 16; x++) {
            for (int z = chunkMinZ; z < chunkMinZ + 16; z++) {

                int surfaceY = level.getHeight(
                        Heightmap.Types.WORLD_SURFACE_WG,
                        x,
                        z
                );

                BlockPos surfacePos = new BlockPos(
                        x,
                        surfaceY - 1,
                        z
                );

                if (!level.getBiome(surfacePos).is(ModBiomes.TERRAVALE)) {
                    continue;
                }

                if (!level.getBlockState(surfacePos).is(Blocks.MOSS_BLOCK)) {
                    continue;
                }

                if (!level.getBlockState(surfacePos.above()).isAir()) {
                    continue;
                }

                BlockPos.MutableBlockPos waterPos = new BlockPos.MutableBlockPos();

                boolean insideMud = false;
                boolean insidePackedMud = false;

                for (int dx = -maxSearchWidth; dx <= maxSearchWidth; dx++) {
                    for (int dz = -maxSearchWidth; dz <= maxSearchWidth; dz++) {

                        int distanceSquared = dx * dx + dz * dz;

                        if (distanceSquared > maxSearchWidth * maxSearchWidth) {
                            continue;
                        }

                        for (int verticalOffset = 0; verticalOffset >= -1; verticalOffset--) {

                            waterPos.set(
                                    x + dx,
                                    surfaceY - 1 + verticalOffset,
                                    z + dz
                            );

                            if (!level.getFluidState(waterPos).is(FluidTags.WATER)) {
                                continue;
                            }

                            if (!level.getBlockState(waterPos.above()).isAir()) {
                                continue;
                            }

                            int mudWidth = getMudWidth(waterPos);

                            if (distanceSquared <= mudWidth * mudWidth) {
                                insideMud = true;
                                break;
                            }

                            int packedMudWidth = getPackedMudWidth(waterPos);

                            int edgeVariation = getPackedMudEdgeVariation(x, z);

                            packedMudWidth += edgeVariation;

                            if (distanceSquared <= packedMudWidth * packedMudWidth) {
                                insidePackedMud = true;
                            }
                        }

                        if (insideMud) {
                            break;
                        }
                    }

                    if (insideMud) {
                        break;
                    }
                }

                if (insideMud) {
                    if (level.setBlock(
                            surfacePos,
                            Blocks.MUD.defaultBlockState(),
                            2
                    )) {
                        placedBlocks = true;
                    }
                } else if (insidePackedMud) {
                    if (level.setBlock(
                            surfacePos,
                            Blocks.PACKED_MUD.defaultBlockState(),
                            2
                    )) {
                        placedBlocks = true;
                    }
                }
            }
        }

        return placedBlocks;
    }

    private int getMudWidth(BlockPos waterPos) {
        int cellX = waterPos.getX() >> 2;
        int cellZ = waterPos.getZ() >> 2;

        int hash = cellX * 374761393 + cellZ * 668265263;
        hash = (hash ^ (hash >> 13)) * 1274126177;
        hash ^= hash >> 16;

        return MIN_MUD_WIDTH
                + Math.floorMod(hash, MAX_MUD_WIDTH - MIN_MUD_WIDTH + 1);
    }

    private int getPackedMudWidth(BlockPos waterPos) {
        int cellX = waterPos.getX() >> 2;
        int cellZ = waterPos.getZ() >> 2;

        int hash = cellX * 374761393 + cellZ * 668265263;
        hash = (hash ^ (hash >> 13)) * 1274126177;
        hash ^= hash >> 16;

        int extraWidth = MIN_PACKED_MUD_EXTRA_WIDTH
                + Math.floorMod(
                hash >> 8,
                MAX_PACKED_MUD_EXTRA_WIDTH - MIN_PACKED_MUD_EXTRA_WIDTH + 1
        );

        return getMudWidth(waterPos) + extraWidth;
    }

    private int getPackedMudEdgeVariation(int x, int z) {
        int cellX = x >> 1;
        int cellZ = z >> 1;

        int hash = cellX * 374761393 + cellZ * 668265263;
        hash = (hash ^ (hash >> 13)) * 1274126177;
        hash ^= hash >> 16;

        return Math.floorMod(
                hash,
                PACKED_MUD_EDGE_VARIATION * 2 + 1
        ) - PACKED_MUD_EDGE_VARIATION;
    }
}
