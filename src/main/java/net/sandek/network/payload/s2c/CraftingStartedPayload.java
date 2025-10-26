package net.sandek.network.payload.s2c;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public record CraftingStartedPayload(int totalCraftingTicks, int currentRecipeLevel) implements CustomPayload {
    public static final Identifier PAYLOAD_ID = Identifier.of(Sandek.ID, "crafting_data");
    public static final Id<CraftingStartedPayload> ID = new Id<>(PAYLOAD_ID);
    public static final PacketCodec<PacketByteBuf, CraftingStartedPayload> CODEC = new PacketCodec<>() {
        @Override
        public CraftingStartedPayload decode(PacketByteBuf buf) {
            return new CraftingStartedPayload(buf.readInt(), buf.readInt());
        }

        @Override
        public void encode(PacketByteBuf buf, CraftingStartedPayload value) {
            buf.writeInt(value.totalCraftingTicks);
            buf.writeInt(value.currentRecipeLevel);
        }
    };

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
