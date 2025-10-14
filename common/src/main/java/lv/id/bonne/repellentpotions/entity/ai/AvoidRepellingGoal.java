//
// Created by BONNe
// Copyright - 2025
//


package lv.id.bonne.repellentpotions.entity.ai;


import java.util.function.Predicate;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;


/**
 * This is basic avoid entity goal. If works on most path finding mobs.
 */
public class AvoidRepellingGoal extends AvoidEntityGoal<LivingEntity>
{
    public AvoidRepellingGoal(PathfinderMob pathfinderMob,
        Predicate<LivingEntity> predicate)
    {
        super(pathfinderMob, LivingEntity.class, 10f, 1.2, 2.0, predicate);
    }

    @Override
    public void tick()
    {
        super.tick();
    }
}
