package mobius.sgvulkanite.p22eee3a4;

import it.unimi.dsi.fastutil.booleans.BooleanArrayList;
import it.unimi.dsi.fastutil.bytes.ByteArrayList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import mobius.seedgen.core.J17;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.DynamicTrees;
import mobius.sgvulkanite.mixin.CompatMixins;
import mobius.sgvulkanite.mixin.WeightedBakedModelAccessor;
import mobius.sgvulkanite.platform.ClientPlatform;
import net.minecraft.Util;
import net.minecraft.Util.OS;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockModelShaper;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.WeightedBakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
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
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;

public final class CtsZTmlPsa implements CcxnCVONeT, BlockIds {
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
   private static final Direction[] fxCXIOnqzy = new Direction[]{
      Direction.DOWN, Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST
   };
   private static final Direction[] fdOhoONnZv = new Direction[]{
      Direction.DOWN, Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, null
   };
   private final ConcurrentHashMap<BlockState, Integer> ids = new ConcurrentHashMap<>();
   private final int[] fcIdTmrNsN = new int[16384];
   private final BlockState[] fAcjhLAPfH = new BlockState[16384];
   private final int[] gpu = new int[196608];
   private final int[] fjiTxqYEVK = new int[16384];
   private final int[] fvxGuvSvFA = new int[16384];
   private final int[] fzHaVCZyEl = new int[16384];
   private final int[] fRAitKahYk = new int[16384];
   private final byte[] fuymfpWFWQ = new byte[16384];
   private final int[] fBNPkTnudO = new int[16384];
   private final ConcurrentHashMap<Long, Integer> flbeCTwtcY = new ConcurrentHashMap<>();
   private final int[] fpsugiOTME = new int[16384];
   private final int[] fOtpQCQRVa = new int[16384];
   private int fGVgHoZPTh = -1;
   private int fkVlNQVrsd = -1;
   public static final int GPU_FLUID_CORNERS = 128;
   public static final int GPU_FLUID = 4096;
   public static final int GPU_GEOMETRY = 8192;
   public static final int GPU_ENTITY_QUADS = 16384;
   private static final int ficwpYqozF = 2048;
   private volatile boolean fpOXEVhpBt;
   private static final int fDiwrlOwVt = 77;
   private final CDkoAWiPea tiles;
   private final ModelManager models;
   private final BlockColors fAJVBKLhRA;
   private final CehVyoxnKr fFrHOdCach = new CehVyoxnKr();
   private volatile int count = 1;
   private volatile int fxhOkvWiEc = -1;
   private int ftwqTjPrrB = 0;
   private int fsnSefXniG = 1;
   private int fFsoGXhEvl;
   public static final int GEOMETRY_INTS = 16;
   public static final int GEOMETRY_HEADER = 16384;
   public static final int ENTITY_TEXELS = 1048576;
   public static final int GEOMETRY_QUADS = 1064960;
   public static final boolean GEOMETRY = !"false".equals(System.getProperty("sgvulkanite.geometry"));
   private final int[] fIGLFnUozK = new int[16384];
   private final int[] fwtGATYfZB = new int[16384];
   private final int[] fSfdAcuBdX = new int[16384];
   private final IntArrayList fIuThCVBqD = new IntArrayList();
   private final HashMap<CtsZTmlPsa.NMuFHedNHl, Integer> fcYKXovMLB = new HashMap<>();
   private final List<BakedQuad> fhxkzZULMJ = new ArrayList<>();
   private final List<CnIZwnurjb.NbmUZByzfF> fQHdvzGSDv = new ArrayList<>();
   private final CnIZwnurjb fDsqYjvNES = new CnIZwnurjb();
   private final IntArrayList fvnviopNsL = new IntArrayList();
   private final BooleanArrayList fUQAplBSOF = new BooleanArrayList();
   private boolean fjyTEkiFsL;
   private final byte[] fHZyePdceE = new byte[16384];
   private final LongArrayList fJjfwxVqgT = new LongArrayList();
   private final ByteArrayList fWextNJmqI = new ByteArrayList();
   private static final boolean fKZxyIZkAt = Boolean.getBoolean("sgvulkanite.modelinner");
   private static final boolean fxJGOQZGJS = CompatMixins.on("sodium", "sodium");
   private static final boolean fzEtpGzatN = !"false".equals(System.getProperty("sgvulkanite.modelpairs"));
   private final ConcurrentHashMap<BlockState, Object> fuDbqcEogb = new ConcurrentHashMap<>();
   private int fiolHXAtyf;
   private volatile CtsZTmlPsa.NyfLMdMiex fBmsMtkgau = new CtsZTmlPsa.NyfLMdMiex(1, new int[0], 0);
   private final CopyOnWriteArrayList<CtsZTmlPsa.NhaJckVGwb> flMcSgARru = new CopyOnWriteArrayList<>();
   private int fhhAPwSOOP = -1;
   private int fZMOfCulVv = -1;
   private static final int fJZXVkpZvv = 1024;
   private static final Set<String> fyTpluqWeZ = System.getProperty("sgvulkanite.onlyblocks") == null
      ? null
      : Set.of(System.getProperty("sgvulkanite.onlyblocks").split(","));
   private final Map<Block, List<BlockState>> fvjSQWCrFR = new IdentityHashMap<>();
   private int foQhziQhCn;
   private final HashMap<CtsZTmlPsa.NMuFHedNHl, Integer> fenLhttqkl = new HashMap<>();
   private final CehVyoxnKr fMjSdsxsbm = new CehVyoxnKr();
   private static final boolean fgMWTCukcV = Boolean.getBoolean("sgvulkanite.novariants");

   public boolean cuts(int var1, int var2, boolean var3) {
      int var4 = this.gpu[var1 * 12 + var2];
      return (var4 & 2097152) != 0 || var3 && (var4 & 16777216) != 0;
   }

