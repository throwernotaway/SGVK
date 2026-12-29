package mobius.seedgen.p548468a6;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.LongAdder;
import mobius.seedgen.core.J17;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.util.Mth;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseRouter;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.DensityFunction.SinglePointContext;

public final class CBQnDDEsxr {
   private static final LongAdder fWWaJJBrJe = new LongAdder();
   private static final LongAdder fxDnCAaPSz = new LongAdder();
   private static final LongAdder fHMKikDZAR = new LongAdder();
   private static final double feoMuQcvxC = 0.0;
   public static final int frEfRVIFLm = Integer.getInteger("seedgen.surfaceMargin", 16);
   private static final int fTAzcCcYmb = 2;
   private static final boolean fLEYHvutKN = "true".equalsIgnoreCase(System.getProperty("seedgen.solveCrossing", "false"));
   static final int fkBbadCDCi = 4;
   private static final int fMlGoFQnbn = 4096;
   private final int[] fPaQxtPzRv = new int[4096];
   private final int[] fNOAHRCTnX = new int[4096];
   private final int[] fyFSKijhZx = new int[4096];
   private final boolean[] fqSQTgIwtk = new boolean[4096];
   private final DensityFunction fdlmBkgMsL;
   private final DensityFunction fryDLdmuWr;
   private final DensityFunction fuZCMNgNYw;
   private DensityFunction fbDOFvmRxB;
   private final CxOlFdheOc fPDkywIoHy = new CxOlFdheOc();
   private final int minY;
   private final int maxY;
   private final int fErajQjemi;
   private final int fopYmXdrhl;
   private final int fJKwbDRsXc;
   private final int fObMaNSRyQ;
   private final boolean fCNMWUWQMg;
   private final int fikupsMlNV;
   private CqoVAcPMwO ffdxuNBebo;
   long fTxPaGuYsY;
   long fTvBtdBlNZ;
   boolean fhEpSGldNd;
   private static final boolean OWN_ESTIMATE = !"false".equalsIgnoreCase(System.getProperty("seedgen.ownEstimate", "true"));
   private static final boolean fOjogzwDxv = CUGJiNVILi.fCxczKqZzb || fLEYHvutKN;
   private static final boolean fUMEmMHyIb = !"false".equalsIgnoreCase(System.getProperty("seedgen.skipAir", "true")) && !fOjogzwDxv;
   private static final boolean fBFgjQXUVH = Boolean.getBoolean("seedgen.checkSkip");
   private static final boolean fiHEnBwnmf = !"false".equalsIgnoreCase(System.getProperty("seedgen.proveAbove", "true"));
   private static final AtomicLong fSdZtvhAyQ = new AtomicLong();
   private static final AtomicLong fKPdImCxnz = new AtomicLong();
   private static final int fvNaYSKnNa = 32;
   private final CaCuEFYWTm.NvuBNuPdfe fVNzuuQAwR = new CaCuEFYWTm.NvuBNuPdfe();
   private int fkDCaqHXIl = Integer.MIN_VALUE;
   private static final int fYsFKsWNLg = 96;
   private final CxOlFdheOc fiWbzWcEzz = new CxOlFdheOc();
   private static final boolean fgDwLDCqNS = Boolean.getBoolean("seedgen.layercheck");
   private static final AtomicLong fsaafgLBkU = new AtomicLong();
   private static final AtomicLong fjOIwPQvSB = new AtomicLong();
   private static final AtomicLong fkZKaeLwzp = new AtomicLong();
   private boolean fgBCSDDhWl = true;
   private static final boolean fqNCuqRmlU = !"false".equals(System.getProperty("seedgen.sharedestimates"));
   private CHGMGBDNqn.NXWowydEld corners;

   public static long[] mjbxXyqNrt() {
      return new long[]{fWWaJJBrJe.sum(), fxDnCAaPSz.sum(), fHMKikDZAR.sum()};
   }

