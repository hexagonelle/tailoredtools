package net.hexagonelle.tailoredtools.content.suppliers;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.content.registers.CreativeTabRegistry;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import java.util.Objects;
import static net.minecraft.world.item.Items.APPLE;

public class CreativeTabSuppliers {

	public static CreativeModeTab createCreativeTab(
		String tabId,
		String iconItemId
	){
		String fullTabId = "creativetab." + TailoredTools.MODID + "." + tabId;
		return CreativeModeTab.builder()
			.icon(() -> new ItemStack(APPLE))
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
