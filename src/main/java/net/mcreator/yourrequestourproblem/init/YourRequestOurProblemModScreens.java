/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.yourrequestourproblem.init;

import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.yourrequestourproblem.client.gui.GeUIScreen;

@EventBusSubscriber(Dist.CLIENT)
public class YourRequestOurProblemModScreens {
	@SubscribeEvent
	public static void clientLoad(RegisterMenuScreensEvent event) {
		event.register(YourRequestOurProblemModMenus.GE_UI.get(), GeUIScreen::new);
	}

	public interface ScreenAccessor {
		void updateMenuState(int elementType, String name, Object elementState);
	}
}