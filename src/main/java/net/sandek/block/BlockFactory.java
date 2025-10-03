package net.sandek.block;

import net.minecraft.block.*;
import net.minecraft.item.ToolMaterial;
import net.minecraft.sound.BlockSoundGroup;

public class BlockFactory {
    public static Block createNormal(AbstractBlock.Settings settings) {
        return new Block(settings);
    }

    public static CraftingTableBlock createCraftingTable(int level, AbstractBlock.Settings settings) {
        return new CraftingTableBlock(level, settings);
    }

    public static OvenBlock createOven(int level, float strength) {
        return new OvenBlock(level, AbstractBlock.Settings.create().strength(strength));
    }

    public static OvenBlock createOven(int level, float strength, BlockSoundGroup soundGroup) {
        return new OvenBlock(level, AbstractBlock.Settings.create().strength(strength).sounds(soundGroup));
    }

    public static FurnaceBlock createFurnace(int level, float strength) {
        return new FurnaceBlock(level, AbstractBlock.Settings.create().strength(strength));
    }

    public static FurnaceBlock createFurnace(int level, float strength, BlockSoundGroup soundGroup) {
        return new FurnaceBlock(level, AbstractBlock.Settings.create().strength(strength).sounds(soundGroup));
    }

    public static BlasterBlock createBlaster(int level, float strength) {
        return new BlasterBlock(level, AbstractBlock.Settings.create().strength(strength));
    }

    public static BlasterBlock createBlaster(int level, float strength, BlockSoundGroup soundGroup) {
        return new BlasterBlock(level, AbstractBlock.Settings.create().strength(strength).sounds(soundGroup));
    }

    public static SmokerBlock createSmoker(int level, float strength) {
        return new SmokerBlock(level, AbstractBlock.Settings.create().strength(strength));
    }

    public static SmokerBlock createSmoker(int level, float strength, BlockSoundGroup soundGroup) {
        return new SmokerBlock(level, AbstractBlock.Settings.create().strength(strength).sounds(soundGroup));
    }

    public static DamageableAnvilBlock createAnvil(int level, ToolMaterial material) {
        return new DamageableAnvilBlock(material, AbstractBlock.Settings.create().strength(material.getDurability() * 31f / 100f).sounds(BlockSoundGroup.ANVIL));
    }
}
