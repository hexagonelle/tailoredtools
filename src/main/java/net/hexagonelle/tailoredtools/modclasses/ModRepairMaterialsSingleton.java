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
		List<? extends Pair<? extends String,? extends String>> userToolMaterialPairs = Config.TOOL_MATERIAL_PAIRS.get();

		if (repairablesListType()==Config.LIST_TYPES.REPLACE_WHITELIST) {
			userToolMaterialPairs.forEach(
				(toolMaterialPair) ->
					tryPut(getItem(toolMaterialPair.first),getItem(toolMaterialPair.second))
			);
		} else {
			ModDefaultModifiedToolstSingleton defaultList = ModDefaultModifiedToolstSingleton.getInstance();
			defaultList.getDefaultModifiedTools().forEach(
				(defaultTool) ->
					tryPut(defaultTool, ModDefaultModifiedToolstSingleton.getRepairMaterial(defaultTool))
			);
			if(repairablesListType()==Config.LIST_TYPES.ADD_TO_WHITELIST){
				userToolMaterialPairs.forEach(
					(toolMaterialPair) ->
						tryPut(getItem(toolMaterialPair.first),getItem(toolMaterialPair.second))
				);
			} else if (repairablesListType()==Config.LIST_TYPES.BLACKLIST) {
				userToolMaterialPairs.forEach(
					(toolMaterialPair) ->
					repairMaterials.remove(getItem(toolMaterialPair.first))
				);
			}
		}
	}

	public static ModRepairMaterialsSingleton getInstance(){
		if(INSTANCE == null){
			INSTANCE = new ModRepairMaterialsSingleton();
		}
		return INSTANCE;
	}

	public boolean contains(Item item){
		return repairMaterials.containsKey(item);
	}
	public Config.LIST_TYPES repairablesListType(){ return Config.REPAIR_LIST_TYPE.get(); }

	public boolean repairableCondition(Item item){
		return contains(item);
	}

	public static Item get(Item item){
		return (Item) repairMaterials.get(item);
	}
}
