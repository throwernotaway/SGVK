package mobius.seedgen.p53590c83;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.LongAdder;
import mobius.seedgen.core.SeedGenCore;
import mobius.seedgen.paf941fad.CnsxyjvciQ;
import mobius.seedgen.paf941fad.CsFjBlYQJR;
import net.minecraft.util.Mth;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.RandomState;

public final class CwOqXcxNFZ {
   private static final LongAdder fHjExdZvci = new LongAdder();
   private static final LongAdder fFBtyeKOzR = new LongAdder();
   private static final LongAdder fatQFUgaDv = new LongAdder();
   private static final double fVgSOnfaOv = 0.0;
   public static final int fGidoSTiMI = Integer.getInteger("seedgen.surfaceMargin", 16);
   private static final int fvNRFjEgeg = 2;
   private static final boolean fDJUEYmQjK = "true".equalsIgnoreCase(System.getProperty("seedgen.solveCrossing", "false"));
   static final int fmtqhJZXxv = 4;
   private static final int fBIxQjoqNy = 4096;
   private final int[] fyONfzrJqz = new int[4096];
   private final int[] fBNSLNROGl = new int[4096];
   private final int[] flSuAgheCv = new int[4096];
   private final boolean[] fUxzjTKvDe = new boolean[4096];
   private final CsFjBlYQJR fTYkmLxqcy;
   private final CsFjBlYQJR fqPwxuGclg;
   private final CsFjBlYQJR fxQrhcjGyc;
   private CsFjBlYQJR fNnooGpRVk;
   private final CJmkkotuUV fSptOQJmvH = new CJmkkotuUV();
   private final int minY;
   private final int maxY;
   private final int fmJsdRMzLn;
   private final int fVSZMReGwR;
   private final int foZlJqyDWI;
   private final int fxHfotkdhY;
   private final boolean fKFRaVREAd;
   private final int fEVruoZAhd;
   private CuotNEaoNO layers;
   long fmKeOCbzBV;
   long fhxYpfphBe;
   boolean faJHQgtRUi;
   private static final boolean OWN_ESTIMATE = !"false".equalsIgnoreCase(System.getProperty("seedgen.ownEstimate", "true"));
   private static final boolean fWFgAibqZQ = CxYJDvyMHb.fHEarLgLFp || fDJUEYmQjK;
   private static final boolean fiOmTByZqk = !"false".equalsIgnoreCase(System.getProperty("seedgen.skipAir", "true")) && !fWFgAibqZQ;
   private static final boolean fPdTjuMcDc = Boolean.getBoolean("seedgen.checkSkip");
   private static final boolean fxQzbZYmXV = !"false".equalsIgnoreCase(System.getProperty("seedgen.proveAbove", "true"));
   private static final AtomicLong fUUQpprGBb = new AtomicLong();
   private static final AtomicLong fcITfxhMjv = new AtomicLong();
   private static final int foNoXzFoAA = 32;
   private final CksmDKGMlw.NIxkHlwUQV fWzGQBuxpe = new CksmDKGMlw.NIxkHlwUQV();
   private int fuHpIedaCZ = Integer.MIN_VALUE;
   private static final int fHnxufsZEZ = 96;
   private final CJmkkotuUV fFPSftFnNv = new CJmkkotuUV();
   private static final boolean foDGUtNdXf = Boolean.getBoolean("seedgen.layercheck");
   private static final AtomicLong fKGawvlrLV = new AtomicLong();
   private static final AtomicLong fdCZCmttsU = new AtomicLong();
   private static final AtomicLong fwppKnXneo = new AtomicLong();
   private boolean fDUpPdEbLY = true;
   private static final boolean fMrjbPMUcR = !"false".equals(System.getProperty("seedgen.sharedestimates"));
   private CsHtdNXnNq.NOyIaostFi ftxqZLYcOI;

   public static long[] mHcIRjUEQO() {
      return new long[]{fHjExdZvci.sum(), fFBtyeKOzR.sum(), fatQFUgaDv.sum()};
   }

