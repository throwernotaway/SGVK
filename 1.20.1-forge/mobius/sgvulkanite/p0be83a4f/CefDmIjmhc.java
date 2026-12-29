package mobius.sgvulkanite.p0be83a4f;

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
import mobius.sgvulkanite.p22eee3a4.CtsZTmlPsa;
import mobius.sgvulkanite.p3812cd76.CgTRNVKFMm;
import mobius.sgvulkanite.pe5bbb577.Cikeqxiaas;
import mobius.sgvulkanite.pe5bbb577.CqDxvKXvBA;
import mobius.sgvulkanite.pe5bbb577.CwXxShgCBY;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.chunk.ProtoChunk;

public final class CefDmIjmhc {
   private CefDmIjmhc() {
   }

   public static Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> real(Long2ObjectOpenHashMap<ProtoChunk> var0) {
      Long2ObjectOpenHashMap var1 = new Long2ObjectOpenHashMap();
      MutableBlockPos var2 = new MutableBlockPos();
      ObjectIterator var3 = var0.values().iterator();

      while (var3.hasNext()) {
         ProtoChunk var4 = (ProtoChunk)var3.next();
         ChunkPos var5 = var4.m_7697_();

         for (int var6 = 0; var6 < 16; var6++) {
            for (int var7 = 0; var7 < 16; var7++) {
               int var8 = var5.m_45604_() + var6;
               int var9 = var5.m_45605_() + var7;
               int var10 = var4.m_151558_() - 1;
               BlockState var11 = var4.m_8055_(var2.m_122178_(var8, var10, var9));

               while (var10 > var4.m_141937_() && var11.m_60795_()) {
                  var11 = var4.m_8055_(var2.m_122178_(var8, --var10, var9));
               }

               if (var11.m_60795_()) {
                  var1.put((long)var8 << 32 | var9 & 4294967295L, new CefDmIjmhc.NflYDWVSYq(Integer.MIN_VALUE, "nothing", "nothing"));
               } else {
                  Holder var12 = var4.m_203495_(QuartPos.m_175400_(var8) & 3, QuartPos.m_175400_(var10), QuartPos.m_175400_(var9) & 3);
                  var1.put(
                     (long)var8 << 32 | var9 & 4294967295L,
                     new CefDmIjmhc.NflYDWVSYq(
                        var10, String.valueOf(var11), var12.m_203543_().map(var0x -> var0x.m_135782_().toString()).orElse("[unregistered]")
                     )
                  );
               }
            }
         }
      }

      return var1;
   }

   public static Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> mIkxTtJxWt(Long2ObjectOpenHashMap<ProtoChunk> var0, Long2IntOpenHashMap var1) {
      Long2ObjectOpenHashMap var2 = new Long2ObjectOpenHashMap();
      MutableBlockPos var3 = new MutableBlockPos();
      ObjectIterator var4 = var0.values().iterator();

      while (var4.hasNext()) {
         ProtoChunk var5 = (ProtoChunk)var4.next();
         ChunkPos var6 = var5.m_7697_();

         for (int var7 = 0; var7 < 16; var7++) {
            for (int var8 = 0; var8 < 16; var8++) {
               int var9 = var6.m_45604_() + var7;
               int var10 = var6.m_45605_() + var8;
               long var11 = (long)var9 << 32 | var10 & 4294967295L;
               int var13 = var5.m_151558_() - 1;

               while (var13 > var5.m_141937_() && var5.m_8055_(var3.m_122178_(var9, var13, var10)).m_60795_()) {
                  var13--;
               }

               while (var13 > var5.m_141937_() && !var5.m_8055_(var3.m_122178_(var9, var13, var10)).m_60795_()) {
                  var13--;
               }

               var1.put(var11, var13 + 1);

               while (var13 > var5.m_141937_() && var5.m_8055_(var3.m_122178_(var9, var13, var10)).m_60795_()) {
                  var13--;
               }

               BlockState var14 = var5.m_8055_(var3.m_122178_(var9, var13, var10));
               if (var13 > var5.m_141937_() && !var14.m_60795_() && (var14.m_60819_().m_76178_() || var14.m_280555_())) {
                  Holder var15 = var5.m_203495_(QuartPos.m_175400_(var9) & 3, QuartPos.m_175400_(var13), QuartPos.m_175400_(var10) & 3);
                  var2.put(
                     var11,
                     new CefDmIjmhc.NflYDWVSYq(
                        var13, String.valueOf(var14), var15.m_203543_().map(var0x -> var0x.m_135782_().toString()).orElse("[unregistered]")
                     )
                  );
               } else {
                  var2.put(var11, new CefDmIjmhc.NflYDWVSYq(Integer.MIN_VALUE, "nothing", "nothing"));
               }
            }
         }
      }

      return var2;
   }

