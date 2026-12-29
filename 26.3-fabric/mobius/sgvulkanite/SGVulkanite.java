package mobius.sgvulkanite;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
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
import mobius.seedgen.core.platform.Loader.Mod;
import mobius.sgvulkanite.compat.PortalLayer;
import mobius.sgvulkanite.compat.ShaderPacks;
import mobius.sgvulkanite.compat.streams.StreamsCompat;
import mobius.sgvulkanite.config.ConfigScreens;
import mobius.sgvulkanite.config.ConfigValues;
import mobius.sgvulkanite.mixin.CompatMixins;
import mobius.sgvulkanite.mixin.DebugScreenEntriesInvoker;
import mobius.sgvulkanite.net.HiddenWorld;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.net.MultiplayerClient;
import mobius.sgvulkanite.net.Replay;
import mobius.sgvulkanite.net.ServerSeed;
import mobius.sgvulkanite.net.SharedWorldgen;
import mobius.sgvulkanite.p07a3b245.CVoUnjoBDF;
import mobius.sgvulkanite.p07a3b245.CWMLfxCjFb;
import mobius.sgvulkanite.p07a3b245.CtBWPsvyVS;
import mobius.sgvulkanite.p07a3b245.CtsUICnAEl;
import mobius.sgvulkanite.p8d138c6b.CAcFbatBWt;
import mobius.sgvulkanite.p8d138c6b.CQaPjPsCfs;
import mobius.sgvulkanite.p8d138c6b.CWYRLoJDtx;
import mobius.sgvulkanite.p8d138c6b.CbazvQOycl;
import mobius.sgvulkanite.p8d138c6b.CvRHpTQXHG;
import mobius.sgvulkanite.p980364eb.CNBtxeUJKp;
import mobius.sgvulkanite.p9b923859.CAAbNRWDTB;
import mobius.sgvulkanite.p9b923859.CFmXGyvZIg;
import mobius.sgvulkanite.p9b923859.CQcLIIrVsI;
import mobius.sgvulkanite.p9b923859.CUbLKSIWTX;
import mobius.sgvulkanite.p9b923859.CeyEwvjmkl;
import mobius.sgvulkanite.p9defe60e.CMgnelgVHr;
import mobius.sgvulkanite.p9defe60e.CYXfLUFeOg;
import mobius.sgvulkanite.p9defe60e.CnGVsaJpEC;
import mobius.sgvulkanite.p9defe60e.CuFAnVwciQ;
import mobius.sgvulkanite.p9defe60e.CzRShCTCjI;
import mobius.sgvulkanite.pb2026c75.CJGeaUVVPo;
import mobius.sgvulkanite.pb2026c75.CZnSWhZpSJ;
import mobius.sgvulkanite.pf0b2386f.CeBZoWXXxt;
import mobius.sgvulkanite.platform.ClientEvents;
import mobius.sgvulkanite.platform.CommandOut;
import mobius.sgvulkanite.platform.Events;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.block.BlockStateModelSet;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.ClickEvent.RunCommand;
import net.minecraft.network.chat.HoverEvent.ShowText;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SGVulkanite {
   public static final String MOD_ID = "sgvulkanite";
   public static final Logger LOGGER = LoggerFactory.getLogger("SGVulkanite");
   private static SGVulkaniteConfig config = new SGVulkaniteConfig();
   private static boolean openConfig;
   private static @Nullable CAAbNRWDTB session;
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
   private static final Map<ResourceKey<Level>, CAAbNRWDTB> sides = new HashMap<>();
   private static final Map<ResourceKey<Level>, SGVulkanite.SideAsk> sideAsked = new HashMap<>();
   private static final int MAX_SIDES = 2;
   private static final long SIDE_KEEP_MILLIS = 60000L;
   public static volatile boolean viewDraw = true;
   public static volatile boolean viewSplit = true;
   public static int viewDepth;
   private static final int[] viewSteps = new int[32];
   private static int viewStepAt;
   public static volatile String fogTrace = "";

   public void onInitializeClient() {
      DebugScreenEntriesInvoker.sgvulkanite$register(CWYRLoJDtx.ID, new CWYRLoJDtx());
      Migration.keys(Loader.IT.gameDir());
      CuFAnVwciQ.init();
      config = SGVulkaniteConfig.load();
      CYXfLUFeOg.fLlDfYTWjL = () -> config.fixedFeatureOrder;
      ShaderPacks.register();
      CQaPjPsCfs.register();
      ClientEvents.HUD.add((var0, var1) -> {
         CAAbNRWDTB var2 = session;
         Minecraft var3 = Minecraft.getInstance();
         if (config.showStats && var2 != null) {
            boolean var4 = var3.getDebugOverlay().showDebugScreen();
            int var5 = var0.guiWidth();
            byte var6 = 4;

            for (String var8 : var2.statusLines(var3.getFps())) {
               int var9 = var3.font.width(var8);
               int var10 = var4 ? var5 - var9 - 3 : 3;
               var0.fill(var10 - 1, var6 - 1, var10 + var9 + 1, var6 + 9, -1879048192);
               var0.text(var3.font, var8, var10, var6, -2039584, false);
               var6 += 10;
            }
         }
      });
      MultiplayerClient.init();
      ClientEvents.TICK_END.add(SGVulkanite::tick);
      if (CFmXGyvZIg.on()) {
         ClientEvents.TICK_END.add(var0 -> CFmXGyvZIg.mxbXtPGkVG());
         ClientEvents.HUD.add((var0, var1) -> CFmXGyvZIg.mxbXtPGkVG());
      }

      ClientEvents.CHUNK_LOAD.add((var0, var1) -> {
         CAAbNRWDTB var2 = session;
         if (var2 != null && var2.level() == var0) {
            var2.onChunkLoaded(var1);
         }

         CAAbNRWDTB var3 = sides.get(var0.dimension());
         if (var3 != null && var2 != var3) {
            var3.rebind(var0);
            var3.onChunkLoaded(var1);
         }
      });
      ClientEvents.CHUNK_UNLOAD.add((var0, var1) -> {
         CAAbNRWDTB var2 = session;
         if (var2 != null && var2.level() == var0) {
            var2.onChunkUnloaded(var1);
         }

         CAAbNRWDTB var3 = sides.get(var0.dimension());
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
            CAAbNRWDTB var1 = session;
            if (var1 != null) {
               var1.stopBackgroundWork();
            }
         }
      });
   }

   public static LiteralArgumentBuilder<CommandOut> command() {
      return (LiteralArgumentBuilder<CommandOut>)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandOut.literal(
                                                                              "sgvulkanite"
                                                                           )
                                                                           .then(CommandOut.literal("status").executes(var0 -> {
                                                                              CAAbNRWDTB var1 = session;
                                                                              ((CommandOut)var0.getSource())
                                                                                 .sendFeedback(
                                                                                    Component.literal(var1 == null ? "SGVulkanite: No world" : var1.status())
                                                                                 );
                                                                              return 1;
                                                                           })))
                                                                        .then(CommandOut.literal("relearn").executes(var0 -> {
                                                                           CAAbNRWDTB var1 = session;
                                                                           ((CommandOut)var0.getSource())
                                                                              .sendFeedback(
                                                                                 Component.literal(var1 == null ? "SGVulkanite: No world" : var1.relearn())
                                                                              );
                                                                           return 1;
                                                                        })))
                                                                     .then(
                                                                        ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandOut.literal(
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
                                                                                                   CAAbNRWDTB var1 = session;
                                                                                                   if (var1 == null) {
                                                                                                      ((CommandOut)var0.getSource())
                                                                                                         .sendFeedback(
                                                                                                            Component.literal("SGVulkanite: No world")
                                                                                                         );
                                                                                                      return 0;
                                                                                                   } else {
                                                                                                      int var2 = var1.startPerfWater();
                                                                                                      ((CommandOut)var0.getSource())
                                                                                                         .sendFeedback(
                                                                                                            Component.literal(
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
                                                                                       CommandOut.literal("mesh")
                                                                                          .executes(
                                                                                             var0 -> {
                                                                                                CAAbNRWDTB var1 = session;
                                                                                                if (var1 == null) {
                                                                                                   ((CommandOut)var0.getSource())
                                                                                                      .sendFeedback(Component.literal("SGVulkanite: No world"));
                                                                                                   return 0;
                                                                                                } else if (!CtsUICnAEl.mNUPsouGMV()) {
                                                                                                   ((CommandOut)var0.getSource())
                                                                                                      .sendFeedback(
                                                                                                         Component.literal(
                                                                                                            "SGVulkanite: Mesh shaders are not supported by this GPU."
                                                                                                         )
                                                                                                      );
                                                                                                   return 0;
                                                                                                } else {
                                                                                                   int var2 = var1.startPerfMesh();
                                                                                                   ((CommandOut)var0.getSource())
                                                                                                      .sendFeedback(
                                                                                                         Component.literal(
                                                                                                            "SGVulkanite: Mesh shader recording, about "
                                                                                                               + var2
                                                                                                               + " s. Do not move, mesh shaders turn on by themselves. The report goes into latest.log."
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
                                                                                             CAAbNRWDTB var1 = session;
                                                                                             if (var1 == null) {
                                                                                                ((CommandOut)var0.getSource())
                                                                                                   .sendFeedback(Component.literal("SGVulkanite: No world"));
                                                                                                return 0;
                                                                                             } else {
                                                                                                int var2 = var1.startPerfFull();
                                                                                                ((CommandOut)var0.getSource())
                                                                                                   .sendFeedback(
                                                                                                      Component.literal(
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
                                                                                       (CommandOut)var0.getSource(),
                                                                                       IntegerArgumentType.getInteger(var0, "seconds")
                                                                                    )
                                                                                 )
                                                                           )
                                                                     ))
                                                                  .then(
                                                                     CommandOut.literal("genbench")
                                                                        .executes(
                                                                           var0 -> {
                                                                              CAAbNRWDTB var1 = session;
                                                                              Minecraft var2 = Minecraft.getInstance();
                                                                              if (var1 != null && var2.player != null) {
                                                                                 ((CommandOut)var0.getSource())
                                                                                    .sendFeedback(
                                                                                       Component.literal(
                                                                                          var1.startGenBench(
                                                                                             var2.player.getBlockX(),
                                                                                             var2.player.getBlockZ(),
                                                                                             var1x -> var2.execute(() -> {
                                                                                                if (var2.player != null) {
                                                                                                   var2.player.sendSystemMessage(Component.literal(var1x));
                                                                                                }
                                                                                             })
                                                                                          )
                                                                                       )
                                                                                    );
                                                                                 return 1;
                                                                              } else {
                                                                                 ((CommandOut)var0.getSource())
                                                                                    .sendFeedback(Component.literal("SGVulkanite: No world"));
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
                                                                              (var0, var1) -> SharedSuggestionProvider.suggest(
                                                                                 new String[]{
                                                                                    "water", "solid", "seam", "edges", "realgen", "thinsides", "culling"
                                                                                 },
                                                                                 var1
                                                                              )
                                                                           )
                                                                           .executes(
                                                                              var0 -> {
                                                                                 String var1 = StringArgumentType.getString(var0, "what");

                                                                                 String var2 = switch (var1) {
                                                                                    case "water" -> "lod water "
                                                                                       + ((CvRHpTQXHG.drawWater ^= true) ? "on" : "off");
                                                                                    case "solid" -> "lod terrain "
                                                                                       + ((CvRHpTQXHG.drawSolid ^= true) ? "on" : "off");
                                                                                    case "seam" -> {
                                                                                       CbazvQOycl.feahkgAeUV ^= true;
                                                                                       CbazvQOycl.mmhoxEsKGO();
                                                                                       yield "seam "
                                                                                          + (
                                                                                             CbazvQOycl.feahkgAeUV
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
                                                                                       CMgnelgVHr.onlyReal ^= true;
                                                                                       closeSession();
                                                                                       yield CMgnelgVHr.onlyReal
                                                                                          ? "only real chunks (generated, explored, imported)"
                                                                                             + (config.realGeneration ? "" : " (its off in the settings)")
                                                                                          : "all lods again";
                                                                                    }
                                                                                    case "thinsides" -> {
                                                                                       CNBtxeUJKp.fqaHNYQyZR ^= true;
                                                                                       closeSession();
                                                                                       yield "ground side faces under half a pixel "
                                                                                          + (
                                                                                             CNBtxeUJKp.fqaHNYQyZR
                                                                                                ? "dropped (rebuilding)"
                                                                                                : "kept (rebuilding)"
                                                                                          );
                                                                                    }
                                                                                    case "culling" -> "gpu culling tests "
                                                                                       + ((CvRHpTQXHG.gpuCulling ^= true) ? "on" : "off (everything drawn)");
                                                                                    default -> "unknown, use water, solid, seam, edges, realgen, thinsides or culling";
                                                                                 };
                                                                                 ((CommandOut)var0.getSource())
                                                                                    .sendFeedback(Component.literal("SGVulkanite debug: " + var2));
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
                                                               .then(
                                                                  CommandOut.literal("on").executes(var0 -> featureOrder((CommandOut)var0.getSource(), true))
                                                               ))
                                                            .then(CommandOut.literal("off").executes(var0 -> featureOrder((CommandOut)var0.getSource(), false)))
                                                      ))
                                                   .then(
                                                      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandOut.literal("worldgen")
                                                               .executes(
                                                                  var0 -> {
                                                                     ((CommandOut)var0.getSource())
                                                                        .sendFeedback(
                                                                           Component.literal(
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
                                                            long var1 = CQcLIIrVsI.ffDljZRCxw;
                                                            ((CommandOut)var0.getSource())
                                                               .sendFeedback(
                                                                  Component.literal(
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
                                                               CQcLIIrVsI.ffDljZRCxw = var1 * 1000L;
                                                               ((CommandOut)var0.getSource())
                                                                  .sendFeedback(
                                                                     Component.literal(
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
                                                         int var1 = CtBWPsvyVS.dropSmall;
                                                         ((CommandOut)var0.getSource())
                                                            .sendFeedback(
                                                               Component.literal(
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
                                                            CtBWPsvyVS.dropSmall = var1;
                                                            ((CommandOut)var0.getSource())
                                                               .sendFeedback(
                                                                  Component.literal(
                                                                     "SGVulkanite: "
                                                                        + (
                                                                           var1 == 0
                                                                              ? "no quads dropped"
                                                                              : "quads up to " + var1 + " px dropped (gpu culler only)"
                                                                        )
                                                                  )
                                                               );
                                                            return 1;
                                                         }
                                                      )
                                                )
                                          ))
                                       .then(
                                          CommandOut.literal("stuck")
                                             .executes(
                                                var0 -> {
                                                   CQcLIIrVsI var1 = session == null ? null : session.tiles();
                                                   if (var1 == null) {
                                                      ((CommandOut)var0.getSource()).sendFeedback(Component.literal("SGVulkanite: No LODs running"));
                                                      return 0;
                                                   } else if (!CQcLIIrVsI.faWxgRIEfW) {
                                                      CQcLIIrVsI.faWxgRIEfW = true;
                                                      ((CommandOut)var0.getSource())
                                                         .sendFeedback(
                                                            Component.literal(
                                                               "SGVulkanite: Watching tiles that stay coarse, run /sgvulkanite stuck again while it happens"
                                                            )
                                                         );
                                                      return 1;
                                                   } else {
                                                      LOGGER.info("SGVK D0083 {} {}", session.stuckReport(), var1.mzaIZWLoOF());
                                                      ((CommandOut)var0.getSource())
                                                         .sendFeedback(Component.literal("SGVulkanite: Stuck tiles written to the log"));
                                                      return 1;
                                                   }
                                                }
                                             )
                                       ))
                                    .then(
                                       CommandOut.literal("gputime")
                                          .executes(
                                             var0 -> {
                                                CWMLfxCjFb.enabled = !CWMLfxCjFb.enabled;
                                                ((CommandOut)var0.getSource())
                                                   .sendFeedback(
                                                      Component.literal(
                                                         "SGVulkanite: LOD gpu times " + (CWMLfxCjFb.enabled ? "on the debug screen (F3)" : "off")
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
                                             CUbLKSIWTX.on = !CUbLKSIWTX.on;
                                             ((CommandOut)var0.getSource())
                                                .sendFeedback(
                                                   Component.literal(
                                                      CUbLKSIWTX.on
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
                                          CAAbNRWDTB.drawing = !CAAbNRWDTB.drawing;
                                          ((CommandOut)var0.getSource())
                                             .sendFeedback(
                                                Component.literal(
                                                   "SGVulkanite: LODs "
                                                      + (CAAbNRWDTB.drawing ? "drawn" : "hidden, generation keeps running")
                                                      + " (/sgvulkanite draw again to switch)"
                                                )
                                             );
                                          return 1;
                                       }
                                    )
                              ))
                           .then(
                              ((LiteralArgumentBuilder)CommandOut.literal("mesh")
                                    .executes(
                                       var0 -> {
                                          if (!CtsUICnAEl.mNUPsouGMV()) {
                                             ((CommandOut)var0.getSource())
                                                .sendFeedback(Component.literal("SGVulkanite: Mesh shaders are not supported by this GPU."));
                                             return 0;
                                          } else {
                                             CZnSWhZpSJ.enabled = !CZnSWhZpSJ.enabled;
                                             ((CommandOut)var0.getSource())
                                                .sendFeedback(
                                                   Component.literal(
                                                      "SGVulkanite: Mesh shaders "
                                                         + (CtsUICnAEl.mJkNHcsOUa() ? "on" : (CZnSWhZpSJ.enabled ? "failed, see the log" : "off"))
                                                         + " (/sgvulkanite mesh again to switch)"
                                                   )
                                                );
                                             return 1;
                                          }
                                       }
                                    ))
                                 .then(
                                    CommandOut.literal("trace")
                                       .executes(
                                          var0 -> {
                                             if (!CtsUICnAEl.mNUPsouGMV() || CVoUnjoBDF.device() != null) {
                                                ((CommandOut)var0.getSource())
                                                   .sendFeedback(Component.literal("SGVulkanite: The mesh trace needs mesh shaders on OpenGL."));
                                                return 0;
                                             } else if (CJGeaUVVPo.on) {
                                                CJGeaUVVPo.mllJDfLTvR();
                                                ((CommandOut)var0.getSource())
                                                   .sendFeedback(
                                                      Component.literal(
                                                         "SGVulkanite: Mesh trace off, mesh shaders still " + (CZnSWhZpSJ.enabled ? "on" : "off")
                                                      )
                                                   );
                                                return 1;
                                             } else {
                                                CJGeaUVVPo.on = true;
                                                CZnSWhZpSJ.enabled = true;
                                                ((CommandOut)var0.getSource())
                                                   .sendFeedback(
                                                      Component.literal(
                                                         "SGVulkanite: Mesh shaders on w/ the trace (slow on purpose), written to " + CJGeaUVVPo.file()
                                                      )
                                                   );
                                                return 1;
                                             }
                                          }
                                       )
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
                     ((CommandOut)var0.getSource()).sendFeedback(Component.literal("SGVulkanite: Reloaded"));
                     return 1;
                  })))
               .then(CommandOut.literal("toggle").executes(var0 -> {
                  config.enabled = !config.enabled;
                  config.save();
                  if (!config.enabled) {
                     closeSession();
                  }

                  ((CommandOut)var0.getSource()).sendFeedback(Component.literal("SGVulkanite: " + (config.enabled ? "on" : "off")));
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
            ((CommandOut)var0.getSource()).sendFeedback(Component.literal("SGVulkanite: Distance " + config.distanceChunks + " chunks"));
            return 1;
         })));
   }

   private static int featureOrder(CommandOut var0, Boolean var1) {
      IntegratedServer var2 = Minecraft.getInstance().getSingleplayerServer();
      if (var2 != null && !Multiplayer.hidden(var2)) {
         var2.execute(() -> {
            if (var1 != null) {
               CYXfLUFeOg.myYmwINwQN(var2, var1);
            }

            String var3 = CYXfLUFeOg.status(var2);
            Minecraft.getInstance().execute(() -> {
               var0.sendFeedback(Component.literal("SGVulkanite: " + var3));
               if (var1 != null) {
                  rebuild();
               }
            });
         });
         return 1;
      } else {
         var0.sendFeedback(
            Component.literal("SGVulkanite: Deterministic Feature Placement is set by the server, here " + (CYXfLUFeOg.mDgWMICxRC() ? "on" : "off"))
         );
         return 0;
      }
   }

   private static LiteralArgumentBuilder<CommandOut> importCommand() {
      StringArgumentType var0 = StringArgumentType.string();
      return (LiteralArgumentBuilder<CommandOut>)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandOut.literal(
                                       "import"
                                    )
                                    .executes(var0x -> importReply((CommandOut)var0x.getSource(), CAAbNRWDTB::importList)))
                                 .then(CommandOut.literal("list").executes(var0x -> importReply((CommandOut)var0x.getSource(), CAAbNRWDTB::importList))))
                              .then(
                                 ((LiteralArgumentBuilder)CommandOut.literal("voxy")
                                       .executes(var0x -> startImport((CommandOut)var0x.getSource(), var0xx -> CeBZoWXXxt.voxyHere(var0xx, null))))
                                    .then(
                                       ((RequiredArgumentBuilder)CommandOut.argument("source", var0)
                                             .suggests(suggest(CeBZoWXXxt::mwwMCNdADA))
                                             .executes(
                                                var0x -> startImport(
                                                   (CommandOut)var0x.getSource(), var1 -> CeBZoWXXxt.voxySource(var1, arg(var0x, "source"), null)
                                                )
                                             ))
                                          .then(
                                             CommandOut.argument("folder", StringArgumentType.word())
                                                .suggests(
                                                   (var0x, var1) -> SharedSuggestionProvider.suggest(
                                                      CeBZoWXXxt.mIITthqRvF(Minecraft.getInstance(), arg(var0x, "source")), var1
                                                   )
                                                )
                                                .executes(
                                                   var0x -> startImport(
                                                      (CommandOut)var0x.getSource(),
                                                      var1 -> CeBZoWXXxt.voxySource(var1, arg(var0x, "source"), arg(var0x, "folder"))
                                                   )
                                                )
                                          )
                                    )
                              ))
                           .then(
                              ((LiteralArgumentBuilder)CommandOut.literal("world")
                                    .executes(var0x -> startImport((CommandOut)var0x.getSource(), CeBZoWXXxt::thisWorld)))
                                 .then(
                                    CommandOut.argument("world", var0)
                                       .suggests(suggest(CeBZoWXXxt::mAUNRmrQeF))
                                       .executes(var0x -> startImport((CommandOut)var0x.getSource(), var1 -> CeBZoWXXxt.world(var1, arg(var0x, "world"))))
                                 )
                           ))
                        .then(
                           CommandOut.literal("sgvulkanite")
                              .then(
                                 CommandOut.argument("source", var0)
                                    .suggests(suggest(CeBZoWXXxt::mAwXpOvfmr))
                                    .executes(var0x -> startImport((CommandOut)var0x.getSource(), var1 -> CeBZoWXXxt.mWyqIljHXc(var1, arg(var0x, "source"))))
                              )
                        ))
                     .then(
                        ((LiteralArgumentBuilder)CommandOut.literal("dh")
                              .executes(var0x -> startImport((CommandOut)var0x.getSource(), var0xx -> CeBZoWXXxt.dh(var0xx, null))))
                           .then(
                              CommandOut.argument("source", var0)
                                 .suggests(suggest(CeBZoWXXxt::mHxsZNSJln))
                                 .executes(var0x -> startImport((CommandOut)var0x.getSource(), var1 -> CeBZoWXXxt.dh(var1, arg(var0x, "source"))))
                           )
                     ))
                  .then(
                     CommandOut.literal("bobby")
                        .then(
                           CommandOut.argument("server", var0)
                              .suggests(suggest(CeBZoWXXxt::mbipCcETFA))
                              .executes(var0x -> startImport((CommandOut)var0x.getSource(), var1 -> CeBZoWXXxt.bobby(var1, arg(var0x, "server"))))
                        )
                  ))
               .then(
                  CommandOut.literal("path")
                     .then(
                        CommandOut.argument("path", StringArgumentType.greedyString())
                           .suggests(suggest(SGVulkanite::zipsNearby))
                           .executes(var0x -> startImport((CommandOut)var0x.getSource(), var1 -> CeBZoWXXxt.path(var1, pathArg(arg(var0x, "path")))))
                     )
               ))
            .then(CommandOut.literal("status").executes(var0x -> {
               CAAbNRWDTB var1 = session;
               ((CommandOut)var0x.getSource()).sendFeedback(Component.literal(var1 == null ? "SGVulkanite: No world" : var1.importStatus()));
               return 1;
            })))
         .then(CommandOut.literal("cancel").executes(var0x -> {
            CAAbNRWDTB var1 = session;
            ((CommandOut)var0x.getSource()).sendFeedback(Component.literal(var1 == null ? "SGVulkanite: No world" : var1.cancelImport()));
            return 1;
         }));
   }

   private static String arg(CommandContext<?> var0, String var1) {
      return StringArgumentType.getString(var0, var1);
   }

   private static SuggestionProvider<CommandOut> suggest(Function<Minecraft, List<String>> var0) {
      return (var1, var2) -> SharedSuggestionProvider.suggest(((List)var0.apply(Minecraft.getInstance())).stream().map(CeBZoWXXxt::mETzLBCWEz), var2);
   }

   private static int importReply(CommandOut var0, Function<CAAbNRWDTB, Component> var1) {
      CAAbNRWDTB var2 = session;
      var0.sendFeedback((Component)(var2 == null ? Component.literal("SGVulkanite: No world") : (Component)var1.apply(var2)));
      return 1;
   }

   private static int startImport(CommandOut var0, CAAbNRWDTB.NDibymkdPA var1) {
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
      return var2.isAbsolute() ? var2 : Minecraft.getInstance().gameDirectory.toPath().resolve(var2);
   }

   private static List<String> zipsNearby(Minecraft var0) {
      ArrayList var1 = new ArrayList();
      Path var2 = Path.of(System.getProperty("user.home"));

      for (Path var6 : new Path[]{var2.resolve("Downloads"), var2.resolve("Desktop"), var0.gameDirectory.toPath()}) {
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
      CAAbNRWDTB var2 = session;
      if (var2 == null) {
         var0.sendFeedback(Component.literal("SGVulkanite: No world"));
         return 0;
      } else {
         var2.startPerf(var1);
         var0.sendFeedback(Component.literal("SGVulkanite: Recording " + var1 + " s, play normally. The report goes into latest.log."));
         return 1;
      }
   }

   private static int togglePerfLive(CommandOut var0) {
      CAAbNRWDTB var1 = session;
      if (var1 == null) {
         var0.sendFeedback(Component.literal("SGVulkanite: No world"));
         return 0;
      }

      if (var1.stopPerf()) {
         var0.sendFeedback(Component.literal("SGVulkanite: Performance report stopped."));
      } else {
         var1.startPerf(0, false);
         var0.sendFeedback(Component.literal("SGVulkanite: Performance report every second into latest.log, /sgvulkanite perf live again stops it."));
      }

      return 1;
   }

   private static int startPerfAb(CommandOut var0) {
      CAAbNRWDTB var1 = session;
      if (var1 == null) {
         var0.sendFeedback(Component.literal("SGVulkanite: No world"));
         return 0;
      } else {
         var1.startPerf(6, true);
         var0.sendFeedback(Component.literal("SGVulkanite: A/B recording, " + 7 * CeyEwvjmkl.ab().size() + " s. Do not move. The report goes into latest.log."));
         return 1;
      }
   }

   public static @Nullable CAAbNRWDTB session() {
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
         long var2 = ChunkPos.pack(var0, var1);
         long var4 = chunkShown.get(var2);
         if (var4 == Long.MIN_VALUE) {
            var4 = Util.getMillis();
            chunkShown.put(var2, var4);
            newlyShown.add(var2);
         }

         return var4;
      } else {
         return Long.MIN_VALUE;
      }
   }

   public static boolean chunkComplete(int var0, int var1) {
      return !gating || NO_GATE || session == null || !config.enabled || completeChunks.contains(ChunkPos.pack(var0, var1));
   }

   public static void setDrawnForFaces(LongOpenHashSet var0) {
      drawnForFaces = var0;
   }

   public static boolean vanillaSkipsChunk(int var0, int var1) {
      if (lodsCoverChunk(var0, var1)) {
         return true;
      }

      LongOpenHashSet var2 = drawnForFaces;
      return session != null && config.enabled && var2 != null && !var2.contains(ChunkPos.pack(var0, var1));
   }

   public static void setCompleteChunks(LongSet var0) {
      completeChunks.clear();
      completeChunks.addAll(var0);
      gating = true;
   }

   public static boolean leavingChunk(int var0, int var1) {
      if (!FADE_OUT) {
         return false;
      }

      long var2 = ChunkPos.pack(var0, var1);
      long var4 = Util.getMillis();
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

      long var2 = ChunkPos.pack(var0, var1);
      synchronized (leaving) {
         boolean var5 = leaving.remove(var2) != leaving.defaultReturnValue();
         leavingCount = leaving.size();
         if (!var5) {
            return false;
         }
      }

      long var8 = Util.getMillis();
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
      long var2 = ChunkPos.pack(var0, var1);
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
         LOGGER.warn("SGVK D0081 {} {}", var0, var1);
      }
   }

   public static boolean lodsCoverChunk(int var0, int var1) {
      if (session != null && config.enabled) {
         ClientLevel var2 = Minecraft.getInstance().level;
         return var2 != null && !var2.getChunkSource().hasChunk(var0, var1);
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

      ClientLevel var8 = Minecraft.getInstance().level;
      if (var8 == null) {
         return false;
      }

      ClientChunkCache var5 = var8.getChunkSource();

      for (int var9 = 1; var9 <= 2; var9++) {
         if (!var5.hasChunk(var0 + var9, var1) || !var5.hasChunk(var0 - var9, var1) || !var5.hasChunk(var0, var1 + var9) || !var5.hasChunk(var0, var1 - var9)) {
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
      var0.whenComplete((var0x, var1) -> Minecraft.getInstance().execute(() -> {
         reloading = false;
         rebuild();
      }));
   }

   private static int drawAnyway(CommandOut var0, boolean var1) {
      Minecraft var2 = Minecraft.getInstance();
      IntegratedServer var3 = Replay.local(var2);
      ServerLevel var4 = var3 != null && var2.level != null ? var3.getLevel(var2.level.dimension()) : null;
      if (var4 == null) {
         var0.sendError(Component.literal("SGVulkanite: Only available in singleplayer."));
         return 0;
      } else {
         double var5 = CnGVsaJpEC.measuredMillis(var4);
         if (var1 && var5 > 30.0) {
            var0.sendError(
               Component.literal(
                  String.format(
                     Locale.ROOT,
                     "SGVulkanite: %s takes %.0f ms a column, too slow for LODs. Real chunk generation shows its terrain instead: /sgvulkanite realgen",
                     var4.getChunkSource().getGenerator().getClass().getSimpleName(),
                     var5
                  )
               )
            );
            return 0;
         } else {
            CzRShCTCjI.mAesmXMBPx(var4, var1);
            closeSession();
            var0.sendFeedback(
               Component.literal(
                  var1
                     ? "SGVulkanite now draws " + var4.dimension().identifier() + " anyway. Undo: /sgvulkanite drawanyway off"
                     : "SGVulkanite no longer draws " + var4.dimension().identifier() + " where it would stand aside."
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
         Component.literal(var1 ? "SGVulkanite: Real chunk generation is on. Undo: /sgvulkanite realgen off" : "SGVulkanite: Real chunk generation is off.")
      );
      return 1;
   }

   public static void tell(Component var0) {
      Minecraft var1 = Minecraft.getInstance();
      var1.execute(() -> {
         if (var1.player != null) {
            var1.player.sendSystemMessage(var0);
         }
      });
   }

   public static void tell(String var0) {
      Minecraft var1 = Minecraft.getInstance();
      var1.execute(() -> {
         if (var1.player != null) {
            var1.player.sendSystemMessage(Component.literal(var0));
         }
      });
   }

   private static String modVersion(String var0) {
      try {
         return Loader.IT.mod(var0).<String>map(Mod::version).orElse("");
      } catch (LinkageError | RuntimeException var2) {
         return "";
      }
   }

   private static void tick(Minecraft var0) {
      CAcFbatBWt.warmUp();
      CAcFbatBWt.precompileStep();
      CtBWPsvyVS.warmSpirv();
      if (openConfig && var0.gui.screen() == null) {
         openConfig = false;
         var0.gui.setScreen(ConfigScreens.create(null));
      }

      ClientLevel var1 = var0.level;
      if (ConfigValues.cavesHint && var0.player != null) {
         ConfigValues.cavesHint = false;
         var0.player.sendSystemMessage(Component.translatable("sgvulkanite.chat.deterministic_caves"));
      }

      if (!saidWwoo && var0.player != null && Loader.IT.isModLoaded("wwoo") && !config.realGeneration) {
         saidWwoo = true;
         var0.player.sendSystemMessage(Component.translatable("sgvulkanite.chat.wwoo"));
      }

      if (!saidStreams && var0.player != null && StreamsCompat.active && !config.caves) {
         saidStreams = true;
         var0.player.sendSystemMessage(Component.translatable("sgvulkanite.chat.streams"));
      }

      if (!saidCompat && var0.player != null && !CompatMixins.failures().isEmpty()) {
         saidCompat = true;

         for (String var3 : CompatMixins.failures()) {
            if (!var3.equals("irisvoxy") && !var3.equals("irisvoxy12")) {
               String var4 = Loader.IT.isModLoaded(var3) ? " " + modVersion(var3) : "";
               var0.player
                  .sendSystemMessage(
                     Component.literal("SGVulkanite: " + var3 + var4 + " is not supported yet, SGVulkanite runs without it. Details are in the log.")
                  );
            }
         }
      }

      BlockStateModelSet var7 = var1 == null ? null : var0.getModelManager().getBlockStateModelSet();
      CAAbNRWDTB var8 = session;
      boolean var9 = var8 != null && (var8.level() != var1 || var7 != modelSetSeen || !config.enabled);
      CAAbNRWDTB var5 = var9 && var1 != null && var7 == modelSetSeen && config.enabled && var1.dimension() != var8.dimension()
         ? sides.remove(var1.dimension())
         : null;
      if (var5 != null) {
         CAAbNRWDTB var6 = var8;
         session = var5;
         clearShown();
         if (sides.size() < 2) {
            var6.demote();
            sides.put(var6.dimension(), var6);
            sideAsked.put(var6.dimension(), new SGVulkanite.SideAsk(Util.getMillis(), 0, 0, var6.level()));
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

      if (var8 == null && var1 != null && config.enabled && var0.player != null && !(var0.gui.screen() instanceof LevelLoadingScreen)) {
         modelSetSeen = var7;
         CAAbNRWDTB var10 = CAAbNRWDTB.create(var0, var1, config);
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
      CAAbNRWDTB var2 = session;
      if (var2 != null && var2.level() == var0) {
         var2.chunkLeaving(var1);
      }
   }

   public static void touchChunk(ClientLevel var0, int var1, int var2) {
      CAAbNRWDTB var3 = session;
      if (var3 != null && var3.level() == var0) {
         var3.touchChunk(var1, var2);
      }
   }

   private static void closeSession() {
      CAAbNRWDTB var0 = session;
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
            ripLine(Component.literal("SGVulkanite: Let it Rip is off. Terrain past the set distance is gone."));
         }
      }
   }

   public static void setRipPaused(boolean var0) {
      if (letItRip && ripPaused != var0) {
         ripPaused = var0;
         ripLine(ripButtons(Component.literal(var0 ? "SGVulkanite: Let it Rip paused, the terrain so far stays. " : "SGVulkanite: Let it Rip resumed. "), var0));
      }
   }

   public static void ripNotice() {
      if (ripNoticePending && Minecraft.getInstance().player != null) {
         ripNoticePending = false;
         ripLine(ripButtons(Component.literal("SGVulkanite: Let it Rip is on. Terrain keeps generating outward until stopped. "), false));
      }
   }

   private static Component ripButtons(MutableComponent var0, boolean var1) {
      var0.append(ripButton("[Stop]", "/sgvulkanite rip off", "Turns Let it Rip off and removes the terrain past the set distance.", ChatFormatting.RED));
      var0.append(" ");
      return var0.append(
         var1
            ? ripButton("[Resume generation]", "/sgvulkanite rip resume", "Continues generating outward.", ChatFormatting.GREEN)
            : ripButton("[Pause generation]", "/sgvulkanite rip pause", "Stops generating outward and keeps the terrain so far.", ChatFormatting.YELLOW)
      );
   }

   private static Component ripButton(String var0, String var1, String var2, ChatFormatting var3) {
      return Component.literal(var0)
         .withStyle(var3x -> var3x.withColor(var3).withClickEvent(new RunCommand(var1)).withHoverEvent(new ShowText(Component.literal(var2))));
   }

   private static void ripLine(Component var0) {
      Minecraft var1 = Minecraft.getInstance();
      var1.execute(() -> {
         if (var1.player != null) {
            var1.player.sendSystemMessage(var0);
         }
      });
   }

   public static void setRadiusBlocks(float var0) {
      radiusBlocks = var0;
   }

   public static float farPlaneBlocks() {
      if (session == null) {
         return 0.0F;
      } else {
         return ShaderPacks.inUse() ? packFar() * 1.25F : radiusBlocks * 1.5F + 4096.0F;
      }
   }

   public static float packFar() {
      return session == null ? 0.0F : Math.min(radiusBlocks, PACK_FAR);
   }

   public static void setFog(FogData var0) {
      boolean var1 = var0.color.w >= 0.999F;
      fogSpherical = var1 && var0.environmentalEnd > 0.0F ? var0.environmentalEnd : Double.MAX_VALUE;
      fogCylindrical = var1 && var0.renderDistanceEnd > 0.0F ? var0.renderDistanceEnd : Double.MAX_VALUE;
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

   public static boolean otherLevel() {
      CAAbNRWDTB var0 = session;
      ClientLevel var1 = Minecraft.getInstance().level;
      return var0 != null && var1 != null && var0.dimension() != var1.dimension() || viewDepth > 1;
   }

   public static boolean otherDimension() {
      CAAbNRWDTB var0 = session;
      ClientLevel var1 = Minecraft.getInstance().level;
      return var0 != null && var1 != null && var0.dimension() != var1.dimension();
   }

   public static boolean viewOfSameLevel() {
      CAAbNRWDTB var0 = session;
      ClientLevel var1 = Minecraft.getInstance().level;
      return (viewDepth > 1 || var0 != null && var1 != null && var0.dimension() != var1.dimension())
         && var0 != null
         && var1 != null
         && CAAbNRWDTB.PORTAL_VIEWS
         && config.enabled
         && viewSplit
         && (var0.dimension() == var1.dimension() || var1 != var0.level());
   }

   public static boolean sidesOn() {
      return session != null && CAAbNRWDTB.PORTAL_VIEWS && config.enabled;
   }

   public static void drawLodView(LevelRenderState var0, GpuBufferSlice var1) {
      CAAbNRWDTB var2 = session;
      if (var2 != null && viewDraw) {
         ClientLevel var3 = Minecraft.getInstance().level;
         if (var3 != null && var3 != var2.level()) {
            CameraRenderState var4 = var0.cameraRenderState;
            sideAsked.put(var3.dimension(), new SGVulkanite.SideAsk(Util.getMillis(), Mth.floor(var4.pos.x) >> 4, Mth.floor(var4.pos.z) >> 4, var3));
            CAAbNRWDTB var5 = sides.get(var3.dimension());
            if (var5 != null) {
               var5.rebind(var3);
               var5.renderView(var0, var1);
            }
         } else {
            var2.renderView(var0, var1);
         }
      }
   }

   public static Collection<CAAbNRWDTB> sideSessions() {
      return sides.values();
   }

   private static void tickSides(Minecraft var0) {
      CAAbNRWDTB var1 = session;
      long var2 = Util.getMillis();
      Iterator var4 = sides.entrySet().iterator();

      while (var4.hasNext()) {
         Entry var5 = (Entry)var4.next();
         SGVulkanite.SideAsk var6 = sideAsked.get(var5.getKey());
         if (var1 == null || !sidesOn() || var5.getKey() == var1.dimension() || var6 == null || var2 - var6.at() > 60000L) {
            LOGGER.info("SGVK D0082 {}", ((ResourceKey)var5.getKey()).identifier());
            var4.remove();
            ((CAAbNRWDTB)var5.getValue()).close();
         }
      }

      sideAsked.values().removeIf(var2x -> var2 - var2x.at() > 60000L);
      if (var1 != null && sidesOn() && var0.player != null) {
         for (Entry var9 : sideAsked.entrySet()) {
            ClientLevel var10 = ((SGVulkanite.SideAsk)var9.getValue()).level();
            if (sides.size() < 2 && !sides.containsKey(var9.getKey()) && var9.getKey() != var1.dimension()) {
               CAAbNRWDTB var7 = CAAbNRWDTB.createSide(var0, var10, config);
               sides.put((ResourceKey<Level>)var9.getKey(), var7);
               var7.loadedAround(((SGVulkanite.SideAsk)var9.getValue()).chunkX(), ((SGVulkanite.SideAsk)var9.getValue()).chunkZ());
            }
         }
      } else {
         sideAsked.clear();
      }
   }

   private static void closeSides() {
      for (CAAbNRWDTB var1 : sides.values()) {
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

   public static boolean drawsLods() {
      return session != null && !CAAbNRWDTB.paused && CAAbNRWDTB.drawing;
   }

   public static void drawLods(LevelRenderState var0, GpuBufferSlice var1) {
      CAAbNRWDTB var2 = session;
      if (var2 != null) {
         CJGeaUVVPo.mwCqIPDyVj("lods start, minecrafts work since the last frame");
         var2.render(var0, var1);

         for (CAAbNRWDTB var4 : sides.values()) {
            var4.releaseViews();
         }

         CJGeaUVVPo.mwCqIPDyVj("lods rendered");
         CJGeaUVVPo.mwCqIPDyVj("back to minecraft");
      }
   }

   public static void drawLodWaterInto(RenderPass var0) {
      CAAbNRWDTB var1 = session;
      if (var1 != null && !otherLevel()) {
         var1.renderPackWaterInto(var0);
      } else if (viewOfSameLevel()) {
         CAAbNRWDTB var2 = viewSession();
         if (var2 != null) {
            var2.renderViewPackWaterInto(var0);
         }
      }
   }

   private static @Nullable CAAbNRWDTB viewSession() {
      CAAbNRWDTB var0 = session;
      ClientLevel var1 = Minecraft.getInstance().level;
      if (var0 != null && var1 != null) {
         return var1 == var0.level() ? var0 : sides.get(var1.dimension());
      } else {
         return null;
      }
   }

   public static void drawLodWater() {
      CAAbNRWDTB var0 = session;
      if (var0 != null) {
         var0.renderPackWater();
      }
   }

   static {
      chunkShown.defaultReturnValue(Long.MIN_VALUE);
      leaving.defaultReturnValue(Long.MIN_VALUE);
   }

   private record SideAsk(long at, int chunkX, int chunkZ, ClientLevel level) {
   }
}
