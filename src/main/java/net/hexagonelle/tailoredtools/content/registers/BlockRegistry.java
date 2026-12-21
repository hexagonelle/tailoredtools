package net.hexagonelle.tailoredtools.content.registers;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.content.ModBlocks;
import net.hexagonelle.tailoredtools.datagen.util.BlockStateMethodArgPair;
import net.hexagonelle.tailoredtools.datagen.util.ItemModelMethodArgPair;
import net.hexagonelle.tailoredtools.content.suppliers.BlockSuppliers;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Supplier;

import static net.hexagonelle.tailoredtools.content.suppliers.BlockSuppliers.*;
import static net.hexagonelle.tailoredtools.content.registers.CreativeTabRegistry.*;
import static net.hexagonelle.tailoredtools.datagen.providers.lang.ModLanguageProvider.assignBlockNames;
import static net.hexagonelle.tailoredtools.datagen.providers.models.ModBlockStateProvider.*;
import static net.hexagonelle.tailoredtools.datagen.providers.models.ModItemModelProvider.assignItemModel;
import static net.hexagonelle.tailoredtools.content.registers.ItemRegistry.*;

public class BlockRegistry {

	// CREATE BLOCK REGISTRY //

	// Creates the register that holds the blocks
	public static final DeferredRegister.Blocks BLOCKS =
		DeferredRegister.createBlocks(TailoredTools.MODID);

	// A method that will register the DeferredRegister<Block> to the mod event bus
	public static void register(IEventBus eventBus) {
		BLOCKS.register(eventBus);
	}

	// Creates a hashmap so that we can refer to a RegistryObject by a string
	public static final HashMap<String, DeferredBlock<Block>> BLOCK_MAP = new LinkedHashMap<>();

	// Create a list of blocks that are valid as a mod sign block entity:
	public static final List<String> MOD_SIGN_BLOCKS = new ArrayList<>();

	// Create a list of blocks that are valid as a mod hanging sign block entity:
	public static final List<String> MOD_HANGING_SIGN_BLOCKS = new ArrayList<>();

	// This method will register all the blocks listed in ModBlocks
	static {
		ModBlocks.init();
	}

	// METHODS TO REGISTER BLOCKS //

	// registers a block and places the corresponding DeferredBlock in the HashMap by blockId
	public static void registerBlock(
		String blockId,
		Supplier<Block> blockSupplier
	) {
		DeferredBlock<Block> deferredBlock = BLOCKS.register(blockId, blockSupplier);
		BLOCK_MAP.put(blockId, deferredBlock);
	}

	public static void registerBlock(
		String blockId,
		Supplier<Block> blockSupplier,
		BlockStateMethodArgPair methodArgPair
	) {
		assignBlockstate(blockId, methodArgPair);
		registerBlock(blockId, blockSupplier);
	}

	public static void registerBlock(
		String blockId,
		String name,
		Supplier<Block> blockSupplier
	) {
		assignBlockNames(blockId,name);
		registerBlock(blockId, blockSupplier);
	}

	public static void registerBlockWithItem(
		String blockId,
		Supplier<Block> blockSupplier
	) {
		registerBlock(blockId, blockSupplier);
		registerBlockItem(blockId);
	}

	public static void registerBlockWithItem(
		String blockId,
		Supplier<Block> blockSupplier,
		BlockStateMethodArgPair methodArgPair
	) {
		registerBlock(blockId, blockSupplier);
		registerBlockItem(blockId);
		assignBlockstate(blockId, methodArgPair);
	}

	public static void registerBlockWithItem(
		String blockId,
		String name,
		Supplier<Block> blockSupplier,
		BlockStateMethodArgPair methodArgPair
	) {
		registerBlock(blockId, blockSupplier);
		assignBlockNames(blockId,name);
		registerBlockItem(blockId);
		assignBlockstate(blockId, methodArgPair);
	}

