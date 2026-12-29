package mobius.sgvulkanite.mixin.worldgen;

import java.util.List;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.SurfaceRules.SurfaceRule;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(targets = "net.minecraft.world.level.levelgen.SurfaceRules$SequenceRule")
public abstract class SurfaceSequenceMixin {
   @Shadow
   @Final
   private List<SurfaceRule> f_189685_;

   @Overwrite
   public @Nullable BlockState m_183550_(int var1, int var2, int var3) {
      List var4 = this.f_189685_;
      int var5 = 0;

      for (int var6 = var4.size(); var5 < var6; var5++) {
         BlockState var7 = ((SurfaceRule)var4.get(var5)).m_183550_(var1, var2, var3);
         if (var7 != null) {
            return var7;
         }
      }

      return null;
   }
}
