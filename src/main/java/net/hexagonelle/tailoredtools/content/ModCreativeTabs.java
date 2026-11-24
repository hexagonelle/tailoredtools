package net.hexagonelle.tailoredtools.content;

import net.hexagonelle.tailoredtools.content.registers.CreativeTabRegistry;
import net.hexagonelle.tailoredtools.content.suppliers.CreativeTabSuppliers;

public class ModCreativeTabs {

	public static void init() {

		CreativeTabRegistry.registerCreativeTab(
			"tailoredtools_tab",
			"Tailored Tools",
			() -> CreativeTabSuppliers.createCreativeTab(
				"tailoredtools_tab",
				"apple_sapling"
			)
		);

	}

}
