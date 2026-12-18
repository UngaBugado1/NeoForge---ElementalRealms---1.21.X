
package net.matos.elementalrealms.block.custom;

import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class AncientLightNetwork {

    private static final int RADIUS = 35;
    private static final int GRID_SPACING = 10;
    private static final int RADIUS_SQUARED = RADIUS * RADIUS;

    private static final ThreadLocal<Boolean> INTERNAL_PLACEMENT = ThreadLocal.withInitial(() -> false);

    public static boolean isInternalPlacement() {
        return INTERNAL_PLACEMENT.get();
    }

    public static void create(Level level, BlockPos sourcePos) {
        forEachNode(level, sourcePos, nodePos -> {
            if (level.isEmptyBlock(nodePos)) {
                placeNode(level, nodePos);
            }
        });
    }

    private static void placeNode(Level level, BlockPos pos) {
        INTERNAL_PLACEMENT.set(true);

        try {
            level.setBlock(
                    pos,
                    ModBlocks.ANCIENT_LIGHT_NODE.get().defaultBlockState(),
                    Block.UPDATE_ALL
            );
        } finally {
            INTERNAL_PLACEMENT.remove();
        }
    }

    public static void remove(Level level, BlockPos sourcePos) {
        forEachNode(level, sourcePos, nodePos -> {
            BlockState state = level.getBlockState(nodePos);

            if (state.is(ModBlocks.ANCIENT_LIGHT_NODE.get())) {
                level.setBlock(
                        nodePos,
                        Blocks.AIR.defaultBlockState(),
                        Block.UPDATE_ALL
                );
            }
        });
    }

    private static void forEachNode(Level level, BlockPos sourcePos, java.util.function.Consumer<BlockPos> action) {
        int ownerHash = sourcePos.getX() * 73428767
                ^ sourcePos.getY() * 912931
                ^ sourcePos.getZ() * 19349663;

        int phase = Math.floorMod(ownerHash, 1000);

        int phaseX = phase % 10;
        int phaseY = (phase / 10) % 10;
        int phaseZ = phase / 100;

        int minX = sourcePos.getX() - RADIUS;
        int minY = sourcePos.getY() - RADIUS;
        int minZ = sourcePos.getZ() - RADIUS;

        int startX = minX + Math.floorMod(phaseX - minX, GRID_SPACING);
        int startY = minY + Math.floorMod(phaseY - minY, GRID_SPACING);
        int startZ = minZ + Math.floorMod(phaseZ - minZ, GRID_SPACING);

        for (int x = startX; x <= sourcePos.getX() + RADIUS; x += GRID_SPACING) {
            for (int y = startY; y <= sourcePos.getY() + RADIUS; y += GRID_SPACING) {
                for (int z = startZ; z <= sourcePos.getZ() + RADIUS; z += GRID_SPACING) {

                    int dx = x - sourcePos.getX();
                    int dy = y - sourcePos.getY();
                    int dz = z - sourcePos.getZ();

                    if (dx * dx + dy * dy + dz * dz > RADIUS_SQUARED) {
                        continue;
                    }

                    if (dx * dx + dy * dy + dz * dz < 4) {
                        continue;
                    }

                    if (y < level.getMinBuildHeight() || y >= level.getMaxBuildHeight()) {
                        continue;
                    }

                    BlockPos nodePos = new BlockPos(x, y, z);

                    if (!level.hasChunkAt(nodePos)) {
                        continue;
                    }

                    action.accept(nodePos);
                }
            }
        }
    }
}
