package mobius.sgvulkanite.pf1225590;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mobius.seedgen.core.compat.WorldgenCompat;
import mobius.seedgen.core.platform.Loader;
import mobius.seedgen.p3e22e553.CJxzxtYSLq;
import mobius.seedgen.p3e22e553.CvbgvSSBvy;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p9b923859.CvxQqsAFwj;
import mobius.sgvulkanite.p9defe60e.CkSaBBfIbf;
import mobius.sgvulkanite.p9defe60e.CtmDKEAmhZ;
import mobius.sgvulkanite.pc9507663.CNFwdzIlkO;
import mobius.sgvulkanite.pd4f252d9.CqbaioZOlu;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import org.jspecify.annotations.Nullable;

public final class CCIkTFzDrV {
   private static final int fJSrMtANCY = 64;
   private static final double fxBQnBbBvw = 0.002;
   private static final double fdTqHrSiIL = 1.0;
   private static final double fONBmuhwJV = 10.0;
   private static final double OFF = 0.95;
   private static final int fHczuIjjkw = 4;
   private static final int[][] fPOPkAMKSJ = new int[][]{
      {0, 0}, {64, 0}, {0, 64}, {-64, -64}, {160, 160}, {-200, 120}, {260, -260}, {-400, -60}, {500, 420}, {-640, 560}
   };
   private static final int fkPXCZVQib = 3;
   private static final ConcurrentHashMap<String, CCIkTFzDrV.NIRkcZoovj> fwmEjWEucB = new ConcurrentHashMap<>();
   private static final ConcurrentHashMap<String, CCIkTFzDrV.NPuucHnYNC> fdTMKolnCa = new ConcurrentHashMap<>();

   private CCIkTFzDrV() {
   }

   public static CCIkTFzDrV.NPuucHnYNC mDcbfXvqjY(CUjChIViAv.NxLGxlQitU var0, CUjChIViAv.NxLGxlQitU var1) {
      TreeSet var2 = new TreeSet();
      TreeSet var3 = new TreeSet();
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList<>(var0.mBhnttJNsT());
      var5.sort(Comparator.comparingInt(var0::columns).reversed());

      for (String var7 : var5) {
         int var8 = var0.columns(var7);
         double var9 = var0.mfruQCGgBG(var7);
         double var11 = var1.mfruQCGgBG(var7);
         String var13;
         if (var8 >= 64 && var11 >= var9 - 0.002) {
            var2.add(var7);
            var13 = "read";
         } else {
            var13 = "live";
         }

         if (Math.max(var9, var11) < 0.95) {
            var3.add(var7);
         }

         var4.add(String.format(Locale.ROOT, "%s %s (%d columns: live %.1f%%, read %.1f%%)", var13, var7, var8, 100.0 * var9, 100.0 * var11));
      }

      boolean var14 = var0.biomes() > var1.biomes() + 0.002;
      String var15 = String.format(Locale.ROOT, "biomes %s (live %.1f%%, read %.1f%%)", var14 ? "live" : "read", 100.0 * var0.biomes(), 100.0 * var1.biomes())
         + (var3.isEmpty() ? "" : ", off on both sides: " + var3)
         + "\n    "
         + String.join("\n    ", var4);
      return new CCIkTFzDrV.NPuucHnYNC(var2, var3, var14, var15);
   }

   public static void apply(CJxzxtYSLq var0, CCIkTFzDrV.NPuucHnYNC var1, Set<String> var2) {
      HashSet var3 = new HashSet();
      HashSet var4 = new HashSet();

      for (String var6 : var2) {
         Identifier var7 = Identifier.tryParse(var6);
         if (var7 != null) {
            (var1.readBiomes().contains(var6) ? var3 : var4).add(ResourceKey.create(Registries.BIOME, var7));
         }
      }

      CvbgvSSBvy.letBack(var3, var4);
      HashSet var11 = new HashSet();
      HashSet var12 = new HashSet();
      Matcher var13 = Pattern.compile("live (\\S+) \\(\\d+ columns: live ([\\d.]+)%, read ([\\d.]+)%\\)").matcher(var1.report());

      while (var13.find()) {
         Identifier var8 = Identifier.tryParse(var13.group(1));
         double var9 = var8 == null ? Double.MAX_VALUE : Double.parseDouble(var13.group(2)) - Double.parseDouble(var13.group(3));
         if (var9 >= 1.0) {
            var11.add(ResourceKey.create(Registries.BIOME, var8));
         }

         if (var9 <= 10.0) {
            var12.add(ResourceKey.create(Registries.BIOME, var8));
         }
      }

      CvbgvSSBvy.liveChecked(var11);
      CvbgvSSBvy.readWhenCoarse(var12);
      var0.mOBqpZNHIE(var1.liveBiomes());
   }

