package net.mcreator.yourrequestourproblem.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;

public class SkyCapture {
    public static final Identifier SKY_TEXTURE = Identifier.fromNamespaceAndPath(
        "your_request_our_problem", "textures/dynamic/sky.png"
    );

    private static DynamicTexture texture;
    private static int width, height;
    private static RenderTarget testTarget;

    public static void initialize() {
        resize();
    }
    public static boolean isReady() {
	    return testTarget != null
	        && testTarget.getColorTextureView() != null;
	}

    public static void resize() {
	    Minecraft mc = Minecraft.getInstance();
	    int width = 854;
	    int height = 480;
	
	    if (testTarget != null) return;
	
	    testTarget = new TextureTarget("Sky Capture Test", width, height, false);
	}
	public static RenderTarget getTestTarget() {
	    return testTarget;
	}

    public static GpuTexture getGpuTexture() {
        return texture != null ? texture.getTexture() : null;
    }

    public static GpuTextureView getGpuTextureView() {
        return texture != null ? texture.getTextureView() : null;
    }

    public static void dispose() {
        if (texture == null) return;
        System.out.println("[SkyCapture] Disposed texture");
        Minecraft.getInstance().getTextureManager().release(SKY_TEXTURE);
        texture = null;
        width = height = 0;
    }
}