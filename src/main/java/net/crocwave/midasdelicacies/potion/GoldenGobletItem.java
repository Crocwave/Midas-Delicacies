package net.crocwave.midasdelicacies.potion;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.component.Consumables;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GoldenGobletItem extends PotionItem {
    public GoldenGobletItem(Properties properties) {
        super(properties.stacksTo(1)
                .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.WATER))
                .component(DataComponents.CONSUMABLE, Consumables.DEFAULT_DRINK));

    }
    @Override
    public Component getName(ItemStack stack) {
        // return Component.translatable(this.getDescriptionId()); // DEPRECATED
        PotionContents contents = stack.get(DataComponents.POTION_CONTENTS);
        String key = this.getDescriptionId();

        if (contents != null && contents.is(Potions.AWKWARD)) {
            key += ".awkward";
        } else if (contents != null && contents.is(Potions.THICK)) {
            key += ".thick";
        } else if (contents != null && contents.is(Potions.MUNDANE)) {
            key += ".mundane";
        }
        return Component.translatable(key);
    }
    public static PotionContents balance(PotionContents contents) {
        List<MobEffectInstance> effects = new ArrayList<>();

        for (MobEffectInstance old : contents.getAllEffects()) {
            int seconds = 15; // default

            /* General rule of thumb:
            0:45 -> 0:10 (or base value)
            1:30 -> 2x base value, and so on
            instant = 0:01
            0:15 good max?
            Balance is key!
             */

            boolean durationAmplifier = false;

            if (old.getEffect().equals(MobEffects.REGENERATION)) {
                seconds = 10;
            // } else if (old.getEffect().equals(MobEffects.SPEED)) {
                // seconds = 15; // <-- SAME AS DEFAULT
            // } else if  (old.getEffect().equals(MobEffects.FIRE_RESISTANCE)) {
                // seconds = 15;
            } else if (old.getEffect().equals(MobEffects.INSTANT_HEALTH)) {
                seconds = 1;
            // } else if (old.getEffect().equals(MobEffects.NIGHT_VISION)) {
                // seconds = 15;
            } else if  (old.getEffect().equals(MobEffects.STRENGTH)) {
                seconds = 5;
            // } else if (old.getEffect().equals(MobEffects.JUMP_BOOST)) {
                // seconds = 15;
            // } else if (old.getEffect().equals(MobEffects.WATER_BREATHING)) {
                // seconds = 15;
            // } else if (old.getEffect().equals(MobEffects.INVISIBILITY)) {
                // seconds = 15;
            } else if (old.getEffect().equals(MobEffects.SLOW_FALLING)) {
                seconds = 10;
            } else if (old.getEffect().equals(MobEffects.POISON)) {
                seconds = 10;
            } else if (old.getEffect().equals(MobEffects.WEAKNESS)) {
                seconds = 10;
            } else if  (old.getEffect().equals(MobEffects.SLOWNESS)) {
                seconds = 10;
            } else if (old.getEffect().equals(MobEffects.INSTANT_DAMAGE)) {
                seconds = 1;
            } else if (old.getEffect().equals(MobEffects.INFESTED)) {
                seconds = 30;
            } else if  (old.getEffect().equals(MobEffects.OOZING)) {
                seconds = 30;
            } else if (old.getEffect().equals(MobEffects.WEAVING)) {
                seconds = 30;
            } else if (old.getEffect().equals(MobEffects.WIND_CHARGED)) {
                seconds = 30;
            } else if (old.getEffect().equals(MobEffects.FREEZING)) {
                seconds = 10;
            }

            if (contents.potion().isPresent() && contents.potion().get().getRegisteredName().contains("long_")) {
                durationAmplifier = true;
            }

            if (durationAmplifier) {
                seconds *= 2;
            }

            if (old.getAmplifier() >= 1) {
                seconds /= 2;
            }


            effects.add(new MobEffectInstance(
                    old.getEffect(), seconds * 20, old.getAmplifier()));
            /* if (contents == null) { // <-- DEBUG
                System.out.println("null");
            } else if (contents.is(Potions.WATER)) {
                System.out.println("water");
            } else {
                System.out.println(contents.potion().get().getRegisteredName());
            } */

            // System.out.println(old.getEffect()); // <-- DEBUG
            // System.out.println(old.getDuration());
            // System.out.println(old.getAmplifier());
        }

        return new PotionContents(
                Optional.empty(), Optional.empty(), effects, Optional.empty());
    }
}
