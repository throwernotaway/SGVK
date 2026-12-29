package mobius.sgvulkanite.pc9507663;

import it.unimi.dsi.fastutil.booleans.BooleanArrayList;
import it.unimi.dsi.fastutil.bytes.ByteArrayList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.mixin.CompatMixins;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.model.geom.builders.UVPair;
import net.minecraft.client.renderer.block.BlockStateModelSet;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.geometry.BakedQuad.MaterialInfo;
import net.minecraft.client.resources.model.sprite.Material.Baked;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.Direction.AxisDirection;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.util.Util.OS;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

public final class CNFwdzIlkO implements CMTbfRszSn, BlockIds {
   public static final int MAX_MODELS = 16384;
   public static final int GPU_INTS = 12;
   public static final int FLOW_DIRECTIONS = 32;
   public static final int FLAG_OCCLUDER = 1;
   public static final int FLAG_TRANSLUCENT = 2;
   public static final int FLAG_EMPTY = 4;
   public static final int FLAG_FULL_FACE_SHIFT = 3;
   public static final int FLAG_WATER = 512;
   public static final int FLAG_GLASS = 1024;
   public static final int FLAG_LEAVES = 2048;
   public static final int FLAG_CAPS_WATER = 4096;
   public static final int FLAG_FLUID = 8192;
   public static final int FLAG_SHADES = 16384;
   public static final int TINT_NONE = 0;
   public static final int TINT_GRASS = 1;
   public static final int TINT_FOLIAGE = 2;
   public static final int TINT_DRY_FOLIAGE = 3;
   public static final int TINT_WATER = 4;
   public static final int TINT_CONSTANT = 5;
   public static final int TINT_CUSTOM = 6;
   private static final Direction[] fEEiDhnvij = new Direction[]{
      Direction.DOWN, Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST
   };
   private static final Direction[] fJgQnRXXEM = new Direction[]{
      Direction.DOWN, Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, null
   };
   private final ConcurrentHashMap<BlockState, Integer> ferNwKyKFC = new ConcurrentHashMap<>();
   private final int[] flxdsLpwla = new int[16384];
   private final BlockState[] fXLtivOQam = new BlockState[16384];
   private final int[] gpu = new int[196608];
   private final int[] layers = new int[16384];
   private final int[] fgUJQcoKwi = new int[16384];
   private final int[] fUKtnEwaig = new int[16384];
   private final int[] fnPjPXGUoE = new int[16384];
   private final byte[] fFPIZxsTPL = new byte[16384];
   private final int[] fkiCoHfdLI = new int[16384];
   private final ConcurrentHashMap<Long, Integer> frWSdiEfxO = new ConcurrentHashMap<>();
   private final int[] fcSPDrwIGx = new int[16384];
   private final int[] fudGtGuYQC = new int[16384];
   private int fqPihhgZIV = -1;
   private int fxzhxzJuis = -1;
   public static final int GPU_FLUID_CORNERS = 128;
   public static final int GPU_FLUID = 4096;
   public static final int GPU_GEOMETRY = 8192;
   public static final int GPU_ENTITY_QUADS = 16384;
   private static final int fcCbEykyGi = 2048;
   private volatile boolean foLCDmPApD;
   private static final int fNNrxfgBEL = 77;
   private final CAbkHtDDTE tiles;
   private final ModelManager models;
   private final BlockColors fcZBNbqgSG;
   private final CwKcdSGZiI ffaubaTwmL = new CwKcdSGZiI();
   private volatile int count = 1;
   private volatile int fTnHhecnjO = -1;
   private int fdydEDaQyK = 0;
   private int fTzzYwTBZv = 1;
   private int flizcADAit;
   public static final int GEOMETRY_INTS = 16;
   public static final int GEOMETRY_HEADER = 16384;
   public static final int ENTITY_TEXELS = 1048576;
   public static final int GEOMETRY_QUADS = 1064960;
   public static final boolean GEOMETRY = !"false".equals(System.getProperty("sgvulkanite.geometry"));
   private final int[] fNwxZkAeyQ = new int[16384];
   private final int[] fnZQtTQzjB = new int[16384];
   private final int[] faajkyPHJB = new int[16384];
   private final IntArrayList fZxXQwHDhU = new IntArrayList();
   private final HashMap<CNFwdzIlkO.NpFVRpbKWz, Integer> fvWWfWUwdC = new HashMap<>();
   private final List<BakedQuad> ftXwjFTVpE = new ArrayList<>();
   private final List<CXPJdaJLNv.NBEVrXIKga> fIYdAisfIA = new ArrayList<>();
   private final CXPJdaJLNv fqUpiLrUgD = new CXPJdaJLNv();
   private final IntArrayList fnWpLHPlBt = new IntArrayList();
   private final BooleanArrayList fIapdXLWza = new BooleanArrayList();
   private boolean fEWkKYqswA;
   private final byte[] fvcAxCcYYI = new byte[16384];
   private final LongArrayList ftkpSLfCLt = new LongArrayList();
   private final ByteArrayList fjWzEsNfli = new ByteArrayList();
   private static final boolean fKUGJFMLrQ = Boolean.getBoolean("sgvulkanite.modelinner");
   private static final boolean fIrgZpFGkJ = CompatMixins.on("sodium", "sodium");
   private static final boolean fJbqrgbicb = !"false".equals(System.getProperty("sgvulkanite.modelpairs"));
   private final ConcurrentHashMap<BlockState, Object> fCeyCsanvB = new ConcurrentHashMap<>();
   private int fUJFemcmqY;
   private volatile CNFwdzIlkO.NPywkuYEZK fqWbRMTjpM = new CNFwdzIlkO.NPywkuYEZK(1, new int[0], 0);
   private final CopyOnWriteArrayList<CNFwdzIlkO.NEpKPprOYn> fVWaOaqpGW = new CopyOnWriteArrayList<>();
   private int fZnCHwbrqC = -1;
   private int febTwJiYJX = -1;
   private static final int fCpSQdwDyC = 1024;
   private static final Set<String> ftHbwUTmjr = System.getProperty("sgvulkanite.onlyblocks") == null
      ? null
      : Set.of(System.getProperty("sgvulkanite.onlyblocks").split(","));
   private final Map<Block, List<BlockState>> fFGDCjgVZs = new IdentityHashMap<>();
   private int fViUtBQHbe;
   private final HashMap<CNFwdzIlkO.NpFVRpbKWz, Integer> fbkAcpIHVt = new HashMap<>();
   private final CwKcdSGZiI ficHMYOPpe = new CwKcdSGZiI();
   private static final boolean fQQDPxYaBV = Boolean.getBoolean("sgvulkanite.novariants");

   public boolean cuts(int var1, int var2, boolean var3) {
      int var4 = this.gpu[var1 * 12 + var2];
      return (var4 & 2097152) != 0 || var3 && (var4 & 16777216) != 0;
   }

   public CNFwdzIlkO(Minecraft var1, CAbkHtDDTE var2) {
      this.models = var1.getModelManager();
      this.fcZBNbqgSG = var1.getBlockColors();
      this.tiles = var2;
      this.flxdsLpwla[0] = 4;
   }

   @Override
   public int idFor(BlockState var1) {
      Integer var2 = this.ferNwKyKFC.get(var1);
      return var2 != null ? var2 : this.mGLfzvXuje(var1);
   }

