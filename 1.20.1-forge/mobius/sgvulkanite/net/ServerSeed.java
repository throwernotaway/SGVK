package mobius.sgvulkanite.net;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalLong;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.platform.CommandOut;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.ClickEvent.Action;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.levelgen.WorldOptions;
import org.jspecify.annotations.Nullable;

public record ServerSeed(long seed, @Nullable String worldType) {
   private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   private static final String FILE = "serverseed.json";
   private static volatile @Nullable Path knownFolder;
   private static volatile @Nullable ServerSeed known;
   private static final Set<String> TOLD_CODE = ConcurrentHashMap.newKeySet();

   public static @Nullable ServerSeed current(Minecraft var0) {
      if (var0.m_91092_() != null) {
         return null;
      }

      Path var1 = MultiplayerClient.serverFolder(var0);
      return var1 == null ? null : in(var1);
   }

   private static @Nullable ServerSeed in(Path var0) {
      if (!var0.equals(knownFolder)) {
         ServerSeed var1 = null;

         try {
            Path var2 = var0.resolve("serverseed.json");
            if (Files.exists(var2)) {
               var1 = (ServerSeed)GSON.fromJson(Files.readString(var2, StandardCharsets.UTF_8), ServerSeed.class);
            }
         } catch (IOException | RuntimeException var3) {
            Multiplayer.LOGGER.warn("SGVK D0281 {}", var0, var3);
         }

         known = var1;
         knownFolder = var0;
      }

      return known;
   }

   private static void store(Path var0, @Nullable ServerSeed var1) throws IOException {
      Path var2 = var0.resolve("serverseed.json");
      if (var1 == null) {
         Files.deleteIfExists(var2);
      } else {
         Files.createDirectories(var0);
         Files.writeString(var2, GSON.toJson(var1), StandardCharsets.UTF_8);
      }

      known = var1;
      knownFolder = var0;
   }

   private HiddenWorld.Spec spec(Minecraft var1, WorldgenFiles.Folder var2) {
      StringBuilder var3 = new StringBuilder();
      Loader.IT.mods().stream().map(var0 -> var0.idVersion()).sorted().forEach(var1x -> var3.append(var1x).append('|'));
      FeatureFlagSet var4 = var1.f_91073_ != null ? var1.f_91073_.m_246046_() : FeatureFlags.f_244332_;
      ResourceLocation var5 = this.worldType == null ? null : ResourceLocation.m_135820_(this.worldType);
      return new HiddenWorld.Spec(
         "serverseed|"
            + this.seed
            + "|"
            + this.worldType
            + "|"
            + var2.stamp()
            + "|"
            + Long.toHexString(ServerTileDisk.hash(var3.toString()))
            + "|"
            + FeatureFlags.f_244280_.m_245829_(var4),
         this.seed,
         null,
         var5,
         null,
         var2.packs(),
         var4
      );
   }

   public static @Nullable ServerLevel level(Minecraft var0, ResourceKey<Level> var1) {
      return level(var0, var1, current(var0));
   }

   public static @Nullable ServerLevel level(Minecraft var0, ResourceKey<Level> var1, Path var2) {
      return level(var0, var1, in(var2));
   }

   private static @Nullable ServerLevel level(Minecraft var0, ResourceKey<Level> var1, @Nullable ServerSeed var2) {
      if (var2 == null) {
         return null;
      }

      WorldgenFiles.Folder var3 = WorldgenFiles.scan();
      tellCode(var0, var3);
      HiddenWorld var4 = HiddenWorld.get(var2.spec(var0, var3));
      if (var4 == null) {
         MultiplayerClient.tellNotDrawn(var0, var1.m_135782_().toString(), "The world from the seed did not start: " + HiddenWorld.problem());
         return null;
      }

      ServerLevel var5 = var4.m_129880_(var1);
      if (var5 == null) {
         MultiplayerClient.tellNotDrawn(
            var0, var1.m_135782_().toString(), "The world from the seed has no " + var1.m_135782_() + ". Its mod or data pack may be missing."
         );
      }

      return var5;
   }

