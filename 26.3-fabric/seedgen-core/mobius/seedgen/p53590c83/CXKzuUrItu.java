package mobius.seedgen.p53590c83;

import java.util.Arrays;
import mobius.seedgen.paf941fad.CizXnjqYkI;
import mobius.seedgen.paf941fad.CsFjBlYQJR;
import net.minecraft.util.Mth;
import org.jspecify.annotations.Nullable;

public final class CXKzuUrItu {
   private CXKzuUrItu() {
   }

   public static final class Column2D implements CsFjBlYQJR, CXKzuUrItu.NZfFvEjyrF {
      private static final int fmXSxybGJO = 4096;
      private static final int fAQloqiMar = 256;
      private final CsFjBlYQJR wrapped;
      private int @Nullable [] cornerX;
      private int[] foDZsSmIuI;
      private double[] fchDhDtXQW;
      private boolean[] fHPTNpPKge;
      private int[] fInLMLUARt;
      private int[] fFtxKqvNzP;
      private double[] fAolLwTzoJ;
      private boolean[] fLUHVWLZda;
      private final boolean fXqjSnNqyr;
      private final boolean fDFIUOXuKL;
      private final CJmkkotuUV ground = new CJmkkotuUV();

      public Column2D(CsFjBlYQJR var1) {
         this(var1, false);
      }

      public Column2D(CsFjBlYQJR var1, boolean var2) {
         this(var1, var2, false);
      }

      private Column2D(CsFjBlYQJR var1, boolean var2, boolean var3) {
         CXKzuUrItu.Column2D var4 = var1 instanceof CXKzuUrItu.Column2D var5 ? var5 : null;
         this.wrapped = var4 != null ? var4.wrapped : var1;
         this.fXqjSnNqyr = var2 || var4 != null && var4.fXqjSnNqyr;
         this.fDFIUOXuKL = var3 && this.fXqjSnNqyr;
      }

      public CXKzuUrItu.Column2D atQuarts() {
         return !this.fDFIUOXuKL && this.fXqjSnNqyr ? new CXKzuUrItu.Column2D(this.wrapped, true, true) : this;
      }

      public boolean quart() {
         return this.fDFIUOXuKL;
      }

      public static CsFjBlYQJR of(CsFjBlYQJR var0) {
         return of(var0, false);
      }

      public static CsFjBlYQJR of(CsFjBlYQJR var0, boolean var1) {
         return !(var0 instanceof CXKzuUrItu.Column2D var2 && (var2.fXqjSnNqyr || !var1)) ? new CXKzuUrItu.Column2D(var0, var1) : var0;
      }

      public boolean flat() {
         return this.fXqjSnNqyr;
      }

      private void mwyQQLHmPM() {
         this.foDZsSmIuI = new int[4096];
         this.fchDhDtXQW = new double[4096];
         this.fHPTNpPKge = new boolean[4096];
         this.fInLMLUARt = new int[256];
         this.fFtxKqvNzP = new int[256];
         this.fAolLwTzoJ = new double[256];
         this.fLUHVWLZda = new boolean[256];
         this.cornerX = new int[4096];
      }

      @Override
      public CsFjBlYQJR wrapped() {
         return this.wrapped;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         int var2 = var1.blockX();
         int var3 = var1.blockZ();
         if (this.cornerX == null) {
            this.mwyQQLHmPM();
         }

         if (this.fDFIUOXuKL) {
            var2 &= -4;
            var3 &= -4;
         }

         if (this.fXqjSnNqyr) {
            this.ground.set(var2, 0, var3);
            var1 = this.ground;
         }

         if (((var2 | var3) & 3) == 0) {
            int var8 = var2 >> 2 & 63 | (var3 >> 2 & 63) << 6;
            if (this.fHPTNpPKge[var8] && this.cornerX[var8] == var2 && this.foDZsSmIuI[var8] == var3) {
               return this.fchDhDtXQW[var8];
            }

            double var9 = this.wrapped.compute(var1);
            this.cornerX[var8] = var2;
            this.foDZsSmIuI[var8] = var3;
            this.fchDhDtXQW[var8] = var9;
            this.fHPTNpPKge[var8] = true;
            return var9;
         } else {
            int var4 = var2 * -1640531535 + var3 * -2048144777;
            int var5 = (var4 ^ var4 >>> 16) & 0xFF;
            if (this.fLUHVWLZda[var5] && this.fInLMLUARt[var5] == var2 && this.fFtxKqvNzP[var5] == var3) {
               return this.fAolLwTzoJ[var5];
            }

            double var6 = this.wrapped.compute(var1);
            this.fInLMLUARt[var5] = var2;
            this.fFtxKqvNzP[var5] = var3;
            this.fAolLwTzoJ[var5] = var6;
            this.fLUHVWLZda[var5] = true;
            return var6;
         }
      }