   private CwOqXcxNFZ(CsFjBlYQJR var1, CsFjBlYQJR var2, CnsxyjvciQ var3, NoiseSettings var4, int var5, int var6, boolean var7) {
      this.faJHQgtRUi = OWN_ESTIMATE;
      this.fTYkmLxqcy = var1;
      this.fqPwxuGclg = var2;
      this.fxQrhcjGyc = var3.preliminarySurfaceLevel();
      this.minY = var4.minY();
      this.maxY = var4.minY() + var4.height();
      this.fmJsdRMzLn = var3.cellHeight();
      this.fVSZMReGwR = var5;
      this.foZlJqyDWI = var2 != null ? Math.max(fGidoSTiMI / 2, var6) : Math.max(fGidoSTiMI, var6 * 2);
      this.fxHfotkdhY = Math.max(fGidoSTiMI, var6);
      this.fKFRaVREAd = var7;
      this.fEVruoZAhd = var7 ? Math.max(this.fmJsdRMzLn, var6) : this.fmJsdRMzLn;
   }

   public static CwOqXcxNFZ mHwluvrkNw(CXzGRVAOwj var0, CjulYTRZIG var1) {
      boolean var2 = var1 == CjulYTRZIG.TERRAIN && !var0.maocWStLIa();
      CsFjBlYQJR var3 = var1 == CjulYTRZIG.TERRAIN ? var0.mkuzbXDOuD() : null;
      CwOqXcxNFZ var4 = new CwOqXcxNFZ(var0.mVLNccAUJN(var1), var3, var0.mVBojCpbzh(), var0.mHSAyvpdka(), var0.mkVDLCcBnV(), var0.mPTMXGJDUg(), var2);
      var4.fNnooGpRVk = var0.mDZbfEkjTe();
      return var4;
   }

   public static CwOqXcxNFZ mKifZwVhjZ(CXzGRVAOwj var0) {
      return mHwluvrkNw(var0, CjulYTRZIG.TERRAIN);
   }

   public static CwOqXcxNFZ create(RandomState var0, NoiseGeneratorSettings var1) {
      return mKifZwVhjZ(CXzGRVAOwj.create(var0, var1));
   }

   public int mexHoQUJnB(int var1, int var2) {
      this.fhxYpfphBe++;
      this.fSptOQJmvH.set(var1, 0, var2);
      return Mth.clamp((int)this.fxQrhcjGyc.compute(this.fSptOQJmvH), this.minY, this.maxY - 1);
   }

   public double mizEFnHQJs(int var1, int var2) {
      fatQFUgaDv.increment();
      return this.fNnooGpRVk == null ? this.mabalaGoPn(var1, var2, true) : this.fNnooGpRVk.compute(new CsFjBlYQJR.NPPPOhyLJH(var1, 0, var2));
   }

   public int mcyFybxoKw(int var1, int var2) {
      return this.mabalaGoPn(var1, var2, false);
   }

   public int mabalaGoPn(int var1, int var2, boolean var3) {
      if (this.layers != null) {
         return this.mxtPBkWqhL(var1, var2, this.fmJsdRMzLn, this.mexHoQUJnB(var1, var2));
      }

      if (this.fKFRaVREAd) {
         return this.mykwTGRPjk(var1, var2);
      }

      int var4 = var1 & -4;
      int var5 = var2 & -4;
      int var6 = this.mZdZGEwHDv(var4, var5);
      int var7;
      int var8;
      if (var3 && this.faJHQgtRUi && var4 == var1 && var5 == var2) {
         var7 = var6;
         var8 = var6;
      } else {
         int var9 = this.mZdZGEwHDv(var4 + 4, var5);
         int var10 = this.mZdZGEwHDv(var4, var5 + 4);
         int var11 = this.mZdZGEwHDv(var4 + 4, var5 + 4);
         var7 = Math.min(Math.min(var6, var9), Math.min(var10, var11));
         var8 = Math.max(Math.max(var6, var9), Math.max(var10, var11));
      }

      int var12 = this.mgLOFncTxO(var1, var2, var7, var8, this.foZlJqyDWI);
      CDlIrwJuEQ.mpShOjLWOL();
      if (CmqzPrMaWn.mnLKiLGQsq()) {
         this.mTqLTfhiGV(var1, var2, var7, var8, var12);
      }

      return var12;
   }

   void mgVIrwOJRd(CuotNEaoNO var1) {
      this.layers = this.fKFRaVREAd ? null : var1;
   }

