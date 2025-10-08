package net.sandek.entity.mob;

import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobVisibilityCache;
import net.minecraft.entity.mob.ZombieEntity;
import net.sandek.entity.EntityUtils;

public class ZombieVisibilityCache extends MobVisibilityCache {
    private final ZombieEntity owner;
    private final IntSet visibleEntities = new IntOpenHashSet();
    private final IntSet invisibleEntities = new IntOpenHashSet();

    public ZombieVisibilityCache(ZombieEntity owner) {
        super(owner);
        this.owner = owner;
    }

    @Override
    public void clear() {
        this.visibleEntities.clear();
        this.invisibleEntities.clear();
    }

    @Override
    public boolean canSee(Entity entity) {
        int i = entity.getId();
        if (this.visibleEntities.contains(i)) {
            return true;
        } else if (this.invisibleEntities.contains(i)) {
            return false;
        } else {
            this.owner.getWorld().getProfiler().push("hasLineOfSight");
            boolean bl = EntityUtils.canLivingReach(owner, entity);
            this.owner.getWorld().getProfiler().pop();
            if (bl) {
                this.visibleEntities.add(i);
            } else {
                this.invisibleEntities.add(i);
            }

            return bl;
        }
    }
}
