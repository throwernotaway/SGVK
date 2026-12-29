package mobius.sgvulkanite.p3812cd76;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.lang.reflect.Proxy;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import mobius.sgvulkanite.net.Multiplayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.dimension.end.EndDragonFight;
import net.minecraft.world.level.levelgen.feature.EndPodiumFeature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.material.Fluids;

public final class CGHJSwcFxT {
   private static final int fLmzPokLST = 4;

   private CGHJSwcFxT() {
   }

   public static void into(ServerLevel var0, Long2ObjectOpenHashMap<ProtoChunk> var1) {
      EndDragonFight var2;
      try {
         var2 = var0.m_8586_();
      } catch (RuntimeException var12) {
         return;
      }

      if (var2 != null) {
         BlockPos var3 = EndPodiumFeature.m_287210_(BlockPos.f_121853_);
         ProtoChunk var4 = (ProtoChunk)var1.get(ChunkPos.m_45589_(var3.m_123341_() >> 4, var3.m_123343_() >> 4));
         if (var4 != null && mYVROuRcvy(var1, var3)) {
            try {
               MutableBlockPos var5 = new MutableBlockPos(var3.m_123341_(), var0.m_151558_() - 1, var3.m_123343_());

               while (var5.m_123342_() > var0.m_141937_()) {
                  BlockState var6 = var4.m_8055_(var5);
                  if ((var6.m_280555_() || !var6.m_60819_().m_76178_()) && !(var6.m_60734_() instanceof LeavesBlock)) {
                     break;
                  }

                  var5.m_122184_(0, -1, 0);
               }

               while (var4.m_8055_(var5).m_60713_(Blocks.f_50752_) && var5.m_123342_() > 63) {
                  var5.m_122184_(0, -1, 0);
               }

               BlockPos var14 = var5.m_175288_(Math.max(var0.m_141937_() + 1, var5.m_123342_()));
               LinkedHashMap var7 = new LinkedHashMap();
               new EndPodiumFeature(var2.m_64099_())
                  .m_225028_(FeatureConfiguration.f_67737_, recording(var0, var7), var0.m_7726_().m_8481_(), RandomSource.m_216327_(), var14);

               for (Entry var9 : var7.entrySet()) {
                  BlockPos var10 = (BlockPos)var9.getKey();
                  ProtoChunk var11 = (ProtoChunk)var1.get(ChunkPos.m_45589_(var10.m_123341_() >> 4, var10.m_123343_() >> 4));
                  if (var11 != null && !var11.m_151570_(var10)) {
                     var11.m_6978_(var10, (BlockState)var9.getValue(), false);
                  }
               }
            } catch (RuntimeException | LinkageError var13) {
               Multiplayer.LOGGER.warn("Could not place the exit portal in the real chunks: {}", var13.toString());
            }
         }
      }
   }

   private static boolean mYVROuRcvy(Long2ObjectOpenHashMap<ProtoChunk> var0, BlockPos var1) {
      for (int var2 = var1.m_123341_() - 4 >> 4; var2 <= var1.m_123341_() + 4 >> 4; var2++) {
         for (int var3 = var1.m_123343_() - 4 >> 4; var3 <= var1.m_123343_() + 4 >> 4; var3++) {
            if (var0.containsKey(ChunkPos.m_45589_(var2, var3))) {
               return true;
            }
         }
      }

      return false;
   }

   private static WorldGenLevel recording(ServerLevel var0, Map<BlockPos, BlockState> var1) {
      return (WorldGenLevel)Proxy.newProxyInstance(CGHJSwcFxT.class.getClassLoader(), new Class[]{WorldGenLevel.class}, (var2, var3, var4) -> {
         switch (var3.getName()) {
            case "setBlock":
            case "setBlockAndUpdate":
               var1.put(((BlockPos)var4[0]).m_7949_(), (BlockState)var4[1]);
               return true;
            case "getBlockState":
               BlockState var7 = (BlockState)var1.get(var4[0]);
               return var7 != null ? var7 : Blocks.f_50016_.m_49966_();
            case "getFluidState":
               return Fluids.f_76191_.m_76145_();
            case "getSeed":
               return var0.m_7328_();
            case "registryAccess":
               return var0.m_9598_();
            case "getMinY":
               return var0.m_141937_();
            case "getHeight":
               return var4 != null && var4.length != 0 ? var0.m_141937_() : var0.m_141928_();
            case "getMaxY":
               return var0.m_151558_() - 1;
            case "isClientSide":
               return false;
            case "ensureCanWrite":
               return true;
            case "hashCode":
               return System.identityHashCode(var2);
            case "equals":
               return var2 == var4[0];
            case "toString":
               return "sgvulkanite exit portal";
            default:
               return mjXfmVeEXw(var3.getReturnType());
         }
      });
   }

   private static Object mjXfmVeEXw(Class<?> var0) {
      if (!var0.isPrimitive() || var0 == void.class) {
         return null;
      } else if (var0 == boolean.class) {
         return false;
      } else if (var0 == long.class) {
         return 0L;
      } else if (var0 == float.class) {
         return 0.0F;
      } else if (var0 == double.class) {
         return 0.0;
      } else {
         return var0 == char.class ? '\u0000' : (var0 == byte.class ? (byte)0 : (var0 == short.class ? (short)0 : 0));
      }
   }
}
