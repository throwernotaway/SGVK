package mobius.sgvulkanite.net;

import com.google.gson.Gson;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.Migration;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.platform.Net;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.ClickEvent.Action;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.RandomState;
import org.jspecify.annotations.Nullable;

public final class SharedWorldgen {
   private static final Gson GSON = new Gson();
   private static final String STATE = "worldgen.json";
   private static final long SERVER_FILES_MS = 600000L;
   private static final double SAME = 0.9;
   private static volatile WorldgenShare.@Nullable Offer offer;
   private static volatile SharedWorldgen.Status status = SharedWorldgen.Status.NONE;
   private static volatile String detail = "";
   private static volatile SharedWorldgen.@Nullable Opened opened;
   private static final Map<Integer, Path> HAVE = new ConcurrentHashMap<>();
   private static volatile List<Integer> missing = List.of();
   private static volatile List<Integer> code = List.of();
   private static final Map<String, Boolean> CHECKED = new ConcurrentHashMap<>();
   private static volatile boolean askedEarly;

   private SharedWorldgen() {
   }

   public static SharedWorldgen.Status status() {
      return status;
   }

   public static String detail() {
      return detail;
   }

   public static void reset() {
      offer = null;
      status = SharedWorldgen.Status.NONE;
      detail = "";
      opened = null;
      HAVE.clear();
      CHECKED.clear();
      askedEarly = false;
      missing = List.of();
      code = List.of();
   }

   public static boolean ready() {
      return status == SharedWorldgen.Status.READY && opened != null;
   }

   public static boolean serverStreams() {
      WorldgenShare.Offer var0 = offer;
      return var0 == null || var0.streams();
   }

   public static void offered(Minecraft var0, WorldgenShare.Offer var1) {
      reset();
      offer = var1;
      if (var1.samples().isEmpty()) {
         detail = "the server streams the LODs";
      } else {
         HashMap var2 = new HashMap();
         Loader.IT.mods().forEach(var1x -> var2.put(var1x.id(), var1x.version()));
         ArrayList var3 = new ArrayList();
         ArrayList var4 = new ArrayList();
         ArrayList var5 = new ArrayList();
         long var6 = 0L;

         for (int var8 = 0; var8 < var1.entries().size(); var8++) {
            WorldgenShare.Entry var9 = var1.entries().get(var8);
            if (var9.kind() != 0 || !var2.containsKey(var9.modId())) {
               Path var10 = cached(var9);
               if (var9.code() && var9.kind() == 0 && WorldgenFiles.disabledCopy(var9.modId()) != null) {
                  var5.add(var9.name() + " (" + WorldgenFiles.disabledCopy(var9.modId()).getFileName() + ")");
               } else if (var9.code()) {
                  var4.add(var8);
                  if (var10 != null) {
                     HAVE.put(var8, var10);
                  } else {
                     var6 += var9.size();
                  }
               } else if (var10 != null) {
                  HAVE.put(var8, var10);
               } else {
                  var3.add(var8);
                  var6 += var9.size();
               }
            }
         }

         missing = List.copyOf(var3);
         code = List.copyOf(var4);
         if (!var5.isEmpty()) {
            SGVulkanite.LOGGER.info("SGVK D0286 {}", var5);
            if (var0.f_91074_ != null) {
               var0.f_91074_
                  .m_5661_(
                     Component.m_237113_(
                        "SGVulkanite: This server shares its worldgen, so your game can generate the LODs itself. It needs "
                           + String.join(", ", var5)
                           + ", which "
                           + (var5.size() == 1 ? "is" : "are")
                           + " turned off in the mods folder, most likely by the launcher. Turn "
                           + (var5.size() == 1 ? "it" : "them")
                           + " on and restart the game. "
                           + (var1.streams() ? "Until then the server sends the LODs." : "")
                     ),
                     false
                  );
            }

            if (var4.isEmpty()) {
               status = SharedWorldgen.Status.NEEDS_MODS;
               detail = "turned off in the launcher: " + var5;
               return;
            }
         }

         SharedWorldgen.State var11 = readState(var0);
         if (!var4.isEmpty()) {
            status = SharedWorldgen.Status.NEEDS_MODS;
            detail = "needs " + names(var1, var4) + " installed";
            SGVulkanite.LOGGER.info("SGVK D0287 {}", names(var1, var4));
            if (!var1.id().equals(var11.toldMods())) {
               writeState(var0, new SharedWorldgen.State(var11.accepted(), var11.declined(), var1.id()));
               ask(var0, var6);
            }
         } else {
            if (!var3.isEmpty()) {
               if (var1.id().equals(var11.declined())) {
                  status = SharedWorldgen.Status.DECLINED;
                  detail = "declined for this server";
               } else {
                  status = SharedWorldgen.Status.OFFERED;
                  ask(var0, var6);
               }
            } else {
               start(var0);
            }
         }
      }
   }

