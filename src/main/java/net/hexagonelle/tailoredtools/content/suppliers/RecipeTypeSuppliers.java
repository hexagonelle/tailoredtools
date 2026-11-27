package net.hexagonelle.tailoredtools.content.suppliers;

import net.hexagonelle.tailoredtools.modclasses.recipes.ModRepairItemRecipe;
import net.minecraft.world.item.crafting.RecipeType;

public class RecipeTypeSuppliers {

    public static RecipeType<?> createRecipeType(String recipeTypeId){
        return new RecipeType<ModRepairItemRecipe>(){
            @Override
            public String toString() {
                return recipeTypeId;
            }
        };
    }

}
