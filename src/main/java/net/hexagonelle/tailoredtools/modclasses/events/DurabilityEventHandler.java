package net.hexagonelle.tailoredtools.modclasses.events;

import net.hexagonelle.tailoredtools.Const;
import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.content.registers.ItemRegistry;
import net.hexagonelle.tailoredtools.modclasses.items.*;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.tuple.Pair;
import org.slf4j.Logger;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class DurabilityEventHandler {

    private static final Logger LOGGER = TailoredTools.LOGGER;
    private static final Map<String,Integer> durabilityMap = new HashMap<>();
    private static final Map<String,Float> attackDamageMap = new HashMap<>();
    private static final Map<String,Float> attackSpeedMap = new HashMap<>();
    private static final List<String> vanillaToolTypes = Const.tieredVanillaTools;
    private static final List<String> tailoredToolTypes = Const.tieredTailoredTools;

    private static final List<Float> vanillaToolAttackDamage = List.of(
        5.0F,
        3.5F,
        3.0F,
        8.0F,
        0.0F
    );
    private static final List<Float> vanillaToolAttackSpeed = List.of(
        -2.4F,
        -3.0F,
        -2.8F,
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
        vanillaToolTypes.forEach(
            (toolType) -> {
                String tool = "golden_" + toolType;
                durabilityMap.put(tool,300);
            }
        );
        return durabilityMap;
    }

    private static Map<String,Float> getAttackDamageMap(){
        for(int i = 0; i< vanillaToolTypes.size(); i++){
            String tool = "golden_" + vanillaToolTypes.get(i);
            float attackDamage = vanillaToolAttackDamage.get(i);
            attackDamageMap.put(tool,attackDamage);
        }
        return attackDamageMap;
    }

    private static Map<String,Float> getAttackSpeedMap(){
        for(int i = 0; i< vanillaToolTypes.size(); i++){
            String tool = "golden_" + vanillaToolTypes.get(i);
            float attackSpeed = vanillaToolAttackSpeed.get(i);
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
                switch (item) {
                    case PickaxeItem pickaxeItem -> {
                        DataComponentMap patched = DataComponentMap.builder()
                            .addAll(original)
                            .set(DataComponents.MAX_DAMAGE, durability)
                            .set(
                                DataComponents.ATTRIBUTE_MODIFIERS,
                                PickaxeItem.createAttributes(Tiers.GOLD, attackDamage, attackSpeed)
                            )
                            .build();
                        componentField.set(item, patched);
                    }
                    case AxeItem axeItem -> {
                        DataComponentMap patched = DataComponentMap.builder()
                            .addAll(original)
                            .set(DataComponents.MAX_DAMAGE, durability)
                            .set(
                                DataComponents.ATTRIBUTE_MODIFIERS,
                                AxeItem.createAttributes(Tiers.GOLD, attackDamage, attackSpeed)
                            )
                            .build();
                        componentField.set(item, patched);
                    }
                    case SwordItem swordItem -> {
                        DataComponentMap patched = DataComponentMap.builder()
                            .addAll(original)
                            .set(DataComponents.MAX_DAMAGE, durability)
                            .set(
                                DataComponents.ATTRIBUTE_MODIFIERS,
                                SwordItem.createAttributes(Tiers.GOLD, attackDamage, attackSpeed)
                            )
                            .build();
                        componentField.set(item, patched);
                    }
                    case ShovelItem shovelItem -> {
                        DataComponentMap patched = DataComponentMap.builder()
                            .addAll(original)
                            .set(DataComponents.MAX_DAMAGE, durability)
                            .set(
                                DataComponents.ATTRIBUTE_MODIFIERS,
                                ShovelItem.createAttributes(Tiers.GOLD, attackDamage, attackSpeed)
                            )
                            .build();
                        componentField.set(item, patched);
                    }
                    case HoeItem hoeItem -> {
                        DataComponentMap patched = DataComponentMap.builder()
                            .addAll(original)
                            .set(DataComponents.MAX_DAMAGE, durability)
                            .set(
                                DataComponents.ATTRIBUTE_MODIFIERS,
                                HoeItem.createAttributes(Tiers.GOLD, attackDamage, attackSpeed)
                            )
                            .build();
                        componentField.set(item, patched);
                    }
                    default -> {
                    }
                }
            } catch (Exception error){
                LOGGER.error("Failed to patch");
            }
        }

        Const.tieredTailoredTools.forEach(
            (String tailoredToolString) -> {
                Item item = ItemRegistry.getTailoredToolsItem("golden_" + tailoredToolString);

                float attackDamage = Const.attackDamagesList.get(
                    Pair.of(Tiers.GOLD,tailoredToolString)
                );
                float attackSpeed = Const.attackDamagesList.get(
                    Pair.of(Tiers.GOLD,tailoredToolString)
                );
                int durability = 300;
                DataComponentMap original = null;
                try {
                    original = (DataComponentMap) componentField.get(item);

                    switch (item) {
                        case BackswordItem ignored -> {
                            DataComponentMap patched = DataComponentMap.builder()
                                .addAll(original)
                                .set(DataComponents.MAX_DAMAGE, durability)
                                .set(
                                    DataComponents.ATTRIBUTE_MODIFIERS,
                                    BackswordItem.createAttributes(Tiers.GOLD, attackDamage, attackSpeed)
                                )
                                .build();
                            componentField.set(item, patched);
                        }
                        case PaxelItem ignored -> {
                            DataComponentMap patched = DataComponentMap.builder()
                                .addAll(original)
                                .set(DataComponents.MAX_DAMAGE, durability)
                                .set(
                                    DataComponents.ATTRIBUTE_MODIFIERS,
                                    PaxelItem.createAttributes(Tiers.GOLD, attackDamage, attackSpeed)
                                )
                                .build();
                            componentField.set(item, patched);
                        }
                        case MattockItem ignored -> {
                            DataComponentMap patched = DataComponentMap.builder()
                                .addAll(original)
                                .set(DataComponents.MAX_DAMAGE, durability)
                                .set(
                                    DataComponents.ATTRIBUTE_MODIFIERS,
                                    MattockItem.createAttributes(Tiers.GOLD, attackDamage, attackSpeed)
                                )
                                .build();
                            componentField.set(item, patched);
                        }
                        case HammerItem ignored -> {
                            DataComponentMap patched = DataComponentMap.builder()
                                .addAll(original)
                                .set(DataComponents.MAX_DAMAGE, durability)
                                .set(
                                    DataComponents.ATTRIBUTE_MODIFIERS,
                                    HammerItem.createAttributes(Tiers.GOLD, attackDamage, attackSpeed)
                                )
                                .build();
                            componentField.set(item, patched);
                        }
                        case UneartherItem ignored -> {
                            DataComponentMap patched = DataComponentMap.builder()
                                .addAll(original)
                                .set(DataComponents.MAX_DAMAGE, durability)
                                .set(
                                    DataComponents.ATTRIBUTE_MODIFIERS,
                                    UneartherItem.createAttributes(Tiers.GOLD, attackDamage, attackSpeed)
                                )
                                .build();
                            componentField.set(item, patched);
                        }
                        case FellingAxeItem ignored -> {
                            DataComponentMap patched = DataComponentMap.builder()
                                .addAll(original)
                                .set(DataComponents.MAX_DAMAGE, durability)
                                .set(
                                    DataComponents.ATTRIBUTE_MODIFIERS,
                                    FellingAxeItem.createAttributes(Tiers.GOLD, attackDamage, attackSpeed)
                                )
                                .build();
                            componentField.set(item, patched);
                        }
                        case SickleItem ignored -> {
                            DataComponentMap patched = DataComponentMap.builder()
                                .addAll(original)
                                .set(DataComponents.MAX_DAMAGE, durability)
                                .set(
                                    DataComponents.ATTRIBUTE_MODIFIERS,
                                    SickleItem.createAttributes(Tiers.GOLD, attackDamage, attackSpeed)
                                )
                                .build();
                            componentField.set(item, patched);
                        }
                        case DrillItem ignored -> {
                            DataComponentMap patched = DataComponentMap.builder()
                                .addAll(original)
                                .set(DataComponents.MAX_DAMAGE, durability)
                                .set(
                                    DataComponents.ATTRIBUTE_MODIFIERS,
                                    DrillItem.createAttributes(Tiers.GOLD, attackDamage, attackSpeed)
                                )
                                .build();
                            componentField.set(item, patched);
                        }
                        default -> {
                        }
                    }
                } catch (Exception error){
                    LOGGER.error("Failed to patch tailored tool");
                }
            }
        );
    }

    private static Field getComponentsField(){
        try {
            Field field = Item.class.getDeclaredField("components");
            field.setAccessible(true);
            return field;
        } catch (NoSuchFieldException error){
            return null;
        }
    }

}
