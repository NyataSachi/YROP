package net.mcreator.yourrequestourproblem.procedures;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

public class AAAProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
		if (((world instanceof Level _lvl ? _lvl.dimension() : (world instanceof WorldGenLevel _wgl ? _wgl.getLevel().dimension() : Level.OVERWORLD)) == Level.OVERWORLD
				|| (world instanceof Level _lvl ? _lvl.dimension() : (world instanceof WorldGenLevel _wgl ? _wgl.getLevel().dimension() : Level.OVERWORLD)) == Level.OVERWORLD) && Direction.NORTH == (getDirectionFromBlockState(blockstate))
				&& Direction.NORTH == (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x - 1, y + 0, z + 0))))) && (world.getBlockState(BlockPos.containing(x - 1, y + 0, z + 0))).getBlock() == Blocks.END_PORTAL_FRAME
				&& Direction.NORTH == (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 1, y + 0, z + 0))))) && (world.getBlockState(BlockPos.containing(x + 1, y + 0, z + 0))).getBlock() == Blocks.END_PORTAL_FRAME) {
			if (Direction.EAST == (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x - 2, y + 0, z - 3))))) && (world.getBlockState(BlockPos.containing(x - 2, y + 0, z - 3))).getBlock() == Blocks.END_PORTAL_FRAME
					&& Direction.EAST == (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x - 2, y + 0, z - 2))))) && (world.getBlockState(BlockPos.containing(x - 2, y + 0, z - 2))).getBlock() == Blocks.END_PORTAL_FRAME
					&& Direction.EAST == (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x - 2, y + 0, z - 1))))) && (world.getBlockState(BlockPos.containing(x - 2, y + 0, z - 1))).getBlock() == Blocks.END_PORTAL_FRAME
					&& Direction.SOUTH == (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x - 1, y + 0, z - 4))))) && (world.getBlockState(BlockPos.containing(x - 1, y + 0, z - 4))).getBlock() == Blocks.END_PORTAL_FRAME
					&& Direction.SOUTH == (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x - 0, y + 0, z - 4))))) && (world.getBlockState(BlockPos.containing(x - 0, y + 0, z - 4))).getBlock() == Blocks.END_PORTAL_FRAME
					&& Direction.SOUTH == (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 1, y + 0, z - 4))))) && (world.getBlockState(BlockPos.containing(x + 1, y + 0, z - 4))).getBlock() == Blocks.END_PORTAL_FRAME
					&& Direction.WEST == (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 2, y + 0, z - 3))))) && (world.getBlockState(BlockPos.containing(x + 2, y + 0, z - 3))).getBlock() == Blocks.END_PORTAL_FRAME
					&& Direction.WEST == (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 2, y + 0, z - 2))))) && (world.getBlockState(BlockPos.containing(x + 2, y + 0, z - 2))).getBlock() == Blocks.END_PORTAL_FRAME
					&& Direction.WEST == (getDirectionFromBlockState((world.getBlockState(BlockPos.containing(x + 2, y + 0, z - 1))))) && (world.getBlockState(BlockPos.containing(x + 2, y + 0, z - 1))).getBlock() == Blocks.END_PORTAL_FRAME) {
				world.setBlock(BlockPos.containing(x + 1, y + 0, z - 1), Blocks.DEEPSLATE.defaultBlockState(), 3);
				world.setBlock(BlockPos.containing(x + 0, y + 0, z - 1), Blocks.DEEPSLATE.defaultBlockState(), 3);
				world.setBlock(BlockPos.containing(x - 1, y + 0, z - 1), Blocks.DEEPSLATE.defaultBlockState(), 3);
				world.setBlock(BlockPos.containing(x + 1, y + 0, z - 2), Blocks.DEEPSLATE.defaultBlockState(), 3);
				world.setBlock(BlockPos.containing(x + 0, y + 0, z - 2), Blocks.DEEPSLATE.defaultBlockState(), 3);
				world.setBlock(BlockPos.containing(x - 1, y + 0, z - 2), Blocks.DEEPSLATE.defaultBlockState(), 3);
				world.setBlock(BlockPos.containing(x + 1, y + 0, z - 3), Blocks.DEEPSLATE.defaultBlockState(), 3);
				world.setBlock(BlockPos.containing(x + 0, y + 0, z - 3), Blocks.DEEPSLATE.defaultBlockState(), 3);
				world.setBlock(BlockPos.containing(x - 1, y + 0, z - 3), Blocks.DEEPSLATE.defaultBlockState(), 3);
			}
		}
	}

	private static Direction getDirectionFromBlockState(BlockState blockState) {
		if (getPropertyByName(blockState, "facing") instanceof EnumProperty ep && ep.getValueClass() == Direction.class)
			return (Direction) blockState.getValue(ep);
		if (getPropertyByName(blockState, "axis") instanceof EnumProperty ep && ep.getValueClass() == Direction.Axis.class)
			return Direction.fromAxisAndDirection((Direction.Axis) blockState.getValue(ep), Direction.AxisDirection.POSITIVE);
		return Direction.NORTH;
	}

	private static Property<?> getPropertyByName(BlockState state, String name) {
		for (Property<?> property : state.getProperties()) {
			if (property.getName().equals(name)) {
				return property;
			}
		}
		return null;
	}
}