package mobius.seedgen.p548468a6;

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

public final class CSRsTBQtmZ {
   private static final int fFTNBcGlxG = 4096;
   private static final boolean faccDMRHQh = !"false".equals(System.getProperty("seedgen.climatetree"));
   private final MultiNoiseBiomeSource source;
   private final ThreadLocal<Object> fMKpqSrgXl;
   private final long[] fqJNJsQJxs;
   private final int[] first;
   private final int[] count;
   private final Object[] leaves;
   private final Holder<Biome>[] values;
   private final AtomicInteger flcMiNBhmd = new AtomicInteger();
   private volatile boolean fqiAQccmtJ;
   private final AtomicInteger fYlmgeKvVe = new AtomicInteger();
   private final AtomicInteger fcMKxlDAMP = new AtomicInteger();
   private static final Map<Object, Optional<CSRsTBQtmZ>> fTEtCrEclQ = Collections.synchronizedMap(new WeakHashMap<>());

   private CSRsTBQtmZ(MultiNoiseBiomeSource var1, RTree<?> var2) {
      this.source = var1;
      this.fMKpqSrgXl = var2.f_186911_;
      ArrayList var3 = new ArrayList();
      IdentityHashMap var4 = new IdentityHashMap();
      var3.add(var2.f_186910_);
      var4.put(var2.f_186910_, 0);
      ArrayList var5 = new ArrayList();

      for (int var6 = 0; var6 < var3.size(); var6++) {
         Object var7 = var3.get(var6);
         if (var7 instanceof SubTree var8) {
            var5.add(new int[]{var3.size(), var8.f_186965_.length});

            for (Node var12 : var8.f_186965_) {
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
      this.fqJNJsQJxs = new long[var13 * 14];
      this.first = new int[var13];
      this.count = new int[var13];
      this.leaves = new Object[var13];
      this.values = new Holder[var13];

      for (int var14 = 0; var14 < var13; var14++) {
         Object var15 = var3.get(var14);
         Parameter[] var16 = ((Node)var15).f_186956_;
         if (var16.length != 7) {
            throw new IllegalStateException("climate tree node with " + var16.length + " parameters");
         }

         for (int var17 = 0; var17 < 7; var17++) {
            this.fqJNJsQJxs[var14 * 14 + var17 * 2] = var16[var17].f_186813_();
            this.fqJNJsQJxs[var14 * 14 + var17 * 2 + 1] = var16[var17].f_186814_();
         }

         this.first[var14] = ((int[])var5.get(var14))[0];
         this.count[var14] = ((int[])var5.get(var14))[1];
         if (var15 instanceof Leaf var18) {
            this.leaves[var14] = var18;
            this.values[var14] = (Holder<Biome>)var18.f_186948_;
         }
      }
   }

   public static CSRsTBQtmZ shared(Object var0) {
      return fTEtCrEclQ.computeIfAbsent(var0, var0x -> Optional.ofNullable(of(var0x))).orElse(null);
   }

   static CSRsTBQtmZ of(Object var0) {
      if (faccDMRHQh && var0 != null && var0.getClass() == MultiNoiseBiomeSource.class) {
         try {
            if (!mcSjbaLVBO(MultiNoiseBiomeSource.class)
               && !mcSjbaLVBO(ParameterList.class)
               && !mcSjbaLVBO(RTree.class)
               && !mcSjbaLVBO(SubTree.class)
               && !mcSjbaLVBO(Leaf.class)
               && !mcSjbaLVBO(Node.class)) {
               MultiNoiseBiomeSource var1 = (MultiNoiseBiomeSource)var0;
               ParameterList var2 = var1.m_274409_();
               return new CSRsTBQtmZ(var1, var2.f_186847_);
            } else {
               SeedGenCore.LOGGER.info("SeedGen: a mod changes the biome search. Reading biomes from the game.");
               return null;
            }
         } catch (Throwable var3) {
            SeedGenCore.LOGGER.info("SGVK D0005 {}", var3.toString());
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean mcSjbaLVBO(Class<?> var0) {
      for (Method var4 : var0.getDeclaredMethods()) {
         if (var4.getName().indexOf(36) >= 0) {
            for (Annotation var8 : var4.getDeclaredAnnotations()) {
               if (var8.annotationType().getName().startsWith("org.spongepowered.asm.mixin.")) {
                  SeedGenCore.LOGGER.info("SGVK D0006 {} {} {}", new Object[]{var0.getSimpleName(), var4.getName(), var8});
                  return true;
               }
            }
         }
      }

      return false;
   }

   private long mdXQAsYYmD(int var1, long[] var2, long var3) {
      int var5 = var1 * 14;
      long var6 = 0L;

      for (int var8 = 0; var8 < 7; var8++) {
         long var9 = var2[var8];
         long var11 = var9 - this.fqJNJsQJxs[var5 + var8 * 2 + 1];
         long var13 = this.fqJNJsQJxs[var5 + var8 * 2] - var9;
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
         long var9 = var7 - this.fqJNJsQJxs[var3 + var6 * 2 + 1];
         long var11 = this.fqJNJsQJxs[var3 + var6 * 2] - var7;
         long var13 = var9 > 0L ? var9 : Math.max(var11, 0L);
         var4 += var13 * var13;
      }

      return var4;
   }

   public Holder<Biome> unique(Sampler var1, int var2, int var3, int var4, CSRsTBQtmZ.NrHMDGBpgI var5) {
      if (this.fqiAQccmtJ) {
         return null;
      }

      TargetPoint var6 = var1.m_183445_(var2, var3, var4);
      long[] var7 = var5.ftKfIJfAHv;
      var7[0] = var6.f_187003_();
      var7[1] = var6.f_187004_();
      var7[2] = var6.f_187005_();
      var7[3] = var6.f_187006_();
      var7[4] = var6.f_187007_();
      var7[5] = var6.f_187008_();
      var7[6] = 0L;
      var5.flAcdvdeQI = var5.faoqSWicKV >= 0 ? this.distance(var5.faoqSWicKV, var7) : Long.MAX_VALUE;
      var5.fzkCLkqltI = -1;
      var5.fryysWlNXt = false;
      if (this.count[0] == 0) {
         var5.fzkCLkqltI = 0;
      } else {
         this.visit(0, var5);
      }

      if (var5.fzkCLkqltI >= 0) {
         var5.faoqSWicKV = var5.fzkCLkqltI;
      }

      if (!var5.fryysWlNXt && var5.fzkCLkqltI >= 0) {
         return this.found(var5.fzkCLkqltI, var6, var1, var2, var3, var4);
      }

      if (SeedGenCore.LOGGER.isDebugEnabled()) {
         this.fYlmgeKvVe.incrementAndGet();
      }

      return null;
   }

   private Holder<Biome> found(int var1, TargetPoint var2, Sampler var3, int var4, int var5, int var6) {
      Holder var7 = this.values[var1];
      if (this.flcMiNBhmd.get() < 4096 && this.flcMiNBhmd.incrementAndGet() <= 4096) {
         Holder var8 = this.source.m_204269_(var3.m_183445_(var4, var5, var6));
         if (var8 != var7) {
            this.fqiAQccmtJ = true;
            SeedGenCore.LOGGER
               .info(
                  "SGVK D0007 {} {} {} {} {}",
                  new Object[]{var4, var5, var6, var7.m_203543_().map(Object::toString).orElse("?"), var8.m_203543_().map(Object::toString).orElse("?")}
               );
            return null;
         }
      }

      this.fMKpqSrgXl.set(this.leaves[var1]);
      return var7;
   }

   private void visit(int var1, CSRsTBQtmZ.NrHMDGBpgI var2) {
      int var3 = this.first[var1];
      int var4 = var3 + this.count[var1];
      long[] var5 = var2.ftKfIJfAHv;

      for (int var6 = var3; var6 < var4; var6++) {
         long var7 = this.mdXQAsYYmD(var6, var5, var2.flAcdvdeQI);
         if (var7 <= var2.flAcdvdeQI) {
            if (this.count[var6] == 0) {
               if (var7 >= var2.flAcdvdeQI && var2.fzkCLkqltI >= 0) {
                  var2.fryysWlNXt = true;
               } else {
                  var2.flAcdvdeQI = var7;
                  var2.fzkCLkqltI = var6;
                  var2.fryysWlNXt = false;
               }
            } else {
               this.visit(var6, var2);
            }
         }
      }
   }

   public static final class NrHMDGBpgI {
      long flAcdvdeQI;
      int fzkCLkqltI;
      boolean fryysWlNXt;
      int faoqSWicKV = -1;
      final long[] ftKfIJfAHv = new long[7];
   }
}
