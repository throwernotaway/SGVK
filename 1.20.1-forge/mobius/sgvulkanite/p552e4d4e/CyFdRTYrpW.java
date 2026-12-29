package mobius.sgvulkanite.p552e4d4e;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.DoubleBuffer;
import java.nio.IntBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mobius.sgvulkanite.mixin.worldgen.WorldgenMixins;
import mobius.sgvulkanite.net.Multiplayer;
import mobius.sgvulkanite.p3812cd76.ClwkerkvJn;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.NoiseChunk.NoiseInterpolator;
import org.lwjgl.PointerBuffer;
import org.lwjgl.opencl.CL10;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class CyFdRTYrpW {
   private static final String fSIHCQwaSw = System.getProperty("sgvulkanite.gpunoise", "false");
   private static final boolean ON = !"false".equals(fSIHCQwaSw) && !WorldgenMixins.C2ME;
   private static final boolean fZkHurNDOX = Boolean.getBoolean("sgvulkanite.gpucpu");
   private static final int fwOAlDsHXc = 16;
   private static final String fBflAHHWgf = System.getProperty("sgvulkanite.gpuexport");
   private static volatile String state = ON ? "not started" : "off";
   private static volatile boolean fNQVxgBiMI;
   private static long fHQphgvmTq;
   private static long fEzUoYLpVD;
   private static long fVHDUhYMZv;
   private static String options = "";
   private static Thread fYOdeltWiN;
   private static final LinkedBlockingQueue<Object> fvcoJknTbS = new LinkedBlockingQueue<>();
   private static final Map<Object, CyFdRTYrpW.NWdkvUQSkI> frDZeQiXeM = new IdentityHashMap<>();
   private static final AtomicLong chunks = new AtomicLong();
   private static final AtomicLong fnHvTPSjYU = new AtomicLong();
   private static final AtomicLong fvkAtjNMDA = new AtomicLong();
   private static final AtomicInteger fnJQHNfToG = new AtomicInteger();
   private static final AtomicInteger fIKVKiuRZO = new AtomicInteger();

   private CyFdRTYrpW() {
   }

   public static String status() {
      long var0 = chunks.get();
      return var0 == 0L
         ? "gpu " + state
         : String.format(Locale.ROOT, "gpu %s: %d chunks (%.2f ms each), %d checked", state, var0, fnHvTPSjYU.get() / 1000000.0 / var0, fvkAtjNMDA.get());
   }

   public static boolean mRapNEZCcO(ServerLevel var0) {
      if (!ON) {
         return false;
      } else if ("true".equals(fSIHCQwaSw)) {
         return true;
      } else {
         String var1 = ClwkerkvJn.not(var0);
         if (var1 != null) {
            state = "off (modded terrain, " + var1 + ")";
            Multiplayer.LOGGER.info("SGVK D0173 {}", var1);
            return false;
         } else {
            return true;
         }
      }
   }

   public static CompletableFuture<double[]> mAiGMzNSXP(Object var0, NoiseChunk var1) {
      if (ON && !fNQVxgBiMI && var1 != null) {
         CyFdRTYrpW.NGwHaKwzzv var2 = (CyFdRTYrpW.NGwHaKwzzv)var1;
         if (var2.sgvulkanite$blends()) {
            return null;
         }

         int[] var3 = var2.sgvulkanite$cells();
         CyFdRTYrpW.NWdkvUQSkI var4;
         synchronized (frDZeQiXeM) {
            start();
            var4 = frDZeQiXeM.get(var0);
            if (var4 == null) {
               ArrayList var6 = new ArrayList();

               for (NoiseInterpolator var8 : var2.sgvulkanite$interpolators()) {
                  var6.add(var8.m_207056_());
               }

               var4 = new CyFdRTYrpW.NWdkvUQSkI(var6.size(), var3);
               frDZeQiXeM.put(var0, var4);
               fvcoJknTbS.add(new CyFdRTYrpW.NVJKrFDAbJ(var4, var6));
               return null;
            }
         }

         if (var4.fzzVZKhTcA == 0L || var4.fpSianFxhd != null || !Arrays.equals(var3, 2, 7, var4.fRUKoQpxte, 2, 7)) {
            return null;
         }

         if (fBflAHHWgf != null) {
            return fnJQHNfToG.get() < 16
               ? CompletableFuture.completedFuture(new double[var4.fshEGgnvrE * (var3[2] + 1) * (var3[2] + 1) * (var3[3] + 1)])
               : null;
         }

         CompletableFuture var12 = new CompletableFuture();
         fvcoJknTbS.add(new CyFdRTYrpW.NXwiazeXdD(var4, var3[0], var3[1], var12));
         return var12;
      } else {
         return null;
      }
   }

   public static void mFDcoTbZGB(Object var0, NoiseChunk var1, double[] var2) {
      CyFdRTYrpW.NWdkvUQSkI var3;
      synchronized (frDZeQiXeM) {
         var3 = frDZeQiXeM.get(var0);
      }

      if (var3 != null && var3.fpSianFxhd == null && var2 != null) {
         if (fBflAHHWgf != null) {
            CyFdRTYrpW.NPiXJQPZJJ var14 = fnJQHNfToG.getAndIncrement() < 16
               ? mAitYTCRfU(var3, ((CyFdRTYrpW.NGwHaKwzzv)var1).sgvulkanite$cells(), var2.length)
               : (var0x, var1x, var2x, var3x, var4, var6x) -> {};
            ((CyFdRTYrpW.NGwHaKwzzv)var1).sgvulkanite$corners(var2, var14);
         } else {
            long var13 = var3.fQePWCGcdW.getAndIncrement();
            CyFdRTYrpW.NPiXJQPZJJ var6 = null;
            if (var13 < 8L || var13 % 64L == 0L) {
               fvkAtjNMDA.incrementAndGet();
               int var7 = var2.length;
               int var8 = var7 / var3.fshEGgnvrE;
               int[] var9 = new int[1];
               int[] var10 = new int[var3.fshEGgnvrE];
               double[] var11 = new double[var3.fshEGgnvrE];
               var6 = (var6x, var7x, var8x, var9x, var10x, var12) -> {
                  if (Double.doubleToLongBits(var10x) != Double.doubleToLongBits(var12)) {
                     var10[var6x]++;
                     var11[var6x] = Math.max(var11[var6x], Math.abs(var10x - var12));
                     if (var3.fpSianFxhd == null) {
                        var3.fpSianFxhd = "function "
                           + var6x
                           + " at "
                           + var7x
                           + " "
                           + var8x
                           + " "
                           + var9x
                           + ": cpu "
                           + var10x
                           + " ("
                           + Double.toHexString(var10x)
                           + "), gpu "
                           + var12
                           + " ("
                           + Double.toHexString(var12)
                           + ")";
                        state = "off for this world, not exact on this gpu";
                        Multiplayer.LOGGER.warn("SGVK D0182 {}", var3.fpSianFxhd);
                     }
                  }

                  if (++var9[0] == var7 && var3.fpSianFxhd != null) {
                     StringBuilder var14x = new StringBuilder();

                     for (int var15 = 0; var15 < var10.length; var15++) {
                        var14x.append(var15 == 0 ? "" : ", ")
                           .append("function ")
                           .append(var15)
                           .append(' ')
                           .append(var10[var15])
                           .append(" of ")
                           .append(var8)
                           .append(var10[var15] == 0 ? "" : " (up to " + var11[var15] + ")");
                     }

                     Multiplayer.LOGGER.warn("SGVK D0183 {}", var14x);
                  }
               };
            }

            ((CyFdRTYrpW.NGwHaKwzzv)var1).sgvulkanite$corners(var2, var6);
         }
      }
   }

   private static CyFdRTYrpW.NPiXJQPZJJ mAitYTCRfU(CyFdRTYrpW.NWdkvUQSkI var0, int[] var1, int var2) {
      double[] var3 = new double[var2];
      int var4 = var1[2] + 1;
      int var5 = var1[3] + 1;
      int var6 = var4 * var4 * var5;
      int[] var7 = new int[1];
      return (var7x, var8, var9, var10, var11, var13) -> {
         int var15 = Math.floorDiv(var8, var1[5]) - var1[0];
         int var16 = Math.floorDiv(var10, var1[5]) - var1[1];
         int var17 = Math.floorDiv(var9, var1[6]) - var1[4];
         var3[var7x * var6 + (var15 * var4 + var16) * var5 + var17] = var11;
         if (++var7[0] == var2) {
            ByteBuffer var18 = ByteBuffer.allocate(8 + var2 * 8).order(ByteOrder.LITTLE_ENDIAN);
            var18.putInt(var1[0]).putInt(var1[1]);

            for (double var22 : var3) {
               var18.putDouble(var22);
            }

            try {
               Files.write(Path.of(fBflAHHWgf, "chunk" + fIKVKiuRZO.getAndIncrement() + ".bin"), var18.array());
            } catch (IOException var24) {
               throw new UncheckedIOException(var24);
            }
         }
      };
   }

   private static void start() {
      if (fYOdeltWiN == null) {
         fYOdeltWiN = new Thread(CyFdRTYrpW::mwDGlyPRFQ, "SGVulkanite gpu noise");
         fYOdeltWiN.setDaemon(true);
         fYOdeltWiN.start();
      }
   }

   private static void mwDGlyPRFQ() {
      try {
         if (fBflAHHWgf != null) {
            state = "exporting";
         } else if (!mDEJCQtSXu()) {
            fNQVxgBiMI = true;
            return;
         }

         ArrayList var0 = new ArrayList();

         while (true) {
            Object var6 = fvcoJknTbS.take();
            if (var6 instanceof CyFdRTYrpW.NVJKrFDAbJ var8) {
               mCPRLIwEUJ(var8);
            } else {
               var0.clear();
               var0.add((CyFdRTYrpW.NXwiazeXdD)var6);

               Object var7;
               while (var0.size() < 16 && (var7 = fvcoJknTbS.poll(1L, TimeUnit.MILLISECONDS)) != null) {
                  if (var7 instanceof CyFdRTYrpW.NVJKrFDAbJ var3) {
                     mCPRLIwEUJ(var3);
                  } else {
                     var0.add((CyFdRTYrpW.NXwiazeXdD)var7);
                  }
               }

               mQoEIwjqaS(var0);
            }
         }
      } catch (InterruptedException var4) {
         Thread.currentThread().interrupt();
      } catch (Throwable var5) {
         fNQVxgBiMI = true;
         state = "off (" + CiQnKhaRwN.mQfUSWspcM(var5) + ")";
         Multiplayer.LOGGER.warn("SGVulkanite gpu noise stopped, the cpu does it", var5);

         Object var1;
         while ((var1 = fvcoJknTbS.poll()) != null) {
            if (var1 instanceof CyFdRTYrpW.NXwiazeXdD var2) {
               var2.future.complete(null);
            }
         }
      }
   }

   private static void mmaYxjfJhq(int var0, String var1) {
      if (var0 != 0) {
         throw new IllegalStateException(var1 + " failed: opencl error " + var0);
      }
   }

   private static String mBbOwVOJyS(long var0, int var2) {
      MemoryStack var3 = MemoryStack.stackPush();

      String var6;
      try {
         PointerBuffer var4 = var3.mallocPointer(1);
         CL10.clGetDeviceInfo(var0, var2, (ByteBuffer)null, var4);
         ByteBuffer var5 = var3.malloc((int)var4.get(0));
         CL10.clGetDeviceInfo(var0, var2, var5, null);
         var6 = MemoryUtil.memASCII(var5, Math.max(0, var5.remaining() - 1));
      } catch (Throwable var8) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var3 != null) {
         var3.close();
      }

      return var6;
   }

   private static long mVAFgBAdoV(long var0, int var2) {
      MemoryStack var3 = MemoryStack.stackPush();

      long var5;
      try {
         ByteBuffer var4 = var3.calloc(8);
         CL10.clGetDeviceInfo(var0, var2, var4, null);
         var5 = var4.getLong(0);
      } catch (Throwable var8) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var3 != null) {
         var3.close();
      }

      return var5;
   }

   private static boolean mDEJCQtSXu() {
      try {
         MemoryStack var0 = MemoryStack.stackPush();

         boolean var26;
         label119: {
            boolean var27;
            label120: {
               boolean var2;
               try {
                  IntBuffer var1 = var0.mallocInt(1);
                  if (CL10.clGetPlatformIDs(null, var1) == 0 && var1.get(0) != 0) {
                     PointerBuffer var24 = var0.mallocPointer(var1.get(0));
                     mmaYxjfJhq(CL10.clGetPlatformIDs(var24, (IntBuffer)null), "listing platforms");
                     long var3 = 0L;
                     long var5 = -1L;
                     String var7 = null;

                     for (int var8 = 0; var8 < var24.capacity(); var8++) {
                        IntBuffer var9 = var0.mallocInt(1);
                        long var10 = fZkHurNDOX ? 4294967295L : 4L;
                        if (CL10.clGetDeviceIDs(var24.get(var8), var10, null, var9) == 0 && var9.get(0) != 0) {
                           PointerBuffer var12 = var0.mallocPointer(var9.get(0));
                           CL10.clGetDeviceIDs(var24.get(var8), var10, var12, (IntBuffer)null);

                           for (int var13 = 0; var13 < var12.capacity(); var13++) {
                              long var14 = var12.get(var13);
                              String var16 = mBbOwVOJyS(var14, 4139).trim();
                              boolean var17 = mBbOwVOJyS(var14, 4144).contains("cl_khr_fp64");
                              Multiplayer.LOGGER.info("SGVK D0174 {} {}", var16, var17 ? "64 bit floats" : "no 64 bit floats, not used");
                              if (var17) {
                                 boolean var18 = (mVAFgBAdoV(var14, 4149) & 4294967295L) == 0L;
                                 long var19 = (var18 ? 1099511627776L : 0L) + (mVAFgBAdoV(var14, 4098) & 4294967295L);
                                 if (var19 > var5) {
                                    var5 = var19;
                                    var3 = var14;
                                    var7 = var16;
                                 }
                              }
                           }
                        }
                     }

                     if (var3 == 0L) {
                        state = "off (no gpu w/ 64 bit floats)";
                        var26 = false;
                        break label119;
                     }

                     fVHDUhYMZv = var3;
                     if (mBbOwVOJyS(fVHDUhYMZv, 4144).contains("cl_nv_compiler_options")) {
                        options = "-cl-nv-opt-level=1 -D SGV_PTX";
                     }

                     IntBuffer var25 = var0.mallocInt(1);
                     fHQphgvmTq = CL10.clCreateContext(null, fVHDUhYMZv, null, 0L, var25);
                     mmaYxjfJhq(var25.get(0), "creating the context");
                     fEzUoYLpVD = CL10.clCreateCommandQueue(fHQphgvmTq, fVHDUhYMZv, 0L, var25);
                     mmaYxjfJhq(var25.get(0), "creating the queue");
                     state = "on " + var7;
                     Multiplayer.LOGGER.info("SGVK D0175 {}", var7);
                     var27 = true;
                     break label120;
                  }

                  state = "off (no opencl)";
                  var2 = false;
               } catch (Throwable var22) {
                  if (var0 != null) {
                     try {
                        var0.close();
                     } catch (Throwable var21) {
                        var22.addSuppressed(var21);
                     }
                  }

                  throw var22;
               }

               if (var0 != null) {
                  var0.close();
               }

               return var2;
            }

            if (var0 != null) {
               var0.close();
            }

            return var27;
         }

         if (var0 != null) {
            var0.close();
         }

         return var26;
      } catch (Throwable var23) {
         state = "off (opencl: " + CiQnKhaRwN.mQfUSWspcM(var23) + ")";
         Multiplayer.LOGGER.info("SGVK D0176 {}", state);
         return false;
      }
   }

   private static void mCPRLIwEUJ(CyFdRTYrpW.NVJKrFDAbJ var0) {
      CyFdRTYrpW.NWdkvUQSkI var1 = var0.program;
      CiQnKhaRwN var3 = new CiQnKhaRwN();

      String var2;
      try {
         var2 = var3.mnktDHDgCY(var0.roots);
      } catch (CiQnKhaRwN.NykiVagkjQ var20) {
         var1.fpSianFxhd = "it doesnt know " + var20.getMessage();
         Multiplayer.LOGGER.info("SGVK D0177 {}", var1.fpSianFxhd);
         return;
      }

      if (Boolean.getBoolean("sgvulkanite.gpudump")) {
         try {
            Files.writeString(Path.of("sgvulkanite-gpu.cl"), var2);
         } catch (IOException var19) {
         }
      }

      if (fBflAHHWgf != null) {
         try {
            Path var22 = Path.of(fBflAHHWgf);
            Files.createDirectories(var22);
            Files.writeString(var22.resolve("source.cl"), var2);
            Files.write(var22.resolve("perm.bin"), var3.fbttkOzkkl.toByteArray());
            int[] var5 = var1.fRUKoQpxte;
            Files.writeString(
               var22.resolve("meta.txt"), var1.fshEGgnvrE + " " + (var5[2] + 1) + " " + (var5[3] + 1) + " " + var5[4] + " " + var5[5] + " " + var5[6] + "\n"
            );
         } catch (IOException var18) {
            throw new UncheckedIOException(var18);
         }

         var1.fzzVZKhTcA = -1L;
      } else {
         long var4 = System.nanoTime();
         MemoryStack var6 = MemoryStack.stackPush();

         label85: {
            try {
               IntBuffer var7 = var6.mallocInt(1);
               long var8 = CL10.clCreateProgramWithSource(fHQphgvmTq, var2, var7);
               mmaYxjfJhq(var7.get(0), "creating the program");
               Multiplayer.LOGGER.info("SGVK D0178 {} {} {}", new Object[]{var1.fshEGgnvrE, var2.length() / 1024, options.isEmpty() ? "" : " w/ " + options});
               int var10 = CL10.clBuildProgram(var8, fVHDUhYMZv, options, null, 0L);
               if (var10 != 0 && options.contains("SGV_PTX")) {
                  Multiplayer.LOGGER.warn("SGVK D0179 {}", var10);
                  options = options.replace(" -D SGV_PTX", "");
                  CL10.clReleaseProgram(var8);
                  var8 = CL10.clCreateProgramWithSource(fHQphgvmTq, var2, var7);
                  mmaYxjfJhq(var7.get(0), "creating the program");
                  var10 = CL10.clBuildProgram(var8, fVHDUhYMZv, options, null, 0L);
               }

               if (var10 != 0) {
                  PointerBuffer var23 = var6.mallocPointer(1);
                  CL10.clGetProgramBuildInfo(var8, fVHDUhYMZv, 4483, (ByteBuffer)null, var23);
                  ByteBuffer var12 = MemoryUtil.memAlloc((int)var23.get(0));
                  CL10.clGetProgramBuildInfo(var8, fVHDUhYMZv, 4483, var12, null);
                  String var24 = MemoryUtil.memASCII(var12, Math.max(0, var12.remaining() - 1));
                  MemoryUtil.memFree(var12);
                  var1.fpSianFxhd = "it didnt build";
                  Multiplayer.LOGGER.warn("SGVK D0180 {} {}", var10, var24.length() > 4000 ? var24.substring(0, 4000) : var24);
                  break label85;
               }

               long var11 = CL10.clCreateKernel(var8, "corners", var7);
               mmaYxjfJhq(var7.get(0), "creating the kernel");
               byte[] var13 = var3.fbttkOzkkl.toByteArray();
               ByteBuffer var14 = MemoryUtil.memAlloc(Math.max(1, var13.length));
               var14.put(var13).flip();
               long var15 = CL10.clCreateBuffer(fHQphgvmTq, 36L, var14, var7);
               MemoryUtil.memFree(var14);
               mmaYxjfJhq(var7.get(0), "the permutation tables");
               var1.flSUFNEyVM = var8;
               var1.fFngmAAgKO = var15;
               var1.fzzVZKhTcA = var11;
               Multiplayer.LOGGER
                  .info(
                     "SGVK D0181 {} {} {} {}", new Object[]{var1.fshEGgnvrE, var13.length / 256, var2.length() / 1024, (System.nanoTime() - var4) / 1000000L}
                  );
            } catch (Throwable var21) {
               if (var6 != null) {
                  try {
                     var6.close();
                  } catch (Throwable var17) {
                     var21.addSuppressed(var17);
                  }
               }

               throw var21;
            }

            if (var6 != null) {
               var6.close();
            }

            return;
         }

         if (var6 != null) {
            var6.close();
         }
      }
   }

   private static void mQoEIwjqaS(List<CyFdRTYrpW.NXwiazeXdD> var0) {
      IdentityHashMap var1 = new IdentityHashMap();

      for (CyFdRTYrpW.NXwiazeXdD var3 : var0) {
         var1.computeIfAbsent(var3.program, var0x -> new ArrayList<>()).add(var3);
      }

      for (Entry var36 : var1.entrySet()) {
         CyFdRTYrpW.NWdkvUQSkI var4 = (CyFdRTYrpW.NWdkvUQSkI)var36.getKey();
         List var5 = (List)var36.getValue();
         if (var4.fpSianFxhd != null) {
            for (CyFdRTYrpW.NXwiazeXdD var7 : var5) {
               var7.future.complete(null);
            }
         } else {
            long var6 = System.nanoTime();
            int[] var8 = var4.fRUKoQpxte;
            int var9 = var8[2] + 1;
            int var10 = var8[3] + 1;
            int var11 = var9 * var9 * var10;
            int var12 = var4.fshEGgnvrE * var11;
            IntBuffer var13 = MemoryUtil.memAllocInt(var5.size() * 2);

            for (CyFdRTYrpW.NXwiazeXdD var15 : var5) {
               var13.put(var15.cellX).put(var15.cellZ);
            }

            var13.flip();
            DoubleBuffer var38 = MemoryUtil.memAllocDouble(var12 * var5.size());
            long var39 = 0L;
            long var17 = 0L;

            try {
               MemoryStack var19 = MemoryStack.stackPush();

               try {
                  IntBuffer var20 = var19.mallocInt(1);
                  var39 = CL10.clCreateBuffer(fHQphgvmTq, 36L, var13, var20);
                  mmaYxjfJhq(var20.get(0), "the chunk positions");
                  var17 = CL10.clCreateBuffer(fHQphgvmTq, 2L, (long)var12 * var5.size() * 8L, var20);
                  mmaYxjfJhq(var20.get(0), "the corner values");
                  long var21 = var4.fzzVZKhTcA;
                  CL10.clSetKernelArg1p(var21, 0, var4.fFngmAAgKO);
                  CL10.clSetKernelArg1p(var21, 1, var39);
                  CL10.clSetKernelArg1p(var21, 2, var17);
                  CL10.clSetKernelArg1i(var21, 3, var9);
                  CL10.clSetKernelArg1i(var21, 4, var10);
                  CL10.clSetKernelArg1i(var21, 5, var8[4]);
                  CL10.clSetKernelArg1i(var21, 6, var8[5]);
                  CL10.clSetKernelArg1i(var21, 7, var8[6]);
                  PointerBuffer var23 = var19.mallocPointer(1).put(0, (long)var11 * var5.size());
                  mmaYxjfJhq(CL10.clEnqueueNDRangeKernel(fEzUoYLpVD, var21, 1, null, var23, null, null, null), "running the kernel");
                  mmaYxjfJhq(CL10.clEnqueueReadBuffer(fEzUoYLpVD, var17, true, 0L, var38, null, null), "reading the corners");

                  for (int var24 = 0; var24 < var5.size(); var24++) {
                     double[] var25 = new double[var12];
                     var38.get(var24 * var12, var25);
                     ((CyFdRTYrpW.NXwiazeXdD)var5.get(var24)).future.complete(var25);
                  }

                  chunks.addAndGet(var5.size());
                  fnHvTPSjYU.addAndGet(System.nanoTime() - var6);
               } catch (Throwable var33) {
                  if (var19 != null) {
                     try {
                        var19.close();
                     } catch (Throwable var32) {
                        var33.addSuppressed(var32);
                     }
                  }

                  throw var33;
               }

               if (var19 != null) {
                  var19.close();
               }
            } finally {
               if (var39 != 0L) {
                  CL10.clReleaseMemObject(var39);
               }

               if (var17 != 0L) {
                  CL10.clReleaseMemObject(var17);
               }

               MemoryUtil.memFree(var13);
               MemoryUtil.memFree(var38);

               for (CyFdRTYrpW.NXwiazeXdD var28 : var5) {
                  var28.future.complete(null);
               }
            }
         }
      }
   }

   public interface NGwHaKwzzv {
      void sgvulkanite$corners(double[] var1, CyFdRTYrpW.NPiXJQPZJJ var2);

      List<NoiseInterpolator> sgvulkanite$interpolators();

      int[] sgvulkanite$cells();

      boolean sgvulkanite$blends();
   }

   public interface NPiXJQPZJJ {
      void compare(int var1, int var2, int var3, int var4, double var5, double var7);
   }

   private record NVJKrFDAbJ(CyFdRTYrpW.NWdkvUQSkI program, List<DensityFunction> roots) {
   }

   private static final class NWdkvUQSkI {
      final int fshEGgnvrE;
      final int[] fRUKoQpxte;
      volatile String fpSianFxhd;
      long flSUFNEyVM;
      long fzzVZKhTcA;
      long fFngmAAgKO;
      final AtomicLong fQePWCGcdW = new AtomicLong();

      NWdkvUQSkI(int var1, int[] var2) {
         this.fshEGgnvrE = var1;
         this.fRUKoQpxte = var2;
      }
   }

   private record NXwiazeXdD(CyFdRTYrpW.NWdkvUQSkI program, int cellX, int cellZ, CompletableFuture<double[]> future) {
   }
}
