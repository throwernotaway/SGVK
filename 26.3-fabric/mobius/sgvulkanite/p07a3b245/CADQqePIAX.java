package mobius.sgvulkanite.p07a3b245;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.backend.vulkan.VulkanCommandEncoder;
import com.mojang.renderpearl.backend.vulkan.VulkanDevice;
import com.mojang.renderpearl.backend.vulkan.VulkanGpuBuffer;
import com.mojang.renderpearl.backend.vulkan.VulkanGpuSampler;
import com.mojang.renderpearl.backend.vulkan.VulkanGpuTextureView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.ShaderPacks;
import mobius.sgvulkanite.p8d138c6b.CoDXcOWLVx;
import mobius.sgvulkanite.p8d138c6b.CvRHpTQXHG;
import mobius.sgvulkanite.p8d138c6b.CyirrmtdLu;
import mobius.sgvulkanite.pc9507663.CNFwdzIlkO;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.vulkan.KHRPushDescriptor;
import org.lwjgl.vulkan.VK12;
import org.lwjgl.vulkan.VkCommandBuffer;
import org.lwjgl.vulkan.VkDescriptorBufferInfo;
import org.lwjgl.vulkan.VkDescriptorImageInfo;
import org.lwjgl.vulkan.VkWriteDescriptorSet;
import org.lwjgl.vulkan.VkWriteDescriptorSet.Buffer;

public final class CADQqePIAX implements CoDXcOWLVx {
   private static final int fIiXdjZCZP = 52;
   private static final int fQzwvknQzc = 208;
   private static final int fEklvawMsg = 0;
   private static final int fvuDyRnBXu = 262144;
   private static final int fdIVKQtHrt = 1;
   private static final int ftBheKQZCB = 2;
   private static final int fcVZkLxMqm = 3;
   private static final int fRuLkQpQWj = 65535;
   private final VulkanDevice fXEEaSnzXn;
   private final CVoUnjoBDF.NBoWKlYjtt faZwiipsPM;
   private final CVoUnjoBDF.@Nullable NBoWKlYjtt models;
   private final CVoUnjoBDF.NBoWKlYjtt fuxYRDpMes;
   private final CVoUnjoBDF.NytyOAgrwB fIperTKqJF;
   private final CVoUnjoBDF.NytyOAgrwB fHannriDDS;
   private final CVoUnjoBDF.NytyOAgrwB vanilla;
   private final CVoUnjoBDF.NytyOAgrwB fyuRUlRnuu;
   private final GpuBuffer[] fNjoTxeCRA = new GpuBuffer[3];
   private final int[] fGrqSSsvQo = new int[]{262144, 65536, 16384};
   private final List<Object[]> fWUbUXLOKH = new ArrayList<>();
   private long fpFytedsBA;
   private @Nullable Object idSource;
   private int fWVYldDnIv;
   private long fkdWaFWfOW = Long.MIN_VALUE;
   private boolean fRisfOGEOy;
   private static final int fwsehsmgFB = 96;

