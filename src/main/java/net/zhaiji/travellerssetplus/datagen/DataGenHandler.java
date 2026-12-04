package net.zhaiji.travellerssetplus.datagen;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class DataGenHandler {
    public static void handlerGatherDataClient(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();

        generator.addProvider(true, new TravellersSetPlusLanguageProvider(packOutput, TravellersSetPlusLanguageProvider.EN_US));
        generator.addProvider(true, new TravellersSetPlusLanguageProvider(packOutput, TravellersSetPlusLanguageProvider.ZH_CN));
    }
}
