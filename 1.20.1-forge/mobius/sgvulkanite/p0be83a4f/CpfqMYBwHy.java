package mobius.sgvulkanite.p0be83a4f;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import mobius.seedgen.pc67daf3f.CTJRAejRhX;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.PalettedContainer;
import net.minecraft.world.level.chunk.PalettedContainerRO;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.UpgradeData;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.GenerationStep.Carving;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import org.jspecify.annotations.Nullable;

public final class CpfqMYBwHy {
   private static final ChunkStatus[] fvXlbFyJiJ = new ChunkStatus[]{
      ChunkStatus.f_62315_, ChunkStatus.f_62316_, ChunkStatus.f_62317_, ChunkStatus.f_62318_, ChunkStatus.f_62319_, ChunkStatus.f_62320_, ChunkStatus.f_62322_
   };
   private final ServerLevel feQLvwoBcb;
   private final CaLJQrlIOb fYtCOFZTGw;
   private final ExecutorService threads;
   private volatile String fENZDawCVM = "";
   private volatile Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> fsRIWIOixV = new Long2ObjectOpenHashMap();
   private volatile Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> fNuILOaKwU = new Long2ObjectOpenHashMap();
   private volatile Long2IntOpenHashMap fbPXtUcVhP = new Long2IntOpenHashMap();
   private volatile @Nullable Throwable lastFailure;
   private volatile List<BoundingBox> fKxMZFDAPe = List.of();
   private volatile boolean fmcyuWtjUh;
   private volatile Long2ObjectOpenHashMap<LevelChunkSection[]> fiVyNoNdQZ = new Long2ObjectOpenHashMap();
   private @Nullable LongSet noStarts;
   private volatile Long2IntOpenHashMap fTVZfVSlbs = new Long2IntOpenHashMap();

   public CpfqMYBwHy(ServerLevel var1, ExecutorService var2) {
      this.feQLvwoBcb = var1;
      this.threads = var2;
      this.fYtCOFZTGw = CaLJQrlIOb.of(var1);
   }

   public CpfqMYBwHy mFvkPDrdZs(LongSet var1) {
      this.noStarts = var1;
      return this;
   }

   public ServerLevel monNXPQPRE() {
      return this.feQLvwoBcb;
   }

   public String mdMdXRRjZZ() {
      return this.fENZDawCVM;
   }

   public Long2IntOpenHashMap mZHrKeoXJH() {
      return this.fTVZfVSlbs;
   }

   public Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> mtsGPBiycm() {
      return this.fsRIWIOixV;
   }

   public Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> mdCbTAelcF() {
      return this.fNuILOaKwU;
   }

   public Long2IntOpenHashMap mMZDlNdvhV() {
      return this.fbPXtUcVhP;
   }

   public List<BoundingBox> mNrZyxdxMM() {
      return this.fKxMZFDAPe;
   }

   public void mufnbVtXDs(boolean var1) {
      this.fmcyuWtjUh = var1;
   }

   public BlockState mCIlzpklcI(int var1, int var2, int var3) {
      LevelChunkSection[] var4 = (LevelChunkSection[])this.fiVyNoNdQZ.get(ChunkPos.m_45589_(var1 >> 4, var3 >> 4));
      int var5 = this.feQLvwoBcb.m_151564_(var2);
      return var4 != null && var5 >= 0 && var5 < var4.length ? var4[var5].m_62982_(var1 & 15, var2 & 15, var3 & 15) : Blocks.f_50016_.m_49966_();
   }

   public @Nullable Throwable lastFailure() {
      return this.lastFailure;
   }

   public Long2ObjectOpenHashMap<ProtoChunk> mCIzlwqeTa(int var1, int var2, int var3) {
      return this.mOfRQplQQW(var1, var2, var3, true);
   }

