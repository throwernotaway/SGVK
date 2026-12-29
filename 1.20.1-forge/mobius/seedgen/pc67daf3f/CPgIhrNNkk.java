package mobius.seedgen.pc67daf3f;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.LongAdder;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;

final class CPgIhrNNkk {
   static final int FLOOR = 0;
   static final int CEILING = 1;
   private static final int fdmeoIbxDm = 8;
   private static final int fqlNnyOYPk = 16;
   private static final int fWNNFRixAV = 16;
   private static final int fwemdFRzDn = 12;
   private static final int ffrzGYqijw = 4;
   static final CPgIhrNNkk NONE = new CPgIhrNNkk(new CPgIhrNNkk.Feature[0], "nothing learned");
   final CPgIhrNNkk.Feature[] features;
   final String summary;
   boolean covered;
   static final boolean ANCHOR_BLOCKS = !"false".equals(System.getProperty("seedgen.anchorblocks"));
   private static final ThreadLocal<CPgIhrNNkk.Instances> fNhgOuLjWm = ThreadLocal.withInitial(CPgIhrNNkk.Instances::new);
   private static final long[] fUyJiaKdwD = new long[0];
   private static final ThreadLocal<int[][]> fsBvaLqpLd = ThreadLocal.withInitial(() -> new int[][]{new int[64], new int[64]});
   private static final ThreadLocal<Block[][]> fPLaLJlUwe = ThreadLocal.withInitial(() -> new Block[][]{new Block[64], new Block[64]});

   long[] blocksHeld() {
      long[] var1 = new long[this.features.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         for (CPgIhrNNkk.Piece var6 : this.features[var2].pieces) {
            ObjectIterator var7 = var6.turns()[0].values().iterator();

            while (var7.hasNext()) {
               CPgIhrNNkk.Column var8 = (CPgIhrNNkk.Column)var7.next();

               for (boolean var12 : var8.seen()) {
                  var1[var2] += var12 ? 1L : 0L;
               }
            }
         }
      }

      return var1;
   }

   CPgIhrNNkk scaled(double[] var1, String var2) {
      CPgIhrNNkk.Feature[] var3 = new CPgIhrNNkk.Feature[this.features.length];

      for (int var4 = 0; var4 < var3.length; var4++) {
         CPgIhrNNkk.Feature var5 = this.features[var4];
         double var6 = var5.single ? Math.min(1.0, var5.density * var1[var4]) : var5.density * var1[var4];
         var3[var4] = new CPgIhrNNkk.Feature(var5.name, var5.kind, var5.pieces, var6, var5.single, var5.reach, var5.salt);
      }

      CPgIhrNNkk var8 = new CPgIhrNNkk(var3, var2);
      var8.covered = this.covered;
      return var8;
   }

   private CPgIhrNNkk(CPgIhrNNkk.Feature[] var1, String var2) {
      this.features = var1;
      this.summary = var2;
   }

   boolean isEmpty() {
      return this.features.length == 0;
   }

   String stats() {
      StringBuilder var1 = new StringBuilder();

      for (CPgIhrNNkk.Feature var5 : this.features) {
         var1.append(
            String.format(
               Locale.ROOT,
               " %s %s %d %.3f%s put %d;",
               var5.name,
               var5.kind == 0 ? "floor" : "ceiling",
               var5.pieces.length,
               var5.density,
               var5.single ? " single" : " r" + var5.reach,
               var5.put.sum()
            )
         );
      }

      return var1.toString();
   }

   private static int mtBPBdTEAE(int var0, int var1) {
      return var0 + 128 | var1 + 128 << 8;
   }

   static boolean solid(BlockState var0) {
      return var0 != null && !var0.m_60795_() && var0.m_60819_().m_76178_();
   }

   static List<Object[]> piecesOf(List<BlockPos> var0, List<BlockState> var1, CPgIhrNNkk.GroundAt var2, int var3, int var4) {
      return piecesOf(var0, var1, var2, var3, var4, false);
   }

