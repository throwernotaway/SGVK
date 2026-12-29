package mobius.sgvulkanite.pf1225590;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongListIterator;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.p3e22e553.CsjTOKJYhP;
import mobius.sgvulkanite.net.Multiplayer;
import net.minecraft.TracingExecutor;
import net.minecraft.server.level.GenerationChunkHolder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.StaticCache2D;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.UpgradeData;
import net.minecraft.world.level.chunk.status.ChunkDependencies;
import net.minecraft.world.level.chunk.status.ChunkPyramid;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.chunk.status.ChunkStep;
import net.minecraft.world.level.chunk.status.WorldGenContext;
import org.jspecify.annotations.Nullable;

public final class CoUFXitWzo {
   private static final ChunkStatus[] fDszTALmFh = new ChunkStatus[]{
      ChunkStatus.STRUCTURE_STARTS, ChunkStatus.STRUCTURE_REFERENCES, ChunkStatus.BIOMES, ChunkStatus.TERRAIN, ChunkStatus.FEATURES
   };
   private static final int fgfeotfOnh = fDszTALmFh.length - 1;
   private static final int BIOMES = 2;
   private static final int fBtZcnJlBo = 3;
   private final WorldGenContext fHfqpRzUyL;
   private final ServerLevel fpjwVdTMHt;
   private final ThreadPoolExecutor threads;
   private final AtomicLong fYwIFedUMc = new AtomicLong();
   private long foAQbNcEAm;
   private final int fDexyLMoWm;
   private final boolean fLMmhQbZHt;
   private int fcQykrLXdg;
   private final PriorityQueue<CoUFXitWzo.NEJlSThSmE> fpFiDhKGTG = new PriorityQueue<>(Comparator.comparingLong(var0 -> var0.fYNQxGQZSY));
   private final int fvutFzlqBc;
   private final ChunkStep[] foHTOYjloO = new ChunkStep[fDszTALmFh.length];
   private final int[] figTZEYUYi = new int[fDszTALmFh.length];
   private final int fBmsDiEaPr;
   private final int[] fOtfNsAYKp = new int[fDszTALmFh.length];
   private final Long2ObjectOpenHashMap<CoUFXitWzo.NEJlSThSmE> ftiRinlOCw = new Long2ObjectOpenHashMap();
   private final List<CoUFXitWzo.NkWlwRMiPD> fkmyFhPrbi = new ArrayList<>();
   private final long[] fLSSXNaxUV = new long[fDszTALmFh.length];
   private final int[] counts = new int[fDszTALmFh.length];
   private final long[] fqTpWPvtOg = new long[fDszTALmFh.length];
   private int fqYiqBNVWg;
   private final List<CoUFXitWzo.NkWlwRMiPD> ready = new ArrayList<>();
   private final Set<CoUFXitWzo.NEJlSThSmE> fIGNHZwbuB = ConcurrentHashMap.newKeySet();
   private final boolean fgrsscsymR;
   private static final ThreadLocal<int[]> fkYaiItKJh = ThreadLocal.withInitial(() -> new int[1]);
   private static final ThreadLocal<StructureManager> fityOLYrID = new ThreadLocal<>();
   public static final TracingExecutor fbVKYNzUNe = new TracingExecutor(new AbstractExecutorService() {
      @Override
      public void execute(Runnable var1) {
         var1.run();
      }

      @Override
      public void shutdown() {
      }

      @Override
      public List<Runnable> shutdownNow() {
         return List.of();
      }

      @Override
      public boolean isShutdown() {
         return false;
      }

      @Override
      public boolean isTerminated() {
         return false;
      }

      @Override
      public boolean awaitTermination(long var1, TimeUnit var3) {
         return true;
      }
   });
   private int fOEKhdTGUk;
   private CoUFXitWzo.NuNWMPWCbx fYScmSQyxt = (var0, var1x, var2x, var3x) -> var3x;
   private final List<Thread> flgzpAjiik = new CopyOnWriteArrayList<>();
   private long fpjLVVjgxW;

   public synchronized String mHTYrVEYsc(long var1) {
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < fDszTALmFh.length; var4++) {
         var3.append(var4 == 0 ? "" : " ").append(String.format(Locale.ROOT, "%.2f", (double)this.fqTpWPvtOg[var4] / Math.max(1L, var1)));
      }

