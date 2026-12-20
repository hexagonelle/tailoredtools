package net.hexagonelle.tailoredtools.modclasses.events.aoeMining;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.AOEBlockBreakHandler;
import net.hexagonelle.tailoredtools.modclasses.items.HammerItem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.HashSet;
import java.util.Set;

//@EventBusSubscriber(modid = TailoredTools.MODID)
//public class HammerBlockBreakEventHandler {
//
//	private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();
//
////	// Done with the help of https://github.com/CoFH/CoFHCore/blob/1.19.x/src/main/java/cofh/core/event/AreaEffectEvents.java
////	// Don't be a jerk License
////	@SubscribeEvent
////	public static void onHammerUsage(BlockEvent.BreakEvent event) {
////		Player player = event.getPlayer();
////		ItemStack mainHandItem = player.getMainHandItem();
////		BlockPos initialBlockPos = event.getPos();
////
////		if(mainHandItem.getItem() instanceof HammerItem hammer && player instanceof ServerPlayer serverPlayer) {
////			AOEBlockBreakHandler.onMining(serverPlayer,initialBlockPos,mainHandItem,hammer,HARVESTED_BLOCKS);
////		}
////	}
//
//}
