package mobius.seedgen.p548468a6;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.RecordComponent;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.function.Supplier;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseRouter;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.DensityFunction.SinglePointContext;
import net.minecraft.world.level.levelgen.DensityFunction.Visitor;
import net.minecraft.world.level.levelgen.DensityFunctions.BlendDensity;
import net.minecraft.world.level.levelgen.DensityFunctions.HolderHolder;
import net.minecraft.world.level.levelgen.DensityFunctions.MarkerOrMarked;
import net.minecraft.world.level.levelgen.DensityFunctions.TwoArgumentSimpleFunction;
import net.minecraft.world.level.levelgen.DensityFunctions.TwoArgumentSimpleFunction.Type;

public final class COrrWDvnAF {
   private final NoiseRouter fXxcseYojI;
   private final DensityFunction fkWYfkwVYL;
   private final DensityFunction feBsUehFVt;
   private final DensityFunction fPmBaBAsdq;
   private final Sampler fbiselAxur;
   private final NoiseSettings fovErGwbTH;
   private final int fgoKQgEfnd;
   private final int fElrROMrnB;
   private final List<CndgzUuXgj.NblGgXSoGL> fmbhriFttz;
   private final List<CaCuEFYWTm.NcORqhnXNV> fzAaCnkZQa;
   private final DensityFunction fxoBTkEXvR;
   private static final int fvVDThsfiw = 8;
   private static final Method fiwGmvYeya = mOoJFmavIU();
   private static final int fVDdvQslCH = 8;
   private static final int fFNdpHoaBq = 4;
   private final CxOlFdheOc fvKYNYJSgA = new CxOlFdheOc();
   private final int[] fkhhXwkFcK = new int[64];
   private final int[] fYGfPTuQvw = new int[64];
   private final double[] foGgyicxfU = new double[64];
   private final double[] fGhHoYfvrh = new double[64];
   private final boolean[] fBfmKXMlpa = new boolean[64];
   private static final AtomicLong fqduByvnGl = new AtomicLong();
   private static final AtomicLong fqUKdsdSRR = new AtomicLong();
   private final CxOlFdheOc fVbtxVzzNK = new CxOlFdheOc();
   private final int[] fwuCYWIEXJ = new int[64];
   private final int[] fumOEUcCCD = new int[64];
   private final double[] fOcvIFYrjK = new double[64];
   private final boolean[] fxaZmQThEM = new boolean[64];

   private COrrWDvnAF(
      NoiseRouter var1,
      DensityFunction var2,
      DensityFunction var3,
      DensityFunction var4,
      Sampler var5,
      NoiseSettings var6,
      int var7,
      int var8,
      List<CndgzUuXgj.NblGgXSoGL> var9,
      List<CaCuEFYWTm.NcORqhnXNV> var10,
      DensityFunction var11
   ) {
      this.fxoBTkEXvR = var11;
      this.fXxcseYojI = var1;
      this.fkWYfkwVYL = var2;
      this.feBsUehFVt = var3;
      this.fPmBaBAsdq = var4;
      this.fbiselAxur = var5;
      this.fovErGwbTH = var6;
      this.fgoKQgEfnd = var7;
      this.fElrROMrnB = var8;
      this.fmbhriFttz = var9;
      this.fzAaCnkZQa = var10;
   }

   public static COrrWDvnAF create(RandomState var0, NoiseGeneratorSettings var1) {
      return create(var0, var1, true);
   }

