package net.hexagonelle.tailoredtools.modclasses.recipes;

import net.hexagonelle.tailoredtools.content.registers.ItemRegistry;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

public class ModAnvilCraftingRecipe {

    private final Ingredient leftInputIngredient;
    private final Ingredient rightInputIngredient;
    private final Item outputItem;
    private final String recipeId;

    ModAnvilCraftingRecipe(
        Ingredient leftInputIngredient,
        Ingredient rightInputIngredient,
        Item outputItem,
        String recipeId
    ){
        this.leftInputIngredient = leftInputIngredient;
        this.rightInputIngredient = rightInputIngredient;
        this.outputItem = outputItem;
        this.recipeId = recipeId;
    }

    ModAnvilCraftingRecipe(
        Item leftInputItem,
        Item rightInputItem,
        Item outputItem,
        String recipeId
    ){
        this.leftInputIngredient = Ingredient.of(leftInputItem);
        this.rightInputIngredient = Ingredient.of(rightInputItem);
        this.outputItem = outputItem;
        this.recipeId = recipeId;
    }

    ModAnvilCraftingRecipe(
        String leftInputItemId,
        String rightInputItemId,
        String outputItemId,
        String recipeId
    ){
        this.leftInputIngredient = Ingredient.of(ItemRegistry.getItem(leftInputItemId));
        this.rightInputIngredient = Ingredient.of(ItemRegistry.getItem(rightInputItemId));
        this.outputItem = ItemRegistry.getItem(outputItemId);
        this.recipeId = recipeId;
    }

    ModAnvilCraftingRecipe(
        String leftInputItemNamespace, String leftInputItemId,
        String rightInputItemNamespace, String rightInputItemId,
        String outputItemNamespace, String outputItemId
    ){
        this.leftInputIngredient = Ingredient.of(ItemRegistry.getItem(leftInputItemNamespace, leftInputItemId));
        this.rightInputIngredient = Ingredient.of(ItemRegistry.getItem(rightInputItemNamespace, rightInputItemId));
        this.outputItem = ItemRegistry.getItem(outputItemNamespace, outputItemId);
        this.recipeId = "/" + outputItemNamespace + "/anvil_crafting/" + outputItemId;
    }

    public Ingredient getLeftInputIngredient(){ return this.leftInputIngredient; }

    public Ingredient getRightInputIngredient(){ return this.rightInputIngredient; }

    public Item getOutputItem(){ return this.outputItem; }

    public String getRecipeId(){ return this.recipeId; }

    public boolean recipeChecker(ItemStack anvilCraftingInputLeft, ItemStack anvilCraftingInputRight){
        boolean checkLeft = this.leftInputIngredient.test(anvilCraftingInputLeft);
        boolean checkRight = this.rightInputIngredient.test(anvilCraftingInputRight);

        return checkLeft && checkRight;
    }

}
