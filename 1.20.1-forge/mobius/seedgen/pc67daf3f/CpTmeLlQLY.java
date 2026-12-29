package mobius.seedgen.pc67daf3f;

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
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkSource;
import net.minecraft.world.level.chunk.ChunkStatus;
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

final class CpTmeLlQLY extends WorldGenRegion implements WorldGenLevel {
   private static final BlockState AIR = Blocks.f_50016_.m_49966_();
   private CnXxypmTFe.NDERFWWGJO fMyUKpERah;
   private ChunkPos fohwifmbYK = ChunkPos.f_186419_;
   private StructureManager structures;
   private static final Unsafe fmHxwMKsPM;
   private static final WorldBorder fUZqNHrwKD;

   private CpTmeLlQLY() {
      super(null, null, null, 0);
   }

   static CpTmeLlQLY of(CnXxypmTFe.NDERFWWGJO var0) {
      try {
         CpTmeLlQLY var1 = (CpTmeLlQLY)fmHxwMKsPM.allocateInstance(CpTmeLlQLY.class);
         var1.fMyUKpERah = var0;
         var1.fohwifmbYK = ChunkPos.f_186419_;
         return var1;
      } catch (InstantiationException var2) {
         throw new IllegalStateException(var2);
      }
   }

   void center(int var1, int var2) {
      this.fohwifmbYK = new ChunkPos(var1, var2);
   }

   @Nullable StructureManager structures(StructureManager var1) {
      if (this.structures == null) {
         try {
            this.structures = var1.m_220468_(this);
         } catch (RuntimeException var3) {
            return null;
         }
      }

      return this.structures;
   }

   public ChunkPos m_143488_() {
      return this.fohwifmbYK;
   }

   public boolean m_215159_(ChunkPos var1, int var2) {
      return false;
   }

   public void m_143497_(Supplier<String> var1) {
   }

   public ChunkAccess m_6325_(int var1, int var2) {
      return this.m_6522_(var1, var2, ChunkStatus.f_62326_, true);
   }

   public boolean m_7232_(int var1, int var2) {
      return true;
   }

   public Player m_5788_(double var1, double var3, double var5, double var7, Predicate<Entity> var9) {
      return null;
   }

   public boolean m_7967_(Entity var1) {
      return true;
   }

   CnXxypmTFe.NDERFWWGJO standIn() {
      return this.fMyUKpERah;
   }

   public BlockState m_8055_(BlockPos var1) {
      return this.fMyUKpERah.space.mnoMnfWyFY(var1);
   }

   public FluidState m_6425_(BlockPos var1) {
      return this.fMyUKpERah.space.mnoMnfWyFY(var1).m_60819_();
   }

   public boolean m_7731_(BlockPos var1, BlockState var2, int var3) {
      this.fMyUKpERah.space.mseLhXwZBl(var1, var2);
      return true;
   }

   public boolean m_6933_(BlockPos var1, BlockState var2, int var3, int var4) {
      this.fMyUKpERah.space.mseLhXwZBl(var1, var2);
      return true;
   }

   public boolean m_7471_(BlockPos var1, boolean var2) {
      this.fMyUKpERah.space.mseLhXwZBl(var1, AIR);
      return true;
   }

   public boolean m_7740_(BlockPos var1, boolean var2, Entity var3, int var4) {
      this.fMyUKpERah.space.mseLhXwZBl(var1, AIR);
      return true;
   }

   public boolean m_7433_(BlockPos var1, Predicate<BlockState> var2) {
      return var2.test(this.m_8055_(var1));
   }

   public boolean m_142433_(BlockPos var1, Predicate<FluidState> var2) {
      return var2.test(this.m_8055_(var1).m_60819_());
   }

   public boolean m_46859_(BlockPos var1) {
      return this.m_8055_(var1).m_60795_();
   }

   public RandomSource m_213780_() {
      return this.fMyUKpERah.random;
   }

   public int m_141937_() {
      return this.fMyUKpERah.world.minY();
   }

   public int m_141928_() {
      return this.fMyUKpERah.world.height();
   }

   public BlockPos m_5452_(Types var1, BlockPos var2) {
      return new BlockPos(var2.m_123341_(), this.m_6924_(var1, var2.m_123341_(), var2.m_123343_()), var2.m_123343_());
   }

   public int m_6924_(Types var1, int var2, int var3) {
      return this.fMyUKpERah.space.surface(var1, var2, var3);
   }

   public BlockEntity m_7702_(BlockPos var1) {
      BlockState var2 = this.m_8055_(var1);
      if (var2.m_60734_() instanceof EntityBlock var3) {
         try {
            return var3.m_142194_(var1.m_7949_(), var2);
         } catch (RuntimeException var5) {
            return null;
         }
      } else {
         return null;
      }
   }

   public <T extends BlockEntity> Optional<T> m_141902_(BlockPos var1, BlockEntityType<T> var2) {
      BlockEntity var3 = this.m_7702_(var1);
      return var3 != null && var3.m_58903_() == var2 ? Optional.of((T)var3) : Optional.empty();
   }

   public boolean m_180807_(BlockPos var1) {
      return true;
   }

   public int m_45524_(BlockPos var1, int var2) {
      return 15 - var2;
   }

   public int m_46803_(BlockPos var1) {
      return 15;
   }

