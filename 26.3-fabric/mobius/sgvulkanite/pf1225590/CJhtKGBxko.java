package mobius.sgvulkanite.pf1225590;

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
import net.minecraft.server.level.GenerationChunkHolder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.StaticCache2D;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.UpgradeData;
import net.minecraft.world.level.chunk.status.ChunkPyramid;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.chunk.status.ChunkStep;
import net.minecraft.world.level.chunk.status.WorldGenContext;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import org.jspecify.annotations.Nullable;

public final class CJhtKGBxko {
   private static final ChunkStatus[] fQADLmSfXL = new ChunkStatus[]{
      ChunkStatus.STRUCTURE_STARTS, ChunkStatus.STRUCTURE_REFERENCES, ChunkStatus.BIOMES, ChunkStatus.TERRAIN, ChunkStatus.FEATURES
   };
   private final ServerLevel fgcxDDXtAc;
   private final WorldGenContext fauJRUEolq;
   private final ExecutorService threads;
   private volatile String fioXEEeTYZ = "";
   private volatile Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> fynzwDZXFt = new Long2ObjectOpenHashMap();
   private volatile Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> fXQHIKfPZw = new Long2ObjectOpenHashMap();
   private volatile Long2IntOpenHashMap fZYNlJLJLX = new Long2IntOpenHashMap();
   private volatile @Nullable Throwable lastFailure;
   private volatile List<BoundingBox> fTEpERiBmk = List.of();
   private volatile boolean fWuAsudSWJ;
   private volatile Long2ObjectOpenHashMap<LevelChunkSection[]> fEcASgnvdc = new Long2ObjectOpenHashMap();
   private @Nullable LongSet noStarts;
   private volatile Long2IntOpenHashMap fXAyVOhcWN = new Long2IntOpenHashMap();

   public CJhtKGBxko(ServerLevel var1, ExecutorService var2) {
      this.fgcxDDXtAc = var1;
      this.threads = var2;
      this.fauJRUEolq = new WorldGenContext(
         var1,
         var1.getChunkSource().getGenerator(),
         var1.getServer().getStructureTemplateManager(),
         var1.getChunkSource().getLightEngine(),
         var1.getServer(),
         var0 -> {}
      );
   }

   public CJhtKGBxko mdSYVloxnr(LongSet var1) {
      this.noStarts = var1;
      return this;
   }

   public ServerLevel mcamNIAsLA() {
      return this.fgcxDDXtAc;
   }

   public String mlZMwMngNg() {
      return this.fioXEEeTYZ;
   }

   public Long2IntOpenHashMap mgsVjlwAdk() {
      return this.fXAyVOhcWN;
   }

   public Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> mtbbmuZCbd() {
      return this.fynzwDZXFt;
   }

   public Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> mPrxSboAPc() {
      return this.fXQHIKfPZw;
   }

   public Long2IntOpenHashMap meqyDdAJTI() {
      return this.fZYNlJLJLX;
   }

   public List<BoundingBox> mcfAmFhTmW() {
      return this.fTEpERiBmk;
   }

   public void mchElpuGJC(boolean var1) {
      this.fWuAsudSWJ = var1;
   }

   public BlockState mRHEKyxQwW(int var1, int var2, int var3) {
      LevelChunkSection[] var4 = (LevelChunkSection[])this.fEcASgnvdc.get(ChunkPos.pack(var1 >> 4, var3 >> 4));
      int var5 = this.fgcxDDXtAc.getSectionIndex(var2);
      return var4 != null && var5 >= 0 && var5 < var4.length ? var4[var5].getBlockState(var1 & 15, var2 & 15, var3 & 15) : Blocks.AIR.defaultBlockState();
   }

   public @Nullable Throwable lastFailure() {
      return this.lastFailure;
   }

   public Long2ObjectOpenHashMap<ProtoChunk> mCtzSyNtpm(int var1, int var2, int var3) {
      return this.mEngRigBaU(var1, var2, var3, true);
   }

