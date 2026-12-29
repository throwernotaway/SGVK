package mobius.sgvulkanite.paper.mixin;

import java.util.List;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public final class PaperMixins implements IMixinConfigPlugin {
   public static final boolean FOLIA = PaperMixins.class.getClassLoader().getResource("io/papermc/paper/threadedregions/RegionizedServer.class") != null;

   public boolean shouldApplyMixin(String var1, String var2) {
      if (var2.endsWith(".FoliaTickMixin")) {
         return FOLIA;
      } else {
         return var2.endsWith(".PaperTickMixin") ? !FOLIA : true;
      }
   }

   public void onLoad(String var1) {
   }

   public String getRefMapperConfig() {
      return null;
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
