package net.hexagonelle.tailoredtools.modclasses.recipes;

import net.hexagonelle.tailoredtools.Const;
import net.hexagonelle.tailoredtools.content.registers.ItemRegistry;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;

import java.util.ArrayList;
import java.util.List;

public class ModAnvilCraftingRecipeProvider {
    private static final List<ModAnvilCraftingRecipe> anvilCraftingRecipesList = new ArrayList<>();


    public static List<ModAnvilCraftingRecipe> buildAnvilCraftingRecipes(){
        Const.craftedToolTiers.forEach(
            (craftedToolTier) -> {
                if (!craftedToolTier.equals(Tiers.WOOD)) {
                    anvilCraftingRecipesList.add(drillRecipe(craftedToolTier));
                    anvilCraftingRecipesList.add(hardenedRecipe(craftedToolTier));
                }
            }
        );
        return anvilCraftingRecipesList;
    }

    public static ModAnvilCraftingRecipe drillRecipe(
        Tier drillTier
    ){
        String drillPrefix = Const.toolTierPrefixMap.get(drillTier);
        return new ModAnvilCraftingRecipe(
            "tailoredtools",drillPrefix + "_hammer",
            "tailoredtools", drillPrefix + "_unearther",
            "tailoredtools", drillPrefix + "_drill"
        );
    }

    public static ModAnvilCraftingRecipe hardenedRecipe(
        Tier hardenedMaterialTier
    ){
        String hardenedName = "hardened_" + Const.toolTierMaterialMap.get(hardenedMaterialTier);

        return new ModAnvilCraftingRecipe(
            hardenedMaterialTier.getRepairIngredient(),
            hardenedMaterialTier.getRepairIngredient(),
            ItemRegistry.getTailoredToolsItem(hardenedName),
            "/tailoredtools/anvil_crafting/" + hardenedName
        );
    }

}
