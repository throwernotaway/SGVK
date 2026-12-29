package mobius.seedgen.p6946dc94;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import mobius.seedgen.core.J17;
import mobius.seedgen.p548468a6.CXwsssHZTx;
import mobius.seedgen.p548468a6.CndgzUuXgj;
import net.minecraft.util.CubicSpline;
import net.minecraft.util.CubicSpline.Multipoint;
import net.minecraft.world.level.biome.Climate.Parameter;
import net.minecraft.world.level.biome.Climate.ParameterList;
import net.minecraft.world.level.biome.Climate.RTree.Leaf;
import net.minecraft.world.level.biome.Climate.RTree.Node;
import net.minecraft.world.level.biome.Climate.RTree.SubTree;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.DensityFunctions.Ap2;
import net.minecraft.world.level.levelgen.DensityFunctions.BeardifierMarker;
import net.minecraft.world.level.levelgen.DensityFunctions.BlendAlpha;
import net.minecraft.world.level.levelgen.DensityFunctions.BlendDensity;
import net.minecraft.world.level.levelgen.DensityFunctions.BlendOffset;
import net.minecraft.world.level.levelgen.DensityFunctions.Clamp;
import net.minecraft.world.level.levelgen.DensityFunctions.Constant;
import net.minecraft.world.level.levelgen.DensityFunctions.HolderHolder;
import net.minecraft.world.level.levelgen.DensityFunctions.Mapped;
import net.minecraft.world.level.levelgen.DensityFunctions.Marker;
import net.minecraft.world.level.levelgen.DensityFunctions.MulOrAdd;
import net.minecraft.world.level.levelgen.DensityFunctions.Noise;
import net.minecraft.world.level.levelgen.DensityFunctions.RangeChoice;
import net.minecraft.world.level.levelgen.DensityFunctions.Shift;
import net.minecraft.world.level.levelgen.DensityFunctions.ShiftA;
import net.minecraft.world.level.levelgen.DensityFunctions.ShiftB;
import net.minecraft.world.level.levelgen.DensityFunctions.ShiftedNoise;
import net.minecraft.world.level.levelgen.DensityFunctions.Spline;
import net.minecraft.world.level.levelgen.DensityFunctions.YClampedGradient;
import net.minecraft.world.level.levelgen.DensityFunctions.Marker.Type;
import net.minecraft.world.level.levelgen.DensityFunctions.Spline.Coordinate;
import net.minecraft.world.level.levelgen.synth.BlendedNoise;
import net.minecraft.world.level.levelgen.synth.ImprovedNoise;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;

