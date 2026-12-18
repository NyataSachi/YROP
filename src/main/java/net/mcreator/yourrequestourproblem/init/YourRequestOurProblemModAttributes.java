/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.yourrequestourproblem.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraft.world.entity.ai.attributes.DefaultAttributes;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.yourrequestourproblem.YourRequestOurProblemMod;

import java.util.stream.Collectors;
import java.util.List;

@EventBusSubscriber
public class YourRequestOurProblemModAttributes {
	public static final DeferredRegister<Attribute> REGISTRY = DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, YourRequestOurProblemMod.MODID);
	public static final DeferredHolder<Attribute, Attribute> FORAGING = REGISTRY.register("foraging", () -> new RangedAttribute("attribute.your_request_our_problem.foraging", 0d, 0d, 100d).setSyncable(true));

	@SubscribeEvent
	public static void addAttributes(EntityAttributeModificationEvent event) {
		List.of(YourRequestOurProblemModEntities.AMA.get()).stream().filter(DefaultAttributes::hasSupplier).map(entityType -> (EntityType<? extends LivingEntity>) entityType).collect(Collectors.toList())
				.forEach(entity -> event.add(entity, FORAGING));
	}
}