package net.hexagonelle.tailoredtools.modclasses.events.aoeMining;

import net.hexagonelle.tailoredtools.modclasses.items.FellingAxeItem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

public class FellingAxeBlockBreakEventHandler {

	@SubscribeEvent
	public static void onFellingAxeUsage(BlockEvent.BreakEvent event) {
		Player player = event.getPlayer();
		ItemStack mainHandItem = player.getMainHandItem();
		Level level = event.getPlayer().level();

		if(mainHandItem.getItem() instanceof FellingAxeItem fellingAxe && player instanceof ServerPlayer serverPlayer) {
			BlockPos initialBlockPos = event.getPos();

			fellingAxe.onBlockBreakEvent(mainHandItem,serverPlayer,level,initialBlockPos,event.getLevel().getBlockState(initialBlockPos));
		}
	}

}
