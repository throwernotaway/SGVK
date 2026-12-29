package mobius.seedgen.p3e22e553;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.attribute.EnvironmentAttributeReader;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.blockscan.BlockMatcher;
import net.minecraft.world.level.blockscan.BoxBlockMatcher;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkSource;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.GameEvent.Context;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.storage.LevelData;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.ticks.BlackholeTickAccess;
import net.minecraft.world.ticks.LevelTickAccess;
import net.minecraft.world.ticks.TickPriority;
import org.jspecify.annotations.Nullable;
import sun.misc.Unsafe;

final class CeDDdAFqKG extends WorldGenRegion implements WorldGenLevel {
   private static final BlockState AIR = Blocks.AIR.defaultBlockState();
   private CnYqTtyctg.NxojYhctuF fZjxRHhxFX;
   private ChunkPos fklLneWPuK = ChunkPos.ZERO;
   private StructureManager structures;
   private static final Unsafe fzyDvhnUTh;
   private static final WorldBorder fspWbZniJr;

   private CeDDdAFqKG() {
      super(null, null, null, null);
   }

   static CeDDdAFqKG of(CnYqTtyctg.NxojYhctuF var0) {
      try {
         CeDDdAFqKG var1 = (CeDDdAFqKG)fzyDvhnUTh.allocateInstance(CeDDdAFqKG.class);
         var1.fZjxRHhxFX = var0;
         var1.fklLneWPuK = ChunkPos.ZERO;
         return var1;
      } catch (InstantiationException var2) {
         throw new IllegalStateException(var2);
      }
   }

   void center(int var1, int var2) {
      this.fklLneWPuK = new ChunkPos(var1, var2);
   }

   @Nullable StructureManager structures(StructureManager var1) {
      if (this.structures == null) {
         try {
            this.structures = var1.forWorldGenRegion(this);
         } catch (RuntimeException var3) {
            return null;
         }
      }

      return this.structures;
   }

   public ChunkPos getCenter() {
      return this.fklLneWPuK;
   }

   public boolean isOldChunkAround(ChunkPos var1, int var2) {
      return false;
   }

   public void setCurrentlyGenerating(Supplier<String> var1) {
   }

   public ChunkAccess getChunk(int var1, int var2) {
      return this.getChunk(var1, var2, ChunkStatus.FULL, true);
   }

   public boolean hasChunk(int var1, int var2) {
      return true;
   }

   public Player getNearestPlayer(double var1, double var3, double var5, double var7, Predicate<Entity> var9) {
      return null;
   }

   public boolean addFreshEntity(Entity var1) {
      return true;
   }

   CnYqTtyctg.NxojYhctuF standIn() {
      return this.fZjxRHhxFX;
   }

   public BlockState getBlockState(BlockPos var1) {
      BlockState var2 = this.fZjxRHhxFX.space.mfSJiwzczA(var1);
      if (CPwPvXJpSu.ON && CPwPvXJpSu.CURRENT.get() != null) {
         CPwPvXJpSu.note("s" + var1.getX() + "," + var1.getY() + "," + var1.getZ() + "=" + CPwPvXJpSu.name(var2));
      }

      return var2;
   }

   public FluidState getFluidState(BlockPos var1) {
      return this.fZjxRHhxFX.space.mfSJiwzczA(var1).getFluidState();
   }

   public boolean setBlock(BlockPos var1, BlockState var2, int var3) {
      if (CPwPvXJpSu.ON && CPwPvXJpSu.CURRENT.get() != null) {
         CPwPvXJpSu.note("w" + var1.getX() + "," + var1.getY() + "," + var1.getZ() + "=" + CPwPvXJpSu.name(var2));
      }

      this.fZjxRHhxFX.space.mvQIwUrhPV(var1, var2);
      return true;
   }

   public boolean setBlock(BlockPos var1, BlockState var2, int var3, int var4) {
      if (CPwPvXJpSu.ON && CPwPvXJpSu.CURRENT.get() != null) {
         CPwPvXJpSu.note("w" + var1.getX() + "," + var1.getY() + "," + var1.getZ() + "=" + CPwPvXJpSu.name(var2));
      }

      this.fZjxRHhxFX.space.mvQIwUrhPV(var1, var2);
      return true;
   }