public final class CyWlWsVhwU {
   private static final int NONE = -1;
   public final String source;
   public final int[] data;
   public final List<Object> biomes = new ArrayList<>();
   public final List<DensityFunction> fvkryECJGP;
   public final List<DensityFunction> finOfGvuJG = new ArrayList<>();
   public final int fCyRlVvMAR;
   public static final int fsLvmoUsMd = 289;
   private final IntArrayList fhzooyDEYz = new IntArrayList();
   private final Map<DensityFunction, Boolean> fiUlOlcKzj = new IdentityHashMap<>();
   private final Map<DensityFunction, Integer> ids = new IdentityHashMap<>();
   private final List<DensityFunction> fOYTlAyDEK = new ArrayList<>();
   private final Map<ImprovedNoise, Integer> fmqWjAvmig = new IdentityHashMap<>();
   private final Map<DensityFunction, String> fnZOXcSrmr = new IdentityHashMap<>();
   private final Map<BlendedNoise, String> fgRFBnawHL = new IdentityHashMap<>();
   private final Map<DensityFunction, String> fXhwPIxGXT = new IdentityHashMap<>();
   private final StringBuilder fZvTvVUyls = new StringBuilder();
   private final Map<Integer, String> fHsRmmItBQ = new LinkedHashMap<>();
   private final boolean fHxcVLECUc;
   private final int corners;
   private int fltLfxAutO;
   private static final String fUzhbzOypS = "#version 450\nlayout(local_size_x = 64) in;\n\nlayout(std430, binding = 0) readonly buffer Data { uint D[]; };\nlayout(std430, binding = 1) readonly buffer Jobs { ivec4 jobs[]; };\nlayout(std430, binding = 2) writeonly buffer OutInts { int outInts[]; };\n\nlayout(std430, binding = 3) buffer OutFloats { float outFloats[]; };\n\nlayout(push_constant) uniform Push {\n    int mode;\n    int count;\n    int pad0;\n    int pad1;\n};\n\nint gX;\nint gZ;\n\nconst int GRID_THREADS = 289;\nint climateTarget[7];\n\n\nvoid g28521083(int n, uint k, out int ip, out uint fp) {\n    uint a = uint(abs(n));\n    uint h2, l2, h1, l1;\n    umulExtended(a, D[k + 2u], h2, l2);\n    umulExtended(a, D[k + 1u], h1, l1);\n    uint carry;\n    uint f = uaddCarry(l1, h2, carry);\n    uint i = a * D[k] + h1 + carry;\n    if (n < 0) {\n        f = ~f + 1u;\n        i = ~i + (f == 0u ? 1u : 0u);\n    }\n    ip = int(i);\n    fp = f;\n}\n\nvoid gef6d79b8(inout int ip, inout uint fp, float s) {\n    float fl = floor(s);\n    uint sf = uint(min((s - fl) * 4294967296.0, 4294967040.0));\n    uint carry;\n    fp = uaddCarry(fp, sf, carry);\n    ip += int(fl) + int(carry);\n}\n\n\nint gd7a8c7b8(int ip) {\n    return ((ip + 16777216) & 33554431) - 16777216;\n}\n\nvoid axis(int n, uint k, float shift, out int ip, out uint fp) {\n    g28521083(n, k, ip, fp);\n    if (shift != 0.0) {\n        gef6d79b8(ip, fp, shift);\n    }\n    ip = gd7a8c7b8(ip);\n}\n\n\nint g695a56e6(int ip, uint fp, uint offset) {\n    uint carry;\n    uaddCarry(fp, D[offset + 1u], carry);\n    return ip + int(D[offset]) + int(carry);\n}\n\nfloat g13bdc8d5(uint fp, uint offset) {\n    uint carry;\n    return float(uaddCarry(fp, D[offset + 1u], carry)) * 2.3283064365386963e-10;\n}\n\nint P(uint table, int i) {\n    uint j = uint(i) & 255u;\n    return int((D[table + (j >> 2u)] >> ((j & 3u) << 3u)) & 255u);\n}\n\n\nfloat gfdb2f9bd(int hash, float x, float y, float z) {\n    int h = hash & 15;\n    float u = h < 8 ? x : y;\n    float v = h < 4 ? y : (h == 12 || h == 14 ? x : z);\n    return ((h & 1) == 0 ? u : -u) + ((h & 2) == 0 ? v : -v);\n}\n\nfloat g9c9abf46(float t) {\n    return t * t * t * (t * (t * 6.0 - 15.0) + 10.0);\n}\n\nfloat g1283f7d0(float a, float p0, float p1) {\n    return p0 + a * (p1 - p0);\n}\n\n\n\nfloat gc6ae935e(uint table, ivec3 c, vec3 r, float yScale, float yFudge, float fudgeRatio) {\n    float yr = r.y;\n    if (yScale != 0.0) {\n        float ratio = yFudge >= 0.0 && yFudge < r.y ? fudgeRatio : r.y / yScale;\n        yr = r.y - floor(ratio + 1.0e-7) * yScale;\n    }\n    int x0 = P(table, c.x);\n    int x1 = P(table, c.x + 1);\n    int xy00 = P(table, x0 + c.y);\n    int xy01 = P(table, x0 + c.y + 1);\n    int xy10 = P(table, x1 + c.y);\n    int xy11 = P(table, x1 + c.y + 1);\n    float d000 = gfdb2f9bd(P(table, xy00 + c.z), r.x, yr, r.z);\n    float d100 = gfdb2f9bd(P(table, xy10 + c.z), r.x - 1.0, yr, r.z);\n    float d010 = gfdb2f9bd(P(table, xy01 + c.z), r.x, yr - 1.0, r.z);\n    float d110 = gfdb2f9bd(P(table, xy11 + c.z), r.x - 1.0, yr - 1.0, r.z);\n    float d001 = gfdb2f9bd(P(table, xy00 + c.z + 1), r.x, yr, r.z - 1.0);\n    float d101 = gfdb2f9bd(P(table, xy10 + c.z + 1), r.x - 1.0, yr, r.z - 1.0);\n    float d011 = gfdb2f9bd(P(table, xy01 + c.z + 1), r.x, yr - 1.0, r.z - 1.0);\n    float d111 = gfdb2f9bd(P(table, xy11 + c.z + 1), r.x - 1.0, yr - 1.0, r.z - 1.0);\n    float ax = g9c9abf46(r.x);\n    float ay = g9c9abf46(r.y);\n    float az = g9c9abf46(r.z);\n    float z0 = g1283f7d0(ay, g1283f7d0(ax, d000, d100), g1283f7d0(ax, d010, d110));\n    float z1 = g1283f7d0(ay, g1283f7d0(ax, d001, d101), g1283f7d0(ax, d011, d111));\n    return g1283f7d0(az, z0, z1);\n}\n\nfloat normalNoise(uint index, uint count, int sx, int sy, int sz, vec3 shift) {\n    float value = 0.0;\n    for (uint o = 0u; o < count; o++) {\n        uint r = index + o * 12u;\n        uint table = D[r];\n        float f = uintBitsToFloat(D[r + 10u]);\n        int ix, iy, iz;\n        uint fx, fy, fz;\n        axis(sx, r + 1u, shift.x * f, ix, fx);\n        axis(sy, r + 4u, shift.y * f, iy, fy);\n        axis(sz, r + 7u, shift.z * f, iz, fz);\n        ivec3 c;\n        vec3 frac;\n        c = ivec3(g695a56e6(ix, fx, table + 64u), g695a56e6(iy, fy, table + 66u), g695a56e6(iz, fz, table + 68u));\n        frac = vec3(g13bdc8d5(fx, table + 64u), g13bdc8d5(fy, table + 66u), g13bdc8d5(fz, table + 68u));\n        value += uintBitsToFloat(D[r + 11u]) * gc6ae935e(table, c, frac, 0.0, 0.0, 0.0);\n    }\n    return value;\n}\n\nfloat g8dcf6919(float x) {\n    float c = x < -1.0 ? -1.0 : min(x, 1.0);\n    return c / 2.0 - c * c * c / 24.0;\n}\n\nfloat g74c32982(float t, float a, float b) {\n    return t < 0.0 ? a : (t > 1.0 ? b : g1283f7d0(t, a, b));\n}\n\nfloat g59a5d92b(float v, float fromMin, float fromMax, float toMin, float toMax) {\n    return g74c32982((v - fromMin) / (fromMax - fromMin), toMin, toMax);\n}\n\nfloat blended(uint main, uint limit, int y, float smear) {\n    float fudgeRatio = float(y) / smear;\n    float mainValue = 0.0;\n    for (uint i = 0u; i < 8u; i++) {\n        uint r = main + i * 10u;\n        uint table = D[r];\n        if (table == 0xFFFFFFFFu) continue;\n        int ix, iy, iz;\n        uint fx, fy, fz;\n        axis(gX, r + 1u, 0.0, ix, fx);\n        axis(y, r + 4u, 0.0, iy, fy);\n        axis(gZ, r + 1u, 0.0, iz, fz);\n        ivec3 c;\n        vec3 frac;\n        c = ivec3(g695a56e6(ix, fx, table + 64u), g695a56e6(iy, fy, table + 66u), g695a56e6(iz, fz, table + 68u));\n        frac = vec3(g13bdc8d5(fx, table + 64u), g13bdc8d5(fy, table + 66u), g13bdc8d5(fz, table + 68u));\n        mainValue += gc6ae935e(table, c, frac, uintBitsToFloat(D[r + 7u]), float(y) * uintBitsToFloat(D[r + 8u]), fudgeRatio) * uintBitsToFloat(D[r + 9u]);\n    }\n    float factor = (mainValue / 10.0 + 1.0) / 2.0;\n    bool isMax = factor >= 1.0;\n    bool isMin = factor <= 0.0;\n    float blendMin = 0.0;\n    float blendMax = 0.0;\n    for (uint i = 0u; i < 16u; i++) {\n        uint r = limit + i * 11u;\n        uint minTable = isMax ? 0xFFFFFFFFu : D[r];\n        uint maxTable = isMin ? 0xFFFFFFFFu : D[r + 1u];\n        if (minTable == 0xFFFFFFFFu && maxTable == 0xFFFFFFFFu) continue;\n        int ix, iy, iz;\n        uint fx, fy, fz;\n        axis(gX, r + 2u, 0.0, ix, fx);\n        axis(y, r + 5u, 0.0, iy, fy);\n        axis(gZ, r + 2u, 0.0, iz, fz);\n        float yScale = uintBitsToFloat(D[r + 8u]);\n        float fudge = float(y) * uintBitsToFloat(D[r + 9u]);\n        float weight = uintBitsToFloat(D[r + 10u]);\n        ivec3 c;\n        vec3 frac;\n        if (minTable != 0xFFFFFFFFu) {\n            c = ivec3(g695a56e6(ix, fx, minTable + 64u), g695a56e6(iy, fy, minTable + 66u), g695a56e6(iz, fz, minTable + 68u));\n            frac = vec3(g13bdc8d5(fx, minTable + 64u), g13bdc8d5(fy, minTable + 66u), g13bdc8d5(fz, minTable + 68u));\n            blendMin += gc6ae935e(minTable, c, frac, yScale, fudge, fudgeRatio) * weight;\n        }\n        if (maxTable != 0xFFFFFFFFu) {\n            c = ivec3(g695a56e6(ix, fx, maxTable + 64u), g695a56e6(iy, fy, maxTable + 66u), g695a56e6(iz, fz, maxTable + 68u));\n            frac = vec3(g13bdc8d5(fx, maxTable + 64u), g13bdc8d5(fy, maxTable + 66u), g13bdc8d5(fz, maxTable + 68u));\n            blendMax += gc6ae935e(maxTable, c, frac, yScale, fudge, fudgeRatio) * weight;\n        }\n    }\n    return g74c32982(factor, blendMin / 512.0, blendMax / 512.0) / 128.0;\n}\n\nfloat gdd96be0d(float x, float x1, float dx, float d1, float d2, float y1, float y2) {\n    float t = (x - x1) / dx;\n    float a = d1 * dx - (y2 - y1);\n    float b = -d2 * dx + (y2 - y1);\n    return g1283f7d0(t, y1, y2) + t * (1.0 - t) * g1283f7d0(t, a, b);\n}\n\n";
   private static final String BIOMES = "uvec2 g92c39141(uvec2 a, uvec2 b) {\n    uint carry;\n    uint lo = uaddCarry(a.y, b.y, carry);\n    return uvec2(a.x + b.x + carry, lo);\n}\n\nbool gdfdb828f(uvec2 a, uvec2 b) {\n    return a.x < b.x || (a.x == b.x && a.y < b.y);\n}\n\n\nuvec2 g420a6a34(uint node) {\n    uvec2 sum = uvec2(0u);\n    for (uint i = 0u; i < 7u; i++) {\n        int lo = int(D[node + 2u + i * 2u]);\n        int hi = int(D[node + 3u + i * 2u]);\n        int t = climateTarget[i];\n        int d = t > hi ? t - hi : max(lo - t, 0);\n        uint sqHi, sqLo;\n        umulExtended(uint(d), uint(d), sqHi, sqLo);\n        sum = g92c39141(sum, uvec2(sqHi, sqLo));\n    }\n    return sum;\n}\n\n\nint ge994664c(int y) {\n    g5563f4fc(y);\n    if ((D[TREE] & 0x80000000u) != 0u) return int(D[TREE] & 0x7FFFFFFFu);\n    uint nodes[16];\n    uint next[16];\n    int sp = 1;\n    nodes[0] = TREE;\n    next[0] = 0u;\n    uvec2 best = uvec2(0xFFFFFFFFu);\n    uint bestLeaf = TREE;\n    while (sp > 0) {\n        uint node = nodes[sp - 1];\n        uint i = next[sp - 1];\n        if (i >= D[node]) {\n            sp--;\n            continue;\n        }\n        next[sp - 1] = i + 1u;\n        uint child = D[node + 1u] + i * 16u;\n        uvec2 distance = g420a6a34(child);\n        if (gdfdb828f(distance, best)) {\n            if ((D[child] & 0x80000000u) != 0u) {\n                best = distance;\n                bestLeaf = child;\n            } else {\n                nodes[sp] = child;\n                next[sp] = 0u;\n                sp++;\n            }\n        }\n    }\n    return int(D[bestLeaf] & 0x7FFFFFFFu);\n}\n\n";
   private static final String frCBzbuxHn = "\n\n\nint evaluations;\n\nint surface() {\n    int top = MAX_Y - 1;\n    int estimate = clamp(int(g544b99eb()), MIN_Y, top);\n    int start = min(top, estimate + MARGIN);\n    start = MIN_Y + (start - MIN_Y) / STEP * STEP;\n    int solidY = MIN_Y - 1;\n    int airY = 0x7fffffff;\n    int phase = 0;\n    int y = start;\n    for (int guard = 0; guard < 1024; guard++) {\n        if (INTERPOLATED) {\n            int k = (y - MIN_Y) / STEP;\n            int need = !cornerKnown[k] ? k : (y - MIN_Y != k * STEP && !cornerKnown[k + 1] ? k + 1 : -1);\n            if (need >= 0) {\n                evaluations++;\n                g3936568e(need);\n                continue;\n            }\n        } else {\n            evaluations++;\n        }\n        bool s = gfd3d7335(y) > 0.0;\n        if (phase == 0) {\n            if (s) {\n                solidY = y;\n                phase = airY == 0x7fffffff ? 1 : 2;\n            } else {\n                airY = y;\n                if (y - STEP < MIN_Y) return MIN_Y - 1;\n                y -= STEP;\n                continue;\n            }\n        } else if (s) {\n            solidY = y;\n        } else {\n            airY = y;\n            phase = 2;\n        }\n        if (phase == 1) {\n            if (solidY >= top) return top;\n            y = min(top, solidY + STEP);\n        } else {\n            if (airY - solidY <= 1) return solidY;\n            y = (solidY + airY) >> 1;\n        }\n    }\n    return solidY;\n}\n\nvoid main() {\n    int id = int(gl_GlobalInvocationID.x);\n    if (id >= count) return;\n    if (mode == 0) {\n        ivec4 job = jobs[id];\n        gX = job.x;\n        gZ = job.z;\n        column();\n        gbde5f710(job.y, id * NODES);\n    } else if (mode == 4) {\n        \n        \n        ivec4 grid = jobs[pad0 + id / GRID_THREADS];\n        int c = id % GRID_THREADS;\n        if (c >= grid.z * grid.z) return;\n        gX = grid.x + (c % grid.z) * 4;\n        gZ = grid.y + (c / grid.z) * 4;\n        column();\n        g6e6c6449();\n        gridBase = -1;\n        for (int k = 0; k < CORNERS; k++) {\n            g3936568e(k);\n            gce41c2d0(grid.w + (c * CORNERS + k) * INTERPOLATIONS, k);\n        }\n    } else {\n        \n        \n        ivec4 tile = jobs[id >> 10];\n        int index = id & 1023;\n        gX = tile.x + (index & 31) * tile.z;\n        gZ = tile.y + (index >> 5) * tile.z;\n        column();\n        g6e6c6449();\n        gridBase = -1;\n        if (pad0 > 0 && INTERPOLATIONS > 0) {\n            ivec4 grid = jobs[pad0 + (id >> 10)];\n            gridBase = grid.w;\n            gridX0 = grid.x;\n            gridZ0 = grid.y;\n            gridSide = grid.z;\n        }\n        if (mode == 2) {\n            outInts[tile.w + index] = int(g544b99eb());\n        } else if (mode == 3) {\n            evaluations = 0;\n            surface();\n            outInts[tile.w + index] = evaluations;\n        } else {\n            int top = surface();\n            outInts[tile.w + index] = top;\n            if (CLIMATE) {\n                \n                outInts[tile.w + 1024 + index] = ge994664c(((max(top, SEA_LEVEL)) >> 2) << 2);\n            }\n        }\n    }\n}\n";

