package mobius.sgvulkanite.p5e399bb6;

import java.util.Locale;

public final class CvbWTkPIyC {
   private static final String[] fyxJgFzAkO = new String[32];
   private static final long[] fLKRZdboYO = new long[32];
   private static int fmJYitgPMm;
   private static long fhwIJJpurw;
   private static boolean fadfCUioyh;

   private CvbWTkPIyC() {
   }

   public static void maJyINUPjM() {
      fhwIJJpurw = System.nanoTime();
      fadfCUioyh = true;
   }

   public static void maWjMsgQbs(String var0) {
      if (fadfCUioyh) {
         fadfCUioyh = !"after draw".equals(var0);
         long var1 = System.nanoTime();
         long var3 = var1 - fhwIJJpurw;
         fhwIJJpurw = var1;

         for (int var5 = 0; var5 < fmJYitgPMm; var5++) {
            if (fyxJgFzAkO[var5] == var0) {
               fLKRZdboYO[var5] = fLKRZdboYO[var5] + var3;
               return;
            }
         }

         if (fmJYitgPMm < fyxJgFzAkO.length) {
            fyxJgFzAkO[fmJYitgPMm] = var0;
            fLKRZdboYO[fmJYitgPMm++] = var3;
         }
      }
   }

   public static String mHCEhpUWhg(int var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < fmJYitgPMm; var2++) {
         if (fLKRZdboYO[var2] / Math.max(1, var0) >= 5000L) {
            var1.append(var1.length() == 0 ? "" : ", ")
               .append(fyxJgFzAkO[var2])
               .append(' ')
               .append(String.format(Locale.ROOT, "%.2f", fLKRZdboYO[var2] / 1000000.0 / Math.max(1, var0)));
         }

         fLKRZdboYO[var2] = 0L;
      }

      return var1.toString();
   }
}