   private static void tellCode(Minecraft var0, WorldgenFiles.Folder var1) {
      if (!var1.code().isEmpty() && TOLD_CODE.add(var1.stamp())) {
         List var2 = var1.code().stream().map(var0x -> var0x.getFileName().toString()).toList();
         SGVulkanite.LOGGER.info("SGVK D0282 {} {}", "SGVK-server-mods-and-datapacks", var2);
         var0.execute(
            () -> {
               if (var0.f_91074_ != null) {
                  MutableComponent var2x = Component.m_237113_(
                     "SGVulkanite: "
                        + String.join(", ", var2)
                        + (var2.size() == 1 ? " has" : " have")
                        + " code of "
                        + (var2.size() == 1 ? "its" : "their")
                        + " own, which only works from the mods folder. Until "
                        + (var2.size() == 1 ? "it is" : "they are")
                        + " installed, the LODs are generated without "
                        + (var2.size() == 1 ? "it" : "them")
                        + ". "
                  );
                  var2x.m_7220_(
                     Component.m_237113_("[Copy to mods folder]")
                        .m_130938_(
                           var0xx -> var0xx.m_131140_(ChatFormatting.GREEN)
                              .m_131142_(new ClickEvent(Action.RUN_COMMAND, "/sgvulkanite serverseed installmods"))
                              .m_131144_(
                                 new HoverEvent(
                                    net.minecraft.network.chat.HoverEvent.Action.f_130831_,
                                    Component.m_237113_("Copies them into the mods folder. Restart the game afterwards.")
                                 )
                              )
                        )
                  );
                  var0.f_91074_.m_5661_(var2x, false);
               }
            }
         );
      }
   }

   private static int installMods(CommandOut var0) {
      WorldgenFiles.Folder var1 = WorldgenFiles.scan();
      if (var1.code().isEmpty()) {
         var0.sendFeedback(Component.m_237113_("SGVulkanite: No mods in SGVK-server-mods-and-datapacks need to be installed."));
         return 0;
      }

      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();

      for (Path var5 : var1.code()) {
         try {
            Path var6 = WorldgenFiles.install(var5, var5.getFileName().toString());
            (var6 == null ? var3 : var2).add(var5.getFileName().toString());
         } catch (IOException var7) {
            var0.sendError(Component.m_237113_("SGVulkanite: Could not copy " + var5.getFileName() + ": " + var7.getMessage()));
            return 0;
         }
      }

      var0.sendFeedback(
         Component.m_237113_(
            "SGVulkanite: "
               + (var2.isEmpty() ? "nothing copied" : "copied " + String.join(", ", var2) + " into the mods folder")
               + (var3.isEmpty() ? "" : " (already installed: " + String.join(", ", var3) + ")")
               + ". Restart the game to use them."
         )
      );
      return 1;
   }

   private static boolean matchesServer(Minecraft var0, long var1) {
      return var0.f_91073_ != null && var0.f_91073_.m_7062_().f_47863_ == BiomeManager.m_47877_(var1);
   }

