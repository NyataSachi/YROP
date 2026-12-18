package net.mcreator.yourrequestourproblem.procedures;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResult;

import net.mcreator.yourrequestourproblem.init.YourRequestOurProblemModAttributes;
import net.mcreator.yourrequestourproblem.entity.AmaEntity;

public class AmaRightclickedOnEntityProcedure {
	public static InteractionResult execute(Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return InteractionResult.PASS;
		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Items.COD && entity instanceof AmaEntity) {
			if (entity instanceof Player _player)
				_player.getCooldowns().addCooldown((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY), 100);
			if (entity instanceof LivingEntity _livingEntity5 && _livingEntity5.getAttributes().hasAttribute(YourRequestOurProblemModAttributes.FORAGING))
				_livingEntity5.getAttribute(YourRequestOurProblemModAttributes.FORAGING).setBaseValue(2);
			return InteractionResult.PASS;
		}
		return InteractionResult.FAIL;
	}
}