   public static CCIkTFzDrV.@Nullable NIRkcZoovj treeAreas(ServerLevel var0) {
      return fwmEjWEucB.get(var0.dimension().identifier().toString());
   }

   public static CCIkTFzDrV.@Nullable NPuucHnYNC verdict(ServerLevel var0) {
      return fdTMKolnCa.get(var0.dimension().identifier().toString());
   }

   public static void mmUAuRJgBw(
      CJhtKGBxko var0,
      CtmDKEAmhZ var1,
      CNFwdzIlkO var2,
      CvxQqsAFwj var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      CUjChIViAv.NxLGxlQitU var9,
      CUjChIViAv.NxLGxlQitU var10
   ) {
      check(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, null);
   }

   private static void check(
      CJhtKGBxko var0,
      CtmDKEAmhZ var1,
      CNFwdzIlkO var2,
      CvxQqsAFwj var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      CUjChIViAv.NxLGxlQitU var9,
      CUjChIViAv.NxLGxlQitU var10,
      CCIkTFzDrV.@Nullable NIRkcZoovj var11
   ) {
      check(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, null);
   }

   private static void check(
      CJhtKGBxko var0,
      CtmDKEAmhZ var1,
      CNFwdzIlkO var2,
      CvxQqsAFwj var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      CUjChIViAv.NxLGxlQitU var9,
      CUjChIViAv.NxLGxlQitU var10,
      CCIkTFzDrV.@Nullable NIRkcZoovj var11,
      CCIkTFzDrV.@Nullable NCkiHHVMjg var12
   ) {
      check(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, null);
   }

   private static void check(
      CJhtKGBxko var0,
      CtmDKEAmhZ var1,
      CNFwdzIlkO var2,
      CvxQqsAFwj var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      CUjChIViAv.NxLGxlQitU var9,
      CUjChIViAv.NxLGxlQitU var10,
      CCIkTFzDrV.@Nullable NIRkcZoovj var11,
      CCIkTFzDrV.@Nullable NCkiHHVMjg var12,
      CbZqYuqlcK.NKWvXcpzFy @Nullable [] var13
   ) {
      Long2ObjectOpenHashMap var14 = var0.mCtzSyNtpm(var4, var5, var6);
      Long2ObjectOpenHashMap var15 = var0.mtbbmuZCbd();
      if (var13 != null) {
         CbZqYuqlcK.NKWvXcpzFy var16 = CbZqYuqlcK.count(var14, var0.mgsVjlwAdk(), var15, var0.mcfAmFhTmW());
         var13[0] = var13[0].plus(var16);
         Multiplayer.LOGGER.info("SGVK D0201 {} {}", var0.mcamNIAsLA().dimension().identifier(), var16);
      }

      if (var11 != null) {
         var11.areas().add(new int[]{var4, var5, var6});
         CUjChIViAv.mlVtWzMPgu(var14, var15).forEach(var11.trunks()::addTo);
         ObjectIterator var21 = var15.values().iterator();

         while (var21.hasNext()) {
            CUjChIViAv.NWDunPDJjK var17 = (CUjChIViAv.NWDunPDJjK)var21.next();
            if (var17.top() != Integer.MIN_VALUE) {
               var11.columns().addTo(var17.biome(), 1);
            }
         }
      }

      int var22 = CvbgvSSBvy.candidate();

      try {
         CvbgvSSBvy.candidate(2);
         Long2ObjectOpenHashMap var23 = CUjChIViAv.mjSMjUPZMg(var1.groundOnly(), var2, var3, var4, var5, var6, var7, var8, true);
         var9.mDLIHLeIfT(var15, var23);
         if (var12 != null) {
            var12.mylIYnibTe(var0.mcamNIAsLA(), var15, var23);
         }

         CvbgvSSBvy.candidate(1);
         var10.mDLIHLeIfT(var15, CUjChIViAv.mjSMjUPZMg(var1.groundOnly(), var2, var3, var4, var5, var6, var7, var8, true));
      } finally {
         CvbgvSSBvy.candidate(var22);
      }
   }

