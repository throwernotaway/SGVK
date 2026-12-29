package mobius.sgvulkanite.pb2026c75;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.backend.api.GpuDeviceBackend;
import com.mojang.renderpearl.backend.opengl.GlBuffer;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.mixin.GpuDeviceAccessor;
import net.minecraft.client.Minecraft;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.ARBBufferStorage;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL43C;
import org.lwjgl.opengl.GL44C;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.opengl.KHRParallelShaderCompile;

public final class CrSrKpLGkb {
   private static final Pattern fAlnAbsoOX = Pattern.compile("layout\\(push_constant\\) uniform Push \\{(.*?)\\};", 32);
   private static final Pattern fcpmXNNcHz = Pattern.compile("(uvec4|ivec4)\\s+(\\w+)\\s*;");
   private static final String fueHcDOoKI = "#extension GL_ARB_compute_shader : require\n#extension GL_ARB_shader_storage_buffer_object : require\n";
   public static final String[] HEADERS = new String[]{
      "#version 430\n",
      "#version 420\n#extension GL_ARB_compute_shader : require\n#extension GL_ARB_shader_storage_buffer_object : require\n",
      "#version 330\n#extension GL_ARB_compute_shader : require\n#extension GL_ARB_shader_storage_buffer_object : require\n#extension GL_ARB_shading_language_420pack : require\n"
   };
   private static boolean fJldfADjRr;
   private static int fUYWfjfFnW;
   private static final Map<Class<?>, Field> fmjQcgFkDB = new HashMap<>();
   public static final boolean MAPPED = !"false".equals(System.getProperty("sgvulkanite.glmapped"));

   private CrSrKpLGkb() {
   }

   public static boolean available() {
      return mfdovcsfvH();
   }

   public static boolean isGl(Object var0) {
      return var0.getClass().getPackageName().equals(GlBuffer.class.getPackageName());
   }

   private static boolean mfdovcsfvH() {
      if (RenderSystem.tryGetDevice() == null) {
         return false;
      }

      GpuDeviceBackend var0 = ((GpuDeviceAccessor)RenderSystem.getDevice()).sgvulkanite$backend();
      if (!isGl(var0)) {
         return false;
      }

      GLCapabilities var1 = GL.getCapabilities();
      fJldfADjRr = var1.OpenGL43;
      fUYWfjfFnW = 0;
      boolean var2 = var1.OpenGL43
         || var1.GL_ARB_compute_shader
            && var1.GL_ARB_shader_storage_buffer_object
            && var1.GL_ARB_shading_language_420pack
            && var1.GL_ARB_clear_buffer_object
            && var1.GL_ARB_draw_indirect
            && var1.GL_ARB_shader_image_load_store;
      if (var2 && (var1.OpenGL45 || var1.GL_ARB_clip_control)) {
         return GL43C.glGetInteger(37083) >= 12 && GL43C.glGetInteger(37085) >= 12;
      }

      SGVulkanite.LOGGER
         .info(
            "SGVK D0212 {} {} {} {} {} {} {}",
            new Object[]{
               GL43C.glGetString(7938),
               var1.GL_ARB_compute_shader,
               var1.GL_ARB_shader_storage_buffer_object,
               var1.GL_ARB_shading_language_420pack,
               var1.GL_ARB_clear_buffer_object,
               var1.GL_ARB_shader_image_load_store,
               var1.GL_ARB_clip_control
            }
         );
      return false;
   }

   public static String toGl(String var0, int var1) {
      String var2 = var0.replaceFirst("#version 450\n", HEADERS[var1]);
      Matcher var3 = fAlnAbsoOX.matcher(var2);
      if (!var3.find()) {
         return var2;
      }

      StringBuilder var4 = new StringBuilder();
      Matcher var5 = fcpmXNNcHz.matcher(var3.group(1));

      while (var5.find()) {
         var4.append("uniform ").append(var5.group(1)).append(' ').append(var5.group(2)).append(";\n");
      }

      return var2.substring(0, var3.start()) + var4 + var2.substring(var3.end());
   }

