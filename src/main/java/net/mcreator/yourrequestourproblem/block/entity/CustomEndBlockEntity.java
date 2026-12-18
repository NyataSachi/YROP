package net.mcreator.yourrequestourproblem.block.entity;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.mcreator.yourrequestourproblem.init.YourRequestOurProblemModBlockEntities;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.core.Direction.Axis;

public class CustomEndBlockEntity extends BlockEntity {
	protected CustomEndBlockEntity(BlockEntityType<?> type, BlockPos worldPosition, BlockState blockState) {
        super(type, worldPosition, blockState);
    }
    
	public CustomEndBlockEntity(BlockPos position, BlockState state) {
		super(YourRequestOurProblemModBlockEntities.CUSTOM_END.get(), position, state);
	}
	public boolean shouldRenderFace(Direction direction) {
        return true;
    }
}