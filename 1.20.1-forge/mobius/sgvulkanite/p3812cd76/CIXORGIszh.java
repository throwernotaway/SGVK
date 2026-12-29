package mobius.sgvulkanite.p3812cd76;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.lang.Thread.State;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BooleanSupplier;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p0be83a4f.CGufiIhaVt;
import mobius.sgvulkanite.p0be83a4f.CUAgnBiiFg;
import mobius.sgvulkanite.p0be83a4f.CpfqMYBwHy;
import mobius.sgvulkanite.p552e4d4e.CyFdRTYrpW;
import mobius.sgvulkanite.platform.Events;
import mobius.sgvulkanite.platform.ServerThreads;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.TicketType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.chunk.DataLayer;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.ProtoChunk;
import org.jspecify.annotations.Nullable;

public final class CIXORGIszh {
   private static final boolean flHnOAuDLn = Boolean.getBoolean("sgvulkanite.realgenserver")
      || "full_chunks".equals(System.getProperty("sgvulkanite.realgenmethod"));
   private static final int flQICUjnSk = Integer.getInteger("sgvulkanite.realgenbatch", 0);
   private static final int[] fxByzlMkEc = flQICUjnSk > 0 ? new int[]{flQICUjnSk} : new int[]{8, 16, 32};
   private static final int[] fBSnnKCfZL = flQICUjnSk > 0 ? new int[]{Integer.MAX_VALUE} : new int[]{16, 32, Integer.MAX_VALUE};
   public static final boolean OFF = Boolean.getBoolean("sgvulkanite.norealgen");
   public static final boolean ON = Boolean.getBoolean("sgvulkanite.realgen");
   private static final long frvGdcZPKo = 45000000L;
   public static final TicketType<ChunkPos> fxrlTxdrjJ = TicketType.m_9462_("sgvulkanite:real_terrain", Comparator.comparingLong(ChunkPos::m_45588_));
   private static final long fAMOLRhpwf = Long.getLong("sgvulkanite.realgenhitchms", 100L);
   private static final int fmDRorBLsZ = 5;
   private final ServerLevel fbPCmRuEdn;
   private final CIXORGIszh.NUinAilgRX fPxXXZFDjx;
   private final int radius;
   private final int fWMocoroab;
   private final BooleanSupplier fEIIMUnzEJ;
   private final LongOpenHashSet done = new LongOpenHashSet();
   private final Set<Long> fcFDoZMmSs = ConcurrentHashMap.newKeySet();
   private final ConcurrentLinkedQueue<Long> fvNvucNyPF = new ConcurrentLinkedQueue<>();
   private volatile long[] fCxNLPuGwi = new long[0];
   private volatile boolean fpJMEjcRao;
   private volatile boolean running = true;
   private final AtomicInteger fOatihZNSb = new AtomicInteger();
   private final Executor fBQhGwzOJF;
   private final CGufiIhaVt fMcvysnTkW;
   private final AtomicLong fOYBROVqMj = new AtomicLong();
   private final AtomicInteger fRTNyghRWR = new AtomicInteger();
   private final AtomicInteger cancelled = new AtomicInteger();
   private final AtomicInteger fVBXCBhSvy = new AtomicInteger();
   private final AtomicLong fwGInoYmix = new AtomicLong();
   private final AtomicLong fjJkNgEqtp = new AtomicLong();
   private final AtomicLong fEzPnDpewS = new AtomicLong();
   private final AtomicLong fzoEaCeCXx = new AtomicLong();
   private final AtomicLong fiwhfBGYtr = new AtomicLong();
   private volatile long fiTnihCPbl;
   private volatile String fjBWFgzWhc = "starting";
   private int fDKiZjDpoN;
   private int flbMLySfFp = Integer.MIN_VALUE;
   private int frTlouCRbz;
   private final boolean fpUAKiQXzx = flHnOAuDLn;
   private final Thread frrgFmNJhl;
   private long fTaQNiCZrY;
   private volatile long fxUwmqxPOI;
   private final int fVKzTDeZuL;
   private final int faogSpfChv;
   private int fuIaNXpUVw;
   private long fUUCNrqgDi;
   private long fmBnvuLdhX;
   private int fEhbiyqgOL;
   private final AtomicInteger fQGkaAUGWk = new AtomicInteger();
   private volatile String fGCOyJeOTE = "";
   private boolean fqkPjscwCN;
   private final long feuuQSbFyI = System.nanoTime();
   private long fecshoSxqb;
   private final List<CIXORGIszh.NbJhDTSyqJ> fsoANUuxZN = new ArrayList<>();
   private final List<Object[]> fBPzURKjKb = new ArrayList<>();
   private static final int fqOknXCIgy = Integer.getInteger("sgvulkanite.realgenasked", 2048);
   private long[] fbKUdTuUAe = new long[0];

