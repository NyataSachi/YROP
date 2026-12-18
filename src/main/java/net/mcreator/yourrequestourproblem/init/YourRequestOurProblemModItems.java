/*
*    MCreator note: This file will be REGENERATED on each build.
*/
package net.mcreator.yourrequestourproblem.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.yourrequestourproblem.item.ShatterActivaterItem;
import net.mcreator.yourrequestourproblem.YourRequestOurProblemMod;

import java.util.function.Function;

public class YourRequestOurProblemModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(YourRequestOurProblemMod.MODID);
	public static final DeferredItem<Item> AMA_SPAWN_EGG;
	public static final DeferredItem<Item> TIGRT_SAPLING;
	public static final DeferredItem<Item> BIG_WORM_HEAD_SPAWN_EGG;
	public static final DeferredItem<Item> BIG_WORM_SEGMENT_SPAWN_EGG;
	public static final DeferredItem<Item> SHATTER_ACTIVATER;
	public static final DeferredItem<Item> B_BLOCK;
	public static final DeferredItem<Item> CIRCLATING_MOB_SPAWN_EGG;
	public static final DeferredItem<Item> BLANK_MOB_SPAWN_EGG;
	static {
		AMA_SPAWN_EGG = register("ama_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(YourRequestOurProblemModEntities.AMA.get())));
		TIGRT_SAPLING = block(YourRequestOurProblemModBlocks.TIGRT_SAPLING);
		BIG_WORM_HEAD_SPAWN_EGG = register("big_worm_head_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(YourRequestOurProblemModEntities.BIG_WORM_HEAD.get())));
		BIG_WORM_SEGMENT_SPAWN_EGG = register("big_worm_segment_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(YourRequestOurProblemModEntities.BIG_WORM_SEGMENT.get())));
		SHATTER_ACTIVATER = register("shatter_activater", ShatterActivaterItem::new);
		B_BLOCK = block(YourRequestOurProblemModBlocks.B_BLOCK);
		CIRCLATING_MOB_SPAWN_EGG = register("circlating_mob_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(YourRequestOurProblemModEntities.CIRCLATING_MOB.get())));
		BLANK_MOB_SPAWN_EGG = register("blank_mob_spawn_egg", properties -> new SpawnEggItem(properties.spawnEgg(YourRequestOurProblemModEntities.BLANK_MOB.get())));
	}
	// Start of user code block custom items
	public static final DeferredItem<Item> CUSTOM_END;
	static {
		CUSTOM_END = block(YourRequestOurProblemModBlocks.CUSTOM_END);
	}

	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, Item.Properties::new);
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.registerItem(block.getId().getPath(), prop -> new BlockItem(block.get(), prop), () -> properties);
	}
}