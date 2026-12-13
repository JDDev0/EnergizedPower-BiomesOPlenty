package me.jddev0.epbop.datagen;

import me.jddev0.ep.registry.EPRegistries;
import me.jddev0.epbop.EnergizedPowerBOPMod;
import me.jddev0.epbop.datagen.recipe.ModRecipeGenerator;
import me.jddev0.epbop.soil.EPBOPSoilTypes;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = EnergizedPowerBOPMod.MODID)
public class EnergizedPowerBOPDataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        //Dummy rename to better match Fabric
        GatherDataEvent.Client pack = event;

        pack.addProvider(ModSoilTypeTagProvider::new);
    }

    @SubscribeEvent
    public static void gatherDataRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.recipe(ModRecipeGenerator::new);

        event.add(EPRegistries.SOIL_TYPE, EPBOPSoilTypes::bootstrap);
    }
}
