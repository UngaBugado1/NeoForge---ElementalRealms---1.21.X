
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
}
