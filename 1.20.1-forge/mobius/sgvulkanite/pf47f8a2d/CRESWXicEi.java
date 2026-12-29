package mobius.sgvulkanite.pf47f8a2d;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.stream.Stream;
import mobius.sgvulkanite.p3812cd76.CmNqIqOPFR;
import org.jspecify.annotations.Nullable;

public final class CRESWXicEi extends CAZWbsLOMG {
   private final Path folder;

   public CRESWXicEi(String var1, Path var2, CmNqIqOPFR var3, int var4, int var5, @Nullable Path var6) {
      super(var1, var3, var4, var5, var6);
      this.folder = var2;
   }

   @Override
   protected String reading() {
      return "reading explored chunks";
   }

   @Override
   protected void work() throws IOException {
      ArrayList var1;
      try (Stream var2 = Files.list(this.folder)) {
         var1 = new ArrayList<>(var2.filter(var0 -> region(var0) != null).toList());
      }

      this.nearestFirst(var1, CRESWXicEi::region);
      this.total = Math.max(1, var1.size());
      this.phase = CAZWbsLOMG.Phase.BUILDING;

      for (Path var3 : var1) {
         if (this.cancelled) {
            return;
         }

         int[] var4 = region(var3);
         byte[][] var5 = new byte[1024][];
         if (!CmNqIqOPFR.readSavedRegion(var3, var5)) {
            this.skipped.incrementAndGet();
         }

         for (int var6 = 0; var6 < 1024; var6++) {
            if (var5[var6] != null) {
               switch (this.store.importSaved(var4[0] * 32 + (var6 & 31), var4[1] * 32 + (var6 >> 5), var5[var6])) {
                  case 0:
                     this.kept.incrementAndGet();
                     break;
                  case 1:
                     this.imported.incrementAndGet();
                     break;
                  default:
                     this.skipped.incrementAndGet();
               }
            }
         }

         this.done++;
      }
   }

   static int @Nullable [] region(Path var0) {
      String[] var1 = var0.getFileName().toString().split("\\.");
      if (var1.length == 4 && var1[0].equals("r") && var1[3].equals("sld")) {
         try {
            return new int[]{Integer.parseInt(var1[1]), Integer.parseInt(var1[2])};
         } catch (NumberFormatException var3) {
            return null;
         }
      } else {
         return null;
      }
   }
}
