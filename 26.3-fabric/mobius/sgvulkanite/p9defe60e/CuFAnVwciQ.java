package mobius.sgvulkanite.p9defe60e;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.lang.Thread.State;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.Arrays;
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
import mobius.sgvulkanite.p508260dd.CtchGOuQCd;
import mobius.sgvulkanite.pf1225590.CoUFXitWzo;
import mobius.sgvulkanite.pf1225590.CugbXbxifF;
import mobius.sgvulkanite.platform.Registration;
import mobius.sgvulkanite.platform.ServerThreads;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.TicketType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.DataLayer;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import org.jspecify.annotations.Nullable;

public final class CuFAnVwciQ {
   private static final boolean fcSfjEWDjW = Boolean.getBoolean("sgvulkanite.realgenserver")
      || "full_chunks".equals(System.getProperty("sgvulkanite.realgenmethod"));
   private static final int fQbSLyKkfa = Integer.getInteger("sgvulkanite.realgenbatch", 0);
   private static final int[] fdqPCWZkmG = fQbSLyKkfa > 0 ? new int[]{fQbSLyKkfa} : new int[]{8, 16, 32};
   private static final int[] fOpUCZGYPS = fQbSLyKkfa > 0 ? new int[]{Integer.MAX_VALUE} : new int[]{16, 32, Integer.MAX_VALUE};
   public static final boolean OFF = Boolean.getBoolean("sgvulkanite.norealgen");
   public static final boolean ON = Boolean.getBoolean("sgvulkanite.realgen");
   private static final long fRpdbTecSa = 45000000L;
   public static TicketType fFeQWyutIw;
   private static final long frPhfqAyfs = Long.getLong("sgvulkanite.realgenhitchms", 100L);
   private static final int fWqAeokkCY = 5;
   private final ServerLevel fOoWbhLfpF;
   private final CuFAnVwciQ.NshvikpFvL flGqyVBdWO;
   private final int radius;
   private final int ffLftPSMIl;
   private final BooleanSupplier fMjDsugQtN;
   private final LongOpenHashSet done = new LongOpenHashSet();
   private final Set<Long> fLdqszRvSE = ConcurrentHashMap.newKeySet();
   private final ConcurrentLinkedQueue<Long> frEMhaZbJo = new ConcurrentLinkedQueue<>();
   private volatile long[] fsFPUMwXys = new long[0];
   private volatile boolean fAZlhiSARI;
   private volatile boolean running = true;
   private final AtomicInteger fQXwgTwpUb = new AtomicInteger();
   private final Executor fCiyjfcqpf;
   private final CoUFXitWzo fpEhrcucIQ;
   private final AtomicLong fFCOYxkKHo = new AtomicLong();
   private final AtomicInteger fodhLdvvlx = new AtomicInteger();
   private final AtomicInteger cancelled = new AtomicInteger();
   private final AtomicInteger fnpdKnNMmH = new AtomicInteger();
   private final AtomicLong foupIpivzI = new AtomicLong();
   private final AtomicLong fhrEBzsrai = new AtomicLong();
   private final AtomicLong faPWmZEKZy = new AtomicLong();
   private final AtomicLong fWgeOKbCPO = new AtomicLong();
   private final AtomicLong ffgTdYlKGq = new AtomicLong();
   private volatile long fRSUOwBjOg;
   private volatile String fZmCSelIDu = "starting";
   private int fQcyflOBqx;
   private int fYdsvOpSig = Integer.MIN_VALUE;
   private int fYEwLUPrTD;
   private final boolean faRqfguTXM = fcSfjEWDjW;
   private final Thread ffBSGooNhz;
   private long fjiWeIprpE;
   private volatile long fQjIeMUEEq;
   private final int fZLKNJycBZ;
   private final int fREVrFpPxK;
   private int foBHtOybAm;
   private long fwdqQYIiea;
   private long fYfmDxAWom;
   private int fJZqtCazlc;
   private final AtomicInteger flgYUekVsV = new AtomicInteger();
   private volatile String fUPbtPJyXN = "";
   private boolean faSPpbRQcR;
   private final long fDBarAjQEU = System.nanoTime();
   private long fpfEFxNjzM;
   private final List<CuFAnVwciQ.NENMoDtcHL> fWhLeJLVhu = new ArrayList<>();
   private final List<Object[]> fPjnjCGFuw = new ArrayList<>();
   private static final int flWoQzettl = Integer.getInteger("sgvulkanite.realgenasked", 2048);
   private long[] frdTMhoLxU = new long[0];

