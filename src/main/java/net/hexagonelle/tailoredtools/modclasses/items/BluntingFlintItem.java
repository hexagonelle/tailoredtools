package net.hexagonelle.tailoredtools.modclasses.items;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class BluntingFlintItem extends Item {
	public BluntingFlintItem(Properties properties) {
		super(properties);
	}

	@Override
	public boolean canGrindstoneRepair(@NotNull ItemStack stack) {
		return true;
	}

}
