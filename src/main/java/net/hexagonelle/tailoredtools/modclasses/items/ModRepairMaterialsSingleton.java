package net.hexagonelle.tailoredtools.modclasses.items;

import com.ibm.icu.impl.Pair;
import net.hexagonelle.tailoredtools.Config;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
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

		Boolean isBlacklist = Config.BLACKLIST_REPAIR.get();
		List<Pair<? extends String,? extends String>> repairPairs =
			(List<Pair<? extends String, ? extends String>>) Config.TOOL_MATERIAL_PAIRS.get();

		if(isBlacklist){
			// Add wooden tools' repair materials
			tryPut(Items.WOODEN_AXE,ItemTags.PLANKS);
			tryPut(Items.WOODEN_SHOVEL,ItemTags.PLANKS);
			tryPut(Items.WOODEN_PICKAXE,ItemTags.PLANKS);
			tryPut(Items.WOODEN_SWORD,ItemTags.PLANKS);
			tryPut(Items.WOODEN_HOE,ItemTags.PLANKS);

			// Add stone tools' repair materials
			tryPut(Items.STONE_AXE,ItemTags.STONE_TOOL_MATERIALS);
			tryPut(Items.STONE_SHOVEL,ItemTags.STONE_TOOL_MATERIALS);
			tryPut(Items.STONE_PICKAXE,ItemTags.STONE_TOOL_MATERIALS);
			tryPut(Items.STONE_SWORD,ItemTags.STONE_TOOL_MATERIALS);
			tryPut(Items.STONE_HOE,ItemTags.STONE_TOOL_MATERIALS);

			// Add iron tools' repair materials
			tryPut(Items.IRON_AXE,Items.IRON_INGOT);
			tryPut(Items.IRON_SHOVEL,Items.IRON_INGOT);
			tryPut(Items.IRON_PICKAXE,Items.IRON_INGOT);
			tryPut(Items.IRON_SWORD,Items.IRON_INGOT);
			tryPut(Items.IRON_HOE,Items.IRON_INGOT);

			// Add gold tools' repair materials
			tryPut(Items.GOLDEN_AXE,Items.IRON_INGOT);
			tryPut(Items.GOLDEN_SHOVEL,Items.IRON_INGOT);
			tryPut(Items.GOLDEN_PICKAXE,Items.IRON_INGOT);
			tryPut(Items.GOLDEN_SWORD,Items.IRON_INGOT);
			tryPut(Items.GOLDEN_HOE,Items.IRON_INGOT);

			// Add diamond tools' repair materials
			tryPut(Items.DIAMOND_AXE,Items.DIAMOND);
			tryPut(Items.DIAMOND_SHOVEL,Items.DIAMOND);
			tryPut(Items.DIAMOND_PICKAXE,Items.DIAMOND);
			tryPut(Items.DIAMOND_SWORD,Items.DIAMOND);
			tryPut(Items.DIAMOND_HOE,Items.DIAMOND);

			// Add netherite tools' repair materials
			tryPut(Items.NETHERITE_AXE,Items.NETHERITE_SCRAP);
			tryPut(Items.NETHERITE_SHOVEL,Items.NETHERITE_SCRAP);
			tryPut(Items.NETHERITE_PICKAXE,Items.NETHERITE_SCRAP);
			tryPut(Items.NETHERITE_SWORD,Items.NETHERITE_SCRAP);
			tryPut(Items.NETHERITE_HOE,Items.NETHERITE_SCRAP);

			// Add shield' repair materials
			tryPut(Items.SHIELD,ItemTags.STONE_TOOL_MATERIALS);


			repairPairs.forEach(
				(repairPair) -> {
					Item toolItem = getItem(repairPair.first);
					repairMaterials.remove(toolItem);
				}
			);
		} else {
			repairPairs.forEach(
				(repairPair) -> {
					Item toolItem = getItem(repairPair.first);
					Item materialItem = getItem(repairPair.second);
					tryPut(toolItem,materialItem);
				}
			);
		}
	}

	public static ModRepairMaterialsSingleton getInstance(){
		if(INSTANCE == null){
			INSTANCE = new ModRepairMaterialsSingleton();
		}
		return INSTANCE;
	}

	public static Boolean contains(Item item){
		return repairMaterials.get(item)!=null;
	}

	public static Item get(Item item){
		return (Item) repairMaterials.get(item);
	}
}
