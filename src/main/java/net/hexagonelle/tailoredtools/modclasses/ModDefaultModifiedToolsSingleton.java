package net.hexagonelle.tailoredtools.modclasses;

import net.hexagonelle.tailoredtools.Const;
import net.hexagonelle.tailoredtools.content.registers.ItemRegistry;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;

import java.util.ArrayList;

public class ModDefaultModifiedToolsSingleton {

    private static ModDefaultModifiedToolsSingleton INSTANCE;
    public static ArrayList<Item> modifiedTools = new ArrayList<>();

    private ModDefaultModifiedToolsSingleton(){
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

        // Add bows & crossbows to unbreakable list
        modifiedTools.add(Items.FISHING_ROD);
        modifiedTools.add(Items.CARROT_ON_A_STICK);
        modifiedTools.add(Items.WARPED_FUNGUS_ON_A_STICK);

        // Add shears, flint & steel, trident, & mace to unbreakable list
        modifiedTools.add(Items.SHEARS);
        modifiedTools.add(Items.FLINT_AND_STEEL);
        modifiedTools.add(Items.BRUSH);
        modifiedTools.add(Items.TRIDENT);
        modifiedTools.add(Items.MACE);

        //Add tailored tools to the default list
        Const.toolTierPrefixMap.forEach(
            (toolTier,toolPrefixString) -> {
                Const.tieredTailoredTools.forEach(
                    (toolTypeString)->{
                        Item toolItem = ItemRegistry.getTailoredToolsItem(
                            toolPrefixString + "_" + toolTypeString
                        );
                        modifiedTools.add(toolItem);
                     }
                );
            }
        );
        
    }

    public static ModDefaultModifiedToolsSingleton getInstance(){
        if(INSTANCE == null){
            INSTANCE = new ModDefaultModifiedToolsSingleton();
        }
        return INSTANCE;
    }

    public ArrayList<Item> getDefaultModifiedTools(){
        return modifiedTools;
    }

    public static Ingredient getRepairMaterial(Item toolItem){
        if(toolItem instanceof TieredItem tieredTool){
            return tieredTool.getTier().getRepairIngredient();
        } else if(toolItem.equals(Items.BOW) || toolItem.equals(Items.CROSSBOW)){
            return Ingredient.of(ItemTags.PLANKS);
        } else if(toolItem.equals(Items.FISHING_ROD)){
            return Ingredient.of(Items.STICK);
        } else if(toolItem.equals(Items.CARROT_ON_A_STICK)) {
            return Ingredient.of(Items.CARROT);
        } else if(toolItem.equals(Items.WARPED_FUNGUS_ON_A_STICK)){
            return Ingredient.of(Items.WARPED_FUNGUS);
        } else if(toolItem.equals(Items.SHEARS)){
            return Ingredient.of(Items.IRON_INGOT);
        } else if(toolItem.equals(Items.FLINT_AND_STEEL)){
            return Ingredient.of(Items.FLINT);
        } else if(toolItem.equals(Items.BRUSH)){
            return Ingredient.of(Items.COPPER_INGOT);
        } else if(toolItem.equals(Items.TRIDENT)){
            return Ingredient.of(Blocks.OXIDIZED_COPPER);
        }
        return null;
    }

    public boolean contains(Item item){
        return modifiedTools.contains(item);
    }
}
