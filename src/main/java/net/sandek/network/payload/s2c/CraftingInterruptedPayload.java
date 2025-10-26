package net.sandek.network.payload.s2c;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public record CraftingInterruptedPayload() implements CustomPayload {
    public static final Identifier PAYLOAD_ID = Identifier.of(Sandek.ID, "crafting_interrupted");
    public static final CustomPayload.Id<CraftingInterruptedPayload> ID = new CustomPayload.Id<>(PAYLOAD_ID);
    public static final PacketCodec<PacketByteBuf, CraftingInterruptedPayload> CODEC = new PacketCodec<>() {
        @Override
        public CraftingInterruptedPayload decode(PacketByteBuf buf) {
            return new CraftingInterruptedPayload();
        }

        @Override
        public void encode(PacketByteBuf buf, CraftingInterruptedPayload value) {
        }
    };

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