   public @Nullable BlockState stateOf(int var1) {
      return var1 > 0 && var1 < 16384 ? this.fXLtivOQam[var1] : null;
   }

   public synchronized String idsByBlock(int var1) {
      HashMap var2 = new HashMap();

      for (int var3 = 1; var3 < this.count; var3++) {
         if (this.fXLtivOQam[var3] != null) {
            var2.merge(this.fXLtivOQam[var3].getBlock(), 1, Integer::sum);
         }
      }

      StringBuilder var4 = new StringBuilder(
         this.count
            + " ids, "
            + this.flizcADAit
            + " states w/o one, "
            + this.fViUtBQHbe
            + " w/ the id of another state, "
            + this.fbkAcpIHVt.size()
            + " looks, "
            + this.ferNwKyKFC.size()
            + " states:"
      );
      var2.entrySet()
         .stream()
         .sorted((var0, var1x) -> (Integer)var1x.getValue() - (Integer)var0.getValue())
         .limit(var1)
         .forEach(var1x -> var4.append(' ').append(BuiltInRegistries.BLOCK.getKey((Block)var1x.getKey()).getPath()).append('=').append(var1x.getValue()));
      return var4.toString();
   }

   public int flags(int var1) {
      return this.flxdsLpwla[var1];
   }

   @Override
   public boolean isEmpty(int var1) {
      return (this.flxdsLpwla[var1] & 4) != 0;
   }

   @Override
   public boolean isOccluder(int var1) {
      return (this.flxdsLpwla[var1] & 1) != 0;
   }

   @Override
   public boolean shadesCorners(int var1) {
      return (this.flxdsLpwla[var1] & 16384) != 0;
   }

   @Override
   public boolean isLeaves(int var1) {
      return (this.flxdsLpwla[var1] & 2048) != 0;
   }

   @Override
   public boolean isGlass(int var1) {
      return (this.flxdsLpwla[var1] & 1024) != 0;
   }

   @Override
   public boolean capsWater(int var1) {
      return (this.flxdsLpwla[var1] & 4096) != 0;
   }

   @Override
   public boolean isTranslucent(int var1) {
      return (this.flxdsLpwla[var1] & 2) != 0;
   }

   @Override
   public int layer(int var1) {
      return this.layers[var1];
   }

   @Override
   public boolean hasLayer(int var1, int var2) {
      int var3 = this.layers[var1];
      return var3 != 0 && (this.gpu[var3 * 12 + var2] & 4194304) != 0;
   }

   public int layerOf(int var1) {
      return this.fgUJQcoKwi[var1];
   }

   @Override
   public int innerLeaves(int var1) {
      return this.fUKtnEwaig[var1];
   }

   public int innerOf(int var1) {
      return this.fnPjPXGUoE[var1];
   }

   @Override
   public int fluidAmount(int var1) {
      return this.fFPIZxsTPL[var1];
   }

   @Override
   public int fluidKind(int var1) {
      return this.fkiCoHfdLI[var1];
   }

   @Override
   public int flowOf(int var1) {
      return this.fcSPDrwIGx[var1];
   }

   public int fluidVariants() {
      return this.frWSdiEfxO.size();
   }

   @Override
   public int flowKey(int var1) {
      return this.fudGtGuYQC[var1];
   }

   @Override
   public int fluidVariant(int var1, int var2, int var3) {
      if (var1 > 0 && this.fFPIZxsTPL[var1] != 0 && this.fcSPDrwIGx[var1] == 0 && (this.flxdsLpwla[var1] & 8192) != 0) {
         long var4 = (long)var1 << 32 | (long)var2 << 6 | var3;
         Integer var6 = this.frWSdiEfxO.get(var4);
         return var6 != null ? var6 : this.mNoMkPRMMW(var1, var2, var3, var4);
      } else {
         return var1;
      }
   }

   private synchronized int mNoMkPRMMW(int var1, int var2, int var3, long var4) {
      Integer var6 = this.frWSdiEfxO.get(var4);
      if (var6 != null) {
         return var6;
      }

      BlockState var7 = this.fXLtivOQam[var1];
      if (var7 != null && this.count < 14336) {
         int var8 = this.count;
         this.fqPihhgZIV = var3 >= 32 ? -1 : var3;
         this.fxzhxzJuis = var2;

         int var9;
         try {
            var9 = this.mcZkeipBJl(var7, var8);
         } catch (RuntimeException var15) {
            SGVulkanite.LOGGER.warn("Could not bake the flowing top of {}", var7, var15);
            return var1;
         } finally {
            this.fqPihhgZIV = -1;
            this.fxzhxzJuis = -1;
         }

         this.count = var8 + var9;
         this.fdydEDaQyK = Math.min(this.fdydEDaQyK, var8);
         this.fTzzYwTBZv = Math.max(this.fTzzYwTBZv, var8 + var9);
         this.fXLtivOQam[var8] = var7;
         this.fcSPDrwIGx[var8] = var1;
         this.fudGtGuYQC[var8] = var2 << 6 | var3;
         this.frWSdiEfxO.put(var4, var8);
         this.mMnAYQKWGj();
         return var8;
      } else {
         if (!this.foLCDmPApD) {
            this.foLCDmPApD = true;
            SGVulkanite.LOGGER.info("SGVK D0086 {}", this.frWSdiEfxO.size());
         }

         return var1;
      }
   }

   public boolean isCrossed(int var1) {
      return (this.gpu[var1 * 12 + 9] & 32) != 0;
   }

   @Override
   public boolean hasFace(int var1, int var2) {
      return (this.gpu[var1 * 12 + var2] & 4194304) != 0;
   }

   @Override
   public boolean isFullFace(int var1, int var2) {
      return (this.flxdsLpwla[var1] >> 3 + var2 & 1) != 0;
   }

   @Override
   public boolean isSolidFace(int var1, int var2) {
      int var3 = this.gpu[var1 * 12 + var2];
      return this.isFullFace(var1, var2) && (var3 & 2097152) == 0 && (var3 >> 16 & 31) == 0;
   }

   @Override
   public boolean biomeTinted(int var1) {
      int var2 = this.gpu[var1 * 12 + 9] & 7;
      return var2 >= 1 && var2 <= 4 || var2 == 6;
   }

   @Override
   public int tintTable(int var1) {
      int var2 = this.gpu[var1 * 12 + 9] & 7;
      if (var2 >= 1 && var2 <= 4) {
         return var2 - 1;
      }

      int var3 = this.gpu[var1 * 12 + 10];
      return var2 == 6 && var3 >= 0 ? 4 + Math.min(var3, 7) : -1;
   }

   @Override
   public boolean containsWater(int var1) {
      return (this.flxdsLpwla[var1] & 512) != 0;
   }

   @Override
   public boolean isFluid(int var1) {
      return (this.flxdsLpwla[var1] & 8192) != 0;
   }

   @Override
   public int waterModel() {
      int var1 = this.fTnHhecnjO;
      if (var1 < 0) {
         var1 = this.idFor(Blocks.WATER.defaultBlockState());
         this.fTnHhecnjO = var1;
      }

      return var1;
   }

   public int count() {
      return this.count;
   }

   public CXPJdaJLNv blockEntities() {
      return this.fqUpiLrUgD;
   }

   @Override
   public int geometryQuads(int var1) {
      return this.fnZQtTQzjB[var1];
   }

