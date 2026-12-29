package mobius.sgvulkanite.p0be83a4f;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.DataLayer;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.ProtoChunk;

public final class CUAgnBiiFg {
   private static final ThreadLocal<CUAgnBiiFg.NuUBZSRbig> fskKnVzAWW = ThreadLocal.withInitial(CUAgnBiiFg.NuUBZSRbig::new);
   private static final DataLayer fBQHKBEZek = new DataLayer(0);
   private static final DataLayer fgnVxzakyA = new DataLayer(15);
   private static final int fbjVGOEEjB = 4;

   private CUAgnBiiFg() {
   }

   public static Long2ObjectOpenHashMap<DataLayer[][]> mVauQSkAqe(
      Long2ObjectOpenHashMap<ProtoChunk> var0, int var1, int var2, int var3, int var4, Executor var5
   ) {
      ArrayList var6 = new ArrayList();

      for (byte var7 = 0; var7 < var3; var7 += 4) {
         for (byte var8 = 0; var8 < var3; var8 += 4) {
            int var9 = var1 + var7;
            int var10 = var2 + var8;
            int var11 = Math.min(4, var3 - var7);
            int var12 = Math.min(4, var3 - var8);
            boolean var13 = false;

            for (int var14 = 0; var14 < var11 && !var13; var14++) {
               for (int var15 = 0; var15 < var12 && !var13; var15++) {
                  var13 = var0.containsKey(ChunkPos.m_45589_(var9 + var14, var10 + var15));
               }
            }

            if (var13) {
               var6.add(CompletableFuture.supplyAsync(() -> {
                  Long2ObjectOpenHashMap var6x = new Long2ObjectOpenHashMap();
                  tile(var0, var9, var10, var11, var12, var4, var6x);
                  return var6x;
               }, var5));
            }
         }
      }

      Long2ObjectOpenHashMap var16 = new Long2ObjectOpenHashMap();

      for (CompletableFuture var18 : var6) {
         var16.putAll((Map)var18.join());
      }

      return var16;
   }

