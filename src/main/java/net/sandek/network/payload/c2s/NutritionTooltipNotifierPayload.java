package net.sandek.network.payload.c2s;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.sandek.main.Sandek;

public record NutritionTooltipNotifierPayload(boolean shouldServerSend) implements CustomPayload {
    public static final Identifier PAYLOAD_ID = Identifier.of(Sandek.ID, "nutrition_render_notifier");
    public static final Id<NutritionTooltipNotifierPayload> ID = new CustomPayload.Id<>(PAYLOAD_ID);
    public static final PacketCodec<PacketByteBuf, NutritionTooltipNotifierPayload> CODEC = new PacketCodec<>() {
        @Override
        public NutritionTooltipNotifierPayload decode(PacketByteBuf buf) {
            return new NutritionTooltipNotifierPayload(buf.readBoolean());
        }

        @Override
        public void encode(PacketByteBuf buf, NutritionTooltipNotifierPayload value) {
            buf.writeBoolean(value.shouldServerSend);
        }
    };

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
