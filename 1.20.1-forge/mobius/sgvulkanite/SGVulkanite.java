package mobius.sgvulkanite;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.stream.Stream;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.blaze.CPvxafAVlw;
import mobius.sgvulkanite.blaze.CgZkprwoND;
import mobius.sgvulkanite.blaze.CqNcAbhwRY;
import mobius.sgvulkanite.blaze.CzHtwrGELl;
import mobius.sgvulkanite.compat.PortalLayer;
import mobius.sgvulkanite.compat.ShaderPacks;
import mobius.sgvulkanite.compat.SodiumChunks;
import mobius.sgvulkanite.compat.streams.StreamsCompat;
import mobius.sgvulkanite.config.ConfigScreens;
import mobius.sgvulkanite.config.ConfigValues;
import mobius.sgvulkanite.mixin.CompatMixins;
import mobius.sgvulkanite.net.HiddenWorld;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.net.MultiplayerClient;
import mobius.sgvulkanite.net.Replay;
import mobius.sgvulkanite.net.ServerSeed;
import mobius.sgvulkanite.net.SharedWorldgen;
import mobius.sgvulkanite.p3812cd76.CGmSozTlAy;
import mobius.sgvulkanite.p3812cd76.CIXORGIszh;
import mobius.sgvulkanite.p3812cd76.CfGfVpCgaH;
import mobius.sgvulkanite.p3812cd76.CkoRntwzkV;
import mobius.sgvulkanite.p3812cd76.CmNqIqOPFR;
import mobius.sgvulkanite.p5e399bb6.CYIeNkcYDa;
import mobius.sgvulkanite.p5e399bb6.CrnEoSvxBf;
import mobius.sgvulkanite.p5e399bb6.CwjcJoXDeI;
import mobius.sgvulkanite.p60b7ed69.ChUJOBkqqg;
import mobius.sgvulkanite.p60b7ed69.CrLDurdjfO;
import mobius.sgvulkanite.p70db3921.CuLRvsfgOl;
import mobius.sgvulkanite.pe5bbb577.CLxgpLsAqO;
import mobius.sgvulkanite.pe5bbb577.CNALfNcBqE;
import mobius.sgvulkanite.pe5bbb577.CReNmVTXmt;
import mobius.sgvulkanite.pe5bbb577.CsKnTvPfUv;
import mobius.sgvulkanite.pe5bbb577.CutaKGufcl;
import mobius.sgvulkanite.pf47f8a2d.CEwgbRNJzB;
import mobius.sgvulkanite.platform.ClientEvents;
import mobius.sgvulkanite.platform.CommandOut;
import mobius.sgvulkanite.platform.Events;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.ReceivingLevelScreen;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.ClickEvent.Action;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.LevelChunk;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SGVulkanite {
   public static final String MOD_ID = "sgvulkanite";
   public static final Logger LOGGER = LoggerFactory.getLogger("SGVulkanite");
   private static SGVulkaniteConfig config = new SGVulkaniteConfig();
   private static boolean openConfig;
   private static @Nullable CReNmVTXmt session;
   private static @Nullable Object modelSetSeen;
   public static final long FADE_MILLIS = Long.getLong("sgvulkanite.borderfadems", 300L);
   private static final Long2LongOpenHashMap chunkShown = new Long2LongOpenHashMap();
   private static final LongArrayList newlyShown = new LongArrayList();
   private static final LongOpenHashSet completeChunks = new LongOpenHashSet();
   private static boolean gating;
   private static final boolean NO_GATE = Boolean.getBoolean("sgvulkanite.nogate");
   public static final AtomicLong shownSkipped = new AtomicLong();
   private static volatile @Nullable LongOpenHashSet drawnForFaces;
   public static final AtomicLong facesToUndrawn = new AtomicLong();
   private static boolean gatedLodOnly;
   private static final boolean SODIUM = Loader.IT.isModLoaded("sodium");
   private static final Long2LongOpenHashMap leaving = new Long2LongOpenHashMap();
   private static volatile int leavingCount;
   private static final boolean FADE_OUT = !"false".equals(System.getProperty("sgvulkanite.fadeout"));
   private static final Set<String> missedPatches = ConcurrentHashMap.newKeySet();
   public static int edgeHits;
   public static volatile boolean skipEdges = true;
   public static volatile boolean lodOnly;
   private static final int EDGE_RINGS = 2;
   private static volatile double areaX;
   private static volatile double areaZ;
   private static volatile double areaRadius = -1.0;
   private static volatile boolean edgesMoved;
   public static final boolean SMOOTH_AREA = !"false".equals(System.getProperty("sgvulkanite.smootharea"));
   public static volatile boolean remeshing;
   public static volatile boolean reloading;
   private static boolean saidCompat;
   private static boolean saidWwoo;
   private static boolean saidStreams;
   private static final Matrix4f renderProjection = new Matrix4f();
   public static volatile float testZoom = 1.0F;
   private static volatile boolean haveRenderProjection;
   public static volatile boolean letItRip;
   public static volatile boolean ripPaused;
   private static boolean ripNoticePending;
   private static volatile float radiusBlocks;
   public static final float PACK_FAR = Float.parseFloat(System.getProperty("sgvulkanite.packfar", "131072"));
   private static volatile double fogSpherical = Double.MAX_VALUE;
   private static volatile double fogCylindrical = Double.MAX_VALUE;
   private static @Nullable CgZkprwoND lodFog;
   private static final Map<ResourceKey<Level>, CReNmVTXmt> sides = new HashMap<>();
   private static final Map<ResourceKey<Level>, SGVulkanite.SideAsk> sideAsked = new HashMap<>();
   private static final int MAX_SIDES = 2;
   private static final long SIDE_KEEP_MILLIS = 60000L;
   public static int viewDepth;
   private static final int[] viewSteps = new int[32];
   private static int viewStepAt;
   private static @Nullable CzHtwrGELl voxyState;
   private static @Nullable Matrix4fc voxyView;
   private static @Nullable CgZkprwoND voxyFog;

   public void onInitializeClient() {
      Migration.keys(Loader.IT.gameDir());
      CIXORGIszh.init();
      config = SGVulkaniteConfig.load();
      CfGfVpCgaH.fVhYfgKZVT = () -> config.fixedFeatureOrder;
      CYIeNkcYDa.register();
      ClientEvents.HUD.add((var0, var1) -> {
         CReNmVTXmt var2 = session;
         Minecraft var3 = Minecraft.m_91087_();
         if (config.showStats && var2 != null) {
            boolean var4 = var3.f_91066_.f_92063_;
            int var5 = var0.m_280182_();
            byte var6 = 4;

            for (String var8 : var2.statusLines(var3.m_260875_())) {
               int var9 = var3.f_91062_.m_92895_(var8);
               int var10 = var4 ? var5 - var9 - 3 : 3;
               var0.m_280509_(var10 - 1, var6 - 1, var10 + var9 + 1, var6 + 9, -1879048192);
               var0.m_280056_(var3.f_91062_, var8, var10, var6, -2039584, false);
               var6 += 10;
            }
         }
      });
      MultiplayerClient.init();
      ClientEvents.TICK_END.add(SGVulkanite::tick);
      if (CLxgpLsAqO.on()) {
         ClientEvents.TICK_END.add(var0 -> CLxgpLsAqO.muFFjEuvtJ());
         ClientEvents.HUD.add((var0, var1) -> CLxgpLsAqO.muFFjEuvtJ());
      }

      ClientEvents.CHUNK_LOAD.add((var0, var1) -> {
         CReNmVTXmt var2 = session;
         if (var2 != null && var2.level() == var0) {
            var2.onChunkLoaded(var1);
         }

         CReNmVTXmt var3 = sides.get(var0.m_46472_());
         if (var3 != null && var2 != var3) {
            var3.rebind(var0);
            var3.onChunkLoaded(var1);
         }
      });
      ClientEvents.CHUNK_UNLOAD.add((var0, var1) -> {
         CReNmVTXmt var2 = session;
         if (var2 != null && var2.level() == var0) {
            var2.onChunkUnloaded(var1);
         }

         CReNmVTXmt var3 = sides.get(var0.m_46472_());
         if (var3 != null && var3.level() == var0) {
            var3.onChunkUnloaded(var1);
         }
      });
      ClientEvents.STOPPING.add(var0 -> {
         closeSession();
         HiddenWorld.stopForQuit();
      });
      Events.SERVER_STOPPING.add(var0 -> {
         if (!Multiplayer.hidden(var0)) {
            CReNmVTXmt var1 = session;
            if (var1 != null) {
               var1.stopBackgroundWork();
            }
         }
      });
   }

   public static LiteralArgumentBuilder<CommandOut> command() {
      return (LiteralArgumentBuilder<CommandOut>)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandOut.literal(
                                                                        "sgvulkanite"
                                                                     )
                                                                     .then(CommandOut.literal("status").executes(var0 -> {
                                                                        CReNmVTXmt var1 = session;
                                                                        ((CommandOut)var0.getSource())
                                                                           .sendFeedback(
                                                                              Component.m_237113_(var1 == null ? "SGVulkanite: No world" : var1.status())
                                                                           );
                                                                        return 1;
                                                                     })))
                                                                  .then(CommandOut.literal("relearn").executes(var0 -> {
                                                                     CReNmVTXmt var1 = session;
                                                                     ((CommandOut)var0.getSource())
                                                                        .sendFeedback(
                                                                           Component.m_237113_(var1 == null ? "SGVulkanite: No world" : var1.relearn())
                                                                        );
                                                                     return 1;
                                                                  })))
                                                               .then(
                                                                  ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandOut.literal(
                                                                                       "perf"
                                                                                    )
                                                                                    .executes(var0 -> startPerf((CommandOut)var0.getSource(), 20)))
                                                                                 .then(
                                                                                    CommandOut.literal("ab")
                                                                                       .executes(var0 -> startPerfAb((CommandOut)var0.getSource()))
                                                                                 ))
                                                                              .then(
                                                                                 CommandOut.literal("water")
                                                                                    .executes(
                                                                                       var0 -> {
                                                                                          CReNmVTXmt var1 = session;
                                                                                          if (var1 == null) {
                                                                                             ((CommandOut)var0.getSource())
                                                                                                .sendFeedback(Component.m_237113_("SGVulkanite: No world"));
                                                                                             return 0;
                                                                                          } else {
                                                                                             int var2 = var1.startPerfWater();
                                                                                             ((CommandOut)var0.getSource())
                                                                                                .sendFeedback(
                                                                                                   Component.m_237113_(
                                                                                                      "SGVulkanite: Water recording, about "
                                                                                                         + var2
                                                                                                         + " s. Look at water and do not move. The report goes into latest.log."
                                                                                                   )
                                                                                                );
                                                                                             return 1;
                                                                                          }
                                                                                       }
                                                                                    )
                                                                              ))
                                                                           .then(
                                                                              CommandOut.literal("full")
                                                                                 .executes(
                                                                                    var0 -> {
                                                                                       CReNmVTXmt var1 = session;
                                                                                       if (var1 == null) {
                                                                                          ((CommandOut)var0.getSource())
                                                                                             .sendFeedback(Component.m_237113_("SGVulkanite: No world"));
                                                                                          return 0;
                                                                                       } else {
                                                                                          int var2 = var1.startPerfFull();
                                                                                          ((CommandOut)var0.getSource())
                                                                                             .sendFeedback(
                                                                                                Component.m_237113_(
                                                                                                   "SGVulkanite: Full performance run, about "
                                                                                                      + var2 / 60
                                                                                                      + " min "
                                                                                                      + var2 % 60
                                                                                                      + " s. Do not move. In singleplayer it places and removes blocks, use a test world."
                                                                                                )
                                                                                             );
                                                                                          return 1;
                                                                                       }
                                                                                    }
                                                                                 )
                                                                           ))
                                                                        .then(
                                                                           CommandOut.literal("live")
                                                                              .executes(var0 -> togglePerfLive((CommandOut)var0.getSource()))
                                                                        ))
                                                                     .then(
                                                                        CommandOut.argument("seconds", IntegerArgumentType.integer(3, 120))
                                                                           .executes(
                                                                              var0 -> startPerf(
                                                                                 (CommandOut)var0.getSource(), IntegerArgumentType.getInteger(var0, "seconds")
                                                                              )
                                                                           )
                                                                     )
                                                               ))
                                                            .then(
                                                               CommandOut.literal("genbench")
                                                                  .executes(
                                                                     var0 -> {
                                                                        CReNmVTXmt var1 = session;
                                                                        Minecraft var2 = Minecraft.m_91087_();
                                                                        if (var1 != null && var2.f_91074_ != null) {
                                                                           ((CommandOut)var0.getSource())
                                                                              .sendFeedback(
                                                                                 Component.m_237113_(
                                                                                    var1.startGenBench(
                                                                                       var2.f_91074_.m_146903_(),
                                                                                       var2.f_91074_.m_146907_(),
                                                                                       var1x -> var2.execute(() -> {
                                                                                          if (var2.f_91074_ != null) {
                                                                                             var2.f_91074_.m_5661_(Component.m_237113_(var1x), false);
                                                                                          }
                                                                                       })
                                                                                    )
                                                                                 )
                                                                              );
                                                                           return 1;
                                                                        } else {
                                                                           ((CommandOut)var0.getSource())
                                                                              .sendFeedback(Component.m_237113_("SGVulkanite: No world"));
                                                                           return 0;
                                                                        }
                                                                     }
                                                                  )
                                                            ))
                                                         .then(
                                                            CommandOut.literal("debug")
                                                               .then(
                                                                  CommandOut.argument("what", StringArgumentType.word())
                                                                     .suggests(
                                                                        (var0, var1) -> SharedSuggestionProvider.m_82967_(
                                                                           new String[]{"water", "solid", "seam", "edges", "realgen", "thinsides", "culling"},
                                                                           var1
                                                                        )
                                                                     )
                                                                     .executes(
                                                                        var0 -> {
                                                                           String var1 = StringArgumentType.getString(var0, "what");

                                                                           String var2 = switch (var1) {
                                                                              case "water" -> "lod water " + ((CwjcJoXDeI.drawWater ^= true) ? "on" : "off");
                                                                              case "solid" -> "lod terrain " + ((CwjcJoXDeI.drawSolid ^= true) ? "on" : "off");
                                                                              case "seam" -> {
                                                                                 CrnEoSvxBf.fXmdeaBjgC ^= true;
                                                                                 CrnEoSvxBf.mgGBMnLwNi();
                                                                                 yield "seam "
                                                                                    + (
                                                                                       CrnEoSvxBf.fXmdeaBjgC
                                                                                          ? "old (whole columns)"
                                                                                          : "new (from the lowest drawn section)"
                                                                                    );
                                                                              }
                                                                              case "edges" -> {
                                                                                 skipEdges ^= true;
                                                                                 yield "vanillas outer 2 chunk rings "
                                                                                    + (skipEdges ? "left to the lods" : "drawn by vanilla");
                                                                              }
                                                                              case "realgen" -> {
                                                                                 CmNqIqOPFR.onlyReal ^= true;
                                                                                 closeSession();
                                                                                 yield CmNqIqOPFR.onlyReal
                                                                                    ? "only real chunks (generated, explored, imported)"
                                                                                       + (config.realGeneration ? "" : " (its off in the settings)")
                                                                                    : "all lods again";
                                                                              }
                                                                              case "thinsides" -> {
                                                                                 CuLRvsfgOl.fCkWRbpDSd ^= true;
                                                                                 closeSession();
                                                                                 yield "ground side faces under half a pixel "
                                                                                    + (CuLRvsfgOl.fCkWRbpDSd ? "dropped (rebuilding)" : "kept (rebuilding)");
                                                                              }
                                                                              case "culling" -> "gpu culling tests "
                                                                                 + ((CwjcJoXDeI.gpuCulling ^= true) ? "on" : "off (everything drawn)");
                                                                              default -> "unknown, use water, solid, seam, edges, realgen, thinsides or culling";
                                                                           };
                                                                           ((CommandOut)var0.getSource())
                                                                              .sendFeedback(Component.m_237113_("SGVulkanite debug: " + var2));
                                                                           return 1;
                                                                        }
                                                                     )
                                                               )
                                                         ))
                                                      .then(importCommand()))
                                                   .then(ServerSeed.command()))
                                                .then(
                                                   ((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandOut.literal("featureorder")
                                                            .executes(var0 -> featureOrder((CommandOut)var0.getSource(), null)))
                                                         .then(CommandOut.literal("on").executes(var0 -> featureOrder((CommandOut)var0.getSource(), true))))
                                                      .then(CommandOut.literal("off").executes(var0 -> featureOrder((CommandOut)var0.getSource(), false)))
                                                ))
                                             .then(
                                                ((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandOut.literal("worldgen")
                                                         .executes(
                                                            var0 -> {
                                                               ((CommandOut)var0.getSource())
                                                                  .sendFeedback(
                                                                     Component.m_237113_(
                                                                        "SGVulkanite: Shared world generation "
                                                                           + SharedWorldgen.status().name().toLowerCase(Locale.ROOT)
                                                                           + ", "
                                                                           + SharedWorldgen.detail()
                                                                     )
                                                                  );
                                                               return 1;
                                                            }
                                                         ))
                                                      .then(
                                                         CommandOut.literal("decline")
                                                            .executes(var0 -> SharedWorldgen.answer(((CommandOut)var0.getSource()).getClient(), false))
                                                      ))
                                                   .then(
                                                      CommandOut.literal("configs")
                                                         .executes(var0 -> SharedWorldgen.useServerConfigs(((CommandOut)var0.getSource()).getClient()))
                                                   )
                                             ))
                                          .then(CommandOut.literal("config").executes(var0 -> {
                                             openConfig = true;
                                             return 1;
                                          })))
                                       .then(
                                          ((LiteralArgumentBuilder)CommandOut.literal("freeleft")
                                                .executes(
                                                   var0 -> {
                                                      long var1 = CutaKGufcl.famxcdfVLZ;
                                                      ((CommandOut)var0.getSource())
                                                         .sendFeedback(
                                                            Component.m_237113_(
                                                               "SGVulkanite: Left detail "
                                                                  + (var1 == 0L ? "kept till memory is needed" : "dropped after " + var1 / 1000L + " s")
                                                                  + ", /sgvulkanite freeleft <seconds> (0 off)"
                                                            )
                                                         );
                                                      return 1;
                                                   }
                                                ))
                                             .then(
                                                CommandOut.argument("seconds", IntegerArgumentType.integer(0, 600))
                                                   .executes(
                                                      var0 -> {
                                                         int var1 = IntegerArgumentType.getInteger(var0, "seconds");
                                                         CutaKGufcl.famxcdfVLZ = var1 * 1000L;
                                                         ((CommandOut)var0.getSource())
                                                            .sendFeedback(
                                                               Component.m_237113_(
                                                                  "SGVulkanite: Left detail "
                                                                     + (var1 == 0 ? "kept till memory is needed" : "dropped after " + var1 + " s")
                                                                     + " (until the game closes)"
                                                               )
                                                            );
                                                         return 1;
                                                      }
                                                   )
                                             )
                                       ))
                                    .then(
                                       ((LiteralArgumentBuilder)CommandOut.literal("dropsmall")
                                             .executes(
                                                var0 -> {
                                                   int var1 = CrLDurdjfO.fJQtKvtPmS;
                                                   ((CommandOut)var0.getSource())
                                                      .sendFeedback(
                                                         Component.m_237113_(
                                                            "SGVulkanite: "
                                                               + (var1 == 0 ? "no quads dropped" : "quads up to " + var1 + " px dropped")
                                                               + ", /sgvulkanite dropsmall <pixels> (0 off)"
                                                         )
                                                      );
                                                   return 1;
                                                }
                                             ))
                                          .then(
                                             CommandOut.argument("pixels", IntegerArgumentType.integer(0, 64))
                                                .executes(
                                                   var0 -> {
                                                      int var1 = IntegerArgumentType.getInteger(var0, "pixels");
                                                      CrLDurdjfO.fJQtKvtPmS = var1;
                                                      ((CommandOut)var0.getSource())
                                                         .sendFeedback(
                                                            Component.m_237113_(
                                                               "SGVulkanite: "
                                                                  + (var1 == 0 ? "no quads dropped" : "quads up to " + var1 + " px dropped (gpu culler only)")
                                                            )
                                                         );
                                                      return 1;
                                                   }
                                                )
                                          )
                                    ))
                                 .then(
                                    CommandOut.literal("gputime")
                                       .executes(
                                          var0 -> {
                                             ChUJOBkqqg.enabled = !ChUJOBkqqg.enabled;
                                             ((CommandOut)var0.getSource())
                                                .sendFeedback(
                                                   Component.m_237113_(
                                                      "SGVulkanite: LOD gpu times " + (ChUJOBkqqg.enabled ? "on the debug screen (F3)" : "off")
                                                   )
                                                );
                                             return 1;
                                          }
                                       )
                                 ))
                              .then(
                                 CommandOut.literal("playerview")
                                    .executes(
                                       var0 -> {
                                          CsKnTvPfUv.on = !CsKnTvPfUv.on;
                                          ((CommandOut)var0.getSource())
                                             .sendFeedback(
                                                Component.m_237113_(
                                                   CsKnTvPfUv.on
                                                      ? "SGVulkanite: LODs now pick, cull and occlude from the player's eyes and draw from the camera. /sgvulkanite playerview again switches back."
                                                      : "SGVulkanite: LODs pick and cull from the camera again."
                                                )
                                             );
                                          return 1;
                                       }
                                    )
                              ))
                           .then(
                              CommandOut.literal("draw")
                                 .executes(
                                    var0 -> {
                                       CReNmVTXmt.drawing = !CReNmVTXmt.drawing;
                                       ((CommandOut)var0.getSource())
                                          .sendFeedback(
                                             Component.m_237113_(
                                                "SGVulkanite: LODs "
                                                   + (CReNmVTXmt.drawing ? "drawn" : "hidden, generation keeps running")
                                                   + " (/sgvulkanite draw again to switch)"
                                             )
                                          );
                                       return 1;
                                    }
                                 )
                           ))
                        .then(
                           ((LiteralArgumentBuilder)CommandOut.literal("drawanyway").executes(var0 -> drawAnyway((CommandOut)var0.getSource(), true)))
                              .then(CommandOut.literal("off").executes(var0 -> drawAnyway((CommandOut)var0.getSource(), false)))
                        ))
                     .then(
                        ((LiteralArgumentBuilder)CommandOut.literal("realgen").executes(var0 -> realGen((CommandOut)var0.getSource(), true)))
                           .then(CommandOut.literal("off").executes(var0 -> realGen((CommandOut)var0.getSource(), false)))
                     ))
                  .then(CommandOut.literal("reload").executes(var0 -> {
                     config = SGVulkaniteConfig.load();
                     closeSession();
                     ((CommandOut)var0.getSource()).sendFeedback(Component.m_237113_("SGVulkanite: Reloaded"));
                     return 1;
                  })))
               .then(CommandOut.literal("toggle").executes(var0 -> {
                  config.enabled = !config.enabled;
                  config.save();
                  if (!config.enabled) {
                     closeSession();
                  }

                  ((CommandOut)var0.getSource()).sendFeedback(Component.m_237113_("SGVulkanite: " + (config.enabled ? "on" : "off")));
                  return 1;
               })))
            .then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandOut.literal("rip").executes(var0 -> {
               setLetItRip(true);
               return 1;
            })).then(CommandOut.literal("off").executes(var0 -> {
               setLetItRip(false);
               return 1;
            }))).then(CommandOut.literal("pause").executes(var0 -> {
               setRipPaused(true);
               return 1;
            }))).then(CommandOut.literal("resume").executes(var0 -> {
               setRipPaused(false);
               return 1;
            }))))
         .then(CommandOut.literal("distance").then(CommandOut.argument("chunks", IntegerArgumentType.integer(32, 65536)).executes(var0 -> {
            config.distanceChunks = IntegerArgumentType.getInteger(var0, "chunks");
            config.save();
            ((CommandOut)var0.getSource()).sendFeedback(Component.m_237113_("SGVulkanite: Distance " + config.distanceChunks + " chunks"));
            return 1;
         })));
   }

   private static int featureOrder(CommandOut var0, Boolean var1) {
      IntegratedServer var2 = Minecraft.m_91087_().m_91092_();
      if (var2 != null && !Multiplayer.hidden(var2)) {
         var2.execute(() -> {
            if (var1 != null) {
               CfGfVpCgaH.mWkFzDlGgK(var2, var1);
            }

            String var3 = CfGfVpCgaH.status(var2);
            Minecraft.m_91087_().execute(() -> {
               var0.sendFeedback(Component.m_237113_("SGVulkanite: " + var3));
               if (var1 != null) {
                  rebuild();
               }
            });
         });
         return 1;
      } else {
         var0.sendFeedback(
            Component.m_237113_("SGVulkanite: Deterministic Feature Placement is set by the server, here " + (CfGfVpCgaH.mFcYuVjkdg() ? "on" : "off"))
         );
         return 0;
      }
   }

   private static LiteralArgumentBuilder<CommandOut> importCommand() {
      StringArgumentType var0 = StringArgumentType.string();
      return (LiteralArgumentBuilder<CommandOut>)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandOut.literal(
                                       "import"
                                    )
                                    .executes(var0x -> importReply((CommandOut)var0x.getSource(), CReNmVTXmt::importList)))
                                 .then(CommandOut.literal("list").executes(var0x -> importReply((CommandOut)var0x.getSource(), CReNmVTXmt::importList))))
                              .then(
                                 ((LiteralArgumentBuilder)CommandOut.literal("voxy")
                                       .executes(var0x -> startImport((CommandOut)var0x.getSource(), var0xx -> CEwgbRNJzB.voxyHere(var0xx, null))))
                                    .then(
                                       ((RequiredArgumentBuilder)CommandOut.argument("source", var0)
                                             .suggests(suggest(CEwgbRNJzB::mqPhWcSEgB))
                                             .executes(
                                                var0x -> startImport(
                                                   (CommandOut)var0x.getSource(), var1 -> CEwgbRNJzB.voxySource(var1, arg(var0x, "source"), null)
                                                )
                                             ))
                                          .then(
                                             CommandOut.argument("folder", StringArgumentType.word())
                                                .suggests(
                                                   (var0x, var1) -> SharedSuggestionProvider.m_82970_(
                                                      CEwgbRNJzB.mLFWVBgbOz(Minecraft.m_91087_(), arg(var0x, "source")), var1
                                                   )
                                                )
                                                .executes(
                                                   var0x -> startImport(
                                                      (CommandOut)var0x.getSource(),
                                                      var1 -> CEwgbRNJzB.voxySource(var1, arg(var0x, "source"), arg(var0x, "folder"))
                                                   )
                                                )
                                          )
                                    )
                              ))
                           .then(
                              ((LiteralArgumentBuilder)CommandOut.literal("world")
                                    .executes(var0x -> startImport((CommandOut)var0x.getSource(), CEwgbRNJzB::thisWorld)))
                                 .then(
                                    CommandOut.argument("world", var0)
                                       .suggests(suggest(CEwgbRNJzB::mcFFomPufr))
                                       .executes(var0x -> startImport((CommandOut)var0x.getSource(), var1 -> CEwgbRNJzB.world(var1, arg(var0x, "world"))))
                                 )
                           ))
                        .then(
                           CommandOut.literal("sgvulkanite")
                              .then(
                                 CommandOut.argument("source", var0)
                                    .suggests(suggest(CEwgbRNJzB::mpkdnaWfcO))
                                    .executes(var0x -> startImport((CommandOut)var0x.getSource(), var1 -> CEwgbRNJzB.mPrrBeVMBN(var1, arg(var0x, "source"))))
                              )
                        ))
                     .then(
                        ((LiteralArgumentBuilder)CommandOut.literal("dh")
                              .executes(var0x -> startImport((CommandOut)var0x.getSource(), var0xx -> CEwgbRNJzB.dh(var0xx, null))))
                           .then(
                              CommandOut.argument("source", var0)
                                 .suggests(suggest(CEwgbRNJzB::mScYfwJvcB))
                                 .executes(var0x -> startImport((CommandOut)var0x.getSource(), var1 -> CEwgbRNJzB.dh(var1, arg(var0x, "source"))))
                           )
                     ))
                  .then(
                     CommandOut.literal("bobby")
                        .then(
                           CommandOut.argument("server", var0)
                              .suggests(suggest(CEwgbRNJzB::mdSrsdZVoj))
                              .executes(var0x -> startImport((CommandOut)var0x.getSource(), var1 -> CEwgbRNJzB.bobby(var1, arg(var0x, "server"))))
                        )
                  ))
               .then(
                  CommandOut.literal("path")
                     .then(
                        CommandOut.argument("path", StringArgumentType.greedyString())
                           .suggests(suggest(SGVulkanite::zipsNearby))
                           .executes(var0x -> startImport((CommandOut)var0x.getSource(), var1 -> CEwgbRNJzB.path(var1, pathArg(arg(var0x, "path")))))
                     )
               ))
            .then(CommandOut.literal("status").executes(var0x -> {
               CReNmVTXmt var1 = session;
               ((CommandOut)var0x.getSource()).sendFeedback(Component.m_237113_(var1 == null ? "SGVulkanite: No world" : var1.importStatus()));
               return 1;
            })))
         .then(CommandOut.literal("cancel").executes(var0x -> {
            CReNmVTXmt var1 = session;
            ((CommandOut)var0x.getSource()).sendFeedback(Component.m_237113_(var1 == null ? "SGVulkanite: No world" : var1.cancelImport()));
            return 1;
         }));
   }

   private static String arg(CommandContext<?> var0, String var1) {
      return StringArgumentType.getString(var0, var1);
   }

   private static SuggestionProvider<CommandOut> suggest(Function<Minecraft, List<String>> var0) {
      return (var1, var2) -> SharedSuggestionProvider.m_82981_(((List)var0.apply(Minecraft.m_91087_())).stream().map(CEwgbRNJzB::mVvQwzJuFH), var2);
   }

   private static int importReply(CommandOut var0, Function<CReNmVTXmt, Component> var1) {
      CReNmVTXmt var2 = session;
      var0.sendFeedback((Component)(var2 == null ? Component.m_237113_("SGVulkanite: No world") : (Component)var1.apply(var2)));
      return 1;
   }

   private static int startImport(CommandOut var0, CReNmVTXmt.NXReetKSVx var1) {
      return importReply(var0, var1x -> var1x.startImport(var1));
   }

   private static Path pathArg(String var0) {
      String var1 = var0.strip();
      if (var1.length() > 1 && (var1.startsWith("\"") && var1.endsWith("\"") || var1.startsWith("'") && var1.endsWith("'"))) {
         var1 = var1.substring(1, var1.length() - 1);
      }

      if (var1.startsWith("~")) {
         var1 = System.getProperty("user.home") + var1.substring(1);
      }

      Path var2 = Path.of(var1);
      return var2.isAbsolute() ? var2 : Minecraft.m_91087_().f_91069_.toPath().resolve(var2);
   }

   private static List<String> zipsNearby(Minecraft var0) {
      ArrayList var1 = new ArrayList();
      Path var2 = Path.of(System.getProperty("user.home"));

      for (Path var6 : new Path[]{var2.resolve("Downloads"), var2.resolve("Desktop"), var0.f_91069_.toPath()}) {
         try (Stream var7 = Files.list(var6)) {
            var7.filter(var0x -> var0x.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".zip"))
               .sorted()
               .forEach(var1x -> var1.add(var1x.toString()));
         } catch (IOException | RuntimeException var12) {
         }
      }

      return var1;
   }

   private static int startPerf(CommandOut var0, int var1) {
      CReNmVTXmt var2 = session;
      if (var2 == null) {
         var0.sendFeedback(Component.m_237113_("SGVulkanite: No world"));
         return 0;
      } else {
         var2.startPerf(var1);
         var0.sendFeedback(Component.m_237113_("SGVulkanite: Recording " + var1 + " s, play normally. The report goes into latest.log."));
         return 1;
      }
   }

   private static int togglePerfLive(CommandOut var0) {
      CReNmVTXmt var1 = session;
      if (var1 == null) {
         var0.sendFeedback(Component.m_237113_("SGVulkanite: No world"));
         return 0;
      }

      if (var1.stopPerf()) {
         var0.sendFeedback(Component.m_237113_("SGVulkanite: Performance report stopped."));
      } else {
         var1.startPerf(0, false);
         var0.sendFeedback(Component.m_237113_("SGVulkanite: Performance report every second into latest.log, /sgvulkanite perf live again stops it."));
      }

      return 1;
   }

   private static int startPerfAb(CommandOut var0) {
      CReNmVTXmt var1 = session;
      if (var1 == null) {
         var0.sendFeedback(Component.m_237113_("SGVulkanite: No world"));
         return 0;
      } else {
         var1.startPerf(6, true);
         var0.sendFeedback(
            Component.m_237113_("SGVulkanite: A/B recording, " + 7 * CNALfNcBqE.ab().size() + " s. Do not move. The report goes into latest.log.")
         );
         return 1;
      }
   }

   public static @Nullable CReNmVTXmt session() {
      return session;
   }

   public static Object chunkFade(Object var0) {
      if (session != null && config.enabled) {
         return config.borderFade && FADE_MILLIS > 0L ? FADE_MILLIS / 1000.0 : 0.001;
      } else {
         return var0;
      }
   }

   public static long chunkShown(int var0, int var1) {
      if (session != null && config.enabled) {
         long var2 = ChunkPos.m_45589_(var0, var1);
         long var4 = chunkShown.get(var2);
         if (var4 == Long.MIN_VALUE) {
            var4 = Util.m_137550_();
            chunkShown.put(var2, var4);
            newlyShown.add(var2);
         }

         return var4;
      } else {
         return Long.MIN_VALUE;
      }
   }

   public static boolean chunkComplete(int var0, int var1) {
      return !gating || NO_GATE || session == null || !config.enabled || completeChunks.contains(ChunkPos.m_45589_(var0, var1));
   }

   public static void setDrawnForFaces(LongOpenHashSet var0) {
      drawnForFaces = var0;
   }

   public static boolean vanillaSkipsChunk(int var0, int var1) {
      if (lodsCoverChunk(var0, var1)) {
         return true;
      }

      LongOpenHashSet var2 = drawnForFaces;
      return session != null && config.enabled && var2 != null && !var2.contains(ChunkPos.m_45589_(var0, var1));
   }

   public static void setCompleteChunks(LongSet var0) {
      boolean var1 = !gating || lodOnly != gatedLodOnly || !completeChunks.equals(var0);
      completeChunks.clear();
      completeChunks.addAll(var0);
      gating = true;
      gatedLodOnly = lodOnly;
      if (var1 && SODIUM) {
         SodiumChunks.redraw();
      }
   }

   public static boolean leavingChunk(int var0, int var1) {
      if (!FADE_OUT) {
         return false;
      }

      long var2 = ChunkPos.m_45589_(var0, var1);
      long var4 = Util.m_137550_();
      synchronized (leaving) {
         long var7 = leaving.getOrDefault(var2, Long.MIN_VALUE);
         if (var7 == Long.MIN_VALUE) {
            long var9 = chunkShown.get(var2);
            if (fadesChunks() && var9 != Long.MIN_VALUE && var4 - var9 >= FADE_MILLIS) {
               leaving.put(var2, var4);
               leavingCount = leaving.size();
               edgesMoved = true;
               newlyShown.add(var2);
               return true;
            } else {
               return false;
            }
         } else {
            return var4 - var7 < FADE_MILLIS;
         }
      }
   }

   public static int leavingNow() {
      return leavingCount;
   }

   public static long leftAt(long var0) {
      synchronized (leaving) {
         return leaving.getOrDefault(var0, Long.MIN_VALUE);
      }
   }

   public static boolean stopLeaving(int var0, int var1) {
      if (leavingCount == 0) {
         return false;
      }

      long var2 = ChunkPos.m_45589_(var0, var1);
      synchronized (leaving) {
         boolean var5 = leaving.remove(var2) != leaving.defaultReturnValue();
         leavingCount = leaving.size();
         if (!var5) {
            return false;
         }
      }

      long var8 = Util.m_137550_();
      chunkShown.put(var2, var8);
      newlyShown.add(var2);
      return true;
   }

   public static boolean fadesChunks() {
      return session != null && config.enabled && config.borderFade && FADE_MILLIS > 0L;
   }

   public static long shownAt(long var0) {
      return chunkShown.get(var0);
   }

   public static void markShown(long var0, long var2) {
      chunkShown.putIfAbsent(var0, var2);
   }

   public static void chunkHidden(int var0, int var1) {
      long var2 = ChunkPos.m_45589_(var0, var1);
      if (chunkShown.remove(var2) != chunkShown.defaultReturnValue()) {
         edgesMoved = true;
      }

      if (leavingCount != 0) {
         synchronized (leaving) {
            leaving.remove(var2);
            leavingCount = leaving.size();
         }
      }
   }

   public static void clearShown() {
      synchronized (leaving) {
         leaving.clear();
         leavingCount = 0;
      }

      chunkShown.clear();
      newlyShown.clear();
      completeChunks.clear();
      drawnForFaces = null;
      gating = false;
   }

   public static void drainShown(LongSet var0) {
      var0.addAll(newlyShown);
      newlyShown.clear();
   }

   public static String ditherFadeIn(String var0, String var1, String var2, String var3) {
      if (var0 != null && var0.contains(var1)) {
         String var4 = "{ uvec2 sgvkP = uvec2(gl_FragCoord.xy) & 3u; uint sgvkV = sgvkP.x ^ sgvkP.y;\n    if ("
            + var2
            + " < 1.0 && (float((sgvkV & 1u) << 3 | (sgvkP.y & 1u) << 2 | (sgvkV & 2u) | (sgvkP.y & 2u) >> 1) + 0.5) / 16.0 >= "
            + var2
            + ") discard; }\n    ";
         return var0.replace(var1, var4 + var3);
      } else {
         patchMissed("chunk fade in", var1);
         return var0;
      }
   }

   public static void patchMissed(String var0, String var1) {
      if (missedPatches.add(var0 + var1)) {
         LOGGER.warn("SGVK D0079 {} {}", var0, var1);
      }
   }

   public static boolean lodsCoverChunk(int var0, int var1) {
      if (session != null && config.enabled) {
         ClientLevel var2 = Minecraft.m_91087_().f_91073_;
         return var2 != null && !var2.m_7726_().m_5563_(var0, var1);
      } else {
         return false;
      }
   }

   public static boolean edgeChunk(int var0, int var1) {
      if (session == null || !config.enabled || !skipEdges) {
         return false;
      }

      if (lodOnly) {
         return true;
      }

      double var2 = areaRadius;
      if (var2 > 0.0) {
         double var4 = var0 * 16 + 8 - areaX;
         double var6 = var1 * 16 + 8 - areaZ;
         if (var4 * var4 + var6 * var6 > var2 * var2) {
            edgeHits++;
            return true;
         }
      }

      ClientLevel var8 = Minecraft.m_91087_().f_91073_;
      if (var8 == null) {
         return false;
      }

      ClientChunkCache var5 = var8.m_7726_();

      for (int var9 = 1; var9 <= 2; var9++) {
         if (!var5.m_5563_(var0 + var9, var1) || !var5.m_5563_(var0 - var9, var1) || !var5.m_5563_(var0, var1 + var9) || !var5.m_5563_(var0, var1 - var9)) {
            edgeHits++;
            return true;
         }
      }

      return false;
   }

   public static void setRealArea(double var0, double var2, double var4) {
      areaX = var0;
      areaZ = var2;
      areaRadius = SMOOTH_AREA ? var4 : -1.0;
   }

   public static boolean takeEdgesMoved() {
      boolean var0 = edgesMoved;
      edgesMoved = false;
      return var0;
   }

   public static SGVulkaniteConfig config() {
      return config;
   }

   public static void rebuild() {
      closeSession();
   }

   public static void resourcesReloading(CompletableFuture<Void> var0) {
      reloading = true;
      var0.whenComplete((var0x, var1) -> Minecraft.m_91087_().execute(() -> {
         reloading = false;
         rebuild();
      }));
   }

   private static int drawAnyway(CommandOut var0, boolean var1) {
      Minecraft var2 = Minecraft.m_91087_();
      IntegratedServer var3 = Replay.local(var2);
      ServerLevel var4 = var3 != null && var2.f_91073_ != null ? var3.m_129880_(var2.f_91073_.m_46472_()) : null;
      if (var4 == null) {
         var0.sendError(Component.m_237113_("SGVulkanite: Only available in singleplayer."));
         return 0;
      } else {
         double var5 = CGmSozTlAy.measuredMillis(var4);
         if (var1 && var5 > 30.0) {
            var0.sendError(
               Component.m_237113_(
                  String.format(
                     Locale.ROOT,
                     "SGVulkanite: %s takes %.0f ms a column, too slow for LODs. Real chunk generation shows its terrain instead: /sgvulkanite realgen",
                     var4.m_7726_().m_8481_().getClass().getSimpleName(),
                     var5
                  )
               )
            );
            return 0;
         } else {
            CkoRntwzkV.mYETeQHeYR(var4, var1);
            closeSession();
            var0.sendFeedback(
               Component.m_237113_(
                  var1
                     ? "SGVulkanite now draws " + var4.m_46472_().m_135782_() + " anyway. Undo: /sgvulkanite drawanyway off"
                     : "SGVulkanite no longer draws " + var4.m_46472_().m_135782_() + " where it would stand aside."
               )
            );
            return 1;
         }
      }
   }

   private static int realGen(CommandOut var0, boolean var1) {
      config.realGeneration = var1;
      config.save();
      closeSession();
      var0.sendFeedback(
         Component.m_237113_(var1 ? "SGVulkanite: Real chunk generation is on. Undo: /sgvulkanite realgen off" : "SGVulkanite: Real chunk generation is off.")
      );
      return 1;
   }

   public static void tell(Component var0) {
      Minecraft var1 = Minecraft.m_91087_();
      var1.execute(() -> {
         if (var1.f_91074_ != null) {
            var1.f_91074_.m_5661_(var0, false);
         }
      });
   }

   public static void tell(String var0) {
      Minecraft var1 = Minecraft.m_91087_();
      var1.execute(() -> {
         if (var1.f_91074_ != null) {
            var1.f_91074_.m_5661_(Component.m_237113_(var0), false);
         }
      });
   }

   private static String modVersion(String var0) {
      try {
         return Loader.IT.mod(var0).map(Loader.Mod::version).orElse("");
      } catch (LinkageError | RuntimeException var2) {
         return "";
      }
   }

   private static void tick(Minecraft var0) {
      if (openConfig && var0.f_91080_ == null) {
         openConfig = false;
         var0.m_91152_(ConfigScreens.create(null));
      }

      ClientLevel var1 = var0.f_91073_;
      if (ConfigValues.cavesHint && var0.f_91074_ != null) {
         ConfigValues.cavesHint = false;
         var0.f_91074_.m_213846_(Component.m_237115_("sgvulkanite.chat.deterministic_caves"));
      }

      if (!saidWwoo && var0.f_91074_ != null && Loader.IT.isModLoaded("wwoo") && !config.realGeneration) {
         saidWwoo = true;
         var0.f_91074_.m_213846_(Component.m_237115_("sgvulkanite.chat.wwoo"));
      }

      if (!saidStreams && var0.f_91074_ != null && StreamsCompat.active && !config.caves) {
         saidStreams = true;
         var0.f_91074_.m_213846_(Component.m_237115_("sgvulkanite.chat.streams"));
      }

      if (!saidCompat && var0.f_91074_ != null && !CompatMixins.failures().isEmpty()) {
         saidCompat = true;

         for (String var3 : CompatMixins.failures()) {
            String var4 = Loader.IT.isModLoaded(var3) ? " " + modVersion(var3) : "";
            var0.f_91074_
               .m_5661_(
                  Component.m_237113_("SGVulkanite: " + var3 + var4 + " is not supported yet, SGVulkanite runs without it. Details are in the log."), false
               );
         }
      }

      BakedModel var7 = var1 == null ? null : var0.m_91304_().m_119430_().m_110893_(Blocks.f_50069_.m_49966_());
      CReNmVTXmt var8 = session;
      boolean var9 = var8 != null && (var8.level() != var1 || var7 != modelSetSeen || !config.enabled);
      CReNmVTXmt var5 = var9 && var1 != null && var7 == modelSetSeen && config.enabled && var1.m_46472_() != var8.dimension()
         ? sides.remove(var1.m_46472_())
         : null;
      if (var5 != null) {
         CReNmVTXmt var6 = var8;
         session = var5;
         clearShown();
         if (sides.size() < 2) {
            var6.demote();
            sides.put(var6.dimension(), var6);
            sideAsked.put(var6.dimension(), new SGVulkanite.SideAsk(Util.m_137550_(), 0, 0, var6.level()));
         } else {
            var6.close();
         }

         var5.rebind(var1);
         var5.promote();
         var5.loadedBefore();
         var8 = var5;
      } else if (var9) {
         closeSession();
         var8 = null;
      }

      if (var8 == null
         && var1 != null
         && config.enabled
         && var0.f_91074_ != null
         && !(var0.f_91080_ instanceof LevelLoadingScreen)
         && !(var0.f_91080_ instanceof ReceivingLevelScreen)) {
         modelSetSeen = var7;
         CReNmVTXmt var10 = CReNmVTXmt.create(var0, var1, config);
         session = var10;
         var10.loadedBefore();
      }

      tickSides(var0);
   }

   public static void setRenderProjection(Matrix4f var0) {
      renderProjection.set(var0);
      haveRenderProjection = true;
   }

   public static @Nullable Matrix4fc renderProjection() {
      return haveRenderProjection ? renderProjection : null;
   }

   public static void chunkLeaving(ClientLevel var0, LevelChunk var1) {
      CReNmVTXmt var2 = session;
      if (var2 != null && var2.level() == var0) {
         var2.chunkLeaving(var1);
      }
   }

   public static void touchChunk(ClientLevel var0, int var1, int var2) {
      CReNmVTXmt var3 = session;
      if (var3 != null && var3.level() == var0) {
         var3.touchChunk(var1, var2);
      }
   }

   private static void closeSession() {
      CReNmVTXmt var0 = session;
      session = null;
      closeSides();
      clearShown();
      if (var0 != null) {
         var0.close();
      }
   }

   public static void setLetItRip(boolean var0) {
      if (letItRip != var0) {
         letItRip = var0;
         ripPaused = false;
         if (var0) {
            ripNoticePending = true;
            ripNotice();
         } else {
            ripNoticePending = false;
            ripLine(Component.m_237113_("SGVulkanite: Let it Rip is off. Terrain past the set distance is gone."));
         }
      }
   }

   public static void setRipPaused(boolean var0) {
      if (letItRip && ripPaused != var0) {
         ripPaused = var0;
         ripLine(
            ripButtons(Component.m_237113_(var0 ? "SGVulkanite: Let it Rip paused, the terrain so far stays. " : "SGVulkanite: Let it Rip resumed. "), var0)
         );
      }
   }

   public static void ripNotice() {
      if (ripNoticePending && Minecraft.m_91087_().f_91074_ != null) {
         ripNoticePending = false;
         ripLine(ripButtons(Component.m_237113_("SGVulkanite: Let it Rip is on. Terrain keeps generating outward until stopped. "), false));
      }
   }

   private static Component ripButtons(MutableComponent var0, boolean var1) {
      var0.m_7220_(ripButton("[Stop]", "/sgvulkanite rip off", "Turns Let it Rip off and removes the terrain past the set distance.", ChatFormatting.RED));
      var0.m_130946_(" ");
      return var0.m_7220_(
         var1
            ? ripButton("[Resume generation]", "/sgvulkanite rip resume", "Continues generating outward.", ChatFormatting.GREEN)
            : ripButton("[Pause generation]", "/sgvulkanite rip pause", "Stops generating outward and keeps the terrain so far.", ChatFormatting.YELLOW)
      );
   }

   private static Component ripButton(String var0, String var1, String var2, ChatFormatting var3) {
      return Component.m_237113_(var0)
         .m_130938_(
            var3x -> var3x.m_131140_(var3)
               .m_131142_(new ClickEvent(Action.RUN_COMMAND, var1))
               .m_131144_(new HoverEvent(net.minecraft.network.chat.HoverEvent.Action.f_130831_, Component.m_237113_(var2)))
         );
   }

   private static void ripLine(Component var0) {
      Minecraft var1 = Minecraft.m_91087_();
      var1.execute(() -> {
         if (var1.f_91074_ != null) {
            var1.f_91074_.m_5661_(var0, false);
         }
      });
   }

   public static void setRadiusBlocks(float var0) {
      radiusBlocks = var0;
   }

   public static float farPlaneBlocks() {
      return session == null ? 0.0F : radiusBlocks * 1.5F + 4096.0F;
   }

   public static float packFar() {
      return session == null ? 0.0F : Math.min(radiusBlocks, PACK_FAR);
   }

   public static void setFog(float var0, float var1, Vector4f var2) {
      boolean var3 = var2.w >= 0.999F;
      fogSpherical = var3 && var0 > 0.0F ? var0 : Double.MAX_VALUE;
      fogCylindrical = var3 && var1 > 0.0F ? var1 : Double.MAX_VALUE;
   }

   public static void setLodFog(Vector4f var0, float var1, float var2, float var3, float var4) {
      float var5 = Math.max(var2, var4);
      lodFog = CPvxafAVlw.fog(var0, var1, var2, var3, var4, var5, var5);
   }

   public static @Nullable CgZkprwoND lodFog() {
      return lodFog;
   }

   public static double fogSpherical() {
      return fogSpherical;
   }

   public static double fogCylindrical() {
      return fogCylindrical;
   }

   public static float fogEndBlocks() {
      return session == null ? 0.0F : radiusBlocks;
   }

   public static void drawLods(CzHtwrGELl var0, Matrix4fc var1, CgZkprwoND var2) {
      CReNmVTXmt var3 = session;
      if (var3 != null) {
         if (ShaderPacks.inUse() && ShaderPacks.voxyLods() != null) {
            voxyState = var0;
            voxyView = var1;
            voxyFog = var2;
         } else {
            var3.render(var0, var1, var2);

            for (CReNmVTXmt var5 : sides.values()) {
               var5.releaseViews();
            }
         }
      }
   }

   public static boolean otherLevel() {
      CReNmVTXmt var0 = session;
      ClientLevel var1 = Minecraft.m_91087_().f_91073_;
      return var0 != null && var1 != null && var0.dimension() != var1.m_46472_() || viewDepth > 1;
   }

   public static boolean viewWithLods() {
      CReNmVTXmt var0 = session;
      ClientLevel var1 = Minecraft.m_91087_().f_91073_;
      return viewDepth > 1 && var0 != null && var1 != null && CReNmVTXmt.PORTAL_VIEWS && config.enabled;
   }

   public static boolean sidesOn() {
      return session != null && CReNmVTXmt.PORTAL_VIEWS && config.enabled;
   }

   public static void drawLodView(CzHtwrGELl var0, Matrix4fc var1, CgZkprwoND var2) {
      CReNmVTXmt var3 = session;
      if (var3 != null) {
         ClientLevel var4 = Minecraft.m_91087_().f_91073_;
         if (var4 != null && var4 != var3.level()) {
            CqNcAbhwRY var5 = var0.fUQNkfEMVL;
            sideAsked.put(
               var4.m_46472_(), new SGVulkanite.SideAsk(Util.m_137550_(), Mth.m_14107_(var5.pos.f_82479_) >> 4, Mth.m_14107_(var5.pos.f_82481_) >> 4, var4)
            );
            CReNmVTXmt var6 = sides.get(var4.m_46472_());
            if (var6 != null) {
               var6.rebind(var4);
               var6.renderView(var0, var1, var2);
            }
         } else {
            var3.renderView(var0, var1, var2);
         }
      }
   }

   public static Collection<CReNmVTXmt> sideSessions() {
      return sides.values();
   }

   private static void tickSides(Minecraft var0) {
      CReNmVTXmt var1 = session;
      long var2 = Util.m_137550_();
      Iterator var4 = sides.entrySet().iterator();

      while (var4.hasNext()) {
         Entry var5 = (Entry)var4.next();
         SGVulkanite.SideAsk var6 = sideAsked.get(var5.getKey());
         if (var1 == null || !sidesOn() || var5.getKey() == var1.dimension() || var6 == null || var2 - var6.at() > 60000L) {
            LOGGER.info("SGVK D0080 {}", ((ResourceKey)var5.getKey()).m_135782_());
            var4.remove();
            ((CReNmVTXmt)var5.getValue()).close();
         }
      }

      sideAsked.values().removeIf(var2x -> var2 - var2x.at() > 60000L);
      if (var1 != null && sidesOn() && var0.f_91074_ != null) {
         for (Entry var9 : sideAsked.entrySet()) {
            ClientLevel var10 = ((SGVulkanite.SideAsk)var9.getValue()).level();
            if (sides.size() < 2 && !sides.containsKey(var9.getKey()) && var9.getKey() != var1.dimension()) {
               CReNmVTXmt var7 = CReNmVTXmt.createSide(var0, var10, config);
               sides.put((ResourceKey<Level>)var9.getKey(), var7);
               var7.loadedAround(((SGVulkanite.SideAsk)var9.getValue()).chunkX(), ((SGVulkanite.SideAsk)var9.getValue()).chunkZ());
            }
         }
      } else {
         sideAsked.clear();
      }
   }

   private static void closeSides() {
      for (CReNmVTXmt var1 : sides.values()) {
         var1.close();
      }

      sides.clear();
      sideAsked.clear();
   }

   public static void viewIn() {
      int var0 = 1;
      if (viewDepth == 0) {
         var0 += PortalLayer.get();
      }

      viewDepth += var0;
      if (viewStepAt < viewSteps.length) {
         viewSteps[viewStepAt] = var0;
      }

      viewStepAt++;
   }

   public static void viewOut() {
      viewStepAt--;
      viewDepth = viewDepth - (viewStepAt >= 0 && viewStepAt < viewSteps.length ? viewSteps[viewStepAt] : 1);
      if (viewStepAt < 0 || viewDepth < 0) {
         viewStepAt = 0;
         viewDepth = 0;
      }
   }

   public static void drawVoxyLods() {
      CReNmVTXmt var0 = session;
      CzHtwrGELl var1 = voxyState;
      voxyState = null;
      if (var0 != null && var1 != null && voxyView != null && voxyFog != null) {
         var0.render(var1, voxyView, voxyFog);
      }
   }

   public static void drawPackWater() {
      CReNmVTXmt var0 = session;
      if (var0 != null) {
         var0.drawPackWater();
      }
   }

   static {
      chunkShown.defaultReturnValue(Long.MIN_VALUE);
      leaving.defaultReturnValue(Long.MIN_VALUE);
   }

   private record SideAsk(long at, int chunkX, int chunkZ, ClientLevel level) {
   }
}
