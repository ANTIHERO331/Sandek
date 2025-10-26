package net.sandek.network.payload.s2c;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public record CraftingFinishedPayload() implements CustomPayload {
    public static final Identifier PAYLOAD_ID = Identifier.of(Sandek.ID, "crafting_finished");
    public static final CustomPayload.Id<CraftingFinishedPayload> ID = new CustomPayload.Id<>(PAYLOAD_ID);
    public static final PacketCodec<PacketByteBuf, CraftingFinishedPayload> CODEC = new PacketCodec<>() {
        @Override
        public CraftingFinishedPayload decode(PacketByteBuf buf) {
            return new CraftingFinishedPayload();
        }

        @Override
        public void encode(PacketByteBuf buf, CraftingFinishedPayload value) {
        }
    };

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
