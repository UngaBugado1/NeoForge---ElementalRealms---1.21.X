
package net.matos.elementalrealms.block.custom;

import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.TwistingVinesBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class AncientRootsBlock extends TwistingVinesBlock {

    public AncientRootsBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected Block getBodyBlock() {
        return ModBlocks.ANCIENT_ROOTS_PLANT.get();
    }
}