   public static void init() {
   }

   public CuFAnVwciQ(ServerLevel var1, CuFAnVwciQ.NshvikpFvL var2, int var3, BooleanSupplier var4) {
      this(var1, var2, var3, var4, 0);
   }

   public CuFAnVwciQ(ServerLevel var1, CuFAnVwciQ.NshvikpFvL var2, int var3, BooleanSupplier var4, int var5) {
      this.fOoWbhLfpF = var1;
      this.flGqyVBdWO = var2;
      this.radius = var3;
      this.fMjDsugQtN = var4;
      this.ffLftPSMIl = Math.max(16, Runtime.getRuntime().availableProcessors() * 4);
      int var6 = Runtime.getRuntime().availableProcessors();
      int var7 = Integer.getInteger("sgvulkanite.realgenthreads", var5 > 0 ? var5 : Math.max(2, var6 <= 8 ? var6 - 2 : var6 * 3 / 5));
      int var8 = fdqPCWZkmG[fdqPCWZkmG.length - 1];
      this.fZLKNJycBZ = var7;
      this.foBHtOybAm = var7;
      this.fREVrFpPxK = Math.max(1, Math.min(var7, Math.max(2, var7 / 4)));
      this.fwdqQYIiea = mXJwvvHTBf();
      this.fpEhrcucIQ = new CoUFXitWzo(var1, var7, Integer.getInteger("sgvulkanite.realgenkeep", Math.max(1600, 2 * (var8 + 4) * (var8 + 4))));
      this.fCiyjfcqpf = this.fpEhrcucIQ.mJOWryUCSH();
      this.ffBSGooNhz = new Thread(this::mSaBYGWQlS, "SGVulkanite real terrain " + var1.dimension().identifier());
      this.ffBSGooNhz.setDaemon(true);
      this.ffBSGooNhz.setPriority(1);
   }

   public void start() {
      if (this.ffBSGooNhz.getState() == State.NEW) {
         this.ffBSGooNhz.start();
      }
   }

   public void mPrQjVnmlR(long var1) {
      long var3 = this.fjiWeIprpE;
      this.fjiWeIprpE = var1;
      long var5 = var1 - var3;
      if (var3 != 0L && var5 < 5000000000L && var5 > this.fQjIeMUEEq) {
         this.fQjIeMUEEq = var5;
      }
   }

   private static long mXJwvvHTBf() {
      long var0 = 0L;

      for (GarbageCollectorMXBean var3 : ManagementFactory.getGarbageCollectorMXBeans()) {
         String var4 = var3.getName();
         if (!var4.contains("Cycles")) {
            var0 += Math.max(0L, var3.getCollectionTime());
         }
      }

      return var0;
   }

   private void mhjanLGKTY() {
      long var1 = System.nanoTime();
      if (var1 - this.fYfmDxAWom >= 1000000000L && frPhfqAyfs > 0L) {
         this.fYfmDxAWom = var1;
         long var3 = mXJwvvHTBf();
         long var5 = var3 - this.fwdqQYIiea;
         this.fwdqQYIiea = var3;
         long var7 = this.fQjIeMUEEq / 1000000L;
         this.fQjIeMUEEq = 0L;
         int var9 = this.foBHtOybAm;
         if (var7 < frPhfqAyfs && var5 < frPhfqAyfs) {
            if (++this.fJZqtCazlc >= 5 && this.foBHtOybAm < this.fZLKNJycBZ) {
               this.fJZqtCazlc = 0;
               this.foBHtOybAm++;
            }
         } else {
            this.fJZqtCazlc = 0;
            this.foBHtOybAm = Math.max(this.fREVrFpPxK, this.foBHtOybAm - Math.max(1, this.foBHtOybAm / 4));
         }

         if (this.foBHtOybAm != var9) {
            this.fpEhrcucIQ.mRwbCFwCcA(this.foBHtOybAm);
            if (this.foBHtOybAm < var9) {
               this.flgYUekVsV.incrementAndGet();
            }

            if (this.flgYUekVsV.get() <= 20 || this.foBHtOybAm == this.fZLKNJycBZ) {
               Multiplayer.LOGGER.info("SGVK D0159 {} {} {} {}", new Object[]{this.foBHtOybAm, this.fZLKNJycBZ, var7, var5});
            }
         }
      }
   }

