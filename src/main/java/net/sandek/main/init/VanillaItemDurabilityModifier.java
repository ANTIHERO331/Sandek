package net.sandek.main.init;

import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

public class VanillaItemDurabilityModifier {
    public static void bootstrap() {}

    public static void register(Item item, int maxDamage) {
        DefaultItemComponentEvents.MODIFY.register(context -> context.modify(item, builder ->
                builder.add(DataComponentTypes.MAX_DAMAGE, maxDamage)));
    }

    static {
        register(Items.SHIELD, 576);
    }
}
