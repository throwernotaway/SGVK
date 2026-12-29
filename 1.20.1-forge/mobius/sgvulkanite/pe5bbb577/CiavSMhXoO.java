package mobius.sgvulkanite.pe5bbb577;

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
import mobius.seedgen.core.J17;
import mobius.seedgen.core.platform.Loader;
import mobius.seedgen.pc67daf3f.CqJHARWxaT;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.vulkanmod.VulkanMod;
import mobius.sgvulkanite.p3812cd76.CepSnOtSjj;
import mobius.sgvulkanite.p3812cd76.CmNqIqOPFR;
import mobius.sgvulkanite.p5e399bb6.CKmeauQsSS;
import mobius.sgvulkanite.p5e399bb6.CvbWTkPIyC;
import mobius.sgvulkanite.p5e399bb6.CwjcJoXDeI;
import mobius.sgvulkanite.p60b7ed69.ChUJOBkqqg;
import mobius.sgvulkanite.p75891403.CgvIbJLwji;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.network.chat.Component;
import org.joml.Matrix4fc;

public final class CiavSMhXoO {
   private static final String[] fsrwIJXwaB = new String[]{"first", "vanilla chunks", "new tiles", "moved", "turned", "timer", "fov", "settings"};
   private static final long fsUCydnaFK = 25000000L;
   private final Map<String, int[]> fKqFJccafD = new ConcurrentHashMap<>();
   private volatile boolean fULxuEgvsi = true;
   private volatile long fAdlaVsvHY = System.nanoTime();
   private final long fCUbiaULmR;
   private final List<CiavSMhXoO.NHqSnTwJNx> ftqgVmXSwf = new ArrayList<>();
   private long fWUOkdotgj;
   private long fOEReTjKRi;
   private int fzYeAyVnAu;
   private float fIthOqqlRD = Float.NaN;
   private float fGDrIanqYU;
   private double fIFFazxcHS;
   private double fCkDWuRPFu;
   private double fjXlFciCPG;
   private long fzpHCJlsqm;
   private long[] fkHjySJJrO = HeapGate.counters();
   private long fEROWxIJWI;
   private double fdOlzsNLrn;
   private int fPRvOVPHrw;
   private final Map<String, double[]> fhWNTufzXZ = new LinkedHashMap<>();
   private final Map<String, double[]> fjHWNiUrqh = new LinkedHashMap<>();
   private final Map<String, double[]> fnkpEyZNMp = new LinkedHashMap<>();
   private long[][] fYNUpALKxn;
   private long[] fcQWtLeCof;
   private static final int fYPYGsAbcg = 30;
   private final List<CNALfNcBqE.NGchDGwmwF> fejPOmURmt;
   private long fvxvzJRHtM;
   private long fiPvAGLrqw;
   private final List<String> fWLETtYKTV = new ArrayList<>();
   private final List<Double> fcwvkuXrUC = new ArrayList<>();
   private final boolean full;
   private final long[] fzWzdfsmOu = new long[4];
   private final long[] fkzbjQQzBr = new long[4];
   private final boolean ab;
   private final boolean live;
   private final long fsrcSTZSiy;
   private int fUVbTlMNfW;
   private long fteHuYLJex;
   private int fcqICPqivE;
   private final List<Double> fEbTrakRUc = new ArrayList<>();
   private final List<String> fpLTtbxLJq = new ArrayList<>();
   private final boolean ftWHXBZqkC = CwjcJoXDeI.gpuCulling;
   private final boolean frFfJlZxqo = CwjcJoXDeI.waterRefs;
   private final boolean fcAuVEJGgN = CgvIbJLwji.waterCullOn;
   private final boolean fviMGqtzjG = CwjcJoXDeI.waterCull;
   private final boolean fABxjGPwRQ = CwjcJoXDeI.biomeBlend;
   private final boolean fuglcHkjTO = CwjcJoXDeI.smoothLight;
   private final boolean fgzDnwpHBD = CwjcJoXDeI.vanillaAo;
   private final boolean fnaoWLQyoI = CwjcJoXDeI.solidPass;
   private final boolean fgtrEAxmqL = CwjcJoXDeI.drawGeometry;
   private final boolean fGlImnGjAQ = CwjcJoXDeI.cullModels;
   private final boolean fuKQcNAaQQ = CwjcJoXDeI.edgeSmoothing;
   private final boolean fturbzJVtD = CwjcJoXDeI.ambientOcclusion;
   private final boolean fwNpZvacfb = CwjcJoXDeI.visibilityBuffer;
   private final boolean fIQawTamFo = CwjcJoXDeI.reuseStill;
   private final boolean fBnidjbqFZ = CutaKGufcl.fFiFXchjCl;
   private final boolean fBRXHFEQnn = CwjcJoXDeI.drawWater;
   private final boolean fSsNksyMob = CwjcJoXDeI.drawBeams;
   private final float fHTaYpviNa = CwjcJoXDeI.modelFarPixels;
   private final int fboMRdnCTx = CwjcJoXDeI.modelSmoothPixels;
   private final boolean fYJtLKoEAR = VulkanMod.indirectDraws;
   private final boolean fvUQXZKLji = VulkanMod.mergePasses;
   private final boolean fnYzsiTyLf = VulkanMod.lazyRebind;
   private int fRBbuyhHcs;
   private int frdrgRbFvy;
   private boolean fIHOIEXdGF;
   private boolean fQDKOEpTXT;
   private int fRPOlpFOYc;
   private boolean foIWqdImzo;
   private final AtomicLong fEACEYwnsR = new AtomicLong();
   private final AtomicLong fDBhGpcpeJ = new AtomicLong();
   private final AtomicLong fvNgeJWoXM = new AtomicLong();
   private final List<Runnable> fdGaItBjNO = new ArrayList<>();
   private final Queue<long[]> fOivafAgML = new ConcurrentLinkedQueue<>();
   private long fXxpbWlIjN = CmNqIqOPFR.CAPTURES.get();
   private long fTTrZDDFZe = CmNqIqOPFR.CAPTURE_NANOS.get();
   private long fcdZcFZGbl = CmNqIqOPFR.CAPTURE_NANOS.get();
   private long fsuhLoLObA;
   private int fMSkbucesK = -1;
   private int fBfmsutbID;
   private long fFdmFXzotb = CepSnOtSjj.NHFlcEDgrb.fnmHDduJeN.get();
   private long fLBFNzQeRt = CepSnOtSjj.NHFlcEDgrb.ftzvTrfoja.get();
   private long fColdFQZVv = CepSnOtSjj.NHFlcEDgrb.fqwCdnScBr.get();

