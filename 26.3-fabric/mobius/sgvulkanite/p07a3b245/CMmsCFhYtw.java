package mobius.sgvulkanite.p07a3b245;

import com.mojang.renderpearl.backend.vulkan.VulkanDevice;
import com.mojang.renderpearl.backend.vulkan.VulkanQueue;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.p36a3510a.CajPVdwCXO;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p9b923859.CPxCaHxYRh;
import mobius.sgvulkanite.p9defe60e.CRGVAdpMFZ;
import mobius.sgvulkanite.p9defe60e.CpHSGxqZyq;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.biome.Biome;
import org.jspecify.annotations.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.vulkan.KHRPushDescriptor;
import org.lwjgl.vulkan.VK12;
import org.lwjgl.vulkan.VkCommandBuffer;
import org.lwjgl.vulkan.VkCommandBufferAllocateInfo;
import org.lwjgl.vulkan.VkCommandBufferBeginInfo;
import org.lwjgl.vulkan.VkCommandPoolCreateInfo;
import org.lwjgl.vulkan.VkDescriptorBufferInfo;
import org.lwjgl.vulkan.VkDevice;
import org.lwjgl.vulkan.VkMemoryBarrier;
import org.lwjgl.vulkan.VkPhysicalDeviceProperties;
import org.lwjgl.vulkan.VkQueueFamilyProperties;
import org.lwjgl.vulkan.VkSemaphoreWaitInfo;
import org.lwjgl.vulkan.VkSubmitInfo;
import org.lwjgl.vulkan.VkTimelineSemaphoreSubmitInfo;
import org.lwjgl.vulkan.VkWriteDescriptorSet;
import org.lwjgl.vulkan.VkQueueFamilyProperties.Buffer;

public final class CMmsCFhYtw implements CRGVAdpMFZ {
   private static final int fzUGccRUmk = 64;
   private static final int fQelVLdvmK = 4;
   private static final int fqegYyZpRp = 32;
   private static final int fiNjSoavKy = 4;
   private final VulkanDevice fwwByKkEPY;
   private final VkDevice foYXVwtrUI;
   private final VulkanQueue fjEKtcGcxR;
   private final CVoUnjoBDF.NBoWKlYjtt fjweaaFqtE;
   private final CVoUnjoBDF.NytyOAgrwB data;
   private final CVoUnjoBDF.NytyOAgrwB fIIlrToPwS;
   private final long ffCcbZKjSP;
   private final long fSNOjtXiga;
   private final long fiwOxYDvDy;
   private final CMmsCFhYtw.NdNwbfCKii[] fuuUAJNZBT = new CMmsCFhYtw.NdNwbfCKii[4];
   private final ConcurrentLinkedQueue<CRGVAdpMFZ.NFYeNeHRUL> fvlTaOrLgk = new ConcurrentLinkedQueue<>();
   private final AtomicLong fWYCcgXuKT = new AtomicLong();
   private final String fxukZlznAh;
   private final List<Holder<Biome>> fNBnHKMDiq = new ArrayList<>();
   private final Thread fOpFThlVgk;
   private final long fouggtEMVC;
   private final double fTQgoLymXh;
   private long fTNhwijQHD;
   private volatile boolean fdYcBVXMjm;
   private final CRGVAdpMFZ.NQAJYHzWiM compiled;
   private final CajPVdwCXO faIOhCrwii;

