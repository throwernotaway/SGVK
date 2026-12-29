package mobius.sgvulkanite.p9defe60e;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import it.unimi.dsi.fastutil.HashCommon;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.LongSets;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.LongConsumer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p9b923859.CmsamUmyQE;
import mobius.sgvulkanite.p9b923859.CvxQqsAFwj;
import mobius.sgvulkanite.pc9507663.CNFwdzIlkO;
import net.minecraft.commands.arguments.blocks.BlockStateParser;
import net.minecraft.core.BlockPos;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.SectionPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.DataLayer;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.lighting.LevelLightEngine;
import org.jspecify.annotations.Nullable;

public final class CMgnelgVHr implements CuFAnVwciQ.NshvikpFvL {
   private volatile boolean fyioJxZOPC;
   private final ConcurrentHashMap<Long, CMgnelgVHr.NIiovSdwif> chunks = new ConcurrentHashMap<>();
   private final ArrayDeque<Long> fTjqhePAXN = new ArrayDeque<>();
   private final int fwnZKfGHgO;
   private final @Nullable CgdDNJEjLW disk;
   private final @Nullable CNFwdzIlkO models;
   private final @Nullable CvxQqsAFwj biomes;
   private final @Nullable ExecutorService saver;
   private final @Nullable HolderGetter<Biome> biomeLookup;
   private final ConcurrentHashMap<String, Integer> fTydMuTVSR = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<String, Integer> fRZfLHDEJa = new ConcurrentHashMap<>();
   private final Set<Long> unreadable = ConcurrentHashMap.newKeySet();
   private static final ConcurrentHashMap<Path, ExecutorService> fgCNkIAyuD = new ConcurrentHashMap<>();
   private final @Nullable Path folder;
   private volatile boolean fJqqEYUMIS;
   private static final int fCdAcDJUEH = 2;
   private static final int fTXnPhkpfR = 3;
   private final ConcurrentHashMap<Integer, String> fChLPeZXBl = new ConcurrentHashMap<>();
   private static final ThreadLocal<Deflater> fTppJxDjkG = ThreadLocal.withInitial(() -> new Deflater(1));
   private static final boolean fAUpgoEiVg = Boolean.getBoolean("sgvulkanite.capturediff");
   private static final int fTbAgNDCyO = Integer.getInteger("sgvulkanite.capturediffmax", 40);
   private static final AtomicInteger fdfsbuoGQA = new AtomicInteger();
   private static final int faxNnWPWKm = 1024;
   private final AtomicIntegerArray fkcEuCDkxx = new AtomicIntegerArray(1024);
   private static final Object NONE = new Object();
   private final ThreadLocal<CMgnelgVHr.NfeAEUctjZ> feveYmCnmM = ThreadLocal.withInitial(CMgnelgVHr.NfeAEUctjZ::new);
   private final LongSet fTSPDCEnWe = LongSets.synchronize(new LongOpenHashSet());
   private final ConcurrentHashMap<Long, CMgnelgVHr.NXQBmVXXVC> fbLHGShykp = new ConcurrentHashMap<>();
   private static final boolean fvdcklDall = Boolean.getBoolean("sgvulkanite.savetimes");
   private final ConcurrentHashMap<Long, Long> fwRGIttmSa = new ConcurrentHashMap<>();
   private final ConcurrentLinkedQueue<Long> fNyrwmFcNY = new ConcurrentLinkedQueue<>();
   private final ConcurrentLinkedQueue<Long> frtlYhGoGS = new ConcurrentLinkedQueue<>();
   private static final int ftgwFjDTaj = 64;
   private static final boolean ftVeENQUvk = !"false".equals(System.getProperty("sgvulkanite.solidtop"));
   public static final AtomicLong CAPTURE_NANOS = new AtomicLong();
   public static final AtomicLong CAPTURES = new AtomicLong();
   private final AtomicLong fJOoUtUPkv = new AtomicLong();
   private final AtomicLong fDEjTpuaIT = new AtomicLong();
   private final AtomicInteger fNBjJYPXca = new AtomicInteger();
   public static final long NOT_CACHEABLE = Long.MIN_VALUE;
   private final ThreadLocal<LongOpenHashSet> fMnWxHwwrR = ThreadLocal.withInitial(LongOpenHashSet::new);
   private static final boolean OFF = Boolean.getBoolean("sgvulkanite.noreal");
   public static volatile boolean onlyReal = Boolean.getBoolean("sgvulkanite.onlyreal");
   private final ThreadLocal<CMgnelgVHr.NxBzLqGlRp> fiJeyKVgYe = ThreadLocal.withInitial(CMgnelgVHr.NxBzLqGlRp::new);

   public int[] cellGround(int var1, int var2) {
      CMgnelgVHr.NIiovSdwif var3 = this.shown(this.chunks.get(ChunkPos.pack(var1, var2)));
      return var3 == null ? null : var3.cellGround;
   }

   public int top(int var1, int var2) {
      CMgnelgVHr.NIiovSdwif var3 = this.shown(this.chunks.get(ChunkPos.pack(var1, var2)));
      return var3 == null ? Integer.MIN_VALUE : var3.top;
   }

   public int groundMin(int var1, int var2) {
      CMgnelgVHr.NIiovSdwif var3 = this.shown(this.chunks.get(ChunkPos.pack(var1, var2)));
      return var3 == null ? Integer.MIN_VALUE : var3.groundMin;
   }

   public void visitedOnly(boolean var1) {
      this.fyioJxZOPC = var1;
   }

   private CMgnelgVHr.@Nullable NIiovSdwif shown(CMgnelgVHr.@Nullable NIiovSdwif var1) {
      return var1;
   }

   public CMgnelgVHr(int var1) {
      this(var1, null, null, null, null);
   }

   public CMgnelgVHr(int var1, @Nullable Path var2, @Nullable CNFwdzIlkO var3, @Nullable CvxQqsAFwj var4, @Nullable HolderGetter<Biome> var5) {
      this.fwnZKfGHgO = var1;
      this.biomeLookup = var5;
      this.folder = var2 == null ? null : var2.toAbsolutePath().normalize();
      CgdDNJEjLW var6 = null;
      if (var2 != null && var3 != null && var4 != null) {
         ExecutorService var7 = fgCNkIAyuD.remove(this.folder);
         if (var7 != null) {
            try {
               if (!var7.awaitTermination(10L, TimeUnit.SECONDS)) {
                  Multiplayer.LOGGER.warn("Explored chunks of the last session still saving in {}", var2);
               }
            } catch (InterruptedException var10) {
               Thread.currentThread().interrupt();
            }
         }

         try {
            var6 = new CgdDNJEjLW(var2);
            Multiplayer.LOGGER.info("SGVK D0157 {} {}", var2, var6.mdrbMMlKQP());
         } catch (IOException var9) {
            Multiplayer.LOGGER.warn("Explored chunks will not be saved, cannot use {}", var2, var9);
         }
      }

      this.disk = var6;
      this.models = var3;
      this.biomes = var4;
      this.saver = var3 != null && var4 != null ? Executors.newSingleThreadExecutor(var0 -> {
         Thread var1x = new Thread(var0, "SGVulkanite chunk capture");
         var1x.setPriority(2);
         return var1x;
      }) : null;
   }

