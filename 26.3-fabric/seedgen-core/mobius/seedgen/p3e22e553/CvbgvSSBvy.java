package mobius.seedgen.p3e22e553;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.DynamicOps;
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
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.PositionalRandomFactory;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.XoroshiroRandomSource.XoroshiroPositionalRandomFactory;
import net.minecraft.world.level.levelgen.material.MaterialSystem;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.synth.Noise;

public final class CvbgvSSBvy {
   private static final String VANILLA = "minecraft";
   private static final Object fJiYNdeBVE = new Object();
   private static volatile Map<ResourceKey<Biome>, CvbgvSSBvy.NFpQJhoEqz> read = Map.of();
   private static volatile Map<ResourceKey<Biome>, CvbgvSSBvy.NFpQJhoEqz> exact = Map.of();
   public static final int DEEP = 256;
   private static final CvbgvSSBvy.NGzmqKIjeY fMZXaBBJdK = var0 -> true;
   private static final CvbgvSSBvy.NGzmqKIjeY fwxLmBUOVp = var0 -> false;
   private static volatile Map<ResourceKey<Biome>, CvbgvSSBvy.NFpQJhoEqz> live = Map.of();
   private static volatile Set<ResourceKey<Biome>> fqSsCkZhxG = Set.of();
   private static volatile boolean fymWHhoGTi;
   private static volatile Set<ResourceKey<Biome>> fFBShMMsjO = Set.of();
   private static volatile int fZhmvcZInR;
   private static final boolean fCYglKoOqz = !"off".equalsIgnoreCase(System.getProperty("seedgen.liveSurface", "on"));
   public static final int GATED = 0;
   public static final int READ = 1;
   public static final int LIVE = 2;
   private static final ThreadLocal<Integer> fFuXViRkzv = ThreadLocal.withInitial(() -> 0);
   private static final int fuXvRelvLd = 4;
   private static volatile Set<ResourceKey<Biome>> ffgRzeLDVF = Set.of();
   private static final Map<MaterialSystem, CvbgvSSBvy.NNBxnSumzY> ftYXebHDhU = Collections.synchronizedMap(new WeakHashMap<>());

   private CvbgvSSBvy() {
   }

   public static void candidate(int var0) {
      fFuXViRkzv.set(var0);
   }

   public static int candidate() {
      return fFuXViRkzv.get();
   }

   public static boolean covers(Holder<Biome> var0) {
      return ruleFor(var0) != null;
   }

   public static CvbgvSSBvy.NFpQJhoEqz ruleFor(Holder<Biome> var0) {
      ResourceKey var1 = (ResourceKey)var0.unwrapKey().orElse(null);
      if (var1 == null) {
         return null;
      }

      CvbgvSSBvy.NFpQJhoEqz var2 = live.get(var1);
      int var3 = fFuXViRkzv.get();
      return var2 == null || var3 != 2 && (var3 != 0 || !mLJbkmLsCb(var1)) ? read.get(var1) : var2;
   }

   private static boolean mLJbkmLsCb(ResourceKey<Biome> var0) {
      return fymWHhoGTi && "minecraft".equals(var0.identifier().getNamespace()) ? fFBShMMsjO.contains(var0) : !fqSsCkZhxG.contains(var0);
   }

   public static CvbgvSSBvy.NFpQJhoEqz forStride(CvbgvSSBvy.NFpQJhoEqz var0, Holder<Biome> var1, int var2) {
      if (var0 != null && var0.mCILCkaCGa() && var2 > 4 && fFuXViRkzv.get() == 0) {
         ResourceKey var3 = (ResourceKey)var1.unwrapKey().orElse(null);
         if (var3 == null) {
            return var0;
         }

         if (fymWHhoGTi && "minecraft".equals(var3.identifier().getNamespace())) {
            return read.get(var3);
         }

         CvbgvSSBvy.NFpQJhoEqz var4 = ffgRzeLDVF.contains(var3) ? read.get(var3) : null;
         return var4 != null ? var4 : var0;
      } else {
         return var0;
      }
   }

   public static void readWhenCoarse(Set<ResourceKey<Biome>> var0) {
      ffgRzeLDVF = Set.copyOf(var0);
      fZhmvcZInR++;
   }

   public static void readUnchecked(boolean var0) {
      fymWHhoGTi = var0;
      fZhmvcZInR++;
   }

