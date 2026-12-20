
package net.matos.elementalrealms.datagen;

import net.matos.elementalrealms.block.ModBlocks;
import net.matos.elementalrealms.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pRegistries) {
        super(pOutput, pRegistries);
    }

    @Override
    protected void buildRecipes(RecipeOutput pRecipeOutput) {

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.RAW_ANCIENT_CHOP.get(), 4)
                .requires(ModBlocks.RAW_ANCIENT_MEAT.get())
                .unlockedBy("has_raw_ancient_meat", has(ModBlocks.RAW_ANCIENT_MEAT.get())).save(pRecipeOutput);

        List<ItemLike> RAW_ANCIENT_MEAT = List.of(ModBlocks.RAW_ANCIENT_MEAT.get());

        oreSmoking(pRecipeOutput, RAW_ANCIENT_MEAT, RecipeCategory.FOOD, ModBlocks.COOKED_ANCIENT_MEAT.get(), 0.35f, 100, "ancient_meat");
        oreSmelting(pRecipeOutput, RAW_ANCIENT_MEAT, RecipeCategory.FOOD, ModBlocks.COOKED_ANCIENT_MEAT.get(), 0.35f, 200, "ancient_meat");

        List<ItemLike> RAW_ANCIENT_CHOP = List.of(ModItems.RAW_ANCIENT_CHOP.get());

        oreSmoking(pRecipeOutput, RAW_ANCIENT_CHOP, RecipeCategory.FOOD, ModItems.COOKED_ANCIENT_CHOP.get(), 0.35f, 100, "ancient_chop");
        oreSmelting(pRecipeOutput, RAW_ANCIENT_CHOP, RecipeCategory.FOOD, ModItems.COOKED_ANCIENT_CHOP.get(), 0.35f, 200, "ancient_chop");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.COOKED_ANCIENT_CHOP.get(), 4)
                .requires(ModBlocks.COOKED_ANCIENT_MEAT.get())
                .unlockedBy("has_cooked_ancient_meat", has(ModBlocks.COOKED_ANCIENT_MEAT.get())).save(pRecipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.ANCIENT_STEW.get())
                .requires(ModItems.GOLDEN_ESSENCE.get())
                .requires(ModItems.COOKED_ANCIENT_CHOP.get())
                .requires(Items.BOWL)
                .requires(ModItems.MOSSHROOM_CAP.get())
                .unlockedBy("has_golden_essence", has(ModItems.GOLDEN_ESSENCE.get())).save(pRecipeOutput);

        // Terraite
        polishedRecipe(pRecipeOutput, ModBlocks.TERRAITE.get(), ModBlocks.POLISHED_TERRAITE.get());
        brickRecipe(pRecipeOutput, ModBlocks.POLISHED_TERRAITE.get(), ModBlocks.TERRAITE_BRICKS.get());

        stonecuttingRecipe(pRecipeOutput, ModBlocks.TERRAITE.get(), ModBlocks.POLISHED_TERRAITE.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.TERRAITE.get(), ModBlocks.TERRAITE_BRICKS.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.POLISHED_TERRAITE.get(), ModBlocks.TERRAITE_BRICKS.get(), 1);

        stonecuttingRecipe(pRecipeOutput, ModBlocks.TERRAITE.get(), ModBlocks.TERRAITE_STAIRS.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.TERRAITE.get(), ModBlocks.TERRAITE_SLAB.get(), 2);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.TERRAITE.get(), ModBlocks.TERRAITE_WALL.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.TERRAITE.get(), ModBlocks.POLISHED_TERRAITE_STAIRS.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.TERRAITE.get(), ModBlocks.POLISHED_TERRAITE_SLAB.get(), 2);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.TERRAITE.get(), ModBlocks.POLISHED_TERRAITE_WALL.get(), 2);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.TERRAITE.get(), ModBlocks.TERRAITE_BRICKS_STAIRS.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.TERRAITE.get(), ModBlocks.TERRAITE_BRICKS_SLAB.get(), 2);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.TERRAITE.get(), ModBlocks.TERRAITE_BRICKS_WALL.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.POLISHED_TERRAITE.get(), ModBlocks.POLISHED_TERRAITE_STAIRS.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.POLISHED_TERRAITE.get(), ModBlocks.POLISHED_TERRAITE_SLAB.get(), 2);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.POLISHED_TERRAITE.get(), ModBlocks.POLISHED_TERRAITE_WALL.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.TERRAITE_BRICKS.get(), ModBlocks.TERRAITE_BRICKS_STAIRS.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.TERRAITE_BRICKS.get(), ModBlocks.TERRAITE_BRICKS_SLAB.get(), 2);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.TERRAITE_BRICKS.get(), ModBlocks.TERRAITE_BRICKS_WALL.get(), 1);


        slab(pRecipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.TERRAITE_SLAB.get(), ModBlocks.TERRAITE.get());
        slab(pRecipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_TERRAITE_SLAB.get(), ModBlocks.POLISHED_TERRAITE.get());
        slab(pRecipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.TERRAITE_BRICKS_SLAB.get(), ModBlocks.TERRAITE_BRICKS.get());
        slab(pRecipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.ARCHAIC_SLAB.get(), ModBlocks.ARCHAIC_SLAB.get());

        stairBuilder(ModBlocks.TERRAITE_STAIRS.get(), Ingredient.of(ModBlocks.TERRAITE.get())).group("terraite")
                .unlockedBy("has_terraite", has(ModBlocks.TERRAITE.get())).save(pRecipeOutput);
        stairBuilder(ModBlocks.POLISHED_TERRAITE_STAIRS.get(), Ingredient.of(ModBlocks.POLISHED_TERRAITE.get())).group("polished_terraite")
                .unlockedBy("has_polished_terraite", has(ModBlocks.POLISHED_TERRAITE.get())).save(pRecipeOutput);
        stairBuilder(ModBlocks.TERRAITE_BRICKS_STAIRS.get(), Ingredient.of(ModBlocks.TERRAITE_BRICKS.get())).group("terraite_bricks")
                .unlockedBy("has_terraite_bricks", has(ModBlocks.TERRAITE_BRICKS.get())).save(pRecipeOutput);
        stairBuilder(ModBlocks.ARCHAIC_STAIRS.get(), Ingredient.of(ModBlocks.ARCHAIC_PLANKS.get())).group("archaic")
                .unlockedBy("has_archaic_planks", has(ModBlocks.ARCHAIC_PLANKS.get())).save(pRecipeOutput);

        wall(pRecipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.TERRAITE_WALL.get(), ModBlocks.TERRAITE.get());
        wall(pRecipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_TERRAITE_WALL.get(), ModBlocks.POLISHED_TERRAITE.get());
        wall(pRecipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.TERRAITE_BRICKS_WALL.get(), ModBlocks.TERRAITE_BRICKS.get());

        pressurePlate(pRecipeOutput, ModBlocks.POLISHED_TERRAITE_PRESSURE_PLATE.get(), ModBlocks.POLISHED_TERRAITE.get());
        buttonBuilder(ModBlocks.POLISHED_TERRAITE_BUTTON.get(), Ingredient.of(ModBlocks.POLISHED_TERRAITE.get())).group("polished_terraite")
                .unlockedBy("has_polished_terraite", has(ModBlocks.POLISHED_TERRAITE.get())).save(pRecipeOutput);

        pressurePlate(pRecipeOutput, ModBlocks.ARCHAIC_PRESSURE_PLATE.get(), ModBlocks.ARCHAIC_PLANKS.get());
        buttonBuilder(ModBlocks.ARCHAIC_BUTTON.get(), Ingredient.of(ModBlocks.ARCHAIC_PLANKS.get())).group("archaic")
                .unlockedBy("has_archaic_planks", has(ModBlocks.ARCHAIC_PLANKS.get())).save(pRecipeOutput);


        // Dense Terraite

        // Dense to cobbled
        polishedRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE.get(), ModBlocks.COBBLED_DENSE_TERRAITE.get());

        // Cobbled to polished
        polishedRecipe(pRecipeOutput, ModBlocks.COBBLED_DENSE_TERRAITE.get(), ModBlocks.DENSE_POLISHED_TERRAITE.get());

        // Polished to bricks
        brickRecipe(pRecipeOutput, ModBlocks.DENSE_POLISHED_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_BRICKS.get());

        // Bricks to tiles
        brickRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE_BRICKS.get(), ModBlocks.DENSE_TERRAITE_TILES.get());


        // Dense Terraite Stonecutting

        // Dense Terraite
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE.get(), ModBlocks.COBBLED_DENSE_TERRAITE.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_POLISHED_TERRAITE.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_BRICKS.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_TILES.get(), 1);

        // Cobbled Dense Terraite
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE.get(), ModBlocks.COBBLED_DENSE_TERRAITE_STAIRS.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE.get(), ModBlocks.COBBLED_DENSE_TERRAITE_SLAB.get(), 2);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE.get(), ModBlocks.COBBLED_DENSE_TERRAITE_WALL.get(), 1);

        stonecuttingRecipe(pRecipeOutput, ModBlocks.COBBLED_DENSE_TERRAITE.get(), ModBlocks.COBBLED_DENSE_TERRAITE_STAIRS.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.COBBLED_DENSE_TERRAITE.get(), ModBlocks.COBBLED_DENSE_TERRAITE_SLAB.get(), 2);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.COBBLED_DENSE_TERRAITE.get(), ModBlocks.COBBLED_DENSE_TERRAITE_WALL.get(), 1);

        // Polished Dense Terraite
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_POLISHED_TERRAITE_STAIRS.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_POLISHED_TERRAITE_SLAB.get(), 2);

        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_POLISHED_TERRAITE.get(), ModBlocks.DENSE_POLISHED_TERRAITE_STAIRS.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_POLISHED_TERRAITE.get(), ModBlocks.DENSE_POLISHED_TERRAITE_SLAB.get(), 2);

        // Dense Terraite Bricks
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_BRICK_STAIRS.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_BRICK_SLAB.get(), 2);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_BRICK_WALL.get(), 1);

        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE_BRICKS.get(), ModBlocks.DENSE_TERRAITE_BRICK_STAIRS.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE_BRICKS.get(), ModBlocks.DENSE_TERRAITE_BRICK_SLAB.get(), 2);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE_BRICKS.get(), ModBlocks.DENSE_TERRAITE_BRICK_WALL.get(), 1);

        // Dense Terraite Tiles
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_TILE_STAIRS.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_TILE_SLAB.get(), 2);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE.get(), ModBlocks.DENSE_TERRAITE_TILE_WALL.get(), 1);

        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE_TILES.get(), ModBlocks.DENSE_TERRAITE_TILE_STAIRS.get(), 1);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE_TILES.get(), ModBlocks.DENSE_TERRAITE_TILE_SLAB.get(), 2);
        stonecuttingRecipe(pRecipeOutput, ModBlocks.DENSE_TERRAITE_TILES.get(), ModBlocks.DENSE_TERRAITE_TILE_WALL.get(), 1);


        // Dense Terraite Slabs

        slab(pRecipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_DENSE_TERRAITE_SLAB.get(), ModBlocks.COBBLED_DENSE_TERRAITE.get());
        slab(pRecipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.DENSE_POLISHED_TERRAITE_SLAB.get(), ModBlocks.DENSE_POLISHED_TERRAITE.get());
        slab(pRecipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.DENSE_TERRAITE_BRICK_SLAB.get(), ModBlocks.DENSE_TERRAITE_BRICKS.get());
        slab(pRecipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.DENSE_TERRAITE_TILE_SLAB.get(), ModBlocks.DENSE_TERRAITE_TILES.get());

        // Dense Terraite Stairs

        stairBuilder(ModBlocks.COBBLED_DENSE_TERRAITE_STAIRS.get(), Ingredient.of(ModBlocks.COBBLED_DENSE_TERRAITE.get())).group("cobbled_dense_terraite")
                .unlockedBy("has_cobbled_dense_terraite", has(ModBlocks.COBBLED_DENSE_TERRAITE.get())).save(pRecipeOutput);
        stairBuilder(ModBlocks.DENSE_POLISHED_TERRAITE_STAIRS.get(), Ingredient.of(ModBlocks.DENSE_POLISHED_TERRAITE.get())).group("dense_polished_terraite")
                .unlockedBy("has_dense_polished_terraite", has(ModBlocks.DENSE_POLISHED_TERRAITE.get())).save(pRecipeOutput);
        stairBuilder(ModBlocks.DENSE_TERRAITE_BRICK_STAIRS.get(), Ingredient.of(ModBlocks.DENSE_TERRAITE_BRICKS.get())).group("dense_terraite_bricks")
                .unlockedBy("has_dense_terraite_bricks", has(ModBlocks.DENSE_TERRAITE_BRICKS.get())).save(pRecipeOutput);
        stairBuilder(ModBlocks.DENSE_TERRAITE_TILE_STAIRS.get(), Ingredient.of(ModBlocks.DENSE_TERRAITE_TILES.get())).group("dense_terraite_tiles")
                .unlockedBy("has_dense_terraite_tiles", has(ModBlocks.DENSE_TERRAITE_TILES.get())).save(pRecipeOutput);

        // Dense Terraite Walls

        wall(pRecipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.COBBLED_DENSE_TERRAITE_WALL.get(), ModBlocks.COBBLED_DENSE_TERRAITE.get());
        wall(pRecipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.DENSE_TERRAITE_BRICK_WALL.get(), ModBlocks.DENSE_TERRAITE_BRICKS.get());
        wall(pRecipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.DENSE_TERRAITE_TILE_WALL.get(), ModBlocks.DENSE_TERRAITE_TILES.get());


        // Logs to planks
        planksFromBlock(pRecipeOutput, ModBlocks.ARCHAIC_LOG.get(),
                ModBlocks.ARCHAIC_PLANKS.get(), "archaic_planks_from_archaic_log");

        planksFromBlock(pRecipeOutput, ModBlocks.STRIPPED_ARCHAIC_LOG.get(),
                ModBlocks.ARCHAIC_PLANKS.get(), "archaic_planks_from_stripped_archaic_log");

        // Wood blocks to planks
        planksFromBlock(pRecipeOutput, ModBlocks.ARCHAIC_WOOD.get(),
                ModBlocks.ARCHAIC_PLANKS.get(), "archaic_planks_from_archaic_wood");

        planksFromBlock(pRecipeOutput, ModBlocks.STRIPPED_ARCHAIC_WOOD.get(),
                ModBlocks.ARCHAIC_PLANKS.get(), "archaic_planks_from_stripped_archaic_wood");

        // Logs to wood
        woodFromLogs(pRecipeOutput, ModBlocks.ARCHAIC_LOG.get(),
                ModBlocks.ARCHAIC_WOOD.get(), "archaic_wood_from_logs");

        woodFromLogs(pRecipeOutput, ModBlocks.STRIPPED_ARCHAIC_LOG.get(),
                ModBlocks.STRIPPED_ARCHAIC_WOOD.get(), "stripped_archaic_wood_from_logs");

        fenceBuilder(ModBlocks.ARCHAIC_FENCE.get(), Ingredient.of(ModBlocks.ARCHAIC_PLANKS.get())).group("archaic")
                .unlockedBy("has_archaic_planks", has(ModBlocks.ARCHAIC_PLANKS.get())).save(pRecipeOutput);
        fenceGateBuilder(ModBlocks.ARCHAIC_FENCE_GATE.get(), Ingredient.of(ModBlocks.ARCHAIC_PLANKS.get())).group("archaic")
                .unlockedBy("has_archaic_planks", has(ModBlocks.ARCHAIC_PLANKS.get())).save(pRecipeOutput);

        doorBuilder(ModBlocks.ARCHAIC_DOOR.get(), Ingredient.of(ModBlocks.ARCHAIC_PLANKS.get())).group("archaic")
                .unlockedBy("has_archaic_planks", has(ModBlocks.ARCHAIC_PLANKS.get())).save(pRecipeOutput);
        trapdoorBuilder(ModBlocks.ARCHAIC_TRAPDOOR.get(), Ingredient.of(ModBlocks.ARCHAIC_PLANKS.get())).group("archaic")
                .unlockedBy("has_archaic_planks", has(ModBlocks.ARCHAIC_PLANKS.get())).save(pRecipeOutput);
    }

    protected static void oreSmelting(RecipeOutput pRecipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
                                      float pExperience, int pCookingTime, String pGroup) {
        oreCooking(pRecipeOutput, RecipeSerializer.SMELTING_RECIPE, SmeltingRecipe::new, pIngredients, pCategory, pResult,
                pExperience, pCookingTime, pGroup, "_from_smelting");
    }

    protected static void oreSmoking(RecipeOutput pRecipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult,
                                     float pExperience, int pCookingTime, String pGroup) {
        oreCooking(pRecipeOutput, RecipeSerializer.SMOKING_RECIPE, SmokingRecipe::new, pIngredients, pCategory, pResult,
                pExperience, pCookingTime, pGroup, "_from_smoking");
    }

    protected static <T extends AbstractCookingRecipe> void oreCooking(RecipeOutput pRecipeOutput, RecipeSerializer<T> pCookingSerializer, AbstractCookingRecipe.Factory<T> factory,
                                                                       List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
        for(ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult, pExperience, pCookingTime, pCookingSerializer, factory).group(pGroup).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(pRecipeOutput, "elementalrealms:" + getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike));
        }
    }

    protected static void polishedRecipe(RecipeOutput pRecipeOutput, ItemLike pIngredient, ItemLike pResult) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, pResult, 4)
                .pattern("##")
                .pattern("##")
                .define('#', pIngredient)
                .unlockedBy(getHasName(pIngredient), has(pIngredient))
                .save(pRecipeOutput);
    }

    protected static void brickRecipe(RecipeOutput pRecipeOutput, ItemLike pIngredient, ItemLike pResult) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, pResult, 4)
                .pattern("##")
                .pattern("##")
                .define('#', pIngredient)
                .unlockedBy(getHasName(pIngredient), has(pIngredient))
                .save(pRecipeOutput);
    }

    protected static void stonecuttingRecipe(RecipeOutput pRecipeOutput, ItemLike pIngredient, ItemLike pResult, int count) {
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(pIngredient), RecipeCategory.BUILDING_BLOCKS, pResult, count)
                .unlockedBy(getHasName(pIngredient), has(pIngredient))
                .save(pRecipeOutput, "elementalrealms:" + getItemName(pResult) + "_from_" + getItemName(pIngredient) + "_stonecutting");
    }


    protected static void planksFromBlock(
            RecipeOutput output,
            ItemLike ingredient,
            ItemLike result,
            String recipeName
    ) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, result, 4)
                .requires(ingredient)
                .unlockedBy(getHasName(ingredient), has(ingredient))
                .save(output, "elementalrealms:" + recipeName);
    }

    protected static void woodFromLogs(
            RecipeOutput output,
            ItemLike ingredient,
            ItemLike result,
            String recipeName
    ) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, result, 3)
                .pattern("##")
                .pattern("##")
                .define('#', ingredient)
                .unlockedBy(getHasName(ingredient), has(ingredient))
                .save(output, "elementalrealms:" + recipeName);
    }

}
