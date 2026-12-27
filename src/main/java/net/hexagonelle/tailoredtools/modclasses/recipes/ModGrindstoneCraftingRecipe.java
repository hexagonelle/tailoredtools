package net.hexagonelle.tailoredtools.modclasses.recipes;

import net.hexagonelle.tailoredtools.content.registers.ItemRegistry;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

public class ModGrindstoneCraftingRecipe {

	private final Ingredient topInputIngredient;
	private final Ingredient bottomInputIngredient;
	private final ItemStack outputStack;
	private final String recipeId;

	ModGrindstoneCraftingRecipe(
		Ingredient topInputIngredient,
		Ingredient bottomInputIngredient,
		ItemStack outputStack,
		String recipeId
	){
		this.topInputIngredient = topInputIngredient;
		this.bottomInputIngredient = bottomInputIngredient;
		this.outputStack = outputStack;
		this.recipeId = recipeId;
	}

	ModGrindstoneCraftingRecipe(
		Item topInputItem,
		Item bottomInputItem,
		ItemStack outputStack,
		String recipeId
	){
		this.topInputIngredient = Ingredient.of(topInputItem);
		this.bottomInputIngredient = Ingredient.of(bottomInputItem);
		this.outputStack = outputStack;
		this.recipeId = recipeId;
	}

	ModGrindstoneCraftingRecipe(
		String topInputItemId,
		String bottomInputItemId,
		String outputItemId,
		String recipeId
	){
		this.topInputIngredient = Ingredient.of(ItemRegistry.getItem(topInputItemId));
		this.bottomInputIngredient = Ingredient.of(ItemRegistry.getItem(bottomInputItemId));
		this.outputStack = new ItemStack(ItemRegistry.getItem(outputItemId));
		this.recipeId = recipeId;
	}

	ModGrindstoneCraftingRecipe(
		String topInputItemNamespace, String topInputItemId,
		String bottomInputItemNamespace, String bottomInputItemId,
		String outputItemNamespace, String outputItemId
	){
		this.topInputIngredient = Ingredient.of(ItemRegistry.getItem(topInputItemNamespace, topInputItemId));
		this.bottomInputIngredient = Ingredient.of(ItemRegistry.getItem(bottomInputItemNamespace, bottomInputItemId));
		this.outputStack = new ItemStack(ItemRegistry.getItem(outputItemNamespace, outputItemId));
		this.recipeId = "/" + outputItemNamespace + "/grindstone_crafting/" + outputItemId;
	}

	public Ingredient getTopInputIngredient(){ return this.topInputIngredient; }

	public Ingredient getBottomInputIngredient(){ return this.bottomInputIngredient; }

	public ItemStack getOutputStack(){ return this.outputStack; }

	public String getRecipeId(){ return this.recipeId; }

	public boolean recipeChecker(ItemStack anvilCraftingInputTop, ItemStack anvilCraftingInputBottom){
		boolean checkTop = this.topInputIngredient.test(anvilCraftingInputTop);
		boolean checkBottom = this.bottomInputIngredient.test(anvilCraftingInputBottom);

		return checkTop && checkBottom;
	}

}
