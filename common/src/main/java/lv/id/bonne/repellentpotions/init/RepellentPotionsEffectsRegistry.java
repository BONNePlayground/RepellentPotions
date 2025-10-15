package lv.id.bonne.repellentpotions.init;


import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import lv.id.bonne.repellentpotions.RepellentPotions;
import lv.id.bonne.repellentpotions.effects.EntityRepellingEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.EntityType;


public class RepellentPotionsEffectsRegistry
{
    public static final DeferredRegister<MobEffect> REGISTRY =
        DeferredRegister.create(RepellentPotions.MOD_ID, Registries.MOB_EFFECT);

    private static final RegistrySupplier<MobEffect> CREEPER_REGISTRY_EFFECT = REGISTRY.register(
        "creeper_repellent",
        () -> new EntityRepellingEffect(MobEffectCategory.NEUTRAL, 0x55FF55, EntityType.CREEPER)
    );

    private static final RegistrySupplier<MobEffect> DROWNED_REGISTRY_EFFECT = REGISTRY.register(
        "drowned_repellent",
        () -> new EntityRepellingEffect(MobEffectCategory.NEUTRAL, 0x2A8EA0, EntityType.DROWNED)
    );

    private static final RegistrySupplier<MobEffect> ENDERMAN_REGISTRY_EFFECT = REGISTRY.register(
        "enderman_repellent",
        () -> new EntityRepellingEffect(MobEffectCategory.NEUTRAL, 0x551A8B, EntityType.ENDERMAN)
    );

    private static final RegistrySupplier<MobEffect> PHANTOM_REGISTRY_EFFECT = REGISTRY.register(
        "phantom_repellent",
        () -> new EntityRepellingEffect(MobEffectCategory.NEUTRAL, 0x6A76D8, EntityType.PHANTOM)
    );

    private static final RegistrySupplier<MobEffect> SKELETON_REGISTRY_EFFECT = REGISTRY.register(
        "skeleton_repellent",
        () -> new EntityRepellingEffect(MobEffectCategory.NEUTRAL, 0xCFCFCF, EntityType.SKELETON, EntityType.BOGGED, EntityType.STRAY, EntityType.WITHER_SKELETON)
    );

    private static final RegistrySupplier<MobEffect> SPIDER_REGISTRY_EFFECT = REGISTRY.register(
        "spider_repellent",
        () -> new EntityRepellingEffect(MobEffectCategory.NEUTRAL, 0x3B0A0A, EntityType.SPIDER, EntityType.CAVE_SPIDER)
    );

    private static final RegistrySupplier<MobEffect> VEX_REGISTRY_EFFECT = REGISTRY.register(
        "vex_repellent",
        () -> new EntityRepellingEffect(MobEffectCategory.NEUTRAL, 0x9EC3E7, EntityType.VEX)
    );

    private static final RegistrySupplier<MobEffect> ZOMBIE_REGISTRY_EFFECT = REGISTRY.register(
        "zombie_repellent",
        () -> new EntityRepellingEffect(MobEffectCategory.NEUTRAL, 0x4C9A4C, EntityType.ZOMBIE, EntityType.HUSK, EntityType.ZOMBIE_VILLAGER)
    );


    public static Supplier<Holder<MobEffect>> CREEPER_REPELLING_EFFECT = () ->
        REGISTRY.getRegistrar().getHolder(CREEPER_REGISTRY_EFFECT.getKey());

    public static Supplier<Holder<MobEffect>> DROWNED_REPELLING_EFFECT = () ->
        REGISTRY.getRegistrar().getHolder(DROWNED_REGISTRY_EFFECT.getKey());

    public static Supplier<Holder<MobEffect>> ENDERMAN_REPELLING_EFFECT = () ->
        REGISTRY.getRegistrar().getHolder(ENDERMAN_REGISTRY_EFFECT.getKey());

    public static Supplier<Holder<MobEffect>> PHANTOM_REPELLING_EFFECT = () ->
        REGISTRY.getRegistrar().getHolder(PHANTOM_REGISTRY_EFFECT.getKey());

    public static Supplier<Holder<MobEffect>> SKELETON_REPELLING_EFFECT = () ->
        REGISTRY.getRegistrar().getHolder(SKELETON_REGISTRY_EFFECT.getKey());

    public static Supplier<Holder<MobEffect>> SPIDER_REPELLING_EFFECT = () ->
        REGISTRY.getRegistrar().getHolder(SPIDER_REGISTRY_EFFECT.getKey());

    public static Supplier<Holder<MobEffect>> VEX_REPELLING_EFFECT = () ->
        REGISTRY.getRegistrar().getHolder(VEX_REGISTRY_EFFECT.getKey());

    public static Supplier<Holder<MobEffect>> ZOMBIE_REPELLING_EFFECT = () ->
        REGISTRY.getRegistrar().getHolder(ZOMBIE_REGISTRY_EFFECT.getKey());

    public static void register()
    {
        REGISTRY.register();
        EFFECT_MAP.put("creeper", CREEPER_REPELLING_EFFECT);
        EFFECT_MAP.put("drowned", DROWNED_REPELLING_EFFECT);
        EFFECT_MAP.put("enderman", ENDERMAN_REPELLING_EFFECT);
        EFFECT_MAP.put("phantom", PHANTOM_REPELLING_EFFECT);
        EFFECT_MAP.put("skeleton", SKELETON_REPELLING_EFFECT);
        EFFECT_MAP.put("spider", SPIDER_REPELLING_EFFECT);
        EFFECT_MAP.put("vex", VEX_REPELLING_EFFECT);
        EFFECT_MAP.put("zombie", ZOMBIE_REPELLING_EFFECT);
    }

    public final static Map<String, Supplier<Holder<MobEffect>>> EFFECT_MAP = new HashMap<>();
}