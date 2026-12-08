package net.hexagonelle.tailoredtools.modclasses.recipes;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.crafting.Ingredient;

public class ModRepairTieredItemRecipe extends ModRepairItemRecipe{

    final Ingredient toolIngredient;
    final Ingredient repairIngredient;
    final ItemStack result;
    final NonNullList<Ingredient> ingredients;

    public ModRepairTieredItemRecipe(Ingredient toolIngredient) {

        super(toolIngredient, null);
        TieredItem tieredToolItem = (TieredItem) toolIngredient.getItems()[0].getItem();
        this.repairIngredient = tieredToolItem.getTier().getRepairIngredient();

        this.toolIngredient = toolIngredient;
        this.result = constructResult();

        this.ingredients = NonNullList.create();
        ingredients.add(this.toolIngredient);
        ingredients.add(repairIngredient);

    }

    public Ingredient constructRepairIngredient(){
        return this.repairIngredient;
    }

}