   public static Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> mtSAxoxAhc(
      CgTRNVKFMm var0, CtsZTmlPsa var1, Cikeqxiaas var2, int var3, int var4, int var5, int var6, int var7
   ) {
      Long2ObjectOpenHashMap var8 = new Long2ObjectOpenHashMap();
      CwXxShgCBY var9 = new CwXxShgCBY();
      int var10 = var3 << 4;
      int var11 = var4 << 4;

      for (int var12 = Math.floorDiv(var11, 32); var12 * 32 < var11 + var5 * 16; var12++) {
         for (int var13 = Math.floorDiv(var10, 32); var13 * 32 < var10 + var5 * 16; var13++) {
            var9.mIYjgfrnRh(CqDxvKXvBA.mBcaepbyik(0, var13, var12), var6, var7);
            var0.generate(var9, var1, var2);
            var9.finish();

            for (int var14 = Math.max(var10, var13 * 32); var14 < Math.min(var10 + var5 * 16, var13 * 32 + 32); var14++) {
               for (int var15 = Math.max(var11, var12 * 32); var15 < Math.min(var11 + var5 * 16, var12 * 32 + 32); var15++) {
                  int var16 = var9.mWSzykpBsJ(var14, var15);
                  int var17 = var9.mjQlFnEiMu(var16) - 1;

                  while (var17 > var9.mYubXIDqBc(var16) && var9.mYZIOOrRhy(var17) == var9.top(var17 - 1) && !air(var1, var9, var17 - 1)) {
                     var17--;
                  }

                  var17--;

                  while (var17 >= var9.mYubXIDqBc(var16) && air(var1, var9, var17)) {
                     var17--;
                  }

                  long var18 = (long)var14 << 32 | var15 & 4294967295L;
                  if (var17 < var9.mYubXIDqBc(var16)) {
                     var8.put(var18, new CefDmIjmhc.NflYDWVSYq(Integer.MIN_VALUE, "nothing", "nothing"));
                  } else {
                     BlockState var20 = var1.stateOf(var9.mzEAWjwUjf(var17));
                     Holder var21 = var2.holderOf(var9.mwxkLEXWJX(var17));
                     var8.put(
                        var18,
                        new CefDmIjmhc.NflYDWVSYq(
                           var9.top(var17) - 1,
                           String.valueOf(var20),
                           var21 == null ? "?" : var21.m_203543_().map(var0x -> var0x.m_135782_().toString()).orElse("[unregistered]")
                        )
                     );
                  }
               }
            }
         }
      }

      return var8;
   }

   private static boolean air(CtsZTmlPsa var0, CwXxShgCBY var1, int var2) {
      BlockState var3 = var0.stateOf(var1.mzEAWjwUjf(var2));
      return var3 == null || var3.m_60795_();
   }

   public static Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> mMsKsfMcQP(
      CgTRNVKFMm var0, CtsZTmlPsa var1, Cikeqxiaas var2, int var3, int var4, int var5, int var6, int var7
   ) {
      return mCTnVZIDfN(var0, var1, var2, var3, var4, var5, var6, var7, false);
   }

