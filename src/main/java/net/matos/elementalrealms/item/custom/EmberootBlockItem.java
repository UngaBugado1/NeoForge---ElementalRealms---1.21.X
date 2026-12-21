package net.matos.elementalrealms.item.custom;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class EmberootBlockItem extends BlockItem {

    public EmberootBlockItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {

        // Players may plant Emberoot on farmland only.
        if (!context.getLevel()
                .getBlockState(context.getClickedPos())
                .is(Blocks.FARMLAND)) {
            return InteractionResult.FAIL;
        }

        return super.useOn(context);
    }
}