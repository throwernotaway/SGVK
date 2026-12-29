package mobius.sgvulkanite.p552e4d4e;

import it.unimi.dsi.fastutil.doubles.DoubleList;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import mobius.sgvulkanite.mixin.worldgen.BlendedNoiseAccessor;
import mobius.sgvulkanite.mixin.worldgen.ImprovedNoiseAccessor;
import mobius.sgvulkanite.mixin.worldgen.NormalNoiseAccessor;
import mobius.sgvulkanite.mixin.worldgen.PerlinNoiseAccessor;
import net.minecraft.util.CubicSpline;
import net.minecraft.util.CubicSpline.Multipoint;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.DensityFunction.NoiseHolder;
import net.minecraft.world.level.levelgen.DensityFunctions.Ap2;
import net.minecraft.world.level.levelgen.DensityFunctions.BlendAlpha;
import net.minecraft.world.level.levelgen.DensityFunctions.BlendDensity;
import net.minecraft.world.level.levelgen.DensityFunctions.BlendOffset;
import net.minecraft.world.level.levelgen.DensityFunctions.Clamp;
import net.minecraft.world.level.levelgen.DensityFunctions.Constant;
import net.minecraft.world.level.levelgen.DensityFunctions.HolderHolder;
import net.minecraft.world.level.levelgen.DensityFunctions.Mapped;
import net.minecraft.world.level.levelgen.DensityFunctions.MarkerOrMarked;
import net.minecraft.world.level.levelgen.DensityFunctions.MulOrAdd;
import net.minecraft.world.level.levelgen.DensityFunctions.Noise;
import net.minecraft.world.level.levelgen.DensityFunctions.RangeChoice;
import net.minecraft.world.level.levelgen.DensityFunctions.Shift;
import net.minecraft.world.level.levelgen.DensityFunctions.ShiftA;
import net.minecraft.world.level.levelgen.DensityFunctions.ShiftB;
import net.minecraft.world.level.levelgen.DensityFunctions.ShiftedNoise;
import net.minecraft.world.level.levelgen.DensityFunctions.Spline;
import net.minecraft.world.level.levelgen.DensityFunctions.WeirdScaledSampler;
import net.minecraft.world.level.levelgen.DensityFunctions.YClampedGradient;
import net.minecraft.world.level.levelgen.DensityFunctions.Marker.Type;
import net.minecraft.world.level.levelgen.DensityFunctions.Spline.Coordinate;
import net.minecraft.world.level.levelgen.DensityFunctions.Spline.Point;
import net.minecraft.world.level.levelgen.DensityFunctions.WeirdScaledSampler.RarityValueMapper;
import net.minecraft.world.level.levelgen.synth.BlendedNoise;
import net.minecraft.world.level.levelgen.synth.ImprovedNoise;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;

