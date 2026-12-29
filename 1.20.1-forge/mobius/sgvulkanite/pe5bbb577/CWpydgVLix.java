package mobius.sgvulkanite.pe5bbb577;

import java.util.Optional;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;

public final class CWpydgVLix {
   private CWpydgVLix() {
   }

   public static Optional<CompoundTag> mUbJYmdxSx(CompoundTag var0, String var1) {
      return var0.m_128425_(var1, 10) ? Optional.of(var0.m_128469_(var1)) : Optional.empty();
   }

   public static Optional<Long> mzNSGYxIwL(CompoundTag var0, String var1) {
      return var0.m_128425_(var1, 99) ? Optional.of(var0.m_128454_(var1)) : Optional.empty();
   }

   public static Optional<String> mnLQalZwEB(CompoundTag var0, String var1) {
      return var0.m_128425_(var1, 8) ? Optional.of(var0.m_128461_(var1)) : Optional.empty();
   }

   public static ListTag list(CompoundTag var0, String var1) {
      return var0.m_128423_(var1) instanceof ListTag var2 ? var2 : new ListTag();
   }

   public static ListTag list(ListTag var0, int var1) {
      return var1 >= 0 && var1 < var0.size() && var0.get(var1) instanceof ListTag var2 ? var2 : new ListTag();
   }
}
