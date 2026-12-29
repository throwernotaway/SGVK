package mobius.sgvulkanite.p9b923859;

import com.mojang.renderpearl.backend.vulkan.VulkanDevice;
import com.sun.management.GarbageCollectionNotificationInfo;
import java.io.IOException;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryManagerMXBean;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.ToDoubleFunction;
import javax.management.ListenerNotFoundException;
import javax.management.NotificationEmitter;
import javax.management.NotificationListener;
import javax.management.openmbean.CompositeData;
import mobius.seedgen.core.HeapGate;
import mobius.seedgen.core.platform.Loader;
import mobius.seedgen.p3e22e553.CNhGsBuggU;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p07a3b245.CKvDuGgIRj;
import mobius.sgvulkanite.p07a3b245.CVoUnjoBDF;
import mobius.sgvulkanite.p07a3b245.CWMLfxCjFb;
import mobius.sgvulkanite.p8d138c6b.CQVjfwLfYK;
import mobius.sgvulkanite.p8d138c6b.CvRHpTQXHG;
import mobius.sgvulkanite.p9defe60e.CMgnelgVHr;
import mobius.sgvulkanite.p9defe60e.CRGVAdpMFZ;
import mobius.sgvulkanite.pb2026c75.CJGeaUVVPo;
import mobius.sgvulkanite.pb2026c75.CZnSWhZpSJ;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.network.chat.Component;
import org.joml.Matrix4fc;

public final class CnxRTNRyLT {
   private static final String[] fMtRsCqSbe = new String[]{"first", "vanilla chunks", "new tiles", "moved", "turned", "timer", "fov", "settings"};
   private static final long fBElpqCHwL = 25000000L;
   private final Map<String, int[]> fPCPuUTKif = new ConcurrentHashMap<>();
   private volatile boolean fOvVwaZbqW = true;
   private volatile long fKndIkGQzq = System.nanoTime();
   private final long fIKwxnItGj;
   private final List<CnxRTNRyLT.Frame> fYRqVJgdtB = new ArrayList<>();
   private long fOQIEACbDF;
   private long fayUPxhYHe;
   private int fRiJsIQzDR;
   private float fXlzemqbsm = Float.NaN;
   private float frrzxSZpdV;
   private double fRccvuquQb;
   private double fDqRELtOIU;
   private double fNvxgJLqau;
   private long fnvdjIDrne;
   private long[] fAnTaJquuL = HeapGate.counters();
   private long fLCPwWGnPx;
   private double fsndOrmoYb;
   private int fMAvztxhzP;
   private final Map<String, double[]> ffOvopjFwo = new LinkedHashMap<>();
   private final Map<String, double[]> fHDrxBdQho = new LinkedHashMap<>();
   private long[][] fRgdNLzptI;
   private long[] fievuyCCqU;
   private static final int fWxVOWAgem = 30;
   private final List<CeyEwvjmkl.NFIXMdVOEE> fHkIDGkkkH;
   private long fxzbzzFgHX;
   private long fUPhSmQWxc;
   private final List<String> fbpwTWhQtc = new ArrayList<>();
   private final List<Double> fjwnkJHjhP = new ArrayList<>();
   private final boolean full;
   private final long[] fxsmxNnByI = new long[5];
   private final long[] fcyLdthvob = new long[5];
   private final boolean ab;
   private final boolean live;
   private final long fJmFYwVgEO;
   private int frROlJmHxK;
   private long fZGZtfSrxJ;
   private int feFCzoCSgj;
   private final List<Double> fAlElnaQjW = new ArrayList<>();
   private final List<String> fvLpsLxzyo = new ArrayList<>();
   private final boolean fpSPeVoJbB = CvRHpTQXHG.gpuCulling;
   private final boolean fTkUTrsmcG = CvRHpTQXHG.waterRefs;
   private final boolean frGtgIfPNL = CvRHpTQXHG.waterCull;
   private final boolean fopwDQsiOH = CvRHpTQXHG.biomeBlend;
   private final boolean fHHhMhPQlc = CvRHpTQXHG.smoothLight;
   private final boolean fTKPWbCXBC = CvRHpTQXHG.vanillaAo;
   private final boolean fCjpyOYmcE = CvRHpTQXHG.solidPass;
   private final boolean fTSilVHyUr = CvRHpTQXHG.drawGeometry;
   private final boolean fdyiJsECMA = CvRHpTQXHG.cullModels;
   private final boolean fuFstzNYYb = CvRHpTQXHG.edgeSmoothing;
   private final boolean fTdsFGIxEr = CvRHpTQXHG.ambientOcclusion;
   private final boolean fayXKMfCjf = CvRHpTQXHG.visibilityBuffer;
   private final boolean fiiGQcnwWD = CvRHpTQXHG.reuseStill;
   private final boolean fvuFcRqGyq = CQcLIIrVsI.fhfmEkoUXs;
   private final boolean fIUqdzIwXx = CvRHpTQXHG.drawWater;
   private final boolean fzFtLtWsVs = CZnSWhZpSJ.enabled;
   private final boolean fTcBjtlCpR = CZnSWhZpSJ.moving;
   private final boolean fmoyVUdEYf = CZnSWhZpSJ.water;
   private final boolean fgkpcKKLNr = CZnSWhZpSJ.models;
   private final boolean fCDoxQhyHi = CvRHpTQXHG.drawBeams;
   private final float fHoDbCoYvH = CvRHpTQXHG.modelFarPixels;
   private final int fnswmwEIja = CvRHpTQXHG.modelSmoothPixels;
   private int frSwCXDXzp;
   private int fnQWwFSMMy;
   private boolean ffKIcbTtLt;
   private boolean fiwJirsKKV;
   private int fjASBeVswK;
   private boolean fyOsbcpEyv;
   private final AtomicLong fERftTdvgw = new AtomicLong();
   private final AtomicLong fCLTiEIaPe = new AtomicLong();
   private final AtomicLong fQDkPQclxT = new AtomicLong();
   private final List<Runnable> fzPvFNVAPS = new ArrayList<>();
   private final Queue<long[]> fmeRQVPdgE = new ConcurrentLinkedQueue<>();
   private long fETOKCWULR = CMgnelgVHr.CAPTURES.get();
   private long fsnganfuea = CMgnelgVHr.CAPTURE_NANOS.get();
   private long fmbuGUeaQG = CMgnelgVHr.CAPTURE_NANOS.get();
   private long fEqyxZvCov;
   private int ffNLsfhruD = -1;
   private int fvkXWxBOMY;
   private long fcfNzihyrq = CRGVAdpMFZ.NyZgbJMtzR.ffrcjVFCYF.get();
   private long fyzCXxMJdp = CRGVAdpMFZ.NyZgbJMtzR.fkWCATXqoE.get();
   private long fImhRFbMSM = CRGVAdpMFZ.NyZgbJMtzR.fPRZHrRbhb.get();

