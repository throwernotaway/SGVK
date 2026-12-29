package mobius.sgvulkanite.p07a3b245;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.backend.vulkan.VulkanCommandEncoder;
import com.mojang.renderpearl.backend.vulkan.VulkanDevice;
import java.nio.LongBuffer;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import mobius.sgvulkanite.SGVulkanite;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL11C;
import org.lwjgl.opengl.GL32C;
import org.lwjgl.opengl.GL33C;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.vulkan.VK12;
import org.lwjgl.vulkan.VkCommandBuffer;
import org.lwjgl.vulkan.VkPhysicalDeviceProperties;

public final class CWMLfxCjFb implements AutoCloseable {
   private static final int flueLJFlUs = 4;
   private static final int fWpbJPVYLc = 24;
   public static volatile boolean enabled = Boolean.getBoolean("sgvulkanite.gputime");
   private static @Nullable CWMLfxCjFb current;
   private final @Nullable VulkanDevice device;
   private final long fmAiibchQK;
   private final float frMcCYHATE;
   private final int @Nullable [] glQueries;
   private static boolean fSiRJBMLfB;
   private final String[][] fYHepFepku = new String[4][24];
   private final int[] fvzkyOFFDT = new int[4];
   private final boolean[] fQejYgdewp = new boolean[4];
   private int frKEODBOdi = -1;
   private Map<String, Double> fHqdEnVixQ = Map.of();
   private final int @Nullable [] glStamps;
   private final long[][] fRiYtLIFGA = new long[4][24];
   private Map<String, Double> faPWFjRHmc = Map.of();
   public static volatile boolean exact;
   private static final boolean LOG = Boolean.getBoolean("sgvulkanite.gputimelog");
   private int fmJQevdngP;
   private long fKoewCNJNg;

