/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.yourrequestourproblem.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;

import net.mcreator.yourrequestourproblem.client.renderer.CirclatingMobRenderer;
import net.mcreator.yourrequestourproblem.client.renderer.BlankMobRenderer;
import net.mcreator.yourrequestourproblem.client.renderer.BigWormSegmentRenderer;
import net.mcreator.yourrequestourproblem.client.renderer.BigWormHeadRenderer;
import net.mcreator.yourrequestourproblem.client.renderer.AmaRenderer;

@EventBusSubscriber(Dist.CLIENT)
public class YourRequestOurProblemModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(YourRequestOurProblemModEntities.AMA.get(), AmaRenderer::new);
		event.registerEntityRenderer(YourRequestOurProblemModEntities.BIG_WORM_HEAD.get(), BigWormHeadRenderer::new);
		event.registerEntityRenderer(YourRequestOurProblemModEntities.BIG_WORM_SEGMENT.get(), BigWormSegmentRenderer::new);
		event.registerEntityRenderer(YourRequestOurProblemModEntities.ASDASDAS.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(YourRequestOurProblemModEntities.CIRCLATING_MOB.get(), CirclatingMobRenderer::new);
		event.registerEntityRenderer(YourRequestOurProblemModEntities.BLANK_MOB.get(), BlankMobRenderer::new);
	}
}