/*
 * The code of this mod element is always locked.
 *
 * You can register new events in this class too.
 *
 * If you want to make a plain independent class, create it using
 * Project Browser -> New... and make sure to make the class
 * outside net.mcreator.yourrequestourproblem as this package is managed by MCreator.
 *
 * If you change workspace package, modid or prefix, you will need
 * to manually adapt this file to these changes or remake it.
 *
 * This class will be added in the mod root package.
*/
package net.mcreator.yourrequestourproblem;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import javax.annotation.Nullable;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.RandomSource;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import java.lang.reflect.Array;
import net.minecraft.world.level.block.entity.BlockEntity;
import java.util.Collections;

public class BlockShatter {
	public final List<BlockPos> positions = new ArrayList<>();
	public final List<BlockState> blocks = new ArrayList<>();
	public final List<BlockPos> lastPos = new ArrayList<>();
	public final int radius = 16;
	@Nullable
	public Entity caller;
	public BlockPos center;
	public Level world;
	public int delayTicks = 1;
	private int delayCounter = 0;
	private int nextIndex = 0;
	public boolean placementComplete = false;
	private final RandomSource random = RandomSource.create();
	private final List<Integer> remaining = new ArrayList<>();
	public int minBatchSize = 6;
	public int maxBatchSize = 20;
	public boolean reverting = false;
	private final List<Integer> restoreRemaining = new ArrayList<>();
	public boolean revertComplete = false;
	public boolean placing = false;

	public void scan(Level level, double x, double y, double z, @Nullable Entity entity) {
		int _x = (int)x;
		int _y = (int)y;
		int _z = (int)z;
		world = level;
		if(entity != null) {
			center = entity.blockPosition();
		}
		else {
			center = BlockPos.containing(x, y, z);
		}
		
		for (int sx = -radius; sx <= radius; sx++)
		for (int sy = -radius; sy <= radius; sy++)
		for (int sz = -radius; sz <= radius; sz++) {
		    if (sx * sx + sy * sy + sz * sz > radius * radius) continue;
		    BlockPos pos = center.offset(sx, sy, sz);
		    BlockState state = level.getBlockState(pos);
		    if(shouldSkip(pos, state, level)) continue;
		
		    positions.add(pos.immutable());
		    blocks.add(state);
		}
		List<Integer> order = new ArrayList<>();
		for (int i = 0; i < positions.size(); i++) order.add(i);
		Collections.shuffle(order);
		List<BlockPos> shuffledPositions = new ArrayList<>();
		List<BlockState> shuffledBlocks = new ArrayList<>();
		for (int i : order) {
		    shuffledPositions.add(positions.get(i));
		    shuffledBlocks.add(blocks.get(i));
		}
		positions.clear();
		positions.addAll(shuffledPositions);
		blocks.clear();
		blocks.addAll(shuffledBlocks);
		remaining.clear();
		for (int i = 0; i < positions.size(); i++) remaining.add(i);
		placementComplete = remaining.isEmpty();
		//replaceBlocks();
	}
	public void tickPlacement() {
	    if (world == null) return;
	    if (reverting) {
	        tickRevert();
	        return;
	    }
	    if (placementComplete) return;
	    if (++delayCounter < delayTicks) return;
	    delayCounter = 0;
	
	    if (remaining.isEmpty()) {
	        placementComplete = true;
	        placing = false;
	        return;
	    }
	    else {
	    	placing = true;
	    }
	
	    int batchSize = Math.min(remaining.size(), random.nextInt(minBatchSize, maxBatchSize + 1));
	    for (int n = 0; n < batchSize && !remaining.isEmpty(); n++) {
	        int selected = random.nextInt(remaining.size());
	        int index = remaining.remove(selected);
	        BlockPos pos = positions.get(index);
	
	        BlockState replacement = BuiltInRegistries.BLOCK
	            .getRandomElementOf(BlockTags.create(Identifier.parse("your_request_our_problem:shatter_blocks")), random)
	            .map(holder -> holder.value().defaultBlockState())
	            .orElse(Blocks.AIR.defaultBlockState());
	
	        world.setBlock(pos, replacement, 3);
	    }
	}
	public void startRevert() {
	    if (reverting || positions.isEmpty()) return;
	    reverting = true;
	    revertComplete = false;
	    delayCounter = 0;
	    restoreRemaining.clear();
	    for (int i = 0; i < positions.size(); i++) restoreRemaining.add(i);
	    lastPos.clear();
	    lastPos.add(center);
	}
	private void tickRevert() {
	    if (++delayCounter < delayTicks) return;
	    delayCounter = 0;
	
	    if (restoreRemaining.isEmpty()) {
	        reverting = false;
	        revertComplete = true;
	        placementComplete = true;
	        positions.clear();
	        blocks.clear();
	        lastPos.clear();
	        return;
	    }
	
	    BlockPos last = lastPos.isEmpty() ? center : lastPos.get(lastPos.size() - 1);
	    int batchSize = Math.min(restoreRemaining.size(), random.nextInt(minBatchSize, maxBatchSize + 1));
	
	    for (int n = 0; n < batchSize && !restoreRemaining.isEmpty(); n++) {
	        List<Integer> nearby = new ArrayList<>();
	        for (int i : restoreRemaining) {
	            if (positions.get(i).distSqr(last) <= 16 * 16) nearby.add(i);
	        }
	
	        List<Integer> choices = nearby.isEmpty() ? restoreRemaining : nearby;
	        int index = choices.get(random.nextInt(choices.size()));
	        BlockPos pos = positions.get(index);
	
	        world.setBlock(pos, blocks.get(index), 3);
	        restoreRemaining.remove(Integer.valueOf(index));
	        last = pos;
	    }
	
	    lastPos.clear();
	    lastPos.add(last);
	}
	private boolean shouldSkip(BlockPos pos, BlockState state, Level level) {
		if (!level.isLoaded(pos)) return true;
		if (level.getBlockEntity(pos) != null) return true;
		if (state.isAir()) return true;
		if (!canContactWith(pos, level)) return true;
		return false;
	}
	private boolean canContactWith(BlockPos pos, Level level) {
		if (level.getBlockState(pos.north()).is(BlockTags.create(Identifier.parse("your_request_our_problem:shatter_blocks_surround_whitelist")))) {
			return true;
		}
		else if (level.getBlockState(pos.south()).is(BlockTags.create(Identifier.parse("your_request_our_problem:shatter_blocks_surround_whitelist")))) {
			return true;
		}
		else if (level.getBlockState(pos.east()).is(BlockTags.create(Identifier.parse("your_request_our_problem:shatter_blocks_surround_whitelist")))) {
			return true;
		}
		else if (level.getBlockState(pos.west()).is(BlockTags.create(Identifier.parse("your_request_our_problem:shatter_blocks_surround_whitelist")))) {
			return true;
		}
		else if (level.getBlockState(pos.above()).is(BlockTags.create(Identifier.parse("your_request_our_problem:shatter_blocks_surround_whitelist")))) {
			return true;
		}
		else if (level.getBlockState(pos.below()).is(BlockTags.create(Identifier.parse("your_request_our_problem:shatter_blocks_surround_whitelist")))) {
			return true;
		}
		else if (level.getBlockEntity(pos.above()) != null) {
			return true;
		}
		return false;
	}
}