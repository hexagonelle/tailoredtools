package net.hexagonelle.tailoredtools.content;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

import static net.hexagonelle.tailoredtools.content.registers.BlockRegistry.BLOCK_MAP;
import static net.hexagonelle.tailoredtools.content.registers.ItemRegistry.ITEM_MAP;



public class ModBlockLootTables extends BlockLootSubProvider {
	public ModBlockLootTables(
		HolderLookup.Provider registries
	){
		super(Set.of(), FeatureFlags.REGISTRY.allFlags(),registries);
	}

	@Override
	protected void generate() {

	}

	private static Block getModBlock(String blockId){
		return BLOCK_MAP.get(blockId).get();
	}

	private static Item getModItem(String blockId){
		return ITEM_MAP.get(blockId).get();
	}

	@Override
	protected @NotNull Iterable<Block> getKnownBlocks(){
		return BLOCK_MAP.values().stream().map(DeferredBlock<Block>::get)::iterator;
	}
}