   public Long2ObjectOpenHashMap<ProtoChunk> mOfRQplQQW(int var1, int var2, int var3, boolean var4) {
      Long2ObjectOpenHashMap var5 = this.mvDEwJqSkE(var1, var2, var3);
      StringBuilder var6 = new StringBuilder();
      this.lastFailure = null;

      for (ChunkStatus var10 : fvXlbFyJiJ) {
         if (var10 == ChunkStatus.f_62322_ && !var4) {
            ObjectIterator var11 = var5.values().iterator();

            while (var11.hasNext()) {
               CpfqMYBwHy.NxYNgTiLpx var12 = (CpfqMYBwHy.NxYNgTiLpx)var11.next();
               var12.chunk.m_8040_(Map.of());
            }
         }

         if (var10 == ChunkStatus.f_62322_ && var4) {
            ArrayList var18 = new ArrayList();
            ObjectIterator var19 = var5.values().iterator();

            while (var19.hasNext()) {
               CpfqMYBwHy.NxYNgTiLpx var13 = (CpfqMYBwHy.NxYNgTiLpx)var19.next();

               for (StructureStart var15 : var13.chunk.m_6633_().values()) {
                  for (StructurePiece var17 : var15.m_73602_()) {
                     var18.add(var17.m_73547_());
                  }
               }
            }

            this.fKxMZFDAPe = var18;
         }

         this.mLSxGZTIWu(var5, var10, var1, var2, var3, var6);
      }

      this.fENZDawCVM = var6.toString();
      return mcsRNwhdwy(var5, var1, var2, var3);
   }

   public List<Long2ObjectOpenHashMap<ProtoChunk>> mQVNTZcsAb(int var1, int var2, int var3) {
      return this.mAXbUzeuLA(var1, var2, var3, var3);
   }

   public List<Long2ObjectOpenHashMap<ProtoChunk>> mAXbUzeuLA(int var1, int var2, int var3, int var4) {
      Long2ObjectOpenHashMap var5 = this.mCvlZbLFBY(var1, var2, var3, var4);
      StringBuilder var6 = new StringBuilder();
      this.lastFailure = null;

      for (ChunkStatus var10 : fvXlbFyJiJ) {
         if (var10 != ChunkStatus.f_62322_) {
            this.mOUqxGbJZL(var5, var10, var1, var2, var3, var4, var6);
         }
      }

      Long2ObjectOpenHashMap var11 = this.mSHApRNeNn(var5, var1, var2, var3, var4);
      this.mOUqxGbJZL(var5, ChunkStatus.f_62322_, var1, var2, var3, var4, var6);
      this.mOUqxGbJZL(var11, ChunkStatus.f_62322_, var1, var2, var3, var4, var6);
      this.fENZDawCVM = var6.toString();
      return List.of(mpZNcJWsSu(var5, var1, var2, var3, var4), mpZNcJWsSu(var11, var1, var2, var3, var4));
   }

   private Long2ObjectOpenHashMap<CpfqMYBwHy.NxYNgTiLpx> mSHApRNeNn(Long2ObjectOpenHashMap<CpfqMYBwHy.NxYNgTiLpx> var1, int var2, int var3, int var4, int var5) {
      int var6 = 1 + CbtdosLgrY.fneaHVYkmj.miLGgOMmPo(ChunkStatus.f_62322_).mXDAnqPpIx().mgsvccZKJO();
      Long2ObjectOpenHashMap var7 = new Long2ObjectOpenHashMap();

      for (int var8 = var2 - var6; var8 < var2 + var4 + var6; var8++) {
         for (int var9 = var3 - var6; var9 < var3 + var5 + var6; var9++) {
            CpfqMYBwHy.NxYNgTiLpx var10 = (CpfqMYBwHy.NxYNgTiLpx)var1.get(ChunkPos.m_45589_(var8, var9));
            if (var10 != null) {
               ProtoChunk var11 = var10.chunk;
               ProtoChunk var12 = new ProtoChunk(
                  var11.m_7697_(), UpgradeData.f_63320_, this.feQLvwoBcb, this.feQLvwoBcb.m_9598_().m_175515_(Registries.f_256952_), null
               );
               LevelChunkSection[] var13 = var11.m_7103_();

               for (int var14 = 0; var14 < var13.length; var14++) {
                  var12.m_7103_()[var14] = mjZEpZZrFH(var13[var14]);
               }

               for (Entry var15 : var11.m_6890_()) {
                  var12.m_6511_((Types)var15.getKey(), (long[])((Heightmap)var15.getValue()).m_64239_().clone());
               }

               for (Carving var17 : Carving.values()) {
                  CarvingMask var18 = var11.m_183612_(var17);
                  if (var18 != null) {
                     var12.m_188186_(var17, new CarvingMask(var18.m_187584_(), this.feQLvwoBcb.m_141937_()));
                  }
               }

               var12.m_62737_(var11.m_62769_());
               var12.m_7150_(var11.m_6415_());
               var7.put(ChunkPos.m_45589_(var8, var9), new CpfqMYBwHy.NxYNgTiLpx(var12));
            }
         }
      }

      return var7;
   }