   @Override
   public boolean geometrySmall(int var1) {
      byte var2 = this.fvcAxCcYYI[var1];
      if (var2 == 0) {
         var2 = (byte)(this.mAOXZjGMme(var1) ? 1 : 2);
         this.fvcAxCcYYI[var1] = var2;
      }

      return var2 == 1;
   }

   private synchronized boolean mAOXZjGMme(int var1) {
      int var2 = this.fnZQtTQzjB[var1];
      if (var2 == 0) {
         return false;
      }

      int var3 = Integer.MAX_VALUE;
      int var4 = Integer.MIN_VALUE;
      int var5 = Integer.MAX_VALUE;
      int var6 = Integer.MIN_VALUE;
      int var7 = this.fNwxZkAeyQ[var1];

      for (int var8 = 0; var8 < var2; var8++) {
         int var9 = (var7 + var8) * 16;

         for (int var10 = 0; var10 < 4; var10++) {
            int var11 = this.fZxXQwHDhU.getInt(var9 + var10 * 4) & 65535;
            int var12 = this.fZxXQwHDhU.getInt(var9 + var10 * 4 + 1) & 65535;
            var3 = Math.min(var3, var11);
            var4 = Math.max(var4, var11);
            var5 = Math.min(var5, var12);
            var6 = Math.max(var6, var12);
         }
      }

      return var4 - var3 <= 4096 && var6 - var5 <= 4096;
   }

   @Override
   public int geometryBin(int var1, int var2) {
      return this.fjWzEsNfli.getByte(this.fNwxZkAeyQ[var1] + var2);
   }

   private static int mxITsaKDDX(int[] var0, int var1) {
      int var2 = var1 * 16;
      if ((var0[var2 + 1] >>> 16 & 32768) != 0) {
         return 6;
      }

      long[] var3 = new long[9];

      for (int var4 = 0; var4 < 3; var4++) {
         var3[var4 * 3] = var0[var2 + var4 * 4] & 65535;
         var3[var4 * 3 + 1] = var0[var2 + var4 * 4] >>> 16;
         var3[var4 * 3 + 2] = var0[var2 + var4 * 4 + 1] & 65535;
      }

      long var22 = var3[3] - var3[0];
      long var6 = var3[4] - var3[1];
      long var8 = var3[5] - var3[2];
      long var10 = var3[6] - var3[0];
      long var12 = var3[7] - var3[1];
      long var14 = var3[8] - var3[2];
      long var16 = var6 * var14 - var8 * var12;
      long var18 = var8 * var10 - var22 * var14;
      long var20 = var22 * var12 - var6 * var10;
      if (var18 == 0L && var20 == 0L && var16 != 0L) {
         return var16 > 0L ? 5 : 4;
      } else if (var16 == 0L && var20 == 0L && var18 != 0L) {
         return var18 > 0L ? 1 : 0;
      } else if (var16 == 0L && var18 == 0L && var20 != 0L) {
         return var20 > 0L ? 3 : 2;
      } else {
         return 7;
      }
   }

