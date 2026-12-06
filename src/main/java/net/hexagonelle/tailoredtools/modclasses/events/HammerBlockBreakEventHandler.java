package net.hexagonelle.tailoredtools.modclasses.events;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.items.DrillItem;
import net.hexagonelle.tailoredtools.modclasses.items.FellingAxeItem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.HashSet;
import java.util.Set;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class HammerBlockBreakEventHandler {


	private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();
	private static DamageSource source;
	private static float amount;
	private static Entity current;

	// Done with the help of https://github.com/CoFH/CoFHCore/blob/1.19.x/src/main/java/cofh/core/event/AreaEffectEvents.java
	// Don't be a jerk License
	@SubscribeEvent
	public static void onHammerUsage(BlockEvent.BreakEvent event) {
		Player player = event.getPlayer();
		ItemStack mainHandItem = player.getMainHandItem();

		if(mainHandItem.getItem() instanceof DrillItem hammer && player instanceof ServerPlayer serverPlayer) {
			BlockPos initialBlockPos = event.getPos();
			if(HARVESTED_BLOCKS.contains(initialBlockPos)) {
				return;
			}

			for(BlockPos pos : DrillItem.getBlocksToBeDestroyed(1, initialBlockPos, serverPlayer)) {
				if(pos == initialBlockPos || !hammer.isCorrectToolForDrops(mainHandItem, event.getLevel().getBlockState(pos))) {
					continue;
				}

				HARVESTED_BLOCKS.add(pos);
				serverPlayer.gameMode.destroyBlock(pos);
				HARVESTED_BLOCKS.remove(pos);
			}
		}
	}

	@SubscribeEvent
	public static void onFellingAxeUsage(BlockEvent.BreakEvent event) {
		Player player = event.getPlayer();
		ItemStack mainHandItem = player.getMainHandItem();
		Level level = event.getPlayer().level();

		if(mainHandItem.getItem() instanceof FellingAxeItem fellingAxe && player instanceof ServerPlayer serverPlayer) {
			BlockPos initialBlockPos = event.getPos();
			if(HARVESTED_BLOCKS.contains(initialBlockPos)) {
				return;
			}

			fellingAxe.onBlockBreakEvent(mainHandItem,serverPlayer,level,initialBlockPos,event.getLevel().getBlockState(initialBlockPos));
		}
	}

}
