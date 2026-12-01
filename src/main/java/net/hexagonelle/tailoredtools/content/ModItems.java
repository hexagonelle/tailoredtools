package net.hexagonelle.tailoredtools.content;

import net.minecraft.world.item.Tiers;

import static net.hexagonelle.tailoredtools.content.registers.ItemRegistry.*;
import static net.hexagonelle.tailoredtools.content.suppliers.ItemSuppliers.*;

public class ModItems {
	public static void init() {

		registerDrillAllTiers();
		registerMattockAllTiers();
		registerPaxelAllTiers();

	}
}
