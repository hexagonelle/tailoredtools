package net.hexagonelle.tailoredtools.modclasses.events.aoeMining;

import net.hexagonelle.tailoredtools.modclasses.ModUnbreakableToolsSingleton;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.ArrayList;
import java.util.Set;

public class AOEBlockBreakHandler {

	public static Iterable<BlockPos> getAOEMiningBlocks(int range, BlockPos initalBlockPos, ServerPlayer player){
		Iterable<BlockPos> positions = new ArrayList<>();

		BlockHitResult playerTraceResult = AOEBlockFacePicker.traceResult(player);
		if(playerTraceResult.getType() == HitResult.Type.MISS) { return positions; }

		if (playerTraceResult.getDirection() == Direction.DOWN || playerTraceResult.getDirection() == Direction.UP){
			return BlockPos.betweenClosed(
				initalBlockPos.offset(-range, 0, -range),
				initalBlockPos.offset(range, 0, range)
			);
		}

		if(playerTraceResult.getDirection() == Direction.NORTH || playerTraceResult.getDirection() == Direction.SOUTH){
			return BlockPos.betweenClosed(
				initalBlockPos.offset(-range, -range, 0),
				initalBlockPos.offset(range, range, 0)
			);
		}

		if(playerTraceResult.getDirection() == Direction.EAST || playerTraceResult.getDirection() == Direction.WEST) {
			return BlockPos.betweenClosed(
				initalBlockPos.offset( 0, -range, -range),
				initalBlockPos.offset(0, range, range)
			);
		}

		return positions;
	}

	public static void onMining(
		ServerPlayer serverPlayer,
		BlockPos initialBlockPos,
		ItemStack mainHandItem,
		DiggerItem diggingTool,
		Set<BlockPos> harvestedBlocks
	){

		ModUnbreakableToolsSingleton unbreakablesList = ModUnbreakableToolsSingleton.getInstance();
		Level level = serverPlayer.level();

		if(harvestedBlocks.contains(initialBlockPos) || serverPlayer.isShiftKeyDown()) { return; }

		for(BlockPos pos : getAOEMiningBlocks(1, initialBlockPos, serverPlayer)) {
			int toolDamage = mainHandItem.getDamageValue();
			int maxDamage = mainHandItem.getMaxDamage();
			boolean isInitialPosition = pos.equals(initialBlockPos);
			boolean cannotMineBlocks = !diggingTool.isCorrectToolForDrops(mainHandItem, level.getBlockState(pos));
			boolean toolUnusable = (unbreakablesList.contains(diggingTool) && toolDamage + 2 >= maxDamage);

			boolean shouldSkipBlock = isInitialPosition || cannotMineBlocks || toolUnusable;

			if(!shouldSkipBlock) {
				harvestedBlocks.add(pos);
				serverPlayer.gameMode.destroyBlock(pos);
				harvestedBlocks.remove(pos);
			}
		}
	}

	public static void onMiningPlanar(
		ServerPlayer serverPlayer,
		BlockPos initialBlockPos,
		ItemStack mainHandItem,
		DiggerItem diggingTool,
		Set<BlockPos> harvestedBlocks
	){

		ModUnbreakableToolsSingleton unbreakablesList = ModUnbreakableToolsSingleton.getInstance();
		Level level = serverPlayer.level();

		if(harvestedBlocks.contains(initialBlockPos) || serverPlayer.isShiftKeyDown()) { return; }

		for(BlockPos pos : AOEBlockModifyHandler.getAOEHoeingPathingBlocks(1, initialBlockPos, serverPlayer)) {
			int toolDamage = mainHandItem.getDamageValue();
			int maxDamage = mainHandItem.getMaxDamage();
			boolean isInitialPosition = pos.equals(initialBlockPos);
			boolean cannotMineBlocks = !diggingTool.isCorrectToolForDrops(mainHandItem, level.getBlockState(pos));
			boolean toolUnusable = (unbreakablesList.contains(diggingTool) && toolDamage + 1 >= maxDamage);

			boolean shouldSkipBlock = isInitialPosition || cannotMineBlocks || toolUnusable;

			if(!shouldSkipBlock) {
				float destroySpeedAtPos = level.getBlockState(pos).getDestroySpeed(level,pos);
				harvestedBlocks.add(pos);
				serverPlayer.gameMode.destroyBlock(pos);
				if (destroySpeedAtPos==0.0F) {
					mainHandItem.hurtAndBreak(1, serverPlayer, LivingEntity.getSlotForHand(InteractionHand.MAIN_HAND));
				}
				harvestedBlocks.remove(pos);
			}
		}
	}

}
