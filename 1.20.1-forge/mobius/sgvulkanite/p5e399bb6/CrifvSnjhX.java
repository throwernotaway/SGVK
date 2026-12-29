package mobius.sgvulkanite.p5e399bb6;

import mobius.sgvulkanite.blaze.CKcoPstMrd;
import org.jspecify.annotations.Nullable;

public final class CrifvSnjhX {
   private static @Nullable Runnable next;

   private CrifvSnjhX() {
   }

   static void run(CKcoPstMrd var0, Runnable var1) {
      next = var1;
      var0.drawIndexed(0, 0, 1, 1);
      next = null;
   }

   public static @Nullable Runnable take() {
      Runnable var0 = next;
      next = null;
      return var0;
   }
}
