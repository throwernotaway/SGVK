package mobius.sgvulkanite.blaze;

import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import mobius.sgvulkanite.SGVulkanite;
import net.minecraft.resources.ResourceLocation;
import org.jspecify.annotations.Nullable;

public final class CnVKmnXYTe {
   private final ResourceLocation location;
   private final ResourceLocation fmjHNNXVYC;
   private final ResourceLocation fnBOEezgXB;
   private final List<String> fJfoiUZvpf;
   private final List<CnVKmnXYTe.NeDIApOpnw> uniforms;
   private final List<String> samplers;
   private final CWcwFYNLpv fUaqVnexrE;
   private final boolean fPSksgofNY;
   private final boolean fnMwjmwjCl;
   private final Optional<CcfGVEBRqr> frfRhxnvWA;
   private final boolean fZQOBAEGWJ;
   private final boolean fgyTeVlUyc;
   private final float fwSCGLnGte;
   private final float fddRhlMJwS;
   private final VertexFormat fXxhGSmaFu;
   private final Mode mode;
   @Nullable CDuxxWTFCs compiled;
   boolean fGgpNflkjS;

   private CnVKmnXYTe(CnVKmnXYTe.NqlnuzpzVZ var1) {
      this.location = var1.location;
      this.fmjHNNXVYC = var1.fCjmhLbahr;
      this.fnBOEezgXB = var1.fhJvXfyBYJ;
      this.fJfoiUZvpf = List.copyOf(var1.fKBJOraJSQ);
      this.uniforms = List.copyOf(var1.uniforms);
      this.samplers = List.copyOf(var1.samplers);
      this.fUaqVnexrE = var1.fswtsiyIXb;
      this.fPSksgofNY = var1.fhPesXzqfJ;
      this.fnMwjmwjCl = var1.ftJUKZxRZv;
      this.frfRhxnvWA = var1.fRsulBalZP;
      this.fZQOBAEGWJ = var1.fMCeeGYBLV;
      this.fgyTeVlUyc = var1.fCCPHtTjpn;
      this.fwSCGLnGte = var1.fhmreqlebK;
      this.fddRhlMJwS = var1.fJxHGfHfaJ;
      this.fXxhGSmaFu = var1.fViATogppj;
      this.mode = var1.mode;
   }

   public static CnVKmnXYTe.NqlnuzpzVZ builder() {
      return new CnVKmnXYTe.NqlnuzpzVZ();
   }

   public ResourceLocation mUDqzQeDZO() {
      return this.location;
   }

   public ResourceLocation mHGPyzZuEt() {
      return this.fmjHNNXVYC;
   }

   public ResourceLocation myLyHXXSDp() {
      return this.fnBOEezgXB;
   }

   public List<String> mzGmqWYtkY() {
      return this.fJfoiUZvpf;
   }

   public List<CnVKmnXYTe.NeDIApOpnw> mUOECkfLhy() {
      return this.uniforms;
   }

   public List<String> mUxdzppRVA() {
      return this.samplers;
   }

   public CWcwFYNLpv muBRwjlHAp() {
      return this.fUaqVnexrE;
   }

   public boolean mzVtSrZSfL() {
      return this.fPSksgofNY;
   }

   public boolean mTYYqDShIE() {
      return this.fnMwjmwjCl;
   }

   public Optional<CcfGVEBRqr> mUqCmvTdXe() {
      return this.frfRhxnvWA;
   }

   public boolean mideYWglDs() {
      return this.fZQOBAEGWJ;
   }

   public boolean mlxiLNhGrz() {
      return this.fgyTeVlUyc;
   }

   public float mfcuddEkUH() {
      return this.fwSCGLnGte;
   }

   public float mdKQvGSNUH() {
      return this.fddRhlMJwS;
   }

   public VertexFormat mepnEqFiYj() {
      return this.fXxhGSmaFu;
   }

   public Mode mrAgZBvAjy() {
      return this.mode;
   }

   public String mAxJVSJmwP(CiDOukYTnA var1) {
      return CDuxxWTFCs.source(var1 == CiDOukYTnA.VERTEX ? this.fmjHNNXVYC : this.fnBOEezgXB, var1, this);
   }

   @Nullable CDuxxWTFCs program() {
      if (this.compiled == null && !this.fGgpNflkjS) {
         try {
            this.compiled = CDuxxWTFCs.mgGuLvayZd(this);
         } catch (RuntimeException var2) {
            this.fGgpNflkjS = true;
            SGVulkanite.LOGGER.error("SGVK D0084 {} {}", this.location, var2.getMessage());
         }
      }

      return this.compiled;
   }

