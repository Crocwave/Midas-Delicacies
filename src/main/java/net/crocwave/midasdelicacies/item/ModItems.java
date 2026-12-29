package net.crocwave.midasdelicacies.item;

import net.crocwave.midasdelicacies.MidasDelicacies;
import net.crocwave.midasdelicacies.food.ModFoods;
import net.crocwave.midasdelicacies.potion.EmptyGoldenGobletItem;
import net.crocwave.midasdelicacies.potion.GoldenGobletItem;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.component.ItemLore;

import java.util.List;
import java.util.function.Function;

public class ModItems {
    public static Item GOLDEN_BREAD_SLICE = registerItem("golden_bread_slice", properties -> new Item(properties
            .food(ModFoods.GOLDEN_BREAD_SLICE, ModFoods.GOLDEN_BREAD_SLICE_CONSUMABLE)));
    public static Item GOLDEN_SWEET_BERRIES = registerItem("golden_sweet_berries", properties -> new Item(properties
            .food(ModFoods.GOLDEN_SWEET_BERRIES, ModFoods.GOLDEN_SWEET_BERRIES_CONSUMABLE)));
    public static Item GOLDEN_BAKED_POTATO = registerItem("golden_baked_potato", properties -> new Item(properties
            .food(ModFoods.GOLDEN_BAKED_POTATO, ModFoods.GOLDEN_BAKED_POTATO_CONSUMABLE)));
    public static Item GOLDEN_STEAK = registerItem("golden_steak", properties -> new Item(properties
            .food(ModFoods.GOLDEN_STEAK, ModFoods.GOLDEN_STEAK_CONSUMABLE)));

    public static Item BREAD_SLICE = registerItem("bread_slice", properties -> new Item(properties
            .food(ModFoods.BREAD_SLICE, ModFoods.BREAD_SLICE_CONSUMABLE)));

    public static Item EMPTY_GOLDEN_GOBLET = registerItem("empty_golden_goblet", properties -> new EmptyGoldenGobletItem(properties
            .stacksTo(3)
            .component(DataComponents.LORE,
            new ItemLore(List.of(
                    Component.translatable("tooltip.midas-delicacies.empty")
                            .withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC))))));

    public static Item GOLDEN_GOBLET = registerItem("golden_goblet", properties -> new GoldenGobletItem(properties
            .stacksTo(1)
            .usingConvertsTo(EMPTY_GOLDEN_GOBLET)
            // .component(DataComponents.POTION_DURATION_SCALE, 0.05f)
            .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.WATER))
            .component(DataComponents.CONSUMABLE, Consumables.DEFAULT_DRINK)));


    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MidasDelicacies.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MidasDelicacies.MOD_ID, name)))));
    }


    public static void registerModItems() {
        MidasDelicacies.LOGGER.info("Registering Mod Items for" + MidasDelicacies.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(output -> {
            output.accept(BREAD_SLICE);

            output.accept(GOLDEN_BREAD_SLICE);
            output.accept(GOLDEN_SWEET_BERRIES);
            output.accept(GOLDEN_BAKED_POTATO);
            output.accept(GOLDEN_STEAK);

            output.accept(EMPTY_GOLDEN_GOBLET);
            output.accept(GOLDEN_GOBLET);
        });
    }
}