   private CMmsCFhYtw(VulkanDevice var1, CRGVAdpMFZ.NQAJYHzWiM var2) {
      CajPVdwCXO var3 = var2.program();
      String var4 = var2.description();
      this.compiled = var2;
      this.faIOhCrwii = var3;
      this.fwwByKkEPY = var1;
      this.foYXVwtrUI = var1.vkDevice();
      this.fjEKtcGcxR = var1.computeQueue() != null ? var1.computeQueue() : var1.graphicsQueue();
      CRGVAdpMFZ.NyZgbJMtzR.fdjvRGSHmi = this.fjEKtcGcxR == var1.graphicsQueue();
      CRGVAdpMFZ.NyZgbJMtzR.fLraHvHofc = Boolean.parseBoolean(System.getProperty("sgvulkanite.integratedgpu", String.valueOf(CVoUnjoBDF.mqLEzQhECp(var1))));
      this.fxukZlznAh = var4;
      this.ffCcbZKjSP = var3.interpolates() ? 289L * var3.gridFloatsPerColumn() : 0L;

      for (Object var6 : var3.biomes) {
         this.fNBnHKMDiq.add((Holder<Biome>)var6);
      }

      long var23 = System.nanoTime();
      ByteBuffer var7 = CVoUnjoBDF.mNBSDEndTQ(var3.source, "seedgen-density.comp", false);
      long var8 = System.nanoTime();

      try {
         this.fjweaaFqtE = CVoUnjoBDF.mFLvkFBAlM(this.foYXVwtrUI, var7, var3.hostInputCount() > 0 ? 5 : 4, 16);
      } finally {
         MemoryUtil.memFree(var7);
      }

      SGVulkanite.LOGGER
         .info(
            "SGVK D0335 {} {} {} {}",
            new Object[]{var3.source.lines().count(), (var8 - var23) / 1000000L, (System.nanoTime() - var8) / 1000000L, var3.hostInputCount()}
         );
      this.data = CVoUnjoBDF.mHgLHrageO(var1, var3.data.length * 4L, 32, true);
      this.data.bytes().asIntBuffer().put(var3.data);
      this.data.flush(var1);
      this.fIIlrToPwS = CVoUnjoBDF.mHgLHrageO(var1, 16L, 32, true);
      MemoryStack var10 = MemoryStack.stackPush();

      try {
         LongBuffer var11 = var10.mallocLong(1);
         CVoUnjoBDF.mvVTEFXEWY(
            VK12.vkCreateCommandPool(
               this.foYXVwtrUI,
               VkCommandPoolCreateInfo.calloc(var10).sType$Default().queueFamilyIndex(this.fjEKtcGcxR.queueFamilyIndex()).flags(2),
               null,
               var11
            ),
            "vkCreateCommandPool"
         );
         this.fSNOjtXiga = var11.get(0);
         PointerBuffer var12 = var10.mallocPointer(4);
         CVoUnjoBDF.mvVTEFXEWY(
            VK12.vkAllocateCommandBuffers(
               this.foYXVwtrUI, VkCommandBufferAllocateInfo.calloc(var10).sType$Default().commandPool(this.fSNOjtXiga).level(0).commandBufferCount(4), var12
            ),
            "vkAllocateCommandBuffers"
         );

         for (int var13 = 0; var13 < 4; var13++) {
            CMmsCFhYtw.NdNwbfCKii var14 = new CMmsCFhYtw.NdNwbfCKii();
            var14.fDxeancCzo = CVoUnjoBDF.mHgLHrageO(var1, 2048L, 32, true);
            var14.ftSwhVLMeB = CVoUnjoBDF.mHgLHrageO(var1, Math.max(16L, this.ffCcbZKjSP * 64L * 4L), 32, false);
            var14.fswJWuVHqg = CVoUnjoBDF.mHgLHrageO(var1, 524288L, 32, true);
            if (var3.hostInputCount() > 0) {
               var14.host = CVoUnjoBDF.mHgLHrageO(var1, 84032L * var3.hostInputCount() * 4L, 32, true);
            }

            var14.fmsQnuMRND = new VkCommandBuffer(var12.get(var13), this.foYXVwtrUI);
            var14.index = var13;
            this.fuuUAJNZBT[var13] = var14;
         }

         Buffer var24 = VkQueueFamilyProperties.malloc(this.fjEKtcGcxR.queueFamilyIndex() + 1, var10);
         IntBuffer var25 = var10.ints(this.fjEKtcGcxR.queueFamilyIndex() + 1);
         VK12.vkGetPhysicalDeviceQueueFamilyProperties(this.foYXVwtrUI.getPhysicalDevice(), var25, var24);
         boolean var15 = var25.get(0) > this.fjEKtcGcxR.queueFamilyIndex()
            && ((VkQueueFamilyProperties)var24.get(this.fjEKtcGcxR.queueFamilyIndex())).timestampValidBits() > 0;
         VkPhysicalDeviceProperties var16 = VkPhysicalDeviceProperties.malloc(var10);
         VK12.vkGetPhysicalDeviceProperties(this.foYXVwtrUI.getPhysicalDevice(), var16);
         this.fTQgoLymXh = var16.limits().timestampPeriod();
         this.fouggtEMVC = var15 ? CVoUnjoBDF.mILHRklQoU(this.foYXVwtrUI, 8) : 0L;
      } catch (Throwable var22) {
         if (var10 != null) {
            try {
               var10.close();
            } catch (Throwable var20) {
               var22.addSuppressed(var20);
            }
         }

         throw var22;
      }

      if (var10 != null) {
         var10.close();
      }

      this.fiwOxYDvDy = CVoUnjoBDF.mfXJpFSzkG(this.foYXVwtrUI);
      this.fOpFThlVgk = new Thread(this::mNAhwlFSLE, "SGVulkanite GPU terrain collector");
      this.fOpFThlVgk.setDaemon(true);
      this.fOpFThlVgk.start();
   }