final class CiQnKhaRwN {
   final ByteArrayOutputStream fbttkOzkkl = new ByteArrayOutputStream();
   private final StringBuilder flsLmaFSLm = new StringBuilder();
   private final IdentityHashMap<Object, String> fvMIRXXLrQ = new IdentityHashMap<>();
   private final IdentityHashMap<ImprovedNoise, Integer> fggtGhZCcb = new IdentityHashMap<>();
   private int count;
   private static final String fFMDHxJXmv = "#pragma OPENCL EXTENSION cl_khr_fp64 : enable\n#pragma OPENCL FP_CONTRACT OFF\n#define N_ARGS __global const uchar* P\n__constant int GRAD[16][3] = {{1,1,0},{-1,1,0},{1,-1,0},{-1,-1,0},{1,0,1},{-1,0,1},{1,0,-1},{-1,0,-1},{0,1,1},{0,-1,1},{0,1,-1},\n\t{0,-1,-1},{1,1,0},{0,-1,1},{-1,1,0},{0,-1,-1}};\n// java: (int) of a double rounds to zero, saturates, nan is 0\nstatic int jint(double d) { return convert_int_sat_rtz(d); }\nstatic long jlong(double d) { return convert_long_sat_rtz(d); }\nstatic int jfloor(double d) { int i = jint(d); return d < (double)i ? i - 1 : i; }\nstatic long jlfloor(double d) { long l = jlong(d); return d < (double)l ? l - 1L : l; }\nstatic double jmin(double a, double b) {\n\tif (a != a) return a;\n\tif (a == 0.0 && b == 0.0 && as_long(b) == as_long(-0.0)) return b;\n\treturn a <= b ? a : b;\n}\nstatic double jmax(double a, double b) {\n\tif (a != a) return a;\n\tif (a == 0.0 && b == 0.0 && as_long(a) == as_long(-0.0)) return b;\n\treturn a >= b ? a : b;\n}\n// every multiplication through these: nvidia fused one w/ the add after it despite contraction off (a value off by 3e-7\n// on a 4070 ti super), its own mul.rn never gets fused\n#ifdef SGV_PTX\nstatic double jm(double a, double b) { double r; asm(\"mul.rn.f64 %0, %1, %2;\" : \"=d\"(r) : \"d\"(a), \"d\"(b)); return r; }\nstatic float fm(float a, float b) { float r; asm(\"mul.rn.f32 %0, %1, %2;\" : \"=f\"(r) : \"f\"(a), \"f\"(b)); return r; }\n#else\nstatic double jm(double a, double b) { return a * b; }\nstatic float fm(float a, float b) { return a * b; }\n#endif\nstatic double jclamp(double d, double e, double f) { return d < e ? e : jmin(d, f); }\nstatic double lerp(double d, double e, double f) { return e + jm(d, f - e); }\nstatic float lerpf(float d, float e, float f) { return e + fm(d, f - e); }\nstatic double lerp2(double d, double e, double f, double g, double h, double i) { return lerp(e, lerp(d, f, g), lerp(d, h, i)); }\nstatic double lerp3(double d, double e, double f, double g, double h, double i, double j, double k, double l, double m, double n) {\n\treturn lerp(f, lerp2(d, e, g, h, i, j), lerp2(d, e, k, l, m, n));\n}\nstatic double clampedLerp(double d, double e, double f) { return d < 0.0 ? e : (d > 1.0 ? f : lerp(d, e, f)); }\nstatic double clampedMap(double d, double e, double f, double g, double h) { return clampedLerp((d - e) / (f - e), g, h); }\nstatic double smooth(double d) { return jm(jm(jm(d, d), d), jm(d, jm(d, 6.0) - 15.0) + 10.0); }\nstatic double wrap(double d) { return d - jm((double)jlfloor(d / 3.3554432E7 + 0.5), 3.3554432E7); }\n// float division the java way: in double, rounded once to float (the same as a correctly rounded float division)\nstatic float divf(float a, float b) { return (float)((double)a / (double)b); }\nstatic double grad(int h, double d, double e, double f) {\n\th &= 15;\n\treturn jm((double)GRAD[h][0], d) + jm((double)GRAD[h][1], e) + jm((double)GRAD[h][2], f);\n}\nstatic int pp(__global const uchar* p, int i) { return (int)p[i & 0xFF]; }\nstatic double sample(__global const uchar* p, int i, int j, int k, double d, double e, double f, double g) {\n\tint l = pp(p, i);\n\tint m = pp(p, i + 1);\n\tint n = pp(p, l + j);\n\tint o = pp(p, l + j + 1);\n\tint q = pp(p, m + j);\n\tint r = pp(p, m + j + 1);\n\tdouble h = grad(pp(p, n + k), d, e, f);\n\tdouble s = grad(pp(p, q + k), d - 1.0, e, f);\n\tdouble t = grad(pp(p, o + k), d, e - 1.0, f);\n\tdouble u = grad(pp(p, r + k), d - 1.0, e - 1.0, f);\n\tdouble v = grad(pp(p, n + k + 1), d, e, f - 1.0);\n\tdouble w = grad(pp(p, q + k + 1), d - 1.0, e, f - 1.0);\n\tdouble x = grad(pp(p, o + k + 1), d, e - 1.0, f - 1.0);\n\tdouble y = grad(pp(p, r + k + 1), d - 1.0, e - 1.0, f - 1.0);\n\treturn lerp3(smooth(d), smooth(g), smooth(f), h, s, t, u, v, w, x, y);\n}\nstatic double improved(__global const uchar* p, double xo, double yo, double zo, double d, double e, double f, double g, double h) {\n\tdouble i = d + xo;\n\tdouble j = e + yo;\n\tdouble k = f + zo;\n\tint l = jfloor(i);\n\tint m = jfloor(j);\n\tint n = jfloor(k);\n\tdouble o = i - (double)l;\n\tdouble q = j - (double)m;\n\tdouble r = k - (double)n;\n\tdouble s;\n\tif (g != 0.0) {\n\t\tdouble t;\n\t\tif (h >= 0.0 && h < q) {\n\t\t\tt = h;\n\t\t} else {\n\t\t\tt = q;\n\t\t}\n\t\ts = jm((double)jfloor(t / g + EPSILON), g);\n\t} else {\n\t\ts = 0.0;\n\t}\n\treturn sample(p, l, m, n, o, q - s, r, q);\n}\n";
   private final IdentityHashMap<Object, Integer> fOFCQKQejj = new IdentityHashMap<>();
   private int fZJwfDVTwL;

