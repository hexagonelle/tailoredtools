package net.hexagonelle.tailoredtools.modclasses.items;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.ModUnbreakableToolsSingleton;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class FellingAxeItem extends AxeItem{
    private static final int MAX_TREE_LOGS = 2048;
    private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();


    public FellingAxeItem(Tier tier, Item.Properties properties) {
        super(tier, properties);
    }

    public void onBlockBreakEvent(ItemStack stack, Player player, Level level, BlockPos initialBlockPos, BlockState state) {
        if (!level.isClientSide()) {
            if(detectTree(level, initialBlockPos,state.getBlock())) {
                if (isLog(state)) {
                    // Don't allow in creative mode.
                    if (player.getAbilities().instabuild || player.isShiftKeyDown()) {
                        return;
                    }
                    TreeBreakResult result = new TreeBreakResult(stack, player);
                    breakTree(result, level, initialBlockPos);
                    TailoredTools.LOGGER.debug("{} chopped down a tree with {} blocks using {}. Max distance: {}",
                        player.getScoreboardName(),
                        result.blocksBroken,
                        stack.getHoverName().getString(),
                        result.maxDepth
                    );
                }
            }
        }

        if(!detectTree(level, initialBlockPos,state.getBlock())){
            ItemStack mainHandItem = player.getMainHandItem();
            ModUnbreakableToolsSingleton unbreakablesList = ModUnbreakableToolsSingleton.getInstance();
            if(mainHandItem.getItem() instanceof FellingAxeItem fellingAxe && player instanceof ServerPlayer serverPlayer) {
                int toolDamage = mainHandItem.getDamageValue();
                int maxDamage = mainHandItem.getMaxDamage();
                if(HARVESTED_BLOCKS.contains(initialBlockPos) || player.isShiftKeyDown()) {
                    return;
                }

                for(BlockPos currentPos : FellingAxeItem.getBlocksToBeDestroyed(1, initialBlockPos, serverPlayer)) {
                    if(
                        currentPos == initialBlockPos ||
                            !fellingAxe.isCorrectToolForDrops(mainHandItem, level.getBlockState(currentPos)) ||
                            (unbreakablesList.contains(fellingAxe) && toolDamage + 1 >= maxDamage)
                    ){
                        continue;
                    }

                    HARVESTED_BLOCKS.add(currentPos);
                    serverPlayer.gameMode.destroyBlock(currentPos);
                    HARVESTED_BLOCKS.remove(currentPos);
                }
            }
        }
    }

    /**
     * Checks whether the log is part of a tree, rather than something built by a player. Follows the logs connected to
     * the starting log (including diagonally, for trees like acacia and cherry) and looks for natural leaves touching
     * them.
     */
    private static boolean detectTree(BlockGetter world, BlockPos start, Block wood) {
        Set<BlockPos> visited = new HashSet<>();
        Deque<BlockPos> queue = new ArrayDeque<>();
        visited.add(start.immutable());
        queue.add(start.immutable());
        Set<BlockPos> foliage = new HashSet<>();

        while (!queue.isEmpty() && visited.size() < MAX_TREE_LOGS) {
            BlockPos pos = queue.poll();
            for (BlockPos neighbor : BlockPos.betweenClosed(pos.offset(-1, -1, -1), pos.offset(1, 1, 1))) {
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
                    (isFoliage(neighborState) || isShroomLight(neighborState))
                    && foliage.add(neighbor.immutable()) && foliage.size() > 3
                ){
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean isWithinTreeRange(BlockPos start, BlockPos pos) {
        int xDist = pos.getX() - start.getX();
        int yDist = pos.getY() - start.getY();
        int zDist = pos.getZ() - start.getZ();
        return 9 * xDist * xDist + yDist * yDist + 9 * zDist * zDist < 1000;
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
        return isShroomLight(state, null);
    }

    private static boolean isShroomLight(BlockState state, @Nullable TreeBreakResult result) {
        if (result != null && result.firstShroomLight != null) {
            return state.getBlock() == result.firstShroomLight;
        }
        return state.getBlock() == Blocks.SHROOMLIGHT;
    }

    private static boolean isFoliage(BlockState state) {
        return isFoliage(state, null);
    }

    private static boolean isFoliage(BlockState state, @Nullable TreeBreakResult result) {
//			// TODO: Add a tag to allow more things to be recognized as foliage?
//			if(state.is(BlockTags.WART_BLOCKS)){
//				return true;
//			}
//
//			// Ignore player-placed leaves
        if (state.hasProperty(LeavesBlock.PERSISTENT) && state.getValue(LeavesBlock.PERSISTENT)) {
            return false;
        }

        if (result != null && result.firstFoliage != null) {
            return state.getBlock() == result.firstFoliage;
        }
        return state.is(BlockTags.LEAVES) || state.is(BlockTags.WART_BLOCKS)
            || state.is(Blocks.RED_MUSHROOM_BLOCK) || state.is(Blocks.BROWN_MUSHROOM_BLOCK);
    }

    /**
     * Breaks the logs and foliage connected to the starting block. Works through the tree one layer at a time instead
     * of recursively, so large trees can't overflow the stack.
     */
    private void breakTree(TreeBreakResult result, Level world, BlockPos startPos) {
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
                    boolean isFoliage = !isLog && isFoliage(localState, result);
                    boolean isShroomLight = isShroomLight(localState, result);
                    boolean test = !(isLog || isFoliage || isShroomLight);

                    if (test){ continue; }

                    // Remember what logs/leaves this tree has, so we don't chop down multiple trees
                    if (isLog && result.firstLog == null) {
                        result.firstLog = localBlock;
                    }
                    if (isFoliage && result.firstFoliage == null) {
                        result.firstFoliage = localBlock;
                    }
                    if (isShroomLight && result.firstShroomLight == null) {
                        result.firstShroomLight = localBlock;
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
                    boolean isCorrectTool = result.firstLog != null && isCorrectToolForDrops(result.tool, result.firstLog.defaultBlockState());
                    if (!isCorrectTool || localHardness < 0 || !isWithinTreeRange(startPos, localPos)) {
                        continue;
                    }

                    visited.add(localPos);
                    if (!result.player.getAbilities().instabuild) {
                        if (world instanceof ServerLevel serverLevel && result.player instanceof ServerPlayer serverPlayer) {
                            localBlock.playerDestroy(serverLevel, serverPlayer, localPos, localState, world.getBlockEntity(localPos), result.tool);
                        }
                        mineBlock(result.tool, world, localState, localPos, result.player);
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

    private static final class TreeBreakResult {
        final ItemStack tool;
        final Player player;

        int blocksBroken;
        int maxDepth;
        @Nullable Block firstLog;
        @Nullable Block firstFoliage;
        @Nullable Block firstShroomLight;

        private TreeBreakResult(ItemStack tool, Player player) {
            this.tool = tool;
            this.player = player;
        }
    }

    public static List<BlockPos> getBlocksToBeDestroyed(int range, BlockPos initalBlockPos, ServerPlayer player) {
        List<BlockPos> positions = new ArrayList<>();

        BlockHitResult traceResult = player.level().clip(new ClipContext(player.getEyePosition(1f),
            (player.getEyePosition(1f).add(player.getViewVector(1f).scale(6f))),
            ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
        if(traceResult.getType() == HitResult.Type.MISS) {
            return positions;
        }

        if (traceResult.getDirection() == Direction.DOWN || traceResult.getDirection() == Direction.UP) {
            for (int x = -range; x <= range; x++) {
                for (int y = -range; y <= range; y++) {
                    positions.add(new BlockPos(initalBlockPos.getX() + x, initalBlockPos.getY(), initalBlockPos.getZ() + y));
                }
            }
        }

        if(traceResult.getDirection() == Direction.NORTH || traceResult.getDirection() == Direction.SOUTH) {
            for(int x = -range; x <= range; x++) {
                for(int y = -range; y <= range; y++) {
                    positions.add(new BlockPos(initalBlockPos.getX() + x, initalBlockPos.getY() + y, initalBlockPos.getZ()));
                }
            }
        }

        if(traceResult.getDirection() == Direction.EAST || traceResult.getDirection() == Direction.WEST) {
            for(int x = -range; x <= range; x++) {
                for(int y = -range; y <= range; y++) {
                    positions.add(new BlockPos(initalBlockPos.getX(), initalBlockPos.getY() + y, initalBlockPos.getZ() + x));
                }
            }
        }

        return positions;
    }

}