	public static void registerBlockWithItem(
		String blockId,
		String name,
		Supplier<Block> blockSupplier,
		BlockStateMethodArgPair methodArgPair,
		String creativeTabKey
	) {
		registerBlock(blockId, blockSupplier);
		registerBlockItem(blockId);
		assignBlockNames(blockId,name);
		assignBlockstate(blockId, methodArgPair);
		ITEM_MODTAB_MAP.put(ITEM_MAP.get(blockId),creativeTabKey);
	}

	public static void registerBlockWithItem(
		String blockId,
		String name,
		Supplier<Block> blockSupplier,
		BlockStateMethodArgPair blockStateMethodArgPair,
		ItemModelMethodArgPair itemModelMethodArgPair,
		String creativeTabKey
	) {
		registerBlock(blockId, blockSupplier);
		registerBlockItem(blockId);
		assignBlockNames(blockId,name);
		assignBlockstate(blockId, blockStateMethodArgPair);
		assignItemModel(blockId, itemModelMethodArgPair);
		ITEM_MODTAB_MAP.put(ITEM_MAP.get(blockId),creativeTabKey);
	}

	// SPECIFIC BLOCK METHODS

	public static void registerSaplingBlock(
		String woodTypeId,
		String woodTypeName,
		TreeGrower treeGrower,
		String creativeTabId
	){
		registerBlockWithItem(
			woodTypeId + "_sapling",
			woodTypeName + " Sapling",
			() -> createSapling(treeGrower),
			BlockStateMethodArgPair.storeSaplingBlockArgs(woodTypeId),
			ItemModelMethodArgPair.storeSaplingItemArgs(woodTypeId),
			creativeTabId

		);
	}

	public static void registerStrippedLogBlock(
		String woodTypeId,
		String woodTypeName,
		String creativeTabId
	){

		registerBlockWithItem(
			"stripped_" + woodTypeId + "_log",
			"Stripped " + woodTypeName + " Log",
			BlockSuppliers::createStrippedLogBlock,
			BlockStateMethodArgPair.storeStrippedLogBlockArgs(woodTypeId),
			creativeTabId
		);
	}

	public static void registerStrippedWoodBlock(
		String woodTypeId,
		String woodTypeName,
		String creativeTabId
	){

		registerBlockWithItem(
			"stripped_" + woodTypeId + "_wood",
			"Stripped " + woodTypeName + " Wood",
			BlockSuppliers::createStrippedWoodBlock,
			BlockStateMethodArgPair.storeStrippedWoodBlockArgs(woodTypeId),
			creativeTabId
		);
	}

	public static void registerLogBlock(
		String woodTypeId,
		String woodTypeName,
		String creativeTabId
	){

		registerBlockWithItem(
			woodTypeId + "_log",
			woodTypeName + " Log",
			BlockSuppliers::createLogBlock,
			BlockStateMethodArgPair.storeLogBlockArgs(woodTypeId),
			creativeTabId
		);
	}

	public static void registerWoodBlock(
		String woodTypeId,
		String woodTypeName,
		String creativeTabId
	){

		registerBlockWithItem(
			woodTypeId + "_wood",
			woodTypeName + " Wood",
			BlockSuppliers::createWoodBlock,
			BlockStateMethodArgPair.storeWoodBlockArgs(woodTypeId),
			creativeTabId
		);
	}

	public static void registerPlanksBlock(
		String woodTypeId,
		String woodTypeName,
		String creativeTabId
	){

		registerBlockWithItem(
			woodTypeId + "_planks",
			woodTypeName + " Planks",
			BlockSuppliers::createPlanks,
			BlockStateMethodArgPair.storePlanksBlockArgs(woodTypeId),
			creativeTabId
		);
	}

	public static void registerLeavesBlock(
		String woodTypeId,
		String woodTypeName,
		String creativeTabId
	){

		registerBlockWithItem(
			woodTypeId + "_leaves",
			woodTypeName + " Leaves",
			BlockSuppliers::createLeaves,
			BlockStateMethodArgPair.storeLeavesBlockArgs(woodTypeId),
			creativeTabId
		);
	}

