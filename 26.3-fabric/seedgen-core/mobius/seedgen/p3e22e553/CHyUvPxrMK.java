package mobius.seedgen.p3e22e553;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.p53590c83.CsHtdNXnNq;

public final class CHyUvPxrMK {
   private static final int fLXnLKqQMt = 8;
   private static final int fFCFCTXLTa = 3;
   private static final double fdIEqJwqzU = 0.5;
   private static final int fqTnheIkyb = 6;
   private static final int fmjIIfQmXi = 2;
   private static final double fGWuOlgJaq = 0.85;
   private static final double fnnBnzVwBc = 0.3333333333333333;
   private static final int ftaQOSWJKT = 1;
   private static final int fEgsafbZJy = 4;
   private static final int fInoRrLpBD = 1;
   private static final int fYAhxpNwME = 5;
   private static final int fwURohoiaj = 10;
   private static final int fmjVSBbndj = 2;
   private static final int fyNaVfrRgi = 3;
   private static final int fANesKbXNQ = 8;
   private static final double fQOdTekTxu = 0.6;
   private static final long fWMITHdSAy = -7046029254386353131L;
   private static final long fhOMfnHGSE = -4417276706812531889L;
   private static final long fQNViEfPMQ = 1609587929392839161L;
   private static final long fQMwzSJaDZ = 2870177450012600261L;
   private static final long fhRVKQYTvl = -8796714831421723037L;
   private static final long fbrvhyXQps = 5723192343730189457L;
   private static final long fEIQpZwVxJ = 2129725606500045391L;
   private static final long fxejUdtFWo = -4658895280553007687L;
   private static final long fGnGMMrcMJ = -7723592293110705685L;
   private static final long fZZQdsJyCe = 2685821657736338718L;
   private static final long fEnSRxMQfv = -6752110988234923001L;
   private static volatile List<CmcpKDhWuF> fCBtJSpZdP = List.of();
   private static volatile List<CmcpKDhWuF> fMrTkvpjJU = List.of();
   private static final AtomicLong fWuoGUXMBi = new AtomicLong();
   private static final AtomicLong ftATIBcdfC = new AtomicLong();
   private static final AtomicLong foXsCvNVbu = new AtomicLong();

   private CHyUvPxrMK() {
   }

   static void mGJrZuZGmz(List<CmcpKDhWuF> var0, List<CmcpKDhWuF> var1) {
      if (!var0.isEmpty()) {
         fCBtJSpZdP = List.copyOf(var0);
      }

      if (!var1.isEmpty()) {
         fMrTkvpjJU = List.copyOf(var1);
      }
   }

   public static String mNLDqJivwP() {
      return String.format("nether features: fungi %d, basalt %d, fire %d", foXsCvNVbu.get(), fWuoGUXMBi.get(), ftATIBcdfC.get());
   }

   public static boolean sample(
      long var0,
      CsHtdNXnNq var2,
      CedXnbJdyE var3,
      CoozFopbDf var4,
      int var5,
      int var6,
      CHyUvPxrMK.NABOwKLmIW var7,
      boolean var8,
      boolean var9,
      CHyUvPxrMK.NSWmPXfnMp var10
   ) {
      var7.clear();
      if (!var8) {
         return false;
      } else if (var4 == null) {
         return var10 != null && var10.sample(var0, var5, var6, var7);
      } else {
         return var4 == CoozFopbDf.BASALT_DELTAS && mkYDyTkrdD(var0, var3, var5, var6, var7)
            ? true
            : mSuoHJqkYW(var0, var3, var4, var5, var6, var7) || mflLdIXzaK(var0, var3, var5, var6, var7);
      }
   }

