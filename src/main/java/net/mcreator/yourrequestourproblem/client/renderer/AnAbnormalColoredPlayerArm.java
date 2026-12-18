package net.mcreator.yourrequestourproblem.client.renderer;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderArmEvent;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.HumanoidArm;
import net.neoforged.api.distmarker.Dist;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.texture.OverlayTexture;


@EventBusSubscriber(Dist.CLIENT)
public class AnAbnormalColoredPlayerArm {

	@SubscribeEvent
	public static void onRenderArm(RenderArmEvent event) {
		Minecraft minecraft = Minecraft.getInstance();

		AvatarRenderer<AbstractClientPlayer> renderer =
	    (AvatarRenderer<AbstractClientPlayer>) minecraft
	        .getEntityRenderDispatcher()
	        .getRenderer(event.getPlayer());
	    AvatarRenderState state = renderer.createRenderState();
			renderer.extractRenderState(event.getPlayer(), state, 0);
		    
	    PoseStack poseStack = event.getPoseStack();
        SubmitNodeCollector submitNodeCollector = event.getSubmitNodeCollector();
        int packedLight = event.getPackedLight();
        PlayerModel model = renderer.getModel();
        ModelPart armModel = model.getArm(event.getArm());
        Identifier texture = state.skin.body().texturePath();
        //System.out.println("Visible: " + armModel.visible);
		//System.out.println("X: " + armModel.xRot + ", Y: " + armModel.yRot + ", Z: " + armModel.zRot);
		//System.out.println("Position: " + armModel.x + ", " + armModel.y + ", " + armModel.z);

        //System.out.println(packedLight);
		
        submitNodeCollector.submitModelPart(
		    armModel,
		    poseStack,
		    RenderTypes.entityTranslucent(texture),
		    packedLight,
		    OverlayTexture.NO_OVERLAY,
		    null,
		    0xffff0000, // Color
		    null
		);
		
	}
}