/*
 * The code of this mod element is always locked.
 *
 * You can register new events in this class too.
 *
 * If you want to make a plain independent class, create it using
 * Project Browser -> New... and make sure to make the class
 * outside net.mcreator.yourrequestourproblem as this package is managed by MCreator.
 *
 * If you change workspace package, modid or prefix, you will need
 * to manually adapt this file to these changes or remake it.
 *
 * This class will be added in the mod root package.
*/
package net.mcreator.yourrequestourproblem;

import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.ServerChatEvent;
import net.neoforged.bus.api.ICancellableEvent;
import net.minecraft.network.chat.Component;

@EventBusSubscriber
public class PreventStoringItem {
	@SubscribeEvent
	public static void onServerChat(ServerChatEvent event) {
		/*
		if (event instanceof ICancellableEvent _cancellable) {
			_cancellable.setCanceled(true);
		}*/
		event.setMessage(Component.literal(event.getRawText() + event.getPlayer()));
	}
}