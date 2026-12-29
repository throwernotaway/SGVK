package mobius.sgvulkanite.pf1225590;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import mobius.sgvulkanite.p9b923859.CmsamUmyQE;
import mobius.sgvulkanite.p9b923859.CuwVFBfMMU;
import mobius.sgvulkanite.p9b923859.CvxQqsAFwj;
import mobius.sgvulkanite.p9defe60e.ChVQZCTouP;
import mobius.sgvulkanite.pc9507663.CNFwdzIlkO;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.chunk.ProtoChunk;

public final class CUjChIViAv {
   private CUjChIViAv() {
   }

   public static Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> real(Long2ObjectOpenHashMap<ProtoChunk> var0) {
      Long2ObjectOpenHashMap var1 = new Long2ObjectOpenHashMap();
      MutableBlockPos var2 = new MutableBlockPos();
      ObjectIterator var3 = var0.values().iterator();

      while (var3.hasNext()) {
         ProtoChunk var4 = (ProtoChunk)var3.next();
         ChunkPos var5 = var4.getPos();

         for (int var6 = 0; var6 < 16; var6++) {
            for (int var7 = 0; var7 < 16; var7++) {
               int var8 = var5.getMinBlockX() + var6;
               int var9 = var5.getMinBlockZ() + var7;
               int var10 = var4.getMaxY();
               BlockState var11 = var4.getBlockState(var2.set(var8, var10, var9));

               while (var10 > var4.getMinY() && var11.isAir()) {
                  var11 = var4.getBlockState(var2.set(var8, --var10, var9));
               }

               if (var11.isAir()) {
                  var1.put((long)var8 << 32 | var9 & 4294967295L, new CUjChIViAv.NWDunPDJjK(Integer.MIN_VALUE, "nothing", "nothing"));
               } else {
                  Holder var12 = var4.getNoiseBiome(QuartPos.fromBlock(var8) & 3, QuartPos.fromBlock(var10), QuartPos.fromBlock(var9) & 3);
                  var1.put((long)var8 << 32 | var9 & 4294967295L, new CUjChIViAv.NWDunPDJjK(var10, String.valueOf(var11), var12.getRegisteredName()));
               }
            }
         }
      }

      return var1;
   }

   public static Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> mZBetMWMZq(Long2ObjectOpenHashMap<ProtoChunk> var0, Long2IntOpenHashMap var1) {
      Long2ObjectOpenHashMap var2 = new Long2ObjectOpenHashMap();
      MutableBlockPos var3 = new MutableBlockPos();
      ObjectIterator var4 = var0.values().iterator();

      while (var4.hasNext()) {
         ProtoChunk var5 = (ProtoChunk)var4.next();
         ChunkPos var6 = var5.getPos();

         for (int var7 = 0; var7 < 16; var7++) {
            for (int var8 = 0; var8 < 16; var8++) {
               int var9 = var6.getMinBlockX() + var7;
               int var10 = var6.getMinBlockZ() + var8;
               long var11 = (long)var9 << 32 | var10 & 4294967295L;
               int var13 = var5.getMaxY();

               while (var13 > var5.getMinY() && var5.getBlockState(var3.set(var9, var13, var10)).isAir()) {
                  var13--;
               }

               while (var13 > var5.getMinY() && !var5.getBlockState(var3.set(var9, var13, var10)).isAir()) {
                  var13--;
               }

               var1.put(var11, var13 + 1);

               while (var13 > var5.getMinY() && var5.getBlockState(var3.set(var9, var13, var10)).isAir()) {
                  var13--;
               }

               BlockState var14 = var5.getBlockState(var3.set(var9, var13, var10));
               if (var13 > var5.getMinY() && !var14.isAir() && (var14.getFluidState().isEmpty() || var14.is(BlockTags.BLOCKS_MOTION))) {
                  Holder var15 = var5.getNoiseBiome(QuartPos.fromBlock(var9) & 3, QuartPos.fromBlock(var13), QuartPos.fromBlock(var10) & 3);
                  var2.put(var11, new CUjChIViAv.NWDunPDJjK(var13, String.valueOf(var14), var15.getRegisteredName()));
               } else {
                  var2.put(var11, new CUjChIViAv.NWDunPDJjK(Integer.MIN_VALUE, "nothing", "nothing"));
               }
            }
         }
      }

      return var2;
   }

