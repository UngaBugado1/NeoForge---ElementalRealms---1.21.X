
package net.matos.elementalrealms.worldgen.feature;

import net.matos.elementalrealms.block.ModBlocks;
import net.matos.elementalrealms.block.custom.EmberootCropBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class EmberootSurfaceFeature extends Feature<NoneFeatureConfiguration> {

    public EmberootSurfaceFeature(
            com.mojang.serialization.Codec<NoneFeatureConfiguration> codec
    ) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos pos = context.origin();

        // Emberoot must generate directly above moss.
        BlockState belowState = level.getBlockState(pos.below());

        if (!belowState.is(Blocks.MOSS_BLOCK)) {
            return false;
        }

        // The target position must be empty.
        if (!level.isEmptyBlock(pos)) {
            return false;
        }

        // Choose a random growth stage.
        int randomAge = context.random().nextInt(
                EmberootCropBlock.AGE.getPossibleValues().size()
        );

        // Create the naturally generated Emberoot.
        BlockState emberootState = ModBlocks.EMBEROOT_CROP.get()
                .defaultBlockState()
                .setValue(EmberootCropBlock.NATURAL, true)
                .setValue(EmberootCropBlock.AGE, randomAge);

        return level.setBlock(pos, emberootState, 2);
    }
}