   public boolean removeBlock(BlockPos var1, boolean var2) {
      this.fZjxRHhxFX.space.mvQIwUrhPV(var1, AIR);
      return true;
   }

   public boolean destroyBlock(BlockPos var1, boolean var2, Entity var3, int var4) {
      this.fZjxRHhxFX.space.mvQIwUrhPV(var1, AIR);
      return true;
   }

   public boolean isStateAtPosition(BlockPos var1, Predicate<BlockState> var2) {
      return var2.test(this.getBlockState(var1));
   }

   public boolean isFluidAtPosition(BlockPos var1, Predicate<FluidState> var2) {
      return var2.test(this.getBlockState(var1).getFluidState());
   }

   public boolean isEmptyBlock(BlockPos var1) {
      return this.getBlockState(var1).isAir();
   }

   public RandomSource getRandom() {
      return this.fZjxRHhxFX.random;
   }

   public int getMinY() {
      return this.fZjxRHhxFX.world.minY();
   }

   public int getHeight() {
      return this.fZjxRHhxFX.world.height();
   }

   public int getMaxY() {
      return this.fZjxRHhxFX.world.minY() + this.fZjxRHhxFX.world.height() - 1;
   }

   public BlockPos getHeightmapPos(Types var1, BlockPos var2) {
      return new BlockPos(var2.getX(), this.getHeight(var1, var2.getX(), var2.getZ()), var2.getZ());
   }

   public int getHeight(Types var1, int var2, int var3) {
      int var4 = this.fZjxRHhxFX.space.surface(var1, var2, var3);
      if (CPwPvXJpSu.ON && CPwPvXJpSu.CURRENT.get() != null) {
         CPwPvXJpSu.note("h" + var1.ordinal() + " " + var2 + "," + var3 + "=" + var4);
      }

      return var4;
   }

   public BlockEntity getBlockEntity(BlockPos var1) {
      BlockState var2 = this.getBlockState(var1);
      if (var2.getBlock() instanceof EntityBlock var3) {
         try {
            return var3.newBlockEntity(var1.immutable(), var2);
         } catch (RuntimeException var5) {
            return null;
         }
      } else {
         return null;
      }
   }

   public <T extends BlockEntity> Optional<T> getBlockEntity(BlockPos var1, BlockEntityType<T> var2) {
      BlockEntity var3 = this.getBlockEntity(var1);
      return var3 != null && var3.getType() == var2 ? Optional.of((T)var3) : Optional.empty();
   }

   public boolean ensureCanWrite(BlockPos var1) {
      return true;
   }

   public boolean isWithinWriteZone(BlockPos var1) {
      return true;
   }

   public BlockMatcher findBlocksIn(BlockPos var1, BlockPos var2) {
      return new BoxBlockMatcher(this, var1, var2);
   }

   public int getRawBrightness(BlockPos var1, int var2) {
      return 15 - var2;
   }

   public int getMaxLocalRawBrightness(BlockPos var1) {
      return 15;
   }

   public int getMaxLocalRawBrightness(BlockPos var1, int var2) {
      return 15 - var2;
   }

   public int getBrightness(LightLayer var1, BlockPos var2) {
      return var1 == LightLayer.SKY ? 15 : 0;
   }

   public boolean isClientSide() {
      return false;
   }

   public long getSeed() {
      return this.fZjxRHhxFX.seed;
   }

   long worldSeed() {
      return this.fZjxRHhxFX.world.seed();
   }

   public LevelTickAccess<Block> getBlockTicks() {
      return BlackholeTickAccess.emptyLevelList();
   }

   public LevelTickAccess<Fluid> getFluidTicks() {
      return BlackholeTickAccess.emptyLevelList();
   }

   public Holder<Biome> getBiome(BlockPos var1) {
      return this.fZjxRHhxFX.biomes.apply(var1);
   }

   public void scheduleTick(BlockPos var1, Block var2, int var3) {
   }

   public void scheduleTick(BlockPos var1, Block var2, int var3, TickPriority var4) {
   }

   public void scheduleTick(BlockPos var1, Fluid var2, int var3) {
   }

   public void scheduleTick(BlockPos var1, Fluid var2, int var3, TickPriority var4) {
   }

   public ChunkAccess getChunk(int var1, int var2, ChunkStatus var3, boolean var4) {
      return this.fZjxRHhxFX.chunkAt(var1, var2);
   }

