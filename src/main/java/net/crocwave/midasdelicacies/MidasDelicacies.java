package net.crocwave.midasdelicacies;

import net.crocwave.midasdelicacies.item.ModItems;
import net.crocwave.midasdelicacies.potion.GoldenGobletItem;
import net.crocwave.midasdelicacies.potion.ModPotions;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.registry.FabricPotionBrewingBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.component.TooltipDisplay;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MidasDelicacies implements ModInitializer {
    public static final String MOD_ID = "midas-delicacies";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.registerModItems();
        ModPotions.registerPotions();

        FabricPotionBrewingBuilder.BUILD.register(builder -> {
            builder.addContainer(ModItems.GOLDEN_GOBLET);
        });

        UseItemCallback.EVENT.register((player, level, hand) -> {
            ItemStack food = player.getMainHandItem();
            ItemStack goblet = player.getOffhandItem();

            if (hand != InteractionHand.MAIN_HAND
                    || !goblet.is(ModItems.GOLDEN_GOBLET)
                    || !food.has(DataComponents.FOOD)) {
                return InteractionResult.PASS; // behave normally
            }

            PotionContents contents = goblet.get(DataComponents.POTION_CONTENTS);
            if (contents == null || contents.is(Potions.WATER)) {
                return InteractionResult.PASS; // nothing to add
            }

            if (!level.isClientSide()) {
                ItemStack laced = food.split(16); // sixteen pieces (1/4 regular stack)
                laced.set(DataComponents.POTION_CONTENTS, GoldenGobletItem.balance(contents));
                laced.set(DataComponents.TOOLTIP_DISPLAY,
                        TooltipDisplay.DEFAULT.withHidden(DataComponents.POTION_CONTENTS, true));

                player.setItemInHand(InteractionHand.OFF_HAND,
                        new ItemStack(ModItems.EMPTY_GOLDEN_GOBLET));
                String effectList = ("");
                for (MobEffectInstance old : GoldenGobletItem.balance(contents).getAllEffects()) {
                    if (!effectList.isEmpty()) {
                        effectList += ", ";
                    }
                    String amplifier = ("0");
                    int seconds = old.getDuration() / 20;
                    if (old.getAmplifier() == 0) {
                        amplifier = ("I");
                    } else if (old.getAmplifier() == 1) {
                        amplifier = ("II");
                    } else if (old.getAmplifier() == 2) {
                        amplifier = ("III");
                    } else if (old.getAmplifier() == 3) {
                        amplifier = ("IV");
                    } else if (old.getAmplifier() == 4) {
                        amplifier = ("V");
                    }
                    effectList += old.getEffect().value().getDisplayName().getString() + " " + amplifier + " (" + seconds + "s)";
                }
                player.sendOverlayMessage(Component.literal("Laced " + laced.getCount() + "x " + laced.getHoverName().getString() + ": " + effectList)
                        .withStyle(ChatFormatting.RED));
                if (food.isEmpty()) {
                    player.setItemInHand(InteractionHand.MAIN_HAND, laced);
                } else {
                    player.getInventory().placeItemBackInInventory(laced);
                }
            }
            return InteractionResult.SUCCESS;
        });
    }
}
