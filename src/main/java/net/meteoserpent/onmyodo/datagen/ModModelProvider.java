package net.meteoserpent.onmyodo.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.meteoserpent.onmyodo.item.ModItems;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {

    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.BLANK_SIGIL, Models.GENERATED);
        itemModelGenerator.register(ModItems.FIRE_SIGIL, Models.GENERATED);
        itemModelGenerator.register(ModItems.ICE_SIGIL, Models.GENERATED);
        itemModelGenerator.register(ModItems.POISON_SIGIL, Models.GENERATED);
        itemModelGenerator.register(ModItems.EARTH_SIGIL, Models.GENERATED);
        itemModelGenerator.register(ModItems.WARD_SIGIL, Models.GENERATED);
        itemModelGenerator.register(ModItems.SHIKIGAMI_SIGIL, Models.GENERATED);
        itemModelGenerator.register(ModItems.EXPLOSION_SIGIL, Models.GENERATED);
    }
}
