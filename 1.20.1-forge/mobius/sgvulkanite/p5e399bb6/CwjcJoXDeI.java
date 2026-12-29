package mobius.sgvulkanite.p5e399bb6;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.vertex.VertexFormat.IndexType;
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
import java.util.OptionalDouble;
import java.util.OptionalInt;
import mobius.seedgen.core.J17;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.blaze.CFIeSHNwFF;
import mobius.sgvulkanite.blaze.CJcTLeSQUp;
import mobius.sgvulkanite.blaze.CKcoPstMrd;
import mobius.sgvulkanite.blaze.CPgGREahnH;
import mobius.sgvulkanite.blaze.CPvxafAVlw;
import mobius.sgvulkanite.blaze.CQcDjRsAXb;
import mobius.sgvulkanite.blaze.CTUXqFoPcK;
import mobius.sgvulkanite.blaze.CgZkprwoND;
import mobius.sgvulkanite.blaze.CjuoFkJrwm;
import mobius.sgvulkanite.blaze.CmVZzDmnyo;
import mobius.sgvulkanite.blaze.CpcybJLCGT;
import mobius.sgvulkanite.blaze.CpszlbJAZS;
import mobius.sgvulkanite.blaze.CrllykCymp;
import mobius.sgvulkanite.blaze.CtCLYdDNsl;
import mobius.sgvulkanite.blaze.CuGDolpDOx;
import mobius.sgvulkanite.blaze.CxHGaixtWg;
import mobius.sgvulkanite.compat.ShaderPacks;
import mobius.sgvulkanite.compat.vulkanmod.VulkanMod;
import mobius.sgvulkanite.p22eee3a4.CDkoAWiPea;
import mobius.sgvulkanite.p22eee3a4.CtsZTmlPsa;
import mobius.sgvulkanite.p60b7ed69.ChUJOBkqqg;
import mobius.sgvulkanite.p60b7ed69.CrLDurdjfO;
import mobius.sgvulkanite.p75891403.CgvIbJLwji;
import mobius.sgvulkanite.p75891403.ChIiMGZwtV;
import mobius.sgvulkanite.p75891403.CjIcsCzKLa;
import mobius.sgvulkanite.pe5bbb577.Cikeqxiaas;
import mobius.sgvulkanite.pe5bbb577.CsKnTvPfUv;
import mobius.sgvulkanite.pe5bbb577.CutaKGufcl;
import net.minecraft.Util;
import net.minecraft.Util.OS;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL11C;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL15C;
import org.lwjgl.opengl.GL30C;
import org.lwjgl.opengl.GL32C;
import org.lwjgl.opengl.GL40C;
import org.lwjgl.opengl.GL43C;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class CwjcJoXDeI implements AutoCloseable {
   public static final Object GHOST = new Object();
   static final boolean STRIP_TINT = Boolean.getBoolean("sgvulkanite.striptint");
   private static final boolean ftohNsBUYQ = Boolean.getBoolean("sgvulkanite.ghosttint");
   private static final boolean fwasJyhpTR = Boolean.getBoolean("sgvulkanite.lodtint");
   private static final boolean fcTJzEQljU = Boolean.getBoolean("sgvulkanite.waterroles");
   private static final boolean ftIrtmDCCF = !"false".equals(System.getProperty("sgvulkanite.animate"));
   private @Nullable List<CwjcJoXDeI.NdIKjEVLJO> splitFrom;
   private long fGWErfFxfa = Long.MIN_VALUE;
   private List<CwjcJoXDeI.NdIKjEVLJO> fCxZjItMMt = List.of();
   private List<CwjcJoXDeI.NdIKjEVLJO> fEmptuCWwm = List.of();
   public static volatile boolean gpuCulling = true;
   public static volatile boolean drawWater = true;
   public static volatile boolean drawBeams = true;
   public static volatile boolean ambientOcclusion = true;
   public static volatile boolean halfPlain;
   public static volatile boolean vanillaAo = true;
   public static volatile boolean visibilityBuffer = !"false".equals(System.getProperty("sgvulkanite.visbuffer"));
   private static final boolean ffDlpGLbYg = !"false".equals(System.getProperty("sgvulkanite.visarenas"));
   private static final int fgnmpJdliI = 21;
   public static volatile boolean edgeSmoothing = true;
   public static volatile boolean drawSolid = true;
   public static volatile boolean biomeBlend = true;
   public static volatile boolean smoothLight = !"false".equals(System.getProperty("sgvulkanite.smoothlight"));
   public static volatile boolean reuseStill = true;
   public static volatile boolean fusedAo = true;
   public static volatile boolean cpuCulling = true;
   private final CsBIkQdJxQ fJjZZekqVX = new CsBIkQdJxQ();
   public static volatile int translucentLayers = 3;
   private @Nullable CbrEznNgjJ culler;
   private boolean fbNvzkRkAX;
   public static volatile boolean solidPass = !"false".equals(System.getProperty("sgvulkanite.solidpass"));
   public static volatile int lastSolid;
   public static volatile long lastSolidQuads;
   public static volatile long lastCutQuads;
   public static final int MASK_SIZE = 128;
   private static final int fHkralFLMi = Integer.getInteger("sgvulkanite.arenaunits", 4194304);
   private static final int fHuQEcfcZS = 384;
   private static final int fEtecaTZsG = 3;
   private static final int fLwaRmosqa = 20;
   private static final int fuUQahhuWJ = 262144;
   private static final int fuFXWIZQDw = 1024;
   private final int fqdfZAeLmR;
   private final List<CdAWwewLEK> fTOXPUAuiC = new ArrayList<>();
   private FaceAtlas fEkSemqPxp = new FaceAtlas();
   private boolean fjkaGxZcoc = true;
   private final long[] fGlHYkcfvK = new long[1];
   private final CmVZzDmnyo fKvFlqkrGN;
   private final CmVZzDmnyo fSMjoUKCdh;
   private final CwBcdobIGz seam = new CwBcdobIGz();
   private final CmVZzDmnyo fOlCcSizaB;
   private final CCZPLhmaEF femHJCpfEe;
   private final TileMasks fpoGkCQieX = new TileMasks();
   private final VanillaFade fYCwObTMtr = new VanillaFade();
   private @Nullable CtsZTmlPsa models;
   private @Nullable CQxgxyxvrU pack;
   private @Nullable ByteBuffer vanillaMask;
   private int fUcAPNkozQ;
   private int fEFOrWOAtJ;
   private long fMTUFgNODk;
   public static final int PYRAMID_LEVELS = 8;
   public static final int PYRAMID_BYTES;
   private boolean fOPvFBEhRT;
   private final CmVZzDmnyo[] fPEVUSsGBl = new CmVZzDmnyo[3];
   private final CmVZzDmnyo[] fvrvKsiGrR = new CmVZzDmnyo[3];
   private final CmVZzDmnyo[] ftwhBiojaH = new CmVZzDmnyo[3];
   private final List<long[]> fiZdIPyMwt = new ArrayList<>();
   private int fNzNeapAjv;
   private @Nullable CmVZzDmnyo modelQuads;
   private @Nullable CmVZzDmnyo beamBuffer;
   private int fBHxZwylkY;
   private int fVgTeKyAJY;
   private int fhctRDxwGA;
   private int fCFqDgWqhH;
   private List<CwjcJoXDeI.NdIKjEVLJO> fXiMyIIudy = List.of();
   public static volatile int modelRepeat;
   public static volatile boolean timeModelPass;
   public static volatile boolean timeWaterPass;
   public static long waterPassNanos;
   public static int waterPassFrames;
   public static volatile int waterTest;
   public static long waterQuads;
   public static long waterDraws;
   public static long waterSamples;
   private int fQLhXNJYNk;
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
   private long fCqhrWzFVj;
   private final boolean fqhNevmxcZ;
   private final int fcrouKyDXo;
   private boolean fvFwjQBUkB = true;
   private boolean fkNiruPzAV = true;
   private final CwjcJoXDeI.NQanTQEZjV fRtlAnXaWU = new CwjcJoXDeI.NQanTQEZjV("SGVulkanite ao color");
   private final CwjcJoXDeI.NQanTQEZjV fEmvDuUKHA = new CwjcJoXDeI.NQanTQEZjV("SGVulkanite edge color");
   private static final float fnabeMIMMC = 4.0F;
   private static final float fBdoTYqZnx = 4.0F;
   private static final float fOwOJlgVwM = 6.0F;
   private float quality = 1.0F;
   private boolean fTxveKCAMh;
   private boolean fdJdGKThEd;
   private @Nullable CpcybJLCGT halfColor;
   private @Nullable CxHGaixtWg halfColorView;
   private @Nullable CpcybJLCGT halfDepth;
   private @Nullable CxHGaixtWg halfDepthView;
   static final boolean SHADE_PASSES;
   static final boolean ARENA_DEPTH;
   public double lastArenaMillis;
   public double lastStagingMillis;
   private static final boolean fjIPxMMMhY;
   private final List<long[]> fNxMSBfpvF = new ArrayList<>();
   private final List<long[]> fPVcTwslas = new ArrayList<>();
   public static long staleDraws;
   public static final long[] SYNC_NANOS;
   private boolean fzwKRkYadY;
   public static volatile boolean packModelsOn;
   private @Nullable Runnable lateWater;
   public static volatile float depthScale;
   private static final float fHGfTQseEc;
   private static volatile float fkmNHJWBQP;
   private static final boolean fDJFGooLyX;
   private static final float fuXIJBCcgc = 0.05F;
   private static final int fZysSgRMWh = 8;
   private static final int fifgnAdult = 30;
   private static final int fbhxfqpedz = 120;
   private @Nullable CmVZzDmnyo culledBuffer;
   private int fWQRKBJlJU;
   private int fMRYqdKLPB;
   public static final String DEPTH_LABEL = "SGVulkanite depth";
   private static @Nullable CpcybJLCGT depth;
   private static @Nullable CxHGaixtWg depthView;
   private static @Nullable CpcybJLCGT stencilDepth;
   private static @Nullable CxHGaixtWg stencilDepthView;
   private static @Nullable CpcybJLCGT stencilMask;
   private static @Nullable CxHGaixtWg stencilMaskView;
   private final Matrix4f fotWLQSOPB = new Matrix4f();
   public static int stillFrames;
   private long fMoNkYiZlE = Long.MIN_VALUE;
   private final Matrix4f fozbZpNDJT = new Matrix4f();
   private double fFQzHdcuJT;
   private double fURfftOfKK;
   private double fhgqrriXuf;
   private int fEJLnWeIvA;
   private int fKGeRuWOLX;
   private boolean fMYcxXjBoO;
   private @Nullable CpcybJLCGT idTexture;
   private @Nullable CxHGaixtWg idView;
   private int fgaPDxHYWU;
   private boolean fdHiwAauRZ;
   private final Long2ObjectMap<CmVZzDmnyo> fyHTNVNFzL = new Long2ObjectOpenHashMap();
   private @Nullable CpcybJLCGT arenaDepthTexture;
   private @Nullable CxHGaixtWg arenaDepthView;
   private int fnlyRtJpJm = -1;
   private int fyGGTVgEnI;
   private int fnZcsxSRna;
   private boolean fNEXqTwzfO;
   private @Nullable CmVZzDmnyo lightingUbo;
   public static long waterIssued;
   public static volatile boolean waterRefs;
   private static final int foedeyLnKG = 16;
   public static volatile boolean waterCull;
   public static volatile int waterCullTest;
   public static long waterCullRuns;
   public static long waterCullFrames;
   private int[][] fRcCjiNvWp = new int[0][];
   private int fVkddDzJnb;
   private int fFkTqIBtgG;
   private int fsakgGuGwZ;
   private long fobYtrEuRN = Long.MIN_VALUE;
   private @Nullable CmVZzDmnyo waterCulledOut;
   private final CmVZzDmnyo[] fAznIldfEe = new CmVZzDmnyo[3];
   private final int[] ftJKsXhkqd = new int[3];
   private final long[] fITTeVdHdv = new long[3];
   private long fjBMfiiOlX = Long.MIN_VALUE;
   private int @Nullable [] builtWaterRefs;
   private int fAZkrItxxX;
   private int[][][] fDVYONuJUC = new int[2][][];
   public static final long[] WATER_REF_NANOS;
   private static final int fMrMZSIfPU = 65536;
   private static final int fJTivREsha = 16384;
   private static final int flRAmxHyjv = 64;
   private static final boolean fcMmOnzqNx;
   public static final int BOTH_SIDES_REACH = 512;
   private static double fvlzqaTMde;
   private static double fwBpmOnovz;
   private static double ftpaJlQAGt;
   private static long foUbxMjrsB;
   private static boolean fLacKFjOca;
   private static boolean fSuMvufnAx;
   private static ClientLevel fehfMcNQml;
   private static boolean fBupGiyxIq;

   private static boolean msXgQMcVZn(List<CwjcJoXDeI.NdIKjEVLJO> var0) {
      for (CwjcJoXDeI.NdIKjEVLJO var2 : var0) {
         if (var2.owner() == GHOST) {
            return true;
         }
      }

      return false;
   }

   private static List<CwjcJoXDeI.NdIKjEVLJO> mqBdPHrmEm(List<CwjcJoXDeI.NdIKjEVLJO> var0, boolean var1) {
      ArrayList var2 = new ArrayList();

      for (CwjcJoXDeI.NdIKjEVLJO var4 : var0) {
         if (var4.owner() == GHOST == var1) {
            var2.add(var4);
         }
      }

      return var2;
   }

   static boolean smoothLightOn() {
      return smoothLight && (Boolean)Minecraft.m_91087_().f_91066_.m_232070_().m_231551_();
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
            this.mttEPBZnhM()
         )
         : null;
   }

   public int[] waterKept() {
      return this.culler == null ? new int[]{0, 0} : this.culler.lastWater();
   }

   private String mttEPBZnhM() {
      int[] var1 = this.culler.lastWater();
      return var1[1] != 0 && waterCull ? String.format(Locale.ROOT, ", water %,d of %,d", var1[0], var1[1]) : "";
   }

   public int visibleQuads() {
      if (this.culler == null) {
         return this.mRTkFikLZI() ? (int)this.fJjZZekqVX.fqoUKjgheK : -1;
      } else {
         return gpuCulling ? this.culler.lastVisible() : -1;
      }
   }

   private boolean mRTkFikLZI() {
      return this.culler == null && cpuCulling && !this.fqhNevmxcZ;
   }

   public boolean cutsKnown() {
      return this.models != null;
   }

   public boolean cuts(int var1, int var2, boolean var3) {
      CtsZTmlPsa var4 = this.models;
      return var4 == null || var4.cuts(var1, var2, var3);
   }

   private void mcgFusyEtM(List<CwjcJoXDeI.NdIKjEVLJO> var1, CwjcJoXDeI.NjOkJYZJlv var2, List<CwjcJoXDeI.NdIKjEVLJO> var3, List<CwjcJoXDeI.NdIKjEVLJO> var4) {
      VanillaFade var5 = this.fYCwObTMtr;
      int var6 = (var2.maskOriginX() + var5.minX) * 16 - 1;
      int var7 = (var2.maskOriginX() + var5.maxX + 1) * 16 + 1;
      int var8 = (var2.maskOriginZ() + var5.minZ) * 16 - 1;
      int var9 = (var2.maskOriginZ() + var5.maxZ + 1) * 16 + 1;
      boolean var10 = var5.minX <= var5.maxX;

      for (CwjcJoXDeI.NdIKjEVLJO var12 : var1) {
         int var13 = var12.solid();
         if (var13 > 0
            && (
               var12.owner() == null
                  || var12.owner() == GHOST
                  || this.mbhepEUYmS(var12)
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

   private boolean mbhepEUYmS(CwjcJoXDeI.NdIKjEVLJO var1) {
      return var1.owner() instanceof CutaKGufcl.NyOqxbCnZN var2 && this.fpoGkCQieX.has(var2.tileKey());
   }

   public boolean wantsCpuBoxes() {
      return this.culler == null && !this.fqhNevmxcZ;
   }

   public void shareAtlas(CwjcJoXDeI var1) {
      if (this.fjkaGxZcoc) {
         FaceAtlas var2 = this.fEkSemqPxp;
         CPvxafAVlw.mMzjYIHQUY(var2::close);
      }

      this.fEkSemqPxp = var1.fEkSemqPxp;
      this.fjkaGxZcoc = false;
   }

   public CmVZzDmnyo vanillaFadeBuffer() {
      return this.fYCwObTMtr.buffer;
   }

   public void setVanillaFade(ByteBuffer var1, long var2) {
      this.fYCwObTMtr.set(var1, var2);
   }

   public void setVanillaMask(ByteBuffer var1, int var2, int var3, long var4) {
      if (var4 != this.fMTUFgNODk || this.vanillaMask == null) {
         if (this.vanillaMask == null) {
            this.vanillaMask = MemoryUtil.memCalloc(PYRAMID_BYTES);
         }

         buildPyramid(var1, var2, var3, this.vanillaMask);
      }

      this.fUcAPNkozQ = var2;
      this.fEFOrWOAtJ = var3;
      this.fMTUFgNODk = var4;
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
      return CCZPLhmaEF.shiftSteps;
   }

   public void setTileMasks(Long2IntMap var1, Long2IntMap var2) {
      this.fpoGkCQieX.set(var1, var2);
   }

   static float innerLeavesPacked() {
      return 256 * Math.round(Math.max(0.0F, innerLeafPixels) * 4.0F);
   }

   public void modelDraws(List<CwjcJoXDeI.NdIKjEVLJO> var1) {
      this.fXiMyIIudy = var1;
   }

   public CwjcJoXDeI(int var1, int var2, int var3) {
      Arrays.fill(this.fITTeVdHdv, Long.MIN_VALUE);
      CuGDolpDOx var4 = CPvxafAVlw.mMAxWgrHKK();
      this.fqdfZAeLmR = Math.max(1, var1 / (int)(fHkralFLMi * 8L >> 20));
      this.femHJCpfEe = new CCZPLhmaEF(J17.clamp(var1 * 16L, 16384, 131072), CCZPLhmaEF.lightUnits(var1));
      this.culler = VulkanMod.ON ? null : CgvIbJLwji.tryCreate();
      this.fbNvzkRkAX = true;
      this.fqhNevmxcZ = this.culler != null && var3 - var2 < 2048;
      this.fcrouKyDXo = var2;
      ByteBuffer var5 = MemoryUtil.memAlloc(6291456);

      try {
         for (int var6 = 0; var6 < 262144; var6++) {
            int var7 = var6 * 4;
            var5.putInt(var7).putInt(var7 + 1).putInt(var7 + 2).putInt(var7 + 2).putInt(var7 + 3).putInt(var7);
         }

         var5.flip();
         this.fSMjoUKCdh = var4.createBuffer(() -> "SGVulkanite quad indices", 64, var5);
      } finally {
         MemoryUtil.memFree(var5);
      }

      this.fKvFlqkrGN = var4.createBuffer(() -> "SGVulkanite models", 264, 786432L);
      this.fOlCcSizaB = var4.createBuffer(() -> "SGVulkanite biomes", 264, 12288L);

      for (int var11 = 0; var11 < 3; var11++) {
         int var12 = var11;
         this.fPEVUSsGBl[var11] = var4.createBuffer(() -> "SGVulkanite frame " + var12, 136, 384L);
         this.fvrvKsiGrR[var11] = var4.createBuffer(() -> "SGVulkanite ghost frame " + var12, 136, 384L);
         this.ftwhBiojaH[var11] = var4.createBuffer(() -> "SGVulkanite projection " + var12, 136, 64L);
      }
   }

   private boolean mIQvJhBYMj() {
      return ambientOcclusion && this.fvFwjQBUkB && drawSolid && this.quality < 4.0F;
   }

   public void setQuality(float var1) {
      this.quality = var1;
   }

   private boolean mTmecqbWar() {
      return biomeBlend && this.quality < 6.0F && (Integer)Minecraft.m_91087_().f_91066_.m_232121_().m_231551_() > 0;
   }

   private int mWOdzYLxwX() {
      return Math.min(this.quality >= 4.0F ? 2 : 7, (Integer)Minecraft.m_91087_().f_91066_.m_232121_().m_231551_());
   }

   public void setAmbientOcclusion(boolean var1) {
      this.fvFwjQBUkB = var1;
   }

   public void setEdgeSmoothing(boolean var1) {
      this.fkNiruPzAV = var1;
   }

   public void setHalfSize(boolean var1) {
      this.fTxveKCAMh = var1;
   }

   public boolean drawsHalfSize() {
      return this.fdJdGKThEd;
   }

   private void mblTBwPwnk(int var1, int var2) {
      if (this.halfColor == null || this.halfColor.getWidth(0) != var1 || this.halfColor.getHeight(0) != var2) {
         this.mUCXMeKKyB();
         CuGDolpDOx var3 = CPvxafAVlw.mMAxWgrHKK();
         this.halfColor = var3.createTexture("SGVulkanite half color", 14, CTUXqFoPcK.RGBA8, var1, var2, 1, 1);
         this.halfColorView = var3.createTextureView(this.halfColor);
         this.halfDepth = var3.createTexture("SGVulkanite half depth", 12, CTUXqFoPcK.DEPTH32, var1, var2, 1, 1);
         this.halfDepthView = var3.createTextureView(this.halfDepth);
      }
   }

   private void mUCXMeKKyB() {
      if (this.halfColor != null) {
         CpcybJLCGT var1 = this.halfColor;
         CxHGaixtWg var2 = this.halfColorView;
         CpcybJLCGT var3 = this.halfDepth;
         CxHGaixtWg var4 = this.halfDepthView;
         CPvxafAVlw.mMzjYIHQUY(() -> {
            var2.close();
            var1.close();
            var4.close();
            var3.close();
         });
         this.halfColor = null;
         this.halfDepth = null;
      }
   }

   public boolean packedOpaque() {
      return this.fqhNevmxcZ;
   }

   public int opaqueUnits() {
      return this.fqhNevmxcZ ? 1 : 2;
   }

   public int worldMinY() {
      return this.fcrouKyDXo;
   }

   public int quadsIn(CwjcJoXDeI.NdIKjEVLJO var1, boolean var2) {
      return var2 && this.fqhNevmxcZ ? var1.count() : var1.count() / 2;
   }

   public CwjcJoXDeI.@Nullable NdIKjEVLJO upload(int[] var1) {
      return this.upload(var1, 2);
   }

   public CwjcJoXDeI.@Nullable NdIKjEVLJO upload(int[] var1, int var2) {
      int var3 = var1.length / 2;
      if (var3 == 0) {
         return null;
      }

      int var4 = -1;
      int var5 = -1;

      for (int var6 = 0; var6 < this.fTOXPUAuiC.size() && var5 < 0; var6++) {
         CdAWwewLEK var7 = this.fTOXPUAuiC.get(var6);
         if (var7.largestFree() >= var3) {
            var5 = var7.allocate(var3, var2);
            var4 = var6;
         }
      }

      if (var5 < 0) {
         if (this.fTOXPUAuiC.size() >= this.fqdfZAeLmR || var3 > fHkralFLMi) {
            return null;
         }

         var4 = this.fTOXPUAuiC.size();
         this.fTOXPUAuiC.add(new CdAWwewLEK(var4, fHkralFLMi));
         var5 = this.fTOXPUAuiC.get(var4).allocate(var3, var2);
      }

      if (fjIPxMMMhY) {
         long var12 = var5;
         long var8 = var4;
         long var10 = var3;
         this.fPVcTwslas.removeIf(var6x -> var6x[1] == var8 && var12 < var6x[2] + var6x[3] && var6x[2] < var12 + var10);
      }

      CmVZzDmnyo var13 = this.fTOXPUAuiC.get(var4).buffer;
      long var14 = var3 * 8L;
      this.mUUJHnLifX(var13, var5 * 8L, var1, var14);
      return new CwjcJoXDeI.NdIKjEVLJO(var4, var5, var3);
   }

   private void mLLaalBIMh() {
      if (this.fTOXPUAuiC.size() < this.fqdfZAeLmR) {
         long var1 = 0L;

         for (CdAWwewLEK var4 : this.fTOXPUAuiC) {
            var1 += var4.capacity - var4.used();
         }

         if (var1 < fHkralFLMi / 2) {
            int var6 = this.fTOXPUAuiC.size();
            long var7 = System.nanoTime();
            this.fTOXPUAuiC.add(new CdAWwewLEK(var6, fHkralFLMi));
            this.lastArenaMillis = (System.nanoTime() - var7) / 1000000.0;
         }
      }
   }

   public int @Nullable [] readBack(CwjcJoXDeI.NdIKjEVLJO var1, int var2) {
      if (VulkanMod.ON) {
         return null;
      }

      Integer var3 = ChIiMGZwtV.handle(this.fTOXPUAuiC.get(var1.arena()).buffer);
      if (var3 == null) {
         return null;
      }

      int[] var4 = new int[var2];
      int var5 = GL11C.glGetInteger(36662);
      GL15C.glBindBuffer(36662, var3);
      GL15C.glGetBufferSubData(36662, var1.offset() * 8L, var4);
      GL15C.glBindBuffer(36662, var5);
      return var4;
   }

   private void mUUJHnLifX(CmVZzDmnyo var1, long var2, int[] var4, long var5) {
      ByteBuffer var7 = MemoryUtil.memAlloc(var4.length * 4);

      try {
         var7.asIntBuffer().put(var4);
         CPvxafAVlw.mMAxWgrHKK().createCommandEncoder().writeToBuffer(var1.slice(var2, var5), var7);
      } finally {
         MemoryUtil.memFree(var7);
      }
   }

   public void flushUploads() {
      if (!this.fOPvFBEhRT) {
         this.fOPvFBEhRT = true;

         try {
            this.femHJCpfEe.flush(this::mUUJHnLifX);
            this.fpoGkCQieX.flush(this::mUUJHnLifX);
            this.fYCwObTMtr.flush(this::mUUJHnLifX);
         } finally {
            this.fOPvFBEhRT = false;
         }
      }
   }

   public void putBiomes(long var1, byte[] var3) {
      if (!this.femHJCpfEe.put(var1, var3)) {
         this.femHJCpfEe.remove(var1);
      }
   }

   public void putLight(long var1, int[] var3) {
      this.femHJCpfEe.putLight(var1, var3);
   }

   public String lightStatus() {
      return this.femHJCpfEe.lightTiles() + " tiles " + (this.femHJCpfEe.lightBytes() >> 10) + " kb";
   }

   public void removeBiomes(long var1) {
      this.femHJCpfEe.remove(var1);
   }

   public int biomeGridCount() {
      return this.femHJCpfEe.used();
   }

   public int biomeGridSlots() {
      return this.femHJCpfEe.capacity;
   }

   public long budgetBytes() {
      return (long)this.fqdfZAeLmR * fHkralFLMi * 8L;
   }

   public long bytesOf(CwjcJoXDeI.@Nullable NdIKjEVLJO var1) {
      return var1 == null ? 0L : var1.count() * 8L;
   }

   public void release(CwjcJoXDeI.@Nullable NdIKjEVLJO var1) {
      if (var1 != null) {
         this.fNxMSBfpvF.add(new long[]{0L, var1.arena(), var1.offset(), var1.count()});
      }
   }

   public void drawListsRebuilt() {
      for (long[] var2 : this.fNxMSBfpvF) {
         var2[0] = this.fCqhrWzFVj + 3L + 1L;
         this.fiZdIPyMwt.add(var2);
      }

      this.fNxMSBfpvF.clear();
   }

   public void beginFrame() {
      VulkanMod.frame();
      this.flushUploads();
      this.fCqhrWzFVj++;
      this.mLLaalBIMh();
      this.fiZdIPyMwt.removeIf(var1 -> {
         if (var1[0] > this.fCqhrWzFVj) {
            return false;
         }

         this.fTOXPUAuiC.get((int)var1[1]).release((int)var1[2], (int)var1[3]);
         if (fjIPxMMMhY) {
            this.fPVcTwslas.add(var1);
         }

         return true;
      });
   }

   public void checkDraws(List<List<CwjcJoXDeI.NdIKjEVLJO>> var1) {
      if (fjIPxMMMhY) {
         for (long[] var3 : this.fPVcTwslas) {
            for (List var5 : var1) {
               for (CwjcJoXDeI.NdIKjEVLJO var7 : var5) {
                  if (var7.arena() == var3[1] && var7.offset() < var3[2] + var3[3] && var3[2] < (long)var7.offset() + var7.count()) {
                     staleDraws++;
                  }
               }
            }
         }

         this.fPVcTwslas.clear();
      }
   }

   public void beams(int[] var1, int var2) {
      this.fVgTeKyAJY = var2;
      if (var2 != 0) {
         if (this.beamBuffer == null || var2 > this.fBHxZwylkY) {
            if (this.beamBuffer != null) {
               CmVZzDmnyo var3 = this.beamBuffer;
               CPvxafAVlw.mMzjYIHQUY(var3::close);
            }

            this.fBHxZwylkY = Math.max(64, Integer.highestOneBit(var2) * 2);
            this.beamBuffer = CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite beacon beams", 264, this.fBHxZwylkY * 16L);
         }

         mEgwRuTVhC(CPvxafAVlw.mMAxWgrHKK().createCommandEncoder(), this.beamBuffer, 0L, Arrays.copyOf(var1, var2 * 4));
      }
   }

   public void syncTables(CtsZTmlPsa var1, Cikeqxiaas var2, CDkoAWiPea var3) {
      long var4 = System.nanoTime();
      if (var1 != this.models) {
         this.fNzNeapAjv = 0;
         this.fCFqDgWqhH = 0;
         this.fNEXqTwzfO = false;
      }

      this.models = var1;
      CtCLYdDNsl var6 = CPvxafAVlw.mMAxWgrHKK().createCommandEncoder();
      int var7 = var1.publishedModels();
      int var8 = var1.publishedQuadCount();
      long var9 = 1064960L + var8 * 4L;
      if (this.modelQuads == null || var9 > this.fhctRDxwGA) {
         int var11 = Math.max(1081344, this.fhctRDxwGA);

         while (var11 < var9) {
            var11 *= 2;
         }

         if (this.modelQuads != null) {
            CmVZzDmnyo var12 = this.modelQuads;
            CPvxafAVlw.mMzjYIHQUY(var12::close);
         }

         int var22 = var11;
         this.modelQuads = CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite model quads", 264, var22 * 16L);
         this.fhctRDxwGA = var11;
         this.fCFqDgWqhH = 0;
         this.fNEXqTwzfO = false;
         mEgwRuTVhC(var6, this.modelQuads, 0L, var1.publishedHeaders(0, Math.min(var7, this.fNzNeapAjv)));
      }

      if (var8 > this.fCFqDgWqhH) {
         mEgwRuTVhC(var6, this.modelQuads, (1064960L + this.fCFqDgWqhH * 4L) * 16L, var1.publishedQuads(this.fCFqDgWqhH, var8));
         this.fCFqDgWqhH = var8;
      }

      long var18 = System.nanoTime();
      SYNC_NANOS[0] = var18 - var4;
      var4 = var18;
      if (var1.blockEntities().mTDAAxnVwF() | !this.fNEXqTwzfO) {
         int var13 = var1.blockEntities().mkAruRtPYY();
         if (var13 > 0) {
            mEgwRuTVhC(var6, this.modelQuads, 262144L, var1.blockEntities().pixels(var13));
         }

         this.fNEXqTwzfO = true;
      }

      var18 = System.nanoTime();
      SYNC_NANOS[1] = var18 - var4;
      var4 = var18;
      if (var7 > this.fNzNeapAjv) {
         int var23 = this.fNzNeapAjv;
         mEgwRuTVhC(var6, this.fKvFlqkrGN, var23 * 12L * 4L, var1.publishedRows(var23, var7));
         mEgwRuTVhC(var6, this.modelQuads, var23 * 16L, var1.publishedHeaders(var23, var7));
         this.fNzNeapAjv = var7;
      }

      int[] var24 = var1.takeTintRows();
      if (var24 != null && var24[0] < this.fNzNeapAjv) {
         mEgwRuTVhC(var6, this.fKvFlqkrGN, var24[0] * 12L * 4L, var1.publishedRows(var24[0], Math.min(var24[1], this.fNzNeapAjv)));
      }

      int[] var14 = var2.colorsAfter(this.fGlHYkcfvK);
      if (var14 != null) {
         mEgwRuTVhC(var6, this.fOlCcSizaB, 0L, var14);
      }

      var18 = System.nanoTime();
      SYNC_NANOS[2] = var18 - var4;
      var4 = var18;
      if (ftIrtmDCCF && !SGVulkanite.reloading) {
         var3.mkMiGRizkK();
      }

      if (this.fjkaGxZcoc) {
         this.fEkSemqPxp.upload(var3, 1024);
      }

      var18 = System.nanoTime();
      SYNC_NANOS[3] = FaceAtlas.lastAnimatedNanos;
      SYNC_NANOS[4] = var18 - var4 - FaceAtlas.lastAnimatedNanos;
   }

   private static void mEgwRuTVhC(CtCLYdDNsl var0, CmVZzDmnyo var1, long var2, int[] var4) {
      ByteBuffer var5 = MemoryUtil.memAlloc(var4.length * 4);

      try {
         var5.asIntBuffer().put(var4);
         var0.writeToBuffer(var1.slice(var2, var4.length * 4L), var5);
      } finally {
         MemoryUtil.memFree(var5);
      }
   }

   public void draw(
      CwjcJoXDeI.NjOkJYZJlv var1,
      List<CwjcJoXDeI.NdIKjEVLJO> var2,
      List<CwjcJoXDeI.NdIKjEVLJO> var3,
      List<CwjcJoXDeI.NdIKjEVLJO> var4,
      CgZkprwoND var5,
      long var6
   ) {
      CvbWTkPIyC.maJyINUPjM();
      if (!var2.isEmpty() || !var4.isEmpty() || !var3.isEmpty() || !this.fXiMyIIudy.isEmpty()) {
         List var8 = var2;
         if (this.splitFrom != var2 || this.fGWErfFxfa != var6) {
            this.splitFrom = var2;
            this.fGWErfFxfa = var6;
            this.fCxZjItMMt = msXgQMcVZn(var2) ? mqBdPHrmEm(var2, true) : List.of();
            this.fEmptuCWwm = this.fCxZjItMMt.isEmpty() ? var2 : mqBdPHrmEm(var2, false);
         }

         List var9 = this.fCxZjItMMt;
         var2 = this.fEmptuCWwm;
         if (ShaderPacks.inUse()) {
            COgebzzMCm var86 = ShaderPacks.voxyLods();
            if (var86 != null) {
               this.mkxnlnFYjk(var86, var1, var2, var3, var4, var6);
            }
         } else {
            RenderTarget var10 = Minecraft.m_91087_().m_91385_();
            this.fdJdGKThEd = this.fTxveKCAMh;
            int var11 = this.fdJdGKThEd ? (var10.f_83915_ + 1) / 2 : var10.f_83915_;
            int var12 = this.fdJdGKThEd ? (var10.f_83916_ + 1) / 2 : var10.f_83916_;
            if (this.mRTkFikLZI()) {
               var2 = this.fJjZZekqVX
                  .mqDVWJicbO(
                     var2,
                     mIQhLAaZfy(var1).viewProjection(),
                     mIQhLAaZfy(var1).cameraX(),
                     mIQhLAaZfy(var1).cameraY(),
                     mIQhLAaZfy(var1).cameraZ(),
                     var11,
                     var12,
                     var6
                  );
               var6 = this.fJjZZekqVX.version();
               var8 = var2;
               if (!var9.isEmpty()) {
                  var8 = new ArrayList(var2);
                  var8.addAll(var9);
               }
            }

            CuGDolpDOx var13 = CPvxafAVlw.mMAxWgrHKK();
            CtCLYdDNsl var14 = var13.createCommandEncoder();
            int var15 = (int)(this.fCqhrWzFVj % 3L);
            CmVZzDmnyo var16 = this.fPEVUSsGBl[var15];
            CmVZzDmnyo var17 = this.ftwhBiojaH[var15];
            this.mVKsNcVMQJ(var14, var16, var1);
            this.mqfawPRbcI(var14, var17, var1.projection());
            boolean var18 = VulkanMod.ON || ChIiMGZwtV.mLycDjhjEX(true);

            try {
               CxHGaixtWg var19 = this.mFCHTigXBX(var14, var10);
               CxHGaixtWg var20 = CQcDjRsAXb.mcghaeRFHu(var10);
               CxHGaixtWg var21 = var19;
               if (this.fdJdGKThEd) {
                  this.mblTBwPwnk(var11, var12);
                  var14.clearColorAndDepthTextures(this.halfColor, 0, this.halfDepth, 0.0);
                  var20 = this.halfColorView;
                  var21 = this.halfDepthView;
               }

               ChUJOBkqqg var22 = ChUJOBkqqg.get();
               if (var22 != null) {
                  var22.mKUudoGYVC(this.fCqhrWzFVj);
               }

               CvbWTkPIyC.maWjMsgQbs("frame data");
               CxHGaixtWg var23 = this.seam.run(var14, var10, var17, var16);
               CvbWTkPIyC.maWjMsgQbs("seam");
               if (var22 != null) {
                  var22.mFIVBqPprl("seam");
               }

               if (var23 != null) {
                  boolean var24 = false;
                  if (this.culler != null
                     && gpuCulling
                     && !this.fqhNevmxcZ
                     && this.fMRYqdKLPB == 0
                     && var2.size() >= 8
                     && this.culler.lastVisible() == 0
                     && (CsKnTvPfUv.current == null || !CsKnTvPfUv.current.detached())) {
                     if (++this.fWQRKBJlJU >= 30) {
                        this.fWQRKBJlJU = 0;
                        this.fMRYqdKLPB = 120;
                        this.fMoNkYiZlE = Long.MIN_VALUE;
                        SGVulkanite.LOGGER
                           .warn(
                              "SGVK D0326 {} {} {} {} {} {} {} {}",
                              new Object[]{var2.size(), 30, 120, var10.f_83915_, var10.f_83916_, var1.cameraX(), var1.cameraY(), var1.cameraZ()}
                           );
                     }
                  } else {
                     this.fWQRKBJlJU = 0;
                  }

                  boolean var25 = this.fMRYqdKLPB > 0;
                  if (var25) {
                     this.fMRYqdKLPB--;
                  }

                  boolean var26 = !var25
                     && reuseStill
                     && this.culler != null
                     && gpuCulling
                     && var6 == this.fMoNkYiZlE
                     && this.culler.visible() == this.culledBuffer
                     && this.fEJLnWeIvA == var11
                     && this.fKGeRuWOLX == var12
                     && this.fMYcxXjBoO == this.fqhNevmxcZ
                     && mIQhLAaZfy(var1).viewProjection().equals(this.fozbZpNDJT)
                     && mIQhLAaZfy(var1).cameraX() == this.fFQzHdcuJT
                     && mIQhLAaZfy(var1).cameraY() == this.fURfftOfKK
                     && mIQhLAaZfy(var1).cameraZ() == this.fhgqrriXuf;
                  if (var26) {
                     var24 = true;
                     stillFrames++;
                  } else if (!var25 && this.culler != null && (gpuCulling || this.fqhNevmxcZ)) {
                     ArrayList var27 = new ArrayList(this.fTOXPUAuiC.size());

                     for (CdAWwewLEK var29 : this.fTOXPUAuiC) {
                        var27.add(var29.buffer);
                     }

                     this.culler.limitVisible(Integer.MAX_VALUE);
                     var24 = this.culler
                        .cullEarly(
                           var8,
                           var27,
                           this.fqhNevmxcZ,
                           this.fcrouKyDXo,
                           gpuCulling,
                           this.mvVqzKerDC(var1, var18),
                           mIQhLAaZfy(var1).cameraX(),
                           mIQhLAaZfy(var1).cameraY(),
                           mIQhLAaZfy(var1).cameraZ(),
                           var11,
                           var12,
                           var6
                        );
                     this.fMoNkYiZlE = var24 && gpuCulling ? var6 : Long.MIN_VALUE;
                     this.culledBuffer = this.culler.visible();
                     this.fozbZpNDJT.set(mIQhLAaZfy(var1).viewProjection());
                     this.fFQzHdcuJT = mIQhLAaZfy(var1).cameraX();
                     this.fURfftOfKK = mIQhLAaZfy(var1).cameraY();
                     this.fhgqrriXuf = mIQhLAaZfy(var1).cameraZ();
                     this.fEJLnWeIvA = var11;
                     this.fKGeRuWOLX = var12;
                     this.fMYcxXjBoO = this.fqhNevmxcZ;
                     CvbWTkPIyC.maWjMsgQbs("early cull");
                     if (var22 != null) {
                        var22.mFIVBqPprl("early cull");
                     }
                  }

                  CPvxafAVlw.miMGjenUgD(var5);
                  boolean var87 = visibilityBuffer && !VulkanMod.ON && drawSolid && !this.fdJdGKThEd && (var24 || ffDlpGLbYg && this.culler == null);
                  if (var87) {
                     this.mooeMJBUqQ(var10.f_83915_, var10.f_83916_);
                     this.mdguDURAgx(0, 0);
                     if (!var24) {
                        for (int var88 = 0; var88 < this.fTOXPUAuiC.size(); var88++) {
                           this.mdguDURAgx(var88 << 21, 0);
                           this.mdguDURAgx(var88, 1);
                        }
                     }
                  }

                  this.fdHiwAauRZ = var87 && !var24;
                  if (var24) {
                     try (CKcoPstMrd var89 = var87
                           ? this.mkPnJaiHdj(var14, var21, var17, var16, var23)
                           : this.moaULYQpHO(var14, var20, var21, var17, var16, var23)) {
                        var89.setUniform("Quads", this.culler.visible());
                        if (drawSolid) {
                           this.mnMWpNWjnI(var89, this.culler.drawArgs());
                        }
                     }

                     CvbWTkPIyC.maWjMsgQbs("early draw");
                     if (var22 != null) {
                        var22.mFIVBqPprl("early draw");
                     }

                     if (!var26) {
                        this.culler.cullLate(var21);
                        CvbWTkPIyC.maWjMsgQbs("late cull");
                        if (var22 != null) {
                           var22.mFIVBqPprl("late cull");
                        }
                     }
                  }

                  try (CKcoPstMrd var90 = var87
                        ? this.mkPnJaiHdj(var14, var21, var17, var16, var23)
                        : this.moaULYQpHO(var14, var20, var21, var17, var16, var23)) {
                     if (var24) {
                        var90.setUniform("Quads", this.culler.visible());
                        if (drawSolid) {
                           this.mnMWpNWjnI(var90, this.culler.lateDrawArgs());
                        }
                     } else if (solidPass && this.mRTkFikLZI() && !var87) {
                        ArrayList var100 = new ArrayList(var2.size());
                        ArrayList var30 = new ArrayList(var2.size() / 2);
                        this.mcgFusyEtM(var2, var1, var100, var30);
                        lastSolid = var100.size();
                        long var31 = 0L;
                        long var33 = 0L;

                        for (CwjcJoXDeI.NdIKjEVLJO var36 : var100) {
                           var31 += var36.count() / 2;
                        }

                        for (CwjcJoXDeI.NdIKjEVLJO var125 : var30) {
                           var33 += var125.count() / 2;
                        }

                        lastSolidQuads = var31;
                        lastCutQuads = var33;
                        var90.setPipeline(CANVmsjzuY.mGibCETUUm());
                        this.mxvmeLBNSb(var90, var100);
                        var90.setPipeline(CANVmsjzuY.mWMVXpIiOV());
                        this.mxvmeLBNSb(var90, var30);
                     } else {
                        this.mxvmeLBNSb(var90, var2);
                     }
                  }

                  if (!var24 && !var9.isEmpty() && !this.fqhNevmxcZ && drawSolid) {
                     CmVZzDmnyo var91 = this.fvrvKsiGrR[var15];
                     this.mxXoitqBlb(var14, var91, var1, true);

                     try (CKcoPstMrd var101 = var87
                           ? this.mkPnJaiHdj(var14, var21, var17, var91, var23)
                           : this.moaULYQpHO(var14, var20, var21, var17, var91, var23)) {
                        this.mxvmeLBNSb(var101, var9);
                     }
                  }

                  this.fdHiwAauRZ = false;
                  if (var87) {
                     CvbWTkPIyC.maWjMsgQbs(var24 ? "late ids" : "ids");
                     if (var22 != null) {
                        var22.mFIVBqPprl(var24 ? "late ids" : "ids");
                     }

                     if (var24) {
                        this.mDwmIxtQxC(var14, var10, var16, List.of(new CmVZzDmnyo[]{this.culler.visible(), this.mdguDURAgx(0, 0)}));
                     } else {
                        boolean[] var92 = new boolean[this.fTOXPUAuiC.size()];

                        for (CwjcJoXDeI.NdIKjEVLJO var109 : var2) {
                           var92[var109.arena()] = true;
                        }

                        for (CwjcJoXDeI.NdIKjEVLJO var110 : var9) {
                           var92[var110.arena()] = true;
                        }

                        ArrayList var104 = new ArrayList();

                        for (int var111 = 0; var111 < var92.length; var111++) {
                           if (var92[var111]) {
                              var104.add(new CmVZzDmnyo[]{this.fTOXPUAuiC.get(var111).buffer, this.mdguDURAgx(var111, 1)});
                           }
                        }

                        this.mDwmIxtQxC(var14, var10, var16, var104);
                     }
                  }

                  CvbWTkPIyC.maWjMsgQbs(var24 ? "late draw" : "draw");
                  if (var22 != null) {
                     var22.mFIVBqPprl(var24 ? "late draw" : "draw");
                  }

                  if (this.fdJdGKThEd) {
                     if (this.mIQvJhBYMj() && !halfPlain) {
                        CxHGaixtWg var93 = this.fRtlAnXaWU.mULTNSolom(var14, this.halfColor);

                        try (CKcoPstMrd var105 = var14.createRenderPass(() -> "SGVulkanite half ao", this.halfColorView, OptionalInt.empty())) {
                           var105.setPipeline(CANVmsjzuY.fwNIyynlTY);
                           var105.setUniform("Projection", var17);
                           var105.setUniform("LodFrame", var16);
                           var105.bindTexture("LodColor", var93, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
                           var105.bindTexture("MainDepth", this.halfDepthView, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
                           var105.bindTexture("SeamDepth", var23, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
                           var105.draw(0, 3);
                        }

                        CvbWTkPIyC.maWjMsgQbs("half ambient occlusion");
                        if (var22 != null) {
                           var22.mFIVBqPprl("half ambient occlusion");
                        }
                     }

                     try (CKcoPstMrd var94 = var14.createRenderPass(
                           () -> "SGVulkanite half composite", CQcDjRsAXb.mcghaeRFHu(var10), OptionalInt.empty(), var19, OptionalDouble.empty()
                        )) {
                        var94.setPipeline(halfPlain ? CANVmsjzuY.fWiynlsDHF : CANVmsjzuY.fWBdikizsj);
                        var94.bindTexture("LodSmall", this.halfColorView, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
                        var94.bindTexture("SmallDepth", this.halfDepthView, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
                        var94.bindTexture("SeamDepth", var23, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
                        var94.draw(0, 3);
                     }

                     CvbWTkPIyC.maWjMsgQbs("half composite");
                     if (var22 != null) {
                        var22.mFIVBqPprl("half composite");
                     }
                  }

                  if (drawGeometry && drawSolid && !this.fXiMyIIudy.isEmpty() && this.modelQuads != null) {
                     if (timeModelPass) {
                        GL11.glFinish();
                     }

                     long var95 = System.nanoTime();

                     try (CKcoPstMrd var112 = this.mDliWsGJOI(var14, CQcDjRsAXb.mcghaeRFHu(var10), var19, var17, var16, var23)) {
                        for (int var114 = 0; var114 < modelRepeat; var114++) {
                           this.mlaKTEswJg(var112, this.fXiMyIIudy, 4);
                        }
                     }

                     if (timeModelPass) {
                        GL11.glFinish();
                        modelPassNanos = modelPassNanos + (System.nanoTime() - var95);
                        modelPassFrames++;
                     }

                     CvbWTkPIyC.maWjMsgQbs("models");
                     if (var22 != null) {
                        var22.mFIVBqPprl("models");
                     }
                  }

                  if (drawSolid && drawBeams && this.fVgTeKyAJY > 0 && this.beamBuffer != null) {
                     try (CKcoPstMrd var96 = var14.createRenderPass(
                           () -> "SGVulkanite beacon beams", CQcDjRsAXb.mcghaeRFHu(var10), OptionalInt.empty(), var19, OptionalDouble.empty()
                        )) {
                        var96.setPipeline(CANVmsjzuY.mzClpllpzq());
                        CPvxafAVlw.mqLjKLcZDI(var96);
                        var96.setUniform("Projection", var17);
                        var96.setUniform("LodFrame", var16);
                        var96.setUniform("Beams", this.beamBuffer);
                        var96.setUniform("VanillaFade", this.fYCwObTMtr.buffer);
                        var96.bindTexture("SeamDepth", var23, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
                        var96.draw(0, this.fVgTeKyAJY * 6);
                     }

                     CvbWTkPIyC.maWjMsgQbs("beacon beams");
                  }

                  if (this.mIQvJhBYMj() && (!this.fdJdGKThEd || halfPlain)) {
                     CxHGaixtWg var97 = this.fRtlAnXaWU.mVEwALmiYn(var14, var10);

                     try (CKcoPstMrd var106 = var14.createRenderPass(() -> "SGVulkanite ao", CQcDjRsAXb.mcghaeRFHu(var10), OptionalInt.empty())) {
                        var106.setPipeline(CANVmsjzuY.fOvJzXnIyQ);
                        var106.setUniform("Projection", var17);
                        var106.setUniform("LodFrame", var16);
                        var106.bindTexture("LodColor", var97, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
                        var106.bindTexture("MainDepth", var19, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
                        var106.bindTexture("SeamDepth", var23, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
                        var106.draw(0, 3);
                     }

                     CvbWTkPIyC.maWjMsgQbs("ambient occlusion");
                     if (var22 != null) {
                        var22.mFIVBqPprl("ambient occlusion");
                     }
                  }

                  if (edgeSmoothing && this.fkNiruPzAV && drawSolid && this.quality < 6.0F) {
                     CxHGaixtWg var98 = this.fEmvDuUKHA.mVEwALmiYn(var14, var10);

                     try (CKcoPstMrd var107 = var14.createRenderPass(() -> "SGVulkanite edge smoothing", CQcDjRsAXb.mcghaeRFHu(var10), OptionalInt.empty())) {
                        var107.setPipeline(CANVmsjzuY.fQewutteSP);
                        var107.bindTexture("LodColor", var98, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.LINEAR));
                        var107.bindTexture("MainDepth", var19, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
                        var107.bindTexture("SeamDepth", var23, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
                        var107.draw(0, 3);
                     }

                     CvbWTkPIyC.maWjMsgQbs("edge smoothing");
                     if (var22 != null) {
                        var22.mFIVBqPprl("edge smoothing");
                     }
                  }

                  CmVZzDmnyo var99 = drawWater && waterRefs && !VulkanMod.ON ? this.waterRefsFor(var14, var15, var3, var4, var6) : null;
                  CvbWTkPIyC.maWjMsgQbs("before water");
                  if (var22 != null) {
                     var22.mFIVBqPprl("before water");
                  }

                  boolean var108 = timeWaterPass && !VulkanMod.ON;
                  long var113 = 0L;
                  if (var108) {
                     GL11.glFinish();
                     if (this.fQLhXNJYNk == 0) {
                        this.fQLhXNJYNk = GL15.glGenQueries();
                     }

                     var113 = System.nanoTime();
                     GL15.glBeginQuery(35092, this.fQLhXNJYNk);
                     waterIssued = waterIssued + (var99 == null ? 0L : this.fAZkrItxxX * 16L);
                     if ((translucentLayers & 1) != 0) {
                        for (CwjcJoXDeI.NdIKjEVLJO var117 : var3) {
                           waterQuads = waterQuads + var117.count() / 2;
                        }

                        waterDraws = waterDraws + (var99 == null ? var3.size() : 0L);
                     }

                     if ((translucentLayers & 2) != 0) {
                        for (CwjcJoXDeI.NdIKjEVLJO var118 : var4) {
                           waterQuads = waterQuads + var118.count() / 2;
                        }

                        waterDraws = waterDraws + (var99 == null ? var4.size() : 0L);
                     }
                  }

                  boolean var116 = false;
                  if (var99 != null && waterCull && var24 && gpuCulling && this.culler != null) {
                     if (var26 && this.fobYtrEuRN == var6 && this.waterCulledOut != null && this.waterCulledOut == this.culler.waterOut()) {
                        var116 = true;
                     } else {
                        ArrayList var119 = new ArrayList(this.fTOXPUAuiC.size());

                        for (CdAWwewLEK var123 : this.fTOXPUAuiC) {
                           var119.add(var123.buffer);
                        }

                        try {
                           var116 = this.culler
                              .cullWater(var99, this.fRcCjiNvWp, this.fAZkrItxxX, this.fVkddDzJnb, this.fFkTqIBtgG, this.fsakgGuGwZ, var119, !var26);
                        } catch (RuntimeException var73) {
                           SGVulkanite.LOGGER.warn("SGVulkanite water cull failed, the water is drawn w/o it", var73);
                           waterCull = false;
                           var116 = false;
                        }

                        waterCullRuns++;
                        this.fobYtrEuRN = var116 ? var6 : Long.MIN_VALUE;
                        this.waterCulledOut = var116 ? this.culler.waterOut() : null;
                     }
                  }

                  if (var116) {
                     waterCullFrames++;
                  }

                  CmVZzDmnyo var120 = var116 ? this.culler.waterOut() : null;
                  CmVZzDmnyo var121 = var116 ? this.culler.waterArgs() : null;
                  boolean var124 = var99 == null && drawWater && (!var4.isEmpty() || !var3.isEmpty());
                  boolean var126 = bothSides(var1.realX(), var1.realY(), var1.realZ());
                  if (var99 != null || var124 || var126) {
                     try (CKcoPstMrd var37 = this.moaULYQpHO(var14, CQcDjRsAXb.mcghaeRFHu(var10), var19, var17, var16, var23)) {
                        if (var99 != null && var120 != null && var121 != null) {
                           var37.setPipeline(CANVmsjzuY.mwMBerFIKh());
                           if ((translucentLayers & 1) != 0) {
                              this.mcPihkqGBQ(var37, var120, var121, 0);
                           }

                           if ((translucentLayers & 2) != 0) {
                              this.mcPihkqGBQ(var37, var120, var121, 1);
                           }
                        } else if (var99 != null) {
                           var37.setPipeline(CANVmsjzuY.mwMBerFIKh());
                           if ((translucentLayers & 1) != 0) {
                              this.msxbATScHi(var37, var99, this.fDVYONuJUC[0]);
                           }

                           if ((translucentLayers & 2) != 0) {
                              this.msxbATScHi(var37, var99, this.fDVYONuJUC[1]);
                           }
                        } else if (var124) {
                           var37.setPipeline(CANVmsjzuY.mQjbCVLVwQ());
                           if ((translucentLayers & 1) != 0) {
                              this.mxvmeLBNSb(var37, var3);
                           }

                           if ((translucentLayers & 2) != 0) {
                              this.mxvmeLBNSb(var37, var4);
                           }
                        }

                        if (var126) {
                           var37.setPipeline(CANVmsjzuY.ftmfkqtwzU);
                           var37.draw(0, 3);
                        }
                     }
                  }

                  if (var108) {
                     GL15.glEndQuery(35092);
                     GL11.glFinish();
                     waterPassNanos = waterPassNanos + (System.nanoTime() - var113);
                     waterPassFrames++;
                     waterSamples = waterSamples + GL15.glGetQueryObjecti(this.fQLhXNJYNk, 34918);
                  }

                  CvbWTkPIyC.maWjMsgQbs("water");
                  if (var22 != null) {
                     var22.mFIVBqPprl("water");
                  }

                  if (var24 && !var26) {
                     this.culler.afterDraw();
                  }

                  CvbWTkPIyC.maWjMsgQbs("after draw");
                  if (var22 != null) {
                     var22.mFIVBqPprl("after draw");
                  }

                  return;
               }
            } finally {
               if (!VulkanMod.ON) {
                  ChIiMGZwtV.mLycDjhjEX(false);
               }
            }
         }
      }
   }

   private void mkxnlnFYjk(
      COgebzzMCm var1,
      CwjcJoXDeI.NjOkJYZJlv var2,
      List<CwjcJoXDeI.NdIKjEVLJO> var3,
      List<CwjcJoXDeI.NdIKjEVLJO> var4,
      List<CwjcJoXDeI.NdIKjEVLJO> var5,
      long var6
   ) {
      CQxgxyxvrU var8 = this.packTerrain();
      if (var8 != null) {
         RenderTarget var9 = Minecraft.m_91087_().m_91385_();
         int var10 = ((CpszlbJAZS)CQcDjRsAXb.depth(var9)).glId();
         var1.textures(((CpszlbJAZS)this.fEkSemqPxp.color).glId(), ((CpszlbJAZS)this.fEkSemqPxp.mask).glId());
         Integer var11 = ChIiMGZwtV.handle(this.fSMjoUKCdh);
         if (var11 != null) {
            var8.voxyLayout(var1.voxyLayout());
            this.lateWater = null;
            this.fzwKRkYadY = packModelsOn
               && drawGeometry
               && drawSolid
               && !this.fXiMyIIudy.isEmpty()
               && this.modelQuads != null
               && var8.modelsOn()
               && var1.modelsOn();

            try {
               CQxgxyxvrU.NRZdFcwvOj var12 = this.mFXtznWPWP(var2);
               int var13 = 0;
               if (drawWater) {
                  ArrayList var14 = new ArrayList();
                  if ((translucentLayers & 1) != 0) {
                     var14.addAll(var4);
                  }

                  if ((translucentLayers & 2) != 0) {
                     var14.addAll(var5);
                  }

                  var13 = this.mQtZXBiMRq(var8, var12, 1, var14);
               }

               var1.begin(var10);
               if (Boolean.getBoolean("sgvulkanite.voxynodraw")) {
                  return;
               }

               Matrix4fc var22 = this.mvVqzKerDC(var2, false);
               Matrix4f var15 = var1.toVanilla(var22, new Matrix4f());
               if (!var3.isEmpty() && drawSolid) {
                  this.fMoNkYiZlE = Long.MIN_VALUE;
                  if (this.culler != null && (gpuCulling || this.fqhNevmxcZ)) {
                     CbrEznNgjJ var23 = this.culler;
                     int var25 = var23.lastVisible();
                     var8.reserve(0, var25 + (var25 >> 2) + 4096);
                     var23.limitVisible(var8.capacity(0));
                     if (var23.cullEarly(
                        var3,
                        this.mxTFxZJSTF(),
                        this.fqhNevmxcZ,
                        this.fcrouKyDXo,
                        gpuCulling,
                        var22,
                        mIQhLAaZfy(var2).cameraX(),
                        mIQhLAaZfy(var2).cameraY(),
                        mIQhLAaZfy(var2).cameraZ(),
                        var9.f_83915_,
                        var9.f_83916_,
                        var6
                     )) {
                        var8.expandVisible(var12, var23.visible(), var23.cullArgs());
                        var1.drawOpaque(this.mLOaBSJpeX(var8.vertices(0)), var11, () -> this.mwnBMViiDN(var23.drawArgs()));
                        if (var23 instanceof CgvIbJLwji var18 && var1.fullSize()) {
                           var18.cullLateVoxy(
                              CQcDjRsAXb.mLdMugLOKZ(var9), var1.opaqueDepth(), var15, var1.vanillaToCull(var22, new Matrix4f()), var1.reversed()
                           );
                        } else {
                           var23.cullLate(CQcDjRsAXb.mLdMugLOKZ(var9));
                        }

                        var8.expandVisible(var12, var23.visible(), var23.cullArgs());
                        var1.drawOpaque(this.mLOaBSJpeX(var8.vertices(0)), var11, () -> this.mwnBMViiDN(var23.lateDrawArgs()));
                        var23.afterDraw();
                     }
                  } else if (!this.fqhNevmxcZ) {
                     List var16 = this.mRTkFikLZI()
                        ? this.fJjZZekqVX
                           .mqDVWJicbO(
                              var3,
                              mIQhLAaZfy(var2).viewProjection(),
                              mIQhLAaZfy(var2).cameraX(),
                              mIQhLAaZfy(var2).cameraY(),
                              mIQhLAaZfy(var2).cameraZ(),
                              var9.f_83915_,
                              var9.f_83916_,
                              var6
                           )
                        : var3;
                     int var17 = this.mQtZXBiMRq(var8, var12, 0, var16);
                     if (var17 > 0) {
                        var1.drawOpaque(this.mLOaBSJpeX(var8.vertices(0)), var11, () -> mJePuFaEuJ(var17));
                     }
                  }
               }

               if (drawSolid) {
                  this.mlTSzjAfzr(var8, var1, var12, var11);
               }

               var1.beginTranslucent();
               int var24 = var13;
               Runnable var26 = () -> {
                  if (var24 > 0) {
                     var1.drawTranslucent(this.mLOaBSJpeX(var8.vertices(1)), var11, () -> mJePuFaEuJ(var24));
                  }

                  var1.finish(var10, var1.lodToVanillaClip(new Matrix4f()));
               };
               if (var1.lateTranslucent()) {
                  this.lateWater = var26;
               } else {
                  var26.run();
               }
            } finally {
               var8.voxyLayout(false);
               this.fzwKRkYadY = false;
            }
         }
      }
   }

   private void mlTSzjAfzr(CQxgxyxvrU var1, COgebzzMCm var2, CQxgxyxvrU.NRZdFcwvOj var3, int var4) {
      if (this.fzwKRkYadY && this.modelQuads != null) {
         ArrayList var5 = new ArrayList<>(this.fXiMyIIudy);
         var5.sort(Comparator.comparingInt(CwjcJoXDeI.NdIKjEVLJO::arena));
         byte var6 = 4;
         int[] var7 = new int[var5.size() * 3];
         int var8 = 0;

         for (int var9 = 0; var9 < var5.size(); var9++) {
            CwjcJoXDeI.NdIKjEVLJO var10 = (CwjcJoXDeI.NdIKjEVLJO)var5.get(var9);
            int var11 = var10.count() / var6;
            var7[var9 * 3] = var10.arena();
            var7[var9 * 3 + 1] = var10.offset() / var6;
            var7[var9 * 3 + 2] = var11;
            var8 += var11;
         }

         if (var8 != 0) {
            var1.reserve(2, var8);
            var1.expandModels(var3, this.mxTFxZJSTF(), var7, var5.size(), this.modelQuads);
            int var12 = var8;
            var2.drawModels(this.mLOaBSJpeX(var1.vertices(2)), var4, () -> mJePuFaEuJ(var12));
         }
      }
   }

   public void drawPackWater() {
      Runnable var1 = this.lateWater;
      this.lateWater = null;
      if (var1 != null) {
         var1.run();
      }
   }

   private @Nullable CQxgxyxvrU packTerrain() {
      if (this.models == null) {
         return null;
      }

      if (this.pack == null) {
         this.pack = CjIcsCzKLa.tryCreate();
         if (this.pack == null) {
            return null;
         }
      }

      this.pack.beginFrame();
      this.pack.syncIds(this.models);
      if (this.vanillaMask != null) {
         this.pack.syncMask(this.vanillaMask, this.fMTUFgNODk);
      }

      return this.pack;
   }

   private CQxgxyxvrU.NRZdFcwvOj mFXtznWPWP(CwjcJoXDeI.NjOkJYZJlv var1) {
      return new CQxgxyxvrU.NRZdFcwvOj(
         this.fKvFlqkrGN,
         this.fOlCcSizaB,
         this.fpoGkCQieX.buffer,
         this.fEkSemqPxp.maskView,
         var1.cameraX(),
         var1.cameraY(),
         var1.cameraZ(),
         this.fUcAPNkozQ,
         this.fEFOrWOAtJ,
         this.vanillaMask != null,
         this.fzwKRkYadY
            ? new float[]{modelFarPixels, blockPixelsAtOne, innerLeavesPacked(), 1.0F}
            : new float[]{0.0F, blockPixelsAtOne, innerLeavesPacked(), 0.0F}
      );
   }

   private List<CmVZzDmnyo> mxTFxZJSTF() {
      ArrayList var1 = new ArrayList(this.fTOXPUAuiC.size());

      for (CdAWwewLEK var3 : this.fTOXPUAuiC) {
         var1.add(var3.buffer);
      }

      return var1;
   }

   private int mQtZXBiMRq(CQxgxyxvrU var1, CQxgxyxvrU.NRZdFcwvOj var2, int var3, List<CwjcJoXDeI.NdIKjEVLJO> var4) {
      if (var4.isEmpty()) {
         return 0;
      }

      ArrayList var5 = new ArrayList(var4);
      var5.sort(Comparator.comparingInt(CwjcJoXDeI.NdIKjEVLJO::arena));
      int[] var6 = new int[var5.size() * 3];
      int var7 = 0;

      for (int var8 = 0; var8 < var5.size(); var8++) {
         CwjcJoXDeI.NdIKjEVLJO var9 = (CwjcJoXDeI.NdIKjEVLJO)var5.get(var8);
         int var10 = Math.min(var9.count() / 2, 262144);
         var6[var8 * 3] = var9.arena();
         var6[var8 * 3 + 1] = var9.offset() / 2;
         var6[var8 * 3 + 2] = var10;
         var7 += var10;
      }

      var1.reserve(var3, var7);
      var1.expandRuns(var2, var3, this.mxTFxZJSTF(), var6, var5.size());
      return var7;
   }

   private int mLOaBSJpeX(CmVZzDmnyo var1) {
      Integer var2 = ChIiMGZwtV.handle(var1);
      return var2 == null ? 0 : var2;
   }

   private void mwnBMViiDN(CmVZzDmnyo var1) {
      int var2 = this.culler.drawCommands();
      if (var2 > 0) {
         GL43C.glBindBuffer(36671, this.mLOaBSJpeX(var1));
         GL43C.glMultiDrawElementsIndirect(4, 5125, 0L, var2, 20);
         GL43C.glBindBuffer(36671, 0);
      }
   }

   private static void mJePuFaEuJ(int var0) {
      for (int var1 = 0; var1 < var0; var1 += 262144) {
         GL32C.glDrawElementsBaseVertex(4, Math.min(var0 - var1, 262144) * 6, 5125, 0L, var1 * 4);
      }
   }

   public static Matrix4f reversed(Matrix4fc var0, boolean var1) {
      Matrix4f var2 = new Matrix4f(var0).m02(0.0F).m12(0.0F);
      return var1 ? var2.m22(0.0F).m32(0.05F) : var2.m22(1.0F).m32(2.0F * fkmNHJWBQP);
   }

   public static float noClipDepthScale() {
      return fkmNHJWBQP / fHGfTQseEc;
   }

   public static void nearestLod(double var0) {
      float var2 = fHGfTQseEc;
      if (fDJFGooLyX && var0 != Double.MAX_VALUE && var0 * 0.25 > fHGfTQseEc) {
         var2 = (float)Math.pow(2.0, Math.floor(Math.log(var0 * 0.25) / Math.log(2.0)));
      }

      fkmNHJWBQP = Math.max(fHGfTQseEc, var2);
   }

   static @Nullable CxHGaixtWg lodDepth() {
      return depthView;
   }

   private CxHGaixtWg mFCHTigXBX(CtCLYdDNsl var1, RenderTarget var2) {
      if (depth == null || depth.getWidth(0) != var2.f_83915_ || depth.getHeight(0) != var2.f_83916_) {
         if (depth != null) {
            depthView.close();
            depth.close();
         }

         depth = CPvxafAVlw.mMAxWgrHKK().createTexture("SGVulkanite depth", 12, CTUXqFoPcK.DEPTH32, var2.f_83915_, var2.f_83916_, 1, 1);
         depthView = CPvxafAVlw.mMAxWgrHKK().createTextureView(depth);
      }

      var1.clearDepthTexture(depth, 0.0);
      if (!GL11.glIsEnabled(2960)) {
         return depthView;
      }

      CxHGaixtWg var3 = CQcDjRsAXb.mLdMugLOKZ(var2);
      if (stencilDepth == null || stencilDepth.getWidth(0) != var2.f_83915_ || stencilDepth.getHeight(0) != var2.f_83916_) {
         if (stencilDepth != null) {
            stencilDepthView.close();
            stencilDepth.close();
            stencilMaskView.close();
            stencilMask.close();
         }

         stencilDepth = CPvxafAVlw.mMAxWgrHKK()
            .createTexture("SGVulkanite depth w/ stencil", 12, CTUXqFoPcK.DEPTH32_STENCIL, var2.f_83915_, var2.f_83916_, 1, 1);
         stencilDepthView = CPvxafAVlw.mMAxWgrHKK().createTextureView(stencilDepth);
         stencilMask = CPvxafAVlw.mMAxWgrHKK().createTexture("SGVulkanite portal mask", 12, CTUXqFoPcK.RED8, var2.f_83915_, var2.f_83916_, 1, 1);
         stencilMaskView = CPvxafAVlw.mMAxWgrHKK().createTextureView(stencilMask);
      }

      var1.clearDepthTexture(stencilDepth, 0.0);
      CJcTLeSQUp.stamp(var3, stencilMaskView, stencilDepthView, var2.f_83915_, var2.f_83916_);
      return stencilDepthView;
   }

   private void mqfawPRbcI(CtCLYdDNsl var1, CmVZzDmnyo var2, Matrix4fc var3) {
      MemoryStack var4 = MemoryStack.stackPush();

      try {
         var1.writeToBuffer(var2.slice(), CrllykCymp.mFpbUhcPMi(var4, 64).mYDWrBLCfY(var3).get());
      } catch (Throwable var8) {
         if (var4 != null) {
            try {
               var4.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var4 != null) {
         var4.close();
      }
   }

   private Matrix4fc mvVqzKerDC(CwjcJoXDeI.NjOkJYZJlv var1, boolean var2) {
      return (Matrix4fc)(var2 ? mIQhLAaZfy(var1).viewProjection() : this.fotWLQSOPB.identity().m22(0.5F).m32(0.5F).mul(mIQhLAaZfy(var1).viewProjection()));
   }

   private static CwjcJoXDeI.NjOkJYZJlv mIQhLAaZfy(CwjcJoXDeI.NjOkJYZJlv var0) {
      CsKnTvPfUv.NoxAZKPDvv var1 = CsKnTvPfUv.current;
      if (var1 == null) {
         return var0;
      } else if (!var1.detached()) {
         CsKnTvPfUv.mDFYhVTNtZ(var1, var0.viewProjection());
         return var0;
      } else {
         Matrix4fc var2 = CsKnTvPfUv.eyesCull(var1);
         return new CwjcJoXDeI.NjOkJYZJlv(
            var0.viewRotation(),
            var2 != null ? var2 : var1.viewProjection(),
            var0.projection(),
            var1.x(),
            var1.y(),
            var1.z(),
            var0.maskOriginX(),
            var0.maskOriginZ(),
            var0.realX(),
            var0.realY(),
            var0.realZ()
         );
      }
   }

   private void mooeMJBUqQ(int var1, int var2) {
      if (this.idTexture == null || this.idTexture.getWidth(0) != var1 || this.idTexture.getHeight(0) != var2) {
         this.mdaOYTmBGr();
         this.idTexture = CPvxafAVlw.mMAxWgrHKK().createTexture("SGVulkanite lod ids", 12, CTUXqFoPcK.RG32UI, var1, var2, 1, 1);
         this.idView = CPvxafAVlw.mMAxWgrHKK().createTextureView(this.idTexture);
      }

      if (this.fgaPDxHYWU == 0) {
         this.fgaPDxHYWU = GL30C.glGenFramebuffers();
      }

      int var3 = GL11C.glGetInteger(36006);
      GlStateManager._glBindFramebuffer(36160, this.fgaPDxHYWU);
      GL30C.glFramebufferTexture2D(36160, 36064, 3553, ((CpszlbJAZS)this.idTexture).glId(), 0);
      GlStateManager._disableScissorTest();
      GlStateManager._colorMask(true, true, true, true);
      GL30C.glClearBufferuiv(6144, 0, new int[]{0, 0, 0, 0});
      GlStateManager._glBindFramebuffer(36160, var3);
   }

   private CmVZzDmnyo mdguDURAgx(int var1, int var2) {
      long var3 = (long)var1 << 32 | var2 & 4294967295L;
      CmVZzDmnyo var5 = (CmVZzDmnyo)this.fyHTNVNFzL.get(var3);
      if (var5 == null) {
         var5 = CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite lod ids " + var1 + " " + var2, 136, 16L);
         MemoryStack var6 = MemoryStack.stackPush();

         try {
            CPvxafAVlw.mMAxWgrHKK().createCommandEncoder().writeToBuffer(var5.slice(), CrllykCymp.mFpbUhcPMi(var6, 16).mTOYwUIuNg(var1, var2, 0, 0).get());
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

         this.fyHTNVNFzL.put(var3, var5);
      }

      return var5;
   }

   private CxHGaixtWg mLWwuHCewH() {
      int var1 = this.idTexture.getWidth(0);
      int var2 = this.idTexture.getHeight(0);
      if (this.arenaDepthTexture == null || this.arenaDepthTexture.getWidth(0) != var1 || this.arenaDepthTexture.getHeight(0) != var2) {
         this.mMBWiPuVcd();
         this.arenaDepthTexture = CPvxafAVlw.mMAxWgrHKK().createTexture("SGVulkanite arena depth", 8, CTUXqFoPcK.DEPTH32, var1, var2, 1, 1);
         this.arenaDepthView = CPvxafAVlw.mMAxWgrHKK().createTextureView(this.arenaDepthTexture);
      }

      return this.arenaDepthView;
   }

   private void mMBWiPuVcd() {
      if (this.arenaDepthTexture != null) {
         CpcybJLCGT var1 = this.arenaDepthTexture;
         CxHGaixtWg var2 = this.arenaDepthView;
         CPvxafAVlw.mMzjYIHQUY(() -> {
            var2.close();
            var1.close();
         });
         this.arenaDepthTexture = null;
         this.arenaDepthView = null;
      }
   }

   private void mdaOYTmBGr() {
      if (this.idTexture != null) {
         CpcybJLCGT var1 = this.idTexture;
         CxHGaixtWg var2 = this.idView;
         CPvxafAVlw.mMzjYIHQUY(() -> {
            var2.close();
            var1.close();
         });
         this.idTexture = null;
         this.idView = null;
      }
   }

   private CKcoPstMrd mkPnJaiHdj(CtCLYdDNsl var1, CxHGaixtWg var2, CmVZzDmnyo var3, CmVZzDmnyo var4, CxHGaixtWg var5) {
      CKcoPstMrd var6 = var1.createRenderPass(() -> "SGVulkanite ids", this.idView, OptionalInt.empty(), var2, OptionalDouble.empty());
      var6.setPipeline(CANVmsjzuY.id());
      var6.setIndexBuffer(this.fSMjoUKCdh, IndexType.INT);
      var6.setUniform("Projection", var3);
      var6.setUniform("LodFrame", var4);
      var6.setUniform("LodIds", this.mdguDURAgx(0, 0));
      var6.setUniform("ModelData", this.fKvFlqkrGN);
      var6.setUniform("TileMasks", this.fpoGkCQieX.buffer);
      var6.setUniform("VanillaFade", this.fYCwObTMtr.buffer);
      var6.bindTexture("FaceAtlas", this.fEkSemqPxp.colorView, CPvxafAVlw.mVGYCwsAut().msZUeqtjIy(CFIeSHNwFF.NEAREST, true));
      var6.bindTexture("SeamDepth", var5, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
      return var6;
   }

   private void mDwmIxtQxC(CtCLYdDNsl var1, RenderTarget var2, CmVZzDmnyo var3, List<CmVZzDmnyo[]> var4) {
      if ((SHADE_PASSES || GL11.glIsEnabled(2960)) && var4.size() > 1) {
         for (CmVZzDmnyo[] var12 : var4) {
            this.mDwmIxtQxC(var1, var2, var3, List.of(var12));
         }
      } else {
         boolean var5 = ARENA_DEPTH && var4.size() > 1;

         try (CKcoPstMrd var6 = var5
               ? var1.createRenderPass(() -> "SGVulkanite shade", CQcDjRsAXb.mcghaeRFHu(var2), OptionalInt.empty(), this.mLWwuHCewH(), OptionalDouble.of(0.0))
               : var1.createRenderPass(() -> "SGVulkanite shade", CQcDjRsAXb.mcghaeRFHu(var2), OptionalInt.empty())) {
            if (var5) {
               var6.setPipeline(CANVmsjzuY.ARENA_DEPTH);
               var6.bindTexture("LodId", this.idView, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
               var6.draw(0, 3);
            }

            var6.setPipeline(var5 ? CANVmsjzuY.fotbjALQGa : CANVmsjzuY.fyPfHuGKxB);
            CPvxafAVlw.mqLjKLcZDI(var6);
            var6.setUniform("LodFrame", var3);
            var6.setUniform("ModelData", this.fKvFlqkrGN);
            var6.setUniform("BiomeData", this.fOlCcSizaB);
            var6.setUniform("BiomeGrid", this.femHJCpfEe.grids);
            var6.setUniform("TileHash", this.femHJCpfEe.hash);
            var6.setUniform("LightRuns", this.femHJCpfEe.light);
            var6.setUniform("VanillaFade", this.fYCwObTMtr.buffer);
            var6.bindTexture("FaceAtlas", this.fEkSemqPxp.colorView, CPvxafAVlw.mVGYCwsAut().msZUeqtjIy(CFIeSHNwFF.NEAREST, true));
            var6.bindTexture("TintMask", this.fEkSemqPxp.maskView, CPvxafAVlw.mVGYCwsAut().msZUeqtjIy(CFIeSHNwFF.NEAREST, true));
            var6.bindTexture("Sampler2", CQcDjRsAXb.mqXFXyAIHM(), CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.LINEAR));
            var6.bindTexture("LodId", this.idView, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));

            for (CmVZzDmnyo[] var8 : var4) {
               var6.setUniform("Quads", var8[0]);
               var6.setUniform("LodIds", var8[1]);
               var6.draw(0, 3);
            }
         }
      }
   }

   private CKcoPstMrd moaULYQpHO(CtCLYdDNsl var1, CxHGaixtWg var2, CxHGaixtWg var3, CmVZzDmnyo var4, CmVZzDmnyo var5, CxHGaixtWg var6) {
      CKcoPstMrd var7 = var1.createRenderPass(() -> "SGVulkanite", var2, OptionalInt.empty(), var3, OptionalDouble.empty());
      var7.setPipeline(CANVmsjzuY.mWMVXpIiOV());
      var7.setIndexBuffer(this.fSMjoUKCdh, IndexType.INT);
      CPvxafAVlw.mqLjKLcZDI(var7);
      var7.setUniform("Projection", var4);
      var7.setUniform("LodFrame", var5);
      var7.setUniform("ModelData", this.fKvFlqkrGN);
      var7.setUniform("BiomeData", this.fOlCcSizaB);
      var7.setUniform("BiomeGrid", this.femHJCpfEe.grids);
      var7.setUniform("TileHash", this.femHJCpfEe.hash);
      var7.setUniform("LightRuns", this.femHJCpfEe.light);
      var7.setUniform("VanillaFade", this.fYCwObTMtr.buffer);
      var7.setUniform("TileMasks", this.fpoGkCQieX.buffer);
      var7.bindTexture("FaceAtlas", this.fEkSemqPxp.colorView, CPvxafAVlw.mVGYCwsAut().msZUeqtjIy(CFIeSHNwFF.NEAREST, true));
      var7.bindTexture("TintMask", this.fEkSemqPxp.maskView, CPvxafAVlw.mVGYCwsAut().msZUeqtjIy(CFIeSHNwFF.NEAREST, true));
      var7.bindTexture("Sampler2", CQcDjRsAXb.mqXFXyAIHM(), CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.LINEAR));
      var7.bindTexture("SeamDepth", var6, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
      return var7;
   }

   private CjuoFkJrwm mqyLyvpBcJ() {
      return CPvxafAVlw.mVGYCwsAut().msZUeqtjIy(CFIeSHNwFF.NEAREST, true);
   }

   private CxHGaixtWg meBqlSzQeb() {
      int var1 = Minecraft.m_91087_().m_91097_().m_118506_(TextureAtlas.f_118259_).m_117963_();
      if (var1 != this.fnlyRtJpJm && VulkanMod.ON) {
         int[] var2 = VulkanMod.textureSize(var1);
         this.fyGGTVgEnI = var2[0];
         this.fnZcsxSRna = var2[1];
         this.fnlyRtJpJm = var1;
      }

      if (var1 != this.fnlyRtJpJm) {
         int var3 = GL11C.glGetInteger(32873);
         GL11C.glBindTexture(3553, var1);
         this.fyGGTVgEnI = GL11C.glGetTexLevelParameteri(3553, 0, 4096);
         this.fnZcsxSRna = GL11C.glGetTexLevelParameteri(3553, 0, 4097);
         GL11C.glBindTexture(3553, var3);
         this.fnlyRtJpJm = var1;
      }

      return CQcDjRsAXb.mmheontgTT(var1, this.fyGGTVgEnI, this.fnZcsxSRna);
   }

   private CKcoPstMrd mDliWsGJOI(CtCLYdDNsl var1, CxHGaixtWg var2, CxHGaixtWg var3, CmVZzDmnyo var4, CmVZzDmnyo var5, CxHGaixtWg var6) {
      CKcoPstMrd var7 = var1.createRenderPass(() -> "SGVulkanite models", var2, OptionalInt.empty(), var3, OptionalDouble.empty());
      var7.setPipeline(CANVmsjzuY.mtuzhDWfgq());
      var7.setIndexBuffer(this.fSMjoUKCdh, IndexType.INT);
      CPvxafAVlw.mqLjKLcZDI(var7);
      var7.setUniform("Projection", var4);
      var7.setUniform("LodFrame", var5);
      var7.setUniform("ModelData", this.fKvFlqkrGN);
      var7.setUniform("ModelQuads", this.modelQuads);
      var7.setUniform("BiomeData", this.fOlCcSizaB);
      var7.setUniform("BiomeGrid", this.femHJCpfEe.grids);
      var7.setUniform("TileHash", this.femHJCpfEe.hash);
      var7.setUniform("LightRuns", this.femHJCpfEe.light);
      var7.setUniform("VanillaFade", this.fYCwObTMtr.buffer);
      var7.setUniform("TileMasks", this.fpoGkCQieX.buffer);
      var7.bindTexture("Sampler0", this.meBqlSzQeb(), this.mqyLyvpBcJ());
      var7.bindTexture("Sampler2", CQcDjRsAXb.mqXFXyAIHM(), CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.LINEAR));
      var7.bindTexture("SeamDepth", var6, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
      var7.setUniform("Lighting", this.mQGrLXCGfJ());
      return var7;
   }

   private CmVZzDmnyo mQGrLXCGfJ() {
      if (this.lightingUbo == null) {
         this.lightingUbo = CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite lighting", 136, 32L);
      }

      ClientLevel var1 = Minecraft.m_91087_().f_91073_;
      boolean var2 = var1 != null && var1.m_104583_().m_108885_();
      Vector3f var3 = new Vector3f(0.2F, 1.0F, -0.7F).normalize();
      Vector3f var4 = new Vector3f(-0.2F, var2 ? -1.0F : 1.0F, 0.7F).normalize();
      MemoryStack var5 = MemoryStack.stackPush();

      try {
         CPvxafAVlw.mMAxWgrHKK()
            .createCommandEncoder()
            .writeToBuffer(this.lightingUbo.slice(), CrllykCymp.mFpbUhcPMi(var5, 32).mWPpNPyYUO(var3).mWPpNPyYUO(var4).get());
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

      return this.lightingUbo;
   }

   public void takeTileResults(CbrEznNgjJ.NZXVUGUitM var1) {
      if (this.culler != null && gpuCulling) {
         this.culler.takeResults(var1);
      }
   }

   public double @Nullable [] gpuFrame() {
      CbrEznNgjJ var1 = this.culler;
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
      return this.fTOXPUAuiC.size();
   }

   public boolean gpuOcclusion() {
      return this.culler != null && gpuCulling;
   }

   private int[][] mUApvmWheQ(IntArrayList var1, List<CwjcJoXDeI.NdIKjEVLJO> var2) {
      int var3 = this.fTOXPUAuiC.size();
      ArrayList var4 = new ArrayList();

      for (int var5 = 0; var5 < var3; var5++) {
         int var6 = var1.size();

         for (CwjcJoXDeI.NdIKjEVLJO var8 : var2) {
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

   private void mDVqpDjqwf() {
      ArrayList var1 = new ArrayList();
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;
      int var5 = 0;

      for (int var6 = 0; var6 < 2; var6++) {
         for (int[] var10 : this.fDVYONuJUC[var6]) {
            int var11 = (var10[2] + 16384 - 1) / 16384;
            var1.add(new int[]{var10[0], var10[1], var10[2], var2, var3, var4, var11, var6});
            var5 = Math.max(var5, var2 + var11 * 16384);
            var2 += (var10[2] + 64 - 1) / 64 * 64;
            var3 += (var10[2] + 63) / 64;
            var4 += var11;
         }
      }

      this.fRcCjiNvWp = var1.toArray(new int[0][]);
      this.fVkddDzJnb = var5;
      this.fFkTqIBtgG = var3;
      this.fsakgGuGwZ = var4;
   }

   private void mcPihkqGBQ(CKcoPstMrd var1, CmVZzDmnyo var2, CmVZzDmnyo var3, int var4) {
      int var5 = ((CPgGREahnH)var3).handle;

      for (int[] var9 : this.fRcCjiNvWp) {
         if (var9[7] == var4) {
            var1.setUniform("Quads", this.fTOXPUAuiC.get(var9[0]).buffer);

            for (int var10 = 0; var10 < var9[6]; var10++) {
               var1.setUniform("WaterRefs", var2.slice((var9[3] + var10 * 16384) * 4L, 65536L));
               long var11 = (var9[5] + var10) * 20L;
               waterDraws++;
               CrifvSnjhX.run(var1, () -> {
                  GL15C.glBindBuffer(36671, var5);
                  GL40C.glDrawElementsIndirect(4, 5125, var11);
                  GL15C.glBindBuffer(36671, 0);
               });
            }
         }
      }
   }

   private @Nullable CmVZzDmnyo waterRefsFor(CtCLYdDNsl var1, int var2, List<CwjcJoXDeI.NdIKjEVLJO> var3, List<CwjcJoXDeI.NdIKjEVLJO> var4, long var5) {
      Arrays.fill(WATER_REF_NANOS, 0L);
      long var7 = System.nanoTime();
      if (this.fjBMfiiOlX != var5 || this.builtWaterRefs == null) {
         IntArrayList var9 = new IntArrayList();
         this.fDVYONuJUC = new int[][][]{this.mUApvmWheQ(var9, var3), this.mUApvmWheQ(var9, var4)};
         this.builtWaterRefs = var9.toIntArray();
         this.fAZkrItxxX = var9.size();
         this.fjBMfiiOlX = var5;
         this.mDVqpDjqwf();
      }

      long var17 = System.nanoTime();
      WATER_REF_NANOS[0] = var17 - var7;
      if (this.fAZkrItxxX == 0) {
         return null;
      }

      if (this.fITTeVdHdv[var2] != var5) {
         if (this.fAznIldfEe[var2] == null || this.ftJKsXhkqd[var2] < this.fAZkrItxxX) {
            if (this.fAznIldfEe[var2] != null) {
               this.fAznIldfEe[var2].close();
            }

            int var11 = Math.max(1024, Integer.highestOneBit(this.fAZkrItxxX) << 1);
            this.fAznIldfEe[var2] = CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite water refs " + var2, 136, var11 * 4L + 65536L);
            this.ftJKsXhkqd[var2] = var11;
         }

         long var18 = System.nanoTime();
         WATER_REF_NANOS[1] = var18 - var17;
         ByteBuffer var13 = MemoryUtil.memAlloc(this.fAZkrItxxX * 4);

         try {
            var13.asIntBuffer().put(this.builtWaterRefs, 0, this.fAZkrItxxX);
            var1.writeToBuffer(this.fAznIldfEe[var2].slice(0L, this.fAZkrItxxX * 4L), var13);
         } finally {
            MemoryUtil.memFree(var13);
         }

         this.fITTeVdHdv[var2] = var5;
         WATER_REF_NANOS[2] = System.nanoTime() - var18;
      }

      return this.fAznIldfEe[var2];
   }

   private void msxbATScHi(CKcoPstMrd var1, CmVZzDmnyo var2, int[][] var3) {
      for (int[] var7 : var3) {
         var1.setUniform("Quads", this.fTOXPUAuiC.get(var7[0]).buffer);
         int var8 = var7[1] + var7[2];
         int var9 = var7[1];

         while (var9 < var8) {
            int var10 = var9 / 64 * 64;
            int var11 = Math.min(Math.min(var8, var10 + 16384), var9 + 16384);
            var1.setUniform("WaterRefs", var2.slice(var10 * 4L, 65536L));
            int var12 = (var11 - var9) * 16 * 6;
            int var13 = (var9 - var10) * 16 * 4;
            waterDraws++;
            CrifvSnjhX.run(var1, () -> GL32C.glDrawElementsBaseVertex(4, var12, 5125, 0L, var13));
            var9 = var11;
         }
      }
   }

   private void mxvmeLBNSb(CKcoPstMrd var1, List<CwjcJoXDeI.NdIKjEVLJO> var2) {
      this.mlaKTEswJg(var1, var2, 2);
   }

   private void mlaKTEswJg(CKcoPstMrd var1, List<CwjcJoXDeI.NdIKjEVLJO> var2, int var3) {
      if (!var2.isEmpty()) {
         int var4 = this.fTOXPUAuiC.size();
         int[] var5 = new int[var4];

         for (CwjcJoXDeI.NdIKjEVLJO var7 : var2) {
            var5[var7.arena()]++;
         }

         int var16 = 0;

         for (int var10 : var5) {
            var16 = Math.max(var16, var10);
         }

         PointerBuffer var18 = MemoryUtil.memAllocPointer(var16);
         IntBuffer var19 = MemoryUtil.memAllocInt(var16);
         IntBuffer var20 = MemoryUtil.memAllocInt(var16);

         try {
            for (int var21 = 0; var21 < var4; var21++) {
               if (var5[var21] != 0) {
                  var18.clear();
                  var19.clear();
                  var20.clear();

                  for (CwjcJoXDeI.NdIKjEVLJO var12 : var2) {
                     if (var12.arena() == var21) {
                        var18.put(0L);
                        var19.put(Math.min(var12.count() / var3, 262144) * 6);
                        var20.put(var12.offset() / var3 * 4);
                     }
                  }

                  var18.flip();
                  var19.flip();
                  var20.flip();
                  var1.setUniform("Quads", this.fTOXPUAuiC.get(var21).buffer);
                  if (this.fdHiwAauRZ) {
                     var1.setUniform("LodIds", this.mdguDURAgx(var21 << 21, 0));
                  }

                  if (!VulkanMod.drawMulti(var1, var19, var20)) {
                     CrifvSnjhX.run(var1, () -> GL32C.glMultiDrawElementsBaseVertex(4, var19, 5125, var18, var20));
                  }
               }
            }
         } finally {
            MemoryUtil.memFree(var18);
            MemoryUtil.memFree(var19);
            MemoryUtil.memFree(var20);
         }
      }
   }

   private void mnMWpNWjnI(CKcoPstMrd var1, CmVZzDmnyo var2) {
      int var3 = this.culler.drawCommands();
      int var4 = ((CPgGREahnH)var2).handle;
      CrifvSnjhX.run(var1, () -> {
         GL15C.glBindBuffer(36671, var4);
         GL43C.glMultiDrawElementsIndirect(4, 5125, 0L, var3, 20);
         GL15C.glBindBuffer(36671, 0);
      });
   }

   private static float mDqRGumlrf() {
      return 1.0F;
   }

   public static boolean bothSides(double var0, double var2, double var4) {
      return fcMmOnzqNx && underground(var0, var2, var4) && !fSuMvufnAx;
   }

   public static boolean underground(double var0, double var2, double var4) {
      ClientLevel var6 = Minecraft.m_91087_().f_91073_;
      long var7 = var6 == null ? 0L : var6.m_46467_();
      if (var7 != foUbxMjrsB || Math.floor(var0) != fvlzqaTMde || Math.floor(var2) != fwBpmOnovz || Math.floor(var4) != ftpaJlQAGt) {
         foUbxMjrsB = var7;
         fvlzqaTMde = Math.floor(var0);
         fwBpmOnovz = Math.floor(var2);
         ftpaJlQAGt = Math.floor(var4);
         fLacKFjOca = undergroundNow(var6, var0, var2, var4);
         fSuMvufnAx = var6 != null && var6.m_8055_(BlockPos.m_274561_(var0, var2, var4)).m_60804_(EmptyBlockGetter.INSTANCE, BlockPos.f_121853_);
      }

      return fLacKFjOca;
   }

   private static boolean undergroundNow(@Nullable ClientLevel var0, double var1, double var3, double var5) {
      if (var0 != null && var0.m_6042_().f_223549_()) {
         BlockPos var7 = BlockPos.m_274561_(var1, var3, var5);
         int var8 = var0.m_6924_(Types.MOTION_BLOCKING_NO_LEAVES, var7.m_123341_(), var7.m_123343_());
         if (!(var3 >= var8 - 2) && var0.m_45517_(LightLayer.SKY, var7) == 0) {
            MutableBlockPos var9 = new MutableBlockPos();

            for (byte var10 = -8; var10 <= 8; var10 += 8) {
               for (byte var11 = -3; var11 <= 3; var11 += 3) {
                  for (byte var12 = -8; var12 <= 8; var12 += 8) {
                     var9.m_122178_(var7.m_123341_() + var10, var7.m_123342_() + var11, var7.m_123343_() + var12);
                     if (var0.m_46749_(var9) && var0.m_45517_(LightLayer.SKY, var9) > 0) {
                        return false;
                     }
                  }
               }
            }

            if (var0.m_6425_(var7).m_76178_()) {
               return true;
            }

            MutableBlockPos var13 = var7.m_122032_();

            for (int var14 = var7.m_123342_() + 1; var14 < var8; var14++) {
               var13.m_142448_(var14);
               BlockState var15 = var0.m_8055_(var13);
               if (var15.m_60819_().m_76178_() && var15.m_60815_()) {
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

   private static boolean mLvRXwPuyI() {
      ClientLevel var0 = Minecraft.m_91087_().f_91073_;
      if (var0 != fehfMcNQml) {
         fehfMcNQml = var0;
         fBupGiyxIq = var0 != null && var0.m_104583_().m_108885_();
      }

      return fBupGiyxIq;
   }

   private void mVKsNcVMQJ(CtCLYdDNsl var1, CmVZzDmnyo var2, CwjcJoXDeI.NjOkJYZJlv var3) {
      this.mxXoitqBlb(var1, var2, var3, false);
   }

   private void mxXoitqBlb(CtCLYdDNsl var1, CmVZzDmnyo var2, CwjcJoXDeI.NjOkJYZJlv var3, boolean var4) {
      int var5 = (int)Math.floor(var3.cameraX());
      int var6 = (int)Math.floor(var3.cameraY());
      int var7 = (int)Math.floor(var3.cameraZ());
      blockPixelsAtOne = var3.projection().m11() * 0.5F * Minecraft.m_91087_().m_91385_().f_83916_;
      CsKnTvPfUv.NoxAZKPDvv var8 = CsKnTvPfUv.current;
      if (var8 != null && !var8.detached()) {
         var8 = null;
      }

      MemoryStack var9 = MemoryStack.stackPush();

      try {
         ByteBuffer var10 = CrllykCymp.mFpbUhcPMi(var9, 384)
            .mYDWrBLCfY(var3.viewRotation())
            .mTOYwUIuNg(var5, var6, var7, this.femHJCpfEe.hashMask())
            .mnbCXTbidV(
               (float)(var3.cameraX() - var5), (float)(var3.cameraY() - var6), (float)(var3.cameraZ() - var7), (float)(System.currentTimeMillis() >> 3 & 255L)
            )
            .mnbCXTbidV(
               var3.maskOriginX(),
               var3.maskOriginZ(),
               (this.mTmecqbWar() ? 1.0F : 0.0F) + (smoothLightOn() ? 2.0F : 0.0F) + this.mWOdzYLxwX() / 16.0F,
               !this.mIQvJhBYMj() ? 0.0F : (fusedAo ? 1.0F : 2.0F) + (vanillaAo ? 0.0F : 2.0F)
            )
            .mYDWrBLCfY(var3.viewProjection())
            .mYDWrBLCfY(CrLDurdjfO.mwMwUGGdtZ(var3.viewProjection()))
            .mnbCXTbidV(
               (float)(var3.cameraX() - var3.realX()),
               (float)(var3.cameraY() - var3.realY()),
               (float)(var3.cameraZ() - var3.realZ()),
               (this.fdJdGKThEd ? 2.0F : 1.0F) * (!VulkanMod.ON && !ChIiMGZwtV.mxzWDLsvdY() ? -1.0F : 1.0F)
            )
            .mnbCXTbidV(
               mDqRGumlrf(),
               var4 ? 1.0F : 0.0F,
               (ftohNsBUYQ ? 1.0F : 0.0F) + (STRIP_TINT ? 2.0F : 0.0F),
               (fwasJyhpTR ? 1.0F : 0.0F)
                  + (fcTJzEQljU ? 4.0F : 0.0F)
                  + (mLvRXwPuyI() ? 8.0F : 0.0F)
                  + (fcMmOnzqNx && underground(var3.realX(), var3.realY(), var3.realZ()) ? 16.0F : 0.0F)
                  + (bothSides(var3.realX(), var3.realY(), var3.realZ()) ? 32.0F : 0.0F)
            )
            .mnbCXTbidV(
               CWhYzmMaPD.mkqzKxPRXD(),
               CWhYzmMaPD.mvASojOwyS(),
               CWhYzmMaPD.myAaOYJzBJ(var8 != null ? var3.realY() : var3.cameraY()),
               var8 != null ? 1.0F : 0.0F
            )
            .mnbCXTbidV(
               (cullModels ? 1.0F : 0.0F) + (cullModels && cullModelPixels ? 2.0F : 0.0F) + (bakedModelLight ? 4.0F : 0.0F),
               modelSmoothPixels,
               Minecraft.m_91087_().m_91385_().f_83915_,
               Minecraft.m_91087_().m_91385_().f_83916_
            )
            .mnbCXTbidV(
               drawGeometry ? modelFarPixels : 0.0F,
               blockPixelsAtOne,
               waterTest + 256 * Math.round(Math.max(0.0F, innerLeafPixels) * 4.0F),
               drawGeometry ? 1.0F : 0.0F
            )
            .mYDWrBLCfY(var8 != null ? var8.viewProjection() : var3.viewProjection())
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

      for (CdAWwewLEK var4 : this.fTOXPUAuiC) {
         var1 += var4.used() * 8L;
      }

      return var1;
   }

   public boolean nearlyFull() {
      return this.usedBytes() > 0.9 * this.fqdfZAeLmR * fHkralFLMi * 8.0;
   }

   public long allocatedBytes() {
      return (long)this.fTOXPUAuiC.size() * fHkralFLMi * 8L;
   }

   @Override
   public void close() {
      if (this.pack != null) {
         this.pack.close();
         this.pack = null;
      }

      if (this.culler != null) {
         this.culler.close();
         this.culler = null;
      }

      for (CdAWwewLEK var2 : this.fTOXPUAuiC) {
         var2.close();
      }

      this.fTOXPUAuiC.clear();
      if (this.vanillaMask != null) {
         MemoryUtil.memFree(this.vanillaMask);
         this.vanillaMask = null;
      }

      if (this.fjkaGxZcoc) {
         this.fEkSemqPxp.close();
      }

      this.seam.close();
      this.fRtlAnXaWU.close();
      this.fEmvDuUKHA.close();
      this.mUCXMeKKyB();
      this.mdaOYTmBGr();
      this.mMBWiPuVcd();
      if (this.fgaPDxHYWU != 0) {
         GlStateManager._glDeleteFramebuffers(this.fgaPDxHYWU);
         this.fgaPDxHYWU = 0;
      }

      ObjectIterator var3 = this.fyHTNVNFzL.values().iterator();

      while (var3.hasNext()) {
         CmVZzDmnyo var5 = (CmVZzDmnyo)var3.next();
         var5.close();
      }

      this.fyHTNVNFzL.clear();
      this.fKvFlqkrGN.close();
      if (this.modelQuads != null) {
         this.modelQuads.close();
      }

      if (this.beamBuffer != null) {
         this.beamBuffer.close();
      }

      this.fSMjoUKCdh.close();
      this.fOlCcSizaB.close();
      this.femHJCpfEe.close();
      this.fpoGkCQieX.close();
      this.fYCwObTMtr.close();

      for (int var4 = 0; var4 < 3; var4++) {
         this.fPEVUSsGBl[var4].close();
         this.fvrvKsiGrR[var4].close();
         if (this.fAznIldfEe[var4] != null) {
            this.fAznIldfEe[var4].close();
            this.fAznIldfEe[var4] = null;
         }
      }

      if (this.fQLhXNJYNk != 0) {
         GL15.glDeleteQueries(this.fQLhXNJYNk);
         this.fQLhXNJYNk = 0;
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
      modelSmoothPixels = Integer.getInteger("sgvulkanite.modelsmoothpx", 4);
      bakedModelLight = true;
      cullModelPixels = !"false".equals(System.getProperty("sgvulkanite.cullmodelpixels"));
      cullModels = !"false".equals(System.getProperty("sgvulkanite.cullmodels"));
      drawGeometry = !"false".equals(System.getProperty("sgvulkanite.drawgeometry"));
      modelFarPixels = Float.parseFloat(System.getProperty("sgvulkanite.modelfarpx", "6"));
      innerLeafPixels = Float.parseFloat(System.getProperty("sgvulkanite.innerleafpx", "3"));
      SHADE_PASSES = Boolean.getBoolean("sgvulkanite.shadepasses");
      ARENA_DEPTH = !"false".equals(System.getProperty("sgvulkanite.arenadepth"));
      fjIPxMMMhY = Boolean.getBoolean("sgvulkanite.checkdraws");
      SYNC_NANOS = new long[5];
      packModelsOn = !"false".equals(System.getProperty("sgvulkanite.packmodels"));
      depthScale = 1.0F;
      fHGfTQseEc = Float.parseFloat(System.getProperty("sgvulkanite.macnear", "16"));
      fkmNHJWBQP = fHGfTQseEc;
      fDJFGooLyX = !"false".equals(System.getProperty("sgvulkanite.coarsedepth"));
      waterRefs = !"false".equals(System.getProperty("sgvulkanite.waterrefs"));
      waterCull = System.getProperty("sgvulkanite.watercull") != null ? Boolean.getBoolean("sgvulkanite.watercull") : Util.m_137581_() != OS.OSX;
      WATER_REF_NANOS = new long[3];
      fcMmOnzqNx = !"false".equals(System.getProperty("sgvulkanite.undergroundedges"));
      fvlzqaTMde = Double.NaN;
      foUbxMjrsB = Long.MIN_VALUE;
   }

   private static final class NQanTQEZjV {
      private final String fCzvHlfGXE;
      private @Nullable CpcybJLCGT texture;
      private @Nullable CxHGaixtWg view;

      NQanTQEZjV(String var1) {
         this.fCzvHlfGXE = var1;
      }

      CxHGaixtWg mVEwALmiYn(CtCLYdDNsl var1, RenderTarget var2) {
         return this.mULTNSolom(var1, CQcDjRsAXb.color(var2));
      }

      CxHGaixtWg mULTNSolom(CtCLYdDNsl var1, CpcybJLCGT var2) {
         int var3 = var2.getWidth(0);
         int var4 = var2.getHeight(0);
         if (this.texture == null || this.texture.getWidth(0) != var3 || this.texture.getHeight(0) != var4 || this.texture.getFormat() != var2.getFormat()) {
            this.close();
            this.texture = CPvxafAVlw.mMAxWgrHKK().createTexture(this.fCzvHlfGXE, 5, var2.getFormat(), var3, var4, 1, 1);
            this.view = CPvxafAVlw.mMAxWgrHKK().createTextureView(this.texture);
         }

         var1.copyTextureToTexture(var2, this.texture, 0, 0, 0, 0, 0, var3, var4);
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

   public record NdIKjEVLJO(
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
      public NdIKjEVLJO(int var1, int var2, int var3) {
         this(var1, var2, var3, null, 0, 0, 0, 0, 0, -1, -1, null, 0, 0);
      }

      public NdIKjEVLJO(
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

      public CwjcJoXDeI.NdIKjEVLJO part(int var1, int var2) {
         return new CwjcJoXDeI.NdIKjEVLJO(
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

   public record NjOkJYZJlv(
      Matrix4fc viewRotation,
      Matrix4fc viewProjection,
      Matrix4fc projection,
      double cameraX,
      double cameraY,
      double cameraZ,
      int maskOriginX,
      int maskOriginZ,
      double realX,
      double realY,
      double realZ
   ) {
      public NjOkJYZJlv(Matrix4fc var1, Matrix4fc var2, Matrix4fc var3, double var4, double var6, double var8, int var10, int var11) {
         this(var1, var2, var3, var4, var6, var8, var10, var11, var4, var6, var8);
      }
   }
}
