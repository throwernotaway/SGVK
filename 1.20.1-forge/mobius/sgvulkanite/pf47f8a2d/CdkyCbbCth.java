package mobius.sgvulkanite.pf47f8a2d;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.List;
import java.util.Optional;
import java.util.function.LongConsumer;
import java.util.stream.Stream;
import mobius.seedgen.core.J17;
import mobius.sgvulkanite.mixin.BiomeManagerAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.LevelResource;
import org.jspecify.annotations.Nullable;

public final class CdkyCbbCth implements AutoCloseable {
   public static final int SECTION = 32;
   private static final int fvZIQQKzqO = 1;
   private static final int BIOME = 2;
   private final CdkyCbbCth.NIZYzVxbXL backend;
   private final int compression;
   private BlockState[] states = new BlockState[0];
   private Holder<Biome>[] biomes = mkLJTNYqTq(0);
   private int unknownStates;
   private int badSections;

   private CdkyCbbCth(CdkyCbbCth.NIZYzVxbXL var1, int var2) {
      this.backend = var1;
      this.compression = var2;
   }

   public static @Nullable Path base(Minecraft var0) {
      if (var0.m_91092_() != null) {
         return var0.m_91092_().m_129843_(LevelResource.f_78182_).resolve("voxy");
      } else {
         return var0.m_91089_() != null ? var0.f_91069_.toPath().resolve(".voxy").resolve("saves").resolve(var0.m_91089_().f_105363_.replace(":", "_")) : null;
      }
   }

   public static String worldId(long var0, ResourceKey<Level> var2) {
      try {
         byte[] var3 = MessageDigest.getInstance("SHA-256").digest((var0 + var2.toString()).getBytes(StandardCharsets.UTF_8));
         return HexFormat.of().formatHex(var3).substring(0, 32);
      } catch (NoSuchAlgorithmException var4) {
         throw new IllegalStateException(var4);
      }
   }

   public static long hashedSeed(Level var0) {
      return ((BiomeManagerAccessor)var0.m_7062_()).sgvulkanite$zoomSeed();
   }

   public static List<Path> folders(Path var0) throws IOException {
      if (!Files.isDirectory(var0)) {
         return List.of();
      }

      try (Stream var1 = Files.list(var0)) {
         return var1.filter(var0x -> Files.isDirectory(var0x)).filter(var0x -> {
            try {
               return storage(var0x) != null;
            } catch (IOException var2) {
               return false;
            }
         }).sorted().toList();
      }
   }

   public static @Nullable Path storage(Path var0) throws IOException {
      if (!Files.isDirectory(var0)) {
         return null;
      }

      try (Stream var1 = Files.walk(var0, 2)) {
         for (Path var3 : var1.toList()) {
            if (Files.isDirectory(var3) && mbguuoSAcy(var3) || Files.isRegularFile(var3) && mlNucdXqyy(var3)) {
               return var3;
            }
         }
      }

      return null;
   }

   private static boolean mbguuoSAcy(Path var0) throws IOException {
      if (Files.isRegularFile(var0.resolve("CURRENT"))) {
         return true;
      }

      try (Stream var1 = Files.list(var0)) {
         return var1.anyMatch(var0x -> {
            String var1x = var0x.getFileName().toString();
            return var1x.startsWith("MANIFEST-") || var1x.endsWith(".sst");
         });
      }
   }

   private static boolean mlNucdXqyy(Path var0) {
      if (var0.getFileName().toString().endsWith("-lock")) {
         return false;
      }

      try (FileChannel var1 = FileChannel.open(var0)) {
         ByteBuffer var2 = ByteBuffer.allocate(20).order(ByteOrder.LITTLE_ENDIAN);
         var1.read(var2, 0L);
         return var2.position() == 20 && var2.getInt(16) == -1091583778;
      } catch (IOException var6) {
         return false;
      }
   }

