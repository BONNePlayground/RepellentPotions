package lv.id.bonne.repellentpotions.init;


import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import lv.id.bonne.repellentpotions.RepellentPotions;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;


public class RepellentPotionsPotionsRegistry
{
    public static final DeferredRegister<Potion> REGISTRY =
        DeferredRegister.create(RepellentPotions.MOD_ID, Registries.POTION);

    public static final RegistrySupplier<Potion> REPELLING = REGISTRY.register("repellent",
        () -> new Potion("repellent"));

    static
    {
        RepellentPotionsEffectsRegistry.EFFECT_MAP.forEach((entity, effect) ->
        {
            REGISTRY.register(entity + "_repellent",
                () -> new Potion(entity + "_repellent", new MobEffectInstance(effect.get(), 3600, 0)));
            REGISTRY.register("long_" + entity + "_repellent",
                () -> new Potion(entity + "_repellent", new MobEffectInstance(effect.get(), 9600, 0)));
            REGISTRY.register("extended_" + entity + "_repellent",
                () -> new Potion(entity + "_repellent", new MobEffectInstance(effect.get(), 24000, 0)));
        });
    }


    public static Holder<Potion> getPotion(String name)
    {
        return REGISTRY.getRegistrar().getHolder(ResourceLocation.fromNamespaceAndPath(RepellentPotions.MOD_ID, name));
    }


    public static void register()
    {
        REGISTRY.register();
    }
}