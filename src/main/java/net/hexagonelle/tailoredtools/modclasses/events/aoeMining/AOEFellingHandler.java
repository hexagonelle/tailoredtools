package net.hexagonelle.tailoredtools.modclasses.events.aoeMining;

import net.hexagonelle.tailoredtools.Config;
import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.ModUnbreakableToolsSingleton;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

public class AOEFellingHandler {
	private static final int MAX_TREE_LOGS = 2048;

	public static Iterable<BlockPos> getTreeFellingBlocks(BlockPos pos){
		return BlockPos.betweenClosed(pos.offset(-1, -1, -1), pos.offset(1, 1, 1));
	}

	private static boolean isWithinTreeRange(BlockPos start, BlockPos pos) {
		int xDist = pos.getX() - start.getX();
		int yDist = pos.getY() - start.getY();
		int zDist = pos.getZ() - start.getZ();
		return 9 * xDist * xDist + yDist * yDist + 9 * zDist * zDist < 1000;
	}

	/**
	 * Checks whether the log is part of a tree, rather than something built by a player. Follows the logs connected to
	 * the starting log (including diagonally, for trees like acacia and cherry) and looks for natural leaves touching
	 * them.
	 */
	public static boolean detectTree(BlockGetter world, BlockPos start, Block wood) {
		Set<BlockPos> visited = new HashSet<>();
		Deque<BlockPos> queue = new ArrayDeque<>();
		visited.add(start.immutable());
		queue.add(start.immutable());
		Set<BlockPos> foliage = new HashSet<>();

		while (!queue.isEmpty() && visited.size() < MAX_TREE_LOGS) {
			BlockPos pos = queue.poll();
			for (BlockPos neighbor : AOEFellingHandler.getTreeFellingBlocks(pos)) {
				if (!isWithinTreeRange(start, neighbor)) {
					continue;
				}
				BlockState neighborState = world.getBlockState(neighbor);
				if (neighborState.getBlock() == wood) {
					BlockPos immutable = neighbor.immutable();
					if (visited.add(immutable)) {
						queue.add(immutable);
					}
				} else if (
					(isFoliage(neighborState) || isShroomLight(neighborState) || isWartFoliage(neighborState))
						&& foliage.add(neighbor.immutable()) && foliage.size() > 3
				){
					return true;
				}
			}
		}
		return false;
	}

	public static void fellTree(
		BlockState state,
		ServerPlayer serverPlayer,
		BlockPos initialBlockPos,
		ItemStack toolStack,
		Level level
	){
		if (isLog(state)) {
			// Don't allow in creative mode.
			if (serverPlayer.getAbilities().instabuild || serverPlayer.isShiftKeyDown()) {
				return;
			}
			TreeBreakResult result = new TreeBreakResult(toolStack, serverPlayer);
			breakTree(result, level, initialBlockPos, toolStack.getItem());
			TailoredTools.LOGGER.debug("{} chopped down a tree with {} blocks using {}. Max distance: {}",
				serverPlayer.getScoreboardName(),
				result.blocksBroken,
				toolStack.getHoverName().getString(),
				result.maxDepth
			);
		}
	}

	private static boolean isLog(BlockState state) {
		return isLog(state, null);
	}

	private static boolean isLog(BlockState state, @Nullable TreeBreakResult result) {
		if (result != null && result.firstLog != null) {
			return state.getBlock() == result.firstLog;
		}
		return state.is(BlockTags.LOGS) || state.is(Blocks.MUSHROOM_STEM);
	}

	private static boolean isShroomLight(BlockState state) {
		return state.getBlock() == Blocks.SHROOMLIGHT;
	}

	private static boolean isFoliage(BlockState state) {
		return isFoliage(state, null);
	}

	private static boolean isFoliage(BlockState state, @Nullable TreeBreakResult result) {
		if (state.hasProperty(LeavesBlock.PERSISTENT) && state.getValue(LeavesBlock.PERSISTENT)) {
			return false;
		}

		if (result != null && result.firstFoliage != null) {
			return state.getBlock() == result.firstFoliage;
		}
		return state.is(BlockTags.LEAVES)
			|| state.is(Blocks.RED_MUSHROOM_BLOCK) || state.is(Blocks.BROWN_MUSHROOM_BLOCK);
	}

