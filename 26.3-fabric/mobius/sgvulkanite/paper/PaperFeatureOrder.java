package mobius.sgvulkanite.paper;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import mobius.seedgen.p3e22e553.CsjTOKJYhP;
import mobius.sgvulkanite.p9defe60e.CYXfLUFeOg;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PaperFeatureOrder {
   private static final Logger LOGGER = LoggerFactory.getLogger("SGVulkanite");
   private static final ConcurrentHashMap<ServerLevel, Set<Long>> WAITING = new ConcurrentHashMap<>();
   private static final ConcurrentHashMap<Long, AtomicInteger> TRIES = new ConcurrentHashMap<>();
   private static final int MAX_TRIES = 3;
   private static volatile PaperFeatureOrder.Handles handles;
   private static final ExecutorService HANDOFF = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "SGVulkanite feature order");
      var1.setDaemon(true);
      return var1;
   });
   private static volatile boolean broken;

   private PaperFeatureOrder() {
   }

   private static PaperFeatureOrder.Handles handles(Object var0) throws ReflectiveOperationException {
      PaperFeatureOrder.Handles var1 = handles;
      if (var1 != null) {
         return var1;
      }

      ClassLoader var2 = var0.getClass().getClassLoader();
      Class var3 = var0.getClass();
      Class var4 = Class.forName("ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkHolderManager", false, var2);
      Class var5 = Class.forName("ca.spottedleaf.moonrise.patches.chunk_system.scheduling.NewChunkHolder", false, var2);
      Class var6 = Class.forName("ca.spottedleaf.concurrentutil.util.Priority", false, var2);
      Class var7 = Class.forName("ca.spottedleaf.concurrentutil.lock.ReentrantAreaLock", false, var2);
      Class var8 = Class.forName("ca.spottedleaf.concurrentutil.lock.ReentrantAreaLock$Node", false, var2);
      Class var9 = Class.forName("ca.spottedleaf.moonrise.patches.chunk_system.scheduling.task.ChunkProgressionTask", false, var2);
      Class var10 = Class.forName("ca.spottedleaf.moonrise.patches.chunk_system.level.ChunkSystemServerLevel", false, var2);
      Lookup var11 = MethodHandles.privateLookupIn(var3, MethodHandles.lookup());
      Lookup var12 = MethodHandles.privateLookupIn(var5, MethodHandles.lookup());
      Enum var13 = Enum.valueOf(var6, "NORMAL");
      var1 = new PaperFeatureOrder.Handles(
         var11.findGetter(var3, "world", ServerLevel.class),
         var11.findGetter(var3, "chunkHolderManager", var4),
         var11.findVirtual(var4, "getChunkHolder", MethodType.methodType(var5, long.class)),
         var12.findVirtual(var5, "hasGenerationTask", MethodType.methodType(boolean.class)),
         var12.findVirtual(var5, "getCurrentGenStatus", MethodType.methodType(ChunkStatus.class)),
         var12.findVirtual(var5, "getRequestedGenStatus", MethodType.methodType(ChunkStatus.class)),
         var12.findVirtual(var5, "setGenerationTarget", MethodType.methodType(void.class, ChunkStatus.class)),
         var12.findVirtual(var5, "getCurrentChunk", MethodType.methodType(ChunkAccess.class)),
         var11.findVirtual(
            var3,
            "scheduleChunkTask",
            MethodType.methodType(
               Class.forName("ca.spottedleaf.concurrentutil.executor.PrioritisedExecutor$PrioritisedTask", false, var2),
               int.class,
               int.class,
               Runnable.class,
               var6
            )
         ),
         var11.findVirtual(
            var3, "scheduleChunkLoad", MethodType.methodType(void.class, int.class, int.class, ChunkStatus.class, boolean.class, var6, Consumer.class)
         ),
         var11.findVirtual(var3, "schedule", MethodType.methodType(var9, int.class, int.class, ChunkStatus.class, var5, List.class)),
         var11.findGetter(var3, "schedulingLockArea", var7),
         MethodHandles.privateLookupIn(var7, MethodHandles.lookup()).findVirtual(var7, "lock", MethodType.methodType(var8, int.class, int.class, int.class)),
         MethodHandles.privateLookupIn(var7, MethodHandles.lookup()).findVirtual(var7, "unlock", MethodType.methodType(void.class, var8)),
         var11.findStatic(var3, "getMaxAccessRadius", MethodType.methodType(int.class)),
         MethodHandles.privateLookupIn(var9, MethodHandles.lookup()).findVirtual(var9, "schedule", MethodType.methodType(void.class)),
         var11.findVirtual(var4, "getOldChunkHolders", MethodType.methodType(List.class)),
         MethodHandles.privateLookupIn(var10, MethodHandles.lookup()).findVirtual(var10, "moonrise$getChunkTaskScheduler", MethodType.methodType(var3)),
         var13
      );
      handles = var1;
      return var1;
   }

   public static boolean holdBack(Object var0, int var1, int var2, ChunkStatus var3, Object var4) {
      if (!broken && CYXfLUFeOg.fWuNWGeYEz) {
         try {
            PaperFeatureOrder.Handles var5 = handles(var0);
            ServerLevel var6 = (ServerLevel)var5.world.invoke((Object)var0);
            if (CYXfLUFeOg.enabled(var6.getServer()) && !(boolean)var5.hasTask.invoke((Object)var4)) {
               ChunkStatus var7 = (ChunkStatus)var5.currentStatus.invoke((Object)var4);
               if (var7 != null && !var7.isOrAfter(var3) && var7.getIndex() + 1 == ChunkStatus.FEATURES.getIndex()) {
                  ChunkAccess var8 = (ChunkAccess)var5.currentChunk.invoke((Object)var4);
                  if (var8 != null && !var8.getPersistedStatus().isOrAfter(ChunkStatus.FEATURES)) {
                     long var9 = ChunkPos.pack(var1, var2);
                     Set var11 = WAITING.computeIfAbsent(var6, var0x -> ConcurrentHashMap.newKeySet());
                     if (var11.contains(var9)) {
                        keepTarget(var5, var4, var3);
                        return true;
                     } else {
                        List var12 = missing(var5, var0, var6, var1, var2);
                        if (var12.isEmpty()) {
                           TRIES.remove(var9);
                           return false;
                        } else {
                           AtomicInteger var13 = TRIES.computeIfAbsent(var9, var0x -> new AtomicInteger());
                           if (var13.incrementAndGet() > 3) {
                              TRIES.remove(var9);
                              return false;
                           } else {
                              var11.add(var9);
                              keepTarget(var5, var4, var3);
                              CYXfLUFeOg.fXBPKSObKo.incrementAndGet();
                              HANDOFF.execute(
                                 () -> {
                                    try {
                                       var5.scheduleChunkTask
                                          .invoke((Object)var0, (int)var1, (int)var2, (Runnable)(() -> ask(var0, var6, var1, var2, var12)), (Object)var5.normal);
                                    } catch (Throwable var7x) {
                                       LOGGER.warn("SGVK D0142 {}", var7x.toString());
                                    }
                                 }
                              );
                              return true;
                           }
                        }
                     }
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         } catch (Throwable var14) {
            broken = true;
            LOGGER.warn("SGVulkanite: Fixed feature order is not supported by this server's chunk system, chunks decorate in load order", var14);
            return false;
         }
      } else {
         return false;
      }
   }

   private static void keepTarget(PaperFeatureOrder.Handles var0, Object var1, ChunkStatus var2) throws Throwable {
      ChunkStatus var3 = (ChunkStatus)var0.requestedStatus.invoke((Object)var1);
      if (var3 == null || !var3.isOrAfter(var2)) {
         var0.setTarget.invoke((Object)var1, (ChunkStatus)var2);
      }
   }

   private static List<Long> missing(PaperFeatureOrder.Handles var0, Object var1, ServerLevel var2, int var3, int var4) throws Throwable {
      Object var5 = (Object)var0.manager.invoke((Object)var1);
      ArrayList var6 = new ArrayList();

      for (int[] var10 : CsjTOKJYhP.mNopgSRAxZ(var3, var4)) {
         int var11 = var3 + var10[0];
         int var12 = var4 + var10[1];
         long var13 = ChunkPos.pack(var11, var12);
         Object var15 = (Object)var0.getHolder.invoke((Object)var5, (long)var13);
         ChunkStatus var16 = var15 == null ? null : (ChunkStatus)var0.currentStatus.invoke((Object)var15);
         if ((var16 == null || var16.isBefore(ChunkStatus.FEATURES)) && !CYXfLUFeOg.mwFBSIZZyQ(var2, var11, var12)) {
            var6.add(var13);
         }
      }

      return var6;
   }

   private static void ask(Object var0, ServerLevel var1, int var2, int var3, List<Long> var4) {
      try {
         PaperFeatureOrder.Handles var5 = handles(var0);
         AtomicInteger var6 = new AtomicInteger(var4.size());

         for (long var8 : var4) {
            CYXfLUFeOg.fOZXYNCxnM.incrementAndGet();
            CYXfLUFeOg.fCKvfiQcSL.add(var8);
            Consumer var10 = var5x -> {
               if (var6.decrementAndGet() == 0) {
                  again(var0, var1, var2, var3);
               }
            };
            var5.scheduleChunkLoad
               .invoke(
                  (Object)var0,
                  (int)ChunkPos.getX(var8),
                  (int)ChunkPos.getZ(var8),
                  (ChunkStatus)ChunkStatus.FEATURES,
                  (boolean)true,
                  (Object)var5.normal,
                  (Consumer)var10
               );
         }
      } catch (Throwable var11) {
         LOGGER.warn("SGVK D0142 {}", var11.toString());
         again(var0, var1, var2, var3);
      }
   }

   private static void again(Object var0, ServerLevel var1, int var2, int var3) {
      HANDOFF.execute(() -> againNow(var0, var1, var2, var3));
   }

   private static void againNow(Object var0, ServerLevel var1, int var2, int var3) {
      try {
         PaperFeatureOrder.Handles var4 = handles(var0);
         var4.scheduleChunkTask.invoke((Object)var0, (int)var2, (int)var3, (Runnable)(() -> {
            long var5x = ChunkPos.pack(var2, var3);
            ArrayList var7 = new ArrayList();

            try {
               Object var8 = (Object)var4.lockArea.invoke((Object)var0);
               Object var9 = (Object)var4.lock.invoke((Object)var8, (int)var2, (int)var3, (int)(2 * (int)var4.maxAccess.invoke()));

               try {
                  Set var10 = WAITING.get(var1);
                  if (var10 != null) {
                     var10.remove(var5x);
                  }

                  Object var11 = (Object)var4.getHolder.invoke((Object)(Object)var4.manager.invoke((Object)var0), (long)var5x);
                  if (var11 != null && !(boolean)var4.hasTask.invoke((Object)var11)) {
                     ChunkStatus var12 = (ChunkStatus)var4.requestedStatus.invoke((Object)var11);
                     if (var12 != null) {
                        var4.schedule.invoke((Object)var0, (int)var2, (int)var3, (ChunkStatus)var12, (Object)var11, (List)var7);
                     }
                  }
               } finally {
                  var4.unlock.invoke((Object)var8, (Object)var9);
               }

               for (Object var19 : var7) {
                  var4.taskSchedule.invoke((Object)var19);
               }
            } catch (Throwable var17) {
               LOGGER.warn("SGVK D0319 {}", var17.toString());
            }
         }), (Object)var4.normal);
      } catch (Throwable var5) {
         LOGGER.warn("SGVK D0319 {}", var5.toString());
      }
   }

   public static Iterable<ChunkHolder> holders(ServerLevel var0) {
      try {
         PaperFeatureOrder.Handles var1 = handles;
         if (var1 == null) {
            Object var2 = var0.getClass().getMethod("moonrise$getChunkTaskScheduler").invoke(var0);
            var1 = handles(var2);
         }

         return (List)var1.oldHolders.invoke((Object)(Object)var1.manager.invoke((Object)(Object)var1.levelScheduler.invoke((ServerLevel)var0)));
      } catch (Throwable var3) {
         LOGGER.warn("SGVK D0320 {} {}", var0.dimension().identifier(), var3.toString());
         return List.of();
      }
   }

   private record Handles(
      MethodHandle world,
      MethodHandle manager,
      MethodHandle getHolder,
      MethodHandle hasTask,
      MethodHandle currentStatus,
      MethodHandle requestedStatus,
      MethodHandle setTarget,
      MethodHandle currentChunk,
      MethodHandle scheduleChunkTask,
      MethodHandle scheduleChunkLoad,
      MethodHandle schedule,
      MethodHandle lockArea,
      MethodHandle lock,
      MethodHandle unlock,
      MethodHandle maxAccess,
      MethodHandle taskSchedule,
      MethodHandle oldHolders,
      MethodHandle levelScheduler,
      Object normal
   ) {
   }
}