   public static CompletableFuture<CMmsCFhYtw> start(ServerLevel var0, int var1) {
      VulkanDevice var2 = CVoUnjoBDF.device();
      if (var2 == null) {
         return CompletableFuture.completedFuture(null);
      }

      CompletableFuture var3 = new CompletableFuture();
      Thread var4 = new Thread(
         () -> {
            CPxCaHxYRh.mDZDJzruHa();

            try {
               long var4x = System.nanoTime();
               CRGVAdpMFZ.NQAJYHzWiM var6 = CRGVAdpMFZ.compile(var0, var1);
               if (var6 == null) {
                  var3.complete(null);
                  return;
               }

               int var7 = var6.program().hostInputCount();
               if (var7 > 0 && CVoUnjoBDF.mqLEzQhECp(var2) && !Boolean.getBoolean("sgvulkanite.gpuinputs")) {
                  SGVulkanite.LOGGER.info("SGVK D0336 {} {}", var6.dimension(), var7);
                  var3.complete(null);
                  return;
               }

               CMmsCFhYtw var8 = new CMmsCFhYtw(var2, var6);
               SGVulkanite.LOGGER
                  .info(
                     "SGVK D0337 {} {} {} {} {}",
                     new Object[]{
                        var6.dimension(),
                        var2.getDeviceInfo().name(),
                        var6.description(),
                        (System.nanoTime() - var4x) / 1000000L,
                        CRGVAdpMFZ.NyZgbJMtzR.fdjvRGSHmi ? "graphics queue" : "own compute queue"
                     }
                  );
               var3.complete(var8);
            } catch (RuntimeException | LinkageError var9) {
               SGVulkanite.LOGGER.warn("SGVK D0338 {}", var0.dimension().identifier(), var9);
               var3.complete(null);
            }
         },
         "SGVulkanite GPU terrain compiler"
      );
      var4.setDaemon(true);
      var4.start();
      return var3;
   }

   @Override
   public CRGVAdpMFZ.NFYeNeHRUL request(int var1, int var2, int var3) {
      CRGVAdpMFZ.NFYeNeHRUL var4 = new CRGVAdpMFZ.NFYeNeHRUL(var1, var2, var3);
      if (this.fdYcBVXMjm) {
         var4.complete(null);
      } else {
         CRGVAdpMFZ.queue(this.faIOhCrwii, var4, this.ffCcbZKjSP > 0L && var3 < 4 ? 32 * var3 / 4 + 1 : 0, this.fvlTaOrLgk, () -> this.fdYcBVXMjm);
      }

      return var4;
   }

   @Override
   public long tilesDone() {
      return this.fWYCcgXuKT.get();
   }

   @Override
   public String description() {
      return this.fxukZlznAh;
   }

   @Override
   public synchronized void pump() {
      if (!this.fdYcBVXMjm) {
         this.mMTAJFwOqf(CVoUnjoBDF.mnqzxlyiXW(this.foYXVwtrUI, this.fiwOxYDvDy));
         int var1 = 0;

         for (CMmsCFhYtw.NdNwbfCKii var5 : this.fuuUAJNZBT) {
            if (var5.fAhuwCZqId) {
               var1 += var5.fnTQTEleot.size();
            }
         }

         int var8 = CRGVAdpMFZ.NyZgbJMtzR.mFuTiAEFij(var1, 256);
         boolean var9 = false;

         for (CMmsCFhYtw.NdNwbfCKii var7 : this.fuuUAJNZBT) {
            if (this.fvlTaOrLgk.isEmpty() || var8 <= 0) {
               break;
            }

            if (!var7.fAhuwCZqId) {
               var8 -= this.mHlaTkZBnc(var7, var8);
               var9 = true;
            }
         }

         if (var9) {
            this.notifyAll();
         }
      }
   }

