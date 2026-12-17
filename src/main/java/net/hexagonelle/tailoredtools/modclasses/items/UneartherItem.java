package net.hexagonelle.tailoredtools.modclasses.items;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.NotNull;

public class UneartherItem extends ShovelItem {

	protected final float speed;
	private static final TagKey<Block> mineableBlocks = BlockTags.MINEABLE_WITH_SHOVEL;

	public UneartherItem(Tier uneartherTier, Properties uneartherProperties) {
		super(uneartherTier, uneartherProperties);
		this.speed = uneartherTier.getSpeed()/8;
	}

	public boolean canPerformAction(ItemStack stack, @NotNull ItemAbility itemAbility) {
		boolean canDoShovelThings = ItemAbilities.DEFAULT_SHOVEL_ACTIONS.contains(itemAbility);

		if (stack.getDamageValue() == stack.getMaxDamage() - 1){
			return false;
		}
		return canDoShovelThings;
	}
}
