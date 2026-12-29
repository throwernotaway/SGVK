package mobius.sgvulkanite.p3812cd76;

import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CBcyTPgcTE {
   private static final Logger fBxrrDBAvL = LoggerFactory.getLogger("SGVulkanite");
   private static final String fGsqwfxQMY = "mod.bluestaggo.modernerbeta.level.chunk.ModernBetaChunkGenerator";
   private static final Map<ChunkGenerator, Optional<CBcyTPgcTE>> fDIBsyllCw = Collections.synchronizedMap(new WeakHashMap<>());
   private static volatile CBcyTPgcTE.@Nullable NKypESGneQ last;
   private final ChunkGenerator generator;
   private final Supplier<Object> fzKMtLujpO;
   private final ThreadLocal<Object> fAUAIHRqYe;
   private final Method getHeight;
   private final int minY;
   private final int height;
   private final int fnxiegLYsk;
   private final BlockState fTyTZZmKyX;
   private final BlockState fwFePszYHr;
   private final @Nullable Method sampleColumn;
   private int fsDHAmJKtX;
   private int fSWgcGJEcs;
   private int fRseInLLWC;
   private int fVPLUwEiTu;
   private int fEVIVnmCRS;
   private int ftANnMNHSw;
   private CBcyTPgcTE.@Nullable NhQqyUbOGK injection;
   private CBcyTPgcTE.@Nullable Injector4 injector4;
   private @Nullable Method floorHeight;
   private @Nullable Object floorType;
   private CBcyTPgcTE.@Nullable NwQYBbGymh surface;
   private boolean fZcMCIhRjk;
   private final ThreadLocal<Long2LongOpenHashMap> fDNotztwgT = ThreadLocal.withInitial(Long2LongOpenHashMap::new);
   private final ThreadLocal<double[][]> fTxSPqTyVi = new ThreadLocal<>();
   private final ThreadLocal<long[]> fauBmjTaeX = ThreadLocal.withInitial(() -> new long[]{Long.MIN_VALUE, 0L, 0L, 0L, 0L});

   public boolean surfaceRules() {
      return this.fZcMCIhRjk;
   }

   private CBcyTPgcTE(ChunkGenerator var1, long var2) throws ReflectiveOperationException {
      this.generator = var1;
      boolean var4 = mUvjOGMNmD(var1);
      Object var5 = mnmvshbedB(var1.getClass(), "chunkProvider").get(var1);
      Class var6 = var1.getClass();
      Object var7 = mnmvshbedB(var6, "chunkSettings").get(var1);
      Object var8 = mnmvshbedB(var6, "presetRegistry").get(var1);
      Method var9 = moscGwaRmr(var7.getClass(), "mapPreset", 2);
      Function var10 = var0 -> {
         try {
            return moscGwaRmr(var0.getClass(), "chunkSettings", 0).invoke(var0);
         } catch (ReflectiveOperationException var2x) {
            throw new IllegalStateException(var2x);
         }
      };
      Object var11 = var9.invoke(var7, var8, var10);
      Object var12 = moscGwaRmr(var11.getClass(), "getProvider", 0).invoke(var11);
      ClassLoader var13 = var6.getClassLoader();
      Object var14 = Class.forName("mod.bluestaggo.modernerbeta.registry.ModernBetaRegistries", false, var13).getField("CHUNK").get(null);
      Object var15 = ((Registry)var14).m_7745_((ResourceLocation)var12);
      Method var16 = moscGwaRmr(var15.getClass(), "apply", 2);
      this.fzKMtLujpO = () -> {
         try {
            Object var5x = var16.invoke(var15, var1, var2);
            moscGwaRmr(var5x.getClass(), "initForestOctaveNoise", 0).invoke(var5x);
            return var5x;
         } catch (ReflectiveOperationException var6x) {
            throw new IllegalStateException(var6x);
         }
      };
      Object var17 = var4 ? var5 : this.fzKMtLujpO.get();
      this.getHeight = mNeGHGFKZU(var17.getClass(), "getHeight", LevelHeightAccessor.class, int.class, int.class, Types.class);
      this.minY = (Integer)mNeGHGFKZU(var17.getClass(), "getWorldMinY").invoke(var17);
      this.height = (Integer)mNeGHGFKZU(var17.getClass(), "getWorldHeight").invoke(var17);
      this.fAUAIHRqYe = var4 ? ThreadLocal.withInitial(() -> var5) : ThreadLocal.withInitial(this.fzKMtLujpO);
      this.fAUAIHRqYe.set(var17);
      this.fnxiegLYsk = var1.m_6337_();
      NoiseGeneratorSettings var18 = (NoiseGeneratorSettings)((NoiseBasedChunkGenerator)var1).m_224341_().m_203334_();
      this.fTyTZZmKyX = var18.f_64440_();
      this.fwFePszYHr = var18.f_64441_();
      Method var19 = null;

      try {
         boolean var20 = (Boolean)moscGwaRmr(var17.getClass(), "isDensityModified", 0).invoke(var17);
         if (!var20) {
            var19 = moscGwaRmr(var17.getClass(), "sampleNoiseColumn", 6);
            this.fsDHAmJKtX = mnmvshbedB(var17.getClass(), "noiseResolutionHorizontal").getInt(var17);
            this.fSWgcGJEcs = mnmvshbedB(var17.getClass(), "noiseResolutionVertical").getInt(var17);
            this.fRseInLLWC = mnmvshbedB(var17.getClass(), "noiseSizeX").getInt(var17);
            this.fVPLUwEiTu = mnmvshbedB(var17.getClass(), "noiseSizeY").getInt(var17);
            Object var21 = moscGwaRmr(var17.getClass(), "getNoiseSettings", 0).invoke(var17);
            int var22 = (Integer)moscGwaRmr(var21.getClass(), "getCellHeight", 0).invoke(var21);
            this.fEVIVnmCRS = Math.floorDiv((Integer)moscGwaRmr(var21.getClass(), "minY", 0).invoke(var21), var22);
            this.ftANnMNHSw = Math.floorDiv((Integer)moscGwaRmr(var21.getClass(), "height", 0).invoke(var21), var22);
            if (this.fsDHAmJKtX <= 0 || this.fSWgcGJEcs != var22 || this.ftANnMNHSw > this.fVPLUwEiTu) {
               var19 = null;
            }
         }
      } catch (ReflectiveOperationException | RuntimeException var28) {
         var19 = null;
      }

      this.sampleColumn = var19;

      try {
         Class var29 = Class.forName("mod.bluestaggo.modernerbeta.util.chunk.ChunkHeightmap$Type", false, var6.getClassLoader());
         this.floorType = var29.getField("SURFACE_FLOOR").get(null);
         this.floorHeight = mNeGHGFKZU(var17.getClass(), "getHeight", LevelHeightAccessor.class, int.class, int.class, var29);
      } catch (ReflectiveOperationException | RuntimeException var27) {
         this.floorHeight = null;
      }

      try {
         this.injection = new CBcyTPgcTE.NhQqyUbOGK(var1);
      } catch (ReflectiveOperationException | RuntimeException var26) {
         this.injection = null;

         try {
            this.injector4 = new CBcyTPgcTE.Injector4(var1);
         } catch (ReflectiveOperationException | RuntimeException var25) {
            fBxrrDBAvL.info("SGVK D0137 {} {}", var26.toString(), var25.toString());
         }
      }

      boolean var30 = false;

      try {
         var30 = (Boolean)mnmvshbedB(var1.getClass(), "useSurfaceRules").get(var1);
      } catch (ReflectiveOperationException | RuntimeException var24) {
         var30 = false;
      }

      this.fZcMCIhRjk = var30;

      try {
         this.surface = CBcyTPgcTE.NwQYBbGymh.of(var17);
      } catch (ReflectiveOperationException | RuntimeException var23) {
         fBxrrDBAvL.info("SGVK D0138 {}", var23.toString());
         this.surface = null;
      }
   }

   public Holder<Biome> injected(LevelHeightAccessor var1, Holder<Biome> var2, int var3, int var4, int var5, boolean var6) {
      CBcyTPgcTE.NhQqyUbOGK var7 = this.injection;
      if (var7 == null) {
         CBcyTPgcTE.Injector4 var15 = this.injector4;
         if (var15 == null) {
            return var2;
         }

         try {
            int[] var16 = this.mZkZUFmFAa(var1, var3, var5, var6);
            Object var10 = this.mzCjkqrtaz(var15, var15.fwXqZnKnOK.newInstance(var15.fsbadNxkQj, var16[0], var16[1]), var3, var4, var5);
            Optional var11 = (Optional)var15.fjzzyNfbpE.invoke(var15.ffTRyKEBEZ, var10, var3, var4, var5, null, var15.all);
            Holder var12 = (Holder)var11.orElse(null);
            return var12 == null ? var2 : var12;
         } catch (ReflectiveOperationException var13) {
            throw new IllegalStateException(var13);
         }
      } else {
         try {
            Object var8 = this.stepBiome(var7, var1, var2, var3, var4, var5, var6, var7.ffpVeNxNpF[1], true);
            Holder var9 = (Holder)var8;
            return var9 == null ? var2 : var9;
         } catch (ReflectiveOperationException var14) {
            throw new IllegalStateException(var14);
         }
      }
   }

   private Object mzCjkqrtaz(CBcyTPgcTE.Injector4 var1, Object var2, int var3, int var4, int var5) throws ReflectiveOperationException {
      return var1.setPosition.invoke(var2, (var3 << 2) + 2, var4 << 2, (var5 << 2) + 2);
   }

   private @Nullable Object stepBiome(
      CBcyTPgcTE.NhQqyUbOGK var1, LevelHeightAccessor var2, Object var3, int var4, int var5, int var6, boolean var7, Object var8, boolean var9
   ) throws ReflectiveOperationException {
      List var10 = var1.rules(var8);
      if (var10.isEmpty()) {
         return var9 ? this.previous(var1, var2, var3, var4, var5, var6, var7, var8, false) : null;
      }

      Object var11 = var1.fkpqqmEYfs.get();
      if (var1.needs.contains(var1.flyHsRxsQX)) {
         int[] var12 = this.mZkZUFmFAa(var2, var4, var6, var7);
         var1.setHeights.invoke(var11, var12[0], var12[1]);
      }

      var1.setBiome.invoke(var11, null);
      var1.fDyAfLMqEU.invoke(var11, var1.needs);
      var1.setPosition.invoke(var11, (var4 << 2) + 2, var5 << 2, (var6 << 2) + 2);
      var1.fBkMkkjBmR.invoke(var11, var2);
      Object var16 = null;

      for (Object var14 : var10) {
         if ((Boolean)var1.canFulfill.invoke(var14, var1.needs)) {
            if (((Set)var1.fhVzqTpUYr.invoke(var14)).contains(var1.fsstYpXBkI) && var1.getBiome.invoke(var11) == null) {
               var1.setBiome.invoke(var11, this.previous(var1, var2, var3, var4, var5, var6, var7, var8, true));
            }

            var1.initIfNeeded.invoke(var14);
            Object var15 = var1.apply.invoke(var14, var11, var4, var5, var6);
            if (var15 != null) {
               var1.setBiome.invoke(var11, var15);
               var16 = var15;
            }
         }
      }

      return var16 == null && var9 ? this.previous(var1, var2, var3, var4, var5, var6, var7, var8, false) : var16;
   }

   private @Nullable Object previous(
      CBcyTPgcTE.NhQqyUbOGK var1, LevelHeightAccessor var2, Object var3, int var4, int var5, int var6, boolean var7, Object var8, boolean var9
   ) throws ReflectiveOperationException {
      int var10 = ((Enum)var8).ordinal() - 1;
      if (var10 >= 0) {
         Object var11 = this.stepBiome(var1, var2, var3, var4, var5, var6, var7, var1.ffpVeNxNpF[var10], true);
         if (var11 != null || !var9) {
            return var11;
         }
      }

      return var9 ? var3 : null;
   }

   private int[] mZkZUFmFAa(LevelHeightAccessor var1, int var2, int var3, boolean var4) throws ReflectiveOperationException {
      int var5 = this.mbsvlykZmt(var1, var2, var3, var4, false);
      int var6 = Integer.MAX_VALUE;

      for (int var7 = -1; var7 <= 1; var7++) {
         for (int var8 = -1; var8 <= 1; var8++) {
            var6 = Math.min(var6, this.mbsvlykZmt(var1, var2 + var7, var3 + var8, var4, true));
         }
      }

      return new int[]{var5, var6};
   }

   private int mbsvlykZmt(LevelHeightAccessor var1, int var2, int var3, boolean var4, boolean var5) throws ReflectiveOperationException {
      Long2LongOpenHashMap var6 = this.fDNotztwgT.get();
      long var7 = ((long)var2 << 32 | var3 & 4294967295L) ^ (var4 ? 4611686018427387904L : 0L);
      long var9 = var6.getOrDefault(var7, Long.MIN_VALUE);
      if (var9 == Long.MIN_VALUE) {
         if (var6.size() > 65536) {
            var6.clear();
         }

         int[] var13 = var4 ? this.corner(var2 << 2, var3 << 2) : null;
         int var11;
         int var12;
         if (var13 != null) {
            var11 = var13[0];
            var12 = var13[2];
         } else {
            int var14 = (var2 << 2) + 2;
            int var15 = (var3 << 2) + 2;
            var11 = this.height(var1, var14, var15, Types.OCEAN_FLOOR_WG);
            var12 = this.floorHeight == null ? var11 : (Integer)this.floorHeight.invoke(this.fAUAIHRqYe.get(), var1, var14, var15, this.floorType);
         }

         var9 = (long)var11 << 32 | var12 & 4294967295L;
         var6.put(var7, var9);
      }

      return var5 ? (int)var9 : (int)(var9 >> 32);
   }

   public BlockState @Nullable [] surface(Holder<Biome> var1, int var2, int var3, int var4, boolean var5) {
      CBcyTPgcTE.NwQYBbGymh var6 = this.surface;
      if (var6 == null) {
         return null;
      }

      try {
         Object var7 = var6.fBAKfqpADh.invoke(var6.builder, var1);
         Object var8 = moscGwaRmr(var7.getClass(), "normal", 0).invoke(var7);
         if (var6.fvATJeXOOR && var4 >= this.fnxiegLYsk - 4 && var4 <= this.fnxiegLYsk + 1) {
            double var9 = (Double)var6.sample.invoke(var6.beachNoise, (double)(var2 * var6.fuDZheyHxW), (double)(var3 * var6.fuDZheyHxW), 0.0);
            double var11 = (Double)var6.sample.invoke(var6.beachNoise, (double)(var3 * var6.fogCRvSxrp), 109.0134, (double)(var2 * var6.fogCRvSxrp));
            if (var9 + 0.1 > 0.0) {
               var8 = moscGwaRmr(var7.getClass(), "beachSand", 0).invoke(var7);
            } else if (var11 + 0.1 > 3.0) {
               var8 = moscGwaRmr(var7.getClass(), "beachGravel", 0).invoke(var7);
            }
         }

         BlockState var14 = (BlockState)moscGwaRmr(var8.getClass(), "topBlock", 0).invoke(var8);
         BlockState var10 = (BlockState)moscGwaRmr(var8.getClass(), "fillerBlock", 0).invoke(var8);
         if (var5 && var4 < this.fnxiegLYsk - 1) {
            var14 = var6.frlpheSLDR && var4 < this.fnxiegLYsk - var6.fqecLawTAy - 3 ? Blocks.f_49994_.m_49966_() : var10;
         }

         return new BlockState[]{var14, var10};
      } catch (ReflectiveOperationException var13) {
         throw new IllegalStateException(var13);
      }
   }

   private int @Nullable [] corner(int var1, int var2) {
      if (this.sampleColumn != null && Math.floorMod(var1, this.fsDHAmJKtX) == 0 && Math.floorMod(var2, this.fsDHAmJKtX) == 0) {
         long var3 = (long)var1 << 32 | var2 & 4294967295L;
         long[] var5 = this.fauBmjTaeX.get();
         if (var5[0] == var3) {
            return new int[]{(int)var5[1], (int)var5[2], (int)var5[3], (int)var5[4]};
         }

         double[][] var6 = this.fTxSPqTyVi.get();
         if (var6 == null) {
            var6 = new double[][]{new double[this.fVPLUwEiTu + 1], new double[this.fVPLUwEiTu + 1]};
            this.fTxSPqTyVi.set(var6);
         }

         int var7 = Math.floorDiv(var1, 16);
         int var8 = Math.floorDiv(var2, 16);

         try {
            this.sampleColumn
               .invoke(
                  this.fAUAIHRqYe.get(),
                  var6[0],
                  var6[1],
                  var7 * this.fRseInLLWC,
                  var8 * this.fRseInLLWC,
                  (var1 - var7 * 16) / this.fsDHAmJKtX,
                  (var2 - var8 * 16) / this.fsDHAmJKtX
               );
         } catch (ReflectiveOperationException var22) {
            throw new IllegalStateException(var22);
         }

         double[] var9 = var6[1];
         int var10 = 32;
         int var11 = 32;
         int var12 = this.fEVIVnmCRS * this.fSWgcGJEcs;
         int var13 = var12 + this.ftANnMNHSw * this.fSWgcGJEcs;
         int var14 = var12;
         int var15 = Integer.MIN_VALUE;

         for (int var16 = 0; var16 < this.ftANnMNHSw; var16++) {
            for (int var17 = 0; var17 < this.fSWgcGJEcs; var17++) {
               int var18 = var17 + (var16 + this.fEVIVnmCRS) * this.fSWgcGJEcs;
               double var19 = Mth.m_14139_((double)var17 / this.fSWgcGJEcs, var9[var16], var9[var16 + 1]);
               boolean var21 = var19 > 0.0;
               if (var18 < this.fnxiegLYsk || var21) {
                  var11 = var18 + 1;
               }

               if (var21) {
                  var10 = var18 + 1;
                  if (var15 == Integer.MIN_VALUE) {
                     var15 = var18;
                  }
               }

               if (var21 && var14 == var12) {
                  var14 = var13;
               }

               if (!var21 && var14 == var13) {
                  var14 = var18;
               }
            }
         }

         if (var15 == Integer.MIN_VALUE) {
            var10 = this.minY;
            var11 = Math.max(this.minY, var11 == 32 ? this.minY : var11);
            var15 = Integer.MAX_VALUE;
         }

         var5[0] = var3;
         var5[1] = var10;
         var5[2] = var11;
         var5[3] = var14;
         var5[4] = var15;
         return new int[]{var10, var11, var14, var15};
      } else {
         return null;
      }
   }

   public String cornerCheck(LevelHeightAccessor var1) {
      if (this.sampleColumn == null) {
         return "no column path";
      }

      int var2 = 0;
      int var3 = 0;
      long var4 = System.nanoTime();

      for (int var6 = 0; var6 < 400; var6++) {
         int var7 = -3000 + var6 * 37 & ~(this.fsDHAmJKtX - 1);
         int var8 = 2000 - var6 * 53 & ~(this.fsDHAmJKtX - 1);
         int[] var9 = this.corner(var7, var8);

         for (Types var13 : new Types[]{Types.OCEAN_FLOOR_WG, Types.WORLD_SURFACE_WG}) {
            var3++;

            try {
               int var14 = (Integer)this.getHeight.invoke(this.fAUAIHRqYe.get(), var1, var7, var8, var13);
               var2 += (var13 == Types.OCEAN_FLOOR_WG ? var9[0] : var9[1]) != var14 ? 1 : 0;
            } catch (ReflectiveOperationException var15) {
               throw new IllegalStateException(var15);
            }
         }
      }

      long var17 = System.nanoTime() - var4;
      var4 = System.nanoTime();

      for (int var18 = 0; var18 < 400; var18++) {
         this.corner(10000 + var18 * 64 & ~(this.fsDHAmJKtX - 1), -7000 + var18 * 48 & ~(this.fsDHAmJKtX - 1));
      }

      return var2
         + " of "
         + var3
         + " differ, "
         + String.format(Locale.ROOT, "%.0f us a corner (%.0f w/ its heightmaps)", (System.nanoTime() - var4) / 400000.0, var17 / 400000.0);
   }

   public static @Nullable CBcyTPgcTE of(ChunkGenerator var0, long var1) {
      CBcyTPgcTE.NKypESGneQ var3 = last;
      if (var3 != null && var3.generator == var0) {
         return var3.columns;
      }

      CBcyTPgcTE var4 = null;
      if (var0.getClass().getName().equals("mod.bluestaggo.modernerbeta.level.chunk.ModernBetaChunkGenerator")) {
         var4 = fDIBsyllCw.computeIfAbsent(var0, var2 -> {
            try {
               return Optional.of(new CBcyTPgcTE(var2, var1));
            } catch (ReflectiveOperationException | RuntimeException | LinkageError var4x) {
               fBxrrDBAvL.warn("SGVK D0139 {}", var4x.toString());
               return Optional.empty();
            }
         }).orElse(null);
      }

      last = new CBcyTPgcTE.NKypESGneQ(var0, var4);
      return var4;
   }

   private static boolean mUvjOGMNmD(ChunkGenerator var0) {
      try {
         Object var1 = mnmvshbedB(var0.getClass(), "chunkProvider").get(var0);

         for (Class var2 = var1.getClass(); var2 != null; var2 = var2.getSuperclass()) {
            if (var2.getSimpleName().equals("ChunkProviderFinite")) {
               return true;
            }
         }

         return false;
      } catch (ReflectiveOperationException var3) {
         return false;
      }
   }

   public int height(LevelHeightAccessor var1, int var2, int var3, Types var4) {
      int[] var5 = var4 != Types.OCEAN_FLOOR_WG && var4 != Types.WORLD_SURFACE_WG ? null : this.corner(var2, var3);
      if (var5 != null) {
         return var5[3] == Integer.MAX_VALUE ? var1.m_141937_() : (var4 == Types.OCEAN_FLOOR_WG ? var5[0] : var5[1]);
      }

      int[] var6 = this.sampleColumn == null
         ? null
         : this.corner(Math.round((float)var2 / this.fsDHAmJKtX) * this.fsDHAmJKtX, Math.round((float)var3 / this.fsDHAmJKtX) * this.fsDHAmJKtX);
      if (var6 != null && var6[3] == Integer.MAX_VALUE) {
         return var1.m_141937_();
      }

      try {
         return (Integer)this.getHeight.invoke(this.fAUAIHRqYe.get(), var1, var2, var3, var4);
      } catch (ReflectiveOperationException var8) {
         throw new IllegalStateException(var8);
      }
   }

   public NoiseColumn column(LevelHeightAccessor var1, int var2, int var3) {
      int var4 = this.height(var1, var2, var3, Types.OCEAN_FLOOR_WG);
      int[] var5 = this.sampleColumn == null
         ? null
         : this.corner(Math.round((float)var2 / this.fsDHAmJKtX) * this.fsDHAmJKtX, Math.round((float)var3 / this.fsDHAmJKtX) * this.fsDHAmJKtX);
      int var6 = var5 == null ? this.minY : var5[3];
      BlockState var7 = Blocks.f_50016_.m_49966_();
      BlockState[] var8 = new BlockState[this.height];

      for (int var9 = 0; var9 < this.height; var9++) {
         int var10 = var9 + this.minY;
         var8[var9] = var10 <= var4 && var10 >= var6 ? this.fTyTZZmKyX : (var10 <= this.fnxiegLYsk && var10 > var4 ? this.fwFePszYHr : var7);
      }

      return new NoiseColumn(this.minY, var8);
   }

   private static Field mnmvshbedB(Class<?> var0, String var1) throws NoSuchFieldException {
      for (Class var2 = var0; var2 != null; var2 = var2.getSuperclass()) {
         try {
            Field var3 = var2.getDeclaredField(var1);
            var3.setAccessible(true);
            return var3;
         } catch (NoSuchFieldException var4) {
         }
      }

      throw new NoSuchFieldException(var0.getName() + "." + var1);
   }

   private static Method mNeGHGFKZU(Class<?> var0, String var1, Class<?>... var2) throws NoSuchMethodException {
      for (Class var3 = var0; var3 != null; var3 = var3.getSuperclass()) {
         try {
            Method var4 = var3.getDeclaredMethod(var1, var2);
            var4.setAccessible(true);
            return var4;
         } catch (NoSuchMethodException var5) {
         }
      }

      throw new NoSuchMethodException(var0.getName() + "." + var1);
   }

   private static Method moscGwaRmr(Class<?> var0, String var1, int var2) throws NoSuchMethodException {
      for (Class var3 = var0; var3 != null; var3 = var3.getSuperclass()) {
         for (Method var7 : var3.getDeclaredMethods()) {
            if (var7.getName().equals(var1) && var7.getParameterCount() == var2) {
               var7.setAccessible(true);
               return var7;
            }
         }
      }

      throw new NoSuchMethodException(var0.getName() + "." + var1);
   }

   private final class Injector4 {
      private final Object ffTRyKEBEZ;
      private final Method fjzzyNfbpE;
      private final Constructor<?> fwXqZnKnOK;
      private final Method setPosition;
      private final Object all;
      private final int fsbadNxkQj;

      Injector4(ChunkGenerator var2) throws ReflectiveOperationException {
         this.ffTRyKEBEZ = CBcyTPgcTE.moscGwaRmr(var2.getClass(), "getBiomeInjector", 0).invoke(var2);
         ClassLoader var3 = var2.getClass().getClassLoader();
         Class var4 = Class.forName("mod.bluestaggo.modernerbeta.level.biome.injector.BiomeInjectionRules$BiomeInjectionContext", false, var3);
         this.fwXqZnKnOK = var4.getConstructor(int.class, int.class, int.class);
         this.setPosition = CBcyTPgcTE.moscGwaRmr(var4, "setPosition", 3);
         Class var5 = Class.forName("mod.bluestaggo.modernerbeta.level.biome.injector.BiomeInjector$BiomeInjectionStep", false, var3);
         this.all = var5.getField("ALL").get(null);
         Method var6 = null;

         for (Method var10 : this.ffTRyKEBEZ.getClass().getDeclaredMethods()) {
            if (var10.getName().equals("getBiome") && var10.getParameterCount() == 6 && var10.getParameterTypes()[0] == var4) {
               var6 = var10;
            }
         }

         if (var6 == null) {
            throw new NoSuchMethodException("BiomeInjector.getBiome(context, ...)");
         }

         var6.setAccessible(true);
         this.fjzzyNfbpE = var6;
         this.fsbadNxkQj = var2.m_142062_();
      }
   }

   private record NKypESGneQ(ChunkGenerator generator, @Nullable CBcyTPgcTE columns) {
   }

   private final class NhQqyUbOGK {
      private final Object fZnNJUJTQW;
      private final Method fOTJgREhNa;
      private final Object[] ffpVeNxNpF;
      private final EnumSet<?> needs;
      private final Object flyHsRxsQX;
      private final Object fsstYpXBkI;
      private final Method canFulfill;
      private final Method fhVzqTpUYr;
      private final Method initIfNeeded;
      private final Method apply;
      private final Constructor<?> fsWNsGNUSn;
      private final Method setupContext;
      private final Method setHeights;
      private final Method setBiome;
      private final Method getBiome;
      private final Method fDyAfLMqEU;
      private final Method setPosition;
      private final Method fBkMkkjBmR;
      private final Object fBvSJqkndJ;
      private final ThreadLocal<Object> fkpqqmEYfs;
      private final Map<Object, List<?>> rules = new ConcurrentHashMap<>();

      NhQqyUbOGK(ChunkGenerator var2) throws ReflectiveOperationException {
         this.fBvSJqkndJ = var2.m_62218_();
         this.fZnNJUJTQW = CBcyTPgcTE.moscGwaRmr(this.fBvSJqkndJ.getClass(), "getBiomeInjectionHandler", 0).invoke(this.fBvSJqkndJ);
         ClassLoader var3 = var2.getClass().getClassLoader();
         Class var4 = Class.forName("mod.bluestaggo.modernerbeta.level.biome.injection.BiomeInjectionRule$Step", false, var3);
         this.ffpVeNxNpF = var4.getEnumConstants();
         Class var5 = Class.forName("mod.bluestaggo.modernerbeta.level.biome.injection.InjectionNeeds", false, var3);
         EnumSet var6 = (EnumSet)var5.getMethod("all").invoke(null);
         Object var7 = CBcyTPgcTE.moscGwaRmr(this.fBvSJqkndJ.getClass(), "getBiomeProvider", 0).invoke(this.fBvSJqkndJ);
         Class var8 = Class.forName("mod.bluestaggo.modernerbeta.api.level.biome.climate.ClimateSampler", false, var3);
         if (!var8.isInstance(var7)) {
            var6.remove(var5.getField("CLIMATE").get(null));
         }

         this.needs = var6;
         this.flyHsRxsQX = var5.getField("HEIGHTS").get(null);
         this.fsstYpXBkI = var5.getField("BIOMES").get(null);
         this.fOTJgREhNa = CBcyTPgcTE.moscGwaRmr(this.fZnNJUJTQW.getClass(), "getRulesForStep", 2);
         Class var9 = Class.forName("mod.bluestaggo.modernerbeta.level.biome.injection.BiomeInjectionRule", false, var3);
         this.canFulfill = CBcyTPgcTE.moscGwaRmr(var9, "canFulfill", 1);
         this.fhVzqTpUYr = CBcyTPgcTE.moscGwaRmr(var9, "needs", 0);
         this.initIfNeeded = CBcyTPgcTE.moscGwaRmr(var9, "initIfNeeded", 0);
         this.apply = CBcyTPgcTE.moscGwaRmr(var9, "apply", 4);
         Class var10 = Class.forName("mod.bluestaggo.modernerbeta.level.biome.injection.BiomeInjectionContext", false, var3);
         this.fsWNsGNUSn = var10.getConstructors()[0];
         this.setupContext = CBcyTPgcTE.moscGwaRmr(var10, "setupContext", 0);
         this.setHeights = CBcyTPgcTE.moscGwaRmr(var10, "setHeights", 2);
         this.setBiome = CBcyTPgcTE.moscGwaRmr(var10, "setBiome", 1);
         this.getBiome = CBcyTPgcTE.moscGwaRmr(var10, "getBiome", 0);
         this.fDyAfLMqEU = CBcyTPgcTE.moscGwaRmr(var10, "setFulfillableNeeds", 1);
         this.setPosition = CBcyTPgcTE.moscGwaRmr(var10, "setPosition", 3);
         this.fBkMkkjBmR = CBcyTPgcTE.moscGwaRmr(var10, "setupWorldGenContext", 1);
         this.fkpqqmEYfs = ThreadLocal.withInitial(() -> {
            try {
               Object var2x = this.fsWNsGNUSn.newInstance(var2, this.fBvSJqkndJ);
               this.setupContext.invoke(var2x);
               return var2x;
            } catch (ReflectiveOperationException var3x) {
               throw new IllegalStateException(var3x);
            }
         });
      }

      List<?> rules(Object var1) throws ReflectiveOperationException {
         List var2 = this.rules.get(var1);
         if (var2 == null) {
            var2 = (List)this.fOTJgREhNa.invoke(this.fZnNJUJTQW, var1, this.needs);
            this.rules.put(var1, var2);
         }

         return var2;
      }
   }

   private static final class NwQYBbGymh {
      private final Object fHuxWjabKO;
      private final Object fuikWhhwua;
      private final @Nullable Object beachNoise;
      private final Method sample;
      private final Object builder;
      private final Method fBAKfqpADh;
      private final boolean fvATJeXOOR;
      private final float fuDZheyHxW;
      private final float fogCRvSxrp;
      private final boolean frlpheSLDR;
      private final int fqecLawTAy;

      private NwQYBbGymh(Object var1, Object var2, @Nullable Object var3, Method var4, Object var5, Method var6) throws ReflectiveOperationException {
         this.fHuxWjabKO = var1;
         this.fuikWhhwua = var2;
         this.beachNoise = var3;
         this.sample = var4;
         this.builder = var5;
         this.fBAKfqpADh = var6;
         this.fvATJeXOOR = (Boolean)CBcyTPgcTE.moscGwaRmr(var2.getClass(), "generateBeaches", 0).invoke(var2) && var3 != null;
         this.fuDZheyHxW = (Float)CBcyTPgcTE.moscGwaRmr(var2.getClass(), "sandBeachScale", 0).invoke(var2);
         this.fogCRvSxrp = (Float)CBcyTPgcTE.moscGwaRmr(var2.getClass(), "gravelBeachScale", 0).invoke(var2);
         this.frlpheSLDR = (Boolean)CBcyTPgcTE.moscGwaRmr(var2.getClass(), "gravelOceanBed", 0).invoke(var2);
         int var7 = 7;

         try {
            var7 = (Integer)CBcyTPgcTE.moscGwaRmr(var2.getClass(), "gravelOceanBedDepth", 0).invoke(var2);
         } catch (NoSuchMethodException var9) {
            var7 = 7;
         }

         this.fqecLawTAy = var7;
      }

      static CBcyTPgcTE.@Nullable NwQYBbGymh of(Object var0) throws ReflectiveOperationException {
         if (!var0.getClass().getSimpleName().equals("ChunkProviderNoise3D")) {
            return null;
         }

         Object var1 = CBcyTPgcTE.mnmvshbedB(var0.getClass(), "surfaceProperties").get(var0);
         Object var2 = CBcyTPgcTE.mnmvshbedB(var0.getClass(), "beachOctaveNoise").get(var0);
         Method var3 = var2 == null ? null : var2.getClass().getMethod("sample", double.class, double.class, double.class);
         Object var4 = CBcyTPgcTE.mnmvshbedB(var0.getClass(), "surfaceBuilder").get(var0);
         Method var5 = CBcyTPgcTE.moscGwaRmr(var4.getClass(), "getSurfaceConfig", 1);
         return new CBcyTPgcTE.NwQYBbGymh(var0, var1, var2, var3, var4, var5);
      }
   }
}
