package net.crocwave.midasdelicacies.datagen;

import net.crocwave.midasdelicacies.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.GOLDEN_BREAD_SLICE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GOLDEN_SWEET_BERRIES, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GOLDEN_BAKED_POTATO, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GOLDEN_STEAK, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.BREAD_SLICE, ModelTemplates.FLAT_ITEM);

        // itemModelGenerators.generateFlatItem(ModItems.EMPTY_GOLDEN_GOBLET, ModelTemplates.FLAT_ITEM);
    }
}