   static List<Object[]> piecesOf(List<BlockPos> var0, List<BlockState> var1, CPgIhrNNkk.GroundAt var2, int var3, int var4, boolean var5) {
      Long2ObjectOpenHashMap var6 = new Long2ObjectOpenHashMap();

      for (int var7 = 0; var7 < var0.size(); var7++) {
         BlockPos var8 = (BlockPos)var0.get(var7);
         BlockState var9 = (BlockState)var1.get(var7);
         if (var8.m_123342_() >= var3 && var8.m_123342_() < var4 && var9 != null) {
            BlockState var10 = var2.at(var8.m_123341_(), var8.m_123342_(), var8.m_123343_());
            if (var9.m_60795_() ? var10 != null && !var10.m_60795_() : var9 != var10) {
               var6.put(var8.m_121878_(), var9);
            }
         }
      }

      ArrayList var24 = new ArrayList();
      LongOpenHashSet var25 = new LongOpenHashSet();
      LongArrayList var26 = new LongArrayList();
      LongIterator var27 = var6.keySet().iterator();

      while (var27.hasNext()) {
         long var11 = (Long)var27.next();
         if (var25.add(var11)) {
            ArrayList var13 = new ArrayList();
            var26.clear();
            var26.add(var11);

            while (!var26.isEmpty()) {
               long var14 = var26.removeLong(var26.size() - 1);
               var13.add(var14);
               int var16 = BlockPos.m_121983_(var14);
               int var17 = BlockPos.m_122008_(var14);
               int var18 = BlockPos.m_122015_(var14);

               for (int var19 = -1; var19 <= 1; var19++) {
                  for (int var20 = -1; var20 <= 1; var20++) {
                     for (int var21 = -1; var21 <= 1; var21++) {
                        long var22 = BlockPos.m_121882_(var16 + var19, var17 + var20, var18 + var21);
                        if (var6.containsKey(var22) && var25.add(var22)) {
                           var26.add(var22);
                        }
                     }
                  }
               }
            }

            int var28 = Integer.MAX_VALUE;
            int var15 = Integer.MIN_VALUE;
            int var29 = Integer.MAX_VALUE;
            int var30 = Integer.MIN_VALUE;

            for (long var34 : var13) {
               var28 = Math.min(var28, BlockPos.m_121983_(var34));
               var15 = Math.max(var15, BlockPos.m_121983_(var34));
               var29 = Math.min(var29, BlockPos.m_122015_(var34));
               var30 = Math.max(var30, BlockPos.m_122015_(var34));
            }

            if (var15 - var28 <= 24 && var30 - var29 <= 24) {
               Object[] var33 = mWmerOgNhP(var13, var6, var2, var3, var4, var5);
               if (var33 != null) {
                  var24.add(var33);
               }
            } else {
               Long2ObjectOpenHashMap var32 = new Long2ObjectOpenHashMap();

               for (long var37 : var13) {
                  long var40 = (long)Math.floorDiv(BlockPos.m_121983_(var37), 8) << 32 | Math.floorDiv(BlockPos.m_122015_(var37), 8) & 4294967295L;
                  ((List)var32.computeIfAbsent(var40, var0x -> new ArrayList())).add(var37);
               }

               ObjectIterator var36 = var32.values().iterator();

               while (var36.hasNext()) {
                  List var38 = (List)var36.next();
                  Object[] var39 = mWmerOgNhP(var38, var6, var2, var3, var4, var5);
                  if (var39 != null) {
                     var24.add(var39);
                  }
               }
            }
         }
      }

      return var24;
   }

