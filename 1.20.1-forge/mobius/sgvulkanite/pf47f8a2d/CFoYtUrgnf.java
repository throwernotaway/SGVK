package mobius.sgvulkanite.pf47f8a2d;

import com.google.common.collect.UnmodifiableIterator;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import org.jspecify.annotations.Nullable;

public final class CFoYtUrgnf implements AutoCloseable {
   public static final String DATABASE = "DistantHorizons.sqlite";
   public static final int WIDTH = 64;
   private final CcqaHqwHIo db;
   private final int frskHuDHcA;
   private final Map<String, Integer> fGXaiMyicK = new HashMap<>();
   private final HolderGetter<Biome> biomes;
   private final Map<String, Optional<BlockState>> fgmubKNKix = new ConcurrentHashMap<>();
   private final Map<String, Optional<Holder<Biome>>> fkGggGdckU = new ConcurrentHashMap<>();
   private final Set<String> unknown = ConcurrentHashMap.newKeySet();

   private CFoYtUrgnf(CcqaHqwHIo var1, HolderGetter<Biome> var2) throws IOException {
      this.db = var1;
      this.biomes = var2;
      this.frskHuDHcA = var1.rootPage("FullData");
      List var3 = var1.columnNames("FullData");

      for (int var4 = 0; var4 < var3.size(); var4++) {
         this.fGXaiMyicK.put(((String)var3.get(var4)).toLowerCase(Locale.ROOT), var4);
      }

      for (String var7 : new String[]{"detaillevel", "posx", "posz", "miny", "data", "mapping", "columngenerationstep", "dataformatversion", "compressionmode"}) {
         if (!this.fGXaiMyicK.containsKey(var7)) {
            throw new IOException("the dh database has no " + var7 + " column (unknown DH version)");
         }
      }
   }

   public static CFoYtUrgnf open(Path var0, HolderGetter<Biome> var1) throws IOException {
      CcqaHqwHIo var2 = CcqaHqwHIo.open(var0);

      try {
         return new CFoYtUrgnf(var2, var1);
      } catch (IOException | RuntimeException var4) {
         var2.close();
         throw var4;
      }
   }

   public static @Nullable Path inWorld(Path var0, ResourceKey<Level> var1) {
      ResourceLocation var2 = var1.m_135782_();
      ArrayList var3 = new ArrayList();
      var3.add(var0.resolve("dimensions").resolve(var2.m_135827_()).resolve(var2.m_135815_()));
      if (var1 == Level.f_46428_) {
         var3.add(var0);
      } else if (var1 == Level.f_46429_) {
         var3.add(var0.resolve("DIM-1"));
      } else if (var1 == Level.f_46430_) {
         var3.add(var0.resolve("DIM1"));
      }

      for (Path var5 : var3) {
         Path var6 = var5.resolve("data").resolve("DistantHorizons.sqlite");
         if (Files.isRegularFile(var6)) {
            return var6;
         }
      }

      return null;
   }

   public static Map<String, Path> servers(Path var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      Path var2 = var0.resolve("Distant_Horizons_server_data");
      if (Files.isDirectory(var2)) {
         try (Stream var3 = Files.list(var2)) {
            var3.filter(var0x -> Files.isDirectory(var0x)).sorted().forEach(var1x -> var1.put(mUmDtpBBOC(var1x.getFileName().toString()), var1x));
         } catch (IOException var8) {
         }
      }

      return var1;
   }

   public static @Nullable Path inServer(Path var0, ResourceKey<Level> var1) {
      ResourceLocation var2 = var1.m_135782_();
      Path var3 = var0.resolve(var2.m_135827_() + "@@" + var2.m_135815_()).resolve("DistantHorizons.sqlite");
      return Files.isRegularFile(var3) ? var3 : null;
   }

   private static String mUmDtpBBOC(String var0) {
      try {
         return URLDecoder.decode(var0.replace("+", "%2B"), StandardCharsets.UTF_8);
      } catch (IllegalArgumentException var2) {
         return var0;
      }
   }

