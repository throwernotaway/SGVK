package mobius.sgvulkanite.p75891403;

import com.mojang.blaze3d.platform.GlStateManager;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.blaze.CLeHjZxxBA;
import mobius.sgvulkanite.blaze.CPvxafAVlw;
import mobius.sgvulkanite.blaze.CmVZzDmnyo;
import mobius.sgvulkanite.blaze.CxHGaixtWg;
import mobius.sgvulkanite.p5e399bb6.CWhYzmMaPD;
import mobius.sgvulkanite.p5e399bb6.CbrEznNgjJ;
import mobius.sgvulkanite.p5e399bb6.CwjcJoXDeI;
import mobius.sgvulkanite.p60b7ed69.CAjinwvcxA;
import mobius.sgvulkanite.p60b7ed69.ChUJOBkqqg;
import mobius.sgvulkanite.p60b7ed69.CrLDurdjfO;
import mobius.sgvulkanite.pe5bbb577.CsKnTvPfUv;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL43C;
import org.lwjgl.system.MemoryUtil;

public final class CgvIbJLwji implements CbrEznNgjJ {
   private static final int fJHEpYkHJL = 8388608;
   private static final int fejBmshAyZ = 16777216;
   private static final int fIsqxWygSB = 8388608;
   private static final int fsEdRyVDoo = 3;
   private static final int fpzhaGgtTL = 256;
   private static final int foZYQGlDJJ = 368;
   private static final int fszgPvvkAK = 32;
   private static final int fSylnAnZra = 256;
   private static final int fKWwhFZCXo = 56;
   private static final int fzpPyqQGWx = 1;
   private final ChIiMGZwtV.NSlvKCtDTI fApjFzSGqu;
   private final ChIiMGZwtV.NSlvKCtDTI fvadAQSMoN;
   private final ChIiMGZwtV.NSlvKCtDTI fxQLsibLoH;
   private ChIiMGZwtV.@Nullable NSlvKCtDTI fromVoxy;
   private int fdrznhkiGn = -1;
   private int fzwvkOljvx = -1;
   private int fASZOQVePd = -1;
   private int fZRSGPUOAd;
   private int fnxREpAsxH;
   private final float[] fOGCAngmqD = new float[16];
   private final float[] fAaeHxCZSe = new float[16];
   private final ChIiMGZwtV.NSlvKCtDTI fThRLEPgte;
   private final ChIiMGZwtV.NSlvKCtDTI fSbAfhwbqi;
   static final boolean REDUCE5 = !"false".equals(System.getProperty("sgvulkanite.reduce5"));
   private final ChIiMGZwtV.NSlvKCtDTI fVXsZlXiLa;
   private final ChIiMGZwtV.NSlvKCtDTI feriKfWqHM;
   private final ChIiMGZwtV.NSlvKCtDTI fLREMcEzoE;
   private final ChIiMGZwtV.NSlvKCtDTI fNYrhYYeaF;
   private final int fYSoQlqJVv;
   private final int fUWCJTzXBw;
   private int fWLQvoDBjk;
   private int fhixAOFNzx;
   private int fLPuIuYSXN = 65536;
   private final int foEdhDFiDS;
   private final int fiWHlXsaNa;
   private int[] fqQjbmFVfF = new int[0];
   private int[] fNrBIaQGzg = new int[0];
   private int[] fccbPkItux = new int[0];
   private int[] fnTebZHniX = new int[0];
   private int[] fUeUOlcDAv = new int[0];
   private int fxYXzqsgwv;
   private volatile int fgLRwyfnaA;
   private CmVZzDmnyo fqXtZfApvl;
   private int fSUeGSbItN = 8388608;
   private int fhSMjyVHnt = Integer.MAX_VALUE;
   private int fZbYIhzEDT;
   private int fBADVnDLjO;
   private int fpSorPbSrG = 4194304;
   private final CmVZzDmnyo fgnimYHEoj;
   private final CmVZzDmnyo fUjQwHjHrV;
   private final CmVZzDmnyo fmlnLFOASt;
   private final CmVZzDmnyo fdPWXvVEDr;
   private final int[] fXwjMTmQxr = new int[3];
   private final long[] fdnLgluxmG = new long[3];
   private final int[] fwZRDXqaLT = new int[3];
   private final long[] fRdOjMHcEX = new long[3];
   private final int ftnkzbNQbK;
   private final int[] fOiMHBBkSO = new int[3];
   private final ChIiMGZwtV.@Nullable NozQEBPjjC[] readbackMap = new ChIiMGZwtV.NozQEBPjjC[3];
   private final ChIiMGZwtV.@Nullable NozQEBPjjC[] flagsMap = new ChIiMGZwtV.NozQEBPjjC[3];
   private final long[] fRIJZQCKke = new long[3];
   private final Object[][] foyhCmzHqN = new Object[3][];
   private final int[] fWJKKRDPwP = new int[3];
   private final List<Object[]> fwNQudVwRU = new ArrayList<>();
   private volatile int fvVAPDRhmK;
   private volatile int fBPxNCoHNr;
   private final int[] fBTjKkfMPv = new int[4];
   private final int[] fFRrrUhhek = new int[2];
   private boolean fGRRvtnQvP;
   private int fCQuigKvLO;
   private int fyJnZMNaWM;
   private int levels;
   private boolean fpuhJTFTeD;
   private final Matrix4f fmUoEGohVJ = new Matrix4f();
   private double fOlXdzBRoY;
   private double fEnJbqmgrJ;
   private double fnsHLhqrUd;
   private Object[] fFVtXEziKQ = new Object[0];
   private boolean[] fqNtKtKoSQ = new boolean[0];
   private int fvlacVVuDr;
   private long fGjSaysmwd;
   private final Matrix4f fiXekvkEFO = new Matrix4f();
   private boolean fmdBMkNsjK;
   private int fwEtbqbFWn;
   private boolean fbCJldIDLX = true;
   private double fChuPRKQak;
   private double fRdWKJogqy;
   private double fQhwSMvjPa;
   private final long[] fcwWWAYVlb = new long[3];
   private final boolean[] fgMbkFfQcI = new boolean[3];
   private final int[][] fuwpuUJJsK = new int[3][];
   private final int[][] fLczhITGJE = new int[3][];
   private final int[][] fIOPKmvWlB = new int[3][];
   private boolean fSCccKrIxM;
   private long flEacaTakV;
   private ChIiMGZwtV.@Nullable NSlvKCtDTI waterCull;
   private ChIiMGZwtV.@Nullable NSlvKCtDTI waterScan;
   private int fDAIVwPmdW;
   private long faSrIUABRG;
   private int fXeLzBxNhR;
   private long fqeMkflSyh;
   private @Nullable CmVZzDmnyo waterOut;
   private @Nullable CmVZzDmnyo waterArgs;
   private int fQWZyGEsxz;
   private ChIiMGZwtV.@Nullable NozQEBPjjC waterReadbackMap;
   private long fBREMBkndR;
   private volatile int fOgpnfEfrS;
   private volatile int fdrmkqKZZB;
   public static volatile boolean waterCullOn = Boolean.getBoolean("sgvulkanite.glwatercull");

