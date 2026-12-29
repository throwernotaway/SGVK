package mobius.sgvulkanite.p0be83a4f;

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
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.pc67daf3f.CcMwtYbVZc;
import mobius.sgvulkanite.mixin.ChunkAccessAccessor;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p552e4d4e.CyFdRTYrpW;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.UpgradeData;
import net.minecraft.world.level.levelgen.NoiseChunk;
import org.jspecify.annotations.Nullable;

public final class CGufiIhaVt {
   private static final ChunkStatus[] fnnQUVWrBi = new ChunkStatus[]{
      ChunkStatus.f_62315_, ChunkStatus.f_62316_, ChunkStatus.f_62317_, ChunkStatus.f_62318_, ChunkStatus.f_62319_, ChunkStatus.f_62320_, ChunkStatus.f_62322_
   };
   private static final int fYwQmwSQda = fnnQUVWrBi.length - 1;
   private static final int BIOMES = 2;
   private final boolean gpu;
   private static final int fWDhDbNqnm = 3;
   private static final int fQxVaaQcml = 5;
   private final CaLJQrlIOb fqmWZaIfyC;
   private final ServerLevel fbbwLlPIXh;
   private final ThreadPoolExecutor threads;
   private final AtomicLong fYLiOEzGAf = new AtomicLong();
   private long fPgnMAONaC;
   private final int fWgihLRoAT;
   private final boolean flBRPzvbsX;
   private int frLNcranzc;
   private final PriorityQueue<CGufiIhaVt.NtRauuuxwV> faGUPAsumL = new PriorityQueue<>(Comparator.comparingLong(var0 -> var0.fgdZbTzYNN));
   private final int fPRBcEPGCu;
   private final CqCvYmAysG[] fxPOmLLmgN = new CqCvYmAysG[fnnQUVWrBi.length];
   private final int[] fyKqNQsvYD = new int[fnnQUVWrBi.length];
   private final int ffpglJqeRA;
   private final int[] fPJfQKOUhw = new int[fnnQUVWrBi.length];
   private final Long2ObjectOpenHashMap<CGufiIhaVt.NtRauuuxwV> fVdFXNBKZw = new Long2ObjectOpenHashMap();
   private final List<CGufiIhaVt.NRqXJGpXuR> ftRhzxOhuA = new ArrayList<>();
   private final long[] fjqDOfwNDc = new long[fnnQUVWrBi.length];
   private final int[] fcMuThMTrq = new int[fnnQUVWrBi.length];
   private final long[] fCaBmsRUus = new long[fnnQUVWrBi.length];
   private int fVXCVphtnB;
   private final List<CGufiIhaVt.NRqXJGpXuR> ready = new ArrayList<>();
   private final Set<CGufiIhaVt.NtRauuuxwV> fCAWaXurSA = ConcurrentHashMap.newKeySet();
   private final boolean fVjztPbNrx;
   private static final ThreadLocal<int[]> fyvHtydabW = ThreadLocal.withInitial(() -> new int[1]);
   private static final ThreadLocal<StructureManager> fKXsXQVoxr = new ThreadLocal<>();
   public static final ExecutorService fiwWtZbjCI = new AbstractExecutorService() {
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
   };
   private int frpdAIgvnh;
   private CGufiIhaVt.NACYzHzpjB fzFHSbPeYs = (var0, var1x, var2x, var3x) -> var3x;
   private final List<Thread> fxIdaPVKQi = new CopyOnWriteArrayList<>();
   private long fwKDPwcvCx;

   public synchronized String mCNtGITiQI(long var1) {
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < fnnQUVWrBi.length; var4++) {
         var3.append(var4 == 0 ? "" : " ").append(String.format(Locale.ROOT, "%.2f", (double)this.fCaBmsRUus[var4] / Math.max(1L, var1)));
      }

