package net.matos.elementalrealms.block.custom;

import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.TwistingVinesPlantBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class AncientRootsPlantBlock extends TwistingVinesPlantBlock {

    public AncientRootsPlantBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected GrowingPlantHeadBlock getHeadBlock() {
        return (GrowingPlantHeadBlock) ModBlocks.ANCIENT_ROOTS.get();
    }
}