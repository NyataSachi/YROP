/*
*    MCreator note: This file will be REGENERATED on each build.
*/
package net.mcreator.yourrequestourproblem.init;

import net.neoforged.neoforge.transfer.item.WorldlyContainerWrapper;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.yourrequestourproblem.block.entity.TigrtSaplingBlockEntity;
import net.mcreator.yourrequestourproblem.block.entity.CustomEndBlockEntity;
import net.mcreator.yourrequestourproblem.block.entity.BBlockBlockEntity;
import net.mcreator.yourrequestourproblem.YourRequestOurProblemMod;

@EventBusSubscriber
public class YourRequestOurProblemModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, YourRequestOurProblemMod.MODID);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<TigrtSaplingBlockEntity>> TIGRT_SAPLING = register("tigrt_sapling", YourRequestOurProblemModBlocks.TIGRT_SAPLING, TigrtSaplingBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BBlockBlockEntity>> B_BLOCK = register("b_block", YourRequestOurProblemModBlocks.B_BLOCK, BBlockBlockEntity::new);
	// Start of user code block custom block entities
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CustomEndBlockEntity>> CUSTOM_END = register("custom_end", YourRequestOurProblemModBlocks.CUSTOM_END, CustomEndBlockEntity::new);

	// End of user code block custom block entities
	private static <T extends BlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> register(String registryname, DeferredHolder<Block, Block> block, BlockEntityType.BlockEntitySupplier<T> supplier) {
		return REGISTRY.register(registryname, () -> new BlockEntityType(supplier, block.get()));
	}

	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(Capabilities.Item.BLOCK, TIGRT_SAPLING.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, B_BLOCK.get(), WorldlyContainerWrapper::new);
	}
}