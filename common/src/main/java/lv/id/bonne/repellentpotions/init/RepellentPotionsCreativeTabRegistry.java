//
// Created by BONNe
// Copyright - 2025
//


package lv.id.bonne.repellentpotions.init;


import java.util.List;

import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import lv.id.bonne.repellentpotions.RepellentPotions;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;


public class RepellentPotionsCreativeTabRegistry
{
    public static void register()
    {
        REGISTRY.register();
    }


    public static void registerItems()
    {
        List.of(Items.TIPPED_ARROW, Items.POTION, Items.SPLASH_POTION, Items.LINGERING_POTION).forEach(item ->
        {
            // Register repellent base potion
            CreativeTabRegistry.appendStack(RepellentPotionsCreativeTabRegistry.REPELLENT_POTIONS_TAB,
                PotionContents.createItemStack(item, RepellentPotionsPotionsRegistry.REPELLING));

            RepellentPotionsEffectsRegistry.EFFECT_MAP.keySet().stream().sorted().forEach(entry ->
            {
                CreativeTabRegistry.appendStack(RepellentPotionsCreativeTabRegistry.REPELLENT_POTIONS_TAB,
                    PotionContents.createItemStack(item, RepellentPotionsPotionsRegistry.getPotion(entry + "_repellent")),
                    PotionContents.createItemStack(item, RepellentPotionsPotionsRegistry.getPotion("long_" + entry + "_repellent")),
                    PotionContents.createItemStack(item, RepellentPotionsPotionsRegistry.getPotion("extended_" + entry + "_repellent")));
            });
        });
    }

    private static final DeferredRegister<CreativeModeTab> REGISTRY =
        DeferredRegister.create(RepellentPotions.MOD_ID, Registries.CREATIVE_MODE_TAB);

    public static final RegistrySupplier<CreativeModeTab> REPELLENT_POTIONS_TAB =
        REGISTRY.register(RepellentPotions.MOD_ID, () ->
            CreativeTabRegistry.create(Component.translatable("category.repellent_potions.name"),
                () -> new ItemStack(Items.POTION)));
}
