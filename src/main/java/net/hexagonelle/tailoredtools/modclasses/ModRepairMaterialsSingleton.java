package net.hexagonelle.tailoredtools.modclasses;

import com.ibm.icu.impl.Pair;
import net.hexagonelle.tailoredtools.Config;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

public class ModRepairMaterialsSingleton {

//	private static ModRepairMaterialsSingleton INSTANCE;
//	public static HashMap<Item, Ingredient> repairMaterials = new LinkedHashMap<>();
//
//	private static void tryPut(Item item, Object object){
//		if(object instanceof Item repairItem){
//			repairMaterials.put(item, Ingredient.of(repairItem));
//		} else if(object instanceof TagKey<?> repairItemTagKey) {
//			TagKey<Item> repairItemTagKeyItem = (TagKey<Item>) repairItemTagKey;
//		    repairMaterials.put(item, Ingredient.of(repairItemTagKeyItem));
//		}
//	}
//
//	private Item getItem(String itemString){
//		ResourceLocation resourceLocation = ResourceLocation.tryParse(itemString);
//		return BuiltInRegistries.ITEM.get(resourceLocation);
//	}
//
//	private ModRepairMaterialsSingleton(){
//		List<? extends Pair<? extends String,? extends String>> userToolMaterialPairs = Config.TOOL_MATERIAL_PAIRS.get();
//
//		if (repairablesListType()==Config.LIST_TYPES.REPLACE_WHITELIST) {
//			userToolMaterialPairs.forEach(
//				(toolMaterialPair) ->
//					tryPut(getItem(toolMaterialPair.first),getItem(toolMaterialPair.second))
//			);
//		} else {
//			ModDefaultModifiedToolsSingleton defaultList = ModDefaultModifiedToolsSingleton.getInstance();
//			defaultList.getDefaultModifiedTools().forEach(
//				(defaultTool) ->
//					tryPut(defaultTool, ModDefaultModifiedToolsSingleton.getRepairMaterial(defaultTool))
//			);
//			if(repairablesListType()==Config.LIST_TYPES.ADD_TO_WHITELIST){
//				userToolMaterialPairs.forEach(
//					(toolMaterialPair) ->
//						tryPut(getItem(toolMaterialPair.first),getItem(toolMaterialPair.second))
//				);
//			} else if (repairablesListType()==Config.LIST_TYPES.BLACKLIST) {
//				userToolMaterialPairs.forEach(
//					(toolMaterialPair) ->
//					repairMaterials.remove(getItem(toolMaterialPair.first))
//				);
//			}
//		}
//	}
//
//	public static ModRepairMaterialsSingleton getInstance(){
//		if(INSTANCE == null){
//			INSTANCE = new ModRepairMaterialsSingleton();
//		}
//		return INSTANCE;
//	}
//
//	public boolean contains(Item item){
//		return repairMaterials.containsKey(item);
//	}
//	public Config.LIST_TYPES repairablesListType(){ return Config.REPAIR_LIST_TYPE.get(); }
//
//	public HashMap<Item, Ingredient> getRepairableTools(){ return repairMaterials; }
//
//	public Ingredient get(Item item){
//		return repairMaterials.get(item);
//	}
}