   public boolean layered() {
      return this.layers != null;
   }

   public int mygICgnjYE(int var1) {
      return this.layers != null ? this.layers.reachUp() : var1;
   }

   public int mAIutVvYmx(int var1, int var2, int var3) {
      return this.mxtPBkWqhL(var1, var2, var3, this.mexHoQUJnB(var1, var2));
   }

   public int mjzkAxvhAW(int var1, int var2, int var3, int[] var4) {
      return this.mKcmfpWZaI(var1, var2, var3, var4, Integer.MIN_VALUE);
   }

   public int mKcmfpWZaI(int var1, int var2, int var3, int[] var4, int var5) {
      int var6 = this.mexHoQUJnB(var1, var2);
      int var7 = var5 != Integer.MIN_VALUE && var3 == this.fmJsdRMzLn ? var5 : this.mxtPBkWqhL(var1, var2, var3, var6);
      if (foDGUtNdXf && var5 != Integer.MIN_VALUE && var3 == this.fmJsdRMzLn) {
         int var8 = this.mxtPBkWqhL(var1, var2, var3, var6);
         long var9 = fKGawvlrLV.incrementAndGet();
         if (var8 != var5) {
            fdCZCmttsU.incrementAndGet();
            fwppKnXneo.addAndGet(Math.abs(var8 - var5));
            if (fdCZCmttsU.get() <= 5L) {
               SeedGenCore.LOGGER.info("seedgen layercheck: at {} {} gpu {} cpu {} estimate {}", new Object[]{var1, var2, var5, var8, var6});
            }
         }

         if (var9 % 100000L == 0L) {
            SeedGenCore.LOGGER.info("seedgen layercheck: {} columns, {} differ, {} blocks off in all", new Object[]{var9, fdCZCmttsU.get(), fwppKnXneo.get()});
         }
      }

      if (var7 < this.minY) {
         return 0;
      }

      int var12 = Math.max(this.minY, var6 - this.layers.reachDown());
      int var13 = var4.length / 2;
      int var10 = 0;

      do {
         int var11 = var10 + 1 < var13 ? this.mrPqiBjqIo(var1, var2, var7, var3, var12) : this.minY;
         var4[2 * var10] = var11;
         var4[2 * var10 + 1] = var7;
         var10++;
         if (var11 <= this.minY) {
            return var10;
         }

         var7 = this.mIoQinnuKp(var1, var2, var11 - 1, var3);
      } while (var7 >= this.minY);

      return var10;
   }

   private int mxtPBkWqhL(int var1, int var2, int var3, int var4) {
      int var5 = this.maxY - 1;
      int var6 = this.mPYgGJOhOV(Math.min(var5, var4 + this.layers.reachUp()), var3);
      int var7 = Integer.MIN_VALUE;

      for (int var8 = var6; var8 >= this.minY; var8 -= var3) {
         if (this.mggnRuRnAn(this.fTYkmLxqcy, var1, var8, var2) > 0.0) {
            if (var7 != Integer.MIN_VALUE) {
               return this.mwtHDBzNDz(this.fTYkmLxqcy, var1, var2, var8, var7);
            }

            int var9 = var8;

            while (var9 < var5) {
               int var10 = Math.min(var5, var9 + var3);
               if (!this.mGmDeJQueK(this.fTYkmLxqcy, var1, var10, var2)) {
                  return this.mwtHDBzNDz(this.fTYkmLxqcy, var1, var2, var9, var10);
               }

               var9 = var10;
            }

            return var5;
         }

         var7 = var8;
      }

      return this.minY - 1;
   }

   private int mrPqiBjqIo(int var1, int var2, int var3, int var4, int var5) {
      int var6 = var3;

      for (int var7 = this.mPYgGJOhOV(var3 - 1, var4); var7 >= var5; var7 -= var4) {
         if (!this.mGmDeJQueK(this.fTYkmLxqcy, var1, var7, var2)) {
            return this.mYjdclXZQr(var1, var2, var7, var6);
         }

         var6 = var7;
      }

      return this.minY;
   }

