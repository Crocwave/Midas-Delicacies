package net.crocwave.midasdelicacies.datagen;

import net.crocwave.midasdelicacies.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {

                shaped(RecipeCategory.FOOD, ModItems.GOLDEN_BREAD_SLICE)
                        .pattern("NNN")
                        .pattern("NBN")
                        .pattern("NNN")
                        .define('B', ModItems.BREAD_SLICE)
                        .define('N', Items.GOLD_NUGGET)
                        .unlockedBy(getHasName(ModItems.BREAD_SLICE), has(ModItems.BREAD_SLICE))
                        .unlockedBy(getHasName(Items.GOLD_NUGGET), has(Items.GOLD_NUGGET))
                        .group("food")
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.GOLDEN_SWEET_BERRIES)
                        .pattern("NNN")
                        .pattern("NSN")
                        .pattern("NNN")
                        .define('S', Items.SWEET_BERRIES)
                        .define('N', Items.GOLD_NUGGET)
                        .unlockedBy(getHasName(Items.SWEET_BERRIES), has(Items.SWEET_BERRIES))
                        .unlockedBy(getHasName(Items.GOLD_NUGGET), has(Items.GOLD_NUGGET))
                        .group("food")
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.GOLDEN_BAKED_POTATO)
                        .pattern("III")
                        .pattern("IBI")
                        .pattern("III")
                        .define('B', Items.BAKED_POTATO)
                        .define('I', Items.GOLD_INGOT)
                        .unlockedBy(getHasName(Items.BAKED_POTATO), has(Items.BAKED_POTATO))
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .group("food")
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.GOLDEN_STEAK)
                        .pattern("III")
                        .pattern("ISI")
                        .pattern("III")
                        .define('S', Items.COOKED_BEEF)
                        .define('I', Items.GOLD_INGOT)
                        .unlockedBy(getHasName(Items.COOKED_BEEF), has(Items.COOKED_BEEF))
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .group("food")
                        .save(output);

                shaped(RecipeCategory.FOOD, ModItems.BREAD_SLICE, 3)
                        .pattern("B")
                        .define('B', Items.BREAD)
                        .unlockedBy(getHasName(Items.BREAD), has(Items.BREAD))
                        .group("food")
                        .save(output);

                shaped(RecipeCategory.MISC, ModItems.EMPTY_GOLDEN_GOBLET, 3)
                        .pattern("I I")
                        .pattern(" N ")
                        .pattern(" I ")
                        .define('I', Items.GOLD_INGOT)
                        .define('N', Items.GOLD_NUGGET)
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .unlockedBy(getHasName(Items.GOLD_NUGGET), has(Items.GOLD_NUGGET))
                        .group("ingredients")
                        .save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "Midas' Delicacies Recipes";
    }
}