   public static CrSrKpLGkb.NyfyqvTKvY program(String var0, String var1) {
      int var2 = 0;
      StringBuilder var3 = new StringBuilder();
      int var4 = fJldfADjRr ? 0 : HEADERS.length - 1;

      for (int var5 = fUYWfjfFnW; var5 <= var4 && var2 == 0; var5++) {
         int var6 = GL43C.glCreateShader(37305);
         GL43C.glShaderSource(var6, toGl(var0, var5));
         GL43C.glCompileShader(var6);
         if (GL43C.glGetShaderi(var6, 35713) == 0) {
            var3.append(HEADERS[var5].lines().findFirst().orElse("")).append(": ").append(GL43C.glGetShaderInfoLog(var6)).append('\n');
            GL43C.glDeleteShader(var6);
         } else {
            var2 = var6;
            if (var5 != fUYWfjfFnW) {
               SGVulkanite.LOGGER.info("SGVK D0213 {}", HEADERS[var5].lines().findFirst().orElse(""));
            }

            fUYWfjfFnW = var5;
         }
      }

      if (var2 == 0) {
         throw new IllegalStateException("Compiling " + var1 + " for opengl:\n" + var3);
      }

      int var7 = GL43C.glCreateProgram();
      GL43C.glAttachShader(var7, var2);
      GL43C.glLinkProgram(var7);
      GL43C.glDeleteShader(var2);
      return mbuoFTEsYB(var7, var0, var1);
   }

   private static CrSrKpLGkb.NyfyqvTKvY mbuoFTEsYB(int var0, String var1, String var2) {
      if (GL43C.glGetProgrami(var0, 35714) == 0) {
         String var9 = GL43C.glGetProgramInfoLog(var0);
         GL43C.glDeleteProgram(var0);
         throw new IllegalStateException("Linking " + var2 + " for opengl: " + var9);
      }

      Matcher var3 = fAlnAbsoOX.matcher(var1);
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      if (var3.find()) {
         Matcher var6 = fcpmXNNcHz.matcher(var3.group(1));

         while (var6.find()) {
            var4.add(var6.group(2));
            var5.add(var6.group(1).equals("uvec4"));
         }
      }

      int[] var10 = new int[var4.size()];
      boolean[] var7 = new boolean[var4.size()];

      for (int var8 = 0; var8 < var10.length; var8++) {
         var10[var8] = GL43C.glGetUniformLocation(var0, (CharSequence)var4.get(var8));
         var7[var8] = (Boolean)var5.get(var8);
      }

      return new CrSrKpLGkb.NyfyqvTKvY(var0, var4.toArray(new String[0]), var10, var7);
   }

   public static CrSrKpLGkb.NyfyqvTKvY programLater(String var0, String var1) {
      Minecraft var2 = Minecraft.getInstance();
      int[] var3 = CompletableFuture.<int[]>supplyAsync(() -> {
         if (!GL.getCapabilities().GL_KHR_parallel_shader_compile) {
            return null;
         }

         KHRParallelShaderCompile.glMaxShaderCompilerThreadsKHR(-1);
         int var1x = GL43C.glCreateShader(37305);
         GL43C.glShaderSource(var1x, toGl(var0, fUYWfjfFnW));
         GL43C.glCompileShader(var1x);
         return new int[]{var1x, 0};
      }, var2).join();
      if (var3 == null) {
         return CompletableFuture.<CrSrKpLGkb.NyfyqvTKvY>supplyAsync(() -> program(var0, var1), var2).join();
      }

      mmuWYWgnCo(var3[0], true);
      var3[1] = CompletableFuture.<Integer>supplyAsync(() -> {
         if (GL43C.glGetShaderi(var3[0], 35713) == 0) {
            String var3x = GL43C.glGetShaderInfoLog(var3[0]);
            GL43C.glDeleteShader(var3[0]);
            throw new IllegalStateException("Compiling " + var1 + " for opengl: " + var3x);
         } else {
            int var2x = GL43C.glCreateProgram();
            GL43C.glAttachShader(var2x, var3[0]);
            GL43C.glLinkProgram(var2x);
            GL43C.glDeleteShader(var3[0]);
            return var2x;
         }
      }, var2).join();
      mmuWYWgnCo(var3[1], false);
      return CompletableFuture.<CrSrKpLGkb.NyfyqvTKvY>supplyAsync(() -> mbuoFTEsYB(var3[1], var0, var1), var2).join();
   }

