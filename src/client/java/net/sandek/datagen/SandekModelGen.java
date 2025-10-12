package net.sandek.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.block.Block;
import net.minecraft.data.client.*;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.sandek.item.SandekItems;
import net.sandek.main.Sandek;

import java.util.Arrays;

import static net.sandek.item.SandekItems.*;

class SandekModelGen extends FabricModelProvider {
    public SandekModelGen(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
//        blockStateModelGenerator.registerSimpleCubeAll(SandekBlocks.SILVER_ORE);
//        blockStateModelGenerator.registerSimpleCubeAll(SandekBlocks.DEEPSLATE_SILVER_ORE);
//        blockStateModelGenerator.registerSimpleCubeAll(SandekBlocks.MITHRIL_ORE);
//        blockStateModelGenerator.registerSimpleCubeAll(SandekBlocks.DEEPSLATE_MITHRIL_ORE);
//        blockStateModelGenerator.registerSimpleCubeAll(SandekBlocks.SILVER_BLOCK);
//        blockStateModelGenerator.registerSimpleCubeAll(SandekBlocks.STEEL_BLOCK);
//        blockStateModelGenerator.registerSimpleCubeAll(SandekBlocks.MITHRIL_BLOCK);
//        blockStateModelGenerator.registerSimpleCubeAll(SandekBlocks.RAW_SILVER_BLOCK);
//        blockStateModelGenerator.registerSimpleCubeAll(SandekBlocks.RAW_MITHRIL_BLOCK);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.OAK_FLINT_TOOLBENCH, Blocks.OAK_LOG, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.SPRUCE_FLINT_TOOLBENCH, Blocks.SPRUCE_LOG, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.BIRCH_FLINT_TOOLBENCH, Blocks.BIRCH_LOG, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.JUNGLE_FLINT_TOOLBENCH, Blocks.JUNGLE_LOG, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.ACACIA_FLINT_TOOLBENCH, Blocks.ACACIA_LOG, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.CHERRY_FLINT_TOOLBENCH, Blocks.CHERRY_LOG, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.DARK_OAK_FLINT_TOOLBENCH, Blocks.DARK_OAK_LOG, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.MANGROVE_FLINT_TOOLBENCH, Blocks.MANGROVE_LOG, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.CRIMSON_FLINT_TOOLBENCH, Blocks.CRIMSON_STEM, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.WARPED_FLINT_TOOLBENCH, Blocks.WARPED_STEM, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.OAK_OBSIDIAN_TOOLBENCH, Blocks.OAK_LOG, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.SPRUCE_OBSIDIAN_TOOLBENCH, Blocks.SPRUCE_LOG, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.BIRCH_OBSIDIAN_TOOLBENCH, Blocks.BIRCH_LOG, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.JUNGLE_OBSIDIAN_TOOLBENCH, Blocks.JUNGLE_LOG, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.ACACIA_OBSIDIAN_TOOLBENCH, Blocks.ACACIA_LOG, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.CHERRY_OBSIDIAN_TOOLBENCH, Blocks.CHERRY_LOG, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.DARK_OAK_OBSIDIAN_TOOLBENCH, Blocks.DARK_OAK_LOG, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.MANGROVE_OBSIDIAN_TOOLBENCH, Blocks.MANGROVE_LOG, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.CRIMSON_OBSIDIAN_TOOLBENCH, Blocks.CRIMSON_STEM, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.WARPED_OBSIDIAN_TOOLBENCH, Blocks.WARPED_STEM, SandekModelGen::withCustomTop);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.OAK_COPPER_CRAFTING_TABLE, Blocks.OAK_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.SPRUCE_COPPER_CRAFTING_TABLE, Blocks.SPRUCE_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.BIRCH_COPPER_CRAFTING_TABLE, Blocks.BIRCH_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.JUNGLE_COPPER_CRAFTING_TABLE, Blocks.JUNGLE_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.ACACIA_COPPER_CRAFTING_TABLE, Blocks.ACACIA_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.CHERRY_COPPER_CRAFTING_TABLE, Blocks.CHERRY_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.MANGROVE_COPPER_CRAFTING_TABLE, Blocks.MANGROVE_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.CRIMSON_COPPER_CRAFTING_TABLE, Blocks.CRIMSON_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.WARPED_COPPER_CRAFTING_TABLE, Blocks.WARPED_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.OAK_SILVER_CRAFTING_TABLE, Blocks.OAK_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.SPRUCE_SILVER_CRAFTING_TABLE, Blocks.SPRUCE_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.BIRCH_SILVER_CRAFTING_TABLE, Blocks.BIRCH_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.JUNGLE_SILVER_CRAFTING_TABLE, Blocks.JUNGLE_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.ACACIA_SILVER_CRAFTING_TABLE, Blocks.ACACIA_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.CHERRY_SILVER_CRAFTING_TABLE, Blocks.CHERRY_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.MANGROVE_SILVER_CRAFTING_TABLE, Blocks.MANGROVE_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.CRIMSON_SILVER_CRAFTING_TABLE, Blocks.CRIMSON_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.WARPED_SILVER_CRAFTING_TABLE, Blocks.WARPED_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.OAK_GOLDEN_CRAFTING_TABLE, Blocks.OAK_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.SPRUCE_GOLDEN_CRAFTING_TABLE, Blocks.SPRUCE_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.BIRCH_GOLDEN_CRAFTING_TABLE, Blocks.BIRCH_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.JUNGLE_GOLDEN_CRAFTING_TABLE, Blocks.JUNGLE_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.ACACIA_GOLDEN_CRAFTING_TABLE, Blocks.ACACIA_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.CHERRY_GOLDEN_CRAFTING_TABLE, Blocks.CHERRY_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.MANGROVE_GOLDEN_CRAFTING_TABLE, Blocks.MANGROVE_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.CRIMSON_GOLDEN_CRAFTING_TABLE, Blocks.CRIMSON_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.WARPED_GOLDEN_CRAFTING_TABLE, Blocks.WARPED_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.OAK_IRON_CRAFTING_TABLE, Blocks.OAK_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.SPRUCE_IRON_CRAFTING_TABLE, Blocks.SPRUCE_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.BIRCH_IRON_CRAFTING_TABLE, Blocks.BIRCH_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.JUNGLE_IRON_CRAFTING_TABLE, Blocks.JUNGLE_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.ACACIA_IRON_CRAFTING_TABLE, Blocks.ACACIA_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.CHERRY_IRON_CRAFTING_TABLE, Blocks.CHERRY_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.MANGROVE_IRON_CRAFTING_TABLE, Blocks.MANGROVE_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.CRIMSON_IRON_CRAFTING_TABLE, Blocks.CRIMSON_PLANKS, SandekModelGen::createCraftingTable);
//        blockStateModelGenerator.registerCubeWithCustomTextures(SandekBlocks.WARPED_IRON_CRAFTING_TABLE, Blocks.WARPED_PLANKS, SandekModelGen::createCraftingTable);
//
//        Registries.BLOCK.forEach(block -> {
//            if (block instanceof SmokerBlock) blockStateModelGenerator.registerCooker(block, TexturedModel.ORIENTABLE_WITH_BOTTOM);
//            else if (block instanceof AbstractLeveledFurnaceBlock) blockStateModelGenerator.registerCooker(block, TexturedModel.ORIENTABLE);
//        });
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
//        itemModelGenerator.register(FLINT_SHARD, Models.GENERATED);
//        itemModelGenerator.register(OBSIDIAN_SHARD, Models.GENERATED);
//        itemModelGenerator.register(EMERALD_SHARD, Models.GENERATED);
//        itemModelGenerator.register(DIAMOND_SHARD, Models.GENERATED);
//        itemModelGenerator.register(QUARTZ_SHARD, Models.GENERATED);
//        itemModelGenerator.register(SINEW, Models.GENERATED);
//        itemModelGenerator.register(COPPER_NUGGET, Models.GENERATED);
//        itemModelGenerator.register(SILVER_INGOT, Models.GENERATED);
//        itemModelGenerator.register(SILVER_NUGGET, Models.GENERATED);
//        itemModelGenerator.register(STEEL_INGOT, Models.GENERATED);
//        itemModelGenerator.register(STEEL_NUGGET, Models.GENERATED);
//        itemModelGenerator.register(MITHRIL_INGOT, Models.GENERATED);
//        itemModelGenerator.register(MITHRIL_NUGGET, Models.GENERATED);
//        itemModelGenerator.register(NETHERITE_NUGGET, Models.GENERATED);
//        itemModelGenerator.register(RAW_SILVER, Models.GENERATED);
//        itemModelGenerator.register(RAW_MITHRIL, Models.GENERATED);
//        itemModelGenerator.register(MANURE, Models.GENERATED);
//        itemModelGenerator.register(LETTUCE, Models.GENERATED);
//        itemModelGenerator.register(WILD_GARNISH, Models.GENERATED);
//        itemModelGenerator.register(MILK_BOWL, Models.GENERATED);
//        itemModelGenerator.register(WATER_BOWL, Models.GENERATED);
//        itemModelGenerator.register(CHEESE, Models.GENERATED);
//        itemModelGenerator.register(RAW_BONE_STEW, Models.GENERATED);
//        itemModelGenerator.register(BONE_STEW, Models.GENERATED);

//        itemModelGenerator.register(FLINT_HATCHET, Models.HANDHELD);
//        itemModelGenerator.register(FLINT_AXE, Models.HANDHELD);
//        itemModelGenerator.register(FLINT_SHOVEL, Models.HANDHELD);
//        itemModelGenerator.register(FLINT_KNIFE, Models.HANDHELD);
//        itemModelGenerator.register(OBSIDIAN_HATCHET, Models.HANDHELD);
//        itemModelGenerator.register(OBSIDIAN_AXE, Models.HANDHELD);
//        itemModelGenerator.register(OBSIDIAN_SHOVEL, Models.HANDHELD);
//        itemModelGenerator.register(OBSIDIAN_KNIFE, Models.HANDHELD);
//        for (Item item : Registries.ITEM)
//            if (item instanceof ArmorItem armorItem && !Objects.equals(Registries.ITEM.getId(item).getNamespace(), Identifier.DEFAULT_NAMESPACE))
//                itemModelGenerator.registerArmor(armorItem);
//        itemModelGenerator.register(OXIDIZED_COPPER_SWORD, Models.HANDHELD);
//        itemModelGenerator.register(OXIDIZED_COPPER_PICKAXE, Models.HANDHELD);
//        itemModelGenerator.register(OXIDIZED_COPPER_AXE, Models.HANDHELD);
//        itemModelGenerator.register(OXIDIZED_COPPER_SHOVEL, Models.HANDHELD);
//        itemModelGenerator.register(OXIDIZED_COPPER_HOE, Models.HANDHELD);
//        itemModelGenerator.register(OXIDIZED_COPPER_DAGGER, Models.HANDHELD);
//        itemModelGenerator.register(OXIDIZED_COPPER_HAMMER, Models.HANDHELD);
//        itemModelGenerator.register(OXIDIZED_COPPER_HATCHET, Models.HANDHELD);
//        itemModelGenerator.register(OXIDIZED_COPPER_BATTLEAXE, Models.HANDHELD);
//        itemModelGenerator.register(OXIDIZED_COPPER_MATTOCK, Models.HANDHELD);
//        itemModelGenerator.register(OXIDIZED_COPPER_SCYTHE, Models.HANDHELD);
//        itemModelGenerator.register(OXIDIZED_COPPER_KNIFE, Models.HANDHELD);
//        itemModelGenerator.register(COPPER_SWORD, Models.HANDHELD);
//        itemModelGenerator.register(COPPER_PICKAXE, Models.HANDHELD);
//        itemModelGenerator.register(COPPER_AXE, Models.HANDHELD);
//        itemModelGenerator.register(COPPER_SHOVEL, Models.HANDHELD);
//        itemModelGenerator.register(COPPER_HOE, Models.HANDHELD);
//        itemModelGenerator.register(COPPER_DAGGER, Models.HANDHELD);
//        itemModelGenerator.register(COPPER_HAMMER, Models.HANDHELD);
//        itemModelGenerator.register(COPPER_HATCHET, Models.HANDHELD);
//        itemModelGenerator.register(COPPER_BATTLEAXE, Models.HANDHELD);
//        itemModelGenerator.register(COPPER_MATTOCK, Models.HANDHELD);
//        itemModelGenerator.register(COPPER_SCYTHE, Models.HANDHELD);
//        itemModelGenerator.register(COPPER_KNIFE, Models.HANDHELD);
//        itemModelGenerator.register(SILVER_SWORD, Models.HANDHELD);
//        itemModelGenerator.register(SILVER_PICKAXE, Models.HANDHELD);
//        itemModelGenerator.register(SILVER_AXE, Models.HANDHELD);
//        itemModelGenerator.register(SILVER_SHOVEL, Models.HANDHELD);
//        itemModelGenerator.register(SILVER_HOE, Models.HANDHELD);
//        itemModelGenerator.register(SILVER_DAGGER, Models.HANDHELD);
//        itemModelGenerator.register(SILVER_HAMMER, Models.HANDHELD);
//        itemModelGenerator.register(SILVER_HATCHET, Models.HANDHELD);
//        itemModelGenerator.register(SILVER_BATTLEAXE, Models.HANDHELD);
//        itemModelGenerator.register(SILVER_MATTOCK, Models.HANDHELD);
//        itemModelGenerator.register(SILVER_SCYTHE, Models.HANDHELD);
//        itemModelGenerator.register(SILVER_KNIFE, Models.HANDHELD);
//        itemModelGenerator.register(GOLDEN_DAGGER, Models.HANDHELD);
//        itemModelGenerator.register(GOLDEN_HAMMER, Models.HANDHELD);
//        itemModelGenerator.register(GOLDEN_HATCHET, Models.HANDHELD);
//        itemModelGenerator.register(GOLDEN_BATTLEAXE, Models.HANDHELD);
//        itemModelGenerator.register(GOLDEN_MATTOCK, Models.HANDHELD);
//        itemModelGenerator.register(GOLDEN_SCYTHE, Models.HANDHELD);
//        itemModelGenerator.register(GOLDEN_KNIFE, Models.HANDHELD);
//        itemModelGenerator.register(RUSTED_IRON_SWORD, Models.HANDHELD);
//        itemModelGenerator.register(RUSTED_IRON_PICKAXE, Models.HANDHELD);
//        itemModelGenerator.register(RUSTED_IRON_AXE, Models.HANDHELD);
//        itemModelGenerator.register(RUSTED_IRON_SHOVEL, Models.HANDHELD);
//        itemModelGenerator.register(RUSTED_IRON_HOE, Models.HANDHELD);
//        itemModelGenerator.register(RUSTED_IRON_DAGGER, Models.HANDHELD);
//        itemModelGenerator.register(RUSTED_IRON_HAMMER, Models.HANDHELD);
//        itemModelGenerator.register(RUSTED_IRON_HATCHET, Models.HANDHELD);
//        itemModelGenerator.register(RUSTED_IRON_BATTLEAXE, Models.HANDHELD);
//        itemModelGenerator.register(RUSTED_IRON_MATTOCK, Models.HANDHELD);
//        itemModelGenerator.register(RUSTED_IRON_SCYTHE, Models.HANDHELD);
//        itemModelGenerator.register(RUSTED_IRON_KNIFE, Models.HANDHELD);
//        itemModelGenerator.register(IRON_DAGGER, Models.HANDHELD);
//        itemModelGenerator.register(IRON_HAMMER, Models.HANDHELD);
//        itemModelGenerator.register(IRON_HATCHET, Models.HANDHELD);
//        itemModelGenerator.register(IRON_BATTLEAXE, Models.HANDHELD);
//        itemModelGenerator.register(IRON_MATTOCK, Models.HANDHELD);
//        itemModelGenerator.register(IRON_SCYTHE, Models.HANDHELD);
//        itemModelGenerator.register(IRON_KNIFE, Models.HANDHELD);
//        itemModelGenerator.register(COPPER_SHEARS, Models.HANDHELD);
//        itemModelGenerator.register(SILVER_SHEARS, Models.HANDHELD);
//        itemModelGenerator.register(GOLDEN_SHEARS, Models.HANDHELD);
//        itemModelGenerator.register(IRON_SHEARS, Models.HANDHELD);
//        itemModelGenerator.register(STEEL_SHEARS, Models.HANDHELD);
//        itemModelGenerator.register(MITHRIL_SHEARS, Models.HANDHELD);
//        itemModelGenerator.register(NETHERITE_SHEARS, Models.HANDHELD);
        itemModelGenerator.register(DEBUG_CAPSULE, Models.GENERATED);
    }

