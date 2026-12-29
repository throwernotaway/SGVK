package mobius.sgvulkanite.p9defe60e;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BooleanSupplier;
import java.util.stream.Stream;
import mobius.seedgen.core.platform.Loader;
import mobius.seedgen.p3e22e553.CsjTOKJYhP;
import mobius.seedgen.p3e22e553.CsjTOKJYhP.NhLRQcnkeD;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.mixin.ChunkMapAccessor;
import mobius.sgvulkanite.mixin.ChunkTaskDispatcherAccessor;
import mobius.sgvulkanite.mixin.ServerChunkCacheInvoker;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.paper.PaperFeatureOrder;
import mobius.sgvulkanite.pf1225590.CoUFXitWzo;
import mobius.sgvulkanite.platform.Events;
import mobius.sgvulkanite.platform.Net;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ChunkLevel;
import net.minecraft.server.level.ChunkTaskDispatcher;
import net.minecraft.server.level.FullChunkStatus;
import net.minecraft.server.level.GenerationChunkHolder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.TicketType;
import net.minecraft.util.StaticCache2D;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.chunk.status.ChunkStatusTasks;
import net.minecraft.world.level.chunk.status.ChunkStep;
import net.minecraft.world.level.chunk.status.WorldGenContext;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.storage.LevelResource;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CYXfLUFeOg {
   private static final Logger fhxVABYWQf = LoggerFactory.getLogger("SGVulkanite");
   private static volatile boolean foxieTGHFw;
   private static volatile boolean fMSegaGXtW;
   public static final boolean fWuNWGeYEz = !"false".equals(System.getProperty("sgvulkanite.featuregate"));
   private static final boolean fyUhojfVTK = Boolean.getBoolean("sgvulkanite.featureorder");
   public static volatile BooleanSupplier fLlDfYTWjL = () -> false;
   private static final TicketType frnzsFRQxf = new TicketType(0L, 2);
   private static final int fuERioQbzo = ChunkLevel.byStatus(FullChunkStatus.FULL) - ChunkLevel.byStatus(ChunkStatus.FEATURES);
   private static final ThreadLocal<boolean[]> fCIWuyIHfA = ThreadLocal.withInitial(() -> new boolean[1]);
   public static final AtomicLong fRmgKUUqyW = new AtomicLong();
   public static final AtomicLong fXBPKSObKo = new AtomicLong();
   public static final AtomicLong fZHfcHRGFU = new AtomicLong();
   public static final AtomicLong fOZXYNCxnM = new AtomicLong();
   public static final AtomicLong fsDwnwlCAW = new AtomicLong();
   public static final AtomicLong fpXblQjqWf = new AtomicLong();
   public static final boolean fHgFlfWLlo = !"false".equals(System.getProperty("sgvulkanite.orderlight"));
   private static final ThreadLocal<boolean[]> fSHxOiXiJH = ThreadLocal.withInitial(() -> new boolean[1]);
   public static final Set<Long> fCKvfiQcSL = ConcurrentHashMap.newKeySet();
   private static final Map<MinecraftServer, CYXfLUFeOg.NMDQHQzxzo> fPVgFbAQHL = new ConcurrentHashMap<>();
   private static volatile @Nullable MinecraftServer local;
   private static volatile CYXfLUFeOg.@Nullable NaIhYtgzFg remote;
   public static final boolean fSdujkLmTW = Loader.IT.mods().stream().anyMatch(var0 -> var0.id().startsWith("c2me"));
   private static volatile boolean fnrVYZFuuj;
   private static final int fjJkFcubQG = 2048;
   private static int fZusYGrHRB;

   public static boolean mfmsEecQZo() {
      return fHgFlfWLlo && fSHxOiXiJH.get()[0];
   }

   public static void mVmnVnJnoW() {
      fSHxOiXiJH.get()[0] = false;
   }

   private CYXfLUFeOg() {
   }

   public static CYXfLUFeOg.@Nullable NMDQHQzxzo state(MinecraftServer var0) {
      return Multiplayer.hidden(var0) ? null : fPVgFbAQHL.computeIfAbsent(var0, CYXfLUFeOg::mkcqRuAqQZ);
   }

   public static boolean mwFBSIZZyQ(ServerLevel var0, int var1, int var2) {
      CYXfLUFeOg.NMDQHQzxzo var3 = state(var0.getServer());
      if (var3 == null) {
         return false;
      }

      CYXfLUFeOg.NvpuAxjIOE var4 = var3.mzXAJLRWtp(var0.dimension());
      return var4.mAplMBXnzD(var1, var2) || var4.mQOYnTVhFy(var1, var2);
   }

   public static boolean enabled(MinecraftServer var0) {
      CYXfLUFeOg.NMDQHQzxzo var1 = state(var0);
      return var1 != null && var1.enabled;
   }

   public static @Nullable CompletableFuture<ChunkAccess> gate(
      WorldGenContext var0, ChunkStep var1, StaticCache2D<GenerationChunkHolder> var2, ChunkAccess var3
   ) {
      if (!fCIWuyIHfA.get()[0] && !CoUFXitWzo.mYQXXjMfcI()) {
         fpXblQjqWf.incrementAndGet();
         ServerLevel var4 = var0.level();
         CYXfLUFeOg.NMDQHQzxzo var5 = state(var4.getServer());
         if (var5 == null) {
            return null;
         }

         ChunkPos var6 = var3.getPos();
         if (var5.enabled && fWuNWGeYEz) {
            List var7 = moGGwgMkGD(var2, var6);
            CYXfLUFeOg.NvpuAxjIOE var8 = var5.mzXAJLRWtp(var4.dimension());
            if (var7.isEmpty()) {
               fRmgKUUqyW.incrementAndGet();
               var8.mWrLjkGUZT(var6.x(), var6.z(), true);
               fSHxOiXiJH.get()[0] = true;
               return null;
            }

            if (fSdujkLmTW || foxieTGHFw) {
               var7.removeIf(
                  var1x -> var8.mAplMBXnzD(ChunkPos.getX(var1x), ChunkPos.getZ(var1x)) || var8.mQOYnTVhFy(ChunkPos.getX(var1x), ChunkPos.getZ(var1x))
               );
               if (var7.isEmpty()) {
                  fRmgKUUqyW.incrementAndGet();
                  var8.mWrLjkGUZT(var6.x(), var6.z(), true);
                  fSHxOiXiJH.get()[0] = true;
                  return null;
               }
            }

            if (!fSdujkLmTW && !foxieTGHFw) {
               fXBPKSObKo.incrementAndGet();
               ArrayList var9 = new ArrayList(9);

               for (int var10 = -1; var10 <= 1; var10++) {
                  for (int var11 = -1; var11 <= 1; var11++) {
                     GenerationChunkHolder var12 = (GenerationChunkHolder)var2.get(var6.x() + var10, var6.z() + var11);
                     var12.increaseGenerationRefCount();
                     var9.add(var12);
                  }
               }

               CompletableFuture var13 = new CompletableFuture();
               var0.mainThreadExecutor().execute(() -> mTkUJfBdcu(var4, var5, var7, var13));
               CompletableFuture var14 = new CompletableFuture();
               var13.whenComplete((var11x, var12x) -> {
                  Runnable var13x = () -> {
                     boolean var13xx = var12x == null && var11x;

                     try {
                        boolean[] var15x = fCIWuyIHfA.get();
                        var15x[0] = true;
                        fSHxOiXiJH.get()[0] = var13xx;

                        CompletableFuture var14xx;
                        try {
                           var14xx = ChunkStatusTasks.generateFeatures(var0, var1, var2, var3);
                        } finally {
                           var15x[0] = false;
                           fSHxOiXiJH.get()[0] = false;
                        }

                        if (!var13xx) {
                           fZHfcHRGFU.incrementAndGet();
                        }

                        var8.mWrLjkGUZT(var6.x(), var6.z(), var13xx);
                        var14xx.whenComplete((var1xxx, var2xxx) -> {
                           if (var2xxx != null) {
                              var14.completeExceptionally(var2xxx);
                           } else {
                              var14.complete(var1xxx);
                           }
                        });
                     } catch (Throwable var27) {
                        var14.completeExceptionally(var27);
                     } finally {
                        for (GenerationChunkHolder var19 : var9) {
                           var19.decreaseGenerationRefCount();
                        }

                        var0.mainThreadExecutor().execute(() -> mIRFlRUxUL(var4, var5, var7));
                     }
                  };

                  try {
                     ChunkTaskDispatcher var14x = ((ChunkMapAccessor)var4.getChunkSource().chunkMap).sgvulkanite$worldgen();
                     ((ChunkTaskDispatcherAccessor)var14x).sgvulkanite$executor().schedule(var13x);
                  } catch (RuntimeException var15) {
                     var13x.run();
                  }
               });
               return var14;
            } else {
               if (!fnrVYZFuuj) {
                  fnrVYZFuuj = true;
                  fhxVABYWQf.warn("SGVK D0141 {}", foxieTGHFw ? "the chunk system" : "c2me");
               }

               fZHfcHRGFU.incrementAndGet();
               var8.mWrLjkGUZT(var6.x(), var6.z(), false);
               return null;
            }
         } else {
            if (var5.everOn) {
               var5.mzXAJLRWtp(var4.dimension()).mWrLjkGUZT(var6.x(), var6.z(), false);
               fsDwnwlCAW.incrementAndGet();
            }

            return null;
         }
      } else {
         return null;
      }
   }

   private static List<Long> moGGwgMkGD(StaticCache2D<GenerationChunkHolder> var0, ChunkPos var1) {
      ArrayList var2 = new ArrayList();

      for (int[] var6 : CsjTOKJYhP.mNopgSRAxZ(var1.x(), var1.z())) {
         int var7 = var1.x() + var6[0];
         int var8 = var1.z() + var6[1];

         ChunkStatus var9;
         try {
            var9 = ((GenerationChunkHolder)var0.get(var7, var8)).getPersistedStatus();
         } catch (RuntimeException var11) {
            var9 = null;
         }

         if (var9 == null || var9.isBefore(ChunkStatus.FEATURES)) {
            var2.add(ChunkPos.pack(var7, var8));
         }
      }

      return var2;
   }

   public static @Nullable CompletableFuture<Runnable> before(WorldGenContext var0, ChunkStep var1, ChunkAccess var2) {
      return before(var0, var1, var2, 0);
   }

   private static @Nullable CompletableFuture<Runnable> before(WorldGenContext var0, ChunkStep var1, ChunkAccess var2, int var3) {
      if (var1.targetStatus() == ChunkStatus.FEATURES && fWuNWGeYEz && !fCIWuyIHfA.get()[0]) {
         ServerLevel var4 = var0.level();
         CYXfLUFeOg.NMDQHQzxzo var5 = state(var4.getServer());
         if (var5 != null && var5.enabled) {
            ChunkMapAccessor var6 = (ChunkMapAccessor)var4.getChunkSource().chunkMap;
            ChunkPos var7 = var2.getPos();
            ArrayList var8 = new ArrayList();

            for (int[] var12 : CsjTOKJYhP.mNopgSRAxZ(var7.x(), var7.z())) {
               long var13 = ChunkPos.pack(var7.x() + var12[0], var7.z() + var12[1]);
               ChunkHolder var15 = var6.sgvulkanite$updating(var13);
               ChunkStatus var16 = var15 == null ? null : var15.getPersistedStatus();
               if (var16 == null || var16.isBefore(ChunkStatus.FEATURES)) {
                  var8.add(var13);
               }
            }

            if (var8.isEmpty()) {
               return null;
            }

            fXBPKSObKo.incrementAndGet();
            CompletableFuture var17 = new CompletableFuture();
            var0.mainThreadExecutor().execute(() -> mTkUJfBdcu(var4, var5, var8, var17));
            Runnable var18 = () -> var0.mainThreadExecutor().execute(() -> mIRFlRUxUL(var4, var5, var8));
            return var17.<Boolean>handle((var0x, var1x) -> var1x == null && var0x).thenCompose(var5x -> {
               if (!var5x && var3 < 3) {
                  var18.run();
                  CompletableFuture var6x = before(var0, var1, var2, var3 + 1);
                  return var6x != null ? var6x : CompletableFuture.completedFuture(() -> {});
               } else {
                  return CompletableFuture.completedFuture(var18);
               }
            });
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static void mTkUJfBdcu(ServerLevel var0, CYXfLUFeOg.NMDQHQzxzo var1, List<Long> var2, CompletableFuture<Boolean> var3) {
      ArrayList var4 = new ArrayList(var2.size());

      try {
         for (long var6 : var2) {
            ChunkPos var8 = ChunkPos.unpack(var6);
            if (var1.fRDOVYuanH.addTo(var6, 1) == 0) {
               var0.getChunkSource().addTicketWithRadius(frnzsFRQxf, var8, fuERioQbzo);
            }

            fOZXYNCxnM.incrementAndGet();
            fCKvfiQcSL.add(var6);
            var4.add(
               ((ServerChunkCacheInvoker)var0.getChunkSource())
                  .sgvulkanite$chunkFuture(var8.x(), var8.z(), ChunkStatus.FEATURES, true)
                  .handle((var0x, var1x) -> var1x == null && var0x.isSuccess())
            );
         }

         var0.getChunkSource().chunkMap.runGenerationTasks();
      } catch (RuntimeException var9) {
         fhxVABYWQf.warn("SGVK D0142 {}", var9.toString());
         var4.add(CompletableFuture.completedFuture(false));
      }

      CompletableFuture.allOf(var4.toArray(CompletableFuture[]::new)).thenRun(() -> var3.complete(var4.stream().allMatch(CompletableFuture::join)));
   }

   private static void mIRFlRUxUL(ServerLevel var0, CYXfLUFeOg.NMDQHQzxzo var1, List<Long> var2) {
      for (long var4 : var2) {
         int var6 = var1.fRDOVYuanH.addTo(var4, -1);
         if (var6 <= 1) {
            var1.fRDOVYuanH.remove(var4);
            var0.getChunkSource().removeTicketWithRadius(frnzsFRQxf, ChunkPos.unpack(var4), fuERioQbzo);
         }
      }
   }

   public static void myYmwINwQN(MinecraftServer var0, boolean var1) {
      if (!fMSegaGXtW) {
         CYXfLUFeOg.NMDQHQzxzo var2 = state(var0);
         if (var2 != null && var2.enabled != var1) {
            var2.enabled = var1;
            var2.fjxbykEvaU = true;
            if (var1) {
               var2.everOn = true;

               for (ServerLevel var4 : var0.getAllLevels()) {
                  CYXfLUFeOg.NvpuAxjIOE var5 = var2.mzXAJLRWtp(var4.dimension());

                  for (ChunkHolder var8 : foxieTGHFw
                     ? PaperFeatureOrder.holders(var4)
                     : ((ChunkMapAccessor)var4.getChunkSource().chunkMap).sgvulkanite$visible().values()) {
                     ChunkStatus var9 = var8.getPersistedStatus();
                     ChunkPos var10 = var8.getPos();
                     if (var9 != null && var9.isOrAfter(ChunkStatus.FEATURES) && !var5.mAplMBXnzD(var10.x(), var10.z())) {
                        var5.mWrLjkGUZT(var10.x(), var10.z(), false);
                     }
                  }

                  mKNgSZImNh(var0, var4.dimension(), var5);
               }
            }

            fhxVABYWQf.info("SGVK D0143 {}", var1 ? "on" : "off");
            save(var0);

            for (ServerPlayer var12 : var0.getPlayerList().getPlayers()) {
               mWcOHrmuiH(var12);
            }
         }
      }
   }

   private static void mKNgSZImNh(MinecraftServer var0, ResourceKey<Level> var1, CYXfLUFeOg.NvpuAxjIOE var2) {
      Path var3 = DimensionType.getStorageFolder(var1, var0.getWorldPath(LevelResource.ROOT)).resolve("region");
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

               var2.metwWlCNMf(ChunkPos.pack(var10, var11), var12);
               var4++;
            }
         } catch (IOException var22) {
            fhxVABYWQf.warn("SGVulkanite: Fixed feature order could not read the region files of {}: {}", var1.identifier(), var22.toString());
         }

         fhxVABYWQf.info("SGVK D0144 {} {}", var4, var1.identifier());
      }
   }

   private static CYXfLUFeOg.NMDQHQzxzo mkcqRuAqQZ(MinecraftServer var0) {
      Path var1 = var0.getWorldPath(LevelResource.ROOT).resolve("sgvulkanite").resolve("feature_order");
      CYXfLUFeOg.NMDQHQzxzo var2 = new CYXfLUFeOg.NMDQHQzxzo(var1);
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
         } else if (fyUhojfVTK || !var0.isDedicatedServer() && fLlDfYTWjL.getAsBoolean()) {
            var2.enabled = true;
            var2.everOn = true;
            var2.fjxbykEvaU = true;
         }

         if (Files.isDirectory(var1)) {
            try (Stream var22 = Files.list(var1)) {
               for (Path var24 : var22::iterator) {
                  String var7 = var24.getFileName().toString();
                  if (var7.endsWith(".marks")) {
                     try (DataInputStream var8 = new DataInputStream(new BufferedInputStream(Files.newInputStream(var24)))) {
                        if (var8.readInt() == 1397179983 && var8.readInt() == 1) {
                           ResourceKey var9 = ResourceKey.create(Registries.DIMENSION, Identifier.parse(var8.readUTF()));
                           CYXfLUFeOg.NvpuAxjIOE var10 = var2.mzXAJLRWtp(var9);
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
         fhxVABYWQf.warn("SGVulkanite: Fixed feature order could not read {}: {}", var1, var21.toString());
      }

      return var2;
   }

   public static void save(MinecraftServer var0) {
      CYXfLUFeOg.NMDQHQzxzo var1 = fPVgFbAQHL.get(var0);
      if (var1 != null && (var1.everOn || var1.fjxbykEvaU)) {
         try {
            Files.createDirectories(var1.folder);
            if (var1.fjxbykEvaU) {
               var1.fjxbykEvaU = false;
               Files.writeString(var1.folder.resolve("option.txt"), "enabled=" + var1.enabled + "\neverOn=" + var1.everOn + "\n");
            }

            for (Entry var3 : var1.fhoWuoNcMH.entrySet()) {
               CYXfLUFeOg.NvpuAxjIOE var4 = (CYXfLUFeOg.NvpuAxjIOE)var3.getValue();
               if (var4.fRgMiFHXeB) {
                  var4.fRgMiFHXeB = false;
                  String var5 = ((ResourceKey)var3.getKey()).identifier().toString();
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
            fhxVABYWQf.warn("SGVulkanite: Fixed feature order could not write {}: {}", var1.folder, var21.toString());
         }
      }
   }

   public static void mWcOHrmuiH(ServerPlayer var0) {
      MinecraftServer var1 = var0.level().getServer();
      CYXfLUFeOg.NMDQHQzxzo var2 = state(var1);
      if (var2 != null && Net.canSend(var0, CYXfLUFeOg.NXpAgUIVQP.TYPE)) {
         boolean var3 = true;

         for (Entry var5 : var2.fhoWuoNcMH.entrySet()) {
            ArrayList var6;
            synchronized ((CYXfLUFeOg.NvpuAxjIOE)var5.getValue()) {
               var6 = new ArrayList<>(((CYXfLUFeOg.NvpuAxjIOE)var5.getValue()).regions.keySet());
            }

            mReHtCjxfD(var0, var2, (ResourceKey<Level>)var5.getKey(), (CYXfLUFeOg.NvpuAxjIOE)var5.getValue(), var6, var3);
            var3 = false;
         }

         if (var3) {
            Net.send(var0, new CYXfLUFeOg.NXpAgUIVQP(var2.enabled, true, "", new long[0], new long[0]));
         }
      }
   }

   private static void mReHtCjxfD(
      ServerPlayer var0, CYXfLUFeOg.NMDQHQzxzo var1, ResourceKey<Level> var2, CYXfLUFeOg.NvpuAxjIOE var3, List<Long> var4, boolean var5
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

         Net.send(var0, new CYXfLUFeOg.NXpAgUIVQP(var1.enabled, var5 && var6 == 0, var2.identifier().toString(), var8, var9));
         if (var4.isEmpty()) {
            break;
         }
      }
   }

   private static void mVZdjEmsdB(MinecraftServer var0) {
      if (++fZusYGrHRB % 100 == 0) {
         CYXfLUFeOg.NMDQHQzxzo var1 = fPVgFbAQHL.get(var0);
         if (var1 != null) {
            List var2 = var0.getPlayerList().getPlayers().stream().filter(var0x -> Net.canSend(var0x, CYXfLUFeOg.NXpAgUIVQP.TYPE)).toList();

            for (Entry var4 : var1.fhoWuoNcMH.entrySet()) {
               CYXfLUFeOg.NvpuAxjIOE var5 = (CYXfLUFeOg.NvpuAxjIOE)var4.getValue();
               if (!var5.fKkfATCCgQ.isEmpty()) {
                  ArrayList var6 = new ArrayList<>(var5.fKkfATCCgQ);
                  var5.fKkfATCCgQ.removeAll(var6);

                  for (ServerPlayer var8 : var2) {
                     mReHtCjxfD(var8, var1, (ResourceKey<Level>)var4.getKey(), var5, var6, false);
                  }
               }
            }

            if (fZusYGrHRB % 6000 == 0) {
               save(var0);
            }
         }
      }
   }

   public static void mvGhujAPKg(CYXfLUFeOg.NXpAgUIVQP var0) {
      CYXfLUFeOg.NaIhYtgzFg var1 = remote;
      if (var1 == null || var0.reset()) {
         var1 = new CYXfLUFeOg.NaIhYtgzFg();
      }

      var1.enabled = var0.enabled();
      if (!var0.dimension().isEmpty()) {
         CYXfLUFeOg.NvpuAxjIOE var2 = var1.fKUQNwHpua.computeIfAbsent(var0.dimension(), var0x -> new CYXfLUFeOg.NvpuAxjIOE());

         for (int var3 = 0; var3 < var0.keys().length; var3++) {
            long[] var4 = new long[16];
            System.arraycopy(var0.legacy(), var3 * 16, var4, 0, 16);
            var2.mYocQMaTEw(var0.keys()[var3], var4);
         }
      }

      boolean var5 = remote == null || remote.enabled != var1.enabled;
      remote = var1;
      if (var5 && SGVulkanite.session() != null) {
         SGVulkanite.rebuild();
      }
   }

   public static boolean mDgWMICxRC() {
      CYXfLUFeOg.NaIhYtgzFg var0 = remote;
      return var0 != null && var0.enabled;
   }

   public static void mhPWfelgYI() {
      remote = null;
   }

   private static boolean mJKaLALods(ResourceKey<Level> var0, int var1, int var2) {
      MinecraftServer var3 = local;
      if (var3 != null) {
         CYXfLUFeOg.NMDQHQzxzo var6 = fPVgFbAQHL.get(var3);
         return var6 != null && var6.enabled && !var6.mzXAJLRWtp(var0).mQOYnTVhFy(var1, var2);
      } else {
         CYXfLUFeOg.NaIhYtgzFg var4 = remote;
         if (var4 != null && var4.enabled) {
            CYXfLUFeOg.NvpuAxjIOE var5 = var4.fKUQNwHpua.get(var0.identifier().toString());
            return var5 == null || !var5.mQOYnTVhFy(var1, var2);
         } else {
            return false;
         }
      }
   }

   public static String status(MinecraftServer var0) {
      CYXfLUFeOg.NMDQHQzxzo var1 = state(var0);
      if (var1 == null) {
         return "fixed feature order: not here";
      }

      StringBuilder var2 = new StringBuilder(
         "fixed feature order "
            + (var1.enabled ? "on" : "off")
            + ": "
            + fRmgKUUqyW.get()
            + " decorated right away, "
            + fXBPKSObKo.get()
            + " waited ("
            + fOZXYNCxnM.get()
            + " asks, "
            + fCKvfiQcSL.size()
            + " chunks asked), "
            + fZHfcHRGFU.get()
            + " could not wait, "
            + fsDwnwlCAW.get()
            + " w/o the order"
      );

      for (Entry var4 : var1.fhoWuoNcMH.entrySet()) {
         long[] var5 = ((CYXfLUFeOg.NvpuAxjIOE)var4.getValue()).counts();
         var2.append("; ").append(((ResourceKey)var4.getKey()).identifier()).append(" ").append(var5[0]).append(" ordered, ").append(var5[1]).append(" legacy");
      }

      return var2.toString();
   }

   public static void init(boolean var0, boolean var1) {
      if ("paper".equals(Loader.IT.name())) {
         foxieTGHFw = true;
         if (CYXfLUFeOg.class.getClassLoader().getResource("ca/spottedleaf/moonrise/patches/chunk_system/scheduling/ChunkTaskScheduler.class") == null) {
            fMSegaGXtW = true;
            if (var1) {
               fhxVABYWQf.warn("SGVulkanite: Fixed feature order isnt on this server type (only Paper, Purpur and Folia), stays off");
            }
         }
      }

      Net.toClient(CYXfLUFeOg.NXpAgUIVQP.TYPE, CYXfLUFeOg.NXpAgUIVQP.CODEC);
      CsjTOKJYhP.source = new NhLRQcnkeD() {
         public boolean ordered(ResourceKey<Level> var1, int var2, int var3) {
            return CYXfLUFeOg.mJKaLALods(var1, var2, var3);
         }

         public boolean on(ResourceKey<Level> var1) {
            MinecraftServer var2 = CYXfLUFeOg.local;
            return var2 != null ? CYXfLUFeOg.enabled(var2) : CYXfLUFeOg.mDgWMICxRC();
         }
      };
      Events.SERVER_STARTED.add(var2 -> {
         for (MinecraftServer var4 : List.copyOf(fPVgFbAQHL.keySet())) {
            if (var4 != var2 && !var4.isRunning()) {
               save(var4);
               fPVgFbAQHL.remove(var4);
            }
         }

         if (!Multiplayer.hidden(var2)) {
            local = var2;
            if (var0) {
               myYmwINwQN(var2, var1);
            }
         }
      });
      Events.SERVER_STOPPING.add(var0x -> {
         CYXfLUFeOg.NMDQHQzxzo var1x = state(var0x);
         if (var1x != null && var1x.everOn) {
            fhxVABYWQf.info("SGVulkanite: {}", status(var0x));
         }

         save(var0x);
         if (local == var0x) {
            local = null;
         }
      });
      Events.SERVER_TICK_END.add(CYXfLUFeOg::mVZdjEmsdB);
      Events.PLAYER_JOIN.add(CYXfLUFeOg::mWcOHrmuiH);
   }

   public static final class NMDQHQzxzo {
      final Path folder;
      volatile boolean enabled;
      volatile boolean everOn;
      final ConcurrentHashMap<ResourceKey<Level>, CYXfLUFeOg.NvpuAxjIOE> fhoWuoNcMH = new ConcurrentHashMap<>();
      final Long2IntOpenHashMap fRDOVYuanH = new Long2IntOpenHashMap();
      volatile boolean fjxbykEvaU;

      NMDQHQzxzo(Path var1) {
         this.folder = var1;
      }

      public CYXfLUFeOg.NvpuAxjIOE mzXAJLRWtp(ResourceKey<Level> var1) {
         return this.fhoWuoNcMH.computeIfAbsent(var1, var0 -> new CYXfLUFeOg.NvpuAxjIOE());
      }

      public boolean enabled() {
         return this.enabled;
      }
   }

   public record NXpAgUIVQP(boolean enabled, boolean reset, String dimension, long[] keys, long[] legacy) implements CustomPacketPayload {
      public static final Type<CYXfLUFeOg.NXpAgUIVQP> TYPE = new Type(Identifier.fromNamespaceAndPath("sgvulkanite", "feature_order"));
      public static final StreamCodec<RegistryFriendlyByteBuf, CYXfLUFeOg.NXpAgUIVQP> CODEC = StreamCodec.composite(
         ByteBufCodecs.BOOL,
         CYXfLUFeOg.NXpAgUIVQP::enabled,
         ByteBufCodecs.BOOL,
         CYXfLUFeOg.NXpAgUIVQP::reset,
         ByteBufCodecs.STRING_UTF8,
         CYXfLUFeOg.NXpAgUIVQP::dimension,
         ByteBufCodecs.LONG_ARRAY,
         CYXfLUFeOg.NXpAgUIVQP::keys,
         ByteBufCodecs.LONG_ARRAY,
         CYXfLUFeOg.NXpAgUIVQP::legacy,
         CYXfLUFeOg.NXpAgUIVQP::new
      );

      public Type<CYXfLUFeOg.NXpAgUIVQP> type() {
         return TYPE;
      }
   }

   private static final class NaIhYtgzFg {
      volatile boolean enabled;
      final ConcurrentHashMap<String, CYXfLUFeOg.NvpuAxjIOE> fKUQNwHpua = new ConcurrentHashMap<>();
   }

   public static final class NvpuAxjIOE {
      final ConcurrentHashMap<Long, long[]> regions = new ConcurrentHashMap<>();
      final Set<Long> fKkfATCCgQ = ConcurrentHashMap.newKeySet();
      volatile boolean fRgMiFHXeB;

      private static long region(int var0, int var1) {
         return ChunkPos.pack(var0 >> 5, var1 >> 5);
      }

      private static int mmbhXmDztl(int var0, int var1) {
         return var0 & 31 | (var1 & 31) << 5;
      }

      synchronized void mWrLjkGUZT(int var1, int var2, boolean var3) {
         long var4 = region(var1, var2);
         long[] var6 = this.regions.computeIfAbsent(var4, var0 -> new long[32]);
         int var7 = mmbhXmDztl(var1, var2);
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
            this.fKkfATCCgQ.add(var4);
         }

         this.fRgMiFHXeB = true;
      }

      synchronized void metwWlCNMf(long var1, long[] var3) {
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
            this.fKkfATCCgQ.add(var1);
            this.fRgMiFHXeB = true;
         }
      }

      public boolean mQOYnTVhFy(int var1, int var2) {
         long[] var3 = this.regions.get(region(var1, var2));
         int var4 = mmbhXmDztl(var1, var2);
         return var3 != null && (var3[16 + (var4 >> 6)] & 1L << (var4 & 63)) != 0L;
      }

      public boolean mAplMBXnzD(int var1, int var2) {
         long[] var3 = this.regions.get(region(var1, var2));
         int var4 = mmbhXmDztl(var1, var2);
         return var3 != null && (var3[var4 >> 6] & 1L << (var4 & 63)) != 0L;
      }

      synchronized void mYocQMaTEw(long var1, long[] var3) {
         long[] var4 = this.regions.computeIfAbsent(var1, var0 -> new long[32]);
         System.arraycopy(var3, 0, var4, 16, 16);
      }

      public synchronized long[] counts() {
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
}
