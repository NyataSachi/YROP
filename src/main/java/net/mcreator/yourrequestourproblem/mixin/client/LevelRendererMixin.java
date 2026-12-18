package net.mcreator.yourrequestourproblem.mixin.client;

import com.mojang.blaze3d.framegraph.FrameGraphBuilder;
import com.mojang.blaze3d.framegraph.FramePass;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.resource.ResourceHandle;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.buffers.GpuBufferSlice;

import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LevelTargetBundle;

import net.mcreator.yourrequestourproblem.client.SkyCapture;

import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.List;
import java.util.ArrayList;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.textures.GpuTextureView;

@Mixin(LevelRenderer.class)
public abstract class LevelRendererMixin {
	@Shadow @Final private LevelTargetBundle targets;
	
	@Inject(
	    method = "addSkyPass(Lcom/mojang/blaze3d/framegraph/FrameGraphBuilder;Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Matrix4fc;)V",
	    at = @At("TAIL")
	)
	private void captureSky(
	    FrameGraphBuilder frame,
	    CameraRenderState cameraState,
	    GpuBufferSlice skyFog,
	    Matrix4fc modelViewMatrix,
	    CallbackInfo ci
	) {
	    SkyCapture.resize();
	
	    ResourceHandle<RenderTarget> sourceHandle = targets.main;
	
	    FramePass capturePass = frame.addPass("your_request_our_problem_sky_capture");
	    capturePass.reads(sourceHandle);
	    capturePass.disableCulling();
	
	    capturePass.executes(() -> {
		    GpuTexture source = sourceHandle.get().getColorTexture();
		    GpuTexture destination = SkyCapture.getTestTarget().getColorTexture();
		
		    if (source == null || destination == null) return;
		
		    RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(
		        source, destination, 0, 0, 0, 0, 0, 854, 480
		    );
		});
	}
}