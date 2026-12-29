package mobius.seedgen.p3e22e553;

import net.minecraft.world.level.StructureManager;
import org.jspecify.annotations.Nullable;

public final class CywNiiXKTK {
   private CywNiiXKTK() {
   }

   public static @Nullable StructureManager structuresWhileRunning(StructureManager var0) {
      CeDDdAFqKG var1 = CnYqTtyctg.RUNNING_IN.get();
      return var1 == null ? null : var1.structures(var0);
   }

   public static boolean running() {
      return CnYqTtyctg.RUNNING_IN.get() != null;
   }
}
