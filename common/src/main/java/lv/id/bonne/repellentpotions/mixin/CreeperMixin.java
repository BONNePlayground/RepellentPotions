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
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.level.Level;


@Mixin(Creeper.class)
public class CreeperMixin extends Mob
{
    protected CreeperMixin(EntityType<? extends Mob> entityType,
        Level level)
    {
        super(entityType, level);
    }


    @Inject(method = "registerGoals", at = @At("TAIL"))
    private void injectCustomGoal(CallbackInfo ci)
    {
        Creeper self = ((Creeper) (Object) this);
        this.goalSelector.addGoal(3,
            new AvoidRepellingGoal(self,
                entity -> entity.hasEffect(RepellentPotionsEffectsRegistry.CREEPER_REPELLING_EFFECT.get())));
    }
}
