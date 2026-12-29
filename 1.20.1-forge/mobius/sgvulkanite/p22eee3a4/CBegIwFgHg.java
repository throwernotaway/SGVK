package mobius.sgvulkanite.p22eee3a4;

import mobius.sgvulkanite.pe5bbb577.Cikeqxiaas;
import mobius.sgvulkanite.platform.ClientPlatform;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ColorResolver;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LightChunk;
import net.minecraft.world.level.chunk.LightChunkGetter;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.jspecify.annotations.Nullable;

class CBegIwFgHg implements BlockAndTintGetter {
   private static final CBegIwFgHg fBAqDBZmzn = new CBegIwFgHg();
   private static final int fRdXelmUXu = -16646655;
   private static final int fnRYWyYAiV = -16646654;
   private static final int fcTrtPbEGo = -16646653;
   private static final int fxPMRtPaJV = -16646652;
   private static final int faOKPgABhG = -16646912;
   private static final LevelLightEngine ffqXPcvKcb = new LevelLightEngine(new LightChunkGetter() {
      public @Nullable LightChunk m_6196_(int var1, int var2) {
         return null;
      }

      public BlockGetter m_7653_() {
         return EmptyBlockGetter.INSTANCE;
      }
   }, false, false);

   static int[] classify(BlockColors var0, BlockState var1, int var2) {
      int var3;
      try {
         var3 = var0.m_92577_(var1, fBAqDBZmzn, BlockPos.f_121853_, var2);
      } catch (RuntimeException var5) {
         var3 = var0.m_92577_(var1, null, null, var2);
      }

      return mgNjtlwsZp(var3);
   }

   static int[] classifyFluid(ClientPlatform.FluidLook var0, FluidState var1) {
      int var2;
      try {
         var2 = var0.color(fBAqDBZmzn, BlockPos.f_121853_, var1);
      } catch (RuntimeException var4) {
         var2 = var0.color(null, null, var1);
      }

      return mgNjtlwsZp(var2);
   }

   private static int[] mgNjtlwsZp(int var0) {
      return switch (var0) {
         case -16646655 -> new int[]{1, -1};
         case -16646654 -> new int[]{2, -1};
         case -16646653 -> new int[]{3, -1};
         case -16646652 -> new int[]{4, -1};
         case -1 -> new int[]{0, -1};
         default -> (var0 & -256) == -16646912 && (var0 & 0xFF) < 8 ? new int[]{6, var0 & 0xFF} : new int[]{5, var0 | 0xFF000000};
      };
   }

   public int m_6171_(BlockPos var1, ColorResolver var2) {
      if (var2 == BiomeColors.f_108789_) {
         return -16646655;
      }

      if (var2 == BiomeColors.f_108790_) {
         return -16646654;
      }

      if (var2 == BiomeColors.f_108791_) {
         return -16646652;
      }

      int var3 = Cikeqxiaas.mAotCLJZuQ(var2);
      return var3 < 0 ? -1 : -16646912 | var3;
   }

   public float m_7717_(Direction var1, boolean var2) {
      return 1.0F;
   }

   public LevelLightEngine m_5518_() {
      return ffqXPcvKcb;
   }

   public @Nullable BlockEntity m_7702_(BlockPos var1) {
      return null;
   }

   public BlockState m_8055_(BlockPos var1) {
      return Blocks.f_50016_.m_49966_();
   }

   public FluidState m_6425_(BlockPos var1) {
      return Fluids.f_76191_.m_76145_();
   }

   public int m_141928_() {
      return 384;
   }

   public int m_141937_() {
      return -64;
   }
}
