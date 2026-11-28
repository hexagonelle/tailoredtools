package net.hexagonelle.tailoredtools.modclasses.recipes;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.core.NonNullList;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.NotNull;

public class ModRepairRecipeBuilder extends ShapelessRecipeBuilder {

    private final Ingredient toolIngredient;
    private final Ingredient repairMaterialIngredient;


    public ModRepairRecipeBuilder(
        Ingredient toolIngredient,
        Ingredient repairMaterialIngredient
    ){
        super(
            RecipeCategory.TOOLS,
            new ModRepairItemRecipe(
              NonNullList.of(toolIngredient,toolIngredient,repairMaterialIngredient)
            ).getCraftingResult()
        );
        this.toolIngredient = toolIngredient;
        this.repairMaterialIngredient = repairMaterialIngredient;
    }

    @Override
    public void save(RecipeOutput output, @NotNull ResourceLocation id) {
        Advancement.Builder advancementBuilder =
            output.advancement().addCriterion(
                "has_the_recipe",
                RecipeUnlockedTrigger
                    .unlocked(id))
                    .rewards(AdvancementRewards.Builder.recipe(id))
                    .requirements(AdvancementRequirements.Strategy.OR);
        // Our factory parameters are the result, the block state, and the ingredient.
        ModRepairItemRecipe recipe = new ModRepairItemRecipe(
            NonNullList.of(
                this.toolIngredient,
                this.toolIngredient,
                this.repairMaterialIngredient
            )
        );
        // Pass the id, the recipe, and the recipe advancement into the RecipeOutput.
        output.accept(id, recipe, advancementBuilder.build(id.withPrefix("recipes/")));
    }
}