   private boolean moODmoiODf() {
      for (CMmsCFhYtw.NdNwbfCKii var4 : this.fuuUAJNZBT) {
         if (var4.fAhuwCZqId) {
            return true;
         }
      }

      return false;
   }

   private synchronized void mMTAJFwOqf(long var1) {
      for (CMmsCFhYtw.NdNwbfCKii var6 : this.fuuUAJNZBT) {
         if (var6.fAhuwCZqId && var6.value <= var1) {
            var6.fswJWuVHqg.invalidate(this.fwwByKkEPY);
            IntBuffer var7 = var6.fswJWuVHqg.bytes().asIntBuffer();

            for (int var8 = 0; var8 < var6.fnTQTEleot.size(); var8++) {
               int[] var9 = new int[1024];
               var7.get(var8 * 1024 * 2, var9);
               Holder[] var10 = null;
               if (!this.fNBnHKMDiq.isEmpty()) {
                  var10 = new Holder[1024];

                  for (int var11 = 0; var11 < 1024; var11++) {
                     int var12 = var7.get(var8 * 1024 * 2 + 1024 + var11);
                     var10[var11] = var12 >= 0 && var12 < this.fNBnHKMDiq.size() ? this.fNBnHKMDiq.get(var12) : null;
                  }
               }

               var6.fnTQTEleot.get(var8).complete(var9, var10);
            }

            this.fWYCcgXuKT.addAndGet(var6.fnTQTEleot.size());
            if (this.fouggtEMVC != 0L) {
               MemoryStack var15 = MemoryStack.stackPush();

               try {
                  LongBuffer var16 = var15.mallocLong(2);
                  if (VK12.vkGetQueryPoolResults(this.foYXVwtrUI, this.fouggtEMVC, var6.index * 2, 2, var16, 8L, 1) == 0) {
                     long var17 = (long)((var16.get(1) - var16.get(0)) * this.fTQgoLymXh);
                     CRGVAdpMFZ.NyZgbJMtzR.ffrcjVFCYF.addAndGet(var17);
                  }
               } catch (Throwable var14) {
                  if (var15 != null) {
                     try {
                        var15.close();
                     } catch (Throwable var13) {
                        var14.addSuppressed(var13);
                     }
                  }

                  throw var14;
               }

               if (var15 != null) {
                  var15.close();
               }
            }

            CRGVAdpMFZ.NyZgbJMtzR.fkWCATXqoE.incrementAndGet();
            CRGVAdpMFZ.NyZgbJMtzR.fPRZHrRbhb.addAndGet(var6.fnTQTEleot.size());
            var6.fnTQTEleot.clear();
            var6.fAhuwCZqId = false;
         }
      }
   }

   private synchronized long mEPaPumpRJ() throws InterruptedException {
      while (!this.fdYcBVXMjm) {
         long var1 = Long.MAX_VALUE;

         for (CMmsCFhYtw.NdNwbfCKii var6 : this.fuuUAJNZBT) {
            if (var6.fAhuwCZqId) {
               var1 = Math.min(var1, var6.value);
            }
         }

         if (var1 != Long.MAX_VALUE) {
            return var1;
         }

         this.wait();
      }

      return 0L;
   }

   private void mNAhwlFSLE() {
      try {
         MemoryStack var1 = MemoryStack.stackPush();

         label62: {
            try {
               LongBuffer var2 = var1.longs(this.fiwOxYDvDy);
               LongBuffer var3 = var1.mallocLong(1);
               VkSemaphoreWaitInfo var4 = VkSemaphoreWaitInfo.calloc(var1).sType$Default().semaphoreCount(1).pSemaphores(var2).pValues(var3);

               while (!this.fdYcBVXMjm) {
                  long var5 = this.mEPaPumpRJ();
                  if (var5 == 0L) {
                     break label62;
                  }

                  var3.put(0, var5);
                  int var7 = VK12.vkWaitSemaphores(this.foYXVwtrUI, var4, 100000000L);
                  if (var7 == 0 && !this.fdYcBVXMjm) {
                     this.mMTAJFwOqf(CVoUnjoBDF.mnqzxlyiXW(this.foYXVwtrUI, this.fiwOxYDvDy));
                  }
               }
            } catch (Throwable var9) {
               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                  }
               }

               throw var9;
            }

            if (var1 != null) {
               var1.close();
            }

            return;
         }

