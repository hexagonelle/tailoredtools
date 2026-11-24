package net.hexagonelle.tailoredtools.content;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

import static net.hexagonelle.tailoredtools.content.registers.ItemRegistry.ITEM_MAP;

public class ModItemTagsProvider extends ItemTagsProvider {

	@Override
	protected void addTags(HolderLookup.@NotNull Provider provider){
	}

	public ModItemTagsProvider(
		PackOutput packOutput,
		CompletableFuture<HolderLookup.Provider> lookupProvider,
		CompletableFuture<TagsProvider.TagLookup<Block>> blockTags,
		@Nullable ExistingFileHelper existingFileHelper
	){
		super(packOutput, lookupProvider, blockTags, TailoredTools.MODID, existingFileHelper);
	}


	private static DeferredItem<Item> getDeferredItem(String itemId){
		return ITEM_MAP.get(itemId);
	}


}
