package lv.id.bonne.repellentpotions.client.fabric;


import lv.id.bonne.repellentpotions.client.RepellentPotionsClient;
import net.fabricmc.api.ClientModInitializer;


public final class RepellentPotionsFabricClient implements ClientModInitializer
{
    @Override
    public void onInitializeClient()
    {
        RepellentPotionsClient.init();
    }
}