   private static String names(WorldgenShare.Offer var0, List<Integer> var1) {
      List var2 = var1.stream().map(var1x -> var0.entries().get(var1x).name()).toList();
      return String.join(", ", var2.subList(0, Math.min(8, var2.size()))) + (var2.size() > 8 ? " and " + (var2.size() - 8) + " more" : "");
   }

   private static void ask(Minecraft var0, long var1) {
      WorldgenShare.Offer var3 = offer;
      if (var3 != null && var0.f_91074_ != null) {
         String var4 = var1 > 0L ? String.format(Locale.ROOT, " (about %.1f MB)", var1 / 1048576.0) : "";
         String var5 = var3.streams() ? "Until then the server sends the LODs." : "Until then only explored chunks are shown.";
         MutableComponent var6;
         if (!code.isEmpty()) {
            var6 = Component.m_237113_(
               "SGVulkanite: This server shares its worldgen, so your game can generate the LODs itself, lowering the server load. It needs mods you do not have: "
                  + names(var3, code)
                  + (missing.isEmpty() ? "" : ", and " + missing.size() + " data file(s)")
                  + var4
                  + ". This version does not download them: add them yourself from a site you trust, then restart the game. "
                  + var5
                  + " "
            );
         } else {
            var6 = Component.m_237113_(
               "SGVulkanite: This server shares its worldgen, so your game can generate the LODs itself, lowering the server load. It needs "
                  + missing.size()
                  + " worldgen file(s) you do not have"
                  + var4
                  + ": "
                  + names(var3, missing)
                  + ". This version does not download them. "
                  + var5
                  + " "
            );
         }

         var6.m_130946_(" ");
         var6.m_7220_(
            Component.m_237113_("[Not now]")
               .m_130938_(
                  var1x -> var1x.m_131140_(ChatFormatting.GRAY)
                     .m_131142_(new ClickEvent(Action.RUN_COMMAND, "/sgvulkanite worldgen decline"))
                     .m_131144_(
                        new HoverEvent(
                           net.minecraft.network.chat.HoverEvent.Action.f_130831_,
                           Component.m_237113_(var3.streams() ? "The server keeps sending the LODs." : "Only explored chunks are shown.")
                        )
                     )
               )
         );
         var0.f_91074_.m_5661_(var6, false);
      }
   }

   public static int answer(Minecraft var0, boolean var1) {
      WorldgenShare.Offer var2 = offer;
      if (var2 == null) {
         return 0;
      }

      SharedWorldgen.State var3 = readState(var0);
      writeState(var0, new SharedWorldgen.State(var3.accepted(), var2.id(), var3.toldMods()));
      status = SharedWorldgen.Status.DECLINED;
      detail = "declined for this server";
      return 1;
   }

   private static void start(Minecraft var0) {
      WorldgenShare.Offer var1 = offer;
      if (var1 != null) {
         status = SharedWorldgen.Status.FETCHING;
         detail = "asking the server for its seed";
         Net.sendToServer(new WorldgenShare.Ask(var1.id(), true, new int[0]));
      }
   }

   public static void seedCame(Minecraft var0, WorldgenShare.Seed var1) {
      WorldgenShare.Offer var2 = offer;
      if (var2 != null && var2.id().equals(var1.id()) && var0.f_91073_ != null) {
         long var3 = var0.f_91073_.m_7062_().f_47863_;
         Long var5 = WorldgenShare.open(var1.sealed(), var3, var1.nonce());
         if (var5 != null && BiomeManager.m_47877_(var5) == var3) {
            LinkedHashMap var6 = new LinkedHashMap();

            for (String var8 : var1.dimensions()) {
               int var9 = var8.indexOf(61);
               if (var9 > 0) {
                  var6.put(var8.substring(0, var9), var8.substring(var9 + 1));
               }
            }

            opened = new SharedWorldgen.Opened(var5, Map.copyOf(var6), List.copyOf(var1.packs()), List.copyOf(var1.features()));
            finishIfDone(var0);
         } else {
            fail(var0, "the seed could not be opened");
         }
      }
   }