   private CWMLfxCjFb(VulkanDevice var1) {
      this.device = var1;
      this.glQueries = null;
      this.glStamps = null;
      this.fmAiibchQK = CVoUnjoBDF.mILHRklQoU(var1.vkDevice(), 96);
      MemoryStack var2 = MemoryStack.stackPush();

      try {
         VkPhysicalDeviceProperties var3 = VkPhysicalDeviceProperties.malloc(var2);
         VK12.vkGetPhysicalDeviceProperties(var1.vkDevice().getPhysicalDevice(), var3);
         this.frMcCYHATE = var3.limits().timestampPeriod();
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

   private CWMLfxCjFb() {
      this.device = null;
      this.fmAiibchQK = 0L;
      this.frMcCYHATE = 1.0F;
      this.glQueries = new int[96];
      GL33C.glGenQueries(this.glQueries);
      String var1 = GL11C.glGetString(7936);
      if (var1 != null && !var1.contains("Apple")) {
         this.glStamps = new int[96];
         GL33C.glGenQueries(this.glStamps);
      } else {
         this.glStamps = null;
      }
   }

   public static Map<String, Double> lastLag() {
      return current == null ? Map.of() : current.faPWFjRHmc;
   }

   public static @Nullable CWMLfxCjFb get() {
      if (!enabled) {
         return null;
      }

      if (current == null) {
         if (RenderSystem.tryGetDevice() == null) {
            return null;
         }

         VulkanDevice var0 = CVoUnjoBDF.device();
         current = var0 != null ? new CWMLfxCjFb(var0) : new CWMLfxCjFb();
      }

      return current;
   }

   public static Map<String, Double> lastFrame() {
      return current == null ? Map.of() : current.fHqdEnVixQ;
   }

   public void begin(long var1) {
      this.frKEODBOdi = (int)(var1 % 4L);
      if (this.fQejYgdewp[this.frKEODBOdi]) {
         this.read(this.frKEODBOdi);
      }

      this.fvzkyOFFDT[this.frKEODBOdi] = 0;
      this.fQejYgdewp[this.frKEODBOdi] = false;
      if (this.glQueries != null) {
         this.write(null, "start");
      } else {
         VulkanCommandEncoder var3 = CVoUnjoBDF.encoder(this.device);
         VkCommandBuffer var4 = var3.allocateAndBeginTransientCommandBuffer();
         VK12.vkCmdResetQueryPool(var4, this.fmAiibchQK, this.frKEODBOdi * 24, 24);
         this.write(var4, "start");
         CVoUnjoBDF.mvVTEFXEWY(VK12.vkEndCommandBuffer(var4), "vkEndCommandBuffer");
         var3.execute(var4);
      }
   }

   public void mark(String var1) {
      if (this.frKEODBOdi >= 0 && this.fvzkyOFFDT[this.frKEODBOdi] < 24) {
         if (this.glQueries != null) {
            this.write(null, var1);
            this.fQejYgdewp[this.frKEODBOdi] = true;
         } else {
            VulkanCommandEncoder var2 = CVoUnjoBDF.encoder(this.device);
            VkCommandBuffer var3 = var2.allocateAndBeginTransientCommandBuffer();
            this.write(var3, var1);
            CVoUnjoBDF.mvVTEFXEWY(VK12.vkEndCommandBuffer(var3), "vkEndCommandBuffer");
            var2.execute(var3);
            this.fQejYgdewp[this.frKEODBOdi] = true;
         }
      }
   }

   public void mark(VkCommandBuffer var1, String var2) {
      if (this.frKEODBOdi >= 0 && this.fvzkyOFFDT[this.frKEODBOdi] < 24) {
         this.write(var1, var2);
         this.fQejYgdewp[this.frKEODBOdi] = true;
      }
   }

   private void write(@Nullable VkCommandBuffer var1, String var2) {
      if (exact && this.glQueries != null) {
         GL11C.glFinish();
      }

      int var3 = this.fvzkyOFFDT[this.frKEODBOdi]++;
      this.fYHepFepku[this.frKEODBOdi][var3] = var2;
      if (this.glStamps != null) {
         GL33C.glQueryCounter(this.glStamps[this.frKEODBOdi * 24 + var3], 36392);
         this.fRiYtLIFGA[this.frKEODBOdi][var3] = GL32C.glGetInteger64(36392);
      }

      if (this.glQueries != null) {
         if (fSiRJBMLfB) {
            GL33C.glEndQuery(35007);
            fSiRJBMLfB = false;
         }

         if (var3 + 1 < 24) {
            GL33C.glBeginQuery(35007, this.glQueries[this.frKEODBOdi * 24 + var3 + 1]);
            fSiRJBMLfB = true;
         }
      } else {
         VK12.vkCmdWriteTimestamp(var1, 8192, this.fmAiibchQK, this.frKEODBOdi * 24 + var3);
      }
   }

   private void read(int var1) {
      int var2 = this.fvzkyOFFDT[var1];
      if (var2 >= 2) {
         if (this.glQueries != null) {
            if (GL33C.glGetQueryObjecti(this.glQueries[var1 * 24 + var2 - 1], 34919) != 0) {
               LinkedHashMap var10 = new LinkedHashMap();

               for (int var11 = 1; var11 < var2; var11++) {
                  long var13 = GL33C.glGetQueryObjecti64(this.glQueries[var1 * 24 + var11], 34918);
                  var10.merge(this.fYHepFepku[var1][var11], var13 / 1000000.0, Double::sum);
               }

               this.fHqdEnVixQ = var10;
               if (this.glStamps != null) {
                  LinkedHashMap var12 = new LinkedHashMap();

                  for (int var14 = 0; var14 < var2; var14++) {
                     long var15 = GL33C.glGetQueryObjecti64(this.glStamps[var1 * 24 + var14], 34918);
                     var12.put(this.fYHepFepku[var1][var14], Math.round((var15 - this.fRiYtLIFGA[var1][var14]) / 10000.0) / 100.0);
                  }

                  this.faPWFjRHmc = var12;
               }

               this.mENIxDuNOK(var10);
            }
         } else {
            MemoryStack var3 = MemoryStack.stackPush();

            label85: {
               try {
                  LongBuffer var4 = var3.mallocLong(var2);
                  if (VK12.vkGetQueryPoolResults(this.device.vkDevice(), this.fmAiibchQK, var1 * 24, var2, var4, 8L, 1) != 0) {
                     break label85;
                  }

                  LinkedHashMap var5 = new LinkedHashMap();

                  for (int var6 = 1; var6 < var2; var6++) {
                     var5.merge(this.fYHepFepku[var1][var6], (float)(var4.get(var6) - var4.get(var6 - 1)) * this.frMcCYHATE / 1000000.0, Double::sum);
                  }

                  this.fHqdEnVixQ = var5;
                  this.mENIxDuNOK(var5);
               } catch (Throwable var9) {
                  if (var3 != null) {
                     try {
                        var3.close();
                     } catch (Throwable var8) {
                        var9.addSuppressed(var8);
                     }
                  }

                  throw var9;
               }

               if (var3 != null) {
                  var3.close();
               }

               return;
            }

            if (var3 != null) {
               var3.close();
            }
         }
      }
   }

   private void mENIxDuNOK(Map<String, Double> var1) {
      long var2 = System.nanoTime();
      boolean var4 = LOG ? this.fmJQevdngP++ % 300 == 0 : var2 - this.fKoewCNJNg > 3000000000L;
      if (var4) {
         this.fKoewCNJNg = var2;
         double var5 = 0.0;

         for (double var8 : var1.values()) {
            var5 += var8;
         }

         SGVulkanite.LOGGER.info("lod gpu ms {} total {}", var1, String.format(Locale.ROOT, "%.2f", var5));
         if (!this.faPWFjRHmc.isEmpty()) {
            SGVulkanite.LOGGER.info("lod gpu behind the cpu at each mark, ms: {}", this.faPWFjRHmc);
         }
      }
   }

   @Override
   public void close() {
      if (this.glQueries != null) {
         GL33C.glDeleteQueries(this.glQueries);
         if (this.glStamps != null) {
            GL33C.glDeleteQueries(this.glStamps);
         }
      } else {
         VK12.vkDestroyQueryPool(this.device.vkDevice(), this.fmAiibchQK, null);
      }
   }
}
