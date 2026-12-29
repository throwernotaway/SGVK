package mobius.seedgen.pc67daf3f;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.function.Function;
import mobius.seedgen.core.SeedGenCore;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.PositionalRandomFactory;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.SurfaceSystem;
import net.minecraft.world.level.levelgen.SurfaceRules.RuleSource;
import net.minecraft.world.level.levelgen.XoroshiroRandomSource.XoroshiroPositionalRandomFactory;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

public final class CdgybSMueM {
   private static final String fUaSWtAvHF = "minecraft";
   private static final Object fLMjhBrrSS = new Object();
   private static volatile Map<ResourceKey<Biome>, CdgybSMueM.NRiCKSPyGn> read = Map.of();
   private static volatile Map<ResourceKey<Biome>, CdgybSMueM.NRiCKSPyGn> exact = Map.of();
   public static final int DEEP = 256;
   private static final CdgybSMueM.NYwzXPGjWF fxCXvwYvmS = var0 -> true;
   private static final CdgybSMueM.NYwzXPGjWF fWySkrMVKU = var0 -> false;
   private static volatile Map<ResourceKey<Biome>, CdgybSMueM.NRiCKSPyGn> live = Map.of();
   private static volatile Set<ResourceKey<Biome>> ftmvoXNFpC = Set.of();
   private static volatile boolean faAXkryaQa;
   private static volatile Set<ResourceKey<Biome>> fSPJvFCNzw = Set.of();
   private static volatile int fHMufpEitg;
   private static final boolean fedYCwijwL = !"off".equalsIgnoreCase(System.getProperty("seedgen.liveSurface", "on"));
   public static final int GATED = 0;
   public static final int READ = 1;
   public static final int LIVE = 2;
   private static final ThreadLocal<Integer> fPlARetkYa = ThreadLocal.withInitial(() -> 0);
   private static final int fMSkMoSXdU = 4;
   private static volatile Set<ResourceKey<Biome>> fwzsqLfbqj = Set.of();
   private static final Map<SurfaceSystem, CdgybSMueM.NZtDbwpqIp> fWnFknXWRW = Collections.synchronizedMap(new WeakHashMap<>());

   private CdgybSMueM() {
   }

   public static void candidate(int var0) {
      fPlARetkYa.set(var0);
   }

   public static int candidate() {
      return fPlARetkYa.get();
   }

   public static boolean covers(Holder<Biome> var0) {
      return ruleFor(var0) != null;
   }

   public static CdgybSMueM.NRiCKSPyGn ruleFor(Holder<Biome> var0) {
      ResourceKey var1 = (ResourceKey)var0.m_203543_().orElse(null);
      if (var1 == null) {
         return null;
      }

      CdgybSMueM.NRiCKSPyGn var2 = live.get(var1);
      int var3 = fPlARetkYa.get();
      return var2 == null || var3 != 2 && (var3 != 0 || !mbQVWHCJHB(var1)) ? read.get(var1) : var2;
   }

   private static boolean mbQVWHCJHB(ResourceKey<Biome> var0) {
      return faAXkryaQa && "minecraft".equals(var0.m_135782_().m_135827_()) ? fSPJvFCNzw.contains(var0) : !ftmvoXNFpC.contains(var0);
   }

   public static CdgybSMueM.NRiCKSPyGn forStride(CdgybSMueM.NRiCKSPyGn var0, Holder<Biome> var1, int var2) {
      if (var0 != null && var0.mHCRrOQAAX() && var2 > 4 && fPlARetkYa.get() == 0) {
         ResourceKey var3 = (ResourceKey)var1.m_203543_().orElse(null);
         if (var3 == null) {
            return var0;
         }

         if (faAXkryaQa && "minecraft".equals(var3.m_135782_().m_135827_())) {
            return read.get(var3);
         }

         CdgybSMueM.NRiCKSPyGn var4 = fwzsqLfbqj.contains(var3) ? read.get(var3) : null;
         return var4 != null ? var4 : var0;
      } else {
         return var0;
      }
   }

