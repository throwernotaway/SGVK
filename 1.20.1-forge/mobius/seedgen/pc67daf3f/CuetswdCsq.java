package mobius.seedgen.pc67daf3f;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.p548468a6.CHGMGBDNqn;

public final class CuetswdCsq {
   private static final int fYHmZcRCBc = 8;
   private static final int fqUeuwdREA = 3;
   private static final double fwzAtDbxyg = 0.5;
   private static final int fRyeoNeHgi = 6;
   private static final int frvnbgMrIR = 2;
   private static final double fccrDcozze = 0.85;
   private static final double ftoKOYEHcZ = 0.3333333333333333;
   private static final int fJNtMkjtev = 1;
   private static final int fKJnVNueSw = 4;
   private static final int fnEYYbhkVO = 1;
   private static final int ftZPlbxXDv = 5;
   private static final int fXmcTXwhvF = 10;
   private static final int fWzncOzHQq = 2;
   private static final int fALMmEsBCH = 3;
   private static final int fTHdmQuscc = 8;
   private static final double feqAhltyEy = 0.6;
   private static final long fCHjInQCls = -7046029254386353131L;
   private static final long fflwbsXoJR = -4417276706812531889L;
   private static final long fHLRZpdkup = 1609587929392839161L;
   private static final long fMmtUZSXtI = 2870177450012600261L;
   private static final long fKmgbiALpi = -8796714831421723037L;
   private static final long fQAwBASZPg = 5723192343730189457L;
   private static final long foNynTCbLE = 2129725606500045391L;
   private static final long fQVTWyMwXa = -4658895280553007687L;
   private static final long fRXshwibLF = -7723592293110705685L;
   private static final long fNYKJrtwZm = 2685821657736338718L;
   private static final long fARShMNRPV = -6752110988234923001L;
   private static volatile List<CMlVTAbKUC> fukztrtJdx = List.of();
   private static volatile List<CMlVTAbKUC> fVqLFQUiMl = List.of();
   private static final AtomicLong fzDfoqpkRF = new AtomicLong();
   private static final AtomicLong fKEOamwaHY = new AtomicLong();
   private static final AtomicLong fJeEQWaVDo = new AtomicLong();

   private CuetswdCsq() {
   }

   static void mnNiUVEaRW(List<CMlVTAbKUC> var0, List<CMlVTAbKUC> var1) {
      if (!var0.isEmpty()) {
         fukztrtJdx = List.copyOf(var0);
      }

      if (!var1.isEmpty()) {
         fVqLFQUiMl = List.copyOf(var1);
      }
   }

   public static String mDktsxCpIc() {
      return String.format("nether features: fungi %d, basalt %d, fire %d", fJeEQWaVDo.get(), fzDfoqpkRF.get(), fKEOamwaHY.get());
   }

   public static boolean sample(
      long var0,
      CHGMGBDNqn var2,
      CmfFTMUhwA var3,
      CZfuCumhhg var4,
      int var5,
      int var6,
      CuetswdCsq.NnMFeZtoGm var7,
      boolean var8,
      boolean var9,
      CuetswdCsq.NKXuvTyflm var10
   ) {
      var7.clear();
      if (!var8) {
         return false;
      } else if (var4 == null) {
         return var10 != null && var10.sample(var0, var5, var6, var7);
      } else {
         return var4 == CZfuCumhhg.BASALT_DELTAS && msOGQWMaza(var0, var3, var5, var6, var7)
            ? true
            : mlrjmtDVvP(var0, var3, var4, var5, var6, var7) || mzXENOJxZw(var0, var3, var5, var6, var7);
      }
   }

