package net.hexagonelle.tailoredtools.modclasses.recipes;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.util.RecipeMatcher;
import org.jetbrains.annotations.NonBlocking;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

import static net.hexagonelle.tailoredtools.content.registers.RecipeSerializerRegistry.*;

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
        this.result = constructResult();

        this.ingredients = NonNullList.create();
        ingredients.add(this.toolIngredient);
        ingredients.add(repairIngredient);
    }

    public ItemStack constructResult(){
        return this.toolIngredient.getItems()[0];
    }

    @Override
    public @NotNull CraftingBookCategory category() {
        return CraftingBookCategory.MISC;
    }

    private ArrayList<ItemStack> nonEmptyItemsFromInput(
        @NotNull CraftingInput craftingInput
    ){
        ArrayList<ItemStack> nonEmptyItems = new ArrayList<>(craftingInput.ingredientCount());
        for(ItemStack craftingInputItemStack : craftingInput.items()){
            if (!craftingInputItemStack.isEmpty()){ nonEmptyItems.add(craftingInputItemStack); }
        }
        return nonEmptyItems;
    }

    @Override
    public boolean matches(@NotNull CraftingInput craftingInput, @NotNull Level level) {
        return RecipeMatcher.findMatches(
            nonEmptyItemsFromInput(craftingInput),
            this.ingredients
        ) != null;
    }

    @Override
    public @NotNull ItemStack assemble(@NotNull CraftingInput craftingInput, HolderLookup.@NotNull Provider provider) {

        ArrayList<ItemStack> inputList = nonEmptyItemsFromInput(craftingInput);
        ItemStack toolStack;
        if(inputList.getFirst().getItem()==toolIngredient.getItems()[0].getItem()){
            toolStack = inputList.getFirst();
        } else {
            toolStack = inputList.get(1);
        }
        int maxDamage = toolStack.getMaxDamage();
        int currentDamage = toolStack.getDamageValue();

        ItemStack resultToolStack = toolStack.copy();
        resultToolStack.setDamageValue(Mth.floor(currentDamage - 0.40*maxDamage));

        return resultToolStack;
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
        return this.ingredients;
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