   private CBQnDDEsxr(DensityFunction var1, DensityFunction var2, NoiseRouter var3, NoiseSettings var4, int var5, int var6, boolean var7) {
      this.fhEpSGldNd = OWN_ESTIMATE;
      this.fdlmBkgMsL = var1;
      this.fryDLdmuWr = var2;
      this.fuZCMNgNYw = CXwsssHZTx.of(var3, var4);
      this.minY = var4.f_158688_();
      this.maxY = var4.f_158688_() + var4.f_64508_();
      this.fErajQjemi = var4.m_189212_();
      this.fopYmXdrhl = var5;
      this.fJKwbDRsXc = var2 != null ? Math.max(frEfRVIFLm / 2, var6) : Math.max(frEfRVIFLm, var6 * 2);
      this.fObMaNSRyQ = Math.max(frEfRVIFLm, var6);
      this.fCNMWUWQMg = var7;
      this.fikupsMlNV = var7 ? Math.max(this.fErajQjemi, var6) : this.fErajQjemi;
   }

   public static CBQnDDEsxr mXbpbXKSic(COrrWDvnAF var0, CpzDFjjoRY var1) {
      boolean var2 = var1 == CpzDFjjoRY.TERRAIN && !var0.hasTerrainDensity();
      DensityFunction var3 = var1 == CpzDFjjoRY.TERRAIN ? var0.uncutTerrainDensity() : null;
      CBQnDDEsxr var4 = new CBQnDDEsxr(var0.densityFor(var1), var3, var0.router(), var0.noiseSettings(), var0.seaLevel(), var0.preliminaryCellHeight(), var2);
      var4.fbDOFvmRxB = var0.pointPreliminary();
      return var4;
   }

   public static CBQnDDEsxr mZpUHxLXPj(COrrWDvnAF var0) {
      return mXbpbXKSic(var0, CpzDFjjoRY.TERRAIN);
   }

   public static CBQnDDEsxr create(RandomState var0, NoiseGeneratorSettings var1) {
      return mZpUHxLXPj(COrrWDvnAF.create(var0, var1));
   }

   public int mlsOTIIIlP(int var1, int var2) {
      this.fTvBtdBlNZ++;
      this.fPDkywIoHy.set(var1, 0, var2);
      return Mth.m_14045_((int)this.fuZCMNgNYw.m_207386_(this.fPDkywIoHy), this.minY, this.maxY - 1);
   }

   public double mhDySRwOAv(int var1, int var2) {
      fHMKikDZAR.increment();
      return this.fbDOFvmRxB == null ? this.mNyEiduLkp(var1, var2, true) : this.fbDOFvmRxB.m_207386_(new SinglePointContext(var1, 0, var2));
   }

   public int mJRjLtyoda(int var1, int var2) {
      return this.mNyEiduLkp(var1, var2, false);
   }

   public int mNyEiduLkp(int var1, int var2, boolean var3) {
      if (this.ffdxuNBebo != null) {
         return this.mkhLcLMBbz(var1, var2, this.fErajQjemi, this.mlsOTIIIlP(var1, var2));
      }

      if (this.fCNMWUWQMg) {
         return this.mtawQNtJtd(var1, var2);
      }

      int var4 = var1 & -4;
      int var5 = var2 & -4;
      int var6 = this.mRAHjuHsam(var4, var5);
      int var7;
      int var8;
      if (var3 && this.fhEpSGldNd && var4 == var1 && var5 == var2) {
         var7 = var6;
         var8 = var6;
      } else {
         int var9 = this.mRAHjuHsam(var4 + 4, var5);
         int var10 = this.mRAHjuHsam(var4, var5 + 4);
         int var11 = this.mRAHjuHsam(var4 + 4, var5 + 4);
         var7 = Math.min(Math.min(var6, var9), Math.min(var10, var11));
         var8 = Math.max(Math.max(var6, var9), Math.max(var10, var11));
      }

      int var12 = this.mbxYkPADNs(var1, var2, var7, var8, this.fJKwbDRsXc);
      CJrBptdlAT.mXZwjTlYqW();
      if (CLSrKrsebh.mWrKFPRVDn()) {
         this.mtWrmOXphH(var1, var2, var7, var8, var12);
      }

      return var12;
   }

