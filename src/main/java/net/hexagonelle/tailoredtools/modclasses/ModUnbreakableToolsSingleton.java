package net.hexagonelle.tailoredtools.modclasses;

import java.util.ArrayList;
import java.util.List;

import net.hexagonelle.tailoredtools.Config;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public final class ModUnbreakableToolsSingleton {

	private static ModUnbreakableToolsSingleton INSTANCE;
	public static ArrayList<Item> unbreakableTools = new ArrayList<>();

	private Item getItem(String itemString){
		ResourceLocation resourceLocation = ResourceLocation.tryParse(itemString);
		return BuiltInRegistries.ITEM.get(resourceLocation);
	}

	private ModUnbreakableToolsSingleton(){
		List<? extends String> toolsInList;
		toolsInList = Config.UNBREAKABLE_TOOLS.get();

		if (unbreakablesListType().equals("replace_whitelist")) {
			toolsInList.forEach(
				(toolString) -> unbreakableTools.add(getItem(toolString))
			);
		} else {
			ModDefaultModifiedToolsSingleton defaultList = ModDefaultModifiedToolsSingleton.getInstance();
			unbreakableTools.addAll(defaultList.getDefaultModifiedTools());
			if(unbreakablesListType().equals("add_to_whitelist")){
				toolsInList.forEach(
					(toolString) -> unbreakableTools.add(getItem(toolString))
				);
			} else if (unbreakablesListType().equals("blacklist")) {
				toolsInList.forEach(
					(toolString) -> unbreakableTools.remove(getItem(toolString))
				);
			}
		}
	}

	public static ModUnbreakableToolsSingleton getInstance(){
		if(INSTANCE == null){
			INSTANCE = new ModUnbreakableToolsSingleton();
		}
		return INSTANCE;
	}

	public boolean contains(Item item){
		return unbreakableTools.contains(item);
	}
	public String unbreakablesListType(){ return Config.UNBREAKABLE_LIST_TYPE.get(); }

	public boolean unbreakableCondition(Item item){
		return contains(item);
	}

}
