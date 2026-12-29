package mobius.sgvulkanite.compat;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p9b923859.CUbLKSIWTX;
import net.caffeinemc.mods.sodium.client.render.chunk.LocalSectionIndex;
import net.caffeinemc.mods.sodium.client.render.chunk.UniformBufferManager;
import net.caffeinemc.mods.sodium.client.render.chunk.region.RenderRegion;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Util;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.Vec3;

public final class SodiumFade {
   private static final Long2IntOpenHashMap pending = new Long2IntOpenHashMap();
   private static final LongOpenHashSet hidden = new LongOpenHashSet();
   private static final int NOT_YET = 1073741823;
   private static final boolean HIDE_UNTIL_SHOWN = !"false".equals(System.getProperty("sgvulkanite.hideuntilshown"));
   private static final Long2ObjectOpenHashMap<Long2ObjectOpenHashMap<RenderRegion>> leftSections = new Long2ObjectOpenHashMap();
   public static volatile long lateReveals;
   public static volatile long lateUploads;
   private static final boolean RETURN_ALL = !"false".equals(System.getProperty("sgvulkanite.fadereturn"));
   private static final boolean LATE_AT_ONCE = !"false".equals(System.getProperty("sgvulkanite.lateatonce"));
   private static final boolean PURGE = !"false".equals(System.getProperty("sgvulkanite.regionpurge"));
   private static final Set<RenderRegion> deleted = Collections.newSetFromMap(new IdentityHashMap<>());
   public static volatile long misdirected;
   public static volatile long regionsGone;
   public static final long[] droppedForGone = new long[3];

   private SodiumFade() {
   }

   public static int uploadTime(RenderRegion var0, int var1, int var2, int var3) {
      if (var3 != -1 && var1 >= 0 && HIDE_UNTIL_SHOWN && !SGVulkanite.otherLevel()) {
         int var4 = var0.getChunkX() + LocalSectionIndex.unpackX(var2);
         int var5 = var0.getChunkZ() + LocalSectionIndex.unpackZ(var2);
         long var6 = SGVulkanite.fadesChunks() ? SGVulkanite.shownAt(ChunkPos.pack(var4, var5)) : Long.MIN_VALUE;
         if (!SGVulkanite.fadesChunks()) {
            return var3;
         }

         if (var6 != Long.MIN_VALUE) {
            if (Util.getMillis() - var6 > SGVulkanite.FADE_MILLIS && SGVulkanite.leftAt(ChunkPos.pack(var4, var5)) == Long.MIN_VALUE) {
               lateUploads++;
               return LATE_AT_ONCE ? -1 : var3;
            } else {
               return var3;
            }
         } else {
            synchronized (pending) {
               hidden.add((long)var1 << 8 | var2);
               waitingIn(ChunkPos.pack(var4, var5)).put((long)var1 << 8 | var2, var0);
               return 1073741823;
            }
         }
      } else {
         return var3;
      }
   }

   public static boolean collected(RenderRegion var0, int var1, int var2, int var3, int var4) {
      long var5 = SGVulkanite.chunkShown(var2, var4);
      int var7 = var0.getId();
      if (var7 < 0) {
         return true;
      }

      long var8 = (long)var7 << 8 | var1;
      boolean var10;
      synchronized (pending) {
         var10 = hidden.remove(var8);
      }

      if (var5 != Long.MIN_VALUE && RETURN_ALL) {
         release(var2, var4, var5, var8);
      }

      if (var10 && var5 != Long.MIN_VALUE && Util.getMillis() - var5 > SGVulkanite.FADE_MILLIS) {
         lateReveals++;
      }

      if (var5 == Long.MIN_VALUE) {
         if (var10) {
            synchronized (pending) {
               pending.put(var8, -1);
            }
         }

         return !var10;
      } else {
         long var28 = Util.getMillis();
         if (var28 - var5 > SGVulkanite.FADE_MILLIS + 250L && !var10) {
            return true;
         }

         CUbLKSIWTX.NrPsFtSljL var13 = CUbLKSIWTX.eyes();
         Vec3 var14 = var13 != null ? var13.pos() : Minecraft.getInstance().gameRenderer.mainCamera().position();
         double var15 = var2 * 16 + 8 - var14.x;
         double var17 = var3 * 16 + 8 - var14.y;
         double var19 = var4 * 16 + 8 - var14.z;
         if (var15 * var15 + var17 * var17 + var19 * var19 < 768.0) {
            if (var10) {
               synchronized (pending) {
                  pending.put(var8, -1);
               }
            }

            return !var10;
         } else {
            int var21 = (int)Math.max(0L, System.currentTimeMillis() - var0.getCreationTime() - (var28 - var5));
            synchronized (pending) {
               pending.put(var8, var21);
            }

            return !var10;
         }
      }
   }

