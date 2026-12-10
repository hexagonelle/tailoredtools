package net.hexagonelle.tailoredtools;

import java.util.List;

import com.ibm.icu.impl.Pair;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.TieredItem;
import net.neoforged.neoforge.common.ModConfigSpec;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public enum LIST_TYPES {
        ADD_TO_WHITELIST,
        REPLACE_WHITELIST,
        BLACKLIST
    }

    public static final ModConfigSpec.ConfigValue<LIST_TYPES> UNBREAKABLE_LIST_TYPE = BUILDER
        .comment("Options: ADD_TO_WHITELIST, REPLACE_WHITELIST, or BLACKLIST")
        .comment("By default, all vanilla & tailored tools become unusuable instead of breaking at 0 durability.")
        .comment("ADD_TO_WHITELIST: adds additional tools to this list.")
        .comment("REPLACE_WHITELIST: only the tools in the list below will be unbreakable.")
        .comment("BLACKLIST: all vanilla & tailored tools EXCEPT those in the list below will be unbreakable.")
        .define("useAsBlacklist", LIST_TYPES.ADD_TO_WHITELIST);

    // a list of strings that are treated as resource locations for items
    public static final ModConfigSpec.ConfigValue<List<? extends String>> UNBREAKABLE_TOOLS = BUILDER
        .comment("A list of tools to blacklist/whitelist, e.g. 'minecraft:iron_pickaxe' ")
        .defineListAllowEmpty(
            "items",
            List.of(),
            () -> "",
            Config::validateItemName
        );

    public static final ModConfigSpec.ConfigValue<LIST_TYPES> REPAIR_LIST_TYPE = BUILDER
        .comment("Options: ADD_TO_WHITELIST, REPLACE_WHITELIST, or BLACKLIST")
        .comment("By default, all vanilla & tailored tools are repairable via crafting.")
        .comment("ADD_TO_WHITELIST: adds additional tools to this list.")
        .comment("REPLACE_WHITELIST: only the tools in the list below will be repairable via crafting.")
        .comment("BLACKLIST: all vanilla & tailored tools EXCEPT those in the list below will be repairable via crafting.")
        .define("useRepairListAsBlacklist",LIST_TYPES.ADD_TO_WHITELIST);

    public static final ModConfigSpec.ConfigValue<List<? extends String>> TIERED_REPAIRABLE_TOOLS = BUILDER
        .comment("List of *Tiered* items to blacklist/whitelist as repairable by crafting.")
        .comment("Example: swords, pickaxes, axes, shovels, and hoes are tiered items.")
        .comment("Tiered items automatically have a repair material.")
        .comment("For items that *DON'T* automatically have a repair material, see the list below this one.")
        .comment("Format: e.g. 'quark:diamond_pickarang', 'minecraft:shears' ")
        .defineListAllowEmpty(
            "repairable_tiered_tools",
            List.of(),
            () -> "",
            Config::validateTieredToolNames
        );

    public static final ModConfigSpec
        .ConfigValue<List<? extends Pair<? extends String,? extends String>>> TOOL_MATERIAL_PAIRS = BUILDER
            .comment("A list of tools that should be repairable in the crafting inventory.")
            .comment("Use this if the tool does NOT have a game-defined repair material.")
            .comment("Format: e.g. ['minecraft:iron_pickaxe', 'minecraft:iron_ingot'] ")
            .defineListAllowEmpty(
              "tool_material_pairs",
              List.of(),
              () -> Pair.of("",""),
              Config::validatePairNames
            );

    static final ModConfigSpec SPEC = BUILDER.build();

    private static boolean validateItemName(final Object obj) {
        return obj instanceof String itemName && BuiltInRegistries.ITEM.containsKey(ResourceLocation.parse(itemName));
    }

    private static boolean validateTieredToolNames(final Object obj){
        if(validateItemName(obj)){
            return (BuiltInRegistries.ITEM.get(ResourceLocation.parse((String) obj)) instanceof TieredItem);
        }
        return false;
    }

    private static boolean validatePairNames(final Object obj){
        return (obj instanceof Pair<?,?> pair) && validateItemName(pair.first) && validateItemName(pair.second);
    }
}