   private static void mmuWYWgnCo(int var0, boolean var1) {
      long var2 = System.nanoTime();

      while (System.nanoTime() - var2 < 120000000000L) {
         boolean var4 = CompletableFuture.<Boolean>supplyAsync(
               () -> (var1 ? GL43C.glGetShaderi(var0, 37297) : GL43C.glGetProgrami(var0, 37297)) == 1, Minecraft.getInstance()
            )
            .join();
         if (var4) {
            return;
         }

         try {
            Thread.sleep(16L);
         } catch (InterruptedException var6) {
            Thread.currentThread().interrupt();
            return;
         }
      }
   }

   public static void forgetProgram() {
      if (RenderSystem.tryGetDevice() != null) {
         GpuDeviceBackend var0 = ((GpuDeviceAccessor)RenderSystem.getDevice()).sgvulkanite$backend();

         try {
            Object var1 = mXPEcBUdsY(var0.getClass(), "encoder").get(var0);
            if (var1 != null) {
               mXPEcBUdsY(var1.getClass(), "lastProgram").set(var1, null);
            }
         } catch (ReflectiveOperationException var2) {
            throw new IllegalStateException("Blaze3D opengl encoder changed", var2);
         }
      }
   }

   public static void forgetState() {
      if (RenderSystem.tryGetDevice() != null) {
         GpuDeviceBackend var0 = ((GpuDeviceAccessor)RenderSystem.getDevice()).sgvulkanite$backend();
         if (isGl(var0)) {
            try {
               Object var1 = mXPEcBUdsY(var0.getClass(), "encoder").get(var0);
               if (var1 != null) {
                  for (String var5 : new String[]{"lastProgram", "lastPipeline"}) {
                     mXPEcBUdsY(var1.getClass(), var5).set(var1, null);
                  }
               }
            } catch (ReflectiveOperationException var6) {
               throw new IllegalStateException("Blaze3D opengl encoder changed", var6);
            }
         }
      }
   }

   private static Field mXPEcBUdsY(Class<?> var0, String var1) throws NoSuchFieldException {
      Field var2 = fmjQcgFkDB.get(var0);
      if (var2 != null && var2.getName().equals(var1)) {
         return var2;
      }

      for (Class var3 = var0; var3 != null; var3 = var3.getSuperclass()) {
         try {
            Field var4 = var3.getDeclaredField(var1);
            var4.setAccessible(true);
            fmjQcgFkDB.put(var0, var4);
            return var4;
         } catch (NoSuchFieldException var5) {
         }
      }

      throw new NoSuchFieldException(var0.getName() + "." + var1);
   }

   public static int buffer(long var0, int var2) {
      int var3 = GL43C.glGenBuffers();
      GL43C.glBindBuffer(36663, var3);
      GL43C.glBufferData(36663, var0, var2);
      GL43C.glBindBuffer(36663, 0);
      return var3;
   }