   private CADQqePIAX(VulkanDevice var1) {
      this.fXEEaSnzXn = var1;
      String var2 = CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/pack/pack_expand.comp")
         + CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/pack/pack_quad.glsl")
         + CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/pack/pack_expand_main.comp");
      ByteBuffer var3 = CVoUnjoBDF.mQNioeeZze(var2, "pack_expand.comp");

      try {
         this.faZwiipsPM = CVoUnjoBDF.mJAvVnSuvq(var1.vkDevice(), var3, 8, 1, 96);
      } finally {
         MemoryUtil.memFree(var3);
      }

      CVoUnjoBDF.NBoWKlYjtt var4 = null;

      try {
         String var5 = CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/pack/pack_expand.comp").replaceFirst("\n", "\n#define PACK_MODELS\n")
            + CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/pack/pack_quad.glsl")
            + CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/pack/pack_model.glsl")
            + CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/pack/pack_expand_main.comp");
         ByteBuffer var6 = CVoUnjoBDF.mQNioeeZze(var5, "pack_expand.comp models");

         try {
            var4 = CVoUnjoBDF.mJAvVnSuvq(var1.vkDevice(), var6, 9, 1, 96);
         } finally {
            MemoryUtil.memFree(var6);
         }
      } catch (RuntimeException var23) {
         SGVulkanite.LOGGER.warn("No block model quads with shader packs on Vulkan", var23);
      }

      this.models = var4;
      ByteBuffer var25 = CVoUnjoBDF.mQNioeeZze(CVoUnjoBDF.mpCQWSzSah("/assets/sgvulkanite/compute/pack_groups.comp"), "pack_groups.comp");

      try {
         this.fuxYRDpMes = CVoUnjoBDF.mFLvkFBAlM(var1.vkDevice(), var25, 2, 16);
      } finally {
         MemoryUtil.memFree(var25);
      }

      this.fIperTKqJF = CVoUnjoBDF.mHgLHrageO(var1, 16L, 288, false);
      this.fHannriDDS = CVoUnjoBDF.mHgLHrageO(var1, 65536L, 32, true);
      this.vanilla = CVoUnjoBDF.mHgLHrageO(var1, CvRHpTQXHG.PYRAMID_BYTES, 32, true);
      this.fyuRUlRnuu = CVoUnjoBDF.mHgLHrageO(var1, 64L, 32, true);

      for (int var26 = 0; var26 < 3; var26++) {
         this.fNjoTxeCRA[var26] = mLTGTTOIGM(this.fGrqSSsvQo[var26]);
      }
   }

   public static @Nullable CADQqePIAX tryCreate() {
      VulkanDevice var0 = CVoUnjoBDF.device();
      if (var0 == null) {
         return null;
      }

      try {
         return new CADQqePIAX(var0);
      } catch (RuntimeException var2) {
         SGVulkanite.LOGGER.warn("No LODs with shader packs on Vulkan, their vertices could not be built", var2);
         return null;
      }
   }

   private static GpuBuffer mLTGTTOIGM(int var0) {
      return RenderSystem.getDevice().createBuffer(() -> "SGVulkanite pack terrain", 288, var0 * 208L);
   }

   @Override
   public void voxyLayout(boolean var1) {
      this.fRisfOGEOy = var1;
   }

   @Override
   public GpuBuffer vertices(int var1) {
      return this.fNjoTxeCRA[var1];
   }

   @Override
   public int capacity(int var1) {
      return this.fGrqSSsvQo[var1];
   }

   @Override
   public void reserve(int var1, int var2) {
      if (var2 > this.fGrqSSsvQo[var1]) {
         int var3 = this.fGrqSSsvQo[var1];

         while (var3 < var2) {
            var3 += var3 >> 1;
         }

         this.fWUbUXLOKH.add(new Object[]{this.fNjoTxeCRA[var1], this.fpFytedsBA + 4L});
         this.fGrqSSsvQo[var1] = var3;
         this.fNjoTxeCRA[var1] = mLTGTTOIGM(var3);
      }
   }

   @Override
   public void beginFrame() {
      this.fpFytedsBA++;
      this.fWUbUXLOKH.removeIf(var1 -> {
         if ((Long)var1[1] > this.fpFytedsBA) {
            return false;
         }

         ((GpuBuffer)var1[0]).close();
         return true;
      });
   }

   @Override
   public void syncIds(CNFwdzIlkO var1) {
      Object var2 = ShaderPacks.blockIdSource();
      int var3 = var1.count();
      boolean var4 = !Objects.equals(var2, this.idSource);
      if (var4 || var3 != this.fWVYldDnIv) {
         int var5 = var4 ? 0 : this.fWVYldDnIv;
         int[] var6 = new int[var3];
         ShaderPacks.blockIds(var1, var5, var3, var6);
         this.fHannriDDS.bytes().asIntBuffer().put(var5, var6, var5, var3 - var5);
         this.fHannriDDS.flush(this.fXEEaSnzXn);
         this.idSource = var2;
         this.fWVYldDnIv = var3;
      }
   }

