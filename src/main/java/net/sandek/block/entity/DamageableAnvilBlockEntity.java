package net.sandek.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.math.BlockPos;

public class DamageableAnvilBlockEntity extends BlockEntity {
    public int anvilMaxDamage = 0;
    public int anvilDurability = 0;

    public DamageableAnvilBlockEntity(BlockPos pos, BlockState state) {
        super(SandekBlockEntityTypes.DAMAGEABLE_ANVIL, pos, state);
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.writeNbt(nbt, registryLookup);
        nbt.putInt("AnvilMaxDamage", anvilMaxDamage);
        nbt.putInt("AnvilDurability", anvilDurability);
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);
        anvilMaxDamage = nbt.getInt("AnvilMaxDamage");
        anvilDurability = nbt.getInt("AnvilDurability");
    }
}
