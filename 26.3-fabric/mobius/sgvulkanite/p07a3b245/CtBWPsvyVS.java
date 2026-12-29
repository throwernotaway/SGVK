package mobius.sgvulkanite.p07a3b245;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.mojang.renderpearl.backend.vulkan.VulkanCommandEncoder;
import com.mojang.renderpearl.backend.vulkan.VulkanDevice;
import com.mojang.renderpearl.backend.vulkan.VulkanGpuBuffer;
import com.mojang.renderpearl.backend.vulkan.VulkanGpuSampler;
import com.mojang.renderpearl.backend.vulkan.VulkanGpuTextureView;
import java.nio.ByteBuffer;
import java.nio.LongBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p8d138c6b.CRmIlzgGyD;
import mobius.sgvulkanite.p8d138c6b.CvRHpTQXHG;
import mobius.sgvulkanite.p8d138c6b.CyirrmtdLu;
import mobius.sgvulkanite.p9b923859.CUbLKSIWTX;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.vulkan.KHRPushDescriptor;
import org.lwjgl.vulkan.VK12;
import org.lwjgl.vulkan.VkBufferCopy;
import org.lwjgl.vulkan.VkCommandBuffer;
import org.lwjgl.vulkan.VkDescriptorBufferInfo;
import org.lwjgl.vulkan.VkDescriptorImageInfo;
import org.lwjgl.vulkan.VkPhysicalDeviceProperties;
import org.lwjgl.vulkan.VkWriteDescriptorSet;
import org.lwjgl.vulkan.VkWriteDescriptorSet.Buffer;

public final class CtBWPsvyVS implements CRmIlzgGyD {
   private static final int fkNjGNfpyv = 2097152;
   private static final int fHFWeMEuWg = 16777216;
   private static final int fAzHtsSQUz = 8388608;
   private static final int fcSVMbvORA = 3;
   private static final int fGogvPTGYo = 256;
   private static final int fpLnfuRYiu = 5;
   private static final int fhQrntyraS = 368;
   private static final boolean frIFaCTsti = !Boolean.getBoolean("sgvulkanite.coarsefar");
   private static final int fUvcIOQfCh = 32;
   private final VulkanDevice fLUQynpwCq;
   private final CVoUnjoBDF.NBoWKlYjtt fScKwkefhh;
   public static final int QUAD_CULL_GROUPS = 4;
   private final CVoUnjoBDF.NBoWKlYjtt faCTbCKbys;
   private final CVoUnjoBDF.NBoWKlYjtt fmYDoavSMZ;
   private final CVoUnjoBDF.NBoWKlYjtt fTAsbHfrHj;
   private final CVoUnjoBDF.NBoWKlYjtt fXgbLAfDGD;
   public static final boolean REDUCE5 = !"false".equals(System.getProperty("sgvulkanite.reduce5"));
   private final CVoUnjoBDF.NBoWKlYjtt fuhmNJCjDj;
   private final CVoUnjoBDF.NBoWKlYjtt fOdFtvzNYP;
   private final CVoUnjoBDF.NBoWKlYjtt fHcxuEUKQH;
   private final CVoUnjoBDF.NytyOAgrwB fuUpSLcxDS;
   private static final int fmnKzbUglx = 256;
   private CVoUnjoBDF.NytyOAgrwB fWnXlvKtCe;
   private CVoUnjoBDF.NytyOAgrwB fecHFDjkbf;
   private int fTCbtPyXHa = 65536;
   private final CVoUnjoBDF.NytyOAgrwB fQFxVhupqp;
   private final CVoUnjoBDF.NytyOAgrwB fluEhkqGjp;
   private long[] fjiMkVcWiE = new long[0];
   private int[] fmcpeWrqBR = new int[0];
   private int[] fAbAjPfcnC = new int[0];
   private int[] fFjVwCtlRO = new int[0];
   private int[] fqPYIUryTH = new int[0];
   private int frNYJIXgUR;
   private static final boolean fwMARTqKxk = Boolean.getBoolean("sgvulkanite.nogroups");
   public volatile int lastGroups;
   private GpuBuffer fEpQDDSjpb;
   private int faBXkwyczA = 2097152;
   private int fDLzLmwPhh = Integer.MAX_VALUE;
   private CVoUnjoBDF.NytyOAgrwB fAUHBoxZcK;
   private CVoUnjoBDF.NytyOAgrwB fGWoAWkoSp;
   private int fvilIOdDCQ = 1048576;
   public final GpuBuffer args;
   public final GpuBuffer lateArgs;
   public static final int DRAW_CHUNK = 262144;
   public static final int DRAW_COMMAND = 20;
   public final GpuBuffer drawArgs;
   public final GpuBuffer lateDrawArgs;
   private final CVoUnjoBDF.NBoWKlYjtt fiytBCtcpc;
   private final CVoUnjoBDF.NytyOAgrwB[] fQwopKDBKH = new CVoUnjoBDF.NytyOAgrwB[3];
   private final CVoUnjoBDF.NytyOAgrwB[] ftbVCXRpZy = new CVoUnjoBDF.NytyOAgrwB[3];
   private final CVoUnjoBDF.NytyOAgrwB[] filCfjcMSp = new CVoUnjoBDF.NytyOAgrwB[3];
   private final Object[][] fuHHOgzfLC = new Object[3][];
   private final int[] fhcewWclAE = new int[3];
   private final List<Object[]> forhDJwwso = new ArrayList<>();
   private final CVoUnjoBDF.NytyOAgrwB fatDbajmnL;
   private static final int fisTnMhVVf = 1088;
   private volatile int fPjnJncltC;
   private volatile int fTZpBeKgJA;
   private volatile int fmnfpiwoaD;
   private final @Nullable GpuBuffer[] pyramids = new GpuBuffer[2];
   private int fkZDeLhKKV;
   private int fijoqxatVt;
   private int levels;
   private boolean fmZKqBzKHa;
   private final Matrix4f fgqmYhUMPR = new Matrix4f();
   private double fkRRWORjZu;
   private double fVfAxDubZa;
   private double fStmvaWdRY;
   private Object[] fbAqjVfajR = new Object[0];
   private boolean[] fxqmVrkYYQ = new boolean[0];
   private int fESvWqOlpa;
   private final long fNCQKSVBgD;
   private final float fgiuwlFXDy;
   private final boolean[] fhtOduDfLp = new boolean[3];
   private volatile double fzbKGsPipk;
   private volatile double ffUWBZrzvv;
   private long fDJMhDFffW;
   public boolean meshEarly;
   public boolean meshLate;
   private boolean fPtKtZmuUK;
   private long fxcOINMvUU;
   private CVoUnjoBDF.@Nullable NBoWKlYjtt meshArgs;
   private CVoUnjoBDF.@Nullable NBoWKlYjtt meshUsed;
   private long fDHlFIdrME;
   private final CtBWPsvyVS.NXtSouEQRI fioXLiMVLb = new CtBWPsvyVS.NXtSouEQRI();
   private final CtBWPsvyVS.NXtSouEQRI fAbDPvKxmg = new CtBWPsvyVS.NXtSouEQRI();
   private final CtBWPsvyVS.NXtSouEQRI fgOdcptwsQ = new CtBWPsvyVS.NXtSouEQRI();
   private boolean fUcqEqoOtG;
   private boolean fNmxOyIHPW;
   private boolean fkdxfBBlwj;
   private final Matrix4f fORQCnPdlg = new Matrix4f();
   private boolean fwUasUIKMz;
   private int fNrlwqsDYZ;
   private boolean fQzcYdivxo = true;
   private double fdxragAIVb;
   private double fYFlIfsuAc;
   private double fQgEjeWgON;
   public volatile double rawEarly;
   public volatile double rawLate;
   public volatile double rawDraw;
   private volatile double fAFmPVlvdy;
   private volatile double fRXCkezorz;
   public static volatile int extraBits;
   private static final String[] fPGstFltEy = new String[]{
      "lod_cull.comp",
      "lod_late.comp",
      "hiz_depth.comp",
      "hiz_reduce.comp",
      "hiz_reduce5.comp",
      "late_args.comp",
      "group_args.comp",
      "group_cull.comp",
      "draw_split.comp"
   };
   private static volatile boolean fdgssHYaOF;
   private final long[] fURquUeKpA = new long[3];
   private final boolean[] fZyFQUrdue = new boolean[3];
   private final int[][] fsAVUFsHQM = new int[3][];
   private final int[][] fZcpUlwxEM = new int[3][];
   private final int[][] fQzXaMrGMD = new int[3][];
   static final boolean REDUCE_CHECK = Boolean.getBoolean("sgvulkanite.reduce5check");
   private CVoUnjoBDF.@Nullable NytyOAgrwB checkA;
   private CVoUnjoBDF.@Nullable NytyOAgrwB checkB;
   private boolean fjbguOcNMq;
   private long fPTCLRxqPw;
   private boolean fnIgtrcFEL;
   private CVoUnjoBDF.NBoWKlYjtt fxXNpidgBX;
   public static volatile int dropSmall = Integer.getInteger("sgvulkanite.dropsmall", 0);
   public static volatile int cullBench = Integer.getInteger("sgvulkanite.cullbench", 0);
   private CVoUnjoBDF.@Nullable NBoWKlYjtt waterCull;
   private CVoUnjoBDF.@Nullable NBoWKlYjtt waterScan;
   private CVoUnjoBDF.@Nullable NytyOAgrwB waterKept;
   private CVoUnjoBDF.@Nullable NytyOAgrwB waterGroups;
   private @Nullable GpuBuffer waterOut;
   private @Nullable GpuBuffer waterArgs;
   private CVoUnjoBDF.@Nullable NytyOAgrwB waterReadback;
   private volatile int feuJNRirjA;
   private volatile int fjjqamDRZG;

   @Override
   public void limitVisible(int var1) {
      this.fDLzLmwPhh = var1;
   }

   @Override
   public GpuBuffer cullArgs() {
      return this.args;
   }

