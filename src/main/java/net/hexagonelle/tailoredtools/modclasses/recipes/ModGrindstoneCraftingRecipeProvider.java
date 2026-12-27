package net.hexagonelle.tailoredtools.modclasses.recipes;

import net.hexagonelle.tailoredtools.Const;
import net.minecraft.world.item.Tier;

import java.util.ArrayList;
import java.util.List;

public class ModGrindstoneCraftingRecipeProvider {
	private static final List<ModGrindstoneCraftingRecipe> grindstoneCraftingRecipesList = new ArrayList<>();


	public static List<ModGrindstoneCraftingRecipe> buildGrindstoneCraftingRecipes(){
		Const.craftedToolTiers.forEach(
			(toolTier) -> grindstoneCraftingRecipesList.add(backswordRecipe(toolTier))
		);
		return grindstoneCraftingRecipesList;
	}

	public static ModGrindstoneCraftingRecipe backswordRecipe(
		Tier backswordTier
	){
		String toolPrefix = Const.toolTierPrefixMap.get(backswordTier);
		return new ModGrindstoneCraftingRecipe(
			"minecraft",toolPrefix + "_sword",
			"tailoredtools", "blunting_flint",
			"tailoredtools", toolPrefix + "_backsword"
		);
	}
}
