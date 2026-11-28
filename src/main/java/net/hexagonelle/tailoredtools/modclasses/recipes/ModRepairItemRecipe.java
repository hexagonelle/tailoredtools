package net.hexagonelle.tailoredtools.modclasses.recipes;

import net.hexagonelle.tailoredtools.content.registers.RecipeSerializerRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.util.RecipeMatcher;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

import static net.hexagonelle.tailoredtools.content.registers.RecipeSerializerRegistry.RECIPE_SERIALIZER_MAP;
import static net.minecraft.util.Mth.floor;

public class ModRepairItemRecipe implements CraftingRecipe {
    final Ingredient toolIngredient;
    final Ingredient repairIngredient;
    final ItemStack result;
    final NonNullList<Ingredient> ingredients;

    public ModRepairItemRecipe(
        Ingredient toolIngredient,
        Ingredient repairIngredient
    ){
        this.toolIngredient = toolIngredient;
        this.repairIngredient = repairIngredient;
        this.result = new ItemStack(Items.APPLE);

        this.ingredients = NonNullList.create();
        ingredients.add(this.toolIngredient);
        ingredients.add(repairIngredient);
    }

    @Override
    public @NotNull CraftingBookCategory category() {
        return CraftingBookCategory.MISC;
    }

    @Override
    public boolean matches(@NotNull CraftingInput craftingInput, @NotNull Level level) {

        ArrayList<ItemStack> nonEmptyItems = new ArrayList<>(craftingInput.ingredientCount());
        for (var item : craftingInput.items()){
            if (!item.isEmpty()){ nonEmptyItems.add(item); }
        }
        return RecipeMatcher.findMatches(nonEmptyItems, this.ingredients) != null;
    }

    @Override
    public @NotNull ItemStack assemble(@NotNull CraftingInput craftingInput, HolderLookup.@NotNull Provider provider) {
        return this.result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width*height>=2;
    }

    @Override
    public @NotNull ItemStack getResultItem(HolderLookup.@NotNull Provider provider) {
        return this.result;
    }

    @Override
    public @NotNull NonNullList<Ingredient> getIngredients() {
        return CraftingRecipe.super.getIngredients();
    }

    public Ingredient getInputTool(){
        return this.toolIngredient;
    }

    public Ingredient getRepairMaterial(){
        return this.repairIngredient;
    }

    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return RECIPE_SERIALIZER_MAP.get("crafting_repair").get();
    }
}