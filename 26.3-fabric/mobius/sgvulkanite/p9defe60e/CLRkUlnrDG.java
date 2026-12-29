package mobius.sgvulkanite.p9defe60e;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.lang.reflect.Proxy;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import mobius.sgvulkanite.net.Multiplayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.features.EndFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.dimension.end.EnderDragonFight;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.material.Fluids;

public final class CLRkUlnrDG {
   private static final int fVflDcYOSy = 4;

   private CLRkUlnrDG() {
   }

   public static void into(ServerLevel var0, Long2ObjectOpenHashMap<ProtoChunk> var1) {
      EnderDragonFight var2;
      try {
         var2 = var0.getDragonFight();
      } catch (RuntimeException var14) {
         return;
      }

      if (var2 != null) {
         BlockPos var3 = EnderDragonFight.getPodiumLocation(BlockPos.ZERO);
         ProtoChunk var4 = (ProtoChunk)var1.get(ChunkPos.pack(var3.getX() >> 4, var3.getZ() >> 4));
         if (var4 != null && moeDrnjKTn(var1, var3)) {
            try {
               MutableBlockPos var5 = new MutableBlockPos(var3.getX(), var0.getMaxY(), var3.getZ());

               while (var5.getY() > var0.getMinY()) {
                  BlockState var6 = var4.getBlockState(var5);
                  if ((var6.is(BlockTags.BLOCKS_MOTION) || !var6.getFluidState().isEmpty()) && !(var6.getBlock() instanceof LeavesBlock)) {
                     break;
                  }

                  var5.move(0, -1, 0);
               }

               while (var4.getBlockState(var5).is(Blocks.BEDROCK) && var5.getY() > 63) {
                  var5.move(0, -1, 0);
               }

               BlockPos var16 = var5.atY(Math.max(var0.getMinY() + 1, var5.getY()));
               ResourceKey var7 = var2.hasPreviouslyKilledDragon() ? EndFeatures.END_PODIUM_ACTIVE : EndFeatures.END_PODIUM_INACTIVE;
               Feature var8 = (Feature)var0.registryAccess().lookupOrThrow(Registries.FEATURE).getValueOrThrow(var7);
               LinkedHashMap var9 = new LinkedHashMap();
               var8.place(recording(var0, var9), var0.getChunkSource().getGenerator(), RandomSource.create(), var16);

               for (Entry var11 : var9.entrySet()) {
                  BlockPos var12 = (BlockPos)var11.getKey();
                  ProtoChunk var13 = (ProtoChunk)var1.get(ChunkPos.pack(var12.getX() >> 4, var12.getZ() >> 4));
                  if (var13 != null && !var13.isOutsideBuildHeight(var12)) {
                     var13.setBlockState(var12, (BlockState)var11.getValue(), 0);
                  }
               }
            } catch (RuntimeException | LinkageError var15) {
               Multiplayer.LOGGER.warn("Could not place the exit portal in the real chunks: {}", var15.toString());
            }
         }
      }
   }

   private static boolean moeDrnjKTn(Long2ObjectOpenHashMap<ProtoChunk> var0, BlockPos var1) {
      for (int var2 = var1.getX() - 4 >> 4; var2 <= var1.getX() + 4 >> 4; var2++) {
         for (int var3 = var1.getZ() - 4 >> 4; var3 <= var1.getZ() + 4 >> 4; var3++) {
            if (var0.containsKey(ChunkPos.pack(var2, var3))) {
               return true;
            }
         }
      }

      return false;
   }

   private static WorldGenLevel recording(ServerLevel var0, Map<BlockPos, BlockState> var1) {
      return (WorldGenLevel)Proxy.newProxyInstance(CLRkUlnrDG.class.getClassLoader(), new Class[]{WorldGenLevel.class}, (var2, var3, var4) -> {
         switch (var3.getName()) {
            case "setBlock":
            case "setBlockAndUpdate":
               var1.put(((BlockPos)var4[0]).immutable(), (BlockState)var4[1]);
               return true;
            case "getBlockState":
               BlockState var7 = (BlockState)var1.get(var4[0]);
               return var7 != null ? var7 : Blocks.AIR.defaultBlockState();
            case "getFluidState":
               return Fluids.EMPTY.defaultFluidState();
            case "getSeed":
               return var0.getSeed();
            case "registryAccess":
               return var0.registryAccess();
            case "getMinY":
               return var0.getMinY();
            case "getHeight":
               return var4 != null && var4.length != 0 ? var0.getMinY() : var0.getHeight();
            case "getMaxY":
               return var0.getMaxY();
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
               return mOxuXtMsKn(var3.getReturnType());
         }
      });
   }

   private static Object mOxuXtMsKn(Class<?> var0) {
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
