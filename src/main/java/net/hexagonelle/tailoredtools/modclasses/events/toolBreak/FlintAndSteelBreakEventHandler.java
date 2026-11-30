package net.hexagonelle.tailoredtools.modclasses.events.toolBreak;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages.BreakMessages;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.UseItemOnBlockEvent;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class FlintAndSteelBreakEventHandler {

	@SubscribeEvent
	public static void onUseToolItem(UseItemOnBlockEvent event){
		Player player = event.getPlayer();
		ItemStack itemStack =  event.getItemStack();

		if(player !=null && itemStack.getItem() instanceof FlintAndSteelItem){
			int maxDamage = itemStack.getMaxDamage();
			int currentDamage = itemStack.getDamageValue();

			if(currentDamage + 1 >= maxDamage){
				BreakMessages.flintAndSteelIgniteFailure(player,itemStack);
				event.cancelWithResult(ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION);
			}
		}
	}

}
