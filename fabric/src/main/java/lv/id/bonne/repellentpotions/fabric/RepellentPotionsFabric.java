package lv.id.bonne.repellentpotions.fabric;


import lv.id.bonne.repellentpotions.RepellentPotions;
import lv.id.bonne.repellentpotions.events.PlatformEventFactory;
import lv.id.bonne.repellentpotions.init.RepellentPotionsCreativeTabRegistry;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;


public final class RepellentPotionsFabric implements ModInitializer
{
    @Override
    public void onInitialize()
    {
        // This code runs as soon as Minecraft is in a mod-load-ready state.
        // However, some things (like resources) may still be uninitialized.
        // Proceed with mild caution.

        // Run our common setup.
        RepellentPotions.init();
        RepellentPotionsCreativeTabRegistry.registerItems();

        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder ->
            PlatformEventFactory.BREWING_RECIPE_REGISTRY_EVENT.invoker().registerRecipes(builder));
    }
}
