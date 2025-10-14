package lv.id.bonne.repellentpotions;


import lv.id.bonne.repellentpotions.init.RepellentPotionsEffectsRegistry;
import lv.id.bonne.repellentpotions.init.RepellentPotionsPotionsRegistry;


public final class RepellentPotions
{
    public static void init()
    {
        RepellentPotionsEffectsRegistry.register();
        RepellentPotionsPotionsRegistry.register();
    }

    public static final String MOD_ID = "repellent_potions";
}
