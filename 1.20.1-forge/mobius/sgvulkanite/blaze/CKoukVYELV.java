package mobius.sgvulkanite.blaze;

import com.mojang.blaze3d.vertex.VertexFormat.IndexType;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.function.Supplier;
import mobius.sgvulkanite.p5e399bb6.CrifvSnjhX;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL33;
import org.lwjgl.opengl.KHRDebug;

public final class CKoukVYELV implements CKcoPstMrd {
   private final CIDpbVupQJ.NHJMndUlWc faRcKyTaNq = new CIDpbVupQJ.NHJMndUlWc();
   private final int fCrxtMoFSw;
   private final boolean fbWCKhWEzk = GL.getCapabilities().GL_KHR_debug;
   private @Nullable CnVKmnXYTe pipeline;
   private @Nullable CDuxxWTFCs program;
   private boolean frMvWtaSRo = true;
   private final Map<String, CgZkprwoND> uniforms = new HashMap<>();
   private final Map<String, CxHGaixtWg> ffAwUXiRpZ = new HashMap<>();
   private final Map<String, CjuoFkJrwm> samplers = new HashMap<>();
   private boolean fgrzOYitXQ = true;
   private @Nullable CPgGREahnH indexBuffer;
   private IndexType fzloYPNZoR = IndexType.INT;
   private boolean fZEOYNvRCz;
   private final int[] fZBymtcDxQ = new int[4];
   private boolean fIUPMvqOhO;
   private int fAmkeWgUSc;
   private int fqQEHvHVPL = CPvxafAVlw.fmtyTwnmtQ;

   CKoukVYELV(Supplier<String> var1, @Nullable CLeHjZxxBA var2, OptionalInt var3, @Nullable CLeHjZxxBA var4, OptionalDouble var5) {
      if (this.fbWCKhWEzk) {
         KHRDebug.glPushDebugGroup(33354, 0, (CharSequence)var1.get());
         this.fAmkeWgUSc++;
      }

      this.fCrxtMoFSw = CyWPvCSZrq.of(var2, var4);
      GL33.glBindFramebuffer(36160, this.fCrxtMoFSw);
      CLeHjZxxBA var6 = var2 != null ? var2 : var4;
      GL33.glViewport(0, 0, var6.getWidth(0), var6.getHeight(0));
      GL33.glDisable(3089);
      short var7 = 0;
      if (var3.isPresent()) {
         int var8 = var3.getAsInt();
         GL33.glColorMask(true, true, true, true);
         GL33.glClearColor((var8 >> 16 & 0xFF) / 255.0F, (var8 >> 8 & 0xFF) / 255.0F, (var8 & 0xFF) / 255.0F, (var8 >>> 24) / 255.0F);
         var7 |= 16384;
      }

      if (var5.isPresent() && var4 != null) {
         GL33.glDepthMask(true);
         GL33.glClearDepth(var5.getAsDouble());
         var7 |= 256;
      }

      if (var7 != 0) {
         GL33.glClear(var7);
      }

      GL33.glBindVertexArray(CIDpbVupQJ.mZXFqNbJow());
   }

   @Override
   public void pushDebugGroup(Supplier<String> var1) {
      if (this.fbWCKhWEzk) {
         KHRDebug.glPushDebugGroup(33354, 0, (CharSequence)var1.get());
         this.fAmkeWgUSc++;
      }
   }

   @Override
   public void popDebugGroup() {
      if (this.fbWCKhWEzk && this.fAmkeWgUSc > 1) {
         KHRDebug.glPopDebugGroup();
         this.fAmkeWgUSc--;
      }
   }

   @Override
   public void setPipeline(CnVKmnXYTe var1) {
      if (this.pipeline != var1) {
         this.pipeline = var1;
         this.program = var1.program();
         this.frMvWtaSRo = true;
         this.fgrzOYitXQ = true;
      }
   }

   @Override
   public void bindTexture(String var1, @Nullable CxHGaixtWg var2, @Nullable CjuoFkJrwm var3) {
      if (var2 == null) {
         this.ffAwUXiRpZ.remove(var1);
         this.samplers.remove(var1);
      } else {
         this.ffAwUXiRpZ.put(var1, var2);
         if (var3 != null) {
            this.samplers.put(var1, var3);
         }
      }

      this.fgrzOYitXQ = true;
   }

   @Override
   public void setUniform(String var1, CmVZzDmnyo var2) {
      this.setUniform(var1, var2.slice());
   }

   @Override
   public void setUniform(String var1, CgZkprwoND var2) {
      this.uniforms.put(var1, var2);
      this.fgrzOYitXQ = true;
   }

   @Override
   public void enableScissor(int var1, int var2, int var3, int var4) {
      this.fZEOYNvRCz = true;
      this.fZBymtcDxQ[0] = var1;
      this.fZBymtcDxQ[1] = var2;
      this.fZBymtcDxQ[2] = var3;
      this.fZBymtcDxQ[3] = var4;
      this.frMvWtaSRo = true;
   }

   @Override
   public void disableScissor() {
      this.fZEOYNvRCz = false;
      this.frMvWtaSRo = true;
   }

   @Override
   public void setVertexBuffer(int var1, CmVZzDmnyo var2) {
   }

   @Override
   public void setIndexBuffer(CmVZzDmnyo var1, IndexType var2) {
      this.indexBuffer = (CPgGREahnH)var1;
      this.fzloYPNZoR = var2;
      GL33.glBindBuffer(34963, this.indexBuffer.handle);
   }

