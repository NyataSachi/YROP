package net.mcreator.yourrequestourproblem.client.renderer.blockentity;

import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.RenderPipelines;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class CustomEndRenderTypes {
    public static final Identifier CUSTOM_TEXTURE = Identifier.fromNamespaceAndPath(
        "your_request_our_problem", "textures/custom_end.png"
    );
    public static final Identifier END_PORTAL = Identifier.fromNamespaceAndPath("your_request_our_problem", "textures/entities/custom_end.png");

    private static final RenderType CUSTOM_END_PORTAL = RenderType.create(
        "custom_end_portal",
        RenderSetup.builder(RenderPipelines.END_PORTAL)
            .withTexture("Sampler0", CUSTOM_TEXTURE)
            .withTexture("Sampler1", END_PORTAL)
            .createRenderSetup()
    );

    public static RenderType customEndPortal() {
        return CUSTOM_END_PORTAL;
    }
}