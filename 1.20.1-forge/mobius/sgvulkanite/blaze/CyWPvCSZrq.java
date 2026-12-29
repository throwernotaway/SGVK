package mobius.sgvulkanite.blaze;

import com.mojang.blaze3d.pipeline.RenderTarget;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.client.Minecraft;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public final class CyWPvCSZrq {
   private static final Long2IntOpenHashMap fZzfcYDjgB = new Long2IntOpenHashMap();
   private static final Int2IntOpenHashMap fiTJxMLmbP = new Int2IntOpenHashMap();

   private CyWPvCSZrq() {
   }

   private static long mEeRncWzpu(int var0, int var1, int var2) {
      return (long)var0 << 32 | (long)(var1 & 16777215) << 8 | var2 & 0xFF;
   }

   static int of(@Nullable CLeHjZxxBA var0, @Nullable CLeHjZxxBA var1) {
      if (var1 == null && var0 != null && GL11.glIsEnabled(2960)) {
         RenderTarget var2 = Minecraft.m_91087_().m_91385_();
         if (var0.texture() == CQcDjRsAXb.color(var2) && mjNoemDKqr((CpszlbJAZS)CQcDjRsAXb.depth(var2), 0) > 0) {
            var1 = (CLeHjZxxBA)CQcDjRsAXb.mLdMugLOKZ(var2);
         }
      }

      int var9 = var0 == null ? 0 : var0.texture().id;
      int var3 = var1 == null ? 0 : var1.texture().id;
      int var4 = var0 != null ? var0.baseMipLevel() : (var1 != null ? var1.baseMipLevel() : 0);
      long var5 = mEeRncWzpu(var9, var3, var4);
      int var7 = fZzfcYDjgB.get(var5);
      if (var7 != 0) {
         return var7;
      }

      var7 = GL30.glGenFramebuffers();
      GL30.glBindFramebuffer(36160, var7);
      if (var0 != null) {
         GL30.glFramebufferTexture2D(36160, 36064, 3553, var9, var0.baseMipLevel());
      } else {
         GL11.glDrawBuffer(0);
         GL11.glReadBuffer(0);
      }

      if (var1 != null) {
         int var8 = mjNoemDKqr(var1.texture(), var1.baseMipLevel());
         GL30.glFramebufferTexture2D(36160, var8 > 0 ? 33306 : 36096, 3553, var3, var1.baseMipLevel());
      }

      int var11 = GL30.glCheckFramebufferStatus(36160);
      if (var11 != 36053) {
         GL30.glDeleteFramebuffers(var7);
         throw new IllegalStateException("SGVulkanite framebuffer not complete (" + Integer.toHexString(var11) + "): color " + var9 + ", depth " + var3);
      } else {
         fZzfcYDjgB.put(var5, var7);
         return var7;
      }
   }

   private static int mjNoemDKqr(CpszlbJAZS var0, int var1) {
      return fiTJxMLmbP.computeIfAbsent(var0.id, var1x -> {
         int var2 = GL11.glGetInteger(32873);
         GL11.glBindTexture(3553, var1x);
         int var3 = GL11.glGetTexLevelParameteri(3553, var1, 35057);
         GL11.glBindTexture(3553, var2);
         return var3;
      });
   }

   public static int muGAwALEGh(CxHGaixtWg var0, CxHGaixtWg var1) {
      return of((CLeHjZxxBA)var0, (CLeHjZxxBA)var1);
   }

   public static void mNKZIfItCV(int var0) {
      if (var0 != 0) {
         fiTJxMLmbP.remove(var0);
         ObjectIterator var1 = fZzfcYDjgB.long2IntEntrySet().iterator();

         while (var1.hasNext()) {
            Entry var2 = (Entry)var1.next();
            long var3 = var2.getLongKey();
            int var5 = (int)(var3 >>> 32);
            int var6 = (int)(var3 >>> 8 & 16777215L);
            if (var5 == var0 || var6 == (var0 & 16777215)) {
               GL30.glDeleteFramebuffers(var2.getIntValue());
               var1.remove();
            }
         }
      }
   }
}