   public static LiteralArgumentBuilder<CommandOut> command() {
      return (LiteralArgumentBuilder<CommandOut>)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandOut.literal("serverseed")
                  .executes(var0 -> status((CommandOut)var0.getSource())))
               .then(CommandOut.literal("clear").executes(var0 -> clear((CommandOut)var0.getSource()))))
            .then(CommandOut.literal("installmods").executes(var0 -> installMods((CommandOut)var0.getSource()))))
         .then(
            ((RequiredArgumentBuilder)CommandOut.argument("seed", StringArgumentType.string())
                  .executes(var0 -> set((CommandOut)var0.getSource(), StringArgumentType.getString(var0, "seed"), null, false)))
               .then(
                  ((RequiredArgumentBuilder)CommandOut.argument("worldtype", StringArgumentType.string())
                        .suggests((var0, var1) -> SharedSuggestionProvider.m_82967_(new String[]{"normal", "large_biomes", "amplified", "force"}, var1))
                        .executes(
                           var0 -> set(
                              (CommandOut)var0.getSource(), StringArgumentType.getString(var0, "seed"), StringArgumentType.getString(var0, "worldtype"), false
                           )
                        ))
                     .then(
                        CommandOut.literal("force")
                           .executes(
                              var0 -> set(
                                 (CommandOut)var0.getSource(),
                                 StringArgumentType.getString(var0, "seed"),
                                 StringArgumentType.getString(var0, "worldtype"),
                                 true
                              )
                           )
                     )
               )
         );
   }

   private static @Nullable Path serverFolder(CommandOut var0) {
      Minecraft var1 = var0.getClient();
      Path var2 = var1.m_91092_() == null ? MultiplayerClient.serverFolder(var1) : null;
      if (var2 == null) {
         var0.sendError(Component.m_237113_("SGVulkanite: This only works on a server."));
      }

      return var2;
   }

   private static int status(CommandOut var0) {
      Path var1 = serverFolder(var0);
      if (var1 == null) {
         return 0;
      }

      ServerSeed var2 = current(var0.getClient());
      WorldgenFiles.Folder var3 = WorldgenFiles.scan();
      var0.sendFeedback(
         Component.m_237113_(
            var2 == null
               ? "SGVulkanite: No seed set for this server. /sgvulkanite serverseed <seed> [world type] sets it."
               : "SGVulkanite: This server's seed is "
                  + var2.seed
                  + (var2.worldType == null ? "" : ", world type " + var2.worldType)
                  + ". Packs from "
                  + WorldgenFiles.folder()
                  + ": "
                  + (var3.packs().isEmpty() ? "none" : String.join(", ", var3.packs().keySet()))
                  + (
                     var3.code().isEmpty()
                        ? ""
                        : ". Mods there that must be installed: "
                           + String.join(", ", var3.code().stream().map(var0x -> var0x.getFileName().toString()).toList())
                  )
                  + ". "
                  + SeedCheck.summary()
         )
      );
      return 1;
   }

   private static int clear(CommandOut var0) {
      Path var1 = serverFolder(var0);
      if (var1 == null) {
         return 0;
      }

      try {
         store(var1, null);
      } catch (IOException var3) {
         var0.sendError(Component.m_237113_("SGVulkanite: Could not remove the seed: " + var3.getMessage()));
         return 0;
      }

      HiddenWorld.stop();
      SGVulkanite.rebuild();
      var0.sendFeedback(Component.m_237113_("SGVulkanite: Seed removed, only explored chunks are shown on this server."));
      return 1;
   }

   private static int set(CommandOut var0, String var1, @Nullable String var2, boolean var3) {
      Path var4 = serverFolder(var0);
      if (var4 == null) {
         return 0;
      }

      if ("force".equalsIgnoreCase(var2)) {
         var2 = null;
         var3 = true;
      }

      OptionalLong var5 = WorldOptions.m_261063_(var1);
      if (var5.isEmpty()) {
         var0.sendError(Component.m_237113_("SGVulkanite: No seed given."));
         return 0;
      } else {
         long var6 = var5.getAsLong();
         Minecraft var8 = var0.getClient();
         if (!var3 && !matchesServer(var8, var6)) {
            var0.sendError(
               Component.m_237113_("SGVulkanite: " + var1 + " is not this server's seed. Some servers hide their seed. If it is correct, add force at the end.")
            );
            return 0;
         } else {
            ResourceLocation var9 = var2 == null ? null : ResourceLocation.m_135820_(var2.contains(":") ? var2 : "minecraft:" + var2);
            if (var2 != null && var9 == null) {
               var0.sendError(Component.m_237113_("SGVulkanite: " + var2 + " is not a world type."));
               return 0;
            } else {
               var0.sendFeedback(Component.m_237113_("SGVulkanite: Starting a world from the seed for the LODs..."));
               boolean var10 = var3;
               ServerSeed var11 = new ServerSeed(var6, var9 == null ? null : var9.toString());
               Thread var12 = new Thread(
                  () -> {
                     WorldgenFiles.Folder var5x = WorldgenFiles.scan();
                     HiddenWorld var6x = HiddenWorld.get(var11.spec(var8, var5x));
                     String var7 = var6x == null ? HiddenWorld.problem() : null;
                     var8.execute(
                        () -> {
                           if (var7 != null) {
                              var0.sendError(Component.m_237113_("SGVulkanite: Seed not set, the world from it did not start: " + var7));
                           } else {
                              try {
                                 store(var4, var11);
                              } catch (IOException var8x) {
                                 var0.sendError(Component.m_237113_("SGVulkanite: Could not save the seed: " + var8x.getMessage()));
                                 return;
                              }

                              SeedCheck.reset();
                              SGVulkanite.rebuild();
                              var0.sendFeedback(
                                 Component.m_237113_(
                                    "SGVulkanite: Seed set"
                                       + (var10 ? " (not checked)" : " and checked")
                                       + ", LODs are generated from it"
                                       + (var5x.packs().isEmpty() ? "" : " with " + var5x.packs().size() + " pack(s) from SGVK-server-mods-and-datapacks")
                                       + ". The LODs are compared with the chunks the server sends, a mismatch is reported in chat."
                                 )
                              );
                              tellCode(var8, var5x);
                           }
                        }
                     );
                  },
                  "SGVulkanite server seed"
               );
               var12.setDaemon(true);
               var12.start();
               return 1;
            }
         }
      }
   }
}