   private static String mtPxngMKwO(CutaKGufcl var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < fsrwIJXwaB.length; var2++) {
         if (var0.fjARCTNAQB[var2] > 0) {
            var1.append(var1.isEmpty() ? "" : " ").append(fsrwIJXwaB[var2]).append(' ').append(var0.fjARCTNAQB[var2]);
         }
      }

      if (var0.fpJZBzaDOF > 0L) {
         var1.append(var1.isEmpty() ? "" : " ").append("(turns w/o a walk ").append(var0.fpJZBzaDOF).append(')');
      }

      if (var0.fIbEuRRzQK > 0L) {
         var1.append(var1.isEmpty() ? "" : " ")
            .append("partial ")
            .append(var0.fIbEuRRzQK)
            .append(" (parts walked ")
            .append(var0.fwwHdCpMNC)
            .append(", kept ")
            .append(var0.fucVpFdgLX)
            .append(')');
      }

      if (var0.fJqQEPUEQQ > 0) {
         var1.append(var1.isEmpty() ? "" : " ").append("(fade redraws w/o a walk ").append(var0.fJqQEPUEQQ).append(')');
      }

      return var1.isEmpty() ? "none" : var1.toString();
   }

   CiavSMhXoO(CReNmVTXmt var1, int var2) {
      this(var1, var2, null, false);
   }

   CiavSMhXoO(CReNmVTXmt var1, int var2, List<CNALfNcBqE.NGchDGwmwF> var3, boolean var4) {
      if (var3 != null) {
         Options var5 = Minecraft.m_91087_().f_91066_;
         this.fQDKOEpTXT = (Boolean)var5.m_231817_().m_231551_();
         this.fRPOlpFOYc = (Integer)var5.m_232035_().m_231551_();
         var5.m_231817_().m_231514_(false);
         var5.m_232035_().m_231514_(260);
         this.foIWqdImzo = true;
      }

      long var10 = System.nanoTime();
      this.fejPOmURmt = var3 == null ? List.of() : var3;
      this.ab = var3 != null;
      this.full = var4;
      this.live = var2 <= 0;
      this.fsrcSTZSiy = var2 * 1000000000L;
      this.fCUbiaULmR = !this.live && !this.ab ? var10 + this.fsrcSTZSiy : Long.MAX_VALUE;
      CRzWqspkuG.mBIfXBPszh();
      CRzWqspkuG.on = true;
      this.fteHuYLJex = var10 + this.fsrcSTZSiy;
      this.fOEReTjKRi = var10;
      this.fzpHCJlsqm = mNKQhLnNAj();
      this.mFIRamKqor();
      Thread var7 = Thread.currentThread();
      Thread var8 = new Thread(() -> this.mwBtoeTXDI(var7), "SGVulkanite perf watcher");
      var8.setDaemon(true);
      var8.start();
      this.fYNUpALKxn = var1.levelCounters();
      this.fcQWtLeCof = CqJHARWxaT.rawCounters();
      ChUJOBkqqg.enabled = true;
      if (this.ab) {
         this.apply(0, var10);
         SGVulkanite.LOGGER
            .info(
               "[perf] {}: {} segments of {} s: {}",
               new Object[]{
                  var4 ? "full" : "a/b", this.fejPOmURmt.size(), var2, String.join(", ", this.fejPOmURmt.stream().map(CNALfNcBqE.NGchDGwmwF::name).toList())
               }
            );
      }

      Minecraft var9 = Minecraft.m_91087_();
      SGVulkanite.LOGGER
         .info(
            "[perf] start, {} s. gpu: {} | window {}x{} | vsync {} fps limit {} | exact trees {} | render distance {} | fov {} | quality {} px | lod distance {} | gpu memory {} mb | upload {} mb | {} workers | {} cpus | max heap {} mb | java {}",
            new Object[]{
               var2,
               "opengl",
               var9.m_91268_().m_85441_(),
               var9.m_91268_().m_85442_(),
               var9.f_91066_.m_231817_().m_231551_(),
               var9.f_91066_.m_232035_().m_231551_(),
               var1.config().seedGenExactTrees,
               var9.f_91066_.m_193772_(),
               var9.f_91066_.m_231837_().m_231551_(),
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
      SGVulkanite.LOGGER.info("[perf] screen: {}", CKmeauQsSS.mpwYfDcdXo());
      SGVulkanite.LOGGER
         .info(
            "[perf] mods: sodium {}, c2me {}, voxy {}, iris {}, distant horizons {} | gc: {} | jvm args: {}",
            new Object[]{
               mGwkNBNImE("sodium"),
               mGwkNBNImE("c2me"),
               mGwkNBNImE("voxy"),
               mGwkNBNImE("iris"),
               mGwkNBNImE("distanthorizons"),
               ManagementFactory.getGarbageCollectorMXBeans().stream().map(MemoryManagerMXBean::getName).toList(),
               ManagementFactory.getRuntimeMXBean().getInputArguments().stream().filter(var0 -> var0.startsWith("-X")).toList()
            }
         );
   }

   private void mwBtoeTXDI(Thread var1) {
      while (this.fULxuEgvsi) {
         try {
            Thread.sleep(5L);
         } catch (InterruptedException var5) {
            return;
         }

         long var2 = this.fAdlaVsvHY;
         if (System.nanoTime() - var2 > 25000000L) {
            StackTraceElement[] var4 = var1.getStackTrace();
            if (var2 == this.fAdlaVsvHY && var4.length > 0) {
               this.fKqFJccafD.computeIfAbsent(mOMhSJWcCf(var4), var0 -> new int[1])[0]++;
            }
         }
      }
   }

   private static String mOMhSJWcCf(StackTraceElement[] var0) {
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

   private void mpakCxVilG() {
      this.fULxuEgvsi = false;
      long var1 = this.fKqFJccafD.values().stream().mapToLong(var0 -> var0[0]).sum();
      SGVulkanite.LOGGER.info("[perf] render thread in frames over {} ms, {} samples 5 ms apart:", 25L, var1);
      this.fKqFJccafD
         .entrySet()
         .stream()
         .sorted((var0, var1x) -> var1x.getValue()[0] - var0.getValue()[0])
         .limit(12L)
         .forEach(var0 -> SGVulkanite.LOGGER.info("[perf]   {} {}", var0.getValue()[0], var0.getKey()));
   }

   private static boolean mGwkNBNImE(String var0) {
      return Loader.IT.isModLoaded(var0);
   }

   private static long mNKQhLnNAj() {
      long var0 = 0L;

      for (GarbageCollectorMXBean var3 : ManagementFactory.getGarbageCollectorMXBeans()) {
         if (!var3.getName().contains("Cycles")) {
            var0 += Math.max(0L, var3.getCollectionTime());
         }
      }

      return var0;
   }

   private void mFIRamKqor() {
      for (GarbageCollectorMXBean var2 : ManagementFactory.getGarbageCollectorMXBeans()) {
         if (!var2.getName().contains("Cycles") && var2 instanceof NotificationEmitter var3) {
            NotificationListener var4 = (var1, var2x) -> {
               if ("com.sun.management.gc.notification".equals(var1.getType())) {
                  long var3x = GarbageCollectionNotificationInfo.from((CompositeData)var1.getUserData()).getGcInfo().getDuration();
                  this.fEACEYwnsR.incrementAndGet();
                  this.fOivafAgML.add(new long[]{System.nanoTime(), var3x});
                  this.fDBhGpcpeJ.addAndGet(var3x);
                  this.fvNgeJWoXM.accumulateAndGet(var3x, Math::max);
               }
            };
            var3.addNotificationListener(var4, null, null);
            this.fdGaItBjNO.add(() -> {
               try {
                  var3.removeNotificationListener(var4);
               } catch (ListenerNotFoundException var3x) {
               }
            });
         }
      }
   }

   boolean mOkYDfsrIK(CReNmVTXmt var1, CutaKGufcl var2, CwjcJoXDeI var3, long var4, long var6, double var8, double var10, double var12, Matrix4fc var14) {
      long var15 = System.nanoTime();
      this.fAdlaVsvHY = var15;
      long var17 = CmNqIqOPFR.CAPTURE_NANOS.get();
      this.fsuhLoLObA = Math.max(this.fsuhLoLObA, var17 - this.fcdZcFZGbl);
      this.fcdZcFZGbl = var17;
      if (!this.fIHOIEXdGF) {
         this.fIHOIEXdGF = true;
         var2.fGrBdjexuJ = 0L;
         Arrays.fill(var2.fjARCTNAQB, 0);
         var2.fpJZBzaDOF = 0L;
         var2.fJqQEPUEQQ = 0;
         var2.fIbEuRRzQK = 0L;
         var2.fwwHdCpMNC = 0L;
         var2.fucVpFdgLX = 0L;
      }

      if (this.fWUOkdotgj == 0L) {
         this.fWUOkdotgj = var15;
         this.fIFFazxcHS = var8;
         this.fCkDWuRPFu = var10;
         this.fjXlFciCPG = var12;
         this.fEROWxIJWI = var2.fHZOVfZQSg;
         return false;
      }

      double var19 = (var15 - this.fWUOkdotgj) / 1000000.0;
      this.fWUOkdotgj = var15;
      float var21 = (float)Math.toDegrees(Math.atan2(-var14.m02(), var14.m22()));
      float var22 = (float)Math.toDegrees(Math.asin(Math.max(-1.0, Math.min(1.0, var14.m12()))));
      double var23 = 0.0;
      if (!Float.isNaN(this.fIthOqqlRD)) {
         double var25 = Math.abs(((var21 - this.fIthOqqlRD) % 360.0 + 540.0) % 360.0 - 180.0);
         var23 = Math.hypot(var25, var22 - this.fGDrIanqYU);
      }

      this.fIthOqqlRD = var21;
      this.fGDrIanqYU = var22;
      double var38 = Math.sqrt(
         (var8 - this.fIFFazxcHS) * (var8 - this.fIFFazxcHS)
            + (var10 - this.fCkDWuRPFu) * (var10 - this.fCkDWuRPFu)
            + (var12 - this.fjXlFciCPG) * (var12 - this.fjXlFciCPG)
      );
      this.fIFFazxcHS = var8;
      this.fCkDWuRPFu = var10;
      this.fjXlFciCPG = var12;
      long var27 = 0L;
      long var29 = var2.fHZOVfZQSg - this.fEROWxIJWI;
      this.fEROWxIJWI = var2.fHZOVfZQSg;
      double[] var31 = var3.gpuFrame();
      this.fdOlzsNLrn = this.fdOlzsNLrn + var2.mRRJjwiAGD();
      this.fPRvOVPHrw++;
      Map var32 = !CReNmVTXmt.paused && CReNmVTXmt.drawing ? ChUJOBkqqg.mqQRVQkdjy() : Map.of();

      for (Entry var34 : var32.entrySet()) {
         double[] var35 = this.fhWNTufzXZ.computeIfAbsent((String)var34.getKey(), var0 -> new double[2]);
         var35[0] += var34.getValue();
         var35[1]++;
      }

      if (!var32.isEmpty()) {
         for (Entry var41 : ChUJOBkqqg.mSdcObqvLg().entrySet()) {
            double[] var44 = this.fjHWNiUrqh.computeIfAbsent((String)var41.getKey(), var0 -> new double[2]);
            var44[0] += var41.getValue();
            var44[1]++;
         }
      }

      long[] var40 = CRzWqspkuG.mBIfXBPszh();
      if (this.ab && this.fUVbTlMNfW < this.fejPOmURmt.size()) {
         long var42 = this.fMSkbucesK != this.fUVbTlMNfW ? 0L : Math.max(1L, (var15 - this.fvxvzJRHtM) / 1000000L);
         this.fMSkbucesK = this.fUVbTlMNfW;
         this.fejPOmURmt.get(this.fUVbTlMNfW).tick().accept(var42);
      }

      boolean var43 = this.ab && ++this.fcqICPqivE > 30 && var15 >= this.fiPvAGLrqw;

      for (int var45 = 0; var45 < var40.length; var45++) {
         this.fzWzdfsmOu[var45] = this.fzWzdfsmOu[var45] + var40[var45];
         if (var43) {
            this.fkzbjQQzBr[var45] = this.fkzbjQQzBr[var45] + var40[var45];
         }
      }

      if (var43) {
         this.fEbTrakRUc.add(var19);

         for (Entry var36 : var32.entrySet()) {
            double[] var37 = this.fnkpEyZNMp.computeIfAbsent((String)var36.getKey(), var0 -> new double[2]);
            var37[0] += var36.getValue();
            var37[1]++;
         }

         if (var31 != null) {
            this.fRBbuyhHcs = (int)var31[8];
            this.frdrgRbFvy = (int)var31[3];
         }
      }

      this.ftqgVmXSwf
         .add(
            new CiavSMhXoO.NHqSnTwJNx(
               var15,
               var19,
               var6 / 1000000.0,
               var2.fQTBpOBEio / 1000000.0,
               var2.fzMDSZbzeL / 1000000.0,
               var2.fXbqNCOsFm / 1000000.0,
               var2.fRzFSLNrAD / 1000000.0,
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
               var2.fmgkBuFMQj,
               var23,
               var38,
               var27,
               var29,
               var40[0] / 1000000.0,
               var40[1] / 1000000.0,
               var40[2] / 1000000.0,
               var40[3] / 1000000.0
            )
         );
      if (var15 - this.fOEReTjKRi >= 1000000000L) {
         this.fOEReTjKRi = var15;
         this.fzYeAyVnAu++;
         this.mgWlNniWEK(var2, var3, var1);
      }

      if (this.ab && var15 >= this.fteHuYLJex) {
         this.mXykdqmwmr();
         this.fejPOmURmt.get(this.fUVbTlMNfW).done().run();
         this.fUVbTlMNfW++;
         if (this.fUVbTlMNfW < this.fejPOmURmt.size()) {
            this.apply(this.fUVbTlMNfW, var15);
         }
      }

      if (var15 >= this.fCUbiaULmR || this.ab && this.fUVbTlMNfW >= this.fejPOmURmt.size()) {
         this.mYtHNwfFKf();

         for (String var48 : this.fpLTtbxLJq) {
            SGVulkanite.LOGGER.info(var48);
         }

         this.mluKnqAtHm(var1);
         if (this.ab) {
            this.report();
         }

         return true;
      } else {
         return false;
      }
   }

   private void apply(int var1, long var2) {
      this.fcqICPqivE = 0;
      this.fEbTrakRUc.clear();
      this.fnkpEyZNMp.clear();
      Arrays.fill(this.fkzbjQQzBr, 0L);
      this.mnCgMVctPQ();
      this.fvxvzJRHtM = var2;
      this.fiPvAGLrqw = var2 + this.fejPOmURmt.get(var1).settleSeconds() * 1000000000L;
      this.fteHuYLJex = this.fiPvAGLrqw + this.fsrcSTZSiy;
   }

   private void mnCgMVctPQ() {
      CReNmVTXmt.paused = false;
      CReNmVTXmt.drawing = true;
      CwjcJoXDeI.gpuCulling = this.ftWHXBZqkC;
      CwjcJoXDeI.biomeBlend = this.fABxjGPwRQ;
      CwjcJoXDeI.smoothLight = this.fuglcHkjTO;
      CwjcJoXDeI.ambientOcclusion = this.fturbzJVtD;
      CwjcJoXDeI.edgeSmoothing = this.fuKQcNAaQQ;
      CwjcJoXDeI.visibilityBuffer = this.fwNpZvacfb;
      CwjcJoXDeI.reuseStill = this.fIQawTamFo;
      CutaKGufcl.fFiFXchjCl = this.fBnidjbqFZ;
      CwjcJoXDeI.vanillaAo = this.fgzDnwpHBD;
      CwjcJoXDeI.solidPass = this.fnaoWLQyoI;
      CwjcJoXDeI.drawGeometry = this.fgtrEAxmqL;
      CwjcJoXDeI.cullModels = this.fGlImnGjAQ;
      CwjcJoXDeI.drawWater = this.fBRXHFEQnn;
      CwjcJoXDeI.drawBeams = this.fSsNksyMob;
      CwjcJoXDeI.modelFarPixels = this.fHTaYpviNa;
      CwjcJoXDeI.modelSmoothPixels = this.fboMRdnCTx;
      VulkanMod.indirectDraws = this.fYJtLKoEAR;
      VulkanMod.mergePasses = this.fvUQXZKLji;
      VulkanMod.lazyRebind = this.fnYzsiTyLf;
      CwjcJoXDeI.waterTest = 0;
      ChUJOBkqqg.exact = false;
      CwjcJoXDeI.waterRefs = this.frFfJlZxqo;
      CgvIbJLwji.waterCullOn = this.fcAuVEJGgN;
      CwjcJoXDeI.waterCull = this.fviMGqtzjG;
   }

   private void report() {
      List var1 = CNALfNcBqE.mfgBpAsPrk(this.fWLETtYKTV, this.fcwvkuXrUC);
      Minecraft var2 = Minecraft.m_91087_();

      try {
         Path var3 = var2.f_91069_.toPath().resolve("sgvulkanite").resolve("perf");
         Files.createDirectories(var3);
         Path var4 = var3.resolve((this.full ? "full-" : "ab-") + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss")) + ".txt");
         ArrayList var5 = new ArrayList<>(this.fpLTtbxLJq);
         var5.add("");
         var5.add("against the normal steps around each (scenes: against render distance 2), most fps first:");
         var5.addAll(var1);
         Files.write(var4, var5);
         SGVulkanite.LOGGER.info("[perf] written to {}", var4);
         if (var2.f_91074_ != null) {
            var2.f_91074_.m_5661_(Component.m_237113_("SGVulkanite: Perf run done, report saved to " + var4), false);
            if (this.full) {
               for (int var6 = 0; var6 < Math.min(6, var1.size() - 1); var6++) {
                  var2.f_91074_.m_5661_(Component.m_237113_("  " + (String)var1.get(var6)), false);
               }

               if (!var1.isEmpty()) {
                  var2.f_91074_.m_5661_(Component.m_237113_("  " + (String)var1.get(var1.size() - 1)), false);
               }
            }
         }
      } catch (IOException var7) {
         SGVulkanite.LOGGER.warn("SGVulkanite could not write the perf report: {}", var7.toString());
      }
   }

   void mYtHNwfFKf() {
      this.fULxuEgvsi = false;
      CRzWqspkuG.on = false;
      if (this.ab && this.fUVbTlMNfW < this.fejPOmURmt.size()) {
         this.fejPOmURmt.get(this.fUVbTlMNfW).done().run();
      }

      this.mnCgMVctPQ();
      ChUJOBkqqg.enabled = false;
      if (this.foIWqdImzo) {
         this.foIWqdImzo = false;
         Minecraft.m_91087_().f_91066_.m_231817_().m_231514_(this.fQDKOEpTXT);
         Minecraft.m_91087_().f_91066_.m_232035_().m_231514_(this.fRPOlpFOYc);
      }
   }

   private void mXykdqmwmr() {
      if (!this.fEbTrakRUc.isEmpty()) {
         double[] var1 = this.fEbTrakRUc.stream().mapToDouble(Double::doubleValue).sorted().toArray();
         double var2 = this.fEbTrakRUc.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
         int var4 = this.fEbTrakRUc.size();
         this.fWLETtYKTV.add(this.fejPOmURmt.get(this.fUVbTlMNfW).name());
         this.fcwvkuXrUC.add(1000.0 / var2);
         this.fpLTtbxLJq
            .add(
               String.format(
                  Locale.ROOT,
                  "[perf] a/b %-22s %4.0f fps | frame avg %.2f p50 %.2f p99 %.2f = gpu wait %.2f + render cpu %.2f + other %.2f | gpu %s total %.2f | candidates %,d drawn %,d",
                  this.fejPOmURmt.get(this.fUVbTlMNfW).name(),
                  1000.0 / var2,
                  var2,
                  var1[var1.length / 2],
                  var1[(int)Math.min(var1.length - 1, var1.length * 0.99)],
                  this.fkzbjQQzBr[1] / 1000000.0 / var4,
                  this.fkzbjQQzBr[0] / 1000000.0 / var4,
                  Math.max(0.0, var2 - (this.fkzbjQQzBr[1] + this.fkzbjQQzBr[0]) / 1000000.0 / var4),
                  mUTdZqOrhD(this.fnkpEyZNMp, var4),
                  mOFFhiZrIk(this.fnkpEyZNMp, var4),
                  this.fRBbuyhHcs,
                  this.frdrgRbFvy
               )
            );
      }
   }

   private static String mUTdZqOrhD(Map<String, double[]> var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (Entry var4 : var0.entrySet()) {
         var2.append(String.format(Locale.ROOT, "%s %.2f, ", var4.getKey(), ((double[])var4.getValue())[0] / Math.max(1, var1)));
      }

      return var2.length() == 0 ? "(no timestamps) " : var2.toString();
   }

   private static double mOFFhiZrIk(Map<String, double[]> var0, int var1) {
      double var2 = 0.0;

      for (double[] var5 : var0.values()) {
         var2 += var5[0] / Math.max(1, var1);
      }

      return var2;
   }

   private String mwJjXqkFuL(CReNmVTXmt var1, CutaKGufcl var2) {
      long[][] var3 = var1.levelCounters();
      StringBuilder var4 = new StringBuilder();
      long var5 = 0L;

      for (int var7 = 0; var7 < var3[0].length; var7++) {
         long var8 = var3[0][var7] - this.fYNUpALKxn[0][var7];
         if (var8 > 0L) {
            var5 += var8;
            var4.append(
               String.format(
                  Locale.ROOT,
                  "L%d %d (%.1f+%.1f) ",
                  var7,
                  var8,
                  (var3[1][var7] - this.fYNUpALKxn[1][var7]) / 1000000.0 / var8,
                  (var3[2][var7] - this.fYNUpALKxn[2][var7]) / 1000000.0 / var8
               )
            );
         }
      }

      this.fYNUpALKxn = var3;
      long[] var16 = CqJHARWxaT.rawCounters();
      long var17 = var16[0] - this.fcQWtLeCof[0] + (var16[1] - this.fcQWtLeCof[1]) + (var16[2] - this.fcQWtLeCof[2]);
      double var10 = (var16[3] - this.fcQWtLeCof[3]) / 1000000.0;
      this.fcQWtLeCof = var16;
      double[] var12 = var2.fNsnqhCPlj.toDoubleArray();
      var2.fNsnqhCPlj.clear();
      Arrays.sort(var12);
      double var13 = this.fdOlzsNLrn / Math.max(1.0, this.fPRvOVPHrw);
      this.fdOlzsNLrn = 0.0;
      this.fPRvOVPHrw = 0;
      String var15 = String.format(
         Locale.ROOT,
         "tiles drawn in part %.0f avg | builds %d: %s| new tiles ready avg %.0f p95 %.0f ms (%d) | rebuilt within 60 s of eviction %d, evicted %d, unwanted when done %d | exact tree/plant chunk runs %d (%.1f ms each, %.0f ms total)",
         var13,
         var5,
         var4,
         var12.length == 0 ? 0.0 : Arrays.stream(var12).average().orElse(0.0),
         var12.length == 0 ? 0.0 : var12[(int)Math.min(var12.length - 1, var12.length * 0.95)],
         var12.length,
         var2.fEYDCOBuaV,
         var2.fNfZubIbDM,
         var2.fmevWGMglo,
         var17,
         var17 == 0L ? 0.0 : var10 / var17,
         var10
      );
      var2.fEYDCOBuaV = 0;
      var2.fNfZubIbDM = 0;
      var2.fmevWGMglo = 0;
      var2.fVVKOtaFkj = 0;
      return var15;
   }

   private void mgWlNniWEK(CutaKGufcl var1, CwjcJoXDeI var2, CReNmVTXmt var3) {
      List var4 = this.ftqgVmXSwf.subList(this.fBfmsutbID, this.ftqgVmXSwf.size());
      this.fBfmsutbID = this.ftqgVmXSwf.size();
      if (!var4.isEmpty()) {
         double[] var5 = var4.stream().mapToDouble(CiavSMhXoO.NHqSnTwJNx::total).sorted().toArray();
         double var6 = var4.stream().mapToDouble(CiavSMhXoO.NHqSnTwJNx::turn).sum();
         double var8 = var4.stream().mapToDouble(CiavSMhXoO.NHqSnTwJNx::move).sum();
         long var10 = var4.stream().filter(CiavSMhXoO.NHqSnTwJNx::walked).count();
         long var12 = mNKQhLnNAj();
         long var14 = var12 - this.fzpHCJlsqm;
         this.fzpHCJlsqm = var12;
         long[] var16 = HeapGate.counters();
         long var17 = var16[0] - this.fkHjySJJrO[0];
         long var19 = (var16[1] - this.fkHjySJJrO[1]) / 1000000L;
         this.fkHjySJJrO = var16;
         long var21 = var4.stream().mapToLong(CiavSMhXoO.NHqSnTwJNx::uploadBytes).sum();
         long var23 = CmNqIqOPFR.CAPTURE_NANOS.get();
         long var25 = CmNqIqOPFR.CAPTURES.get();
         SGVulkanite.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "[perf] %2ds captures: %d chunks copied on the render thread in %.2f ms, the most in one frame %.2f ms",
                  this.fzYeAyVnAu,
                  var25 - this.fXxpbWlIjN,
                  (var23 - this.fTTrZDDFZe) / 1000000.0,
                  this.fsuhLoLObA / 1000000.0
               )
            );
         this.fXxpbWlIjN = var25;
         this.fTTrZDDFZe = var23;
         this.fsuhLoLObA = 0L;
         SGVulkanite.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "[perf] %2ds: %d frames, %.0f fps | frame avg %.2f p99 %.2f max %.2f jitter %.2f | lod cpu %.2f (upload %.2f walk %.2f pick %.2f req %.2f flush %.2f record %.2f) | gpu cull %.2f+%.2f draw %.2f | candidates %,d: %,d backfacing %,d off screen %,d sub pixel %,d waited %,d drawn, %,d groups (%,d to the per quad test) | walks %d (%s, %,d tiles each) | turned %.0f deg moved %.1f blocks | uploads %.1f mb | gc %d ms | heap %,d of %,d mb (full: %d waits %d ms) | %d captures waiting | tiles %,d known %,d queued, %d arenas",
                  this.fzYeAyVnAu,
                  var4.size(),
                  1000.0 / mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::total),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::total),
                  var5[(int)Math.min(var5.length - 1, var5.length * 0.99)],
                  var5[var5.length - 1],
                  jitter(var4),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::lod),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::upload),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::walk),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::pick),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::requests),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::flush),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::record),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::early),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::late),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::draw),
                  J17.<CiavSMhXoO.NHqSnTwJNx>last(var4).candidates(),
                  J17.<CiavSMhXoO.NHqSnTwJNx>last(var4).backfacing(),
                  J17.<CiavSMhXoO.NHqSnTwJNx>last(var4).offScreen(),
                  J17.<CiavSMhXoO.NHqSnTwJNx>last(var4).subPixel(),
                  J17.<CiavSMhXoO.NHqSnTwJNx>last(var4).waited(),
                  J17.<CiavSMhXoO.NHqSnTwJNx>last(var4).drawn(),
                  J17.<CiavSMhXoO.NHqSnTwJNx>last(var4).groups(),
                  J17.<CiavSMhXoO.NHqSnTwJNx>last(var4).tested(),
                  var10,
                  mtPxngMKwO(var1),
                  var10 == 0L ? 0L : var1.fGrBdjexuJ / var10,
                  var6,
                  var8,
                  var21 / 1048576.0,
                  var14,
                  Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory() >> 20,
                  Runtime.getRuntime().maxMemory() >> 20,
                  var17,
                  var19,
                  var3.waitingCaptures(),
                  var1.mWViiFxdIA(),
                  var1.mawdqMNneQ(),
                  var2.arenaCount()
               )
            );
         var1.fGrBdjexuJ = 0L;
         Arrays.fill(var1.fjARCTNAQB, 0);
         var1.fpJZBzaDOF = 0L;
         var1.fJqQEPUEQQ = 0;
         var1.fIbEuRRzQK = 0L;
         var1.fwwHdCpMNC = 0L;
         var1.fucVpFdgLX = 0L;
         long var27 = CepSnOtSjj.NHFlcEDgrb.fnmHDduJeN.get();
         long var29 = CepSnOtSjj.NHFlcEDgrb.ftzvTrfoja.get();
         long var31 = CepSnOtSjj.NHFlcEDgrb.fqwCdnScBr.get();
         String var33 = String.format(
            Locale.ROOT,
            "heights on the gpu %s a frame (%d batches, %d tiles, %s, %s)",
            var27 == 0L ? "?" : String.format(Locale.ROOT, "%.2f ms", (var27 - this.fFdmFXzotb) / 1000000.0 / var4.size()),
            var29 - this.fLBFNzQeRt,
            var31 - this.fColdFQZVv,
            CepSnOtSjj.NHFlcEDgrb.fePHddIvvT ? "graphics queue" : "own queue",
            (CepSnOtSjj.NHFlcEDgrb.moving ? "moving" : "still")
               + (
                  CepSnOtSjj.NHFlcEDgrb.funBghqdbi
                     ? String.format(Locale.ROOT, ", integrated gpu: at most %.0f%% of it", CepSnOtSjj.NHFlcEDgrb.fmjGOULQEH * 100.0)
                     : ""
               )
         );
         this.fFdmFXzotb = var27;
         this.fLBFNzQeRt = var29;
         this.fColdFQZVv = var31;
         SGVulkanite.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "[perf] %2ds gpu passes: %stotal %.2f | cpu between the same marks: %stotal %.2f | %s | %s",
                  this.fzYeAyVnAu,
                  mUTdZqOrhD(this.fhWNTufzXZ, var4.size()),
                  mOFFhiZrIk(this.fhWNTufzXZ, var4.size()),
                  mUTdZqOrhD(this.fjHWNiUrqh, var4.size()),
                  mOFFhiZrIk(this.fjHWNiUrqh, var4.size()),
                  var33,
                  this.mwJjXqkFuL(var3, var1)
               )
            );
         this.fjHWNiUrqh.clear();
         long[] var34 = (long[])this.fzWzdfsmOu.clone();
         Arrays.fill(this.fzWzdfsmOu, 0L);
         int var35 = var4.size();
         double var36 = mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::total);
         double var38 = var34[0] / 1000000.0 / var35;
         double var40 = var34[1] / 1000000.0 / var35;
         double var42 = var34[2] / 1000000.0 / var35;
         double var44 = var34[3] / 1000000.0 / var35;
         double var46 = mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::lod);
         double var48 = mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::upload)
            + mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::walk)
            + mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::pick)
            + mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::requests)
            + mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::flush)
            + mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::record);
         SGVulkanite.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "[perf] %2ds frame %.3f ms = gpu wait %.3f + acquire %.3f + present %.3f + render cpu %.3f (lods %.3f: upload %.3f walk %.3f pick %.3f req %.3f flush %.3f record %.3f other %.3f, vanilla+sodium %.3f) + rest %.3f (ticks, input, extract) | lod gpu %.3f of the frame %.0f%% | %d of %d frames w/o culling (nothing moved)",
                  this.fzYeAyVnAu,
                  var36,
                  var40,
                  var42,
                  var44,
                  var38,
                  var46,
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::upload),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::walk),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::pick),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::requests),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::flush),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::record),
                  Math.max(0.0, var46 - var48),
                  Math.max(0.0, var38 - var46),
                  Math.max(0.0, var36 - var40 - var42 - var44 - var38),
                  mOFFhiZrIk(this.fhWNTufzXZ, var35),
                  100.0 * mOFFhiZrIk(this.fhWNTufzXZ, var35) / Math.max(1.0E-9, var36),
                  CwjcJoXDeI.stillFrames,
                  var35
               )
            );
         CwjcJoXDeI.stillFrames = 0;
         SGVulkanite.LOGGER.info(String.format(Locale.ROOT, "[perf] %2ds record cpu by step (ms a frame): %s", this.fzYeAyVnAu, CvbWTkPIyC.mHCEhpUWhg(var35)));
         SGVulkanite.LOGGER.info(String.format(Locale.ROOT, "[perf] %2ds candidate quads %s", this.fzYeAyVnAu, var1.mCazZBEMAi()));
         this.fhWNTufzXZ.clear();
         if (this.live) {
            this.ftqgVmXSwf.clear();
            this.fBfmsutbID = 0;
         }
      }
   }

   private static double jitter(List<CiavSMhXoO.NHqSnTwJNx> var0) {
      double var1 = 0.0;

      for (int var3 = 1; var3 < var0.size(); var3++) {
         var1 += Math.abs(((CiavSMhXoO.NHqSnTwJNx)var0.get(var3)).total() - ((CiavSMhXoO.NHqSnTwJNx)var0.get(var3 - 1)).total());
      }

      return var0.size() < 2 ? 0.0 : var1 / (var0.size() - 1);
   }

   private void mluKnqAtHm(CReNmVTXmt var1) {
      this.mpakCxVilG();
      if (!this.ftqgVmXSwf.isEmpty()) {
         double[] var2 = this.ftqgVmXSwf.stream().mapToDouble(CiavSMhXoO.NHqSnTwJNx::total).sorted().toArray();
         SGVulkanite.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "[perf] done: %d frames, %.0f fps avg, frame p50 %.2f p90 %.2f p99 %.2f max %.2f ms, jitter %.2f ms (%d frames over twice the median), lod cpu avg %.2f ms, gpu cull avg %.2f ms",
                  this.ftqgVmXSwf.size(),
                  1000.0 / mzaXlWRHuL(this.ftqgVmXSwf, CiavSMhXoO.NHqSnTwJNx::total),
                  var2[var2.length / 2],
                  var2[(int)(var2.length * 0.9)],
                  var2[(int)Math.min(var2.length - 1, var2.length * 0.99)],
                  var2[var2.length - 1],
                  jitter(this.ftqgVmXSwf),
                  Arrays.stream(var2).filter(var1x -> var1x > 2.0 * var2[var2.length / 2]).count(),
                  mzaXlWRHuL(this.ftqgVmXSwf, CiavSMhXoO.NHqSnTwJNx::lod),
                  mzaXlWRHuL(this.ftqgVmXSwf, CiavSMhXoO.NHqSnTwJNx::early) + mzaXlWRHuL(this.ftqgVmXSwf, CiavSMhXoO.NHqSnTwJNx::late)
               )
            );
         this.fdGaItBjNO.forEach(Runnable::run);
         String var3 = ManagementFactory.getGarbageCollectorMXBeans().isEmpty() ? "?" : ManagementFactory.getGarbageCollectorMXBeans().get(0).getName();
         boolean var4 = var3.startsWith("G1");
         SGVulkanite.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "[perf] gc pauses: %d, longest %d ms, %d ms in all (%s)%s",
                  this.fEACEYwnsR.get(),
                  this.fvNgeJWoXM.get(),
                  this.fDBhGpcpeJ.get(),
                  var3,
                  var4 && this.fvNgeJWoXM.get() > 30L
                     ? ". frames that long are these pauses: -XX:MaxGCPauseMillis=25 (g1 keeps them shorter) or -XX:+UseZGC (no long pauses) in the jvm arguments"
                     : ""
               )
            );
         this.mPiZATYyam(var2[var2.length / 2]);
         ArrayList var5 = new ArrayList<>(this.ftqgVmXSwf);
         var5.sort((var0, var1x) -> Double.compare(var1x.total(), var0.total()));

         for (int var6 = 0; var6 < Math.min(5, var5.size()); var6++) {
            CiavSMhXoO.NHqSnTwJNx var7 = (CiavSMhXoO.NHqSnTwJNx)var5.get(var6);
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

   private void mPiZATYyam(double var1) {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();

      for (CiavSMhXoO.NHqSnTwJNx var6 : this.ftqgVmXSwf) {
         (var6.total() > 1.5 * var1 ? var3 : var4).add(var6);
      }

      if (!var3.isEmpty() && !var4.isEmpty()) {
         ToDoubleFunction var19 = var0 -> var0.total() - var0.render() - var0.submit() - var0.acquire() - var0.present();
         ToDoubleFunction var20 = var0 -> var0.render() - var0.lod();
         long[][] var7 = this.fOivafAgML.toArray(new long[0][]);
         int var8 = 0;
         byte var9 = 0;
         byte var10 = 0;

         for (CiavSMhXoO.NHqSnTwJNx var12 : var3) {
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
                  this.ftqgVmXSwf.size(),
                  var1,
                  mzaXlWRHuL(var3, CiavSMhXoO.NHqSnTwJNx::total),
                  mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::total),
                  mzaXlWRHuL(var3, CiavSMhXoO.NHqSnTwJNx::lod) - mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::lod),
                  mzaXlWRHuL(var3, CiavSMhXoO.NHqSnTwJNx::upload) - mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::upload),
                  mzaXlWRHuL(var3, CiavSMhXoO.NHqSnTwJNx::walk) - mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::walk),
                  mzaXlWRHuL(var3, CiavSMhXoO.NHqSnTwJNx::pick) - mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::pick),
                  mzaXlWRHuL(var3, CiavSMhXoO.NHqSnTwJNx::record) - mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::record),
                  mzaXlWRHuL(var3, var20) - mzaXlWRHuL(var4, var20),
                  mzaXlWRHuL(var3, CiavSMhXoO.NHqSnTwJNx::submit) - mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::submit),
                  mzaXlWRHuL(var3, CiavSMhXoO.NHqSnTwJNx::acquire) - mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::acquire),
                  mzaXlWRHuL(var3, CiavSMhXoO.NHqSnTwJNx::present) - mzaXlWRHuL(var4, CiavSMhXoO.NHqSnTwJNx::present),
                  mzaXlWRHuL(var3, var19) - mzaXlWRHuL(var4, var19),
                  var8,
                  Integer.valueOf(var9),
                  100.0 * var21 / var4.size(),
                  Integer.valueOf(var10),
                  mzaXlWRHuL(var3, var0 -> var0.uploadBytes() / 1024.0),
                  mzaXlWRHuL(var4, var0 -> var0.uploadBytes() / 1024.0)
               )
            );
      } else {
         SGVulkanite.LOGGER.info("[perf] spikes: none over 1.5x the median");
      }
   }

   private static double mzaXlWRHuL(List<CiavSMhXoO.NHqSnTwJNx> var0, ToDoubleFunction<CiavSMhXoO.NHqSnTwJNx> var1) {
      return var0.stream().mapToDouble(var1).average().orElse(0.0);
   }

   private record NHqSnTwJNx(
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