   public static void readWhenCoarse(Set<ResourceKey<Biome>> var0) {
      fwzsqLfbqj = Set.copyOf(var0);
      fHMufpEitg++;
   }

   public static void readUnchecked(boolean var0) {
      faAXkryaQa = var0;
      fHMufpEitg++;
   }

   public static void liveChecked(Set<ResourceKey<Biome>> var0) {
      fSPJvFCNzw = Set.copyOf(var0);
      fHMufpEitg++;
   }

   public static CdgybSMueM.NRiCKSPyGn readRuleFor(Holder<Biome> var0) {
      return var0.m_203543_().map(read::get).orElse(null);
   }

   public static CdgybSMueM.NRiCKSPyGn compiledRuleFor(Holder<Biome> var0) {
      return var0.m_203543_().map(exact::get).orElse(null);
   }

   public static CdgybSMueM.NRiCKSPyGn exactRuleFor(Holder<Biome> var0) {
      ResourceKey var1 = (ResourceKey)var0.m_203543_().orElse(null);
      if (var1 == null) {
         return null;
      }

      CdgybSMueM.NRiCKSPyGn var2 = fPlARetkYa.get() == 1 ? null : live.get(var1);
      if (var2 != null && fPlARetkYa.get() == 0 && faAXkryaQa && "minecraft".equals(var1.m_135782_().m_135827_()) && !fSPJvFCNzw.contains(var1)) {
         var2 = null;
      }

      return var2 != null ? var2 : exact.get(var1);
   }

   public static void useLive(CQQxfzzEEG var0, Iterable<Holder<Biome>> var1) {
      if (fedYCwijwL && var0 != null) {
         HashMap var2 = new HashMap<>(live);
         CdgybSMueM.NRiCKSPyGn var3 = new CdgybSMueM.NRiCKSPyGn(var0);

         for (Holder var5 : var1) {
            var5.m_203543_().ifPresent(var2x -> var2.put(var2x, var3));
         }

         live = var2;
         fHMufpEitg++;
      }
   }

   public static void letBack(Set<ResourceKey<Biome>> var0, Set<ResourceKey<Biome>> var1) {
      HashSet var2 = new HashSet<>(ftmvoXNFpC);
      var2.addAll(var0);
      var2.removeAll(var1);
      ftmvoXNFpC = Set.copyOf(var2);
      fHMufpEitg++;
   }

   public static boolean live(Holder<Biome> var0) {
      return var0.m_203543_().map(var0x -> live.containsKey(var0x) && mbQVWHCJHB((ResourceKey<Biome>)var0x)).orElse(false);
   }

   static void changed() {
      fHMufpEitg++;
   }

   public static int generation() {
      return fHMufpEitg << 2 | fPlARetkYa.get();
   }

