package net.mcreator.yourrequestourproblem.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;

public class BlankMobPlaybackConditionProcedure {
	public static int timer = 0;
	public static boolean execute(LevelAccessor world, Entity entity) {
		Mth.clamp(timer - 1, 0, 20);
		if (entity.tickCount % 2 == 0){
			timer = 10;
		}
		if (timer > 0) {
			return true;
		}
		System.out.println(timer);
		return false;
	}
}