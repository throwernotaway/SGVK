package mobius.sgvulkanite.pb2026c75;

import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mobius.seedgen.p36a3510a.CajPVdwCXO;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.p9b923859.CPxCaHxYRh;
import mobius.sgvulkanite.p9defe60e.CRGVAdpMFZ;
import mobius.sgvulkanite.p9defe60e.CpHSGxqZyq;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.biome.Biome;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL43C;
import org.lwjgl.system.MemoryUtil;

public final class CbdkYGMmtY implements CRGVAdpMFZ {
   private static final int flXplEmYSd = 64;
   private static final int fnuNWXRliu = 4;
   private static final int fBDNDjplep = 32;
   private static final int fqEqUqBvMB = 4;
   private static final Pattern fdpRsAjajJ = Pattern.compile("layout\\(push_constant\\) uniform Push \\{(.*?)\\};", 32);
   private final CrSrKpLGkb.NyfyqvTKvY program;
   private final int mode;
   private final int count;
   private final int fiARxYVdwy;
   private final int data;
   private final int fXcGdFoYfZ;
   private final long fMtlnQiOXp;
   private final CbdkYGMmtY.NgpruuMDVv[] fRuHCmdkNw = new CbdkYGMmtY.NgpruuMDVv[4];
   private final ConcurrentLinkedQueue<CRGVAdpMFZ.NFYeNeHRUL> fspylIdiYs = new ConcurrentLinkedQueue<>();
   private final AtomicLong foEiLGQLBI = new AtomicLong();
   private final String fhNIWzHOQf;
   private final List<Holder<Biome>> fyBauvgiWk = new ArrayList<>();
   private final ByteBuffer fqfggTjPNM = MemoryUtil.memAlloc(524288);
   private final ByteBuffer fGbkLuneFK = MemoryUtil.memAlloc(2048);
   private volatile boolean fwfQeSAtmf;
   private final CRGVAdpMFZ.NQAJYHzWiM compiled;
   private final CajPVdwCXO fJvGcXwnda;
   private final @Nullable ByteBuffer hostBytes;

   private CbdkYGMmtY(CRGVAdpMFZ.NQAJYHzWiM var1) {
      CajPVdwCXO var2 = var1.program();
      this.compiled = var1;
      this.fJvGcXwnda = var2;
      long var3 = 84032L * var2.hostInputCount() * 4L;
      this.hostBytes = var3 > 0L ? MemoryUtil.memAlloc((int)var3) : null;
      this.fhNIWzHOQf = var1.description();
      this.fMtlnQiOXp = var2.interpolates() ? 289L * var2.gridFloatsPerColumn() : 0L;

      for (Object var6 : var2.biomes) {
         this.fyBauvgiWk.add((Holder<Biome>)var6);
      }

      this.program = CrSrKpLGkb.program(mWXhhWteRm(var2.source), "seedgen-density.comp");
      this.mode = GL43C.glGetUniformLocation(this.program.id(), "mode");
      this.count = GL43C.glGetUniformLocation(this.program.id(), "count");
      this.fiARxYVdwy = GL43C.glGetUniformLocation(this.program.id(), "pad0");
      this.data = CrSrKpLGkb.buffer(var2.data.length * 4L, 35044);
      GL43C.glBindBuffer(36663, this.data);
      GL43C.glBufferSubData(36663, 0L, var2.data);
      GL43C.glBindBuffer(36663, 0);
      this.fXcGdFoYfZ = CrSrKpLGkb.buffer(16L, 35048);

      for (int var7 = 0; var7 < 4; var7++) {
         CbdkYGMmtY.NgpruuMDVv var8 = new CbdkYGMmtY.NgpruuMDVv();
         var8.fuSBOdXbay = CrSrKpLGkb.buffer(2048L, 35048);
         var8.fzkaeEtrkP = CrSrKpLGkb.buffer(Math.max(16L, this.fMtlnQiOXp * 64L * 4L), 35050);
         var8.fPRlmzFmzu = CrSrKpLGkb.buffer(524288L, 35041);
         var8.outMap = CrSrKpLGkb.mapped(524288L);
         if (var3 > 0L) {
            var8.fhzEExiOSK = CrSrKpLGkb.buffer(var3, 35048);
         }

         this.fRuHCmdkNw[var7] = var8;
      }

      CrSrKpLGkb.forgetProgram();
   }