   public static void liveChecked(Set<ResourceKey<Biome>> var0) {
      fFBShMMsjO = Set.copyOf(var0);
      fZhmvcZInR++;
   }

   public static CvbgvSSBvy.NFpQJhoEqz readRuleFor(Holder<Biome> var0) {
      return var0.unwrapKey().map(read::get).orElse(null);
   }

   public static CvbgvSSBvy.NFpQJhoEqz compiledRuleFor(Holder<Biome> var0) {
      return var0.unwrapKey().map(exact::get).orElse(null);
   }

   public static CvbgvSSBvy.NFpQJhoEqz exactRuleFor(Holder<Biome> var0) {
      ResourceKey var1 = (ResourceKey)var0.unwrapKey().orElse(null);
      if (var1 == null) {
         return null;
      }

      CvbgvSSBvy.NFpQJhoEqz var2 = fFuXViRkzv.get() == 1 ? null : live.get(var1);
      if (var2 != null && fFuXViRkzv.get() == 0 && fymWHhoGTi && "minecraft".equals(var1.identifier().getNamespace()) && !fFBShMMsjO.contains(var1)) {
         var2 = null;
      }

      return var2 != null ? var2 : exact.get(var1);
   }

   public static void useLive(CONoFhLJcr var0, Iterable<Holder<Biome>> var1) {
      if (fCYglKoOqz && var0 != null) {
         HashMap var2 = new HashMap<>(live);
         CvbgvSSBvy.NFpQJhoEqz var3 = new CvbgvSSBvy.NFpQJhoEqz(var0);

         for (Holder var5 : var1) {
            var5.unwrapKey().ifPresent(var2x -> var2.put(var2x, var3));
         }

         live = var2;
         fZhmvcZInR++;
      }
   }

   public static void letBack(Set<ResourceKey<Biome>> var0, Set<ResourceKey<Biome>> var1) {
      HashSet var2 = new HashSet<>(fqSsCkZhxG);
      var2.addAll(var0);
      var2.removeAll(var1);
      fqSsCkZhxG = Set.copyOf(var2);
      fZhmvcZInR++;
   }

   public static boolean live(Holder<Biome> var0) {
      return var0.unwrapKey().map(var0x -> live.containsKey(var0x) && mLJbkmLsCb((ResourceKey<Biome>)var0x)).orElse(false);
   }

   static void changed() {
      fZhmvcZInR++;
   }

   public static int generation() {
      return fZhmvcZInR << 2 | fFuXViRkzv.get();
   }

