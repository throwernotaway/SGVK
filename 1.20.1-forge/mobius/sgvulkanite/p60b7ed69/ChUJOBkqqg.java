package mobius.sgvulkanite.p60b7ed69;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.vulkanmod.VulkanMod;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL32;
import org.lwjgl.opengl.GL33;

public final class ChUJOBkqqg {
   private static final int fGsznLutdZ = 4;
   private static final int fQMgMoTklT = 24;
   public static volatile boolean enabled = Boolean.getBoolean("sgvulkanite.gputime");
   private static @Nullable ChUJOBkqqg current;
   private final int[] fTJqOHTemG = new int[96];
   private static boolean fGadRoihCw;
   private final String[][] fpkfTydQNd = new String[4][24];
   private final int[] fySiFAlLVA = new int[4];
   private final boolean[] fXNyaDwGwB = new boolean[4];
   private int fuIdGLiJAT = -1;
   private Map<String, Double> fAxpwtEdhf = Map.of();
   private Map<String, Double> fnxHGrKNno = Map.of();
   private Map<String, Double> fUGSVSYeZP = new LinkedHashMap<>();
   private long fInzIeOoSw;
   private final int @Nullable [] glStamps;
   private final long[][] fEDgiGIVem = new long[4][24];
   private Map<String, Double> fyAPQCrjhl = Map.of();
   private static final boolean fUMNrlhhxg = VulkanMod.ON;
   private final long[] ftOfmzByjx = new long[24];
   public static volatile boolean exact;
   private static final boolean fZeBzqxQic = Boolean.getBoolean("sgvulkanite.gputimelog");
   private int fkZBHTpJFH;
   private long fqPUsnIECo;

   private ChUJOBkqqg() {
      if (fUMNrlhhxg) {
         VulkanMod.timestamps(96);
         this.glStamps = null;
      } else {
         GL15.glGenQueries(this.fTJqOHTemG);
         String var1 = GL11.glGetString(7936);
         if (var1 != null && !var1.contains("Apple")) {
            this.glStamps = new int[96];
            GL15.glGenQueries(this.glStamps);
         } else {
            this.glStamps = null;
         }
      }
   }

   public static @Nullable ChUJOBkqqg get() {
      if (!enabled) {
         return null;
      }

      if (current == null) {
         current = new ChUJOBkqqg();
      }

      return current;
   }

   public static Map<String, Double> mqQRVQkdjy() {
      return current == null ? Map.of() : current.fAxpwtEdhf;
   }

   public static Map<String, Double> mSdcObqvLg() {
      return current == null ? Map.of() : current.fnxHGrKNno;
   }

   public static Map<String, Double> muUuFGZTro() {
      return current == null ? Map.of() : current.fyAPQCrjhl;
   }

   public void mKUudoGYVC(long var1) {
      this.fuIdGLiJAT = (int)(var1 % 4L);
      if (this.fXNyaDwGwB[this.fuIdGLiJAT]) {
         this.read(this.fuIdGLiJAT);
      }

      this.fySiFAlLVA[this.fuIdGLiJAT] = 0;
      this.fXNyaDwGwB[this.fuIdGLiJAT] = false;
      if (fUMNrlhhxg) {
         VulkanMod.resetTimestamps(this.fuIdGLiJAT * 24, 24);
      }

      this.fnxHGrKNno = this.fUGSVSYeZP;
      this.fUGSVSYeZP = new LinkedHashMap<>();
      this.fInzIeOoSw = System.nanoTime();
      this.mNTXinSTcW("start");
   }

   public void mFIVBqPprl(String var1) {
      if (this.fuIdGLiJAT >= 0 && this.fySiFAlLVA[this.fuIdGLiJAT] < 24) {
         this.mNTXinSTcW(var1);
         this.fXNyaDwGwB[this.fuIdGLiJAT] = true;
      }
   }

