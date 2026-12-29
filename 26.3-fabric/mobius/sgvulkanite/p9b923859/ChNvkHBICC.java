package mobius.sgvulkanite.p9b923859;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.List;
import java.util.function.LongPredicate;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.SodiumExtra;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.entity.BeaconBeamOwner;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BeaconBeamOwner.Section;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jspecify.annotations.Nullable;

public final class ChNvkHBICC {
   private final Long2ObjectMap<int[]> fpfsuIjKEk = new Long2ObjectOpenHashMap();
   private final @Nullable Path file;
   private boolean fumgswfVmZ;
   private int version;
   private static final int fVcbDrauJz = 2048;

   public ChNvkHBICC(@Nullable Path var1) {
      this.file = var1 == null ? null : var1.resolve("beacons.bin");
      this.mEXMchMIuT();
   }

   public int version() {
      return this.version;
   }

   public int count() {
      int var1 = 0;
      ObjectIterator var2 = this.fpfsuIjKEk.values().iterator();

      while (var2.hasNext()) {
         int[] var3 = (int[])var2.next();

         for (int var4 = 0; var4 < var3.length; var4 += 4 + var3[var4 + 3] * 2) {
            var1++;
         }
      }

      return var1;
   }

   public boolean mUUoAdEkuR() {
      return this.fpfsuIjKEk.isEmpty();
   }

   public void read(LevelChunk var1, boolean var2) {
      int[] var3 = null;
      int var4 = 0;

      for (BlockEntity var6 : var1.getBlockEntities().values()) {
         if (var6 instanceof BeaconBeamOwner var7) {
            List var8 = var7.getBeamSections();
            if (!var8.isEmpty()) {
               int var9 = var4 + 4 + var8.size() * 2;
               var3 = var3 == null ? new int[var9] : Arrays.copyOf(var3, var9);
               var3[var4++] = var6.getBlockPos().getX();
               var3[var4++] = var6.getBlockPos().getY();
               var3[var4++] = var6.getBlockPos().getZ();
               var3[var4++] = var8.size();

               for (Section var11 : var8) {
                  var3[var4++] = var11.getColor();
                  var3[var4++] = var11.getHeight();
               }
            }
         }
      }

      long var16 = var1.getPos().pack();
      if (!var2 || var3 != null) {
         int[] var17 = (int[])this.fpfsuIjKEk.get(var16);
         if (var3 == null ? var17 != null : !Arrays.equals(var3, var17)) {
            if (var3 == null) {
               this.fpfsuIjKEk.remove(var16);
            } else {
               this.fpfsuIjKEk.put(var16, var3);
            }

            this.fumgswfVmZ = true;
            this.version++;
         }
      }
   }

   public void mRjXJNknVy(double var1, double var3, LongPredicate var5, int var6, ChNvkHBICC.NbdUnVdkXr var7) {
      if (SodiumExtra.beaconBeams()) {
         boolean var8 = SodiumExtra.limitBeaconHeight();
         ObjectIterator var9 = this.fpfsuIjKEk.long2ObjectEntrySet().iterator();

         while (var9.hasNext()) {
            Entry var10 = (Entry)var9.next();
            int[] var11 = (int[])var10.getValue();
            boolean var12 = var5.test(var10.getLongKey());
            int var13 = 0;

            while (var13 < var11.length) {
               int var14 = var11[var13];
               int var15 = var11[var13 + 1];
               int var16 = var11[var13 + 2];
               int var17 = var11[var13 + 3];
               double var18 = var14 + 0.5 - var1;
               double var20 = var16 + 0.5 - var3;
               boolean var22 = var12 && var18 * var18 + var20 * var20 < 65536.0;
               int var23 = var15;

               for (int var24 = 0; var24 < var17; var24++) {
                  int var25 = var11[var13 + 4 + var24 * 2];
                  int var26 = var24 == var17 - 1 ? (var8 ? Math.max(1, var6 - var23) : 2048) : var11[var13 + 5 + var24 * 2];
                  if (!var22) {
                     var7.segment(var14, var23, var16, var26, var25);
                  }

                  var23 += var26;
               }

               var13 += 4 + var17 * 2;
            }
         }
      }
   }

   public void save() {
      if (this.file != null && this.fumgswfVmZ) {
         this.fumgswfVmZ = false;

         try {
            Files.createDirectories(this.file.getParent());
            Path var1 = this.file.resolveSibling("beacons.bin.tmp");

            try (DataOutputStream var2 = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(var1)))) {
               var2.writeInt(1);
               var2.writeInt(this.fpfsuIjKEk.size());
               ObjectIterator var3 = this.fpfsuIjKEk.long2ObjectEntrySet().iterator();

               while (var3.hasNext()) {
                  Entry var4 = (Entry)var3.next();
                  var2.writeLong(var4.getLongKey());
                  var2.writeInt(((int[])var4.getValue()).length);

                  for (int var8 : (int[])var4.getValue()) {
                     var2.writeInt(var8);
                  }
               }
            }

            Files.move(var1, this.file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (IOException var11) {
            SGVulkanite.LOGGER.warn("SGVulkanite could not save the beacon beams to {}: {}", this.file, var11.toString());
         }
      }
   }

   private void mEXMchMIuT() {
      if (this.file != null && Files.isRegularFile(this.file)) {
         try (DataInputStream var1 = new DataInputStream(new BufferedInputStream(Files.newInputStream(this.file)))) {
            if (var1.readInt() == 1) {
               int var2 = var1.readInt();

               for (int var3 = 0; var3 < var2; var3++) {
                  long var4 = var1.readLong();
                  int[] var6 = new int[var1.readInt()];

                  for (int var7 = 0; var7 < var6.length; var7++) {
                     var6[var7] = var1.readInt();
                  }

                  this.fpfsuIjKEk.put(var4, var6);
               }

               this.version++;
            }
         } catch (IOException | RuntimeException var10) {
            SGVulkanite.LOGGER.warn("SGVulkanite could not read the beacon beams in {}: {}", this.file, var10.toString());
            this.fpfsuIjKEk.clear();
         }
      }
   }

   public static long mgYYrpQnxG(int var0, int var1) {
      return ChunkPos.pack(var0, var1);
   }

   public interface NbdUnVdkXr {
      void segment(int var1, int var2, int var3, int var4, int var5);
   }
}