   void mgjNcxFnNg(CqoVAcPMwO var1) {
      this.ffdxuNBebo = this.fCNMWUWQMg ? null : var1;
   }

   public boolean layered() {
      return this.ffdxuNBebo != null;
   }

   public int mgVWQGRDqL(int var1) {
      return this.ffdxuNBebo != null ? this.ffdxuNBebo.reachUp() : var1;
   }

   public int mJorMXTOEe(int var1, int var2, int var3) {
      return this.mkhLcLMBbz(var1, var2, var3, this.mlsOTIIIlP(var1, var2));
   }

   public int mBSBCfNzwE(int var1, int var2, int var3, int[] var4) {
      return this.mGtAPMAzla(var1, var2, var3, var4, Integer.MIN_VALUE);
   }

   public int mGtAPMAzla(int var1, int var2, int var3, int[] var4, int var5) {
      int var6 = this.mlsOTIIIlP(var1, var2);
      int var7 = var5 != Integer.MIN_VALUE && var3 == this.fErajQjemi ? var5 : this.mkhLcLMBbz(var1, var2, var3, var6);
      if (fgDwLDCqNS && var5 != Integer.MIN_VALUE && var3 == this.fErajQjemi) {
         int var8 = this.mkhLcLMBbz(var1, var2, var3, var6);
         long var9 = fsaafgLBkU.incrementAndGet();
         if (var8 != var5) {
            fjOIwPQvSB.incrementAndGet();
            fkZKaeLwzp.addAndGet(Math.abs(var8 - var5));
            if (fjOIwPQvSB.get() <= 5L) {
               SeedGenCore.LOGGER.info("seedgen layercheck: at {} {} gpu {} cpu {} estimate {}", new Object[]{var1, var2, var5, var8, var6});
            }
         }

         if (var9 % 100000L == 0L) {
            SeedGenCore.LOGGER.info("seedgen layercheck: {} columns, {} differ, {} blocks off in all", new Object[]{var9, fjOIwPQvSB.get(), fkZKaeLwzp.get()});
         }
      }

      if (var7 < this.minY) {
         return 0;
      }

      int var12 = Math.max(this.minY, var6 - this.ffdxuNBebo.reachDown());
      int var13 = var4.length / 2;
      int var10 = 0;

      do {
         int var11 = var10 + 1 < var13 ? this.mevQwSsdzc(var1, var2, var7, var3, var12) : this.minY;
         var4[2 * var10] = var11;
         var4[2 * var10 + 1] = var7;
         var10++;
         if (var11 <= this.minY) {
            return var10;
         }

         var7 = this.mcGHvqnwdC(var1, var2, var11 - 1, var3);
      } while (var7 >= this.minY);

      return var10;
   }

   private int mkhLcLMBbz(int var1, int var2, int var3, int var4) {
      int var5 = this.maxY - 1;
      int var6 = this.mDnZRQrtJX(Math.min(var5, var4 + this.ffdxuNBebo.reachUp()), var3);
      int var7 = Integer.MIN_VALUE;

      for (int var8 = var6; var8 >= this.minY; var8 -= var3) {
         if (this.muXamulLSO(this.fdlmBkgMsL, var1, var8, var2) > 0.0) {
            if (var7 != Integer.MIN_VALUE) {
               return this.mTtByDFbZW(this.fdlmBkgMsL, var1, var2, var8, var7);
            }

            int var9 = var8;

            while (var9 < var5) {
               int var10 = Math.min(var5, var9 + var3);
               if (!this.mjgoxPTBmv(this.fdlmBkgMsL, var1, var10, var2)) {
                  return this.mTtByDFbZW(this.fdlmBkgMsL, var1, var2, var9, var10);
               }

               var9 = var10;
            }

            return var5;
         }

         var7 = var8;
      }

      return this.minY - 1;
   }