   private static void mYcSxttaOM() {
      ServerThreads.releaseAll();
   }

   public static void init() {
      Events.SERVER_STOPPING.add(var0 -> mYcSxttaOM());
   }

   public CIXORGIszh(ServerLevel var1, CIXORGIszh.NUinAilgRX var2, int var3, BooleanSupplier var4) {
      this(var1, var2, var3, var4, 0);
   }

   public CIXORGIszh(ServerLevel var1, CIXORGIszh.NUinAilgRX var2, int var3, BooleanSupplier var4, int var5) {
      this.fbPCmRuEdn = var1;
      this.fPxXXZFDjx = var2;
      this.radius = var3;
      this.fEIIMUnzEJ = var4;
      this.fWMocoroab = Math.max(16, Runtime.getRuntime().availableProcessors() * 4);
      int var6 = Runtime.getRuntime().availableProcessors();
      int var7 = Integer.getInteger("sgvulkanite.realgenthreads", var5 > 0 ? var5 : Math.max(2, var6 <= 8 ? var6 - 2 : var6 * 3 / 5));
      int var8 = fxByzlMkEc[fxByzlMkEc.length - 1];
      this.fVKzTDeZuL = var7;
      this.fuIaNXpUVw = var7;
      this.faogSpfChv = Math.max(1, Math.min(var7, Math.max(2, var7 / 4)));
      this.fUUCNrqgDi = mjfWMMrHtl();
      this.fMcvysnTkW = new CGufiIhaVt(var1, var7, Integer.getInteger("sgvulkanite.realgenkeep", Math.max(1600, 2 * (var8 + 4) * (var8 + 4))));
      this.fBQhGwzOJF = this.fMcvysnTkW.mphmEgmfgg();
      this.frrgFmNJhl = new Thread(this::mbawyXcTrx, "SGVulkanite real terrain " + var1.m_46472_().m_135782_());
      this.frrgFmNJhl.setDaemon(true);
      this.frrgFmNJhl.setPriority(1);
   }

   public void start() {
      if (this.frrgFmNJhl.getState() == State.NEW) {
         this.frrgFmNJhl.start();
      }
   }

   public void mfTSIgYhSh(long var1) {
      long var3 = this.fTaQNiCZrY;
      this.fTaQNiCZrY = var1;
      long var5 = var1 - var3;
      if (var3 != 0L && var5 < 5000000000L && var5 > this.fxUwmqxPOI) {
         this.fxUwmqxPOI = var5;
      }
   }

   private static long mjfWMMrHtl() {
      long var0 = 0L;

      for (GarbageCollectorMXBean var3 : ManagementFactory.getGarbageCollectorMXBeans()) {
         String var4 = var3.getName();
         if (!var4.contains("Cycles")) {
            var0 += Math.max(0L, var3.getCollectionTime());
         }
      }

      return var0;
   }

   private void mDrwQgFXsS() {
      long var1 = System.nanoTime();
      if (var1 - this.fmBnvuLdhX >= 1000000000L && fAMOLRhpwf > 0L) {
         this.fmBnvuLdhX = var1;
         long var3 = mjfWMMrHtl();
         long var5 = var3 - this.fUUCNrqgDi;
         this.fUUCNrqgDi = var3;
         long var7 = this.fxUwmqxPOI / 1000000L;
         this.fxUwmqxPOI = 0L;
         int var9 = this.fuIaNXpUVw;
         if (var7 < fAMOLRhpwf && var5 < fAMOLRhpwf) {
            if (++this.fEhbiyqgOL >= 5 && this.fuIaNXpUVw < this.fVKzTDeZuL) {
               this.fEhbiyqgOL = 0;
               this.fuIaNXpUVw++;
            }
         } else {
            this.fEhbiyqgOL = 0;
            this.fuIaNXpUVw = Math.max(this.faogSpfChv, this.fuIaNXpUVw - Math.max(1, this.fuIaNXpUVw / 4));
         }

         if (this.fuIaNXpUVw != var9) {
            this.fMcvysnTkW.mNxcforbIL(this.fuIaNXpUVw);
            if (this.fuIaNXpUVw < var9) {
               this.fQGkaAUGWk.incrementAndGet();
            }

            if (this.fQGkaAUGWk.get() <= 20 || this.fuIaNXpUVw == this.fVKzTDeZuL) {
               Multiplayer.LOGGER.info("SGVK D0142 {} {} {} {}", new Object[]{this.fuIaNXpUVw, this.fVKzTDeZuL, var7, var5});
            }
         }
      }
   }