   private static Object[] mWmerOgNhP(List<Long> var0, Long2ObjectOpenHashMap<BlockState> var1, CPgIhrNNkk.GroundAt var2, int var3, int var4, boolean var5) {
      int var6 = Integer.MAX_VALUE;
      int var7 = Integer.MIN_VALUE;
      int var8 = Integer.MAX_VALUE;
      int var9 = Integer.MIN_VALUE;

      for (long var11 : var0) {
         var6 = Math.min(var6, BlockPos.m_121983_(var11));
         var7 = Math.max(var7, BlockPos.m_121983_(var11));
         var8 = Math.min(var8, BlockPos.m_122015_(var11));
         var9 = Math.max(var9, BlockPos.m_122015_(var11));
      }

      double var44 = (var6 + var7) / 2.0;
      double var12 = (var8 + var9) / 2.0;
      Int2ObjectOpenHashMap var14 = new Int2ObjectOpenHashMap();

      for (long var16 : var0) {
         int[] var18 = (int[])var14.computeIfAbsent(
            mtBPBdTEAE(BlockPos.m_121983_(var16) - var6, BlockPos.m_122015_(var16) - var8), var0x -> new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE}
         );
         var18[0] = Math.min(var18[0], BlockPos.m_122008_(var16));
         var18[1] = Math.max(var18[1], BlockPos.m_122008_(var16));
      }

      int[] var45 = null;
      int[] var46 = null;
      double var17 = Double.MAX_VALUE;
      double var19 = Double.MAX_VALUE;
      ObjectIterator var21 = var14.int2ObjectEntrySet().iterator();

      while (var21.hasNext()) {
         Entry var22 = (Entry)var21.next();
         int var23 = var6 + (var22.getIntKey() & 0xFF) - 128;
         int var24 = var8 + (var22.getIntKey() >> 8) - 128;
         int var25 = ((int[])var22.getValue())[0];
         int var26 = ((int[])var22.getValue())[1];
         int var27 = Integer.MIN_VALUE;
         int var28 = Integer.MAX_VALUE;
         int var29 = Integer.MIN_VALUE;
         int var30 = Integer.MAX_VALUE;
         int var31 = Integer.MAX_VALUE;
         if (var5) {
            var31 = var3;

            for (int var32 = var4 - 1; var32 >= var3; var32--) {
               if (solid(var2.at(var23, var32, var24))) {
                  var31 = var32;
                  break;
               }
            }
         }

         BlockState var60 = var2.at(var23, var3, var24);

         for (int var33 = var3 + 1; var33 < var4; var33++) {
            BlockState var34 = var2.at(var23, var33, var24);
            if (solid(var60) && var34 == null && var33 - 1 < var31 && Math.abs(var25 - var33) < var28) {
               var27 = var33 - 1;
               var28 = Math.abs(var25 - var33);
            }

            if (var60 == null && solid(var34) && Math.abs(var26 - (var33 - 1)) < var30) {
               var29 = var33;
               var30 = Math.abs(var26 - (var33 - 1));
            }

            var60 = var34;
         }

         double var63 = (var23 - var44) * (var23 - var44) + (var24 - var12) * (var24 - var12);
         if (var28 <= 4 && var28 * 1000.0 + var63 < var17) {
            var17 = var28 * 1000.0 + var63;
            var45 = new int[]{var23, var24, var27};
         }

         if (var30 <= 4 && var30 * 1000.0 + var63 < var19) {
            var19 = var30 * 1000.0 + var63;
            var46 = new int[]{var23, var24, var29};
         }
      }

      int[] var47 = var45 != null ? var45 : var46;
      if (var47 == null) {
         return null;
      }

      int var48 = var45 != null ? 0 : 1;
      int var49 = var47[0];
      int var50 = var47[1];
      int var51 = var47[2];
      Int2ObjectOpenHashMap[] var52 = new Int2ObjectOpenHashMap[4];