   void mYVxSMHDUH() {
      if (this.compiled != null) {
         this.compiled.close();
         this.compiled = null;
      }

      this.fGgpNflkjS = false;
   }

   public record NeDIApOpnw(String name, CyVZeQdvCb type, @Nullable CTUXqFoPcK format) {
   }

   public static final class NqlnuzpzVZ {
      private ResourceLocation location = new ResourceLocation("sgvulkanite", "pipeline/unnamed");
      private ResourceLocation fCjmhLbahr;
      private ResourceLocation fhJvXfyBYJ;
      private final List<String> fKBJOraJSQ = new ArrayList<>();
      private final List<CnVKmnXYTe.NeDIApOpnw> uniforms = new ArrayList<>();
      private final List<String> samplers = new ArrayList<>();
      private CWcwFYNLpv fswtsiyIXb = CWcwFYNLpv.LEQUAL_DEPTH_TEST;
      private boolean fhPesXzqfJ = true;
      private boolean ftJUKZxRZv = true;
      private Optional<CcfGVEBRqr> fRsulBalZP = Optional.empty();
      private boolean fMCeeGYBLV = true;
      private boolean fCCPHtTjpn = true;
      private float fhmreqlebK;
      private float fJxHGfHfaJ;
      private VertexFormat fViATogppj = CLkIGyQdGq.EMPTY;
      private Mode mode = Mode.TRIANGLES;

      private NqlnuzpzVZ() {
      }

      public CnVKmnXYTe.NqlnuzpzVZ mXbnUlrJtF(ResourceLocation var1) {
         this.location = var1;
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ myORXJgFAo(String var1) {
         return this.mXbnUlrJtF(new ResourceLocation(var1));
      }

      public CnVKmnXYTe.NqlnuzpzVZ mADrVuFPTz(ResourceLocation var1) {
         this.fCjmhLbahr = var1;
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ mDTPTHMhpE(String var1) {
         return this.mADrVuFPTz(new ResourceLocation(var1));
      }

      public CnVKmnXYTe.NqlnuzpzVZ mdeNspYWxK(ResourceLocation var1) {
         this.fhJvXfyBYJ = var1;
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ mUixBddAIH(String var1) {
         return this.mdeNspYWxK(new ResourceLocation(var1));
      }

      public CnVKmnXYTe.NqlnuzpzVZ mfsNNDuGIE(String var1) {
         this.fKBJOraJSQ.add(var1);
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ mBfLRKsuXK(String var1, int var2) {
         this.fKBJOraJSQ.add(var1 + " " + var2);
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ mszIsFDPXJ(String var1, float var2) {
         this.fKBJOraJSQ.add(var1 + " " + var2);
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ mwXLxntGWg(String var1, CyVZeQdvCb var2) {
         this.uniforms.add(new CnVKmnXYTe.NeDIApOpnw(var1, var2, null));
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ mYdgBSeVbX(String var1, CyVZeQdvCb var2, CTUXqFoPcK var3) {
         this.uniforms.add(new CnVKmnXYTe.NeDIApOpnw(var1, var2, var3));
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ meXgnJHCEh(String var1) {
         this.samplers.add(var1);
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ maLRTNeYWf(CWcwFYNLpv var1) {
         this.fswtsiyIXb = var1;
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ mzdklsJvik(boolean var1) {
         this.fhPesXzqfJ = var1;
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ mLhMkbgWKY(boolean var1) {
         this.ftJUKZxRZv = var1;
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ mxyPBREkOa(CcfGVEBRqr var1) {
         this.fRsulBalZP = Optional.of(var1);
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ mljdJOeYbU() {
         this.fRsulBalZP = Optional.empty();
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ mDuEIKoiKn(boolean var1) {
         this.fMCeeGYBLV = var1;
         this.fCCPHtTjpn = var1;
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ mybvBnqGMP(boolean var1, boolean var2) {
         this.fMCeeGYBLV = var1;
         this.fCCPHtTjpn = var2;
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ mVxwJnHHzF(float var1, float var2) {
         this.fhmreqlebK = var1;
         this.fJxHGfHfaJ = var2;
         return this;
      }

      public CnVKmnXYTe.NqlnuzpzVZ mYCZwcIhNt(VertexFormat var1, Mode var2) {
         this.fViATogppj = var1;
         this.mode = var2;
         return this;
      }

      public CnVKmnXYTe mGnFhmvJxu() {
         if (this.fCjmhLbahr != null && this.fhJvXfyBYJ != null) {
            CnVKmnXYTe var1 = new CnVKmnXYTe(this);
            CPvxafAVlw.fxTGTPinqQ.add(new WeakReference<>(var1));
            return var1;
         } else {
            throw new IllegalStateException("pipeline " + this.location + " w/o shaders");
         }
      }
   }
}
