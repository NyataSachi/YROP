package net.mcreator.yourrequestourproblem.client.renderer.blockentity;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.api.distmarker.Dist;

@EventBusSubscriber(value = Dist.CLIENT)
public class CustomEndRenderPipelines {
    private static final Identifier PIPELINE_ID = Identifier.fromNamespaceAndPath("your_request_our_problem", "custom_end_portal");
    private static final Identifier VERTEX_SHADER = Identifier.fromNamespaceAndPath("your_request_our_problem", "core/custom_end");
    private static final Identifier FRAGMENT_SHADER = Identifier.fromNamespaceAndPath("your_request_our_problem", "core/custom_end");

    public static final RenderPipeline CUSTOM_END_PORTAL = RenderPipelines.END_PORTAL.toBuilder()
        .withLocation(PIPELINE_ID)
        .withVertexShader(VERTEX_SHADER)
        .withFragmentShader(FRAGMENT_SHADER)
        .build();

    public static final RenderType CUSTOM_END_PORTAL_TYPE = RenderType.create(
        "custom_end_portal",
        RenderSetup.builder(CUSTOM_END_PORTAL)
            .withTexture("Sampler0", Identifier.fromNamespaceAndPath("your_request_our_problem", "textures/custom_end.png"))
            .withTexture("Sampler1", Identifier.fromNamespaceAndPath("your_request_our_problem", "textures/entities/custom_end.png"))
            .createRenderSetup()
    );

    @SubscribeEvent
    public static void registerPipelines(RegisterRenderPipelinesEvent event) {
        event.registerPipeline(CUSTOM_END_PORTAL);
    }
}