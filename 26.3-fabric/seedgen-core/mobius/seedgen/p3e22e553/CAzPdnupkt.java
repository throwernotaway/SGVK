package mobius.seedgen.p3e22e553;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import mobius.seedgen.core.HeapPressure;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;

public final class CAzPdnupkt {
   public static volatile boolean enabled = !"false".equals(System.getProperty("seedgen.servergrounds"));
   private static final boolean fTCbOhVTol = "false".equals(System.getProperty("seedgen.servergrounds"));
   private static final int fUGUAqVgyZ = Integer.getInteger("seedgen.servergroundskept", 2048);
   private static final Map<Object, Long2ObjectLinkedOpenHashMap<LevelChunkSection[]>> fapdrbpDav = Collections.synchronizedMap(new WeakHashMap<>());
   public static final AtomicLong COPIED = new AtomicLong();
   public static final AtomicLong TAKEN = new AtomicLong();
   public static final AtomicLong DROPPED = new AtomicLong();

   public static boolean on() {
      return enabled && !fTCbOhVTol;
   }

   static void register(Object var0) {
      if (var0 != null) {
         fapdrbpDav.computeIfAbsent(var0, var0x -> new Long2ObjectLinkedOpenHashMap());
      }
   }

   public static boolean wanted(Object var0) {
      return on() && fapdrbpDav.containsKey(var0);
   }

   public static void made(Object var0, ChunkAccess var1) {
      Long2ObjectLinkedOpenHashMap var2 = fapdrbpDav.get(var0);
      if (var2 != null && on()) {
         LevelChunkSection[] var3 = var1.getSections();
         LevelChunkSection[] var4 = new LevelChunkSection[var3.length];

         for (int var5 = 0; var5 < var3.length; var5++) {
            var4[var5] = var3[var5].copy();
         }

         ChunkPos var10 = var1.getPos();
         int var6 = HeapPressure.tight() ? fUGUAqVgyZ / 4 : fUGUAqVgyZ;
         synchronized (var2) {
            var2.putAndMoveToLast((long)var10.x() << 32 | var10.z() & 4294967295L, var4);

            while (var2.size() > var6) {
               var2.removeFirst();
               DROPPED.incrementAndGet();
            }
         }

         COPIED.incrementAndGet();
      }
   }

   static LevelChunkSection[] take(Object var0, int var1, int var2) {
      if (!on()) {
         return null;
      }

      Long2ObjectLinkedOpenHashMap var3 = fapdrbpDav.get(var0);
      if (var3 == null) {
         return null;
      }

      LevelChunkSection[] var4;
      synchronized (var3) {
         var4 = (LevelChunkSection[])var3.remove((long)var1 << 32 | var2 & 4294967295L);
      }

      if (var4 != null) {
         TAKEN.incrementAndGet();
      }

      return var4;
   }

   private CAzPdnupkt() {
   }
}
