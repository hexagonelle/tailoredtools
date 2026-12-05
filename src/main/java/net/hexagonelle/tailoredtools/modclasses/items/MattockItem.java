package net.hexagonelle.tailoredtools.modclasses.items;

import net.hexagonelle.tailoredtools.content.ModBlockTags;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.neoforge.common.IShearable;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;
import java.util.Optional;

import static net.neoforged.neoforge.common.ItemAbilities.*;

public class MattockItem extends DiggerItem {

    public MattockItem(Tier tier, Properties properties) {
        super(tier,ModBlockTags.MINEABLE_WITH_MATTOCK,properties);
    }

    @Override
    public boolean canPerformAction(
        @NotNull ItemStack itemStack,
        @NotNull ItemAbility itemAbility
    ){
        boolean canPerformAxeActions = DEFAULT_AXE_ACTIONS.contains(itemAbility);
        boolean canPerformHoeActions = DEFAULT_HOE_ACTIONS.contains(itemAbility);
        boolean canPerformShearsActions = DEFAULT_SHEARS_ACTIONS.contains(itemAbility);

        return canPerformAxeActions
            || canPerformHoeActions
            || canPerformShearsActions;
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
    @ParametersAreNonnullByDefault
    public @NotNull InteractionResult interactLivingEntity(
      ItemStack shearingTool,
      Player player,
      LivingEntity entity,
      InteractionHand hand
    ){
        Level entityLevel = entity.level();
        if (entity instanceof IShearable target) {
            BlockPos pos = entity.blockPosition();
            boolean isClient = entityLevel.isClientSide();
            if (target.isShearable(player, shearingTool, entityLevel, pos)) {
                List<ItemStack> drops = target.onSheared(player, shearingTool, entityLevel, pos);
                if (!isClient) {
                    for(ItemStack drop : drops) {
                        target.spawnShearedDrop(entityLevel, pos, drop);
                    }
                }
                entity.gameEvent(GameEvent.SHEAR, player);
                if (!isClient) {
                    incrementDurability(player,shearingTool,hand);
                }
                return InteractionResult.sidedSuccess(isClient);
            }
        }
        return InteractionResult.PASS;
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

        Optional<BlockState> shearedState = possibleBlockstate(context,inputBlock,SHEARS_TRIM);
        if (shearedState.isPresent()){
//            playBlockSound(level, player,pos,SoundEvents.HOE_TILL);
            return shearedState;
        }
        Optional<BlockState> tilledState = possibleBlockstate(context,inputBlock,HOE_TILL);
        if (tilledState.isPresent()){
            playBlockSound(level, player,pos,SoundEvents.HOE_TILL);
            return tilledState;
        }
        Optional<BlockState> strippedState = possibleBlockstate(context,inputBlock,AXE_STRIP);
        if (strippedState.isPresent()) {
            playBlockSound(level, player, pos, SoundEvents.AXE_STRIP);
            return strippedState;
        }
        Optional<BlockState> scrapedState = possibleBlockstate(context,inputBlock,AXE_SCRAPE);
        if (scrapedState.isPresent()) {
            playBlockSound(level, player, pos, SoundEvents.AXE_SCRAPE);
            level.levelEvent(player, 3005, pos, 0);
            return scrapedState;
        }
        Optional<BlockState> waxedState = possibleBlockstate(context,inputBlock,AXE_WAX_OFF);
        if (waxedState.isPresent()) {
            playBlockSound(level, player, pos, SoundEvents.AXE_WAX_OFF);
            level.levelEvent(player, 3004, pos, 0);
            return waxedState;
        }
        return Optional.empty();
    }
}

