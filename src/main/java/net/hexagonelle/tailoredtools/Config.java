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

    public static final ModConfigSpec.ConfigValue<String> UNBREAKABLE_LIST_TYPE = BUILDER
        .comment("Options: \"add_to_whitelist\", \"replace_whitelist\", or \"blacklist\"")
        .comment("By default, all vanilla & tailored tools become unusuable instead of breaking at 0 durability.")
        .comment("add_to_whitelist: adds additional tools to this list.")
        .comment("replace_whitelist: only the tools in the list below will be unbreakable.")
        .comment("blacklist: all vanilla & tailored tools EXCEPT those in the list below will be unbreakable.")
        .define("useAsBlacklist", "add_to_whitelist");

    // a list of strings that are treated as resource locations for items
    public static final ModConfigSpec.ConfigValue<List<? extends String>> UNBREAKABLE_TOOLS = BUILDER
        .comment("A list of tools to blacklist/whitelist, e.g. 'minecraft:iron_pickaxe' ")
        .defineListAllowEmpty(
            "items",
            List.of(),
            () -> "",
            Config::validateItemName
        );

//    public static final ModConfigSpec.ConfigValue<String> REPAIR_LIST_TYPE = BUILDER
//        .comment("Options: ADD_TO_WHITELIST, REPLACE_WHITELIST, or BLACKLIST")
//        .comment("By default, all vanilla & tailored tools are repairable via crafting.")
//        .comment("ADD_TO_WHITELIST: adds additional tools to this list.")
//        .comment("REPLACE_WHITELIST: only the tools in the list below will be repairable via crafting.")
//        .comment("BLACKLIST: all vanilla & tailored tools EXCEPT those in the list below will be repairable via crafting.")
//        .define("useRepairListAsBlacklist","add_to_whitelist");

    public static final ModConfigSpec.ConfigValue<Boolean> FELLING_AXES_CHOP_LEAVES = BUILDER
        .comment("Whether the felling axe should also remove leaves when felling a tree.")
        .comment("This costs durability, but may be necessary")
        .comment ("without other mods that remove leaves when a tree is chopped down.")
        .comment("default: false")
        .define("doFellingAxesChopLeaves",false);

    public static final ModConfigSpec.ConfigValue<Boolean> FELLING_AXES_CHOP_WART = BUILDER
        .comment("Whether the felling axe should also remove wart blocks when felling a tree.")
        .define("doFellingAxesChopWart",true);

    static final ModConfigSpec SPEC = BUILDER.build();

    private static boolean validateItemName(final Object obj) {
        return obj instanceof String itemName && BuiltInRegistries.ITEM.containsKey(ResourceLocation.parse(itemName));
    }

}
