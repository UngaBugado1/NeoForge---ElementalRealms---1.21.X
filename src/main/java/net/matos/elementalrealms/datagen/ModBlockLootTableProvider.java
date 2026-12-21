package net.matos.elementalrealms.datagen;

import net.matos.elementalrealms.block.ModBlocks;
import net.matos.elementalrealms.block.custom.EmberootCropBlock;
import net.matos.elementalrealms.item.ModItems;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {

    protected ModBlockLootTableProvider(HolderLookup.Provider provider) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), provider);
    }

    @Override
    protected void generate() {

        // Emberoot: mature crops drop Emberoot, with Fortune support.
        this.add(
                ModBlocks.EMBEROOT_CROP.get(),
                block -> createCropDrops(
                        block,
                        ModItems.EMBEROOT.get(),
                        ModItems.EMBEROOT.get(),
                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
                                .setProperties(
                                        StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(EmberootCropBlock.AGE, 7)
                                )
                )
        );

        dropSelf(ModBlocks.TERRAITE.get());
        dropSelf(ModBlocks.TERRAITE_STAIRS.get());
        this.add(ModBlocks.TERRAITE_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.TERRAITE_SLAB.get()));
        dropSelf(ModBlocks.TERRAITE_WALL.get());

        // Mossed Terraite: Silk Touch drops itself, otherwise Terraite.
        this.add(ModBlocks.MOSSED_TERRAITE.get(),
                block -> createSilkTouchDispatchTable(
                        block,
                        LootItem.lootTableItem(ModBlocks.TERRAITE.get())
                ));

        dropSelf(ModBlocks.POLISHED_TERRAITE.get());
        dropSelf(ModBlocks.POLISHED_TERRAITE_STAIRS.get());
        this.add(ModBlocks.POLISHED_TERRAITE_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.POLISHED_TERRAITE_SLAB.get()));
        dropSelf(ModBlocks.POLISHED_TERRAITE_WALL.get());
        dropSelf(ModBlocks.POLISHED_TERRAITE_PRESSURE_PLATE.get());
        dropSelf(ModBlocks.POLISHED_TERRAITE_BUTTON.get());

        dropSelf(ModBlocks.TERRAITE_BRICKS.get());
        dropSelf(ModBlocks.TERRAITE_BRICKS_STAIRS.get());
        this.add(ModBlocks.TERRAITE_BRICKS_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.TERRAITE_BRICKS_SLAB.get()));
        dropSelf(ModBlocks.TERRAITE_BRICKS_WALL.get());



        this.add(ModBlocks.DENSE_TERRAITE.get(),
                block -> createSilkTouchDispatchTable(
                        block,
                        this.applyExplosionCondition(
                                block,
                                LootItem.lootTableItem(ModBlocks.COBBLED_DENSE_TERRAITE.get())
                        )
                ));

        dropSelf(ModBlocks.COBBLED_DENSE_TERRAITE.get());
        dropSelf(ModBlocks.COBBLED_DENSE_TERRAITE_STAIRS.get());
        this.add(ModBlocks.COBBLED_DENSE_TERRAITE_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.COBBLED_DENSE_TERRAITE_SLAB.get()));
        dropSelf(ModBlocks.COBBLED_DENSE_TERRAITE_WALL.get());


        dropSelf(ModBlocks.DENSE_POLISHED_TERRAITE.get());
        dropSelf(ModBlocks.DENSE_POLISHED_TERRAITE_STAIRS.get());
        this.add(ModBlocks.DENSE_POLISHED_TERRAITE_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.DENSE_POLISHED_TERRAITE_SLAB.get()));
        dropSelf(ModBlocks.DENSE_POLISHED_TERRAITE_WALL.get());


        dropSelf(ModBlocks.DENSE_TERRAITE_BRICKS.get());
        dropSelf(ModBlocks.DENSE_TERRAITE_BRICK_STAIRS.get());
        this.add(ModBlocks.DENSE_TERRAITE_BRICK_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.DENSE_TERRAITE_BRICK_SLAB.get()));
        dropSelf(ModBlocks.DENSE_TERRAITE_BRICK_WALL.get());


        dropSelf(ModBlocks.DENSE_TERRAITE_TILES.get());
        dropSelf(ModBlocks.DENSE_TERRAITE_TILE_STAIRS.get());
        this.add(ModBlocks.DENSE_TERRAITE_TILE_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.DENSE_TERRAITE_TILE_SLAB.get()));
        dropSelf(ModBlocks.DENSE_TERRAITE_TILE_WALL.get());


        this.dropSelf(ModBlocks.ARCHAIC_LOG.get());
        this.dropSelf(ModBlocks.ARCHAIC_WOOD.get());
        this.dropSelf(ModBlocks.STRIPPED_ARCHAIC_LOG.get());
        this.dropSelf(ModBlocks.STRIPPED_ARCHAIC_WOOD.get());

        this.dropSelf(ModBlocks.ARCHAIC_PLANKS.get());
        this.dropSelf(ModBlocks.ARCHAIC_FENCE.get());
        this.dropSelf(ModBlocks.ARCHAIC_FENCE_GATE.get());
        this.dropSelf(ModBlocks.ARCHAIC_SAPLING.get());

        dropSelf(ModBlocks.ARCHAIC_TRAPDOOR.get());
        this.add(ModBlocks.ARCHAIC_DOOR.get(),
                block -> createDoorTable(ModBlocks.ARCHAIC_DOOR.get()));

        dropSelf(ModBlocks.ARCHAIC_PRESSURE_PLATE.get());
        dropSelf(ModBlocks.ARCHAIC_BUTTON.get());

        dropSelf(ModBlocks.ARCHAIC_STAIRS.get());
        this.add(ModBlocks.ARCHAIC_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.ARCHAIC_SLAB.get()));

        this.add(ModBlocks.ARCHAIC_LEAVES.get(), block ->
                createLeavesDrops(
                        block,
                        ModBlocks.ARCHAIC_SAPLING.get(),
                        NORMAL_LEAVES_SAPLING_CHANCES
                ));

        // Glowing Fungus
        dropSelf(ModBlocks.GLOWING_FUNGUS.get());
        this.add(ModBlocks.POTTED_GLOWING_FUNGUS.get(), createPotFlowerItemTable(ModBlocks.GLOWING_FUNGUS));

        // Ancient Light
        dropSelf(ModBlocks.ANCIENT_LIGHT.get());


        // Normal Terraite Ores
        this.add(ModBlocks.TERRAITE_COAL_ORE.get(),
                block -> createOreDrop(block, Items.COAL));

        this.add(ModBlocks.TERRAITE_COPPER_ORE.get(),
                block -> createOreDrop(block, Items.RAW_COPPER));

        this.add(ModBlocks.TERRAITE_IRON_ORE.get(),
                block -> createOreDrop(block, Items.RAW_IRON));

        this.add(ModBlocks.TERRAITE_GOLD_ORE.get(),
                block -> createOreDrop(block, Items.RAW_GOLD));

        this.add(ModBlocks.TERRAITE_REDSTONE_ORE.get(),
                block -> createRedstoneOreDrops(block));

        this.add(ModBlocks.TERRAITE_LAPIS_ORE.get(),
                block -> createLapisOreDrops(block));

        this.add(ModBlocks.TERRAITE_DIAMOND_ORE.get(),
                block -> createOreDrop(block, Items.DIAMOND));

        this.add(ModBlocks.TERRAITE_EMERALD_ORE.get(),
                block -> createOreDrop(block, Items.EMERALD));


