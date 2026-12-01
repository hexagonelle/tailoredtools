package net.hexagonelle.tailoredtools.modclasses.events;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.slf4j.Logger;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class DurabilityEventHandler {

    private static final Logger LOGGER = TailoredTools.LOGGER;
    private static final Map<String,Integer> durabilityMap = new HashMap<>();
    private static final Map<String,Float> attackDamageMap = new HashMap<>();
    private static final Map<String,Float> attackSpeedMap = new HashMap<>();
    private static final List<String> toolTypes = List.of(
        "pickaxe",
        "axe",
        "sword",
        "shovel",
        "hoe"
    );
    private static final List<Float> toolDamage = List.of(
        4.0F,
        8.0F,
        6.0F,
        4.5F,
        0.0F
    );
    private static final List<Float> toolSpeed = List.of(
        -2.8F,
        -3.0F,
        -2.4F,
        -3.0F,
        -1.0F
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

    private static Map<String,Float> getAttackDamageMap(){
        for(int i=0;i<toolTypes.size();i++){
            String tool = "golden_" + toolTypes.get(i);
            float attackDamage = toolDamage.get(i);
            attackDamageMap.put(tool,attackDamage);
        }
        return attackDamageMap;
    }

    private static Map<String,Float> getAttackSpeedMap(){
        for(int i=0;i<toolTypes.size();i++){
            String tool = "golden_" + toolTypes.get(i);
            float attackSpeed = toolSpeed.get(i);
            attackSpeedMap.put(tool,attackSpeed);
        }
        return attackSpeedMap;
    }

    private static void applyDurabilityOverrides(){
        Field componentField = getComponentsField();

        Map<String,Integer> toolDurabilityMap = getDurabilityMap();
        Map<String,Float> attackDamageMap = getAttackDamageMap();
        Map<String,Float> attackSpeedMap = getAttackSpeedMap();

        for(Map.Entry<String, Integer> entry : toolDurabilityMap.entrySet()){
            String itemId = entry.getKey();
            int durability = entry.getValue();

            float attackDamage = attackDamageMap.get(itemId);
            float attackSpeed = attackSpeedMap.get(itemId);

            Item item = getVanillaItem(itemId);
            try {
                DataComponentMap original = (DataComponentMap) componentField.get(item);
                if(item instanceof PickaxeItem) {
                    DataComponentMap patched = DataComponentMap.builder()
                        .addAll(original)
                        .set(DataComponents.MAX_DAMAGE, durability)
                        .set(
                            DataComponents.ATTRIBUTE_MODIFIERS,
                            PickaxeItem.createAttributes(Tiers.GOLD,attackDamage,attackSpeed)
                        )
                        .build();
                    componentField.set(item,patched);
                } else if (item instanceof AxeItem) {
                    DataComponentMap patched = DataComponentMap.builder()
                        .addAll(original)
                        .set(DataComponents.MAX_DAMAGE, durability)
                        .set(
                            DataComponents.ATTRIBUTE_MODIFIERS,
                            AxeItem.createAttributes(Tiers.GOLD,attackDamage,attackSpeed)
                        )
                        .build();
                    componentField.set(item,patched);
                } else if (item instanceof SwordItem) {
                    DataComponentMap patched = DataComponentMap.builder()
                        .addAll(original)
                        .set(DataComponents.MAX_DAMAGE, durability)
                        .set(
                            DataComponents.ATTRIBUTE_MODIFIERS,
                            SwordItem.createAttributes(Tiers.GOLD,attackDamage,attackSpeed)
                        )
                        .build();
                    componentField.set(item,patched);
                } else if (item instanceof ShovelItem) {
                    DataComponentMap patched = DataComponentMap.builder()
                        .addAll(original)
                        .set(DataComponents.MAX_DAMAGE, durability)
                        .set(
                            DataComponents.ATTRIBUTE_MODIFIERS,
                            ShovelItem.createAttributes(Tiers.GOLD,attackDamage,attackSpeed)
                        )
                        .build();
                    componentField.set(item,patched);
                } else if (item instanceof HoeItem) {
                    DataComponentMap patched = DataComponentMap.builder()
                        .addAll(original)
                        .set(DataComponents.MAX_DAMAGE, durability)
                        .set(
                            DataComponents.ATTRIBUTE_MODIFIERS,
                            HoeItem.createAttributes(Tiers.GOLD,attackDamage,attackSpeed)
                        )
                        .build();
                    componentField.set(item,patched);
                }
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
