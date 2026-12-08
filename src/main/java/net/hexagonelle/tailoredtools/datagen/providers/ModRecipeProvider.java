package net.hexagonelle.tailoredtools.datagen.providers;

import net.hexagonelle.tailoredtools.Const;
import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.content.registers.ItemRegistry;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModRepairRecipeBuilder;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModRepairTieredRecipeBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.injection.struct.InjectorGroupInfo;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;



public class ModRecipeProvider extends RecipeProvider {
	public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries){
		super(output,registries);
	}

	@Override
	protected void buildRecipes(@NotNull RecipeOutput recipeOutput) {

		repairTool(recipeOutput,Items.SHIELD);
		repairTool(recipeOutput,Items.BOW,ItemTags.PLANKS);
		repairTool(recipeOutput,Items.CROSSBOW,ItemTags.PLANKS);
		repairTool(recipeOutput,Items.FISHING_ROD,Items.STICK);
		repairTool(recipeOutput,Items.CARROT_ON_A_STICK,Items.CARROT);
		repairTool(recipeOutput,Items.WARPED_FUNGUS_ON_A_STICK,Items.WARPED_FUNGUS);
		repairTool(recipeOutput,Items.FLINT_AND_STEEL,Items.FLINT);
		repairTool(recipeOutput,Items.BRUSH,Items.COPPER_INGOT);
		repairTool(recipeOutput,Items.MACE);
		repairTool(recipeOutput,Items.TRIDENT,Items.OXIDIZED_COPPER);
		repairTool(recipeOutput,Items.SHEARS,Items.IRON_INGOT);

		repairAllVanillaTools(recipeOutput);

		craftHardenedWood(recipeOutput);

		craftAllHammers(recipeOutput);
		craftAllMattocks(recipeOutput);
		craftAllFellingAxes(recipeOutput);
		craftAllPaxels(recipeOutput);
		craftAllSickles(recipeOutput);
		craftAllUnearthers(recipeOutput);
	}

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
		TagKey<Item> repairMaterialTag
	) {
		new ModRepairRecipeBuilder(
			Ingredient.of(tool),
			Ingredient.of(repairMaterialTag)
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
		Item tool
	){
		new ModRepairTieredRecipeBuilder(
			Ingredient.of(tool)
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
			Item toolItem = ItemRegistry.getVanilla(toolString);
			repairTool(recipeOutput,toolItem);
		}
	}

	protected static void repairAllVanillaTools(
		RecipeOutput recipeOutput
	){
		for(String toolTypeString : Const.tieredVanillaTools){
			repairToolAllMaterialTypes(recipeOutput,toolTypeString);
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
		for(Tier craftedMaterialTier : Const.craftedToolTiers){
			craftHammer(
				recipeOutput,
				Const.toolTierPrefixMap.get(craftedMaterialTier),
				Const.toolTierMaterialMap.get(craftedMaterialTier)
			);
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
		for(Tier craftedMaterialTier : Const.craftedToolTiers){
			craftFellingAxe(
				recipeOutput,
				Const.toolTierPrefixMap.get(craftedMaterialTier),
				Const.toolTierMaterialMap.get(craftedMaterialTier)
			);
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
		for(Tier craftedMaterialTier : Const.craftedToolTiers){
			craftUnearther(
				recipeOutput,
				Const.toolTierPrefixMap.get(craftedMaterialTier),
				Const.toolTierMaterialMap.get(craftedMaterialTier)
			);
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
		for(Tier craftedMaterialTier : Const.craftedToolTiers){
			craftSickle(
				recipeOutput,
				Const.toolTierPrefixMap.get(craftedMaterialTier),
				Const.toolTierMaterialMap.get(craftedMaterialTier)
			);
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
		for(Tier toolTier : Const.craftedToolTiers){
			craftMattock(recipeOutput, Const.toolTierPrefixMap.get(toolTier));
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
		for(Tier toolTier : Const.craftedToolTiers){
			craftPaxel(recipeOutput, Const.toolTierPrefixMap.get(toolTier));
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
