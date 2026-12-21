package net.hexagonelle.tailoredtools.modclasses.events.aoeMining;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;

public class AOEBlockFacePicker {

	public static BlockHitResult traceResult(ServerPlayer player){
		return player.level().clip(
			new ClipContext(
				player.getEyePosition(1f),
				player.getEyePosition(1f).add(
					player.getViewVector(1f).scale(6f)
				),
				ClipContext.Block.COLLIDER,
				ClipContext.Fluid.NONE,
				player
			)
		);
	}

}
