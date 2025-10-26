package net.sandek.network.payload.s2c;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public record CraftingRecipeUpdatePayload(int currentRecipeLevel) implements CustomPayload {
    public static final Identifier PAYLOAD_ID = Identifier.of(Sandek.ID, "current_recipe_level");
    public static final CustomPayload.Id<CraftingRecipeUpdatePayload> ID = new CustomPayload.Id<>(PAYLOAD_ID);
    public static final PacketCodec<PacketByteBuf, CraftingRecipeUpdatePayload> CODEC = new PacketCodec<>() {
        @Override
        public CraftingRecipeUpdatePayload decode(PacketByteBuf buf) {
            return new CraftingRecipeUpdatePayload(buf.readInt());
        }

        @Override
        public void encode(PacketByteBuf buf, CraftingRecipeUpdatePayload value) {
            buf.writeInt(value.currentRecipeLevel);
        }
    };

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
