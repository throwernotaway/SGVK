package mobius.sgvulkanite.p3812cd76;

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
import mobius.sgvulkanite.p22eee3a4.CtsZTmlPsa;
import mobius.sgvulkanite.pe5bbb577.Cikeqxiaas;
import mobius.sgvulkanite.pe5bbb577.CqDxvKXvBA;
import mobius.sgvulkanite.pe5bbb577.CwXxShgCBY;
import mobius.sgvulkanite.platform.Net;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public final class CCkakLNotC implements CgTRNVKFMm {
   private static final int fqjzbCjotb = 384;
   private static final long fopFuZSPKl = 30000L;
   private static final int frSHpzycAu = 4096;
   private static final long fTIfRMqajq = 120000L;
   private static final long fnzFNcudtY = 3000L;
   private static final long fZUumViXVX = 15000L;
   private static final long ffrDAwBZIB = 60000L;
   private static volatile @Nullable CCkakLNotC current;
   private volatile boolean fZagNsfINb;
   private final ClientLevel fpSkVtyJjp;
   private final int minY;
   private final AtomicLong fhBuqRWJCw = new AtomicLong();
   private final AtomicLong fLpSlVdkRX = new AtomicLong();
   private final AtomicLong fDoOTtthVP = new AtomicLong();
   private final AtomicLong faFcklVcFu = new AtomicLong();
   private final ConcurrentHashMap<Long, CCkakLNotC.NSmzvPyuRg> fKyLOXsgYw = new ConcurrentHashMap<>();
   private final ConcurrentLinkedDeque<long[]> fZOTnZCxsM = new ConcurrentLinkedDeque<>();
   private final AtomicLong fcvkYxEYdo = new AtomicLong();
   private final ConcurrentHashMap<Long, Long> fjWCDMRHLP = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<Long, Double> fEJqIdErEO = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<Long, Long> fwSpJyxAiK = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<Long, long[]> fRavMJGKrl = new ConcurrentHashMap<>();
   private final Set<Long> fEAHWumpTT = ConcurrentHashMap.newKeySet();
   private static final double fDxZWIGxFS = 3.0;
   private final ThreadLocal<Boolean> ftgDFzllgN = ThreadLocal.withInitial(() -> true);
   private final AtomicLong tiles = new AtomicLong();
   private final AtomicLong fopwXtNKHx = new AtomicLong();
   private final AtomicLong none = new AtomicLong();
   private final long fieHXbwLxA = System.currentTimeMillis();
   private final ConcurrentHashMap<String, Holder<Biome>> fMYDftTcHu = new ConcurrentHashMap<>();
   private static final ThreadLocal<Inflater> fgjwVwIjWv = ThreadLocal.withInitial(Inflater::new);

   public CCkakLNotC(ClientLevel var1) {
      this.fpSkVtyJjp = var1;
      this.minY = var1.m_141937_();
      current = this;
   }

   public static void receive(LodStream.TileData var0) {
      CCkakLNotC var1 = current;
      if (var1 != null) {
         Long var2 = var1.fjWCDMRHLP.remove(var0.key());
         if (var1.fKyLOXsgYw.size() >= 4096) {
            Iterator var3 = var1.fKyLOXsgYw.keySet().iterator();

            for (int var4 = 0; var4 < 1024 && var3.hasNext(); var4++) {
               var3.next();
               var3.remove();
            }
         }

         long var5 = System.currentTimeMillis();
         if (var2 != null) {
            var1.fhBuqRWJCw.addAndGet(var5 - var2);
         }

         var1.fEAHWumpTT.remove(var0.key());
         var1.fKyLOXsgYw.put(var0.key(), new CCkakLNotC.NSmzvPyuRg(var0, var2 == null ? 0L : var2, var5));
         var1.tiles.incrementAndGet();
         var1.fopwXtNKHx.addAndGet(var0.data().length);
         if (var0.none()) {
            var1.none.incrementAndGet();
         }
      }
   }

   public static void laidOut(LodStream.Laid var0) {
      CCkakLNotC var1 = current;
      if (var1 != null) {
         long var2 = System.currentTimeMillis();
         var1.fcvkYxEYdo.incrementAndGet();
         var1.fZOTnZCxsM.addLast(new long[]{var2, var0.minX(), var0.minZ(), var0.maxX(), var0.maxZ()});

         for (long[] var4 = var1.fZOTnZCxsM.peekFirst(); var4 != null && var2 - var4[0] > 60000L; var4 = var1.fZOTnZCxsM.peekFirst()) {
            var1.fZOTnZCxsM.pollFirst();
         }

         for (long var5 : var1.fwSpJyxAiK.keySet()) {
            if (mqoWBDLAWh(var5, var0.minX(), var0.minZ(), var0.maxX(), var0.maxZ())) {
               var1.fRavMJGKrl.compute(var5, (var2x, var3) -> var3 == null ? new long[]{var2, var2} : new long[]{var2, var3[1]});
            }
         }
      }
   }

   private static boolean mqoWBDLAWh(long var0, long var2, long var4, long var6, long var8) {
      int var10 = CqDxvKXvBA.mOJNjArjJy(var0);
      int var11 = CqDxvKXvBA.myXvDAMGur(var0);
      int var12 = CqDxvKXvBA.mTGmsjlVvp(CqDxvKXvBA.maJATEUhNT(var0));
      return var2 < var10 + var12 && var6 >= var10 && var4 < var11 + var12 && var8 >= var11;
   }

   private boolean mNtidcBYoV(long var1, long var3) {
      for (long[] var6 : this.fZOTnZCxsM) {
         if (var6[0] >= var3 && mqoWBDLAWh(var1, var6[1], var6[2], var6[3], var6[4])) {
            return true;
         }
      }

      return false;
   }

   public static void notDrawn(LodStream.NotDrawn var0) {
      CCkakLNotC var1 = current;
      if (var1 != null && var1.fpSkVtyJjp.m_46472_().m_135782_().toString().equals(var0.dimension())) {
         var1.fZagNsfINb = true;
         var1.fEJqIdErEO.clear();
         var1.fjWCDMRHLP.clear();
      }
   }

   @Override
   public String name() {
      return "Server";
   }

   @Override
   public boolean ready(CwXxShgCBY var1) {
      return this.fZagNsfINb || this.fKyLOXsgYw.containsKey(var1.miIQJDHcdj());
   }

   @Override
   public boolean askData(int var1, int var2, int var3, double var4) {
      long var6 = CqDxvKXvBA.mTvccGlUTp(Integer.numberOfTrailingZeros(var3), var1, var2);
      if (!this.fZagNsfINb && !this.fKyLOXsgYw.containsKey(var6)) {
         Long var8 = this.fjWCDMRHLP.get(var6);
         if (var8 == null || System.currentTimeMillis() - var8 > 30000L) {
            this.fEJqIdErEO.merge(var6, this.fEAHWumpTT.contains(var6) ? var4 + 3.0 : var4, Math::min);
         }

         return false;
      } else {
         return true;
      }
   }

   @Override
   public void pump() {
      if (!this.fEJqIdErEO.isEmpty() && Net.canSendToServer(LodStream.TileAsk.TYPE)) {
         long var1 = System.currentTimeMillis();
         this.fjWCDMRHLP.values().removeIf(var2 -> var1 - var2 > 30000L);
         int var3 = 384 - this.fjWCDMRHLP.size();
         if (var3 > 0) {
            ArrayList var4 = new ArrayList<>(this.fEJqIdErEO.entrySet());
            this.fEJqIdErEO.clear();
            var4.sort(Entry.comparingByValue());
            int var5 = Math.min(var3, var4.size());
            long[] var6 = new long[var5];

            for (int var7 = 0; var7 < var5; var7++) {
               var6[var5 - 1 - var7] = (Long)((Entry)var4.get(var7)).getKey();
               this.fjWCDMRHLP.put(var6[var5 - 1 - var7], var1);
            }

            for (short var8 = 0; var8 < var5; var8 += 128) {
               Net.sendToServer(new LodStream.TileAsk(Arrays.copyOfRange(var6, var8, Math.min(var5, var8 + 128))));
            }
         }
      }
   }

   @Override
   public boolean generate(CwXxShgCBY var1, CtsZTmlPsa var2, Cikeqxiaas var3) {
      if (this.fZagNsfINb) {
         this.ftgDFzllgN.set(true);
         return true;
      }

      CCkakLNotC.NSmzvPyuRg var4 = this.fKyLOXsgYw.remove(var1.miIQJDHcdj());
      LodStream.TileData var5 = var4 == null ? null : var4.data;
      long var6 = System.nanoTime();
      if (var4 != null) {
         this.fLpSlVdkRX.addAndGet(System.currentTimeMillis() - var4.came);
      }

      if (var5 == null) {
         this.ftgDFzllgN.set(false);
         return false;
      }

      this.ftgDFzllgN.set(var5.complete());
      if (!var5.complete()) {
         long var8 = System.currentTimeMillis();
         this.fwSpJyxAiK.put(var1.miIQJDHcdj(), var8);
         if (this.mNtidcBYoV(var1.miIQJDHcdj(), var4.asked)) {
            this.fRavMJGKrl.put(var1.miIQJDHcdj(), new long[]{var8, var8});
         }
      }

      if (var5.none()) {
         return true;
      }

      try (DataInputStream var29 = new DataInputStream(
            new BufferedInputStream(new InflaterInputStream(new ByteArrayInputStream(var5.data()), mvekskuwlB(), 8192), 65536)
         )) {
         int[] var9 = new int[mrXdlfdUtI(var29)];

         for (int var10 = 0; var10 < var9.length; var10++) {
            BlockState var11 = (BlockState)Block.f_49791_.m_7942_(mrXdlfdUtI(var29));
            var9[var10] = var11 == null ? 0 : var2.idFor(var11);
         }

         int[] var30 = new int[mrXdlfdUtI(var29)];

         for (int var31 = 0; var31 < var30.length; var31++) {
            Holder var12 = this.biome(var29.readUTF());
            var30[var31] = var12 == null ? 0 : var3.mxDiFndUXe(var12);
         }

         boolean var32 = this.fpSkVtyJjp.m_6042_().f_223549_();
         int[] var33 = new int[64];

         for (int var13 = 0; var13 < 1024; var13++) {
            int var14 = mrXdlfdUtI(var29);
            boolean var15 = var1.mVtdYfdCBB(var13);
            if (var33.length < var14 * 5) {
               var33 = new int[var14 * 5];
            }

            for (int var16 = 0; var16 < var14; var16++) {
               var33[var16 * 5] = mrXdlfdUtI(var29);
               var33[var16 * 5 + 1] = mrXdlfdUtI(var29);
               int var17 = mrXdlfdUtI(var29);
               var33[var16 * 5 + 2] = var17 < var9.length ? var9[var17] : 0;
               var33[var16 * 5 + 3] = mrXdlfdUtI(var29);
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
                  var1.mUCswTbKRc(var13, this.minY + var18, this.minY + var18 + var19, var20, var23, var2.containsWater(var20) ? var1.mQqbnJuyTo(var22) : var22);
               } else if (var22 != 15) {
                  boolean var24 = var38 > 0 && var33[(var38 - 1) * 5] + var33[(var38 - 1) * 5 + 1] == var18 && var33[(var38 - 1) * 5 + 2] != 0;
                  boolean var25 = var38 < var36;
                  var1.moQxUizJww(var13, this.minY + var18, this.minY + var18 + var19, var23, var22, var24, var25, var32);
               }
            }
         }

         if (var29.read() == 1) {
            for (int var34 = 0; var34 < var1.frgJDEzcSn.length; var34++) {
               int var35 = mrXdlfdUtI(var29);
               var1.frgJDEzcSn[var34] = var35 >>> 1 ^ -(var35 & 1);
            }

            var1.ffkGyRpAKO = true;
         }

         this.fDoOTtthVP.addAndGet(System.nanoTime() - var6);
         this.faFcklVcFu.incrementAndGet();
      } catch (IOException | RuntimeException var28) {
         Multiplayer.LOGGER.warn("SGVK D0145 {}", CqDxvKXvBA.mDoIgfFHVn(var1.miIQJDHcdj()), var28);
         this.ftgDFzllgN.set(false);
         return false;
      }

      return var5.complete();
   }

   private static Inflater mvekskuwlB() {
      Inflater var0 = fgjwVwIjWv.get();
      var0.reset();
      return var0;
   }

   private @Nullable Holder<Biome> biome(String var1) {
      Holder var2 = this.fMYDftTcHu.get(var1);
      if (var2 == null) {
         ResourceLocation var3 = ResourceLocation.m_135820_(var1);
         var2 = var3 == null
            ? null
            : (Holder)this.fpSkVtyJjp.m_9598_().m_175515_(Registries.f_256952_).m_203636_(ResourceKey.m_135785_(Registries.f_256952_, var3)).orElse(null);
         if (var2 != null) {
            this.fMYDftTcHu.put(var1, var2);
         }
      }

      return var2;
   }

   private static int mrXdlfdUtI(DataInputStream var0) throws IOException {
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
      return this.ftgDFzllgN.get();
   }

   @Override
   public void remakes(LongConsumer var1) {
      if (!this.fwSpJyxAiK.isEmpty()) {
         long var2 = System.currentTimeMillis();
         this.fwSpJyxAiK.entrySet().removeIf(var4 -> {
            long[] var5 = this.fRavMJGKrl.get(var4.getKey());
            if ((var5 == null || var2 - var5[0] <= 3000L && var2 - var5[1] <= 15000L) && var2 - var4.getValue() <= 120000L) {
               return false;
            }

            this.fRavMJGKrl.remove(var4.getKey());
            if (this.fEAHWumpTT.size() < 65536) {
               this.fEAHWumpTT.add(var4.getKey());
            }

            var1.accept(var4.getKey());
            return true;
         });
         this.fRavMJGKrl.keySet().removeIf(var1x -> !this.fwSpJyxAiK.containsKey(var1x));
      }
   }

   @Override
   public int queueDepth(int var1) {
      return var1 * 6;
   }

   @Override
   public @Nullable String gpuStatus() {
      double var1 = Math.max(1.0, (System.currentTimeMillis() - this.fieHXbwLxA) / 1000.0);
      long var3 = Math.max(1L, this.tiles.get());
      long var5 = Math.max(1L, this.faFcklVcFu.get());
      return String.format(
         Locale.ROOT,
         "Server tiles: %,d came (%,d kb, %.0f kb/s, %.0f ms after asking, %.0f ms till a worker took it, %.2f ms decoding), %,d asked, %,d waiting to ask, %,d not available, %,d w/o structures yet, %,d structures laid out",
         this.tiles.get(),
         this.fopwXtNKHx.get() / 1024L,
         this.fopwXtNKHx.get() / 1024.0 / var1,
         (double)this.fhBuqRWJCw.get() / var3,
         (double)this.fLpSlVdkRX.get() / var5,
         this.fDoOTtthVP.get() / 1000000.0 / var5,
         this.fjWCDMRHLP.size(),
         this.fEJqIdErEO.size(),
         this.none.get(),
         this.fwSpJyxAiK.size(),
         this.fcvkYxEYdo.get()
      );
   }

   @Override
   public void close() {
      if (current == this) {
         current = null;
      }
   }

   private record NSmzvPyuRg(LodStream.TileData data, long asked, long came) {
   }
}
