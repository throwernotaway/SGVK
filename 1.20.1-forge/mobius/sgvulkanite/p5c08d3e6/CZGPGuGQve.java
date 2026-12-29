package mobius.sgvulkanite.p5c08d3e6;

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
import mobius.seedgen.pc67daf3f.COGRzFzblz;
import mobius.seedgen.pc67daf3f.CqJHARWxaT;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p3812cd76.CGmSozTlAy;
import mobius.sgvulkanite.p3812cd76.CocwYxrLIa;
import mobius.sgvulkanite.pe5bbb577.CChjTdTlJe;
import mobius.sgvulkanite.pf47f8a2d.CEwgbRNJzB;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.biome.Biome;
import org.jspecify.annotations.Nullable;

public final class CZGPGuGQve {
   public static final boolean OFF = Boolean.getBoolean("sgvulkanite.noextract");
   public static final Set<String> DONE = ConcurrentHashMap.newKeySet();
   public static final Map<String, List<CZVsPZwkcE.Result>> LAST = new ConcurrentHashMap<>();
   private static final AtomicBoolean fDMzFtZAvw = new AtomicBoolean();
   private static volatile @Nullable Thread againThread;

   private CZGPGuGQve() {
   }

   private static String mDUdyiYUWX(CZVsPZwkcE.Result var0) {
      return CrYiZJjtaT.biomeOf(var0.biome().id());
   }

   public static boolean run(ServerLevel var0, COGRzFzblz var1) {
      return run(var0, var1, null, false, () -> {});
   }

   public static boolean run(ServerLevel var0, COGRzFzblz var1, @Nullable CGmSozTlAy var2, boolean var3, Runnable var4) {
      if (OFF) {
         DONE.add(var0.m_46472_().m_135782_().toString());
         return false;
      }

      List var5 = CrYiZJjtaT.missing(var0);
      String var6 = System.getProperty("sgvulkanite.learnonly");
      if (var6 != null) {
         List var7 = List.of(var6.split(","));
         var5 = var5.stream().filter(var1x -> var1x.m_203543_().map(var1xx -> var7.contains(var1xx.m_135782_().toString())).orElse(false)).toList();
      }

      if (var3) {
         Set var11 = var2.unknownBiomes().keySet();
         var5 = var5.stream().filter(var11::contains).toList();
      }

      if (!fDMzFtZAvw.compareAndSet(false, true)) {
         return false;
      }

      try {
         return learn(var0, var1, var2, var5, var3, var4, false);
      } finally {
         fDMzFtZAvw.set(false);
      }
   }

   public static boolean running() {
      return fDMzFtZAvw.get();
   }

   public static void stopAgain() {
      Thread var0 = againThread;
      if (var0 != null) {
         var0.interrupt();
      }
   }

   public static @Nullable String again(
      ServerLevel var0, @Nullable COGRzFzblz var1, @Nullable CGmSozTlAy var2, @Nullable Holder<Biome> var3, boolean var4, Runnable var5
   ) {
      return again(var0, var1, var2, var3, null, var4, var5);
   }

