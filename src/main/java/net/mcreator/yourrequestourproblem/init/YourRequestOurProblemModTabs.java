/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.yourrequestourproblem.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;

import net.mcreator.yourrequestourproblem.YourRequestOurProblemMod;

@EventBusSubscriber
public class YourRequestOurProblemModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, YourRequestOurProblemMod.MODID);

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
			tabData.accept(YourRequestOurProblemModItems.AMA_SPAWN_EGG.get());
			tabData.accept(YourRequestOurProblemModItems.BIG_WORM_HEAD_SPAWN_EGG.get());
			tabData.accept(YourRequestOurProblemModItems.BIG_WORM_SEGMENT_SPAWN_EGG.get());
			tabData.accept(YourRequestOurProblemModItems.CIRCLATING_MOB_SPAWN_EGG.get());
			tabData.accept(YourRequestOurProblemModItems.BLANK_MOB_SPAWN_EGG.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.COMBAT) {
			tabData.accept(YourRequestOurProblemModItems.SHATTER_ACTIVATER.get());
		}
	}
}