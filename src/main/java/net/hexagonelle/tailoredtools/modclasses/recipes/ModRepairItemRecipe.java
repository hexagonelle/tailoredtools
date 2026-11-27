package net.hexagonelle.tailoredtools.modclasses.recipes;

import com.mojang.datafixers.util.Pair;
import net.hexagonelle.tailoredtools.modclasses.items.ModRepairMaterialsSingleton;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

import static net.minecraft.util.Mth.floor;

public class ModRepairItemRecipe extends CustomRecipe {
	public ModRepairItemRecipe(CraftingBookCategory category) {
		super(category);
	}

	private boolean validPair(ModRepairMaterialsSingleton pairs, ItemStack toolItem, ItemStack materialItem){
		boolean validKey = pairs.contains(toolItem.getItem());
		boolean validValue = pairs.get(toolItem.getItem())==materialItem.getItem();

		return validKey && validValue;
	}

	@Nullable
	private Pair<ItemStack, ItemStack> getItemsToRepair(CraftingInput input) {
		ItemStack toolItemStack = null;
		ItemStack repairMaterialItemStack = null;
		ModRepairMaterialsSingleton toolMaterialsPairs = ModRepairMaterialsSingleton.getInstance();

		if (input.size() == 2) {
			ItemStack itemStackInput0 = input.getItem(0);
			ItemStack itemStackInput1 = input.getItem(1);

			if (validPair(toolMaterialsPairs,itemStackInput0,itemStackInput1)){
				toolItemStack = itemStackInput0;
				repairMaterialItemStack = itemStackInput1;
			} else if (validPair(toolMaterialsPairs,itemStackInput1,itemStackInput0)){
				toolItemStack = itemStackInput1;
				repairMaterialItemStack = itemStackInput0;
			}

			boolean nonNullPair = toolItemStack!=null && repairMaterialItemStack!=null;
			return  nonNullPair ? Pair.of(toolItemStack, repairMaterialItemStack): null;

		} else {
			return null;
		}
	}

	public boolean matches(
		@NotNull CraftingInput input,
		@NotNull Level level
	){
		return this.getItemsToRepair(input) != null;
	}

	public @NotNull ItemStack assemble(
		@NotNull CraftingInput input,
		HolderLookup.@NotNull Provider registries
	){
		Pair<ItemStack, ItemStack> pair = this.getItemsToRepair(input);
		if (pair == null) {
			return ItemStack.EMPTY;
		} else {
			ItemStack toolItemStack = pair.getFirst();
			int maxDamage = toolItemStack.getMaxDamage();

			ItemStack repairedToolItemStack = new ItemStack(toolItemStack.getItem());
			repairedToolItemStack.set(DataComponents.MAX_DAMAGE, toolItemStack.getMaxDamage());
			repairedToolItemStack.setDamageValue(floor(0.05*maxDamage));
			ItemEnchantments itemenchantments = EnchantmentHelper.getEnchantmentsForCrafting(toolItemStack);
			EnchantmentHelper.setEnchantments(repairedToolItemStack,itemenchantments);
			return repairedToolItemStack;
		}
	}

	/**
	 * Used to determine if this recipe can fit in a grid of the given width/height
	 */

//	@Override
//	public @NotNull ItemStack getResultItem(HolderLookup.@NotNull Provider registries){
//		return assemble(input,registries);
//	}

	@Override
	public boolean canCraftInDimensions(int width, int height) {
		return width * height >= 2;
	}

	@Override
	public @NotNull RecipeSerializer<?> getSerializer() {
		return RecipeSerializer.REPAIR_ITEM;
	}
}