   private static synchronized void finishIfDone(Minecraft var0) {
      WorldgenShare.Offer var1 = offer;
      if (var1 != null && status == SharedWorldgen.Status.FETCHING && (status != SharedWorldgen.Status.FETCHING || opened != null)) {
         for (int var4 : new ArrayList<>(missing)) {
            if (!HAVE.containsKey(var4)) {
               return;
            }
         }

         status = SharedWorldgen.Status.READY;
         detail = "starting the world for the LODs";
         SGVulkanite.LOGGER.info("SGVK D0290 {}", HAVE.size());
         Thread var9 = new Thread(() -> {
            HiddenWorld var1x = HiddenWorld.get(spec());
            if (var1x == null) {
               fail(var0, "its world did not start here: " + HiddenWorld.problem());
            } else {
               detail = "LODs generated here (" + HAVE.size() + " file(s) from the server)";
               var0.execute(() -> {
                  if (var0.f_91074_ != null && (!missing.isEmpty() || !code.isEmpty())) {
                     var0.f_91074_.m_5661_(Component.m_237113_("SGVulkanite: The server's worldgen is ready, your game generates the LODs now."), false);
                  }

                  if (SGVulkanite.session() != null && askedEarly) {
                     SGVulkanite.rebuild();
                  }
               });
            }
         }, "SGVulkanite hidden world start");
         var9.setDaemon(true);
         var9.start();
      }
   }

   private static HiddenWorld.Spec spec() {
      WorldgenShare.Offer var0 = offer;
      SharedWorldgen.Opened var1 = opened;
      LinkedHashMap var2 = new LinkedHashMap();
      ArrayList var3 = new ArrayList<>(var1.packs());

      for (Entry var5 : new TreeMap<>(HAVE).entrySet()) {
         WorldgenShare.Entry var6 = var0.entries().get((Integer)var5.getKey());
         if (!var6.code()) {
            String var7 = var6.kind() == 0 ? "mod-" + var6.modId() + ".zip" : (var6.file().endsWith(".zip") ? var6.file() : var6.file() + ".zip");
            var2.put(var7, (Path)var5.getValue());
            String var8 = var6.kind() == 0 ? var6.modId() : "file/" + var6.file();
            int var9 = var3.indexOf(var8);
            if (var9 >= 0) {
               var3.set(var9, "file/" + var7);
            } else if (var6.kind() == 0) {
               var3.add("file/" + var7);
            }
         }
      }

      List var10 = var1.features().stream().<ResourceLocation>map(ResourceLocation::m_135820_).filter(Objects::nonNull).toList();
      return new HiddenWorld.Spec("shared|" + var0.id(), var1.seed(), var1.dimensions(), null, var3, var2, FeatureFlags.f_244280_.m_247416_(var10));
   }

   public static void fail(Minecraft var0, String var1) {
      if (status != SharedWorldgen.Status.FAILED) {
         boolean var2 = status == SharedWorldgen.Status.READY;
         status = SharedWorldgen.Status.FAILED;
         detail = var1;
         SGVulkanite.LOGGER.warn("SGVK D0291 {}", var1);
         var0.execute(
            () -> {
               if (var0.f_91074_ != null) {
                  WorldgenShare.Offer var3 = offer;
                  var0.f_91074_
                     .m_5661_(
                        Component.m_237113_(
                           "SGVulkanite: The server's worldgen cannot be used here ("
                              + var1
                              + "). "
                              + (var3 != null && !var3.streams() ? "Only explored chunks are shown." : "The server sends the LODs instead.")
                        ),
                        false
                     );
               }

               if (var2 && SGVulkanite.session() != null) {
                  SGVulkanite.rebuild();
               }
            }
         );
      }
   }

