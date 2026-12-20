package net.hexagonelle.tailoredtools.modclasses.events.aoeMining;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.AOEBlockBreakHandler;
import net.hexagonelle.tailoredtools.modclasses.AOEBlockModifyHandler;
import net.hexagonelle.tailoredtools.modclasses.items.SickleItem;
import net.hexagonelle.tailoredtools.modclasses.items.UneartherItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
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
public class SickleBlockBreakEventHandler {

	private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();

	// Done with the help of https://github.com/CoFH/CoFHCore/blob/1.19.x/src/main/java/cofh/core/event/AreaEffectEvents.java
	// Don't be a jerk License
//	@SubscribeEvent
//	public static void onSickleUsage(BlockEvent.BreakEvent event) {
//		Player player = event.getPlayer();
//		ItemStack mainHandItem = player.getMainHandItem();
//		BlockPos initialBlockPos = event.getPos();
//
//		if(mainHandItem.getItem() instanceof SickleItem sickle && player instanceof ServerPlayer serverPlayer) {
//			AOEBlockBreakHandler.onMiningPlanar(serverPlayer,initialBlockPos,mainHandItem,sickle,HARVESTED_BLOCKS);
//		}
//	}

	@SubscribeEvent
	public static void onSickleHoeing(BlockEvent.BlockToolModificationEvent event){
		Player player = event.getPlayer();
		UseOnContext context = event.getContext();
		ItemStack activeItemStack = context.getItemInHand();
		BlockPos initialBlockPos = event.getPos();
		Direction clickedFace = event.getContext().getClickedFace();

		if(activeItemStack.getItem() instanceof SickleItem && player instanceof ServerPlayer serverPlayer) {
			AOEBlockModifyHandler.onHoeing(serverPlayer,initialBlockPos,clickedFace,activeItemStack,HARVESTED_BLOCKS);
		}

	}
}
