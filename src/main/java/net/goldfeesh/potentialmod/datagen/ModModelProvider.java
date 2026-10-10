package net.goldfeesh.potentialmod.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.goldfeesh.potentialmod.Item.ModItems;
import net.goldfeesh.potentialmod.block.ModBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(ModBlocks.TESTBLOCK);

        blockModelGenerators.createNonTemplateHorizontalBlock(ModBlocks.INFUSER_BLOCK);


    }



    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.RINGBASE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.USELESSRING, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.POTIONRINGBASE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.POTIONRINGSPEED, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.POTIONRINGINVISIBILITY,ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.POTIONRINGJUMPBOOST,ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.POTIONRINGTURTLEMASTER,ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.POTIONRINGSTRENGTH,ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ULTIMATERING,ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MEGUMI,ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.JEVILSTAIL,ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.JEVILSTAILTEMPLATE,ModelTemplates.FLAT_ITEM);
    }
}