   public void mGamXsnCCx(int var1, int var2) {
      this.fCxNLPuGwi = new long[]{ChunkPos.m_45589_(var1 >> 4, var2 >> 4)};
      this.fpJMEjcRao = true;
   }

   public void mjrrgzJyUv(long[] var1) {
      this.fCxNLPuGwi = var1;
      this.fpJMEjcRao = var1.length > 0;
   }

   private static long mEkoIJHItW(long[] var0, int var1, int var2, int var3) {
      long var4 = Long.MAX_VALUE;

      for (long var9 : var0) {
         var4 = Math.min(var4, mnTXJSieGz(var1, var2, var3, ChunkPos.m_45592_(var9), ChunkPos.m_45602_(var9)));
      }

      return var4;
   }

   public void meFrmdBtAS() {
      this.running = false;
      this.fMcvysnTkW.mdxpObuYIc();
   }

   public String status() {
      double var1 = this.fiTnihCPbl == 0L ? 0.0 : (System.nanoTime() - this.fiTnihCPbl) / 1.0E9;
      int var3 = this.fRTNyghRWR.get();
      String var4 = this.fpUAKiQXzx
         ? ""
         : String.format(
            Locale.ROOT,
            ", %d batches (%.0f ms each: steps %d, light %d, store %d ms in all), %d stopped (you went elsewhere), waited for lods %d ms, for the server %d ms, %d to the server",
            var3,
            var3 == 0 ? 0.0 : this.fOYBROVqMj.get() / 1000000.0 / var3,
            this.fwGInoYmix.get(),
            this.fjJkNgEqtp.get(),
            this.fEzPnDpewS.get(),
            this.cancelled.get(),
            this.fzoEaCeCXx.get(),
            this.fiwhfBGYtr.get(),
            this.fVBXCBhSvy.get()
         );
      String var5 = this.fpUAKiQXzx ? "full chunks" : "lod only, " + CyFdRTYrpW.status();
      if (!this.fpUAKiQXzx && this.fOatihZNSb.get() > 0) {
         var5 = var5
            + String.format(
               Locale.ROOT,
               ", %.1f cpu ms a chunk, steps a chunk %s",
               (double)this.fMcvysnTkW.mGoFTisWTy() / this.fOatihZNSb.get(),
               this.fMcvysnTkW.mCNtGITiQI(this.fOatihZNSb.get())
            );
      }

      if (!this.fpUAKiQXzx) {
         var5 = var5 + String.format(Locale.ROOT, ", %d of %d threads (eased off %d times)", this.fuIaNXpUVw, this.fVKzTDeZuL, this.fQGkaAUGWk.get());
      }

      return String.format(
         Locale.ROOT,
         "real terrain (%s): %,d chunks (%.0f/s), %d asked%s, %s%s",
         var5,
         this.fOatihZNSb.get(),
         var1 > 0.0 ? this.fOatihZNSb.get() / var1 : 0.0,
         this.fcFDoZMmSs.size(),
         var4,
         this.fjBWFgzWhc,
         this.fpUAKiQXzx ? "" : " | sandbox " + this.fGCOyJeOTE
      );
   }

   public int mpQabJhovT() {
      return this.fOatihZNSb.get();
   }

