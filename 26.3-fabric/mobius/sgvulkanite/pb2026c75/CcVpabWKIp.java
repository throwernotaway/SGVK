package mobius.sgvulkanite.pb2026c75;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.mojang.renderpearl.backend.opengl.GlStateManager;
import com.mojang.renderpearl.backend.opengl.GlTextureView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p07a3b245.CVoUnjoBDF;
import mobius.sgvulkanite.p07a3b245.CWMLfxCjFb;
import mobius.sgvulkanite.p07a3b245.CtBWPsvyVS;
import mobius.sgvulkanite.p8d138c6b.CRmIlzgGyD;
import mobius.sgvulkanite.p8d138c6b.CvRHpTQXHG;
import mobius.sgvulkanite.p8d138c6b.CyirrmtdLu;
import mobius.sgvulkanite.p9b923859.CUbLKSIWTX;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL43C;
import org.lwjgl.system.MemoryUtil;

public final class CcVpabWKIp implements CRmIlzgGyD {
   private static final int fxLsQpbsCb = 2097152;
   private static final int frHXtBhXrL = 16777216;
   private static final int fJSaBXruIe = 8388608;
   private static final int fjgytbEqdY = 3;
   private static final int ftBTuhwcbT = 256;
   private static final int ffhvqtigrp = 368;
   private static final int fhbofMwdak = 32;
   private static final int fdNxqJpzTI = 256;
   private static final int fHIPwQApbZ = 56;
   private static final int fTVyAmspxS = 1;
   private final CrSrKpLGkb.NyfyqvTKvY ftsahWTaVP;
   private final CrSrKpLGkb.NyfyqvTKvY fTLRFIYoAw;
   private final CrSrKpLGkb.NyfyqvTKvY fuAZAPpLjf;
   private CrSrKpLGkb.@Nullable NyfyqvTKvY fromVoxy;
   private int fKxUNJwqYN = -1;
   private int fmWVyJoaAY = -1;
   private int flpKtBdevP = -1;
   private int fcSQmfRKkj;
   private int fHBqeukMar;
   private final float[] fHtrgnGUZi = new float[16];
   private final float[] fcbJjxEjhm = new float[16];
   private final CrSrKpLGkb.NyfyqvTKvY fKlBvmKOpS;
   private final CrSrKpLGkb.NyfyqvTKvY fmqzpkUrbY;
   private final CrSrKpLGkb.NyfyqvTKvY fAHjYNHAvO;
   private final CrSrKpLGkb.NyfyqvTKvY fUgjpoDHgH;
   private final CrSrKpLGkb.NyfyqvTKvY ffNnoyQGjF;
   private final CrSrKpLGkb.NyfyqvTKvY ftYDFLDhrn;
   public boolean meshEarly;
   public boolean meshLate;
   private boolean fHrErPXzmq;
   private int fmqQpQRSjp;
   private CrSrKpLGkb.@Nullable NyfyqvTKvY meshArgs;
   private CrSrKpLGkb.@Nullable NyfyqvTKvY meshUsed;
   private int fhlHiCImPD;
   private final CcVpabWKIp.NgbWvrbXXA fMVYOGTRvo = new CcVpabWKIp.NgbWvrbXXA();
   private final CcVpabWKIp.NgbWvrbXXA fNUmRKGZSC = new CcVpabWKIp.NgbWvrbXXA();
   private final CcVpabWKIp.NgbWvrbXXA fxqAQBRJFW = new CcVpabWKIp.NgbWvrbXXA();
   private boolean fXleWqLqWi;
   private boolean fGLyrMKaSO;
   private final int sampler;
   private final int fHYqijEakK;
   private int fONYcLLftK;
   private int frlGUYIZLd;
   private int fOoIdgOaXN = 65536;
   private final int fqFIIsYnki;
   private final int fXILUrOHxG;
   private int[] fCAsMAKHLa = new int[0];
   private int[] fCihjyDfxp = new int[0];
   private int[] fYRAaDlBAI = new int[0];
   private int[] fGSneXeuTp = new int[0];
   private int[] fOsJdqxuWy = new int[0];
   private int fQSkkqoyGo;
   private volatile int fCzVcrmpoq;
   private GpuBuffer fHTmpVGBEh;
   private int flhErIOeHJ = 2097152;
   private int fAeREzxama = Integer.MAX_VALUE;
   private int fjdnmaRmyf;
   private int fvTbAmwEOh;
   private int fdjIHpfUue = 1048576;
   private final GpuBuffer fkjsgapluS;
   private final GpuBuffer ffzecTMoAB;
   private final GpuBuffer fSOUqoUcaD;
   private final GpuBuffer fLCoQstggf;
   private final int[] fcreTdsDFM = new int[3];
   private final long[] fLfjwmFjWQ = new long[3];
   private final int[] fAtFiKACXW = new int[3];
   private final long[] fHRwAPpaGW = new long[3];
   private final int fqOXnTdpbe;
   private final int[] fhnPDPXSwm = new int[3];
   private final CrSrKpLGkb.@Nullable NUQDYBKAcx[] readbackMap = new CrSrKpLGkb.NUQDYBKAcx[3];
   private final CrSrKpLGkb.@Nullable NUQDYBKAcx[] flagsMap = new CrSrKpLGkb.NUQDYBKAcx[3];
   private final long[] flhBXprofJ = new long[3];
   private final Object[][] fnKbBnSdCa = new Object[3][];
   private final int[] fOivFAFPTd = new int[3];
   private final List<Object[]> fWjmguVuFH = new ArrayList<>();
   private volatile int fWBkjnoZjG;
   private volatile int fNyPrDEDem;
   private final int[] flUJxoPXvV = new int[4];
   private final int[] fbCaAWZYri = new int[2];
   private int ffVoJujwIj;
   private int fzNcnPMYeV;
   private int levels;
   private boolean fhFQQKbqbm;
   private final Matrix4f fsdVnEwLvc = new Matrix4f();
   private double fZpIPgnAyM;
   private double fwIeJGcfZR;
   private double fAdVCqAaoC;
   private Object[] fUPXqLQtRg = new Object[0];
   private boolean[] fiFGlrbxKY = new boolean[0];
   private int fjRThhBFiN;
   private long fQvNNJZsin;
   private boolean fJoUXfjoEZ;
   private final Matrix4f fTQkoPRmmJ = new Matrix4f();
   private boolean fDasazwBZw;
   private int fgwOASkALN;
   private boolean fillokaEpV = true;
   private double fxbfdssOiT;
   private double fHuJoiRCBf;
   private double fURSxrUmxw;
   private final long[] fKfuMGVUag = new long[3];
   private final boolean[] fELfNLHEWT = new boolean[3];
   private final int[][] fAFiXixHLm = new int[3][];
   private final int[][] ffDKtCCoWx = new int[3][];
   private final int[][] fkjKhqBUwB = new int[3][];
   private boolean fCkdylXtpX;
   private long fLjOpoygPY;
   private CrSrKpLGkb.@Nullable NyfyqvTKvY waterCull;
   private CrSrKpLGkb.@Nullable NyfyqvTKvY waterScan;
   private int fNUuenWDQA;
   private long fONgMiixBu;
   private int fqwbkHPYbc;
   private long fpPzcgciSi;
   private @Nullable GpuBuffer waterOut;
   private @Nullable GpuBuffer waterArgs;
   private int fZYhCkZWhk;
   private CrSrKpLGkb.@Nullable NUQDYBKAcx waterReadbackMap;
   private long fbLvQJBoBD;
   private volatile int fPhzmpvpfD;
   private volatile int faRiEsTAtT;