   public static Thread start(
      ServerLevel var0, CtmDKEAmhZ var1, CNFwdzIlkO var2, CvxQqsAFwj var3, int var4, int var5, int var6, int var7, boolean var8, Runnable var9
   ) {
      Thread var10 = new Thread(() -> {
         if (var8) {
            mYPJftkMWt(var0, var1, var2, var3, var4, var5, var6, var7);
         }

         if (!Thread.currentThread().isInterrupted()) {
            var9.run();
         }
      }, "SGVulkanite fast path check");
      var10.setDaemon(true);
      var10.setPriority(1);
      var10.start();
      return var10;
   }

   private static void mYPJftkMWt(ServerLevel var0, CtmDKEAmhZ var1, CNFwdzIlkO var2, CvxQqsAFwj var3, int var4, int var5, int var6, int var7) {
      CJxzxtYSLq var8 = var1.terrain();
      if (var8.live() != null) {
         String var9 = var0.dimension().identifier().toString();
         Path var10 = mJrolNOzao(var0);
         CCIkTFzDrV.NPuucHnYNC var11 = read(var10);
         HashSet var12 = new HashSet();
         var0.getChunkSource()
            .getGenerator()
            .getBiomeSource()
            .possibleBiomes()
            .forEach(var1x -> var1x.unwrapKey().ifPresent(var1xx -> var12.add(var1xx.identifier().toString())));
         if (var11 != null && CbZqYuqlcK.known(var0) != null) {
            fdTMKolnCa.put(var9, var11);
            apply(var8, var11, var12);
            Multiplayer.LOGGER.info("SGVK D0202 {} {}", var9, var11.report().lines().findFirst().orElse(""));
         } else {
            ExecutorService var13 = Executors.newFixedThreadPool(CkSaBBfIbf.mXUmqOEQvj(Math.max(1, Runtime.getRuntime().availableProcessors() / 4)), var0x -> {
               Thread var1x = new Thread(var0x, "SGVulkanite fast path check worker");
               var1x.setDaemon(true);
               var1x.setPriority(1);
               return var1x;
            });

            try {
               CJhtKGBxko var14 = new CJhtKGBxko(var0, var13);
               CUjChIViAv.NxLGxlQitU var15 = new CUjChIViAv.NxLGxlQitU();
               CUjChIViAv.NxLGxlQitU var16 = new CUjChIViAv.NxLGxlQitU();
               long var17 = System.nanoTime();
               CCIkTFzDrV.NPuucHnYNC var19 = null;
               CCIkTFzDrV.NIRkcZoovj var20 = new CCIkTFzDrV.NIRkcZoovj(new ArrayList<>(), new Object2IntOpenHashMap(), new Object2IntOpenHashMap());
               CCIkTFzDrV.NCkiHHVMjg var21 = var0.getChunkSource().getGenerator().getClass() == NoiseBasedChunkGenerator.class
                  ? null
                  : new CCIkTFzDrV.NCkiHHVMjg();
               CbZqYuqlcK.NKWvXcpzFy[] var22 = new CbZqYuqlcK.NKWvXcpzFy[]{new CbZqYuqlcK.NKWvXcpzFy(0, 0)};
               boolean var23 = WorldgenCompat.drawnAnyway(var0.dimension());
               int var24 = 0;

               for (int[] var28 : fPOPkAMKSJ) {
                  var24++;
                  if (Thread.currentThread().isInterrupted()) {
                     return;
                  }

                  long var29 = System.nanoTime();
                  check(var14, var1, var2, var3, var4 + var28[0], var5 + var28[1], 4, var6, var7, var15, var16, var20, var21, var22);
                  if (!var22[0].clearlyUnder(var24) && (var22[0].clearlyOver(var24) || var24 == fPOPkAMKSJ.length && var22[0].over())) {
                     String var31 = CbZqYuqlcK.mOMPxzCnhY(var22[0]);
                     CbZqYuqlcK.note(var0, var31);
                     Multiplayer.LOGGER.info("SGVK D0203 {} {} {}", new Object[]{var9, var31, var23 ? ", drawn anyway by choice" : ""});
                     if (!var23) {
                        WorldgenCompat.standDown(var0.dimension(), var31);
                        return;
                     }
                  }

                  Multiplayer.LOGGER.info("SGVK D0204 {} {} {}", new Object[]{var9, (System.nanoTime() - var29) / 1000000L, var14.mlZMwMngNg()});
                  var19 = mDcbfXvqjY(var15, var16);
                  apply(var8, var19, var12);
               }

               fwmEjWEucB.put(var9, var20);
               fdTMKolnCa.put(var9, var19);
               write(var10, var19);
               if (!var22[0].over()) {
                  CbZqYuqlcK.note(var0, null);
                  Multiplayer.LOGGER.info("SGVK D0205 {} {}", var9, var22[0]);
               }

               if (var21 != null && var21.all > 0) {
                  double var37 = (double)var21.foEzBUCCjT / var21.all;
                  double var38 = (double)var21.fRSKLAVuPf / var21.all;
                  Multiplayer.LOGGER
                     .info(
                        "SGVulkanite: Ground of {} within 2 blocks: seedgen {}%, the generator heights {}%",
                        new Object[]{var9, Math.round(var37 * 100.0), Math.round(var38 * 100.0)}
                     );
                  if (var37 < 0.7 && var38 > var37 + 0.15) {
                     mDRqNzeStI(var0);
                  }
               }

               Multiplayer.LOGGER
                  .info("SGVK D0206 {} {} {} {}", new Object[]{var9, fPOPkAMKSJ.length, (System.nanoTime() - var17) / 1000000000L, var19.report()});
            } catch (RuntimeException | LinkageError var35) {
               Multiplayer.LOGGER.warn("SGVK D0207 {}", var9, var35);
            } finally {
               var13.shutdownNow();
            }
         }
      }
   }

