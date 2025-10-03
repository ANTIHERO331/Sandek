package net.sandek.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.recipe.RecipeType;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.sandek.screen.TerracottaOvenScreenHandler;

public class TerracottaOvenBlockEntity extends AbstractLeveledFurnaceBlockEntity {
    public static final MutableText CONTAINER_NAME = Text.translatable("container.oven");

    public TerracottaOvenBlockEntity(BlockPos pos, BlockState state) {
        this(0 , pos, state);
    }

    public TerracottaOvenBlockEntity(int furnaceLevel, BlockPos pos, BlockState state) {
        super(SandekBlockEntityTypes.TERRACOTTA_OVEN, furnaceLevel, pos, state, RecipeType.SMELTING);
    }

    @Override
    protected Text getContainerName() {
        return CONTAINER_NAME;
    }

    @Override
    protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) {
        return new TerracottaOvenScreenHandler(syncId, getFurnaceLevel(), playerInventory, this, propertyDelegate);
    }
}