   String mnktDHDgCY(List<DensityFunction> var1) {
      for (DensityFunction var3 : var1) {
         this.count(var3);
      }

      String[] var6 = new String[var1.size()];

      for (int var7 = 0; var7 < var6.length; var7++) {
         var6[var7] = this.mbfCemWLiz((DensityFunction)var1.get(var7));
      }

      StringBuilder var8 = new StringBuilder(
         "#pragma OPENCL EXTENSION cl_khr_fp64 : enable\n#pragma OPENCL FP_CONTRACT OFF\n#define N_ARGS __global const uchar* P\n__constant int GRAD[16][3] = {{1,1,0},{-1,1,0},{1,-1,0},{-1,-1,0},{1,0,1},{-1,0,1},{1,0,-1},{-1,0,-1},{0,1,1},{0,-1,1},{0,1,-1},\n\t{0,-1,-1},{1,1,0},{0,-1,1},{-1,1,0},{0,-1,-1}};\n// java: (int) of a double rounds to zero, saturates, nan is 0\nstatic int jint(double d) { return convert_int_sat_rtz(d); }\nstatic long jlong(double d) { return convert_long_sat_rtz(d); }\nstatic int jfloor(double d) { int i = jint(d); return d < (double)i ? i - 1 : i; }\nstatic long jlfloor(double d) { long l = jlong(d); return d < (double)l ? l - 1L : l; }\nstatic double jmin(double a, double b) {\n\tif (a != a) return a;\n\tif (a == 0.0 && b == 0.0 && as_long(b) == as_long(-0.0)) return b;\n\treturn a <= b ? a : b;\n}\nstatic double jmax(double a, double b) {\n\tif (a != a) return a;\n\tif (a == 0.0 && b == 0.0 && as_long(a) == as_long(-0.0)) return b;\n\treturn a >= b ? a : b;\n}\n// every multiplication through these: nvidia fused one w/ the add after it despite contraction off (a value off by 3e-7\n// on a 4070 ti super), its own mul.rn never gets fused\n#ifdef SGV_PTX\nstatic double jm(double a, double b) { double r; asm(\"mul.rn.f64 %0, %1, %2;\" : \"=d\"(r) : \"d\"(a), \"d\"(b)); return r; }\nstatic float fm(float a, float b) { float r; asm(\"mul.rn.f32 %0, %1, %2;\" : \"=f\"(r) : \"f\"(a), \"f\"(b)); return r; }\n#else\nstatic double jm(double a, double b) { return a * b; }\nstatic float fm(float a, float b) { return a * b; }\n#endif\nstatic double jclamp(double d, double e, double f) { return d < e ? e : jmin(d, f); }\nstatic double lerp(double d, double e, double f) { return e + jm(d, f - e); }\nstatic float lerpf(float d, float e, float f) { return e + fm(d, f - e); }\nstatic double lerp2(double d, double e, double f, double g, double h, double i) { return lerp(e, lerp(d, f, g), lerp(d, h, i)); }\nstatic double lerp3(double d, double e, double f, double g, double h, double i, double j, double k, double l, double m, double n) {\n\treturn lerp(f, lerp2(d, e, g, h, i, j), lerp2(d, e, k, l, m, n));\n}\nstatic double clampedLerp(double d, double e, double f) { return d < 0.0 ? e : (d > 1.0 ? f : lerp(d, e, f)); }\nstatic double clampedMap(double d, double e, double f, double g, double h) { return clampedLerp((d - e) / (f - e), g, h); }\nstatic double smooth(double d) { return jm(jm(jm(d, d), d), jm(d, jm(d, 6.0) - 15.0) + 10.0); }\nstatic double wrap(double d) { return d - jm((double)jlfloor(d / 3.3554432E7 + 0.5), 3.3554432E7); }\n// float division the java way: in double, rounded once to float (the same as a correctly rounded float division)\nstatic float divf(float a, float b) { return (float)((double)a / (double)b); }\nstatic double grad(int h, double d, double e, double f) {\n\th &= 15;\n\treturn jm((double)GRAD[h][0], d) + jm((double)GRAD[h][1], e) + jm((double)GRAD[h][2], f);\n}\nstatic int pp(__global const uchar* p, int i) { return (int)p[i & 0xFF]; }\nstatic double sample(__global const uchar* p, int i, int j, int k, double d, double e, double f, double g) {\n\tint l = pp(p, i);\n\tint m = pp(p, i + 1);\n\tint n = pp(p, l + j);\n\tint o = pp(p, l + j + 1);\n\tint q = pp(p, m + j);\n\tint r = pp(p, m + j + 1);\n\tdouble h = grad(pp(p, n + k), d, e, f);\n\tdouble s = grad(pp(p, q + k), d - 1.0, e, f);\n\tdouble t = grad(pp(p, o + k), d, e - 1.0, f);\n\tdouble u = grad(pp(p, r + k), d - 1.0, e - 1.0, f);\n\tdouble v = grad(pp(p, n + k + 1), d, e, f - 1.0);\n\tdouble w = grad(pp(p, q + k + 1), d - 1.0, e, f - 1.0);\n\tdouble x = grad(pp(p, o + k + 1), d, e - 1.0, f - 1.0);\n\tdouble y = grad(pp(p, r + k + 1), d - 1.0, e - 1.0, f - 1.0);\n\treturn lerp3(smooth(d), smooth(g), smooth(f), h, s, t, u, v, w, x, y);\n}\nstatic double improved(__global const uchar* p, double xo, double yo, double zo, double d, double e, double f, double g, double h) {\n\tdouble i = d + xo;\n\tdouble j = e + yo;\n\tdouble k = f + zo;\n\tint l = jfloor(i);\n\tint m = jfloor(j);\n\tint n = jfloor(k);\n\tdouble o = i - (double)l;\n\tdouble q = j - (double)m;\n\tdouble r = k - (double)n;\n\tdouble s;\n\tif (g != 0.0) {\n\t\tdouble t;\n\t\tif (h >= 0.0 && h < q) {\n\t\t\tt = h;\n\t\t} else {\n\t\t\tt = q;\n\t\t}\n\t\ts = jm((double)jfloor(t / g + EPSILON), g);\n\t} else {\n\t\ts = 0.0;\n\t}\n\treturn sample(p, l, m, n, o, q - s, r, q);\n}\n"
            .replace("EPSILON", mbneFSdXpG(1.0E-7F))
      );
      int var4 = Math.max(1, this.fZJwfDVTwL);
      var8.append("typedef struct { double v[").append(var4).append("]; uchar h[").append(var4).append("]; } Memo;\n");
      var8.append("#define P_ARGS __global const uchar* P, __private Memo* M, __private Memo* MF\n");
      var8.append(this.flsLmaFSLm);
      var8.append(
         "__kernel void corners(__global const uchar* P, __global const int* chunks, __global double* out, int across, int up, int lowestCell,\n\tint cellWidth, int cellHeight) {\n\tint id = get_global_id(0);\n\tint perChunk = across * across * up;\n\tint chunk = id / perChunk;\n\tint rest = id - chunk * perChunk;\n\tint cy = rest % up;\n\tint cz = (rest / up) % across;\n\tint cx = rest / (up * across);\n\tint x = (chunks[2 * chunk] + cx) * cellWidth;\n\tint y = (lowestCell + cy) * cellHeight;\n\tint z = (chunks[2 * chunk + 1] + cz) * cellWidth;\n\t__global double* o = out + (size_t)chunk * COUNT * perChunk + rest;\n\tMemo m;\n\tMemo mf;\n\tfor (int i = 0; i < SLOTS; i++) {\n\t\tm.h[i] = 0;\n\t\tmf.h[i] = 0;\n\t}\n"
            .replace("COUNT", Integer.toString(var6.length))
            .replace("SLOTS", Integer.toString(var4))
      );

      for (int var5 = 0; var5 < var6.length; var5++) {
         var8.append("\to[").append(var5).append(" * perChunk] = ").append(var6[var5]).append("(x, y, z, P, &m, &mf);\n");
      }

      var8.append("}\n");
      return var8.toString();
   }

