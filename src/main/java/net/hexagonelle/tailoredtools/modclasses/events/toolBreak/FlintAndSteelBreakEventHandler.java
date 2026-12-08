package net.hexagonelle.tailoredtools.modclasses.events.toolBreak;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.ModUnbreakableToolsSingleton;
import net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages.BreakMessages;
import net.minecraft.client.multiplayer.chat.report.ReportEnvironment;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class FlintAndSteelBreakEventHandler {

	@SubscribeEvent
	public static void onUseToolItem(PlayerInteractEvent.RightClickBlock event) {
		Player player = event.getEntity();
		ItemStack itemStack = event.getItemStack();

		ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();

		if (itemStack.getItem() instanceof FlintAndSteelItem heldFlintAndSteel) {
			if (unbreakableToolsList.unbreakableCondition(heldFlintAndSteel)) {
				int maxDamage = itemStack.getMaxDamage();
				int currentDamage = itemStack.getDamageValue();

				if (currentDamage + 1 >= maxDamage) {
					if (player instanceof ServerPlayer) {
						BreakMessages.flintAndSteelIgniteFailure(player, itemStack);
					}
					event.setCancellationResult(InteractionResult.FAIL);
					event.setCanceled(true);
				}
			}
		}
	}

}