   private void mbawyXcTrx() {
      while (this.running) {
         if (System.nanoTime() - this.fecshoSxqb > 1000000000L && !this.fpUAKiQXzx) {
            this.fecshoSxqb = System.nanoTime();
            this.fGCOyJeOTE = this.fMcvysnTkW.state();
         }

         if (!this.fpUAKiQXzx) {
            this.mDrwQgFXsS();
         }

         Long var1;
         while ((var1 = this.fvNvucNyPF.poll()) != null) {
            this.done.add(var1);
         }

         if (!this.fpJMEjcRao) {
            mhPuznUVbR(100L);
         } else if (!this.fqkPjscwCN && this.fEIIMUnzEJ.getAsBoolean() && System.nanoTime() - this.feuuQSbFyI < 20000000000L) {
            this.fjBWFgzWhc = "waiting for the lods to finish";
            this.fzoEaCeCXx.addAndGet(100L);
            mhPuznUVbR(100L);
         } else {
            this.fqkPjscwCN = true;
            if ((long)(this.fbPCmRuEdn.m_7654_().m_129903_() * 1000000.0) > 45000000L) {
               this.fjBWFgzWhc = "waiting for the server";
               this.fiwhfBGYtr.addAndGet(100L);
               mhPuznUVbR(100L);
            } else {
               int var2 = this.fpUAKiQXzx ? this.fWMocoroab - this.fcFDoZMmSs.size() : 1;
               if (var2 <= 0) {
                  mhPuznUVbR(5L);
               } else {
                  try {
                     if ((this.fpUAKiQXzx ? this.mEDmrmYKoW(var2) : this.mbdDgAgucx(var2)) == 0) {
                        if (this.fcFDoZMmSs.isEmpty()) {
                           this.fjBWFgzWhc = "all done within " + this.radius + " chunks";
                        }

                        mhPuznUVbR(250L);
                     } else {
                        long[] var3 = this.fCxNLPuGwi;
                        this.fjBWFgzWhc = var3.length == 1
                           ? "around chunk " + ChunkPos.m_45592_(var3[0]) + " " + ChunkPos.m_45602_(var3[0])
                           : "around " + var3.length + " players";
                     }
                  } catch (RuntimeException var4) {
                     Multiplayer.LOGGER.warn("Real chunk generation failed", var4);
                     mhPuznUVbR(1000L);
                  }
               }
            }
         }
      }
   }

   private int mEDmrmYKoW(int var1) {
      long[] var2 = this.fCxNLPuGwi;
      if (var2.length == 0) {
         return 0;
      }

      int var3 = ChunkPos.m_45592_(var2[0]);
      int var4 = ChunkPos.m_45602_(var2[0]);
      if (var3 != this.flbMLySfFp || var4 != this.frTlouCRbz) {
         this.flbMLySfFp = var3;
         this.frTlouCRbz = var4;
         this.fDKiZjDpoN = 0;
      }

      WorldBorder var5 = this.fbPCmRuEdn.m_6857_();
      int var6 = 0;

      label66:
      for (int var7 = this.fDKiZjDpoN; var7 <= this.radius && var6 < var1; var7++) {
         boolean var8 = true;
         int var9 = -var7;

         while (var9 <= var7 && var6 < var1) {
            for (int var10 = -var7; var10 <= var7 && var6 < var1; var10++) {
               if (Math.max(Math.abs(var9), Math.abs(var10)) == var7) {
                  int var11 = var3 + var9;
                  int var12 = var4 + var10;
                  long var13 = ChunkPos.m_45589_(var11, var12);
                  if (!this.done.contains(var13)) {
                     if (this.fcFDoZMmSs.contains(var13)) {
                        var8 = false;
                     } else if (var5.m_61927_(new ChunkPos(var11, var12)) && !this.fPxXXZFDjx.has(var11, var12)) {
                        var8 = false;
                        this.mzrTCiqbtO(var11, var12, var13);
                        var6++;
                     } else {
                        this.done.add(var13);
                     }
                  }
               }
            }

            var9++;
            continue;

            if (var8 && var6 < var1 && var7 == this.fDKiZjDpoN) {
               this.fDKiZjDpoN = var7 + 1;
            }
            continue label66;
         }
         break;
      }

      return var6;
   }

   private CIXORGIszh.NbJhDTSyqJ mKlFZcGmsM(int var1, int var2) {
      for (CIXORGIszh.NbJhDTSyqJ var4 : this.fsoANUuxZN) {
         if (Math.abs(var1 - var4.fRWFRSGgud) < 4 && Math.abs(var2 - var4.fjTKfWrjTu) < 4) {
            return var4;
         }
      }

      CIXORGIszh.NbJhDTSyqJ var5 = new CIXORGIszh.NbJhDTSyqJ();
      var5.fRWFRSGgud = var1;
      var5.fjTKfWrjTu = var2;
      this.fsoANUuxZN.add(var5);
      return var5;
   }

   private int @Nullable [] pick() {
      long[] var1 = this.fCxNLPuGwi;
      ArrayList var2 = new ArrayList();
      int[] var3 = null;
      long var4 = Long.MAX_VALUE;

      for (long var9 : var1) {
         int var11 = ChunkPos.m_45592_(var9);
         int var12 = ChunkPos.m_45602_(var9);
         CIXORGIszh.NbJhDTSyqJ var13 = this.mKlFZcGmsM(var11, var12);
         var2.add(var13);
         int[] var14 = this.pick(var11, var12, var13);
         if (var14 != null) {
            long var15 = mnTXJSieGz(var14[0], var14[1], var14[2], var11, var12);
            if (var15 < var4) {
               var3 = var14;
               var4 = var15;
            }
         }
      }

      this.fsoANUuxZN.retainAll(var2);
      return var3;
   }