   public BiomeManager getBiomeManager() {
      return new BiomeManager(
         (var1, var2, var3) -> this.fZjxRHhxFX.biomes.apply(new BlockPos(QuartPos.toBlock(var1), QuartPos.toBlock(var2), QuartPos.toBlock(var3))),
         this.fZjxRHhxFX.seed
      );
   }

   public Holder<Biome> getNoiseBiome(int var1, int var2, int var3) {
      return this.fZjxRHhxFX.biomes.apply(new BlockPos(QuartPos.toBlock(var1), QuartPos.toBlock(var2), QuartPos.toBlock(var3)));
   }

   public Holder<Biome> getUncachedNoiseBiome(int var1, int var2, int var3) {
      return this.fZjxRHhxFX.biomes.apply(new BlockPos(QuartPos.toBlock(var1), QuartPos.toBlock(var2), QuartPos.toBlock(var3)));
   }

   public RegistryAccess registryAccess() {
      return this.fZjxRHhxFX.world.registries();
   }

   public FeatureFlagSet enabledFeatures() {
      return this.fZjxRHhxFX.world.any() == null ? FeatureFlags.DEFAULT_FLAGS : this.fZjxRHhxFX.world.any().enabledFeatures();
   }

   public DimensionType dimensionType() {
      return this.fZjxRHhxFX.world.any() == null ? null : this.fZjxRHhxFX.world.any().dimensionType();
   }

   public ServerLevel getLevel() {
      return this.mpavEeULDn();
   }

   public DifficultyInstance getCurrentDifficultyAt(BlockPos var1) {
      return new DifficultyInstance(Difficulty.NORMAL, 0L, 0L, 0.0F);
   }

   public MinecraftServer getServer() {
      return this.mpavEeULDn() == null ? null : this.mpavEeULDn().getServer();
   }

   public EnvironmentAttributeReader environmentAttributes() {
      return this.fZjxRHhxFX.world.any() == null ? null : this.fZjxRHhxFX.world.any().environmentAttributes();
   }

   private ServerLevel mpavEeULDn() {
      return this.fZjxRHhxFX.world.level();
   }

   public long nextSubTickCount() {
      return 0L;
   }

   public LevelData getLevelData() {
      return this.fZjxRHhxFX.world.level() == null ? null : this.fZjxRHhxFX.world.level().getLevelData();
   }

   public ChunkSource getChunkSource() {
      return this.fZjxRHhxFX.chunkSource();
   }

   public void playSound(Entity var1, BlockPos var2, SoundEvent var3, SoundSource var4, float var5, float var6) {
   }

   public void levelEvent(Entity var1, int var2, BlockPos var3, int var4) {
   }

   public void gameEvent(Holder<GameEvent> var1, Vec3 var2, Context var3) {
   }

   public void addParticle(ParticleOptions var1, double var2, double var4, double var6, double var8, double var10, double var12) {
   }

   public int getSeaLevel() {
      return this.fZjxRHhxFX.world != null && this.fZjxRHhxFX.world.generator() != null ? this.fZjxRHhxFX.world.generator().getSeaLevel() : 0;
   }

   public int getSkyDarken() {
      return 0;
   }

   public LevelLightEngine getLightEngine() {
      return null;
   }

   public WorldBorder getWorldBorder() {
      return this.fZjxRHhxFX.world != null && this.fZjxRHhxFX.world.any() != null ? this.fZjxRHhxFX.world.any().getWorldBorder() : fspWbZniJr;
   }

   public List<Entity> getEntities(Entity var1, AABB var2, Predicate<? super Entity> var3) {
      return List.of();
   }

   public <T extends Entity> List<T> getEntities(EntityTypeTest<Entity, T> var1, AABB var2, Predicate<? super T> var3) {
      return List.of();
   }

   public List<Player> players() {
      return List.of();
   }

   public float getShade(Direction var1, boolean var2) {
      return 0.0F;
   }

   public String toString() {
      return "SGVulkanite stand-in world";
   }

   static {
      try {
         Field var0 = Unsafe.class.getDeclaredField("theUnsafe");
         var0.setAccessible(true);
         fzyDvhnUTh = (Unsafe)var0.get(null);
      } catch (ReflectiveOperationException var1) {
         throw new ExceptionInInitializerError(var1);
      }

      fspWbZniJr = new WorldBorder();
   }
}