   public int savedRegions() {
      return this.disk == null ? 0 : this.disk.mdrbMMlKQP();
   }

   public void save() {
      if (this.saver != null && this.disk != null) {
         CgdDNJEjLW var1 = this.disk;
         this.saver.execute(var1::save);
      }
   }

   public void close() {
      this.fJqqEYUMIS = true;
      if (this.saver != null) {
         this.save();
         CgdDNJEjLW var1 = this.disk;
         if (var1 != null) {
            this.saver.execute(var1::mORBBFIpyJ);
         }

         this.saver.shutdown();
         if (this.folder != null && var1 != null) {
            fgCNkIAyuD.put(this.folder, this.saver);
         }
      }
   }

   private String mtJHoRkjIq(int var1) {
      String var2 = this.fChLPeZXBl.get(var1);
      if (var2 == null) {
         BlockState var3 = this.models.stateOf(var1);
         var2 = var3 == null ? "" : BlockStateParser.serialize(var3);
         this.fChLPeZXBl.put(var1, var2);
      }

      return var2;
   }

   private byte[] mtzPLkgqfL(CMgnelgVHr.NIiovSdwif var1) throws IOException {
      Int2IntOpenHashMap var2 = new Int2IntOpenHashMap();
      Int2IntOpenHashMap var3 = new Int2IntOpenHashMap();
      var2.defaultReturnValue(-1);
      var3.defaultReturnValue(-1);
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      int var6 = var1.start[256];
      int[] var7 = new int[var6];
      int[] var8 = new int[var6];

      for (int var9 = 0; var9 < var6; var9++) {
         int var10 = var1.tops[var9] & 65535;
         int var11 = var2.get(var10);
         if (var11 < 0) {
            var11 = var4.size();
            var4.add(this.mtJHoRkjIq(var10));
            var2.put(var10, var11);
         }

         var7[var9] = var11;
         int var12 = var1.biome[var9] & 255;
         int var13 = var3.get(var12);
         if (var13 < 0) {
            Holder var14 = this.biomes.holderOf(var12);
            var13 = var5.size();
            var5.add(var14 == null ? "" : var14.unwrapKey().map(var0 -> var0.identifier().toString()).orElse(""));
            var3.put(var12, var13);
         }

         var8[var9] = var13;
      }

      ByteArrayOutputStream var23 = new ByteArrayOutputStream(4096);
      Deflater var24 = fTppJxDjkG.get();

      try (DataOutputStream var25 = new DataOutputStream(new BufferedOutputStream(new DeflaterOutputStream(var23, var24), 8192))) {
         var25.writeByte(var1.generated ? 3 : 2);
         var25.writeInt(var1.minY);
         var25.writeInt(var1.groundMin);
         var25.writeInt(var1.top);

         for (int var15 : var1.cellGround) {
            var25.writeInt(var15);
         }

         var25.writeShort(var4.size());

         for (String var32 : var4) {
            var25.writeUTF(var32);
         }

         var25.writeShort(var5.size());

         for (String var33 : var5) {
            var25.writeUTF(var33);
         }

         for (int var37 : var1.start) {
            var25.writeInt(var37);
         }

         for (int var30 = 0; var30 < var6; var30++) {
            var25.writeShort(var1.tops[var30] >>> 16);
            var25.writeShort(var7[var30]);
            var25.writeByte(var8[var30]);
            var25.writeByte(var1.light[var30]);
         }
      } finally {
         var24.reset();
      }

      return var23.toByteArray();
   }

   private CMgnelgVHr.@Nullable NIiovSdwif decode(byte[] var1) {
      Inflater var2 = new Inflater();

      try (DataInputStream var3 = new DataInputStream(new BufferedInputStream(new InflaterInputStream(new ByteArrayInputStream(var1), var2), 8192))) {
         int var4 = var3.readUnsignedByte();
         if (var4 != 2 && var4 != 3) {
            return null;
         }

         int var5 = var3.readInt();
         int var6 = var3.readInt();
         int var7 = var3.readInt();
         int[] var8 = new int[16];

         for (int var9 = 0; var9 < 16; var9++) {
            var8[var9] = var3.readInt();
         }

         int[] var29 = new int[var3.readUnsignedShort()];
         DefaultedRegistry var10 = BuiltInRegistries.BLOCK;

         for (int var11 = 0; var11 < var29.length; var11++) {
            String var12 = var3.readUTF();
            var29[var11] = var12.isEmpty() ? 0 : this.fTydMuTVSR.computeIfAbsent(var12, var2x -> {
               try {
                  return this.models.idFor(BlockStateParser.parseForBlock(var10, var2x, false).blockState());
               } catch (CommandSyntaxException var4x) {
                  return 0;
               }
            });
         }

         int[] var30 = new int[var3.readUnsignedShort()];

         for (int var31 = 0; var31 < var30.length; var31++) {
            String var13 = var3.readUTF();
            var30[var31] = !var13.isEmpty() && this.biomeLookup != null ? this.fRZfLHDEJa.computeIfAbsent(var13, var1x -> {
               Identifier var2x = Identifier.tryParse(var1x);
               return var2x == null ? 0 : this.biomeLookup.get(ResourceKey.create(Registries.BIOME, var2x)).map(this.biomes::mlqIFTRVjG).orElse(0);
            }) : 0;
         }

         int[] var32 = new int[257];

         for (int var33 = 0; var33 < 257; var33++) {
            var32[var33] = var3.readInt();
         }

         int var34 = var32[256];
         int[] var14 = new int[var34];
         byte[] var15 = new byte[var34];
         byte[] var16 = new byte[var34];

         for (int var17 = 0; var17 < var34; var17++) {
            int var18 = var3.readUnsignedShort();
            var14[var17] = var18 << 16 | var29[var3.readUnsignedShort()];
            var15[var17] = (byte)var30[var3.readUnsignedByte()];
            var16[var17] = var3.readByte();
         }

         return new CMgnelgVHr.NIiovSdwif(var32, var14, var15, var16, var5, var6, var7, var8, var4 == 3);
      } catch (IOException | RuntimeException var26) {
         return null;
      } finally {
         var2.end();
      }
   }