    public static TextureMap withCustomTop(Block custom, Block block) {
        return new TextureMap()
                .put(TextureKey.PARTICLE, TextureMap.getId(block))
                .put(TextureKey.UP, TextureMap.getId(custom))
                .put(TextureKey.SIDE, TextureMap.getId(block))
                .put(TextureKey.DOWN, TextureMap.getSubId(block, "_top"));
    }

    public static TextureMap createCraftingTable(Block block, Block bottom) {
        return new TextureMap()
                .put(TextureKey.PARTICLE, TextureMap.getSubId(block, "_front"))
                .put(TextureKey.DOWN, TextureMap.getId(bottom))
                .put(TextureKey.UP, getIdWithoutMaterial(block))
                .put(TextureKey.NORTH, TextureMap.getSubId(block, "_front"))
                .put(TextureKey.EAST, TextureMap.getSubId(block, "_side"))
                .put(TextureKey.SOUTH, TextureMap.getSubId(block, "_side"))
                .put(TextureKey.WEST, TextureMap.getSubId(block, "_front"));
    }

    private static Identifier getIdWithoutMaterial(Block craftingTable) {
        String nameSpace = Registries.BLOCK.getId(craftingTable).getNamespace();
        String path = Registries.BLOCK.getId(craftingTable).getPath();
        String[] strings = path.split("_");
        StringBuilder newPathBuilder = new StringBuilder();
        for (int i = 0; i < strings.length; i++) {
            if (i == 1) continue;
            String string = strings[i];
            newPathBuilder.append(string);
            if (i < strings.length - 1) newPathBuilder.append('_');
        }

        Sandek.LOGGER.debug("newPathBuilder value: {}, strings value: {}", newPathBuilder, Arrays.toString(strings));

        return Identifier.of(nameSpace, "block/" + newPathBuilder);
    }
}