   public static COrrWDvnAF create(RandomState var0, NoiseGeneratorSettings var1, boolean var2) {
      NoiseSettings var3 = var1.f_64439_();
      CHAHcdODFB var4 = new CHAHcdODFB(var3.f_64512_() * 4, var3.m_189212_(), var3.f_158688_(), var3.f_64508_());
      NoiseRouter var5 = mxXxPsnVDF(var0.m_224578_());
      if (mvVapIIYtI(var5)) {
         throw new IllegalStateException(
            "SGVulkanite: C2ME compiled this world's density functions, they can not be read. Set 'density function compiler' (c2me.opts.dfc) to false in C2ME's config or remove C2ME."
         );
      }

      DensityFunction var6 = mwAozHQeVn(var5);
      CfdSLBCwKV.NXNJDhiGdR var7 = var6 == null ? null : CfdSLBCwKV.mIwYQfBcFq(var6);
      NoiseRouter var8 = var5.m_224412_(var4);
      DensityFunction var9 = var7 != null ? var7.carved().m_207456_(var4) : (var6 == null ? null : var6.m_207456_(var4));
      DensityFunction var10 = var7 == null ? null : var7.uncut().m_207456_(var4);
      DensityFunction var11 = var8.f_209391_();
      List var12 = List.of();
      DensityFunction[] var13 = new DensityFunction[]{
         var8.f_209384_(), var8.f_224392_(), var8.f_209386_(), var8.f_209387_(), var8.f_209388_(), var8.f_209389_()
      };
      DensityFunction[] var14 = new DensityFunction[]{
         var5.f_209384_(), var5.f_224392_(), var5.f_209386_(), var5.f_209387_(), var5.f_209388_(), var5.f_209389_()
      };
      Visitor var15 = var0x -> var0x instanceof CndgzUuXgj.Column2D var1x ? var1x.atQuarts() : var0x;

      for (int var16 = 0; var16 < var13.length; var16++) {
         if (CZJsdmWYOi.mrpAldAEHn(var14[var16])) {
            var13[var16] = var13[var16].m_207456_(var15);
         }
      }

      if (var2) {
         CQRYOUgIle var21 = new CQRYOUgIle(var3.f_64512_() * 4);
         var21.mWOWVxmwXI(var9);
         var21.mWOWVxmwXI(var10);
         var21.mWOWVxmwXI(var11);

         for (DensityFunction var20 : var13) {
            var21.mWOWVxmwXI(var20);
         }

         var9 = var21.mUASXtWcmS(var9);
         var10 = var21.mUASXtWcmS(var10);
         var11 = var21.mUASXtWcmS(var11);

         for (int var23 = 0; var23 < var13.length; var23++) {
            var13[var23] = var21.mUASXtWcmS(var13[var23]);
         }

         var12 = var21.mpowTkkbED();
      }

      Sampler var22 = new Sampler(var13[0], var13[1], var13[2], var13[3], var13[4], var13[5], var1.f_224370_());
      DensityFunction var24 = var2 ? mTcQenkQfS(CXwsssHZTx.of(var5, var3), var3) : CXwsssHZTx.of(var5, var3);
      return new COrrWDvnAF(var8, var9, var10, var11, var22, var3, var1.f_64444_(), var3.f_64512_() * 4, var4.interpolators(), var12, var24);
   }

   public DensityFunction pointPreliminary() {
      return this.fxoBTkEXvR;
   }

   private static DensityFunction mTcQenkQfS(DensityFunction var0, NoiseSettings var1) {
      try {
         HashMap var3 = new HashMap();
         Function var4 = var0x -> {
            if (var0x instanceof HolderHolder var3x) {
               return (DensityFunction)var3x.f_208636_().m_203334_();
            } else if (var0x instanceof BlendDensity var2x) {
               return var2x.m_207189_();
            } else if (var0x instanceof MarkerOrMarked var1x) {
               return switch (var1x.m_207136_()) {
                  case Cache2D -> CndgzUuXgj.Column2D.of(var1x.m_207056_());
                  case FlatCache -> CndgzUuXgj.Column2D.of(var1x.m_207056_(), true);
                  default -> var1x.m_207056_();
               };
            } else {
               return var0x;
            }
         };
         Visitor var5 = var2x -> {
            DensityFunction var3x = (DensityFunction)var3.get(var2x);
            if (var3x == null) {
               var3x = (DensityFunction)var4.apply(var2x);
               var3.put(var2x, var3x);
            }

            return var3x;
         };
         CQRYOUgIle var6 = new CQRYOUgIle(var1.f_64512_() * 4);
         DensityFunction var2;
         if (var0 instanceof CXwsssHZTx var7) {
            DensityFunction var8 = var7.density().m_207456_(var5);
            var6.mWOWVxmwXI(var8);
            var2 = var7.withDensity(var6.mUASXtWcmS(var8));
         } else {
            DensityFunction var14 = var0.m_207456_(var5);
            var6.mWOWVxmwXI(var14);
            var2 = var6.mUASXtWcmS(var14);
         }

         Random var13 = new Random(24301L);

         for (int var15 = 0; var15 < 64; var15++) {
            int var9 = var13.nextInt(60000) - 30000;
            int var10 = var13.nextInt(60000) - 30000;
            SinglePointContext var11 = new SinglePointContext(var9, 0, var10);
            if (Mth.m_14107_(var2.m_207386_(var11)) != Mth.m_14107_(var0.m_207386_(var11))) {
               SeedGenCore.LOGGER.debug("SGVK D0008 {} {}", var9, var10);
               return var0;
            }
         }

         return var2;
      } catch (RuntimeException | StackOverflowError var12) {
         return var0;
      }
   }

