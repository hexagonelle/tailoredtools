package net.hexagonelle.tailoredtools.datagen.providers;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;

import java.util.HashMap;
import java.util.Map;

import static net.hexagonelle.tailoredtools.datagen.providers.ModBlockStateProvider.blockFromId;
import static net.hexagonelle.tailoredtools.datagen.providers.ModItemModelProvider.itemFromId;

public class ModLanguageProvider extends LanguageProvider {
	public ModLanguageProvider(PackOutput output, String locale) {
		super(output, TailoredTools.MODID, locale);
	}

	public static final Map<String, String> blockLangMap = new HashMap<>();
	public static final Map<String, String> itemLangMap = new HashMap<>();
	public static final Map<String, String> creativeTabLangMap = new HashMap<>();

	public static void assignBlockNames(
		String blockId,
		String name
	) {
		blockLangMap.put(blockId, name);
	}

	public static void assignItemNames(
		String itemId,
		String name
	) {
		itemLangMap.put(itemId, name);
	}


	public static void assignCreativeTabNames(
		String creativeTabId,
		String name
	) {
		creativeTabLangMap.put(creativeTabId, name);
	}

	public void blockName(String blockId, String name){
		Block block = blockFromId(blockId);
		addBlock(()->block,name);
	}

	public void itemName(String itemId, String name){
		Item item = itemFromId(itemId);
		addItem(()->item,name);
	}

	public void tabName(String tabId, String name){
		String fullTabId = "creativetab." + TailoredTools.MODID + "." + tabId;
		add(fullTabId, name);
	}

	public void itemTagName(String itemTagId, String name){
		String fullitemTagId = "tag.item.c." + itemTagId;
		add(fullitemTagId,name);
	}

	public void emiRecipeCategoryName(String emiRecipeCategoryId, String name){
		String fullEmiRecipeCategoryId = "emi.category." + TailoredTools.MODID + "." + emiRecipeCategoryId;
		add(fullEmiRecipeCategoryId,name);
	}

	@Override
	protected void addTranslations() {

		itemTagName("woods","Woods");
		itemTagName("tillables","Tillables");
		emiRecipeCategoryName("anvil_crafting","Anvil Crafting");

		for (Map.Entry<String, String> set :
			blockLangMap.entrySet()){
			String blockId = set.getKey();
			String name = set.getValue();
			blockName(blockId, name);
		}

		for (Map.Entry<String, String> set :
			itemLangMap.entrySet()){
			String itemId = set.getKey();
			String name = set.getValue();
			itemName(itemId, name);
		}

		for (Map.Entry<String, String> set :
			creativeTabLangMap.entrySet()){
			String tabId = set.getKey();
			String name = set.getValue();
			tabName(tabId, name);
		}

	}
}
