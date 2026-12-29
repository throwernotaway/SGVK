package mobius.seedgen.p548468a6;

import java.util.Arrays;
import net.minecraft.util.KeyDispatchDataCodec;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.DensityFunction.ContextProvider;
import net.minecraft.world.level.levelgen.DensityFunction.FunctionContext;
import net.minecraft.world.level.levelgen.DensityFunction.Visitor;
import org.jspecify.annotations.Nullable;

public final class CndgzUuXgj {
   private CndgzUuXgj() {
   }

   public static final class Column2D implements DensityFunction, CndgzUuXgj.NNyUQpJKqX {
      private static final int fEPUEDGDka = 4096;
      private static final int fdRLkGdHst = 256;
      private final DensityFunction wrapped;
      private int @Nullable [] cornerX;
      private int[] fbxMmwtsHk;
      private double[] fMQEmaxSEs;
      private boolean[] fwyoqAERTu;
      private int[] ftKEIeyUAz;
      private int[] frVqZrDoGW;
      private double[] fLCeYKkPsA;
      private boolean[] fCzBDPZXgo;
      private final boolean foTtNQoSZB;
      private final boolean fsDODWdLDU;
      private final CxOlFdheOc ground = new CxOlFdheOc();

      public Column2D(DensityFunction var1) {
         this(var1, false);
      }

      public Column2D(DensityFunction var1, boolean var2) {
         this(var1, var2, false);
      }

      private Column2D(DensityFunction var1, boolean var2, boolean var3) {
         CndgzUuXgj.Column2D var4 = var1 instanceof CndgzUuXgj.Column2D var5 ? var5 : null;
         this.wrapped = var4 != null ? var4.wrapped : var1;
         this.foTtNQoSZB = var2 || var4 != null && var4.foTtNQoSZB;
         this.fsDODWdLDU = var3 && this.foTtNQoSZB;
      }

      public CndgzUuXgj.Column2D atQuarts() {
         return !this.fsDODWdLDU && this.foTtNQoSZB ? new CndgzUuXgj.Column2D(this.wrapped, true, true) : this;
      }

      public boolean quart() {
         return this.fsDODWdLDU;
      }

      public static DensityFunction of(DensityFunction var0) {
         return of(var0, false);
      }

      public static DensityFunction of(DensityFunction var0, boolean var1) {
         return !(var0 instanceof CndgzUuXgj.Column2D var2 && (var2.foTtNQoSZB || !var1)) ? new CndgzUuXgj.Column2D(var0, var1) : var0;
      }

      public boolean flat() {
         return this.foTtNQoSZB;
      }

      private void mhiLnWajpD() {
         this.fbxMmwtsHk = new int[4096];
         this.fMQEmaxSEs = new double[4096];
         this.fwyoqAERTu = new boolean[4096];
         this.ftKEIeyUAz = new int[256];
         this.frVqZrDoGW = new int[256];
         this.fLCeYKkPsA = new double[256];
         this.fCzBDPZXgo = new boolean[256];
         this.cornerX = new int[4096];
      }

      @Override
      public DensityFunction wrapped() {
         return this.wrapped;
      }

      public double m_207386_(FunctionContext var1) {
         int var2 = var1.m_207115_();
         int var3 = var1.m_207113_();
         if (this.cornerX == null) {
            this.mhiLnWajpD();
         }

         if (this.fsDODWdLDU) {
            var2 &= -4;
            var3 &= -4;
         }

         if (this.foTtNQoSZB) {
            this.ground.set(var2, 0, var3);
            var1 = this.ground;
         }

         if (((var2 | var3) & 3) == 0) {
            int var8 = var2 >> 2 & 63 | (var3 >> 2 & 63) << 6;
            if (this.fwyoqAERTu[var8] && this.cornerX[var8] == var2 && this.fbxMmwtsHk[var8] == var3) {
               return this.fMQEmaxSEs[var8];
            }

            double var9 = this.wrapped.m_207386_(var1);
            this.cornerX[var8] = var2;
            this.fbxMmwtsHk[var8] = var3;
            this.fMQEmaxSEs[var8] = var9;
            this.fwyoqAERTu[var8] = true;
            return var9;
         } else {
            int var4 = var2 * -1640531535 + var3 * -2048144777;
            int var5 = (var4 ^ var4 >>> 16) & 0xFF;
            if (this.fCzBDPZXgo[var5] && this.ftKEIeyUAz[var5] == var2 && this.frVqZrDoGW[var5] == var3) {
               return this.fLCeYKkPsA[var5];
            }

            double var6 = this.wrapped.m_207386_(var1);
            this.ftKEIeyUAz[var5] = var2;
            this.frVqZrDoGW[var5] = var3;
            this.fLCeYKkPsA[var5] = var6;
            this.fCzBDPZXgo[var5] = true;
            return var6;
         }
      }

