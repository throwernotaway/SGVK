package mobius.seedgen.p3e22e553;

import java.lang.reflect.Proxy;
import java.util.List;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.EndSpikeFeature;
import net.minecraft.world.level.levelgen.feature.EndSpikeFeature.EndSpike;

public final class CtsoBAuAFD {
   private static final int fPCKNqUMMl = 60;
   private final int[] fTZUzdLcgj;
   private final int[] fSMFYwvWlq;
   private final int[] ftMLwYZZmk;
   private final int[] height;

   private CtsoBAuAFD(int[] var1, int[] var2, int[] var3, int[] var4) {
      this.fTZUzdLcgj = var1;
      this.fSMFYwvWlq = var2;
      this.ftMLwYZZmk = var3;
      this.height = var4;
   }

   private static Object mnWFdSXiCc(Class<?> var0) {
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

   public static CtsoBAuAFD forLevel(ServerLevel var0) {
      return fromSeed(var0.getSeed());
   }

   public static CtsoBAuAFD none() {
      return new CtsoBAuAFD(new int[0], new int[0], new int[0], new int[0]);
   }

   public static CtsoBAuAFD fromSeed(long var0) {
      try {
         WorldGenLevel var2 = (WorldGenLevel)Proxy.newProxyInstance(
            CtsoBAuAFD.class.getClassLoader(),
            new Class[]{WorldGenLevel.class},
            (var2x, var3x, var4x) -> "getSeed".equals(var3x.getName()) ? var0 : mnWFdSXiCc(var3x.getReturnType())
         );
         List var3 = EndSpikeFeature.getSpikesForLevel(var2);
         int var4 = var3.size();
         int[] var5 = new int[var4];
         int[] var6 = new int[var4];
         int[] var7 = new int[var4];
         int[] var8 = new int[var4];

         for (int var9 = 0; var9 < var4; var9++) {
            EndSpike var10 = (EndSpike)var3.get(var9);
            var5[var9] = var10.getCenterX();
            var6[var9] = var10.getCenterZ();
            var7[var9] = var10.getRadius() * var10.getRadius() + 1;
            var8[var9] = var10.getHeight();
         }

         return new CtsoBAuAFD(var5, var6, var7, var8);
      } catch (Throwable var11) {
         SeedGenCore.LOGGER.warn("SGVulkanite could not read the Ends spikes from the seed, so its pillars will not be drawn: {}", var11.toString());
         return new CtsoBAuAFD(new int[0], new int[0], new int[0], new int[0]);
      }
   }

   public int pillarTopAt(int var1, int var2) {
      if (var1 >= -60 && var1 <= 60 && var2 >= -60 && var2 <= 60) {
         for (int var3 = 0; var3 < this.fTZUzdLcgj.length; var3++) {
            int var4 = var1 - this.fTZUzdLcgj[var3];
            int var5 = var2 - this.fSMFYwvWlq[var3];
            if (var4 * var4 + var5 * var5 <= this.ftMLwYZZmk[var3]) {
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