   static String mbneFSdXpG(double var0) {
      if (Double.isNaN(var0)) {
         return "(0.0 / 0.0)";
      } else if (Double.isInfinite(var0)) {
         return var0 > 0.0 ? "INFINITY" : "(-INFINITY)";
      } else {
         return "(" + Double.toHexString(var0) + ")";
      }
   }

   static String mubGsAHRNv(float var0) {
      if (Float.isNaN(var0)) {
         return "(0.0f / 0.0f)";
      } else if (Float.isInfinite(var0)) {
         return var0 > 0.0F ? "INFINITY" : "(-INFINITY)";
      } else {
         return "(" + Float.toHexString(var0) + "f)";
      }
   }

   private String mykvKPSOxq(Object var1, String var2) {
      String var3 = "f" + this.count++;
      this.fvMIRXXLrQ.put(var1, var3);
      if (this.fOFCQKQejj.getOrDefault(var1, 0) > 1) {
         int var4 = this.fZJwfDVTwL++;
         this.flsLmaFSLm
            .append("__attribute__((noinline)) static double ")
            .append(var3)
            .append("_(int x, int y, int z, P_ARGS) {\n")
            .append(var2)
            .append("}\n");
         this.flsLmaFSLm
            .append("static double ")
            .append(var3)
            .append("(int x, int y, int z, P_ARGS) {\n\tif (M->h[")
            .append(var4)
            .append("]) return M->v[")
            .append(var4)
            .append("];\n\tdouble r = ")
            .append(var3)
            .append("_(x, y, z, P, M, MF);\n\tM->v[")
            .append(var4)
            .append("] = r;\n\tM->h[")
            .append(var4)
            .append("] = 1;\n\treturn r;\n}\n");
      } else {
         this.flsLmaFSLm.append("static double ").append(var3).append("(int x, int y, int z, P_ARGS) {\n").append(var2).append("}\n");
      }

      return var3;
   }

   private static String mvUvxPlVpa(String var0) {
      return var0 + "(x, y, z, P, M, MF)";
   }

   private static DensityFunction mYJlokqopW(DensityFunction var0) {
      while (true) {
         if (var0 instanceof HolderHolder var2) {
            var0 = (DensityFunction)var2.f_208636_().m_203334_();
         } else if (!(var0 instanceof MarkerOrMarked var3 && (var3.m_207136_() == Type.Cache2D || var3.m_207136_() == Type.CacheOnce))) {
            if (!(var0 instanceof BlendDensity var1)) {
               return var0;
            }

            var0 = var1.m_207189_();
         } else {
            var0 = var3.m_207056_();
         }
      }
   }

   private void count(DensityFunction var1) {
      var1 = mYJlokqopW(var1);
      if (this.fOFCQKQejj.merge(var1, 1, Integer::sum) <= 1) {
         for (DensityFunction var3 : mvdbGQuEmr(var1)) {
            this.count(var3);
         }
      }
   }

   private static List<DensityFunction> mvdbGQuEmr(DensityFunction var0) {
      ArrayList var1 = new ArrayList();
      if (var0 instanceof MarkerOrMarked var2) {
         var1.add(var2.m_207056_());
      } else if (var0 instanceof MulOrAdd var3) {
         var1.add(var3.m_207305_());
      } else if (var0 instanceof Ap2 var4) {
         var1.add(var4.m_207185_());
         var1.add(var4.m_207190_());
      } else if (var0 instanceof Mapped var5) {
         var1.add(var5.m_207305_());
      } else if (var0 instanceof Clamp var6) {
         var1.add(var6.m_207305_());
      } else if (var0 instanceof RangeChoice var7) {
         var1.add(var7.f_208823_());
         var1.add(var7.f_208826_());
         var1.add(var7.f_208827_());
      } else if (var0 instanceof ShiftedNoise var8) {
         var1.add(var8.f_208924_());
         var1.add(var8.f_208925_());
         var1.add(var8.f_208926_());
      } else if (var0 instanceof WeirdScaledSampler var9) {
         var1.add(var9.m_207189_());
      } else if (var0 instanceof Spline var10) {
         mztlCIQtmJ(var10.f_211702_(), var1);
      }

      return var1;
   }

   private static void mztlCIQtmJ(CubicSpline<Point, Coordinate> var0, List<DensityFunction> var1) {
      if (var0 instanceof Multipoint var2) {
         var1.add((DensityFunction)((Coordinate)var2.f_184319_()).f_224122_().m_203334_());

         for (CubicSpline var4 : var2.f_184321_()) {
            mztlCIQtmJ(var4, var1);
         }
      }
   }

