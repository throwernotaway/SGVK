package mobius.seedgen.pc67daf3f;

import java.lang.reflect.Proxy;
import java.util.List;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.SpikeFeature;
import net.minecraft.world.level.levelgen.feature.SpikeFeature.EndSpike;

public final class CHPOmrGmcY {
   private static final int fEAOOLUZVy = 60;
   private final int[] fKsGmEFlGX;
   private final int[] flvVAPwNHV;
   private final int[] fLFKqwsulJ;
   private final int[] height;

   private CHPOmrGmcY(int[] var1, int[] var2, int[] var3, int[] var4) {
      this.fKsGmEFlGX = var1;
      this.flvVAPwNHV = var2;
      this.fLFKqwsulJ = var3;
      this.height = var4;
   }

   private static Object mcuEIbRajF(Class<?> var0) {
      if (!var0.isPrimitive() || var0 == void.class) {
         return null;
      } else if (var0 == boolean.class) {
         return false;
      } else if (var0 == char.class) {
         return '\u0000';
      } else if (var0 == byte.class) {
         return (byte)0;
      } else if (var0 == short.class) {
         return (short)0;
      } else if (var0 == int.class) {
         return 0;
      } else {
         return var0 == long.class ? 0L : var0 == float.class ? 0.0 : 0.0;
      }
   }

   public static CHPOmrGmcY forLevel(ServerLevel var0) {
      return fromSeed(var0.m_7328_());
   }

   public static CHPOmrGmcY none() {
      return new CHPOmrGmcY(new int[0], new int[0], new int[0], new int[0]);
   }

   public static CHPOmrGmcY fromSeed(long var0) {
      try {
         WorldGenLevel var2 = (WorldGenLevel)Proxy.newProxyInstance(
            CHPOmrGmcY.class.getClassLoader(),
            new Class[]{WorldGenLevel.class},
            (var2x, var3x, var4x) -> var3x.getReturnType() == long.class && var3x.getParameterCount() == 0 ? var0 : mcuEIbRajF(var3x.getReturnType())
         );
         List var3 = SpikeFeature.m_66858_(var2);
         int var4 = var3.size();
         int[] var5 = new int[var4];
         int[] var6 = new int[var4];
         int[] var7 = new int[var4];
         int[] var8 = new int[var4];

         for (int var9 = 0; var9 < var4; var9++) {
            EndSpike var10 = (EndSpike)var3.get(var9);
            var5[var9] = var10.m_66886_();
            var6[var9] = var10.m_66893_();
            var7[var9] = var10.m_66896_() * var10.m_66896_() + 1;
            var8[var9] = var10.m_66899_();
         }

         return new CHPOmrGmcY(var5, var6, var7, var8);
      } catch (Throwable var11) {
         SeedGenCore.LOGGER.warn("SGVulkanite could not read the Ends spikes from the seed, so its pillars will not be drawn: {}", var11.toString());
         return new CHPOmrGmcY(new int[0], new int[0], new int[0], new int[0]);
      }
   }

   public int pillarTopAt(int var1, int var2) {
      if (var1 >= -60 && var1 <= 60 && var2 >= -60 && var2 <= 60) {
         for (int var3 = 0; var3 < this.fKsGmEFlGX.length; var3++) {
            int var4 = var1 - this.fKsGmEFlGX[var3];
            int var5 = var2 - this.flvVAPwNHV[var3];
            if (var4 * var4 + var5 * var5 <= this.fLFKqwsulJ[var3]) {
               return this.height[var3];
            }
         }

         return Integer.MIN_VALUE;
      } else {
         return Integer.MIN_VALUE;
      }
   }

   public boolean mayReach(int var1, int var2, int var3) {
      return var1 <= 60 && var1 + var3 > -60 && var2 <= 60 && var2 + var3 > -60;
   }
}
