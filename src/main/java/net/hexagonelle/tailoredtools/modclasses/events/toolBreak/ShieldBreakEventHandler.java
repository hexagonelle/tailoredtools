package net.hexagonelle.tailoredtools.modclasses.events.toolBreak;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages.BreakMessages;
import net.hexagonelle.tailoredtools.modclasses.items.ModUnbreakableToolsSingleton;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingShieldBlockEvent;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class ShieldBreakEventHandler {

	private static boolean wasBrokenShieldUsed = false;

	@SubscribeEvent
	public static void onShieldBlock(LivingShieldBlockEvent event){
		Entity entity = event.getEntity();
		ItemStack itemStack = event.getEntity().getUseItem();

		if (entity instanceof Player player && itemStack.getItem() instanceof ShieldItem){

			int currentDamage = itemStack.getDamageValue();
			int maxDamage = itemStack.getMaxDamage();
			float incomingDamage = event.shieldDamage();

			ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();

			boolean isUnbreakable = unbreakableToolsList.contains(itemStack.getItem());
			boolean wouldDamageBreakTool = incomingDamage + currentDamage + 1 >= maxDamage;
			boolean cancelDamageCondition = isUnbreakable && wouldDamageBreakTool;

			if (cancelDamageCondition){
				BreakMessages.shieldBlockFailure((ServerPlayer) player,itemStack);
				event.setShieldDamage(0.0F);
				event.setCanceled(true);
				wasBrokenShieldUsed = true;
			}
		}
	}

	@SubscribeEvent
	public static void onTakeDamage(LivingDamageEvent.Pre event) {
		Entity entity = event.getEntity();
		if(entity instanceof Player && wasBrokenShieldUsed){
			event.setNewDamage(event.getOriginalDamage());
			wasBrokenShieldUsed = false;
		}
	}

}
