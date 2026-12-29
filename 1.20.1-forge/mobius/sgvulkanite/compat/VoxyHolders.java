package mobius.sgvulkanite.compat;

import org.jspecify.annotations.Nullable;

public final class VoxyHolders {
   private VoxyHolders() {
   }

   public interface DhPipeline {
      @Nullable DhLods sgvulkanite$dhLods();
   }

   public interface Pipeline {
      @Nullable VoxyLods sgvulkanite$voxyLods();
   }

   public interface ProgramSet {
      @Nullable VoxyPatch sgvulkanite$voxyPatch();
   }
}
