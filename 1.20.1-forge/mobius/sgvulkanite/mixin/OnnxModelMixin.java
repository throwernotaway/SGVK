package mobius.sgvulkanite.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import mobius.sgvulkanite.p3812cd76.CdbimOgqwy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

@Pseudo
@Mixin(targets = "com.github.xandergos.terraindiffusionmc.pipeline.OnnxModel", remap = false)
public abstract class OnnxModelMixin {
   @WrapMethod(method = "run", remap = false, require = 0)
   private float[] sgvulkanite$oneAtATime(Object[][] var1, Operation<float[]> var2) {
      synchronized (CdbimOgqwy.modelLock(this.getClass())) {
         return (float[])var2.call(new Object[]{var1});
      }
   }
}
