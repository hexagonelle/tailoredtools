package net.hexagonelle.tailoredtools;

import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Const {

    public static final List<String> tieredVanillaTools = List.of(
        "sword",
        "shovel",
        "pickaxe",
        "axe",
        "hoe"
    );

    public static final List<String> tieredTailoredTools = List.of(
        "backsword",
        "paxel",
        "mattock",
        "hammer",
        "unearther",
        "felling_axe",
        "sickle",
        "drill"
    );

    public static final HashMap<Tier,String> toolTierPrefixMap = new LinkedHashMap<>(
        Map.ofEntries(
            Map.entry(Tiers.WOOD,"wooden"),
            Map.entry(Tiers.STONE,"stone"),
            Map.entry(Tiers.IRON,"iron"),
            Map.entry(Tiers.GOLD,"golden"),
            Map.entry(Tiers.DIAMOND,"diamond"),
            Map.entry(Tiers.NETHERITE,"netherite")
        )
    );

    public static final HashMap<Tier,String> toolTierMaterialMap = new LinkedHashMap<>(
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

    public static final LinkedHashMap<Pair<Tier,String>,Float> attackDamagesList =
        new LinkedHashMap(Map.ofEntries(
            Map.entry(Pair.of(Tiers.WOOD,"backsword"),3.0F),
            Map.entry(Pair.of(Tiers.WOOD,"drill"),2.5F),
            Map.entry(Pair.of(Tiers.WOOD,"unearther"),2.0F),
            Map.entry(Pair.of(Tiers.WOOD,"hammer"),2.0F),
            Map.entry(Pair.of(Tiers.WOOD,"felling_axe"),7.0F),
            Map.entry(Pair.of(Tiers.WOOD,"sickle"),0.5F),
            Map.entry(Pair.of(Tiers.WOOD,"mattock"),1.5F),
            Map.entry(Pair.of(Tiers.WOOD,"paxel"),1.0F),


            Map.entry(Pair.of(Tiers.STONE,"backsword"),3.0F),
            Map.entry(Pair.of(Tiers.STONE,"drill"),2.5F),
            Map.entry(Pair.of(Tiers.STONE,"unearther"),2.0F),
            Map.entry(Pair.of(Tiers.STONE,"hammer"),2.0F),
            Map.entry(Pair.of(Tiers.STONE,"felling_axe"),8.0F),
            Map.entry(Pair.of(Tiers.STONE,"sickle"),-0.5F),
            Map.entry(Pair.of(Tiers.STONE,"mattock"),1.5F),
            Map.entry(Pair.of(Tiers.STONE,"paxel"),1.0F),


            Map.entry(Pair.of(Tiers.IRON,"backsword"),3.0F),
            Map.entry(Pair.of(Tiers.IRON,"drill"),2.5F),
            Map.entry(Pair.of(Tiers.IRON,"unearther"),2.0F),
            Map.entry(Pair.of(Tiers.IRON,"hammer"),2.0F),
            Map.entry(Pair.of(Tiers.IRON,"felling_axe"),7.0F),
            Map.entry(Pair.of(Tiers.IRON,"sickle"),-1.5F),
            Map.entry(Pair.of(Tiers.IRON,"mattock"),1.5F),
            Map.entry(Pair.of(Tiers.IRON,"paxel"),1.0F),


            Map.entry(Pair.of(Tiers.GOLD,"backsword"),5.0F),
            Map.entry(Pair.of(Tiers.GOLD,"drill"),4.5F),
            Map.entry(Pair.of(Tiers.GOLD,"unearther"),4.0F),
            Map.entry(Pair.of(Tiers.GOLD,"hammer"),4.0F),
            Map.entry(Pair.of(Tiers.GOLD,"felling_axe"),9.0F),
            Map.entry(Pair.of(Tiers.GOLD,"sickle"),0.5F),
            Map.entry(Pair.of(Tiers.GOLD,"mattock"),1.5F),
            Map.entry(Pair.of(Tiers.GOLD,"paxel"),1.0F),


            Map.entry(Pair.of(Tiers.DIAMOND,"backsword"),3.0F),
            Map.entry(Pair.of(Tiers.DIAMOND,"drill"),2.5F),
            Map.entry(Pair.of(Tiers.DIAMOND,"unearther"),2.0F),
            Map.entry(Pair.of(Tiers.DIAMOND,"hammer"),2.0F),
            Map.entry(Pair.of(Tiers.DIAMOND,"felling_axe"),6.0F),
            Map.entry(Pair.of(Tiers.DIAMOND,"sickle"),-2.5F),
            Map.entry(Pair.of(Tiers.DIAMOND,"mattock"),1.5F),
            Map.entry(Pair.of(Tiers.DIAMOND,"paxel"),1.0F),


            Map.entry(Pair.of(Tiers.NETHERITE,"backsword"),3.0F),
            Map.entry(Pair.of(Tiers.NETHERITE,"drill"),2.5F),
            Map.entry(Pair.of(Tiers.NETHERITE,"unearther"),2.0F),
            Map.entry(Pair.of(Tiers.NETHERITE,"hammer"),2.0F),
            Map.entry(Pair.of(Tiers.NETHERITE,"felling_axe"),6.0F),
            Map.entry(Pair.of(Tiers.NETHERITE,"sickle"),-3.5F),
            Map.entry(Pair.of(Tiers.NETHERITE,"mattock"),1.5F),
            Map.entry(Pair.of(Tiers.NETHERITE,"paxel"),1.0F)
        ));

    public static final LinkedHashMap<Pair<Tier,String>,Float> attackSpeedsList =
        new LinkedHashMap(Map.ofEntries(
            Map.entry(Pair.of(Tiers.WOOD,"backsword"),-2.4F),
            Map.entry(Pair.of(Tiers.WOOD,"drill"),-2.9F),
            Map.entry(Pair.of(Tiers.WOOD,"unearther"),-3.3F),
            Map.entry(Pair.of(Tiers.WOOD,"hammer"),-3.3F),
            Map.entry(Pair.of(Tiers.WOOD,"felling_axe"),-3.4F),
            Map.entry(Pair.of(Tiers.WOOD,"sickle"),-3.0F),
            Map.entry(Pair.of(Tiers.WOOD,"mattock"),-3.0F),
            Map.entry(Pair.of(Tiers.WOOD,"paxel"),-2.8F),


            Map.entry(Pair.of(Tiers.STONE,"backsword"),-2.4F),
            Map.entry(Pair.of(Tiers.STONE,"drill"),-2.9F),
            Map.entry(Pair.of(Tiers.STONE,"unearther"),-3.3F),
            Map.entry(Pair.of(Tiers.STONE,"hammer"),-3.3F),
            Map.entry(Pair.of(Tiers.STONE,"felling_axe"),-3.4F),
            Map.entry(Pair.of(Tiers.STONE,"sickle"),-0.5F),
            Map.entry(Pair.of(Tiers.STONE,"mattock"),-3.0F),
            Map.entry(Pair.of(Tiers.STONE,"paxel"),-2.8F),


            Map.entry(Pair.of(Tiers.IRON,"backsword"),-2.4F),
            Map.entry(Pair.of(Tiers.IRON,"drill"),-2.9F),
            Map.entry(Pair.of(Tiers.IRON,"unearther"),-3.3F),
            Map.entry(Pair.of(Tiers.IRON,"hammer"),-3.3F),
            Map.entry(Pair.of(Tiers.IRON,"felling_axe"),-3.3F),
            Map.entry(Pair.of(Tiers.IRON,"sickle"),-1.0F),
            Map.entry(Pair.of(Tiers.IRON,"mattock"),-3.0F),
            Map.entry(Pair.of(Tiers.IRON,"paxel"),-2.8F),


            Map.entry(Pair.of(Tiers.GOLD,"backsword"),-2.4F),
            Map.entry(Pair.of(Tiers.GOLD,"drill"),-2.9F),
            Map.entry(Pair.of(Tiers.GOLD,"unearther"),-3.3F),
            Map.entry(Pair.of(Tiers.GOLD,"hammer"),-3.3F),
            Map.entry(Pair.of(Tiers.GOLD,"felling_axe"),-3.2F),
            Map.entry(Pair.of(Tiers.GOLD,"sickle"),0.0F),
            Map.entry(Pair.of(Tiers.GOLD,"mattock"),-3.0F),
            Map.entry(Pair.of(Tiers.GOLD,"paxel"),-2.8F),


            Map.entry(Pair.of(Tiers.DIAMOND,"backsword"),-2.4F),
            Map.entry(Pair.of(Tiers.DIAMOND,"drill"),-2.9F),
            Map.entry(Pair.of(Tiers.DIAMOND,"unearther"),-3.3F),
            Map.entry(Pair.of(Tiers.DIAMOND,"hammer"),-3.3F),
            Map.entry(Pair.of(Tiers.DIAMOND,"felling_axe"),-3.2F),
            Map.entry(Pair.of(Tiers.DIAMOND,"sickle"),0.0F),
            Map.entry(Pair.of(Tiers.DIAMOND,"mattock"),-3.0F),
            Map.entry(Pair.of(Tiers.DIAMOND,"paxel"),-2.8F),


            Map.entry(Pair.of(Tiers.NETHERITE,"backsword"),-2.4F),
            Map.entry(Pair.of(Tiers.NETHERITE,"drill"),-2.9F),
            Map.entry(Pair.of(Tiers.NETHERITE,"unearther"),-3.3F),
            Map.entry(Pair.of(Tiers.NETHERITE,"hammer"),-3.3F),
            Map.entry(Pair.of(Tiers.NETHERITE,"felling_axe"),-3.2F),
            Map.entry(Pair.of(Tiers.NETHERITE,"sickle"),0.0F),
            Map.entry(Pair.of(Tiers.NETHERITE,"mattock"),-3.0F),
            Map.entry(Pair.of(Tiers.NETHERITE,"paxel"),-2.8F)
        ));

}