      return var3.toString();
   }

   public CGufiIhaVt(ServerLevel var1, int var2, int var3) {
      this.fbbwLlPIXh = var1;
      AtomicInteger var4 = new AtomicInteger();
      this.threads = new ThreadPoolExecutor(var2, var2, 30L, TimeUnit.SECONDS, new PriorityBlockingQueue<>(), var2x -> {
         CGufiIhaVt.NVllgSQQhK var3x = new CGufiIhaVt.NVllgSQQhK(var2x, "SGVulkanite real terrain #" + var4.incrementAndGet());
         this.fxIdaPVKQi.add(var3x);
         var3x.setDaemon(true);
         var3x.setPriority(1);
         return var3x;
      });
      this.fPRBcEPGCu = var3;
      this.gpu = CyFdRTYrpW.mRapNEZCcO(var1);
      this.flBRPzvbsX = var1.m_7726_().m_8481_().getClass().getName().startsWith("builderb0y.bigglobe.");
      this.fWgihLRoAT = this.flBRPzvbsX ? Integer.getInteger("sgvulkanite.bigglobenoise", 1) : Runtime.getRuntime().availableProcessors();
      this.fqmWZaIfyC = CaLJQrlIOb.of(var1);
      CqCvYmAysG var5 = CbtdosLgrY.fneaHVYkmj.miLGgOMmPo(ChunkStatus.f_62322_);
      int var6 = 0;
      this.fVjztPbNrx = CcMwtYbVZc.on(var1.m_46472_());
      int var7 = this.fVjztPbNrx ? CcMwtYbVZc.fKhOoAhMWV : 0;

      for (int var8 = 0; var8 < fnnQUVWrBi.length; var8++) {
         this.fxPOmLLmgN[var8] = CbtdosLgrY.fneaHVYkmj.miLGgOMmPo(fnnQUVWrBi[var8]);
         this.fyKqNQsvYD[var8] = 1 + var7 + (var8 == fYwQmwSQda ? 0 : var5.mddtltyXxC(fnnQUVWrBi[var8]));
         var6 = Math.max(var6, this.fyKqNQsvYD[var8] + this.fxPOmLLmgN[var8].mXDAnqPpIx().mgsvccZKJO());
      }

      this.ffpglJqeRA = var6;

      for (int var13 = 0; var13 < fnnQUVWrBi.length; var13++) {
         CqCvYmAysG.NeegWEbOIK var9 = this.fxPOmLLmgN[var13].mXDAnqPpIx();

         for (int var10 = 0; var10 <= var9.mgsvccZKJO(); var10++) {
            ChunkStatus var11 = var9.get(var10);

            for (int var12 = 0; var12 < fnnQUVWrBi.length; var12++) {
               if (fnnQUVWrBi[var12] == var11) {
                  this.fPJfQKOUhw[var12] = Math.max(this.fPJfQKOUhw[var12], var10);
               }
            }
         }
      }

      this.fPJfQKOUhw[fYwQmwSQda] = Math.max(this.fPJfQKOUhw[fYwQmwSQda], 2);
   }

   public static boolean mggLifhQfD() {
      return Thread.currentThread() instanceof CGufiIhaVt.NVllgSQQhK;
   }

   public static CompletableFuture<ChunkAccess> mPRJLODXkt(CqCvYmAysG var0, CaLJQrlIOb var1, CxbiWFWtxH<CTsuAzCbFR> var2, ChunkAccess var3) {
      int[] var4 = fyvHtydabW.get();
      var4[0]++;

      try {
         return var0.apply(var1, var2, var3);
      } finally {
         var4[0]--;
         if (var4[0] == 0) {
            fKXsXQVoxr.remove();
         }
      }
   }

   public static boolean mkWbjqCMTC() {
      return fyvHtydabW.get()[0] > 0;
   }

   public static void decorating(@Nullable StructureManager var0) {
      if (var0 == null) {
         fKXsXQVoxr.remove();
      } else if (mkWbjqCMTC()) {
         fKXsXQVoxr.set(var0);
      }
   }

   public static @Nullable StructureManager structuresWhileStepping() {
      return mkWbjqCMTC() ? fKXsXQVoxr.get() : null;
   }

   public void mNxcforbIL(int var1) {
      int var2 = this.threads.getCorePoolSize();
      if (var1 < var2) {
         this.threads.setCorePoolSize(var1);
         this.threads.setMaximumPoolSize(var1);
      } else if (var1 > var2) {
         this.threads.setMaximumPoolSize(var1);
         this.threads.setCorePoolSize(var1);
      }
   }

   public Executor mphmEgmfgg() {
      return var1 -> this.threads.execute(new CGufiIhaVt.NDjRaBpCtP(Long.MIN_VALUE, 0, this.fYLiOEzGAf.incrementAndGet(), var1, null));
   }

   public void mdxpObuYIc() {
      this.threads.shutdownNow();
   }

   public CompletableFuture<Long2ObjectOpenHashMap<ProtoChunk>> mKLwkIzQxR(int var1, int var2, int var3) {
      return this.muxpIocvrb(var1, var2, var3, (var0, var1x) -> true);
   }

   public CompletableFuture<Long2ObjectOpenHashMap<ProtoChunk>> muxpIocvrb(int var1, int var2, int var3, CGufiIhaVt.NIfKAzfzlW var4) {
      int var5 = var3 + 2 * this.ffpglJqeRA;
      int[] var6 = new int[var5 * var5];
      Arrays.fill(var6, Integer.MAX_VALUE);
      IntArrayList var7 = new IntArrayList();

      for (int var8 = 0; var8 < var3; var8++) {
         for (int var9 = 0; var9 < var3; var9++) {
            if (var4.test(var1 + var8, var2 + var9)) {
               int var10 = (var9 + this.ffpglJqeRA) * var5 + var8 + this.ffpglJqeRA;
               var6[var10] = 0;
               var7.add(var10);
            }
         }
      }

      for (int var19 = 0; var19 < var7.size(); var19++) {
         int var21 = var7.getInt(var19);
         int var22 = var6[var21] + 1;
         if (var22 <= this.ffpglJqeRA) {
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

      CGufiIhaVt.NRqXJGpXuR var20;
      synchronized (this) {
         long var23 = this.fPgnMAONaC++;
         var20 = new CGufiIhaVt.NRqXJGpXuR(var1, var2, var3, var23);
         var20.feIHKohUnH = this.fzFHSbPeYs.of(var1, var2, var3, var23);
         var20.distance = var6;

         for (int var24 = 0; var24 < var6.length; var24++) {
            int var26 = var6[var24];
            if (var26 != Integer.MAX_VALUE) {
               CGufiIhaVt.NtRauuuxwV var27 = this.mAbMKrPBIt(var1 - this.ffpglJqeRA + var24 % var5, var2 - this.ffpglJqeRA + var24 / var5);
               this.mkUGshItbY(var27, var26, var20);
               if (var26 <= 1) {
                  var20.chunks.add(ChunkPos.m_45589_(var27.x, var27.z));
                  if (!var27.done()) {
                     var27.fMHlJlGkAt.add(var20);
                     var20.fulLTxRYSl++;
                  }
               }
            }
         }

         this.ftRhzxOhuA.add(var20);
         if (var20.fulLTxRYSl == 0) {
            this.ready.add(var20);
         }

         for (int var25 = 0; var25 < var6.length; var25++) {
            if (var6[var25] != Integer.MAX_VALUE) {
               this.mUDTIzkVJx(
                  (CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw.get(ChunkPos.m_45589_(var1 - this.ffpglJqeRA + var25 % var5, var2 - this.ffpglJqeRA + var25 / var5))
               );
            }
         }
      }

      this.mmswfOEVtc();
      return var20.fuAxSvuLSx;
   }

   private void mkUGshItbY(CGufiIhaVt.NtRauuuxwV var1, int var2, CGufiIhaVt.NRqXJGpXuR var3) {
      for (int var4 = fnnQUVWrBi.length - 1; var4 >= 0; var4--) {
         if (var2 <= this.fyKqNQsvYD[var4]) {
            var1.fZsNqeetPA = Math.max(var1.fZsNqeetPA, var4);
            var1.feVNbQQdbc = Math.min(var1.feVNbQQdbc, var3.fyQtUORGZe);
            var1.fgdZbTzYNN = Math.min(var1.fgdZbTzYNN, var3.feIHKohUnH);
            return;
         }
      }
   }

   private CGufiIhaVt.NtRauuuxwV mAbMKrPBIt(int var1, int var2) {
      long var3 = ChunkPos.m_45589_(var1, var2);
      CGufiIhaVt.NtRauuuxwV var5 = (CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw.get(var3);
      if (var5 == null) {
         var5 = new CGufiIhaVt.NtRauuuxwV(
            var1,
            var2,
            new CpfqMYBwHy.NxYNgTiLpx(
               new ProtoChunk(new ChunkPos(var1, var2), UpgradeData.f_63320_, this.fbbwLlPIXh, this.fbbwLlPIXh.m_9598_().m_175515_(Registries.f_256952_), null)
            )
         );
         this.fVdFXNBKZw.put(var3, var5);
      }

      return var5;
   }

   private void mHTIgIPlLo(CGufiIhaVt.NtRauuuxwV var1, long var2, int var4) {
      if (var2 < var1.fgdZbTzYNN && var4 <= 64) {
         var1.fgdZbTzYNN = var2;
         CGufiIhaVt.NDjRaBpCtP var5 = var1.fAPXrSKhlU;
         if (var1.running >= 0 && var1.on == null && var5 != null && this.threads.getQueue().remove(var5)) {
            CGufiIhaVt.NDjRaBpCtP var6 = new CGufiIhaVt.NDjRaBpCtP(var2, var5.step, var5.serial, var5.run, var1);
            var1.fAPXrSKhlU = var6;
            this.threads.execute(var6);
         }

         if (var1.fDEnyuuNMS && this.faGUPAsumL.remove(var1)) {
            this.faGUPAsumL.add(var1);
         }

         if (var1.running < 0) {
            CGufiIhaVt.NtRauuuxwV var7 = this.mYJnfjAJlO(var1);
            if (var7 != null) {
               this.mHTIgIPlLo(var7, var2, var4 + 1);
            }
         }
      }
   }

   private static boolean mwdwlTxiwK(CGufiIhaVt.NtRauuuxwV var0, CGufiIhaVt.NtRauuuxwV var1, int var2, int var3) {
      return var0.feVNbQQdbc != var1.feVNbQQdbc ? var0.feVNbQQdbc < var1.feVNbQQdbc : var3 < 0 || var3 == 0 && var2 < 0;
   }

   private void mUDTIzkVJx(CGufiIhaVt.NtRauuuxwV var1) {
      if (var1.running < 0 && !var1.flsqWQPELw) {
         int var2 = var1.mQajRrgHDF() + 1;
         if (var2 <= var1.fZsNqeetPA) {
            CqCvYmAysG var3 = this.fxPOmLLmgN[var2];
            CqCvYmAysG.NeegWEbOIK var4 = var3.mXDAnqPpIx();
            int var5 = var4.mgsvccZKJO();
            CGufiIhaVt.NtRauuuxwV var6 = var1.fCwBxdIIcz;
            if (var6 != null && !var6.flsqWQPELw && var6.mQajRrgHDF() < var1.fZLVSyTOWw && this.fVdFXNBKZw.get(ChunkPos.m_45589_(var6.x, var6.z)) == var6) {
               this.mHTIgIPlLo(var6, var1.fgdZbTzYNN, 0);
            } else {
               var1.fCwBxdIIcz = null;

               for (int var7 = -var5; var7 <= var5; var7++) {
                  for (int var8 = -var5; var8 <= var5; var8++) {
                     CGufiIhaVt.NtRauuuxwV var9 = (CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw.get(ChunkPos.m_45589_(var1.x + var7, var1.z + var8));
                     if (var9 == null) {
                        return;
                     }

                     if (var9.flsqWQPELw) {
                        this.mRRxCvrPKB(var1, null);
                        return;
                     }

                     ChunkStatus var10 = var4.get(Math.max(Math.abs(var7), Math.abs(var8)));
                     if (!var9.furxpZhcnr.chunk.m_6415_().m_62427_(var10)) {
                        var1.fCwBxdIIcz = var9;
                        var1.fZLVSyTOWw = var10.m_62445_() - ChunkStatus.f_62315_.m_62445_();
                        this.mHTIgIPlLo(var9, var1.fgdZbTzYNN, 0);
                        return;
                     }
                  }
               }

               if (var2 == fYwQmwSQda) {
                  for (int var12 = -2; var12 <= 2; var12++) {
                     for (int var14 = -2; var14 <= 2; var14++) {
                        CGufiIhaVt.NtRauuuxwV var16 = (var12 | var14) == 0
                           ? null
                           : (CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw.get(ChunkPos.m_45589_(var1.x + var12, var1.z + var14));
                        if (var16 != null) {
                           if (var16.running == fYwQmwSQda) {
                              return;
                           }

                           boolean var17 = this.fVjztPbNrx
                              ? CcMwtYbVZc.mlgmNFdtUO(var16.x, var16.z) < CcMwtYbVZc.mlgmNFdtUO(var1.x, var1.z)
                              : mwdwlTxiwK(var16, var1, var12, var14);
                           if (var17 && var16.fZsNqeetPA >= fYwQmwSQda && !var16.done()) {
                              this.mHTIgIPlLo(var16, var1.fgdZbTzYNN, 0);
                              return;
                           }
                        }
                     }
                  }
               }

               if (var2 == 3) {
                  if (this.frLNcranzc >= this.fWgihLRoAT) {
                     if (!var1.fDEnyuuNMS) {
                        var1.fDEnyuuNMS = true;
                        this.faGUPAsumL.add(var1);
                     }

                     return;
                  }

                  this.frLNcranzc++;
               }

               var1.running = var2;
               CxbiWFWtxH var13 = CxbiWFWtxH.create(
                  var1.x, var1.z, var5, (var1x, var2x) -> ((CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw.get(ChunkPos.m_45589_(var1x, var2x))).furxpZhcnr
               );

               try {
                  CGufiIhaVt.NDjRaBpCtP var15 = new CGufiIhaVt.NDjRaBpCtP(
                     var1.fgdZbTzYNN, var2, this.fYLiOEzGAf.incrementAndGet(), () -> this.meZnhNexei(var1, var3, var2, var13), var1
                  );
                  var1.fAPXrSKhlU = var15;
                  this.threads.execute(var15);
               } catch (RejectedExecutionException var11) {
                  var1.running = -1;
               }
            }
         }
      }
   }

   private void meZnhNexei(CGufiIhaVt.NtRauuuxwV var1, CqCvYmAysG var2, int var3, CxbiWFWtxH<CTsuAzCbFR> var4) {
      long var5 = System.nanoTime();
      var1.frjLgjSMFW = var5;
      var1.on = Thread.currentThread();
      this.fCAWaXurSA.add(var1);
      if (var3 == 3 && var1.gpu != null) {
         double[] var8 = null;

         try {
            var8 = var1.gpu.get(5L, TimeUnit.SECONDS);
         } catch (InterruptedException var12) {
            Thread.currentThread().interrupt();
         } catch (ExecutionException | TimeoutException var13) {
         }

         var1.gpu = null;
         NoiseChunk var9 = ((ChunkAccessAccessor)var1.furxpZhcnr.chunk).sgvulkanite$noiseChunk();
         if (var8 != null && var9 != null) {
            CyFdRTYrpW.mFDcoTbZGB(this.fbbwLlPIXh.m_7726_().m_214994_(), var9, var8);
         }
      }

      CompletableFuture var7;
      try {
         var7 = mPRJLODXkt(var2, this.fqmWZaIfyC, var4, var1.furxpZhcnr.chunk);
      } catch (RuntimeException | LinkageError var11) {
         this.mBIvsmkdkC(var1, var3, var5, var11);
         return;
      }

      if (var3 == 3 && this.flBRPzvbsX) {
         RuntimeException var14 = null;

         try {
            var7.join();
         } catch (RuntimeException var10) {
            var14 = var10;
         }

         this.mBIvsmkdkC(var1, var3, var5, var14);
      } else {
         var7.whenComplete((var5x, var6) -> this.mBIvsmkdkC(var1, var3, var5, var6));
      }
   }

   private void mBIvsmkdkC(CGufiIhaVt.NtRauuuxwV var1, int var2, long var3, Throwable var5) {
      try {
         this.done(var1, var2, var3, var5);
      } catch (RuntimeException | LinkageError var7) {
         if (this.frpdAIgvnh++ < 5) {
            Multiplayer.LOGGER.warn("SGVK D0215 {} {} {}", new Object[]{var1.x, var1.z, fnnQUVWrBi[var2], var7});
         }

         this.mmswfOEVtc();
      }
   }

   private void done(CGufiIhaVt.NtRauuuxwV var1, int var2, long var3, Throwable var5) {
      if (var2 == 2 && var5 == null && var1.fZsNqeetPA >= 3 && this.gpu) {
         var1.gpu = CyFdRTYrpW.mAiGMzNSXP(this.fbbwLlPIXh.m_7726_().m_214994_(), ((ChunkAccessAccessor)var1.furxpZhcnr.chunk).sgvulkanite$noiseChunk());
      }

      var1.on = null;
      var1.fAPXrSKhlU = null;
      this.fCAWaXurSA.remove(var1);
      synchronized (this) {
         this.fjqDOfwNDc[var2] = this.fjqDOfwNDc[var2] + (System.nanoTime() - var3);
         this.fcMuThMTrq[var2]++;
         this.fCaBmsRUus[var2]++;
         var1.running = -1;
         if (var5 != null) {
            this.mRRxCvrPKB(var1, var5 instanceof CompletionException && var5.getCause() != null ? var5.getCause() : var5);
         }

         if (var1.done()) {
            this.finished(var1);
         }

         if (var1.mQajRrgHDF() >= 5 || var1.mQajRrgHDF() >= var1.fZsNqeetPA) {
            ((ChunkAccessAccessor)var1.furxpZhcnr.chunk).sgvulkanite$setNoiseChunk(null);
         }

         if (var2 == 3) {
            this.frLNcranzc--;
            this.mEYKwmgmmb();
         }

         int var7 = var5 != null ? this.ffpglJqeRA : this.fPJfQKOUhw[var2];

         for (int var8 = -var7; var8 <= var7; var8++) {
            for (int var9 = -var7; var9 <= var7; var9++) {
               CGufiIhaVt.NtRauuuxwV var10 = (CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw.get(ChunkPos.m_45589_(var1.x + var8, var1.z + var9));
               if (var10 != null) {
                  this.mUDTIzkVJx(var10);
               }
            }
         }
      }

      this.mmswfOEVtc();
   }

   private void mEYKwmgmmb() {
      while (this.frLNcranzc < this.fWgihLRoAT && !this.faGUPAsumL.isEmpty()) {
         CGufiIhaVt.NtRauuuxwV var1 = this.faGUPAsumL.poll();
         var1.fDEnyuuNMS = false;
         this.mUDTIzkVJx(var1);
      }
   }

   public synchronized void mAEyLlpwuY(CGufiIhaVt.NACYzHzpjB var1) {
      this.fzFHSbPeYs = var1;

      for (CGufiIhaVt.NRqXJGpXuR var3 : this.ftRhzxOhuA) {
         var3.feIHKohUnH = var1.of(var3.fQbRZCXnsO, var3.fPaxjMtUbe, var3.fPGMYRBnfU, var3.fyQtUORGZe);
      }

      ObjectIterator var7 = this.fVdFXNBKZw.values().iterator();

      while (var7.hasNext()) {
         CGufiIhaVt.NtRauuuxwV var10 = (CGufiIhaVt.NtRauuuxwV)var7.next();
         var10.fgdZbTzYNN = Long.MAX_VALUE;
      }

      for (CGufiIhaVt.NRqXJGpXuR var11 : this.ftRhzxOhuA) {
         for (int var4 = var11.fQbRZCXnsO - this.ffpglJqeRA; var4 < var11.fQbRZCXnsO + var11.fPGMYRBnfU + this.ffpglJqeRA; var4++) {
            for (int var5 = var11.fPaxjMtUbe - this.ffpglJqeRA; var5 < var11.fPaxjMtUbe + var11.fPGMYRBnfU + this.ffpglJqeRA; var5++) {
               CGufiIhaVt.NtRauuuxwV var6 = (CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw.get(ChunkPos.m_45589_(var4, var5));
               if (var6 != null && var6.fgdZbTzYNN > var11.feIHKohUnH) {
                  var6.fgdZbTzYNN = var11.feIHKohUnH;
               }
            }
         }
      }

      ArrayList var9 = new ArrayList();
      this.threads.getQueue().drainTo(var9);

      for (Runnable var14 : var9) {
         CGufiIhaVt.NDjRaBpCtP var16 = (CGufiIhaVt.NDjRaBpCtP)var14;
         CGufiIhaVt.NtRauuuxwV var18 = var16.node;
         if (var18 != null && var18.fAPXrSKhlU == var16) {
            var16 = new CGufiIhaVt.NDjRaBpCtP(var18.fgdZbTzYNN, var16.step, var16.serial, var16.run, var18);
            var18.fAPXrSKhlU = var16;
         }

         this.threads.execute(var16);
      }

      ArrayList var13 = new ArrayList<>(this.faGUPAsumL);
      this.faGUPAsumL.clear();
      this.faGUPAsumL.addAll(var13);
      ObjectIterator var15 = this.fVdFXNBKZw.values().iterator();

      while (var15.hasNext()) {
         CGufiIhaVt.NtRauuuxwV var17 = (CGufiIhaVt.NtRauuuxwV)var15.next();
         CGufiIhaVt.NtRauuuxwV var19 = var17.running < 0 ? this.mYJnfjAJlO(var17) : null;
         if (var19 != null) {
            this.mHTIgIPlLo(var19, var17.fgdZbTzYNN, 0);
         }
      }
   }

   public Long2ObjectOpenHashMap<ProtoChunk> cancel(CompletableFuture<Long2ObjectOpenHashMap<ProtoChunk>> var1) {
      Long2ObjectOpenHashMap var2 = new Long2ObjectOpenHashMap();
      CGufiIhaVt.NRqXJGpXuR var3 = null;
      synchronized (this) {
         for (CGufiIhaVt.NRqXJGpXuR var6 : this.ftRhzxOhuA) {
            if (var6.fuAxSvuLSx == var1) {
               var3 = var6;
            }
         }

         if (var3 == null) {
            return var2;
         }

         this.ftRhzxOhuA.remove(var3);
         this.ready.remove(var3);
         LongListIterator var12 = var3.chunks.iterator();

         while (var12.hasNext()) {
            long var15 = (Long)var12.next();
            CGufiIhaVt.NtRauuuxwV var8 = (CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw.get(var15);
            if (var8 != null) {
               var8.fMHlJlGkAt.remove(var3);
               if (var8.done()) {
                  var2.put(var15, var8.furxpZhcnr.chunk);
               }
            }
         }

         ObjectIterator var13 = this.fVdFXNBKZw.values().iterator();

         while (var13.hasNext()) {
            CGufiIhaVt.NtRauuuxwV var16 = (CGufiIhaVt.NtRauuuxwV)var13.next();
            var16.fZsNqeetPA = -1;
         }

         for (CGufiIhaVt.NRqXJGpXuR var7 : this.ftRhzxOhuA) {
            int var14 = var7.fPGMYRBnfU + 2 * this.ffpglJqeRA;

            for (int var20 = 0; var20 < var7.distance.length; var20++) {
               CGufiIhaVt.NtRauuuxwV var9 = var7.distance[var20] == Integer.MAX_VALUE
                  ? null
                  : (CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw
                     .get(ChunkPos.m_45589_(var7.fQbRZCXnsO - this.ffpglJqeRA + var20 % var14, var7.fPaxjMtUbe - this.ffpglJqeRA + var20 / var14));
               if (var9 != null) {
                  this.mkUGshItbY(var9, var7.distance[var20], var7);
               }
            }
         }

         ObjectIterator var18 = this.fVdFXNBKZw.values().iterator();

         while (var18.hasNext()) {
            CGufiIhaVt.NtRauuuxwV var19 = (CGufiIhaVt.NtRauuuxwV)var18.next();
            if (var19.mQajRrgHDF() + 1 > var19.fZsNqeetPA) {
               if (var19.fDEnyuuNMS && this.faGUPAsumL.remove(var19)) {
                  var19.fDEnyuuNMS = false;
               }

               CGufiIhaVt.NDjRaBpCtP var21 = var19.fAPXrSKhlU;
               if (var19.running >= 0 && var19.on == null && var21 != null && this.threads.getQueue().remove(var21)) {
                  if (var19.running == 3) {
                     this.frLNcranzc--;
                  }

                  var19.running = -1;
                  var19.fAPXrSKhlU = null;
               }
            }
         }

         this.mEYKwmgmmb();
      }

      this.mmswfOEVtc();
      var3.fuAxSvuLSx.complete(var2);
      return var2;
   }

   private void mmswfOEVtc() {
      ArrayList var1;
      synchronized (this) {
         if (this.ready.isEmpty()) {
            return;
         }

         var1 = new ArrayList<>(this.ready);
         this.ready.clear();
      }

      for (CGufiIhaVt.NRqXJGpXuR var3 : var1) {
         this.mYTPXFJUew(var3);
      }
   }

   private void mRRxCvrPKB(CGufiIhaVt.NtRauuuxwV var1, Throwable var2) {
      if (!var1.flsqWQPELw) {
         var1.flsqWQPELw = true;
         if (var2 != null && this.fVXCVphtnB++ < 5) {
            Multiplayer.LOGGER.warn("SGVK D0216 {} {}", new Object[]{var1.x, var1.z, var2});
         }

         this.finished(var1);
      }
   }

   private void finished(CGufiIhaVt.NtRauuuxwV var1) {
      for (CGufiIhaVt.NRqXJGpXuR var3 : var1.fMHlJlGkAt) {
         if (--var3.fulLTxRYSl == 0) {
            this.ready.add(var3);
         }
      }

      var1.fMHlJlGkAt.clear();
   }

   private void mYTPXFJUew(CGufiIhaVt.NRqXJGpXuR var1) {
      Long2ObjectOpenHashMap var2 = new Long2ObjectOpenHashMap();
      synchronized (this) {
         LongListIterator var4 = var1.chunks.iterator();

         while (var4.hasNext()) {
            long var5 = (Long)var4.next();
            CGufiIhaVt.NtRauuuxwV var7 = (CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw.get(var5);
            if (var7 != null) {
               var2.put(var5, var7.furxpZhcnr.chunk);
            }
         }

         this.ftRhzxOhuA.remove(var1);
      }

      var1.fuAxSvuLSx.complete(var2);
   }

   public synchronized void mqZFbjzRME(int var1, int var2) {
      this.mFyrUKBRyF(var1, var2, (var0, var1x) -> false);
   }

   public synchronized void mFyrUKBRyF(int var1, int var2, CGufiIhaVt.NIfKAzfzlW var3) {
      LongArrayList var4 = new LongArrayList();
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      ObjectIterator var7 = this.fVdFXNBKZw.long2ObjectEntrySet().iterator();

      while (var7.hasNext()) {
         Entry var8 = (Entry)var7.next();
         CGufiIhaVt.NtRauuuxwV var9 = (CGufiIhaVt.NtRauuuxwV)var8.getValue();
         if (var9.running < 0 && var9.fMHlJlGkAt.isEmpty() && (var9.flsqWQPELw || var9.mQajRrgHDF() >= var9.fZsNqeetPA)) {
            boolean var10 = false;

            for (CGufiIhaVt.NRqXJGpXuR var12 : this.ftRhzxOhuA) {
               var10 |= var12.mEGTkRERri(var9.x, var9.z);
            }

            if (!var10) {
               if (var9.done() && this.mmbvLxNKJE(var9, var3)) {
                  var4.add(var8.getLongKey());
               } else {
                  long var15 = Math.max(Math.abs(var9.x - var1), Math.abs(var9.z - var2));
                  (var9.mQajRrgHDF() >= 3 ? var5 : var6).add(new long[]{var15, var8.getLongKey()});
               }
            }
         }
      }

      LongListIterator var13 = var4.iterator();

      while (var13.hasNext()) {
         long var14 = (Long)var13.next();
         this.fVdFXNBKZw.remove(var14);
      }

      this.mqsMqwziEc(var5, this.fPRBcEPGCu);
      this.mqsMqwziEc(var6, this.fPRBcEPGCu * 3);
   }

   private boolean mmbvLxNKJE(CGufiIhaVt.NtRauuuxwV var1, CGufiIhaVt.NIfKAzfzlW var2) {
      for (int var3 = -2; var3 <= 2; var3++) {
         for (int var4 = -2; var4 <= 2; var4++) {
            CGufiIhaVt.NtRauuuxwV var5 = (CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw.get(ChunkPos.m_45589_(var1.x + var3, var1.z + var4));
            if (var5 == null ? !var2.test(var1.x + var3, var1.z + var4) : !var5.done()) {
               return false;
            }
         }
      }

      return true;
   }

   private void mqsMqwziEc(List<long[]> var1, int var2) {
      if (var1.size() > var2) {
         var1.sort((var0, var1x) -> Long.compare(var0[0], var1x[0]));

         for (int var3 = 0; var3 < var1.size() - var2; var3++) {
            this.fVdFXNBKZw.remove(((long[])var1.get(var3))[1]);
         }
      }
   }

   public synchronized String state() {
      int[] var1 = new int[fnnQUVWrBi.length];
      int[] var2 = new int[fnnQUVWrBi.length];
      int var3 = 0;
      int var4 = 0;
      byte var5 = 0;
      ObjectIterator var6 = this.fVdFXNBKZw.values().iterator();

      while (var6.hasNext()) {
         CGufiIhaVt.NtRauuuxwV var7 = (CGufiIhaVt.NtRauuuxwV)var6.next();
         if (var7.running >= 0) {
            var1[var7.running]++;
         } else {
            int var8 = var7.mQajRrgHDF() + 1;
            if (var7.flsqWQPELw || var8 > var7.fZsNqeetPA) {
               var5 += var7.fZsNqeetPA >= 0 ? 1 : 0;
            } else if (var7.fCwBxdIIcz != null) {
               var2[var8]++;
            } else if (var8 == fYwQmwSQda) {
               var3++;
            } else {
               var4++;
            }
         }
      }

      StringBuilder var9 = new StringBuilder("running");

      for (int var10 = 0; var10 < fnnQUVWrBi.length; var10++) {
         var9.append(' ').append(var1[var10]);
      }

      var9.append(", waiting on a neighbour");

      for (int var11 = 0; var11 < fnnQUVWrBi.length; var11++) {
         var9.append(' ').append(var2[var11]);
      }

      return var9.append(", on features before ")
         .append(var3)
         .append(", ready but not started ")
         .append(var4)
         .append(", done ")
         .append(var5)
         .append(", areas ")
         .append(this.ftRhzxOhuA.size())
         .toString();
   }

   public synchronized String mcroCXQeFY(int var1, int var2, int var3) {
      TreeMap var4 = new TreeMap();

      for (CGufiIhaVt.NRqXJGpXuR var6 : this.ftRhzxOhuA) {
         if (var6.fQbRZCXnsO == var1 && var6.fPaxjMtUbe == var2 && var6.fPGMYRBnfU == var3) {
            StringBuilder var7 = new StringBuilder();
            int var8 = 0;
            LongListIterator var9 = var6.chunks.iterator();

            while (var9.hasNext()) {
               long var10 = (Long)var9.next();
               CGufiIhaVt.NtRauuuxwV var12 = (CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw.get(var10);
               if (var12 == null) {
                  var7.append(" gone ").append(ChunkPos.m_45592_(var10)).append(' ').append(ChunkPos.m_45602_(var10));
               } else if (var12.fMHlJlGkAt.contains(var6) && var8++ < 4) {
                  var7.append(" held by ")
                     .append(var12.x)
                     .append(' ')
                     .append(var12.z)
                     .append(' ')
                     .append(this.mHXgLRyZzE(var12))
                     .append(var12.done() ? " done" : "");
               }
            }

            var4.put("area remaining " + var6.fulLTxRYSl + ", " + var8 + " hold it" + var7, 1);
         }
      }

      for (int var15 = var1 - 1; var15 < var1 + var3 + 1; var15++) {
         for (int var17 = var2 - 1; var17 < var2 + var3 + 1; var17++) {
            CGufiIhaVt.NtRauuuxwV var20 = (CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw.get(ChunkPos.m_45589_(var15, var17));
            if (var20 == null) {
               var4.merge("gone", 1, Integer::sum);
            } else if (!var20.done()) {
               String var23 = var20.running >= 0
                  ? "running " + fnnQUVWrBi[var20.running].toString()
                  : (
                     var20.fCwBxdIIcz != null
                        ? "waits on a neighbour for " + fnnQUVWrBi[var20.mQajRrgHDF() + 1].toString()
                        : (
                           var20.fDEnyuuNMS
                              ? "in line for noise"
                              : "at " + fnnQUVWrBi[Math.max(0, var20.mQajRrgHDF())].toString() + " target " + var20.fZsNqeetPA
                        )
                  );
               var4.merge(var23, 1, Integer::sum);
            }
         }
      }

      CGufiIhaVt.NtRauuuxwV var16 = null;

      for (int var18 = var2 - 1; var18 < var2 + var3 + 1 && var16 == null; var18++) {
         for (int var21 = var1 - 1; var21 < var1 + var3 + 1 && var16 == null; var21++) {
            CGufiIhaVt.NtRauuuxwV var24 = (CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw.get(ChunkPos.m_45589_(var21, var18));
            if (var24 != null && !var24.done()) {
               var16 = var24;
            }
         }
      }

      StringBuilder var19 = new StringBuilder();
      CGufiIhaVt.NtRauuuxwV var22 = var16;
      CGufiIhaVt.NtRauuuxwV var25 = null;
      int var26 = 0;

      for (Set var27 = Collections.newSetFromMap(new IdentityHashMap()); var22 != null && var27.add(var22); var26++) {
         if (var26 < 3) {
            var19.append(" > ").append(var22.x).append(' ').append(var22.z).append(' ').append(this.mHXgLRyZzE(var22));
         }

         var25 = var22;
         var22 = this.mYJnfjAJlO(var22);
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
            .append(this.mHXgLRyZzE(var25));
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
         this.mUDTIzkVJx(var25);
         var19.append(
            var25.running >= 0 && var28 < 0
               ? ", started it now"
               : ", it does not start: blocker "
                  + (
                     var25.fCwBxdIIcz == null
                        ? "none"
                        : var25.fCwBxdIIcz.x
                           + " "
                           + var25.fCwBxdIIcz.z
                           + " "
                           + this.mHXgLRyZzE(var25.fCwBxdIIcz)
                           + " same node "
                           + (this.fVdFXNBKZw.get(ChunkPos.m_45589_(var25.fCwBxdIIcz.x, var25.fCwBxdIIcz.z)) == var25.fCwBxdIIcz)
                  )
         );
      }

      for (int var29 = var1 - this.ffpglJqeRA; var29 < var1 + var3 + this.ffpglJqeRA; var29++) {
         for (int var32 = var2 - this.ffpglJqeRA; var32 < var2 + var3 + this.ffpglJqeRA; var32++) {
            CGufiIhaVt.NtRauuuxwV var34 = (CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw.get(ChunkPos.m_45589_(var29, var32));
            if (var34 != null) {
               this.mUDTIzkVJx(var34);
            }
         }
      }

      StringBuilder var30 = new StringBuilder();

      for (CGufiIhaVt.NtRauuuxwV var35 : this.fCAWaXurSA) {
         Thread var14 = var35.on;
         var30.append(" | ")
            .append(var35.x)
            .append(' ')
            .append(var35.z)
            .append(' ')
            .append(var35.running < 0 ? "?" : fnnQUVWrBi[var35.running].toString())
            .append(' ')
            .append((System.nanoTime() - var35.frjLgjSMFW) / 1000000000L)
            .append(" s on ")
            .append(var14 == null ? "-" : var14.getName());
      }

      return var4 + ", the first waits:" + var19 + ", running now:" + var30;
   }

   private String mHXgLRyZzE(CGufiIhaVt.NtRauuuxwV var1) {
      int var2 = var1.mQajRrgHDF() + 1;
      return "("
         + (
            var1.done()
               ? "done"
               : (
                  var1.running >= 0
                     ? "running " + var1.running
                     : "at "
                        + var1.mQajRrgHDF()
                        + " target "
                        + var1.fZsNqeetPA
                        + (var1.fDEnyuuNMS ? " in noise line" : "")
                        + (var1.flsqWQPELw ? " failed" : "")
               )
         )
         + ", order "
         + var1.feVNbQQdbc
         + ")";
   }

   private CGufiIhaVt.NtRauuuxwV mYJnfjAJlO(CGufiIhaVt.NtRauuuxwV var1) {
      if (!var1.done() && var1.running < 0) {
         int var2 = var1.mQajRrgHDF() + 1;
         if (var2 > var1.fZsNqeetPA) {
            return null;
         }

         CqCvYmAysG.NeegWEbOIK var3 = this.fxPOmLLmgN[var2].mXDAnqPpIx();
         int var4 = var3.mgsvccZKJO();

         for (int var5 = -var4; var5 <= var4; var5++) {
            for (int var6 = -var4; var6 <= var4; var6++) {
               CGufiIhaVt.NtRauuuxwV var7 = (CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw.get(ChunkPos.m_45589_(var1.x + var5, var1.z + var6));
               if (var7 == null) {
                  return null;
               }

               if (!var7.furxpZhcnr.chunk.m_6415_().m_62427_(var3.get(Math.max(Math.abs(var5), Math.abs(var6))))) {
                  return var7;
               }
            }
         }

         if (var2 == fYwQmwSQda) {
            for (int var8 = -2; var8 <= 2; var8++) {
               for (int var9 = -2; var9 <= 2; var9++) {
                  CGufiIhaVt.NtRauuuxwV var10 = (var8 | var9) == 0
                     ? null
                     : (CGufiIhaVt.NtRauuuxwV)this.fVdFXNBKZw.get(ChunkPos.m_45589_(var1.x + var8, var1.z + var9));
                  if (var10 != null && (var10.running == fYwQmwSQda || mwdwlTxiwK(var10, var1, var8, var9) && var10.fZsNqeetPA >= fYwQmwSQda && !var10.done())) {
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

   public long mGoFTisWTy() {
      ThreadMXBean var1 = ManagementFactory.getThreadMXBean();
      long var2 = 0L;

      for (Thread var5 : this.fxIdaPVKQi) {
         long var6 = var1.getThreadCpuTime(var5.getId());
         var2 += Math.max(0L, var6);
      }

      return var2 / 1000000L + this.fwKDPwcvCx;
   }

   public synchronized int chunks() {
      return this.fVdFXNBKZw.size();
   }

   public synchronized String mIRKrvQnzo() {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < fnnQUVWrBi.length; var2++) {
         var1.append(
            String.format(
               Locale.ROOT,
               "%s %.1f ms (%d), ",
               fnnQUVWrBi[var2].toString().replace("minecraft:", ""),
               this.fcMuThMTrq[var2] == 0 ? 0.0 : this.fjqDOfwNDc[var2] / 1000000.0 / this.fcMuThMTrq[var2],
               this.fcMuThMTrq[var2]
            )
         );
         this.fjqDOfwNDc[var2] = 0L;
         this.fcMuThMTrq[var2] = 0;
      }

      return var1.toString();
   }

   @FunctionalInterface
   public interface NACYzHzpjB {
      long of(int var1, int var2, int var3, long var4);
   }

   private static final class NDjRaBpCtP implements Runnable, Comparable<CGufiIhaVt.NDjRaBpCtP> {
      final long order;
      final int step;
      final long serial;
      final Runnable run;
      final CGufiIhaVt.NtRauuuxwV node;

      NDjRaBpCtP(long var1, int var3, long var4, Runnable var6, CGufiIhaVt.NtRauuuxwV var7) {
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

      public int compareTo(CGufiIhaVt.NDjRaBpCtP var1) {
         int var2 = Long.compare(this.order, var1.order);
         return var2 != 0 ? var2 : Long.compare(this.serial, var1.serial);
      }
   }

   @FunctionalInterface
   public interface NIfKAzfzlW {
      boolean test(int var1, int var2);
   }

   private final class NRqXJGpXuR {
      final int fQbRZCXnsO;
      final int fPaxjMtUbe;
      final int fPGMYRBnfU;
      final long fyQtUORGZe;
      long feIHKohUnH;
      int[] distance;
      final LongArrayList chunks = new LongArrayList();
      int fulLTxRYSl;
      final CompletableFuture<Long2ObjectOpenHashMap<ProtoChunk>> fuAxSvuLSx = new CompletableFuture<>();

      NRqXJGpXuR(int var2, int var3, int var4, long var5) {
         this.fQbRZCXnsO = var2;
         this.fPaxjMtUbe = var3;
         this.fPGMYRBnfU = var4;
         this.fyQtUORGZe = var5;
      }

      boolean mEGTkRERri(int var1, int var2) {
         return var1 >= this.fQbRZCXnsO - CGufiIhaVt.this.ffpglJqeRA
            && var1 < this.fQbRZCXnsO + this.fPGMYRBnfU + CGufiIhaVt.this.ffpglJqeRA
            && var2 >= this.fPaxjMtUbe - CGufiIhaVt.this.ffpglJqeRA
            && var2 < this.fPaxjMtUbe + this.fPGMYRBnfU + CGufiIhaVt.this.ffpglJqeRA;
      }
   }

   private static final class NVllgSQQhK extends Thread {
      NVllgSQQhK(Runnable var1, String var2) {
         super(var1, var2);
      }
   }

   private static final class NtRauuuxwV {
      final int x;
      final int z;
      final CpfqMYBwHy.NxYNgTiLpx furxpZhcnr;
      int fZsNqeetPA = -1;
      long feVNbQQdbc = Long.MAX_VALUE;
      long fgdZbTzYNN = Long.MAX_VALUE;
      CGufiIhaVt.NDjRaBpCtP fAPXrSKhlU;
      int running = -1;
      boolean flsqWQPELw;
      boolean fDEnyuuNMS;
      volatile Thread on;
      volatile long frjLgjSMFW;
      CGufiIhaVt.NtRauuuxwV fCwBxdIIcz;
      int fZLVSyTOWw;
      CompletableFuture<double[]> gpu;
      final List<CGufiIhaVt.NRqXJGpXuR> fMHlJlGkAt = new ArrayList<>(1);

      NtRauuuxwV(int var1, int var2, CpfqMYBwHy.NxYNgTiLpx var3) {
         this.x = var1;
         this.z = var2;
         this.furxpZhcnr = var3;
      }

      int mQajRrgHDF() {
         return this.furxpZhcnr.chunk.m_6415_().m_62445_() - ChunkStatus.f_62315_.m_62445_();
      }

      boolean done() {
         return this.flsqWQPELw || this.mQajRrgHDF() >= CGufiIhaVt.fYwQmwSQda;
      }
   }
}