   public static void read(
      RegistryAccess var0, NoiseGeneratorSettings var1, RandomState var2, Iterable<Holder<Biome>> var3, int var4, int var5, RuleSource var6
   ) {
      long var7 = System.nanoTime();
      HashSet var9 = new HashSet();

      for (Holder var11 : var3) {
         var11.m_203543_().ifPresent(var9::add);
      }

      HashMap var34 = new HashMap<>(live);
      var34.keySet().removeAll(var9);
      live = var34;
      HashSet var35 = new HashSet<>(ftmvoXNFpC);
      var35.removeAll(var9);
      ftmvoXNFpC = Set.copyOf(var35);
      HashSet var12 = new HashSet<>(fSPJvFCNzw);
      var12.removeAll(var9);
      fSPJvFCNzw = Set.copyOf(var12);
      HashSet var13 = new HashSet<>(fwzsqLfbqj);
      var13.removeAll(var9);
      fwzsqLfbqj = Set.copyOf(var13);
      fHMufpEitg++;
      RegistryOps var14 = RegistryOps.m_255058_(JsonOps.INSTANCE, var0);
      RuleSource var15 = CjeaXJZDRT.unwrap(var1.f_188871_());
      HashMap var16 = new HashMap();
      Function var17 = var3x -> var16.computeIfAbsent(
            CDmhXADREp.wrapped(var15) ? var3x : "",
            var3xx -> RuleSource.f_189682_
               .encodeStart(var14, CjeaXJZDRT.unwrap(CDmhXADREp.forNamespace(var15, var3x)))
               .resultOrPartial(var0xxx -> SeedGenCore.LOGGER.warn("SGVulkanite could not read this world's surface rule: {}", var0xxx))
         )
         .orElse(null);
      JsonElement var18 = (JsonElement)var17.apply("minecraft");
      if (var18 != null) {
         JsonElement var19 = var6 == null ? null : (JsonElement)RuleSource.f_189682_.encodeStart(var14, var6).result().orElse(null);
         boolean var20 = var19 == null || !var19.equals(var18);
         CdgybSMueM.NiWjkqkBSq var21 = new CdgybSMueM.NiWjkqkBSq(var14, var2, var4, var5, var1.f_64444_());
         HashMap var22 = new HashMap<>(read);
         HashMap var23 = new HashMap<>(exact);
         int var24 = 0;
         int var25 = 0;
         int var26 = 0;
         Iterator var27 = var3.iterator();

         while (true) {
            Optional var28;
            boolean var29;
            CdgybSMueM.NuFhCPSnBb var30;
            while (true) {
               if (!var27.hasNext()) {
                  read = var22;
                  exact = var23;
                  if (var24 > 0 || var25 > 0) {
                     SeedGenCore.LOGGER
                        .info(
                           "SGVK D0011 {} {} {} {} {} {} {}",
                           new Object[]{
                              var24,
                              var26 > 0 ? ", " + var26 + " of them vanillas rewritten by a data pack" : "",
                              var21.nodes,
                              var21.noises.size(),
                              (System.nanoTime() - var7) / 1000000L,
                              var25 > 0 ? "; " + var25 + " left to the tables" : "",
                              var21.unknown.isEmpty() ? "" : "; types not understood: " + var21.unknown
                           }
                        );
                  }

                  return;
               }

               Holder var31 = (Holder)var27.next();
               var28 = var31.m_203543_();
               if (!var28.isEmpty()) {
                  var22.remove(var28.get());
                  var23.remove(var28.get());
                  var29 = "minecraft".equals(((ResourceKey)var28.get()).m_135782_().m_135827_());

                  try {
                     JsonElement var32 = (JsonElement)var17.apply(((ResourceKey)var28.get()).m_135782_().m_135827_());
                     var30 = var32 == null ? null : var21.rule(var32, var31);
                     break;
                  } catch (RuntimeException var33) {
                     SeedGenCore.LOGGER.warn("SGVulkanite could not read the ground of {}: {}", ((ResourceKey)var28.get()).m_135782_(), var33.toString());
                  }
               }
            }

            if (var30 == null) {
               var25++;
            } else {
               var23.put((ResourceKey)var28.get(), new CdgybSMueM.NRiCKSPyGn(var30, var2.m_224580_()));
               if (var29) {
                  if (!var20) {
                     continue;
                  }

                  var26++;
               }

               var22.put((ResourceKey)var28.get(), new CdgybSMueM.NRiCKSPyGn(var30, var2.m_224580_()));
               var24++;
            }
         }
      }
   }

   static CdgybSMueM.NZtDbwpqIp depthSeeds(SurfaceSystem var0) {
      return fWnFknXWRW.computeIfAbsent(var0, CdgybSMueM::mKFmXCIosK);
   }

