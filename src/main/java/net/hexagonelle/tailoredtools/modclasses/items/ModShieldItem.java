package net.hexagonelle.tailoredtools.modclasses.items;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class ModShieldItem extends ShieldItem {
	public static final float MINIMUM_DURABILITY_DAMAGE = 0.0F;

	public ModShieldItem(Properties pProperties) {
		super(pProperties);
	}

//	Item test = Items.SHIELD;
//	ShieldBlockEvent

	@Override
	public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level pLevel, Player pPlayer, InteractionHand pHand) {
		ItemStack itemstack = pPlayer.getItemInHand(pHand);
		if (itemstack.getDamageValue() >= itemstack.getMaxDamage() - 1){
			return InteractionResultHolder.success(itemstack);
		} else {
			pPlayer.startUsingItem(pHand);
			return InteractionResultHolder.consume(itemstack);
		}
	}
}