      public void m_207362_(double[] var1, ContextProvider var2) {
         var2.m_207207_(var1, this);
      }

      public DensityFunction m_207456_(Visitor var1) {
         DensityFunction var2 = this.wrapped.m_207456_(var1);
         return var1.m_214017_(this.fsDODWdLDU ? new CndgzUuXgj.Column2D(var2, true, true) : of(var2, this.foTtNQoSZB));
      }

      public double m_207402_() {
         return this.wrapped.m_207402_();
      }

      public double m_207401_() {
         return this.wrapped.m_207401_();
      }

      public KeyDispatchDataCodec<? extends DensityFunction> m_214023_() {
         throw new UnsupportedOperationException("SGVulkanite density wrappers are not serialisable");
      }
   }

   public record NGXcpccoKL(DensityFunction wrapped) implements DensityFunction, CndgzUuXgj.NNyUQpJKqX {
      public double m_207386_(FunctionContext var1) {
         return this.wrapped.m_207386_(var1);
      }

      public void m_207362_(double[] var1, ContextProvider var2) {
         var2.m_207207_(var1, this);
      }

      public DensityFunction m_207456_(Visitor var1) {
         return var1.m_214017_(new CndgzUuXgj.NGXcpccoKL(this.wrapped.m_207456_(var1)));
      }

      public double m_207402_() {
         return this.wrapped.m_207402_();
      }

      public double m_207401_() {
         return this.wrapped.m_207401_();
      }

      public KeyDispatchDataCodec<? extends DensityFunction> m_214023_() {
         throw new UnsupportedOperationException("SGVulkanite density wrappers are not serialisable");
      }
   }

   public static final class NJeXHepmyo implements DensityFunction, CndgzUuXgj.NNyUQpJKqX {
      private final DensityFunction wrapped;
      private int fleyWeormV;
      private int fzZIsGdaYb;
      private int fbGuYqdExQ;
      private double ffnXkIVlnE;
      private boolean fjkguLnAVT;

      public NJeXHepmyo(DensityFunction var1) {
         this.wrapped = var1;
      }

      @Override
      public DensityFunction wrapped() {
         return this.wrapped;
      }

      public double m_207386_(FunctionContext var1) {
         int var2 = var1.m_207115_();
         int var3 = var1.m_207114_();
         int var4 = var1.m_207113_();
         if (this.fjkguLnAVT && var2 == this.fleyWeormV && var3 == this.fzZIsGdaYb && var4 == this.fbGuYqdExQ) {
            return this.ffnXkIVlnE;
         }

         this.fleyWeormV = var2;
         this.fzZIsGdaYb = var3;
         this.fbGuYqdExQ = var4;
         this.fjkguLnAVT = true;
         this.ffnXkIVlnE = this.wrapped.m_207386_(var1);
         return this.ffnXkIVlnE;
      }

      public void m_207362_(double[] var1, ContextProvider var2) {
         var2.m_207207_(var1, this);
      }

      public DensityFunction m_207456_(Visitor var1) {
         return var1.m_214017_(new CndgzUuXgj.NJeXHepmyo(this.wrapped.m_207456_(var1)));
      }

      public double m_207402_() {
         return this.wrapped.m_207402_();
      }

      public double m_207401_() {
         return this.wrapped.m_207401_();
      }

      public KeyDispatchDataCodec<? extends DensityFunction> m_214023_() {
         throw new UnsupportedOperationException("SGVulkanite density wrappers are not serialisable");
      }
   }

   public interface NNyUQpJKqX {
      DensityFunction wrapped();
   }

   public static final class NVMTDvhVEO implements DensityFunction, CndgzUuXgj.NNyUQpJKqX {
      private final DensityFunction wrapped;
      private final int foLKmZSjit;
      private final int fJafTGCXzR;
      private final int minY;
      private final int height;
      private final CndgzUuXgj.NWSvMOwWbJ corners;