	private static boolean isWartFoliage(BlockState state) {
		return isWartFoliage(state, null);
	}

	private static boolean isWartFoliage(BlockState state, @Nullable TreeBreakResult result) {

		if (result != null && result.firstFoliage != null) {
			return state.getBlock() == result.firstFoliage;
		}
		return state.is(BlockTags.WART_BLOCKS);
	}

	private static final class TreeBreakResult {
		final ItemStack tool;
		final Player player;

		int blocksBroken;
		int maxDepth;
		@Nullable Block firstLog;
		@Nullable Block firstFoliage;

		private TreeBreakResult(ItemStack tool, Player player) {
			this.tool = tool;
			this.player = player;
		}
	}



	/**
	 * Breaks the logs and foliage connected to the starting block. Works through the tree one layer at a time instead
	 * of recursively, so large trees can't overflow the stack.
	 */
	private static void breakTree(
		TreeBreakResult result,
		Level world,
		BlockPos startPos,
		Item fellingAxe
	){
		int maxDepth = 100;
		Set<BlockPos> visited = new HashSet<>();
		Deque<BlockPos> current = new ArrayDeque<>();
		visited.add(startPos.immutable());
		current.add(startPos.immutable());
		ModUnbreakableToolsSingleton unbreakablesList = ModUnbreakableToolsSingleton.getInstance();

		boolean finished = false;
		for (int depth = 0; depth <= maxDepth && !current.isEmpty(); ++depth) {
			result.maxDepth = depth;
			Deque<BlockPos> next = new ArrayDeque<>();

			for (BlockPos pos : current) {
				for (BlockPos neighbor : BlockPos.betweenClosed(pos.offset(-1, -1, -1), pos.offset(1, 1, 1))) {
					if (visited.contains(neighbor) && !neighbor.equals(startPos)) { continue; }

					BlockPos localPos = neighbor.immutable();
					BlockState localState = world.getBlockState(localPos);
					Block localBlock = localState.getBlock();

					boolean isLog = isLog(localState, result);
					boolean isFoliage = Config.FELLING_AXES_CHOP_LEAVES.get()
							&& isFoliage(localState, result);
					boolean isWartFoliage = Config.FELLING_AXES_CHOP_WART.get()
						&& isWartFoliage(localState,result);
					boolean isShroomLight = isShroomLight(localState);
					boolean blockShouldNotRemove = !(isLog || isFoliage || isWartFoliage || isShroomLight);

					if (blockShouldNotRemove){ continue; }

					// Remember what logs/leaves this tree has, so we don't chop down multiple trees
					if (isLog && result.firstLog == null) {
						result.firstLog = localBlock;
					}
					if (isFoliage && result.firstFoliage == null) {
						result.firstFoliage = localBlock;
					}

					float localHardness = localState.getDestroySpeed(world, localPos);
					int toolDamage = result.tool.getDamageValue();
					int maxDamage = result.tool.getMaxDamage();

					boolean toolHasDurability = toolDamage + 2 < maxDamage;
					boolean toolCanMine = !unbreakablesList.contains(result.tool.getItem()) || toolHasDurability;

					if(!toolCanMine){
						finished = true;
						break;
					}
					boolean isCorrectTool = result.firstLog != null && fellingAxe.isCorrectToolForDrops(result.tool, result.firstLog.defaultBlockState());
					if (!isCorrectTool || localHardness < 0 || !isWithinTreeRange(startPos, localPos)) {
						continue;
					}

					visited.add(localPos);
					if (!result.player.getAbilities().instabuild) {
						if (world instanceof ServerLevel serverLevel && result.player instanceof ServerPlayer serverPlayer) {
							localBlock.playerDestroy(serverLevel, serverPlayer, localPos, localState, world.getBlockEntity(localPos), result.tool);
						}
						fellingAxe.mineBlock(result.tool, world, localState, localPos, result.player);
						++result.blocksBroken;
					}

					world.removeBlock(localPos, false);
					next.add(localPos);
				}
				if(finished){ break; }
			}
			if(finished){ break; }

			current = next;
		}
	}

}
