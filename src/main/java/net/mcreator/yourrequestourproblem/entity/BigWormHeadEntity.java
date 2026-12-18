package net.mcreator.yourrequestourproblem.entity;

import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.mcreator.yourrequestourproblem.entity.BigWormSegmentEntity;
import net.minecraft.server.level.ServerLevel;
import net.mcreator.yourrequestourproblem.init.YourRequestOurProblemModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntitySpawnReason;
import java.util.Deque;
//import org.jline.reader.History.PathEntry;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import java.util.UUID;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.MoverType;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.ChunkPos;
import it.unimi.dsi.fastutil.longs.LongIterator;
import net.neoforged.neoforge.common.world.chunk.TicketController;
import net.neoforged.neoforge.common.world.chunk.RegisterTicketControllersEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import java.util.Objects;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.world.entity.AnimationState;

@EventBusSubscriber
public class BigWormHeadEntity extends Monster {
	public static final EntityDataAccessor<Float> DATA_ROAM_TARGET_X =
	    SynchedEntityData.defineId(BigWormHeadEntity.class, EntityDataSerializers.FLOAT);
	public static final EntityDataAccessor<Float> DATA_ROAM_TARGET_Y =
	    SynchedEntityData.defineId(BigWormHeadEntity.class, EntityDataSerializers.FLOAT);
	public static final EntityDataAccessor<Float> DATA_ROAM_TARGET_Z =
	    SynchedEntityData.defineId(BigWormHeadEntity.class, EntityDataSerializers.FLOAT);
	public static final EntityDataAccessor<Boolean> DATA_HAS_ROAM_TARGET =
	    SynchedEntityData.defineId(BigWormHeadEntity.class, EntityDataSerializers.BOOLEAN);
	public static final EntityDataAccessor<Float> DATA_HOME_X =
	    SynchedEntityData.defineId(BigWormHeadEntity.class, EntityDataSerializers.FLOAT);
	public static final EntityDataAccessor<Float> DATA_HOME_Y =
	    SynchedEntityData.defineId(BigWormHeadEntity.class, EntityDataSerializers.FLOAT);
	public static final EntityDataAccessor<Float> DATA_HOME_Z =
	    SynchedEntityData.defineId(BigWormHeadEntity.class, EntityDataSerializers.FLOAT);
	public static final EntityDataAccessor<Integer> DATA_ANIMATION =
	    SynchedEntityData.defineId(BigWormHeadEntity.class, EntityDataSerializers.INT);
	private static final EntityDataAccessor<Boolean> DATA_ANIM_1 =
		SynchedEntityData.defineId(BigWormHeadEntity.class, EntityDataSerializers.BOOLEAN);
	private static final EntityDataAccessor<Boolean> DATA_ANIM_2 =
		SynchedEntityData.defineId(BigWormHeadEntity.class, EntityDataSerializers.BOOLEAN);
	public static final int SEGMENT_COUNT = 109;
	private int segmentCount;
	private static final double segSpacing = 0.9 * 2;
	public boolean segmentsSpawned = false;
	public final List<UUID> segUUIDs = new ArrayList();
	private final Deque<PathEntry> history = new ArrayDeque();
	public double roamTargetX, roamTargetY, roamTargetZ;
	private int roamTimer = 0;
	private int roamTimer1 = 0;
	private float turnMult = 1.0f;
	private int turnAdd = 0;
	public boolean hasRoamTarget = false;
	private static final double ROAM_RADIUS = 128.0;
	public double homeX, homeY, homeZ;
	private boolean homePositionSet = false;
	private static final float base_TURN_SPEED = 5.0f;
	private static float TURN_SPEED;
	private static final double HOME_RADIUS = 108.0;
	private final LongSet forcedChunks = new LongOpenHashSet();
	private final LongSet loadedChunks = new LongOpenHashSet();
	public final AnimationState animationState0 = new AnimationState();
	public final AnimationState animationState1 = new AnimationState();
	public final AnimationState animationState2 = new AnimationState();
	private boolean bite = false;
	private boolean charge = false;
	private boolean charge_start = false;
	public int biteTick = 0;
	public int chargeTick = 0;
	public int charge_startTick = 0;
	private boolean biteEnd = false;
	
	private static class PathEntry {
	    final Vec3 pos;
	    final float yRot;
	    final float xRot;
	    final double pathDistance;
	
