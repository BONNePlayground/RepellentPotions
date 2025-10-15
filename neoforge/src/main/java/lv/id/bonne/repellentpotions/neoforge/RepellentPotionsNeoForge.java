package lv.id.bonne.repellentpotions.neoforge;


import lv.id.bonne.repellentpotions.RepellentPotions;
import lv.id.bonne.repellentpotions.events.PlatformEventFactory;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;


@Mod(RepellentPotions.MOD_ID)
@EventBusSubscriber(modid = RepellentPotions.MOD_ID, bus = EventBusSubscriber.Bus.GAME)
public final class RepellentPotionsNeoForge
{
    public RepellentPotionsNeoForge()
    {
        // Run our common setup.
        RepellentPotions.init();
    }

    @SubscribeEvent
    public static void registerBrewingRecipe(RegisterBrewingRecipesEvent event)
    {
        PlatformEventFactory.BREWING_RECIPE_REGISTRY_EVENT.invoker().registerRecipes(event.getBuilder());
    }
}
