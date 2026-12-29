package mobius.sgvulkanite.mixin.iris12;

import java.util.List;
import java.util.Set;
import mobius.seedgen.core.platform.Loader;
import mobius.sgvulkanite.mixin.CompatMixins;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public final class Iris12Mixins implements IMixinConfigPlugin {
   private static final boolean IRIS = Loader.IT.isModLoaded("iris");
   private static final boolean VOXY = Loader.IT.isModLoaded("voxy");

   public void onLoad(String var1) {
      CompatMixins.register();
   }

   public String getRefMapperConfig() {
      return null;
   }

   public boolean shouldApplyMixin(String var1, String var2) {
      return IRIS && !VOXY && !CompatMixins.failed("iris") && !CompatMixins.failed("irisvoxy12") && CompatMixins.failed("irisvoxy");
   }

   public void acceptTargets(Set<String> var1, Set<String> var2) {
   }

   public List<String> getMixins() {
      return null;
   }

   public void preApply(String var1, ClassNode var2, String var3, IMixinInfo var4) {
   }

   public void postApply(String var1, ClassNode var2, String var3, IMixinInfo var4) {
   }
}