   private static String mWXhhWteRm(String var0) {
      Matcher var1 = fdpRsAjajJ.matcher(var0);
      if (!var1.find()) {
         return var0;
      }

      StringBuilder var2 = new StringBuilder();

      for (String var6 : var1.group(1).split(";")) {
         if (!var6.isBlank()) {
            var2.append("uniform ").append(var6.trim()).append(";\n");
         }
      }

      return var0.substring(0, var1.start()) + var2 + var0.substring(var1.end());
   }

   public static CompletableFuture<CRGVAdpMFZ> start(ServerLevel var0, int var1) {
      CompletableFuture var2 = new CompletableFuture();
      Thread var3 = new Thread(() -> {
         CPxCaHxYRh.mDZDJzruHa();
         long var3x = System.nanoTime();

         CRGVAdpMFZ.NQAJYHzWiM var5;
         try {
            var5 = CRGVAdpMFZ.compile(var0, var1);
         } catch (RuntimeException | LinkageError var7) {
            SGVulkanite.LOGGER.warn("SGVK D0220 {}", var0.dimension().identifier(), var7);
            var2.complete(null);
            return;
         }

         if (var5 == null) {
            var2.complete(null);
         } else {
            Minecraft.getInstance().execute(() -> {
               if (!CrSrKpLGkb.available()) {
                  var2.complete(null);
               } else {
                  try {
                     CbdkYGMmtY var4 = new CbdkYGMmtY(var5);
                     SGVulkanite.LOGGER.info("SGVK D0221 {} {} {}", new Object[]{var5.dimension(), var5.description(), (System.nanoTime() - var3x) / 1000000L});
                     var2.complete(var4);
                  } catch (RuntimeException var5x) {
                     SGVulkanite.LOGGER.warn("SGVK D0222 {}", var5.dimension(), var5x);
                     CrSrKpLGkb.forgetProgram();
                     var2.complete(null);
                  }
               }
            });
         }
      }, "SGVulkanite GPU terrain compiler");
      var3.setDaemon(true);
      var3.start();
      return var2;
   }

   @Override
   public CRGVAdpMFZ.NFYeNeHRUL request(int var1, int var2, int var3) {
      CRGVAdpMFZ.NFYeNeHRUL var4 = new CRGVAdpMFZ.NFYeNeHRUL(var1, var2, var3);
      if (this.fwfQeSAtmf) {
         var4.complete(null);
      } else {
         CRGVAdpMFZ.queue(this.fJvGcXwnda, var4, this.fMtlnQiOXp > 0L && var3 < 4 ? 32 * var3 / 4 + 1 : 0, this.fspylIdiYs, () -> this.fwfQeSAtmf);
      }

      return var4;
   }

   @Override
   public long tilesDone() {
      return this.foEiLGQLBI.get();
   }

   @Override
   public String description() {
      return this.fhNIWzHOQf;
   }

   @Override
   public void pump() {
      if (!this.fwfQeSAtmf && RenderSystem.isOnRenderThread()) {
         this.mlOagFAfWn();
         int var1 = 0;

         for (CbdkYGMmtY.NgpruuMDVv var5 : this.fRuHCmdkNw) {
            if (var5.fuEXusXlkF != 0L) {
               var1 += var5.fnjzuRDjgu.size();
            }
         }

         int var8 = CRGVAdpMFZ.NyZgbJMtzR.mFuTiAEFij(var1, 256);
         boolean var9 = false;

         for (CbdkYGMmtY.NgpruuMDVv var7 : this.fRuHCmdkNw) {
            if (this.fspylIdiYs.isEmpty() || var8 <= 0) {
               break;
            }

            if (var7.fuEXusXlkF == 0L) {
               var8 -= this.mmdGODAzZa(var7, var8);
               var9 = true;
            }
         }

         if (var9) {
            CrSrKpLGkb.forgetProgram();
         }
      }
   }