      return var3.toString();
   }

   public CoUFXitWzo(ServerLevel var1, int var2, int var3) {
      this.fpjwVdTMHt = var1;
      AtomicInteger var4 = new AtomicInteger();
      this.threads = new ThreadPoolExecutor(var2, var2, 30L, TimeUnit.SECONDS, new PriorityBlockingQueue<>(), var2x -> {
         CoUFXitWzo.NFUDDYUleZ var3x = new CoUFXitWzo.NFUDDYUleZ(var2x, "SGVulkanite real terrain #" + var4.incrementAndGet());
         this.flgzpAjiik.add(var3x);
         var3x.setDaemon(true);
         var3x.setPriority(1);
         return var3x;
      });
      this.fvutFzlqBc = var3;
      this.fLMmhQbZHt = var1.getChunkSource().getGenerator().getClass().getName().startsWith("builderb0y.bigglobe.");
      this.fDexyLMoWm = this.fLMmhQbZHt ? Integer.getInteger("sgvulkanite.bigglobenoise", 1) : Runtime.getRuntime().availableProcessors();
      this.fHfqpRzUyL = new WorldGenContext(
         var1,
         var1.getChunkSource().getGenerator(),
         var1.getServer().getStructureTemplateManager(),
         var1.getChunkSource().getLightEngine(),
         var1.getServer(),
         var0 -> {}
      );
      ChunkStep var5 = ChunkPyramid.GENERATION_PYRAMID.getStepTo(ChunkStatus.FEATURES);
      int var6 = 0;
      this.fgrsscsymR = CsjTOKJYhP.on(var1.dimension());
      int var7 = this.fgrsscsymR ? CsjTOKJYhP.fsSUweTOuI : 0;

      for (int var8 = 0; var8 < fDszTALmFh.length; var8++) {
         this.foHTOYjloO[var8] = ChunkPyramid.GENERATION_PYRAMID.getStepTo(fDszTALmFh[var8]);
         this.figTZEYUYi[var8] = 1 + var7 + (var8 == fgfeotfOnh ? 0 : var5.getAccumulatedRadiusOf(fDszTALmFh[var8]));
         var6 = Math.max(var6, this.figTZEYUYi[var8] + this.foHTOYjloO[var8].accumulatedDependencies().getRadius());
      }

      this.fBmsDiEaPr = var6;

      for (int var13 = 0; var13 < fDszTALmFh.length; var13++) {
         ChunkDependencies var9 = this.foHTOYjloO[var13].accumulatedDependencies();

         for (int var10 = 0; var10 <= var9.getRadius(); var10++) {
            ChunkStatus var11 = var9.get(var10);

            for (int var12 = 0; var12 < fDszTALmFh.length; var12++) {
               if (fDszTALmFh[var12] == var11) {
                  this.fOtfNsAYKp[var12] = Math.max(this.fOtfNsAYKp[var12], var10);
               }
            }
         }
      }

      this.fOtfNsAYKp[fgfeotfOnh] = Math.max(this.fOtfNsAYKp[fgfeotfOnh], 2);
   }

   public static boolean myimGhGuDR() {
      return Thread.currentThread() instanceof CoUFXitWzo.NFUDDYUleZ;
   }

   public static CompletableFuture<ChunkAccess> mXvbdNPFsq(ChunkStep var0, WorldGenContext var1, StaticCache2D<GenerationChunkHolder> var2, ChunkAccess var3) {
      int[] var4 = fkYaiItKJh.get();
      var4[0]++;

      try {
         return var0.apply(var1, var2, var3);
      } finally {
         var4[0]--;
         if (var4[0] == 0) {
            fityOLYrID.remove();
         }
      }
   }

   public static boolean mYQXXjMfcI() {
      return fkYaiItKJh.get()[0] > 0;
   }

   public static void decorating(@Nullable StructureManager var0) {
      if (var0 == null) {
         fityOLYrID.remove();
      } else if (mYQXXjMfcI()) {
         fityOLYrID.set(var0);
      }
   }

   public static @Nullable StructureManager structuresWhileStepping() {
      return mYQXXjMfcI() ? fityOLYrID.get() : null;
   }

   public void mRwbCFwCcA(int var1) {
      int var2 = this.threads.getCorePoolSize();
      if (var1 < var2) {
         this.threads.setCorePoolSize(var1);
         this.threads.setMaximumPoolSize(var1);
      } else if (var1 > var2) {
         this.threads.setMaximumPoolSize(var1);
         this.threads.setCorePoolSize(var1);
      }
   }

   public Executor mJOWryUCSH() {
      return var1 -> this.threads.execute(new CoUFXitWzo.NfACrlQWmq(Long.MIN_VALUE, 0, this.fYwIFedUMc.incrementAndGet(), var1, null));
   }

   public void mpOBUiGqiK() {
      this.threads.shutdownNow();
   }

   public CompletableFuture<Long2ObjectOpenHashMap<ProtoChunk>> mllVRhnThw(int var1, int var2, int var3) {
      return this.mTEcQBxOFx(var1, var2, var3, (var0, var1x) -> true);
   }

   public CompletableFuture<Long2ObjectOpenHashMap<ProtoChunk>> mTEcQBxOFx(int var1, int var2, int var3, CoUFXitWzo.NMqjycsfpS var4) {
      int var5 = var3 + 2 * this.fBmsDiEaPr;
      int[] var6 = new int[var5 * var5];
      Arrays.fill(var6, Integer.MAX_VALUE);
      IntArrayList var7 = new IntArrayList();

      for (int var8 = 0; var8 < var3; var8++) {
         for (int var9 = 0; var9 < var3; var9++) {
            if (var4.test(var1 + var8, var2 + var9)) {
               int var10 = (var9 + this.fBmsDiEaPr) * var5 + var8 + this.fBmsDiEaPr;
               var6[var10] = 0;
               var7.add(var10);
            }
         }
      }

      for (int var19 = 0; var19 < var7.size(); var19++) {
         int var21 = var7.getInt(var19);
         int var22 = var6[var21] + 1;
         if (var22 <= this.fBmsDiEaPr) {
            int var11 = var21 % var5;
            int var12 = var21 / var5;

            for (int var13 = -1; var13 <= 1; var13++) {
               for (int var14 = -1; var14 <= 1; var14++) {
                  int var15 = var11 + var13;
                  int var16 = var12 + var14;
                  if (var15 >= 0 && var16 >= 0 && var15 < var5 && var16 < var5 && var6[var16 * var5 + var15] > var22) {
                     var6[var16 * var5 + var15] = var22;
                     var7.add(var16 * var5 + var15);
                  }
               }
            }
         }
      }

      CoUFXitWzo.NkWlwRMiPD var20;
      synchronized (this) {
         long var23 = this.foAQbNcEAm++;
         var20 = new CoUFXitWzo.NkWlwRMiPD(var1, var2, var3, var23);
         var20.fFGYkNXJUp = this.fYScmSQyxt.of(var1, var2, var3, var23);
         var20.distance = var6;

         for (int var24 = 0; var24 < var6.length; var24++) {
            int var26 = var6[var24];
            if (var26 != Integer.MAX_VALUE) {
               CoUFXitWzo.NEJlSThSmE var27 = this.mDkGNddAGh(var1 - this.fBmsDiEaPr + var24 % var5, var2 - this.fBmsDiEaPr + var24 / var5);
               this.mBelebRvxI(var27, var26, var20);
               if (var26 <= 1) {
                  var20.chunks.add(ChunkPos.pack(var27.x, var27.z));
                  if (!var27.done()) {
                     var27.foLXVwHnkz.add(var20);
                     var20.fpADajBzYA++;
                  }
               }
            }
         }

         this.fkmyFhPrbi.add(var20);
         if (var20.fpADajBzYA == 0) {
            this.ready.add(var20);
         }

         for (int var25 = 0; var25 < var6.length; var25++) {
            if (var6[var25] != Integer.MAX_VALUE) {
               this.mvtjzmjzsT(
                  (CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw.get(ChunkPos.pack(var1 - this.fBmsDiEaPr + var25 % var5, var2 - this.fBmsDiEaPr + var25 / var5))
               );
            }
         }
      }

      this.maGCNapbnN();
      return var20.fQWVRoangI;
   }

   private void mBelebRvxI(CoUFXitWzo.NEJlSThSmE var1, int var2, CoUFXitWzo.NkWlwRMiPD var3) {
      for (int var4 = fDszTALmFh.length - 1; var4 >= 0; var4--) {
         if (var2 <= this.figTZEYUYi[var4]) {
            var1.fxTJEKxfJQ = Math.max(var1.fxTJEKxfJQ, var4);
            var1.fumrDxtqyh = Math.min(var1.fumrDxtqyh, var3.fgpsVdKTjS);
            var1.fYNQxGQZSY = Math.min(var1.fYNQxGQZSY, var3.fFGYkNXJUp);
            return;
         }
      }
   }

   private CoUFXitWzo.NEJlSThSmE mDkGNddAGh(int var1, int var2) {
      long var3 = ChunkPos.pack(var1, var2);
      CoUFXitWzo.NEJlSThSmE var5 = (CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw.get(var3);
      if (var5 == null) {
         var5 = new CoUFXitWzo.NEJlSThSmE(
            var1,
            var2,
            new CJhtKGBxko.NQZbhlQrVm(
               new ProtoChunk(new ChunkPos(var1, var2), UpgradeData.EMPTY, this.fpjwVdTMHt, this.fpjwVdTMHt.palettedContainerFactory(), null)
            )
         );
         this.ftiRinlOCw.put(var3, var5);
      }

      return var5;
   }

   private void mULBAJqxro(CoUFXitWzo.NEJlSThSmE var1, long var2, int var4) {
      if (var2 < var1.fYNQxGQZSY && var4 <= 64) {
         var1.fYNQxGQZSY = var2;
         CoUFXitWzo.NfACrlQWmq var5 = var1.fJlJeXfydW;
         if (var1.running >= 0 && var1.on == null && var5 != null && this.threads.getQueue().remove(var5)) {
            CoUFXitWzo.NfACrlQWmq var6 = new CoUFXitWzo.NfACrlQWmq(var2, var5.step, var5.serial, var5.run, var1);
            var1.fJlJeXfydW = var6;
            this.threads.execute(var6);
         }

         if (var1.fVUteYuHJD && this.fpFiDhKGTG.remove(var1)) {
            this.fpFiDhKGTG.add(var1);
         }

         if (var1.running < 0) {
            CoUFXitWzo.NEJlSThSmE var7 = this.mdHzjZcDcF(var1);
            if (var7 != null) {
               this.mULBAJqxro(var7, var2, var4 + 1);
            }
         }
      }
   }

   private static boolean mVNLDahxLL(CoUFXitWzo.NEJlSThSmE var0, CoUFXitWzo.NEJlSThSmE var1, int var2, int var3) {
      return var0.fumrDxtqyh != var1.fumrDxtqyh ? var0.fumrDxtqyh < var1.fumrDxtqyh : var3 < 0 || var3 == 0 && var2 < 0;
   }

   private void mvtjzmjzsT(CoUFXitWzo.NEJlSThSmE var1) {
      if (var1.running < 0 && !var1.failed) {
         int var2 = var1.mVPAzdAxnP() + 1;
         if (var2 <= var1.fxTJEKxfJQ) {
            ChunkStep var3 = this.foHTOYjloO[var2];
            ChunkDependencies var4 = var3.accumulatedDependencies();
            int var5 = var4.getRadius();
            CoUFXitWzo.NEJlSThSmE var6 = var1.faZgWzzfMg;
            if (var6 != null && !var6.failed && var6.mVPAzdAxnP() < var1.fzLVcOuaWz && this.ftiRinlOCw.get(ChunkPos.pack(var6.x, var6.z)) == var6) {
               this.mULBAJqxro(var6, var1.fYNQxGQZSY, 0);
            } else {
               var1.faZgWzzfMg = null;

               for (int var7 = -var5; var7 <= var5; var7++) {
                  for (int var8 = -var5; var8 <= var5; var8++) {
                     CoUFXitWzo.NEJlSThSmE var9 = (CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw.get(ChunkPos.pack(var1.x + var7, var1.z + var8));
                     if (var9 == null) {
                        return;
                     }

                     if (var9.failed) {
                        this.mgobwvNbZL(var1, null);
                        return;
                     }

                     ChunkStatus var10 = var4.get(Math.max(Math.abs(var7), Math.abs(var8)));
                     if (!var9.fKQpxRdrNI.chunk.getPersistedStatus().isOrAfter(var10)) {
                        var1.faZgWzzfMg = var9;
                        var1.fzLVcOuaWz = var10.getIndex() - ChunkStatus.STRUCTURE_STARTS.getIndex();
                        this.mULBAJqxro(var9, var1.fYNQxGQZSY, 0);
                        return;
                     }
                  }
               }

               if (var2 == fgfeotfOnh) {
                  for (int var12 = -2; var12 <= 2; var12++) {
                     for (int var14 = -2; var14 <= 2; var14++) {
                        CoUFXitWzo.NEJlSThSmE var16 = (var12 | var14) == 0
                           ? null
                           : (CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw.get(ChunkPos.pack(var1.x + var12, var1.z + var14));
                        if (var16 != null) {
                           if (var16.running == fgfeotfOnh) {
                              return;
                           }

                           boolean var17 = this.fgrsscsymR
                              ? CsjTOKJYhP.mNJXnSJTvm(var16.x, var16.z) < CsjTOKJYhP.mNJXnSJTvm(var1.x, var1.z)
                              : mVNLDahxLL(var16, var1, var12, var14);
                           if (var17 && var16.fxTJEKxfJQ >= fgfeotfOnh && !var16.done()) {
                              this.mULBAJqxro(var16, var1.fYNQxGQZSY, 0);
                              return;
                           }
                        }
                     }
                  }
               }

               if (var2 == 3) {
                  if (this.fcQykrLXdg >= this.fDexyLMoWm) {
                     if (!var1.fVUteYuHJD) {
                        var1.fVUteYuHJD = true;
                        this.fpFiDhKGTG.add(var1);
                     }

                     return;
                  }

                  this.fcQykrLXdg++;
               }

               var1.running = var2;
               StaticCache2D var13 = StaticCache2D.create(
                  var1.x, var1.z, var5, (var1x, var2x) -> ((CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw.get(ChunkPos.pack(var1x, var2x))).fKQpxRdrNI
               );

               try {
                  CoUFXitWzo.NfACrlQWmq var15 = new CoUFXitWzo.NfACrlQWmq(
                     var1.fYNQxGQZSY, var2, this.fYwIFedUMc.incrementAndGet(), () -> this.maDYcskNqM(var1, var3, var2, var13), var1
                  );
                  var1.fJlJeXfydW = var15;
                  this.threads.execute(var15);
               } catch (RejectedExecutionException var11) {
                  var1.running = -1;
               }
            }
         }
      }
   }

   private void maDYcskNqM(CoUFXitWzo.NEJlSThSmE var1, ChunkStep var2, int var3, StaticCache2D<GenerationChunkHolder> var4) {
      long var5 = System.nanoTime();
      var1.fAhBpgOiyO = var5;
      var1.on = Thread.currentThread();
      this.fIGNHZwbuB.add(var1);

      CompletableFuture var7;
      try {
         var7 = mXvbdNPFsq(var2, this.fHfqpRzUyL, var4, var1.fKQpxRdrNI.chunk);
      } catch (RuntimeException | LinkageError var11) {
         this.mOdfaFKWiw(var1, var3, var5, var11);
         return;
      }

      if (var3 == 3 && this.fLMmhQbZHt) {
         RuntimeException var8 = null;

         try {
            var7.join();
         } catch (RuntimeException var10) {
            var8 = var10;
         }

         this.mOdfaFKWiw(var1, var3, var5, var8);
      } else {
         var7.whenComplete((var5x, var6) -> this.mOdfaFKWiw(var1, var3, var5, var6));
      }
   }

   private void mOdfaFKWiw(CoUFXitWzo.NEJlSThSmE var1, int var2, long var3, Throwable var5) {
      try {
         this.done(var1, var2, var3, var5);
      } catch (RuntimeException | LinkageError var7) {
         if (this.fOEKhdTGUk++ < 5) {
            Multiplayer.LOGGER.warn("SGVK D0210 {} {} {}", new Object[]{var1.x, var1.z, fDszTALmFh[var2].getName(), var7});
         }

         this.maGCNapbnN();
      }
   }

   private void done(CoUFXitWzo.NEJlSThSmE var1, int var2, long var3, Throwable var5) {
      var1.on = null;
      var1.fJlJeXfydW = null;
      this.fIGNHZwbuB.remove(var1);
      synchronized (this) {
         this.fLSSXNaxUV[var2] = this.fLSSXNaxUV[var2] + (System.nanoTime() - var3);
         this.counts[var2]++;
         this.fqTpWPvtOg[var2]++;
         var1.running = -1;
         if (var5 != null) {
            this.mgobwvNbZL(var1, var5 instanceof CompletionException && var5.getCause() != null ? var5.getCause() : var5);
         }

         if (var1.done()) {
            this.mZHNKRnPtG(var1);
         }

         if (var2 == 3) {
            this.fcQykrLXdg--;
            this.mptdcEhxua();
         }

         int var7 = var5 != null ? this.fBmsDiEaPr : this.fOtfNsAYKp[var2];

         for (int var8 = -var7; var8 <= var7; var8++) {
            for (int var9 = -var7; var9 <= var7; var9++) {
               CoUFXitWzo.NEJlSThSmE var10 = (CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw.get(ChunkPos.pack(var1.x + var8, var1.z + var9));
               if (var10 != null) {
                  this.mvtjzmjzsT(var10);
               }
            }
         }
      }

      this.maGCNapbnN();
   }

   private void mptdcEhxua() {
      while (this.fcQykrLXdg < this.fDexyLMoWm && !this.fpFiDhKGTG.isEmpty()) {
         CoUFXitWzo.NEJlSThSmE var1 = this.fpFiDhKGTG.poll();
         var1.fVUteYuHJD = false;
         this.mvtjzmjzsT(var1);
      }
   }

   public synchronized void mNtzqSeMfK(CoUFXitWzo.NuNWMPWCbx var1) {
      this.fYScmSQyxt = var1;

      for (CoUFXitWzo.NkWlwRMiPD var3 : this.fkmyFhPrbi) {
         var3.fFGYkNXJUp = var1.of(var3.fhgNRiMHAM, var3.fuEkqfhfaz, var3.fieNFOoNIE, var3.fgpsVdKTjS);
      }

      ObjectIterator var7 = this.ftiRinlOCw.values().iterator();

      while (var7.hasNext()) {
         CoUFXitWzo.NEJlSThSmE var10 = (CoUFXitWzo.NEJlSThSmE)var7.next();
         var10.fYNQxGQZSY = Long.MAX_VALUE;
      }

      for (CoUFXitWzo.NkWlwRMiPD var11 : this.fkmyFhPrbi) {
         for (int var4 = var11.fhgNRiMHAM - this.fBmsDiEaPr; var4 < var11.fhgNRiMHAM + var11.fieNFOoNIE + this.fBmsDiEaPr; var4++) {
            for (int var5 = var11.fuEkqfhfaz - this.fBmsDiEaPr; var5 < var11.fuEkqfhfaz + var11.fieNFOoNIE + this.fBmsDiEaPr; var5++) {
               CoUFXitWzo.NEJlSThSmE var6 = (CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw.get(ChunkPos.pack(var4, var5));
               if (var6 != null && var6.fYNQxGQZSY > var11.fFGYkNXJUp) {
                  var6.fYNQxGQZSY = var11.fFGYkNXJUp;
               }
            }
         }
      }

      ArrayList var9 = new ArrayList();
      this.threads.getQueue().drainTo(var9);

      for (Runnable var14 : var9) {
         CoUFXitWzo.NfACrlQWmq var16 = (CoUFXitWzo.NfACrlQWmq)var14;
         CoUFXitWzo.NEJlSThSmE var18 = var16.node;
         if (var18 != null && var18.fJlJeXfydW == var16) {
            var16 = new CoUFXitWzo.NfACrlQWmq(var18.fYNQxGQZSY, var16.step, var16.serial, var16.run, var18);
            var18.fJlJeXfydW = var16;
         }

         this.threads.execute(var16);
      }

      ArrayList var13 = new ArrayList<>(this.fpFiDhKGTG);
      this.fpFiDhKGTG.clear();
      this.fpFiDhKGTG.addAll(var13);
      ObjectIterator var15 = this.ftiRinlOCw.values().iterator();

      while (var15.hasNext()) {
         CoUFXitWzo.NEJlSThSmE var17 = (CoUFXitWzo.NEJlSThSmE)var15.next();
         CoUFXitWzo.NEJlSThSmE var19 = var17.running < 0 ? this.mdHzjZcDcF(var17) : null;
         if (var19 != null) {
            this.mULBAJqxro(var19, var17.fYNQxGQZSY, 0);
         }
      }
   }

   public Long2ObjectOpenHashMap<ProtoChunk> cancel(CompletableFuture<Long2ObjectOpenHashMap<ProtoChunk>> var1) {
      Long2ObjectOpenHashMap var2 = new Long2ObjectOpenHashMap();
      CoUFXitWzo.NkWlwRMiPD var3 = null;
      synchronized (this) {
         for (CoUFXitWzo.NkWlwRMiPD var6 : this.fkmyFhPrbi) {
            if (var6.fQWVRoangI == var1) {
               var3 = var6;
            }
         }

         if (var3 == null) {
            return var2;
         }

         this.fkmyFhPrbi.remove(var3);
         this.ready.remove(var3);
         LongListIterator var12 = var3.chunks.iterator();

         while (var12.hasNext()) {
            long var15 = (Long)var12.next();
            CoUFXitWzo.NEJlSThSmE var8 = (CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw.get(var15);
            if (var8 != null) {
               var8.foLXVwHnkz.remove(var3);
               if (var8.done()) {
                  var2.put(var15, var8.fKQpxRdrNI.chunk);
               }
            }
         }

         ObjectIterator var13 = this.ftiRinlOCw.values().iterator();

         while (var13.hasNext()) {
            CoUFXitWzo.NEJlSThSmE var16 = (CoUFXitWzo.NEJlSThSmE)var13.next();
            var16.fxTJEKxfJQ = -1;
         }

         for (CoUFXitWzo.NkWlwRMiPD var7 : this.fkmyFhPrbi) {
            int var14 = var7.fieNFOoNIE + 2 * this.fBmsDiEaPr;

            for (int var20 = 0; var20 < var7.distance.length; var20++) {
               CoUFXitWzo.NEJlSThSmE var9 = var7.distance[var20] == Integer.MAX_VALUE
                  ? null
                  : (CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw
                     .get(ChunkPos.pack(var7.fhgNRiMHAM - this.fBmsDiEaPr + var20 % var14, var7.fuEkqfhfaz - this.fBmsDiEaPr + var20 / var14));
               if (var9 != null) {
                  this.mBelebRvxI(var9, var7.distance[var20], var7);
               }
            }
         }

         ObjectIterator var18 = this.ftiRinlOCw.values().iterator();

         while (var18.hasNext()) {
            CoUFXitWzo.NEJlSThSmE var19 = (CoUFXitWzo.NEJlSThSmE)var18.next();
            if (var19.mVPAzdAxnP() + 1 > var19.fxTJEKxfJQ) {
               if (var19.fVUteYuHJD && this.fpFiDhKGTG.remove(var19)) {
                  var19.fVUteYuHJD = false;
               }

               CoUFXitWzo.NfACrlQWmq var21 = var19.fJlJeXfydW;
               if (var19.running >= 0 && var19.on == null && var21 != null && this.threads.getQueue().remove(var21)) {
                  if (var19.running == 3) {
                     this.fcQykrLXdg--;
                  }

                  var19.running = -1;
                  var19.fJlJeXfydW = null;
               }
            }
         }

         this.mptdcEhxua();
      }

      this.maGCNapbnN();
      var3.fQWVRoangI.complete(var2);
      return var2;
   }

   private void maGCNapbnN() {
      ArrayList var1;
      synchronized (this) {
         if (this.ready.isEmpty()) {
            return;
         }

         var1 = new ArrayList<>(this.ready);
         this.ready.clear();
      }

      for (CoUFXitWzo.NkWlwRMiPD var3 : var1) {
         this.mpMohGIiRC(var3);
      }
   }

   private void mgobwvNbZL(CoUFXitWzo.NEJlSThSmE var1, Throwable var2) {
      if (!var1.failed) {
         var1.failed = true;
         if (var2 != null && this.fqYiqBNVWg++ < 5) {
            Multiplayer.LOGGER.warn("SGVK D0211 {} {}", new Object[]{var1.x, var1.z, var2});
         }

         this.mZHNKRnPtG(var1);
      }
   }

   private void mZHNKRnPtG(CoUFXitWzo.NEJlSThSmE var1) {
      for (CoUFXitWzo.NkWlwRMiPD var3 : var1.foLXVwHnkz) {
         if (--var3.fpADajBzYA == 0) {
            this.ready.add(var3);
         }
      }

      var1.foLXVwHnkz.clear();
   }

   private void mpMohGIiRC(CoUFXitWzo.NkWlwRMiPD var1) {
      Long2ObjectOpenHashMap var2 = new Long2ObjectOpenHashMap();
      synchronized (this) {
         LongListIterator var4 = var1.chunks.iterator();

         while (var4.hasNext()) {
            long var5 = (Long)var4.next();
            CoUFXitWzo.NEJlSThSmE var7 = (CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw.get(var5);
            if (var7 != null) {
               var2.put(var5, var7.fKQpxRdrNI.chunk);
            }
         }

         this.fkmyFhPrbi.remove(var1);
      }

      var1.fQWVRoangI.complete(var2);
   }

   public synchronized void mzHxOFfSRv(int var1, int var2) {
      this.mWOodGMwXV(var1, var2, (var0, var1x) -> false);
   }

   public synchronized void mWOodGMwXV(int var1, int var2, CoUFXitWzo.NMqjycsfpS var3) {
      LongArrayList var4 = new LongArrayList();
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      ObjectIterator var7 = this.ftiRinlOCw.long2ObjectEntrySet().iterator();

      while (var7.hasNext()) {
         Entry var8 = (Entry)var7.next();
         CoUFXitWzo.NEJlSThSmE var9 = (CoUFXitWzo.NEJlSThSmE)var8.getValue();
         if (var9.running < 0 && var9.foLXVwHnkz.isEmpty() && (var9.failed || var9.mVPAzdAxnP() >= var9.fxTJEKxfJQ)) {
            boolean var10 = false;

            for (CoUFXitWzo.NkWlwRMiPD var12 : this.fkmyFhPrbi) {
               var10 |= var12.mTTcbxTHNq(var9.x, var9.z);
            }

            if (!var10) {
               if (var9.done() && this.mincsgWNOM(var9, var3)) {
                  var4.add(var8.getLongKey());
               } else {
                  long var15 = Math.max(Math.abs(var9.x - var1), Math.abs(var9.z - var2));
                  (var9.mVPAzdAxnP() >= 3 ? var5 : var6).add(new long[]{var15, var8.getLongKey()});
               }
            }
         }
      }

      LongListIterator var13 = var4.iterator();

      while (var13.hasNext()) {
         long var14 = (Long)var13.next();
         this.ftiRinlOCw.remove(var14);
      }

      this.mrNaBlZRaP(var5, this.fvutFzlqBc);
      this.mrNaBlZRaP(var6, this.fvutFzlqBc * 3);
   }

   private boolean mincsgWNOM(CoUFXitWzo.NEJlSThSmE var1, CoUFXitWzo.NMqjycsfpS var2) {
      for (int var3 = -2; var3 <= 2; var3++) {
         for (int var4 = -2; var4 <= 2; var4++) {
            CoUFXitWzo.NEJlSThSmE var5 = (CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw.get(ChunkPos.pack(var1.x + var3, var1.z + var4));
            if (var5 == null ? !var2.test(var1.x + var3, var1.z + var4) : !var5.done()) {
               return false;
            }
         }
      }

      return true;
   }

   private void mrNaBlZRaP(List<long[]> var1, int var2) {
      if (var1.size() > var2) {
         var1.sort((var0, var1x) -> Long.compare(var0[0], var1x[0]));

         for (int var3 = 0; var3 < var1.size() - var2; var3++) {
            this.ftiRinlOCw.remove(((long[])var1.get(var3))[1]);
         }
      }
   }

   public synchronized String state() {
      int[] var1 = new int[fDszTALmFh.length];
      int[] var2 = new int[fDszTALmFh.length];
      int var3 = 0;
      int var4 = 0;
      byte var5 = 0;
      ObjectIterator var6 = this.ftiRinlOCw.values().iterator();

      while (var6.hasNext()) {
         CoUFXitWzo.NEJlSThSmE var7 = (CoUFXitWzo.NEJlSThSmE)var6.next();
         if (var7.running >= 0) {
            var1[var7.running]++;
         } else {
            int var8 = var7.mVPAzdAxnP() + 1;
            if (var7.failed || var8 > var7.fxTJEKxfJQ) {
               var5 += var7.fxTJEKxfJQ >= 0 ? 1 : 0;
            } else if (var7.faZgWzzfMg != null) {
               var2[var8]++;
            } else if (var8 == fgfeotfOnh) {
               var3++;
            } else {
               var4++;
            }
         }
      }

      StringBuilder var9 = new StringBuilder("running");

      for (int var10 = 0; var10 < fDszTALmFh.length; var10++) {
         var9.append(' ').append(var1[var10]);
      }

      var9.append(", waiting on a neighbour");

      for (int var11 = 0; var11 < fDszTALmFh.length; var11++) {
         var9.append(' ').append(var2[var11]);
      }

      return var9.append(", on features before ")
         .append(var3)
         .append(", ready but not started ")
         .append(var4)
         .append(", done ")
         .append(var5)
         .append(", areas ")
         .append(this.fkmyFhPrbi.size())
         .toString();
   }

   public synchronized String mzXhjYAoMP(int var1, int var2, int var3) {
      TreeMap var4 = new TreeMap();

      for (CoUFXitWzo.NkWlwRMiPD var6 : this.fkmyFhPrbi) {
         if (var6.fhgNRiMHAM == var1 && var6.fuEkqfhfaz == var2 && var6.fieNFOoNIE == var3) {
            StringBuilder var7 = new StringBuilder();
            int var8 = 0;
            LongListIterator var9 = var6.chunks.iterator();

            while (var9.hasNext()) {
               long var10 = (Long)var9.next();
               CoUFXitWzo.NEJlSThSmE var12 = (CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw.get(var10);
               if (var12 == null) {
                  var7.append(" gone ").append(ChunkPos.getX(var10)).append(' ').append(ChunkPos.getZ(var10));
               } else if (var12.foLXVwHnkz.contains(var6) && var8++ < 4) {
                  var7.append(" held by ")
                     .append(var12.x)
                     .append(' ')
                     .append(var12.z)
                     .append(' ')
                     .append(this.mVspuWTxQY(var12))
                     .append(var12.done() ? " done" : "");
               }
            }

            var4.put("area remaining " + var6.fpADajBzYA + ", " + var8 + " hold it" + var7, 1);
         }
      }

      for (int var15 = var1 - 1; var15 < var1 + var3 + 1; var15++) {
         for (int var17 = var2 - 1; var17 < var2 + var3 + 1; var17++) {
            CoUFXitWzo.NEJlSThSmE var20 = (CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw.get(ChunkPos.pack(var15, var17));
            if (var20 == null) {
               var4.merge("gone", 1, Integer::sum);
            } else if (!var20.done()) {
               String var23 = var20.running >= 0
                  ? "running " + fDszTALmFh[var20.running].getName()
                  : (
                     var20.faZgWzzfMg != null
                        ? "waits on a neighbour for " + fDszTALmFh[var20.mVPAzdAxnP() + 1].getName()
                        : (
                           var20.fVUteYuHJD
                              ? "in line for noise"
                              : "at " + fDszTALmFh[Math.max(0, var20.mVPAzdAxnP())].getName() + " target " + var20.fxTJEKxfJQ
                        )
                  );
               var4.merge(var23, 1, Integer::sum);
            }
         }
      }

      CoUFXitWzo.NEJlSThSmE var16 = null;

      for (int var18 = var2 - 1; var18 < var2 + var3 + 1 && var16 == null; var18++) {
         for (int var21 = var1 - 1; var21 < var1 + var3 + 1 && var16 == null; var21++) {
            CoUFXitWzo.NEJlSThSmE var24 = (CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw.get(ChunkPos.pack(var21, var18));
            if (var24 != null && !var24.done()) {
               var16 = var24;
            }
         }
      }

      StringBuilder var19 = new StringBuilder();
      CoUFXitWzo.NEJlSThSmE var22 = var16;
      CoUFXitWzo.NEJlSThSmE var25 = null;
      int var26 = 0;

      for (Set var27 = Collections.newSetFromMap(new IdentityHashMap()); var22 != null && var27.add(var22); var26++) {
         if (var26 < 3) {
            var19.append(" > ").append(var22.x).append(' ').append(var22.z).append(' ').append(this.mVspuWTxQY(var22));
         }

         var25 = var22;
         var22 = this.mdHzjZcDcF(var22);
      }

      if (var22 != null) {
         var19.append(" ... a loop after ").append(var26).append(" at ").append(var22.x).append(' ').append(var22.z);
      } else if (var25 != null) {
         var19.append(" ... ")
            .append(var26)
            .append(" in all, the last ")
            .append(var25.x)
            .append(' ')
            .append(var25.z)
            .append(' ')
            .append(this.mVspuWTxQY(var25));
         if (var25.running >= 0) {
            Thread var11 = var25.on;
            if (var11 == null) {
               var19.append(", its step still waits in the queue (")
                  .append(this.threads.getQueue().size())
                  .append(" queued, ")
                  .append(this.threads.getActiveCount())
                  .append(" threads busy)");
            } else {
               StackTraceElement[] var31 = var11.getStackTrace();
               var19.append(", running on ").append(var11.getName()).append(":");

               for (int var13 = 0; var13 < Math.min(14, var31.length); var13++) {
                  var19.append(" < ")
                     .append(var31[var13].getClassName().substring(var31[var13].getClassName().lastIndexOf(46) + 1))
                     .append('.')
                     .append(var31[var13].getMethodName());
               }
            }
         }

         int var28 = var25.running;
         this.mvtjzmjzsT(var25);
         var19.append(
            var25.running >= 0 && var28 < 0
               ? ", started it now"
               : ", it does not start: blocker "
                  + (
                     var25.faZgWzzfMg == null
                        ? "none"
                        : var25.faZgWzzfMg.x
                           + " "
                           + var25.faZgWzzfMg.z
                           + " "
                           + this.mVspuWTxQY(var25.faZgWzzfMg)
                           + " same node "
                           + (this.ftiRinlOCw.get(ChunkPos.pack(var25.faZgWzzfMg.x, var25.faZgWzzfMg.z)) == var25.faZgWzzfMg)
                  )
         );
      }

      for (int var29 = var1 - this.fBmsDiEaPr; var29 < var1 + var3 + this.fBmsDiEaPr; var29++) {
         for (int var32 = var2 - this.fBmsDiEaPr; var32 < var2 + var3 + this.fBmsDiEaPr; var32++) {
            CoUFXitWzo.NEJlSThSmE var34 = (CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw.get(ChunkPos.pack(var29, var32));
            if (var34 != null) {
               this.mvtjzmjzsT(var34);
            }
         }
      }

      StringBuilder var30 = new StringBuilder();

      for (CoUFXitWzo.NEJlSThSmE var35 : this.fIGNHZwbuB) {
         Thread var14 = var35.on;
         var30.append(" | ")
            .append(var35.x)
            .append(' ')
            .append(var35.z)
            .append(' ')
            .append(var35.running < 0 ? "?" : fDszTALmFh[var35.running].getName())
            .append(' ')
            .append((System.nanoTime() - var35.fAhBpgOiyO) / 1000000000L)
            .append(" s on ")
            .append(var14 == null ? "-" : var14.getName());
      }

      return var4 + ", the first waits:" + var19 + ", running now:" + var30;
   }

   private String mVspuWTxQY(CoUFXitWzo.NEJlSThSmE var1) {
      int var2 = var1.mVPAzdAxnP() + 1;
      return "("
         + (
            var1.done()
               ? "done"
               : (
                  var1.running >= 0
                     ? "running " + var1.running
                     : "at " + var1.mVPAzdAxnP() + " target " + var1.fxTJEKxfJQ + (var1.fVUteYuHJD ? " in noise line" : "") + (var1.failed ? " failed" : "")
               )
         )
         + ", order "
         + var1.fumrDxtqyh
         + ")";
   }

   private CoUFXitWzo.NEJlSThSmE mdHzjZcDcF(CoUFXitWzo.NEJlSThSmE var1) {
      if (!var1.done() && var1.running < 0) {
         int var2 = var1.mVPAzdAxnP() + 1;
         if (var2 > var1.fxTJEKxfJQ) {
            return null;
         }

         ChunkDependencies var3 = this.foHTOYjloO[var2].accumulatedDependencies();
         int var4 = var3.getRadius();

         for (int var5 = -var4; var5 <= var4; var5++) {
            for (int var6 = -var4; var6 <= var4; var6++) {
               CoUFXitWzo.NEJlSThSmE var7 = (CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw.get(ChunkPos.pack(var1.x + var5, var1.z + var6));
               if (var7 == null) {
                  return null;
               }

               if (!var7.fKQpxRdrNI.chunk.getPersistedStatus().isOrAfter(var3.get(Math.max(Math.abs(var5), Math.abs(var6))))) {
                  return var7;
               }
            }
         }

         if (var2 == fgfeotfOnh) {
            for (int var8 = -2; var8 <= 2; var8++) {
               for (int var9 = -2; var9 <= 2; var9++) {
                  CoUFXitWzo.NEJlSThSmE var10 = (var8 | var9) == 0
                     ? null
                     : (CoUFXitWzo.NEJlSThSmE)this.ftiRinlOCw.get(ChunkPos.pack(var1.x + var8, var1.z + var9));
                  if (var10 != null && (var10.running == fgfeotfOnh || mVNLDahxLL(var10, var1, var8, var9) && var10.fxTJEKxfJQ >= fgfeotfOnh && !var10.done())) {
                     return var10;
                  }
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public long mRVfxgsFBt() {
      ThreadMXBean var1 = ManagementFactory.getThreadMXBean();
      long var2 = 0L;

      for (Thread var5 : this.flgzpAjiik) {
         long var6 = var1.getThreadCpuTime(var5.threadId());
         var2 += Math.max(0L, var6);
      }

      return var2 / 1000000L + this.fpjLVVjgxW;
   }

   public synchronized int chunks() {
      return this.ftiRinlOCw.size();
   }

   public synchronized String mJQudfSoTj() {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < fDszTALmFh.length; var2++) {
         var1.append(
            String.format(
               Locale.ROOT,
               "%s %.1f ms (%d), ",
               fDszTALmFh[var2].getName().replace("minecraft:", ""),
               this.counts[var2] == 0 ? 0.0 : this.fLSSXNaxUV[var2] / 1000000.0 / this.counts[var2],
               this.counts[var2]
            )
         );
         this.fLSSXNaxUV[var2] = 0L;
         this.counts[var2] = 0;
      }

      return var1.toString();
   }

   private static final class NEJlSThSmE {
      final int x;
      final int z;
      final CJhtKGBxko.NQZbhlQrVm fKQpxRdrNI;
      int fxTJEKxfJQ = -1;
      long fumrDxtqyh = Long.MAX_VALUE;
      long fYNQxGQZSY = Long.MAX_VALUE;
      CoUFXitWzo.NfACrlQWmq fJlJeXfydW;
      int running = -1;
      boolean failed;
      boolean fVUteYuHJD;
      volatile Thread on;
      volatile long fAhBpgOiyO;
      CoUFXitWzo.NEJlSThSmE faZgWzzfMg;
      int fzLVcOuaWz;
      final List<CoUFXitWzo.NkWlwRMiPD> foLXVwHnkz = new ArrayList<>(1);

      NEJlSThSmE(int var1, int var2, CJhtKGBxko.NQZbhlQrVm var3) {
         this.x = var1;
         this.z = var2;
         this.fKQpxRdrNI = var3;
      }

      int mVPAzdAxnP() {
         return this.fKQpxRdrNI.chunk.getPersistedStatus().getIndex() - ChunkStatus.STRUCTURE_STARTS.getIndex();
      }

      boolean done() {
         return this.failed || this.mVPAzdAxnP() >= CoUFXitWzo.fgfeotfOnh;
      }
   }

   private static final class NFUDDYUleZ extends Thread {
      NFUDDYUleZ(Runnable var1, String var2) {
         super(var1, var2);
      }
   }

   @FunctionalInterface
   public interface NMqjycsfpS {
      boolean test(int var1, int var2);
   }

   private static final class NfACrlQWmq implements Runnable, Comparable<CoUFXitWzo.NfACrlQWmq> {
      final long order;
      final int step;
      final long serial;
      final Runnable run;
      final CoUFXitWzo.NEJlSThSmE node;

      NfACrlQWmq(long var1, int var3, long var4, Runnable var6, CoUFXitWzo.NEJlSThSmE var7) {
         this.order = var1;
         this.step = var3;
         this.serial = var4;
         this.run = var6;
         this.node = var7;
      }

      @Override
      public void run() {
         this.run.run();
      }

      public int compareTo(CoUFXitWzo.NfACrlQWmq var1) {
         int var2 = Long.compare(this.order, var1.order);
         return var2 != 0 ? var2 : Long.compare(this.serial, var1.serial);
      }
   }

   private final class NkWlwRMiPD {
      final int fhgNRiMHAM;
      final int fuEkqfhfaz;
      final int fieNFOoNIE;
      final long fgpsVdKTjS;
      long fFGYkNXJUp;
      int[] distance;
      final LongArrayList chunks = new LongArrayList();
      int fpADajBzYA;
      final CompletableFuture<Long2ObjectOpenHashMap<ProtoChunk>> fQWVRoangI = new CompletableFuture<>();

      NkWlwRMiPD(int nullx, int nullxx, int nullxxx, long nullxxxx) {
         this.fhgNRiMHAM = nullx;
         this.fuEkqfhfaz = nullxx;
         this.fieNFOoNIE = nullxxx;
         this.fgpsVdKTjS = nullxxxx;
      }

      boolean mTTcbxTHNq(int var1, int var2) {
         return var1 >= this.fhgNRiMHAM - CoUFXitWzo.this.fBmsDiEaPr
            && var1 < this.fhgNRiMHAM + this.fieNFOoNIE + CoUFXitWzo.this.fBmsDiEaPr
            && var2 >= this.fuEkqfhfaz - CoUFXitWzo.this.fBmsDiEaPr
            && var2 < this.fuEkqfhfaz + this.fieNFOoNIE + CoUFXitWzo.this.fBmsDiEaPr;
      }
   }

   @FunctionalInterface
   public interface NuNWMPWCbx {
      long of(int var1, int var2, int var3, long var4);
   }
}
