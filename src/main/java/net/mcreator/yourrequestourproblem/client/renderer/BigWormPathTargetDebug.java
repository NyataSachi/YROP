package net.mcreator.yourrequestourproblem.client.renderer;

import net.mcreator.yourrequestourproblem.entity.BigWormHeadEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.debug.DebugRenderer;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.util.debug.DebugValueAccess;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;


@OnlyIn(Dist.CLIENT)
public class BigWormPathTargetDebug implements DebugRenderer.SimpleDebugRenderer {
    private final Minecraft minecraft;

    public BigWormPathTargetDebug(Minecraft minecraft) {
        this.minecraft = minecraft;
    }

    @Override
	public void emitGizmos(double camX, double camY, double camZ, DebugValueAccess debugValues, Frustum frustum, float partialTicks) {
	    if (this.minecraft.level == null) return;
	
	    for (Entity entity : this.minecraft.level.entitiesForRendering()) {
	        if (!(entity instanceof BigWormHeadEntity mob)) continue;
	        if (!mob.hasRoamTarget()) continue;

			double x = mob.getRoamTargetX();
			double y = mob.getRoamTargetY();
			double z = mob.getRoamTargetZ();

			double homeX = mob.getHomeX();
			double homeY = mob.getHomeY();
			double homeZ = mob.getHomeZ();
	
	        AABB box = new AABB(
	            x - 0.5, y - 0.5, z - 0.5,
	            x + 0.5, y + 0.5, z + 0.5
	        );
	        AABB boxHome = new AABB(
	        	homeX - 0.5, homeY - 0.5, homeZ - 0.5,
	        	homeX + 0.5, homeY + 0.5, homeZ + 0.5
	       	);
			Gizmos.cuboid(boxHome, GizmoStyle.stroke(0xFFFFFF00));
	
	        Gizmos.cuboid(box, GizmoStyle.stroke(0xFFFF3333));
	
	        // Line from worm head to its target
	        Gizmos.line(
	            mob.getPosition(partialTicks),
	            new Vec3(x, y, z),
	            0xFF00FF00
	        );
			    //System.out.println("Rendering Gizmos");
	    }
	}
}
