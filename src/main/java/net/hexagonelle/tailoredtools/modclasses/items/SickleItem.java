package net.hexagonelle.tailoredtools.modclasses.items;

import net.hexagonelle.tailoredtools.content.ModBlockTags;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Optional;

import static net.neoforged.neoforge.common.ItemAbilities.*;

public class SickleItem extends DiggerItem {

	protected final float speed;
	private static final TagKey<Block> mineableBlocks = ModBlockTags.MINEABLE_WITH_SICKLE;

	public SickleItem(Tier sickleTier, Properties sickleProperties) {
		super(sickleTier, mineableBlocks, sickleProperties);
		this.speed = sickleTier.getSpeed()/8;
	}

	@Override
	public boolean canPerformAction(@NotNull ItemStack stack, @NotNull ItemAbility itemAbility) {
			return ItemAbilities.DEFAULT_HOE_ACTIONS.contains(itemAbility);
	}

	private BlockState newBlockState(
		UseOnContext context,
		BlockState inputBlockstate,
		ItemAbility itemAbility
	){
		return inputBlockstate.getToolModifiedState(context,itemAbility,false);
	}

	private Optional<BlockState> possibleBlockstate(
		UseOnContext context,
		BlockState inputBlockstate,
		ItemAbility itemAbility
	){
		return Optional.ofNullable(
			newBlockState(context, inputBlockstate, itemAbility)
		);
	}

	private void playBlockSound(Level level, Player player, BlockPos pos, SoundEvent soundEvent){
		level.playSound(player, pos, soundEvent, SoundSource.BLOCKS);
	}

	private void incrementDurability(Player player, ItemStack toolItemStack, InteractionHand hand){
		if (player != null) {
			toolItemStack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
		}
	}

	private static void setNewBlock(Level level, Player player, BlockPos pos, BlockState blockState){
		level.setBlock(pos, blockState, 11);
		level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, blockState));
	}

	@Override
	public @NotNull InteractionResult useOn(UseOnContext context) {
		Level level = context.getLevel();
		BlockPos clickedBlockPos = context.getClickedPos();
		Player player = context.getPlayer();
		InteractionHand handWithTool = context.getHand();

		Optional<BlockState> optional = this.evaluateNewBlockState(
			level,
			clickedBlockPos,
			player,
			context
		);
		if (optional.isEmpty()) {
			return InteractionResult.PASS;
		} else {
			ItemStack toolItem = context.getItemInHand();
			if (player instanceof ServerPlayer) {
				CriteriaTriggers.ITEM_USED_ON_BLOCK.trigger((ServerPlayer)player, clickedBlockPos, toolItem);
			}
			setNewBlock(context.getLevel(),context.getPlayer(),context.getClickedPos(),optional.get());
			incrementDurability(player,toolItem,handWithTool);

			return InteractionResult.sidedSuccess(level.isClientSide);
		}
	}

	private Optional<BlockState> evaluateNewBlockState(
		Level level,
		BlockPos pos,
		@Nullable Player player,
		UseOnContext context
	){
		BlockState inputBlock = level.getBlockState(pos);
		Optional<BlockState> tilledState = possibleBlockstate(context,inputBlock,HOE_TILL);
		if (tilledState.isPresent()){
			playBlockSound(level, player,pos,SoundEvents.HOE_TILL);
			return tilledState;
		}
		return Optional.empty();
	}

}
