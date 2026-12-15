package net.hexagonelle.tailoredtools.modclasses.events.aoeMining;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.ModUnbreakableToolsSingleton;
import net.hexagonelle.tailoredtools.modclasses.items.ScytheItem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.HashSet;
import java.util.Set;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class ScytheBlockBreakEventHandler {

	private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();

	// Done with the help of https://github.com/CoFH/CoFHCore/blob/1.19.x/src/main/java/cofh/core/event/AreaEffectEvents.java
	// Don't be a jerk License
	@SubscribeEvent
	public static void onScytheUsage(BlockEvent.BreakEvent event) {
		Player player = event.getPlayer();
		ItemStack mainHandItem = player.getMainHandItem();
		ModUnbreakableToolsSingleton unbreakablesList = ModUnbreakableToolsSingleton.getInstance();

		if(mainHandItem.getItem() instanceof ScytheItem scythe && player instanceof ServerPlayer serverPlayer) {
			int toolDamage = mainHandItem.getDamageValue();
			int maxDamage = mainHandItem.getMaxDamage();
			BlockPos initialBlockPos = event.getPos();
			if(HARVESTED_BLOCKS.contains(initialBlockPos) || player.isShiftKeyDown()) {
				return;
			}

			for(BlockPos pos : ScytheItem.getBlocksToBeDestroyed(1, initialBlockPos, serverPlayer)) {
				if(
					pos == initialBlockPos || !scythe.isCorrectToolForDrops(mainHandItem, event.getLevel().getBlockState(pos)) ||
						(unbreakablesList.contains(scythe) && toolDamage + 1 >= maxDamage)
				) {
					continue;
				}

				HARVESTED_BLOCKS.add(pos);
				serverPlayer.gameMode.destroyBlock(pos);
				HARVESTED_BLOCKS.remove(pos);
			}
		}
	}
}
