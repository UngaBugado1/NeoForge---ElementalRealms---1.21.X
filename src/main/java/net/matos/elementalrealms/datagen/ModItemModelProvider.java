package net.matos.elementalrealms.datagen;

import net.matos.elementalrealms.ElementalRealms;
import net.matos.elementalrealms.block.ModBlocks;
import net.matos.elementalrealms.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ElementalRealms.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.EMBEROOT.get());
        basicItem(ModItems.ANCIENT_STEW.get());
        basicItem(ModItems.FUNGUS_SPORES.get());
        basicItem(ModItems.VERINDITE_CRYSTAL.get());
        basicItem(ModItems.BUCKET_OF_MOSSHROOM.get());
        basicItem(ModItems.RAW_ANCIENT_CHOP.get());
        basicItem(ModItems.COOKED_ANCIENT_CHOP.get());
        basicItem(ModItems.GOLDEN_ESSENCE.get());
        basicItem(ModItems.MOSSHROOM_CAP.get());

        saplingItem(ModBlocks.ARCHAIC_SAPLING);

        withExistingParent(ModItems.MOSSBACK_TOAD_SPAWN_EGG.getId().getPath(),
                mcLoc("item/template_spawn_egg"));

        withExistingParent(ModItems.MOSSHROOM_SPAWN_EGG.getId().getPath(),
                mcLoc("item/template_spawn_egg"));

        withExistingParent(ModItems.PRIMAL_CLUB.getId().getPath(), mcLoc("item/handheld"))
                .texture("layer0", modLoc("item/primal_club"));

        withExistingParent(ModItems.ROCKSPINE_SPAWN_EGG.getId().getPath(),
                mcLoc("item/template_spawn_egg"));
        withExistingParent(ModItems.TECTORAX_SPAWN_EGG.getId().getPath(),
                mcLoc("item/template_spawn_egg"));


        buttonItem(ModBlocks.POLISHED_TERRAITE_BUTTON, ModBlocks.POLISHED_TERRAITE);
        buttonItem(ModBlocks.ARCHAIC_BUTTON, ModBlocks.ARCHAIC_PLANKS);

        wallItem(ModBlocks.TERRAITE_WALL, ModBlocks.TERRAITE);
        wallItem(ModBlocks.POLISHED_TERRAITE_WALL, ModBlocks.POLISHED_TERRAITE);
        wallItem(ModBlocks.TERRAITE_BRICKS_WALL, ModBlocks.TERRAITE_BRICKS);

        wallItem(ModBlocks.COBBLED_DENSE_TERRAITE_WALL, ModBlocks.COBBLED_DENSE_TERRAITE);
        wallItem(ModBlocks.DENSE_POLISHED_TERRAITE_WALL, ModBlocks.DENSE_POLISHED_TERRAITE);
        wallItem(ModBlocks.DENSE_TERRAITE_BRICK_WALL, ModBlocks.DENSE_TERRAITE_BRICKS);
        wallItem(ModBlocks.DENSE_TERRAITE_TILE_WALL, ModBlocks.DENSE_TERRAITE_TILES);


        fenceItem(ModBlocks.ARCHAIC_FENCE, ModBlocks.ARCHAIC_PLANKS);

        basicItem(ModBlocks.ARCHAIC_DOOR.asItem());

        flowerItem(ModBlocks.GLOWING_FUNGUS);
    }

    public void flowerItem(DeferredBlock<Block> block) {
        this.withExistingParent(block.getId().getPath(), mcLoc("item/generated"))
                .texture("layer0", ResourceLocation.fromNamespaceAndPath(ElementalRealms.MOD_ID,
                        "block/" + block.getId().getPath()));
    }

    private ItemModelBuilder saplingItem(DeferredBlock<Block> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(ElementalRealms.MOD_ID,"block/" + item.getId().getPath()));
    }

    public void buttonItem(DeferredBlock<Block> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/button_inventory"))
                .texture("texture", ResourceLocation.fromNamespaceAndPath(ElementalRealms.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void fenceItem(DeferredBlock<Block> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/fence_inventory"))
                .texture("texture", ResourceLocation.fromNamespaceAndPath(ElementalRealms.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void wallItem(DeferredBlock<Block> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall", ResourceLocation.fromNamespaceAndPath(ElementalRealms.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }
}