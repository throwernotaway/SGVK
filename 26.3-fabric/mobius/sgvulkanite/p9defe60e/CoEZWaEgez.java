package mobius.sgvulkanite.p9defe60e;

import com.mojang.datafixers.DataFixer;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import net.minecraft.SharedConstants;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.chunk.DataLayer;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.PalettedContainerFactory;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.chunk.storage.RegionFileVersion;
import net.minecraft.world.level.chunk.storage.SerializableChunkData;
import net.minecraft.world.level.chunk.storage.SimpleRegionStorage;
import net.minecraft.world.level.chunk.storage.SerializableChunkData.SectionData;
import org.jspecify.annotations.Nullable;

public final class CoEZWaEgez {
   public static final int SECTOR = 4096;

   private CoEZWaEgez() {
   }

   public static int @Nullable [] regionOf(Path var0) {
      String[] var1 = var0.getFileName().toString().split("\\.");
      if (var1.length == 4 && var1[0].equals("r") && var1[3].equals("mca")) {
         try {
            return new int[]{Integer.parseInt(var1[1]), Integer.parseInt(var1[2])};
         } catch (NumberFormatException var3) {
            return null;
         }
      } else {
         return null;
      }
   }

   public static void forEach(Path var0, BooleanSupplier var1, CoEZWaEgez.NsAMALRGMO var2, BiConsumer<String, Exception> var3) throws IOException {
      int[] var4 = regionOf(var0);
      if (var4 != null) {
         try (FileChannel var5 = FileChannel.open(var0, StandardOpenOption.READ)) {
            long var6 = var5.size();
            if (var6 < 8192L) {
               return;
            }

            ByteBuffer var8 = ByteBuffer.allocate(4096);
            mIshMSRnLc(var5, var8, 0L);

            for (int var9 = 0; var9 < 1024 && !var1.getAsBoolean(); var9++) {
               int var10 = var8.getInt(var9 * 4);
               if (var10 != 0) {
                  int var11 = var4[0] * 32 + (var9 & 31);
                  int var12 = var4[1] * 32 + (var9 >> 5);

                  try {
                     try {
                        var2.visit(read(var5, var6, var0, var10, var11, var12), var11, var12);
                     } catch (IOException | RuntimeException var17) {
                        ByteBuffer var14 = ByteBuffer.allocate(4);
                        mIshMSRnLc(var5, var14, var9 * 4L);
                        int var15 = var14.getInt();
                        if (var15 == var10 || var15 == 0) {
                           throw var17;
                        }

                        var2.visit(read(var5, var5.size(), var0, var15, var11, var12), var11, var12);
                     }
                  } catch (IOException | RuntimeException var18) {
                     var3.accept(var11 + " " + var12 + " in " + var0.getFileName(), var18);
                  }
               }
            }
         }
      }
   }

   private static void mIshMSRnLc(FileChannel var0, ByteBuffer var1, long var2) throws IOException {
      while (var1.hasRemaining()) {
         if (var0.read(var1, var2 + var1.position()) < 0) {
            throw new IOException("region file ends early");
         }
      }

      var1.flip();
   }

   private static CompoundTag read(FileChannel var0, long var1, Path var3, int var4, int var5, int var6) throws IOException {
      long var7 = (var4 >>> 8) * 4096L;
      int var9 = var4 & 0xFF;
      if (var7 >= 8192L && var7 + 5L <= var1 && var9 != 0) {
         ByteBuffer var10 = ByteBuffer.allocate(5);
         mIshMSRnLc(var0, var10, var7);
         int var11 = var10.getInt();
         int var12 = var10.get() & 255;
         boolean var13 = (var12 & 128) != 0;
         RegionFileVersion var14 = RegionFileVersion.fromId(var12 & 127);
         if (var14 == null) {
            throw new IOException("chunk compression " + (var12 & 127) + " unknown");
         }

         InputStream var15;
         if (var13) {
            Path var16 = var3.resolveSibling("c." + var5 + "." + var6 + ".mcc");
            if (!Files.isRegularFile(var16)) {
               throw new IOException("chunk file " + var16.getFileName() + " missing");
            }

            var15 = Files.newInputStream(var16);
         } else {
            if (var11 <= 1 || var7 + 4L + var11 > var1 || var11 > var9 * 4096) {
               throw new IOException("chunk length " + var11 + " doesnt fit");
            }

            ByteBuffer var21 = ByteBuffer.allocate(var11 - 1);
            mIshMSRnLc(var0, var21, var7 + 5L);
            var15 = new ByteArrayInputStream(var21.array());
         }

         try (DataInputStream var22 = new DataInputStream(var14.wrap(var15))) {
            return NbtIo.read(var22, NbtAccounter.unlimitedHeap());
         }
      } else {
         throw new IOException("chunk outside its region file");
      }
   }

