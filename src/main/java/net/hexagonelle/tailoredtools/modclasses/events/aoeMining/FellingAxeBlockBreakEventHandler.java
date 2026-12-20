package net.hexagonelle.tailoredtools.modclasses.events.aoeMining;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.AOEBlockBreakHandler;
import net.hexagonelle.tailoredtools.modclasses.AOEBlockModifyHandler;
import net.hexagonelle.tailoredtools.modclasses.AOEFellingHandler;
import net.hexagonelle.tailoredtools.modclasses.items.FellingAxeItem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.HashSet;
import java.util.Set;


@EventBusSubscriber(modid = TailoredTools.MODID)
public class FellingAxeBlockBreakEventHandler {

	private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();

//	@SubscribeEvent
//	public static void onFellingAxeUsage(BlockEvent.BreakEvent event) {
//		Player player = event.getPlayer();
//		Level level = player.level();
//		ItemStack mainHandItem = player.getMainHandItem();
//		BlockPos initialBlockPos = event.getPos();
//
//		if(mainHandItem.getItem() instanceof FellingAxeItem fellingAxe && player instanceof ServerPlayer serverPlayer) {
//			BlockState state = level.getBlockState(initialBlockPos);
//
//			if(AOEFellingHandler.detectTree(level, initialBlockPos, state.getBlock())) {
//				AOEFellingHandler.fellTree(state,serverPlayer,initialBlockPos,mainHandItem,level);
//			}
//
//			if(!AOEFellingHandler.detectTree(level, initialBlockPos,state.getBlock())){
//				AOEBlockBreakHandler.onMining(serverPlayer,initialBlockPos,mainHandItem,fellingAxe,HARVESTED_BLOCKS);
//			}
//		}
//	}

	@SubscribeEvent
	public static void onFellingAxeStripping(BlockEvent.BlockToolModificationEvent event){
		Player player = event.getPlayer();
		UseOnContext context = event.getContext();
		ItemStack activeItemStack = context.getItemInHand();
		BlockPos initialBlockPos = event.getPos();

		if(activeItemStack.getItem() instanceof FellingAxeItem && player instanceof ServerPlayer serverPlayer) {
			AOEBlockModifyHandler.onStripping(serverPlayer,initialBlockPos,activeItemStack,HARVESTED_BLOCKS);
		}

	}

}
