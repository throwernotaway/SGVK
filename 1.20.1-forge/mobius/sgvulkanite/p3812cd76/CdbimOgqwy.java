package mobius.sgvulkanite.p3812cd76;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.function.IntBinaryOperator;
import java.util.function.LongConsumer;
import mobius.seedgen.pc67daf3f.CQQxfzzEEG;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.pe5bbb577.CqDxvKXvBA;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.storage.LevelResource;
import org.jspecify.annotations.Nullable;

public final class CdbimOgqwy {
   static final int SKETCH = 0;
   static final int COARSE = 1;
   static final int LATENT = 2;
   static final int FINISHED = 3;
   private static final String fIyLqzvcOf = "com.github.xandergos.terraindiffusionmc.";
   private static final int fOOAqpzdmi = 63;
   private static final long fncUESxlyf = 3000000000L;
   private static final int fnKIIzZVIm = 1500;
   private static final int fmkuKFBuRM = 2048;
   private static final int fLehqSvCMt = 256;
   private static final long fDKZawquqW = 4000000000L;
   private static final int fdKnnUDFIc = 48;
   private static final int fKrHYIGhvw = 10;
   private static final long fUlfCsbGYS = 30000000000L;
   private final ServerLevel ftyQZNeHmT;
   private final NoiseBasedChunkGenerator generator;
   private final CdbimOgqwy.NDDxnzDvip fffETkInjy;
   private final int scale;
   private final Thread ftsGZKyklC;
   private final Thread fkOYXmHBiT;
   private final CountDownLatch ffnsxtiPTo = new CountDownLatch(1);
   private volatile boolean fPwBYoygYC;
   private long fKZfcSQntd = System.nanoTime();
   private final Map<Long, CdbimOgqwy.NMXHUHVHnu> fibqbyOKAA = new ConcurrentHashMap<>();
   private final Map<Long, CdbimOgqwy.NavNRIzxbX> built = new ConcurrentHashMap<>();
   private final Map<Long, Integer> fCzeJcRLzC = new ConcurrentHashMap<>();
   private final Set<Long> fnUClIWHJm = ConcurrentHashMap.newKeySet();
   private final ConcurrentLinkedQueue<Long> fIjuNOWTBU = new ConcurrentLinkedQueue<>();
   private final ThreadLocal<Boolean> ffXLAYJZCI = ThreadLocal.withInitial(() -> true);
   private final Map<Long, BlockState[]> fCwpONhbvC = new ConcurrentHashMap<>();
   private final @Nullable CQQxfzzEEG live;
   private static final int fsGewAUJHT = 32;
   private static final int fzWeCisUXf = 1024;
   private static final int fopwKxCBgS = 32768;
   private static final int fXHXeKXNPW = 80;
   private static final int frYjyUZIrJ = 8192;
   private static final int foVlGzuWis = 1;
   private final LinkedHashMap<Long, short[]> fqlTfQkdTb = new LinkedHashMap<Long, short[]>(4096, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<Long, short[]> var1) {
         return this.size() > 32768;
      }
   };
   private final Map<Long, CdbimOgqwy.NyvYcszsHD> fhlWIWFUJB = new ConcurrentHashMap<>();
   private final LinkedHashSet<Long> fToUCZNrvd = new LinkedHashSet<>();
   private final ConcurrentLinkedQueue<Long> fEKokZiocr = new ConcurrentLinkedQueue<>();
   private final Map<Long, Long> fhfBmxooSD = new ConcurrentHashMap<>();
   private long flAvHwsWQe = Long.MIN_VALUE;
   private int fvrCUlRaiB;
   private @Nullable DataOutputStream file;
   private final ThreadLocal<IntBinaryOperator> fgOluMIejk = ThreadLocal.withInitial(() -> (var0, var1x) -> Integer.MIN_VALUE);
   private boolean fwpuvWNHhO;
   private double fyEtrjtNQd;
   private long fKaJVvZAAj;
   private long fQawEZLtSc;
   private volatile @Nullable Map<Short, Holder<Biome>> biomeIds;
   private @Nullable Object provider;
   private @Nullable Object pipeline;
   private @Nullable Object latents;
   private @Nullable Object sketches;
   private @Nullable Method handleUpsampled;
   private @Nullable Method handle1x;
   private @Nullable Method getElevation;
   private @Nullable Method coarseSlice;
   private @Nullable Method latentSlice;
   private @Nullable Method climate;
   private @Nullable Method sketch;
   private @Nullable Method classify;
   private @Nullable Field tensorData;
   private @Nullable Field mapHeights;
   private @Nullable Field mapBiomes;
   private @Nullable Map<?, ?> theirRequests;
   private Object fAWfSuItuR = new Object();
   private final LinkedHashMap<Long, Object> fXsassxuni = new LinkedHashMap<Long, Object>(16, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<Long, Object> var1) {
         return this.size() > 32;
      }
   };
   private float fjdEKvbVdZ;
   private float fobDKEakiX;
   private volatile @Nullable Throwable broken;
   static final AtomicLongArray STAGE_TILES = new AtomicLongArray(4);
   static final AtomicLongArray STAGE_NANOS = new AtomicLongArray(4);
   private volatile long fHDglfEdFq = System.nanoTime();
   private int fJJoTubwnQ;
   private static final double[] fRoGSdIwZC = new double[]{0.0, 1.0, 16.0, 64.0};
   private static @Nullable Object modelLock;
   private static final int fIURBPHtxK = 64;

   static boolean matches(ChunkGenerator var0) {
      return var0.m_62218_().getClass().getName().equals("com.github.xandergos.terraindiffusionmc.world.TerrainDiffusionBiomeSource");
   }

   CdbimOgqwy(ServerLevel var1, NoiseBasedChunkGenerator var2, CdbimOgqwy.NDDxnzDvip var3) throws ReflectiveOperationException {
      this.ftyQZNeHmT = var1;
      this.generator = var2;
      this.fffETkInjy = var3;
      this.scale = (Integer)Class.forName("com.github.xandergos.terraindiffusionmc.world.WorldScaleManager").getMethod("getCurrentScale").invoke(null);
      this.live = CQQxfzzEEG.mSUYmmWYVA(var1, var2);
      this.ftsGZKyklC = new Thread(this::mrgPKcPMso, "SGVulkanite terrain diffusion");
      this.ftsGZKyklC.setDaemon(true);
      this.ftsGZKyklC.setPriority(1);
      this.ftsGZKyklC.start();
      this.fkOYXmHBiT = new Thread(this::mcweocEiSZ, "SGVulkanite terrain diffusion sketches");
      this.fkOYXmHBiT.setDaemon(true);
      this.fkOYXmHBiT.setPriority(1);
      this.fkOYXmHBiT.start();
   }

   int scale() {
      return this.scale;
   }

   int firstStage(int var1) {
      int var2 = var1 / this.scale;
      return var2 >= 8 ? 0 : 3;
   }

   int lastStage(int var1) {
      int var2 = var1 / this.scale;
      return var2 >= 16 ? 2 : 3;
   }

   private int mdMfXFfiGb(int var1) {
      return var1 / this.scale >= 2048 ? 0 : 1;
   }

   int footGround(int var1, int var2) {
      return this.fgOluMIejk.get().applyAsInt(var1, var2);
   }

   boolean has(int var1, int var2, int var3) {
      long var4 = CqDxvKXvBA.mTvccGlUTp(Integer.numberOfTrailingZeros(var3), var1, var2);
      return this.built.containsKey(var4) || this.fnUClIWHJm.contains(var4);
   }

   boolean ask(int var1, int var2, int var3, double var4) {
      long var6 = CqDxvKXvBA.mTvccGlUTp(Integer.numberOfTrailingZeros(var3), var1, var2);
      if (!this.built.containsKey(var6) && !this.fnUClIWHJm.contains(var6)) {
         CdbimOgqwy.NMXHUHVHnu var8 = this.fibqbyOKAA.get(var6);
         if (var8 != null) {
            var8.frFFrUegHU = var4;
            var8.fdVbFtTNHm = System.nanoTime();
            return false;
         }

         int var9 = Math.max(this.firstStage(var3), this.fCzeJcRLzC.getOrDefault(var6, -1));
         if (var9 < 2 && this.firstStage(var3) < 3 && (this.fhlWIWFUJB.containsKey(var6) || this.mKUFQmUtxR(var6, var1, var2, var3))) {
            var9 = 2;
         }

         this.fibqbyOKAA.putIfAbsent(var6, new CdbimOgqwy.NMXHUHVHnu(var6, var1, var2, var3, Math.min(var9, this.lastStage(var3)), false, var4));
         return false;
      } else {
         return true;
      }
   }

   private boolean mKUFQmUtxR(long var1, int var3, int var4, int var5) {
      int var6 = var5 * 2;
      if (var6 > 256 * this.scale) {
         return false;
      }

      int var7 = Integer.numberOfTrailingZeros(var6);
      long var8 = CqDxvKXvBA.mTvccGlUTp(var7, var3, var4);
      if (this.fhlWIWFUJB.get(var8) instanceof CdbimOgqwy.NyvYcszsHD var10 && var10.stage >= 1 && var10.grid != null) {
         int var18 = var3 - CqDxvKXvBA.mOJNjArjJy(var8);
         int var12 = var4 - CqDxvKXvBA.myXvDAMGur(var8);
         float[] var13 = new float[1024];

         for (int var14 = 0; var14 < 1024; var14++) {
            float var15 = (var18 + ((var14 & 31) + 0.5F) * var5) / var6 - 0.5F;
            float var16 = (var12 + ((var14 >> 5) + 0.5F) * var5) / var6 - 0.5F;
            var13[var14] = mYWcpJLYTQ(var10.elevations, 32, 32, var16, var15);
         }

         float[][] var19 = new float[var10.grid.length][25];

         for (int var20 = 0; var20 < var19.length; var20++) {
            for (int var21 = 0; var21 < 5; var21++) {
               for (int var17 = 0; var17 < 5; var17++) {
                  var19[var20][var21 * 5 + var17] = mYWcpJLYTQ(
                     var10.grid[var20], 5, 5, (var12 + var21 * 8.0F * var5) / (8.0F * var6), (var18 + var17 * 8.0F * var5) / (8.0F * var6)
                  );
               }
            }
         }

         this.fhlWIWFUJB.put(var1, new CdbimOgqwy.NyvYcszsHD(1, var13, var19));
         return true;
      } else {
         return false;
      }
   }

   CCRphoHVgo.@Nullable NKppKJwlVn take(int var1, int var2, int var3) {
      long var4 = CqDxvKXvBA.mTvccGlUTp(Integer.numberOfTrailingZeros(var3), var1, var2);
      this.fnUClIWHJm.remove(var4);
      CdbimOgqwy.NavNRIzxbX var6 = this.built.remove(var4);
      if (var6 == null) {
         this.ffXLAYJZCI.set(false);
         return null;
      } else {
         this.ffXLAYJZCI.set(var6.complete);
         return var6.tile;
      }
   }

   boolean lastTakenDone() {
      return this.ffXLAYJZCI.get();
   }

   void remakes(LongConsumer var1) {
      Long var2;
      while ((var2 = this.fIjuNOWTBU.poll()) != null) {
         var1.accept(var2);
      }
   }

   void close() {
      this.fPwBYoygYC = true;
      this.ftsGZKyklC.interrupt();
      this.fkOYXmHBiT.interrupt();

      try {
         this.ftsGZKyklC.join(5000L);
         this.fkOYXmHBiT.join(1000L);
      } catch (InterruptedException var2) {
         Thread.currentThread().interrupt();
      }
   }

   private void mrgPKcPMso() {
      try {
         this.mMvgHSxXoX();
      } catch (Throwable var6) {
         this.broken = var6;
         Multiplayer.LOGGER.warn("SGVulkanite could not start terrain diffusion, its LODs stay empty", var6);
         this.ffnsxtiPTo.countDown();
         return;
      }

      this.ffnsxtiPTo.countDown();
      Multiplayer.LOGGER.info("SGVK D0158 {} {}", this.ftyQZNeHmT.m_46472_().m_135782_(), this.scale);

      try {
         this.mFRxmCxbJr();
      } finally {
         this.mornIaehOC();
      }
   }

   private void mFRxmCxbJr() {
      while (!this.fPwBYoygYC) {
         if (System.nanoTime() - this.fHDglfEdFq < 0L) {
            try {
               Thread.sleep(200L);
            } catch (InterruptedException var4) {
               return;
            }
         } else {
            CdbimOgqwy.NMXHUHVHnu var1 = this.next(false);
            long[] var2 = this.nextPiece();
            if (var2 == null || this.fCzeJcRLzC.isEmpty() || var1 != null && !(var2[2] * fRoGSdIwZC[2] < this.fyEtrjtNQd)) {
               if (var1 == null) {
                  try {
                     Thread.sleep(20L);
                  } catch (InterruptedException var7) {
                     return;
                  }
               } else if (!this.mjeZwTZpFq(var1)) {
                  return;
               }
            } else {
               try {
                  this.mPPduwzXNJ((int)var2[0], (int)var2[1]);
                  this.fJJoTubwnQ = 0;
               } catch (InterruptedException var5) {
                  return;
               } catch (ReflectiveOperationException | RuntimeException | LinkageError var6) {
                  this.munHWFtOYS(var6);
               }
            }
         }
      }
   }

   private void munHWFtOYS(Throwable var1) {
      this.fJJoTubwnQ++;
      int var2 = Math.min(300, 15 << Math.min(5, this.fJJoTubwnQ - 1));
      this.fHDglfEdFq = System.nanoTime() + var2 * 1000000000L;
      if (this.fJJoTubwnQ == 1) {
         Multiplayer.LOGGER.warn("SGVK D0159 {}", var2, var1);
         SGVulkanite.tell("SGVulkanite: Terrain Diffusion failed, retrying in " + var2 + " s");
      } else {
         Multiplayer.LOGGER.warn("SGVK D0160 {} {}", var2, mWZWEGuHEc(var1));
      }
   }

   private void mcweocEiSZ() {
      try {
         this.ffnsxtiPTo.await();
      } catch (InterruptedException var7) {
         return;
      }

      while (!this.fPwBYoygYC && this.broken == null) {
         Long var1;
         while ((var1 = this.fEKokZiocr.poll()) != null) {
            this.fToUCZNrvd.add(var1);
         }

         CdbimOgqwy.NMXHUHVHnu var2 = this.next(true);
         if (var2 != null && var2.fFziNIziDU == 0) {
            if (!this.mjeZwTZpFq(var2)) {
               return;
            }
         } else {
            Long var3 = this.nextDirty();
            if (var3 != null) {
               try {
                  this.mKVfTHxmos(var3);
               } catch (ReflectiveOperationException | RuntimeException | LinkageError var6) {
                  Multiplayer.LOGGER.warn("SGVulkanite could not make a terrain diffusion tile from its pieces", var6);
               }
            } else if (var2 != null) {
               if (!this.mjeZwTZpFq(var2)) {
                  return;
               }
            } else {
               try {
                  Thread.sleep(5L);
               } catch (InterruptedException var5) {
                  return;
               }
            }
         }
      }
   }

   private boolean mjeZwTZpFq(CdbimOgqwy.NMXHUHVHnu var1) {
      long var2 = System.nanoTime();
      CCRphoHVgo.NKppKJwlVn var4 = null;
      boolean var5 = var1.fFziNIziDU == 1 || var1.fFziNIziDU == 3;

      try {
         var4 = this.build(var1);
         if (var5) {
            this.fJJoTubwnQ = 0;
         }
      } catch (InterruptedException var9) {
         return false;
      } catch (ReflectiveOperationException | RuntimeException | LinkageError var10) {
         if (var5) {
            this.munHWFtOYS(var10);
            return true;
         }

         Multiplayer.LOGGER.warn("SGVK D0161 {} {} {} {}", new Object[]{var1.fgLFcAcJNY, var1.fdOhyrbHkL, var1.fImBBnmqyb, var1.fFziNIziDU, var10});
      }

      this.fibqbyOKAA.remove(var1.fJLQvNQBGk, var1);
      STAGE_TILES.incrementAndGet(var1.fFziNIziDU);
      STAGE_NANOS.addAndGet(var1.fFziNIziDU, System.nanoTime() - var2);
      this.mQIFMCRzAA();
      if (var4 == null) {
         this.fnUClIWHJm.add(var1.fJLQvNQBGk);
         return true;
      }

      if (this.built.size() > 2048) {
         this.built.clear();
      }

      if (this.fCzeJcRLzC.size() > 262144) {
         this.fCzeJcRLzC.clear();
      }

      this.fCzeJcRLzC.merge(var1.fJLQvNQBGk, var1.fFziNIziDU, Math::max);
      boolean var6 = var1.fFziNIziDU == 3 || var1.fFziNIziDU == 2 && this.fwpuvWNHhO;
      this.built.put(var1.fJLQvNQBGk, new CdbimOgqwy.NavNRIzxbX(var4, var1.fFziNIziDU, var6));
      if (var1.fpQVABZmmL) {
         this.fIjuNOWTBU.add(var1.fJLQvNQBGk);
      }

      if (var1.fFziNIziDU < 3) {
         if (var1.fFziNIziDU < this.mdMfXFfiGb(var1.fImBBnmqyb)
            && !(this.fhlWIWFUJB.get(var1.fJLQvNQBGk) instanceof CdbimOgqwy.NyvYcszsHD var7 && var7.stage >= 1)) {
            this.fibqbyOKAA
               .putIfAbsent(
                  var1.fJLQvNQBGk,
                  new CdbimOgqwy.NMXHUHVHnu(var1.fJLQvNQBGk, var1.fgLFcAcJNY, var1.fdOhyrbHkL, var1.fImBBnmqyb, var1.fFziNIziDU + 1, true, var1.frFFrUegHU)
               );
         }

         if (this.lastStage(var1.fImBBnmqyb) == 3 && var6) {
            this.fibqbyOKAA
               .putIfAbsent(
                  var1.fJLQvNQBGk, new CdbimOgqwy.NMXHUHVHnu(var1.fJLQvNQBGk, var1.fgLFcAcJNY, var1.fdOhyrbHkL, var1.fImBBnmqyb, 3, true, var1.frFFrUegHU)
               );
         }

         if (var1.fFziNIziDU < 2 && this.mNzoCqWRdR(var1)) {
            this.fhfBmxooSD.remove(var1.fJLQvNQBGk);
            this.fEKokZiocr.add(var1.fJLQvNQBGk);
         }
      }

      return true;
   }

   private CdbimOgqwy.@Nullable NMXHUHVHnu next(boolean var1) {
      Minecraft var2 = Minecraft.m_91087_();
      LocalPlayer var3 = var2.f_91074_;
      double var4 = var3 == null ? 0.0 : var3.m_20185_();
      double var6 = var3 == null ? 0.0 : var3.m_20189_();
      CdbimOgqwy.NMXHUHVHnu var8 = null;
      double var9 = 0.0;
      long var11 = System.nanoTime();

      for (CdbimOgqwy.NMXHUHVHnu var14 : this.fibqbyOKAA.values()) {
         if ((var14.fFziNIziDU == 0 || var14.fFziNIziDU == 2) == var1) {
            double var15 = var14.fImBBnmqyb * 32.0;
            double var17 = Math.max(Math.max(var14.fgLFcAcJNY - var4, var4 - (var14.fgLFcAcJNY + var15)), 0.0);
            double var19 = Math.max(Math.max(var14.fdOhyrbHkL - var6, var6 - (var14.fdOhyrbHkL + var15)), 0.0);
            double var21 = Math.sqrt(var17 * var17 + var19 * var19);
            if (var14.fpQVABZmmL) {
               if (var21 > var14.fImBBnmqyb * 1500.0) {
                  this.fibqbyOKAA.remove(var14.fJLQvNQBGk, var14);
                  continue;
               }
            } else if (var11 - var14.fdVbFtTNHm > 3000000000L) {
               this.fibqbyOKAA.remove(var14.fJLQvNQBGk, var14);
               continue;
            }

            double var23 = (var21 + var15) * fRoGSdIwZC[var14.fFziNIziDU];
            if (var8 == null || var23 < var9) {
               var8 = var14;
               var9 = var23;
            }
         }
      }

      if (!var1) {
         this.fyEtrjtNQd = var9;
      }

      return var8;
   }

   private int mHUSzkZnCt() {
      return 256 * this.scale;
   }

   private long @Nullable [] nextPiece() {
      LocalPlayer var1 = Minecraft.m_91087_().f_91074_;
      if (var1 == null) {
         return null;
      }

      int var2 = this.mHUSzkZnCt();
      int var3 = Math.floorDiv((int)var1.m_20185_(), var2);
      int var4 = Math.floorDiv((int)var1.m_20189_(), var2);
      long var5 = (long)var3 << 32 | var4 & 4294967295L;
      if (var5 != this.flAvHwsWQe) {
         this.flAvHwsWQe = var5;
         this.fvrCUlRaiB = 0;
      }

      synchronized (this.fqlTfQkdTb) {
         while (this.fvrCUlRaiB <= 80) {
            int var8 = this.fvrCUlRaiB;

            for (int var9 = -var8; var9 <= var8; var9++) {
               int var10 = Math.abs(var9) == var8 ? 1 : Math.max(1, 2 * var8);

               for (int var11 = -var8; var11 <= var8; var11 += var10) {
                  if (!this.fqlTfQkdTb.containsKey(mMmuTGxwal(var3 + var9, var4 + var11))) {
                     return new long[]{var3 + var9, var4 + var11, (long)(var8 + 1) * var2};
                  }
               }
            }

            this.fvrCUlRaiB++;
         }

         return null;
      }
   }

   private static long mMmuTGxwal(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   private void mPPduwzXNJ(int var1, int var2) throws ReflectiveOperationException, InterruptedException {
      int var3 = var1 & -2;
      int var4 = var2 & -2;
      byte var5 = 64;
      long var6 = System.nanoTime();
      this.mFisRZeYFn();
      float[] var8;
      synchronized (this.fAWfSuItuR) {
         int var10 = var4 * 32;
         int var11 = var3 * 32;
         var8 = (float[])this.tensorData.get(this.latentSlice.invoke(this.latents, new int[]{0, var10, var11}, new int[]{6, var10 + var5, var11 + var5}));
      }

      for (int var23 = 0; var23 < 2; var23++) {
         for (int var24 = 0; var24 < 2; var24++) {
            short[] var25 = new short[1025];
            double var12 = 0.0;

            for (int var14 = 0; var14 < 32; var14++) {
               for (int var15 = 0; var15 < 32; var15++) {
                  int var16 = (var23 * 32 + var14) * var5 + var24 * 32 + var15;
                  float var17 = var8[5 * var5 * var5 + var16];
                  float var18 = (var17 > 1.0E-6F ? var8[4 * var5 * var5 + var16] / var17 : 0.0F) * this.fobDKEakiX + this.fjdEKvbVdZ;
                  float var19 = Math.signum(var18) * var18 * var18;
                  var25[var14 * 32 + var15] = (short)Math.max(-32768, Math.min(32767, Math.round(var19)));
                  var12 += var19;
               }
            }

            var25[1024] = (short)Math.max(-32768L, Math.min(32767L, Math.round(var12 / 1024.0)));
            int var26 = var3 + var24;
            int var27 = var4 + var23;
            synchronized (this.fqlTfQkdTb) {
               this.fqlTfQkdTb.put(mMmuTGxwal(var26, var27), var25);
            }

            this.mQtSqBYJzR(var26, var27, var25);
            this.mcnkNfntcb(var26, var27);
         }
      }

      this.fKaJVvZAAj++;
      this.fQawEZLtSc = this.fQawEZLtSc + (System.nanoTime() - var6);
      this.mQIFMCRzAA();
   }

   private void mQIFMCRzAA() {
      if (System.nanoTime() - this.fKZfcSQntd > 30000000000L) {
         this.fKZfcSQntd = System.nanoTime();
         Multiplayer.LOGGER
            .info(
               "SGVK D0162 {} {} {} {} {} {}",
               new Object[]{
                  counts(),
                  this.fibqbyOKAA.size(),
                  this.fqlTfQkdTb.size(),
                  this.fKaJVvZAAj,
                  this.fKaJVvZAAj == 0L ? "0" : String.format(Locale.ROOT, "%.2f", this.fQawEZLtSc / 1.0E9 / this.fKaJVvZAAj),
                  this.fToUCZNrvd.size()
               }
            );
      }
   }

   private void mcnkNfntcb(int var1, int var2) {
      int var3 = this.mHUSzkZnCt();
      int var4 = var1 * var3;
      int var5 = var2 * var3;

      for (int var6 = 0; var6 <= 20; var6++) {
         int var7 = 1 << var6;
         if (this.firstStage(var7) != 3 || this.lastStage(var7) != 3 || var7 / this.scale >= 8) {
            int var8 = var7 * 32;

            for (int var9 = Math.floorDiv(var5, var8); var9 <= Math.floorDiv(var5 + var3 - 1, var8); var9++) {
               for (int var10 = Math.floorDiv(var4, var8); var10 <= Math.floorDiv(var4 + var3 - 1, var8); var10++) {
                  long var11 = CqDxvKXvBA.mTvccGlUTp(var6, var10 * var8, var9 * var8);
                  if (this.fCzeJcRLzC.containsKey(var11)) {
                     this.fEKokZiocr.add(var11);
                  }
               }
            }
         }
      }
   }

   private boolean mNzoCqWRdR(CdbimOgqwy.NMXHUHVHnu var1) {
      int var2 = this.mHUSzkZnCt();
      int var3 = var1.fImBBnmqyb * 32;
      synchronized (this.fqlTfQkdTb) {
         long var5 = (long)(var3 / var2 + 1) * (var3 / var2 + 1);
         if (var5 > this.fqlTfQkdTb.size()) {
            for (long var15 : this.fqlTfQkdTb.keySet()) {
               int var10 = (int)(var15 >> 32) * var2;
               int var11 = (int)var15 * var2;
               if (var10 + var2 > var1.fgLFcAcJNY && var10 < var1.fgLFcAcJNY + var3 && var11 + var2 > var1.fdOhyrbHkL && var11 < var1.fdOhyrbHkL + var3) {
                  return true;
               }
            }

            return false;
         } else {
            for (int var7 = Math.floorDiv(var1.fdOhyrbHkL, var2); var7 <= Math.floorDiv(var1.fdOhyrbHkL + var3 - 1, var2); var7++) {
               for (int var8 = Math.floorDiv(var1.fgLFcAcJNY, var2); var8 <= Math.floorDiv(var1.fgLFcAcJNY + var3 - 1, var2); var8++) {
                  if (this.fqlTfQkdTb.containsKey(mMmuTGxwal(var8, var7))) {
                     return true;
                  }
               }
            }

            return false;
         }
      }
   }

   private @Nullable Long nextDirty() {
      if (this.fToUCZNrvd.isEmpty()) {
         return null;
      }

      long var1 = System.nanoTime();
      LocalPlayer var3 = Minecraft.m_91087_().f_91074_;
      Iterator var4 = this.fToUCZNrvd.iterator();

      while (true) {
         long var5;
         int var7;
         while (true) {
            if (!var4.hasNext()) {
               return null;
            }

            var5 = (Long)var4.next();
            var7 = CqDxvKXvBA.maJATEUhNT(var5);
            if (var3 == null) {
               break;
            }

            int var8 = 1 << var7;
            double var9 = var3.m_20185_() - (CqDxvKXvBA.mOJNjArjJy(var5) + var8 * 16.0);
            double var11 = var3.m_20189_() - (CqDxvKXvBA.myXvDAMGur(var5) + var8 * 16.0);
            if (!(var9 * var9 + var11 * var11 > var8 * 1500.0 * var8 * 1500.0)) {
               break;
            }

            var4.remove();
         }

         Long var13 = this.fhfBmxooSD.get(var5);
         if (var13 == null || var1 - var13 > (long)(Math.min(30.0, 0.5 * (1 << Math.max(0, var7 - 4))) * 1.0E9) + 500000000L) {
            var4.remove();
            return var5;
         }
      }
   }

   private void mKVfTHxmos(long var1) throws ReflectiveOperationException {
      int var3 = CqDxvKXvBA.maJATEUhNT(var1);
      int var4 = 1 << var3;
      int var5 = CqDxvKXvBA.mOJNjArjJy(var1);
      int var6 = CqDxvKXvBA.myXvDAMGur(var1);
      this.fhfBmxooSD.put(var1, System.nanoTime());
      if (this.fhfBmxooSD.size() > 65536) {
         this.fhfBmxooSD.clear();
      }

      CdbimOgqwy.NMXHUHVHnu var7 = new CdbimOgqwy.NMXHUHVHnu(var1, var5, var6, var4, 2, true, 0.0);
      CCRphoHVgo.NKppKJwlVn var8 = this.mQCuddwEok(var7);
      this.fffETkInjy.plant(var8, var5, var6, var4);
      this.fCzeJcRLzC.merge(var1, 2, Math::max);
      if (this.fCzeJcRLzC.get(var1) != 3) {
         this.built.put(var1, new CdbimOgqwy.NavNRIzxbX(var8, 2, this.fwpuvWNHhO));
         this.fIjuNOWTBU.add(var1);
         if (this.fwpuvWNHhO && this.lastStage(var4) == 3) {
            this.fibqbyOKAA.putIfAbsent(var1, new CdbimOgqwy.NMXHUHVHnu(var1, var5, var6, var4, 3, true, 0.0));
         }
      }
   }

   private int mnaQUbQaYM(int var1, int var2) {
      int var3 = 8 * this.scale;
      int var4 = this.mHUSzkZnCt();
      short[] var5;
      synchronized (this.fqlTfQkdTb) {
         var5 = this.fqlTfQkdTb.get(mMmuTGxwal(Math.floorDiv(var1, var4), Math.floorDiv(var2, var4)));
      }

      return var5 == null
         ? Integer.MIN_VALUE
         : this.mcwecVwjoZ(var5[Math.floorMod(Math.floorDiv(var2, var3), 32) * 32 + Math.floorMod(Math.floorDiv(var1, var3), 32)]);
   }

   private CCRphoHVgo.NKppKJwlVn mQCuddwEok(CdbimOgqwy.NMXHUHVHnu var1) throws ReflectiveOperationException {
      CCRphoHVgo.NKppKJwlVn var2 = mmNHUPFkjy();
      CdbimOgqwy.NyvYcszsHD var3 = this.fhlWIWFUJB.get(var1.fJLQvNQBGk);
      float[][] var4 = null;
      float[] var5;
      if (var3 != null && var3.stage >= 1) {
         var5 = var3.elevations;
      } else {
         var4 = new float[1024][];
         var5 = new float[1024];
         this.sketch(var1, var5, var4);
         if (this.mdMfXFfiGb(var1.fImBBnmqyb) >= 1) {
            this.fibqbyOKAA
               .putIfAbsent(var1.fJLQvNQBGk, new CdbimOgqwy.NMXHUHVHnu(var1.fJLQvNQBGk, var1.fgLFcAcJNY, var1.fdOhyrbHkL, var1.fImBBnmqyb, 1, true, 0.0));
         }
      }

      float[] var6 = new float[1024];
      int var7 = 8 * this.scale;
      int var8 = this.mHUSzkZnCt();
      boolean var9 = true;
      synchronized (this.fqlTfQkdTb) {
         double[] var11 = null;
         int[] var12 = null;
         if (var1.fImBBnmqyb >= var8) {
            var11 = new double[1024];
            var12 = new int[1024];

            for (Entry var14 : this.fqlTfQkdTb.entrySet()) {
               long var15 = (Long)var14.getKey();
               int var17 = Math.floorDiv((int)(var15 >> 32) * var8 - var1.fgLFcAcJNY, var1.fImBBnmqyb);
               int var18 = Math.floorDiv((int)var15 * var8 - var1.fdOhyrbHkL, var1.fImBBnmqyb);
               if (var17 >= 0 && var17 < 32 && var18 >= 0 && var18 < 32) {
                  var11[var18 << 5 | var17] = var11[var18 << 5 | var17] + ((short[])var14.getValue())[1024];
                  var12[var18 << 5 | var17]++;
               }
            }
         }

         for (int var29 = 0; var29 < 1024; var29++) {
            int var30 = var1.fgLFcAcJNY + (var29 & 31) * var1.fImBBnmqyb;
            int var31 = var1.fdOhyrbHkL + (var29 >> 5) * var1.fImBBnmqyb;
            double var16 = 0.0;
            int var32 = 0;
            int var19 = 0;
            if (var11 != null) {
               long var20 = var1.fImBBnmqyb / var8;
               var19 = (int)Math.min(var20 * var20, 2147483647L);
               var16 = var11[var29];
               var32 = var12[var29];
            } else {
               int var33 = Integer.MIN_VALUE;
               int var21 = Integer.MIN_VALUE;
               short[] var22 = null;

               for (int var23 = Math.floorDiv(var31, var7); var23 <= Math.floorDiv(var31 + var1.fImBBnmqyb - 1, var7); var23++) {
                  for (int var24 = Math.floorDiv(var30, var7); var24 <= Math.floorDiv(var30 + var1.fImBBnmqyb - 1, var7); var24++) {
                     var19++;
                     int var25 = Math.floorDiv(var24, 32);
                     int var26 = Math.floorDiv(var23, 32);
                     if (var25 != var33 || var26 != var21) {
                        var22 = this.fqlTfQkdTb.get(mMmuTGxwal(var25, var26));
                        var33 = var25;
                        var21 = var26;
                     }

                     if (var22 != null) {
                        var16 += var22[Math.floorMod(var23, 32) * 32 + Math.floorMod(var24, 32)];
                        var32++;
                     }
                  }
               }
            }

            var9 &= var32 == var19;
            var6[var29] = var32 == 0 ? var5[var29] : (float)(var16 / var32) * var32 / var19 + var5[var29] * (var19 - var32) / var19;
         }
      }

      this.fwpuvWNHhO = var9;
      this.fgOluMIejk.set(this::mnaQUbQaYM);
      if (var4 != null) {
         this.writeColumns(var2, var1, var6, null, var4);
      } else {
         this.writeColumns(var2, var1, var6, var3.grid, null);
      }

      return var2;
   }

   private Path mMTvOYBXrP() {
      String var1 = System.getProperty("sgvulkanite.tdfile");
      return var1 != null
         ? Path.of(var1)
         : this.ftyQZNeHmT.m_7654_().m_129843_(LevelResource.f_78182_).resolve("sgvulkanite").resolve("terrain_diffusion_1_scale" + this.scale + ".bin");
   }

   private void mJYLImrEDn() {
      Path var1 = this.mMTvOYBXrP();
      int var2 = 0;
      int var3 = 0;

      try {
         Files.createDirectories(var1.getParent());
         if (Files.isRegularFile(var1)) {
            try {
               DataInputStream var4 = new DataInputStream(new BufferedInputStream(Files.newInputStream(var1), 1048576));

               try {
                  while (true) {
                     byte var5 = var4.readByte();
                     long var6 = var4.readLong();
                     if (var5 == 0) {
                        short[] var19 = new short[1025];

                        for (int var21 = 0; var21 < var19.length; var21++) {
                           var19[var21] = var4.readShort();
                        }

                        this.fqlTfQkdTb.put(var6, var19);
                        var2++;
                     } else {
                        float[] var8 = new float[1024];

                        for (int var9 = 0; var9 < var8.length; var9++) {
                           var8[var9] = var4.readFloat();
                        }

                        float[][] var20 = new float[5][25];

                        for (float[] var13 : var20) {
                           for (int var14 = 0; var14 < var13.length; var14++) {
                              var13[var14] = var4.readFloat();
                           }
                        }

                        this.fhlWIWFUJB.put(var6, new CdbimOgqwy.NyvYcszsHD(1, var8, var20));
                        var3++;
                     }
                  }
               } catch (Throwable var16) {
                  try {
                     var4.close();
                  } catch (Throwable var15) {
                     var16.addSuppressed(var15);
                  }

                  throw var16;
               }
            } catch (EOFException var17) {
            }
         }

         this.file = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(var1, StandardOpenOption.CREATE, StandardOpenOption.APPEND), 65536));
         Multiplayer.LOGGER.info("SGVK D0163 {} {} {}", new Object[]{var2, var3, var1.getFileName()});
      } catch (IOException | RuntimeException var18) {
         Multiplayer.LOGGER.warn("SGVK D0164 {}", var1, var18);
      }
   }

   private void mQtSqBYJzR(int var1, int var2, short[] var3) {
      DataOutputStream var4 = this.file;
      if (var4 != null) {
         try {
            var4.writeByte(0);
            var4.writeLong(mMmuTGxwal(var1, var2));

            for (short var8 : var3) {
               var4.writeShort(var8);
            }

            var4.flush();
         } catch (IOException var9) {
            this.file = null;
         }
      }
   }

   private void mLjqtYLTCy(long var1, float[] var3, float[][] var4) {
      DataOutputStream var5 = this.file;
      if (var5 != null) {
         try {
            var5.writeByte(1);
            var5.writeLong(var1);

            for (float var9 : var3) {
               var5.writeFloat(var9);
            }

            for (float[] var18 : var4) {
               for (float var13 : var18) {
                  var5.writeFloat(var13);
               }
            }

            var5.flush();
         } catch (IOException var14) {
            this.file = null;
         }
      }
   }

   private void mornIaehOC() {
      DataOutputStream var1 = this.file;
      this.file = null;
      if (var1 != null) {
         try {
            var1.close();
         } catch (IOException var3) {
         }
      }
   }

   private void mMvgHSxXoX() throws ReflectiveOperationException {
      Class var1 = Class.forName("com.github.xandergos.terraindiffusionmc.pipeline.PipelineModels");
      var1.getMethod("awaitLoad").invoke(null);
      Object var2 = var1.getMethod("getInstance").invoke(null);
      mHiNAzIhkD(var2);
      Class var3 = Class.forName("com.github.xandergos.terraindiffusionmc.pipeline.LocalTerrainProvider");
      Constructor var4 = var3.getDeclaredConstructor(long.class, var1);
      var4.setAccessible(true);
      this.provider = var4.newInstance(this.ftyQZNeHmT.m_7328_(), var2);
      Field var5 = var3.getDeclaredField("pipeline");
      var5.setAccessible(true);
      this.pipeline = var5.get(this.provider);
      Class var6 = this.pipeline.getClass();
      Field var7 = var6.getDeclaredField("latents");
      var7.setAccessible(true);
      this.latents = var7.get(this.pipeline);
      Field var8 = var6.getDeclaredField("syntheticMapFactory");
      var8.setAccessible(true);
      this.sketches = var8.get(this.pipeline);
      this.handleUpsampled = var3.getDeclaredMethod("handleUpsampled", int.class, int.class, int.class, int.class, int.class);
      this.handleUpsampled.setAccessible(true);
      this.handle1x = var3.getDeclaredMethod("handle1x", int.class, int.class, int.class, int.class);
      this.handle1x.setAccessible(true);
      this.getElevation = var6.getMethod("get", int.class, int.class, int.class, int.class, boolean.class);
      this.coarseSlice = var6.getMethod("getCoarseSlice", int.class, int.class, int.class, int.class);
      this.latentSlice = this.latents.getClass().getMethod("getSlice", int[].class, int[].class);
      this.climate = var6.getDeclaredMethod("computeClimate", int.class, int.class, int.class, int.class, float[].class, int.class, int.class);
      this.climate.setAccessible(true);
      this.sketch = this.sketches.getClass().getMethod("sample", int.class, int.class, int.class, int.class);
      this.sketch.setAccessible(true);
      Class var9 = Class.forName("com.github.xandergos.terraindiffusionmc.pipeline.BiomeClassifier");
      this.classify = var9.getMethod("classify", float[].class, float[].class, int.class, int.class, float[].class, int.class, int.class, float.class);
      Class var10 = Class.forName("com.github.xandergos.terraindiffusionmc.infinitetensor.FloatTensor");
      this.tensorData = var10.getField("data");
      Class var11 = Class.forName("com.github.xandergos.terraindiffusionmc.pipeline.LocalTerrainProvider$HeightmapData");
      this.mapHeights = var11.getField("heightmap");
      this.mapBiomes = var11.getField("biomeIds");
      Field var12 = var3.getDeclaredField("PENDING");
      var12.setAccessible(true);
      this.theirRequests = (Map<?, ?>)var12.get(null);
      Field var13 = Class.forName("com.github.xandergos.terraindiffusionmc.pipeline.OnnxModel").getDeclaredField("GPU_SLOT_LOCK");
      var13.setAccessible(true);
      this.fAWfSuItuR = var13.get(null);
      Field var14 = var6.getDeclaredField("LOWFREQ_MEAN");
      var14.setAccessible(true);
      this.fjdEKvbVdZ = var14.getFloat(null);
      Field var15 = var6.getDeclaredField("LOWFREQ_STD");
      var15.setAccessible(true);
      this.fobDKEakiX = var15.getFloat(null);
      BiomeSource var16 = this.generator.m_62218_();
      Method var17 = var16.getClass().getDeclaredMethod("requireBiomeIdMap");
      var17.setAccessible(true);
      var17.invoke(var16);
      Field var18 = var16.getClass().getDeclaredField("biomeIdMap");
      var18.setAccessible(true);
      Map var19 = (Map)var18.get(var16);
      this.biomeIds = var19;
      this.mJYLImrEDn();
   }

   public static synchronized Object modelLock(Class<?> var0) {
      if (modelLock == null) {
         try {
            Field var1 = var0.getDeclaredField("GPU_SLOT_LOCK");
            var1.setAccessible(true);
            modelLock = var1.get(null);
         } catch (ReflectiveOperationException var2) {
            modelLock = new Object();
         }
      }

      return modelLock;
   }

   private static void mHiNAzIhkD(Object var0) throws ReflectiveOperationException {
      Class var1 = Class.forName("com.github.xandergos.terraindiffusionmc.pipeline.OnnxModel");
      Object[] var2 = new Object[]{
         var0.getClass().getMethod("getBaseModel").invoke(var0),
         var0.getClass().getMethod("getDecoderModel").invoke(var0),
         var0.getClass().getMethod("getCoarseModel").invoke(var0)
      };
      Field var3 = var1.getDeclaredField("cpuSession");
      Field var4 = var1.getDeclaredField("gpuSession");
      Field var5 = var1.getDeclaredField("optimizedModelBytes");
      Field var6 = var1.getDeclaredField("env");
      Field var7 = var1.getDeclaredField("activeGpuSession");
      Field var8 = var1.getDeclaredField("gpuSlotHolder");

      for (Field var12 : new Field[]{var3, var4, var5, var6, var7, var8}) {
         var12.setAccessible(true);
      }

      Class var34 = Class.forName("ai.onnxruntime.OrtSession$SessionOptions", true, var1.getClassLoader());
      Class var35 = Class.forName("ai.onnxruntime.OrtSession$SessionOptions$OptLevel", true, var1.getClassLoader());
      Method var36 = var1.getDeclaredMethod("addGpuProvider", var34);
      var36.setAccessible(true);
      Method var37 = var34.getMethod("setOptimizationLevel", var35);
      synchronized (modelLock(var1)) {
         for (Object var17 : var2) {
            if (var3.get(var17) != null || var4.get(var17) != null) {
               return;
            }
         }

         long var38 = System.nanoTime();
         ArrayList var39 = new ArrayList();

         try {
            for (Object var45 : var2) {
               AutoCloseable var46 = (AutoCloseable)var34.getConstructor().newInstance();

               try {
                  var37.invoke(var46, var35.getField("ALL_OPT").get(null));
                  var36.invoke(null, var46);
                  if ("CoreML".equals(var1.getMethod("getResolvedInferenceProvider").invoke(null)) && !Boolean.getBoolean("sgvulkanite.tdkeep")) {
                     return;
                  }

                  if (var7.get(null) instanceof AutoCloseable var22) {
                     var22.close();
                     var7.set(null, null);
                     var8.set(null, null);
                  }

                  Object var47 = var6.get(var45);
                  AutoCloseable var48 = (AutoCloseable)var47.getClass().getMethod("createSession", byte[].class, var34).invoke(var47, var5.get(var45), var46);
                  var39.add(var48);
                  var4.set(var45, var48);
               } finally {
                  var46.close();
               }
            }

            Multiplayer.LOGGER
               .info(
                  "SGVK D0165 {} {}",
                  var1.getMethod("getResolvedInferenceProvider").invoke(null),
                  String.format(Locale.ROOT, "%.1f", (System.nanoTime() - var38) / 1.0E9)
               );
         } catch (Exception | LinkageError var32) {
            Multiplayer.LOGGER.warn("SGVK D0166 {}", mWZWEGuHEc(var32));

            for (Object var21 : var2) {
               var4.set(var21, null);
            }

            for (AutoCloseable var43 : var39) {
               try {
                  var43.close();
               } catch (Exception var30) {
                  Multiplayer.LOGGER.warn("SGVK D0167 {}", mWZWEGuHEc(var30));
               }
            }
         }
      }
   }

   private static String mWZWEGuHEc(Throwable var0) {
      Throwable var1 = var0;

      while (var1.getCause() != null) {
         var1 = var1.getCause();
      }

      return var1.toString();
   }

   private void mUmtultBxh(List<CdbimOgqwy.NhXFmMpRBG> var1) throws ReflectiveOperationException, InterruptedException {
      int var2 = 0;

      while (var2 < var1.size()) {
         if (this.fPwBYoygYC) {
            throw new InterruptedException();
         }

         this.mFisRZeYFn();
         synchronized (this.fAWfSuItuR) {
            long var4 = System.nanoTime() + 4000000000L;

            while (true) {
               ((CdbimOgqwy.NhXFmMpRBG)var1.get(var2++)).run();
               if (var2 < var1.size() && System.nanoTime() < var4) {
                  continue;
               }
            }
         }
      }
   }

   private void mFisRZeYFn() throws InterruptedException {
      long var1 = System.nanoTime() + 4000000000L;
      Map var3 = this.theirRequests;

      while (var3 != null && !var3.isEmpty() && System.nanoTime() < var1) {
         Thread.sleep(10L);
      }

      if (Thread.interrupted()) {
         throw new InterruptedException();
      }
   }

   private CCRphoHVgo.@Nullable NKppKJwlVn build(CdbimOgqwy.NMXHUHVHnu var1) throws ReflectiveOperationException, InterruptedException {
      CCRphoHVgo.NKppKJwlVn var2 = switch (var1.fFziNIziDU) {
         case 0 -> this.mADkRNIjnF(var1);
         case 1 -> this.mxZApJkvFV(var1);
         case 2 -> this.mQCuddwEok(var1);
         default -> this.mhVXeTZHyg(var1);
      };
      if (var2 != null) {
         this.fffETkInjy.plant(var2, var1.fgLFcAcJNY, var1.fdOhyrbHkL, var1.fImBBnmqyb);
      }

      return var2;
   }

   private static CCRphoHVgo.NKppKJwlVn mmNHUPFkjy() {
      short var0 = 1024;
      int[] var1 = new int[var0];
      Arrays.fill(var1, Integer.MIN_VALUE);
      int[] var2 = new int[var0];
      Arrays.fill(var2, Integer.MIN_VALUE);
      return new CCRphoHVgo.NKppKJwlVn(var1, var2, new int[var0], new Holder[var0], new BlockState[var0], new BlockState[var0]);
   }

   private static int mDfwBWDDtO(int var0, int var1) {
      return Math.floorDiv(var0, var1);
   }

   private int mcwecVwjoZ(float var1) {
      float var2 = 30.0F / this.scale;
      short var3 = (short)Math.max(-32768, Math.min(32767, (int)Math.floor(var1)));
      int var4 = var3 >= 0 ? (int)(var3 / var2) : (int)(-Math.sqrt(Math.abs(var3) + 10) + Math.sqrt(10.0)) - 1;
      return Math.min(var4 + 63 - 1, this.ftyQZNeHmT.m_151558_() - 1 - 2);
   }

   private void mFhBdJFVIt(CCRphoHVgo.NKppKJwlVn var1, int var2, int var3, Holder<Biome> var4) {
      var1.ground()[var2] = var3;
      boolean var5 = var3 < 62;
      BlockState[] var6 = this.mqwKQUbLUE(var4, var5);
      var1.cover()[var2] = !var5 && (var6[0].m_204336_(BlockTags.f_144274_) || var6[0].m_60713_(Blocks.f_50127_)) ? 10 : 0;
      var1.water()[var2] = var5 ? 62 : Integer.MIN_VALUE;
      var1.biome()[var2] = var4;
      var1.top()[var2] = var6[0];
      var1.filler()[var2] = var6[1];
   }

   private BlockState[] mqwKQUbLUE(Holder<Biome> var1, boolean var2) {
      long var3 = System.identityHashCode(var1) * 2L + (var2 ? 1 : 0);
      return this.fCwpONhbvC.computeIfAbsent(var3, var3x -> {
         BlockState var4 = Blocks.f_50069_.m_49966_();
         BlockState[] var5 = new BlockState[8];
         int var6 = 0;
         if (this.live != null) {
            final int var7 = var2 ? 43 : 103;
            CQQxfzzEEG.source(new CQQxfzzEEG.NQZDqlxlws() {
               @Override
               public int topBlock(int var1x, int var2x) {
                  return var7;
               }

               @Override
               public Holder<Biome> noiseBiome(int var1x, int var2x, int var3x) {
                  return var1;
               }

               @Override
               public int preliminarySurface(int var1x, int var2x) {
                  return var7;
               }
            });

            try {
               var6 = this.live.mDDAawgbdR((int)var3x.longValue() * 16, var7, 0, var2 ? 63 : Integer.MIN_VALUE, var5);
            } catch (RuntimeException var12) {
               Multiplayer.LOGGER.warn("SGVK D0168 {}", var1.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse("[unregistered]"), var12);
            } finally {
               CQQxfzzEEG.source(null);
            }
         }

         BlockState var14 = var6 > 0 && var5[0] != null ? var5[0] : var4;
         BlockState var8 = var6 > 1 && var5[1] != null ? var5[1] : var14;
         String var9 = var1.m_203543_().map(var0 -> var0.m_135782_().m_135815_()).orElse("");
         if (!var2 && (var9.contains("snowy_plains") || var9.contains("snowy_taiga"))) {
            var14 = Blocks.f_50127_.m_49966_();
         }

         return new BlockState[]{var14, var8};
      });
   }

   private Holder<Biome> mgVdojoRoe(short var1) {
      Map var2 = this.biomeIds;
      Holder var3 = (Holder)var2.get(var1);
      return var3 != null ? var3 : (Holder)var2.get(1);
   }

   private short classify(float var1, float[] var2, int var3, int var4, float[] var5, int var6) throws ReflectiveOperationException {
      short[] var7 = (short[])this.classify.invoke(null, new float[]{var1}, var2, var4, var3, var5, 1, 1, var6 * 30.0F / this.scale);
      return var7[0];
   }

   private CCRphoHVgo.NKppKJwlVn mADkRNIjnF(CdbimOgqwy.NMXHUHVHnu var1) throws ReflectiveOperationException {
      CCRphoHVgo.NKppKJwlVn var2 = mmNHUPFkjy();
      float[] var3 = new float[1024];
      float[][] var4 = new float[1024][];
      this.sketch(var1, var3, var4);
      this.fhlWIWFUJB.putIfAbsent(var1.fJLQvNQBGk, new CdbimOgqwy.NyvYcszsHD(0, var3, null));
      this.fgOluMIejk.set((var1x, var2x) -> {
         try {
            return this.mcwecVwjoZ(this.mkNgOWlcoO(var1x, var2x));
         } catch (ReflectiveOperationException var4x) {
            return Integer.MIN_VALUE;
         }
      });
      this.writeColumns(var2, var1, var3, null, var4);
      return var2;
   }

   private float mkNgOWlcoO(int var1, int var2) throws ReflectiveOperationException {
      double var3 = 256.0 * this.scale;
      double var5 = var1 / var3 - 0.5;
      double var7 = var2 / var3 - 0.5;
      int var9 = (int)Math.floor(var5);
      int var10 = (int)Math.floor(var7);
      float[][][] var11 = (float[][][])this.sketch.invoke(this.sketches, var9, var10, var9 + 2, var10 + 2);
      float var12 = mudmmNUthY(var11[0], (float)(var5 - var9), (float)(var7 - var10));
      return Math.signum(var12) * var12 * var12;
   }

   private void sketch(CdbimOgqwy.NMXHUHVHnu var1, float[] var2, float[][] var3) throws ReflectiveOperationException {
      int var4 = var1.fImBBnmqyb >> 1;
      double var5 = 256.0 * this.scale;

      for (int var7 = 0; var7 < 1024; var7++) {
         double var8 = (var1.fgLFcAcJNY + (var7 & 31) * var1.fImBBnmqyb + var4) / var5 - 0.5;
         double var10 = (var1.fdOhyrbHkL + (var7 >> 5) * var1.fImBBnmqyb + var4) / var5 - 0.5;
         int var12 = (int)Math.floor(var8);
         int var13 = (int)Math.floor(var10);
         float[][][] var14 = (float[][][])this.sketch.invoke(this.sketches, var12, var13, var12 + 2, var13 + 2);
         float var15 = (float)(var8 - var12);
         float var16 = (float)(var10 - var13);
         float var17 = mudmmNUthY(var14[0], var15, var16);
         var2[var7] = Math.signum(var17) * var17 * var17;
         var3[var7] = new float[]{
            mudmmNUthY(var14[1], var15, var16), mudmmNUthY(var14[2], var15, var16), mudmmNUthY(var14[3], var15, var16), mudmmNUthY(var14[4], var15, var16)
         };
      }
   }

   private static float mudmmNUthY(float[][] var0, float var1, float var2) {
      return (1.0F - var2) * ((1.0F - var1) * var0[0][0] + var1 * var0[0][1]) + var2 * ((1.0F - var1) * var0[1][0] + var1 * var0[1][1]);
   }

   private CCRphoHVgo.NKppKJwlVn mxZApJkvFV(CdbimOgqwy.NMXHUHVHnu var1) throws ReflectiveOperationException, InterruptedException {
      float[] var2 = new float[1024];
      int var3 = var1.fImBBnmqyb >> 1;
      int var4 = 256 * this.scale;
      int var5 = Math.floorDiv(var1.fdOhyrbHkL, var4) - 1;
      int var6 = Math.floorDiv(var1.fgLFcAcJNY, var4) - 1;
      int var7 = Math.floorDiv(var1.fdOhyrbHkL + 32 * var1.fImBBnmqyb, var4) + 2;
      int var8 = Math.floorDiv(var1.fgLFcAcJNY + 32 * var1.fImBBnmqyb, var4) + 2;
      int var9 = var7 - var5;
      int var10 = var8 - var6;
      ArrayList var11 = new ArrayList();

      for (int var12 = var5 - 8; var12 < var7 + 8 + 48; var12 += 48) {
         for (int var13 = var6 - 8; var13 < var8 + 8 + 48; var13 += 48) {
            int var14 = var12;
            int var15 = var13;
            var11.add(() -> this.coarseSlice.invoke(this.pipeline, var14, var15, var14 + 1, var15 + 1));
         }
      }

      this.mUmtultBxh(var11);
      this.mFisRZeYFn();
      float[] var21;
      synchronized (this.fAWfSuItuR) {
         var21 = (float[])this.tensorData.get(this.coarseSlice.invoke(this.pipeline, var5, var6, var7, var8));
      }

      float[] var23 = new float[var9 * var10];

      for (int var24 = 0; var24 < var9 * var10; var24++) {
         float var27 = var21[6 * var9 * var10 + var24];
         var23[var24] = var27 > 1.0E-6F ? var21[var24] / var27 : 0.0F;
      }

      for (int var25 = 0; var25 < 1024; var25++) {
         double var28 = var1.fgLFcAcJNY + (var25 & 31) * var1.fImBBnmqyb + var3;
         double var17 = var1.fdOhyrbHkL + (var25 >> 5) * var1.fImBBnmqyb + var3;
         float var19 = mYWcpJLYTQ(var23, var9, var10, (float)(var17 / var4 - 0.5 - var5), (float)(var28 / var4 - 0.5 - var6));
         var2[var25] = Math.signum(var19) * var19 * var19;
      }

      this.fgOluMIejk.set((var7x, var8x) -> {
         float var9x = mYWcpJLYTQ(var23, var9, var10, (float)((double)var8x / var4 - 0.5 - var5), (float)((double)var7x / var4 - 0.5 - var6));
         return this.mcwecVwjoZ(Math.signum(var9x) * var9x * var9x);
      });
      CCRphoHVgo.NKppKJwlVn var26 = mmNHUPFkjy();
      float[][] var29 = this.maPOCzjmLd(var1);
      if (this.fhlWIWFUJB.size() > 8192) {
         this.fhlWIWFUJB.clear();
      }

      this.fhlWIWFUJB.put(var1.fJLQvNQBGk, new CdbimOgqwy.NyvYcszsHD(1, var2, var29));
      this.mLjqtYLTCy(var1.fJLQvNQBGk, var2, var29);
      this.writeColumns(var26, var1, var2, var29, null);
      return var26;
   }

   private CCRphoHVgo.NKppKJwlVn mhVXeTZHyg(CdbimOgqwy.NMXHUHVHnu var1) throws ReflectiveOperationException, InterruptedException {
      if (var1.fImBBnmqyb * 32 <= 256) {
         return this.mHqIpuHhtG(var1);
      }

      int var2 = var1.fImBBnmqyb >> 1;
      int var3 = 32 / this.scale + 1;
      int var4 = mDfwBWDDtO(var1.fdOhyrbHkL, this.scale) - var3;
      int var5 = mDfwBWDDtO(var1.fgLFcAcJNY, this.scale) - var3;
      int var6 = mDfwBWDDtO(var1.fdOhyrbHkL + 32 * var1.fImBBnmqyb, this.scale) + 1 + var3;
      int var7 = mDfwBWDDtO(var1.fgLFcAcJNY + 32 * var1.fImBBnmqyb, this.scale) + 1 + var3;
      ArrayList var8 = new ArrayList();

      for (int var9 = var4; var9 < var6; var9 += 256) {
         for (int var10 = var5; var10 < var7; var10 += 256) {
            int var11 = var9;
            int var12 = var10;
            var8.add(() -> this.getElevation.invoke(this.pipeline, var11, var12, Math.min(var6, var11 + 256), Math.min(var7, var12 + 256), false));
         }
      }

      this.mUmtultBxh(var8);
      int var17 = var6 - var4;
      int var18 = var7 - var5;
      float[][] var19;
      synchronized (this.fAWfSuItuR) {
         var19 = (float[][])this.getElevation.invoke(this.pipeline, var4, var5, var6, var7, false);
      }

      float[] var21 = new float[1024];

      for (int var13 = 0; var13 < 1024; var13++) {
         float var14 = var1.fgLFcAcJNY + (var13 & 31) * var1.fImBBnmqyb + var2;
         float var15 = var1.fdOhyrbHkL + (var13 >> 5) * var1.fImBBnmqyb + var2;
         var21[var13] = mYWcpJLYTQ(var19[0], var17, var18, var15 / this.scale - var4, var14 / this.scale - var5);
      }

      float[] var22 = var19[0];
      this.fgOluMIejk
         .set((var6x, var7x) -> this.mcwecVwjoZ(mYWcpJLYTQ(var22, var17, var18, (float)var7x / this.scale - var4, (float)var6x / this.scale - var5)));
      CCRphoHVgo.NKppKJwlVn var23 = mmNHUPFkjy();
      this.writeColumns(var23, var1, var21, this.maPOCzjmLd(var1), null);
      return var23;
   }

   private CCRphoHVgo.NKppKJwlVn mHqIpuHhtG(CdbimOgqwy.NMXHUHVHnu var1) throws ReflectiveOperationException, InterruptedException {
      this.mFisRZeYFn();
      CCRphoHVgo.NKppKJwlVn var2 = mmNHUPFkjy();
      int var3 = var1.fImBBnmqyb >> 1;
      int var4 = var1.fgLFcAcJNY & -256;
      int var5 = var1.fdOhyrbHkL & -256;
      Object var6 = this.mHAliVygTy(var4, var5);
      short[][] var7 = (short[][])this.mapHeights.get(var6);
      short[][] var8 = (short[][])this.mapBiomes.get(var6);
      this.fgOluMIejk.set((var1x, var2x) -> {
         Object var3x = this.fXsassxuni.get((long)(var1x & -256) << 32 | var2x & -256 & 4294967295L);
         if (var3x == null) {
            return this.mnaQUbQaYM(var1x, var2x);
         }

         try {
            return this.mcwecVwjoZ(((short[][])this.mapHeights.get(var3x))[var2x & 0xFF][var1x & 0xFF]);
         } catch (ReflectiveOperationException var5x) {
            return Integer.MIN_VALUE;
         }
      });

      for (int var9 = 0; var9 < 1024; var9++) {
         int var10 = var1.fgLFcAcJNY + (var9 & 31) * var1.fImBBnmqyb + var3;
         int var11 = var1.fdOhyrbHkL + (var9 >> 5) * var1.fImBBnmqyb + var3;
         int var12 = Math.max(0, Math.min(255, var10 - var4));
         int var13 = Math.max(0, Math.min(255, var11 - var5));
         int var14 = var1.fImBBnmqyb >= 4 ? this.mcwecVwjoZ(var7[var13][var12]) : this.mkpeOKiUgv(var7, var12, var13);
         this.mFhBdJFVIt(var2, var9, var14, this.mgVdojoRoe(var8[var13][var12]));
      }

      return var2;
   }

   private int mkpeOKiUgv(short[][] var1, int var2, int var3) {
      int var4 = var2 & -4;
      int var5 = var3 & -4;
      int var6 = Math.min(255, var4 + 4);
      int var7 = Math.min(255, var5 + 4);
      double var8 = (var2 - var4) / 4.0;
      double var10 = (var3 - var5) / 4.0;
      int var12 = this.mcwecVwjoZ(var1[var5][var4]) + 1;
      int var13 = this.mcwecVwjoZ(var1[var5][var6]) + 1;
      int var14 = this.mcwecVwjoZ(var1[var7][var4]) + 1;
      int var15 = this.mcwecVwjoZ(var1[var7][var6]) + 1;
      double var16 = (var12 * (1.0 - var8) + var13 * var8) * (1.0 - var10) + (var14 * (1.0 - var8) + var15 * var8) * var10;
      return (int)Math.ceil(var16) - 1;
   }

   private Object mHAliVygTy(int var1, int var2) throws ReflectiveOperationException {
      long var3 = (long)var1 << 32 | var2 & 4294967295L;
      Object var5 = this.fXsassxuni.get(var3);
      if (var5 == null) {
         synchronized (this.fAWfSuItuR) {
            var5 = this.scale <= 1
               ? this.handle1x.invoke(this.provider, var2, var1, var2 + 256, var1 + 256)
               : this.handleUpsampled.invoke(this.provider, var2, var1, var2 + 256, var1 + 256, this.scale);
         }

         this.fXsassxuni.put(var3, var5);
      }

      return var5;
   }

   private float[][] maPOCzjmLd(CdbimOgqwy.NMXHUHVHnu var1) throws ReflectiveOperationException {
      float[][] var2 = new float[5][25];
      float[] var3 = new float[1];
      synchronized (this.fAWfSuItuR) {
         for (int var5 = 0; var5 < 5; var5++) {
            for (int var6 = 0; var6 < 5; var6++) {
               int var7 = mDfwBWDDtO(var1.fdOhyrbHkL + var5 * 8 * var1.fImBBnmqyb, this.scale);
               int var8 = mDfwBWDDtO(var1.fgLFcAcJNY + var6 * 8 * var1.fImBBnmqyb, this.scale);
               float[] var9 = (float[])this.climate.invoke(this.pipeline, var7, var8, var7 + 1, var8 + 1, var3, 1, 1);

               for (int var10 = 0; var10 < 5; var10++) {
                  var2[var10][var5 * 5 + var6] = var9[var10];
               }
            }
         }

         return var2;
      }
   }

   private void writeColumns(CCRphoHVgo.NKppKJwlVn var1, CdbimOgqwy.NMXHUHVHnu var2, float[] var3, float @Nullable [][] var4, float @Nullable [][] var5) throws ReflectiveOperationException {
      int var6 = var2.fImBBnmqyb >> 1;
      float[] var7 = new float[5];
      float[] var8 = new float[9];
      short[] var9 = new short[1024];

      for (int var10 = 0; var10 < 1024; var10++) {
         int var11 = var10 & 31;
         int var12 = var10 >> 5;
         float var13 = var3[var10];
         if (var4 != null) {
            float var14 = (var12 + 0.5F) / 8.0F;
            float var15 = (var11 + 0.5F) / 8.0F;
            float var16 = mYWcpJLYTQ(var4[0], 5, 5, var14, var15);
            float var17 = mYWcpJLYTQ(var4[4], 5, 5, var14, var15);
            var7[0] = var16 + var17 * Math.max(0.0F, var13);
            var7[1] = mYWcpJLYTQ(var4[1], 5, 5, var14, var15);
            var7[2] = mYWcpJLYTQ(var4[2], 5, 5, var14, var15);
            var7[3] = mYWcpJLYTQ(var4[3], 5, 5, var14, var15);
            var7[4] = var17;
         } else {
            System.arraycopy(var5[var10], 0, var7, 0, 4);
         }

         for (int var20 = -1; var20 <= 1; var20++) {
            for (int var21 = -1; var21 <= 1; var21++) {
               int var22 = Math.max(0, Math.min(31, var11 + var21));
               int var23 = Math.max(0, Math.min(31, var12 + var20));
               var8[(var20 + 1) * 3 + var21 + 1] = var3[var23 << 5 | var22];
            }
         }

         var9[var10] = this.classify(
            var13, var7, var2.fgLFcAcJNY + var11 * var2.fImBBnmqyb + var6, var2.fdOhyrbHkL + var12 * var2.fImBBnmqyb + var6, var8, var2.fImBBnmqyb
         );
      }

      for (int var18 = 0; var18 < 1024; var18++) {
         short var19 = var2.fImBBnmqyb >= 64 ? this.movWvJROZF(var9, var18) : var9[var18];
         this.mFhBdJFVIt(var1, var18, this.mcwecVwjoZ(var3[var18]), this.mgVdojoRoe(var19));
      }
   }

   private short movWvJROZF(short[] var1, int var2) {
      int var3 = var2 & 31;
      int var4 = var2 >> 5;
      short var5 = var1[var2];
      short var6 = var5;
      int var7 = 0;
      int var8 = 0;

      for (int var9 = -1; var9 <= 1; var9++) {
         for (int var10 = -1; var10 <= 1; var10++) {
            int var11 = var3 + var10;
            int var12 = var4 + var9;
            if ((var10 != 0 || var9 != 0) && var11 >= 0 && var11 <= 31 && var12 >= 0 && var12 <= 31) {
               short var13 = var1[var12 << 5 | var11];
               if (var13 == var5) {
                  var7++;
               } else if (var8 != 0 && var13 != var6) {
                  var8--;
               } else {
                  var6 = var13;
                  var8++;
               }
            }
         }
      }

      return var7 <= 1 && var8 >= 3 ? var6 : var5;
   }

   private static float mYWcpJLYTQ(float[] var0, int var1, int var2, float var3, float var4) {
      var3 = Math.max(0.0F, Math.min(var1 - 1.0F, var3));
      var4 = Math.max(0.0F, Math.min(var2 - 1.0F, var4));
      int var5 = (int)var3;
      int var6 = (int)var4;
      int var7 = Math.min(var1 - 1, var5 + 1);
      int var8 = Math.min(var2 - 1, var6 + 1);
      float var9 = var3 - var5;
      float var10 = var4 - var6;
      return (1.0F - var9) * (1.0F - var10) * var0[var5 * var2 + var6]
         + (1.0F - var9) * var10 * var0[var5 * var2 + var8]
         + var9 * (1.0F - var10) * var0[var7 * var2 + var6]
         + var9 * var10 * var0[var7 * var2 + var8];
   }

   static String counts() {
      StringBuilder var0 = new StringBuilder("terrain diffusion tiles");
      String[] var1 = new String[]{"sketch", "coarse", "latents", "finished"};

      for (int var2 = 0; var2 < 4; var2++) {
         long var3 = STAGE_TILES.get(var2);
         var0.append(' ').append(var1[var2]).append(' ').append(var3);
         if (var3 > 0L) {
            var0.append(String.format(Locale.ROOT, " (%.2f s each)", STAGE_NANOS.get(var2) / 1.0E9 / var3));
         }
      }

      return var0.toString();
   }

   interface NDDxnzDvip {
      void plant(CCRphoHVgo.NKppKJwlVn var1, int var2, int var3, int var4);
   }

   private static final class NMXHUHVHnu {
      final long fJLQvNQBGk;
      final int fgLFcAcJNY;
      final int fdOhyrbHkL;
      final int fImBBnmqyb;
      final int fFziNIziDU;
      final boolean fpQVABZmmL;
      volatile double frFFrUegHU;
      volatile long fdVbFtTNHm = System.nanoTime();

      NMXHUHVHnu(long var1, int var3, int var4, int var5, int var6, boolean var7, double var8) {
         this.fJLQvNQBGk = var1;
         this.fgLFcAcJNY = var3;
         this.fdOhyrbHkL = var4;
         this.fImBBnmqyb = var5;
         this.fFziNIziDU = var6;
         this.fpQVABZmmL = var7;
         this.frFFrUegHU = var8;
      }
   }

   private record NavNRIzxbX(CCRphoHVgo.NKppKJwlVn tile, int stage, boolean complete) {
   }

   private interface NhXFmMpRBG {
      void run() throws ReflectiveOperationException;
   }

   private record NyvYcszsHD(int stage, float[] elevations, float @Nullable [][] grid) {
   }
}
