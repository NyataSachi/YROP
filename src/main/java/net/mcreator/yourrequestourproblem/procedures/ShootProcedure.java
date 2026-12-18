package net.mcreator.yourrequestourproblem.procedures;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.InteractionHand;
import net.minecraft.resources.Identifier;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.chat.Component;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.core.SectionPos;

import net.mcreator.yourrequestourproblem.YourRequestOurProblemMod;

import javax.annotation.Nullable;

@EventBusSubscriber(Dist.CLIENT)
public class ShootProcedure {
	@SubscribeEvent
	public static void onRightClick(PlayerInteractEvent.RightClickEmpty event) {
		if (event.getHand() != InteractionHand.MAIN_HAND)
			return;
		ClientPacketDistributor.sendToServer(new ShootMessage());
		execute();
	}

	@EventBusSubscriber
	public record ShootMessage() implements CustomPacketPayload {
		public static final Type<ShootMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(YourRequestOurProblemMod.MODID, "procedure_shoot"));
		public static final StreamCodec<RegistryFriendlyByteBuf, ShootMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, ShootMessage message) -> {
		}, (RegistryFriendlyByteBuf buffer) -> new ShootMessage());

		@Override
		public Type<ShootMessage> type() {
			return TYPE;
		}

		public static void handleData(final ShootMessage message, final IPayloadContext context) {
			if (context.flow() == PacketFlow.SERVERBOUND) {
				context.enqueueWork(() -> {
					if (!context.player().level().getChunkSource().hasChunk(SectionPos.blockToSectionCoord(context.player().getX()), SectionPos.blockToSectionCoord(context.player().getZ())))
						return;
					execute();
				}).exceptionally(e -> {
					context.connection().disconnect(Component.literal(e.getMessage()));
					return null;
				});
			}
		}

		@SubscribeEvent
		public static void registerMessage(FMLCommonSetupEvent event) {
			YourRequestOurProblemMod.addNetworkMessage(ShootMessage.TYPE, ShootMessage.STREAM_CODEC, ShootMessage::handleData);
		}
	}

	public static void execute() {
		execute(null);
	}

	private static void execute(@Nullable Event event) {
	}
}