   public static boolean mXMjAoczYp(ServerLevel var0) {
      return Files.isRegularFile(mtLWBTSvFy(var0));
   }

   private static void mDRqNzeStI(ServerLevel var0) {
      try {
         Files.createDirectories(mtLWBTSvFy(var0).getParent());
         Files.writeString(mtLWBTSvFy(var0), var0.getChunkSource().getGenerator().getClass().getName() + "\n");
      } catch (IOException var2) {
         Multiplayer.LOGGER.warn("SGVulkanite could not save the generator ground verdict of {}", var0.dimension().identifier(), var2);
      }
   }

   private static Path mtLWBTSvFy(ServerLevel var0) {
      StringBuilder var1 = new StringBuilder().append(3).append('|').append(var0.getSeed()).append('|').append(var0.dimension().identifier());
      Loader.IT.mods().stream().map(var0x -> var0x.idVersion()).sorted().forEach(var1x -> var1.append('|').append(var1x));
      String var2 = Integer.toHexString(var1.toString().hashCode()) + Integer.toHexString(var1.reverse().toString().hashCode());
      return Loader.IT.configDir().resolve("sgvulkanite").resolve("verified").resolve(var2 + "-reshaped.txt");
   }

   private static Path mJrolNOzao(ServerLevel var0) {
      return Loader.IT.configDir().resolve("sgvulkanite").resolve("verified").resolve(mRhkIzRfdR(var0) + ".txt");
   }

   public static String mkcCAzoNDx(long var0, String var2) {
      StringBuilder var3 = new StringBuilder().append(3).append("|joined|").append(var0).append('|').append(var2);
      Loader.IT.mods().stream().map(var0x -> var0x.idVersion()).sorted().forEach(var1 -> var3.append('|').append(var1));
      return "joined-" + Integer.toHexString(var3.toString().hashCode()) + Integer.toHexString(var3.reverse().toString().hashCode());
   }