   private int mIoQinnuKp(int var1, int var2, int var3, int var4) {
      int var5 = var3;

      for (int var6 = this.mPYgGJOhOV(var3 - 1, var4); var6 >= this.minY; var6 -= var4) {
         if (this.mggnRuRnAn(this.fTYkmLxqcy, var1, var6, var2) > 0.0) {
            return this.mwtHDBzNDz(this.fTYkmLxqcy, var1, var2, var6, var5);
         }

         var5 = var6;
      }

      return this.minY - 1;
   }

   private int mPYgGJOhOV(int var1, int var2) {
      return this.minY + Math.floorDiv(var1 - this.minY, var2) * var2;
   }

   private int mgLOFncTxO(int var1, int var2, int var3, int var4, int var5) {
      fHjExdZvci.increment();
      int var6 = Math.min(this.maxY - 1, Math.ceilDiv(var4 + var5, this.fmJsdRMzLn) * this.fmJsdRMzLn);
      return this.fqPwxuGclg == null
         ? this.msTwfkZcsx(this.fTYkmLxqcy, var1, var2, var6, var3)
         : this.mepVGCeigp(var1, var2, this.msTwfkZcsx(this.fqPwxuGclg, var1, var2, var6, var3));
   }

   public void mPdkQmLkJy(boolean var1) {
      this.fDUpPdEbLY = var1;
   }

   private int msTwfkZcsx(CsFjBlYQJR var1, int var2, int var3, int var4, int var5) {
      int var6 = var4;

      double var7;
      for (var7 = this.mggnRuRnAn(var1, var2, var4, var3); var6 < this.maxY - 1 && var7 > 0.0; var7 = this.mggnRuRnAn(var1, var2, var6, var3)) {
         CDlIrwJuEQ.mpupWuXMYM();
         var6 = Math.min(this.maxY - 1, var6 + this.fmJsdRMzLn);
      }

      if (fxQzbZYmXV && this.fDUpPdEbLY && !(var7 > 0.0) && var6 < this.maxY - 1) {
         int var9 = this.mwEnJWlLHo(var1, var2, var3, this.maxY - 1, this.fmJsdRMzLn, var6 + this.fmJsdRMzLn);
         if (var9 != Integer.MIN_VALUE) {
            return this.mpLaamoxXf(var1, var2, var3, var9, Double.NaN, Math.min(this.maxY, var9 + this.fmJsdRMzLn));
         }
      }

      int var10 = this.mpLaamoxXf(var1, var2, var3, var6, var7, var6 + 1);
      if (var10 < var5 - this.fxHfotkdhY) {
         var10 = this.mdaPdYeXsh(var1, var2, var3);
      }

      return var10;
   }

   private int mepVGCeigp(int var1, int var2, int var3) {
      if (var3 >= this.minY && !(this.mggnRuRnAn(this.fTYkmLxqcy, var1, var3, var2) > 0.0)) {
         int var4 = Math.floorDiv(var3, this.fmJsdRMzLn) * this.fmJsdRMzLn;
         if (var4 == var3) {
            var4 -= this.fmJsdRMzLn;
         }

         return this.mpLaamoxXf(this.fTYkmLxqcy, var1, var2, Math.max(var4, this.minY), Double.NaN, var3);
      } else {
         return var3;
      }
   }

   public int mvsmRMNlAp(int var1, int var2, int var3, int var4) {
      int var5 = Math.min(this.maxY - 1, var4);

      while (var5 < this.maxY - 1 && this.mggnRuRnAn(this.fTYkmLxqcy, var1, var5, var2) > 0.0) {
         var5 = Math.min(this.maxY - 1, var5 + this.fmJsdRMzLn);
      }

      for (int var7 = var5 - 4; var7 > var3; var7 -= 4) {
         if (this.mggnRuRnAn(this.fTYkmLxqcy, var1, var7, var2) > 0.0) {
            int var6 = var7;

            while (var6 + 1 < this.maxY && this.mggnRuRnAn(this.fTYkmLxqcy, var1, var6 + 1, var2) > 0.0) {
               var6++;
            }

            return var6;
         }
      }

      return var3;
   }