   private int @Nullable [] pick(int var1, int var2, CIXORGIszh.NbJhDTSyqJ var3) {
      WorldBorder var4 = this.fbPCmRuEdn.m_6857_();
      long var5 = (long)this.radius * this.radius;
      int var7 = 0;
      int var8 = 0;
      int var9 = 0;
      int var10 = 0;
      long var11 = Long.MAX_VALUE;
      long var13 = 0L;

      for (int var15 = 0; var15 < fxByzlMkEc.length; var15++) {
         int var16 = fxByzlMkEc[var15];
         long var17 = fBSnnKCfZL[var15] == Integer.MAX_VALUE ? Long.MAX_VALUE : (long)fBSnnKCfZL[var15] * fBSnnKCfZL[var15];
         LongOpenHashSet var19 = (LongOpenHashSet)var3.fYoKZpJoAa.computeIfAbsent(var16, var0 -> new LongOpenHashSet());
         int var20 = Math.floorDiv(Math.min(fBSnnKCfZL[var15], this.radius) + var16, var16);
         int var21 = Math.floorDiv(var1, var16);
         int var22 = Math.floorDiv(var2, var16);

         for (int var23 = var21 - var20; var23 <= var21 + var20; var23++) {
            for (int var24 = var22 - var20; var24 <= var22 + var20; var24++) {
               int var25 = var23 * var16;
               int var26 = var24 * var16;
               long var27 = Math.max(0, Math.max(var25 - var1, var1 - (var25 + var16 - 1)));
               long var29 = Math.max(0, Math.max(var26 - var2, var2 - (var26 + var16 - 1)));
               long var31 = var27 * var27 + var29 * var29;
               long var33 = Math.max(Math.abs(var25 - var1), Math.abs(var25 + var16 - 1 - var1));
               long var35 = Math.max(Math.abs(var26 - var2), Math.abs(var26 + var16 - 1 - var2));
               if (var31 < var17 && var31 <= var5 && var33 * var33 + var35 * var35 >= var13 && var31 < var11) {
                  long var37 = ChunkPos.m_45589_(var25, var26);
                  if (!var19.contains(var37) && !this.mTMMzXayaN(var25, var26, var16)) {
                     boolean var39 = false;

                     for (int var40 = var25; var40 < var25 + var16 && !var39; var40++) {
                        for (int var41 = var26; var41 < var26 + var16 && !var39; var41++) {
                           long var42 = var40 - var1;
                           long var44 = var41 - var2;
                           long var46 = var42 * var42 + var44 * var44;
                           var39 = var46 >= var13
                              && var46 < var17
                              && var46 <= var5
                              && var4.m_61927_(new ChunkPos(var40, var41))
                              && !this.fPxXXZFDjx.has(var40, var41);
                        }
                     }

                     if (!var39) {
                        var19.add(var37);
                     } else {
                        var7 = var16;
                        var8 = var25;
                        var9 = var26;
                        var10 = var15;
                        var11 = var31;
                     }
                  }
               }
            }
         }

         var13 = var17;
      }

      return var7 == 0 ? null : new int[]{var8, var9, var7, var1, var2, var10};
   }

   private boolean mBhnyuBGGs(int[] var1, int var2, int var3) {
      long var4 = var1[5] == 0 ? 0L : (long)fBSnnKCfZL[var1[5] - 1] * fBSnnKCfZL[var1[5] - 1];
      long var6 = fBSnnKCfZL[var1[5]] == Integer.MAX_VALUE ? Long.MAX_VALUE : (long)fBSnnKCfZL[var1[5]] * fBSnnKCfZL[var1[5]];
      long var8 = var2 - var1[3];
      long var10 = var3 - var1[4];
      long var12 = var8 * var8 + var10 * var10;
      return var12 >= var4
         && var12 < var6
         && var12 <= (long)this.radius * this.radius
         && this.fbPCmRuEdn.m_6857_().m_61927_(new ChunkPos(var2, var3))
         && !this.fPxXXZFDjx.has(var2, var3);
   }

   private boolean mTMMzXayaN(int var1, int var2, int var3) {
      for (Object[] var5 : this.fBPzURKjKb) {
         int[] var6 = (int[])var5[0];
         if (var6[0] == var1 && var6[1] == var2 && var6[2] == var3) {
            return true;
         }
      }

      return false;
   }