	    PathEntry(Vec3 pos, float yRot, float xRot, double pathDistance) {
	        this.pos = pos;
	        this.yRot = yRot;
	        this.xRot = xRot;
	        this.pathDistance = pathDistance;
	    }
	}
	
	public BigWormHeadEntity(EntityType<BigWormHeadEntity> type, Level world) {
		super(type, world);
		xpReward = 0;
		setNoAi(false);
		noPhysics = true;
		setNoGravity(true);
		setPersistenceRequired();
		//this.homeX = this.getX();
		//this.homeZ = this.getZ();
		//this.homePositionSet = true;
	}
	@Override
	public EntityDimensions getDefaultDimensions(Pose pose) {
		return super.getDefaultDimensions(pose).scale(2f);
	}

	@Override
	public boolean shouldShowName() {
		return false;
	}
	@Override
   	public boolean shouldRenderAtSqrDistance(double distance) {
   		return true;
   	}
   	@Override
   	public void tick() {
   		super.tick();
   		if (this.level().isClientSide()) {
   			this.animationState1.animateWhen(this.entityData.get(DATA_ANIM_1), this.tickCount);
   			this.animationState2.animateWhen(this.entityData.get(DATA_ANIM_2), this.tickCount);
   		}
   	}
	@Override
	public void aiStep() {
	    super.aiStep();
	    if (!this.level().isClientSide() && this.level() instanceof ServerLevel) {
	        if (!this.segmentsSpawned) {
	            this.spawnSegments();
	            this.segmentsSpawned = !this.segUUIDs.isEmpty();
	            this.homeX = this.getX();
	            this.homeY = this.getY();
	            this.homeZ = this.getZ();
	            this.homePositionSet = true;
	        }
	        if (this.segmentsSpawned) {
	        	this.TURN_SPEED = base_TURN_SPEED * ((float)this.getAttributeValue(Attributes.MOVEMENT_SPEED) + 1f - 0.3f);
	        	this.tickRoamingAI();
	            this.recordPathHistory();
	            this.updateSegmentFollowTargets();
	            this.entityData.set(DATA_HOME_X, (float)homeX);
	            this.entityData.set(DATA_HOME_Y, (float)homeY);
	            this.entityData.set(DATA_HOME_Z, (float)homeZ);
	        }
	    }
	}
	private double requiredPathLength() {
		return (double)(this.SEGMENT_COUNT + 2) * this.segSpacing;
	}
	private double chunkWalkStep() {
      return this.segSpacing * (double)0.5F;
    }
    private int maxForcedChunks() {
      int needed = (int)Math.ceil(this.requiredPathLength() / (double)16.0F) + 16;
      return Math.min(384, Math.max(96, needed));
    }
	private void spawnSegments() {
		ServerLevel level = (ServerLevel)this.level();
		double yaw = Math.toRadians(this.getYRot());
		double sin = Math.sin(yaw);
		double cos = Math.cos(yaw);
		double hX = this.getX();
		double hY = this.getY();
		double hZ = this.getZ();
		Vec3 headPos = this.position();
		this.history.clear();
		int steps = (int)Math.ceil(this.requiredPathLength() / (double)2.0F);
		double yawRad = Math.toRadians((double)this.getYRot());
	    Vec3 center = headPos.add(Math.sin(yawRad) * (double)12.0F, (double)0.0F, -Math.cos(yawRad) * (double)12.0F);
	    double baseAngle = Math.atan2(headPos.z - center.z, headPos.x - center.x);
	    Vec3[] coil = new Vec3[steps + 1];
		for(int i = 0; i <= steps; ++i) {
         double s = (double)(steps - i) * (double)2.0F;
         double angle = baseAngle + s / (double)12.0F;
         double y = headPos.y + s / 75.39822368615503 * (double)3.5F;
         coil[i] = new Vec3(center.x + Math.cos(angle) * (double)12.0F, y, center.z + Math.sin(angle) * (double)12.0F);
      }

      for(int i = 0; i <= steps; ++i) {
         Vec3 tangent = coil[Math.min(i + 1, steps)].subtract(coil[Math.max(i - 1, 0)]);
         float yRot = this.getYRot();
         float xRot = this.getXRot();
         if (tangent.lengthSqr() > 1.0E-6) {
            yRot = (float)(Math.atan2(tangent.z, tangent.x) * (180D / Math.PI)) - 90.0F;
            double horizontal = Math.sqrt(tangent.x * tangent.x + tangent.z * tangent.z);
            xRot = (float)(-(Math.atan2(tangent.y, horizontal) * (180D / Math.PI)));
         }

         double pathDistance = this.requiredPathLength() - (double)(steps - i) * (double)2.0F;
         this.history.addLast(new PathEntry(coil[i], yRot, xRot, pathDistance));
      }
		for (int i = 0; i < SEGMENT_COUNT; i++) {
		    double tposX = hX + (segSpacing * (i + 1)) * cos;
		    double tposZ = hZ + (segSpacing * (i + 1)) * sin;
		    BigWormSegmentEntity seg = YourRequestOurProblemModEntities.BIG_WORM_SEGMENT.get().spawn(level, BlockPos.containing(tposX, hY, tposZ), EntitySpawnReason.MOB_SUMMONED);
		    if (seg == null) continue;
		    seg.teleportTo(tposX, hY, tposZ);
		    seg.setYHeadRot(this.getYRot());
		    seg.setYRot(this.getYRot());
		    seg.setSegmentIndex(i);
		    seg.setHeadUUID(this.getUUID());
		    AttributeInstance maxhp = seg.getAttribute(Attributes.MAX_HEALTH);
		    if (maxhp != null) {
		        maxhp.setBaseValue(this.getMaxHealth());
		        seg.setHealth(Math.min(this.getHealth(), seg.getMaxHealth()));
		    }
		    this.segUUIDs.add(seg.getUUID());
		}
	}
	private void updateSegmentFollowTargets() {
      if (!this.segUUIDs.isEmpty() && !this.history.isEmpty()) {
         ServerLevel serverLevel = (ServerLevel)this.level();
         double headPathDistance = ((PathEntry)this.history.getLast()).pathDistance;
         //boolean glow = this.shouldGlow();
         double minX = this.getX();
         double minY = this.getY();
         double minZ = this.getZ();
         double maxX = minX;
         double maxY = minY;
         double maxZ = minZ;

         for(int i = 0; i < this.segUUIDs.size(); ++i) {
            PathEntry sample = this.samplePathAt(headPathDistance - (double)(i + 1) * this.segSpacing);
            minX = Math.min(minX, sample.pos.x);
            minY = Math.min(minY, sample.pos.y);
            minZ = Math.min(minZ, sample.pos.z);
            maxX = Math.max(maxX, sample.pos.x);
            maxY = Math.max(maxY, sample.pos.y);
            maxZ = Math.max(maxZ, sample.pos.z);
            UUID uuid = (UUID)this.segUUIDs.get(i);
            Entity entity = serverLevel.getEntity(uuid);
            if (entity instanceof BigWormSegmentEntity segment) {
               segment.followTarget(sample.pos, sample.yRot, sample.xRot);

               segment.applyFollow();
            }
         }

         //this.refreshContactCandidates(serverLevel, new AABB(minX, minY, minZ, maxX, maxY, maxZ));
      }
   }
	private void recordPathHistory() {
      Vec3 pos = this.position();
      if (this.history.isEmpty()) {
         this.history.addLast(new PathEntry(pos, this.getYRot(), this.getXRot(), (double)0.0F));
      } else {
         PathEntry newest = (PathEntry)this.history.getLast();
         double moved = pos.distanceTo(newest.pos);
         if (!(moved < 0.05)) {
            this.history.addLast(new PathEntry(pos, this.getYRot(), this.getXRot(), newest.pathDistance + moved));
            this.trimHistory();
         }
      }
   }
	private void trimHistory() {
      double newestDistance = ((PathEntry)this.history.getLast()).pathDistance;

      while(this.history.size() > 2) {
         Iterator<PathEntry> it = this.history.iterator();
         it.next();
         PathEntry secondOldest = (PathEntry)it.next();
         if (!(newestDistance - secondOldest.pathDistance >= this.requiredPathLength())) {
            break;
         }

         this.history.removeFirst();
      }

   }
   private PathEntry samplePathAt(double targetDistance) {
      PathEntry older = null;
      PathEntry newer = null;

      PathEntry PathEntry;
      for(Iterator<PathEntry> it = this.history.descendingIterator(); it.hasNext(); newer = PathEntry) {
         PathEntry = (PathEntry)it.next();
         if (PathEntry.pathDistance <= targetDistance) {
            older = PathEntry;
            break;
         }
      }

      if (older == null) {
         return (PathEntry)this.history.getFirst();
      } else if (newer == null) {
         return older;
      } else {
         double span = newer.pathDistance - older.pathDistance;
         if (span < 1.0E-7) {
            return older;
         } else {
            float t = (float)((targetDistance - older.pathDistance) / span);
            return new PathEntry(older.pos.lerp(newer.pos, (double)t), Mth.rotLerp(t, older.yRot, newer.yRot), Mth.lerp(t, older.xRot, newer.xRot), targetDistance);
         }
      }
   }
	@Override
	protected void registerGoals() {
		super.registerGoals();
	}