   private Long2ObjectOpenHashMap<CpfqMYBwHy.NxYNgTiLpx> mvDEwJqSkE(int var1, int var2, int var3) {
      return this.mCvlZbLFBY(var1, var2, var3, var3);
   }

   private Long2ObjectOpenHashMap<CpfqMYBwHy.NxYNgTiLpx> mCvlZbLFBY(int var1, int var2, int var3, int var4) {
      CqCvYmAysG var5 = CbtdosLgrY.fneaHVYkmj.miLGgOMmPo(ChunkStatus.f_62322_);
      int var6 = 0;

      for (ChunkStatus var10 : fvXlbFyJiJ) {
         int var11 = 1 + (var10 == ChunkStatus.f_62322_ ? 0 : var5.mddtltyXxC(var10));
         var6 = Math.max(var6, var11 + CbtdosLgrY.fneaHVYkmj.miLGgOMmPo(var10).mXDAnqPpIx().mgsvccZKJO());
      }

      Long2ObjectOpenHashMap var12 = new Long2ObjectOpenHashMap();

      for (int var13 = var1 - var6; var13 < var1 + var3 + var6; var13++) {
         for (int var14 = var2 - var6; var14 < var2 + var4 + var6; var14++) {
            ProtoChunk var15 = new ProtoChunk(
               new ChunkPos(var13, var14), UpgradeData.f_63320_, this.feQLvwoBcb, this.feQLvwoBcb.m_9598_().m_175515_(Registries.f_256952_), null
            );
            var12.put(ChunkPos.m_45589_(var13, var14), new CpfqMYBwHy.NxYNgTiLpx(var15));
         }
      }

      return var12;
   }

   private void mLSxGZTIWu(Long2ObjectOpenHashMap<CpfqMYBwHy.NxYNgTiLpx> var1, ChunkStatus var2, int var3, int var4, int var5, StringBuilder var6) {
      this.mOUqxGbJZL(var1, var2, var3, var4, var5, var5, var6);
   }