   private void mlOagFAfWn() {
      for (CbdkYGMmtY.NgpruuMDVv var4 : this.fRuHCmdkNw) {
         if (var4.fuEXusXlkF != 0L) {
            int var5 = GL43C.glClientWaitSync(var4.fuEXusXlkF, 0, 0L);
            if (var5 == 37146 || var5 == 37148) {
               GL43C.glDeleteSync(var4.fuEXusXlkF);
               var4.fuEXusXlkF = 0L;
               int var6 = var4.fnjzuRDjgu.size();
               if (var4.outMap != null) {
                  MemoryUtil.memCopy(MemoryUtil.memAddress(var4.outMap.map()), MemoryUtil.memAddress(this.fqfggTjPNM.clear()), var6 * 1024 * 8L);
                  this.fqfggTjPNM.limit(var6 * 1024 * 8);
               } else {
                  CrSrKpLGkb.read(var4.fPRlmzFmzu, 0L, this.fqfggTjPNM.clear().limit(var6 * 1024 * 8));
               }

               IntBuffer var7 = this.fqfggTjPNM.asIntBuffer();

               for (int var8 = 0; var8 < var6; var8++) {
                  int[] var9 = new int[1024];
                  var7.get(var8 * 1024 * 2, var9);
                  Holder[] var10 = null;
                  if (!this.fyBauvgiWk.isEmpty()) {
                     var10 = new Holder[1024];

                     for (int var11 = 0; var11 < 1024; var11++) {
                        int var12 = var7.get(var8 * 1024 * 2 + 1024 + var11);
                        var10[var11] = var12 >= 0 && var12 < this.fyBauvgiWk.size() ? this.fyBauvgiWk.get(var12) : null;
                     }
                  }

                  var4.fnjzuRDjgu.get(var8).complete(var9, var10);
               }

               this.foEiLGQLBI.addAndGet(var6);
               CRGVAdpMFZ.NyZgbJMtzR.fkWCATXqoE.incrementAndGet();
               CRGVAdpMFZ.NyZgbJMtzR.fPRZHrRbhb.addAndGet(var6);
               var4.fnjzuRDjgu.clear();
            }
         }
      }
   }

