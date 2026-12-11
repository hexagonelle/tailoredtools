package net.hexagonelle.tailoredtools.modclasses.events.toolBreak;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.ModRepairMaterialsSingleton;
import net.hexagonelle.tailoredtools.modclasses.ModUnbreakableToolsSingleton;
import net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages.BreakMessages;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShearsItem;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.entity.player.UseItemOnBlockEvent;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class ShearsBreakEventHandler {

	@SubscribeEvent
	public static void onUseToolItem(UseItemOnBlockEvent event){
		Player player = event.getPlayer();
		ItemStack itemStack =  event.getItemStack();

		ModUnbreakableToolsSingleton unbreakablesList = ModUnbreakableToolsSingleton.getInstance();

		if(itemStack.getItem() instanceof ShearsItem heldShearsItem){
			if(unbreakablesList.unbreakableCondition(heldShearsItem)) {
				int maxDamage = itemStack.getMaxDamage();
				int currentDamage = itemStack.getDamageValue();

				if (currentDamage + 1 >= maxDamage) {
					BreakMessages.shearBlockFailure((ServerPlayer) player, itemStack);
					event.cancelWithResult(ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION);
				}
			}
		}
	}

	@SubscribeEvent
	public static void onShearSheep(PlayerInteractEvent.EntityInteract event){
		ItemStack itemStack =  event.getItemStack();
		Entity targetEntity = event.getTarget();
		Player player = event.getEntity();

		ModUnbreakableToolsSingleton unbreakablesList = ModUnbreakableToolsSingleton.getInstance();

		if(itemStack.getItem() instanceof ShearsItem heldShearsItem && targetEntity instanceof Sheep){
			if(unbreakablesList.unbreakableCondition(heldShearsItem)) {
				int maxDamage = itemStack.getMaxDamage();
				int currentDamage = itemStack.getDamageValue();

				if (currentDamage + 1 >= maxDamage) {
					BreakMessages.shearSheepFailure(player, itemStack);
					event.setCanceled(true);
					event.setCancellationResult(InteractionResult.FAIL);
				}
			}
		}
	}

}
