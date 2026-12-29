package mobius.seedgen.pc67daf3f;

import com.mojang.serialization.Codec;
import java.util.SplittableRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate.Sampler;

final class CMIvQVsnCI extends BiomeSource {
   static final ThreadLocal<Sampler> FAST = new ThreadLocal<>();
   private static final int fufKSbfMOq = 64;
   private final BiomeSource real;
   private final AtomicInteger checked = new AtomicInteger();
   private volatile boolean wrong;

   CMIvQVsnCI(BiomeSource var1) {
      this.real = var1;
   }

   protected Codec<? extends BiomeSource> m_5820_() {
      throw new UnsupportedOperationException("not saved");
   }

   protected Stream<Holder<Biome>> m_274359_() {
      return this.real.m_207840_().stream();
   }

   public Holder<Biome> m_203407_(int var1, int var2, int var3, Sampler var4) {
      Sampler var5 = this.wrong ? null : FAST.get();
      if (var5 == null) {
         return this.real.m_203407_(var1, var2, var3, var4);
      }

      Holder var6 = this.real.m_203407_(var1, var2, var3, var5);
      if (this.checked.get() < 64 && this.checked.incrementAndGet() <= 64) {
         Holder var7 = this.real.m_203407_(var1, var2, var3, var4);
         if (!var7.equals(var6)) {
            this.wrong = true;
            SeedGenCore.LOGGER.warn("SGVK D0031 {} {} {}", new Object[]{var1, var2, var3});
            return var7;
         }
      }

      return var6;
   }

   static boolean same(Sampler var0, Sampler var1, long var2, int var4, int var5) {
      SplittableRandom var6 = new SplittableRandom(var2);

      for (int var7 = 0; var7 < 256; var7++) {
         int var8 = var6.nextInt(-8000, 8000);
         int var9 = var6.nextInt(var4 >> 2, (var5 >> 2) + 1);
         int var10 = var6.nextInt(-8000, 8000);
         if (!var0.m_183445_(var8, var9, var10).equals(var1.m_183445_(var8, var9, var10))) {
            return false;
         }
      }

      return true;
   }
}
