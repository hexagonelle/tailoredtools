package net.hexagonelle.tailoredtools.content;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {

	private static TagKey<Item> createCommonItemTag(String name) {
		return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", name));
	}

	public static final TagKey<Item> WOODS = createCommonItemTag("woods");
	public static final TagKey<Item> TILLABLES = createCommonItemTag("tillables");

}