   public void mtRgkkKyed(int var1, int var2) {
      this.fsFPUMwXys = new long[]{ChunkPos.pack(var1 >> 4, var2 >> 4)};
      this.fAZlhiSARI = true;
   }

   public void mCZeXJHLLr(long[] var1) {
      this.fsFPUMwXys = var1;
      this.fAZlhiSARI = var1.length > 0;
   }

   private static long mLljZFwbyX(long[] var0, int var1, int var2, int var3) {
      long var4 = Long.MAX_VALUE;

      for (long var9 : var0) {
         var4 = Math.min(var4, mqxBAzaVYa(var1, var2, var3, ChunkPos.getX(var9), ChunkPos.getZ(var9)));
      }

      return var4;
   }

   public void mBcJOfMFFN() {
      this.running = false;
      this.fpEhrcucIQ.mpOBUiGqiK();
   }

   public String status() {
      double var1 = this.fRSUOwBjOg == 0L ? 0.0 : (System.nanoTime() - this.fRSUOwBjOg) / 1.0E9;
      int var3 = this.fodhLdvvlx.get();
      String var4 = this.faRqfguTXM
         ? ""
         : String.format(
            Locale.ROOT,
            ", %d batches (%.0f ms each: steps %d, light %d, store %d ms in all), %d stopped (you went elsewhere), waited for lods %d ms, for the server %d ms, %d to the server",
            var3,
            var3 == 0 ? 0.0 : this.fFCOYxkKHo.get() / 1000000.0 / var3,
            this.foupIpivzI.get(),
            this.fhrEBzsrai.get(),
            this.faPWmZEKZy.get(),
            this.cancelled.get(),
            this.fWgeOKbCPO.get(),
            this.ffgTdYlKGq.get(),
            this.fnpdKnNMmH.get()
         );
      String var5 = this.faRqfguTXM ? "full chunks" : "lod only, " + CtchGOuQCd.status();
      if (!this.faRqfguTXM && this.fQXwgTwpUb.get() > 0) {
         var5 = var5
            + String.format(
               Locale.ROOT,
               ", %.1f cpu ms a chunk, steps a chunk %s",
               (double)this.fpEhrcucIQ.mRVfxgsFBt() / this.fQXwgTwpUb.get(),
               this.fpEhrcucIQ.mHTYrVEYsc(this.fQXwgTwpUb.get())
            );
      }

      if (!this.faRqfguTXM) {
         var5 = var5 + String.format(Locale.ROOT, ", %d of %d threads (eased off %d times)", this.foBHtOybAm, this.fZLKNJycBZ, this.flgYUekVsV.get());
      }

      return String.format(
         Locale.ROOT,
         "real terrain (%s): %,d chunks (%.0f/s), %d asked%s, %s%s",
         var5,
         this.fQXwgTwpUb.get(),
         var1 > 0.0 ? this.fQXwgTwpUb.get() / var1 : 0.0,
         this.fLdqszRvSE.size(),
         var4,
         this.fZmCSelIDu,
         this.faRqfguTXM ? "" : " | sandbox " + this.fUPbtPJyXN
      );
   }

   public int mcsivXviGa() {
      return this.fQXwgTwpUb.get();
   }

