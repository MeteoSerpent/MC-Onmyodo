package net.meteoserpent.onmyodo;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.meteoserpent.onmyodo.datagen.ModItemTagProvider;
import net.meteoserpent.onmyodo.datagen.ModModelProvider;
import net.meteoserpent.onmyodo.datagen.ModRecipeProvider;

public class MCOnmyodoDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModItemTagProvider::new);
		pack.addProvider(ModRecipeProvider::new);
	}
}
