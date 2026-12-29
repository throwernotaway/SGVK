package mobius.sgvulkanite.p8d138c6b;

import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.commands.RenderPassDescriptor;
import com.mojang.renderpearl.api.commands.RenderPass.RenderArea;
import com.mojang.renderpearl.api.device.DeviceFeatures;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline;
import com.mojang.renderpearl.api.pipeline.IndexType;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.AddressMode;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.mojang.renderpearl.backend.opengl.GlSampler;
import com.mojang.renderpearl.backend.opengl.GlTexture;
import com.mojang.renderpearl.backend.vulkan.VulkanCommandEncoder;
import com.mojang.renderpearl.backend.vulkan.VulkanDevice;
import com.mojang.renderpearl.backend.vulkan.VulkanGpuBuffer;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.Long2IntMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.ShaderPacks;
import mobius.sgvulkanite.compat.VitrailVoxy;
import mobius.sgvulkanite.compat.VoxyPatch;
import mobius.sgvulkanite.compat.VoxyView;
import mobius.sgvulkanite.p07a3b245.CADQqePIAX;
import mobius.sgvulkanite.p07a3b245.CVoUnjoBDF;
import mobius.sgvulkanite.p07a3b245.CWMLfxCjFb;
import mobius.sgvulkanite.p07a3b245.CtBWPsvyVS;
import mobius.sgvulkanite.p07a3b245.CtsUICnAEl;
import mobius.sgvulkanite.p9b923859.CQcLIIrVsI;
import mobius.sgvulkanite.p9b923859.CUbLKSIWTX;
import mobius.sgvulkanite.p9b923859.CvxQqsAFwj;
import mobius.sgvulkanite.pb2026c75.CJGeaUVVPo;
import mobius.sgvulkanite.pb2026c75.CZnSWhZpSJ;
import mobius.sgvulkanite.pb2026c75.CcVpabWKIp;
import mobius.sgvulkanite.pb2026c75.CrSrKpLGkb;
import mobius.sgvulkanite.pb2026c75.CtzlagRUpa;
import mobius.sgvulkanite.pc9507663.CAbkHtDDTE;
import mobius.sgvulkanite.pc9507663.CNFwdzIlkO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.TextureFilteringMethod;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.util.Util;
import net.minecraft.util.Util.OS;
import net.minecraft.world.level.CardinalLighting;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import org.jspecify.annotations.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30C;
import org.lwjgl.opengl.GL32C;
import org.lwjgl.opengl.GL33C;
import org.lwjgl.opengl.GL43C;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.vulkan.VK10;
import org.lwjgl.vulkan.VkBufferCopy;
import org.lwjgl.vulkan.VkCommandBuffer;
import org.lwjgl.vulkan.VkBufferCopy.Buffer;

public final class CvRHpTQXHG implements AutoCloseable {
   public static final Object GHOST = new Object();
   static final boolean STRIP_TINT = Boolean.getBoolean("sgvulkanite.striptint");
   private static final boolean fnsUuLMgQR = Boolean.getBoolean("sgvulkanite.ghosttint");
   private static final boolean fvYIGpMQxG = Boolean.getBoolean("sgvulkanite.lodtint");
   private static final boolean fASQRALnuz = Boolean.getBoolean("sgvulkanite.waterroles");
   private @Nullable List<CvRHpTQXHG.NbQyEZYGHw> splitFrom;
   private long fZJPwwqDPg = Long.MIN_VALUE;
   private List<CvRHpTQXHG.NbQyEZYGHw> fAKTvkMuSZ = List.of();
   private List<CvRHpTQXHG.NbQyEZYGHw> fdgYdwcgLf = List.of();
   public static volatile boolean gpuCulling = true;
   public static volatile boolean drawWater = true;
   public static volatile boolean drawBeams = true;
   public static volatile boolean ambientOcclusion = true;
   public static volatile boolean halfPlain;
   public static volatile boolean depthRemap = true;
   public static volatile float depthScale = 1.0F;
   public static volatile boolean vanillaAo = true;
   public static volatile boolean edgeSmoothing = true;
   public static volatile boolean drawSolid = true;
   public static volatile boolean biomeBlend = true;
   public static volatile boolean smoothLight = !"false".equals(System.getProperty("sgvulkanite.smoothlight"));
   public static volatile boolean visibilityBuffer = true;
   public static volatile boolean visArenas = !"false".equals(System.getProperty("sgvulkanite.visarenas"));
   private static final int fZxUOOLluP = 21;
   public static volatile boolean reuseStill = true;
   public static volatile int ablate;
   public static volatile boolean fusedAo = true;
   public static volatile boolean cpuCulling = true;
   private final CssftolvBo fZvjuQxehs = new CssftolvBo();
   public static volatile int translucentLayers = 3;
   private @Nullable CRmIlzgGyD culler;
   private boolean fkCowhvxad;
   public static volatile boolean solidPass = !"false".equals(System.getProperty("sgvulkanite.solidpass"));
   public static volatile int lastSolid;
   public static volatile long lastSolidQuads;
   public static volatile long lastCutQuads;
   public static final int MASK_SIZE = 128;
   private static final int fVWrbRpyle = 4194304;
   private static final int fMYpfKiLxw = 384;
   private static final int fuFGdJmTuI = 3;
   private static final int faaRmEYDkC = 20;
   private static final int fjjNpcEjCr = 262144;
   private static final int fiCHQdisiD = 1024;
   private final int fsNvzEqkUf;
   private final List<CqmozOFnhh> fBeclddohs = new ArrayList<>();
   private FaceAtlas fhRmlNkVzZ;
   private boolean fTEVeKnwLu = true;
   private final GpuBuffer fWFDcnffTR;
   private final GpuBuffer fRraSnnAPp;
   private final CsdpMscHYn seam = new CsdpMscHYn();
   private final GpuBuffer feDBazgTAI;
   private final CscKGHNhyl fpwqphEdpv;
   private final TileMasks ftlMVbZcZZ = new TileMasks();
   private final VanillaFade fTnBcWxOMw = new VanillaFade();
   private @Nullable CoDXcOWLVx pack;
   private @Nullable CNFwdzIlkO models;
   private @Nullable ByteBuffer vanillaMask;
   private int fLXoqJjLeh;
   private int fdbVICfOym;
   private long frRVzWMOEe;
   private @Nullable GpuTextureView averageView;
   public static final int PYRAMID_LEVELS = 8;
   public static final int PYRAMID_BYTES;
   private boolean fswVKrwuaX;
   private final GpuBuffer[] fDSeDTceHS = new GpuBuffer[3];
   private final GpuBuffer[] fHsHvzyMfp = new GpuBuffer[3];
   private final GpuBuffer[] fUQQeXhdgU = new GpuBuffer[3];
   private final int[] fWYcaUWKGL = new int[3];
   private final List<long[]> fTtEcAgJOL = new ArrayList<>();
   private int fPqDKYJaSQ;
   private @Nullable GpuBuffer modelQuads;
   private @Nullable GpuBuffer beamBuffer;
   private int fUYaLutrYA;
   private int fQrwgtFlfr;
   private int frgjVpacAs;
   private int fTBfpmfErw;
   private List<CvRHpTQXHG.NbQyEZYGHw> fWPayfEZeL = List.of();
   public static volatile int modelRepeat;
   public static volatile boolean timeModelPass;
   public static volatile boolean timeWaterPass;
   public static long waterPassNanos;
   public static int waterPassFrames;
   public static long waterQuads;
   public static long waterDraws;
   public static long waterSamples;
   private int fVklGaNbpw;
   public static volatile int waterTest;
   public static long modelPassNanos;
   public static int modelPassFrames;
   public static volatile int modelSmoothPixels;
   public static volatile boolean bakedModelLight;
   public static volatile boolean cullModelPixels;
   public static volatile boolean cullModels;
   public static volatile boolean drawGeometry;
   public static volatile float modelFarPixels;
   public static volatile float blockPixelsAtOne;
   public static volatile float innerLeafPixels;
   private long fgoilHGfjQ;
   private final boolean fuXiiErpGi;
   private final int fVcVWTlJAR;
   private final @Nullable VulkanDevice vulkan;
   private boolean fgsGUeCqxf = true;
   private boolean fobddFrwQj = true;
   private final CvRHpTQXHG.NLMmDsagXu frOuZHaoEQ = new CvRHpTQXHG.NLMmDsagXu("SGVulkanite ao color", false);
   private final CvRHpTQXHG.NLMmDsagXu fHTZDxmsDh = new CvRHpTQXHG.NLMmDsagXu("SGVulkanite edge color", false);
   private final CvRHpTQXHG.NLMmDsagXu fKTHLfGtGy = new CvRHpTQXHG.NLMmDsagXu("SGVulkanite half composite depth", true);
   private boolean frbYrjtqkk;
   private boolean fRjJktNWjp;
   private final CvRHpTQXHG.NsTtjHBJtY fvOwZKoZtM = new CvRHpTQXHG.NsTtjHBJtY();
   static final boolean SHADE_PASSES;
   static final boolean ARENA_DEPTH;
   private static final float fcIqYXVBlk = 4.0F;
   private static final float fOccWZeYKh = 4.0F;
   private static final float fKjlskWuTF = 6.0F;
   private float quality = 1.0F;
   private @Nullable CompletableFuture<GpuBuffer> spare;
   private static final Executor fUuZwmbqnI;
   public double lastArenaMillis;
   public double lastStagingMillis;
   private final CVoUnjoBDF.@Nullable NytyOAgrwB[] staging;
   private final long[] fnvEAjqAdI = new long[3];
   private final List<long[]> fIvosMOyEx = new ArrayList<>();
   private final List<CVoUnjoBDF.NytyOAgrwB> fiMbbwKLBa = new ArrayList<>();
   private final List<Long> fmyWOptuPq = new ArrayList<>();
   private static final boolean fTTnRVJMHT;
   private long fPldqzMkpq = -1L;
   private boolean fhZrMMeypN;
   private static final boolean fRiUdsSpVE;
   private final List<long[]> fvgrcCBTEH = new ArrayList<>();
   private final List<long[]> fuHFXfgGHl = new ArrayList<>();
   public static long staleDraws;
   public static final long[] SYNC_NANOS;
   private final long[] fZPtonbUNL = new long[1];
   private final long[] fRohzOOWuQ = new long[3];
   private final int[][][][] fLNZAYEWIO = new int[3][][][];
   public static long waterIssued;
   public static volatile boolean waterRefs;
   private static final int fytqvdjRbb = 16;
   public static volatile boolean waterCull;
   public static volatile int waterCullTest;
   public static long waterCullRuns;
   public static long waterCullFrames;
   private int[][] fYKyTUveqp = new int[0][];
   private int fcxIfxxgVt;
   private int fPBxAeMMuO;
   private int fVzTPnzbMV;
   private long fBjciIvojy = Long.MIN_VALUE;
   private @Nullable GpuBuffer waterCulledOut;
   private final GpuBuffer[] fUGgHWrItN = new GpuBuffer[3];
   private final int[] fDflRKrtDB = new int[3];
   private final long[] fWwjQXgsra = new long[3];
   private long fUZiMSoHay = Long.MIN_VALUE;
   private int @Nullable [] builtWaterRefs;
   private int fWfWdIOcAk;
   private int[][][] fnMGjjcUiW = new int[2][][];
   public static final long[] WATER_REF_NANOS;
   private static final int fbFIfwrler = 65536;
   private static final int fJUdvbhNlb = 16384;
   private static final int fHkWXoqwVC = 64;
   private static final int ffaHUxqJwy = 32;
   private final GpuBuffer[] fcyVyecEjZ;
   private final int[] fqCuhcZvKj;
   private int[][] fQEfZJuLPT;
   private @Nullable Object modelCompiled;
   private @Nullable Map<String, Integer> modelNames;
   private @Nullable Object waterCompiled;
   private @Nullable Map<String, Integer> waterNames;
   private final Matrix4f fbxAymfPsa;
   private CvRHpTQXHG.@Nullable NoNEoQlwsY packWaterFrame;
   private int fISsLNXfJU;
   private boolean fFvGARpAxK;
   private @Nullable Matrix4f vitrailToVanilla;
   private static final boolean fVgcQFKsED;
   private boolean fUAVelTRYd;
   public static volatile boolean packModelsOn;
   public static int stillFrames;
   private long feLKfiyuif;
   private @Nullable GpuBuffer culledBuffer;
   private final Matrix4f fkvgtAXaBk;
   private double fiagxMsvHy;
   private double fbcKexIFhw;
   private double fEywuGdHpd;
   private int fQNjjGvUEH;
   private int fuDVkAnSIC;
   private boolean fXSjWniuZd;
   private @Nullable GpuTexture idTexture;
   private @Nullable GpuTextureView idView;
   private boolean fISMsnTUPh;
   private final Long2ObjectMap<GpuBuffer> fzOHcXLWyf;
   private @Nullable GpuSampler idSampler;
   private @Nullable GpuTexture arenaDepthTexture;
   private @Nullable GpuTextureView arenaDepthView;
   private @Nullable GpuSampler terrainSampler;
   private int fxNjHShAAc;
   private boolean fbtTywOLmT;
   private ByteBuffer fupINDgiRV;
   private long fGnbXWrDLK;
   private int fAoMNQsuVq;
   private int[][][] fcWiaMFpGJ;
   private static final boolean fSISUBpeLH;
   public static final int BOTH_SIDES_REACH = 512;
   private static double fMxjrAkqrr;
   private static double fvWVLoZIZI;
   private static double fYihSpwGsG;
   private static long fvYfOkIKit;
   private static boolean fypNuYlaoq;
   private static boolean ffNxCPsTPu;
   private static ClientLevel fBbZkXHAJg;
   private static boolean fmgKqdTKyt;

   private static boolean mJrlEgXRJo(List<CvRHpTQXHG.NbQyEZYGHw> var0) {
      for (CvRHpTQXHG.NbQyEZYGHw var2 : var0) {
         if (var2.owner() == GHOST) {
            return true;
         }
      }

      return false;
   }

   private static List<CvRHpTQXHG.NbQyEZYGHw> mCmUKoogHt(List<CvRHpTQXHG.NbQyEZYGHw> var0, boolean var1) {
      ArrayList var2 = new ArrayList();

      for (CvRHpTQXHG.NbQyEZYGHw var4 : var0) {
         if (var4.owner() == GHOST == var1) {
            var2.add(var4);
         }
      }

      return var2;
   }

   public static Matrix4f scaleDepth(Matrix4fc var0, float var1) {
      Matrix4f var2 = new Matrix4f(var0);
      return var2.m32(var2.m32() * var1);
   }

   static boolean smoothLightOn() {
      return smoothLight && (Boolean)Minecraft.getInstance().options.ambientOcclusion().get();
   }

   public String gpuTimes() {
      return this.culler != null && gpuCulling
         ? String.format(
            Locale.ROOT,
            "GPU: cull %.2f ms (%s), lod draw %.2f ms, %,d quads after culling (%,d waited on depth)%s",
            this.culler.cullMillis(),
            this.culler.cullSplit(),
            this.culler.drawMillis(),
            this.culler.lastVisible(),
            this.culler.lastDeferred(),
            this.moYYicDJGN()
         )
         : null;
   }

   public int[] waterKept() {
      return this.culler == null ? new int[]{0, 0} : this.culler.lastWater();
   }

   private String moYYicDJGN() {
      int[] var1 = this.culler.lastWater();
      return var1[1] != 0 && waterCull ? String.format(Locale.ROOT, ", water %,d of %,d", var1[0], var1[1]) : "";
   }

   public int visibleQuads() {
      if (this.culler == null) {
         return this.mlxHPdVHpi() ? (int)this.fZvjuQxehs.fMvJGQWgEL : -1;
      } else {
         return gpuCulling ? this.culler.lastVisible() : -1;
      }
   }

   private boolean mlxHPdVHpi() {
      return this.vulkan == null && this.culler == null && cpuCulling && !this.fuXiiErpGi;
   }

   public boolean cutsKnown() {
      return this.models != null;
   }

   public boolean cuts(int var1, int var2, boolean var3) {
      CNFwdzIlkO var4 = this.models;
      return var4 == null || var4.cuts(var1, var2, var3);
   }

   private void myVqkLTqpd(List<CvRHpTQXHG.NbQyEZYGHw> var1, CvRHpTQXHG.NoNEoQlwsY var2, List<CvRHpTQXHG.NbQyEZYGHw> var3, List<CvRHpTQXHG.NbQyEZYGHw> var4) {
      VanillaFade var5 = this.fTnBcWxOMw;
      int var6 = (var2.maskOriginX() + var5.minX) * 16 - 1;
      int var7 = (var2.maskOriginX() + var5.maxX + 1) * 16 + 1;
      int var8 = (var2.maskOriginZ() + var5.minZ) * 16 - 1;
      int var9 = (var2.maskOriginZ() + var5.maxZ + 1) * 16 + 1;
      boolean var10 = var5.minX <= var5.maxX;

      for (CvRHpTQXHG.NbQyEZYGHw var12 : var1) {
         int var13 = var12.solid();
         if (var13 > 0
            && (
               var12.owner() == null
                  || var12.owner() == GHOST
                  || this.mkxdifzmFJ(var12)
                  || var10 && var12.ox() < var7 && var12.ox() + var12.width() > var6 && var12.oz() < var9 && var12.oz() + var12.width() > var8
            )) {
            var13 = 0;
         }

         if (var13 <= 0) {
            var4.add(var12);
         } else if (var13 >= var12.count()) {
            var3.add(var12);
         } else {
            var3.add(var12.part(0, var13));
            var4.add(var12.part(var13, var12.count() - var13));
         }
      }
   }

   private boolean mkxdifzmFJ(CvRHpTQXHG.NbQyEZYGHw var1) {
      return var1.owner() instanceof CQcLIIrVsI.NsduYlpvPt var2 && this.ftlMVbZcZZ.has(var2.tileKey());
   }

   public boolean wantsCpuBoxes() {
      return this.vulkan == null && this.culler == null && !this.fuXiiErpGi;
   }

   public void setVanillaFade(ByteBuffer var1, long var2) {
      this.fTnBcWxOMw.set(var1, var2);
   }

   public void setVanillaMask(ByteBuffer var1, int var2, int var3, long var4) {
      if (var4 != this.frRVzWMOEe || this.vanillaMask == null) {
         if (this.vanillaMask == null) {
            this.vanillaMask = MemoryUtil.memCalloc(PYRAMID_BYTES);
         }

         buildPyramid(var1, var2, var3, this.vanillaMask);
      }

      this.fLXoqJjLeh = var2;
      this.fdbVICfOym = var3;
      this.frRVzWMOEe = var4;
   }