   private void mSaBYGWQlS() {
      while (this.running) {
         if (System.nanoTime() - this.fpfEFxNjzM > 1000000000L && !this.faRqfguTXM) {
            this.fpfEFxNjzM = System.nanoTime();
            this.fUPbtPJyXN = this.fpEhrcucIQ.state();
         }

         if (!this.faRqfguTXM) {
            this.mhjanLGKTY();
         }

         Long var1;
         while ((var1 = this.frEMhaZbJo.poll()) != null) {
            this.done.add(var1);
         }

         if (!this.fAZlhiSARI) {
            mhEgDXLpNt(100L);
         } else if (!this.faSPpbRQcR && this.fMjDsugQtN.getAsBoolean() && System.nanoTime() - this.fDBarAjQEU < 20000000000L) {
            this.fZmCSelIDu = "waiting for the lods to finish";
            this.fWgeOKbCPO.addAndGet(100L);
            mhEgDXLpNt(100L);
         } else {
            this.faSPpbRQcR = true;
            if (this.fOoWbhLfpF.getServer().getAverageTickTimeNanos() > 45000000L) {
               this.fZmCSelIDu = "waiting for the server";
               this.ffgTdYlKGq.addAndGet(100L);
               mhEgDXLpNt(100L);
            } else {
               int var2 = this.faRqfguTXM ? this.ffLftPSMIl - this.fLdqszRvSE.size() : 1;
               if (var2 <= 0) {
                  mhEgDXLpNt(5L);
               } else {
                  try {
                     if ((this.faRqfguTXM ? this.mWdjrWcGbO(var2) : this.mOxSYOuXyk(var2)) == 0) {
                        if (this.fLdqszRvSE.isEmpty()) {
                           this.fZmCSelIDu = "all done within " + this.radius + " chunks";
                        }

                        mhEgDXLpNt(250L);
                     } else {
                        long[] var3 = this.fsFPUMwXys;
                        this.fZmCSelIDu = var3.length == 1
                           ? "around chunk " + ChunkPos.getX(var3[0]) + " " + ChunkPos.getZ(var3[0])
                           : "around " + var3.length + " players";
                     }
                  } catch (RuntimeException var4) {
                     Multiplayer.LOGGER.warn("Real chunk generation failed", var4);
                     mhEgDXLpNt(1000L);
                  }
               }
            }
         }
      }
   }

   private int mWdjrWcGbO(int var1) {
      long[] var2 = this.fsFPUMwXys;
      if (var2.length == 0) {
         return 0;
      }

      int var3 = ChunkPos.getX(var2[0]);
      int var4 = ChunkPos.getZ(var2[0]);
      if (var3 != this.fYdsvOpSig || var4 != this.fYEwLUPrTD) {
         this.fYdsvOpSig = var3;
         this.fYEwLUPrTD = var4;
         this.fQcyflOBqx = 0;
      }

      WorldBorder var5 = this.fOoWbhLfpF.getWorldBorder();
      int var6 = 0;

      label66:
      for (int var7 = this.fQcyflOBqx; var7 <= this.radius && var6 < var1; var7++) {
         boolean var8 = true;
         int var9 = -var7;

         while (var9 <= var7 && var6 < var1) {
            for (int var10 = -var7; var10 <= var7 && var6 < var1; var10++) {
               if (Math.max(Math.abs(var9), Math.abs(var10)) == var7) {
                  int var11 = var3 + var9;
                  int var12 = var4 + var10;
                  long var13 = ChunkPos.pack(var11, var12);
                  if (!this.done.contains(var13)) {
                     if (this.fLdqszRvSE.contains(var13)) {
                        var8 = false;
                     } else if (var5.isWithinBounds(new ChunkPos(var11, var12)) && !this.flGqyVBdWO.has(var11, var12)) {
                        var8 = false;
                        this.mLqKNquSEN(var11, var12, var13);
                        var6++;
                     } else {
                        this.done.add(var13);
                     }
                  }
               }
            }

            var9++;
            continue;

            if (var8 && var6 < var1 && var7 == this.fQcyflOBqx) {
               this.fQcyflOBqx = var7 + 1;
            }
            continue label66;
         }
         break;
      }

      return var6;
   }

   private CuFAnVwciQ.NENMoDtcHL myqzffghhd(int var1, int var2) {
      for (CuFAnVwciQ.NENMoDtcHL var4 : this.fWhLeJLVhu) {
         if (Math.abs(var1 - var4.fLPgPAouLw) < 4 && Math.abs(var2 - var4.fHmcxJFwqM) < 4) {
            return var4;
         }
      }

      CuFAnVwciQ.NENMoDtcHL var5 = new CuFAnVwciQ.NENMoDtcHL();
      var5.fLPgPAouLw = var1;
      var5.fHmcxJFwqM = var2;
      this.fWhLeJLVhu.add(var5);
      return var5;
   }

