
package net.matos.elementalrealms.datagen;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {

    public ModBlockTagProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> lookupProvider,
            @Nullable ExistingFileHelper existingFileHelper
    ) {
        super(output, lookupProvider, ElementalRealms.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.TERRAITE.get())
                .add(ModBlocks.TERRAITE_STAIRS.get())
                .add(ModBlocks.TERRAITE_SLAB.get())
                .add(ModBlocks.TERRAITE_WALL.get())
                .add(ModBlocks.MOSSED_TERRAITE.get())
                .add(ModBlocks.POLISHED_TERRAITE.get())
                .add(ModBlocks.POLISHED_TERRAITE_STAIRS.get())
                .add(ModBlocks.POLISHED_TERRAITE_SLAB.get())
                .add(ModBlocks.POLISHED_TERRAITE_WALL.get())
                .add(ModBlocks.TERRAITE_BRICKS.get())
                .add(ModBlocks.TERRAITE_BRICKS_STAIRS.get())
                .add(ModBlocks.TERRAITE_BRICKS_SLAB.get())
                .add(ModBlocks.TERRAITE_BRICKS_WALL.get());

        // Allows vegetation and saplings to use Mossed Terraite as soil.
        this.tag(BlockTags.DIRT)
                .add(ModBlocks.MOSSED_TERRAITE.get());

        this.tag(BlockTags.NEEDS_IRON_TOOL);
        this.tag(BlockTags.NEEDS_DIAMOND_TOOL);

        tag(BlockTags.WALLS).add(ModBlocks.TERRAITE_WALL.get());
        tag(BlockTags.WALLS).add(ModBlocks.POLISHED_TERRAITE_WALL.get());
        tag(BlockTags.WALLS).add(ModBlocks.TERRAITE_BRICKS_WALL.get());

        tag(BlockTags.FENCES).add(ModBlocks.ARCHAIC_FENCE.get());
        tag(BlockTags.FENCE_GATES).add(ModBlocks.ARCHAIC_FENCE_GATE.get());

        this.tag(BlockTags.LOGS_THAT_BURN)
                .add(ModBlocks.ARCHAIC_LOG.get())
                .add(ModBlocks.ARCHAIC_WOOD.get())
                .add(ModBlocks.STRIPPED_ARCHAIC_LOG.get())
                .add(ModBlocks.STRIPPED_ARCHAIC_WOOD.get());

        this.tag(BlockTags.MINEABLE_WITH_HOE)
                .add(ModBlocks.ARCHAIC_LEAVES.get());

        this.tag(BlockTags.LEAVES)
                .add(ModBlocks.ARCHAIC_LEAVES.get());

        this.tag(BlockTags.CLIMBABLE)
                .add(ModBlocks.ANCIENT_ROOTS.get())
                .add(ModBlocks.ANCIENT_ROOTS_PLANT.get());

        this.tag(BlockTags.FLOWERS)
                .add(ModBlocks.GLOWING_FUNGUS.get());
    }
}
