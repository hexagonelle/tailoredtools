package net.hexagonelle.tailoredtools.modclasses.events.toolBreak;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.ModUnbreakableToolsSingleton;
import net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages.BreakMessages;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BrushItem;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class ItemUseOnBlockBreakEventHandler {

	@SubscribeEvent
	public static void onUseToolItem(PlayerInteractEvent.RightClickBlock event) {
		Player player = event.getEntity();
		ItemStack toolStackUsed = event.getItemStack();

		ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();

		if (toolStackUsed.getItem() instanceof FlintAndSteelItem heldFlintAndSteel) {
			if (unbreakableToolsList.unbreakableCondition(heldFlintAndSteel)) {
				int maxDamage = toolStackUsed.getMaxDamage();
				int currentDamage = toolStackUsed.getDamageValue();

				if (currentDamage + 1 >= maxDamage) {
					if (player instanceof ServerPlayer) {
						BreakMessages.flintAndSteelIgniteFailure(player, toolStackUsed);
					}
					event.setCancellationResult(InteractionResult.FAIL);
					event.setCanceled(true);
				}
			}
		}

		if (toolStackUsed.getItem() instanceof BrushItem){
			Level level = event.getLevel();
			if (!level.isClientSide()) {
				int maxDamage = toolStackUsed.getMaxDamage();
				int currentDamage = toolStackUsed.getDamageValue();

				boolean cancelCondition = (currentDamage + 1 >= maxDamage);
				if (cancelCondition) {
					if (player instanceof ServerPlayer) {
						BreakMessages.brushBrushFailure(player, toolStackUsed);
					}
					event.setCancellationResult(InteractionResult.FAIL);
					event.setCanceled(true);
				}
			}
		}
	}
}
