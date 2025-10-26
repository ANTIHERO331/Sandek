package net.sandek.component;

import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentType;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.dynamic.Codecs;

import java.util.function.UnaryOperator;

public class SandekComponentTypes {
    public static final ComponentType<NutritionComponent> NUTRITION = register("nutrition", builder -> builder.codec(NutritionComponent.CODEC).packetCodec(NutritionComponent.PACKET_CODEC));
    public static final ComponentType<Byte> HARVEST_LEVEL = register("harvest_level", builder -> builder.codec(Codec.BYTE).packetCodec(PacketCodecs.BYTE));

    public static void init() {}

    private static <T> ComponentType<T> register(String id, UnaryOperator<ComponentType.Builder<T>> builderOperator) {
        return Registry.register(Registries.DATA_COMPONENT_TYPE, id, builderOperator.apply(ComponentType.builder()).build());
    }
}
