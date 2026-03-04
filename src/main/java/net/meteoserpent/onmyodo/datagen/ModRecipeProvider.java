package net.meteoserpent.onmyodo.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.meteoserpent.onmyodo.item.ModItems;
import net.meteoserpent.onmyodo.util.ModTags;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter recipeExporter) {

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.BLANK_SIGIL, 1)
                .input(Items.PAPER)
                .input(Items.PAPER)
                .input(Items.STRING)
                .criterion(hasItem(Items.PAPER), conditionsFromItem(Items.PAPER))
                .offerTo(recipeExporter);

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.FIRE_SIGIL, 1)
                .input(ModItems.BLANK_SIGIL)
                .input(Items.GUNPOWDER)
                .criterion(hasItem(ModItems.BLANK_SIGIL), conditionsFromItem(ModItems.BLANK_SIGIL))
                .offerTo(recipeExporter);
        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.ICE_SIGIL, 1)
                .input(ModItems.BLANK_SIGIL)
                .input(ModTags.Items.ICE_ITEMS)
                .criterion(hasItem(ModItems.BLANK_SIGIL), conditionsFromItem(ModItems.BLANK_SIGIL))
                .offerTo(recipeExporter);
        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.POISON_SIGIL, 1)
                .input(ModItems.BLANK_SIGIL)
                .input(ModTags.Items.POSION_ITEMS)
                .criterion(hasItem(ModItems.BLANK_SIGIL), conditionsFromItem(ModItems.BLANK_SIGIL))
                .offerTo(recipeExporter);
        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.EARTH_SIGIL, 1)
                .input(ModItems.BLANK_SIGIL)
                .input(ModTags.Items.EARTH_ITEMS)
                .criterion(hasItem(ModItems.BLANK_SIGIL), conditionsFromItem(ModItems.BLANK_SIGIL))
                .offerTo(recipeExporter);
        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.WARD_SIGIL, 1)
                .input(ModItems.BLANK_SIGIL)
                .input(Items.TORCH)
                .criterion(hasItem(ModItems.BLANK_SIGIL), conditionsFromItem(ModItems.BLANK_SIGIL))
                .offerTo(recipeExporter);
        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.SHIKIGAMI_SIGIL, 1)
                .input(ModItems.BLANK_SIGIL)
                .input(Items.ARMOR_STAND)
                .input(ModItems.BLANK_SIGIL)
                .criterion(hasItem(ModItems.BLANK_SIGIL), conditionsFromItem(ModItems.BLANK_SIGIL))
                .offerTo(recipeExporter);
        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.EXPLOSION_SIGIL, 1)
                .input(ModItems.BLANK_SIGIL)
                .input(Items.GUNPOWDER)
                .input(Items.SAND)
                .criterion(hasItem(ModItems.BLANK_SIGIL), conditionsFromItem(ModItems.BLANK_SIGIL))
                .offerTo(recipeExporter);
    }
}
