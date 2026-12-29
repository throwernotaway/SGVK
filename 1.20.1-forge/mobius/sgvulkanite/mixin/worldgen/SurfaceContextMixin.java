package mobius.sgvulkanite.mixin.worldgen;

import java.util.function.Function;
import java.util.function.Supplier;
import mobius.sgvulkanite.p0be83a4f.CwAMZliCyq;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(targets = "net.minecraft.world.level.levelgen.SurfaceRules$Context")
public abstract class SurfaceContextMixin {
   @Shadow
   long f_189553_;
   @Shadow
   @Final
   MutableBlockPos f_189554_;
   @Shadow
   Supplier<Holder<Biome>> f_189555_;
   @Shadow
   int f_189557_;
   @Shadow
   int f_189558_;
   @Shadow
   int f_189559_;
   @Shadow
   int f_189560_;
   @Shadow
   @Final
   private Function<BlockPos, Holder<Biome>> f_189542_;
   @Unique
   private CwAMZliCyq sgvulkanite$biome;

   @Overwrite
   public void m_189576_(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.f_189553_++;
      CwAMZliCyq var7 = this.sgvulkanite$biome;
      if (var7 == null) {
         var7 = new CwAMZliCyq(this.f_189542_, this.f_189554_);
         this.sgvulkanite$biome = var7;
      }

      this.f_189555_ = var7.at(var4, var5, var6);
      this.f_189557_ = var5;
      this.f_189558_ = var3;
      this.f_189559_ = var2;
      this.f_189560_ = var1;
   }
}
