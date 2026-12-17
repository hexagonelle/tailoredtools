package net.hexagonelle.tailoredtools;

import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Const {

    public static final List<String> tieredVanillaTools = List.of(
        "sword",
        "pickaxe",
        "axe",
        "shovel",
        "hoe"
    );

    public static final List<String> tieredTailoredTools = List.of(
        "paxel",
        "mattock",
        "hammer",
        "unearther",
        "felling_axe",
        "sickle",
        "drill"
    );

    public static final HashMap<Tier,String> toolTierPrefixMap = new HashMap<>(
        Map.ofEntries(
            Map.entry(Tiers.WOOD,"wooden"),
            Map.entry(Tiers.STONE,"stone"),
            Map.entry(Tiers.IRON,"iron"),
            Map.entry(Tiers.GOLD,"golden"),
            Map.entry(Tiers.DIAMOND,"diamond"),
            Map.entry(Tiers.NETHERITE,"netherite")
        )
    );

    public static final HashMap<Tier,String> toolTierMaterialMap = new HashMap<>(
        Map.ofEntries(
            Map.entry(Tiers.WOOD,"wood"),
            Map.entry(Tiers.STONE,"stone"),
            Map.entry(Tiers.IRON,"iron"),
            Map.entry(Tiers.GOLD,"gold"),
            Map.entry(Tiers.DIAMOND,"diamond"),
            Map.entry(Tiers.NETHERITE,"netherite")
        )
    );

    public static final List<Tier> craftedToolTiers = List.of(
        Tiers.WOOD,
        Tiers.STONE,
        Tiers.IRON,
        Tiers.GOLD,
        Tiers.DIAMOND
    );

    public static final List<Tier> anviledHardenedTiers = List.of(
        Tiers.IRON,
        Tiers.GOLD,
        Tiers.DIAMOND
    );

    public static final List<Tier> smithedToolTiers = List.of(Tiers.NETHERITE);

}
