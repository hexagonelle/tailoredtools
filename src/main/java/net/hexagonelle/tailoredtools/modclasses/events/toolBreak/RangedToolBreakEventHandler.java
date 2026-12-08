package net.hexagonelle.tailoredtools.modclasses.events.toolBreak;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.ModUnbreakableToolsSingleton;
import net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages.BreakMessages;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ArrowLooseEvent;
import net.neoforged.neoforge.event.entity.player.ArrowNockEvent;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class RangedToolBreakEventHandler {

	@SubscribeEvent
	public static void onLooseArrow (ArrowLooseEvent event){
		Entity entity = event.getEntity();
		ItemStack itemStack = event.getBow();

		ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();
		if(itemStack.getItem() instanceof CrossbowItem heldCrossbowItem){
			if(unbreakableToolsList.unbreakableCondition(heldCrossbowItem)){
				int currentDamage = itemStack.getDamageValue();
				int maxDamage = itemStack.getMaxDamage();
				if (currentDamage + 1 >= maxDamage && entity instanceof Player player) {
					event.setCharge(-1);
					BreakMessages.crossBowFireFailure((ServerPlayer) player, itemStack);
					event.setCanceled(true);
				}
			}
		}

	}

	@SubscribeEvent
	public static void onNockArrow(ArrowNockEvent event){
		Entity entity = event.getEntity();
		ItemStack itemStack = event.getBow();
		int currentDamage = itemStack.getDamageValue();
		int maxDamage = itemStack.getMaxDamage();

		ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();
		if(unbreakableToolsList.unbreakableCondition(itemStack.getItem())) {
			if (currentDamage + 1 >= maxDamage && entity instanceof Player player) {
				BreakMessages.bowFireFailure(player, itemStack);
				event.setCanceled(true);
			}
		}
	}

}
