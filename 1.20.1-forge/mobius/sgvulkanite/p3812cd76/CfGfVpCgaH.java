package mobius.sgvulkanite.p3812cd76;

import com.mojang.datafixers.util.Either;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import java.util.stream.Stream;
import mobius.seedgen.core.platform.Loader;
import mobius.seedgen.pc67daf3f.CcMwtYbVZc;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.mixin.ChunkHolderInvoker;
import mobius.sgvulkanite.mixin.ChunkMapAccessor;
import mobius.sgvulkanite.mixin.ChunkTaskSorterAccessor;
import mobius.sgvulkanite.mixin.ServerChunkCacheInvoker;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.net.wire.CustomPacketPayload;
import mobius.sgvulkanite.net.wire.StreamCodec;
import mobius.sgvulkanite.p0be83a4f.CGufiIhaVt;
import mobius.sgvulkanite.paper.PaperFeatureOrder;
import mobius.sgvulkanite.platform.Events;
import mobius.sgvulkanite.platform.Net;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ChunkLevel;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.FullChunkStatus;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ThreadedLevelLightEngine;
import net.minecraft.server.level.TicketType;
import net.minecraft.server.level.ChunkHolder.ChunkLoadingFailure;
import net.minecraft.util.thread.BlockableEventLoop;
import net.minecraft.util.thread.ProcessorHandle;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.minecraft.world.level.storage.LevelResource;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CfGfVpCgaH {
   private static final Logger fDlvfaljwh = LoggerFactory.getLogger("SGVulkanite");
   private static volatile boolean fvaUJkppHq;
   private static volatile boolean fkivKjcXVv;
   public static final boolean foBApqzqxj = !"false".equals(System.getProperty("sgvulkanite.featuregate"));
   private static final boolean fdTgBHGTJl = Boolean.getBoolean("sgvulkanite.featureorder");
   public static volatile BooleanSupplier fVhYfgKZVT = () -> false;
   private static final TicketType<ChunkPos> fpNtCftyyR = TicketType.m_9462_("sgvulkanite_feature_order", Comparator.comparingLong(ChunkPos::m_45588_));
   private static final int fvJOsXLrEP = ChunkLevel.m_287154_(FullChunkStatus.FULL) - ChunkLevel.m_287141_(ChunkStatus.f_62322_);
   private static final ThreadLocal<boolean[]> famKPluGWJ = ThreadLocal.withInitial(() -> new boolean[1]);
   public static final AtomicLong fazorLyOXf = new AtomicLong();
   public static final AtomicLong fgIgNqTcVx = new AtomicLong();
   public static final AtomicLong fpAsNuQNCI = new AtomicLong();
   public static final AtomicLong ffztumhhAF = new AtomicLong();
   public static final AtomicLong fboCQGGAND = new AtomicLong();
   public static final AtomicLong fuSdOIEwUe = new AtomicLong();
   public static final boolean fEivQGmDTC = !"false".equals(System.getProperty("sgvulkanite.orderlight"));
   private static final ThreadLocal<boolean[]> fuLkOtuQgU = ThreadLocal.withInitial(() -> new boolean[1]);
   public static final Set<Long> fmtpsjUclU = ConcurrentHashMap.newKeySet();
   private static final Map<MinecraftServer, CfGfVpCgaH.NVlRSryjYh> fwFnlhvfkb = new ConcurrentHashMap<>();
   private static volatile @Nullable MinecraftServer local;
   private static volatile CfGfVpCgaH.@Nullable NhhNQWfEQz remote;
   public static final boolean fRCtdlZVto = Loader.IT.mods().stream().anyMatch(var0 -> var0.id().startsWith("c2me"));
   private static volatile boolean fGUGXSnTPM;
   private static final int fHaDZkUHqh = 2048;
   private static int fwOVOnUZeY;

   public static boolean mmNPUmJzDg() {
      return fEivQGmDTC && fuLkOtuQgU.get()[0];
   }

   public static void mEEmbVHSdR() {
      fuLkOtuQgU.get()[0] = false;
   }

   private CfGfVpCgaH() {
   }

   public static CfGfVpCgaH.@Nullable NVlRSryjYh state(MinecraftServer var0) {
      return Multiplayer.hidden(var0) ? null : fwFnlhvfkb.computeIfAbsent(var0, CfGfVpCgaH::mzThjcqpjq);
   }

   public static boolean mDMyTYJhwD(ServerLevel var0, int var1, int var2) {
      CfGfVpCgaH.NVlRSryjYh var3 = state(var0.m_7654_());
      if (var3 == null) {
         return false;
      }

      CfGfVpCgaH.NtTTbKjvZQ var4 = var3.mBuRrOtNwW(var0.m_46472_());
      return var4.mVPCuWSMuT(var1, var2) || var4.mamFPaXgAz(var1, var2);
   }

   public static boolean enabled(MinecraftServer var0) {
      CfGfVpCgaH.NVlRSryjYh var1 = state(var0);
      return var1 != null && var1.enabled;
   }

   public static @Nullable CompletableFuture<Either<ChunkAccess, ChunkLoadingFailure>> gate(
      Executor var0,
      ServerLevel var1,
      ChunkGenerator var2,
      StructureTemplateManager var3,
      ThreadedLevelLightEngine var4,
      Function<ChunkAccess, CompletableFuture<Either<ChunkAccess, ChunkLoadingFailure>>> var5,
      List<ChunkAccess> var6
   ) {
      if (!famKPluGWJ.get()[0] && !CGufiIhaVt.mkWbjqCMTC()) {
         fuSdOIEwUe.incrementAndGet();
         CfGfVpCgaH.NVlRSryjYh var7 = state(var1.m_7654_());
         if (var7 == null) {
            return null;
         }

         ChunkAccess var8 = (ChunkAccess)var6.get(var6.size() / 2);
         ChunkPos var9 = var8.m_7697_();
         if (var7.enabled && foBApqzqxj) {
            List var10 = mekHlMmciH(var6, var9);
            CfGfVpCgaH.NtTTbKjvZQ var11 = var7.mBuRrOtNwW(var1.m_46472_());
            if (var10.isEmpty()) {
               fazorLyOXf.incrementAndGet();
               var11.mogqXhRHdB(var9.f_45578_, var9.f_45579_, true);
               fuLkOtuQgU.get()[0] = true;
               return null;
            }

            if (fRCtdlZVto || fvaUJkppHq) {
               var10.removeIf(
                  var1x -> var11.mVPCuWSMuT(ChunkPos.m_45592_(var1x), ChunkPos.m_45602_(var1x))
                     || var11.mamFPaXgAz(ChunkPos.m_45592_(var1x), ChunkPos.m_45602_(var1x))
               );
               if (var10.isEmpty()) {
                  fazorLyOXf.incrementAndGet();
                  var11.mogqXhRHdB(var9.f_45578_, var9.f_45579_, true);
                  fuLkOtuQgU.get()[0] = true;
                  return null;
               }
            }

            if (!fRCtdlZVto && !fvaUJkppHq) {
               fgIgNqTcVx.incrementAndGet();
               ChunkMap var12 = var1.m_7726_().f_8325_;
               CompletableFuture var13 = new CompletableFuture();
               CompletableFuture var14 = new CompletableFuture();
               ((ChunkMapAccessor)var12).sgvulkanite$mainThread().execute(() -> mLgcEkEWHg(var1, var7, var9, var10, var13, var14));
               var14.whenComplete((var13x, var14x) -> {
                  Runnable var15 = () -> {
                     boolean var15x = var14x == null && var13x;

                     try {
                        boolean[] var17 = famKPluGWJ.get();
                        var17[0] = true;
                        fuLkOtuQgU.get()[0] = var15x;

                        CompletableFuture var16x;
                        try {
                           var16x = ChunkStatus.f_62322_.m_280308_(var0, var1, var2, var3, var4, var5, var6);
                        } finally {
                           var17[0] = false;
                           fuLkOtuQgU.get()[0] = false;
                        }

                        if (!var15x) {
                           fpAsNuQNCI.incrementAndGet();
                        }

                        var11.mogqXhRHdB(var9.f_45578_, var9.f_45579_, var15x);
                        var16x.whenComplete((var1xxx, var2xxx) -> {
                           if (var2xxx != null) {
                              var13.completeExceptionally(var2xxx);
                           } else {
                              var13.complete(var1xxx);
                           }
                        });
                     } catch (Throwable var27) {
                        var13.completeExceptionally(var27);
                     } finally {
                        ((ChunkMapAccessor)var12).sgvulkanite$mainThread().execute(() -> mYbWDabSpu(var1, var7, var10));
                     }
                  };
                  ProcessorHandle var16 = worldgen(var12);
                  if (var16 != null) {
                     var16.m_6937_(var15);
                  } else {
                     var15.run();
                  }
               });
               return var13;
            }

            if (!fGUGXSnTPM) {
               fGUGXSnTPM = true;
               fDlvfaljwh.warn("SGVK D0125 {}", fvaUJkppHq ? "the chunk system" : "c2me");
            }

            fpAsNuQNCI.incrementAndGet();
            var11.mogqXhRHdB(var9.f_45578_, var9.f_45579_, false);
            return null;
         } else {
            if (var7.everOn) {
               var7.mBuRrOtNwW(var1.m_46472_()).mogqXhRHdB(var9.f_45578_, var9.f_45579_, false);
               fboCQGGAND.incrementAndGet();
            }

            return null;
         }
      } else {
         return null;
      }
   }

   private static List<Long> mekHlMmciH(List<ChunkAccess> var0, ChunkPos var1) {
      int var2 = (int)Math.round(Math.sqrt(var0.size()));
      int var3 = var2 / 2;
      ArrayList var4 = new ArrayList();

      for (int[] var8 : CcMwtYbVZc.mDBTzOGBsS(var1.f_45578_, var1.f_45579_)) {
         ChunkStatus var9 = null;
         if (Math.abs(var8[0]) <= var3 && Math.abs(var8[1]) <= var3) {
            ChunkAccess var10 = (ChunkAccess)var0.get((var8[1] + var3) * var2 + var8[0] + var3);
            var9 = var10 == null ? null : var10.m_6415_();
         }

         if (var9 == null || !var9.m_62427_(ChunkStatus.f_62322_)) {
            var4.add(ChunkPos.m_45589_(var1.f_45578_ + var8[0], var1.f_45579_ + var8[1]));
         }
      }

      return var4;
   }

   public static @Nullable CompletableFuture<Runnable> before(ServerLevel var0, ChunkStatus var1, List<ChunkAccess> var2) {
      return before(var0, var1, var2, 0);
   }

   private static @Nullable CompletableFuture<Runnable> before(ServerLevel var0, ChunkStatus var1, List<ChunkAccess> var2, int var3) {
      if (var1 == ChunkStatus.f_62322_ && foBApqzqxj && !famKPluGWJ.get()[0] && !var2.isEmpty()) {
         CfGfVpCgaH.NVlRSryjYh var4 = state(var0.m_7654_());
         if (var4 != null && var4.enabled) {
            ChunkPos var5 = ((ChunkAccess)var2.get(var2.size() / 2)).m_7697_();
            List var6 = mekHlMmciH(var2, var5);
            if (var6.isEmpty()) {
               return null;
            }

            fgIgNqTcVx.incrementAndGet();
            BlockableEventLoop var7 = ((ChunkMapAccessor)var0.m_7726_().f_8325_).sgvulkanite$mainThread();
            CompletableFuture var8 = new CompletableFuture();
            CompletableFuture var9 = new CompletableFuture();
            var7.execute(() -> mLgcEkEWHg(var0, var4, var5, var6, var8, var9));
            Runnable var10 = () -> {
               var8.complete(null);
               var7.execute(() -> mYbWDabSpu(var0, var4, var6));
            };
            return var9.<Boolean>handle((var0x, var1x) -> var1x == null && var0x).thenCompose(var5x -> {
               if (!var5x && var3 < 3) {
                  var10.run();
                  CompletableFuture var6x = before(var0, var1, var2, var3 + 1);
                  return var6x != null ? var6x : CompletableFuture.completedFuture(() -> {});
               } else {
                  return CompletableFuture.completedFuture(var10);
               }
            });
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static @Nullable ProcessorHandle<Runnable> worldgen(ChunkMap var0) {
      try {
         for (ProcessorHandle var2 : ((ChunkTaskSorterAccessor)((ChunkMapAccessor)var0).sgvulkanite$sorter()).sgvulkanite$queues().keySet()) {
            if ("worldgen".equals(var2.m_7326_())) {
               return var2;
            }
         }
      } catch (RuntimeException var3) {
      }

      return null;
   }

   private static void mLgcEkEWHg(
      ServerLevel var0, CfGfVpCgaH.NVlRSryjYh var1, ChunkPos var2, List<Long> var3, CompletableFuture<?> var4, CompletableFuture<Boolean> var5
   ) {
      ArrayList var6 = new ArrayList(var3.size());

      try {
         Long2ObjectLinkedOpenHashMap var7 = ((ChunkMapAccessor)var0.m_7726_().f_8325_).sgvulkanite$visible();
         CompletableFuture var8 = var4.handle((var0x, var1x) -> null);

         for (int var9 = -1; var9 <= 1; var9++) {
            for (int var10 = -1; var10 <= 1; var10++) {
               ChunkHolder var11 = (ChunkHolder)var7.get(ChunkPos.m_45589_(var2.f_45578_ + var9, var2.f_45579_ + var10));
               if (var11 != null) {
                  ((ChunkHolderInvoker)var11).sgvulkanite$holdFor("sgvulkanite feature order " + var2, var8);
               }
            }
         }

         for (long var15 : var3) {
            ChunkPos var12 = new ChunkPos(var15);
            if (var1.fofxPTslQV.addTo(var15, 1) == 0) {
               var0.m_7726_().m_8387_(fpNtCftyyR, var12, fvJOsXLrEP, var12);
            }

            ffztumhhAF.incrementAndGet();
            fmtpsjUclU.add(var15);
            var6.add(
               ((ServerChunkCacheInvoker)var0.m_7726_())
                  .sgvulkanite$chunkFuture(var12.f_45578_, var12.f_45579_, ChunkStatus.f_62322_, true)
                  .handle((var0x, var1x) -> var1x == null && var0x.left().isPresent())
            );
         }
      } catch (RuntimeException var13) {
         fDlvfaljwh.warn("SGVK D0126 {}", var13.toString());
         var6.add(CompletableFuture.completedFuture(false));
      }

      CompletableFuture.allOf(var6.toArray(CompletableFuture[]::new)).thenRun(() -> var5.complete(var6.stream().allMatch(CompletableFuture::join)));
   }

   private static void mYbWDabSpu(ServerLevel var0, CfGfVpCgaH.NVlRSryjYh var1, List<Long> var2) {
      for (long var4 : var2) {
         int var6 = var1.fofxPTslQV.addTo(var4, -1);
         if (var6 <= 1) {
            var1.fofxPTslQV.remove(var4);
            ChunkPos var7 = new ChunkPos(var4);
            var0.m_7726_().m_8438_(fpNtCftyyR, var7, fvJOsXLrEP, var7);
         }
      }
   }

   public static void mWkFzDlGgK(MinecraftServer var0, boolean var1) {
      if (!fkivKjcXVv) {
         CfGfVpCgaH.NVlRSryjYh var2 = state(var0);
         if (var2 != null && var2.enabled != var1) {
            var2.enabled = var1;
            var2.fbiwOoknXA = true;
            if (var1) {
               var2.everOn = true;

               for (ServerLevel var4 : var0.m_129785_()) {
                  CfGfVpCgaH.NtTTbKjvZQ var5 = var2.mBuRrOtNwW(var4.m_46472_());

                  for (ChunkHolder var8 : fvaUJkppHq
                     ? PaperFeatureOrder.holders(var4)
                     : ((ChunkMapAccessor)var4.m_7726_().f_8325_).sgvulkanite$visible().values()) {
                     ChunkStatus var9 = var8.m_140088_();
                     ChunkPos var10 = var8.m_140092_();
                     if (var9 != null && var9.m_62427_(ChunkStatus.f_62322_) && !var5.mVPCuWSMuT(var10.f_45578_, var10.f_45579_)) {
                        var5.mogqXhRHdB(var10.f_45578_, var10.f_45579_, false);
                     }
                  }

                  mJmiCJqbHo(var0, var4.m_46472_(), var5);
               }
            }

            fDlvfaljwh.info("SGVK D0127 {}", var1 ? "on" : "off");
            save(var0);

            for (ServerPlayer var12 : var0.m_6846_().m_11314_()) {
               mjkGLgmrKp(var12);
            }
         }
      }
   }

   private static void mJmiCJqbHo(MinecraftServer var0, ResourceKey<Level> var1, CfGfVpCgaH.NtTTbKjvZQ var2) {
      Path var3 = DimensionType.m_196975_(var1, var0.m_129843_(LevelResource.f_78182_)).resolve("region");
      if (Files.isDirectory(var3)) {
         int var4 = 0;

         try (Stream var5 = Files.list(var3)) {
            Iterator var6 = (var5::iterator).iterator();

            label93:
            while (true) {
               Path var7;
               int var10;
               int var11;
               while (true) {
                  if (!var6.hasNext()) {
                     break label93;
                  }

                  var7 = (Path)var6.next();
                  String var8 = var7.getFileName().toString();
                  String[] var9 = var8.split("\\.");
                  if (var9.length == 4 && var9[0].equals("r") && var9[3].equals("mca")) {
                     try {
                        var10 = Integer.parseInt(var9[1]);
                        var11 = Integer.parseInt(var9[2]);
                        break;
                     } catch (NumberFormatException var19) {
                     }
                  }
               }

               long[] var12 = new long[16];

               try (InputStream var13 = Files.newInputStream(var7)) {
                  byte[] var14 = var13.readNBytes(4096);

                  for (byte var15 = 0; var15 + 3 < var14.length && var15 < 4096; var15 += 4) {
                     if ((var14[var15] | var14[var15 + 1] | var14[var15 + 2] | var14[var15 + 3]) != 0) {
                        int var16 = var15 >> 2;
                        var12[var16 >> 6] = var12[var16 >> 6] | 1L << (var16 & 63);
                     }
                  }
               }

               var2.mdAVrRHDyy(ChunkPos.m_45589_(var10, var11), var12);
               var4++;
            }
         } catch (IOException var22) {
            fDlvfaljwh.warn("SGVulkanite: Fixed feature order could not read the region files of {}: {}", var1.m_135782_(), var22.toString());
         }

         fDlvfaljwh.info("SGVK D0128 {} {}", var4, var1.m_135782_());
      }
   }

   private static CfGfVpCgaH.NVlRSryjYh mzThjcqpjq(MinecraftServer var0) {
      Path var1 = var0.m_129843_(LevelResource.f_78182_).resolve("sgvulkanite").resolve("feature_order");
      CfGfVpCgaH.NVlRSryjYh var2 = new CfGfVpCgaH.NVlRSryjYh(var1);
      Path var3 = var1.resolve("option.txt");

      try {
         if (Files.exists(var3)) {
            for (String var5 : Files.readAllLines(var3)) {
               String[] var6 = var5.split("=", 2);
               if (var6.length == 2 && var6[0].strip().equals("enabled")) {
                  var2.enabled = Boolean.parseBoolean(var6[1].strip());
               } else if (var6.length == 2 && var6[0].strip().equals("everOn")) {
                  var2.everOn = Boolean.parseBoolean(var6[1].strip());
               }
            }
         } else if (fdTgBHGTJl || !var0.m_6982_() && fVhYfgKZVT.getAsBoolean()) {
            var2.enabled = true;
            var2.everOn = true;
            var2.fbiwOoknXA = true;
         }

         if (Files.isDirectory(var1)) {
            try (Stream var22 = Files.list(var1)) {
               for (Path var24 : var22::iterator) {
                  String var7 = var24.getFileName().toString();
                  if (var7.endsWith(".marks")) {
                     try (DataInputStream var8 = new DataInputStream(new BufferedInputStream(Files.newInputStream(var24)))) {
                        if (var8.readInt() == 1397179983 && var8.readInt() == 1) {
                           ResourceKey var9 = ResourceKey.m_135785_(Registries.f_256858_, new ResourceLocation(var8.readUTF()));
                           CfGfVpCgaH.NtTTbKjvZQ var10 = var2.mBuRrOtNwW(var9);
                           int var11 = var8.readInt();

                           for (int var12 = 0; var12 < var11; var12++) {
                              long var13 = var8.readLong();
                              long[] var15 = new long[32];

                              for (int var16 = 0; var16 < 32; var16++) {
                                 var15[var16] = var8.readLong();
                              }

                              var10.regions.put(var13, var15);
                           }
                        }
                     }
                  }
               }
            }
         }
      } catch (IOException | RuntimeException var21) {
         fDlvfaljwh.warn("SGVulkanite: Fixed feature order could not read {}: {}", var1, var21.toString());
      }

      return var2;
   }

   public static void save(MinecraftServer var0) {
      CfGfVpCgaH.NVlRSryjYh var1 = fwFnlhvfkb.get(var0);
      if (var1 != null && (var1.everOn || var1.fbiwOoknXA)) {
         try {
            Files.createDirectories(var1.folder);
            if (var1.fbiwOoknXA) {
               var1.fbiwOoknXA = false;
               Files.writeString(var1.folder.resolve("option.txt"), "enabled=" + var1.enabled + "\neverOn=" + var1.everOn + "\n");
            }

            for (Entry var3 : var1.fYAIfRKBjF.entrySet()) {
               CfGfVpCgaH.NtTTbKjvZQ var4 = (CfGfVpCgaH.NtTTbKjvZQ)var3.getValue();
               if (var4.fzUWaJdlqK) {
                  var4.fzUWaJdlqK = false;
                  String var5 = ((ResourceKey)var3.getKey()).m_135782_().toString();
                  Path var6 = var1.folder.resolve(var5.replaceAll("[^a-z0-9._-]", "_") + ".marks");
                  Path var7 = var1.folder.resolve(var6.getFileName() + ".tmp");

                  try (DataOutputStream var8 = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(var7)))) {
                     var8.writeInt(1397179983);
                     var8.writeInt(1);
                     var8.writeUTF(var5);
                     synchronized (var4) {
                        var8.writeInt(var4.regions.size());

                        for (Entry var11 : var4.regions.entrySet()) {
                           var8.writeLong((Long)var11.getKey());

                           for (long var15 : (long[])var11.getValue()) {
                              var8.writeLong(var15);
                           }
                        }
                     }
                  }

                  Files.move(var7, var6, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
               }
            }
         } catch (IOException var21) {
            fDlvfaljwh.warn("SGVulkanite: Fixed feature order could not write {}: {}", var1.folder, var21.toString());
         }
      }
   }

   public static void mjkGLgmrKp(ServerPlayer var0) {
      MinecraftServer var1 = var0.m_20194_();
      CfGfVpCgaH.NVlRSryjYh var2 = state(var1);
      if (var2 != null && Net.canSend(var0, CfGfVpCgaH.NuGaRnCzVe.TYPE)) {
         boolean var3 = true;

         for (Entry var5 : var2.fYAIfRKBjF.entrySet()) {
            ArrayList var6;
            synchronized ((CfGfVpCgaH.NtTTbKjvZQ)var5.getValue()) {
               var6 = new ArrayList<>(((CfGfVpCgaH.NtTTbKjvZQ)var5.getValue()).regions.keySet());
            }

            mhyCkYRYtf(var0, var2, (ResourceKey<Level>)var5.getKey(), (CfGfVpCgaH.NtTTbKjvZQ)var5.getValue(), var6, var3);
            var3 = false;
         }

         if (var3) {
            Net.send(var0, new CfGfVpCgaH.NuGaRnCzVe(var2.enabled, true, "", new long[0], new long[0]));
         }
      }
   }

   private static void mhyCkYRYtf(
      ServerPlayer var0, CfGfVpCgaH.NVlRSryjYh var1, ResourceKey<Level> var2, CfGfVpCgaH.NtTTbKjvZQ var3, List<Long> var4, boolean var5
   ) {
      for (short var6 = 0; var6 < var4.size() || var6 == 0; var6 += 2048) {
         int var7 = Math.min(var4.size(), var6 + 2048);
         long[] var8 = new long[var7 - var6];
         long[] var9 = new long[(var7 - var6) * 16];
         synchronized (var3) {
            for (int var11 = var6; var11 < var7; var11++) {
               var8[var11 - var6] = (Long)var4.get(var11);
               long[] var12 = var3.regions.get(var4.get(var11));
               if (var12 != null) {
                  System.arraycopy(var12, 16, var9, (var11 - var6) * 16, 16);
               }
            }
         }

         Net.send(var0, new CfGfVpCgaH.NuGaRnCzVe(var1.enabled, var5 && var6 == 0, var2.m_135782_().toString(), var8, var9));
         if (var4.isEmpty()) {
            break;
         }
      }
   }

   private static void mLtKJuoNSL(MinecraftServer var0) {
      if (++fwOVOnUZeY % 100 == 0) {
         CfGfVpCgaH.NVlRSryjYh var1 = fwFnlhvfkb.get(var0);
         if (var1 != null) {
            List var2 = var0.m_6846_().m_11314_().stream().filter(var0x -> Net.canSend(var0x, CfGfVpCgaH.NuGaRnCzVe.TYPE)).toList();

            for (Entry var4 : var1.fYAIfRKBjF.entrySet()) {
               CfGfVpCgaH.NtTTbKjvZQ var5 = (CfGfVpCgaH.NtTTbKjvZQ)var4.getValue();
               if (!var5.fJPngsJLHp.isEmpty()) {
                  ArrayList var6 = new ArrayList<>(var5.fJPngsJLHp);
                  var5.fJPngsJLHp.removeAll(var6);

                  for (ServerPlayer var8 : var2) {
                     mhyCkYRYtf(var8, var1, (ResourceKey<Level>)var4.getKey(), var5, var6, false);
                  }
               }
            }

            if (fwOVOnUZeY % 6000 == 0) {
               save(var0);
            }
         }
      }
   }

   public static void mZSiifOiLt(CfGfVpCgaH.NuGaRnCzVe var0) {
      CfGfVpCgaH.NhhNQWfEQz var1 = remote;
      if (var1 == null || var0.reset()) {
         var1 = new CfGfVpCgaH.NhhNQWfEQz();
      }

      var1.enabled = var0.enabled();
      if (!var0.dimension().isEmpty()) {
         CfGfVpCgaH.NtTTbKjvZQ var2 = var1.fANpqMxczT.computeIfAbsent(var0.dimension(), var0x -> new CfGfVpCgaH.NtTTbKjvZQ());

         for (int var3 = 0; var3 < var0.keys().length; var3++) {
            long[] var4 = new long[16];
            System.arraycopy(var0.legacy(), var3 * 16, var4, 0, 16);
            var2.mdbwpnMImc(var0.keys()[var3], var4);
         }
      }

      boolean var5 = remote == null || remote.enabled != var1.enabled;
      remote = var1;
      if (var5 && SGVulkanite.session() != null) {
         SGVulkanite.rebuild();
      }
   }

   public static boolean mFcYuVjkdg() {
      CfGfVpCgaH.NhhNQWfEQz var0 = remote;
      return var0 != null && var0.enabled;
   }

   public static void mFNOgjowjs() {
      remote = null;
   }

   private static boolean mPLHcyuyYd(ResourceKey<Level> var0, int var1, int var2) {
      MinecraftServer var3 = local;
      if (var3 != null) {
         CfGfVpCgaH.NVlRSryjYh var6 = fwFnlhvfkb.get(var3);
         return var6 != null && var6.enabled && !var6.mBuRrOtNwW(var0).mamFPaXgAz(var1, var2);
      } else {
         CfGfVpCgaH.NhhNQWfEQz var4 = remote;
         if (var4 != null && var4.enabled) {
            CfGfVpCgaH.NtTTbKjvZQ var5 = var4.fANpqMxczT.get(var0.m_135782_().toString());
            return var5 == null || !var5.mamFPaXgAz(var1, var2);
         } else {
            return false;
         }
      }
   }

   public static String status(MinecraftServer var0) {
      CfGfVpCgaH.NVlRSryjYh var1 = state(var0);
      if (var1 == null) {
         return "fixed feature order: not here";
      }

      StringBuilder var2 = new StringBuilder(
         "fixed feature order "
            + (var1.enabled ? "on" : "off")
            + ": "
            + fazorLyOXf.get()
            + " decorated right away, "
            + fgIgNqTcVx.get()
            + " waited ("
            + ffztumhhAF.get()
            + " asks, "
            + fmtpsjUclU.size()
            + " chunks asked), "
            + fpAsNuQNCI.get()
            + " could not wait, "
            + fboCQGGAND.get()
            + " w/o the order"
      );

      for (Entry var4 : var1.fYAIfRKBjF.entrySet()) {
         long[] var5 = ((CfGfVpCgaH.NtTTbKjvZQ)var4.getValue()).mXohwqRsep();
         var2.append("; ").append(((ResourceKey)var4.getKey()).m_135782_()).append(" ").append(var5[0]).append(" ordered, ").append(var5[1]).append(" legacy");
      }

      return var2.toString();
   }

   public static void init(boolean var0, boolean var1) {
      if ("paper".equals(Loader.IT.name())) {
         fvaUJkppHq = true;
         if (CfGfVpCgaH.class.getClassLoader().getResource("io/papermc/paper/chunk/system/scheduling/ChunkTaskScheduler.class") == null) {
            fkivKjcXVv = true;
            if (var1) {
               fDlvfaljwh.warn("SGVulkanite: Fixed feature order isnt on this server, only on Paper, stays off");
            }
         }
      }

      Net.toClient(CfGfVpCgaH.NuGaRnCzVe.TYPE, CfGfVpCgaH.NuGaRnCzVe.CODEC);
      CcMwtYbVZc.source = new CcMwtYbVZc.NGacNdClVJ() {
         @Override
         public boolean ordered(ResourceKey<Level> var1, int var2, int var3) {
            return CfGfVpCgaH.mPLHcyuyYd(var1, var2, var3);
         }

         @Override
         public boolean on(ResourceKey<Level> var1) {
            MinecraftServer var2 = CfGfVpCgaH.local;
            return var2 != null ? CfGfVpCgaH.enabled(var2) : CfGfVpCgaH.mFcYuVjkdg();
         }
      };
      Events.SERVER_STARTED.add(var2 -> {
         for (MinecraftServer var4 : List.copyOf(fwFnlhvfkb.keySet())) {
            if (var4 != var2 && !var4.m_130010_()) {
               save(var4);
               fwFnlhvfkb.remove(var4);
            }
         }

         if (!Multiplayer.hidden(var2)) {
            local = var2;
            if (var0) {
               mWkFzDlGgK(var2, var1);
            }
         }
      });
      Events.SERVER_STOPPING.add(var0x -> {
         save(var0x);
         if (local == var0x) {
            local = null;
         }
      });
      Events.SERVER_TICK_END.add(CfGfVpCgaH::mLtKJuoNSL);
      Events.PLAYER_JOIN.add(CfGfVpCgaH::mjkGLgmrKp);
   }

   public static final class NVlRSryjYh {
      final Path folder;
      volatile boolean enabled;
      volatile boolean everOn;
      final ConcurrentHashMap<ResourceKey<Level>, CfGfVpCgaH.NtTTbKjvZQ> fYAIfRKBjF = new ConcurrentHashMap<>();
      final Long2IntOpenHashMap fofxPTslQV = new Long2IntOpenHashMap();
      volatile boolean fbiwOoknXA;

      NVlRSryjYh(Path var1) {
         this.folder = var1;
      }

      public CfGfVpCgaH.NtTTbKjvZQ mBuRrOtNwW(ResourceKey<Level> var1) {
         return this.fYAIfRKBjF.computeIfAbsent(var1, var0 -> new CfGfVpCgaH.NtTTbKjvZQ());
      }

      public boolean enabled() {
         return this.enabled;
      }
   }

   private static final class NhhNQWfEQz {
      volatile boolean enabled;
      final ConcurrentHashMap<String, CfGfVpCgaH.NtTTbKjvZQ> fANpqMxczT = new ConcurrentHashMap<>();
   }

   public static final class NtTTbKjvZQ {
      final ConcurrentHashMap<Long, long[]> regions = new ConcurrentHashMap<>();
      final Set<Long> fJPngsJLHp = ConcurrentHashMap.newKeySet();
      volatile boolean fzUWaJdlqK;

      private static long region(int var0, int var1) {
         return ChunkPos.m_45589_(var0 >> 5, var1 >> 5);
      }

      private static int mCCzLmFlBq(int var0, int var1) {
         return var0 & 31 | (var1 & 31) << 5;
      }

      synchronized void mogqXhRHdB(int var1, int var2, boolean var3) {
         long var4 = region(var1, var2);
         long[] var6 = this.regions.computeIfAbsent(var4, var0 -> new long[32]);
         int var7 = mCCzLmFlBq(var1, var2);
         long var8 = 1L << (var7 & 63);
         int var10 = var7 >> 6;
         boolean var11 = (var6[16 + var10] & var8) != 0L;
         if (var3) {
            var6[var10] |= var8;
            var6[16 + var10] = var6[16 + var10] & ~var8;
         } else {
            var6[var10] &= ~var8;
            var6[16 + var10] = var6[16 + var10] | var8;
         }

         if (var11 == var3) {
            this.fJPngsJLHp.add(var4);
         }

         this.fzUWaJdlqK = true;
      }

      synchronized void mdAVrRHDyy(long var1, long[] var3) {
         long[] var4 = this.regions.computeIfAbsent(var1, var0 -> new long[32]);
         boolean var5 = false;

         for (int var6 = 0; var6 < 16; var6++) {
            long var7 = var3[var6] & ~var4[var6] & ~var4[16 + var6];
            if (var7 != 0L) {
               var4[16 + var6] = var4[16 + var6] | var7;
               var5 = true;
            }
         }

         if (var5) {
            this.fJPngsJLHp.add(var1);
            this.fzUWaJdlqK = true;
         }
      }

      public boolean mamFPaXgAz(int var1, int var2) {
         long[] var3 = this.regions.get(region(var1, var2));
         int var4 = mCCzLmFlBq(var1, var2);
         return var3 != null && (var3[16 + (var4 >> 6)] & 1L << (var4 & 63)) != 0L;
      }

      public boolean mVPCuWSMuT(int var1, int var2) {
         long[] var3 = this.regions.get(region(var1, var2));
         int var4 = mCCzLmFlBq(var1, var2);
         return var3 != null && (var3[var4 >> 6] & 1L << (var4 & 63)) != 0L;
      }

      synchronized void mdbwpnMImc(long var1, long[] var3) {
         long[] var4 = this.regions.computeIfAbsent(var1, var0 -> new long[32]);
         System.arraycopy(var3, 0, var4, 16, 16);
      }

      public synchronized long[] mXohwqRsep() {
         long var1 = 0L;
         long var3 = 0L;

         for (long[] var6 : this.regions.values()) {
            for (int var7 = 0; var7 < 16; var7++) {
               var1 += Long.bitCount(var6[var7]);
               var3 += Long.bitCount(var6[16 + var7]);
            }
         }

         return new long[]{var1, var3};
      }
   }

   public record NuGaRnCzVe(boolean enabled, boolean reset, String dimension, long[] keys, long[] legacy) implements CustomPacketPayload {
      public static final CustomPacketPayload.Type<CfGfVpCgaH.NuGaRnCzVe> TYPE = new CustomPacketPayload.Type<>(
         new ResourceLocation("sgvulkanite", "feature_order")
      );
      public static final StreamCodec<FriendlyByteBuf, CfGfVpCgaH.NuGaRnCzVe> CODEC = StreamCodec.of((var0, var1) -> {
         var0.writeBoolean(var1.enabled);
         var0.writeBoolean(var1.reset);
         var0.m_130070_(var1.dimension);
         writeLongs(var0, var1.keys);
         writeLongs(var0, var1.legacy);
      }, var0 -> new CfGfVpCgaH.NuGaRnCzVe(var0.readBoolean(), var0.readBoolean(), var0.m_130277_(), readLongs(var0), readLongs(var0)));

      private static void writeLongs(FriendlyByteBuf var0, long[] var1) {
         var0.m_130130_(var1.length);

         for (long var5 : var1) {
            var0.writeLong(var5);
         }
      }

      private static long[] readLongs(FriendlyByteBuf var0) {
         int var1 = var0.m_130242_();
         if (var1 >= 0 && var1 <= var0.readableBytes() / 8) {
            long[] var2 = new long[var1];

            for (int var3 = 0; var3 < var1; var3++) {
               var2[var3] = var0.readLong();
            }

            return var2;
         } else {
            throw new IllegalArgumentException("feature order marks: " + var1 + " longs w/ " + var0.readableBytes() + " bytes left");
         }
      }

      @Override
      public CustomPacketPayload.Type<CfGfVpCgaH.NuGaRnCzVe> type() {
         return TYPE;
      }
   }
}
