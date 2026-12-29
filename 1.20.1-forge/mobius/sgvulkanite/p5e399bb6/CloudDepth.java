package mobius.sgvulkanite.p5e399bb6;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import mobius.sgvulkanite.blaze.CFIeSHNwFF;
import mobius.sgvulkanite.blaze.CKcoPstMrd;
import mobius.sgvulkanite.blaze.CLkIGyQdGq;
import mobius.sgvulkanite.blaze.CPvxafAVlw;
import mobius.sgvulkanite.blaze.CQcDjRsAXb;
import mobius.sgvulkanite.blaze.CTUXqFoPcK;
import mobius.sgvulkanite.blaze.CWcwFYNLpv;
import mobius.sgvulkanite.blaze.CmVZzDmnyo;
import mobius.sgvulkanite.blaze.CnVKmnXYTe;
import mobius.sgvulkanite.blaze.CpcybJLCGT;
import mobius.sgvulkanite.blaze.CrllykCymp;
import mobius.sgvulkanite.blaze.CtCLYdDNsl;
import mobius.sgvulkanite.blaze.CxHGaixtWg;
import mobius.sgvulkanite.blaze.CyVZeQdvCb;
import mobius.sgvulkanite.blaze.CyWPvCSZrq;
import mobius.sgvulkanite.compat.vulkanmod.VulkanMod;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryStack;

public final class CloudDepth {
   private static final CnVKmnXYTe MERGE = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_cloud_depth"))
      .mwXLxntGWg("CloudDepth", CyVZeQdvCb.UNIFORM_BUFFER)
      .meXgnJHCEh("MainDepth")
      .meXgnJHCEh("LodDepth")
      .mADrVuFPTz(id("core/lod_cloud_depth"))
      .mdeNspYWxK(id("core/lod_cloud_depth"))
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .mDuEIKoiKn(false)
      .maLRTNeYWf(CWcwFYNLpv.LEQUAL_DEPTH_TEST)
      .mzdklsJvik(true)
      .mGnFhmvJxu();
   private static final int UBO_SIZE = 80;
   private static final boolean ON = !"false".equals(System.getProperty("sgvulkanite.clouddepth"));
   private static final boolean ZERO = Boolean.getBoolean("sgvulkanite.clouddepthzero");
   public static int merged;
   private static final Matrix4f lodToVanilla = new Matrix4f();
   private static boolean ready;
   private static boolean ownBound;
   private static @Nullable CpcybJLCGT depth;
   private static @Nullable CxHGaixtWg depthView;
   private static @Nullable CpcybJLCGT color;
   private static @Nullable CxHGaixtWg colorView;
   private static @Nullable CmVZzDmnyo ubo;

   private CloudDepth() {
   }

   public static void frame(Matrix4fc var0, Matrix4fc var1, boolean var2, boolean var3) {
      ready = !var3;
      if (!var3) {
         Matrix4f var4 = new Matrix4f();
         if (!var2) {
            var4.m22(0.5F).m32(0.5F);
         }

         lodToVanilla.set(var0).mul(var4.mul(var1).invert());
      }
   }

   public static void beforeClouds(@Nullable RenderTarget var0) {
      ownBound = false;
      if (ready && ON) {
         ready = false;
         if (var0 != null || !VulkanMod.ON) {
            CxHGaixtWg var1 = CwjcJoXDeI.lodDepth();
            RenderTarget var2 = Minecraft.m_91087_().m_91385_();
            RenderTarget var3 = var0 != null ? var0 : var2;
            int var4 = var3.f_83915_;
            int var5 = var3.f_83916_;
            if (var1 != null && var1.getWidth(0) == var4 && var1.getHeight(0) == var5 && var2.f_83915_ == var4 && var2.f_83916_ == var5) {
               CtCLYdDNsl var6 = CPvxafAVlw.mMAxWgrHKK().createCommandEncoder();
               CxHGaixtWg var7;
               CxHGaixtWg var8;
               if (var0 != null) {
                  var7 = CQcDjRsAXb.mLdMugLOKZ(var0);
                  var8 = CQcDjRsAXb.mcghaeRFHu(var0);
               } else {
                  ensure(var4, var5);
                  var7 = depthView;
                  var8 = colorView;
               }

               if (ubo == null) {
                  ubo = CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite cloud depth", 136, 80L);
               }

               MemoryStack var9 = MemoryStack.stackPush();

               try {
                  var6.writeToBuffer(
                     ubo.slice(), CrllykCymp.mFpbUhcPMi(var9, 80).mYDWrBLCfY(lodToVanilla).mnbCXTbidV(var4, var5, ZERO ? 1.0F : 0.0F, 0.0F).get()
                  );
               } catch (Throwable var15) {
                  if (var9 != null) {
                     try {
                        var9.close();
                     } catch (Throwable var13) {
                        var15.addSuppressed(var13);
                     }
                  }

                  throw var15;
               }

               if (var9 != null) {
                  var9.close();
               }

               try (CKcoPstMrd var16 = var6.createRenderPass(() -> "SGVulkanite cloud depth", var8, OptionalInt.empty(), var7, OptionalDouble.of(1.0))) {
                  var16.setPipeline(MERGE);
                  var16.setUniform("CloudDepth", ubo);
                  var16.bindTexture("MainDepth", CQcDjRsAXb.mLdMugLOKZ(var2), CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
                  var16.bindTexture("LodDepth", var1, CPvxafAVlw.mVGYCwsAut().mtspbtgzWs(CFIeSHNwFF.NEAREST));
                  var16.draw(0, 3);
               }

               VulkanMod.settle();
               merged++;
               if (var0 != null) {
                  var0.m_83947_(false);
               } else {
                  ownBound = true;
                  cloudsBound();
               }
            }
         }
      }
   }

   public static void cloudsBound() {
      if (ownBound) {
         GlStateManager._glBindFramebuffer(36160, CyWPvCSZrq.muGAwALEGh(CQcDjRsAXb.mcghaeRFHu(Minecraft.m_91087_().m_91385_()), depthView));
         GlStateManager._viewport(0, 0, depthView.getWidth(0), depthView.getHeight(0));
      }
   }

   public static void afterClouds() {
      if (ownBound) {
         ownBound = false;
         Minecraft.m_91087_().m_91385_().m_83947_(true);
      }
   }

   private static void ensure(int var0, int var1) {
      if (depth == null || depth.getWidth(0) != var0 || depth.getHeight(0) != var1) {
         if (depth != null) {
            CpcybJLCGT var2 = depth;
            CxHGaixtWg var3 = depthView;
            CpcybJLCGT var4 = color;
            CxHGaixtWg var5 = colorView;
            CPvxafAVlw.mMzjYIHQUY(() -> {
               var3.close();
               var2.close();
               var5.close();
               var4.close();
            });
         }

         depth = CPvxafAVlw.mMAxWgrHKK().createTexture("SGVulkanite cloud depth", 12, CTUXqFoPcK.DEPTH32, var0, var1, 1, 1);
         depthView = CPvxafAVlw.mMAxWgrHKK().createTextureView(depth);
         color = CPvxafAVlw.mMAxWgrHKK().createTexture("SGVulkanite cloud depth color", 8, CTUXqFoPcK.RED8, var0, var1, 1, 1);
         colorView = CPvxafAVlw.mMAxWgrHKK().createTextureView(color);
      }
   }

   private static ResourceLocation id(String var0) {
      return new ResourceLocation("sgvulkanite", var0);
   }
}
