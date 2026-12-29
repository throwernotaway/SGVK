package mobius.sgvulkanite.p9b923859;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongCollection;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.LongPredicate;
import mobius.seedgen.core.FrameGate;
import mobius.seedgen.core.HeapGate;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.SGVulkaniteConfig;
import mobius.sgvulkanite.p8d138c6b.CvRHpTQXHG;
import mobius.sgvulkanite.p8d138c6b.CyirrmtdLu;
import mobius.sgvulkanite.p980364eb.CNBtxeUJKp;
import mobius.sgvulkanite.p980364eb.Quads;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.FrustumIntersection;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;

public final class CQcLIIrVsI {
   private static final int fKcCZkMQjU = 0;
   private static final int fJBNESFyZl = 1;
   private static final int fahtruspok = 2;
   private static final long fKJKFYTMEr = 2000L;
   private static final long fmclEIjPrv = 250L;
   private static final int fLSwztbMLf = 120;
   private static final long ffGCrRHGXO = Long.getLong("sgvulkanite.chunksettle", 2000L);
   private static final double fCQulrQLTG = 1.0;
   private volatile long fMFDVgKyjL;
   private final AtomicInteger fDrRPIzbkV = new AtomicInteger();
   private static final long fMjOktaqOg = 250L;
   public static final int fZeXomZuDV = 1;
   public static final int fyQJQgXKFw = 2;
   public static final int foOqusEOeZ = 4;
   public static final int fOycyudUfL = 8;
   public static final int fCZjfPICKe = 16;
   public static final int fwuavjYgLF = 32;
   public static final int fqsPyPylpA = 64;
   public static final int fsjOSPNsBn = 128;
   public static final String[] fPBfANhXOJ = new String[]{"all", "generator", "real", "realfine", "leaving", "laidout", "finish", "other"};
   public final long[] fPzqojuHpd = new long[8];
   public final long[] fBaGfqURUk = new long[8];
   public final long[] fsbXCTvVrX = new long[8];
   private static final int fTphpsxAzH = Integer.getInteger("sgvulkanite.remakelog", 0);
   private int fkSedwRxRJ;
   private static final ThreadLocal<boolean[]> fCSVBdezNs = ThreadLocal.withInitial(() -> new boolean[]{true, false, false});
   private static final boolean fHyGEpywPn = Boolean.getBoolean("sgvulkanite.onepass");
   private static final double fwDiyIjufc = 20.0;
   private static final double fYbRxXtpzY = Double.parseDouble(System.getProperty("sgvulkanite.finishlater", "0.5"));
   private static final double fmDXRzdPCf = Double.parseDouble(System.getProperty("sgvulkanite.finishspeed", "9"));
   private double fjRQhOSFwy;
   private double fxDJibSaba;
   private double fiSixMpMRa = Double.NaN;
   private long fPXPIygHdI;
   private double fJXRQyIOiL;
   private static final long fjJAhSsfof = 1000L;
   private long fUBPhwnBYS;
   private final AtomicInteger ffyxnhURix = new AtomicInteger();
   private CQcLIIrVsI.NPNKnYuRzR kept;
   private static final int fEKMxibpEY = Integer.getInteger("sgvulkanite.finishspread", 2);
   private final Set<Long> fRTMzzzeVJ = ConcurrentHashMap.newKeySet();
   private final int threads;
   public long fMbVcdHzUS;
   public static final CNBtxeUJKp.NGTdjjJhPb feMvEBnjee = new CNBtxeUJKp.NGTdjjJhPb(
      0L, new int[0], new int[6], new int[0], 0, 0, 0, Integer.MIN_VALUE, new byte[0], 0, CNBtxeUJKp.fPTbleWiwS
   );
   public static final CNBtxeUJKp.NGTdjjJhPb fEfEaPAZGp = new CNBtxeUJKp.NGTdjjJhPb(
      0L, new int[0], new int[6], new int[0], 0, 0, 0, Integer.MIN_VALUE, new byte[0], 0, CNBtxeUJKp.fPTbleWiwS
   );
   private final CYNTrjNFiB fUDKsPeOia = new CYNTrjNFiB();
   private final List<CYNTrjNFiB.NmvyZVNFcK> fBeebfuJWF = new ArrayList<>();
   private List<CYNTrjNFiB.NmvyZVNFcK> fomQiofavl = List.of();
   public static volatile boolean fcIqBBuDbU = true;
   private CQcLIIrVsI.NleSJMWrew fnhIbtYlZZ = (var0, var1x, var2x, var3x) -> false;
   private CQcLIIrVsI.NleSJMWrew fBqiuHdoTC = (var0, var1x, var2x, var3x) -> false;
   private int occluded;
   private double fOBqKphYXY = 1.0;
   private double frxDcUVLLO;
   private double fSYdohWrRK;
   private double fetiuGDkeg;
   private double fTTKRyusxI;
   private final Long2ObjectOpenHashMap<CQcLIIrVsI.NNsjsQTzTG> tiles = new Long2ObjectOpenHashMap();
   private final ConcurrentLinkedQueue<CQcLIIrVsI.NHdPHncqVv> done = new ConcurrentLinkedQueue<>();
   private final AtomicInteger fezEWEYRsa = new AtomicInteger();
   private final AtomicInteger fWBdecmoiS = new AtomicInteger();
   private final AtomicInteger fzijkDyzYj = new AtomicInteger();
   private volatile ThreadPoolExecutor fElayvSNQY;
   private final ExecutorService fkClbCkRhJ;
   private final LongConsumer fbPRpXGjfu;
   private int ffOlhyxVOs;
   private final CQcLIIrVsI.NUKkAQVWVr fbiHwgyBzr;
   private int fLVIXbBiJP;
   private final LongFunction<CNBtxeUJKp.NGTdjjJhPb> fhNNUMpeCa;
   private final CvRHpTQXHG fxuOvABloV;
   private final int fdRCRBHbdf;
   private final int ffScByjeBC;
   private final PriorityQueue<CQcLIIrVsI.NPNKnYuRzR> fedROoXWfm = new PriorityQueue<>((var0, var1x) -> Double.compare(var1x.priority(), var0.priority()));
   private int fgbyLoOUJs;
   private final Matrix4f fxMOxzzsvf = new Matrix4f();
   private boolean ftNqGIxTnK;
   private boolean fvkItkqcUn;
   private boolean fOKgdgXDVi;
   private boolean fOfjtrDlKX;
   private long fadPDfnECN;
   private double fZzWnOyzFs;
   private double fflWoJlueL;
   private double fMFGuRNlfe;
   private double fVmyZSRHHT;
   private double ftNBkQmCGT;
   private double fVBnJBvGVw;
   private double fZyPzeJJvF;
   private double fuoITCkyEM;
   private double ftWTvPRIzn;
   private float fmVPQcsPYs;
   private final List<CQcLIIrVsI.NNsjsQTzTG> fmnjyZGmTy = new ArrayList<>();
   private boolean friCFcoMZs;
   private int fLmbCmAoxl;
   private int fIwwFZOrNz;
   private int fwXqyXrCas;
   private boolean full;
   private long fuxsezNgIx;
   private final List<CvRHpTQXHG.NbQyEZYGHw> fXuJkLDQzJ = new ArrayList<>();
   private final List<CvRHpTQXHG.NbQyEZYGHw> frMXFvCLpF = new ArrayList<>();
   private final List<CvRHpTQXHG.NbQyEZYGHw> fyQKqLStFF = new ArrayList<>();
   private final List<CvRHpTQXHG.NbQyEZYGHw> fnFsXwIOGu = new ArrayList<>();
   private final List<CvRHpTQXHG.NbQyEZYGHw> fJkQmcQIQy = new ArrayList<>();
   private final List<CvRHpTQXHG.NbQyEZYGHw> fPlUEVJQTx = new ArrayList<>();
   private final List<CvRHpTQXHG.NbQyEZYGHw> fOYNFCDzim = new ArrayList<>();
   private final List<CvRHpTQXHG.NbQyEZYGHw> fyzLnqWSYz = new ArrayList<>();
   static final boolean fQfyuuOktW = !"false".equals(System.getProperty("sgvulkanite.asyncwalk"));
   private static final ExecutorService faZgBsCXTk = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "SGVulkanite tile walk");
      var1.setDaemon(true);
      var1.setPriority(10);
      return var1;
   });
   private @Nullable Future<?> walkJob;
   private @Nullable Runnable walkFinish;
   private final ArrayDeque<Runnable> fexVZRORER = new ArrayDeque<>();
   private @Nullable Runnable beforeWalk;
   public long fLIFTTBbfN;
   public long fmDvIOhAna;
   private long fFTIaBNMfj;
   private int fMDitOZdSh;
   private int fkjrrcLUlV;
   private final FrustumIntersection fXaQuFvHMo = new FrustumIntersection();
   private final FrustumIntersection fDptUMaIIS = new FrustumIntersection();
   private final Matrix4f fnyxvPugCG = new Matrix4f();
   private long fuedGJcgIf;
   private double fQuqlJHTjK;
   private double fRQAQOBgln;
   private double ftqUAeHlcU;
   private double fZqRnIvEBw;
   private double radius;
   private double flnUhvhlPE;
   private float fMKjNcavat;
   private double fNonpUepYj;
   private double fWHyWqiitx;
   private double fFOBOBsVWo;
   private double fEzUaMRJsa;
   private int fmZBuryrcv;
   long fDvCeEIOGg;
   long fqKdnzihrM;
   final int[] fIGCuiLSAk = new int[8];
   private double fBlIQVztGb;
   long ftKzrSIyfe;
   long fzXANFMRmp;
   long fFkFSXPMua;
   boolean fzsKzKUOer;
   long fcDuQlqUVD;
   long fLXaRAGWgd;
   public long fyIYaRwzam;
   private long fgvsGqUilQ;
   private static final boolean fxuQVPZFHN = !"false".equals(System.getProperty("sgvulkanite.modelbins"));
   private long fnUgnXRooh;
   private long fcnllItfYE;
   private long fEaihuSGnn;
   private boolean fhQXqqimIA;
   private double fUtLnuokDt;
   private static final boolean fHySgwphnR = !"false".equals(System.getProperty("sgvulkanite.keephidden"));
   private static final double fmofneiqyi = 0.8;
   private static final boolean fiJIRvQRrB = !"false".equals(System.getProperty("sgvulkanite.facingoff"));
   private static final boolean fXTGaiTMgq = !Boolean.getBoolean("sgvulkanite.zoompriority");
   public final AtomicLong ffPrWnEBTt = new AtomicLong();
   private double fPQoEoIpKp = Double.MAX_VALUE;
   private double fZceeUTrjN = Double.MAX_VALUE;
   private double fFmkyjpKYr = Double.NEGATIVE_INFINITY;
   private double frUnpAuTxx = Double.NEGATIVE_INFINITY;
   private double fWpDFJNqwq = Double.POSITIVE_INFINITY;
   private double fYgedEOgwm = Double.POSITIVE_INFINITY;
   private int fAWCqscOWA;
   private int ffZwtbeDQN;
   private static final long fLMILJKKBm = Long.getLong("sgvulkanite.newtilesgap", 66L);
   private final LongOpenHashSet fUraHEOJKD = new LongOpenHashSet();
   private static final boolean fPmCoQAdUe = !"false".equals(System.getProperty("sgvulkanite.partialwalks"));
   private static final int fDPwHlawTo = Integer.getInteger("sgvulkanite.partlevel", 4);
   private static final long fVabeiBIKP = Long.getLong("sgvulkanite.partialgap", 16L);
   private static final double fwgkLQbzXI = Double.parseDouble(System.getProperty("sgvulkanite.partialgapcosts", "12"));
   private final Long2ObjectOpenHashMap<CQcLIIrVsI.NNcSQMDOdS> fKtRrvbysc = new Long2ObjectOpenHashMap();
   private final LongOpenHashSet fKvIeePNtw = new LongOpenHashSet();
   private CQcLIIrVsI.@Nullable NNcSQMDOdS walkingPart;
   private boolean fDSIygTwkS;
   private boolean fManlzWDFe;
   private long fRoCLhhjpz;
   long fqMHlaBcHC;
   long fDbCwxNLyI;
   long fSqzrwtBHe;
   private static final double fsRDXLgBHr = 6.0;
   private static final long fpzJEynUVV = 15000L;
   private int fYEZDugKik;
   private static final boolean fSAFqxphQR = !"false".equals(System.getProperty("sgvulkanite.remakehidden"));
   private static final double fXPECDgDEB = 1.0 / Math.log(2.0);
   private final List<CQcLIIrVsI.NNsjsQTzTG> fJLOfySJkb = new ArrayList<>();
   private double fKmbkXGugb;
   private double fOCbZlZocS;
   private double fTOtdtuQSU;
   private static final boolean fjnhCkqHqf = !"false".equals(System.getProperty("sgvulkanite.quickturn"));
   private static final double fQRKqDNkxt = Math.cos(Math.toRadians(Double.parseDouble(System.getProperty("sgvulkanite.quickturndegrees", "45"))));
   long fFhkbVGaRH;
   private float fLefYHTlxA;
   private float fSCecapdxc;
   private float fAoGnYiORd;
   private final double[] fFXjsFGpgc = new double[6];
   private final double[] fFnsBWTZPS = new double[6];
   private final double[] fNdApyvJRP = new double[6];
   private float fFnwrYHrWi = -1.0F;
   private static final double fZfQgEctdJ = Double.parseDouble(System.getProperty("sgvulkanite.pickturn", "8"));
   private static final double fzXMiUAPYd = Math.cos(Math.toRadians(fZfQgEctdJ));
   private static final double fxWQUAAyrC = Math.toRadians(Double.parseDouble(System.getProperty("sgvulkanite.drawmargin", String.valueOf(fZfQgEctdJ + 3.0))));
   private static final double fpbvOxkMNc = Math.toRadians(89.0);
   private static final boolean foiFVDtMRs = Boolean.getBoolean("sgvulkanite.holecheck");
   private final LongOpenHashSet fefxXVcEXB = new LongOpenHashSet();
   private final FrustumIntersection ffLBktFxqz = new FrustumIntersection();
   private int fnSuxJIbpe;
   private int fgUzahXxKp;
   private long fYwSgbeQNR;
   private int fEpJyFjYBQ = Integer.MAX_VALUE;
   private long fsZeqjEMdm = -1L;
   private long fhMfJlLkZL;
   private static final long fGCQUduQxN = 400L;
   private static final int fBpeglUuuZ = 2048;
   private int frNEMirXVy;
   private final Long2IntOpenHashMap fFZBcarlWv = new Long2IntOpenHashMap();
   private static final int fBykbywtWF = 4;
   private static final double fSsxQiKLez = 1.0;
   private static final double faVLtuqQVZ = 0.5;
   private static final double fSMlVgzZsH = Double.parseDouble(System.getProperty("sgvulkanite.predict", "0.8"));
   private static final double fkloJyPMsr = 1.5;
   private static final int fFVKBkCjfW = 1024;
   public static volatile boolean faWxgRIEfW = Boolean.getBoolean("sgvulkanite.stuckcheck");
   public static final String[] fYMLCXRukP = new String[]{
      "hidden", "full", "partialcap", "childnone", "childqueued", "childlater", "childawaits", "childfailed", "childinflight", "childready?"
   };
   public final int[] stuck = new int[fYMLCXRukP.length];
   private final int[] fcFefnDTUg = new int[fYMLCXRukP.length];
   public volatile String fOVPGUgHHX = "";
   private String fOFvjGDGYx = "";
   private final Long2IntOpenHashMap fvpPXPNDdi = new Long2IntOpenHashMap();
   private static final double fMFHwzGRRo = 2.0;
   private static final long fovqIGbhbx = Long.getLong("sgvulkanite.zoomkeepms", 15000L);
   public static volatile long ffDljZRCxw = Long.getLong("sgvulkanite.freeleftms", 1000L);
   private static final long fKDuaeXLkC = 60000L;
   private static final double fEPpBDtTFe = Double.parseDouble(System.getProperty("sgvulkanite.zoomfrom", "1.2"));
   private static final double fXFFjTDdQC = 4.0;
   private static final boolean fGEuSeALsJ = !"false".equals(System.getProperty("sgvulkanite.zoomkeep"));
   private boolean fDBFfcsIUD;
   private static final double fVEJSThluY = 0.5;
   private static final boolean fpBFVNKOwB = !"false".equals(System.getProperty("sgvulkanite.zoomspot"));
   private boolean fxpSdkgPqP;
   private double fZWLVBaBml = 1.0;
   private volatile long fgpSKDIUNw;
   private long fhVCTSxwWE;
   private volatile long fBQZoxBsjq;
   private static final boolean fIYCrZQqrn = Boolean.getBoolean("sgvulkanite.nofeedback");
   private double fcFIADcyIs;
   private double fRvySFFhuE;
   private double foaNFQDQPS;
   private static final double fYErWbShqp = 0.0;
   private static final boolean fOhPbSKHKM = Boolean.getBoolean("sgvulkanite.oldrequests");
   private static final double fXvXnArXWt = 0.05;
   private static final int fCoWfzaTqI = 8;
   private static final int fLaJRhRbTM = 64;
   private final FrustumIntersection ftZieMZCcN = new FrustumIntersection();
   public static volatile boolean fhfmEkoUXs = !"false".equals(System.getProperty("sgvulkanite.nearfirst"));
   private boolean fGvtjVWqRX;
   int fkQYcHJWOk;
   private static final boolean ffwlEPdaqD = !Boolean.getBoolean("sgvulkanite.modelswapfade");
   private static final boolean fZPuYoozje = !"false".equals(System.getProperty("sgvulkanite.swapfade"));
   private static final boolean faQdeqqAHL = !"false".equals(System.getProperty("sgvulkanite.ghostswithtile"));
   private static final int fmaJgMguMX = 64;
   private static final long fvpNeETAGN = 50L;
   private final List<CQcLIIrVsI.NknquoIBOq> fvmyZuzpLZ = new ArrayList<>();
   private static final boolean fZzfIBDDSe = !"false".equals(System.getProperty("sgvulkanite.oneghost"));
   public long fCEBWdWpKz;
   public long fdFrRjYwAb;
   public long fsMwQUhkrN;
   private final long[] fOAVtvKtea = new long[21];
   private final long[] fvYqvhTbDg = new long[6];
   public static volatile boolean foixqshDCu;
   private final Matrix4f fkphZBPSJE = new Matrix4f();
   private final List<Object[]> fDVgimECSG = new ArrayList<>();
   private static final double fcUeSuOZmA = 2.0;
   private static final double fJAgxMCdEI = 16.0;
   private static final double fivfVzdgFY = Double.parseDouble(System.getProperty("sgvulkanite.pickmoveshare", "0.02"));
   private static final double fDBGTYYkVW = Double.parseDouble(System.getProperty("sgvulkanite.pickmovefastshare", "0.1"));
   private double fSeXBaFbju = 2.0;
   private double fFIhIftfVK = 16.0;
   private static final long fHUSbRITVR = Long.getLong("sgvulkanite.pickfastms", 100L);
   private static final boolean fzhMdfwWYK = !"false".equals(System.getProperty("sgvulkanite.aging"));
   private static final double fHxjabRmsC = Double.parseDouble(System.getProperty("sgvulkanite.agestep", "2000"));
   private static final double fSOvDjskKB = 4.0;
   private static final double fxTcBARZhT = 100.0;
   private volatile int fLRfXshGRc;
   private static final double fsYvGMSNxc = 50.0;
   private final CQcLIIrVsI.NhIrwacGZv fFNexTPcEu = new CQcLIIrVsI.NhIrwacGZv();
   private final CQcLIIrVsI.NhIrwacGZv fFVSuknXZw = new CQcLIIrVsI.NhIrwacGZv();
   private CQcLIIrVsI.NPNKnYuRzR[] fkKeUPNASr = new CQcLIIrVsI.NPNKnYuRzR[0];
   private static final long fppQBJyzJa = 1500000L;
   private static final boolean fDgbapOiEM = !"false".equals(System.getProperty("sgvulkanite.keepsame"));
   public long fiscUxiVHH;
   private static final long fiAcGzCMRf = 60000L;
   private final Long2LongOpenHashMap fLzkleymwG = new Long2LongOpenHashMap();
   int fiIhCRIlig;
   int fCvHfuoJNA;
   public long fKkchEgvUu;
   public long fdsrHfNjQy;
   int fjrtVfbUNg;
   int fEzNGTJkxM;
   final DoubleArrayList fVOaYTsaTq;
   private static final double fhNiIzJbMS = 0.75;
   private static final double fSlxbpgbOP = 0.65;
   private static final double fHablLuCIA = 0.85;
   private static final double fhjhiOsXEp = 0.75;
   private static final long fFqyQPdsLL = 1000L;
   private final List<CQcLIIrVsI.NNsjsQTzTG> fRnppxTDfZ;
   private static final long feilZpWMgE = Long.getLong("sgvulkanite.evictmicros", 500L) * 1000L;
   private final ArrayDeque<CQcLIIrVsI.NNsjsQTzTG> fGyFbfyoxL;
   private long fufWAVxzFJ;
   private int fNiRaDhTuX;
   private static final int fGChcbgpbj = 256;
   private final long[] fIlvBeLpYE;
   private final int[] fhZFiFJBRr;
   private static final long fMyBEHNqiG = Long.getLong("sgvulkanite.dropnanos", 300000L);
   private final ArrayDeque<CQcLIIrVsI.NNsjsQTzTG> fDXacuwzJG;
   public long fclfUJfzOC;
   private static final AtomicLongArray fmfrvlPfwG = new AtomicLongArray(126);
   private static final AtomicLongArray faEuETawsr = new AtomicLongArray(126);
   public static StringBuilder frjjNRHnnm;
   public static double fgwZLFzDDJ = Double.parseDouble(System.getProperty("sgvulkanite.shortnear", "3000"));
   private String foUSsyJyYv;
   private long fohEKYittc;
   public static volatile int fcETjCacPb = Integer.MIN_VALUE;
   public static final AtomicLongArray fnRvPrHnfs = new AtomicLongArray(126);
   public static volatile int fDALIbqYcj;
   private StringBuilder fwPGzWOcrS;
   private volatile String fxelstGjfK;
   private boolean fAGzZAwQvI;

   private static long mZhPqxRdES(int var0) {
      return var0 < 4 ? 0L : Math.min(8000L, 1000L << var0 - 4);
   }

   private static long mNyyiOhCde(int var0) {
      return Math.max(250L, Math.min(1000L, mZhPqxRdES(var0)));
   }

   public boolean mckTSTUxEa() {
      return this.fDrRPIzbkV.get() > 0 || System.currentTimeMillis() - this.fMFDVgKyjL < 1000L;
   }

   static long mYEcEevekS(CNBtxeUJKp.NGTdjjJhPb var0) {
      long var1 = -7046029254386353131L;
      var1 = mLBqKYrWiK(var1, var0.opaque());
      var1 = mLBqKYrWiK(var1, var0.faceCounts());
      var1 = mLBqKYrWiK(var1, var0.translucent());
      var1 = mLBqKYrWiK(var1, var0.models());
      var1 = mLBqKYrWiK(var1, var0.light());
      byte[] var3 = var0.biomes();
      var1 = var1 * -4658895280553007687L + Arrays.hashCode(var3) + var3.length;
      var1 = var1 * -4658895280553007687L + var0.translucentUnder();
      var1 = var1 * -4658895280553007687L + var0.minY();
      var1 = var1 * -4658895280553007687L + var0.maxY();
      var1 = var1 * -4658895280553007687L + var0.groundMin();
      var1 = var1 * -4658895280553007687L + var0.packY();
      return var1 == 0L ? 1L : var1;
   }

   private static long mLBqKYrWiK(long var0, int[] var2) {
      var0 = (var0 ^ var2.length) * -7723592293110705685L;

      for (int var6 : var2) {
         var0 = (var0 ^ var6 & 4294967295L) * 1099511628211L;
         var0 ^= var0 >>> 29;
      }

      return var0;
   }

   public static boolean mVWEKnZrKV() {
      return fCSVBdezNs.get()[0];
   }

   public static void mFLdYwcTRD(boolean var0) {
      boolean[] var1 = fCSVBdezNs.get();
      var1[1] = true;
      var1[2] |= var0;
   }

   private void miNpqBdHGb(double var1, double var3, double var5) {
      if (Double.isNaN(this.fiSixMpMRa)) {
         this.fjRQhOSFwy = var1;
         this.fxDJibSaba = var3;
         this.fiSixMpMRa = var5;
         this.fPXPIygHdI = this.fnUgnXRooh;
      } else {
         long var7 = this.fnUgnXRooh - this.fPXPIygHdI;
         if (var7 >= 500L) {
            double var9 = var1 - this.fjRQhOSFwy;
            double var11 = var3 - this.fxDJibSaba;
            double var13 = var5 - this.fiSixMpMRa;
            this.fJXRQyIOiL = Math.sqrt(var9 * var9 + var11 * var11 + var13 * var13) * 1000.0 / var7;
            this.fjRQhOSFwy = var1;
            this.fxDJibSaba = var3;
            this.fiSixMpMRa = var5;
            this.fPXPIygHdI = this.fnUgnXRooh;
         }
      }
   }

   private double myjhUazWVX(CQcLIIrVsI.NNsjsQTzTG var1) {
      if (this.mOgQRdLQlY()) {
         return 0.5;
      } else {
         return var1.seenOnScreen && this.fJXRQyIOiL < fmDXRzdPCf ? fYbRxXtpzY : 20.0;
      }
   }

   private int mDUqIUNBTT() {
      boolean var1 = this.fnUgnXRooh - this.fUBPhwnBYS >= 1000L;
      return Math.max(1, var1 ? this.threads - 1 : this.threads / 2);
   }

   private boolean mrAtAxtKKn(long var1) {
      for (long var4 : this.fRTMzzzeVJ) {
         if (CuwVFBfMMU.miQpAOWzgo(var4) == CuwVFBfMMU.miQpAOWzgo(var1)
            && Math.abs(CuwVFBfMMU.x(var4) - CuwVFBfMMU.x(var1)) <= fEKMxibpEY
            && Math.abs(CuwVFBfMMU.z(var4) - CuwVFBfMMU.z(var1)) <= fEKMxibpEY) {
            return true;
         }
      }

      return false;
   }

   public void mUNpzNjRKI(CQcLIIrVsI.NleSJMWrew var1) {
      if (!this.muqUNIHJWI(() -> this.mUNpzNjRKI(var1))) {
         this.fnhIbtYlZZ = var1;
      }
   }

   public void mYzvrIKckd(CQcLIIrVsI.NleSJMWrew var1) {
      if (!this.muqUNIHJWI(() -> this.mYzvrIKckd(var1))) {
         this.fBqiuHdoTC = var1;
      }
   }

   private boolean mMeCjmIdRs(CQcLIIrVsI.NNsjsQTzTG var1) {
      int var2 = CuwVFBfMMU.miQpAOWzgo(var1.key);
      int var3 = CuwVFBfMMU.widthBlocks(var2);
      int var4 = (int)Math.floor(CuwVFBfMMU.mawNzrERSG(var1.key)) >> 4;
      int var5 = (int)Math.floor(CuwVFBfMMU.mOVzPgZQHi(var1.key)) >> 4;
      return this.fBqiuHdoTC.covers(var4, var5, var4 + Math.max(1, var3 >> 4) - 1, var5 + Math.max(1, var3 >> 4) - 1);
   }

   private boolean mHNgpjcGXg(double var1, double var3, int var5) {
      if (!fcIqBBuDbU) {
         return false;
      }

      double var6 = Math.max(Math.abs(var1 - this.fQuqlJHTjK), Math.abs(var1 + var5 - this.fQuqlJHTjK));
      double var8 = Math.max(Math.abs(var3 - this.ftqUAeHlcU), Math.abs(var3 + var5 - this.ftqUAeHlcU));
      if (var6 * var6 + var8 * var8 >= this.flnUhvhlPE * this.flnUhvhlPE) {
         return false;
      }

      int var10 = (int)Math.floor(var1) >> 4;
      int var11 = (int)Math.floor(var3) >> 4;
      return this.fnhIbtYlZZ.covers(var10, var11, (int)Math.floor(var1) + var5 - 1 >> 4, (int)Math.floor(var3) + var5 - 1 >> 4);
   }

   public void maHkDosdHk(List<CYNTrjNFiB.NmvyZVNFcK> var1) {
      if (!this.muqUNIHJWI(() -> this.maHkDosdHk(var1))) {
         this.fomQiofavl = var1;
      }
   }

   public String msNSczDHQK() {
      return String.format(
         Locale.ROOT, "upload %.2f, select %.2f, horizon %.2f, requests %.2f ms", this.frxDcUVLLO, this.fSYdohWrRK, this.fetiuGDkeg, this.fTTKRyusxI
      );
   }

   public void myuRyhKKDj(Runnable var1) {
      this.beforeWalk = var1;
   }

   private boolean mDwyrvbPDu() {
      return this.walkJob != null;
   }

   private boolean muqUNIHJWI(Runnable var1) {
      if (this.walkJob == null) {
         return false;
      }

      this.fexVZRORER.add(var1);
      return true;
   }

   private void mkMWaOEwpH() {
      if (this.walkJob != null) {
         this.mAaaFGOHTV();
      }
   }

   private void mAaaFGOHTV() {
      Future var1 = this.walkJob;
      if (var1 != null) {
         try {
            var1.get();
         } catch (InterruptedException var5) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("interrupted waiting for the tile walk", var5);
         } catch (ExecutionException var6) {
            this.walkJob = null;
            this.walkFinish = null;
            throw var6.getCause() instanceof RuntimeException var3 ? var3 : new IllegalStateException("tile walk failed", var6.getCause());
         }

         this.walkJob = null;
         Runnable var2 = this.walkFinish;
         this.walkFinish = null;
         if (var2 != null) {
            var2.run();
         }

         while (!this.fexVZRORER.isEmpty()) {
            this.fexVZRORER.poll().run();
         }
      }
   }

   private void mFFugFxafJ(Runnable var1, Runnable var2) {
      if (!fQfyuuOktW) {
         var1.run();
         var2.run();
      } else {
         this.walkFinish = var2;
         this.walkJob = faZgBsCXTk.submit(() -> {
            long var2x = System.nanoTime();
            var1.run();
            this.fmDvIOhAna = this.fmDvIOhAna + (System.nanoTime() - var2x);
         });
      }
   }

   private void mrWbpiqgHh() {
      if (this.fFTIaBNMfj != this.fyIYaRwzam || this.fJkQmcQIQy.isEmpty()) {
         this.fJkQmcQIQy.clear();
         this.fJkQmcQIQy.addAll(this.fXuJkLDQzJ);
         this.fPlUEVJQTx.clear();
         this.fPlUEVJQTx.addAll(this.frMXFvCLpF);
         this.fOYNFCDzim.clear();
         this.fOYNFCDzim.addAll(this.fyQKqLStFF);
         this.fyzLnqWSYz.clear();
         this.fyzLnqWSYz.addAll(this.fnFsXwIOGu);
         this.fyIYaRwzam = this.fFTIaBNMfj;
      }
   }

   private List<List<CvRHpTQXHG.NbQyEZYGHw>> mVpIuAkxdo() {
      return List.of(this.fJkQmcQIQy, this.fyzLnqWSYz, this.fOYNFCDzim, this.fPlUEVJQTx);
   }

   public CQcLIIrVsI(
      ExecutorService var1,
      int var2,
      LongFunction<CNBtxeUJKp.NGTdjjJhPb> var3,
      LongConsumer var4,
      LongPredicate var5,
      CQcLIIrVsI.NUKkAQVWVr var6,
      CvRHpTQXHG var7,
      int var8,
      int var9
   ) {
      this.fLzkleymwG.defaultReturnValue(Long.MIN_VALUE);
      this.fVOaYTsaTq = new DoubleArrayList();
      this.fRnppxTDfZ = new ArrayList<>();
      this.fGyFbfyoxL = new ArrayDeque<>();
      this.fIlvBeLpYE = new long[256];
      this.fhZFiFJBRr = new int[256];
      this.fDXacuwzJG = new ArrayDeque<>();
      this.foUSsyJyYv = "";
      this.fwPGzWOcrS = new StringBuilder();
      this.fxelstGjfK = "";
      this.fkClbCkRhJ = var1;
      this.fbPRpXGjfu = var4;
      this.fFNexTPcEu.ready = var5;
      this.fFVSuknXZw.ready = var5;
      this.fbiHwgyBzr = var6;
      this.ffOlhyxVOs = var2 * 3;
      this.threads = Math.max(1, var2);
      this.fhNNUMpeCa = var3;
      this.fxuOvABloV = var7;
      this.fdRCRBHbdf = var8;
      this.ffScByjeBC = var9;
   }

   private long mzSpACGpxn() {
      long var1 = this.fXuJkLDQzJ.size() * 31L + this.fnFsXwIOGu.size() * 961L + this.fyQKqLStFF.size() + this.frMXFvCLpF.size() * 29791L;

      for (List var4 : List.of(this.fXuJkLDQzJ, this.fnFsXwIOGu, this.fyQKqLStFF, this.frMXFvCLpF)) {
         for (CvRHpTQXHG.NbQyEZYGHw var6 : var4) {
            long var7 = (long)var6.hashCode() << 32 ^ var6.offset() * -7046029254386353131L ^ (long)var6.count() << 17 ^ var6.arena();
            var1 = (var1 ^ var7) * -4658895280553007687L;
            var1 ^= var1 >>> 31;
         }

         var1 = var1 * -7723592293110705685L + 1L;
      }

      return var1;
   }

   public List<CvRHpTQXHG.NbQyEZYGHw> mYQHJchdMt() {
      return this.fJkQmcQIQy;
   }

   private boolean meZonIkuFM(double var1, double var3, double var5) {
      float var7 = CvRHpTQXHG.modelFarPixels;
      float var8 = CvRHpTQXHG.blockPixelsAtOne;
      if (!(var7 <= 0.0F) && !(var8 <= 0.0F) && CvRHpTQXHG.drawGeometry) {
         double var9 = Math.max(0.0, Math.max(var1 - this.fQuqlJHTjK, this.fQuqlJHTjK - (var1 + var5)));
         double var11 = Math.max(0.0, Math.max(var3 - this.ftqUAeHlcU, this.ftqUAeHlcU - (var3 + var5)));
         return var8 * 1.25 >= var7 * Math.sqrt(var9 * var9 + var11 * var11);
      } else {
         return true;
      }
   }

   private void mtGGREIyBp(CQcLIIrVsI.NNsjsQTzTG var1, double var2, double var4, double var6) {
      int[] var8 = var1.modelBins;
      SGVulkaniteConfig var9 = SGVulkanite.config();
      if (var8 != null && fxuQVPZFHN && (var9 == null || var9.curvature == 0)) {
         byte var10 = 4;
         int var11 = -1;
         int var12 = -1;

         for (int var13 = 0; var13 < 8; var13++) {
            if (var8[var13 + 1] != var8[var13]) {
               boolean var14 = switch (var13) {
                  case 0 -> this.fRQAQOBgln >= var1.modelMaxY + 2;
                  case 1 -> this.fRQAQOBgln <= var1.modelMinY - 2;
                  case 2 -> this.ftqUAeHlcU >= var4 + var6 + 2.0;
                  case 3 -> this.ftqUAeHlcU <= var4 - 2.0;
                  case 4 -> this.fQuqlJHTjK >= var2 + var6 + 2.0;
                  case 5 -> this.fQuqlJHTjK <= var2 - 2.0;
                  default -> false;
               };
               if (!var14) {
                  if (var11 >= 0 && var12 == var8[var13]) {
                     var12 = var8[var13 + 1];
                  } else {
                     if (var11 >= 0) {
                        this.frMXFvCLpF.add(var1.models.part(var11 * var10, (var12 - var11) * var10));
                     }

                     var11 = var8[var13];
                     var12 = var8[var13 + 1];
                  }
               }
            }
         }

         if (var11 >= 0) {
            this.frMXFvCLpF.add(var11 == 0 && var12 * var10 == var1.models.count() ? var1.models : var1.models.part(var11 * var10, (var12 - var11) * var10));
         }
      } else {
         this.frMXFvCLpF.add(var1.models);
      }
   }

   public List<CvRHpTQXHG.NbQyEZYGHw> mjhDzdQmzl() {
      return this.fPlUEVJQTx;
   }

   public List<CvRHpTQXHG.NbQyEZYGHw> mJxHNmgfku() {
      return this.fyzLnqWSYz;
   }

   public List<CvRHpTQXHG.NbQyEZYGHw> mqdgHeWNiz() {
      return this.fOYNFCDzim;
   }

   private double mbCfNiWHji(int var1, double var2, double var4, int var6, double var7, double var9, double var11, boolean var13) {
      double var14 = (1 << var1) * this.mBPavIRsIW(var13) / Math.max(var11, 1.0);
      if (var13 && this.fAWCqscOWA > 0) {
         Matrix4f var16 = this.fkphZBPSJE;
         double var17 = Double.MAX_VALUE;
         double var19 = Double.MAX_VALUE;
         double var21 = -Double.MAX_VALUE;
         double var23 = -Double.MAX_VALUE;
         double[] var25 = this.fFXjsFGpgc;
         var25[0] = var2 - this.fQuqlJHTjK;
         var25[1] = var7 - this.fRQAQOBgln;
         var25[2] = var4 - this.ftqUAeHlcU;
         var25[3] = var2 + var6 - this.fQuqlJHTjK;
         var25[4] = var9 - this.fRQAQOBgln;
         var25[5] = var4 + var6 - this.ftqUAeHlcU;
         if (this.fLefYHTlxA != 0.0F) {
            this.mVXpRbbwiC(var25);
         }

         for (int var26 = 0; var26 < 8; var26++) {
            double var27 = (var26 & 1) == 0 ? var25[0] : var25[3];
            double var29 = (var26 & 2) == 0 ? var25[1] : var25[4];
            double var31 = (var26 & 4) == 0 ? var25[2] : var25[5];
            double var33 = var16.m03() * var27 + var16.m13() * var29 + var16.m23() * var31 + var16.m33();
            if (var33 < 1.0) {
               return fiJIRvQRrB && this.fLefYHTlxA == 0.0F
                  ? Math.min(var14, this.miilTlfEiF(var1, var2, var4, var6, var7, var9, this.mBPavIRsIW(true)))
                  : var14;
            }

            double var35 = (var16.m00() * var27 + var16.m10() * var29 + var16.m20() * var31 + var16.m30()) / var33;
            double var37 = (var16.m01() * var27 + var16.m11() * var29 + var16.m21() * var31 + var16.m31()) / var33;
            var17 = Math.min(var17, var35);
            var21 = Math.max(var21, var35);
            var19 = Math.min(var19, var37);
            var23 = Math.max(var23, var37);
         }

         if (fiJIRvQRrB) {
            var17 = Math.max(var17, -1.0);
            var21 = Math.min(var21, 1.0);
            var19 = Math.max(var19, -1.0);
            var23 = Math.min(var23, 1.0);
         }

         double var39 = Math.max(0.0, var21 - var17) * 0.5 * this.fAWCqscOWA;
         double var28 = Math.max(0.0, var23 - var19) * 0.5 * this.ffZwtbeDQN;
         double var30 = Math.min(var14, Math.sqrt(var39 * var28) / 32.0);
         return fiJIRvQRrB && this.fLefYHTlxA == 0.0F ? Math.min(var30, this.miilTlfEiF(var1, var2, var4, var6, var7, var9, this.mBPavIRsIW(true))) : var30;
      } else {
         return fiJIRvQRrB && this.fLefYHTlxA == 0.0F ? Math.min(var14, this.miilTlfEiF(var1, var2, var4, var6, var7, var9, this.mBPavIRsIW(var13))) : var14;
      }
   }

   private void msVrirybxT(CQcLIIrVsI.NNsjsQTzTG var1, long var2) {
      int var4 = CuwVFBfMMU.miQpAOWzgo(var2);
      if (var4 != 0 && var1.ready()) {
         int var5 = CuwVFBfMMU.widthBlocks(var4);
         double var6 = CuwVFBfMMU.mawNzrERSG(var2);
         double var8 = CuwVFBfMMU.mOVzPgZQHi(var2);
         double var10 = Math.max(0.0, Math.max(var6 - this.fQuqlJHTjK, this.fQuqlJHTjK - (var6 + var5)));
         double var12 = Math.max(0.0, Math.max(var8 - this.ftqUAeHlcU, this.ftqUAeHlcU - (var8 + var5)));
         double var14 = Math.max(0.0, Math.max(var1.minY - this.fRQAQOBgln, this.fRQAQOBgln - var1.maxY));
         double var16 = Math.sqrt(var10 * var10 + var14 * var14 + var12 * var12);
         if (!(this.mbCfNiWHji(var4, var6, var8, var5, var1.minY, var1.maxY, var16, false) <= this.fMKjNcavat * 0.8)) {
            for (int var18 = 0; var18 < 4; var18++) {
               CQcLIIrVsI.NNsjsQTzTG var19 = var1.children[var18];
               if (var19 != null && !var19.evicted && var19.ready()) {
                  var19.lastUsed = this.fnUgnXRooh;
                  this.msVrirybxT(var19, CuwVFBfMMU.mVhXGKFCvb(var2, var18));
               }
            }
         }
      }
   }

   private double miilTlfEiF(int var1, double var2, double var4, int var6, double var7, double var9, double var11) {
      double var13 = var2 - this.fQuqlJHTjK;
      double var15 = var2 + var6 - this.fQuqlJHTjK;
      double var17 = var4 - this.ftqUAeHlcU;
      double var19 = var4 + var6 - this.ftqUAeHlcU;
      double var21 = Math.max(0.0, Math.max(var13, -var15));
      double var23 = Math.max(0.0, Math.max(var17, -var19));
      double var25 = Math.sqrt(var21 * var21 + var23 * var23);
      if (var25 < var6 * 0.5) {
         return Double.MAX_VALUE;
      }

      double var27 = Math.max(Math.abs(var13), Math.abs(var15));
      double var29 = Math.max(Math.abs(var17), Math.abs(var19));
      double var31 = Math.sqrt(var27 * var27 + var29 * var29);
      double var33 = var9 - this.fRQAQOBgln;
      double var35 = var7 - this.fRQAQOBgln;
      double var37 = Math.atan2(var33, var33 > 0.0 ? var25 : var31);
      double var39 = Math.atan2(var35, var35 < 0.0 ? var25 : var31);
      double var41 = (var13 + var15) * 0.5;
      double var43 = (var17 + var19) * 0.5;
      double var45 = Math.sqrt(var41 * var41 + var43 * var43);
      double var47 = 0.0;
      double var49 = 0.0;

      for (int var51 = 0; var51 < 4; var51++) {
         double var52 = (var51 & 1) == 0 ? var13 : var15;
         double var54 = (var51 & 2) == 0 ? var17 : var19;
         double var56 = Math.atan2(var41 * var54 - var43 * var52, var41 * var52 + var43 * var54);
         var47 = Math.min(var47, var56);
         var49 = Math.max(var49, var56);
      }

      double var58 = (var37 - var39) * var11;
      double var53 = Math.min(Math.PI, var49 - var47) * var11;
      return Math.sqrt(Math.max(var53, 0.0) * Math.max(var58, 0.0)) / 32.0;
   }

   private double mCgltfhqMP(boolean var1) {
      return !fXTGaiTMgq && var1 && this.fZqRnIvEBw > this.fUtLnuokDt ? this.fUtLnuokDt / this.fZqRnIvEBw : 1.0;
   }

   private double mBPavIRsIW(boolean var1) {
      return var1 ? this.fZqRnIvEBw : Math.min(this.fZqRnIvEBw, this.fUtLnuokDt);
   }

   public void mEkmNUxOpT(double var1, double var3) {
      if (!this.muqUNIHJWI(() -> this.mEkmNUxOpT(var1, var3))) {
         this.fPQoEoIpKp = var1;
         this.fZceeUTrjN = var3;
      }
   }

   public void mpfXRSCuOn(double var1, double var3, double var5, double var7) {
      if (!this.muqUNIHJWI(() -> this.mpfXRSCuOn(var1, var3, var5, var7))) {
         this.fNonpUepYj = var1;
         this.fWHyWqiitx = var3;
         this.fFOBOBsVWo = var5;
         this.fEzUaMRJsa = var7;
      }
   }

   public void mVgiKpNiTO(double var1, double var3, double var5, double var7) {
      if (!this.muqUNIHJWI(() -> this.mVgiKpNiTO(var1, var3, var5, var7))) {
         this.fFmkyjpKYr = var1;
         this.frUnpAuTxx = var3;
         this.fWpDFJNqwq = var5;
         this.fYgedEOgwm = var7;
      }
   }

   private boolean mNfWhrMSrQ(int var1, double var2, double var4, int var6) {
      return var1 > 0 && (var2 < this.fFmkyjpKYr || var4 < this.frUnpAuTxx || var2 + var6 > this.fWpDFJNqwq || var4 + var6 > this.fYgedEOgwm);
   }

   public void mVjWkgIBpV(
      double var1,
      double var3,
      double var5,
      Matrix4f var7,
      double var8,
      double var10,
      double var12,
      double var14,
      float var16,
      long var17,
      int var19,
      int var20
   ) {
      if (this.walkJob != null) {
         if (!this.walkJob.isDone()) {
            this.fLIFTTBbfN++;
            this.fDvCeEIOGg = 0L;
            this.fqKdnzihrM = 0L;
            this.fzXANFMRmp = 0L;
            this.fFkFSXPMua = 0L;
            this.fzsKzKUOer = false;
            return;
         }

         long var21 = System.nanoTime();
         this.mAaaFGOHTV();
         this.fcnllItfYE = System.nanoTime() - var21;
      } else {
         this.fcnllItfYE = 0L;
      }

      if (this.beforeWalk != null) {
         this.beforeWalk.run();
      }

      this.fAWCqscOWA = var19;
      this.ffZwtbeDQN = var20;
      this.fUtLnuokDt = var10;
      this.fuedGJcgIf++;
      this.fnUgnXRooh = System.currentTimeMillis();
      this.friCFcoMZs = this.fxuOvABloV.gpuOcclusion() && !fIYCrZQqrn;
      if (this.fhQXqqimIA || this.fnUgnXRooh - this.fEaihuSGnn > 250L) {
         this.fEaihuSGnn = this.fnUgnXRooh;
         long var55 = System.nanoTime();
         this.mUeUKpnsSp();
         long var23 = System.nanoTime() - var55;
         if (var23 > 2000000L && CgSeqsqFPP.on) {
            SGVulkanite.LOGGER
               .info(String.format(Locale.ROOT, "[perf] evict %.1f ms over %d tiles, %d to drop", var23 / 1000000.0, this.tiles.size(), this.fDXacuwzJG.size()));
         }
      }

      this.mFTnxMvuUf();
      this.fQuqlJHTjK = var1;
      this.fRQAQOBgln = var3;
      this.miNpqBdHGb(var1, var3, var5);
      this.fLefYHTlxA = CyirrmtdLu.mDETAOOocU();
      this.fSCecapdxc = CyirrmtdLu.mhNfTqseDV();
      this.fAoGnYiORd = CyirrmtdLu.mjHpczyPia(var3);
      this.fFnwrYHrWi = -1.0F;
      this.ftqUAeHlcU = var5;
      this.fZqRnIvEBw = var8;
      boolean var56 = var8 > var10 * fEPpBDtTFe;
      if (var56 != this.fxpSdkgPqP || var56 && Math.abs(var8 / this.fZWLVBaBml - 1.0) > 0.2) {
         this.fxpSdkgPqP = var56;
         this.fZWLVBaBml = var8;
         this.fgpSKDIUNw = this.fnUgnXRooh;
         if (!fOhPbSKHKM) {
            FrameGate.viewChanged();
         }
      }

      this.radius = var12;
      this.flnUhvhlPE = var14;
      this.fSeXBaFbju = Math.max(2.0, var14 * fivfVzdgFY);
      this.fFIhIftfVK = Math.max(16.0, var14 * fDBGTYYkVW);
      this.fMKjNcavat = var16;
      this.fkphZBPSJE.set(var7);
      this.fXaQuFvHMo.set(this.fxMOxzzsvf.scaling(0.8F, 0.8F, 1.0F).mul(var7), false);
      double var22 = 1.0 / Math.sqrt(var7.m00() * var7.m00() + var7.m10() * var7.m10() + var7.m20() * var7.m20());
      double var24 = 1.0 / Math.sqrt(var7.m01() * var7.m01() + var7.m11() * var7.m11() + var7.m21() * var7.m21());
      float var26 = (float)(var22 / Math.tan(Math.min(Math.atan(var22) + fxWQUAAyrC, fpbvOxkMNc)));
      float var27 = (float)(var24 / Math.tan(Math.min(Math.atan(var24) + fxWQUAAyrC, fpbvOxkMNc)));
      this.fDptUMaIIS.set(this.fnyxvPugCG.scaling(var26, var27, 1.0F).mul(var7), false);
      double var28 = var7.m03();
      double var30 = var7.m13();
      double var32 = var7.m23();
      double var34 = Math.sqrt(var28 * var28 + var30 * var30 + var32 * var32);
      var28 /= var34;
      var30 /= var34;
      var32 /= var34;
      if (!fOhPbSKHKM && var28 * this.fcFIADcyIs + var30 * this.fRvySFFhuE + var32 * this.foaNFQDQPS < 0.0) {
         this.fcFIADcyIs = var28;
         this.fRvySFFhuE = var30;
         this.foaNFQDQPS = var32;
         FrameGate.viewChanged();
      }

      long var36 = System.nanoTime();
      int var38 = this.fmZBuryrcv;
      this.mPFXGETyyN(var17);
      this.mvFYueGZVI();
      this.mwrjrJNvFT();
      long var39 = System.nanoTime();
      if (this.friCFcoMZs) {
         int var41 = ++this.fLmbCmAoxl;
         this.fxuOvABloV.takeTileResults((var1x, var2) -> {
            if (var1x instanceof CQcLIIrVsI.NNsjsQTzTG var3x) {
               if (!var3x.split) {
                  var3x.testedRound = var41;
                  if (var2) {
                     var3x.visibleRound = var41;
                  }
               }
            }
         });
      }

      boolean var60 = this.fmZBuryrcv != var38;
      this.fOfjtrDlKX |= var60;
      long var42 = Math.clamp((long)(this.fBlIQVztGb * 20.0), fLMILJKKBm, 150L);
      if (!this.fUraHEOJKD.isEmpty() && this.mZGqgyfLEr()) {
         this.fvkItkqcUn = true;
      }

      boolean var44 = this.fvkItkqcUn || this.fOKgdgXDVi && this.fnUgnXRooh - this.fadPDfnECN >= var42;
      boolean var45 = (this.fOfjtrDlKX || this.fLVIXbBiJP > 0) && this.fnUgnXRooh - this.fadPDfnECN >= var42;
      boolean var46 = this.ftNqGIxTnK
         && (!var45 || fPmCoQAdUe)
         && !var44
         && this.fnUgnXRooh - this.fadPDfnECN < 200L
         && this.mntyczijTp(var1, var3, var5, this.fFIhIftfVK)
         && (this.mntyczijTp(var1, var3, var5, this.fSeXBaFbju) || this.fnUgnXRooh - this.fadPDfnECN < fHUSbRITVR)
         && this.mxObdsvgQU(var8)
         && this.mISzyzhTlf(var12, var14, var16);
      boolean var47 = var46 && var28 * this.fKmbkXGugb + var30 * this.fOCbZlZocS + var32 * this.fTOtdtuQSU > fzXMiUAPYd;
      if (!var47 && var46 && fjnhCkqHqf && var28 * this.fVmyZSRHHT + var30 * this.ftNBkQmCGT + var32 * this.fVBnJBvGVw > fQRKqDNkxt) {
         this.fFhkbVGaRH++;
         this.fKmbkXGugb = var28;
         this.fOCbZlZocS = var30;
         this.fTOtdtuQSU = var32;
         if (this.fGvtjVWqRX) {
            this.mkSNMQtZDR();
         } else {
            this.mNPldnuAAz();
         }

         this.fDvCeEIOGg = var39 - var36;
         this.fqKdnzihrM = 0L;
         this.fzXANFMRmp = System.nanoTime() - var39 + this.fcnllItfYE;
         this.fFkFSXPMua = 0L;
         this.fzsKzKUOer = false;
         this.frxDcUVLLO = this.frxDcUVLLO * 0.95 + (var39 - var36) / 1000000.0 * 0.05;
         this.mNEFIgqMwG(var7);
      } else {
         long var48 = Math.clamp((long)(this.fBlIQVztGb * fwgkLQbzXI), fVabeiBIKP, 100L);
         boolean var50 = fPmCoQAdUe && var47 && (this.fOfjtrDlKX || this.fLVIXbBiJP > 0) && this.fnUgnXRooh - this.fRoCLhhjpz >= var48;
         if (var50) {
            var47 = false;
         }

         if (!var47 && !var50) {
            int var51 = !this.ftNqGIxTnK
               ? 0
               : (
                  var44
                     ? 1
                     : (
                        this.mntyczijTp(var1, var3, var5, this.fFIhIftfVK)
                              && (this.mntyczijTp(var1, var3, var5, this.fSeXBaFbju) || this.fnUgnXRooh - this.fadPDfnECN < fHUSbRITVR)
                           ? (
                              var28 * this.fVmyZSRHHT + var30 * this.ftNBkQmCGT + var32 * this.fVBnJBvGVw <= fzXMiUAPYd
                                 ? 4
                                 : (
                                    !this.mxObdsvgQU(var8)
                                       ? 6
                                       : (
                                          !this.mISzyzhTlf(var12, var14, var16)
                                             ? 7
                                             : (
                                                (this.fOfjtrDlKX || this.fLVIXbBiJP > 0)
                                                      && this.fnUgnXRooh - this.fadPDfnECN >= var42
                                                      && this.fnUgnXRooh - this.fadPDfnECN < 200L
                                                   ? 2
                                                   : 5
                                             )
                                       )
                                 )
                           )
                           : 3
                     )
               );
            this.fIGCuiLSAk[var51]++;
         }

         this.fDvCeEIOGg = var39 - var36;
         this.fqKdnzihrM = 0L;
         this.fzXANFMRmp = 0L;
         this.fFkFSXPMua = 0L;
         this.fzsKzKUOer = !var47;
         if (var47) {
            if (this.fGvtjVWqRX) {
               this.mkSNMQtZDR();
            }

            this.fzXANFMRmp = this.fcnllItfYE;
            this.fxuOvABloV.checkDraws(this.mVpIuAkxdo());
            this.frxDcUVLLO = this.frxDcUVLLO * 0.95 + (var39 - var36) / 1000000.0 * 0.05;
            this.fSYdohWrRK *= 0.95;
            this.fetiuGDkeg *= 0.95;
            this.fTTKRyusxI *= 0.95;
            this.mNEFIgqMwG(var7);
         } else {
            this.fDSIygTwkS = var50;
            this.fGvtjVWqRX = false;
            this.fRoCLhhjpz = this.fnUgnXRooh;
            if (var50) {
               this.fqMHlaBcHC++;
            } else {
               this.fKtRrvbysc.clear();
            }

            this.ftNqGIxTnK = true;
            this.fOKgdgXDVi = false;
            this.fOfjtrDlKX = false;
            if (!var50) {
               this.fvkItkqcUn = false;
               this.fUraHEOJKD.clear();
               this.fadPDfnECN = this.fnUgnXRooh;
               this.fZzWnOyzFs = var1;
               this.fflWoJlueL = var3;
               this.fMFGuRNlfe = var5;
               this.fVmyZSRHHT = var28;
               this.ftNBkQmCGT = var30;
               this.fVBnJBvGVw = var32;
               this.fKmbkXGugb = var28;
               this.fOCbZlZocS = var30;
               this.fTOtdtuQSU = var32;
               this.fZyPzeJJvF = var8;
               this.fuoITCkyEM = var12;
               this.ftWTvPRIzn = var14;
               this.fmVPQcsPYs = var16;
            }

            this.fJLOfySJkb.clear();
            this.fXuJkLDQzJ.clear();
            this.frMXFvCLpF.clear();
            long var61 = this.fFTIaBNMfj++;
            this.fDVgimECSG.clear();
            Arrays.fill(this.fOAVtvKtea, 0L);
            Arrays.fill(this.fvYqvhTbDg, 0L);
            this.fyQKqLStFF.clear();
            this.fnFsXwIOGu.clear();
            this.fedROoXWfm.clear();
            this.kept = null;
            this.fgbyLoOUJs = fOhPbSKHKM ? Math.max(0, this.ffOlhyxVOs - this.fWBdecmoiS.get() - this.fezEWEYRsa.get()) : Math.max(64, this.ffOlhyxVOs * 8);
            this.fwXqyXrCas = this.fIwwFZOrNz;
            this.fIwwFZOrNz = 0;
            this.fLVIXbBiJP = 0;
            boolean var53 = this.full;
            this.full = this.fxuOvABloV.nearlyFull();
            if (this.full != var53) {
               this.fKtRrvbysc.clear();
            }

            if (this.full && !var53 && this.fnUgnXRooh - this.fuxsezNgIx > 30000L) {
               this.fuxsezNgIx = this.fnUgnXRooh;
               SGVulkanite.LOGGER.info("SGVK D0130 {} {}", this.fxuOvABloV.usedBytes() >> 20, this.fxuOvABloV.budgetBytes() >> 20);
            }

            this.fBeebfuJWF.clear();
            this.fmnjyZGmTy.clear();
            this.fefxXVcEXB.clear();
            this.fvpPXPNDdi.clear();
            if (faWxgRIEfW) {
               System.arraycopy(this.fcFefnDTUg, 0, this.stuck, 0, this.stuck.length);
               Arrays.fill(this.fcFefnDTUg, 0);
               this.fOVPGUgHHX = this.fOFvjGDGYx;
               this.fOFvjGDGYx = "";
            }

            this.fFZBcarlWv.clear();
            this.frNEMirXVy++;
            if (!var50) {
               this.fLRfXshGRc++;
               this.fFNexTPcEu.fwmAzHevED = this.fLRfXshGRc;
               this.fFVSuknXZw.fwmAzHevED = this.fLRfXshGRc;
            }

            this.fhVCTSxwWE = this.fnUgnXRooh;
            if (this.fwPGzWOcrS.length() > 0) {
               if (this.fAGzZAwQvI) {
                  this.fxelstGjfK = this.fwPGzWOcrS.toString();
               }

               this.fwPGzWOcrS.setLength(0);
            }

            this.fAGzZAwQvI = !this.fDSIygTwkS;
            long[] var54 = new long[2];
            this.fDvCeEIOGg = var39 - var36;
            this.frxDcUVLLO = this.frxDcUVLLO * 0.95 + (var39 - var36) / 1000000.0 * 0.05;
            this.mFFugFxafJ(() -> {
               long var10x = System.nanoTime();
               int var12x = 20;

               while (var12x > 0 && CuwVFBfMMU.widthBlocks(var12x - 1) >= var12 * 2.0) {
                  var12x--;
               }

               int var13 = 5 + var12x;
               double var14x = 1 << var13;
               int var16x = (int)Math.floor(Math.max(var1 - var12, this.fNonpUepYj) / var14x);
               int var17x = (int)Math.floor(Math.min(var1 + var12, this.fFOBOBsVWo) / var14x);
               int var18 = (int)Math.floor(Math.max(var5 - var12, this.fWHyWqiitx) / var14x);
               int var19x = (int)Math.floor(Math.min(var5 + var12, this.fEzUaMRJsa) / var14x);
               int var20x = (var17x - var16x + 1) * (var19x - var18 + 1);
               if (fhfmEkoUXs && var20x > 1 && var20x <= 4096) {
                  long[] var29 = new long[var20x];
                  int var31 = 0;

                  for (int var23x = var16x; var23x <= var17x; var23x++) {
                     for (int var24x = var18; var24x <= var19x; var24x++) {
                        double var25 = (var23x + 0.5) * var14x - var1;
                        double var27x = (var24x + 0.5) * var14x - var5;
                        var29[var31] = (long)Math.min(var25 * var25 + var27x * var27x, 1.0995116E12F) << 22 | (long)(var23x - var16x) << 11 | var24x - var18;
                        var31++;
                     }
                  }

                  Arrays.sort(var29);

                  for (long var26x : var29) {
                     this.visit(CuwVFBfMMU.mFoFIpMatv(var12x, var16x + (int)(var26x >> 11 & 2047L), var18 + (int)(var26x & 2047L)), null, 0);
                  }
               } else {
                  for (int var21x = var16x; var21x <= var17x; var21x++) {
                     for (int var22x = var18; var22x <= var19x; var22x++) {
                        this.visit(CuwVFBfMMU.mFoFIpMatv(var12x, var21x, var22x), null, 0);
                     }
                  }
               }

               this.fKvIeePNtw.clear();
               var54[0] = System.nanoTime() - var10x;
               long var30x = System.nanoTime();
               this.mrfkVpuJTn();
               long var33 = this.mzSpACGpxn();
               if (var33 == this.fgvsGqUilQ) {
                  this.fFTIaBNMfj = var61;
               }

               this.fgvsGqUilQ = var33;
               var54[1] = System.nanoTime() - var30x;
            }, () -> {
               long var2 = System.nanoTime();
               this.fBQZoxBsjq = this.fhVCTSxwWE;
               this.fxuOvABloV.setTileMasks(this.fvpPXPNDdi, this.fFZBcarlWv);
               this.fxuOvABloV.drawListsRebuilt();
               this.mrWbpiqgHh();
               this.fxuOvABloV.checkDraws(this.mVpIuAkxdo());
               long var4 = System.nanoTime();
               this.mHZTwokiFO();
               long var6 = System.nanoTime();
               this.fqKdnzihrM = fQfyuuOktW ? 0L : var54[0];
               this.fzXANFMRmp = fQfyuuOktW ? var4 - var2 : var54[1];
               this.fBlIQVztGb = this.fBlIQVztGb * 0.8 + (var54[0] + var54[1]) / 1000000.0 * 0.2;
               this.fFkFSXPMua = var6 - var4;
               this.fSYdohWrRK = this.fSYdohWrRK * 0.95 + var54[0] / 1000000.0 * 0.05;
               this.fetiuGDkeg = this.fetiuGDkeg * 0.95 + var54[1] / 1000000.0 * 0.05;
               this.fTTKRyusxI = this.fTTKRyusxI * 0.95 + (var6 - var4) / 1000000.0 * 0.05;
               this.mNEFIgqMwG(this.fkphZBPSJE);
            });
         }
      }
   }

   public int mQnzsJhxap() {
      return this.fvpPXPNDdi.size();
   }

   public int mWqujZviTe() {
      return this.fFZBcarlWv.size();
   }

   public void mAqtDSRpvb() {
      if (!this.muqUNIHJWI(() -> this.mAqtDSRpvb())) {
         this.fvkItkqcUn = true;
      }
   }

   public void malpKvzBHl(LongCollection var1) {
      if (!this.muqUNIHJWI(() -> this.malpKvzBHl(new LongArrayList(var1)))) {
         if (this.fUraHEOJKD.size() + var1.size() > 4096) {
            this.fvkItkqcUn = true;
         } else {
            this.fUraHEOJKD.addAll(var1);
         }
      }
   }

   private boolean mZGqgyfLEr() {
      LongIterator var1 = this.fUraHEOJKD.iterator();

      while (var1.hasNext()) {
         long var2 = var1.nextLong();
         if (this.mMqSyUteZJ(ChunkPos.getX(var2) * 16.0, ChunkPos.getZ(var2) * 16.0, 16, this.fdRCRBHbdf, this.ffScByjeBC)) {
            return true;
         }
      }

      return false;
   }

   public void mBLWbDkulY() {
      if (!this.muqUNIHJWI(() -> this.mBLWbDkulY())) {
         this.fOKgdgXDVi = true;
      }
   }

   private void mVABqeyNuc(long var1) {
      if (this.walkingPart != null) {
         this.walkingPart.fVbrVzAkZp.add(var1);
      }
   }

   private void mdMsqeDxJC(long var1) {
      int var3 = CuwVFBfMMU.miQpAOWzgo(var1);
      if (var3 <= fDPwHlawTo) {
         this.fKvIeePNtw.add(CuwVFBfMMU.mOnomUtvLp(var1, fDPwHlawTo));
      } else if (var3 == fDPwHlawTo + 1) {
         for (int var4 = 0; var4 < 4; var4++) {
            this.fKvIeePNtw.add(CuwVFBfMMU.mVhXGKFCvb(var1, var4));
         }
      }
   }

   private boolean visit(long var1, CQcLIIrVsI.@Nullable NNsjsQTzTG var3, int var4) {
      if (CuwVFBfMMU.miQpAOWzgo(var1) == fDPwHlawTo && fPmCoQAdUe) {
         CQcLIIrVsI.NNcSQMDOdS var5 = (CQcLIIrVsI.NNcSQMDOdS)this.fKtRrvbysc.get(var1);
         if (this.fDSIygTwkS && var5 != null && !var5.fWmzmkYZIc && !var5.frgrviqoSy && !this.fKvIeePNtw.contains(var1)) {
            this.fDbCwxNLyI++;

            for (CQcLIIrVsI.NNsjsQTzTG var21 : var5.fElubDLdpa) {
               if (!var21.evicted || var21.opaque != null || var21.translucent != null || var21.models != null) {
                  var21.lastUsed = this.fnUgnXRooh;
                  if (var21.drawnPick == var5.fnxCFamooQ) {
                     var21.drawnPick = this.frNEMirXVy;
                  }

                  this.fJLOfySJkb.add(var21);
                  int var23 = CuwVFBfMMU.widthBlocks(CuwVFBfMMU.miQpAOWzgo(var21.key));
                  double var24 = CuwVFBfMMU.mawNzrERSG(var21.key);
                  double var25 = CuwVFBfMMU.mOVzPgZQHi(var21.key);
                  if (this.mMqSyUteZJ(var24, var25, var23, var21.minY, var21.maxY)) {
                     this.mkJbPHunXc(var21, var24, var25, var23);
                  }
               }
            }

            for (byte var19 = 0; var19 < var5.fYBEFuwRAn.length; var19 += 3) {
               this.fvpPXPNDdi.put(var5.fYBEFuwRAn[var19], (int)var5.fYBEFuwRAn[var19 + 1]);
               if (var5.fYBEFuwRAn[var19 + 2] != Long.MIN_VALUE) {
                  this.fFZBcarlWv.put(var5.fYBEFuwRAn[var19], (int)var5.fYBEFuwRAn[var19 + 2]);
               }
            }

            for (int var20 = 0; var20 < var5.fdXolpCxLi.size(); var20++) {
               CQcLIIrVsI.NNsjsQTzTG var22 = var5.fdXolpCxLi.get(var20);
               if (!var22.evicted) {
                  this.mNcVpHBQBW(var22, var5.fWzJGKpuld.getDouble(var20));
               }
            }

            this.fLVIXbBiJP = this.fLVIXbBiJP + var5.fpeMlIFlKE;
            this.fIwwFZOrNz = this.fIwwFZOrNz + var5.hidden;
            var5.fnxCFamooQ = this.frNEMirXVy;
            return var5.fvWWfUxIut;
         } else {
            this.fSqzrwtBHe++;
            if (var5 == null) {
               var5 = new CQcLIIrVsI.NNcSQMDOdS();
               this.fKtRrvbysc.put(var1, var5);
            }

            var5.fElubDLdpa.clear();
            var5.fdXolpCxLi.clear();
            var5.fWzJGKpuld.clear();
            var5.fVbrVzAkZp.clear();
            var5.fWmzmkYZIc = false;
            var5.frgrviqoSy = false;
            int var6 = this.fJLOfySJkb.size();
            int var7 = this.fLVIXbBiJP;
            int var8 = this.fIwwFZOrNz;
            this.walkingPart = var5;

            boolean var9;
            try {
               var9 = this.visitTile(var1, var3, var4);
            } finally {
               this.walkingPart = null;
            }

            var5.fElubDLdpa.addAll(this.fJLOfySJkb.subList(var6, this.fJLOfySJkb.size()));
            LongOpenHashSet var10 = new LongOpenHashSet(var5.fVbrVzAkZp);
            long[] var11 = new long[var10.size() * 3];
            int var12 = 0;
            LongIterator var13 = var10.iterator();

            while (var13.hasNext()) {
               long var14 = (Long)var13.next();
               var11[var12++] = var14;
               var11[var12++] = this.fvpPXPNDdi.get(var14);
               var11[var12++] = this.fFZBcarlWv.containsKey(var14) ? this.fFZBcarlWv.get(var14) : Long.MIN_VALUE;
            }

            var5.fYBEFuwRAn = var11;
            var5.fpeMlIFlKE = this.fLVIXbBiJP - var7;
            var5.hidden = this.fIwwFZOrNz - var8;
            var5.fvWWfUxIut = var9;
            var5.fnxCFamooQ = this.frNEMirXVy;
            this.fKvIeePNtw.remove(var1);
            return var9;
         }
      } else {
         return this.visitTile(var1, var3, var4);
      }
   }

   private boolean visitTile(long var1, CQcLIIrVsI.@Nullable NNsjsQTzTG var3, int var4) {
      this.ftKzrSIyfe++;
      int var5 = CuwVFBfMMU.miQpAOWzgo(var1);
      int var6 = CuwVFBfMMU.widthBlocks(var5);
      double var7 = CuwVFBfMMU.mawNzrERSG(var1);
      double var9 = CuwVFBfMMU.mOVzPgZQHi(var1);
      double var11 = Math.max(0.0, Math.max(var7 - this.fQuqlJHTjK, this.fQuqlJHTjK - (var7 + var6)));
      double var13 = Math.max(0.0, Math.max(var9 - this.ftqUAeHlcU, this.ftqUAeHlcU - (var9 + var6)));
      double var15 = Math.sqrt(var11 * var11 + var13 * var13);
      if (var15 > this.radius || this.mBYTXNThGA(var7, var9, var6)) {
         return true;
      }

      if (this.mHNgpjcGXg(var7, var9, var6)) {
         this.remakeHidden(this.lookup(var1, var3, var4), var15 / var6 + 6.0);
         return true;
      }

      if (this.mNfWhrMSrQ(var5, var7, var9, var6)) {
         CQcLIIrVsI.NNsjsQTzTG var46 = this.lookup(var1, var3, var4);
         boolean var47 = true;
         int var48 = this.mGvhZlqIsu(var7, var9, var6);

         for (int var49 = 0; var49 < 4; var49++) {
            int var21 = var48 ^ var49;
            var47 &= this.visit(CuwVFBfMMU.mVhXGKFCvb(var1, var21), var46, var21);
         }

         return var47;
      } else {
         CQcLIIrVsI.NNsjsQTzTG var17 = this.lookup(var1, var3, var4);
         if (var17 != null) {
            var17.lastUsed = this.fnUgnXRooh;
         }

         boolean var18 = var17 != null && var17.ready();
         boolean var19 = !var18 && var3 != null && var3.ready();
         double var20 = var18 ? var17.minY : (var19 ? var3.minY : this.fdRCRBHbdf);
         double var22 = var18 ? var17.maxY : (var19 ? var3.maxY : this.ffScByjeBC);
         double var24 = Math.max(0.0, Math.max(var20 - this.fRQAQOBgln, this.fRQAQOBgln - var22));
         double var26 = Math.sqrt(var15 * var15 + var24 * var24);
         if (!(var26 > this.fPQoEoIpKp) && !(Math.max(var15, var24) > this.fZceeUTrjN)) {
            boolean var28 = this.mMqSyUteZJ(var7, var9, var6, var20, var22);
            boolean var29 = var28
               && this.seen(
                  this.fXaQuFvHMo,
                  (float)(var7 - this.fQuqlJHTjK),
                  (float)(var20 - this.fRQAQOBgln),
                  (float)(var9 - this.ftqUAeHlcU),
                  (float)(var7 + var6 - this.fQuqlJHTjK),
                  (float)(var22 - this.fRQAQOBgln),
                  (float)(var9 + var6 - this.ftqUAeHlcU)
               );
            double var30 = this.mbCfNiWHji(var5, var7, var9, var6, var20, var22, var26, var29);
            double var32 = this.mOgQRdLQlY()
               ? this.mGYLFuFjbd(var29, var7, var9, var6, var20, var22, var30)
               : var26 / var6 * this.mCgltfhqMP(var29)
                  + (var29 ? 0.0 : 2.0)
                  + 1.0 * this.mgdNfBoxbc(var7, var9, var6, var20, var22)
                  - 0.5 * mxbJMwjPQs(var30 / this.fMKjNcavat);
            if (var17 != null) {
               if (var29 && !var17.seenOnScreen && var17.testedRound > var17.visibleRound) {
                  var17.visibleRound = var17.testedRound;
               }

               var17.seenOnScreen = var29;
            }

            double var34 = var17 != null && var17.split ? this.fMKjNcavat * 0.8 : this.fMKjNcavat;
            if (var29 && var17 != null) {
               var17.onScreenAt = this.fnUgnXRooh;
            }

            boolean var36 = var17 != null && var17.split && this.fnUgnXRooh - var17.onScreenAt < 60000L;
            if (!var29 && !var36) {
               var34 = this.fMKjNcavat * 2.0;
            }

            if (var17 != null) {
               var17.split = false;
            }

            boolean var37 = var17 != null && this.friCFcoMZs && var17.testedRound > var17.visibleRound;
            if (var37) {
               this.fIwwFZOrNz++;
            }

            boolean var38 = var17 != null && var17.ready() && var37;
            if (fHySgwphnR && var38) {
               this.msVrirybxT(var17, var1);
            }

            boolean var39 = var17 != null && var17.ready() && this.full;
            if (fcETjCacPb != Integer.MIN_VALUE && fcETjCacPb >= var7 && fcETjCacPb < var7 + var6 && fDALIbqYcj >= var9 && fDALIbqYcj < var9 + var6) {
               this.fwPGzWOcrS
                  .append(" L")
                  .append(var5)
                  .append(String.format(Locale.ROOT, " ppc %.2f thr %.2f", var30, var34))
                  .append(var29 ? " vis" : " off")
                  .append(var38 ? " HIDDEN" : "")
                  .append(var39 ? " FULL" : "")
                  .append(var17 == null ? " none" : (var17.ready() ? " ready" : " notready"))
                  .append(String.format(Locale.ROOT, " d %.0f", var26))
                  .append(" lim ")
                  .append(this.fgbyLoOUJs);

               for (int var40 = 0; var40 < 4 && var5 > 0; var40++) {
                  long var41 = CuwVFBfMMU.mVhXGKFCvb(var1, var40);
                  if (fcETjCacPb >= CuwVFBfMMU.mawNzrERSG(var41)
                     && fcETjCacPb < CuwVFBfMMU.mawNzrERSG(var41) + CuwVFBfMMU.widthBlocks(var5 - 1)
                     && fDALIbqYcj >= CuwVFBfMMU.mOVzPgZQHi(var41)
                     && fDALIbqYcj < CuwVFBfMMU.mOVzPgZQHi(var41) + CuwVFBfMMU.widthBlocks(var5 - 1)) {
                     CQcLIIrVsI.NNsjsQTzTG var43 = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(var41);
                     this.fwPGzWOcrS
                        .append(" child ")
                        .append(
                           var43 == null
                              ? "none"
                              : "state "
                                 + var43.state
                                 + (var43.awaitsData ? " awaits" : "")
                                 + (var43.failed ? " failed" : "")
                                 + (var43.laterUntil > this.fnUgnXRooh ? " later" : "")
                                 + (var43.requestedFrame == this.fuedGJcgIf ? " asked" : "")
                                 + (var43.ready() ? " ready" : "")
                        );
                  }
               }

               if (!this.fedROoXWfm.isEmpty()) {
                  StringBuilder var50 = new StringBuilder();

                  for (CQcLIIrVsI.NPNKnYuRzR var42 : this.fedROoXWfm) {
                     var50.append(
                        String.format(
                           Locale.ROOT,
                           " L%d@%.0f,%.0f p%.2f",
                           CuwVFBfMMU.miQpAOWzgo(var42.tile().key),
                           (double)CuwVFBfMMU.mawNzrERSG(var42.tile().key),
                           (double)CuwVFBfMMU.mOVzPgZQHi(var42.tile().key),
                           var42.priority()
                        )
                     );
                  }

                  this.fwPGzWOcrS.append(" heap").append(var50);
               }

               this.fwPGzWOcrS.append(';');
            }

            if (faWxgRIEfW && var17 != null && var29 && var5 > 0 && var17.ready() && this.mAJwDhdFvr(var7, var9, var6, var20, var22)) {
               this.mpJcucQEhd(var17, var1, var30 > var34, var38, var39, var7, var9, var6, var30, var34);
            }

            if (var5 > 0 && var30 > var34 && !var38) {
               boolean var51 = var29 && this.fZqRnIvEBw > this.fUtLnuokDt * 1.2 && var30 * this.fUtLnuokDt / this.fZqRnIvEBw <= var34;
               int var55 = 0;

               for (int var59 = 0; var59 < 4; var59++) {
                  if (this.covered(CuwVFBfMMU.mVhXGKFCvb(var1, var59), var17, var59)) {
                     var55 |= 1 << var59;
                  }
               }

               boolean var60 = var55 == 15;
               if (!var60 && var55 != 0 && var17 != null && var17.ready() && this.fvpPXPNDdi.size() < 1024) {
                  var17.split = true;
                  int var64 = this.mGvhZlqIsu(var7, var9, var6);

                  for (int var66 = 0; var66 < 4; var66++) {
                     int var67 = var64 ^ var66;
                     if ((var55 >> var67 & 1) != 0) {
                        this.visit(CuwVFBfMMU.mVhXGKFCvb(var1, var67), var17, var67);
                     } else if (!var39) {
                        this.mteYovzslz(CuwVFBfMMU.mVhXGKFCvb(var1, var67), 0, var20, var22);
                     }
                  }

                  this.fvpPXPNDdi.put(var1, this.fvpPXPNDdi.get(var1) | var55);
                  this.mVABqeyNuc(var1);
                  this.munQGvqZMg(var17);
                  mUieSycNyG(var17, var51);
               } else if (var60) {
                  if (var17 != null) {
                     var17.split = true;
                  }

                  int var63 = this.mGvhZlqIsu(var7, var9, var6);

                  for (int var44 = 0; var44 < 4; var44++) {
                     int var45 = var63 ^ var44;
                     this.visit(CuwVFBfMMU.mVhXGKFCvb(var1, var45), var17, var45);
                  }

                  mUieSycNyG(var17, var51);
                  if (var17 != null && var17.ready() && this.munQGvqZMg(var17)) {
                     this.fvpPXPNDdi.put(var1, this.fvpPXPNDdi.get(var1) | 15 & ~(this.fvpPXPNDdi.get(var1) >> 4));
                     this.mVABqeyNuc(var1);
                     this.mLjJbDwhEX(var17, var7, var9, var6, var28);
                  }

                  if (var17 != null && var17.dirty) {
                     this.mNcVpHBQBW(var17, var32 + 4.0);
                  }

                  return true;
               }

               if (!this.fvpPXPNDdi.containsKey(var1) && !var39) {
                  for (int var65 = 0; var65 < 4; var65++) {
                     this.mteYovzslz(CuwVFBfMMU.mVhXGKFCvb(var1, var65), 0, var20, var22);
                  }
               }
            }

            if (fHySgwphnR && !var29 && var17 != null) {
               this.msVrirybxT(var17, var1);
            }

            if (var17 == null) {
               var17 = this.mqeVklUVDd(var1);
               if (var3 != null) {
                  var3.children[var4] = var17;
               }
            }

            if (fSMlVgzZsH > 0.0 && var29 && var5 > 0 && var17.ready() && !var38 && !var39 && var30 > var34 * fSMlVgzZsH) {
               for (int var52 = 0; var52 < 4; var52++) {
                  CQcLIIrVsI.NNsjsQTzTG var56 = var17.children[var52];
                  if (var56 != null && var56.ready()) {
                     var56.lastUsed = this.fnUgnXRooh;
                  } else {
                     this.mhNBuwOoqG(CuwVFBfMMU.mVhXGKFCvb(var1, var52), 4, var20, var22, 1.5);
                  }
               }
            }

            if (var17.ready()) {
               boolean var53 = var17.drawnPick == this.frNEMirXVy - 1;
               if (!var53 && var3 != null && var3.ready() && var3.drawnPick == this.frNEMirXVy - 1 && !this.mXJfVueuZL(var17.fadeInStart)) {
                  var17.fadeInStart = this.fnUgnXRooh;
               }

               var17.drawnPick = this.frNEMirXVy;
               if (this.mXJfVueuZL(var17.fadeInStart) || this.mXJfVueuZL(var17.swapStart)) {
                  boolean var57 = !this.mXJfVueuZL(var17.fadeInStart);
                  boolean var61 = this.mqmdYBhDWk(var1, 0, 15, var57 ? var17.swapStart : var17.fadeInStart, var57);
                  this.fdFrRjYwAb += var61 ? 1L : 0L;
                  this.fsMwQUhkrN += var61 ? 0L : 1L;
               }

               if (var5 > 0) {
                  for (int var58 = 0; var58 < 4; var58++) {
                     CQcLIIrVsI.NNsjsQTzTG var62 = var17.children[var58];
                     if (var62 != null && var62.ready()) {
                        if (var62.drawnPick == this.frNEMirXVy - 1 && !this.mXJfVueuZL(var62.fadeOutStart)) {
                           var62.fadeOutStart = this.fnUgnXRooh;
                        }

                        if (this.mXJfVueuZL(var62.fadeOutStart) && var62.drawnPick < this.frNEMirXVy && this.mImHXWKGlv(var62.key, 15, 0, var62.fadeOutStart)) {
                           this.mImHXWKGlv(var1, 0, 1 << var58, var62.fadeOutStart);
                           this.mjwsxuyjFz(var62);
                        }
                     }
                  }
               }

               this.mLjJbDwhEX(var17, var7, var9, var6, var28);
               if (var17.dirty) {
                  this.mNcVpHBQBW(var17, var32 + 1.0);
               } else if (var17.unfinished) {
                  this.mNcVpHBQBW(var17, var32);
               }

               return true;
            } else {
               var17.askedSeen = var29;
               this.mNcVpHBQBW(var17, var32);
               return false;
            }
         } else {
            if (var17 != null) {
               var17.lastUsed = this.fnUgnXRooh;
               if (fHySgwphnR) {
                  this.msVrirybxT(var17, var1);
               }
            }

            return true;
         }
      }
   }

   private void remakeHidden(CQcLIIrVsI.@Nullable NNsjsQTzTG var1, double var2) {
      if (var1 != null && !var1.evicted && fSAFqxphQR) {
         if (var1.dirty && var1.ready()) {
            this.fYEZDugKik++;
            this.mKbwsvPSfc(var1, var2, true);
         }

         for (CQcLIIrVsI.NNsjsQTzTG var7 : var1.children) {
            if (var7 != null) {
               this.remakeHidden(var7, var2 + 0.5);
            }
         }
      }
   }

   private static double mxbJMwjPQs(double var0) {
      return var0 <= 1.0 ? 0.0 : (var0 >= 4.0 ? 2.0 : Math.log(var0) * fXPECDgDEB);
   }

   private boolean mXJfVueuZL(long var1) {
      return this.fnUgnXRooh - var1 < 400L;
   }

   private boolean mImHXWKGlv(long var1, int var3, int var4, long var5) {
      return this.mqmdYBhDWk(var1, var3, var4, var5, false);
   }

   private boolean mqmdYBhDWk(long var1, int var3, int var4, long var5, boolean var7) {
      if (!this.fvpPXPNDdi.containsKey(var1) && this.fvpPXPNDdi.size() >= 2048) {
         return false;
      }

      int var8 = var3 | var4;
      int var9 = this.fvpPXPNDdi.get(var1) & ~(var8 << 4) & ~(var8 << 8) & ~(var8 << 12) | var3 << 4 | var4 << 8 | (var7 && ffwlEPdaqD ? var4 << 12 : 0);
      int var10 = this.fFZBcarlWv.get(var1);
      int var11 = (int)(var5 >> 3) & 0xFF;

      for (int var12 = 0; var12 < 4; var12++) {
         if ((var8 >> var12 & 1) != 0) {
            var10 = var10 & ~(255 << var12 * 8) | var11 << var12 * 8;
         }
      }

      this.fvpPXPNDdi.put(var1, var9);
      this.fFZBcarlWv.put(var1, var10);
      this.mVABqeyNuc(var1);
      if (this.walkingPart != null) {
         this.walkingPart.fWmzmkYZIc = true;
      }

      return true;
   }

   private boolean munQGvqZMg(CQcLIIrVsI.NNsjsQTzTG var1) {
      boolean var2 = false;

      for (int var3 = 0; var3 < 4; var3++) {
         CQcLIIrVsI.NNsjsQTzTG var4 = var1.children[var3];
         if (var4 != null
            && var4.drawnPick == this.frNEMirXVy
            && this.mXJfVueuZL(var4.fadeInStart)
            && this.mImHXWKGlv(var1.key, 1 << var3, 0, var4.fadeInStart)) {
            this.fvpPXPNDdi.put(var1.key, this.fvpPXPNDdi.get(var1.key) & ~(1 << var3));
            this.mVABqeyNuc(var1.key);
            var2 = true;
         }
      }

      return var2;
   }

   private void mkJbPHunXc(CQcLIIrVsI.NNsjsQTzTG var1, double var2, double var4, int var6) {
      if (foiFVDtMRs) {
         this.fefxXVcEXB.add(var1.key);
      }

      if (var1.opaque != null || var1.translucent != null || var1.models != null) {
         if (this.friCFcoMZs) {
            this.fmnjyZGmTy.add(var1);
         } else {
            this.fBeebfuJWF.add(new CYNTrjNFiB.NmvyZVNFcK(var2, var4, var6, var1.maxY, var1.groundMin, var1));
         }
      }
   }

   private void mLjJbDwhEX(CQcLIIrVsI.NNsjsQTzTG var1, double var2, double var4, int var6, boolean var7) {
      this.fJLOfySJkb.add(var1);
      if (var7) {
         this.mkJbPHunXc(var1, var2, var4, var6);
      }
   }

   private void mNPldnuAAz() {
      this.mFFugFxafJ(this::mqLYgzptgL, () -> {
         this.fxuOvABloV.drawListsRebuilt();
         this.mrWbpiqgHh();
         this.fxuOvABloV.checkDraws(this.mVpIuAkxdo());
      });
   }

   private void mqLYgzptgL() {
      this.fXuJkLDQzJ.clear();
      this.frMXFvCLpF.clear();
      this.fyQKqLStFF.clear();
      this.fnFsXwIOGu.clear();
      this.fBeebfuJWF.clear();
      this.fmnjyZGmTy.clear();
      this.fefxXVcEXB.clear();
      this.fDVgimECSG.clear();
      Arrays.fill(this.fOAVtvKtea, 0L);
      Arrays.fill(this.fvYqvhTbDg, 0L);
      long var1 = this.fFTIaBNMfj++;

      for (CQcLIIrVsI.NNsjsQTzTG var4 : this.fJLOfySJkb) {
         if (!var4.evicted || var4.opaque != null || var4.translucent != null || var4.models != null) {
            int var5 = CuwVFBfMMU.widthBlocks(CuwVFBfMMU.miQpAOWzgo(var4.key));
            double var6 = CuwVFBfMMU.mawNzrERSG(var4.key);
            double var8 = CuwVFBfMMU.mOVzPgZQHi(var4.key);
            if (this.mMqSyUteZJ(var6, var8, var5, var4.minY, var4.maxY)) {
               this.mkJbPHunXc(var4, var6, var8, var5);
            }
         }
      }

      this.mrfkVpuJTn();
      long var10 = this.mzSpACGpxn();
      if (var10 == this.fgvsGqUilQ) {
         this.fFTIaBNMfj = var1;
      }

      this.fgvsGqUilQ = var10;
   }

   private void mjwsxuyjFz(CQcLIIrVsI.NNsjsQTzTG var1) {
      var1.lastUsed = this.fnUgnXRooh;
      this.fJLOfySJkb.add(var1);
      int var2 = CuwVFBfMMU.widthBlocks(CuwVFBfMMU.miQpAOWzgo(var1.key));
      double var3 = CuwVFBfMMU.mawNzrERSG(var1.key);
      double var5 = CuwVFBfMMU.mOVzPgZQHi(var1.key);
      if (this.mMqSyUteZJ(var3, var5, var2, var1.minY, var1.maxY)) {
         this.mkJbPHunXc(var1, var3, var5, var2);
      }
   }

   private void mVXpRbbwiC(double[] var1) {
      double[] var2 = this.fFnsBWTZPS;
      if (this.fFnwrYHrWi == this.fLefYHTlxA
         && var1[0] == var2[0]
         && var1[1] == var2[1]
         && var1[2] == var2[2]
         && var1[3] == var2[3]
         && var1[4] == var2[4]
         && var1[5] == var2[5]) {
         System.arraycopy(this.fNdApyvJRP, 0, var1, 0, 6);
      } else {
         System.arraycopy(var1, 0, var2, 0, 6);
         CyirrmtdLu.mIPxoNGDqQ(var1, this.fLefYHTlxA, this.fSCecapdxc, this.fAoGnYiORd);
         System.arraycopy(var1, 0, this.fNdApyvJRP, 0, 6);
         this.fFnwrYHrWi = this.fLefYHTlxA;
      }
   }

   private boolean seen(FrustumIntersection var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      if (this.fLefYHTlxA == 0.0F) {
         return var1.testAab(var2, var3, var4, var5, var6, var7);
      }

      double[] var8 = this.fFXjsFGpgc;
      var8[0] = var2;
      var8[1] = var3;
      var8[2] = var4;
      var8[3] = var5;
      var8[4] = var6;
      var8[5] = var7;
      if (CyirrmtdLu.mxYNmVprmn(var8, this.fLefYHTlxA, this.fSCecapdxc, this.fAoGnYiORd)) {
         return false;
      }

      this.mVXpRbbwiC(var8);
      return var1.testAab((float)var8[0], (float)var8[1], (float)var8[2], (float)var8[3], (float)var8[4], (float)var8[5]);
   }

   private boolean mMqSyUteZJ(double var1, double var3, int var5, double var6, double var8) {
      double var10 = fHUSbRITVR > 0L ? this.fFIhIftfVK : this.fSeXBaFbju;
      return this.seen(
         this.fDptUMaIIS,
         (float)(var1 - var10 - this.fQuqlJHTjK),
         (float)(var6 - var10 - this.fRQAQOBgln),
         (float)(var3 - var10 - this.ftqUAeHlcU),
         (float)(var1 + var5 + var10 - this.fQuqlJHTjK),
         (float)(var8 + var10 - this.fRQAQOBgln),
         (float)(var3 + var5 + var10 - this.ftqUAeHlcU)
      );
   }

   private void mNEFIgqMwG(Matrix4f var1) {
      if (foiFVDtMRs && this.ftNqGIxTnK && this.walkJob == null) {
         this.ffLBktFxqz.set(var1, false);
         int var2 = 20;

         while (var2 > 0 && CuwVFBfMMU.widthBlocks(var2 - 1) >= this.radius * 2.0) {
            var2--;
         }

         double var3 = 1 << 5 + var2;
         int var5 = (int)Math.floor(Math.max(this.fQuqlJHTjK - this.radius, this.fNonpUepYj) / var3);
         int var6 = (int)Math.floor(Math.min(this.fQuqlJHTjK + this.radius, this.fFOBOBsVWo) / var3);
         int var7 = (int)Math.floor(Math.max(this.ftqUAeHlcU - this.radius, this.fWHyWqiitx) / var3);
         int var8 = (int)Math.floor(Math.min(this.ftqUAeHlcU + this.radius, this.fEzUaMRJsa) / var3);
         long var9 = 0L;

         for (int var11 = var5; var11 <= var6; var11++) {
            for (int var12 = var7; var12 <= var8; var12++) {
               var9 += this.holes(CuwVFBfMMU.mFoFIpMatv(var2, var11, var12), null);
            }
         }

         this.fnSuxJIbpe++;
         if (var9 > 0L) {
            this.fgUzahXxKp++;
            this.fYwSgbeQNR += var9;
         }

         if (this.fnUgnXRooh - this.fhMfJlLkZL >= 1000L) {
            if (this.fgUzahXxKp > 0) {
               SGVulkanite.LOGGER
                  .info(
                     "SGVK D0131 {} {} {} {} {} {} {}",
                     new Object[]{
                        this.fgUzahXxKp,
                        this.fnSuxJIbpe,
                        this.fYwSgbeQNR,
                        this.fEpJyFjYBQ,
                        CuwVFBfMMU.miQpAOWzgo(this.fsZeqjEMdm),
                        (long)CuwVFBfMMU.mawNzrERSG(this.fsZeqjEMdm),
                        (long)CuwVFBfMMU.mOVzPgZQHi(this.fsZeqjEMdm)
                     }
                  );
            } else {
               SGVulkanite.LOGGER.info("SGVK D0132 {}", this.fnSuxJIbpe);
            }

            this.fhMfJlLkZL = this.fnUgnXRooh;
            this.fnSuxJIbpe = 0;
            this.fgUzahXxKp = 0;
            this.fYwSgbeQNR = 0L;
            this.fEpJyFjYBQ = Integer.MAX_VALUE;
            this.fsZeqjEMdm = -1L;
         }
      }
   }

   private int holes(long var1, CQcLIIrVsI.@Nullable NNsjsQTzTG var3) {
      int var4 = CuwVFBfMMU.miQpAOWzgo(var1);
      int var5 = CuwVFBfMMU.widthBlocks(var4);
      double var6 = CuwVFBfMMU.mawNzrERSG(var1);
      double var8 = CuwVFBfMMU.mOVzPgZQHi(var1);
      double var10 = Math.max(0.0, Math.max(var6 - this.fQuqlJHTjK, this.fQuqlJHTjK - (var6 + var5)));
      double var12 = Math.max(0.0, Math.max(var8 - this.ftqUAeHlcU, this.ftqUAeHlcU - (var8 + var5)));
      double var14 = Math.sqrt(var10 * var10 + var12 * var12);
      if (var14 > this.radius || this.mBYTXNThGA(var6, var8, var5) || this.mHNgpjcGXg(var6, var8, var5)) {
         return 0;
      }

      if (this.mNfWhrMSrQ(var4, var6, var8, var5)) {
         int var30 = 0;

         for (int var31 = 0; var31 < 4; var31++) {
            var30 += this.holes(CuwVFBfMMU.mVhXGKFCvb(var1, var31), var3);
         }

         return var30;
      } else {
         CQcLIIrVsI.NNsjsQTzTG var16 = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(var1);
         boolean var17 = var16 != null && var16.ready();
         boolean var18 = !var17 && var3 != null && var3.ready();
         double var19 = var17 ? var16.minY : (var18 ? var3.minY : this.fdRCRBHbdf);
         double var21 = var17 ? var16.maxY : (var18 ? var3.maxY : this.ffScByjeBC);
         double var23 = Math.max(0.0, Math.max(var19 - this.fRQAQOBgln, this.fRQAQOBgln - var21));
         double var25 = Math.sqrt(var14 * var14 + var23 * var23);
         if (!(var25 > this.fPQoEoIpKp) && !(Math.max(var14, var23) > this.fZceeUTrjN)) {
            if (!this.seen(
               this.ffLBktFxqz,
               (float)(var6 - this.fQuqlJHTjK),
               (float)(var19 - this.fRQAQOBgln),
               (float)(var8 - this.ftqUAeHlcU),
               (float)(var6 + var5 - this.fQuqlJHTjK),
               (float)(var21 - this.fRQAQOBgln),
               (float)(var8 + var5 - this.ftqUAeHlcU)
            )) {
               return 0;
            }

            if (this.fefxXVcEXB.contains(var1)) {
               if (!var17) {
                  return this.mOWmFNGhSy(var1);
               }

               int var32 = this.fvpPXPNDdi.get(var1);
               int var34 = 0;

               for (int var35 = 0; var35 < 4; var35++) {
                  if ((var32 >> var35 & 1) != 0) {
                     var34 += this.holes(CuwVFBfMMU.mVhXGKFCvb(var1, var35), var16);
                  }
               }

               return var34;
            } else {
               boolean var27 = false;

               for (int var28 = 0; var4 > 0 && var28 < 4; var28++) {
                  var27 |= this.tiles.containsKey(CuwVFBfMMU.mVhXGKFCvb(var1, var28));
               }

               if (!var27) {
                  return this.mOWmFNGhSy(var1);
               }

               int var33 = 0;

               for (int var29 = 0; var29 < 4; var29++) {
                  var33 += this.holes(CuwVFBfMMU.mVhXGKFCvb(var1, var29), var17 ? var16 : var3);
               }

               return var33;
            }
         } else {
            return 0;
         }
      }
   }

   private int mOWmFNGhSy(long var1) {
      if (CuwVFBfMMU.miQpAOWzgo(var1) < this.fEpJyFjYBQ) {
         this.fEpJyFjYBQ = CuwVFBfMMU.miQpAOWzgo(var1);
         this.fsZeqjEMdm = var1;
      }

      return 1;
   }

   private static void mUieSycNyG(CQcLIIrVsI.NNsjsQTzTG var0, boolean var1) {
      if (var0 != null) {
         for (CQcLIIrVsI.NNsjsQTzTG var5 : var0.children) {
            if (var5 != null) {
               var5.zoomOnly = var1 && (var5.zoomOnly || !var5.ready());
            }
         }
      }
   }

   private void mteYovzslz(long var1, int var3, double var4, double var6) {
      this.mhNBuwOoqG(var1, var3, var4, var6, 0.0);
   }

   private boolean mOgQRdLQlY() {
      return fpBFVNKOwB && this.fZqRnIvEBw > this.fUtLnuokDt * fEPpBDtTFe;
   }

   private double mGYLFuFjbd(boolean var1, double var2, double var4, int var6, double var7, double var9, double var11) {
      return (var1 ? 0.0 : 4.0) + this.mFdrOAlevn(var2, var4, var6, var7, var9) - (fOhPbSKHKM ? 0.5 : 0.05) * mxbJMwjPQs(var11 / this.fMKjNcavat);
   }

   private double mFdrOAlevn(double var1, double var3, int var5, double var6, double var8) {
      double var10 = var1 - this.fQuqlJHTjK;
      double var12 = var1 + var5 - this.fQuqlJHTjK;
      double var14 = var6 - this.fRQAQOBgln;
      double var16 = var8 - this.fRQAQOBgln;
      double var18 = var3 - this.ftqUAeHlcU;
      double var20 = var3 + var5 - this.ftqUAeHlcU;
      if (this.fLefYHTlxA != 0.0F) {
         double[] var22 = this.fFXjsFGpgc;
         var22[0] = var10;
         var22[1] = var14;
         var22[2] = var18;
         var22[3] = var12;
         var22[4] = var16;
         var22[5] = var20;
         CyirrmtdLu.mIPxoNGDqQ(var22, this.fLefYHTlxA, this.fSCecapdxc, this.fAoGnYiORd);
         var10 = var22[0];
         var14 = var22[1];
         var18 = var22[2];
         var12 = var22[3];
         var16 = var22[4];
         var20 = var22[5];
      }

      double var48 = Math.sqrt(this.fVmyZSRHHT * this.fVmyZSRHHT + this.ftNBkQmCGT * this.ftNBkQmCGT + this.fVBnJBvGVw * this.fVBnJBvGVw);
      if (!(var48 < 1.0E-9) && this.ffZwtbeDQN > 0) {
         double var24 = this.fVmyZSRHHT / var48;
         double var26 = this.ftNBkQmCGT / var48;
         double var28 = this.fVBnJBvGVw / var48;
         double var30 = Math.clamp(0.0, var10, var12);
         double var32 = Math.clamp(0.0, var14, var16);
         double var34 = Math.clamp(0.0, var18, var20);
         if (var30 == 0.0 && var32 == 0.0 && var34 == 0.0) {
            return 0.0;
         }

         double var36 = (var10 + var12) * 0.5;
         double var38 = (var14 + var16) * 0.5;
         double var40 = (var18 + var20) * 0.5;

         for (int var42 = 0; var42 < 3; var42++) {
            double var43 = Math.max(0.0, var36 * var24 + var38 * var26 + var40 * var28);
            var36 = Math.clamp(var43 * var24, var10, var12);
            var38 = Math.clamp(var43 * var26, var14, var16);
            var40 = Math.clamp(var43 * var28, var18, var20);
         }

         double var49 = Math.sqrt(var36 * var36 + var38 * var38 + var40 * var40);
         if (var49 < 1.0) {
            return 0.0;
         }

         double var44 = (var36 * var24 + var38 * var26 + var40 * var28) / var49;
         if (var44 <= 0.05) {
            return 4.0;
         }

         double var46 = Math.sqrt(Math.max(0.0, 1.0 - var44 * var44)) / var44;
         return Math.min(4.0, this.fZqRnIvEBw * var46 / (this.ffZwtbeDQN * 0.5));
      } else {
         return 0.0;
      }
   }

   private double mgdNfBoxbc(double var1, double var3, int var5, double var6, double var8) {
      double var10 = var1 + var5 * 0.5 - this.fQuqlJHTjK;
      double var12 = (var6 + var8) * 0.5 - this.fRQAQOBgln;
      double var14 = var3 + var5 * 0.5 - this.ftqUAeHlcU;
      if (this.fLefYHTlxA != 0.0F) {
         double[] var16 = this.fFXjsFGpgc;
         var16[0] = var16[3] = var10;
         var16[1] = var16[4] = var12;
         var16[2] = var16[5] = var14;
         CyirrmtdLu.mIPxoNGDqQ(var16, this.fLefYHTlxA, this.fSCecapdxc, this.fAoGnYiORd);
         var10 = (var16[0] + var16[3]) * 0.5;
         var12 = (var16[1] + var16[4]) * 0.5;
         var14 = (var16[2] + var16[5]) * 0.5;
      }

      double var24 = Math.sqrt(var10 * var10 + var12 * var12 + var14 * var14);
      double var18 = Math.sqrt(this.fVmyZSRHHT * this.fVmyZSRHHT + this.ftNBkQmCGT * this.ftNBkQmCGT + this.fVBnJBvGVw * this.fVBnJBvGVw);
      if (!(var24 < 1.0) && !(var18 < 1.0E-9)) {
         double var20 = (var10 * this.fVmyZSRHHT + var12 * this.ftNBkQmCGT + var14 * this.fVBnJBvGVw) / (var24 * var18);
         if (!fXTGaiTMgq && this.fZqRnIvEBw > this.fUtLnuokDt * 1.01) {
            double var22 = Math.min(Math.PI, Math.acos(Math.max(-1.0, Math.min(1.0, var20))) * this.fZqRnIvEBw / this.fUtLnuokDt);
            var20 = Math.cos(var22);
         }

         return (1.0 - var20) * 0.5;
      } else {
         return 0.0;
      }
   }

   private void mhNBuwOoqG(long var1, int var3, double var4, double var6, double var8) {
      if (this.fgbyLoOUJs == 0) {
         this.mlpAQJzLXz();
      } else {
         int var10 = CuwVFBfMMU.miQpAOWzgo(var1);
         int var11 = CuwVFBfMMU.widthBlocks(var10);
         double var12 = CuwVFBfMMU.mawNzrERSG(var1);
         double var14 = CuwVFBfMMU.mOVzPgZQHi(var1);
         double var16 = Math.max(0.0, Math.max(var12 - this.fQuqlJHTjK, this.fQuqlJHTjK - (var12 + var11)));
         double var18 = Math.max(0.0, Math.max(var14 - this.ftqUAeHlcU, this.ftqUAeHlcU - (var14 + var11)));
         double var20 = Math.sqrt(var16 * var16 + var18 * var18);
         if (!(var20 > this.radius) && !this.mBYTXNThGA(var12, var14, var11)) {
            if (!this.mHNgpjcGXg(var12, var14, var11)) {
               if (this.mNfWhrMSrQ(var10, var12, var14, var11)) {
                  for (int var33 = 0; var33 < 4; var33++) {
                     this.mhNBuwOoqG(CuwVFBfMMU.mVhXGKFCvb(var1, var33), var3, var4, var6, var8);
                  }
               } else {
                  double var22 = Math.max(0.0, Math.max(var4 - this.fRQAQOBgln, this.fRQAQOBgln - var6));
                  double var24 = Math.sqrt(var20 * var20 + var22 * var22);
                  boolean var26 = this.seen(
                     this.fXaQuFvHMo,
                     (float)(var12 - this.fQuqlJHTjK),
                     (float)(var4 - this.fRQAQOBgln),
                     (float)(var14 - this.ftqUAeHlcU),
                     (float)(var12 + var11 - this.fQuqlJHTjK),
                     (float)(var6 - this.fRQAQOBgln),
                     (float)(var14 + var11 - this.ftqUAeHlcU)
                  );
                  double var27 = this.mbCfNiWHji(var10, var12, var14, var11, var4, var6, var24, var26);
                  double var29 = this.mOgQRdLQlY()
                     ? this.mGYLFuFjbd(var26, var12, var14, var11, var4, var6, var27) + 0.5 + var8
                     : var24 / var11 * this.mCgltfhqMP(var26)
                        + (var26 ? 0.0 : 2.0)
                        + 0.5
                        + var8
                        + 1.0 * this.mgdNfBoxbc(var12, var14, var11, var4, var6)
                        - (var26 && !fXTGaiTMgq ? 0.5 * mxbJMwjPQs(var27 / this.fMKjNcavat) : 0.0);
                  if (this.fedROoXWfm.size() >= this.fgbyLoOUJs
                     && var29 - this.waited((CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(var1)) >= this.fedROoXWfm.peek().priority()) {
                     this.mlpAQJzLXz();
                  } else {
                     CQcLIIrVsI.NNsjsQTzTG var31 = this.mqeVklUVDd(var1);
                     var31.lastUsed = this.fnUgnXRooh;
                     if (!var31.ready()) {
                        var31.askedSeen = var26;
                        this.mNcVpHBQBW(var31, var29);
                     }

                     if (var10 > 0 && var27 > this.fMKjNcavat * (var26 ? 1.0 : 2.0) && var3 < 4 && !var31.ready()) {
                        for (int var32 = 0; var32 < 4; var32++) {
                           this.mteYovzslz(CuwVFBfMMU.mVhXGKFCvb(var1, var32), var3 + 1, var4, var6);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void mlpAQJzLXz() {
      if (this.walkingPart != null && !this.fManlzWDFe) {
         this.walkingPart.frgrviqoSy = true;
      }
   }

   private void mpJcucQEhd(
      CQcLIIrVsI.NNsjsQTzTG var1, long var2, boolean var4, boolean var5, boolean var6, double var7, double var9, int var11, double var12, double var14
   ) {
      byte var16 = 0;

      for (int var17 = 0; var17 < 4; var17++) {
         var16 += this.covered(CuwVFBfMMU.mVhXGKFCvb(var2, var17), var1, var17) ? 1 : 0;
      }

      if (!var4 || var16 == 4) {
         var1.wantsSplitSince = 0L;
      } else if (var1.wantsSplitSince == 0L) {
         var1.wantsSplitSince = this.fnUgnXRooh;
      } else if (this.fnUgnXRooh - var1.wantsSplitSince >= 5000L) {
         int var23;
         if (var5) {
            var23 = 0;
         } else if (var6) {
            var23 = 1;
         } else if (var16 > 0 && this.fvpPXPNDdi.size() >= 1024) {
            var23 = 2;
         } else {
            var23 = 9;

            for (int var18 = 0; var18 < 4; var18++) {
               CQcLIIrVsI.NNsjsQTzTG var19 = var1.children[var18];
               byte var20;
               if (var19 == null) {
                  var20 = 3;
                  if (this.fOFvjGDGYx.length() < 600) {
                     this.fOFvjGDGYx = this.fOFvjGDGYx + " [" + this.mMbxhvHvoK(CuwVFBfMMU.mVhXGKFCvb(var2, var18)) + "]";
                  }
               } else {
                  if (var19.ready()) {
                     continue;
                  }

                  if (var19.failed) {
                     var20 = 7;
                  } else if (var19.awaitsData) {
                     var20 = 6;
                  } else if (var19.laterUntil > this.fnUgnXRooh) {
                     var20 = 5;
                  } else if (var19.state == 1) {
                     var20 = 8;
                  } else {
                     var20 = 4;
                  }
               }

               var23 = Math.min(var23, var20);
            }
         }

         this.fcFefnDTUg[var23]++;
         if (this.fOFvjGDGYx.length() < 600) {
            int var24 = 0;
            if (var1.faceCounts != null) {
               for (int var22 : var1.faceCounts) {
                  var24 += var22;
               }
            }

            this.fOFvjGDGYx = this.fOFvjGDGYx
               + String.format(
                  Locale.ROOT,
                  " L%d@%.0f,%.0f %s %.1fs ppc %.2f/%.2f cov %d q %d op %s tr %s md %s rounds %d/%d/%d drawn %d/%d arena %d off %d n %d;",
                  CuwVFBfMMU.miQpAOWzgo(var2),
                  var7,
                  var9,
                  fYMLCXRukP[var23],
                  (this.fnUgnXRooh - var1.wantsSplitSince) / 1000.0,
                  var12,
                  var14,
                  Integer.valueOf(var16),
                  var24,
                  var1.opaque != null,
                  var1.translucent != null,
                  var1.models != null,
                  this.fLmbCmAoxl,
                  var1.testedRound,
                  var1.visibleRound,
                  var1.drawnPick,
                  this.frNEMirXVy,
                  var1.opaque == null ? -1 : var1.opaque.arena(),
                  var1.opaque == null ? -1 : var1.opaque.offset(),
                  var1.opaque == null ? -1 : var1.opaque.count()
               );
         }
      }
   }

   private boolean mAJwDhdFvr(double var1, double var3, int var5, double var6, double var8) {
      this.ftZieMZCcN.set(this.fkphZBPSJE, false);
      return this.ftZieMZCcN
         .testAab(
            (float)(var1 - this.fQuqlJHTjK),
            (float)(var6 - this.fRQAQOBgln),
            (float)(var3 - this.ftqUAeHlcU),
            (float)(var1 + var5 - this.fQuqlJHTjK),
            (float)(var8 - this.fRQAQOBgln),
            (float)(var3 + var5 - this.ftqUAeHlcU)
         );
   }

   private String mMbxhvHvoK(long var1) {
      if (this.fgbyLoOUJs == 0) {
         return "limit0";
      }

      int var3 = CuwVFBfMMU.miQpAOWzgo(var1);
      int var4 = CuwVFBfMMU.widthBlocks(var3);
      double var5 = CuwVFBfMMU.mawNzrERSG(var1);
      double var7 = CuwVFBfMMU.mOVzPgZQHi(var1);
      double var9 = Math.max(0.0, Math.max(var5 - this.fQuqlJHTjK, this.fQuqlJHTjK - (var5 + var4)));
      double var11 = Math.max(0.0, Math.max(var7 - this.ftqUAeHlcU, this.ftqUAeHlcU - (var7 + var4)));
      double var13 = Math.sqrt(var9 * var9 + var11 * var11);
      if (var13 > this.radius) {
         return "radius";
      }

      if (this.mBYTXNThGA(var5, var7, var4)) {
         return "border";
      }

      if (this.mHNgpjcGXg(var5, var7, var4)) {
         return "vanilla";
      }

      if (this.mNfWhrMSrQ(var3, var5, var7, var4)) {
         return "overarea";
      }

      CQcLIIrVsI.NNsjsQTzTG var15 = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(var1);
      return "ok lim " + this.fgbyLoOUJs + " heap " + this.fedROoXWfm.size() + (var15 == null ? " nomap" : " inmap ev " + var15.evicted);
   }

   private boolean covered(long var1, CQcLIIrVsI.@Nullable NNsjsQTzTG var3, int var4) {
      int var5 = CuwVFBfMMU.miQpAOWzgo(var1);
      int var6 = CuwVFBfMMU.widthBlocks(var5);
      double var7 = CuwVFBfMMU.mawNzrERSG(var1);
      double var9 = CuwVFBfMMU.mOVzPgZQHi(var1);
      double var11 = Math.max(0.0, Math.max(var7 - this.fQuqlJHTjK, this.fQuqlJHTjK - (var7 + var6)));
      double var13 = Math.max(0.0, Math.max(var9 - this.ftqUAeHlcU, this.ftqUAeHlcU - (var9 + var6)));
      if (var11 * var11 + var13 * var13 > this.radius * this.radius || this.mBYTXNThGA(var7, var9, var6)) {
         return true;
      }

      if (this.mHNgpjcGXg(var7, var9, var6)) {
         return true;
      }

      if (this.mNfWhrMSrQ(var5, var7, var9, var6)) {
         CQcLIIrVsI.NNsjsQTzTG var17 = this.lookup(var1, var3, var4);

         for (int var16 = 0; var16 < 4; var16++) {
            if (!this.covered(CuwVFBfMMU.mVhXGKFCvb(var1, var16), var17, var16)) {
               return false;
            }
         }

         return true;
      } else {
         CQcLIIrVsI.NNsjsQTzTG var15 = this.lookup(var1, var3, var4);
         return var15 != null && var15.ready();
      }
   }

   private int mGvhZlqIsu(double var1, double var3, int var5) {
      if (!fhfmEkoUXs) {
         return 0;
      }

      double var6 = var5 * 0.5;
      return (this.fQuqlJHTjK >= var1 + var6 ? 1 : 0) | (this.ftqUAeHlcU >= var3 + var6 ? 2 : 0);
   }

   private void mrfkVpuJTn() {
      boolean var1 = !this.fxuOvABloV.gpuOcclusion()
         && (this.fOBqKphYXY >= 0.01 || this.fuedGJcgIf % 8L == 0L)
         && !CvRHpTQXHG.bothSides(this.fQuqlJHTjK, this.fRQAQOBgln, this.ftqUAeHlcU)
         && this.fLefYHTlxA == 0.0F;
      if (var1) {
         this.occluded = this.fUDKsPeOia.mNlhffFYfV(this.fBeebfuJWF, this.fomQiofavl, this.fQuqlJHTjK, this.fRQAQOBgln, this.ftqUAeHlcU);
         this.fOBqKphYXY = this.fBeebfuJWF.isEmpty() ? 0.0 : (double)this.occluded / this.fBeebfuJWF.size();
      } else {
         for (CYNTrjNFiB.NmvyZVNFcK var3 : this.fBeebfuJWF) {
            var3.fcXhaYzCXa = true;
         }

         this.occluded = 0;
      }

      for (CYNTrjNFiB.NmvyZVNFcK var12 : this.fBeebfuJWF) {
         if (var12.fcXhaYzCXa) {
            CQcLIIrVsI.NNsjsQTzTG var4 = (CQcLIIrVsI.NNsjsQTzTG)var12.fJseJgRfxO;
            if (var4.opaque != null) {
               this.mkIHYyYjvS(var4, var12.fGUzuZRuEE, var12.fOdlVbASyY, (int)var12.fGFPJpgFbG);
            }

            if (var4.translucentUnder != null) {
               this.fnFsXwIOGu.add(var4.translucentUnder);
            }

            if (var4.translucentTop != null) {
               this.fyQKqLStFF.add(var4.translucentTop);
            }

            if (var4.models != null && this.meZonIkuFM(var12.fGUzuZRuEE, var12.fOdlVbASyY, var12.fGFPJpgFbG)) {
               this.mtGGREIyBp(var4, var12.fGUzuZRuEE, var12.fOdlVbASyY, var12.fGFPJpgFbG);
            }
         }
      }

      for (CQcLIIrVsI.NNsjsQTzTG var13 : this.fmnjyZGmTy) {
         if (var13.opaque != null) {
            this.mkIHYyYjvS(var13, CuwVFBfMMU.mawNzrERSG(var13.key), CuwVFBfMMU.mOVzPgZQHi(var13.key), CuwVFBfMMU.widthBlocks(CuwVFBfMMU.miQpAOWzgo(var13.key)));
         }

         if (var13.translucentUnder != null) {
            this.fnFsXwIOGu.add(var13.translucentUnder);
         }

         if (var13.translucentTop != null) {
            this.fyQKqLStFF.add(var13.translucentTop);
         }

         if (var13.models != null
            && this.meZonIkuFM(CuwVFBfMMU.mawNzrERSG(var13.key), CuwVFBfMMU.mOVzPgZQHi(var13.key), CuwVFBfMMU.widthBlocks(CuwVFBfMMU.miQpAOWzgo(var13.key)))) {
            this.mtGGREIyBp(var13, CuwVFBfMMU.mawNzrERSG(var13.key), CuwVFBfMMU.mOVzPgZQHi(var13.key), CuwVFBfMMU.widthBlocks(CuwVFBfMMU.miQpAOWzgo(var13.key)));
         }
      }

      Set var11 = !this.fvmyZuzpLZ.isEmpty() && faQdeqqAHL ? Collections.newSetFromMap(new IdentityHashMap()) : null;
      if (var11 != null) {
         var11.addAll(this.fmnjyZGmTy);

         for (CYNTrjNFiB.NmvyZVNFcK var16 : this.fBeebfuJWF) {
            if (var16.fcXhaYzCXa) {
               var11.add((CQcLIIrVsI.NNsjsQTzTG)var16.fJseJgRfxO);
            }
         }
      }

      for (CQcLIIrVsI.NknquoIBOq var17 : this.fvmyZuzpLZ) {
         if (var11 == null || var11.contains(var17.tile())) {
            for (CvRHpTQXHG.NbQyEZYGHw var8 : var17.runs()) {
               this.fXuJkLDQzJ.add(var8);
            }
         }
      }
   }

   private void mkSNMQtZDR() {
      this.fGvtjVWqRX = false;
      this.fkQYcHJWOk++;
      boolean[] var1 = new boolean[]{false};
      this.mFFugFxafJ(() -> {
         for (CQcLIIrVsI.NknquoIBOq var3 : this.fvmyZuzpLZ) {
            CQcLIIrVsI.NNsjsQTzTG var4 = var3.tile();
            if (var4.drawnPick == this.frNEMirXVy && this.mXJfVueuZL(var4.swapStart) && this.mqmdYBhDWk(var4.key, 0, 15, var4.swapStart, true)) {
               var1[0] = true;
               this.fdFrRjYwAb++;
            }
         }

         this.mqLYgzptgL();
      }, () -> {
         if (var1[0]) {
            this.fxuOvABloV.setTileMasks(this.fvpPXPNDdi, this.fFZBcarlWv);
         }

         this.fxuOvABloV.drawListsRebuilt();
         this.mrWbpiqgHh();
         this.fxuOvABloV.checkDraws(this.mVpIuAkxdo());
      });
   }

   private CvRHpTQXHG.NbQyEZYGHw[] mrHQZlLRRX(CQcLIIrVsI.NNsjsQTzTG var1) {
      ArrayList var2 = new ArrayList(6);
      boolean var3 = this.fxuOvABloV.packedOpaque();
      int var4 = this.fxuOvABloV.opaqueUnits();
      CvRHpTQXHG.NbQyEZYGHw var5 = var1.opaque;
      int var6 = CuwVFBfMMU.widthBlocks(CuwVFBfMMU.miQpAOWzgo(var1.key));
      int var7 = CuwVFBfMMU.mawNzrERSG(var1.key);
      int var8 = CuwVFBfMMU.mOVzPgZQHi(var1.key);
      int var9 = var5.offset();
      int var10 = var5.offset();

      for (int var11 = 0; var11 < 6; var11++) {
         var10 += var1.faceCounts[var11] * var4;
      }

      for (int var13 = 0; var13 < 6; var13++) {
         int var12 = var1.faceCounts[var13] * var4;
         if (var12 > 0) {
            var2.add(
               new CvRHpTQXHG.NbQyEZYGHw(
                  var5.arena(),
                  var9,
                  var12,
                  CvRHpTQXHG.GHOST,
                  var7,
                  var8,
                  var6,
                  var1.minY,
                  var1.maxY,
                  var3 ? var10 : -1,
                  var13,
                  var1.cpuBoxes == null ? null : var1.cpuBoxes[var13],
                  var1.packY
               )
            );
         }

         var9 += var12;
         var10 += (var1.faceCounts[var13] + 64 - 1) / 64;
      }

      return var2.toArray(new CvRHpTQXHG.NbQyEZYGHw[0]);
   }

   private boolean mMWMwtdcuK(CQcLIIrVsI.NNsjsQTzTG var1) {
      for (CQcLIIrVsI.NknquoIBOq var3 : this.fvmyZuzpLZ) {
         if (var3.tile() == var1) {
            return true;
         }
      }

      return false;
   }

   private void mwrjrJNvFT() {
      if (!this.fvmyZuzpLZ.isEmpty()) {
         boolean var1 = false;
         Iterator var2 = this.fvmyZuzpLZ.iterator();

         while (var2.hasNext()) {
            CQcLIIrVsI.NknquoIBOq var3 = (CQcLIIrVsI.NknquoIBOq)var2.next();
            if (this.fnUgnXRooh >= var3.until()) {
               this.fxuOvABloV.release(var3.opaque());
               var2.remove();
               var1 = true;
            }
         }

         if (var1) {
            this.fGvtjVWqRX = true;
         }
      }
   }

   public int mPOERLnTBf() {
      return this.fvmyZuzpLZ.size();
   }

   public String moMoRHLMzQ() {
      this.mkMWaOEwpH();
      StringBuilder var1 = new StringBuilder("levels");

      for (int var2 = 0; var2 <= 20; var2++) {
         if (this.fOAVtvKtea[var2] > 0L) {
            var1.append(' ').append(var2).append(':').append(this.fOAVtvKtea[var2] / 1000L).append('k');
         }
      }

      var1.append(" | faces D U N S W E:");

      for (long var5 : this.fvYqvhTbDg) {
         var1.append(' ').append(var5 / 1000L).append('k');
      }

      long var14 = 0L;

      for (CvRHpTQXHG.NbQyEZYGHw var17 : this.frMXFvCLpF) {
         var14 += var17.count() / 4;
      }

      var1.append(" | model pass ").append(var14 / 1000L).append("k quads in ").append(this.frMXFvCLpF.size()).append(" tiles, meshed most:");
      AtomicLongArray var16 = CNBtxeUJKp.fbnyajNNJX;
      CAAbNRWDTB var18 = SGVulkanite.session();
      HashMap var6 = new HashMap();
      long var7 = 0L;

      for (int var9 = 0; var9 < var16.length(); var9++) {
         long var10 = var16.get(var9);
         if (var10 > 0L) {
            BlockState var12 = var18 == null ? null : var18.models().stateOf(var9);
            var6.merge(var12 == null ? "#" + var9 : BuiltInRegistries.BLOCK.getKey(var12.getBlock()).getPath(), var10, Long::sum);
            var7 += var10;
         }
      }

      var1.append(' ').append(var7 / 1000L).append("k in all,");
      var6.entrySet()
         .stream()
         .sorted((var0, var1x) -> Long.compare((Long)var1x.getValue(), (Long)var0.getValue()))
         .limit(12L)
         .forEach(var1x -> var1.append(' ').append((String)var1x.getKey()).append(' ').append((Long)var1x.getValue() / 1000L).append('k'));
      return var1.toString();
   }

   public String miRbnKiPDk(int var1, int var2) {
      this.mkMWaOEwpH();
      float[] var3 = new float[var1 * var2];
      int[] var4 = new int[var1 * var2];
      Arrays.fill(var4, -1);
      ArrayList var5 = new ArrayList();

      for (Object[] var7 : this.fDVgimECSG) {
         CQcLIIrVsI.NNsjsQTzTG var8 = (CQcLIIrVsI.NNsjsQTzTG)var7[0];
         boolean[] var9 = (boolean[])var7[1];
         int[] var10 = var8.debugQuads;
         if (var10 != null) {
            int var11 = 0;

            for (int var12 = 0; var12 < 6; var12++) {
               int var13 = var8.faceCounts[var12];
               if (var9[var12]) {
                  for (int var14 = 0; var14 < var13; var14++) {
                     int var15 = (var11 + var14) * 4;
                     int var16 = var10[var15];
                     int var17 = var10[var15 + 1];
                     int var18 = var10[var15 + 2];
                     int var19 = (var18 & 16383) - 4096;
                     int var20 = var18 >> 14 & 7;
                     int var21 = (var18 >> 17 & 31) + 1;
                     int var22 = (var18 >> 22 & 31) + 1;
                     double var23 = 1 << (var18 >>> 27 & 31);
                     double[] var25 = new double[12];
                     double var26 = var21 * var23;
                     double var28 = var20 < 2 ? var22 * var23 : var22;
                     double var30 = var16 - this.fQuqlJHTjK;
                     double var32 = var19 - this.fRQAQOBgln;
                     double var34 = var17 - this.ftqUAeHlcU;

                     double[][] var36 = switch (var20) {
                        case 0, 1 -> new double[][]{
                           {var30, var32, var34}, {var30 + var26, var32, var34}, {var30 + var26, var32, var34 + var28}, {var30, var32, var34 + var28}
                        };
                        case 2, 3 -> {
                           double var56 = var34 + (var20 == 3 ? var23 : 0.0);
                           yield new double[][]{
                              {var30, var32, var56}, {var30 + var26, var32, var56}, {var30 + var26, var32 + var28, var56}, {var30, var32 + var28, var56}
                           };
                        }
                        default -> {
                           double var37 = var30 + (var20 == 5 ? var23 : 0.0);
                           yield new double[][]{
                              {var37, var32, var34}, {var37, var32, var34 + var26}, {var37, var32 + var28, var34 + var26}, {var37, var32 + var28, var34}
                           };
                        }
                     };

                     for (int var57 = 0; var57 < 4; var57++) {
                        var25[var57 * 3] = var36[var57][0];
                        var25[var57 * 3 + 1] = var36[var57][1];
                        var25[var57 * 3 + 2] = var36[var57][2];
                     }

                     var5.add(var25);
                  }
               }

               var11 += var13;
            }
         }
      }

      Vector4f var39 = new Vector4f();
      float[][] var40 = new float[var5.size()][];

      for (int var41 = 0; var41 < var5.size(); var41++) {
         double[] var43 = (double[])var5.get(var41);
         float[] var46 = new float[12];
         boolean var49 = true;

         for (int var53 = 0; var53 < 4 && var49; var53++) {
            var39.set((float)var43[var53 * 3], (float)var43[var53 * 3 + 1], (float)var43[var53 * 3 + 2], 1.0F);
            this.fkphZBPSJE.transform(var39);
            if (var39.w < 0.05F) {
               var49 = false;
               break;
            }

            var46[var53 * 3] = (var39.x / var39.w * 0.5F + 0.5F) * var1;
            var46[var53 * 3 + 1] = (0.5F - var39.y / var39.w * 0.5F) * var2;
            var46[var53 * 3 + 2] = 1.0F / var39.w;
         }

         var40[var41] = var49 ? var46 : null;
      }

      int var42 = 0;

      for (int var44 = 0; var44 < 2; var44++) {
         for (int var47 = 0; var47 < var40.length; var47++) {
            if (var40[var47] != null) {
               boolean var50 = mnWtWUFcgh(var40[var47], 0, 1, 2, var1, var2, var3, var4, var47, var44);
               var50 |= mnWtWUFcgh(var40[var47], 0, 2, 3, var1, var2, var3, var4, var47, var44);
               if (var44 == 0 && var50) {
                  var42++;
               }
            }
         }
      }

      BitSet var45 = new BitSet(var5.size());

      for (int var55 : var4) {
         if (var55 >= 0) {
            var45.set(var55);
         }
      }

      return String.format(
         Locale.ROOT,
         "%,d of %,d drawn quads win a pixel at %dx%d (%.1f%%), %.1f%% cover no pixel center at all",
         var45.cardinality(),
         var5.size(),
         var1,
         var2,
         100.0 * var45.cardinality() / Math.max(1, var5.size()),
         100.0 * (var5.size() - var42) / Math.max(1, var5.size())
      );
   }

   private static boolean mnWtWUFcgh(float[] var0, int var1, int var2, int var3, int var4, int var5, float[] var6, int[] var7, int var8, int var9) {
      float var10 = var0[var1 * 3];
      float var11 = var0[var1 * 3 + 1];
      float var12 = var0[var1 * 3 + 2];
      float var13 = var0[var2 * 3];
      float var14 = var0[var2 * 3 + 1];
      float var15 = var0[var2 * 3 + 2];
      float var16 = var0[var3 * 3];
      float var17 = var0[var3 * 3 + 1];
      float var18 = var0[var3 * 3 + 2];
      int var19 = Math.max(0, (int)Math.floor(Math.min(var10, Math.min(var13, var16))));
      int var20 = Math.min(var4 - 1, (int)Math.ceil(Math.max(var10, Math.max(var13, var16))));
      int var21 = Math.max(0, (int)Math.floor(Math.min(var11, Math.min(var14, var17))));
      int var22 = Math.min(var5 - 1, (int)Math.ceil(Math.max(var11, Math.max(var14, var17))));
      float var23 = (var13 - var10) * (var17 - var11) - (var14 - var11) * (var16 - var10);
      if (var19 <= var20 && var21 <= var22 && !(Math.abs(var23) < 1.0E-9F)) {
         boolean var24 = false;

         for (int var25 = var21; var25 <= var22; var25++) {
            for (int var26 = var19; var26 <= var20; var26++) {
               float var27 = var26 + 0.5F;
               float var28 = var25 + 0.5F;
               float var29 = ((var13 - var27) * (var17 - var28) - (var14 - var28) * (var16 - var27)) / var23;
               float var30 = ((var16 - var27) * (var11 - var28) - (var17 - var28) * (var10 - var27)) / var23;
               float var31 = 1.0F - var29 - var30;
               if (!(var29 < 0.0F) && !(var30 < 0.0F) && !(var31 < 0.0F)) {
                  var24 = true;
                  float var32 = var29 * var12 + var30 * var15 + var31 * var18;
                  int var33 = var25 * var4 + var26;
                  if (var9 == 0) {
                     if (var32 > var6[var33]) {
                        var6[var33] = var32;
                     }
                  } else if (var32 >= var6[var33] * 0.99999F && var7[var33] < 0) {
                     var7[var33] = var8;
                  }
               }
            }
         }

         return var24;
      } else {
         return false;
      }
   }

   public String mARsTzEMQh(int var1, int var2) {
      this.mkMWaOEwpH();
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 <= 4; var4++) {
         long var5 = CuwVFBfMMU.mREJRjUjvl(var4, var1, var2);
         CQcLIIrVsI.NNsjsQTzTG var7 = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(var5);
         var3.append(" L").append(var4).append(':');
         if (var7 == null) {
            var3.append("none");
         } else {
            boolean var8 = this.fJLOfySJkb.contains(var7);
            String var9 = "-";

            for (CYNTrjNFiB.NmvyZVNFcK var11 : this.fBeebfuJWF) {
               if (var11.fJseJgRfxO == var7) {
                  var9 = var11.fcXhaYzCXa ? "kept" : "occluded";
               }
            }

            int var12 = CuwVFBfMMU.widthBlocks(var4);
            var3.append(var7.ready() ? "built" : "unbuilt")
               .append(var8 ? ",cut" : "")
               .append(",cand=")
               .append(var9)
               .append(this.mMqSyUteZJ(CuwVFBfMMU.mawNzrERSG(var5), CuwVFBfMMU.mOVzPgZQHi(var5), var12, var7.minY, var7.maxY) ? ",inview" : ",outview")
               .append(this.mHNgpjcGXg(CuwVFBfMMU.mawNzrERSG(var5), CuwVFBfMMU.mOVzPgZQHi(var5), var12) ? ",vanillahides" : "");
         }
      }

      return var3.toString();
   }

   public long @Nullable [] drawnAt(int var1, int var2) {
      this.mkMWaOEwpH();
      long[] var3 = null;

      for (Object[] var5 : this.fDVgimECSG) {
         CQcLIIrVsI.NNsjsQTzTG var6 = (CQcLIIrVsI.NNsjsQTzTG)var5[0];
         int var7 = CuwVFBfMMU.miQpAOWzgo(var6.key);
         int var8 = CuwVFBfMMU.widthBlocks(var7);
         long var9 = CuwVFBfMMU.mawNzrERSG(var6.key);
         long var11 = CuwVFBfMMU.mOVzPgZQHi(var6.key);
         if (var1 >= var9 && var1 < var9 + var8 && var2 >= var11 && var2 < var11 + var8 && (var3 == null || var7 < var3[0])) {
            var3 = new long[]{var7, this.fnUgnXRooh - var6.builtAt};
         }
      }

      return var3;
   }

   public int mDsbTlVcyi(int var1, int var2) {
      this.mkMWaOEwpH();
      int var3 = Integer.MIN_VALUE;

      for (Object[] var5 : this.fDVgimECSG) {
         CQcLIIrVsI.NNsjsQTzTG var6 = (CQcLIIrVsI.NNsjsQTzTG)var5[0];
         int[] var7 = var6.debugQuads;
         if (var7 != null && var6.faceCounts != null) {
            int var8 = var6.faceCounts[0];

            for (int var9 = 0; var9 < var6.faceCounts[1]; var9++) {
               int var10 = (var8 + var9) * 4;
               int var11 = var7[var10 + 2];
               int var12 = 1 << (var11 >>> 27 & 31);
               int var13 = var7[var10];
               int var14 = var7[var10 + 1];
               int var15 = var13 + ((var11 >> 17 & 31) + 1) * var12;
               int var16 = var14 + ((var11 >> 22 & 31) + 1) * var12;
               if (var1 >= var13 && var1 < var15 && var2 >= var14 && var2 < var16) {
                  var3 = Math.max(var3, (var11 & 16383) - 4096);
               }
            }
         }
      }

      return var3;
   }

   public String mtTnGLlxvh() {
      this.mkMWaOEwpH();
      long var1 = 0L;
      long var3 = 0L;
      long var5 = 0L;

      for (Object[] var8 : this.fDVgimECSG) {
         CQcLIIrVsI.NNsjsQTzTG var9 = (CQcLIIrVsI.NNsjsQTzTG)var8[0];
         boolean[] var10 = (boolean[])var8[1];
         int[] var11 = var9.debugQuads;
         if (var11 != null) {
            int var12 = 0;

            for (int var13 = 0; var13 < 6; var13++) {
               int var14 = var9.faceCounts[var13];
               if (var10[var13]) {
                  for (int var15 = 0; var15 < var14; var15++) {
                     int var16 = (var12 + var15) * 4;
                     int var17 = var11[var16];
                     int var18 = var11[var16 + 1];
                     int var19 = var11[var16 + 2];
                     int var20 = (var19 & 16383) - 4096;
                     int var21 = var19 >> 14 & 7;
                     int var22 = (var19 >> 17 & 31) + 1;
                     int var23 = (var19 >> 22 & 31) + 1;
                     int var24 = 1 << (var19 >>> 27 & 31);
                     double var25 = var17;
                     double var27 = var20;
                     double var29 = var18;
                     double var31;
                     double var33;
                     double var35;
                     switch (var21) {
                        case 0:
                        case 1:
                           var31 = var17 + (double)var22 * var24;
                           var33 = var20;
                           var35 = var18 + (double)var23 * var24;
                           break;
                        case 2:
                        case 3:
                           var29 = var35 = var21 == 2 ? var18 : var18 + var24;
                           var31 = var17 + (double)var22 * var24;
                           var33 = var20 + var23;
                           break;
                        default:
                           var25 = var31 = var21 == 4 ? var17 : var17 + var24;
                           var35 = var18 + (double)var22 * var24;
                           var33 = var20 + var23;
                     }

                     var1++;

                     boolean var37 = switch (var21) {
                        case 0 -> this.fRQAQOBgln < var27;
                        case 1 -> this.fRQAQOBgln > var27;
                        case 2 -> this.ftqUAeHlcU < var29;
                        case 3 -> this.ftqUAeHlcU > var29;
                        case 4 -> this.fQuqlJHTjK < var25;
                        default -> this.fQuqlJHTjK > var25;
                     };
                     if (!var37) {
                        var5++;
                     } else if (!this.seen(
                        this.fXaQuFvHMo,
                        (float)(var25 - this.fQuqlJHTjK),
                        (float)(var27 - this.fRQAQOBgln),
                        (float)(var29 - this.ftqUAeHlcU),
                        (float)(var31 - this.fQuqlJHTjK),
                        (float)(var33 - this.fRQAQOBgln),
                        (float)(var35 - this.ftqUAeHlcU)
                     )) {
                        var3++;
                     }
                  }
               }

               var12 += var14;
            }
         }
      }

      return String.format(
         Locale.ROOT,
         "%,d drawn quads: %.1f%% face away, %.1f%% outside the view, %.1f%% left",
         var1,
         100.0 * var5 / Math.max(1L, var1),
         100.0 * var3 / Math.max(1L, var1),
         100.0 * (var1 - var5 - var3) / Math.max(1L, var1)
      );
   }

   private boolean mxObdsvgQU(double var1) {
      return var1 == this.fZyPzeJJvF || var1 >= this.fZyPzeJJvF * 0.98 && var1 <= this.fZyPzeJJvF * 1.1;
   }

   private boolean mISzyzhTlf(double var1, double var3, float var5) {
      return (var1 == this.fuoITCkyEM || Math.abs(var1 - this.fuoITCkyEM) < 8.0) && var3 == this.ftWTvPRIzn && var5 == this.fmVPQcsPYs;
   }

   private boolean mntyczijTp(double var1, double var3, double var5, double var7) {
      return Math.abs(var1 - this.fZzWnOyzFs) < var7 && Math.abs(var3 - this.fflWoJlueL) < var7 && Math.abs(var5 - this.fMFGuRNlfe) < var7;
   }

   private void mkIHYyYjvS(CQcLIIrVsI.NNsjsQTzTG var1, double var2, double var4, int var6) {
      double var7 = fHUSbRITVR > 0L ? this.fFIhIftfVK : this.fSeXBaFbju;
      int var9 = (this.fRQAQOBgln < var1.maxY + var7 ? 1 : 0)
         | (this.fRQAQOBgln > var1.minY - var7 ? 2 : 0)
         | (this.ftqUAeHlcU < var4 + var6 + var7 ? 4 : 0)
         | (this.ftqUAeHlcU > var4 - var7 ? 8 : 0)
         | (this.fQuqlJHTjK < var2 + var6 + var7 ? 16 : 0)
         | (this.fQuqlJHTjK > var2 - var7 ? 32 : 0);
      short var10 = 512;
      if (this.fQuqlJHTjK > var2 - var10
         && this.fQuqlJHTjK < var2 + var6 + var10
         && this.ftqUAeHlcU > var4 - var10
         && this.ftqUAeHlcU < var4 + var6 + var10
         && CvRHpTQXHG.bothSides(this.fQuqlJHTjK, this.fRQAQOBgln, this.ftqUAeHlcU)) {
         var9 = 63;
      }

      if (foixqshDCu) {
         boolean[] var11 = new boolean[6];

         for (int var12 = 0; var12 < 6; var12++) {
            var11[var12] = (var9 & 1 << var12) != 0;
         }

         this.fDVgimECSG.add(new Object[]{var1, var11});
      }

      CvRHpTQXHG.NbQyEZYGHw var19 = var1.opaque;

      for (int var20 = 0; var20 < 6; var20++) {
         if ((var9 & 1 << var20) != 0) {
            this.fOAVtvKtea[CuwVFBfMMU.miQpAOWzgo(var1.key)] += var1.faceCounts[var20];
            this.fvYqvhTbDg[var20] = this.fvYqvhTbDg[var20] + var1.faceCounts[var20];
         }
      }

      if (var1.runsMask != var9 || var1.runsOf != var19) {
         ArrayList var21 = new ArrayList(3);
         boolean var13 = this.fxuOvABloV.packedOpaque();
         int var14 = this.fxuOvABloV.opaqueUnits();
         int var15 = var19.offset();
         int var16 = var19.offset();

         for (int var17 = 0; var17 < 6; var17++) {
            var16 += var1.faceCounts[var17] * var14;
         }

         for (int var26 = 0; var26 < 6; var26++) {
            int var18 = var1.faceCounts[var26] * var14;
            if ((var9 & 1 << var26) != 0 && var18 > 0) {
               var21.add(
                  new CvRHpTQXHG.NbQyEZYGHw(
                     var19.arena(),
                     var15,
                     var18,
                     var1,
                     (int)var2,
                     (int)var4,
                     var6,
                     var1.minY,
                     var1.maxY,
                     var13 ? var16 : -1,
                     var26,
                     var1.cpuBoxes == null ? null : var1.cpuBoxes[var26],
                     var1.packY,
                     var1.solidCounts == null ? 0 : var1.solidCounts[var26] * var14
                  )
               );
            }

            var15 += var18;
            var16 += (var1.faceCounts[var26] + 64 - 1) / 64;
         }

         var1.runs = var21.toArray(new CvRHpTQXHG.NbQyEZYGHw[0]);
         var1.runsMask = var9;
         var1.runsOf = var19;
      }

      for (CvRHpTQXHG.NbQyEZYGHw var25 : var1.runs) {
         this.fXuJkLDQzJ.add(var25);
      }
   }

   private boolean mBYTXNThGA(double var1, double var3, int var5) {
      return var1 >= this.fFOBOBsVWo
         || var3 >= this.fEzUaMRJsa
         || var1 + var5 <= this.fNonpUepYj
         || var3 + var5 <= this.fWHyWqiitx
         || var1 >= this.fWpDFJNqwq
         || var3 >= this.fYgedEOgwm
         || var1 + var5 <= this.fFmkyjpKYr
         || var3 + var5 <= this.frUnpAuTxx;
   }

   private CQcLIIrVsI.@Nullable NNsjsQTzTG lookup(long var1, CQcLIIrVsI.@Nullable NNsjsQTzTG var3, int var4) {
      if (var3 != null) {
         CQcLIIrVsI.NNsjsQTzTG var5 = var3.children[var4];
         if (var5 != null && !var5.evicted) {
            return var5;
         }

         if (var5 == null && !var3.evicted) {
            return null;
         }
      }

      CQcLIIrVsI.NNsjsQTzTG var6 = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(var1);
      if (var3 != null && var6 != null) {
         var3.children[var4] = var6;
      }

      return var6;
   }

   private CQcLIIrVsI.NNsjsQTzTG mqeVklUVDd(long var1) {
      CQcLIIrVsI.NNsjsQTzTG var3 = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(var1);
      if (var3 == null) {
         long var4 = this.fLzkleymwG.remove(var1);
         if (var4 != this.fLzkleymwG.defaultReturnValue() && this.fnUgnXRooh - var4 < 60000L) {
            this.fiIhCRIlig++;
            this.fKkchEgvUu++;
         }

         var3 = new CQcLIIrVsI.NNsjsQTzTG(var1);
         var3.lastUsed = this.fnUgnXRooh;
         this.tiles.put(var1, var3);
         int var6 = CuwVFBfMMU.miQpAOWzgo(var1);
         if (var6 < 20) {
            CQcLIIrVsI.NNsjsQTzTG var7 = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(CuwVFBfMMU.mVnAwqLmcc(var1));
            if (var7 != null) {
               var7.children[CuwVFBfMMU.mQEEVpduUI(var1)] = var3;
            }
         }

         if (var6 > 0) {
            for (int var8 = 0; var8 < 4; var8++) {
               var3.children[var8] = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(CuwVFBfMMU.mVhXGKFCvb(var1, var8));
            }
         }
      }

      return var3;
   }

   public void mQvpYpOKGT(int var1) {
      if (!this.muqUNIHJWI(() -> this.mQvpYpOKGT(var1))) {
         this.ffOlhyxVOs = var1;
      }
   }

   private void mNcVpHBQBW(CQcLIIrVsI.NNsjsQTzTG var1, double var2) {
      this.mKbwsvPSfc(var1, var2, false);
   }

   private double waited(CQcLIIrVsI.@Nullable NNsjsQTzTG var1) {
      return fzhMdfwWYK && var1 != null && var1.askedSince != 0L && var1.state == 0 && (fOhPbSKHKM || !this.mOgQRdLQlY())
         ? Math.min(4.0, (this.fnUgnXRooh - var1.askedSince) / fHxjabRmsC)
         : 0.0;
   }

   private void mKbwsvPSfc(CQcLIIrVsI.NNsjsQTzTG var1, double var2, boolean var4) {
      if (this.walkingPart != null && !this.fManlzWDFe) {
         this.walkingPart.fdXolpCxLi.add(var1);
         this.walkingPart.fWzJGKpuld.add(var2);
      }

      boolean var5 = var1.dirty && var1.urgent;
      boolean var6 = !var1.dirty
         || (
            var5
               ? this.fnUgnXRooh - var1.builtAt >= mNyyiOhCde(CuwVFBfMMU.miQpAOWzgo(var1.key))
               : (
                  var4
                     ? this.fnUgnXRooh - var1.builtAt >= 15000L
                     : this.fuedGJcgIf - var1.dirtyAt > 120L
                        && this.fnUgnXRooh - var1.builtAt >= mZhPqxRdES(CuwVFBfMMU.miQpAOWzgo(var1.key))
                        && this.fnUgnXRooh - var1.chunkDirtyAt >= ffGCrRHGXO
                        && !this.mMeCjmIdRs(var1)
               )
         );
      boolean var7 = var1.built && var1.twoPass;
      boolean var8 = var7 && var1.unfinished && !var1.dirty && var1.state == 2;
      if (var7) {
         var2 += this.myjhUazWVX(var1);
      }

      if (var5) {
         var2--;
      }

      if (var1.state == 0) {
         if (var1.askedSince == 0L) {
            var1.askedSince = this.fnUgnXRooh;
         }

         var2 -= this.waited(var1);
      }

      if (var1.state == 1) {
         var1.runPriority = var2;
         var1.runPick = this.fLRfXshGRc;
      }

      if (var1.state != 1 && (var1.state == 0 || var1.dirty && var6 || var8) && !var1.failed && this.fnUgnXRooh >= var1.laterUntil) {
         if (var1.requestedFrame == this.fuedGJcgIf) {
            return;
         }

         if (var1.awaitsData && !this.fbiHwgyBzr.ready(var1.key, var2)) {
            this.fLVIXbBiJP++;
            this.fMFDVgKyjL = this.fnUgnXRooh;
            return;
         }

         if (var8 && this.ffyxnhURix.get() == 0 && (this.kept == null || var2 < this.kept.priority())) {
            if (this.kept != null) {
               this.kept.tile().requestedFrame = -1L;
            }

            var1.requestedFrame = this.fuedGJcgIf;
            this.kept = new CQcLIIrVsI.NPNKnYuRzR(var1, var2, true);
            return;
         }

         if (this.fedROoXWfm.size() < this.fgbyLoOUJs) {
            var1.requestedFrame = this.fuedGJcgIf;
            this.fedROoXWfm.add(new CQcLIIrVsI.NPNKnYuRzR(var1, var2, var7));
         } else if (!this.fedROoXWfm.isEmpty() && var2 < this.fedROoXWfm.peek().priority()) {
            this.fedROoXWfm.poll().tile().requestedFrame = -1L;
            var1.requestedFrame = this.fuedGJcgIf;
            this.fedROoXWfm.add(new CQcLIIrVsI.NPNKnYuRzR(var1, var2, var7));
         }
      }
   }

   private int mYZOGgprGc() {
      return Math.max(1, this.threads / 2);
   }

   private ThreadPoolExecutor moktonSOOS() {
      ThreadPoolExecutor var1 = this.fElayvSNQY;
      if (var1 == null) {
         synchronized (this) {
            var1 = this.fElayvSNQY;
            if (var1 == null) {
               AtomicInteger var3 = new AtomicInteger();
               int var4 = this.mYZOGgprGc();
               var1 = new ThreadPoolExecutor(var4, var4, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue<>(), var1x -> {
                  CPxCaHxYRh.NaCcynlvid var2 = new CPxCaHxYRh.NaCcynlvid(var1x, "SGVulkanite far worker #" + var3.incrementAndGet());
                  var2.setDaemon(true);
                  var2.setPriority(2);
                  return var2;
               });
               this.fElayvSNQY = var1;
            }
         }
      }

      return var1;
   }

   public void mkErvSXOTH() {
      ThreadPoolExecutor var1 = this.fElayvSNQY;
      if (var1 != null) {
         var1.shutdownNow();
      }
   }

   private boolean mCzOSojPFS(CQcLIIrVsI.NPNKnYuRzR var1, boolean var2, boolean var3) {
      CQcLIIrVsI.NNsjsQTzTG var4 = var1.tile();
      if (var1.finish()) {
         this.ffyxnhURix.incrementAndGet();
         this.fRTMzzzeVJ.add(var4.key);
      }

      boolean var5 = var1.finish();
      boolean var6 = !var4.built;
      boolean var7 = var4.built ? var4.seenOnScreen : var4.askedSeen;
      if (fcETjCacPb != Integer.MIN_VALUE) {
         int var8 = var1.finish() ? 0 : (var6 ? 2 : 1);
         fnRvPrHnfs.incrementAndGet(CuwVFBfMMU.miQpAOWzgo(var4.key) * 6 + var8 * 2 + (var4.seenOnScreen ? 1 : 0));
      }

      if (var6) {
         this.fMFDVgKyjL = this.fnUgnXRooh;
         this.fDrRPIzbkV.incrementAndGet();
      }

      int var22 = ++var4.version;
      int var9 = !var4.built ? 0 : (var4.dirty ? (var4.dirtyWhy == 0 ? 128 : var4.dirtyWhy) : (var4.unfinished ? 64 : 128));
      var4.dirtyWhy = 0;
      int var10 = var4.state;
      var4.queuedAt = this.fnUgnXRooh;
      long var11 = this.fnUgnXRooh;
      var4.state = 1;
      var4.dirty = false;
      var4.urgent = false;
      var4.awaitsData = false;
      long var13 = var4.key;
      this.fbPRpXGjfu.accept(var13);
      this.fWBdecmoiS.incrementAndGet();
      if (var2) {
         this.fzijkDyzYj.incrementAndGet();
      }

      try {
         var4.runPriority = var1.priority();
         var4.runPick = this.fLRfXshGRc;
         Runnable var15 = () -> {
            if (var2) {
               CPxCaHxYRh.mdZuKnhyWY(CuwVFBfMMU.miQpAOWzgo(var13));
            }

            CNBtxeUJKp.NGTdjjJhPb var13x = null;
            boolean[] var14 = fCSVBdezNs.get();
            var14[0] = var3;
            var14[1] = false;
            var14[2] = false;

            try {
               HeapGate.await();
               FrameGate.await();
               long var15x = this.fgpSKDIUNw;
               if (var15x > var11 && this.fBQZoxBsjq >= var15x && var4.onScreenAt < var15x && this.fxpSdkgPqP) {
                  this.ffPrWnEBTt.incrementAndGet();
                  var13x = feMvEBnjee;
               } else {
                  long var17x = System.nanoTime();
                  var13x = this.fhNNUMpeCa.apply(var13);
                  int var19 = CuwVFBfMMU.miQpAOWzgo(var13) * 6 + (var3 ? 0 : (var6 ? 2 : 1)) * 2 + (var7 ? 1 : 0);
                  fmfrvlPfwG.addAndGet(var19, System.nanoTime() - var17x);
                  faEuETawsr.incrementAndGet(var19);
               }
            } finally {
               if (var13x == null) {
                  var13x = new CNBtxeUJKp.NGTdjjJhPb(
                     var13, new int[0], new int[6], new int[0], 0, this.fdRCRBHbdf, this.fdRCRBHbdf, Integer.MIN_VALUE, new byte[0], 0, CNBtxeUJKp.fPTbleWiwS
                  );
               }

               boolean var21x = var14[1];
               boolean var22x = var14[2];
               var14[0] = true;
               var14[1] = false;
               var14[2] = false;
               if (var5) {
                  this.ffyxnhURix.decrementAndGet();
                  this.fRTMzzzeVJ.remove(var13);
               }

               this.fezEWEYRsa.incrementAndGet();
               this.done
                  .add(
                     new CQcLIIrVsI.NHdPHncqVv(
                        var13x, var22, var4, var21x, var22x, var9, var13x != feMvEBnjee && var13x != fEfEaPAZGp ? mYEcEevekS(var13x) : 0L
                     )
                  );
               if (var2) {
                  this.fzijkDyzYj.decrementAndGet();
               }

               this.fWBdecmoiS.decrementAndGet();
               if (var6) {
                  this.fDrRPIzbkV.decrementAndGet();
               }
            }
         };
         ExecutorService var16 = var2 ? this.moktonSOOS() : this.fkClbCkRhJ;
         if (fOhPbSKHKM) {
            var16.execute(var15);
         } else {
            CQcLIIrVsI.NhIrwacGZv var17 = var2 ? this.fFVSuknXZw : this.fFNexTPcEu;
            CQcLIIrVsI.NhIrwacGZv.NDKeFIuGdP var18 = new CQcLIIrVsI.NhIrwacGZv.NDKeFIuGdP(var4, var15);
            var17.mekYtxeQvR(var18);

            try {
               var16.execute(var17::mRVBlSigyY);
            } catch (RejectedExecutionException var20) {
               var17.mTfRDAJUTR(var18);
               throw var20;
            }
         }

         return true;
      } catch (RejectedExecutionException var21) {
         if (var2) {
            this.fzijkDyzYj.decrementAndGet();
         }

         this.fWBdecmoiS.decrementAndGet();
         if (var5) {
            this.ffyxnhURix.decrementAndGet();
            this.fRTMzzzeVJ.remove(var13);
         }

         if (var6) {
            this.fDrRPIzbkV.decrementAndGet();
         }

         var4.state = var10;
         return false;
      }
   }

   private void mHZTwokiFO() {
      if (this.fWBdecmoiS.get() > this.ffyxnhURix.get()) {
         this.fUBPhwnBYS = this.fnUgnXRooh;
      }

      int var1 = this.fzijkDyzYj.get();
      int var2 = this.ffOlhyxVOs - (this.fWBdecmoiS.get() - var1) - this.fezEWEYRsa.get();
      int var3 = CPxCaHxYRh.on() ? this.mYZOGgprGc() * 3 - var1 : 0;
      CQcLIIrVsI.NPNKnYuRzR var4 = this.kept;
      this.kept = null;
      if (var4 != null && this.ffyxnhURix.get() == 0 && var4.tile().state != 1) {
         CQcLIIrVsI.NNsjsQTzTG var5 = var4.tile();
         this.mCzOSojPFS(var4, CPxCaHxYRh.mtaDqSbCvb(CuwVFBfMMU.miQpAOWzgo(var5.key)), true);
      }

      if (!fOhPbSKHKM && this.fedROoXWfm.isEmpty()) {
         this.fkKeUPNASr = new CQcLIIrVsI.NPNKnYuRzR[0];
      } else if (!fOhPbSKHKM || (var2 > 0 || var3 > 0) && !this.fedROoXWfm.isEmpty()) {
         CQcLIIrVsI.NPNKnYuRzR[] var14 = this.fedROoXWfm.toArray(new CQcLIIrVsI.NPNKnYuRzR[0]);
         Arrays.sort(var14, (var0, var1x) -> Double.compare(var0.priority(), var1x.priority()));

         for (CQcLIIrVsI.NPNKnYuRzR var9 : var14) {
            if (!var9.finish()) {
               this.fUBPhwnBYS = this.fnUgnXRooh;
               break;
            }
         }

         if (!fOhPbSKHKM) {
            this.fkKeUPNASr = var14;
            this.mzcUeIAkRU(var2, var3);
         } else {
            int var15 = this.mDUqIUNBTT();

            for (CQcLIIrVsI.NPNKnYuRzR var10 : var14) {
               if (var2 <= 0 && var3 <= 0) {
                  break;
               }

               CQcLIIrVsI.NNsjsQTzTG var11 = var10.tile();
               if (var11.state != 1) {
                  boolean var12 = CPxCaHxYRh.mtaDqSbCvb(CuwVFBfMMU.miQpAOWzgo(var11.key));
                  if (var12 ? var3-- > 0 : var2-- > 0) {
                     boolean var13 = var10.finish() || fHyGEpywPn;
                     if (var10.finish() && (this.ffyxnhURix.get() >= var15 || fEKMxibpEY >= 0 && this.mrAtAxtKKn(var11.key))) {
                        if (var12) {
                           var3++;
                        } else {
                           var2++;
                        }
                     } else if (!this.mCzOSojPFS(var10, var12, var13)) {
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private void mvFYueGZVI() {
      if (!fOhPbSKHKM && this.fkKeUPNASr.length != 0) {
         int var1 = this.fzijkDyzYj.get();
         int var2 = this.ffOlhyxVOs - (this.fWBdecmoiS.get() - var1) - this.fezEWEYRsa.get();
         int var3 = CPxCaHxYRh.on() ? this.mYZOGgprGc() * 3 - var1 : 0;
         if (var2 > 0 || var3 > 0) {
            this.mzcUeIAkRU(var2, var3);
         }
      }
   }

   private void mzcUeIAkRU(int var1, int var2) {
      int var3 = this.mDUqIUNBTT();
      CQcLIIrVsI.NPNKnYuRzR[] var4 = this.fkKeUPNASr;
      boolean var5 = false;

      for (int var6 = 0; var6 < var4.length; var6++) {
         CQcLIIrVsI.NPNKnYuRzR var7 = var4[var6];
         if (var7 != null) {
            if (var1 <= 0 && var2 <= 0) {
               var5 = true;
               break;
            }

            CQcLIIrVsI.NNsjsQTzTG var8 = var7.tile();
            if (!var8.evicted
               && var8.state != 1
               && var8.requestedFrame != -1L
               && this.tiles.get(var8.key) == var8
               && (var7.finish() ? var8.unfinished && var8.state == 2 : var8.state != 2 || var8.dirty)) {
               boolean var9 = CPxCaHxYRh.mtaDqSbCvb(CuwVFBfMMU.miQpAOWzgo(var8.key));
               if (var9 ? var2 > 0 : var1 > 0) {
                  boolean var10 = var7.finish() || fHyGEpywPn;
                  if (!var7.finish() || this.ffyxnhURix.get() < var3 && (fEKMxibpEY < 0 || !this.mrAtAxtKKn(var8.key))) {
                     var4[var6] = null;
                     if (!this.mCzOSojPFS(var7, var9, var10)) {
                        return;
                     }

                     if (var9) {
                        var2--;
                     } else {
                        var1--;
                     }
                  } else {
                     var5 = true;
                  }
               } else {
                  var5 = true;
               }
            } else {
               var4[var6] = null;
            }
         }
      }

      if (!var5) {
         this.fkKeUPNASr = new CQcLIIrVsI.NPNKnYuRzR[0];
      }
   }

   private void mPFXGETyyN(long var1) {
      long var3 = 0L;
      long var5 = System.nanoTime();

      CQcLIIrVsI.NHdPHncqVv var7;
      while (var3 < var1 && System.nanoTime() - var5 < 1500000L && (var7 = this.done.poll()) != null) {
         this.fezEWEYRsa.decrementAndGet();
         CNBtxeUJKp.NGTdjjJhPb var8 = var7.result();
         if (var8 != feMvEBnjee && var8 != fEfEaPAZGp) {
            CQcLIIrVsI.NNsjsQTzTG var19 = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(var8.key());
            if (var19 != null && var19.version == var7.version()) {
               this.fEzNGTJkxM++;
               if (!var19.built && this.fVOaYTsaTq.size() < 100000) {
                  this.fVOaYTsaTq.add((System.nanoTime() - var19.wantedAt) / 1000000.0);
               }

               long var10 = var7.hash();
               boolean var12 = var19.built && var19.meshHash == var10 && !var19.evicted;
               if (var19.built) {
                  boolean var13 = var19.drawnPick == this.frNEMirXVy;

                  for (int var14 = 0; var14 < 8; var14++) {
                     if ((var7.why() >> var14 & 1) != 0) {
                        this.fPzqojuHpd[var14]++;
                        this.fBaGfqURUk[var14] = this.fBaGfqURUk[var14] + (var12 ? 1L : 0L);
                        this.fsbXCTvVrX[var14] = this.fsbXCTvVrX[var14] + (var13 ? 1L : 0L);
                     }
                  }

                  if (this.fkSedwRxRJ < fTphpsxAzH) {
                     this.fkSedwRxRJ++;
                     StringBuilder var21 = new StringBuilder();

                     for (int var15 = 0; var15 < 8; var15++) {
                        if ((var7.why() >> var15 & 1) != 0) {
                           var21.append(var21.isEmpty() ? "" : "+").append(fPBfANhXOJ[var15]);
                        }
                     }

                     SGVulkanite.LOGGER
                        .info(
                           "SGVK D0133 {} {} {} {} {} {} {} {} {} {}",
                           new Object[]{
                              CuwVFBfMMU.miQpAOWzgo(var19.key),
                              CuwVFBfMMU.mawNzrERSG(var19.key),
                              CuwVFBfMMU.mOVzPgZQHi(var19.key),
                              var21,
                              var12,
                              var13,
                              var19.unfinished,
                              var7.unfinished(),
                              var8.opaque().length,
                              var8.models().length
                           }
                        );
                  }
               }

               if (var12 && fDgbapOiEM) {
                  this.fiscUxiVHH++;
                  var19.twoPass = var7.twoPass();
                  if (var19.unfinished && !var7.unfinished()) {
                     this.fMbVcdHzUS++;
                  }

                  var19.unfinished = var7.unfinished();
                  var19.state = 2;
                  var19.askedSince = 0L;
                  var19.builtAt = this.fnUgnXRooh;
                  var19.builtFrom = var19.queuedAt;
               } else {
                  var19.meshHash = var10;
                  boolean var20 = fZPuYoozje && var19.built && var19.opaque != null && var19.drawnPick == this.frNEMirXVy;
                  boolean var22 = var20 && fZzfIBDDSe && this.mMWMwtdcuK(var19);
                  boolean var23 = var20 && !var22 && this.fvmyZuzpLZ.size() < 64;
                  if (var23) {
                     this.fvmyZuzpLZ.add(new CQcLIIrVsI.NknquoIBOq(var19, var19.opaque, this.mrHQZlLRRX(var19), this.fnUgnXRooh + 400L + 50L));
                  } else {
                     this.fxuOvABloV.release(var19.opaque);
                  }

                  this.fxuOvABloV.release(var19.translucent);
                  this.fxuOvABloV.release(var19.models);
                  var19.models = null;
                  if (var19.drawnPick == this.frNEMirXVy) {
                     this.fGvtjVWqRX = true;
                  }

                  var19.opaque = null;
                  var19.translucent = null;
                  var19.translucentUnder = null;
                  var19.translucentTop = null;
                  if (var23) {
                     this.fCEBWdWpKz++;
                     var19.swapStart = this.fnUgnXRooh;
                     this.fGvtjVWqRX = true;
                  }

                  if (var22) {
                     this.fGvtjVWqRX = true;
                  }

                  if (var8.isEmpty()) {
                     this.fxuOvABloV.removeBiomes(var19.key);
                  } else {
                     this.fxuOvABloV.putBiomes(var19.key, var8.biomes());
                     this.fxuOvABloV.putLight(var19.key, var8.light());
                     int[] var16 = var8.opaque();
                     var19.solidCounts = null;
                     if (this.fxuOvABloV.wantsCpuBoxes() && var16.length > 0 && this.fxuOvABloV.cutsKnown()) {
                        int[] var17 = new int[6];
                        var16 = Quads.solidFirst(var16, var8.faceCounts(), this.fxuOvABloV::cuts, var17);
                        var19.solidCounts = var17;
                     }

                     var19.opaque = this.fxuOvABloV.upload(var16);
                     var19.faceCounts = var8.faceCounts();
                     var19.packY = var8.packY();
                     var19.cpuBoxes = this.fxuOvABloV.wantsCpuBoxes() && var19.opaque != null ? Quads.fullGroupBoxes(var16, var8.faceCounts()) : null;
                     var19.debugQuads = !foixqshDCu
                        ? null
                        : (
                           this.fxuOvABloV.packedOpaque()
                              ? Quads.expand(
                                 Arrays.copyOf(var8.opaque(), Arrays.stream(var8.faceCounts()).sum() * 2),
                                 CuwVFBfMMU.mawNzrERSG(var19.key),
                                 CuwVFBfMMU.mOVzPgZQHi(var19.key),
                                 CuwVFBfMMU.miQpAOWzgo(var19.key),
                                 var8.packY()
                              )
                              : var8.opaque()
                        );
                     var19.groundMin = var8.groundMin();
                     var19.translucent = this.fxuOvABloV.upload(var8.translucent());
                     var19.models = this.fxuOvABloV.upload(var8.models(), 4);
                     var19.modelBins = var19.models == null ? null : CNBtxeUJKp.modelBins(var8.models());
                     var19.modelMinY = var8.minY();
                     var19.modelMaxY = var8.maxY();
                     var19.translucentUnder = null;
                     var19.translucentTop = var19.translucent;
                     if (var19.translucent != null && var8.translucentUnder() > 0) {
                        int var24 = var8.translucentUnder() * 2;
                        CvRHpTQXHG.NbQyEZYGHw var18 = var19.translucent;
                        var19.translucentUnder = new CvRHpTQXHG.NbQyEZYGHw(var18.arena(), var18.offset(), var24);
                        var19.translucentTop = var18.count() > var24
                           ? new CvRHpTQXHG.NbQyEZYGHw(var18.arena(), var18.offset() + var24, var18.count() - var24)
                           : null;
                     }

                     boolean var25 = var19.opaque == null && var8.opaque().length > 0
                        || var19.translucent == null && var8.translucent().length > 0
                        || var19.models == null && var8.models().length > 0;
                     if (var25) {
                        this.fxuOvABloV.release(var19.opaque);
                        this.fxuOvABloV.release(var19.translucent);
                        this.fxuOvABloV.release(var19.models);
                        var19.models = null;
                        var19.opaque = null;
                        var19.translucent = null;
                        var19.translucentUnder = null;
                        var19.translucentTop = null;
                        this.fxuOvABloV.removeBiomes(var19.key);
                        var19.state = 0;
                        var19.built = false;
                        var19.failed = true;
                        this.fhQXqqimIA = true;
                        var19.meshHash = 0L;
                        continue;
                     }

                     var3 += (var8.opaque().length + var8.translucent().length + var8.models().length) * 4L;
                     this.fcDuQlqUVD = this.fcDuQlqUVD + (var8.opaque().length + var8.translucent().length + var8.models().length) * 4L;
                     this.fLXaRAGWgd++;
                  }

                  var19.minY = var8.minY();
                  var19.maxY = var8.maxY();
                  var19.twoPass = var7.twoPass();
                  if (var19.unfinished && !var7.unfinished()) {
                     this.fMbVcdHzUS++;
                  }

                  var19.unfinished = var7.unfinished();
                  var19.state = 2;
                  var19.askedSince = 0L;
                  this.mdMsqeDxJC(var19.key);
                  var19.built = true;
                  var19.builtAt = this.fnUgnXRooh;
                  var19.builtFrom = var19.queuedAt;
                  this.fmZBuryrcv++;
               }
            } else {
               this.fjrtVfbUNg++;
            }
         } else {
            CQcLIIrVsI.NNsjsQTzTG var9 = var7.tile();
            if (var9.version == var7.version() && !var9.evicted) {
               var9.state = var9.built ? 2 : 0;
               var9.dirty = var9.dirty | var9.built;
               var9.dirtyWhy = var9.dirtyWhy | (var9.built ? var7.why() : 0);
               var9.awaitsData = var8 == fEfEaPAZGp;
               var9.laterUntil = var9.awaitsData ? 0L : this.fnUgnXRooh + 250L;
            }
         }
      }
   }

   private static int mnhsDTlMQf(long var0) {
      long var2 = Math.max(1L, var0);
      int var4 = 63 - Long.numberOfLeadingZeros(var2);
      int var5 = var4 < 2 ? 0 : (int)(var2 >> var4 - 2 & 3L);
      return Math.min(255, var4 * 4 + var5);
   }

   private void mUeUKpnsSp() {
      boolean var1 = false;
      long var2 = this.fxuOvABloV.budgetBytes();
      long var4 = this.fxuOvABloV.usedBytes();
      int var6 = this.fxuOvABloV.biomeGridCount();
      boolean var7 = this.fhQXqqimIA || this.fGyFbfyoxL.isEmpty() && (var4 > 0.75 * var2 || var6 > 0.85 * this.fxuOvABloV.biomeGridSlots());
      this.fRnppxTDfZ.clear();
      this.fDBFfcsIUD = fGEuSeALsJ && this.mOgQRdLQlY();
      ObjectIterator var8 = this.tiles.values().iterator();

      while (var8.hasNext()) {
         CQcLIIrVsI.NNsjsQTzTG var9 = (CQcLIIrVsI.NNsjsQTzTG)var8.next();
         if (var9.failed) {
            var1 = true;
         }

         if (var9.state != 1) {
            long var10 = this.fadPDfnECN - var9.lastUsed;
            boolean var12 = !var9.built && var9.opaque == null && var9.translucent == null && var9.models == null;
            if (var12 && var10 > 2000L
               || this.fhQXqqimIA && var10 > 250L
               || var9.zoomOnly && var10 > fovqIGbhbx
               || ffDljZRCxw > 0L && var10 > ffDljZRCxw && !this.fDBFfcsIUD) {
               if (!var9.dropQueued) {
                  var9.dropQueued = true;
                  this.fDXacuwzJG.add(var9);
               }
            } else if (var7 && var10 > 1000L) {
               this.fRnppxTDfZ.add(var9);
            }
         }
      }

      if (var7 && !this.fRnppxTDfZ.isEmpty()) {
         Arrays.fill(this.fIlvBeLpYE, 0L);
         Arrays.fill(this.fhZFiFJBRr, 0);

         for (CQcLIIrVsI.NNsjsQTzTG var23 : this.fRnppxTDfZ) {
            int var11 = mnhsDTlMQf(this.fadPDfnECN - var23.lastUsed);
            this.fIlvBeLpYE[var11] = this.fIlvBeLpYE[var11]
               + this.fxuOvABloV.bytesOf(var23.opaque)
               + this.fxuOvABloV.bytesOf(var23.translucent)
               + this.fxuOvABloV.bytesOf(var23.models);
            this.fhZFiFJBRr[var11]++;
         }

         long var21 = Math.max(0L, var4 - (long)(0.65 * var2));
         int var25 = Math.max(0, var6 - (int)(0.75 * this.fxuOvABloV.biomeGridSlots()));
         int var26 = 255;
         long var13 = 0L;

         for (int var15 = 0; var26 > 0 && (var13 < var21 || var15 < var25); var26--) {
            var13 += this.fIlvBeLpYE[var26];
            var15 += this.fhZFiFJBRr[var26];
            if (var13 >= var21 && var15 >= var25) {
               break;
            }
         }

         for (int var16 = 0; var16 < 2; var16++) {
            for (CQcLIIrVsI.NNsjsQTzTG var18 : this.fRnppxTDfZ) {
               int var19 = mnhsDTlMQf(this.fadPDfnECN - var18.lastUsed);
               if (var16 == 0 ? var19 > var26 : var19 == var26) {
                  this.fGyFbfyoxL.add(var18);
               }
            }
         }

         this.fufWAVxzFJ = var21;
         this.fNiRaDhTuX = var25;
         this.fRnppxTDfZ.clear();
      }

      if (var1) {
         ObjectIterator var22 = this.tiles.values().iterator();

         while (var22.hasNext()) {
            CQcLIIrVsI.NNsjsQTzTG var24 = (CQcLIIrVsI.NNsjsQTzTG)var22.next();
            var24.failed = false;
         }
      }

      if (this.fhQXqqimIA) {
         this.mhxPlOwoXa(Long.MAX_VALUE);
         this.mQhqcwTGsY(Long.MAX_VALUE);
      }

      this.fhQXqqimIA = false;
   }

   private void mFTnxMvuUf() {
      this.mhxPlOwoXa(fMyBEHNqiG);
      this.mQhqcwTGsY(feilZpWMgE);
   }

   private void mhxPlOwoXa(long var1) {
      if (!this.fDXacuwzJG.isEmpty()) {
         long var3 = System.nanoTime();
         long var5 = CvRHpTQXHG.biomeShiftSteps();
         long var7 = System.nanoTime() + var1;
         int var9 = 0;

         while (!this.fDXacuwzJG.isEmpty()) {
            CQcLIIrVsI.NNsjsQTzTG var10 = this.fDXacuwzJG.poll();
            var10.dropQueued = false;
            if (this.tiles.get(var10.key) == var10 && var10.state != 1) {
               long var11 = this.fadPDfnECN - var10.lastUsed;
               boolean var13 = !var10.built && var10.opaque == null && var10.translucent == null && var10.models == null;
               if (var13 && var11 > 2000L
                  || var11 > 250L && this.fhQXqqimIA
                  || var10.zoomOnly && var11 > fovqIGbhbx
                  || ffDljZRCxw > 0L && var11 > ffDljZRCxw && !this.fDBFfcsIUD) {
                  this.mjJpZpskcm(var10);
                  this.tiles.remove(var10.key);
                  this.fclfUJfzOC++;
                  if ((++var9 & 1) == 0 && System.nanoTime() > var7) {
                     break;
                  }
               }
            }
         }

         long var14 = System.nanoTime() - var3;
         if (var14 > 1000000L && CgSeqsqFPP.on) {
            SGVulkanite.LOGGER
               .info(
                  String.format(
                     Locale.ROOT,
                     "[perf] dropped %d unused tiles in %.1f ms, %d biome table steps, %d left",
                     var9,
                     var14 / 1000000.0,
                     CvRHpTQXHG.biomeShiftSteps() - var5,
                     this.fDXacuwzJG.size()
                  )
               );
         }
      }
   }

   private void mQhqcwTGsY(long var1) {
      if (!this.fGyFbfyoxL.isEmpty()) {
         long var3 = System.nanoTime() + var1;
         int var5 = 0;

         while (!this.fGyFbfyoxL.isEmpty()) {
            if (this.fufWAVxzFJ <= 0L && this.fNiRaDhTuX <= 0) {
               this.fGyFbfyoxL.clear();
               break;
            }

            CQcLIIrVsI.NNsjsQTzTG var6 = this.fGyFbfyoxL.poll();
            if (this.tiles.get(var6.key) == var6 && var6.state != 1 && this.fadPDfnECN - var6.lastUsed > 1000L) {
               this.fufWAVxzFJ = this.fufWAVxzFJ
                  - (this.fxuOvABloV.bytesOf(var6.opaque) + this.fxuOvABloV.bytesOf(var6.translucent) + this.fxuOvABloV.bytesOf(var6.models));
               this.fNiRaDhTuX--;
               this.mjJpZpskcm(var6);
               this.tiles.remove(var6.key);
               if ((++var5 & 7) == 0 && System.nanoTime() > var3) {
                  break;
               }
            }
         }
      }
   }

   private void mjJpZpskcm(CQcLIIrVsI.NNsjsQTzTG var1) {
      this.fxuOvABloV.release(var1.opaque);
      this.fxuOvABloV.release(var1.translucent);
      this.fxuOvABloV.release(var1.models);
      var1.models = null;
      this.fxuOvABloV.removeBiomes(var1.key);
      var1.cpuBoxes = null;
      var1.solidCounts = null;
      var1.meshHash = 0L;
      var1.evicted = true;
      this.mdMsqeDxJC(var1.key);
      if (var1.built) {
         if (this.fLzkleymwG.size() > 200000) {
            this.fLzkleymwG.clear();
         }

         this.fLzkleymwG.put(var1.key, this.fnUgnXRooh);
         this.fCvHfuoJNA++;
         this.fdsrHfNjQy++;
      }

      var1.opaque = null;
      var1.translucent = null;
      var1.translucentUnder = null;
      var1.translucentTop = null;
      var1.built = false;
   }

   public void mLouWlVkOw() {
      if (!this.muqUNIHJWI(() -> this.mLouWlVkOw())) {
         ObjectIterator var1 = this.tiles.values().iterator();

         while (var1.hasNext()) {
            CQcLIIrVsI.NNsjsQTzTG var2 = (CQcLIIrVsI.NNsjsQTzTG)var1.next();
            if (var2.state != 0) {
               var2.dirty = true;
               var2.dirtyWhy |= 1;
               var2.dirtyAt = this.fuedGJcgIf;
            }
         }
      }
   }

   public void mrcpHCpGEg(long var1) {
      if (!this.muqUNIHJWI(() -> this.mrcpHCpGEg(var1))) {
         CQcLIIrVsI.NNsjsQTzTG var3 = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(var1);
         if (var3 != null && var3.state != 0) {
            var3.dirty = true;
            var3.dirtyWhy |= 2;
            var3.dirtyAt = this.fuedGJcgIf;
         }
      }
   }

   public int[] mufHJEwohs(double var1, double var3, double var5, double var7) {
      this.mkMWaOEwpH();
      int var9 = 0;
      byte var10 = 0;
      byte var11 = 0;
      ObjectIterator var12 = this.tiles.values().iterator();

      while (var12.hasNext()) {
         CQcLIIrVsI.NNsjsQTzTG var13 = (CQcLIIrVsI.NNsjsQTzTG)var12.next();
         if (var13.built && !var13.evicted) {
            int var14 = CuwVFBfMMU.widthBlocks(CuwVFBfMMU.miQpAOWzgo(var13.key));
            double var15 = CuwVFBfMMU.mawNzrERSG(var13.key);
            double var17 = CuwVFBfMMU.mOVzPgZQHi(var13.key);
            if (var15 < var5 && var17 < var7 && var15 + var14 > var1 && var17 + var14 > var3) {
               var9++;
               var10 += var13.dirty ? 1 : 0;
               var11 += var13.dirty && var13.drawnPick == this.frNEMirXVy ? 1 : 0;
            }
         }
      }

      return new int[]{var9, var10, var11, this.fYEZDugKik};
   }

   public int[] muSibsiJnE(int var1, int var2, long var3) {
      this.mkMWaOEwpH();
      int var5 = 0;
      byte var6 = 0;
      ObjectIterator var7 = this.tiles.values().iterator();

      while (var7.hasNext()) {
         CQcLIIrVsI.NNsjsQTzTG var8 = (CQcLIIrVsI.NNsjsQTzTG)var7.next();
         if (var8.built && !var8.evicted && var8.drawnPick == this.frNEMirXVy) {
            int var9 = CuwVFBfMMU.widthBlocks(CuwVFBfMMU.miQpAOWzgo(var8.key));
            int var10 = CuwVFBfMMU.mawNzrERSG(var8.key);
            int var11 = CuwVFBfMMU.mOVzPgZQHi(var8.key);
            if (var1 >= var10 && var1 < var10 + var9 && var2 >= var11 && var2 < var11 + var9) {
               var5++;
               var6 += var8.builtFrom < var3 ? 1 : 0;
            }
         }
      }

      return new int[]{var5, var6};
   }

   public int mBCDoLOEIO(double var1, double var3, double var5, double var7) {
      this.mkMWaOEwpH();
      int var9 = 0;
      ObjectIterator var10 = this.tiles.values().iterator();

      while (var10.hasNext()) {
         CQcLIIrVsI.NNsjsQTzTG var11 = (CQcLIIrVsI.NNsjsQTzTG)var10.next();
         if (var11.built && !var11.evicted && (var11.opaque != null || var11.translucent != null || var11.models != null)) {
            int var12 = CuwVFBfMMU.widthBlocks(CuwVFBfMMU.miQpAOWzgo(var11.key));
            double var13 = CuwVFBfMMU.mawNzrERSG(var11.key);
            double var15 = CuwVFBfMMU.mOVzPgZQHi(var11.key);
            if (var13 < var1 || var15 < var3 || var13 + var12 > var5 || var15 + var12 > var7) {
               var9++;
            }
         }
      }

      return var9;
   }

   public static String mXVhBVGEyQ() {
      StringBuilder var0 = new StringBuilder();
      String[] var1 = new String[]{"finish", "rebuild", "new"};

      for (int var2 = 0; var2 < faEuETawsr.length(); var2++) {
         long var3 = faEuETawsr.getAndSet(var2, 0L);
         long var5 = fmfrvlPfwG.getAndSet(var2, 0L);
         if (var3 > 0L) {
            var0.append(String.format(Locale.ROOT, " L%d %s %s: %d, %.1f s;", var2 / 6, var1[var2 % 6 / 2], var2 % 2 == 1 ? "seen" : "off", var3, var5 / 1.0E9));
         }
      }

      return var0.toString();
   }

   public String mdDOIhOcVG() {
      this.mkMWaOEwpH();
      int[] var1 = new int[21];
      ObjectIterator var2 = this.tiles.values().iterator();

      while (var2.hasNext()) {
         CQcLIIrVsI.NNsjsQTzTG var3 = (CQcLIIrVsI.NNsjsQTzTG)var2.next();
         if (var3.built) {
            var1[CuwVFBfMMU.miQpAOWzgo(var3.key)]++;
         }
      }

      StringBuilder var4 = new StringBuilder("tiles");

      for (int var5 = 0; var5 < var1.length; var5++) {
         if (var1[var5] > 0) {
            var4.append(' ').append(var5).append(':').append(var1[var5]);
         }
      }

      return var4.toString();
   }

   public void mIRyQtDhps(int var1, int var2) {
      this.mBmSyzEWRE(var1, var2, 20);
   }

   public void mpXFGmsOlO(int var1, int var2, int var3, int var4, int var5) {
      this.mgpsehkbsq(var1, var2, var3, var4, false, var5);
   }

   public long mCIRaeYPkE(int var1, int var2, int var3) {
      this.mkMWaOEwpH();
      CQcLIIrVsI.NNsjsQTzTG var4 = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(CuwVFBfMMU.mREJRjUjvl(var1, var2, var3));
      return var4 != null && var4.state == 2 ? var4.builtAt : -1L;
   }

   public long mXuNwIBwFE(int var1, int var2, int var3) {
      this.mkMWaOEwpH();
      CQcLIIrVsI.NNsjsQTzTG var4 = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(CuwVFBfMMU.mREJRjUjvl(var1, var2, var3));
      return var4 == null ? -1L : var4.onScreenAt;
   }

   public boolean mKHSOtmQHd(int var1, int var2, int var3) {
      this.mkMWaOEwpH();
      CQcLIIrVsI.NNsjsQTzTG var4 = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(CuwVFBfMMU.mREJRjUjvl(var1, var2, var3));
      return var4 != null && var4.dirty;
   }

   public void mBmSyzEWRE(int var1, int var2, int var3) {
      this.mJtzJJZchG(var1, var2, 0, var3);
   }

   public void mJtzJJZchG(int var1, int var2, int var3, int var4) {
      this.mgpsehkbsq(var1, var2, var3, var4, false, 4);
   }

   public void mkNQMWodqN(int var1, int var2) {
      this.mgpsehkbsq(var1, var2, 0, 20, true, 16);
   }

   private void mgpsehkbsq(int var1, int var2, int var3, int var4, boolean var5, int var6) {
      if (!this.muqUNIHJWI(() -> this.mgpsehkbsq(var1, var2, var3, var4, var5, var6))) {
         int var7 = var1 << 4;
         int var8 = var2 << 4;

         for (int var9 = var3; var9 <= var4; var9++) {
            int var10 = 1 << var9;
            if (var10 > 16) {
               int var11 = var10 >> 1;
               int var12 = Math.floorMod(var11 - var7, var10);
               int var13 = Math.floorMod(var11 - var8, var10);
               if (var12 >= 16 || var13 >= 16) {
                  continue;
               }
            }

            long var24 = CuwVFBfMMU.mREJRjUjvl(var9, var7, var8);
            this.dirtyByChunk((CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(var24), var5, var6);
         }

         for (int var22 = var3; var22 <= var4; var22++) {
            int var23 = 1 << var22;
            int var25 = CuwVFBfMMU.widthBlocks(var22);
            int var26 = var23 >> 1;

            for (int var27 = 0; var27 < 4; var27++) {
               int var14 = var27 == 0 ? var7 - 1 : (var27 == 1 ? var7 + 16 : var7);
               int var15 = var27 == 2 ? var8 - 1 : (var27 == 3 ? var8 + 16 : var8);
               long var16 = CuwVFBfMMU.mREJRjUjvl(var22, var14, var15);
               int var18 = (int)Math.floor(CuwVFBfMMU.mawNzrERSG(var16));
               int var19 = (int)Math.floor(CuwVFBfMMU.mOVzPgZQHi(var16));
               int var20 = var27 == 0 ? var18 + var25 + var26 : (var27 == 1 ? var18 - var23 + var26 : var14);
               int var21 = var27 == 2 ? var19 + var25 + var26 : (var27 == 3 ? var19 - var23 + var26 : var15);
               if (var20 >= var7 && var20 < var7 + 16 && var21 >= var8 && var21 < var8 + 16) {
                  this.dirtyByChunk((CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(var16), var5, var6);
               }
            }
         }
      }
   }

   private void dirtyByChunk(CQcLIIrVsI.@Nullable NNsjsQTzTG var1, boolean var2, int var3) {
      if (var1 != null && var1.state != 0) {
         var1.urgent = var1.urgent | (var2 && var1.drawnPick == this.frNEMirXVy);
         var1.dirty = true;
         var1.dirtyWhy |= var3;
         var1.dirtyAt = this.fuedGJcgIf;
         var1.chunkDirtyAt = this.fnUgnXRooh;
      }
   }

   public String mdTefWQwhu() {
      this.mkMWaOEwpH();
      int[] var1 = new int[21];
      int[] var2 = new int[21];
      int[] var3 = new int[21];
      ObjectIterator var4 = this.tiles.values().iterator();

      while (var4.hasNext()) {
         CQcLIIrVsI.NNsjsQTzTG var5 = (CQcLIIrVsI.NNsjsQTzTG)var4.next();
         int var6 = CuwVFBfMMU.miQpAOWzgo(var5.key);
         if (this.fnUgnXRooh - var5.lastUsed > 300L) {
            var3[var6]++;
         } else if (var5.seenOnScreen) {
            var1[var6]++;
         } else {
            var2[var6]++;
         }
      }

      StringBuilder var7 = new StringBuilder();

      for (int var8 = 0; var8 <= 20; var8++) {
         if (var1[var8] + var2[var8] + var3[var8] > 0) {
            var7.append(" L").append(var8).append(' ').append(var1[var8]).append('/').append(var2[var8]).append('/').append(var3[var8]);
         }
      }

      return var7.toString();
   }

   public int mCOAsBRWhR() {
      return this.tiles.size();
   }

   public int mhixzOUscQ() {
      return this.fLVIXbBiJP;
   }

   public double[] mFWDlzzzMj() {
      double[] var1 = this.fVOaYTsaTq.toDoubleArray();
      this.fVOaYTsaTq.clear();
      Arrays.sort(var1);
      return var1;
   }

   public double mruDCbWbCV() {
      return this.fBlIQVztGb;
   }

   public int[] mniZvauzBE() {
      this.mkMWaOEwpH();
      int var1 = 0;
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;
      double var5 = 0.0;
      ObjectIterator var7 = this.tiles.values().iterator();

      while (var7.hasNext()) {
         CQcLIIrVsI.NNsjsQTzTG var8 = (CQcLIIrVsI.NNsjsQTzTG)var7.next();
         if (var8.drawnPick == this.frNEMirXVy && !var8.evicted && var8.ready()) {
            long var9 = var8.key;
            int var11 = CuwVFBfMMU.miQpAOWzgo(var9);
            int var12 = CuwVFBfMMU.widthBlocks(var11);
            double var13 = CuwVFBfMMU.mawNzrERSG(var9);
            double var15 = CuwVFBfMMU.mOVzPgZQHi(var9);
            if (this.seen(
               this.fXaQuFvHMo,
               (float)(var13 - this.fQuqlJHTjK),
               (float)(var8.minY - this.fRQAQOBgln),
               (float)(var15 - this.ftqUAeHlcU),
               (float)(var13 + var12 - this.fQuqlJHTjK),
               (float)(var8.maxY - this.fRQAQOBgln),
               (float)(var15 + var12 - this.ftqUAeHlcU)
            )) {
               var2++;
               double var17 = Math.max(0.0, Math.max(var13 - this.fQuqlJHTjK, this.fQuqlJHTjK - (var13 + var12)));
               double var19 = Math.max(0.0, Math.max(var15 - this.ftqUAeHlcU, this.ftqUAeHlcU - (var15 + var12)));
               double var21 = Math.max(0.0, Math.max(var8.minY - this.fRQAQOBgln, this.fRQAQOBgln - var8.maxY));
               double var23 = Math.sqrt(var17 * var17 + var21 * var21 + var19 * var19);
               double var25 = var11 > 0 ? this.mbCfNiWHji(var11, var13, var15, var12, var8.minY, var8.maxY, var23, true) : 0.0;
               if (var11 > 0 && var25 > this.fMKjNcavat) {
                  if (this.friCFcoMZs && var8.testedRound > var8.visibleRound) {
                     var3++;
                  } else {
                     var1++;
                     if (var23 < fgwZLFzDDJ) {
                        var4++;
                        var5 += mxbJMwjPQs(var25 / this.fMKjNcavat);
                     }

                     if (frjjNRHnnm != null) {
                        StringBuilder var27 = new StringBuilder();

                        for (int var28 = 0; var28 < 4; var28++) {
                           CQcLIIrVsI.NNsjsQTzTG var29 = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(CuwVFBfMMU.mVhXGKFCvb(var9, var28));
                           var27.append(
                                 var29 == null
                                    ? "none"
                                    : (var29.ready() ? "ready" : (var29.state == 1 ? "queued" : "st" + var29.state))
                                       + (var29.awaitsData ? "/awaits" : "")
                                       + (var29.failed ? "/failed" : "")
                                       + (var29.laterUntil > this.fnUgnXRooh ? "/later" : "")
                                       + (var29.requestedFrame >= this.fuedGJcgIf - 2L ? "/asked" : "")
                              )
                              .append(var28 < 3 ? "," : "");
                        }

                        frjjNRHnnm.append(
                           String.format(
                              Locale.ROOT,
                              "L%d %.0f,%.0f %s d%.0f ppc/%.1f mask %s full %s kids %s | ",
                              var11,
                              var13,
                              var15,
                              this.mAJwDhdFvr(var13, var15, var12, var8.minY, var8.maxY) ? "on" : "edge",
                              var23,
                              var25 / this.fMKjNcavat,
                              Integer.toBinaryString(this.fvpPXPNDdi.get(var9)),
                              this.full,
                              var27
                           )
                        );
                     }
                  }
               }
            }
         }
      }

      return new int[]{var1, var2, var3, var4, (int)Math.round(var5 * 10.0)};
   }

   public String mRRYoZPRNA(double var1) {
      this.mkMWaOEwpH();
      LongOpenHashSet var3 = new LongOpenHashSet();

      for (CQcLIIrVsI.NNsjsQTzTG var5 : this.fJLOfySJkb) {
         var3.add(var5.key);
      }

      int[] var20 = new int[24];
      StringBuilder var21 = new StringBuilder();
      int var6 = 0;

      for (CQcLIIrVsI.NNsjsQTzTG var8 : this.fJLOfySJkb) {
         long var9 = var8.key;
         int var11 = CuwVFBfMMU.miQpAOWzgo(var9);
         int var12 = CuwVFBfMMU.widthBlocks(var11);
         double var13 = CuwVFBfMMU.mawNzrERSG(var9);
         double var15 = CuwVFBfMMU.mOVzPgZQHi(var9);
         if (this.mAJwDhdFvr(var13, var15, var12, var8.minY, var8.maxY) && !(this.mFdrOAlevn(var13, var15, var12, var8.minY, var8.maxY) >= var1)) {
            var20[var11]++;

            for (int var17 = var11 + 1; var17 < 24; var17++) {
               long var18 = CuwVFBfMMU.mOnomUtvLp(var9, var17);
               if (var3.contains(var18)) {
                  if (++var6 <= 30) {
                     var21.append(
                        String.format(
                           Locale.ROOT,
                           " L%d %.0f,%.0f under L%d mask %s fade %s split %s zoomOnly %s |",
                           var11,
                           var13,
                           var15,
                           var17,
                           Integer.toBinaryString(this.fvpPXPNDdi.get(var18)),
                           this.fFZBcarlWv.containsKey(var18),
                           this.tiles.get(var18) != null && ((CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(var18)).split,
                           this.tiles.get(var18) != null && ((CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(var18)).zoomOnly
                        )
                     );
                  }
                  break;
               }
            }
         }
      }

      StringBuilder var22 = new StringBuilder();

      for (int var23 = 0; var23 < 24; var23++) {
         if (var20[var23] > 0) {
            var22.append(" L").append(var23).append(':').append(var20[var23]);
         }
      }

      return "drawn" + var22 + ", over a drawn ancestor " + var6 + ":" + var21;
   }

   public String mpFdbsZXOF(double var1) {
      this.mkMWaOEwpH();
      StringBuilder var3 = new StringBuilder();
      ObjectIterator var4 = this.tiles.values().iterator();

      while (var4.hasNext()) {
         CQcLIIrVsI.NNsjsQTzTG var5 = (CQcLIIrVsI.NNsjsQTzTG)var4.next();
         if (var5.drawnPick == this.frNEMirXVy && !var5.evicted && var5.ready()) {
            long var6 = var5.key;
            int var8 = CuwVFBfMMU.miQpAOWzgo(var6);
            int var9 = CuwVFBfMMU.widthBlocks(var8);
            double var10 = CuwVFBfMMU.mawNzrERSG(var6);
            double var12 = CuwVFBfMMU.mOVzPgZQHi(var6);
            if (var8 != 0 && this.mAJwDhdFvr(var10, var12, var9, var5.minY, var5.maxY)) {
               double var14 = this.mFdrOAlevn(var10, var12, var9, var5.minY, var5.maxY);
               double var16 = Math.max(0.0, Math.max(var10 - this.fQuqlJHTjK, this.fQuqlJHTjK - (var10 + var9)));
               double var18 = Math.max(0.0, Math.max(var12 - this.ftqUAeHlcU, this.ftqUAeHlcU - (var12 + var9)));
               double var20 = Math.max(0.0, Math.max(var5.minY - this.fRQAQOBgln, this.fRQAQOBgln - var5.maxY));
               double var22 = this.mbCfNiWHji(var8, var10, var12, var9, var5.minY, var5.maxY, Math.sqrt(var16 * var16 + var20 * var20 + var18 * var18), true);
               if (!(var14 >= var1) && !(var22 <= this.fMKjNcavat)) {
                  var3.append(
                     String.format(
                        Locale.ROOT,
                        "L%d %.0f,%.0f r%.2f ppc/%.1f%s kids",
                        var8,
                        var10,
                        var12,
                        var14,
                        var22 / this.fMKjNcavat,
                        this.friCFcoMZs && var5.testedRound > var5.visibleRound ? " HIDDEN" : ""
                     )
                  );

                  for (int var24 = 0; var24 < 4; var24++) {
                     CQcLIIrVsI.NNsjsQTzTG var25 = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(CuwVFBfMMU.mVhXGKFCvb(var6, var24));
                     var3.append(' ')
                        .append(
                           var25 == null
                              ? "none"
                              : (
                                    var25.ready()
                                       ? "ready"
                                       : (
                                          var25.state == 1
                                             ? "queued"
                                                + (this.fnUgnXRooh - var25.queuedAt)
                                                + (var25.runStarted >= var25.queuedAt ? "/run" + (this.fnUgnXRooh - var25.runStarted) : "")
                                                + String.format(Locale.ROOT, "/p%.2f", var25.runPriority)
                                             : "st" + var25.state
                                       )
                                 )
                                 + (var25.awaitsData ? "/awaits" : "")
                                 + (var25.failed ? "/failed" : "")
                                 + (var25.laterUntil > this.fnUgnXRooh ? "/later" : "")
                                 + (var25.requestedFrame >= this.fuedGJcgIf - 2L ? "/asked" : "")
                                 + (var25.ready() && var25.fadeInStart > 0L && this.mXJfVueuZL(var25.fadeInStart) ? "/fading" : "")
                        );
                  }

                  var3.append(" | ");
               }
            }
         }
      }

      return var3
         + String.format(
            Locale.ROOT,
            " in flight %d waiting %d pending %d heap %d lim %d",
            this.fWBdecmoiS.get(),
            this.fezEWEYRsa.get(),
            this.fkKeUPNASr.length,
            this.fedROoXWfm.size(),
            this.fgbyLoOUJs
         );
   }

   public int[] mONPSJkIrv() {
      this.mkMWaOEwpH();
      int[] var1 = new int[10];
      ObjectIterator var2 = this.tiles.values().iterator();

      while (var2.hasNext()) {
         CQcLIIrVsI.NNsjsQTzTG var3 = (CQcLIIrVsI.NNsjsQTzTG)var2.next();
         if (var3.drawnPick == this.frNEMirXVy && !var3.evicted && var3.ready()) {
            long var4 = var3.key;
            int var6 = CuwVFBfMMU.miQpAOWzgo(var4);
            int var7 = CuwVFBfMMU.widthBlocks(var6);
            double var8 = CuwVFBfMMU.mawNzrERSG(var4);
            double var10 = CuwVFBfMMU.mOVzPgZQHi(var4);
            if (var6 != 0 && this.mAJwDhdFvr(var8, var10, var7, var3.minY, var3.maxY)) {
               double var12 = this.mFdrOAlevn(var8, var10, var7, var3.minY, var3.maxY);
               int var14 = var12 < 0.25 ? 0 : (var12 < 0.5 ? 1 : (var12 < 1.0 ? 2 : (var12 < 2.0 ? 3 : 4)));
               double var15 = Math.max(0.0, Math.max(var8 - this.fQuqlJHTjK, this.fQuqlJHTjK - (var8 + var7)));
               double var17 = Math.max(0.0, Math.max(var10 - this.ftqUAeHlcU, this.ftqUAeHlcU - (var10 + var7)));
               double var19 = Math.max(0.0, Math.max(var3.minY - this.fRQAQOBgln, this.fRQAQOBgln - var3.maxY));
               double var21 = this.mbCfNiWHji(var6, var8, var10, var7, var3.minY, var3.maxY, Math.sqrt(var15 * var15 + var19 * var19 + var17 * var17), true);
               var1[5 + var14]++;
               if (var21 > this.fMKjNcavat && (!this.friCFcoMZs || var3.testedRound <= var3.visibleRound)) {
                  var1[var14]++;
               }
            }
         }
      }

      return var1;
   }

   public int[] msmiyWzdtn() {
      this.mkMWaOEwpH();
      byte var1 = 0;
      int var2 = 0;
      ObjectIterator var3 = this.tiles.values().iterator();

      while (var3.hasNext()) {
         CQcLIIrVsI.NNsjsQTzTG var4 = (CQcLIIrVsI.NNsjsQTzTG)var3.next();
         if (var4.unfinished && !var4.evicted) {
            var2++;
            var1 += var4.drawnPick == this.frNEMirXVy ? 1 : 0;
         }
      }

      return new int[]{var1, var2};
   }

   public boolean mXYxchIshg() {
      return !this.fedROoXWfm.isEmpty() || this.fWBdecmoiS.get() > 0 || this.fezEWEYRsa.get() > 0;
   }

   public String mveSOfNhPn() {
      this.mkMWaOEwpH();
      StringBuilder var1 = new StringBuilder();
      ObjectIterator var2 = this.tiles.values().iterator();

      while (var2.hasNext()) {
         CQcLIIrVsI.NNsjsQTzTG var3 = (CQcLIIrVsI.NNsjsQTzTG)var2.next();
         if (var3.state == 1) {
            var1.append(" L")
               .append(CuwVFBfMMU.miQpAOWzgo(var3.key))
               .append('@')
               .append(CuwVFBfMMU.mawNzrERSG(var3.key))
               .append(',')
               .append(CuwVFBfMMU.mOVzPgZQHi(var3.key));
         }
      }

      return var1.toString();
   }

   public int mmHDGGjbSN() {
      if (this.mDwyrvbPDu()) {
         return this.fMDitOZdSh;
      }

      byte var1 = 0;
      ObjectIterator var2 = this.tiles.values().iterator();

      while (var2.hasNext()) {
         CQcLIIrVsI.NNsjsQTzTG var3 = (CQcLIIrVsI.NNsjsQTzTG)var2.next();
         var1 += var3.state == 1 ? 1 : 0;
      }

      this.fMDitOZdSh = var1 + this.fedROoXWfm.size();
      return this.fMDitOZdSh;
   }

   public long[] mENLWFPAqe() {
      if (this.mDwyrvbPDu()) {
         return null;
      }

      LongArrayList var1 = new LongArrayList();
      ObjectIterator var2 = this.tiles.values().iterator();

      while (var2.hasNext()) {
         CQcLIIrVsI.NNsjsQTzTG var3 = (CQcLIIrVsI.NNsjsQTzTG)var2.next();
         if (var3.drawnPick >= this.frNEMirXVy - 1) {
            var1.add(var3.key);
         }
      }

      return var1.toLongArray();
   }

   public int mDINBnFluu(long[] var1) {
      if (this.mDwyrvbPDu()) {
         return -1;
      }

      int var2 = 0;

      for (long var6 : var1) {
         CQcLIIrVsI.NNsjsQTzTG var8 = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(var6);
         if (var8 == null || var8.drawnPick < this.frNEMirXVy - 1) {
            long var9 = var6;

            while (CuwVFBfMMU.miQpAOWzgo(var9) < 20) {
               var9 = CuwVFBfMMU.mVnAwqLmcc(var9);
               CQcLIIrVsI.NNsjsQTzTG var11 = (CQcLIIrVsI.NNsjsQTzTG)this.tiles.get(var9);
               if (var11 != null && var11.drawnPick >= this.frNEMirXVy - 1) {
                  var2++;
                  break;
               }
            }
         }
      }

      return var2;
   }

   public int[] mDRKpVDVIy(double var1) {
      if (this.mDwyrvbPDu()) {
         return null;
      }

      int[] var3 = new int[5];
      ObjectIterator var4 = this.tiles.values().iterator();

      while (var4.hasNext()) {
         CQcLIIrVsI.NNsjsQTzTG var5 = (CQcLIIrVsI.NNsjsQTzTG)var4.next();
         int var6 = CuwVFBfMMU.miQpAOWzgo(var5.key);
         if (var5.built && var6 <= 4) {
            int var7 = CuwVFBfMMU.widthBlocks(var6);
            double var8 = CuwVFBfMMU.mawNzrERSG(var5.key) + var7 * 0.5 - this.fQuqlJHTjK;
            double var10 = CuwVFBfMMU.mOVzPgZQHi(var5.key) + var7 * 0.5 - this.ftqUAeHlcU;
            if (var8 * var8 + var10 * var10 < var1 * var1) {
               var3[var6]++;
            }
         }
      }

      return var3;
   }

   public int mJbnsuHJma() {
      if (this.mDwyrvbPDu()) {
         return this.fkjrrcLUlV;
      }

      int var1 = 0;
      ObjectIterator var2 = this.tiles.values().iterator();

      while (var2.hasNext()) {
         CQcLIIrVsI.NNsjsQTzTG var3 = (CQcLIIrVsI.NNsjsQTzTG)var2.next();
         if (var3.built) {
            var1++;
         }
      }

      this.fkjrrcLUlV = var1;
      return var1;
   }

   public static String mtactvmeVo() {
      StringBuilder var0 = new StringBuilder();
      String[] var1 = new String[]{"f", "fs", "r", "rs", "n", "ns"};

      for (int var2 = 0; var2 <= 20; var2++) {
         StringBuilder var3 = new StringBuilder();

         for (int var4 = 0; var4 < 6; var4++) {
            long var5 = fnRvPrHnfs.getAndSet(var2 * 6 + var4, 0L);
            if (var5 > 0L) {
               var3.append(' ').append(var1[var4]).append(var5);
            }
         }

         if (var3.length() > 0) {
            var0.append(" L").append(var2).append(':').append(var3).append(';');
         }
      }

      return var0.toString();
   }

   public String monIpqEivg() {
      return this.fxelstGjfK;
   }

   public String mzaIZWLoOF() {
      frjjNRHnnm = new StringBuilder();

      int[] var1;
      String var2;
      try {
         var1 = this.mniZvauzBE();
         var2 = frjjNRHnnm.toString();
      } finally {
         frjjNRHnnm = null;
      }

      return String.format(
         Locale.ROOT,
         "cam %.0f %.0f %.0f focal %.0f base %.0f zoomed %s zoom changed %d ms ago, skipped for zoom %d, in flight %d, %d asked, short %d (+%d hidden) of %d on screen, near short %d | %s",
         this.fQuqlJHTjK,
         this.fRQAQOBgln,
         this.ftqUAeHlcU,
         this.fZqRnIvEBw,
         this.fUtLnuokDt,
         this.mOgQRdLQlY(),
         this.fnUgnXRooh - this.fgpSKDIUNw,
         this.ffPrWnEBTt.get(),
         this.fWBdecmoiS.get(),
         this.fedROoXWfm.size(),
         var1[0],
         var1[2],
         var1[1],
         var1[3],
         var2
      );
   }

   public String status() {
      if ((!this.mDwyrvbPDu() || this.foUSsyJyYv.isEmpty()) && (this.fnUgnXRooh - this.fohEKYittc >= 500L || this.foUSsyJyYv.isEmpty())) {
         this.fohEKYittc = this.fnUgnXRooh;
         this.foUSsyJyYv = this.mkxfRNCNfS();
         return this.foUSsyJyYv;
      } else {
         return this.foUSsyJyYv;
      }
   }

   private String mkxfRNCNfS() {
      int var1 = 0;
      int var2 = 0;
      ObjectIterator var3 = this.tiles.values().iterator();

      while (var3.hasNext()) {
         CQcLIIrVsI.NNsjsQTzTG var4 = (CQcLIIrVsI.NNsjsQTzTG)var3.next();
         if (var4.state == 2) {
            var1++;
         } else if (var4.state == 1) {
            var2++;
         }
      }

      return "tiles "
         + var1
         + " ready / "
         + var2
         + " queued / "
         + this.tiles.size()
         + " known, "
         + this.fmZBuryrcv
         + " built, drawing "
         + this.fJkQmcQIQy.size()
         + " opaque + "
         + this.fOYNFCDzim.size()
         + " translucent, "
         + this.occluded
         + " behind the horizon, "
         + this.fwXqyXrCas
         + " hidden on the gpu";
   }

   private record NHdPHncqVv(CNBtxeUJKp.NGTdjjJhPb result, int version, CQcLIIrVsI.NNsjsQTzTG tile, boolean twoPass, boolean unfinished, int why, long hash) {
   }

   private static final class NNcSQMDOdS {
      int fnxCFamooQ;
      boolean fvWWfUxIut;
      boolean fWmzmkYZIc;
      boolean frgrviqoSy;
      int fpeMlIFlKE;
      int hidden;
      final List<CQcLIIrVsI.NNsjsQTzTG> fElubDLdpa = new ArrayList<>();
      final List<CQcLIIrVsI.NNsjsQTzTG> fdXolpCxLi = new ArrayList<>();
      final DoubleArrayList fWzJGKpuld = new DoubleArrayList();
      final LongArrayList fVbrVzAkZp = new LongArrayList();
      long[] fYBEFuwRAn = new long[0];
   }

   private static final class NNsjsQTzTG implements CQcLIIrVsI.NsduYlpvPt {
      boolean dropQueued;
      long laterUntil;
      boolean awaitsData;
      final long key;
      int state;
      int version;
      boolean dirty;
      boolean urgent;
      long dirtyAt;
      long chunkDirtyAt;
      long builtAt;
      long builtFrom;
      long queuedAt;
      volatile double runPriority;
      volatile int runPick;
      volatile long runStarted;
      boolean failed;
      boolean built;
      CvRHpTQXHG.NbQyEZYGHw opaque;
      int[] faceCounts;
      int[] solidCounts;
      int packY;
      int[] debugQuads;
      int[][] cpuBoxes;
      boolean split;
      long requestedFrame = -1L;
      boolean seenOnScreen;
      long onScreenAt;
      boolean zoomOnly;
      boolean askedSeen;
      long wantsSplitSince;
      long askedSince;
      int runsMask = -1;
      CvRHpTQXHG.NbQyEZYGHw runsOf;
      CvRHpTQXHG.NbQyEZYGHw[] runs;
      int testedRound;
      int visibleRound;
      final CQcLIIrVsI.NNsjsQTzTG[] children = new CQcLIIrVsI.NNsjsQTzTG[4];
      boolean evicted;
      int groundMin = Integer.MIN_VALUE;
      CvRHpTQXHG.NbQyEZYGHw translucent;
      CvRHpTQXHG.NbQyEZYGHw translucentUnder;
      CvRHpTQXHG.NbQyEZYGHw translucentTop;
      CvRHpTQXHG.NbQyEZYGHw models;
      int @Nullable [] modelBins;
      int modelMinY;
      int modelMaxY;
      int minY;
      int maxY;
      long lastUsed;
      int drawnPick = -10;
      long fadeInStart;
      long swapStart;
      long fadeOutStart;
      final long wantedAt = System.nanoTime();
      boolean twoPass;
      boolean unfinished;
      int dirtyWhy;
      long meshHash;

      @Override
      public long tileKey() {
         return this.key;
      }

      NNsjsQTzTG(long var1) {
         this.key = var1;
      }

      boolean ready() {
         return this.built;
      }
   }

   private record NPNKnYuRzR(CQcLIIrVsI.NNsjsQTzTG tile, double priority, boolean finish) {
   }

   @FunctionalInterface
   public interface NUKkAQVWVr {
      boolean ready(long var1, double var3);
   }

   static final class NhIrwacGZv {
      private final ArrayList<CQcLIIrVsI.NhIrwacGZv.NDKeFIuGdP> fKCkVhrHsj = new ArrayList<>();
      volatile int fwmAzHevED;
      LongPredicate ready = var0 -> true;

      synchronized void mekYtxeQvR(CQcLIIrVsI.NhIrwacGZv.NDKeFIuGdP var1) {
         this.fKCkVhrHsj.add(var1);
      }

      synchronized void mTfRDAJUTR(CQcLIIrVsI.NhIrwacGZv.NDKeFIuGdP var1) {
         this.fKCkVhrHsj.remove(var1);
      }

      void mRVBlSigyY() {
         HeapGate.await();
         FrameGate.await();
         CQcLIIrVsI.NhIrwacGZv.NDKeFIuGdP var1 = null;
         synchronized (this) {
            int var3 = -1;
            double var4 = Double.MAX_VALUE;
            int var6 = this.fwmAzHevED;

            for (int var7 = 0; var7 < this.fKCkVhrHsj.size(); var7++) {
               CQcLIIrVsI.NNsjsQTzTG var8 = this.fKCkVhrHsj.get(var7).tile();
               double var9 = var8.runPriority + (var8.runPick < var6 - 1 ? 100.0 : 0.0) + (this.ready.test(var8.key) ? 0.0 : 50.0);
               if (var9 < var4) {
                  var4 = var9;
                  var3 = var7;
               }
            }

            if (var3 >= 0) {
               int var13 = this.fKCkVhrHsj.size() - 1;
               var1 = this.fKCkVhrHsj.get(var3);
               this.fKCkVhrHsj.set(var3, this.fKCkVhrHsj.get(var13));
               this.fKCkVhrHsj.remove(var13);
            }
         }

         if (var1 != null) {
            var1.tile().runStarted = System.currentTimeMillis();
            var1.work().run();
         }
      }

      record NDKeFIuGdP(CQcLIIrVsI.NNsjsQTzTG tile, Runnable work) {
      }
   }

   private record NknquoIBOq(CQcLIIrVsI.NNsjsQTzTG tile, CvRHpTQXHG.NbQyEZYGHw opaque, CvRHpTQXHG.NbQyEZYGHw[] runs, long until) {
   }

   public interface NleSJMWrew {
      boolean covers(int var1, int var2, int var3, int var4);
   }

   public interface NsduYlpvPt {
      long tileKey();
   }
}