      @Override
      public void fillArray(double[] var1, CsFjBlYQJR.NjKTMFffyj var2) {
         var2.fillAllDirectly(var1, this);
      }

      @Override
      public CsFjBlYQJR mapAll(CsFjBlYQJR.NJQplMnzyD var1) {
         CsFjBlYQJR var2 = this.wrapped.mapAll(var1);
         return var1.apply(this.fDFIUOXuKL ? new CXKzuUrItu.Column2D(var2, true, true) : of(var2, this.fXqjSnNqyr));
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         CsFjBlYQJR var2 = var1.apply(this.wrapped);
         return this.fDFIUOXuKL ? new CXKzuUrItu.Column2D(var2, true, true) : of(var2, this.fXqjSnNqyr);
      }

      @Override
      public double minValue() {
         return this.wrapped.minValue();
      }

      @Override
      public double maxValue() {
         return this.wrapped.maxValue();
      }
   }

   public static final class NMwmPojgrK implements CsFjBlYQJR, CXKzuUrItu.NZfFvEjyrF {
      private final CsFjBlYQJR wrapped;
      private final int ftmRpujapn;
      private final int fvGWDXDMvP;
      private final int minY;
      private final int height;
      private final CXKzuUrItu.NVuSRaNkri fVwsPPagFF;
      private final CJmkkotuUV fYsQVBnXMq = new CJmkkotuUV();
      private boolean enabled = true;
      private final CXKzuUrItu.NMwmPojgrK fGsKTVOOHC;
      private final boolean fQHSQgtFYU;
      private final float fDUIchRlUb;
      private final float fWgBsGybaW;

      public NMwmPojgrK(CsFjBlYQJR var1, int var2, int var3, int var4, int var5, boolean var6) {
         this.wrapped = var1;
         this.ftmRpujapn = Math.max(1, var2);
         this.fvGWDXDMvP = Math.max(1, var3);
         this.minY = var4;
         this.height = var5;
         this.fVwsPPagFF = new CXKzuUrItu.NVuSRaNkri(this.fvGWDXDMvP, var4, var5);
         this.fGsKTVOOHC = this;
         this.fQHSQgtFYU = var6;
         this.fDUIchRlUb = 1.0F / this.ftmRpujapn;
         this.fWgBsGybaW = 1.0F / this.fvGWDXDMvP;
      }

      private NMwmPojgrK(CsFjBlYQJR var1, CXKzuUrItu.NMwmPojgrK var2) {
         this.wrapped = var1;
         this.ftmRpujapn = var2.ftmRpujapn;
         this.fvGWDXDMvP = var2.fvGWDXDMvP;
         this.minY = var2.minY;
         this.height = var2.height;
         this.fVwsPPagFF = var2.fVwsPPagFF;
         this.fGsKTVOOHC = var2;
         this.fQHSQgtFYU = var2.fQHSQgtFYU;
         this.fDUIchRlUb = var2.fDUIchRlUb;
         this.fWgBsGybaW = var2.fWgBsGybaW;
      }

      CXKzuUrItu.NMwmPojgrK withWrapped(CsFjBlYQJR var1) {
         return new CXKzuUrItu.NMwmPojgrK(var1, this.fGsKTVOOHC);
      }

      @Override
      public CsFjBlYQJR wrapped() {
         return this.wrapped;
      }

      public void setEnabled(boolean var1) {
         this.fGsKTVOOHC.enabled = var1;
      }

      boolean interpolating() {
         return this.fGsKTVOOHC.enabled;
      }

      int cellWidth() {
         return this.ftmRpujapn;
      }

