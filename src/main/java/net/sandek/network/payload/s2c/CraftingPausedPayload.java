package net.sandek.network.payload.s2c;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public record CraftingPausedPayload() implements CustomPayload {
    public static final Identifier PAYLOAD_ID = Identifier.of(Sandek.ID, "crafting_paused");
    public static final CustomPayload.Id<CraftingPausedPayload> ID = new CustomPayload.Id<>(PAYLOAD_ID);
    public static final PacketCodec<PacketByteBuf, CraftingPausedPayload> CODEC = new PacketCodec<>() {
        @Override
        public CraftingPausedPayload decode(PacketByteBuf buf) {
            return new CraftingPausedPayload();
        }

        @Override
        public void encode(PacketByteBuf buf, CraftingPausedPayload value) {
        }
    };

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
