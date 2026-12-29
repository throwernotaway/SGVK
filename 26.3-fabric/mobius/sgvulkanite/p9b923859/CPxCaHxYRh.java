package mobius.sgvulkanite.p9b923859;

import mobius.seedgen.p3e22e553.CJxzxtYSLq;

public final class CPxCaHxYRh {
   public static final int foPtRrITXc = Integer.getInteger("sgvulkanite.farlevel", 6);
   private static volatile boolean on;
   private static volatile int fdAYbRmvrG = foPtRrITXc;
   private static volatile int fbtCPwWHoY = foPtRrITXc;
   private static final ThreadLocal<int[]> fhDQDyiAIY = ThreadLocal.withInitial(() -> new int[]{Integer.MAX_VALUE});
   private static final ThreadLocal<Boolean> fpQLyDlUUQ = ThreadLocal.withInitial(() -> Boolean.FALSE);

   private CPxCaHxYRh() {
   }

   public static void mZIPfaWHDd(boolean var0) {
      mvouCRygvS(var0, foPtRrITXc);
   }

   public static void mvouCRygvS(boolean var0, int var1) {
      mzxtKpqUoP(var0, var1, foPtRrITXc);
   }

   public static void mzxtKpqUoP(boolean var0, int var1, int var2) {
      fdAYbRmvrG = Math.min(foPtRrITXc, Math.max(0, var1));
      fbtCPwWHoY = Math.max(foPtRrITXc, var2);
      on = var0;
   }

   public static int mJMtsYDeFo() {
      return fdAYbRmvrG;
   }

   public static boolean on() {
      return on;
   }

   public static boolean mtaDqSbCvb(int var0) {
      return on && var0 >= fdAYbRmvrG;
   }

   public static void mdZuKnhyWY(int var0) {
      fhDQDyiAIY.get()[0] = var0;
   }

   public static boolean here() {
      return Thread.currentThread() instanceof CPxCaHxYRh.NaCcynlvid && fhDQDyiAIY.get()[0] >= fbtCPwWHoY;
   }

   public static void mDZDJzruHa() {
      fpQLyDlUUQ.set(Boolean.TRUE);
   }

   public static boolean mHCwKqlvRY(boolean var0) {
      boolean var1 = fpQLyDlUUQ.get();
      fpQLyDlUUQ.set(var0);
      return var1;
   }

   public static boolean myvuczEAta() {
      return Thread.currentThread() instanceof CPxCaHxYRh.NaCcynlvid || fpQLyDlUUQ.get();
   }

   static {
      CJxzxtYSLq.fnbXQKpMCe = () -> Thread.currentThread() instanceof CPxCaHxYRh.NaCcynlvid;
   }

   static final class NaCcynlvid extends Thread {
      NaCcynlvid(Runnable var1, String var2) {
         super(var1, var2);
      }
   }
}
