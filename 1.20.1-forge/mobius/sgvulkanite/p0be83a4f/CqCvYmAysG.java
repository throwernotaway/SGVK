package mobius.sgvulkanite.p0be83a4f;

import com.mojang.datafixers.util.Either;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;
import net.minecraft.Util;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkStatus;

final class CqCvYmAysG {
   private final ChunkStatus status;
   private final CqCvYmAysG.NeegWEbOIK fYIegpynXp;

   CqCvYmAysG(ChunkStatus var1) {
      this.status = var1;
      ArrayList var2 = new ArrayList();
      int var3 = 0;

      while (true) {
         ChunkStatus var4 = var3 == 0 ? var1.m_62482_() : ChunkStatus.m_156185_(ChunkStatus.m_62370_(var1) + var3);
         if (var3 > 0 && var4 == ChunkStatus.f_62314_) {
            this.fYIegpynXp = new CqCvYmAysG.NeegWEbOIK(var2.toArray(new ChunkStatus[0]));
            return;
         }

         var2.add(var4);
         var3++;
      }
   }

   int mwcoYrjOJX() {
      return this.status == ChunkStatus.f_62322_ ? 1 : 0;
   }

   ChunkStatus mixuTzqtPt() {
      return this.status;
   }

   CqCvYmAysG.NeegWEbOIK mXDAnqPpIx() {
      return this.fYIegpynXp;
   }

   int mddtltyXxC(ChunkStatus var1) {
      int var2 = 0;

      for (int var3 = 0; var3 <= this.fYIegpynXp.mgsvccZKJO(); var3++) {
         if (this.fYIegpynXp.get(var3).m_62427_(var1)) {
            var2 = var3;
         }
      }

      return var2;
   }

   CompletableFuture<ChunkAccess> apply(CaLJQrlIOb var1, CxbiWFWtxH<CTsuAzCbFR> var2, ChunkAccess var3) {
      int var4 = this.status.m_62488_();
      int var5 = var3.m_7697_().f_45578_;
      int var6 = var3.m_7697_().f_45579_;
      ArrayList var7 = new ArrayList((2 * var4 + 1) * (2 * var4 + 1));

      for (int var8 = -var4; var8 <= var4; var8++) {
         for (int var9 = -var4; var9 <= var4; var9++) {
            var7.add(var9 == 0 && var8 == 0 ? var3 : ((CTsuAzCbFR)var2.get(var5 + var9, var6 + var8)).getLatestChunk());
         }
      }

      return this.status
         .m_280308_(
            Util.m_183991_(),
            var1.level(),
            var1.generator(),
            var1.structureManager(),
            var1.lightEngine(),
            var0 -> CompletableFuture.completedFuture(Either.left(var0)),
            var7
         )
         .thenApply(var1x -> (ChunkAccess)var1x.map(var0 -> var0, var1xx -> {
            throw new IllegalStateException("chunk step " + this.status + " failed: " + var1xx);
         }));
   }

   static final class NeegWEbOIK {
      private final ChunkStatus[] ftboYGyyPc;

      NeegWEbOIK(ChunkStatus[] var1) {
         this.ftboYGyyPc = var1;
      }

      int mgsvccZKJO() {
         return this.ftboYGyyPc.length - 1;
      }

      ChunkStatus get(int var1) {
         return var1 < this.ftboYGyyPc.length ? this.ftboYGyyPc[var1] : ChunkStatus.f_62314_;
      }
   }
}
