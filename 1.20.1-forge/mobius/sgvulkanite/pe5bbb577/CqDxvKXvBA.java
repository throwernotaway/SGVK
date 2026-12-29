package mobius.sgvulkanite.pe5bbb577;

public final class CqDxvKXvBA {
   public static final int frvHVtPKTS = 32;
   public static final int fHrXHQypar = 5;
   public static final int fFBGBtLqvz = 20;
   private static final long fxxNZXwvmK = 536870911L;

   private CqDxvKXvBA() {
   }

   public static long mBcaepbyik(int var0, int var1, int var2) {
      return (long)var0 << 58 | (var1 & 536870911L) << 29 | var2 & 536870911L;
   }

   public static int maJATEUhNT(long var0) {
      return (int)(var0 >>> 58);
   }

   public static int x(long var0) {
      return (int)((var0 >>> 29 & 536870911L) << 35 >> 35);
   }

   public static int z(long var0) {
      return (int)((var0 & 536870911L) << 35 >> 35);
   }

   public static int mTGmsjlVvp(int var0) {
      return 32 << var0;
   }

   public static int mOJNjArjJy(long var0) {
      return x(var0) * mTGmsjlVvp(maJATEUhNT(var0));
   }

   public static int myXvDAMGur(long var0) {
      return z(var0) * mTGmsjlVvp(maJATEUhNT(var0));
   }

   public static long mAFypJyCtz(long var0, int var2) {
      int var3 = maJATEUhNT(var0) - 1;
      return mBcaepbyik(var3, x(var0) * 2 + (var2 & 1), z(var0) * 2 + (var2 >> 1));
   }

   public static long myvoSWlDsl(long var0, int var2) {
      int var3 = var2 - maJATEUhNT(var0);
      return var3 <= 0 ? var0 : mBcaepbyik(var2, x(var0) >> var3, z(var0) >> var3);
   }

   public static long mMIGyjWhQo(long var0) {
      return mBcaepbyik(maJATEUhNT(var0) + 1, x(var0) >> 1, z(var0) >> 1);
   }

   public static int mFGNHZRfou(long var0) {
      return x(var0) & 1 | (z(var0) & 1) << 1;
   }

   public static long mTvccGlUTp(int var0, int var1, int var2) {
      int var3 = 5 + var0;
      return mBcaepbyik(var0, var1 >> var3, var2 >> var3);
   }

   public static String mDoIgfFHVn(long var0) {
      return "L" + maJATEUhNT(var0) + "[" + x(var0) + "," + z(var0) + "]";
   }
}