   public int mSbwujZmnT(int var1, int var2, int var3, int var4) {
      int var5 = var3;

      while (var5 - 4 > var4 && this.mggnRuRnAn(this.fTYkmLxqcy, var1, var5 - 4, var2) > 0.0) {
         var5 -= 4;
      }

      while (var5 - 1 > var4 && this.mggnRuRnAn(this.fTYkmLxqcy, var1, var5 - 1, var2) > 0.0) {
         var5--;
      }

      return var5;
   }

   public int mrCjMXQxGB(int var1, int var2) {
      int var3 = var1 & -4;
      int var4 = var2 & -4;
      int var5 = Math.max(
         Math.max(this.mZdZGEwHDv(var3, var4), this.mZdZGEwHDv(var3 + 4, var4)), Math.max(this.mZdZGEwHDv(var3, var4 + 4), this.mZdZGEwHDv(var3 + 4, var4 + 4))
      );
      return this.mIlQDOayme(var1, var2) - var5;
   }

   public int mnqCWpMlAL() {
      return this.foZlJqyDWI;
   }

   public int mEsTMNWxtz(int var1, int var2) {
      if (!fiOmTByZqk) {
         return this.maxY - 1;
      }

      int var3 = this.mwEnJWlLHo(this.fTYkmLxqcy, var1, var2, this.maxY - 1, 1, this.minY);
      return var3 == Integer.MIN_VALUE ? this.minY - 1 : var3;
   }

   public int mehaYXNaLA(int var1, int var2) {
      return this.mIlQDOayme(var1, var2);
   }

   private void mTqLTfhiGV(int var1, int var2, int var3, int var4, int var5) {
      int var6 = this.mIlQDOayme(var1, var2);
      int var7 = Math.min(this.maxY - 1, Math.ceilDiv(var4 + this.foZlJqyDWI, this.fmJsdRMzLn) * this.fmJsdRMzLn);
      int var8 = this.fqPwxuGclg == null ? var5 : this.msTwfkZcsx(this.fTYkmLxqcy, var1, var2, var7, var3);
      CmqzPrMaWn.mFOfcdIeKO(
         var1,
         var2,
         var6,
         var5,
         var8,
         this.mdaPdYeXsh(this.fTYkmLxqcy, var1, var2),
         this.mgLOFncTxO(var1, var2, var3, var4, 0),
         this.mgLOFncTxO(var1, var2, var3, var4, this.foZlJqyDWI / 2),
         var3,
         var4
      );
   }

   int mIlQDOayme(int var1, int var2) {
      for (int var3 = this.maxY - 1; var3 >= this.minY; var3--) {
         if (this.mGmDeJQueK(this.fTYkmLxqcy, var1, var3, var2)) {
            return var3;
         }
      }

      return this.minY - 1;
   }

   void mSzZpfjFeH(CsHtdNXnNq.NOyIaostFi var1) {
      this.ftxqZLYcOI = null;
      if (fMrjbPMUcR && var1 != null && this.fNnooGpRVk != null && this.fxQrhcjGyc != null) {
         Random var2 = new Random(24301L);

         for (int var3 = 0; var3 < 32; var3++) {
            int var4 = var2.nextInt(60000) - 30000 & -4;
            int var5 = var2.nextInt(60000) - 30000 & -4;
            if (this.mexHoQUJnB(var4, var5)
               != Mth.clamp(Mth.floor(this.fNnooGpRVk.compute(new CsFjBlYQJR.NPPPOhyLJH(var4, 0, var5))), this.minY, this.maxY - 1)) {
               return;
            }
         }

         this.ftxqZLYcOI = var1;
      }
   }

   private int mbEhoEPFZI(CsHtdNXnNq.NOyIaostFi var1, int var2, int var3) {
      int var4 = var1.get(var2, var3);
      if (var4 == Integer.MIN_VALUE) {
         this.fhxYpfphBe++;
         var4 = Mth.floor(this.fNnooGpRVk.compute(new CsFjBlYQJR.NPPPOhyLJH(var2, 0, var3)));
         var1.mrtReItliI(var2, var3, var4);
      }

      return Mth.clamp(var4, this.minY, this.maxY - 1);
   }

