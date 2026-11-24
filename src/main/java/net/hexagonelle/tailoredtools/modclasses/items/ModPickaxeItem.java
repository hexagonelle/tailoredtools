package net.hexagonelle.tailoredtools.modclasses.items;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.NotNull;

public class ModPickaxeItem extends DiggerItem {

	protected final float speed;

	private static final TagKey<Block> mineableBlocks = BlockTags.MINEABLE_WITH_PICKAXE;

	public ModPickaxeItem(Tier tier, Properties properties) {
		super(tier, mineableBlocks, properties);
		this.speed = tier.getSpeed();
	}

	public boolean canPerformAction(
		ItemStack stack,
		@NotNull ItemAbility itemAbility
	){
		if (stack.getDamageValue() == stack.getMaxDamage() - 1){
			return false;
		} else {
			return ItemAbilities.DEFAULT_PICKAXE_ACTIONS.contains(itemAbility);
		}
	}

	@Override
	public boolean hurtEnemy(
		ItemStack pStack,
		@NotNull LivingEntity targetEntity,
		@NotNull LivingEntity attackerEntity
	){
		if (pStack.getDamageValue() == pStack.getMaxDamage() - 1){
			return false;
		} else if(pStack.getDamageValue() == pStack.getMaxDamage() - 2) {
			pStack.hurtAndBreak(1, attackerEntity, EquipmentSlot.MAINHAND);
			return true;
		}
		pStack.hurtAndBreak(2, attackerEntity, EquipmentSlot.MAINHAND);
		return true;
	}

	@Override
	public boolean mineBlock(
		ItemStack pStack,
		@NotNull Level level,
		@NotNull BlockState blockstate,
		@NotNull BlockPos blockPos,
		@NotNull LivingEntity livingEntity
	){
		if (pStack.getDamageValue() == pStack.getMaxDamage() - 1){
			return false;
		} else {
			if (!level.isClientSide && blockstate.getDestroySpeed(level, blockPos) != 0.0F) {
				pStack.hurtAndBreak(1, livingEntity, EquipmentSlot.MAINHAND);
			}
			return true;
		}
	}

	@Override
	public boolean isCorrectToolForDrops(
		@NotNull ItemStack itemStack,
		@NotNull BlockState blockstate
	){
		if (itemStack.getDamageValue() == itemStack.getMaxDamage() - 1){
			return false;
		}
		return blockstate.is(mineableBlocks);
	}

	@Override
	public float getDestroySpeed(
		@NotNull ItemStack itemStack,
		@NotNull BlockState blockstate
	){
		if (itemStack.getDamageValue() == itemStack.getMaxDamage() - 1){
			return 0.5F;
		}
		return blockstate.is(mineableBlocks) ? this.speed : 1.0F;
	}

}