   private String mqPFrWpdZZ(CMgnelgVHr.NIiovSdwif var1, CMgnelgVHr.NIiovSdwif var2) {
      StringBuilder var3 = new StringBuilder(var1.generated != var2.generated ? "generated " + var1.generated + " -> " + var2.generated + "; " : "");
      int var4 = 0;

      for (int var5 = 0; var5 < 256 && var4 < 3; var5++) {
         int var6 = var1.start[var5];
         int var7 = var1.start[var5 + 1];
         int var8 = var2.start[var5];
         int var9 = var2.start[var5 + 1];
         StringBuilder var10 = new StringBuilder();
         StringBuilder var11 = new StringBuilder();

         for (int var12 = var6; var12 < var7; var12++) {
            var10.append((var1.tops[var12] >>> 16) - 2048)
               .append(':')
               .append(this.models.stateOf(var1.tops[var12] & 65535))
               .append('/')
               .append(var1.light[var12] & 255)
               .append('/')
               .append(var1.biome[var12])
               .append(' ');
         }

         for (int var19 = var8; var19 < var9; var19++) {
            var11.append((var2.tops[var19] >>> 16) - 2048)
               .append(':')
               .append(this.models.stateOf(var2.tops[var19] & 65535))
               .append('/')
               .append(var2.light[var19] & 255)
               .append('/')
               .append(var2.biome[var19])
               .append(' ');
         }

         if (!mbVyvzzUzr(var1, var6, var7).equals(mbVyvzzUzr(var2, var8, var9))) {
            String[] var20 = var10.toString().split(" ");
            String[] var13 = var11.toString().split(" ");
            StringBuilder var14 = new StringBuilder();
            StringBuilder var15 = new StringBuilder();

            for (int var16 = 0; var16 < Math.max(var20.length, var13.length); var16++) {
               String var17 = var16 < var20.length ? var20[var16] : "-";
               String var18 = var16 < var13.length ? var13[var16] : "-";
               if (!var17.equals(var18)) {
                  var14.append(var17).append(' ');
                  var15.append(var18).append(' ');
               }
            }

            var3.append("col ").append(var5).append(" was [").append(var14).append("] now [").append(var15).append("]; ");
            var4++;
         }
      }

      return var3.toString();
   }

   private static String mbVyvzzUzr(CMgnelgVHr.NIiovSdwif var0, int var1, int var2) {
      StringBuilder var3 = new StringBuilder();

      for (int var4 = var1; var4 < var2; var4++) {
         int var5 = (var0.tops[var4] >>> 16) - 2048;
         int var6 = var4 + 1 < var2 ? (var0.tops[var4 + 1] >>> 16) - 2048 : var0.minY;
         if ((var0.tops[var4] & 65535) != 0) {
            for (int var7 = var6; var7 < var5; var7++) {
               var3.append(var7).append(':').append(var0.tops[var4] & 65535).append('/').append(var0.biome[var4]).append(' ');
            }
         }
      }

      return var3.toString();
   }

   private boolean same(CMgnelgVHr.@Nullable NIiovSdwif var1, CMgnelgVHr.NIiovSdwif var2) {
      return var1 != null
         && var1.generated == var2.generated
         && Arrays.equals(var1.start, var2.start)
         && Arrays.equals(var1.tops, var2.tops)
         && Arrays.equals(var1.biome, var2.biome)
         && Arrays.equals(var1.light, var2.light);
   }

   private CMgnelgVHr.@Nullable NIiovSdwif load(long var1) {
      CgdDNJEjLW var3 = this.disk;
      if (var3 == null) {
         return null;
      }

      int var4 = ChunkPos.getX(var1);
      int var5 = ChunkPos.getZ(var1);
      if (!this.unreadable.isEmpty() && this.unreadable.contains(var1)) {
         return null;
      }

      byte[] var6 = var3.read(var4, var5);
      if (var6 == null) {
         return null;
      }

      CMgnelgVHr.NIiovSdwif var7 = this.decode(var6);
      if (var7 == null) {
         var3.mfEjaPUnAl(var4, var5);
         var6 = var3.read(var4, var5);
         var7 = var6 == null ? null : this.decode(var6);
      }

      if (var7 == null) {
         if (this.unreadable.add(var1) && this.unreadable.size() <= 20) {
            Multiplayer.LOGGER.warn("Saved chunk {} {} unreadable or in the old format, skipped", var4, var5);
         }

         return null;
      } else {
         this.mwiRlhcLvj(var1, var7);
         return var7;
      }
   }

   private void mwiRlhcLvj(long var1, CMgnelgVHr.NIiovSdwif var3) {
      synchronized (this.fTjqhePAXN) {
         if (this.chunks.put(var1, var3) == null) {
            this.fTjqhePAXN.addLast(var1);

            while (this.fTjqhePAXN.size() > this.fwnZKfGHgO) {
               long var5 = this.fTjqhePAXN.pollFirst();
               this.chunks.remove(var5);
               this.fkcEuCDkxx.incrementAndGet(mTTTLjBSUQ(var5));
            }
         }

         this.fkcEuCDkxx.incrementAndGet(mTTTLjBSUQ(var1));
      }
   }

   private static int mTTTLjBSUQ(long var0) {
      return (int)(HashCommon.mix(var0) >>> 20) & 1023;
   }

   private CMgnelgVHr.@Nullable NIiovSdwif chunkAt(long var1) {
      CMgnelgVHr.NfeAEUctjZ var3 = this.feveYmCnmM.get();
      int var4 = mTTTLjBSUQ(var1);
      int var5 = this.fkcEuCDkxx.get(var4);
      int var6 = (int)HashCommon.mix(var1) & 0xFF;
      Object var7 = var3.chunks[var6];
      if (var7 != null && var3.keys[var6] == var1 && var3.fiLKgFOlVu[var6] == var5) {
         return var7 == NONE ? null : (CMgnelgVHr.NIiovSdwif)var7;
      }

      CMgnelgVHr.NIiovSdwif var8 = this.chunks.get(var1);
      if (var8 == null) {
         var8 = this.load(var1);
      }

      var8 = this.shown(var8);
      var3.keys[var6] = var1;
      var3.chunks[var6] = var8 == null ? NONE : var8;
      var3.fiLKgFOlVu[var6] = var5;
      return var8;
   }

   public int size() {
      return this.chunks.size();
   }

   public static CMgnelgVHr.NywoeAbelY columns(int var0, int var1, int var2, int var3, LevelChunkSection[] var4, DataLayer[] var5, DataLayer[] var6, int[] var7) {
      return columns(var0, var1, var2, var3, var4, var5, var6, var7, false);
   }

