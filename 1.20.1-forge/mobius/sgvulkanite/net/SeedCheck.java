package mobius.sgvulkanite.net;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import mobius.seedgen.core.platform.Loader;
import mobius.seedgen.p548468a6.CZJsdmWYOi;
import mobius.seedgen.pc67daf3f.COGRzFzblz;
import mobius.seedgen.pc67daf3f.CbtZMaEVcB;
import mobius.seedgen.pc67daf3f.CdsZevemoJ;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p3812cd76.CtoLeuhcCk;
import mobius.sgvulkanite.pe5bbb577.CqDxvKXvBA;
import net.minecraft.client.Minecraft;
import net.minecraft.core.QuartPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import org.jspecify.annotations.Nullable;

public final class SeedCheck {
   private static final int CHUNKS = 48;
   private static final int[][] COLUMNS = new int[][]{{3, 3}, {11, 3}, {3, 11}, {11, 11}};
   private static final double BIOMES_NEEDED = 0.8;
   private static final double HEIGHTS_NEEDED = 0.6;
   private static final int HEIGHT_SLACK = 3;
   private static final List<SeedCheck.Sample> SAMPLES = new ArrayList<>();
   private static final Set<Long> SEEN = new HashSet<>();
   private static volatile boolean checking;
   private static volatile boolean told;
   private static volatile String result = "Not compared with the server yet.";
   private static final AtomicInteger CHECKS = new AtomicInteger();
   private static final List<String> MISSES = new ArrayList<>();
   private static final Map<String, Integer> PAIRS = new TreeMap<>();
   private static final boolean DEBUG = Boolean.getBoolean("sgvulkanite.seedcheckdebug");

   private SeedCheck() {
   }

   public static String summary() {
      return result;
   }

   public static int checks() {
      return CHECKS.get();
   }

   public static void newServer() {
      reset();
      told = false;
   }

   public static synchronized void reset() {
      SAMPLES.clear();
      SEEN.clear();
      checking = false;
      result = "Not compared with the server yet.";
   }

   public static void chunkLoaded(LevelChunk var0, ServerLevel var1, @Nullable CtoLeuhcCk var2) {
      if (!checking && SEEN.add(var0.m_7697_().m_45588_())) {
         int var3 = var0.m_141937_() + var0.m_141928_();
         MutableBlockPos var4 = new MutableBlockPos();

         for (int[] var8 : COLUMNS) {
            int var9 = var0.m_7697_().m_45604_() + var8[0];
            int var10 = var0.m_7697_().m_45605_() + var8[1];

            int var11;
            for (var11 = Math.min(var3 - 1, var0.m_5885_(Types.WORLD_SURFACE, var8[0], var8[1])); var11 > var0.m_141937_(); var11--) {
               BlockState var12 = var0.m_8055_(var4.m_122178_(var9, var11, var10));
               if (var12.m_280555_() && var12.m_60819_().m_76178_() && !var12.m_204336_(BlockTags.f_13035_) && !var12.m_204336_(BlockTags.f_13106_)) {
                  break;
               }
            }

            String var22 = var0.m_203495_(QuartPos.m_175400_(var9), QuartPos.m_175400_(var11 + 1), QuartPos.m_175400_(var10))
               .m_203543_()
               .map(var0x -> var0x.m_135782_().toString())
               .orElse("?");
            String var13 = BuiltInRegistries.f_256975_.m_7981_(var0.m_8055_(var4.m_122178_(var9, var11, var10)).m_60734_()).toString();
            synchronized (SeedCheck.class) {
               SAMPLES.add(new SeedCheck.Sample(var9, var10, var11, var22, var13));
            }
         }

         if (SEEN.size() >= 48) {
            checking = true;
            List var19;
            synchronized (SeedCheck.class) {
               var19 = List.copyOf(SAMPLES);
            }

            Thread var21 = new Thread(() -> compare(var19, var1, var2), "SGVulkanite seed check");
            var21.setDaemon(true);
            var21.setPriority(1);
            var21.start();
         }
      }
   }

