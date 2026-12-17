package net.hexagonelle.tailoredtools.datagen.providers.tags;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

import static net.hexagonelle.tailoredtools.content.ModBlockTags.*;
import static net.hexagonelle.tailoredtools.content.registers.BlockRegistry.BLOCK_MAP;
import static net.minecraft.tags.BlockTags.*;

public class ModBlockTagsProvider extends BlockTagsProvider {
	@SuppressWarnings("unchecked")
	@Override
	protected void addTags(HolderLookup.@NotNull Provider provider) {

		tag(MINEABLE_WITH_DRILL).addTags(MINEABLE_WITH_PICKAXE,MINEABLE_WITH_SHOVEL);
		tag(MINEABLE_WITH_PAXEL).addTags(MINEABLE_WITH_PICKAXE,MINEABLE_WITH_AXE,MINEABLE_WITH_SHOVEL);

		tag(MINEABLE_WITH_MATTOCK).addTags(MINEABLE_WITH_AXE,MINEABLE_WITH_HOE,WOOL);
		tag(MINEABLE_WITH_MATTOCK).add(Blocks.COBWEB);

		tag(MINEABLE_WITH_SICKLE).addTags(CROPS,LEAVES,FLOWERS,SAPLINGS,WART_BLOCKS,CORAL_PLANTS,CAVE_VINES);
		tag(MINEABLE_WITH_SICKLE).add(
			Blocks.SHORT_GRASS,
			Blocks.TALL_GRASS,
			Blocks.SEAGRASS,
			Blocks.TALL_SEAGRASS,
			Blocks.RED_MUSHROOM,
			Blocks.BROWN_MUSHROOM,
			Blocks.WARPED_FUNGUS,
			Blocks.CRIMSON_FUNGUS,
			Blocks.WARPED_ROOTS,
			Blocks.CRIMSON_ROOTS,
			Blocks.WEEPING_VINES
		);

		tag(Tags.Blocks.NEEDS_GOLD_TOOL).addTag(NEEDS_IRON_TOOL);
		tag(INCORRECT_FOR_GOLD_TOOL).addTag(INCORRECT_FOR_IRON_TOOL).replace();

		tag(WOODS).add(
			Blocks.OAK_WOOD,
			Blocks.SPRUCE_WOOD,
			Blocks.BIRCH_WOOD,
			Blocks.JUNGLE_WOOD,
			Blocks.CHERRY_WOOD,
			Blocks.DARK_OAK_WOOD,
			Blocks.MANGROVE_WOOD,
			Blocks.CRIMSON_HYPHAE,
			Blocks.WARPED_HYPHAE
		);
		tag(WOODS).addOptional(ResourceLocation.parse("applesaplings:apple_wood"));
		tag(WOODS).addOptional(ResourceLocation.parse("applesaplings:orange_wood"));

		tag(WOODS).addOptional(ResourceLocation.parse("minecraft:pale_oak_wood"));
		tag(WOODS).addOptional(ResourceLocation.parse("minecraft:poplar_wood"));

		tag(WOODS).addOptional(ResourceLocation.parse("quark:ancient_wood"));
		tag(WOODS).addOptional(ResourceLocation.parse("quark:azalea_wood"));
		tag(WOODS).addOptional(ResourceLocation.parse("quark:blossom_wood"));

		tag(TILLABLES).add(
			Blocks.DIRT,
			Blocks.GRASS_BLOCK,
			Blocks.DIRT_PATH
		);

	}

	public ModBlockTagsProvider(
		PackOutput output,
		CompletableFuture<HolderLookup.Provider> lookupProvider,
		@Nullable ExistingFileHelper existingFileHelper
	){
		super(output, lookupProvider, TailoredTools.MODID, existingFileHelper);
	}

	@SafeVarargs
	private void assignTags(TagKey<Block> tagKey, DeferredBlock<Block>... blockRegistryObjects){
		Stream.of(blockRegistryObjects).forEach(block -> this.tag(tagKey).add(block.get()));
	}

	private static DeferredBlock<Block> getDeferredBlock(String blockId){
		return BLOCK_MAP.get(blockId);
	}


}
