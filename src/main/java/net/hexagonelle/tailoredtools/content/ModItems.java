package net.hexagonelle.tailoredtools.content;

import net.minecraft.world.item.Tiers;

import static net.hexagonelle.tailoredtools.content.registers.ItemRegistry.*;
import static net.hexagonelle.tailoredtools.content.suppliers.ItemSuppliers.*;

public class ModItems {
	public static void init() {

		registerSimpleItem("iron_drill",
			"Iron Drill",
			() -> createDrillItem(Tiers.IRON),
			"tailoredtools_tab"
		);

	}
}