   public static CMgnelgVHr.NywoeAbelY columns(
      int var0, int var1, int var2, int var3, LevelChunkSection[] var4, DataLayer[] var5, DataLayer[] var6, int[] var7, boolean var8
   ) {
      return new CMgnelgVHr.NXQBmVXXVC(ChunkPos.pack(var0, var1), var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static boolean readSavedRegion(Path var0, byte[][] var1) {
      try {
         CgdDNJEjLW.read(var0, var1);
         return true;
      } catch (IOException | RuntimeException var3) {
         return false;
      }
   }

   public int importSaved(int var1, int var2, byte[] var3) {
      return this.importSaved(var1, var2, var3, false);
   }

   public int importSaved(int var1, int var2, byte[] var3, boolean var4) {
      if (this.models != null && this.biomes != null) {
         long var5 = ChunkPos.pack(var1, var2);
         CMgnelgVHr.NIiovSdwif var7 = this.decode(var3);
         if (var7 == null) {
            return -1;
         }

         if (!var4 && !this.mZUgAyYbkO(var5, var7.generated)) {
            return 0;
         }

         this.mwiRlhcLvj(var5, var7);
         this.fNyrwmFcNY.add(var5);
         if (this.disk != null) {
            this.disk.mkiKmkJHgJ(var1, var2, var3);
            this.unreadable.remove(var5);
         }

         return 1;
      } else {
         return 0;
      }
   }

   public boolean importChunk(CMgnelgVHr.NywoeAbelY var1, boolean var2) {
      if (this.models != null && this.biomes != null) {
         if (!var2 && !this.mZUgAyYbkO(var1.key(), var1.generated())) {
            return false;
         }

         this.mZwqmQngIe(var1);
         return true;
      } else {
         return false;
      }
   }

   public boolean seenThisSession(int var1, int var2) {
      return this.fTSPDCEnWe.contains(ChunkPos.pack(var1, var2));
   }

   private boolean mZUgAyYbkO(long var1, boolean var3) {
      CMgnelgVHr.NIiovSdwif var4 = this.chunks.get(var1);
      if (var4 == null) {
         var4 = this.load(var1);
      }

      return var4 == null || var4.generated && !var3;
   }

   public boolean shows(int var1, int var2) {
      return this.chunkAt(ChunkPos.pack(var1, var2)) != null;
   }

   public boolean explored(long var1) {
      CMgnelgVHr.NIiovSdwif var3 = this.chunks.get(var1);
      return var3 != null && !var3.generated;
   }

   @Override
   public boolean has(int var1, int var2) {
      long var3 = ChunkPos.pack(var1, var2);
      return this.chunks.containsKey(var3) || this.disk != null && this.disk.mGvFxieCjP(var1, var2);
   }

   public long storedAt(int var1, int var2) {
      return this.fwRGIttmSa.getOrDefault(ChunkPos.pack(var1, var2), -1L);
   }

   public int waiting() {
      return this.fbLHGShykp.size();
   }

   public int waitingCaptures() {
      return this.fbLHGShykp.size();
   }

   private static int mIGVXGuFqn(CMgnelgVHr.NIiovSdwif var0, int var1, int var2) {
      for (int var3 = var1; var3 <= var2; var3++) {
         if ((var0.tops[var3] & 65535) != 0) {
            return (var0.tops[var3] >>> 16) - 2048;
         }
      }

      return Integer.MIN_VALUE;
   }

   public void drainChangedFine(LongConsumer var1) {
      Long var2;
      while ((var2 = this.frtlYhGoGS.poll()) != null) {
         var1.accept(var2);
      }
   }

   private static int mrxudkUFrO(CMgnelgVHr.NIiovSdwif var0, CMgnelgVHr.NIiovSdwif var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 256 && var2 < 64; var3++) {
         var2 += mgGpKOsQTu(var0, var1, var3);
      }

      return var2;
   }

   private static int mgGpKOsQTu(CMgnelgVHr.NIiovSdwif var0, CMgnelgVHr.NIiovSdwif var1, int var2) {
      int var3 = 0;
      int var4 = var0.start[var2 + 1] - 1;
      int var5 = var1.start[var2 + 1] - 1;
      int var6 = var0.start[var2];
      int var7 = var1.start[var2];
      int var8 = ftVeENQUvk ? mIGVXGuFqn(var0, var6, var4) : (var6 <= var4 ? (var0.tops[var6] >>> 16) - 2048 : Integer.MIN_VALUE);
      int var9 = ftVeENQUvk ? mIGVXGuFqn(var1, var7, var5) : (var7 <= var5 ? (var1.tops[var7] >>> 16) - 2048 : Integer.MIN_VALUE);
      if (Math.abs((long)var8 - var9) >= 2L) {
         return 64;
      }

      int var10 = Math.min(var0.minY, var1.minY);

      while (var4 >= var6 || var5 >= var7) {
         int var11 = var4 >= var6 ? (var0.tops[var4] >>> 16) - 2048 : Integer.MAX_VALUE;
         int var12 = var5 >= var7 ? (var1.tops[var5] >>> 16) - 2048 : Integer.MAX_VALUE;
         int var13 = Math.min(var11, var12);
         if (var13 == Integer.MAX_VALUE) {
            break;
         }

         int var14 = var4 < var6 ? -1 : var0.tops[var4] & 65535;
         int var15 = var5 < var7 ? -1 : var1.tops[var5] & 65535;
         byte var16 = var4 < var6 ? -1 : var0.biome[var4];
         byte var17 = var5 < var7 ? -1 : var1.biome[var5];
         if (ftVeENQUvk) {
            if (var14 == -1) {
               var14 = 0;
               var16 = 0;
            }

            if (var15 == -1) {
               var15 = 0;
               var17 = 0;
            }
         }

         if (var14 != var15 || var16 != var17) {
            var3 += Math.max(1, var13 - var10);
         }

         var10 = var13;
         if (var11 == var13) {
            var4--;
         }

         if (var12 == var13) {
            var5--;
         }
      }

      return var3;
   }

   public void drainChanged(LongConsumer var1) {
      Long var2;
      while ((var2 = this.fNyrwmFcNY.poll()) != null) {
         var1.accept(var2);
      }
   }

   public void capture(LevelChunk var1) {
      this.capture(var1, false);
   }

   @Override
   public void capture(LevelChunk var1, boolean var2) {
      long var3 = System.nanoTime();

      try {
         this.mCavvFbCMH(var1, var2);
      } finally {
         CAPTURE_NANOS.addAndGet(System.nanoTime() - var3);
         CAPTURES.incrementAndGet();
      }
   }

   private void mCavvFbCMH(LevelChunk var1, boolean var2) {
      if (this.models != null && this.biomes != null && this.saver != null) {
         LevelChunkSection[] var3 = var1.getSections();
         LevelChunkSection[] var4 = new LevelChunkSection[var3.length];
         DataLayer[] var5 = new DataLayer[var3.length];
         DataLayer[] var6 = new DataLayer[var3.length];
         LevelLightEngine var7 = var1.getLevel().getLightEngine();
         int var8 = var1.getMinSectionY();
         int var9 = var1.getPos().x();
         int var10 = var1.getPos().z();
         int[] var11 = new int[256];
         int var12 = Integer.MIN_VALUE;

         for (int var13 = 0; var13 < 256; var13++) {
            var11[var13] = var1.getHeight(Types.WORLD_SURFACE, var13 & 15, var13 >> 4) + 1;
            var12 = Math.max(var12, var11[var13]);
         }

         int var18 = Math.min(var3.length - 1, (var12 >> 4) - var8);

         for (int var14 = 0; var14 < var3.length; var14++) {
            if (var3[var14] != null && !var3[var14].hasOnlyAir()) {
               var4[var14] = var3[var14].copy();
            }

            if (var14 <= var18) {
               SectionPos var15 = SectionPos.of(var9, var8 + var14, var10);
               DataLayer var16 = var7.getLayerListener(LightLayer.SKY).getDataLayerData(var15);
               DataLayer var17 = var7.getLayerListener(LightLayer.BLOCK).getDataLayerData(var15);
               var5[var14] = var16 == null ? null : var16.copy();
               var6[var14] = var17 == null ? null : var17.copy();
            }
         }

         this.mEfVEWhLIB(new CMgnelgVHr.NXQBmVXXVC(var1.getPos().pack(), var9, var10, var1.getMinY(), var8, var4, var5, var6, var11, var2));
      }
   }

   public void captureGenerated(int var1, int var2, int var3, int var4, LevelChunkSection[] var5, DataLayer[] var6, DataLayer[] var7, int[] var8) {
      if (this.models != null && this.biomes != null && this.saver != null) {
         this.mEfVEWhLIB(new CMgnelgVHr.NXQBmVXXVC(ChunkPos.pack(var1, var2), var1, var2, var3, var4, var5, var6, var7, var8, true));
      }
   }

   @Override
   public boolean storeGenerated(int var1, int var2, int var3, int var4, LevelChunkSection[] var5, DataLayer[] var6, DataLayer[] var7, int[] var8) {
      if (this.models != null && this.biomes != null && !this.fJqqEYUMIS) {
         long var9 = ChunkPos.pack(var1, var2);
         if (!this.mZUgAyYbkO(var9, true)) {
            return false;
         }

         try {
            this.mZwqmQngIe(new CMgnelgVHr.NXQBmVXXVC(var9, var1, var2, var3, var4, var5, var6, var7, var8, true));
            return true;
         } catch (RuntimeException var12) {
            Multiplayer.LOGGER.warn("Could not store chunk {} {}", new Object[]{var1, var2, var12});
            return false;
         }
      } else {
         return false;
      }
   }

   private void mEfVEWhLIB(CMgnelgVHr.NXQBmVXXVC var1) {
      int var2 = var1.chunkX;
      int var3 = var1.chunkZ;
      boolean var4 = var1.generated;
      if (var4 ? this.fbLHGShykp.putIfAbsent(var1.key, var1) == null : this.fbLHGShykp.put(var1.key, var1) == null) {
         try {
            this.saver.execute(() -> {
               CMgnelgVHr.NXQBmVXXVC var4x = this.fbLHGShykp.remove(var1.key);
               if (var4x != null && (!var4x.generated || !this.fJqqEYUMIS)) {
                  try {
                     if (!var4x.generated || this.mZUgAyYbkO(var4x.key, true)) {
                        this.mZwqmQngIe(var4x);
                     }
                  } catch (RuntimeException var6x) {
                     Multiplayer.LOGGER.warn("Could not capture chunk {} {}", new Object[]{var2, var3, var6x});
                  }
               }
            });
         } catch (RejectedExecutionException var6) {
         }
      }
   }

   private static int mgUgKckLRq(DataLayer[] var0, int var1, int var2, int var3, int var4) {
      if (var0[var1] != null) {
         return var0[var1].get(var2, var3, var4);
      }

      for (int var5 = var1 + 1; var5 < var0.length; var5++) {
         if (var0[var5] != null) {
            return var0[var5].get(var2, 0, var4);
         }
      }

      return 15;
   }

   public String storeStats() {
      int var1 = Math.max(1, this.fNBjJYPXca.get());
      return String.format(
         Locale.ROOT,
         "%d stored, %.2f ms each (disk %.2f), %d waiting",
         this.fNBjJYPXca.get(),
         this.fJOoUtUPkv.get() / 1000000.0 / var1,
         this.fDEjTpuaIT.get() / 1000000.0 / var1,
         this.fbLHGShykp.size()
      );
   }

   private void mZwqmQngIe(CMgnelgVHr.NywoeAbelY var1) {
      if (var1 instanceof CMgnelgVHr.NXQBmVXXVC && !var1.generated()) {
         this.fTSPDCEnWe.add(var1.key());
      }

      long var2 = System.nanoTime();

      try {
         this.muYSDGJQBO(var1);
      } finally {
         this.fJOoUtUPkv.addAndGet(System.nanoTime() - var2);
         this.fNBjJYPXca.incrementAndGet();
      }
   }

   private void muYSDGJQBO(CMgnelgVHr.NywoeAbelY var1) {
      CNFwdzIlkO var2 = this.models;
      CvxQqsAFwj var3 = this.biomes;
      int[] var4 = new int[257];
      int[] var5 = new int[4096];
      byte[] var6 = new byte[var5.length];
      byte[] var7 = new byte[var5.length];
      int var8 = 0;
      int var9 = Integer.MAX_VALUE;
      int var10 = Integer.MIN_VALUE;
      int[] var11 = new int[16];
      Arrays.fill(var11, Integer.MAX_VALUE);
      int var12 = var1.minY();
      int var13 = var1.maxY();
      BlockState var14 = null;
      int var15 = 0;
      Holder var16 = null;
      byte var17 = 0;
      int var18 = -1;

      for (int var19 = 0; var19 < 256; var19++) {
         var4[var19] = var8;
         int var20 = var19 & 15;
         int var21 = var19 >> 4;
         int var22 = var1.surface(var19);
         var10 = Math.max(var10, var22);
         int var23 = Integer.MIN_VALUE;
         int var24 = -1;
         byte var25 = -1;
         int var26 = -1;
         int var27 = Math.min(var22, var13 - 1);

         for (int var28 = var27; var28 >= var12; var28--) {
            int var29 = 0;
            byte var30 = 0;
            BlockState var31 = var1.state(var20, var28, var21);
            if (var31 != null) {
               if (var31 != var14) {
                  var14 = var31;
                  var15 = var2.idFor(var31);
               }

               var29 = var15;
               if (var29 != 0) {
                  Holder var32 = var1.biome(var20, var28, var21);
                  if (var32 != var16 || var18 != var19) {
                     var16 = var32;
                     var18 = var19;
                     var17 = (byte)(var32 == null
                        ? 0
                        : var3.mExieVgQEy(var32, var3.mlqIFTRVjG(var32), (var1.chunkX() << 4) + var20, (var1.chunkZ() << 4) + var21));
                  }

                  var30 = var17;
               }
            }

            int var40 = var1.light(var20, var28, var21);
            if (var23 == Integer.MIN_VALUE && var29 != 0 && var2.isOccluder(var29)) {
               var23 = var28 + 1;
            }

            if (var29 != var24 || var30 != var25 || var40 != var26) {
               if (var8 == var5.length) {
                  var5 = Arrays.copyOf(var5, var5.length * 2);
                  var6 = Arrays.copyOf(var6, var5.length);
                  var7 = Arrays.copyOf(var7, var5.length);
               }

               var5[var8] = var28 + 1 + 2048 << 16 | var29;
               var6[var8] = (byte)var30;
               var7[var8] = (byte)var40;
               var8++;
               var24 = var29;
               var25 = var30;
               var26 = var40;
            }
         }

         var9 = Math.min(var9, var23);
         int var39 = var21 >> 2 << 2 | var20 >> 2;
         var11[var39] = Math.min(var11[var39], var23);
      }

      var4[256] = var8;
      CMgnelgVHr.NIiovSdwif var34 = new CMgnelgVHr.NIiovSdwif(
         var4,
         Arrays.copyOf(var5, var8),
         Arrays.copyOf(var6, var8),
         Arrays.copyOf(var7, var8),
         var12,
         var9 == Integer.MAX_VALUE ? Integer.MIN_VALUE : var9,
         var10,
         var11,
         var1.generated()
      );
      long var35 = var1.key();
      CMgnelgVHr.NIiovSdwif var36 = this.chunks.get(var35);
      if (var36 == null && this.disk != null) {
         var36 = this.load(var35);
      }

      if (!this.same(var36, var34)) {
         if (!var1.generated() || var36 == null || var36.generated) {
            this.mwiRlhcLvj(var35, var34);
            if (fvdcklDall) {
               this.fwRGIttmSa.put(var35, System.currentTimeMillis());
            }

            int var37 = var36 != null && var36.generated == var34.generated ? mrxudkUFrO(var36, var34) : 1;
            if (fAUpgoEiVg && var36 != null && var37 > 0 && fdfsbuoGQA.getAndIncrement() < fTbAgNDCyO) {
               Multiplayer.LOGGER
                  .info(
                     "SGVK D0158 {} {} {} {} {} {} {} {}",
                     new Object[]{var1.chunkX(), var1.chunkZ(), var37, var36.top, var34.top, var36.groundMin, var34.groundMin, this.mqPFrWpdZZ(var36, var34)}
                  );
            }

            if (var37 < 64 && (var36 == null || var36.top == var34.top && var36.groundMin == var34.groundMin)) {
               if (var37 > 0) {
                  this.frtlYhGoGS.add(var35);
               }
            } else {
               this.fNyrwmFcNY.add(var35);
            }

            if (this.disk != null) {
               long var38 = System.nanoTime();

               try {
                  this.disk.mkiKmkJHgJ(var1.chunkX(), var1.chunkZ(), this.mtzPLkgqfL(var34));
                  this.fDEjTpuaIT.addAndGet(System.nanoTime() - var38);
                  this.unreadable.remove(ChunkPos.pack(var1.chunkX(), var1.chunkZ()));
               } catch (IOException | RuntimeException var33) {
                  Multiplayer.LOGGER.warn("Could not save chunk {} {}", new Object[]{var1.chunkX(), var1.chunkZ(), var33});
               }
            }
         }
      }
   }

   public String lightAudit(Level var1, int var2, int var3, int var4) {
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;
      byte var8 = 0;
      byte var9 = 0;
      byte var10 = 0;
      int var11 = 0;
      StringBuilder var12 = new StringBuilder();

      for (int var13 = var2 - var4; var13 <= var2 + var4; var13++) {
         for (int var14 = var3 - var4; var14 <= var3 + var4; var14++) {
            CMgnelgVHr.NIiovSdwif var15 = this.chunks.get(ChunkPos.pack(var13, var14));
            var10 += var1.getChunkSource().getChunk(var13, var14, false) != null ? 1 : 0;
            if (var15 != null && var1.getChunkSource().getChunk(var13, var14, false) != null) {
               var7++;
               int var16 = var6;

               for (int var17 = 0; var17 < 256; var17++) {
                  for (int var18 = var15.start[var17]; var18 < var15.start[var17 + 1]; var18++) {
                     if ((var15.tops[var18] & 65535) == 0) {
                        int var19 = (var15.tops[var18] >>> 16) - 2048 - 1;
                        BlockPos var20 = new BlockPos(var13 * 16 + (var17 & 15), var19, var14 * 16 + (var17 >> 4));
                        int var21 = var1.getBrightness(LightLayer.BLOCK, var20) << 4 | var1.getBrightness(LightLayer.SKY, var20);
                        var5++;
                        if (var21 != (var15.light[var18] & 255)) {
                           var6++;
                           var9 += (var15.light[var18] & 15) > (var21 & 15) ? 1 : 0;
                           if ((var21 & 15) - (var15.light[var18] & 15) >= 8) {
                              if (++var11 <= 6) {
                                 int var22 = var18 == var15.start[var17] ? var15.minY : (var15.tops[var18 - 1] >>> 16) - 2048;
                                 var12.append(
                                    String.format(
                                       Locale.ROOT,
                                       " %d %d..%d %d sky %d live %d;",
                                       var20.getX(),
                                       var22,
                                       var19 + 1,
                                       var20.getZ(),
                                       var15.light[var18] & 15,
                                       var21 & 15
                                    )
                                 );
                              }
                           }
                        }
                     }
                  }
               }

               var8 += var6 > var16 ? 1 : 0;
            }
         }
      }

      return String.format(
         Locale.ROOT,
         "%d loaded, %d captured, %d air runs, %d w/ other light than live (%d brighter, %d chunks), %d sky 8+ darker:%s",
         Integer.valueOf(var10),
         var7,
         var5,
         var6,
         Integer.valueOf(var9),
         Integer.valueOf(var8),
         var11,
         var12
      );
   }

   public int @Nullable [] runs(int var1, int var2) {
      int var3 = this.runsInto(var1, var2, new int[0]);
      if (var3 < 0) {
         return null;
      }

      int[] var4 = new int[var3];
      this.runsInto(var1, var2, var4);
      return var4;
   }

   public int runsInto(int var1, int var2, int[] var3) {
      if (!OFF && (!this.chunks.isEmpty() || this.disk != null && !this.disk.mSOIlchJSy())) {
         CMgnelgVHr.NIiovSdwif var4 = this.chunkAt(ChunkPos.pack(var1 >> 4, var2 >> 4));
         if (var4 == null) {
            return -1;
         }

         int var5 = (var2 & 15) << 4 | var1 & 15;
         int var6 = var4.start[var5];
         int var7 = var4.start[var5 + 1];
         int var8 = (var7 - var6) * 4;
         if (var8 > var3.length) {
            return var8;
         }

         int var9 = 0;

         for (int var10 = var7 - 1; var10 >= var6; var10--) {
            var3[var9++] = var10 + 1 < var7 ? (var4.tops[var10 + 1] >>> 16) - 2048 : var4.minY;
            var3[var9++] = (var4.tops[var10] >>> 16) - 2048;
            var3[var9++] = var4.tops[var10] & 65535;
            var3[var9++] = var4.light[var10] & 255;
         }

         return var8;
      } else {
         return -1;
      }
   }

   public long stamp(int var1, int var2, int var3) {
      if (!OFF && (!this.chunks.isEmpty() || this.disk != null && !this.disk.mSOIlchJSy())) {
         CgdDNJEjLW var4 = this.disk;
         if (var4 == null) {
            return Long.MIN_VALUE;
         }

         LongOpenHashSet var5 = this.fMnWxHwwrR.get();
         var5.clear();
         long var6 = Long.MIN_VALUE;
         int var8 = var3 >= 64 ? 2 : Math.min(var3, 4);
         int var9 = var3 >> 1;

         for (int var10 = -1; var10 <= 32; var10++) {
            for (int var11 = -1; var11 <= 32; var11++) {
               boolean var12 = var11 < 0 || var10 < 0 || var11 > 31 || var10 > 31;
               if (!var12 || var11 >= 0 && var11 <= 31 || var10 >= 0 && var10 <= 31) {
                  int var13 = var1 + var11 * var3;
                  int var14 = var2 + var10 * var3;
                  long var15 = ChunkPos.pack(var13 + var9 >> 4, var14 + var9 >> 4);
                  if (var15 != var6) {
                     var5.add(var15);
                     var6 = var15;
                  }

                  if (var3 > 1 && !var12) {
                     for (int var17 = 0; var17 < var8; var17++) {
                        for (int var18 = 0; var18 < var8; var18++) {
                           long var19 = ChunkPos.pack(var13 + (2 * var17 + 1) * var3 / (2 * var8) >> 4, var14 + (2 * var18 + 1) * var3 / (2 * var8) >> 4);
                           if (var19 != var6) {
                              var5.add(var19);
                              var6 = var19;
                           }
                        }
                     }
                  }
               }
            }
         }

         long var21 = 0L;
         LongIterator var22 = var5.iterator();

         while (var22.hasNext()) {
            long var23 = var22.nextLong();
            long var24 = var4.version(ChunkPos.getX(var23), ChunkPos.getZ(var23));
            if (var24 != 0L) {
               var21 += mRGKTdoRss(var23, var24);
            }
         }

         return var21 == Long.MIN_VALUE ? -9223372036854775807L : var21;
      } else {
         return 0L;
      }
   }

   private static long mRGKTdoRss(long var0, long var2) {
      long var4 = var0 * -7046029254386353131L ^ var2;
      var4 ^= var4 >>> 31;
      var4 *= -4658895280553007687L;
      return var4 ^ var4 >>> 29;
   }

   public @Nullable String cell(int var1, int var2, int var3) {
      long var4 = ChunkPos.pack(var1 >> 4, var3 >> 4);
      CMgnelgVHr.NIiovSdwif var6 = this.chunks.get(var4);
      if (var6 == null) {
         var6 = this.load(var4);
      }

      if (var6 == null) {
         return null;
      }

      int var7 = (var3 & 15) << 4 | var1 & 15;

      for (int var8 = var6.start[var7]; var8 < var6.start[var7 + 1]; var8++) {
         int var9 = (var6.tops[var8] >>> 16) - 2048;
         int var10 = var8 + 1 < var6.start[var7 + 1] ? (var6.tops[var8 + 1] >>> 16) - 2048 : var6.minY;
         if (var2 >= var10 && var2 < var9) {
            int var11 = var6.tops[var8] & 65535;
            BlockState var12 = this.models == null ? null : this.models.stateOf(var11);
            return (var11 == 0 ? "air" : (var12 == null ? "?" : var12.getBlock().getDescriptionId().replace("block.minecraft.", "")))
               + " "
               + (var6.light[var8] & 15);
         }
      }

      return "above";
   }

   public String probe(int var1, int var2) {
      long var3 = ChunkPos.pack(var1 >> 4, var2 >> 4);
      CMgnelgVHr.NIiovSdwif var5 = this.chunks.get(var3);
      String var6 = "memory";
      if (var5 == null) {
         var5 = this.load(var3);
         var6 = "disk";
      }

      if (var5 == null) {
         return "not explored";
      }

      int var7 = (var2 & 15) << 4 | var1 & 15;
      StringBuilder var8 = new StringBuilder("from ").append(var6).append(':');

      for (int var9 = var5.start[var7]; var9 < var5.start[var7 + 1] && var9 < var5.start[var7] + 64; var9++) {
         int var10 = var5.tops[var9] & 65535;
         BlockState var11 = this.models == null ? null : this.models.stateOf(var10);
         int var12 = var9 + 1 < var5.start[var7 + 1] ? (var5.tops[var9 + 1] >>> 16) - 2048 : var5.minY;
         var8.append(' ')
            .append(var10 == 0 ? "air" : (var11 == null ? "?" : var11.getBlock().getDescriptionId().replace("block.minecraft.", "")))
            .append(' ')
            .append(var12)
            .append("..")
            .append((var5.tops[var9] >>> 16) - 2048)
            .append(" light ")
            .append(Integer.toHexString(var5.light[var9] & 255));
      }

      return var8.toString();
   }

   private static LevelChunkSection muLzEMOxdD(LevelChunkSection[] var0, int var1) {
      return var1 >= 0 && var1 < var0.length ? var0[var1] : null;
   }

   public void fill(CmsamUmyQE var1) {
      if (!OFF && (!this.chunks.isEmpty() || this.disk != null && !this.disk.mSOIlchJSy())) {
         int var2 = var1.frSateMnxE;
         int var3 = var2 >> 1;
         Arrays.fill(this.fiJeyKVgYe.get().found, null);
         long var4 = Long.MIN_VALUE;
         CMgnelgVHr.NIiovSdwif var6 = null;

         for (int var7 = 0; var7 < 1024; var7++) {
            int var8 = var1.fHkdkoLqPE + (var7 & 31) * var2 + var3;
            int var9 = var1.frKRHudmzb + (var7 >> 5) * var2 + var3;
            long var10 = ChunkPos.pack(var8 >> 4, var9 >> 4);
            if (var10 != var4) {
               var4 = var10;
               var6 = this.chunkAt(var10);
            }

            if (var6 != null) {
               var1.lock(var7);
               if (var2 > 1) {
                  this.mVzPvgVuQX(var1, var7, var6, var8, var9);
               } else {
                  int var12 = (var9 & 15) << 4 | var8 & 15;
                  int var13 = var6.start[var12];
                  int var14 = var6.start[var12 + 1];

                  for (int var15 = var14 - 1; var15 >= var13; var15--) {
                     int var16 = var6.tops[var15];
                     int var17 = (var16 >>> 16) - 2048;
                     int var18 = var15 + 1 < var14 ? (var6.tops[var15 + 1] >>> 16) - 2048 : var6.minY;
                     int var19 = var16 & 65535;
                     int var20 = var6.light[var15] & 255;
                     var1.mNLVdTpRfs(
                        var7,
                        var18,
                        var17,
                        var19,
                        var6.biome[var15] & 255,
                        var19 != 0 && this.models != null && this.models.containsWater(var19) ? var1.mrFOJlAiPs(var20) : var20
                     );
                  }
               }
            }
         }
      }
   }

   private void mVzPvgVuQX(CmsamUmyQE var1, int var2, CMgnelgVHr.NIiovSdwif var3, int var4, int var5) {
      CMgnelgVHr.NxBzLqGlRp var6 = this.fiJeyKVgYe.get();
      int var7 = var1.maxY - var1.minY;
      if (var6.state.length < var7) {
         var6.state = new byte[var7];
         var6.fKomyvvEza = new int[var7];
         var6.fjZLHJSZVr = new byte[var7];
         var6.fTqDpNKNvn = new byte[var7];
      }

      Arrays.fill(var6.state, 0, var7, (byte)0);
      Arrays.fill(var6.fTqDpNKNvn, 0, var7, (byte)0);
      int var8 = var1.frSateMnxE;
      int var9 = var8 >= 64 ? 2 : Math.min(var8, 4);
      int var10 = var1.fHkdkoLqPE + (var2 & 31) * var8;
      int var11 = var1.frKRHudmzb + (var2 >> 5) * var8;
      this.mXJONMEoZT(var6, var1, var3, var4, var5);

      for (int var12 = 0; var12 < var9; var12++) {
         for (int var13 = 0; var13 < var9; var13++) {
            int var14 = var10 + (2 * var12 + 1) * var8 / (2 * var9);
            int var15 = var11 + (2 * var13 + 1) * var8 / (2 * var9);
            CMgnelgVHr.NIiovSdwif var16 = this.cached(var6, ChunkPos.pack(var14 >> 4, var15 >> 4));
            if (var16 != null) {
               this.mXJONMEoZT(var6, var1, var16, var14, var15);
            }
         }
      }

      int var19 = 0;

      while (var19 < var7) {
         byte var20 = var6.state[var19];
         if (var20 == 0) {
            var19++;
         } else {
            int var21 = var6.fKomyvvEza[var19];
            byte var22 = var6.fjZLHJSZVr[var19];
            byte var23 = var6.fTqDpNKNvn[var19];
            int var17 = var19 + 1;

            while (
               var17 < var7
                  && var6.state[var17] == var20
                  && var6.fKomyvvEza[var17] == var21
                  && var6.fjZLHJSZVr[var17] == var22
                  && var6.fTqDpNKNvn[var17] == var23
            ) {
               var17++;
            }

            int var18 = var23 & 255;
            var1.mNLVdTpRfs(
               var2,
               var1.minY + var19,
               var1.minY + var17,
               var21,
               var22 & 255,
               var21 != 0 && this.models != null && this.models.containsWater(var21) ? var1.mrFOJlAiPs(var18) : var18
            );
            var19 = var17;
         }
      }
   }

   private CMgnelgVHr.@Nullable NIiovSdwif cached(CMgnelgVHr.NxBzLqGlRp var1, long var2) {
      for (int var4 = 0; var4 < 4; var4++) {
         if (var1.found[var4] != null && var1.keys[var4] == var2) {
            return var1.found[var4];
         }
      }

      CMgnelgVHr.NIiovSdwif var6 = this.chunks.get(var2);
      if (var6 == null) {
         var6 = this.load(var2);
      }

      if (var6 != null) {
         int var5 = var1.fqvRBBDrDK++ & 3;
         var1.keys[var5] = var2;
         var1.found[var5] = var6;
      }

      return var6;
   }

   private static byte mhUInMTEDP(byte var0, byte var1) {
      return (byte)(Math.max(var0 & 240, var1 & 240) | Math.max(var0 & 15, var1 & 15));
   }

   private void mXJONMEoZT(CMgnelgVHr.NxBzLqGlRp var1, CmsamUmyQE var2, CMgnelgVHr.NIiovSdwif var3, int var4, int var5) {
      int var6 = (var5 & 15) << 4 | var4 & 15;
      int var7 = var3.start[var6];
      int var8 = var3.start[var6 + 1];
      int var9 = var2.maxY - var2.minY;

      for (int var10 = var7; var10 < var8; var10++) {
         int var11 = var3.tops[var10];
         int var12 = Math.min(var9, (var11 >>> 16) - 2048 - var2.minY);
         int var13 = Math.max(0, (var10 + 1 < var8 ? (var3.tops[var10 + 1] >>> 16) - 2048 : var3.minY) - var2.minY);
         int var14 = var11 & 65535;
         boolean var15 = var14 != 0 && this.models != null && this.models.geometryQuads(var14) > 0;
         if (var15 && this.models.geometrySmall(var14)) {
            var14 = 0;
            var15 = false;
         }

         byte var16 = var3.light[var10];
         if (var14 == 0) {
            for (int var19 = var13; var19 < var12; var19++) {
               if (var1.state[var19] == 0) {
                  var1.state[var19] = 1;
                  var1.fKomyvvEza[var19] = 0;
                  var1.fjZLHJSZVr[var19] = 0;
                  var1.fTqDpNKNvn[var19] = var16;
               } else {
                  var1.fTqDpNKNvn[var19] = mhUInMTEDP(var1.fTqDpNKNvn[var19], var16);
               }
            }
         } else {
            byte var17 = var3.biome[var10];

            for (int var18 = var13; var18 < var12; var18++) {
               if (var1.state[var18] == 3 && var15) {
                  var1.fTqDpNKNvn[var18] = mhUInMTEDP(var1.fTqDpNKNvn[var18], var16);
               } else if (var1.state[var18] >= 2 && var1.state[var18] != 3) {
                  var1.fTqDpNKNvn[var18] = mhUInMTEDP(var1.fTqDpNKNvn[var18], var16);
               } else {
                  var1.fTqDpNKNvn[var18] = var1.state[var18] == 1
                     ? mhUInMTEDP(var1.fTqDpNKNvn[var18], var16)
                     : (var1.state[var18] == 3 ? mhUInMTEDP(var1.fTqDpNKNvn[var18], var16) : var16);
                  var1.state[var18] = (byte)(var15 ? 3 : 2);
                  var1.fKomyvvEza[var18] = var14;
                  var1.fjZLHJSZVr[var18] = var17;
               }
            }
         }
      }
   }

   private record NIiovSdwif(int[] start, int[] tops, byte[] biome, byte[] light, int minY, int groundMin, int top, int[] cellGround, boolean generated) {
   }

   private record NXQBmVXXVC(
      long key,
      int chunkX,
      int chunkZ,
      int minY,
      int minSection,
      LevelChunkSection[] sections,
      DataLayer[] sky,
      DataLayer[] block,
      int[] surface,
      boolean generated
   ) implements CMgnelgVHr.NywoeAbelY {
      @Override
      public int maxY() {
         return this.minY + this.sections.length * 16;
      }

      @Override
      public int surface(int var1) {
         return this.surface[var1];
      }

      @Override
      public @Nullable BlockState state(int var1, int var2, int var3) {
         LevelChunkSection var4 = this.sections[(var2 >> 4) - this.minSection];
         return var4 == null ? null : (BlockState)var4.getStates().get(var1, var2 & 15, var3);
      }

      @Override
      public Holder<Biome> biome(int var1, int var2, int var3) {
         return this.sections[(var2 >> 4) - this.minSection].getNoiseBiome(var1 >> 2, (var2 & 15) >> 2, var3 >> 2);
      }

      @Override
      public int light(int var1, int var2, int var3) {
         int var4 = (var2 >> 4) - this.minSection;
         int var5 = this.block[var4] == null ? 0 : this.block[var4].get(var1, var2 & 15, var3);
         return var5 << 4 | CMgnelgVHr.mgUgKckLRq(this.sky, var4, var1, var2 & 15, var3);
      }
   }

   private static final class NfeAEUctjZ {
      final long[] keys = new long[256];
      final Object[] chunks = new Object[256];
      final int[] fiLKgFOlVu = new int[256];
   }

   private static final class NxBzLqGlRp {
      byte[] state = new byte[0];
      int[] fKomyvvEza = new int[0];
      byte[] fjZLHJSZVr = new byte[0];
      byte[] fTqDpNKNvn = new byte[0];
      final long[] keys = new long[4];
      final CMgnelgVHr.NIiovSdwif[] found = new CMgnelgVHr.NIiovSdwif[4];
      int fqvRBBDrDK;
   }

   public interface NywoeAbelY {
      long key();

      int chunkX();

      int chunkZ();

      int minY();

      int maxY();

      int surface(int var1);

      @Nullable BlockState state(int var1, int var2, int var3);

      @Nullable Holder<Biome> biome(int var1, int var2, int var3);

      int light(int var1, int var2, int var3);

      default boolean generated() {
         return false;
      }
   }
}
