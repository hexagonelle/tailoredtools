package net.hexagonelle.tailoredtools.content.suppliers;

import org.apache.commons.lang3.tuple.Pair;
import net.hexagonelle.tailoredtools.Const;
import net.hexagonelle.tailoredtools.modclasses.items.*;
import net.minecraft.world.item.*;

import static net.hexagonelle.tailoredtools.content.registers.BlockRegistry.BLOCK_MAP;

public class ItemSuppliers {

	// A method that creates a new BlockItem, given some DeferredBlock<Block>
	public static Item createBlockItem(String blockId){
		return new BlockItem(BLOCK_MAP.get(blockId).get(), new Item.Properties());
	}

	private static Item.Properties toolProperties(
		Tier toolTier,
		String toolType
	){
		float attackDamage = Const.attackDamagesList.get(Pair.of(toolTier,toolType));
		float attackSpeed = Const.attackSpeedsList.get(Pair.of(toolTier,toolType));
		return new Item.Properties().attributes(
			AxeItem.createAttributes(
				toolTier,
				attackDamage,
				attackSpeed
			)
		);
	}

	public static Item simpleItem(){
		return new Item(new Item.Properties());
	}

	public static Item createBluntingFlintItem(){
		return new BluntingFlintItem(new Item.Properties());
	}

	public static Item createDrillItem(Tier tier){
		return new DrillItem(tier, toolProperties(tier,"drill"));
	}
	public static Item createBackswordItem(Tier tier){
		return new BackswordItem(tier, toolProperties(tier,"backsword"));
	}
	public static Item createPaxelItem(Tier tier){
		return new PaxelItem(tier, toolProperties(tier,"paxel"));
	}
	public static Item createMattockItem(Tier tier){
		return new MattockItem(tier, toolProperties(tier,"mattock"));
	}
	public static Item createFellingAxeItem(Tier tier){
		return new FellingAxeItem(tier, toolProperties(tier,"felling_axe"));
	}
	public static Item createHammerItem(Tier tier){
		return new HammerItem(tier, toolProperties(tier,"hammer"));
	}
	public static Item createSickleItem(Tier tier){
		return new SickleItem(tier, toolProperties(tier,"sickle"));
	}
	public static Item createUneartherItem(Tier tier){
		return new UneartherItem(tier, toolProperties(tier,"unearther"));
	}
}
