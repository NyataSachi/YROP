package net.mcreator.yourrequestourproblem.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.animal.pig.PigModel;

import net.mcreator.yourrequestourproblem.entity.CirclatingMobEntity;

public class CirclatingMobRenderer extends MobRenderer<CirclatingMobEntity, LivingEntityRenderState, PigModel> {
	private final Identifier entityTexture = Identifier.parse("your_request_our_problem:textures/entities/drakon.png");

	public CirclatingMobRenderer(EntityRendererProvider.Context context) {
		super(context, new PigModel(context.bakeLayer(ModelLayers.PIG)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(CirclatingMobEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}