package mobius.sgvulkanite.compat.terraforged;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Random;
import mobius.seedgen.p3e22e553.CygqBurAyQ;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p9b923859.CPxCaHxYRh;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

public final class TerraForgedCompat {
   private static final String ULTRA = "com.pandaismyname1.ultraterraforged.";
   private static final String[] PACKAGES = new String[]{"raccoonman.reterraforged.", "etcodehome.freeterraforged.", "com.pandaismyname1.ultraterraforged."};
   private static final Map<Object, Double> COUNTED = Collections.synchronizedMap(new IdentityHashMap<>());

   private TerraForgedCompat() {
   }

   public static void register() {
   }

   private static double count(PlacementModifier var0) {
      String var1 = var0.getClass().getName();
      boolean var2 = false;

      for (String var6 : PACKAGES) {
         var2 |= var1.startsWith(var6);
      }

      if (!var2) {
         return Double.NaN;
      }

      Double var8 = COUNTED.get(var0);
      if (var8 != null) {
         return var8;
      }

      double var9;
      try {
         if (var1.endsWith(".LegacyCountExtraModifier")) {
            var9 = field(var0, "count") + field(var0, "extraChance") * field(var0, "extraCount");
         } else if (var1.endsWith(".DensityFilter")) {
            var9 = field(var0, "density");
         } else if (var1.endsWith(".FastPoissonModifier")) {
            var9 = poisson(var0);
         } else {
            var9 = Double.NaN;
         }
      } catch (ReflectiveOperationException | RuntimeException | LinkageError var7) {
         SGVulkanite.LOGGER.warn("SGVK D0104 {} {}", var1, var7.toString());
         var9 = Double.NaN;
      }

      COUNTED.put(var0, var9);
      return var9;
   }

   private static double field(Object var0, String var1) throws ReflectiveOperationException {
      Field var2 = var0.getClass().getDeclaredField(var1);
      var2.setAccessible(true);
      return ((Number)var2.get(var0)).doubleValue();
   }

   private static double poisson(Object var0) throws ReflectiveOperationException {
      Class var1 = var0.getClass();
      String var2 = var1.getPackageName();
      ClassLoader var3 = var1.getClassLoader();
      Method var4 = var1.getDeclaredMethod("getDensityNoise", int.class, ChunkPos.class, RandomState.class);
      var4.setAccessible(true);
      int var5 = 235757;
      Object var6 = var4.invoke(var0, var5, new ChunkPos(0, 0), null);
      Class var7 = Class.forName(var2 + ".FastPoissonContext", true, var3);
      Constructor var8 = null;

      for (Constructor var12 : var7.getDeclaredConstructors()) {
         if (var12.getParameterCount() == 4) {
            var8 = var12;
         }
      }

      var8.setAccessible(true);
      double[] var24 = new double[]{field(var0, "radius"), field(var0, "jitter"), field(var0, "scale")};
      Object[] var25 = new Object[4];

      for (int var26 = 0; var26 < 3; var26++) {
         Class var28 = var8.getParameterTypes()[var26];
         var25[var26] = var28 == int.class ? (int)var24[var26] : (float)var24[var26];
      }

      var25[3] = var6;
      Object var27 = var8.newInstance(var25);
      Class var29 = Class.forName(var2 + ".FastPoisson", true, var3);
      Class var13 = Class.forName(var2 + ".FastPoisson$Visitor", true, var3);
      Constructor var14 = var29.getDeclaredConstructor();
      var14.setAccessible(true);
      Object var15 = var14.newInstance();
      Method var16 = null;

      for (Method var20 : var29.getDeclaredMethods()) {
         if (var20.getName().equals("visit") && var20.getParameterCount() == 7 && !Modifier.isStatic(var20.getModifiers())) {
            var16 = var20;
         }
      }

      var16.setAccessible(true);
      long[] var30 = new long[1];
      Object var31 = Proxy.newProxyInstance(var3, new Class[]{var13}, (var1x, var2x, var3x) -> {
         if (var2x.getName().equals("visit")) {
            var30[0]++;
            return null;
         } else {
            return var2x.getName().equals("hashCode") ? System.identityHashCode(var1x) : (var2x.getName().equals("equals") ? var1x == var3x[0] : "counter");
         }
      });
      int var32 = 0;

      for (int var33 = 0; var33 < 16; var33++) {
         for (int var21 = 0; var21 < 16; var21++) {
            int var22 = var21 * 37 - 300;
            int var23 = var33 * 41 - 300;
            var16.invoke(var15, var5, var22, var23, new Random(1234L + var22 * 341873128712L + var23 * 132897987541L), var27, null, var31);
            var32++;
         }
      }

      double var34 = (double)var30[0] / var32;
      SGVulkanite.LOGGER.info("SGVK D0105 {} {}", field(var0, "radius"), String.format("%.2f", var34));
      return var34;
   }

