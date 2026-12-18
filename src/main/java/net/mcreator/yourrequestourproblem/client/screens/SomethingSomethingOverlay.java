package net.mcreator.yourrequestourproblem.client.screens;

import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.Minecraft;

import net.mcreator.yourrequestourproblem.client.SkyCapture;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;

@EventBusSubscriber(Dist.CLIENT)
public class SomethingSomethingOverlay {
	private static final Identifier IMAGE_0 = Identifier.parse("your_request_our_problem:textures/dynamic/sky.png");

	@SubscribeEvent
	public static void onRenderGui(RenderGuiEvent.Post event) {
	    if (!SkyCapture.isReady()) return;
	
	    event.getGuiGraphics().blit(
	        SkyCapture.getTestTarget().getColorTextureView(),
	        RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST),
	        0, 0, 320, 180,
	        0.0F, 1.0F, 0.0F, 1.0F
	    );
	}
}