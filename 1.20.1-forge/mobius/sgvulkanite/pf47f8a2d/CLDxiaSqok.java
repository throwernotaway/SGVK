package mobius.sgvulkanite.pf47f8a2d;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import mobius.sgvulkanite.p3812cd76.CmNqIqOPFR;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public final class CLDxiaSqok extends CAZWbsLOMG {
   private final Path base;
   private final Path fDorqHQtTF;
   private final Path fhNyqKxGBC;
   private final HolderGetter<Biome> ffqilunFSS;
   private int fkrnLUuaVr;
   private static final int fbkDYtPRWg = 48;

   public CLDxiaSqok(String var1, Path var2, Path var3, Path var4, @Nullable Path var5, CmNqIqOPFR var6, HolderGetter<Biome> var7, int var8, int var9) {
      super(var1, var6, var8, var9, var5);
      this.base = var2;
      this.fDorqHQtTF = var3;
      this.fhNyqKxGBC = var4;
      this.ffqilunFSS = var7;
   }

   @Override
   protected String reading() {
      return "reading voxys lods";
   }

   @Override
   public String status() {
      return super.status() + (this.fkrnLUuaVr > 0 ? ", " + this.fkrnLUuaVr + " unknown blocks as air" : "");
   }

   @Override
   protected void work() throws IOException {
      try (CdkyCbbCth var1 = CdkyCbbCth.open(this.base, this.fDorqHQtTF)) {
         var1.readMappings(this.ffqilunFSS);
         this.fkrnLUuaVr = var1.unknownStates();
         this.total = Math.max(1L, var1.bytes());
         LongArrayList var2 = new LongArrayList();
         IntArrayList var3 = new IntArrayList();
         LongArrayList var4 = new LongArrayList();
         int var5 = Math.floorDiv(this.minY, 32);
         int var6 = Math.floorDiv(this.maxY - 1, 32);
         Files.createDirectories(this.fhNyqKxGBC.getParent());

         try (FileChannel var7 = FileChannel.open(
               this.fhNyqKxGBC,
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
               var12.add(mDyTJePehv(var6x, var7x, var8x));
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

               this.mCPNYJzdmc(var1, var7, var10, var11, var12, var5, var6);
               this.phase = CAZWbsLOMG.Phase.READING;
            }

            this.done = 0L;
            this.total = Math.max(1L, var1.bytes());
            var1.sections((var9x, var10x, var11x, var12x) -> {
               if (this.cancelled) {
                  return false;
               }

               if (var10x >= var5 && var10x <= var6 && (var9.isEmpty() || !var9.contains(mDyTJePehv(var9x, var10x, var11x) & -65536L))) {
                  var2.add(var8[0]);
                  var3.add(var12x.length);
                  var4.add(mDyTJePehv(var9x, var10x, var11x));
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
               this.mCPNYJzdmc(var1, var7, var2, var3, var4, var5, var6);
            }
         }

         this.skipped.addAndGet(var1.damaged());
      } finally {
         Files.deleteIfExists(this.fhNyqKxGBC);
      }
   }

   private static long mDyTJePehv(int var0, int var1, int var2) {
      return (long)(var0 & 16777215) << 40 | (long)(var2 & 16777215) << 16 | (var1 & 0xFF) << 8;
   }

   private void mCPNYJzdmc(CdkyCbbCth var1, FileChannel var2, LongArrayList var3, IntArrayList var4, LongArrayList var5, int var6, int var7) throws IOException {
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
      // 001: getstatic mobius/sgvulkanite/pf47f8a2d/CAZWbsLOMG$Phase.BUILDING Lmobius/sgvulkanite/pf47f8a2d/CAZWbsLOMG$Phase;
      // 004: putfield mobius/sgvulkanite/pf47f8a2d/CLDxiaSqok.phase Lmobius/sgvulkanite/pf47f8a2d/CAZWbsLOMG$Phase;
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
      // 030: invokedynamic compare (Lmobius/sgvulkanite/pf47f8a2d/CLDxiaSqok;Lit/unimi/dsi/fastutil/longs/LongArrayList;)Lit/unimi/dsi/fastutil/ints/IntComparator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (II)I, mobius/sgvulkanite/pf47f8a2d/CLDxiaSqok.mVqNGZSqBJ (Lit/unimi/dsi/fastutil/longs/LongArrayList;II)I, (II)I ]
      // 035: invokestatic it/unimi/dsi/fastutil/ints/IntArrays.quickSort ([ILit/unimi/dsi/fastutil/ints/IntComparator;)V
      // 038: aload 0
      // 039: lconst_0
      // 03a: putfield mobius/sgvulkanite/pf47f8a2d/CLDxiaSqok.done J
      // 03d: aload 0
      // 03e: bipush 1
      // 03f: iload 8
      // 041: invokestatic java/lang/Math.max (II)I
      // 044: i2l
      // 045: putfield mobius/sgvulkanite/pf47f8a2d/CLDxiaSqok.total J
      // 048: ldc_w "SGVulkanite voxy import worker"
      // 04b: invokestatic mobius/sgvulkanite/pf47f8a2d/CLDxiaSqok.pool (Ljava/lang/String;)Ljava/util/concurrent/ForkJoinPool;
      // 04e: astore 10
      // 050: new java/util/concurrent/atomic/AtomicLong
      // 053: dup
      // 054: invokespecial java/util/concurrent/atomic/AtomicLong.<init> ()V
      // 057: astore 11
      // 059: bipush 0
      // 05a: istore 12
      // 05c: iload 12
      // 05e: iload 8
      // 060: if_icmpge 149
      // 063: aload 0
      // 064: getfield mobius/sgvulkanite/pf47f8a2d/CLDxiaSqok.cancelled Z
      // 067: ifne 149
      // 06a: aload 5
      // 06c: aload 9
      // 06e: iload 12
      // 070: iaload
      // 071: invokevirtual it/unimi/dsi/fastutil/longs/LongArrayList.getLong (I)J
      // 074: invokestatic mobius/sgvulkanite/pf47f8a2d/CLDxiaSqok.mcixUAKzIU (J)J
      // 077: lstore 13
      // 079: new java/util/ArrayList
      // 07c: dup
      // 07d: invokespecial java/util/ArrayList.<init> ()V
      // 080: astore 15
      // 082: iload 12
      // 084: iload 8
      // 086: if_icmpge 0e9
      // 089: aload 5
      // 08b: aload 9
      // 08d: iload 12
      // 08f: iaload
      // 090: invokevirtual it/unimi/dsi/fastutil/longs/LongArrayList.getLong (I)J
      // 093: invokestatic mobius/sgvulkanite/pf47f8a2d/CLDxiaSqok.mcixUAKzIU (J)J
      // 096: lload 13
      // 098: lcmp
      // 099: ifne 0e9
      // 09c: iload 12
      // 09e: istore 16
      // 0a0: aload 5
      // 0a2: aload 9
      // 0a4: iload 12
      // 0a6: iaload
      // 0a7: invokevirtual it/unimi/dsi/fastutil/longs/LongArrayList.getLong (I)J
      // 0aa: ldc2_w -65536
      // 0ad: land
      // 0ae: lstore 17
      // 0b0: iload 12
      // 0b2: iload 8
      // 0b4: if_icmpge 0d1
      // 0b7: aload 5
      // 0b9: aload 9
      // 0bb: iload 12
      // 0bd: iaload
      // 0be: invokevirtual it/unimi/dsi/fastutil/longs/LongArrayList.getLong (I)J
      // 0c1: ldc2_w -65536
      // 0c4: land
      // 0c5: lload 17
      // 0c7: lcmp
      // 0c8: ifne 0d1
      // 0cb: iinc 12 1
      // 0ce: goto 0b0
      // 0d1: aload 15
      // 0d3: bipush 2
      // 0d4: newarray 10
      // 0d6: dup
      // 0d7: bipush 0
      // 0d8: iload 16
      // 0da: iastore
      // 0db: dup
      // 0dc: bipush 1
      // 0dd: iload 12
      // 0df: iastore
      // 0e0: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0e5: pop
      // 0e6: goto 082
      // 0e9: aload 10
      // 0eb: aload 0
      // 0ec: aload 15
      // 0ee: aload 1
      // 0ef: aload 2
      // 0f0: aload 3
      // 0f1: aload 4
      // 0f3: aload 5
      // 0f5: aload 9
      // 0f7: iload 6
      // 0f9: iload 7
      // 0fb: aload 11
      // 0fd: invokedynamic run (Lmobius/sgvulkanite/pf47f8a2d/CLDxiaSqok;Ljava/util/List;Lmobius/sgvulkanite/pf47f8a2d/CdkyCbbCth;Ljava/nio/channels/FileChannel;Lit/unimi/dsi/fastutil/longs/LongArrayList;Lit/unimi/dsi/fastutil/ints/IntArrayList;Lit/unimi/dsi/fastutil/longs/LongArrayList;[IIILjava/util/concurrent/atomic/AtomicLong;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, mobius/sgvulkanite/pf47f8a2d/CLDxiaSqok.mTUvrBjQtV (Ljava/util/List;Lmobius/sgvulkanite/pf47f8a2d/CdkyCbbCth;Ljava/nio/channels/FileChannel;Lit/unimi/dsi/fastutil/longs/LongArrayList;Lit/unimi/dsi/fastutil/ints/IntArrayList;Lit/unimi/dsi/fastutil/longs/LongArrayList;[IIILjava/util/concurrent/atomic/AtomicLong;)V, ()V ]
      // 102: invokevirtual java/util/concurrent/ForkJoinPool.submit (Ljava/lang/Runnable;)Ljava/util/concurrent/ForkJoinTask;
      // 105: invokevirtual java/util/concurrent/ForkJoinTask.get ()Ljava/lang/Object;
      // 108: pop
      // 109: goto 146
      // 10c: astore 16
      // 10e: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 111: invokevirtual java/lang/Thread.interrupt ()V
      // 114: aload 0
      // 115: bipush 1
      // 116: putfield mobius/sgvulkanite/pf47f8a2d/CLDxiaSqok.cancelled Z
      // 119: goto 146
      // 11c: astore 16
      // 11e: aload 16
      // 120: invokevirtual java/util/concurrent/ExecutionException.getCause ()Ljava/lang/Throwable;
      // 123: astore 17
      // 125: aload 17
      // 127: instanceof java/io/UncheckedIOException
      // 12a: ifeq 13c
      // 12d: aload 17
      // 12f: checkcast java/io/UncheckedIOException
      // 132: astore 18
      // 134: aload 18
      // 136: invokevirtual java/io/UncheckedIOException.getCause ()Ljava/io/IOException;
      // 139: goto 145
      // 13c: new java/io/IOException
      // 13f: dup
      // 140: aload 17
      // 142: invokespecial java/io/IOException.<init> (Ljava/lang/Throwable;)V
      // 145: athrow
      // 146: goto 05c
      // 149: aload 10
      // 14b: invokevirtual java/util/concurrent/ForkJoinPool.shutdown ()V
      // 14e: goto 15b
      // 151: astore 19
      // 153: aload 10
      // 155: invokevirtual java/util/concurrent/ForkJoinPool.shutdown ()V
      // 158: aload 19
      // 15a: athrow
      // 15b: return
      // try (111 -> 127): 128 java/lang/InterruptedException
      // try (111 -> 127): 135 java/util/concurrent/ExecutionException
      // try (41 -> 154): 157 null
      // try (157 -> 158): 157 null
   }

   private void moCoBYxfvb(
      CdkyCbbCth var1, FileChannel var2, LongArrayList var3, IntArrayList var4, LongArrayList var5, int[] var6, int[] var7, int var8, int var9
   ) throws IOException {
      CdkyCbbCth.NvEEKskssi[] var10 = new CdkyCbbCth.NvEEKskssi[var9 - var8 + 1];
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
         CLDxiaSqok.NcDnoSkWEA var22 = new CLDxiaSqok.NcDnoSkWEA(
            var1, var10, var8, var19 * 2 + (var21 & 1), var20 * 2 + (var21 >> 1), (var21 & 1) * 16, (var21 >> 1) * 16, this.minY, this.maxY
         );
         this.put(var22);
      }
   }

   private static long mcixUAKzIU(long var0) {
      int var2 = (int)(var0 >> 40) >> 4;
      int var3 = (int)(var0 << 24 >> 40) >> 4;
      return (long)var2 << 32 | var3 & 4294967295L;
   }

   private static final class NcDnoSkWEA implements CmNqIqOPFR.NMRKGEREJC {
      private static final long fuJuuwBlac = 1080863910568919040L;
      private final CdkyCbbCth fuXiLVfOGn;
      private final CdkyCbbCth.NvEEKskssi[] feUeAUkwtm;
      private final int fJOOyuVHzA;
      private final int fgUkqQxlrY;
      private final int fOCOIZvkpj;
      private final int fsHosaUPCW;
      private final int fZfZbDwrJU;
      private final int minY;
      private final int maxY;
      private final long[] fpWuDjbAWS;
      private int fLptmKaNET = -1;
      private int fhgDzOXNod;

      NcDnoSkWEA(CdkyCbbCth var1, CdkyCbbCth.NvEEKskssi[] var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
         this.fuXiLVfOGn = var1;
         this.feUeAUkwtm = var2;
         this.fJOOyuVHzA = var3;
         this.fgUkqQxlrY = var4;
         this.fOCOIZvkpj = var5;
         this.fsHosaUPCW = var6;
         this.fZfZbDwrJU = var7;
         this.minY = var8;
         this.maxY = var9;
         this.fpWuDjbAWS = new long[var9 - var8];
      }

      private void mirwTDSTXG(int var1) {
         if (var1 != this.fLptmKaNET) {
            this.fLptmKaNET = var1;
            int var2 = this.fsHosaUPCW + (var1 & 15);
            int var3 = this.fZfZbDwrJU + (var1 >> 4);
            this.fhgDzOXNod = this.minY;

            for (int var4 = this.minY; var4 < this.maxY; var4++) {
               int var5 = Math.floorDiv(var4, 32) - this.fJOOyuVHzA;
               CdkyCbbCth.NvEEKskssi var6 = var5 >= 0 && var5 < this.feUeAUkwtm.length ? this.feUeAUkwtm[var5] : null;
               long var7 = var6 == null ? 1080863910568919040L : var6.at(var2, var4 & 31, var3);
               this.fpWuDjbAWS[var4 - this.minY] = var7;
               if (this.fuXiLVfOGn.state(var7) != null) {
                  this.fhgDzOXNod = var4 + 1;
               }
            }
         }
      }

      private long mOgSvmXOuW(int var1, int var2, int var3) {
         this.mirwTDSTXG(var3 << 4 | var1);
         return this.fpWuDjbAWS[var2 - this.minY];
      }

      @Override
      public long key() {
         return ChunkPos.m_45589_(this.fgUkqQxlrY, this.fOCOIZvkpj);
      }

      @Override
      public int chunkX() {
         return this.fgUkqQxlrY;
      }

      @Override
      public int chunkZ() {
         return this.fOCOIZvkpj;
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
         this.mirwTDSTXG(var1);
         return this.fhgDzOXNod;
      }

      @Override
      public @Nullable BlockState state(int var1, int var2, int var3) {
         return this.fuXiLVfOGn.state(this.mOgSvmXOuW(var1, var2, var3));
      }

      @Override
      public @Nullable Holder<Biome> biome(int var1, int var2, int var3) {
         return this.fuXiLVfOGn.biome(this.mOgSvmXOuW(var1, var2, var3));
      }

      @Override
      public int light(int var1, int var2, int var3) {
         return CdkyCbbCth.light(this.mOgSvmXOuW(var1, var2, var3));
      }
   }
}