   public int mfEWobPTkc() {
      return this.corners * this.fHsRmmItBQ.size();
   }

   public boolean mXiIcsAocf() {
      return !this.fHsRmmItBQ.isEmpty();
   }

   private CyWlWsVhwU(
      DensityFunction var1, DensityFunction var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8, CyWlWsVhwU.NjSZhkZlPG var9
   ) {
      this.fHxcVLECUc = var8;
      this.corners = var4 / var5 + 1;
      DensityFunction var10 = this.msaJJNIgAT(var1);
      DensityFunction var11 = this.msaJJNIgAT(var2);
      this.visit(var10);
      this.visit(var11);
      DensityFunction[] var12 = var9 == null
         ? new DensityFunction[0]
         : new DensityFunction[]{
            this.msaJJNIgAT(var9.temperature()),
            this.msaJJNIgAT(var9.humidity()),
            this.msaJJNIgAT(var9.continentalness()),
            this.msaJJNIgAT(var9.erosion()),
            this.msaJJNIgAT(var9.depth()),
            this.msaJJNIgAT(var9.weirdness())
         };

      for (DensityFunction var16 : var12) {
         if (this.mXIsxlXFvs(var16, Collections.newSetFromMap(new IdentityHashMap<>()))) {
            throw new UnsupportedOperationException("GPU density: interpolated climate");
         }

         this.visit(var16);
      }

      List var22 = this.fOYTlAyDEK.stream().filter(var0 -> inline(var0) == null).toList();
      this.fvkryECJGP = var7 ? var22 : List.of();
      this.fCyRlVvMAR = var22.size();
      StringBuilder var23 = new StringBuilder("void column() {\n    int y = 0;\n");

      for (DensityFunction var26 : var22) {
         if (this.mPBnzUajJT(var26)) {
            StringBuilder var17 = new StringBuilder();
            String var18 = this.mTDEOIdcFG(var26, var17, new IdentityHashMap<>());
            var23.append(var17).append("    f").append(this.ids.get(var26)).append(" = ").append(var18).append(";\n");
         }
      }

      var23.append("}\n");
      String var25 = this.entry(var10);
      StringBuilder var27 = new StringBuilder();
      if (var9 != null) {
         int var28 = this.tree(var9.parameterList());
         var27.append("const uint TREE = ").append(var28).append("u;\nconst int SEA_LEVEL = ").append(var9.seaLevel()).append(";\n");
         var27.append("void g5563f4fc(int y) {\n");

         for (int var30 = 0; var30 < 6; var30++) {
            DensityFunction var19 = var12[var30];
            String var20 = !this.mPBnzUajJT(var19) && inline(var19) == null ? this.entry(var19) + "(y)" : this.mJXRXzzofQ(var19);
            var27.append("    climateTarget[").append(var30).append("] = int(").append(var20).append(" * 10000.0);\n");
         }

         var27.append("    climateTarget[6] = 0;\n}\n");
      }

      StringBuilder var29 = new StringBuilder("void gbde5f710(int y, int base) {\n");
      if (var7) {
         var29.append(this.mbKQdmivOH(var22));

         for (int var31 = 0; var31 < var22.size(); var31++) {
            var29.append("    outFloats[base + ").append(var31).append("] = ").append(this.mJXRXzzofQ((DensityFunction)var22.get(var31))).append(";\n");
         }
      }

      var29.append("}\n");
      StringBuilder var32 = new StringBuilder(
         "#version 450\nlayout(local_size_x = 64) in;\n\nlayout(std430, binding = 0) readonly buffer Data { uint D[]; };\nlayout(std430, binding = 1) readonly buffer Jobs { ivec4 jobs[]; };\nlayout(std430, binding = 2) writeonly buffer OutInts { int outInts[]; };\n\nlayout(std430, binding = 3) buffer OutFloats { float outFloats[]; };\n\nlayout(push_constant) uniform Push {\n    int mode;\n    int count;\n    int pad0;\n    int pad1;\n};\n\nint gX;\nint gZ;\n\nconst int GRID_THREADS = 289;\nint climateTarget[7];\n\n\nvoid g28521083(int n, uint k, out int ip, out uint fp) {\n    uint a = uint(abs(n));\n    uint h2, l2, h1, l1;\n    umulExtended(a, D[k + 2u], h2, l2);\n    umulExtended(a, D[k + 1u], h1, l1);\n    uint carry;\n    uint f = uaddCarry(l1, h2, carry);\n    uint i = a * D[k] + h1 + carry;\n    if (n < 0) {\n        f = ~f + 1u;\n        i = ~i + (f == 0u ? 1u : 0u);\n    }\n    ip = int(i);\n    fp = f;\n}\n\nvoid gef6d79b8(inout int ip, inout uint fp, float s) {\n    float fl = floor(s);\n    uint sf = uint(min((s - fl) * 4294967296.0, 4294967040.0));\n    uint carry;\n    fp = uaddCarry(fp, sf, carry);\n    ip += int(fl) + int(carry);\n}\n\n\nint gd7a8c7b8(int ip) {\n    return ((ip + 16777216) & 33554431) - 16777216;\n}\n\nvoid axis(int n, uint k, float shift, out int ip, out uint fp) {\n    g28521083(n, k, ip, fp);\n    if (shift != 0.0) {\n        gef6d79b8(ip, fp, shift);\n    }\n    ip = gd7a8c7b8(ip);\n}\n\n\nint g695a56e6(int ip, uint fp, uint offset) {\n    uint carry;\n    uaddCarry(fp, D[offset + 1u], carry);\n    return ip + int(D[offset]) + int(carry);\n}\n\nfloat g13bdc8d5(uint fp, uint offset) {\n    uint carry;\n    return float(uaddCarry(fp, D[offset + 1u], carry)) * 2.3283064365386963e-10;\n}\n\nint P(uint table, int i) {\n    uint j = uint(i) & 255u;\n    return int((D[table + (j >> 2u)] >> ((j & 3u) << 3u)) & 255u);\n}\n\n\nfloat gfdb2f9bd(int hash, float x, float y, float z) {\n    int h = hash & 15;\n    float u = h < 8 ? x : y;\n    float v = h < 4 ? y : (h == 12 || h == 14 ? x : z);\n    return ((h & 1) == 0 ? u : -u) + ((h & 2) == 0 ? v : -v);\n}\n\nfloat g9c9abf46(float t) {\n    return t * t * t * (t * (t * 6.0 - 15.0) + 10.0);\n}\n\nfloat g1283f7d0(float a, float p0, float p1) {\n    return p0 + a * (p1 - p0);\n}\n\n\n\nfloat gc6ae935e(uint table, ivec3 c, vec3 r, float yScale, float yFudge, float fudgeRatio) {\n    float yr = r.y;\n    if (yScale != 0.0) {\n        float ratio = yFudge >= 0.0 && yFudge < r.y ? fudgeRatio : r.y / yScale;\n        yr = r.y - floor(ratio + 1.0e-7) * yScale;\n    }\n    int x0 = P(table, c.x);\n    int x1 = P(table, c.x + 1);\n    int xy00 = P(table, x0 + c.y);\n    int xy01 = P(table, x0 + c.y + 1);\n    int xy10 = P(table, x1 + c.y);\n    int xy11 = P(table, x1 + c.y + 1);\n    float d000 = gfdb2f9bd(P(table, xy00 + c.z), r.x, yr, r.z);\n    float d100 = gfdb2f9bd(P(table, xy10 + c.z), r.x - 1.0, yr, r.z);\n    float d010 = gfdb2f9bd(P(table, xy01 + c.z), r.x, yr - 1.0, r.z);\n    float d110 = gfdb2f9bd(P(table, xy11 + c.z), r.x - 1.0, yr - 1.0, r.z);\n    float d001 = gfdb2f9bd(P(table, xy00 + c.z + 1), r.x, yr, r.z - 1.0);\n    float d101 = gfdb2f9bd(P(table, xy10 + c.z + 1), r.x - 1.0, yr, r.z - 1.0);\n    float d011 = gfdb2f9bd(P(table, xy01 + c.z + 1), r.x, yr - 1.0, r.z - 1.0);\n    float d111 = gfdb2f9bd(P(table, xy11 + c.z + 1), r.x - 1.0, yr - 1.0, r.z - 1.0);\n    float ax = g9c9abf46(r.x);\n    float ay = g9c9abf46(r.y);\n    float az = g9c9abf46(r.z);\n    float z0 = g1283f7d0(ay, g1283f7d0(ax, d000, d100), g1283f7d0(ax, d010, d110));\n    float z1 = g1283f7d0(ay, g1283f7d0(ax, d001, d101), g1283f7d0(ax, d011, d111));\n    return g1283f7d0(az, z0, z1);\n}\n\nfloat normalNoise(uint index, uint count, int sx, int sy, int sz, vec3 shift) {\n    float value = 0.0;\n    for (uint o = 0u; o < count; o++) {\n        uint r = index + o * 12u;\n        uint table = D[r];\n        float f = uintBitsToFloat(D[r + 10u]);\n        int ix, iy, iz;\n        uint fx, fy, fz;\n        axis(sx, r + 1u, shift.x * f, ix, fx);\n        axis(sy, r + 4u, shift.y * f, iy, fy);\n        axis(sz, r + 7u, shift.z * f, iz, fz);\n        ivec3 c;\n        vec3 frac;\n        c = ivec3(g695a56e6(ix, fx, table + 64u), g695a56e6(iy, fy, table + 66u), g695a56e6(iz, fz, table + 68u));\n        frac = vec3(g13bdc8d5(fx, table + 64u), g13bdc8d5(fy, table + 66u), g13bdc8d5(fz, table + 68u));\n        value += uintBitsToFloat(D[r + 11u]) * gc6ae935e(table, c, frac, 0.0, 0.0, 0.0);\n    }\n    return value;\n}\n\nfloat g8dcf6919(float x) {\n    float c = x < -1.0 ? -1.0 : min(x, 1.0);\n    return c / 2.0 - c * c * c / 24.0;\n}\n\nfloat g74c32982(float t, float a, float b) {\n    return t < 0.0 ? a : (t > 1.0 ? b : g1283f7d0(t, a, b));\n}\n\nfloat g59a5d92b(float v, float fromMin, float fromMax, float toMin, float toMax) {\n    return g74c32982((v - fromMin) / (fromMax - fromMin), toMin, toMax);\n}\n\nfloat blended(uint main, uint limit, int y, float smear) {\n    float fudgeRatio = float(y) / smear;\n    float mainValue = 0.0;\n    for (uint i = 0u; i < 8u; i++) {\n        uint r = main + i * 10u;\n        uint table = D[r];\n        if (table == 0xFFFFFFFFu) continue;\n        int ix, iy, iz;\n        uint fx, fy, fz;\n        axis(gX, r + 1u, 0.0, ix, fx);\n        axis(y, r + 4u, 0.0, iy, fy);\n        axis(gZ, r + 1u, 0.0, iz, fz);\n        ivec3 c;\n        vec3 frac;\n        c = ivec3(g695a56e6(ix, fx, table + 64u), g695a56e6(iy, fy, table + 66u), g695a56e6(iz, fz, table + 68u));\n        frac = vec3(g13bdc8d5(fx, table + 64u), g13bdc8d5(fy, table + 66u), g13bdc8d5(fz, table + 68u));\n        mainValue += gc6ae935e(table, c, frac, uintBitsToFloat(D[r + 7u]), float(y) * uintBitsToFloat(D[r + 8u]), fudgeRatio) * uintBitsToFloat(D[r + 9u]);\n    }\n    float factor = (mainValue / 10.0 + 1.0) / 2.0;\n    bool isMax = factor >= 1.0;\n    bool isMin = factor <= 0.0;\n    float blendMin = 0.0;\n    float blendMax = 0.0;\n    for (uint i = 0u; i < 16u; i++) {\n        uint r = limit + i * 11u;\n        uint minTable = isMax ? 0xFFFFFFFFu : D[r];\n        uint maxTable = isMin ? 0xFFFFFFFFu : D[r + 1u];\n        if (minTable == 0xFFFFFFFFu && maxTable == 0xFFFFFFFFu) continue;\n        int ix, iy, iz;\n        uint fx, fy, fz;\n        axis(gX, r + 2u, 0.0, ix, fx);\n        axis(y, r + 5u, 0.0, iy, fy);\n        axis(gZ, r + 2u, 0.0, iz, fz);\n        float yScale = uintBitsToFloat(D[r + 8u]);\n        float fudge = float(y) * uintBitsToFloat(D[r + 9u]);\n        float weight = uintBitsToFloat(D[r + 10u]);\n        ivec3 c;\n        vec3 frac;\n        if (minTable != 0xFFFFFFFFu) {\n            c = ivec3(g695a56e6(ix, fx, minTable + 64u), g695a56e6(iy, fy, minTable + 66u), g695a56e6(iz, fz, minTable + 68u));\n            frac = vec3(g13bdc8d5(fx, minTable + 64u), g13bdc8d5(fy, minTable + 66u), g13bdc8d5(fz, minTable + 68u));\n            blendMin += gc6ae935e(minTable, c, frac, yScale, fudge, fudgeRatio) * weight;\n        }\n        if (maxTable != 0xFFFFFFFFu) {\n            c = ivec3(g695a56e6(ix, fx, maxTable + 64u), g695a56e6(iy, fy, maxTable + 66u), g695a56e6(iz, fz, maxTable + 68u));\n            frac = vec3(g13bdc8d5(fx, maxTable + 64u), g13bdc8d5(fy, maxTable + 66u), g13bdc8d5(fz, maxTable + 68u));\n            blendMax += gc6ae935e(maxTable, c, frac, yScale, fudge, fudgeRatio) * weight;\n        }\n    }\n    return g74c32982(factor, blendMin / 512.0, blendMax / 512.0) / 128.0;\n}\n\nfloat gdd96be0d(float x, float x1, float dx, float d1, float d2, float y1, float y2) {\n    float t = (x - x1) / dx;\n    float a = d1 * dx - (y2 - y1);\n    float b = -d2 * dx + (y2 - y1);\n    return g1283f7d0(t, y1, y2) + t * (1.0 - t) * g1283f7d0(t, a, b);\n}\n\n"
      );
      var32.append(
         String.format(
            Locale.ROOT,
            "const int MIN_Y = %d;\nconst int MAX_Y = %d;\nconst int STEP = %d;\nconst int MARGIN = %d;\nconst int NODES = %d;\n",
            var3,
            var3 + var4,
            var5,
            var6,
            this.fCyRlVvMAR
         )
      );
      var32.append("const int CORNERS = ").append(this.corners).append(";\nconst bool INTERPOLATED = ").append(!this.fHsRmmItBQ.isEmpty()).append(";\n");
      var32.append("bool cornerKnown[CORNERS];\n");

      for (int var37 : this.fHsRmmItBQ.keySet()) {
         var32.append("float c").append(var37).append("[CORNERS];\n");
      }

      for (DensityFunction var38 : var22) {
         if (this.mPBnzUajJT(var38)) {
            var32.append("float f").append(this.ids.get(var38)).append(";\n");
         }
      }

      var32.append(this.fZvTvVUyls);
      var32.append("const int INTERPOLATIONS = ").append(this.fHsRmmItBQ.size()).append(";\n");
      var32.append("int gridBase = -1;\nint gridX0;\nint gridZ0;\nint gridSide;\n");
      var32.append("float g0b48a77a(int j, int k) {\n    int dx = gX - gridX0;\n    int dz = gZ - gridZ0;\n    int cx = dx >> 2;\n    int cz = dz >> 2;\n")
         .append("    float fx = float(dx & 3) * 0.25;\n    float fz = float(dz & 3) * 0.25;\n")
         .append(
            "    int c00 = cz * gridSide + cx;\n    int c10 = c00 + (fx > 0.0 ? 1 : 0);\n    int c01 = c00 + (fz > 0.0 ? gridSide : 0);\n    int c11 = c01 + (fx > 0.0 ? 1 : 0);\n"
         )
         .append("    float v00 = outFloats[gridBase + (c00 * CORNERS + k) * INTERPOLATIONS + j];\n")
         .append("    float v10 = outFloats[gridBase + (c10 * CORNERS + k) * INTERPOLATIONS + j];\n")
         .append("    float v01 = outFloats[gridBase + (c01 * CORNERS + k) * INTERPOLATIONS + j];\n")
         .append("    float v11 = outFloats[gridBase + (c11 * CORNERS + k) * INTERPOLATIONS + j];\n")
         .append("    return g1283f7d0(fz, g1283f7d0(fx, v00, v10), g1283f7d0(fx, v01, v11));\n}\n");
      var32.append("void g3936568e(int k) {\n    cornerKnown[k] = true;\n    int y = MIN_Y + k * STEP;\n    if (gridBase >= 0) {\n");
      int var35 = 0;

      for (int var21 : this.fHsRmmItBQ.keySet()) {
         var32.append("        c").append(var21).append("[k] = g0b48a77a(").append(var35++).append(", k);\n");
      }

      var32.append("        return;\n    }\n");
      this.fHsRmmItBQ.forEach((var1x, var2x) -> var32.append("    c").append(var1x).append("[k] = ").append(var2x).append("(y);\n"));
      var32.append("}\nvoid gce41c2d0(int at, int k) {\n");
      var35 = 0;

      for (int var41 : this.fHsRmmItBQ.keySet()) {
         var32.append("    outFloats[at + ").append(var35++).append("] = c").append(var41).append("[k];\n");
      }

      var32.append("}\nvoid g6e6c6449() {\n    for (int k = 0; k < CORNERS; k++) {\n        cornerKnown[k] = false;\n");
      this.fHsRmmItBQ.keySet().forEach(var1x -> var32.append("        c").append(var1x).append("[k] = 0.0;\n"));
      var32.append("    }\n}\n");
      var32.append(var23);
      var32.append("float gfd3d7335(int y) { return ").append(var25).append("(y); }\n");
      var32.append("float g544b99eb() { return ").append(this.mJXRXzzofQ(var11)).append("; }\n");
      var32.append(var29);
      var32.append("const bool CLIMATE = ").append(var9 != null).append(";\n");
      var32.append(var9 != null ? var27.toString() : "const uint TREE = 0u;\nconst int SEA_LEVEL = 0;\nvoid g5563f4fc(int y) {\n}\n");
      var32.append(
         "uvec2 g92c39141(uvec2 a, uvec2 b) {\n    uint carry;\n    uint lo = uaddCarry(a.y, b.y, carry);\n    return uvec2(a.x + b.x + carry, lo);\n}\n\nbool gdfdb828f(uvec2 a, uvec2 b) {\n    return a.x < b.x || (a.x == b.x && a.y < b.y);\n}\n\n\nuvec2 g420a6a34(uint node) {\n    uvec2 sum = uvec2(0u);\n    for (uint i = 0u; i < 7u; i++) {\n        int lo = int(D[node + 2u + i * 2u]);\n        int hi = int(D[node + 3u + i * 2u]);\n        int t = climateTarget[i];\n        int d = t > hi ? t - hi : max(lo - t, 0);\n        uint sqHi, sqLo;\n        umulExtended(uint(d), uint(d), sqHi, sqLo);\n        sum = g92c39141(sum, uvec2(sqHi, sqLo));\n    }\n    return sum;\n}\n\n\nint ge994664c(int y) {\n    g5563f4fc(y);\n    if ((D[TREE] & 0x80000000u) != 0u) return int(D[TREE] & 0x7FFFFFFFu);\n    uint nodes[16];\n    uint next[16];\n    int sp = 1;\n    nodes[0] = TREE;\n    next[0] = 0u;\n    uvec2 best = uvec2(0xFFFFFFFFu);\n    uint bestLeaf = TREE;\n    while (sp > 0) {\n        uint node = nodes[sp - 1];\n        uint i = next[sp - 1];\n        if (i >= D[node]) {\n            sp--;\n            continue;\n        }\n        next[sp - 1] = i + 1u;\n        uint child = D[node + 1u] + i * 16u;\n        uvec2 distance = g420a6a34(child);\n        if (gdfdb828f(distance, best)) {\n            if ((D[child] & 0x80000000u) != 0u) {\n                best = distance;\n                bestLeaf = child;\n            } else {\n                nodes[sp] = child;\n                next[sp] = 0u;\n                sp++;\n            }\n        }\n    }\n    return int(D[bestLeaf] & 0x7FFFFFFFu);\n}\n\n"
      );
      var32.append(
         "\n\n\nint evaluations;\n\nint surface() {\n    int top = MAX_Y - 1;\n    int estimate = clamp(int(g544b99eb()), MIN_Y, top);\n    int start = min(top, estimate + MARGIN);\n    start = MIN_Y + (start - MIN_Y) / STEP * STEP;\n    int solidY = MIN_Y - 1;\n    int airY = 0x7fffffff;\n    int phase = 0;\n    int y = start;\n    for (int guard = 0; guard < 1024; guard++) {\n        if (INTERPOLATED) {\n            int k = (y - MIN_Y) / STEP;\n            int need = !cornerKnown[k] ? k : (y - MIN_Y != k * STEP && !cornerKnown[k + 1] ? k + 1 : -1);\n            if (need >= 0) {\n                evaluations++;\n                g3936568e(need);\n                continue;\n            }\n        } else {\n            evaluations++;\n        }\n        bool s = gfd3d7335(y) > 0.0;\n        if (phase == 0) {\n            if (s) {\n                solidY = y;\n                phase = airY == 0x7fffffff ? 1 : 2;\n            } else {\n                airY = y;\n                if (y - STEP < MIN_Y) return MIN_Y - 1;\n                y -= STEP;\n                continue;\n            }\n        } else if (s) {\n            solidY = y;\n        } else {\n            airY = y;\n            phase = 2;\n        }\n        if (phase == 1) {\n            if (solidY >= top) return top;\n            y = min(top, solidY + STEP);\n        } else {\n            if (airY - solidY <= 1) return solidY;\n            y = (solidY + airY) >> 1;\n        }\n    }\n    return solidY;\n}\n\nvoid main() {\n    int id = int(gl_GlobalInvocationID.x);\n    if (id >= count) return;\n    if (mode == 0) {\n        ivec4 job = jobs[id];\n        gX = job.x;\n        gZ = job.z;\n        column();\n        gbde5f710(job.y, id * NODES);\n    } else if (mode == 4) {\n        \n        \n        ivec4 grid = jobs[pad0 + id / GRID_THREADS];\n        int c = id % GRID_THREADS;\n        if (c >= grid.z * grid.z) return;\n        gX = grid.x + (c % grid.z) * 4;\n        gZ = grid.y + (c / grid.z) * 4;\n        column();\n        g6e6c6449();\n        gridBase = -1;\n        for (int k = 0; k < CORNERS; k++) {\n            g3936568e(k);\n            gce41c2d0(grid.w + (c * CORNERS + k) * INTERPOLATIONS, k);\n        }\n    } else {\n        \n        \n        ivec4 tile = jobs[id >> 10];\n        int index = id & 1023;\n        gX = tile.x + (index & 31) * tile.z;\n        gZ = tile.y + (index >> 5) * tile.z;\n        column();\n        g6e6c6449();\n        gridBase = -1;\n        if (pad0 > 0 && INTERPOLATIONS > 0) {\n            ivec4 grid = jobs[pad0 + (id >> 10)];\n            gridBase = grid.w;\n            gridX0 = grid.x;\n            gridZ0 = grid.y;\n            gridSide = grid.z;\n        }\n        if (mode == 2) {\n            outInts[tile.w + index] = int(g544b99eb());\n        } else if (mode == 3) {\n            evaluations = 0;\n            surface();\n            outInts[tile.w + index] = evaluations;\n        } else {\n            int top = surface();\n            outInts[tile.w + index] = top;\n            if (CLIMATE) {\n                \n                outInts[tile.w + 1024 + index] = ge994664c(((max(top, SEA_LEVEL)) >> 2) << 2);\n            }\n        }\n    }\n}\n"
      );
      this.source = var32.toString();
      this.data = this.fhzooyDEYz.isEmpty() ? new int[]{0} : this.fhzooyDEYz.toIntArray();
   }