   public static Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> mEKqbXqPow(
      ChVQZCTouP var0, CNFwdzIlkO var1, CvxQqsAFwj var2, int var3, int var4, int var5, int var6, int var7
   ) {
      Long2ObjectOpenHashMap var8 = new Long2ObjectOpenHashMap();
      CmsamUmyQE var9 = new CmsamUmyQE();
      int var10 = var3 << 4;
      int var11 = var4 << 4;

      for (int var12 = Math.floorDiv(var11, 32); var12 * 32 < var11 + var5 * 16; var12++) {
         for (int var13 = Math.floorDiv(var10, 32); var13 * 32 < var10 + var5 * 16; var13++) {
            var9.mNczZFpMVv(CuwVFBfMMU.mFoFIpMatv(0, var13, var12), var6, var7);
            var0.generate(var9, var1, var2);
            var9.finish();

            for (int var14 = Math.max(var10, var13 * 32); var14 < Math.min(var10 + var5 * 16, var13 * 32 + 32); var14++) {
               for (int var15 = Math.max(var11, var12 * 32); var15 < Math.min(var11 + var5 * 16, var12 * 32 + 32); var15++) {
                  int var16 = var9.mhypWPXUdW(var14, var15);
                  int var17 = var9.mISYuSMBNI(var16) - 1;

                  while (var17 > var9.muodlpdBlO(var16) && var9.mGABhJVvYP(var17) == var9.top(var17 - 1) && !air(var1, var9, var17 - 1)) {
                     var17--;
                  }

                  var17--;

                  while (var17 >= var9.muodlpdBlO(var16) && air(var1, var9, var17)) {
                     var17--;
                  }

                  long var18 = (long)var14 << 32 | var15 & 4294967295L;
                  if (var17 < var9.muodlpdBlO(var16)) {
                     var8.put(var18, new CUjChIViAv.NWDunPDJjK(Integer.MIN_VALUE, "nothing", "nothing"));
                  } else {
                     BlockState var20 = var1.stateOf(var9.mkIMZiVylj(var17));
                     Holder var21 = var2.holderOf(var9.mnjdsSmVKZ(var17));
                     var8.put(var18, new CUjChIViAv.NWDunPDJjK(var9.top(var17) - 1, String.valueOf(var20), var21 == null ? "?" : var21.getRegisteredName()));
                  }
               }
            }
         }
      }

      return var8;
   }

   private static boolean air(CNFwdzIlkO var0, CmsamUmyQE var1, int var2) {
      BlockState var3 = var0.stateOf(var1.mkIMZiVylj(var2));
      return var3 == null || var3.isAir();
   }

   public static Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> mCnYZqtszB(
      ChVQZCTouP var0, CNFwdzIlkO var1, CvxQqsAFwj var2, int var3, int var4, int var5, int var6, int var7
   ) {
      return mjSMjUPZMg(var0, var1, var2, var3, var4, var5, var6, var7, false);
   }

