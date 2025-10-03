package net.sandek.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.recipe.AbstractCookingRecipe;
import net.minecraft.recipe.RecipeType;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sandek.api.LeveledFurnace;

public abstract class AbstractLeveledFurnaceBlockEntity extends AbstractFurnaceBlockEntity {
    protected AbstractLeveledFurnaceBlockEntity(BlockEntityType<?> blockEntityType, int furnaceLevel, BlockPos pos, BlockState state, RecipeType<? extends AbstractCookingRecipe> recipeType) {
        super(blockEntityType, pos, state, recipeType);
        setFurnaceLevel(furnaceLevel);
    }

    public static void tick(World world, BlockPos pos, BlockState state, AbstractLeveledFurnaceBlockEntity blockEntity) {
        AbstractFurnaceBlockEntity.tick(world, pos, state, blockEntity);
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.writeNbt(nbt, registryLookup);
        nbt.putByte("FurnaceLevel", (byte) getFurnaceLevel());
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);
        setFurnaceLevel(nbt.getByte("FurnaceLevel"));
    }

    public int getFurnaceLevel() {
        return ((LeveledFurnace) this).getFurnaceLevelInternal();
    }

    private void setFurnaceLevel(int furnaceLevel) {
        ((LeveledFurnace) this).setFurnaceLevelInternal(furnaceLevel);
    }
}