// Dense Terraite Ores
        this.add(ModBlocks.DENSE_TERRAITE_COAL_ORE.get(),
                block -> createOreDrop(block, Items.COAL));

        this.add(ModBlocks.DENSE_TERRAITE_COPPER_ORE.get(),
                block -> createOreDrop(block, Items.RAW_COPPER));

        this.add(ModBlocks.DENSE_TERRAITE_IRON_ORE.get(),
                block -> createOreDrop(block, Items.RAW_IRON));

        this.add(ModBlocks.DENSE_TERRAITE_GOLD_ORE.get(),
                block -> createOreDrop(block, Items.RAW_GOLD));

        this.add(ModBlocks.DENSE_TERRAITE_REDSTONE_ORE.get(),
                block -> createRedstoneOreDrops(block));

        this.add(ModBlocks.DENSE_TERRAITE_LAPIS_ORE.get(),
                block -> createLapisOreDrops(block));

        this.add(ModBlocks.DENSE_TERRAITE_DIAMOND_ORE.get(),
                block -> createOreDrop(block, Items.DIAMOND));

        this.add(ModBlocks.DENSE_TERRAITE_EMERALD_ORE.get(),
                block -> createOreDrop(block, Items.EMERALD));
    }

    protected LootTable.Builder createMultipleOreDrops(
            Block pBlock,
            Item item,
            float minDrops,
            float maxDrops
    ) {
        HolderLookup.RegistryLookup<Enchantment> registrylookup =
                this.registries.lookupOrThrow(Registries.ENCHANTMENT);

        return this.createSilkTouchDispatchTable(
                pBlock,
                this.applyExplosionDecay(
                        pBlock,
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction.setCount(
                                        UniformGenerator.between(minDrops, maxDrops)
                                ))
                                .apply(ApplyBonusCount.addOreBonusCount(
                                        registrylookup.getOrThrow(Enchantments.FORTUNE)
                                ))
                )
        );
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream()
                .map(Holder::value)
                .filter(block ->
                        block != ModBlocks.RAW_ANCIENT_MEAT.get()
                                && block != ModBlocks.COOKED_ANCIENT_MEAT.get()
                                && block != ModBlocks.ANCIENT_ROOTS.get()
                                && block != ModBlocks.ANCIENT_ROOTS_PLANT.get()
                )
                ::iterator;
    }
}