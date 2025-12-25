//
// Created by BONNe
// Copyright - 2025
//


package lv.id.bonne.repellentpotions.mixin;


import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import lv.id.bonne.repellentpotions.entity.ai.MovementRepellingGoal;
import lv.id.bonne.repellentpotions.init.RepellentPotionsEffectsRegistry;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.zombie.Drowned;
import net.minecraft.world.level.Level;


@Mixin(Drowned.class)
public class DrownedMixin extends Mob
{
    protected DrownedMixin(EntityType<? extends Mob> entityType,
        Level level)
    {
        super(entityType, level);
    }


    @Inject(method = "addBehaviourGoals", at = @At("TAIL"))
    private void injectCustomGoal(CallbackInfo ci)
    {
        // does not wokr
        Drowned self = ((Drowned) (Object) this);
        this.goalSelector.addGoal(1,
            new MovementRepellingGoal<>(self,
                entity -> entity.hasEffect(RepellentPotionsEffectsRegistry.DROWNED_REPELLING_EFFECT.get())));
    }
}
