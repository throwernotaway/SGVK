package mobius.sgvulkanite.blaze;

import java.util.OptionalDouble;
import mobius.sgvulkanite.compat.vulkanmod.VulkanMod;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL33;

public final class CjuoFkJrwm implements AutoCloseable {
   final int id;
   private final ClCHfbJNLR ffsbUaNATk;
   private final ClCHfbJNLR fFRJiOyHRw;
   private final CFIeSHNwFF min;
   private final CFIeSHNwFF fElXzzaCIf;
   private final int fbTtBYRayY;
   private final OptionalDouble fVmeDrJcLj;

   public CjuoFkJrwm(ClCHfbJNLR var1, ClCHfbJNLR var2, CFIeSHNwFF var3, CFIeSHNwFF var4, int var5, OptionalDouble var6, boolean var7) {
      this.ffsbUaNATk = var1;
      this.fFRJiOyHRw = var2;
      this.min = var3;
      this.fElXzzaCIf = var4;
      this.fbTtBYRayY = var5;
      this.fVmeDrJcLj = var6;
      if (VulkanMod.ON) {
         this.id = 0;
      } else {
         this.id = GL33.glGenSamplers();
         GL33.glSamplerParameteri(this.id, 10242, var1 == ClCHfbJNLR.REPEAT ? 10497 : 33071);
         GL33.glSamplerParameteri(this.id, 10243, var2 == ClCHfbJNLR.REPEAT ? 10497 : 33071);
         int var8 = var7 ? (var3 == CFIeSHNwFF.LINEAR ? 9987 : 9986) : (var3 == CFIeSHNwFF.LINEAR ? 9729 : 9728);
         GL33.glSamplerParameteri(this.id, 10241, var8);
         GL33.glSamplerParameteri(this.id, 10240, var4 == CFIeSHNwFF.LINEAR ? 9729 : 9728);
         if (var6.isPresent()) {
            GL33.glSamplerParameterf(this.id, 33083, (float)var6.getAsDouble());
         }

         if (var5 > 1 && GL.getCapabilities().GL_EXT_texture_filter_anisotropic) {
            GL33.glSamplerParameterf(this.id, 34046, var5);
         }
      }
   }

   public ClCHfbJNLR getAddressModeU() {
      return this.ffsbUaNATk;
   }

   public ClCHfbJNLR getAddressModeV() {
      return this.fFRJiOyHRw;
   }

   public CFIeSHNwFF getMinFilter() {
      return this.min;
   }

   public CFIeSHNwFF getMagFilter() {
      return this.fElXzzaCIf;
   }

   public int getMaxAnisotropy() {
      return this.fbTtBYRayY;
   }

   public OptionalDouble getMaxLod() {
      return this.fVmeDrJcLj;
   }

   @Override
   public void close() {
      if (this.id != 0) {
         GL33.glDeleteSamplers(this.id);
      }
   }
}