   public static @Nullable ServerLevel level(ResourceKey<Level> var0) {
      long var1 = System.currentTimeMillis();

      while (!ready() && waitWorth(System.currentTimeMillis() - var1)) {
         try {
            Thread.sleep(50L);
         } catch (InterruptedException var6) {
            Thread.currentThread().interrupt();
            break;
         }
      }

      if (!ready()) {
         askedEarly = true;
         return null;
      }

      HiddenWorld var3 = HiddenWorld.get(spec());
      if (var3 == null) {
         fail(Minecraft.m_91087_(), "its world did not start here: " + HiddenWorld.problem());
         return null;
      }

      ServerLevel var4 = var3.m_129880_(var0);
      if (var4 == null) {
         return null;
      }

      if (!CHECKED.computeIfAbsent(var0.m_135782_().toString(), var1x -> againstSamples(var4))) {
         return null;
      }

      Minecraft var5 = Minecraft.m_91087_();
      var5.execute(() -> {
         if (Net.canSendToServer(LodStream.MadeHere.TYPE)) {
            Net.sendToServer(new LodStream.MadeHere());
         }
      });
      return var4;
   }

   private static boolean waitWorth(long var0) {
      return switch (status) {
         case NONE -> var0 < 3000L && MultiplayerClient.server() != null;
         case FETCHING -> var0 < 10000L && missing.isEmpty() && code.isEmpty();
         case READY -> var0 < 10000L;
         default -> false;
      };
   }

   private static boolean againstSamples(ServerLevel var0) {
      WorldgenShare.Offer var1 = offer;
      if (var1 == null) {
         return false;
      }

      String var2 = var0.m_46472_().m_135782_() + "|";
      ChunkGenerator var3 = var0.m_7726_().m_8481_();
      RandomState var4 = var0.m_7726_().m_214994_();
      int var5 = 0;
      byte var6 = 0;
      byte var7 = 0;
      byte var8 = 0;

      for (String var10 : var1.samples()) {
         if (var10.startsWith(var2)) {
            String[] var11 = var10.split("\\|");

            try {
               String var12 = WorldgenShare.sample(var0, var3, var4, Integer.parseInt(var11[1]), Integer.parseInt(var11[2]));
               String[] var13 = var12.split("\\|");
               var7 += var13[0].equals(var11[3]) ? 1 : 0;
               var8 += var13[1].equals(var11[4]) ? 1 : 0;
               var6 += var12.equals(var11[3] + "|" + var11[4]) ? 1 : 0;
               var5++;
            } catch (RuntimeException var19) {
            }
         }
      }

      SGVulkanite.LOGGER
         .info(
            "SGVK D0292 {} {} {} {} {}", new Object[]{var0.m_46472_().m_135782_(), Integer.valueOf(var6), var5, Integer.valueOf(var7), Integer.valueOf(var8)}
         );
      if (var5 >= 8 && var6 >= var5 * 0.9) {
         return true;
      }

      HashMap var20 = new HashMap();
      Loader.IT.mods().forEach(var1x -> var20.put(var1x.id(), var1x.version()));
      HashSet var21 = new HashSet();
      var1.entries().forEach(var1x -> var21.add(var1x.modId()));
      HashSet var22 = new HashSet();
      ArrayList var23 = new ArrayList();
      ArrayList var24 = new ArrayList();

      for (String var15 : var1.mods()) {
         int var16 = var15.lastIndexOf(64);
         String var17 = var16 < 0 ? var15 : var15.substring(0, var16);
         String var18 = var16 < 0 ? "" : var15.substring(var16 + 1);
         var22.add(var17);
         if (var21.contains(var17)) {
            if (!var20.containsKey(var17)) {
               var23.add(var17);
            } else if (!((String)var20.get(var17)).equals(var18)) {
               var24.add(var17 + " " + var18 + " (yours " + (String)var20.get(var17) + ")");
            }
         }
      }

      ArrayList var25 = new ArrayList();

      for (String var28 : WorldgenShare.shapingMods(false)) {
         if (!var22.contains(var28) && !WorldgenShare.everywhere(var28)) {
            var25.add(Loader.IT.mod(var28).map(var0x -> var0x.name()).orElse(var28));
         }
      }

      String var27 = var5 < 8 ? "too few columns to compare" : String.format(Locale.ROOT, "%d of %d columns match", Integer.valueOf(var6), var5);
      List var29 = differingConfigs(var1);
      SGVulkanite.LOGGER
         .info(
            "SGVK D0293 {} {} {} {} {} {}",
            new Object[]{var0.m_46472_().m_135782_(), var27, var23, var24, var25, var29.stream().map(WorldgenShare.Config::path).toList()}
         );
      Minecraft var30 = Minecraft.m_91087_();
      var30.execute(
         () -> {
            if (var30.f_91074_ != null) {
               MutableComponent var8x = Component.m_237113_(
                  "SGVulkanite: "
                     + var0.m_46472_().m_135782_()
                     + " generated on your computer does not match the server ("
                     + var27
                     + "), "
                     + (serverStreams() ? "so the server sends its LODs." : "only explored chunks are shown.")
                     + (var24.isEmpty() ? "" : " Mods with a different version than the server: " + String.join(", ", var24) + ".")
                     + (
                        var23.isEmpty()
                           ? ""
                           : " Missing server mods: "
                              + String.join(", ", var23.subList(0, Math.min(10, var23.size())))
                              + (var23.size() > 10 ? " and " + (var23.size() - 10) + " more" : "")
                              + "."
                     )
                     + (
                        var25.isEmpty()
                           ? ""
                           : " Your game has "
                              + String.join(", ", var25.subList(0, Math.min(10, var25.size())))
                              + (var25.size() > 10 ? " and " + (var25.size() - 10) + " more" : "")
                              + ", which change"
                              + (var25.size() == 1 ? "s" : "")
                              + " worldgen here but not on the server."
                     )
               );
               if (!var29.isEmpty()) {
                  var8x.m_130946_(
                     " Your settings of "
                        + String.join(", ", var29.stream().map(WorldgenShare.Config::modId).distinct().toList())
                        + " differ from the server's ("
                        + String.join(", ", var29.stream().map(var0xx -> "config/" + var0xx.path()).toList())
                        + "). "
                  );
                  var8x.m_7220_(
                     Component.m_237113_("[Use the server's settings]")
                        .m_130938_(
                           var0xx -> var0xx.m_131140_(ChatFormatting.GREEN)
                              .m_131142_(new ClickEvent(Action.RUN_COMMAND, "/sgvulkanite worldgen configs"))
                              .m_131144_(
                                 new HoverEvent(
                                    net.minecraft.network.chat.HoverEvent.Action.f_130831_,
                                    Component.m_237113_(
                                       "Copies the server's config files into the config folder and keeps yours as a backup. Requires a restart."
                                    )
                                 )
                              )
                        )
                  );
               } else if (var1.configs().isEmpty() && var23.isEmpty() && var24.isEmpty() && var25.isEmpty()) {
                  var8x.m_130946_(" A mod config that differs from the server's can also cause this.");
               }

               var30.f_91074_.m_5661_(var8x, false);
            }
         }
      );
      return false;
   }