   private static void compare(List<SeedCheck.Sample> var0, ServerLevel var1, @Nullable CtoLeuhcCk var2) {
      ChunkGenerator var3 = var1.m_7726_().m_8481_();
      RandomState var4 = var1.m_7726_().m_214994_();
      byte var5 = 0;
      byte var6 = 0;
      int[] var7 = new int[9];
      ArrayList var8 = new ArrayList();

      for (SeedCheck.Sample var10 : var0) {
         int var11;
         String var12;
         try {
            var11 = var3.m_214096_(var10.x, var10.z, Types.OCEAN_FLOOR_WG, var1, var4) - 1;
            var12 = var3.m_62218_()
               .m_203407_(QuartPos.m_175400_(var10.x), QuartPos.m_175400_(var10.ground + 1), QuartPos.m_175400_(var10.z), CZJsdmWYOi.mfAdaGgOdd(var4))
               .m_203543_()
               .map(var0x -> var0x.m_135782_().toString())
               .orElse("?");
         } catch (RuntimeException var17) {
            continue;
         }

         var5 += var12.equals(var10.biome) ? 1 : 0;
         int var13 = var10.ground - var11;
         if ((!var12.equals(var10.biome) || Math.abs(var13) > 3) && var8.size() < 8) {
            var8.add(var10.x + " " + var10.z + ": server " + var10.biome + " y " + var10.ground + ", seed " + var12 + " y " + var11);
         }

         var6 += Math.abs(var13) <= 3 ? 1 : 0;
         var7[Math.max(0, Math.min(var7.length - 1, var13 + 3 + 1))]++;
      }

      double var18 = (double)var5 / var0.size();
      double var19 = (double)var6 / var0.size();
      int[] var20 = var2 == null ? new int[2] : groundBlocks(var0, var2);
      String var14 = var20[1] == 0 ? "" : String.format(Locale.ROOT, ", ground blocks %.0f%%", var20[0] * 100.0 / var20[1]);
      boolean var15 = var18 >= 0.8 && var19 >= 0.6;
      CHECKS.incrementAndGet();
      result = String.format(
         Locale.ROOT,
         "Compared with the server: biomes %.0f%%, ground heights %.0f%%%s match (%s).",
         var18 * 100.0,
         var19 * 100.0,
         var14,
         var15 ? "fine" : "does not match"
      );
      SGVulkanite.LOGGER
         .info(
            "SGVK D0264 {} {} {} {} {} {} {}",
            new Object[]{
               var0.size(),
               Integer.valueOf(var5),
               Integer.valueOf(var6),
               3,
               4,
               Arrays.toString(var7),
               var8.isEmpty() ? "" : "; differing: " + String.join("; ", var8)
            }
         );
      if (!var15 && !told) {
         told = true;
         Minecraft var16 = Minecraft.m_91087_();
         var16.execute(
            () -> {
               if (var16.f_91074_ != null) {
                  List var5x = WorldgenShare.shapingMods(false)
                     .stream()
                     .filter(var0xx -> !WorldgenShare.everywhere(var0xx))
                     .map(var0xx -> Loader.IT.mod(var0xx).map(var0xxx -> var0xxx.name()).orElse(var0xx))
                     .toList();
                  var16.f_91074_
                     .m_5661_(
                        Component.m_237113_(
                           String.format(
                                 Locale.ROOT,
                                 "SGVulkanite: The LODs from this seed do not match what the server sends (biomes %.0f%%, ground heights %.0f%% match). Check the world type, that the servers worldgen mods are in your mods folder with the same versions and configs as on the server, and that its data packs are in %s.",
                                 var18 * 100.0,
                                 var19 * 100.0,
                                 "SGVK-server-mods-and-datapacks"
                              )
                              + (
                                 var5x.isEmpty()
                                    ? " Your game has no mods that change world generation."
                                    : " Mods in your game that change world generation: "
                                       + String.join(", ", var5x.subList(0, Math.min(12, var5x.size())))
                                       + (var5x.size() > 12 ? " and " + (var5x.size() - 12) + " more" : "")
                                       + "."
                              )
                        ),
                        false
                     );
               }
            }
         );
      }
   }

