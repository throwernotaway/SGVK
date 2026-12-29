package mobius.seedgen.p53590c83;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.biome.Climate.Parameter;
import net.minecraft.world.level.biome.Climate.ParameterList;
import net.minecraft.world.level.biome.Climate.RTree;
import net.minecraft.world.level.biome.Climate.Sampler;
import net.minecraft.world.level.biome.Climate.TargetPoint;
import net.minecraft.world.level.biome.Climate.RTree.Leaf;
import net.minecraft.world.level.biome.Climate.RTree.Node;
import net.minecraft.world.level.biome.Climate.RTree.SubTree;

public final class CRBiqxhaSZ {
   private static final int fgkffrNiRx = 4096;
   private static final boolean fojDBZXssA = !"false".equals(System.getProperty("seedgen.climatetree"));
   private final MultiNoiseBiomeSource source;
   private final ThreadLocal<Object> fRmupanlkp;
   private final long[] flUGKsCGcw;
   private final int[] first;
   private final int[] count;
   private final Object[] leaves;
   private final Holder<Biome>[] values;
   private final AtomicInteger fJflJRwDeH = new AtomicInteger();
   private volatile boolean fVdKTStYyG;
   private final AtomicInteger fvHPzmHEAn = new AtomicInteger();
   private final AtomicInteger fVQDeqgwJZ = new AtomicInteger();
   private static final Map<Object, Optional<CRBiqxhaSZ>> frzSGEjOOh = Collections.synchronizedMap(new WeakHashMap<>());

   private CRBiqxhaSZ(MultiNoiseBiomeSource var1, RTree<?> var2) {
      this.source = var1;
      this.fRmupanlkp = var2.lastResult;
      ArrayList var3 = new ArrayList();
      IdentityHashMap var4 = new IdentityHashMap();
      var3.add(var2.root);
      var4.put(var2.root, 0);
      ArrayList var5 = new ArrayList();

      for (int var6 = 0; var6 < var3.size(); var6++) {
         Object var7 = var3.get(var6);
         if (var7 instanceof SubTree var8) {
            var5.add(new int[]{var3.size(), var8.children.length});

            for (Node var12 : var8.children) {
               var4.put(var12, var3.size());
               var3.add(var12);
            }
         } else {
            if (!(var7 instanceof Leaf)) {
               throw new IllegalStateException("unknown climate tree node " + var7.getClass().getName());
            }

            var5.add(new int[]{-1, 0});
         }
      }

      int var13 = var3.size();
      this.flUGKsCGcw = new long[var13 * 14];
      this.first = new int[var13];
      this.count = new int[var13];
      this.leaves = new Object[var13];
      this.values = new Holder[var13];

      for (int var14 = 0; var14 < var13; var14++) {
         Object var15 = var3.get(var14);
         Parameter[] var16 = ((Node)var15).parameterSpace;
         if (var16.length != 7) {
            throw new IllegalStateException("climate tree node with " + var16.length + " parameters");
         }

         for (int var17 = 0; var17 < 7; var17++) {
            this.flUGKsCGcw[var14 * 14 + var17 * 2] = var16[var17].min();
            this.flUGKsCGcw[var14 * 14 + var17 * 2 + 1] = var16[var17].max();
         }

         this.first[var14] = ((int[])var5.get(var14))[0];
         this.count[var14] = ((int[])var5.get(var14))[1];
         if (var15 instanceof Leaf var18) {
            this.leaves[var14] = var18;
            this.values[var14] = (Holder<Biome>)var18.value;
         }
      }
   }

   public static CRBiqxhaSZ shared(Object var0) {
      return frzSGEjOOh.computeIfAbsent(var0, var0x -> Optional.ofNullable(of(var0x))).orElse(null);
   }