   private static List<WorldgenShare.Config> differingConfigs(WorldgenShare.Offer var0) {
      ArrayList var1 = new ArrayList();

      for (WorldgenShare.Config var3 : var0.configs()) {
         Path var4 = configFile(var3);
         if (var4 != null && Loader.IT.isModLoaded(var3.modId())) {
            try {
               if (!Files.isRegularFile(var4) || !Arrays.equals(Files.readAllBytes(var4), var3.data())) {
                  var1.add(var3);
               }
            } catch (IOException var6) {
               var1.add(var3);
            }
         }
      }

      return var1;
   }

   private static @Nullable Path configFile(WorldgenShare.Config var0) {
      Path var1 = Loader.IT.configDir().toAbsolutePath().normalize();
      Path var2 = var1.resolve(var0.path()).normalize();
      if (var2.startsWith(var1) && !var2.equals(var1)) {
         Path var3 = var1.relativize(var2).getName(0);
         boolean var4 = var1.relativize(var2).getNameCount() > 1;
         String var5 = var0.modId().toLowerCase(Locale.ROOT);
         return WorldgenShare.ownedBy(var3.toString().toLowerCase(Locale.ROOT), var5, var4) ? var2 : null;
      } else {
         return null;
      }
   }

   private static List<String> writeConfigs(List<WorldgenShare.Config> var0, boolean var1) throws IOException {
      Path var2 = Loader.IT
         .configDir()
         .resolve("sgvulkanite-backup")
         .resolve(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss", Locale.ROOT)));
      ArrayList var3 = new ArrayList();

      for (WorldgenShare.Config var5 : var0) {
         Path var6 = configFile(var5);
         if (var6 != null && (!Files.isRegularFile(var6) || var1)) {
            if (Files.isRegularFile(var6)) {
               Path var7 = var2.resolve(var5.path());
               Files.createDirectories(var7.getParent());
               Files.copy(var6, var7, StandardCopyOption.REPLACE_EXISTING);
            }

            Files.createDirectories(var6.getParent());
            Path var8 = var6.resolveSibling(var6.getFileName() + ".sgvk-tmp");
            Files.write(var8, var5.data());
            Files.move(var8, var6, StandardCopyOption.REPLACE_EXISTING);
            var3.add("config/" + var5.path());
         }
      }

      SGVulkanite.LOGGER.info("SGVK D0294 {} {}", var3, var2.toAbsolutePath());
      return var3;
   }

   public static int useServerConfigs(Minecraft var0) {
      WorldgenShare.Offer var1 = offer;
      if (var1 != null && var0.f_91074_ != null) {
         List var2 = differingConfigs(var1);
         if (var2.isEmpty()) {
            var0.f_91074_.m_5661_(Component.m_237113_("SGVulkanite: Your mod settings already match the server's."), false);
            return 1;
         }

         try {
            List var3 = writeConfigs(var2, true);
            var0.f_91074_
               .m_5661_(
                  Component.m_237113_(
                     "SGVulkanite: The server's settings were copied into the config folder ("
                        + String.join(", ", var3)
                        + ", yours are kept in config/sgvulkanite-backup). Restart the game to generate this server's LODs on your computer."
                  ),
                  false
               );
         } catch (IOException var4) {
            var0.f_91074_.m_5661_(Component.m_237113_("SGVulkanite: Could not write the server's settings: " + var4), false);
         }

         return 1;
      } else {
         return 0;
      }
   }

   public static @Nullable String key() {
      WorldgenShare.Offer var0 = offer;
      return var0 != null && ready() ? "shared-" + var0.id() : null;
   }

   private static Path folder() {
      return Migration.folder(Minecraft.m_91087_().f_91069_.toPath()).resolve("worldgen");
   }

   private static String keyOf(WorldgenShare.Entry var0) {
      return var0.sha1().isEmpty() ? "server-" + Long.toHexString(ServerTileDisk.hash(var0.name() + "|" + var0.modId() + "|" + var0.version())) : var0.sha1();
   }

   private static @Nullable Path cached(WorldgenShare.Entry var0) {
      Path var1 = folder();
      String var2 = keyOf(var0);
      Path var3 = var1.resolve(var2 + ".jar");

      try {
         if (!var0.sha1().isEmpty() && Files.isRegularFile(var3) && Files.size(var3) == var0.size()) {
            return var3;
         }
      } catch (IOException var5) {
         return null;
      }

      if (var0.code()) {
         return null;
      }

      Path var4 = var1.resolve(var2 + ".data.zip");
      return !var0.sha1().isEmpty() && Files.isRegularFile(var4) ? var4 : null;
   }

   private static SharedWorldgen.State readState(Minecraft var0) {
      Path var1 = MultiplayerClient.serverFolder(var0);

      try {
         if (var1 != null && Files.exists(var1.resolve("worldgen.json"))) {
            SharedWorldgen.State var2 = (SharedWorldgen.State)GSON.fromJson(
               Files.readString(var1.resolve("worldgen.json"), StandardCharsets.UTF_8), SharedWorldgen.State.class
            );
            if (var2 != null) {
               return new SharedWorldgen.State(
                  var2.accepted() == null ? "" : var2.accepted(),
                  var2.declined() == null ? "" : var2.declined(),
                  var2.toldMods() == null ? "" : var2.toldMods()
               );
            }
         }
      } catch (IOException | RuntimeException var3) {
         SGVulkanite.LOGGER.warn("SGVK D0251 {}", var1.resolve("worldgen.json"), var3);
      }

      return new SharedWorldgen.State("", "", "");
   }

   private static void writeState(Minecraft var0, SharedWorldgen.State var1) {
      Path var2 = MultiplayerClient.serverFolder(var0);
      if (var2 != null) {
         try {
            Files.createDirectories(var2);
            Files.writeString(var2.resolve("worldgen.json"), GSON.toJson(var1), StandardCharsets.UTF_8);
         } catch (IOException var4) {
            SGVulkanite.LOGGER.warn("SGVK D0302 {}", var2.resolve("worldgen.json"), var4);
         }
      }
   }

   private record Opened(long seed, Map<String, String> dimensions, List<String> packs, List<String> features) {
   }

   private record State(String accepted, String declined, String toldMods) {
   }

   public enum Status {
      NONE,
      OFFERED,
      DECLINED,
      FETCHING,
      INSTALLING,
      RESTART,
      READY,
      FAILED,
      NEEDS_MODS;
   }
}