   private int mevQwSsdzc(int var1, int var2, int var3, int var4, int var5) {
      int var6 = var3;

      for (int var7 = this.mDnZRQrtJX(var3 - 1, var4); var7 >= var5; var7 -= var4) {
         if (!this.mjgoxPTBmv(this.fdlmBkgMsL, var1, var7, var2)) {
            return this.mhMaFMGLbB(var1, var2, var7, var6);
         }

         var6 = var7;
      }

      return this.minY;
   }

   private int mcGHvqnwdC(int var1, int var2, int var3, int var4) {
      int var5 = var3;

      for (int var6 = this.mDnZRQrtJX(var3 - 1, var4); var6 >= this.minY; var6 -= var4) {
         if (this.muXamulLSO(this.fdlmBkgMsL, var1, var6, var2) > 0.0) {
            return this.mTtByDFbZW(this.fdlmBkgMsL, var1, var2, var6, var5);
         }

         var5 = var6;
      }

      return this.minY - 1;
   }

   private int mDnZRQrtJX(int var1, int var2) {
      return this.minY + Math.floorDiv(var1 - this.minY, var2) * var2;
   }

   private int mbxYkPADNs(int var1, int var2, int var3, int var4, int var5) {
      fWWaJJBrJe.increment();
      int var6 = Math.min(this.maxY - 1, J17.ceilDiv(var4 + var5, this.fErajQjemi) * this.fErajQjemi);
      return this.fryDLdmuWr == null
         ? this.mfCHWspfCk(this.fdlmBkgMsL, var1, var2, var6, var3)
         : this.mocVHBgWeG(var1, var2, this.mfCHWspfCk(this.fryDLdmuWr, var1, var2, var6, var3));
   }

   public void mXQyFwHqFQ(boolean var1) {
      this.fgBCSDDhWl = var1;
   }

   private int mfCHWspfCk(DensityFunction var1, int var2, int var3, int var4, int var5) {
      int var6 = var4;

      double var7;
      for (var7 = this.muXamulLSO(var1, var2, var4, var3); var6 < this.maxY - 1 && var7 > 0.0; var7 = this.muXamulLSO(var1, var2, var6, var3)) {
         CJrBptdlAT.msxRmAHaZH();
         var6 = Math.min(this.maxY - 1, var6 + this.fErajQjemi);
      }

      if (fiHEnBwnmf && this.fgBCSDDhWl && !(var7 > 0.0) && var6 < this.maxY - 1) {
         int var9 = this.mROYtDvjlT(var1, var2, var3, this.maxY - 1, this.fErajQjemi, var6 + this.fErajQjemi);
         if (var9 != Integer.MIN_VALUE) {
            return this.mflbpSVCFq(var1, var2, var3, var9, Double.NaN, Math.min(this.maxY, var9 + this.fErajQjemi));
         }
      }

      int var10 = this.mflbpSVCFq(var1, var2, var3, var6, var7, var6 + 1);
      if (var10 < var5 - this.fObMaNSRyQ) {
         var10 = this.mRrtjviIvq(var1, var2, var3);
      }

      return var10;
   }

   private int mocVHBgWeG(int var1, int var2, int var3) {
      if (var3 >= this.minY && !(this.muXamulLSO(this.fdlmBkgMsL, var1, var3, var2) > 0.0)) {
         int var4 = Math.floorDiv(var3, this.fErajQjemi) * this.fErajQjemi;
         if (var4 == var3) {
            var4 -= this.fErajQjemi;
         }

         return this.mflbpSVCFq(this.fdlmBkgMsL, var1, var2, Math.max(var4, this.minY), Double.NaN, var3);
      } else {
         return var3;
      }
   }

   public int mRfGXOZYJU(int var1, int var2, int var3, int var4) {
      int var5 = Math.min(this.maxY - 1, var4);

      while (var5 < this.maxY - 1 && this.muXamulLSO(this.fdlmBkgMsL, var1, var5, var2) > 0.0) {
         var5 = Math.min(this.maxY - 1, var5 + this.fErajQjemi);
      }

      for (int var7 = var5 - 4; var7 > var3; var7 -= 4) {
         if (this.muXamulLSO(this.fdlmBkgMsL, var1, var7, var2) > 0.0) {
            int var6 = var7;

            while (var6 + 1 < this.maxY && this.muXamulLSO(this.fdlmBkgMsL, var1, var6 + 1, var2) > 0.0) {
               var6++;
            }

            return var6;
         }
      }

      return var3;
   }