      for (int var53 = 0; var53 < 4; var53++) {
         Rotation var55 = Rotation.values()[var53];
         Int2ObjectOpenHashMap var56 = new Int2ObjectOpenHashMap();
         Int2ObjectOpenHashMap var57 = new Int2ObjectOpenHashMap();

         for (long var61 : var0) {
            int var65 = BlockPos.m_121983_(var61) - var49;
            int var35 = BlockPos.m_122015_(var61) - var50;
            int var36;
            int var37;
            switch (var53) {
               case 1:
                  var36 = -var35;
                  var37 = var65;
                  break;
               case 2:
                  var36 = -var65;
                  var37 = -var35;
                  break;
               case 3:
                  var36 = var35;
                  var37 = -var65;
                  break;
               default:
                  var36 = var65;
                  var37 = var35;
            }

            int var38 = BlockPos.m_122008_(var61);
            boolean var39 = solid(var2.at(BlockPos.m_121983_(var61), var38, BlockPos.m_122015_(var61)));
            int var40 = mtBPBdTEAE(var36, var37);
            int var41 = BlockPos.m_121983_(var61);
            int var42 = BlockPos.m_122015_(var61);
            boolean var43 = var2.at(var41, var38 + 1, var42) == null && !var1.containsKey(BlockPos.m_121882_(var41, var38 + 1, var42))
               || var2.at(var41, var38 - 1, var42) == null && !var1.containsKey(BlockPos.m_121882_(var41, var38 - 1, var42));
            ((List)var56.computeIfAbsent(var40, var0x -> new ArrayList())).add(new int[]{var38 - var51, var39 ? 1 : 0, var43 ? 1 : 0});
            ((List)var57.computeIfAbsent(var40, var0x -> new ArrayList()))
               .add(var53 == 0 ? (BlockState)var1.get(var61) : ((BlockState)var1.get(var61)).m_60717_(var55));
         }

         Int2ObjectOpenHashMap var59 = new Int2ObjectOpenHashMap();
         IntIterator var62 = var56.keySet().iterator();

         while (var62.hasNext()) {
            int var64 = (Integer)var62.next();
            List var66 = (List)var56.get(var64);
            List var67 = (List)var57.get(var64);
            int[] var68 = new int[var66.size()];
            boolean[] var69 = new boolean[var66.size()];
            boolean[] var70 = new boolean[var66.size()];
            BlockState[] var71 = new BlockState[var66.size()];

            for (int var72 = 0; var72 < var68.length; var72++) {
               var68[var72] = ((int[])var66.get(var72))[0];
               var69[var72] = ((int[])var66.get(var72))[1] != 0;
               var70[var72] = ((int[])var66.get(var72))[2] != 0;
               var71[var72] = (BlockState)var67.get(var72);
            }

            var59.put(var64, new CPgIhrNNkk.Column(var68, var71, var69, var70));
         }

         var52[var53] = var59;
      }