   private void mOUqxGbJZL(Long2ObjectOpenHashMap<CpfqMYBwHy.NxYNgTiLpx> var1, ChunkStatus var2, int var3, int var4, int var5, int var6, StringBuilder var7) {
      CqCvYmAysG var8 = CbtdosLgrY.fneaHVYkmj.miLGgOMmPo(ChunkStatus.f_62322_);
      long var9 = System.nanoTime();
      CqCvYmAysG var11 = CbtdosLgrY.fneaHVYkmj.miLGgOMmPo(var2);
      int var12 = 1 + (var2 == ChunkStatus.f_62322_ ? 0 : var8.mddtltyXxC(var2));
      int var13 = var11.mwcoYrjOJX() <= 0 ? 1 : 2 * var11.mwcoYrjOJX() + 1;
      boolean var14 = var2 == ChunkStatus.f_62322_
         || var2 == ChunkStatus.f_62318_ && this.feQLvwoBcb.m_7726_().m_8481_().getClass().getName().startsWith("builderb0y.bigglobe.");
      int var15 = 0;
      int var16 = 0;
      LongSet var17 = var2 == ChunkStatus.f_62315_ ? this.noStarts : null;

      for (int var18 = 0; var18 < var13; var18++) {
         for (int var19 = 0; var19 < var13; var19++) {
            ArrayList var20 = new ArrayList();

            for (int var21 = var3 - var12; var21 < var3 + var5 + var12; var21++) {
               for (int var22 = var4 - var12; var22 < var4 + var6 + var12; var22++) {
                  if (Math.floorMod(var21, var13) == var18 && Math.floorMod(var22, var13) == var19) {
                     CpfqMYBwHy.NxYNgTiLpx var23 = (CpfqMYBwHy.NxYNgTiLpx)var1.get(ChunkPos.m_45589_(var21, var22));
                     if (!var23.chunk.m_6415_().m_62427_(var2) && this.ready(var1, var21, var22, var11)) {
                        if (var17 != null && var17.contains(ChunkPos.m_45589_(var21, var22))) {
                           var23.chunk.m_7150_(var2);
                           var16++;
                        } else {
                           var15++;
                           int var24 = var21;
                           int var25 = var22;
                           Runnable var26 = () -> {
                              CxbiWFWtxH var6x = CxbiWFWtxH.create(
                                 var24, var25, var11.mXDAnqPpIx().mgsvccZKJO(), (var1xx, var2xx) -> (CTsuAzCbFR)var1.get(ChunkPos.m_45589_(var1xx, var2xx))
                              );

                              try {
                                 CGufiIhaVt.mPRJLODXkt(var11, this.fYtCOFZTGw, var6x, var23.chunk).join();
                              } catch (RuntimeException | LinkageError var8x) {
                                 this.lastFailure = var8x;
                              }
                           };
                           if (var14) {
                              var26.run();
                           } else {
                              var20.add(CompletableFuture.runAsync(var26, this.threads));
                           }
                        }
                     }
                  }
               }
            }

            CompletableFuture.allOf(var20.toArray(new CompletableFuture[0])).join();
         }
      }

      if (var17 != null) {
         for (int var27 = var3 - var12; var27 < var3 + var5 + var12; var27++) {
            for (int var30 = var4 - var12; var30 < var4 + var6 + var12; var30++) {
               CpfqMYBwHy.NxYNgTiLpx var32 = (CpfqMYBwHy.NxYNgTiLpx)var1.get(ChunkPos.m_45589_(var27, var30));
               if (var32 != null && var32.chunk.m_6415_().m_62427_(var2) && var32.chunk.m_6633_().isEmpty()) {
                  var17.add(ChunkPos.m_45589_(var27, var30));
               }
            }
         }
      }

      var7.append(
         String.format(
            Locale.ROOT,
            "%s %d ms (%d%s), ",
            var2.toString().replace("minecraft:", ""),
            (System.nanoTime() - var9) / 1000000L,
            var15,
            var16 > 0 ? " + " + var16 + " known empty" : ""
         )
      );
      if (var2 == ChunkStatus.f_62320_) {
         this.fsRIWIOixV = CefDmIjmhc.real(mpZNcJWsSu(var1, var3, var4, var5, var6));
         this.fTVZfVSlbs = COdjUeeqzs.mVwNdlQJoo(mpZNcJWsSu(var1, var3, var4, var5, var6));
         if (this.fmcyuWtjUh) {
            Long2ObjectOpenHashMap var28 = new Long2ObjectOpenHashMap();
            ObjectIterator var31 = mpZNcJWsSu(var1, var3, var4, var5, var6).long2ObjectEntrySet().iterator();

            while (var31.hasNext()) {
               it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry var33 = (it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry)var31.next();
               LevelChunkSection[] var34 = ((ProtoChunk)var33.getValue()).m_7103_();
               LevelChunkSection[] var35 = new LevelChunkSection[var34.length];

               for (int var36 = 0; var36 < var34.length; var36++) {
                  var35[var36] = mjZEpZZrFH(var34[var36]);
               }

               var28.put(var33.getLongKey(), var35);
            }

            this.fiVyNoNdQZ = var28;
         }

         if (this.feQLvwoBcb.m_6042_().f_63856_()) {
            Long2IntOpenHashMap var29 = new Long2IntOpenHashMap();
            var29.defaultReturnValue(Integer.MAX_VALUE);
            this.fNuILOaKwU = CefDmIjmhc.mIkxTtJxWt(mpZNcJWsSu(var1, var3, var4, var5, var6), var29);
            this.fbPXtUcVhP = var29;
         } else {
            this.fNuILOaKwU = this.fsRIWIOixV;
         }
      }
   }

