package net.hexagonelle.tailoredtools.datagen.providers.recipes;

import net.hexagonelle.tailoredtools.Const;
import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.content.ModItemTags;
import net.hexagonelle.tailoredtools.content.registers.ItemRegistry;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModRepairRecipeBuilder;
import net.minecraft.advancements.Criterion;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.concurrent.CompletableFuture;



public class ModRecipeProvider extends RecipeProvider {

	public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries){
		super(output,registries);
	}

	@Override
	protected void buildRecipes(@NotNull RecipeOutput recipeOutput) {

		bluntingFlint(recipeOutput);

		repairTool(recipeOutput,Items.SHIELD,Ingredient.of(ItemTags.PLANKS));
		repairTool(recipeOutput,Items.BOW,Ingredient.of(ItemTags.PLANKS));
		repairTool(recipeOutput,Items.CROSSBOW,Ingredient.of(ItemTags.PLANKS));
		repairTool(recipeOutput,Items.FISHING_ROD,Ingredient.of(Items.STICK));
		repairTool(recipeOutput,Items.FLINT_AND_STEEL,Ingredient.of(Items.FLINT));
		repairTool(recipeOutput,Items.BRUSH,Ingredient.of(Items.COPPER_INGOT));
		repairTool(recipeOutput,Items.MACE, Ingredient.of(Items.BREEZE_ROD));
		repairTool(recipeOutput,Items.TRIDENT, Ingredient.of(Blocks.OXIDIZED_COPPER));
		repairTool(recipeOutput,Items.SHEARS, Ingredient.of(Items.IRON_INGOT));

		repairAllVanillaTools(recipeOutput);
		repairAllTailoredTools(recipeOutput);

		upgradeVanillaTools(recipeOutput);
		upgradeTailoredTools(recipeOutput);

		craftHardenedMaterial(
			recipeOutput,
			Tiers.WOOD,
			Ingredient.of(ModItemTags.WOODS),
			"woods",
			"has_logs",
			has(ItemTags.LOGS)
		);

		craftHardenedMaterial(
			recipeOutput,
			Tiers.STONE,
			Ingredient.of(Items.SMOOTH_STONE),
			"smooth_stone",
			"has_stone_materials",
			has(ItemTags.STONE_CRAFTING_MATERIALS)
		);

		craftHardenedMaterial(
			recipeOutput,
			Tiers.STONE,
			Ingredient.of(Items.POLISHED_BLACKSTONE),
			"polished_blackstone",
			"has_stone_materials",
			has(ItemTags.STONE_CRAFTING_MATERIALS)
		);

		craftHardenedMaterial(
			recipeOutput,
			Tiers.STONE,
			Ingredient.of(Items.POLISHED_DEEPSLATE),
			"polished_deepslate",
			"has_stone_materials",
			has(ItemTags.STONE_CRAFTING_MATERIALS)
		);

		craftNetheriteTool(recipeOutput,"backsword");

		craftAllHammers(recipeOutput);
		craftAllMattocks(recipeOutput);
		craftAllFellingAxes(recipeOutput);
		craftAllPaxels(recipeOutput);
		craftAllSickles(recipeOutput);
		craftAllUnearthers(recipeOutput);

		craftWastefulMattock(recipeOutput,"wooden");

	}

	protected static void bluntingFlint(
		RecipeOutput recipeOutput
	){
		ShapelessRecipeBuilder.shapeless(
			RecipeCategory.TOOLS,
			ItemRegistry.getTailoredToolsItem("blunting_flint")
		)
			.requires(Items.FLINT)
			.requires(Items.FLINT)
			.unlockedBy("has_flint",has(Items.FLINT))
			.save(
				recipeOutput,
				ResourceLocation.fromNamespaceAndPath(
					TailoredTools.MODID,
					"blunting_flint"
				)
			);
	}

	protected static void repairTool(
		RecipeOutput recipeOutput,
		Item tool,
		Ingredient repairIngredient
	){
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

	protected static void repairTool(
		RecipeOutput recipeOutput,
		TieredItem tool
	){
		Ingredient repairIngredient = tool.getTier().getRepairIngredient();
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

	protected static void repairToolAllMaterialTypes(
		RecipeOutput recipeOutput,
		String toolTypeString
	){
		for(Map.Entry<Tier,String> toolTierEntry : Const.toolTierPrefixMap.entrySet()){
			String toolString = toolTierEntry.getValue() + "_" + toolTypeString;
			Item toolItem;
			if(!ItemRegistry.getItem(toolString).equals(Blocks.AIR.asItem())){
				toolItem = ItemRegistry.getItem(toolString);
			} else {
				toolItem = ItemRegistry.getTailoredToolsItem(toolString);
			}
			repairTool(recipeOutput,(TieredItem) toolItem);
		}
	}

	protected static void repairAllVanillaTools(
		RecipeOutput recipeOutput
	){
		for(String toolTypeString : Const.tieredVanillaTools){
			repairToolAllMaterialTypes(recipeOutput,toolTypeString);
		}
	}

	protected static void repairAllTailoredTools(
		RecipeOutput recipeOutput
	){
		for(String toolTypeString : Const.tieredTailoredTools){
			repairToolAllMaterialTypes(recipeOutput,toolTypeString);
		}
	}

	protected static void craftNetheriteTool(
		RecipeOutput recipeOutput,
		String toolTypeString
	){
		SmithingTransformRecipeBuilder.smithing(
				Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
				Ingredient.of(ItemRegistry.getTailoredToolsItem("diamond_" + toolTypeString)),
				Ingredient.of(Items.NETHERITE_INGOT),
				RecipeCategory.TOOLS,
				ItemRegistry.getTailoredToolsItem("netherite_" + toolTypeString)
			)
			.unlocks("has_netherite_ingot",has(Items.NETHERITE_INGOT))
			.save(recipeOutput,"netherite_" + toolTypeString + "_smithing");
	}

	protected static void craftHammer(
		RecipeOutput recipeOutput,
		String toolPrefix,
		String toolMaterial
	){
		String hammerString = toolPrefix + "_hammer";
		String hardenedMaterial = "hardened_" + toolMaterial;
		Item hammerResult = ItemRegistry.getTailoredToolsItem(hammerString);
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, hammerResult)
			.pattern("AAA")
			.pattern(" B ")
			.pattern(" B ")
			.define('A',ItemRegistry.getTailoredToolsItem(hardenedMaterial))
			.define('B',Items.STICK)
			.unlockedBy("has_pickaxe",has(ItemTags.PICKAXES))
			.save(recipeOutput);
	}

	protected static void craftAllHammers(RecipeOutput recipeOutput){
		for(Tier craftedMaterialTier : Const.craftedToolTiers){
			craftHammer(
				recipeOutput,
				Const.toolTierPrefixMap.get(craftedMaterialTier),
				Const.toolTierMaterialMap.get(craftedMaterialTier)
			);
		}
		craftNetheriteTool(recipeOutput,"hammer");
	}

	protected static void craftFellingAxe(
		RecipeOutput recipeOutput,
		String toolPrefix,
		String toolMaterial
	){
		String fellingAxeString = toolPrefix + "_felling_axe";
		String hardenedMaterial = "hardened_" + toolMaterial;
		Item fellingAxeResult = ItemRegistry.getTailoredToolsItem(fellingAxeString);
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, fellingAxeResult)
			.pattern(" AA")
			.pattern(" BA")
			.pattern(" B ")
			.define('A',ItemRegistry.getTailoredToolsItem(hardenedMaterial))
			.define('B',Items.STICK)
			.unlockedBy("has_axe",has(ItemTags.AXES))
			.save(recipeOutput);
	}

	protected static void craftAllFellingAxes(RecipeOutput recipeOutput){
		for(Tier craftedMaterialTier : Const.craftedToolTiers){
			craftFellingAxe(
				recipeOutput,
				Const.toolTierPrefixMap.get(craftedMaterialTier),
				Const.toolTierMaterialMap.get(craftedMaterialTier)
			);
		}
		craftNetheriteTool(recipeOutput,"felling_axe");
	}

	protected static void craftUnearther(
		RecipeOutput recipeOutput,
		String toolPrefix,
		String toolMaterial
	){
		String uneartherString = toolPrefix + "_unearther";
		String hardenedMaterial = "hardened_" + toolMaterial;
		Item uneartherResult = ItemRegistry.getTailoredToolsItem(uneartherString);
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, uneartherResult)
			.pattern(" A ")
			.pattern(" B ")
			.pattern(" B ")
			.define('A',ItemRegistry.getTailoredToolsItem(hardenedMaterial))
			.define('B',Items.STICK)
			.unlockedBy("has_shovel",has(ItemTags.SHOVELS))
			.save(recipeOutput);
	}

	protected static void craftAllUnearthers(RecipeOutput recipeOutput){
		for(Tier craftedMaterialTier : Const.craftedToolTiers){
			craftUnearther(
				recipeOutput,
				Const.toolTierPrefixMap.get(craftedMaterialTier),
				Const.toolTierMaterialMap.get(craftedMaterialTier)
			);
		}
		craftNetheriteTool(recipeOutput,"unearther");
	}

	protected static void craftSickle(
		RecipeOutput recipeOutput,
		String toolPrefix,
		String toolMaterial
	){
		String sickleString = toolPrefix + "_sickle";
		String hardenedMaterial = "hardened_" + toolMaterial;
		Item sickleResult = ItemRegistry.getTailoredToolsItem(sickleString);
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, sickleResult)
			.pattern(" AA")
			.pattern(" B ")
			.pattern(" B ")
			.define('A',ItemRegistry.getTailoredToolsItem(hardenedMaterial))
			.define('B',Items.STICK)
			.unlockedBy("has_hoe",has(ItemTags.HOES))
			.save(recipeOutput);
	}

	protected static void craftAllSickles(RecipeOutput recipeOutput){
		for(Tier craftedMaterialTier : Const.craftedToolTiers){
			craftSickle(
				recipeOutput,
				Const.toolTierPrefixMap.get(craftedMaterialTier),
				Const.toolTierMaterialMap.get(craftedMaterialTier)
			);
		}
		craftNetheriteTool(recipeOutput,"sickle");
	}

	protected static void craftMattock(
		RecipeOutput recipeOutput,
		String toolPrefix
	){
		String mattockString = toolPrefix + "_mattock";
		String axeString = toolPrefix + "_axe";
		String hoeString = toolPrefix + "_hoe";

		Item mattockResult = ItemRegistry.getTailoredToolsItem(mattockString);
		Item axeInput = ItemRegistry.getItem(axeString);
		Item hoeInput = ItemRegistry.getItem(hoeString);
		TagKey<Item> shearsInput = ModItemTags.SHEARS_WITHOUT_ADVANCEMENT;

		ShapelessRecipeBuilder.shapeless(RecipeCategory.TOOLS,mattockResult)
			.requires(axeInput)
			.requires(hoeInput)
			.requires(shearsInput)
			.unlockedBy("has_shears",has(Tags.Items.TOOLS_SHEAR))
			.save(recipeOutput);
	}

	protected static void craftAllMattocks(RecipeOutput recipeOutput){
		for(Tier toolTier : Const.craftedToolTiers){
			craftMattock(recipeOutput, Const.toolTierPrefixMap.get(toolTier));
		}
		craftNetheriteTool(recipeOutput,"mattock");
	}

	protected static void craftWastefulMattock(
		RecipeOutput recipeOutput,
		String toolPrefix
	){
		String mattockString = toolPrefix + "_mattock";
		String axeString = toolPrefix + "_axe";
		String hoeString = toolPrefix + "_hoe";

		Item mattockResult = ItemRegistry.getTailoredToolsItem(mattockString);
		Item axeInput = ItemRegistry.getItem(axeString);
		Item hoeInput = ItemRegistry.getItem(hoeString);
		Item wastefulInput = ItemRegistry.getItem("tailoredtools:netherite_mattock");

		ShapelessRecipeBuilder.shapeless(RecipeCategory.TOOLS,mattockResult)
			.requires(axeInput)
			.requires(hoeInput)
			.requires(wastefulInput)
			.unlockedBy("has_shears",has(ModItemTags.SHEARS_WITHOUT_ADVANCEMENT))
			.save(recipeOutput,ResourceLocation.fromNamespaceAndPath(TailoredTools.MODID,"wasteful_mattock_craft"));
	}

	protected static void craftPaxel(
		RecipeOutput recipeOutput,
		String toolPrefix
	){
		String paxelString = toolPrefix + "_paxel";
		String pickaxeString = toolPrefix + "_pickaxe";
		String axeString = toolPrefix + "_axe";
		String shovelString = toolPrefix + "_shovel";

		Item paxelResult = ItemRegistry.getTailoredToolsItem(paxelString);
		Item pickaxeInput = ItemRegistry.getItem(pickaxeString);
		Item axeInput = ItemRegistry.getItem(axeString);
		Item shovelInput = ItemRegistry.getItem(shovelString);

		ShapelessRecipeBuilder.shapeless(RecipeCategory.TOOLS,paxelResult)
			.requires(pickaxeInput)
			.requires(axeInput)
			.requires(shovelInput)
			.unlockedBy("has_pickaxe",has(ItemTags.PICKAXES))
			.save(recipeOutput);
	}

	protected static void craftAllPaxels(RecipeOutput recipeOutput){
		for(Tier toolTier : Const.craftedToolTiers){
			craftPaxel(recipeOutput, Const.toolTierPrefixMap.get(toolTier));
		}
		craftNetheriteTool(recipeOutput,"paxel");
	}

	protected static void craftHardenedMaterial(
		RecipeOutput recipeOutput,
		Tier materialTier,
		Ingredient craftingIngredient,
		String craftingIngredientString,
		String unlockedById,
		Criterion<?> unlockedByCriterion
	){
		String hardenedMaterialID = "hardened_" + Const.toolTierMaterialMap.get(materialTier);
		Item hardenedMaterial = ItemRegistry.getTailoredToolsItem(hardenedMaterialID);
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS,hardenedMaterial)
			.pattern("AA")
			.pattern("AA")
			.define('A', craftingIngredient)
			.unlockedBy(unlockedById, unlockedByCriterion)
			.save(recipeOutput,hardenedMaterialID + "_from_" + craftingIngredientString);
	}

	protected static void upgradeTool(
		RecipeOutput recipeOutput,
		String toolNamespace,
		String toolType,
		Tier startingTier,
		Tier endingTier
	){

		String inputToolId = Const.toolTierPrefixMap.get(startingTier) + "_" + toolType;
		String hardenedMaterialId = "hardened_" + Const.toolTierMaterialMap.get(endingTier);
		String outputToolId = Const.toolTierPrefixMap.get(endingTier) + "_" + toolType;
		String recipeId = "upgrade_" + inputToolId + "_to_" + outputToolId;

		Ingredient inputToolIngredient = Ingredient.of(ItemRegistry.getItem(toolNamespace,inputToolId));
		Ingredient hardenedMaterial = Ingredient.of(ItemRegistry.getTailoredToolsItem(hardenedMaterialId));
		Item outputToolItem = ItemRegistry.getItem(toolNamespace,outputToolId);

		SmithingTransformRecipeBuilder.smithing(
			hardenedMaterial,
			inputToolIngredient,
			hardenedMaterial,
			RecipeCategory.COMBAT,
			outputToolItem
		).unlocks(
			"has_" + Const.toolTierMaterialMap.get(endingTier),
			has(endingTier.getRepairIngredient().getItems()[0].getItem())
		).save(recipeOutput,recipeId);
	}

	protected static void upgradeVanillaTools(
		RecipeOutput recipeOutput
	){
		Const.tieredVanillaTools.forEach(
			(String vanillaToolString) ->{
				Const.craftedToolTiers.forEach(
					(Tier inputToolTier) -> {
						Const.craftedToolTiers.forEach(
							(Tier outputToolTier) -> {
								if(!inputToolTier.equals(outputToolTier)){
									upgradeTool(
										recipeOutput,
										"minecraft",
										vanillaToolString,
										inputToolTier,
										outputToolTier
									);
								}
							}
						);
					}
				);
			}
		);
	}

	protected static void upgradeTailoredTools(
		RecipeOutput recipeOutput
	){
		Const.tieredTailoredTools.forEach(
			(String tailoredToolString) ->{
				Const.craftedToolTiers.forEach(
					(Tier inputToolTier) -> {
						Const.craftedToolTiers.forEach(
							(Tier outputToolTier) -> {
								if(!inputToolTier.equals(outputToolTier)){
									upgradeTool(
										recipeOutput,
										"tailoredtools",
										tailoredToolString,
										inputToolTier,
										outputToolTier
									);
								}
							}
						);
					}
				);
			}
		);
	}



}