   private int @Nullable [] pick() {
      long[] var1 = this.fsFPUMwXys;
      ArrayList var2 = new ArrayList();
      int[] var3 = null;
      long var4 = Long.MAX_VALUE;

      for (long var9 : var1) {
         int var11 = ChunkPos.getX(var9);
         int var12 = ChunkPos.getZ(var9);
         CuFAnVwciQ.NENMoDtcHL var13 = this.myqzffghhd(var11, var12);
         var2.add(var13);
         int[] var14 = this.pick(var11, var12, var13);
         if (var14 != null) {
            long var15 = mqxBAzaVYa(var14[0], var14[1], var14[2], var11, var12);
            if (var15 < var4) {
               var3 = var14;
               var4 = var15;
            }
         }
      }

      this.fWhLeJLVhu.retainAll(var2);
      return var3;
   }

   private int @Nullable [] pick(int var1, int var2, CuFAnVwciQ.NENMoDtcHL var3) {
      WorldBorder var4 = this.fOoWbhLfpF.getWorldBorder();
      long var5 = (long)this.radius * this.radius;
      int var7 = 0;
      int var8 = 0;
      int var9 = 0;
      int var10 = 0;
      long var11 = Long.MAX_VALUE;
      long var13 = 0L;

      for (int var15 = 0; var15 < fdqPCWZkmG.length; var15++) {
         int var16 = fdqPCWZkmG[var15];
         long var17 = fOpUCZGYPS[var15] == Integer.MAX_VALUE ? Long.MAX_VALUE : (long)fOpUCZGYPS[var15] * fOpUCZGYPS[var15];
         LongOpenHashSet var19 = (LongOpenHashSet)var3.fPlYpRrnFR.computeIfAbsent(var16, var0 -> new LongOpenHashSet());
         int var20 = Math.floorDiv(Math.min(fOpUCZGYPS[var15], this.radius) + var16, var16);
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
                  long var37 = ChunkPos.pack(var25, var26);
                  if (!var19.contains(var37) && !this.msuJAFhdRA(var25, var26, var16)) {
                     boolean var39 = false;

                     for (int var40 = var25; var40 < var25 + var16 && !var39; var40++) {
                        for (int var41 = var26; var41 < var26 + var16 && !var39; var41++) {
                           long var42 = var40 - var1;
                           long var44 = var41 - var2;
                           long var46 = var42 * var42 + var44 * var44;
                           var39 = var46 >= var13
                              && var46 < var17
                              && var46 <= var5
                              && var4.isWithinBounds(new ChunkPos(var40, var41))
                              && !this.flGqyVBdWO.has(var40, var41);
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

   private boolean mvGbCTAGHg(int[] var1, int var2, int var3) {
      long var4 = var1[5] == 0 ? 0L : (long)fOpUCZGYPS[var1[5] - 1] * fOpUCZGYPS[var1[5] - 1];
      long var6 = fOpUCZGYPS[var1[5]] == Integer.MAX_VALUE ? Long.MAX_VALUE : (long)fOpUCZGYPS[var1[5]] * fOpUCZGYPS[var1[5]];
      long var8 = var2 - var1[3];
      long var10 = var3 - var1[4];
      long var12 = var8 * var8 + var10 * var10;
      return var12 >= var4
         && var12 < var6
         && var12 <= (long)this.radius * this.radius
         && this.fOoWbhLfpF.getWorldBorder().isWithinBounds(new ChunkPos(var2, var3))
         && !this.flGqyVBdWO.has(var2, var3);
   }

   private boolean msuJAFhdRA(int var1, int var2, int var3) {
      for (Object[] var5 : this.fPjnjCGFuw) {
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
         if (Math.abs(ChunkPos.getX(var0[var2]) - ChunkPos.getX(var1[var2])) >= 2 || Math.abs(ChunkPos.getZ(var0[var2]) - ChunkPos.getZ(var1[var2])) >= 2) {
            return true;
         }
      }

      return false;
   }

   private static long mqxBAzaVYa(int var0, int var1, int var2, int var3, int var4) {
      long var5 = Math.max(0, Math.max(var0 - var3, var3 - (var0 + var2 - 1)));
      long var7 = Math.max(0, Math.max(var1 - var4, var4 - (var1 + var2 - 1)));
      return var5 * var5 + var7 * var7;
   }

   private int mOxSYOuXyk(int var1) {
      long[] var2 = this.fsFPUMwXys;
      if (moved(this.frdTMhoLxU, var2)) {
         this.frdTMhoLxU = var2;
         this.fpEhrcucIQ.mNtzqSeMfK((var1x, var2x, var3x, var4) -> Math.min(mLljZFwbyX(var2, var1x, var2x, var3x), 2147483647L) << 32 | var4);
         long var3 = (long)(this.radius + 2) * (this.radius + 2);

         for (int var5 = this.fPjnjCGFuw.size() - 1; var5 >= 0; var5--) {
            int[] var6 = (int[])this.fPjnjCGFuw.get(var5)[0];
            if (mLljZFwbyX(var2, var6[0], var6[1], var6[2]) > var3) {
               this.mmBuDJlKJY(var5);
            }
         }
      }

      int var16 = 0;

      for (Object[] var19 : this.fPjnjCGFuw) {
         int[] var22 = (int[])var19[0];
         var16 += var22[2] * var22[2];
      }

      while (true) {
         int[] var17 = this.pick();
         if (var17 == null) {
            break;
         }

         if (var16 < flWoQzettl && this.fPjnjCGFuw.size() < 16) {
            this.fPjnjCGFuw
               .add(
                  new Object[]{
                     var17, this.fpEhrcucIQ.mTEcQBxOFx(var17[0], var17[1], var17[2], (var2x, var3x) -> this.mvGbCTAGHg(var17, var2x, var3x)), System.nanoTime()
                  }
               );
            var16 += var17[2] * var17[2];
         } else {
            int var20 = -1;
            long var23 = -1L;

            for (int var8 = 0; var8 < this.fPjnjCGFuw.size(); var8++) {
               int[] var9 = (int[])this.fPjnjCGFuw.get(var8)[0];
               long var10 = mLljZFwbyX(var2, var9[0], var9[1], var9[2]);
               if (var10 > var23) {
                  var23 = var10;
                  var20 = var8;
               }
            }

            if (var20 < 0 || Math.sqrt(var23) - Math.sqrt(mLljZFwbyX(var2, var17[0], var17[1], var17[2])) < 8.0) {
               break;
            }

            int[] var27 = (int[])this.fPjnjCGFuw.get(var20)[0];
            var16 -= var27[2] * var27[2];
            this.mmBuDJlKJY(var20);
         }
      }

      if (this.fPjnjCGFuw.isEmpty()) {
         return 0;
      }

      CompletableFuture[] var18 = this.fPjnjCGFuw.stream().map(var0 -> var0[1]).toArray(CompletableFuture[]::new);

      try {
         CompletableFuture.anyOf(var18).get(250L, TimeUnit.MILLISECONDS);
      } catch (TimeoutException var13) {
         for (Object[] var7 : this.fPjnjCGFuw) {
            long var28 = System.nanoTime() - (Long)var7[2];
            if (var28 > 90000000000L && var7.length == 3) {
               int[] var31 = (int[])var7[0];
               Multiplayer.LOGGER
                  .warn(
                     "SGVK D0160 {} {} {} {} {}",
                     new Object[]{var31[0], var31[1], var31[2], var28 / 1000000000L, this.fpEhrcucIQ.mzXhjYAoMP(var31[0], var31[1], var31[2])}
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

      for (int var21 = 0; var21 < this.fPjnjCGFuw.size(); var21++) {
         if (var18[var21].isDone()) {
            Object[] var25 = this.fPjnjCGFuw.remove(var21);
            int[] var26 = (int[])var25[0];

            for (CuFAnVwciQ.NENMoDtcHL var30 : this.fWhLeJLVhu) {
               if (var30.fLPgPAouLw == var26[3] && var30.fHmcxJFwqM == var26[4]
                  || Math.abs(var30.fLPgPAouLw - var26[3]) < 4 && Math.abs(var30.fHmcxJFwqM - var26[4]) < 4) {
                  ((LongOpenHashSet)var30.fPlYpRrnFR.computeIfAbsent(var26[2], var0 -> new LongOpenHashSet())).add(ChunkPos.pack(var26[0], var26[1]));
                  break;
               }
            }

            try {
               this.foupIpivzI.addAndGet((System.nanoTime() - (Long)var25[2]) / 1000000L);
               this.mCoXZXAZyA((Long2ObjectOpenHashMap<ProtoChunk>)var18[var21].join(), var26);
            } catch (RuntimeException var12) {
               this.failed(var26[0], var26[1], var26[2], var12);
            }

            this.fpEhrcucIQ.mWOodGMwXV(var26[3], var26[4], this.flGqyVBdWO::has);
            break;
         }
      }

      return 1;
   }

   private void mmBuDJlKJY(int var1) {
      Object[] var2 = this.fPjnjCGFuw.remove(var1);
      int[] var3 = (int[])var2[0];
      CompletableFuture var4 = (CompletableFuture)var2[1];
      Long2ObjectOpenHashMap var5 = var4.isDone() ? (Long2ObjectOpenHashMap)var4.join() : this.fpEhrcucIQ.cancel(var4);
      this.cancelled.incrementAndGet();
      if (!var5.isEmpty()) {
         this.mCoXZXAZyA(var5, var3);
      }
   }

   private void failed(int var1, int var2, int var3, Throwable var4) {
      Multiplayer.LOGGER.warn("Real chunk generation failed in the batch at chunk {} {}, the server makes those", new Object[]{var1, var2, var4});

      for (int var5 = var1; var5 < var1 + var3; var5++) {
         for (int var6 = var2; var6 < var2 + var3; var6++) {
            long var7 = ChunkPos.pack(var5, var6);
            if (this.running && !this.flGqyVBdWO.has(var5, var6) && !this.fLdqszRvSE.contains(var7)) {
               this.fnpdKnNMmH.incrementAndGet();
               this.mLqKNquSEN(var5, var6, var7);
            }
         }
      }
   }

   private void mCoXZXAZyA(Long2ObjectOpenHashMap<ProtoChunk> var1, int[] var2) {
      int var3 = var2[0];
      int var4 = var2[1];
      int var5 = var2[2];

      try {
         long var6 = System.nanoTime();
         long var8 = var6;
         CLRkUlnrDG.into(this.fOoWbhLfpF, var1);
         Long2ObjectOpenHashMap var10 = CugbXbxifF.moXaZMSZJP(var1, var3, var4, var5, this.fOoWbhLfpF.getSectionsCount(), this.fCiyjfcqpf);
         long var11 = System.nanoTime();
         this.fhrEBzsrai.addAndGet((var11 - var8) / 1000000L);
         if (this.fodhLdvvlx.get() < 4 || this.fodhLdvvlx.get() % 10 == 0) {
            Multiplayer.LOGGER
               .info(
                  "SGVK D0161 {} {} {} {} {} {}",
                  new Object[]{var3, var4, var5, this.fpEhrcucIQ.mJQudfSoTj(), (System.nanoTime() - var8) / 1000000L, this.fpEhrcucIQ.chunks()}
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
                        if (var1.containsKey(ChunkPos.pack(var16, var8x))
                           && this.mvGbCTAGHg(var2, var16, var8x)
                           && this.store((ProtoChunk)var1.get(ChunkPos.pack(var16, var8x)), var10, var16, var8x)) {
                           var13.incrementAndGet();
                        }
                     }
                  },
                  this.fCiyjfcqpf
               )
            );
         }

         CompletableFuture.allOf(var14.toArray(new CompletableFuture[0])).join();
         this.faPWmZEKZy.addAndGet((System.nanoTime() - var11) / 1000000L);
         this.fFCOYxkKHo.addAndGet(System.nanoTime() - var6);
         this.fodhLdvvlx.incrementAndGet();
         if (var13.get() > 0 && this.fRSUOwBjOg == 0L) {
            this.fRSUOwBjOg = System.nanoTime();
         }

         this.fQXwgTwpUb.addAndGet(var13.get());
      } catch (RuntimeException | LinkageError var17) {
         this.failed(var3, var4, var5, var17);
      }
   }

   private boolean store(@Nullable ProtoChunk var1, Long2ObjectOpenHashMap<DataLayer[][]> var2, int var3, int var4) {
      if (!this.flGqyVBdWO.has(var3, var4) && this.fOoWbhLfpF.getWorldBorder().isWithinBounds(new ChunkPos(var3, var4))) {
         if (var1 != null && var1.getPersistedStatus().isOrAfter(ChunkStatus.FEATURES)) {
            DataLayer[][] var12 = (DataLayer[][])var2.get(ChunkPos.pack(var3, var4));
            LevelChunkSection[] var6 = var1.getSections();
            LevelChunkSection[] var7 = new LevelChunkSection[var6.length];
            int[] var8 = new int[256];
            Arrays.fill(var8, this.fOoWbhLfpF.getMinY());

            for (int var9 = var6.length - 1; var9 >= 0; var9--) {
               if (!var6[var9].hasOnlyAir()) {
                  var7[var9] = var6[var9].copy();

                  for (int var10 = 0; var10 < 256; var10++) {
                     if (var8[var10] == this.fOoWbhLfpF.getMinY()) {
                        for (int var11 = 15; var11 >= 0; var11--) {
                           if (!var6[var9].getBlockState(var10 & 15, var11, var10 >> 4).isAir()) {
                              var8[var10] = this.fOoWbhLfpF.getMinY() + var9 * 16 + var11 + 1;
                              break;
                           }
                        }
                     }
                  }
               }
            }

            return this.flGqyVBdWO.storeGenerated(var3, var4, this.fOoWbhLfpF.getMinY(), this.fOoWbhLfpF.getMinSectionY(), var7, var12[0], var12[1], var8);
         } else {
            this.fnpdKnNMmH.incrementAndGet();
            long var5 = ChunkPos.pack(var3, var4);
            if (this.running && !this.fLdqszRvSE.contains(var5)) {
               this.mLqKNquSEN(var3, var4, var5);
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private void mLqKNquSEN(int var1, int var2, long var3) {
      this.fLdqszRvSE.add(var3);
      MinecraftServer var5 = this.fOoWbhLfpF.getServer();
      ChunkPos var6 = new ChunkPos(var1, var2);
      ServerThreads.loadFull(this.fOoWbhLfpF, var1, var2, fFeQWyutIw, var5x -> this.answer(var5, var6, var3, var5x));
   }

   private void answer(MinecraftServer var1, ChunkPos var2, long var3, @Nullable ChunkAccess var5) {
      if (!ServerThreads.owns(this.fOoWbhLfpF, var2.x(), var2.z())) {
         ServerThreads.runAt(this.fOoWbhLfpF, var2.x(), var2.z(), () -> this.answer(var1, var2, var3, var5));
      } else {
         try {
            if (var5 instanceof LevelChunk var6 && this.running) {
               this.flGqyVBdWO.capture(var6, true);
               if (this.fRSUOwBjOg == 0L) {
                  this.fRSUOwBjOg = System.nanoTime();
               }

               this.fQXwgTwpUb.incrementAndGet();
            }
         } finally {
            ServerThreads.release(this.fOoWbhLfpF, var2.x(), var2.z(), fFeQWyutIw);
            this.fLdqszRvSE.remove(var3);
            this.frEMhaZbJo.add(var3);
         }
      }
   }

   private static void mhEgDXLpNt(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var3) {
         Thread.currentThread().interrupt();
      }
   }

   static {
      Registration.add(
         BuiltInRegistries.TICKET_TYPE, Identifier.fromNamespaceAndPath("sgvulkanite", "real_terrain"), () -> new TicketType(0L, 2), var0 -> fFeQWyutIw = var0
      );
   }

   private static final class NENMoDtcHL {
      final Int2ObjectOpenHashMap<LongOpenHashSet> fPlYpRrnFR = new Int2ObjectOpenHashMap();
      int fLPgPAouLw = Integer.MIN_VALUE;
      int fHmcxJFwqM;
   }

   public interface NshvikpFvL {
      boolean has(int var1, int var2);

      boolean storeGenerated(int var1, int var2, int var3, int var4, LevelChunkSection[] var5, DataLayer[] var6, DataLayer[] var7, int[] var8);

      void capture(LevelChunk var1, boolean var2);
   }
}