   public static Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> mCTnVZIDfN(
      CgTRNVKFMm var0, CtsZTmlPsa var1, Cikeqxiaas var2, int var3, int var4, int var5, int var6, int var7, boolean var8
   ) {
      Long2ObjectOpenHashMap var9 = new Long2ObjectOpenHashMap();
      int var10 = var3 << 4;
      int var11 = var4 << 4;
      int var12 = var10 + var5 * 16;
      int var13 = var11 + var5 * 16;
      CwXxShgCBY var14 = new CwXxShgCBY();

      for (int var15 = Math.floorDiv(var11, 32); var15 * 32 < var13; var15++) {
         for (int var16 = Math.floorDiv(var10, 32); var16 * 32 < var12; var16++) {
            long var17 = CqDxvKXvBA.mBcaepbyik(0, var16, var15);
            var14.mIYjgfrnRh(var17, var6, var7);
            var0.generate(var14, var1, var2);
            var14.finish();

            for (int var19 = var16 * 32; var19 < var16 * 32 + 32; var19++) {
               for (int var20 = var15 * 32; var20 < var15 * 32 + 32; var20++) {
                  if (var19 >= var10 && var19 < var12 && var20 >= var11 && var20 < var13) {
                     int var21 = var14.mWSzykpBsJ(var19, var20);
                     int var22 = var14.mjQlFnEiMu(var21);
                     if (var22 == var14.mYubXIDqBc(var21)) {
                        var9.put((long)var19 << 32 | var20 & 4294967295L, new CefDmIjmhc.NflYDWVSYq(Integer.MIN_VALUE, "nothing", "nothing"));
                     } else {
                        int var23 = var22 - 1;
                        BlockState var24 = var1.stateOf(var14.mzEAWjwUjf(var23));
                        if (var8 && var23 > var14.mYubXIDqBc(var21) && var24 != null && var24.m_60713_(Blocks.f_50125_)) {
                           var24 = var1.stateOf(var14.mzEAWjwUjf(--var23));
                        }

                        if (var8 && var24 != null && var24.m_61138_(BlockStateProperties.f_61451_)) {
                           var24 = (BlockState)var24.m_61124_(BlockStateProperties.f_61451_, false);
                        }

                        Holder var25 = var2.holderOf(var14.mwxkLEXWJX(var23));
                        var9.put(
                           (long)var19 << 32 | var20 & 4294967295L,
                           new CefDmIjmhc.NflYDWVSYq(
                              var14.top(var23) - 1,
                              String.valueOf(var24),
                              var25 == null ? "?" : var25.m_203543_().map(var0x -> var0x.m_135782_().toString()).orElse("[unregistered]")
                           )
                        );
                     }
                  }
               }
            }
         }
      }

      return var9;
   }

