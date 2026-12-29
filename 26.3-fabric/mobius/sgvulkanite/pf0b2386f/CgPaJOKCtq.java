package mobius.sgvulkanite.pf0b2386f;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import mobius.sgvulkanite.p9defe60e.CMgnelgVHr;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public final class CgPaJOKCtq extends CvzwRtBnYg {
   private final Path base;
   private final Path fNAKpmkbLI;
   private final Path fvWvAqBrnE;
   private final HolderGetter<Biome> fThkqBMmNN;
   private int fXXyeRSZpT;
   private static final int faVrNFFItv = 48;

   public CgPaJOKCtq(String var1, Path var2, Path var3, Path var4, @Nullable Path var5, CMgnelgVHr var6, HolderGetter<Biome> var7, int var8, int var9) {
      super(var1, var6, var8, var9, var5);
      this.base = var2;
      this.fNAKpmkbLI = var3;
      this.fvWvAqBrnE = var4;
      this.fThkqBMmNN = var7;
   }

   @Override
   protected String reading() {
      return "reading voxys lods";
   }

   @Override
   public String status() {
      return super.status() + (this.fXXyeRSZpT > 0 ? ", " + this.fXXyeRSZpT + " unknown blocks as air" : "");
   }

   @Override
   protected void work() throws IOException {
      try (CrYUQCIKGh var1 = CrYUQCIKGh.open(this.base, this.fNAKpmkbLI)) {
         var1.readMappings(this.fThkqBMmNN);
         this.fXXyeRSZpT = var1.unknownStates();
         this.total = Math.max(1L, var1.bytes());
         LongArrayList var2 = new LongArrayList();
         IntArrayList var3 = new IntArrayList();
         LongArrayList var4 = new LongArrayList();
         int var5 = Math.floorDiv(this.minY, 32);
         int var6 = Math.floorDiv(this.maxY - 1, 32);
         Files.createDirectories(this.fvWvAqBrnE.getParent());

         try (FileChannel var7 = FileChannel.open(
               this.fvWvAqBrnE,
               StandardOpenOption.CREATE,
               StandardOpenOption.TRUNCATE_EXISTING,
               StandardOpenOption.READ,
               StandardOpenOption.WRITE,
               StandardOpenOption.DELETE_ON_CLOSE
            )) {
            long[] var8 = new long[]{0L};
            LongOpenHashSet var9 = new LongOpenHashSet();
            LongArrayList var10 = new LongArrayList();
            IntArrayList var11 = new IntArrayList();
            LongArrayList var12 = new LongArrayList();
            int var13 = Math.floorDiv(this.centerX(), 32);
            int var14 = Math.floorDiv(this.centerZ(), 32);
            boolean var15 = var1.sectionsIn(var13 - 48, var14 - 48, var13 + 48, var14 + 48, var5, var6, (var6x, var7x, var8x, var9x) -> {
               var10.add(var8[0]);
               var11.add(var9x.length);
               var12.add(mggYqnDgII(var6x, var7x, var8x));
               ByteBuffer var10x = ByteBuffer.wrap(var9x);

               while (var10x.hasRemaining()) {
                  var8[0] += var7.write(var10x, var8[0]);
               }

               return !this.cancelled;
            });
            if (var15 && !var12.isEmpty() && !this.cancelled) {
               for (int var16 = 0; var16 < var12.size(); var16++) {
                  var9.add(var12.getLong(var16) & -65536L);
               }

               this.moXBFfwRAA(var1, var7, var10, var11, var12, var5, var6);
               this.phase = CvzwRtBnYg.Phase.READING;
            }

            this.done = 0L;
            this.total = Math.max(1L, var1.bytes());
            var1.sections((var9x, var10x, var11x, var12x) -> {
               if (this.cancelled) {
                  return false;
               }

               if (var10x >= var5 && var10x <= var6 && (var9.isEmpty() || !var9.contains(mggYqnDgII(var9x, var10x, var11x) & -65536L))) {
                  var2.add(var8[0]);
                  var3.add(var12x.length);
                  var4.add(mggYqnDgII(var9x, var10x, var11x));
                  ByteBuffer var13x = ByteBuffer.wrap(var12x);

                  while (var13x.hasRemaining()) {
                     var8[0] += var7.write(var13x, var8[0]);
                  }

                  return true;
               } else {
                  return true;
               }
            }, var1x -> this.done += var1x);
            if (!this.cancelled) {
               this.moXBFfwRAA(var1, var7, var2, var3, var4, var5, var6);
            }
         }

         this.skipped.addAndGet(var1.damaged());
      } finally {
         Files.deleteIfExists(this.fvWvAqBrnE);
      }
   }

   private static long mggYqnDgII(int var0, int var1, int var2) {
      return (long)(var0 & 16777215) << 40 | (long)(var2 & 16777215) << 16 | (var1 & 0xFF) << 8;
   }

   private void moXBFfwRAA(CrYUQCIKGh var1, FileChannel var2, LongArrayList var3, IntArrayList var4, LongArrayList var5, int var6, int var7) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Assertion failed: Var types not processed! Is the graph broken?
      //   at org.jetbrains.java.decompiler.modules.decompiler.ValidationHelper.assertTrue(ValidationHelper.java:510)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:792)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:723)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:723)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:723)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:723)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:723)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:723)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:723)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:723)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:723)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:652)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.setVarDefinitions(VarDefinitionHelper.java:246)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarDefinitions(VarProcessor.java:53)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:458)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getstatic mobius/sgvulkanite/pf0b2386f/CvzwRtBnYg$Phase.BUILDING Lmobius/sgvulkanite/pf0b2386f/CvzwRtBnYg$Phase;
      // 004: putfield mobius/sgvulkanite/pf0b2386f/CgPaJOKCtq.phase Lmobius/sgvulkanite/pf0b2386f/CvzwRtBnYg$Phase;
      // 007: aload 5
      // 009: invokevirtual it/unimi/dsi/fastutil/longs/LongArrayList.size ()I
      // 00c: istore 8
      // 00e: iload 8
      // 010: newarray 10
      // 012: astore 9
      // 014: bipush 0
      // 015: istore 10
      // 017: iload 10
      // 019: iload 8
      // 01b: if_icmpge 02b
      // 01e: aload 9
      // 020: iload 10
      // 022: iload 10
      // 024: iastore
      // 025: iinc 10 1
      // 028: goto 017
      // 02b: aload 9
      // 02d: aload 0
      // 02e: aload 5
      // 030: invokedynamic compare (Lmobius/sgvulkanite/pf0b2386f/CgPaJOKCtq;Lit/unimi/dsi/fastutil/longs/LongArrayList;)Lit/unimi/dsi/fastutil/ints/IntComparator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (II)I, mobius/sgvulkanite/pf0b2386f/CgPaJOKCtq.mdjaWuhCvw (Lit/unimi/dsi/fastutil/longs/LongArrayList;II)I, (II)I ]
      // 035: invokestatic it/unimi/dsi/fastutil/ints/IntArrays.quickSort ([ILit/unimi/dsi/fastutil/ints/IntComparator;)V
      // 038: aload 0
      // 039: lconst_0
      // 03a: putfield mobius/sgvulkanite/pf0b2386f/CgPaJOKCtq.done J
      // 03d: aload 0
      // 03e: bipush 1
      // 03f: iload 8
      // 041: invokestatic java/lang/Math.max (II)I
      // 044: i2l
      // 045: putfield mobius/sgvulkanite/pf0b2386f/CgPaJOKCtq.total J
      // 048: ldc "SGVulkanite voxy import worker"
      // 04a: invokestatic mobius/sgvulkanite/pf0b2386f/CgPaJOKCtq.pool (Ljava/lang/String;)Ljava/util/concurrent/ForkJoinPool;
      // 04d: astore 10
      // 04f: new java/util/concurrent/atomic/AtomicLong
      // 052: dup
      // 053: invokespecial java/util/concurrent/atomic/AtomicLong.<init> ()V
      // 056: astore 11
      // 058: bipush 0
      // 059: istore 12
      // 05b: iload 12
      // 05d: iload 8
      // 05f: if_icmpge 148
      // 062: aload 0
      // 063: getfield mobius/sgvulkanite/pf0b2386f/CgPaJOKCtq.cancelled Z
      // 066: ifne 148
      // 069: aload 5
      // 06b: aload 9
      // 06d: iload 12
      // 06f: iaload
      // 070: invokevirtual it/unimi/dsi/fastutil/longs/LongArrayList.getLong (I)J
      // 073: invokestatic mobius/sgvulkanite/pf0b2386f/CgPaJOKCtq.mQvIrDLxtH (J)J
      // 076: lstore 13
      // 078: new java/util/ArrayList
      // 07b: dup
      // 07c: invokespecial java/util/ArrayList.<init> ()V
      // 07f: astore 15
      // 081: iload 12
      // 083: iload 8
      // 085: if_icmpge 0e8
      // 088: aload 5
      // 08a: aload 9
      // 08c: iload 12
      // 08e: iaload
      // 08f: invokevirtual it/unimi/dsi/fastutil/longs/LongArrayList.getLong (I)J
      // 092: invokestatic mobius/sgvulkanite/pf0b2386f/CgPaJOKCtq.mQvIrDLxtH (J)J
      // 095: lload 13
      // 097: lcmp
      // 098: ifne 0e8
      // 09b: iload 12
      // 09d: istore 16
      // 09f: aload 5
      // 0a1: aload 9
      // 0a3: iload 12
      // 0a5: iaload
      // 0a6: invokevirtual it/unimi/dsi/fastutil/longs/LongArrayList.getLong (I)J
      // 0a9: ldc2_w -65536
      // 0ac: land
      // 0ad: lstore 17
      // 0af: iload 12
      // 0b1: iload 8
      // 0b3: if_icmpge 0d0
      // 0b6: aload 5
      // 0b8: aload 9
      // 0ba: iload 12
      // 0bc: iaload
      // 0bd: invokevirtual it/unimi/dsi/fastutil/longs/LongArrayList.getLong (I)J
      // 0c0: ldc2_w -65536
      // 0c3: land
      // 0c4: lload 17
      // 0c6: lcmp
      // 0c7: ifne 0d0
      // 0ca: iinc 12 1
      // 0cd: goto 0af
      // 0d0: aload 15
      // 0d2: bipush 2
      // 0d3: newarray 10
      // 0d5: dup
      // 0d6: bipush 0
      // 0d7: iload 16
      // 0d9: iastore
      // 0da: dup
      // 0db: bipush 1
      // 0dc: iload 12
      // 0de: iastore
      // 0df: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0e4: pop
      // 0e5: goto 081
      // 0e8: aload 10
      // 0ea: aload 0
      // 0eb: aload 15
      // 0ed: aload 1
      // 0ee: aload 2
      // 0ef: aload 3
      // 0f0: aload 4
      // 0f2: aload 5
      // 0f4: aload 9
      // 0f6: iload 6
      // 0f8: iload 7
      // 0fa: aload 11
      // 0fc: invokedynamic run (Lmobius/sgvulkanite/pf0b2386f/CgPaJOKCtq;Ljava/util/List;Lmobius/sgvulkanite/pf0b2386f/CrYUQCIKGh;Ljava/nio/channels/FileChannel;Lit/unimi/dsi/fastutil/longs/LongArrayList;Lit/unimi/dsi/fastutil/ints/IntArrayList;Lit/unimi/dsi/fastutil/longs/LongArrayList;[IIILjava/util/concurrent/atomic/AtomicLong;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, mobius/sgvulkanite/pf0b2386f/CgPaJOKCtq.mDFsATbmve (Ljava/util/List;Lmobius/sgvulkanite/pf0b2386f/CrYUQCIKGh;Ljava/nio/channels/FileChannel;Lit/unimi/dsi/fastutil/longs/LongArrayList;Lit/unimi/dsi/fastutil/ints/IntArrayList;Lit/unimi/dsi/fastutil/longs/LongArrayList;[IIILjava/util/concurrent/atomic/AtomicLong;)V, ()V ]
      // 101: invokevirtual java/util/concurrent/ForkJoinPool.submit (Ljava/lang/Runnable;)Ljava/util/concurrent/ForkJoinTask;
      // 104: invokevirtual java/util/concurrent/ForkJoinTask.get ()Ljava/lang/Object;
      // 107: pop
      // 108: goto 145
      // 10b: astore 16
      // 10d: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 110: invokevirtual java/lang/Thread.interrupt ()V
      // 113: aload 0
      // 114: bipush 1
      // 115: putfield mobius/sgvulkanite/pf0b2386f/CgPaJOKCtq.cancelled Z
      // 118: goto 145
      // 11b: astore 16
      // 11d: aload 16
      // 11f: invokevirtual java/util/concurrent/ExecutionException.getCause ()Ljava/lang/Throwable;
      // 122: astore 17
      // 124: aload 17
      // 126: instanceof java/io/UncheckedIOException
      // 129: ifeq 13b
      // 12c: aload 17
      // 12e: checkcast java/io/UncheckedIOException
      // 131: astore 18
      // 133: aload 18
      // 135: invokevirtual java/io/UncheckedIOException.getCause ()Ljava/io/IOException;
      // 138: goto 144
      // 13b: new java/io/IOException
      // 13e: dup
      // 13f: aload 17
      // 141: invokespecial java/io/IOException.<init> (Ljava/lang/Throwable;)V
      // 144: athrow
      // 145: goto 05b
      // 148: aload 10
      // 14a: invokevirtual java/util/concurrent/ForkJoinPool.shutdown ()V
      // 14d: goto 15a
      // 150: astore 19
      // 152: aload 10
      // 154: invokevirtual java/util/concurrent/ForkJoinPool.shutdown ()V
      // 157: aload 19
      // 159: athrow
      // 15a: return
      // try (111 -> 127): 128 java/lang/InterruptedException
      // try (111 -> 127): 135 java/util/concurrent/ExecutionException
      // try (41 -> 154): 157 null
      // try (157 -> 158): 157 null
   }

   private void mTTlPFjEtU(
      CrYUQCIKGh var1, FileChannel var2, LongArrayList var3, IntArrayList var4, LongArrayList var5, int[] var6, int[] var7, int var8, int var9
   ) throws IOException {
      CrYUQCIKGh.NelFKVYgaM[] var10 = new CrYUQCIKGh.NelFKVYgaM[var9 - var8 + 1];
      long var11 = var5.getLong(var6[var7[0]]) & -65536L;

      for (int var13 = var7[0]; var13 < var7[1]; var13++) {
         int var14 = var6[var13];
         byte var15 = (byte)(var5.getLong(var14) >>> 8 & 255L);
         ByteBuffer var16 = ByteBuffer.allocate(var4.getInt(var14));
         long var17 = var3.getLong(var14);

         while (var16.hasRemaining()) {
            if (var2.read(var16, var17 + var16.position()) < 0) {
               throw new IOException("import temp file ended early");
            }
         }

         var10[var15 - var8] = var1.decode(var16.array());
      }

      int var19 = (int)(var11 >> 40);
      int var20 = (int)(var11 << 24 >> 40);

      for (int var21 = 0; var21 < 4; var21++) {
         CgPaJOKCtq.NMicUQEPDG var22 = new CgPaJOKCtq.NMicUQEPDG(
            var1, var10, var8, var19 * 2 + (var21 & 1), var20 * 2 + (var21 >> 1), (var21 & 1) * 16, (var21 >> 1) * 16, this.minY, this.maxY
         );
         this.put(var22);
      }
   }

   private static long mQvIrDLxtH(long var0) {
      int var2 = (int)(var0 >> 40) >> 4;
      int var3 = (int)(var0 << 24 >> 40) >> 4;
      return (long)var2 << 32 | var3 & 4294967295L;
   }

   private static final class NMicUQEPDG implements CMgnelgVHr.NywoeAbelY {
      private static final long fAXztDlrxX = 1080863910568919040L;
      private final CrYUQCIKGh lods;
      private final CrYUQCIKGh.NelFKVYgaM[] frUjsjyvgy;
      private final int fdNuHDNTRm;
      private final int fkhLYEScUD;
      private final int fEvGUKLMEq;
      private final int offsetX;
      private final int offsetZ;
      private final int minY;
      private final int maxY;
      private final long[] fCyhfvMPOR;
      private int fcJyhpurxU = -1;
      private int fIPGUKYJfB;

      NMicUQEPDG(CrYUQCIKGh var1, CrYUQCIKGh.NelFKVYgaM[] var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
         this.lods = var1;
         this.frUjsjyvgy = var2;
         this.fdNuHDNTRm = var3;
         this.fkhLYEScUD = var4;
         this.fEvGUKLMEq = var5;
         this.offsetX = var6;
         this.offsetZ = var7;
         this.minY = var8;
         this.maxY = var9;
         this.fCyhfvMPOR = new long[var9 - var8];
      }

      private void mYCIWCAuTu(int var1) {
         if (var1 != this.fcJyhpurxU) {
            this.fcJyhpurxU = var1;
            int var2 = this.offsetX + (var1 & 15);
            int var3 = this.offsetZ + (var1 >> 4);
            this.fIPGUKYJfB = this.minY;

            for (int var4 = this.minY; var4 < this.maxY; var4++) {
               int var5 = Math.floorDiv(var4, 32) - this.fdNuHDNTRm;
               CrYUQCIKGh.NelFKVYgaM var6 = var5 >= 0 && var5 < this.frUjsjyvgy.length ? this.frUjsjyvgy[var5] : null;
               long var7 = var6 == null ? 1080863910568919040L : var6.at(var2, var4 & 31, var3);
               this.fCyhfvMPOR[var4 - this.minY] = var7;
               if (this.lods.state(var7) != null) {
                  this.fIPGUKYJfB = var4 + 1;
               }
            }
         }
      }

      private long mjHWZrroim(int var1, int var2, int var3) {
         this.mYCIWCAuTu(var3 << 4 | var1);
         return this.fCyhfvMPOR[var2 - this.minY];
      }

      @Override
      public long key() {
         return ChunkPos.pack(this.fkhLYEScUD, this.fEvGUKLMEq);
      }

      @Override
      public int chunkX() {
         return this.fkhLYEScUD;
      }

      @Override
      public int chunkZ() {
         return this.fEvGUKLMEq;
      }

      @Override
      public int minY() {
         return this.minY;
      }

      @Override
      public int maxY() {
         return this.maxY;
      }

      @Override
      public int surface(int var1) {
         this.mYCIWCAuTu(var1);
         return this.fIPGUKYJfB;
      }

      @Override
      public @Nullable BlockState state(int var1, int var2, int var3) {
         return this.lods.state(this.mjHWZrroim(var1, var2, var3));
      }

      @Override
      public @Nullable Holder<Biome> biome(int var1, int var2, int var3) {
         return this.lods.biome(this.mjHWZrroim(var1, var2, var3));
      }

      @Override
      public int light(int var1, int var2, int var3) {
         return CrYUQCIKGh.light(this.mjHWZrroim(var1, var2, var3));
      }
   }
}
