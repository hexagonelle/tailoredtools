package net.hexagonelle.tailoredtools.modclasses.items;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class BackswordItem extends SwordItem {
	public BackswordItem(Tier tier, Properties properties) {
		super(tier, properties);
	}

	public boolean canPerformAction(ItemStack stack, ItemAbility itemAbility) {
		return itemAbility.equals(ItemAbilities.SWORD_DIG);
	}

	@Override
	public boolean supportsEnchantment(ItemStack stack, @NotNull Holder<Enchantment> enchantment) {
		return enchantment.is(
			Enchantments.KNOCKBACK) || enchantment.is(Enchantments.LOOTING);
	}

//	@Override
//	public boolean isPrimaryItemFor(ItemStack stack, @NotNull Holder<Enchantment> enchantment) {
//		Optional<HolderSet<Item>> primaryItems = enchantment.value().definition().primaryItems();
//		return this.supportsEnchantment(stack, enchantment) && (primaryItems.isEmpty() || stack.is(primaryItems.get()));
//	}

}
