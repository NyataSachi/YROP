/*
*    MCreator note: This file will be REGENERATED on each build.
*/
package net.mcreator.yourrequestourproblem.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

import net.mcreator.yourrequestourproblem.block.TigrtSaplingBlock;
import net.mcreator.yourrequestourproblem.block.CustomEndBlock;
import net.mcreator.yourrequestourproblem.block.BBlockBlock;
import net.mcreator.yourrequestourproblem.YourRequestOurProblemMod;

import java.util.function.Function;

public class YourRequestOurProblemModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(YourRequestOurProblemMod.MODID);
	public static final DeferredBlock<Block> TIGRT_SAPLING;
	public static final DeferredBlock<Block> B_BLOCK;
	static {
		TIGRT_SAPLING = register("tigrt_sapling", TigrtSaplingBlock::new);
		B_BLOCK = register("b_block", BBlockBlock::new);
	}
	// Start of user code block custom blocks
	public static final DeferredBlock<Block> CUSTOM_END;
	static {
		CUSTOM_END = register("custom_end", CustomEndBlock::new);
	}

	// End of user code block custom blocks
	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier);
	}
}