package mobius.seedgen.p548468a6;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.Aquifer.FluidStatus;
import net.minecraft.world.level.levelgen.DensityFunctions.Ap2;
import net.minecraft.world.level.levelgen.DensityFunctions.BeardifierMarker;
import net.minecraft.world.level.levelgen.DensityFunctions.BlendDensity;
import net.minecraft.world.level.levelgen.DensityFunctions.Clamp;
import net.minecraft.world.level.levelgen.DensityFunctions.HolderHolder;
import net.minecraft.world.level.levelgen.DensityFunctions.Mapped;
import net.minecraft.world.level.levelgen.DensityFunctions.Marker;
import net.minecraft.world.level.levelgen.DensityFunctions.MarkerOrMarked;
import net.minecraft.world.level.levelgen.DensityFunctions.MulOrAdd;
import net.minecraft.world.level.levelgen.DensityFunctions.RangeChoice;
import net.minecraft.world.level.levelgen.blending.Blender;

public final class CsAXyEwdiF {
   private static final Method fxFHIhtvkx = mwlLnyTNkY();

   private CsAXyEwdiF() {
   }

   private static Method mwlLnyTNkY() {
      for (Method var3 : NoiseChunk.class.getDeclaredMethods()) {
         if (Modifier.isProtected(var3.getModifiers())
            && var3.getParameterCount() == 1
            && var3.getParameterTypes()[0] == DensityFunction.class
            && var3.getReturnType() == DensityFunction.class) {
            var3.setAccessible(true);
            return var3;
         }
      }

      throw new IllegalStateException("no wrap in NoiseChunk");
   }

   public static double[] density(RandomState var0, NoiseGeneratorSettings var1, int var2, int var3) {
      return density(var0, var1, var2, var3, var0.m_224578_().f_209391_());
   }

   public static List<Entry<String, DensityFunction>> parts(DensityFunction var0, int var1) {
      ArrayList var2 = new ArrayList();
      myZksSKPEo(var0, "final", var1, var2);
      return var2;
   }

   private static void myZksSKPEo(DensityFunction var0, String var1, int var2, List<Entry<String, DensityFunction>> var3) {
      DensityFunction var4 = var0;

      while (true) {
         while (!(var4 instanceof HolderHolder)) {
            if (!(var4 instanceof MarkerOrMarked var5)) {
               String var13 = "";
               DensityFunction var6 = var0;

               while (true) {
                  while (!(var6 instanceof HolderHolder)) {
                     if (!(var6 instanceof MarkerOrMarked var7)) {
                        String var14 = var4 instanceof Ap2 var20
                           ? var20.m_207119_() + ""
                           : (
                              var4 instanceof Mapped var8
                                 ? var8.f_208654_() + ""
                                 : (var4 instanceof MulOrAdd var16 ? var16.f_208746_() + " " + var16.f_208750_() : var4.getClass().getSimpleName())
                           );
                        var3.add(Map.entry(var1 + " " + var14 + var13, var0));
                        if (var2 > 0 && var4 instanceof Ap2 var17) {
                           myZksSKPEo(var17.m_207185_(), var1 + ".1", var2 - 1, var3);
                           myZksSKPEo(var17.m_207190_(), var1 + ".2", var2 - 1, var3);
                        } else if (var2 > 0 && var4 instanceof MulOrAdd var18) {
                           myZksSKPEo(var18.m_207305_(), var1 + ".in", var2 - 1, var3);
                        } else if (var2 > 0 && var4 instanceof Mapped var21) {
                           myZksSKPEo(var21.m_207305_(), var1 + ".in", var2 - 1, var3);
                        } else if (var2 > 0 && var4 instanceof BlendDensity var10) {
                           myZksSKPEo(var10.m_207189_(), var1 + ".in", var2 - 1, var3);
                        } else if (var2 > 0 && var4 instanceof Clamp var11) {
                           myZksSKPEo(var11.m_207305_(), var1 + ".in", var2 - 1, var3);
                        } else if (var2 > 0 && var4 instanceof RangeChoice var12) {
                           myZksSKPEo(var12.f_208823_(), var1 + ".in", var2 - 1, var3);
                           myZksSKPEo(var12.f_208826_(), var1 + ".yes", var2 - 1, var3);
                           myZksSKPEo(var12.f_208827_(), var1 + ".no", var2 - 1, var3);
                        }

                        return;
                     }

                     var13 = var13 + " [" + (var6 instanceof Marker var9 ? var9.m_207136_() : var6.getClass().getSimpleName()) + "]";
                     var6 = var7.m_207056_();
                  }

                  HolderHolder var19 = (HolderHolder)var6;
                  var13 = var13 + var19.f_208636_().m_203543_().map(var0x -> " <" + var0x.m_135782_() + ">").orElse("");
                  var6 = (DensityFunction)var19.f_208636_().m_203334_();
               }
            }

            var4 = var5.m_207056_();
         }

         HolderHolder var15 = (HolderHolder)var4;
         var4 = (DensityFunction)var15.f_208636_().m_203334_();
      }
   }

   public static double[] density(RandomState var0, NoiseGeneratorSettings var1, int var2, int var3, DensityFunction var4) {
      NoiseSettings var5 = var1.f_64439_();
      int var6 = var5.m_189213_();
      int var7 = var5.m_189212_();
      NoiseChunk var8 = new NoiseChunk(
         1,
         var0,
         Math.floorDiv(var2, var6) * var6,
         Math.floorDiv(var3, var6) * var6,
         var5,
         BeardifierMarker.INSTANCE,
         var1,
         (var0x, var1x, var2x) -> new FluidStatus(-10000, Blocks.f_50016_.m_49966_()),
         Blender.m_190153_()
      );
      DensityFunction var9 = var4.m_207456_(var1x -> {
         try {
            return (DensityFunction)fxFHIhtvkx.invoke(var8, var1x);
         } catch (ReflectiveOperationException var3x) {
            throw new IllegalStateException(var3x);
         }
      });
      double[] var10 = new double[var5.f_64508_()];
      var8.m_188791_();
      var8.m_188749_(0);
      int var11 = Math.floorDiv(var5.f_158688_(), var7);

      for (int var12 = var5.f_64508_() / var7 - 1; var12 >= 0; var12--) {
         var8.m_188810_(var12, 0);

         for (int var13 = var7 - 1; var13 >= 0; var13--) {
            int var14 = (var11 + var12) * var7 + var13;
            var8.m_209191_(var14, (double)var13 / var7);
            var8.m_209230_(var2, (double)Math.floorMod(var2, var6) / var6);
            var8.m_209241_(var3, (double)Math.floorMod(var3, var6) / var6);
            var10[var14 - var5.f_158688_()] = var9.m_207386_(var8);
         }
      }

      var8.m_209248_();
      return var10;
   }
}
