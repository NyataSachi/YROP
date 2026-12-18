package net.mcreator.yourrequestourproblem.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.commands.arguments.EntityAnchorArgument;

public class AmaForageFindProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		double dt = 0;
		double pts = 0;
		double damage = 0;
		double cooldown = 0;
		double pts2 = 0;
		double dt2 = 0;
		Entity tr = null;
		boolean condition = false;
		entity.getPersistentData().putDouble("Cooldown", Math.max(0, entity.getPersistentData().getDoubleOr("Cooldown", 0) - 1));
		if ((entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) != null) {
			damage = entity instanceof LivingEntity _livingEntity3 && _livingEntity3.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity3.getAttribute(Attributes.ATTACK_DAMAGE).getValue() : 0;
			tr = entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null;
			entity.lookAt(EntityAnchorArgument.Anchor.EYES, new Vec3((tr.getX()), (tr.getY() + tr.getBbHeight() / 2d), (tr.getZ())));
			dt = (entity.position()).distanceTo((tr.position()));
			if (entity.getPersistentData().getDoubleOr("Cooldown", 0) >= 0) {
				while (pts < Math.min(dt, 16)) {
					if (entity.getPersistentData().getDoubleOr("Cooldown", 0) <= 0) {
						pts = Mth.clamp(pts + 0.2, 0, 16);
						pts2 = Mth.clamp(pts, 0, (entity.position()).distanceTo((Vec3.atLowerCornerOf(
								entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(pts)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity)).getBlockPos()))));
						if (world instanceof ServerLevel _level)
							_level.sendParticles(ParticleTypes.FALLING_WATER, ((entity.getEyePosition()).x() + 0 + entity.getLookAngle().x * pts2), ((entity.getEyePosition()).y() + 0 + entity.getLookAngle().y * pts2),
									((entity.getEyePosition()).z() + 0 + entity.getLookAngle().z * pts2), 2, 0.2, 0.2, 0.2, 0);
						Vec3 start = entity.getEyePosition(1f);
						Vec3 end = start.add(entity.getViewVector(1f).scale(pts));
						BlockHitResult blockHit = entity.level().clip(new ClipContext(start, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity));
						double blockDistance = start.distanceTo(blockHit.getLocation());
						EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(entity, start, end, entity.getBoundingBox().expandTowards(end.subtract(start)).inflate(0.5), e -> e != entity && e.isPickable(), pts * pts);
						if (entityHit != null && entityHit.getEntity() == tr) {
							double entityDistance = start.distanceTo(entityHit.getLocation());
							if (entityDistance <= blockDistance) {
								if (tr.level() instanceof ServerLevel serverLevel) {
									tr.hurtServer(serverLevel, new DamageSource(world.holderOrThrow(DamageTypes.GENERIC), entity), (float) damage);
								}
							}
						}
						if (pts >= dt) {
							entity.getPersistentData().putDouble("Cooldown", 10);
						}
					}
				}
			}
		}
	}
}