package net.hexagonelle.tailoredtools.datagen.providers.lang;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;

import java.util.HashMap;
import java.util.Map;

import static net.hexagonelle.tailoredtools.datagen.providers.models.ModBlockStateProvider.blockFromId;
import static net.hexagonelle.tailoredtools.datagen.providers.models.ModItemModelProvider.itemFromId;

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

	public void emiInfoRecipe(String emiInfoRecipeId, String infoText){
		String fullEmiInfoRecipeId = "emi.info." + emiInfoRecipeId;
		add(fullEmiInfoRecipeId,infoText);
	}

	public void advancementTitle(String advancementId, String name){
		String fullAdvancementTitleId = "advancements." + TailoredTools.MODID + "." + advancementId + ".title";
		add(fullAdvancementTitleId,name);
	}

	public void advancementDescription(String advancementId, String name){
		String fullAdvancementDescriptionId = "advancements." + TailoredTools.MODID + "." + advancementId + ".description";
		add(fullAdvancementDescriptionId,name);
	}

	@Override
	protected void addTranslations() {

		itemTagName("woods","Woods");
		itemTagName("tillables","Tillables");
		itemTagName("tailored_hammers", "Tailored Hammers");
		itemTagName("tailored_sickles", "Tailored Sickles");

		emiRecipeCategoryName("anvil_crafting","Anvil Crafting");
		emiRecipeCategoryName("grindstone_crafting","Grindstone Crafting");

		emiInfoRecipe("tailored_gold","All gold tools have been buffed. " +
			"They have slightly more durability than iron, but retain their superior speed!");
		emiInfoRecipe("tailored_backsword","Unlike the doubled-edged vanilla sword, " +
			"backswords have no sweep attack. Perfect if you want to avoid attacking allies or pets!");
		emiInfoRecipe("tailored_paxel","The classic paxel. " +
			"It performs the functions of a pickaxe, an axe, and a shovel all in one!");
		emiInfoRecipe("tailored_mattock","The farmer's friend! " +
			"The tailored paxel is a combination hoe and axe, but can also work as shears - " +
			"collecting cobwebs, shearing sheep, gathering leaves, and more!");

		emiInfoRecipe("tailored_hammer","An AOE pickaxe. " +
			"The hammer breaks stone-type blocks in a 3x3 plane.");
		emiInfoRecipe("tailored_unearther","An AOE shovel. " +
			"The unearther breaks dirt-type blocks in a 3x3 plane. It can also path in a 3x3 area!");
		emiInfoRecipe("tailored_felling_axe","An AOE axe. " +
			"The felling axe will chop down entire trees, including leaves. " +
			"If not used on a tree, it will break wood-type blocks in a 3x3 plane. " +
			"It can also scrape wax, oxidation, and bark in a 3x3 area!");
		emiInfoRecipe("tailored_sickle","An AOE hoe. " +
			"The sickle will clear grass, flowers, leaves, and other foliage in a 3x3 area. " +
			"It can also hoe in a 3x3 area!");
		emiInfoRecipe("tailored_drill","An AOE pickaxe and shovel. " +
			"The drill is the ultimate miner's tool, breaking both stone and dirt-type blocks in a 3x3 area.");

		advancementTitle(
			"wasteful_mattock",
			"How the Mighty Have Fallen"
		);
		advancementDescription(
			"wasteful_mattock",
			"Craft a wooden mattock using a netherite mattock"
		);

		advancementTitle(
			"communism",
			"Communism"
		);
		advancementDescription(
			"communism",
			"Craft a hammer and sickle"
		);

		advancementTitle(
			"tailoredtools_root",
			"Tailored Tools"
		);
		advancementDescription(
			"tailoredtools_root",
			"Simple tools for the modern Minecrafter"
		);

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
