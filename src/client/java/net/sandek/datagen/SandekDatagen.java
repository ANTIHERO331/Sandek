package net.sandek.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class SandekDatagen implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
//        pack.addProvider(SandekBlockTagGen::new);
//        pack.addProvider(SandekItemTagGen::new);
//        pack.addProvider(SandekRecipeGen::new);
//        pack.addProvider(SandekBlockLootTableGen::new);
//        pack.addProvider(SandekAdvancementGen::new);
//        pack.addProvider(SandekModelGen::new);
        pack.addProvider(SandekENLanguageGen::new);
        pack.addProvider(SandekCNLanguageGen::new);
    }
}