   @Override
   public void syncMask(ByteBuffer var1, long var2) {
      if (var2 != this.fkdWaFWfOW) {
         this.vanilla.bytes().put(0, var1.duplicate().clear(), 0, Math.min(var1.capacity(), (int)this.vanilla.size()));
         this.vanilla.flush(this.fXEEaSnzXn);
         this.fkdWaFWfOW = var2;
      }
   }

   @Override
   public void expandRuns(CoDXcOWLVx.Frame var1, int var2, List<GpuBuffer> var3, int[] var4, int var5) {
      if (var5 != 0) {
         this.mHeQplQhbx(var1, (var6, var7) -> {
            int var8 = 0;
            int var9 = -1;

            for (int var10 = 0; var10 < var5; var10++) {
               int var11 = var4[var10 * 3];
               int var12 = var4[var10 * 3 + 2] * 4;
               if (var11 != var9) {
                  this.moPrrZEliN(var6, var7, var1, ((VulkanGpuBuffer)var3.get(var11)).vkBuffer(), var2, this.fyuRUlRnuu.handle());
                  var9 = var11;
               }

               this.mUcGbNHdxy(var6, var7, var1, var2, var4[var10 * 3 + 1] * 4, var12, var8, var12);
               var8 += var12;
            }
         });
      }
   }

   @Override
   public boolean modelsOn() {
      return this.models != null;
   }

   @Override
   public void expandModels(CoDXcOWLVx.Frame var1, List<GpuBuffer> var2, int[] var3, int var4, GpuBuffer var5) {
      CVoUnjoBDF.NBoWKlYjtt var6 = this.models;
      if (var4 != 0 && var6 != null) {
         long var7 = ((VulkanGpuBuffer)var5).vkBuffer();
         this.mHeQplQhbx(var1, (var8, var9) -> {
            VK12.vkCmdBindPipeline(var8, 1, var6.pipeline());
            int var10 = 0;
            int var11 = -1;

            for (int var12 = 0; var12 < var4; var12++) {
               int var13 = var3[var12 * 3];
               int var14 = var3[var12 * 3 + 2] * 4;
               if (var13 != var11) {
                  MemoryStack var15 = var9.push();

                  try {
                     this.miFapkIVwm(var8, var1, ((VulkanGpuBuffer)var2.get(var13)).vkBuffer(), 2, this.fyuRUlRnuu.handle(), var15, var6, var7);
                  } catch (Throwable var21) {
                     if (var15 != null) {
                        try {
                           var15.close();
                        } catch (Throwable var19) {
                           var21.addSuppressed(var19);
                        }
                     }

                     throw var21;
                  }

                  if (var15 != null) {
                     var15.close();
                  }

                  var11 = var13;
               }

               MemoryStack var22 = var9.push();

               try {
                  this.mzShevobYY(var8, var1, 2, var3[var12 * 3 + 1] * 4, var14, var10, var14, var22, var6);
               } catch (Throwable var20) {
                  if (var22 != null) {
                     try {
                        var22.close();
                     } catch (Throwable var18) {
                        var20.addSuppressed(var18);
                     }
                  }

                  throw var20;
               }

               if (var22 != null) {
                  var22.close();
               }

               var10 += var14;
            }
         });
      }
   }

