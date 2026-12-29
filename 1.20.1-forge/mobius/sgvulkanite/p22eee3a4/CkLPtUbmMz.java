package mobius.sgvulkanite.p22eee3a4;

import java.util.List;
import java.util.function.Supplier;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;

public record CkLPtUbmMz(BakedModel model, BlockState state, Supplier<RandomSource> random, List<BakedQuad> @Nullable [] placed) {
   public CkLPtUbmMz(BakedModel var1, BlockState var2, Supplier<RandomSource> var3) {
      this(var1, var2, var3, null);
   }

   public List<BakedQuad> getQuads(@Nullable Direction var1) {
      return this.placed != null ? this.placed[var1 == null ? 6 : var1.m_122411_()] : this.model.m_213637_(this.state, var1, this.random.get());
   }

   public static Vector3f position(BakedQuad var0, int var1) {
      int[] var2 = var0.m_111303_();
      int var3 = var1 * 8;
      return new Vector3f(Float.intBitsToFloat(var2[var3]), Float.intBitsToFloat(var2[var3 + 1]), Float.intBitsToFloat(var2[var3 + 2]));
   }

   public static float u(BakedQuad var0, int var1) {
      return Float.intBitsToFloat(var0.m_111303_()[var1 * 8 + 4]);
   }

   public static float v(BakedQuad var0, int var1) {
      return Float.intBitsToFloat(var0.m_111303_()[var1 * 8 + 5]);
   }
}
