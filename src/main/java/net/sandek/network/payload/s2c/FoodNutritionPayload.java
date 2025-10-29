package net.sandek.network.payload.s2c;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public record FoodNutritionPayload(float water, int vitamin, int cellulose, int protein, float glycemia) implements CustomPayload {
    public static final Identifier PAYLOAD_ID = Identifier.of(Sandek.ID, "food_nutrition");
    public static final Id<FoodNutritionPayload> ID = new CustomPayload.Id<>(PAYLOAD_ID);
    public static final PacketCodec<PacketByteBuf, FoodNutritionPayload> CODEC = new PacketCodec<>() {
        @Override
        public FoodNutritionPayload decode(PacketByteBuf buf) {
            return new FoodNutritionPayload(buf.readFloat(), buf.readInt(), buf.readInt(), buf.readInt(), buf.readFloat());
        }

        @Override
        public void encode(PacketByteBuf buf, FoodNutritionPayload value) {
            buf.writeFloat(value.water);
            buf.writeInt(value.vitamin);
            buf.writeInt(value.cellulose);
            buf.writeInt(value.protein);
            buf.writeFloat(value.glycemia);
        }
    };

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
