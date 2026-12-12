package net.matos.elementalrealms.datagen;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.block.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.awt.*;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ElementalRealms.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.TERRAITE);
        stairsBlock(((StairBlock) ModBlocks.TERRAITE_STAIRS.get()), blockTexture(ModBlocks.TERRAITE.get()));
        slabBlock(((SlabBlock) ModBlocks.TERRAITE_SLAB.get()), blockTexture(ModBlocks.TERRAITE.get()), blockTexture(ModBlocks.TERRAITE.get()));
        wallBlock(((WallBlock) ModBlocks.TERRAITE_WALL.get()), blockTexture(ModBlocks.TERRAITE.get()));

        blockWithItem(ModBlocks.POLISHED_TERRAITE);
        stairsBlock(((StairBlock) ModBlocks.POLISHED_TERRAITE_STAIRS.get()), blockTexture(ModBlocks.POLISHED_TERRAITE.get()));
        slabBlock(((SlabBlock) ModBlocks.POLISHED_TERRAITE_SLAB.get()), blockTexture(ModBlocks.POLISHED_TERRAITE.get()), blockTexture(ModBlocks.POLISHED_TERRAITE.get()));
        wallBlock(((WallBlock) ModBlocks.POLISHED_TERRAITE_WALL.get()), blockTexture(ModBlocks.POLISHED_TERRAITE.get()));

        blockWithItem(ModBlocks.TERRAITE_BRICKS);
        stairsBlock(((StairBlock) ModBlocks.TERRAITE_BRICKS_STAIRS.get()), blockTexture(ModBlocks.TERRAITE_BRICKS.get()));
        slabBlock(((SlabBlock) ModBlocks.TERRAITE_BRICKS_SLAB.get()), blockTexture(ModBlocks.TERRAITE_BRICKS.get()), blockTexture(ModBlocks.TERRAITE_BRICKS.get()));
        wallBlock(((WallBlock) ModBlocks.TERRAITE_BRICKS_WALL.get()), blockTexture(ModBlocks.TERRAITE_BRICKS.get()));

        blockItem(ModBlocks.TERRAITE_STAIRS);
        blockItem(ModBlocks.TERRAITE_SLAB);
        blockItem(ModBlocks.POLISHED_TERRAITE_STAIRS);
        blockItem(ModBlocks.POLISHED_TERRAITE_SLAB);
        blockItem(ModBlocks.POLISHED_TERRAITE_PRESSURE_PLATE);
        blockItem(ModBlocks.TERRAITE_BRICKS_STAIRS);
        blockItem(ModBlocks.TERRAITE_BRICKS_SLAB);

        pressurePlateBlock(((PressurePlateBlock) ModBlocks.POLISHED_TERRAITE_PRESSURE_PLATE.get()), blockTexture(ModBlocks.POLISHED_TERRAITE.get()));
        buttonBlock(((ButtonBlock) ModBlocks.POLISHED_TERRAITE_BUTTON.get()), blockTexture(ModBlocks.POLISHED_TERRAITE.get()));
    }

    private void blockWithItem(DeferredBlock<Block> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }

    private void blockItem(DeferredBlock<Block> deferredBlock) {
        simpleBlockItem(deferredBlock.get(), new ModelFile.UncheckedModelFile("elementalrealms:block/" + deferredBlock.getId().getPath()));
    }

}
