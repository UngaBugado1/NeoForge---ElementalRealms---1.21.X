
package net.matos.elementalrealms.block.custom;

import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.block.Blocks;

import java.util.OptionalInt;

public class ArchaicLeavesBlock extends LeavesBlock {

    public static final int MAX_SUPPORT_DISTANCE = 12;
    public static final int DECAY_DISTANCE = MAX_SUPPORT_DISTANCE + 1;

    public static final IntegerProperty ARCHAIC_DISTANCE =
            IntegerProperty.create("archaic_distance", 1, DECAY_DISTANCE);

    public ArchaicLeavesBlock(Properties properties) {
        super(properties);

        this.registerDefaultState(this.stateDefinition.any()
                .setValue(DISTANCE, 7)
                .setValue(PERSISTENT, false)
                .setValue(WATERLOGGED, false)
                .setValue(ARCHAIC_DISTANCE, DECAY_DISTANCE));
    }

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder
    ) {
        super.createBlockStateDefinition(builder);
        builder.add(ARCHAIC_DISTANCE);
    }

    @Override
    protected BlockState updateShape(
            BlockState state,
            Direction direction,
            BlockState neighborState,
            LevelAccessor level,
            BlockPos currentPos,
            BlockPos neighborPos
    ) {
        state = super.updateShape(
                state,
                direction,
                neighborState,
                level,
                currentPos,
                neighborPos
        );

        int distance = getArchaicDistance(level, currentPos);

        BlockState updatedState = state.setValue(ARCHAIC_DISTANCE, distance);

        if (distance >= DECAY_DISTANCE) {
            level.scheduleTick(currentPos, this, 1);
        }

        return updatedState;
    }

    private int getArchaicDistance(BlockGetter level, BlockPos pos) {
        int closestDistance = DECAY_DISTANCE;

        for (Direction direction : Direction.values()) {
            BlockState neighbor = level.getBlockState(pos.relative(direction));

            if (neighbor.is(BlockTags.LOGS)
                    || neighbor.is(ModBlocks.ARCHAIC_WOOD.get())) {
                return 1;
            }

            int neighborDistance = DECAY_DISTANCE;

            if (neighbor.getBlock() instanceof ArchaicLeavesBlock) {
                neighborDistance = neighbor.getValue(ARCHAIC_DISTANCE);
            } else if (neighbor.getBlock() instanceof LeavesBlock) {
                OptionalInt vanillaDistance =
                        LeavesBlock.getOptionalDistanceAt(neighbor);

                if (vanillaDistance.isPresent()) {
                    neighborDistance = vanillaDistance.getAsInt();
                }
            }

            closestDistance = Math.min(
                    closestDistance,
                    neighborDistance + 1
            );
        }

        return Math.min(closestDistance, DECAY_DISTANCE);
    }

    @Override
    protected boolean decaying(BlockState state) {
        return !state.getValue(PERSISTENT)
                && state.getValue(ARCHAIC_DISTANCE) >= DECAY_DISTANCE;
    }

    @Override
    public boolean isFlammable(
            BlockState state,
            BlockGetter level,
            BlockPos pos,
            Direction direction
    ) {
        return true;
    }

    @Override
    public int getFlammability(
            BlockState state,
            BlockGetter level,
            BlockPos pos,
            Direction direction
    ) {
        return 10;
    }

    @Override
    public int getFireSpreadSpeed(
            BlockState state,
            BlockGetter level,
            BlockPos pos,
            Direction direction
    ) {
        return 5;
    }
}
