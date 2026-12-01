package net.hexagonelle.tailoredtools.modclasses.events.toolBreak;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages.BreakMessages;
import net.hexagonelle.tailoredtools.modclasses.items.ModUnbreakableToolsSingleton;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class DiggerToolBreakEvent {

	@SubscribeEvent
	public static void onBlockBreak(BlockEvent.BreakEvent event){

		Player player = event.getPlayer();
		Level level = player.level();
		ItemStack itemStack = player.getMainHandItem();

		ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();

		if (unbreakableToolsList.contains(itemStack.getItem())) {
			Tool tool = itemStack.get(DataComponents.TOOL);

			int maxDamage=itemStack.getMaxDamage();
			int currentDamage = itemStack.getDamageValue();
			int newDamage = tool.damagePerBlock();

			if (level instanceof ServerLevel serverlevel) {
				newDamage = EnchantmentHelper.processDurabilityChange(serverlevel, itemStack, newDamage);
			}
			if (currentDamage + newDamage >= maxDamage) {
				BreakMessages.toolDigFailure((ServerPlayer) player, itemStack);
				event.setCanceled(true);
			}
		}
	}

}
