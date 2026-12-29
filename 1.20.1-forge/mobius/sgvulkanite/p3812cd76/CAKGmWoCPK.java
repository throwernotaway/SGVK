package mobius.sgvulkanite.p3812cd76;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class CAKGmWoCPK {
   private static final Logger fOycQEjLgx = LoggerFactory.getLogger("SGVulkanite");
   private static final String fWlLjVgbpt = "builderb0y.bigglobe.chunkgen.BigGlobeScriptedChunkGenerator";
   private final Object generator;
   private final Object layer;
   private final Object fMJQCuQcjF;
   private final MethodHandle newColumn;
   private final MethodHandle fcrYbYOYPy;
   private final MethodHandle fvzMKOhuSb;
   private final MethodHandle ffqqmgUuOf;
   private final MethodHandle fRSSxHDQzl;
   private final Field fuikZRXKVo;
   private final Field fYPvKdoURe;
   private final Field fyYSJjrUgp;
   private final @Nullable Class<?> fixedProvider;
   private final @Nullable MethodHandle fixedState;
   private final @Nullable MethodHandle stateAt;
   private final Object fGooKbKeYg;
   private final MethodHandle frxmJGykhI;
   private final Field fVVOKGndZV;
   private final Object @Nullable [] colorScripts;
   private final @Nullable MethodHandle colorOf;
   private final @Nullable Object paletteValue;
   private final @Nullable Object foliageValue;
   private final @Nullable MethodHandle valueOf;
   private final boolean fUvYzZsAPy;
   private final @Nullable MethodHandle valueByName;
   private final @Nullable Method valueNames;
   private volatile @Nullable Object @Nullable [] names;
   private volatile boolean unreadable;
   private final Map<Object, Optional<ResourceLocation>> fpOiUuJTay = new ConcurrentHashMap<>();
   private final Map<Long, Double> fzPmuPLVYl = Collections.synchronizedMap(new LinkedHashMap<Long, Double>(1024, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<Long, Double> var1) {
         return this.size() > 16384;
      }
   });
   private final AtomicBoolean fxVdKxHhua = new AtomicBoolean();

   private CAKGmWoCPK(ChunkGenerator var1) throws ReflectiveOperationException {
      Class var2 = var1.getClass();
      ClassLoader var3 = var2.getClassLoader();
      Lookup var4 = MethodHandles.publicLookup();
      this.generator = var1;
      this.layer = ((Holder)var2.getField("layer").get(var1)).m_203334_();
      Class var5 = mHwOkEVuWZ(var3, "builderb0y.bigglobe.columns.ScriptedColumn", "builderb0y.bigglobe.columns.scripted.ScriptedColumn");
      Class var6 = Class.forName(var5.getName() + "$ColumnUsage", true, var3);
      Class var7 = Class.forName("builderb0y.bigglobe.chunkgen.scripted.BlockSegmentList", true, var3);
      this.fMJQCuQcjF = var6.getField("RAW_GENERATION").get(null);

      Method var8;
      try {
         var8 = var6.getMethod("voxyHints", int.class);
      } catch (NoSuchMethodException var31) {
         var8 = var6.getMethod("builtinLodHints", int.class);
      }

      this.fcrYbYOYPy = var4.unreflect(var8);
      Method var9 = null;

      for (Method var13 : var2.getMethods()) {
         if (var13.getName().equals("newColumn") && var13.getParameterCount() == 4) {
            var9 = var13;
         }
      }

      this.newColumn = var4.unreflect(var9);
      Class var35 = mHwOkEVuWZ(var3, "builderb0y.bigglobe.chunkgen.scripted.TerrainLayer", "builderb0y.bigglobe.chunkgen.scripted.Layer");
      this.fvzMKOhuSb = var4.unreflect(var35.getMethod("emitSegments", var5, var5, var5, var5, var7));
      this.ffqqmgUuOf = var4.unreflect(var35.getMethod("emitSegments", var5, var7));
      this.fRSSxHDQzl = var4.unreflectConstructor(var7.getConstructor(int.class, int.class));
      Class var36 = Class.forName("builderb0y.bigglobe.chunkgen.scripted.BlockSegmentList$LitSegment", true, var3);
      this.fuikZRXKVo = var36.getField("value");
      this.fYPvKdoURe = var36.getField("minY");
      this.fyYSJjrUgp = var36.getField("maxY");
      Object var37 = null;
      MethodHandle var39 = null;
      MethodHandle var14 = null;

      try {
         var37 = Class.forName("builderb0y.bigglobe.chunkgen.scripted.BlockSegmentList$FixedBlockStateProvider", true, var3);
         var39 = var4.unreflect(var36.getMethod("getFixedBlockState"));
         var14 = var4.unreflect(var36.getMethod("getBlockState", var5, int.class));
      } catch (ClassNotFoundException var30) {
         var37 = null;
      }

      this.fixedProvider = (Class<?>)var37;
      this.fixedState = var39;
      this.stateAt = var14;
      BiomeSource var15 = var1.m_62218_();
      this.fGooKbKeYg = var15.getClass().getField("script").get(var15);
      Method var16 = null;

      for (Method var20 : this.fGooKbKeYg.getClass().getMethods()) {
         if (var20.getName().equals("get") && var20.getParameterCount() == 2) {
            var16 = var20;
         }
      }

      this.frxmJGykhI = var4.unreflect(var16);
      this.fVVOKGndZV = var16.getReturnType().getField("entry");

      Object var40;
      try {
         var40 = var2.getField("colors").get(var1);
      } catch (NoSuchFieldException var34) {
         Object var42 = var2.getField("game_mechanics").get(var1);
         var40 = var42 == null ? null : var42.getClass().getMethod("colors").invoke(var42);
      }

      Object[] var41 = null;
      MethodHandle var43 = null;
      if (var40 != null) {
         var41 = new Object[]{
            var40.getClass().getMethod("grass").invoke(var40),
            var40.getClass().getMethod("foliage").invoke(var40),
            var40.getClass().getMethod("water").invoke(var40)
         };

         for (Object var23 : var41) {
            if (var23 != null) {
               var43 = var4.unreflect(var23.getClass().getMethod("getColor", var5, int.class));
            }
         }
      }

      this.colorScripts = var41;
      this.colorOf = var43;
      Object var45 = null;
      Object var46 = null;
      MethodHandle var47 = null;
      boolean var48 = false;

      try {
         Object var24 = var2.getField("columnEntryRegistry").get(var1);
         Map var25 = (Map)var5.getMethod("getColumnValues", var24.getClass()).invoke(null, var24);

         for (Object var27 : var25.values()) {
            String var28 = String.valueOf(var27.getClass().getMethod("id").invoke(var27));
            if (var28.equals("bigglobe:overworld/wood_palette") || var28.equals("bigglobe:overworld/foliage_feature")) {
               var45 = var27;
               var48 = var28.endsWith("foliage_feature");
               var47 = var4.unreflect(var27.getClass().getMethod("get", var5, int.class));
            } else if (var28.equals("bigglobe:overworld/foliage")) {
               var46 = var27;
            }
         }
      } catch (NoSuchMethodException var32) {
         var45 = null;
      } catch (ReflectiveOperationException | RuntimeException var33) {
         fOycQEjLgx.info("SGVK D0117 {}", var33.toString());
         var45 = null;
      }

      MethodHandle var49 = null;
      Method var50 = null;
      if (var45 == null) {
         try {
            Class var51 = Class.forName("builderb0y.bigglobe.columns.scripted.ColumnValueHolder", true, var3);
            if (var51.isAssignableFrom(var5)) {
               var49 = var4.unreflect(var51.getMethod("getColumnValue", String.class, int.class));
               var50 = var51.getMethod("getColumnValues");
               var45 = "by name";
               var48 = true;
            }
         } catch (ReflectiveOperationException | RuntimeException var29) {
            var49 = null;
         }
      }

      this.valueByName = var49;
      this.valueNames = var50;
      if (var45 == null) {
         fOycQEjLgx.info("SGVulkanite: Big globe has no tree kind column value, its trees are learned per biome");
      }

      this.paletteValue = var45;
      this.foliageValue = var45 == null ? null : var46;
      this.valueOf = var45 == null ? null : var47;
      this.fUvYzZsAPy = var48;
   }

   CAKGmWoCPK.@Nullable NIhcJTKAUB treeAt(LevelHeightAccessor var1, int var2, int var3) throws Throwable {
      List var4 = this.surfaced(var1, var2, var3, var1.m_141937_(), var1.m_151558_() - 1);
      CAKGmWoCPK.NrMJNTZDAH var5 = null;

      for (CAKGmWoCPK.NrMJNTZDAH var7 : var4) {
         if (!var7.state().m_60795_()) {
            var5 = var7;
         }
      }

      if (var5 != null && var5.state().m_60819_().m_76178_()) {
         Object var8 = (Object)this.newColumn
            .invoke(
               (Object)this.generator, (LevelHeightAccessor)var1, (int)var2, (int)var3, (Object)(Object)this.fcrYbYOYPy.invoke((Object)this.fMJQCuQcjF, (int)0)
            );
         CAKGmWoCPK.NZRmoNkYHm var9 = this.tree(var1, var8, var2, var3, var5.max() + 1);
         return var9 == null ? null : new CAKGmWoCPK.NIhcJTKAUB(var9, var5.state());
      } else {
         return null;
      }
   }

   boolean readsTrees() {
      return this.paletteValue != null;
   }

   private CAKGmWoCPK.@Nullable NZRmoNkYHm tree(LevelHeightAccessor var1, Object var2, int var3, int var4, int var5) throws Throwable {
      if (this.paletteValue != null && !this.unreadable) {
         Object var6 = this.paletteValue;
         Object var7 = this.foliageValue;
         if (this.valueByName != null) {
            Object[] var8 = this.names;
            if (var8 == null) {
               var8 = this.names = this.mAzgYYYBFe(var2);
            }

            if (var8[0] == null) {
               return null;
            }

            var6 = var8[0];
            var7 = var8[1];
         }

         double var16;
         if (this.valueByName != null) {
            long var10 = (long)(var3 >> 4) << 32 | var4 >> 4 & 4294967295L;
            Double var12 = this.fzPmuPLVYl.get(var10);
            if (var12 == null) {
               Object var13 = (Object)this.newColumn
                  .invoke(
                     (Object)this.generator,
                     (LevelHeightAccessor)var1,
                     (int)(var3 & -16 | 8),
                     (int)(var4 & -16 | 8),
                     (Object)(Object)this.fcrYbYOYPy.invoke((Object)this.fMJQCuQcjF, (int)0)
                  );
               var12 = var7 != null && this.read(var7, var13, var5) instanceof Number var14 ? var14.doubleValue() : 0.0;
               this.fzPmuPLVYl.put(var10, var12);
            }

            var16 = var12;
         } else {
            var16 = var7 != null && this.read(var7, var2, var5) instanceof Number var17 ? var17.doubleValue() : 0.0;
         }

         double var18 = this.fUvYzZsAPy ? Math.exp(var16 * 6.0 * Math.log(2.0)) : (var16 > 0.0 ? 4.0 : 0.0);
         if (var18 <= 0.0) {
            return null;
         }

         Object var19 = (Object)this.newColumn
            .invoke(
               (Object)this.generator, (LevelHeightAccessor)var1, (int)var3, (int)var4, (Object)(Object)this.fcrYbYOYPy.invoke((Object)this.fMJQCuQcjF, (int)0)
            );
         if (this.valueByName == null || !Boolean.TRUE.equals(this.read(this.names[2], var19, var5)) && this.read(this.names[3], var19, var5) == null) {
            Object var20 = this.read(var6, var19, var5);
            if (var20 == null) {
               return null;
            }

            ResourceLocation var21 = this.fpOiUuJTay.computeIfAbsent(var20, CAKGmWoCPK::mCwGhffdlT).orElse(null);
            return var21 == null ? null : new CAKGmWoCPK.NZRmoNkYHm(var21, var18);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private @Nullable Object read(Object var1, Object var2, int var3) {
      try {
         return this.valueByName != null
            ? (Object)this.valueByName.invoke((Object)var2, (String)((String)var1), (int)var3)
            : (Object)this.valueOf.invoke((Object)var1, (Object)var2, (int)var3);
      } catch (Throwable var5) {
         if (!this.unreadable) {
            this.unreadable = true;
            fOycQEjLgx.info("SGVK D0117 {}", var5.toString());
         }

         return null;
      }
   }

   private Object[] mAzgYYYBFe(Object var1) {
      Object[] var2 = new Object[4];

      try {
         for (Object var4 : (List)this.valueNames.invoke(var1)) {
            String var5 = String.valueOf(var4.getClass().getMethod("name").invoke(var4));
            if (var5.endsWith("overworld/foliage_feature")) {
               var2[0] = var5;
            } else if (var5.endsWith("overworld/foliage")) {
               var2[1] = var5;
            } else if (var5.endsWith("overworld/in_river")) {
               var2[2] = var5;
            } else if (var5.endsWith("overworld/lake_surface_states")) {
               var2[3] = var5;
            }
         }
      } catch (ReflectiveOperationException | RuntimeException var6) {
         var2[0] = null;
      }

      if (var2[0] == null || var2[2] == null || var2[3] == null) {
         fOycQEjLgx.info("SGVulkanite: Big globe has no tree kind column value, its trees are learned per biome");
         var2[0] = null;
      }

      return var2;
   }

   private static Optional<ResourceLocation> mCwGhffdlT(Object var0) {
      try {
         try {
            if (var0.getClass().getField("entry").get(var0) instanceof Holder var1) {
               var0 = var1;
            }
         } catch (NoSuchFieldException var5) {
         }

         Object var7 = var0 instanceof Holder var8 ? var8.m_203334_() : var0;
         Field var9 = null;

         try {
            var9 = var7.getClass().getField("features");
         } catch (NoSuchFieldException var4) {
         }

         if (var9 != null) {
            var0 = ((Map)var9.get(var7)).get("natural_surface");
         }

         if (var0 instanceof Holder var3) {
            return var3.m_203543_().map(var0x -> var0x.m_135782_());
         }
      } catch (ReflectiveOperationException | RuntimeException var6) {
      }

      return Optional.empty();
   }

   private static Class<?> mHwOkEVuWZ(ClassLoader var0, String... var1) throws ClassNotFoundException {
      ClassNotFoundException var2 = null;

      for (String var6 : var1) {
         try {
            return Class.forName(var6, true, var0);
         } catch (ClassNotFoundException var8) {
            var2 = var8;
         }
      }

      throw var2;
   }

   static @Nullable CAKGmWoCPK of(ChunkGenerator var0) {
      if (!var0.getClass().getName().equals("builderb0y.bigglobe.chunkgen.BigGlobeScriptedChunkGenerator")) {
         return null;
      }

      try {
         return new CAKGmWoCPK(var0);
      } catch (ReflectiveOperationException | RuntimeException | LinkageError var2) {
         fOycQEjLgx.warn("SGVulkanite could not read big globe columns, heights only", var2);
         return null;
      }
   }

   boolean tile(LevelHeightAccessor var1, int var2, int var3, int var4, int var5, int var6, CAKGmWoCPK.NNrOvdzaYX var7, CAKGmWoCPK.NseLXAKrVn var8) {
      try {
         byte var9 = 33;
         Object var10 = (Object)this.fcrYbYOYPy.invoke((Object)this.fMJQCuQcjF, (int)Integer.numberOfTrailingZeros(var4));
         Object[] var11 = new Object[var9 * var9];

         for (int var12 = 0; var12 < var9; var12++) {
            for (int var13 = 0; var13 < var9; var13++) {
               var11[var12 * var9 + var13] = (Object)this.newColumn
                  .invoke(
                     (Object)this.generator,
                     (LevelHeightAccessor)var1,
                     (int)(var2 + var13 * var4 + (var4 >> 1)),
                     (int)(var3 + var12 * var4 + (var4 >> 1)),
                     (Object)var10
                  );
            }
         }

         for (int var28 = 0; var28 < 32; var28++) {
            if (Thread.currentThread().isInterrupted()) {
               return false;
            }

            for (int var29 = 0; var29 < 32; var29++) {
               int var14 = var28 * var9 + var29;
               Object var15 = (Object)this.fRSSxHDQzl.invoke((int)var5, (int)(var6 - 1));
               this.fvzMKOhuSb
                  .invoke(
                     (Object)this.layer,
                     (Object)var11[var14],
                     (Object)var11[var14 + 1],
                     (Object)var11[var14 + var9],
                     (Object)var11[var14 + var9 + 1],
                     (Object)var15
                  );
               List var16 = this.mjMqQLwnXs((List<?>)var15, var11[var14]);
               int var17 = var5;
               BlockState var18 = null;
               boolean var19 = false;
               boolean var20 = false;

               for (CAKGmWoCPK.NrMJNTZDAH var22 : var16) {
                  BlockState var23 = var22.state;
                  if (!var23.m_60795_()) {
                     var17 = var22.max + 1;
                     var18 = var23;
                     var20 = var19;
                  } else {
                     var19 = var18 != null;
                  }
               }

               Holder var30 = (Holder)this.fVVOKGndZV.get((Object)this.frxmJGykhI.invoke((Object)this.fGooKbKeYg, (Object)var11[var14], (int)var17));
               long var31 = this.mxWzIeAChp(var11[var14], var17);

               for (CAKGmWoCPK.NrMJNTZDAH var25 : var16) {
                  var7.add(var28 << 5 | var29, var25.min, var25.max + 1, var25.state, var30, var31);
               }

               if (var18 != null) {
                  var8.done(
                     var28 << 5 | var29,
                     var17,
                     var18,
                     var30,
                     var31,
                     var20,
                     this.tree(var1, var11[var14], var2 + var29 * var4 + (var4 >> 1), var3 + var28 * var4 + (var4 >> 1), var17)
                  );
               }
            }
         }

         return true;
      } catch (Error var26) {
         throw var26;
      } catch (Throwable var27) {
         if (this.fxVdKxHhua.compareAndSet(false, true)) {
            fOycQEjLgx.warn("SGVulkanite could not read a big globe column", var27);
         }

         return false;
      }
   }

   private List<CAKGmWoCPK.NrMJNTZDAH> mjMqQLwnXs(List<?> var1, Object var2) throws Throwable {
      ArrayList var3 = new ArrayList(var1.size());

      for (Object var5 : var1) {
         int var6 = this.fYPvKdoURe.getInt(var5);
         int var7 = this.fyYSJjrUgp.getInt(var5);
         Object var8 = this.fuikZRXKVo.get(var5);
         if (var8 instanceof BlockState var9) {
            var3.add(new CAKGmWoCPK.NrMJNTZDAH(var6, var7, var9));
         } else if (this.fixedProvider.isInstance(var8)) {
            var3.add(new CAKGmWoCPK.NrMJNTZDAH(var6, var7, (BlockState)this.fixedState.invoke((Object)var5)));
         } else {
            int var10 = var6;
            BlockState var11 = (BlockState)this.stateAt.invoke((Object)var5, (Object)var2, (int)var6);

            for (int var12 = var6 + 1; var12 <= var7; var12++) {
               BlockState var13 = (BlockState)this.stateAt.invoke((Object)var5, (Object)var2, (int)var12);
               if (var13 != var11) {
                  var3.add(new CAKGmWoCPK.NrMJNTZDAH(var10, var12 - 1, var11));
                  var10 = var12;
                  var11 = var13;
               }
            }

            var3.add(new CAKGmWoCPK.NrMJNTZDAH(var10, var7, var11));
         }
      }

      return var3;
   }

   private long mxWzIeAChp(Object var1, int var2) throws Throwable {
      if (this.colorScripts == null) {
         return -1L;
      }

      long var3 = 0L;

      for (int var5 = 0; var5 < 3; var5++) {
         int var6 = this.colorScripts[var5] == null ? 0 : (int)this.colorOf.invoke((Object)this.colorScripts[var5], (Object)var1, (int)var2);
         var3 |= (long)((var6 >> 17 & 127) << 14 | (var6 >> 9 & 127) << 7 | var6 >> 1 & 127) << 21 * var5;
      }

      return var3;
   }

   static int color(long var0, int var2) {
      int var3 = (int)(var0 >>> 21 * var2) & 2097151;
      return 0xFF000000 | (var3 >> 14 & 127) << 17 | (var3 >> 7 & 127) << 9 | (var3 & 127) << 1;
   }

   CAKGmWoCPK.NwHnqMFZfR ground(LevelHeightAccessor var1, int var2, int var3, int var4, int var5) {
      try {
         Object var6 = (Object)this.newColumn
            .invoke(
               (Object)this.generator, (LevelHeightAccessor)var1, (int)var2, (int)var3, (Object)(Object)this.fcrYbYOYPy.invoke((Object)this.fMJQCuQcjF, (int)0)
            );
         Object var7 = (Object)this.fRSSxHDQzl.invoke((int)var4, (int)(var5 - 1));
         this.ffqqmgUuOf.invoke((Object)this.layer, (Object)var6, (Object)var7);
         int var8 = Integer.MIN_VALUE;
         BlockState var9 = null;

         for (CAKGmWoCPK.NrMJNTZDAH var11 : this.mjMqQLwnXs((List<?>)var7, var6)) {
            BlockState var12 = var11.state;
            if (var12.m_60795_()) {
               if (var9 != null) {
                  break;
               }
            } else {
               var8 = var11.max + 1;
               var9 = var12;
            }
         }

         return var9 != null && var9.m_60819_().m_76178_()
            ? new CAKGmWoCPK.NwHnqMFZfR(
               var8, (Holder<Biome>)this.fVVOKGndZV.get((Object)this.frxmJGykhI.invoke((Object)this.fGooKbKeYg, (Object)var6, (int)var8))
            )
            : new CAKGmWoCPK.NwHnqMFZfR(Integer.MIN_VALUE, null);
      } catch (Error var13) {
         throw var13;
      } catch (Throwable var14) {
         return new CAKGmWoCPK.NwHnqMFZfR(Integer.MIN_VALUE, null);
      }
   }

   List<CAKGmWoCPK.NrMJNTZDAH>[] chunk(LevelHeightAccessor var1, int var2, int var3, int var4, int var5) {
      List[] var6 = new List[256];

      try {
         Object var7 = (Object)this.fcrYbYOYPy.invoke((Object)this.fMJQCuQcjF, (int)0);
         Object[] var15 = new Object[289];

         for (int var9 = 0; var9 < 17; var9++) {
            for (int var10 = 0; var10 < 17; var10++) {
               var15[var9 * 17 + var10] = (Object)this.newColumn
                  .invoke((Object)this.generator, (LevelHeightAccessor)var1, (int)(var2 << 4 | var10), (int)(var3 << 4 | var9), (Object)var7);
            }
         }

         for (int var16 = 0; var16 < 16; var16++) {
            for (int var17 = 0; var17 < 16; var17++) {
               int var11 = var16 * 17 + var17;
               Object var12 = (Object)this.fRSSxHDQzl.invoke((int)var4, (int)(var5 - 1));
               this.fvzMKOhuSb
                  .invoke(
                     (Object)this.layer, (Object)var15[var11], (Object)var15[var11 + 1], (Object)var15[var11 + 17], (Object)var15[var11 + 18], (Object)var12
                  );
               var6[var16 << 4 | var17] = this.mjMqQLwnXs((List<?>)var12, var15[var11]);
            }
         }
      } catch (Error var13) {
         throw var13;
      } catch (Throwable var14) {
         for (int var8 = 0; var8 < 256; var8++) {
            if (var6[var8] == null) {
               var6[var8] = List.of();
            }
         }
      }

      return var6;
   }

   List<CAKGmWoCPK.NrMJNTZDAH> surfaced(LevelHeightAccessor var1, int var2, int var3, int var4, int var5) {
      try {
         Object var6 = (Object)this.fcrYbYOYPy.invoke((Object)this.fMJQCuQcjF, (int)0);
         Object var7 = (Object)this.newColumn.invoke((Object)this.generator, (LevelHeightAccessor)var1, (int)var2, (int)var3, (Object)var6);
         Object var8 = (Object)this.fRSSxHDQzl.invoke((int)var4, (int)(var5 - 1));
         this.fvzMKOhuSb
            .invoke(
               (Object)this.layer,
               (Object)var7,
               (Object)(Object)this.newColumn.invoke((Object)this.generator, (LevelHeightAccessor)var1, (int)(var2 + 1), (int)var3, (Object)var6),
               (Object)(Object)this.newColumn.invoke((Object)this.generator, (LevelHeightAccessor)var1, (int)var2, (int)(var3 + 1), (Object)var6),
               (Object)(Object)this.newColumn.invoke((Object)this.generator, (LevelHeightAccessor)var1, (int)(var2 + 1), (int)(var3 + 1), (Object)var6),
               (Object)var8
            );
         return this.mjMqQLwnXs((List<?>)var8, var7);
      } catch (Error var9) {
         throw var9;
      } catch (Throwable var10) {
         return List.of();
      }
   }

   List<CAKGmWoCPK.NrMJNTZDAH> column(LevelHeightAccessor var1, int var2, int var3, int var4, int var5) {
      try {
         Object var6 = (Object)this.newColumn
            .invoke(
               (Object)this.generator, (LevelHeightAccessor)var1, (int)var2, (int)var3, (Object)(Object)this.fcrYbYOYPy.invoke((Object)this.fMJQCuQcjF, (int)0)
            );
         Object var7 = (Object)this.fRSSxHDQzl.invoke((int)var4, (int)(var5 - 1));
         this.ffqqmgUuOf.invoke((Object)this.layer, (Object)var6, (Object)var7);
         return this.mjMqQLwnXs((List<?>)var7, var6);
      } catch (Error var8) {
         throw var8;
      } catch (Throwable var9) {
         return List.of();
      }
   }

   record NIhcJTKAUB(CAKGmWoCPK.NZRmoNkYHm tree, BlockState ground) {
   }

   interface NNrOvdzaYX {
      void add(int var1, int var2, int var3, BlockState var4, Holder<Biome> var5, long var6);
   }

   record NZRmoNkYHm(ResourceLocation feature, double tries) {
   }

   record NrMJNTZDAH(int min, int max, BlockState state) {
   }

   interface NseLXAKrVn {
      void done(int var1, int var2, BlockState var3, Holder<Biome> var4, long var5, boolean var7, CAKGmWoCPK.@Nullable NZRmoNkYHm var8);
   }

   record NwHnqMFZfR(int top, @Nullable Holder<Biome> biome) {
   }
}
