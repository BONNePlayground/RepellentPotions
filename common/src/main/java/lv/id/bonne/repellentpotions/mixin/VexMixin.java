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
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.level.Level;


@Mixin(Vex.class)
public class VexMixin extends Mob
{
    protected VexMixin(EntityType<? extends Mob> entityType,
        Level level)
    {
        super(entityType, level);
    }


    @Inject(method = "registerGoals", at = @At("TAIL"))
    private void injectCustomGoal(CallbackInfo ci)
    {
        Vex self = ((Vex) (Object) this);
        this.goalSelector.addGoal(0,
            new MovementRepellingGoal<>(self,
                entity -> entity.hasEffect(RepellentPotionsEffectsRegistry.VEX_REPELLING_EFFECT.get())));
    }
}
