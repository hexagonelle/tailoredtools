package net.hexagonelle.tailoredtools.modclasses.items;

import net.hexagonelle.tailoredtools.content.ModBlockTags;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.NotNull;

public class MattockItem extends DiggerItem {

    public MattockItem(Tier tier, Properties properties) {
        super(tier, ModBlockTags.MINEABLE_WITH_MATTOCK, properties);
    }

    @Override
    public boolean canPerformAction(
        @NotNull ItemStack itemStack,
        @NotNull ItemAbility itemAbility
    ){
        boolean canPerformAxeActions = ItemAbilities.DEFAULT_AXE_ACTIONS.contains(itemAbility);
        boolean canPerformHoeActions = ItemAbilities.DEFAULT_HOE_ACTIONS.contains(itemAbility);

        return canPerformAxeActions
            || canPerformHoeActions;
    }
}
