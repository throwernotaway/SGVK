package mobius.sgvulkanite.paper;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.function.Consumer;
import mobius.sgvulkanite.platform.ServerThreads;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.TicketType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import org.jspecify.annotations.Nullable;

final class FoliaThreads implements ServerThreads.Backend {
   private static final String REGIONS = "io.papermc.paper.threadedregions.RegionizedServer";
   private final MethodHandle isTickThread;
   private final Object regions;
   private final MethodHandle addTask;
   private final Object taskQueue;
   private final MethodHandle queueTickTask;
   private final MethodHandle isTickThreadFor;
   private final MethodHandle scheduler;
   private final MethodHandle scheduleLoad;
   private final Object normal;

   private FoliaThreads(ClassLoader var1) throws ReflectiveOperationException {
      Lookup var2 = MethodHandles.publicLookup();
      Class var3 = Class.forName("ca.spottedleaf.moonrise.common.util.TickThread", false, var1);
      this.isTickThread = var2.findStatic(var3, "isTickThread", MethodType.methodType(boolean.class));
      Class var4 = Class.forName("io.papermc.paper.threadedregions.RegionizedServer", false, var1);
      this.regions = var4.getMethod("getInstance").invoke(null);
      this.addTask = var2.findVirtual(var4, "addTask", MethodType.methodType(void.class, Runnable.class));
      this.taskQueue = var4.getField("taskQueue").get(this.regions);
      this.queueTickTask = var2.findVirtual(
         this.taskQueue.getClass(),
         "queueTickTaskQueue",
         MethodType.methodType(
            Class.forName("ca.spottedleaf.concurrentutil.executor.PrioritisedExecutor$PrioritisedTask", false, var1),
            ServerLevel.class,
            int.class,
            int.class,
            Runnable.class
         )
      );
      this.isTickThreadFor = var2.findStatic(var3, "isTickThreadFor", MethodType.methodType(boolean.class, Level.class, int.class, int.class));
      Class var5 = Class.forName("ca.spottedleaf.moonrise.patches.chunk_system.level.ChunkSystemServerLevel", false, var1);
      Class var6 = Class.forName("ca.spottedleaf.moonrise.patches.chunk_system.scheduling.ChunkTaskScheduler", false, var1);
      Class var7 = Class.forName("ca.spottedleaf.concurrentutil.util.Priority", false, var1);
      this.scheduler = var2.findVirtual(var5, "moonrise$getChunkTaskScheduler", MethodType.methodType(var6));
      this.scheduleLoad = var2.findVirtual(
         var6, "scheduleChunkLoad", MethodType.methodType(void.class, int.class, int.class, ChunkStatus.class, boolean.class, var7, Consumer.class)
      );
      this.normal = var7.getField("NORMAL").get(null);
   }

   static boolean folia() {
      return FoliaThreads.class.getClassLoader().getResource("io.papermc.paper.threadedregions.RegionizedServer".replace('.', '/') + ".class") != null;
   }

   static FoliaThreads make() {
      try {
         return new FoliaThreads(FoliaThreads.class.getClassLoader());
      } catch (ReflectiveOperationException var1) {
         throw new IllegalStateException("Folia region scheduler changed", var1);
      }
   }

   @Override
   public boolean onTickThread(MinecraftServer var1) {
      try {
         return (boolean)this.isTickThread.invokeExact();
      } catch (Throwable var3) {
         throw new IllegalStateException(var3);
      }
   }

   @Override
   public void run(MinecraftServer var1, Runnable var2) {
      try {
         this.addTask.invoke((Object)this.regions, (Runnable)var2);
      } catch (Throwable var4) {
         throw new IllegalStateException(var4);
      }
   }

   @Override
   public boolean owns(ServerLevel var1, int var2, int var3) {
      try {
         return (boolean)this.isTickThreadFor.invoke((Level)var1, (int)var2, (int)var3);
      } catch (Throwable var5) {
         throw new IllegalStateException(var5);
      }
   }

   @Override
   public void loadFull(ServerLevel var1, int var2, int var3, TicketType var4, Consumer<@Nullable ChunkAccess> var5) {
      try {
         Object var6 = (Object)this.scheduler.invoke((ServerLevel)var1);
         this.scheduleLoad
            .invoke((Object)var6, (int)var2, (int)var3, (ChunkStatus)ChunkStatus.FULL, (boolean)true, (Object)this.normal, (Consumer)(var5::accept));
      } catch (Throwable var7) {
         var5.accept(null);
      }
   }

   @Override
   public void release(ServerLevel var1, int var2, int var3, TicketType var4) {
   }

   @Override
   public void runAt(ServerLevel var1, int var2, int var3, Runnable var4) {
      try {
         this.queueTickTask.invoke((Object)this.taskQueue, (ServerLevel)var1, (int)var2, (int)var3, (Runnable)var4);
      } catch (Throwable var6) {
         throw new IllegalStateException(var6);
      }
   }
}