	@Override
	public boolean removeWhenFarAway(double distanceToClosestPlayer) {
		return false;
	}

	@Override
	public SoundEvent getHurtSound(DamageSource ds) {
		return BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.generic.hurt"));
	}

	@Override
	public SoundEvent getDeathSound() {
		return BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.generic.death"));
	}

	@Override
	public boolean isPushable() {
		return false;
	}

	@Override
	protected void doPush(Entity entityIn) {
	}

	@Override
	protected void pushEntities() {
	}

	public static void init(RegisterSpawnPlacementsEvent event) {
	}
	public void travel(Vec3 input) {
      if (this.isEffectiveAi()) {
         this.move(MoverType.SELF, this.getDeltaMovement());
         this.setDeltaMovement(this.getDeltaMovement().scale(0.91));
      }
   }

	public static AttributeSupplier.Builder createAttributes() {
		AttributeSupplier.Builder builder = Mob.createMobAttributes();
		builder = builder.add(Attributes.MAX_HEALTH, 10);
		builder = builder.add(Attributes.MOVEMENT_SPEED, 0.3);
		return builder;
	}
	private void tickRoamingAI() {
	    double ROAM_SPEED = this.getAttributeValue(Attributes.MOVEMENT_SPEED);
	    float turnSpeed = TURN_SPEED;
	    double roamSpeed = ROAM_SPEED;
	
	    if (!this.homePositionSet) {
	        this.homeX = this.getX();
	        this.homeY = this.getY();
	        this.homeZ = this.getZ();
	        this.homePositionSet = true;
	    }
	
	    double homeDx = this.homeX - this.getX();
	    double homeDy = this.homeY - this.getY();
	    double homeDz = this.homeZ - this.getZ();
	    double homeDistance = Math.sqrt(homeDx * homeDx + homeDy * homeDy + homeDz * homeDz);
	
	    double dx = this.roamTargetX - this.getX();
	    double dy = this.roamTargetY - this.getY();
	    double dz = this.roamTargetZ - this.getZ();
	    double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);