      BlockState var54 = var2.at(var49, var51, var50);
      return new Object[]{
         var48,
         new CPgIhrNNkk.Piece(var52, var54 == null ? null : var54.m_60734_()),
         Math.max(Math.max(var49 - var6, var7 - var49), Math.max(var50 - var8, var9 - var50))
      };
   }

   static CPgIhrNNkk of(List<String> var0, List<List<Object[]>> var1, long var2, long var4, long var6, String var8) {
      return of(var0, var1, var2, var4, null, var6, var8);
   }

   static CPgIhrNNkk of(List<String> var0, List<List<Object[]>> var1, long var2, long var4, Map<Block, long[]> var6, long var7, String var9) {
      ArrayList var10 = new ArrayList();

      for (int var11 = 0; var11 < var0.size(); var11++) {
         for (int var12 = 0; var12 <= 1; var12++) {
            ArrayList var13 = new ArrayList();
            boolean var14 = true;
            int var15 = 0;

            for (Object[] var17 : (List)var1.get(var11)) {
               if ((Integer)var17[0] == var12) {
                  CPgIhrNNkk.Piece var18 = (CPgIhrNNkk.Piece)var17[1];
                  var13.add(var18);
                  var14 &= var18.turns()[0].size() == 1 && var18.turns()[0].containsKey(mtBPBdTEAE(0, 0));
                  var15 = Math.max(var15, (Integer)var17[2]);
               }
            }

            long var24 = var12 == 0 ? var2 : var4;
            if (ANCHOR_BLOCKS && var6 != null && !var13.isEmpty()) {
               HashSet var25 = new HashSet();
               long var19 = 0L;

               for (CPgIhrNNkk.Piece var22 : var13) {
                  if (var22.anchor() == null) {
                     var25 = null;
                     break;
                  }

                  if (var25.add(var22.anchor())) {
                     long[] var23 = (long[])var6.get(var22.anchor());
                     var19 += var23 == null ? 0L : var23[var12];
                  }
               }

               if (var25 != null && var19 > 0L) {
                  var24 = var19;
               }
            }

            if (!var13.isEmpty() && var24 > 0L) {
               double var26 = (double)var13.size() / var24 * var13.size() / (var13.size() + 1.0);
               double var20 = var14 ? Math.min(1.0, var26) : var26 * 8.0 * 8.0 * 16.0 / 31.0;
               var10.add(
                  new CPgIhrNNkk.Feature(
                     (String)var0.get(var11), var12, var13.toArray(CPgIhrNNkk.Piece[]::new), var20, var14, var15, salt(var7, (String)var0.get(var11), var12)
                  )
               );
            }
         }
      }

      return new CPgIhrNNkk(var10.toArray(CPgIhrNNkk.Feature[]::new), var9);
   }

   static long salt(long var0, String var2, int var3) {
      return var0 ^ var2.hashCode() * -7046029254386353131L ^ var3 * -4417276706812531889L;
   }

   static CPgIhrNNkk of(CPgIhrNNkk.Feature[] var0, String var1) {
      return new CPgIhrNNkk(var0, var1);
   }

   static CPgIhrNNkk.Piece turned(Int2ObjectOpenHashMap<CPgIhrNNkk.Column> var0) {
      return turned(var0, null);
   }

   static CPgIhrNNkk.Piece turned(Int2ObjectOpenHashMap<CPgIhrNNkk.Column> var0, Block var1) {
      Int2ObjectOpenHashMap[] var2 = new Int2ObjectOpenHashMap[4];
      var2[0] = var0;

      for (int var3 = 1; var3 < 4; var3++) {
         Rotation var4 = Rotation.values()[var3];
         Int2ObjectOpenHashMap var5 = new Int2ObjectOpenHashMap();
         ObjectIterator var6 = var0.int2ObjectEntrySet().iterator();

         while (var6.hasNext()) {
            Entry var7 = (Entry)var6.next();
            int var8 = (var7.getIntKey() & 0xFF) - 128;
            int var9 = (var7.getIntKey() >> 8) - 128;
            int var10 = var3 == 1 ? -var9 : (var3 == 2 ? -var8 : var9);
            int var11 = var3 == 1 ? var8 : (var3 == 2 ? -var9 : -var8);
            CPgIhrNNkk.Column var12 = (CPgIhrNNkk.Column)var7.getValue();
            BlockState[] var13 = new BlockState[var12.states().length];

            for (int var14 = 0; var14 < var13.length; var14++) {
               var13[var14] = var12.states()[var14].m_60717_(var4);
            }

            var5.put(mtBPBdTEAE(var10, var11), new CPgIhrNNkk.Column(var12.dy(), var13, var12.intoRock(), var12.seen()));
         }

         var2[var3] = var5;
      }

      return new CPgIhrNNkk.Piece(var2, var1);
   }

   private static long mylmkPSjgB(long var0) {
      var0 ^= var0 >>> 33;
      var0 *= -49064778989728563L;
      var0 ^= var0 >>> 33;
      var0 *= -4265267296055464877L;
      return var0 ^ var0 >>> 33;
   }

   private static long hash(long var0, int var2, int var3, int var4, int var5) {
      long var6 = var0;
      var6 = mylmkPSjgB(var6 ^ var2 * -7046029254386353131L);
      var6 = mylmkPSjgB(var6 ^ var3 * -4417276706812531889L);
      var6 = mylmkPSjgB(var6 ^ var4 * 1609587929392839161L);
      return mylmkPSjgB(var6 ^ var5 * 2870177450012600261L);
   }

   private static double unit(long var0) {
      return (var0 >>> 11) * 1.110223E-16F;
   }

   void decorate(BlockState[] var1, int var2, int var3) {
      this.decorate(var1, var2, var3, null);
   }

   void decorate(BlockState[] var1, int var2, int var3, long[] var4) {
      this.decorate(var1, var2, var3, var4, 0, var1.length - 1, 1.0, false);
   }

   void decorate(BlockState[] var1, int var2, int var3, long[] var4, int var5, int var6) {
      this.decorate(var1, var2, var3, var4, var5, var6, 1.0, false);
   }

   void decorateLights(BlockState[] var1, int var2, int var3, int var4) {
      this.decorate(var1, var2, var3, null, 0, var1.length - 1, var4, true);
   }

   private void decorate(BlockState[] var1, int var2, int var3, long[] var4, int var5, int var6, double var7, boolean var9) {
      if (this.features.length != 0) {
         int var10 = var1.length;
         if (this.covered) {
            var10 = 0;

            for (int var11 = var1.length - 1; var11 >= 0; var11--) {
               if (solid(var1[var11])) {
                  var10 = var11;
                  break;
               }
            }
         }

         int[][] var50 = fsBvaLqpLd.get();
         Block[][] var12 = fPLaLJlUwe.get();
         int[] var13 = new int[2];

         for (int var14 = Math.max(0, var5); var14 <= Math.min(var1.length - 1, var6); var14++) {
            if (solid(var1[var14])) {
               if (var14 + 1 < var1.length && var1[var14 + 1] == null && var14 < var10 && var13[0] < 64) {
                  var12[0][var13[0]] = var1[var14].m_60734_();
                  var50[0][var13[0]++] = var14;
               }

               if (var14 > 0 && var1[var14 - 1] == null && var13[1] < 64) {
                  var12[1][var13[1]] = var1[var14].m_60734_();
                  var50[1][var13[1]++] = var14;
               }
            }
         }

         for (int var51 = 0; var51 < this.features.length; var51++) {
            CPgIhrNNkk.Feature var15 = this.features[var51];
            int[] var16 = var50[var15.kind];
            int var17 = var13[var15.kind];
            if (var17 != 0 && (!var9 || var15.gives())) {
               double var18 = var9 ? Math.pow((var15.side() + var7 - 1.0) / var15.side(), 2.0) : 1.0;
               double var20 = var15.single ? Math.min(1.0, var15.density * var18) : var15.density * var18;
               if (var15.single) {
                  for (int var52 = 0; var52 < var17; var52++) {
                     long var53 = hash(var15.salt, var2, var16[var52], var3, 0);
                     if (unit(var53) < var20) {
                        CPgIhrNNkk.Piece var54 = var15.pieces[(int)(unit(mylmkPSjgB(var53)) * var15.pieces.length)];
                        if (!ANCHOR_BLOCKS || var54.anchor() == null || var54.anchor() == var12[var15.kind][var52]) {
                           count(
                              var15,
                              var51,
                              var4,
                              mkrdSbzTDZ(var1, var16[var52], (CPgIhrNNkk.Column)var54.turns()[(int)(mylmkPSjgB(var53 + 1L) >>> 62)].get(mtBPBdTEAE(0, 0)))
                           );
                        }
                     }
                  }
               } else {
                  int var22 = var16[0];
                  int var23 = var16[var17 - 1];
                  int var24 = Math.floorDiv(var22 - 16 - 16, 16);
                  int var25 = Math.floorDiv(var23 + 16, 16);
                  long var26 = var25 - var24 < 64 ? 0L : -1L;
                  if (var26 == 0L) {
                     for (int var28 = 0; var28 < var17; var28++) {
                        int var29 = Math.max(var24, Math.floorDiv(var16[var28] - 16 - 16 + 1, 16));
                        int var30 = Math.min(var25, Math.floorDiv(var16[var28] + 16, 16));

                        for (int var31 = var29; var31 <= var30; var31++) {
                           var26 |= 1L << var31 - var24;
                        }
                     }
                  }

                  int var55 = (int)var20;
                  double var56 = var20 - var55;

                  for (int var57 = Math.floorDiv(var2 - var15.reach, 8); var57 <= Math.floorDiv(var2 + var15.reach, 8); var57++) {
                     for (int var32 = Math.floorDiv(var3 - var15.reach, 8); var32 <= Math.floorDiv(var3 + var15.reach, 8); var32++) {
                        for (int var33 = var24; var33 <= var25; var33++) {
                           if ((var26 & 1L << var33 - var24) != 0L) {
                              long[] var34 = fNhgOuLjWm.get().of(var15, var20, var55, var56, var57, var32, var33);

                              for (int var35 = 0; var35 < var34.length; var35++) {
                                 long var36 = var34[var35];
                                 int var38 = var57 * 8 + (int)(var36 & 7L);
                                 int var39 = var32 * 8 + (int)(var36 >>> 3 & 7L);
                                 int var40 = var2 - var38;
                                 int var41 = var3 - var39;
                                 if (Math.abs(var40) <= var15.reach && Math.abs(var41) <= var15.reach) {
                                    int var42 = var33 * 16 + (int)(var36 >>> 8 & 15L);
                                    int var43 = Integer.MIN_VALUE;
                                    int var44 = 16;
                                    int var45 = -1;

                                    for (int var46 = 0; var46 < var17; var46++) {
                                       int var47 = Math.abs(var16[var46] - var42);
                                       if (var47 < var44) {
                                          var44 = var47;
                                          var43 = var16[var46];
                                          var45 = var46;
                                       }
                                    }

                                    if (var43 != Integer.MIN_VALUE) {
                                       long var58 = mylmkPSjgB(var36);
                                       CPgIhrNNkk.Piece var48 = var15.pieces[(int)(unit(var58) * var15.pieces.length)];
                                       if (!ANCHOR_BLOCKS || var48.anchor() == null || var48.anchor() == var12[var15.kind][var45]) {
                                          CPgIhrNNkk.Column var49 = (CPgIhrNNkk.Column)var48.turns()[(int)(var36 >>> 6 & 3L)].get(mtBPBdTEAE(var40, var41));
                                          if (var49 != null) {
                                             count(var15, var51, var4, mkrdSbzTDZ(var1, var43, var49));
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void count(CPgIhrNNkk.Feature var0, int var1, long[] var2, int var3) {
      if (var2 != null) {
         var2[var1] += var3;
      } else {
         var0.put.add(var3);
      }
   }

   private static int mkrdSbzTDZ(BlockState[] var0, int var1, CPgIhrNNkk.Column var2) {
      if (var2 == null) {
         return 0;
      }

      int var3 = 0;
      boolean var4 = false;

      for (int var5 = 0; var5 < var2.dy().length; var5++) {
         int var6 = var1 + var2.dy()[var5];
         if (var6 >= 0 && var6 < var0.length && (var2.intoRock()[var5] ? solid(var0[var6]) : var0[var6] == null)) {
            BlockState var7 = var2.states()[var5];
            var0[var6] = var7.m_60795_() ? null : var7;
            var4 = true;
         }
      }

      for (int var8 = 0; var4 && var8 < var2.dy().length; var8++) {
         int var9 = var1 + var2.dy()[var8];
         if (var9 >= 0
            && var9 < var0.length
            && var0[var9] == var2.states()[var8]
            && var0[var9] != null
            && (var9 + 1 < var0.length && var0[var9 + 1] == null || var9 > 0 && var0[var9 - 1] == null)) {
            var3++;
         }
      }

      return var3;
   }

   record Column(int[] dy, BlockState[] states, boolean[] intoRock, boolean[] seen) {
   }

   static final class Feature {
      final String name;
      final int kind;
      final CPgIhrNNkk.Piece[] pieces;
      final double density;
      final boolean single;
      final int reach;
      final long salt;
      final LongAdder put = new LongAdder();
      private Boolean gives;
      private double side;

      double side() {
         if (this.side == 0.0) {
            double var1 = 0.0;

            for (CPgIhrNNkk.Piece var6 : this.pieces) {
               var1 += var6.turns()[0].size();
            }

            this.side = Math.max(1.0, Math.sqrt(var1 / Math.max(1, this.pieces.length)));
         }

         return this.side;
      }

      boolean gives() {
         if (this.gives == null) {
            boolean var1 = false;

            for (CPgIhrNNkk.Piece var5 : this.pieces) {
               ObjectIterator var6 = var5.turns()[0].values().iterator();

               while (var6.hasNext()) {
                  CPgIhrNNkk.Column var7 = (CPgIhrNNkk.Column)var6.next();

                  for (BlockState var11 : var7.states()) {
                     var1 |= var11.m_60791_() > 1;
                  }
               }
            }

            this.gives = var1;
         }

         return this.gives;
      }

      Feature(String var1, int var2, CPgIhrNNkk.Piece[] var3, double var4, boolean var6, int var7, long var8) {
         this.name = var1;
         this.kind = var2;
         this.pieces = var3;
         this.density = var4;
         this.single = var6;
         this.reach = var7;
         this.salt = var8;
      }
   }

   interface GroundAt {
      BlockState at(int var1, int var2, int var3);
   }

   private static final class Instances {
      private static final int fDeAeWYNhg = 16384;
      private final CPgIhrNNkk.Feature[] features = new CPgIhrNNkk.Feature[16384];
      private final double[] densities = new double[16384];
      private final int[] cxs = new int[16384];
      private final int[] czs = new int[16384];
      private final int[] bands = new int[16384];
      private final long[][] values = new long[16384][];

      long[] of(CPgIhrNNkk.Feature var1, double var2, int var4, double var5, int var7, int var8, int var9) {
         int var10 = (int)(
            CPgIhrNNkk.mylmkPSjgB(var1.salt ^ var7 * -7046029254386353131L ^ var8 * -4417276706812531889L ^ var9 * 1609587929392839161L) & 16383L
         );
         if (this.features[var10] == var1 && this.densities[var10] == var2 && this.cxs[var10] == var7 && this.czs[var10] == var8 && this.bands[var10] == var9) {
            return this.values[var10];
         }

         int var11 = var4 + (CPgIhrNNkk.unit(CPgIhrNNkk.hash(var1.salt, var7, var8, var9, -1)) < var5 ? 1 : 0);
         long[] var12 = var11 == 0 ? CPgIhrNNkk.fUyJiaKdwD : new long[var11];

         for (int var13 = 0; var13 < var11; var13++) {
            var12[var13] = CPgIhrNNkk.hash(var1.salt, var7, var8, var9, var13);
         }

         this.features[var10] = var1;
         this.densities[var10] = var2;
         this.cxs[var10] = var7;
         this.czs[var10] = var8;
         this.bands[var10] = var9;
         this.values[var10] = var12;
         return var12;
      }
   }

   record Piece(Int2ObjectOpenHashMap<CPgIhrNNkk.Column>[] turns, Block anchor) {
   }
}
