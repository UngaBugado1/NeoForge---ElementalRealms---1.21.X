package net.matos.elementalrealms.datagen;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.matos.elementalrealms.block.custom.EmberootCropBlock;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(
            PackOutput output,
            ExistingFileHelper exFileHelper
    ) {
        super(output, ElementalRealms.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {

    // Emberoot Crop
        getVariantBuilder(ModBlocks.EMBEROOT_CROP.get()).forAllStates(state -> {
            int age = state.getValue(EmberootCropBlock.AGE);
            int textureStage = Math.min(age, 6);

            return ConfiguredModel.builder()
                    .modelFile(models()
                            .crop(
                                    "emberoot_crop_stage" + textureStage,
                                    modLoc("block/emberoot_crop_stage" + textureStage)
                            )
                            .renderType("cutout"))
                    .build();
        });

        blockWithItem(ModBlocks.TERRAITE);
        stairsBlock(((StairBlock) ModBlocks.TERRAITE_STAIRS.get()), blockTexture(ModBlocks.TERRAITE.get()));
        slabBlock(((SlabBlock) ModBlocks.TERRAITE_SLAB.get()), blockTexture(ModBlocks.TERRAITE.get()), blockTexture(ModBlocks.TERRAITE.get()));
        wallBlock(((WallBlock) ModBlocks.TERRAITE_WALL.get()), blockTexture(ModBlocks.TERRAITE.get()));

        // Mossed Terraite: separate top, side and bottom textures.
        simpleBlockWithItem(
                ModBlocks.MOSSED_TERRAITE.get(),
                models().cubeBottomTop(
                        "mossed_terraite",
                        modLoc("block/mossed_terraite_side"),
                        modLoc("block/mossed_terraite_bottom"),
                        modLoc("block/mossed_terraite_top")
                )
        );

        blockWithItem(ModBlocks.POLISHED_TERRAITE);
        stairsBlock(((StairBlock) ModBlocks.POLISHED_TERRAITE_STAIRS.get()), blockTexture(ModBlocks.POLISHED_TERRAITE.get()));
        slabBlock(((SlabBlock) ModBlocks.POLISHED_TERRAITE_SLAB.get()), blockTexture(ModBlocks.POLISHED_TERRAITE.get()), blockTexture(ModBlocks.POLISHED_TERRAITE.get()));
        wallBlock(((WallBlock) ModBlocks.POLISHED_TERRAITE_WALL.get()), blockTexture(ModBlocks.POLISHED_TERRAITE.get()));

        blockWithItem(ModBlocks.TERRAITE_BRICKS);
        stairsBlock(((StairBlock) ModBlocks.TERRAITE_BRICKS_STAIRS.get()), blockTexture(ModBlocks.TERRAITE_BRICKS.get()));
        slabBlock(((SlabBlock) ModBlocks.TERRAITE_BRICKS_SLAB.get()), blockTexture(ModBlocks.TERRAITE_BRICKS.get()), blockTexture(ModBlocks.TERRAITE_BRICKS.get()));
        wallBlock(((WallBlock) ModBlocks.TERRAITE_BRICKS_WALL.get()), blockTexture(ModBlocks.TERRAITE_BRICKS.get()));

        // Dense Terraite
        blockWithItem(ModBlocks.DENSE_TERRAITE);
        blockWithItem(ModBlocks.COBBLED_DENSE_TERRAITE);
        stairsBlock(((StairBlock) ModBlocks.COBBLED_DENSE_TERRAITE_STAIRS.get()), blockTexture(ModBlocks.COBBLED_DENSE_TERRAITE.get()));
        slabBlock(((SlabBlock) ModBlocks.COBBLED_DENSE_TERRAITE_SLAB.get()), blockTexture(ModBlocks.COBBLED_DENSE_TERRAITE.get()), blockTexture(ModBlocks.COBBLED_DENSE_TERRAITE.get()));
        wallBlock(((WallBlock) ModBlocks.COBBLED_DENSE_TERRAITE_WALL.get()), blockTexture(ModBlocks.COBBLED_DENSE_TERRAITE.get()));

        blockWithItem(ModBlocks.DENSE_TERRAITE_BRICKS);
        stairsBlock(((StairBlock) ModBlocks.DENSE_TERRAITE_BRICK_STAIRS.get()), blockTexture(ModBlocks.DENSE_TERRAITE_BRICKS.get()));
        slabBlock(((SlabBlock) ModBlocks.DENSE_TERRAITE_BRICK_SLAB.get()), blockTexture(ModBlocks.DENSE_TERRAITE_BRICKS.get()), blockTexture(ModBlocks.DENSE_TERRAITE_BRICKS.get()));
        wallBlock(((WallBlock) ModBlocks.DENSE_TERRAITE_BRICK_WALL.get()), blockTexture(ModBlocks.DENSE_TERRAITE_BRICKS.get()));

        blockWithItem(ModBlocks.DENSE_POLISHED_TERRAITE);
        stairsBlock(((StairBlock) ModBlocks.DENSE_POLISHED_TERRAITE_STAIRS.get()), blockTexture(ModBlocks.DENSE_POLISHED_TERRAITE.get()));
        slabBlock(((SlabBlock) ModBlocks.DENSE_POLISHED_TERRAITE_SLAB.get()), blockTexture(ModBlocks.DENSE_POLISHED_TERRAITE.get()), blockTexture(ModBlocks.DENSE_POLISHED_TERRAITE.get()));
        wallBlock(((WallBlock) ModBlocks.DENSE_POLISHED_TERRAITE_WALL.get()), blockTexture(ModBlocks.DENSE_POLISHED_TERRAITE.get()));

        blockWithItem(ModBlocks.DENSE_TERRAITE_TILES);
        stairsBlock(((StairBlock) ModBlocks.DENSE_TERRAITE_TILE_STAIRS.get()), blockTexture(ModBlocks.DENSE_TERRAITE_TILES.get()));
        slabBlock(((SlabBlock) ModBlocks.DENSE_TERRAITE_TILE_SLAB.get()), blockTexture(ModBlocks.DENSE_TERRAITE_TILES.get()), blockTexture(ModBlocks.DENSE_TERRAITE_TILES.get()));
        wallBlock(((WallBlock) ModBlocks.DENSE_TERRAITE_TILE_WALL.get()), blockTexture(ModBlocks.DENSE_TERRAITE_TILES.get()));

        blockItem(ModBlocks.TERRAITE_STAIRS);
        blockItem(ModBlocks.TERRAITE_SLAB);
        blockItem(ModBlocks.POLISHED_TERRAITE_STAIRS);
        blockItem(ModBlocks.POLISHED_TERRAITE_SLAB);
        blockItem(ModBlocks.POLISHED_TERRAITE_PRESSURE_PLATE);
        blockItem(ModBlocks.TERRAITE_BRICKS_STAIRS);
        blockItem(ModBlocks.TERRAITE_BRICKS_SLAB);

        // Dense Terraite block items
        blockItem(ModBlocks.COBBLED_DENSE_TERRAITE_STAIRS);
        blockItem(ModBlocks.COBBLED_DENSE_TERRAITE_SLAB);

        blockItem(ModBlocks.DENSE_TERRAITE_BRICK_STAIRS);
        blockItem(ModBlocks.DENSE_TERRAITE_BRICK_SLAB);

        blockItem(ModBlocks.DENSE_POLISHED_TERRAITE_STAIRS);
        blockItem(ModBlocks.DENSE_POLISHED_TERRAITE_SLAB);

        blockItem(ModBlocks.DENSE_TERRAITE_TILE_STAIRS);
        blockItem(ModBlocks.DENSE_TERRAITE_TILE_SLAB);

        pressurePlateBlock(((PressurePlateBlock) ModBlocks.POLISHED_TERRAITE_PRESSURE_PLATE.get()), blockTexture(ModBlocks.POLISHED_TERRAITE.get()));
        buttonBlock(((ButtonBlock) ModBlocks.POLISHED_TERRAITE_BUTTON.get()), blockTexture(ModBlocks.POLISHED_TERRAITE.get()));

        logBlock(((RotatedPillarBlock) ModBlocks.ARCHAIC_LOG.get()));
        axisBlock(((RotatedPillarBlock) ModBlocks.ARCHAIC_WOOD.get()), blockTexture(ModBlocks.ARCHAIC_LOG.get()), blockTexture(ModBlocks.ARCHAIC_LOG.get()));
        logBlock(((RotatedPillarBlock) ModBlocks.STRIPPED_ARCHAIC_LOG.get()));
        axisBlock(((RotatedPillarBlock) ModBlocks.STRIPPED_ARCHAIC_WOOD.get()), blockTexture(ModBlocks.STRIPPED_ARCHAIC_LOG.get()), blockTexture(ModBlocks.STRIPPED_ARCHAIC_LOG.get()));

        blockItem(ModBlocks.ARCHAIC_LOG);
        blockItem(ModBlocks.ARCHAIC_WOOD);
        blockItem(ModBlocks.STRIPPED_ARCHAIC_LOG);
        blockItem(ModBlocks.STRIPPED_ARCHAIC_WOOD);
        blockItem(ModBlocks.ARCHAIC_STAIRS);
        blockItem(ModBlocks.ARCHAIC_SLAB);
        blockItem(ModBlocks.ARCHAIC_PRESSURE_PLATE);
        blockItem(ModBlocks.ARCHAIC_FENCE_GATE);
        blockItem(ModBlocks.ARCHAIC_TRAPDOOR, "_bottom");

        blockWithItem(ModBlocks.ARCHAIC_PLANKS);

        stairsBlock(((StairBlock) ModBlocks.ARCHAIC_STAIRS.get()), blockTexture(ModBlocks.ARCHAIC_PLANKS.get()));
        slabBlock(((SlabBlock) ModBlocks.ARCHAIC_SLAB.get()), blockTexture(ModBlocks.ARCHAIC_PLANKS.get()), blockTexture(ModBlocks.ARCHAIC_PLANKS.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.ARCHAIC_PRESSURE_PLATE.get()), blockTexture(ModBlocks.ARCHAIC_PLANKS.get()));
        buttonBlock(((ButtonBlock) ModBlocks.ARCHAIC_BUTTON.get()), blockTexture(ModBlocks.ARCHAIC_PLANKS.get()));

        fenceBlock(((FenceBlock) ModBlocks.ARCHAIC_FENCE.get()), blockTexture(ModBlocks.ARCHAIC_PLANKS.get()));
        fenceGateBlock(((FenceGateBlock) ModBlocks.ARCHAIC_FENCE_GATE.get()), blockTexture(ModBlocks.ARCHAIC_PLANKS.get()));

        doorBlockWithRenderType(((DoorBlock) ModBlocks.ARCHAIC_DOOR.get()), modLoc("block/archaic_door_bottom"), modLoc("block/archaic_door_top"), "cutout");
        trapdoorBlockWithRenderType(((TrapDoorBlock) ModBlocks.ARCHAIC_TRAPDOOR.get()), modLoc("block/archaic_trapdoor"), true, "cutout");

        leavesBlock(ModBlocks.ARCHAIC_LEAVES);
        saplingBlock(ModBlocks.ARCHAIC_SAPLING);

        // Glowing Fungus
        simpleBlock(ModBlocks.GLOWING_FUNGUS.get(),
                models().cross("glowing_fungus", blockTexture(ModBlocks.GLOWING_FUNGUS.get())).renderType("cutout"));

        simpleBlock(ModBlocks.POTTED_GLOWING_FUNGUS.get(),
                models().singleTexture("potted_glowing_fungus", ResourceLocation.parse("flower_pot_cross"), "plant",
                        blockTexture(ModBlocks.GLOWING_FUNGUS.get())).renderType("cutout"));

        // Ancient Roots
        simpleBlock(ModBlocks.ANCIENT_ROOTS.get(), models().cross("ancient_roots", modLoc("block/ancient_roots")).renderType("cutout"));
        simpleBlock(ModBlocks.ANCIENT_ROOTS_PLANT.get(), models().cross("ancient_roots_plant", modLoc("block/ancient_roots_plant")).renderType("cutout"));

        // Ancient Light
        blockWithItem(ModBlocks.ANCIENT_LIGHT);

        // Normal Terraite Ores
        simpleBlockWithItem(ModBlocks.TERRAITE_COAL_ORE.get(), cubeAll(ModBlocks.TERRAITE_COAL_ORE.get()));
        simpleBlockWithItem(ModBlocks.TERRAITE_COPPER_ORE.get(), cubeAll(ModBlocks.TERRAITE_COPPER_ORE.get()));
        simpleBlockWithItem(ModBlocks.TERRAITE_IRON_ORE.get(), cubeAll(ModBlocks.TERRAITE_IRON_ORE.get()));
        simpleBlockWithItem(ModBlocks.TERRAITE_GOLD_ORE.get(), cubeAll(ModBlocks.TERRAITE_GOLD_ORE.get()));
        simpleBlockWithItem(ModBlocks.TERRAITE_REDSTONE_ORE.get(), cubeAll(ModBlocks.TERRAITE_REDSTONE_ORE.get()));
        simpleBlockWithItem(ModBlocks.TERRAITE_LAPIS_ORE.get(), cubeAll(ModBlocks.TERRAITE_LAPIS_ORE.get()));
        simpleBlockWithItem(ModBlocks.TERRAITE_DIAMOND_ORE.get(), cubeAll(ModBlocks.TERRAITE_DIAMOND_ORE.get()));
        simpleBlockWithItem(ModBlocks.TERRAITE_EMERALD_ORE.get(), cubeAll(ModBlocks.TERRAITE_EMERALD_ORE.get()));

        // Dense Terraite Ores
        simpleBlockWithItem(ModBlocks.DENSE_TERRAITE_COAL_ORE.get(), cubeAll(ModBlocks.DENSE_TERRAITE_COAL_ORE.get()));
        simpleBlockWithItem(ModBlocks.DENSE_TERRAITE_COPPER_ORE.get(), cubeAll(ModBlocks.DENSE_TERRAITE_COPPER_ORE.get()));
        simpleBlockWithItem(ModBlocks.DENSE_TERRAITE_IRON_ORE.get(), cubeAll(ModBlocks.DENSE_TERRAITE_IRON_ORE.get()));
        simpleBlockWithItem(ModBlocks.DENSE_TERRAITE_GOLD_ORE.get(), cubeAll(ModBlocks.DENSE_TERRAITE_GOLD_ORE.get()));
        simpleBlockWithItem(ModBlocks.DENSE_TERRAITE_REDSTONE_ORE.get(), cubeAll(ModBlocks.DENSE_TERRAITE_REDSTONE_ORE.get()));
        simpleBlockWithItem(ModBlocks.DENSE_TERRAITE_LAPIS_ORE.get(), cubeAll(ModBlocks.DENSE_TERRAITE_LAPIS_ORE.get()));
        simpleBlockWithItem(ModBlocks.DENSE_TERRAITE_DIAMOND_ORE.get(), cubeAll(ModBlocks.DENSE_TERRAITE_DIAMOND_ORE.get()));
        simpleBlockWithItem(ModBlocks.DENSE_TERRAITE_EMERALD_ORE.get(), cubeAll(ModBlocks.DENSE_TERRAITE_EMERALD_ORE.get()));

    }

    private void leavesBlock(DeferredBlock<Block> deferredBlock) {
        simpleBlockWithItem(
                deferredBlock.get(),
                models().singleTexture(
                        BuiltInRegistries.BLOCK.getKey(deferredBlock.get()).getPath(),
                        ResourceLocation.parse("minecraft:block/leaves"),
                        "all",
                        blockTexture(deferredBlock.get())
                ).renderType("cutout")
        );
    }

    private void saplingBlock(DeferredBlock<Block> deferredBlock) {
        simpleBlock(
                deferredBlock.get(),
                models().cross(
                        BuiltInRegistries.BLOCK.getKey(deferredBlock.get()).getPath(),
                        blockTexture(deferredBlock.get())
                ).renderType("cutout")
        );
    }

    private <T extends Block> void blockWithItem(DeferredBlock<T> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }

    private void blockItem(DeferredBlock<Block> deferredBlock) {
        simpleBlockItem(
                deferredBlock.get(),
                new ModelFile.UncheckedModelFile(
                        "elementalrealms:block/" + deferredBlock.getId().getPath()
                )
        );
    }

    private void blockItem(
            DeferredBlock<Block> deferredBlock,
            String appendix
    ) {
        simpleBlockItem(
                deferredBlock.get(),
                new ModelFile.UncheckedModelFile(
                        "elementalrealms:block/"
                                + deferredBlock.getId().getPath()
                                + appendix
                )
        );
    }
}