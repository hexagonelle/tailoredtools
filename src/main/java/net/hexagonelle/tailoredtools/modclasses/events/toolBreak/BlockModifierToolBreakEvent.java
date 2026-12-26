package net.hexagonelle.tailoredtools.modclasses.events.toolBreak;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.events.aoeMining.AOEBlockModifyHandler;
import net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages.BreakMessages;
import net.hexagonelle.tailoredtools.modclasses.ModUnbreakableToolsSingleton;
import net.hexagonelle.tailoredtools.modclasses.items.FellingAxeItem;
import net.hexagonelle.tailoredtools.modclasses.items.SickleItem;
import net.hexagonelle.tailoredtools.modclasses.items.UneartherItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.HashSet;
import java.util.Set;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class BlockModifierToolBreakEvent {

	private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();

	@SubscribeEvent
	public static void onBlockToolModification(BlockEvent.BlockToolModificationEvent event){

		Player player = event.getPlayer();
		ItemStack mainHandStack = event.getHeldItemStack();
		BlockPos initialBlockPos = event.getPos();
		Direction clickedFace = event.getContext().getClickedFace();

		ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();

		if (unbreakableToolsList.unbreakableCondition(mainHandStack.getItem())) {
			int currentDamage = mainHandStack.getDamageValue();
			int maxDamage = mainHandStack.getMaxDamage();
			if (currentDamage + 1 >= maxDamage) {
				event.setCanceled(true);
				if(player instanceof ServerPlayer serverPlayer){
					BreakMessages.toolBlockModifyFailure(serverPlayer, mainHandStack);
				}
			}
		}

		if(mainHandStack.getItem() instanceof FellingAxeItem && player instanceof ServerPlayer serverPlayer) {
			AOEBlockModifyHandler.onStripping(serverPlayer,initialBlockPos,mainHandStack,HARVESTED_BLOCKS);
		}
		if(mainHandStack.getItem() instanceof SickleItem && player instanceof ServerPlayer serverPlayer) {
			InteractionHand handUsed = serverPlayer.getUsedItemHand();
			AOEBlockModifyHandler.onHoeing(serverPlayer,initialBlockPos,clickedFace,mainHandStack,HARVESTED_BLOCKS);
			mainHandStack.hurtAndBreak(1,player, LivingEntity.getSlotForHand(handUsed));
		}
		if(mainHandStack.getItem() instanceof UneartherItem && player instanceof ServerPlayer serverPlayer) {
			AOEBlockModifyHandler.onPathing(serverPlayer,initialBlockPos,mainHandStack,HARVESTED_BLOCKS);
		}
	}
}
