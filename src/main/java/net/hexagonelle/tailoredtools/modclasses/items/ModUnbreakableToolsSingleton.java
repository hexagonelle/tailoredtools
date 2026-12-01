package net.hexagonelle.tailoredtools.modclasses.items;

import java.util.ArrayList;
import java.util.List;

import net.hexagonelle.tailoredtools.Config;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public final class ModUnbreakableToolsSingleton {

	private static ModUnbreakableToolsSingleton INSTANCE;
	public static ArrayList<Item> unbreakableTools = new ArrayList<>();

	private Item getItem(String itemString){
		ResourceLocation resourceLocation = ResourceLocation.tryParse(itemString);
		return BuiltInRegistries.ITEM.get(resourceLocation);
	}

	private ModUnbreakableToolsSingleton(){

		Boolean isBlacklist = Config.BLACKLIST_TOOLS.get();
		List<? extends String> toolsInList = Config.ITEM_STRINGS.get();

		if(isBlacklist){
			// Add wooden tools to unbreakable list
			unbreakableTools.add(Items.WOODEN_AXE);
			unbreakableTools.add(Items.WOODEN_SHOVEL);
			unbreakableTools.add(Items.WOODEN_PICKAXE);
			unbreakableTools.add(Items.WOODEN_SWORD);
			unbreakableTools.add(Items.WOODEN_HOE);

			// Add stone tools to unbreakable list
			unbreakableTools.add(Items.STONE_AXE);
			unbreakableTools.add(Items.STONE_SHOVEL);
			unbreakableTools.add(Items.STONE_PICKAXE);
			unbreakableTools.add(Items.STONE_SWORD);
			unbreakableTools.add(Items.STONE_HOE);

			// Add iron tools to unbreakable list
			unbreakableTools.add(Items.IRON_AXE);
			unbreakableTools.add(Items.IRON_SHOVEL);
			unbreakableTools.add(Items.IRON_PICKAXE);
			unbreakableTools.add(Items.IRON_SWORD);
			unbreakableTools.add(Items.IRON_HOE);

			// Add iron tools to unbreakable list
			unbreakableTools.add(Items.GOLDEN_AXE);
			unbreakableTools.add(Items.GOLDEN_SHOVEL);
			unbreakableTools.add(Items.GOLDEN_PICKAXE);
			unbreakableTools.add(Items.GOLDEN_SWORD);
			unbreakableTools.add(Items.GOLDEN_HOE);

			// Add diamond tools to unbreakable list
			unbreakableTools.add(Items.DIAMOND_AXE);
			unbreakableTools.add(Items.DIAMOND_SHOVEL);
			unbreakableTools.add(Items.DIAMOND_PICKAXE);
			unbreakableTools.add(Items.DIAMOND_SWORD);
			unbreakableTools.add(Items.DIAMOND_HOE);

			// Add netherite tools to unbreakable list
			unbreakableTools.add(Items.NETHERITE_AXE);
			unbreakableTools.add(Items.NETHERITE_SHOVEL);
			unbreakableTools.add(Items.NETHERITE_PICKAXE);
			unbreakableTools.add(Items.NETHERITE_SWORD);
			unbreakableTools.add(Items.NETHERITE_HOE);

			// Add shield to unbreakable list
			unbreakableTools.add(Items.SHIELD);

			// Add bows & crossbows to unbreakable list
			unbreakableTools.add(Items.BOW);
			unbreakableTools.add(Items.CROSSBOW);

			// Add shears, flint & steel, trident, & mace to unbreakable list
			unbreakableTools.add(Items.SHEARS);
			unbreakableTools.add(Items.FLINT_AND_STEEL);
			unbreakableTools.add(Items.TRIDENT);
			unbreakableTools.add(Items.MACE);

			toolsInList.forEach(
				(toolString) -> unbreakableTools.remove(getItem(toolString))
			);
		} else {
			toolsInList.forEach(
				(toolString) -> unbreakableTools.add(getItem(toolString)));
		}
	}

	public static ModUnbreakableToolsSingleton getInstance(){
		if(INSTANCE == null){
			INSTANCE = new ModUnbreakableToolsSingleton();
		}
		return INSTANCE;
	}

	public static Boolean contains(Item item){
		return unbreakableTools.contains(item);
	}

}