   private static boolean moved(long[] var0, long[] var1) {
      if (var0.length != var1.length) {
         return true;
      }

      for (int var2 = 0; var2 < var1.length; var2++) {
         if (Math.abs(ChunkPos.m_45592_(var0[var2]) - ChunkPos.m_45592_(var1[var2])) >= 2
            || Math.abs(ChunkPos.m_45602_(var0[var2]) - ChunkPos.m_45602_(var1[var2])) >= 2) {
            return true;
         }
      }

      return false;
   }

   private static long mnTXJSieGz(int var0, int var1, int var2, int var3, int var4) {
      long var5 = Math.max(0, Math.max(var0 - var3, var3 - (var0 + var2 - 1)));
      long var7 = Math.max(0, Math.max(var1 - var4, var4 - (var1 + var2 - 1)));
      return var5 * var5 + var7 * var7;
   }

   private int mbdDgAgucx(int var1) {
      long[] var2 = this.fCxNLPuGwi;
      if (moved(this.fbKUdTuUAe, var2)) {
         this.fbKUdTuUAe = var2;
         this.fMcvysnTkW.mAEyLlpwuY((var1x, var2x, var3x, var4) -> Math.min(mEkoIJHItW(var2, var1x, var2x, var3x), 2147483647L) << 32 | var4);
         long var3 = (long)(this.radius + 2) * (this.radius + 2);

         for (int var5 = this.fBPzURKjKb.size() - 1; var5 >= 0; var5--) {
            int[] var6 = (int[])this.fBPzURKjKb.get(var5)[0];
            if (mEkoIJHItW(var2, var6[0], var6[1], var6[2]) > var3) {
               this.mlrZsdoHvU(var5);
            }
         }
      }

      int var16 = 0;

      for (Object[] var19 : this.fBPzURKjKb) {
         int[] var22 = (int[])var19[0];
         var16 += var22[2] * var22[2];
      }

      while (true) {
         int[] var17 = this.pick();
         if (var17 == null) {
            break;
         }

         if (var16 < fqOknXCIgy && this.fBPzURKjKb.size() < 16) {
            this.fBPzURKjKb
               .add(
                  new Object[]{
                     var17, this.fMcvysnTkW.muxpIocvrb(var17[0], var17[1], var17[2], (var2x, var3x) -> this.mBhnyuBGGs(var17, var2x, var3x)), System.nanoTime()
                  }
               );
            var16 += var17[2] * var17[2];
         } else {
            int var20 = -1;
            long var23 = -1L;

            for (int var8 = 0; var8 < this.fBPzURKjKb.size(); var8++) {
               int[] var9 = (int[])this.fBPzURKjKb.get(var8)[0];
               long var10 = mEkoIJHItW(var2, var9[0], var9[1], var9[2]);
               if (var10 > var23) {
                  var23 = var10;
                  var20 = var8;
               }
            }

            if (var20 < 0 || Math.sqrt(var23) - Math.sqrt(mEkoIJHItW(var2, var17[0], var17[1], var17[2])) < 8.0) {
               break;
            }

            int[] var27 = (int[])this.fBPzURKjKb.get(var20)[0];
            var16 -= var27[2] * var27[2];
            this.mlrZsdoHvU(var20);
         }
      }

      if (this.fBPzURKjKb.isEmpty()) {
         return 0;
      }

      CompletableFuture[] var18 = this.fBPzURKjKb.stream().map(var0 -> var0[1]).toArray(CompletableFuture[]::new);

      try {
         CompletableFuture.anyOf(var18).get(250L, TimeUnit.MILLISECONDS);
      } catch (TimeoutException var13) {
         for (Object[] var7 : this.fBPzURKjKb) {
            long var28 = System.nanoTime() - (Long)var7[2];
            if (var28 > 90000000000L && var7.length == 3) {
               int[] var31 = (int[])var7[0];
               Multiplayer.LOGGER
                  .warn(
                     "SGVK D0143 {} {} {} {} {}",
                     new Object[]{var31[0], var31[1], var31[2], var28 / 1000000000L, this.fMcvysnTkW.mcroCXQeFY(var31[0], var31[1], var31[2])}
                  );
               var7[2] = System.nanoTime();
            }
         }

         return 1;
      } catch (InterruptedException var14) {
         Thread.currentThread().interrupt();
         return 0;
      } catch (ExecutionException var15) {
      }

      for (int var21 = 0; var21 < this.fBPzURKjKb.size(); var21++) {
         if (var18[var21].isDone()) {
            Object[] var25 = this.fBPzURKjKb.remove(var21);
            int[] var26 = (int[])var25[0];

            for (CIXORGIszh.NbJhDTSyqJ var30 : this.fsoANUuxZN) {
               if (var30.fRWFRSGgud == var26[3] && var30.fjTKfWrjTu == var26[4]
                  || Math.abs(var30.fRWFRSGgud - var26[3]) < 4 && Math.abs(var30.fjTKfWrjTu - var26[4]) < 4) {
                  ((LongOpenHashSet)var30.fYoKZpJoAa.computeIfAbsent(var26[2], var0 -> new LongOpenHashSet())).add(ChunkPos.m_45589_(var26[0], var26[1]));
                  break;
               }
            }

            try {
               this.fwGInoYmix.addAndGet((System.nanoTime() - (Long)var25[2]) / 1000000L);
               this.mfWgIRpmeG((Long2ObjectOpenHashMap<ProtoChunk>)var18[var21].join(), var26);
            } catch (RuntimeException var12) {
               this.mrfBWDaPhN(var26[0], var26[1], var26[2], var12);
            }

            this.fMcvysnTkW.mFyrUKBRyF(var26[3], var26[4], this.fPxXXZFDjx::has);
            break;
         }
      }

      return 1;
   }