   public static void leaving(RenderRegion var0, int var1, int var2, int var3) {
      long var4 = SGVulkanite.leftAt(ChunkPos.pack(var2, var3));
      int var6 = var0.getId();
      if (var4 != Long.MIN_VALUE && var6 >= 0) {
         long var7 = Util.getMillis();
         int var9 = (int)Math.max(0L, System.currentTimeMillis() - var0.getCreationTime() - (var7 - var4));
         synchronized (pending) {
            pending.put((long)var6 << 8 | var1, -(var9 + 2));
            hidden.add((long)var6 << 8 | var1);
            waitingIn(ChunkPos.pack(var2, var3)).put((long)var6 << 8 | var1, var0);
         }
      }
   }

   private static Long2ObjectOpenHashMap<RenderRegion> waitingIn(long var0) {
      if (leftSections.size() > 4096) {
         leftSections.keySet().removeIf(var0x -> SGVulkanite.leftAt(var0x) == Long.MIN_VALUE && SGVulkanite.shownAt(var0x) == Long.MIN_VALUE);
      }

      return (Long2ObjectOpenHashMap<RenderRegion>)leftSections.computeIfAbsent(var0, var0x -> new Long2ObjectOpenHashMap());
   }

   public static void returned(int var0, int var1, long var2) {
      if (RETURN_ALL) {
         long var4 = SGVulkanite.shownAt(ChunkPos.pack(var0, var1));
         if (var4 != Long.MIN_VALUE) {
            release(var0, var1, var4, var2);
         }
      }
   }

   private static void release(int var0, int var1, long var2, long var4) {
      long var6 = Util.getMillis();
      synchronized (pending) {
         Long2ObjectOpenHashMap var9 = (Long2ObjectOpenHashMap)leftSections.remove(ChunkPos.pack(var0, var1));
         if (var9 != null) {
            ObjectIterator var10 = var9.long2ObjectEntrySet().iterator();

            while (var10.hasNext()) {
               Entry var11 = (Entry)var10.next();
               long var12 = var11.getLongKey();
               if (var12 != var4 && ((RenderRegion)var11.getValue()).getId() == (int)(var12 >>> 8)) {
                  if (!PURGE && deleted.contains(var11.getValue())) {
                     misdirected++;
                  }

                  hidden.remove(var12);
                  pending.put(var12, (int)Math.max(0L, System.currentTimeMillis() - ((RenderRegion)var11.getValue()).getCreationTime() - (var6 - var2)));
               }
            }
         }
      }
   }

   public static void regionGone(RenderRegion var0) {
      int var1 = var0.getId();
      if (var1 >= 0) {
         synchronized (pending) {
            if (!PURGE) {
               deleted.add(var0);
            } else {
               LongIterator var3 = pending.keySet().iterator();

               while (var3.hasNext()) {
                  if ((int)(var3.nextLong() >>> 8) == var1) {
                     var3.remove();
                     droppedForGone[0]++;
                  }
               }

               var3 = hidden.iterator();

               while (var3.hasNext()) {
                  if ((int)(var3.nextLong() >>> 8) == var1) {
                     var3.remove();
                     droppedForGone[1]++;
                  }
               }

               ObjectIterator var9 = leftSections.values().iterator();

               while (var9.hasNext()) {
                  Long2ObjectOpenHashMap var4 = (Long2ObjectOpenHashMap)var9.next();
                  ObjectIterator var5 = var4.values().iterator();

                  while (var5.hasNext()) {
                     if (var5.next() == var0) {
                        var5.remove();
                        droppedForGone[2]++;
                     }
                  }

                  if (var4.isEmpty()) {
                     var9.remove();
                  }
               }

               regionsGone++;
            }
         }
      }
   }

   public static void flush(UniformBufferManager var0) {
      if (!SGVulkanite.otherLevel()) {
         synchronized (pending) {
            if (!pending.isEmpty()) {
               ObjectIterator var2 = pending.long2IntEntrySet().iterator();

               while (var2.hasNext()) {
                  it.unimi.dsi.fastutil.longs.Long2IntMap.Entry var3 = (it.unimi.dsi.fastutil.longs.Long2IntMap.Entry)var2.next();
                  var0.writeMeshTimes((int)(var3.getLongKey() >>> 8), (int)(var3.getLongKey() & 255L), var3.getIntValue());
               }

               pending.clear();
            }
         }
      }
   }
}