   public static void read(
      RegistryAccess var0, NoiseGeneratorSettings var1, RandomState var2, Iterable<Holder<Biome>> var3, int var4, int var5, ResourceKey<MaterialRule> var6
   ) {
      long var7 = System.nanoTime();
      HashSet var9 = new HashSet();

      for (Holder var11 : var3) {
         var11.unwrapKey().ifPresent(var9::add);
      }

      HashMap var35 = new HashMap<>(live);
      var35.keySet().removeAll(var9);
      live = var35;
      HashSet var36 = new HashSet<>(fqSsCkZhxG);
      var36.removeAll(var9);
      fqSsCkZhxG = Set.copyOf(var36);
      HashSet var12 = new HashSet<>(fFBShMMsjO);
      var12.removeAll(var9);
      fFBShMMsjO = Set.copyOf(var12);
      HashSet var13 = new HashSet<>(ffgRzeLDVF);
      var13.removeAll(var9);
      ffgRzeLDVF = Set.copyOf(var13);
      fZhmvcZInR++;
      CmgiubucuR var14 = new CmgiubucuR(var0);
      DynamicOps var15 = var14.ops();
      MaterialRule var16 = (MaterialRule)var1.materialRule().value();
      HashMap var17 = new HashMap();
      Function var18 = var3x -> var17.computeIfAbsent(
            CJzcvKreIJ.wrapped(var16) ? var3x : "", var3xx -> Optional.ofNullable(var14.rule(CJzcvKreIJ.forNamespace(var16, var3x)))
         )
         .orElse(null);
      JsonElement var19 = (JsonElement)var18.apply("minecraft");
      if (var19 != null) {
         JsonElement var20 = var6 == null ? null : CmgiubucuR.vanilla(var6);
         boolean var21 = var20 == null || !var20.equals(var19);
         CvbgvSSBvy.NPYLCazeRf var22 = new CvbgvSSBvy.NPYLCazeRf(var15, var2, var4, var5, var1.seaLevel());
         HashMap var23 = new HashMap<>(read);
         HashMap var24 = new HashMap<>(exact);
         int var25 = 0;
         int var26 = 0;
         int var27 = 0;
         Iterator var28 = var3.iterator();

         while (true) {
            Optional var29;
            boolean var30;
            CvbgvSSBvy.NCaCRCYUeD var31;
            while (true) {
               if (!var28.hasNext()) {
                  read = var23;
                  exact = var24;
                  if (var25 > 0 || var26 > 0) {
                     SeedGenCore.LOGGER
                        .info(
                           "SGVK D0012 {} {} {} {} {} {} {}",
                           new Object[]{
                              var25,
                              var27 > 0 ? ", " + var27 + " of them vanillas rewritten by a data pack" : "",
                              var22.nodes,
                              var22.noises.size(),
                              (System.nanoTime() - var7) / 1000000L,
                              var26 > 0 ? "; " + var26 + " left to the tables" : "",
                              var22.unknown.isEmpty() ? "" : "; types not understood: " + var22.unknown
                           }
                        );
                  }

                  return;
               }

               Holder var32 = (Holder)var28.next();
               var29 = var32.unwrapKey();
               if (!var29.isEmpty()) {
                  var23.remove(var29.get());
                  var24.remove(var29.get());
                  var30 = "minecraft".equals(((ResourceKey)var29.get()).identifier().getNamespace());

                  try {
                     JsonElement var33 = (JsonElement)var18.apply(((ResourceKey)var29.get()).identifier().getNamespace());
                     var31 = var33 == null ? null : var22.rule(var33, var32);
                     break;
                  } catch (RuntimeException var34) {
                     SeedGenCore.LOGGER.warn("SGVulkanite could not read the ground of {}: {}", ((ResourceKey)var29.get()).identifier(), var34.toString());
                  }
               }
            }

            if (var31 == null) {
               var26++;
            } else {
               var24.put((ResourceKey)var29.get(), new CvbgvSSBvy.NFpQJhoEqz(var31, var2.surfaceSystem()));
               if (var30) {
                  if (!var21) {
                     continue;
                  }

                  var27++;
               }

               var23.put((ResourceKey)var29.get(), new CvbgvSSBvy.NFpQJhoEqz(var31, var2.surfaceSystem()));
               var25++;
            }
         }
      }
   }

   static CvbgvSSBvy.NNBxnSumzY depthSeeds(MaterialSystem var0) {
      return ftYXebHDhU.computeIfAbsent(var0, CvbgvSSBvy::mhOVlchjKe);
   }

   private static CvbgvSSBvy.NNBxnSumzY mhOVlchjKe(MaterialSystem var0) {
      long[] var1 = var0.noiseRandom instanceof XoroshiroPositionalRandomFactory var2 && var2.getClass() == XoroshiroPositionalRandomFactory.class
         ? new long[]{var2.seedLo, var2.seedHi}
         : null;

      for (int var5 = 0; var1 != null && var5 < 256; var5++) {
         int var6 = (var5 * 7919 - 1000000) * 37;
         int var4 = (var5 * 104729 + 12345) * 13;
         if (mjMiweZRko(var0, var1, var6, var4) != var0.getSurfaceDepth(var6, var4)) {
            SeedGenCore.LOGGER.info("SGVK D0013 {} {}", var6, var4);
            var1 = null;
         }
      }

      return new CvbgvSSBvy.NNBxnSumzY(var0, var1);
   }

   static int surfaceDepthOf(CvbgvSSBvy.NNBxnSumzY var0, int var1, int var2) {
      return var0.seeds == null ? var0.system.getSurfaceDepth(var1, var2) : mjMiweZRko(var0.system, var0.seeds, var1, var2);
   }

   private static int mjMiweZRko(MaterialSystem var0, long[] var1, int var2, int var3) {
      double var4 = var0.surfaceNoise.get(var2, 0.0, var3);
      long var6 = Mth.getSeed(var2, 0, var3) ^ var1[0];
      long var8 = var1[1];
      if ((var6 | var8) == 0L) {
         var6 = -7046029254386353131L;
         var8 = 7640891576956012809L;
      }

      long var10 = Long.rotateLeft(var6 + var8, 17) + var6;
      return (int)(var4 * 2.75 + 3.0 + (var10 >>> 11) * 1.110223E-16F * 0.25);
   }

