package net.mcreator.yourrequestourproblem.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.yourrequestourproblem.entity.BigWormHeadEntity;
import net.mcreator.yourrequestourproblem.client.model.Modelserpent_head;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.util.context.ContextKey;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.animation.AnimationDefinition;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.renderstate.RegisterRenderStateModifiersEvent;
import net.neoforged.api.distmarker.Dist;
import net.mcreator.yourrequestourproblem.client.model.animations.serpent_headAnimation;
import java.util.Map;

public class BigWormHeadRenderer extends MobRenderer<BigWormHeadEntity, LivingEntityRenderState, Modelserpent_head> {
	private final Identifier entityTexture = Identifier.parse("your_request_our_problem:textures/entities/serpent_head.png");

	public BigWormHeadRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modelserpent_head.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(BigWormHeadEntity entity, LivingEntityRenderState state, float partialTicks) {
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
	private static final class AnimatedModel extends Modelserpent_head {
		private final KeyframeAnimation keyframeAnimation0;
		private final KeyframeAnimation keyframeAnimation1;
		private final KeyframeAnimation keyframeAnimation2;

		public AnimatedModel(ModelPart root) {
			super(root);
			this.keyframeAnimation0 = safeBake(serpent_headAnimation.bite_1);
			this.keyframeAnimation1 = safeBake(serpent_headAnimation.charge_loop_1);
			this.keyframeAnimation2 = safeBake(serpent_headAnimation.charge_end);
		}

		private KeyframeAnimation safeBake(AnimationDefinition source) {
			try {
				return source.bake(root);
			} catch (IllegalArgumentException e) {
				return new AnimationDefinition(0, false, Map.of()).bake(root);
			}
		}

		@Override
		public void setupAnim(LivingEntityRenderState state) {
			this.root().getAllParts().forEach(ModelPart::resetPose);
			BigWormHeadEntity entity = state.getRenderData(ENTITY_KEY);
			this.keyframeAnimation0.apply(entity.animationState0, state.ageInTicks, 1f);
			this.keyframeAnimation1.apply(entity.animationState1, state.ageInTicks, 1f);
			this.keyframeAnimation2.apply(entity.animationState2, state.ageInTicks, 1f);
			super.setupAnim(state);
		}
	}
	public static final ContextKey<BigWormHeadEntity> ENTITY_KEY = new ContextKey<>(Identifier.parse("your_request_our_problem:big_worm_head_entity"));

	@EventBusSubscriber(Dist.CLIENT)
	public static class EntityStateAdder {
		@SubscribeEvent
		private static void registerRenderStateModifiersEvent(RegisterRenderStateModifiersEvent event) {
			event.registerEntityModifier(BigWormHeadRenderer.class, (entity, state) -> state.setRenderData(ENTITY_KEY, entity));
		}
	}
}