      public NVMTDvhVEO(DensityFunction var1, int var2, int var3, int var4, int var5) {
         this.wrapped = var1;
         this.foLKmZSjit = Math.max(1, var2);
         this.fJafTGCXzR = Math.max(1, var3);
         this.minY = var4;
         this.height = var5;
         this.corners = new CndgzUuXgj.NWSvMOwWbJ(this.fJafTGCXzR, var4, var5);
      }

      private NVMTDvhVEO(DensityFunction var1, CndgzUuXgj.NVMTDvhVEO var2) {
         this.wrapped = var1;
         this.foLKmZSjit = var2.foLKmZSjit;
         this.fJafTGCXzR = var2.fJafTGCXzR;
         this.minY = var2.minY;
         this.height = var2.height;
         this.corners = var2.corners;
      }

      CndgzUuXgj.NVMTDvhVEO withWrapped(DensityFunction var1) {
         return new CndgzUuXgj.NVMTDvhVEO(var1, this);
      }

      double knownValue(FunctionContext var1) {
         int var2 = var1.m_207115_();
         int var3 = var1.m_207114_();
         int var4 = var1.m_207113_();
         int var5 = Math.floorDiv(var2, this.foLKmZSjit);
         int var6 = Math.floorDiv(var3, this.fJafTGCXzR);
         int var7 = Math.floorDiv(var4, this.foLKmZSjit);
         if (var2 == var5 * this.foLKmZSjit && var3 == var6 * this.fJafTGCXzR && var4 == var7 * this.foLKmZSjit) {
            int var8 = this.corners.mqbAsNonGA(var6);
            if (var8 < 0) {
               return Double.NaN;
            }

            int var9 = this.corners.mnUWiPrLIr(var5, var7);
            return var9 >= 0 && this.corners.known(var9, var8) ? this.corners.get(var9, var8) : Double.NaN;
         } else {
            return Double.NaN;
         }
      }

      @Override
      public DensityFunction wrapped() {
         return this.wrapped;
      }

      public double m_207386_(FunctionContext var1) {
         int var2 = var1.m_207115_();
         int var3 = var1.m_207114_();
         int var4 = var1.m_207113_();
         int var5 = Math.floorDiv(var2, this.foLKmZSjit);
         int var6 = Math.floorDiv(var3, this.fJafTGCXzR);
         int var7 = Math.floorDiv(var4, this.foLKmZSjit);
         int var8 = var2 == var5 * this.foLKmZSjit && var3 == var6 * this.fJafTGCXzR && var4 == var7 * this.foLKmZSjit ? this.corners.mqbAsNonGA(var6) : -1;
         if (var8 < 0) {
            return this.wrapped.m_207386_(var1);
         }

         int var9 = this.corners.mVdNSJvvdn(var5, var7);
         if (this.corners.known(var9, var8)) {
            return this.corners.get(var9, var8);
         }

         double var10 = this.wrapped.m_207386_(var1);
         this.corners.molzBrHSzp(var9, var8, var10);
         return var10;
      }

      public void m_207362_(double[] var1, ContextProvider var2) {
         var2.m_207207_(var1, this);
      }

      public DensityFunction m_207456_(Visitor var1) {
         return var1.m_214017_(new CndgzUuXgj.NVMTDvhVEO(this.wrapped.m_207456_(var1), this.foLKmZSjit, this.fJafTGCXzR, this.minY, this.height));
      }

      public double m_207402_() {
         return this.wrapped.m_207402_();
      }

      public double m_207401_() {
         return this.wrapped.m_207401_();
      }

      public KeyDispatchDataCodec<? extends DensityFunction> m_214023_() {
         throw new UnsupportedOperationException("SGVulkanite density wrappers are not serialisable");
      }
   }

   static final class NWSvMOwWbJ {
      private static final int fHajzScEzT = 64;
      private final int fYRxzAwloi;
      private final int levels;
      private final int fCfeFiUucs;
      private final int fPiPMxVeFa;
      private final long[] fQnmuNlQpr;
      private final int fTaSlrSCuz;
      private final long[] known;
      private double[] values;

