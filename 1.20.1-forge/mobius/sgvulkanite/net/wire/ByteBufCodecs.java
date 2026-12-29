package mobius.sgvulkanite.net.wire;

import net.minecraft.network.FriendlyByteBuf;

public final class ByteBufCodecs {
   public static final StreamCodec<FriendlyByteBuf, Integer> VAR_INT = StreamCodec.of(FriendlyByteBuf::m_130130_, FriendlyByteBuf::m_130242_);
   public static final StreamCodec<FriendlyByteBuf, String> STRING_UTF8 = StreamCodec.of((var0, var1) -> var0.m_130070_(var1), var0 -> var0.m_130277_());

   private ByteBufCodecs() {
   }
}
