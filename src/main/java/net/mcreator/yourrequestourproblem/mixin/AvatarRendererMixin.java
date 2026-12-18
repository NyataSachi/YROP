package net.mcreator.yourrequestourproblem.mixin;

import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.resources.Identifier;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;

@Mixin(AvatarRenderer.class)
public abstract class AvatarRendererMixin {
    @Inject(method = "renderHand", at = @At("TAIL"))
    private void addColoredArm(
        PoseStack poseStack,
        SubmitNodeCollector collector,
        int lightCoords,
        Identifier skinTexture,
        ModelPart arm,
        boolean hasSleeve,
        CallbackInfo ci
    ) {
        collector.submitModelPart(
            arm,
            poseStack,
            RenderTypes.entityTranslucent(skinTexture),
            lightCoords,
            OverlayTexture.NO_OVERLAY,
            null,
            0xff00FF00, // Color
            null
        );
    }
}