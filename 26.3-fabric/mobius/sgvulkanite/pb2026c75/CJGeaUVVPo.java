package mobius.sgvulkanite.pb2026c75;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.IntBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p8d138c6b.CvRHpTQXHG;
import mobius.sgvulkanite.p9b923859.CgSeqsqFPP;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL43C;
import org.lwjgl.opengl.GL45C;
import org.lwjgl.opengl.GLDebugMessageCallback;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class CJGeaUVVPo {
   public static volatile boolean on = Boolean.getBoolean("sgvulkanite.meshtrace");
   private static final long fQYwJjVugR = 33554432L;
   private static final Path feHcEoVguN = Path.of("logs", "sgvulkanite-meshtrace.txt");
   private static @Nullable PrintStream out;
   private static long fKMVjLxqfK;
   private static long frmpilVPNu;
   private static long start;
   private static @Nullable GLDebugMessageCallback callback;
   private static String ffiSosZcrb = "?";
   private static long fmOjeFgHEe;
   private static int fRQFVDZEnT;
   private static boolean fhkzUmJpIA;
   private static final String[] fSFqVIbQcZ = new String[32];
   private static final long[] fvMopfDfPV = new long[32];
   private static int fPuREmYhrd;
   private static long fDgjbVTwOs;
   private static boolean fvRsIBdTDo;

   private CJGeaUVVPo() {
   }

   public static Path file() {
      return feHcEoVguN.toAbsolutePath();
   }

   static void mlUDlSKzud(String var0) {
      ffiSosZcrb = var0;
   }

   private static void mOQLZHtenO(String var0) {
      PrintStream var1 = out;
      if (var1 == null) {
         try {
            Files.createDirectories(feHcEoVguN.getParent());
            if (Files.exists(feHcEoVguN)) {
               Files.move(feHcEoVguN, feHcEoVguN.resolveSibling("sgvulkanite-meshtrace.old.txt"), StandardCopyOption.REPLACE_EXISTING);
            }

            var1 = new PrintStream(new FileOutputStream(feHcEoVguN.toFile()), true, StandardCharsets.UTF_8);
            out = var1;
            fKMVjLxqfK = 0L;
            start = System.nanoTime();
            var1.println("sgvulkanite mesh trace, " + GL43C.glGetString(7937) + ", " + GL43C.glGetString(7938) + ", " + LocalDateTime.now());
            SGVulkanite.LOGGER.info("SGVK D0223 {}", file());
            if (!fhkzUmJpIA) {
               fhkzUmJpIA = true;
               Runtime.getRuntime()
                  .addShutdownHook(
                     new Thread(
                        () -> {
                           PrintStream var0x = out;
                           if (var0x != null) {
                              var0x.println(
                                 "jvm shutting down (a normal exit or a java crash, not a native one), thread dump of the render thread follows in latest.log if it hung"
                              );
                           }
                        },
                        "SGVulkanite mesh trace exit"
                     )
                  );
            }
         } catch (IOException var3) {
            SGVulkanite.LOGGER.warn("SGVK D0224 {}", file(), var3);
            on = false;
            return;
         }
      }

      String var2 = String.format(Locale.ROOT, "%10.3f ", (System.nanoTime() - start) / 1000000.0) + var0;
      var1.println(var2);
      fKMVjLxqfK = fKMVjLxqfK + (var2.length() + 1);
      if (fKMVjLxqfK > 33554432L) {
         var1.close();
         out = null;
      }
   }

   private static void mtrUMubYrr() {
      if (callback == null) {
         if (!GL.getCapabilities().GL_KHR_debug && !GL.getCapabilities().OpenGL43) {
            mOQLZHtenO("no gl debug output on this context");
         } else {
            callback = GLDebugMessageCallback.create(
               (var0, var1, var2, var3, var4, var5, var7) -> {
                  if (on && var3 != 33387 && fRQFVDZEnT <= 2000) {
                     fRQFVDZEnT++;
                     mOQLZHtenO(
                        "  gl debug: type 0x"
                           + Integer.toHexString(var1)
                           + " severity 0x"
                           + Integer.toHexString(var3)
                           + " id "
                           + var2
                           + ": "
                           + GLDebugMessageCallback.getMessage(var4, var5)
                     );
                  }
               }
            );
            GL43C.glDebugMessageCallback(callback, 0L);
            GL43C.glEnable(37600);
            GL43C.glEnable(33346);
            mOQLZHtenO("gl debug output on");
         }
      }
   }

   static void mevsWlpkVl(String var0, int var1, long var2, int var4, int var5) {
      try {
         mtrUMubYrr();
         mOQLZHtenO("next " + ffiSosZcrb + ": waiting for the gpu work before it");
         GL43C.glFinish();
         int var6 = GL43C.glGetError();
         if (var6 != 0) {
            mOQLZHtenO("gl error before the draw (from earlier gl calls): 0x" + Integer.toHexString(var6));
         }

         frmpilVPNu++;
         int var7 = GL43C.glGetInteger(35725);
         StringBuilder var8 = new StringBuilder("draw ")
            .append(frmpilVPNu)
            .append(' ')
            .append(ffiSosZcrb)
            .append(" program ")
            .append(var7)
            .append(' ')
            .append(var0);
         if (var1 >= 0) {
            var8.append(" groups ").append(var1);
         } else {
            var8.append(" indirect buffer ").append(GL43C.glGetInteger(36675)).append(" offset ").append(var2).append(" commands ").append(var4).append(':');
            int[] var9 = mLIsxhLwYD(var2, var4 * var5 / 4);
            int var10 = var5 / 4;

            for (int var11 = 0; var11 < var4 && var11 < 64; var11++) {
               var8.append(" (");

               for (int var12 = 0; var12 < var10; var12++) {
                  var8.append(var12 == 0 ? "" : " ").append(Integer.toUnsignedString(var9[var11 * var10 + var12]));
               }

               var8.append(')');
            }
         }

         mOQLZHtenO(var8.toString());
         if (var7 != 0) {
            program(var7);
         }

         fmOjeFgHEe = System.nanoTime();
      } catch (RuntimeException var13) {
         mOQLZHtenO("trace failed before the draw: " + var13);
      }
   }

   static void msPxaamCXA() {
      try {
         GL43C.glFinish();
         int var0 = GL43C.glGetError();
         mOQLZHtenO(
            "  done in "
               + String.format(Locale.ROOT, "%.3f", (System.nanoTime() - fmOjeFgHEe) / 1000000.0)
               + " ms, gl error "
               + (var0 == 0 ? "none" : "0x" + Integer.toHexString(var0))
         );
      } catch (RuntimeException var1) {
         mOQLZHtenO("trace failed after the draw: " + var1);
      }
   }

   public static void mwCqIPDyVj(String var0) {
      cpu(var0);
      if (on && out != null) {
         try {
            mOQLZHtenO("step " + var0 + ": waiting for the gpu");
            GL43C.glFinish();
            int var1 = GL43C.glGetError();
            mOQLZHtenO("  step ok" + (var1 == 0 ? "" : ", gl error 0x" + Integer.toHexString(var1)));
         } catch (RuntimeException var2) {
            mOQLZHtenO("trace failed at a step: " + var2);
         }
      }
   }

   public static void myjZuilyIf() {
      fDgjbVTwOs = System.nanoTime();
      fvRsIBdTDo = true;
   }

   private static void cpu(String var0) {
      if (fvRsIBdTDo) {
         fvRsIBdTDo = !"after draw".equals(var0);
         long var1 = System.nanoTime();
         long var3 = var1 - fDgjbVTwOs;
         fDgjbVTwOs = var1;
         if (var3 > 4000000L && CgSeqsqFPP.on) {
            SGVulkanite.LOGGER
               .info(
                  String.format(
                     Locale.ROOT,
                     "[perf] slow record step: %s %.1f ms (water refs: build %.1f new buffer %.1f write %.1f)",
                     var0,
                     var3 / 1000000.0,
                     CvRHpTQXHG.WATER_REF_NANOS[0] / 1000000.0,
                     CvRHpTQXHG.WATER_REF_NANOS[1] / 1000000.0,
                     CvRHpTQXHG.WATER_REF_NANOS[2] / 1000000.0
                  )
               );
         }

         for (int var5 = 0; var5 < fPuREmYhrd; var5++) {
            if (fSFqVIbQcZ[var5] == var0) {
               fvMopfDfPV[var5] = fvMopfDfPV[var5] + var3;
               return;
            }
         }

         if (fPuREmYhrd < fSFqVIbQcZ.length) {
            fSFqVIbQcZ[fPuREmYhrd] = var0;
            fvMopfDfPV[fPuREmYhrd++] = var3;
         }
      }
   }

   public static String mAHvDVgYWt(int var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < fPuREmYhrd; var2++) {
         if (fvMopfDfPV[var2] / Math.max(1, var0) >= 5000L) {
            var1.append(var1.isEmpty() ? "" : ", ")
               .append(fSFqVIbQcZ[var2])
               .append(' ')
               .append(String.format(Locale.ROOT, "%.2f", fvMopfDfPV[var2] / 1000000.0 / Math.max(1, var0)));
         }

         fvMopfDfPV[var2] = 0L;
      }

      return var1.toString();
   }

   static void miBJVTjZnw(String var0) {
      if (on) {
         mOQLZHtenO(var0);
      }
   }

   private static int[] mLIsxhLwYD(long var0, int var2) {
      int[] var3 = new int[Math.max(0, var2)];
      if (var2 > 0 && GL43C.glGetInteger(36675) != 0) {
         IntBuffer var4 = MemoryUtil.memAllocInt(var2);

         try {
            GL43C.glGetBufferSubData(36671, var0, var4);
            var4.get(var3);
         } finally {
            MemoryUtil.memFree(var4);
         }

         return var3;
      } else {
         return var3;
      }
   }

   private static long mwHiGjWWwk(int var0) {
      if (var0 == 0) {
         return 0L;
      } else {
         return !GL.getCapabilities().OpenGL45 && !GL.getCapabilities().GL_ARB_direct_state_access ? -1L : GL45C.glGetNamedBufferParameteri64(var0, 34660);
      }
   }

   private static int[] read(int var0, long var1, int var3, int var4) {
      int[] var5 = new int[Math.max(0, var4)];
      if (var0 != 0 && var4 > 0) {
         int var6 = GL43C.glGetInteger(36662);
         IntBuffer var7 = MemoryUtil.memAllocInt(var4);

         try {
            GL43C.glBindBuffer(36662, var0);
            GL43C.glGetBufferSubData(36662, var1 + var3 * 4L, var7);
            var7.get(var5);
         } finally {
            GL43C.glBindBuffer(36662, var6);
            MemoryUtil.memFree(var7);
         }

         return var5;
      } else {
         return var5;
      }
   }

   private static void program(int var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      StringBuilder var2 = new StringBuilder("  storage:");
      MemoryStack var3 = MemoryStack.stackPush();

      try {
         IntBuffer var4 = var3.ints(37634, 37635);
         IntBuffer var5 = var3.mallocInt(2);
         int var6 = GL43C.glGetProgramInterfacei(var0, 37606, 37621);

         for (int var7 = 0; var7 < var6; var7++) {
            String var8 = GL43C.glGetProgramResourceName(var0, 37606, var7);
            GL43C.glGetProgramResourceiv(var0, 37606, var7, var4, null, var5);
            int var9 = var5.get(0);
            int var10 = GL43C.glGetIntegeri(37075, var9);
            long var11 = GL43C.glGetInteger64i(37076, var9);
            long var13 = GL43C.glGetInteger64i(37077, var9);
            CJGeaUVVPo.NDsrBMRQmh var15 = new CJGeaUVVPo.NDsrBMRQmh(var8, var9, var10, var11, var13, mwHiGjWWwk(var10), var5.get(1));
            var1.put(var8, var15);
            var2.append(' ')
               .append(var8)
               .append('@')
               .append(var9)
               .append("=buf ")
               .append(var10)
               .append(" [")
               .append(var11)
               .append('+')
               .append(var13 == 0L ? "all" : Long.toString(var13))
               .append(" of ")
               .append(var15.bufferSize)
               .append(']');
            if (var10 == 0) {
               var2.append(" UNBOUND");
            } else if (var15.usable() < var15.needs) {
               var2.append(" SMALLER THAN THE BLOCK (").append(var15.needs).append(')');
            }
         }

         mOQLZHtenO(var2.toString());
         var2.setLength(0);
         var2.append("  uniform blocks:");
         var4 = var3.ints(37634, 37635);
         var6 = GL43C.glGetProgramInterfacei(var0, 37602, 37621);

         for (int var24 = 0; var24 < var6; var24++) {
            String var26 = GL43C.glGetProgramResourceName(var0, 37602, var24);
            GL43C.glGetProgramResourceiv(var0, 37602, var24, var4, null, var5);
            int var28 = var5.get(0);
            int var30 = GL43C.glGetIntegeri(35368, var28);
            long var32 = GL43C.glGetInteger64i(35369, var28);
            long var34 = GL43C.glGetInteger64i(35370, var28);
            long var36 = mwHiGjWWwk(var30);
            var2.append(' ')
               .append(var26)
               .append('@')
               .append(var28)
               .append("=buf ")
               .append(var30)
               .append(" [")
               .append(var32)
               .append('+')
               .append(var34 == 0L ? "all" : Long.toString(var34))
               .append(" of ")
               .append(var36)
               .append(']');
            long var17 = var34 > 0L ? var34 : (var36 < 0L ? Long.MAX_VALUE : var36 - var32);
            if (var30 == 0) {
               var2.append(" UNBOUND");
            } else if (var17 < var5.get(1)) {
               var2.append(" SMALLER THAN THE BLOCK (").append(var5.get(1)).append(')');
            }
         }

         mOQLZHtenO(var2.toString());
         var2.setLength(0);
         var2.append("  uniforms:");
         IntBuffer var25 = var3.ints(37626, 37646, 37629);
         IntBuffer var27 = var3.mallocInt(3);
         IntBuffer var29 = var3.mallocInt(4);
         HashMap var31 = new HashMap();
         var6 = GL43C.glGetProgramInterfacei(var0, 37601, 37621);

         for (int var33 = 0; var33 < var6; var33++) {
            GL43C.glGetProgramResourceiv(var0, 37601, var33, var25, null, var27);
            if (var27.get(2) == -1 && var27.get(1) >= 0) {
               String var12 = GL43C.glGetProgramResourceName(var0, 37601, var33);
               int var35 = var27.get(0);
               if (var35 == 36296) {
                  GL43C.glGetUniformuiv(var0, var27.get(1), var29);
                  int[] var14 = new int[]{var29.get(0), var29.get(1), var29.get(2), var29.get(3)};
                  var31.put(var12, var14);
                  var2.append(' ')
                     .append(var12)
                     .append("=(")
                     .append(Integer.toUnsignedString(var14[0]))
                     .append(' ')
                     .append(Integer.toUnsignedString(var14[1]))
                     .append(' ')
                     .append(Integer.toUnsignedString(var14[2]))
                     .append(' ')
                     .append(Integer.toUnsignedString(var14[3]))
                     .append(')');
               } else {
                  GL43C.glGetUniformiv(var0, var27.get(1), var29);
                  var2.append(' ').append(var12).append("=unit/int ").append(var29.get(0));
               }
            }
         }

         mOQLZHtenO(var2.toString());
         mIJxsjNuNn(var1, var31);
      } catch (Throwable var20) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var19) {
               var20.addSuppressed(var19);
            }
         }

         throw var20;
      }

      if (var3 != null) {
         var3.close();
      }
   }

   private static void mIJxsjNuNn(Map<String, CJGeaUVVPo.NDsrBMRQmh> var0, Map<String, int[]> var1) {
      CJGeaUVVPo.NDsrBMRQmh var2 = (CJGeaUVVPo.NDsrBMRQmh)var0.get("Refs");
      CJGeaUVVPo.NDsrBMRQmh var3 = (CJGeaUVVPo.NDsrBMRQmh)var0.get("Arena");

      for (String var7 : new String[]{"waterRun", "modelRun"}) {
         int[] var8 = (int[])var1.get(var7);
         if (var8 != null && var2 != null && var3 != null) {
            boolean var9 = var7.equals("waterRun");
            long var10 = var2.usable() / 4L;
            long var12 = Integer.toUnsignedLong(var8[0]);
            long var14 = Integer.toUnsignedLong(var8[1]);
            if (var12 + var14 > var10) {
               mOQLZHtenO("  CHECK FAILED " + var7 + ": refs " + var12 + " + " + var14 + " past the refs buffer (" + var10 + " words)");
            } else {
               int[] var16 = read(var2.buffer, var2.start, (int)var12, (int)Math.min(var14, 1048576L));
               long var17 = var3.usable() / 4L;
               long var19 = 0L;
               int var21 = 0;

               for (int var25 : var16) {
                  long var26 = Integer.toUnsignedLong(var25) >>> (var9 ? 7 : 6);
                  long var28 = var25 & (var9 ? 127 : 63);
                  long var30 = (var26 + var28) * (var9 ? 4 : 8);
                  var19 = Math.max(var19, var30);
                  if (var30 > var17) {
                     var21++;
                  }
               }

               mOQLZHtenO(
                  "  check "
                     + var7
                     + ": "
                     + var16.length
                     + " refs, furthest arena word "
                     + var19
                     + " of "
                     + var17
                     + (var21 > 0 ? ", CHECK FAILED: " + var21 + " refs past the arena" : ", ok")
               );
            }
         }
      }

      int[] var32 = (int[])var1.get("listMode");
      CJGeaUVVPo.NDsrBMRQmh var33 = (CJGeaUVVPo.NDsrBMRQmh)var0.get("VisibleIn");
      CJGeaUVVPo.NDsrBMRQmh var34 = (CJGeaUVVPo.NDsrBMRQmh)var0.get("ListArgs");
      CJGeaUVVPo.NDsrBMRQmh var35 = (CJGeaUVVPo.NDsrBMRQmh)var0.get("ListArgs2");
      if (var32 != null && var33 != null && var34 != null && var35 != null) {
         int var36 = read(var34.buffer, var34.start, 0, 1)[0];
         int var38 = read(var35.buffer, var35.start, 0, 1)[0];
         long var40 = (Integer.toUnsignedLong(var36) + Integer.toUnsignedLong(var38)) / 6L;
         long var42 = var33.usable() / 16L;
         mOQLZHtenO(
            "  check list: early index count "
               + Integer.toUnsignedString(var36)
               + ", late "
               + Integer.toUnsignedString(var38)
               + ", quads "
               + var40
               + " of "
               + var42
               + " visible slots"
               + (var40 > var42 ? ", CHECK FAILED: past the visible list" : ", ok")
         );
      }

      CJGeaUVVPo.NDsrBMRQmh var37 = (CJGeaUVVPo.NDsrBMRQmh)var0.get("Args");
      if (var37 != null && var0.containsKey("Visible")) {
         int[] var39 = read(var37.buffer, var37.start, 0, 9);
         long var41 = ((CJGeaUVVPo.NDsrBMRQmh)var0.get("Visible")).usable() / 16L;
         mOQLZHtenO(
            "  check task: used "
               + Integer.toUnsignedString(var39[5])
               + ", capacity "
               + Integer.toUnsignedString(var39[6])
               + ", deferred "
               + Integer.toUnsignedString(var39[7])
               + " of "
               + Integer.toUnsignedString(var39[8])
               + ", visible slots "
               + var41
               + (Integer.toUnsignedLong(var39[6]) > var41 ? ", CHECK FAILED: capacity past the visible list" : ", ok")
         );
      }
   }

   public static void mllJDfLTvR() {
      on = false;
      if (out != null) {
         mOQLZHtenO("trace off");
         out.close();
         out = null;
      }

      if (callback != null) {
         GL43C.glDebugMessageCallback(null, 0L);
         callback.free();
         callback = null;
      }
   }

   private record NDsrBMRQmh(String name, int binding, int buffer, long start, long size, long bufferSize, int needs) {
      long usable() {
         long var1 = this.bufferSize < 0L ? Long.MAX_VALUE : this.bufferSize - this.start;
         return this.size > 0L ? Math.min(this.size, var1) : var1;
      }
   }
}
