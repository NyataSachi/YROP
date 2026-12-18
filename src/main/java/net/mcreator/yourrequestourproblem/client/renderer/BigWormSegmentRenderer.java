package net.mcreator.yourrequestourproblem.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.yourrequestourproblem.entity.BigWormSegmentEntity;
import net.mcreator.yourrequestourproblem.client.model.Modelserpent_segment;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import com.mojang.blaze3d.vertex.PoseStack;


public class BigWormSegmentRenderer extends LivingEntityRenderer<BigWormSegmentEntity, LivingEntityRenderState, Modelserpent_segment> {
	private final Identifier entityTexture = Identifier.parse("your_request_our_problem:textures/entities/serpent_segment.png");

	public BigWormSegmentRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelserpent_segment(context.bakeLayer(Modelserpent_segment.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}
	@Override
	protected boolean shouldShowName(BigWormSegmentEntity entity, double distanceToCameraSq) {
	    return false;
	}

	@Override
	public void extractRenderState(BigWormSegmentEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(2, 2, 2);
	}
}