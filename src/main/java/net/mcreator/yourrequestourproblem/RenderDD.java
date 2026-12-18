package net.mcreator.yourrequestourproblem;

import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.RenderHandEvent;
import net.minecraft.world.InteractionHand;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.item.ItemStack;

@EventBusSubscriber(Dist.CLIENT)
public class RenderDD {

	@SubscribeEvent
	public static void onRenderHand(RenderHandEvent event) {
		InteractionHand hand = event.getHand();
        PoseStack poseStack = event.getPoseStack();
        SubmitNodeCollector submitNodeCollector = event.getSubmitNodeCollector();
        int packedLight = event.getPackedLight();
        float partialTick = event.getPartialTick();
        float interpolatedPitch = event.getInterpolatedPitch();
        float swingProgress = event.getSwingProgress();
        float equipProgress = event.getEquipProgress();
        ItemStack stack = event.getItemStack();

        
	}
}