   public int mrREnUxbOO(int var1, int var2, int var3, int var4) {
      int var5 = var3;

      while (var5 - 4 > var4 && this.muXamulLSO(this.fdlmBkgMsL, var1, var5 - 4, var2) > 0.0) {
         var5 -= 4;
      }

      while (var5 - 1 > var4 && this.muXamulLSO(this.fdlmBkgMsL, var1, var5 - 1, var2) > 0.0) {
         var5--;
      }

      return var5;
   }

   public int mAHcNNJhAh(int var1, int var2) {
      int var3 = var1 & -4;
      int var4 = var2 & -4;
      int var5 = Math.max(
         Math.max(this.mRAHjuHsam(var3, var4), this.mRAHjuHsam(var3 + 4, var4)), Math.max(this.mRAHjuHsam(var3, var4 + 4), this.mRAHjuHsam(var3 + 4, var4 + 4))
      );
      return this.mgGeBIhEWA(var1, var2) - var5;
   }

   public int mTsSZEJIFX() {
      return this.fJKwbDRsXc;
   }

   public int mbbDRBQaqq(int var1, int var2) {
      if (!fUMEmMHyIb) {
         return this.maxY - 1;
      }

      int var3 = this.mROYtDvjlT(this.fdlmBkgMsL, var1, var2, this.maxY - 1, 1, this.minY);
      return var3 == Integer.MIN_VALUE ? this.minY - 1 : var3;
   }

   public int mmJnQkrMwQ(int var1, int var2) {
      return this.mgGeBIhEWA(var1, var2);
   }

   private void mtWrmOXphH(int var1, int var2, int var3, int var4, int var5) {
      int var6 = this.mgGeBIhEWA(var1, var2);
      int var7 = Math.min(this.maxY - 1, J17.ceilDiv(var4 + this.fJKwbDRsXc, this.fErajQjemi) * this.fErajQjemi);
      int var8 = this.fryDLdmuWr == null ? var5 : this.mfCHWspfCk(this.fdlmBkgMsL, var1, var2, var7, var3);
      CLSrKrsebh.mEoTbBFBQx(
         var1,
         var2,
         var6,
         var5,
         var8,
         this.mRrtjviIvq(this.fdlmBkgMsL, var1, var2),
         this.mbxYkPADNs(var1, var2, var3, var4, 0),
         this.mbxYkPADNs(var1, var2, var3, var4, this.fJKwbDRsXc / 2),
         var3,
         var4
      );
   }

   int mgGeBIhEWA(int var1, int var2) {
      for (int var3 = this.maxY - 1; var3 >= this.minY; var3--) {
         if (this.mjgoxPTBmv(this.fdlmBkgMsL, var1, var3, var2)) {
            return var3;
         }
      }

      return this.minY - 1;
   }

   void mDuOMTbgEh(CHGMGBDNqn.NXWowydEld var1) {
      this.corners = null;
      if (fqNCuqRmlU && var1 != null && this.fbDOFvmRxB != null && this.fuZCMNgNYw != null) {
         Random var2 = new Random(24301L);

         for (int var3 = 0; var3 < 32; var3++) {
            int var4 = var2.nextInt(60000) - 30000 & -4;
            int var5 = var2.nextInt(60000) - 30000 & -4;
            if (this.mlsOTIIIlP(var4, var5)
               != Mth.m_14045_(Mth.m_14107_(this.fbDOFvmRxB.m_207386_(new SinglePointContext(var4, 0, var5))), this.minY, this.maxY - 1)) {
               return;
            }
         }

         this.corners = var1;
      }
   }

