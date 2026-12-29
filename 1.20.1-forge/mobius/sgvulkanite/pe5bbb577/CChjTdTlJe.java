package mobius.sgvulkanite.pe5bbb577;

import mobius.seedgen.pc67daf3f.COGRzFzblz;

public final class CChjTdTlJe {
   public static final int fwMlxSBsKZ = Integer.getInteger("sgvulkanite.farlevel", 6);
   private static volatile boolean on;
   private static volatile int fGelmcKigm = fwMlxSBsKZ;
   private static volatile int fIpfmLoPqe = fwMlxSBsKZ;
   private static final ThreadLocal<int[]> fymsZsSgyB = ThreadLocal.withInitial(() -> new int[]{Integer.MAX_VALUE});
   private static final ThreadLocal<Boolean> fkdcdMONlu = ThreadLocal.withInitial(() -> Boolean.FALSE);

   private CChjTdTlJe() {
   }

   public static void mRKZKNefkW(boolean var0) {
      mhmfGfKOQk(var0, fwMlxSBsKZ);
   }

   public static void mhmfGfKOQk(boolean var0, int var1) {
      mGAXGTlObC(var0, var1, fwMlxSBsKZ);
   }

   public static void mGAXGTlObC(boolean var0, int var1, int var2) {
      fGelmcKigm = Math.min(fwMlxSBsKZ, Math.max(0, var1));
      fIpfmLoPqe = Math.max(fwMlxSBsKZ, var2);
      on = var0;
   }

   public static int mKxFbTTZSZ() {
      return fGelmcKigm;
   }

   public static boolean on() {
      return on;
   }

   public static boolean mvkQjVOfsb(int var0) {
      return on && var0 >= fGelmcKigm;
   }

   public static void mREmKipkJJ(int var0) {
      fymsZsSgyB.get()[0] = var0;
   }

   public static boolean here() {
      return Thread.currentThread() instanceof CChjTdTlJe.NdhBWVdyqp && fymsZsSgyB.get()[0] >= fIpfmLoPqe;
   }

   public static void mJcQcdvBnb() {
      fkdcdMONlu.set(Boolean.TRUE);
   }

   public static boolean mKoJbrIjus(boolean var0) {
      boolean var1 = fkdcdMONlu.get();
      fkdcdMONlu.set(var0);
      return var1;
   }

   public static boolean mAALHZkkYU() {
      return Thread.currentThread() instanceof CChjTdTlJe.NdhBWVdyqp || fkdcdMONlu.get();
   }

   static {
      COGRzFzblz.fYbXGUdman = () -> Thread.currentThread() instanceof CChjTdTlJe.NdhBWVdyqp;
   }

   static final class NdhBWVdyqp extends Thread {
      NdhBWVdyqp(Runnable var1, String var2) {
         super(var1, var2);
      }
   }
}
