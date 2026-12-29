package mobius.sgvulkanite.pd4f252d9;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import mobius.seedgen.p3e22e553.CJxzxtYSLq;
import mobius.seedgen.p3e22e553.CNhGsBuggU;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p9b923859.CPxCaHxYRh;
import mobius.sgvulkanite.p9defe60e.CkSaBBfIbf;
import mobius.sgvulkanite.p9defe60e.CnGVsaJpEC;
import mobius.sgvulkanite.pf0b2386f.CeBZoWXXxt;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.biome.Biome;
import org.jspecify.annotations.Nullable;

public final class CEiuPcBuSN {
   public static final boolean OFF = Boolean.getBoolean("sgvulkanite.noextract");
   public static final Set<String> DONE = ConcurrentHashMap.newKeySet();
   public static final Map<String, List<CgpzEpbzIA.Result>> LAST = new ConcurrentHashMap<>();
   private static final AtomicBoolean fjXRTsYRRV = new AtomicBoolean();
   private static volatile @Nullable Thread againThread;

   private CEiuPcBuSN() {
   }

   private static String mpsNVRMsOn(CgpzEpbzIA.Result var0) {
      return CqbaioZOlu.biomeOf(var0.biome().id());
   }

   public static boolean run(ServerLevel var0, CJxzxtYSLq var1) {
      return run(var0, var1, null, false, () -> {});
   }

   public static boolean run(ServerLevel var0, CJxzxtYSLq var1, @Nullable CnGVsaJpEC var2, boolean var3, Runnable var4) {
      if (OFF) {
         DONE.add(var0.dimension().identifier().toString());
         return false;
      }

      List var5 = CqbaioZOlu.missing(var0);
      String var6 = System.getProperty("sgvulkanite.learnonly");
      if (var6 != null) {
         List var7 = List.of(var6.split(","));
         var5 = var5.stream().filter(var1x -> var1x.unwrapKey().map(var1xx -> var7.contains(var1xx.identifier().toString())).orElse(false)).toList();
      }

      if (var3) {
         Set var11 = var2.unknownBiomes().keySet();
         var5 = var5.stream().filter(var11::contains).toList();
      }

      if (!fjXRTsYRRV.compareAndSet(false, true)) {
         return false;
      }

      try {
         return learn(var0, var1, var2, var5, var3, var4, false);
      } finally {
         fjXRTsYRRV.set(false);
      }
   }

   public static boolean running() {
      return fjXRTsYRRV.get();
   }

   public static void stopAgain() {
      Thread var0 = againThread;
      if (var0 != null) {
         var0.interrupt();
      }
   }

   public static @Nullable String again(
      ServerLevel var0, @Nullable CJxzxtYSLq var1, @Nullable CnGVsaJpEC var2, @Nullable Holder<Biome> var3, boolean var4, Runnable var5
   ) {
      return again(var0, var1, var2, var3, null, var4, var5);
   }

   public static @Nullable String again(
      ServerLevel var0,
      @Nullable CJxzxtYSLq var1,
      @Nullable CnGVsaJpEC var2,
      @Nullable Holder<Biome> var3,
      @Nullable Holder<Biome> var4,
      boolean var5,
      Runnable var6
   ) {
      if (OFF) {
         return "SGVulkanite: Learning biomes is turned off (-Dsgvulkanite.noextract).";
      }

      List var7 = CqbaioZOlu.missing(var0, true);
      Set var8 = CgpzEpbzIA.undergroundOnly(var0.getChunkSource().getGenerator().getBiomeSource());
      if (var3 != null) {
         String var9 = var3.unwrapKey().map(var0x -> var0x.identifier().toString()).orElse("?");
         if (!var7.contains(var3)) {
            return var5 ? "SGVulkanite: " + var9 + " is known already." : null;
         }

         if (var8.contains(var3)) {
            return var5 ? "SGVulkanite: " + var9 + " is a cave biome and only shows with Caves enabled." : null;
         }

         var7 = List.of(var3);
      }

      if (var7.stream().allMatch(var8::contains)) {
         if (!var5) {
            return null;
         }

         List var11 = CqbaioZOlu.learnable(var0).stream().filter(var1x -> !var8.contains(var1x)).toList();
         if (var11.isEmpty()) {
            return "SGVulkanite: Every biome of " + var0.dimension().identifier() + " is the game's own, nothing to learn.";
         }

         var7 = var4 != null && var11.contains(var4) ? List.of(var4) : var11;
      }

      if (!fjXRTsYRRV.compareAndSet(false, true)) {
         return var5 ? "SGVulkanite: Already learning biomes, wait for it to finish." : null;
      }

      List var12 = var7;
      Thread var10 = new Thread(() -> {
         CPxCaHxYRh.mDZDJzruHa();

         try {
            if (learn(var0, var1, var2, var12, !var5, var6, var5)) {
               var6.run();
            }
         } finally {
            fjXRTsYRRV.set(false);
            againThread = null;
         }
      }, "SGVulkanite relearn");
      againThread = var10;
      var10.setDaemon(true);
      var10.setPriority(1);
      var10.start();
      return null;
   }

