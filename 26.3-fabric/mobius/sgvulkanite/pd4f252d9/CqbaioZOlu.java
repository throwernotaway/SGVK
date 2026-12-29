package mobius.sgvulkanite.pd4f252d9;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.stream.JsonReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.JsonOps;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import mobius.seedgen.core.platform.Loader;
import mobius.seedgen.p3e22e553.CNhGsBuggU;
import mobius.seedgen.p3e22e553.CygqBurAyQ;
import mobius.seedgen.p3e22e553.CNhGsBuggU.NewgfpTsHH;
import mobius.seedgen.p3e22e553.CygqBurAyQ.ExtractedTree;
import mobius.sgvulkanite.p9defe60e.CnGVsaJpEC;
import mobius.sgvulkanite.pf1225590.CCIkTFzDrV;
import net.minecraft.commands.arguments.blocks.BlockStateParser;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.HolderLookup.RegistryLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.FlatLevelSource;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.flat.FlatLevelGeneratorSettings;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CqbaioZOlu {
   private static final Logger fygsOgQijB = LoggerFactory.getLogger("SGVulkanite");
   private static volatile Set<String> fidUYOjozh = Set.of();
   private static volatile @Nullable Map<String, List<Set<String>>> vanillaSteps;
   private static final Map<String, List<String>> fMCiepySZJ = new ConcurrentHashMap<>();
   private static final Map<String, List<CqbaioZOlu.Mix>> fAcEBpQGlB = new ConcurrentHashMap<>();
   private static volatile @Nullable Map<String, String> vanilla;
   private static volatile @Nullable Set<String> vanillaIds;
   private static final int fRCETOVLRL = 640;

   private CqbaioZOlu() {
   }

   public static String biomeOf(String var0) {
      int var1 = var0.indexOf(64);
      return var1 < 0 ? var0 : var0.substring(0, var1);
   }

   private static void mtgVVceQfS(CqbaioZOlu.Biome var0) {
      Identifier var1 = Identifier.parse(biomeOf(var0.id()));
      ResourceKey var2 = ResourceKey.create(Registries.BIOME, var1);
      int var3 = var0.id().indexOf(64);
      if (var3 < 0) {
         CygqBurAyQ.useExtracted(var2, var0.stampedPerChunk(), var0.trees(), var0.plants(), var0.near());
      } else {
         Block var4 = (Block)BuiltInRegistries.BLOCK.getValue(Identifier.parse(var0.id().substring(var3 + 1)));
         CygqBurAyQ.useExtractedMarked(var2, var4, var0.stampedPerChunk(), var0.trees(), var0.plants());
      }
   }

   public static Path folder() {
      String var0 = System.getProperty("sgvulkanite.rulesdir");
      return var0 != null ? Path.of(var0) : Loader.IT.configDir().resolve("sgvulkanite").resolve("rules");
   }

   public static String modOf(Identifier var0) {
      String var1 = var0.getNamespace();
      return Loader.IT.mod(var1).map(var1x -> var1 + "-" + var1x.version()).orElse(var1);
   }

   private static String mVDYDGmVLz(Holder<net.minecraft.world.level.biome.Biome> var0) {
      StringBuilder var1 = new StringBuilder();
      List var2 = ((net.minecraft.world.level.biome.Biome)var0.value()).getGenerationSettings().features();

      for (int var3 = 0; var3 < var2.size(); var3++) {
         if (CNhGsBuggU.LEARNED_STEPS.contains(var3)) {
            TreeSet var4 = new TreeSet();

            for (Holder var6 : (HolderSet)var2.get(var3)) {
               if (!CNhGsBuggU.underground((PlacedFeature)var6.value())) {
                  var4.add(var6.unwrapKey().map(var0x -> var0x.identifier().toString()).orElse("inline"));
               }
            }

            if (!var4.isEmpty()) {
               var1.append(var3).append(':').append(String.join(",", var4)).append(';');
            }
         }
      }

      return var1.toString();
   }

   private static String mqAFmEZXEn(String var0) {
      String var1 = Decoration.SURFACE_STRUCTURES.ordinal() + ":";
      StringBuilder var2 = new StringBuilder();

      for (String var6 : var0.split(";")) {
         if (!var6.isEmpty() && !var6.startsWith(var1)) {
            var2.append(var6).append(';');
         }
      }

      return var2.toString();
   }

   private static String mHHwlqadwI(String var0, String var1) {
      HashSet var2 = new HashSet<>(List.of(var0.split("[;,]")));
      HashSet var3 = new HashSet<>(List.of(var1.split("[;,]")));
      List var4 = var3.stream().filter(var1x -> !var2.contains(var1x)).sorted().limit(4L).toList();
      List var5 = var2.stream().filter(var1x -> !var3.contains(var1x)).sorted().limit(4L).toList();
      return "added " + var4 + ", gone " + var5;
   }

   public static String fingerprint(Holder<net.minecraft.world.level.biome.Biome> var0, @Nullable Registry<PlacedFeature> var1) {
      return fingerprint(var0, var1, false);
   }

   private static boolean sameFeatures(Holder<net.minecraft.world.level.biome.Biome> var0, @Nullable Registry<PlacedFeature> var1, String var2) {
      return fingerprint(var0, var1, false).equals(var2) || fingerprint(var0, var1, true).equals(var2);
   }

   private static String fingerprint(Holder<net.minecraft.world.level.biome.Biome> var0, @Nullable Registry<PlacedFeature> var1, boolean var2) {
      ArrayList var3 = new ArrayList();

      for (HolderSet var5 : ((net.minecraft.world.level.biome.Biome)var0.value()).getGenerationSettings().features()) {
         ArrayList var6 = new ArrayList();

         for (Holder var8 : var5) {
            var6.add(
               var8.unwrapKey()
                  .map(var0x -> var0x.identifier().toString())
                  .orElseGet(() -> var1 == null ? "inline" : String.valueOf(var1.getKey((PlacedFeature)var8.value())))
            );
         }

         var3.add(var6);
      }

      return fingerprintOf(var3, var2);
   }

   static String fingerprintOf(List<List<String>> var0, boolean var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = 0; var3 < var0.size(); var3++) {
         var2.append(var3).append(':');
         ArrayList var4 = new ArrayList((Collection)var0.get(var3));
         if (!var1) {
            Collections.sort(var4);
            var2.append("sets:");
         }

         for (String var6 : var4) {
            var2.append(var6).append(',');
         }

         var2.append(';');
      }

      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-1").digest(var2.toString().getBytes(StandardCharsets.UTF_8)), 0, 10);
      } catch (NoSuchAlgorithmException var7) {
         return Integer.toHexString(var2.toString().hashCode());
      }
   }

   public static void write(Path var0, String var1, Map<String, CqbaioZOlu.Biome> var2) throws IOException {
      JsonObject var3 = new JsonObject();
      var3.addProperty("mod", var1);
      var3.addProperty("format", 2);
      JsonObject var4 = new JsonObject();

      for (CqbaioZOlu.Biome var6 : new TreeMap(var2).values()) {
         JsonObject var7 = new JsonObject();
         var7.addProperty("fingerprint", var6.fingerprint());
         var7.addProperty("trees_per_chunk", var6.treesPerChunk());
         var7.addProperty("columns", var6.columns());
         if (!Double.isNaN(var6.stamped())) {
            var7.addProperty("cover", var6.cover());
            var7.addProperty("stamped_per_chunk", var6.stamped());
         }

         if (var6.near()) {
            var7.addProperty("stamped_near", true);
         }

         JsonArray var8 = new JsonArray();

         for (ExtractedTree var10 : var6.trees()) {
            ArrayList var11 = new ArrayList();
            JsonArray var12 = new JsonArray();
            BlockPos var13 = (BlockPos)var10.positions().getFirst();

            for (int var14 = 0; var14 < var10.positions().size(); var14++) {
               String var15 = mPjWxkOHMH((BlockState)var10.states().get(var14));
               int var16 = var11.indexOf(var15);
               if (var16 < 0) {
                  var16 = var11.size();
                  var11.add(var15);
               }

               BlockPos var17 = (BlockPos)var10.positions().get(var14);
               var12.add(var17.getX() - var13.getX());
               var12.add(var17.getY() - var13.getY());
               var12.add(var17.getZ() - var13.getZ());
               var12.add(var16);
            }

            JsonObject var22 = new JsonObject();
            JsonArray var23 = new JsonArray();

            for (BlockPos var26 : var10.rooted()) {
               var23.add(var26.getX() - var13.getX());
               var23.add(var26.getY() - var13.getY());
               var23.add(var26.getZ() - var13.getZ());
            }

            var22.add("rooted", var23);
            if (var10.lift() > 0) {
               var22.addProperty("lift", var10.lift());
            }

            JsonArray var25 = new JsonArray();
            var11.forEach(var25::add);
            var22.add("palette", var25);
            var22.add("blocks", var12);
            var8.add(var22);
         }

         var7.add("trees", var8);
         JsonObject var21 = new JsonObject();
         var6.plants().forEach((var1x, var2x) -> var21.addProperty(mPjWxkOHMH(var1x), var2x));
         var7.add("plants", var21);
         var4.add(mpYqrBBkBB(var6), var7);
      }

      var3.add("biomes", var4);
      Files.createDirectories(var0.getParent());

      try (OutputStreamWriter var20 = new OutputStreamWriter(new GZIPOutputStream(Files.newOutputStream(var0)), StandardCharsets.UTF_8)) {
         var20.write(var3.toString());
      }
   }

   private static String mpYqrBBkBB(CqbaioZOlu.Biome var0) {
      return vanilla(var0.id()) ? var0.id() + "#" + var0.fingerprint() : var0.id();
   }

   private static int format(Path var0) {
      try (InputStreamReader var1 = new InputStreamReader(new GZIPInputStream(Files.newInputStream(var0)), StandardCharsets.UTF_8)) {
         JsonObject var2 = JsonParser.parseReader(var1).getAsJsonObject();
         return var2.has("format") ? var2.get("format").getAsInt() : 1;
      } catch (IOException | RuntimeException var6) {
         return 1;
      }
   }

   public static Map<String, CqbaioZOlu.Biome> read(Path var0) throws IOException {
      try (InputStream var1 = Files.newInputStream(var0)) {
         return read(var1, var0x -> true);
      }
   }

   private static Map<String, CqbaioZOlu.Biome> read(InputStream var0, Predicate<String> var1) throws IOException {
      TreeMap var2 = new TreeMap();
      JsonReader var3 = new JsonReader(new InputStreamReader(new GZIPInputStream(new BufferedInputStream(var0, 65536), 65536), StandardCharsets.UTF_8));

      try {
         var3.beginObject();

         while (var3.hasNext()) {
            if (!var3.nextName().equals("biomes")) {
               var3.skipValue();
            } else {
               var3.beginObject();

               while (var3.hasNext()) {
                  String var4 = var3.nextName();
                  if (var1.test(var4)) {
                     var2.put(var4, entry(var4, JsonParser.parseReader(var3).getAsJsonObject()));
                  } else {
                     var3.skipValue();
                  }
               }

               var3.endObject();
            }
         }

         var3.endObject();
      } catch (Throwable var7) {
         try {
            var3.close();
         } catch (Throwable var6) {
            var7.addSuppressed(var6);
         }

         throw var7;
      }

      var3.close();
      return var2;
   }

   private static CqbaioZOlu.Biome entry(String var0, JsonObject var1) {
      ArrayList var2 = new ArrayList();

      for (JsonElement var4 : var1.getAsJsonArray("trees")) {
         JsonObject var5 = var4.getAsJsonObject();
         ArrayList var6 = new ArrayList();

         for (JsonElement var8 : var5.getAsJsonArray("palette")) {
            var6.add(parse(var8.getAsString()));
         }

         JsonArray var18 = var5.getAsJsonArray("blocks");
         ArrayList var19 = new ArrayList();
         ArrayList var9 = new ArrayList();

         for (byte var10 = 0; var10 + 3 < var18.size(); var10 += 4) {
            BlockState var11 = (BlockState)var6.get(var18.get(var10 + 3).getAsInt());
            if (var11 != null) {
               var19.add(new BlockPos(var18.get(var10).getAsInt(), var18.get(var10 + 1).getAsInt(), var18.get(var10 + 2).getAsInt()));
               var9.add(var11);
            }
         }

         ArrayList var20 = new ArrayList();
         JsonArray var21 = var5.getAsJsonArray("rooted");

         for (byte var12 = 0; var21 != null && var12 + 2 < var21.size(); var12 += 3) {
            var20.add(new BlockPos(var21.get(var12).getAsInt(), var21.get(var12 + 1).getAsInt(), var21.get(var12 + 2).getAsInt()));
         }

         if (!var19.isEmpty()) {
            var2.add(new ExtractedTree(var19, var9, var20, var5.has("lift") ? var5.get("lift").getAsInt() : 0));
         }
      }

      HashMap var13 = new HashMap();
      if (var1.has("plants")) {
         for (Entry var16 : var1.getAsJsonObject("plants").entrySet()) {
            BlockState var17 = parse((String)var16.getKey());
            if (var17 != null) {
               var13.put(var17, ((JsonElement)var16.getValue()).getAsDouble());
            }
         }
      }

      String var15 = var0.contains("#") ? var0.substring(0, var0.indexOf(35)) : var0;
      return new CqbaioZOlu.Biome(
         var15,
         var1.get("fingerprint").getAsString(),
         var1.get("trees_per_chunk").getAsDouble(),
         var1.get("columns").getAsInt(),
         var2,
         var13,
         var1.has("cover") ? var1.get("cover").getAsDouble() : Double.NaN,
         var1.has("stamped_per_chunk") ? var1.get("stamped_per_chunk").getAsDouble() : Double.NaN,
         var1.has("stamped_near") && var1.get("stamped_near").getAsBoolean()
      );
   }

   public static int apply(ServerLevel var0) {
      return apply(var0.registryAccess(), generatorTag(var0));
   }

   public static int apply(RegistryAccess var0, String var1) {
      CygqBurAyQ.clearExtracted();
      fidUYOjozh = Set.of();
      fAcEBpQGlB.clear();
      Path var2 = folder();
      HashSet var3 = new HashSet();
      Registry var4 = var0.lookupOrThrow(Registries.BIOME);
      Registry var5 = var0.lookupOrThrow(Registries.PLACED_FEATURE);
      int var6 = 0;
      boolean var7 = false;

      try (Stream var8 = Files.isDirectory(var2) ? Files.list(var2) : Stream.empty()) {
         for (Path var11 : var8.filter(var1x -> var1x.toString().endsWith(".json.gz") && mLxlIyOjnv(var1x.getFileName().toString(), var1))
            .sorted(Comparator.comparingInt(CqbaioZOlu::format).thenComparing(Path::toString))
            .toList()) {
            if (!var7 && format(var11) >= 2) {
               var7 = true;
               var6 += mdYXgugXCS(var4, var5, var3, var1);
            }

            for (CqbaioZOlu.Biome var13 : read(var11).values()) {
               Identifier var14 = Identifier.tryParse(biomeOf(var13.id()));
               Holder var15 = var14 == null ? null : (Holder)var4.get(var14).orElse(null);
               if (var15 != null) {
                  if (vanilla(biomeOf(var13.id())) && !sameFeatures(var15, var5, var13.fingerprint())) {
                     fAcEBpQGlB.computeIfAbsent(biomeOf(var13.id()), var0x -> new ArrayList<>())
                        .add(new CqbaioZOlu.Mix(mgwqiwEXuP(var11.getFileName().toString()), var13));
                     var6++;
                  } else if (var1.isEmpty() && asVanillaHasIt(biomeOf(var13.id()), var15)) {
                     var6++;
                  } else {
                     mtgVVceQfS(var13);
                     var3.add(var13.id());
                  }
               }
            }
         }
      } catch (IOException | RuntimeException var18) {
         fygsOgQijB.warn("SGVulkanite could not read the mod rules in {}", var2, var18);
      }

      if (!var7) {
         var6 += mdYXgugXCS(var4, var5, var3, var1);
      }

      fidUYOjozh = Set.copyOf(var3);
      int var19 = mBybiLisdT(var4, var5, var3);
      if (var19 > 0) {
         fygsOgQijB.info("SGVK D0179 {}", var19);
      }

      if (!var3.isEmpty() || var6 > 0) {
         fygsOgQijB.info(
            "SGVK D0180 {} {} {}",
            new Object[]{var3.size(), var6 > 0 ? ", " + var6 + " left out (their features differ in this world, or they are vanilla)" : "", new TreeSet(var3)}
         );
      }

      return var3.size();
   }

   public static String generatorTag(ServerLevel var0) {
      ChunkGenerator var1 = var0.getChunkSource().getGenerator();
      if (var1 instanceof NoiseBasedChunkGenerator var2
         && (var1.getClass() == NoiseBasedChunkGenerator.class || !CCIkTFzDrV.mXMjAoczYp(var0) && !CnGVsaJpEC.reshapesCached(var0, var1))) {
         Identifier var7 = var2.generatorSettings().unwrapKey().map(var0x -> var0x.identifier()).orElse(null);
         return var7 != null && !"minecraft".equals(var7.getNamespace()) && Level.OVERWORLD.equals(var0.dimension())
            ? "-gen_" + var7.toString().replace(':', '_').replace('/', '_')
            : "";
      } else if (var1 instanceof FlatLevelSource var6) {
         String var3 = FlatLevelGeneratorSettings.CODEC
            .encodeStart(var0.registryAccess().createSerializationContext(JsonOps.INSTANCE), var6.settings())
            .result()
            .map(Object::toString)
            .orElse("");
         return "-gen_flat_" + Integer.toHexString(var3.hashCode());
      } else if (var1.getClass().getName().equals("builderb0y.bigglobe.chunkgen.BigGlobeScriptedChunkGenerator")) {
         try {
            Object var5 = var1.getClass().getField("reload_preset").get(var1);
            return "-gen_bigglobe_" + (var5 == null ? "bigglobe" : var5);
         } catch (ReflectiveOperationException var4) {
            return "-gen_bigglobe";
         }
      } else {
         return "-gen_" + var1.getClass().getSimpleName().toLowerCase(Locale.ROOT);
      }
   }

   public static Object rulesNow() {
      return fidUYOjozh;
   }

   public static boolean asVanillaHasIt(String var0, Holder<net.minecraft.world.level.biome.Biome> var1) {
      String var2 = vanillaFingerprints().get(var0);
      return var2 != null && mqAFmEZXEn(var2).equals(mqAFmEZXEn(mVDYDGmVLz(var1)));
   }

   private static boolean mLxlIyOjnv(String var0, String var1) {
      String var2 = var0.endsWith(".json.gz") ? var0.substring(0, var0.length() - ".json.gz".length()) : var0;
      return var1.isEmpty() ? !var2.contains("-gen_") : var2.endsWith(var1);
   }

   private static int mdYXgugXCS(Registry<net.minecraft.world.level.biome.Biome> var0, Registry<PlacedFeature> var1, Set<String> var2, String var3) {
      if (var3.startsWith("-gen_bigglobe_") && !var3.equals("-gen_bigglobe_bigglobe")) {
         mrPuwHYPWH(var0, var1, var2, "-gen_bigglobe_bigglobe");
      }

      return mrPuwHYPWH(var0, var1, var2, var3);
   }

   private static int mrPuwHYPWH(Registry<net.minecraft.world.level.biome.Biome> var0, Registry<PlacedFeature> var1, Set<String> var2, String var3) {
      byte var4 = 0;
      if (Boolean.getBoolean("sgvulkanite.nobundledrules")) {
         return 0;
      }

      HashMap var5 = new HashMap();

      try (InputStream var6 = CqbaioZOlu.class.getResourceAsStream("/sgvulkanite/rules/index.txt")) {
         if (var6 == null) {
            return 0;
         }

         for (String var10 : new String(var6.readAllBytes(), StandardCharsets.UTF_8).split("\n")) {
            if (!var10.isBlank() && mLxlIyOjnv(var10.strip(), var3)) {
               List var11 = fMCiepySZJ.get(var10.strip());
               if (var11 == null || !var11.stream().noneMatch(var3x -> mbnyPyIvjE(var3x, var0, var1, var5))) {
                  ArrayList var13 = new ArrayList();

                  Map var12;
                  try (InputStream var14 = CqbaioZOlu.class.getResourceAsStream("/sgvulkanite/rules/" + var10.strip())) {
                     if (var14 == null) {
                        continue;
                     }

                     var12 = read(var14, var4x -> {
                        var13.add(var4x);
                        return mbnyPyIvjE(var4x, var0, var1, var5);
                     });
                  }

                  fMCiepySZJ.put(var10.strip(), List.copyOf(var13));

                  for (CqbaioZOlu.Biome var15 : var12.values()) {
                     Identifier var16 = Identifier.tryParse(biomeOf(var15.id()));
                     Holder var17 = var16 == null ? null : (Holder)var0.get(var16).orElse(null);
                     if (var17 != null) {
                        if (vanilla(biomeOf(var15.id())) && !sameFeatures(var17, var1, var15.fingerprint())) {
                           fAcEBpQGlB.computeIfAbsent(biomeOf(var15.id()), var0x -> new ArrayList<>())
                              .add(new CqbaioZOlu.Mix(mgwqiwEXuP(var10.strip()), var15));
                        } else {
                           mtgVVceQfS(var15);
                           var2.add(var15.id());
                        }
                     }
                  }
               }
            }
         }
      } catch (IOException | RuntimeException var22) {
         fygsOgQijB.warn("SGVulkanite could not read the rules it comes with", var22);
      }

      return var4;
   }

   private static boolean mbnyPyIvjE(String var0, Registry<net.minecraft.world.level.biome.Biome> var1, Registry<PlacedFeature> var2, Map<String, Boolean> var3) {
      int var4 = var0.indexOf(35);
      String var5 = biomeOf(var4 < 0 ? var0 : var0.substring(0, var4));
      Identifier var6 = Identifier.tryParse(var5);
      Holder var7 = var6 == null ? null : (Holder)var1.get(var6).orElse(null);
      if (var7 == null) {
         return false;
      } else {
         return var4 >= 0 && vanilla(var5)
            ? sameFeatures(var7, var2, var0.substring(var4 + 1)) || !var3.computeIfAbsent(var5, var2x -> steps(var7, var2).equals(mAaXKZwszb().get(var2x)))
            : true;
      }
   }

   private static Map<String, List<Set<String>>> mAaXKZwszb() {
      Map var0 = vanillaSteps;
      if (var0 == null) {
         HashMap var1 = new HashMap();

         try {
            vanillaBiomes().listElements().forEach(var1x -> var1.put(var1x.key().identifier().toString(), steps(var1x, null)));
         } catch (RuntimeException | LinkageError var3) {
            fygsOgQijB.warn("SGVulkanite could not build the vanilla biomes to compare against", var3);
         }

         var0 = Map.copyOf(var1);
         vanillaSteps = var0;
      }

      return var0;
   }

   private static String mgwqiwEXuP(String var0) {
      int var1 = var0.indexOf(45);
      return var1 < 0 ? var0 : var0.substring(0, var1);
   }

   private static int mBybiLisdT(Registry<net.minecraft.world.level.biome.Biome> var0, Registry<PlacedFeature> var1, Set<String> var2) {
      if (fAcEBpQGlB.isEmpty()) {
         return 0;
      }

      HashMap var3 = new HashMap();

      try {
         vanillaBiomes().listElements().forEach(var1x -> var3.put(var1x.key().identifier().toString(), var1x));
      } catch (RuntimeException | LinkageError var17) {
         return 0;
      }

      int var4 = Decoration.VEGETAL_DECORATION.ordinal();
      int var5 = 0;

      for (Entry var7 : fAcEBpQGlB.entrySet()) {
         String var8 = (String)var7.getKey();
         if (!var2.contains(var8)) {
            Holder var9 = (Holder)var0.get(Identifier.parse(var8)).orElse(null);
            Holder var10 = (Holder)var3.get(var8);
            if (var9 != null && var10 != null) {
               List var11 = steps(var9, var1);
               List var12 = steps(var10, null);
               HashMap var13 = new HashMap();

               for (int var14 = 0; var14 < var11.size(); var14++) {
                  for (String var16 : (Set)var11.get(var14)) {
                     if ((var14 >= var12.size() || !((Set)var12.get(var14)).contains(var16)) && var16.indexOf(58) >= 0) {
                        var13.merge(var16.substring(0, var16.indexOf(58)), var14 != var4 ? 1 : (var16.contains("tree") ? 1000 : 10), Integer::sum);
                     }
                  }
               }

               CqbaioZOlu.Mix var18 = null;

               for (CqbaioZOlu.Mix var20 : (List)var7.getValue()) {
                  if (!var20.biome().id().contains("@")
                     && var13.containsKey(var20.mod())
                     && (var18 == null || (Integer)var13.get(var20.mod()) > (Integer)var13.get(var18.mod()))) {
                     var18 = var20;
                  }
               }

               if (Boolean.getBoolean("sgvulkanite.standindebug")) {
                  fygsOgQijB.info(
                     "SGVK D0181 {} {} {} {}",
                     new Object[]{
                        var8, var13, ((List)var7.getValue()).stream().map(CqbaioZOlu.Mix::mod).distinct().toList(), var18 == null ? "nothing" : var18.mod()
                     }
                  );
               }

               if (var18 != null) {
                  mtgVVceQfS(var18.biome());
                  var5++;
               }
            }
         }
      }

      return var5;
   }

   private static List<Set<String>> steps(Holder<net.minecraft.world.level.biome.Biome> var0, @Nullable Registry<PlacedFeature> var1) {
      ArrayList var2 = new ArrayList();

      for (HolderSet var4 : ((net.minecraft.world.level.biome.Biome)var0.value()).getGenerationSettings().features()) {
         TreeSet var5 = new TreeSet();

         for (Holder var7 : var4) {
            var5.add(
               var7.unwrapKey()
                  .map(var0x -> var0x.identifier().toString())
                  .orElseGet(() -> var1 == null ? "inline" : String.valueOf(var1.getKey((PlacedFeature)var7.value())))
            );
         }

         var2.add(var5);
      }

      return var2;
   }

   public static boolean vanilla(String var0) {
      return mHkhWeBZcH().contains(var0);
   }

   private static Set<String> mHkhWeBZcH() {
      Set var0 = vanillaIds;
      if (var0 == null) {
         HashSet var1 = new HashSet();

         for (Field var5 : Biomes.class.getFields()) {
            try {
               if (Modifier.isStatic(var5.getModifiers()) && var5.get(null) instanceof ResourceKey var6) {
                  var1.add(var6.identifier().toString());
               }
            } catch (IllegalAccessException var8) {
            }
         }

         var0 = Set.copyOf(var1);
         vanillaIds = var0;
      }

      return var0;
   }

   static RegistryLookup<net.minecraft.world.level.biome.Biome> vanillaBiomes() {
      try {
         return CBstblMyFu.build();
      } catch (RuntimeException | LinkageError var1) {
         fygsOgQijB.info("SGVK D0182 {}", var1.toString());
         return VanillaRegistries.createWorldLookup().lookupOrThrow(Registries.BIOME);
      }
   }

   public static Map<String, String> vanillaFingerprints() {
      Map var0 = vanilla;
      if (var0 == null) {
         HashMap var1 = new HashMap();

         try {
            vanillaBiomes().listElements().forEach(var1x -> var1.put(var1x.key().identifier().toString(), mVDYDGmVLz(var1x)));
         } catch (RuntimeException | LinkageError var3) {
            fygsOgQijB.warn("SGVulkanite could not build the vanilla biomes to compare against", var3);
         }

         var0 = Map.copyOf(var1);
         vanilla = var0;
      }

      return var0;
   }

   public static List<Holder<net.minecraft.world.level.biome.Biome>> missing(ServerLevel var0) {
      return missing(var0, false);
   }

   public static List<Holder<net.minecraft.world.level.biome.Biome>> missing(ServerLevel var0, boolean var1) {
      return mbbnsGIlUq(var0, var1, false);
   }

   public static List<Holder<net.minecraft.world.level.biome.Biome>> learnable(ServerLevel var0) {
      return mbbnsGIlUq(var0, true, true);
   }

   private static List<Holder<net.minecraft.world.level.biome.Biome>> mbbnsGIlUq(ServerLevel var0, boolean var1, boolean var2) {
      Set var3 = var1 ? Set.of() : mIHBdoddkZ(var0);
      boolean var4 = !generatorTag(var0).isEmpty();
      Set var5 = var2 ? Set.of() : fidUYOjozh;
      Map var6 = vanillaFingerprints();
      Registry var7 = var0.registryAccess().lookupOrThrow(Registries.PLACED_FEATURE);
      ArrayList var8 = new ArrayList();

      for (Holder var10 : var0.getChunkSource().getGenerator().getBiomeSource().possibleBiomes()) {
         String var11 = var10.unwrapKey().map(var0x -> var0x.identifier().toString()).orElse(null);
         if (var11 != null && !var5.contains(var11) && !var3.contains(var11)) {
            if (var11.startsWith("minecraft:") && var4) {
               var8.add(var10);
            } else {
               String var12 = (String)var6.get(var11);
               if (var12 != null || !var6.isEmpty() || !vanilla(var11)) {
                  if (var12 != null) {
                     String var13 = mVDYDGmVLz(var10);
                     if (mqAFmEZXEn(var12).equals(mqAFmEZXEn(var13))) {
                        continue;
                     }

                     fygsOgQijB.info("SGVK D0183 {} {}", var11, mHHwlqadwI(var12, var13));
                     HashSet var14 = new HashSet(NewgfpTsHH.fAafCGltiP);
                     HashSet var15 = new HashSet();

                     for (String var19 : var12.split("[;,]")) {
                        var15.add(var19.replaceFirst("^[0-9]+:", ""));
                     }

                     for (String var24 : var13.split("[;,]")) {
                        String var20 = var24.replaceFirst("^[0-9]+:", "");
                        if (!var15.contains(var20) && var20.contains(":")) {
                           var14.add(var20);
                        }
                     }

                     NewgfpTsHH.fAafCGltiP = Set.copyOf(var14);
                  }

                  var8.add(var10);
               }
            }
         }
      }

      var8.sort(Comparator.comparing(var0x -> ((ResourceKey)var0x.unwrapKey().get()).identifier().toString()));
      return var8;
   }

   public static String whyMissing(ServerLevel var0, Holder<net.minecraft.world.level.biome.Biome> var1) {
      String var2 = var1.unwrapKey().map(var0x -> var0x.identifier().toString()).orElse("?");
      Serializable var3 = new ArrayList();

      try (InputStream var4 = CqbaioZOlu.class.getResourceAsStream("/sgvulkanite/rules/index.txt")) {
         for (String var8 : var4 == null ? new String[0] : new String(var4.readAllBytes(), StandardCharsets.UTF_8).split("\n")) {
            if (!var8.isBlank()) {
               try (InputStream var9 = CqbaioZOlu.class.getResourceAsStream("/sgvulkanite/rules/" + var8.strip())) {
                  if (var9 != null
                     && !read(var9, var1x -> biomeOf(var1x.indexOf(35) < 0 ? var1x : var1x.substring(0, var1x.indexOf(35))).equals(var2)).isEmpty()) {
                     var3.add(var8.strip());
                  }
               }
            }
         }
      } catch (IOException | RuntimeException var16) {
         var3.add("(index unreadable: " + var16 + ")");
      }

      String var17 = vanillaFingerprints().get(var2);
      String var18 = !vanilla(var2)
         ? "a mods biome"
         : (var17 == null ? "vanilla, nothing to compare against" : "vanilla, changed: " + mHHwlqadwI(var17, mVDYDGmVLz(var1)));
      return var2 + ": " + var18 + ", generator tag '" + generatorTag(var0) + "', bundled in " + (var3.isEmpty() ? "none" : var3);
   }

   public static synchronized void save(ServerLevel var0, CqbaioZOlu.Biome var1) throws IOException {
      Identifier var2 = Identifier.parse(biomeOf(var1.id()));
      Path var3 = folder().resolve(var2.getNamespace() + "-" + var0.dimension().identifier().toString().replace(':', '_') + generatorTag(var0) + ".json.gz");
      Map var4 = Files.isRegularFile(var3) ? read(var3) : new TreeMap();
      var4.put(mpYqrBBkBB(var1), var1);
      write(var3, modOf(var2), var4);
      mtgVVceQfS(var1);
      HashSet var5 = new HashSet<>(fidUYOjozh);
      var5.add(var1.id());
      fidUYOjozh = Set.copyOf(var5);
   }

   private static Path mSXMbYKKCV(ServerLevel var0) {
      return folder()
         .resolve("notfound")
         .resolve(var0.getSeed() + "-" + var0.dimension().identifier().toString().replace(':', '_') + generatorTag(var0) + ".txt");
   }

   private static Set<String> mIHBdoddkZ(ServerLevel var0) {
      HashSet var1 = new HashSet();

      try {
         Path var2 = mSXMbYKKCV(var0);
         if (!Files.isRegularFile(var2)) {
            return var1;
         }

         long var3 = CgpzEpbzIA.origin(var0);

         for (String var6 : Files.readAllLines(var2, StandardCharsets.UTF_8)) {
            String[] var7 = var6.strip().split(" ");
            if (var7.length == 3
               && Math.max(Math.abs(Integer.parseInt(var7[1]) - ChunkPos.getX(var3)), Math.abs(Integer.parseInt(var7[2]) - ChunkPos.getZ(var3))) < 640) {
               var1.add(var7[0]);
            }
         }
      } catch (IOException | RuntimeException var8) {
         fygsOgQijB.warn("SGVulkanite could not read the biomes not found", var8);
      }

      return var1;
   }

   public static synchronized void notFound(ServerLevel var0, String var1, long var2) {
      try {
         Path var4 = mSXMbYKKCV(var0);
         Files.createDirectories(var4.getParent());
         Files.writeString(
            var4,
            var1 + " " + ChunkPos.getX(var2) + " " + ChunkPos.getZ(var2) + "\n",
            StandardCharsets.UTF_8,
            StandardOpenOption.CREATE,
            StandardOpenOption.APPEND
         );
      } catch (IOException var5) {
         fygsOgQijB.warn("SGVK D0184 {}", var1, var5);
      }
   }

   public static String stamp() {
      Path var0 = folder();
      if (!Files.isDirectory(var0)) {
         return "none";
      }

      StringBuilder var1 = new StringBuilder();

      try (Stream var2 = Files.list(var0)) {
         for (Path var4 : var2.filter(var0x -> var0x.toString().endsWith(".json.gz")).sorted().toList()) {
            var1.append(var4.getFileName()).append(':').append(Files.size(var4)).append(':').append(Files.getLastModifiedTime(var4).toMillis()).append(';');
         }
      } catch (IOException var7) {
         return "unreadable";
      }

      return Integer.toHexString(var1.toString().hashCode());
   }

   private static String mPjWxkOHMH(BlockState var0) {
      StringBuilder var1 = new StringBuilder(BuiltInRegistries.BLOCK.getKey(var0.getBlock()).toString());
      if (!var0.getProperties().isEmpty()) {
         var1.append('[');
         boolean var2 = true;

         for (Property var4 : var0.getProperties()) {
            var1.append(var2 ? "" : ",").append(var4.getName()).append('=').append(value(var0, var4));
            var2 = false;
         }

         var1.append(']');
      }

      return var1.toString();
   }

   private static <T extends Comparable<T>> String value(BlockState var0, Property<T> var1) {
      return var1.getName(var0.getValue(var1));
   }

   private static @Nullable BlockState parse(String var0) {
      try {
         return BlockStateParser.parseForBlock(BuiltInRegistries.BLOCK, var0, false).blockState();
      } catch (CommandSyntaxException | RuntimeException var2) {
         return null;
      }
   }

   public record Biome(
      String id,
      String fingerprint,
      double treesPerChunk,
      int columns,
      List<ExtractedTree> trees,
      Map<BlockState, Double> plants,
      double cover,
      double stamped,
      boolean near
   ) {
      public double stampedPerChunk() {
         return Double.isNaN(this.stamped) ? this.treesPerChunk : this.stamped;
      }
   }

   private record Mix(String mod, CqbaioZOlu.Biome biome) {
   }
}
