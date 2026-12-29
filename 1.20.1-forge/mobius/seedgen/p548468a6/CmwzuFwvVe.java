package mobius.seedgen.p548468a6;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.TheEndBiomeSource;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.levelgen.DensityFunction.SinglePointContext;

public final class CmwzuFwvVe {
   private static final boolean fnFTULVrVh = !"false".equals(System.getProperty("seedgen.chunkbiomes"));
   private static final Map<BiomeSource, List<Object[]>> fCnJEmihyi = new WeakHashMap<>();
   private static final boolean fmljOpyMYG = Boolean.getBoolean("seedgen.chunkbiomesprobe");

   private CmwzuFwvVe() {
   }

   public static boolean mMaizqXZpn(BiomeSource var0, Sampler... var1) {
      if (fnFTULVrVh && var0 != null && var0.getClass() == TheEndBiomeSource.class) {
         for (Sampler var5 : var1) {
            if (var5 != null && !mGyeAKCKsF(var0, var5)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean mGyeAKCKsF(BiomeSource var0, Sampler var1) {
      synchronized (fCnJEmihyi) {
         for (Object[] var4 : fCnJEmihyi.computeIfAbsent(var0, var0x -> new ArrayList<>())) {
            if (((WeakReference)var4[0]).get() == var1) {
               return (Boolean)var4[1];
            }
         }
      }

      boolean var10;
      try {
         if (fmljOpyMYG) {
            mEemyENZJq(var0, var1);
         }

         var10 = mXKpqiOTRv(var0, var1);
      } catch (RuntimeException var8) {
         var10 = false;
      }

      synchronized (fCnJEmihyi) {
         fCnJEmihyi.get(var0).add(new Object[]{new WeakReference<>(var1), var10});
         return var10;
      }
   }

   private static boolean mXKpqiOTRv(BiomeSource var0, Sampler var1) {
      for (int var2 = 0; var2 < 1024; var2++) {
         int var3 = var2 * 7919 % 4001 - 2000 + (var2 & 31) * 7;
         int var4 = var2 * 104729 % 3989 - 1994 - (var2 >> 5) * 5;

         for (int var8 : new int[]{0, 16}) {
            if (!var0.m_203407_(var3 << 2, var8, var4 << 2, var1).m_203565_(vanilla(var1, var3, var8 << 2, var4))) {
               return false;
            }
         }
      }

      for (int var9 = 0; var9 < 144; var9++) {
         int var10;
         int var11;
         if (var9 < 96) {
            var10 = var9 * 7919 % 4001 - 2000 + (var9 % 3 - 1) * 3 * var9;
            var11 = var9 * 104729 % 3989 - 1994 - (var9 % 5 - 2) * 2 * var9;
         } else if (var9 < 120) {
            var10 = 700 + var9 - 96;
            var11 = -650;
         } else {
            var10 = -540;
            var11 = 820 + var9 - 120;
         }

         if (!mJfkmWAFXw(var0, var1, var10, var11)) {
            return false;
         }
      }

      return true;
   }

   private static ResourceKey<Biome> vanilla(Sampler var0, int var1, int var2, int var3) {
      if ((long)var1 * var1 + (long)var3 * var3 <= 4096L) {
         return Biomes.f_48210_;
      } else {
         double var4 = var0.f_207848_().m_207386_(new SinglePointContext((var1 * 2 + 1) * 8, var2, (var3 * 2 + 1) * 8));
         if (var4 > 0.25) {
            return Biomes.f_48164_;
         } else if (var4 >= -0.0625) {
            return Biomes.f_48163_;
         } else {
            return var4 < -0.21875 ? Biomes.f_48162_ : Biomes.f_48165_;
         }
      }
   }

   private static void mEemyENZJq(BiomeSource var0, Sampler var1) {
      TreeMap var2 = new TreeMap();
      int var3 = 0;

      for (int var4 = 0; var4 < 4000; var4++) {
         int var5 = 70 + var4 % 64;
         int var6 = -2000 + var4 / 64 * 61;
         if (!mJfkmWAFXw(var0, var1, var5, var6)) {
            var3++;
         }

         var2.merge(
            var0.m_203407_(var5 << 2, 0, var6 << 2, var1).m_203543_().map(var0x -> var0x.m_135782_().toString()).orElse("[unregistered]"), 1, Integer::sum
         );
      }

      SeedGenCore.LOGGER.info("SGVK D0004 {} {}", var3, var2);
   }

   private static boolean mJfkmWAFXw(BiomeSource var0, Sampler var1, int var2, int var3) {
      int var4 = var2 << 2;
      int var5 = var3 << 2;
      Holder var6 = var0.m_203407_(var4, 0, var5, var1);

      for (int var10 : new int[]{-16, 16, 64}) {
         for (int var11 = 0; var11 < 4; var11++) {
            for (int var12 = 0; var12 < 4; var12++) {
               if (var0.m_203407_(var4 + var11, var10, var5 + var12, var1) != var6) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   public static int mAkgibdpVv(int var0) {
      return var0 >> 4 << 2;
   }
}