   static void buildPyramid(ByteBuffer var0, int var1, int var2, ByteBuffer var3) {
      short var4 = 130;

      for (int var5 = 0; var5 < var4; var5++) {
         for (int var6 = 0; var6 < var4; var6++) {
            boolean var7 = var6 < 128 && var5 < 128 && var0.get(var5 * 128 + var6) != 0;
            var3.put(var5 * var4 + var6, (byte)(var7 ? 1 : 0));
         }
      }

      int var20 = 0;
      int var21 = var4 * var4;

      for (int var22 = 1; var22 < 8; var22++) {
         int var8 = (128 >> var22) + 2;
         int var9 = (128 >> var22 - 1) + 2;
         int var10 = var1 >> var22 - 1;
         int var11 = var2 >> var22 - 1;

         for (int var12 = 0; var12 < var8; var12++) {
            for (int var13 = 0; var13 < var8; var13++) {
               int var14 = (var1 >> var22) + var13;
               int var15 = (var2 >> var22) + var12;
               boolean var16 = true;

               for (int var17 = 0; var17 < 4 && var16; var17++) {
                  int var18 = var14 * 2 + (var17 & 1) - var10;
                  int var19 = var15 * 2 + (var17 >> 1) - var11;
                  var16 = var18 >= 0 && var19 >= 0 && var18 < var9 && var19 < var9 && var3.get(var20 + var19 * var9 + var18) != 0;
               }

               var3.put(var21 + var12 * var8 + var13, (byte)(var16 ? 1 : 0));
            }
         }

         var20 = var21;
         var21 += var8 * var8;
      }
   }

   public static long biomeShiftSteps() {
      return CscKGHNhyl.shiftSteps;
   }

   public void setTileMasks(Long2IntMap var1, Long2IntMap var2) {
      this.ftlMVbZcZZ.set(var1, var2);
   }

   static float innerLeavesPacked() {
      return 256 * Math.round(Math.max(0.0F, innerLeafPixels) * 4.0F);
   }

   public void modelDraws(List<CvRHpTQXHG.NbQyEZYGHw> var1) {
      this.fWPayfEZeL = var1;
   }

   public CvRHpTQXHG(int var1, int var2, int var3) {
      Arrays.fill(this.fWwjQXgsra, Long.MIN_VALUE);
      this.fcyVyecEjZ = new GpuBuffer[3];
      this.fqCuhcZvKj = new int[3];
      this.fQEfZJuLPT = new int[0][];
      this.fbxAymfPsa = new Matrix4f();
      this.feLKfiyuif = Long.MIN_VALUE;
      this.fkvgtAXaBk = new Matrix4f();
      this.fzOHcXLWyf = new Long2ObjectOpenHashMap();
      this.fxNjHShAAc = -1;
      this.fGnbXWrDLK = Long.MIN_VALUE;
      this.fAoMNQsuVq = -1;
      CAcFbatBWt.precompile();
      this.fhRmlNkVzZ = new FaceAtlas();
      GpuDevice var4 = RenderSystem.getDevice();
      this.fsNvzEqkUf = Math.max(1, var1 / 32);
      this.fpwqphEdpv = new CscKGHNhyl(Math.clamp(var1 * 16L, 16384, 131072), CscKGHNhyl.lightUnits(var1));
      CtBWPsvyVS var5 = CtBWPsvyVS.tryCreate();
      this.culler = var5 == null && CVoUnjoBDF.device() == null ? CcVpabWKIp.tryCreate() : var5;
      this.vulkan = CVoUnjoBDF.device();
      this.staging = this.vulkan == null ? null : new CVoUnjoBDF.NytyOAgrwB[3];
      this.fkCowhvxad = true;
      this.fuXiiErpGi = this.culler != null && var3 - var2 < 2048;
      this.fVcVWTlJAR = var2;
      ByteBuffer var6 = MemoryUtil.memAlloc(6291456);

      try {
         for (int var7 = 0; var7 < 262144; var7++) {
            int var8 = var7 * 4;
            var6.putInt(var8).putInt(var8 + 1).putInt(var8 + 2).putInt(var8 + 2).putInt(var8 + 3).putInt(var8);
         }

         var6.flip();
         this.fRraSnnAPp = var4.createBuffer(() -> "SGVulkanite quad indices", 64, var6);
      } finally {
         MemoryUtil.memFree(var6);
      }

      this.fWFDcnffTR = var4.createBuffer(() -> "SGVulkanite models", 264, 786432L);
      this.feDBazgTAI = var4.createBuffer(() -> "SGVulkanite biomes", 264, 12288L);

      for (int var12 = 0; var12 < 3; var12++) {
         int var13 = var12;
         this.fDSeDTceHS[var12] = var4.createBuffer(() -> "SGVulkanite frame " + var13, 136, 384L);
         this.fHsHvzyMfp[var12] = var4.createBuffer(() -> "SGVulkanite ghost frame " + var13, 136, 384L);
      }
   }

   public void setHalfSize(boolean var1) {
      this.frbYrjtqkk = var1;
   }

   public boolean halfSize() {
      return this.fRjJktNWjp;
   }

   private boolean mcyApfXdGx() {
      return ambientOcclusion && this.fgsGUeCqxf && drawSolid && this.quality < 4.0F;
   }

   public void setQuality(float var1) {
      this.quality = var1;
   }

   private boolean mzknpXcjii() {
      return biomeBlend && this.quality < 6.0F && (Integer)Minecraft.getInstance().options.biomeBlendRadius().get() > 0;
   }

   private int mxlNiQcVjL() {
      return Math.min(this.quality >= 4.0F ? 2 : 7, (Integer)Minecraft.getInstance().options.biomeBlendRadius().get());
   }

   public void setAmbientOcclusion(boolean var1) {
      this.fgsGUeCqxf = var1;
   }

   public void setEdgeSmoothing(boolean var1) {
      this.fobddFrwQj = var1;
   }

   public boolean packedOpaque() {
      return this.fuXiiErpGi;
   }

   public int opaqueUnits() {
      return this.fuXiiErpGi ? 1 : 2;
   }

   public int worldMinY() {
      return this.fVcVWTlJAR;
   }

   public int quadsIn(CvRHpTQXHG.NbQyEZYGHw var1, boolean var2) {
      return var2 && this.fuXiiErpGi ? var1.count() : var1.count() / 2;
   }

   public CvRHpTQXHG.@Nullable NbQyEZYGHw upload(int[] var1) {
      return this.upload(var1, 2);
   }

   public CvRHpTQXHG.@Nullable NbQyEZYGHw upload(int[] var1, int var2) {
      int var3 = var1.length / 2;
      if (var3 == 0) {
         return null;
      }

      int var4 = -1;
      int var5 = -1;

      for (int var6 = 0; var6 < this.fBeclddohs.size() && var5 < 0; var6++) {
         CqmozOFnhh var7 = this.fBeclddohs.get(var6);
         if (var7.largestFree() >= var3) {
            var5 = var7.allocate(var3, var2);
            var4 = var6;
         }
      }

      if (var5 < 0) {
         if (this.fBeclddohs.size() >= this.fsNvzEqkUf || var3 > 4194304) {
            return null;
         }

         var4 = this.fBeclddohs.size();
         this.fBeclddohs.add(this.mJkDwawPtr(var4));
         var5 = this.fBeclddohs.get(var4).allocate(var3, var2);
      }

      if (fRiUdsSpVE) {
         long var15 = var5;
         long var8 = var4;
         long var10 = var3;
         this.fuHFXfgGHl.removeIf(var6x -> var6x[1] == var8 && var15 < var6x[2] + var6x[3] && var6x[2] < var15 + var10);
      }

      GpuBuffer var16 = this.fBeclddohs.get(var4).buffer;
      long var17 = var3 * 8L;
      if (this.staging != null) {
         this.mzeovNvQFK(var16, var5 * 8L, var1, var17);
      } else {
         ByteBuffer var9 = MemoryUtil.memAlloc(var1.length * 4);

         try {
            var9.asIntBuffer().put(var1);
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(var16.slice(var5 * 8L, var17), var9);
         } finally {
            MemoryUtil.memFree(var9);
         }
      }

      return new CvRHpTQXHG.NbQyEZYGHw(var4, var5, var3);
   }

   private void mqcWtarcan() {
      if (this.fBeclddohs.size() < this.fsNvzEqkUf) {
         long var1 = 0L;

         for (CqmozOFnhh var4 : this.fBeclddohs) {
            var1 += var4.capacity - var4.used();
         }

         if (this.vulkan != null) {
            if (var1 < 4194304L && this.spare == null) {
               int var7 = this.fBeclddohs.size();
               this.spare = CompletableFuture.supplyAsync(() -> CqmozOFnhh.newBuffer(var7, 4194304), fUuZwmbqnI);
            }

            if (var1 < 2097152L && this.spare != null && this.spare.isDone()) {
               int var8 = this.fBeclddohs.size();
               this.fBeclddohs.add(this.mJkDwawPtr(var8));
            }
         } else {
            if (var1 < 2097152L) {
               int var6 = this.fBeclddohs.size();
               long var9 = System.nanoTime();
               this.fBeclddohs.add(new CqmozOFnhh(var6, 4194304));
               this.lastArenaMillis = (System.nanoTime() - var9) / 1000000.0;
            }
         }
      }
   }

   private CqmozOFnhh mJkDwawPtr(int var1) {
      CompletableFuture var2 = this.spare;
      this.spare = null;
      if (var2 != null) {
         long var3 = System.nanoTime();

         try {
            GpuBuffer var8 = (GpuBuffer)var2.join();
            this.lastArenaMillis = (System.nanoTime() - var3) / 1000000.0;
            return new CqmozOFnhh(var8, 4194304);
         } catch (CompletionException var6) {
            SGVulkanite.LOGGER.warn("Could not create a spare arena in the background, creating it on the render thread", var6);
         }
      }

      long var7 = System.nanoTime();
      CqmozOFnhh var5 = new CqmozOFnhh(var1, 4194304);
      this.lastArenaMillis = (System.nanoTime() - var7) / 1000000.0;
      return var5;
   }

   private void mzeovNvQFK(GpuBuffer var1, long var2, int[] var4, long var5) {
      int var7 = (int)(this.fgoilHGfjQ % 3L);
      CVoUnjoBDF.NytyOAgrwB var8 = this.staging[var7];
      long var9 = this.fnvEAjqAdI[var7];
      if (var8 == null || var9 + var5 > var8.size()) {
         this.flushUploads();
         if (var8 != null) {
            this.fiMbbwKLBa.add(var8);
            this.fmyWOptuPq.add(this.fgoilHGfjQ + 3L + 1L);
         }

         long var11 = Math.max(Math.max(var5, 16777216L), var8 == null ? 0L : var8.size() * 2L);
         long var13 = System.nanoTime();
         var8 = CVoUnjoBDF.mHgLHrageO(this.vulkan, var11, 1, true);
         this.lastStagingMillis = this.lastStagingMillis + (System.nanoTime() - var13) / 1000000.0;
         this.staging[var7] = var8;
         var9 = 0L;
      }

      MemoryUtil.memIntBuffer(MemoryUtil.memAddress(var8.bytes()) + var9, var4.length).put(var4);
      this.fIvosMOyEx.add(new long[]{((VulkanGpuBuffer)var1).vkBuffer(), var9, var2, var5});
      this.fnvEAjqAdI[var7] = var9 + var5;
   }

   private static void mvbxUiGpio(GpuBuffer var0, long var1, int[] var3, long var4) {
      ByteBuffer var6 = MemoryUtil.memAlloc((int)var4);

      try {
         var6.asIntBuffer().put(var3, 0, (int)(var4 / 4L));
         RenderSystem.getDevice().createCommandEncoder().writeToBuffer(var0.slice(var1, var4), var6);
      } finally {
         MemoryUtil.memFree(var6);
      }
   }

   public void flushUploads() {
      if (!this.fswVKrwuaX) {
         if (this.staging == null) {
            if (fTTnRVJMHT) {
               this.fswVKrwuaX = true;

               try {
                  this.fpwqphEdpv.flush(CvRHpTQXHG::mvbxUiGpio);
                  this.ftlMVbZcZZ.flush(CvRHpTQXHG::mvbxUiGpio);
                  this.fTnBcWxOMw.flush(CvRHpTQXHG::mvbxUiGpio);
               } finally {
                  this.fswVKrwuaX = false;
               }
            }
         } else {
            this.fswVKrwuaX = true;

            try {
               this.fpwqphEdpv.flush(this::mzeovNvQFK);
               this.ftlMVbZcZZ.flush(this::mzeovNvQFK);
               this.fTnBcWxOMw.flush(this::mzeovNvQFK);
            } finally {
               this.fswVKrwuaX = false;
            }

            if (!this.fIvosMOyEx.isEmpty()) {
               int var1 = (int)(this.fgoilHGfjQ % 3L);
               CVoUnjoBDF.NytyOAgrwB var2 = this.staging[var1];
               CWMLfxCjFb var3 = this.fhZrMMeypN ? null : this.timelineBegun();
               var2.flush(this.vulkan);
               VulkanCommandEncoder var4 = CVoUnjoBDF.encoder(this.vulkan);
               VkCommandBuffer var5 = var4.allocateAndBeginTransientCommandBuffer();
               MemoryStack var6 = MemoryStack.stackPush();

               try {
                  CVoUnjoBDF.mkJUbqBnXo(var5, var6);
                  this.fIvosMOyEx.sort((var0, var1x) -> Long.compare(var0[0], var1x[0]));
                  int var7 = 0;

                  while (var7 < this.fIvosMOyEx.size()) {
                     long var8 = this.fIvosMOyEx.get(var7)[0];
                     int var10 = var7;

                     while (var10 < this.fIvosMOyEx.size() && ((long[])this.fIvosMOyEx.get(var10))[0] == var8) {
                        var10++;
                     }

                     Buffer var11 = VkBufferCopy.malloc(var10 - var7);

                     try {
                        for (int var12 = var7; var12 < var10; var12++) {
                           long[] var13 = this.fIvosMOyEx.get(var12);
                           ((VkBufferCopy)var11.get(var12 - var7)).srcOffset(var13[1]).dstOffset(var13[2]).size(var13[3]);
                        }

                        VK10.vkCmdCopyBuffer(var5, var2.handle(), var8, var11);
                     } finally {
                        var11.free();
                     }

                     var7 = var10;
                  }

                  CVoUnjoBDF.mOYintbIxn(var5, var6);
               } catch (Throwable var34) {
                  if (var6 != null) {
                     try {
                        var6.close();
                     } catch (Throwable var30) {
                        var34.addSuppressed(var30);
                     }
                  }

                  throw var34;
               }

               if (var6 != null) {
                  var6.close();
               }

               CVoUnjoBDF.mvVTEFXEWY(VK10.vkEndCommandBuffer(var5), "vkEndCommandBuffer");
               var4.execute(var5);
               this.fIvosMOyEx.clear();
               CJGeaUVVPo.mwCqIPDyVj("uploads");
               if (var3 != null) {
                  var3.mark("uploads");
               }
            }
         }
      }
   }

   private @Nullable CWMLfxCjFb timelineBegun() {
      CWMLfxCjFb var1 = CWMLfxCjFb.get();
      if (var1 != null && this.fPldqzMkpq != this.fgoilHGfjQ) {
         this.fPldqzMkpq = this.fgoilHGfjQ;
         var1.begin(this.fgoilHGfjQ);
      }

      return var1;
   }

   public void putBiomes(long var1, byte[] var3) {
      if (!this.fpwqphEdpv.put(var1, var3)) {
         this.fpwqphEdpv.remove(var1);
      }
   }

   public void putLight(long var1, int[] var3) {
      this.fpwqphEdpv.putLight(var1, var3);
   }

   public String lightStatus() {
      return this.fpwqphEdpv.lightTiles() + " tiles " + (this.fpwqphEdpv.lightBytes() >> 10) + " kb";
   }

   public void removeBiomes(long var1) {
      this.fpwqphEdpv.remove(var1);
   }

   public int biomeGridCount() {
      return this.fpwqphEdpv.used();
   }

   public int biomeGridSlots() {
      return this.fpwqphEdpv.capacity;
   }

   public long budgetBytes() {
      return this.fsNvzEqkUf * 4194304L * 8L;
   }

   public long bytesOf(CvRHpTQXHG.@Nullable NbQyEZYGHw var1) {
      return var1 == null ? 0L : var1.count() * 8L;
   }

   public void release(CvRHpTQXHG.@Nullable NbQyEZYGHw var1) {
      if (var1 != null) {
         this.fvgrcCBTEH.add(new long[]{0L, var1.arena(), var1.offset(), var1.count()});
      }
   }

   public void drawListsRebuilt() {
      for (long[] var2 : this.fvgrcCBTEH) {
         var2[0] = this.fgoilHGfjQ + 3L + 1L;
         this.fTtEcAgJOL.add(var2);
      }

      this.fvgrcCBTEH.clear();
   }

   public void beginFrame() {
      CAcFbatBWt.precompileStep();
      this.fhZrMMeypN = true;

      try {
         this.flushUploads();
      } finally {
         this.fhZrMMeypN = false;
      }

      this.fgoilHGfjQ++;
      this.mqcWtarcan();
      this.fnvEAjqAdI[(int)(this.fgoilHGfjQ % 3L)] = 0L;

      for (int var1 = this.fiMbbwKLBa.size() - 1; var1 >= 0; var1--) {
         if (this.fmyWOptuPq.get(var1) <= this.fgoilHGfjQ) {
            this.fiMbbwKLBa.remove(var1).free(this.vulkan);
            this.fmyWOptuPq.remove(var1);
         }
      }

      this.fTtEcAgJOL.removeIf(var1x -> {
         if (var1x[0] > this.fgoilHGfjQ) {
            return false;
         }

         this.fBeclddohs.get((int)var1x[1]).release((int)var1x[2], (int)var1x[3]);
         if (fRiUdsSpVE) {
            this.fuHFXfgGHl.add(var1x);
         }

         return true;
      });
   }

   public void checkDraws(List<List<CvRHpTQXHG.NbQyEZYGHw>> var1) {
      if (fRiUdsSpVE) {
         for (long[] var3 : this.fuHFXfgGHl) {
            for (List var5 : var1) {
               for (CvRHpTQXHG.NbQyEZYGHw var7 : var5) {
                  if (var7.arena() == var3[1] && var7.offset() < var3[2] + var3[3] && var3[2] < (long)var7.offset() + var7.count()) {
                     staleDraws++;
                  }
               }
            }
         }

         this.fuHFXfgGHl.clear();
      }
   }

   public void beams(int[] var1, int var2) {
      this.fQrwgtFlfr = var2;
      if (var2 != 0) {
         if (this.beamBuffer == null || var2 > this.fUYaLutrYA) {
            if (this.beamBuffer != null) {
               GpuBuffer var3 = this.beamBuffer;
               RenderSystem.queueFencedTask(var3::close);
            }

            this.fUYaLutrYA = Math.max(64, Integer.highestOneBit(var2) * 2);
            this.beamBuffer = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite beacon beams", 264, this.fUYaLutrYA * 16L);
         }

         mWsaHilMIw(RenderSystem.getDevice().createCommandEncoder(), this.beamBuffer, 0L, Arrays.copyOf(var1, var2 * 4));
      }
   }

   public void shareAtlas(CvRHpTQXHG var1) {
      if (this.fTEVeKnwLu) {
         RenderSystem.queueFencedTask(this.fhRmlNkVzZ::close);
      }

      this.fhRmlNkVzZ = var1.fhRmlNkVzZ;
      this.fTEVeKnwLu = false;
      this.averageView = null;
   }

