
package net.matos.elementalrealms.datagen;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.minecraft.data.PackOutput;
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
                .add(ModBlocks.TERRAITE_BRICKS_WALL.get())

                .add(ModBlocks.DENSE_TERRAITE.get())
                .add(ModBlocks.COBBLED_DENSE_TERRAITE.get())
                .add(ModBlocks.COBBLED_DENSE_TERRAITE_STAIRS.get())
                .add(ModBlocks.COBBLED_DENSE_TERRAITE_SLAB.get())
                .add(ModBlocks.COBBLED_DENSE_TERRAITE_WALL.get())

                .add(ModBlocks.DENSE_TERRAITE_BRICKS.get())
                .add(ModBlocks.DENSE_TERRAITE_BRICK_STAIRS.get())
                .add(ModBlocks.DENSE_TERRAITE_BRICK_SLAB.get())
                .add(ModBlocks.DENSE_TERRAITE_BRICK_WALL.get())

                .add(ModBlocks.DENSE_POLISHED_TERRAITE.get())
                .add(ModBlocks.DENSE_POLISHED_TERRAITE_STAIRS.get())
                .add(ModBlocks.DENSE_POLISHED_TERRAITE_SLAB.get())
                .add(ModBlocks.DENSE_POLISHED_TERRAITE_WALL.get())

                // Normal Terraite Ores
                .add(ModBlocks.TERRAITE_COAL_ORE.get())
                .add(ModBlocks.TERRAITE_COPPER_ORE.get())
                .add(ModBlocks.TERRAITE_IRON_ORE.get())
                .add(ModBlocks.TERRAITE_GOLD_ORE.get())
                .add(ModBlocks.TERRAITE_REDSTONE_ORE.get())
                .add(ModBlocks.TERRAITE_LAPIS_ORE.get())
                .add(ModBlocks.TERRAITE_DIAMOND_ORE.get())
                .add(ModBlocks.TERRAITE_EMERALD_ORE.get())

                // Dense Terraite Ores
                .add(ModBlocks.DENSE_TERRAITE_COAL_ORE.get())
                .add(ModBlocks.DENSE_TERRAITE_COPPER_ORE.get())
                .add(ModBlocks.DENSE_TERRAITE_IRON_ORE.get())
                .add(ModBlocks.DENSE_TERRAITE_GOLD_ORE.get())
                .add(ModBlocks.DENSE_TERRAITE_REDSTONE_ORE.get())
                .add(ModBlocks.DENSE_TERRAITE_LAPIS_ORE.get())
                .add(ModBlocks.DENSE_TERRAITE_DIAMOND_ORE.get())
                .add(ModBlocks.DENSE_TERRAITE_EMERALD_ORE.get());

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

        // Allows animals to spawn naturally on moss blocks.
        this.tag(TagKey.create(
                        Registries.BLOCK,
                        ResourceLocation.fromNamespaceAndPath("minecraft", "animals_spawnable_on")
                ))
                .add(Blocks.MOSS_BLOCK);

        // Blocks that support fungus growth.
        this.tag(TagKey.create(
                        Registries.BLOCK,
                        ResourceLocation.fromNamespaceAndPath(ElementalRealms.MOD_ID, "fungus_blocks")
                ))
                .add(ModBlocks.MOSSED_TERRAITE.get())
                .add(Blocks.MOSS_BLOCK)
                .add(Blocks.MOSS_CARPET)
                .add(Blocks.MYCELIUM)
                .add(Blocks.NETHER_WART_BLOCK)
                .add(Blocks.WARPED_WART_BLOCK)
                .add(Blocks.CRIMSON_NYLIUM)
                .add(Blocks.WARPED_NYLIUM)
                .add(Blocks.SHROOMLIGHT)
                .add(Blocks.BROWN_MUSHROOM_BLOCK)
                .add(Blocks.RED_MUSHROOM_BLOCK);

        // Ores requiring stone tools.
        this.tag(BlockTags.NEEDS_STONE_TOOL)
                .add(
                        ModBlocks.TERRAITE_COPPER_ORE.get(),
                        ModBlocks.TERRAITE_IRON_ORE.get(),
                        ModBlocks.TERRAITE_LAPIS_ORE.get(),
                        ModBlocks.DENSE_TERRAITE_COPPER_ORE.get(),
                        ModBlocks.DENSE_TERRAITE_IRON_ORE.get(),
                        ModBlocks.DENSE_TERRAITE_LAPIS_ORE.get()
                );

        // Ores requiring iron tools.
        this.tag(BlockTags.NEEDS_IRON_TOOL)
                .add(
                        ModBlocks.TERRAITE_REDSTONE_ORE.get(),
                        ModBlocks.TERRAITE_GOLD_ORE.get(),
                        ModBlocks.TERRAITE_DIAMOND_ORE.get(),
                        ModBlocks.TERRAITE_EMERALD_ORE.get(),
                        ModBlocks.DENSE_TERRAITE_REDSTONE_ORE.get(),
                        ModBlocks.DENSE_TERRAITE_GOLD_ORE.get(),
                        ModBlocks.DENSE_TERRAITE_DIAMOND_ORE.get(),
                        ModBlocks.DENSE_TERRAITE_EMERALD_ORE.get()
                );
    }
}