   public Long2ObjectOpenHashMap<ProtoChunk> mEngRigBaU(int var1, int var2, int var3, boolean var4) {
      Long2ObjectOpenHashMap var5 = this.muITERKtUj(var1, var2, var3);
      StringBuilder var6 = new StringBuilder();
      this.lastFailure = null;

      for (ChunkStatus var10 : fQADLmSfXL) {
         if (var10 == ChunkStatus.FEATURES && !var4) {
            ObjectIterator var11 = var5.values().iterator();

            while (var11.hasNext()) {
               CJhtKGBxko.NQZbhlQrVm var12 = (CJhtKGBxko.NQZbhlQrVm)var11.next();
               var12.chunk.setAllStarts(Map.of());
            }
         }

         if (var10 == ChunkStatus.FEATURES && var4) {
            ArrayList var18 = new ArrayList();
            ObjectIterator var19 = var5.values().iterator();

            while (var19.hasNext()) {
               CJhtKGBxko.NQZbhlQrVm var13 = (CJhtKGBxko.NQZbhlQrVm)var19.next();

               for (StructureStart var15 : var13.chunk.getAllStarts().values()) {
                  for (StructurePiece var17 : var15.getPieces()) {
                     var18.add(var17.getBoundingBox());
                  }
               }
            }

            this.fTEpERiBmk = var18;
         }

         this.mWRwPTiYnL(var5, var10, var1, var2, var3, var6);
      }

      this.fioXEEeTYZ = var6.toString();
      return mepACfySgd(var5, var1, var2, var3);
   }

   public List<Long2ObjectOpenHashMap<ProtoChunk>> moYSuYHfGG(int var1, int var2, int var3) {
      return this.mLLPEAiYSo(var1, var2, var3, var3);
   }

   public List<Long2ObjectOpenHashMap<ProtoChunk>> mLLPEAiYSo(int var1, int var2, int var3, int var4) {
      Long2ObjectOpenHashMap var5 = this.mANrOutWJQ(var1, var2, var3, var4);
      StringBuilder var6 = new StringBuilder();
      this.lastFailure = null;

      for (ChunkStatus var10 : fQADLmSfXL) {
         if (var10 != ChunkStatus.FEATURES) {
            this.mdoBZhMvYi(var5, var10, var1, var2, var3, var4, var6);
         }
      }

      Long2ObjectOpenHashMap var11 = this.mjFIuLRmaJ(var5, var1, var2, var3, var4);
      this.mdoBZhMvYi(var5, ChunkStatus.FEATURES, var1, var2, var3, var4, var6);
      this.mdoBZhMvYi(var11, ChunkStatus.FEATURES, var1, var2, var3, var4, var6);
      this.fioXEEeTYZ = var6.toString();
      return List.of(mzrSmSNcFe(var5, var1, var2, var3, var4), mzrSmSNcFe(var11, var1, var2, var3, var4));
   }

   private Long2ObjectOpenHashMap<CJhtKGBxko.NQZbhlQrVm> mjFIuLRmaJ(Long2ObjectOpenHashMap<CJhtKGBxko.NQZbhlQrVm> var1, int var2, int var3, int var4, int var5) {
      int var6 = 1 + ChunkPyramid.GENERATION_PYRAMID.getStepTo(ChunkStatus.FEATURES).accumulatedDependencies().getRadius();
      Long2ObjectOpenHashMap var7 = new Long2ObjectOpenHashMap();

      for (int var8 = var2 - var6; var8 < var2 + var4 + var6; var8++) {
         for (int var9 = var3 - var6; var9 < var3 + var5 + var6; var9++) {
            CJhtKGBxko.NQZbhlQrVm var10 = (CJhtKGBxko.NQZbhlQrVm)var1.get(ChunkPos.pack(var8, var9));
            if (var10 != null) {
               ProtoChunk var11 = var10.chunk;
               ProtoChunk var12 = new ProtoChunk(var11.getPos(), UpgradeData.EMPTY, this.fgcxDDXtAc, this.fgcxDDXtAc.palettedContainerFactory(), null);
               LevelChunkSection[] var13 = var11.getSections();

               for (int var14 = 0; var14 < var13.length; var14++) {
                  var12.getSections()[var14] = var13[var14].copy();
               }

               for (Entry var15 : var11.getHeightmaps()) {
                  var12.setHeightmap((Types)var15.getKey(), (long[])((Heightmap)var15.getValue()).getRawData().clone());
               }

               var12.setAllReferences(var11.getAllReferences());
               var12.setPersistedStatus(var11.getPersistedStatus());
               var7.put(ChunkPos.pack(var8, var9), new CJhtKGBxko.NQZbhlQrVm(var12));
            }
         }
      }

      return var7;
   }

   private Long2ObjectOpenHashMap<CJhtKGBxko.NQZbhlQrVm> muITERKtUj(int var1, int var2, int var3) {
      return this.mANrOutWJQ(var1, var2, var3, var3);
   }

