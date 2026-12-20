package net.hexagonelle.tailoredtools.modclasses.events.toolBreak;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.AOEBlockBreakHandler;
import net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages.BreakMessages;
import net.hexagonelle.tailoredtools.modclasses.ModUnbreakableToolsSingleton;
import net.hexagonelle.tailoredtools.modclasses.items.HammerItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.HashSet;
import java.util.Set;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class DiggerToolBreakEvent {

	private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();

	@SubscribeEvent
	public static void onBlockBreak(BlockEvent.BreakEvent event){

		Player player = event.getPlayer();
		Level level = player.level();
		ItemStack mainHandStack = player.getMainHandItem();

		ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();

		if (unbreakableToolsList.unbreakableCondition(mainHandStack.getItem())) {
			Tool tool = mainHandStack.get(DataComponents.TOOL);

			int maxDamage= mainHandStack.getMaxDamage();
			int currentDamage = mainHandStack.getDamageValue();
			int newDamage = tool != null ? tool.damagePerBlock() : 0;

			if (level instanceof ServerLevel serverlevel) {
				newDamage = EnchantmentHelper.processDurabilityChange(serverlevel, mainHandStack, newDamage);
			}
			if (currentDamage + newDamage >= maxDamage) {
				BreakMessages.toolDigFailure((ServerPlayer) player, mainHandStack);
				event.setCanceled(true);
			}
		}
	}

}