   private static boolean learn(
      ServerLevel var0, @Nullable CJxzxtYSLq var1, @Nullable CnGVsaJpEC var2, List<Holder<Biome>> var3, boolean var4, Runnable var5, boolean var6
   ) {
      String var7 = var0.dimension().identifier().toString();
      Set var8 = CgpzEpbzIA.undergroundOnly(var0.getChunkSource().getGenerator().getBiomeSource());
      int var9 = (int)var3.stream().filter(var8::contains).count();
      if (var9 > 0) {
         Multiplayer.LOGGER
            .info(
               "SGVK D0185 {} {} {}",
               new Object[]{
                  var9,
                  var7,
                  var3.stream().filter(var8::contains).map(var0x -> var0x.unwrapKey().map(var0xx -> var0xx.identifier().toString()).orElse("?")).toList()
               }
            );
         var3 = var3.stream().filter(var1x -> !var8.contains(var1x)).toList();
      }

      if (Boolean.getBoolean("sgvulkanite.learndry")) {
         Multiplayer.LOGGER.info("SGVK D0186 {} {}", var7, var3.size());

         for (Holder var32 : var3) {
            Multiplayer.LOGGER.info("SGVK D0187 {} {}", var7, CqbaioZOlu.whyMissing(var0, var32));
         }

         DONE.add(var7);
         LAST.put(var7, List.of());
         return false;
      } else if (var3.isEmpty()) {
         DONE.add(var7);
         if (var6) {
            SGVulkanite.tell("SGVulkanite: Every biome of " + var7 + " is known.");
         }

         return false;
      } else {
         Multiplayer.LOGGER.info("SGVK D0188 {} {}", var3.size(), var7);
         List var10 = var3.stream()
            .map(var0x -> var0x.unwrapKey().map(var0xx -> var0xx.identifier().toString()).orElse("?:?"))
            .map(
               var1x -> !CqbaioZOlu.vanilla(var1x)
                  ? var1x.substring(0, var1x.indexOf(58))
                  : (CqbaioZOlu.generatorTag(var0).isEmpty() ? "vanilla biomes changed by mods" : "vanilla biomes on this worlds terrain")
            )
            .distinct()
            .sorted()
            .toList();
         HashSet var11 = new HashSet();

         for (Holder var13 : var3) {
            var11.add(var13.unwrapKey().map(var0x -> var0x.identifier().toString()).orElse("?:?"));
         }

         List var33 = var10;
         boolean var34 = !var6 && (var4 || var2 != null && !var2.isTellus() || var11.isEmpty());
         if (!var34) {
            SGVulkanite.tell(
               "SGVulkanite: Learning "
                  + var11.size()
                  + (var11.size() == 1 ? " biome" : " biomes")
                  + " ("
                  + String.join(", ", var33.subList(0, Math.min(4, var33.size())))
                  + (var33.size() > 4 ? " and " + (var33.size() - 4) + " more" : "")
                  + ")"
            );
         }

         int var14 = CqbaioZOlu.generatorTag(var0).isEmpty() ? CkSaBBfIbf.mXUmqOEQvj(Math.max(1, Runtime.getRuntime().availableProcessors() / 3)) : 1;
         ExecutorService var15 = Executors.newFixedThreadPool(var14, var0x -> {
            Thread var1x = new Thread(var0x, "SGVulkanite rules worker");
            var1x.setDaemon(true);
            var1x.setPriority(1);
            return var1x;
         });
         long var16 = System.nanoTime();
         long var18 = CgpzEpbzIA.origin(var0);
         int[] var20 = new int[]{0};
         int[] var21 = new int[]{0};
         int[] var22 = new int[]{0};
         CgpzEpbzIA var23 = new CgpzEpbzIA(var0, var15, var1);
         if (var2 != null) {
            var23.wide = !var2.isTellus();
            var23.seen = var2.unknownBiomes();
         }

         try {
            List var24 = var23.extract(var3, var6x -> {
               try {
                  CqbaioZOlu.save(var0, var6x.biome());

                  for (CqbaioZOlu.Biome var8x : var6x.marked()) {
                     CqbaioZOlu.save(var0, var8x);
                  }

                  var20[0]++;
                  if (var11.contains(mpsNVRMsOn(var6x))) {
                     var21[0]++;
                     if (var6x.note().startsWith("a cave biome")) {
                        var22[0]++;
                     }
                  }

                  var5.run();
               } catch (IOException var9x) {
                  Multiplayer.LOGGER.warn("SGVulkanite could not save the rules of {}", var6x.biome().id(), var9x);
               }
            }, var3x -> {
               if (CqbaioZOlu.generatorTag(var0).isEmpty()) {
                  CqbaioZOlu.notFound(var0, var3x, var18);
               }
            });
            LAST.put(var7, var24);
         } catch (RuntimeException | LinkageError var29) {
            Multiplayer.LOGGER.warn("SGVK D0189 {}", var7, var29);
         } finally {
            var15.shutdownNow();
         }

         if (CNhGsBuggU.TIMES != null) {
            Multiplayer.LOGGER
               .info(
                  "SGVK D0190 {}",
                  CNhGsBuggU.TIMES
                     .entrySet()
                     .stream()
                     .sorted(Entry.comparingByValue().reversed())
                     .limit(12L)
                     .map(var0x -> (String)var0x.getKey() + " " + (Long)var0x.getValue() / 1000000L + " ms")
                     .toList()
               );
         }

         DONE.add(var7);
         Multiplayer.LOGGER
            .info(
               "SGVK D0191 {} {} {} {} {}",
               new Object[]{
                  var20[0],
                  var3.size(),
                  var7,
                  (System.nanoTime() - var16) / 1000000000L,
                  Thread.currentThread().isInterrupted() ? " (stopped, world closed)" : ""
               }
            );
         if (var34) {
            if (var21[0] > 0 && !Thread.currentThread().isInterrupted()) {
               SGVulkanite.tell("SGVulkanite: Learned " + var21[0] + (var21[0] == 1 ? " more biome" : " more biomes"));
            }
         } else if (!Thread.currentThread().isInterrupted()) {
            int var35 = (int)var23.caves.stream().filter(var11::contains).count();
            int var25 = var11.size() - var35 - var21[0];
            MutableComponent var26 = Component.literal(
               "SGVulkanite: Learned "
                  + var21[0]
                  + " of "
                  + (var11.size() - var35)
                  + " biomes in "
                  + (System.nanoTime() - var16) / 1000000000L
                  + " s"
                  + (var22[0] > 0 ? " (" + var22[0] + (var22[0] == 1 ? " is a cave biome" : " are cave biomes") + ", drawn with Caves)" : "")
                  + (var25 > 0 ? ", " + var25 + " not found nearby yet. They are learned when you come near one, or standing in one: " : ".")
            );
            if (var25 > 0) {
               var26.append(CeBZoWXXxt.mDTnOzpsqA("/sgvulkanite relearn", "/sgvulkanite relearn"));
            }

            SGVulkanite.tell(var26);
         }

         return var20[0] > 0;
      }
   }
}
