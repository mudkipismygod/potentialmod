package net.goldfeesh.potentialmod;

import creativemodetab.ModCreativeModeTabs;
import net.fabricmc.api.ModInitializer;

import net.goldfeesh.potentialmod.Item.ModItems;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Potentialmod implements ModInitializer {
	public static final String MOD_ID = "potentialmod";


	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTabs.registerModCreativeModeTabs();

		ModItems.registerModItems();

	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