   private static void tile(
      Long2ObjectOpenHashMap<ProtoChunk> var0, int var1, int var2, int var3, int var4, int var5, Long2ObjectOpenHashMap<DataLayer[][]> var6
   ) {
      int var7 = var3 + 2;
      int var8 = var4 + 2;
      int var9 = var7 * 16;
      int var10 = var8 * 16;
      int var11 = var5 * 16;
      LevelChunkSection[][] var12 = new LevelChunkSection[var7 * var8][];

      for (int var13 = 0; var13 < var12.length; var13++) {
         ProtoChunk var14 = (ProtoChunk)var0.get(ChunkPos.m_45589_(var1 - 1 + var13 % var7, var2 - 1 + var13 / var7));
         var12[var13] = var14 == null ? null : var14.m_7103_();
      }

      int var38 = 0;

      for (LevelChunkSection[] var17 : var12) {
         if (var17 != null) {
            for (int var18 = var17.length - 1; var18 >= 0; var18--) {
               if (!var17[var18].m_188008_()) {
                  var38 = Math.max(var38, var18 * 16 + 16);
                  break;
               }
            }
         }
      }

      int var40 = Math.max(1, var38);
      int var41 = var9 * var10 * var40;
      CUAgnBiiFg.NuUBZSRbig var42 = fskKnVzAWW.get();
      if (var42.blocks.length < var41) {
         var42.blocks = new byte[var41];
         var42.fTUthpuGHg = new byte[var41];
         var42.fWHaVCtQlR = new byte[var41];
      }

      byte[] var43 = var42.blocks;
      byte[] var44 = var42.fTUthpuGHg;
      byte[] var19 = var42.fWHaVCtQlR;
      Arrays.fill(var43, 0, var41, (byte)0);
      Arrays.fill(var44, 0, var41, (byte)0);
      Arrays.fill(var19, 0, var41, (byte)0);
      IntArrayList var20 = var42.fxdqpblwOb;
      IntArrayList var21 = var42.blockQueue;
      var20.clear();
      var21.clear();

      for (int var22 = 0; var22 < var12.length; var22++) {
         LevelChunkSection[] var23 = var12[var22];
         int var24 = var22 % var7 * 16;
         int var25 = var22 / var7 * 16;

         for (int var26 = 0; var26 < 16; var26++) {
            for (int var27 = 0; var27 < 16; var27++) {
               byte var28 = 15;

               for (int var29 = var38 - 1; var29 >= 0; var29--) {
                  int var30 = (var29 * var10 + var25 + var27) * var9 + var24 + var26;
                  if (var23 == null) {
                     var44[var30] = 15;
                  } else {
                     LevelChunkSection var31 = var23[var29 >> 4];
                     if (var31.m_188008_()) {
                        if (var28 > 0) {
                           var44[var30] = (byte)var28;
                           if (var28 > 1) {
                              var20.add(var30);
                           }
                        }
                     } else {
                        BlockState var32 = var31.m_62982_(var26, var29 & 15, var27);
                        int var33 = var32.m_60739_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_);
                        var43[var30] = (byte)var33;
                        int var34 = var32.m_60791_();
                        if (var34 > 0) {
                           var19[var30] = (byte)var34;
                           var21.add(var30);
                        }

                        if (var28 > 0) {
                           var28 = (byte)(var33 == 0 && var28 == 15 ? 15 : Math.max(0, var28 - Math.max(1, var33)));
                           var44[var30] = (byte)var28;
                           if (var28 > 1) {
                              var20.add(var30);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      meSYyZwlwS(var20, var44, var43, var9, var10, var40);
      meSYyZwlwS(var21, var19, var43, var9, var10, var40);

      for (int var45 = 0; var45 < var3; var45++) {
         for (int var46 = 0; var46 < var4; var46++) {
            DataLayer[] var47 = new DataLayer[var5];
            DataLayer[] var48 = new DataLayer[var5];

            for (int var49 = 0; var49 < var5; var49++) {
               if (var49 * 16 < var38) {
                  byte var50 = -1;
                  boolean var51 = true;
                  boolean var52 = true;

                  for (int var53 = 0; var53 < 16 && (var51 || var52); var53++) {
                     int var55 = var49 * 16 + var53;

                     for (int var57 = 0; var57 < 16; var57++) {
                        for (int var59 = 0; var59 < 16; var59++) {
                           byte var61 = 15;
                           byte var35 = 0;
                           if (var55 < var38) {
                              int var36 = (var55 * var10 + (var46 + 1) * 16 + var57) * var9 + (var45 + 1) * 16 + var59;
                              var61 = var44[var36];
                              var35 = var19[var36];
                           }

                           if (var50 < 0) {
                              var50 = var61;
                           }

                           var51 &= var61 == var50;
                           var52 &= var35 == 0;
                        }
                     }
                  }

                  DataLayer var54 = var51 ? (var50 == 0 ? fBQHKBEZek : (var50 == 15 ? fgnVxzakyA : null)) : null;
                  DataLayer var56 = var52 ? null : new DataLayer();
                  boolean var58 = var54 == null;
                  if (var58) {
                     var54 = new DataLayer();
                  }

                  for (int var60 = 0; var60 < 16 && (var58 || var56 != null); var60++) {
                     int var62 = var49 * 16 + var60;

                     for (int var63 = 0; var63 < 16; var63++) {
                        for (int var64 = 0; var64 < 16; var64++) {
                           if (var62 >= var38) {
                              if (var58) {
                                 var54.m_62564_(var64, var60, var63, 15);
                              }
                           } else {
                              int var37 = (var62 * var10 + (var46 + 1) * 16 + var63) * var9 + (var45 + 1) * 16 + var64;
                              if (var58) {
                                 var54.m_62564_(var64, var60, var63, var44[var37]);
                              }

                              if (var56 != null) {
                                 var56.m_62564_(var64, var60, var63, var19[var37]);
                              }
                           }
                        }
                     }
                  }

                  var47[var49] = var54;
                  var48[var49] = var56;
               }
            }

            var6.put(ChunkPos.m_45589_(var1 + var45, var2 + var46), new DataLayer[][]{var47, var48});
         }
      }
   }

   private static void meSYyZwlwS(IntArrayList var0, byte[] var1, byte[] var2, int var3, int var4, int var5) {
      int var6 = var3 * var4;

      for (int var7 = 0; var7 < var0.size(); var7++) {
         int var8 = var0.getInt(var7);
         byte var9 = var1[var8];
         int var10 = var8 % var3;
         int var11 = var8 / var3 % var4;
         int var12 = var8 / var6;
         if (var10 > 0) {
            mNYHsxcmOi(var0, var1, var2, var8 - 1, var9);
         }

         if (var10 < var3 - 1) {
            mNYHsxcmOi(var0, var1, var2, var8 + 1, var9);
         }

         if (var11 > 0) {
            mNYHsxcmOi(var0, var1, var2, var8 - var3, var9);
         }

         if (var11 < var4 - 1) {
            mNYHsxcmOi(var0, var1, var2, var8 + var3, var9);
         }

         if (var12 > 0) {
            mNYHsxcmOi(var0, var1, var2, var8 - var6, var9);
         }

         if (var12 < var5 - 1) {
            mNYHsxcmOi(var0, var1, var2, var8 + var6, var9);
         }
      }
   }

   private static void mNYHsxcmOi(IntArrayList var0, byte[] var1, byte[] var2, int var3, int var4) {
      int var5 = var4 - Math.max(1, var2[var3]);
      if (var5 > var1[var3]) {
         var1[var3] = (byte)var5;
         if (var5 > 1) {
            var0.add(var3);
         }
      }
   }

   private static final class NuUBZSRbig {
      byte[] blocks = new byte[0];
      byte[] fTUthpuGHg = new byte[0];
      byte[] fWHaVCtQlR = new byte[0];
      final IntArrayList fxdqpblwOb = new IntArrayList();
      final IntArrayList blockQueue = new IntArrayList();
   }
}
