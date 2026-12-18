package net.mcreator.yourrequestourproblem.client.renderer;

import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.RenderLivingEvent;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.neoforged.bus.api.SubscribeEvent;
import net.minecraft.resources.Identifier;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.texture.DynamicTexture;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.util.ARGB;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.client.model.Model;
import java.util.function.Function;

@EventBusSubscriber(Dist.CLIENT)
public class AnAbnormalColoredRenderer<S extends LivingEntityRenderState, M extends EntityModel<S>> extends RenderLayer<S, M> {
	private final Function<S, Identifier> textureGetter;
	
     public AnAbnormalColoredRenderer(
            RenderLayerParent<S, M> parent,
            Function<S, Identifier> textureGetter) {
        super(parent);
        this.textureGetter = textureGetter;
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector,
                       int lightCoords, S state, float yRot, float xRot) {

        collector.submitModel(
            this.getParentModel(),
            state,
            poseStack,
            RenderTypes.entityCutout(textureGetter.apply(state)),
            lightCoords,
            0x000A0000,
            0xff00d5ff, // Color
            null,
            state.outlineColor,
            null
        );
    }
    @SubscribeEvent
    public static void addLayers(EntityRenderersEvent.AddLayers event) {
        for (EntityType<?> entityType : event.getEntityTypes()) {
            EntityRenderer<?, ?> renderer = event.getRenderer(entityType);

            if (renderer instanceof LivingEntityRenderer<?, ?, ?> livingRenderer) {
                addLayer(livingRenderer);
            }
        }
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void addLayer(LivingEntityRenderer renderer) {
        renderer.addLayer(new AnAbnormalColoredRenderer<>(renderer, renderer::getTextureLocation));
    }
}