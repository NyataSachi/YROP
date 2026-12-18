package net.mcreator.yourrequestourproblem.client.gui;

import net.neoforged.neoforge.client.network.ClientPacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import net.mcreator.yourrequestourproblem.world.inventory.GeUIMenu;
import net.mcreator.yourrequestourproblem.network.GeUIButtonMessage;
import net.mcreator.yourrequestourproblem.init.YourRequestOurProblemModScreens;
import net.mcreator.yourrequestourproblem.client.SkyCapture;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;

public class GeUIScreen extends AbstractContainerScreen<GeUIMenu> implements YourRequestOurProblemModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_click;
	private static final Identifier BACKGROUND = Identifier.parse("your_request_our_problem:textures/screens/ge_ui.png");
	private static final Identifier IMAGE_0 = Identifier.parse("your_request_our_problem:textures/dynamic/sky.png");


	public GeUIScreen(GeUIMenu container, Inventory inventory, Component text) {
		super(container, inventory, text, 176, 166);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		guiGraphics.blit(
		    SkyCapture.getTestTarget().getColorTextureView(),
		    Minecraft.getInstance().getTextureManager().getTexture(SkyCapture.SKY_TEXTURE).getSampler(),
		    0, 0, 320, 180,
		    0.0F, 1.0F, 0.0F, 1.0F
		);
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		int key = InputConstants.getKey(event).getValue();
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(event);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
	}

	@Override
	public void init() {
		super.init();
		button_click = Button.builder(Component.translatable("gui.your_request_our_problem.ge_ui.button_click"), e -> {
			int x = GeUIScreen.this.x;
			int y = GeUIScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new GeUIButtonMessage(0, x, y, z));
				GeUIButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 62, this.topPos + 60, 50, 20).build();
		this.addRenderableWidget(button_click);
	}
}