      NWSvMOwWbJ(int var1, int var2, int var3) {
         this.fYRxzAwloi = Math.floorDiv(var2, var1);
         this.levels = Math.floorDiv(var2 + Math.max(0, var3), var1) - this.fYRxzAwloi + 2;
         this.fCfeFiUucs = this.levels <= 64 ? 6 : 5;
         this.fPiPMxVeFa = (1 << this.fCfeFiUucs) - 1;
         this.fQnmuNlQpr = new long[1 << 2 * this.fCfeFiUucs];
         this.fTaSlrSCuz = this.levels + 63 >>> 6;
         this.known = new long[this.fQnmuNlQpr.length * this.fTaSlrSCuz];
      }

      int mqbAsNonGA(int var1) {
         int var2 = var1 - this.fYRxzAwloi;
         return var2 >= 0 && var2 < this.levels ? var2 : -1;
      }

      int mVdNSJvvdn(int var1, int var2) {
         int var3 = (var2 & this.fPiPMxVeFa) << this.fCfeFiUucs | var1 & this.fPiPMxVeFa;
         long var4 = (long)var1 << 32 | var2 & 4294967295L;
         if (this.fQnmuNlQpr[var3] != var4) {
            this.fQnmuNlQpr[var3] = var4;
            if (this.fTaSlrSCuz == 1) {
               this.known[var3] = 0L;
            } else {
               Arrays.fill(this.known, var3 * this.fTaSlrSCuz, (var3 + 1) * this.fTaSlrSCuz, 0L);
            }
         }

         return var3;
      }

      int mnUWiPrLIr(int var1, int var2) {
         int var3 = (var2 & this.fPiPMxVeFa) << this.fCfeFiUucs | var1 & this.fPiPMxVeFa;
         long var4 = (long)var1 << 32 | var2 & 4294967295L;
         return this.fQnmuNlQpr[var3] == var4 ? var3 : -1;
      }

      boolean known(int var1, int var2) {
         return (this.known[var1 * this.fTaSlrSCuz + (var2 >>> 6)] & 1L << var2) != 0L;
      }

      double get(int var1, int var2) {
         return this.values[var1 * this.levels + var2];
      }

      void molzBrHSzp(int var1, int var2, double var3) {
         if (this.values == null) {
            this.values = new double[this.fQnmuNlQpr.length * this.levels];
         }

         this.values[var1 * this.levels + var2] = var3;
         this.known[var1 * this.fTaSlrSCuz + (var2 >>> 6)] = this.known[var1 * this.fTaSlrSCuz + (var2 >>> 6)] | 1L << var2;
      }
   }

   public static final class NblGgXSoGL implements DensityFunction, CndgzUuXgj.NNyUQpJKqX {
      private final DensityFunction wrapped;
      private final int fuJKvJDNjb;
      private final int fxIJSTprTG;
      private final int minY;
      private final int height;
      private final CndgzUuXgj.NWSvMOwWbJ corners;
      private final CxOlFdheOc faYUbNvKPo = new CxOlFdheOc();
      private boolean enabled = true;
      private final CndgzUuXgj.NblGgXSoGL ftLmCpXpuB;

      public NblGgXSoGL(DensityFunction var1, int var2, int var3, int var4, int var5) {
         this.wrapped = var1;
         this.fuJKvJDNjb = Math.max(1, var2);
         this.fxIJSTprTG = Math.max(1, var3);
         this.minY = var4;
         this.height = var5;
         this.corners = new CndgzUuXgj.NWSvMOwWbJ(this.fxIJSTprTG, var4, var5);
         this.ftLmCpXpuB = this;
      }

      private NblGgXSoGL(DensityFunction var1, CndgzUuXgj.NblGgXSoGL var2) {
         this.wrapped = var1;
         this.fuJKvJDNjb = var2.fuJKvJDNjb;
         this.fxIJSTprTG = var2.fxIJSTprTG;
         this.minY = var2.minY;
         this.height = var2.height;
         this.corners = var2.corners;
         this.ftLmCpXpuB = var2;
      }

      CndgzUuXgj.NblGgXSoGL withWrapped(DensityFunction var1) {
         return new CndgzUuXgj.NblGgXSoGL(var1, this.ftLmCpXpuB);
      }

      @Override
      public DensityFunction wrapped() {
         return this.wrapped;
      }

      public void setEnabled(boolean var1) {
         this.ftLmCpXpuB.enabled = var1;
      }

      boolean interpolating() {
         return this.ftLmCpXpuB.enabled;
      }

