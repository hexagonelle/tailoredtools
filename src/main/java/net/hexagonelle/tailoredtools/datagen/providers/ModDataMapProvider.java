package net.hexagonelle.tailoredtools.datagen.providers;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

import static net.hexagonelle.tailoredtools.content.registers.BlockRegistry.BLOCK_MAP;

public class ModDataMapProvider extends DataMapProvider {
	public ModDataMapProvider(
		PackOutput packOutput,
		CompletableFuture<HolderLookup.Provider> lookupProvider
	){
		super(packOutput, lookupProvider);
	}

	public static DeferredBlock<Block> getModBlock(String blockId){
		return BLOCK_MAP.get(blockId);
	}


	@Override
	protected void gather(HolderLookup.@NotNull Provider lookupProvider){
	}

}
