package net.hexagonelle.tailoredtools.content.registers;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.datagen.providers.models.ModItemModelProvider;
import net.hexagonelle.tailoredtools.datagen.util.ItemModelMethodArgPair;
import net.hexagonelle.tailoredtools.content.ModItems;
import net.hexagonelle.tailoredtools.content.suppliers.ItemSuppliers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.codehaus.plexus.util.StringUtils;

import java.util.HashMap;
import java.util.function.Supplier;

import static net.hexagonelle.tailoredtools.content.registers.CreativeTabRegistry.ITEM_MODTAB_MAP;
import static net.hexagonelle.tailoredtools.datagen.providers.lang.ModLanguageProvider.assignItemNames;
import static net.hexagonelle.tailoredtools.datagen.providers.models.ModItemModelProvider.assignItemModel;

public class ItemRegistry {

	// CREATE ITEM REGISTRY //

	// Creates the register that holds the items
	public static final DeferredRegister.Items ITEMS =
		DeferredRegister.createItems(TailoredTools.MODID);

	// A method that will register the DeferredRegister.Item to the mod event bus
	public static void register(IEventBus eventBus){ITEMS.register(eventBus);}

	// Creates a hashmap so that we can refer to a RegistryObject by a string
	public static final HashMap<String, DeferredItem<Item>> ITEM_MAP = new HashMap<>();

	// This method will register all the items listed in ModItems
	static {
		ModItems.init();
	}

	// HELPER METHODS FOR GETTING ITEMS //
	public static Item getItem(String itemId){ return BuiltInRegistries.ITEM.get(ResourceLocation.parse(itemId)); }
	public static Item getItem(String namespace, String itemId){
		return BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(namespace,itemId));
	}
	public static Item getTailoredToolsItem(String itemId){
		return ITEM_MAP.get(itemId).get();
	}

	// METHODS TO REGISTER ITEMS //

	// registers an item and places the corresponding DeferredItem in the HashMap by itemId
	public static void registerItem(
		String itemId,
		Supplier<Item> itemSupplier
	){
		DeferredItem<Item> deferredItem = ITEMS.register(itemId,itemSupplier);
		ITEM_MAP.put(itemId, deferredItem);
	}

	public static void registerItem(
		String itemId,
		Supplier<Item> itemSupplier,
		ItemModelMethodArgPair itemModelMethodArgPair,
		String creativeTabId
	){
		DeferredItem<Item> deferredItem = ITEMS.register(itemId,itemSupplier);
		ITEM_MAP.put(itemId, deferredItem);
		assignItemModel(itemId, itemModelMethodArgPair);
		ITEM_MODTAB_MAP.put(ITEM_MAP.get(itemId),creativeTabId);
	}

	public static void registerSimpleItemNoTab(
		String itemId,
		String name
	){
		DeferredItem<Item> deferredItem = ITEMS.register(itemId, ItemSuppliers::simpleItem);
		ITEM_MAP.put(itemId, deferredItem);
		assignItemNames(itemId,name);
		assignItemModel(itemId,ItemModelMethodArgPair.storeSimpleItemArgs(itemId));
	}

	public static void registerItem(
		String itemId,
		String name,
		Supplier<Item> itemSupplier,
		ItemModelMethodArgPair itemModelMethodArgPair,
		String creativeTabId
	){
		DeferredItem<Item> deferredItem = ITEMS.register(itemId,itemSupplier);
		ITEM_MAP.put(itemId, deferredItem);
		assignItemModel(itemId, itemModelMethodArgPair);
		assignItemNames(itemId,name);
		ITEM_MODTAB_MAP.put(ITEM_MAP.get(itemId),creativeTabId);
	}

	public static void registerSimpleItem(
		String itemId,
		String name,
		Supplier<Item> itemSupplier,
		String creativeTabId
	){
		registerItem(
			itemId,
			name,
			itemSupplier,
			ItemModelMethodArgPair.storeSimpleItemArgs(itemId),
			creativeTabId
		);
	}

	public static void registerBlockItem(String blockId){
		registerItem(blockId,()-> ItemSuppliers.createBlockItem(blockId));
	}

	public static void registerBluntingFlintItem(
	){
		String itemId = "blunting_flint";
		DeferredItem<Item> deferredItem = ITEMS.register(itemId,ItemSuppliers::createBluntingFlintItem);
		ITEM_MAP.put(itemId, deferredItem);
		assignItemModel(itemId, ItemModelMethodArgPair.storeSimpleItemArgs(itemId));
		assignItemNames(itemId,"Blunting Flint");
		ITEM_MODTAB_MAP.put(ITEM_MAP.get(itemId),"tailoredtools_tab");
	}

	public static void registerToolItem(
		String toolMaterial,
		String toolTypeName,
		Supplier<Item> itemSupplier
	){
		String itemId = toolMaterial + "_" + toolTypeName;
		registerItem(
			itemId,
			StringUtils.capitalise(toolMaterial) + " " + StringUtils.capitalise(toolTypeName),
			itemSupplier,
			ItemModelMethodArgPair.storeHandHeldItemArgs(itemId),
			"tailoredtools_tab"
		);
	}

	public static void registerBackswordItem(String toolMaterial, Tier toolTier){
		registerToolItem(
			toolMaterial,
			"backsword",
			() -> ItemSuppliers.createBackswordItem(toolTier)
		);
	}

	public static void registerDrillItem(String toolMaterial, Tier toolTier){
		registerToolItem(
			toolMaterial,
			"drill",
			() -> ItemSuppliers.createDrillItem(toolTier)
		);
	}

	public static void registerPaxelItem(String toolMaterial, Tier toolTier){
		registerToolItem(
			toolMaterial,
			"paxel",
			() -> ItemSuppliers.createPaxelItem(toolTier)
		);
	}

	public static void registerMattockItem(String toolMaterial, Tier toolTier){
		registerToolItem(
			toolMaterial,
			"mattock",
			() -> ItemSuppliers.createMattockItem(toolTier)
		);
	}

	public static void registerFellingAxeItem(String toolMaterial, Tier toolTier){
		String itemId = toolMaterial + "_" + "felling_axe";
		registerItem(
			itemId,
			StringUtils.capitalise(toolMaterial) + " Felling Axe",
			() -> ItemSuppliers.createFellingAxeItem(toolTier),
			ItemModelMethodArgPair.storeHandHeldItemArgs(itemId),
			"tailoredtools_tab"
		);
	}

	public static void registerHammerItem(String toolMaterial, Tier toolTier){
		registerToolItem(
			toolMaterial,
			"hammer",
			() -> ItemSuppliers.createHammerItem(toolTier)
		);
	}

	public static void registerSickleItem(String toolMaterial, Tier toolTier){
		registerToolItem(
			toolMaterial,
			"sickle",
			() -> ItemSuppliers.createSickleItem(toolTier)
		);
	}

	public static void registerUneartherItem(String toolMaterial, Tier toolTier){
		registerToolItem(
			toolMaterial,
			"unearther",
			() -> ItemSuppliers.createUneartherItem(toolTier)
		);
	}

	public static void registerHardenedItem(String hardenedMaterial){
		registerSimpleItem(
			"hardened_" + hardenedMaterial,
			"Hardened " + StringUtils.capitalise(hardenedMaterial),
			ItemSuppliers::simpleItem,
			"tailoredtools_tab"
		);
	}

	public static void registerBackswordAllTiers(){
		registerBackswordItem("wooden", Tiers.WOOD);
		registerBackswordItem("stone", Tiers.STONE);
		registerBackswordItem("iron", Tiers.IRON);
		registerBackswordItem("golden", Tiers.GOLD);
		registerBackswordItem("diamond", Tiers.DIAMOND);
		registerBackswordItem("netherite", Tiers.NETHERITE);
	}

	public static void registerMattockAllTiers(){
		registerMattockItem("wooden", Tiers.WOOD);
		registerMattockItem("stone", Tiers.STONE);
		registerMattockItem("iron", Tiers.IRON);
		registerMattockItem("golden", Tiers.GOLD);
		registerMattockItem("diamond", Tiers.DIAMOND);
		registerMattockItem("netherite", Tiers.NETHERITE);
	}

	public static void registerPaxelAllTiers(){
		registerPaxelItem("wooden", Tiers.WOOD);
		registerPaxelItem("stone", Tiers.STONE);
		registerPaxelItem("iron", Tiers.IRON);
		registerPaxelItem("golden", Tiers.GOLD);
		registerPaxelItem("diamond", Tiers.DIAMOND);
		registerPaxelItem("netherite", Tiers.NETHERITE);
	}

	public static void registerDrillAllTiers(){
		registerDrillItem("wooden", Tiers.WOOD);
		registerDrillItem("stone", Tiers.STONE);
		registerDrillItem("iron", Tiers.IRON);
		registerDrillItem("golden", Tiers.GOLD);
		registerDrillItem("diamond", Tiers.DIAMOND);
		registerDrillItem("netherite", Tiers.NETHERITE);
	}

	public static void registerFellingAxeAllTiers(){
		registerFellingAxeItem("wooden", Tiers.WOOD);
		registerFellingAxeItem("stone", Tiers.STONE);
		registerFellingAxeItem("iron", Tiers.IRON);
		registerFellingAxeItem("golden", Tiers.GOLD);
		registerFellingAxeItem("diamond", Tiers.DIAMOND);
		registerFellingAxeItem("netherite", Tiers.NETHERITE);
	}

	public static void registerHammerAllTiers(){
		registerHammerItem("wooden", Tiers.WOOD);
		registerHammerItem("stone", Tiers.STONE);
		registerHammerItem("iron", Tiers.IRON);
		registerHammerItem("golden", Tiers.GOLD);
		registerHammerItem("diamond", Tiers.DIAMOND);
		registerHammerItem("netherite", Tiers.NETHERITE);
	}

