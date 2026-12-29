package mobius.seedgen.pc67daf3f;

import net.minecraft.world.level.StructureManager;
import org.jspecify.annotations.Nullable;

public final class CXOhJwZCHw {
   private CXOhJwZCHw() {
   }

   public static @Nullable StructureManager structuresWhileRunning(StructureManager var0) {
      CpTmeLlQLY var1 = CnXxypmTFe.RUNNING_IN.get();
      return var1 == null ? null : var1.structures(var0);
   }

   public static boolean running() {
      return CnXxypmTFe.RUNNING_IN.get() != null;
   }
}