   public static CyWlWsVhwU mrHGaLcPNc(DensityFunction var0, DensityFunction var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7) {
      return new CyWlWsVhwU(var0, var1, var2, var3, var4, var5, var6, var7, null);
   }

   public static CyWlWsVhwU mlJqqfqLLU(
      DensityFunction var0, DensityFunction var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7, CyWlWsVhwU.NjSZhkZlPG var8
   ) {
      return new CyWlWsVhwU(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private int tree(Object var1) {
      try {
         Node var2 = ((ParameterList)var1).f_186847_.f_186910_;
         ArrayList var3 = new ArrayList();
         IdentityHashMap var4 = new IdentityHashMap();
         var3.add(var2);
         var4.put(var2, 0);
         int var5 = 0;
         ArrayDeque var6 = new ArrayDeque();
         var6.add(new Object[]{var2, 1});

         while (!var6.isEmpty()) {
            Object[] var7 = (Object[])var6.poll();
            var5 = Math.max(var5, (Integer)var7[1]);
            Object[] var8 = mjojkqcoao(var7[0]);
            if (var8 != null) {
               for (Object var12 : var8) {
                  var4.put(var12, var3.size());
                  var3.add(var12);
                  var6.add(new Object[]{var12, (Integer)var7[1] + 1});
               }
            }
         }

         if (var5 > 15) {
            throw new UnsupportedOperationException("GPU density: biome tree " + var5 + " deep");
         }

         int var17 = this.fhzooyDEYz.size();
         IdentityHashMap var18 = new IdentityHashMap();

         for (Object var20 : var3) {
            Object[] var21 = mjojkqcoao(var20);
            if (var21 == null) {
               Object var22 = ((Leaf)var20).f_186948_;
               Integer var13 = (Integer)var18.get(var22);
               if (var13 == null) {
                  var13 = this.biomes.size();
                  var18.put(var22, var13);
                  this.biomes.add(var22);
               }

               this.fhzooyDEYz.add(-2147483648 | var13);
               this.fhzooyDEYz.add(0);
            } else {
               this.fhzooyDEYz.add(var21.length);
               this.fhzooyDEYz.add(var17 + (Integer)var4.get(var21[0]) * 16);
            }

            for (Parameter var15 : ((Node)var20).f_186956_) {
               this.fhzooyDEYz.add(Math.toIntExact(var15.f_186813_()));
               this.fhzooyDEYz.add(Math.toIntExact(var15.f_186814_()));
            }
         }

         return var17;
      } catch (ClassCastException | ArithmeticException var16) {
         throw new UnsupportedOperationException("GPU density: biome tree unreadable (" + var16 + ")");
      }
   }

   private static Object[] mjojkqcoao(Object var0) {
      return var0 instanceof SubTree var1 ? var1.f_186965_ : null;
   }

   private static boolean mdIQTaujWe(DensityFunction var0) {
      return var0 instanceof Marker var1 && var1.m_207136_() == Type.Interpolated;
   }

   private DensityFunction msaJJNIgAT(DensityFunction var1) {
      DensityFunction var2 = var1;

      while (true) {
         while (!(var2 instanceof HolderHolder)) {
            if (var2 instanceof BlendDensity var5) {
               var2 = var5.m_207189_();
            } else if (var2 instanceof Marker var6) {
               if (this.fHxcVLECUc && var6.m_207136_() == Type.Interpolated) {
                  DensityFunction var7 = this.msaJJNIgAT(var6.m_207056_());
                  if (!this.mPBnzUajJT(var7)) {
                     return var6;
                  }

                  var2 = var7;
               } else {
                  var2 = var6.m_207056_();
               }
            } else {
               if (!(var2 instanceof CndgzUuXgj.NNyUQpJKqX var3)) {
                  return var2;
               }

               var2 = var3.wrapped();
            }
         }

         HolderHolder var4 = (HolderHolder)var2;
         var2 = (DensityFunction)var4.f_208636_().m_203334_();
      }
   }

   private List<DensityFunction> mIaWOpeldR(DensityFunction var1) {
      ArrayList var2 = new ArrayList();
      if (var1 instanceof Ap2 var3) {
         var2.add(var3.m_207185_());
         var2.add(var3.m_207190_());
      } else if (var1 instanceof MulOrAdd var4) {
         var2.add(var4.m_207305_());
      } else if (var1 instanceof Mapped var5) {
         var2.add(var5.m_207305_());
      } else if (var1 instanceof Clamp var6) {
         var2.add(var6.m_207305_());
      } else if (var1 instanceof RangeChoice var7) {
         var2.add(var7.f_208823_());
         var2.add(var7.f_208826_());
         var2.add(var7.f_208827_());
      } else if (var1 instanceof ShiftedNoise var8) {
         var2.add(var8.f_208924_());
         var2.add(var8.f_208925_());
         var2.add(var8.f_208926_());
      } else if (var1 instanceof CXwsssHZTx var9) {
         var2.add(var9.density());
      } else if (var1 instanceof Spline var10) {
         mIuVjkrIey(var10.f_211702_(), var2);
      }

      var2.replaceAll(this::msaJJNIgAT);
      return var2;
   }

   private static void mIuVjkrIey(CubicSpline<?, ?> var0, List<DensityFunction> var1) {
      if (var0 instanceof Multipoint var2) {
         var1.add((DensityFunction)((Coordinate)var2.f_184319_()).f_224122_().m_203334_());

         for (CubicSpline var4 : var2.f_184321_()) {
            mIuVjkrIey(var4, var1);
         }
      }
   }

   private void visit(DensityFunction var1) {
      if (!this.ids.containsKey(var1)) {
         this.ids.put(var1, -1);

         for (DensityFunction var3 : this.mIaWOpeldR(var1)) {
            this.visit(var3);
         }

         if (mdIQTaujWe(var1)) {
            this.visit(this.msaJJNIgAT(((Marker)var1).m_207056_()));
         }

         this.ids.put(var1, this.fOYTlAyDEK.size());
         this.fOYTlAyDEK.add(var1);
      }
   }

   private boolean mPBnzUajJT(DensityFunction var1) {
      Boolean var2 = this.fiUlOlcKzj.get(var1);
      if (var2 == null) {
         if (var1 instanceof Constant var3) {
            var2 = true;
         } else if (var1 instanceof BlendAlpha var4) {
            var2 = true;
         } else if (var1 instanceof BlendOffset var5) {
            var2 = true;
         } else if (var1 instanceof BeardifierMarker var6) {
            var2 = true;
         } else if (var1 instanceof ShiftA var7) {
            var2 = true;
         } else if (var1 instanceof ShiftB var8) {
            var2 = true;
         } else if (var1 instanceof CXwsssHZTx var9) {
            var2 = true;
         } else if (var1 instanceof Marker var10) {
            var2 = false;
         } else if (var1 instanceof Shift var11) {
            var2 = false;
         } else if (var1 instanceof YClampedGradient var12) {
            var2 = false;
         } else if (var1 instanceof BlendedNoise var13) {
            var2 = false;
         } else if (var1 instanceof Noise var14) {
            var2 = var14.f_208789_() == 0.0;
         } else if (!(var1 instanceof ShiftedNoise var15)) {
            var2 = this.mIaWOpeldR(var1).stream().allMatch(this::mPBnzUajJT);
         } else {
            var2 = var15.f_208928_() == 0.0 && this.mIaWOpeldR(var1).stream().allMatch(this::mPBnzUajJT);
         }

         this.fiUlOlcKzj.put(var1, var2);
      }

      return var2;
   }

   private static String inline(DensityFunction var0) {
      if (var0 instanceof Constant var1) {
         return mskxaNIJvb(var1.f_208607_());
      } else if (var0 instanceof BlendAlpha var2) {
         return "1.0";
      } else if (var0 instanceof BlendOffset var3) {
         return "0.0";
      } else {
         return var0 instanceof BeardifierMarker var4 ? "0.0" : null;
      }
   }

   private String mJXRXzzofQ(DensityFunction var1) {
      String var2 = inline(var1);
      return var2 != null ? var2 : (this.mPBnzUajJT(var1) ? "f" : "t") + this.ids.get(var1);
   }

   private String entry(DensityFunction var1) {
      String var2 = this.fXhwPIxGXT.get(var1);
      if (var2 != null) {
         return var2;
      }

      String var3 = "e" + this.fltLfxAutO++;
      StringBuilder var4 = new StringBuilder();
      this.mFCXXVAxuf(var1, Collections.newSetFromMap(new IdentityHashMap<>()), var4, "    ");
      this.fZvTvVUyls.append("float ").append(var3).append("(int y) {\n").append(var4).append("    return ").append(this.mJXRXzzofQ(var1)).append(";\n}\n");
      this.fXhwPIxGXT.put(var1, var3);
      return var3;
   }

   private void mFCXXVAxuf(DensityFunction var1, Set<DensityFunction> var2, StringBuilder var3, String var4) {
      if (inline(var1) == null && !this.mPBnzUajJT(var1) && !var2.contains(var1)) {
         String var5 = "t" + this.ids.get(var1);
         if (var1 instanceof RangeChoice var6) {
            DensityFunction var8 = this.msaJJNIgAT(var6.f_208823_());
            this.mFCXXVAxuf(var8, var2, var3, var4);
            String var9 = this.mJXRXzzofQ(var8);
            var3.append(var4)
               .append("float ")
               .append(var5)
               .append(";\n")
               .append(var4)
               .append("if (")
               .append(var9)
               .append(" >= ")
               .append(mskxaNIJvb(var6.f_208824_()))
               .append(" && ")
               .append(var9)
               .append(" < ")
               .append(mskxaNIJvb(var6.f_208825_()))
               .append(") {\n");
            this.mBpBKxUiFl(this.msaJJNIgAT(var6.f_208826_()), var2, var3, var4, var5 + " = ", "");
            var3.append(var4).append("} else {\n");
            this.mBpBKxUiFl(this.msaJJNIgAT(var6.f_208827_()), var2, var3, var4, var5 + " = ", "");
            var3.append(var4).append("}\n");
         } else if (var1 instanceof Ap2 var7 && var7.m_207119_() != net.minecraft.world.level.levelgen.DensityFunctions.TwoArgumentSimpleFunction.Type.ADD) {
            DensityFunction var15 = this.msaJJNIgAT(var7.m_207185_());
            DensityFunction var18 = this.msaJJNIgAT(var7.m_207190_());
            this.mFCXXVAxuf(var15, var2, var3, var4);
            String var10 = this.mJXRXzzofQ(var15);

            String var11 = switch (var7.m_207119_()) {
               case MUL -> var10 + " == 0.0";
               case MIN -> Double.isFinite(var18.m_207402_()) ? var10 + " < " + mskxaNIJvb(var18.m_207402_()) : "false";
               case MAX -> Double.isFinite(var18.m_207401_()) ? var10 + " > " + mskxaNIJvb(var18.m_207401_()) : "false";
               default -> throw new IllegalStateException();
            };
            boolean var12 = var7.m_207119_() == net.minecraft.world.level.levelgen.DensityFunctions.TwoArgumentSimpleFunction.Type.MUL;
            var3.append(var4)
               .append("float ")
               .append(var5)
               .append(" = ")
               .append(var12 ? "0.0" : var10)
               .append(";\n")
               .append(var4)
               .append("if (!(")
               .append(var11)
               .append(")) {\n");
            this.mBpBKxUiFl(
               var18,
               var2,
               var3,
               var4,
               var5
                  + " = "
                  + (
                     var12
                        ? var10 + " * "
                        : (var7.m_207119_() == net.minecraft.world.level.levelgen.DensityFunctions.TwoArgumentSimpleFunction.Type.MIN ? "min(" : "max(")
                           + var10
                           + ", "
                  ),
               var12 ? "" : ")"
            );
            var3.append(var4).append("}\n");
         } else {
            for (DensityFunction var16 : this.mIaWOpeldR(var1)) {
               this.mFCXXVAxuf(var16, var2, var3, var4);
            }

            StringBuilder var14 = new StringBuilder();
            String var17 = this.mTDEOIdcFG(var1, var14, new IdentityHashMap<>());
            var3.append(var14.toString().replaceAll("(?m)^    ", var4));
            var3.append(var4).append("float ").append(var5).append(" = ").append(var17).append(";\n");
         }

         var2.add(var1);
      }
   }

   private void mBpBKxUiFl(DensityFunction var1, Set<DensityFunction> var2, StringBuilder var3, String var4, String var5, String var6) {
      Set var7 = Collections.newSetFromMap(new IdentityHashMap());
      var7.addAll(var2);
      this.mFCXXVAxuf(var1, var7, var3, var4 + "    ");
      var3.append(var4).append("    ").append(var5).append(this.mJXRXzzofQ(var1)).append(var6).append(";\n");
   }

   private String mbKQdmivOH(List<DensityFunction> var1) {
      StringBuilder var2 = new StringBuilder();
      IdentityHashMap var3 = new IdentityHashMap();

      for (DensityFunction var5 : var1) {
         if (!this.mPBnzUajJT(var5) && inline(var5) == null) {
            StringBuilder var6 = new StringBuilder();
            String var7 = this.mTDEOIdcFG(var5, var6, var3);
            var2.append(var6).append("    float t").append(this.ids.get(var5)).append(" = ").append(var7).append(";\n");
         }
      }

      return var2.toString();
   }

   private String mxYLOrKdgs(String var1) {
      return var1 + this.fltLfxAutO++;
   }

   private String mTDEOIdcFG(DensityFunction var1, StringBuilder var2, Map<CubicSpline<?, ?>, String> var3) {
      String var4 = this.mPBnzUajJT(var1) ? "0" : "y";
      if (var1 instanceof Ap2 var5) {
         String var28 = this.mJXRXzzofQ(this.msaJJNIgAT(var5.m_207185_()));
         String var30 = this.mJXRXzzofQ(this.msaJJNIgAT(var5.m_207190_()));

         return switch (var5.m_207119_()) {
            case MUL -> "(" + var28 + " == 0.0 ? 0.0 : " + var28 + " * " + var30 + ")";
            case MIN -> "min(" + var28 + ", " + var30 + ")";
            case MAX -> "max(" + var28 + ", " + var30 + ")";
            case ADD -> var28 + " + " + var30;
            default -> throw new IncompatibleClassChangeError();
         };
      } else if (var1 instanceof MulOrAdd var6) {
         return this.mJXRXzzofQ(this.msaJJNIgAT(var6.m_207305_()))
            + (var6.f_208746_() == net.minecraft.world.level.levelgen.DensityFunctions.MulOrAdd.Type.MUL ? " * " : " + ")
            + mskxaNIJvb(var6.f_208750_());
      } else if (var1 instanceof Mapped var7) {
         String var27 = this.mJXRXzzofQ(this.msaJJNIgAT(var7.m_207305_()));

         return switch (var7.f_208654_()) {
            case ABS -> "abs(" + var27 + ")";
            case SQUARE -> var27 + " * " + var27;
            case CUBE -> var27 + " * " + var27 + " * " + var27;
            case HALF_NEGATIVE -> "(" + var27 + " > 0.0 ? " + var27 + " : " + var27 + " * 0.5)";
            case QUARTER_NEGATIVE -> "(" + var27 + " > 0.0 ? " + var27 + " : " + var27 + " * 0.25)";
            case SQUEEZE -> "g8dcf6919(" + var27 + ")";
            default -> throw new IncompatibleClassChangeError();
         };
      } else if (var1 instanceof Clamp var8) {
         String var26 = this.mJXRXzzofQ(this.msaJJNIgAT(var8.m_207305_()));
         return "("
            + var26
            + " < "
            + mskxaNIJvb(var8.m_207402_())
            + " ? "
            + mskxaNIJvb(var8.m_207402_())
            + " : min("
            + var26
            + ", "
            + mskxaNIJvb(var8.m_207401_())
            + "))";
      } else if (var1 instanceof RangeChoice var9) {
         String var25 = this.mJXRXzzofQ(this.msaJJNIgAT(var9.f_208823_()));
         return "(("
            + var25
            + " >= "
            + mskxaNIJvb(var9.f_208824_())
            + " && "
            + var25
            + " < "
            + mskxaNIJvb(var9.f_208825_())
            + ") ? "
            + this.mJXRXzzofQ(this.msaJJNIgAT(var9.f_208826_()))
            + " : "
            + this.mJXRXzzofQ(this.msaJJNIgAT(var9.f_208827_()))
            + ")";
      } else if (var1 instanceof YClampedGradient var10) {
         return "g59a5d92b(float(y), "
            + mskxaNIJvb(var10.f_208481_())
            + ", "
            + mskxaNIJvb(var10.f_208482_())
            + ", "
            + mskxaNIJvb(var10.f_208483_())
            + ", "
            + mskxaNIJvb(var10.f_208484_())
            + ")";
      } else if (var1 instanceof Noise var11) {
         return this.fnZOXcSrmr
            .computeIfAbsent(
               var1,
               var3x -> this.normal(var11.f_208787_().f_223998_(), var11.f_208788_(), var11.f_208789_(), var11.f_208788_(), "gX", var4, "gZ", 1.0, "vec3(0.0)")
            );
      } else if (var1 instanceof ShiftedNoise var12) {
         return this.fnZOXcSrmr
            .computeIfAbsent(
               var1,
               var3x -> this.normal(
                  var12.f_208930_().f_223998_(),
                  var12.f_208927_(),
                  var12.f_208928_(),
                  var12.f_208927_(),
                  "gX",
                  var4,
                  "gZ",
                  1.0,
                  "vec3("
                     + this.mJXRXzzofQ(this.msaJJNIgAT(var12.f_208924_()))
                     + ", "
                     + this.mJXRXzzofQ(this.msaJJNIgAT(var12.f_208925_()))
                     + ", "
                     + this.mJXRXzzofQ(this.msaJJNIgAT(var12.f_208926_()))
                     + ")"
               )
            );
      } else if (var1 instanceof ShiftA var13) {
         return this.fnZOXcSrmr.computeIfAbsent(var1, var2x -> this.normal(var13.m_214040_().f_223998_(), 0.25, 0.0, 0.25, "gX", "0", "gZ", 4.0, "vec3(0.0)"));
      } else if (var1 instanceof ShiftB var14) {
         return this.fnZOXcSrmr.computeIfAbsent(var1, var2x -> this.normal(var14.m_214040_().f_223998_(), 0.25, 0.25, 0.0, "gZ", "gX", "0", 4.0, "vec3(0.0)"));
      } else if (var1 instanceof Shift var15) {
         return this.fnZOXcSrmr.computeIfAbsent(var1, var2x -> this.normal(var15.m_214040_().f_223998_(), 0.25, 0.25, 0.25, "gX", "y", "gZ", 4.0, "vec3(0.0)"));
      } else if (var1 instanceof BlendedNoise var16) {
         return this.mhvyIEVWob(var16);
      } else if (var1 instanceof Marker var17 && mdIQTaujWe(var17)) {
         int var24 = this.ids.get(var1);
         if (!this.fHsRmmItBQ.containsKey(var24)) {
            DensityFunction var29 = this.msaJJNIgAT(var17.m_207056_());
            if (this.mXIsxlXFvs(var29, Collections.newSetFromMap(new IdentityHashMap<>()))) {
               throw new UnsupportedOperationException("GPU density: interpolation nested in interpolation");
            }

            this.fHsRmmItBQ.put(var24, this.entry(var29));
            this.finOfGvuJG.add(var29);
            this.fZvTvVUyls
               .append("float i")
               .append(var24)
               .append("(int y) {\n    int k = (y - MIN_Y) / STEP;\n    float t = float(y - MIN_Y - k * STEP) / float(STEP);\n")
               .append("    return g1283f7d0(t, c")
               .append(var24)
               .append("[k], c")
               .append(var24)
               .append("[min(k + 1, CORNERS - 1)]);\n}\n");
         }

         return "i" + var24 + "(y)";
      } else if (var1 instanceof Spline var18) {
         return this.mfOygppoFf(var18.f_211702_(), var2, var3);
      } else if (var1 instanceof CXwsssHZTx var19) {
         String var20 = this.entry(this.msaJJNIgAT(var19.density()));
         String var21 = this.mxYLOrKdgs("top");
         int var22 = var19.cellHeight();
         int var23 = var19.lowerBound();
         var2.append("    float ")
            .append(var21)
            .append(" = ")
            .append(Math.min(var19.none(), 100000000))
            .append(".0;\n")
            .append("    for (int by = ")
            .append(var19.top())
            .append("; by >= ")
            .append(var23)
            .append("; by -= ")
            .append(var22)
            .append(") {\n")
            .append("        if (")
            .append(var20)
            .append("(by) > ")
            .append(var19.threshold())
            .append(") { ")
            .append(var21)
            .append(" = float(by); break; }\n")
            .append("    }\n");
         return var21;
      } else {
         throw new UnsupportedOperationException("GPU density: " + var1.getClass().getName());
      }
   }

   private boolean mXIsxlXFvs(DensityFunction var1, Set<DensityFunction> var2) {
      if (!var2.add(var1)) {
         return false;
      }

      if (mdIQTaujWe(var1)) {
         return true;
      }

      for (DensityFunction var4 : this.mIaWOpeldR(var1)) {
         if (this.mXIsxlXFvs(var4, var2)) {
            return true;
         }
      }

      return false;
   }

   private int noise(ImprovedNoise var1) {
      Integer var2 = this.fmqWjAvmig.get(var1);
      if (var2 != null) {
         return var2;
      }

      int var3 = this.fhzooyDEYz.size();
      byte[] var4 = var1.f_75324_;

      for (byte var5 = 0; var5 < 256; var5 += 4) {
         this.fhzooyDEYz.add(var4[var5] & 255 | (var4[var5 + 1] & 255) << 8 | (var4[var5 + 2] & 255) << 16 | (var4[var5 + 3] & 255) << 24);
      }

      for (double var8 : new double[]{var1.f_75321_, var1.f_75322_, var1.f_75323_}) {
         double var10 = Math.floor(var8);
         this.fhzooyDEYz.add((int)var10);
         this.fhzooyDEYz.add((int)((long)Math.floor((var8 - var10) * 4.2949673E9F)));
      }

      this.fmqWjAvmig.put(var1, var3);
      return var3;
   }

   private void mnsSupTmsu(double var1) {
      if (var1 >= 0.0 && !(var1 >= 2.1474836E9F)) {
         double var3 = Math.floor(var1);
         double var5 = (var1 - var3) * 4.2949673E9F;
         double var7 = Math.floor(var5);
         this.fhzooyDEYz.add((int)((long)var3));
         this.fhzooyDEYz.add((int)((long)var7));
         this.fhzooyDEYz.add((int)((long)Math.floor((var5 - var7) * 4.2949673E9F)));
      } else {
         throw new UnsupportedOperationException("GPU density: noise scale " + var1);
      }
   }

   private String normal(NormalNoise var1, double var2, double var4, double var6, String var8, String var9, String var10, double var11, String var13) {
      if (var1 == null) {
         return "0.0";
      }

      PerlinNoise[] var14 = new PerlinNoise[]{var1.f_75374_, var1.f_75375_};

      for (PerlinNoise var18 : var14) {
         for (ImprovedNoise var22 : var18.f_75390_) {
            if (var22 != null) {
               this.noise(var22);
            }
         }
      }

      int var29 = this.fhzooyDEYz.size();
      int var30 = 0;

      for (int var31 = 0; var31 < 2; var31++) {
         PerlinNoise var32 = var14[var31];
         double var33 = var31 == 0 ? 1.0 : 1.0181268882175227;
         double var34 = var32.f_75393_;
         double var23 = var32.f_75392_;

         for (int var25 = 0; var25 < var32.f_75390_.length; var25++) {
            ImprovedNoise var26 = var32.f_75390_[var25];
            if (var26 != null) {
               double var27 = var33 * var34;
               this.fhzooyDEYz.add(this.fmqWjAvmig.get(var26));
               this.mnsSupTmsu(var2 * var27);
               this.mnsSupTmsu(var4 * var27);
               this.mnsSupTmsu(var6 * var27);
               this.fhzooyDEYz.add(Float.floatToRawIntBits((float)var27));
               this.fhzooyDEYz.add(Float.floatToRawIntBits((float)(var32.f_75391_.getDouble(var25) * var23 * var1.f_75373_ * var11)));
               var30++;
            }

            var34 *= 2.0;
            var23 /= 2.0;
         }
      }

      return "normalNoise(" + var29 + "u, " + var30 + "u, " + var8 + ", " + var9 + ", " + var10 + ", " + var13 + ")";
   }

   private String mhvyIEVWob(BlendedNoise var1) {
      String var2 = this.fgRFBnawHL.get(var1);
      if (var2 != null) {
         return var2;
      }

      int[] var3 = new int[40];

      for (int var4 = 0; var4 < 8; var4++) {
         ImprovedNoise var5 = var1.f_164290_.m_75424_(var4);
         var3[var4] = var5 == null ? -1 : this.noise(var5);
      }

      for (int var13 = 0; var13 < 16; var13++) {
         ImprovedNoise var15 = var1.f_164288_.m_75424_(var13);
         ImprovedNoise var6 = var1.f_164289_.m_75424_(var13);
         var3[8 + 2 * var13] = var15 == null ? -1 : this.noise(var15);
         var3[9 + 2 * var13] = var6 == null ? -1 : this.noise(var6);
      }

      double var14 = var1.f_230457_ * var1.f_230460_;
      double var16 = var14 / var1.f_230459_;
      int var8 = this.fhzooyDEYz.size();
      double var9 = 1.0;

      for (int var11 = 0; var11 < 8; var11++) {
         this.fhzooyDEYz.add(var3[var11]);
         this.mnsSupTmsu(var1.f_230456_ / var1.f_230458_ * var9);
         this.mnsSupTmsu(var1.f_230457_ / var1.f_230459_ * var9);
         this.fhzooyDEYz.add(Float.floatToRawIntBits((float)(var16 * var9)));
         this.fhzooyDEYz.add(Float.floatToRawIntBits((float)(var1.f_230457_ / var1.f_230459_ * var9)));
         this.fhzooyDEYz.add(Float.floatToRawIntBits((float)(1.0 / var9)));
         var9 /= 2.0;
      }

      int var18 = this.fhzooyDEYz.size();
      var9 = 1.0;

      for (int var12 = 0; var12 < 16; var12++) {
         this.fhzooyDEYz.add(var3[8 + 2 * var12]);
         this.fhzooyDEYz.add(var3[9 + 2 * var12]);
         this.mnsSupTmsu(var1.f_230456_ * var9);
         this.mnsSupTmsu(var1.f_230457_ * var9);
         this.fhzooyDEYz.add(Float.floatToRawIntBits((float)(var14 * var9)));
         this.fhzooyDEYz.add(Float.floatToRawIntBits((float)(var1.f_230457_ * var9)));
         this.fhzooyDEYz.add(Float.floatToRawIntBits((float)(1.0 / var9)));
         var9 /= 2.0;
      }

      String var19 = "blended(" + var8 + "u, " + var18 + "u, y, " + mskxaNIJvb(var1.f_230460_) + ")";
      this.fgRFBnawHL.put(var1, var19);
      return var19;
   }

   private String mfOygppoFf(CubicSpline<?, ?> var1, StringBuilder var2, Map<CubicSpline<?, ?>, String> var3) {
      if (var1 instanceof net.minecraft.util.CubicSpline.Constant var15) {
         return mskxaNIJvb(var15.f_184308_());
      } else {
         String var4 = (String)var3.get(var1);
         if (var4 != null) {
            return var4;
         }

         Multipoint var5 = (Multipoint)var1;
         ArrayList var6 = new ArrayList();

         for (CubicSpline var8 : var5.f_184321_()) {
            var6.add(this.mfOygppoFf(var8, var2, var3));
         }

         String var16 = this.mJXRXzzofQ(this.msaJJNIgAT((DensityFunction)((Coordinate)var5.f_184319_()).f_224122_().m_203334_()));
         float[] var17 = var5.f_184320_();
         float[] var9 = var5.f_184322_();
         int var10 = var17.length - 1;
         String var11 = this.mxYLOrKdgs("s");
         var2.append("    float ").append(var11).append(";\n    {\n        float x = ").append(var16).append(";\n");
         var2.append("        if (x < ")
            .append(mskxaNIJvb(var17[0]))
            .append(") ")
            .append(var11)
            .append(" = ")
            .append(mSbdEwPBin(var17[0], J17.first(var6), var9[0]))
            .append(";\n");

         for (int var12 = 0; var12 < var10; var12++) {
            float var13 = var17[var12];
            float var14 = var17[var12 + 1];
            var2.append("        else if (x < ")
               .append(mskxaNIJvb(var14))
               .append(") ")
               .append(var11)
               .append(" = gdd96be0d(x, ")
               .append(mskxaNIJvb(var13))
               .append(", ")
               .append(mskxaNIJvb(var14 - var13))
               .append(", ")
               .append(mskxaNIJvb(var9[var12]))
               .append(", ")
               .append(mskxaNIJvb(var9[var12 + 1]))
               .append(", ")
               .append((String)var6.get(var12))
               .append(", ")
               .append((String)var6.get(var12 + 1))
               .append(");\n");
         }

         var2.append("        else ").append(var11).append(" = ").append(mSbdEwPBin(var17[var10], (String)var6.get(var10), var9[var10])).append(";\n    }\n");
         var3.put(var1, var11);
         return var11;
      }
   }

   private static String mSbdEwPBin(float var0, String var1, float var2) {
      return var2 == 0.0F ? var1 : "(" + var1 + " + " + mskxaNIJvb(var2) + " * (x - " + mskxaNIJvb(var0) + "))";
   }

   static String mskxaNIJvb(double var0) {
      float var2 = (float)var0;
      if (Float.isNaN(var2)) {
         return "uintBitsToFloat(0x7fc00000u)";
      } else if (Float.isInfinite(var2)) {
         return var2 > 0.0F ? "uintBitsToFloat(0x7f800000u)" : "uintBitsToFloat(0xff800000u)";
      } else {
         return var2 == (int)var2 && Math.abs(var2) < 1.0E7F
            ? (int)var2 + ".0"
            : "uintBitsToFloat(0x" + Integer.toHexString(Float.floatToRawIntBits(var2)) + "u)";
      }
   }

   public record NjSZhkZlPG(
      DensityFunction temperature,
      DensityFunction humidity,
      DensityFunction continentalness,
      DensityFunction erosion,
      DensityFunction depth,
      DensityFunction weirdness,
      Object parameterList,
      int seaLevel
   ) {
   }
}
