package net.mcreator.yourrequestourproblem.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

public class ShatterActivaterRightclickedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double nn = 0;
		Entity enn = null;
		Vec3 vv = Vec3.ZERO;
		BlockState bb = Blocks.AIR.defaultBlockState();
		bb = (world.getBlockState(BlockPos.containing(x, y, z)));
		enn = entity;
		if (world instanceof ServerLevel _level) {
			_level.getServer().getPlayerList().broadcastSystemMessage(Component.literal("ran"), false);
		}
		if (entity.isShiftKeyDown()) {
			net.mcreator.yourrequestourproblem.BlockShatterManager.revert(entity.getUUID());
		} else {
			net.mcreator.yourrequestourproblem.BlockShatterManager.start(entity.getUUID(), (Level) world, x, y, z, entity);
		}
	}
}