   private CgvIbJLwji() {
      this.fApjFzSGqu = mrMfpAikYn("lod_cull.comp");
      this.fvadAQSMoN = mrMfpAikYn("lod_late.comp");
      this.fxQLsibLoH = mrMfpAikYn("hiz_depth.comp");
      this.fThRLEPgte = mrMfpAikYn("hiz_reduce.comp");
      this.fSbAfhwbqi = mrMfpAikYn("hiz_reduce5.comp");
      this.fVXsZlXiLa = mrMfpAikYn("late_args.comp");
      this.feriKfWqHM = mrMfpAikYn("group_args.comp");
      this.fLREMcEzoE = mrMfpAikYn("group_cull.comp");
      this.fNYrhYYeaF = mrMfpAikYn("draw_split.comp");
      this.fYSoQlqJVv = GL43C.glGenSamplers();
      GL43C.glSamplerParameteri(this.fYSoQlqJVv, 10241, 9728);
      GL43C.glSamplerParameteri(this.fYSoQlqJVv, 10240, 9728);
      GL43C.glSamplerParameteri(this.fYSoQlqJVv, 10242, 33071);
      GL43C.glSamplerParameteri(this.fYSoQlqJVv, 10243, 33071);
      GL43C.glSamplerParameteri(this.fYSoQlqJVv, 34892, 0);
      this.fWLQvoDBjk = ChIiMGZwtV.mECyhBIBej(this.fLPuIuYSXN * 8L, 35050);
      this.fUWCJTzXBw = ChIiMGZwtV.mECyhBIBej(16L, 35050);
      this.fhixAOFNzx = ChIiMGZwtV.mECyhBIBej(this.fLPuIuYSXN * 4L, 35050);
      this.foEdhDFiDS = ChIiMGZwtV.mECyhBIBej(2048L, 35050);
      this.fiWHlXsaNa = ChIiMGZwtV.mECyhBIBej(3072L, 35050);
      this.fqXtZfApvl = mwXjRgqCUN(this.fSUeGSbItN);
      this.fZbYIhzEDT = ChIiMGZwtV.mECyhBIBej(this.fpSorPbSrG * 16L, 35050);
      this.fBADVnDLjO = ChIiMGZwtV.mECyhBIBej(this.fpSorPbSrG * 4L, 35050);
      this.fgnimYHEoj = CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite cull args", 280, 64L);
      this.fUjQwHjHrV = CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite late cull args", 280, 32L);
      this.fmlnLFOASt = CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite draw args", 264, 1280L);
      this.fdPWXvVEDr = CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite late draw args", 264, 1280L);
      this.ftnkzbNQbK = ChIiMGZwtV.mECyhBIBej(512L, 35048);

      for (int var1 = 0; var1 < 3; var1++) {
         this.fOiMHBBkSO[var1] = ChIiMGZwtV.mECyhBIBej(64L, 35041);
         ChIiMGZwtV.mBvSCssqAi(this.fOiMHBBkSO[var1], 0L, -1L);
         this.readbackMap[var1] = ChIiMGZwtV.mapped(64L);
      }

      ChIiMGZwtV.mNHZljMNBP();
   }

   private static ChIiMGZwtV.NSlvKCtDTI mrMfpAikYn(String var0) {
      return ChIiMGZwtV.mJbzhNrtgU(CAjinwvcxA.moUaloeFhc("/assets/sgvulkanite/compute/" + var0), var0);
   }

   public static @Nullable CgvIbJLwji tryCreate() {
      if (!ChIiMGZwtV.available()) {
         return null;
      }

      try {
         CgvIbJLwji var0 = new CgvIbJLwji();
         SGVulkanite.LOGGER.info("SGVulkanite: GPU culling on OpenGL compute shaders");
         return var0;
      } catch (RuntimeException var1) {
         SGVulkanite.LOGGER.warn("SGVulkanite: GPU culling unavailable on OpenGL, culling on the CPU", var1);
         ChIiMGZwtV.mNHZljMNBP();
         return null;
      }
   }

   private static void mPjKMWdkVH(String var0) {
      ChUJOBkqqg var1 = ChUJOBkqqg.get();
      if (var1 != null) {
         var1.mFIVBqPprl(var0);
      }
   }

   private static int mOyyoeHUOo(CmVZzDmnyo var0) {
      Integer var1 = ChIiMGZwtV.handle(var0);
      if (var1 == null) {
         throw new IllegalStateException("not an opengl buffer");
      } else {
         return var1;
      }
   }

   private static CmVZzDmnyo mwXjRgqCUN(int var0) {
      return CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite visible quads", 264, var0 * 16L);
   }

   @Override
   public void limitVisible(int var1) {
      this.fhSMjyVHnt = var1;
   }

   @Override
   public CmVZzDmnyo cullArgs() {
      return this.fgnimYHEoj;
   }

   @Override
   public CmVZzDmnyo visible() {
      return this.fqXtZfApvl;
   }

   @Override
   public CmVZzDmnyo drawArgs() {
      return this.fmlnLFOASt;
   }

   @Override
   public CmVZzDmnyo lateDrawArgs() {
      return this.fdPWXvVEDr;
   }

   @Override
   public int drawCommands() {
      return (this.fSUeGSbItN + 262144 - 1) / 262144;
   }

   @Override
   public int lastVisible() {
      return this.fvVAPDRhmK;
   }

   @Override
   public int lastDeferred() {
      return this.fBPxNCoHNr;
   }

   @Override
   public int[] lastFails() {
      return (int[])this.fBTjKkfMPv.clone();
   }