   private static CdgybSMueM.NZtDbwpqIp mKFmXCIosK(SurfaceSystem var0) {
      long[] var1 = var0.f_224635_ instanceof XoroshiroPositionalRandomFactory var2 && var2.getClass() == XoroshiroPositionalRandomFactory.class
         ? new long[]{var2.f_190123_, var2.f_190124_}
         : null;

      for (int var5 = 0; var1 != null && var5 < 256; var5++) {
         int var6 = (var5 * 7919 - 1000000) * 37;
         int var4 = (var5 * 104729 + 12345) * 13;
         if (mdBjaGcfxZ(var0, var1, var6, var4) != var0.m_189927_(var6, var4)) {
            SeedGenCore.LOGGER.info("SGVK D0012 {} {}", var6, var4);
            var1 = null;
         }
      }

      return new CdgybSMueM.NZtDbwpqIp(var0, var1);
   }

   static int surfaceDepthOf(CdgybSMueM.NZtDbwpqIp var0, int var1, int var2) {
      return var0.seeds == null ? var0.system.m_189927_(var1, var2) : mdBjaGcfxZ(var0.system, var0.seeds, var1, var2);
   }

   private static int mdBjaGcfxZ(SurfaceSystem var0, long[] var1, int var2, int var3) {
      double var4 = var0.f_189918_.m_75380_(var2, 0.0, var3);
      long var6 = Mth.m_14130_(var2, 0, var3) ^ var1[0];
      long var8 = var1[1];
      if ((var6 | var8) == 0L) {
         var6 = -7046029254386353131L;
         var8 = 7640891576956012809L;
      }

      long var10 = Long.rotateLeft(var6 + var8, 17) + var6;
      return (int)(var4 * 2.75 + 3.0 + (var10 >>> 11) * 1.110223E-16F * 0.25);
   }

   public static final class NRiCKSPyGn {
      private final CdgybSMueM.NuFhCPSnBb fhPBFedZOb;
      private final SurfaceSystem fvYKObrxDS;
      private final CQQxfzzEEG live;
      private final ThreadLocal<CdgybSMueM.NzdOrRrTUL> fanmaLGeLB = ThreadLocal.withInitial(CdgybSMueM.NzdOrRrTUL::new);

      NRiCKSPyGn(CdgybSMueM.NuFhCPSnBb var1, SurfaceSystem var2) {
         this.fhPBFedZOb = var1;
         this.fvYKObrxDS = var2;
         this.live = null;
      }

      NRiCKSPyGn(CQQxfzzEEG var1) {
         this.fhPBFedZOb = null;
         this.fvYKObrxDS = null;
         this.live = var1;
      }

      public boolean mHCRrOQAAX() {
         return this.live != null;
      }

      public boolean cover(Holder<Biome> var1, int var2, int var3, int var4, int var5, CdgybSMueM.NaOkNTrUGR var6) {
         if (this.live != null) {
            var6.depth = this.live.mDDAawgbdR(var2, var3, var4, var5, var6.fQIKJPcqzz);
            var6.ffMahVsQDf = false;
            var6.fXBqqgGOYd = false;
            var6.top = var6.depth > 0 ? var6.fQIKJPcqzz[0] : null;
            var6.filler = var6.depth > 1 ? var6.fQIKJPcqzz[1] : null;
            return var6.top != null;
         } else {
            var6.depth = 0;
            CdgybSMueM.NzdOrRrTUL var7 = this.fanmaLGeLB.get();
            var7.mGcXLyfhHn(this.fvYKObrxDS, var1, var2, var4, var5);
            var7.mDpxfXrjMA(var3, 1, 256);
            Object var8 = this.fhPBFedZOb == null ? null : this.fhPBFedZOb.apply(var7);
            var7.mDpxfXrjMA(var3 - 1, 2, 256);
            Object var9 = this.fhPBFedZOb == null ? null : this.fhPBFedZOb.apply(var7);
            var6.ffMahVsQDf = var8 == CdgybSMueM.fLMjhBrrSS;
            var6.fXBqqgGOYd = var9 == CdgybSMueM.fLMjhBrrSS;
            var6.top = var8 instanceof BlockState var10 ? var10 : null;
            var6.filler = var9 instanceof BlockState var11 ? var11 : null;
            return var8 != null;
         }
      }

