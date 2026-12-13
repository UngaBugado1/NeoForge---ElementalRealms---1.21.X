
package net.matos.elementalrealms.worldgen.tree;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

public class ArchaicTrunkPlacer extends TrunkPlacer {

    public static final MapCodec<ArchaicTrunkPlacer> CODEC =
            RecordCodecBuilder.mapCodec(instance ->
                    trunkPlacerParts(instance).apply(instance, ArchaicTrunkPlacer::new));

    public ArchaicTrunkPlacer(int baseHeight, int heightRandA, int heightRandB) {
        super(baseHeight, heightRandA, heightRandB);
    }

    @Override
    protected TrunkPlacerType<?> type() {
        return ModTrunkPlacers.ARCHAIC_TRUNK_PLACER.get();
    }

    @Override
    public List<FoliagePlacer.FoliageAttachment> placeTrunk(
            LevelSimulatedReader level,
            BiConsumer<BlockPos, BlockState> blockSetter,
            RandomSource random,
            int freeTreeHeight,
            BlockPos origin,
            TreeConfiguration config
    ) {
        List<FoliagePlacer.FoliageAttachment> attachments = new ArrayList<>();

        setDirtAt(level, blockSetter, random, origin.below(), config);

        int forkHeight = Math.min(12, freeTreeHeight / 2);

        // Broad trunk, gradually narrowing towards the crown.
        for (int y = 0; y <= forkHeight; y++) {
            double progress = y / (double) forkHeight;
            double radius = 3.0 - progress * 2.15;

            for (int x = -3; x <= 3; x++) {
                for (int z = -3; z <= 3; z++) {
                    double distance = Math.max(Math.abs(x), Math.abs(z))
                            + Math.min(Math.abs(x), Math.abs(z)) * 0.18;

                    if (distance <= radius) {
                        placeLog(level, blockSetter, random,
                                origin.offset(x, y, z), config);
                    }
                }
            }
        }

        // Eight directions around the upper trunk.
        // Diagonal leaders help create a fuller, more natural crown.
        double[][] directions = {
                {1.0, 0.0},
                {-1.0, 0.0},
                {0.0, 1.0},
                {0.0, -1.0},
                {0.707, 0.707},
                {-0.707, 0.707},
                {0.707, -0.707},
                {-0.707, -0.707}
        };

        BlockPos junction = origin.above(forkHeight - 1);

        for (int i = 0; i < directions.length; i++) {
            double dirX = directions[i][0];
            double dirZ = directions[i][1];

            int length = freeTreeHeight - forkHeight + random.nextInt(4);

            // Slightly vary the starting height while keeping the limbs
            // connected to the upper trunk.
            BlockPos start = junction.above(random.nextInt(3));

            List<BlockPos> path = createLeader(
                    level, blockSetter, random, config,
                    start, dirX, dirZ, length,
                    true, random.nextBoolean()
            );

            // Foliage attachment at the end of each main branch.
            if (!path.isEmpty()) {
                attachments.add(new FoliagePlacer.FoliageAttachment(
                        path.get(path.size() - 1), 0, false
                ));
            }

            // Add one smaller branch growing out of each main leader.
            if (path.size() > 5) {
                int branchIndex = Math.min(
                        path.size() - 2,
                        Math.max(3, (int) (path.size() * (0.45 + random.nextDouble() * 0.2)))
                );

                BlockPos branchStart = path.get(branchIndex);

                double angle = random.nextBoolean()
                        ? Math.toRadians(55)
                        : Math.toRadians(-55);

                double secondaryX =
                        dirX * Math.cos(angle) - dirZ * Math.sin(angle);
                double secondaryZ =
                        dirX * Math.sin(angle) + dirZ * Math.cos(angle);

                int secondaryLength = 4 + random.nextInt(4);

                List<BlockPos> secondaryPath = createLeader(
                        level, blockSetter, random, config,
                        branchStart, secondaryX, secondaryZ,
                        secondaryLength, false, random.nextBoolean()
                );

                // Foliage attachment at the end of each secondary branch.
                if (!secondaryPath.isEmpty()) {
                    attachments.add(new FoliagePlacer.FoliageAttachment(
                            secondaryPath.get(secondaryPath.size() - 1), 0, false
                    ));
                }
            }
        }

        return attachments;
    }