   String mbfCemWLiz(DensityFunction var1) {
      String var2 = this.fvMIRXXLrQ.get(var1);
      if (var2 != null) {
         return var2;
      } else if (var1 instanceof HolderHolder var24) {
         String var35 = this.mbfCemWLiz((DensityFunction)var24.f_208636_().m_203334_());
         this.fvMIRXXLrQ.put(var1, var35);
         return var35;
      } else if (var1 instanceof MarkerOrMarked var23) {
         switch (var23.m_207136_()) {
            case FlatCache:
               String var34 = this.mbfCemWLiz(var23.m_207056_());
               return this.mykvKPSOxq(var1, "\treturn " + var34 + "(x & -4, 0, z & -4, P, MF, MF);\n");
            case Cache2D:
            case CacheOnce:
               String var40 = this.mbfCemWLiz(var23.m_207056_());
               this.fvMIRXXLrQ.put(var1, var40);
               return var40;
            default:
               throw new CiQnKhaRwN.NykiVagkjQ("a " + var23.m_207136_() + " inside a function");
         }
      } else if (var1 instanceof Constant var22) {
         return this.mykvKPSOxq(var1, "\treturn " + mbneFSdXpG(var22.f_208607_()) + ";\n");
      } else if (var1 instanceof MulOrAdd var21) {
         String var33 = mvUvxPlVpa(this.mbfCemWLiz(var21.m_207305_()));
         return this.mykvKPSOxq(
            var1,
            var21.f_208746_() == net.minecraft.world.level.levelgen.DensityFunctions.MulOrAdd.Type.MUL
               ? "\treturn jm(" + var33 + ", " + mbneFSdXpG(var21.f_208750_()) + ");\n"
               : "\treturn " + var33 + " + " + mbneFSdXpG(var21.f_208750_()) + ";\n"
         );
      } else if (var1 instanceof Ap2 var20) {
         String var32 = mvUvxPlVpa(this.mbfCemWLiz(var20.m_207185_()));
         String var39 = mvUvxPlVpa(this.mbfCemWLiz(var20.m_207190_()));

         return switch (var20.m_207119_()) {
            case ADD -> this.mykvKPSOxq(var1, "\treturn " + var32 + " + " + var39 + ";\n");
            case MUL -> this.mykvKPSOxq(var1, "\tdouble d = " + var32 + ";\n\treturn d == 0.0 ? 0.0 : jm(d, " + var39 + ");\n");
            case MIN -> this.mykvKPSOxq(
               var1, "\tdouble d = " + var32 + ";\n\treturn d < " + mbneFSdXpG(var20.m_207190_().m_207402_()) + " ? d : jmin(d, " + var39 + ");\n"
            );
            case MAX -> this.mykvKPSOxq(
               var1, "\tdouble d = " + var32 + ";\n\treturn d > " + mbneFSdXpG(var20.m_207190_().m_207401_()) + " ? d : jmax(d, " + var39 + ");\n"
            );
            default -> throw new IncompatibleClassChangeError();
         };
      } else if (var1 instanceof Mapped var19) {
         String var31 = mvUvxPlVpa(this.mbfCemWLiz(var19.m_207305_()));

         String var38 = switch (var19.f_208654_().name()) {
            case "ABS" -> "return fabs(d);";
            case "SQUARE" -> "return jm(d, d);";
            case "CUBE" -> "return jm(jm(d, d), d);";
            case "HALF_NEGATIVE" -> "return d > 0.0 ? d : jm(d, 0.5);";
            case "QUARTER_NEGATIVE" -> "return d > 0.0 ? d : jm(d, 0.25);";
            case "INVERT" -> "return 1.0 / d;";
            case "SQUEEZE" -> "double e = jclamp(d, -1.0, 1.0);\n\treturn e / 2.0 - jm(jm(e, e), e) / 24.0;";
            default -> throw new CiQnKhaRwN.NykiVagkjQ("mapped " + var19.f_208654_());
         };
         return this.mykvKPSOxq(var1, "\tdouble d = " + var31 + ";\n\t" + var38 + "\n");
      } else if (var1 instanceof Clamp var18) {
         String var30 = mvUvxPlVpa(this.mbfCemWLiz(var18.m_207305_()));
         return this.mykvKPSOxq(var1, "\treturn jclamp(" + var30 + ", " + mbneFSdXpG(var18.m_207402_()) + ", " + mbneFSdXpG(var18.m_207401_()) + ");\n");
      } else if (var1 instanceof RangeChoice var17) {
         String var29 = mvUvxPlVpa(this.mbfCemWLiz(var17.f_208823_()));
         String var37 = mvUvxPlVpa(this.mbfCemWLiz(var17.f_208826_()));
         String var41 = mvUvxPlVpa(this.mbfCemWLiz(var17.f_208827_()));
         return this.mykvKPSOxq(
            var1,
            "\tdouble d = "
               + var29
               + ";\n\treturn d >= "
               + mbneFSdXpG(var17.f_208824_())
               + " && d < "
               + mbneFSdXpG(var17.f_208825_())
               + " ? "
               + var37
               + " : "
               + var41
               + ";\n"
         );
      } else if (var1 instanceof YClampedGradient var16) {
         return this.mykvKPSOxq(
            var1,
            "\treturn clampedMap((double)y, "
               + mbneFSdXpG(var16.f_208481_())
               + ", "
               + mbneFSdXpG(var16.f_208482_())
               + ", "
               + mbneFSdXpG(var16.f_208483_())
               + ", "
               + mbneFSdXpG(var16.f_208484_())
               + ");\n"
         );
      } else if (var1 instanceof Noise var15) {
         String var28 = this.normal(var15.f_208787_());
         return this.mykvKPSOxq(
            var1,
            "\treturn "
               + var28.replace(
                  "ARGS",
                  "jm((double)x, "
                     + mbneFSdXpG(var15.f_208788_())
                     + "), jm((double)y, "
                     + mbneFSdXpG(var15.f_208789_())
                     + "), jm((double)z, "
                     + mbneFSdXpG(var15.f_208788_())
                     + ")"
               )
               + ";\n"
         );
      } else if (var1 instanceof ShiftedNoise var14) {
         String var27 = mvUvxPlVpa(this.mbfCemWLiz(var14.f_208924_()));
         String var36 = mvUvxPlVpa(this.mbfCemWLiz(var14.f_208925_()));
         String var6 = mvUvxPlVpa(this.mbfCemWLiz(var14.f_208926_()));
         String var7 = this.normal(var14.f_208930_());
         return this.mykvKPSOxq(
            var1,
            "\tdouble d = jm((double)x, "
               + mbneFSdXpG(var14.f_208927_())
               + ") + "
               + var27
               + ";\n\tdouble e = jm((double)y, "
               + mbneFSdXpG(var14.f_208928_())
               + ") + "
               + var36
               + ";\n\tdouble f = jm((double)z, "
               + mbneFSdXpG(var14.f_208927_())
               + ") + "
               + var6
               + ";\n\treturn "
               + var7.replace("ARGS", "d, e, f")
               + ";\n"
         );
      } else if (var1 instanceof Shift var13) {
         return this.mykvKPSOxq(
            var1,
            "\treturn jm(" + this.normal(var13.m_214040_()).replace("ARGS", "jm((double)x, 0.25), jm((double)y, 0.25), jm((double)z, 0.25)") + ", 4.0);\n"
         );
      } else if (var1 instanceof ShiftA var12) {
         return this.mykvKPSOxq(
            var1, "\treturn jm(" + this.normal(var12.m_214040_()).replace("ARGS", "jm((double)x, 0.25), jm(0.0, 0.25), jm((double)z, 0.25)") + ", 4.0);\n"
         );
      } else if (var1 instanceof ShiftB var11) {
         return this.mykvKPSOxq(
            var1, "\treturn jm(" + this.normal(var11.m_214040_()).replace("ARGS", "jm((double)z, 0.25), jm((double)x, 0.25), jm(0.0, 0.25)") + ", 4.0);\n"
         );
      } else if (var1 instanceof Spline var10) {
         String var26 = this.mqmtPDmius(var10.f_211702_());
         return this.mykvKPSOxq(var1, "\treturn (double)" + var26 + ";\n");
      } else if (var1 instanceof WeirdScaledSampler var9) {
         String var25 = mvUvxPlVpa(this.mbfCemWLiz(var9.m_207189_()));
         String var5 = var9.f_208428_() == RarityValueMapper.TYPE1
            ? "d < -0.5 ? 0.75 : (d < 0.0 ? 1.0 : (d < 0.5 ? 1.5 : 2.0))"
            : "d < -0.75 ? 0.5 : (d < -0.5 ? 0.75 : (d < 0.5 ? 1.0 : (d < 0.75 ? 2.0 : 3.0)))";
         return this.mykvKPSOxq(
            var1,
            "\tdouble d = "
               + var25
               + ";\n\tdouble e = "
               + var5
               + ";\n\treturn jm(e, fabs("
               + this.normal(var9.f_208427_()).replace("ARGS", "(double)x / e, (double)y / e, (double)z / e")
               + "));\n"
         );
      } else if (var1 instanceof BlendDensity var8) {
         String var4 = this.mbfCemWLiz(var8.m_207189_());
         this.fvMIRXXLrQ.put(var1, var4);
         return var4;
      } else if (var1 == BlendAlpha.INSTANCE) {
         return this.mykvKPSOxq(var1, "\treturn 1.0;\n");
      } else if (var1 == BlendOffset.INSTANCE) {
         return this.mykvKPSOxq(var1, "\treturn 0.0;\n");
      } else if (var1 instanceof BlendedNoise var3) {
         return this.mfZsIArBnp(var1, (BlendedNoiseAccessor)var3);
      } else {
         throw new CiQnKhaRwN.NykiVagkjQ(var1.getClass().getName());
      }
   }

