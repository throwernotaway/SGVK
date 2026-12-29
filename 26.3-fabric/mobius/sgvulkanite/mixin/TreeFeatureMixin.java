package mobius.sgvulkanite.mixin;

import java.util.Set;
import mobius.seedgen.p3e22e553.CNhGsBuggU;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.phys.shapes.BitSetDiscreteVoxelShape;
import net.minecraft.world.phys.shapes.DiscreteVoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TreeFeature.class)
public abstract class TreeFeatureMixin {
   private static final boolean LEAF_DISTANCES = !"false".equals(System.getProperty("sgvulkanite.leafdistances"));

   @Inject(method = "updateLeaves", at = @At("HEAD"), cancellable = true)
   private static void sgvulkanite$noLeafDistances(
      LevelAccessor var0, BoundingBox var1, Set<BlockPos> var2, Set<BlockPos> var3, Set<BlockPos> var4, CallbackInfoReturnable<DiscreteVoxelShape> var5
   ) {
      if (!LEAF_DISTANCES && CNhGsBuggU.isStandIn(var0)) {
         var5.setReturnValue(new BitSetDiscreteVoxelShape(1, 1, 1));
      }
   }
}
