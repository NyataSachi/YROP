/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.yourrequestourproblem.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.yourrequestourproblem.client.model.Modelserpent_segment;
import net.mcreator.yourrequestourproblem.client.model.Modelserpent_head;
import net.mcreator.yourrequestourproblem.client.model.Modelbig_worm_segment;
import net.mcreator.yourrequestourproblem.client.model.Modelbig_worm_head;

@EventBusSubscriber(Dist.CLIENT)
public class YourRequestOurProblemModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(Modelserpent_segment.LAYER_LOCATION, Modelserpent_segment::createBodyLayer);
		event.registerLayerDefinition(Modelbig_worm_head.LAYER_LOCATION, Modelbig_worm_head::createBodyLayer);
		event.registerLayerDefinition(Modelbig_worm_segment.LAYER_LOCATION, Modelbig_worm_segment::createBodyLayer);
		event.registerLayerDefinition(Modelserpent_head.LAYER_LOCATION, Modelserpent_head::createBodyLayer);
	}
}