      public BlockState mfmMOkSjTV(Holder<Biome> var1, int var2, int var3, int var4, int var5, int var6, int var7) {
         return this.mBRqbhxMMY(var1, var2, var3, var4, var5, var6, var7, Integer.MIN_VALUE);
      }

      public BlockState mBRqbhxMMY(Holder<Biome> var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
         if (this.live != null) {
            return this.live.mgyggvSUmo(var2, var3, var4, var5, var6, var7);
         }

         if (this.fhPBFedZOb == null) {
            return null;
         }

         CdgybSMueM.NzdOrRrTUL var9 = this.fanmaLGeLB.get();
         var9.mGcXLyfhHn(this.fvYKObrxDS, var1, var2, var4, var7);
         var9.mDpxfXrjMA(var3, var5, var6);
         var9.fETnfGBOkQ = var8;

         try {
            return this.fhPBFedZOb.apply(var9) instanceof BlockState var10 ? var10 : null;
         } finally {
            var9.fETnfGBOkQ = Integer.MIN_VALUE;
         }
      }
   }

   private interface NYwzXPGjWF {
      boolean test(CdgybSMueM.NzdOrRrTUL var1);
   }

   private record NZtDbwpqIp(SurfaceSystem system, long[] seeds) {
   }

   public static final class NaOkNTrUGR {
      public BlockState top;
      public BlockState filler;
      public boolean ffMahVsQDf;
      public boolean fXBqqgGOYd;
      public final BlockState[] fQIKJPcqzz = new BlockState[24];
      public int depth;
   }

   private static final class NiWjkqkBSq {
      private final RegistryOps<JsonElement> ops;
      private final RandomState randomState;
      private final int minY;
      private final int height;
      private final int seaLevel;
      private final Map<JsonElement, BlockState> blocks = new IdentityHashMap<>();
      final Map<String, NormalNoise> noises = new HashMap<>();
      private final Map<String, PositionalRandomFactory> randoms = new HashMap<>();
      final Set<String> unknown = new TreeSet<>();
      int nodes;

      NiWjkqkBSq(RegistryOps<JsonElement> var1, RandomState var2, int var3, int var4, int var5) {
         this.ops = var1;
         this.randomState = var2;
         this.minY = var3;
         this.height = var4;
         this.seaLevel = var5;
      }

      CdgybSMueM.NuFhCPSnBb rule(JsonElement var1, Holder<Biome> var2) {
         if (var1 != null && var1.isJsonObject()) {
            this.nodes++;
            JsonObject var3 = var1.getAsJsonObject();
            String var4 = mUPIqpRDfZ(var3, "type");
            switch (var4) {
               case "minecraft:sequence":
                  JsonElement var7 = var3.get("sequence");
                  if (var7 != null && var7.isJsonArray()) {
                     ArrayList var13 = new ArrayList();

                     for (JsonElement var15 : var7.getAsJsonArray()) {
                        var13.add(this.rule(var15, var2));
                     }

                     return sequence(var13);
                  } else {
                     return null;
                  }
               case "terrablender:merged":
                  String var8 = var2.m_203543_().map(var0 -> var0.m_135782_().m_135827_()).orElse("");
                  JsonElement var9 = var3.get("sources");
                  ArrayList var10 = new ArrayList();
                  if (var9 != null && var9.isJsonObject()) {
                     var10.add(this.rule(var9.getAsJsonObject().get(var8), var2));
                  }

                  var10.add(this.rule(var3.get("base"), var2));
                  return sequence(var10);
               case "minecraft:condition":
                  CdgybSMueM.NYwzXPGjWF var11 = this.test(var3.get("if_true"), var2);
                  if (var11 == CdgybSMueM.fWySkrMVKU) {
                     return null;
                  } else {
                     CdgybSMueM.NuFhCPSnBb var16 = this.rule(var3.get("then_run"), var2);
                     if (var16 != null && var11 != CdgybSMueM.fxCXvwYvmS) {
                        return var2x -> var11.test(var2x) ? var16.apply(var2x) : null;
                     }

                     return var16;
                  }
               case "minecraft:block":
                  BlockState var12 = this.mQFXHmxJYZ(var3.get("result_state"));
                  return var12 == null ? null : var1x -> var12;
               case "minecraft:bandlands":
                  return var0 -> CdgybSMueM.fLMjhBrrSS;
               default:
                  this.unknown.add(var4);
                  return null;
            }
         } else {
            return null;
         }
      }

