package net.meteoserpent.onmyodo.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.meteoserpent.onmyodo.util.ModTags;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(ModTags.Items.ICE_ITEMS)
                .add(Items.ICE)
                .add(Items.BLUE_ICE)
                .add(Items.PACKED_ICE)
                .add(Items.SNOWBALL);
        getOrCreateTagBuilder(ModTags.Items.POSION_ITEMS)
                .add(Items.POISONOUS_POTATO)
                .add(Items.SLIME_BALL)
                .add(Items.ROTTEN_FLESH);
        getOrCreateTagBuilder(ModTags.Items.EARTH_ITEMS)
                .add(Items.POINTED_DRIPSTONE)
                .add(Items.DRIPSTONE_BLOCK);
    }
}
