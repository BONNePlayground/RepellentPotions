package lv.id.bonne.repellentpotions.neoforge;


import lv.id.bonne.repellentpotions.RepellentPotions;
import lv.id.bonne.repellentpotions.events.PlatformEventFactory;
import lv.id.bonne.repellentpotions.init.RepellentPotionsCreativeTabRegistry;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;


@Mod(RepellentPotions.MOD_ID)
public final class RepellentPotionsNeoForge
{
    public RepellentPotionsNeoForge()
    {
        // Run our common setup.
        RepellentPotions.init();
        NeoForge.EVENT_BUS.addListener(RepellentPotionsNeoForge::registerBrewingRecipe);
    }


    public static void registerBrewingRecipe(RegisterBrewingRecipesEvent event)
    {
        PlatformEventFactory.BREWING_RECIPE_REGISTRY_EVENT.invoker().registerRecipes(event.getBuilder());
    }


    @EventBusSubscriber(modid = RepellentPotions.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
    public static final class RepellentPotionsNeoForgeEvents
    {
        @SubscribeEvent
        public static void onCommonSetup(FMLCommonSetupEvent event)
        {
            RepellentPotionsCreativeTabRegistry.registerItems();
        }
    }
}