   public static Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> mjSMjUPZMg(
      ChVQZCTouP var0, CNFwdzIlkO var1, CvxQqsAFwj var2, int var3, int var4, int var5, int var6, int var7, boolean var8
   ) {
      Long2ObjectOpenHashMap var9 = new Long2ObjectOpenHashMap();
      int var10 = var3 << 4;
      int var11 = var4 << 4;
      int var12 = var10 + var5 * 16;
      int var13 = var11 + var5 * 16;
      CmsamUmyQE var14 = new CmsamUmyQE();

      for (int var15 = Math.floorDiv(var11, 32); var15 * 32 < var13; var15++) {
         for (int var16 = Math.floorDiv(var10, 32); var16 * 32 < var12; var16++) {
            long var17 = CuwVFBfMMU.mFoFIpMatv(0, var16, var15);
            var14.mNczZFpMVv(var17, var6, var7);
            var0.generate(var14, var1, var2);
            var14.finish();

            for (int var19 = var16 * 32; var19 < var16 * 32 + 32; var19++) {
               for (int var20 = var15 * 32; var20 < var15 * 32 + 32; var20++) {
                  if (var19 >= var10 && var19 < var12 && var20 >= var11 && var20 < var13) {
                     int var21 = var14.mhypWPXUdW(var19, var20);
                     int var22 = var14.mISYuSMBNI(var21);
                     if (var22 == var14.muodlpdBlO(var21)) {
                        var9.put((long)var19 << 32 | var20 & 4294967295L, new CUjChIViAv.NWDunPDJjK(Integer.MIN_VALUE, "nothing", "nothing"));
                     } else {
                        int var23 = var22 - 1;
                        BlockState var24 = var1.stateOf(var14.mkIMZiVylj(var23));
                        if (var8 && var23 > var14.muodlpdBlO(var21) && var24 != null && var24.is(Blocks.SNOW)) {
                           var24 = var1.stateOf(var14.mkIMZiVylj(--var23));
                        }

                        if (var8 && var24 != null && var24.hasProperty(BlockStateProperties.SNOWY)) {
                           var24 = (BlockState)var24.setValue(BlockStateProperties.SNOWY, false);
                        }

                        Holder var25 = var2.holderOf(var14.mnjdsSmVKZ(var23));
                        var9.put(
                           (long)var19 << 32 | var20 & 4294967295L,
                           new CUjChIViAv.NWDunPDJjK(var14.top(var23) - 1, String.valueOf(var24), var25 == null ? "?" : var25.getRegisteredName())
                        );
                     }
                  }
               }
            }
         }
      }

      return var9;
   }

   public static String mUhSraSmsc(Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> var0, Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> var1) {
      int var2 = 0;
      byte var3 = 0;
      byte var4 = 0;
      byte var5 = 0;
      byte var6 = 0;
      long var7 = 0L;
      Object2IntOpenHashMap var9 = new Object2IntOpenHashMap();
      Object2IntOpenHashMap var10 = new Object2IntOpenHashMap();
      Object2IntOpenHashMap var11 = new Object2IntOpenHashMap();
      ObjectIterator var12 = var0.long2ObjectEntrySet().iterator();

      while (var12.hasNext()) {
         Entry var13 = (Entry)var12.next();
         CUjChIViAv.NWDunPDJjK var14 = (CUjChIViAv.NWDunPDJjK)var13.getValue();
         CUjChIViAv.NWDunPDJjK var15 = (CUjChIViAv.NWDunPDJjK)var1.get(var13.getLongKey());
         if (var15 != null) {
            var2++;
            int var16 = var15.top() == var14.top()
               ? 0
               : (var15.top() != Integer.MIN_VALUE && var14.top() != Integer.MIN_VALUE ? Math.abs(var15.top() - var14.top()) : 999);
            var7 += Math.min(var16, 999);
            var3 += var16 == 0 ? 1 : 0;
            var4 += var16 <= 2 ? 1 : 0;
            boolean var17 = var14.block().equals(var15.block());
            var5 += var17 ? 1 : 0;
            var6 += !var14.biome().equals(var15.biome()) && var14.top() != Integer.MIN_VALUE ? 0 : 1;
            var10.addTo(var14.biome(), 1);
            if (var16 > 2 || !var17) {
               var9.addTo(var14.biome(), 1);
            }

            if (!var17) {
               var11.addTo(mlZpgurQWA(var14.block()) + " -> " + mlZpgurQWA(var15.block()), 1);
            }
         }
      }

      if (var2 == 0) {
         return "no columns to compare";
      }

      StringBuilder var18 = new StringBuilder();
      var18.append(
         String.format(
            Locale.ROOT,
            "%d columns: height exact %.1f%%, within 2 %.1f%%, mean error %.2f; surface block %.1f%%; biome %.1f%%",
            var2,
            100.0 * var3 / var2,
            100.0 * var4 / var2,
            (double)var7 / var2,
            100.0 * var5 / var2,
            100.0 * var6 / var2
         )
      );
      var18.append("\n  worst biomes (columns off by >2 or wrong block / all):");
      var10.object2IntEntrySet()
         .stream()
         .sorted(Comparator.comparingDouble(var1x -> -var9.getInt(var1x.getKey()) / var1x.getIntValue()))
         .limit(8L)
         .forEach(var2x -> var18.append(String.format(Locale.ROOT, "\n    %s %d/%d", var2x.getKey(), var9.getInt(var2x.getKey()), var2x.getIntValue())));
      var18.append("\n  surface blocks real -> fast:");
      var11.object2IntEntrySet()
         .stream()
         .sorted(java.util.Map.Entry.comparingByValue(Comparator.reverseOrder()))
         .limit(10L)
         .forEach(var1x -> var18.append(String.format(Locale.ROOT, "\n    %s x%d", var1x.getKey(), var1x.getIntValue())));
      return var18.toString();
   }

