package net.hexagonelle.tailoredtools.modclasses.events.aoeMining;

import net.hexagonelle.tailoredtools.modclasses.AOEBlockBreakHandler;
import net.hexagonelle.tailoredtools.modclasses.items.DrillItem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.HashSet;
import java.util.Set;

//public class DrillBlockBreakEventHandler {
//
//	private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();
//
//	// Done with the help of https://github.com/CoFH/CoFHCore/blob/1.19.x/src/main/java/cofh/core/event/AreaEffectEvents.java
//	// Don't be a jerk License
//	@SubscribeEvent
//	public static void onDrillUsage(BlockEvent.BreakEvent event) {
//		Player player = event.getPlayer();
//		ItemStack mainHandItem = player.getMainHandItem();
//		BlockPos initialBlockPos = event.getPos();
//
//		if(mainHandItem.getItem() instanceof DrillItem drill && player instanceof ServerPlayer serverPlayer) {
//			AOEBlockBreakHandler.onMining(serverPlayer,initialBlockPos,mainHandItem,drill,HARVESTED_BLOCKS);
//		}
//	}
//}
