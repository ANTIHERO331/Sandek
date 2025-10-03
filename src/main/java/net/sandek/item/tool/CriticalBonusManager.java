package net.sandek.item.tool;

import com.google.common.collect.Maps;
import net.minecraft.item.ToolItem;

import java.util.Map;

public class CriticalBonusManager {
    public static final Map<ToolItem, Float> CRITICAL_BONUS = Maps.newHashMap();

    public static float getMultiplier(ToolItem item) {
        return CRITICAL_BONUS.get(item);
    }

    private static void add(ToolItem item, float multiplier) {
        CRITICAL_BONUS.put(item, multiplier);
    }
}
