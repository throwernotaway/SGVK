package mobius.seedgen.pc67daf3f;

import mobius.seedgen.p548468a6.CmwzuFwvVe;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate.Sampler;

final class COKWTYabJP {
   private static final int fqDYIBGWhP = 1024;
   private static final int fFBGDzwucL = 1023;
   private static final int fygqIXMHtI = 16;
   private final BiomeResolver source;
   private final Sampler climate;
   private final long[] keys = new long[1024];
   private final Holder<Biome>[] biomes = new Holder[1024];
   private final boolean fDpVyDRbBO;

   COKWTYabJP(BiomeResolver var1, Sampler var2, boolean var3) {
      this.source = var1;
      this.climate = var2;
      this.fDpVyDRbBO = var3;
   }

   boolean mhTyujPDOx() {
      return this.fDpVyDRbBO;
   }

   static boolean mVCrmnZqzm(BiomeSource var0) {
      for (Holder var2 : var0.m_207840_()) {
         if (var2.m_203543_().map(var0x -> !"minecraft".equals(var0x.m_135782_().m_135827_())).orElse(true)) {
            return true;
         }
      }

      return false;
   }

   Holder<Biome> miHHTPxtvS(int var1, int var2) {
      int var3 = this.fDpVyDRbBO ? CmwzuFwvVe.mAkgibdpVv(var1) : var1 >> 2;
      int var4 = this.fDpVyDRbBO ? CmwzuFwvVe.mAkgibdpVv(var2) : var2 >> 2;
      long var5 = (long)var3 << 32 ^ var4 & 4294967295L;
      int var7 = mSOzgAhOFq(var5) & 1023;
      Holder var8 = this.biomes[var7];
      if (var8 != null && this.keys[var7] == var5) {
         return var8;
      }

      Holder var9 = this.source.m_203407_(var3, 16, var4, this.climate);
      this.keys[var7] = var5;
      this.biomes[var7] = var9;
      return var9;
   }

   private static int mSOzgAhOFq(long var0) {
      long var2 = var0 * -49064778989728563L;
      var2 ^= var2 >>> 32;
      var2 *= -4265267296055464877L;
      return (int)(var2 ^ var2 >>> 32);
   }
}