	    if (this.roamTimer > 0 && distance <= 15.0) this.roamTimer--;
	    this.roamTimer1++;
	    if (this.roamTimer1 % 100 == 0) {
	    	this.turnAdd++;
	    	this.turnMult += 0.1;
	    }
	
	    if (!this.hasRoamTarget || distance < 5.5 || this.roamTimer <= 0) {
	        if (homeDistance > HOME_RADIUS) {
	            this.roamTargetX = this.homeX;
	            this.roamTargetY = this.homeY;
	            this.roamTargetZ = this.homeZ;
	        } else {
	            double angle = this.getRandom().nextDouble() * Math.PI * 2.0;
	            double radius = 3.0 + this.getRandom().nextDouble() * (ROAM_RADIUS - 3.0);
	            this.roamTargetX = this.homeX + Math.cos(angle) * radius;
	            this.roamTargetY = this.homeY + (this.getRandom().nextDouble() * 2.0 - 1.0) * ROAM_RADIUS;
	            this.roamTargetZ = this.homeZ + Math.sin(angle) * radius;
	        }
	
	        this.roamTimer = 100 + this.getRandom().nextInt(100);
	        this.roamTimer1 = 0;
	        this.turnMult = 1.0f;
	        this.turnAdd = 0;
	        this.hasRoamTarget = true;
	        this.entityData.set(DATA_ROAM_TARGET_X, (float)this.roamTargetX);
			this.entityData.set(DATA_ROAM_TARGET_Y, (float)this.roamTargetY);
			this.entityData.set(DATA_ROAM_TARGET_Z, (float)this.roamTargetZ);
			this.entityData.set(DATA_HAS_ROAM_TARGET, true);
	
	        dx = this.roamTargetX - this.getX();
	        dy = this.roamTargetY - this.getY();
	        dz = this.roamTargetZ - this.getZ();
	        distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
	    }
	    if (distance < 15) {
	    	bite = true;
	    	biteTick++;
	    	chargeTick++;
	    	//System.out.println(chargeTick + " || " + biteTick);
	    }
	    else {
	    	bite = false;
	    	biteTick = Math.max(biteTick - 1, 0);
	    	chargeTick = Math.max(chargeTick - 1, 0);
	    }
	    this.entityData.set(DATA_ANIM_2, biteTick > 0);
	