   private int mOLTyAailj(CHGMGBDNqn.NXWowydEld var1, int var2, int var3) {
      int var4 = var1.get(var2, var3);
      if (var4 == Integer.MIN_VALUE) {
         this.fTvBtdBlNZ++;
         var4 = Mth.m_14107_(this.fbDOFvmRxB.m_207386_(new SinglePointContext(var2, 0, var3)));
         var1.mjKsQdzJYU(var2, var3, var4);
      }

      return Mth.m_14045_(var4, this.minY, this.maxY - 1);
   }

   private int mRAHjuHsam(int var1, int var2) {
      int var3 = var1 >> 2 & 63 | (var2 >> 2 & 63) << 6;
      if (this.fqSQTgIwtk[var3] && this.fPaQxtPzRv[var3] == var1 && this.fNOAHRCTnX[var3] == var2) {
         return this.fyFSKijhZx[var3];
      }

      CHGMGBDNqn.NXWowydEld var4 = this.corners;
      int var5 = var4 != null ? this.mOLTyAailj(var4, var1, var2) : this.mlsOTIIIlP(var1, var2);
      this.fPaQxtPzRv[var3] = var1;
      this.fNOAHRCTnX[var3] = var2;
      this.fyFSKijhZx[var3] = var5;
      this.fqSQTgIwtk[var3] = true;
      return var5;
   }

   public int mtawQNtJtd(int var1, int var2) {
      return this.mRrtjviIvq(this.fdlmBkgMsL, var1, var2);
   }

   private int mRrtjviIvq(DensityFunction var1, int var2, int var3) {
      if (fBFgjQXUVH && fUMEmMHyIb) {
         int var4 = this.mINGTqveZI(var1, var2, var3, true);
         int var5 = this.mINGTqveZI(var1, var2, var3, false);
         long var6 = fSdZtvhAyQ.incrementAndGet();
         if (var4 != var5) {
            long var8 = fKPdImCxnz.incrementAndGet();
            if (var8 <= 20L) {
               SeedGenCore.LOGGER.warn("SGVK D0009 {} {} {} {}", new Object[]{var2, var3, var4, var5});
            }
         }

         if (var6 % 20000L == 0L) {
            SeedGenCore.LOGGER.info("SGVK D0010 {} {}", fKPdImCxnz.get(), var6);
         }

         return var5;
      } else {
         return this.mINGTqveZI(var1, var2, var3, fUMEmMHyIb);
      }
   }

   private int mINGTqveZI(DensityFunction var1, int var2, int var3, boolean var4) {
      if (this.fikupsMlNV <= this.fErajQjemi) {
         int var7 = var4 ? this.mqZBbsrWEv(var1, var2, var3, this.maxY - 1, this.fErajQjemi) : this.maxY - 1;
         int var8 = this.mflbpSVCFq(var1, var2, var3, var7, Double.NaN, var7 == this.maxY - 1 ? this.maxY : var7 + this.fErajQjemi);
         this.fkDCaqHXIl = var8;
         return var8;
      }

      for (int var5 = var4 ? this.mqZBbsrWEv(var1, var2, var3, this.maxY - 1, this.fikupsMlNV) : this.maxY - 1; var5 > this.minY; var5 -= this.fikupsMlNV) {
         if (this.muXamulLSO(var1, var2, var5, var3) > 0.0) {
            int var6 = Math.min(this.maxY - 1, var5 + this.fikupsMlNV);
            return this.mflbpSVCFq(var1, var2, var3, var6, Double.NaN, var6 + 1);
         }

         CJrBptdlAT.mGIBglHdzp();
      }

      return this.mflbpSVCFq(var1, var2, var3, this.minY, Double.NaN, this.minY + 1);
   }

