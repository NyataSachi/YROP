package net.mcreator.yourrequestourproblem.procedures;

import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.registries.Registries;

import net.mcreator.yourrequestourproblem.network.YourRequestOurProblemModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class SetKeepingItemsProcedure {
	@SubscribeEvent
	public static void onEntityDeath(LivingDeathEvent event) {
		if (event.getEntity() != null) {
			execute(event, event.getEntity().level(), event.getEntity());
		}
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		ItemStack yourvariable = ItemStack.EMPTY;
		if (entity instanceof Player) {
			if (entity.getCapability(Capabilities.Item.ENTITY, null) instanceof ResourceHandler<ItemResource> _resourceHandlerIter) {
				for (int _idx = 0; _idx < _resourceHandlerIter.size(); _idx++) {
					ItemStack itemstackiterator = ItemUtil.getStack(_resourceHandlerIter, _idx);
					if (itemstackiterator.getEnchantmentLevel(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FLAME)) != 0) {
						{
							YourRequestOurProblemModVariables.PlayerVariables _vars = entity.getData(YourRequestOurProblemModVariables.PLAYER_VARIABLES);
							_vars.keepingItems = itemstackiterator.copy();
							_vars.markSyncDirty();
						}
					}
				}
			}
		}
	}
}