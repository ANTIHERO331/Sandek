package net.sandek.network.payload.s2c;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public record FurnaceLevelPayload(int furnaceLevel) implements CustomPayload {
    public static final Identifier PAYLOAD_ID = Identifier.of(Sandek.ID, "furnace_level");
    public static final Id<FurnaceLevelPayload> ID = new CustomPayload.Id<>(PAYLOAD_ID);
    public static final PacketCodec<PacketByteBuf, FurnaceLevelPayload> CODEC = new PacketCodec<>() {
        @Override
        public FurnaceLevelPayload decode(PacketByteBuf buf) {
            return new FurnaceLevelPayload(buf.readInt());
        }

        @Override
        public void encode(PacketByteBuf buf, FurnaceLevelPayload value) {
            buf.writeInt(value.furnaceLevel);
        }
    };

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