   public static CdkyCbbCth open(Path var0, Path var1) throws IOException {
      String var2 = "";

      for (Path var6 : new Path[]{var0.resolve("config.json"), var1.getParent().resolve("config.json"), var1.getParent().getParent().resolve("config.json")}) {
         if (Files.isRegularFile(var6)) {
            var2 = Files.readString(var6);
            break;
         }
      }

      int var7 = var2.contains("\"LZ4\"") ? 2 : (!var2.isEmpty() && !var2.contains("\"ZSTD\"") ? (var2.contains("CompressionAdaptor") ? 1 : 0) : 1);
      CdkyCbbCth.NIZYzVxbXL var8 = Files.isDirectory(var1)
         ? new CdkyCbbCth.NXeMhrvYmw(CtDTSgEczA.open(var1))
         : new CdkyCbbCth.NjdeHVozKh(CgvzzfTvTH.open(var1));
      return new CdkyCbbCth(var8, var7);
   }

   public long bytes() throws IOException {
      return this.backend.bytes();
   }

   public int damaged() {
      return this.backend.damaged() + this.badSections;
   }

   public void readMappings(HolderGetter<Biome> var1) throws IOException {
      HashMap var2 = new HashMap();
      HashMap var3 = new HashMap();
      int[] var4 = new int[]{0, 0};
      this.backend
         .mappings(
            (var5, var6) -> {
               int var7 = var5 >>> 30;
               int var8 = var5 & 1073741823;
               byte[] var9 = new byte[var6.remaining()];
               var6.duplicate().get(var9);

               CompoundTag var10;
               try {
                  var10 = NbtIo.m_128939_(new ByteArrayInputStream(var9));
               } catch (IOException | RuntimeException var12) {
                  this.badSections++;
                  return;
               }

               if (var7 == 1) {
                  var2.put(var8, this.state(var10));
                  var4[0] = Math.max(var4[0], var8);
               } else if (var7 == 2) {
                  Holder var11 = Optional.of(var10.m_128461_("biome_id"))
                     .filter(var0 -> !var0.isEmpty())
                     .<ResourceLocation>map(ResourceLocation::m_135820_)
                     .flatMap(var1xx -> var1.m_254902_(ResourceKey.m_135785_(Registries.f_256952_, var1xx)))
                     .map(var0 -> (Holder)var0)
                     .orElse(null);
                  var3.put(var8, var11);
                  var4[1] = Math.max(var4[1], var8);
               }
            }
         );
      this.states = new BlockState[var4[0] + 1];
      var2.forEach((var1x, var2x) -> this.states[var1x] = var2x);
      this.biomes = mkLJTNYqTq(var4[1] + 1);
      var3.forEach((var1x, var2x) -> this.biomes[var1x] = (Holder<Biome>)var2x);
   }

   private BlockState state(CompoundTag var1) {
      Tag var2 = var1.m_128423_("block_state");
      if (var2 != null) {
         Optional var3 = BlockState.f_61039_.parse(NbtOps.f_128958_, var2).result();
         if (var3.isPresent()) {
            return (BlockState)var3.get();
         }

         if (var2 instanceof CompoundTag var4) {
            Optional var5 = Optional.of(var4.m_128461_("Name"))
               .filter(var0 -> !var0.isEmpty())
               .map(ResourceLocation::m_135820_)
               .flatMap(BuiltInRegistries.f_256975_::m_6612_);
            if (var5.isPresent()) {
               return ((Block)var5.get()).m_49966_();
            }
         }
      }

      this.unknownStates++;
      return Blocks.f_50016_.m_49966_();
   }

   public int unknownStates() {
      return this.unknownStates;
   }

   private static Holder<Biome>[] mkLJTNYqTq(int var0) {
      return new Holder[var0];
   }