   private CcVpabWKIp() {
      this.ftsahWTaVP = program("lod_cull.comp");
      this.fTLRFIYoAw = program("lod_late.comp");
      this.fuAZAPpLjf = program("hiz_depth.comp");
      this.fKlBvmKOpS = program("hiz_reduce.comp");
      this.fmqzpkUrbY = program("hiz_reduce5.comp");
      this.fAHjYNHAvO = program("late_args.comp");
      this.fUgjpoDHgH = program("group_args.comp");
      this.ffNnoyQGjF = program("group_cull.comp");
      this.ftYDFLDhrn = program("draw_split.comp");
      this.sampler = GL43C.glGenSamplers();
      GL43C.glSamplerParameteri(this.sampler, 10241, 9728);
      GL43C.glSamplerParameteri(this.sampler, 10240, 9728);
      GL43C.glSamplerParameteri(this.sampler, 10242, 33071);
      GL43C.glSamplerParameteri(this.sampler, 10243, 33071);
      GL43C.glSamplerParameteri(this.sampler, 34892, 0);
      this.fONYcLLftK = CrSrKpLGkb.buffer(this.fOoIdgOaXN * 8L, 35050);
      this.fHYqijEakK = CrSrKpLGkb.buffer(16L, 35050);
      this.frlGUYIZLd = CrSrKpLGkb.buffer(this.fOoIdgOaXN * 4L, 35050);
      this.fqFIIsYnki = CrSrKpLGkb.buffer(2048L, 35050);
      this.fXILUrOHxG = CrSrKpLGkb.buffer(3072L, 35050);
      this.fHTmpVGBEh = mmHOfvPWwV(this.flhErIOeHJ);
      this.fjdnmaRmyf = CrSrKpLGkb.buffer(this.fdjIHpfUue * 16L, 35050);
      this.fvTbAmwEOh = CrSrKpLGkb.buffer(this.fdjIHpfUue * 4L, 35050);
      this.fkjsgapluS = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite cull args", 792, 64L);
      this.ffzecTMoAB = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite late cull args", 792, 32L);
      this.fSOUqoUcaD = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite draw args", 776, 1280L);
      this.fLCoQstggf = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite late draw args", 776, 1280L);
      this.fqOXnTdpbe = CrSrKpLGkb.buffer(512L, 35048);

      for (int var1 = 0; var1 < 3; var1++) {
         this.fhnPDPXSwm[var1] = CrSrKpLGkb.buffer(64L, 35041);
         CrSrKpLGkb.zero(this.fhnPDPXSwm[var1], 0L, -1L);
         this.readbackMap[var1] = CrSrKpLGkb.mapped(64L);
      }

      CrSrKpLGkb.forgetProgram();
   }