   private int mqZBbsrWEv(DensityFunction var1, int var2, int var3, int var4, int var5) {
      int var6 = var4;

      for (byte var7 = 96; this.fkDCaqHXIl != Integer.MIN_VALUE && var7 <= 384; var7 *= 4) {
         int var8 = (var4 - Math.max(this.minY + 1, this.fkDCaqHXIl + var7)) / var5;
         if (var8 <= 1) {
            break;
         }

         CaCuEFYWTm.mTpGbqwzgY(var1, var2, var3, var4 - var8 * var5 + 1, var4, this.fVNzuuQAwR, this.fiWbzWcEzz);
         if (this.fVNzuuQAwR.fZmgTlNBdd < -1.0E-7) {
            var6 = var4 - var8 * var5;
            break;
         }
      }

      while (var6 > this.minY) {
         int var9 = Math.min(32, (var6 - this.minY - 1) / var5 + 1);
         int var10 = this.mEWAPHlwgq(var1, var2, var3, var6, var9, var5);
         if (var10 != Integer.MIN_VALUE) {
            return var10;
         }

         var6 -= var9 * var5;
      }

      return var6 + var5;
   }

   private int mROYtDvjlT(DensityFunction var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = var4;

      while (var7 >= var6) {
         int var8 = Math.min(32, (var7 - var6) / var5 + 1);
         int var9 = this.mEWAPHlwgq(var1, var2, var3, var7, var8, var5);
         if (var9 != Integer.MIN_VALUE) {
            return var9;
         }

         var7 -= var8 * var5;
      }

      return Integer.MIN_VALUE;
   }

   private int mEWAPHlwgq(DensityFunction var1, int var2, int var3, int var4, int var5, int var6) {
      CaCuEFYWTm.mTpGbqwzgY(var1, var2, var3, Math.max(this.minY, var4 - var5 * var6 + 1), var4, this.fVNzuuQAwR, this.fiWbzWcEzz);
      if (this.fVNzuuQAwR.fZmgTlNBdd < -1.0E-7) {
         return Integer.MIN_VALUE;
      }

      if (var5 <= 4) {
         return var4;
      }

      int var7 = var5 / 2;
      int var8 = this.mEWAPHlwgq(var1, var2, var3, var4, var7, var6);
      return var8 != Integer.MIN_VALUE ? var8 : this.mEWAPHlwgq(var1, var2, var3, var4 - var7 * var6, var5 - var7, var6);
   }

   public int mcgaYGvPfy(int var1, int var2, int var3) {
      int var4 = this.maxY - 1;
      int var5 = Math.min(var3, var4);
      int var6 = Math.max(var4 - (var4 - var5 + this.fErajQjemi - 1) / this.fErajQjemi * this.fErajQjemi, this.minY);
      return this.mflbpSVCFq(this.fdlmBkgMsL, var1, var2, var6, Double.NaN, var6 + 1);
   }

   private int mflbpSVCFq(DensityFunction var1, int var2, int var3, int var4, double var5, int var7) {
      int var8 = var7;
      int var9 = var4;
      double var10 = Double.NaN;
      double var12 = var5;

      while (true) {
         double var14 = Double.isNaN(var12) ? this.muXamulLSO(var1, var2, var9, var3) : var12;
         var12 = Double.NaN;
         if (var14 > 0.0) {
            if (CUGJiNVILi.fCxczKqZzb && !Double.isNaN(var10) && var8 - var9 > 1) {
               CUGJiNVILi.mVIwWkHjLL(var9, var8, var14, var10, 0.0, this.mTtByDFbZW(var1, var2, var3, var9, var8));
            }

            if (fLEYHvutKN && !Double.isNaN(var10) && var8 - var9 > 1) {
               return mtQrKqjzKs(var9, var8, var14, var10);
            }

            return this.mTtByDFbZW(var1, var2, var3, var9, var8);
         }

         var8 = var9;
         var10 = var14;
         if (var9 == this.minY) {
            return this.minY - 1;
         }

         CJrBptdlAT.mGIBglHdzp();
         var9 = Math.max(this.minY, Math.floorDiv(var9 - 1, this.fErajQjemi) * this.fErajQjemi);
      }
   }

   private static int mtQrKqjzKs(int var0, int var1, double var2, double var4) {
      double var6 = var2 - var4;
      if (var6 <= 0.0) {
         return var0;
      }

      double var8 = (var2 - 0.0) / var6;
      return var0 + (int)Math.floor(var8 * (var1 - var0));
   }