   public CtsZTmlPsa(Minecraft var1, CDkoAWiPea var2) {
      this.models = var1.m_91304_();
      this.fAJVBKLhRA = var1.m_91298_();
      this.tiles = var2;
      this.fcIdTmrNsN[0] = 4;
   }

   @Override
   public int idFor(BlockState var1) {
      Integer var2 = this.ids.get(var1);
      return var2 != null ? var2 : this.mSdyfgjLHL(var1);
   }

   public @Nullable BlockState stateOf(int var1) {
      return var1 > 0 && var1 < 16384 ? this.fAcjhLAPfH[var1] : null;
   }

   public synchronized String idsByBlock(int var1) {
      HashMap var2 = new HashMap();

      for (int var3 = 1; var3 < this.count; var3++) {
         if (this.fAcjhLAPfH[var3] != null) {
            var2.merge(this.fAcjhLAPfH[var3].m_60734_(), 1, Integer::sum);
         }
      }

      StringBuilder var4 = new StringBuilder(
         this.count
            + " ids, "
            + this.fFsoGXhEvl
            + " states w/o one, "
            + this.foQhziQhCn
            + " w/ the id of another state, "
            + this.fenLhttqkl.size()
            + " looks, "
            + this.ids.size()
            + " states:"
      );
      var2.entrySet()
         .stream()
         .sorted((var0, var1x) -> (Integer)var1x.getValue() - (Integer)var0.getValue())
         .limit(var1)
         .forEach(var1x -> var4.append(' ').append(BuiltInRegistries.f_256975_.m_7981_((Block)var1x.getKey()).m_135815_()).append('=').append(var1x.getValue()));
      return var4.toString();
   }

   public int flags(int var1) {
      return this.fcIdTmrNsN[var1];
   }

   @Override
   public boolean isEmpty(int var1) {
      return (this.fcIdTmrNsN[var1] & 4) != 0;
   }

   @Override
   public boolean isOccluder(int var1) {
      return (this.fcIdTmrNsN[var1] & 1) != 0;
   }

   @Override
   public boolean shadesCorners(int var1) {
      return (this.fcIdTmrNsN[var1] & 16384) != 0;
   }

   @Override
   public boolean isLeaves(int var1) {
      return (this.fcIdTmrNsN[var1] & 2048) != 0;
   }

   @Override
   public boolean isGlass(int var1) {
      return (this.fcIdTmrNsN[var1] & 1024) != 0;
   }

   @Override
   public boolean capsWater(int var1) {
      return (this.fcIdTmrNsN[var1] & 4096) != 0;
   }

   @Override
   public boolean isTranslucent(int var1) {
      return (this.fcIdTmrNsN[var1] & 2) != 0;
   }

   @Override
   public int layer(int var1) {
      return this.fjiTxqYEVK[var1];
   }

   @Override
   public boolean hasLayer(int var1, int var2) {
      int var3 = this.fjiTxqYEVK[var1];
      return var3 != 0 && (this.gpu[var3 * 12 + var2] & 4194304) != 0;
   }

   public int layerOf(int var1) {
      return this.fvxGuvSvFA[var1];
   }

   @Override
   public int innerLeaves(int var1) {
      return this.fzHaVCZyEl[var1];
   }

   public int innerOf(int var1) {
      return this.fRAitKahYk[var1];
   }

   @Override
   public int fluidAmount(int var1) {
      return this.fuymfpWFWQ[var1];
   }

   @Override
   public int fluidKind(int var1) {
      return this.fBNPkTnudO[var1];
   }

   @Override
   public int flowOf(int var1) {
      return this.fpsugiOTME[var1];
   }

   public int fluidVariants() {
      return this.flbeCTwtcY.size();
   }

   @Override
   public int flowKey(int var1) {
      return this.fOtpQCQRVa[var1];
   }

   @Override
   public int fluidVariant(int var1, int var2, int var3) {
      if (var1 > 0 && this.fuymfpWFWQ[var1] != 0 && this.fpsugiOTME[var1] == 0 && (this.fcIdTmrNsN[var1] & 8192) != 0) {
         long var4 = (long)var1 << 32 | (long)var2 << 6 | var3;
         Integer var6 = this.flbeCTwtcY.get(var4);
         return var6 != null ? var6 : this.mygEVQnefD(var1, var2, var3, var4);
      } else {
         return var1;
      }
   }

