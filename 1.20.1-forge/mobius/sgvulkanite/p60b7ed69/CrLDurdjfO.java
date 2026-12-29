package mobius.sgvulkanite.p60b7ed69;

import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public final class CrLDurdjfO {
   private static final boolean fTrUVKIGYf = !Boolean.getBoolean("sgvulkanite.coarsefar");
   public static final int fHzLEpyjTx = 262144;
   public static final int fPWABGApvu = 20;
   public static final int fuJfsxyRog = 4;
   public static volatile int fJQtKvtPmS = Integer.getInteger("sgvulkanite.dropsmall", 0);
   public static volatile int fsiIMKUoxp = Integer.getInteger("sgvulkanite.cullbench", 0);

   private CrLDurdjfO() {
   }

   public static Matrix4f mwMwUGGdtZ(Matrix4fc var0) {
      float[] var1 = var0.get(new float[16]);
      if (!fTrUVKIGYf) {
         return new Matrix4f(var0);
      }

      for (int var2 = 0; var2 < 4; var2++) {
         float var3 = Math.max(Math.abs(var1[var2]), Math.max(Math.abs(var1[4 + var2]), Math.abs(var1[8 + var2])));
         float var4 = var3 == 0.0F ? 1.0F : Math.scalb(1.0F, Math.getExponent(var3) - 9);

         for (int var5 = 0; var5 < 4; var5++) {
            var1[var5 * 4 + var2] = var5 == 3 ? 0.0F : (float)((double)((long)(var1[var5 * 4 + var2] / var4)) * var4);
         }
      }

      return new Matrix4f().set(var1);
   }
}