      private static CdgybSMueM.NuFhCPSnBb sequence(List<CdgybSMueM.NuFhCPSnBb> var0) {
         var0.removeIf(Objects::isNull);
         if (var0.isEmpty()) {
            return null;
         }

         if (var0.size() == 1) {
            return (CdgybSMueM.NuFhCPSnBb)var0.get(0);
         }

         CdgybSMueM.NuFhCPSnBb[] var1 = var0.toArray(new CdgybSMueM.NuFhCPSnBb[0]);
         return var1x -> {
            for (CdgybSMueM.NuFhCPSnBb var5 : var1) {
               Object var6 = var5.apply(var1x);
               if (var6 != null) {
                  return var6;
               }
            }

            return null;
         };
      }

      CdgybSMueM.NYwzXPGjWF test(JsonElement var1, Holder<Biome> var2) {
         if (var1 != null && var1.isJsonObject()) {
            this.nodes++;
            JsonObject var3 = var1.getAsJsonObject();
            String var4 = mUPIqpRDfZ(var3, "type");
            switch (var4) {
               case "minecraft:biome":
                  JsonElement var7 = var3.get("biome_is");

                  for (JsonElement var19 : var7 == null ? List.of() : (var7.isJsonArray() ? var7.getAsJsonArray() : List.of(var7))) {
                     if (var19.isJsonPrimitive() && mItPXYfWMZ(var2, var19.getAsString())) {
                        return CdgybSMueM.fxCXvwYvmS;
                     }
                  }

                  return CdgybSMueM.fWySkrMVKU;
               case "minecraft:not":
                  CdgybSMueM.NYwzXPGjWF var8 = this.test(var3.get("invert"), var2);
                  if (var8 == CdgybSMueM.fxCXvwYvmS) {
                     return CdgybSMueM.fWySkrMVKU;
                  } else {
                     if (var8 == CdgybSMueM.fWySkrMVKU) {
                        return CdgybSMueM.fxCXvwYvmS;
                     }

                     return var1x -> !var8.test(var1x);
                  }
               case "minecraft:noise_threshold":
                  NormalNoise var9 = this.noise(mUPIqpRDfZ(var3, "noise"));
                  if (var9 == null) {
                     return CdgybSMueM.fWySkrMVKU;
                  }

                  double var10 = mOTdFCeKaz(var3, "min_threshold", Double.NEGATIVE_INFINITY);
                  double var12 = mOTdFCeKaz(var3, "max_threshold", Double.POSITIVE_INFINITY);
                  return var5 -> {
                     double var6 = var9.m_75380_(var5.x, 0.0, var5.z);
                     return var6 >= var10 && var6 <= var12;
                  };
               case "minecraft:y_above":
                  int var22 = this.anchor(var3.get("anchor"));
                  int var25 = mbhvoXoOHi(var3, "surface_depth_multiplier", 0);
                  boolean var28 = mQSlJTCnvF(var3, "add_stone_depth");
                  return var3x -> var3x.y + (var28 ? var3x.fihgCdkEEQ : 0) >= var22 + var3x.mUSCIeizKR() * var25;
               case "minecraft:water":
                  int var21 = mbhvoXoOHi(var3, "offset", 0);
                  int var24 = mbhvoXoOHi(var3, "surface_depth_multiplier", 0);
                  boolean var27 = mQSlJTCnvF(var3, "add_stone_depth");
                  return var3x -> var3x.fxwSGgTlzi == Integer.MIN_VALUE
                     || var3x.y + (var27 ? var3x.fihgCdkEEQ : 0) >= var3x.fxwSGgTlzi + var21 + var3x.mUSCIeizKR() * var24;
               case "minecraft:stone_depth":
                  int var20 = mbhvoXoOHi(var3, "offset", 0);
                  boolean var23 = mQSlJTCnvF(var3, "add_surface_depth");
                  int var26 = mbhvoXoOHi(var3, "secondary_depth_range", 0);
                  boolean var17 = "ceiling".equals(mUPIqpRDfZ(var3, "surface_type"));
                  return var4x -> {
                     int var5 = var23 ? var4x.mUSCIeizKR() : 0;
                     int var6 = var26 == 0 ? 0 : (int)Mth.m_144914_(var4x.mmOnTSgAjT(), -1.0, 1.0, 0.0, var26);
                     int var7x = var17 ? var4x.fliUxHhCFQ : var4x.fihgCdkEEQ;
                     return var7x <= 1 + var20 + var5 + var6;
                  };
               case "paper:optionally_flat_bedrock_condition_source":
               case "minecraft:vertical_gradient":
                  int var14 = this.anchor(var3.get("true_at_and_below"));
                  int var15 = this.anchor(var3.get("false_at_and_above"));
                  PositionalRandomFactory var16 = this.mFjbOYebEf(mUPIqpRDfZ(var3, "random_name"));
                  return var3x -> {
                     if (var3x.y <= var14) {
                        return true;
                     } else if (var3x.y < var15 && var16 != null) {
                        double var4x = Mth.m_144914_(var3x.y, var14, var15, 1.0, 0.0);
                        return var16.m_213715_(var3x.x, var3x.y, var3x.z).m_188501_() < var4x;
                     } else {
                        return false;
                     }
                  };
               case "minecraft:temperature":
                  return var0 -> ((Biome)var0.fmWGxlGzkd.m_203334_()).m_198904_(var0.pos.m_122178_(var0.x, var0.y, var0.z));
               case "minecraft:hole":
                  return var0 -> var0.mUSCIeizKR() <= 0;
               case "minecraft:above_preliminary_surface":
                  return var0 -> var0.fETnfGBOkQ == Integer.MIN_VALUE || var0.y >= var0.fETnfGBOkQ + var0.mUSCIeizKR() - 8;
               case "minecraft:steep":
                  return CdgybSMueM.fWySkrMVKU;
               default:
                  this.unknown.add(mUPIqpRDfZ(var3, "type"));
                  return CdgybSMueM.fWySkrMVKU;
            }
         } else {
            return CdgybSMueM.fWySkrMVKU;
         }
      }