//	public static void registerScytheAllTiers(){
//		registerScytheItem("wooden", Tiers.WOOD);
//		registerScytheItem("stone", Tiers.STONE);
//		registerScytheItem("iron", Tiers.IRON);
//		registerScytheItem("golden", Tiers.GOLD);
//		registerScytheItem("diamond", Tiers.DIAMOND);
//		registerScytheItem("netherite", Tiers.NETHERITE);
//	}

	public static void registerSickleAllTiers(){
		registerSickleItem("wooden", Tiers.WOOD);
		registerSickleItem("stone", Tiers.STONE);
		registerSickleItem("iron", Tiers.IRON);
		registerSickleItem("golden", Tiers.GOLD);
		registerSickleItem("diamond", Tiers.DIAMOND);
		registerSickleItem("netherite", Tiers.NETHERITE);
	}

	public static void registerUneartherAllTiers(){
		registerUneartherItem("wooden", Tiers.WOOD);
		registerUneartherItem("stone", Tiers.STONE);
		registerUneartherItem("iron", Tiers.IRON);
		registerUneartherItem("golden", Tiers.GOLD);
		registerUneartherItem("diamond", Tiers.DIAMOND);
		registerUneartherItem("netherite", Tiers.NETHERITE);
	}

	public static void registerAllHardenedItems(){
		registerHardenedItem("wood");
		registerHardenedItem("stone");
		registerHardenedItem("iron");
		registerHardenedItem("gold");
		registerHardenedItem("diamond");
	}

}
