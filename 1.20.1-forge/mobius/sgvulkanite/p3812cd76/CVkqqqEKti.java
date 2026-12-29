package mobius.sgvulkanite.p3812cd76;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;
import mobius.seedgen.pc67daf3f.COGRzFzblz;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p22eee3a4.CtsZTmlPsa;
import mobius.sgvulkanite.p70db3921.CuLRvsfgOl;
import mobius.sgvulkanite.pe5bbb577.Cikeqxiaas;
import mobius.sgvulkanite.pe5bbb577.CqDxvKXvBA;
import net.minecraft.commands.arguments.blocks.BlockStateParser;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public final class CVkqqqEKti {
   private static final int fluZdAczaE = 11;
   private static final int fWmOnGmSgq = 3;
   private static final int fDkwPDAkTr = 8;
   private static final int fyDNMIkrpD = 3;
   private static final long fQYYUKjgHz = 4294967296L;
   private static final ExecutorService fZNZsfGwyU = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "SGVulkanite tile cache writer");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private final Path folder;
   private final CgppvEZyyM[] levels = new CgppvEZyyM[21];
   private final CtsZTmlPsa models;
   private final Cikeqxiaas biomes;
   private final HolderGetter<Biome> fRSadZAjwf;
   private final ConcurrentHashMap<String, Integer> fodpTNCgdn = new ConcurrentHashMap<>();
   private final ConcurrentHashMap<String, Integer> fuBCypNWVU = new ConcurrentHashMap<>();
   public final AtomicInteger[] freQgGXVJi = new AtomicInteger[]{new AtomicInteger(), new AtomicInteger(), new AtomicInteger()};

   private CVkqqqEKti(Path var1, CtsZTmlPsa var2, Cikeqxiaas var3, HolderGetter<Biome> var4) throws IOException {
      this.folder = var1;
      this.models = var2;
      this.biomes = var3;
      this.fRSadZAjwf = var4;

      for (int var5 = 0; var5 < this.levels.length; var5++) {
         this.levels[var5] = new CgppvEZyyM(var1.resolve("l" + var5), 3, 8, fZNZsfGwyU, false);
      }
   }

   public Path folder() {
      return this.folder;
   }

   public static @Nullable CVkqqqEKti open(Path var0, String var1, CtsZTmlPsa var2, Cikeqxiaas var3, HolderGetter<Biome> var4) {
      long var5 = System.nanoTime();
      String var7 = mlQfqwDcnZ();
      long var8 = System.nanoTime();
      String var10 = Long.toHexString(hash(var1 + "|11|" + var7));
      Path var11 = var0.resolve(var10);

      try {
         Files.createDirectories(var11);
         Files.setLastModifiedTime(var11, FileTime.fromMillis(System.currentTimeMillis()));
         CVkqqqEKti var12 = new CVkqqqEKti(var11, var2, var3, var4);
         fZNZsfGwyU.execute(() -> {
            try {
               mPzhzVggim(var0, var11);
            } catch (IOException var3x) {
               Multiplayer.LOGGER.warn("SGVK D0171 {}", var0, var3x);
            }
         });
         Multiplayer.LOGGER.info("SGVK D0169 {} {} {}", new Object[]{var11, (System.nanoTime() - var5) / 1000000L, (var8 - var5) / 1000000L});
         return var12;
      } catch (IOException var13) {
         Multiplayer.LOGGER.warn("SGVK D0170 {}", var11, var13);
         return null;
      }
   }

   private static long hash(String var0) {
      long var1 = 1125899906842597L;

      for (int var3 = 0; var3 < var0.length(); var3++) {
         var1 = 31L * var1 + var0.charAt(var3);
      }

      return var1 & Long.MAX_VALUE;
   }

   private static String mlQfqwDcnZ() {
      return CgppvEZyyM.mSiqoxoWUU(CVkqqqEKti.class, COGRzFzblz.class);
   }

   private static void mPzhzVggim(Path var0, Path var1) throws IOException {
      ArrayList var2 = new ArrayList();

      try (Stream var3 = Files.list(var0)) {
         var3.filter(var0x -> Files.isDirectory(var0x)).forEach(var2::add);
      }

      var2.sort(Comparator.comparingLong(CVkqqqEKti::mSZjrqWQfS).reversed());
      var2.remove(var1);
      var2.add(0, var1);

      for (int var12 = 3; var12 < var2.size(); var12++) {
         molFuykJqo((Path)var2.get(var12));
      }

      ArrayList var13 = new ArrayList();

      for (int var4 = 0; var4 < Math.min(3, var2.size()); var4++) {
         try (Stream var5 = Files.walk((Path)var2.get(var4))) {
            var5.filter(var0x -> Files.isRegularFile(var0x)).forEach(var13::add);
         }
      }

      long var14 = 0L;

      for (Path var7 : var13) {
         var14 += Files.size(var7);
      }

      if (var14 > 4294967296L) {
         var13.sort(Comparator.comparingLong(CVkqqqEKti::mSZjrqWQfS));

         for (Path var16 : var13) {
            if (var14 <= 3221225472L) {
               break;
            }

            if (!var16.startsWith(var1)) {
               var14 -= Files.size(var16);
               Files.deleteIfExists(var16);
            }
         }
      }
   }

   private static long mSZjrqWQfS(Path var0) {
      try {
         return Files.getLastModifiedTime(var0).toMillis();
      } catch (IOException var2) {
         return 0L;
      }
   }

   private static void molFuykJqo(Path var0) throws IOException {
      try (Stream var1 = Files.walk(var0)) {
         for (Path var3 : var1.sorted(Comparator.reverseOrder()).toList()) {
            Files.deleteIfExists(var3);
         }
      }
   }

   private CgppvEZyyM disk(long var1) {
      return this.levels[CqDxvKXvBA.maJATEUhNT(var1)];
   }

   public CuLRvsfgOl.@Nullable NHvQWglPCk read(long var1, boolean var3, long var4) {
      byte[] var6 = this.disk(var1).read(CqDxvKXvBA.x(var1), CqDxvKXvBA.z(var1));
      if (var6 == null) {
         this.freQgGXVJi[0].incrementAndGet();
         return null;
      }

      try (DataInputStream var7 = new DataInputStream(new BufferedInputStream(new InflaterInputStream(new ByteArrayInputStream(var6)), 8192))) {
         if (var7.readUnsignedByte() != 11 || var7.readBoolean() != var3) {
            this.freQgGXVJi[2].incrementAndGet();
            return null;
         }

         if (var7.readLong() != var4) {
            this.freQgGXVJi[1].incrementAndGet();
            return null;
         }

         int var8 = var7.readInt();
         int var9 = var7.readInt();
         int var10 = var7.readInt();
         int var11 = var7.readInt();
         int var12 = var7.readInt();
         int[] var13 = new int[6];

         for (int var14 = 0; var14 < 6; var14++) {
            var13[var14] = var7.readInt();
         }

         int[] var30 = new int[var7.readUnsignedShort()];

         for (int var15 = 0; var15 < var30.length; var15++) {
            var30[var15] = this.mVjLlqXQbB(var7.readUTF());
            if (var30[var15] < 0 || var3 && var30[var15] >= 8192) {
               return null;
            }
         }

         int[] var31 = new int[var7.readUnsignedShort()];

         for (int var32 = 0; var32 < var31.length; var32++) {
            var31[var32] = this.mLsDwWVyAc(var7.readUTF());
         }

         int[] var33 = mWoFrEPXSt(var7);
         int[] var17 = mWoFrEPXSt(var7);
         byte[] var18 = new byte[var7.readInt()];
         var7.readFully(var18);
         int[] var19 = mWoFrEPXSt(var7);
         int[] var20 = mWoFrEPXSt(var7);
         int var21 = Arrays.stream(var13).sum();
         if (!mSheDGbzqW(var33, var3 ? var21 : var33.length / 4, 4, var3, var30, var31)
            || !mSheDGbzqW(var17, var17.length / 4, 4, false, var30, var31)
            || !mSheDGbzqW(var20, var20.length / 8, 8, false, var30, var31)) {
            return null;
         }

         for (int var22 = 0; var22 < var18.length; var22++) {
            int var23 = var18[var22] & 255;
            if (var23 >= var31.length) {
               return null;
            }

            var18[var22] = (byte)var31[var23];
         }

         return new CuLRvsfgOl.NHvQWglPCk(
            var1,
            var33,
            var13,
            var17,
            var11,
            var8,
            var9,
            var10,
            var18,
            var12,
            var19.length == 0 ? CuLRvsfgOl.fnrCoOhTzZ : var19,
            var20.length == 0 ? CuLRvsfgOl.fVRtHwZeLD : var20
         );
      } catch (IOException | RuntimeException var27) {
         this.disk(var1).mwKUrlBpWJ(CqDxvKXvBA.x(var1), CqDxvKXvBA.z(var1));
         return null;
      }
   }

   public void mYicknJNsa(CuLRvsfgOl.NHvQWglPCk var1, boolean var2, long var3) {
      Int2IntOpenHashMap var5 = new Int2IntOpenHashMap();
      Int2IntOpenHashMap var6 = new Int2IntOpenHashMap();
      ArrayList var7 = new ArrayList();
      ArrayList var8 = new ArrayList();
      int var9 = Arrays.stream(var1.faceCounts()).sum();
      int[] var10 = (int[])var1.opaque().clone();
      int[] var11 = (int[])var1.translucent().clone();
      int[] var12 = (int[])var1.models().clone();
      byte[] var13 = (byte[])var1.biomes().clone();
      if (this.mLNOSMiIOQ(var10, var2 ? var9 : var10.length / 4, 4, var2, var5, var6, var7, var8)
         && this.mLNOSMiIOQ(var11, var11.length / 4, 4, false, var5, var6, var7, var8)
         && this.mLNOSMiIOQ(var12, var12.length / 8, 8, false, var5, var6, var7, var8)) {
         for (int var14 = 0; var14 < var13.length; var14++) {
            var13[var14] = (byte)this.meYqAgBNEi(var13[var14] & 255, var6, var8);
         }

         if (var7.size() <= 65535 && var8.size() <= 255) {
            ByteArrayOutputStream var30 = new ByteArrayOutputStream(var10.length * 2 + var11.length * 2 + 256);
            Deflater var15 = new Deflater(1);

            label133: {
               try (DataOutputStream var16 = new DataOutputStream(new DeflaterOutputStream(var30, var15, 8192))) {
                  var16.writeByte(11);
                  var16.writeBoolean(var2);
                  var16.writeLong(var3);
                  var16.writeInt(var1.minY());
                  var16.writeInt(var1.maxY());
                  var16.writeInt(var1.groundMin());
                  var16.writeInt(var1.translucentUnder());
                  var16.writeInt(var1.packY());

                  for (int var20 : var1.faceCounts()) {
                     var16.writeInt(var20);
                  }

                  var16.writeShort(var7.size());

                  for (String var33 : var7) {
                     var16.writeUTF(var33);
                  }

                  var16.writeShort(var8.size());

                  for (String var34 : var8) {
                     var16.writeUTF(var34);
                  }

                  mSKImPVBel(var16, var10);
                  mSKImPVBel(var16, var11);
                  var16.writeInt(var13.length);
                  var16.write(var13);
                  mSKImPVBel(var16, var1.light());
                  mSKImPVBel(var16, var12);
                  break label133;
               } catch (IOException var28) {
               } finally {
                  var15.end();
               }

               return;
            }

            this.disk(var1.key()).mTkwoUkaEm(CqDxvKXvBA.x(var1.key()), CqDxvKXvBA.z(var1.key()), var30.toByteArray());
         }
      }
   }

   private boolean mLNOSMiIOQ(
      int[] var1, int var2, int var3, boolean var4, Int2IntOpenHashMap var5, Int2IntOpenHashMap var6, List<String> var7, List<String> var8
   ) {
      for (int var9 = 0; var9 < var2; var9++) {
         if (var4) {
            int var10 = var1[var9 * 2 + 1];
            int var11 = this.moqsiHfmTV(var10 >>> 18 & 8191, var5, var7);
            if (var11 < 0) {
               return false;
            }

            int var12 = this.meYqAgBNEi(var10 >>> 10 & 0xFF, var6, var8);
            var1[var9 * 2 + 1] = var10 & -2147482625 | var12 << 10 | var11 << 18;
         } else {
            int var13 = var1[var9 * var3 + 3];
            int var14 = this.moqsiHfmTV(var13 & 16383, var5, var7);
            if (var14 < 0) {
               return false;
            }

            int var15 = this.meYqAgBNEi(var13 >>> 16 & 0xFF, var6, var8);
            var1[var9 * var3 + 3] = var13 & -16728064 | var14 | var15 << 16;
         }
      }

      return true;
   }

   private static boolean mSheDGbzqW(int[] var0, int var1, int var2, boolean var3, int[] var4, int[] var5) {
      for (int var6 = 0; var6 < var1; var6++) {
         if (var3) {
            int var7 = var0[var6 * 2 + 1];
            int var8 = var7 >>> 18 & 8191;
            int var9 = var7 >>> 10 & 0xFF;
            if (var8 >= var4.length || var9 >= var5.length) {
               return false;
            }

            var0[var6 * 2 + 1] = var7 & -2147482625 | var5[var9] << 10 | var4[var8] << 18;
         } else {
            int var10 = var0[var6 * var2 + 3];
            int var11 = var10 & 16383;
            int var12 = var10 >>> 16 & 0xFF;
            if (var11 >= var4.length || var12 >= var5.length) {
               return false;
            }

            var0[var6 * var2 + 3] = var10 & -16728064 | var4[var11] | var5[var12] << 16;
         }
      }

      return true;
   }

   private int moqsiHfmTV(int var1, Int2IntOpenHashMap var2, List<String> var3) {
      if (var2.containsKey(var1)) {
         return var2.get(var1);
      }

      String var4;
      if (var1 == 0) {
         var4 = "";
      } else {
         BlockState var5 = this.models.stateOf(var1);
         int var6 = this.models.layerOf(var1);
         int var7 = this.models.innerOf(var1);
         int var8 = this.models.flowOf(var1);
         if (var5 == null || this.models.idFor(var5) != (var6 != 0 ? var6 : (var7 != 0 ? var7 : (var8 != 0 ? var8 : var1)))) {
            return -1;
         }

         var4 = (var6 != 0 ? "~" : (var7 != 0 ? "^" : (var8 != 0 ? "@" + this.models.flowKey(var1) + ";" : ""))) + BlockStateParser.m_116769_(var5);
      }

      var3.add(var4);
      var2.put(var1, var3.size() - 1);
      return var3.size() - 1;
   }

   private int meYqAgBNEi(int var1, Int2IntOpenHashMap var2, List<String> var3) {
      if (var2.containsKey(var1)) {
         return var2.get(var1);
      }

      Holder var4 = this.biomes.holderOf(var1);
      var3.add(var4 == null ? "" : var4.m_203543_().map(var0 -> var0.m_135782_().toString()).orElse(""));
      var2.put(var1, var3.size() - 1);
      return var3.size() - 1;
   }

   private int mVjLlqXQbB(String var1) {
      return var1.isEmpty()
         ? 0
         : this.fodpTNCgdn
            .computeIfAbsent(
               var1,
               var1x -> {
                  boolean var2 = var1x.startsWith("~");
                  boolean var3 = var1x.startsWith("^");
                  if (var1x.startsWith("@") && var1x.indexOf(59) > 1) {
                     try {
                        int var9 = var1x.indexOf(59);
                        int var11 = Integer.parseInt(var1x.substring(1, var9));
                        int var6 = this.models
                           .idFor(BlockStateParser.m_245437_(BuiltInRegistries.f_256975_.m_255303_(), var1x.substring(var9 + 1), false).f_234748_());
                        return var6 > 0 ? this.models.fluidVariant(var6, var11 >>> 6, var11 & 63) : -1;
                     } catch (CommandSyntaxException | NumberFormatException var7) {
                        return -1;
                     }
                  } else {
                     try {
                        int var4 = this.models
                           .idFor(
                              BlockStateParser.m_245437_(BuiltInRegistries.f_256975_.m_255303_(), !var2 && !var3 ? var1x : var1x.substring(1), false)
                                 .f_234748_()
                           );
                        if (var3) {
                           int var10 = var4 > 0 ? this.models.innerLeaves(var4) : 0;
                           return var10 != 0 ? var10 : -1;
                        }

                        if (!var2) {
                           return var4;
                        }

                        int var5 = var4 > 0 ? this.models.layer(var4) : 0;
                        return var5 != 0 ? var5 : -1;
                     } catch (CommandSyntaxException var8) {
                        return -1;
                     }
                  }
               }
            );
   }

   private int mLsDwWVyAc(String var1) {
      return var1.isEmpty() ? 0 : this.fuBCypNWVU.computeIfAbsent(var1, var1x -> {
         ResourceLocation var2 = ResourceLocation.m_135820_(var1x);
         return var2 == null ? 0 : this.fRSadZAjwf.m_254902_(ResourceKey.m_135785_(Registries.f_256952_, var2)).map(this.biomes::mxDiFndUXe).orElse(0);
      });
   }

   private static void mSKImPVBel(DataOutputStream var0, int[] var1) throws IOException {
      var0.writeInt(var1.length);
      byte[] var2 = new byte[var1.length * 4];
      ByteBuffer.wrap(var2).asIntBuffer().put(var1);
      var0.write(var2);
   }

   private static int[] mWoFrEPXSt(DataInputStream var0) throws IOException {
      int var1 = var0.readInt();
      byte[] var2 = new byte[var1 * 4];
      var0.readFully(var2);
      int[] var3 = new int[var1];
      ByteBuffer.wrap(var2).asIntBuffer().get(var3);
      return var3;
   }

   public void save() {
      for (CgppvEZyyM var4 : this.levels) {
         var4.save();
      }
   }

   public void close() {
      for (CgppvEZyyM var4 : this.levels) {
         var4.moAExzMfyc();
      }
   }

   public long meMtgoGdwd() {
      try (Stream var1 = Files.walk(this.folder)) {
         return var1.filter(var0 -> Files.isRegularFile(var0)).mapToLong(var0 -> {
            try {
               return Files.size(var0);
            } catch (IOException var2) {
               return 0L;
            }
         }).sum();
      } catch (IOException var6) {
         return 0L;
      }
   }
}
