package net.hexagonelle.tailoredtools.modclasses.items;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;

public class BackswordItem extends SwordItem {
	public BackswordItem(Tier tier, Properties properties) {
		super(tier, properties);
	}

	public boolean canPerformAction(ItemStack stack, ItemAbility itemAbility) {
		return itemAbility.equals(ItemAbilities.SWORD_DIG);
	}

}