   public static final class NBVjbeLJVa {
      public BlockState top;
      public BlockState filler;
      public boolean fMAjZqqVmH;
      public boolean felqOWNful;
      public final BlockState[] flhzsaoUIZ = new BlockState[24];
      public int depth;
   }

   private interface NCaCRCYUeD {
      Object apply(CvbgvSSBvy.NJQqoZKreo var1);
   }

   public static final class NFpQJhoEqz {
      private final CvbgvSSBvy.NCaCRCYUeD root;
      private final MaterialSystem fbxKBLdtHR;
      private final CONoFhLJcr live;
      private final ThreadLocal<CvbgvSSBvy.NJQqoZKreo> fdwLdzxqDF = ThreadLocal.withInitial(CvbgvSSBvy.NJQqoZKreo::new);

      NFpQJhoEqz(CvbgvSSBvy.NCaCRCYUeD var1, MaterialSystem var2) {
         this.root = var1;
         this.fbxKBLdtHR = var2;
         this.live = null;
      }

      NFpQJhoEqz(CONoFhLJcr var1) {
         this.root = null;
         this.fbxKBLdtHR = null;
         this.live = var1;
      }

      public boolean mCILCkaCGa() {
         return this.live != null;
      }

      public boolean cover(Holder<Biome> var1, int var2, int var3, int var4, int var5, CvbgvSSBvy.NBVjbeLJVa var6) {
         if (this.live != null) {
            var6.depth = this.live.mkyGENfawt(var2, var3, var4, var5, var6.flhzsaoUIZ);
            var6.fMAjZqqVmH = false;
            var6.felqOWNful = false;
            var6.top = var6.depth > 0 ? var6.flhzsaoUIZ[0] : null;
            var6.filler = var6.depth > 1 ? var6.flhzsaoUIZ[1] : null;
            return var6.top != null;
         } else {
            var6.depth = 0;
            CvbgvSSBvy.NJQqoZKreo var7 = this.fdwLdzxqDF.get();
            var7.mrRcVbiudz(this.fbxKBLdtHR, var1, var2, var4, var5);
            var7.mxTZTiTUKG(var3, 1, 256);
            Object var8 = this.root == null ? null : this.root.apply(var7);
            var7.mxTZTiTUKG(var3 - 1, 2, 256);
            Object var9 = this.root == null ? null : this.root.apply(var7);
            var6.fMAjZqqVmH = var8 == CvbgvSSBvy.fJiYNdeBVE;
            var6.felqOWNful = var9 == CvbgvSSBvy.fJiYNdeBVE;
            var6.top = var8 instanceof BlockState var10 ? var10 : null;
            var6.filler = var9 instanceof BlockState var11 ? var11 : null;
            return var8 != null;
         }
      }

      public BlockState meHggNUWnL(Holder<Biome> var1, int var2, int var3, int var4, int var5, int var6, int var7) {
         return this.mfYCQQaSvr(var1, var2, var3, var4, var5, var6, var7, Integer.MIN_VALUE);
      }

      public BlockState mfYCQQaSvr(Holder<Biome> var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
         if (this.live != null) {
            return this.live.mnflbewBJH(var2, var3, var4, var5, var6, var7);
         }

         if (this.root == null) {
            return null;
         }

         CvbgvSSBvy.NJQqoZKreo var9 = this.fdwLdzxqDF.get();
         var9.mrRcVbiudz(this.fbxKBLdtHR, var1, var2, var4, var7);
         var9.mxTZTiTUKG(var3, var5, var6);
         var9.fXrllYuVZr = var8;

         try {
            return this.root.apply(var9) instanceof BlockState var10 ? var10 : null;
         } finally {
            var9.fXrllYuVZr = Integer.MIN_VALUE;
         }
      }
   }

   private interface NGzmqKIjeY {
      boolean test(CvbgvSSBvy.NJQqoZKreo var1);
   }

