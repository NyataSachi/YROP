package net.mcreator.yourrequestourproblem.procedures;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import net.mcreator.yourrequestourproblem.init.YourRequestOurProblemModMenus;
import net.mcreator.yourrequestourproblem.YourRequestOurProblemMod;

public class ClickedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double rand = 0;
		ItemStack item = ItemStack.EMPTY;
		if (Blocks.GRANITE.asItem() == (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof YourRequestOurProblemModMenus.MenuAccessor _menu0 ? _menu0.getSlots().get(0).getItem() : ItemStack.EMPTY).getItem()
				&& Items.QUARTZ == (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof YourRequestOurProblemModMenus.MenuAccessor _menu2 ? _menu2.getSlots().get(1).getItem() : ItemStack.EMPTY).getItem()) {
			if (getBlockNBTLogic(world, BlockPos.containing(x, y, z), "work") == false) {
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null) {
						_blockEntity.getPersistentData().putBoolean("work", true);
					}
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
				if (world instanceof ServerLevel _level) {
					_level.getServer().getPlayerList().broadcastSystemMessage(Component.literal("Clicked"), false);
				}
				if (entity instanceof Player _player && _player.containerMenu instanceof YourRequestOurProblemModMenus.MenuAccessor _menu) {
					_menu.getSlots().get(0).remove(1);
					_player.containerMenu.broadcastChanges();
				}
				YourRequestOurProblemMod.queueServerWork(20, () -> {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null) {
							_blockEntity.getPersistentData().putBoolean("work", false);
						}
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				});
				if (ItemStack.EMPTY.getItem() == (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof YourRequestOurProblemModMenus.MenuAccessor _menu11 ? _menu11.getSlots().get(2).getItem() : ItemStack.EMPTY).getItem()) {
					rand = Mth.nextInt(RandomSource.create(), 1, 4);
					if (rand == 1) {
						item = new ItemStack(Blocks.DIORITE).copy();
					} else if (rand == 2) {
						item = new ItemStack(Blocks.STONE).copy();
					} else if (rand == 3) {
						item = new ItemStack(Blocks.ANDESITE).copy();
					} else if (rand == 4) {
						item = new ItemStack(Blocks.DIAMOND_BLOCK).copy();
					}
					if (entity instanceof Player _player && _player.containerMenu instanceof YourRequestOurProblemModMenus.MenuAccessor _menu) {
						ItemStack _setstack14 = item.copy();
						_setstack14.setCount(1);
						_menu.getSlots().get(2).set(_setstack14);
						_player.containerMenu.broadcastChanges();
					}
					item = ItemStack.EMPTY.copy();
				}
			}
		}
	}

	private static boolean getBlockNBTLogic(LevelAccessor world, BlockPos pos, String tag) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (blockEntity != null)
			return blockEntity.getPersistentData().getBooleanOr(tag, false);
		return false;
	}
}