   public static String mkVqGvhtJh(
      Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> var0,
      Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> var1,
      Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> var2,
      Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> var3
   ) {
      Object2IntOpenHashMap var4 = new Object2IntOpenHashMap();
      Object2IntOpenHashMap var5 = new Object2IntOpenHashMap();
      Object2IntOpenHashMap var6 = new Object2IntOpenHashMap();
      Object2IntOpenHashMap var7 = new Object2IntOpenHashMap();
      Object2IntOpenHashMap var8 = new Object2IntOpenHashMap();
      HashMap var9 = new HashMap();
      HashMap var10 = new HashMap();
      ObjectIterator var11 = var1.long2ObjectEntrySet().iterator();

      while (var11.hasNext()) {
         Entry var12 = (Entry)var11.next();
         long var13 = var12.getLongKey();
         CUjChIViAv.NWDunPDJjK var15 = (CUjChIViAv.NWDunPDJjK)var12.getValue();
         CUjChIViAv.NWDunPDJjK var16 = (CUjChIViAv.NWDunPDJjK)var0.get(var13);
         CUjChIViAv.NWDunPDJjK var17 = (CUjChIViAv.NWDunPDJjK)var3.get(var13);
         CUjChIViAv.NWDunPDJjK var18 = (CUjChIViAv.NWDunPDJjK)var2.get(var13);
         if (var16 != null && var17 != null && var18 != null && var16.top() != Integer.MIN_VALUE) {
            String var19 = var16.biome();
            var4.addTo(var19, 1);
            if (var15.top() > var16.top()) {
               var5.addTo(var19, 1);
               var7.addTo(var19, var15.top() - var16.top());
               var9.computeIfAbsent(var19, var0x -> new Object2IntOpenHashMap()).addTo(mViBwVpUCL(var15.block()), 1);
            }

            if (var17.top() > var18.top()) {
               var6.addTo(var19, 1);
               var8.addTo(var19, var17.top() - var18.top());
               var10.computeIfAbsent(var19, var0x -> new Object2IntOpenHashMap()).addTo(mViBwVpUCL(var17.block()), 1);
            }
         }
      }

      StringBuilder var20 = new StringBuilder("looks (columns w/ something on the ground, how high, what):");
      var4.object2IntEntrySet()
         .stream()
         .sorted(java.util.Map.Entry.comparingByValue(Comparator.reverseOrder()))
         .limit(10L)
         .forEach(
            var7x -> {
               String var8x = (String)var7x.getKey();
               int var9x = var7x.getIntValue();
               int var10x = var5.getInt(var8x);
               int var11x = var6.getInt(var8x);
               var20.append(
                  String.format(
                     Locale.ROOT,
                     "\n    %s (%d): real %.0f%% %.1f high %s | fast %.0f%% %.1f high %s",
                     var8x,
                     var9x,
                     100.0 * var10x / var9x,
                     var10x == 0 ? 0.0 : (double)var7.getInt(var8x) / var10x,
                     mGDdDHZAhj((Object2IntOpenHashMap<String>)var9.get(var8x)),
                     100.0 * var11x / var9x,
                     var11x == 0 ? 0.0 : (double)var8.getInt(var8x) / var11x,
                     mGDdDHZAhj((Object2IntOpenHashMap<String>)var10.get(var8x))
                  )
               );
            }
         );
      return var20.toString();
   }