   private CtBWPsvyVS(VulkanDevice var1) {
      this.fLUQynpwCq = var1;
      this.fScKwkefhh = mRIRiGxlij(var1, "lod_cull.comp", 12, 0, 32);
      this.faCTbCKbys = mRIRiGxlij(var1, "lod_late.comp", 8, 0, 16);
      this.fmYDoavSMZ = mRIRiGxlij(var1, "hiz_depth.comp", 1, 1, 32);
      this.fTAsbHfrHj = mRIRiGxlij(var1, "hiz_reduce.comp", 1, 0, 32);
      this.fXgbLAfDGD = mRIRiGxlij(var1, "hiz_reduce5.comp", 1, 0, 96);
      this.fuhmNJCjDj = mRIRiGxlij(var1, "late_args.comp", 2, 0, 0);
      this.fOdFtvzNYP = mRIRiGxlij(var1, "group_args.comp", 2, 0, 16);
      this.fHcxuEUKQH = mRIRiGxlij(var1, "group_cull.comp", 8, 0, 32);
      this.fiytBCtcpc = mRIRiGxlij(var1, "draw_split.comp", 2, 0, 16);
      this.fWnXlvKtCe = CVoUnjoBDF.mHgLHrageO(var1, this.fTCbtPyXHa * 8L, 32, false);
      this.fuUpSLcxDS = CVoUnjoBDF.mHgLHrageO(var1, 16L, 288, false);
      this.fecHFDjkbf = CVoUnjoBDF.mHgLHrageO(var1, this.fTCbtPyXHa * 4L, 32, false);
      this.fQFxVhupqp = CVoUnjoBDF.mHgLHrageO(var1, 2048L, 34, false);
      this.fluEhkqGjp = CVoUnjoBDF.mHgLHrageO(var1, 3072L, 288, false);
      this.fEpQDDSjpb = mcczOZkFmL(this.faBXkwyczA);
      this.fAUHBoxZcK = CVoUnjoBDF.mHgLHrageO(var1, this.fvilIOdDCQ * 16L, 32, false);
      this.fGWoAWkoSp = CVoUnjoBDF.mHgLHrageO(var1, this.fvilIOdDCQ * 4L, 32, false);
      this.args = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite cull args", 792, 64L);
      this.lateArgs = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite late cull args", 792, 32L);
      this.drawArgs = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite draw args", 776, 1280L);
      this.lateDrawArgs = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite late draw args", 776, 1280L);
      this.fatDbajmnL = CVoUnjoBDF.mHgLHrageO(var1, 1088L, 2, true);
      MemoryUtil.memSet(MemoryUtil.memAddress(this.fatDbajmnL.bytes()), 0, 1088L);
      this.fatDbajmnL.flush(var1);
      this.fNCQKSVBgD = CVoUnjoBDF.mILHRklQoU(var1.vkDevice(), 15);
      MemoryStack var2 = MemoryStack.stackPush();

      try {
         VkPhysicalDeviceProperties var3 = VkPhysicalDeviceProperties.malloc(var2);
         VK12.vkGetPhysicalDeviceProperties(var1.vkDevice().getPhysicalDevice(), var3);
         this.fgiuwlFXDy = var3.limits().timestampPeriod();
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }
   }

