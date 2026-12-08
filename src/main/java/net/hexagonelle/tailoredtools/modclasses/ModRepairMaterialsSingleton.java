package net.hexagonelle.tailoredtools.modclasses;

import com.ibm.icu.impl.Pair;
import net.hexagonelle.tailoredtools.Config;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

public class ModRepairMaterialsSingleton {

	private static ModRepairMaterialsSingleton INSTANCE;
	public static HashMap<Item, Object> repairMaterials = new LinkedHashMap<>();
	
	private static void tryPut(Item item, Object object){
		if(object instanceof Item || object instanceof ItemTags){
			repairMaterials.put(item, object);
		}
	}

	private Item getItem(String itemString){
		ResourceLocation resourceLocation = ResourceLocation.tryParse(itemString);
		return BuiltInRegistries.ITEM.get(resourceLocation);
	}

	private ModRepairMaterialsSingleton(){
		List<Pair<? extends String,? extends String>> repairPairs =
			(List<Pair<? extends String, ? extends String>>) Config.TOOL_MATERIAL_PAIRS.get();
        repairPairs.forEach(
            (repairPair) -> {
                Item toolItem = getItem(repairPair.first);
                Item materialItem = getItem(repairPair.second);
                tryPut(toolItem,materialItem);
            }
        );
	}

	public static ModRepairMaterialsSingleton getInstance(){
		if(INSTANCE == null){
			INSTANCE = new ModRepairMaterialsSingleton();
		}
		return INSTANCE;
	}

	public static boolean contains(Item item){
		return repairMaterials.get(item)!=null;
	}

	public static Item get(Item item){
		return (Item) repairMaterials.get(item);
	}

	public static boolean isBlacklist(){ return Config.BLACKLIST_REPAIR.get(); }
}
