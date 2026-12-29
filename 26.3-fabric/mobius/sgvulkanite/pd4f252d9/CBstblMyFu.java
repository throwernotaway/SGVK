package mobius.sgvulkanite.pd4f252d9;

import net.minecraft.core.RegistryAccess;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.HolderLookup.RegistryLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BlockStateProviders;
import net.minecraft.data.worldgen.Carvers;
import net.minecraft.data.worldgen.ProcessorLists;
import net.minecraft.data.worldgen.biome.BiomeData;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.world.level.biome.Biome;

final class CBstblMyFu {
   private CBstblMyFu() {
   }

   static RegistryLookup<Biome> build() {
      return new RegistrySetBuilder()
         .add(Registries.PROCESSOR_LIST, ProcessorLists::bootstrap)
         .add(Registries.BLOCK_STATE_PROVIDER, BlockStateProviders::bootstrap)
         .add(Registries.CARVER, Carvers::bootstrap)
         .add(Registries.FEATURE, FeatureUtils::bootstrap)
         .add(Registries.PLACED_FEATURE, PlacementUtils::bootstrap)
         .add(Registries.BIOME, BiomeData::bootstrap)
         .build(RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY))
         .lookupOrThrow(Registries.BIOME);
   }
}
