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
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import mobius.seedgen.pc67daf3f.CcMwtYbVZc;
import mobius.sgvulkanite.p3812cd76.CfGfVpCgaH;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.TicketType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkStatus;
import org.jspecify.annotations.Nullable;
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
   private static volatile PaperFeatureOrder.@Nullable Loads loads;
   private static final AtomicLong TICKET_IDS = new AtomicLong();

   private PaperFeatureOrder() {
   }

   private static PaperFeatureOrder.Handles handles(Object var0) throws ReflectiveOperationException {
      PaperFeatureOrder.Handles var1 = handles;
      if (var1 != null) {
         return var1;
      }

      ClassLoader var2 = var0.getClass().getClassLoader();
      Class var3 = var0.getClass();
      Class var4 = Class.forName("io.papermc.paper.chunk.system.scheduling.ChunkHolderManager", false, var2);
      Class var5 = Class.forName("io.papermc.paper.chunk.system.scheduling.NewChunkHolder", false, var2);
      Class var6 = Class.forName("ca.spottedleaf.concurrentutil.executor.standard.PrioritisedExecutor$Priority", false, var2);
      Class var7 = Class.forName("ca.spottedleaf.concurrentutil.lock.ReentrantAreaLock", false, var2);
      Class var8 = Class.forName("ca.spottedleaf.concurrentutil.lock.ReentrantAreaLock$Node", false, var2);
      Class var9 = Class.forName("io.papermc.paper.chunk.system.scheduling.ChunkProgressionTask", false, var2);
      Lookup var10 = MethodHandles.privateLookupIn(var3, MethodHandles.lookup());
      Lookup var11 = MethodHandles.privateLookupIn(var5, MethodHandles.lookup());
      Enum var12 = Enum.valueOf(var6, "NORMAL");
      var1 = new PaperFeatureOrder.Handles(
         var10.findGetter(var3, "world", ServerLevel.class),
         var10.findGetter(var3, "chunkHolderManager", var4),
         var10.findVirtual(var4, "getChunkHolder", MethodType.methodType(var5, long.class)),
         var11.findVirtual(var5, "hasGenerationTask", MethodType.methodType(boolean.class)),
         var11.findVirtual(var5, "getCurrentGenStatus", MethodType.methodType(ChunkStatus.class)),
         var11.findVirtual(var5, "getRequestedGenStatus", MethodType.methodType(ChunkStatus.class)),
         var11.findVirtual(var5, "setGenerationTarget", MethodType.methodType(void.class, ChunkStatus.class)),
         var11.findVirtual(var5, "getCurrentChunk", MethodType.methodType(ChunkAccess.class)),
         var10.findVirtual(
            var3,
            "scheduleChunkTask",
            MethodType.methodType(
               Class.forName("ca.spottedleaf.concurrentutil.executor.standard.PrioritisedExecutor$PrioritisedTask", false, var2),
               int.class,
               int.class,
               Runnable.class,
               var6
            )
         ),
         var10.findVirtual(
            var3, "scheduleChunkLoad", MethodType.methodType(void.class, int.class, int.class, ChunkStatus.class, boolean.class, var6, Consumer.class)
         ),
         var10.findVirtual(var3, "schedule", MethodType.methodType(var9, int.class, int.class, ChunkStatus.class, var5, List.class)),
         var10.findGetter(var3, "schedulingLockArea", var7),
         MethodHandles.privateLookupIn(var7, MethodHandles.lookup()).findVirtual(var7, "lock", MethodType.methodType(var8, int.class, int.class, int.class)),
         MethodHandles.privateLookupIn(var7, MethodHandles.lookup()).findVirtual(var7, "unlock", MethodType.methodType(void.class, var8)),
         var10.findStatic(var3, "getMaxAccessRadius", MethodType.methodType(int.class)),
         MethodHandles.privateLookupIn(var9, MethodHandles.lookup()).findVirtual(var9, "schedule", MethodType.methodType(void.class)),
         var10.findVirtual(var4, "getOldChunkHolders", MethodType.methodType(List.class)),
         MethodHandles.publicLookup().findGetter(ServerLevel.class, "chunkTaskScheduler", var3),
         var12
      );
      handles = var1;
      return var1;
   }

   public static boolean holdBack(Object var0, int var1, int var2, ChunkStatus var3, Object var4) {
      if (!broken && CfGfVpCgaH.foBApqzqxj) {
         try {
            PaperFeatureOrder.Handles var5 = handles(var0);
            ServerLevel var6 = (ServerLevel)var5.world.invoke((Object)var0);
            if (CfGfVpCgaH.enabled(var6.m_7654_()) && !(boolean)var5.hasTask.invoke((Object)var4)) {
               ChunkStatus var7 = (ChunkStatus)var5.currentStatus.invoke((Object)var4);
               if (var7 != null && !var7.m_62427_(var3) && var7.m_62445_() + 1 == ChunkStatus.f_62322_.m_62445_()) {
                  ChunkAccess var8 = (ChunkAccess)var5.currentChunk.invoke((Object)var4);
                  if (var8 != null && !var8.m_6415_().m_62427_(ChunkStatus.f_62322_)) {
                     long var9 = ChunkPos.m_45589_(var1, var2);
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
                              CfGfVpCgaH.fgIgNqTcVx.incrementAndGet();
                              HANDOFF.execute(
                                 () -> {
                                    try {
                                       var5.scheduleChunkTask
                                          .invoke((Object)var0, (int)var1, (int)var2, (Runnable)(() -> ask(var0, var6, var1, var2, var12)), (Object)var5.normal);
                                    } catch (Throwable var7x) {
                                       LOGGER.warn("SGVK D0126 {}", var7x.toString());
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
      if (var3 == null || !var3.m_62427_(var2)) {
         var0.setTarget.invoke((Object)var1, (ChunkStatus)var2);
      }
   }

   private static List<Long> missing(PaperFeatureOrder.Handles var0, Object var1, ServerLevel var2, int var3, int var4) throws Throwable {
      Object var5 = (Object)var0.manager.invoke((Object)var1);
      ArrayList var6 = new ArrayList();

      for (int[] var10 : CcMwtYbVZc.mDBTzOGBsS(var3, var4)) {
         int var11 = var3 + var10[0];
         int var12 = var4 + var10[1];
         long var13 = ChunkPos.m_45589_(var11, var12);
         Object var15 = (Object)var0.getHolder.invoke((Object)var5, (long)var13);
         ChunkStatus var16 = var15 == null ? null : (ChunkStatus)var0.currentStatus.invoke((Object)var15);
         if ((var16 == null || !var16.m_62427_(ChunkStatus.f_62322_)) && !CfGfVpCgaH.mDMyTYJhwD(var2, var11, var12)) {
            var6.add(var13);
         }
      }

      return var6;
   }

   private static PaperFeatureOrder.Loads loads(Object var0) throws ReflectiveOperationException {
      PaperFeatureOrder.Loads var1 = loads;
      if (var1 != null) {
         return var1;
      }

      Class var2 = var0.getClass();
      Class var3 = Class.forName("io.papermc.paper.chunk.system.scheduling.NewChunkHolder", false, var2.getClassLoader());
      Class var4 = Class.forName("ca.spottedleaf.concurrentutil.lock.ReentrantAreaLock", false, var2.getClassLoader());
      Class<TicketType> var5 = TicketType.class;
      Lookup var6 = MethodHandles.privateLookupIn(var2, MethodHandles.lookup());
      Lookup var7 = MethodHandles.privateLookupIn(var3, MethodHandles.lookup());
      var1 = new PaperFeatureOrder.Loads(
         var6.findGetter(var2, "ticketLockArea", var4),
         var6.findVirtual(var2, "addTicketAtLevel", MethodType.methodType(boolean.class, var5, long.class, int.class, Object.class)),
         var6.findVirtual(var2, "removeTicketAtLevel", MethodType.methodType(boolean.class, var5, long.class, int.class, Object.class)),
         var6.findVirtual(var2, "processTicketUpdates", MethodType.methodType(boolean.class)),
         var7.findVirtual(var3, "upgradeGenTarget", MethodType.methodType(boolean.class, ChunkStatus.class)),
         var7.findVirtual(var3, "addStatusConsumer", MethodType.methodType(void.class, ChunkStatus.class, Consumer.class)),
         var5.getField("CHUNK_LOAD").get(null)
      );
      loads = var1;
      return var1;
   }

   private static void ask(Object var0, ServerLevel var1, int var2, int var3, List<Long> var4) {
      try {
         PaperFeatureOrder.Handles var5 = handles(var0);
         Object var6 = (Object)var5.manager.invoke((Object)var0);
         int var7 = 33 + ChunkStatus.m_62370_(ChunkStatus.f_62322_);
         AtomicInteger var8 = new AtomicInteger(var4.size());
         Long[] var9 = new Long[var4.size()];

         for (int var10 = 0; var10 < var4.size(); var10++) {
            CfGfVpCgaH.ffztumhhAF.incrementAndGet();
            CfGfVpCgaH.fmtpsjUclU.add((Long)var4.get(var10));
            var9[var10] = TICKET_IDS.incrementAndGet();
         }

         ArrayList var30 = new ArrayList();
         ArrayList var11 = new ArrayList();
         int var12 = 2 + 2 * (int)var5.maxAccess.invoke();
         Object var13 = null;
         Object var14 = null;
         Object var15 = null;
         Object var16 = null;

         try {
            PaperFeatureOrder.Loads var17 = loads(var6);

            for (int var18 = 0; var18 < var4.size(); var18++) {
               var17.addTicket.invoke((Object)var6, (Object)var17.ticket, (long)(Long)var4.get(var18), (int)var7, (Long)var9[var18]);
            }

            var17.processTickets.invoke((Object)var6);
            var13 = (Object)var17.ticketLock.invoke((Object)var6);
            var14 = (Object)var5.lockArea.invoke((Object)var0);
            var15 = (Object)var5.lock.invoke((Object)var13, (int)var2, (int)var3, (int)var12);
            var16 = (Object)var5.lock.invoke((Object)var14, (int)var2, (int)var3, (int)var12);

            for (int var32 = 0; var32 < var4.size(); var32++) {
               long var19 = (Long)var4.get(var32);
               Long var21 = var9[var32];
               Runnable var22 = () -> {
                  try {
                     var5.scheduleChunkTask.invoke((Object)var0, (int)ChunkPos.m_45592_(var19), (int)ChunkPos.m_45602_(var19), (Runnable)(() -> {
                        try {
                           var17.removeTicket.invoke((Object)var6, (Object)var17.ticket, (long)var19, (int)var7, (Long)var21);
                        } catch (Throwable var12x) {
                           LOGGER.warn("SGVK D0318 {}", var12x.toString());
                        }

                        if (var8.decrementAndGet() == 0) {
                           again(var0, var1, var2, var3);
                        }
                     }), (Object)var5.normal);
                  } catch (Throwable var13x) {
                     LOGGER.warn("SGVK D0318 {}", var13x.toString());
                  }
               };
               Object var23 = (Object)var5.getHolder.invoke((Object)var6, (long)var19);
               ChunkStatus var24 = var23 == null ? null : (ChunkStatus)var5.currentStatus.invoke((Object)var23);
               if (var23 != null && (var24 == null || !var24.m_62427_(ChunkStatus.f_62322_))) {
                  var17.upgradeTarget.invoke((Object)var23, (ChunkStatus)ChunkStatus.f_62322_);
                  var5.schedule
                     .invoke(
                        (Object)var0,
                        (int)ChunkPos.m_45592_(var19),
                        (int)ChunkPos.m_45602_(var19),
                        (ChunkStatus)ChunkStatus.f_62322_,
                        (Object)var23,
                        (List)var30
                     );
                  var17.addConsumer.invoke((Object)var23, (ChunkStatus)ChunkStatus.f_62322_, (Consumer)(var1x -> var22.run()));
               } else {
                  var11.add(var22);
               }
            }
         } finally {
            if (var16 != null) {
               var5.unlock.invoke((Object)var14, (Object)var16);
            }

            if (var15 != null) {
               var5.unlock.invoke((Object)var13, (Object)var15);
            }
         }

         for (Object var33 : var30) {
            var5.taskSchedule.invoke((Object)var33);
         }

         var11.forEach(Runnable::run);
      } catch (Throwable var29) {
         LOGGER.warn("SGVulkanite: Fixed feature order could not ask for the chunks before one", var29);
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
            long var5x = ChunkPos.m_45589_(var2, var3);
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
               LOGGER.warn("SGVK D0316 {}", var17.toString());
            }
         }), (Object)var4.normal);
      } catch (Throwable var5) {
         LOGGER.warn("SGVK D0316 {}", var5.toString());
      }
   }

   public static Iterable<ChunkHolder> holders(ServerLevel var0) {
      try {
         PaperFeatureOrder.Handles var1 = handles;
         if (var1 == null) {
            Object var2 = ServerLevel.class.getField("chunkTaskScheduler").get(var0);
            var1 = handles(var2);
         }

         return (List)var1.oldHolders.invoke((Object)(Object)var1.manager.invoke((Object)(Object)var1.levelScheduler.invoke((ServerLevel)var0)));
      } catch (Throwable var3) {
         LOGGER.warn("SGVK D0317 {} {}", var0.m_46472_().m_135782_(), var3.toString());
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

   private record Loads(
      MethodHandle ticketLock,
      MethodHandle addTicket,
      MethodHandle removeTicket,
      MethodHandle processTickets,
      MethodHandle upgradeTarget,
      MethodHandle addConsumer,
      Object ticket
   ) {
   }
}
