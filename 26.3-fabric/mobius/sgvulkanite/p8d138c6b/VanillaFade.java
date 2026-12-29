package mobius.sgvulkanite.p8d138c6b;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import java.nio.ByteBuffer;

final class VanillaFade implements AutoCloseable {
   final GpuBuffer buffer;
   private final int[] words = new int[4096];
   private long version = Long.MIN_VALUE;
   private boolean dirty = true;
   int minX = 1;
   int minZ = 1;
   int maxX = 0;
   int maxZ = 0;

   VanillaFade() {
      this.buffer = RenderSystem.getDevice().createBuffer(() -> "SGVulkanite vanilla fade", 264, this.words.length * 4L);
   }

   void set(ByteBuffer var1, long var2) {
      if (var2 != this.version) {
         this.version = var2;
         int var4 = 128;
         int var5 = 128;
         int var6 = -1;
         int var7 = -1;

         for (int var8 = 0; var8 < this.words.length; var8++) {
            this.words[var8] = var1.get(var8 * 4) & 255
               | (var1.get(var8 * 4 + 1) & 255) << 8
               | (var1.get(var8 * 4 + 2) & 255) << 16
               | (var1.get(var8 * 4 + 3) & 255) << 24;
            if (this.words[var8] != 0) {
               int var9 = var8 * 4 % 128;
               int var10 = var8 * 4 / 128;
               var4 = Math.min(var4, var9);
               var6 = Math.max(var6, var9 + 3);
               var5 = Math.min(var5, var10);
               var7 = Math.max(var7, var10);
            }
         }

         this.minX = var4;
         this.minZ = var5;
         this.maxX = var6;
         this.maxZ = var7;
         this.dirty = true;
      }
   }

   void flush(CscKGHNhyl.NSBZrkYOSd var1) {
      if (this.dirty) {
         var1.stage(this.buffer, 0L, this.words, this.words.length * 4L);
         this.dirty = false;
      }
   }

   @Override
   public void close() {
      this.buffer.close();
   }
}