      int cellHeight() {
         return this.fvGWDXDMvP;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         if (!this.fGsKTVOOHC.enabled) {
            return this.wrapped.compute(var1);
         }

         int var2 = var1.blockX();
         int var3 = var1.blockY();
         int var4 = var1.blockZ();
         int var5 = Math.floorDiv(var2, this.ftmRpujapn);
         int var6 = Math.floorDiv(var3, this.fvGWDXDMvP);
         int var7 = Math.floorDiv(var4, this.ftmRpujapn);
         int var8 = var2 - var5 * this.ftmRpujapn;
         int var9 = var3 - var6 * this.fvGWDXDMvP;
         int var10 = var4 - var7 * this.ftmRpujapn;
         if (var8 == 0 && var9 == 0 && var10 == 0) {
            return this.mPOgohsmBt(var5, var6, var7);
         }

         float var11 = this.mPOgohsmBt(var5, var6, var7);
         float var12 = var10 == 0 ? var11 : this.mPOgohsmBt(var5, var6, var7 + 1);
         float var13 = var8 == 0 ? var11 : this.mPOgohsmBt(var5 + 1, var6, var7);
         float var14 = var8 == 0 ? var12 : (var10 == 0 ? var13 : this.mPOgohsmBt(var5 + 1, var6, var7 + 1));
         float var15 = 0.0F;
         float var16 = 0.0F;
         float var17 = 0.0F;
         float var18 = 0.0F;
         if (var9 != 0) {
            var15 = this.mPOgohsmBt(var5, var6 + 1, var7);
            var16 = var10 == 0 ? var15 : this.mPOgohsmBt(var5, var6 + 1, var7 + 1);
            var17 = var8 == 0 ? var15 : this.mPOgohsmBt(var5 + 1, var6 + 1, var7);
            var18 = var8 == 0 ? var16 : (var10 == 0 ? var17 : this.mPOgohsmBt(var5 + 1, var6 + 1, var7 + 1));
         }

         return this.fQHSQgtFYU
            ? Mth.lerp3(
               (float)var8 / this.ftmRpujapn,
               (float)var9 / this.fvGWDXDMvP,
               (float)var10 / this.ftmRpujapn,
               var11,
               var13,
               var15,
               var17,
               var12,
               var14,
               var16,
               var18
            )
            : CizXnjqYkI.mDUbLHJybs(var8, var9, var10, this.fDUIchRlUb, this.fWgBsGybaW, var11, var13, var15, var17, var12, var14, var16, var18);
      }

      private float mPOgohsmBt(int var1, int var2, int var3) {
         int var4 = this.fVwsPPagFF.mFfAcJWryN(var2);
         if (var4 < 0) {
            return this.mKDrbbxlbn(var1, var2, var3);
         }

         int var5 = this.fVwsPPagFF.mPfJkgSSDd(var1, var3);
         if (this.fVwsPPagFF.known(var5, var4)) {
            return (float)this.fVwsPPagFF.get(var5, var4);
         }

         float var6 = this.mKDrbbxlbn(var1, var2, var3);
         this.fVwsPPagFF.mHgjKfzvub(var5, var4, var6);
         return var6;
      }

      private float mKDrbbxlbn(int var1, int var2, int var3) {
         this.fYsQVBnXMq.set(var1 * this.ftmRpujapn, var2 * this.fvGWDXDMvP, var3 * this.ftmRpujapn);
         return (float)this.wrapped.compute(this.fYsQVBnXMq);
      }

      @Override
      public void fillArray(double[] var1, CsFjBlYQJR.NjKTMFffyj var2) {
         var2.fillAllDirectly(var1, this);
      }

      @Override
      public CsFjBlYQJR mapAll(CsFjBlYQJR.NJQplMnzyD var1) {
         return var1.apply(new CXKzuUrItu.NMwmPojgrK(this.wrapped.mapAll(var1), this.ftmRpujapn, this.fvGWDXDMvP, this.minY, this.height, this.fQHSQgtFYU));
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CXKzuUrItu.NMwmPojgrK(var1.apply(this.wrapped), this.ftmRpujapn, this.fvGWDXDMvP, this.minY, this.height, this.fQHSQgtFYU);
      }

      @Override
      public double minValue() {
         return this.wrapped.minValue();
      }

      @Override
      public double maxValue() {
         return this.wrapped.maxValue();
      }
   }

   public static final class NNKuPkHLmx implements CsFjBlYQJR, CXKzuUrItu.NZfFvEjyrF {
      private final CsFjBlYQJR wrapped;
      private int fkNUHBLfnK;
      private int fEHgmgYYZU;
      private int fAjDMsGjaz;
      private double fzzRtIpbft;
      private boolean fukgZiNeKb;

      public NNKuPkHLmx(CsFjBlYQJR var1) {
         this.wrapped = var1;
      }

      @Override
      public CsFjBlYQJR wrapped() {
         return this.wrapped;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         int var2 = var1.blockX();
         int var3 = var1.blockY();
         int var4 = var1.blockZ();
         if (this.fukgZiNeKb && var2 == this.fkNUHBLfnK && var3 == this.fEHgmgYYZU && var4 == this.fAjDMsGjaz) {
            return this.fzzRtIpbft;
         }

         this.fkNUHBLfnK = var2;
         this.fEHgmgYYZU = var3;
         this.fAjDMsGjaz = var4;
         this.fukgZiNeKb = true;
         this.fzzRtIpbft = this.wrapped.compute(var1);
         return this.fzzRtIpbft;
      }

