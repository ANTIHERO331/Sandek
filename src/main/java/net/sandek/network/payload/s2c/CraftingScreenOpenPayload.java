package net.sandek.network.payload.s2c;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public record CraftingScreenOpenPayload(int craftingTableLevel) implements CustomPayload {
    public static final Identifier PAYLOAD_ID = Identifier.of(Sandek.ID, "open_crafting_sreen");
    public static final CustomPayload.Id<CraftingScreenOpenPayload> ID = new CustomPayload.Id<>(PAYLOAD_ID);
    public static final PacketCodec<PacketByteBuf, CraftingScreenOpenPayload> CODEC = new PacketCodec<>() {
        @Override
        public CraftingScreenOpenPayload decode(PacketByteBuf buf) {
            return new CraftingScreenOpenPayload(buf.readInt());
        }

        @Override
        public void encode(PacketByteBuf buf, CraftingScreenOpenPayload value) {
            buf.writeInt(value.craftingTableLevel);
        }
    };

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