   public List<CFoYtUrgnf.NIoYKVbKjA> fullDetail() throws IOException {
      int var1 = this.fGXaiMyicK.get("detaillevel");
      int var2 = this.fGXaiMyicK.get("posx");
      int var3 = this.fGXaiMyicK.get("posz");
      int var4 = Math.max(var1, Math.max(var2, var3)) + 1;
      ArrayList var5 = new ArrayList();
      this.db.rows(this.frskHuDHcA, var6 -> {
         List var7 = this.db.columns(var6, var4);
         if (var7.get(var1) instanceof Long var8 && var8 == 0L && var7.get(var2) instanceof Long var9 && var7.get(var3) instanceof Long var10) {
            var5.add(new CFoYtUrgnf.NIoYKVbKjA(var6.rowid(), (int)var9.longValue(), (int)var10.longValue()));
         }

         return true;
      });
      return var5;
   }

   public CFoYtUrgnf.@Nullable NDpvxYNxMr read(CFoYtUrgnf.NIoYKVbKjA var1) throws IOException {
      CcqaHqwHIo.NkzIBfOkqE var2 = this.db.find(this.frskHuDHcA, var1.rowid());
      if (var2 == null) {
         return null;
      }

      List var3 = this.db.columns(var2, this.fGXaiMyicK.size());
      int var4 = (int)number(var3.get(this.fGXaiMyicK.get("dataformatversion")), 1L);
      int var5 = (int)number(var3.get(this.fGXaiMyicK.get("compressionmode")), 0L);
      int var6 = (int)number(var3.get(this.fGXaiMyicK.get("miny")), 0L);
      long[][] var7 = new long[4096][];
      if (var4 == 1) {
         mYLgpTEAqe(decompress(this.blob(var3, "data"), var5), var7);
      } else {
         if (var4 != 2) {
            throw new IOException("dh data format " + var4);
         }

         mPFFYXNHxb(decompress(this.blob(var3, "data"), var5), var7, 1, 63, 1, 63);
         this.mRRTIpKCgB(var3, "northadjdata", var5, var7, 0, 64, 0, 1);
         this.mRRTIpKCgB(var3, "southadjdata", var5, var7, 0, 64, 63, 64);
         this.mRRTIpKCgB(var3, "eastadjdata", var5, var7, 63, 64, 0, 64);
         this.mRRTIpKCgB(var3, "westadjdata", var5, var7, 0, 1, 0, 64);
      }

      byte[] var8 = new byte[4096];
      byte[] var9 = this.blob(var3, "columngenerationstep");
      if (var9 != null) {
         byte[] var10 = decompress(var9, var5);
         System.arraycopy(var10, 0, var8, 0, Math.min(var10.length, var8.length));
      }

      List var18 = mRBmydKaUk(decompress(this.blob(var3, "mapping"), var5));
      Holder[] var11 = new Holder[var18.size()];
      BlockState[] var12 = new BlockState[var18.size()];

      for (int var13 = 0; var13 < var18.size(); var13++) {
         String var14 = (String)var18.get(var13);
         int var15 = var14.indexOf("_DH-BSW_");
         String var16 = var15 < 0 ? "" : var14.substring(0, var15);
         String var17 = var15 < 0 ? var14 : var14.substring(var15 + "_DH-BSW_".length());
         var11[var13] = this.biome(var16);
         var12[var13] = this.state(var17);
      }

      return new CFoYtUrgnf.NDpvxYNxMr(var1.x(), var1.z(), var6, var7, var8, var12, var11);
   }

   private void mRRTIpKCgB(List<Object> var1, String var2, int var3, long[][] var4, int var5, int var6, int var7, int var8) throws IOException {
      Integer var9 = this.fGXaiMyicK.get(var2);
      if (var9 != null && var1.get(var9) instanceof byte[] var10 && var10.length != 0) {
         mPFFYXNHxb(decompress(var10, var3), var4, var5, var6, var7, var8);
      }
   }

   private @Nullable byte[] blob(List<Object> var1, String var2) {
      Integer var3 = this.fGXaiMyicK.get(var2);
      return var3 != null && var1.get(var3) instanceof byte[] var4 ? var4 : null;
   }

   private static long number(@Nullable Object var0, long var1) {
      return var0 instanceof Long var3 ? var3 : var1;
   }