      @Override
      public void fillArray(double[] var1, CsFjBlYQJR.NjKTMFffyj var2) {
         var2.fillAllDirectly(var1, this);
      }

      @Override
      public CsFjBlYQJR mapAll(CsFjBlYQJR.NJQplMnzyD var1) {
         return var1.apply(new CXKzuUrItu.NNKuPkHLmx(this.wrapped.mapAll(var1)));
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CXKzuUrItu.NNKuPkHLmx(var1.apply(this.wrapped));
      }

      @Override
      public double minValue() {
         return this.wrapped.minValue();
      }

      @Override
      public double maxValue() {
         return this.wrapped.maxValue();
      }
   }

   static final class NVuSRaNkri {
      private static final int fWEbucUvoX = 64;
      private final int fEgchxeEcu;
      private final int levels;
      private final int ftfUhwMpzh;
      private final int fBkFlVJwlc;
      private final long[] fwKYNcCBtJ;
      private final int fGEohpZvMl;
      private final long[] known;
      private double[] values;

      NVuSRaNkri(int var1, int var2, int var3) {
         this.fEgchxeEcu = Math.floorDiv(var2, var1);
         this.levels = Math.floorDiv(var2 + Math.max(0, var3), var1) - this.fEgchxeEcu + 2;
         this.ftfUhwMpzh = this.levels <= 64 ? 6 : 5;
         this.fBkFlVJwlc = (1 << this.ftfUhwMpzh) - 1;
         this.fwKYNcCBtJ = new long[1 << 2 * this.ftfUhwMpzh];
         this.fGEohpZvMl = this.levels + 63 >>> 6;
         this.known = new long[this.fwKYNcCBtJ.length * this.fGEohpZvMl];
      }

      int mFfAcJWryN(int var1) {
         int var2 = var1 - this.fEgchxeEcu;
         return var2 >= 0 && var2 < this.levels ? var2 : -1;
      }

      int mPfJkgSSDd(int var1, int var2) {
         int var3 = (var2 & this.fBkFlVJwlc) << this.ftfUhwMpzh | var1 & this.fBkFlVJwlc;
         long var4 = (long)var1 << 32 | var2 & 4294967295L;
         if (this.fwKYNcCBtJ[var3] != var4) {
            this.fwKYNcCBtJ[var3] = var4;
            if (this.fGEohpZvMl == 1) {
               this.known[var3] = 0L;
            } else {
               Arrays.fill(this.known, var3 * this.fGEohpZvMl, (var3 + 1) * this.fGEohpZvMl, 0L);
            }
         }

         return var3;
      }

      int mOowfxQMef(int var1, int var2) {
         int var3 = (var2 & this.fBkFlVJwlc) << this.ftfUhwMpzh | var1 & this.fBkFlVJwlc;
         long var4 = (long)var1 << 32 | var2 & 4294967295L;
         return this.fwKYNcCBtJ[var3] == var4 ? var3 : -1;
      }

      boolean known(int var1, int var2) {
         return (this.known[var1 * this.fGEohpZvMl + (var2 >>> 6)] & 1L << var2) != 0L;
      }

      double get(int var1, int var2) {
         return this.values[var1 * this.levels + var2];
      }

      void mHgjKfzvub(int var1, int var2, double var3) {
         if (this.values == null) {
            this.values = new double[this.fwKYNcCBtJ.length * this.levels];
         }

         this.values[var1 * this.levels + var2] = var3;
         this.known[var1 * this.fGEohpZvMl + (var2 >>> 6)] = this.known[var1 * this.fGEohpZvMl + (var2 >>> 6)] | 1L << var2;
      }
   }

   public record NWiFeLLTUa(CsFjBlYQJR wrapped) implements CsFjBlYQJR, CXKzuUrItu.NZfFvEjyrF {
      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         return this.wrapped.compute(var1);
      }

      @Override
      public void fillArray(double[] var1, CsFjBlYQJR.NjKTMFffyj var2) {
         var2.fillAllDirectly(var1, this);
      }

      @Override
      public CsFjBlYQJR mapAll(CsFjBlYQJR.NJQplMnzyD var1) {
         return var1.apply(new CXKzuUrItu.NWiFeLLTUa(this.wrapped.mapAll(var1)));
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CXKzuUrItu.NWiFeLLTUa(var1.apply(this.wrapped));
      }

      @Override
      public double minValue() {
         return this.wrapped.minValue();
      }

