//
// Created by BONNe
// Copyright - 2025
//


package lv.id.bonne.repellentpotions.mixin;


import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import lv.id.bonne.repellentpotions.entity.ai.AvoidRepellingGoal;
import lv.id.bonne.repellentpotions.init.RepellentPotionsEffectsRegistry;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.level.Level;


@Mixin(Zombie.class)
public class ZombieMixin extends Mob
{
    protected ZombieMixin(EntityType<? extends Mob> entityType,
        Level level)
    {
        super(entityType, level);
    }


    @Inject(method = "addBehaviourGoals", at = @At("TAIL"))
    private void injectCustomGoal(CallbackInfo ci)
    {
        Zombie self = ((Zombie) (Object) this);
        this.goalSelector.addGoal(1,
            new AvoidRepellingGoal(self,
                entity -> entity.hasEffect(RepellentPotionsEffectsRegistry.ZOMBIE_REPELLING_EFFECT.get())));
    }
}
