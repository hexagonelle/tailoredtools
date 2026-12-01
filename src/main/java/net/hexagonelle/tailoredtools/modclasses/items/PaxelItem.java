package net.hexagonelle.tailoredtools.modclasses.items;

import net.hexagonelle.tailoredtools.content.ModBlockTags;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.NotNull;

public class PaxelItem extends DiggerItem {
    public PaxelItem(Tier tier, Properties properties) {
        super(tier, ModBlockTags.MINEABLE_WITH_PAXEL, properties);
    }

    @Override
    public boolean canPerformAction(
        @NotNull ItemStack itemStack,
        @NotNull ItemAbility itemAbility
    ){
        boolean canPerformPickaxeActions = ItemAbilities.DEFAULT_PICKAXE_ACTIONS.contains(itemAbility);
        boolean canPerformAxeActions = ItemAbilities.DEFAULT_AXE_ACTIONS.contains(itemAbility);
        boolean canPerformShovelActions = ItemAbilities.DEFAULT_SHOVEL_ACTIONS.contains(itemAbility);

        return canPerformPickaxeActions
            || canPerformAxeActions
            || canPerformShovelActions;
    }
}
