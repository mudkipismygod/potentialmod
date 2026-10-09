package net.goldfeesh.potentialmod;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.goldfeesh.potentialmod.datagen.ModBlockLootTableProvider;
import net.goldfeesh.potentialmod.datagen.ModBlocksTagProvider;
import net.goldfeesh.potentialmod.datagen.ModModelProvider;
import net.goldfeesh.potentialmod.datagen.ModRecipeProvider;


public class PotentialmodDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModRecipeProvider::new);
		pack.addProvider(ModBlocksTagProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
	}
}