   public static long inhabitedTicks(CompoundTag var0) {
      return var0.contains("InhabitedTime") ? var0.getLongOr("InhabitedTime", 0L) : var0.getCompoundOrEmpty("Level").getLongOr("InhabitedTime", 0L);
   }

   public static CoEZWaEgez.@Nullable NZBmVXEbfx parse(
      CompoundTag var0, int var1, int var2, ResourceKey<Level> var3, String var4, DataFixer var5, LevelHeightAccessor var6, PalettedContainerFactory var7
   ) throws IOException {
      int var8 = SharedConstants.getCurrentVersion().dataVersion().version();
      int var9 = NbtUtils.getDataVersion(var0, -1);
      if (var9 < var8) {
         CompoundTag var10 = new CompoundTag();
         var10.putString("dimension", var3.identifier().toString());
         var10.putString("generator", var4);
         SimpleRegionStorage.injectDatafixingContext(var0, var10);
         var0 = DataFixTypes.CHUNK.update(var5, var0, var9, var8);
         var0.remove("__context");
      }

      if (SerializableChunkData.getChunkStatusFromTag(var0) != ChunkStatus.FULL) {
         return null;
      }

      SerializableChunkData var23 = SerializableChunkData.parse(var6, var7, var0);
      if (var23.chunkPos().x() == var1 && var23.chunkPos().z() == var2) {
         int var11 = var6.getMinSectionY();
         int var12 = var6.getSectionsCount();
         LevelChunkSection[] var13 = new LevelChunkSection[var12];
         DataLayer[] var14 = new DataLayer[var12];
         DataLayer[] var15 = new DataLayer[var12];
         boolean var16 = false;

         for (SectionData var18 : var23.sectionData()) {
            int var19 = var18.y() - var11;
            if (var19 >= 0 && var19 < var12) {
               if (var18.chunkSection() != null && !var18.chunkSection().hasOnlyAir()) {
                  var13[var19] = var18.chunkSection();
                  var16 = true;
               }

               var14[var19] = var18.skyLight();
               var15[var19] = var18.blockLight();
            }
         }

         if (!var16) {
            return null;
         }

         int[] var24 = new int[256];

         for (int var25 = 0; var25 < 256; var25++) {
            var24[var25] = surface(var13, var11, var25 & 15, var25 >> 4);
         }

         if (!var23.lightCorrect()) {
            for (int var26 = 0; var26 < var12; var26++) {
               DataLayer var27 = new DataLayer();
               int var20 = (var11 + var26) * 16;

               for (int var21 = 0; var21 < 256; var21++) {
                  for (int var22 = Math.max(0, var24[var21] - var20); var22 < 16; var22++) {
                     var27.set(var21 & 15, var22, var21 >> 4, 15);
                  }
               }

               var14[var26] = var27;
               var15[var26] = null;
            }
         }

         return new CoEZWaEgez.NZBmVXEbfx(var11, var13, var14, var15, var24);
      } else {
         throw new IOException("chunk saved at the wrong place");
      }
   }

   private static int surface(LevelChunkSection[] var0, int var1, int var2, int var3) {
      for (int var4 = var0.length - 1; var4 >= 0; var4--) {
         LevelChunkSection var5 = var0[var4];
         if (var5 != null) {
            for (int var6 = 15; var6 >= 0; var6--) {
               if (!var5.getBlockState(var2, var6, var3).isAir()) {
                  return (var1 + var4) * 16 + var6 + 1;
               }
            }
         }
      }

      return var1 * 16;
   }

   public record NZBmVXEbfx(int minSection, LevelChunkSection[] sections, DataLayer[] sky, DataLayer[] block, int[] surface) {
   }

   public interface NsAMALRGMO {
      void visit(CompoundTag var1, int var2, int var3) throws IOException;
   }
}