	public static void registerWoodStairsBlock(
		String woodTypeId,
		String woodTypeName,
		String creativeTabId
	){

		registerBlockWithItem(
			woodTypeId + "_stairs",
			woodTypeName + " Stairs",
			() -> createWoodStairBlock(woodTypeId + "_planks"),
			BlockStateMethodArgPair.storeWoodStairsBlockArgs(woodTypeId),
			ItemModelMethodArgPair.storeWoodStairsItemArgs(woodTypeId),
			creativeTabId
		);
	}

	public static void registerWoodSlabBlock(
		String woodTypeId,
		String woodTypeName,
		String creativeTabId
	){

		registerBlockWithItem(
			woodTypeId + "_slab",
			woodTypeName + " Slab",
			BlockSuppliers::createWoodSlabBlock,
			BlockStateMethodArgPair.storeWoodSlabBlockArgs(woodTypeId),
			ItemModelMethodArgPair.storeWoodSlabItemArgs(woodTypeId),
			creativeTabId
		);
	}

	public static void registerWoodFenceBlock(
		String woodTypeId,
		String woodTypeName,
		String creativeTabId
	){

		registerBlockWithItem(
			woodTypeId + "_fence",
			woodTypeName + " Fence",
			BlockSuppliers::createWoodFenceBlock,
			BlockStateMethodArgPair.storeWoodFenceBlockArgs(woodTypeId),
			ItemModelMethodArgPair.storeWoodFenceItemArgs(woodTypeId),
			creativeTabId
		);
	}

	public static void registerWoodFenceGateBlock(
		String woodTypeId,
		String woodTypeName,
		String creativeTabId
	){

		registerBlockWithItem(
			woodTypeId + "_fence_gate",
			woodTypeName + " Fence Gate",
			BlockSuppliers::createWoodFenceGateBlock,
			BlockStateMethodArgPair.storeWoodFenceGateBlockArgs(woodTypeId),
			ItemModelMethodArgPair.storeWoodFenceGateItemArgs(woodTypeId),
			creativeTabId
		);
	}

	public static void registerWoodDoorBlock(
		String woodTypeId,
		String woodTypeName,
		String creativeTabId
	){

		registerBlockWithItem(
			woodTypeId + "_door",
			woodTypeName + " Door",
			BlockSuppliers::createWoodDoorBlock,
			BlockStateMethodArgPair.storeWoodDoorBlockArgs(woodTypeId),
			ItemModelMethodArgPair.storeWoodDoorItemArgs(woodTypeId),
			creativeTabId
		);
	}

	public static void registerWoodTrapdoorBlock(
		String woodTypeId,
		String woodTypeName,
		String creativeTabId
	){

		registerBlockWithItem(
			woodTypeId + "_trapdoor",
			woodTypeName + " Trapdoor",
			BlockSuppliers::createWoodTrapDoorBlock,
			BlockStateMethodArgPair.storeWoodTrapdoorBlockArgs(woodTypeId),
			ItemModelMethodArgPair.storeWoodTrapdoorItemArgs(woodTypeId),
			creativeTabId
		);
	}

	public static void registerWoodButtonBlock(
		String woodTypeId,
		String woodTypeName,
		String creativeTabId
	){

		registerBlockWithItem(
			woodTypeId + "_button",
			woodTypeName + " Button",
			BlockSuppliers::createWoodButton,
			BlockStateMethodArgPair.storeWoodButtonArgs(woodTypeId),
			ItemModelMethodArgPair.storeWoodButtonArgs(woodTypeId),
			creativeTabId
		);
	}

	public static void registerWoodPressurePlateBlock(
		String woodTypeId,
		String woodTypeName,
		String creativeTabId
	){

		registerBlockWithItem(
			woodTypeId + "_pressure_plate",
			woodTypeName + " Pressure Plate",
			BlockSuppliers::createWoodPressurePlate,
			BlockStateMethodArgPair.storeWoodPressurePlateArgs(woodTypeId),
			ItemModelMethodArgPair.storeWoodPressurePlateArgs(woodTypeId),
			creativeTabId
		);
	}

}
