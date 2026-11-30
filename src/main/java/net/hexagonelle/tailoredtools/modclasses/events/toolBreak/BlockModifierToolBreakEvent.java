package net.hexagonelle.tailoredtools.modclasses.events.toolBreak;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages.BreakMessages;
import net.hexagonelle.tailoredtools.modclasses.items.ModUnbreakableToolsSingleton;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class BlockModifierToolBreakEvent {

	@SubscribeEvent
	public static void onBlockToolModification(BlockEvent.BlockToolModificationEvent event){

		Player player = event.getPlayer();
		ItemStack itemStack = event.getHeldItemStack();

		ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();

		if (unbreakableToolsList.contains(itemStack.getItem())) {
			int currentDamage = itemStack.getDamageValue();
			int maxDamage = itemStack.getMaxDamage();
			if (currentDamage + 1 >= maxDamage) {
				event.setCanceled(true);
				if(player instanceof ServerPlayer serverPlayer){
					BreakMessages.toolBlockModifyFailure(serverPlayer, itemStack);
				}
			}
		}
	}
}
