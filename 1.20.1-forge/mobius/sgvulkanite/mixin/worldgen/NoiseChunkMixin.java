package mobius.sgvulkanite.mixin.worldgen;

import it.unimi.dsi.fastutil.longs.Long2IntMap;
import java.util.List;
import mobius.seedgen.pc67daf3f.CNtpPwYxDV;
import mobius.sgvulkanite.p552e4d4e.CyFdRTYrpW;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.NoiseChunk.NoiseInterpolator;
import net.minecraft.world.level.levelgen.blending.Blender;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(NoiseChunk.class)
abstract class NoiseChunkMixin implements CyFdRTYrpW.NGwHaKwzzv {
   @Shadow
   @Final
   List<NoiseInterpolator> f_188725_;
   @Shadow
   @Final
   int f_188718_;
   @Shadow
   @Final
   int f_188719_;
   @Shadow
   @Final
   int f_188720_;
   @Shadow
   @Final
   private int f_188721_;
   @Shadow
   @Final
   private int f_188722_;
   @Shadow
   @Final
   int f_209170_;
   @Shadow
   @Final
   int f_209171_;
   @Shadow
   @Final
   private Blender f_188731_;
   @Shadow
   private int f_209150_;
   @Shadow
   int f_209151_;
   @Shadow
   private int f_209152_;
   @Shadow
   int f_209153_;
   @Shadow
   int f_209154_;
   @Shadow
   int f_209155_;
   @Shadow
   long f_209156_;
   @Shadow
   long f_209157_;
   @Shadow
   int f_209158_;
   @Shadow
   @Final
   @Mutable
   private Long2IntMap f_198238_;
   @Unique
   private double[] sgvulkanite$corners;
   @Unique
   private CyFdRTYrpW.NPiXJQPZJJ sgvulkanite$check;

   @Redirect(
      method = "<init>",
      at = @At(
         value = "FIELD",
         opcode = 181,
         target = "Lnet/minecraft/world/level/levelgen/NoiseChunk;preliminarySurfaceLevel:Lit/unimi/dsi/fastutil/longs/Long2IntMap;"
      )
   )
   private void sgvulkanite$sharedSurface(NoiseChunk var1, Long2IntMap var2) {
      Long2IntMap var3 = CNtpPwYxDV.NOISE_SURFACE.get();
      this.f_198238_ = var3 != null ? var3 : var2;
   }

   @Override
   public void sgvulkanite$corners(double[] var1, CyFdRTYrpW.NPiXJQPZJJ var2) {
      this.sgvulkanite$corners = var1;
      this.sgvulkanite$check = var2;
   }

   @Override
   public List<NoiseInterpolator> sgvulkanite$interpolators() {
      return this.f_188725_;
   }

   @Override
   public int[] sgvulkanite$cells() {
      return new int[]{this.f_188721_, this.f_188722_, this.f_188718_, this.f_188719_, this.f_188720_, this.f_209170_, this.f_209171_};
   }

   @Override
   public boolean sgvulkanite$blends() {
      return this.f_188731_ != Blender.m_190153_();
   }

   @Inject(method = "fillSlice", at = @At("HEAD"), cancellable = true)
   private void sgvulkanite$fromGpu(boolean var1, int var2, CallbackInfo var3) {
      double[] var4 = this.sgvulkanite$corners;
      if (var4 != null && this.sgvulkanite$check == null) {
         int var5 = this.f_188718_ + 1;
         int var6 = this.f_188719_ + 1;
         int var7 = var5 * var5 * var6;
         int var8 = var2 - this.f_188721_;
         this.f_209150_ = var2 * this.f_209170_;
         this.f_209153_ = 0;

         for (int var9 = 0; var9 < var5; var9++) {
            this.f_209152_ = (this.f_188722_ + var9) * this.f_209170_;
            this.f_209155_ = 0;
            this.f_209157_++;

            for (int var10 = 0; var10 < this.f_188725_.size(); var10++) {
               NoiseInterpolatorAccessor var11 = (NoiseInterpolatorAccessor)this.f_188725_.get(var10);
               double[] var12 = (var1 ? var11.sgvulkanite$slice0() : var11.sgvulkanite$slice1())[var9];
               System.arraycopy(var4, var10 * var7 + (var8 * var5 + var9) * var6, var12, 0, var6);
            }

            this.f_209156_ += var6;
         }

         this.f_209157_++;
         this.f_209151_ = (this.f_188719_ + this.f_188720_) * this.f_209171_;
         this.f_209154_ = 0;
         this.f_209158_ = this.f_188719_;
         var3.cancel();
      }
   }

   @Inject(method = "fillSlice", at = @At("RETURN"))
   private void sgvulkanite$checkGpu(boolean var1, int var2, CallbackInfo var3) {
      double[] var4 = this.sgvulkanite$corners;
      CyFdRTYrpW.NPiXJQPZJJ var5 = this.sgvulkanite$check;
      if (var4 != null && var5 != null) {
         int var6 = this.f_188718_ + 1;
         int var7 = this.f_188719_ + 1;
         int var8 = var6 * var6 * var7;
         int var9 = var2 - this.f_188721_;

         for (int var10 = 0; var10 < var6; var10++) {
            for (int var11 = 0; var11 < this.f_188725_.size(); var11++) {
               NoiseInterpolatorAccessor var12 = (NoiseInterpolatorAccessor)this.f_188725_.get(var11);
               double[] var13 = (var1 ? var12.sgvulkanite$slice0() : var12.sgvulkanite$slice1())[var10];

               for (int var14 = 0; var14 < var7; var14++) {
                  double var15 = var4[var11 * var8 + (var9 * var6 + var10) * var7 + var14];
                  var5.compare(
                     var11,
                     (this.f_188721_ + var9) * this.f_209170_,
                     (this.f_188720_ + var14) * this.f_209171_,
                     (this.f_188722_ + var10) * this.f_209170_,
                     var13[var14],
                     var15
                  );
               }
            }
         }
      }
   }
}