   private static boolean mkYDyTkrdD(long var0, CedXnbJdyE var2, int var3, int var4, CHyUvPxrMK.NABOwKLmIW var5) {
      byte var6 = 5;
      int var7 = Math.floorDiv(var3 - var6, 6);
      int var8 = Math.floorDiv(var3 + var6, 6);
      int var9 = Math.floorDiv(var4 - var6, 6);
      int var10 = Math.floorDiv(var4 + var6, 6);

      for (int var11 = var7; var11 <= var8; var11++) {
         for (int var12 = var9; var12 <= var10; var12++) {
            if (!(mfjQPRGrNm(var0, var11, var12, 5723192343730189457L) >= 0.85)) {
               boolean var13 = mfjQPRGrNm(var0, var11, var12, 2129725606500045391L) < 0.3333333333333333;
               double var14 = mfjQPRGrNm(var0, var11, var12, -4658895280553007687L);
               int var16 = var13 ? 2 + (int)(var14 * 2.0) : 1;
               int var17 = var13 ? 5 + (int)(var14 * 6.0) : 1 + (int)(var14 * 4.0);
               int var18 = var11 * 6 + mLTTjheUgL(var0, var11, var12, -7723592293110705685L);
               int var19 = var12 * 6 + mLTTjheUgL(var0, var11, var12, 2685821657736338718L);
               int var20 = var3 - var18;
               int var21 = var4 - var19;
               if (var20 * var20 + var21 * var21 <= var16 * var16) {
                  int var22 = var2.mimijzMiht(var18, var19);
                  if (var22 != Integer.MIN_VALUE) {
                     var5.fKorEZGoSc = CHyUvPxrMK.Shape.BASALT_COLUMN;
                     var5.base = var22 + 1;
                     var5.fgZbzdZerA = var22 + 1 + var17;
                     fWuoGUXMBi.incrementAndGet();
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private static boolean mflLdIXzaK(long var0, CedXnbJdyE var2, int var3, int var4, CHyUvPxrMK.NABOwKLmIW var5) {
      int var6 = Math.floorDiv(var3, 8);
      int var7 = Math.floorDiv(var4, 8);
      if (mfjQPRGrNm(var0, var6, var7, -6752110988234923001L) >= 0.6) {
         return false;
      }

      if (var3 == var6 * 8 && var4 == var7 * 8) {
         int var8 = var2.mimijzMiht(var3, var4);
         if (var8 == Integer.MIN_VALUE) {
            return false;
         }

         var5.fKorEZGoSc = CHyUvPxrMK.Shape.FIRE;
         var5.base = var8 + 1;
         var5.fgZbzdZerA = var8 + 2;
         ftATIBcdfC.incrementAndGet();
         return true;
      } else {
         return false;
      }
   }

   private static boolean mSuoHJqkYW(long var0, CedXnbJdyE var2, CoozFopbDf var3, int var4, int var5, CHyUvPxrMK.NABOwKLmIW var6) {
      List var7 = var3 == CoozFopbDf.CRIMSON_FOREST ? fCBtJSpZdP : (var3 == CoozFopbDf.WARPED_FOREST ? fMrTkvpjJU : null);
      if (var7 != null && !var7.isEmpty()) {
         int var8 = 3 + mDbOSaovDv(var7);
         int var9 = Math.floorDiv(var4 - var8, 8);
         int var10 = Math.floorDiv(var4 + var8, 8);
         int var11 = Math.floorDiv(var5 - var8, 8);
         int var12 = Math.floorDiv(var5 + var8, 8);

         for (int var13 = var9; var13 <= var10; var13++) {
            for (int var14 = var11; var14 <= var12; var14++) {
               if (!(mfjQPRGrNm(var0, var13, var14, -7046029254386353131L) >= 0.5)) {
                  int var15 = var13 * 8 + jitter(var0, var13, var14, 2870177450012600261L);
                  int var16 = var14 * 8 + jitter(var0, var13, var14, -8796714831421723037L);
                  CmcpKDhWuF var17 = (CmcpKDhWuF)var7.get((int)(mfjQPRGrNm(var0, var13, var14, -4417276706812531889L) * var7.size()));
                  int var18 = (int)(mfjQPRGrNm(var0, var13, var14, 1609587929392839161L) * 4.0);
                  CmcpKDhWuF.NoMJdZqMJx var19 = var17.mVfcbKnWiv(var18, var4 - var15, var5 - var16);
                  if (var19 != null && var19.spans().length != 0) {
                     int var20 = var2.mimijzMiht(var15, var16);
                     if (var20 != Integer.MIN_VALUE) {
                        var6.fGwgUwPnrS = var19;
                        var6.base = var20 + 1;
                        foXsCvNVbu.incrementAndGet();
                        return true;
                     }
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static int mDbOSaovDv(List<CmcpKDhWuF> var0) {
      int var1 = 0;

      for (CmcpKDhWuF var3 : var0) {
         var1 = Math.max(var1, var3.mvNbURTxcw());
      }

      return var1;
   }

   private static int mLTTjheUgL(long var0, int var2, int var3, long var4) {
      return (int)(mfjQPRGrNm(var0, var2, var3, var4) * 5.0) - 2;
   }

   private static int jitter(long var0, int var2, int var3, long var4) {
      return (int)(mfjQPRGrNm(var0, var2, var3, var4) * 7.0) - 3;
   }

   private static double mfjQPRGrNm(long var0, int var2, int var3, long var4) {
      long var6 = var0 ^ var4;
      var6 ^= var2 * -7046029254386353131L;
      var6 ^= var3 * -4417276706812531889L;
      var6 ^= var6 >>> 33;
      var6 *= -49064778989728563L;
      var6 ^= var6 >>> 33;
      var6 *= -4265267296055464877L;
      var6 ^= var6 >>> 33;
      return (float)(var6 >>> 11) * 1.110223E-16F;
   }

   public static final class NABOwKLmIW {
      public CmcpKDhWuF.NoMJdZqMJx fGwgUwPnrS;
      public int base;
      public CHyUvPxrMK.Shape fKorEZGoSc = CHyUvPxrMK.Shape.NONE;
      public int fgZbzdZerA;
      public CTEFAUumhQ.NeMSmxcfTm fctdvQffIL;
      public CbYYtQCeyd.NHoXMwxlTG ffJEahnsAZ;

      void clear() {
         this.fGwgUwPnrS = null;
         this.base = 0;
         this.fKorEZGoSc = CHyUvPxrMK.Shape.NONE;
         this.fgZbzdZerA = 0;
         this.fctdvQffIL = null;
         this.ffJEahnsAZ = null;
      }
   }

   public static final class NSWmPXfnMp implements CbYYtQCeyd.NusUxPTGBL {
      private final CedXnbJdyE ground;
      private final ClRaqLdZVo biomes;
      private final CbYYtQCeyd.NHoXMwxlTG fkroBsemVb = new CbYYtQCeyd.NHoXMwxlTG();

      NSWmPXfnMp(CedXnbJdyE var1, ClRaqLdZVo var2) {
         this.ground = var1;
         this.biomes = var2;
      }

      @Override
      public int surfaceTopAt(int var1, int var2) {
         int var3 = this.ground.mimijzMiht(var1, var2);
         return var3 == Integer.MIN_VALUE ? Integer.MIN_VALUE : var3 + 1;
      }

      @Override
      public int waterTop() {
         return Integer.MIN_VALUE;
      }

      @Override
      public CbYYtQCeyd.NQuNwYmZZU rulesAt(int var1, int var2) {
         return CygqBurAyQ.ruleFor(this.biomes.mwQBWUqfBi(var1, var2));
      }

      boolean sample(long var1, int var3, int var4, CHyUvPxrMK.NABOwKLmIW var5) {
         if (!CbYYtQCeyd.sample(var1, var3, var4, 0, null, this, this.fkroBsemVb)) {
            return false;
         } else if (this.fkroBsemVb.ftAQaGuRpZ != null) {
            var5.fGwgUwPnrS = this.fkroBsemVb.ftAQaGuRpZ;
            var5.base = this.fkroBsemVb.fjcOYtwTFP;
            return true;
         } else if (this.fkroBsemVb.fbmybxPdzU != null && this.fkroBsemVb.fmziQFovDW > this.fkroBsemVb.fAALvRgPzi) {
            var5.ffJEahnsAZ = this.fkroBsemVb;
            return true;
         } else {
            return false;
         }
      }
   }

   public enum Shape {
      NONE,
      BASALT_COLUMN,
      FIRE;
   }
}
