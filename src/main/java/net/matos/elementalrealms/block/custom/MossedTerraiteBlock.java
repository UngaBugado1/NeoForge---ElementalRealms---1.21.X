
package net.matos.elementalrealms.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class MossedTerraiteBlock extends Block implements BonemealableBlock {

    private static final List<Block> VEGETATION = List.of(
            Blocks.SHORT_GRASS,
            Blocks.FERN,
            Blocks.POPPY,
            Blocks.DANDELION,
            Blocks.AZURE_BLUET
    );

    private final BlockState terraiteState;

    public MossedTerraiteBlock(
            BlockState terraiteState,
            Properties properties
    ) {
        super(properties);
        this.terraiteState = terraiteState;
    }

    // Turn into ordinary Terraite when covered by an opaque block.
    @Override
    public void randomTick(
            BlockState state,
            ServerLevel level,
            BlockPos pos,
            RandomSource random
    ) {
        BlockPos abovePos = pos.above();
        BlockState aboveState = level.getBlockState(abovePos);

        if (level.getMaxLocalRawBrightness(abovePos) < 4
                && aboveState.getLightBlock(level, abovePos) > 2) {
            level.setBlock(pos, terraiteState, 3);
        }
    }

    // Bone meal can be used when the space above is clear.
    @Override
    public boolean isValidBonemealTarget(
            LevelReader level,
            BlockPos pos,
            BlockState state
    ) {
        return level.getBlockState(pos.above()).isAir();
    }

    @Override
    public boolean isBonemealSuccess(
            Level level,
            RandomSource random,
            BlockPos pos,
            BlockState state
    ) {
        return true;
    }

    // Spread grass, ferns and flowers around the block.
    @Override
    public void performBonemeal(
            ServerLevel level,
            RandomSource random,
            BlockPos pos,
            BlockState state
    ) {
        for (int i = 0; i < 16; i++) {
            int offsetX = random.nextInt(7) - 3;
            int offsetZ = random.nextInt(7) - 3;

            BlockPos plantPos = pos.offset(offsetX, 1, offsetZ);
            BlockPos groundPos = plantPos.below();

            if (!level.getBlockState(plantPos).isAir()) {
                continue;
            }

            if (!level.getBlockState(groundPos).is(BlockTags.DIRT)) {
                continue;
            }

            Block plant = VEGETATION.get(
                    random.nextInt(VEGETATION.size())
            );

            BlockState plantState = plant.defaultBlockState();

            if (plantState.canSurvive(level, plantPos)) {
                level.setBlock(plantPos, plantState, 3);
            }
        }
    }
}
