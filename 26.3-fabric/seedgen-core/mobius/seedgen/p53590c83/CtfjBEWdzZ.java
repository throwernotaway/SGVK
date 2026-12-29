package mobius.seedgen.p53590c83;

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
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.TheEndBiomeSource;
import net.minecraft.world.level.biome.Climate.Sampler;

public final class CtfjBEWdzZ {
   private static final boolean fnYMZtGYsK = !"false".equals(System.getProperty("seedgen.chunkbiomes"));
   private static final Map<BiomeSource, List<Object[]>> fulCJlivjx = new WeakHashMap<>();
   private static final boolean fHXfoNgBOQ = Boolean.getBoolean("seedgen.chunkbiomesprobe");

   private CtfjBEWdzZ() {
   }

   public static boolean mxAnRAjEGV(BiomeSource var0, Sampler... var1) {
      if (fnYMZtGYsK && var0 != null && var0.getClass() == TheEndBiomeSource.class) {
         for (Sampler var5 : var1) {
            if (var5 != null && !mPkknQvzuh(var0, var5)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean mPkknQvzuh(BiomeSource var0, Sampler var1) {
      synchronized (fulCJlivjx) {
         for (Object[] var4 : fulCJlivjx.computeIfAbsent(var0, var0x -> new ArrayList<>())) {
            if (((WeakReference)var4[0]).get() == var1) {
               return (Boolean)var4[1];
            }
         }
      }

      boolean var10;
      try {
         if (fHXfoNgBOQ) {
            mXEoFnpWsQ(var0, var1);
         }

         var10 = mFAXMwcRPI(var0, var1);
      } catch (RuntimeException var8) {
         var10 = false;
      }

      synchronized (fulCJlivjx) {
         fulCJlivjx.get(var0).add(new Object[]{new WeakReference<>(var1), var10});
         return var10;
      }
   }

   private static boolean mFAXMwcRPI(BiomeSource var0, Sampler var1) {
      for (int var2 = 0; var2 < 1024; var2++) {
         int var3 = var2 * 7919 % 4001 - 2000 + (var2 & 31) * 7;
         int var4 = var2 * 104729 % 3989 - 1994 - (var2 >> 5) * 5;

         for (int var8 : new int[]{0, 16}) {
            if (!var0.createResolver(var1).getNoiseBiome(var3 << 2, var8, var4 << 2).is(vanilla(var1, var3, var8 << 2, var4))) {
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

         if (!mLIZRMXmQQ(var0, var1, var10, var11)) {
            return false;
         }
      }

      return true;
   }

   private static ResourceKey<Biome> vanilla(Sampler var0, int var1, int var2, int var3) {
      if ((long)var1 * var1 + (long)var3 * var3 <= 4096L) {
         return Biomes.THE_END;
      } else {
         double var4 = var0.erosion().sampleValue((var1 * 2 + 1) * 8, var2, (var3 * 2 + 1) * 8);
         if (var4 > 0.25) {
            return Biomes.END_HIGHLANDS;
         } else if (var4 >= -0.0625) {
            return Biomes.END_MIDLANDS;
         } else {
            return var4 < -0.21875 ? Biomes.SMALL_END_ISLANDS : Biomes.END_BARRENS;
         }
      }
   }

   private static void mXEoFnpWsQ(BiomeSource var0, Sampler var1) {
      TreeMap var2 = new TreeMap();
      int var3 = 0;

      for (int var4 = 0; var4 < 4000; var4++) {
         int var5 = 70 + var4 % 64;
         int var6 = -2000 + var4 / 64 * 61;
         if (!mLIZRMXmQQ(var0, var1, var5, var6)) {
            var3++;
         }

         var2.merge(var0.createResolver(var1).getNoiseBiome(var5 << 2, 0, var6 << 2).getRegisteredName(), 1, Integer::sum);
      }

      SeedGenCore.LOGGER.info("SGVK D0005 {} {}", var3, var2);
   }

   private static boolean mLIZRMXmQQ(BiomeSource var0, Sampler var1, int var2, int var3) {
      int var4 = var2 << 2;
      int var5 = var3 << 2;
      BiomeResolver var6 = var0.createResolver(var1);
      Holder var7 = var6.getNoiseBiome(var4, 0, var5);

      for (int var11 : new int[]{-16, 16, 64}) {
         for (int var12 = 0; var12 < 4; var12++) {
            for (int var13 = 0; var13 < 4; var13++) {
               if (var6.getNoiseBiome(var4 + var12, var11, var5 + var13) != var7) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   public static int mvXGjXxrMr(int var0) {
      return var0 >> 4 << 2;
   }
}
