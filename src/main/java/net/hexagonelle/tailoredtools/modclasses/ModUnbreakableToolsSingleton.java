package net.hexagonelle.tailoredtools.modclasses;

import java.util.ArrayList;
import java.util.List;

import com.ibm.icu.impl.Pair;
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
		List<? extends String> toolsInList = Config.UNBREAKABLE_TOOLS.get();

		toolsInList.forEach(
			(toolString) -> unbreakableTools.remove(getItem(toolString))
		);
		toolsInList.forEach(
			(toolString) -> unbreakableTools.add(getItem(toolString)));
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
	public boolean isBlacklist(){ return Config.BLACKLIST_UNBREAKABLE.get(); }

	public boolean unbreakableCondition(Item item){
		ModDefaultModifiedToolstSingleton defaultModifiedTools = ModDefaultModifiedToolstSingleton.getInstance();

		boolean blacklistDoesNotContain = isBlacklist() && !contains(item) && defaultModifiedTools.contains(item);
		boolean whitelistContains = !isBlacklist() && contains(item);

		return blacklistDoesNotContain || whitelistContains;
	}

}
