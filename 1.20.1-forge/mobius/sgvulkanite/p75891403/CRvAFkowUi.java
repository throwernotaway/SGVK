package mobius.sgvulkanite.p75891403;

import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mobius.seedgen.p6946dc94.CyWlWsVhwU;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.blaze.CPvxafAVlw;
import mobius.sgvulkanite.p3812cd76.CepSnOtSjj;
import mobius.sgvulkanite.p3812cd76.ChBFgklikf;
import mobius.sgvulkanite.pe5bbb577.CChjTdTlJe;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.biome.Biome;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL43C;
import org.lwjgl.system.MemoryUtil;

public final class CRvAFkowUi implements CepSnOtSjj {
   private static final int fwNrXsUFmm = 64;
   private static final int fwlziolZld = 4;
   private static final int ffjYUCwuiU = 32;
   private static final int SLOTS = 4;
   private static final Pattern fAODYRBHRM = Pattern.compile("layout\\(push_constant\\) uniform Push \\{(.*?)\\};", 32);
   private final ChIiMGZwtV.NSlvKCtDTI fnjFTeHpbv;
   private final int mode;
   private final int count;
   private final int fzEVhesmWX;
   private final int data;
   private final int fyZclXXyMs;
   private final long fnySvVbxHV;
   private final CRvAFkowUi.NqRLURkMoZ[] fMFlmxkzYd = new CRvAFkowUi.NqRLURkMoZ[4];
   private final ConcurrentLinkedQueue<CepSnOtSjj.NlcUyqCFmX> fXgKvPvzcI = new ConcurrentLinkedQueue<>();
   private final AtomicLong frAGSlWRCN = new AtomicLong();
   private final String fiOQHOtGRs;
   private final List<Holder<Biome>> fTABkUKiiC = new ArrayList<>();
   private final ByteBuffer fNCercNFoQ = MemoryUtil.memAlloc(524288);
   private final ByteBuffer fUMUTpuWRR = MemoryUtil.memAlloc(2048);
   private volatile boolean fPzxwUzdVG;
   private final CepSnOtSjj.Compiled compiled;

   private CRvAFkowUi(CepSnOtSjj.Compiled var1) {
      CyWlWsVhwU var2 = var1.program();
      this.compiled = var1;
      this.fiOQHOtGRs = var1.description();
      this.fnySvVbxHV = var2.mXiIcsAocf() ? 289L * var2.mfEWobPTkc() : 0L;

      for (Object var4 : var2.biomes) {
         this.fTABkUKiiC.add((Holder<Biome>)var4);
      }

      this.fnjFTeHpbv = ChIiMGZwtV.mJbzhNrtgU(mGApcDiThu(var2.source), "seedgen-density.comp");
      this.mode = GL43C.glGetUniformLocation(this.fnjFTeHpbv.id(), "mode");
      this.count = GL43C.glGetUniformLocation(this.fnjFTeHpbv.id(), "count");
      this.fzEVhesmWX = GL43C.glGetUniformLocation(this.fnjFTeHpbv.id(), "pad0");
      this.data = ChIiMGZwtV.mECyhBIBej(var2.data.length * 4L, 35044);
      GL43C.glBindBuffer(36663, this.data);
      GL43C.glBufferSubData(36663, 0L, var2.data);
      GL43C.glBindBuffer(36663, 0);
      this.fyZclXXyMs = ChIiMGZwtV.mECyhBIBej(16L, 35048);

      for (int var5 = 0; var5 < 4; var5++) {
         CRvAFkowUi.NqRLURkMoZ var6 = new CRvAFkowUi.NqRLURkMoZ();
         var6.fxxriXLFua = ChIiMGZwtV.mECyhBIBej(2048L, 35048);
         var6.fBSJohGfhG = ChIiMGZwtV.mECyhBIBej(Math.max(16L, this.fnySvVbxHV * 64L * 4L), 35050);
         var6.fDVbFwfGpY = ChIiMGZwtV.mECyhBIBej(524288L, 35041);
         var6.outMap = ChIiMGZwtV.mapped(524288L);
         this.fMFlmxkzYd[var5] = var6;
      }

      ChIiMGZwtV.mNHZljMNBP();
   }

