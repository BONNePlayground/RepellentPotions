//
// Created by BONNe
// Copyright - 2025
//


package lv.id.bonne.repellentpotions.mixin;


import com.llamalad7.mixinextras.injector.ModifyReceiver;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

import lv.id.bonne.repellentpotions.init.RepellentPotionsEffectsRegistry;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Phantom;


@Mixin(targets = "net.minecraft.world.entity.monster.Phantom$PhantomSweepAttackGoal")
public class PhantomMixin
{
    @Unique
    private Phantom repelling$phantom;

    @ModifyReceiver(method = "canContinueToUse", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/Phantom;getTarget()Lnet/minecraft/world/entity/LivingEntity;"))
    private Phantom canContinueToUse(Phantom instance) {
        this.repelling$phantom = instance;
        return instance;
    }

    @Inject(method = "canContinueToUse",
        at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;getEntitiesOfClass(Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;"),
        cancellable = true)
    private void injectSearchingEntitiesWithPotion(CallbackInfoReturnable<Boolean> cir)
    {
        List<LivingEntity> entities = this.repelling$phantom.level().getEntitiesOfClass(LivingEntity.class,
            this.repelling$phantom.getBoundingBox().inflate(10.0F),
            EntitySelector.ENTITY_STILL_ALIVE.and(entity ->
                ((LivingEntity) entity).hasEffect(RepellentPotionsEffectsRegistry.PHANTOM_REPELLING_EFFECT.get())));

        if (!entities.isEmpty())
        {
            // Cat will not hiss... but well... they would have already done it
            cir.setReturnValue(false);
        }
    }
}