   @Override
   public void drawIndexed(int var1, int var2, int var3, int var4) {
      if (!this.ready()) {
         CrifvSnjhX.take();
      } else {
         Runnable var5 = CrifvSnjhX.take();
         if (var5 != null) {
            var5.run();
         } else {
            int var6 = this.fzloYPNZoR == IndexType.SHORT ? 5123 : 5125;
            long var7 = (long)var2 * (this.fzloYPNZoR == IndexType.SHORT ? 2 : 4);
            GL33.glDrawElementsInstancedBaseVertex(mode(this.pipeline.mrAgZBvAjy()), var3, var6, var7, var4, var1);
         }
      }
   }

   @Override
   public void draw(int var1, int var2) {
      if (this.ready()) {
         GL33.glDrawArrays(mode(this.pipeline.mrAgZBvAjy()), var1, var2);
      }
   }

   private static int mode(Mode var0) {
      return switch (var0) {
         case LINES, DEBUG_LINES -> 1;
         case LINE_STRIP, DEBUG_LINE_STRIP -> 3;
         case TRIANGLE_STRIP -> 5;
         case TRIANGLE_FAN -> 6;
         default -> 4;
      };
   }

   private boolean ready() {
      if (!this.fIUPMvqOhO && this.pipeline != null && this.program != null) {
         if (this.fqQEHvHVPL != CPvxafAVlw.fmtyTwnmtQ) {
            this.fqQEHvHVPL = CPvxafAVlw.fmtyTwnmtQ;
            this.frMvWtaSRo = true;
            this.fgrzOYitXQ = true;
            GL33.glBindFramebuffer(36160, this.fCrxtMoFSw);
            GL33.glBindVertexArray(CIDpbVupQJ.mZXFqNbJow());
            if (this.indexBuffer != null) {
               GL33.glBindBuffer(34963, this.indexBuffer.handle);
            }
         }

         if (this.frMvWtaSRo) {
            this.mdmeAQfgtz(this.pipeline);
            this.frMvWtaSRo = false;
         }

         if (this.fgrzOYitXQ) {
            this.mDkQakTlaL(this.program);
            this.fgrzOYitXQ = false;
         }

         return true;
      } else {
         return false;
      }
   }

   private void mdmeAQfgtz(CnVKmnXYTe var1) {
      GL33.glUseProgram(this.program.fuPrAfaNXQ);
      CWcwFYNLpv var2 = var1.muBRwjlHAp();
      if (var2 == CWcwFYNLpv.NO_DEPTH_TEST && !var1.mzVtSrZSfL()) {
         GL33.glDisable(2929);
      } else {
         GL33.glEnable(2929);
         GL33.glDepthFunc(var2.gl);
      }

      GL33.glDepthMask(var1.mzVtSrZSfL());
      Optional var3 = var1.mUqCmvTdXe();
      if (var3.isPresent()) {
         GL33.glEnable(3042);
         CcfGVEBRqr var4 = (CcfGVEBRqr)var3.get();
         GL33.glBlendFuncSeparate(var4.sourceColor(), var4.destColor(), var4.sourceAlpha(), var4.destAlpha());
      } else {
         GL33.glDisable(3042);
      }

      CIDpbVupQJ.mqIxPLGeDm(2884, var1.mTYYqDShIE());
      GL33.glColorMask(var1.mideYWglDs(), var1.mideYWglDs(), var1.mideYWglDs(), var1.mlxiLNhGrz());
      if (var1.mdKQvGSNUH() == 0.0F && var1.mfcuddEkUH() == 0.0F) {
         GL33.glDisable(32823);
      } else {
         GL33.glEnable(32823);
         GL33.glPolygonOffset(var1.mfcuddEkUH(), var1.mdKQvGSNUH());
      }

      if (this.fZEOYNvRCz) {
         GL33.glEnable(3089);
         GL33.glScissor(this.fZBymtcDxQ[0], this.fZBymtcDxQ[1], this.fZBymtcDxQ[2], this.fZBymtcDxQ[3]);
      } else {
         GL33.glDisable(3089);
      }
   }

   private void mDkQakTlaL(CDuxxWTFCs var1) {
      for (int var2 = 0; var2 < var1.fGXGuJyxwz.length; var2++) {
         int var3 = var1.fuJITNvHEd[var2];
         if (var3 >= 0) {
            CgZkprwoND var4 = this.uniforms.get(var1.fGXGuJyxwz[var2]);
            if (var4 != null) {
               CPgGREahnH var5 = (CPgGREahnH)var4.buffer();
               if (var1.fhDImoKcKv[var2]) {
                  GL33.glBindBufferRange(35345, var3, var5.handle, var4.offset(), var4.length());
               } else {
                  this.faRcKyTaNq.mYVXABshfJ(var3);
                  GL33.glActiveTexture(33984 + var3);
                  GL33.glBindTexture(35882, var5.texels());
               }
            }
         }
      }

      for (int var6 = 0; var6 < var1.fsUGBlGdmV.length; var6++) {
         int var7 = var1.fAZenMLgMh[var6];
         if (var7 >= 0) {
            CxHGaixtWg var8 = this.ffAwUXiRpZ.get(var1.fsUGBlGdmV[var6]);
            if (var8 != null) {
               this.faRcKyTaNq.mYVXABshfJ(var7);
               GL33.glActiveTexture(33984 + var7);
               GL33.glBindTexture(3553, ((CpszlbJAZS)var8.texture()).id);
               CjuoFkJrwm var9 = this.samplers.get(var1.fsUGBlGdmV[var6]);
               GL33.glBindSampler(var7, var9 == null ? 0 : var9.id);
            }
         }
      }
   }

   @Override
   public void close() {
      if (!this.fIUPMvqOhO) {
         this.fIUPMvqOhO = true;
         this.faRcKyTaNq.mQnnywnkQS();
         if (this.fbWCKhWEzk) {
            while (this.fAmkeWgUSc-- > 0) {
               KHRDebug.glPopDebugGroup();
            }
         }
      }
   }
}
