package mobius.sgvulkanite.net.wire;

import net.minecraft.resources.ResourceLocation;

public interface CustomPacketPayload {
   CustomPacketPayload.Type<? extends CustomPacketPayload> type();

   record Type<T extends CustomPacketPayload>(ResourceLocation id) {
   }
}