   @Override
   public boolean geometryHidden(int var1, int var2, int var3) {
      if (!fKUGJFMLrQ && var3 > 0 && var3 < 16384 && this.fnZQtTQzjB[var3] != 0) {
         long var4 = this.ftkpSLfCLt.getLong(this.fNwxZkAeyQ[var1] + var2);
         if (var4 < 0L) {
            return false;
         }

         int var6 = (int)(var4 >>> 56);
         if (var6 != this.geometryCull(var1, var2)) {
            return false;
         }

         int var7 = this.faajkyPHJB[var1] & 4194303;
         int var8 = this.faajkyPHJB[var3] & 4194303;
         if (var7 == var8 && (var7 == 0 || (var7 & 3) == 1 && var6 < 2)) {
            int var9 = this.fNwxZkAeyQ[var3];
            int var10 = 0;

            for (int var11 = this.fnZQtTQzjB[var3]; var10 < var11; var10++) {
               long var12 = this.ftkpSLfCLt.getLong(var9 + var10);
               if (var12 >= 0L && (int)(var12 >>> 56) == (var6 ^ 1) && mzfsKwYxGG(var12, var4)) {
                  return true;
               }
            }

            return false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean mzfsKwYxGG(long var0, long var2) {
      return (var0 & 16383L) <= (var2 & 16383L)
         && (var0 >>> 14 & 16383L) >= (var2 >>> 14 & 16383L)
         && (var0 >>> 28 & 16383L) <= (var2 >>> 28 & 16383L)
         && (var0 >>> 42 & 16383L) >= (var2 >>> 42 & 16383L);
   }

   private static long manimFCcnM(int[] var0, int var1) {
      int var2 = var1 * 16;
      int var3 = var0[var2 + 1] >>> 16;
      if ((var3 & 40960) != 0) {
         return -1L;
      }

      int var4 = var3 & 7;
      int var5 = var4 >> 1;
      int var6 = (var4 & 1) == 0 ? 8192 : 16384;
      int var7 = Integer.MAX_VALUE;
      int var8 = Integer.MIN_VALUE;
      int var9 = Integer.MAX_VALUE;
      int var10 = Integer.MIN_VALUE;

      for (int var11 = 0; var11 < 4; var11++) {
         int var12 = var0[var2 + var11 * 4] & 65535;
         int var13 = var0[var2 + var11 * 4] >>> 16;
         int var14 = var0[var2 + var11 * 4 + 1] & 65535;
         int var15 = var5 == 0 ? var13 : (var5 == 1 ? var14 : var12);
         int var16 = var5 == 2 ? var13 : var12;
         int var17 = var5 == 0 ? var14 : (var5 == 1 ? var13 : var14);
         if (var15 != var6 || var16 < 8192 || var16 > 16384 || var17 < 8192 || var17 > 16384) {
            return -1L;
         }

         var7 = Math.min(var7, var16 - 8192);
         var8 = Math.max(var8, var16 - 8192);
         var9 = Math.min(var9, var17 - 8192);
         var10 = Math.max(var10, var17 - 8192);
      }

      return (long)var4 << 56 | (long)var10 << 42 | (long)var9 << 28 | (long)var8 << 14 | var7;
   }

   @Override
   public int geometryCull(int var1, int var2) {
      return this.fZxXQwHDhU.getInt((this.fNwxZkAeyQ[var1] + var2) * 16 + 1) >>> 26 & 7;
   }

   @Override
   public synchronized int[] geometryData() {
      return this.fZxXQwHDhU.elements();
   }

   @Override
   public int geometryFirst(int var1) {
      return this.fNwxZkAeyQ[var1];
   }

   @Override
   public int faceMeta(int var1, int var2) {
      return this.gpu[var1 * 12 + var2];
   }

   @Override
   public int gpuFlags(int var1) {
      return this.gpu[var1 * 12 + 9];
   }

   @Override
   public int blockLight(int var1) {
      return this.gpu[var1 * 12 + 9] >>> 8 & 15;
   }

   public synchronized int geometryQuadCount() {
      return this.fZxXQwHDhU.size() / 16;
   }

   public synchronized int[] geometryQuadsFrom(int var1, int var2) {
      return Arrays.copyOfRange(this.fZxXQwHDhU.elements(), var1 * 16, var2 * 16);
   }

   public synchronized int[] geometryHeaders(int var1, int var2) {
      int[] var3 = new int[(var2 - var1) * 4];

      for (int var4 = var1; var4 < var2; var4++) {
         var3[(var4 - var1) * 4] = this.fNwxZkAeyQ[var4];
         var3[(var4 - var1) * 4 + 1] = this.fnZQtTQzjB[var4];
         var3[(var4 - var1) * 4 + 2] = this.faajkyPHJB[var4];
      }

      return var3;
   }

   public synchronized String geometryStats() {
      int var1 = 0;

      for (int var2 = 0; var2 < this.count; var2++) {
         var1 += this.fnZQtTQzjB[var2] > 0 ? 1 : 0;
      }

      return var1 + " models w/ their own quads, " + this.geometryQuadCount() + " quads";
   }

   private static int maLtzuLtPL(float var0) {
      return Math.clamp(Math.round((var0 + 1.0F) * 8192.0F), 0, 65535);
   }

   private static int mswmeMykzs(float var0, float var1, float var2) {
      float var3 = Math.abs(var0) + Math.abs(var1) + Math.abs(var2);
      if (var3 < 1.0E-6F) {
         return 32767;
      }

      var0 /= var3;
      var1 /= var3;
      var2 /= var3;
      float var4 = var0;
      float var5 = var1;
      if (var2 < 0.0F) {
         var4 = (1.0F - Math.abs(var1)) * Math.signum(var0 == 0.0F ? 1.0F : var0);
         var5 = (1.0F - Math.abs(var0)) * Math.signum(var1 == 0.0F ? 1.0F : var1);
      }

      int var6 = Math.clamp(Math.round((var4 * 0.5F + 0.5F) * 255.0F), 0, 255);
      int var7 = Math.clamp(Math.round((var5 * 0.5F + 0.5F) * 255.0F), 0, 255);
      return var6 << 8 | var7;
   }

   private static int[] mRyzyGZJMq(int[] var0, int var1) {
      int[] var2 = new int[var0.length];
      boolean[] var3 = new boolean[var1];
      int var4 = 0;

      for (int var5 = 0; var5 < var1; var5++) {
         if (!var3[var5]) {
            var3[var5] = true;
            int var6 = -1;
            int var7 = 0;
            int var8 = var0[var5 * 16 + 1] >>> 16;

            for (int var9 = var5 + 1; var9 < var1 && var6 < 0 && (var8 & 32768) == 0; var9++) {
               int var10 = var0[var9 * 16 + 1] >>> 16;
               if (!var3[var9] && (var8 & -8) == (var10 & -8)) {
                  for (int var11 = 0; var11 < 4 && var6 < 0; var11++) {
                     boolean var12 = true;

                     for (int var13 = 0; var13 < 4 && var12; var13++) {
                        var12 = mBeFmEPiCC(var0, var9 * 16 + (var13 + var11 & 3) * 4, var5 * 16 + (3 - var13) * 4);
                     }

                     if (var12 && (var11 == 0 || (var8 & 8192) == 0) && mxzGLcEcTs(var0, var5)) {
                        var6 = var9;
                        var7 = var11;
                     }
                  }
               }
            }

            int var14 = var4 * 16;
            System.arraycopy(var0, var5 * 16, var2, var14, 16);
            var4++;
            if (var6 >= 0) {
               var3[var6] = true;
               var2[var14 + 1] = var2[var14 + 1] | -2147483648;
               int var15 = var4 * 16;

               for (int var16 = 0; var16 < 4; var16++) {
                  System.arraycopy(var0, var6 * 16 + (var16 + var7 & 3) * 4, var2, var15 + var16 * 4, 4);
               }

               if (var7 != 0) {
                  int var17 = var0[var6 * 16 + 1] >>> 16;

                  for (int var18 = 0; var18 < 4; var18++) {
                     var2[var15 + var18 * 4 + 1] = var2[var15 + var18 * 4 + 1] & 65535;
                  }

                  var2[var15 + 1] = var2[var15 + 1] | var17 << 16;
               }

               var2[var15 + 1] = var2[var15 + 1] & -469762049 | 469762048;
               var4++;
            }
         }
      }

      return var2;
   }

   private static boolean mBeFmEPiCC(int[] var0, int var1, int var2) {
      return var0[var1] == var0[var2] && (var0[var1 + 1] & 65535) == (var0[var2 + 1] & 65535);
   }

   private static boolean mxzGLcEcTs(int[] var0, int var1) {
      for (int var2 = 0; var2 < 4; var2++) {
         for (int var3 = var2 + 1; var3 < 4; var3++) {
            if (mBeFmEPiCC(var0, var1 * 16 + var2 * 4, var1 * 16 + var3 * 4)) {
               return false;
            }
         }
      }

      return true;
   }

   private static float mzVEyhHsCh(float var0, float var1, float var2) {
      float var3 = var0 < var1 ? 1.0F : -1.0F;
      float var4 = (Math.round(var0 * 32768.0F) + (int)var3 & 32767) / 32768.0F;
      double var5 = Util.getPlatform() == OS.OSX ? 16.0 : 256.0;
      float var7 = (float)(3.0517578E-5F - 1.0 / var2 / var5);
      return var3 * var7 + var4;
   }

   private void mtwPyMrmdk(BlockState var1, int var2) {
      this.fnZQtTQzjB[var2] = 0;
      if (GEOMETRY && this.fEWkKYqswA && this.ffaubaTwmL.masYUZkAOq() && (!this.ftXwjFTVpE.isEmpty() || !this.fIYdAisfIA.isEmpty())) {
         byte var3 = 0;

         for (CXPJdaJLNv.NBEVrXIKga var5 : this.fIYdAisfIA) {
            var3 += var5.bothSides() ? 2 : 1;
         }

         int var25 = this.ftXwjFTVpE.size();
         int var26 = var25 + var3;
         int[] var6 = new int[var26 * 16];
         byte var7 = 0;
         int var8 = var25;

         for (int var9 = 0; var9 < this.fIYdAisfIA.size(); var9++) {
            CXPJdaJLNv.NBEVrXIKga var10 = this.fIYdAisfIA.get(var9);
            int var11 = 0;

            for (int var12 = 0; var12 < var9; var12++) {
               if (Arrays.equals(this.fIYdAisfIA.get(var12).xyz(), var10.xyz())) {
                  var11++;
               }
            }

            var11 = Math.min(var11, 15);

            for (int var37 = 0; var37 < (var10.bothSides() ? 2 : 1); var37++) {
               float var13 = var37 == 0 ? 1.0F : -1.0F;
               int var14 = Direction.getApproximateNearest(var10.nx() * var13, var10.ny() * var13, var10.nz() * var13).get3DDataValue();
               int var15 = var14 | var11 << 5 | 6144 | 8192 | (var10.cutout() ? 16384 : 0);
               int var16 = var10.color();
               int[] var17 = new int[]{
                  var15,
                  (var16 >> 16 & 0xFF) << 8 | var16 >> 8 & 0xFF,
                  (var16 & 0xFF) << 8 | var16 >>> 24,
                  mswmeMykzs(var10.nx() * var13, var10.ny() * var13, var10.nz() * var13)
               };

               for (int var18 = 0; var18 < 4; var18++) {
                  int var19 = var37 == 0 ? var18 : 3 - var18;
                  int var20 = var8 * 16 + var18 * 4;
                  float[] var21 = var10.xyz();
                  var6[var20] = maLtzuLtPL(var21[var19 * 3]) | maLtzuLtPL(var21[var19 * 3 + 1]) << 16;
                  var6[var20 + 1] = maLtzuLtPL(var21[var19 * 3 + 2]) | var17[var18] << 16;
                  var6[var20 + 2] = Float.floatToRawIntBits(var10.uv()[var19 * 2]);
                  var6[var20 + 3] = Float.floatToRawIntBits(var10.uv()[var19 * 2 + 1]);
               }

               var8++;
            }
         }

         for (int var28 = 0; var28 < var25; var28++) {
            BakedQuad var30 = this.ftXwjFTVpE.get(var28);
            MaterialInfo var33 = var30.materialInfo();
            if (var33.layer() == ChunkSectionLayer.CUTOUT) {
               var7 = 1;
            } else if (var33.layer() == ChunkSectionLayer.TRANSLUCENT && var7 == 0) {
               var7 = 2;
            }

            int var38 = var30.direction().get3DDataValue()
               | (var33.isTinted() ? 8 : 0)
               | (var33.shadeDirectionOverride() == null ? 16 : 0)
               | (var33.lightEmission() & 15) << 5
               | (this.fIapdXLWza.getBoolean(var28) ? 512 : 0)
               | this.fnWpLHPlBt.getInt(var28) << 10;
            float var40 = 0.0F;
            float var41 = 0.0F;

            for (int var43 = 0; var43 < 4; var43++) {
               var40 += UVPair.unpackU(var30.packedUV(var43)) * 0.25F;
               var41 += UVPair.unpackV(var30.packedUV(var43)) * 0.25F;
            }

            TextureAtlasSprite var44 = var33.sprite();
            float var45 = var44.contents().width() / Math.max(var44.getU1() - var44.getU0(), 1.0E-6F);
            float var47 = var44.contents().height() / Math.max(var44.getV1() - var44.getV0(), 1.0E-6F);

            for (int var49 = 0; var49 < 4; var49++) {
               Vector3fc var50 = var30.position(var49);
               long var51 = var30.packedUV(var49);
               int var22 = var28 * 16 + var49 * 4;
               var6[var22] = maLtzuLtPL(var50.x()) | maLtzuLtPL(var50.y()) << 16;
               var6[var22 + 1] = maLtzuLtPL(var50.z()) | (var49 == 0 ? var38 : 0) << 16;
               float var23 = UVPair.unpackU(var51);
               float var24 = UVPair.unpackV(var51);
               var6[var22 + 2] = Float.floatToRawIntBits(fIrgZpFGkJ ? mzVEyhHsCh(var23, var40, var45) : var23);
               var6[var22 + 3] = Float.floatToRawIntBits(fIrgZpFGkJ ? mzVEyhHsCh(var24, var41, var47) : var24);
            }
         }

         var6 = fJbqrgbicb ? mRyzyGZJMq(var6, var26) : var6;
         CNFwdzIlkO.NpFVRpbKWz var29 = new CNFwdzIlkO.NpFVRpbKWz(null, var6);
         Integer var31 = this.fvWWfWUwdC.get(var29);
         if (var31 == null) {
            var31 = this.fZxXQwHDhU.size() / 16;
            this.fZxXQwHDhU.addElements(this.fZxXQwHDhU.size(), var6);

            for (int var34 = 0; var34 < var26; var34++) {
               this.ftkpSLfCLt.add(manimFCcnM(var6, var34));
               this.fjWzEsNfli.add((byte)mxITsaKDDX(var6, var34));
            }

            this.fvWWfWUwdC.put(var29, var31);
         }

         this.fNwxZkAeyQ[var2] = var31;
         this.fnZQtTQzjB[var2] = var26;

         for (int var35 = 0; var35 < 6; var35++) {
            if (this.hasFace(var2, var35)) {
               this.gpu[var2 * 12 + 9] = this.gpu[var2 * 12 + 9] | 8192 | (this.fIYdAisfIA.isEmpty() ? 0 : 16384);
               break;
            }
         }

         int var36 = 0;
         if (var1.hasOffsetFunction()) {
            double var39 = 0.0;
            double var42 = 0.0;

            for (int var46 = 0; var46 < 4096; var46++) {
               Vec3 var48 = var1.getOffset(new BlockPos(var46 & 63, 0, var46 >> 6));
               var39 = Math.max(var39, Math.max(Math.abs(var48.x), Math.abs(var48.z)));
               var42 = Math.min(var42, var48.y);
            }

            var36 = (var42 < 0.0 ? 2 : 1) | (int)Math.round(var39 * 1024.0) << 2 | (int)Math.round(-var42 * 1024.0) << 12;
         }

         this.faajkyPHJB[var2] = var36 | var7 << 22;
      }
   }

   public synchronized int[] takeDirtyRange(int[][] var1) {
      if (this.fdydEDaQyK >= this.fTzzYwTBZv) {
         return null;
      }

      int var2 = this.fdydEDaQyK;
      int var3 = this.fTzzYwTBZv;
      var1[0] = Arrays.copyOfRange(this.gpu, var2 * 12, var3 * 12);
      if (var1.length > 1) {
         var1[1] = this.geometryHeaders(var2, var3);
      }

      this.fdydEDaQyK = var3;
      this.fTzzYwTBZv = var3;
      return new int[]{var2, var3};
   }

   public boolean rebakeSwapped() {
      BlockStateModelSet var1 = this.models.getBlockStateModelSet();
      ArrayList var2 = new ArrayList();

      for (Entry var4 : this.fCeyCsanvB.entrySet()) {
         if (var1.get((BlockState)var4.getKey()) != var4.getValue()) {
            var2.add((BlockState)var4.getKey());
         }
      }

      if (var2.isEmpty()) {
         return false;
      }

      synchronized (this) {
         for (BlockState var5 : var2) {
            this.ferNwKyKFC.remove(var5);
            this.fCeyCsanvB.remove(var5);
         }

         for (BlockState var10 : var2) {
            this.mGLfzvXuje(var10);
         }
      }

      this.fUJFemcmqY = this.fUJFemcmqY + var2.size();
      return true;
   }

   public int swappedStates() {
      return this.fUJFemcmqY;
   }

   private synchronized int mGLfzvXuje(BlockState var1) {
      Integer var2 = this.ferNwKyKFC.get(var1);
      if (var2 != null) {
         return var2;
      }

      this.fCeyCsanvB.put(var1, this.models.getBlockStateModelSet().get(var1));
      if (!var1.isAir()
         && (var1.getRenderShape() != RenderShape.INVISIBLE || !var1.getFluidState().isEmpty() || this.fqUpiLrUgD.has(var1))
         && (ftHbwUTmjr == null || var1.getBlock() instanceof LiquidBlock || ftHbwUTmjr.contains(BuiltInRegistries.BLOCK.getKey(var1.getBlock()).getPath()))) {
         List var3 = this.fFGDCjgVZs.get(var1.getBlock());
         if (this.count >= 15360 && var3 != null) {
            BlockState var12 = (BlockState)var3.get(0);
            byte var13 = -1;

            for (BlockState var16 : var3) {
               byte var8 = 0;

               for (Property var10 : var1.getProperties()) {
                  var8 += var1.getValue(var10).equals(var16.getValue(var10)) ? 1 : 0;
               }

               if (var8 > var13) {
                  var13 = var8;
                  var12 = var16;
               }
            }

            int var15 = this.ferNwKyKFC.get(var12);
            this.fViUtBQHbe++;
            this.ferNwKyKFC.put(var1, var15);
            return var15;
         } else {
            if (this.count >= 16384) {
               this.flizcADAit++;
               return 0;
            }

            int var4 = this.count;

            int var5;
            try {
               var5 = this.mcZkeipBJl(var1, var4);
            } catch (RuntimeException var11) {
               SGVulkanite.LOGGER.warn("Could not bake {}, it is drawn as air", var1, var11);
               this.ferNwKyKFC.put(var1, 0);
               return 0;
            }

            CNFwdzIlkO.NpFVRpbKWz var6 = this.mKOLBHLcWd(var1, var4, var5);
            Integer var7 = this.fbkAcpIHVt.putIfAbsent(var6, var4);
            if (var7 != null) {
               this.clear(var4, var5);
               this.ferNwKyKFC.put(var1, var7);
               return var7;
            }

            this.count = var4 + var5;
            this.fdydEDaQyK = Math.min(this.fdydEDaQyK, var4);
            this.fTzzYwTBZv = Math.max(this.fTzzYwTBZv, var4 + var5);
            this.fXLtivOQam[var4] = var1;
            if (var5 == 2) {
               this.fXLtivOQam[var4 + 1] = var1;
            }

            this.ferNwKyKFC.put(var1, var4);
            this.fFGDCjgVZs.computeIfAbsent(var1.getBlock(), var0 -> new ArrayList<>()).add(var1);
            this.mMnAYQKWGj();
            return var4;
         }
      } else {
         this.ferNwKyKFC.put(var1, 0);
         return 0;
      }
   }

   private void mMnAYQKWGj() {
      this.fqWbRMTjpM = new CNFwdzIlkO.NPywkuYEZK(this.count, this.fZxXQwHDhU.elements(), this.fZxXQwHDhU.size());
   }

   public int publishedModels() {
      return this.fqWbRMTjpM.models();
   }

   public int publishedQuadCount() {
      return this.fqWbRMTjpM.quadInts() / 16;
   }

   public int[] publishedQuads(int var1, int var2) {
      return Arrays.copyOfRange(this.fqWbRMTjpM.quads(), var1 * 16, var2 * 16);
   }

   public int[] publishedRows(int var1, int var2) {
      CNFwdzIlkO.NPywkuYEZK var3 = this.fqWbRMTjpM;
      return Arrays.copyOfRange(this.gpu, var1 * 12, Math.min(var2, var3.models()) * 12);
   }

   public int[] publishedHeaders(int var1, int var2) {
      CNFwdzIlkO.NPywkuYEZK var3 = this.fqWbRMTjpM;
      int[] var4 = new int[(var2 - var1) * 4];

      for (int var5 = var1; var5 < Math.min(var2, var3.models()); var5++) {
         var4[(var5 - var1) * 4] = this.fNwxZkAeyQ[var5];
         var4[(var5 - var1) * 4 + 1] = this.fnZQtTQzjB[var5];
         var4[(var5 - var1) * 4 + 2] = this.faajkyPHJB[var5];
      }

      return var4;
   }

   public boolean refreshConstantTints() {
      boolean var1 = false;

      for (CNFwdzIlkO.NEpKPprOYn var3 : this.fVWaOaqpGW) {
         int[] var4;
         try {
            var4 = CZHzFHSVPq.classify(var3.source(), var3.state());
         } catch (RuntimeException var6) {
            continue;
         }

         int var5 = var3.id() * 12 + 10;
         if (var4[0] == 5 && this.gpu[var5] != var4[1]) {
            this.gpu[var5] = var4[1];
            this.fZnCHwbrqC = this.fZnCHwbrqC < 0 ? var3.id() : Math.min(this.fZnCHwbrqC, var3.id());
            this.febTwJiYJX = Math.max(this.febTwJiYJX, var3.id());
            var1 = true;
         }
      }

      return var1;
   }

   public int @Nullable [] takeTintRows() {
      if (this.fZnCHwbrqC < 0) {
         return null;
      }

      int[] var1 = new int[]{this.fZnCHwbrqC, this.febTwJiYJX + 1};
      this.fZnCHwbrqC = -1;
      this.febTwJiYJX = -1;
      return var1;
   }

   private CNFwdzIlkO.NpFVRpbKWz mKOLBHLcWd(BlockState var1, int var2, int var3) {
      byte var4 = 20;
      int[] var5 = new int[var3 * var4 + 1];
      var5[0] = var3;

      for (int var6 = 0; var6 < var3; var6++) {
         int var7 = 1 + var6 * var4;
         System.arraycopy(this.gpu, (var2 + var6) * 12, var5, var7, 12);
         var5[var7 + 12] = this.flxdsLpwla[var2 + var6];
         var5[var7 + 12 + 1] = this.fFPIZxsTPL[var2 + var6];
         var5[var7 + 12 + 2] = this.fkiCoHfdLI[var2 + var6];
         var5[var7 + 12 + 3] = this.layers[var2 + var6] == 0 ? 0 : this.layers[var2 + var6] - var2;
         var5[var7 + 12 + 4] = this.fUKtnEwaig[var2 + var6] == 0 ? 0 : this.fUKtnEwaig[var2 + var6] - var2;
         var5[var7 + 12 + 5] = this.fNwxZkAeyQ[var2 + var6];
         var5[var7 + 12 + 6] = this.fnZQtTQzjB[var2 + var6];
         var5[var7 + 12 + 7] = this.faajkyPHJB[var2 + var6];
      }

      return new CNFwdzIlkO.NpFVRpbKWz(var1.getBlock(), var5);
   }

   private void clear(int var1, int var2) {
      for (int var3 = var1; var3 < var1 + var2; var3++) {
         Arrays.fill(this.gpu, var3 * 12, (var3 + 1) * 12, 0);
         this.flxdsLpwla[var3] = 0;
         this.fFPIZxsTPL[var3] = 0;
         this.fkiCoHfdLI[var3] = 0;
         this.layers[var3] = 0;
         this.fgUJQcoKwi[var3] = 0;
         this.fUKtnEwaig[var3] = 0;
         this.fnPjPXGUoE[var3] = 0;
         this.fNwxZkAeyQ[var3] = 0;
         this.fnZQtTQzjB[var3] = 0;
         this.faajkyPHJB[var3] = 0;
      }
   }

   static Set<BakedQuad> enclosed(List<BakedQuad> var0) {
      Set var1 = Collections.newSetFromMap(new IdentityHashMap());
      if (var0.size() < 7) {
         return var1;
      }

      int var2 = var0.size();
      float[][] var3 = new float[var2][3];
      float[][] var4 = new float[var2][3];
      boolean[] var5 = new boolean[var2];

      for (int var6 = 0; var6 < var2; var6++) {
         BakedQuad var7 = (BakedQuad)var0.get(var6);

         for (int var8 = 0; var8 < 3; var8++) {
            var3[var6][var8] = Float.MAX_VALUE;
            var4[var6][var8] = -Float.MAX_VALUE;
         }

         for (int var23 = 0; var23 < 4; var23++) {
            Vector3fc var9 = var7.position(var23);
            float[] var10 = new float[]{var9.x(), var9.y(), var9.z()};

            for (int var11 = 0; var11 < 3; var11++) {
               var3[var6][var11] = Math.min(var3[var6][var11], var10[var11]);
               var4[var6][var11] = Math.max(var4[var6][var11], var10[var11]);
            }
         }

         var5[var6] = var7.materialInfo().layer() == ChunkSectionLayer.SOLID;
      }

      float var21 = 1.0E-5F;

      for (int var22 = 0; var22 < var2; var22++) {
         if (var5[var22] && ((BakedQuad)var0.get(var22)).direction() == Direction.UP && !(var4[var22][1] - var3[var22][1] > var21)) {
            for (int var24 = 0; var24 < var2; var24++) {
               if (var5[var24]
                  && ((BakedQuad)var0.get(var24)).direction() == Direction.DOWN
                  && !(var4[var24][1] - var3[var24][1] > var21)
                  && !(var3[var24][1] >= var3[var22][1] - var21)
                  && !(Math.abs(var3[var24][0] - var3[var22][0]) > var21)
                  && !(Math.abs(var4[var24][0] - var4[var22][0]) > var21)
                  && !(Math.abs(var3[var24][2] - var3[var22][2]) > var21)
                  && !(Math.abs(var4[var24][2] - var4[var22][2]) > var21)) {
                  float[] var25 = new float[]{var3[var22][0], var3[var24][1], var3[var22][2]};
                  float[] var26 = new float[]{var4[var22][0], var4[var22][1], var4[var22][2]};
                  boolean var27 = true;

                  for (Direction var15 : new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST}) {
                     int var16 = var15.getAxis() == Axis.X ? 0 : 2;
                     int var17 = 2 - var16;
                     float var18 = var15.getAxisDirection() == AxisDirection.POSITIVE ? var26[var16] : var25[var16];
                     boolean var19 = false;

                     for (int var20 = 0; var20 < var2 && !var19; var20++) {
                        var19 = var5[var20]
                           && ((BakedQuad)var0.get(var20)).direction() == var15
                           && Math.abs(var3[var20][var16] - var18) < var21
                           && Math.abs(var4[var20][var16] - var18) < var21
                           && var3[var20][1] <= var25[1] + var21
                           && var4[var20][1] >= var26[1] - var21
                           && var3[var20][var17] <= var25[var17] + var21
                           && var4[var20][var17] >= var26[var17] - var21;
                     }

                     var27 &= var19;
                  }

                  if (var27) {
                     for (int var28 = 0; var28 < var2; var28++) {
                        boolean var29 = true;

                        for (int var30 = 0; var30 < 3 && var29; var30++) {
                           var29 = var3[var28][var30] > var25[var30] + var21 && var4[var28][var30] < var26[var30] - var21;
                        }

                        if (var29) {
                           var1.add((BakedQuad)var0.get(var28));
                        }
                     }
                  }
               }
            }
         }
      }

      return var1;
   }

   private int mcZkeipBJl(BlockState var1, int var2) {
      this.ftXwjFTVpE.clear();
      this.fIYdAisfIA.clear();
      this.fnWpLHPlBt.clear();
      this.fIapdXLWza.clear();
      this.fEWkKYqswA = false;
      int var3 = this.mvNYpwDmKD(var1, var2);
      this.mtwPyMrmdk(var1, var2);
      return var3;
   }

   private int mvNYpwDmKD(BlockState var1, int var2) {
      CwKcdSGZiI var3 = this.ffaubaTwmL;
      var3.reset();
      boolean var4 = false;
      boolean var5 = false;
      int var6 = -1;
      ArrayList var7 = new ArrayList();
      if (var1.getRenderShape() != RenderShape.INVISIBLE) {
         this.models.getBlockStateModelSet().get(var1).collectParts(RandomSource.create(42L), var7);
      }

      boolean var8 = false;
      ArrayList var9 = new ArrayList();

      for (BlockStateModelPart var11 : var7) {
         for (Direction var15 : fJgQnRXXEM) {
            var9.addAll(var11.getQuads(var15));
         }
      }

      Set var24 = enclosed(var9);

      for (BlockStateModelPart var27 : var7) {
         for (Direction var16 : fJgQnRXXEM) {
            for (BakedQuad var18 : var27.getQuads(var16)) {
               if (!var24.contains(var18)) {
                  var8 = true;
                  this.ftXwjFTVpE.add(var18);
                  this.fnWpLHPlBt.add(var16 == null ? 6 : var16.get3DDataValue());
                  this.fIapdXLWza.add(var27.useAmbientOcclusion());
                  MaterialInfo var19 = var18.materialInfo();
                  var4 |= var19.layer() == ChunkSectionLayer.TRANSLUCENT;
                  var5 |= var19.shadeDirectionOverride() == null;
                  if (var19.isTinted() && var6 < 0) {
                     var6 = var19.tintIndex();
                  }

                  var3.mLsUjldhLr(var18);
               }
            }
         }
      }

      boolean var26 = !var8 || var5;
      List var28 = this.fqUpiLrUgD.look(var1);
      if (var28 != null) {
         for (CXPJdaJLNv.NBEVrXIKga var33 : var28) {
            var8 = true;
            this.fIYdAisfIA.add(var33);
            var3.mSzVNPIqQy(var33.xyz(), var33.uv(), this.fqUpiLrUgD, var33.color());
         }
      }

      FluidState var31 = var1.getFluidState();
      if (!var31.isEmpty()) {
         this.fFPIZxsTPL[var2] = (byte)Math.clamp(var31.getAmount(), 1, 8);
         Fluid var34 = var31.getType() instanceof FlowingFluid var37 ? var37.getSource() : var31.getType();
         this.fkiCoHfdLI[var2] = BuiltInRegistries.FLUID.getId(var34) + 1;
      }

      int var35 = 0;
      int var38 = -1;
      boolean var40 = !var8 && !var31.isEmpty();
      if (var40) {
         FluidModel var41 = this.models.getFluidStateModelSet().get(var31);
         var4 = var41.layer() == ChunkSectionLayer.TRANSLUCENT;
         boolean var44 = var41.tintSource() != null;
         Baked var47 = var41.flowingMaterial();
         var3.mruODhUZJE(
            var41.stillMaterial().sprite(), var47 != null ? var47.sprite() : var41.stillMaterial().sprite(), var31.getAmount(), this.fqPihhgZIV, var44
         );
         if (var44) {
            int[] var20 = CZHzFHSVPq.classify(var41.tintSource(), var1);
            var35 = var20[0];
            var38 = var20[1];
         }
      } else if (var6 >= 0) {
         BlockTintSource var42 = this.fcZBNbqgSG.getTintSource(var1, var6);
         if (var42 != null) {
            int[] var45 = CZHzFHSVPq.classify(var42, var1);
            var35 = var45[0];
            var38 = var45[1];
            if (var35 == 5) {
               this.fVWaOaqpGW.add(new CNFwdzIlkO.NEpKPprOYn(var2, var42, var1));
            }
         }
      }

      boolean var43 = var1.is(BlockTags.LEAVES);
      if (var43) {
         if (SGVulkanite.config().fancyLeaves) {
            var3.mnrjrtDJlO();
         } else {
            var3.mMsucsFNri();
         }
      }

      this.fEWkKYqswA = !var40 && !var43 && !var4 && var8 && !var3.mlKlhFmzkA() && (var1.getRenderShape() == RenderShape.MODEL || !this.fIYdAisfIA.isEmpty());
      boolean var46 = !var40 && !var43 && var2 + 1 < 16384 && var3.mQzvJHnrVg();
      int var48 = var2 * 12;
      int var49 = this.mqVFLfiEfG(var3, var2);
      this.gpu[var48 + 9] = var35
         | (var26 ? 8 : 0)
         | (var4 ? 16 : 0)
         | (var3.mlKlhFmzkA() ? 32 : 0)
         | (var1.getFluidState().is(FluidTags.WATER) ? 64 : 0)
         | (var1.getLightEmission() & 15) << 8
         | (var40 ? 4096 : 0);
      this.gpu[var48 + 10] = var38;
      this.gpu[var48 + 11] = var40 ? 0 : this.mQvbMfRBug(var1) << 8;
      boolean var21 = false;
      if (var40 && this.fxzhxzJuis >= 0) {
         this.gpu[var48 + 9] = this.gpu[var48 + 9] | 128;
         this.gpu[var48 + 11] = this.fxzhxzJuis << 8;
         int var22 = this.fxzhxzJuis;
         var21 = (var22 & 63) != (var22 >> 6 & 63) || (var22 & 63) != (var22 >> 12 & 63) || (var22 & 63) != (var22 >> 18 & 63);
      }

      if (var4) {
         var49 |= 2;
      } else if (!var40 && (var1.isSolidRender() || var43)) {
         var49 |= 1;
      }

      if (var1.getFluidState().is(FluidTags.WATER)) {
         var49 |= 512;
      }

      if (!var40 && var1.getShadeBrightness(EmptyBlockGetter.INSTANCE, BlockPos.ZERO) < 1.0F) {
         var49 |= 16384;
      }

      if (var40) {
         var49 |= 8192;
      }

      if (var1.is(BlockTags.IMPERMEABLE)) {
         var49 |= 1024;
      }

      if (var1.getFluidState().isEmpty()
         && !var1.isSolidRender()
         && var1.isViewBlocking(EmptyBlockGetter.INSTANCE, BlockPos.ZERO, new AABB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0))) {
         var49 |= 4096;
      }

      if (var43 && SGVulkanite.config().fancyLeaves) {
         var49 |= 2048;
      }

      if (var21) {
         var49 &= -497;
      }

      this.flxdsLpwla[var2] = var49;
      boolean var50 = SGVulkanite.config().fancyLeaves;
      if (var50 && (var43 || var1.is(BlockTags.LOGS)) && !var46 && var2 + 1 < 16384) {
         int var51 = var2 + 1;
         System.arraycopy(this.gpu, var48, this.gpu, var51 * 12, 12);
         this.gpu[var51 * 12 + 11] = 77;
         this.flxdsLpwla[var51] = var49;
         this.fUKtnEwaig[var2] = var51;
         this.fnPjPXGUoE[var51] = var2;
         return 2;
      }

      if (!var46) {
         return 1;
      }

      var3.mYfusOubgt();
      int var23 = var2 + 1;
      this.flxdsLpwla[var23] = this.mqVFLfiEfG(var3, var23) | var49 & 5634;
      System.arraycopy(this.gpu, var48 + 9, this.gpu, var23 * 12 + 9, 3);
      this.layers[var2] = var23;
      this.fgUJQcoKwi[var23] = var2;
      return 2;
   }

   private int mQvbMfRBug(BlockState var1) {
      if (!fQQDPxYaBV && var1.getRenderShape() != RenderShape.INVISIBLE) {
         BlockStateModel var2 = this.models.getBlockStateModelSet().get(var1);
         final int[] var3 = new int[]{0};
         final int[] var4 = new int[]{0};
         LegacyRandomSource var5 = new LegacyRandomSource(0L) {
            public int nextInt(int var1) {
               if (var3[0] == 0) {
                  var3[0] = var1;
               }

               return Math.floorMod(var4[0], var1);
            }
         };
         ArrayList var6 = new ArrayList();
         var2.collectParts(var5, var6);
         int var7 = var3[0];
         if (var7 != 2 && var7 != 4) {
            return 0;
         }

         ArrayList var8 = new ArrayList();
         var2.collectParts(RandomSource.create(42L), var8);
         int[][] var9 = this.mtUrHgrmFC(var8);
         int var10 = var7 == 2 ? 1 : 2;

         for (int var11 = 0; var11 < var7; var11++) {
            var3[0] = 0;
            var4[0] = var11;
            var6.clear();
            var2.collectParts(var5, var6);
            int[][] var12 = this.mtUrHgrmFC(var6);
            int var13 = CwKcdSGZiI.muRMLFdgFC(var12[1], var9[1]);
            int var14 = CwKcdSGZiI.muRMLFdgFC(var12[0], var9[0]);
            if (var13 < 0 || var14 < 0) {
               return 0;
            }

            byte var15 = -2;

            for (int var16 = 2; var16 < 6; var16++) {
               int var17 = CwKcdSGZiI.muRMLFdgFC(var12[var16], var9[var16]);
               if (var17 < 0) {
                  return 0;
               }

               var15 = (byte)(var15 != -2 && var15 != var17 ? -1 : var17);
            }

            var10 |= (var13 | (var15 == 4 ? 8 : 0) | (var14 == var13 ? 16 : 0)) << 2 + 5 * var11;
         }

         return var10;
      } else {
         return 0;
      }
   }

   private int[][] mtUrHgrmFC(List<BlockStateModelPart> var1) {
      CwKcdSGZiI var2 = this.ficHMYOPpe;
      var2.reset();

      for (BlockStateModelPart var4 : var1) {
         for (Direction var8 : fJgQnRXXEM) {
            for (BakedQuad var10 : var4.getQuads(var8)) {
               var2.mLsUjldhLr(var10);
            }
         }
      }

      int[][] var11 = new int[6][];

      for (int var12 = 0; var12 < 6; var12++) {
         var11[var12] = (int[])var2.colors(var12).clone();
      }

      return var11;
   }

   private int mqVFLfiEfG(CwKcdSGZiI var1, int var2) {
      int var3 = var2 * 12;
      int var4 = 0;
      boolean var5 = false;

      for (int var6 = 0; var6 < 6; var6++) {
         int var7 = var1.mPaeGImogI(var6, this.tiles);
         this.gpu[var3 + var6] = var7;
         var5 |= (var7 & 4194304) != 0;
         if (CwKcdSGZiI.mmxBtaHhFb(var7)) {
            var4 |= 1 << 3 + var6;
         }
      }

      this.gpu[var3 + 6] = var1.tile(0) | var1.tile(1) << 16;
      this.gpu[var3 + 7] = var1.tile(2) | var1.tile(3) << 16;
      this.gpu[var3 + 8] = var1.tile(4) | var1.tile(5) << 16;
      return var5 ? var4 : var4 | 4;
   }

   static Direction face(int var0) {
      return fEEiDhnvij[var0];
   }

   private record NEpKPprOYn(int id, BlockTintSource source, BlockState state) {
   }

   private record NPywkuYEZK(int models, int[] quads, int quadInts) {
   }

   private record NpFVRpbKWz(Block block, int[] content) {
      @Override
      public boolean equals(Object var1) {
         return var1 instanceof CNFwdzIlkO.NpFVRpbKWz var2 && var2.block == this.block && Arrays.equals(var2.content, this.content);
      }

      @Override
      public int hashCode() {
         return System.identityHashCode(this.block) * 31 + Arrays.hashCode(this.content);
      }
   }
}