      private BlockState mQFXHmxJYZ(JsonElement var1) {
         return var1 == null ? null : this.blocks.computeIfAbsent(var1, var1x -> (BlockState)BlockState.f_61039_.parse(this.ops, var1x).result().orElse(null));
      }

      private static boolean mItPXYfWMZ(Holder<Biome> var0, String var1) {
         boolean var2 = var1.startsWith("#");
         ResourceLocation var3 = ResourceLocation.m_135820_(var2 ? var1.substring(1) : var1);
         if (var3 == null) {
            return false;
         } else {
            return var2 ? var0.m_203656_(TagKey.m_203882_(Registries.f_256952_, var3)) : var0.m_203373_(var3);
         }
      }

      private NormalNoise noise(String var1) {
         return this.noises.computeIfAbsent(var1, var1x -> {
            ResourceLocation var2 = ResourceLocation.m_135820_(var1x);
            if (var2 == null) {
               return null;
            }

            try {
               return this.randomState.m_224560_(ResourceKey.m_135785_(Registries.f_256865_, var2));
            } catch (RuntimeException var4) {
               return null;
            }
         });
      }

      private PositionalRandomFactory mFjbOYebEf(String var1) {
         return this.randoms.computeIfAbsent(var1, var1x -> {
            ResourceLocation var2 = ResourceLocation.m_135820_(var1x);
            return var2 == null ? null : this.randomState.m_224565_(var2);
         });
      }

