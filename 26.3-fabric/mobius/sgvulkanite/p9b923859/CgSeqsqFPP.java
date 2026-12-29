package mobius.sgvulkanite.p9b923859;

import java.util.Arrays;

public final class CgSeqsqFPP {
   public static boolean on;
   private static final long[] fosJkvHEqG = new long[5];
   private static final long[] fzeDPeyqyT = new long[5];
   public static final int fvuPhapckw = 0;
   public static final int fPBfOTSjXa = 1;
   public static final int fEHFEhXUvW = 2;
   public static final int fEPDlUfDnv = 3;
   public static final int fwMnygsKFA = 4;

   private CgSeqsqFPP() {
   }

   public static void start(int var0) {
      if (on) {
         fzeDPeyqyT[var0] = System.nanoTime();
      }
   }

   public static void muZqCtiSDe(int var0) {
      if (on && fzeDPeyqyT[var0] != 0L) {
         fosJkvHEqG[var0] = fosJkvHEqG[var0] + (System.nanoTime() - fzeDPeyqyT[var0]);
         fzeDPeyqyT[var0] = 0L;
      }
   }

   public static long[] mTFmpMBQDn() {
      long[] var0 = (long[])fosJkvHEqG.clone();
      Arrays.fill(fosJkvHEqG, 0L);
      return var0;
   }
}