   public void syncTables(CNFwdzIlkO var1, CvxQqsAFwj var2, CAbkHtDDTE var3) {
      long var4 = System.nanoTime();
      if (var1 != this.models) {
         this.fPqDKYJaSQ = 0;
         this.fTBfpmfErw = 0;
         this.fbtTywOLmT = false;
      }

      this.models = var1;
      CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
      int var7 = var1.publishedModels();
      int var8 = var1.publishedQuadCount();
      long var9 = 1064960L + var8 * 4L;
      if (this.modelQuads == null || var9 > this.frgjVpacAs) {
         int var11 = Math.max(1081344, this.frgjVpacAs);

         while (var11 < var9) {
            var11 *= 2;
         }

         if (this.modelQuads != null) {
            GpuBuffer var12 = this.modelQuads;
            RenderSystem.queueFencedTask(var12::close);
         }

         int var22 = var11;
         this.modelQuads = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite model quads", 264, var22 * 16L);
         this.frgjVpacAs = var11;
         this.fTBfpmfErw = 0;
         this.fbtTywOLmT = false;
         mWsaHilMIw(var6, this.modelQuads, 0L, var1.publishedHeaders(0, Math.min(var7, this.fPqDKYJaSQ)));
      }

      if (var8 > this.fTBfpmfErw) {
         mWsaHilMIw(var6, this.modelQuads, (1064960L + this.fTBfpmfErw * 4L) * 16L, var1.publishedQuads(this.fTBfpmfErw, var8));
         this.fTBfpmfErw = var8;
      }

      long var18 = System.nanoTime();
      SYNC_NANOS[0] = var18 - var4;
      var4 = var18;
      if (var1.blockEntities().takeDirty() | !this.fbtTywOLmT) {
         int var13 = var1.blockEntities().usedRows();
         if (var13 > 0) {
            mWsaHilMIw(var6, this.modelQuads, 262144L, var1.blockEntities().pixels(var13));
         }

         this.fbtTywOLmT = true;
      }

      var18 = System.nanoTime();
      SYNC_NANOS[1] = var18 - var4;
      var4 = var18;
      if (var7 > this.fPqDKYJaSQ) {
         int var23 = this.fPqDKYJaSQ;
         mWsaHilMIw(var6, this.fWFDcnffTR, var23 * 12L * 4L, var1.publishedRows(var23, var7));
         mWsaHilMIw(var6, this.modelQuads, var23 * 16L, var1.publishedHeaders(var23, var7));
         this.fPqDKYJaSQ = var7;
      }

      int[] var24 = var1.takeTintRows();
      if (var24 != null && var24[0] < this.fPqDKYJaSQ) {
         mWsaHilMIw(var6, this.fWFDcnffTR, var24[0] * 12L * 4L, var1.publishedRows(var24[0], Math.min(var24[1], this.fPqDKYJaSQ)));
      }

      int[] var14 = var2.colorsAfter(this.fZPtonbUNL);
      if (var14 != null) {
         mWsaHilMIw(var6, this.feDBazgTAI, 0L, var14);
      }

      var18 = System.nanoTime();
      SYNC_NANOS[2] = var18 - var4;
      var4 = var18;
      if (!SGVulkanite.reloading) {
         var3.mYrwKoqmll();
      }

      if (this.fTEVeKnwLu) {
         this.fhRmlNkVzZ.upload(var3, 1024);
      }

      var18 = System.nanoTime();
      SYNC_NANOS[3] = FaceAtlas.lastAnimatedNanos;
      SYNC_NANOS[4] = var18 - var4 - FaceAtlas.lastAnimatedNanos;
   }

   private static void mWsaHilMIw(CommandEncoder var0, GpuBuffer var1, long var2, int[] var4) {
      ByteBuffer var5 = MemoryUtil.memAlloc(var4.length * 4);

      try {
         var5.asIntBuffer().put(var4);
         var0.writeToBuffer(var1.slice(var2, var4.length * 4L), var5);
      } finally {
         MemoryUtil.memFree(var5);
      }
   }

   private int[][] mTboBHFFwk(IntArrayList var1, List<CvRHpTQXHG.NbQyEZYGHw> var2) {
      int var3 = this.fBeclddohs.size();
      ArrayList var4 = new ArrayList();

      for (int var5 = 0; var5 < var3; var5++) {
         int var6 = var1.size();

         for (CvRHpTQXHG.NbQyEZYGHw var8 : var2) {
            if (var8.arena() == var5) {
               int var9 = Math.min(var8.count() / 2, 262144);
               int var10 = var8.offset() / 2;

               for (byte var11 = 0; var11 < var9; var11 += 16) {
                  var1.add(var10 + var11 << 7 | Math.min(16, var9 - var11));
               }
            }
         }

         int var12 = var1.size() - var6;
         if (var12 > 0) {
            var4.add(new int[]{var5, var6, var12});
         }
      }

      return var4.toArray(new int[0][]);
   }

   private void mnVbugFzSe() {
      ArrayList var1 = new ArrayList();
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;
      int var5 = 0;

      for (int var6 = 0; var6 < 2; var6++) {
         for (int[] var10 : this.fnMGjjcUiW[var6]) {
            int var11 = (var10[2] + 16384 - 1) / 16384;
            var1.add(new int[]{var10[0], var10[1], var10[2], var2, var3, var4, var11, var6});
            var5 = Math.max(var5, var2 + var11 * 16384);
            var2 += (var10[2] + 64 - 1) / 64 * 64;
            var3 += (var10[2] + 63) / 64;
            var4 += var11;
         }
      }

      this.fYKyTUveqp = var1.toArray(new int[0][]);
      this.fcxIfxxgVt = var5;
      this.fPBxAeMMuO = var3;
      this.fVzTPnzbMV = var4;
   }

   private void mKixcPYsye(RenderPass var1, GpuBuffer var2, GpuBuffer var3, int var4) {
      for (int[] var8 : this.fYKyTUveqp) {
         if (var8[7] == var4) {
            var1.setUniform("Quads", this.fBeclddohs.get(var8[0]).buffer);
            this.mvoeRnIwxI(var1, var8[0]);

            for (int var9 = 0; var9 < var8[6]; var9++) {
               var1.setUniform("WaterRefs", var2.slice((var8[3] + var9 * 16384) * 4L, 65536L));
               var1.drawIndexedIndirect(var3.slice((var8[5] + var9) * 20L, 20L), 1);
            }
         }
      }
   }

   private @Nullable GpuBuffer waterRefsFor(CommandEncoder var1, int var2, List<CvRHpTQXHG.NbQyEZYGHw> var3, List<CvRHpTQXHG.NbQyEZYGHw> var4, long var5) {
      Arrays.fill(WATER_REF_NANOS, 0L);
      long var7 = System.nanoTime();
      if (this.fUZiMSoHay != var5 || this.builtWaterRefs == null) {
         IntArrayList var9 = new IntArrayList();
         this.fnMGjjcUiW = new int[][][]{this.mTboBHFFwk(var9, var3), this.mTboBHFFwk(var9, var4)};
         this.builtWaterRefs = var9.toIntArray();
         this.fWfWdIOcAk = var9.size();
         this.fUZiMSoHay = var5;
         this.mnVbugFzSe();
      }

      long var17 = System.nanoTime();
      WATER_REF_NANOS[0] = var17 - var7;
      if (this.fWfWdIOcAk == 0) {
         return null;
      }

      if (this.fWwjQXgsra[var2] != var5) {
         if (this.fUGgHWrItN[var2] == null || this.fDflRKrtDB[var2] < this.fWfWdIOcAk) {
            if (this.fUGgHWrItN[var2] != null) {
               this.fUGgHWrItN[var2].close();
            }

            int var11 = Math.max(1024, Integer.highestOneBit(this.fWfWdIOcAk) << 1);
            this.fUGgHWrItN[var2] = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite water refs " + var2, 392, var11 * 4L + 65536L);
            this.fDflRKrtDB[var2] = var11;
         }

         long var18 = System.nanoTime();
         WATER_REF_NANOS[1] = var18 - var17;
         ByteBuffer var13 = MemoryUtil.memAlloc(this.fWfWdIOcAk * 4);

         try {
            var13.asIntBuffer().put(this.builtWaterRefs, 0, this.fWfWdIOcAk);
            var1.writeToBuffer(this.fUGgHWrItN[var2].slice(0L, this.fWfWdIOcAk * 4L), var13);
         } finally {
            MemoryUtil.memFree(var13);
         }

         this.fWwjQXgsra[var2] = var5;
         WATER_REF_NANOS[2] = System.nanoTime() - var18;
      }

      return this.fUGgHWrItN[var2];
   }

   private void mrRQlWOYHz(RenderPass var1, GpuBuffer var2, int[][] var3) {
      for (int[] var7 : var3) {
         var1.setUniform("Quads", this.fBeclddohs.get(var7[0]).buffer);
         this.mvoeRnIwxI(var1, var7[0]);
         int var8 = var7[1] + var7[2];
         int var9 = var7[1];

         while (var9 < var8) {
            int var10 = var9 / 64 * 64;
            int var11 = Math.min(var8, var10 + 16384);
            var1.setUniform("WaterRefs", var2.slice(var10 * 4L, 65536L));
            var1.drawIndexed((var11 - var9) * 16 * 6, 1, 0, (var9 - var10) * 16 * 4, 0);
            var9 = var11;
         }
      }
   }

   private @Nullable GpuBuffer modelRefsFor(CommandEncoder var1, int var2) {
      byte var3 = 4;
      IntArrayList var4 = new IntArrayList();
      ArrayList var5 = new ArrayList();

      for (int var6 = 0; var6 < this.fBeclddohs.size(); var6++) {
         int var7 = var4.size();

         for (CvRHpTQXHG.NbQyEZYGHw var9 : this.fWPayfEZeL) {
            if (var9.arena() == var6) {
               int var10 = Math.min(var9.count() / var3, 262144);
               int var11 = var9.offset() / var3;

               for (byte var12 = 0; var12 < var10; var12 += 32) {
                  var4.add(var11 + var12 << 6 | Math.min(32, var10 - var12));
               }
            }
         }

         if (var4.size() > var7) {
            var5.add(new int[]{var6, var7, var4.size() - var7});
         }
      }

      this.fQEfZJuLPT = var5.toArray(new int[0][]);
      if (var4.isEmpty()) {
         return null;
      }

      if (this.fcyVyecEjZ[var2] == null || this.fqCuhcZvKj[var2] < var4.size()) {
         if (this.fcyVyecEjZ[var2] != null) {
            this.fcyVyecEjZ[var2].close();
         }

         int var16 = Math.max(1024, Integer.highestOneBit(var4.size()) << 1);
         this.fcyVyecEjZ[var2] = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite model refs " + var2, 392, var16 * 4L);
         this.fqCuhcZvKj[var2] = var16;
      }

      ByteBuffer var17 = MemoryUtil.memAlloc(var4.size() * 4);

      try {
         var17.asIntBuffer().put(var4.elements(), 0, var4.size());
         var1.writeToBuffer(this.fcyVyecEjZ[var2].slice(0L, var4.size() * 4L), var17);
      } finally {
         MemoryUtil.memFree(var17);
      }

      return this.fcyVyecEjZ[var2];
   }

   private void mUMluJJkUl(RenderPass var1, GpuBuffer var2, CcVpabWKIp var3, boolean var4) {
      boolean var5 = CAcFbatBWt.exactDepth();
      CompiledRenderPipeline var6 = RenderSystem.getCompiledPipeline(CAcFbatBWt.model());
      if (var6 != this.modelCompiled) {
         this.modelCompiled = var6;
         this.modelNames = CZnSWhZpSJ.uniformIndices(var6);
      }

      Map var7 = this.modelNames;
      Integer var8 = CrSrKpLGkb.handle(var2);
      int[] var9 = new int[this.fBeclddohs.size()];

      for (int var10 = 0; var10 < var9.length; var10++) {
         Integer var11 = CrSrKpLGkb.handle(this.fBeclddohs.get(var10).buffer);
         var9[var10] = var11 == null ? 0 : var11;
      }

      int[][] var12 = this.fQEfZJuLPT;
      int var13 = modelRepeat;
      CZnSWhZpSJ.setPending(() -> {
         int var8x = CZnSWhZpSJ.MODELS.use(var5, var7);
         if (var8x != 0 && var8 != null) {
            var3.bindWater();
            CrSrKpLGkb.bind(1, var8, 0L, -1L);
            int var9x = CZnSWhZpSJ.MODELS.mVmWDytcsd(var5);

            for (int var10x = 0; var10x < var13; var10x++) {
               for (int[] var14 : var12) {
                  CrSrKpLGkb.bind(0, var9[var14[0]], 0L, -1L);
                  GL30C.glUniform4ui(var9x, var14[1], var14[2], 0, var4 ? 1 : 0);
                  CZnSWhZpSJ.drawTasks(var14[2]);
               }
            }

            CZnSWhZpSJ.MODELS.drawn++;
         }
      }, var6, null);
      var1.setUniform("Quads", this.fBeclddohs.get(0).buffer);
      var1.drawIndexed(6, 1, 0, 0, 0);
   }

   private void mdqcaHsyoy(RenderPass var1, GpuBuffer var2, CcVpabWKIp var3, int var4, boolean var5, boolean var6) {
      boolean var7 = CAcFbatBWt.exactDepth();
      CompiledRenderPipeline var8 = RenderSystem.getCompiledPipeline(CAcFbatBWt.translucent());
      if (var8 != this.waterCompiled) {
         this.waterCompiled = var8;
         this.waterNames = CZnSWhZpSJ.uniformIndices(var8);
      }

      Map var9 = this.waterNames;
      Integer var10 = CrSrKpLGkb.handle(var2);
      int[] var11 = new int[this.fBeclddohs.size()];

      for (int var12 = 0; var12 < var11.length; var12++) {
         Integer var13 = CrSrKpLGkb.handle(this.fBeclddohs.get(var12).buffer);
         var11[var12] = var13 == null ? 0 : var13;
      }

      int[][] var15 = (var4 & 1) != 0 ? this.fnMGjjcUiW[0] : new int[0][];
      int[][] var16 = (var4 & 2) != 0 ? this.fnMGjjcUiW[1] : new int[0][];
      int var14 = var6 ? 2 : 1;
      CZnSWhZpSJ.setPending(() -> {
         int var9x = CZnSWhZpSJ.WATER.use(var7, var9);
         if (var9x != 0 && var10 != null) {
            var3.bindWater();
            CrSrKpLGkb.bind(1, var10, 0L, -1L);
            int var10x = CZnSWhZpSJ.WATER.mVmWDytcsd(var7);

            for (int[][] var14x : new int[][][]{var15, var16}) {
               for (int[] var18 : var14x) {
                  CrSrKpLGkb.bind(0, var11[var18[0]], 0L, -1L);
                  GL30C.glUniform4ui(var10x, var18[1], var18[2], var14, var5 ? 1 : 0);
                  CZnSWhZpSJ.drawTasks((var18[2] + 1) / 2);
               }
            }

            CZnSWhZpSJ.WATER.drawn++;
         }
      }, var8, null);
      var1.setUniform("Quads", this.fBeclddohs.get(0).buffer);
      var1.setUniform("WaterRefs", var2.slice(0L, 65536L));
      var1.drawIndexed(6, 1, 0, 0, 0);
   }

   private void mpLpzvPTrh(RenderPass var1, GpuBuffer var2, CtBWPsvyVS var3, boolean var4) {
      boolean var5 = CAcFbatBWt.exactDepth();
      ArrayList var6 = new ArrayList(this.fBeclddohs.size());

      for (CqmozOFnhh var8 : this.fBeclddohs) {
         var6.add(var8.buffer);
      }

      int[][] var9 = this.fQEfZJuLPT;
      int var10 = modelRepeat;
      CtsUICnAEl.setPending(var7 -> {
         if (var7.mxLuHAySVj(CtsUICnAEl.program(3, var5))) {
            var3.bindWater(var7);
            var7.mDqrfldgzP("Refs", var2);

            for (int var8x = 0; var8x < var10; var8x++) {
               for (int[] var12 : var9) {
                  var7.mDqrfldgzP("Arena", (GpuBuffer)var6.get(var12[0]));
                  if (!var7.morXCyYfJQ()) {
                     CtsUICnAEl.fail("bindings of the model mesh draw", null);
                     return;
                  }

                  var7.mPaegGyPca(var12[1], var12[2], 0, var4 ? 1 : 0);
                  var7.mzIWmuqVtg(var12[2]);
               }
            }

            CtsUICnAEl.fUGqrMleJA++;
         }
      });
      var1.setUniform("Quads", this.fBeclddohs.get(0).buffer);
      var1.drawIndexed(6, 1, 0, 0, 0);
   }

   private void mLePMBOIzz(RenderPass var1, GpuBuffer var2, CtBWPsvyVS var3, int var4, boolean var5, boolean var6) {
      boolean var7 = CAcFbatBWt.exactDepth();
      ArrayList var8 = new ArrayList(this.fBeclddohs.size());

      for (CqmozOFnhh var10 : this.fBeclddohs) {
         var8.add(var10.buffer);
      }

      int[][] var12 = (var4 & 1) != 0 ? this.fnMGjjcUiW[0] : new int[0][];
      int[][] var13 = (var4 & 2) != 0 ? this.fnMGjjcUiW[1] : new int[0][];
      int var11 = var6 ? 2 : 1;
      CtsUICnAEl.setPending(var8x -> {
         if (var8x.mxLuHAySVj(CtsUICnAEl.program(2, var7))) {
            var3.bindWater(var8x);
            var8x.mDqrfldgzP("Refs", var2);

            for (int[][] var12x : new int[][][]{var12, var13}) {
               for (int[] var16 : var12x) {
                  var8x.mDqrfldgzP("Arena", (GpuBuffer)var8.get(var16[0]));
                  if (!var8x.morXCyYfJQ()) {
                     CtsUICnAEl.fail("bindings of the water mesh draw", null);
                     return;
                  }

                  var8x.mPaegGyPca(var16[1], var16[2], var11, var5 ? 1 : 0);
                  var8x.mzIWmuqVtg((var16[2] + 1) / 2);
               }
            }

            CtsUICnAEl.fzIFlYOpYB++;
         }
      });
      var1.setUniform("Quads", this.fBeclddohs.get(0).buffer);
      var1.setUniform("WaterRefs", var2.slice(0L, 65536L));
      var1.drawIndexed(6, 1, 0, 0, 0);
   }