   private String mqmtPDmius(CubicSpline<Point, Coordinate> var1) {
      if (var1 instanceof net.minecraft.util.CubicSpline.Constant var13) {
         return mubGsAHRNv(var13.f_184308_());
      } else {
         Multipoint var2 = (Multipoint)var1;
         String var3 = this.fvMIRXXLrQ.get(var1);
         if (var3 != null) {
            return mvUvxPlVpa(var3);
         }

         String var4 = mvUvxPlVpa(this.mbfCemWLiz((DensityFunction)((Coordinate)var2.f_184319_()).f_224122_().m_203334_()));
         float[] var5 = var2.f_184320_();
         float[] var6 = var2.f_184322_();
         String[] var7 = new String[var5.length];

         for (int var8 = 0; var8 < var7.length; var8++) {
            var7[var8] = this.mqmtPDmius((CubicSpline<Point, Coordinate>)var2.f_184321_().get(var8));
         }

         StringBuilder var14 = new StringBuilder();
         var14.append("\tfloat f = (float)").append(var4).append(";\n");
         var14.append("\tint i = ").append(var5.length).append(";\n");

         for (int var9 = var5.length - 1; var9 >= 0; var9--) {
            var14.append("\tif (f < ").append(mubGsAHRNv(var5[var9])).append(") i = ").append(var9).append(";\n");
         }

         var14.append("\ti -= 1;\n");
         int var15 = var5.length - 1;
         var14.append("\tif (i < 0) {\n\t\tfloat g = ").append(var7[0]).append(";\n\t\treturn ").append(mJJFIOwKvX("g", var5, var6, 0)).append(";\n\t}\n");
         var14.append("\tif (i == ")
            .append(var15)
            .append(") {\n\t\tfloat g = ")
            .append(var7[var15])
            .append(";\n\t\treturn ")
            .append(mJJFIOwKvX("g", var5, var6, var15))
            .append(";\n\t}\n");
         var14.append("\tswitch (i) {\n");

         for (int var10 = 0; var10 < var15; var10++) {
            String var11 = mubGsAHRNv(var5[var10]);
            String var12 = mubGsAHRNv(var5[var10 + 1]);
            var14.append("\tcase ").append(var10).append(": {\n");
            var14.append("\t\tfloat k = divf(f - ").append(var11).append(", ").append(var12).append(" - ").append(var11).append(");\n");
            var14.append("\t\tfloat n = ").append(var7[var10]).append(";\n");
            var14.append("\t\tfloat o = ").append(var7[var10 + 1]).append(";\n");
            var14.append("\t\tfloat p = fm(").append(mubGsAHRNv(var6[var10])).append(", ").append(var12).append(" - ").append(var11).append(") - (o - n);\n");
            var14.append("\t\tfloat q = fm(-")
               .append(mubGsAHRNv(var6[var10 + 1]))
               .append(", ")
               .append(var12)
               .append(" - ")
               .append(var11)
               .append(") + (o - n);\n");
            var14.append("\t\treturn lerpf(k, n, o) + fm(fm(k, 1.0f - k), lerpf(k, p, q));\n\t}\n");
         }

         var14.append("\t}\n\treturn 0.0f;\n");
         String var16 = "s" + this.count++;
         this.fvMIRXXLrQ.put(var1, var16);
         this.flsLmaFSLm.append("static float ").append(var16).append("(int x, int y, int z, P_ARGS) {\n").append(var14).append("}\n");
         return mvUvxPlVpa(var16);
      }
   }