   public static Object2IntOpenHashMap<String> mlVtWzMPgu(Long2ObjectOpenHashMap<ProtoChunk> var0, Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> var1) {
      Object2IntOpenHashMap var2 = new Object2IntOpenHashMap();
      MutableBlockPos var3 = new MutableBlockPos();
      ObjectIterator var4 = var0.values().iterator();

      while (var4.hasNext()) {
         ProtoChunk var5 = (ProtoChunk)var4.next();
         ChunkPos var6 = var5.getPos();

         for (int var7 = var6.getMinBlockX(); var7 <= var6.getMaxBlockX(); var7++) {
            for (int var8 = var6.getMinBlockZ(); var8 <= var6.getMaxBlockZ(); var8++) {
               CUjChIViAv.NWDunPDJjK var9 = (CUjChIViAv.NWDunPDJjK)var1.get((long)var7 << 32 | var8 & 4294967295L);
               if (var9 != null && var9.top() != Integer.MIN_VALUE && var5.getBlockState(var3.set(var7, var9.top() + 1, var8)).is(BlockTags.LOGS)) {
                  var2.addTo(var9.biome(), 1);
               }
            }
         }
      }

      return var2;
   }

   public static Object2IntOpenHashMap<String> mTkSBxsSnm(
      ChVQZCTouP var0, CNFwdzIlkO var1, int var2, int var3, int var4, int var5, int var6, Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> var7, CvxQqsAFwj var8
   ) {
      Object2IntOpenHashMap var9 = new Object2IntOpenHashMap();
      int var10 = var2 << 4;
      int var11 = var3 << 4;
      int var12 = var10 + var4 * 16;
      int var13 = var11 + var4 * 16;
      CmsamUmyQE var14 = new CmsamUmyQE();

      for (int var15 = Math.floorDiv(var11, 32); var15 * 32 < var13; var15++) {
         for (int var16 = Math.floorDiv(var10, 32); var16 * 32 < var12; var16++) {
            var14.mNczZFpMVv(CuwVFBfMMU.mFoFIpMatv(0, var16, var15), var5, var6);
            var0.generate(var14, var1, var8);
            var14.finish();

            for (int var17 = Math.max(var10, var16 * 32); var17 < Math.min(var12, var16 * 32 + 32); var17++) {
               for (int var18 = Math.max(var11, var15 * 32); var18 < Math.min(var13, var15 * 32 + 32); var18++) {
                  CUjChIViAv.NWDunPDJjK var19 = (CUjChIViAv.NWDunPDJjK)var7.get((long)var17 << 32 | var18 & 4294967295L);
                  if (var19 != null && var19.top() != Integer.MIN_VALUE) {
                     int var20 = var14.mhypWPXUdW(var17, var18);
                     int var21 = var19.top() + 1;

                     for (int var22 = var14.muodlpdBlO(var20); var22 < var14.mISYuSMBNI(var20); var22++) {
                        if (var14.mGABhJVvYP(var22) <= var21 && var21 < var14.top(var22)) {
                           BlockState var23 = var1.stateOf(var14.mkIMZiVylj(var22));
                           if (var23 != null && var23.is(BlockTags.LOGS)) {
                              var9.addTo(var19.biome(), 1);
                           }
                           break;
                        }
                     }
                  }
               }
            }
         }
      }

      return var9;
   }

