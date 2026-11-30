package net.hexagonelle.tailoredtools.modclasses.events.toolBreak.BreakMessages;

import net.minecraft.network.chat.ChatType;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.OutgoingChatMessage;
import net.minecraft.network.chat.PlayerChatMessage;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class BreakMessages {

	private static void sendClientBreakMessage(Player player, ItemStack itemStack, String message){
		SoundEvent breakSound = itemStack.getBreakingSound();
		player.playSound(breakSound);
		if (player.level().isClientSide){
			player.createCommandSourceStack().sendChatMessage(
				new OutgoingChatMessage.Player(constructMessage(message)),
				false,
				ChatType.bind(ChatType.SAY_COMMAND,player)
			);
		}
	}

	private static void sendServerBreakMessage(ServerPlayer player, ItemStack itemStack, String message){
		SoundEvent breakSound = itemStack.getBreakingSound();
		player.playNotifySound(breakSound, SoundSource.PLAYERS,1.0F,1.0F);
		if (!player.level().isClientSide){
			player.createCommandSourceStack().sendSystemMessage(Component.literal(message));
		}
	}

	private static PlayerChatMessage constructMessage(String message){
		return PlayerChatMessage.system(message);
	}

	public static void toolBlockModifyFailure(ServerPlayer player, ItemStack itemStack){
		sendServerBreakMessage(
			player,
			itemStack,
			"This tool is too broken to do affect blocks!"
		);
	}

	public static void toolDigFailure(ServerPlayer player, ItemStack itemStack){
		sendServerBreakMessage(
			player,
			itemStack,
			"This tool is too broken to mine!"
		);
	}

	public static void flintAndSteelIgniteFailure(Player player, ItemStack itemStack){
		sendClientBreakMessage(
			player,
			itemStack,
			"This flint and steel has no spark left!"
		);
	}

	public static void weaponAttackFailure(ServerPlayer player, ItemStack itemStack){
		sendServerBreakMessage(
			player,
			itemStack,
			"Your weapon cannot strike without breaking!"
		);
	}

	public static void bowFireFailure(Player player, ItemStack itemStack){
		sendClientBreakMessage(
			player,
			itemStack,
			"This bow will snap if you use it again!"
		);
	}

	public static void crossBowFireFailure(ServerPlayer player, ItemStack itemStack){
		sendServerBreakMessage(
			player,
			itemStack,
			"This bow will snap if you use it again!"
		);
	}

	public static void shearBlockFailure(ServerPlayer player, ItemStack itemStack){
		sendServerBreakMessage(
			player,
			itemStack,
			"These shears cannot break any more blocks!"
		);
	}

	public static void shearSheepFailure(Player player, ItemStack itemStack){
		sendClientBreakMessage(
			player,
			itemStack,
			"These shears cannot shear sheep!"
		);
	}

	public static void shieldBlockFailure(ServerPlayer player, ItemStack itemStack){
		sendServerBreakMessage(
			player,
			itemStack,
			"This shield is too broken to block!"
		);
	}

	public static void tridentThrowFailure(Player player, ItemStack itemStack){
		sendClientBreakMessage(
			player,
			itemStack,
			"This trident is too broken to be thrown!"
		);
	}

}
