package mobius.sgvulkanite.compat;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ColorResolver;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LightChunk;
import net.minecraft.world.level.chunk.LightChunkGetter;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.level.material.FluidState;
import org.jspecify.annotations.Nullable;

public final class DynamicTrees {
   private static final String BRANCH = "com.dtteam.dynamictrees.block.branch.BranchBlock";
   private static final Map<Class<?>, Boolean> BRANCHES = new ConcurrentHashMap<>();
   public static final BlockPos AT = new BlockPos(0, 64, 0);

   private DynamicTrees() {
   }

   public static boolean branch(BlockState var0) {
      Block var1 = var0.m_60734_();
      return BRANCHES.computeIfAbsent(var1.getClass(), DynamicTrees::isBranch);
   }

   private static boolean isBranch(Class<?> var0) {
      for (Class var1 = var0; var1 != null; var1 = var1.getSuperclass()) {
         if (var1.getName().equals("com.dtteam.dynamictrees.block.branch.BranchBlock")) {
            return true;
         }
      }

      return false;
   }

   public static BlockAndTintGetter column(BlockState var0) {
      return new DynamicTrees.Column(var0);
   }

   private record Column(BlockState state) implements BlockAndTintGetter {
      private static final LevelLightEngine NO_LIGHT = new LevelLightEngine(new LightChunkGetter() {
         public @Nullable LightChunk m_6196_(int var1, int var2) {
            return null;
         }

         public BlockGetter m_7653_() {
            return EmptyBlockGetter.INSTANCE;
         }
      }, false, false);

      public BlockState m_8055_(BlockPos var1) {
         return var1.m_123341_() == DynamicTrees.AT.m_123341_()
               && var1.m_123343_() == DynamicTrees.AT.m_123343_()
               && Math.abs(var1.m_123342_() - DynamicTrees.AT.m_123342_()) <= 1
            ? this.state
            : Blocks.f_50016_.m_49966_();
      }

      public FluidState m_6425_(BlockPos var1) {
         return this.m_8055_(var1).m_60819_();
      }

      public @Nullable BlockEntity m_7702_(BlockPos var1) {
         return null;
      }

      public float m_7717_(Direction var1, boolean var2) {
         return 1.0F;
      }

      public LevelLightEngine m_5518_() {
         return NO_LIGHT;
      }

      public int m_6171_(BlockPos var1, ColorResolver var2) {
         return -1;
      }

      public int m_141928_() {
         return 384;
      }

      public int m_141937_() {
         return -64;
      }
   }
}