   public void draw(
      CvRHpTQXHG.NoNEoQlwsY var1,
      List<CvRHpTQXHG.NbQyEZYGHw> var2,
      List<CvRHpTQXHG.NbQyEZYGHw> var3,
      List<CvRHpTQXHG.NbQyEZYGHw> var4,
      GpuBufferSlice var5,
      long var6
   ) {
      long var8 = var6;
      CJGeaUVVPo.myjZuilyIf();
      if (!var2.isEmpty() || !var4.isEmpty() || !var3.isEmpty() || !this.fWPayfEZeL.isEmpty()) {
         if (this.splitFrom != var2 || this.fZJPwwqDPg != var6) {
            this.splitFrom = var2;
            this.fZJPwwqDPg = var6;
            this.fAKTvkMuSZ = mJrlEgXRJo(var2) ? mCmUKoogHt(var2, true) : List.of();
            this.fdgYdwcgLf = this.fAKTvkMuSZ.isEmpty() ? var2 : mCmUKoogHt(var2, false);
         }

         List var10 = this.fAKTvkMuSZ;
         var2 = this.fdgYdwcgLf;
         if (ShaderPacks.inUse()) {
            this.mvRhTNgajz(var1, var2, var3, var4, var6);
         } else {
            RenderTarget var11 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
            if (this.mlxHPdVHpi()) {
               var2 = this.fZvjuQxehs
                  .mcCLbfzOwz(
                     var2,
                     mHZrLQasNQ(var1).viewProjection(),
                     mHZrLQasNQ(var1).cameraX(),
                     mHZrLQasNQ(var1).cameraY(),
                     mHZrLQasNQ(var1).cameraZ(),
                     var11.width,
                     var11.height,
                     var6
                  );
               var6 = this.fZvjuQxehs.version();
            }

            List var12 = var2;
            if (!var10.isEmpty()) {
               var12 = new ArrayList(var2);
               var12.addAll(var10);
            }

            GpuDevice var13 = RenderSystem.getDevice();
            CommandEncoder var14 = var13.createCommandEncoder();
            int var15 = (int)(this.fgoilHGfjQ % 3L);
            GpuBuffer var16 = this.fDSeDTceHS[var15];
            CWMLfxCjFb var17 = this.timelineBegun();
            this.fRjJktNWjp = this.frbYrjtqkk && this.culler != null && (gpuCulling || this.fuXiiErpGi) && visibilityBuffer && drawSolid;
            this.mZsDYBDHvZ(var14, var16, var1);
            DeviceFeatures var18 = var13.getDeviceInfo().features();
            boolean var19 = var18.drawIndirect() && var18.multiDrawIndirect();
            int[][] var20 = null;
            int[][] var21 = null;
            int[][] var22 = null;
            GpuBuffer var23 = null;
            if (var19) {
               int var24 = var2.size() + var3.size() + var4.size();
               if (this.fRohzOOWuQ[var15] == var6 && this.fLNZAYEWIO[var15] != null && this.fUQQeXhdgU[var15] != null && this.fWYcaUWKGL[var15] >= var24) {
                  var23 = this.fUQQeXhdgU[var15];
                  var20 = this.fLNZAYEWIO[var15][0];
                  var22 = this.fLNZAYEWIO[var15][1];
                  var21 = this.fLNZAYEWIO[var15][2];
               } else {
                  var23 = this.maYCqpQttM(var15, var24);
                  if (this.fGnbXWrDLK != var6 || this.fAoMNQsuVq != var24 || this.fupINDgiRV == null) {
                     if (this.fupINDgiRV == null || this.fupINDgiRV.capacity() < var24 * 20) {
                        if (this.fupINDgiRV != null) {
                           MemoryUtil.memFree(this.fupINDgiRV);
                        }

                        this.fupINDgiRV = MemoryUtil.memAlloc(Math.max(1024, Integer.highestOneBit(Math.max(1, var24)) << 1) * 20);
                     }

                     ByteBuffer var25 = this.fupINDgiRV;
                     var25.clear();
                     int[][] var26 = this.mdicTROvWt(var25, var2, 0);
                     int[][] var27 = this.mdicTROvWt(var25, var3, var2.size());
                     int[][] var28 = this.mdicTROvWt(var25, var4, var2.size() + var3.size());
                     this.fcWiaMFpGJ = new int[][][]{var26, var27, var28};
                     this.fGnbXWrDLK = var6;
                     this.fAoMNQsuVq = var24;
                  }

                  ByteBuffer var77 = this.fupINDgiRV.duplicate();
                  var77.position(0).limit(var24 * 20);
                  var14.writeToBuffer(var23.slice(0L, var24 * 20L), var77);
                  var20 = this.fcWiaMFpGJ[0];
                  var22 = this.fcWiaMFpGJ[1];
                  var21 = this.fcWiaMFpGJ[2];
                  this.fRohzOOWuQ[var15] = var6;
                  this.fLNZAYEWIO[var15] = this.fcWiaMFpGJ;
               }
            }

            CJGeaUVVPo.mwCqIPDyVj("frame data");
            if (var17 != null) {
               var17.mark("frame data");
            }

            GpuTextureView var76 = this.seam.run(var14, var11, var16);
            CJGeaUVVPo.mwCqIPDyVj("seam");
            if (var17 != null) {
               var17.mark("seam");
            }

            if (var76 != null) {
               boolean var78 = this.fRjJktNWjp;
               int var79 = var78 ? (var11.width + 1) / 2 : var11.width;
               int var80 = var78 ? (var11.height + 1) / 2 : var11.height;
               GpuTextureView var81 = var78 ? this.fvOwZKoZtM.depth(var14, var11, var79, var80) : var11.getDepthTextureView();
               CJGeaUVVPo.mwCqIPDyVj("half depth");
               if (var78 && var17 != null) {
                  var17.mark("half depth");
               }

               boolean var29 = false;
               boolean var30 = reuseStill
                  && this.culler != null
                  && gpuCulling
                  && var6 == this.feLKfiyuif
                  && this.culler.visible() == this.culledBuffer
                  && this.fQNjjGvUEH == var79
                  && this.fuDVkAnSIC == var80
                  && this.fXSjWniuZd == this.fuXiiErpGi
                  && mHZrLQasNQ(var1).viewProjection().equals(this.fkvgtAXaBk)
                  && mHZrLQasNQ(var1).cameraX() == this.fiagxMsvHy
                  && mHZrLQasNQ(var1).cameraY() == this.fbcKexIFhw
                  && mHZrLQasNQ(var1).cameraZ() == this.fEywuGdHpd;
               if (var30) {
                  var29 = true;
                  stillFrames++;
               } else if (this.culler != null && (gpuCulling || this.fuXiiErpGi)) {
                  ArrayList var31 = new ArrayList(this.fBeclddohs.size());

                  for (CqmozOFnhh var33 : this.fBeclddohs) {
                     var31.add(var33.buffer);
                  }

                  this.culler.limitVisible(Integer.MAX_VALUE);
                  boolean var83 = this.culler instanceof CcVpabWKIp var85
                     && gpuCulling
                     && visibilityBuffer
                     && drawSolid
                     && CZnSWhZpSJ.on()
                     && CZnSWhZpSJ.moving;
                  if (this.culler instanceof CcVpabWKIp var86) {
                     var86.meshEarly = var83;
                     var86.meshLate = var83;
                     var86.meshMasks(this.ftlMVbZcZZ.buffer);
                  }

                  if (this.culler instanceof CtBWPsvyVS var87) {
                     boolean var94 = gpuCulling && visibilityBuffer && drawSolid && CZnSWhZpSJ.moving && CtsUICnAEl.on();
                     var87.meshEarly = var94;
                     var87.meshLate = var94;
                     var87.meshMasks(this.ftlMVbZcZZ.buffer);
                  }

                  var29 = this.culler
                     .cullEarly(
                        var12,
                        var31,
                        this.fuXiiErpGi,
                        this.fVcVWTlJAR,
                        gpuCulling,
                        this.mDjRTqtViZ(var1),
                        mHZrLQasNQ(var1).cameraX(),
                        mHZrLQasNQ(var1).cameraY(),
                        mHZrLQasNQ(var1).cameraZ(),
                        var79,
                        var80,
                        var6
                     );
                  if (this.culler instanceof CcVpabWKIp var88) {
                     var88.meshEarly = false;
                  }

                  if (this.culler instanceof CtBWPsvyVS var89) {
                     var89.meshEarly = false;
                  }

                  this.feLKfiyuif = var29 && gpuCulling ? var6 : Long.MIN_VALUE;
                  this.culledBuffer = this.culler.visible();
                  this.fkvgtAXaBk.set(mHZrLQasNQ(var1).viewProjection());
                  this.fiagxMsvHy = mHZrLQasNQ(var1).cameraX();
                  this.fbcKexIFhw = mHZrLQasNQ(var1).cameraY();
                  this.fEywuGdHpd = mHZrLQasNQ(var1).cameraZ();
                  this.fQNjjGvUEH = var79;
                  this.fuDVkAnSIC = var80;
                  this.fXSjWniuZd = this.fuXiiErpGi;
                  CJGeaUVVPo.mwCqIPDyVj("draw args");
                  if (var17 != null) {
                     var17.mark("draw args");
                  }
               }

               RenderSystem.setShaderFog(var5);
               boolean var82 = !var29 && visArenas && this.culler == null && !this.fuXiiErpGi && !var78;
               boolean var84 = (var29 || var82) && visibilityBuffer && drawSolid;
               if (var84 && var82) {
                  this.myACRuSjuR(0, 0);

                  for (int var90 = 0; var90 < this.fBeclddohs.size(); var90++) {
                     this.myACRuSjuR(var90 << 21, 0);
                     this.myACRuSjuR(var90, 1);
                  }
               }

               this.fISMsnTUPh = var84 && !var29;
               boolean var91 = var30
                  && var84
                  && drawSolid
                  && this.culler instanceof CcVpabWKIp var97
                  && CZnSWhZpSJ.on()
                  && CZnSWhZpSJ.still
                  && this.mlkbovMDGW(var97).prepareStillMesh();
               boolean var98 = var30
                  && var84
                  && drawSolid
                  && this.culler instanceof CtBWPsvyVS var99
                  && CZnSWhZpSJ.still
                  && CtsUICnAEl.on()
                  && this.mlIncJkGkc(var99).prepareStillMesh();
               CompiledRenderPipeline var100 = !var91 && !(this.culler instanceof CcVpabWKIp var101 && var101.meshPending())
                  ? null
                  : RenderSystem.getCompiledPipeline(CAcFbatBWt.id());
               Map var102 = var100 == null ? null : CZnSWhZpSJ.uniformIndices(var100);
               boolean var103 = false;
               if (var29) {
                  RenderPass var38 = var84 ? this.mjytJssVcc(var14, var79, var80, var81, var16, var76, true) : this.mjMwLFBZZH(var14, var11, var16, var76);

                  try {
                     var38.setUniform("Quads", this.culler.visible());
                     if (var84 && !var30 && this.culler instanceof CcVpabWKIp var39 && var39.meshPending() && var100 != null) {
                        boolean var137 = CAcFbatBWt.exactDepth();
                        CZnSWhZpSJ.setPending(() -> var39.drawEarlyMesh(var137, var102), var100, this.culler.drawArgs());
                        var38.drawIndexedIndirect(this.culler.drawArgs().slice(0L, 20L), 1);
                     } else if (var91 && var100 != null && this.culler instanceof CcVpabWKIp var40) {
                        boolean var136 = CAcFbatBWt.exactDepth();
                        CZnSWhZpSJ.setPending(() -> var40.drawListMesh(var136, false, var102), var100, this.culler.drawArgs());
                        var38.drawIndexedIndirect(this.culler.drawArgs().slice(0L, 20L), 1);
                     } else if (var84 && !var30 && this.culler instanceof CtBWPsvyVS var41 && var41.meshPending()) {
                        boolean var135 = CAcFbatBWt.exactDepth();
                        CtsUICnAEl.setPending(var2x -> var41.drawEarlyMesh(var2x, var135));
                        var38.drawIndexedIndirect(this.culler.drawArgs().slice(0L, 20L), 1);
                     } else if (var98 && this.culler instanceof CtBWPsvyVS var42) {
                        boolean var134 = CAcFbatBWt.exactDepth();
                        CtsUICnAEl.setPending(var2x -> var42.drawListMesh(var2x, var134, false));
                        var38.drawIndexedIndirect(this.culler.drawArgs().slice(0L, 20L), 1);
                     } else if (drawSolid) {
                        this.mtVVoYyJGj(var38, this.culler.drawArgs(), var19);
                     }
                  } catch (Throwable var74) {
                     if (var38 != null) {
                        try {
                           var38.close();
                        } catch (Throwable var63) {
                           var74.addSuppressed(var63);
                        }
                     }

                     throw var74;
                  }

                  if (var38 != null) {
                     var38.close();
                  }

                  if (this.culler instanceof CcVpabWKIp var104 && var104.meshPending()) {
                     CZnSWhZpSJ.missed();
                     var104.afterEarlyMesh();
                  }

                  if (this.culler instanceof CtBWPsvyVS var105 && var105.meshPending()) {
                     CtsUICnAEl.mPsxvgPLgC();
                     var105.afterEarlyMesh();
                  }

                  if (var91) {
                     var103 = !CZnSWhZpSJ.missed();
                  }

                  if (var98) {
                     var103 = !CtsUICnAEl.mPsxvgPLgC();
                  }

                  CJGeaUVVPo.mwCqIPDyVj("early draw");
                  if (var17 != null) {
                     var17.mark("early draw");
                  }

                  if (!var30 && (ablate & 1) == 0) {
                     this.culler.cullLate(var84 ? var81 : var11.getDepthTextureView());
                     CJGeaUVVPo.mwCqIPDyVj("late cull");
                     if (var17 != null) {
                        var17.mark("late cull");
                     }
                  }
               }

               boolean var106 = false;
               boolean var109 = false;
               RenderPass var110 = var84 ? this.mjytJssVcc(var14, var79, var80, var81, var16, var76, !var29) : this.mjMwLFBZZH(var14, var11, var16, var76);

               try {
                  if (var29) {
                     var110.setUniform("Quads", this.culler.visible());
                     if (drawSolid && !var103 && var84 && this.culler instanceof CcVpabWKIp var118 && var118.lateMeshReady() && CZnSWhZpSJ.on()) {
                        boolean var141 = CAcFbatBWt.exactDepth();
                        CompiledRenderPipeline var44 = RenderSystem.getCompiledPipeline(CAcFbatBWt.id());
                        Map var45 = CZnSWhZpSJ.uniformIndices(var44);
                        CZnSWhZpSJ.setPending(() -> var118.drawListMesh(var141, true, var45), var44, this.culler.lateDrawArgs());
                        var110.drawIndexedIndirect(this.culler.lateDrawArgs().slice(0L, 20L), 1);
                        var106 = true;
                     } else if (drawSolid && !var103 && var84 && this.culler instanceof CtBWPsvyVS var125 && var125.lateMeshReady() && CtsUICnAEl.on()) {
                        boolean var140 = CAcFbatBWt.exactDepth();
                        CtsUICnAEl.setPending(var2x -> var125.drawListMesh(var2x, var140, true));
                        var110.drawIndexedIndirect(this.culler.lateDrawArgs().slice(0L, 20L), 1);
                        var109 = true;
                     } else if (drawSolid && !var103) {
                        this.mtVVoYyJGj(var110, this.culler.lateDrawArgs(), var19);
                     }
                  } else if (solidPass && var23 == null && this.mlxHPdVHpi() && !var84) {
                     ArrayList var119 = new ArrayList(var2.size());
                     ArrayList var126 = new ArrayList(var2.size() / 2);
                     this.myVqkLTqpd(var2, var1, var119, var126);
                     lastSolid = var119.size();
                     long var142 = 0L;
                     long var156 = 0L;

                     for (CvRHpTQXHG.NbQyEZYGHw var48 : var119) {
                        var142 += var48.count() / 2;
                     }

                     for (CvRHpTQXHG.NbQyEZYGHw var170 : var126) {
                        var156 += var170.count() / 2;
                     }

                     lastSolidQuads = var142;
                     lastCutQuads = var156;
                     var110.setPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.opaqueSolid()));
                     this.drawList(var110, var119, null, null);
                     var110.setPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.opaque()));
                     this.drawList(var110, var126, null, null);
                  } else {
                     this.drawList(var110, var2, var23, var20);
                  }
               } catch (Throwable var73) {
                  if (var110 != null) {
                     try {
                        var110.close();
                     } catch (Throwable var62) {
                        var73.addSuppressed(var62);
                     }
                  }

                  throw var73;
               }

               if (var110 != null) {
                  var110.close();
               }

               if (var106) {
                  CZnSWhZpSJ.missed();
               }

               if (var109) {
                  CtsUICnAEl.mPsxvgPLgC();
               }

               if (!var29 && !var10.isEmpty() && !this.fuXiiErpGi && drawSolid) {
                  GpuBuffer var111 = this.fHsHvzyMfp[var15];
                  this.mIwWVzkkXr(var14, var111, var1, true);
                  RenderPass var120 = var84 ? this.mjytJssVcc(var14, var79, var80, var81, var111, var76, false) : this.mjMwLFBZZH(var14, var11, var111, var76);

                  try {
                     this.drawList(var120, var10, null, null);
                  } catch (Throwable var68) {
                     if (var120 != null) {
                        try {
                           var120.close();
                        } catch (Throwable var61) {
                           var68.addSuppressed(var61);
                        }
                     }

                     throw var68;
                  }

                  if (var120 != null) {
                     var120.close();
                  }
               }

               this.fISMsnTUPh = false;
               CJGeaUVVPo.mwCqIPDyVj("late draw");
               if (var17 != null) {
                  var17.mark(var29 ? "late draw" : "draw");
               }

               if (var84) {
                  boolean var112 = var78;
                  ArrayList var121 = new ArrayList();
                  if (var29) {
                     var121.add(new GpuBuffer[]{this.culler.visible(), this.myACRuSjuR(0, 0)});
                  } else {
                     boolean[] var127 = new boolean[this.fBeclddohs.size()];

                     for (CvRHpTQXHG.NbQyEZYGHw var148 : var2) {
                        var127[var148.arena()] = true;
                     }

                     for (CvRHpTQXHG.NbQyEZYGHw var149 : var10) {
                        var127[var149.arena()] = true;
                     }

                     for (int var145 = 0; var145 < var127.length; var145++) {
                        if (var127[var145]) {
                           var121.add(new GpuBuffer[]{this.fBeclddohs.get(var145).buffer, this.myACRuSjuR(var145, 1)});
                        }
                     }
                  }

                  int var128 = SHADE_PASSES ? 1 : Math.max(1, var121.size());
                  boolean var146 = ARENA_DEPTH && var128 > 1;

                  for (int var150 = 0; var150 < var121.size(); var150 += var128) {
                     GpuTextureView var157 = var112 ? this.fvOwZKoZtM.mZbLwbckvb(var14, var11, var79, var80) : var11.getColorTextureView();
                     Optional var46 = var112 && var150 == 0 ? Optional.of(new Vector4f()) : Optional.empty();
                     RenderPass var168 = var146 ? this.mAjDwolhII(var14, var157, var46) : var14.createRenderPass(() -> "SGVulkanite shade", var157, var46);

                     try {
                        var168.setPipeline(RenderSystem.getCompiledPipeline(var146 ? CAcFbatBWt.SHADE_ARENA : CAcFbatBWt.SHADE));
                        RenderSystem.bindDefaultUniforms(var168);
                        var168.setUniform("LodFrame", var16);
                        var168.setUniform("ModelData", this.fWFDcnffTR);
                        var168.setUniform("BiomeData", this.feDBazgTAI);
                        var168.setUniform("BiomeGrid", this.fpwqphEdpv.grids);
                        var168.setUniform("TileHash", this.fpwqphEdpv.hash);
                        var168.setUniform("LightRuns", this.fpwqphEdpv.light);
                        var168.setUniform("VanillaFade", this.fTnBcWxOMw.buffer);
                        var168.setUniform("FaceAtlas", this.fhRmlNkVzZ.colorView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST, true));
                        var168.setUniform("TintMask", this.fhRmlNkVzZ.maskView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST, true));
                        var168.setUniform(
                           "Sampler2", Minecraft.getInstance().gameRenderer.lightmap(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
                        );
                        var168.setUniform("LodId", this.idView, this.msIVaNAQHs());
                        var168.setUniform("MainDepth", var81, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));

                        for (int var171 = var150; var171 < Math.min(var121.size(), var150 + var128); var171++) {
                           var168.setUniform("Quads", ((GpuBuffer[])var121.get(var171))[0]);
                           var168.setUniform("LodIds", ((GpuBuffer[])var121.get(var171))[1]);
                           var168.draw(3, 1, 0, 0);
                        }
                     } catch (Throwable var72) {
                        if (var168 != null) {
                           try {
                              var168.close();
                           } catch (Throwable var60) {
                              var72.addSuppressed(var60);
                           }
                        }

                        throw var72;
                     }