   private int mZdZGEwHDv(int var1, int var2) {
      int var3 = var1 >> 2 & 63 | (var2 >> 2 & 63) << 6;
      if (this.fUxzjTKvDe[var3] && this.fyONfzrJqz[var3] == var1 && this.fBNSLNROGl[var3] == var2) {
         return this.flSuAgheCv[var3];
      }

      CsHtdNXnNq.NOyIaostFi var4 = this.ftxqZLYcOI;
      int var5 = var4 != null ? this.mbEhoEPFZI(var4, var1, var2) : this.mexHoQUJnB(var1, var2);
      this.fyONfzrJqz[var3] = var1;
      this.fBNSLNROGl[var3] = var2;
      this.flSuAgheCv[var3] = var5;
      this.fUxzjTKvDe[var3] = true;
      return var5;
   }

   public int mykwTGRPjk(int var1, int var2) {
      return this.mdaPdYeXsh(this.fTYkmLxqcy, var1, var2);
   }

   private int mdaPdYeXsh(CsFjBlYQJR var1, int var2, int var3) {
      if (fPdTjuMcDc && fiOmTByZqk) {
         int var4 = this.mLqdxDlITG(var1, var2, var3, true);
         int var5 = this.mLqdxDlITG(var1, var2, var3, false);
         long var6 = fUUQpprGBb.incrementAndGet();
         if (var4 != var5) {
            long var8 = fcITfxhMjv.incrementAndGet();
            if (var8 <= 20L) {
               SeedGenCore.LOGGER.warn("SGVK D0010 {} {} {} {}", new Object[]{var2, var3, var4, var5});
            }
         }

         if (var6 % 20000L == 0L) {
            SeedGenCore.LOGGER.info("SGVK D0011 {} {}", fcITfxhMjv.get(), var6);
         }

         return var5;
      } else {
         return this.mLqdxDlITG(var1, var2, var3, fiOmTByZqk);
      }
   }

   private int mLqdxDlITG(CsFjBlYQJR var1, int var2, int var3, boolean var4) {
      if (this.fEVruoZAhd <= this.fmJsdRMzLn) {
         int var7 = var4 ? this.mRSoJYwuOn(var1, var2, var3, this.maxY - 1, this.fmJsdRMzLn) : this.maxY - 1;
         int var8 = this.mpLaamoxXf(var1, var2, var3, var7, Double.NaN, var7 == this.maxY - 1 ? this.maxY : var7 + this.fmJsdRMzLn);
         this.fuHpIedaCZ = var8;
         return var8;
      }

      for (int var5 = var4 ? this.mRSoJYwuOn(var1, var2, var3, this.maxY - 1, this.fEVruoZAhd) : this.maxY - 1; var5 > this.minY; var5 -= this.fEVruoZAhd) {
         if (this.mggnRuRnAn(var1, var2, var5, var3) > 0.0) {
            int var6 = Math.min(this.maxY - 1, var5 + this.fEVruoZAhd);
            return this.mpLaamoxXf(var1, var2, var3, var6, Double.NaN, var6 + 1);
         }

         CDlIrwJuEQ.mERetrdqfl();
      }

      return this.mpLaamoxXf(var1, var2, var3, this.minY, Double.NaN, this.minY + 1);
   }

   private int mRSoJYwuOn(CsFjBlYQJR var1, int var2, int var3, int var4, int var5) {
      int var6 = var4;

      for (byte var7 = 96; this.fuHpIedaCZ != Integer.MIN_VALUE && var7 <= 384; var7 *= 4) {
         int var8 = (var4 - Math.max(this.minY + 1, this.fuHpIedaCZ + var7)) / var5;
         if (var8 <= 1) {
            break;
         }

         CksmDKGMlw.mgnZeEWtNR(var1, var2, var3, var4 - var8 * var5 + 1, var4, this.fWzGQBuxpe, this.fFPSftFnNv);
         if (this.fWzGQBuxpe.ffVdekhEPB < -1.0E-7) {
            var6 = var4 - var8 * var5;
            break;
         }
      }

      while (var6 > this.minY) {
         int var9 = Math.min(32, (var6 - this.minY - 1) / var5 + 1);
         int var10 = this.mclcCFdfXt(var1, var2, var3, var6, var9, var5);
         if (var10 != Integer.MIN_VALUE) {
            return var10;
         }

         var6 -= var9 * var5;
      }

      return var6 + var5;
   }