   private static final class NJQqoZKreo {
      MaterialSystem fNDcxoKSBu;
      Holder<Biome> fvkTnoZTZt;
      int x;
      int y;
      int z;
      int fgTEJNPfXR;
      int fIQgfxkiVl;
      int fsIOGWVjZf;
      int fXrllYuVZr = Integer.MIN_VALUE;
      private int fEAqGbrryu;
      private boolean fUzVWnkRbl;
      private double fjlFTxePsA;
      private boolean fWUKzFoaiJ;
      final MutableBlockPos pos = new MutableBlockPos();
      private CvbgvSSBvy.NNBxnSumzY depth;

      void mrRcVbiudz(MaterialSystem var1, Holder<Biome> var2, int var3, int var4, int var5) {
         if (var1 != this.fNDcxoKSBu || var3 != this.x || var4 != this.z) {
            this.fUzVWnkRbl = false;
            this.fWUKzFoaiJ = false;
         }

         this.fNDcxoKSBu = var1;
         this.fvkTnoZTZt = var2;
         this.x = var3;
         this.z = var4;
         this.fsIOGWVjZf = var5;
      }

      void mxTZTiTUKG(int var1, int var2, int var3) {
         this.y = var1;
         this.fgTEJNPfXR = var2;
         this.fIQgfxkiVl = var3;
      }

      int mkQJbvmgfa() {
         if (!this.fUzVWnkRbl) {
            if (this.depth == null || this.depth.system() != this.fNDcxoKSBu) {
               this.depth = CvbgvSSBvy.depthSeeds(this.fNDcxoKSBu);
            }

            this.fEAqGbrryu = CvbgvSSBvy.surfaceDepthOf(this.depth, this.x, this.z);
            this.fUzVWnkRbl = true;
         }

         return this.fEAqGbrryu;
      }

      double mLgNarwGto() {
         if (!this.fWUKzFoaiJ) {
            this.fjlFTxePsA = this.fNDcxoKSBu.getSurfaceSecondary(this.x, this.z);
            this.fWUKzFoaiJ = true;
         }

         return this.fjlFTxePsA;
      }
   }

   private record NNBxnSumzY(MaterialSystem system, long[] seeds) {
   }

   private static final class NPYLCazeRf {
      private final DynamicOps<JsonElement> ops;
      private final RandomState randomState;
      private final int minY;
      private final int height;
      private final int seaLevel;
      private final Map<JsonElement, BlockState> blocks = new IdentityHashMap<>();
      final Map<String, Noise> noises = new HashMap<>();
      private final Map<String, PositionalRandomFactory> randoms = new HashMap<>();
      final Set<String> unknown = new TreeSet<>();
      int nodes;

      NPYLCazeRf(DynamicOps<JsonElement> var1, RandomState var2, int var3, int var4, int var5) {
         this.ops = var1;
         this.randomState = var2;
         this.minY = var3;
         this.height = var4;
         this.seaLevel = var5;
      }

      CvbgvSSBvy.NCaCRCYUeD rule(JsonElement var1, Holder<Biome> var2) {
         if (var1 != null && var1.isJsonObject()) {
            this.nodes++;
            JsonObject var3 = var1.getAsJsonObject();
            String var4 = mIZpjJyEOO(var3, "type");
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
                  String var8 = var2.unwrapKey().map(var0 -> var0.identifier().getNamespace()).orElse("");
                  JsonElement var9 = var3.get("sources");
                  ArrayList var10 = new ArrayList();
                  if (var9 != null && var9.isJsonObject()) {
                     var10.add(this.rule(var9.getAsJsonObject().get(var8), var2));
                  }

                  var10.add(this.rule(var3.get("base"), var2));
                  return sequence(var10);
               case "minecraft:condition":
                  CvbgvSSBvy.NGzmqKIjeY var11 = this.test(var3.get("if_true"), var2);
                  if (var11 == CvbgvSSBvy.fwxLmBUOVp) {
                     return null;
                  } else {
                     CvbgvSSBvy.NCaCRCYUeD var16 = this.rule(var3.get("then_run"), var2);
                     if (var16 != null && var11 != CvbgvSSBvy.fMZXaBBJdK) {
                        return var2x -> var11.test(var2x) ? var16.apply(var2x) : null;
                     }

                     return var16;
                  }
               case "minecraft:block":
                  BlockState var12 = this.mjFnjwSEgF(var3.get("result_state"));
                  return var12 == null ? null : var1x -> var12;
               case "minecraft:bandlands":
                  return var0 -> CvbgvSSBvy.fJiYNdeBVE;
               default:
                  this.unknown.add(var4);
                  return null;
            }
         } else {
            return null;
         }
      }