   private static String mMKzirYiIt(CQcLIIrVsI var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < fMtRsCqSbe.length; var2++) {
         if (var0.fIGCuiLSAk[var2] > 0) {
            var1.append(var1.isEmpty() ? "" : " ").append(fMtRsCqSbe[var2]).append(' ').append(var0.fIGCuiLSAk[var2]);
         }
      }

      if (var0.fFhkbVGaRH > 0L) {
         var1.append(var1.isEmpty() ? "" : " ").append("(turns w/o a walk ").append(var0.fFhkbVGaRH).append(')');
      }

      if (var0.fqMHlaBcHC > 0L) {
         var1.append(var1.isEmpty() ? "" : " ")
            .append("partial ")
            .append(var0.fqMHlaBcHC)
            .append(" (parts walked ")
            .append(var0.fSqzrwtBHe)
            .append(", kept ")
            .append(var0.fDbCwxNLyI)
            .append(')');
      }

      if (var0.fkQYcHJWOk > 0) {
         var1.append(var1.isEmpty() ? "" : " ").append("(fade redraws w/o a walk ").append(var0.fkQYcHJWOk).append(')');
      }

      return var1.isEmpty() ? "none" : var1.toString();
   }

   CnxRTNRyLT(CAAbNRWDTB var1, int var2) {
      this(var1, var2, null, false);
   }

   CnxRTNRyLT(CAAbNRWDTB var1, int var2, List<CeyEwvjmkl.NFIXMdVOEE> var3, boolean var4) {
      if (var3 != null) {
         Options var5 = Minecraft.getInstance().options;
         this.fiwJirsKKV = (Boolean)var5.enableVsync().get();
         this.fjASBeVswK = (Integer)var5.framerateLimit().get();
         var5.enableVsync().set(false);
         var5.framerateLimit().set(260);
         this.fyOsbcpEyv = true;
      }

      long var11 = System.nanoTime();
      this.fHkIDGkkkH = var3 == null ? List.of() : var3;
      this.ab = var3 != null;
      this.full = var4;
      this.live = var2 <= 0;
      this.fJmFYwVgEO = var2 * 1000000000L;
      this.fIKwxnItGj = !this.live && !this.ab ? var11 + this.fJmFYwVgEO : Long.MAX_VALUE;
      CgSeqsqFPP.mTFmpMBQDn();
      CgSeqsqFPP.on = true;
      this.fZGZtfSrxJ = var11 + this.fJmFYwVgEO;
      this.fayUPxhYHe = var11;
      this.fnvdjIDrne = meTVxUgpho();
      this.mnEdaKJmtJ();
      Thread var7 = Thread.currentThread();
      Thread var8 = new Thread(() -> this.mSbbErJqgw(var7), "SGVulkanite perf watcher");
      var8.setDaemon(true);
      var8.start();
      this.fRgdNLzptI = var1.levelCounters();
      this.fievuyCCqU = CNhGsBuggU.rawCounters();
      CWMLfxCjFb.enabled = true;
      if (this.ab) {
         this.apply(0, var11);
         SGVulkanite.LOGGER
            .info(
               "[perf] {}: {} segments of {} s: {}",
               new Object[]{
                  var4 ? "full" : "a/b", this.fHkIDGkkkH.size(), var2, String.join(", ", this.fHkIDGkkkH.stream().map(CeyEwvjmkl.NFIXMdVOEE::name).toList())
               }
            );
      }

      Minecraft var9 = Minecraft.getInstance();
      VulkanDevice var10 = CVoUnjoBDF.device();
      SGVulkanite.LOGGER
         .info(
            "[perf] start, {} s. gpu: {} | window {}x{} | vsync {} fps limit {} | exact trees {} | render distance {} | fov {} | quality {} px | lod distance {} | gpu memory {} mb | upload {} mb | {} workers | {} cpus | max heap {} mb | java {}",
            new Object[]{
               var2,
               var10 == null ? "not vulkan" : CVoUnjoBDF.mybYHDvPOv(var10),
               var9.getWindow().getWidth(),
               var9.getWindow().getHeight(),
               var9.options.enableVsync().get(),
               var9.options.framerateLimit().get(),
               var1.config().seedGenExactTrees,
               var9.options.getEffectiveRenderDistance(),
               var9.options.fov().get(),
               var1.config().detailPixels,
               var1.config().distanceChunks > 0 ? var1.config().distanceChunks + " chunks" : "world border",
               var1.config().gpuMemory(),
               var1.config().uploadBudget(),
               var1.threads(),
               Runtime.getRuntime().availableProcessors(),
               Runtime.getRuntime().maxMemory() >> 20,
               System.getProperty("java.version")
            }
         );
      SGVulkanite.LOGGER.info("[perf] screen: {}", CQVjfwLfYK.mlTbxDfKMi());
      SGVulkanite.LOGGER
         .info(
            "[perf] mods: sodium {}, c2me {}, voxy {}, iris {}, distant horizons {} | gc: {} | jvm args: {}",
            new Object[]{
               mCekPOpIyV("sodium"),
               mCekPOpIyV("c2me"),
               mCekPOpIyV("voxy"),
               mCekPOpIyV("iris"),
               mCekPOpIyV("distanthorizons"),
               ManagementFactory.getGarbageCollectorMXBeans().stream().map(MemoryManagerMXBean::getName).toList(),
               ManagementFactory.getRuntimeMXBean().getInputArguments().stream().filter(var0 -> var0.startsWith("-X")).toList()
            }
         );
   }

   private void mSbbErJqgw(Thread var1) {
      while (this.fOvVwaZbqW) {
         try {
            Thread.sleep(5L);
         } catch (InterruptedException var5) {
            return;
         }

         long var2 = this.fKndIkGQzq;
         if (System.nanoTime() - var2 > 25000000L) {
            StackTraceElement[] var4 = var1.getStackTrace();
            if (var2 == this.fKndIkGQzq && var4.length > 0) {
               this.fPCPuUTKif.computeIfAbsent(mWzlBeapRj(var4), var0 -> new int[1])[0]++;
            }
         }
      }
   }

   private static String mWzlBeapRj(StackTraceElement[] var0) {
      StringBuilder var1 = new StringBuilder();
      int var2 = 0;

      for (int var3 = 0; var3 < var0.length && var2 < 9; var3++) {
         String var4 = var0[var3].getClassName();
         if (var3 < 3 || var4.startsWith("mobius.") || var4.startsWith("net.minecraft.") || var4.startsWith("com.mojang.")) {
            var1.append(var2++ == 0 ? "" : " < ").append(var4.substring(var4.lastIndexOf(46) + 1)).append('.').append(var0[var3].getMethodName());
         }
      }

      return var1.toString();
   }

   private void mqwaPUNBpr() {
      this.fOvVwaZbqW = false;
      long var1 = this.fPCPuUTKif.values().stream().mapToLong(var0 -> var0[0]).sum();
      SGVulkanite.LOGGER.info("[perf] render thread in frames over {} ms, {} samples 5 ms apart:", 25L, var1);
      this.fPCPuUTKif
         .entrySet()
         .stream()
         .sorted((var0, var1x) -> var1x.getValue()[0] - var0.getValue()[0])
         .limit(12L)
         .forEach(var0 -> SGVulkanite.LOGGER.info("[perf]   {} {}", var0.getValue()[0], var0.getKey()));
   }

   private static boolean mCekPOpIyV(String var0) {
      return Loader.IT.isModLoaded(var0);
   }

   private static long meTVxUgpho() {
      long var0 = 0L;

      for (GarbageCollectorMXBean var3 : ManagementFactory.getGarbageCollectorMXBeans()) {
         if (!var3.getName().contains("Cycles")) {
            var0 += Math.max(0L, var3.getCollectionTime());
         }
      }

      return var0;
   }

   private void mnEdaKJmtJ() {
      for (GarbageCollectorMXBean var2 : ManagementFactory.getGarbageCollectorMXBeans()) {
         if (!var2.getName().contains("Cycles") && var2 instanceof NotificationEmitter var3) {
            NotificationListener var4 = (var1, var2x) -> {
               if ("com.sun.management.gc.notification".equals(var1.getType())) {
                  long var3x = GarbageCollectionNotificationInfo.from((CompositeData)var1.getUserData()).getGcInfo().getDuration();
                  this.fERftTdvgw.incrementAndGet();
                  this.fmeRQVPdgE.add(new long[]{System.nanoTime(), var3x});
                  this.fCLTiEIaPe.addAndGet(var3x);
                  this.fQDkPQclxT.accumulateAndGet(var3x, Math::max);
               }
            };
            var3.addNotificationListener(var4, null, null);
            this.fzPvFNVAPS.add(() -> {
               try {
                  var3.removeNotificationListener(var4);
               } catch (ListenerNotFoundException var3x) {
               }
            });
         }
      }
   }

   boolean mrJcCBYCgO(CAAbNRWDTB var1, CQcLIIrVsI var2, CvRHpTQXHG var3, long var4, long var6, double var8, double var10, double var12, Matrix4fc var14) {
      long var15 = System.nanoTime();
      this.fKndIkGQzq = var15;
      long var17 = CMgnelgVHr.CAPTURE_NANOS.get();
      this.fEqyxZvCov = Math.max(this.fEqyxZvCov, var17 - this.fmbuGUeaQG);
      this.fmbuGUeaQG = var17;
      if (!this.ffKIcbTtLt) {
         this.ffKIcbTtLt = true;
         var2.ftKzrSIyfe = 0L;
         Arrays.fill(var2.fIGCuiLSAk, 0);
         var2.fFhkbVGaRH = 0L;
         var2.fkQYcHJWOk = 0;
         var2.fqMHlaBcHC = 0L;
         var2.fSqzrwtBHe = 0L;
         var2.fDbCwxNLyI = 0L;
      }

      Minecraft.getInstance().getFramerateLimitTracker().onInputReceived();
      if (this.fOQIEACbDF == 0L) {
         this.fOQIEACbDF = var15;
         this.fRccvuquQb = var8;
         this.fDqRELtOIU = var10;
         this.fNvxgJLqau = var12;
         this.fLCPwWGnPx = var2.fcDuQlqUVD;
         return false;
      }

      double var19 = (var15 - this.fOQIEACbDF) / 1000000.0;
      this.fOQIEACbDF = var15;
      float var21 = (float)Math.toDegrees(Math.atan2(-var14.m02(), var14.m22()));
      float var22 = (float)Math.toDegrees(Math.asin(Math.max(-1.0, Math.min(1.0, var14.m12()))));
      double var23 = 0.0;
      if (!Float.isNaN(this.fXlzemqbsm)) {
         double var25 = Math.abs(((var21 - this.fXlzemqbsm) % 360.0 + 540.0) % 360.0 - 180.0);
         var23 = Math.hypot(var25, var22 - this.frrzxSZpdV);
      }

      this.fXlzemqbsm = var21;
      this.frrzxSZpdV = var22;
      double var38 = Math.sqrt(
         (var8 - this.fRccvuquQb) * (var8 - this.fRccvuquQb)
            + (var10 - this.fDqRELtOIU) * (var10 - this.fDqRELtOIU)
            + (var12 - this.fNvxgJLqau) * (var12 - this.fNvxgJLqau)
      );
      this.fRccvuquQb = var8;
      this.fDqRELtOIU = var10;
      this.fNvxgJLqau = var12;
      long var27 = 0L;
      long var29 = var2.fcDuQlqUVD - this.fLCPwWGnPx;
      this.fLCPwWGnPx = var2.fcDuQlqUVD;
      double[] var31 = var3.gpuFrame();
      this.fsndOrmoYb = this.fsndOrmoYb + var2.mQnzsJhxap();
      this.fMAvztxhzP++;
      Map var32 = !CAAbNRWDTB.paused && CAAbNRWDTB.drawing ? CWMLfxCjFb.lastFrame() : Map.of();

      for (Entry var34 : var32.entrySet()) {
         double[] var35 = this.ffOvopjFwo.computeIfAbsent((String)var34.getKey(), var0 -> new double[2]);
         var35[0] += var34.getValue();
         var35[1]++;
      }

      long[] var39 = CgSeqsqFPP.mTFmpMBQDn();
      if (this.ab && this.frROlJmHxK < this.fHkIDGkkkH.size()) {
         long var40 = this.ffNLsfhruD != this.frROlJmHxK ? 0L : Math.max(1L, (var15 - this.fxzbzzFgHX) / 1000000L);
         this.ffNLsfhruD = this.frROlJmHxK;
         this.fHkIDGkkkH.get(this.frROlJmHxK).tick().accept(var40);
      }

      boolean var41 = this.ab && ++this.feFCzoCSgj > 30 && var15 >= this.fUPhSmQWxc;

      for (int var42 = 0; var42 < var39.length; var42++) {
         this.fxsmxNnByI[var42] = this.fxsmxNnByI[var42] + var39[var42];
         if (var41) {
            this.fcyLdthvob[var42] = this.fcyLdthvob[var42] + var39[var42];
         }
      }

      if (var41) {
         this.fAlElnaQjW.add(var19);

         for (Entry var36 : var32.entrySet()) {
            double[] var37 = this.fHDrxBdQho.computeIfAbsent((String)var36.getKey(), var0 -> new double[2]);
            var37[0] += var36.getValue();
            var37[1]++;
         }

         if (var31 != null) {
            this.frSwCXDXzp = (int)var31[8];
            this.fnQWwFSMMy = (int)var31[3];
         }
      }

      this.fYRqVJgdtB
         .add(
            new CnxRTNRyLT.Frame(
               var15,
               var19,
               var6 / 1000000.0,
               var2.fDvCeEIOGg / 1000000.0,
               var2.fqKdnzihrM / 1000000.0,
               var2.fzXANFMRmp / 1000000.0,
               var2.fFkFSXPMua / 1000000.0,
               var1.lastFlushNanos / 1000000.0,
               var4 / 1000000.0,
               var31 == null ? -1.0 : var31[0],
               var31 == null ? -1.0 : var31[1],
               var31 == null ? -1.0 : var31[2],
               var31 == null ? -1 : (int)var31[3],
               var31 == null ? -1 : (int)var31[4],
               var31 == null ? -1 : (int)var31[8],
               var31 == null ? -1 : (int)var31[5],
               var31 == null ? -1 : (int)var31[6],
               var31 == null ? -1 : (int)var31[7],
               var31 == null ? -1 : (int)var31[9],
               var31 == null ? -1 : (int)var31[10],
               var2.fzsKzKUOer,
               var23,
               var38,
               var27,
               var29,
               var39[0] / 1000000.0,
               var39[1] / 1000000.0,
               var39[2] / 1000000.0,
               var39[3] / 1000000.0
            )
         );
      if (var15 - this.fayUPxhYHe >= 1000000000L) {
         this.fayUPxhYHe = var15;
         this.fRiJsIQzDR++;
         this.mpvXYmcoed(var2, var3, var1);
      }

      if (this.ab && var15 >= this.fZGZtfSrxJ) {
         this.mBwRvpDdeB();
         this.fHkIDGkkkH.get(this.frROlJmHxK).done().run();
         this.frROlJmHxK++;
         if (this.frROlJmHxK < this.fHkIDGkkkH.size()) {
            this.apply(this.frROlJmHxK, var15);
         }
      }

      if (var15 >= this.fIKwxnItGj || this.ab && this.frROlJmHxK >= this.fHkIDGkkkH.size()) {
         this.mBrDPUQbax();

         for (String var45 : this.fvLpsLxzyo) {
            SGVulkanite.LOGGER.info(var45);
         }

         this.mYazOaNooQ(var1);
         if (this.ab) {
            this.report();
         }

         return true;
      } else {
         return false;
      }
   }

   private void apply(int var1, long var2) {
      this.feFCzoCSgj = 0;
      this.fAlElnaQjW.clear();
      this.fHDrxBdQho.clear();
      Arrays.fill(this.fcyLdthvob, 0L);
      this.mHIeVbrMCS();
      this.fxzbzzFgHX = var2;
      this.fUPhSmQWxc = var2 + this.fHkIDGkkkH.get(var1).settleSeconds() * 1000000000L;
      this.fZGZtfSrxJ = this.fUPhSmQWxc + this.fJmFYwVgEO;
   }

   private void mHIeVbrMCS() {
      CAAbNRWDTB.paused = false;
      CAAbNRWDTB.drawing = true;
      CvRHpTQXHG.gpuCulling = this.fpSPeVoJbB;
      CvRHpTQXHG.biomeBlend = this.fopwDQsiOH;
      CvRHpTQXHG.smoothLight = this.fHHhMhPQlc;
      CvRHpTQXHG.ambientOcclusion = this.fTdsFGIxEr;
      CvRHpTQXHG.edgeSmoothing = this.fuFstzNYYb;
      CvRHpTQXHG.visibilityBuffer = this.fayXKMfCjf;
      CvRHpTQXHG.reuseStill = this.fiiGQcnwWD;
      CQcLIIrVsI.fhfmEkoUXs = this.fvuFcRqGyq;
      CvRHpTQXHG.vanillaAo = this.fTKPWbCXBC;
      CvRHpTQXHG.solidPass = this.fCjpyOYmcE;
      CvRHpTQXHG.drawGeometry = this.fTSilVHyUr;
      CvRHpTQXHG.cullModels = this.fdyiJsECMA;
      CvRHpTQXHG.drawWater = this.fIUqdzIwXx;
      CvRHpTQXHG.drawBeams = this.fCDoxQhyHi;
      CvRHpTQXHG.modelFarPixels = this.fHoDbCoYvH;
      CvRHpTQXHG.modelSmoothPixels = this.fnswmwEIja;
      CvRHpTQXHG.waterTest = 0;
      CWMLfxCjFb.exact = false;
      CZnSWhZpSJ.enabled = this.fzFtLtWsVs;
      CZnSWhZpSJ.moving = this.fTcBjtlCpR;
      CZnSWhZpSJ.water = this.fmoyVUdEYf;
      CZnSWhZpSJ.models = this.fgkpcKKLNr;
      CvRHpTQXHG.waterRefs = this.fTkUTrsmcG;
      CvRHpTQXHG.waterCull = this.frGtgIfPNL;
   }

   private void report() {
      List var1 = CeyEwvjmkl.mQFJfGgMxo(this.fbpwTWhQtc, this.fjwnkJHjhP);
      Minecraft var2 = Minecraft.getInstance();

      try {
         Path var3 = var2.gameDirectory.toPath().resolve("sgvulkanite").resolve("perf");
         Files.createDirectories(var3);
         Path var4 = var3.resolve((this.full ? "full-" : "ab-") + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss")) + ".txt");
         ArrayList var5 = new ArrayList<>(this.fvLpsLxzyo);
         var5.add("");
         var5.add("against the normal steps around each (scenes: against render distance 2), most fps first:");
         var5.addAll(var1);
         Files.write(var4, var5);
         SGVulkanite.LOGGER.info("[perf] written to {}", var4);
         if (var2.player != null) {
            var2.player.sendSystemMessage(Component.literal("SGVulkanite: Perf run done, report saved to " + var4));
            if (this.full) {
               for (int var6 = 0; var6 < Math.min(6, var1.size() - 1); var6++) {
                  var2.player.sendSystemMessage(Component.literal("  " + (String)var1.get(var6)));
               }

               if (!var1.isEmpty()) {
                  var2.player.sendSystemMessage(Component.literal("  " + (String)var1.getLast()));
               }
            }
         }
      } catch (IOException var7) {
         SGVulkanite.LOGGER.warn("SGVulkanite could not write the perf report: {}", var7.toString());
      }
   }

   void mBrDPUQbax() {
      this.fOvVwaZbqW = false;
      CgSeqsqFPP.on = false;
      if (this.ab && this.frROlJmHxK < this.fHkIDGkkkH.size()) {
         this.fHkIDGkkkH.get(this.frROlJmHxK).done().run();
      }

      this.mHIeVbrMCS();
      CWMLfxCjFb.enabled = false;
      if (this.fyOsbcpEyv) {
         this.fyOsbcpEyv = false;
         Minecraft.getInstance().options.enableVsync().set(this.fiwJirsKKV);
         Minecraft.getInstance().options.framerateLimit().set(this.fjASBeVswK);
      }
   }

   private void mBwRvpDdeB() {
      if (!this.fAlElnaQjW.isEmpty()) {
         double[] var1 = this.fAlElnaQjW.stream().mapToDouble(Double::doubleValue).sorted().toArray();
         double var2 = this.fAlElnaQjW.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
         int var4 = this.fAlElnaQjW.size();
         this.fbpwTWhQtc.add(this.fHkIDGkkkH.get(this.frROlJmHxK).name());
         this.fjwnkJHjhP.add(1000.0 / var2);
         this.fvLpsLxzyo
            .add(
               String.format(
                  Locale.ROOT,
                  "[perf] a/b %-22s %4.0f fps | frame avg %.2f p50 %.2f p99 %.2f = gpu wait %.2f + render cpu %.2f + other %.2f | gpu %s total %.2f | candidates %,d drawn %,d",
                  this.fHkIDGkkkH.get(this.frROlJmHxK).name(),
                  1000.0 / var2,
                  var2,
                  var1[var1.length / 2],
                  var1[(int)Math.min(var1.length - 1, var1.length * 0.99)],
                  this.fcyLdthvob[1] / 1000000.0 / var4,
                  this.fcyLdthvob[0] / 1000000.0 / var4,
                  Math.max(0.0, var2 - (this.fcyLdthvob[1] + this.fcyLdthvob[0]) / 1000000.0 / var4),
                  mVRkYYSDUH(this.fHDrxBdQho, var4),
                  mbmPOTrKMe(this.fHDrxBdQho, var4),
                  this.frSwCXDXzp,
                  this.fnQWwFSMMy
               )
            );
      }
   }

   private static String mVRkYYSDUH(Map<String, double[]> var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (Entry var4 : var0.entrySet()) {
         var2.append(String.format(Locale.ROOT, "%s %.2f, ", var4.getKey(), ((double[])var4.getValue())[0] / Math.max(1, var1)));
      }

      return var2.length() == 0 ? "(no timestamps) " : var2.toString();
   }

   private static double mbmPOTrKMe(Map<String, double[]> var0, int var1) {
      double var2 = 0.0;

      for (double[] var5 : var0.values()) {
         var2 += var5[0] / Math.max(1, var1);
      }

      return var2;
   }

   private String mSrySLAUuK(CAAbNRWDTB var1, CQcLIIrVsI var2) {
      long[][] var3 = var1.levelCounters();
      StringBuilder var4 = new StringBuilder();
      long var5 = 0L;

      for (int var7 = 0; var7 < var3[0].length; var7++) {
         long var8 = var3[0][var7] - this.fRgdNLzptI[0][var7];
         if (var8 > 0L) {
            var5 += var8;
            var4.append(
               String.format(
                  Locale.ROOT,
                  "L%d %d (%.1f+%.1f) ",
                  var7,
                  var8,
                  (var3[1][var7] - this.fRgdNLzptI[1][var7]) / 1000000.0 / var8,
                  (var3[2][var7] - this.fRgdNLzptI[2][var7]) / 1000000.0 / var8
               )
            );
         }
      }

      this.fRgdNLzptI = var3;
      long[] var16 = CNhGsBuggU.rawCounters();
      long var17 = var16[0] - this.fievuyCCqU[0] + (var16[1] - this.fievuyCCqU[1]) + (var16[2] - this.fievuyCCqU[2]);
      double var10 = (var16[3] - this.fievuyCCqU[3]) / 1000000.0;
      this.fievuyCCqU = var16;
      double[] var12 = var2.fVOaYTsaTq.toDoubleArray();
      var2.fVOaYTsaTq.clear();
      Arrays.sort(var12);
      double var13 = this.fsndOrmoYb / Math.max(1.0, this.fMAvztxhzP);
      this.fsndOrmoYb = 0.0;
      this.fMAvztxhzP = 0;
      String var15 = String.format(
         Locale.ROOT,
         "tiles drawn in part %.0f avg | builds %d: %s| new tiles ready avg %.0f p95 %.0f ms (%d) | rebuilt within 60 s of eviction %d, evicted %d, unwanted when done %d | exact tree/plant chunk runs %d (%.1f ms each, %.0f ms total)",
         var13,
         var5,
         var4,
         var12.length == 0 ? 0.0 : Arrays.stream(var12).average().orElse(0.0),
         var12.length == 0 ? 0.0 : var12[(int)Math.min(var12.length - 1, var12.length * 0.95)],
         var12.length,
         var2.fiIhCRIlig,
         var2.fCvHfuoJNA,
         var2.fjrtVfbUNg,
         var17,
         var17 == 0L ? 0.0 : var10 / var17,
         var10
      );
      var2.fiIhCRIlig = 0;
      var2.fCvHfuoJNA = 0;
      var2.fjrtVfbUNg = 0;
      var2.fEzNGTJkxM = 0;
      return var15;
   }

   private void mpvXYmcoed(CQcLIIrVsI var1, CvRHpTQXHG var2, CAAbNRWDTB var3) {
      List var4 = this.fYRqVJgdtB.subList(this.fvkXWxBOMY, this.fYRqVJgdtB.size());
      this.fvkXWxBOMY = this.fYRqVJgdtB.size();
      if (!var4.isEmpty()) {
         double[] var5 = var4.stream().mapToDouble(CnxRTNRyLT.Frame::total).sorted().toArray();
         double var6 = var4.stream().mapToDouble(CnxRTNRyLT.Frame::turn).sum();
         double var8 = var4.stream().mapToDouble(CnxRTNRyLT.Frame::move).sum();
         long var10 = var4.stream().filter(CnxRTNRyLT.Frame::walked).count();
         long var12 = meTVxUgpho();
         long var14 = var12 - this.fnvdjIDrne;
         this.fnvdjIDrne = var12;
         long[] var16 = HeapGate.counters();
         long var17 = var16[0] - this.fAnTaJquuL[0];
         long var19 = (var16[1] - this.fAnTaJquuL[1]) / 1000000L;
         this.fAnTaJquuL = var16;
         long var21 = var4.stream().mapToLong(CnxRTNRyLT.Frame::uploadBytes).sum();
         long var23 = CMgnelgVHr.CAPTURE_NANOS.get();
         long var25 = CMgnelgVHr.CAPTURES.get();
         SGVulkanite.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "[perf] %2ds captures: %d chunks copied on the render thread in %.2f ms, the most in one frame %.2f ms",
                  this.fRiJsIQzDR,
                  var25 - this.fETOKCWULR,
                  (var23 - this.fsnganfuea) / 1000000.0,
                  this.fEqyxZvCov / 1000000.0
               )
            );
         this.fETOKCWULR = var25;
         this.fsnganfuea = var23;
         this.fEqyxZvCov = 0L;
         SGVulkanite.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "[perf] %2ds: %d frames, %.0f fps | frame avg %.2f p99 %.2f max %.2f jitter %.2f | lod cpu %.2f (upload %.2f walk %.2f pick %.2f req %.2f flush %.2f record %.2f) | gpu cull %.2f+%.2f draw %.2f | candidates %,d: %,d backfacing %,d off screen %,d sub pixel %,d waited %,d drawn, %,d groups (%,d to the per quad test) | walks %d (%s, %,d tiles each) | turned %.0f deg moved %.1f blocks | uploads %.1f mb | gc %d ms | heap %,d of %,d mb (full: %d waits %d ms) | %d captures waiting | tiles %,d known %,d queued, %d arenas",
                  this.fRiJsIQzDR,
                  var4.size(),
                  1000.0 / mAyChxPFpp(var4, CnxRTNRyLT.Frame::total),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::total),
                  var5[(int)Math.min(var5.length - 1, var5.length * 0.99)],
                  var5[var5.length - 1],
                  jitter(var4),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::lod),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::upload),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::walk),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::pick),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::requests),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::flush),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::record),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::early),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::late),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::draw),
                  ((CnxRTNRyLT.Frame)var4.getLast()).candidates(),
                  ((CnxRTNRyLT.Frame)var4.getLast()).backfacing(),
                  ((CnxRTNRyLT.Frame)var4.getLast()).offScreen(),
                  ((CnxRTNRyLT.Frame)var4.getLast()).subPixel(),
                  ((CnxRTNRyLT.Frame)var4.getLast()).waited(),
                  ((CnxRTNRyLT.Frame)var4.getLast()).drawn(),
                  ((CnxRTNRyLT.Frame)var4.getLast()).groups(),
                  ((CnxRTNRyLT.Frame)var4.getLast()).tested(),
                  var10,
                  mMKzirYiIt(var1),
                  var10 == 0L ? 0L : var1.ftKzrSIyfe / var10,
                  var6,
                  var8,
                  var21 / 1048576.0,
                  var14,
                  Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory() >> 20,
                  Runtime.getRuntime().maxMemory() >> 20,
                  var17,
                  var19,
                  var3.waitingCaptures(),
                  var1.mCOAsBRWhR(),
                  var1.mmHDGGjbSN(),
                  var2.arenaCount()
               )
            );
         var1.ftKzrSIyfe = 0L;
         Arrays.fill(var1.fIGCuiLSAk, 0);
         var1.fFhkbVGaRH = 0L;
         var1.fkQYcHJWOk = 0;
         var1.fqMHlaBcHC = 0L;
         var1.fSqzrwtBHe = 0L;
         var1.fDbCwxNLyI = 0L;
         long var27 = CRGVAdpMFZ.NyZgbJMtzR.ffrcjVFCYF.get();
         long var29 = CRGVAdpMFZ.NyZgbJMtzR.fkWCATXqoE.get();
         long var31 = CRGVAdpMFZ.NyZgbJMtzR.fPRZHrRbhb.get();
         String var33 = String.format(
            Locale.ROOT,
            "heights on the gpu %s a frame (%d batches, %d tiles, %s, %s)",
            var27 == 0L ? "?" : String.format(Locale.ROOT, "%.2f ms", (var27 - this.fcfNzihyrq) / 1000000.0 / var4.size()),
            var29 - this.fyzCXxMJdp,
            var31 - this.fImhRFbMSM,
            CRGVAdpMFZ.NyZgbJMtzR.fdjvRGSHmi ? "graphics queue" : "own queue",
            (CRGVAdpMFZ.NyZgbJMtzR.moving ? "moving" : "still")
               + (
                  CRGVAdpMFZ.NyZgbJMtzR.fLraHvHofc
                     ? String.format(Locale.ROOT, ", integrated gpu: at most %.0f%% of it", CRGVAdpMFZ.NyZgbJMtzR.fFFmsnyBBv * 100.0)
                     : ""
               )
         );
         this.fcfNzihyrq = var27;
         this.fyzCXxMJdp = var29;
         this.fImhRFbMSM = var31;
         SGVulkanite.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "[perf] %2ds gpu passes: %stotal %.2f | %s | %s",
                  this.fRiJsIQzDR,
                  mVRkYYSDUH(this.ffOvopjFwo, var4.size()),
                  mbmPOTrKMe(this.ffOvopjFwo, var4.size()),
                  var33,
                  this.mSrySLAUuK(var3, var1)
               )
            );
         long[] var34 = (long[])this.fxsmxNnByI.clone();
         Arrays.fill(this.fxsmxNnByI, 0L);
         int var35 = var4.size();
         double var36 = mAyChxPFpp(var4, CnxRTNRyLT.Frame::total);
         double var38 = var34[0] / 1000000.0 / var35;
         double var40 = var34[1] / 1000000.0 / var35;
         double var42 = var34[2] / 1000000.0 / var35;
         double var44 = var34[3] / 1000000.0 / var35;
         double var46 = mAyChxPFpp(var4, CnxRTNRyLT.Frame::lod);
         double var48 = mAyChxPFpp(var4, CnxRTNRyLT.Frame::upload)
            + mAyChxPFpp(var4, CnxRTNRyLT.Frame::walk)
            + mAyChxPFpp(var4, CnxRTNRyLT.Frame::pick)
            + mAyChxPFpp(var4, CnxRTNRyLT.Frame::requests)
            + mAyChxPFpp(var4, CnxRTNRyLT.Frame::flush)
            + mAyChxPFpp(var4, CnxRTNRyLT.Frame::record);
         SGVulkanite.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "[perf] %2ds frame %.3f ms = gpu wait %.3f + acquire %.3f + present %.3f + render cpu %.3f (lods %.3f: upload %.3f walk %.3f pick %.3f req %.3f flush %.3f record %.3f other %.3f, vanilla+sodium %.3f) + rest %.3f (ticks, input, extract) | lod gpu %.3f of the frame %.0f%% | %d of %d frames w/o culling (nothing moved)",
                  this.fRiJsIQzDR,
                  var36,
                  var40,
                  var42,
                  var44,
                  var38,
                  var46,
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::upload),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::walk),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::pick),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::requests),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::flush),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::record),
                  Math.max(0.0, var46 - var48),
                  Math.max(0.0, var38 - var46),
                  Math.max(0.0, var36 - var40 - var42 - var44 - var38),
                  mbmPOTrKMe(this.ffOvopjFwo, var35),
                  100.0 * mbmPOTrKMe(this.ffOvopjFwo, var35) / Math.max(1.0E-9, var36),
                  CvRHpTQXHG.stillFrames,
                  var35
               )
            );
         CvRHpTQXHG.stillFrames = 0;
         SGVulkanite.LOGGER.info(String.format(Locale.ROOT, "[perf] %2ds record cpu by step (ms a frame): %s", this.fRiJsIQzDR, CJGeaUVVPo.mAHvDVgYWt(var35)));
         SGVulkanite.LOGGER.info(String.format(Locale.ROOT, "[perf] %2ds candidate quads %s", this.fRiJsIQzDR, var1.moMoRHLMzQ()));
         this.ffOvopjFwo.clear();
         if (this.live) {
            this.fYRqVJgdtB.clear();
            this.fvkXWxBOMY = 0;
         }
      }
   }

   private static double jitter(List<CnxRTNRyLT.Frame> var0) {
      double var1 = 0.0;

      for (int var3 = 1; var3 < var0.size(); var3++) {
         var1 += Math.abs(((CnxRTNRyLT.Frame)var0.get(var3)).total() - ((CnxRTNRyLT.Frame)var0.get(var3 - 1)).total());
      }

      return var0.size() < 2 ? 0.0 : var1 / (var0.size() - 1);
   }

   private void mYazOaNooQ(CAAbNRWDTB var1) {
      this.mqwaPUNBpr();
      if (!this.fYRqVJgdtB.isEmpty()) {
         double[] var2 = this.fYRqVJgdtB.stream().mapToDouble(CnxRTNRyLT.Frame::total).sorted().toArray();
         SGVulkanite.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "[perf] done: %d frames, %.0f fps avg, frame p50 %.2f p90 %.2f p99 %.2f max %.2f ms, jitter %.2f ms (%d frames over twice the median), lod cpu avg %.2f ms, gpu cull avg %.2f ms, texel views kept for %d buffers",
                  this.fYRqVJgdtB.size(),
                  1000.0 / mAyChxPFpp(this.fYRqVJgdtB, CnxRTNRyLT.Frame::total),
                  var2[var2.length / 2],
                  var2[(int)(var2.length * 0.9)],
                  var2[(int)Math.min(var2.length - 1, var2.length * 0.99)],
                  var2[var2.length - 1],
                  jitter(this.fYRqVJgdtB),
                  Arrays.stream(var2).filter(var1x -> var1x > 2.0 * var2[var2.length / 2]).count(),
                  mAyChxPFpp(this.fYRqVJgdtB, CnxRTNRyLT.Frame::lod),
                  mAyChxPFpp(this.fYRqVJgdtB, CnxRTNRyLT.Frame::early) + mAyChxPFpp(this.fYRqVJgdtB, CnxRTNRyLT.Frame::late),
                  CKvDuGgIRj.kept()
               )
            );
         this.fzPvFNVAPS.forEach(Runnable::run);
         String var3 = ManagementFactory.getGarbageCollectorMXBeans().isEmpty() ? "?" : ManagementFactory.getGarbageCollectorMXBeans().get(0).getName();
         boolean var4 = var3.startsWith("G1");
         SGVulkanite.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "[perf] gc pauses: %d, longest %d ms, %d ms in all (%s)%s",
                  this.fERftTdvgw.get(),
                  this.fQDkPQclxT.get(),
                  this.fCLTiEIaPe.get(),
                  var3,
                  var4 && this.fQDkPQclxT.get() > 30L
                     ? ". frames that long are these pauses: -XX:MaxGCPauseMillis=25 (g1 keeps them shorter) or -XX:+UseZGC (no long pauses) in the jvm arguments"
                     : ""
               )
            );
         this.mhHUoUZEnm(var2[var2.length / 2]);
         ArrayList var5 = new ArrayList<>(this.fYRqVJgdtB);
         var5.sort((var0, var1x) -> Double.compare(var1x.total(), var0.total()));

         for (int var6 = 0; var6 < Math.min(5, var5.size()); var6++) {
            CnxRTNRyLT.Frame var7 = (CnxRTNRyLT.Frame)var5.get(var6);
            SGVulkanite.LOGGER
               .info(
                  String.format(
                     Locale.ROOT,
                     "[perf] slow frame %.2f ms: lod cpu %.2f (upload %.2f walk %.2f pick %.2f req %.2f flush %.2f record %.2f) gpu cull %.2f+%.2f draw %.2f, walked %s, turned %.1f deg, uploads %.1f kb, gc %d ms",
                     var7.total(),
                     var7.lod(),
                     var7.upload(),
                     var7.walk(),
                     var7.pick(),
                     var7.requests(),
                     var7.flush(),
                     var7.record(),
                     var7.early(),
                     var7.late(),
                     var7.draw(),
                     var7.walked(),
                     var7.turn(),
                     var7.uploadBytes() / 1024.0,
                     var7.gcMillis()
                  )
               );
         }

         SGVulkanite.LOGGER.info("[perf] status: {}", var1.status());
      }
   }

   private void mhHUoUZEnm(double var1) {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();

      for (CnxRTNRyLT.Frame var6 : this.fYRqVJgdtB) {
         (var6.total() > 1.5 * var1 ? var3 : var4).add(var6);
      }

      if (!var3.isEmpty() && !var4.isEmpty()) {
         ToDoubleFunction var19 = var0 -> var0.total() - var0.render() - var0.submit() - var0.acquire() - var0.present();
         ToDoubleFunction var20 = var0 -> var0.render() - var0.lod();
         long[][] var7 = this.fmeRQVPdgE.toArray(new long[0][]);
         int var8 = 0;
         byte var9 = 0;
         byte var10 = 0;

         for (CnxRTNRyLT.Frame var12 : var3) {
            long var13 = var12.at() - (long)(var12.total() * 1000000.0);

            for (long[] var18 : var7) {
               if (var18[0] >= var13 && var18[0] <= var12.at() + 2000000L) {
                  var8++;
                  break;
               }
            }

            var9 += var12.uploadBytes() > 0L ? 1 : 0;
            var10 += var12.walked() ? 1 : 0;
         }

         long var21 = var4.stream().filter(var0 -> var0.uploadBytes() > 0L).count();
         SGVulkanite.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "[perf] spikes: %d of %d frames over 1.5x the median (%.2f ms), %.2f ms avg vs %.2f. what grew: lod cpu %+.2f (upload %+.2f walk %+.2f pick %+.2f record %+.2f), render w/o ours %+.2f, submit (gpu wait) %+.2f, acquire %+.2f, present %+.2f, other %+.2f. %d next to a gc pause, %d uploading (%.0f%% of the calm ones did), %d walked, uploads %.0f kb avg in spikes vs %.0f",
                  var3.size(),
                  this.fYRqVJgdtB.size(),
                  var1,
                  mAyChxPFpp(var3, CnxRTNRyLT.Frame::total),
                  mAyChxPFpp(var4, CnxRTNRyLT.Frame::total),
                  mAyChxPFpp(var3, CnxRTNRyLT.Frame::lod) - mAyChxPFpp(var4, CnxRTNRyLT.Frame::lod),
                  mAyChxPFpp(var3, CnxRTNRyLT.Frame::upload) - mAyChxPFpp(var4, CnxRTNRyLT.Frame::upload),
                  mAyChxPFpp(var3, CnxRTNRyLT.Frame::walk) - mAyChxPFpp(var4, CnxRTNRyLT.Frame::walk),
                  mAyChxPFpp(var3, CnxRTNRyLT.Frame::pick) - mAyChxPFpp(var4, CnxRTNRyLT.Frame::pick),
                  mAyChxPFpp(var3, CnxRTNRyLT.Frame::record) - mAyChxPFpp(var4, CnxRTNRyLT.Frame::record),
                  mAyChxPFpp(var3, var20) - mAyChxPFpp(var4, var20),
                  mAyChxPFpp(var3, CnxRTNRyLT.Frame::submit) - mAyChxPFpp(var4, CnxRTNRyLT.Frame::submit),
                  mAyChxPFpp(var3, CnxRTNRyLT.Frame::acquire) - mAyChxPFpp(var4, CnxRTNRyLT.Frame::acquire),
                  mAyChxPFpp(var3, CnxRTNRyLT.Frame::present) - mAyChxPFpp(var4, CnxRTNRyLT.Frame::present),
                  mAyChxPFpp(var3, var19) - mAyChxPFpp(var4, var19),
                  var8,
                  Integer.valueOf(var9),
                  100.0 * var21 / var4.size(),
                  Integer.valueOf(var10),
                  mAyChxPFpp(var3, var0 -> var0.uploadBytes() / 1024.0),
                  mAyChxPFpp(var4, var0 -> var0.uploadBytes() / 1024.0)
               )
            );
      } else {
         SGVulkanite.LOGGER.info("[perf] spikes: none over 1.5x the median");
      }
   }

   private static double mAyChxPFpp(List<CnxRTNRyLT.Frame> var0, ToDoubleFunction<CnxRTNRyLT.Frame> var1) {
      return var0.stream().mapToDouble(var1).average().orElse(0.0);
   }

   private record Frame(
      long at,
      double total,
      double lod,
      double upload,
      double walk,
      double pick,
      double requests,
      double flush,
      double record,
      double early,
      double late,
      double draw,
      int drawn,
      int waited,
      int candidates,
      int backfacing,
      int offScreen,
      int subPixel,
      int groups,
      int tested,
      boolean walked,
      double turn,
      double move,
      long gcMillis,
      long uploadBytes,
      double render,
      double submit,
      double acquire,
      double present
   ) {
   }
}
