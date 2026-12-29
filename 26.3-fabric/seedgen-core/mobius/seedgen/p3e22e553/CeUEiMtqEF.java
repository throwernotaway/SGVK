package mobius.seedgen.p3e22e553;

import mobius.seedgen.core.SeedGenCore;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.HolderLookup.RegistryLookup;
import net.minecraft.core.RegistryAccess.Frozen;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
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

public record CeUEiMtqEF(
   ResourceKey<Level> dimension, long seed, RegistryAccess registries, NoiseBasedChunkGenerator generator, RandomState randomState, ServerLevel level
) {
   public String dimensionName() {
      return this.dimension.identifier().toString();
   }

   public NoiseGeneratorSettings settings() {
      return (NoiseGeneratorSettings)this.generator.generatorSettings().value();
   }

   public BiomeSource biomeSource() {
      return this.generator.getBiomeSource();
   }

   public boolean isOverworld() {
      return this.dimension.equals(Level.OVERWORLD);
   }

   public boolean isNether() {
      return this.dimension.equals(Level.NETHER);
   }

   public boolean isEnd() {
      return this.dimension.equals(Level.END);
   }

   public boolean hosted() {
      return this.level != null;
   }

   public Level anyLevel() {
      if (this.level != null) {
         return this.level;
      }

      try {
         return CeUEiMtqEF.NYmJdbSKgl.mYOHhQzfTB();
      } catch (LinkageError | RuntimeException var2) {
         return null;
      }
   }

   public static CeUEiMtqEF of(ServerLevel var0) {
      return var0.getChunkSource().getGenerator() instanceof NoiseBasedChunkGenerator var1
         ? new CeUEiMtqEF(var0.dimension(), var0.getSeed(), var0.registryAccess(), var1, var0.getChunkSource().randomState(), var0)
         : null;
   }

   public static CeUEiMtqEF fromSeed(ResourceKey<Level> var0, long var1, Identifier var3) {
      Frozen var4 = CmSkZCWuec.get();
      if (var4 == null) {
         return null;
      }

      Holder var5 = (Holder)var4.lookupOrThrow(Registries.NOISE_SETTINGS).get(ResourceKey.create(Registries.NOISE_SETTINGS, var3)).orElse(null);
      if (var5 == null) {
         return null;
      }

      BiomeSource var6 = biomeSourceFor(var0, var4);
      return var6 == null
         ? null
         : new CeUEiMtqEF(
            var0,
            var1,
            var4,
            new NoiseBasedChunkGenerator(var6, var5),
            RandomState.create(var4.lookupOrThrow(Registries.NOISE), var1, (NoiseGeneratorSettings)var5.value()),
            null
         );
   }

   private static BiomeSource biomeSourceFor(ResourceKey<Level> var0, Provider var1) {
      BiomeSource var2 = definedBiomeSource(var0);
      if (var2 != null) {
         return var2;
      }

      RegistryLookup var3 = var1.lookupOrThrow(Registries.BIOME);
      if (var0.equals(Level.END)) {
         return TheEndBiomeSource.create(var3);
      }

      ResourceKey var4 = var0.equals(Level.NETHER) ? MultiNoiseBiomeSourceParameterLists.NETHER : MultiNoiseBiomeSourceParameterLists.OVERWORLD;
      return MultiNoiseBiomeSource.createFromPreset(var1.lookupOrThrow(Registries.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST).getOrThrow(var4));
   }

   private static BiomeSource definedBiomeSource(ResourceKey<Level> var0) {
      try {
         Registry var1 = CmSkZCWuec.dimensions();
         if (var1 == null) {
            return null;
         }

         LevelStem var2 = (LevelStem)var1.getValue(ResourceKey.create(Registries.LEVEL_STEM, var0.identifier()));
         return var2 == null ? null : var2.generator().getBiomeSource();
      } catch (LinkageError | RuntimeException var3) {
         SeedGenCore.LOGGER
            .warn("SGVulkanite could not read how {} places its biomes, the world type's own placement is used: {}", var0.identifier(), var3.toString());
         return null;
      }
   }

   private static final class NYmJdbSKgl {
      static Level mYOHhQzfTB() {
         Minecraft var0 = Minecraft.getInstance();
         return var0 == null ? null : var0.level;
      }
   }
}