   public int m_46849_(BlockPos var1, int var2) {
      return 15 - var2;
   }

   public int m_45517_(LightLayer var1, BlockPos var2) {
      return var1 == LightLayer.SKY ? 15 : 0;
   }

   public boolean m_5776_() {
      return false;
   }

   public long m_7328_() {
      return this.fMyUKpERah.seed;
   }

   long worldSeed() {
      return this.fMyUKpERah.world.seed();
   }

   public LevelTickAccess<Block> m_183326_() {
      return BlackholeTickAccess.m_193145_();
   }

   public LevelTickAccess<Fluid> m_183324_() {
      return BlackholeTickAccess.m_193145_();
   }

   public Holder<Biome> m_204166_(BlockPos var1) {
      return this.fMyUKpERah.biomes.apply(var1);
   }

   public void m_186460_(BlockPos var1, Block var2, int var3) {
   }

   public void m_186464_(BlockPos var1, Block var2, int var3, TickPriority var4) {
   }

   public void m_186469_(BlockPos var1, Fluid var2, int var3) {
   }

   public void m_186473_(BlockPos var1, Fluid var2, int var3, TickPriority var4) {
   }

   public ChunkAccess m_6522_(int var1, int var2, ChunkStatus var3, boolean var4) {
      return this.fMyUKpERah.chunkAt(var1, var2);
   }

   public BiomeManager m_7062_() {
      return new BiomeManager(
         (var1, var2, var3) -> this.fMyUKpERah.biomes.apply(new BlockPos(QuartPos.m_175402_(var1), QuartPos.m_175402_(var2), QuartPos.m_175402_(var3))),
         this.fMyUKpERah.seed
      );
   }

   public Holder<Biome> m_203495_(int var1, int var2, int var3) {
      return this.fMyUKpERah.biomes.apply(new BlockPos(QuartPos.m_175402_(var1), QuartPos.m_175402_(var2), QuartPos.m_175402_(var3)));
   }

   public Holder<Biome> m_203675_(int var1, int var2, int var3) {
      return this.fMyUKpERah.biomes.apply(new BlockPos(QuartPos.m_175402_(var1), QuartPos.m_175402_(var2), QuartPos.m_175402_(var3)));
   }

   public RegistryAccess m_9598_() {
      return this.fMyUKpERah.world.registries();
   }

   public FeatureFlagSet m_246046_() {
      return this.fMyUKpERah.world.any() == null ? FeatureFlags.f_244332_ : this.fMyUKpERah.world.any().m_246046_();
   }

   public DimensionType m_6042_() {
      return this.fMyUKpERah.world.any() == null ? null : this.fMyUKpERah.world.any().m_6042_();
   }

   public ServerLevel m_6018_() {
      return this.mWceUFGJyc();
   }

   public DifficultyInstance m_6436_(BlockPos var1) {
      return new DifficultyInstance(Difficulty.NORMAL, 0L, 0L, 0.0F);
   }

   public MinecraftServer m_7654_() {
      return this.mWceUFGJyc() == null ? null : this.mWceUFGJyc().m_7654_();
   }

   private ServerLevel mWceUFGJyc() {
      return this.fMyUKpERah.world.level();
   }

   public long m_183596_() {
      return 0L;
   }

   public LevelData m_6106_() {
      return this.fMyUKpERah.world.level() == null ? null : this.fMyUKpERah.world.level().m_6106_();
   }

   public ChunkSource m_7726_() {
      return this.fMyUKpERah.chunkSource();
   }

   public void m_5594_(Player var1, BlockPos var2, SoundEvent var3, SoundSource var4, float var5, float var6) {
   }

   public void m_5898_(Player var1, int var2, BlockPos var3, int var4) {
   }

   public void m_214171_(GameEvent var1, Vec3 var2, Context var3) {
   }

   public void m_7106_(ParticleOptions var1, double var2, double var4, double var6, double var8, double var10, double var12) {
   }

   public int m_5736_() {
      return this.fMyUKpERah.world != null && this.fMyUKpERah.world.generator() != null ? this.fMyUKpERah.world.generator().m_6337_() : 0;
   }

   public int m_7445_() {
      return 0;
   }

   public LevelLightEngine m_5518_() {
      return null;
   }

   public WorldBorder m_6857_() {
      return this.fMyUKpERah.world != null && this.fMyUKpERah.world.any() != null ? this.fMyUKpERah.world.any().m_6857_() : fUZqNHrwKD;
   }

   public List<Entity> m_6249_(Entity var1, AABB var2, Predicate<? super Entity> var3) {
      return List.of();
   }

   public <T extends Entity> List<T> m_142425_(EntityTypeTest<Entity, T> var1, AABB var2, Predicate<? super T> var3) {
      return List.of();
   }

   public List<Player> m_6907_() {
      return List.of();
   }

   public float m_7717_(Direction var1, boolean var2) {
      return 0.0F;
   }

   public String toString() {
      return "SGVulkanite stand-in world";
   }

   static {
      try {
         Field var0 = Unsafe.class.getDeclaredField("theUnsafe");
         var0.setAccessible(true);
         fmHxwMKsPM = (Unsafe)var0.get(null);
      } catch (ReflectiveOperationException var1) {
         throw new ExceptionInInitializerError(var1);
      }

      fUZqNHrwKD = new WorldBorder();
   }
}
