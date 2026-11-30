package net.hexagonelle.tailoredtools.datagen.providers;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModRepairRecipeBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.concurrent.CompletableFuture;



public class ModRecipeProvider extends RecipeProvider {
	public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries){
		super(output,registries);
	}

	@Override
	protected void buildRecipes(@NotNull RecipeOutput recipeOutput) {

		repairTool(recipeOutput,Items.SHIELD,Ingredient.of(ItemTags.PLANKS));
		repairTool(recipeOutput,Items.BOW,Ingredient.of(ItemTags.PLANKS));
		repairTool(recipeOutput,Items.CROSSBOW,Ingredient.of(ItemTags.PLANKS));
		repairTool(recipeOutput,Items.FISHING_ROD,Items.STICK);
		repairTool(recipeOutput,Items.CARROT_ON_A_STICK,Items.CARROT);
		repairTool(recipeOutput,Items.WARPED_FUNGUS_ON_A_STICK,Items.WARPED_FUNGUS);
		repairTool(recipeOutput,Items.FLINT_AND_STEEL,Items.FLINT);
		repairTool(recipeOutput,Items.BRUSH,Items.COPPER_INGOT);
		repairTool(recipeOutput,Items.MACE,Items.BREEZE_ROD);
		repairTool(recipeOutput,Items.TRIDENT,Items.OXIDIZED_COPPER);
		repairTool(recipeOutput,Items.SHEARS,Items.IRON_INGOT);
		repairVanillaTools(recipeOutput);
	}

	private static final List<String> toolsList = List.of("sword","pickaxe","axe","shovel","hoe");
	private static final List<String> toolMaterialsList = List.of(
		"wooden",
		"stone",
		"iron",
		"golden",
		"diamond",
		"netherite"
	);
	private static final List<Ingredient> materialsList = List.of(
		Ingredient.of(ItemTags.PLANKS),
		Ingredient.of(ItemTags.STONE_TOOL_MATERIALS),
		Ingredient.of(Items.IRON_INGOT),
		Ingredient.of(Items.GOLD_INGOT),
		Ingredient.of(Items.DIAMOND),
		Ingredient.of(Items.NETHERITE_SCRAP)
	);

	protected static void repairTool(
		RecipeOutput recipeOutput,
		Item tool,
		Item repairMaterial
	) {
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

	protected static void repairTool(
		RecipeOutput recipeOutput,
		Item tool,
		Ingredient repairIngredient
	) {
		new ModRepairRecipeBuilder(
			Ingredient.of(tool),
			repairIngredient
		).save(
			recipeOutput,
			ResourceLocation.fromNamespaceAndPath(
				TailoredTools.MODID,
				"crafting_repair/" + ResourceLocation.parse(tool.toString()).getPath()
			)
		);
	}

	protected static void repairTools(
		RecipeOutput recipeOutput,
		String toolMaterial,
		Ingredient repairIngredient
	){
		toolsList.forEach(
			(toolTypeString) -> {
				String toolString = toolMaterial + "_" + toolTypeString;
				Item toolItem = BuiltInRegistries.ITEM.get(ResourceLocation.parse(toolString));
				repairTool(recipeOutput,toolItem,repairIngredient);
			}
		);
	}

	protected static void repairVanillaTools(
		RecipeOutput recipeOutput
	){
		for(int i=0;i<materialsList.size();i++){
			Ingredient repairIngredient = materialsList.get(i);
			repairTools(recipeOutput,toolMaterialsList.get(i),repairIngredient);
		}

	}

}
