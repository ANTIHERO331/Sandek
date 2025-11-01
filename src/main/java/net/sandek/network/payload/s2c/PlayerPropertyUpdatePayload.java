package net.sandek.network.payload.s2c;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public record PlayerPropertyUpdatePayload(byte maxFoodValue, float maxExhaustion, double baseBlockReach, double baseEntityReach) implements CustomPayload {
    public static final Identifier PAYLOAD_ID = Identifier.of(Sandek.ID, "property_update");
    public static final CustomPayload.Id<PlayerPropertyUpdatePayload> ID = new CustomPayload.Id<>(PAYLOAD_ID);
    public static final PacketCodec<PacketByteBuf, PlayerPropertyUpdatePayload> CODEC = new PacketCodec<>() {
        @Override
        public PlayerPropertyUpdatePayload decode(PacketByteBuf buf) {
            return new PlayerPropertyUpdatePayload(buf.readByte(), buf.readFloat(), buf.readDouble(), buf.readDouble());
        }

        @Override
        public void encode(PacketByteBuf buf, PlayerPropertyUpdatePayload value) {
            buf.writeByte(value.maxFoodValue);
            buf.writeFloat(value.maxExhaustion);
            buf.writeDouble(value.baseBlockReach);
            buf.writeDouble(value.baseEntityReach);
        }
    };

    @Override
    public CustomPayload.Id<? extends CustomPayload> getId() {
        return ID;
    }
}
