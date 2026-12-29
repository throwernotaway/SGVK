package mobius.sgvulkanite.mixin.c2me;

import java.util.List;
import java.util.Set;
import mobius.seedgen.core.platform.Loader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public final class C2meMixins implements IMixinConfigPlugin {
   private static final boolean C2ME = Loader.IT.mods().stream().anyMatch(var0 -> var0.id().startsWith("c2me"));

   public void onLoad(String var1) {
   }

   public String getRefMapperConfig() {
      return null;
   }

   public boolean shouldApplyMixin(String var1, String var2) {
      return C2ME;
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