   @Override
   public int lastGroups() {
      return this.fgLRwyfnaA;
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
   public void takeResults(CbrEznNgjJ.NZXVUGUitM var1) {
      for (int var2 = 0; var2 < this.fvlacVVuDr; var2++) {
         var1.result(this.fFVtXEziKQ[var2], this.fqNtKtKoSQ[var2]);
         this.fFVtXEziKQ[var2] = null;
      }

      this.fvlacVVuDr = 0;
   }

   private boolean done(int var1) {
      long var2 = this.fRIJZQCKke[var1];
      if (var2 == 0L) {
         return false;
      }

      int var4 = GL43C.glClientWaitSync(var2, 0, 0L);
      if (var4 != 37146 && var4 != 37148) {
         return false;
      }

      GL43C.glDeleteSync(var2);
      this.fRIJZQCKke[var1] = 0L;
      return true;
   }

   private void mhyJrVhOSR(int var1) {
      Object[] var2 = this.foyhCmzHqN[var1];
      boolean var3 = this.done(var1);
      if (!var3) {
         if (this.fRIJZQCKke[var1] != 0L) {
            GL43C.glDeleteSync(this.fRIJZQCKke[var1]);
            this.fRIJZQCKke[var1] = 0L;
         }

         this.fWJKKRDPwP[var1] = 0;
      } else {
         ChIiMGZwtV.NozQEBPjjC var4 = this.readbackMap[var1];
         if (var4 != null) {
            this.mHNMHFgCTJ(var4.map());
         } else {
            ByteBuffer var5 = MemoryUtil.memAlloc(56);

            try {
               ChIiMGZwtV.read(this.fOiMHBBkSO[var1], 0L, var5);
               this.mHNMHFgCTJ(var5);
            } finally {
               MemoryUtil.memFree(var5);
            }
         }

         if (var2 != null && this.fwZRDXqaLT[var1] != 0) {
            int var18 = this.fWJKKRDPwP[var1];
            ChIiMGZwtV.NozQEBPjjC var6 = this.flagsMap[var1];
            boolean var7 = var6 != null && var6.bytes() >= var18 * 4L;
            ByteBuffer var8 = var7 ? var6.map() : MemoryUtil.memAlloc(Math.max(4, var18 * 4));

            try {
               if (!var7) {
                  ChIiMGZwtV.read(this.fwZRDXqaLT[var1], 0L, var8.limit(var18 * 4));
               }

               if (this.fFVtXEziKQ.length < var18) {
                  this.fFVtXEziKQ = new Object[var18 * 2];
                  this.fqNtKtKoSQ = new boolean[var18 * 2];
               }

               int var9 = 0;

               for (int var10 = 0; var10 < var18; var10++) {
                  if (var2[var10] != null) {
                     this.fFVtXEziKQ[var9] = var2[var10];
                     this.fqNtKtKoSQ[var9++] = var8.getInt(var10 * 4) != 0;
                  }
               }

               this.fWJKKRDPwP[var1] = 0;
               this.fvlacVVuDr = var9;
            } finally {
               if (!var7) {
                  MemoryUtil.memFree(var8);
               }
            }
         }
      }
   }

   private void mHNMHFgCTJ(ByteBuffer var1) {
      this.fvVAPDRhmK = var1.getInt(20);
      int var2 = var1.getInt(28);
      this.fBPxNCoHNr = var2 + var1.getInt(52);
      this.fBTjKkfMPv[0] = var1.getInt(36);
      this.fBTjKkfMPv[1] = var1.getInt(40);
      this.fBTjKkfMPv[2] = var1.getInt(44);
      this.fBTjKkfMPv[3] = var1.getInt(48);
      if (this.fvVAPDRhmK > this.fSUeGSbItN * 0.9 && this.fSUeGSbItN < 16777216) {
         int var3 = this.fSUeGSbItN;

         while (var3 < this.fvVAPDRhmK * 1.5 && var3 < 16777216) {
            var3 *= 2;
         }

         this.fwNQudVwRU.add(new Object[]{this.fqXtZfApvl, this.fGjSaysmwd + 3L + 2L});
         this.fSUeGSbItN = Math.min(var3, 16777216);
         this.fqXtZfApvl = mwXjRgqCUN(this.fSUeGSbItN);
         SGVulkanite.LOGGER.info("SGVK D0219 {} {}", this.fvVAPDRhmK, this.fSUeGSbItN);
      }

      if (var2 > this.fpSorPbSrG * 0.9 && this.fpSorPbSrG < 8388608) {
         int var4 = this.fpSorPbSrG;

         while (var4 < var2 * 1.5 && var4 < 8388608) {
            var4 *= 2;
         }

         this.fwNQudVwRU.add(new Object[]{this.fZbYIhzEDT, this.fGjSaysmwd + 3L + 2L});
         this.fwNQudVwRU.add(new Object[]{this.fBADVnDLjO, this.fGjSaysmwd + 3L + 2L});
         this.fpSorPbSrG = Math.min(var4, 8388608);
         this.fZbYIhzEDT = ChIiMGZwtV.mECyhBIBej(this.fpSorPbSrG * 16L, 35050);
         this.fBADVnDLjO = ChIiMGZwtV.mECyhBIBej(this.fpSorPbSrG * 4L, 35050);
      }
   }

   @Override
   public boolean cullEarly(
      List<CwjcJoXDeI.NdIKjEVLJO> var1,
      List<CmVZzDmnyo> var2,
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

      this.fGjSaysmwd++;
      this.mpSsAFVvOS();
      this.fGRRvtnQvP = false;
      this.mnnWPlmslz(var13, var14);
      int var17 = (int)(this.fGjSaysmwd % 3L);
      if (this.fcwWWAYVlb[var17] == 0L) {
         this.fcwWWAYVlb[var17] = -1L;
      }

      this.mhyJrVhOSR(var17);
      mPjKMWdkVH("cull results");
      this.fiXekvkEFO.set(var6);
      this.fmdBMkNsjK = var3;
      this.fwEtbqbFWn = var4;
      this.fbCJldIDLX = var5;
      this.fChuPRKQak = var7;
      this.fRdWKJogqy = var9;
      this.fQhwSMvjPa = var11;
      int var18 = var2.size();
      if (var18 > 256) {
         return false;
      }

      int var19 = var1.size();
      boolean var20 = var15 >= 0L
         && this.fcwWWAYVlb[var17] == var15
         && this.fgMbkFfQcI[var17] == var3
         && this.fLczhITGJE[var17] != null
         && this.fLczhITGJE[var17].length == var18
         && this.fXwjMTmQxr[var17] != 0;
      int[] var21;
      int[] var22;
      int[] var23;
      if (var20) {
         var21 = this.fuwpuUJJsK[var17];
         var22 = this.fLczhITGJE[var17];
         var23 = this.fIOPKmvWlB[var17];
      } else {
         var21 = new int[var18];

         for (CwjcJoXDeI.NdIKjEVLJO var25 : var1) {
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

      if (this.fXwjMTmQxr[var17] == 0 || this.fdnLgluxmG[var17] < Math.max(var38, 32L)) {
         if (this.fXwjMTmQxr[var17] != 0) {
            this.fwNQudVwRU.add(new Object[]{this.fXwjMTmQxr[var17], this.fGjSaysmwd + 3L + 2L});
         }

         this.fdnLgluxmG[var17] = Math.max(var38 * 2L, 65536L);
         this.fXwjMTmQxr[var17] = ChIiMGZwtV.mECyhBIBej(this.fdnLgluxmG[var17], 35048);
         var20 = false;
         Arrays.fill(var23, 0);
      }

      if (this.fwZRDXqaLT[var17] == 0 || this.fRdOjMHcEX[var17] < var19 * 4L) {
         if (this.fwZRDXqaLT[var17] != 0) {
            this.fwNQudVwRU.add(new Object[]{this.fwZRDXqaLT[var17], this.fGjSaysmwd + 3L + 2L});
         }

         this.fRdOjMHcEX[var17] = Math.max(var19 * 8L, 16384L);
         this.fwZRDXqaLT[var17] = ChIiMGZwtV.mECyhBIBej(this.fRdOjMHcEX[var17], 35049);
         if (this.flagsMap[var17] != null) {
            this.fwNQudVwRU.add(new Object[]{this.flagsMap[var17].id(), this.fGjSaysmwd + 3L + 2L});
         }

         this.flagsMap[var17] = ChIiMGZwtV.mapped(this.fRdOjMHcEX[var17]);
      }

      Object[] var39 = this.foyhCmzHqN[var17];
      if (var39 == null || var39.length < var19) {
         var39 = new Object[Math.max(var19 * 2, 1024)];
         this.foyhCmzHqN[var17] = var39;
         var20 = false;
         Arrays.fill(var23, 0);
      }

      this.fWJKKRDPwP[var17] = var19;
      if (!var20) {
         ByteBuffer var27 = MemoryUtil.memCalloc((int)Math.max(var38, 32L));

         try {
            int[] var28 = new int[var18];

            for (int var29 = 0; var29 < var19; var29++) {
               CwjcJoXDeI.NdIKjEVLJO var30 = (CwjcJoXDeI.NdIKjEVLJO)var1.get(var29);
               int var31 = var30.arena();
               int var32 = var22[var31] + var28[var31]++ * 32;
               int var33 = var3 ? var30.count() : var30.count() / 2;
               int var34 = Integer.numberOfTrailingZeros(Math.max(1, var30.width() >> 5));
               var27.putInt(var32, var30.offset() * 2)
                  .putInt(var32 + 4, var33)
                  .putInt(var32 + 8, var23[var31])
                  .putInt(var32 + 12, var30.owner() == CwjcJoXDeI.GHOST ? var29 | -2147483648 : var29)
                  .putInt(var32 + 16, var30.ox())
                  .putInt(var32 + 20, var30.oz())
                  .putInt(var32 + 24, var34 | var30.packY())
                  .putInt(var32 + 28, var3 && var30.boxes() >= 0 ? var30.boxes() * 2 : -1);
               var23[var31] += var33 + 63 >> 6;
               var39[var29] = var30.owner();
            }

            ChIiMGZwtV.mEYORQSPjH(this.fXwjMTmQxr[var17], 0L, var27);
         } finally {
            MemoryUtil.memFree(var27);
         }

         this.fcwWWAYVlb[var17] = var15;
         this.fgMbkFfQcI[var17] = var3;
         this.fuwpuUJJsK[var17] = var21;
         this.fLczhITGJE[var17] = var22;
         this.fIOPKmvWlB[var17] = var23;
      }

      mPjKMWdkVH("cull jobs");
      this.mXgaWiTsEE();
      int[] var40 = new int[var18];
      int var41 = 0;

      for (int var42 = 0; var42 < var18; var42++) {
         var40[var42] = var41;
         var41 += var23[var42];
      }

      this.fgLRwyfnaA = var41;
      if (var41 > this.fLPuIuYSXN) {
         this.fwNQudVwRU.add(new Object[]{this.fhixAOFNzx, this.fGjSaysmwd + 3L + 2L});
         this.fwNQudVwRU.add(new Object[]{this.fWLQvoDBjk, this.fGjSaysmwd + 3L + 2L});

         while (this.fLPuIuYSXN < var41) {
            this.fLPuIuYSXN *= 2;
         }

         this.fhixAOFNzx = ChIiMGZwtV.mECyhBIBej(this.fLPuIuYSXN * 4L, 35050);
         this.fWLQvoDBjk = ChIiMGZwtV.mECyhBIBej(this.fLPuIuYSXN * 8L, 35050);
      }

      int[] var43 = new int[var18];

      for (int var44 = 0; var44 < var18; var44++) {
         var43[var44] = mOyyoeHUOo((CmVZzDmnyo)var2.get(var44));
      }

      this.fqQjbmFVfF = var43;
      this.fNrBIaQGzg = var22;
      this.fccbPkItux = var21;
      this.fnTebZHniX = var23;
      this.fUeUOlcDAv = var40;
      this.fxYXzqsgwv = var18;
      int var45 = mOyyoeHUOo(this.fgnimYHEoj);
      int var46 = this.fFRrrUhhek[(int)(this.fGjSaysmwd + 1L & 1L)];
      ChIiMGZwtV.mmiwzvMBzf();
      ChIiMGZwtV.mQQkGnuzBg(var45, 0L, new int[]{0, 1, 0, 0, 0, 0, Math.min(this.fSUeGSbItN, this.fhSMjyVHnt), 0, this.fpSorPbSrG, 0, 0, 0, 0, 0});
      ChIiMGZwtV.mBvSCssqAi(this.foEdhDFiDS, 0L, -1L);
      ChIiMGZwtV.mQQkGnuzBg(mOyyoeHUOo(this.fUjQwHjHrV), 0L, new int[]{0, 1, 0, 0, 0});
      ChIiMGZwtV.mBvSCssqAi(mOyyoeHUOo(this.fdPWXvVEDr), 0L, -1L);
      ChIiMGZwtV.mBvSCssqAi(this.fwZRDXqaLT[var17], 0L, -1L);
      ChIiMGZwtV.mmiwzvMBzf();
      mPjKMWdkVH("cull clear");
      this.fLREMcEzoE.use();

      for (int var47 = 0; var47 < var18; var47++) {
         if (var21[var47] != 0) {
            this.mZWLVbrMSL(var47, var46, 0);
            int var48 = (var23[var47] + 63) / 64;
            ChIiMGZwtV.mbpeMCKFJb(Math.min(var48, 65535), (var48 + 65534) / 65535);
         }
      }

      ChIiMGZwtV.mmiwzvMBzf();
      mPjKMWdkVH("group cull");
      this.mEOuwZiHCJ(var46, 0);
      mPjKMWdkVH("quad cull");
      this.msbbyINsUC(var45, mOyyoeHUOo(this.fmlnLFOASt));
      ChIiMGZwtV.mNHZljMNBP();
      return true;
   }

   private void mXgaWiTsEE() {
      ByteBuffer var1 = MemoryUtil.memCalloc(368);

      try {
         int var2 = (int)Math.floor(this.fChuPRKQak);
         int var3 = (int)Math.floor(this.fRdWKJogqy);
         int var4 = (int)Math.floor(this.fQhwSMvjPa);
         int var5 = (int)Math.floor(this.fOlXdzBRoY);
         int var6 = (int)Math.floor(this.fEnJbqmgrJ);
         int var7 = (int)Math.floor(this.fnsHLhqrUd);
         this.fiXekvkEFO.get(0, var1);
         this.fmUoEGohVJ.get(64, var1);
         var1.putInt(128, var2).putInt(132, var3).putInt(136, var4).putInt(140, 0);
         var1.putFloat(144, (float)(this.fChuPRKQak - var2))
            .putFloat(148, (float)(this.fRdWKJogqy - var3))
            .putFloat(152, (float)(this.fQhwSMvjPa - var4))
            .putFloat(156, 0.0F);
         var1.putInt(160, var5).putInt(164, var6).putInt(168, var7).putInt(172, 0);
         var1.putFloat(176, (float)(this.fOlXdzBRoY - var5))
            .putFloat(180, (float)(this.fEnJbqmgrJ - var6))
            .putFloat(184, (float)(this.fnsHLhqrUd - var7))
            .putFloat(188, 0.0F);
         var1.putFloat(192, this.fCQuigKvLO).putFloat(196, this.fyJnZMNaWM).putFloat(200, this.levels).putFloat(204, this.fpuhJTFTeD ? 1.0F : 0.0F);
         var1.putInt(208, this.fwEtbqbFWn)
            .putInt(212, this.fmdBMkNsjK ? 1 : 0)
            .putInt(216, this.fbCJldIDLX ? 1 : 0)
            .putInt(220, CwjcJoXDeI.bothSides(this.fChuPRKQak, this.fRdWKJogqy, this.fQhwSMvjPa) ? 512 : 0);
         CrLDurdjfO.mwMwUGGdtZ(this.fiXekvkEFO).get(224, var1);
         CrLDurdjfO.mwMwUGGdtZ(this.fmUoEGohVJ).get(288, var1);
         var1.putFloat(352, CWhYzmMaPD.mkqzKxPRXD()).putFloat(356, CWhYzmMaPD.mvASojOwyS()).putFloat(360, CWhYzmMaPD.myAaOYJzBJ(this.fRdWKJogqy));
         ChIiMGZwtV.mEYORQSPjH(this.ftnkzbNQbK, 0L, var1);
      } finally {
         MemoryUtil.memFree(var1);
      }
   }

   private void mZWLVbrMSL(int var1, int var2, int var3) {
      int var4 = (int)(this.fGjSaysmwd % 3L);
      ChIiMGZwtV.mAMgmrromm(0, this.fqQjbmFVfF[var1], 0L, -1L);
      ChIiMGZwtV.mAMgmrromm(1, this.fXwjMTmQxr[var4], this.fNrBIaQGzg[var1], this.fccbPkItux[var1] * 32L);
      ChIiMGZwtV.mAMgmrromm(2, mOyyoeHUOo(this.fgnimYHEoj), 0L, -1L);
      ChIiMGZwtV.mAMgmrromm(3, var2, 0L, -1L);
      ChIiMGZwtV.mAMgmrromm(4, this.ftnkzbNQbK, 0L, -1L);
      ChIiMGZwtV.mAMgmrromm(5, this.fWLQvoDBjk, 0L, -1L);
      ChIiMGZwtV.mAMgmrromm(6, this.fhixAOFNzx, 0L, -1L);
      ChIiMGZwtV.mAMgmrromm(7, this.foEdhDFiDS, 0L, -1L);
      this.fLREMcEzoE.push(this.fccbPkItux[var1], this.fnTebZHniX[var1], var3, var1, this.fUeUOlcDAv[var1], 0, 0, 0);
   }

   private void mrqxrYzsom(int var1, int var2) {
      ChIiMGZwtV.mmiwzvMBzf();
      this.feriKfWqHM.use();
      ChIiMGZwtV.mAMgmrromm(0, this.foEdhDFiDS, 0L, -1L);
      ChIiMGZwtV.mAMgmrromm(1, this.fiWHlXsaNa, 0L, -1L);
      this.feriKfWqHM.push(this.fxYXzqsgwv, var1, var2, 0);
      ChIiMGZwtV.mbpeMCKFJb((this.fxYXzqsgwv + 63) / 64, 1);
      ChIiMGZwtV.mmiwzvMBzf();
   }

   private void mEOuwZiHCJ(int var1, int var2) {
      this.mrqxrYzsom(0, 4);
      this.fApjFzSGqu.use();
      int var3 = (int)(this.fGjSaysmwd % 3L);

      for (int var4 = 0; var4 < this.fxYXzqsgwv; var4++) {
         if (this.fccbPkItux[var4] != 0) {
            ChIiMGZwtV.mAMgmrromm(0, this.fqQjbmFVfF[var4], 0L, -1L);
            ChIiMGZwtV.mAMgmrromm(1, this.fXwjMTmQxr[var3], this.fNrBIaQGzg[var4], this.fccbPkItux[var4] * 32L);
            ChIiMGZwtV.mAMgmrromm(2, mOyyoeHUOo(this.fqXtZfApvl), 0L, -1L);
            ChIiMGZwtV.mAMgmrromm(3, mOyyoeHUOo(this.fgnimYHEoj), 0L, -1L);
            ChIiMGZwtV.mAMgmrromm(4, this.fZbYIhzEDT, 0L, -1L);
            ChIiMGZwtV.mAMgmrromm(5, this.fBADVnDLjO, 0L, -1L);
            ChIiMGZwtV.mAMgmrromm(6, this.fwZRDXqaLT[var3], 0L, -1L);
            ChIiMGZwtV.mAMgmrromm(7, var1, 0L, -1L);
            ChIiMGZwtV.mAMgmrromm(8, this.ftnkzbNQbK, 0L, -1L);
            ChIiMGZwtV.mAMgmrromm(9, mOyyoeHUOo(this.fUjQwHjHrV), 0L, -1L);
            ChIiMGZwtV.mAMgmrromm(10, this.fWLQvoDBjk, 0L, -1L);
            ChIiMGZwtV.mAMgmrromm(11, this.foEdhDFiDS, 0L, -1L);
            this.fApjFzSGqu
               .push(this.fccbPkItux[var4], this.fnTebZHniX[var4], var2, var4, this.fUeUOlcDAv[var4], CrLDurdjfO.fJQtKvtPmS, CrLDurdjfO.fsiIMKUoxp, 0);
            ChIiMGZwtV.mUruvzlEur(this.fiWHlXsaNa, var4 * 12L);
         }
      }

      ChIiMGZwtV.mmiwzvMBzf();
   }

   private void msbbyINsUC(int var1, int var2) {
      ChIiMGZwtV.mmiwzvMBzf();
      this.fNYrhYYeaF.use();
      ChIiMGZwtV.mAMgmrromm(0, var1, 0L, -1L);
      ChIiMGZwtV.mAMgmrromm(1, var2, 0L, -1L);
      this.fNYrhYYeaF.push(this.drawCommands(), 262144, 0, 0);
      ChIiMGZwtV.mbpeMCKFJb((this.drawCommands() + 63) / 64, 1);
      ChIiMGZwtV.mmiwzvMBzf();
   }

   public void cullLateVoxy(CxHGaixtWg var1, int var2, Matrix4fc var3, @Nullable Matrix4fc var4, boolean var5) {
      this.fZRSGPUOAd = var2;
      var3.get(this.fOGCAngmqD);
      if (var4 != null) {
         var4.get(this.fAaeHxCZSe);
      }

      this.fnxREpAsxH = (var5 ? 1 : 0) | (var4 != null ? 2 : 0);

      try {
         this.cullLate(var1);
      } finally {
         this.fZRSGPUOAd = 0;
      }
   }

   @Override
   public void cullLate(CxHGaixtWg var1) {
      int var2 = (int)(this.fGjSaysmwd % 3L);
      int var3 = this.fFRrrUhhek[(int)(this.fGjSaysmwd & 1L)];
      if (var1.getWidth(0) == this.fCQuigKvLO && var1.getHeight(0) == this.fyJnZMNaWM) {
         int var4 = mOyyoeHUOo(this.fgnimYHEoj);
         int var5 = mOyyoeHUOo(this.fUjQwHjHrV);
         ChIiMGZwtV.mmiwzvMBzf();
         CsKnTvPfUv.NoxAZKPDvv var6 = CsKnTvPfUv.current;
         boolean var7 = var6 != null && var6.detached();
         boolean var8 = var7 && this.fpuhJTFTeD && this.fSCccKrIxM && CsKnTvPfUv.fViRMAqqHn;
         boolean var9 = var7 && !var8;
         if (var8) {
            ChIiMGZwtV.mNLWCmPKhT(this.fFRrrUhhek[(int)(this.fGjSaysmwd + 1L & 1L)], 0L, var3, 0L, this.flEacaTakV);
            ChIiMGZwtV.mmiwzvMBzf();
         } else if (!var9) {
            int var10 = this.fCQuigKvLO + 1 >> 1;
            int var11 = this.fyJnZMNaWM + 1 >> 1;
            ChIiMGZwtV.NSlvKCtDTI var12 = this.fxQLsibLoH;
            if (this.fZRSGPUOAd != 0) {
               if (this.fromVoxy == null) {
                  this.fromVoxy = mrMfpAikYn("hiz_depth_voxy.comp");
                  this.fdrznhkiGn = GL43C.glGetUniformLocation(this.fromVoxy.id(), "ToCull");
                  this.fzwvkOljvx = GL43C.glGetUniformLocation(this.fromVoxy.id(), "VanillaToCull");
                  this.fASZOQVePd = GL43C.glGetUniformLocation(this.fromVoxy.id(), "Flags");
               }

               var12 = this.fromVoxy;
            }

            var12.use();
            if (this.fZRSGPUOAd != 0) {
               GL43C.glUniformMatrix4fv(this.fdrznhkiGn, false, this.fOGCAngmqD);
               GL43C.glUniformMatrix4fv(this.fzwvkOljvx, false, this.fAaeHxCZSe);
               GL43C.glUniform1i(this.fASZOQVePd, this.fnxREpAsxH);
               GlStateManager._activeTexture(33986);
               GlStateManager._bindTexture(0);
               GL43C.glBindTexture(3553, this.fZRSGPUOAd);
               GL43C.glBindSampler(2, this.fYSoQlqJVv);
            }

            ChIiMGZwtV.mAMgmrromm(0, var3, 0L, -1L);
            GlStateManager._activeTexture(33985);
            GlStateManager._bindTexture(0);
            GlStateManager._bindTexture(((CLeHjZxxBA)var1).texture().glId());
            GL43C.glBindSampler(1, this.fYSoQlqJVv);
            var12.push(0, var10, var11, 0, this.fCQuigKvLO, this.fyJnZMNaWM, 0, 0);
            ChIiMGZwtV.mbpeMCKFJb(var10 + 7 >> 3, var11 + 7 >> 3);
            GL43C.glBindSampler(1, 0);
            if (this.fZRSGPUOAd != 0) {
               GL43C.glBindSampler(2, 0);
               GlStateManager._activeTexture(33986);
               GL43C.glBindTexture(3553, 0);
            }

            GlStateManager._activeTexture(33984);
            ChIiMGZwtV.mmiwzvMBzf();
            int var13 = 0;
            if (REDUCE5) {
               this.fSbAfhwbqi.use();
               ChIiMGZwtV.mAMgmrromm(0, var3, 0L, -1L);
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

                  this.fSbAfhwbqi.push(var16);
                  ChIiMGZwtV.mbpeMCKFJb((var10 + 1 >> 1) + 15 >> 4, (var11 + 1 >> 1) + 15 >> 4);
                  ChIiMGZwtV.mmiwzvMBzf();
                  var13 = var16[4 + (var15 - 1) * 4];
                  var10 = var18;
                  var11 = var19;
                  var14 += var15;
               }
            } else {
               this.fThRLEPgte.use();
               ChIiMGZwtV.mAMgmrromm(0, var3, 0L, -1L);

               for (int var24 = 2; var24 <= this.levels; var24++) {
                  int var25 = var10 + 1 >> 1;
                  int var26 = var11 + 1 >> 1;
                  int var27 = var13 + var10 * var11;
                  this.fThRLEPgte.push(var13, var10, var11, 0, var27, var25, var26, 0);
                  ChIiMGZwtV.mbpeMCKFJb(var25 + 7 >> 3, var26 + 7 >> 3);
                  ChIiMGZwtV.mmiwzvMBzf();
                  var13 = var27;
                  var10 = var25;
                  var11 = var26;
               }
            }
         }

         this.fGRRvtnQvP = true;
         mPjKMWdkVH("depth pyramid");
         ChIiMGZwtV.mNLWCmPKhT(var4, 0L, var5, 8L, 4L);
         ChIiMGZwtV.mmiwzvMBzf();
         this.fVXsZlXiLa.use();
         ChIiMGZwtV.mAMgmrromm(0, var4, 0L, -1L);
         ChIiMGZwtV.mAMgmrromm(1, this.fUWCJTzXBw, 0L, -1L);
         ChIiMGZwtV.mbpeMCKFJb(1, 1);
         ChIiMGZwtV.mmiwzvMBzf();
         this.fvadAQSMoN.use();
         ChIiMGZwtV.mAMgmrromm(0, this.fZbYIhzEDT, 0L, -1L);
         ChIiMGZwtV.mAMgmrromm(1, this.fBADVnDLjO, 0L, -1L);
         ChIiMGZwtV.mAMgmrromm(2, mOyyoeHUOo(this.fqXtZfApvl), 0L, -1L);
         ChIiMGZwtV.mAMgmrromm(3, var4, 0L, -1L);
         ChIiMGZwtV.mAMgmrromm(4, var5, 0L, -1L);
         ChIiMGZwtV.mAMgmrromm(5, this.fwZRDXqaLT[var2], 0L, -1L);
         ChIiMGZwtV.mAMgmrromm(6, var3, 0L, -1L);
         ChIiMGZwtV.mAMgmrromm(7, this.ftnkzbNQbK, 0L, -1L);
         ChIiMGZwtV.mUruvzlEur(this.fUWCJTzXBw, 0L);
         ChIiMGZwtV.mmiwzvMBzf();
         if (this.fmdBMkNsjK && this.fbCJldIDLX) {
            ChIiMGZwtV.mBvSCssqAi(this.foEdhDFiDS, 0L, 1024L);
            ChIiMGZwtV.mmiwzvMBzf();
            this.mrqxrYzsom(256, 64);
            this.fLREMcEzoE.use();

            for (int var21 = 0; var21 < this.fxYXzqsgwv; var21++) {
               if (this.fccbPkItux[var21] != 0) {
                  this.mZWLVbrMSL(var21, var3, 1);
                  ChIiMGZwtV.mUruvzlEur(this.fiWHlXsaNa, var21 * 12L);
               }
            }

            ChIiMGZwtV.mmiwzvMBzf();
            this.mEOuwZiHCJ(var3, 1);
         }

         this.msbbyINsUC(var5, mOyyoeHUOo(this.fdPWXvVEDr));
         ChIiMGZwtV.NozQEBPjjC var22 = this.readbackMap[var2];
         ChIiMGZwtV.mNLWCmPKhT(var4, 0L, var22 != null ? var22.id() : this.fOiMHBBkSO[var2], 0L, 56L);
         ChIiMGZwtV.NozQEBPjjC var23 = this.flagsMap[var2];
         if (var23 != null && this.fWJKKRDPwP[var2] > 0 && var23.bytes() >= this.fWJKKRDPwP[var2] * 4L) {
            ChIiMGZwtV.mNLWCmPKhT(this.fwZRDXqaLT[var2], 0L, var23.id(), 0L, this.fWJKKRDPwP[var2] * 4L);
         }

         if (this.fRIJZQCKke[var2] != 0L) {
            GL43C.glDeleteSync(this.fRIJZQCKke[var2]);
         }

         this.fRIJZQCKke[var2] = GL43C.glFenceSync(37143, 0);
         ChIiMGZwtV.mNHZljMNBP();
         if (var7) {
            this.fpuhJTFTeD = var8;
         } else {
            this.fSCccKrIxM = var6 != null;
            this.fpuhJTFTeD = true;
            this.fmUoEGohVJ.set(this.fiXekvkEFO);
            this.fOlXdzBRoY = this.fChuPRKQak;
            this.fEnJbqmgrJ = this.fRdWKJogqy;
            this.fnsHLhqrUd = this.fQhwSMvjPa;
         }
      } else {
         this.fpuhJTFTeD = false;
      }
   }

   @Override
   public int[] lastWater() {
      return new int[]{this.fOgpnfEfrS, this.fdrmkqKZZB};
   }

   @Override
   public boolean cullWater(CmVZzDmnyo var1, int[][] var2, int var3, int var4, int var5, int var6, List<CmVZzDmnyo> var7, boolean var8) {
      if (var2.length != 0 && waterCullOn) {
         if (this.waterCull == null) {
            this.waterCull = mrMfpAikYn("water_cull.comp");
            this.waterScan = mrMfpAikYn("water_scan.comp");
         }

         if (this.fDAIVwPmdW == 0 || this.faSrIUABRG < var3 * 4L) {
            if (this.fDAIVwPmdW != 0) {
               this.fwNQudVwRU.add(new Object[]{this.fDAIVwPmdW, this.fGjSaysmwd + 3L + 2L});
            }

            this.faSrIUABRG = Math.max(4096L, var3 * 8L);
            this.fDAIVwPmdW = ChIiMGZwtV.mECyhBIBej(this.faSrIUABRG, 35050);
         }

         if (this.fXeLzBxNhR == 0 || this.fqeMkflSyh < var5 * 4L) {
            if (this.fXeLzBxNhR != 0) {
               this.fwNQudVwRU.add(new Object[]{this.fXeLzBxNhR, this.fGjSaysmwd + 3L + 2L});
            }

            this.fqeMkflSyh = Math.max(4096L, var5 * 8L);
            this.fXeLzBxNhR = ChIiMGZwtV.mECyhBIBej(this.fqeMkflSyh, 35050);
         }

         if (this.waterOut == null || this.waterOut.size() < var4 * 4L) {
            if (this.waterOut != null) {
               this.fwNQudVwRU.add(new Object[]{this.waterOut, this.fGjSaysmwd + 3L + 2L});
            }

            this.waterOut = CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite water refs kept", 392, Math.max(131072L, var4 * 8L));
         }

         if (this.waterArgs == null || this.waterArgs.size() < var6 * 20L + 4L) {
            if (this.waterArgs != null) {
               this.fwNQudVwRU.add(new Object[]{this.waterArgs, this.fGjSaysmwd + 3L + 2L});
            }

            this.waterArgs = CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite water draw args", 264, Math.max(1024L, var6 * 2L * 20L + 4L));
         }

         if (this.fQWZyGEsxz == 0) {
            this.waterReadbackMap = ChIiMGZwtV.mapped(16L);
            this.fQWZyGEsxz = this.waterReadbackMap != null ? this.waterReadbackMap.id() : ChIiMGZwtV.mECyhBIBej(16L, 35041);
            ChIiMGZwtV.mBvSCssqAi(this.fQWZyGEsxz, 0L, -1L);
         } else if (this.fBREMBkndR != 0L && GL43C.glClientWaitSync(this.fBREMBkndR, 0, 0L) != 37147) {
            if (this.waterReadbackMap != null) {
               this.fOgpnfEfrS = this.waterReadbackMap.map().getInt(0);
            } else {
               ByteBuffer var9 = MemoryUtil.memAlloc(4);
               ChIiMGZwtV.read(this.fQWZyGEsxz, 0L, var9);
               this.fOgpnfEfrS = var9.getInt(0);
               MemoryUtil.memFree(var9);
            }
         }

         this.fdrmkqKZZB = var3;
         int var20 = this.fFRrrUhhek[(int)(this.fGjSaysmwd & 1L)];
         boolean var10 = var8 && var20 != 0 && this.fGRRvtnQvP;
         int var11 = mOyyoeHUOo(var1);
         int var12 = mOyyoeHUOo(this.waterOut);
         int var13 = mOyyoeHUOo(this.waterArgs);
         ChIiMGZwtV.mBvSCssqAi(var13, var6 * 20L, 4L);
         ChIiMGZwtV.mmiwzvMBzf();

         for (int var14 = 0; var14 < 2; var14++) {
            this.waterCull.use();
            ChIiMGZwtV.mAMgmrromm(1, var11, 0L, -1L);
            ChIiMGZwtV.mAMgmrromm(2, this.fDAIVwPmdW, 0L, -1L);
            ChIiMGZwtV.mAMgmrromm(3, this.fXeLzBxNhR, 0L, -1L);
            ChIiMGZwtV.mAMgmrromm(4, var12, 0L, -1L);
            ChIiMGZwtV.mAMgmrromm(5, var10 ? var20 : this.fXeLzBxNhR, 0L, -1L);
            ChIiMGZwtV.mAMgmrromm(6, this.ftnkzbNQbK, 0L, -1L);

            for (int[] var18 : var2) {
               ChIiMGZwtV.mAMgmrromm(0, mOyyoeHUOo((CmVZzDmnyo)var7.get(var18[0])), 0L, -1L);
               this.waterCull.push(var18[1], var18[2], var18[3], var18[4], var14, var10 ? 1 : 0, CwjcJoXDeI.waterCullTest, 0);
               int var19 = (var18[2] + 63) / 64;
               ChIiMGZwtV.mbpeMCKFJb(Math.min(var19, 65535), (var19 + 65534) / 65535);
            }

            ChIiMGZwtV.mmiwzvMBzf();
            if (var14 == 0) {
               this.waterScan.use();
               ChIiMGZwtV.mAMgmrromm(0, this.fXeLzBxNhR, 0L, -1L);
               ChIiMGZwtV.mAMgmrromm(1, var13, 0L, -1L);

               for (int[] var24 : var2) {
                  this.waterScan.push(var24[4], (var24[2] + 63) / 64, var24[5], var24[6], var6 * 5, 0, 0, 0);
                  ChIiMGZwtV.mbpeMCKFJb(1, 1);
               }

               ChIiMGZwtV.mmiwzvMBzf();
               ChIiMGZwtV.mNLWCmPKhT(var13, var6 * 20L, this.fQWZyGEsxz, 0L, 4L);
               if (this.fBREMBkndR != 0L) {
                  GL43C.glDeleteSync(this.fBREMBkndR);
               }

               this.fBREMBkndR = GL43C.glFenceSync(37143, 0);
            }
         }

         ChIiMGZwtV.mNHZljMNBP();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public @Nullable CmVZzDmnyo waterOut() {
      return this.waterOut;
   }

   @Override
   public @Nullable CmVZzDmnyo waterArgs() {
      return this.waterArgs;
   }

   @Override
   public void afterDraw() {
   }

   private void mnnWPlmslz(int var1, int var2) {
      if (this.fFRrrUhhek[0] == 0 || var1 != this.fCQuigKvLO || var2 != this.fyJnZMNaWM) {
         for (int var3 = 0; var3 < 2; var3++) {
            if (this.fFRrrUhhek[var3] != 0) {
               this.fwNQudVwRU.add(new Object[]{this.fFRrrUhhek[var3], this.fGjSaysmwd + 3L + 2L});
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

         this.fCQuigKvLO = var1;
         this.fyJnZMNaWM = var2;
         this.levels = var5;
         this.fpuhJTFTeD = false;
         this.flEacaTakV = var9 * 4L;

         for (int var8 = 0; var8 < 2; var8++) {
            this.fFRrrUhhek[var8] = ChIiMGZwtV.mECyhBIBej(var9 * 4L, 35050);
         }
      }
   }

   private static void mioJRokkbI(Object var0) {
      if (var0 instanceof Integer var1) {
         GL43C.glDeleteBuffers(var1);
      } else if (var0 instanceof CmVZzDmnyo var2) {
         var2.close();
      }
   }

   private void mpSsAFVvOS() {
      this.fwNQudVwRU.removeIf(var1 -> {
         if ((Long)var1[1] <= this.fGjSaysmwd) {
            mioJRokkbI(var1[0]);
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
            this.fXwjMTmQxr[var1],
            this.fwZRDXqaLT[var1],
            this.fOiMHBBkSO[var1],
            this.readbackMap[var1] == null ? 0 : this.readbackMap[var1].id(),
            this.flagsMap[var1] == null ? 0 : this.flagsMap[var1].id()
         }) {
            if (var5 != 0) {
               GL43C.glDeleteBuffers(var5);
            }
         }

         if (this.fRIJZQCKke[var1] != 0L) {
            GL43C.glDeleteSync(this.fRIJZQCKke[var1]);
         }
      }

      this.fwNQudVwRU.forEach(var0 -> mioJRokkbI(var0[0]));
      this.fwNQudVwRU.clear();

      for (ChIiMGZwtV.NSlvKCtDTI var15 : new ChIiMGZwtV.NSlvKCtDTI[]{
         this.fApjFzSGqu,
         this.fvadAQSMoN,
         this.fxQLsibLoH,
         this.fThRLEPgte,
         this.fSbAfhwbqi,
         this.fVXsZlXiLa,
         this.feriKfWqHM,
         this.fLREMcEzoE,
         this.fNYrhYYeaF
      }) {
         var15.delete();
      }

      if (this.fromVoxy != null) {
         this.fromVoxy.delete();
      }

      if (this.waterCull != null) {
         this.waterCull.delete();
         this.waterScan.delete();
      }

      if (this.fBREMBkndR != 0L) {
         GL43C.glDeleteSync(this.fBREMBkndR);
      }

      for (Object var16 : new Object[]{this.fDAIVwPmdW, this.fXeLzBxNhR, this.waterOut, this.waterArgs, this.fQWZyGEsxz}) {
         if (var16 != null && !(var16 instanceof Integer var18 && var18 == 0)) {
            mioJRokkbI(var16);
         }
      }

      GL43C.glDeleteSamplers(this.fYSoQlqJVv);

      for (int var17 : new int[]{
         this.fWLQvoDBjk,
         this.fUWCJTzXBw,
         this.fhixAOFNzx,
         this.foEdhDFiDS,
         this.fiWHlXsaNa,
         this.fZbYIhzEDT,
         this.fBADVnDLjO,
         this.ftnkzbNQbK,
         this.fFRrrUhhek[0],
         this.fFRrrUhhek[1]
      }) {
         if (var17 != 0) {
            GL43C.glDeleteBuffers(var17);
         }
      }

      this.fqXtZfApvl.close();
      this.fgnimYHEoj.close();
      this.fUjQwHjHrV.close();
      this.fmlnLFOASt.close();
      this.fdPWXvVEDr.close();
      ChIiMGZwtV.mNHZljMNBP();
   }
}
