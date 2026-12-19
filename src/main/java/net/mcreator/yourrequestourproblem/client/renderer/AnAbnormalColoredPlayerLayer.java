package net.mcreator.yourrequestourproblem.client.renderer;

import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.api.distmarker.Dist;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import java.util.function.Function;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.client.renderer.rendertype.RenderTypes;

import net.mcreator.yourrequestourproblem.client.model.Modelbig_worm_head;
import net.minecraft.client.model.EntityModel;

@EventBusSubscriber(Dist.CLIENT)
public class AnAbnormalColoredPlayerLayer<S extends AvatarRenderState, M extends PlayerModel> extends RenderLayer<S, M> {
	public AnAbnormalColoredPlayerLayer(
            RenderLayerParent<S, M> parent) {
        super(parent);
	}
    
	@Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector,
                       int lightCoords, S state, float yRot, float xRot) {
        collector.submitModel(
		    this.getParentModel(),
		    state,
		    poseStack,
		    RenderTypes.entityTranslucent(state.skin.body().texturePath()),
		    lightCoords,
		    0,
		    0xffff0000,
		    null,
		    state.outlineColor,
		    null
		);
    }
    @SubscribeEvent
	public static void addPlayerLayers(EntityRenderersEvent.AddLayers event) {
		for (PlayerModelType type : event.getSkins()) {
		    AvatarRenderer<AbstractClientPlayer> renderer =
		        event.getPlayerRenderer(type);
		    if (renderer != null) {
		        renderer.addLayer(
		            new AnAbnormalColoredPlayerLayer<>(renderer)
		        );
		    }
		}
	}
}