   private static CrSrKpLGkb.NyfyqvTKvY program(String var0) {
      return CrSrKpLGkb.program(CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/compute/" + var0), var0);
   }

   public static @Nullable CcVpabWKIp tryCreate() {
      if (!CrSrKpLGkb.available()) {
         return null;
      }

      try {
         CcVpabWKIp var0 = new CcVpabWKIp();
         SGVulkanite.LOGGER.info("SGVulkanite: GPU culling on OpenGL compute shaders");
         return var0;
      } catch (RuntimeException var1) {
         SGVulkanite.LOGGER.warn("SGVulkanite: GPU culling unavailable on OpenGL, culling on the CPU", var1);
         CrSrKpLGkb.forgetProgram();
         return null;
      }
   }

   private static int mtqwrBPysq(GpuBuffer var0) {
      Integer var1 = CrSrKpLGkb.handle(var0);
      if (var1 == null) {
         throw new IllegalStateException("not an opengl buffer");
      } else {
         return var1;
      }
   }

   private static GpuBuffer mmHOfvPWwV(int var0) {
      return RenderSystem.getDevice().createBuffer(() -> "SGVulkanite visible quads", 264, var0 * 16L);
   }

   @Override
   public void limitVisible(int var1) {
      this.fAeREzxama = var1;
   }

   @Override
   public GpuBuffer cullArgs() {
      return this.fkjsgapluS;
   }

   @Override
   public GpuBuffer visible() {
      return this.fHTmpVGBEh;
   }

   @Override
   public GpuBuffer drawArgs() {
      return this.fSOUqoUcaD;
   }

   @Override
   public GpuBuffer lateDrawArgs() {
      return this.fLCoQstggf;
   }

   @Override
   public int drawCommands() {
      return (this.flhErIOeHJ + 262144 - 1) / 262144;
   }

   @Override
   public int lastVisible() {
      return this.fWBkjnoZjG;
   }

   @Override
   public int lastDeferred() {
      return this.fNyPrDEDem;
   }

   @Override
   public int[] lastFails() {
      return (int[])this.flUJxoPXvV.clone();
   }

   @Override
   public int lastGroups() {
      return this.fCzVcrmpoq;
   }

   @Override
   public int lastGroupsTested() {
      return -1;
   }

   @Override
   public double cullMillis() {
      return 0.0;
   }

   @Override
   public String cullSplit() {
      return "opengl, no timings";
   }

   @Override
   public double drawMillis() {
      return 0.0;
   }

   @Override
   public double rawEarly() {
      return 0.0;
   }

   @Override
   public double rawLate() {
      return 0.0;
   }

   @Override
   public double rawDraw() {
      return 0.0;
   }

   @Override
   public void takeResults(CRmIlzgGyD.NxYUCwJxsR var1) {
      for (int var2 = 0; var2 < this.fjRThhBFiN; var2++) {
         var1.result(this.fUPXqLQtRg[var2], this.fiFGlrbxKY[var2]);
         this.fUPXqLQtRg[var2] = null;
      }

      this.fjRThhBFiN = 0;
   }

   private boolean done(int var1) {
      long var2 = this.flhBXprofJ[var1];
      if (var2 == 0L) {
         return false;
      }

      int var4 = GL43C.glClientWaitSync(var2, 0, 0L);
      if (var4 != 37146 && var4 != 37148) {
         return false;
      }

      GL43C.glDeleteSync(var2);
      this.flhBXprofJ[var1] = 0L;
      return true;
   }

   private void mWnfaElRnu(int var1) {
      Object[] var2 = this.fnKbBnSdCa[var1];
      boolean var3 = this.done(var1);
      if (!var3) {
         if (this.flhBXprofJ[var1] != 0L) {
            GL43C.glDeleteSync(this.flhBXprofJ[var1]);
            this.flhBXprofJ[var1] = 0L;
         }

         this.fOivFAFPTd[var1] = 0;
      } else {
         CrSrKpLGkb.NUQDYBKAcx var4 = this.readbackMap[var1];
         if (var4 != null) {
            this.mMMUCLTxnc(var4.map());
         } else {
            ByteBuffer var5 = MemoryUtil.memAlloc(56);

            try {
               CrSrKpLGkb.read(this.fhnPDPXSwm[var1], 0L, var5);
               this.mMMUCLTxnc(var5);
            } finally {
               MemoryUtil.memFree(var5);
            }
         }

         if (var2 != null && this.fAtFiKACXW[var1] != 0) {
            int var18 = this.fOivFAFPTd[var1];
            CrSrKpLGkb.NUQDYBKAcx var6 = this.flagsMap[var1];
            boolean var7 = var6 != null && var6.bytes() >= var18 * 4L;
            ByteBuffer var8 = var7 ? var6.map() : MemoryUtil.memAlloc(Math.max(4, var18 * 4));

            try {
               if (!var7) {
                  CrSrKpLGkb.read(this.fAtFiKACXW[var1], 0L, var8.limit(var18 * 4));
               }

               if (this.fUPXqLQtRg.length < var18) {
                  this.fUPXqLQtRg = new Object[var18 * 2];
                  this.fiFGlrbxKY = new boolean[var18 * 2];
               }

               int var9 = 0;

               for (int var10 = 0; var10 < var18; var10++) {
                  if (var2[var10] != null) {
                     this.fUPXqLQtRg[var9] = var2[var10];
                     this.fiFGlrbxKY[var9++] = var8.getInt(var10 * 4) != 0;
                  }
               }

               this.fOivFAFPTd[var1] = 0;
               this.fjRThhBFiN = var9;
            } finally {
               if (!var7) {
                  MemoryUtil.memFree(var8);
               }
            }
         }
      }
   }

   private void mMMUCLTxnc(ByteBuffer var1) {
      this.fWBkjnoZjG = var1.getInt(20);
      int var2 = var1.getInt(28);
      this.fNyPrDEDem = var2 + var1.getInt(52);
      this.flUJxoPXvV[0] = var1.getInt(36);
      this.flUJxoPXvV[1] = var1.getInt(40);
      this.flUJxoPXvV[2] = var1.getInt(44);
      this.flUJxoPXvV[3] = var1.getInt(48);
      if (this.fWBkjnoZjG > this.flhErIOeHJ * 0.9 && this.flhErIOeHJ < 16777216) {
         int var3 = this.flhErIOeHJ;

         while (var3 < this.fWBkjnoZjG * 1.5 && var3 < 16777216) {
            var3 *= 2;
         }

         this.fWjmguVuFH.add(new Object[]{this.fHTmpVGBEh, this.fQvNNJZsin + 3L + 2L});
         this.flhErIOeHJ = Math.min(var3, 16777216);
         this.fHTmpVGBEh = mmHOfvPWwV(this.flhErIOeHJ);
         SGVulkanite.LOGGER.info("SGVK D0214 {} {}", this.fWBkjnoZjG, this.flhErIOeHJ);
      }

      if (var2 > this.fdjIHpfUue * 0.9 && this.fdjIHpfUue < 8388608) {
         int var4 = this.fdjIHpfUue;

         while (var4 < var2 * 1.5 && var4 < 8388608) {
            var4 *= 2;
         }

         this.fWjmguVuFH.add(new Object[]{this.fjdnmaRmyf, this.fQvNNJZsin + 3L + 2L});
         this.fWjmguVuFH.add(new Object[]{this.fvTbAmwEOh, this.fQvNNJZsin + 3L + 2L});
         this.fdjIHpfUue = Math.min(var4, 8388608);
         this.fjdnmaRmyf = CrSrKpLGkb.buffer(this.fdjIHpfUue * 16L, 35050);
         this.fvTbAmwEOh = CrSrKpLGkb.buffer(this.fdjIHpfUue * 4L, 35050);
      }
   }

   @Override
   public boolean cullEarly(
      List<CvRHpTQXHG.NbQyEZYGHw> var1,
      List<GpuBuffer> var2,
      boolean var3,
      int var4,
      boolean var5,
      Matrix4fc var6,
      double var7,
      double var9,
      double var11,
      int var13,
      int var14,
      long var15
   ) {
      if (var1.isEmpty()) {
         return false;
      }

      this.fQvNNJZsin++;
      this.mskomSVbUR();
      this.fJoUXfjoEZ = false;
      this.mkdfRRAhwQ(var13, var14);
      int var17 = (int)(this.fQvNNJZsin % 3L);
      if (this.fKfuMGVUag[var17] == 0L) {
         this.fKfuMGVUag[var17] = -1L;
      }

      this.mWnfaElRnu(var17);
      this.fTQkoPRmmJ.set(var6);
      this.fDasazwBZw = var3;
      this.fgwOASkALN = var4;
      this.fillokaEpV = var5;
      this.fxbfdssOiT = var7;
      this.fHuJoiRCBf = var9;
      this.fURSxrUmxw = var11;
      int var18 = var2.size();
      if (var18 > 256) {
         return false;
      }

      int var19 = var1.size();
      boolean var20 = var15 >= 0L
         && this.fKfuMGVUag[var17] == var15
         && this.fELfNLHEWT[var17] == var3
         && this.ffDKtCCoWx[var17] != null
         && this.ffDKtCCoWx[var17].length == var18
         && this.fcreTdsDFM[var17] != 0;
      int[] var21;
      int[] var22;
      int[] var23;
      if (var20) {
         var21 = this.fAFiXixHLm[var17];
         var22 = this.ffDKtCCoWx[var17];
         var23 = this.fkjKhqBUwB[var17];
      } else {
         var21 = new int[var18];

         for (CvRHpTQXHG.NbQyEZYGHw var25 : var1) {
            var21[var25.arena()]++;
         }

         var22 = new int[var18];
         var23 = new int[var18];
      }

      long var38 = 0L;

      for (int var26 = 0; var26 < var18; var26++) {
         if (!var20) {
            var22[var26] = (int)var38;
         }

         var38 += (var21[var26] * 32L + 256L - 1L) / 256L * 256L;
      }

      if (this.fcreTdsDFM[var17] == 0 || this.fLfjwmFjWQ[var17] < Math.max(var38, 32L)) {
         if (this.fcreTdsDFM[var17] != 0) {
            this.fWjmguVuFH.add(new Object[]{this.fcreTdsDFM[var17], this.fQvNNJZsin + 3L + 2L});
         }

         this.fLfjwmFjWQ[var17] = Math.max(var38 * 2L, 65536L);
         this.fcreTdsDFM[var17] = CrSrKpLGkb.buffer(this.fLfjwmFjWQ[var17], 35048);
         var20 = false;
         Arrays.fill(var23, 0);
      }

      if (this.fAtFiKACXW[var17] == 0 || this.fHRwAPpaGW[var17] < var19 * 4L) {
         if (this.fAtFiKACXW[var17] != 0) {
            this.fWjmguVuFH.add(new Object[]{this.fAtFiKACXW[var17], this.fQvNNJZsin + 3L + 2L});
         }

         this.fHRwAPpaGW[var17] = Math.max(var19 * 8L, 16384L);
         this.fAtFiKACXW[var17] = CrSrKpLGkb.buffer(this.fHRwAPpaGW[var17], 35049);
         if (this.flagsMap[var17] != null) {
            this.fWjmguVuFH.add(new Object[]{this.flagsMap[var17].id(), this.fQvNNJZsin + 3L + 2L});
         }

         this.flagsMap[var17] = CrSrKpLGkb.mapped(this.fHRwAPpaGW[var17]);
      }

      Object[] var39 = this.fnKbBnSdCa[var17];
      if (var39 == null || var39.length < var19) {
         var39 = new Object[Math.max(var19 * 2, 1024)];
         this.fnKbBnSdCa[var17] = var39;
         var20 = false;
         Arrays.fill(var23, 0);
      }

      this.fOivFAFPTd[var17] = var19;
      if (!var20) {
         ByteBuffer var27 = MemoryUtil.memCalloc((int)Math.max(var38, 32L));

         try {
            int[] var28 = new int[var18];

            for (int var29 = 0; var29 < var19; var29++) {
               CvRHpTQXHG.NbQyEZYGHw var30 = (CvRHpTQXHG.NbQyEZYGHw)var1.get(var29);
               int var31 = var30.arena();
               int var32 = var22[var31] + var28[var31]++ * 32;
               int var33 = var3 ? var30.count() : var30.count() / 2;
               int var34 = Integer.numberOfTrailingZeros(Math.max(1, var30.width() >> 5));
               var27.putInt(var32, var30.offset() * 2)
                  .putInt(var32 + 4, var33)
                  .putInt(var32 + 8, var23[var31])
                  .putInt(var32 + 12, var30.owner() == CvRHpTQXHG.GHOST ? var29 | -2147483648 : var29)
                  .putInt(var32 + 16, var30.ox())
                  .putInt(var32 + 20, var30.oz())
                  .putInt(var32 + 24, var34 | var30.packY())
                  .putInt(var32 + 28, var3 && var30.boxes() >= 0 ? var30.boxes() * 2 : -1);
               var23[var31] += var33 + 63 >> 6;
               var39[var29] = var30.owner();
            }

            CrSrKpLGkb.write(this.fcreTdsDFM[var17], 0L, var27);
         } finally {
            MemoryUtil.memFree(var27);
         }

         this.fKfuMGVUag[var17] = var15;
         this.fELfNLHEWT[var17] = var3;
         this.fAFiXixHLm[var17] = var21;
         this.ffDKtCCoWx[var17] = var22;
         this.fkjKhqBUwB[var17] = var23;
      }

      this.mYOsYMGUZc();
      int[] var40 = new int[var18];
      int var41 = 0;

      for (int var42 = 0; var42 < var18; var42++) {
         var40[var42] = var41;
         var41 += var23[var42];
      }

      this.fCzVcrmpoq = var41;
      if (var41 > this.fOoIdgOaXN) {
         this.fWjmguVuFH.add(new Object[]{this.frlGUYIZLd, this.fQvNNJZsin + 3L + 2L});
         this.fWjmguVuFH.add(new Object[]{this.fONYcLLftK, this.fQvNNJZsin + 3L + 2L});

         while (this.fOoIdgOaXN < var41) {
            this.fOoIdgOaXN *= 2;
         }

         this.frlGUYIZLd = CrSrKpLGkb.buffer(this.fOoIdgOaXN * 4L, 35050);
         this.fONYcLLftK = CrSrKpLGkb.buffer(this.fOoIdgOaXN * 8L, 35050);
      }

      int[] var43 = new int[var18];

      for (int var44 = 0; var44 < var18; var44++) {
         var43[var44] = mtqwrBPysq((GpuBuffer)var2.get(var44));
      }

      this.fCAsMAKHLa = var43;
      this.fCihjyDfxp = var22;
      this.fYRAaDlBAI = var21;
      this.fGSneXeuTp = var23;
      this.fOsJdqxuWy = var40;
      this.fQSkkqoyGo = var18;
      int var45 = mtqwrBPysq(this.fkjsgapluS);
      int var46 = this.fbCaAWZYri[(int)(this.fQvNNJZsin + 1L & 1L)];
      CrSrKpLGkb.barrier();
      CrSrKpLGkb.write(var45, 0L, new int[]{0, 1, 0, 0, 0, 0, Math.min(this.flhErIOeHJ, this.fAeREzxama), 0, this.fdjIHpfUue, 0, 0, 0, 0, 0});
      CrSrKpLGkb.zero(this.fqFIIsYnki, 0L, -1L);
      CrSrKpLGkb.write(mtqwrBPysq(this.ffzecTMoAB), 0L, new int[]{0, 1, 0, 0, 0});
      CrSrKpLGkb.zero(mtqwrBPysq(this.fLCoQstggf), 0L, -1L);
      CrSrKpLGkb.zero(this.fAtFiKACXW[var17], 0L, -1L);
      CrSrKpLGkb.barrier();
      CWMLfxCjFb var47 = CWMLfxCjFb.get();
      if (var47 != null) {
         var47.mark("cull setup");
      }

      this.ffNnoyQGjF.use();

      for (int var48 = 0; var48 < var18; var48++) {
         if (var21[var48] != 0) {
            this.mHJhtcKOhQ(var48, var46, 0);
            int var49 = (var23[var48] + 63) / 64;
            CrSrKpLGkb.dispatch(Math.min(var49, 65535), (var49 + 65534) / 65535);
         }
      }

      CrSrKpLGkb.barrier();
      if (var47 != null) {
         var47.mark("group cull");
      }

      this.fHrErPXzmq = false;
      if (this.meshEarly && this.mmsLuVUiQq(var23)) {
         this.fHrErPXzmq = true;
         this.fmqQpQRSjp = var46;
         CrSrKpLGkb.zero(mtqwrBPysq(this.fSOUqoUcaD), 0L, -1L);
      } else {
         this.mmhDGgDFfd(var46, 0);
         this.mArEOHMvLQ(var45, mtqwrBPysq(this.fSOUqoUcaD));
         if (var47 != null) {
            var47.mark("quad cull");
         }
      }

      CrSrKpLGkb.forgetProgram();
      return true;
   }

   private boolean mhEtdShNeB() {
      try {
         if (this.meshArgs == null) {
            this.meshArgs = program("mesh_args.comp");
         }

         if (this.meshUsed == null) {
            this.meshUsed = program("mesh_used.comp");
         }

         return true;
      } catch (RuntimeException var2) {
         CZnSWhZpSJ.fail("mesh_args.comp / mesh_used.comp", var2);
         return false;
      }
   }

   private boolean mmsLuVUiQq(int[] var1) {
      int var2 = 1;

      for (int var3 = 0; var3 < this.fQSkkqoyGo; var3++) {
         var2 = Math.max(var2, var1[var3]);
      }

      return this.fMVYOGTRvo.mrJUpLgJZJ(this.fQSkkqoyGo, var2, 0);
   }

   public void meshMasks(GpuBuffer var1) {
      Integer var2 = CrSrKpLGkb.handle(var1);
      this.fhlHiCImPD = var2 == null ? 0 : var2;
   }

   public boolean prepareStillMesh() {
      this.fGLyrMKaSO = this.fxqAQBRJFW.mrJUpLgJZJ(1, (this.flhErIOeHJ + 15) / 16, 1);
      CrSrKpLGkb.forgetProgram();
      return this.fGLyrMKaSO;
   }

   public void drawListMesh(boolean var1, boolean var2, @Nullable Map<String, Integer> var3) {
      CcVpabWKIp.NgbWvrbXXA var4 = var2 ? this.fNUmRKGZSC : this.fxqAQBRJFW;
      if (var2 ? this.fXleWqLqWi : this.fGLyrMKaSO) {
         if (CZnSWhZpSJ.use(var1, true, var3) != 0) {
            if (var2) {
               this.fXleWqLqWi = false;
               CZnSWhZpSJ.lateDrawn++;
            } else {
               this.fGLyrMKaSO = false;
               CZnSWhZpSJ.stillDrawn++;
            }

            GL43C.glUniform4ui(CZnSWhZpSJ.listAt(var1), var2 ? 1 : 0, 0, 0, 0);
            GL43C.glBindBuffer(36671, var4.fGbXMijwgJ);
            CrSrKpLGkb.bind(2, mtqwrBPysq(this.fHTmpVGBEh), 0L, -1L);
            CrSrKpLGkb.bind(3, mtqwrBPysq(this.fkjsgapluS), 0L, -1L);
            CrSrKpLGkb.bind(9, this.fhlHiCImPD, 0L, -1L);
            CrSrKpLGkb.bind(12, mtqwrBPysq(this.ffzecTMoAB), 0L, -1L);
            CZnSWhZpSJ.draw(0L, var4.fhGChZQGqB);
         }
      }
   }

   public boolean meshPending() {
      return this.fHrErPXzmq;
   }

   public boolean lateMeshReady() {
      return this.fXleWqLqWi;
   }

   public void drawEarlyMesh(boolean var1, @Nullable Map<String, Integer> var2) {
      if (this.fHrErPXzmq && CZnSWhZpSJ.use(var1, false, var2) != 0) {
         int var3 = CZnSWhZpSJ.countsAt(var1);
         int var4 = CZnSWhZpSJ.regionAt(var1);
         int var5 = (int)(this.fQvNNJZsin % 3L);
         GL43C.glBindBuffer(36671, this.fMVYOGTRvo.fGbXMijwgJ);
         CrSrKpLGkb.bind(2, mtqwrBPysq(this.fHTmpVGBEh), 0L, -1L);
         CrSrKpLGkb.bind(3, mtqwrBPysq(this.fkjsgapluS), 0L, -1L);
         CrSrKpLGkb.bind(4, this.fjdnmaRmyf, 0L, -1L);
         CrSrKpLGkb.bind(5, this.fvTbAmwEOh, 0L, -1L);
         CrSrKpLGkb.bind(6, this.fAtFiKACXW[var5], 0L, -1L);
         CrSrKpLGkb.bind(7, this.fmqQpQRSjp, 0L, -1L);
         CrSrKpLGkb.bind(8, this.fqOXnTdpbe, 0L, -1L);
         CrSrKpLGkb.bind(9, this.fhlHiCImPD, 0L, -1L);
         CrSrKpLGkb.bind(10, this.fONYcLLftK, 0L, -1L);
         CrSrKpLGkb.bind(11, this.fqFIIsYnki, 0L, -1L);
         int var6 = CZnSWhZpSJ.commandBytes();

         for (int var7 = 0; var7 < this.fQSkkqoyGo; var7++) {
            if (this.fYRAaDlBAI[var7] != 0) {
               CrSrKpLGkb.bind(0, this.fCAsMAKHLa[var7], 0L, -1L);
               CrSrKpLGkb.bind(1, this.fcreTdsDFM[var5], this.fCihjyDfxp[var7], this.fYRAaDlBAI[var7] * 32L);
               GL43C.glUniform4ui(var3, this.fYRAaDlBAI[var7], this.fGSneXeuTp[var7], 0, var7);
               GL43C.glUniform4ui(var4, this.fOsJdqxuWy[var7], 0, 0, 0);
               CZnSWhZpSJ.draw((long)var7 * this.fMVYOGTRvo.fhGChZQGqB * var6, this.fMVYOGTRvo.fhGChZQGqB);
            }
         }
      }
   }

   public void afterEarlyMesh() {
      if (this.fHrErPXzmq) {
         this.fHrErPXzmq = false;
         CrSrKpLGkb.barrier();
         this.meshUsed.use();
         CrSrKpLGkb.bind(0, mtqwrBPysq(this.fkjsgapluS), 0L, -1L);
         CrSrKpLGkb.dispatch(1, 1);
         this.mArEOHMvLQ(mtqwrBPysq(this.fkjsgapluS), mtqwrBPysq(this.fSOUqoUcaD));
         CrSrKpLGkb.forgetProgram();
      }
   }

   private void mYOsYMGUZc() {
      ByteBuffer var1 = MemoryUtil.memCalloc(368);

      try {
         int var2 = (int)Math.floor(this.fxbfdssOiT);
         int var3 = (int)Math.floor(this.fHuJoiRCBf);
         int var4 = (int)Math.floor(this.fURSxrUmxw);
         int var5 = (int)Math.floor(this.fZpIPgnAyM);
         int var6 = (int)Math.floor(this.fwIeJGcfZR);
         int var7 = (int)Math.floor(this.fAdVCqAaoC);
         this.fTQkoPRmmJ.get(0, var1);
         this.fsdVnEwLvc.get(64, var1);
         var1.putInt(128, var2).putInt(132, var3).putInt(136, var4).putInt(140, 0);
         var1.putFloat(144, (float)(this.fxbfdssOiT - var2))
            .putFloat(148, (float)(this.fHuJoiRCBf - var3))
            .putFloat(152, (float)(this.fURSxrUmxw - var4))
            .putFloat(156, 0.0F);
         var1.putInt(160, var5).putInt(164, var6).putInt(168, var7).putInt(172, 0);
         var1.putFloat(176, (float)(this.fZpIPgnAyM - var5))
            .putFloat(180, (float)(this.fwIeJGcfZR - var6))
            .putFloat(184, (float)(this.fAdVCqAaoC - var7))
            .putFloat(188, 0.0F);
         var1.putFloat(192, this.ffVoJujwIj).putFloat(196, this.fzNcnPMYeV).putFloat(200, this.levels).putFloat(204, this.fhFQQKbqbm ? 1.0F : 0.0F);
         var1.putInt(208, this.fgwOASkALN)
            .putInt(212, this.fDasazwBZw ? 1 : 0)
            .putInt(216, this.fillokaEpV ? 1 : 0)
            .putInt(220, CvRHpTQXHG.bothSides(this.fxbfdssOiT, this.fHuJoiRCBf, this.fURSxrUmxw) ? 512 : 0);
         CtBWPsvyVS.high(this.fTQkoPRmmJ).get(224, var1);
         CtBWPsvyVS.high(this.fsdVnEwLvc).get(288, var1);
         var1.putFloat(352, CyirrmtdLu.mDETAOOocU()).putFloat(356, CyirrmtdLu.mhNfTqseDV()).putFloat(360, CyirrmtdLu.mjHpczyPia(this.fHuJoiRCBf));
         CrSrKpLGkb.write(this.fqOXnTdpbe, 0L, var1);
      } finally {
         MemoryUtil.memFree(var1);
      }
   }

   private void mHJhtcKOhQ(int var1, int var2, int var3) {
      int var4 = (int)(this.fQvNNJZsin % 3L);
      CrSrKpLGkb.bind(0, this.fCAsMAKHLa[var1], 0L, -1L);
      CrSrKpLGkb.bind(1, this.fcreTdsDFM[var4], this.fCihjyDfxp[var1], this.fYRAaDlBAI[var1] * 32L);
      CrSrKpLGkb.bind(2, mtqwrBPysq(this.fkjsgapluS), 0L, -1L);
      CrSrKpLGkb.bind(3, var2, 0L, -1L);
      CrSrKpLGkb.bind(4, this.fqOXnTdpbe, 0L, -1L);
      CrSrKpLGkb.bind(5, this.fONYcLLftK, 0L, -1L);
      CrSrKpLGkb.bind(6, this.frlGUYIZLd, 0L, -1L);
      CrSrKpLGkb.bind(7, this.fqFIIsYnki, 0L, -1L);
      this.ffNnoyQGjF.push(this.fYRAaDlBAI[var1], this.fGSneXeuTp[var1], var3, var1, this.fOsJdqxuWy[var1], 0, 0, 0);
   }

   private void metkjunthm(int var1, int var2) {
      CrSrKpLGkb.barrier();
      this.fUgjpoDHgH.use();
      CrSrKpLGkb.bind(0, this.fqFIIsYnki, 0L, -1L);
      CrSrKpLGkb.bind(1, this.fXILUrOHxG, 0L, -1L);
      this.fUgjpoDHgH.push(this.fQSkkqoyGo, var1, var2, 0);
      CrSrKpLGkb.dispatch((this.fQSkkqoyGo + 63) / 64, 1);
      CrSrKpLGkb.barrier();
   }

   private void mmhDGgDFfd(int var1, int var2) {
      this.metkjunthm(0, 4);
      this.ftsahWTaVP.use();
      int var3 = (int)(this.fQvNNJZsin % 3L);

      for (int var4 = 0; var4 < this.fQSkkqoyGo; var4++) {
         if (this.fYRAaDlBAI[var4] != 0) {
            CrSrKpLGkb.bind(0, this.fCAsMAKHLa[var4], 0L, -1L);
            CrSrKpLGkb.bind(1, this.fcreTdsDFM[var3], this.fCihjyDfxp[var4], this.fYRAaDlBAI[var4] * 32L);
            CrSrKpLGkb.bind(2, mtqwrBPysq(this.fHTmpVGBEh), 0L, -1L);
            CrSrKpLGkb.bind(3, mtqwrBPysq(this.fkjsgapluS), 0L, -1L);
            CrSrKpLGkb.bind(4, this.fjdnmaRmyf, 0L, -1L);
            CrSrKpLGkb.bind(5, this.fvTbAmwEOh, 0L, -1L);
            CrSrKpLGkb.bind(6, this.fAtFiKACXW[var3], 0L, -1L);
            CrSrKpLGkb.bind(7, var1, 0L, -1L);
            CrSrKpLGkb.bind(8, this.fqOXnTdpbe, 0L, -1L);
            CrSrKpLGkb.bind(9, mtqwrBPysq(this.ffzecTMoAB), 0L, -1L);
            CrSrKpLGkb.bind(10, this.fONYcLLftK, 0L, -1L);
            CrSrKpLGkb.bind(11, this.fqFIIsYnki, 0L, -1L);
            this.ftsahWTaVP.push(this.fYRAaDlBAI[var4], this.fGSneXeuTp[var4], var2, var4, this.fOsJdqxuWy[var4], CtBWPsvyVS.dropSmall, 0, 0);
            CrSrKpLGkb.dispatchIndirect(this.fXILUrOHxG, var4 * 12L);
         }
      }

      CrSrKpLGkb.barrier();
   }

   private void mArEOHMvLQ(int var1, int var2) {
      CrSrKpLGkb.barrier();
      this.ftYDFLDhrn.use();
      CrSrKpLGkb.bind(0, var1, 0L, -1L);
      CrSrKpLGkb.bind(1, var2, 0L, -1L);
      this.ftYDFLDhrn.push(this.drawCommands(), 262144, 0, 0);
      CrSrKpLGkb.dispatch((this.drawCommands() + 63) / 64, 1);
      CrSrKpLGkb.barrier();
   }

   public void cullLateVoxy(GpuTextureView var1, int var2, Matrix4fc var3, @Nullable Matrix4fc var4, boolean var5) {
      this.fcSQmfRKkj = var2;
      var3.get(this.fHtrgnGUZi);
      if (var4 != null) {
         var4.get(this.fcbJjxEjhm);
      }

      this.fHBqeukMar = (var5 ? 1 : 0) | (var4 != null ? 2 : 0);

      try {
         this.cullLate(var1);
      } finally {
         this.fcSQmfRKkj = 0;
      }
   }

   @Override
   public void cullLate(GpuTextureView var1) {
      int var2 = (int)(this.fQvNNJZsin % 3L);
      int var3 = this.fbCaAWZYri[(int)(this.fQvNNJZsin & 1L)];
      if (var1.getWidth(0) == this.ffVoJujwIj && var1.getHeight(0) == this.fzNcnPMYeV) {
         int var4 = mtqwrBPysq(this.fkjsgapluS);
         int var5 = mtqwrBPysq(this.ffzecTMoAB);
         CrSrKpLGkb.barrier();
         CUbLKSIWTX.Frame var6 = CUbLKSIWTX.current;
         boolean var7 = var6 != null && var6.detached();
         boolean var8 = var7 && this.fhFQQKbqbm && this.fCkdylXtpX && CUbLKSIWTX.fcFhRqPyil;
         boolean var9 = var7 && !var8;
         if (var8) {
            CrSrKpLGkb.copy(this.fbCaAWZYri[(int)(this.fQvNNJZsin + 1L & 1L)], 0L, var3, 0L, this.fLjOpoygPY);
            CrSrKpLGkb.barrier();
         } else if (!var9) {
            int var10 = this.ffVoJujwIj + 1 >> 1;
            int var11 = this.fzNcnPMYeV + 1 >> 1;
            CrSrKpLGkb.NyfyqvTKvY var12 = this.fuAZAPpLjf;
            if (this.fcSQmfRKkj != 0) {
               if (this.fromVoxy == null) {
                  this.fromVoxy = program("hiz_depth_voxy.comp");
                  this.fKxUNJwqYN = GL43C.glGetUniformLocation(this.fromVoxy.id(), "ToCull");
                  this.fmWVyJoaAY = GL43C.glGetUniformLocation(this.fromVoxy.id(), "VanillaToCull");
                  this.flpKtBdevP = GL43C.glGetUniformLocation(this.fromVoxy.id(), "Flags");
               }

               var12 = this.fromVoxy;
            }

            var12.use();
            if (this.fcSQmfRKkj != 0) {
               GL43C.glUniformMatrix4fv(this.fKxUNJwqYN, false, this.fHtrgnGUZi);
               GL43C.glUniformMatrix4fv(this.fmWVyJoaAY, false, this.fcbJjxEjhm);
               GL43C.glUniform1i(this.flpKtBdevP, this.fHBqeukMar);
               GlStateManager._activeTexture(33986);
               GlStateManager._bindTexture(0);
               GL43C.glBindTexture(3553, this.fcSQmfRKkj);
               GL43C.glBindSampler(2, this.sampler);
            }

            CrSrKpLGkb.bind(0, var3, 0L, -1L);
            GlStateManager._activeTexture(33985);
            GlStateManager._bindTexture(0);
            GlStateManager._bindTexture(((GlTextureView)var1).texture().glId());
            GL43C.glBindSampler(1, this.sampler);
            var12.push(0, var10, var11, 0, this.ffVoJujwIj, this.fzNcnPMYeV, 0, 0);
            CrSrKpLGkb.dispatch(var10 + 7 >> 3, var11 + 7 >> 3);
            GL43C.glBindSampler(1, 0);
            if (this.fcSQmfRKkj != 0) {
               GL43C.glBindSampler(2, 0);
               GlStateManager._activeTexture(33986);
               GL43C.glBindTexture(3553, 0);
            }

            GlStateManager._activeTexture(33984);
            CrSrKpLGkb.barrier();
            int var13 = 0;
            if (CtBWPsvyVS.REDUCE5) {
               this.fmqzpkUrbY.use();
               CrSrKpLGkb.bind(0, var3, 0L, -1L);
               int var14 = 1;

               while (var14 < this.levels) {
                  int var15 = Math.min(5, this.levels - var14);
                  int[] var16 = new int[24];
                  var16[0] = var13;
                  var16[1] = var10;
                  var16[2] = var11;
                  var16[3] = var15;
                  int var17 = var13 + var10 * var11;
                  int var18 = var10;
                  int var19 = var11;

                  for (int var20 = 0; var20 < var15; var20++) {
                     var18 = var18 + 1 >> 1;
                     var19 = var19 + 1 >> 1;
                     var16[4 + var20 * 4] = var17;
                     var16[5 + var20 * 4] = var18;
                     var16[6 + var20 * 4] = var19;
                     var17 += var18 * var19;
                  }

                  this.fmqzpkUrbY.push(var16);
                  CrSrKpLGkb.dispatch((var10 + 1 >> 1) + 15 >> 4, (var11 + 1 >> 1) + 15 >> 4);
                  CrSrKpLGkb.barrier();
                  var13 = var16[4 + (var15 - 1) * 4];
                  var10 = var18;
                  var11 = var19;
                  var14 += var15;
               }
            } else {
               this.fKlBvmKOpS.use();
               CrSrKpLGkb.bind(0, var3, 0L, -1L);

               for (int var25 = 2; var25 <= this.levels; var25++) {
                  int var26 = var10 + 1 >> 1;
                  int var27 = var11 + 1 >> 1;
                  int var28 = var13 + var10 * var11;
                  this.fKlBvmKOpS.push(var13, var10, var11, 0, var28, var26, var27, 0);
                  CrSrKpLGkb.dispatch(var26 + 7 >> 3, var27 + 7 >> 3);
                  CrSrKpLGkb.barrier();
                  var13 = var28;
                  var10 = var26;
                  var11 = var27;
               }
            }
         }

         this.fJoUXfjoEZ = true;
         CWMLfxCjFb var21 = CWMLfxCjFb.get();
         if (var21 != null) {
            var21.mark("depth pyramid");
         }

         CrSrKpLGkb.copy(var4, 0L, var5, 8L, 4L);
         CrSrKpLGkb.barrier();
         this.fAHjYNHAvO.use();
         CrSrKpLGkb.bind(0, var4, 0L, -1L);
         CrSrKpLGkb.bind(1, this.fHYqijEakK, 0L, -1L);
         CrSrKpLGkb.dispatch(1, 1);
         CrSrKpLGkb.barrier();
         this.fTLRFIYoAw.use();
         CrSrKpLGkb.bind(0, this.fjdnmaRmyf, 0L, -1L);
         CrSrKpLGkb.bind(1, this.fvTbAmwEOh, 0L, -1L);
         CrSrKpLGkb.bind(2, mtqwrBPysq(this.fHTmpVGBEh), 0L, -1L);
         CrSrKpLGkb.bind(3, var4, 0L, -1L);
         CrSrKpLGkb.bind(4, var5, 0L, -1L);
         CrSrKpLGkb.bind(5, this.fAtFiKACXW[var2], 0L, -1L);
         CrSrKpLGkb.bind(6, var3, 0L, -1L);
         CrSrKpLGkb.bind(7, this.fqOXnTdpbe, 0L, -1L);
         CrSrKpLGkb.dispatchIndirect(this.fHYqijEakK, 0L);
         CrSrKpLGkb.barrier();
         if (this.fDasazwBZw && this.fillokaEpV) {
            CrSrKpLGkb.zero(this.fqFIIsYnki, 0L, 1024L);
            CrSrKpLGkb.barrier();
            this.metkjunthm(256, 64);
            this.ffNnoyQGjF.use();

            for (int var22 = 0; var22 < this.fQSkkqoyGo; var22++) {
               if (this.fYRAaDlBAI[var22] != 0) {
                  this.mHJhtcKOhQ(var22, var3, 1);
                  CrSrKpLGkb.dispatchIndirect(this.fXILUrOHxG, var22 * 12L);
               }
            }

            CrSrKpLGkb.barrier();
            this.mmhDGgDFfd(var3, 1);
         }

         this.mArEOHMvLQ(var5, mtqwrBPysq(this.fLCoQstggf));
         this.fXleWqLqWi = this.meshLate && this.fNUmRKGZSC.mrJUpLgJZJ(1, (this.flhErIOeHJ + 15) / 16, 2);
         CrSrKpLGkb.NUQDYBKAcx var23 = this.readbackMap[var2];
         CrSrKpLGkb.copy(var4, 0L, var23 != null ? var23.id() : this.fhnPDPXSwm[var2], 0L, 56L);
         CrSrKpLGkb.NUQDYBKAcx var24 = this.flagsMap[var2];
         if (var24 != null && this.fOivFAFPTd[var2] > 0 && var24.bytes() >= this.fOivFAFPTd[var2] * 4L) {
            CrSrKpLGkb.copy(this.fAtFiKACXW[var2], 0L, var24.id(), 0L, this.fOivFAFPTd[var2] * 4L);
         }

         if (this.flhBXprofJ[var2] != 0L) {
            GL43C.glDeleteSync(this.flhBXprofJ[var2]);
         }

         this.flhBXprofJ[var2] = GL43C.glFenceSync(37143, 0);
         CrSrKpLGkb.forgetProgram();
         if (var7) {
            this.fhFQQKbqbm = var8;
         } else {
            this.fCkdylXtpX = var6 != null;
            this.fhFQQKbqbm = true;
            this.fsdVnEwLvc.set(this.fTQkoPRmmJ);
            this.fZpIPgnAyM = this.fxbfdssOiT;
            this.fwIeJGcfZR = this.fHuJoiRCBf;
            this.fAdVCqAaoC = this.fURSxrUmxw;
         }
      } else {
         this.fhFQQKbqbm = false;
      }
   }

   @Override
   public int[] lastWater() {
      return new int[]{this.fPhzmpvpfD, this.faRiEsTAtT};
   }

   @Override
   public boolean cullWater(GpuBuffer var1, int[][] var2, int var3, int var4, int var5, int var6, List<GpuBuffer> var7, boolean var8) {
      if (var2.length == 0) {
         return false;
      }

      if (this.waterCull == null) {
         this.waterCull = program("water_cull.comp");
         this.waterScan = program("water_scan.comp");
      }

      if (this.fNUuenWDQA == 0 || this.fONgMiixBu < var3 * 4L) {
         if (this.fNUuenWDQA != 0) {
            this.fWjmguVuFH.add(new Object[]{this.fNUuenWDQA, this.fQvNNJZsin + 3L + 2L});
         }

         this.fONgMiixBu = Math.max(4096L, var3 * 8L);
         this.fNUuenWDQA = CrSrKpLGkb.buffer(this.fONgMiixBu, 35050);
      }

      if (this.fqwbkHPYbc == 0 || this.fpPzcgciSi < var5 * 4L) {
         if (this.fqwbkHPYbc != 0) {
            this.fWjmguVuFH.add(new Object[]{this.fqwbkHPYbc, this.fQvNNJZsin + 3L + 2L});
         }

         this.fpPzcgciSi = Math.max(4096L, var5 * 8L);
         this.fqwbkHPYbc = CrSrKpLGkb.buffer(this.fpPzcgciSi, 35050);
      }

      if (this.waterOut == null || this.waterOut.size() < var4 * 4L) {
         if (this.waterOut != null) {
            this.fWjmguVuFH.add(new Object[]{this.waterOut, this.fQvNNJZsin + 3L + 2L});
         }

         this.waterOut = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite water refs kept", 392, Math.max(131072L, var4 * 8L));
      }

      if (this.waterArgs == null || this.waterArgs.size() < var6 * 20L + 4L) {
         if (this.waterArgs != null) {
            this.fWjmguVuFH.add(new Object[]{this.waterArgs, this.fQvNNJZsin + 3L + 2L});
         }

         this.waterArgs = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite water draw args", 776, Math.max(1024L, var6 * 2L * 20L + 4L));
      }

      if (this.fZYhCkZWhk == 0) {
         this.waterReadbackMap = CrSrKpLGkb.mapped(16L);
         this.fZYhCkZWhk = this.waterReadbackMap != null ? this.waterReadbackMap.id() : CrSrKpLGkb.buffer(16L, 35041);
         CrSrKpLGkb.zero(this.fZYhCkZWhk, 0L, -1L);
      } else if (this.fbLvQJBoBD != 0L && GL43C.glClientWaitSync(this.fbLvQJBoBD, 0, 0L) != 37147) {
         if (this.waterReadbackMap != null) {
            this.fPhzmpvpfD = this.waterReadbackMap.map().getInt(0);
         } else {
            ByteBuffer var9 = MemoryUtil.memAlloc(4);
            CrSrKpLGkb.read(this.fZYhCkZWhk, 0L, var9);
            this.fPhzmpvpfD = var9.getInt(0);
            MemoryUtil.memFree(var9);
         }
      }

      this.faRiEsTAtT = var3;
      int var20 = this.fbCaAWZYri[(int)(this.fQvNNJZsin & 1L)];
      boolean var10 = var8 && var20 != 0 && this.fJoUXfjoEZ;
      int var11 = mtqwrBPysq(var1);
      int var12 = mtqwrBPysq(this.waterOut);
      int var13 = mtqwrBPysq(this.waterArgs);
      CrSrKpLGkb.zero(var13, var6 * 20L, 4L);
      CrSrKpLGkb.barrier();

      for (int var14 = 0; var14 < 2; var14++) {
         this.waterCull.use();
         CrSrKpLGkb.bind(1, var11, 0L, -1L);
         CrSrKpLGkb.bind(2, this.fNUuenWDQA, 0L, -1L);
         CrSrKpLGkb.bind(3, this.fqwbkHPYbc, 0L, -1L);
         CrSrKpLGkb.bind(4, var12, 0L, -1L);
         CrSrKpLGkb.bind(5, var10 ? var20 : this.fqwbkHPYbc, 0L, -1L);
         CrSrKpLGkb.bind(6, this.fqOXnTdpbe, 0L, -1L);

         for (int[] var18 : var2) {
            CrSrKpLGkb.bind(0, mtqwrBPysq((GpuBuffer)var7.get(var18[0])), 0L, -1L);
            this.waterCull.push(var18[1], var18[2], var18[3], var18[4], var14, var10 ? 1 : 0, CvRHpTQXHG.waterCullTest, 0);
            int var19 = (var18[2] + 63) / 64;
            CrSrKpLGkb.dispatch(Math.min(var19, 65535), (var19 + 65534) / 65535);
         }

         CrSrKpLGkb.barrier();
         if (var14 == 0) {
            this.waterScan.use();
            CrSrKpLGkb.bind(0, this.fqwbkHPYbc, 0L, -1L);
            CrSrKpLGkb.bind(1, var13, 0L, -1L);

            for (int[] var24 : var2) {
               this.waterScan.push(var24[4], (var24[2] + 63) / 64, var24[5], var24[6], var6 * 5, 0, 0, 0);
               CrSrKpLGkb.dispatch(1, 1);
            }

            CrSrKpLGkb.barrier();
            CrSrKpLGkb.copy(var13, var6 * 20L, this.fZYhCkZWhk, 0L, 4L);
            if (this.fbLvQJBoBD != 0L) {
               GL43C.glDeleteSync(this.fbLvQJBoBD);
            }

            this.fbLvQJBoBD = GL43C.glFenceSync(37143, 0);
         }
      }

      CrSrKpLGkb.forgetProgram();
      return true;
   }

   @Override
   public @Nullable GpuBuffer waterOut() {
      return this.waterOut;
   }

   @Override
   public @Nullable GpuBuffer waterArgs() {
      return this.waterArgs;
   }

   public boolean pyramidBuilt() {
      return this.fJoUXfjoEZ;
   }

   public void bindWater() {
      CrSrKpLGkb.bind(7, this.fbCaAWZYri[(int)(this.fQvNNJZsin & 1L)], 0L, -1L);
      CrSrKpLGkb.bind(8, this.fqOXnTdpbe, 0L, -1L);
   }

   @Override
   public void afterDraw() {
   }

   private void mkdfRRAhwQ(int var1, int var2) {
      if (this.fbCaAWZYri[0] == 0 || var1 != this.ffVoJujwIj || var2 != this.fzNcnPMYeV) {
         for (int var3 = 0; var3 < 2; var3++) {
            if (this.fbCaAWZYri[var3] != 0) {
               this.fWjmguVuFH.add(new Object[]{this.fbCaAWZYri[var3], this.fQvNNJZsin + 3L + 2L});
            }
         }

         long var9 = 0L;
         int var5 = 0;
         int var6 = var1;
         int var7 = var2;

         do {
            var6 = var6 + 1 >> 1;
            var7 = var7 + 1 >> 1;
            var9 += (long)var6 * var7;
            var5++;
         } while (var6 > 1 || var7 > 1);

         this.ffVoJujwIj = var1;
         this.fzNcnPMYeV = var2;
         this.levels = var5;
         this.fhFQQKbqbm = false;
         this.fLjOpoygPY = var9 * 4L;

         for (int var8 = 0; var8 < 2; var8++) {
            this.fbCaAWZYri[var8] = CrSrKpLGkb.buffer(var9 * 4L, 35050);
         }
      }
   }

   private static void meFoajgOCM(Object var0) {
      if (var0 instanceof Integer var1) {
         GL43C.glDeleteBuffers(var1);
      } else if (var0 instanceof GpuBuffer var2) {
         var2.close();
      }
   }

   private void mskomSVbUR() {
      this.fWjmguVuFH.removeIf(var1 -> {
         if ((Long)var1[1] <= this.fQvNNJZsin) {
            meFoajgOCM(var1[0]);
            return true;
         } else {
            return false;
         }
      });
   }

   @Override
   public void close() {
      for (int var1 = 0; var1 < 3; var1++) {
         for (int var5 : new int[]{
            this.fcreTdsDFM[var1],
            this.fAtFiKACXW[var1],
            this.fhnPDPXSwm[var1],
            this.readbackMap[var1] == null ? 0 : this.readbackMap[var1].id(),
            this.flagsMap[var1] == null ? 0 : this.flagsMap[var1].id()
         }) {
            if (var5 != 0) {
               GL43C.glDeleteBuffers(var5);
            }
         }

         if (this.flhBXprofJ[var1] != 0L) {
            GL43C.glDeleteSync(this.flhBXprofJ[var1]);
         }
      }

      this.fWjmguVuFH.forEach(var0 -> meFoajgOCM(var0[0]));
      this.fWjmguVuFH.clear();

      for (CrSrKpLGkb.NyfyqvTKvY var18 : new CrSrKpLGkb.NyfyqvTKvY[]{
         this.ftsahWTaVP,
         this.fTLRFIYoAw,
         this.fuAZAPpLjf,
         this.fKlBvmKOpS,
         this.fmqzpkUrbY,
         this.fAHjYNHAvO,
         this.fUgjpoDHgH,
         this.ffNnoyQGjF,
         this.ftYDFLDhrn
      }) {
         var18.delete();
      }

      if (this.fromVoxy != null) {
         this.fromVoxy.delete();
      }

      if (this.waterCull != null) {
         this.waterCull.delete();
         this.waterScan.delete();
      }

      if (this.fbLvQJBoBD != 0L) {
         GL43C.glDeleteSync(this.fbLvQJBoBD);
      }

      for (Object var19 : new Object[]{this.fNUuenWDQA, this.fqwbkHPYbc, this.waterOut, this.waterArgs, this.fZYhCkZWhk}) {
         if (var19 != null && !(var19 instanceof Integer var22 && var22 == 0)) {
            meFoajgOCM(var19);
         }
      }

      if (this.meshArgs != null) {
         this.meshArgs.delete();
      }

      if (this.meshUsed != null) {
         this.meshUsed.delete();
      }

      for (CcVpabWKIp.NgbWvrbXXA var20 : new CcVpabWKIp.NgbWvrbXXA[]{this.fMVYOGTRvo, this.fNUmRKGZSC, this.fxqAQBRJFW}) {
         if (var20.fGbXMijwgJ != 0) {
            GL43C.glDeleteBuffers(var20.fGbXMijwgJ);
         }
      }

      GL43C.glDeleteSamplers(this.sampler);

      for (int var21 : new int[]{
         this.fONYcLLftK,
         this.fHYqijEakK,
         this.frlGUYIZLd,
         this.fqFIIsYnki,
         this.fXILUrOHxG,
         this.fjdnmaRmyf,
         this.fvTbAmwEOh,
         this.fqOXnTdpbe,
         this.fbCaAWZYri[0],
         this.fbCaAWZYri[1]
      }) {
         if (var21 != 0) {
            GL43C.glDeleteBuffers(var21);
         }
      }

      this.fHTmpVGBEh.close();
      this.fkjsgapluS.close();
      this.ffzecTMoAB.close();
      this.fSOUqoUcaD.close();
      this.fLCoQstggf.close();
      CrSrKpLGkb.forgetProgram();
   }

   private final class NgbWvrbXXA {
      int fGbXMijwgJ;
      long fiWrbAyNwn;
      int fhGChZQGqB = 1;

      boolean mrJUpLgJZJ(int var1, int var2, int var3) {
         if (!CcVpabWKIp.this.mhEtdShNeB()) {
            return false;
         }

         int var4 = CZnSWhZpSJ.maxTasks();
         boolean var5 = CZnSWhZpSJ.ext();
         this.fhGChZQGqB = var5 ? 1 : (int)Math.max(1L, ((long)var2 + var4 - 1L) / var4);
         long var6 = (long)var1 * this.fhGChZQGqB * CZnSWhZpSJ.commandBytes();
         if (this.fGbXMijwgJ == 0 || this.fiWrbAyNwn < var6) {
            if (this.fGbXMijwgJ != 0) {
               CcVpabWKIp.this.fWjmguVuFH.add(new Object[]{this.fGbXMijwgJ, CcVpabWKIp.this.fQvNNJZsin + 3L + 2L});
            }

            this.fiWrbAyNwn = Math.max(var6 * 2L, 4096L);
            this.fGbXMijwgJ = CrSrKpLGkb.buffer(this.fiWrbAyNwn, 35050);
         }

         CcVpabWKIp.this.meshArgs.use();
         CrSrKpLGkb.bind(0, CcVpabWKIp.this.fqFIIsYnki, 0L, -1L);
         CrSrKpLGkb.bind(1, this.fGbXMijwgJ, 0L, -1L);
         CrSrKpLGkb.bind(2, CcVpabWKIp.mtqwrBPysq(CcVpabWKIp.this.fkjsgapluS), 0L, -1L);
         CrSrKpLGkb.bind(3, CcVpabWKIp.mtqwrBPysq(CcVpabWKIp.this.ffzecTMoAB), 0L, -1L);
         CcVpabWKIp.this.meshArgs.push(var1, this.fhGChZQGqB, var4, var3 | (var5 ? 16 : 0));
         CrSrKpLGkb.dispatch((var1 * this.fhGChZQGqB + 63) / 64, 1);
         CrSrKpLGkb.barrier();
         return true;
      }
   }
}
