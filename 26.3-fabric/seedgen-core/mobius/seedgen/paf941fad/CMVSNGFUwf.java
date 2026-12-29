package mobius.seedgen.paf941fad;

import java.lang.reflect.Method;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.levelgen.densityfunction.DensityBuffer;
import net.minecraft.world.level.levelgen.densityfunction.DensitySampler;
import net.minecraft.world.level.levelgen.densityfunction.DensityVolume;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import net.minecraft.world.level.levelgen.densityfunction.DensitySampler.Bound;

public final class CMVSNGFUwf implements DensitySampler {
   private final CsFjBlYQJR function;
   private final CMVSNGFUwf.NoNUyYWoiz ftIyOVoWfj = new CMVSNGFUwf.NoNUyYWoiz();

   public CMVSNGFUwf(CsFjBlYQJR var1) {
      this.function = var1;
   }

   public float sampleValue(SamplerContext var1, int var2, int var3, int var4) {
      this.ftIyOVoWfj.x = var2;
      this.ftIyOVoWfj.y = var3;
      this.ftIyOVoWfj.z = var4;
      return (float)this.function.compute(this.ftIyOVoWfj);
   }

   public void sampleVolume(SamplerContext var1, DensityBuffer var2, DensityVolume var3) {
      DensitySampler.sampleVolumeNaive(var1, var2, var3, this);
   }

   public static Sampler climate(CsFjBlYQJR var0, CsFjBlYQJR var1, CsFjBlYQJR var2, CsFjBlYQJR var3, CsFjBlYQJR var4, CsFjBlYQJR var5) {
      return new Sampler(mURhSCuJtd(var0), mURhSCuJtd(var1), mURhSCuJtd(var2), mURhSCuJtd(var3), mURhSCuJtd(var4), mURhSCuJtd(var5));
   }

   public static void seedLike(Sampler var0, Sampler var1) {
      try {
         Method var2 = var1.getClass().getMethod("fabric_getSeed");
         Method var3 = var0.getClass().getMethod("fabric_setSeed", long.class);
         var3.invoke(var0, var2.invoke(var1));
      } catch (NoSuchMethodException var4) {
      } catch (ReflectiveOperationException | RuntimeException var5) {
      }
   }

   private static Bound mURhSCuJtd(CsFjBlYQJR var0) {
      return new CMVSNGFUwf(var0).bind(SamplerContext.EMPTY_UNCACHED);
   }

   private static final class NoNUyYWoiz implements CsFjBlYQJR.NaKyUZJPwa {
      int x;
      int y;
      int z;

      @Override
      public int blockX() {
         return this.x;
      }

      @Override
      public int blockY() {
         return this.y;
      }

      @Override
      public int blockZ() {
         return this.z;
      }
   }
}