                     if (var168 != null) {
                        var168.close();
                     }
                  }

                  CJGeaUVVPo.mwCqIPDyVj("shade");
                  if (var17 != null) {
                     var17.mark("shade");
                  }

                  if (var112) {
                     GpuTextureView var151 = var11.getDepthTexture() instanceof GlTexture
                        ? this.fKTHLfGtGy.mSypHhMluc(var14, var11)
                        : var11.getDepthTextureView();
                     RenderPass var158 = var14.createRenderPass(
                        RenderPassDescriptor.builder(() -> "SGVulkanite half composite")
                           .withColorAttachment(var11.getColorTextureView())
                           .withRenderArea(new RenderArea(0, 0, var11.width, var11.height))
                           .withDepthAttachment(var11.getDepthTextureView(), OptionalDouble.empty())
                           .build()
                     );

                     try {
                        var158.setPipeline(RenderSystem.getCompiledPipeline(halfPlain ? CAcFbatBWt.HALF_COMPOSITE_PLAIN : CAcFbatBWt.HALF_COMPOSITE));
                        var158.setUniform("LodSmall", this.fvOwZKoZtM.colorView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                        var158.setUniform("SmallDepth", var81, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                        var158.setUniform("LodId", this.idView, this.msIVaNAQHs());
                        var158.setUniform("MainDepth", var151, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                        var158.draw(3, 1, 0, 0);
                     } catch (Throwable var67) {
                        if (var158 != null) {
                           try {
                              var158.close();
                           } catch (Throwable var59) {
                              var67.addSuppressed(var59);
                           }
                        }

                        throw var67;
                     }

                     if (var158 != null) {
                        var158.close();
                     }

                     CJGeaUVVPo.mwCqIPDyVj("half composite");
                     if (var17 != null) {
                        var17.mark("half composite");
                     }
                  }
               }

               if (drawGeometry && drawSolid && !this.fWPayfEZeL.isEmpty() && this.modelQuads != null) {
                  if (timeModelPass) {
                     GL11.glFinish();
                  }

                  long var113 = System.nanoTime();
                  boolean var129 = var29 && this.culler instanceof CtBWPsvyVS && CZnSWhZpSJ.models && CtsUICnAEl.on(3);
                  GpuBuffer var147 = (!var29 || !(this.culler instanceof CcVpabWKIp) || !CZnSWhZpSJ.MODELS.on(CZnSWhZpSJ.models)) && !var129
                     ? null
                     : this.modelRefsFor(var14, var15);
                  RenderPass var152 = this.mHgQOWCLse(var14, var11, var16, var76);

                  try {
                     if (var147 != null && this.culler instanceof CtBWPsvyVS var159) {
                        this.mpLpzvPTrh(var152, var147, var159, !var30 && var159.pyramidBuilt());
                     } else if (var147 == null) {
                        for (int var165 = 0; var165 < modelRepeat; var165++) {
                           this.drawList(var152, this.fWPayfEZeL, null, null, 4);
                        }
                     } else {
                        CcVpabWKIp var164 = (CcVpabWKIp)this.culler;
                        this.mUMluJJkUl(var152, var147, var164, !var30 && var164.pyramidBuilt());
                     }
                  } catch (Throwable var71) {
                     if (var152 != null) {
                        try {
                           var152.close();
                        } catch (Throwable var58) {
                           var71.addSuppressed(var58);
                        }
                     }

                     throw var71;
                  }

                  if (var152 != null) {
                     var152.close();
                  }

                  if (var147 != null) {
                     if (var129) {
                        CtsUICnAEl.mPsxvgPLgC();
                     } else {
                        CZnSWhZpSJ.missed();
                     }
                  }

                  if (timeModelPass) {
                     GL11.glFinish();
                     modelPassNanos = modelPassNanos + (System.nanoTime() - var113);
                     modelPassFrames++;
                  }

                  CJGeaUVVPo.mwCqIPDyVj("models");
                  if (var17 != null) {
                     var17.mark("models");
                  }
               }

               if (drawSolid && drawBeams && this.fQrwgtFlfr > 0 && this.beamBuffer != null) {
                  var110 = var14.createRenderPass(
                     () -> "SGVulkanite beacon beams", var11.getColorTextureView(), Optional.empty(), var11.getDepthTextureView(), OptionalDouble.empty()
                  );

                  try {
                     var110.setPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.beam()));
                     RenderSystem.bindDefaultUniforms(var110);
                     var110.setUniform("LodFrame", var16);
                     var110.setUniform("Beams", this.beamBuffer);
                     var110.setUniform("VanillaFade", this.fTnBcWxOMw.buffer);
                     var110.setUniform("SeamDepth", var76, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                     var110.draw(this.fQrwgtFlfr * 6, 1, 0, 0);
                  } catch (Throwable var66) {
                     if (var110 != null) {
                        try {
                           var110.close();
                        } catch (Throwable var57) {
                           var66.addSuppressed(var57);
                        }
                     }

                     throw var66;
                  }

                  if (var110 != null) {
                     var110.close();
                  }

                  CJGeaUVVPo.mwCqIPDyVj("beacon beams");
                  if (var17 != null) {
                     var17.mark("beacon beams");
                  }
               }

               if (this.mcyApfXdGx() && (!var84 || !fusedAo)) {
                  GpuTextureView var115 = this.frOuZHaoEQ.mSypHhMluc(var14, var11);
                  RenderPass var122 = var14.createRenderPass(() -> "SGVulkanite ao", var11.getColorTextureView(), Optional.empty());

                  try {
                     var122.setPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.AO));
                     RenderSystem.bindDefaultUniforms(var122);
                     var122.setUniform("LodFrame", var16);
                     var122.setUniform("LodColor", var115, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                     var122.setUniform("MainDepth", var11.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                     var122.setUniform("SeamDepth", var76, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                     var122.draw(3, 1, 0, 0);
                  } catch (Throwable var65) {
                     if (var122 != null) {
                        try {
                           var122.close();
                        } catch (Throwable var56) {
                           var65.addSuppressed(var56);
                        }
                     }

                     throw var65;
                  }

                  if (var122 != null) {
                     var122.close();
                  }

                  CJGeaUVVPo.mwCqIPDyVj("ambient occlusion");
                  if (var17 != null) {
                     var17.mark("ambient occlusion");
                  }
               }

               if (edgeSmoothing && this.fobddFrwQj && drawSolid && this.quality < 6.0F) {
                  GpuTextureView var116 = this.fHTZDxmsDh.mSypHhMluc(var14, var11);
                  RenderPass var123 = var14.createRenderPass(() -> "SGVulkanite edge smoothing", var11.getColorTextureView(), Optional.empty());

                  try {
                     var123.setPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.EDGE));
                     RenderSystem.bindDefaultUniforms(var123);
                     var123.setUniform("LodColor", var116, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                     var123.setUniform("MainDepth", var11.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                     var123.setUniform("SeamDepth", var76, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                     var123.draw(3, 1, 0, 0);
                  } catch (Throwable var64) {
                     if (var123 != null) {
                        try {
                           var123.close();
                        } catch (Throwable var55) {
                           var64.addSuppressed(var55);
                        }
                     }

                     throw var64;
                  }

                  if (var123 != null) {
                     var123.close();
                  }

                  CJGeaUVVPo.mwCqIPDyVj("edge smoothing");
                  if (var17 != null) {
                     var17.mark("edge smoothing");
                  }
               }

               GpuBuffer var117 = drawWater && waterRefs ? this.waterRefsFor(var14, var15, var3, var4, var8) : null;
               CJGeaUVVPo.mwCqIPDyVj("before water");
               if (var17 != null) {
                  var17.mark("before water");
               }

               boolean var124 = timeWaterPass && this.vulkan == null;
               long var130 = 0L;
               if (var124) {
                  GL11.glFinish();
                  if (this.fVklGaNbpw == 0) {
                     this.fVklGaNbpw = GL15.glGenQueries();
                  }

                  var130 = System.nanoTime();
                  GL15.glBeginQuery(35092, this.fVklGaNbpw);
                  waterIssued = waterIssued + (var117 == null ? 0L : this.fWfWdIOcAk * 16L);
                  if ((translucentLayers & 1) != 0) {
                     for (CvRHpTQXHG.NbQyEZYGHw var160 : var3) {
                        waterQuads = waterQuads + var160.count() / 2;
                     }

                     waterDraws = waterDraws + var3.size();
                  }

                  if ((translucentLayers & 2) != 0) {
                     for (CvRHpTQXHG.NbQyEZYGHw var161 : var4) {
                        waterQuads = waterQuads + var161.count() / 2;
                     }

                     waterDraws = waterDraws + var4.size();
                  }
               }

               boolean var155 = var117 == null && drawWater && !waterRefs && (!var4.isEmpty() || !var3.isEmpty());
               boolean var162 = var117 != null && var29 && this.culler instanceof CcVpabWKIp && CZnSWhZpSJ.WATER.on(CZnSWhZpSJ.water);
               boolean var166 = var117 != null && var29 && this.culler instanceof CtBWPsvyVS && CZnSWhZpSJ.water && CtsUICnAEl.on(2);
               boolean var169 = false;
               if (var117 != null && waterCull && var29 && gpuCulling && this.culler != null && !var162 && !var166) {
                  if ((var30 || (ablate & 2) != 0) && this.fBjciIvojy == var6 && this.waterCulledOut != null && this.waterCulledOut == this.culler.waterOut()) {
                     var169 = true;
                  } else {
                     ArrayList var172 = new ArrayList(this.fBeclddohs.size());

                     for (CqmozOFnhh var50 : this.fBeclddohs) {
                        var172.add(var50.buffer);
                     }

                     try {
                        var169 = this.culler
                           .cullWater(var117, this.fYKyTUveqp, this.fWfWdIOcAk, this.fcxIfxxgVt, this.fPBxAeMMuO, this.fVzTPnzbMV, var172, !var30 && !var78);
                     } catch (RuntimeException var70) {
                        SGVulkanite.LOGGER.warn("SGVulkanite water cull failed, the water is drawn w/o it", var70);
                        waterCull = false;
                        var169 = false;
                     }

                     waterCullRuns++;
                     this.fBjciIvojy = var169 ? var6 : Long.MIN_VALUE;
                     this.waterCulledOut = var169 ? this.culler.waterOut() : null;
                  }
               }

               if (var169) {
                  waterCullFrames++;
               }

               GpuBuffer var173 = var169 ? this.culler.waterOut() : null;
               GpuBuffer var174 = var169 ? this.culler.waterArgs() : null;
               boolean var175 = bothSides(var1.realX(), var1.realY(), var1.realZ());
               if (var117 != null || var155 || var175) {
                  RenderPass var51 = this.mjMwLFBZZH(var14, var11, var16, var76);

                  try {
                     if (var117 != null && var166) {
                        var51.setPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.translucent()));
                        CtBWPsvyVS var176 = (CtBWPsvyVS)this.culler;
                        this.mLePMBOIzz(var51, var117, var176, translucentLayers, !var30 && var176.pyramidBuilt(), var78);
                     } else if (var117 != null && var162) {
                        var51.setPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.translucent()));
                        CcVpabWKIp var52 = (CcVpabWKIp)this.culler;
                        this.mdqcaHsyoy(var51, var117, var52, translucentLayers, !var30 && var52.pyramidBuilt(), var78);
                     } else if (var117 != null && var173 != null && var174 != null) {
                        var51.setPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.translucent()));
                        if ((translucentLayers & 1) != 0) {
                           this.mKixcPYsye(var51, var173, var174, 0);
                        }

                        if ((translucentLayers & 2) != 0) {
                           this.mKixcPYsye(var51, var173, var174, 1);
                        }
                     } else if (var117 != null) {
                        var51.setPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.translucent()));
                        if ((translucentLayers & 1) != 0) {
                           this.mrRQlWOYHz(var51, var117, this.fnMGjjcUiW[0]);
                        }

                        if ((translucentLayers & 2) != 0) {
                           this.mrRQlWOYHz(var51, var117, this.fnMGjjcUiW[1]);
                        }
                     } else if (var155) {
                        var51.setPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.translucentTiles()));
                        if ((translucentLayers & 1) != 0) {
                           this.drawList(var51, var3, var23, var22);
                        }

                        if ((translucentLayers & 2) != 0) {
                           this.drawList(var51, var4, var23, var21);
                        }
                     }

                     if (var175) {
                        var51.setPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.DARK));
                        var51.draw(3, 1, 0, 0);
                     }
                  } catch (Throwable var69) {
                     if (var51 != null) {
                        try {
                           var51.close();
                        } catch (Throwable var54) {
                           var69.addSuppressed(var54);
                        }
                     }

                     throw var69;
                  }

                  if (var51 != null) {
                     var51.close();
                  }
               }

               if (var162) {
                  CZnSWhZpSJ.missed();
               }

               if (var166) {
                  CtsUICnAEl.mPsxvgPLgC();
               }

               if (var124) {
                  GL15.glEndQuery(35092);
                  GL11.glFinish();
                  waterPassNanos = waterPassNanos + (System.nanoTime() - var130);
                  waterPassFrames++;
                  waterSamples = waterSamples + GL15.glGetQueryObjecti(this.fVklGaNbpw, 34918);
               }

               CJGeaUVVPo.mwCqIPDyVj("water");
               if (var17 != null) {
                  var17.mark("water");
               }

               if (var29 && !var30) {
                  this.culler.afterDraw();
               }

               CJGeaUVVPo.mwCqIPDyVj("after draw");
               if (var17 != null) {
                  var17.mark("after draw");
               }
            }
         }
      }
   }

   private CcVpabWKIp mlkbovMDGW(CcVpabWKIp var1) {
      var1.meshMasks(this.ftlMVbZcZZ.buffer);
      return var1;
   }

   private CtBWPsvyVS mlIncJkGkc(CtBWPsvyVS var1) {
      var1.meshMasks(this.ftlMVbZcZZ.buffer);
      return var1;
   }

   private Matrix4fc mDjRTqtViZ(CvRHpTQXHG.NoNEoQlwsY var1) {
      return (Matrix4fc)(RenderSystem.getDevice().getDeviceInfo().isZZeroToOne()
         ? mHZrLQasNQ(var1).viewProjection()
         : this.fbxAymfPsa.identity().m22(0.5F).m32(0.5F).mul(mHZrLQasNQ(var1).viewProjection()));
   }

   private static CvRHpTQXHG.NoNEoQlwsY mHZrLQasNQ(CvRHpTQXHG.NoNEoQlwsY var0) {
      CUbLKSIWTX.Frame var1 = CUbLKSIWTX.current;
      if (var1 == null) {
         return var0;
      } else if (!var1.detached()) {
         CUbLKSIWTX.mGUXqcKEkf(var1, var0.viewProjection());
         return var0;
      } else {
         Matrix4fc var2 = CUbLKSIWTX.eyesCull(var1);
         return new CvRHpTQXHG.NoNEoQlwsY(
            var0.viewRotation(),
            var2 != null ? var2 : var1.viewProjection(),
            var1.x(),
            var1.y(),
            var1.z(),
            var0.maskOriginX(),
            var0.maskOriginZ(),
            var0.shifted(),
            var0.realX(),
            var0.realY(),
            var0.realZ()
         );
      }
   }

   private void mvRhTNgajz(
      CvRHpTQXHG.NoNEoQlwsY var1, List<CvRHpTQXHG.NbQyEZYGHw> var2, List<CvRHpTQXHG.NbQyEZYGHw> var3, List<CvRHpTQXHG.NbQyEZYGHw> var4, long var5
   ) {
      this.packWaterFrame = null;
      CoDXcOWLVx var7 = this.packTerrain();
      if (var7 != null) {
         ShaderPacks.closeHeldPass();
         this.fUAVelTRYd = false;
         CIBaVYmZcO var8 = ShaderPacks.neutralVoxyLods();
         if (var8 != null) {
            this.miyUowvWzB(var8, var7, var1, var2, var3, var4, var5);
         } else {
            CVaWVUWQYb var9 = this.vulkan == null ? ShaderPacks.voxyLods() : null;
            if (var9 != null) {
               this.mqjMafThnB(var9, var7, var1, var2, var3, var4, var5);
            } else {
               VoxyPatch var10 = this.vulkan != null ? ShaderPacks.vitrailVoxy() : null;
               if (var10 != null) {
                  this.mOGwBwMueE(var10, var7, var1, var2, var3, var4, var5);
               } else {
                  this.fUAVelTRYd = packModelsOn
                     && drawGeometry
                     && drawSolid
                     && !this.fWPayfEZeL.isEmpty()
                     && this.modelQuads != null
                     && var7.modelsOn()
                     && !ShaderPacks.vitrailPack();
                  if (drawWater) {
                     ArrayList var11 = new ArrayList();
                     if ((translucentLayers & 1) != 0) {
                        var11.addAll(var3);
                     }

                     if ((translucentLayers & 2) != 0) {
                        var11.addAll(var4);
                     }

                     this.fISsLNXfJU = this.mGjGKbpDWX(var7, this.mdEjVMpLna(var1), 1, var11);
                     this.packWaterFrame = var1;
                  }

                  this.mZFgDDVwrK(var7, var1, var2, var5);
                  this.muwfFmcbOs(var7, var1);
               }
            }
         }
      }
   }

   private void mZFgDDVwrK(CoDXcOWLVx var1, CvRHpTQXHG.NoNEoQlwsY var2, List<CvRHpTQXHG.NbQyEZYGHw> var3, long var4) {
      if (!var3.isEmpty() && drawSolid) {
         RenderTarget var6 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
         CommandEncoder var7 = RenderSystem.getDevice().createCommandEncoder();
         CoDXcOWLVx.Frame var8 = this.mdEjVMpLna(var2);
         this.feLKfiyuif = Long.MIN_VALUE;
         if (this.culler != null && (gpuCulling || this.fuXiiErpGi)) {
            CRmIlzgGyD var15 = this.culler;
            int var10 = var15.lastVisible();
            var1.reserve(0, var10 + (var10 >> 2) + 4096);
            var15.limitVisible(var1.capacity(0));
            if (var15.cullEarly(
               var3,
               this.myctFkKYZW(),
               this.fuXiiErpGi,
               this.fVcVWTlJAR,
               gpuCulling,
               this.mDjRTqtViZ(var2),
               mHZrLQasNQ(var2).cameraX(),
               mHZrLQasNQ(var2).cameraY(),
               mHZrLQasNQ(var2).cameraZ(),
               var6.width,
               var6.height,
               var4
            )) {
               DeviceFeatures var11 = RenderSystem.getDevice().getDeviceInfo().features();
               boolean var12 = var11.drawIndirect() && var11.multiDrawIndirect();
               var1.expandVisible(var8, var15.visible(), var15.cullArgs());
               this.mGeHVQqORQ(var7, var6, var2, false, 0, var3x -> this.mtVVoYyJGj(var3x, var15.drawArgs(), var12));
               GpuTextureView var13 = this.fFvGARpAxK && fVgcQFKsED ? VitrailVoxy.lodDepth() : null;
               if (var13 != null && var15 instanceof CtBWPsvyVS var14 && this.vitrailToVanilla != null) {
                  var14.cullLate(var6.getDepthTextureView(), var13, this.vitrailToVanilla);
               } else {
                  var15.cullLate(var6.getDepthTextureView());
               }

               var1.expandVisible(var8, var15.visible(), var15.cullArgs());
               this.mGeHVQqORQ(var7, var6, var2, false, 0, var3x -> this.mtVVoYyJGj(var3x, var15.lateDrawArgs(), var12));
               var15.afterDraw();
            }
         } else if (!this.fuXiiErpGi) {
            List var9 = this.mlxHPdVHpi()
               ? this.fZvjuQxehs
                  .mcCLbfzOwz(
                     var3,
                     mHZrLQasNQ(var2).viewProjection(),
                     mHZrLQasNQ(var2).cameraX(),
                     mHZrLQasNQ(var2).cameraY(),
                     mHZrLQasNQ(var2).cameraZ(),
                     var6.width,
                     var6.height,
                     var4
                  )
               : var3;
            this.mwNBxIEcPm(var7, var6, var2, false, 0, this.mGjGKbpDWX(var1, var8, 0, var9));
         }
      }
   }

   private void mqjMafThnB(
      CVaWVUWQYb var1,
      CoDXcOWLVx var2,
      CvRHpTQXHG.NoNEoQlwsY var3,
      List<CvRHpTQXHG.NbQyEZYGHw> var4,
      List<CvRHpTQXHG.NbQyEZYGHw> var5,
      List<CvRHpTQXHG.NbQyEZYGHw> var6,
      long var7
   ) {
      RenderTarget var9 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
      int var10 = ((GlTexture)var9.getDepthTexture()).glId();
      var1.textures(((GlTexture)this.fhRmlNkVzZ.color).glId(), ((GlTexture)this.fhRmlNkVzZ.mask).glId());
      Integer var11 = CrSrKpLGkb.handle(this.fRraSnnAPp);
      if (var11 != null) {
         var2.voxyLayout(true);

         label137: {
            try {
               CoDXcOWLVx.Frame var12 = this.mdEjVMpLna(var3);
               int var13 = 0;
               if (drawWater) {
                  ArrayList var14 = new ArrayList();
                  if ((translucentLayers & 1) != 0) {
                     var14.addAll(var5);
                  }

                  if ((translucentLayers & 2) != 0) {
                     var14.addAll(var6);
                  }

                  var13 = this.mGjGKbpDWX(var2, var12, 1, var14);
               }

               var1.begin(var10);
               if (!Boolean.getBoolean("sgvulkanite.voxynodraw")) {
                  Matrix4f var21 = var1.toVanilla(this.mDjRTqtViZ(var3), new Matrix4f());
                  if (!var4.isEmpty() && drawSolid) {
                     this.feLKfiyuif = Long.MIN_VALUE;
                     if (this.culler != null && (gpuCulling || this.fuXiiErpGi)) {
                        CRmIlzgGyD var22 = this.culler;
                        int var24 = var22.lastVisible();
                        var2.reserve(0, var24 + (var24 >> 2) + 4096);
                        var22.limitVisible(var2.capacity(0));
                        if (var22.cullEarly(
                           var4,
                           this.myctFkKYZW(),
                           this.fuXiiErpGi,
                           this.fVcVWTlJAR,
                           gpuCulling,
                           this.mDjRTqtViZ(var3),
                           mHZrLQasNQ(var3).cameraX(),
                           mHZrLQasNQ(var3).cameraY(),
                           mHZrLQasNQ(var3).cameraZ(),
                           var9.width,
                           var9.height,
                           var7
                        )) {
                           var2.expandVisible(var12, var22.visible(), var22.cullArgs());
                           var1.drawOpaque(this.mJvyrMHNSL(var2.vertices(0)), var11, () -> this.mKvTJekYVt(var22.drawArgs()));
                           if (var22 instanceof CcVpabWKIp var17 && var1.fullSize()) {
                              var17.cullLateVoxy(var9.getDepthTextureView(), var1.opaqueDepth(), var21, null, var1.reversed());
                           } else {
                              var22.cullLate(var9.getDepthTextureView());
                           }

                           var2.expandVisible(var12, var22.visible(), var22.cullArgs());
                           var1.drawOpaque(this.mJvyrMHNSL(var2.vertices(0)), var11, () -> this.mKvTJekYVt(var22.lateDrawArgs()));
                           var22.afterDraw();
                        }
                     } else if (!this.fuXiiErpGi) {
                        List var15 = this.mlxHPdVHpi()
                           ? this.fZvjuQxehs
                              .mcCLbfzOwz(
                                 var4,
                                 mHZrLQasNQ(var3).viewProjection(),
                                 mHZrLQasNQ(var3).cameraX(),
                                 mHZrLQasNQ(var3).cameraY(),
                                 mHZrLQasNQ(var3).cameraZ(),
                                 var9.width,
                                 var9.height,
                                 var7
                              )
                           : var4;
                        int var16 = this.mGjGKbpDWX(var2, var12, 0, var15);
                        if (var16 > 0) {
                           var1.drawOpaque(this.mJvyrMHNSL(var2.vertices(0)), var11, () -> mpdaRPTFIv(var16));
                        }
                     }
                  }

                  var1.beginTranslucent();
                  if (var13 > 0) {
                     int var23 = var13;
                     var1.drawTranslucent(this.mJvyrMHNSL(var2.vertices(1)), var11, () -> mpdaRPTFIv(var23));
                  }

                  var1.finish(var10, var21);
                  break label137;
               }
            } finally {
               var2.voxyLayout(false);
            }

            return;
         }

         this.fISsLNXfJU = 0;
      }
   }

   private void miyUowvWzB(
      CIBaVYmZcO var1,
      CoDXcOWLVx var2,
      CvRHpTQXHG.NoNEoQlwsY var3,
      List<CvRHpTQXHG.NbQyEZYGHw> var4,
      List<CvRHpTQXHG.NbQyEZYGHw> var5,
      List<CvRHpTQXHG.NbQyEZYGHw> var6,
      long var7
   ) {
      RenderTarget var9 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
      var2.voxyLayout(true);

      label169: {
         try {
            CoDXcOWLVx.Frame var10 = this.mdEjVMpLna(var3);
            int var11 = 0;
            if (drawWater) {
               ArrayList var12 = new ArrayList();
               if ((translucentLayers & 1) != 0) {
                  var12.addAll(var5);
               }

               if ((translucentLayers & 2) != 0) {
                  var12.addAll(var6);
               }

               var11 = this.mGjGKbpDWX(var2, var10, 1, var12);
            }

            Matrix4f var25 = var1.toVanilla(this.mDjRTqtViZ(var3), new Matrix4f());
            var1.begin(this.fhRmlNkVzZ.colorView, this.fhRmlNkVzZ.maskView, var25);
            if (!Boolean.getBoolean("sgvulkanite.voxynodraw")) {
               if (!var4.isEmpty() && drawSolid) {
                  this.feLKfiyuif = Long.MIN_VALUE;
                  if (this.culler != null && (gpuCulling || this.fuXiiErpGi)) {
                     CRmIlzgGyD var26 = this.culler;
                     int var28 = var26.lastVisible();
                     var2.reserve(0, var28 + (var28 >> 2) + 4096);
                     var26.limitVisible(var2.capacity(0));
                     if (var26.cullEarly(
                        var4,
                        this.myctFkKYZW(),
                        this.fuXiiErpGi,
                        this.fVcVWTlJAR,
                        gpuCulling,
                        this.mDjRTqtViZ(var3),
                        mHZrLQasNQ(var3).cameraX(),
                        mHZrLQasNQ(var3).cameraY(),
                        mHZrLQasNQ(var3).cameraZ(),
                        var9.width,
                        var9.height,
                        var7
                     )) {
                        DeviceFeatures var15 = RenderSystem.getDevice().getDeviceInfo().features();
                        boolean var16 = var15.drawIndirect() && var15.multiDrawIndirect();
                        var2.expandVisible(var10, var26.visible(), var26.cullArgs());
                        var1.drawOpaque(var2.vertices(0), this.fRraSnnAPp, var3x -> this.muUefULaRI(var3x, var26.drawArgs(), var16));
                        GpuTextureView var17 = var1.fullSize() ? var1.opaqueDepth() : null;
                        if (var17 != null && var26 instanceof CcVpabWKIp var18 && var17.texture() instanceof GlTexture var19) {
                           var18.cullLateVoxy(var9.getDepthTextureView(), var19.glId(), var25, null, true);
                        } else if (var17 != null && var26 instanceof CtBWPsvyVS var20) {
                           var20.cullLate(var9.getDepthTextureView(), var17, var25);
                        } else {
                           var26.cullLate(var9.getDepthTextureView());
                        }

                        var2.expandVisible(var10, var26.visible(), var26.cullArgs());
                        var1.drawOpaque(var2.vertices(0), this.fRraSnnAPp, var3x -> this.muUefULaRI(var3x, var26.lateDrawArgs(), var16));
                        var26.afterDraw();
                     }
                  } else if (!this.fuXiiErpGi) {
                     List var13 = this.mlxHPdVHpi()
                        ? this.fZvjuQxehs
                           .mcCLbfzOwz(
                              var4,
                              mHZrLQasNQ(var3).viewProjection(),
                              mHZrLQasNQ(var3).cameraX(),
                              mHZrLQasNQ(var3).cameraY(),
                              mHZrLQasNQ(var3).cameraZ(),
                              var9.width,
                              var9.height,
                              var7
                           )
                        : var4;
                     int var14 = this.mGjGKbpDWX(var2, var10, 0, var13);
                     if (var14 > 0) {
                        var1.drawOpaque(var2.vertices(0), this.fRraSnnAPp, var1x -> meSgyEkEaJ(var1x, var14));
                     }
                  }
               }

               var1.afterOpaque();
               if (var11 > 0) {
                  int var27 = var11;
                  var1.drawTranslucent(var2.vertices(1), this.fRraSnnAPp, var1x -> meSgyEkEaJ(var1x, var27));
               }

               var1.finish();
               break label169;
            }
         } finally {
            var2.voxyLayout(false);
         }

         return;
      }

      this.fISsLNXfJU = 0;
   }

   private void muUefULaRI(CIBaVYmZcO.NhLhcYoIwK var1, GpuBuffer var2, boolean var3) {
      int var4 = this.culler.drawCommands();
      if (var4 > 0) {
         if (var3) {
            var1.indirect(var2.slice(0L, var4 * 20L), var4);
         } else {
            for (int var5 = 0; var5 < var4; var5++) {
               var1.indirect(var2.slice(var5 * 20L, 20L), 1);
            }
         }
      }
   }

   private static void meSgyEkEaJ(CIBaVYmZcO.NhLhcYoIwK var0, int var1) {
      for (int var2 = 0; var2 < var1; var2 += 262144) {
         var0.indexed(Math.min(var1 - var2, 262144) * 6, 0, var2 * 4);
      }
   }

   private void mOGwBwMueE(
      VoxyPatch var1,
      CoDXcOWLVx var2,
      CvRHpTQXHG.NoNEoQlwsY var3,
      List<CvRHpTQXHG.NbQyEZYGHw> var4,
      List<CvRHpTQXHG.NbQyEZYGHw> var5,
      List<CvRHpTQXHG.NbQyEZYGHw> var6,
      long var7
   ) {
      RenderTarget var9 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
      var2.voxyLayout(true);
      this.fFvGARpAxK = true;

      try {
         CoDXcOWLVx.Frame var10 = this.mdEjVMpLna(var3);
         int var11 = 0;
         if (drawWater) {
            ArrayList var12 = new ArrayList();
            if ((translucentLayers & 1) != 0) {
               var12.addAll(var5);
            }

            if ((translucentLayers & 2) != 0) {
               var12.addAll(var6);
            }

            var11 = this.mGjGKbpDWX(var2, var10, 1, var12);
         }

         Matrix4f var16 = new Matrix4f(this.mDjRTqtViZ(var3)).mul(VoxyView.VIEW_PROJ_INV);
         VitrailVoxy.begin(var9, var1, this.fhRmlNkVzZ.maskView, var16);
         this.vitrailToVanilla = var16;
         if (!Boolean.getBoolean("sgvulkanite.voxynodraw")) {
            this.mZFgDDVwrK(var2, var3, var4, var7);
            VitrailVoxy.afterOpaque();
            this.mwNBxIEcPm(RenderSystem.getDevice().createCommandEncoder(), var9, var3, true, 1, var11);
            VitrailVoxy.finish();
            return;
         }
      } finally {
         this.fFvGARpAxK = false;
         var2.voxyLayout(false);
      }
   }

   private int mJvyrMHNSL(GpuBuffer var1) {
      Integer var2 = CrSrKpLGkb.handle(var1);
      return var2 == null ? 0 : var2;
   }

   private void mKvTJekYVt(GpuBuffer var1) {
      int var2 = this.culler.drawCommands();
      if (var2 > 0) {
         GL43C.glBindBuffer(36671, this.mJvyrMHNSL(var1));
         DeviceFeatures var3 = RenderSystem.getDevice().getDeviceInfo().features();
         if (var3.drawIndirect() && var3.multiDrawIndirect()) {
            GL43C.glMultiDrawElementsIndirect(4, 5125, 0L, var2, 20);
         } else {
            for (int var4 = 0; var4 < var2; var4++) {
               GL43C.glDrawElementsIndirect(4, 5125, var4 * 20L);
            }
         }

         GL43C.glBindBuffer(36671, 0);
      }
   }

   private static void mpdaRPTFIv(int var0) {
      for (int var1 = 0; var1 < var0; var1 += 262144) {
         GL32C.glDrawElementsBaseVertex(4, Math.min(var0 - var1, 262144) * 6, 5125, 0L, var1 * 4);
      }
   }

   public void drawPackWaterInto(RenderPass var1) {
      CvRHpTQXHG.NoNEoQlwsY var2 = this.packWaterFrame;
      this.packWaterFrame = null;
      if (var2 != null && this.pack != null && this.fISsLNXfJU != 0 && ShaderPacks.inUse() && !ShaderPacks.vitrailPack()) {
         this.mfVnnEUUQl(var1, var2, true, 1);

         for (int var3 = 0; var3 < this.fISsLNXfJU; var3 += 262144) {
            var1.drawIndexed(Math.min(this.fISsLNXfJU - var3, 262144) * 6, 1, 0, var3 * 4, 0);
         }
      }
   }

   public void drawPackWater() {
      CvRHpTQXHG.NoNEoQlwsY var1 = this.packWaterFrame;
      this.packWaterFrame = null;
      if (var1 != null && this.pack != null && this.fISsLNXfJU != 0 && ShaderPacks.inUse()) {
         this.mwNBxIEcPm(
            RenderSystem.getDevice().createCommandEncoder(), Minecraft.getInstance().gameRenderer.mainRenderTarget(), var1, true, 1, this.fISsLNXfJU
         );
      }
   }

   private @Nullable CoDXcOWLVx packTerrain() {
      if (this.models == null) {
         return null;
      }

      if (this.pack == null) {
         this.pack = this.vulkan != null ? CADQqePIAX.tryCreate() : CtzlagRUpa.tryCreate();
         if (this.pack == null) {
            return null;
         }
      }

      this.pack.beginFrame();
      this.pack.syncIds(this.models);
      if (this.vanillaMask != null) {
         this.pack.syncMask(this.vanillaMask, this.frRVzWMOEe);
      }

      if (this.averageView == null) {
         this.averageView = RenderSystem.getDevice().createTextureView(this.fhRmlNkVzZ.color, 4, 1);
      }

      return this.pack;
   }

   private CoDXcOWLVx.Frame mdEjVMpLna(CvRHpTQXHG.NoNEoQlwsY var1) {
      float[] var2 = this.fUAVelTRYd
         ? new float[]{modelFarPixels, blockPixelsAtOne, innerLeavesPacked(), 1.0F}
         : new float[]{0.0F, blockPixelsAtOne, innerLeavesPacked(), 0.0F};
      return new CoDXcOWLVx.Frame(
         this.fWFDcnffTR,
         this.feDBazgTAI,
         this.ftlMVbZcZZ.buffer,
         this.fhRmlNkVzZ.maskView,
         var1.cameraX(),
         var1.cameraY(),
         var1.cameraZ(),
         this.fLXoqJjLeh,
         this.fdbVICfOym,
         this.vanillaMask != null,
         var2
      );
   }

   private void muwfFmcbOs(CoDXcOWLVx var1, CvRHpTQXHG.NoNEoQlwsY var2) {
      if (this.fUAVelTRYd && this.modelQuads != null) {
         ArrayList var3 = new ArrayList<>(this.fWPayfEZeL);
         var3.sort(Comparator.comparingInt(CvRHpTQXHG.NbQyEZYGHw::arena));
         byte var4 = 4;
         int[] var5 = new int[var3.size() * 3];
         int var6 = 0;

         for (int var7 = 0; var7 < var3.size(); var7++) {
            CvRHpTQXHG.NbQyEZYGHw var8 = (CvRHpTQXHG.NbQyEZYGHw)var3.get(var7);
            int var9 = var8.count() / var4;
            var5[var7 * 3] = var8.arena();
            var5[var7 * 3 + 1] = var8.offset() / var4;
            var5[var7 * 3 + 2] = var9;
            var6 += var9;
         }

         if (var6 != 0) {
            var1.reserve(2, var6);
            var1.expandModels(this.mdEjVMpLna(var2), this.myctFkKYZW(), var5, var3.size(), this.modelQuads);
            RenderTarget var10 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
            this.mwNBxIEcPm(RenderSystem.getDevice().createCommandEncoder(), var10, var2, false, 2, var6);
         }
      }
   }

   private List<GpuBuffer> myctFkKYZW() {
      ArrayList var1 = new ArrayList(this.fBeclddohs.size());

      for (CqmozOFnhh var3 : this.fBeclddohs) {
         var1.add(var3.buffer);
      }

      return var1;
   }

   private int mGjGKbpDWX(CoDXcOWLVx var1, CoDXcOWLVx.Frame var2, int var3, List<CvRHpTQXHG.NbQyEZYGHw> var4) {
      if (var4.isEmpty()) {
         return 0;
      }

      ArrayList var5 = new ArrayList(var4);
      var5.sort(Comparator.comparingInt(CvRHpTQXHG.NbQyEZYGHw::arena));
      int[] var6 = new int[var5.size() * 3];
      int var7 = 0;

      for (int var8 = 0; var8 < var5.size(); var8++) {
         CvRHpTQXHG.NbQyEZYGHw var9 = (CvRHpTQXHG.NbQyEZYGHw)var5.get(var8);
         int var10 = Math.min(var9.count() / 2, 262144);
         var6[var8 * 3] = var9.arena();
         var6[var8 * 3 + 1] = var9.offset() / 2;
         var6[var8 * 3 + 2] = var10;
         var7 += var10;
      }

      var1.reserve(var3, var7);
      var1.expandRuns(var2, var3, this.myctFkKYZW(), var6, var5.size());
      return var7;
   }

   private void mwNBxIEcPm(CommandEncoder var1, RenderTarget var2, CvRHpTQXHG.NoNEoQlwsY var3, boolean var4, int var5, int var6) {
      if (var6 != 0) {
         this.mGeHVQqORQ(var1, var2, var3, var4, var5, var1x -> {
            for (int var2x = 0; var2x < var6; var2x += 262144) {
               var1x.drawIndexed(Math.min(var6 - var2x, 262144) * 6, 1, 0, var2x * 4, 0);
            }
         });
      }
   }

   private void mGeHVQqORQ(CommandEncoder var1, RenderTarget var2, CvRHpTQXHG.NoNEoQlwsY var3, boolean var4, int var5, Consumer<RenderPass> var6) {
      GpuBuffer var7 = this.pack.vertices(var5);
      if (this.vulkan != null && ShaderPacks.vitrailPack()) {
         Consumer var13 = var3x -> {
            var3x.setVertexBuffer(0, var7.slice(0L, var7.size()));
            var3x.setIndexBuffer(this.fRraSnnAPp, IndexType.INT);
            var6.accept(var3x);
         };
         if (this.fFvGARpAxK) {
            ShaderPacks.drawVitrailVoxy(var4, var7, this.fRraSnnAPp, this.fhRmlNkVzZ.colorView, var3.viewRotation(), var13);
         } else {
            ShaderPacks.drawVitrail(var4, var7, this.fRraSnnAPp, this.averageView, var3.viewRotation(), var13);
         }
      } else {
         RenderPass var8 = var1.createRenderPass(
            () -> "SGVulkanite shader pack lods", var2.getColorTextureView(), Optional.empty(), var2.getDepthTextureView(), OptionalDouble.empty()
         );

         try {
            this.mfVnnEUUQl(var8, var3, var4, var5);
            var6.accept(var8);
         } catch (Throwable var12) {
            if (var8 != null) {
               try {
                  var8.close();
               } catch (Throwable var11) {
                  var12.addSuppressed(var11);
               }
            }

            throw var12;
         }

         if (var8 != null) {
            var8.close();
         }
      }
   }

   private void mfVnnEUUQl(RenderPass var1, CvRHpTQXHG.NoNEoQlwsY var2, boolean var3, int var4) {
      GpuBuffer var5 = this.pack.vertices(var4);
      RenderPipeline var6 = var3 ? ShaderPacks.water() : ShaderPacks.terrain();
      var1.setPipeline(RenderSystem.getCompiledPipeline(var6));
      RenderSystem.bindDefaultUniforms(var1);
      var1.setUniform(
         "DynamicTransforms",
         RenderSystem.getDynamicUniforms()
            .writeTransform(new Matrix4f(var2.viewRotation()), new Vector4f(1.0F, 1.0F, 1.0F, 1.0F), new Vector3f(), new Matrix4f())
      );
      if (var4 == 2) {
         AbstractTexture var7 = Minecraft.getInstance().getTextureManager().getTexture(TextureAtlas.LOCATION_BLOCKS);
         var1.setUniform("Sampler0", var7.getTextureView(), this.mcayqIIwbL());
      } else {
         var1.setUniform("Sampler0", this.averageView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
      }

      var1.setUniform("Sampler2", Minecraft.getInstance().gameRenderer.lightmap(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
      var1.setVertexBuffer(0, var5.slice(0L, var5.size()));
      var1.setIndexBuffer(this.fRraSnnAPp, IndexType.INT);
   }

   private RenderPass mjMwLFBZZH(CommandEncoder var1, RenderTarget var2, GpuBuffer var3, GpuTextureView var4) {
      RenderPass var5 = var1.createRenderPass(
         () -> "SGVulkanite", var2.getColorTextureView(), Optional.empty(), var2.getDepthTextureView(), OptionalDouble.empty()
      );
      var5.setPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.opaque()));
      var5.setIndexBuffer(this.fRraSnnAPp, IndexType.INT);
      RenderSystem.bindDefaultUniforms(var5);
      var5.setUniform("LodFrame", var3);
      var5.setUniform("ModelData", this.fWFDcnffTR);
      var5.setUniform("BiomeData", this.feDBazgTAI);
      var5.setUniform("BiomeGrid", this.fpwqphEdpv.grids);
      var5.setUniform("TileHash", this.fpwqphEdpv.hash);
      var5.setUniform("LightRuns", this.fpwqphEdpv.light);
      var5.setUniform("VanillaFade", this.fTnBcWxOMw.buffer);
      var5.setUniform("TileMasks", this.ftlMVbZcZZ.buffer);
      var5.setUniform("FaceAtlas", this.fhRmlNkVzZ.colorView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST, true));
      var5.setUniform("TintMask", this.fhRmlNkVzZ.maskView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST, true));
      var5.setUniform("Sampler2", Minecraft.getInstance().gameRenderer.lightmap(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
      var5.setUniform("SeamDepth", var4, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
      return var5;
   }

   private RenderPass mjytJssVcc(CommandEncoder var1, int var2, int var3, GpuTextureView var4, GpuBuffer var5, GpuTextureView var6, boolean var7) {
      if (this.idTexture == null || this.idTexture.getWidth(0) != var2 || this.idTexture.getHeight(0) != var3) {
         this.mUCvJeKsJq();
         this.idTexture = RenderSystem.getDevice().createTexture("SGVulkanite lod ids", 12, GpuFormat.RG32_UINT, var2, var3, 1, 1);
         this.idView = RenderSystem.getDevice().createTextureView(this.idTexture);
      }

      GpuBuffer var8 = this.myACRuSjuR(0, 0);
      RenderPass var9 = var1.createRenderPass(
         RenderPassDescriptor.builder(() -> "SGVulkanite ids")
            .withColorAttachment(this.idView, var7 ? Optional.of(new Vector4f()) : Optional.empty())
            .withRenderArea(new RenderArea(0, 0, var2, var3))
            .withDepthAttachment(var4, OptionalDouble.empty())
            .build()
      );
      CZnSWhZpSJ.dumpPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.id()));
      var9.setPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.id()));
      var9.setUniform("LodIds", var8);
      var9.setIndexBuffer(this.fRraSnnAPp, IndexType.INT);
      RenderSystem.bindDefaultUniforms(var9);
      var9.setUniform("LodFrame", var5);
      var9.setUniform("ModelData", this.fWFDcnffTR);
      var9.setUniform("TileMasks", this.ftlMVbZcZZ.buffer);
      var9.setUniform("VanillaFade", this.fTnBcWxOMw.buffer);
      var9.setUniform("FaceAtlas", this.fhRmlNkVzZ.colorView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST, true));
      var9.setUniform("SeamDepth", var6, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
      return var9;
   }

   private GpuBuffer myACRuSjuR(int var1, int var2) {
      long var3 = (long)var1 << 32 | var2 & 4294967295L;
      GpuBuffer var5 = (GpuBuffer)this.fzOHcXLWyf.get(var3);
      if (var5 == null) {
         var5 = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite lod ids " + var1 + " " + var2, 136, 16L);
         MemoryStack var6 = MemoryStack.stackPush();

         try {
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(var5.slice(), Std140Builder.onStack(var6, 16).putIVec4(var1, var2, 0, 0).get());
         } catch (Throwable var10) {
            if (var6 != null) {
               try {
                  var6.close();
               } catch (Throwable var9) {
                  var10.addSuppressed(var9);
               }
            }

            throw var10;
         }

         if (var6 != null) {
            var6.close();
         }

         this.fzOHcXLWyf.put(var3, var5);
      }

      return var5;
   }

   private GpuSampler msIVaNAQHs() {
      if (this.idSampler == null) {
         this.idSampler = RenderSystem.getDevice()
            .createSampler(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.NEAREST, FilterMode.NEAREST, 1, OptionalDouble.of(0.0));
         if (this.idSampler instanceof GlSampler var1) {
            GL33C.glSamplerParameteri(var1.getId(), 10241, 9728);
         }
      }

      return this.idSampler;
   }

   private RenderPass mAjDwolhII(CommandEncoder var1, GpuTextureView var2, Optional<Vector4fc> var3) {
      int var4 = this.idTexture.getWidth(0);
      int var5 = this.idTexture.getHeight(0);
      if (this.arenaDepthTexture == null || this.arenaDepthTexture.getWidth(0) != var4 || this.arenaDepthTexture.getHeight(0) != var5) {
         this.mvcGQsrUeE();
         this.arenaDepthTexture = RenderSystem.getDevice().createTexture("SGVulkanite arena depth", 8, GpuFormat.D32_FLOAT, var4, var5, 1, 1);
         this.arenaDepthView = RenderSystem.getDevice().createTextureView(this.arenaDepthTexture);
      }

      RenderPass var6 = var1.createRenderPass(
         RenderPassDescriptor.builder(() -> "SGVulkanite shade")
            .withColorAttachment(var2, var3)
            .withRenderArea(new RenderArea(0, 0, var4, var5))
            .withDepthAttachment(this.arenaDepthView, OptionalDouble.of(1.0))
            .build()
      );
      var6.setPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.ARENA_DEPTH));
      var6.setUniform("LodId", this.idView, this.msIVaNAQHs());
      var6.draw(3, 1, 0, 0);
      return var6;
   }

   private void mvcGQsrUeE() {
      if (this.arenaDepthTexture != null) {
         GpuTexture var1 = this.arenaDepthTexture;
         GpuTextureView var2 = this.arenaDepthView;
         RenderSystem.queueFencedTask(() -> {
            var2.close();
            var1.close();
         });
         this.arenaDepthTexture = null;
         this.arenaDepthView = null;
      }
   }

   private void mUCvJeKsJq() {
      if (this.idTexture != null) {
         GpuTexture var1 = this.idTexture;
         GpuTextureView var2 = this.idView;
         RenderSystem.queueFencedTask(() -> {
            var2.close();
            var1.close();
         });
         this.idTexture = null;
         this.idView = null;
      }
   }

   private GpuSampler mcayqIIwbL() {
      Options var1 = Minecraft.getInstance().options;
      int var2 = var1.textureFiltering().get() == TextureFilteringMethod.ANISOTROPIC ? var1.maxAnisotropyValue() : 1;
      if (this.terrainSampler == null || var2 != this.fxNjHShAAc) {
         if (this.terrainSampler != null) {
            GpuSampler var3 = this.terrainSampler;
            RenderSystem.queueFencedTask(var3::close);
         }

         this.terrainSampler = RenderSystem.getDevice()
            .createSampler(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, var2, OptionalDouble.empty());
         this.fxNjHShAAc = var2;
      }

      return this.terrainSampler;
   }

   private RenderPass mHgQOWCLse(CommandEncoder var1, RenderTarget var2, GpuBuffer var3, GpuTextureView var4) {
      RenderPass var5 = var1.createRenderPass(
         () -> "SGVulkanite models", var2.getColorTextureView(), Optional.empty(), var2.getDepthTextureView(), OptionalDouble.empty()
      );
      var5.setPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.model()));
      var5.setIndexBuffer(this.fRraSnnAPp, IndexType.INT);
      Minecraft.getInstance().gameRenderer.lighting().setupFor(Entry.LEVEL);
      RenderSystem.bindDefaultUniforms(var5);
      var5.setUniform("LodFrame", var3);
      var5.setUniform("ModelData", this.fWFDcnffTR);
      var5.setUniform("ModelQuads", this.modelQuads);
      var5.setUniform("BiomeData", this.feDBazgTAI);
      var5.setUniform("BiomeGrid", this.fpwqphEdpv.grids);
      var5.setUniform("TileHash", this.fpwqphEdpv.hash);
      var5.setUniform("LightRuns", this.fpwqphEdpv.light);
      var5.setUniform("VanillaFade", this.fTnBcWxOMw.buffer);
      var5.setUniform("TileMasks", this.ftlMVbZcZZ.buffer);
      AbstractTexture var6 = Minecraft.getInstance().getTextureManager().getTexture(TextureAtlas.LOCATION_BLOCKS);
      var5.setUniform("Sampler0", var6.getTextureView(), this.mcayqIIwbL());
      var5.setUniform("Sampler2", Minecraft.getInstance().gameRenderer.lightmap(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
      var5.setUniform("SeamDepth", var4, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
      return var5;
   }

   public void takeTileResults(CRmIlzgGyD.NxYUCwJxsR var1) {
      if (this.culler != null && gpuCulling) {
         this.culler.takeResults(var1);
      }
   }

   public double @Nullable [] gpuFrame() {
      CRmIlzgGyD var1 = this.culler;
      if (var1 == null) {
         return null;
      }

      int[] var2 = var1.lastFails();
      return new double[]{
         var1.rawEarly(),
         var1.rawLate(),
         var1.rawDraw(),
         var1.lastVisible(),
         var1.lastDeferred(),
         var2[0],
         var2[1],
         var2[2],
         var2[3],
         var1.lastGroups(),
         var1.lastGroupsTested()
      };
   }

   public int arenaCount() {
      return this.fBeclddohs.size();
   }

   public boolean gpuOcclusion() {
      return this.culler != null && gpuCulling;
   }

   private void drawList(RenderPass var1, List<CvRHpTQXHG.NbQyEZYGHw> var2, @Nullable GpuBuffer var3, int[] @Nullable [] var4) {
      this.drawList(var1, var2, var3, var4, 2);
   }

   private void drawList(RenderPass var1, List<CvRHpTQXHG.NbQyEZYGHw> var2, @Nullable GpuBuffer var3, int[] @Nullable [] var4, int var5) {
      if (var3 != null && var4 != null) {
         for (int[] var26 : var4) {
            var1.setUniform("Quads", this.fBeclddohs.get(var26[0]).buffer);
            this.mvoeRnIwxI(var1, var26[0]);
            var1.drawIndexedIndirect(var3.slice(var26[1] * 20L, var26[2] * 20L), var26[2]);
         }
      } else if (this.vulkan == null && RenderSystem.getDevice().getDeviceInfo().features().multiDrawDirectSeparate() && !var2.isEmpty()) {
         int var18 = this.fBeclddohs.size();
         int[] var20 = new int[var18];

         for (CvRHpTQXHG.NbQyEZYGHw var9 : var2) {
            var20[var9.arena()]++;
         }

         int var22 = 0;

         for (int var12 : var20) {
            var22 = Math.max(var22, var12);
         }

         PointerBuffer var25 = PointerBuffer.allocateDirect(var22);
         IntBuffer var27 = MemoryUtil.memAllocInt(var22);
         IntBuffer var28 = MemoryUtil.memAllocInt(var22);

         try {
            for (int var29 = 0; var29 < var18; var29++) {
               if (var20[var29] != 0) {
                  var25.clear();
                  var27.clear();
                  var28.clear();

                  for (CvRHpTQXHG.NbQyEZYGHw var14 : var2) {
                     if (var14.arena() == var29) {
                        var25.put(0L);
                        var27.put(Math.min(var14.count() / var5, 262144) * 6);
                        var28.put(var14.offset() / var5 * 4);
                     }
                  }

                  var25.flip();
                  var27.flip();
                  var28.flip();
                  var1.setUniform("Quads", this.fBeclddohs.get(var29).buffer);
                  this.mvoeRnIwxI(var1, var29);
                  var1.multiDrawIndexed(var25, var27, var28, var20[var29]);
               }
            }
         } finally {
            MemoryUtil.memFree(var27);
            MemoryUtil.memFree(var28);
         }
      } else {
         for (CvRHpTQXHG.NbQyEZYGHw var7 : var2) {
            var1.setUniform("Quads", this.fBeclddohs.get(var7.arena()).buffer);
            this.mvoeRnIwxI(var1, var7.arena());
            var1.drawIndexed(Math.min(var7.count() / var5, 262144) * 6, 1, 0, var7.offset() / var5 * 4, 0);
         }
      }
   }

   private void mvoeRnIwxI(RenderPass var1, int var2) {
      if (this.fISMsnTUPh) {
         var1.setUniform("LodIds", this.myACRuSjuR(var2 << 21, 0));
      }
   }

   private void mtVVoYyJGj(RenderPass var1, GpuBuffer var2, boolean var3) {
      int var4 = this.culler.drawCommands();
      if (var3) {
         var1.drawIndexedIndirect(var2.slice(0L, var4 * 20L), var4);
      } else {
         for (int var5 = 0; var5 < var4; var5++) {
            var1.drawIndexedIndirect(var2.slice(var5 * 20L, 20L), 1);
         }
      }
   }

   private int[][] mdicTROvWt(ByteBuffer var1, List<CvRHpTQXHG.NbQyEZYGHw> var2, int var3) {
      int var4 = this.fBeclddohs.size();
      int[] var5 = new int[var4];

      for (CvRHpTQXHG.NbQyEZYGHw var7 : var2) {
         var5[var7.arena()]++;
      }

      int[] var16 = new int[var4];
      ArrayList var17 = new ArrayList();
      int var8 = var3;

      for (int var9 = 0; var9 < var4; var9++) {
         var16[var9] = var8;
         if (var5[var9] > 0) {
            var17.add(new int[]{var9, var8, var5[var9]});
         }

         var8 += var5[var9];
      }

      int var18 = var1.position() - var3 * 20;
      if (var18 + var8 * 20 > var1.capacity()) {
         throw new IndexOutOfBoundsException("draw commands past their buffer");
      }

      long var10 = MemoryUtil.memAddress0(var1) + var18;

      for (CvRHpTQXHG.NbQyEZYGHw var13 : var2) {
         long var14 = var10 + var16[var13.arena()]++ * 20L;
         MemoryUtil.memPutInt(var14, Math.min(var13.count() / 2, 262144) * 6);
         MemoryUtil.memPutInt(var14 + 4L, 1);
         MemoryUtil.memPutInt(var14 + 8L, 0);
         MemoryUtil.memPutInt(var14 + 12L, var13.offset() / 2 * 4);
         MemoryUtil.memPutInt(var14 + 16L, 0);
      }

      var1.position(var18 + var8 * 20);
      return var17.toArray(new int[0][]);
   }

   private GpuBuffer maYCqpQttM(int var1, int var2) {
      if (this.fUQQeXhdgU[var1] == null || this.fWYcaUWKGL[var1] < var2) {
         if (this.fUQQeXhdgU[var1] != null) {
            this.fUQQeXhdgU[var1].close();
         }

         int var3 = Math.max(1024, Integer.highestOneBit(var2) << 1);
         this.fUQQeXhdgU[var1] = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite indirect " + var1, 520, var3 * 20L);
         this.fWYcaUWKGL[var1] = var3;
      }

      return this.fUQQeXhdgU[var1];
   }

   private static float mBaHEksmMy() {
      Options var0 = Minecraft.getInstance().options;
      return var0.textureFiltering().get() == TextureFilteringMethod.ANISOTROPIC ? Math.max(1, var0.maxAnisotropyValue()) : 1.0F;
   }

   public static boolean bothSides(double var0, double var2, double var4) {
      return fSISUBpeLH && underground(var0, var2, var4) && !ffNxCPsTPu;
   }

   public static boolean underground(double var0, double var2, double var4) {
      ClientLevel var6 = Minecraft.getInstance().level;
      long var7 = var6 == null ? 0L : var6.getGameTime();
      if (var7 != fvYfOkIKit || Math.floor(var0) != fMxjrAkqrr || Math.floor(var2) != fvWVLoZIZI || Math.floor(var4) != fYihSpwGsG) {
         fvYfOkIKit = var7;
         fMxjrAkqrr = Math.floor(var0);
         fvWVLoZIZI = Math.floor(var2);
         fYihSpwGsG = Math.floor(var4);
         fypNuYlaoq = undergroundNow(var6, var0, var2, var4);
         ffNxCPsTPu = var6 != null && var6.getBlockState(BlockPos.containing(var0, var2, var4)).isSolidRender();
      }

      return fypNuYlaoq;
   }

   private static boolean undergroundNow(@Nullable ClientLevel var0, double var1, double var3, double var5) {
      if (var0 != null && var0.dimensionType().hasSkyLight()) {
         BlockPos var7 = BlockPos.containing(var1, var3, var5);
         int var8 = var0.getHeight(Types.MOTION_BLOCKING_NO_LEAVES, var7.getX(), var7.getZ());
         if (!(var3 >= var8 - 2) && var0.getBrightness(LightLayer.SKY, var7) == 0) {
            MutableBlockPos var9 = new MutableBlockPos();

            for (byte var10 = -8; var10 <= 8; var10 += 8) {
               for (byte var11 = -3; var11 <= 3; var11 += 3) {
                  for (byte var12 = -8; var12 <= 8; var12 += 8) {
                     var9.set(var7.getX() + var10, var7.getY() + var11, var7.getZ() + var12);
                     if (var0.isLoaded(var9) && var0.getBrightness(LightLayer.SKY, var9) > 0) {
                        return false;
                     }
                  }
               }
            }

            if (var0.getFluidState(var7).isEmpty()) {
               return true;
            }

            MutableBlockPos var13 = var7.mutable();

            for (int var14 = var7.getY() + 1; var14 < var8; var14++) {
               var13.setY(var14);
               BlockState var15 = var0.getBlockState(var13);
               if (var15.getFluidState().isEmpty() && var15.canOcclude()) {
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

   private static boolean mLWPjyKXnO() {
      ClientLevel var0 = Minecraft.getInstance().level;
      if (var0 != fBbZkXHAJg) {
         fBbZkXHAJg = var0;
         fmgKqdTKyt = var0 != null && CardinalLighting.NETHER.equals(var0.cardinalLighting());
      }

      return fmgKqdTKyt;
   }

   private void mZsDYBDHvZ(CommandEncoder var1, GpuBuffer var2, CvRHpTQXHG.NoNEoQlwsY var3) {
      this.mIwWVzkkXr(var1, var2, var3, false);
   }

   private void mIwWVzkkXr(CommandEncoder var1, GpuBuffer var2, CvRHpTQXHG.NoNEoQlwsY var3, boolean var4) {
      int var5 = (int)Math.floor(var3.cameraX());
      int var6 = (int)Math.floor(var3.cameraY());
      int var7 = (int)Math.floor(var3.cameraZ());
      CUbLKSIWTX.Frame var8 = CUbLKSIWTX.current;
      if (var8 != null && !var8.detached()) {
         var8 = null;
      }

      MemoryStack var9 = MemoryStack.stackPush();

      try {
         ByteBuffer var10 = Std140Builder.onStack(var9, 384)
            .putMat4f(var3.viewRotation())
            .putIVec4(var5, var6, var7, this.fpwqphEdpv.hashMask())
            .putVec4(
               (float)(var3.cameraX() - var5), (float)(var3.cameraY() - var6), (float)(var3.cameraZ() - var7), (float)(System.currentTimeMillis() >> 3 & 255L)
            )
            .putVec4(
               var3.maskOriginX(),
               var3.maskOriginZ(),
               (this.mzknpXcjii() ? 1.0F : 0.0F) + (smoothLightOn() ? 2.0F : 0.0F) + this.mxlNiQcVjL() / 16.0F,
               this.mcyApfXdGx() && !var3.shifted() ? (fusedAo ? 1.0F : 2.0F) + (vanillaAo ? 0.0F : 4.0F) : 0.0F
            )
            .putMat4f(var3.viewProjection())
            .putMat4f(CtBWPsvyVS.high(var3.viewProjection()))
            .putVec4(
               (float)(var3.cameraX() - var3.realX()),
               (float)(var3.cameraY() - var3.realY()),
               (float)(var3.cameraZ() - var3.realZ()),
               (this.fRjJktNWjp ? 2.0F : 1.0F) * (!RenderSystem.getDevice().getDeviceInfo().isZZeroToOne() && depthRemap ? -1.0F : 1.0F)
            )
            .putVec4(
               mBaHEksmMy(),
               var4 ? 1.0F : 0.0F,
               (fnsUuLMgQR ? 1.0F : 0.0F) + (STRIP_TINT ? 2.0F : 0.0F),
               (fvYIGpMQxG ? 1.0F : 0.0F)
                  + (fASQRALnuz ? 4.0F : 0.0F)
                  + (mLWPjyKXnO() ? 8.0F : 0.0F)
                  + (fSISUBpeLH && underground(var3.realX(), var3.realY(), var3.realZ()) ? 16.0F : 0.0F)
                  + (bothSides(var3.realX(), var3.realY(), var3.realZ()) ? 32.0F : 0.0F)
            )
            .putVec4(
               CyirrmtdLu.mDETAOOocU(),
               CyirrmtdLu.mhNfTqseDV(),
               CyirrmtdLu.mjHpczyPia(var8 != null ? var3.realY() : var3.cameraY()),
               var8 != null ? 1.0F : 0.0F
            )
            .putVec4(
               (cullModels ? 1.0F : 0.0F) + (cullModels && cullModelPixels ? 2.0F : 0.0F) + (bakedModelLight ? 4.0F : 0.0F),
               modelSmoothPixels,
               Minecraft.getInstance().gameRenderer.mainRenderTarget().width,
               Minecraft.getInstance().gameRenderer.mainRenderTarget().height
            )
            .putVec4(
               drawGeometry ? modelFarPixels : 0.0F,
               blockPixelsAtOne,
               waterTest + 256 * Math.round(Math.max(0.0F, innerLeafPixels) * 4.0F),
               drawGeometry ? 1.0F : 0.0F
            )
            .putMat4f(var8 != null ? var8.viewProjection() : var3.viewProjection())
            .get();
         var1.writeToBuffer(var2.slice(), var10);
      } catch (Throwable var13) {
         if (var9 != null) {
            try {
               var9.close();
            } catch (Throwable var12) {
               var13.addSuppressed(var12);
            }
         }

         throw var13;
      }

      if (var9 != null) {
         var9.close();
      }
   }

   public long usedBytes() {
      long var1 = 0L;

      for (CqmozOFnhh var4 : this.fBeclddohs) {
         var1 += var4.used() * 8L;
      }

      return var1;
   }

   public boolean nearlyFull() {
      return this.usedBytes() > 0.9 * this.fsNvzEqkUf * 4194304.0 * 8.0;
   }

   public long allocatedBytes() {
      return this.fBeclddohs.size() * 4194304L * 8L;
   }

   @Override
   public void close() {
      this.fIvosMOyEx.clear();
      this.fvOwZKoZtM.close();
      if (this.fupINDgiRV != null) {
         MemoryUtil.memFree(this.fupINDgiRV);
         this.fupINDgiRV = null;
      }

      if (this.staging != null) {
         for (CVoUnjoBDF.NytyOAgrwB var4 : this.staging) {
            if (var4 != null) {
               var4.free(this.vulkan);
            }
         }

         this.fiMbbwKLBa.forEach(var1 -> var1.free(this.vulkan));
      }

      if (this.culler != null) {
         this.culler.close();
         this.culler = null;
      }

      for (CqmozOFnhh var10 : this.fBeclddohs) {
         var10.close();
      }

      this.fBeclddohs.clear();
      if (this.spare != null) {
         CompletableFuture var7 = this.spare;
         this.spare = null;

         try {
            ((GpuBuffer)var7.join()).close();
         } catch (CompletionException var5) {
         }
      }

      if (this.pack != null) {
         this.pack.close();
         this.pack = null;
      }

      if (this.averageView != null) {
         this.averageView.close();
         this.averageView = null;
      }

      if (this.vanillaMask != null) {
         MemoryUtil.memFree(this.vanillaMask);
         this.vanillaMask = null;
      }

      if (this.fTEVeKnwLu) {
         this.fhRmlNkVzZ.close();
      }

      this.seam.close();
      this.frOuZHaoEQ.close();
      this.fKTHLfGtGy.close();
      this.fHTZDxmsDh.close();
      this.mUCvJeKsJq();
      this.mvcGQsrUeE();
      ObjectIterator var8 = this.fzOHcXLWyf.values().iterator();

      while (var8.hasNext()) {
         GpuBuffer var11 = (GpuBuffer)var8.next();
         var11.close();
      }

      this.fzOHcXLWyf.clear();
      if (this.idSampler != null) {
         this.idSampler.close();
      }

      this.fWFDcnffTR.close();
      if (this.modelQuads != null) {
         this.modelQuads.close();
      }

      if (this.beamBuffer != null) {
         this.beamBuffer.close();
      }

      this.fRraSnnAPp.close();
      this.feDBazgTAI.close();
      this.fpwqphEdpv.close();
      this.ftlMVbZcZZ.close();
      this.fTnBcWxOMw.close();

      for (int var9 = 0; var9 < 3; var9++) {
         this.fDSeDTceHS[var9].close();
         this.fHsHvzyMfp[var9].close();
         if (this.fcyVyecEjZ[var9] != null) {
            this.fcyVyecEjZ[var9].close();
            this.fcyVyecEjZ[var9] = null;
         }

         if (this.fUGgHWrItN[var9] != null) {
            this.fUGgHWrItN[var9].close();
            this.fUGgHWrItN[var9] = null;
            this.fWwjQXgsra[var9] = Long.MIN_VALUE;
         }

         if (this.fUQQeXhdgU[var9] != null) {
            this.fUQQeXhdgU[var9].close();
         }
      }
   }

   static {
      int var0 = 0;

      for (int var1 = 0; var1 < 8; var1++) {
         int var2 = (128 >> var1) + 2;
         var0 += var2 * var2;
      }

      PYRAMID_BYTES = var0;
      modelRepeat = 1;
      waterTest = Integer.getInteger("sgvulkanite.watertest", 0);
      modelSmoothPixels = Integer.getInteger("sgvulkanite.modelsmoothpx", 4);
      bakedModelLight = true;
      cullModelPixels = !"false".equals(System.getProperty("sgvulkanite.cullmodelpixels"));
      cullModels = !"false".equals(System.getProperty("sgvulkanite.cullmodels"));
      drawGeometry = !"false".equals(System.getProperty("sgvulkanite.drawgeometry"));
      modelFarPixels = Float.parseFloat(System.getProperty("sgvulkanite.modelfarpx", "6"));
      innerLeafPixels = Float.parseFloat(System.getProperty("sgvulkanite.innerleafpx", "3"));
      SHADE_PASSES = Boolean.getBoolean("sgvulkanite.shadepasses");
      ARENA_DEPTH = !"false".equals(System.getProperty("sgvulkanite.arenadepth"));
      fUuZwmbqnI = var0x -> {
         Thread var1x = new Thread(var0x, "SGVulkanite spare arena");
         var1x.setDaemon(true);
         var1x.start();
      };
      fTTnRVJMHT = !"false".equals(System.getProperty("sgvulkanite.gluploads"));
      fRiUdsSpVE = Boolean.getBoolean("sgvulkanite.checkdraws");
      SYNC_NANOS = new long[5];
      waterRefs = !"false".equals(System.getProperty("sgvulkanite.waterrefs"));
      waterCull = System.getProperty("sgvulkanite.watercull") != null ? Boolean.getBoolean("sgvulkanite.watercull") : Util.getPlatform() != OS.OSX;
      waterCullTest = Integer.getInteger("sgvulkanite.watercultest", 0);
      WATER_REF_NANOS = new long[3];
      fVgcQFKsED = Boolean.getBoolean("sgvulkanite.vitrailhiz");
      packModelsOn = !"false".equals(System.getProperty("sgvulkanite.packmodels"));
      fSISUBpeLH = !"false".equals(System.getProperty("sgvulkanite.undergroundedges"));
      fMxjrAkqrr = Double.NaN;
      fvYfOkIKit = Long.MIN_VALUE;
   }

   private static final class NLMmDsagXu {
      private final String frNNtadBYR;
      private final boolean depth;
      private @Nullable GpuTexture texture;
      private @Nullable GpuTextureView view;

      NLMmDsagXu(String var1, boolean var2) {
         this.frNNtadBYR = var1;
         this.depth = var2;
      }

      GpuTextureView mSypHhMluc(CommandEncoder var1, RenderTarget var2) {
         GpuTexture var3 = this.depth ? var2.getDepthTexture() : var2.getColorTexture();
         if (this.texture == null
            || this.texture.getWidth(0) != var2.width
            || this.texture.getHeight(0) != var2.height
            || this.texture.getFormat() != var3.getFormat()) {
            this.close();
            this.texture = RenderSystem.getDevice().createTexture(this.frNNtadBYR, 5 | (this.depth ? 8 : 0), var3.getFormat(), var2.width, var2.height, 1, 1);
            this.view = RenderSystem.getDevice().createTextureView(this.texture);
         }

         var1.copyTextureToTexture(var3, this.texture, 0, 0, 0, 0, 0, var2.width, var2.height);
         return this.view;
      }

      void close() {
         if (this.view != null) {
            this.view.close();
            this.texture.close();
            this.view = null;
            this.texture = null;
         }
      }
   }

   public record NbQyEZYGHw(
      int arena,
      int offset,
      int count,
      @Nullable Object owner,
      int ox,
      int oz,
      int width,
      int minY,
      int maxY,
      int boxes,
      int face,
      int @Nullable [] cpuBoxes,
      int packY,
      int solid
   ) {
      public NbQyEZYGHw(int var1, int var2, int var3) {
         this(var1, var2, var3, null, 0, 0, 0, 0, 0, -1, -1, null, 0, 0);
      }

      public NbQyEZYGHw(
         int var1,
         int var2,
         int var3,
         @Nullable Object var4,
         int var5,
         int var6,
         int var7,
         int var8,
         int var9,
         int var10,
         int var11,
         int @Nullable [] var12,
         int var13
      ) {
         this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, 0);
      }

      public CvRHpTQXHG.NbQyEZYGHw part(int var1, int var2) {
         return new CvRHpTQXHG.NbQyEZYGHw(
            this.arena,
            this.offset + var1,
            var2,
            this.owner,
            this.ox,
            this.oz,
            this.width,
            this.minY,
            this.maxY,
            -1,
            this.face,
            null,
            this.packY,
            Math.max(0, Math.min(var2, this.solid - var1))
         );
      }

      @Override
      public int hashCode() {
         int var1 = this.arena * -1640531535 + this.offset;
         var1 = var1 * -2048144789 + this.count;
         var1 = var1 * -2048144789 + this.ox;
         var1 = var1 * -2048144789 + this.oz;
         var1 = var1 * -2048144789 + (this.width ^ this.face << 24 ^ this.boxes << 8);
         var1 = var1 * -2048144789 + (this.minY ^ this.maxY << 16);
         return var1 * -2048144789 + this.packY;
      }
   }

   public record NoNEoQlwsY(
      Matrix4fc viewRotation,
      Matrix4fc viewProjection,
      double cameraX,
      double cameraY,
      double cameraZ,
      int maskOriginX,
      int maskOriginZ,
      boolean shifted,
      double realX,
      double realY,
      double realZ
   ) {
      public NoNEoQlwsY(Matrix4fc var1, Matrix4fc var2, double var3, double var5, double var7, int var9, int var10) {
         this(var1, var2, var3, var5, var7, var9, var10, false, var3, var5, var7);
      }
   }

   private static final class NsTtjHBJtY {
      private @Nullable GpuTexture depthTexture;
      private @Nullable GpuTextureView depthView;
      private @Nullable GpuTexture dummy;
      private @Nullable GpuTextureView dummyView;
      private @Nullable GpuTexture colorTexture;
      private @Nullable GpuTextureView colorView;

      GpuTextureView depth(CommandEncoder var1, RenderTarget var2, int var3, int var4) {
         if (this.depthTexture == null || this.depthTexture.getWidth(0) != var3 || this.depthTexture.getHeight(0) != var4) {
            this.mFyVTTHQjU();
            this.depthTexture = RenderSystem.getDevice().createTexture("SGVulkanite half depth", 12, GpuFormat.D32_FLOAT, var3, var4, 1, 1);
            this.depthView = RenderSystem.getDevice().createTextureView(this.depthTexture);
            this.dummy = RenderSystem.getDevice().createTexture("SGVulkanite half depth color", 8, GpuFormat.R8_UNORM, var3, var4, 1, 1);
            this.dummyView = RenderSystem.getDevice().createTextureView(this.dummy);
         }

         RenderPass var5 = var1.createRenderPass(
            RenderPassDescriptor.builder(() -> "SGVulkanite half depth")
               .withColorAttachment(this.dummyView)
               .withRenderArea(new RenderArea(0, 0, var3, var4))
               .withDepthAttachment(this.depthView, OptionalDouble.empty())
               .build()
         );

         try {
            var5.setPipeline(RenderSystem.getCompiledPipeline(CAcFbatBWt.HALF_DEPTH));
            var5.setUniform("VanillaDepth", var2.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var5.draw(3, 1, 0, 0);
         } catch (Throwable var9) {
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var8) {
                  var9.addSuppressed(var8);
               }
            }

            throw var9;
         }

         if (var5 != null) {
            var5.close();
         }

         return this.depthView;
      }

      GpuTextureView mZbLwbckvb(CommandEncoder var1, RenderTarget var2, int var3, int var4) {
         GpuFormat var5 = var2.getColorTexture().getFormat();
         if (this.colorTexture == null
            || this.colorTexture.getWidth(0) != var3
            || this.colorTexture.getHeight(0) != var4
            || this.colorTexture.getFormat() != var5) {
            this.mPREaKoenu();
            this.colorTexture = RenderSystem.getDevice().createTexture("SGVulkanite half color", 12, var5, var3, var4, 1, 1);
            this.colorView = RenderSystem.getDevice().createTextureView(this.colorTexture);
         }

         return this.colorView;
      }

      private void mFyVTTHQjU() {
         if (this.depthTexture != null) {
            GpuTexture var1 = this.depthTexture;
            GpuTextureView var2 = this.depthView;
            GpuTexture var3 = this.dummy;
            GpuTextureView var4 = this.dummyView;
            RenderSystem.queueFencedTask(() -> {
               var2.close();
               var1.close();
               var4.close();
               var3.close();
            });
            this.depthTexture = null;
         }
      }

      private void mPREaKoenu() {
         if (this.colorTexture != null) {
            GpuTexture var1 = this.colorTexture;
            GpuTextureView var2 = this.colorView;
            RenderSystem.queueFencedTask(() -> {
               var2.close();
               var1.close();
            });
            this.colorTexture = null;
         }
      }

      void close() {
         this.mFyVTTHQjU();
         this.mPREaKoenu();
      }
   }
}
