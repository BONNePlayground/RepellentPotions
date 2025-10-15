//
// Created by BONNe
// Copyright - 2025
//


package lv.id.bonne.repellentpotions.effects;


import java.util.Set;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;


/**
 * This repelling effect allows to detect which entity has it and repels them all time.
 * A bit of damage to them, if they are too close.
 */
public class EntityRepellingEffect extends MobEffect
{
    @SafeVarargs
    public EntityRepellingEffect(MobEffectCategory category,
        int color,
        EntityType<? extends LivingEntity>... entityTypes)
    {
        super(category, color);
        this.entityTypes = Set.of(entityTypes);
    }


    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity entity, int amplifier)
    {
        serverLevel.getEntities(entity,
            entity.getBoundingBox().inflate(4),
                this::matchesEntity).
            forEach(target -> target.hurt(serverLevel.damageSources().inWall(), 0.1f));

        return true;
    }


    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplify)
    {
        return duration % 5 == 0;
    }


    public boolean matchesEntity(Entity entity)
    {
        return this.entityTypes.contains(entity.getType());
    }


    private final Set<EntityType<? extends LivingEntity>> entityTypes;
}
