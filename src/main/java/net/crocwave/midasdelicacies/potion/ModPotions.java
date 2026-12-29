package net.crocwave.midasdelicacies.potion;

import net.crocwave.midasdelicacies.MidasDelicacies;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.alchemy.Potion;

public class ModPotions {
    // public static final Holder<Potion> GOBLET_POTION = registerPotion("goblet_potion", <-- Earlier testing, DO NOT USE!
            // new Potion("goblet_potion", new MobEffectInstance(MobEffects.GLOWING, 1200, 0)));

    private static Holder<Potion> registerPotion(String name, Potion potion) {
        return Registry.registerForHolder(BuiltInRegistries.POTION, Identifier.fromNamespaceAndPath(MidasDelicacies.MOD_ID, name), potion);
    }

    public static void registerPotions() {
        MidasDelicacies.LOGGER.info("Registering Potions for " + MidasDelicacies.MOD_ID);
    }
}
