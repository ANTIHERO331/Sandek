package net.sandek.entity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sandek.block.entity.DamageableAnvilBlockEntity;

public class FallingAnvilEntity extends FallingBlockEntity {
    private int anvilMaxDamage = 0;
    private int anvilDurability = 0;

    public FallingAnvilEntity(EntityType<? extends FallingBlockEntity> entityType, World world) {
        super(entityType, world);
    }

    public FallingAnvilEntity(int anvilMaxDamage, int anvilDurability, EntityType<? extends FallingBlockEntity> entityType, World world) {
        this(SandekEntityTypes.FALLING_ANVIL, world);
        this.anvilMaxDamage = anvilMaxDamage;
        this.anvilDurability = anvilDurability;
    }

    public static FallingAnvilEntity spawnFromBlock(World world, BlockPos pos, BlockState state) {
        BlockEntity blockEntity = world.getBlockEntity(pos);
        FallingAnvilEntity fallingAnvil = (FallingAnvilEntity) FallingBlockEntity.spawnFromBlock(
                world, pos, state.contains(Properties.WATERLOGGED) ? state.with(Properties.WATERLOGGED, false) : state);
        if (!(blockEntity instanceof DamageableAnvilBlockEntity anvilBlockEntity)) return fallingAnvil;
        fallingAnvil.anvilMaxDamage = anvilBlockEntity.anvilMaxDamage;
        fallingAnvil.anvilDurability = anvilBlockEntity.anvilDurability;
        world.setBlockState(pos, state.getFluidState().getBlockState(), Block.NOTIFY_ALL);
        world.spawnEntity(fallingAnvil);
        return fallingAnvil;
    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putInt("AnvilMaxDamage", anvilMaxDamage);
        nbt.putInt("AnvilDurability", anvilDurability);
    }

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        anvilMaxDamage = nbt.getInt("AnvilMaxDamage");
        anvilDurability = nbt.getInt("AnvilDurability");
    }

    public int getAnvilMaxDamage() {
        return anvilMaxDamage;
    }

    public int getAnvilDurability() {
        return anvilDurability;
    }
}