   private static int[] groundBlocks(List<SeedCheck.Sample> var0, CtoLeuhcCk var1) {
      HashMap var2 = new HashMap();

      for (SeedCheck.Sample var4 : var0) {
         var2.computeIfAbsent(CqDxvKXvBA.mTvccGlUTp(0, var4.x, var4.z), var0x -> new ArrayList<>()).add(var4);
      }

      int[] var18 = new int[2];
      CdsZevemoJ var19 = new CdsZevemoJ(false, false, true, false);
      final int var5 = var1.terrain().mAcsIPtmRR().minY();
      final HashMap var6 = new HashMap();

      for (Entry var8 : var2.entrySet()) {
         long var9 = (Long)var8.getKey();
         int var11 = CqDxvKXvBA.mOJNjArjJy(var9);
         int var12 = CqDxvKXvBA.myXvDAMGur(var9);
         var6.clear();

         try {
            var1.terrain()
               .myupLjEYBB(
                  var11,
                  var12,
                  CqDxvKXvBA.mTGmsjlVvp(0),
                  1,
                  var19,
                  new COGRzFzblz.NZKBScwbjs() {
                     @Override
                     public boolean wantsChunk(int var1, int var2x) {
                        return true;
                     }

                     @Override
                     public void column(int var1, int var2x, int var3, CbtZMaEVcB var4) {
                        int var5x = Integer.MIN_VALUE;
                        String var6x = null;

                        for (int var7 = 0; var7 < var4.count(); var7++) {
                           BlockState var8x = var4.state(var7);
                           if (var8x != null
                              && var8x.m_280555_()
                              && var8x.m_60819_().m_76178_()
                              && !var8x.m_204336_(BlockTags.f_13035_)
                              && !var8x.m_204336_(BlockTags.f_13106_)
                              && var4.top(var7) > var5x) {
                              var5x = var4.top(var7);
                              var6x = BuiltInRegistries.f_256975_.m_7981_(var8x.m_60734_()).toString();
                           }
                        }

                        if (var6x != null) {
                           var6.put((long)var1 << 32 | var2x & 4294967295L, var5 + var5x - 1 + "|" + var6x);
                        }
                     }

                     @Override
                     public void chunkFinished(int var1, int var2x) {
                     }
                  }
               );
         } catch (RuntimeException var17) {
            if (MISSES.size() < 12) {
               MISSES.add("tile " + var11 + " " + var12 + " not built: " + var17);
            }
            continue;
         }

         if (var6.isEmpty() && MISSES.size() < 12) {
            MISSES.add("tile " + var11 + " " + var12 + " gave no columns");
         }

         for (SeedCheck.Sample var14 : (List)var8.getValue()) {
            String var15 = (String)var6.get((long)var14.x << 32 | var14.z & 4294967295L);
            if (var15 != null && Integer.parseInt(var15.substring(0, var15.indexOf(124))) == var14.ground) {
               var18[1]++;
               String var16 = var15.substring(var15.indexOf(124) + 1);
               if (var16.equals(var14.block)) {
                  var18[0]++;
               } else {
                  PAIRS.merge(
                     var14.biome.replace("minecraft:", "") + " " + var14.block.replace("minecraft:", "") + " -> " + var16.replace("minecraft:", ""),
                     1,
                     Integer::sum
                  );
               }
            } else if (DEBUG && MISSES.size() < 12) {
               MISSES.add(var14.x + " " + var14.z + " ground " + var14.ground + " vs " + var15);
            }
         }
      }

      if (!MISSES.isEmpty() || !PAIRS.isEmpty()) {
         SGVulkanite.LOGGER
            .info(
               "SGVK D0265 {} {}",
               PAIRS.entrySet()
                  .stream()
                  .sorted(Entry.<String, Integer>comparingByValue().reversed())
                  .map(var0x -> var0x.getValue() + "x " + var0x.getKey())
                  .toList(),
               MISSES
            );
         MISSES.clear();
         PAIRS.clear();
      }

      return var18;
   }

   private record Sample(int x, int z, int ground, String biome, String block) {
   }
}