      private static CvbgvSSBvy.NCaCRCYUeD sequence(List<CvbgvSSBvy.NCaCRCYUeD> var0) {
         var0.removeIf(Objects::isNull);
         if (var0.isEmpty()) {
            return null;
         }

         if (var0.size() == 1) {
            return (CvbgvSSBvy.NCaCRCYUeD)var0.get(0);
         }

         CvbgvSSBvy.NCaCRCYUeD[] var1 = var0.toArray(new CvbgvSSBvy.NCaCRCYUeD[0]);
         return var1x -> {
            for (CvbgvSSBvy.NCaCRCYUeD var5 : var1) {
               Object var6 = var5.apply(var1x);
               if (var6 != null) {
                  return var6;
               }
            }

            return null;
         };
      }

      CvbgvSSBvy.NGzmqKIjeY test(JsonElement var1, Holder<Biome> var2) {
         if (var1 != null && var1.isJsonObject()) {
            this.nodes++;
            JsonObject var3 = var1.getAsJsonObject();
            String var4 = mIZpjJyEOO(var3, "type");
            switch (var4) {
               case "minecraft:biome":
                  JsonElement var7 = var3.get("biome_is");

                  for (JsonElement var20 : var7 == null ? List.of() : (var7.isJsonArray() ? var7.getAsJsonArray() : List.of(var7))) {
                     if (var20.isJsonPrimitive() && muzipMWJji(var2, var20.getAsString())) {
                        return CvbgvSSBvy.fMZXaBBJdK;
                     }
                  }

                  return CvbgvSSBvy.fwxLmBUOVp;
               case "minecraft:not":
                  CvbgvSSBvy.NGzmqKIjeY var8 = this.test(var3.get("invert"), var2);
                  if (var8 == CvbgvSSBvy.fMZXaBBJdK) {
                     return CvbgvSSBvy.fwxLmBUOVp;
                  } else {
                     if (var8 == CvbgvSSBvy.fwxLmBUOVp) {
                        return CvbgvSSBvy.fMZXaBBJdK;
                     }

                     return var1x -> !var8.test(var1x);
                  }
               case "minecraft:noise_threshold":
                  Noise var9 = this.noise(mIZpjJyEOO(var3, "noise"));
                  if (var9 == null) {
                     return CvbgvSSBvy.fwxLmBUOVp;
                  }

                  double var10 = mwKAejnSou(var3, "min_threshold", Double.NEGATIVE_INFINITY);
                  double var12 = mwKAejnSou(var3, "max_threshold", Double.POSITIVE_INFINITY);
                  boolean var14 = bool(var3, "is_3d");
                  return var6 -> {
                     double var7x = var14 ? var9.get(var6.x, var6.y, var6.z) : var9.get(var6.x, 0.0, var6.z);
                     return var7x >= var10 && var7x <= var12;
                  };
               case "minecraft:y_above":
                  int var23 = this.anchor(var3.get("anchor"));
                  int var26 = mPXgDxBZxP(var3, "surface_depth_multiplier", 0);
                  boolean var29 = bool(var3, "add_stone_depth");
                  return var3x -> var3x.y + (var29 ? var3x.fgTEJNPfXR : 0) >= var23 + var3x.mkQJbvmgfa() * var26;
               case "minecraft:water":
                  int var22 = mPXgDxBZxP(var3, "offset", 0);
                  int var25 = mPXgDxBZxP(var3, "surface_depth_multiplier", 0);
                  boolean var28 = bool(var3, "add_stone_depth");
                  return var3x -> var3x.fsIOGWVjZf == Integer.MIN_VALUE
                     || var3x.y + (var28 ? var3x.fgTEJNPfXR : 0) >= var3x.fsIOGWVjZf + var22 + var3x.mkQJbvmgfa() * var25;
               case "minecraft:stone_depth":
                  int var21 = mPXgDxBZxP(var3, "offset", 0);
                  boolean var24 = bool(var3, "add_surface_depth");
                  int var27 = mPXgDxBZxP(var3, "secondary_depth_range", 0);
                  boolean var18 = "ceiling".equals(mIZpjJyEOO(var3, "surface_type"));
                  return var4x -> {
                     int var5 = var24 ? var4x.mkQJbvmgfa() : 0;
                     int var6 = var27 == 0 ? 0 : (int)Mth.map(var4x.mLgNarwGto(), -1.0, 1.0, 0.0, var27);
                     int var7x = var18 ? var4x.fIQgfxkiVl : var4x.fgTEJNPfXR;
                     return var7x <= 1 + var21 + var5 + var6;
                  };
               case "paper:optionally_flat_bedrock_condition_source":
               case "minecraft:vertical_gradient":
                  int var15 = this.anchor(var3.get("true_at_and_below"));
                  int var16 = this.anchor(var3.get("false_at_and_above"));
                  PositionalRandomFactory var17 = this.random(mIZpjJyEOO(var3, "random_name"));
                  return var3x -> {
                     if (var3x.y <= var15) {
                        return true;
                     } else if (var3x.y < var16 && var17 != null) {
                        double var4x = Mth.map(var3x.y, var15, var16, 1.0, 0.0);
                        return var17.at(var3x.x, var3x.y, var3x.z).nextFloat() < var4x;
                     } else {
                        return false;
                     }
                  };
               case "minecraft:temperature":
                  return var1x -> ((Biome)var1x.fvkTnoZTZt.value()).coldEnoughToSnow(var1x.pos.set(var1x.x, var1x.y, var1x.z), this.seaLevel);
               case "minecraft:hole":
                  return var0 -> var0.mkQJbvmgfa() <= 0;
               case "minecraft:above_preliminary_surface":
                  return var0 -> var0.fXrllYuVZr == Integer.MIN_VALUE || var0.y >= var0.fXrllYuVZr + var0.mkQJbvmgfa() - 8;
               case "minecraft:steep":
                  return CvbgvSSBvy.fwxLmBUOVp;
               default:
                  this.unknown.add(mIZpjJyEOO(var3, "type"));
                  return CvbgvSSBvy.fwxLmBUOVp;
            }
         } else {
            return CvbgvSSBvy.fwxLmBUOVp;
         }
      }