   private static String mJJFIOwKvX(String var0, float[] var1, float[] var2, int var3) {
      float var4 = var2[var3];
      return var4 == 0.0F ? var0 : var0 + " + fm(" + mubGsAHRNv(var4) + ", f - " + mubGsAHRNv(var1[var3]) + ")";
   }

   private String normal(NoiseHolder var1) {
      NormalNoise var2 = var1.f_223998_();
      if (var2 == null) {
         return "(0.0)";
      }

      String var3 = this.fvMIRXXLrQ.get(var2);
      if (var3 != null) {
         return var3 + "(ARGS, P)";
      }

      NormalNoiseAccessor var4 = (NormalNoiseAccessor)var2;
      String var5 = this.mYQIDuAQEl(var4.sgvulkanite$first());
      String var6 = this.mYQIDuAQEl(var4.sgvulkanite$second());
      String var7 = "n" + this.count++;
      this.fvMIRXXLrQ.put(var2, var7);
      this.flsLmaFSLm
         .append("static double ")
         .append(var7)
         .append("(double d, double e, double f, N_ARGS) {\n")
         .append("\tdouble g = jm(d, 1.0181268882175227);\n\tdouble h = jm(e, 1.0181268882175227);\n\tdouble i = jm(f, 1.0181268882175227);\n")
         .append("\treturn jm(")
         .append(var5)
         .append("(d, e, f, P) + ")
         .append(var6)
         .append("(g, h, i, P), ")
         .append(mbneFSdXpG(var4.sgvulkanite$valueFactor()))
         .append(");\n}\n");
      return var7 + "(ARGS, P)";
   }

   private String mYQIDuAQEl(PerlinNoise var1) {
      String var2 = this.fvMIRXXLrQ.get(var1);
      if (var2 != null) {
         return var2;
      }

      PerlinNoiseAccessor var3 = (PerlinNoiseAccessor)var1;
      ImprovedNoise[] var4 = var3.sgvulkanite$noiseLevels();
      DoubleList var5 = var3.sgvulkanite$amplitudes();
      double var6 = var3.sgvulkanite$lowestFreqInputFactor();
      double var8 = var3.sgvulkanite$lowestFreqValueFactor();
      StringBuilder var10 = new StringBuilder("\tdouble i = 0.0;\n");

      for (int var11 = 0; var11 < var4.length; var11++) {
         ImprovedNoise var12 = var4[var11];
         if (var12 != null) {
            String var13 = mbneFSdXpG(var6);
            var10.append("\ti += jm(jm(")
               .append(mbneFSdXpG(var5.getDouble(var11)))
               .append(", ")
               .append(this.mdtAHhsuhO(var12, "wrap(jm(d, " + var13 + ")), wrap(jm(e, " + var13 + ")), wrap(jm(f, " + var13 + ")), 0.0, 0.0"))
               .append("), ")
               .append(mbneFSdXpG(var8))
               .append(");\n");
         }

         var6 *= 2.0;
         var8 /= 2.0;
      }

      var10.append("\treturn i;\n");
      String var14 = "p" + this.count++;
      this.fvMIRXXLrQ.put(var1, var14);
      this.flsLmaFSLm.append("static double ").append(var14).append("(double d, double e, double f, N_ARGS) {\n").append(var10).append("}\n");
      return var14;
   }

