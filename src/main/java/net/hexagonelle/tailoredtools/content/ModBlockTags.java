package net.hexagonelle.tailoredtools.content;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModBlockTags {


	public static final TagKey<Block> MINEABLE_WITH_DRILL = createCommonBlockTag("mineable_with_drill");

	private static TagKey<Block> createCommonBlockTag(String name) {
		return BlockTags.create(ResourceLocation.fromNamespaceAndPath("common", name));
	}

}