	    if (distance > 0.001) {
	    	turnSpeed = (float)Math.max(0.125f, TURN_SPEED / (1f + distance / 5f) + TURN_SPEED * (float)Math.max(0.0, (5.0 - distance) / 5.0));
	    	roamSpeed = ROAM_SPEED * (
			    distance <= 5.0
			        ? 0.4 + 0.6 * distance / 5.0
			        : Math.min(1.0 + 6.0 * (distance - 5.0) / 5.0, 5.0)
			);

	    	turnSpeed = Math.min(turnSpeed + turnAdd, 15);
	        float targetYaw = (float)(Math.atan2(dz, dx) * (180.0 / Math.PI)) - 90.0F;
	        float newYaw = Mth.approachDegrees(this.getYRot(), targetYaw, turnSpeed);
	        this.setYRot(newYaw);
	        this.setYHeadRot(newYaw);
	        this.yBodyRot = newYaw;
	        float targetPitch = (float)(-Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)) * (180.0 / Math.PI));
			targetPitch = Mth.clamp(targetPitch, -115.0F, 115.0F);

			float newPitch = Mth.approachDegrees(
			    this.getXRot(),
			    targetPitch,
			    TURN_SPEED * 2
			);
			//float newPitch = Math.
			this.setXRot(newPitch);

			if (this.roamTimer1 % 10 == 0) {
		    	System.out.println(turnAdd + " || " + turnSpeed + " || " + turnMult);
		    }
	
	        double yawRad = Math.toRadians(newYaw);
	        double horizontalDistance = Math.sqrt(dx * dx + dz * dz);
	        double moveX = -Math.sin(yawRad) * roamSpeed;
	        double moveZ = Math.cos(yawRad) * roamSpeed;
	        double moveY = Mth.clamp(dy * 0.5, -roamSpeed * 0.5, roamSpeed * 0.5);
	
	        double length = Math.sqrt(moveX * moveX + moveY * moveY + moveZ * moveZ);
	        if (length > roamSpeed) {
	            moveX *= roamSpeed / length;
	            moveY *= roamSpeed / length;
	            moveZ *= roamSpeed / length;
	        }
	
	        this.setPos(this.getX() + moveX, this.getY() + moveY, this.getZ() + moveZ);
	    }
	}
	private void syncTickets(ServerLevel level, LongSet held, LongSet wanted, boolean ticking) {
      LongIterator it = held.iterator();

      while(it.hasNext()) {
         long packed = it.nextLong();
         if (!wanted.contains(packed)) {
            CONTROLLER.forceChunk(level, this, ChunkPos.getX(packed), ChunkPos.getZ(packed), false, ticking);
            it.remove();
         }
      }

      it = wanted.iterator();

      while(it.hasNext()) {
         long packed = it.nextLong();
         if (held.add(packed)) {
            CONTROLLER.forceChunk(level, this, ChunkPos.getX(packed), ChunkPos.getZ(packed), true, ticking);
         }
      }

    }
	private void updateForcedChunks() {
      ServerLevel level = (ServerLevel)this.level();
      LongSet desired = new LongOpenHashSet();
      Vec3 previous = this.position();
      addChunk(desired, previous);

      PathEntry entry;
      for(Iterator<PathEntry> it = this.history.descendingIterator(); it.hasNext() && desired.size() < this.maxForcedChunks(); previous = entry.pos) {
         entry = (PathEntry)it.next();
         addChunkSpan(desired, previous, entry.pos, this.chunkWalkStep());
      }

      LongSet desiredTicking = new LongOpenHashSet();
      int headX = SectionPos.blockToSectionCoord(Mth.floor(this.getX()));
      int headZ = SectionPos.blockToSectionCoord(Mth.floor(this.getZ()));

      for(int dx = -2; dx <= 2; ++dx) {
         for(int dz = -2; dz <= 2; ++dz) {
            desiredTicking.add(ChunkPos.pack(headX + dx, headZ + dz));
         }
      }

      Vec3 velocity = this.getDeltaMovement();
      if (velocity.lengthSqr() > 1.0E-6) {
         Vec3 ahead = this.position().add(velocity.scale((double)15.0F));
         addChunkSpan(desiredTicking, this.position(), ahead, this.chunkWalkStep());
      }

      desired.addAll(desiredTicking);
      this.syncTickets(level, this.forcedChunks, desired, true);
      this.syncTickets(level, this.loadedChunks, new LongOpenHashSet(), false);
   }
   private static void addChunkSpan(LongSet chunks, Vec3 from, Vec3 to, double step) {
      addChunk(chunks, to);
      double distance = from.distanceTo(to);
      int steps = (int)Math.ceil(distance / step);

      for(int i = 1; i < steps; ++i) {
         addChunk(chunks, from.lerp(to, (double)i / (double)steps));
      }

   }
   private static void addChunk(LongSet chunks, Vec3 pos) {
      chunks.add(ChunkPos.pack(SectionPos.blockToSectionCoord(Mth.floor(pos.x)), SectionPos.blockToSectionCoord(Mth.floor(pos.z))));
   }
   public static final TicketController CONTROLLER = new TicketController(
        Identifier.fromNamespaceAndPath("your_request_our_problem", "body"),
        (level, helper) -> {
            List<UUID> entityTickets = new ArrayList<>(helper.getEntityTickets().keySet());
            entityTickets.forEach((UUID uuid) -> helper.removeAllTickets(uuid));

            List<BlockPos> blockTickets = new ArrayList<>(helper.getBlockTickets().keySet());
            blockTickets.forEach((BlockPos pos) -> helper.removeAllTickets(pos));
        }
    );

   /*private DogChunkTickets() {
   }*/
	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
	    super.defineSynchedData(builder);
	    builder.define(DATA_ROAM_TARGET_X, 0.0f);
	    builder.define(DATA_ROAM_TARGET_Y, 0.0f);
	    builder.define(DATA_ROAM_TARGET_Z, 0.0f);
	    builder.define(DATA_HAS_ROAM_TARGET, false);
	    builder.define(DATA_HOME_X, 0.0f);
	    builder.define(DATA_HOME_Y, 0.0f);
	    builder.define(DATA_HOME_Z, 0.0f);
	    builder.define(DATA_ANIMATION, WormAnimation.IDLE.ordinal());
	    builder.define(DATA_ANIM_1, false);
		builder.define(DATA_ANIM_2, false);
	}
	public boolean hasRoamTarget() {
		return this.entityData.get(DATA_HAS_ROAM_TARGET);
	}
	public double getRoamTargetX() {
		return (double)this.entityData.get(DATA_ROAM_TARGET_X);
	}
	public double getRoamTargetY() {
		return (double)this.entityData.get(DATA_ROAM_TARGET_Y);
	}
	public double getRoamTargetZ() {
		return (double)this.entityData.get(DATA_ROAM_TARGET_Z);
	}
	public Vec3 getRoamTarget() {
		return new Vec3(getRoamTargetX(),getRoamTargetY(),getRoamTargetZ());
	}
	public double getHomeX() {
		return (double)this.entityData.get(DATA_HOME_X);
	}
	public double getHomeY() {
		return (double)this.entityData.get(DATA_HOME_Y);
	}
	public double getHomeZ() {
		return (double)this.entityData.get(DATA_HOME_Z);
	}
	public Vec3 getHome() {
		return new Vec3(this.getHomeX(), this.getHomeY(), this.getHomeZ());
	}
	public enum WormAnimation {
	    IDLE,
	    CHARGING,
	    TURNING,
	    ATTACKING,
	    BITE_1,
	    CHARGE_END
	}
	public void setAnimation(WormAnimation animation) {
    	this.entityData.set(DATA_ANIMATION, animation.ordinal());
	}
	
	public WormAnimation getAnimation() {
	    return WormAnimation.values()[this.entityData.get(DATA_ANIMATION)];
	}

   @SubscribeEvent
   public static void register(RegisterTicketControllersEvent event) {
      event.register(CONTROLLER);
   }
   
}