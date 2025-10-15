package lv.id.bonne.repellentpotions;


import lv.id.bonne.repellentpotions.events.PlatformEventFactory;
import lv.id.bonne.repellentpotions.init.RepellentPotionsCreativeTabRegistry;
import lv.id.bonne.repellentpotions.init.RepellentPotionsEffectsRegistry;
import lv.id.bonne.repellentpotions.init.RepellentPotionsPotionsRegistry;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;


public final class RepellentPotions
{
    public static void init()
    {
        RepellentPotionsEffectsRegistry.register();
        RepellentPotionsPotionsRegistry.register();
        RepellentPotionsCreativeTabRegistry.register();

        PlatformEventFactory.BREWING_RECIPE_REGISTRY_EVENT.register(builder ->
        {
            builder.addMix(Potions.WATER, Items.HONEYCOMB, RepellentPotionsPotionsRegistry.getPotion("repellent"));

            addEntityMix(builder, "creeper", Items.STRING);
            addEntityMix(builder, "drowned", Items.PRISMARINE_SHARD);
            addEntityMix(builder, "enderman", Items.ENDER_PEARL);
            addEntityMix(builder, "phantom", Items.PHANTOM_MEMBRANE);
            addEntityMix(builder, "skeleton", Items.BONE);
            addEntityMix(builder, "spider", Items.SPIDER_EYE);
            addEntityMix(builder, "vex", Items.EMERALD);
            addEntityMix(builder, "zombie", Items.ROTTEN_FLESH);
        });
    }


    private static void addEntityMix(PotionBrewing.Builder builder, String entity, Item item)
    {
        builder.addMix(RepellentPotionsPotionsRegistry.getPotion("repellent"),
            item,
            RepellentPotionsPotionsRegistry.getPotion(entity + "_repellent"));
        builder.addMix(RepellentPotionsPotionsRegistry.getPotion(entity + "_repellent"),
            Items.REDSTONE,
            RepellentPotionsPotionsRegistry.getPotion("long_" + entity + "_repellent"));
        builder.addMix(RepellentPotionsPotionsRegistry.getPotion("long_" + entity + "_repellent"),
            Items.REDSTONE,
            RepellentPotionsPotionsRegistry.getPotion("extended_" + entity + "_repellent"));
    }


    public static final String MOD_ID = "repellent_potions";
}
