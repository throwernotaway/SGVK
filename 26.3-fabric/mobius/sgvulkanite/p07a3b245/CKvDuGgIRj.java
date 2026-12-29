package mobius.sgvulkanite.p07a3b245;

import com.mojang.renderpearl.backend.vulkan.VulkanCommandEncoder;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.Arrays;
import org.lwjgl.vulkan.VK10;
import org.lwjgl.vulkan.VkDevice;

public final class CKvDuGgIRj {
   public static final boolean ON = !"false".equals(System.getProperty("sgvulkanite.keepviews"));
   private static final LongOpenHashSet fcRJWAGZeA = new LongOpenHashSet();
   private static final Long2ObjectOpenHashMap<CKvDuGgIRj.NgVAmnKWyv[]> fHRbAEYCjj = new Long2ObjectOpenHashMap();

   private CKvDuGgIRj() {
   }

   public static synchronized void mYPbAAvWjo(long var0) {
      if (ON) {
         fcRJWAGZeA.add(var0);
      }
   }

   public static synchronized void mYLVCUSVYd(long var0) {
      if (ON) {
         fcRJWAGZeA.remove(var0);
         CKvDuGgIRj.NgVAmnKWyv[] var2 = (CKvDuGgIRj.NgVAmnKWyv[])fHRbAEYCjj.remove(var0);
         if (var2 != null) {
            for (CKvDuGgIRj.NgVAmnKWyv var6 : var2) {
               var6.encoder.queueForDestroy(() -> VK10.vkDestroyBufferView(var6.device, var6.view, null));
            }
         }
      }
   }

   public static synchronized long mjuLEeagXf(long var0, int var2, long var3, long var5) {
      CKvDuGgIRj.NgVAmnKWyv[] var7 = (CKvDuGgIRj.NgVAmnKWyv[])fHRbAEYCjj.get(var0);
      if (var7 != null) {
         for (CKvDuGgIRj.NgVAmnKWyv var11 : var7) {
            if (var11.format == var2 && var11.offset == var3 && var11.range == var5) {
               return var11.view;
            }
         }
      }

      return 0L;
   }

   public static synchronized boolean miewstDlpA(long var0, int var2, long var3, long var5, long var7, VkDevice var9, VulkanCommandEncoder var10) {
      if (ON && fcRJWAGZeA.contains(var0)) {
         CKvDuGgIRj.NgVAmnKWyv[] var11 = (CKvDuGgIRj.NgVAmnKWyv[])fHRbAEYCjj.get(var0);
         CKvDuGgIRj.NgVAmnKWyv[] var12 = var11 == null ? new CKvDuGgIRj.NgVAmnKWyv[1] : Arrays.copyOf(var11, var11.length + 1);
         var12[var12.length - 1] = new CKvDuGgIRj.NgVAmnKWyv(var2, var3, var5, var7, var9, var10);
         fHRbAEYCjj.put(var0, var12);
         return true;
      } else {
         return false;
      }
   }

   public static synchronized int kept() {
      return fHRbAEYCjj.size();
   }

   private record NgVAmnKWyv(int format, long offset, long range, long view, VkDevice device, VulkanCommandEncoder encoder) {
   }
}
