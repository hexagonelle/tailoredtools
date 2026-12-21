package net.hexagonelle.tailoredtools.modclasses.events.aoeMining;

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