   private Long2ObjectOpenHashMap<CJhtKGBxko.NQZbhlQrVm> mANrOutWJQ(int var1, int var2, int var3, int var4) {
      ChunkStep var5 = ChunkPyramid.GENERATION_PYRAMID.getStepTo(ChunkStatus.FEATURES);
      int var6 = 0;

      for (ChunkStatus var10 : fQADLmSfXL) {
         int var11 = 1 + (var10 == ChunkStatus.FEATURES ? 0 : var5.getAccumulatedRadiusOf(var10));
         var6 = Math.max(var6, var11 + ChunkPyramid.GENERATION_PYRAMID.getStepTo(var10).accumulatedDependencies().getRadius());
      }

      Long2ObjectOpenHashMap var12 = new Long2ObjectOpenHashMap();

      for (int var13 = var1 - var6; var13 < var1 + var3 + var6; var13++) {
         for (int var14 = var2 - var6; var14 < var2 + var4 + var6; var14++) {
            ProtoChunk var15 = new ProtoChunk(new ChunkPos(var13, var14), UpgradeData.EMPTY, this.fgcxDDXtAc, this.fgcxDDXtAc.palettedContainerFactory(), null);
            var12.put(ChunkPos.pack(var13, var14), new CJhtKGBxko.NQZbhlQrVm(var15));
         }
      }

      return var12;
   }

   private void mWRwPTiYnL(Long2ObjectOpenHashMap<CJhtKGBxko.NQZbhlQrVm> var1, ChunkStatus var2, int var3, int var4, int var5, StringBuilder var6) {
      this.mdoBZhMvYi(var1, var2, var3, var4, var5, var5, var6);
   }

