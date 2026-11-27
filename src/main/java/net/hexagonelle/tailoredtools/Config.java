package net.hexagonelle.tailoredtools;

import java.util.List;

import com.ibm.icu.impl.Pair;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue LOG_DIRT_BLOCK = BUILDER
            .comment("Whether to log the dirt block on common setup")
            .define("logDirtBlock", true);

    public static final ModConfigSpec.IntValue MAGIC_NUMBER = BUILDER
            .comment("A magic number")
            .defineInRange("magicNumber", 42, 0, Integer.MAX_VALUE);

    public static final ModConfigSpec.ConfigValue<String> MAGIC_NUMBER_INTRODUCTION = BUILDER
            .comment("What you want the introduction message to be for the magic number")
            .define("magicNumberIntroduction", "The magic number is... ");

    public static final ModConfigSpec.BooleanValue BLACKLIST_TOOLS = BUILDER
            .comment("If 'useAsBlacklist' is true, all vanilla tools EXCEPT those listed below will be unbreakable. " +
                "If 'useAsBlacklist' is false, then ONLY the tools listed below will be unbreakable")
            .define("useAsBlacklist",true);

    // a list of strings that are treated as resource locations for items
    public static final ModConfigSpec.ConfigValue<List<? extends String>> ITEM_STRINGS = BUILDER
            .comment("A list of tools to blacklist/whitelist, e.g. 'minecraft:iron_pickaxe' ")
            .defineListAllowEmpty(
              "items",
              List.of(),
              () -> "",
              Config::validateItemName
            );

    public static final ModConfigSpec.BooleanValue BLACKLIST_REPAIR = BUILDER
      .comment(
        "If 'useRepairListAsBlacklist' is true, all vanilla tools EXCEPT those listed below" +
        " will be repairable in the crafting inventory. " +
        "If 'useRepairListAsBlacklist' is false, then ONLY the tools listed below" +
        " will be repairable in the crafting inventory. "
      )
      .define("useRepairListAsBlacklist",true);


    public static final ModConfigSpec
      .ConfigValue<List<? extends Pair<? extends String,? extends String>>> TOOL_MATERIAL_PAIRS =
      BUILDER
            .comment("A list of tools that should be repairable in the crafting inventory with some material, e.g. " +
              "['minecraft:iron_pickaxe', 'minecraft:iron_ingot'] ")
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

    private static boolean validatePairNames(final Object obj){
        return (obj instanceof Pair<?,?> pair) && validateItemName(pair.first) && validateItemName(pair.second);
    }
}
