package net.hexagonelle.tailoredtools.modclasses.events.toolBreak;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages.BreakMessages;
import net.hexagonelle.tailoredtools.modclasses.ModUnbreakableToolsSingleton;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class MeleeWeaponBreakEventHandler {

	@SubscribeEvent
	public static void onAttackEnemy(LivingIncomingDamageEvent event){

		DamageSource damageSource = event.getSource();

		if (damageSource.getEntity() instanceof Player player){
			Level level = player.level();
			ItemStack itemStack = player.getMainHandItem();
			int currentDamage = itemStack.getDamageValue();
			int maxDamage = itemStack.getMaxDamage();

			int newDamage = 0;
			if(level instanceof ServerLevel serverlevel) {
				if(itemStack.getItem() instanceof SwordItem) {
					newDamage = EnchantmentHelper.processDurabilityChange(serverlevel, itemStack, 1);
				} else {
					newDamage = 2;
				}
			}

			ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();

			boolean isUnbreakable = unbreakableToolsList.unbreakableCondition(itemStack.getItem());
			boolean wouldDamageBreakTool = currentDamage + newDamage >= maxDamage;
			boolean cancelDamageCondition = isUnbreakable && wouldDamageBreakTool;

			if (cancelDamageCondition){
				BreakMessages.weaponAttackFailure(player,itemStack);
				event.setCanceled(true);
			}

		}
	}

}
