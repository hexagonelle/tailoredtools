package net.hexagonelle.tailoredtools.content.suppliers;

import net.hexagonelle.tailoredtools.modclasses.items.DrillItem;
import net.hexagonelle.tailoredtools.modclasses.items.FellingAxeItem;
import net.hexagonelle.tailoredtools.modclasses.items.MattockItem;
import net.hexagonelle.tailoredtools.modclasses.items.PaxelItem;
import net.minecraft.world.item.*;

import static net.hexagonelle.tailoredtools.content.registers.BlockRegistry.BLOCK_MAP;

public class ItemSuppliers {

	// A method that creates a new BlockItem, given some DeferredBlock<Block>
	public static Item createBlockItem(String blockId){
		return new BlockItem(BLOCK_MAP.get(blockId).get(), new Item.Properties());
	}

	public static Item simpleItem(){
		return new Item(new Item.Properties());
	}

	public static Item createDrillItem(Tier tier){
		return new DrillItem(tier, new Item.Properties());
	}
	public static Item createPaxelItem(Tier tier){ return new PaxelItem(tier, new Item.Properties()); }
	public static Item createMattockItem(Tier tier){ return new MattockItem(tier, new Item.Properties()); }
	public static Item createFellinAxeItem(Tier tier){ return new FellingAxeItem(tier, new Item.Properties()); }
}