   public static String mEcxFRMzrn(Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> var0, Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> var1) {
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
         CefDmIjmhc.NflYDWVSYq var14 = (CefDmIjmhc.NflYDWVSYq)var13.getValue();
         CefDmIjmhc.NflYDWVSYq var15 = (CefDmIjmhc.NflYDWVSYq)var1.get(var13.getLongKey());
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
               var11.addTo(mSvsMXDzfA(var14.block()) + " -> " + mSvsMXDzfA(var15.block()), 1);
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

   public static String mfBnKkhsVb(
      Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> var0,
      Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> var1,
      Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> var2,
      Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> var3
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
         CefDmIjmhc.NflYDWVSYq var15 = (CefDmIjmhc.NflYDWVSYq)var12.getValue();
         CefDmIjmhc.NflYDWVSYq var16 = (CefDmIjmhc.NflYDWVSYq)var0.get(var13);
         CefDmIjmhc.NflYDWVSYq var17 = (CefDmIjmhc.NflYDWVSYq)var3.get(var13);
         CefDmIjmhc.NflYDWVSYq var18 = (CefDmIjmhc.NflYDWVSYq)var2.get(var13);
         if (var16 != null && var17 != null && var18 != null && var16.top() != Integer.MIN_VALUE) {
            String var19 = var16.biome();
            var4.addTo(var19, 1);
            if (var15.top() > var16.top()) {
               var5.addTo(var19, 1);
               var7.addTo(var19, var15.top() - var16.top());
               var9.computeIfAbsent(var19, var0x -> new Object2IntOpenHashMap()).addTo(maHSTSKsCn(var15.block()), 1);
            }

            if (var17.top() > var18.top()) {
               var6.addTo(var19, 1);
               var8.addTo(var19, var17.top() - var18.top());
               var10.computeIfAbsent(var19, var0x -> new Object2IntOpenHashMap()).addTo(maHSTSKsCn(var17.block()), 1);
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
                     mKyGxJjnnX((Object2IntOpenHashMap<String>)var9.get(var8x)),
                     100.0 * var11x / var9x,
                     var11x == 0 ? 0.0 : (double)var8.getInt(var8x) / var11x,
                     mKyGxJjnnX((Object2IntOpenHashMap<String>)var10.get(var8x))
                  )
               );
            }
         );
      return var20.toString();
   }

   public static Object2IntOpenHashMap<String> mCplagQBdK(Long2ObjectOpenHashMap<ProtoChunk> var0, Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> var1) {
      Object2IntOpenHashMap var2 = new Object2IntOpenHashMap();
      MutableBlockPos var3 = new MutableBlockPos();
      ObjectIterator var4 = var0.values().iterator();

      while (var4.hasNext()) {
         ProtoChunk var5 = (ProtoChunk)var4.next();
         ChunkPos var6 = var5.m_7697_();

         for (int var7 = var6.m_45604_(); var7 <= var6.m_45608_(); var7++) {
            for (int var8 = var6.m_45605_(); var8 <= var6.m_45609_(); var8++) {
               CefDmIjmhc.NflYDWVSYq var9 = (CefDmIjmhc.NflYDWVSYq)var1.get((long)var7 << 32 | var8 & 4294967295L);
               if (var9 != null && var9.top() != Integer.MIN_VALUE && var5.m_8055_(var3.m_122178_(var7, var9.top() + 1, var8)).m_204336_(BlockTags.f_13106_)) {
                  var2.addTo(var9.biome(), 1);
               }
            }
         }
      }

      return var2;
   }

   public static Object2IntOpenHashMap<String> mFaStLtoke(
      CgTRNVKFMm var0, CtsZTmlPsa var1, int var2, int var3, int var4, int var5, int var6, Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> var7, Cikeqxiaas var8
   ) {
      Object2IntOpenHashMap var9 = new Object2IntOpenHashMap();
      int var10 = var2 << 4;
      int var11 = var3 << 4;
      int var12 = var10 + var4 * 16;
      int var13 = var11 + var4 * 16;
      CwXxShgCBY var14 = new CwXxShgCBY();

      for (int var15 = Math.floorDiv(var11, 32); var15 * 32 < var13; var15++) {
         for (int var16 = Math.floorDiv(var10, 32); var16 * 32 < var12; var16++) {
            var14.mIYjgfrnRh(CqDxvKXvBA.mBcaepbyik(0, var16, var15), var5, var6);
            var0.generate(var14, var1, var8);
            var14.finish();

            for (int var17 = Math.max(var10, var16 * 32); var17 < Math.min(var12, var16 * 32 + 32); var17++) {
               for (int var18 = Math.max(var11, var15 * 32); var18 < Math.min(var13, var15 * 32 + 32); var18++) {
                  CefDmIjmhc.NflYDWVSYq var19 = (CefDmIjmhc.NflYDWVSYq)var7.get((long)var17 << 32 | var18 & 4294967295L);
                  if (var19 != null && var19.top() != Integer.MIN_VALUE) {
                     int var20 = var14.mWSzykpBsJ(var17, var18);
                     int var21 = var19.top() + 1;

                     for (int var22 = var14.mYubXIDqBc(var20); var22 < var14.mjQlFnEiMu(var20); var22++) {
                        if (var14.mYZIOOrRhy(var22) <= var21 && var21 < var14.top(var22)) {
                           BlockState var23 = var1.stateOf(var14.mzEAWjwUjf(var22));
                           if (var23 != null && var23.m_204336_(BlockTags.f_13106_)) {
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

   public static String mkxxoHBxeg(
      CgTRNVKFMm var0, CtsZTmlPsa var1, int var2, int var3, int var4, int var5, int var6, Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> var7, Cikeqxiaas var8
   ) {
      Object2IntOpenHashMap var9 = new Object2IntOpenHashMap();
      Object2IntOpenHashMap var10 = new Object2IntOpenHashMap();
      int var11 = var2 << 4;
      int var12 = var3 << 4;
      int var13 = var11 + var4 * 16;
      int var14 = var12 + var4 * 16;
      CwXxShgCBY var15 = new CwXxShgCBY();

      for (int var16 = Math.floorDiv(var12, 32); var16 * 32 < var14; var16++) {
         for (int var17 = Math.floorDiv(var11, 32); var17 * 32 < var13; var17++) {
            var15.mIYjgfrnRh(CqDxvKXvBA.mBcaepbyik(0, var17, var16), var5, var6);
            var0.generate(var15, var1, var8);
            var15.finish();

            for (int var18 = Math.max(var11, var17 * 32); var18 < Math.min(var13, var17 * 32 + 32); var18++) {
               for (int var19 = Math.max(var12, var16 * 32); var19 < Math.min(var14, var16 * 32 + 32); var19++) {
                  CefDmIjmhc.NflYDWVSYq var20 = (CefDmIjmhc.NflYDWVSYq)var7.get((long)var18 << 32 | var19 & 4294967295L);
                  if (var20 != null && var20.top() != Integer.MIN_VALUE) {
                     int var21 = var15.mWSzykpBsJ(var18, var19);
                     int var22 = Integer.MIN_VALUE;

                     for (int var23 = var15.mYubXIDqBc(var21); var23 < var15.mjQlFnEiMu(var21); var23++) {
                        BlockState var24 = var1.stateOf(var15.mzEAWjwUjf(var23));
                        if (var24 != null && var24.m_204336_(BlockTags.f_13106_)) {
                           if (var15.mYZIOOrRhy(var23) <= var20.top() + 8) {
                              (var22 == var15.mYZIOOrRhy(var23) ? var9 : var10).addTo(var20.biome(), 1);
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

   public static String mBMKNteRAj(Long2ObjectOpenHashMap<ProtoChunk> var0, Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> var1) {
      Object2IntOpenHashMap var2 = new Object2IntOpenHashMap();
      Object2IntOpenHashMap var3 = new Object2IntOpenHashMap();
      MutableBlockPos var4 = new MutableBlockPos();
      ObjectIterator var5 = var0.values().iterator();

      while (var5.hasNext()) {
         ProtoChunk var6 = (ProtoChunk)var5.next();
         ChunkPos var7 = var6.m_7697_();

         for (int var8 = var7.m_45604_(); var8 <= var7.m_45608_(); var8++) {
            for (int var9 = var7.m_45605_(); var9 <= var7.m_45609_(); var9++) {
               CefDmIjmhc.NflYDWVSYq var10 = (CefDmIjmhc.NflYDWVSYq)var1.get((long)var8 << 32 | var9 & 4294967295L);
               if (var10 != null && var10.top() != Integer.MIN_VALUE) {
                  for (int var11 = var10.top() - 4; var11 <= var10.top() + 8; var11++) {
                     if (var6.m_8055_(var4.m_122178_(var8, var11, var9)).m_204336_(BlockTags.f_13106_)) {
                        BlockState var12 = var6.m_8055_(var4.m_122178_(var8, var11 - 1, var9));
                        (var12.m_280555_() ? var2 : var3).addTo(var10.biome(), 1);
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

   private static String maHSTSKsCn(String var0) {
      String var1 = mSvsMXDzfA(var0);
      int var2 = var1.indexOf(91);
      return var2 < 0 ? var1 : var1.substring(0, var2);
   }

   private static String mKyGxJjnnX(Object2IntOpenHashMap<String> var0) {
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

   private static String mSvsMXDzfA(String var0) {
      return var0.replace("Block{", "").replace("}", "").replace("minecraft:", "");
   }

   public static final class NLhdzWPcMZ {
      final Object2IntOpenHashMap<String> columns = new Object2IntOpenHashMap();
      final Object2IntOpenHashMap<String> fpNmSdJkPc = new Object2IntOpenHashMap();
      int all;
      int fZxIbWojdA;
      private Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> fCaIkNGXuU;

      public Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> mIbDCCYeyp() {
         return this.fCaIkNGXuU;
      }

      public void mhWtqoLkwU(Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> var1, Long2ObjectOpenHashMap<CefDmIjmhc.NflYDWVSYq> var2) {
         this.fCaIkNGXuU = var2;
         ObjectIterator var3 = var1.long2ObjectEntrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            CefDmIjmhc.NflYDWVSYq var5 = (CefDmIjmhc.NflYDWVSYq)var4.getValue();
            CefDmIjmhc.NflYDWVSYq var6 = (CefDmIjmhc.NflYDWVSYq)var2.get(var4.getLongKey());
            if (var6 != null && var5.top() != Integer.MIN_VALUE) {
               this.all++;
               this.fZxIbWojdA = this.fZxIbWojdA + (var5.biome().equals(var6.biome()) ? 1 : 0);
               this.columns.addTo(var5.biome(), 1);
               if (var5.top() == var6.top() && var5.block().equals(var6.block())) {
                  this.fpNmSdJkPc.addTo(var5.biome(), 1);
               }
            }
         }
      }

      public int columns(String var1) {
         return this.columns.getInt(var1);
      }

      public double mNZGeMwDyA(String var1) {
         int var2 = this.columns.getInt(var1);
         return var2 == 0 ? 0.0 : (double)this.fpNmSdJkPc.getInt(var1) / var2;
      }

      public double biomes() {
         return this.all == 0 ? 0.0 : (double)this.fZxIbWojdA / this.all;
      }

      public Set<String> mQPqijOxct() {
         return this.columns.keySet();
      }
   }

   public record NflYDWVSYq(int top, String block, String biome) {
   }
}