   public static String mgcVfeKpFv(
      ChVQZCTouP var0, CNFwdzIlkO var1, int var2, int var3, int var4, int var5, int var6, Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> var7, CvxQqsAFwj var8
   ) {
      Object2IntOpenHashMap var9 = new Object2IntOpenHashMap();
      Object2IntOpenHashMap var10 = new Object2IntOpenHashMap();
      int var11 = var2 << 4;
      int var12 = var3 << 4;
      int var13 = var11 + var4 * 16;
      int var14 = var12 + var4 * 16;
      CmsamUmyQE var15 = new CmsamUmyQE();

      for (int var16 = Math.floorDiv(var12, 32); var16 * 32 < var14; var16++) {
         for (int var17 = Math.floorDiv(var11, 32); var17 * 32 < var13; var17++) {
            var15.mNczZFpMVv(CuwVFBfMMU.mFoFIpMatv(0, var17, var16), var5, var6);
            var0.generate(var15, var1, var8);
            var15.finish();

            for (int var18 = Math.max(var11, var17 * 32); var18 < Math.min(var13, var17 * 32 + 32); var18++) {
               for (int var19 = Math.max(var12, var16 * 32); var19 < Math.min(var14, var16 * 32 + 32); var19++) {
                  CUjChIViAv.NWDunPDJjK var20 = (CUjChIViAv.NWDunPDJjK)var7.get((long)var18 << 32 | var19 & 4294967295L);
                  if (var20 != null && var20.top() != Integer.MIN_VALUE) {
                     int var21 = var15.mhypWPXUdW(var18, var19);
                     int var22 = Integer.MIN_VALUE;

                     for (int var23 = var15.muodlpdBlO(var21); var23 < var15.mISYuSMBNI(var21); var23++) {
                        BlockState var24 = var1.stateOf(var15.mkIMZiVylj(var23));
                        if (var24 != null && var24.is(BlockTags.LOGS)) {
                           if (var15.mGABhJVvYP(var23) <= var20.top() + 8) {
                              (var22 == var15.mGABhJVvYP(var23) ? var9 : var10).addTo(var20.biome(), 1);
                           }
                           break;
                        }

                        var22 = var15.top(var23);
                     }
                  }
               }
            }
         }
      }

      StringBuilder var25 = new StringBuilder("lowest logs standing / hanging:");
      TreeSet var26 = new TreeSet(var9.keySet());
      var26.addAll(var10.keySet());
      var26.forEach(var3x -> var25.append(' ').append(var3x).append(' ').append(var9.getInt(var3x)).append('/').append(var10.getInt(var3x)).append(';'));
      return var25.toString();
   }

   public static String mNLDFjoEMb(Long2ObjectOpenHashMap<ProtoChunk> var0, Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> var1) {
      Object2IntOpenHashMap var2 = new Object2IntOpenHashMap();
      Object2IntOpenHashMap var3 = new Object2IntOpenHashMap();
      MutableBlockPos var4 = new MutableBlockPos();
      ObjectIterator var5 = var0.values().iterator();

      while (var5.hasNext()) {
         ProtoChunk var6 = (ProtoChunk)var5.next();
         ChunkPos var7 = var6.getPos();

         for (int var8 = var7.getMinBlockX(); var8 <= var7.getMaxBlockX(); var8++) {
            for (int var9 = var7.getMinBlockZ(); var9 <= var7.getMaxBlockZ(); var9++) {
               CUjChIViAv.NWDunPDJjK var10 = (CUjChIViAv.NWDunPDJjK)var1.get((long)var8 << 32 | var9 & 4294967295L);
               if (var10 != null && var10.top() != Integer.MIN_VALUE) {
                  for (int var11 = var10.top() - 4; var11 <= var10.top() + 8; var11++) {
                     if (var6.getBlockState(var4.set(var8, var11, var9)).is(BlockTags.LOGS)) {
                        BlockState var12 = var6.getBlockState(var4.set(var8, var11 - 1, var9));
                        (var12.is(BlockTags.BLOCKS_MOTION) ? var2 : var3).addTo(var10.biome(), 1);
                        break;
                     }
                  }
               }
            }
         }
      }

      StringBuilder var13 = new StringBuilder("real lowest logs standing / hanging:");
      TreeSet var14 = new TreeSet(var2.keySet());
      var14.addAll(var3.keySet());
      var14.forEach(var3x -> var13.append(' ').append(var3x).append(' ').append(var2.getInt(var3x)).append('/').append(var3.getInt(var3x)).append(';'));
      return var13.toString();
   }