   private static boolean msOGQWMaza(long var0, CmfFTMUhwA var2, int var3, int var4, CuetswdCsq.NnMFeZtoGm var5) {
      byte var6 = 5;
      int var7 = Math.floorDiv(var3 - var6, 6);
      int var8 = Math.floorDiv(var3 + var6, 6);
      int var9 = Math.floorDiv(var4 - var6, 6);
      int var10 = Math.floorDiv(var4 + var6, 6);

      for (int var11 = var7; var11 <= var8; var11++) {
         for (int var12 = var9; var12 <= var10; var12++) {
            if (!(mOwCmCIpGd(var0, var11, var12, 5723192343730189457L) >= 0.85)) {
               boolean var13 = mOwCmCIpGd(var0, var11, var12, 2129725606500045391L) < 0.3333333333333333;
               double var14 = mOwCmCIpGd(var0, var11, var12, -4658895280553007687L);
               int var16 = var13 ? 2 + (int)(var14 * 2.0) : 1;
               int var17 = var13 ? 5 + (int)(var14 * 6.0) : 1 + (int)(var14 * 4.0);
               int var18 = var11 * 6 + mWZQtSqUXf(var0, var11, var12, -7723592293110705685L);
               int var19 = var12 * 6 + mWZQtSqUXf(var0, var11, var12, 2685821657736338718L);
               int var20 = var3 - var18;
               int var21 = var4 - var19;
               if (var20 * var20 + var21 * var21 <= var16 * var16) {
                  int var22 = var2.mXsINnOJMv(var18, var19);
                  if (var22 != Integer.MIN_VALUE) {
                     var5.ffneEAmyaZ = CuetswdCsq.Shape.BASALT_COLUMN;
                     var5.base = var22 + 1;
                     var5.fBgkuSbYGj = var22 + 1 + var17;
                     fzDfoqpkRF.incrementAndGet();
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private static boolean mzXENOJxZw(long var0, CmfFTMUhwA var2, int var3, int var4, CuetswdCsq.NnMFeZtoGm var5) {
      int var6 = Math.floorDiv(var3, 8);
      int var7 = Math.floorDiv(var4, 8);
      if (mOwCmCIpGd(var0, var6, var7, -6752110988234923001L) >= 0.6) {
         return false;
      }

      if (var3 == var6 * 8 && var4 == var7 * 8) {
         int var8 = var2.mXsINnOJMv(var3, var4);
         if (var8 == Integer.MIN_VALUE) {
            return false;
         }

         var5.ffneEAmyaZ = CuetswdCsq.Shape.FIRE;
         var5.base = var8 + 1;
         var5.fBgkuSbYGj = var8 + 2;
         fKEOamwaHY.incrementAndGet();
         return true;
      } else {
         return false;
      }
   }

   private static boolean mlrjmtDVvP(long var0, CmfFTMUhwA var2, CZfuCumhhg var3, int var4, int var5, CuetswdCsq.NnMFeZtoGm var6) {
      List var7 = var3 == CZfuCumhhg.CRIMSON_FOREST ? fukztrtJdx : (var3 == CZfuCumhhg.WARPED_FOREST ? fVqLFQUiMl : null);
      if (var7 != null && !var7.isEmpty()) {
         int var8 = 3 + mIOTasqirh(var7);
         int var9 = Math.floorDiv(var4 - var8, 8);
         int var10 = Math.floorDiv(var4 + var8, 8);
         int var11 = Math.floorDiv(var5 - var8, 8);
         int var12 = Math.floorDiv(var5 + var8, 8);

         for (int var13 = var9; var13 <= var10; var13++) {
            for (int var14 = var11; var14 <= var12; var14++) {
               if (!(mOwCmCIpGd(var0, var13, var14, -7046029254386353131L) >= 0.5)) {
                  int var15 = var13 * 8 + jitter(var0, var13, var14, 2870177450012600261L);
                  int var16 = var14 * 8 + jitter(var0, var13, var14, -8796714831421723037L);
                  CMlVTAbKUC var17 = (CMlVTAbKUC)var7.get((int)(mOwCmCIpGd(var0, var13, var14, -4417276706812531889L) * var7.size()));
                  int var18 = (int)(mOwCmCIpGd(var0, var13, var14, 1609587929392839161L) * 4.0);
                  CMlVTAbKUC.NhSOjnmmxT var19 = var17.mPizuLrstE(var18, var4 - var15, var5 - var16);
                  if (var19 != null && var19.spans().length != 0) {
                     int var20 = var2.mXsINnOJMv(var15, var16);
                     if (var20 != Integer.MIN_VALUE) {
                        var6.fyzOqAKzby = var19;
                        var6.base = var20 + 1;
                        fJeEQWaVDo.incrementAndGet();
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

   private static int mIOTasqirh(List<CMlVTAbKUC> var0) {
      int var1 = 0;

      for (CMlVTAbKUC var3 : var0) {
         var1 = Math.max(var1, var3.mUHAdTymVC());
      }

      return var1;
   }

   private static int mWZQtSqUXf(long var0, int var2, int var3, long var4) {
      return (int)(mOwCmCIpGd(var0, var2, var3, var4) * 5.0) - 2;
   }

   private static int jitter(long var0, int var2, int var3, long var4) {
      return (int)(mOwCmCIpGd(var0, var2, var3, var4) * 7.0) - 3;
   }

   private static double mOwCmCIpGd(long var0, int var2, int var3, long var4) {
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

   public static final class NKXuvTyflm implements ChCnTdxhgr.NALvVqxbyA {
      private final CmfFTMUhwA ground;
      private final COKWTYabJP biomes;
      private final ChCnTdxhgr.NbSwRQLmwp fKpWHvoAcM = new ChCnTdxhgr.NbSwRQLmwp();

      NKXuvTyflm(CmfFTMUhwA var1, COKWTYabJP var2) {
         this.ground = var1;
         this.biomes = var2;
      }

      @Override
      public int surfaceTopAt(int var1, int var2) {
         int var3 = this.ground.mXsINnOJMv(var1, var2);
         return var3 == Integer.MIN_VALUE ? Integer.MIN_VALUE : var3 + 1;
      }

      @Override
      public int waterTop() {
         return Integer.MIN_VALUE;
      }

      @Override
      public ChCnTdxhgr.NkkaCWtShD rulesAt(int var1, int var2) {
         return CrTqrOLcrt.ruleFor(this.biomes.miHHTPxtvS(var1, var2));
      }

      boolean sample(long var1, int var3, int var4, CuetswdCsq.NnMFeZtoGm var5) {
         if (!ChCnTdxhgr.sample(var1, var3, var4, 0, null, this, this.fKpWHvoAcM)) {
            return false;
         } else if (this.fKpWHvoAcM.fEMLhMukTy != null) {
            var5.fyzOqAKzby = this.fKpWHvoAcM.fEMLhMukTy;
            var5.base = this.fKpWHvoAcM.fIyMykpLej;
            return true;
         } else if (this.fKpWHvoAcM.fuFXyzBszB != null && this.fKpWHvoAcM.fRnrVdgejS > this.fKpWHvoAcM.fHpTDYaWTG) {
            var5.fxmIgyifqK = this.fKpWHvoAcM;
            return true;
         } else {
            return false;
         }
      }
   }

   public static final class NnMFeZtoGm {
      public CMlVTAbKUC.NhSOjnmmxT fyzOqAKzby;
      public int base;
      public CuetswdCsq.Shape ffneEAmyaZ = CuetswdCsq.Shape.NONE;
      public int fBgkuSbYGj;
      public CmPLmRFGfk.NuuiotFtZu fZBStnxnOq;
      public ChCnTdxhgr.NbSwRQLmwp fxmIgyifqK;

      void clear() {
         this.fyzOqAKzby = null;
         this.base = 0;
         this.ffneEAmyaZ = CuetswdCsq.Shape.NONE;
         this.fBgkuSbYGj = 0;
         this.fZBStnxnOq = null;
         this.fxmIgyifqK = null;
      }
   }

   public enum Shape {
      NONE,
      BASALT_COLUMN,
      FIRE;
   }
}