   @Override
   public void expandVisible(CoDXcOWLVx.Frame var1, GpuBuffer var2, GpuBuffer var3) {
      long var4 = ((VulkanGpuBuffer)var3).vkBuffer();
      this.mHeQplQhbx(
         var1,
         (var5, var6) -> {
            VK12.vkCmdBindPipeline(var5, 1, this.fuxYRDpMes.pipeline());
            Buffer var7 = VkWriteDescriptorSet.calloc(2, var6);
            long[] var8 = new long[]{var4, this.fIperTKqJF.handle()};

            for (int var9 = 0; var9 < 2; var9++) {
               ((VkWriteDescriptorSet)var7.get(var9))
                  .sType$Default()
                  .dstBinding(var9)
                  .descriptorCount(1)
                  .descriptorType(7)
                  .pBufferInfo(VkDescriptorBufferInfo.calloc(1, var6).buffer(var8[var9]).offset(0L).range(-1L));
            }

            KHRPushDescriptor.vkCmdPushDescriptorSetKHR(var5, 1, this.fuxYRDpMes.layout(), 0, var7);
            VK12.vkCmdPushConstants(var5, this.fuxYRDpMes.layout(), 32, 0, var6.ints(this.fGrqSSsvQo[0], 0, 0, 0));
            VK12.vkCmdDispatch(var5, 1, 1, 1);
            VulkanCommandEncoder.memoryBarrier(var5, var6);
            VK12.vkCmdBindPipeline(var5, 1, this.faZwiipsPM.pipeline());
            this.moPrrZEliN(var5, var6, var1, ((VulkanGpuBuffer)var2).vkBuffer(), 0, var4);
            this.mUcGbNHdxy(var5, var6, var1, 0, 0, -1, 0, 0);
            VK12.vkCmdDispatchIndirect(var5, this.fIperTKqJF.handle(), 0L);
         }
      );
   }