   private int mwEnJWlLHo(CsFjBlYQJR var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = var4;

      while (var7 >= var6) {
         int var8 = Math.min(32, (var7 - var6) / var5 + 1);
         int var9 = this.mclcCFdfXt(var1, var2, var3, var7, var8, var5);
         if (var9 != Integer.MIN_VALUE) {
            return var9;
         }

         var7 -= var8 * var5;
      }

      return Integer.MIN_VALUE;
   }

   private int mclcCFdfXt(CsFjBlYQJR var1, int var2, int var3, int var4, int var5, int var6) {
      CksmDKGMlw.mgnZeEWtNR(var1, var2, var3, Math.max(this.minY, var4 - var5 * var6 + 1), var4, this.fWzGQBuxpe, this.fFPSftFnNv);
      if (this.fWzGQBuxpe.ffVdekhEPB < -1.0E-7) {
         return Integer.MIN_VALUE;
      }

      if (var5 <= 4) {
         return var4;
      }

      int var7 = var5 / 2;
      int var8 = this.mclcCFdfXt(var1, var2, var3, var4, var7, var6);
      return var8 != Integer.MIN_VALUE ? var8 : this.mclcCFdfXt(var1, var2, var3, var4 - var7 * var6, var5 - var7, var6);
   }

   public int mjbZrXhHus(int var1, int var2, int var3) {
      int var4 = this.maxY - 1;
      int var5 = Math.min(var3, var4);
      int var6 = Math.max(var4 - (var4 - var5 + this.fmJsdRMzLn - 1) / this.fmJsdRMzLn * this.fmJsdRMzLn, this.minY);
      return this.mpLaamoxXf(this.fTYkmLxqcy, var1, var2, var6, Double.NaN, var6 + 1);
   }

   private int mpLaamoxXf(CsFjBlYQJR var1, int var2, int var3, int var4, double var5, int var7) {
      int var8 = var7;
      int var9 = var4;
      double var10 = Double.NaN;
      double var12 = var5;

      while (true) {
         double var14 = Double.isNaN(var12) ? this.mggnRuRnAn(var1, var2, var9, var3) : var12;
         var12 = Double.NaN;
         if (var14 > 0.0) {
            if (CxYJDvyMHb.fHEarLgLFp && !Double.isNaN(var10) && var8 - var9 > 1) {
               CxYJDvyMHb.mDLNCoioPb(var9, var8, var14, var10, 0.0, this.mwtHDBzNDz(var1, var2, var3, var9, var8));
            }

            if (fDJUEYmQjK && !Double.isNaN(var10) && var8 - var9 > 1) {
               return mVehabffcA(var9, var8, var14, var10);
            }

            return this.mwtHDBzNDz(var1, var2, var3, var9, var8);
         }

         var8 = var9;
         var10 = var14;
         if (var9 == this.minY) {
            return this.minY - 1;
         }

         CDlIrwJuEQ.mERetrdqfl();
         var9 = Math.max(this.minY, Math.floorDiv(var9 - 1, this.fmJsdRMzLn) * this.fmJsdRMzLn);
      }
   }

   private static int mVehabffcA(int var0, int var1, double var2, double var4) {
      double var6 = var2 - var4;
      if (var6 <= 0.0) {
         return var0;
      }

      double var8 = (var2 - 0.0) / var6;
      return var0 + (int)Math.floor(var8 * (var1 - var0));
   }

   private int mwtHDBzNDz(CsFjBlYQJR var1, int var2, int var3, int var4, int var5) {
      int var6 = var4;
      int var7 = var5;

      while (var7 - var6 > 1) {
         int var8 = var6 + (var7 - var6) / 2;
         if (this.mGmDeJQueK(var1, var2, var8, var3)) {
            var6 = var8;
         } else {
            var7 = var8;
         }
      }

      return var6;
   }

   public int mEJdwTYSQR(int var1, int var2, int var3) {
      int var4 = var3;

      for (int var5 = var3; var5 > this.minY; var4 = var5) {
         var5 = Math.max(this.minY, var5 - this.fmJsdRMzLn);
         if (!this.mGmDeJQueK(this.fTYkmLxqcy, var1, var5, var2)) {
            return this.mYjdclXZQr(var1, var2, var5, var4);
         }
      }

      return this.minY;
   }

