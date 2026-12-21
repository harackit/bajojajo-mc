package com.harackit.bajojajo.entity.gaminggod;

import java.util.UUID;

import javax.annotation.Nullable;

import org.antlr.v4.runtime.ANTLRFileStream;

import com.harackit.bajojajo.registry.ModSounds;

import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.ClimbOnTopOfPowderSnowGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.OpenDoorGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class GaminggodEntity extends Animal implements NeutralMob
{
    public final AnimationState IDLE_ANIM_STATE = new AnimationState();
    public final AnimationState SWIM_ANIM_STATE = new AnimationState();
    public final AnimationState ATTACK_ANIM_STATE = new AnimationState();
    public static final byte EVENT_ATTACK_ANIM = -87;
    private int hitCooldown = 0;
    private int idle_anim_timeout = 0;

    private static final UniformInt PERSISTENT_ANGER_TIME = TimeUtil.rangeOfSeconds(5, 5);
    private int remainingPersistentAngerTime;
    @Nullable
    private UUID persistentAngerTarget;

    public GaminggodEntity(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        return null;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(0, new ClimbOnTopOfPowderSnowGoal(this, this.level()));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.4d, true));
        this.goalSelector.addGoal(5, new RandomStrollGoal(this, 1));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(8, new OpenDoorGoal(this, true));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this) {
            @Override
            public boolean canUse() {
                return GaminggodEntity.this.hitCooldown <= 0 && super.canUse();
            }
        });
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(
            this, Player.class, 10, true, false, 
            target -> this.hitCooldown <= 0 && this.isAngryAt(target)));
        this.targetSelector.addGoal(3, new ResetUniversalAngerTargetGoal<>(this, false));
    }    

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean hit = super.doHurtTarget(target);
        if(hit && !this.level().isClientSide()) {
            this.level().broadcastEntityEvent(this, EVENT_ATTACK_ANIM);
            this.stopBeingAngry();
            this.setTarget(null);
            this.setLastHurtByMob(null);
            this.setLastHurtByPlayer(null);
            this.hitCooldown = 40;
        }
        return hit;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createLivingAttributes()
            .add(Attributes.MAX_HEALTH, 30d)
            .add(Attributes.MOVEMENT_SPEED, 0.25d)
            .add(Attributes.FOLLOW_RANGE, 32d)
            .add(Attributes.ATTACK_DAMAGE, 3.0d);
    }

    private void setupAnimStates() {
        if(this.idle_anim_timeout <= 0) {
            this.idle_anim_timeout = 85;
            this.IDLE_ANIM_STATE.animateWhen(!this.isInWaterOrBubble() && this.walkAnimation.speed() < 0.05f, this.tickCount);
        }
        else {
            --this.idle_anim_timeout;
        }
    }

    @Override
    public void tick() {
        super.tick();
        if(this.level().isClientSide()) {
            this.setupAnimStates();
            this.SWIM_ANIM_STATE.animateWhen(this.isInWaterOrBubble(), this.tickCount);
        }
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSounds.GAMINGGOD_KILLED.get();
    }
    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return ModSounds.GAMINGGOD_ATTACKED.get();
    }
    
    @Override
    public void handleEntityEvent(byte id) {
        if(id == EVENT_ATTACK_ANIM) {
            this.ATTACK_ANIM_STATE.start(this.tickCount);
        } else {
            super.handleEntityEvent(id);
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if(!this.level().isClientSide()) {
            if(this.hitCooldown > 0) {
                this.hitCooldown--;
            }
            this.updatePersistentAnger((ServerLevel)this.level(), true);
        }
    }

    @Override
    public void setPersistentAngerTarget(@Nullable UUID target) {
        this.persistentAngerTarget = target;
    }

    @Override
    public void startPersistentAngerTimer() {
        this.setRemainingPersistentAngerTime(PERSISTENT_ANGER_TIME.sample(this.random));
    }

    @Override
    public void setRemainingPersistentAngerTime(int time) {
        this.remainingPersistentAngerTime = time;
    }

    @Override
    public int getRemainingPersistentAngerTime() {
        return this.remainingPersistentAngerTime;
    }

    @Nullable
    @Override
    public UUID getPersistentAngerTarget() {
        return this.persistentAngerTarget;
    }
}
