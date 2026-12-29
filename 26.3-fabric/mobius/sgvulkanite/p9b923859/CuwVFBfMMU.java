package mobius.sgvulkanite.p9b923859;

public final class CuwVFBfMMU {
   public static final int frZWfyCkPF = 32;
   public static final int ffSCHNwXya = 5;
   public static final int fyUGHXSzBX = 20;
   private static final long fNFZYAshgr = 536870911L;

   private CuwVFBfMMU() {
   }

   public static long mFoFIpMatv(int var0, int var1, int var2) {
      return (long)var0 << 58 | (var1 & 536870911L) << 29 | var2 & 536870911L;
   }

   public static int miQpAOWzgo(long var0) {
      return (int)(var0 >>> 58);
   }

   public static int x(long var0) {
      return (int)((var0 >>> 29 & 536870911L) << 35 >> 35);
   }

   public static int z(long var0) {
      return (int)((var0 & 536870911L) << 35 >> 35);
   }

   public static int widthBlocks(int var0) {
      return 32 << var0;
   }

   public static int mawNzrERSG(long var0) {
      return x(var0) * widthBlocks(miQpAOWzgo(var0));
   }

   public static int mOVzPgZQHi(long var0) {
      return z(var0) * widthBlocks(miQpAOWzgo(var0));
   }

   public static long mVhXGKFCvb(long var0, int var2) {
      int var3 = miQpAOWzgo(var0) - 1;
      return mFoFIpMatv(var3, x(var0) * 2 + (var2 & 1), z(var0) * 2 + (var2 >> 1));
   }

   public static long mOnomUtvLp(long var0, int var2) {
      int var3 = var2 - miQpAOWzgo(var0);
      return var3 <= 0 ? var0 : mFoFIpMatv(var2, x(var0) >> var3, z(var0) >> var3);
   }

   public static long mVnAwqLmcc(long var0) {
      return mFoFIpMatv(miQpAOWzgo(var0) + 1, x(var0) >> 1, z(var0) >> 1);
   }

   public static int mQEEVpduUI(long var0) {
      return x(var0) & 1 | (z(var0) & 1) << 1;
   }

   public static long mREJRjUjvl(int var0, int var1, int var2) {
      int var3 = 5 + var0;
      return mFoFIpMatv(var0, var1 >> var3, var2 >> var3);
   }

   public static String mHaqqLmRgt(long var0) {
      return "L" + miQpAOWzgo(var0) + "[" + x(var0) + "," + z(var0) + "]";
   }
}
