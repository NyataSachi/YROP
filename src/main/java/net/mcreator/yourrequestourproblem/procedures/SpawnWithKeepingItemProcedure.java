package net.mcreator.yourrequestourproblem.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.yourrequestourproblem.network.YourRequestOurProblemModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class SpawnWithKeepingItemProcedure {
	@SubscribeEvent
	public static void onPlayerRespawned(PlayerEvent.PlayerRespawnEvent event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		ItemStack yourvariable = ItemStack.EMPTY;
		if (entity instanceof Player _player) {
			ItemStack _setstack = entity.getData(YourRequestOurProblemModVariables.PLAYER_VARIABLES).keepingItems.copy();
			_setstack.setCount(entity.getData(YourRequestOurProblemModVariables.PLAYER_VARIABLES).keepingItems.getCount());
			_player.getInventory().placeItemBackInInventory(_setstack);
		}
	}
}