      @Override
      public double maxValue() {
         return this.wrapped.maxValue();
      }
   }

   public interface NZfFvEjyrF {
      CsFjBlYQJR wrapped();
   }

   public static final class NiNuwUlWZs implements CsFjBlYQJR, CXKzuUrItu.NZfFvEjyrF {
      private final CsFjBlYQJR wrapped;
      private final int fPSsGWgwjr;
      private final int fxzWVTLINs;
      private final int minY;
      private final int height;
      private final CXKzuUrItu.NVuSRaNkri fLuqrlIDEI;

      public NiNuwUlWZs(CsFjBlYQJR var1, int var2, int var3, int var4, int var5) {
         this.wrapped = var1;
         this.fPSsGWgwjr = Math.max(1, var2);
         this.fxzWVTLINs = Math.max(1, var3);
         this.minY = var4;
         this.height = var5;
         this.fLuqrlIDEI = new CXKzuUrItu.NVuSRaNkri(this.fxzWVTLINs, var4, var5);
      }

      private NiNuwUlWZs(CsFjBlYQJR var1, CXKzuUrItu.NiNuwUlWZs var2) {
         this.wrapped = var1;
         this.fPSsGWgwjr = var2.fPSsGWgwjr;
         this.fxzWVTLINs = var2.fxzWVTLINs;
         this.minY = var2.minY;
         this.height = var2.height;
         this.fLuqrlIDEI = var2.fLuqrlIDEI;
      }

      CXKzuUrItu.NiNuwUlWZs withWrapped(CsFjBlYQJR var1) {
         return new CXKzuUrItu.NiNuwUlWZs(var1, this);
      }

      double knownValue(CsFjBlYQJR.NaKyUZJPwa var1) {
         int var2 = var1.blockX();
         int var3 = var1.blockY();
         int var4 = var1.blockZ();
         int var5 = Math.floorDiv(var2, this.fPSsGWgwjr);
         int var6 = Math.floorDiv(var3, this.fxzWVTLINs);
         int var7 = Math.floorDiv(var4, this.fPSsGWgwjr);
         if (var2 == var5 * this.fPSsGWgwjr && var3 == var6 * this.fxzWVTLINs && var4 == var7 * this.fPSsGWgwjr) {
            int var8 = this.fLuqrlIDEI.mFfAcJWryN(var6);
            if (var8 < 0) {
               return Double.NaN;
            }

            int var9 = this.fLuqrlIDEI.mOowfxQMef(var5, var7);
            return var9 >= 0 && this.fLuqrlIDEI.known(var9, var8) ? this.fLuqrlIDEI.get(var9, var8) : Double.NaN;
         } else {
            return Double.NaN;
         }
      }

      @Override
      public CsFjBlYQJR wrapped() {
         return this.wrapped;
      }

      @Override
      public double compute(CsFjBlYQJR.NaKyUZJPwa var1) {
         int var2 = var1.blockX();
         int var3 = var1.blockY();
         int var4 = var1.blockZ();
         int var5 = Math.floorDiv(var2, this.fPSsGWgwjr);
         int var6 = Math.floorDiv(var3, this.fxzWVTLINs);
         int var7 = Math.floorDiv(var4, this.fPSsGWgwjr);
         int var8 = var2 == var5 * this.fPSsGWgwjr && var3 == var6 * this.fxzWVTLINs && var4 == var7 * this.fPSsGWgwjr ? this.fLuqrlIDEI.mFfAcJWryN(var6) : -1;
         if (var8 < 0) {
            return this.wrapped.compute(var1);
         }

         int var9 = this.fLuqrlIDEI.mPfJkgSSDd(var5, var7);
         if (this.fLuqrlIDEI.known(var9, var8)) {
            return this.fLuqrlIDEI.get(var9, var8);
         }

         double var10 = this.wrapped.compute(var1);
         this.fLuqrlIDEI.mHgjKfzvub(var9, var8, var10);
         return var10;
      }

      @Override
      public void fillArray(double[] var1, CsFjBlYQJR.NjKTMFffyj var2) {
         var2.fillAllDirectly(var1, this);
      }

      @Override
      public CsFjBlYQJR mapAll(CsFjBlYQJR.NJQplMnzyD var1) {
         return var1.apply(new CXKzuUrItu.NiNuwUlWZs(this.wrapped.mapAll(var1), this.fPSsGWgwjr, this.fxzWVTLINs, this.minY, this.height));
      }

      @Override
      public CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return new CXKzuUrItu.NiNuwUlWZs(var1.apply(this.wrapped), this.fPSsGWgwjr, this.fxzWVTLINs, this.minY, this.height);
      }

      @Override
      public double minValue() {
         return this.wrapped.minValue();
      }

      @Override
      public double maxValue() {
         return this.wrapped.maxValue();
      }
   }
}