   public static @Nullable String again(
      ServerLevel var0,
      @Nullable COGRzFzblz var1,
      @Nullable CGmSozTlAy var2,
      @Nullable Holder<Biome> var3,
      @Nullable Holder<Biome> var4,
      boolean var5,
      Runnable var6
   ) {
      if (OFF) {
         return "SGVulkanite: Learning biomes is turned off (-Dsgvulkanite.noextract).";
      }

      List var7 = CrYiZJjtaT.missing(var0, true);
      Set var8 = CZVsPZwkcE.undergroundOnly(var0.m_7726_().m_8481_().m_62218_());
      if (var3 != null) {
         String var9 = var3.m_203543_().map(var0x -> var0x.m_135782_().toString()).orElse("?");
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

         List var11 = CrYiZJjtaT.learnable(var0).stream().filter(var1x -> !var8.contains(var1x)).toList();
         if (var11.isEmpty()) {
            return "SGVulkanite: Every biome of " + var0.m_46472_().m_135782_() + " is the game's own, nothing to learn.";
         }

         var7 = var4 != null && var11.contains(var4) ? List.of(var4) : var11;
      }

      if (!fDMzFtZAvw.compareAndSet(false, true)) {
         return var5 ? "SGVulkanite: Already learning biomes, wait for it to finish." : null;
      }

      List var12 = var7;
      Thread var10 = new Thread(() -> {
         CChjTdTlJe.mJcQcdvBnb();

         try {
            if (learn(var0, var1, var2, var12, !var5, var6, var5)) {
               var6.run();
            }
         } finally {
            fDMzFtZAvw.set(false);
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
      ServerLevel var0, @Nullable COGRzFzblz var1, @Nullable CGmSozTlAy var2, List<Holder<Biome>> var3, boolean var4, Runnable var5, boolean var6
   ) {
      String var7 = var0.m_46472_().m_135782_().toString();
      Set var8 = CZVsPZwkcE.undergroundOnly(var0.m_7726_().m_8481_().m_62218_());
      int var9 = (int)var3.stream().filter(var8::contains).count();
      if (var9 > 0) {
         Multiplayer.LOGGER
            .info(
               "SGVK D0190 {} {} {}",
               new Object[]{
                  var9,
                  var7,
                  var3.stream().filter(var8::contains).map(var0x -> var0x.m_203543_().map(var0xx -> var0xx.m_135782_().toString()).orElse("?")).toList()
               }
            );
         var3 = var3.stream().filter(var1x -> !var8.contains(var1x)).toList();
      }

      if (Boolean.getBoolean("sgvulkanite.learndry")) {
         Multiplayer.LOGGER.info("SGVK D0191 {} {}", var7, var3.size());

         for (Holder var32 : var3) {
            Multiplayer.LOGGER.info("SGVK D0192 {} {}", var7, CrYiZJjtaT.whyMissing(var0, var32));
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
         Multiplayer.LOGGER.info("SGVK D0193 {} {}", var3.size(), var7);
         List var10 = var3.stream()
            .map(var0x -> var0x.m_203543_().map(var0xx -> var0xx.m_135782_().toString()).orElse("?:?"))
            .map(
               var1x -> !CrYiZJjtaT.vanilla(var1x)
                  ? var1x.substring(0, var1x.indexOf(58))
                  : (CrYiZJjtaT.generatorTag(var0).isEmpty() ? "vanilla biomes changed by mods" : "vanilla biomes on this worlds terrain")
            )
            .distinct()
            .sorted()
            .toList();
         HashSet var11 = new HashSet();

         for (Holder var13 : var3) {
            var11.add(var13.m_203543_().map(var0x -> var0x.m_135782_().toString()).orElse("?:?"));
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

         int var14 = CrYiZJjtaT.generatorTag(var0).isEmpty() ? CocwYxrLIa.mslskjMYDh(Math.max(1, Runtime.getRuntime().availableProcessors() / 3)) : 1;
         ExecutorService var15 = Executors.newFixedThreadPool(var14, var0x -> {
            Thread var1x = new Thread(var0x, "SGVulkanite rules worker");
            var1x.setDaemon(true);
            var1x.setPriority(1);
            return var1x;
         });
         long var16 = System.nanoTime();
         long var18 = CZVsPZwkcE.origin(var0);
         int[] var20 = new int[]{0};
         int[] var21 = new int[]{0};
         int[] var22 = new int[]{0};
         CZVsPZwkcE var23 = new CZVsPZwkcE(var0, var15, var1);
         if (var2 != null) {
            var23.wide = !var2.isTellus();
            var23.seen = var2.unknownBiomes();
         }

         try {
            List var24 = var23.extract(var3, var6x -> {
               try {
                  CrYiZJjtaT.save(var0, var6x.biome());

                  for (CrYiZJjtaT.Biome var8x : var6x.marked()) {
                     CrYiZJjtaT.save(var0, var8x);
                  }

                  var20[0]++;
                  if (var11.contains(mDUdyiYUWX(var6x))) {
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
               if (CrYiZJjtaT.generatorTag(var0).isEmpty()) {
                  CrYiZJjtaT.notFound(var0, var3x, var18);
               }
            });
            LAST.put(var7, var24);
         } catch (RuntimeException | LinkageError var29) {
            Multiplayer.LOGGER.warn("SGVK D0194 {}", var7, var29);
         } finally {
            var15.shutdownNow();
         }

         if (CqJHARWxaT.TIMES != null) {
            Multiplayer.LOGGER
               .info(
                  "SGVK D0195 {}",
                  CqJHARWxaT.TIMES
                     .entrySet()
                     .stream()
                     .sorted(Entry.<String, Long>comparingByValue().reversed())
                     .limit(12L)
                     .map(var0x -> var0x.getKey() + " " + var0x.getValue() / 1000000L + " ms")
                     .toList()
               );
         }

         DONE.add(var7);
         Multiplayer.LOGGER
            .info(
               "SGVK D0196 {} {} {} {} {}",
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
            MutableComponent var26 = Component.m_237113_(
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
               var26.m_7220_(CEwgbRNJzB.mPtfEtNFDj("/sgvulkanite relearn", "/sgvulkanite relearn"));
            }

            SGVulkanite.tell(var26);
         }

         return var20[0] > 0;
      }
   }
}