   private static void mYLgpTEAqe(byte[] var0, long[][] var1) throws IOException {
      DataInputStream var2 = new DataInputStream(new ByteArrayInputStream(var0));

      for (int var3 = 0; var3 < 4096; var3++) {
         short var4 = var2.readShort();
         if (var4 < 0) {
            throw new IOException("dh column length " + var4);
         }

         long[] var5 = new long[var4];

         for (int var6 = 0; var6 < var4; var6++) {
            var5[var6] = var2.readLong();
         }

         var1[var3] = var4 == 0 ? null : var5;
      }
   }

   private static void mPFFYXNHxb(byte[] var0, long[][] var1, int var2, int var3, int var4, int var5) throws IOException {
      CFoYtUrgnf.NuYAxAlrCl var6 = new CFoYtUrgnf.NuYAxAlrCl(var0);

      for (int var7 = var2; var7 < var3; var7++) {
         for (int var8 = var4; var8 < var5; var8++) {
            int var9 = var6.mYWIJMhdIS();
            if (var9 < 0 || var9 > 65536) {
               throw new IOException("dh column length " + var9);
            }

            var1[var7 * 64 + var8] = new long[var9];
         }
      }

      for (int var16 = var2; var16 < var3; var16++) {
         for (int var19 = var4; var19 < var5; var19++) {
            long[] var23 = var1[var16 * 64 + var19];

            for (int var10 = 0; var10 < var23.length; var10++) {
               int var11 = var6.mYWIJMhdIS();
               var23[var10] = var11 >>> 2 & 2147483647L | (long)(var11 & 1) << 44 | (long)(var11 & 2) << 60;
            }
         }
      }

      for (int var17 = var2; var17 < var3; var17++) {
         for (int var20 = var4; var20 < var5; var20++) {
            long[] var24 = var1[var17 * 64 + var20];

            for (int var27 = 0; var27 < var24.length; var27++) {
               var24[var27] = var24[var27] & -17587891077121L | (var6.mYWIJMhdIS() & 4095L) << 32;
            }
         }
      }

      int var18 = 0;

      for (int var21 = var2; var21 < var3; var21++) {
         for (int var25 = var4; var25 < var5; var25++) {
            long[] var28 = var1[var21 * 64 + var25];

            for (int var30 = 0; var30 < var28.length; var30++) {
               int var12 = 0;
               if ((var28[var30] >>> 44 & 4095L) != 0L) {
                  int var13 = var6.mYWIJMhdIS();
                  var12 = var13 >>> 1 ^ -(var13 & 1);
               }

               int var33 = var18 - height(var28[var30]) + var12;
               var28[var30] = var28[var30] & -72040001851883521L | (var33 & 4095L) << 44;
               var18 = var33;
            }
         }
      }

      for (int var22 = var2; var22 < var3; var22++) {
         for (int var26 = var4; var26 < var5; var26++) {
            long[] var29 = var1[var22 * 64 + var26];

            for (int var31 = 0; var31 < var29.length; var31++) {
               boolean var32 = (var29[var31] >>> 60 & 15L) != 0L;
               int var34 = 0;
               int var14 = 0;
               if (var32) {
                  int var15 = var6.mPNnObELRc();
                  var34 = var15 & 15;
                  var14 = var15 >> 4 & 15;
               }

               var29[var31] = var29[var31] & 72057594037927935L | (long)var34 << 56 | (long)var14 << 60;
            }

            if (var29.length == 0) {
               var1[var22 * 64 + var26] = null;
            }
         }
      }
   }

   public static int id(long var0) {
      return (int)(var0 & 2147483647L);
   }

   public static int height(long var0) {
      return (int)(var0 >>> 32 & 4095L);
   }

   public static int bottom(long var0) {
      return (int)(var0 >>> 44 & 4095L);
   }

   public static int sky(long var0) {
      return (int)(var0 >>> 56 & 15L);
   }

   public static int block(long var0) {
      return (int)(var0 >>> 60 & 15L);
   }

   private static List<String> mRBmydKaUk(byte[] var0) throws IOException {
      DataInputStream var1 = new DataInputStream(new ByteArrayInputStream(var0));
      int var2 = var1.readInt();
      if (var2 >= 0 && var2 <= 1048576) {
         ArrayList var3 = new ArrayList(var2);

         for (int var4 = 0; var4 < var2; var4++) {
            int var5 = var1.readUnsignedShort();
            byte[] var6 = new byte[var5];
            var1.readFully(var6);
            char[] var7 = new char[var5];

            for (int var8 = 0; var8 < var5; var8++) {
               var7[var8] = (char)(var6[var8] & 0xFF);
            }

            var3.add(new String(var7));
         }

         return var3;
      } else {
         throw new IOException("dh id count " + var2);
      }
   }

