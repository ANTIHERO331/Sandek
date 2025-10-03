package net.sandek.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.CampfireBlock;
import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.block.entity.CampfireBlockEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sandek.block.CampfireBurningState;
import net.sandek.item.fuel.HeatLevels;
import net.sandek.main.Sandek;
import net.sandek.main.registry.SandekRegistries;

public class CampfireTickingHandler {
    public static final EnumProperty<CampfireBurningState> BURNING_STATE = EnumProperty.of("burning_state", CampfireBurningState.class);
    public static final String BURNING_TIME_KEY = "RemainBurningTicks";
    public static final String BURNING_TIME_FROM_ITEM_KEY = "HeadroomBurningTicks";
    public static final String TICKS_SINCE_LIT_KEY = "TicksSinceLit";
    public static final int MAX_HEADROOM = 12000;

    public static CampfireBurningState transformTicks(int ticks) {
        if (ticks <= 400) return CampfireBurningState.CINDER;
        else if (ticks <= 900) return CampfireBurningState.EMBER;
        else if (ticks <= 1500) return CampfireBurningState.FLAME;
        else return CampfireBurningState.FIRE;
    }

    public static int getItemBurningTime(Item item) {
        return SandekRegistries.BAVINS.getOrDefault(item, 0);
    }

    public static void registerFuel(TagKey<Item> tag, int heatingTicks) {
        registerFuel(tag, heatingTicks, true);
    }

    public static void registerFuel(TagKey<Item> tag, int heatingTicks, boolean checkFuel) {
        for (RegistryEntry<Item> itemEntry : Registries.ITEM.iterateEntries(tag)) {
            registerFuel(itemEntry.value(), heatingTicks, checkFuel);
        }
    }

    public static void registerFuel(Item item, int heatingTicks) {
        registerFuel(item, heatingTicks, true);
    }

    public static void registerFuel(Item item, int heatingTicks, boolean checkFuel) {
        if (!checkFuel) {
            SandekRegistries.BAVINS.put(item, heatingTicks);
            return;
        }

        if (AbstractFurnaceBlockEntity.canUseAsFuel(item.getDefaultStack())) {
            if (HeatLevels.get(item) <= 2) {
                SandekRegistries.BAVINS.put(item, heatingTicks);
            } else Sandek.LOGGER.info("The heat level of item[{}] is too high for a campfire", item);
        } else Sandek.LOGGER.info("Registered non fuel item");
    }

    private static int secondToTick(int seconds) {
        return seconds * 20;
    }

    public static void unload() {
        SandekRegistries.BAVINS.clear();
    }

    public static void load() {
        registerFuel(ItemTags.LOGS_THAT_BURN, secondToTick(120));
        registerFuel(ItemTags.PLANKS, secondToTick(80));
        registerFuel(Items.STICK, secondToTick(4));
        registerFuel(ItemTags.SAPLINGS, secondToTick(8));
    }
}
