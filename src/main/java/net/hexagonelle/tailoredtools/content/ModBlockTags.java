package net.hexagonelle.tailoredtools.content;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModBlockTags {


	public static final TagKey<Block> MINEABLE_WITH_DRILL = createCommonBlockTag("mineable_with_drill");
	public static final TagKey<Block> MINEABLE_WITH_PAXEL = createCommonBlockTag("mineable_with_paxel");
	public static final TagKey<Block> MINEABLE_WITH_MATTOCK = createCommonBlockTag("mineable_with_mattock");
	public static final TagKey<Block> MINEABLE_WITH_SICKLE = createCommonBlockTag("mineable_with_sickle");

	public static final TagKey<Block> WOODS = createCommonBlockTag("woods");
	public static final TagKey<Block> TILLABLES = createCommonBlockTag("tillables");

	private static TagKey<Block> createCommonBlockTag(String name) {
		return BlockTags.create(ResourceLocation.fromNamespaceAndPath("c", name));
	}

}
