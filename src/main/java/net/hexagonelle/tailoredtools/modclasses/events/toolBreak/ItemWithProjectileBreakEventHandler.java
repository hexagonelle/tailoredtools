package net.hexagonelle.tailoredtools.modclasses.events.toolBreak;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages.BreakMessages;
import net.hexagonelle.tailoredtools.modclasses.ModUnbreakableToolsSingleton;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class ItemWithProjectileBreakEventHandler {

	@SubscribeEvent
	public static void onRightClickItemWithProjectile(PlayerInteractEvent.RightClickItem event){

		ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();
		Player player = event.getEntity();
		Level level = event.getLevel();
		ItemStack itemStack = event.getItemStack();

		if(itemStack.getItem() instanceof FishingRodItem) {
			if (player.fishing != null) {
				if (!level.isClientSide) {
					int currentDamage = itemStack.getDamageValue();
					int maxDamage = itemStack.getMaxDamage();
					int toolDamageToTake = player.fishing.retrieve(itemStack);

					boolean isUnbreakable = unbreakableToolsList.contains(itemStack.getItem());
					boolean wouldDamageBreakTool = currentDamage + toolDamageToTake >= maxDamage;
					boolean cancelDamageCondition = isUnbreakable && wouldDamageBreakTool;

					if (cancelDamageCondition){
						BreakMessages.fishingCastFailure(player,itemStack);
						event.setCanceled(true);
						event.setCancellationResult(InteractionResult.PASS);
					}
				}
			}
		}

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
