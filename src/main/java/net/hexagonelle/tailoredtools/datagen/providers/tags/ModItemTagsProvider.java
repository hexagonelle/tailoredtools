package net.hexagonelle.tailoredtools.datagen.providers.tags;

import net.hexagonelle.tailoredtools.Const;
import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.content.ModBlockTags;
import net.hexagonelle.tailoredtools.content.ModItemTags;
import net.hexagonelle.tailoredtools.content.registers.ItemRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

import static net.hexagonelle.tailoredtools.content.registers.ItemRegistry.ITEM_MAP;
import static net.hexagonelle.tailoredtools.content.registers.ItemRegistry.getTailoredToolsItem;

public class ModItemTagsProvider extends ItemTagsProvider {

	@Override
	protected void addTags(HolderLookup.@NotNull Provider provider){
		tag(ModItemTags.SHEARS_WITHOUT_ADVANCEMENT).addTag(Tags.Items.TOOLS_SHEAR);
		tag(ModItemTags.SHEARS_WITHOUT_ADVANCEMENT).remove(ItemRegistry.getItem("tailoredtools:wooden_mattock"));

		Const.toolTierPrefixMap.forEach(
			(Tier tier, String tierPrefix) -> {
				tag(ModItemTags.TAILORED_HAMMERS).add(getTailoredToolsItem(tierPrefix + "_hammer"));
			}
		);

		Const.toolTierPrefixMap.forEach(
			(Tier tier, String tierPrefix) -> {
				tag(Tags.Items.TOOLS_SHEAR).add(getTailoredToolsItem(tierPrefix + "_mattock"));
				tag(ItemTags.AXES).add(getTailoredToolsItem(tierPrefix + "_mattock"));
				tag(ItemTags.HOES).add(getTailoredToolsItem(tierPrefix + "_mattock"));

				tag(ItemTags.PICKAXES).add(getTailoredToolsItem(tierPrefix + "_paxel"));
				tag(ItemTags.AXES).add(getTailoredToolsItem(tierPrefix + "_paxel"));
				tag(ItemTags.SHOVELS).add(getTailoredToolsItem(tierPrefix + "_paxel"));

				tag(ItemTags.PICKAXES).add(getTailoredToolsItem(tierPrefix + "_drill"));
				tag(ItemTags.SHOVELS).add(getTailoredToolsItem(tierPrefix + "_drill"));

				tag(ItemTags.PICKAXES).add(getTailoredToolsItem(tierPrefix + "_hammer"));
				tag(ItemTags.SHOVELS).add(getTailoredToolsItem(tierPrefix + "_unearther"));
				tag(ItemTags.AXES).add(getTailoredToolsItem(tierPrefix + "_felling_axe"));
				tag(ItemTags.HOES).add(getTailoredToolsItem(tierPrefix + "_sickle"));

				tag(ModItemTags.TAILORED_HAMMERS).add(getTailoredToolsItem(tierPrefix + "_hammer"));
				tag(ModItemTags.TAILORED_SICKLES).add(getTailoredToolsItem(tierPrefix + "_sickle"));

				tag(ItemTags.SWORDS).add(getTailoredToolsItem(tierPrefix + "_backsword"));
				tag(ItemTags.WEAPON_ENCHANTABLE).add(getTailoredToolsItem(tierPrefix + "_backsword"));
				tag(ItemTags.FIRE_ASPECT_ENCHANTABLE).add(getTailoredToolsItem(tierPrefix + "_backsword"));
				tag(ItemTags.SHARP_WEAPON_ENCHANTABLE).add(getTailoredToolsItem(tierPrefix + "_backsword"));
				tag(ItemTags.DURABILITY_ENCHANTABLE).add(getTailoredToolsItem(tierPrefix + "_backsword"));
			}
		);

		copy(ModBlockTags.WOODS,ModItemTags.WOODS);
		copy(ModBlockTags.TILLABLES,ModItemTags.TILLABLES);
	}

	public ModItemTagsProvider(
		PackOutput packOutput,
		CompletableFuture<HolderLookup.Provider> lookupProvider,
		CompletableFuture<TagsProvider.TagLookup<Block>> blockTags,
		@Nullable ExistingFileHelper existingFileHelper
	){
		super(packOutput, lookupProvider, blockTags, TailoredTools.MODID, existingFileHelper);
	}



	@SafeVarargs
	private void assignTags(TagKey<Item> tagKey, DeferredItem<Item>... itemRegistryObjects){
		Stream.of(itemRegistryObjects).forEach(item -> this.tag(tagKey).add(item.get()));
	}

	private static DeferredItem<Item> getDeferredItem(String itemId){
		return ITEM_MAP.get(itemId);
	}


}
