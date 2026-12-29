package mobius.sgvulkanite.p0be83a4f;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ThreadedLevelLightEngine;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

record CaLJQrlIOb(ServerLevel level, ChunkGenerator generator, StructureTemplateManager structureManager, ThreadedLevelLightEngine lightEngine) {
   static CaLJQrlIOb of(ServerLevel var0) {
      return new CaLJQrlIOb(var0, var0.m_7726_().m_8481_(), var0.m_215082_(), var0.m_7726_().m_7827_());
   }
}
