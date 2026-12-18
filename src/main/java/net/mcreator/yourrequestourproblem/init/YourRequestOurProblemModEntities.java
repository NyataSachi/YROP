/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.yourrequestourproblem.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import net.mcreator.yourrequestourproblem.entity.*;
import net.mcreator.yourrequestourproblem.YourRequestOurProblemMod;

@EventBusSubscriber
public class YourRequestOurProblemModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, YourRequestOurProblemMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<AmaEntity>> AMA = register("ama", EntityType.Builder.<AmaEntity>of(AmaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

			.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<BigWormHeadEntity>> BIG_WORM_HEAD = register("big_worm_head",
			EntityType.Builder.<BigWormHeadEntity>of(BigWormHeadEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(1f, 1f));
	public static final DeferredHolder<EntityType<?>, EntityType<BigWormSegmentEntity>> BIG_WORM_SEGMENT = register("big_worm_segment",
			EntityType.Builder.<BigWormSegmentEntity>of(BigWormSegmentEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(1.6f, 0.8f));
	public static final DeferredHolder<EntityType<?>, EntityType<AsdasdasEntity>> ASDASDAS = register("asdasdas",
			EntityType.Builder.<AsdasdasEntity>of(AsdasdasEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<CirclatingMobEntity>> CIRCLATING_MOB = register("circlating_mob",
			EntityType.Builder.<CirclatingMobEntity>of(CirclatingMobEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.9f, 0.9f));
	public static final DeferredHolder<EntityType<?>, EntityType<BlankMobEntity>> BLANK_MOB = register("blank_mob",
			EntityType.Builder.<BlankMobEntity>of(BlankMobEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3)

					.notInPeaceful().sized(0.6f, 1.8f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(YourRequestOurProblemMod.MODID, registryname))));
	}

	@SubscribeEvent
	public static void init(RegisterSpawnPlacementsEvent event) {
		AmaEntity.init(event);
		BigWormHeadEntity.init(event);
		BigWormSegmentEntity.init(event);
		CirclatingMobEntity.init(event);
		BlankMobEntity.init(event);
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(AMA.get(), AmaEntity.createAttributes().build());
		event.put(BIG_WORM_HEAD.get(), BigWormHeadEntity.createAttributes().build());
		event.put(BIG_WORM_SEGMENT.get(), BigWormSegmentEntity.createAttributes().build());
		event.put(CIRCLATING_MOB.get(), CirclatingMobEntity.createAttributes().build());
		event.put(BLANK_MOB.get(), BlankMobEntity.createAttributes().build());
	}
}