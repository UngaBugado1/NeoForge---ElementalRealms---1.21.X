package net.matos.elementalrealms.block.custom;

import net.matos.elementalrealms.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public class EmberootCropBlock extends CropBlock {

    // Natural Emberoot can remain on moss, but player-planted Emberoot cannot.
    public static final BooleanProperty NATURAL = BooleanProperty.create("natural");

    public EmberootCropBlock(Properties properties) {
        super(properties);
        registerDefaultState(
                stateDefinition.any()
                        .setValue(AGE, 0)
                        .setValue(NATURAL, false)
        );
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return ModItems.EMBEROOT.get();
    }

    @Override
    protected boolean mayPlaceOn(
            BlockState state,
            BlockGetter level,
            BlockPos pos
    ) {
        // Players can plant Emberoot only on farmland.
        return state.is(Blocks.FARMLAND);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        // World-generated Emberoot is allowed to remain on moss.
        if (state.getValue(NATURAL)) {
            return level.getBlockState(pos.below()).is(Blocks.MOSS_BLOCK);
        }

        return super.canSurvive(state, level, pos);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<net.minecraft.world.level.block.Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(NATURAL);
    }
}