   private static Long2ObjectOpenHashMap<ProtoChunk> mcsRNwhdwy(Long2ObjectOpenHashMap<CpfqMYBwHy.NxYNgTiLpx> var0, int var1, int var2, int var3) {
      return mpZNcJWsSu(var0, var1, var2, var3, var3);
   }

   private static Long2ObjectOpenHashMap<ProtoChunk> mpZNcJWsSu(Long2ObjectOpenHashMap<CpfqMYBwHy.NxYNgTiLpx> var0, int var1, int var2, int var3, int var4) {
      Long2ObjectOpenHashMap var5 = new Long2ObjectOpenHashMap();

      for (int var6 = var1; var6 < var1 + var3; var6++) {
         for (int var7 = var2; var7 < var2 + var4; var7++) {
            var5.put(ChunkPos.m_45589_(var6, var7), ((CpfqMYBwHy.NxYNgTiLpx)var0.get(ChunkPos.m_45589_(var6, var7))).chunk);
         }
      }

      return var5;
   }

   private boolean ready(Long2ObjectOpenHashMap<CpfqMYBwHy.NxYNgTiLpx> var1, int var2, int var3, CqCvYmAysG var4) {
      int var5 = var4.mXDAnqPpIx().mgsvccZKJO();

      for (int var6 = -var5; var6 <= var5; var6++) {
         for (int var7 = -var5; var7 <= var5; var7++) {
            CpfqMYBwHy.NxYNgTiLpx var8 = (CpfqMYBwHy.NxYNgTiLpx)var1.get(ChunkPos.m_45589_(var2 + var6, var3 + var7));
            ChunkStatus var9 = var4.mXDAnqPpIx().get(Math.max(Math.abs(var6), Math.abs(var7)));
            if (var8 == null || !var8.chunk.m_6415_().m_62427_(var9)) {
               return false;
            }
         }
      }

      return true;
   }

   public static LevelChunkSection mjZEpZZrFH(LevelChunkSection var0) {
      PalettedContainerRO var1 = var0.m_187996_();
      return CTJRAejRhX.muerrMcaRm(CTJRAejRhX.mqqPjofEdE(var0.m_63019_()), var1 instanceof PalettedContainer var2 ? var2.m_199931_() : var1);
   }

   static final class NxYNgTiLpx extends CTsuAzCbFR {
      final ProtoChunk chunk;

      NxYNgTiLpx(ProtoChunk var1) {
         super(var1.m_7697_());
         this.chunk = var1;
      }

      @Override
      public @Nullable ChunkAccess getChunkIfPresentUnchecked(ChunkStatus var1) {
         return this.chunk.m_6415_().m_62427_(var1) ? this.chunk : null;
      }

      @Override
      public @Nullable ChunkAccess getChunkIfPresent(ChunkStatus var1) {
         return this.getChunkIfPresentUnchecked(var1);
      }

      @Override
      public ChunkAccess getLatestChunk() {
         return this.chunk;
      }

      @Override
      public ChunkStatus getPersistedStatus() {
         return this.chunk.m_6415_();
      }

      @Override
      public int getTicketLevel() {
         return 0;
      }

      @Override
      public int getQueueLevel() {
         return 0;
      }
   }
}
