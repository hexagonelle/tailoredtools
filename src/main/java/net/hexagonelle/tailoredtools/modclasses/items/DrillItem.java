package net.hexagonelle.tailoredtools.modclasses.items;

import net.hexagonelle.tailoredtools.content.ModBlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.NotNull;

public class DrillItem extends DiggerItem {

	protected final float speed;
	private static final TagKey<Block> mineableBlocks = ModBlockTags.MINEABLE_WITH_DRILL;

	public DrillItem(
		Tier tier,
		Properties properties
	){
		super(tier, mineableBlocks, properties);
		this.speed = tier.getSpeed()/8;
	}

	public boolean canPerformAction(@NotNull ItemStack stack, @NotNull ItemAbility itemAbility) {
		Boolean canDoPickaxeThings = ItemAbilities.DEFAULT_PICKAXE_ACTIONS.contains(itemAbility);
		Boolean canDoShovelThings = ItemAbilities.DEFAULT_SHOVEL_ACTIONS.contains(itemAbility);

		return (canDoPickaxeThings || canDoShovelThings);
	}

}
