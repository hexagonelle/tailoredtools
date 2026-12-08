package net.hexagonelle.tailoredtools.datagen.providers;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.content.registers.ItemRegistry;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModRepairRecipeBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;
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

		craftHardenedWood(recipeOutput);

		craftAllHammers(recipeOutput);
		craftAllMattocks(recipeOutput);
		craftAllFellingAxes(recipeOutput);
		craftAllPaxels(recipeOutput);
		craftAllSickles(recipeOutput);
		craftAllUnearthers(recipeOutput);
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
	private static final List<String> hardenedMaterialsList = List.of(
		"wood",
		"stone",
		"iron",
		"gold",
		"diamond"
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

	protected static void craftHammer(
		RecipeOutput recipeOutput,
		String toolPrefix,
		String toolMaterial
	){
		String hammerString = toolPrefix + "_hammer";
		String hardenedMaterial = "hardened_" + toolMaterial;
		Item hammerResult = ItemRegistry.getModded(hammerString);
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, hammerResult)
			.pattern("AAA")
			.pattern(" B ")
			.pattern(" B ")
			.define('A',ItemRegistry.getModded(hardenedMaterial))
			.define('B',ItemRegistry.getVanilla("stick"))
			.unlockedBy("has_pickaxe",has(ItemTags.PICKAXES))
			.save(recipeOutput);
	}

	protected static void craftAllHammers(RecipeOutput recipeOutput){
		for(int i=0;i<hardenedMaterialsList.size();i++){
			craftHammer(recipeOutput, toolMaterialsList.get(i),hardenedMaterialsList.get(i));
		}
	}

	protected static void craftFellingAxe(
		RecipeOutput recipeOutput,
		String toolPrefix,
		String toolMaterial
	){
		String fellingAxeString = toolPrefix + "_felling_axe";
		String hardenedMaterial = "hardened_" + toolMaterial;
		Item fellingAxeResult = ItemRegistry.getModded(fellingAxeString);
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, fellingAxeResult)
			.pattern(" AA")
			.pattern(" BA")
			.pattern(" B ")
			.define('A',ItemRegistry.getModded(hardenedMaterial))
			.define('B',ItemRegistry.getVanilla("stick"))
			.unlockedBy("has_axe",has(ItemTags.AXES))
			.save(recipeOutput);
	}

	protected static void craftAllFellingAxes(RecipeOutput recipeOutput){
		for(int i=0;i<hardenedMaterialsList.size();i++){
			craftFellingAxe(recipeOutput, toolMaterialsList.get(i),hardenedMaterialsList.get(i));
		}
	}

	protected static void craftUnearther(
		RecipeOutput recipeOutput,
		String toolPrefix,
		String toolMaterial
	){
		String uneartherString = toolPrefix + "_unearther";
		String hardenedMaterial = "hardened_" + toolMaterial;
		Item uneartherResult = ItemRegistry.getModded(uneartherString);
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, uneartherResult)
			.pattern(" A ")
			.pattern(" B ")
			.pattern(" B ")
			.define('A',ItemRegistry.getModded(hardenedMaterial))
			.define('B',ItemRegistry.getVanilla("stick"))
			.unlockedBy("has_shovel",has(ItemTags.SHOVELS))
			.save(recipeOutput);
	}

	protected static void craftAllUnearthers(RecipeOutput recipeOutput){
		for(int i=0;i<hardenedMaterialsList.size();i++){
			craftUnearther(recipeOutput, toolMaterialsList.get(i),hardenedMaterialsList.get(i));
		}
	}

	protected static void craftSickle(
		RecipeOutput recipeOutput,
		String toolPrefix,
		String toolMaterial
	){
		String sickleString = toolPrefix + "_sickle";
		String hardenedMaterial = "hardened_" + toolMaterial;
		Item sickleResult = ItemRegistry.getModded(sickleString);
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, sickleResult)
			.pattern(" AA")
			.pattern(" B ")
			.pattern(" B ")
			.define('A',ItemRegistry.getModded(hardenedMaterial))
			.define('B',ItemRegistry.getVanilla("stick"))
			.unlockedBy("has_hoe",has(ItemTags.HOES))
			.save(recipeOutput);
	}

	protected static void craftAllSickles(RecipeOutput recipeOutput){
		for(int i=0;i<hardenedMaterialsList.size();i++){
			craftSickle(recipeOutput, toolMaterialsList.get(i),hardenedMaterialsList.get(i));
		}
	}

	protected static void craftMattock(
		RecipeOutput recipeOutput,
		String toolPrefix
	){
		String mattockString = toolPrefix + "_mattock";
		String axeString = toolPrefix + "_axe";
		String hoeString = toolPrefix + "_hoe";

		Item mattockResult = ItemRegistry.getModded(mattockString);
		Item axeInput = ItemRegistry.getVanilla(axeString);
		Item hoeInput = ItemRegistry.getVanilla(hoeString);
		TagKey<Item> shearsInput = Tags.Items.TOOLS_SHEAR;

		ShapelessRecipeBuilder.shapeless(RecipeCategory.TOOLS,mattockResult)
			.requires(axeInput)
			.requires(hoeInput)
			.requires(shearsInput)
			.unlockedBy("has_shears",has(Tags.Items.TOOLS_SHEAR))
			.save(recipeOutput);
	}

	protected static void craftAllMattocks(RecipeOutput recipeOutput){
		for(String toolPrefix : toolMaterialsList){
			craftMattock(recipeOutput, toolPrefix);
		}
	}

	protected static void craftPaxel(
		RecipeOutput recipeOutput,
		String toolPrefix
	){
		String paxelString = toolPrefix + "_paxel";
		String pickaxeString = toolPrefix + "_pickaxe";
		String axeString = toolPrefix + "_axe";
		String shovelString = toolPrefix + "_shovel";

		Item paxelResult = ItemRegistry.getModded(paxelString);
		Item pickaxeInput = ItemRegistry.getVanilla(pickaxeString);
		Item axeInput = ItemRegistry.getVanilla(axeString);
		Item shovelInput = ItemRegistry.getVanilla(shovelString);

		ShapelessRecipeBuilder.shapeless(RecipeCategory.TOOLS,paxelResult)
			.requires(pickaxeInput)
			.requires(axeInput)
			.requires(shovelInput)
			.unlockedBy("has_pickaxe",has(ItemTags.PICKAXES))
			.save(recipeOutput);
	}

	protected static void craftAllPaxels(RecipeOutput recipeOutput){
		for(String toolPrefix : toolMaterialsList){
			craftPaxel(recipeOutput, toolPrefix);
		}
	}

	protected static void craftHardenedWood(
		RecipeOutput recipeOutput
	){
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS,ItemRegistry.getModded("hardened_wood"))
			.pattern("AA")
			.pattern("AA")
			.define('A', Items.OAK_WOOD)
			.unlockedBy("has_logs",has(ItemTags.LOGS))
			.save(recipeOutput);
	}

}