         if (var1 != null) {
            var1.close();
         }
      } catch (InterruptedException var10) {
         Thread.currentThread().interrupt();
      }
   }

   private int mHlaTkZBnc(CMmsCFhYtw.NdNwbfCKii var1, int var2) {
      ByteBuffer var3 = var1.fDxeancCzo.bytes();

      CRGVAdpMFZ.NFYeNeHRUL var4;
      while (var1.fnTQTEleot.size() < Math.min(var2, 64) && (var4 = this.fvlTaOrLgk.poll()) != null) {
         if (var4.mtVrJabJUC()) {
            int var5 = var1.fnTQTEleot.size() * 16;
            var3.putInt(var5, var4.faWxycVqRt)
               .putInt(var5 + 4, var4.fIjCbmUyTc)
               .putInt(var5 + 8, var4.fDrgxXGFGm)
               .putInt(var5 + 12, var1.fnTQTEleot.size() * 1024 * 2);
            var1.fnTQTEleot.add(var4);
         }
      }

      int var17 = var1.fnTQTEleot.size();
      boolean var6 = false;

      for (int var7 = 0; var7 < var17; var7++) {
         CRGVAdpMFZ.NFYeNeHRUL var8 = var1.fnTQTEleot.get(var7);
         boolean var9 = this.ffCcbZKjSP > 0L && var8.fDrgxXGFGm < 4;
         var6 |= var9;
         int var10 = (var17 + var7) * 16;
         var3.putInt(var10, var8.faWxycVqRt)
            .putInt(var10 + 4, var8.fIjCbmUyTc)
            .putInt(var10 + 8, var9 ? 32 * var8.fDrgxXGFGm / 4 + 1 : 0)
            .putInt(var10 + 12, var9 ? (int)(var7 * this.ffCcbZKjSP) : -1);
      }

      var1.fDxeancCzo.flush(this.fwwByKkEPY);
      if (var1.host != null) {
         FloatBuffer var18 = var1.host.bytes().asFloatBuffer();
         int var20 = 1313 * this.faIOhCrwii.hostInputCount();

         for (int var22 = 0; var22 < var17; var22++) {
            float[] var24 = var1.fnTQTEleot.get(var22).inputs;
            if (var24 != null) {
               var18.put(var22 * var20, var24);
            }
         }

         var1.host.flush(this.fwwByKkEPY);
      }

      int var19 = var17 * 1024;
      VkCommandBuffer var21 = var1.fmsQnuMRND;
      MemoryStack var23 = MemoryStack.stackPush();

      try {
         VK12.vkResetCommandBuffer(var21, 0);
         CVoUnjoBDF.mvVTEFXEWY(VK12.vkBeginCommandBuffer(var21, VkCommandBufferBeginInfo.calloc(var23).sType$Default().flags(1)), "vkBeginCommandBuffer");
         if (this.fouggtEMVC != 0L) {
            VK12.vkCmdResetQueryPool(var21, this.fouggtEMVC, var1.index * 2, 2);
            VK12.vkCmdWriteTimestamp(var21, 1, this.fouggtEMVC, var1.index * 2);
         }

         VK12.vkCmdBindPipeline(var21, 1, this.fjweaaFqtE.pipeline());
         CVoUnjoBDF.NytyOAgrwB[] var25 = var1.host != null
            ? new CVoUnjoBDF.NytyOAgrwB[]{this.data, var1.fDxeancCzo, var1.fswJWuVHqg, var6 ? var1.ftSwhVLMeB : this.fIIlrToPwS, var1.host}
            : new CVoUnjoBDF.NytyOAgrwB[]{this.data, var1.fDxeancCzo, var1.fswJWuVHqg, var6 ? var1.ftSwhVLMeB : this.fIIlrToPwS};
         org.lwjgl.vulkan.VkWriteDescriptorSet.Buffer var11 = VkWriteDescriptorSet.calloc(var25.length, var23);

         for (int var12 = 0; var12 < var25.length; var12++) {
            ((VkWriteDescriptorSet)var11.get(var12))
               .sType$Default()
               .dstBinding(var12)
               .descriptorCount(1)
               .descriptorType(7)
               .pBufferInfo(VkDescriptorBufferInfo.calloc(1, var23).buffer(var25[var12].handle()).offset(0L).range(-1L));
         }

         KHRPushDescriptor.vkCmdPushDescriptorSetKHR(var21, 1, this.fjweaaFqtE.layout(), 0, var11);
         if (var6) {
            int var26 = var17 * 289;
            VK12.vkCmdPushConstants(var21, this.fjweaaFqtE.layout(), 32, 0, var23.ints(4, var26, var17, 0));
            VK12.vkCmdDispatch(var21, (var26 + 63) / 64, 1, 1);
            org.lwjgl.vulkan.VkMemoryBarrier.Buffer var13 = VkMemoryBarrier.calloc(1, var23).sType$Default().srcAccessMask(64).dstAccessMask(32);
            VK12.vkCmdPipelineBarrier(var21, 2048, 2048, 0, var13, null, null);
         }

         VK12.vkCmdPushConstants(var21, this.fjweaaFqtE.layout(), 32, 0, var23.ints(1, var19, var6 ? var17 : 0, 0));
         VK12.vkCmdDispatch(var21, (var19 + 63) / 64, 1, 1);
         org.lwjgl.vulkan.VkMemoryBarrier.Buffer var27 = VkMemoryBarrier.calloc(1, var23).sType$Default().srcAccessMask(64).dstAccessMask(8192);
         VK12.vkCmdPipelineBarrier(var21, 2048, 16384, 0, var27, null, null);
         if (this.fouggtEMVC != 0L) {
            VK12.vkCmdWriteTimestamp(var21, 8192, this.fouggtEMVC, var1.index * 2 + 1);
         }

         CVoUnjoBDF.mvVTEFXEWY(VK12.vkEndCommandBuffer(var21), "vkEndCommandBuffer");
         var1.value = ++this.fTNhwijQHD;
         VkTimelineSemaphoreSubmitInfo var28 = VkTimelineSemaphoreSubmitInfo.calloc(var23).sType$Default().pSignalSemaphoreValues(var23.longs(var1.value));
         VkSubmitInfo var14 = VkSubmitInfo.calloc(var23)
            .sType$Default()
            .pNext(var28.address())
            .pCommandBuffers(var23.pointers(var21))
            .pSignalSemaphores(var23.longs(this.fiwOxYDvDy));
         CVoUnjoBDF.mvVTEFXEWY(VK12.vkQueueSubmit(this.fjEKtcGcxR.vkQueue(), var14, 0L), "vkQueueSubmit");
         var1.fAhuwCZqId = true;
      } catch (Throwable var16) {
         if (var23 != null) {
            try {
               var23.close();
            } catch (Throwable var15) {
               var16.addSuppressed(var15);
            }
         }

         throw var16;
      }

      if (var23 != null) {
         var23.close();
      }

      return var17;
   }

   @Override
   public void explain(int var1, int var2, int var3, int var4) {
      if (!this.fdYcBVXMjm && this.faIOhCrwii.hostInputCount() == 0) {
         Thread var5 = new Thread(() -> CpHSGxqZyq.mXSTcIOlfw(this.compiled, this::mAmsLzGNHD, var1, var2, var3, var4), "SGVulkanite gpu explain");
         var5.setDaemon(true);
         var5.setPriority(1);
         var5.start();
      }
   }

   private float[] mAmsLzGNHD(CajPVdwCXO var1, int var2, int var3, int[] var4, int var5) {
      boolean var6 = var1 == this.compiled.program();
      CVoUnjoBDF.NBoWKlYjtt var7 = null;
      if (!var6) {
         ByteBuffer var8 = CVoUnjoBDF.mNBSDEndTQ(var1.source, "seedgen-density-probe.comp", false);

         try {
            var7 = CVoUnjoBDF.mFLvkFBAlM(this.foYXVwtrUI, var8, 4, 16);
         } finally {
            MemoryUtil.memFree(var8);
         }
      }

      CVoUnjoBDF.NBoWKlYjtt var38 = var6 ? this.fjweaaFqtE : var7;
      CVoUnjoBDF.NytyOAgrwB var9 = this.data;
      if (!var6) {
         var9 = CVoUnjoBDF.mHgLHrageO(this.fwwByKkEPY, var1.data.length * 4L, 32, true);
         var9.bytes().asIntBuffer().put(var1.data);
         var9.flush(this.fwwByKkEPY);
      }

      CVoUnjoBDF.NytyOAgrwB var10 = CVoUnjoBDF.mHgLHrageO(this.fwwByKkEPY, var4.length * 4L, 32, true);
      var10.bytes().asIntBuffer().put(var4);
      var10.flush(this.fwwByKkEPY);
      CVoUnjoBDF.NytyOAgrwB var11 = CVoUnjoBDF.mHgLHrageO(this.fwwByKkEPY, Math.max(16L, var5 * 4L), 32, true);
      long var12 = CVoUnjoBDF.mfXJpFSzkG(this.foYXVwtrUI);

      float[] var24;
      try {
         MemoryStack var14 = MemoryStack.stackPush();

         try {
            LongBuffer var15 = var14.mallocLong(1);
            CVoUnjoBDF.mvVTEFXEWY(
               VK12.vkCreateCommandPool(
                  this.foYXVwtrUI, VkCommandPoolCreateInfo.calloc(var14).sType$Default().queueFamilyIndex(this.fjEKtcGcxR.queueFamilyIndex()), null, var15
               ),
               "vkCreateCommandPool"
            );
            long var16 = var15.get(0);
            PointerBuffer var18 = var14.mallocPointer(1);
            CVoUnjoBDF.mvVTEFXEWY(
               VK12.vkAllocateCommandBuffers(
                  this.foYXVwtrUI, VkCommandBufferAllocateInfo.calloc(var14).sType$Default().commandPool(var16).level(0).commandBufferCount(1), var18
               ),
               "vkAllocateCommandBuffers"
            );
            VkCommandBuffer var19 = new VkCommandBuffer(var18.get(0), this.foYXVwtrUI);
            CVoUnjoBDF.mvVTEFXEWY(VK12.vkBeginCommandBuffer(var19, VkCommandBufferBeginInfo.calloc(var14).sType$Default().flags(1)), "vkBeginCommandBuffer");
            VK12.vkCmdBindPipeline(var19, 1, var38.pipeline());
            CVoUnjoBDF.NytyOAgrwB[] var20 = new CVoUnjoBDF.NytyOAgrwB[]{var9, var10, this.fIIlrToPwS, var11};
            org.lwjgl.vulkan.VkWriteDescriptorSet.Buffer var21 = VkWriteDescriptorSet.calloc(var20.length, var14);

            for (int var22 = 0; var22 < var20.length; var22++) {
               ((VkWriteDescriptorSet)var21.get(var22))
                  .sType$Default()
                  .dstBinding(var22)
                  .descriptorCount(1)
                  .descriptorType(7)
                  .pBufferInfo(VkDescriptorBufferInfo.calloc(1, var14).buffer(var20[var22].handle()).offset(0L).range(-1L));
            }

            KHRPushDescriptor.vkCmdPushDescriptorSetKHR(var19, 1, var38.layout(), 0, var21);
            VK12.vkCmdPushConstants(var19, var38.layout(), 32, 0, var14.ints(var2, var3, 0, 0));
            VK12.vkCmdDispatch(var19, (var3 + 63) / 64, 1, 1);
            org.lwjgl.vulkan.VkMemoryBarrier.Buffer var39 = VkMemoryBarrier.calloc(1, var14).sType$Default().srcAccessMask(64).dstAccessMask(8192);
            VK12.vkCmdPipelineBarrier(var19, 2048, 16384, 0, var39, null, null);
            CVoUnjoBDF.mvVTEFXEWY(VK12.vkEndCommandBuffer(var19), "vkEndCommandBuffer");
            CompletableFuture.runAsync(
                  () -> {
                     if (this.fdYcBVXMjm) {
                        throw new IllegalStateException("GPU terrain is closed");
                     }

                     MemoryStack var4x = MemoryStack.stackPush();

                     try {
                        VkTimelineSemaphoreSubmitInfo var5x = VkTimelineSemaphoreSubmitInfo.calloc(var4x)
                           .sType$Default()
                           .pSignalSemaphoreValues(var4x.longs(1L));
                        CVoUnjoBDF.mvVTEFXEWY(
                           VK12.vkQueueSubmit(
                              this.fjEKtcGcxR.vkQueue(),
                              VkSubmitInfo.calloc(var4x)
                                 .sType$Default()
                                 .pNext(var5x.address())
                                 .pCommandBuffers(var4x.pointers(var19))
                                 .pSignalSemaphores(var4x.longs(var12)),
                              0L
                           ),
                           "vkQueueSubmit"
                        );
                        CVoUnjoBDF.mvVTEFXEWY(
                           VK12.vkWaitSemaphores(
                              this.foYXVwtrUI,
                              VkSemaphoreWaitInfo.calloc(var4x).sType$Default().semaphoreCount(1).pSemaphores(var4x.longs(var12)).pValues(var4x.longs(1L)),
                              10000000000L
                           ),
                           "vkWaitSemaphores"
                        );
                     } catch (Throwable var8x) {
                        if (var4x != null) {
                           try {
                              var4x.close();
                           } catch (Throwable var7x) {
                              var8x.addSuppressed(var7x);
                           }
                        }

                        throw var8x;
                     }

                     if (var4x != null) {
                        var4x.close();
                     }
                  },
                  Minecraft.getInstance()
               )
               .join();
            VK12.vkDestroyCommandPool(this.foYXVwtrUI, var16, null);
            float[] var23 = new float[var5];
            var11.bytes().asFloatBuffer().get(var23);
            var24 = var23;
         } catch (Throwable var36) {
            if (var14 != null) {
               try {
                  var14.close();
               } catch (Throwable var34) {
                  var36.addSuppressed(var34);
               }
            }

            throw var36;
         }

         if (var14 != null) {
            var14.close();
         }
      } finally {
         VK12.vkDestroySemaphore(this.foYXVwtrUI, var12, null);
         var10.free(this.fwwByKkEPY);
         var11.free(this.fwwByKkEPY);
         if (!var6) {
            var9.free(this.fwwByKkEPY);
            VK12.vkDestroyPipeline(this.foYXVwtrUI, var7.pipeline(), null);
         }
      }

      return var24;
   }

   @Override
   public void close() {
      synchronized (this) {
         if (this.fdYcBVXMjm) {
            return;
         }

         this.fdYcBVXMjm = true;
         this.notifyAll();
      }

      try {
         this.fOpFThlVgk.join(2000L);
      } catch (InterruptedException var6) {
         Thread.currentThread().interrupt();
      }

      MemoryStack var1 = MemoryStack.stackPush();

      try {
         VK12.vkWaitSemaphores(
            this.foYXVwtrUI,
            VkSemaphoreWaitInfo.calloc(var1).sType$Default().semaphoreCount(1).pSemaphores(var1.longs(this.fiwOxYDvDy)).pValues(var1.longs(this.fTNhwijQHD)),
            5000000000L
         );
      } catch (Throwable var7) {
         if (var1 != null) {
            try {
               var1.close();
            } catch (Throwable var5) {
               var7.addSuppressed(var5);
            }
         }

         throw var7;
      }

      if (var1 != null) {
         var1.close();
      }

      for (CMmsCFhYtw.NdNwbfCKii var4 : this.fuuUAJNZBT) {
         var4.fnTQTEleot.forEach(var0 -> var0.complete(null));
         var4.fDxeancCzo.free(this.fwwByKkEPY);
         var4.fswJWuVHqg.free(this.fwwByKkEPY);
         if (var4.host != null) {
            var4.host.free(this.fwwByKkEPY);
         }
      }

      while ((var10 = this.fvlTaOrLgk.poll()) != null) {
         var10.complete(null);
      }

      VK12.vkDestroyCommandPool(this.foYXVwtrUI, this.fSNOjtXiga, null);
      VK12.vkDestroySemaphore(this.foYXVwtrUI, this.fiwOxYDvDy, null);
      if (this.fouggtEMVC != 0L) {
         VK12.vkDestroyQueryPool(this.foYXVwtrUI, this.fouggtEMVC, null);
      }

      this.fjweaaFqtE.destroy(this.foYXVwtrUI);
      this.data.free(this.fwwByKkEPY);
      this.fIIlrToPwS.free(this.fwwByKkEPY);
   }

   private static final class NdNwbfCKii {
      CVoUnjoBDF.NytyOAgrwB fDxeancCzo;
      CVoUnjoBDF.NytyOAgrwB fswJWuVHqg;
      CVoUnjoBDF.NytyOAgrwB ftSwhVLMeB;
      CVoUnjoBDF.@Nullable NytyOAgrwB host;
      VkCommandBuffer fmsQnuMRND;
      int index;
      long value;
      boolean fAhuwCZqId;
      final List<CRGVAdpMFZ.NFYeNeHRUL> fnTQTEleot = new ArrayList<>();
   }
}
