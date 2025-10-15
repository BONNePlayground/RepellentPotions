//
// Created by BONNe
// Copyright - 2025
//


package lv.id.bonne.repellentpotions.events;


import dev.architectury.event.Event;
import dev.architectury.event.EventFactory;
import net.minecraft.world.item.alchemy.PotionBrewing;


public interface PlatformEventFactory
{
    Event<BrewingRecipeRegistryEvent> BREWING_RECIPE_REGISTRY_EVENT = EventFactory.createLoop();


    interface BrewingRecipeRegistryEvent
    {
        void registerRecipes(PotionBrewing.Builder builder);
    }
}