   private void mlrZsdoHvU(int var1) {
      Object[] var2 = this.fBPzURKjKb.remove(var1);
      int[] var3 = (int[])var2[0];
      CompletableFuture var4 = (CompletableFuture)var2[1];
      Long2ObjectOpenHashMap var5 = var4.isDone() ? (Long2ObjectOpenHashMap)var4.join() : this.fMcvysnTkW.cancel(var4);
      this.cancelled.incrementAndGet();
      if (!var5.isEmpty()) {
         this.mfWgIRpmeG(var5, var3);
      }
   }

   private void mrfBWDaPhN(int var1, int var2, int var3, Throwable var4) {
      Multiplayer.LOGGER.warn("Real chunk generation failed in the batch at chunk {} {}, the server makes those", new Object[]{var1, var2, var4});

      for (int var5 = var1; var5 < var1 + var3; var5++) {
         for (int var6 = var2; var6 < var2 + var3; var6++) {
            long var7 = ChunkPos.m_45589_(var5, var6);
            if (this.running && !this.fPxXXZFDjx.has(var5, var6) && !this.fcFDoZMmSs.contains(var7)) {
               this.fVBXCBhSvy.incrementAndGet();
               this.mzrTCiqbtO(var5, var6, var7);
            }
         }
      }
   }

   private void mfWgIRpmeG(Long2ObjectOpenHashMap<ProtoChunk> var1, int[] var2) {
      int var3 = var2[0];
      int var4 = var2[1];
      int var5 = var2[2];

      try {
         long var6 = System.nanoTime();
         long var8 = var6;
         CGHJSwcFxT.into(this.fbPCmRuEdn, var1);
         Long2ObjectOpenHashMap var10 = CUAgnBiiFg.mVauQSkAqe(var1, var3, var4, var5, this.fbPCmRuEdn.m_151559_(), this.fBQhGwzOJF);
         long var11 = System.nanoTime();
         this.fjJkNgEqtp.addAndGet((var11 - var8) / 1000000L);
         if (this.fRTNyghRWR.get() < 4 || this.fRTNyghRWR.get() % 10 == 0) {
            Multiplayer.LOGGER
               .info(
                  "SGVK D0144 {} {} {} {} {} {}",
                  new Object[]{var3, var4, var5, this.fMcvysnTkW.mIRKrvQnzo(), (System.nanoTime() - var8) / 1000000L, this.fMcvysnTkW.chunks()}
               );
         }

         AtomicInteger var13 = new AtomicInteger();
         ArrayList var14 = new ArrayList();

         for (int var15 = var3; var15 < var3 + var5; var15++) {
            int var16 = var15;
            var14.add(
               CompletableFuture.runAsync(
                  () -> {
                     for (int var8x = var4; var8x < var4 + var5 && this.running; var8x++) {
                        if (var1.containsKey(ChunkPos.m_45589_(var16, var8x))
                           && this.mBhnyuBGGs(var2, var16, var8x)
                           && this.store((ProtoChunk)var1.get(ChunkPos.m_45589_(var16, var8x)), var10, var16, var8x)) {
                           var13.incrementAndGet();
                        }
                     }
                  },
                  this.fBQhGwzOJF
               )
            );
         }

         CompletableFuture.allOf(var14.toArray(new CompletableFuture[0])).join();
         this.fEzPnDpewS.addAndGet((System.nanoTime() - var11) / 1000000L);
         this.fOYBROVqMj.addAndGet(System.nanoTime() - var6);
         this.fRTNyghRWR.incrementAndGet();
         if (var13.get() > 0 && this.fiTnihCPbl == 0L) {
            this.fiTnihCPbl = System.nanoTime();
         }

         this.fOatihZNSb.addAndGet(var13.get());
      } catch (RuntimeException | LinkageError var17) {
         this.mrfBWDaPhN(var3, var4, var5, var17);
      }
   }

