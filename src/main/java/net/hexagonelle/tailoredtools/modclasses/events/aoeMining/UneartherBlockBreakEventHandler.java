package net.hexagonelle.tailoredtools.modclasses.events.aoeMining;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.AOEBlockBreakHandler;
import net.hexagonelle.tailoredtools.modclasses.AOEBlockModifyHandler;
import net.hexagonelle.tailoredtools.modclasses.items.UneartherItem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.HashSet;
import java.util.Set;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class UneartherBlockBreakEventHandler {

	private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();

	// Done with the help of https://github.com/CoFH/CoFHCore/blob/1.19.x/src/main/java/cofh/core/event/AreaEffectEvents.java
	// Don't be a jerk License
//	@SubscribeEvent
//	public static void onUneartherMining(BlockEvent.BreakEvent event) {
//		Player player = event.getPlayer();
//		ItemStack activeItemStack = player.getMainHandItem();
//		BlockPos initialBlockPos = event.getPos();
//
//		if(activeItemStack.getItem() instanceof UneartherItem unearther && player instanceof ServerPlayer serverPlayer) {
//			AOEBlockBreakHandler.onMining(serverPlayer,initialBlockPos,activeItemStack,unearther,HARVESTED_BLOCKS);
//		}
//	}

	@SubscribeEvent
	public static void onUneartherPathing(BlockEvent.BlockToolModificationEvent event){
		Player player = event.getPlayer();
		UseOnContext context = event.getContext();
		ItemStack activeItemStack = context.getItemInHand();
		BlockPos initialBlockPos = event.getPos();

		if(activeItemStack.getItem() instanceof UneartherItem && player instanceof ServerPlayer serverPlayer) {
			AOEBlockModifyHandler.onPathing(serverPlayer,initialBlockPos,activeItemStack,HARVESTED_BLOCKS);
		}

	}
}
