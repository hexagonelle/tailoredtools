package net.hexagonelle.tailoredtools.modclasses.events.toolBreak;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages.BreakMessages;
import net.hexagonelle.tailoredtools.modclasses.items.ModUnbreakableToolsSingleton;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Tool;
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
		Level level = player.level();
		ItemStack itemStack = event.getPlayer().getUseItem();

		ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();

		if(unbreakableToolsList.contains(itemStack.getItem())){
			int currentDamage = itemStack.getDamageValue();
			int maxDamage = itemStack.getMaxDamage();

			if (level instanceof ServerLevel serverlevel) {
				int newDamage = EnchantmentHelper.processDurabilityChange(serverlevel,itemStack,1);

				if (currentDamage + newDamage >= maxDamage){
					BreakMessages.toolBlockModifyFailure((ServerPlayer) player,itemStack);
					event.setCanceled(true);
				}
			}
		}
	}
}