   public static NoiseRouter rawRouter(RandomState var0) {
      return mxXxPsnVDF(var0.m_224578_());
   }

   public static DensityFunction rawTerrain(NoiseRouter var0) {
      DensityFunction var1 = mwAozHQeVn(var0);
      CfdSLBCwKV.NXNJDhiGdR var2 = var1 == null ? null : CfdSLBCwKV.mIwYQfBcFq(var1);
      return var2 != null ? var2.carved() : var1;
   }

   public static String compiledMismatch(RandomState var0, NoiseGeneratorSettings var1) {
      COrrWDvnAF var2 = create(var0, var1, true);
      COrrWDvnAF var3 = create(var0, var1, false);
      int var4 = var1.f_64439_().f_158688_();
      int var5 = var4 + var1.f_64439_().f_64508_();
      CxOlFdheOc var6 = new CxOlFdheOc();

      for (boolean var10 : new boolean[]{true, false}) {
         var2.setInterpolationEnabled(var10);
         var3.setInterpolationEnabled(var10);
         String var11 = var10 ? " (interpolated)" : "";
         String var12 = CQRYOUgIle.muvWcBdCoA("terrain" + var11, var2.fkWYfkwVYL, var3.fkWYfkwVYL, var4, var5, var6);
         if (var12 == null) {
            var12 = CQRYOUgIle.muvWcBdCoA("uncut terrain" + var11, var2.feBsUehFVt, var3.feBsUehFVt, var4, var5, var6);
         }

         if (var12 == null) {
            var12 = CQRYOUgIle.muvWcBdCoA("final_density" + var11, var2.fPmBaBAsdq, var3.fPmBaBAsdq, var4, var5, var6);
         }

         if (var12 != null) {
            return var12;
         }
      }

      Sampler var14 = var2.fbiselAxur;
      Sampler var15 = var3.fbiselAxur;
      DensityFunction[] var16 = new DensityFunction[]{
         var14.f_207845_(), var14.f_207846_(), var14.f_207847_(), var14.f_207848_(), var14.f_207849_(), var14.f_207850_()
      };
      DensityFunction[] var17 = new DensityFunction[]{
         var15.f_207845_(), var15.f_207846_(), var15.f_207847_(), var15.f_207848_(), var15.f_207849_(), var15.f_207850_()
      };
      String[] var18 = new String[]{"temperature", "vegetation", "continents", "erosion", "depth", "ridges"};

      for (int var19 = 0; var19 < var18.length; var19++) {
         String var13 = CQRYOUgIle.muvWcBdCoA(var18[var19], var16[var19], var17[var19], var4, var5, var6);
         if (var13 != null) {
            return var13;
         }
      }

      return null;
   }

   private static NoiseRouter mxXxPsnVDF(NoiseRouter var0) {
      NoiseRouter var1 = mlLqbRHRmm(var0);
      if (var1 != null && !mvVapIIYtI(var1)) {
         return var1;
      }

      NoiseRouter var2 = mInwREkhSl(var1 != null ? var1 : var0);
      return var2 != null ? var2 : var0;
   }

   private static NoiseRouter mlLqbRHRmm(NoiseRouter var0) {
      if (fiwGmvYeya == null) {
         return null;
      }

      try {
         return fiwGmvYeya.invoke(var0) instanceof NoiseRouter var1 ? var1 : null;
      } catch (RuntimeException | ReflectiveOperationException var3) {
         return null;
      }
   }

   private static NoiseRouter mInwREkhSl(NoiseRouter var0) {
      RecordComponent[] var1 = NoiseRouter.class.getRecordComponents();
      if (var1 == null) {
         return null;
      }

      Class[] var2 = new Class[var1.length];
      Object[] var3 = new Object[var1.length];

      try {
         for (int var4 = 0; var4 < var1.length; var4++) {
            var2[var4] = var1[var4].getType();
            Object var5 = var1[var4].getAccessor().invoke(var0);
            var3[var4] = var5 instanceof DensityFunction var6 ? mYpUvHIvbp(var6) : var5;
         }

         return NoiseRouter.class.getDeclaredConstructor(var2).newInstance(var3);
      } catch (RuntimeException | ReflectiveOperationException var7) {
         return null;
      }
   }

