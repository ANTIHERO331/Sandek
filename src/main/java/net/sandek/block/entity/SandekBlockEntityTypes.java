package net.sandek.block.entity;

import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.sandek.block.SandekBlocks;
import net.sandek.main.Sandek;

public class SandekBlockEntityTypes {
    public static final BlockEntityType<OvenBlockEntity> OVEN = create("oven", BlockEntityType.Builder.create(
            OvenBlockEntity::new,
            SandekBlocks.CLAY_OVEN
    ));
    public static final BlockEntityType<TerracottaOvenBlockEntity> TERRACOTTA_OVEN = create("terracotta_oven", BlockEntityType.Builder.create(
            TerracottaOvenBlockEntity::new,
            SandekBlocks.TERRACOTTA_OVEN,
            SandekBlocks.WHITE_TERRACOTTA_OVEN,
            SandekBlocks.ORANGE_TERRACOTTA_OVEN,
            SandekBlocks.MAGENTA_TERRACOTTA_OVEN,
            SandekBlocks.LIGHT_BLUE_TERRACOTTA_OVEN,
            SandekBlocks.YELLOW_TERRACOTTA_OVEN,
            SandekBlocks.LIME_TERRACOTTA_OVEN,
            SandekBlocks.PINK_TERRACOTTA_OVEN,
            SandekBlocks.GRAY_TERRACOTTA_OVEN,
            SandekBlocks.LIGHT_GRAY_TERRACOTTA_OVEN,
            SandekBlocks.CYAN_TERRACOTTA_OVEN,
            SandekBlocks.PURPLE_TERRACOTTA_OVEN,
            SandekBlocks.BLUE_TERRACOTTA_OVEN,
            SandekBlocks.BROWN_TERRACOTTA_OVEN,
            SandekBlocks.GREEN_TERRACOTTA_OVEN,
            SandekBlocks.RED_TERRACOTTA_OVEN,
            SandekBlocks.BLACK_TERRACOTTA_OVEN
    ));
    public static final BlockEntityType<FurnaceBlockEntity> FURNACE = create("furnace", BlockEntityType.Builder.create(
            FurnaceBlockEntity::new,
            SandekBlocks.SANDSTONE_FURNACE,
            SandekBlocks.RED_SANDSTONE_FURNACE,
            SandekBlocks.NETHERRACK_FURNACE,
            SandekBlocks.STONE_FURNACE,
            SandekBlocks.GRANITE_FURNACE,
            SandekBlocks.DIORITE_FURNACE,
            SandekBlocks.ANDESITE_FURNACE,
            SandekBlocks.DEEPSLATE_FURNACE,
            SandekBlocks.OBSIDIAN_FURNACE,
            SandekBlocks.BASALT_FURNACE
    ));
    public static final BlockEntityType<BlasterBlockEntity> BLASTER = create("blaster", BlockEntityType.Builder.create(
            BlasterBlockEntity::new,
            SandekBlocks.STONE_BLASTING_FURNACE,
            SandekBlocks.GRANITE_BLASTING_FURNACE,
            SandekBlocks.DIORITE_BLASTING_FURNACE,
            SandekBlocks.ANDESITE_BLASTING_FURNACE,
            SandekBlocks.DEEPSLATE_BLASTING_FURNACE,
            SandekBlocks.OBSIDIAN_BLASTING_FURNACE,
            SandekBlocks.BASALT_BLASTING_FURNACE
    ));
    public static final BlockEntityType<SmokerBlockEntity> SMOKER = create("smoker", BlockEntityType.Builder.create(
            SmokerBlockEntity::new,
            SandekBlocks.SMOKER
    ));
    public static final BlockEntityType<DamageableAnvilBlockEntity> DAMAGEABLE_ANVIL = create("damageable_anvil", BlockEntityType.Builder.create(
            DamageableAnvilBlockEntity::new,
            SandekBlocks.COPPER_ANVIL,
            SandekBlocks.SILVER_ANVIL,
            SandekBlocks.GOLDEN_ANVIL,
            SandekBlocks.IRON_ANVIL,
            SandekBlocks.STEEL_ANVIL,
            SandekBlocks.MITHRIL_ANVIL
    ));

    public static void init() {}

    private static <T extends BlockEntity> BlockEntityType<T> create(String id, BlockEntityType.Builder<T> builder) {
        return Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(Sandek.ID, id), builder.build());
    }
}
