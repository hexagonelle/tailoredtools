package net.hexagonelle.tailoredtools.modclasses.events.toolBreak;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages.BreakMessages;
import net.hexagonelle.tailoredtools.modclasses.items.ModUnbreakableToolsSingleton;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class TridentBreakEventHandler {

	@SubscribeEvent
	public static void onTridentThrow(PlayerInteractEvent.RightClickItem event){

		Player player = event.getEntity();
		ItemStack itemStack = event.getItemStack();

		ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();

		if(itemStack.getItem() instanceof TridentItem) {
			int currentDamage = itemStack.getDamageValue();
			int maxDamage = itemStack.getMaxDamage();

			boolean isUnbreakable = unbreakableToolsList.contains(itemStack.getItem());
			boolean wouldDamageBreakTool = currentDamage + 1 >= maxDamage;
			boolean cancelDamageCondition = isUnbreakable && wouldDamageBreakTool;

			if (cancelDamageCondition){
				BreakMessages.tridentThrowFailure(player,itemStack);
				event.setCanceled(true);
			}
		}
	}
}
