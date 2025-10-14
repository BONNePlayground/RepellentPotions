package lv.id.bonne.repellentpotions.client.neoforge;


import lv.id.bonne.repellentpotions.RepellentPotions;
import lv.id.bonne.repellentpotions.client.RepellentPotionsClient;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;


@EventBusSubscriber(modid = RepellentPotions.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class RepellentPotionsNeoForgeClient
{
    @SubscribeEvent
    public static void init(FMLClientSetupEvent event)
    {
        RepellentPotionsClient.init();
    }
}
