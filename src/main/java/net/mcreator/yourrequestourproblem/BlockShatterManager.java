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

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent.Post;
import net.neoforged.api.distmarker.OnlyIn;

@EventBusSubscriber()
public class BlockShatterManager {
    private static final Map<UUID, BlockShatter> SHATTERS = new HashMap<>();

    public static void start(UUID id, Level level, double x, double y, double z, @Nullable Entity entity) {
	    BlockShatter existing = SHATTERS.get(id);
	    if (existing != null && !existing.placementComplete && !existing.revertComplete) return;
	
	    BlockShatter shatter = new BlockShatter();
	    shatter.scan(level, x, y, z, entity);
	    SHATTERS.put(id, shatter);
	}

    public static void revert(UUID id) {
	    BlockShatter shatter = SHATTERS.get(id);
	    if (shatter != null) shatter.startRevert();
	}
	@SubscribeEvent
    public static void tick(ServerTickEvent.Post event) {
        SHATTERS.entrySet().removeIf(entry -> {
            BlockShatter shatter = entry.getValue();
            shatter.tickPlacement();
            return shatter.revertComplete;
        });
    }
}