package net.crocwave.midasdelicacies.datagen;

import net.crocwave.midasdelicacies.MidasDelicacies;
import net.crocwave.midasdelicacies.item.ModItems;
import net.crocwave.midasdelicacies.potion.ModPotions;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.BrewingRecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Recipe;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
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

                // The following are recipes for the Golden Goblet Potions:

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.WATER, Items.NETHER_WART, Potions.AWKWARD)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_awkward_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.WATER, Items.SUGAR, Potions.MUNDANE)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_mundane_potion_sugar");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.WATER, Items.RABBIT_FOOT, Potions.MUNDANE)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_mundane_potion_rabbit_foot");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.WATER, Items.GLISTERING_MELON_SLICE, Potions.MUNDANE)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_mundane_potion_glistering_melon_slice");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.WATER, Items.SPIDER_EYE, Potions.MUNDANE)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_mundane_potion_spider_eye");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.WATER, Items.MAGMA_CREAM, Potions.MUNDANE)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_mundane_potion_magma_cream");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.WATER, Items.BLAZE_POWDER, Potions.MUNDANE)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_mundane_potion_blaze_powder");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.WATER, Items.GHAST_TEAR, Potions.MUNDANE)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_mundane_potion_ghast_tear");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.WATER, Items.REDSTONE, Potions.MUNDANE)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_mundane_potion_redstone");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.WATER, Items.GLOWSTONE_DUST, Potions.THICK)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_thick_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Items.GHAST_TEAR, Potions.REGENERATION)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_regeneration_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.REGENERATION, Items.REDSTONE, Potions.LONG_REGENERATION)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_long_regeneration_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.REGENERATION, Items.GLOWSTONE_DUST, Potions.STRONG_REGENERATION)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_strong_regeneration_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Items.SUGAR, Potions.SWIFTNESS)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_swiftness_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.SWIFTNESS, Items.REDSTONE, Potions.LONG_SWIFTNESS)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_long_swiftness_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.SWIFTNESS, Items.GLOWSTONE_DUST, Potions.STRONG_SWIFTNESS)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_strong_swiftness_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Items.MAGMA_CREAM, Potions.FIRE_RESISTANCE)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_fire_resistance__potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.FIRE_RESISTANCE, Items.REDSTONE, Potions.LONG_FIRE_RESISTANCE)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_long_fire_resistance_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Items.GLISTERING_MELON_SLICE, Potions.HEALING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_healing_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.HEALING, Items.GLOWSTONE_DUST, Potions.STRONG_HEALING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_strong_healing_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Items.GOLDEN_CARROT, Potions.NIGHT_VISION)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_night_vision_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.NIGHT_VISION, Items.REDSTONE, Potions.LONG_NIGHT_VISION)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_long_night_vision_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Items.BLAZE_POWDER, Potions.STRENGTH)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_strength_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.STRENGTH, Items.REDSTONE, Potions.LONG_STRENGTH)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_long_strength_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.STRENGTH, Items.GLOWSTONE_DUST, Potions.STRONG_STRENGTH)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_strong_strength_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Items.RABBIT_FOOT, Potions.LEAPING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_leaping_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.LEAPING, Items.REDSTONE, Potions.LONG_LEAPING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_long_leaping_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.LEAPING, Items.GLOWSTONE_DUST, Potions.STRONG_LEAPING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_strong_leaping_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Items.TURTLE_HELMET, Potions.WATER_BREATHING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_water_breathing_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.WATER_BREATHING, Items.REDSTONE, Potions.LONG_WATER_BREATHING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_long_water_breathing_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.NIGHT_VISION, Items.FERMENTED_SPIDER_EYE, Potions.INVISIBILITY)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_invisibility_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.LONG_NIGHT_VISION, Items.FERMENTED_SPIDER_EYE, Potions.LONG_INVISIBILITY)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_long_invisibility_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.INVISIBILITY, Items.REDSTONE, Potions.LONG_INVISIBILITY)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_long_invisibility_potion_redstone");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Items.PHANTOM_MEMBRANE, Potions.SLOW_FALLING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_slow_falling_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.SLOW_FALLING, Items.REDSTONE, Potions.LONG_SLOW_FALLING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_long_slow_falling_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Items.SPIDER_EYE, Potions.POISON)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_poison_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.POISON, Items.REDSTONE, Potions.LONG_POISON)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_long_poison_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.POISON, Items.GLOWSTONE_DUST, Potions.STRONG_POISON)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_strong_poison_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.WATER, Items.FERMENTED_SPIDER_EYE, Potions.WEAKNESS)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_weakness_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.WEAKNESS, Items.REDSTONE, Potions.LONG_WEAKNESS)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_long_weakness_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.SWIFTNESS, Items.FERMENTED_SPIDER_EYE, Potions.SLOWNESS)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_slowness_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.LONG_SWIFTNESS, Items.FERMENTED_SPIDER_EYE, Potions.LONG_SLOWNESS)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_long_slowness_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.SLOWNESS, Items.GLOWSTONE_DUST, Potions.STRONG_SLOWNESS)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_strong_slowness_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.HEALING, Items.FERMENTED_SPIDER_EYE, Potions.HARMING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_harming_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.STRONG_HEALING, Items.FERMENTED_SPIDER_EYE, Potions.STRONG_HARMING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_strong_harming_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.HARMING, Items.GLOWSTONE_DUST, Potions.STRONG_HARMING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_strong_harming_potion_glowstone");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.POISON, Items.FERMENTED_SPIDER_EYE, Potions.HARMING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_harming_potion_from_poison");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.STRONG_POISON, Items.FERMENTED_SPIDER_EYE, Potions.STRONG_HARMING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_strong_harming_potion_from_strong_poison");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Items.STONE.asItem(), Potions.INFESTED)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_infested_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Items.SLIME_BLOCK.asItem(), Potions.OOZING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_oozing_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Items.COBWEB.asItem(), Potions.WEAVING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_weaving_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Items.BREEZE_ROD, Potions.WIND_CHARGED)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_wind_charged_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.AWKWARD, Items.ICE_BALL, Potions.FREEZING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_freezing_potion");
                }

                for (Item potion : List.of(ModItems.GOLDEN_GOBLET)) {
                    BrewingRecipeBuilder.brewingMix(potion, Potions.FREEZING, Items.REDSTONE, Potions.LONG_FREEZING)
                            .save(output, MidasDelicacies.MOD_ID + ":brewing/" + getItemName(potion) + "_long_freezing_potion");
                }

            }

            ;
        };
    }
}