package net.sandek.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.recipe.RecipeType;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.sandek.screen.BlastingScreenHandler;

public class BlasterBlockEntity extends AbstractLeveledFurnaceBlockEntity {
    public static final MutableText CONTAINER_NAME = Text.translatable("container.blast_furnace");

    public BlasterBlockEntity(BlockPos pos, BlockState state) {
        this(0 , pos, state);
    }

    public BlasterBlockEntity(int furnaceLevel, BlockPos pos, BlockState state) {
        super(SandekBlockEntityTypes.BLASTER, furnaceLevel, pos, state, RecipeType.SMELTING);
    }

    @Override
    protected Text getContainerName() {
        return CONTAINER_NAME;
    }

    @Override
    protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) {
        return new BlastingScreenHandler(syncId, getFurnaceLevel(), playerInventory, this, this.propertyDelegate);
    }
}
