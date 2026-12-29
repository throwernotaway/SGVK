package mobius.sgvulkanite.p3812cd76;

import com.mojang.datafixers.DataFixer;
import com.mojang.serialization.Codec;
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
import mobius.seedgen.pc67daf3f.CTJRAejRhX;
import net.minecraft.SharedConstants;
import net.minecraft.core.Registry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.chunk.DataLayer;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.PalettedContainer;
import net.minecraft.world.level.chunk.PalettedContainerRO;
import net.minecraft.world.level.chunk.PalettedContainer.Strategy;
import net.minecraft.world.level.chunk.storage.ChunkSerializer;
import net.minecraft.world.level.chunk.storage.RegionFileVersion;
import org.jspecify.annotations.Nullable;

public final class CAZXXPDWcA {
   public static final int SECTOR = 4096;

   private CAZXXPDWcA() {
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

   public static void forEach(Path var0, BooleanSupplier var1, CAZXXPDWcA.NUSelepsFx var2, BiConsumer<String, Exception> var3) throws IOException {
      int[] var4 = regionOf(var0);
      if (var4 != null) {
         try (FileChannel var5 = FileChannel.open(var0, StandardOpenOption.READ)) {
            long var6 = var5.size();
            if (var6 < 8192L) {
               return;
            }

            ByteBuffer var8 = ByteBuffer.allocate(4096);
            mCrbpwtmXV(var5, var8, 0L);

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
                        mCrbpwtmXV(var5, var14, var9 * 4L);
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

   private static void mCrbpwtmXV(FileChannel var0, ByteBuffer var1, long var2) throws IOException {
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
         mCrbpwtmXV(var0, var10, var7);
         int var11 = var10.getInt();
         int var12 = var10.get() & 255;
         boolean var13 = (var12 & 128) != 0;
         RegionFileVersion var14 = RegionFileVersion.m_63756_(var12 & 127);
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
            mCrbpwtmXV(var0, var21, var7 + 5L);
            var15 = new ByteArrayInputStream(var21.array());
         }

         try (DataInputStream var22 = new DataInputStream(var14.m_63760_(var15))) {
            return NbtIo.m_128934_(var22, NbtAccounter.f_128917_);
         }
      } else {
         throw new IOException("chunk outside its region file");
      }
   }

   public static long inhabitedTicks(CompoundTag var0) {
      return var0.m_128441_("InhabitedTime") ? var0.m_128454_("InhabitedTime") : var0.m_128469_("Level").m_128454_("InhabitedTime");
   }

   public static CAZXXPDWcA.@Nullable NqqDwgJzit parse(
      CompoundTag var0, int var1, int var2, ResourceKey<Level> var3, String var4, DataFixer var5, LevelHeightAccessor var6, Registry<Biome> var7
   ) throws IOException {
      int var8 = SharedConstants.m_183709_().m_183476_().m_193006_();
      int var9 = NbtUtils.m_264487_(var0, -1);
      if (var9 < var8) {
         CompoundTag var10 = new CompoundTag();
         var10.m_128359_("dimension", var3.m_135782_().toString());
         var10.m_128359_("generator", var4);
         var0.m_128365_("__context", var10);
         var0 = DataFixTypes.CHUNK.m_264226_(var5, var0, var9, var8);
         var0.m_128473_("__context");
      }

      if (ChunkStatus.m_62397_(var0.m_128461_("Status")) != ChunkStatus.f_62326_) {
         return null;
      }

      if (var0.m_128451_("xPos") == var1 && var0.m_128451_("zPos") == var2) {
         Codec var24 = ChunkSerializer.m_188260_(var7);
         int var11 = var6.m_151560_();
         int var12 = var6.m_151559_();
         LevelChunkSection[] var13 = new LevelChunkSection[var12];
         DataLayer[] var14 = new DataLayer[var12];
         DataLayer[] var15 = new DataLayer[var12];
         boolean var16 = false;
         ListTag var17 = var0.m_128437_("sections", 10);

         for (int var18 = 0; var18 < var17.size(); var18++) {
            CompoundTag var19 = var17.m_128728_(var18);
            int var20 = var19.m_128445_("Y") - var11;
            if (var20 >= 0 && var20 < var12) {
               if (var19.m_128425_("block_states", 10)) {
                  PalettedContainer var21 = (PalettedContainer)ChunkSerializer.f_188227_
                     .parse(NbtOps.f_128958_, var19.m_128469_("block_states"))
                     .result()
                     .orElse(null);
                  Object var22 = var19.m_128425_("biomes", 10)
                     ? (PalettedContainerRO)var24.parse(NbtOps.f_128958_, var19.m_128469_("biomes")).result().orElse(null)
                     : null;
                  if (var21 != null) {
                     if (var22 == null) {
                        var22 = new PalettedContainer(var7.m_206115_(), var7.m_246971_(Biomes.f_48202_), Strategy.f_188138_);
                     }

                     LevelChunkSection var23 = CTJRAejRhX.muerrMcaRm(var21, var22);
                     if (!var23.m_188008_()) {
                        var13[var20] = var23;
                        var16 = true;
                     }
                  }
               }

               if (var19.m_128425_("SkyLight", 7)) {
                  var14[var20] = new DataLayer(var19.m_128463_("SkyLight"));
               }

               if (var19.m_128425_("BlockLight", 7)) {
                  var15[var20] = new DataLayer(var19.m_128463_("BlockLight"));
               }
            }
         }

         if (!var16) {
            return null;
         }

         int[] var25 = new int[256];

         for (int var26 = 0; var26 < 256; var26++) {
            var25[var26] = surface(var13, var11, var26 & 15, var26 >> 4);
         }

         if (!var0.m_128471_("isLightOn")) {
            for (int var27 = 0; var27 < var12; var27++) {
               DataLayer var28 = new DataLayer();
               int var29 = (var11 + var27) * 16;

               for (int var30 = 0; var30 < 256; var30++) {
                  for (int var31 = Math.max(0, var25[var30] - var29); var31 < 16; var31++) {
                     var28.m_62564_(var30 & 15, var31, var30 >> 4, 15);
                  }
               }

               var14[var27] = var28;
               var15[var27] = null;
            }
         }

         return new CAZXXPDWcA.NqqDwgJzit(var11, var13, var14, var15, var25);
      } else {
         throw new IOException("chunk saved at the wrong place");
      }
   }

   private static int surface(LevelChunkSection[] var0, int var1, int var2, int var3) {
      for (int var4 = var0.length - 1; var4 >= 0; var4--) {
         LevelChunkSection var5 = var0[var4];
         if (var5 != null) {
            for (int var6 = 15; var6 >= 0; var6--) {
               if (!var5.m_62982_(var2, var6, var3).m_60795_()) {
                  return (var1 + var4) * 16 + var6 + 1;
               }
            }
         }
      }

      return var1 * 16;
   }

   public interface NUSelepsFx {
      void visit(CompoundTag var1, int var2, int var3) throws IOException;
   }

   public record NqqDwgJzit(int minSection, LevelChunkSection[] sections, DataLayer[] sky, DataLayer[] block, int[] surface) {
   }
}
