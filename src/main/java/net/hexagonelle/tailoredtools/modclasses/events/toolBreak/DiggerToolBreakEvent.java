package net.hexagonelle.tailoredtools.modclasses.events.toolBreak;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.events.aoeMining.AOEBlockBreakHandler;
import net.hexagonelle.tailoredtools.modclasses.events.aoeMining.AOEFellingHandler;
import net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages.BreakMessages;
import net.hexagonelle.tailoredtools.modclasses.ModUnbreakableToolsSingleton;
import net.hexagonelle.tailoredtools.modclasses.items.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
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
		BlockPos initialBlockPos = event.getPos();
		String namespace = mainHandStack.getItem().getCreatorModId(mainHandStack);
		namespace = namespace==null ? "" : namespace;

		ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();

		boolean isBasicAOETool = mainHandStack.getItem() instanceof HammerItem hammer
			|| mainHandStack.getItem() instanceof DrillItem drill
			|| mainHandStack.getItem() instanceof UneartherItem unearther;

		if (
//			namespace.equals("minecraft")
//				&&
				unbreakableToolsList.unbreakableCondition(mainHandStack.getItem()))
		{
			Tool tool = mainHandStack.get(DataComponents.TOOL);

			int maxDamage= mainHandStack.getMaxDamage();
			int currentDamage = mainHandStack.getDamageValue();
			int newDamage = tool != null ? tool.damagePerBlock() : 0;

			if (level instanceof ServerLevel serverlevel) {
				newDamage = EnchantmentHelper.processDurabilityChange(serverlevel, mainHandStack, newDamage);
			}
			if (currentDamage + newDamage + 1>= maxDamage) {
				BreakMessages.toolDigFailure((ServerPlayer) player, mainHandStack);
				event.setCanceled(true);
			}
		}
		if(isBasicAOETool && player instanceof ServerPlayer serverPlayer) {
			DiggerItem diggerItemUsed = (DiggerItem) mainHandStack.getItem();
			AOEBlockBreakHandler.onMining(serverPlayer,initialBlockPos,mainHandStack,diggerItemUsed,HARVESTED_BLOCKS);
		} else if(mainHandStack.getItem() instanceof SickleItem sickle && player instanceof ServerPlayer serverPlayer) {
			AOEBlockBreakHandler.onMiningPlanar(serverPlayer,initialBlockPos,mainHandStack,sickle,HARVESTED_BLOCKS);
		} else if(mainHandStack.getItem() instanceof FellingAxeItem fellingAxe && player instanceof ServerPlayer serverPlayer) {
			BlockState state = level.getBlockState(initialBlockPos);

			if(AOEFellingHandler.detectTree(level, initialBlockPos, state.getBlock())) {
				AOEFellingHandler.fellTree(state,serverPlayer,initialBlockPos,mainHandStack,level);
			} else {
				AOEBlockBreakHandler.onMining(serverPlayer,initialBlockPos,mainHandStack,fellingAxe,HARVESTED_BLOCKS);
			}
		}
	}

}
