package net.hexagonelle.tailoredtools.modclasses.recipes;

import com.mojang.datafixers.util.Pair;
import net.hexagonelle.tailoredtools.modclasses.items.ModRepairMaterialsSingleton;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

import static net.hexagonelle.tailoredtools.content.registers.RecipeSerializerRegistry.*;
import static net.minecraft.util.Mth.floor;

public class ModRepairItemRecipe extends ShapelessRecipe {

	private final Ingredient inputTool;
	private final Ingredient repairMaterial;
	private final ItemStack result;
    private final NonNullList<Ingredient> ingredients;

    public ModRepairItemRecipe(
		NonNullList<Ingredient> ingredients
	){
        super("crafting_repair", CraftingBookCategory.MISC, ingredients.getFirst().getItems()[0], ingredients);
		ItemStack input0 = ingredients.getFirst().getItems()[0];
		ItemStack input1 = ingredients.get(1).getItems()[0];
        Pair<ItemStack, ItemStack> inputPairStack = Pair.of(input0,input1);
		this.inputTool = Ingredient.of(inputPairStack.getFirst());
		this.repairMaterial = Ingredient.of(inputPairStack.getSecond());

		this.result = constructResult(inputTool.getItems()[0]);
		NonNullList<Ingredient> list = NonNullList.create();
		list.add(this.inputTool);
		list.add(this.repairMaterial);
		this.ingredients = list;
	}

	private Pair<ItemStack,ItemStack> sortIngredients(ItemStack input0, ItemStack input1){
		ModRepairMaterialsSingleton toolMaterialsPairs = ModRepairMaterialsSingleton.getInstance();
		if (validPair(toolMaterialsPairs, input0, input1)) {
			return Pair.of(input0, input1);
		} else if (validPair(toolMaterialsPairs, input1, input0)){
			return Pair.of(input1, input0);
		}
		return null;
	}

	private ItemStack constructResult(
		ItemStack toolInput
	){
		int maxDamage = toolInput.getMaxDamage();
		int currentDamage = toolInput.getDamageValue();

		ItemStack repairedToolItemStack = new ItemStack(toolInput.getItem());
		repairedToolItemStack.set(DataComponents.MAX_DAMAGE, toolInput.getMaxDamage());
		repairedToolItemStack.setDamageValue(currentDamage + floor(0.05*maxDamage));
		ItemEnchantments itemenchantments = EnchantmentHelper.getEnchantmentsForCrafting(toolInput);
		EnchantmentHelper.setEnchantments(repairedToolItemStack,itemenchantments);

		return repairedToolItemStack;
	}

	@Override
	public @NotNull NonNullList<Ingredient> getIngredients(){
		return this.ingredients;
	}

	/**
	 * Used to determine if this recipe can fit in a grid of the given width/height
	 */

	@Override
	public boolean canCraftInDimensions(int width, int height) {
		return width * height >= 2;
	}

	@Override
	public boolean matches(
			@NotNull CraftingInput input,
			@NotNull Level level
	){
		Pair<ItemStack,ItemStack> inputPair = this.getItemsToRepair(input);
		boolean toolMatches;
		boolean repairMaterialMatches;

		if(inputPair != null){
			toolMatches = this.inputTool.test(inputPair.getFirst());
			repairMaterialMatches = this.repairMaterial.test(inputPair.getSecond());
			return toolMatches && repairMaterialMatches;
		}
		return false;
	}

	private static boolean validPair(ModRepairMaterialsSingleton pairs, ItemStack toolItem, ItemStack materialItem){
		boolean validKey = pairs.contains(toolItem.getItem());
		boolean validValue = pairs.get(toolItem.getItem())==materialItem.getItem();

		return validKey && validValue;
	}

	@Nullable
	private Pair<ItemStack, ItemStack> getItemsToRepair(CraftingInput input) {
		if (input.size() == 2) {
			return sortIngredients(input.getItem(0),input.getItem(1));
		}
		return null;
	}

	@Override
	public @NotNull ItemStack assemble(
            @NotNull CraftingInput input,
            HolderLookup.@NotNull Provider registries
    ){
		Pair<ItemStack, ItemStack> pair = this.getItemsToRepair(input);
		if (pair == null) {
			return ItemStack.EMPTY;
		} else {
			ItemStack toolItemStack = pair.getFirst();
			return constructResult(toolItemStack);
		}
	}

	public Ingredient getInputTool(){
		return this.inputTool;
	}

	public Ingredient getRepairMaterial(){
		return this.repairMaterial;
	}

	public ItemStack getCraftingResult(){
		return this.result.copy();
	}
//
//	@Override
//	public @NotNull RecipeSerializer<?> getSerializer(){
//		return RECIPE_SERIALIZER_MAP.get("crafting_repair").get();
//	}

	@Override
	public @NotNull RecipeType<?> getType(){
		return RecipeType.CRAFTING;
	}

	@Override
	public @NotNull CraftingBookCategory category() {
		return CraftingBookCategory.MISC;
	}
//
//	@Override
//	public @NotNull RecipeBookCategories recipeBookCategories()
}
