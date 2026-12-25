package net.hexagonelle.tailoredtools.modclasses.events.toolBreak;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages.BreakMessages;
import net.hexagonelle.tailoredtools.modclasses.ModUnbreakableToolsSingleton;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemFishedEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class ItemWithProjectileBreakEventHandler {

	private static ItemStack toolStackUsed;
	private static int currentToolDamage;
	private static int maxToolDamage;

	@SubscribeEvent
	public static void onRightClickItemWithProjectile(PlayerInteractEvent.RightClickItem event){

		ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();
		toolStackUsed = event.getItemStack();
		Entity toolWieldingEntity = event.getEntity();

		boolean isUnbreakable = unbreakableToolsList.contains(toolStackUsed.getItem());
		if(isUnbreakable) {

			if (toolStackUsed.getItem() instanceof FishingRodItem) {
				currentToolDamage = toolStackUsed.getDamageValue();
				maxToolDamage = toolStackUsed.getMaxDamage();
				if (toolWieldingEntity instanceof Player player && player.fishing != null) {
					Entity hookedEntity = player.fishing.getHookedIn();
					int toolDamageToTake = hookedEntity instanceof ItemEntity ? 3 : 5;
					boolean wouldDamageBreakTool = currentToolDamage + toolDamageToTake >= maxToolDamage;
					if (wouldDamageBreakTool){
						event.setCanceled(true);
						if(player instanceof ServerPlayer) {
							BreakMessages.fishingCastFailure(player, toolStackUsed);
						}
					}
				}
			}

			if (toolStackUsed.getItem() instanceof TridentItem) {
				int currentDamage = toolStackUsed.getDamageValue();
				int maxDamage = toolStackUsed.getMaxDamage();

				boolean wouldDamageBreakTool = currentDamage + 1 >= maxDamage;

				if (wouldDamageBreakTool && toolWieldingEntity instanceof Player player) {
					BreakMessages.tridentThrowFailure(player, toolStackUsed);
					event.setCanceled(true);
				}
			}
		}
	}

	@SubscribeEvent
	public static void onFishItem(ItemFishedEvent event){

		int toolDamageToTake = event.getRodDamage();
		boolean wouldDamageBreakTool = currentToolDamage + toolDamageToTake >= maxToolDamage;
		Entity toolWieldingEntity = event.getEntity();
			if (wouldDamageBreakTool && toolWieldingEntity instanceof Player player){
				event.damageRodBy(0);
				event.setCanceled(true);
				BreakMessages.fishingCastFailure(player,toolStackUsed);
			}
		}

}
