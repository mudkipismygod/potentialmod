package net.goldfeesh.potentialmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.goldfeesh.potentialmod.Item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output){

            @Override
            public void buildRecipes() {
                List<ItemLike> UselessRingSmeltables = List.of(ModItems.RINGBASE);
                        oreSmelting(UselessRingSmeltables, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.USELESSRING, 0f, 200, "rings");

                shaped(RecipeCategory.MISC, ModItems.RINGBASE)
                        .pattern(" R ")
                        .pattern("R R")
                        .pattern(" R ")
                        .define('R', net.minecraft.world.item.Items.IRON_INGOT)
                        .unlockedBy(getHasName(net.minecraft.world.item.Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .save(output);


            }
        };
    }

    @Override
    public String getName() {
        return "Potential Mod Recipes";
    }
}
