package net.hexagonelle.tailoredtools.content.suppliers;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.content.registers.CreativeTabRegistry;
import net.hexagonelle.tailoredtools.content.registers.ItemRegistry;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import java.util.Objects;

public class CreativeTabSuppliers {

	public static CreativeModeTab creativeTabSupplierVanillaIcon(
		String tabId,
		String iconItemId
	){
		String fullTabId = "creativetab." + TailoredTools.MODID + "." + tabId;
		return CreativeModeTab.builder()
			.icon(() -> new ItemStack(ItemRegistry.getItem(iconItemId)))
			.title(Component.translatable(fullTabId))
			.displayItems(
				(parameters, output) -> {
					output.accept(ItemRegistry.getItem("carrot"));
					CreativeTabRegistry.ITEM_MODTAB_MAP.forEach(
						(itemRegistryObject, creativeTabKey) -> {
							if (Objects.equals(creativeTabKey, tabId))
								output.accept(itemRegistryObject.get());
						}
					);
				}
			).build();
	}

	public static CreativeModeTab creativeTabSupplierModIcon(
		String tabId,
		String iconItemId
	){
		String fullTabId = "creativetab." + TailoredTools.MODID + "." + tabId;
		return CreativeModeTab.builder()
			.icon(() -> new ItemStack(ItemRegistry.getTailoredToolsItem(iconItemId)))
			.title(Component.translatable(fullTabId))
			.displayItems(
				(parameters, output) -> CreativeTabRegistry.ITEM_MODTAB_MAP.forEach(
					(itemRegistryObject, creativeTabKey) -> {
						if (Objects.equals(creativeTabKey, tabId))
							output.accept(itemRegistryObject.get());
					}
				)
			).build();
	}

}