   private int mmdGODAzZa(CbdkYGMmtY.NgpruuMDVv var1, int var2) {
      ByteBuffer var3 = this.fGbkLuneFK.clear();

      CRGVAdpMFZ.NFYeNeHRUL var4;
      while (var1.fnjzuRDjgu.size() < Math.min(var2, 64) && (var4 = this.fspylIdiYs.poll()) != null) {
         if (var4.mtVrJabJUC()) {
            int var5 = var1.fnjzuRDjgu.size() * 16;
            var3.putInt(var5, var4.faWxycVqRt)
               .putInt(var5 + 4, var4.fIjCbmUyTc)
               .putInt(var5 + 8, var4.fDrgxXGFGm)
               .putInt(var5 + 12, var1.fnjzuRDjgu.size() * 1024 * 2);
            var1.fnjzuRDjgu.add(var4);
         }
      }

      int var11 = var1.fnjzuRDjgu.size();
      boolean var6 = false;

      for (int var7 = 0; var7 < var11; var7++) {
         CRGVAdpMFZ.NFYeNeHRUL var8 = var1.fnjzuRDjgu.get(var7);
         boolean var9 = this.fMtlnQiOXp > 0L && var8.fDrgxXGFGm < 4;
         var6 |= var9;
         int var10 = (var11 + var7) * 16;
         var3.putInt(var10, var8.faWxycVqRt)
            .putInt(var10 + 4, var8.fIjCbmUyTc)
            .putInt(var10 + 8, var9 ? 32 * var8.fDrgxXGFGm / 4 + 1 : 0)
            .putInt(var10 + 12, var9 ? (int)(var7 * this.fMtlnQiOXp) : -1);
      }

      CrSrKpLGkb.write(var1.fuSBOdXbay, 0L, var3.limit(var11 * 32));
      if (var1.fhzEExiOSK != 0 && this.hostBytes != null) {
         int var12 = 1313 * this.fJvGcXwnda.hostInputCount();
         FloatBuffer var15 = this.hostBytes.clear().asFloatBuffer();

         for (int var16 = 0; var16 < var11; var16++) {
            float[] var17 = var1.fnjzuRDjgu.get(var16).inputs;
            if (var17 != null) {
               var15.put(var16 * var12, var17);
            }
         }

         CrSrKpLGkb.write(var1.fhzEExiOSK, 0L, this.hostBytes.limit(var11 * var12 * 4));
      }

      this.program.use();
      CrSrKpLGkb.bind(0, this.data, 0L, -1L);
      CrSrKpLGkb.bind(1, var1.fuSBOdXbay, 0L, -1L);
      CrSrKpLGkb.bind(2, var1.fPRlmzFmzu, 0L, -1L);
      CrSrKpLGkb.bind(3, var6 ? var1.fzkaeEtrkP : this.fXcGdFoYfZ, 0L, -1L);
      if (var1.fhzEExiOSK != 0) {
         CrSrKpLGkb.bind(4, var1.fhzEExiOSK, 0L, -1L);
      }

      if (var6) {
         int var13 = var11 * 289;
         GL43C.glUniform1i(this.mode, 4);
         GL43C.glUniform1i(this.count, var13);
         GL43C.glUniform1i(this.fiARxYVdwy, var11);
         CrSrKpLGkb.dispatch((var13 + 63) / 64, 1);
         CrSrKpLGkb.barrier();
      }

      int var14 = var11 * 1024;
      GL43C.glUniform1i(this.mode, 1);
      GL43C.glUniform1i(this.count, var14);
      GL43C.glUniform1i(this.fiARxYVdwy, var6 ? var11 : 0);
      CrSrKpLGkb.dispatch((var14 + 63) / 64, 1);
      GL43C.glMemoryBarrier(512);
      if (var1.outMap != null) {
         CrSrKpLGkb.copy(var1.fPRlmzFmzu, 0L, var1.outMap.id(), 0L, var14 * 8L);
      }

      var1.fuEXusXlkF = GL43C.glFenceSync(37143, 0);
      return var11;
   }

   @Override
   public void explain(int var1, int var2, int var3, int var4) {
      if (!this.fwfQeSAtmf && this.fJvGcXwnda.hostInputCount() == 0) {
         Thread var5 = new Thread(
            () -> CpHSGxqZyq.mXSTcIOlfw(
               this.compiled,
               (var1xx, var2xx, var3xx, var4xx, var5x) -> {
                  CrSrKpLGkb.NyfyqvTKvY var6 = var1xx == this.compiled.program()
                     ? null
                     : CrSrKpLGkb.programLater(mWXhhWteRm(var1xx.source), "seedgen-density-probe.comp");
                  return CompletableFuture.<float[]>supplyAsync(() -> {
                     if (this.fwfQeSAtmf) {
                        if (var6 != null) {
                           var6.delete();
                        }

                        throw new IllegalStateException("gpu terrain closed");
                     } else {
                        return this.dispatchOnce(var1xx, var6, var2xx, var3xx, var4xx, var5x);
                     }
                  }, Minecraft.getInstance()).join();
               },
               var1,
               var2,
               var3,
               var4
            ),
            "SGVulkanite gpu explain"
         );
         var5.setDaemon(true);
         var5.setPriority(1);
         var5.start();
      }
   }

