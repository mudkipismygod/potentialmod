package net.goldfeesh.potentialmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.goldfeesh.potentialmod.Item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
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
                List<ItemLike> UselessRingSmeltables = List.of(ModItems.RINGBASE, ModItems.POTIONRINGBASE);
                        oreSmelting(UselessRingSmeltables, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.USELESSRING, 0f, 200, "rings");


                shaped(RecipeCategory.MISC, ModItems.POTIONRINGBASE)
                        .pattern("WBW")
                        .pattern("BRB")
                        .pattern("WBW")
                        .define('R', ModItems.RINGBASE)
                        .define('B', Items.BLAZE_POWDER)
                        .define('W', Items.NETHER_WART)
                        .unlockedBy(getHasName(ModItems.RINGBASE), has(ModItems.RINGBASE))
                        .save(output);





                shaped(RecipeCategory.MISC, ModItems.RINGBASE)
                        .pattern(" I ")
                        .pattern("I I")
                        .pattern(" I ")
                        .define('I', Items.IRON_INGOT)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .save(output);


                shaped (RecipeCategory.MISC, ModItems.POTIONRINGSPEED)
                        .pattern("GSG")
                        .pattern("SRS")
                        .pattern("GSG")
                        .define('G', Items.GLOWSTONE_DUST)
                        .define('R', ModItems.POTIONRINGBASE)
                        .define('S', Items.SUGAR)
                        .unlockedBy(getHasName(ModItems.POTIONRINGBASE), has(ModItems.POTIONRINGBASE))
                        .save(output);

                shaped (RecipeCategory.MISC, ModItems.POTIONRINGINVISIBILITY)
                        .pattern("GFG")
                        .pattern("FRF")
                        .pattern("GFG")
                        .define('G', Items.GOLDEN_CARROT)
                        .define('R', ModItems.POTIONRINGBASE)
                        .define('F', Items.FERMENTED_SPIDER_EYE)
                        .unlockedBy(getHasName(ModItems.POTIONRINGBASE), has(ModItems.POTIONRINGBASE))
                        .save(output);

                shaped (RecipeCategory.MISC, ModItems.POTIONRINGJUMPBOOST)
                        .pattern("GFG")
                        .pattern("GRG")
                        .pattern("GGG")
                        .define('G', Items.GLOWSTONE_DUST)
                        .define('R', ModItems.POTIONRINGBASE)
                        .define('F', Items.RABBIT_FOOT)
                        .unlockedBy(getHasName(ModItems.POTIONRINGBASE), has(ModItems.POTIONRINGBASE))
                        .save(output);

                shaped (RecipeCategory.MISC, ModItems.POTIONRINGTURTLEMASTER)
                        .pattern("GSG")
                        .pattern("SRS")
                        .pattern("GSG")
                        .define('G', Items.GLOWSTONE_DUST)
                        .define('R', ModItems.POTIONRINGBASE)
                        .define('S', Items.TURTLE_SCUTE)
                        .unlockedBy(getHasName(ModItems.POTIONRINGBASE), has(ModItems.POTIONRINGBASE))
                        .save(output);


                shaped (RecipeCategory.MISC, ModItems.POTIONRINGSTRENGTH)
                        .pattern("BBB")
                        .pattern("BRB")
                        .pattern("BBB")
                        .define('B', Items.BLAZE_POWDER)
                        .define('R', ModItems.POTIONRINGBASE)
                        .unlockedBy(getHasName(ModItems.POTIONRINGBASE), has(ModItems.POTIONRINGBASE))
                        .save(output);

                shaped(RecipeCategory.MISC, ModItems.ULTIMATERING)
                        .pattern(" D ")
                        .pattern("DED")
                        .pattern(" D ")
                        .define('D', Items.DIAMOND)
                        .define('E', Items.DRAGON_EGG)
                        .unlockedBy(getHasName(ModItems.POTIONRINGBASE), has(ModItems.POTIONRINGBASE))
                        .save(output);

                SmithingTransformRecipeBuilder.smithing(
                                Ingredient.of(ModItems.JEVILSTAILTEMPLATE),  // template
                                Ingredient.of(Items.IRON_LEGGINGS),                          // base item
                                Ingredient.of(ModItems.POTIONRINGBASE), // aaded item
                                //this is just for testing purposes rn
                                RecipeCategory.COMBAT,
                                ModItems.JEVILSTAIL)                                         // result
                        .unlocks("has_air", has(Items.AIR))
                        .save(output, Identifier.fromNamespaceAndPath("potentialmod", "jevilstail_smithing").toString());
            }



        };
    }

    @Override
    public String getName() {
        return "Potential Mod Recipes";
    }
}