   private void mNTXinSTcW(String var1) {
      if (exact && !fUMNrlhhxg) {
         GL11.glFinish();
      }

      int var2 = this.fySiFAlLVA[this.fuIdGLiJAT]++;
      this.fpkfTydQNd[this.fuIdGLiJAT][var2] = var1;
      long var3 = System.nanoTime();
      if (var2 > 0) {
         this.fUGSVSYeZP.merge(var1, (var3 - this.fInzIeOoSw) / 1000000.0, Double::sum);
      }

      this.fInzIeOoSw = var3;
      if (fUMNrlhhxg) {
         VulkanMod.timestamp(this.fuIdGLiJAT * 24 + var2);
      } else {
         if (this.glStamps != null) {
            GL33.glQueryCounter(this.glStamps[this.fuIdGLiJAT * 24 + var2], 36392);
            this.fEDgiGIVem[this.fuIdGLiJAT][var2] = GL32.glGetInteger64(36392);
         }

         if (fGadRoihCw) {
            GL15.glEndQuery(35007);
            fGadRoihCw = false;
         }

         if (var2 + 1 < 24) {
            GL15.glBeginQuery(35007, this.fTJqOHTemG[this.fuIdGLiJAT * 24 + var2 + 1]);
            fGadRoihCw = true;
         }
      }
   }

   private void read(int var1) {
      int var2 = this.fySiFAlLVA[var1];
      if (var2 >= 2) {
         if (fUMNrlhhxg) {
            if (VulkanMod.readTimestamps(var1 * 24, var2, this.ftOfmzByjx)) {
               LinkedHashMap var8 = new LinkedHashMap();

               for (int var10 = 1; var10 < var2; var10++) {
                  var8.merge(this.fpkfTydQNd[var1][var10], (this.ftOfmzByjx[var10] - this.ftOfmzByjx[var10 - 1]) / 1000000.0, Double::sum);
               }

               this.fAxpwtEdhf = var8;
               this.mDDuijCFjM(var8);
            }
         } else if (GL15.glGetQueryObjecti(this.fTJqOHTemG[var1 * 24 + var2 - 1], 34919) != 0) {
            LinkedHashMap var3 = new LinkedHashMap();

            for (int var4 = 1; var4 < var2; var4++) {
               long var5 = GL33.glGetQueryObjecti64(this.fTJqOHTemG[var1 * 24 + var4], 34918);
               var3.merge(this.fpkfTydQNd[var1][var4], var5 / 1000000.0, Double::sum);
            }

            this.fAxpwtEdhf = var3;
            if (this.glStamps != null) {
               LinkedHashMap var9 = new LinkedHashMap();

               for (int var11 = 0; var11 < var2; var11++) {
                  long var6 = GL33.glGetQueryObjecti64(this.glStamps[var1 * 24 + var11], 34918);
                  var9.put(this.fpkfTydQNd[var1][var11], Math.round((var6 - this.fEDgiGIVem[var1][var11]) / 10000.0) / 100.0);
               }

               this.fyAPQCrjhl = var9;
            }

            this.mDDuijCFjM(var3);
         }
      }
   }

   private void mDDuijCFjM(Map<String, Double> var1) {
      long var2 = System.nanoTime();
      boolean var4 = fZeBzqxQic ? this.fkZBHTpJFH++ % 300 == 0 : var2 - this.fqPUsnIECo > 3000000000L;
      if (var4) {
         this.fqPUsnIECo = var2;
         double var5 = 0.0;

         for (double var8 : var1.values()) {
            var5 += var8;
         }

         SGVulkanite.LOGGER.info("lod gpu ms {} total {}", var1, String.format(Locale.ROOT, "%.2f", var5));
         if (!this.fyAPQCrjhl.isEmpty()) {
            SGVulkanite.LOGGER.info("lod gpu behind the cpu at each mark, ms: {}", this.fyAPQCrjhl);
         }
      }
   }
}
