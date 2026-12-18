package net.mcreator.yourrequestourproblem.entity;

import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.ValueInput;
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
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.HumanoidArm;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.Mth;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.minecraft.server.level.ServerLevel;


public class BigWormSegmentEntity extends LivingEntity {
	public static final EntityDataAccessor<Integer> DATA_SEGMENT_INDEX = SynchedEntityData.defineId(BigWormSegmentEntity.class, EntityDataSerializers.INT);
	private static final int CLIENT_LERP_MAX_STEPS = 2;
	@Nullable
	public UUID headUUID;
	@Nullable
	private transient Entity parentHead;
	public boolean followingTarget = false;
	@Nullable
	public Vec3 followTargetPos;
	public float followTargetYRot;
	public float followTargetXRot;
	private double clientLerpX, clientLerpY, clientLerpZ;
	private float clientLerpYRot, clientLerpXRot;
	private int clientLerpSteps;
	
	private int tickWithoutHead = 0;

	public BigWormSegmentEntity(EntityType<BigWormSegmentEntity> type, Level world) {
		super(type, world);
		setNoGravity(true);
		
		//xpReward = 0;
		//setNoAi(false);
		//setPersistenceRequired();
	}
	public void setSegmentIndex(int index) {
      this.entityData.set(DATA_SEGMENT_INDEX, index);
   	}
   	@Override
   	public boolean isAlwaysTicking() {
   		return true;
   	}
   	@Override
   	public boolean shouldRenderAtSqrDistance(double distance) {
   		return true;
   	}
   	public void setHeadUUID(@Nullable UUID uuid) {
   		this.headUUID = uuid;
   		this.parentHead = null;
   		this.tickWithoutHead = 0;
   	}
   	public int getSegmentIndex() {
   		return this.entityData.get(DATA_SEGMENT_INDEX);
   	}
   	@Nullable
   	public UUID getHeadUUID() {
   		return this.headUUID;
   	}

   	@Override
   	public HumanoidArm getMainArm() {
      return HumanoidArm.RIGHT;
   	}
   	@Override
   	public boolean shouldShowName() {
   		return false;
   	}
   	@Override
	public EntityDimensions getDefaultDimensions(Pose pose) {
		return super.getDefaultDimensions(pose).scale(2f);
	}
   	public void followTarget(Vec3 pos, float yRot, float xRot) {
   		this.followTargetPos = pos;
   		this.followTargetYRot = yRot;
   		this.followTargetXRot = xRot;
   		this.followingTarget = true;
   	}
   	public void applyFollow() {
   		if(this.followingTarget && this.followTargetPos != null && !this.level().isClientSide()) {
   			this.setPos(this.followTargetPos);
   			this.setYRot(followTargetYRot);
   			this.setXRot(followTargetXRot);
   			this.applyRotation();
   		}
   	}
   	public void applyRotation() {
   		this.yBodyRot = this.getYRot();
   		this.yHeadRot = this.getYRot();
   	}
   	@Nullable
   	protected Entity resolveHead() {
   		if(this.headUUID == null) {
   			return null;
   		}
   		else if(this.parentHead != null && this.parentHead.isAlive()) {
   			return this.parentHead;
   		}
   		else {
   			if(!this.level().isClientSide()) {
   				Entity head =this.level().getEntity(this.headUUID);
   				if(head != null && head.isAlive()) {
					this.parentHead = head;
   					return head;
   				}
   			}
   			return null;
   		}
   	}
   	public void lerpTo(double x, double y, double z, float yRot, float xRot, int steps) {
	    this.clientLerpX = x;
	    this.clientLerpY = y;
	    this.clientLerpZ = z;
	    this.clientLerpYRot = yRot;
	    this.clientLerpXRot = xRot;
	    this.clientLerpSteps = Math.max(1, Math.min(steps, CLIENT_LERP_MAX_STEPS));
	}
   	@Override
   	public void tick() {
   		++this.tickCount;
   		this.yRotO = this.getYRot();
   		this.xRotO = this.getXRot();
   		this.yBodyRotO = this.yBodyRotO;
   		this.yHeadRotO = this.yHeadRotO;
   		if(this.level().isClientSide()) {
			this.tickClientInterpolation();
   			this.applyRotation();
   		}
   		else {
   			if (this.followingTarget && this.followTargetPos != null) {
			    this.setPos(this.followTargetPos);
			    this.setYRot(this.followTargetYRot);
			    this.setXRot(this.followTargetXRot);
			}
   			this.applyRotation();
   			Entity head = this.resolveHead();
   			if(head == null){
   				if(this.tickWithoutHead >= 40) {
   					this.discard();
   				}
   				else {
   					++this.tickWithoutHead;
   				}
   			}
   		}
   		super.tick();
   	}
   	private void tickClientInterpolation() {
	    if (this.clientLerpSteps > 0) {
	        double x = this.getX() + (this.clientLerpX - this.getX()) / this.clientLerpSteps;
	        double y = this.getY() + (this.clientLerpY - this.getY()) / this.clientLerpSteps;
	        double z = this.getZ() + (this.clientLerpZ - this.getZ()) / this.clientLerpSteps;
	        float yRot = Mth.rotLerp(1.0F / this.clientLerpSteps, this.getYRot(), this.clientLerpYRot);
	        float xRot = Mth.lerp(1.0F / this.clientLerpSteps, this.getXRot(), this.clientLerpXRot);
	        --this.clientLerpSteps;
	        this.setPos(x, y, z);
	        this.setYRot(yRot);
	        this.setXRot(xRot);
	    }
	    this.applyRotation();
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(DATA_SEGMENT_INDEX, 0);
	}

	/*@Override
	protected void registerGoals() {
		super.registerGoals();

	}*/

	/*@Override
	public boolean removeWhenFarAway(double distanceToClosestPlayer) {
		return false;
	}*/

	@Override
	public SoundEvent getHurtSound(DamageSource ds) {
		return BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.generic.hurt"));
	}

	@Override
	public SoundEvent getDeathSound() {
		return BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.generic.death"));
	}

	@Override
	public void addAdditionalSaveData(ValueOutput valueOutput) {
		super.addAdditionalSaveData(valueOutput);
		valueOutput.putInt("DataSEGMENT_INDEX", this.entityData.get(DATA_SEGMENT_INDEX));
	}

	@Override
	public void readAdditionalSaveData(ValueInput valueInput) {
		super.readAdditionalSaveData(valueInput);
		this.entityData.set(DATA_SEGMENT_INDEX, valueInput.getIntOr("DataSEGMENT_INDEX", 0));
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
	@Override
	public boolean hurtServer(ServerLevel level, DamageSource source, float damage) {
		return false;
	}

	public static void init(RegisterSpawnPlacementsEvent event) {
	}

	public static AttributeSupplier.Builder createAttributes() {
		return LivingEntity.createLivingAttributes();
	}
}