   private float[] dispatchOnce(CajPVdwCXO var1, CrSrKpLGkb.@Nullable NyfyqvTKvY var2, int var3, int var4, int[] var5, int var6) {
      boolean var7 = var1 == this.compiled.program();
      CrSrKpLGkb.NyfyqvTKvY var8 = var7 ? this.program : (var2 != null ? var2 : CrSrKpLGkb.program(mWXhhWteRm(var1.source), "seedgen-density-probe.comp"));
      int var9 = this.data;
      if (!var7) {
         var9 = CrSrKpLGkb.buffer(var1.data.length * 4L, 35044);
         CrSrKpLGkb.write(var9, 0L, var1.data);
      }

      int var10 = CrSrKpLGkb.buffer(var5.length * 4L, 35048);
      CrSrKpLGkb.write(var10, 0L, var5);
      int var11 = CrSrKpLGkb.buffer(Math.max(16L, var6 * 4L), 35050);
      ByteBuffer var12 = MemoryUtil.memAlloc(var6 * 4);

      try {
         var8.use();
         CrSrKpLGkb.bind(0, var9, 0L, -1L);
         CrSrKpLGkb.bind(1, var10, 0L, -1L);
         CrSrKpLGkb.bind(2, this.fXcGdFoYfZ, 0L, -1L);
         CrSrKpLGkb.bind(3, var11, 0L, -1L);
         GL43C.glUniform1i(GL43C.glGetUniformLocation(var8.id(), "mode"), var3);
         GL43C.glUniform1i(GL43C.glGetUniformLocation(var8.id(), "count"), var4);
         GL43C.glUniform1i(GL43C.glGetUniformLocation(var8.id(), "pad0"), 0);
         CrSrKpLGkb.dispatch((var4 + 63) / 64, 1);
         GL43C.glMemoryBarrier(512);
         GL43C.glFinish();
         CrSrKpLGkb.read(var11, 0L, var12);
         float[] var13 = new float[var6];
         var12.clear().asFloatBuffer().get(var13);
         return var13;
      } finally {
         MemoryUtil.memFree(var12);
         GL43C.glDeleteBuffers(new int[]{var10, var11});
         if (!var7) {
            GL43C.glDeleteBuffers(var9);
            var8.delete();
         }

         CrSrKpLGkb.forgetProgram();
      }
   }

   @Override
   public void close() {
      this.fwfQeSAtmf = true;
      Runnable var1 = () -> {
         for (CbdkYGMmtY.NgpruuMDVv var4 : this.fRuHCmdkNw) {
            if (var4.fuEXusXlkF != 0L) {
               GL43C.glDeleteSync(var4.fuEXusXlkF);
            }

            var4.fnjzuRDjgu.forEach(var0 -> var0.complete(null));
            GL43C.glDeleteBuffers(new int[]{var4.fuSBOdXbay, var4.fPRlmzFmzu, var4.fzkaeEtrkP});
            if (var4.fhzEExiOSK != 0) {
               GL43C.glDeleteBuffers(var4.fhzEExiOSK);
            }

            if (var4.outMap != null) {
               GL43C.glDeleteBuffers(var4.outMap.id());
            }
         }

         CRGVAdpMFZ.NFYeNeHRUL var5;
         while ((var5 = this.fspylIdiYs.poll()) != null) {
            var5.complete(null);
         }

         this.program.delete();
         GL43C.glDeleteBuffers(new int[]{this.data, this.fXcGdFoYfZ});
         MemoryUtil.memFree(this.fqfggTjPNM);
         MemoryUtil.memFree(this.fGbkLuneFK);
         if (this.hostBytes != null) {
            MemoryUtil.memFree(this.hostBytes);
         }
      };
      if (RenderSystem.isOnRenderThread()) {
         var1.run();
      } else {
         RenderSystem.queueFencedTask(var1::run);
      }
   }

   private static final class NgpruuMDVv {
      int fuSBOdXbay;
      int fPRlmzFmzu;
      CrSrKpLGkb.@Nullable NUQDYBKAcx outMap;
      int fzkaeEtrkP;
      int fhzEExiOSK;
      long fuEXusXlkF;
      final List<CRGVAdpMFZ.NFYeNeHRUL> fnjzuRDjgu = new ArrayList<>();
   }
}