   private void mdoBZhMvYi(Long2ObjectOpenHashMap<CJhtKGBxko.NQZbhlQrVm> var1, ChunkStatus var2, int var3, int var4, int var5, int var6, StringBuilder var7) {
      ChunkStep var8 = ChunkPyramid.GENERATION_PYRAMID.getStepTo(ChunkStatus.FEATURES);
      long var9 = System.nanoTime();
      ChunkStep var11 = ChunkPyramid.GENERATION_PYRAMID.getStepTo(var2);
      int var12 = 1 + (var2 == ChunkStatus.FEATURES ? 0 : var8.getAccumulatedRadiusOf(var2));
      int var13 = var11.blockStateWriteRadius() <= 0 ? 1 : 2 * var11.blockStateWriteRadius() + 1;
      boolean var14 = var2 == ChunkStatus.FEATURES
         || var2 == ChunkStatus.TERRAIN && this.fgcxDDXtAc.getChunkSource().getGenerator().getClass().getName().startsWith("builderb0y.bigglobe.");
      int var15 = 0;
      int var16 = 0;
      LongSet var17 = var2 == ChunkStatus.STRUCTURE_STARTS ? this.noStarts : null;

      for (int var18 = 0; var18 < var13; var18++) {
         for (int var19 = 0; var19 < var13; var19++) {
            ArrayList var20 = new ArrayList();

            for (int var21 = var3 - var12; var21 < var3 + var5 + var12; var21++) {
               for (int var22 = var4 - var12; var22 < var4 + var6 + var12; var22++) {
                  if (Math.floorMod(var21, var13) == var18 && Math.floorMod(var22, var13) == var19) {
                     CJhtKGBxko.NQZbhlQrVm var23 = (CJhtKGBxko.NQZbhlQrVm)var1.get(ChunkPos.pack(var21, var22));
                     if (!var23.chunk.getPersistedStatus().isOrAfter(var2) && this.ready(var1, var21, var22, var11)) {
                        if (var17 != null && var17.contains(ChunkPos.pack(var21, var22))) {
                           var23.chunk.setPersistedStatus(var2);
                           var16++;
                        } else {
                           var15++;
                           int var24 = var21;
                           int var25 = var22;
                           Runnable var26 = () -> {
                              StaticCache2D var6x = StaticCache2D.create(
                                 var24,
                                 var25,
                                 var11.accumulatedDependencies().getRadius(),
                                 (var1xx, var2xx) -> (GenerationChunkHolder)var1.get(ChunkPos.pack(var1xx, var2xx))
                              );

                              try {
                                 CoUFXitWzo.mXvbdNPFsq(var11, this.fauJRUEolq, var6x, var23.chunk).join();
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
               CJhtKGBxko.NQZbhlQrVm var32 = (CJhtKGBxko.NQZbhlQrVm)var1.get(ChunkPos.pack(var27, var30));
               if (var32 != null && var32.chunk.getPersistedStatus().isOrAfter(var2) && var32.chunk.getAllStarts().isEmpty()) {
                  var17.add(ChunkPos.pack(var27, var30));
               }
            }
         }
      }

      var7.append(
         String.format(
            Locale.ROOT,
            "%s %d ms (%d%s), ",
            var2.getName().replace("minecraft:", ""),
            (System.nanoTime() - var9) / 1000000L,
            var15,
            var16 > 0 ? " + " + var16 + " known empty" : ""
         )
      );
      if (var2 == ChunkStatus.TERRAIN) {
         this.fynzwDZXFt = CUjChIViAv.real(mzrSmSNcFe(var1, var3, var4, var5, var6));
         this.fXAyVOhcWN = CbZqYuqlcK.mwrDYCFgzr(mzrSmSNcFe(var1, var3, var4, var5, var6));
         if (this.fWuAsudSWJ) {
            Long2ObjectOpenHashMap var28 = new Long2ObjectOpenHashMap();
            ObjectIterator var31 = mzrSmSNcFe(var1, var3, var4, var5, var6).long2ObjectEntrySet().iterator();

            while (var31.hasNext()) {
               it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry var33 = (it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry)var31.next();
               LevelChunkSection[] var34 = ((ProtoChunk)var33.getValue()).getSections();
               LevelChunkSection[] var35 = new LevelChunkSection[var34.length];

               for (int var36 = 0; var36 < var34.length; var36++) {
                  var35[var36] = var34[var36].copy();
               }

               var28.put(var33.getLongKey(), var35);
            }

            this.fEcASgnvdc = var28;
         }

         if (this.fgcxDDXtAc.dimensionType().hasCeiling()) {
            Long2IntOpenHashMap var29 = new Long2IntOpenHashMap();
            var29.defaultReturnValue(Integer.MAX_VALUE);
            this.fXQHIKfPZw = CUjChIViAv.mZBetMWMZq(mzrSmSNcFe(var1, var3, var4, var5, var6), var29);
            this.fZYNlJLJLX = var29;
         } else {
            this.fXQHIKfPZw = this.fynzwDZXFt;
         }
      }
   }

   private static Long2ObjectOpenHashMap<ProtoChunk> mepACfySgd(Long2ObjectOpenHashMap<CJhtKGBxko.NQZbhlQrVm> var0, int var1, int var2, int var3) {
      return mzrSmSNcFe(var0, var1, var2, var3, var3);
   }

   private static Long2ObjectOpenHashMap<ProtoChunk> mzrSmSNcFe(Long2ObjectOpenHashMap<CJhtKGBxko.NQZbhlQrVm> var0, int var1, int var2, int var3, int var4) {
      Long2ObjectOpenHashMap var5 = new Long2ObjectOpenHashMap();

      for (int var6 = var1; var6 < var1 + var3; var6++) {
         for (int var7 = var2; var7 < var2 + var4; var7++) {
            var5.put(ChunkPos.pack(var6, var7), ((CJhtKGBxko.NQZbhlQrVm)var0.get(ChunkPos.pack(var6, var7))).chunk);
         }
      }

      return var5;
   }

   private boolean ready(Long2ObjectOpenHashMap<CJhtKGBxko.NQZbhlQrVm> var1, int var2, int var3, ChunkStep var4) {
      int var5 = var4.accumulatedDependencies().getRadius();

      for (int var6 = -var5; var6 <= var5; var6++) {
         for (int var7 = -var5; var7 <= var5; var7++) {
            CJhtKGBxko.NQZbhlQrVm var8 = (CJhtKGBxko.NQZbhlQrVm)var1.get(ChunkPos.pack(var2 + var6, var3 + var7));
            ChunkStatus var9 = var4.accumulatedDependencies().get(Math.max(Math.abs(var6), Math.abs(var7)));
            if (var8 == null || !var8.chunk.getPersistedStatus().isOrAfter(var9)) {
               return false;
            }
         }
      }

      return true;
   }

   static final class NQZbhlQrVm extends GenerationChunkHolder {
      final ProtoChunk chunk;

      NQZbhlQrVm(ProtoChunk var1) {
         super(var1.getPos());
         this.chunk = var1;
      }

      public @Nullable ChunkAccess getChunkIfPresentUnchecked(ChunkStatus var1) {
         return this.chunk.getPersistedStatus().isOrAfter(var1) ? this.chunk : null;
      }

      public @Nullable ChunkAccess getChunkIfPresent(ChunkStatus var1) {
         return this.getChunkIfPresentUnchecked(var1);
      }

      public ChunkAccess getLatestChunk() {
         return this.chunk;
      }

      public ChunkStatus getPersistedStatus() {
         return this.chunk.getPersistedStatus();
      }

      protected void addSaveDependency(CompletableFuture<?> var1) {
      }

      public int getTicketLevel() {
         return 0;
      }

      public int getQueueLevel() {
         return 0;
      }
   }
}