   public boolean sectionsIn(int var1, int var2, int var3, int var4, int var5, int var6, CdkyCbbCth.NirSrJzvdr var7) throws IOException {
      boolean[] var8 = new boolean[]{true};

      for (int var9 = var5; var9 <= var6 && var8[0]; var9++) {
         for (int var10 = var2; var10 <= var4 && var8[0]; var10++) {
            int[][] var11 = var1 < 0 && var3 >= 0 ? new int[][]{{var1, -1}, {0, var3}} : new int[][]{{var1, var3}};

            for (int[] var15 : var11) {
               long var16 = mOekzvcGuI(var15[0], var9, var10);
               long var18 = mOekzvcGuI(var15[1], var9, var10) + 16L;
               boolean var20 = this.backend.range(var16, var18, (var2x, var4x) -> {
                  byte[] var5x = new byte[var4x.remaining()];
                  var4x.duplicate().get(var5x);
                  var8[0] = var7.section((int)(var2x << 36 >> 40), (int)(var2x << 4 >> 56), (int)(var2x << 12 >> 40), var5x);
                  return var8[0];
               });
               if (!var20) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   private static long mOekzvcGuI(int var0, int var1, int var2) {
      return (long)(var1 & 0xFF) << 52 | (long)(var2 & 16777215) << 28 | (long)(var0 & 16777215) << 4;
   }

   public void sections(CdkyCbbCth.NirSrJzvdr var1, LongConsumer var2) throws IOException {
      this.backend.sections((var1x, var3) -> {
         if (var1x >>> 60 != 0L) {
            return true;
         }

         byte[] var4 = new byte[var3.remaining()];
         var3.duplicate().get(var4);
         return var1.section((int)(var1x << 36 >> 40), (int)(var1x << 4 >> 56), (int)(var1x << 12 >> 40), var4);
      }, var2);
   }

   public CdkyCbbCth.@Nullable NvEEKskssi decode(byte[] var1) {
      CdkyCbbCth.NvEEKskssi var2 = null;

      try {
         if (mHPSICnQNW(var1)) {
            var2 = decodeRaw(CVeFACpZue.decompress(var1));
         } else if (this.compression == 2) {
            var2 = decodeRaw(CmEitUntEO.mXmBZZGnpn(var1));
         } else {
            var2 = decodeRaw(var1);
         }
      } catch (RuntimeException var5) {
      }

      if (var2 == null && this.compression != 2 && !mHPSICnQNW(var1)) {
         try {
            var2 = decodeRaw(CmEitUntEO.mXmBZZGnpn(var1));
         } catch (RuntimeException var4) {
         }
      }

      if (var2 == null) {
         this.badSections++;
      }

      return var2;
   }

   private static boolean mHPSICnQNW(byte[] var0) {
      return var0.length >= 4 && (var0[0] & 255) == 40 && (var0[1] & 255) == 181 && (var0[2] & 255) == 47 && (var0[3] & 255) == 253;
   }

   static CdkyCbbCth.@Nullable NvEEKskssi decodeRaw(byte[] var0) {
      ByteBuffer var1 = ByteBuffer.wrap(var0).order(ByteOrder.LITTLE_ENDIAN);
      if (var0.length >= 65552) {
         long var2 = var1.getLong(8);
         int var4 = (int)(var2 & 65535L);
         if (var2 >>> 24 == 0L && var0.length == 65552L + 8L * var4 && var4 > 0) {
            short[] var13 = new short[32768];
            var1.position(16);
            var1.asShortBuffer().get(var13);
            return checked(var13, mRrCEbqDhY(var1, 65552, var4));
         }
      }

      CdkyCbbCth.NvEEKskssi var8 = null;
      if (var0.length >= 12) {
         int var3 = var1.getInt(8);
         if (var3 > 0 && var3 <= 32768 && var0.length == 12L + 8L * var3 + 65536L + 8L) {
            long[] var10 = mRrCEbqDhY(var1, 12, var3);
            short[] var5 = new short[32768];
            var1.position(12 + 8 * var3);
            var1.asShortBuffer().get(var5);
            var8 = checked(var5, var10);
            if (var8 != null && mODIFlZfFv(var1.getLong(0), var10, var5) == var1.getLong(var0.length - 8)) {
               return var8;
            }
         }
      }

      if (var0.length >= 20) {
         int var9 = var1.getInt(16);
         if (var9 > 0 && var9 <= 32768 && var0.length == 20L + 8L * var9 + 65536L + 8L) {
            long[] var11 = mRrCEbqDhY(var1, 20, var9);
            short[] var12 = new short[32768];
            var1.position(20 + 8 * var9);
            var1.asShortBuffer().get(var12);
            short[] var6 = new short[32768];

            for (int var7 = 0; var7 < 32768; var7++) {
               var6[fromZ(var7)] = var12[var7];
            }

            CdkyCbbCth.NvEEKskssi var14 = checked(var6, var11);
            if (var14 != null && (var8 == null || maLfLWFrMF(var1.getLong(0), var1.getLong(8), var11, var6) == var1.getLong(var0.length - 8))) {
               return var14;
            }
         }
      }

      return var8 != null ? var8 : decodeV2(var1);
   }

   private static long[] mRrCEbqDhY(ByteBuffer var0, int var1, int var2) {
      long[] var3 = new long[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         var3[var4] = var0.getLong(var1 + 8 * var4);
      }

      return var3;
   }

   private static CdkyCbbCth.@Nullable NvEEKskssi checked(short[] var0, long[] var1) {
      for (short var5 : var0) {
         if ((var5 & '\uffff') >= var1.length) {
            return null;
         }
      }

      return new CdkyCbbCth.NvEEKskssi(var0, var1);
   }

   private static long mODIFlZfFv(long var0, long[] var2, short[] var3) {
      long var4 = var0 ^ var2.length * 1293481298141L;

      for (long var9 : var2) {
         var4 = var4 * 1230987149811L + 12831L ^ var9;
      }

      for (short var14 : var3) {
         var4 = var4 * 1230987149811L + 12831L ^ (var14 & 65535) * 1827631L ^ var2[var14 & 65535];
      }

      return var4;
   }

   private static long maLfLWFrMF(long var0, long var2, long[] var4, short[] var5) {
      long var6 = 99L;

      for (short var11 : var5) {
         var6 *= 127817112311121L;
         var6 ^= var6 >> 31;
         var6 += 9918322711L;
         var6 ^= var4[var11 & 65535];
      }

      long var18 = (var0 ^ var4.length * 1293481298141L ^ var2) * 1242629872171L;

      for (long var13 : var4) {
         var18 = var18 * 1230987149811L + 12831L ^ var13;
      }

      return var18 ^ var6;
   }

   static int fromZ(int var0) {
      return J17.compress(var0, 4681) | J17.compress(var0, 9362) << 10 | J17.compress(var0, 18724) << 5;
   }

   static int toZ(int var0) {
      return J17.expand(var0 & 31, 4681) | J17.expand(var0 >> 10 & 31, 9362) | J17.expand(var0 >> 5 & 31, 18724);
   }

   private static CdkyCbbCth.@Nullable NvEEKskssi decodeV2(ByteBuffer var0) {
      try {
         var0.position(16);
         int var1 = var0.getInt();
         boolean var2 = (var1 & 1) != 0;
         boolean var3 = (var1 & 2) != 0;
         int var4 = (var1 >> 2 & 511) + 1;
         int var5 = (var1 >> 11 & 4095) + 1;
         int var6 = -1;
         int var7 = 0;
         if (var2) {
            var7 = (var0.get() & 255) << 4;
         } else {
            var6 = var0.position();
            var0.position(var0.position() + 16384);
         }

         int var8 = -1;
         int var9 = 0;
         if (var3) {
            var9 = var0.get() & 255;
         } else {
            var8 = var0.position();
            var0.position(var0.position() + 16384);
         }

         CdkyCbbCth.NLpLPdZFHx var10 = new CdkyCbbCth.NLpLPdZFHx(var0);
         int[] var11 = new int[var5];

         for (int var12 = 0; var12 < var5; var12++) {
            var11[var12] = var10.read(20);
         }

         int[] var29 = new int[var4];

         for (int var13 = 0; var13 < var4; var13++) {
            var29[var13] = var10.read(9);
         }

         int var30 = mJwRwBnlRT(var5);
         CdkyCbbCth.NLpLPdZFHx var14 = new CdkyCbbCth.NLpLPdZFHx(var0);
         int[] var15 = new int[32768];

         for (int var16 = 0; var16 < 32768; var16++) {
            var15[var16] = var14.read(var30);
         }

         int[] var31 = new int[32768];
         if (var4 > 1) {
            int var17 = mJwRwBnlRT(var4);
            CdkyCbbCth.NLpLPdZFHx var18 = new CdkyCbbCth.NLpLPdZFHx(var0);

            for (int var19 = 0; var19 < 32768; var19++) {
               var31[var19] = var18.read(var17);
            }
         }

         Long2IntOpenHashMap var32 = new Long2IntOpenHashMap();
         var32.defaultReturnValue(-1);
         LongArrayList var33 = new LongArrayList();
         short[] var34 = new short[32768];
         ByteBuffer var20 = var0.duplicate();

         for (int var21 = 0; var21 < 32768; var21++) {
            int var22 = var2 ? var7 & 240 : ((var20.get(var6 + (var21 >> 1)) & 255) >> (var21 & 1) * 4 & 15) << 4;
            var22 |= var3 ? var9 & 15 : (var20.get(var8 + (var21 >> 1)) & 255) >> (var21 & 1) * 4 & 15;
            int var23 = var11[var15[var21]];
            int var24 = var29[var31[var21]];
            long var25 = var23 == 0 ? (long)var22 << 56 : (long)var22 << 56 | (long)var24 << 47 | (long)var23 << 27;
            int var27 = var32.get(var25);
            if (var27 < 0) {
               var27 = var33.size();
               var32.put(var25, var27);
               var33.add(var25);
            }

            var34[toZ(var21)] = (short)var27;
         }

         return var0.position() != var0.limit() ? null : new CdkyCbbCth.NvEEKskssi(var34, var33.toLongArray());
      } catch (RuntimeException var28) {
         return null;
      }
   }

   private static int mJwRwBnlRT(int var0) {
      int var1 = 32 - Integer.numberOfLeadingZeros(Math.max(1, mIdmpsNkSz(var0)) - 1);
      return mIdmpsNkSz(var1);
   }

   private static int mIdmpsNkSz(int var0) {
      return var0 <= 1 ? var0 : Integer.highestOneBit(var0 - 1) << 1;
   }

   public @Nullable BlockState state(long var1) {
      int var3 = (int)(var1 >>> 27 & 1048575L);
      return var3 != 0 && var3 < this.states.length ? this.states[var3] : null;
   }

   public @Nullable Holder<Biome> biome(long var1) {
      int var3 = (int)(var1 >>> 47 & 511L);
      return var3 < this.biomes.length ? this.biomes[var3] : null;
   }

   public static int light(long var0) {
      return (int)(var0 >>> 56 & 255L);
   }

   @Override
   public void close() throws IOException {
      this.backend.close();
   }

   private interface NIZYzVxbXL extends AutoCloseable {
      void sections(CdkyCbbCth.NKfBEeVdFw var1, LongConsumer var2) throws IOException;

      default boolean range(long var1, long var3, CdkyCbbCth.NKfBEeVdFw var5) throws IOException {
         return false;
      }

      void mappings(CdkyCbbCth.NXufLTzhgh var1) throws IOException;

      long bytes() throws IOException;

      int damaged();

      @Override
      void close() throws IOException;
   }

   private interface NKfBEeVdFw {
      boolean section(long var1, ByteBuffer var3) throws IOException;
   }

   private static final class NLpLPdZFHx {
      private final ByteBuffer fbYqcrkGeW;
      private int fQmzSZgcaU;
      private int fmURvLJgRJ = -1;

      NLpLPdZFHx(ByteBuffer var1) {
         this.fbYqcrkGeW = var1;
      }

      int read(int var1) {
         if (var1 == 0) {
            return 0;
         }

         if (this.fmURvLJgRJ < 0) {
            this.fQmzSZgcaU = this.fbYqcrkGeW.getInt();
            this.fmURvLJgRJ = 32;
         }

         int var2 = this.fQmzSZgcaU & (int)((1L << var1) - 1L);
         this.fQmzSZgcaU >>>= var1;
         this.fmURvLJgRJ -= var1;
         if (this.fmURvLJgRJ < 0) {
            this.fQmzSZgcaU = this.fbYqcrkGeW.getInt();
            var2 |= (this.fQmzSZgcaU & (1 << -this.fmURvLJgRJ) - 1) << var1 + this.fmURvLJgRJ;
            this.fQmzSZgcaU = this.fQmzSZgcaU >>> -this.fmURvLJgRJ;
            this.fmURvLJgRJ += 32;
         }

         return var2;
      }
   }

   private static final class NXeMhrvYmw implements CdkyCbbCth.NIZYzVxbXL {
      private final CtDTSgEczA db;
      private CtDTSgEczA.@Nullable NcAzNpOBHP ranges;

      NXeMhrvYmw(CtDTSgEczA var1) {
         this.db = var1;
      }

      @Override
      public boolean range(long var1, long var3, CdkyCbbCth.NKfBEeVdFw var5) throws IOException {
         if (this.ranges == null) {
            this.ranges = this.db.ranges("world_sections");
         }

         this.ranges
            .mCZxpSQfqd(
               ByteBuffer.allocate(8).putLong(0, var1).array(),
               ByteBuffer.allocate(8).putLong(0, var3).array(),
               (var1x, var2) -> var1x.length != 8 || var5.section(ByteBuffer.wrap(var1x).getLong(), var2)
            );
         return true;
      }

      @Override
      public void sections(CdkyCbbCth.NKfBEeVdFw var1, LongConsumer var2) throws IOException {
         this.db.scan("world_sections", (var1x, var2x) -> var1x.length != 8 || var1.section(ByteBuffer.wrap(var1x).getLong(), var2x), var2);
      }

      @Override
      public void mappings(CdkyCbbCth.NXufLTzhgh var1) throws IOException {
         String var2 = this.db.familyNames().contains("id_mappings") ? "id_mappings" : "id_mapping";
         this.db.scan(var2, (var1x, var2x) -> {
            if (var1x.length == 4) {
               var1.mapping(ByteBuffer.wrap(var1x).getInt(), var2x);
            }

            return true;
         }, null);
      }

      @Override
      public long bytes() throws IOException {
         return this.db.bytes("world_sections");
      }

      @Override
      public int damaged() {
         return this.db.damaged();
      }

      @Override
      public void close() throws IOException {
         this.db.close();
      }
   }

   private interface NXufLTzhgh {
      void mapping(int var1, ByteBuffer var2) throws IOException;
   }

   public interface NirSrJzvdr {
      boolean section(int var1, int var2, int var3, byte[] var4) throws IOException;
   }

   private record NjdeHVozKh(CgvzzfTvTH db) implements CdkyCbbCth.NIZYzVxbXL {
      @Override
      public void sections(CdkyCbbCth.NKfBEeVdFw var1, LongConsumer var2) throws IOException {
         this.db
            .scan(
               "world_sections",
               (var1x, var2x) -> var1x.remaining() != 8 || var1.section(var1x.order(ByteOrder.LITTLE_ENDIAN).getLong(var1x.position()), var2x)
            );
      }

      @Override
      public void mappings(CdkyCbbCth.NXufLTzhgh var1) throws IOException {
         this.db.scan("id_mapping", (var1x, var2) -> {
            if (var1x.remaining() == 4) {
               var1.mapping(var1x.order(ByteOrder.LITTLE_ENDIAN).getInt(var1x.position()), var2);
            }

            return true;
         });
      }

      @Override
      public long bytes() {
         return 1L;
      }

      @Override
      public int damaged() {
         return this.db.damaged();
      }

      @Override
      public void close() throws IOException {
         this.db.close();
      }
   }

   public record NvEEKskssi(short[] index, long[] voxels) {
      public long at(int var1, int var2, int var3) {
         return this.voxels[this.index[var2 << 10 | var3 << 5 | var1] & 65535];
      }
   }
}
