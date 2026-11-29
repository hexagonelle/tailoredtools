package net.hexagonelle.tailoredtools.datagen.providers;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModRepairRecipeBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;


public class ModRecipeProvider extends RecipeProvider {
	public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries){
		super(output,registries);
	}

	@Override
	protected void buildRecipes(@NotNull RecipeOutput recipeOutput) {

		repairTool(recipeOutput,Items.IRON_SWORD,Items.IRON_INGOT);
	}



	protected static void repairTool(
		RecipeOutput recipeOutput,
		Item tool,
		Item repairMaterial
	){
		new ModRepairRecipeBuilder(
			Ingredient.of(tool),
			Ingredient.of(repairMaterial)
		).save(
			recipeOutput,
			ResourceLocation.fromNamespaceAndPath(
				TailoredTools.MODID,
				"crafting_repair/" + ResourceLocation.parse(tool.toString()).getPath()
			)
		);



	}
}
