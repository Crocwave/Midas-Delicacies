package net.crocwave.midasdelicacies.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

import java.util.List;

public class ModFoods {
    public static final FoodProperties GOLDEN_BREAD_SLICE = new FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.2f)
            .alwaysEdible()
            .build();
    public static final FoodProperties GOLDEN_SWEET_BERRIES = new FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.1f)
            .alwaysEdible()
            .build();
    public static final FoodProperties GOLDEN_BAKED_POTATO = new FoodProperties.Builder()
            .nutrition(5)
            .saturationModifier(0.6f)
            .alwaysEdible()
            .build();
    public static final FoodProperties GOLDEN_STEAK = new FoodProperties.Builder()
            .nutrition(8)
            .saturationModifier(0.8f)
            .alwaysEdible()
            .build();

    public static final FoodProperties BREAD_SLICE = new FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.2f)
            .build();

    // public static final FoodProperties GOLDEN_GOBLET = new FoodProperties.Builder().nutrition(2).saturationModifier(12.8f).alwaysEdible().build();

    public static final Consumable GOLDEN_BREAD_SLICE_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1.6f).onConsume(new ApplyStatusEffectsConsumeEffect(List.of(
                    new MobEffectInstance(MobEffects.SATURATION, 8))))
            .build();

    public static final Consumable GOLDEN_SWEET_BERRIES_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1.6f).onConsume(new ApplyStatusEffectsConsumeEffect(List.of(
                    new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1))))
            .build();

    public static final Consumable GOLDEN_BAKED_POTATO_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(2.4f).onConsume(new ApplyStatusEffectsConsumeEffect(List.of(
                    new MobEffectInstance(MobEffects.LUCK, 200),
                    new MobEffectInstance(MobEffects.ABSORPTION, 1200))))
            .build();

    public static final Consumable GOLDEN_STEAK_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(2.4f).onConsume(new ApplyStatusEffectsConsumeEffect(List.of(
                    new MobEffectInstance(MobEffects.STRENGTH, 200),
                    new MobEffectInstance(MobEffects.ABSORPTION, 2400))))
            .build();

    public static final Consumable BREAD_SLICE_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(0.8f)
            .build();

    /* public static final Consumable GOLDEN_GOBLET_CONSUMABLE = Consumables.defaultDrink()
            .consumeSeconds(1.6f).onConsume(new ApplyStatusEffectsConsumeEffect(List.of(
                    new MobEffectInstance(MobEffects.STRENGTH, 200),
                    new MobEffectInstance(MobEffects.ABSORPTION, 200))))
            .build(); */
}