   public static String mRhkIzRfdR(ServerLevel var0) {
      StringBuilder var1 = new StringBuilder()
         .append(3)
         .append('|')
         .append(var0.getSeed())
         .append('|')
         .append(var0.dimension().identifier())
         .append(CqbaioZOlu.generatorTag(var0));
      Loader.IT.mods().stream().map(var0x -> var0x.idVersion()).sorted().forEach(var1x -> var1.append('|').append(var1x));
      return Integer.toHexString(var1.toString().hashCode()) + Integer.toHexString(var1.reverse().toString().hashCode());
   }

   private static CCIkTFzDrV.@Nullable NPuucHnYNC read(Path var0) {
      try {
         if (!Files.isRegularFile(var0)) {
            return null;
         }

         TreeSet var1 = new TreeSet();
         TreeSet var2 = new TreeSet();
         boolean var3 = false;
         StringBuilder var4 = new StringBuilder();

         for (String var6 : Files.readAllLines(var0, StandardCharsets.UTF_8)) {
            String[] var7 = var6.split(" ", 2);
            if (var7.length >= 2) {
               switch (var7[0]) {
                  case "read":
                     var1.add(var7[1]);
                     break;
                  case "off":
                     var2.add(var7[1]);
                     break;
                  case "biomes":
                     var3 = "live".equals(var7[1]);
                     break;
                  case "report":
                     var4.append(var7[1]).append('\n');
               }
            }
         }

         return new CCIkTFzDrV.NPuucHnYNC(var1, var2, var3, var4.toString().strip());
      } catch (IOException | RuntimeException var10) {
         return null;
      }
   }

   private static void write(Path var0, CCIkTFzDrV.@Nullable NPuucHnYNC var1) {
      if (var1 != null) {
         ArrayList var2 = new ArrayList();
         var2.add("biomes " + (var1.liveBiomes() ? "live" : "read"));
         var1.readBiomes().forEach(var1x -> var2.add("read " + var1x));
         var1.offBiomes().forEach(var1x -> var2.add("off " + var1x));
         var1.report().lines().forEach(var1x -> var2.add("report " + var1x.strip()));

         try {
            Files.createDirectories(var0.getParent());
            Files.write(var0, var2, StandardCharsets.UTF_8);
         } catch (IOException var4) {
            Multiplayer.LOGGER.warn("SGVulkanite could not save the fast path check in {}", var0, var4);
         }
      }
   }

   static final class NCkiHHVMjg {
      int all;
      int foEzBUCCjT;
      int fRSKLAVuPf;

      void mylIYnibTe(ServerLevel var1, Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> var2, Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> var3) {
         ChunkGenerator var4 = var1.getChunkSource().getGenerator();
         RandomState var5 = var1.getChunkSource().randomState();
         ObjectIterator var6 = var2.long2ObjectEntrySet().iterator();

         while (var6.hasNext()) {
            Entry var7 = (Entry)var6.next();
            int var8 = (int)(var7.getLongKey() >> 32);
            int var9 = (int)var7.getLongKey();
            CUjChIViAv.NWDunPDJjK var10 = (CUjChIViAv.NWDunPDJjK)var7.getValue();
            CUjChIViAv.NWDunPDJjK var11 = (CUjChIViAv.NWDunPDJjK)var3.get(var7.getLongKey());
            if ((var8 & 1) == 0 && (var9 & 1) == 0 && var10.top() != Integer.MIN_VALUE && var11 != null) {
               this.all++;
               this.foEzBUCCjT = this.foEzBUCCjT + (Math.abs(var11.top() - var10.top()) <= 2 ? 1 : 0);
               int var12 = var4.getBaseHeight(var8, var9, Types.OCEAN_FLOOR_WG, var1, var5) - 1;
               this.fRSKLAVuPf = this.fRSKLAVuPf + (Math.abs(var12 - var10.top()) <= 2 ? 1 : 0);
            }
         }
      }
   }

   public record NIRkcZoovj(List<int[]> areas, Object2IntOpenHashMap<String> trunks, Object2IntOpenHashMap<String> columns) {
   }

   public record NPuucHnYNC(Set<String> readBiomes, Set<String> offBiomes, boolean liveBiomes, String report) {
   }
}