      private BlockState mjFnjwSEgF(JsonElement var1) {
         return var1 == null ? null : this.blocks.computeIfAbsent(var1, var1x -> (BlockState)BlockState.CODEC.parse(this.ops, var1x).result().orElse(null));
      }

      private static boolean muzipMWJji(Holder<Biome> var0, String var1) {
         boolean var2 = var1.startsWith("#");
         Identifier var3 = Identifier.tryParse(var2 ? var1.substring(1) : var1);
         if (var3 == null) {
            return false;
         } else {
            return var2 ? var0.is(TagKey.create(Registries.BIOME, var3)) : var0.is(var3);
         }
      }

      private Noise noise(String var1) {
         return this.noises.computeIfAbsent(var1, var1x -> {
            Identifier var2 = Identifier.tryParse(var1x);
            if (var2 == null) {
               return null;
            }

            try {
               return this.randomState.getOrCreateNoise(ResourceKey.create(Registries.NOISE, var2));
            } catch (RuntimeException var4) {
               return null;
            }
         });
      }

      private PositionalRandomFactory random(String var1) {
         return this.randoms.computeIfAbsent(var1, var1x -> {
            Identifier var2 = Identifier.tryParse(var1x);
            return var2 == null ? null : this.randomState.getOrCreateRandomFactory(var2);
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

      private static String mIZpjJyEOO(JsonObject var0, String var1) {
         JsonElement var2 = var0.get(var1);
         return var2 != null && var2.isJsonPrimitive() ? var2.getAsString() : "";
      }

      private static int mPXgDxBZxP(JsonObject var0, String var1, int var2) {
         JsonElement var3 = var0.get(var1);
         return var3 != null && var3.isJsonPrimitive() ? var3.getAsInt() : var2;
      }

      private static double mwKAejnSou(JsonObject var0, String var1, double var2) {
         JsonElement var4 = var0.get(var1);
         return var4 != null && var4.isJsonPrimitive() ? var4.getAsDouble() : var2;
      }

      private static boolean bool(JsonObject var0, String var1) {
         JsonElement var2 = var0.get(var1);
         return var2 != null && var2.isJsonPrimitive() && var2.getAsBoolean();
      }
   }
}