   public static CrSrKpLGkb.@Nullable NUQDYBKAcx mapped(long var0) {
      GLCapabilities var2 = GL.getCapabilities();
      if (MAPPED && (var2.OpenGL44 || var2.GL_ARB_buffer_storage)) {
         short var3 = 193;
         int var4 = GL43C.glGenBuffers();
         GL43C.glBindBuffer(36663, var4);
         if (var2.OpenGL44) {
            GL44C.glBufferStorage(36663, var0, var3 | 512);
         } else {
            ARBBufferStorage.glBufferStorage(36663, var0, var3 | 512);
         }

         ByteBuffer var5 = GL43C.glMapBufferRange(36663, 0L, var0, var3);
         GL43C.glBindBuffer(36663, 0);
         if (var5 == null) {
            GL43C.glDeleteBuffers(var4);
            return null;
         } else {
            return new CrSrKpLGkb.NUQDYBKAcx(var4, var0, var5.order(ByteOrder.nativeOrder()));
         }
      } else {
         return null;
      }
   }

   public static void zero(int var0, long var1, long var3) {
      GL43C.glBindBuffer(36663, var0);
      if (var3 < 0L) {
         GL43C.glClearBufferData(36663, 33334, 36244, 5125, (IntBuffer)null);
      } else {
         GL43C.glClearBufferSubData(36663, 33334, var1, var3, 36244, 5125, (IntBuffer)null);
      }

      GL43C.glBindBuffer(36663, 0);
   }

   public static void write(int var0, long var1, ByteBuffer var3) {
      GL43C.glBindBuffer(36663, var0);
      GL43C.glBufferSubData(36663, var1, var3);
      GL43C.glBindBuffer(36663, 0);
   }

   public static void write(int var0, long var1, int[] var3) {
      GL43C.glBindBuffer(36663, var0);
      GL43C.glBufferSubData(36663, var1, var3);
      GL43C.glBindBuffer(36663, 0);
   }

   public static void copy(int var0, long var1, int var3, long var4, long var6) {
      GL43C.glBindBuffer(36662, var0);
      GL43C.glBindBuffer(36663, var3);
      GL43C.glCopyBufferSubData(36662, 36663, var1, var4, var6);
      GL43C.glBindBuffer(36662, 0);
      GL43C.glBindBuffer(36663, 0);
   }

   public static void read(int var0, long var1, ByteBuffer var3) {
      GL43C.glBindBuffer(36662, var0);
      GL43C.glGetBufferSubData(36662, var1, var3);
      GL43C.glBindBuffer(36662, 0);
   }

   public static void bind(int var0, int var1, long var2, long var4) {
      if (var4 < 0L) {
         GL43C.glBindBufferBase(37074, var0, var1);
      } else {
         GL43C.glBindBufferRange(37074, var0, var1, var2, var4);
      }
   }

   public static void barrier() {
      GL43C.glMemoryBarrier(-1);
   }

   public static void dispatch(int var0, int var1) {
      GL43C.glDispatchCompute(var0, var1, 1);
   }

   public static void dispatchIndirect(int var0, long var1) {
      GL43C.glBindBuffer(37102, var0);
      GL43C.glDispatchComputeIndirect(var1);
      GL43C.glBindBuffer(37102, 0);
   }

   public static @Nullable Integer handle(Object var0) {
      return var0 instanceof GlBuffer var1 ? var1.handle() : null;
   }

   public record NUQDYBKAcx(int id, long bytes, ByteBuffer map) {
   }

   public record NyfyqvTKvY(int id, String[] names, int[] locations, boolean[] unsigned) {
      public void use() {
         GL43C.glUseProgram(this.id);
      }

      public void push(int... var1) {
         for (int var2 = 0; var2 < this.names.length && var2 * 4 + 3 < var1.length; var2++) {
            if (this.locations[var2] >= 0) {
               if (this.unsigned[var2]) {
                  GL43C.glUniform4ui(this.locations[var2], var1[var2 * 4], var1[var2 * 4 + 1], var1[var2 * 4 + 2], var1[var2 * 4 + 3]);
               } else {
                  GL43C.glUniform4i(this.locations[var2], var1[var2 * 4], var1[var2 * 4 + 1], var1[var2 * 4 + 2], var1[var2 * 4 + 3]);
               }
            }
         }
      }

      public void delete() {
         GL43C.glDeleteProgram(this.id);
      }
   }
}
