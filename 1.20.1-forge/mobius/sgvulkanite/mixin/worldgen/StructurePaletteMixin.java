package mobius.sgvulkanite.mixin.worldgen;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate.Palette;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate.StructureBlockInfo;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Palette.class)
public abstract class StructurePaletteMixin {
   @Shadow
   @Final
   @Mutable
   private Map<Block, List<StructureBlockInfo>> f_74646_;

   @Inject(method = "<init>", at = @At("TAIL"))
   private void sgvulkanite$concurrentCache(CallbackInfo var1) {
      this.f_74646_ = new ConcurrentHashMap<>();
   }
}