   private static String mGApcDiThu(String var0) {
      Matcher var1 = fAODYRBHRM.matcher(var0);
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

   public static CompletableFuture<CepSnOtSjj> start(ServerLevel var0, int var1) {
      CompletableFuture var2 = new CompletableFuture();
      Thread var3 = new Thread(() -> {
         CChjTdTlJe.mJcQcdvBnb();
         long var3x = System.nanoTime();

         CepSnOtSjj.Compiled var5;
         try {
            var5 = CepSnOtSjj.compile(var0, var1);
         } catch (RuntimeException | LinkageError var7) {
            SGVulkanite.LOGGER.warn("SGVK D0220 {}", var0.m_46472_().m_135782_(), var7);
            var2.complete(null);
            return;
         }

         if (var5 == null) {
            var2.complete(null);
         } else {
            Minecraft.m_91087_().execute(() -> {
               if (!ChIiMGZwtV.available()) {
                  var2.complete(null);
               } else {
                  try {
                     CRvAFkowUi var4 = new CRvAFkowUi(var5);
                     SGVulkanite.LOGGER.info("SGVK D0221 {} {} {}", new Object[]{var5.dimension(), var5.description(), (System.nanoTime() - var3x) / 1000000L});
                     var2.complete(var4);
                  } catch (RuntimeException var5x) {
                     SGVulkanite.LOGGER.warn("SGVK D0222 {}", var5.dimension(), var5x);
                     ChIiMGZwtV.mNHZljMNBP();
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
   public CepSnOtSjj.NlcUyqCFmX request(int var1, int var2, int var3) {
      CepSnOtSjj.NlcUyqCFmX var4 = new CepSnOtSjj.NlcUyqCFmX(var1, var2, var3);
      if (this.fPzxwUzdVG) {
         var4.complete(null);
      } else {
         this.fXgKvPvzcI.add(var4);
      }

      return var4;
   }

   @Override
   public long tilesDone() {
      return this.frAGSlWRCN.get();
   }

   @Override
   public String description() {
      return this.fiOQHOtGRs;
   }

   @Override
   public void pump() {
      if (!this.fPzxwUzdVG && RenderSystem.isOnRenderThread()) {
         this.mOgsAeSIKs();
         int var1 = 0;

         for (CRvAFkowUi.NqRLURkMoZ var5 : this.fMFlmxkzYd) {
            if (var5.fDVSUFumZF != 0L) {
               var1 += var5.frQeNlFUzP.size();
            }
         }

         int var8 = CepSnOtSjj.NHFlcEDgrb.mMdUjzPWGY(var1, 256);
         boolean var9 = false;

         for (CRvAFkowUi.NqRLURkMoZ var7 : this.fMFlmxkzYd) {
            if (this.fXgKvPvzcI.isEmpty() || var8 <= 0) {
               break;
            }

            if (var7.fDVSUFumZF == 0L) {
               var8 -= this.msYZSRWdkq(var7, var8);
               var9 = true;
            }
         }

         if (var9) {
            ChIiMGZwtV.mNHZljMNBP();
         }
      }
   }

   private void mOgsAeSIKs() {
      for (CRvAFkowUi.NqRLURkMoZ var4 : this.fMFlmxkzYd) {
         if (var4.fDVSUFumZF != 0L) {
            int var5 = GL43C.glClientWaitSync(var4.fDVSUFumZF, 0, 0L);
            if (var5 == 37146 || var5 == 37148) {
               GL43C.glDeleteSync(var4.fDVSUFumZF);
               var4.fDVSUFumZF = 0L;
               int var6 = var4.frQeNlFUzP.size();
               if (var4.outMap != null) {
                  MemoryUtil.memCopy(MemoryUtil.memAddress(var4.outMap.map()), MemoryUtil.memAddress(this.fNCercNFoQ.clear()), var6 * 1024 * 8L);
                  this.fNCercNFoQ.limit(var6 * 1024 * 8);
               } else {
                  ChIiMGZwtV.read(var4.fDVbFwfGpY, 0L, this.fNCercNFoQ.clear().limit(var6 * 1024 * 8));
               }

               IntBuffer var7 = this.fNCercNFoQ.asIntBuffer();

               for (int var8 = 0; var8 < var6; var8++) {
                  int[] var9 = new int[1024];
                  var7.get(var8 * 1024 * 2, var9);
                  Holder[] var10 = null;
                  if (!this.fTABkUKiiC.isEmpty()) {
                     var10 = new Holder[1024];

                     for (int var11 = 0; var11 < 1024; var11++) {
                        int var12 = var7.get(var8 * 1024 * 2 + 1024 + var11);
                        var10[var11] = var12 >= 0 && var12 < this.fTABkUKiiC.size() ? this.fTABkUKiiC.get(var12) : null;
                     }
                  }

                  var4.frQeNlFUzP.get(var8).complete(var9, var10);
               }

               this.frAGSlWRCN.addAndGet(var6);
               CepSnOtSjj.NHFlcEDgrb.ftzvTrfoja.incrementAndGet();
               CepSnOtSjj.NHFlcEDgrb.fqwCdnScBr.addAndGet(var6);
               var4.frQeNlFUzP.clear();
            }
         }
      }
   }

   private int msYZSRWdkq(CRvAFkowUi.NqRLURkMoZ var1, int var2) {
      ByteBuffer var3 = this.fUMUTpuWRR.clear();

      CepSnOtSjj.NlcUyqCFmX var4;
      while (var1.frQeNlFUzP.size() < Math.min(var2, 64) && (var4 = this.fXgKvPvzcI.poll()) != null) {
         if (var4.mIjhDNweUu()) {
            int var5 = var1.frQeNlFUzP.size() * 16;
            var3.putInt(var5, var4.fkyPcAXKAf)
               .putInt(var5 + 4, var4.fQXlgMIyyY)
               .putInt(var5 + 8, var4.fVieLGCggC)
               .putInt(var5 + 12, var1.frQeNlFUzP.size() * 1024 * 2);
            var1.frQeNlFUzP.add(var4);
         }
      }

      int var11 = var1.frQeNlFUzP.size();
      boolean var6 = false;

      for (int var7 = 0; var7 < var11; var7++) {
         CepSnOtSjj.NlcUyqCFmX var8 = var1.frQeNlFUzP.get(var7);
         boolean var9 = this.fnySvVbxHV > 0L && var8.fVieLGCggC < 4;
         var6 |= var9;
         int var10 = (var11 + var7) * 16;
         var3.putInt(var10, var8.fkyPcAXKAf)
            .putInt(var10 + 4, var8.fQXlgMIyyY)
            .putInt(var10 + 8, var9 ? 32 * var8.fVieLGCggC / 4 + 1 : 0)
            .putInt(var10 + 12, var9 ? (int)(var7 * this.fnySvVbxHV) : -1);
      }

      ChIiMGZwtV.mEYORQSPjH(var1.fxxriXLFua, 0L, var3.limit(var11 * 32));
      this.fnjFTeHpbv.use();
      ChIiMGZwtV.mAMgmrromm(0, this.data, 0L, -1L);
      ChIiMGZwtV.mAMgmrromm(1, var1.fxxriXLFua, 0L, -1L);
      ChIiMGZwtV.mAMgmrromm(2, var1.fDVbFwfGpY, 0L, -1L);
      ChIiMGZwtV.mAMgmrromm(3, var6 ? var1.fBSJohGfhG : this.fyZclXXyMs, 0L, -1L);
      if (var6) {
         int var12 = var11 * 289;
         GL43C.glUniform1i(this.mode, 4);
         GL43C.glUniform1i(this.count, var12);
         GL43C.glUniform1i(this.fzEVhesmWX, var11);
         ChIiMGZwtV.mbpeMCKFJb((var12 + 63) / 64, 1);
         ChIiMGZwtV.mmiwzvMBzf();
      }

      int var13 = var11 * 1024;
      GL43C.glUniform1i(this.mode, 1);
      GL43C.glUniform1i(this.count, var13);
      GL43C.glUniform1i(this.fzEVhesmWX, var6 ? var11 : 0);
      ChIiMGZwtV.mbpeMCKFJb((var13 + 63) / 64, 1);
      GL43C.glMemoryBarrier(512);
      if (var1.outMap != null) {
         ChIiMGZwtV.mNLWCmPKhT(var1.fDVbFwfGpY, 0L, var1.outMap.id(), 0L, var13 * 8L);
      }

      var1.fDVSUFumZF = GL43C.glFenceSync(37143, 0);
      return var11;
   }

   @Override
   public void explain(int var1, int var2, int var3, int var4) {
      if (!this.fPzxwUzdVG) {
         Thread var5 = new Thread(
            () -> ChBFgklikf.mVtYaJyYMG(
               this.compiled,
               (var1xx, var2xx, var3xx, var4xx, var5x) -> {
                  ChIiMGZwtV.NSlvKCtDTI var6 = var1xx == this.compiled.program()
                     ? null
                     : ChIiMGZwtV.monJRUNige(mGApcDiThu(var1xx.source), "seedgen-density-probe.comp");
                  return CompletableFuture.<float[]>supplyAsync(() -> {
                     if (this.fPzxwUzdVG) {
                        if (var6 != null) {
                           var6.delete();
                        }

                        throw new IllegalStateException("gpu terrain closed");
                     } else {
                        return this.dispatchOnce(var1xx, var6, var2xx, var3xx, var4xx, var5x);
                     }
                  }, Minecraft.m_91087_()).join();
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

   private float[] dispatchOnce(CyWlWsVhwU var1, ChIiMGZwtV.@Nullable NSlvKCtDTI var2, int var3, int var4, int[] var5, int var6) {
      boolean var7 = var1 == this.compiled.program();
      ChIiMGZwtV.NSlvKCtDTI var8 = var7
         ? this.fnjFTeHpbv
         : (var2 != null ? var2 : ChIiMGZwtV.mJbzhNrtgU(mGApcDiThu(var1.source), "seedgen-density-probe.comp"));
      int var9 = this.data;
      if (!var7) {
         var9 = ChIiMGZwtV.mECyhBIBej(var1.data.length * 4L, 35044);
         ChIiMGZwtV.mQQkGnuzBg(var9, 0L, var1.data);
      }

      int var10 = ChIiMGZwtV.mECyhBIBej(var5.length * 4L, 35048);
      ChIiMGZwtV.mQQkGnuzBg(var10, 0L, var5);
      int var11 = ChIiMGZwtV.mECyhBIBej(Math.max(16L, var6 * 4L), 35050);
      ByteBuffer var12 = MemoryUtil.memAlloc(var6 * 4);

      try {
         var8.use();
         ChIiMGZwtV.mAMgmrromm(0, var9, 0L, -1L);
         ChIiMGZwtV.mAMgmrromm(1, var10, 0L, -1L);
         ChIiMGZwtV.mAMgmrromm(2, this.fyZclXXyMs, 0L, -1L);
         ChIiMGZwtV.mAMgmrromm(3, var11, 0L, -1L);
         GL43C.glUniform1i(GL43C.glGetUniformLocation(var8.id(), "mode"), var3);
         GL43C.glUniform1i(GL43C.glGetUniformLocation(var8.id(), "count"), var4);
         GL43C.glUniform1i(GL43C.glGetUniformLocation(var8.id(), "pad0"), 0);
         ChIiMGZwtV.mbpeMCKFJb((var4 + 63) / 64, 1);
         GL43C.glMemoryBarrier(512);
         GL43C.glFinish();
         ChIiMGZwtV.read(var11, 0L, var12);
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

         ChIiMGZwtV.mNHZljMNBP();
      }
   }

   @Override
   public void close() {
      this.fPzxwUzdVG = true;
      Runnable var1 = () -> {
         for (CRvAFkowUi.NqRLURkMoZ var4 : this.fMFlmxkzYd) {
            if (var4.fDVSUFumZF != 0L) {
               GL43C.glDeleteSync(var4.fDVSUFumZF);
            }

            var4.frQeNlFUzP.forEach(var0 -> var0.complete(null));
            GL43C.glDeleteBuffers(new int[]{var4.fxxriXLFua, var4.fDVbFwfGpY, var4.fBSJohGfhG});
            if (var4.outMap != null) {
               GL43C.glDeleteBuffers(var4.outMap.id());
            }
         }

         CepSnOtSjj.NlcUyqCFmX var5;
         while ((var5 = this.fXgKvPvzcI.poll()) != null) {
            var5.complete(null);
         }

         this.fnjFTeHpbv.delete();
         GL43C.glDeleteBuffers(new int[]{this.data, this.fyZclXXyMs});
         MemoryUtil.memFree(this.fNCercNFoQ);
         MemoryUtil.memFree(this.fUMUTpuWRR);
      };
      if (RenderSystem.isOnRenderThread()) {
         var1.run();
      } else {
         CPvxafAVlw.mMzjYIHQUY(var1::run);
      }
   }

   private static final class NqRLURkMoZ {
      int fxxriXLFua;
      int fDVbFwfGpY;
      ChIiMGZwtV.@Nullable NozQEBPjjC outMap;
      int fBSJohGfhG;
      long fDVSUFumZF;
      final List<CepSnOtSjj.NlcUyqCFmX> frQeNlFUzP = new ArrayList<>();
   }
}
