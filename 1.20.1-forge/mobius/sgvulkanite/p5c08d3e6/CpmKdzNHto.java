package mobius.sgvulkanite.p5c08d3e6;

import net.minecraft.core.RegistryAccess;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.HolderLookup.RegistryLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.Carvers;
import net.minecraft.data.worldgen.ProcessorLists;
import net.minecraft.data.worldgen.biome.BiomeData;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.world.level.biome.Biome;

final class CpmKdzNHto {
   private CpmKdzNHto() {
   }

   static RegistryLookup<Biome> build() {
      return new RegistrySetBuilder()
         .m_254916_(Registries.f_257011_, ProcessorLists::m_254888_)
         .m_254916_(Registries.f_257003_, Carvers::m_254873_)
         .m_254916_(Registries.f_256911_, FeatureUtils::m_254925_)
         .m_254916_(Registries.f_256988_, PlacementUtils::m_255199_)
         .m_254916_(Registries.f_256952_, BiomeData::m_272174_)
         .m_255144_(RegistryAccess.m_206165_(BuiltInRegistries.f_257047_))
         .m_255025_(Registries.f_256952_);
   }
}
