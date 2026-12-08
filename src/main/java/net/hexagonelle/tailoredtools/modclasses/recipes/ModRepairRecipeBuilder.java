package net.hexagonelle.tailoredtools.modclasses.recipes;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.NotNull;

import java.util.LinkedHashMap;
import java.util.Map;

public class ModRepairRecipeBuilder extends ShapelessRecipeBuilder {

    private final ItemStack result;
    private final ModRepairItemRecipe recipe;
    protected final Map<String, Criterion<?>> criteria = new LinkedHashMap<>();

    public ModRepairRecipeBuilder(
        Ingredient toolIngredient,
        Ingredient repairMaterialIngredient
    ){
        super(
            RecipeCategory.TOOLS,
            new ModRepairItemRecipe(toolIngredient,repairMaterialIngredient).constructResult()
        );
        this.recipe = new ModRepairItemRecipe(toolIngredient,repairMaterialIngredient);
        this.result = this.recipe.constructResult();
    }

    @Override
    public @NotNull Item getResult(){
        return this.result.getItem();
    }

    @Override
    public void save(RecipeOutput output, @NotNull ResourceLocation id) {
        Advancement.Builder advancementBuilder = output.advancement()
            .addCriterion(
                "has_the_recipe",
                RecipeUnlockedTrigger.unlocked(id))
                .rewards(AdvancementRewards.Builder.recipe(id))
                .requirements(AdvancementRequirements.Strategy.OR);
        this.criteria.forEach(advancementBuilder::addCriterion);
        // Pass the id, the recipe, and the recipe advancement into the RecipeOutput.
        output.accept(id, this.recipe, advancementBuilder.build(id.withPrefix("/recipe")));
    }
}