   private static DensityFunction mYpUvHIvbp(DensityFunction var0) {
      DensityFunction var1 = var0;

      for (int var2 = 0; var2 < 8 && mmTIZldWwT(var1); var2++) {
         DensityFunction var3 = mGvYJxvSqC(var1);
         if (var3 == null) {
            return var1;
         }

         var1 = var3;
      }

      return var1;
   }

   private static DensityFunction mGvYJxvSqC(DensityFunction var0) {
      for (Class var1 = var0.getClass(); var1 != null; var1 = var1.getSuperclass()) {
         for (Field var5 : var1.getDeclaredFields()) {
            if (Supplier.class.isAssignableFrom(var5.getType()) || DensityFunction.class.isAssignableFrom(var5.getType())) {
               try {
                  var5.setAccessible(true);
                  Object var6 = var5.get(var0);
                  if (var6 instanceof Supplier var7) {
                     var6 = var7.get();
                  }

                  if (var6 instanceof DensityFunction var9 && var9 != var0) {
                     return var9;
                  }
               } catch (RuntimeException | ReflectiveOperationException var8) {
               }
            }
         }
      }

      return null;
   }

   private static boolean mvVapIIYtI(NoiseRouter var0) {
      for (Method var4 : NoiseRouter.class.getMethods()) {
         if (var4.getParameterCount() == 0 && DensityFunction.class.isAssignableFrom(var4.getReturnType()) && !Modifier.isStatic(var4.getModifiers())) {
            try {
               if (var4.invoke(var0) instanceof DensityFunction var5 && mmTIZldWwT(var5)) {
                  return true;
               }
            } catch (RuntimeException | ReflectiveOperationException var7) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean mmTIZldWwT(DensityFunction var0) {
      if (var0 == null) {
         return false;
      }

      for (Class var1 = var0.getClass(); var1 != null; var1 = var1.getSuperclass()) {
         String var2 = var1.getName();
         if (var2.contains("c2me") && var2.contains("Compiled")) {
            return true;
         }
      }

      return false;
   }

   private static Method mOoJFmavIU() {
      try {
         return NoiseRouter.class.getMethod("c2me$getOriginalNoiseRouter");
      } catch (NoSuchMethodException var5) {
         for (Method var4 : NoiseRouter.class.getMethods()) {
            if (var4.getParameterCount() == 0
               && NoiseRouter.class.isAssignableFrom(var4.getReturnType())
               && var4.getName().toLowerCase(Locale.ROOT).contains("original")) {
               return var4;
            }
         }

         return null;
      }
   }

   public void setInterpolationEnabled(boolean var1) {
      for (CndgzUuXgj.NblGgXSoGL var3 : this.fmbhriFttz) {
         var3.setEnabled(var1);
      }

      for (CaCuEFYWTm.NcORqhnXNV var5 : this.fzAaCnkZQa) {
         var5.forget();
      }

      CaCuEFYWTm.NnjBdkDTyB.setRefining(this.fkWYfkwVYL, !var1);
      CaCuEFYWTm.NnjBdkDTyB.setRefining(this.feBsUehFVt, !var1);
      CaCuEFYWTm.NnjBdkDTyB.setRefining(this.fPmBaBAsdq, !var1);
   }

   public DensityFunction densityFor(CpzDFjjoRY var1) {
      return var1 == CpzDFjjoRY.TERRAIN && this.fkWYfkwVYL != null ? this.fkWYfkwVYL : this.fPmBaBAsdq;
   }

   public boolean hasTerrainDensity() {
      return this.fkWYfkwVYL != null;
   }

   public DensityFunction uncutTerrainDensity() {
      return this.feBsUehFVt;
   }

   public int preliminaryCellHeight() {
      return this.fovErGwbTH.m_189212_();
   }

   private static DensityFunction mwAozHQeVn(NoiseRouter var0) {
      DensityFunction var1 = mxbzppGooF(mhKhhPWqie(var0.f_209391_()), 0);
      return var1 != null ? var1 : null;
   }

   private static DensityFunction mveHEuorrX(DensityFunction var0) {
      DensityFunction var1 = var0;

      while (var1 instanceof TwoArgumentSimpleFunction) {
         TwoArgumentSimpleFunction var2 = (TwoArgumentSimpleFunction)var1;
         if (var2.m_207119_() != Type.ADD) {
            break;
         }

         if (mbXGmeeUAx(var2.m_207185_())) {
            var1 = mhKhhPWqie(var2.m_207190_());
         } else {
            if (!mbXGmeeUAx(var2.m_207190_())) {
               break;
            }

            var1 = mhKhhPWqie(var2.m_207185_());
         }
      }

      return var1;
   }

   private static boolean mbXGmeeUAx(DensityFunction var0) {
      return var0.m_207402_() == var0.m_207401_();
   }

   private static DensityFunction mxbzppGooF(DensityFunction var0, int var1) {
      if (var1 <= 4 && var0 instanceof TwoArgumentSimpleFunction var2) {
         return switch (var2.m_207119_()) {
            case MIN -> var2.m_207185_();
            case ADD -> mxbzppGooF(mhKhhPWqie(var2.m_207185_()), var1 + 1);
            default -> null;
         };
      } else {
         return null;
      }
   }

   private static DensityFunction mhKhhPWqie(DensityFunction var0) {
      DensityFunction var1 = var0;

      while (true) {
         while (var1 instanceof HolderHolder) {
            HolderHolder var2 = (HolderHolder)var1;
            var1 = (DensityFunction)var2.f_208636_().m_203334_();
         }

         if (var1 instanceof CndgzUuXgj.NNyUQpJKqX var5) {
            var1 = var5.wrapped();
         } else if (var1 instanceof BlendDensity var3) {
            var1 = var3.m_207189_();
         } else {
            if (!(var1 instanceof MarkerOrMarked var4)) {
               return var1;
            }

            var1 = var4.m_207056_();
         }
      }
   }

   public int cellWidth() {
      return this.fElrROMrnB;
   }

   public double islandValueAt(int var1, int var2) {
      int var3 = var1 / 8;
      int var4 = var2 / 8;
      int var5 = (var3 & 7) << 3 | var4 & 7;
      if (this.fwuCYWIEXJ[var5] == var3 && this.fumOEUcCCD[var5] == var4 && this.fxaZmQThEM[var5]) {
         fqduByvnGl.incrementAndGet();
         return this.fOcvIFYrjK[var5];
      } else {
         this.fVbtxVzzNK.set(var1, 0, var2);
         double var6 = this.fXxcseYojI.f_209387_().m_207386_(this.fVbtxVzzNK);
         this.fwuCYWIEXJ[var5] = var3;
         this.fumOEUcCCD[var5] = var4;
         this.fOcvIFYrjK[var5] = var6;
         this.fxaZmQThEM[var5] = true;
         fqUKdsdSRR.incrementAndGet();
         return var6;
      }
   }

   public double netherTemperature(int var1, int var2) {
      return this.foGgyicxfU[this.mhihEYffMl(var1, var2)];
   }

   public double netherHumidity(int var1, int var2) {
      return this.fGhHoYfvrh[this.mhihEYffMl(var1, var2)];
   }

   private int mhihEYffMl(int var1, int var2) {
      int var3 = var1 >> 2;
      int var4 = var2 >> 2;
      int var5 = (var3 & 7) << 3 | var4 & 7;
      if (this.fBfmKXMlpa[var5] && this.fkhhXwkFcK[var5] == var3 && this.fYGfPTuQvw[var5] == var4) {
         return var5;
      }

      this.fvKYNYJSgA.set(var3 << 2, 0, var4 << 2);
      this.foGgyicxfU[var5] = this.fXxcseYojI.f_209384_().m_207386_(this.fvKYNYJSgA);
      this.fGhHoYfvrh[var5] = this.fXxcseYojI.f_224392_().m_207386_(this.fvKYNYJSgA);
      this.fkhhXwkFcK[var5] = var3;
      this.fYGfPTuQvw[var5] = var4;
      this.fBfmKXMlpa[var5] = true;
      return var5;
   }

   public static String islandCacheSummary() {
      long var0 = fqduByvnGl.get();
      long var2 = var0 + fqUKdsdSRR.get();
      return String.format("island field: %.1f%% of %d cached", 100.0 * var0 / Math.max(1L, var2), var2);
   }

   public NoiseRouter router() {
      return this.fXxcseYojI;
   }

   public Sampler climateSampler() {
      return this.fbiselAxur;
   }

   public NoiseSettings noiseSettings() {
      return this.fovErGwbTH;
   }

   public int seaLevel() {
      return this.fgoKQgEfnd;
   }
}
