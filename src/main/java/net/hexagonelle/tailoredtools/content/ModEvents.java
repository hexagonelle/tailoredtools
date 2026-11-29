package net.hexagonelle.tailoredtools.content;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.items.DrillItem;
import net.hexagonelle.tailoredtools.modclasses.items.ModUnbreakableToolsSingleton;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModRepairItemRecipe;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.ChatType;
import net.minecraft.network.chat.OutgoingChatMessage;
import net.minecraft.network.chat.PlayerChatMessage;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingShieldBlockEvent;
import net.neoforged.neoforge.event.entity.player.PlayerContainerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.village.WandererTradesEvent;
import net.neoforged.neoforge.items.ItemStackHandler;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static net.hexagonelle.tailoredtools.content.registers.RecipeTypeRegistry.CRAFTING_REPAIR;
import static net.hexagonelle.tailoredtools.content.registers.RecipeTypeRegistry.RECIPE_TYPE_MAP;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class ModEvents {


	private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();
	private static DamageSource source;
	private static float amount;
	private static Entity current;

	// Done with the help of https://github.com/CoFH/CoFHCore/blob/1.19.x/src/main/java/cofh/core/event/AreaEffectEvents.java
	// Don't be a jerk License
	@SubscribeEvent
	public static void onHammerUsage(BlockEvent.BreakEvent event) {
		Player player = event.getPlayer();
		ItemStack mainHandItem = player.getMainHandItem();

		if(mainHandItem.getItem() instanceof DrillItem hammer && player instanceof ServerPlayer serverPlayer) {
			BlockPos initialBlockPos = event.getPos();
			if(HARVESTED_BLOCKS.contains(initialBlockPos)) {
				return;
			}

			for(BlockPos pos : DrillItem.getBlocksToBeDestroyed(1, initialBlockPos, serverPlayer)) {
				if(pos == initialBlockPos || !hammer.isCorrectToolForDrops(mainHandItem, event.getLevel().getBlockState(pos))) {
					continue;
				}

				HARVESTED_BLOCKS.add(pos);
				serverPlayer.gameMode.destroyBlock(pos);
				HARVESTED_BLOCKS.remove(pos);
			}
		}
	}

	@SubscribeEvent
	public static void addWanderingTrades(WandererTradesEvent event) {
		List<VillagerTrades.ItemListing> genericTrades = event.getGenericTrades();

	}

	Items.GOLDEN_PICKAXE

//	@SubscribeEvent
//	public static void onCraftingTableUse(PlayerContainerEvent.Open event){
//		AbstractContainerMenu containerMenu = event.getContainer();
//		NonNullList<ItemStack> itemsList = containerMenu.getItems();
//
//		Level level = event.getEntity().level();
//		RecipeManager recipes = level.getRecipeManager();
//
//		if(containerMenu instanceof CraftingMenu craftingMenu){
//			int height = craftingMenu.getGridHeight();
//			int width = craftingMenu.getGridWidth();
//
//			CraftingInput input = CraftingInput.of(width,height,itemsList);
//
//			Optional<RecipeHolder<ModRepairItemRecipe>> optional =
//				recipes.getRecipeFor(
//					CRAFTING_REPAIR.get(),
//					input,
//					level
//				);
//
//			ItemStack result = optional
//				.map(RecipeHolder::value)
//				.map(e -> e.assemble(input, level.registryAccess()))
//				.orElse(ItemStack.EMPTY);
//
//			if (!result.isEmpty()) {
//				craftingMenu.setItem(craftingMenu.getStateId(), craftingMenu.getResultSlotIndex(), result);
//			}
//		}
//	}

	@SubscribeEvent
	public static void onBlockBreak(BlockEvent.BreakEvent event){

		Player player = event.getPlayer();
		Level level = player.level();
		ItemStack itemStack = player.getMainHandItem();
		Tool tool = (Tool) itemStack.get(DataComponents.TOOL);
		int currentDamage = itemStack.getDamageValue();
		int maxDamage = itemStack.getMaxDamage();

		int newDamage = 0;
		if(tool!=null){
			newDamage = tool.damagePerBlock();
		}

		if (level instanceof ServerLevel serverlevel) {
			newDamage = EnchantmentHelper.processDurabilityChange(serverlevel,itemStack,newDamage);
		}

		ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();

		boolean isUnbreakable = unbreakableToolsList.contains(itemStack.getItem());
		boolean wouldDamageBreakTool = currentDamage+newDamage >= maxDamage;
		boolean cancelDamageCondition = isUnbreakable && wouldDamageBreakTool;

		if (cancelDamageCondition){
			event.setCanceled(true);
		}
	}

	@SubscribeEvent
	public static void onBlockToolModification(BlockEvent.BlockToolModificationEvent event){

		Player player = event.getPlayer();
		Level level = player.level();
		ItemStack itemStack = player.getMainHandItem();
		Tool tool = (Tool) itemStack.get(DataComponents.TOOL);
		int currentDamage = itemStack.getDamageValue();
		int maxDamage = itemStack.getMaxDamage();

		int newDamage = 0;
		if(tool!=null){
			newDamage = tool.damagePerBlock();
		}

		if (level instanceof ServerLevel serverlevel) {
			newDamage = EnchantmentHelper.processDurabilityChange(serverlevel,itemStack,newDamage);
		}

		ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();

		boolean isUnbreakable = unbreakableToolsList.contains(itemStack.getItem());
		boolean wouldDamageBreakTool = currentDamage+newDamage >= maxDamage;
		boolean cancelDamageCondition = isUnbreakable && wouldDamageBreakTool;

		if (cancelDamageCondition){
			event.setCanceled(true);
		}
	}

	@SubscribeEvent
	public static void onAttackEnemy(LivingIncomingDamageEvent event){

		DamageSource damageSource = event.getSource();
//		Entity attacker = damageSource.getEntity() ?? source.immediate;

		if (damageSource.getEntity() instanceof Player player){
			Level level = player.level();
			ItemStack itemStack = player.getMainHandItem();
			Tool tool = (Tool) itemStack.get(DataComponents.TOOL);
			int currentDamage = itemStack.getDamageValue();
			int maxDamage = itemStack.getMaxDamage();

			int newDamage = 0;
			if(tool!=null){
				newDamage = tool.damagePerBlock();
			}

			if (level instanceof ServerLevel serverlevel) {
				newDamage = EnchantmentHelper.processDurabilityChange(serverlevel,itemStack,newDamage);
			}

			ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();

			boolean isUnbreakable = unbreakableToolsList.contains(itemStack.getItem());
			boolean wouldDamageBreakTool = currentDamage+newDamage >= maxDamage;
			boolean cancelDamageCondition = isUnbreakable && wouldDamageBreakTool;

			if (cancelDamageCondition){
				event.setCanceled(true);
			}

		}
	}

	private static boolean wasBrokenShieldUsed = false;

	@SubscribeEvent
	public static void onShieldBlock(LivingShieldBlockEvent event){
		Entity entity = event.getEntity();

		if (entity instanceof Player player){
			ItemStack itemStack = new ItemStack(Items.AIR);
			if(player.getOffhandItem().getItem() instanceof ShieldItem){
				itemStack = player.getOffhandItem();
			} else if (player.getMainHandItem().getItem() instanceof ShieldItem){
				itemStack = player.getMainHandItem();
			}

			String itemName = itemStack.getDisplayName().getString();
			int currentDamage = itemStack.getDamageValue();
			int maxDamage = itemStack.getMaxDamage();
			float incomingDamage = event.shieldDamage();

			PlayerChatMessage chatMessage0 = PlayerChatMessage.unsigned(
				player.getUUID(),
				"Shield Item: "+itemName
			);

			PlayerChatMessage chatMessage1 = PlayerChatMessage.unsigned(
				player.getUUID(),
				"Shield incoming damage: "+ incomingDamage
			);
			PlayerChatMessage chatMessage2 = PlayerChatMessage.unsigned(
				player.getUUID(),
				"Shield max damage: "+maxDamage
			);


			player.createCommandSourceStack().sendChatMessage(
				new OutgoingChatMessage.Player(chatMessage0),
				false,
				ChatType.bind(ChatType.CHAT, player)
			);

			player.createCommandSourceStack().sendChatMessage(
				new OutgoingChatMessage.Player(chatMessage1),
				false,
				ChatType.bind(ChatType.CHAT, player)
			);

			player.createCommandSourceStack().sendChatMessage(
				new OutgoingChatMessage.Player(chatMessage2),
				false,
				ChatType.bind(ChatType.CHAT, player)
			);

			ModUnbreakableToolsSingleton unbreakableToolsList = ModUnbreakableToolsSingleton.getInstance();

			boolean isUnbreakable = unbreakableToolsList.contains(itemStack.getItem());
			boolean wouldDamageBreakTool = incomingDamage + currentDamage + 1 >= maxDamage;
			boolean cancelDamageCondition = isUnbreakable && wouldDamageBreakTool;

			if (cancelDamageCondition){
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