   private void mHeQplQhbx(CoDXcOWLVx.Frame var1, CADQqePIAX.NEmsCDdWAf var2) {
      VulkanCommandEncoder var3 = CVoUnjoBDF.encoder(this.fXEEaSnzXn);
      VkCommandBuffer var4 = var3.allocateAndBeginTransientCommandBuffer();
      MemoryStack var5 = MemoryStack.stackPush();

      try {
         VulkanCommandEncoder.memoryBarrier(var4, var5);
         VK12.vkCmdBindPipeline(var4, 1, this.faZwiipsPM.pipeline());
         var2.record(var4, var5);
         VulkanCommandEncoder.memoryBarrier(var4, var5);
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

      CVoUnjoBDF.mvVTEFXEWY(VK12.vkEndCommandBuffer(var4), "vkEndCommandBuffer");
      var3.execute(var4);
   }

   private void moPrrZEliN(VkCommandBuffer var1, MemoryStack var2, CoDXcOWLVx.Frame var3, long var4, int var6, long var7) {
      MemoryStack var9 = var2.push();

      try {
         this.mSERYChGie(var1, var3, var4, var6, var7, var9);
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

   private void mSERYChGie(VkCommandBuffer var1, CoDXcOWLVx.Frame var2, long var3, int var5, long var6, MemoryStack var8) {
      this.miFapkIVwm(var1, var2, var3, var5, var6, var8, this.faZwiipsPM, 0L);
   }

   private void miFapkIVwm(
      VkCommandBuffer var1, CoDXcOWLVx.Frame var2, long var3, int var5, long var6, MemoryStack var8, CVoUnjoBDF.NBoWKlYjtt var9, long var10
   ) {
      long[] var12 = new long[]{
         var3,
         ((VulkanGpuBuffer)var2.modelData()).vkBuffer(),
         ((VulkanGpuBuffer)var2.biomeData()).vkBuffer(),
         this.fHannriDDS.handle(),
         ((VulkanGpuBuffer)var2.tileMasks()).vkBuffer(),
         this.vanilla.handle(),
         ((VulkanGpuBuffer)this.fNjoTxeCRA[var5]).vkBuffer(),
         var6
      };
      long[] var13 = var10 != 0L ? Arrays.copyOf(var12, var12.length + 1) : var12;
      if (var10 != 0L) {
         var13[var12.length] = var10;
      }

      Buffer var14 = VkWriteDescriptorSet.calloc(var13.length + 1, var8);

      for (int var15 = 0; var15 < var13.length; var15++) {
         ((VkWriteDescriptorSet)var14.get(var15))
            .sType$Default()
            .dstBinding(var15)
            .descriptorCount(1)
            .descriptorType(7)
            .pBufferInfo(VkDescriptorBufferInfo.calloc(1, var8).buffer(var13[var15]).offset(0L).range(-1L));
      }

      long var17 = ((VulkanGpuSampler)RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)).vkSampler();
      ((VkWriteDescriptorSet)var14.get(var13.length))
         .sType$Default()
         .dstBinding(var13.length)
         .descriptorCount(1)
         .descriptorType(1)
         .pImageInfo(VkDescriptorImageInfo.calloc(1, var8).sampler(var17).imageView(((VulkanGpuTextureView)var2.tintMask()).vkImageView()).imageLayout(1));
      KHRPushDescriptor.vkCmdPushDescriptorSetKHR(var1, 1, var9.layout(), 0, var14);
   }

   private void mUcGbNHdxy(VkCommandBuffer var1, MemoryStack var2, CoDXcOWLVx.Frame var3, int var4, int var5, int var6, int var7, int var8) {
      MemoryStack var9 = var2.push();

      try {
         this.mSfsLDYNHq(var1, var3, var4, var5, var6, var7, var8, var9);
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

   private void mSfsLDYNHq(VkCommandBuffer var1, CoDXcOWLVx.Frame var2, int var3, int var4, int var5, int var6, int var7, MemoryStack var8) {
      this.mzShevobYY(var1, var2, var3, var4, var5, var6, var7, var8, this.faZwiipsPM);
   }

   private void mzShevobYY(
      VkCommandBuffer var1, CoDXcOWLVx.Frame var2, int var3, int var4, int var5, int var6, int var7, MemoryStack var8, CVoUnjoBDF.NBoWKlYjtt var9
   ) {
      int var10 = (int)Math.floor(var2.camX());
      int var11 = (int)Math.floor(var2.camY());
      int var12 = (int)Math.floor(var2.camZ());
      ByteBuffer var13 = var8.malloc(96);
      var13.putInt(0, var10).putInt(4, var11).putInt(8, var12).putInt(12, this.fGrqSSsvQo[var3] * 4);
      var13.putFloat(16, (float)(var2.camX() - var10)).putFloat(20, (float)(var2.camY() - var11)).putFloat(24, (float)(var2.camZ() - var12)).putFloat(28, 0.0F);
      var13.putInt(32, var2.maskX()).putInt(36, var2.maskZ()).putInt(40, 128).putInt(44, var2.maskValid() ? 1 : 0);
      var13.putInt(48, var4).putInt(52, var5).putInt(56, var6).putInt(60, !ShaderPacks.vitrailPack() ? (this.fRisfOGEOy ? 3 : 0) : (this.fRisfOGEOy ? 2 : 1));
      var13.putFloat(64, CyirrmtdLu.mDETAOOocU()).putFloat(68, CyirrmtdLu.mhNfTqseDV()).putFloat(72, CyirrmtdLu.mjHpczyPia(var2.camY())).putFloat(76, 0.0F);
      float[] var14 = var2.modelFar();
      var13.putFloat(80, var14[0]).putFloat(84, var14[1]).putFloat(88, var14[2]).putFloat(92, var14[3]);
      VK12.vkCmdPushConstants(var1, var9.layout(), 32, 0, var13);
      int var15 = (var7 + 63) / 64;
      if (var15 > 0) {
         VK12.vkCmdDispatch(var1, Math.min(var15, 65535), (var15 + 65535 - 1) / 65535, 1);
      }
   }

   @Override
   public void close() {
      this.faZwiipsPM.destroy(this.fXEEaSnzXn.vkDevice());
      if (this.models != null) {
         this.models.destroy(this.fXEEaSnzXn.vkDevice());
      }

      this.fuxYRDpMes.destroy(this.fXEEaSnzXn.vkDevice());
      this.fIperTKqJF.free(this.fXEEaSnzXn);
      this.fHannriDDS.free(this.fXEEaSnzXn);
      this.vanilla.free(this.fXEEaSnzXn);
      this.fyuRUlRnuu.free(this.fXEEaSnzXn);

      for (GpuBuffer var4 : this.fNjoTxeCRA) {
         var4.close();
      }

      for (Object[] var6 : this.fWUbUXLOKH) {
         ((GpuBuffer)var6[0]).close();
      }

      this.fWUbUXLOKH.clear();
   }

   private interface NEmsCDdWAf {
      void record(VkCommandBuffer var1, MemoryStack var2);
   }
}
