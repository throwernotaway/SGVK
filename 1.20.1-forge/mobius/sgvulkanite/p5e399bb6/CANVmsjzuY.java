package mobius.sgvulkanite.p5e399bb6;

import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import mobius.sgvulkanite.blaze.CLkIGyQdGq;
import mobius.sgvulkanite.blaze.CTUXqFoPcK;
import mobius.sgvulkanite.blaze.CWcwFYNLpv;
import mobius.sgvulkanite.blaze.CcfGVEBRqr;
import mobius.sgvulkanite.blaze.CnVKmnXYTe;
import mobius.sgvulkanite.blaze.CyVZeQdvCb;
import net.minecraft.resources.ResourceLocation;

final class CANVmsjzuY {
   private static final CTUXqFoPcK fbcarbxpld = CTUXqFoPcK.RED8I;
   private static final boolean EXACT_DEPTH = !"false".equals(System.getProperty("sgvulkanite.exactdepth"));
   static final CnVKmnXYTe fCtieZVYnJ = mwIJpCSXlL()
      .mXbnUlrJtF(id("pipeline/lod_opaque"))
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(true)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fzDCtCVfCa = mwIJpCSXlL()
      .mXbnUlrJtF(id("pipeline/lod_opaque_exact"))
      .mfsNNDuGIE("EXACT_DEPTH")
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(true)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fIVOEAPJNX = mwIJpCSXlL()
      .mXbnUlrJtF(id("pipeline/lod_opaque_solid"))
      .mfsNNDuGIE("NO_DISCARD")
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(true)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fRqxzWSzmJ = mwIJpCSXlL()
      .mXbnUlrJtF(id("pipeline/lod_opaque_solid_exact"))
      .mfsNNDuGIE("EXACT_DEPTH")
      .mfsNNDuGIE("NO_DISCARD")
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(true)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fbiEnCMdaP = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_id"))
      .mwXLxntGWg("Projection", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("LodFrame", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("LodIds", CyVZeQdvCb.UNIFORM_BUFFER)
      .mYdgBSeVbX("Quads", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("ModelData", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("TileMasks", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("VanillaFade", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .meXgnJHCEh("FaceAtlas")
      .meXgnJHCEh("SeamDepth")
      .mADrVuFPTz(id("core/lod_id"))
      .mdeNspYWxK(id("core/lod_id"))
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(true)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fnjVRGgjPU = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_id_exact"))
      .mfsNNDuGIE("EXACT_DEPTH")
      .mwXLxntGWg("Projection", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("LodFrame", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("LodIds", CyVZeQdvCb.UNIFORM_BUFFER)
      .mYdgBSeVbX("Quads", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("ModelData", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("TileMasks", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("VanillaFade", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .meXgnJHCEh("FaceAtlas")
      .meXgnJHCEh("SeamDepth")
      .mADrVuFPTz(id("core/lod_id"))
      .mdeNspYWxK(id("core/lod_id"))
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(true)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fyPfHuGKxB = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_shade"))
      .mwXLxntGWg("Fog", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("LodFrame", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("LodIds", CyVZeQdvCb.UNIFORM_BUFFER)
      .mYdgBSeVbX("Quads", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("ModelData", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("BiomeData", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("BiomeGrid", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("TileHash", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("LightRuns", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("VanillaFade", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .meXgnJHCEh("FaceAtlas")
      .meXgnJHCEh("TintMask")
      .meXgnJHCEh("Sampler2")
      .meXgnJHCEh("LodId")
      .mADrVuFPTz(id("core/lod_shade"))
      .mdeNspYWxK(id("core/lod_shade"))
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .maLRTNeYWf(CWcwFYNLpv.NO_DEPTH_TEST)
      .mzdklsJvik(false)
      .mGnFhmvJxu();
   static final CnVKmnXYTe ARENA_DEPTH = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_arena_depth"))
      .meXgnJHCEh("LodId")
      .mADrVuFPTz(id("core/lod_arena_depth"))
      .mdeNspYWxK(id("core/lod_arena_depth"))
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .mDuEIKoiKn(false)
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(true)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fotbjALQGa = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_shade_arena"))
      .mwXLxntGWg("Fog", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("LodFrame", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("LodIds", CyVZeQdvCb.UNIFORM_BUFFER)
      .mYdgBSeVbX("Quads", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("ModelData", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("BiomeData", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("BiomeGrid", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("TileHash", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("LightRuns", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("VanillaFade", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .meXgnJHCEh("FaceAtlas")
      .meXgnJHCEh("TintMask")
      .meXgnJHCEh("Sampler2")
      .meXgnJHCEh("LodId")
      .mADrVuFPTz(id("core/lod_shade_arena"))
      .mfsNNDuGIE("ARENA_DEPTH")
      .mdeNspYWxK(id("core/lod_shade"))
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .maLRTNeYWf(CWcwFYNLpv.EQUAL_DEPTH_TEST)
      .mzdklsJvik(false)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fGoOepYtFV = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_model"))
      .mwXLxntGWg("Fog", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("Projection", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("LodFrame", CyVZeQdvCb.UNIFORM_BUFFER)
      .mYdgBSeVbX("Quads", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("ModelData", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("ModelQuads", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("BiomeData", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("BiomeGrid", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("TileHash", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("LightRuns", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("TileMasks", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("VanillaFade", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .meXgnJHCEh("Sampler0")
      .meXgnJHCEh("Sampler2")
      .meXgnJHCEh("SeamDepth")
      .mwXLxntGWg("Lighting", CyVZeQdvCb.UNIFORM_BUFFER)
      .mADrVuFPTz(id("core/lod_model"))
      .mdeNspYWxK(id("core/lod_model"))
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(true)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fIyHYLGLJH = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_model_exact"))
      .mfsNNDuGIE("EXACT_DEPTH")
      .mwXLxntGWg("Fog", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("Projection", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("LodFrame", CyVZeQdvCb.UNIFORM_BUFFER)
      .mYdgBSeVbX("Quads", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("ModelData", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("ModelQuads", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("BiomeData", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("BiomeGrid", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("TileHash", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("LightRuns", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("TileMasks", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("VanillaFade", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .meXgnJHCEh("Sampler0")
      .meXgnJHCEh("Sampler2")
      .meXgnJHCEh("SeamDepth")
      .mwXLxntGWg("Lighting", CyVZeQdvCb.UNIFORM_BUFFER)
      .mADrVuFPTz(id("core/lod_model"))
      .mdeNspYWxK(id("core/lod_model"))
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(true)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fCIwUgsjUu = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_beam"))
      .mwXLxntGWg("Fog", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("Projection", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("LodFrame", CyVZeQdvCb.UNIFORM_BUFFER)
      .mYdgBSeVbX("Beams", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("VanillaFade", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .meXgnJHCEh("SeamDepth")
      .mADrVuFPTz(id("core/lod_beam"))
      .mdeNspYWxK(id("core/lod_beam"))
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(true)
      .mGnFhmvJxu();
   static final CnVKmnXYTe feBEKAPMqA = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_beam_exact"))
      .mfsNNDuGIE("EXACT_DEPTH")
      .mwXLxntGWg("Fog", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("Projection", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("LodFrame", CyVZeQdvCb.UNIFORM_BUFFER)
      .mYdgBSeVbX("Beams", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .mYdgBSeVbX("VanillaFade", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
      .meXgnJHCEh("SeamDepth")
      .mADrVuFPTz(id("core/lod_beam"))
      .mdeNspYWxK(id("core/lod_beam"))
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(true)
      .mGnFhmvJxu();
   static final CnVKmnXYTe TRANSLUCENT = mwIJpCSXlL()
      .mXbnUlrJtF(id("pipeline/lod_translucent"))
      .mfsNNDuGIE("TRANSLUCENT")
      .mxyPBREkOa(CcfGVEBRqr.TRANSLUCENT)
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(false)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fwCOiujnqM = mwIJpCSXlL()
      .mXbnUlrJtF(id("pipeline/lod_translucent_exact"))
      .mfsNNDuGIE("EXACT_DEPTH")
      .mfsNNDuGIE("TRANSLUCENT")
      .mxyPBREkOa(CcfGVEBRqr.TRANSLUCENT)
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(false)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fCvzODiFeP = mwIJpCSXlL()
      .mXbnUlrJtF(id("pipeline/lod_translucent_refs"))
      .mwXLxntGWg("WaterRefs", CyVZeQdvCb.UNIFORM_BUFFER)
      .mfsNNDuGIE("WATER_REFS")
      .mfsNNDuGIE("TRANSLUCENT")
      .mxyPBREkOa(CcfGVEBRqr.TRANSLUCENT)
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(false)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fdMMhkShCf = mwIJpCSXlL()
      .mXbnUlrJtF(id("pipeline/lod_translucent_refs_exact"))
      .mfsNNDuGIE("EXACT_DEPTH")
      .mwXLxntGWg("WaterRefs", CyVZeQdvCb.UNIFORM_BUFFER)
      .mfsNNDuGIE("WATER_REFS")
      .mfsNNDuGIE("TRANSLUCENT")
      .mxyPBREkOa(CcfGVEBRqr.TRANSLUCENT)
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(false)
      .mGnFhmvJxu();
   static final CnVKmnXYTe ftmfkqtwzU = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_dark"))
      .mwXLxntGWg("Projection", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("LodFrame", CyVZeQdvCb.UNIFORM_BUFFER)
      .mADrVuFPTz(id("core/lod_dark"))
      .mdeNspYWxK(id("core/lod_dark"))
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .maLRTNeYWf(CWcwFYNLpv.EQUAL_DEPTH_TEST)
      .mzdklsJvik(false)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fOvJzXnIyQ = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_ao"))
      .mwXLxntGWg("Projection", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("LodFrame", CyVZeQdvCb.UNIFORM_BUFFER)
      .meXgnJHCEh("MainDepth")
      .meXgnJHCEh("SeamDepth")
      .meXgnJHCEh("LodColor")
      .mADrVuFPTz(id("core/lod_ao"))
      .mdeNspYWxK(id("core/lod_ao"))
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .maLRTNeYWf(CWcwFYNLpv.NO_DEPTH_TEST)
      .mzdklsJvik(false)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fwNIyynlTY = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_ao_half"))
      .mwXLxntGWg("Projection", CyVZeQdvCb.UNIFORM_BUFFER)
      .mwXLxntGWg("LodFrame", CyVZeQdvCb.UNIFORM_BUFFER)
      .meXgnJHCEh("MainDepth")
      .meXgnJHCEh("SeamDepth")
      .meXgnJHCEh("LodColor")
      .mADrVuFPTz(id("core/lod_ao"))
      .mdeNspYWxK(id("core/lod_ao"))
      .mfsNNDuGIE("HALF")
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .maLRTNeYWf(CWcwFYNLpv.NO_DEPTH_TEST)
      .mzdklsJvik(false)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fQewutteSP = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_edge"))
      .meXgnJHCEh("MainDepth")
      .meXgnJHCEh("SeamDepth")
      .meXgnJHCEh("LodColor")
      .mADrVuFPTz(id("core/lod_edge"))
      .mdeNspYWxK(id("core/lod_edge"))
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .maLRTNeYWf(CWcwFYNLpv.NO_DEPTH_TEST)
      .mzdklsJvik(false)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fWBdikizsj = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_half_composite"))
      .meXgnJHCEh("LodSmall")
      .meXgnJHCEh("SmallDepth")
      .meXgnJHCEh("SeamDepth")
      .mADrVuFPTz(id("core/lod_half_composite"))
      .mdeNspYWxK(id("core/lod_half_composite"))
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(true)
      .mGnFhmvJxu();
   static final CnVKmnXYTe fWiynlsDHF = CnVKmnXYTe.builder()
      .mXbnUlrJtF(id("pipeline/lod_half_composite_plain"))
      .meXgnJHCEh("LodSmall")
      .meXgnJHCEh("SmallDepth")
      .meXgnJHCEh("SeamDepth")
      .mADrVuFPTz(id("core/lod_half_composite"))
      .mdeNspYWxK(id("core/lod_half_composite"))
      .mfsNNDuGIE("PLAIN")
      .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
      .mLhMkbgWKY(false)
      .maLRTNeYWf(CWcwFYNLpv.GREATER_DEPTH_TEST)
      .mzdklsJvik(true)
      .mGnFhmvJxu();

   static boolean mjLbcZOeJf() {
      return EXACT_DEPTH && CwjcJoXDeI.depthScale > 1.0F;
   }

   static CnVKmnXYTe mWMVXpIiOV() {
      return mjLbcZOeJf() ? fzDCtCVfCa : fCtieZVYnJ;
   }

   static CnVKmnXYTe mGibCETUUm() {
      return mjLbcZOeJf() ? fRqxzWSzmJ : fIVOEAPJNX;
   }

   static CnVKmnXYTe mQjbCVLVwQ() {
      return mjLbcZOeJf() ? fwCOiujnqM : TRANSLUCENT;
   }

   static CnVKmnXYTe mwMBerFIKh() {
      return mjLbcZOeJf() ? fdMMhkShCf : fCvzODiFeP;
   }

   static CnVKmnXYTe id() {
      return mjLbcZOeJf() ? fnjVRGgjPU : fbiEnCMdaP;
   }

   static CnVKmnXYTe mtuzhDWfgq() {
      return mjLbcZOeJf() ? fIyHYLGLJH : fGoOepYtFV;
   }

   static CnVKmnXYTe mzClpllpzq() {
      return mjLbcZOeJf() ? feBEKAPMqA : fCIwUgsjUu;
   }

   private static CnVKmnXYTe.NqlnuzpzVZ mwIJpCSXlL() {
      return CnVKmnXYTe.builder()
         .mwXLxntGWg("Fog", CyVZeQdvCb.UNIFORM_BUFFER)
         .mwXLxntGWg("Projection", CyVZeQdvCb.UNIFORM_BUFFER)
         .mwXLxntGWg("LodFrame", CyVZeQdvCb.UNIFORM_BUFFER)
         .mYdgBSeVbX("Quads", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
         .mYdgBSeVbX("ModelData", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
         .mYdgBSeVbX("BiomeData", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
         .mYdgBSeVbX("BiomeGrid", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
         .mYdgBSeVbX("TileHash", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
         .mYdgBSeVbX("LightRuns", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
         .mYdgBSeVbX("TileMasks", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
         .mYdgBSeVbX("VanillaFade", CyVZeQdvCb.TEXEL_BUFFER, fbcarbxpld)
         .meXgnJHCEh("FaceAtlas")
         .meXgnJHCEh("TintMask")
         .meXgnJHCEh("Sampler2")
         .meXgnJHCEh("SeamDepth")
         .mADrVuFPTz(id("core/lod"))
         .mdeNspYWxK(id("core/lod"))
         .mYCZwcIhNt(CLkIGyQdGq.EMPTY, Mode.TRIANGLES)
         .mLhMkbgWKY(false);
   }

   private CANVmsjzuY() {
   }

   private static ResourceLocation id(String var0) {
      return new ResourceLocation("sgvulkanite", var0);
   }
}
