package net.hexagonelle.tailoredtools.modclasses.events.aoeMining;

import net.hexagonelle.tailoredtools.content.ModBlockTags;
import net.hexagonelle.tailoredtools.modclasses.ModUnbreakableToolsSingleton;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.ArrayList;
import java.util.Optional;
import java.util.Set;

public class AOEBlockModifyHandler {

	public static Iterable<BlockPos> getAOEHoeingPathingBlocks(int range, BlockPos initalBlockPos, ServerPlayer player) {
		Iterable<BlockPos> positions = new ArrayList<>();

		BlockHitResult traceResult = AOEBlockFacePicker.traceResult(player);
		if(traceResult.getType() == HitResult.Type.MISS) { return positions; }

		Iterable<BlockPos> positionList = BlockPos.betweenClosed(
			initalBlockPos.offset(-range, 0, -range),
			initalBlockPos.offset(range, 0, range)
		);

		return positionList;
	}

	public static void onPathing(
		ServerPlayer serverPlayer,
		BlockPos initialBlockPos,
		ItemStack toolStackUsed,
		Set<BlockPos> harvestedBlocks
	){
		ModUnbreakableToolsSingleton unbreakablesList = ModUnbreakableToolsSingleton.getInstance();
		Level level = serverPlayer.level();
		ShovelItem toolItem = (ShovelItem) toolStackUsed.getItem();
		int toolDamage = toolStackUsed.getDamageValue();
		int maxDamage = toolStackUsed.getMaxDamage();

		if(harvestedBlocks.contains(initialBlockPos) || serverPlayer.isShiftKeyDown()) { return; }

		Iterable<BlockPos> blocksInRange = getAOEHoeingPathingBlocks(1, initialBlockPos, serverPlayer);

		for(BlockPos pos : blocksInRange) {

			BlockState currentBlockState = level.getBlockState(pos);
			Optional<BlockState> possibleEndState =
				Optional.ofNullable(ShovelItem.getShovelPathingState(currentBlockState));

			boolean isInitialPosition = pos == initialBlockPos;
			boolean cannotMineBlocks = !toolItem.isCorrectToolForDrops(toolStackUsed, level.getBlockState(pos));
			boolean toolUnusable = (unbreakablesList.contains(toolItem) && toolDamage + 1 >= maxDamage);
			boolean notFlattenable = possibleEndState.isEmpty();

			boolean shouldSkipBlock = isInitialPosition || cannotMineBlocks || toolUnusable || notFlattenable;

			if(shouldSkipBlock) { continue; }

			harvestedBlocks.add(pos);
			level.setBlock(pos,possibleEndState.get(),11);
			harvestedBlocks.remove(pos);

		}
	}

	public static void onHoeing(
		ServerPlayer serverPlayer,
		BlockPos initialBlockPos,
		Direction clickedFace,
		ItemStack toolStackUsed,
		Set<BlockPos> harvestedBlocks
	){
		ModUnbreakableToolsSingleton unbreakablesList = ModUnbreakableToolsSingleton.getInstance();
		Level level = serverPlayer.level();
		DiggerItem toolItem = (DiggerItem) toolStackUsed.getItem();
		int toolDamage = toolStackUsed.getDamageValue();
		int maxDamage = toolStackUsed.getMaxDamage();

		if(harvestedBlocks.contains(initialBlockPos) || serverPlayer.isShiftKeyDown()) { return; }

		Iterable<BlockPos> blocksInRange = getAOEHoeingPathingBlocks(1, initialBlockPos, serverPlayer);

		for(BlockPos pos : blocksInRange) {

			BlockState currentBlockState = level.getBlockState(pos);
			Optional<BlockState> possibleEndState;
			if (currentBlockState.is(Blocks.ROOTED_DIRT)) {
				Block.popResourceFromFace(level, initialBlockPos, clickedFace, new ItemStack(Items.HANGING_ROOTS));
				possibleEndState = Optional.of(Blocks.DIRT.defaultBlockState());

			} else if (currentBlockState.is(ModBlockTags.TILLABLES)) {
				possibleEndState = Optional.of(Blocks.FARMLAND.defaultBlockState());
			} else if (currentBlockState.is(Blocks.COARSE_DIRT)){
				possibleEndState = Optional.of(Blocks.FARMLAND.defaultBlockState());
			}
			else {
				possibleEndState = Optional.empty();
			}

			boolean isInitialPosition = pos == initialBlockPos;
			boolean toolUnusable = (unbreakablesList.contains(toolItem) && toolDamage + 1 >= maxDamage);
			boolean notHoeable = possibleEndState.isEmpty();

			boolean shouldSkipBlock = isInitialPosition || toolUnusable || notHoeable;

			if(shouldSkipBlock) { continue; }

			harvestedBlocks.add(pos);
			level.setBlock(pos,possibleEndState.get(),11);
			harvestedBlocks.remove(pos);

		}
	}

	public static void onStripping(
		ServerPlayer serverPlayer,
		BlockPos initialBlockPos,
		ItemStack toolStackUsed,
		Set<BlockPos> harvestedBlocks
	){
		ModUnbreakableToolsSingleton unbreakablesList = ModUnbreakableToolsSingleton.getInstance();
		Level level = serverPlayer.level();
		AxeItem toolItem = (AxeItem) toolStackUsed.getItem();
		int toolDamage = toolStackUsed.getDamageValue();
		int maxDamage = toolStackUsed.getMaxDamage();

		if(harvestedBlocks.contains(initialBlockPos) || serverPlayer.isShiftKeyDown()) { return; }

		Iterable<BlockPos> blocksInRange = AOEBlockBreakHandler.getAOEMiningBlocks(1, initialBlockPos, serverPlayer);

		for(BlockPos pos : blocksInRange) {

			BlockState currentBlockState = level.getBlockState(pos);
			Optional<BlockState> possibleEndState =
				Optional.ofNullable(AxeItem.getAxeStrippingState(currentBlockState));

			boolean isInitialPosition = pos == initialBlockPos;
			boolean toolUnusable = (unbreakablesList.contains(toolItem) && toolDamage + 1 >= maxDamage);
			boolean notStrippable = possibleEndState.isEmpty();

			boolean shouldSkipBlock = isInitialPosition || toolUnusable || notStrippable;

			if(shouldSkipBlock) { continue; }

			harvestedBlocks.add(pos);
			level.setBlock(pos,possibleEndState.get(),11);
			harvestedBlocks.remove(pos);

		}
	}

}
