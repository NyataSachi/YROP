package net.mcreator.yourrequestourproblem.client;

import net.mcreator.yourrequestourproblem.YourRequestOurProblemMod;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RegisterDebugRenderersEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterRenderers;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import net.mcreator.yourrequestourproblem.init.YourRequestOurProblemModBlockEntities;
import net.mcreator.yourrequestourproblem.client.renderer.BigWormPathTargetDebug;
//import net.mcreator.yourrequestourproblem.block.entity.CustomEndBlockEntity;
import net.mcreator.yourrequestourproblem.client.renderer.blockentity.CustomEndRenderer;

@EventBusSubscriber(modid = YourRequestOurProblemMod.MODID, value = Dist.CLIENT)
public class RendererRegister {
	@SubscribeEvent
	public static void registerDebugRenderersEvent(RegisterDebugRenderersEvent event) {
		event.register(BigWormPathTargetDebug::new);
	}
	@SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(
            YourRequestOurProblemModBlockEntities.B_BLOCK.get(),
            CustomEndRenderer::new
        );
    }
}