package net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.PlayerChatMessage;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BrushItem;
import net.minecraft.world.item.ItemStack;

public class BreakMessages {

	private static void sendBreakMessage(Player player, ItemStack itemStack, String message){
		SoundEvent breakSound = itemStack.getBreakingSound();
		player.playNotifySound(breakSound, SoundSource.PLAYERS,1.0F,1.0F);
		player.createCommandSourceStack().sendSystemMessage(Component.literal(message));
	}

	private static PlayerChatMessage constructMessage(String message){
		return PlayerChatMessage.system(message);
	}

	public static void toolBlockModifyFailure(Player player, ItemStack itemStack){
		sendBreakMessage(
			player,
			itemStack,
			"This tool is too broken to affect blocks!"
		);
	}

	public static void toolDigFailure(Player player, ItemStack itemStack){
		sendBreakMessage(
			player,
			itemStack,
			"This tool is too broken to mine!"
		);
	}

	public static void flintAndSteelIgniteFailure(Player player, ItemStack itemStack){
		sendBreakMessage(
			player,
			itemStack,
			"This flint and steel has no spark left!"
		);
	}

	public static void weaponAttackFailure(Player player, ItemStack itemStack){
		sendBreakMessage(
			player,
			itemStack,
			"Your weapon cannot strike without breaking!"
		);
	}

	public static void bowFireFailure(Player player, ItemStack itemStack){
		sendBreakMessage(
			player,
			itemStack,
			"This bow cannot fire without snapping!"
		);
	}

	public static void crossBowFireFailure(Player player, ItemStack itemStack){
		sendBreakMessage(
			player,
			itemStack,
			"This bow cannot fire without snapping!"
		);
	}

	public static void shearBlockFailure(Player player, ItemStack itemStack){
		sendBreakMessage(
			player,
			itemStack,
			"These shears cannot break any more blocks!"
		);
	}

	public static void shearSheepFailure(Player player, ItemStack itemStack){
		sendBreakMessage(
			player,
			itemStack,
			"These shears cannot shear sheep!"
		);
	}

	public static void shieldBlockFailure(Player player, ItemStack itemStack){
		sendBreakMessage(
			player,
			itemStack,
			"This shield is too broken to block!"
		);
	}

	public static void tridentThrowFailure(Player player, ItemStack itemStack){
		sendBreakMessage(
			player,
			itemStack,
			"This trident is too broken to be thrown!"
		);
	}

	public static void fishingCastFailure(Player player, ItemStack itemStack){
		sendBreakMessage(
			player,
			itemStack,
			"This fishing rod is too broken to reel in anything!"
		);
	}

	public static void brushBrushFailure(Player player, ItemStack itemStack){
		sendBreakMessage(
			player,
			itemStack,
			"This brush is too worn to reveal anything!"
		);
	}

}