   private boolean store(@Nullable ProtoChunk var1, Long2ObjectOpenHashMap<DataLayer[][]> var2, int var3, int var4) {
      if (!this.fPxXXZFDjx.has(var3, var4) && this.fbPCmRuEdn.m_6857_().m_61927_(new ChunkPos(var3, var4))) {
         if (var1 != null && var1.m_6415_().m_62427_(ChunkStatus.f_62322_)) {
            DataLayer[][] var12 = (DataLayer[][])var2.get(ChunkPos.m_45589_(var3, var4));
            LevelChunkSection[] var6 = var1.m_7103_();
            LevelChunkSection[] var7 = new LevelChunkSection[var6.length];
            int[] var8 = new int[256];
            Arrays.fill(var8, this.fbPCmRuEdn.m_141937_());

            for (int var9 = var6.length - 1; var9 >= 0; var9--) {
               if (!var6[var9].m_188008_()) {
                  var7[var9] = CpfqMYBwHy.mjZEpZZrFH(var6[var9]);

                  for (int var10 = 0; var10 < 256; var10++) {
                     if (var8[var10] == this.fbPCmRuEdn.m_141937_()) {
                        for (int var11 = 15; var11 >= 0; var11--) {
                           if (!var6[var9].m_62982_(var10 & 15, var11, var10 >> 4).m_60795_()) {
                              var8[var10] = this.fbPCmRuEdn.m_141937_() + var9 * 16 + var11 + 1;
                              break;
                           }
                        }
                     }
                  }
               }
            }

            return this.fPxXXZFDjx.storeGenerated(var3, var4, this.fbPCmRuEdn.m_141937_(), this.fbPCmRuEdn.m_151560_(), var7, var12[0], var12[1], var8);
         } else {
            this.fVBXCBhSvy.incrementAndGet();
            long var5 = ChunkPos.m_45589_(var3, var4);
            if (this.running && !this.fcFDoZMmSs.contains(var5)) {
               this.mzrTCiqbtO(var3, var4, var5);
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private void mzrTCiqbtO(int var1, int var2, long var3) {
      MinecraftServer var5 = this.fbPCmRuEdn.m_7654_();
      if (var5.m_130010_()) {
         this.fcFDoZMmSs.add(var3);
         ChunkPos var6 = new ChunkPos(var1, var2);
         ServerThreads.loadFull(this.fbPCmRuEdn, var1, var2, fxrlTxdrjJ, var5x -> this.answer(var5, var6, var3, var5x));
      }
   }

   private void answer(MinecraftServer var1, ChunkPos var2, long var3, @Nullable ChunkAccess var5) {
      if (!ServerThreads.owns(this.fbPCmRuEdn, var2.f_45578_, var2.f_45579_)) {
         ServerThreads.runAt(this.fbPCmRuEdn, var2.f_45578_, var2.f_45579_, () -> this.answer(var1, var2, var3, var5));
      } else {
         try {
            if (var5 instanceof LevelChunk var6 && this.running) {
               this.fPxXXZFDjx.capture(var6, true);
               if (this.fiTnihCPbl == 0L) {
                  this.fiTnihCPbl = System.nanoTime();
               }

               this.fOatihZNSb.incrementAndGet();
            }
         } finally {
            ServerThreads.release(this.fbPCmRuEdn, var2.f_45578_, var2.f_45579_, fxrlTxdrjJ);
            this.fcFDoZMmSs.remove(var3);
            this.fvNvucNyPF.add(var3);
         }
      }
   }

   private static void mhPuznUVbR(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var3) {
         Thread.currentThread().interrupt();
      }
   }

   public interface NUinAilgRX {
      boolean has(int var1, int var2);

      boolean storeGenerated(int var1, int var2, int var3, int var4, LevelChunkSection[] var5, DataLayer[] var6, DataLayer[] var7, int[] var8);

      void capture(LevelChunk var1, boolean var2);
   }

   private static final class NbJhDTSyqJ {
      final Int2ObjectOpenHashMap<LongOpenHashSet> fYoKZpJoAa = new Int2ObjectOpenHashMap();
      int fRWFRSGgud = Integer.MIN_VALUE;
      int fjTKfWrjTu;
   }
}