      int cellWidth() {
         return this.fuJKvJDNjb;
      }

      int cellHeight() {
         return this.fxIJSTprTG;
      }

      public double m_207386_(FunctionContext var1) {
         if (!this.ftLmCpXpuB.enabled) {
            return this.wrapped.m_207386_(var1);
         }

         int var2 = var1.m_207115_();
         int var3 = var1.m_207114_();
         int var4 = var1.m_207113_();
         int var5 = Math.floorDiv(var2, this.fuJKvJDNjb);
         int var6 = Math.floorDiv(var3, this.fxIJSTprTG);
         int var7 = Math.floorDiv(var4, this.fuJKvJDNjb);
         int var8 = var2 - var5 * this.fuJKvJDNjb;
         int var9 = var3 - var6 * this.fxIJSTprTG;
         int var10 = var4 - var7 * this.fuJKvJDNjb;
         double var11 = this.mkjvwkqPOe(var5, var6, var7);
         double var13 = var10 == 0 ? var11 : this.mkjvwkqPOe(var5, var6, var7 + 1);
         double var15 = var8 == 0 ? var11 : this.mkjvwkqPOe(var5 + 1, var6, var7);
         double var17 = var8 == 0 ? var13 : (var10 == 0 ? var15 : this.mkjvwkqPOe(var5 + 1, var6, var7 + 1));
         double var19 = (double)var8 / this.fuJKvJDNjb;
         double var21 = (double)var10 / this.fuJKvJDNjb;
         if (var9 == 0) {
            return mjNoCFLrKT(var19, mjNoCFLrKT(var21, var11, var13), mjNoCFLrKT(var21, var15, var17));
         }

         double var23 = this.mkjvwkqPOe(var5, var6 + 1, var7);
         double var25 = var10 == 0 ? var23 : this.mkjvwkqPOe(var5, var6 + 1, var7 + 1);
         double var27 = var8 == 0 ? var23 : this.mkjvwkqPOe(var5 + 1, var6 + 1, var7);
         double var29 = var8 == 0 ? var25 : (var10 == 0 ? var27 : this.mkjvwkqPOe(var5 + 1, var6 + 1, var7 + 1));
         double var31 = (double)var9 / this.fxIJSTprTG;
         return mjNoCFLrKT(
            var19,
            mjNoCFLrKT(var31, mjNoCFLrKT(var21, var11, var13), mjNoCFLrKT(var21, var23, var25)),
            mjNoCFLrKT(var31, mjNoCFLrKT(var21, var15, var17), mjNoCFLrKT(var21, var27, var29))
         );
      }

      private double mkjvwkqPOe(int var1, int var2, int var3) {
         int var4 = this.corners.mqbAsNonGA(var2);
         if (var4 < 0) {
            return this.mSGFHRJmWL(var1, var2, var3);
         }

         int var5 = this.corners.mVdNSJvvdn(var1, var3);
         if (this.corners.known(var5, var4)) {
            return this.corners.get(var5, var4);
         }

         double var6 = this.mSGFHRJmWL(var1, var2, var3);
         this.corners.molzBrHSzp(var5, var4, var6);
         return var6;
      }

      private double mSGFHRJmWL(int var1, int var2, int var3) {
         this.faYUbNvKPo.set(var1 * this.fuJKvJDNjb, var2 * this.fxIJSTprTG, var3 * this.fuJKvJDNjb);
         return this.wrapped.m_207386_(this.faYUbNvKPo);
      }

      private static double mjNoCFLrKT(double var0, double var2, double var4) {
         return var2 + var0 * (var4 - var2);
      }

      public void m_207362_(double[] var1, ContextProvider var2) {
         var2.m_207207_(var1, this);
      }

      public DensityFunction m_207456_(Visitor var1) {
         return var1.m_214017_(new CndgzUuXgj.NblGgXSoGL(this.wrapped.m_207456_(var1), this.fuJKvJDNjb, this.fxIJSTprTG, this.minY, this.height));
      }

      public double m_207402_() {
         return this.wrapped.m_207402_();
      }

      public double m_207401_() {
         return this.wrapped.m_207401_();
      }

      public KeyDispatchDataCodec<? extends DensityFunction> m_214023_() {
         throw new UnsupportedOperationException("SGVulkanite density wrappers are not serialisable");
      }
   }
}