   private int mYjdclXZQr(int var1, int var2, int var3, int var4) {
      int var5 = var3;
      int var6 = var4;

      while (var6 - var5 > 1) {
         int var7 = var5 + (var6 - var5) / 2;
         if (this.mGmDeJQueK(this.fTYkmLxqcy, var1, var7, var2)) {
            var6 = var7;
         } else {
            var5 = var7;
         }
      }

      return var6;
   }

   double mnqAEnlDTd(int var1, int var2, int var3) {
      this.fmKeOCbzBV++;
      this.fSptOQJmvH.set(var1, var2, var3);
      return this.fTYkmLxqcy.compute(this.fSptOQJmvH);
   }

   public boolean mqutGAahKx(int var1, int var2, int var3) {
      return this.fqPwxuGclg != null && this.mGmDeJQueK(this.fqPwxuGclg, var1, var2, var3);
   }

   public boolean mkVsUnlXHH(int var1, int var2, int var3) {
      return this.mGmDeJQueK(this.fTYkmLxqcy, var1, var2, var3);
   }

   int mEEbYOwURb(int var1, int var2, int var3, int var4, int var5, int[] var6) {
      int var7 = var6.length >> 1;
      int var8 = 0;
      int var9 = var4 - 1;
      if (var9 < var3) {
         return 0;
      }

      boolean var10 = !this.mGmDeJQueK(this.fTYkmLxqcy, var1, var9, var2);
      int var11 = var4;
      int var12 = this.minY + Math.floorDiv(var9 - 1 - this.minY, var5) * var5;

      while (var9 > var3 && var8 < var7) {
         int var13 = Math.max(var3, var12);
         boolean var14 = !this.mGmDeJQueK(this.fTYkmLxqcy, var1, var13, var2);
         if (var14 != var10) {
            int var15 = var13;
            int var16 = var9;

            while (var16 - var15 > 1) {
               int var17 = var15 + (var16 - var15 >> 1);
               if (!this.mGmDeJQueK(this.fTYkmLxqcy, var1, var17, var2) == var14) {
                  var15 = var17;
               } else {
                  var16 = var17;
               }
            }

            if (var10) {
               var6[var8 * 2] = var16;
               var6[var8 * 2 + 1] = var11;
               var8++;
            } else {
               var11 = var16;
            }

            var10 = var14;
         }

         var9 = var13;
         var12 = var13 - var5;
      }

      if (var10 && var8 < var7) {
         var6[var8 * 2] = var3;
         var6[var8 * 2 + 1] = var11;
         var8++;
      }

      int var18 = 0;

      for (int var19 = var8 - 1; var18 < var19; var19--) {
         int var20 = var6[var18 * 2];
         int var21 = var6[var18 * 2 + 1];
         var6[var18 * 2] = var6[var19 * 2];
         var6[var18 * 2 + 1] = var6[var19 * 2 + 1];
         var6[var19 * 2] = var20;
         var6[var19 * 2 + 1] = var21;
         var18++;
      }

      return var8;
   }

   private double mggnRuRnAn(CsFjBlYQJR var1, int var2, int var3, int var4) {
      fFBtyeKOzR.increment();
      CDlIrwJuEQ.mjgKkkHJcG();
      this.fmKeOCbzBV++;
      this.fSptOQJmvH.set(var2, var3, var4);
      if (fWFgAibqZQ) {
         return var1.compute(this.fSptOQJmvH);
      } else {
         return CksmDKGMlw.solid(var1, this.fSptOQJmvH) ? 1.0 : -1.0;
      }
   }

   private boolean mGmDeJQueK(CsFjBlYQJR var1, int var2, int var3, int var4) {
      fFBtyeKOzR.increment();
      this.fmKeOCbzBV++;
      this.fSptOQJmvH.set(var2, var3, var4);
      return CksmDKGMlw.solid(var1, this.fSptOQJmvH);
   }

   public int mLhLFkeLSR() {
      return this.fVSZMReGwR;
   }

   public int minY() {
      return this.minY;
   }

   public int maxY() {
      return this.maxY;
   }

   public int mEefwBHjrq() {
      return this.fmJsdRMzLn;
   }
}