      private int anchor(JsonElement var1) {
         if (var1 != null && var1.isJsonObject()) {
            JsonObject var2 = var1.getAsJsonObject();
            if (var2.has("absolute")) {
               return var2.get("absolute").getAsInt();
            } else if (var2.has("above_bottom")) {
               return this.minY + var2.get("above_bottom").getAsInt();
            } else {
               return var2.has("below_top") ? this.minY + this.height - 1 - var2.get("below_top").getAsInt() : this.minY;
            }
         } else {
            return this.minY;
         }
      }

      private static String mUPIqpRDfZ(JsonObject var0, String var1) {
         JsonElement var2 = var0.get(var1);
         return var2 != null && var2.isJsonPrimitive() ? var2.getAsString() : "";
      }

      private static int mbhvoXoOHi(JsonObject var0, String var1, int var2) {
         JsonElement var3 = var0.get(var1);
         return var3 != null && var3.isJsonPrimitive() ? var3.getAsInt() : var2;
      }

      private static double mOTdFCeKaz(JsonObject var0, String var1, double var2) {
         JsonElement var4 = var0.get(var1);
         return var4 != null && var4.isJsonPrimitive() ? var4.getAsDouble() : var2;
      }

      private static boolean mQSlJTCnvF(JsonObject var0, String var1) {
         JsonElement var2 = var0.get(var1);
         return var2 != null && var2.isJsonPrimitive() && var2.getAsBoolean();
      }
   }

   private interface NuFhCPSnBb {
      Object apply(CdgybSMueM.NzdOrRrTUL var1);
   }

   private static final class NzdOrRrTUL {
      SurfaceSystem fLqStBdjeP;
      Holder<Biome> fmWGxlGzkd;
      int x;
      int y;
      int z;
      int fihgCdkEEQ;
      int fliUxHhCFQ;
      int fxwSGgTlzi;
      int fETnfGBOkQ = Integer.MIN_VALUE;
      private int fnPWLJsJqG;
      private boolean fizQVXfMKv;
      private double fBSJbHWIIa;
      private boolean fQvJmvLfPa;
      final MutableBlockPos pos = new MutableBlockPos();
      private CdgybSMueM.NZtDbwpqIp depth;

      void mGcXLyfhHn(SurfaceSystem var1, Holder<Biome> var2, int var3, int var4, int var5) {
         if (var1 != this.fLqStBdjeP || var3 != this.x || var4 != this.z) {
            this.fizQVXfMKv = false;
            this.fQvJmvLfPa = false;
         }

         this.fLqStBdjeP = var1;
         this.fmWGxlGzkd = var2;
         this.x = var3;
         this.z = var4;
         this.fxwSGgTlzi = var5;
      }

      void mDpxfXrjMA(int var1, int var2, int var3) {
         this.y = var1;
         this.fihgCdkEEQ = var2;
         this.fliUxHhCFQ = var3;
      }

      int mUSCIeizKR() {
         if (!this.fizQVXfMKv) {
            if (this.depth == null || this.depth.system() != this.fLqStBdjeP) {
               this.depth = CdgybSMueM.depthSeeds(this.fLqStBdjeP);
            }

            this.fnPWLJsJqG = CdgybSMueM.surfaceDepthOf(this.depth, this.x, this.z);
            this.fizQVXfMKv = true;
         }

         return this.fnPWLJsJqG;
      }

      double mmOnTSgAjT() {
         if (!this.fQvJmvLfPa) {
            this.fBSJbHWIIa = this.fLqStBdjeP.m_202189_(this.x, this.z);
            this.fQvJmvLfPa = true;
         }

         return this.fBSJbHWIIa;
      }
   }
}