   private int mTtByDFbZW(DensityFunction var1, int var2, int var3, int var4, int var5) {
      int var6 = var4;
      int var7 = var5;

      while (var7 - var6 > 1) {
         int var8 = var6 + (var7 - var6) / 2;
         if (this.mjgoxPTBmv(var1, var2, var8, var3)) {
            var6 = var8;
         } else {
            var7 = var8;
         }
      }

      return var6;
   }

   public int mabIPkthZN(int var1, int var2, int var3) {
      int var4 = var3;

      for (int var5 = var3; var5 > this.minY; var4 = var5) {
         var5 = Math.max(this.minY, var5 - this.fErajQjemi);
         if (!this.mjgoxPTBmv(this.fdlmBkgMsL, var1, var5, var2)) {
            return this.mhMaFMGLbB(var1, var2, var5, var4);
         }
      }

      return this.minY;
   }

   private int mhMaFMGLbB(int var1, int var2, int var3, int var4) {
      int var5 = var3;
      int var6 = var4;

      while (var6 - var5 > 1) {
         int var7 = var5 + (var6 - var5) / 2;
         if (this.mjgoxPTBmv(this.fdlmBkgMsL, var1, var7, var2)) {
            var6 = var7;
         } else {
            var5 = var7;
         }
      }

      return var6;
   }

   double mASyURstZY(int var1, int var2, int var3) {
      this.fTxPaGuYsY++;
      this.fPDkywIoHy.set(var1, var2, var3);
      return this.fdlmBkgMsL.m_207386_(this.fPDkywIoHy);
   }

   public boolean mxBEuBaMvv(int var1, int var2, int var3) {
      return this.fryDLdmuWr != null && this.mjgoxPTBmv(this.fryDLdmuWr, var1, var2, var3);
   }

   public boolean meTrsaiZWR(int var1, int var2, int var3) {
      return this.mjgoxPTBmv(this.fdlmBkgMsL, var1, var2, var3);
   }

   int mBhIwOdFDQ(int var1, int var2, int var3, int var4, int var5, int[] var6) {
      int var7 = var6.length >> 1;
      int var8 = 0;
      int var9 = var4 - 1;
      if (var9 < var3) {
         return 0;
      }

      boolean var10 = !this.mjgoxPTBmv(this.fdlmBkgMsL, var1, var9, var2);
      int var11 = var4;
      int var12 = this.minY + Math.floorDiv(var9 - 1 - this.minY, var5) * var5;

      while (var9 > var3 && var8 < var7) {
         int var13 = Math.max(var3, var12);
         boolean var14 = !this.mjgoxPTBmv(this.fdlmBkgMsL, var1, var13, var2);
         if (var14 != var10) {
            int var15 = var13;
            int var16 = var9;

            while (var16 - var15 > 1) {
               int var17 = var15 + (var16 - var15 >> 1);
               if (!this.mjgoxPTBmv(this.fdlmBkgMsL, var1, var17, var2) == var14) {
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

   private double muXamulLSO(DensityFunction var1, int var2, int var3, int var4) {
      fxDnCAaPSz.increment();
      CJrBptdlAT.mCFdLUSRGQ();
      this.fTxPaGuYsY++;
      this.fPDkywIoHy.set(var2, var3, var4);
      if (fOjogzwDxv) {
         return var1.m_207386_(this.fPDkywIoHy);
      } else {
         return CaCuEFYWTm.solid(var1, this.fPDkywIoHy) ? 1.0 : -1.0;
      }
   }

   private boolean mjgoxPTBmv(DensityFunction var1, int var2, int var3, int var4) {
      fxDnCAaPSz.increment();
      this.fTxPaGuYsY++;
      this.fPDkywIoHy.set(var2, var3, var4);
      return CaCuEFYWTm.solid(var1, this.fPDkywIoHy);
   }

   public int mMKGzhHOAo() {
      return this.fopYmXdrhl;
   }

   public int minY() {
      return this.minY;
   }

   public int maxY() {
      return this.maxY;
   }

   public int mibiSXibuJ() {
      return this.fErajQjemi;
   }
}