   private static CVoUnjoBDF.NBoWKlYjtt mRIRiGxlij(VulkanDevice var0, String var1, int var2, int var3, int var4) {
      ByteBuffer var5 = CVoUnjoBDF.mQNioeeZze(CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/compute/" + var1), var1);

      try {
         return CVoUnjoBDF.mJAvVnSuvq(var0.vkDevice(), var5, var2, var3, var4);
      } finally {
         MemoryUtil.memFree(var5);
      }
   }

   @Override
   public double rawEarly() {
      return this.rawEarly;
   }

   @Override
   public double rawLate() {
      return this.rawLate;
   }

   @Override
   public double rawDraw() {
      return this.rawDraw;
   }

   @Override
   public int lastGroups() {
      return this.lastGroups;
   }

   @Override
   public int lastGroupsTested() {
      return this.fPjnJncltC;
   }

   @Override
   public GpuBuffer drawArgs() {
      return this.drawArgs;
   }

   @Override
   public GpuBuffer lateDrawArgs() {
      return this.lateDrawArgs;
   }

   @Override
   public double cullMillis() {
      return this.fzbKGsPipk;
   }

   @Override
   public String cullSplit() {
      return String.format(Locale.ROOT, "early %.2f late %.2f", this.fAFmPVlvdy, this.fRXCkezorz);
   }

   @Override
   public double drawMillis() {
      return this.ffUWBZrzvv;
   }

   @Override
   public int lastDeferred() {
      return this.fmnfpiwoaD;
   }

   @Override
   public int[] lastFails() {
      ByteBuffer var1 = this.fatDbajmnL.bytes();
      return new int[]{var1.getInt(36), var1.getInt(40), var1.getInt(44), var1.getInt(48)};
   }

   @Override
   public void takeResults(CRmIlzgGyD.NxYUCwJxsR var1) {
      for (int var2 = 0; var2 < this.fESvWqOlpa; var2++) {
         var1.result(this.fbAqjVfajR[var2], this.fxqmVrkYYQ[var2]);
         this.fbAqjVfajR[var2] = null;
      }

      this.fESvWqOlpa = 0;
   }

   private void mEBezuVtws(int var1) {
      Object[] var2 = this.fuHHOgzfLC[var1];
      CVoUnjoBDF.NytyOAgrwB var3 = this.ftbVCXRpZy[var1];
      if (var2 != null && var3 != null) {
         var3.invalidate(this.fLUQynpwCq);
         ByteBuffer var4 = var3.bytes();
         int var5 = this.fhcewWclAE[var1];
         if (this.fbAqjVfajR.length < var5) {
            this.fbAqjVfajR = new Object[var5 * 2];
            this.fxqmVrkYYQ = new boolean[var5 * 2];
         }

         int var6 = 0;

         for (int var7 = 0; var7 < var5; var7++) {
            if (var2[var7] != null) {
               this.fbAqjVfajR[var6] = var2[var7];
               this.fxqmVrkYYQ[var6++] = var4.getInt(var7 * 4) != 0;
            }
         }

         this.fhcewWclAE[var1] = 0;
         this.fESvWqOlpa = var6;
      }
   }

   private void mWUsbgemmN(int var1) {
      if (this.fhtOduDfLp[var1]) {
         MemoryStack var2 = MemoryStack.stackPush();

         try {
            LongBuffer var3 = var2.mallocLong(5);
            if (VK12.vkGetQueryPoolResults(this.fLUQynpwCq.vkDevice(), this.fNCQKSVBgD, var1 * 5, 5, var3, 8L, 1) == 0) {
               double var4 = (float)(var3.get(1) - var3.get(0) + (var3.get(3) - var3.get(2))) * this.fgiuwlFXDy / 1000000.0;
               this.rawEarly = (float)(var3.get(1) - var3.get(0)) * this.fgiuwlFXDy / 1000000.0;
               this.rawLate = (float)(var3.get(3) - var3.get(2)) * this.fgiuwlFXDy / 1000000.0;
               this.fAFmPVlvdy = this.fAFmPVlvdy * 0.9 + (float)(var3.get(1) - var3.get(0)) * this.fgiuwlFXDy / 1000000.0 * 0.1;
               this.fRXCkezorz = this.fRXCkezorz * 0.9 + (float)(var3.get(3) - var3.get(2)) * this.fgiuwlFXDy / 1000000.0 * 0.1;
               double var6 = (float)(var3.get(2) - var3.get(1) + (var3.get(4) - var3.get(3))) * this.fgiuwlFXDy / 1000000.0;
               this.rawDraw = var6;
               this.fzbKGsPipk = this.fzbKGsPipk * 0.9 + var4 * 0.1;
               this.ffUWBZrzvv = this.ffUWBZrzvv * 0.9 + var6 * 0.1;
            }
         } catch (Throwable var9) {
            if (var2 != null) {
               try {
                  var2.close();
               } catch (Throwable var8) {
                  var9.addSuppressed(var8);
               }
            }

            throw var9;
         }

         if (var2 != null) {
            var2.close();
         }
      }
   }

   @Override
   public void afterDraw() {
      int var1 = (int)(this.fDJMhDFffW % 3L);
      VulkanCommandEncoder var2 = CVoUnjoBDF.encoder(this.fLUQynpwCq);
      VkCommandBuffer var3 = var2.allocateAndBeginTransientCommandBuffer();
      VK12.vkCmdWriteTimestamp(var3, 8192, this.fNCQKSVBgD, var1 * 5 + 4);
      CVoUnjoBDF.mvVTEFXEWY(VK12.vkEndCommandBuffer(var3), "vkEndCommandBuffer");
      var2.execute(var3);
      this.fhtOduDfLp[var1] = true;
   }

   @Override
   public int lastVisible() {
      return this.fTZpBeKgJA;
   }

   private static GpuBuffer mcczOZkFmL(int var0) {
      return RenderSystem.getDevice().createBuffer(() -> "SGVulkanite visible quads", 264, var0 * 16L);
   }

   @Override
   public GpuBuffer visible() {
      return this.fEpQDDSjpb;
   }

   public int capacity() {
      return this.faBXkwyczA;
   }

   public static void warmSpirv() {
      if (!fdgssHYaOF && CVoUnjoBDF.device() != null) {
         fdgssHYaOF = true;
         Thread var0 = new Thread(() -> {
            for (String var3 : fPGstFltEy) {
               try {
                  MemoryUtil.memFree(CVoUnjoBDF.mQNioeeZze(CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/compute/" + var3), var3));
               } catch (RuntimeException var5) {
                  SGVulkanite.LOGGER.debug("SGVK D0334 {}", var3, var5);
               }
            }
         }, "SGVulkanite shader warmup");
         var0.setDaemon(true);
         var0.setPriority(1);
         var0.start();
      }
   }

   public static @Nullable CtBWPsvyVS tryCreate() {
      VulkanDevice var0 = CVoUnjoBDF.device();
      if (var0 == null) {
         return null;
      }

      try {
         long var1 = System.nanoTime();
         CtBWPsvyVS var3 = new CtBWPsvyVS(var0);
         SGVulkanite.LOGGER.info("SGVK D0332 {}", (System.nanoTime() - var1) / 1000000L);
         return var3;
      } catch (RuntimeException var4) {
         SGVulkanite.LOGGER.warn("GPU culling unavailable, drawing everything", var4);
         return null;
      }
   }

   private void mVWWhbINin() {
      this.fatDbajmnL.invalidate(this.fLUQynpwCq);
      ByteBuffer var1 = this.fatDbajmnL.bytes();
      this.fTZpBeKgJA = var1.getInt(20);
      int var2 = 0;

      for (int var3 = 0; var3 < 256; var3++) {
         var2 += var1.getInt(64 + var3 * 4);
      }

      this.fPjnJncltC = var2;
      int var5 = var1.getInt(28);
      this.fmnfpiwoaD = var5 + var1.getInt(52);
      if (this.fTZpBeKgJA > this.faBXkwyczA * 0.9 && this.faBXkwyczA < 16777216) {
         int var4 = this.faBXkwyczA;

         while (var4 < this.fTZpBeKgJA * 1.5 && var4 < 16777216) {
            var4 *= 2;
         }

         this.forhDJwwso.add(new Object[]{this.fEpQDDSjpb, this.fDJMhDFffW + 3L + 2L});
         this.faBXkwyczA = Math.min(var4, 16777216);
         this.fEpQDDSjpb = mcczOZkFmL(this.faBXkwyczA);
         SGVulkanite.LOGGER.info("SGVK D0333 {} {}", this.fTZpBeKgJA, this.faBXkwyczA);
      }

      if (var5 > this.fvilIOdDCQ * 0.9 && this.fvilIOdDCQ < 8388608) {
         int var6 = this.fvilIOdDCQ;

         while (var6 < var5 * 1.5 && var6 < 8388608) {
            var6 *= 2;
         }

         this.forhDJwwso.add(new Object[]{this.fAUHBoxZcK, this.fDJMhDFffW + 3L + 2L});
         this.forhDJwwso.add(new Object[]{this.fGWoAWkoSp, this.fDJMhDFffW + 3L + 2L});
         this.fvilIOdDCQ = Math.min(var6, 8388608);
         this.fAUHBoxZcK = CVoUnjoBDF.mHgLHrageO(this.fLUQynpwCq, this.fvilIOdDCQ * 16L, 32, false);
         this.fGWoAWkoSp = CVoUnjoBDF.mHgLHrageO(this.fLUQynpwCq, this.fvilIOdDCQ * 4L, 32, false);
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

      this.fDJMhDFffW++;
      this.mugotSSvpW();
      this.mVWWhbINin();
      this.fkdxfBBlwj = false;
      this.mnENlZzBvj(var13, var14);
      int var17 = (int)(this.fDJMhDFffW % 3L);
      this.mWUsbgemmN(var17);
      this.fhtOduDfLp[var17] = false;
      if (this.fURquUeKpA[var17] == 0L) {
         this.fURquUeKpA[var17] = -1L;
      }

      this.mEBezuVtws(var17);
      this.fORQCnPdlg.set(var6);
      this.fwUasUIKMz = var3;
      this.fNrlwqsDYZ = var4;
      this.fQzcYdivxo = var5;
      this.fdxragAIVb = var7;
      this.fYFlIfsuAc = var9;
      this.fQgEjeWgON = var11;
      int var18 = var2.size();
      if (var18 > 256) {
         return false;
      }

      int var19 = var1.size();
      boolean var20 = var15 >= 0L
         && this.fURquUeKpA[var17] == var15
         && this.fZyFQUrdue[var17] == var3
         && this.fZcpUlwxEM[var17] != null
         && this.fZcpUlwxEM[var17].length == var18
         && this.fQwopKDBKH[var17] != null;
      int[] var21;
      int[] var22;
      int[] var23;
      if (var20) {
         var21 = this.fsAVUFsHQM[var17];
         var22 = this.fZcpUlwxEM[var17];
         var23 = this.fQzXaMrGMD[var17];
      } else {
         var21 = new int[var18];

         for (CvRHpTQXHG.NbQyEZYGHw var25 : var1) {
            var21[var25.arena()]++;
         }

         var22 = new int[var18];
         var23 = new int[var18];
      }

      long var57 = 0L;

      for (int var26 = 0; var26 < var18; var26++) {
         if (!var20) {
            var22[var26] = (int)var57;
         }

         var57 += (var21[var26] * 32L + 256L - 1L) / 256L * 256L;
      }

      CVoUnjoBDF.NytyOAgrwB var58 = this.fQwopKDBKH[var17];
      if (var58 == null || var58.size() < Math.max(var57, 32L)) {
         if (var58 != null) {
            this.forhDJwwso.add(new Object[]{var58, this.fDJMhDFffW + 3L + 2L});
         }

         var58 = CVoUnjoBDF.mHgLHrageO(this.fLUQynpwCq, Math.max(var57 * 2L, 65536L), 32, true);
         this.fQwopKDBKH[var17] = var58;
         var20 = false;
         Arrays.fill(var23, 0);
      }

      CVoUnjoBDF.NytyOAgrwB var27 = this.ftbVCXRpZy[var17];
      if (var27 == null || var27.size() < var19 * 4L) {
         if (var27 != null) {
            this.forhDJwwso.add(new Object[]{var27, this.fDJMhDFffW + 3L + 2L});
         }

         var27 = CVoUnjoBDF.mHgLHrageO(this.fLUQynpwCq, Math.max(var19 * 8L, 16384L), 34, true);
         this.ftbVCXRpZy[var17] = var27;
      }

      CVoUnjoBDF.NytyOAgrwB var28 = this.filCfjcMSp[var17];
      if (var28 == null) {
         var28 = CVoUnjoBDF.mHgLHrageO(this.fLUQynpwCq, 512L, 32, true);
         this.filCfjcMSp[var17] = var28;
      }

      Object[] var29 = this.fuHHOgzfLC[var17];
      if (var29 == null || var29.length < var19) {
         var29 = new Object[Math.max(var19 * 2, 1024)];
         this.fuHHOgzfLC[var17] = var29;
         var20 = false;
         Arrays.fill(var23, 0);
      }

      this.fhcewWclAE[var17] = var19;
      if (!var20) {
         ByteBuffer var30 = var58.bytes();
         int[] var31 = new int[var18];

         for (int var32 = 0; var32 < var19; var32++) {
            CvRHpTQXHG.NbQyEZYGHw var33 = (CvRHpTQXHG.NbQyEZYGHw)var1.get(var32);
            int var34 = var33.arena();
            int var35 = var22[var34] + var31[var34]++ * 32;
            int var36 = var3 ? var33.count() : var33.count() / 2;
            int var37 = Integer.numberOfTrailingZeros(Math.max(1, var33.width() >> 5));
            var30.putInt(var35, var33.offset() * 2)
               .putInt(var35 + 4, var36)
               .putInt(var35 + 8, var23[var34])
               .putInt(var35 + 12, var33.owner() == CvRHpTQXHG.GHOST ? var32 | -2147483648 : var32)
               .putInt(var35 + 16, var33.ox())
               .putInt(var35 + 20, var33.oz())
               .putInt(var35 + 24, var37 | var33.packY())
               .putInt(var35 + 28, var3 && !fwMARTqKxk && var33.boxes() >= 0 ? var33.boxes() * 2 : -1);
            var23[var34] += var36 + 63 >> 6;
            var29[var32] = var33.owner();
         }

         var58.flush(this.fLUQynpwCq);
         this.fURquUeKpA[var17] = var15;
         this.fZyFQUrdue[var17] = var3;
         this.fsAVUFsHQM[var17] = var21;
         this.fZcpUlwxEM[var17] = var22;
         this.fQzXaMrGMD[var17] = var23;
      }

      this.mPwdTmDNLo(var28);
      int[] var59 = new int[var18];
      int var60 = 0;

      for (int var61 = 0; var61 < var18; var61++) {
         var59[var61] = var60;
         var60 += var23[var61];
      }

      this.lastGroups = var60;
      if (var60 > this.fTCbtPyXHa) {
         this.forhDJwwso.add(new Object[]{this.fecHFDjkbf, this.fDJMhDFffW + 3L + 2L});
         this.forhDJwwso.add(new Object[]{this.fWnXlvKtCe, this.fDJMhDFffW + 3L + 2L});

         while (this.fTCbtPyXHa < var60) {
            this.fTCbtPyXHa *= 2;
         }

         this.fecHFDjkbf = CVoUnjoBDF.mHgLHrageO(this.fLUQynpwCq, this.fTCbtPyXHa * 4L, 32, false);
         this.fWnXlvKtCe = CVoUnjoBDF.mHgLHrageO(this.fLUQynpwCq, this.fTCbtPyXHa * 8L, 32, false);
      }

      long[] var62 = new long[var18];

      for (int var63 = 0; var63 < var18; var63++) {
         var62[var63] = ((VulkanGpuBuffer)var2.get(var63)).vkBuffer();
      }

      this.fjiMkVcWiE = var62;
      this.fmcpeWrqBR = var22;
      this.fAbAjPfcnC = var21;
      this.fFjVwCtlRO = var23;
      this.fqPYIUryTH = var59;
      this.frNYJIXgUR = var18;
      VulkanCommandEncoder var64 = CVoUnjoBDF.encoder(this.fLUQynpwCq);
      VkCommandBuffer var65 = var64.allocateAndBeginTransientCommandBuffer();
      long var66 = ((VulkanGpuBuffer)this.args).vkBuffer();
      long var67 = ((VulkanGpuBuffer)this.lateArgs).vkBuffer();
      long var39 = ((VulkanGpuBuffer)this.fEpQDDSjpb).vkBuffer();
      long var41 = ((VulkanGpuBuffer)this.pyramids[(int)(this.fDJMhDFffW + 1L & 1L)]).vkBuffer();
      MemoryStack var43 = MemoryStack.stackPush();

      try {
         CWMLfxCjFb var44 = CWMLfxCjFb.get();
         VK12.vkCmdResetQueryPool(var65, this.fNCQKSVBgD, var17 * 5, 5);
         VK12.vkCmdWriteTimestamp(var65, 1, this.fNCQKSVBgD, var17 * 5);
         CVoUnjoBDF.mkJUbqBnXo(var65, var43);
         VK12.vkCmdUpdateBuffer(
            var65, var66, 0L, var43.ints(new int[]{0, 1, 0, 0, 0, 0, Math.min(this.faBXkwyczA, this.fDLzLmwPhh), 0, this.fvilIOdDCQ, 0, 0, 0, 0, 0})
         );
         VK12.vkCmdFillBuffer(var65, this.fQFxVhupqp.handle(), 0L, -1L, 0);
         VK12.vkCmdUpdateBuffer(var65, var67, 0L, var43.ints(new int[]{0, 1, 0, 0, 0}));
         VK12.vkCmdFillBuffer(var65, ((VulkanGpuBuffer)this.lateDrawArgs).vkBuffer(), 0L, -1L, 0);
         VK12.vkCmdFillBuffer(var65, var27.handle(), 0L, -1L, 0);
         CVoUnjoBDF.mnmpDIqlOt(var65, var43);
         if (var44 != null) {
            var44.mark(var65, "cull setup");
         }

         VK12.vkCmdBindPipeline(var65, 1, this.fHcxuEUKQH.pipeline());

         for (int var45 = 0; var45 < var18; var45++) {
            if (var21[var45] != 0) {
               MemoryStack var46 = var43.push();

               try {
                  this.mKsiXGqvcd(var65, var46, var45, var41, 0);
                  int var47 = (var23[var45] + 63) / 64;
                  VK12.vkCmdDispatch(var65, Math.min(var47, 65535), (var47 + 65534) / 65535, 1);
               } catch (Throwable var55) {
                  if (var46 != null) {
                     try {
                        var46.close();
                     } catch (Throwable var53) {
                        var55.addSuppressed(var53);
                     }
                  }

                  throw var55;
               }

               if (var46 != null) {
                  var46.close();
               }
            }
         }

         CVoUnjoBDF.mnmpDIqlOt(var65, var43);
         VK12.vkCmdCopyBuffer(var65, this.fQFxVhupqp.handle(), this.fatDbajmnL.handle(), VkBufferCopy.calloc(1, var43).srcOffset(0L).dstOffset(64L).size(1024L));
         CWMLfxCjFb var68 = CWMLfxCjFb.get();
         if (var68 != null) {
            var68.mark(var65, "group cull");
         }

         this.fPtKtZmuUK = false;
         if (this.meshEarly && this.fioXLiMVLb.mZwpNwJSEd(var65, var43, var18, 0)) {
            this.fPtKtZmuUK = true;
            this.fxcOINMvUU = var41;
            VK12.vkCmdFillBuffer(var65, ((VulkanGpuBuffer)this.drawArgs).vkBuffer(), 0L, -1L, 0);
            CVoUnjoBDF.mOYintbIxn(var65, var43);
         } else {
            this.mgpIeFCqmq(var65, var43, var41, var67, 0);
            if ((CvRHpTQXHG.ablate & 8) != 0) {
               int var69 = cullBench;
               cullBench = extraBits | 12;
               VK12.vkCmdBindPipeline(var65, 1, this.fScKwkefhh.pipeline());

               for (int var70 = 0; var70 < this.frNYJIXgUR; var70++) {
                  if (this.fAbAjPfcnC[var70] != 0) {
                     MemoryStack var48 = var43.push();

                     try {
                        this.mxMDLOfhzm(var65, var48, var70, var41, var67, 0);
                        VK12.vkCmdDispatchIndirect(var65, this.fluEhkqGjp.handle(), var70 * 12L);
                     } catch (Throwable var54) {
                        if (var48 != null) {
                           try {
                              var48.close();
                           } catch (Throwable var52) {
                              var54.addSuppressed(var52);
                           }
                        }

                        throw var54;
                     }

                     if (var48 != null) {
                        var48.close();
                     }
                  }
               }

               cullBench = var69;
               CVoUnjoBDF.mnmpDIqlOt(var65, var43);
            }

            if (var68 != null) {
               var68.mark(var65, "quad cull");
            }

            this.miBMzYBwRD(var65, var43, var66, this.drawArgs);
         }

         VK12.vkCmdWriteTimestamp(var65, 8192, this.fNCQKSVBgD, var17 * 5 + 1);
      } catch (Throwable var56) {
         if (var43 != null) {
            try {
               var43.close();
            } catch (Throwable var51) {
               var56.addSuppressed(var51);
            }
         }

         throw var56;
      }

      if (var43 != null) {
         var43.close();
      }

      CVoUnjoBDF.mvVTEFXEWY(VK12.vkEndCommandBuffer(var65), "vkEndCommandBuffer");
      var64.execute(var65);
      return true;
   }

   private void mPwdTmDNLo(CVoUnjoBDF.NytyOAgrwB var1) {
      ByteBuffer var2 = var1.bytes();
      int var3 = (int)Math.floor(this.fdxragAIVb);
      int var4 = (int)Math.floor(this.fYFlIfsuAc);
      int var5 = (int)Math.floor(this.fQgEjeWgON);
      int var6 = (int)Math.floor(this.fkRRWORjZu);
      int var7 = (int)Math.floor(this.fVfAxDubZa);
      int var8 = (int)Math.floor(this.fStmvaWdRY);
      this.fORQCnPdlg.get(0, var2);
      this.fgqmYhUMPR.get(64, var2);
      var2.putInt(128, var3).putInt(132, var4).putInt(136, var5).putInt(140, 0);
      var2.putFloat(144, (float)(this.fdxragAIVb - var3))
         .putFloat(148, (float)(this.fYFlIfsuAc - var4))
         .putFloat(152, (float)(this.fQgEjeWgON - var5))
         .putFloat(156, 0.0F);
      var2.putInt(160, var6).putInt(164, var7).putInt(168, var8).putInt(172, 0);
      var2.putFloat(176, (float)(this.fkRRWORjZu - var6))
         .putFloat(180, (float)(this.fVfAxDubZa - var7))
         .putFloat(184, (float)(this.fStmvaWdRY - var8))
         .putFloat(188, 0.0F);
      var2.putFloat(192, this.fkZDeLhKKV).putFloat(196, this.fijoqxatVt).putFloat(200, this.levels).putFloat(204, this.fmZKqBzKHa ? 1.0F : 0.0F);
      var2.putInt(208, this.fNrlwqsDYZ)
         .putInt(212, this.fwUasUIKMz ? 1 : 0)
         .putInt(216, this.fQzcYdivxo ? 1 : 0)
         .putInt(220, CvRHpTQXHG.bothSides(this.fdxragAIVb, this.fYFlIfsuAc, this.fQgEjeWgON) ? 512 : 0);
      high(this.fORQCnPdlg).get(224, var2);
      high(this.fgqmYhUMPR).get(288, var2);
      var2.putFloat(352, CyirrmtdLu.mDETAOOocU()).putFloat(356, CyirrmtdLu.mhNfTqseDV()).putFloat(360, CyirrmtdLu.mjHpczyPia(this.fYFlIfsuAc));
      var1.flush(this.fLUQynpwCq);
   }

   public static Matrix4f high(Matrix4fc var0) {
      float[] var1 = var0.get(new float[16]);
      if (!frIFaCTsti) {
         return new Matrix4f(var0);
      }

      for (int var2 = 0; var2 < 4; var2++) {
         float var3 = Math.max(Math.abs(var1[var2]), Math.max(Math.abs(var1[4 + var2]), Math.abs(var1[8 + var2])));
         float var4 = var3 == 0.0F ? 1.0F : Math.scalb(1.0F, Math.getExponent(var3) - 9);

         for (int var5 = 0; var5 < 4; var5++) {
            var1[var5 * 4 + var2] = var5 == 3 ? 0.0F : (float)((double)((long)(var1[var5 * 4 + var2] / var4)) * var4);
         }
      }

      return new Matrix4f().set(var1);
   }

   private void mcdMxjnxBd(VkCommandBuffer var1, MemoryStack var2, long var3, int var5, int var6) {
      VK12.vkCmdBindPipeline(var1, 1, this.fTAsbHfrHj.pipeline());
      mRmKPZokaH(var1, var2, this.fTAsbHfrHj, new long[]{var3}, new long[]{0L}, new long[]{-1L});
      int var7 = 0;

      for (int var8 = 2; var8 <= this.levels; var8++) {
         int var9 = var5 + 1 >> 1;
         int var10 = var6 + 1 >> 1;
         int var11 = var7 + var5 * var6;
         VK12.vkCmdPushConstants(var1, this.fTAsbHfrHj.layout(), 32, 0, var2.ints(new int[]{var7, var5, var6, 0, var11, var9, var10, 0}));
         VK12.vkCmdDispatch(var1, var9 + 7 >> 3, var10 + 7 >> 3, 1);
         CVoUnjoBDF.mnmpDIqlOt(var1, var2);
         var7 = var11;
         var5 = var9;
         var6 = var10;
      }
   }

   private void mGAhOinvps(VkCommandBuffer var1, MemoryStack var2, long var3, int var5, int var6) {
      VK12.vkCmdBindPipeline(var1, 1, this.fXgbLAfDGD.pipeline());
      mRmKPZokaH(var1, var2, this.fXgbLAfDGD, new long[]{var3}, new long[]{0L}, new long[]{-1L});
      int var7 = 0;
      int var8 = 1;

      while (var8 < this.levels) {
         int var9 = Math.min(5, this.levels - var8);
         int[] var10 = new int[24];
         var10[0] = var7;
         var10[1] = var5;
         var10[2] = var6;
         var10[3] = var9;
         int var11 = var7 + var5 * var6;
         int var12 = var5;
         int var13 = var6;

         for (int var14 = 0; var14 < var9; var14++) {
            var12 = var12 + 1 >> 1;
            var13 = var13 + 1 >> 1;
            var10[4 + var14 * 4] = var11;
            var10[5 + var14 * 4] = var12;
            var10[6 + var14 * 4] = var13;
            var11 += var12 * var13;
         }

         VK12.vkCmdPushConstants(var1, this.fXgbLAfDGD.layout(), 32, 0, var2.ints(var10));
         VK12.vkCmdDispatch(var1, (var5 + 1 >> 1) + 15 >> 4, (var6 + 1 >> 1) + 15 >> 4, 1);
         CVoUnjoBDF.mnmpDIqlOt(var1, var2);
         var7 = var10[4 + (var9 - 1) * 4];
         var5 = var12;
         var6 = var13;
         var8 += var9;
      }
   }

   private void mXlANOKHsF(VkCommandBuffer var1, MemoryStack var2, long var3, int var5, int var6) {
      long var7 = 0L;
      int var9 = var5;
      int var10 = var6;

      for (int var11 = 1; var11 <= this.levels; var11++) {
         var7 += (long)var9 * var10;
         var9 = var9 + 1 >> 1;
         var10 = var10 + 1 >> 1;
      }

      if (this.checkA == null || this.checkA.size() < var7 * 4L) {
         this.checkA = CVoUnjoBDF.mHgLHrageO(this.fLUQynpwCq, var7 * 4L, 2, true);
         this.checkB = CVoUnjoBDF.mHgLHrageO(this.fLUQynpwCq, var7 * 4L, 2, true);
      }

      VK12.vkCmdCopyBuffer(var1, var3, this.checkA.handle(), VkBufferCopy.calloc(1, var2).srcOffset(0L).dstOffset(0L).size(var7 * 4L));
      CVoUnjoBDF.mnmpDIqlOt(var1, var2);
      this.mcdMxjnxBd(var1, var2, var3, var5, var6);
      VK12.vkCmdCopyBuffer(var1, var3, this.checkB.handle(), VkBufferCopy.calloc(1, var2).srcOffset(0L).dstOffset(0L).size(var7 * 4L));
      CVoUnjoBDF.mnmpDIqlOt(var1, var2);
      this.fPTCLRxqPw = var7;
      this.fjbguOcNMq = true;
   }

   private void mYRkMnvarF() {
      if (this.fjbguOcNMq && this.checkA != null && this.checkB != null) {
         this.fjbguOcNMq = false;
         VK12.vkDeviceWaitIdle(this.fLUQynpwCq.vkDevice());
         this.checkA.invalidate(this.fLUQynpwCq);
         this.checkB.invalidate(this.fLUQynpwCq);
         ByteBuffer var1 = this.checkA.bytes();
         ByteBuffer var2 = this.checkB.bytes();
         byte var3 = 0;

         for (int var4 = 0; var4 < this.fPTCLRxqPw; var4++) {
            var3 += var1.getInt(var4 * 4) != var2.getInt(var4 * 4) ? 1 : 0;
         }

         SGVulkanite.LOGGER
            .info(
               "sgvulkanite reduce5check frame {}: {} of {} texels differ ({}x{}, {} levels)",
               new Object[]{this.fDJMhDFffW, Integer.valueOf(var3), this.fPTCLRxqPw, this.fkZDeLhKKV, this.fijoqxatVt, this.levels}
            );
      }
   }

   @Override
   public void cullLate(GpuTextureView var1) {
      this.cullLate(var1, null, null);
   }

   public void cullLate(GpuTextureView var1, @Nullable GpuTextureView var2, @Nullable Matrix4fc var3) {
      boolean var4 = var2 != null && var3 != null && var2.getWidth(0) == var1.getWidth(0) && var2.getHeight(0) == var1.getHeight(0);
      if (var4 && this.fxXNpidgBX == null) {
         this.fxXNpidgBX = mRIRiGxlij(this.fLUQynpwCq, "hiz_depth_vitrail.comp", 1, 2, 96);
      }

      int var5 = (int)(this.fDJMhDFffW % 3L);
      GpuBuffer var6 = this.pyramids[(int)(this.fDJMhDFffW & 1L)];
      if (var1.getWidth(0) == this.fkZDeLhKKV && var1.getHeight(0) == this.fijoqxatVt) {
         CUbLKSIWTX.Frame var7 = CUbLKSIWTX.current;
         boolean var8 = var7 != null && var7.detached();
         boolean var9 = var8 && this.fmZKqBzKHa && this.fnIgtrcFEL && CUbLKSIWTX.fcFhRqPyil;
         boolean var10 = var8 && !var9;
         long var11 = ((VulkanGpuSampler)RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)).vkSampler();
         VulkanCommandEncoder var13 = CVoUnjoBDF.encoder(this.fLUQynpwCq);
         VkCommandBuffer var14 = var13.allocateAndBeginTransientCommandBuffer();
         long var15 = ((VulkanGpuBuffer)this.args).vkBuffer();
         long var17 = ((VulkanGpuBuffer)this.lateArgs).vkBuffer();
         long var19 = ((VulkanGpuBuffer)var6).vkBuffer();
         MemoryStack var21 = MemoryStack.stackPush();

         try {
            VK12.vkCmdWriteTimestamp(var14, 1, this.fNCQKSVBgD, var5 * 5 + 2);
            CVoUnjoBDF.mkJUbqBnXo(var14, var21);
            int var22 = this.fkZDeLhKKV + 1 >> 1;
            int var23 = this.fijoqxatVt + 1 >> 1;
            CVoUnjoBDF.NBoWKlYjtt var24 = var4 ? this.fxXNpidgBX : this.fmYDoavSMZ;
            if (var9) {
               GpuBuffer var25 = this.pyramids[(int)(this.fDJMhDFffW + 1L & 1L)];
               VK12.vkCmdCopyBuffer(
                  var14,
                  ((VulkanGpuBuffer)var25).vkBuffer(),
                  var19,
                  VkBufferCopy.calloc(1, var21).srcOffset(0L).dstOffset(0L).size(Math.min(var25.size(), var6.size()))
               );
               CVoUnjoBDF.mnmpDIqlOt(var14, var21);
            } else if (!var10) {
               VK12.vkCmdBindPipeline(var14, 1, var24.pipeline());
               Buffer var34 = VkWriteDescriptorSet.calloc(var4 ? 3 : 2, var21);
               ((VkWriteDescriptorSet)var34.get(0))
                  .sType$Default()
                  .dstBinding(0)
                  .descriptorCount(1)
                  .descriptorType(7)
                  .pBufferInfo(VkDescriptorBufferInfo.calloc(1, var21).buffer(var19).offset(0L).range(-1L));
               ((VkWriteDescriptorSet)var34.get(1))
                  .sType$Default()
                  .dstBinding(1)
                  .descriptorCount(1)
                  .descriptorType(1)
                  .pImageInfo(VkDescriptorImageInfo.calloc(1, var21).sampler(var11).imageView(((VulkanGpuTextureView)var1).vkImageView()).imageLayout(1));
               if (var4) {
                  ((VkWriteDescriptorSet)var34.get(2))
                     .sType$Default()
                     .dstBinding(2)
                     .descriptorCount(1)
                     .descriptorType(1)
                     .pImageInfo(VkDescriptorImageInfo.calloc(1, var21).sampler(var11).imageView(((VulkanGpuTextureView)var2).vkImageView()).imageLayout(1));
               }

               KHRPushDescriptor.vkCmdPushDescriptorSetKHR(var14, 1, var24.layout(), 0, var34);
               if (var4) {
                  ByteBuffer var26 = var21.malloc(96);
                  var26.asIntBuffer().put(new int[]{0, var22, var23, 0, this.fkZDeLhKKV, this.fijoqxatVt, 0, 0});
                  var3.get(32, var26);
                  VK12.vkCmdPushConstants(var14, var24.layout(), 32, 0, var26);
               } else {
                  VK12.vkCmdPushConstants(var14, var24.layout(), 32, 0, var21.ints(new int[]{0, var22, var23, 0, this.fkZDeLhKKV, this.fijoqxatVt, 0, 0}));
               }

               VK12.vkCmdDispatch(var14, var22 + 7 >> 3, var23 + 7 >> 3, 1);
               CVoUnjoBDF.mnmpDIqlOt(var14, var21);
               if (REDUCE5) {
                  this.mGAhOinvps(var14, var21, var19, var22, var23);
                  if (REDUCE_CHECK && this.fDJMhDFffW % 60L == 0L) {
                     this.mXlANOKHsF(var14, var21, var19, var22, var23);
                  }
               } else {
                  this.mcdMxjnxBd(var14, var21, var19, var22, var23);
               }
            }

            CWMLfxCjFb var35 = CWMLfxCjFb.get();
            if (var35 != null) {
               var35.mark(var14, "depth pyramid");
            }

            this.fkdxfBBlwj = true;
            VK12.vkCmdCopyBuffer(var14, var15, var17, VkBufferCopy.calloc(1, var21).srcOffset(0L).dstOffset(8L).size(4L));
            VK12.vkCmdBindPipeline(var14, 1, this.fuhmNJCjDj.pipeline());
            mRmKPZokaH(var14, var21, this.fuhmNJCjDj, new long[]{var15, this.fuUpSLcxDS.handle()}, new long[]{0L, 0L}, new long[]{-1L, -1L});
            VK12.vkCmdDispatch(var14, 1, 1, 1);
            CVoUnjoBDF.mnmpDIqlOt(var14, var21);
            VK12.vkCmdBindPipeline(var14, 1, this.faCTbCKbys.pipeline());
            mRmKPZokaH(
               var14,
               var21,
               this.faCTbCKbys,
               new long[]{
                  this.fAUHBoxZcK.handle(),
                  this.fGWoAWkoSp.handle(),
                  ((VulkanGpuBuffer)this.fEpQDDSjpb).vkBuffer(),
                  var15,
                  var17,
                  this.ftbVCXRpZy[var5].handle(),
                  var19,
                  this.filCfjcMSp[var5].handle()
               },
               new long[]{0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L},
               new long[]{-1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L}
            );
            VK12.vkCmdPushConstants(var14, this.faCTbCKbys.layout(), 32, 0, var21.ints(0, 0, 0, 0));
            VK12.vkCmdDispatchIndirect(var14, this.fuUpSLcxDS.handle(), 0L);
            CVoUnjoBDF.mnmpDIqlOt(var14, var21);
            if (this.fwUasUIKMz && this.fQzcYdivxo) {
               VK12.vkCmdFillBuffer(var14, this.fQFxVhupqp.handle(), 0L, 1024L, 0);
               CVoUnjoBDF.mnmpDIqlOt(var14, var21);
               this.mnrBEESqOl(var14, var21, 256, 64);
               VK12.vkCmdBindPipeline(var14, 1, this.fHcxuEUKQH.pipeline());

               for (int var36 = 0; var36 < this.frNYJIXgUR; var36++) {
                  if (this.fAbAjPfcnC[var36] != 0) {
                     MemoryStack var27 = var21.push();

                     try {
                        this.mKsiXGqvcd(var14, var27, var36, var19, 1);
                        VK12.vkCmdDispatchIndirect(var14, this.fluEhkqGjp.handle(), var36 * 12L);
                     } catch (Throwable var32) {
                        if (var27 != null) {
                           try {
                              var27.close();
                           } catch (Throwable var31) {
                              var32.addSuppressed(var31);
                           }
                        }

                        throw var32;
                     }

                     if (var27 != null) {
                        var27.close();
                     }
                  }
               }

               CVoUnjoBDF.mnmpDIqlOt(var14, var21);
               this.mgpIeFCqmq(var14, var21, var19, var17, 1);
            }

            this.miBMzYBwRD(var14, var21, var17, this.lateDrawArgs);
            this.fUcqEqoOtG = this.meshLate && this.fAbDPvKxmg.mZwpNwJSEd(var14, var21, 1, 2);
            VK12.vkCmdCopyBuffer(var14, var15, this.fatDbajmnL.handle(), VkBufferCopy.calloc(1, var21).srcOffset(0L).dstOffset(0L).size(56L));
            CVoUnjoBDF.mOYintbIxn(var14, var21);
            VK12.vkCmdWriteTimestamp(var14, 8192, this.fNCQKSVBgD, var5 * 5 + 3);
         } catch (Throwable var33) {
            if (var21 != null) {
               try {
                  var21.close();
               } catch (Throwable var30) {
                  var33.addSuppressed(var30);
               }
            }

            throw var33;
         }

         if (var21 != null) {
            var21.close();
         }

         CVoUnjoBDF.mvVTEFXEWY(VK12.vkEndCommandBuffer(var14), "vkEndCommandBuffer");
         var13.execute(var14);
         this.mYRkMnvarF();
         if (var8) {
            this.fmZKqBzKHa = var9;
         } else {
            this.fnIgtrcFEL = var7 != null;
            this.fmZKqBzKHa = true;
            this.fgqmYhUMPR.set(this.fORQCnPdlg);
            this.fkRRWORjZu = this.fdxragAIVb;
            this.fVfAxDubZa = this.fYFlIfsuAc;
            this.fStmvaWdRY = this.fQgEjeWgON;
         }
      } else {
         this.fmZKqBzKHa = false;
      }
   }

   private boolean mUiYqvFwek() {
      try {
         if (this.meshArgs == null) {
            this.meshArgs = mRIRiGxlij(this.fLUQynpwCq, "mesh_args.comp", 4, 0, 16);
         }

         if (this.meshUsed == null) {
            this.meshUsed = mRIRiGxlij(this.fLUQynpwCq, "mesh_used.comp", 1, 0, 0);
         }

         return true;
      } catch (RuntimeException var2) {
         CtsUICnAEl.fail("mesh_args.comp / mesh_used.comp", var2);
         return false;
      }
   }

   public void meshMasks(GpuBuffer var1) {
      this.fDHlFIdrME = ((VulkanGpuBuffer)var1).vkBuffer();
   }

   public boolean meshPending() {
      return this.fPtKtZmuUK;
   }

   public boolean lateMeshReady() {
      return this.fUcqEqoOtG;
   }

   public boolean prepareStillMesh() {
      VulkanCommandEncoder var1 = CVoUnjoBDF.encoder(this.fLUQynpwCq);
      VkCommandBuffer var2 = var1.allocateAndBeginTransientCommandBuffer();
      MemoryStack var3 = MemoryStack.stackPush();

      try {
         this.fNmxOyIHPW = this.fgOdcptwsQ.mZwpNwJSEd(var2, var3, 1, 1);
      } catch (Throwable var7) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (var3 != null) {
         var3.close();
      }

      CVoUnjoBDF.mvVTEFXEWY(VK12.vkEndCommandBuffer(var2), "vkEndCommandBuffer");
      var1.execute(var2);
      return this.fNmxOyIHPW;
   }

   public void drawEarlyMesh(CtsUICnAEl.NpLPQWCSgj var1, boolean var2) {
      if (this.fPtKtZmuUK && var1.mxLuHAySVj(CtsUICnAEl.program(0, var2))) {
         int var3 = (int)(this.fDJMhDFffW % 3L);
         var1.mDqrfldgzP("Visible", this.fEpQDDSjpb)
            .mDqrfldgzP("VisibleIn", this.fEpQDDSjpb)
            .mDqrfldgzP("Args", this.args)
            .mAqrswsaiI("Deferred", this.fAUHBoxZcK.handle(), 0L, -1L)
            .mAqrswsaiI("DeferredJob", this.fGWoAWkoSp.handle(), 0L, -1L)
            .mAqrswsaiI("Flags", this.ftbVCXRpZy[var3].handle(), 0L, -1L)
            .mAqrswsaiI("Pyramid", this.fxcOINMvUU, 0L, -1L)
            .mAqrswsaiI("Frame", this.filCfjcMSp[var3].handle(), 0L, -1L)
            .mAqrswsaiI("Masks", this.fDHlFIdrME, 0L, -1L)
            .mAqrswsaiI("Survivors", this.fWnXlvKtCe.handle(), 0L, -1L)
            .mAqrswsaiI("Counts", this.fQFxVhupqp.handle(), 0L, -1L);

         for (int var4 = 0; var4 < this.frNYJIXgUR; var4++) {
            if (this.fAbAjPfcnC[var4] != 0) {
               var1.mAqrswsaiI("Arena", this.fjiMkVcWiE[var4], 0L, -1L)
                  .mAqrswsaiI("Jobs", this.fQwopKDBKH[var3].handle(), this.fmcpeWrqBR[var4], this.fAbAjPfcnC[var4] * 32L);
               if (!var1.morXCyYfJQ()) {
                  CtsUICnAEl.fail("bindings of the early mesh draw", null);
                  return;
               }

               var1.mPaegGyPca(this.fAbAjPfcnC[var4], this.fFjVwCtlRO[var4], 0, var4, this.fqPYIUryTH[var4], 0, 0, 0);
               var1.mBAfzcfBcy(this.fioXLiMVLb.buffer.handle(), var4 * 12L, 1);
            }
         }
      }
   }

   public void afterEarlyMesh() {
      if (this.fPtKtZmuUK) {
         this.fPtKtZmuUK = false;
         VulkanCommandEncoder var1 = CVoUnjoBDF.encoder(this.fLUQynpwCq);
         VkCommandBuffer var2 = var1.allocateAndBeginTransientCommandBuffer();
         long var3 = ((VulkanGpuBuffer)this.args).vkBuffer();
         MemoryStack var5 = MemoryStack.stackPush();

         try {
            VulkanCommandEncoder.memoryBarrier(var2, var5);
            VK12.vkCmdBindPipeline(var2, 1, this.meshUsed.pipeline());
            mRmKPZokaH(var2, var5, this.meshUsed, new long[]{var3}, new long[]{0L}, new long[]{-1L});
            VK12.vkCmdDispatch(var2, 1, 1, 1);
            CVoUnjoBDF.mnmpDIqlOt(var2, var5);
            this.miBMzYBwRD(var2, var5, var3, this.drawArgs);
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

         CVoUnjoBDF.mvVTEFXEWY(VK12.vkEndCommandBuffer(var2), "vkEndCommandBuffer");
         var1.execute(var2);
      }
   }

   public void drawListMesh(CtsUICnAEl.NpLPQWCSgj var1, boolean var2, boolean var3) {
      CtBWPsvyVS.NXtSouEQRI var4 = var3 ? this.fAbDPvKxmg : this.fgOdcptwsQ;
      if ((var3 ? this.fUcqEqoOtG : this.fNmxOyIHPW) && var4.buffer != null) {
         if (var1.mxLuHAySVj(CtsUICnAEl.program(1, var2))) {
            if (var3) {
               this.fUcqEqoOtG = false;
               CtsUICnAEl.fODkQGMvtZ++;
            } else {
               this.fNmxOyIHPW = false;
               CtsUICnAEl.frFZfKqiwc++;
            }

            var1.mDqrfldgzP("VisibleIn", this.fEpQDDSjpb)
               .mDqrfldgzP("ListArgs", this.args)
               .mDqrfldgzP("ListArgs2", this.lateArgs)
               .mAqrswsaiI("Masks", this.fDHlFIdrME, 0L, -1L);
            if (!var1.morXCyYfJQ()) {
               CtsUICnAEl.fail("bindings of the list mesh draw", null);
            } else {
               var1.mPaegGyPca(var3 ? 1 : 0, 0, 0, 0);
               var1.mBAfzcfBcy(var4.buffer.handle(), 0L, 1);
            }
         }
      }
   }

   public boolean pyramidBuilt() {
      return this.fkdxfBBlwj;
   }

   public void bindWater(CtsUICnAEl.NpLPQWCSgj var1) {
      var1.mDqrfldgzP("Pyramid", this.pyramids[(int)(this.fDJMhDFffW & 1L)])
         .mAqrswsaiI("Frame", this.filCfjcMSp[(int)(this.fDJMhDFffW % 3L)].handle(), 0L, -1L);
   }

   @Override
   public int drawCommands() {
      return (this.faBXkwyczA + 262144 - 1) / 262144;
   }

   private void miBMzYBwRD(VkCommandBuffer var1, MemoryStack var2, long var3, GpuBuffer var5) {
      VK12.vkCmdBindPipeline(var1, 1, this.fiytBCtcpc.pipeline());
      mRmKPZokaH(var1, var2, this.fiytBCtcpc, new long[]{var3, ((VulkanGpuBuffer)var5).vkBuffer()}, new long[]{0L, 0L}, new long[]{-1L, -1L});
      VK12.vkCmdPushConstants(var1, this.fiytBCtcpc.layout(), 32, 0, var2.ints(this.drawCommands(), 262144, 0, 0));
      VK12.vkCmdDispatch(var1, (this.drawCommands() + 63) / 64, 1, 1);
      CVoUnjoBDF.mOYintbIxn(var1, var2);
   }

   private void mnrBEESqOl(VkCommandBuffer var1, MemoryStack var2, int var3, int var4) {
      VK12.vkCmdBindPipeline(var1, 1, this.fOdFtvzNYP.pipeline());
      mRmKPZokaH(var1, var2, this.fOdFtvzNYP, new long[]{this.fQFxVhupqp.handle(), this.fluEhkqGjp.handle()}, new long[]{0L, 0L}, new long[]{-1L, -1L});
      VK12.vkCmdPushConstants(var1, this.fOdFtvzNYP.layout(), 32, 0, var2.ints(this.frNYJIXgUR, var3, var4, 0));
      VK12.vkCmdDispatch(var1, (this.frNYJIXgUR + 63) / 64, 1, 1);
      CVoUnjoBDF.mnmpDIqlOt(var1, var2);
   }

   private void mgpIeFCqmq(VkCommandBuffer var1, MemoryStack var2, long var3, long var5, int var7) {
      this.mnrBEESqOl(var1, var2, 0, 4);
      VK12.vkCmdBindPipeline(var1, 1, this.fScKwkefhh.pipeline());

      for (int var8 = 0; var8 < this.frNYJIXgUR; var8++) {
         if (this.fAbAjPfcnC[var8] != 0) {
            MemoryStack var9 = var2.push();

            try {
               this.mxMDLOfhzm(var1, var9, var8, var3, var5, var7);
               VK12.vkCmdDispatchIndirect(var1, this.fluEhkqGjp.handle(), var8 * 12L);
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
      }

      CVoUnjoBDF.mnmpDIqlOt(var1, var2);
   }

   private void mKsiXGqvcd(VkCommandBuffer var1, MemoryStack var2, int var3, long var4, int var6) {
      int var7 = (int)(this.fDJMhDFffW % 3L);
      mRmKPZokaH(
         var1,
         var2,
         this.fHcxuEUKQH,
         new long[]{
            this.fjiMkVcWiE[var3],
            this.fQwopKDBKH[var7].handle(),
            ((VulkanGpuBuffer)this.args).vkBuffer(),
            var4,
            this.filCfjcMSp[var7].handle(),
            this.fWnXlvKtCe.handle(),
            this.fecHFDjkbf.handle(),
            this.fQFxVhupqp.handle()
         },
         new long[]{0L, this.fmcpeWrqBR[var3], 0L, 0L, 0L, 0L, 0L, 0L},
         new long[]{-1L, this.fAbAjPfcnC[var3] * 32L, -1L, -1L, -1L, -1L, -1L, -1L}
      );
      VK12.vkCmdPushConstants(
         var1, this.fHcxuEUKQH.layout(), 32, 0, var2.ints(new int[]{this.fAbAjPfcnC[var3], this.fFjVwCtlRO[var3], var6, var3, this.fqPYIUryTH[var3], 0, 0, 0})
      );
   }

   private void mxMDLOfhzm(VkCommandBuffer var1, MemoryStack var2, int var3, long var4, long var6, int var8) {
      int var9 = (int)(this.fDJMhDFffW % 3L);
      mRmKPZokaH(
         var1,
         var2,
         this.fScKwkefhh,
         new long[]{
            this.fjiMkVcWiE[var3],
            this.fQwopKDBKH[var9].handle(),
            ((VulkanGpuBuffer)this.fEpQDDSjpb).vkBuffer(),
            ((VulkanGpuBuffer)this.args).vkBuffer(),
            this.fAUHBoxZcK.handle(),
            this.fGWoAWkoSp.handle(),
            this.ftbVCXRpZy[var9].handle(),
            var4,
            this.filCfjcMSp[var9].handle(),
            var6,
            this.fWnXlvKtCe.handle(),
            this.fQFxVhupqp.handle()
         },
         new long[]{0L, this.fmcpeWrqBR[var3], 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L},
         new long[]{-1L, this.fAbAjPfcnC[var3] * 32L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L}
      );
      VK12.vkCmdPushConstants(
         var1,
         this.fScKwkefhh.layout(),
         32,
         0,
         var2.ints(new int[]{this.fAbAjPfcnC[var3], this.fFjVwCtlRO[var3], var8, var3, this.fqPYIUryTH[var3], dropSmall, cullBench, 0})
      );
   }

   private static void mRmKPZokaH(VkCommandBuffer var0, MemoryStack var1, CVoUnjoBDF.NBoWKlYjtt var2, long[] var3, long[] var4, long[] var5) {
      Buffer var6 = VkWriteDescriptorSet.calloc(var3.length, var1);

      for (int var7 = 0; var7 < var3.length; var7++) {
         ((VkWriteDescriptorSet)var6.get(var7))
            .sType$Default()
            .dstBinding(var7)
            .descriptorCount(1)
            .descriptorType(7)
            .pBufferInfo(VkDescriptorBufferInfo.calloc(1, var1).buffer(var3[var7]).offset(var4[var7]).range(var5[var7]));
      }

      KHRPushDescriptor.vkCmdPushDescriptorSetKHR(var0, 1, var2.layout(), 0, var6);
   }

   @Override
   public int[] lastWater() {
      return new int[]{this.feuJNRirjA, this.fjjqamDRZG};
   }

   @Override
   public boolean cullWater(GpuBuffer var1, int[][] var2, int var3, int var4, int var5, int var6, List<GpuBuffer> var7, boolean var8) {
      if (var2.length != 0 && this.filCfjcMSp[(int)(this.fDJMhDFffW % 3L)] != null) {
         if (this.waterCull == null) {
            this.waterCull = mRIRiGxlij(this.fLUQynpwCq, "water_cull.comp", 7, 0, 32);
            this.waterScan = mRIRiGxlij(this.fLUQynpwCq, "water_scan.comp", 2, 0, 32);
         }

         if (this.waterKept == null || this.waterKept.size() < var3 * 4L) {
            if (this.waterKept != null) {
               this.forhDJwwso.add(new Object[]{this.waterKept, this.fDJMhDFffW + 3L + 2L});
            }

            this.waterKept = CVoUnjoBDF.mHgLHrageO(this.fLUQynpwCq, Math.max(4096L, var3 * 8L), 32, false);
         }

         if (this.waterGroups == null || this.waterGroups.size() < var5 * 4L) {
            if (this.waterGroups != null) {
               this.forhDJwwso.add(new Object[]{this.waterGroups, this.fDJMhDFffW + 3L + 2L});
            }

            this.waterGroups = CVoUnjoBDF.mHgLHrageO(this.fLUQynpwCq, Math.max(4096L, var5 * 8L), 32, false);
         }

         if (this.waterOut == null || this.waterOut.size() < var4 * 4L) {
            if (this.waterOut != null) {
               this.forhDJwwso.add(new Object[]{this.waterOut, this.fDJMhDFffW + 3L + 2L});
            }

            long var9 = Math.max(131072L, var4 * 8L);
            this.waterOut = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite water refs kept", 392, var9);
         }

         if (this.waterArgs == null || this.waterArgs.size() < var6 * 20L + 4L) {
            if (this.waterArgs != null) {
               this.forhDJwwso.add(new Object[]{this.waterArgs, this.fDJMhDFffW + 3L + 2L});
            }

            this.waterArgs = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite water draw args", 792, Math.max(1024L, var6 * 2L * 20L + 4L));
         }

         if (this.waterReadback == null) {
            this.waterReadback = CVoUnjoBDF.mHgLHrageO(this.fLUQynpwCq, 64L, 2, true);
         } else {
            this.waterReadback.invalidate(this.fLUQynpwCq);
            this.feuJNRirjA = this.waterReadback.bytes().getInt(0);
         }

         this.fjjqamDRZG = var3;
         int var40 = (int)(this.fDJMhDFffW % 3L);
         GpuBuffer var10 = this.pyramids[(int)(this.fDJMhDFffW & 1L)];
         boolean var11 = var8 && var10 != null && this.fkdxfBBlwj;
         long var12 = var11 ? ((VulkanGpuBuffer)var10).vkBuffer() : this.waterGroups.handle();
         long var14 = ((VulkanGpuBuffer)var1).vkBuffer();
         long var16 = ((VulkanGpuBuffer)this.waterOut).vkBuffer();
         long var18 = ((VulkanGpuBuffer)this.waterArgs).vkBuffer();
         long[] var20 = new long[7];
         long[] var21 = new long[]{-1L, -1L, -1L, -1L, -1L, -1L, -1L};
         VulkanCommandEncoder var22 = CVoUnjoBDF.encoder(this.fLUQynpwCq);
         VkCommandBuffer var23 = var22.allocateAndBeginTransientCommandBuffer();
         MemoryStack var24 = MemoryStack.stackPush();

         try {
            VK12.vkCmdFillBuffer(var23, var18, var6 * 20L, 4L, 0);
            CVoUnjoBDF.mnmpDIqlOt(var23, var24);

            for (int var25 = 0; var25 < 2; var25++) {
               VK12.vkCmdBindPipeline(var23, 1, this.waterCull.pipeline());

               for (int[] var29 : var2) {
                  MemoryStack var30 = var24.push();

                  try {
                     long var31 = ((VulkanGpuBuffer)var7.get(var29[0])).vkBuffer();
                     mRmKPZokaH(
                        var23,
                        var30,
                        this.waterCull,
                        new long[]{var31, var14, this.waterKept.handle(), this.waterGroups.handle(), var16, var12, this.filCfjcMSp[var40].handle()},
                        var20,
                        var21
                     );
                     VK12.vkCmdPushConstants(
                        var23,
                        this.waterCull.layout(),
                        32,
                        0,
                        var30.ints(new int[]{var29[1], var29[2], var29[3], var29[4], var25, var11 ? 1 : 0, CvRHpTQXHG.waterCullTest, 0})
                     );
                     int var33 = (var29[2] + 63) / 64;
                     VK12.vkCmdDispatch(var23, Math.min(var33, 65535), (var33 + 65534) / 65535, 1);
                  } catch (Throwable var38) {
                     if (var30 != null) {
                        try {
                           var30.close();
                        } catch (Throwable var36) {
                           var38.addSuppressed(var36);
                        }
                     }

                     throw var38;
                  }

                  if (var30 != null) {
                     var30.close();
                  }
               }

               CVoUnjoBDF.mOYintbIxn(var23, var24);
               if (var25 == 0) {
                  VK12.vkCmdBindPipeline(var23, 1, this.waterScan.pipeline());

                  for (int[] var44 : var2) {
                     MemoryStack var45 = var24.push();

                     try {
                        mRmKPZokaH(var23, var45, this.waterScan, new long[]{this.waterGroups.handle(), var18}, new long[]{0L, 0L}, new long[]{-1L, -1L});
                        VK12.vkCmdPushConstants(
                           var23, this.waterScan.layout(), 32, 0, var45.ints(new int[]{var44[4], (var44[2] + 63) / 64, var44[5], var44[6], var6 * 5, 0, 0, 0})
                        );
                        VK12.vkCmdDispatch(var23, 1, 1, 1);
                     } catch (Throwable var37) {
                        if (var45 != null) {
                           try {
                              var45.close();
                           } catch (Throwable var35) {
                              var37.addSuppressed(var35);
                           }
                        }

                        throw var37;
                     }

                     if (var45 != null) {
                        var45.close();
                     }
                  }

                  CVoUnjoBDF.mOYintbIxn(var23, var24);
                  VK12.vkCmdCopyBuffer(var23, var18, this.waterReadback.handle(), VkBufferCopy.calloc(1, var24).srcOffset(var6 * 20L).dstOffset(0L).size(4L));
               }
            }
         } catch (Throwable var39) {
            if (var24 != null) {
               try {
                  var24.close();
               } catch (Throwable var34) {
                  var39.addSuppressed(var34);
               }
            }

            throw var39;
         }

         if (var24 != null) {
            var24.close();
         }

         CVoUnjoBDF.mvVTEFXEWY(VK12.vkEndCommandBuffer(var23), "vkEndCommandBuffer");
         var22.execute(var23);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public @Nullable GpuBuffer waterOut() {
      return this.waterOut;
   }

   @Override
   public @Nullable GpuBuffer waterArgs() {
      return this.waterArgs;
   }

   private void mnENlZzBvj(int var1, int var2) {
      if (this.pyramids[0] == null || var1 != this.fkZDeLhKKV || var2 != this.fijoqxatVt) {
         for (int var3 = 0; var3 < 2; var3++) {
            if (this.pyramids[var3] != null) {
               this.forhDJwwso.add(new Object[]{this.pyramids[var3], this.fDJMhDFffW + 3L + 2L});
            }
         }

         long var11 = 0L;
         int var5 = 0;
         int var6 = var1;
         int var7 = var2;

         do {
            var6 = var6 + 1 >> 1;
            var7 = var7 + 1 >> 1;
            var11 += (long)var6 * var7;
            var5++;
         } while (var6 > 1 || var7 > 1);

         this.fkZDeLhKKV = var1;
         this.fijoqxatVt = var2;
         this.levels = var5;
         this.fmZKqBzKHa = false;
         long var8 = var11 * 4L;

         for (int var10 = 0; var10 < 2; var10++) {
            this.pyramids[var10] = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite depth pyramid", 280, var8);
         }
      }
   }

   private void mnNYcSZbgA(Object var1) {
      if (var1 instanceof CVoUnjoBDF.NytyOAgrwB var2) {
         var2.free(this.fLUQynpwCq);
      } else if (var1 instanceof GpuBuffer var3) {
         var3.close();
      }
   }

   private void mugotSSvpW() {
      this.forhDJwwso.removeIf(var1 -> {
         if ((Long)var1[1] <= this.fDJMhDFffW) {
            this.mnNYcSZbgA(var1[0]);
            return true;
         } else {
            return false;
         }
      });
   }

   @Override
   public void close() {
      for (int var1 = 0; var1 < 3; var1++) {
         for (CVoUnjoBDF.NytyOAgrwB var5 : new CVoUnjoBDF.NytyOAgrwB[]{this.fQwopKDBKH[var1], this.ftbVCXRpZy[var1], this.filCfjcMSp[var1]}) {
            if (var5 != null) {
               var5.free(this.fLUQynpwCq);
            }
         }
      }

      this.forhDJwwso.forEach(var1x -> this.mnNYcSZbgA(var1x[0]));
      this.forhDJwwso.clear();
      this.fScKwkefhh.destroy(this.fLUQynpwCq.vkDevice());
      this.faCTbCKbys.destroy(this.fLUQynpwCq.vkDevice());
      this.fmYDoavSMZ.destroy(this.fLUQynpwCq.vkDevice());
      if (this.fxXNpidgBX != null) {
         this.fxXNpidgBX.destroy(this.fLUQynpwCq.vkDevice());
      }

      this.fTAsbHfrHj.destroy(this.fLUQynpwCq.vkDevice());
      this.fXgbLAfDGD.destroy(this.fLUQynpwCq.vkDevice());
      this.fuhmNJCjDj.destroy(this.fLUQynpwCq.vkDevice());
      this.fiytBCtcpc.destroy(this.fLUQynpwCq.vkDevice());
      this.fOdFtvzNYP.destroy(this.fLUQynpwCq.vkDevice());
      this.fHcxuEUKQH.destroy(this.fLUQynpwCq.vkDevice());
      if (this.waterCull != null) {
         this.waterCull.destroy(this.fLUQynpwCq.vkDevice());
         this.waterScan.destroy(this.fLUQynpwCq.vkDevice());
      }

      for (Object var15 : new Object[]{this.waterKept, this.waterGroups, this.waterOut, this.waterArgs, this.waterReadback}) {
         if (var15 != null) {
            this.mnNYcSZbgA(var15);
         }
      }

      if (this.meshArgs != null) {
         this.meshArgs.destroy(this.fLUQynpwCq.vkDevice());
      }

      if (this.meshUsed != null) {
         this.meshUsed.destroy(this.fLUQynpwCq.vkDevice());
      }

      for (CtBWPsvyVS.NXtSouEQRI var16 : new CtBWPsvyVS.NXtSouEQRI[]{this.fioXLiMVLb, this.fAbDPvKxmg, this.fgOdcptwsQ}) {
         if (var16.buffer != null) {
            var16.buffer.free(this.fLUQynpwCq);
         }
      }

      this.fWnXlvKtCe.free(this.fLUQynpwCq);
      this.fuUpSLcxDS.free(this.fLUQynpwCq);
      this.fecHFDjkbf.free(this.fLUQynpwCq);
      this.fQFxVhupqp.free(this.fLUQynpwCq);
      this.fluEhkqGjp.free(this.fLUQynpwCq);
      this.fatDbajmnL.free(this.fLUQynpwCq);
      this.fAUHBoxZcK.free(this.fLUQynpwCq);
      this.fGWoAWkoSp.free(this.fLUQynpwCq);
      VK12.vkDestroyQueryPool(this.fLUQynpwCq.vkDevice(), this.fNCQKSVBgD, null);
      this.fEpQDDSjpb.close();
      this.args.close();
      this.drawArgs.close();
      this.lateDrawArgs.close();
      this.lateArgs.close();

      for (GpuBuffer var17 : this.pyramids) {
         if (var17 != null) {
            var17.close();
         }
      }
   }

   private final class NXtSouEQRI {
      CVoUnjoBDF.@Nullable NytyOAgrwB buffer;

      boolean mZwpNwJSEd(VkCommandBuffer var1, MemoryStack var2, int var3, int var4) {
         if (!CtBWPsvyVS.this.mUiYqvFwek()) {
            return false;
         }

         long var5 = var3 * 12L;
         if (this.buffer == null || this.buffer.size() < var5) {
            if (this.buffer != null) {
               CtBWPsvyVS.this.forhDJwwso.add(new Object[]{this.buffer, CtBWPsvyVS.this.fDJMhDFffW + 3L + 2L});
            }

            this.buffer = CVoUnjoBDF.mHgLHrageO(CtBWPsvyVS.this.fLUQynpwCq, Math.max(var5 * 2L, 4096L), 288, false);
         }

         CVoUnjoBDF.NBoWKlYjtt var7 = CtBWPsvyVS.this.meshArgs;
         VK12.vkCmdBindPipeline(var1, 1, var7.pipeline());
         CtBWPsvyVS.mRmKPZokaH(
            var1,
            var2,
            var7,
            new long[]{
               CtBWPsvyVS.this.fQFxVhupqp.handle(),
               this.buffer.handle(),
               ((VulkanGpuBuffer)CtBWPsvyVS.this.args).vkBuffer(),
               ((VulkanGpuBuffer)CtBWPsvyVS.this.lateArgs).vkBuffer()
            },
            new long[]{0L, 0L, 0L, 0L},
            new long[]{-1L, -1L, -1L, -1L}
         );
         VK12.vkCmdPushConstants(var1, var7.layout(), 32, 0, var2.ints(var3, 1, 65535, var4 | 16));
         VK12.vkCmdDispatch(var1, (var3 + 63) / 64, 1, 1);
         CVoUnjoBDF.mOYintbIxn(var1, var2);
         return true;
      }
   }
}