   static byte[] decompress(@Nullable byte[] var0, int var1) throws IOException {
      if (var0 == null) {
         throw new IOException("dh row w/o data");
      }

      return switch (var1) {
         case 0 -> var0;
         case 1 -> CmEitUntEO.mJGTRDMskS(var0);
         case 2, 4 -> CVeFACpZue.decompress(var0);
         case 3 -> CGTKNSMZLl.meNTsAuXZd(var0);
         default -> throw new IOException("dh compression mode " + var1);
      };
   }

   @Nullable BlockState state(String var1) {
      return !var1.equals("AIR") && !var1.isEmpty() ? this.fgmubKNKix.computeIfAbsent(var1, var1x -> {
         int var2 = var1x.indexOf("_STATE_");
         String var3 = var2 < 0 ? var1x : var1x.substring(0, var2);
         String var4 = var2 < 0 ? null : var1x.substring(var2 + "_STATE_".length());
         ResourceLocation var5 = ResourceLocation.m_135820_(var3);
         Block var6 = var5 == null ? null : (Block)BuiltInRegistries.f_256975_.m_6612_(var5).orElse(null);
         if (var6 == null) {
            this.unknown.add(var3);
            return Optional.empty();
         }

         BlockState var7 = var6.m_49966_();
         if (var4 != null && !var4.isEmpty()) {
            UnmodifiableIterator var8 = var6.m_49965_().m_61056_().iterator();

            while (var8.hasNext()) {
               BlockState var9 = (BlockState)var8.next();
               if (mfmIQbJzsK(var9).equalsIgnoreCase(var4)) {
                  var7 = var9;
                  break;
               }
            }
         }

         return var7.m_60795_() ? Optional.empty() : Optional.of(var7);
      }).orElse(null) : null;
   }

   private static String mfmIQbJzsK(BlockState var0) {
      ArrayList var1 = new ArrayList(var0.m_61147_());
      var1.sort((var0x, var1x) -> var0x.m_61708_().compareTo(var1x.m_61708_()));
      StringBuilder var2 = new StringBuilder();

      for (Property var4 : var1) {
         var2.append('{').append(var4.m_61708_()).append(':').append(var0.m_61143_(var4).toString()).append('}');
      }

      return var2.toString();
   }

   @Nullable Holder<Biome> biome(String var1) {
      return !var1.isEmpty() && !var1.equals("EMPTY") ? this.fkGggGdckU.computeIfAbsent(var1, var1x -> {
         ResourceLocation var2 = ResourceLocation.m_135820_(var1x);
         return var2 == null ? Optional.empty() : this.biomes.m_254902_(ResourceKey.m_135785_(Registries.f_256952_, var2)).map(var0 -> (Holder<Biome>)var0);
      }).orElse(null) : null;
   }

   public Set<String> unknownBlocks() {
      return this.unknown;
   }

   @Override
   public void close() throws IOException {
      this.db.close();
   }

   public record NDpvxYNxMr(int x, int z, int minY, long[][] columns, byte[] steps, @Nullable BlockState[] states, @Nullable Holder<Biome>[] biomes) {
      public int blockX() {
         return this.x * 64;
      }

      public int blockZ() {
         return this.z * 64;
      }
   }

   public record NIoYKVbKjA(long rowid, int x, int z) {
   }

   private static final class NuYAxAlrCl {
      private final byte[] data;
      private int fgPAOZwUSi;

      NuYAxAlrCl(byte[] var1) {
         this.data = var1;
      }

      int mPNnObELRc() throws EOFException {
         if (this.fgPAOZwUSi >= this.data.length) {
            throw new EOFException("dh data ended early");
         } else {
            return this.data[this.fgPAOZwUSi++] & 0xFF;
         }
      }

      int mYWIJMhdIS() throws IOException {
         int var1 = 0;

         for (byte var2 = 0; var2 < 32; var2 += 7) {
            int var3 = this.mPNnObELRc();
            var1 |= (var3 & 127) << var2;
            if ((var3 & 128) == 0) {
               return var1;
            }
         }

         throw new IOException("dh varint too long");
      }
   }
}
