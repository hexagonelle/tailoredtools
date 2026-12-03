package net.hexagonelle.tailoredtools.content;

import net.hexagonelle.tailoredtools.content.registers.CreativeTabRegistry;
import net.hexagonelle.tailoredtools.content.registers.ItemRegistry;
import net.hexagonelle.tailoredtools.content.suppliers.CreativeTabSuppliers;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import java.util.function.Supplier;

import static net.hexagonelle.tailoredtools.content.registers.CreativeTabRegistry.CREATIVETABS;

public class ModCreativeTabs {

	public static void init() {

		CreativeTabRegistry.registerCreativeTabModIcon(
			"tailoredtools_tab",
			"Tailored Tools",
			"iron_paxel"
		);

	}

}
