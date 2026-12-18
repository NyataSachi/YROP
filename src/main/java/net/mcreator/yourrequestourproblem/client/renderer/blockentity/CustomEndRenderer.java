package net.mcreator.yourrequestourproblem.client.renderer.blockentity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Transformation;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.joml.Vector3f;

import net.mcreator.yourrequestourproblem.block.entity.BBlockBlockEntity;
import net.mcreator.yourrequestourproblem.client.renderer.blockentity.AbstractCustomEndRenderer;
import net.mcreator.yourrequestourproblem.client.renderer.blockentity.CustomEndRenderState;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;


@OnlyIn(Dist.CLIENT)
public class CustomEndRenderer extends AbstractCustomEndRenderer<BBlockBlockEntity, CustomEndRenderState> {
    private static final float BOTTOM = 0.0F;
    private static final float TOP = 1.0F;
    public static final Transformation TRANSFORMATION = new Transformation(new Vector3f(0.0F, BOTTOM, 0.0F), null, new Vector3f(1.0F, TOP, 1.0F), null);
    
    public CustomEndRenderer(BlockEntityRendererProvider.Context context) {
    }

    public CustomEndRenderState createRenderState() {
        return new CustomEndRenderState();
    }

    public void submit(CustomEndRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.mulPose(TRANSFORMATION);
        submitCube(state.facesToShow, CustomEndRenderPipelines.CUSTOM_END_PORTAL_TYPE, poseStack, submitNodeCollector);
        poseStack.popPose();
    }
}