   public static int worldReady(ServerLevel var0) {
      TerraForgedGround.worldReady(var0, null);
      if (var0 != null && !Boolean.getBoolean("sgvulkanite.terraforgedexact") && var0.getChunkSource().getGenerator() instanceof NoiseBasedChunkGenerator var1) {
         String var5;
         try {
            var5 = reads(((NoiseGeneratorSettings)var1.generatorSettings().value()).noiseRouter(), new IdentityHashMap<>(), 0);
         } catch (RuntimeException | LinkageError var4) {
            return -1;
         }

         TerraForgedGround.worldReady(var0, var5);
         if (var5 == null) {
            return -1;
         }

         int var3 = var5.equals("com.pandaismyname1.ultraterraforged.") ? Integer.getInteger("sgvulkanite.terraforgedquick", 2) : CPxCaHxYRh.foPtRrITXc;
         if (var3 < CPxCaHxYRh.foPtRrITXc) {
            SGVulkanite.LOGGER.info("SGVK D0106 {} {} {}", new Object[]{var3, 1 << var3, CPxCaHxYRh.foPtRrITXc});
         } else {
            SGVulkanite.LOGGER.info("SGVK D0107 {} {}", CPxCaHxYRh.foPtRrITXc, 1 << CPxCaHxYRh.foPtRrITXc);
         }

         return var3;
      } else {
         return -1;
      }
   }

   private static String reads(Object var0, Map<Object, Boolean> var1, int var2) {
      if (var0 != null && var2 <= 64 && var1.size() <= 20000 && var1.put(var0, Boolean.TRUE) == null) {
         Class var3 = var0.getClass();
         String var4 = var3.getName();

         for (String var8 : PACKAGES) {
            if (var4.startsWith(var8)) {
               return var8;
            }
         }

         if (var0 instanceof Holder var14) {
            return var14.isBound() ? reads(var14.value(), var1, var2 + 1) : null;
         } else if (var0 instanceof Object[] var13) {
            for (Object var21 : var13) {
               String var22 = reads(var21, var1, var2 + 1);
               if (var22 != null) {
                  return var22;
               }
            }

            return null;
         } else {
            if (!var4.startsWith("net.minecraft.") && !var4.startsWith("mobius.")) {
               return null;
            }

            for (Class var12 = var3; var12 != null && var12 != Object.class; var12 = var12.getSuperclass()) {
               for (Field var9 : var12.getDeclaredFields()) {
                  if (!Modifier.isStatic(var9.getModifiers()) && !var9.getType().isPrimitive()) {
                     try {
                        var9.setAccessible(true);
                        String var10 = reads(var9.get(var0), var1, var2 + 1);
                        if (var10 != null) {
                           return var10;
                        }
                     } catch (ReflectiveOperationException | RuntimeException var11) {
                     }
                  }
               }
            }

            return null;
         }
      } else {
         return null;
      }
   }

   static {
      CygqBurAyQ.MOD_COUNTS.add(TerraForgedCompat::count);
   }
}
