package mobius.sgvulkanite.pe5bbb577;

import java.util.Arrays;

public final class CRzWqspkuG {
   public static boolean on;
   private static final long[] fZAoMbCVBt = new long[4];
   private static final long[] fRRPlkZrOD = new long[4];
   public static final int fPEerpoQbz = 0;
   public static final int fKCxsMscsX = 1;
   public static final int fcRxAUEFRv = 2;
   public static final int fiNPnOdfPR = 3;

   private CRzWqspkuG() {
   }

   public static void start(int var0) {
      if (on) {
         fRRPlkZrOD[var0] = System.nanoTime();
      }
   }

   public static void mmwumOethC(int var0) {
      if (on && fRRPlkZrOD[var0] != 0L) {
         fZAoMbCVBt[var0] = fZAoMbCVBt[var0] + (System.nanoTime() - fRRPlkZrOD[var0]);
         fRRPlkZrOD[var0] = 0L;
      }
   }

   static long[] mBIfXBPszh() {
      long[] var0 = (long[])fZAoMbCVBt.clone();
      Arrays.fill(fZAoMbCVBt, 0L);
      return var0;
   }
}
