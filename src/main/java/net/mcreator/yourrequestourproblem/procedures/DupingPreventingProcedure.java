package net.mcreator.yourrequestourproblem.procedures;

import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.yourrequestourproblem.network.YourRequestOurProblemModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class DupingPreventingProcedure {
	@SubscribeEvent
	public static void onEntityDeath(LivingDeathEvent event) {
		if (event.getEntity() != null) {
			execute(event, event.getEntity());
		}
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		ItemStack yourvariable = ItemStack.EMPTY;
		if (entity instanceof Player) {
			if (entity instanceof Player _player) {
				ItemStack _stktoremove = entity.getData(YourRequestOurProblemModVariables.PLAYER_VARIABLES).keepingItems;
				_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), entity.getData(YourRequestOurProblemModVariables.PLAYER_VARIABLES).keepingItems.getCount(), _player.inventoryMenu.getCraftSlots());
			}
		}
	}
}