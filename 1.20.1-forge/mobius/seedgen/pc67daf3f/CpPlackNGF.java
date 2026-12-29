package mobius.seedgen.pc67daf3f;

import mobius.seedgen.core.SeedGenCore;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.HolderLookup.RegistryLookup;
import net.minecraft.core.RegistryAccess.Frozen;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterLists;
import net.minecraft.world.level.biome.TheEndBiomeSource;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;

public record CpPlackNGF(
   ResourceKey<Level> dimension, long seed, RegistryAccess registries, NoiseBasedChunkGenerator generator, RandomState randomState, ServerLevel level
) {
   public String dimensionName() {
      return this.dimension.m_135782_().toString();
   }

   public NoiseGeneratorSettings settings() {
      return (NoiseGeneratorSettings)this.generator.m_224341_().m_203334_();
   }

   public BiomeSource biomeSource() {
      return this.generator.m_62218_();
   }

   public boolean isOverworld() {
      return this.dimension.equals(Level.f_46428_);
   }

   public boolean isNether() {
      return this.dimension.equals(Level.f_46429_);
   }

   public boolean isEnd() {
      return this.dimension.equals(Level.f_46430_);
   }

   public boolean hosted() {
      return this.level != null;
   }

   public Level anyLevel() {
      if (this.level != null) {
         return this.level;
      }

      try {
         return CpPlackNGF.NFlPoUQCis.mAmdmRSINZ();
      } catch (LinkageError | RuntimeException var2) {
         return null;
      }
   }

   public static CpPlackNGF of(ServerLevel var0) {
      return var0.m_7726_().m_8481_() instanceof NoiseBasedChunkGenerator var1
         ? new CpPlackNGF(var0.m_46472_(), var0.m_7328_(), var0.m_9598_(), var1, var0.m_7726_().m_214994_(), var0)
         : null;
   }

   public static CpPlackNGF fromSeed(ResourceKey<Level> var0, long var1, ResourceLocation var3) {
      Frozen var4 = ClTsfUjwxF.get();
      if (var4 == null) {
         return null;
      }

      Holder var5 = (Holder)var4.m_255025_(Registries.f_256932_).m_254902_(ResourceKey.m_135785_(Registries.f_256932_, var3)).orElse(null);
      if (var5 == null) {
         return null;
      }

      BiomeSource var6 = biomeSourceFor(var0, var4);
      return var6 == null
         ? null
         : new CpPlackNGF(
            var0,
            var1,
            var4,
            new NoiseBasedChunkGenerator(var6, var5),
            RandomState.m_255302_((NoiseGeneratorSettings)var5.m_203334_(), var4.m_255025_(Registries.f_256865_), var1),
            null
         );
   }

   private static BiomeSource biomeSourceFor(ResourceKey<Level> var0, Provider var1) {
      BiomeSource var2 = definedBiomeSource(var0);
      if (var2 != null) {
         return var2;
      }

      RegistryLookup var3 = var1.m_255025_(Registries.f_256952_);
      if (var0.equals(Level.f_46430_)) {
         return TheEndBiomeSource.m_254978_(var3);
      }

      ResourceKey var4 = var0.equals(Level.f_46429_) ? MultiNoiseBiomeSourceParameterLists.f_273830_ : MultiNoiseBiomeSourceParameterLists.f_273878_;
      return MultiNoiseBiomeSource.m_274591_(var1.m_255025_(Registries.f_273919_).m_255043_(var4));
   }

   private static BiomeSource definedBiomeSource(ResourceKey<Level> var0) {
      try {
         Registry var1 = ClTsfUjwxF.dimensions();
         if (var1 == null) {
            return null;
         }

         LevelStem var2 = (LevelStem)var1.m_6246_(ResourceKey.m_135785_(Registries.f_256862_, var0.m_135782_()));
         return var2 == null ? null : var2.f_63976_().m_62218_();
      } catch (LinkageError | RuntimeException var3) {
         SeedGenCore.LOGGER
            .warn("SGVulkanite could not read how {} places its biomes, the world type's own placement is used: {}", var0.m_135782_(), var3.toString());
         return null;
      }
   }

   private static final class NFlPoUQCis {
      static Level mAmdmRSINZ() {
         Minecraft var0 = Minecraft.m_91087_();
         return var0 == null ? null : var0.f_91073_;
      }
   }
}
