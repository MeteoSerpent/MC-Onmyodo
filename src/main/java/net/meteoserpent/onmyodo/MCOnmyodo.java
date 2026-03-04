package net.meteoserpent.onmyodo;

import net.fabricmc.api.ModInitializer;

import net.meteoserpent.onmyodo.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MCOnmyodo implements ModInitializer {
	public static final String MOD_ID = "mc-onmyodo";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
	}
}