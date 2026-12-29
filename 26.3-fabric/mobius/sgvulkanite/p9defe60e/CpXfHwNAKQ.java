package mobius.sgvulkanite.p9defe60e;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.LongConsumer;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import mobius.sgvulkanite.net.LodStream;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p9b923859.CmsamUmyQE;
import mobius.sgvulkanite.p9b923859.CuwVFBfMMU;
import mobius.sgvulkanite.p9b923859.CvxQqsAFwj;
import mobius.sgvulkanite.pc9507663.CNFwdzIlkO;
import mobius.sgvulkanite.platform.Net;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public final class CpXfHwNAKQ implements ChVQZCTouP {
   private static final int fVrRxanKCE = 384;
   private static final long fNjEQBdpTh = 30000L;
   private static final int fBNhnkOsMT = 4096;
   private static final long fGgenTvQyF = 120000L;
   private static final long fbdafhZSbc = 3000L;
   private static final long fEUWHjjbiu = 15000L;
   private static final long fkbOhHgXTX = 60000L;
   private static volatile @Nullable CpXfHwNAKQ current;
   private volatile boolean fbCybxXHhA;
   private final ClientLevel fbDKHzmmBc;
   private final int minY;
   private final AtomicLong fzTwQYDpit = new AtomicLong();
   private final AtomicLong folHOlNpkm = new AtomicLong();
   private final AtomicLong fDqMPMsXKe = new AtomicLong();
   private final AtomicLong ftmyBMVNoT = new AtomicLong();
   private final ConcurrentHashMap<Long, CpXfHwNAKQ.NVnkfbgOYo> fVKcBZdyYb = new ConcurrentHashMap<>();
   private final ConcurrentLinkedDeque<long[]> fTEgXhaQlA = new ConcurrentLinkedDeque<>();
   private final AtomicLong fEwmSGQJJx = new AtomicLong();
   private final ConcurrentHashMap<Long, Long> fuYhVKnDjK = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<Long, Double> fZhYOYqIgl = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<Long, Long> fKYtbBtpVs = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<Long, long[]> fiBjWNAqhl = new ConcurrentHashMap<>();
   private final Set<Long> fnzaqOZjto = ConcurrentHashMap.newKeySet();
   private static final double fPvoMOZIWw = 3.0;
   private final ThreadLocal<Boolean> ffPOOeIzui = ThreadLocal.withInitial(() -> true);
   private final AtomicLong tiles = new AtomicLong();
   private final AtomicLong fZORrtJrvm = new AtomicLong();
   private final AtomicLong none = new AtomicLong();
   private final long fKyXDHvitC = System.currentTimeMillis();
   private final ConcurrentHashMap<String, Holder<Biome>> fRfFulSwCd = new ConcurrentHashMap<>();
   private static final ThreadLocal<Inflater> fVRiQZhdVF = ThreadLocal.withInitial(Inflater::new);

   public CpXfHwNAKQ(ClientLevel var1) {
      this.fbDKHzmmBc = var1;
      this.minY = var1.getMinY();
      current = this;
   }

   public static void receive(LodStream.TileData var0) {
      CpXfHwNAKQ var1 = current;
      if (var1 != null) {
         Long var2 = var1.fuYhVKnDjK.remove(var0.key());
         if (var1.fVKcBZdyYb.size() >= 4096) {
            Iterator var3 = var1.fVKcBZdyYb.keySet().iterator();

            for (int var4 = 0; var4 < 1024 && var3.hasNext(); var4++) {
               var3.next();
               var3.remove();
            }
         }

         long var5 = System.currentTimeMillis();
         if (var2 != null) {
            var1.fzTwQYDpit.addAndGet(var5 - var2);
         }

         var1.fnzaqOZjto.remove(var0.key());
         var1.fVKcBZdyYb.put(var0.key(), new CpXfHwNAKQ.NVnkfbgOYo(var0, var2 == null ? 0L : var2, var5));
         var1.tiles.incrementAndGet();
         var1.fZORrtJrvm.addAndGet(var0.data().length);
         if (var0.none()) {
            var1.none.incrementAndGet();
         }
      }
   }

   public static void laidOut(LodStream.Laid var0) {
      CpXfHwNAKQ var1 = current;
      if (var1 != null) {
         long var2 = System.currentTimeMillis();
         var1.fEwmSGQJJx.incrementAndGet();
         var1.fTEgXhaQlA.addLast(new long[]{var2, var0.minX(), var0.minZ(), var0.maxX(), var0.maxZ()});

         for (long[] var4 = var1.fTEgXhaQlA.peekFirst(); var4 != null && var2 - var4[0] > 60000L; var4 = var1.fTEgXhaQlA.peekFirst()) {
            var1.fTEgXhaQlA.pollFirst();
         }

         for (long var5 : var1.fKYtbBtpVs.keySet()) {
            if (mvoUgJPKOr(var5, var0.minX(), var0.minZ(), var0.maxX(), var0.maxZ())) {
               var1.fiBjWNAqhl.compute(var5, (var2x, var3) -> var3 == null ? new long[]{var2, var2} : new long[]{var2, var3[1]});
            }
         }
      }
   }

   private static boolean mvoUgJPKOr(long var0, long var2, long var4, long var6, long var8) {
      int var10 = CuwVFBfMMU.mawNzrERSG(var0);
      int var11 = CuwVFBfMMU.mOVzPgZQHi(var0);
      int var12 = CuwVFBfMMU.widthBlocks(CuwVFBfMMU.miQpAOWzgo(var0));
      return var2 < var10 + var12 && var6 >= var10 && var4 < var11 + var12 && var8 >= var11;
   }

   private boolean mhtWYWZqWE(long var1, long var3) {
      for (long[] var6 : this.fTEgXhaQlA) {
         if (var6[0] >= var3 && mvoUgJPKOr(var1, var6[1], var6[2], var6[3], var6[4])) {
            return true;
         }
      }

      return false;
   }

   public static void notDrawn(LodStream.NotDrawn var0) {
      CpXfHwNAKQ var1 = current;
      if (var1 != null && var1.fbDKHzmmBc.dimension().identifier().toString().equals(var0.dimension())) {
         var1.fbCybxXHhA = true;
         var1.fZhYOYqIgl.clear();
         var1.fuYhVKnDjK.clear();
      }
   }

   @Override
   public String name() {
      return "Server";
   }

   @Override
   public boolean ready(CmsamUmyQE var1) {
      return this.fbCybxXHhA || this.fVKcBZdyYb.containsKey(var1.mOfLUEpLeF());
   }

   @Override
   public boolean askData(int var1, int var2, int var3, double var4) {
      long var6 = CuwVFBfMMU.mREJRjUjvl(Integer.numberOfTrailingZeros(var3), var1, var2);
      if (!this.fbCybxXHhA && !this.fVKcBZdyYb.containsKey(var6)) {
         Long var8 = this.fuYhVKnDjK.get(var6);
         if (var8 == null || System.currentTimeMillis() - var8 > 30000L) {
            this.fZhYOYqIgl.merge(var6, this.fnzaqOZjto.contains(var6) ? var4 + 3.0 : var4, Math::min);
         }

         return false;
      } else {
         return true;
      }
   }

   @Override
   public void pump() {
      if (!this.fZhYOYqIgl.isEmpty() && Net.canSendToServer(LodStream.TileAsk.TYPE)) {
         long var1 = System.currentTimeMillis();
         this.fuYhVKnDjK.values().removeIf(var2 -> var1 - var2 > 30000L);
         int var3 = 384 - this.fuYhVKnDjK.size();
         if (var3 > 0) {
            ArrayList var4 = new ArrayList<>(this.fZhYOYqIgl.entrySet());
            this.fZhYOYqIgl.clear();
            var4.sort(Entry.comparingByValue());
            int var5 = Math.min(var3, var4.size());
            long[] var6 = new long[var5];

            for (int var7 = 0; var7 < var5; var7++) {
               var6[var5 - 1 - var7] = (Long)((Entry)var4.get(var7)).getKey();
               this.fuYhVKnDjK.put(var6[var5 - 1 - var7], var1);
            }

            for (short var8 = 0; var8 < var5; var8 += 128) {
               Net.sendToServer(new LodStream.TileAsk(Arrays.copyOfRange(var6, var8, Math.min(var5, var8 + 128))));
            }
         }
      }
   }

   @Override
   public boolean generate(CmsamUmyQE var1, CNFwdzIlkO var2, CvxQqsAFwj var3) {
      if (this.fbCybxXHhA) {
         this.ffPOOeIzui.set(true);
         return true;
      }

      CpXfHwNAKQ.NVnkfbgOYo var4 = this.fVKcBZdyYb.remove(var1.mOfLUEpLeF());
      LodStream.TileData var5 = var4 == null ? null : var4.data;
      long var6 = System.nanoTime();
      if (var4 != null) {
         this.folHOlNpkm.addAndGet(System.currentTimeMillis() - var4.came);
      }

      if (var5 == null) {
         this.ffPOOeIzui.set(false);
         return false;
      }

      this.ffPOOeIzui.set(var5.complete());
      if (!var5.complete()) {
         long var8 = System.currentTimeMillis();
         this.fKYtbBtpVs.put(var1.mOfLUEpLeF(), var8);
         if (this.mhtWYWZqWE(var1.mOfLUEpLeF(), var4.asked)) {
            this.fiBjWNAqhl.put(var1.mOfLUEpLeF(), new long[]{var8, var8});
         }
      }

      if (var5.none()) {
         return true;
      }

      try (DataInputStream var29 = new DataInputStream(
            new BufferedInputStream(new InflaterInputStream(new ByteArrayInputStream(var5.data()), mXSlAhsAnw(), 8192), 65536)
         )) {
         int[] var9 = new int[mbTlknAqeg(var29)];

         for (int var10 = 0; var10 < var9.length; var10++) {
            BlockState var11 = (BlockState)Block.BLOCK_STATE_REGISTRY.byId(mbTlknAqeg(var29));
            var9[var10] = var11 == null ? 0 : var2.idFor(var11);
         }

         int[] var30 = new int[mbTlknAqeg(var29)];

         for (int var31 = 0; var31 < var30.length; var31++) {
            Holder var12 = this.biome(var29.readUTF());
            var30[var31] = var12 == null ? 0 : var3.mlqIFTRVjG(var12);
         }

         boolean var32 = this.fbDKHzmmBc.dimensionType().hasSkyLight();
         int[] var33 = new int[64];

         for (int var13 = 0; var13 < 1024; var13++) {
            int var14 = mbTlknAqeg(var29);
            boolean var15 = var1.mRTSrzhtWT(var13);
            if (var33.length < var14 * 5) {
               var33 = new int[var14 * 5];
            }

            for (int var16 = 0; var16 < var14; var16++) {
               var33[var16 * 5] = mbTlknAqeg(var29);
               var33[var16 * 5 + 1] = mbTlknAqeg(var29);
               int var17 = mbTlknAqeg(var29);
               var33[var16 * 5 + 2] = var17 < var9.length ? var9[var17] : 0;
               var33[var16 * 5 + 3] = mbTlknAqeg(var29);
               var33[var16 * 5 + 4] = var29.readUnsignedByte();
            }

            int var36 = -1;

            for (int var37 = var14 - 1; var37 >= 0 && var36 < 0; var37--) {
               if (var33[var37 * 5 + 2] != 0) {
                  var36 = var37;
               }
            }

            for (int var38 = 0; !var15 && var38 < var14; var38++) {
               int var18 = var33[var38 * 5];
               int var19 = var33[var38 * 5 + 1];
               int var20 = var33[var38 * 5 + 2];
               int var21 = var33[var38 * 5 + 3];
               int var22 = var33[var38 * 5 + 4];
               int var23 = var21 < var30.length ? var30[var21] : 0;
               if (var20 != 0) {
                  var1.mOWLyGFBsx(var13, this.minY + var18, this.minY + var18 + var19, var20, var23, var2.containsWater(var20) ? var1.mrFOJlAiPs(var22) : var22);
               } else if (var22 != 15) {
                  boolean var24 = var38 > 0 && var33[(var38 - 1) * 5] + var33[(var38 - 1) * 5 + 1] == var18 && var33[(var38 - 1) * 5 + 2] != 0;
                  boolean var25 = var38 < var36;
                  var1.mevJSdEijo(var13, this.minY + var18, this.minY + var18 + var19, var23, var22, var24, var25, var32);
               }
            }
         }

         if (var29.read() == 1) {
            for (int var34 = 0; var34 < var1.ftuCnUPsSG.length; var34++) {
               int var35 = mbTlknAqeg(var29);
               var1.ftuCnUPsSG[var34] = var35 >>> 1 ^ -(var35 & 1);
            }

            var1.fZGPjQUMPG = true;
         }

         this.fDqMPMsXKe.addAndGet(System.nanoTime() - var6);
         this.ftmyBMVNoT.incrementAndGet();
      } catch (IOException | RuntimeException var28) {
         Multiplayer.LOGGER.warn("SGVK D0162 {}", CuwVFBfMMU.mHaqqLmRgt(var1.mOfLUEpLeF()), var28);
         this.ffPOOeIzui.set(false);
         return false;
      }

      return var5.complete();
   }

   private static Inflater mXSlAhsAnw() {
      Inflater var0 = fVRiQZhdVF.get();
      var0.reset();
      return var0;
   }

   private @Nullable Holder<Biome> biome(String var1) {
      Holder var2 = this.fRfFulSwCd.get(var1);
      if (var2 == null) {
         Identifier var3 = Identifier.tryParse(var1);
         var2 = var3 == null ? null : (Holder)this.fbDKHzmmBc.registryAccess().lookupOrThrow(Registries.BIOME).get(var3).orElse(null);
         if (var2 != null) {
            this.fRfFulSwCd.put(var1, var2);
         }
      }

      return var2;
   }

   private static int mbTlknAqeg(DataInputStream var0) throws IOException {
      int var1 = 0;
      byte var2 = 0;

      while (true) {
         int var3 = var0.readUnsignedByte();
         var1 |= (var3 & 127) << var2;
         if ((var3 & 128) == 0) {
            return var1;
         }

         var2 += 7;
      }
   }

   @Override
   public boolean lastComplete() {
      return this.ffPOOeIzui.get();
   }

   @Override
   public void remakes(LongConsumer var1) {
      if (!this.fKYtbBtpVs.isEmpty()) {
         long var2 = System.currentTimeMillis();
         this.fKYtbBtpVs.entrySet().removeIf(var4 -> {
            long[] var5 = this.fiBjWNAqhl.get(var4.getKey());
            if ((var5 == null || var2 - var5[0] <= 3000L && var2 - var5[1] <= 15000L) && var2 - var4.getValue() <= 120000L) {
               return false;
            }

            this.fiBjWNAqhl.remove(var4.getKey());
            if (this.fnzaqOZjto.size() < 65536) {
               this.fnzaqOZjto.add(var4.getKey());
            }

            var1.accept(var4.getKey());
            return true;
         });
         this.fiBjWNAqhl.keySet().removeIf(var1x -> !this.fKYtbBtpVs.containsKey(var1x));
      }
   }

   @Override
   public int queueDepth(int var1) {
      return var1 * 6;
   }

   @Override
   public @Nullable String gpuStatus() {
      double var1 = Math.max(1.0, (System.currentTimeMillis() - this.fKyXDHvitC) / 1000.0);
      long var3 = Math.max(1L, this.tiles.get());
      long var5 = Math.max(1L, this.ftmyBMVNoT.get());
      return String.format(
         Locale.ROOT,
         "Server tiles: %,d came (%,d kb, %.0f kb/s, %.0f ms after asking, %.0f ms till a worker took it, %.2f ms decoding), %,d asked, %,d waiting to ask, %,d not available, %,d w/o structures yet, %,d structures laid out",
         this.tiles.get(),
         this.fZORrtJrvm.get() / 1024L,
         this.fZORrtJrvm.get() / 1024.0 / var1,
         (double)this.fzTwQYDpit.get() / var3,
         (double)this.folHOlNpkm.get() / var5,
         this.fDqMPMsXKe.get() / 1000000.0 / var5,
         this.fuYhVKnDjK.size(),
         this.fZhYOYqIgl.size(),
         this.none.get(),
         this.fKYtbBtpVs.size(),
         this.fEwmSGQJJx.get()
      );
   }

   @Override
   public void close() {
      if (current == this) {
         current = null;
      }
   }

   private record NVnkfbgOYo(LodStream.TileData data, long asked, long came) {
   }
}