    private List<BlockPos> createLeader(
            LevelSimulatedReader level,
            BiConsumer<BlockPos, BlockState> blockSetter,
            RandomSource random,
            TreeConfiguration config,
            BlockPos start,
            double dirX,
            double dirZ,
            int length,
            boolean mainLeader,
            boolean droop
    ) {
        List<BlockPos> path = new ArrayList<>();

        double currentX = dirX;
        double currentZ = dirZ;

        // Small continuous changes in direction create organic curves.
        double curveX = (random.nextDouble() - 0.5) * 0.10;
        double curveZ = (random.nextDouble() - 0.5) * 0.10;

        double horizontalX = 0;
        double horizontalZ = 0;
        double vertical = 0;

        BlockPos previous = start;
        path.add(start);

        for (int i = 1; i <= length; i++) {
            double progress = i / (double) length;

            currentX += curveX;
            currentZ += curveZ;

            horizontalX += currentX * 0.65;
            horizontalZ += currentZ * 0.65;

            double upwardSpeed;

            if (progress < 0.50) {
                upwardSpeed = mainLeader ? 0.95 : 0.75;
            } else if (progress < 0.78) {
                upwardSpeed = 0.35;
            } else {
                upwardSpeed = droop ? -0.45 : 0.05;
            }

            vertical += upwardSpeed;

            BlockPos next = start.offset(
                    (int) Math.round(horizontalX),
                    (int) Math.round(vertical),
                    (int) Math.round(horizontalZ)
            );

            Direction.Axis axis = Math.abs(currentX) > Math.abs(currentZ)
                    ? Direction.Axis.X
                    : Direction.Axis.Z;

            // Main limbs are only slightly thicker near their bases.
            // Secondary branches remain one block thick.
            boolean addSupport = mainLeader && progress < 0.28;

            placeBranchSegment(
                    level, blockSetter, random, config,
                    previous, next, axis, addSupport
            );

            if (!next.equals(previous)) {
                path.add(next);
            }

            previous = next;
        }

        return path;
    }

    private void placeBranchSegment(
            LevelSimulatedReader level,
            BiConsumer<BlockPos, BlockState> blockSetter,
            RandomSource random,
            TreeConfiguration config,
            BlockPos start,
            BlockPos end,
            Direction.Axis axis,
            boolean addSupport
    ) {
        int steps = Math.max(
                1,
                Math.max(
                        Math.abs(end.getX() - start.getX()),
                        Math.max(
                                Math.abs(end.getY() - start.getY()),
                                Math.abs(end.getZ() - start.getZ())
                        )
                )
        );

        for (int step = 0; step <= steps; step++) {
            double t = step / (double) steps;

            BlockPos pos = new BlockPos(
                    (int) Math.round(start.getX()
                            + (end.getX() - start.getX()) * t),
                    (int) Math.round(start.getY()
                            + (end.getY() - start.getY()) * t),
                    (int) Math.round(start.getZ()
                            + (end.getZ() - start.getZ()) * t)
            );

            placeBranchLog(level, blockSetter, random, config, pos, axis);

            // One extra block underneath the base creates a gradual
            // transition without making the entire limb three blocks thick.
            if (addSupport) {
                placeBranchLog(
                        level, blockSetter, random, config,
                        pos.below(), axis
                );
            }
        }
    }

    private void placeBranchLog(
            LevelSimulatedReader level,
            BiConsumer<BlockPos, BlockState> blockSetter,
            RandomSource random,
            TreeConfiguration config,
            BlockPos pos,
            Direction.Axis axis
    ) {
        placeLog(
                level,
                blockSetter,
                random,
                pos,
                config,
                state -> ModBlocks.ARCHAIC_WOOD.get()
                        .defaultBlockState()
                        .setValue(RotatedPillarBlock.AXIS, axis)
        );
    }
}