   static CRBiqxhaSZ of(Object var0) {
      if (fojDBZXssA && var0 != null && var0.getClass() == MultiNoiseBiomeSource.class) {
         try {
            if (!mXpIsUeZXq(MultiNoiseBiomeSource.class)
               && !mXpIsUeZXq(ParameterList.class)
               && !mXpIsUeZXq(RTree.class)
               && !mXpIsUeZXq(SubTree.class)
               && !mXpIsUeZXq(Leaf.class)
               && !mXpIsUeZXq(Node.class)) {
               MultiNoiseBiomeSource var1 = (MultiNoiseBiomeSource)var0;
               ParameterList var2 = var1.parameters();
               return new CRBiqxhaSZ(var1, var2.index);
            } else {
               SeedGenCore.LOGGER.info("SeedGen: a mod changes the biome search. Reading biomes from the game.");
               return null;
            }
         } catch (Throwable var3) {
            SeedGenCore.LOGGER.info("SGVK D0006 {}", var3.toString());
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean mXpIsUeZXq(Class<?> var0) {
      for (Method var4 : var0.getDeclaredMethods()) {
         if (var4.getName().indexOf(36) >= 0) {
            for (Annotation var8 : var4.getDeclaredAnnotations()) {
               if (var8.annotationType().getName().startsWith("org.spongepowered.asm.mixin.")) {
                  SeedGenCore.LOGGER.info("SGVK D0007 {} {} {}", new Object[]{var0.getSimpleName(), var4.getName(), var8});
                  return true;
               }
            }
         }
      }

      return false;
   }

   private long mQjfaMqihc(int var1, long[] var2, long var3) {
      int var5 = var1 * 14;
      long var6 = 0L;

      for (int var8 = 0; var8 < 7; var8++) {
         long var9 = var2[var8];
         long var11 = var9 - this.flUGKsCGcw[var5 + var8 * 2 + 1];
         long var13 = this.flUGKsCGcw[var5 + var8 * 2] - var9;
         long var15 = var11 > 0L ? var11 : Math.max(var13, 0L);
         var6 += var15 * var15;
         if (var6 > var3) {
            return var6;
         }
      }

      return var6;
   }

   private long distance(int var1, long[] var2) {
      int var3 = var1 * 14;
      long var4 = 0L;

      for (int var6 = 0; var6 < 7; var6++) {
         long var7 = var2[var6];
         long var9 = var7 - this.flUGKsCGcw[var3 + var6 * 2 + 1];
         long var11 = this.flUGKsCGcw[var3 + var6 * 2] - var7;
         long var13 = var9 > 0L ? var9 : Math.max(var11, 0L);
         var4 += var13 * var13;
      }

      return var4;
   }

   public Holder<Biome> unique(Sampler var1, int var2, int var3, int var4, CRBiqxhaSZ.NugDiDuWcX var5) {
      if (this.fVdKTStYyG) {
         return null;
      }

      TargetPoint var6 = var1.sample(var2, var3, var4);
      long[] var7 = var5.fmLhKmlGbJ;
      var7[0] = var6.temperature();
      var7[1] = var6.humidity();
      var7[2] = var6.continentalness();
      var7[3] = var6.erosion();
      var7[4] = var6.depth();
      var7[5] = var6.weirdness();
      var7[6] = 0L;
      var5.fqgpanZmqe = var5.friJqBBULS >= 0 ? this.distance(var5.friJqBBULS, var7) : Long.MAX_VALUE;
      var5.fZIatuMOXK = -1;
      var5.faHGtDQCWu = false;
      if (this.count[0] == 0) {
         var5.fZIatuMOXK = 0;
      } else {
         this.visit(0, var5);
      }

      if (var5.fZIatuMOXK >= 0) {
         var5.friJqBBULS = var5.fZIatuMOXK;
      }

      if (!var5.faHGtDQCWu && var5.fZIatuMOXK >= 0) {
         return this.found(var5.fZIatuMOXK, var6, var1, var2, var3, var4);
      }

      if (SeedGenCore.LOGGER.isDebugEnabled()) {
         this.fvHPzmHEAn.incrementAndGet();
      }

      return null;
   }

   private Holder<Biome> found(int var1, TargetPoint var2, Sampler var3, int var4, int var5, int var6) {
      Holder var7 = this.values[var1];
      if (this.fJflJRwDeH.get() < 4096 && this.fJflJRwDeH.incrementAndGet() <= 4096) {
         Holder var8 = this.source.getNoiseBiome(var3.sample(var4, var5, var6));
         if (var8 != var7) {
            this.fVdKTStYyG = true;
            SeedGenCore.LOGGER
               .info(
                  "SGVK D0008 {} {} {} {} {}",
                  new Object[]{var4, var5, var6, var7.unwrapKey().map(Object::toString).orElse("?"), var8.unwrapKey().map(Object::toString).orElse("?")}
               );
            return null;
         }
      }

      this.fRmupanlkp.set(this.leaves[var1]);
      return var7;
   }

   private void visit(int var1, CRBiqxhaSZ.NugDiDuWcX var2) {
      int var3 = this.first[var1];
      int var4 = var3 + this.count[var1];
      long[] var5 = var2.fmLhKmlGbJ;

      for (int var6 = var3; var6 < var4; var6++) {
         long var7 = this.mQjfaMqihc(var6, var5, var2.fqgpanZmqe);
         if (var7 <= var2.fqgpanZmqe) {
            if (this.count[var6] == 0) {
               if (var7 >= var2.fqgpanZmqe && var2.fZIatuMOXK >= 0) {
                  var2.faHGtDQCWu = true;
               } else {
                  var2.fqgpanZmqe = var7;
                  var2.fZIatuMOXK = var6;
                  var2.faHGtDQCWu = false;
               }
            } else {
               this.visit(var6, var2);
            }
         }
      }
   }

   public static final class NugDiDuWcX {
      long fqgpanZmqe;
      int fZIatuMOXK;
      boolean faHGtDQCWu;
      int friJqBBULS = -1;
      final long[] fmLhKmlGbJ = new long[7];
   }
}