   private String mdtAHhsuhO(ImprovedNoise var1, String var2) {
      Integer var3 = this.fggtGhZCcb.get(var1);
      if (var3 == null) {
         var3 = this.fggtGhZCcb.size();
         this.fggtGhZCcb.put(var1, var3);
         this.fbttkOzkkl.writeBytes(((ImprovedNoiseAccessor)var1).sgvulkanite$p());
      }

      return "improved(P + "
         + var3 * 256
         + ", "
         + mbneFSdXpG(var1.f_75321_)
         + ", "
         + mbneFSdXpG(var1.f_75322_)
         + ", "
         + mbneFSdXpG(var1.f_75323_)
         + ", "
         + var2
         + ")";
   }

   private String mfZsIArBnp(DensityFunction var1, BlendedNoiseAccessor var2) {
      PerlinNoise var3 = var2.sgvulkanite$mainNoise();
      PerlinNoise var4 = var2.sgvulkanite$minLimitNoise();
      PerlinNoise var5 = var2.sgvulkanite$maxLimitNoise();
      if (((PerlinNoiseAccessor)var3).sgvulkanite$noiseLevels().length >= 8
         && ((PerlinNoiseAccessor)var4).sgvulkanite$noiseLevels().length >= 16
         && ((PerlinNoiseAccessor)var5).sgvulkanite$noiseLevels().length >= 16) {
         double var6 = var2.sgvulkanite$xzMultiplier();
         double var8 = var2.sgvulkanite$yMultiplier();
         double var10 = var2.sgvulkanite$xzFactor();
         double var12 = var2.sgvulkanite$yFactor();
         double var14 = var8 * var2.sgvulkanite$smearScaleMultiplier();
         double var16 = var14 / var12;
         StringBuilder var18 = new StringBuilder();
         var18.append("\tdouble d = jm((double)x, ").append(mbneFSdXpG(var6)).append(");\n");
         var18.append("\tdouble e = jm((double)y, ").append(mbneFSdXpG(var8)).append(");\n");
         var18.append("\tdouble f = jm((double)z, ").append(mbneFSdXpG(var6)).append(");\n");
         var18.append("\tdouble g = d / ").append(mbneFSdXpG(var10)).append(";\n");
         var18.append("\tdouble h = e / ").append(mbneFSdXpG(var12)).append(";\n");
         var18.append("\tdouble i = f / ").append(mbneFSdXpG(var10)).append(";\n");
         var18.append("\tdouble l = 0.0;\n\tdouble m = 0.0;\n\tdouble n = 0.0;\n");
         double var19 = 1.0;

         for (int var21 = 0; var21 < 8; var21++) {
            ImprovedNoise var22 = var3.m_75424_(var21);
            if (var22 != null) {
               String var23 = mbneFSdXpG(var19);
               var18.append("\tn += ")
                  .append(
                     this.mdtAHhsuhO(
                        var22,
                        "wrap(jm(g, "
                           + var23
                           + ")), wrap(jm(h, "
                           + var23
                           + ")), wrap(jm(i, "
                           + var23
                           + ")), "
                           + mbneFSdXpG(var16 * var19)
                           + ", jm(h, "
                           + var23
                           + ")"
                     )
                  )
                  .append(" / ")
                  .append(var23)
                  .append(";\n");
            }

            var19 /= 2.0;
         }

         var18.append("\tdouble q = (n / 10.0 + 1.0) / 2.0;\n\tint bl2 = q >= 1.0;\n\tint bl3 = q <= 0.0;\n");
         var19 = 1.0;

         for (int var27 = 0; var27 < 16; var27++) {
            String var28 = mbneFSdXpG(var19);
            String var29 = "wrap(jm(d, "
               + var28
               + ")), wrap(jm(e, "
               + var28
               + ")), wrap(jm(f, "
               + var28
               + ")), "
               + mbneFSdXpG(var14 * var19)
               + ", jm(e, "
               + var28
               + ")";
            ImprovedNoise var24 = var4.m_75424_(var27);
            if (var24 != null) {
               var18.append("\tif (!bl2) l += ").append(this.mdtAHhsuhO(var24, var29)).append(" / ").append(var28).append(";\n");
            }

            ImprovedNoise var25 = var5.m_75424_(var27);
            if (var25 != null) {
               var18.append("\tif (!bl3) m += ").append(this.mdtAHhsuhO(var25, var29)).append(" / ").append(var28).append(";\n");
            }

            var19 /= 2.0;
         }

         var18.append("\treturn clampedLerp(q, l / 512.0, m / 512.0) / 128.0;\n");
         return this.mykvKPSOxq(var1, var18.toString());
      } else {
         throw new CiQnKhaRwN.NykiVagkjQ("blended noise w/ fewer octaves");
      }
   }

   static String mQfUSWspcM(Throwable var0) {
      return var0.getMessage() == null ? var0.toString() : var0.getMessage().toLowerCase(Locale.ROOT);
   }

   static final class NykiVagkjQ extends RuntimeException {
      NykiVagkjQ(String var1) {
         super(var1, null, false, false);
      }
   }
}