   private synchronized int mygEVQnefD(int var1, int var2, int var3, long var4) {
      Integer var6 = this.flbeCTwtcY.get(var4);
      if (var6 != null) {
         return var6;
      }

      BlockState var7 = this.fAcjhLAPfH[var1];
      if (var7 != null && this.count < 14336) {
         int var8 = this.count;
         this.fGVgHoZPTh = var3 >= 32 ? -1 : var3;
         this.fkVlNQVrsd = var2;

         int var9;
         try {
            var9 = this.macoKzlQHf(var7, var8);
         } catch (RuntimeException var15) {
            SGVulkanite.LOGGER.warn("Could not bake the flowing top of {}", var7, var15);
            return var1;
         } finally {
            this.fGVgHoZPTh = -1;
            this.fkVlNQVrsd = -1;
         }

         this.count = var8 + var9;
         this.ftwqTjPrrB = Math.min(this.ftwqTjPrrB, var8);
         this.fsnSefXniG = Math.max(this.fsnSefXniG, var8 + var9);
         this.fAcjhLAPfH[var8] = var7;
         this.fpsugiOTME[var8] = var1;
         this.fOtpQCQRVa[var8] = var2 << 6 | var3;
         this.flbeCTwtcY.put(var4, var8);
         this.mjOAIWdKqh();
         return var8;
      } else {
         if (!this.fpOXEVhpBt) {
            this.fpOXEVhpBt = true;
            SGVulkanite.LOGGER.info("SGVK D0083 {}", this.flbeCTwtcY.size());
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
      return (this.fcIdTmrNsN[var1] >> 3 + var2 & 1) != 0;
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
      return (this.fcIdTmrNsN[var1] & 512) != 0;
   }

   @Override
   public boolean isFluid(int var1) {
      return (this.fcIdTmrNsN[var1] & 8192) != 0;
   }

   @Override
   public int waterModel() {
      int var1 = this.fxhOkvWiEc;
      if (var1 < 0) {
         var1 = this.idFor(Blocks.f_49990_.m_49966_());
         this.fxhOkvWiEc = var1;
      }

      return var1;
   }

   public int count() {
      return this.count;
   }

   public CnIZwnurjb blockEntities() {
      return this.fDsqYjvNES;
   }

   @Override
   public int geometryQuads(int var1) {
      return this.fwtGATYfZB[var1];
   }

   @Override
   public boolean geometrySmall(int var1) {
      byte var2 = this.fHZyePdceE[var1];
      if (var2 == 0) {
         var2 = (byte)(this.mTrYYyYhVl(var1) ? 1 : 2);
         this.fHZyePdceE[var1] = var2;
      }

      return var2 == 1;
   }

   private synchronized boolean mTrYYyYhVl(int var1) {
      int var2 = this.fwtGATYfZB[var1];
      if (var2 == 0) {
         return false;
      }

      int var3 = Integer.MAX_VALUE;
      int var4 = Integer.MIN_VALUE;
      int var5 = Integer.MAX_VALUE;
      int var6 = Integer.MIN_VALUE;
      int var7 = this.fIGLFnUozK[var1];

      for (int var8 = 0; var8 < var2; var8++) {
         int var9 = (var7 + var8) * 16;

         for (int var10 = 0; var10 < 4; var10++) {
            int var11 = this.fIuThCVBqD.getInt(var9 + var10 * 4) & 65535;
            int var12 = this.fIuThCVBqD.getInt(var9 + var10 * 4 + 1) & 65535;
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
      return this.fWextNJmqI.getByte(this.fIGLFnUozK[var1] + var2);
   }

   private static int mzJNLarsAk(int[] var0, int var1) {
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
      if (!fKZxyIZkAt && var3 > 0 && var3 < 16384 && this.fwtGATYfZB[var3] != 0) {
         long var4 = this.fJjfwxVqgT.getLong(this.fIGLFnUozK[var1] + var2);
         if (var4 < 0L) {
            return false;
         }

         int var6 = (int)(var4 >>> 56);
         if (var6 != this.geometryCull(var1, var2)) {
            return false;
         }

         int var7 = this.fSfdAcuBdX[var1] & 4194303;
         int var8 = this.fSfdAcuBdX[var3] & 4194303;
         if (var7 == var8 && (var7 == 0 || (var7 & 3) == 1 && var6 < 2)) {
            int var9 = this.fIGLFnUozK[var3];
            int var10 = 0;

            for (int var11 = this.fwtGATYfZB[var3]; var10 < var11; var10++) {
               long var12 = this.fJjfwxVqgT.getLong(var9 + var10);
               if (var12 >= 0L && (int)(var12 >>> 56) == (var6 ^ 1) && mmhMvPNzND(var12, var4)) {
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

   private static boolean mmhMvPNzND(long var0, long var2) {
      return (var0 & 16383L) <= (var2 & 16383L)
         && (var0 >>> 14 & 16383L) >= (var2 >>> 14 & 16383L)
         && (var0 >>> 28 & 16383L) <= (var2 >>> 28 & 16383L)
         && (var0 >>> 42 & 16383L) >= (var2 >>> 42 & 16383L);
   }

   private static long mclRnxbwOh(int[] var0, int var1) {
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
      return this.fIuThCVBqD.getInt((this.fIGLFnUozK[var1] + var2) * 16 + 1) >>> 26 & 7;
   }

   @Override
   public synchronized int[] geometryData() {
      return this.fIuThCVBqD.elements();
   }

   @Override
   public int geometryFirst(int var1) {
      return this.fIGLFnUozK[var1];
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
      return this.fIuThCVBqD.size() / 16;
   }

   public synchronized int[] geometryQuadsFrom(int var1, int var2) {
      return Arrays.copyOfRange(this.fIuThCVBqD.elements(), var1 * 16, var2 * 16);
   }

   public synchronized int[] geometryHeaders(int var1, int var2) {
      int[] var3 = new int[(var2 - var1) * 4];

      for (int var4 = var1; var4 < var2; var4++) {
         var3[(var4 - var1) * 4] = this.fIGLFnUozK[var4];
         var3[(var4 - var1) * 4 + 1] = this.fwtGATYfZB[var4];
         var3[(var4 - var1) * 4 + 2] = this.fSfdAcuBdX[var4];
      }

      return var3;
   }

   public synchronized String geometryStats() {
      int var1 = 0;

      for (int var2 = 0; var2 < this.count; var2++) {
         var1 += this.fwtGATYfZB[var2] > 0 ? 1 : 0;
      }

      return var1 + " models w/ their own quads, " + this.geometryQuadCount() + " quads";
   }

   private static int masFnIpxFz(float var0) {
      return J17.clamp(Math.round((var0 + 1.0F) * 8192.0F), 0, 65535);
   }

   private static int mgNXYieycP(float var0, float var1, float var2) {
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

      int var6 = J17.clamp(Math.round((var4 * 0.5F + 0.5F) * 255.0F), 0, 255);
      int var7 = J17.clamp(Math.round((var5 * 0.5F + 0.5F) * 255.0F), 0, 255);
      return var6 << 8 | var7;
   }

   private static int[] mLpsFRRsPJ(int[] var0, int var1) {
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
                        var12 = mhbRAaGiSz(var0, var9 * 16 + (var13 + var11 & 3) * 4, var5 * 16 + (3 - var13) * 4);
                     }

                     if (var12 && (var11 == 0 || (var8 & 8192) == 0) && moaJHlMevF(var0, var5)) {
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

   private static boolean mhbRAaGiSz(int[] var0, int var1, int var2) {
      return var0[var1] == var0[var2] && (var0[var1 + 1] & 65535) == (var0[var2 + 1] & 65535);
   }

   private static boolean moaJHlMevF(int[] var0, int var1) {
      for (int var2 = 0; var2 < 4; var2++) {
         for (int var3 = var2 + 1; var3 < 4; var3++) {
            if (mhbRAaGiSz(var0, var1 * 16 + var2 * 4, var1 * 16 + var3 * 4)) {
               return false;
            }
         }
      }

      return true;
   }

   private static float mIqXCtLVzx(float var0, float var1, float var2) {
      float var3 = var0 < var1 ? 1.0F : -1.0F;
      float var4 = (Math.round(var0 * 32768.0F) + (int)var3 & 32767) / 32768.0F;
      double var5 = Util.m_137581_() == OS.OSX ? 16.0 : 256.0;
      float var7 = (float)(3.0517578E-5F - 1.0 / var2 / var5);
      return var3 * var7 + var4;
   }

   private void msXYlFfBFP(BlockState var1, int var2) {
      this.fwtGATYfZB[var2] = 0;
      if (GEOMETRY && this.fjyTEkiFsL && this.fFrHOdCach.mPbmheuQaa() && (!this.fhxkzZULMJ.isEmpty() || !this.fQHdvzGSDv.isEmpty())) {
         byte var3 = 0;

         for (CnIZwnurjb.NbmUZByzfF var5 : this.fQHdvzGSDv) {
            var3 += var5.bothSides() ? 2 : 1;
         }

         int var21 = this.fhxkzZULMJ.size();
         int var22 = var21 + var3;
         int[] var6 = new int[var22 * 16];
         int var7 = var21;

         for (int var8 = 0; var8 < this.fQHdvzGSDv.size(); var8++) {
            CnIZwnurjb.NbmUZByzfF var9 = this.fQHdvzGSDv.get(var8);
            int var10 = 0;

            for (int var11 = 0; var11 < var8; var11++) {
               if (Arrays.equals(this.fQHdvzGSDv.get(var11).xyz(), var9.xyz())) {
                  var10++;
               }
            }

            var10 = Math.min(var10, 15);

            for (int var33 = 0; var33 < (var9.bothSides() ? 2 : 1); var33++) {
               float var12 = var33 == 0 ? 1.0F : -1.0F;
               int var13 = Direction.m_122372_(var9.nx() * var12, var9.ny() * var12, var9.nz() * var12).m_122411_();
               int var14 = var13 | var10 << 5 | 6144 | 8192 | (var9.cutout() ? 16384 : 0);
               int var15 = var9.color();
               int[] var16 = new int[]{
                  var14,
                  (var15 >> 16 & 0xFF) << 8 | var15 >> 8 & 0xFF,
                  (var15 & 0xFF) << 8 | var15 >>> 24,
                  mgNXYieycP(var9.nx() * var12, var9.ny() * var12, var9.nz() * var12)
               };

               for (int var17 = 0; var17 < 4; var17++) {
                  int var18 = var33 == 0 ? var17 : 3 - var17;
                  int var19 = var7 * 16 + var17 * 4;
                  float[] var20 = var9.xyz();
                  var6[var19] = masFnIpxFz(var20[var18 * 3]) | masFnIpxFz(var20[var18 * 3 + 1]) << 16;
                  var6[var19 + 1] = masFnIpxFz(var20[var18 * 3 + 2]) | var16[var17] << 16;
                  var6[var19 + 2] = Float.floatToRawIntBits(var9.uv()[var18 * 2]);
                  var6[var19 + 3] = Float.floatToRawIntBits(var9.uv()[var18 * 2 + 1]);
               }

               var7++;
            }
         }

         for (int var24 = 0; var24 < var21; var24++) {
            BakedQuad var26 = this.fhxkzZULMJ.get(var24);
            int var29 = var26.m_111306_().m_122411_()
               | (var26.m_111304_() ? 8 : 0)
               | (var26.m_111307_() ? 16 : 0)
               | (this.fUQAplBSOF.getBoolean(var24) ? 512 : 0)
               | this.fvnviopNsL.getInt(var24) << 10;
            float var34 = 0.0F;
            float var37 = 0.0F;

            for (int var39 = 0; var39 < 4; var39++) {
               var34 += CkLPtUbmMz.u(var26, var39) * 0.25F;
               var37 += CkLPtUbmMz.v(var26, var39) * 0.25F;
            }

            TextureAtlasSprite var40 = var26.m_173410_();
            float var42 = var40.m_245424_().m_246492_() / Math.max(var40.m_118410_() - var40.m_118409_(), 1.0E-6F);
            float var43 = var40.m_245424_().m_245330_() / Math.max(var40.m_118412_() - var40.m_118411_(), 1.0E-6F);

            for (int var45 = 0; var45 < 4; var45++) {
               Vector3f var47 = CkLPtUbmMz.position(var26, var45);
               int var48 = var24 * 16 + var45 * 4;
               var6[var48] = masFnIpxFz(var47.x()) | masFnIpxFz(var47.y()) << 16;
               var6[var48 + 1] = masFnIpxFz(var47.z()) | (var45 == 0 ? var29 : 0) << 16;
               float var49 = CkLPtUbmMz.u(var26, var45);
               float var50 = CkLPtUbmMz.v(var26, var45);
               var6[var48 + 2] = Float.floatToRawIntBits(fxJGOQZGJS ? mIqXCtLVzx(var49, var34, var42) : var49);
               var6[var48 + 3] = Float.floatToRawIntBits(fxJGOQZGJS ? mIqXCtLVzx(var50, var37, var43) : var50);
            }
         }

         var6 = fzEtpGzatN ? mLpsFRRsPJ(var6, var22) : var6;
         CtsZTmlPsa.NMuFHedNHl var25 = new CtsZTmlPsa.NMuFHedNHl(null, var6);
         Integer var27 = this.fcYKXovMLB.get(var25);
         if (var27 == null) {
            var27 = this.fIuThCVBqD.size() / 16;
            this.fIuThCVBqD.addElements(this.fIuThCVBqD.size(), var6);

            for (int var30 = 0; var30 < var22; var30++) {
               this.fJjfwxVqgT.add(mclRnxbwOh(var6, var30));
               this.fWextNJmqI.add((byte)mzJNLarsAk(var6, var30));
            }

            this.fcYKXovMLB.put(var25, var27);
         }

         this.fIGLFnUozK[var2] = var27;
         this.fwtGATYfZB[var2] = var22;

         for (int var31 = 0; var31 < 6; var31++) {
            if (this.hasFace(var2, var31)) {
               this.gpu[var2 * 12 + 9] = this.gpu[var2 * 12 + 9] | 8192 | (this.fQHdvzGSDv.isEmpty() ? 0 : 16384);
               break;
            }
         }

         int var32 = 0;
         if (var1.m_271730_()) {
            double var35 = 0.0;
            double var41 = 0.0;

            for (int var44 = 0; var44 < 4096; var44++) {
               Vec3 var46 = var1.m_60824_(EmptyBlockGetter.INSTANCE, new BlockPos(var44 & 63, 0, var44 >> 6));
               var35 = Math.max(var35, Math.max(Math.abs(var46.f_82479_), Math.abs(var46.f_82481_)));
               var41 = Math.min(var41, var46.f_82480_);
            }

            var32 = (var41 < 0.0 ? 2 : 1) | (int)Math.round(var35 * 1024.0) << 2 | (int)Math.round(-var41 * 1024.0) << 12;
         }

         RenderType var36 = ItemBlockRenderTypes.m_109282_(var1);
         int var38 = var36 == RenderType.m_110457_() ? 1 : (var36 != RenderType.m_110463_() && var36 != RenderType.m_110503_() ? 0 : 2);
         this.fSfdAcuBdX[var2] = var32 | var38 << 22;
      }
   }

   public synchronized int[] takeDirtyRange(int[][] var1) {
      if (this.ftwqTjPrrB >= this.fsnSefXniG) {
         return null;
      }

      int var2 = this.ftwqTjPrrB;
      int var3 = this.fsnSefXniG;
      var1[0] = Arrays.copyOfRange(this.gpu, var2 * 12, var3 * 12);
      if (var1.length > 1) {
         var1[1] = this.geometryHeaders(var2, var3);
      }

      this.ftwqTjPrrB = var3;
      this.fsnSefXniG = var3;
      return new int[]{var2, var3};
   }

   public boolean rebakeSwapped() {
      BlockModelShaper var1 = this.models.m_119430_();
      ArrayList var2 = new ArrayList();

      for (Entry var4 : this.fuDbqcEogb.entrySet()) {
         if (var1.m_110893_((BlockState)var4.getKey()) != var4.getValue()) {
            var2.add((BlockState)var4.getKey());
         }
      }

      if (var2.isEmpty()) {
         return false;
      }

      synchronized (this) {
         for (BlockState var5 : var2) {
            this.ids.remove(var5);
            this.fuDbqcEogb.remove(var5);
         }

         for (BlockState var10 : var2) {
            this.mSdyfgjLHL(var10);
         }
      }

      this.fiolHXAtyf = this.fiolHXAtyf + var2.size();
      return true;
   }

   public int swappedStates() {
      return this.fiolHXAtyf;
   }

   private synchronized int mSdyfgjLHL(BlockState var1) {
      Integer var2 = this.ids.get(var1);
      if (var2 != null) {
         return var2;
      }

      this.fuDbqcEogb.put(var1, this.models.m_119430_().m_110893_(var1));
      if (!var1.m_60795_()
         && (var1.m_60799_() != RenderShape.INVISIBLE || !var1.m_60819_().m_76178_() || this.fDsqYjvNES.mnqhdIywgf(var1))
         && (
            fyTpluqWeZ == null
               || var1.m_60734_() instanceof LiquidBlock
               || fyTpluqWeZ.contains(BuiltInRegistries.f_256975_.m_7981_(var1.m_60734_()).m_135815_())
         )) {
         List var3 = this.fvjSQWCrFR.get(var1.m_60734_());
         if (this.count >= 15360 && var3 != null) {
            BlockState var12 = (BlockState)var3.get(0);
            byte var13 = -1;

            for (BlockState var16 : var3) {
               byte var8 = 0;

               for (Property var10 : var1.m_61147_()) {
                  var8 += var1.m_61143_(var10).equals(var16.m_61143_(var10)) ? 1 : 0;
               }

               if (var8 > var13) {
                  var13 = var8;
                  var12 = var16;
               }
            }

            int var15 = this.ids.get(var12);
            this.foQhziQhCn++;
            this.ids.put(var1, var15);
            return var15;
         } else {
            if (this.count >= 16384) {
               this.fFsoGXhEvl++;
               return 0;
            }

            int var4 = this.count;

            int var5;
            try {
               var5 = this.macoKzlQHf(var1, var4);
            } catch (RuntimeException var11) {
               SGVulkanite.LOGGER.warn("Could not bake {}, it is drawn as air", var1, var11);
               this.ids.put(var1, 0);
               return 0;
            }

            CtsZTmlPsa.NMuFHedNHl var6 = this.mebmILfdqQ(var1, var4, var5);
            Integer var7 = this.fenLhttqkl.putIfAbsent(var6, var4);
            if (var7 != null) {
               this.clear(var4, var5);
               this.ids.put(var1, var7);
               return var7;
            }

            this.count = var4 + var5;
            this.ftwqTjPrrB = Math.min(this.ftwqTjPrrB, var4);
            this.fsnSefXniG = Math.max(this.fsnSefXniG, var4 + var5);
            this.fAcjhLAPfH[var4] = var1;
            if (var5 == 2) {
               this.fAcjhLAPfH[var4 + 1] = var1;
            }

            this.ids.put(var1, var4);
            this.fvjSQWCrFR.computeIfAbsent(var1.m_60734_(), var0 -> new ArrayList<>()).add(var1);
            this.mjOAIWdKqh();
            return var4;
         }
      } else {
         this.ids.put(var1, 0);
         return 0;
      }
   }

   private void mjOAIWdKqh() {
      this.fBmsMtkgau = new CtsZTmlPsa.NyfLMdMiex(this.count, this.fIuThCVBqD.elements(), this.fIuThCVBqD.size());
   }

   public int publishedModels() {
      return this.fBmsMtkgau.models();
   }

   public int publishedQuadCount() {
      return this.fBmsMtkgau.quadInts() / 16;
   }

   public int[] publishedQuads(int var1, int var2) {
      return Arrays.copyOfRange(this.fBmsMtkgau.quads(), var1 * 16, var2 * 16);
   }

   public int[] publishedRows(int var1, int var2) {
      CtsZTmlPsa.NyfLMdMiex var3 = this.fBmsMtkgau;
      return Arrays.copyOfRange(this.gpu, var1 * 12, Math.min(var2, var3.models()) * 12);
   }

   public int[] publishedHeaders(int var1, int var2) {
      CtsZTmlPsa.NyfLMdMiex var3 = this.fBmsMtkgau;
      int[] var4 = new int[(var2 - var1) * 4];

      for (int var5 = var1; var5 < Math.min(var2, var3.models()); var5++) {
         var4[(var5 - var1) * 4] = this.fIGLFnUozK[var5];
         var4[(var5 - var1) * 4 + 1] = this.fwtGATYfZB[var5];
         var4[(var5 - var1) * 4 + 2] = this.fSfdAcuBdX[var5];
      }

      return var4;
   }

   public boolean refreshConstantTints() {
      boolean var1 = false;

      for (CtsZTmlPsa.NhaJckVGwb var3 : this.flMcSgARru) {
         int[] var4;
         try {
            var4 = CBegIwFgHg.classify(this.fAJVBKLhRA, var3.state(), var3.layer());
         } catch (RuntimeException var6) {
            continue;
         }

         int var5 = var3.id() * 12 + 10;
         if (var4[0] == 5 && this.gpu[var5] != var4[1]) {
            this.gpu[var5] = var4[1];
            this.fhhAPwSOOP = this.fhhAPwSOOP < 0 ? var3.id() : Math.min(this.fhhAPwSOOP, var3.id());
            this.fZMOfCulVv = Math.max(this.fZMOfCulVv, var3.id());
            var1 = true;
         }
      }

      return var1;
   }

   public int @Nullable [] takeTintRows() {
      if (this.fhhAPwSOOP < 0) {
         return null;
      }

      int[] var1 = new int[]{this.fhhAPwSOOP, this.fZMOfCulVv + 1};
      this.fhhAPwSOOP = -1;
      this.fZMOfCulVv = -1;
      return var1;
   }

   private CtsZTmlPsa.NMuFHedNHl mebmILfdqQ(BlockState var1, int var2, int var3) {
      byte var4 = 20;
      int[] var5 = new int[var3 * var4 + 1];
      var5[0] = var3;

      for (int var6 = 0; var6 < var3; var6++) {
         int var7 = 1 + var6 * var4;
         System.arraycopy(this.gpu, (var2 + var6) * 12, var5, var7, 12);
         var5[var7 + 12] = this.fcIdTmrNsN[var2 + var6];
         var5[var7 + 12 + 1] = this.fuymfpWFWQ[var2 + var6];
         var5[var7 + 12 + 2] = this.fBNPkTnudO[var2 + var6];
         var5[var7 + 12 + 3] = this.fjiTxqYEVK[var2 + var6] == 0 ? 0 : this.fjiTxqYEVK[var2 + var6] - var2;
         var5[var7 + 12 + 4] = this.fzHaVCZyEl[var2 + var6] == 0 ? 0 : this.fzHaVCZyEl[var2 + var6] - var2;
         var5[var7 + 12 + 5] = this.fIGLFnUozK[var2 + var6];
         var5[var7 + 12 + 6] = this.fwtGATYfZB[var2 + var6];
         var5[var7 + 12 + 7] = this.fSfdAcuBdX[var2 + var6];
      }

      return new CtsZTmlPsa.NMuFHedNHl(var1.m_60734_(), var5);
   }

   private void clear(int var1, int var2) {
      for (int var3 = var1; var3 < var1 + var2; var3++) {
         Arrays.fill(this.gpu, var3 * 12, (var3 + 1) * 12, 0);
         this.fcIdTmrNsN[var3] = 0;
         this.fuymfpWFWQ[var3] = 0;
         this.fBNPkTnudO[var3] = 0;
         this.fjiTxqYEVK[var3] = 0;
         this.fvxGuvSvFA[var3] = 0;
         this.fzHaVCZyEl[var3] = 0;
         this.fRAitKahYk[var3] = 0;
         this.fIGLFnUozK[var3] = 0;
         this.fwtGATYfZB[var3] = 0;
         this.fSfdAcuBdX[var3] = 0;
      }
   }

   private int macoKzlQHf(BlockState var1, int var2) {
      this.fhxkzZULMJ.clear();
      this.fQHdvzGSDv.clear();
      this.fvnviopNsL.clear();
      this.fUQAplBSOF.clear();
      this.fjyTEkiFsL = false;
      int var3 = this.mqhVLaqXmJ(var1, var2);
      this.msXYlFfBFP(var1, var2);
      return var3;
   }

   private List<BakedQuad> @Nullable [] placedQuads(BakedModel var1, BlockState var2) {
      try {
         return ClientPlatform.IT.placedQuads(var1, var2, DynamicTrees.column(var2), DynamicTrees.AT, RandomSource.m_216335_(42L));
      } catch (RuntimeException | LinkageError var4) {
         SGVulkanite.LOGGER.warn("Could not bake {} in place, its loose model is used", var2, var4);
         return null;
      }
   }

   private int mqhVLaqXmJ(BlockState var1, int var2) {
      CehVyoxnKr var3 = this.fFrHOdCach;
      var3.reset();
      boolean var4 = false;
      boolean var5 = true;
      int var6 = -1;
      ArrayList var7 = new ArrayList();
      if (var1.m_60799_() != RenderShape.INVISIBLE) {
         BakedModel var8 = this.models.m_119430_().m_110893_(var1);
         List[] var9 = DynamicTrees.branch(var1) ? this.placedQuads(var8, var1) : null;
         var7.add(new CkLPtUbmMz(var8, var1, () -> RandomSource.m_216335_(42L), var9));
      }

      boolean var22 = false;
      var4 = ItemBlockRenderTypes.m_109282_(var1) == RenderType.m_110466_();

      for (CkLPtUbmMz var10 : var7) {
         for (Direction var14 : fdOhoONnZv) {
            for (BakedQuad var16 : var10.getQuads(var14)) {
               var22 = true;
               this.fhxkzZULMJ.add(var16);
               this.fvnviopNsL.add(var14 == null ? 6 : var14.m_122411_());
               this.fUQAplBSOF.add(var10.model().m_7541_());
               var5 &= var16.m_111307_();
               if (var16.m_111304_() && var6 < 0) {
                  var6 = var16.m_111305_();
               }

               var3.mPInVUenKt(var16);
            }
         }
      }

      List var24 = this.fDsqYjvNES.look(var1);
      if (var24 != null) {
         for (CnIZwnurjb.NbmUZByzfF var27 : var24) {
            var22 = true;
            this.fQHdvzGSDv.add(var27);
            var3.mbdTIyUsrW(var27.xyz(), var27.uv(), this.fDsqYjvNES, var27.color());
         }
      }

      FluidState var26 = var1.m_60819_();
      if (!var26.m_76178_()) {
         this.fuymfpWFWQ[var2] = (byte)J17.clamp(var26.m_76186_(), 1, 8);
         Fluid var28 = var26.m_76152_() instanceof FlowingFluid var30 ? var30.m_5613_() : var26.m_76152_();
         this.fBNPkTnudO[var2] = BuiltInRegistries.f_257020_.m_7447_(var28) + 1;
      }

      int var29 = 0;
      int var31 = -1;
      boolean var33 = !var22 && !var26.m_76178_();
      if (var33) {
         ClientPlatform.FluidLook var34 = ClientPlatform.IT.fluid(var26);
         var4 = ItemBlockRenderTypes.m_109287_(var26) == RenderType.m_110466_();
         int[] var37 = var34 == null ? new int[]{0, -1} : CBegIwFgHg.classifyFluid(var34, var26);
         boolean var39 = var37[0] != 0;
         if (var34 != null) {
            TextureAtlasSprite[] var17 = var34.sprites(var26);
            var3.mnLIqxUdJO(var17[0], var17.length > 1 && var17[1] != null ? var17[1] : var17[0], var26.m_76186_(), this.fGVgHoZPTh, var39);
         }

         var29 = var37[0];
         var31 = var37[1];
      } else if (var6 >= 0) {
         int[] var35 = CBegIwFgHg.classify(this.fAJVBKLhRA, var1, var6);
         var29 = var35[0];
         var31 = var35[1];
         if (var29 == 5) {
            this.flMcSgARru.add(new CtsZTmlPsa.NhaJckVGwb(var2, var6, var1));
         }
      }

      boolean var36 = var1.m_204336_(BlockTags.f_13035_);
      if (var36) {
         if (SGVulkanite.config().fancyLeaves) {
            var3.mZDGughngy();
         } else {
            var3.mBHdLpxkUN();
         }
      }

      this.fjyTEkiFsL = !var33 && !var36 && !var4 && var22 && !var3.mSITgGorOk() && (var1.m_60799_() == RenderShape.MODEL || !this.fQHdvzGSDv.isEmpty());
      boolean var38 = !var33 && !var36 && var2 + 1 < 16384 && var3.mGgUSHkffz();
      int var40 = var2 * 12;
      int var41 = this.mvrhoYENrd(var3, var2);
      this.gpu[var40 + 9] = var29
         | (var5 ? 8 : 0)
         | (var4 ? 16 : 0)
         | (var3.mSITgGorOk() ? 32 : 0)
         | (var1.m_60819_().m_205070_(FluidTags.f_13131_) ? 64 : 0)
         | (var1.m_60791_() & 15) << 8
         | (var33 ? 4096 : 0);
      this.gpu[var40 + 10] = var31;
      this.gpu[var40 + 11] = var33 ? 0 : this.mTOSnvVgaf(var1) << 8;
      boolean var18 = false;
      if (var33 && this.fkVlNQVrsd >= 0) {
         this.gpu[var40 + 9] = this.gpu[var40 + 9] | 128;
         this.gpu[var40 + 11] = this.fkVlNQVrsd << 8;
         int var19 = this.fkVlNQVrsd;
         var18 = (var19 & 63) != (var19 >> 6 & 63) || (var19 & 63) != (var19 >> 12 & 63) || (var19 & 63) != (var19 >> 18 & 63);
      }

      if (var4) {
         var41 |= 2;
      } else if (!var33 && (var1.m_60804_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_) || var36)) {
         var41 |= 1;
      }

      if (var1.m_60819_().m_205070_(FluidTags.f_13131_)) {
         var41 |= 512;
      }

      if (!var33 && var1.m_60792_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_) < 1.0F) {
         var41 |= 16384;
      }

      if (var33) {
         var41 |= 8192;
      }

      if (var1.m_204336_(BlockTags.f_13049_)) {
         var41 |= 1024;
      }

      if (var1.m_60819_().m_76178_()
         && !var1.m_60804_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_)
         && var1.m_60831_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_)) {
         var41 |= 4096;
      }

      if (var36 && SGVulkanite.config().fancyLeaves) {
         var41 |= 2048;
      }

      if (var18) {
         var41 &= -497;
      }

      this.fcIdTmrNsN[var2] = var41;
      boolean var42 = SGVulkanite.config().fancyLeaves;
      if (var42 && (var36 || var1.m_204336_(BlockTags.f_13106_)) && !var38 && var2 + 1 < 16384) {
         int var43 = var2 + 1;
         System.arraycopy(this.gpu, var40, this.gpu, var43 * 12, 12);
         this.gpu[var43 * 12 + 11] = 77;
         this.fcIdTmrNsN[var43] = var41;
         this.fzHaVCZyEl[var2] = var43;
         this.fRAitKahYk[var43] = var2;
         return 2;
      }

      if (!var38) {
         return 1;
      }

      var3.mmJWUQPtVk();
      int var20 = var2 + 1;
      this.fcIdTmrNsN[var20] = this.mvrhoYENrd(var3, var20) | var41 & 5634;
      System.arraycopy(this.gpu, var40 + 9, this.gpu, var20 * 12 + 9, 3);
      this.fjiTxqYEVK[var2] = var20;
      this.fvxGuvSvFA[var20] = var2;
      return 2;
   }

   private int mTOSnvVgaf(BlockState var1) {
      if (!fgMWTCukcV && var1.m_60799_() != RenderShape.INVISIBLE) {
         BakedModel var2 = this.models.m_119430_().m_110893_(var1);
         if (!(var2 instanceof WeightedBakedModel var3)) {
            return 0;
         } else {
            int var4 = ((WeightedBakedModelAccessor)var3).sgvulkanite$totalWeight();
            if (var4 != 2 && var4 != 4) {
               return 0;
            }

            final long[] var5 = new long[]{0L};
            LegacyRandomSource var6 = new LegacyRandomSource(0L) {
               public long m_188505_() {
                  return var5[0];
               }
            };
            ArrayList var7 = new ArrayList();
            List var8 = List.of(new CkLPtUbmMz(var2, var1, () -> RandomSource.m_216335_(42L)));
            int[][] var9 = this.mZDuSEylHk(var8);
            int var10 = var4 == 2 ? 1 : 2;

            for (int var11 = 0; var11 < var4; var11++) {
               var5[0] = var11;
               var7.clear();
               var7.add(new CkLPtUbmMz(var2, var1, () -> var6));
               int[][] var12 = this.mZDuSEylHk(var7);
               int var13 = CehVyoxnKr.mhFBaILWlA(var12[1], var9[1]);
               int var14 = CehVyoxnKr.mhFBaILWlA(var12[0], var9[0]);
               if (var13 < 0 || var14 < 0) {
                  return 0;
               }

               byte var15 = -2;

               for (int var16 = 2; var16 < 6; var16++) {
                  int var17 = CehVyoxnKr.mhFBaILWlA(var12[var16], var9[var16]);
                  if (var17 < 0) {
                     return 0;
                  }

                  var15 = (byte)(var15 != -2 && var15 != var17 ? -1 : var17);
               }

               var10 |= (var13 | (var15 == 4 ? 8 : 0) | (var14 == var13 ? 16 : 0)) << 2 + 5 * var11;
            }

            return var10;
         }
      } else {
         return 0;
      }
   }

   private int[][] mZDuSEylHk(List<CkLPtUbmMz> var1) {
      CehVyoxnKr var2 = this.fMjSdsxsbm;
      var2.reset();

      for (CkLPtUbmMz var4 : var1) {
         for (Direction var8 : fdOhoONnZv) {
            for (BakedQuad var10 : var4.getQuads(var8)) {
               var2.mPInVUenKt(var10);
            }
         }
      }

      int[][] var11 = new int[6][];

      for (int var12 = 0; var12 < 6; var12++) {
         var11[var12] = (int[])var2.colors(var12).clone();
      }

      return var11;
   }

   private int mvrhoYENrd(CehVyoxnKr var1, int var2) {
      int var3 = var2 * 12;
      int var4 = 0;
      boolean var5 = false;

      for (int var6 = 0; var6 < 6; var6++) {
         int var7 = var1.muhINyjlOW(var6, this.tiles);
         this.gpu[var3 + var6] = var7;
         var5 |= (var7 & 4194304) != 0;
         if (CehVyoxnKr.mXQULoFGZg(var7)) {
            var4 |= 1 << 3 + var6;
         }
      }

      this.gpu[var3 + 6] = var1.tile(0) | var1.tile(1) << 16;
      this.gpu[var3 + 7] = var1.tile(2) | var1.tile(3) << 16;
      this.gpu[var3 + 8] = var1.tile(4) | var1.tile(5) << 16;
      return var5 ? var4 : var4 | 4;
   }

   static Direction face(int var0) {
      return fxCXIOnqzy[var0];
   }

   private record NMuFHedNHl(Block block, int[] content) {
      @Override
      public boolean equals(Object var1) {
         return var1 instanceof CtsZTmlPsa.NMuFHedNHl var2 && var2.block == this.block && Arrays.equals(var2.content, this.content);
      }

      @Override
      public int hashCode() {
         return System.identityHashCode(this.block) * 31 + Arrays.hashCode(this.content);
      }
   }

   private record NhaJckVGwb(int id, int layer, BlockState state) {
   }

   private record NyfLMdMiex(int models, int[] quads, int quadInts) {
   }
}