   private static String mViBwVpUCL(String var0) {
      String var1 = mlZpgurQWA(var0);
      int var2 = var1.indexOf(91);
      return var2 < 0 ? var1 : var1.substring(0, var2);
   }

   private static String mGDdDHZAhj(Object2IntOpenHashMap<String> var0) {
      if (var0 != null && !var0.isEmpty()) {
         int var1 = var0.values().intStream().sum();
         StringBuilder var2 = new StringBuilder();
         var0.object2IntEntrySet()
            .stream()
            .sorted(java.util.Map.Entry.comparingByValue(Comparator.reverseOrder()))
            .limit(3L)
            .forEach(
               var2x -> var2.append(var2.isEmpty() ? "" : ", ").append((String)var2x.getKey()).append(' ').append(100 * var2x.getIntValue() / var1).append('%')
            );
         return var2.toString();
      } else {
         return "-";
      }
   }

   private static String mlZpgurQWA(String var0) {
      return var0.replace("Block{", "").replace("}", "").replace("minecraft:", "");
   }

   public record NWDunPDJjK(int top, String block, String biome) {
   }

   public static final class NxLGxlQitU {
      final Object2IntOpenHashMap<String> columns = new Object2IntOpenHashMap();
      final Object2IntOpenHashMap<String> fIJbugAaiS = new Object2IntOpenHashMap();
      int all;
      int fsHTffIOXh;
      private Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> fyHFbRhmEA;

      public Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> mGQlDdBZnj() {
         return this.fyHFbRhmEA;
      }

      public void mDLIHLeIfT(Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> var1, Long2ObjectOpenHashMap<CUjChIViAv.NWDunPDJjK> var2) {
         this.fyHFbRhmEA = var2;
         ObjectIterator var3 = var1.long2ObjectEntrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            CUjChIViAv.NWDunPDJjK var5 = (CUjChIViAv.NWDunPDJjK)var4.getValue();
            CUjChIViAv.NWDunPDJjK var6 = (CUjChIViAv.NWDunPDJjK)var2.get(var4.getLongKey());
            if (var6 != null && var5.top() != Integer.MIN_VALUE) {
               this.all++;
               this.fsHTffIOXh = this.fsHTffIOXh + (var5.biome().equals(var6.biome()) ? 1 : 0);
               this.columns.addTo(var5.biome(), 1);
               if (var5.top() == var6.top() && var5.block().equals(var6.block())) {
                  this.fIJbugAaiS.addTo(var5.biome(), 1);
               }
            }
         }
      }

      public int columns(String var1) {
         return this.columns.getInt(var1);
      }

      public double mfruQCGgBG(String var1) {
         int var2 = this.columns.getInt(var1);
         return var2 == 0 ? 0.0 : (double)this.fIJbugAaiS.getInt(var1) / var2;
      }

      public double biomes() {
         return this.all == 0 ? 0.0 : (double)this.fsHTffIOXh / this.all;
      }

      public Set<String> mBhnttJNsT() {
         return this.columns.keySet();
      }
   }
}
