package mobius.sgvulkanite.mixin.iris;

import java.util.function.Function;
import mobius.sgvulkanite.compat.PackVoxyFiles;
import mobius.sgvulkanite.compat.VoxyHolders;
import mobius.sgvulkanite.compat.VoxyPatch;
import net.irisshaders.iris.shaderpack.ShaderPack;
import net.irisshaders.iris.shaderpack.include.AbsolutePackPath;
import net.irisshaders.iris.shaderpack.programs.ProgramSet;
import net.irisshaders.iris.shaderpack.properties.ShaderProperties;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ProgramSet.class, remap = false)
abstract class VxProgramSetMixin implements VoxyHolders.ProgramSet {
   @Unique
   private @Nullable VoxyPatch sgvulkanite$voxy;

   @Inject(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/irisshaders/iris/shaderpack/programs/ProgramSet;locateDirectives()V"))
   private void sgvulkanite$readVoxy(AbsolutePackPath var1, Function<AbsolutePackPath, String> var2, ShaderProperties var3, ShaderPack var4, CallbackInfo var5) {
      this.sgvulkanite$voxy = PackVoxyFiles.readPatch(var1, var2);
   }

   @Override
   public @Nullable VoxyPatch sgvulkanite$voxyPatch() {
      return this.sgvulkanite$voxy;
   }
}
