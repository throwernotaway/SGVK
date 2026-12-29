package mobius.sgvulkanite.p5e399bb6;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import mobius.sgvulkanite.blaze.CKcoPstMrd;
import mobius.sgvulkanite.blaze.CLkIGyQdGq;
import mobius.sgvulkanite.blaze.CPvxafAVlw;
import mobius.sgvulkanite.blaze.CTUXqFoPcK;
import mobius.sgvulkanite.blaze.CWcwFYNLpv;
import mobius.sgvulkanite.blaze.CmVZzDmnyo;
import mobius.sgvulkanite.blaze.CnVKmnXYTe;
import mobius.sgvulkanite.blaze.CpcybJLCGT;
import mobius.sgvulkanite.blaze.CtCLYdDNsl;
import mobius.sgvulkanite.blaze.CxHGaixtWg;
import mobius.sgvulkanite.blaze.CyVZeQdvCb;
import net.minecraft.resources.ResourceLocation;
import org.jspecify.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class CwBcdobIGz implements AutoCloseable {
   private static final CnVKmnXYTe fZMNouPSEW = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_seam_boxes"))
      .mwXLxntGWg("Projection", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("LodFrame", CyVZeQdvCb.UNIFORM_BUFFER)
      .mYdgBSeVbX("Boxes", CyVZeQdvCb.TEXEL_BUFFER, CTUXqFoPcK.RED8I)
      .mADrVuFPTz(id("core/lod_seam"))
      .mdeNspYWxK(id("core/lod_seam"))
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .mDuEIKoiKn(false)
      .maLRTNeYWf(CWcwFYNLpv.LESS_DEPTH_TEST)
      .mzdklsJvik(true)
      .mGnFhmvJxu();
   public static volatile boolean useBoxes = true;
   private @Nullable CpcybJLCGT depth;
   private @Nullable CxHGaixtWg depthView;
   private @Nullable CpcybJLCGT color;
   private @Nullable CxHGaixtWg colorView;
   private @Nullable CmVZzDmnyo boxes;
   private int fHHxVwToHZ;
   private long fuJDrFqBAD;

   @Nullable CxHGaixtWg run(CtCLYdDNsl var1, RenderTarget var2, CmVZzDmnyo var3, CmVZzDmnyo var4) {
      if (this.depth == null || this.depth.getWidth(0) != var2.f_83915_ || this.depth.getHeight(0) != var2.f_83916_) {
         this.mmKeBQiJOk();
         this.depth = CPvxafAVlw.mMAxWgrHKK().createTexture("SGVulkanite seam", 13, CTUXqFoPcK.DEPTH32, var2.f_83915_, var2.f_83916_, 1, 1);
         this.depthView = CPvxafAVlw.mMAxWgrHKK().createTextureView(this.depth);
         this.color = CPvxafAVlw.mMAxWgrHKK().createTexture("SGVulkanite seam color", 8, CTUXqFoPcK.RED8, var2.f_83915_, var2.f_83916_, 1, 1);
         this.colorView = CPvxafAVlw.mMAxWgrHKK().createTextureView(this.color);
      }

      if (CrnEoSvxBf.mcKHedlSdL()) {
         int var5 = CrnEoSvxBf.mGTvxjszmF();
         if (CrnEoSvxBf.mQOwGOZKYY() != this.fuJDrFqBAD || this.boxes == null) {
            this.fuJDrFqBAD = CrnEoSvxBf.mQOwGOZKYY();
            this.mbVjEuDTIX(var1, CrnEoSvxBf.mBvpNzqJvp(), var5);
         }
      }

      try (CKcoPstMrd var10 = var1.createRenderPass(() -> "SGVulkanite seam", this.colorView, OptionalInt.empty(), this.depthView, OptionalDouble.of(1.0))) {
         if (this.fHHxVwToHZ > 0 && useBoxes) {
            var10.setPipeline(fZMNouPSEW);
            var10.setUniform("Projection", var3);
            var10.setUniform("LodFrame", var4);
            var10.setUniform("Boxes", this.boxes);
            var10.draw(0, this.fHHxVwToHZ * 36);
         }
      }

      return this.depthView;
   }

   private void mbVjEuDTIX(CtCLYdDNsl var1, int[] var2, int var3) {
      this.fHHxVwToHZ = var3 / 4;
      if (this.fHHxVwToHZ != 0) {
         long var4 = var3 * 4L;
         if (this.boxes == null || this.boxes.size() < var4) {
            if (this.boxes != null) {
               CmVZzDmnyo var6 = this.boxes;
               CPvxafAVlw.mMzjYIHQUY(var6::close);
            }

            this.boxes = CPvxafAVlw.mMAxWgrHKK().createBuffer(() -> "SGVulkanite seam boxes", 264, Math.max(65536L, Long.highestOneBit(var4) << 1));
         }

         ByteBuffer var10 = MemoryUtil.memAlloc(var3 * 4);

         try {
            var10.asIntBuffer().put(var2, 0, var3);
            var1.writeToBuffer(this.boxes.slice(0L, var4), var10);
         } finally {
            MemoryUtil.memFree(var10);
         }
      }
   }

   private void mmKeBQiJOk() {
      if (this.depth != null) {
         CpcybJLCGT var1 = this.depth;
         CxHGaixtWg var2 = this.depthView;
         CpcybJLCGT var3 = this.color;
         CxHGaixtWg var4 = this.colorView;
         CPvxafAVlw.mMzjYIHQUY(() -> {
            var2.close();
            var1.close();
            var4.close();
            var3.close();
         });
         this.depth = null;
         this.depthView = null;
         this.color = null;
         this.colorView = null;
      }
   }

   @Override
   public void close() {
      this.mmKeBQiJOk();
      if (this.boxes != null) {
         this.boxes.close();
         this.boxes = null;
      }
   }

   private static ResourceLocation id(String var0) {
      return new ResourceLocation("sgvulkanite", var0);
   }
}
