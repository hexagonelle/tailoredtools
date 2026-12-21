package net.hexagonelle.tailoredtools.datagen;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.datagen.providers.advancements.ModAdvancementProvider;
import net.hexagonelle.tailoredtools.datagen.providers.lang.ModLanguageProvider;
import net.hexagonelle.tailoredtools.datagen.providers.loot.ModLootTableProvider;
import net.hexagonelle.tailoredtools.datagen.providers.tags.ModBlockTagsProvider;
import net.hexagonelle.tailoredtools.datagen.providers.tags.ModItemTagsProvider;
import net.hexagonelle.tailoredtools.datagen.providers.recipes.ModRecipeProvider;
import net.hexagonelle.tailoredtools.datagen.providers.models.ModBlockStateProvider;
import net.hexagonelle.tailoredtools.datagen.providers.models.ModItemModelProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class DataGenerators {

	@SubscribeEvent
	public static void gatherData(GatherDataEvent event){
		DataGenerator generator = event.getGenerator();
		PackOutput packOutput = generator.getPackOutput();
		ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
		CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

		generator.addProvider(
			event.includeClient(),
			new ModBlockStateProvider(packOutput, existingFileHelper)
		);
		generator.addProvider(
			event.includeClient(),
			new ModItemModelProvider(packOutput, existingFileHelper)
		);
		generator.addProvider(
			event.includeClient(),
			new ModLanguageProvider(packOutput, "en_us")
		);
		TagsProvider<Block> blockTags = generator.addProvider(
			event.includeClient(),
			new ModBlockTagsProvider(packOutput, lookupProvider, existingFileHelper)
		);
		generator.addProvider(
			event.includeClient(),
			new ModItemTagsProvider(packOutput, lookupProvider, blockTags.contentsGetter(), existingFileHelper)
		);
		generator.addProvider(
			event.includeServer(),
			new ModRecipeProvider(packOutput,lookupProvider)
		);
		generator.addProvider(
			event.includeServer(),
			ModLootTableProvider.create(packOutput,lookupProvider)
		);
		generator.addProvider(
			event.includeServer(),
			new ModAdvancementProvider(packOutput, lookupProvider,existingFileHelper)
		);

	}

}
