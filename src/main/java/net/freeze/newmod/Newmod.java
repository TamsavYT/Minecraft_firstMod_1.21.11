package net.freeze.newmod;

import net.fabricmc.api.ModInitializer;

import net.freeze.newmod.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Newmod implements ModInitializer {
	public static final String MOD_ID = "newmod";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
	}
}