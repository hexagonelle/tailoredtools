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
	public static final TagKey<Item> SHEARS_WITHOUT_ADVANCEMENT = createCommonItemTag("shears_without_advancement");
	public static final TagKey<Item> TAILORED_HAMMERS = createCommonItemTag("tailored_hammers");
	public static final TagKey<Item> TAILORED_SICKLES = createCommonItemTag("tailored_sickles");

}
