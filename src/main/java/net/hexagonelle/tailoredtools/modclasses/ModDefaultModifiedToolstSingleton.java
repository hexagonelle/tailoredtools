package net.hexagonelle.tailoredtools.modclasses;

import net.hexagonelle.tailoredtools.Config;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.List;

public class ModDefaultModifiedToolstSingleton {

    private static ModDefaultModifiedToolstSingleton INSTANCE;
    public static ArrayList<Item> modifiedTools = new ArrayList<>();

    private ModDefaultModifiedToolstSingleton(){
        // Add wooden tools to unbreakable list
        modifiedTools.add(Items.WOODEN_AXE);
        modifiedTools.add(Items.WOODEN_SHOVEL);
        modifiedTools.add(Items.WOODEN_PICKAXE);
        modifiedTools.add(Items.WOODEN_SWORD);
        modifiedTools.add(Items.WOODEN_HOE);

        // Add stone tools to unbreakable list
        modifiedTools.add(Items.STONE_AXE);
        modifiedTools.add(Items.STONE_SHOVEL);
        modifiedTools.add(Items.STONE_PICKAXE);
        modifiedTools.add(Items.STONE_SWORD);
        modifiedTools.add(Items.STONE_HOE);

        // Add iron tools to unbreakable list
        modifiedTools.add(Items.IRON_AXE);
        modifiedTools.add(Items.IRON_SHOVEL);
        modifiedTools.add(Items.IRON_PICKAXE);
        modifiedTools.add(Items.IRON_SWORD);
        modifiedTools.add(Items.IRON_HOE);

        // Add iron tools to unbreakable list
        modifiedTools.add(Items.GOLDEN_AXE);
        modifiedTools.add(Items.GOLDEN_SHOVEL);
        modifiedTools.add(Items.GOLDEN_PICKAXE);
        modifiedTools.add(Items.GOLDEN_SWORD);
        modifiedTools.add(Items.GOLDEN_HOE);

        // Add diamond tools to unbreakable list
        modifiedTools.add(Items.DIAMOND_AXE);
        modifiedTools.add(Items.DIAMOND_SHOVEL);
        modifiedTools.add(Items.DIAMOND_PICKAXE);
        modifiedTools.add(Items.DIAMOND_SWORD);
        modifiedTools.add(Items.DIAMOND_HOE);

        // Add netherite tools to unbreakable list
        modifiedTools.add(Items.NETHERITE_AXE);
        modifiedTools.add(Items.NETHERITE_SHOVEL);
        modifiedTools.add(Items.NETHERITE_PICKAXE);
        modifiedTools.add(Items.NETHERITE_SWORD);
        modifiedTools.add(Items.NETHERITE_HOE);

        // Add shield to unbreakable list
        modifiedTools.add(Items.SHIELD);

        // Add bows & crossbows to unbreakable list
        modifiedTools.add(Items.BOW);
        modifiedTools.add(Items.CROSSBOW);

        // Add shears, flint & steel, trident, & mace to unbreakable list
        modifiedTools.add(Items.SHEARS);
        modifiedTools.add(Items.FLINT_AND_STEEL);
        modifiedTools.add(Items.TRIDENT);
        modifiedTools.add(Items.MACE);
        
    }

    public static ModDefaultModifiedToolstSingleton getInstance(){
        if(INSTANCE == null){
            INSTANCE = new ModDefaultModifiedToolstSingleton();
        }
        return INSTANCE;
    }

    public boolean contains(Item item){
        return modifiedTools.contains(item);
    }
}
