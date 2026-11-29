package net.hexagonelle.tailoredtools.modclasses.events;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class DurabilityEventHandler {

    private static final Logger LOGGER = TailoredTools.LOGGER;
    private static final Map<String,Integer> durabilityMap = new HashMap<>();
    private static final List<String> toolTypes = List.of(
        "pickaxe",
        "axe",
        "sword",
        "shovel",
        "hoe"
    );

    @SubscribeEvent
    public static void onLoadComplete(FMLLoadCompleteEvent event){
        applyDurabilityOverrides();
    }

    private static Item getVanillaItem(String itemId){
        return BuiltInRegistries
            .ITEM
            .get(ResourceLocation.parse(itemId));
    }

    private static Map<String,Integer> getDurabilityMap(){
        toolTypes.forEach(
            (toolType) -> {
                String tool = "golden_" + toolType;
                durabilityMap.put(tool,300);
            }
        );
        return durabilityMap;
    }

    private static void applyDurabilityOverrides(){
        Field componentField = getComponentsField();

        Map<String,Integer> toolDurabilityMap = getDurabilityMap();

        for(Map.Entry<String, Integer> entry : toolDurabilityMap.entrySet()){
            String itemId = entry.getKey();
            int durability = entry.getValue();

            Item item = getVanillaItem(itemId);
            try {
                DataComponentMap original = (DataComponentMap) componentField.get(item);
                DataComponentMap patched = DataComponentMap.builder()
                    .addAll(original)
                    .set(DataComponents.MAX_DAMAGE,300)
                    .build();

                componentField.set(item,patched);
            } catch (Exception error){
                LOGGER.error("Failed to patch");
            }
        }
    }

    private static Field getComponentsField(){
        try{
            Field field = Item.class.getDeclaredField("components");
            field.setAccessible(true);
            return field;
        } catch (NoSuchFieldException error){
            return null;
        }
    }

}
