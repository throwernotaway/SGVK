package mobius.sgvulkanite.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.renderpearl.backend.vulkan.VulkanBackend;
import com.mojang.renderpearl.backend.vulkan.init.FeatureSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import mobius.sgvulkanite.p07a3b245.CtsUICnAEl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(VulkanBackend.class)
abstract class VulkanFeatureSetsMixin {
   @ModifyExpressionValue(
      method = "createDevice",
      at = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/backend/vulkan/VulkanFeatureSets;optionalFeatureSets()Ljava/util/Set;")
   )
   private Set<FeatureSet> sgvulkanite$meshShaders(Set<FeatureSet> var1) {
      List var2 = CtsUICnAEl.mTgUXGUagg();
      if (var2.isEmpty()) {
         return var1;
      }

      HashSet var3 = new HashSet(var1);
      var3.addAll(var2);
      return var3;
   }
}
