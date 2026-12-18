package net.mcreator.yourrequestourproblem.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.yourrequestourproblem.init.YourRequestOurProblemModAttributes;
import net.mcreator.yourrequestourproblem.YourRequestOurProblemMod;

public class AmaForageProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livingEntity0 && _livingEntity0.getAttributes().hasAttribute(YourRequestOurProblemModAttributes.FORAGING))
			_livingEntity0.getAttribute(YourRequestOurProblemModAttributes.FORAGING).setBaseValue(1);
		if (entity instanceof Mob _entity)
			_entity.getNavigation().stop();
		YourRequestOurProblemMod.queueServerWork(20, () -> {
			if (entity instanceof Mob _entity)
				_entity.getNavigation().stop();
			entity.push(0, (-2), 0);
			if (entity instanceof LivingEntity _livingEntity4 && _livingEntity4.getAttributes().hasAttribute(YourRequestOurProblemModAttributes.FORAGING))
				_livingEntity4.getAttribute(YourRequestOurProblemModAttributes.FORAGING).setBaseValue(0);
			world.levelEvent(2001, BlockPos.containing(x, y, z), Block.getId((world.getBlockState(BlockPos.containing(x, y - 2, z)))));
			if (world instanceof ServerLevel _level)
				_level.getServer().getCommands().performPrefixedCommand(
						new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, "", Component.literal(""), _level.getServer(), null).withSuppressedOutput(),
						"loot spawn ~ ~ ~ loot minecraft:entities/wither_skeleton");
		});
	}
}