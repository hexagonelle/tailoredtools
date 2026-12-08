package net.hexagonelle.tailoredtools.modclasses.recipes;

import net.minecraft.advancements.Criterion;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.LinkedHashMap;
import java.util.Map;

public class ModRepairTieredRecipeBuilder extends ModRepairRecipeBuilder {

    private final ItemStack result;
    private final ModRepairItemRecipe recipe;
    protected final Map<String, Criterion<?>> criteria = new LinkedHashMap<>();

    public ModRepairTieredRecipeBuilder(
        Ingredient toolIngredient
    ){
        super(
            toolIngredient,
            Ingredient.of(new ModRepairTieredItemRecipe(toolIngredient).constructResult())
        );
        ModRepairTieredItemRecipe repairTieredItemRecipe = new ModRepairTieredItemRecipe(toolIngredient);
        this.recipe = repairTieredItemRecipe;
        this.result = repairTieredItemRecipe.constructResult();
    }
}
