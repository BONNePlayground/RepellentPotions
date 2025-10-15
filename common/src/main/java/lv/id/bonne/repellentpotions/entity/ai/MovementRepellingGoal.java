//
// Created by BONNe
// Copyright - 2025
//


package lv.id.bonne.repellentpotions.entity.ai;


import org.jetbrains.annotations.Nullable;
import java.util.EnumSet;
import java.util.function.Predicate;

import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.phys.Vec3;


/**
 * This is movement repelling goal to affect entities that has custom movement logic (like vex).
 */
public class MovementRepellingGoal<T extends LivingEntity> extends Goal
{
    protected final Mob mob;

    private final double walkSpeedModifier;

    private final double sprintSpeedModifier;

    @Nullable
    protected T toAvoid;

    protected final float maxDist;

    protected final PathNavigation pathNav;

    protected final Class<T> avoidClass;

    protected final Predicate<LivingEntity> avoidPredicate;

    protected final Predicate<LivingEntity> predicateOnAvoidEntity;

    private final TargetingConditions avoidEntityTargeting;


    public MovementRepellingGoal(Mob mob, Predicate<LivingEntity> predicate)
    {
        this(mob, (Class<T>) LivingEntity.class, predicate, 10, 1.2, 2, EntitySelector.NO_CREATIVE_OR_SPECTATOR::test);
    }


    public MovementRepellingGoal(Mob pathfinderMob,
        Class<T> toAvoidClass,
        Predicate<LivingEntity> avoidPredicate,
        float distance,
        double walkSpeed,
        double runSpeed,
        Predicate<LivingEntity> secondaryPredicate)
    {
        this.mob = pathfinderMob;
        this.avoidClass = toAvoidClass;
        this.avoidPredicate = avoidPredicate;
        this.maxDist = distance;
        this.walkSpeedModifier = walkSpeed;
        this.sprintSpeedModifier = runSpeed;
        this.predicateOnAvoidEntity = secondaryPredicate;
        this.pathNav = pathfinderMob.getNavigation();
        this.setFlags(EnumSet.of(Flag.MOVE));
        this.avoidEntityTargeting =
            TargetingConditions.forCombat().range(distance).
                selector((livingEntity, serverLevel) ->
                    avoidPredicate.test(livingEntity) && secondaryPredicate.test(livingEntity));
    }


    public boolean canUse()
    {
        this.toAvoid = getServerLevel(this.mob).getNearestEntity(getServerLevel(this.mob).getEntitiesOfClass(this.avoidClass,
                this.mob.getBoundingBox().inflate(this.maxDist, 3.0F, this.maxDist),
                (livingEntity) -> true),
            this.avoidEntityTargeting,
            this.mob,
            this.mob.getX(),
            this.mob.getY(),
            this.mob.getZ());

        return this.toAvoid != null;
    }


    public boolean canContinueToUse()
    {
        return this.toAvoid != null
            && this.toAvoid.isAlive()
            && this.avoidEntityTargeting.test(getServerLevel(this.mob), this.mob, this.toAvoid)
            && this.mob.distanceToSqr(this.toAvoid) < (this.maxDist * this.maxDist);
    }


    public void start()
    {
        // Move away from the entity
        if (this.toAvoid != null) {
            Vec3 awayVector = this.mob.position().subtract(this.toAvoid.position()).normalize();
            Vec3 targetPos = this.mob.position().add(awayVector.scale(this.maxDist));

            this.mob.getMoveControl().setWantedPosition(targetPos.x, targetPos.y, targetPos.z, this.sprintSpeedModifier);
        }
    }


    public void stop()
    {
        this.toAvoid = null;
    }


    public void tick()
    {
        if (this.toAvoid == null) return;

        double distSqr = this.mob.distanceToSqr(this.toAvoid);
        double speed = distSqr < (this.maxDist * this.maxDist * 0.5) ? this.sprintSpeedModifier : this.walkSpeedModifier;

        // Continuously update flee direction
        Vec3 awayVector = this.mob.position().subtract(this.toAvoid.position()).normalize();
        Vec3 targetPos = this.mob.position().add(awayVector.scale(this.maxDist));

        this.mob.getMoveControl().setWantedPosition(targetPos.x, targetPos.y, targetPos.z, speed);
    }
}
