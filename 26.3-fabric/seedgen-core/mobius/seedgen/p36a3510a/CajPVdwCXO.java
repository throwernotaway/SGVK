package mobius.seedgen.p36a3510a;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.lang.reflect.Field;
import java.lang.runtime.SwitchBootstraps;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import mobius.seedgen.p53590c83.CXKzuUrItu;
import mobius.seedgen.paf941fad.CizXnjqYkI;
import mobius.seedgen.paf941fad.CsFjBlYQJR;
import mobius.seedgen.paf941fad.CzTYFtkXNe;
import net.minecraft.util.CubicSpline;
import net.minecraft.util.CubicSpline.Constant;
import net.minecraft.util.CubicSpline.Multipoint;
import net.minecraft.world.level.biome.Climate.Parameter;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.synth.GradientNoise;
import net.minecraft.world.level.levelgen.synth.Noise;
import net.minecraft.world.level.levelgen.synth.NoiseStack;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;
import net.minecraft.world.level.levelgen.synth.SmearedPerlinNoise;

public final class CajPVdwCXO {
   private static final int NONE = -1;
   public final String source;
   public final int[] data;
   public final List<Object> biomes = new ArrayList<>();
   public final List<CsFjBlYQJR> probes;
   public final List<CsFjBlYQJR> interpolatedInner = new ArrayList<>();
   public final int nodeCount;
   public final List<CizXnjqYkI.NZjOPLBOXx> hostInputs = new ArrayList<>();
   private final Map<Object, Integer> fHCSYwAlIs = new IdentityHashMap<>();
   public static final int HOST_COLUMNS = 1313;
   public static final int GRID_THREADS = 289;
   private final IntArrayList fyjfpLhaum = new IntArrayList();
   private final Map<CsFjBlYQJR, Boolean> fyPPfwCPBs = new IdentityHashMap<>();
   private final Map<CsFjBlYQJR, Integer> fpkJZNOSXq = new IdentityHashMap<>();
   private final List<CsFjBlYQJR> fvuQXdeTDs = new ArrayList<>();
   private final Map<GradientNoise, Integer> ffncUCdrSJ = new IdentityHashMap<>();
   private final Map<CsFjBlYQJR, String> fovazsNEVd = new IdentityHashMap<>();
   private final Map<CsFjBlYQJR, String> fIhyRulZzr = new IdentityHashMap<>();
   private final StringBuilder fhtDqrMRkS = new StringBuilder();
   private final Map<Integer, String> fNaOqxRZEW = new LinkedHashMap<>();
   private final Map<Integer, Integer> fFIGASRKgj = new HashMap<>();
   private final boolean fojieghbiP;
   private final int fHJjGjbgBs;
   private final int fjRGEdeUkm;
   private int fWtqYCdIsS;
   private static final String fzhPhjuFJU = "#version 450\nlayout(local_size_x = 64) in;\n\nlayout(std430, binding = 0) readonly buffer Data { uint D[]; };\nlayout(std430, binding = 1) readonly buffer Jobs { ivec4 jobs[]; };\nlayout(std430, binding = 2) writeonly buffer OutInts { int outInts[]; };\n\nlayout(std430, binding = 3) buffer OutFloats { float outFloats[]; };\n\nlayout(push_constant) uniform Push {\n    int mode;\n    int count;\n    int pad0;\n    int pad1;\n};\n\nint gX;\nint gZ;\n\nconst int GRID_THREADS = 289;\nint climateTarget[7];\n\n\nvoid g532bfebd(int n, uint k, out int ip, out uint fp) {\n    uint a = uint(abs(n));\n    uint h2, l2, h1, l1;\n    umulExtended(a, D[k + 2u], h2, l2);\n    umulExtended(a, D[k + 1u], h1, l1);\n    uint carry;\n    uint f = uaddCarry(l1, h2, carry);\n    uint i = a * D[k] + h1 + carry;\n    if (n < 0) {\n        f = ~f + 1u;\n        i = ~i + (f == 0u ? 1u : 0u);\n    }\n    ip = int(i);\n    fp = f;\n}\n\nvoid gf820418e(inout int ip, inout uint fp, float s) {\n    float fl = floor(s);\n    uint sf = uint(min((s - fl) * 4294967296.0, 4294967040.0));\n    uint carry;\n    fp = uaddCarry(fp, sf, carry);\n    ip += int(fl) + int(carry);\n}\n\n\nint g4cf0892f(int ip) {\n    return ((ip + 16777216) & 33554431) - 16777216;\n}\n\nvoid axis(int n, uint k, float shift, out int ip, out uint fp) {\n    g532bfebd(n, k, ip, fp);\n    if (shift != 0.0) {\n        gf820418e(ip, fp, shift);\n    }\n    ip = g4cf0892f(ip);\n}\n\n\nint g6d0e2c28(int ip, uint fp, uint offset) {\n    uint carry;\n    uaddCarry(fp, D[offset + 1u], carry);\n    return ip + int(D[offset]) + int(carry);\n}\n\nfloat gdd5e229c(uint fp, uint offset) {\n    uint carry;\n    return float(uaddCarry(fp, D[offset + 1u], carry)) * 2.3283064365386963e-10;\n}\n\nint P(uint table, int i) {\n    uint j = uint(i) & 255u;\n    return int((D[table + (j >> 2u)] >> ((j & 3u) << 3u)) & 255u);\n}\n\n\nfloat g8a7a1a4b(int hash, float x, float y, float z) {\n    int h = hash & 15;\n    float u = h < 8 ? x : y;\n    float v = h < 4 ? y : (h == 12 || h == 14 ? x : z);\n    return ((h & 1) == 0 ? u : -u) + ((h & 2) == 0 ? v : -v);\n}\n\nfloat gd0f2e374(float t) {\n    return t * t * t * (t * (t * 6.0 - 15.0) + 10.0);\n}\n\nfloat g99c33c8e(float a, float p0, float p1) {\n    return p0 + a * (p1 - p0);\n}\n\n\n\nfloat g21892039(uint table, ivec3 c, vec3 r, float yScale, float yFudge, float fudgeRatio) {\n    float yr = r.y;\n    if (yScale != 0.0) {\n        float ratio = yFudge >= 0.0 && yFudge < r.y ? fudgeRatio : r.y / yScale;\n        yr = r.y - floor(ratio + 1.0e-7) * yScale;\n    }\n    int x0 = P(table, c.x);\n    int x1 = P(table, c.x + 1);\n    int xy00 = P(table, x0 + c.y);\n    int xy01 = P(table, x0 + c.y + 1);\n    int xy10 = P(table, x1 + c.y);\n    int xy11 = P(table, x1 + c.y + 1);\n    float d000 = g8a7a1a4b(P(table, xy00 + c.z), r.x, yr, r.z);\n    float d100 = g8a7a1a4b(P(table, xy10 + c.z), r.x - 1.0, yr, r.z);\n    float d010 = g8a7a1a4b(P(table, xy01 + c.z), r.x, yr - 1.0, r.z);\n    float d110 = g8a7a1a4b(P(table, xy11 + c.z), r.x - 1.0, yr - 1.0, r.z);\n    float d001 = g8a7a1a4b(P(table, xy00 + c.z + 1), r.x, yr, r.z - 1.0);\n    float d101 = g8a7a1a4b(P(table, xy10 + c.z + 1), r.x - 1.0, yr, r.z - 1.0);\n    float d011 = g8a7a1a4b(P(table, xy01 + c.z + 1), r.x, yr - 1.0, r.z - 1.0);\n    float d111 = g8a7a1a4b(P(table, xy11 + c.z + 1), r.x - 1.0, yr - 1.0, r.z - 1.0);\n    float ax = gd0f2e374(r.x);\n    float ay = gd0f2e374(r.y);\n    float az = gd0f2e374(r.z);\n    float z0 = g99c33c8e(ay, g99c33c8e(ax, d000, d100), g99c33c8e(ax, d010, d110));\n    float z1 = g99c33c8e(ay, g99c33c8e(ax, d001, d101), g99c33c8e(ax, d011, d111));\n    return g99c33c8e(az, z0, z1);\n}\n\nfloat gffcb651e(uint index, uint count, int sx, int sy, int sz, vec3 shift) {\n    float value = 0.0;\n    for (uint o = 0u; o < count; o++) {\n        uint r = index + o * 14u;\n        uint table = D[r];\n        float f = uintBitsToFloat(D[r + 10u]);\n        int ix, iy, iz;\n        uint fx, fy, fz;\n        axis(sx, r + 1u, shift.x * f, ix, fx);\n        axis(sy, r + 4u, shift.y * f, iy, fy);\n        axis(sz, r + 7u, shift.z * f, iz, fz);\n        ivec3 c = ivec3(g6d0e2c28(ix, fx, table + 64u), g6d0e2c28(iy, fy, table + 66u), g6d0e2c28(iz, fz, table + 68u));\n        vec3 into = vec3(gdd5e229c(fx, table + 64u), gdd5e229c(fy, table + 66u), gdd5e229c(fz, table + 68u));\n        \n        float smear = uintBitsToFloat(D[r + 12u]);\n        float ratio = float(sy) * uintBitsToFloat(D[r + 13u]);\n        float original = 0.0;\n        if (smear != 0.0) {\n            original = ratio * smear + shift.y * f;\n            ratio += shift.y * f / smear;\n        }\n        value += uintBitsToFloat(D[r + 11u]) * g21892039(table, c, into, smear, original, ratio);\n    }\n    return value;\n}\n\nfloat g60d0ffab(float a, float b) {\n    if (a >= 0.0) return pow(a, b);\n    if (b != floor(b)) return uintBitsToFloat(0x7fc00000u);\n    float r = pow(-a, b);\n    return mod(b, 2.0) == 1.0 ? -r : r;\n}\n\n\nfloat gaf1c3733(float v, int type) {\n    return type == 0 ? floor(v) : (type == 1 ? floor(v + 0.5) : (type == 2 ? ceil(v) : (v > 0.0 ? floor(v) : ceil(v))));\n}\n\nfloat g974c4f32(int relative, int range, float fromValue, float factor) {\n    int tile = int(floor(float(relative) / float(range)));\n    int local = relative - tile * range;\n    return fromValue + float((tile & 1) == 0 ? local : range - local) * factor;\n}\n\nfloat gffe76011(float x) {\n    float c = x < -1.0 ? -1.0 : min(x, 1.0);\n    return c / 2.0 - c * c * c / 24.0;\n}\n\nfloat g63fea49a(float t, float a, float b) {\n    return t < 0.0 ? a : (t > 1.0 ? b : g99c33c8e(t, a, b));\n}\n\nfloat gb6fd9ae5(float v, float fromMin, float fromMax, float toMin, float toMax) {\n    return g63fea49a((v - fromMin) / (fromMax - fromMin), toMin, toMax);\n}\n\nfloat gf97324dd(float x, float x1, float dx, float d1, float d2, float y1, float y2) {\n    float t = (x - x1) / dx;\n    float a = d1 * dx - (y2 - y1);\n    float b = -d2 * dx + (y2 - y1);\n    return g99c33c8e(t, y1, y2) + t * (1.0 - t) * g99c33c8e(t, a, b);\n}\n\n";
   private static final String BIOMES = "uvec2 g17932123(uvec2 a, uvec2 b) {\n    uint carry;\n    uint lo = uaddCarry(a.y, b.y, carry);\n    return uvec2(a.x + b.x + carry, lo);\n}\n\nbool g3341343b(uvec2 a, uvec2 b) {\n    return a.x < b.x || (a.x == b.x && a.y < b.y);\n}\n\n\nuvec2 g37c2e5ef(uint node) {\n    uvec2 sum = uvec2(0u);\n    for (uint i = 0u; i < 7u; i++) {\n        int lo = int(D[node + 2u + i * 2u]);\n        int hi = int(D[node + 3u + i * 2u]);\n        int t = climateTarget[i];\n        int d = t > hi ? t - hi : max(lo - t, 0);\n        uint sqHi, sqLo;\n        umulExtended(uint(d), uint(d), sqHi, sqLo);\n        sum = g17932123(sum, uvec2(sqHi, sqLo));\n    }\n    return sum;\n}\n\n\nint g918a8dd8(int y) {\n    gf20c2835(y);\n    if ((D[TREE] & 0x80000000u) != 0u) return int(D[TREE] & 0x7FFFFFFFu);\n    uint nodes[16];\n    uint next[16];\n    int sp = 1;\n    nodes[0] = TREE;\n    next[0] = 0u;\n    uvec2 best = uvec2(0xFFFFFFFFu);\n    uint bestLeaf = TREE;\n    while (sp > 0) {\n        uint node = nodes[sp - 1];\n        uint i = next[sp - 1];\n        if (i >= D[node]) {\n            sp--;\n            continue;\n        }\n        next[sp - 1] = i + 1u;\n        uint child = D[node + 1u] + i * 16u;\n        uvec2 distance = g37c2e5ef(child);\n        if (g3341343b(distance, best)) {\n            if ((D[child] & 0x80000000u) != 0u) {\n                best = distance;\n                bestLeaf = child;\n            } else {\n                nodes[sp] = child;\n                next[sp] = 0u;\n                sp++;\n            }\n        }\n    }\n    return int(D[bestLeaf] & 0x7FFFFFFFu);\n}\n\n";
   private static final String fabcBVgwlk = "\n\n\nint evaluations;\n\nint surface() {\n    int top = MAX_Y - 1;\n    int estimate = clamp(int(g37478cbb()), MIN_Y, top);\n    int start = min(top, estimate + MARGIN);\n    start = MIN_Y + (start - MIN_Y) / STEP * STEP;\n    int solidY = MIN_Y - 1;\n    int airY = 0x7fffffff;\n    int phase = 0;\n    int y = start;\n    for (int guard = 0; guard < 1024; guard++) {\n        if (INTERPOLATED) {\n            int k = (y - MIN_Y) / STEP;\n            int need = !cornerKnown[k] ? k : (y - MIN_Y != k * STEP && !cornerKnown[k + 1] ? k + 1 : -1);\n            if (need >= 0) {\n                evaluations++;\n                gb08c8ad3(need);\n                continue;\n            }\n        } else {\n            evaluations++;\n        }\n        bool s = g2ee9f0d6(y) > 0.0;\n        if (phase == 0) {\n            if (s) {\n                solidY = y;\n                phase = airY == 0x7fffffff ? 1 : 2;\n            } else {\n                airY = y;\n                if (y - STEP < MIN_Y) return MIN_Y - 1;\n                y -= STEP;\n                continue;\n            }\n        } else if (s) {\n            solidY = y;\n        } else {\n            airY = y;\n            phase = 2;\n        }\n        if (phase == 1) {\n            if (solidY >= top) return top;\n            y = min(top, solidY + STEP);\n        } else {\n            if (airY - solidY <= 1) return solidY;\n            y = (solidY + airY) >> 1;\n        }\n    }\n    return solidY;\n}\n\nvoid main() {\n    int id = int(gl_GlobalInvocationID.x);\n    if (id >= count) return;\n    if (mode == 0) {\n        ivec4 job = jobs[id];\n        gX = job.x;\n        gZ = job.z;\n        hostBase = id * HOST;\n        column();\n        g1bc6e388(job.y, id * NODES);\n    } else if (mode == 4) {\n        \n        \n        ivec4 grid = jobs[pad0 + id / GRID_THREADS];\n        int c = id % GRID_THREADS;\n        if (c >= grid.z * grid.z) return;\n        gX = grid.x + (c % grid.z) * 4;\n        gZ = grid.y + (c / grid.z) * 4;\n        hostBase = (id / GRID_THREADS) * HOST_TILE + (1024 + c) * HOST;\n        column();\n        g74d4601a();\n        gridBase = -1;\n        for (int k = 0; k < CORNERS; k++) {\n            gb08c8ad3(k);\n            ga2af8a1d(grid.w + (c * CORNERS + k) * INTERPOLATIONS, k);\n        }\n    } else {\n        \n        \n        ivec4 tile = jobs[id >> 10];\n        int index = id & 1023;\n        gX = tile.x + (index & 31) * tile.z;\n        gZ = tile.y + (index >> 5) * tile.z;\n        hostBase = (id >> 10) * HOST_TILE + index * HOST;\n        column();\n        g74d4601a();\n        gridBase = -1;\n        if (pad0 > 0 && INTERPOLATIONS > 0) {\n            ivec4 grid = jobs[pad0 + (id >> 10)];\n            gridBase = grid.w;\n            gridX0 = grid.x;\n            gridZ0 = grid.y;\n            gridSide = grid.z;\n        }\n        if (mode == 2) {\n            outInts[tile.w + index] = int(g37478cbb());\n        } else if (mode == 3) {\n            evaluations = 0;\n            surface();\n            outInts[tile.w + index] = evaluations;\n        } else {\n            int top = surface();\n            outInts[tile.w + index] = top;\n            if (CLIMATE) {\n                \n                outInts[tile.w + 1024 + index] = g918a8dd8(((max(top, SEA_LEVEL)) >> 2) << 2);\n            }\n        }\n    }\n}\n";

   public int hostInputCount() {
      return this.hostInputs.size();
   }

   public float[] hostInputs(int var1, int var2, int var3, int var4) {
      int var5 = this.hostInputs.size();
      float[] var6 = new float[1313 * var5];

      for (int var7 = 0; var7 < 1024; var7++) {
         this.mmuwyjsHEe(var6, var7 * var5, var1 + (var7 & 31) * var3, var2 + (var7 >> 5) * var3);
      }

      for (int var8 = 0; var8 < var4 * var4; var8++) {
         this.mmuwyjsHEe(var6, (1024 + var8) * var5, var1 + var8 % var4 * 4, var2 + var8 / var4 * 4);
      }

      return var6;
   }

   private void mmuwyjsHEe(float[] var1, int var2, int var3, int var4) {
      CsFjBlYQJR.NPPPOhyLJH var5 = new CsFjBlYQJR.NPPPOhyLJH(var3, 0, var4);

      for (int var6 = 0; var6 < this.hostInputs.size(); var6++) {
         var1[var2 + var6] = (float)this.hostInputs.get(var6).compute(var5);
      }
   }

   public int gridFloatsPerColumn() {
      return this.fHJjGjbgBs * this.fNaOqxRZEW.size();
   }

   public boolean interpolates() {
      return !this.fNaOqxRZEW.isEmpty();
   }

   private CajPVdwCXO(CsFjBlYQJR var1, CsFjBlYQJR var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8, CajPVdwCXO.NyaiSIqlKn var9) {
      if (var1 != null && var2 != null) {
         this.fojieghbiP = var8;
         int var10 = var5;
         if (var8) {
            ArrayList var11 = new ArrayList<>(List.of(var1, var2));
            Set var12 = Collections.newSetFromMap(new IdentityHashMap());

            while (!var11.isEmpty()) {
               CsFjBlYQJR var13 = this.mBJqrbTUdq((CsFjBlYQJR)var11.removeLast());
               if (var12.add(var13)) {
                  if (mLaSFChtLD(var13) && ((CizXnjqYkI.NQiqidfbHk)var13).cellY() > 0) {
                     var10 = mdvCOSDVsK(var10, ((CizXnjqYkI.NQiqidfbHk)var13).cellY());
                     var11.add(((CizXnjqYkI.NQiqidfbHk)var13).wrapped());
                  }

                  var11.addAll(this.children(var13));
               }
            }
         }

         this.fHJjGjbgBs = var4 / var10 + 1;
         this.fjRGEdeUkm = var10;
         CsFjBlYQJR var24 = this.mBJqrbTUdq(var1);
         CsFjBlYQJR var25 = this.mBJqrbTUdq(var2);
         this.visit(var24);
         this.visit(var25);
         CsFjBlYQJR[] var26 = var9 == null
            ? new CsFjBlYQJR[0]
            : new CsFjBlYQJR[]{
               this.mBJqrbTUdq(var9.temperature()),
               this.mBJqrbTUdq(var9.humidity()),
               this.mBJqrbTUdq(var9.continentalness()),
               this.mBJqrbTUdq(var9.erosion()),
               this.mBJqrbTUdq(var9.depth()),
               this.mBJqrbTUdq(var9.weirdness())
            };

         for (CsFjBlYQJR var17 : var26) {
            if (this.mQKAsKXatZ(var17, Collections.newSetFromMap(new IdentityHashMap<>()))) {
               throw new UnsupportedOperationException("GPU density: interpolated climate");
            }

            this.visit(var17);
         }

         List var27 = this.fvuQXdeTDs.stream().filter(var0 -> inline(var0) == null).toList();
         this.probes = var7 ? var27 : List.of();
         this.nodeCount = var27.size();
         StringBuilder var28 = new StringBuilder("void column() {\n    int y = 0;\n");

         for (CsFjBlYQJR var31 : var27) {
            if (this.mQUopwyfZN(var31)) {
               StringBuilder var18 = new StringBuilder();
               String var19 = this.mPUnnFwDzR(var31, var18, new IdentityHashMap<>());
               var28.append(var18).append("    f").append(this.fpkJZNOSXq.get(var31)).append(" = ").append(var19).append(";\n");
            }
         }

         var28.append("}\n");
         String var30 = this.entry(var24);
         StringBuilder var32 = new StringBuilder();
         if (var9 != null) {
            int var33 = this.tree(var9.parameterList());
            var32.append("const uint TREE = ").append(var33).append("u;\nconst int SEA_LEVEL = ").append(var9.seaLevel()).append(";\n");
            var32.append("void gf20c2835(int y) {\n");

            for (int var35 = 0; var35 < 6; var35++) {
               CsFjBlYQJR var20 = var26[var35];
               String var21 = !this.mQUopwyfZN(var20) && inline(var20) == null ? this.entry(var20) + "(y)" : this.mFlcdaZFxy(var20);
               var32.append("    climateTarget[").append(var35).append("] = int(").append(var21).append(" * 10000.0);\n");
            }

            var32.append("    climateTarget[6] = 0;\n}\n");
         }

         StringBuilder var34 = new StringBuilder("void g1bc6e388(int y, int base) {\n");
         if (var7) {
            var34.append(this.mTaoQOgyHJ(var27));

            for (int var36 = 0; var36 < var27.size(); var36++) {
               var34.append("    outFloats[base + ").append(var36).append("] = ").append(this.mFlcdaZFxy((CsFjBlYQJR)var27.get(var36))).append(";\n");
            }
         }

         var34.append("}\n");
         StringBuilder var37 = new StringBuilder(
            "#version 450\nlayout(local_size_x = 64) in;\n\nlayout(std430, binding = 0) readonly buffer Data { uint D[]; };\nlayout(std430, binding = 1) readonly buffer Jobs { ivec4 jobs[]; };\nlayout(std430, binding = 2) writeonly buffer OutInts { int outInts[]; };\n\nlayout(std430, binding = 3) buffer OutFloats { float outFloats[]; };\n\nlayout(push_constant) uniform Push {\n    int mode;\n    int count;\n    int pad0;\n    int pad1;\n};\n\nint gX;\nint gZ;\n\nconst int GRID_THREADS = 289;\nint climateTarget[7];\n\n\nvoid g532bfebd(int n, uint k, out int ip, out uint fp) {\n    uint a = uint(abs(n));\n    uint h2, l2, h1, l1;\n    umulExtended(a, D[k + 2u], h2, l2);\n    umulExtended(a, D[k + 1u], h1, l1);\n    uint carry;\n    uint f = uaddCarry(l1, h2, carry);\n    uint i = a * D[k] + h1 + carry;\n    if (n < 0) {\n        f = ~f + 1u;\n        i = ~i + (f == 0u ? 1u : 0u);\n    }\n    ip = int(i);\n    fp = f;\n}\n\nvoid gf820418e(inout int ip, inout uint fp, float s) {\n    float fl = floor(s);\n    uint sf = uint(min((s - fl) * 4294967296.0, 4294967040.0));\n    uint carry;\n    fp = uaddCarry(fp, sf, carry);\n    ip += int(fl) + int(carry);\n}\n\n\nint g4cf0892f(int ip) {\n    return ((ip + 16777216) & 33554431) - 16777216;\n}\n\nvoid axis(int n, uint k, float shift, out int ip, out uint fp) {\n    g532bfebd(n, k, ip, fp);\n    if (shift != 0.0) {\n        gf820418e(ip, fp, shift);\n    }\n    ip = g4cf0892f(ip);\n}\n\n\nint g6d0e2c28(int ip, uint fp, uint offset) {\n    uint carry;\n    uaddCarry(fp, D[offset + 1u], carry);\n    return ip + int(D[offset]) + int(carry);\n}\n\nfloat gdd5e229c(uint fp, uint offset) {\n    uint carry;\n    return float(uaddCarry(fp, D[offset + 1u], carry)) * 2.3283064365386963e-10;\n}\n\nint P(uint table, int i) {\n    uint j = uint(i) & 255u;\n    return int((D[table + (j >> 2u)] >> ((j & 3u) << 3u)) & 255u);\n}\n\n\nfloat g8a7a1a4b(int hash, float x, float y, float z) {\n    int h = hash & 15;\n    float u = h < 8 ? x : y;\n    float v = h < 4 ? y : (h == 12 || h == 14 ? x : z);\n    return ((h & 1) == 0 ? u : -u) + ((h & 2) == 0 ? v : -v);\n}\n\nfloat gd0f2e374(float t) {\n    return t * t * t * (t * (t * 6.0 - 15.0) + 10.0);\n}\n\nfloat g99c33c8e(float a, float p0, float p1) {\n    return p0 + a * (p1 - p0);\n}\n\n\n\nfloat g21892039(uint table, ivec3 c, vec3 r, float yScale, float yFudge, float fudgeRatio) {\n    float yr = r.y;\n    if (yScale != 0.0) {\n        float ratio = yFudge >= 0.0 && yFudge < r.y ? fudgeRatio : r.y / yScale;\n        yr = r.y - floor(ratio + 1.0e-7) * yScale;\n    }\n    int x0 = P(table, c.x);\n    int x1 = P(table, c.x + 1);\n    int xy00 = P(table, x0 + c.y);\n    int xy01 = P(table, x0 + c.y + 1);\n    int xy10 = P(table, x1 + c.y);\n    int xy11 = P(table, x1 + c.y + 1);\n    float d000 = g8a7a1a4b(P(table, xy00 + c.z), r.x, yr, r.z);\n    float d100 = g8a7a1a4b(P(table, xy10 + c.z), r.x - 1.0, yr, r.z);\n    float d010 = g8a7a1a4b(P(table, xy01 + c.z), r.x, yr - 1.0, r.z);\n    float d110 = g8a7a1a4b(P(table, xy11 + c.z), r.x - 1.0, yr - 1.0, r.z);\n    float d001 = g8a7a1a4b(P(table, xy00 + c.z + 1), r.x, yr, r.z - 1.0);\n    float d101 = g8a7a1a4b(P(table, xy10 + c.z + 1), r.x - 1.0, yr, r.z - 1.0);\n    float d011 = g8a7a1a4b(P(table, xy01 + c.z + 1), r.x, yr - 1.0, r.z - 1.0);\n    float d111 = g8a7a1a4b(P(table, xy11 + c.z + 1), r.x - 1.0, yr - 1.0, r.z - 1.0);\n    float ax = gd0f2e374(r.x);\n    float ay = gd0f2e374(r.y);\n    float az = gd0f2e374(r.z);\n    float z0 = g99c33c8e(ay, g99c33c8e(ax, d000, d100), g99c33c8e(ax, d010, d110));\n    float z1 = g99c33c8e(ay, g99c33c8e(ax, d001, d101), g99c33c8e(ax, d011, d111));\n    return g99c33c8e(az, z0, z1);\n}\n\nfloat gffcb651e(uint index, uint count, int sx, int sy, int sz, vec3 shift) {\n    float value = 0.0;\n    for (uint o = 0u; o < count; o++) {\n        uint r = index + o * 14u;\n        uint table = D[r];\n        float f = uintBitsToFloat(D[r + 10u]);\n        int ix, iy, iz;\n        uint fx, fy, fz;\n        axis(sx, r + 1u, shift.x * f, ix, fx);\n        axis(sy, r + 4u, shift.y * f, iy, fy);\n        axis(sz, r + 7u, shift.z * f, iz, fz);\n        ivec3 c = ivec3(g6d0e2c28(ix, fx, table + 64u), g6d0e2c28(iy, fy, table + 66u), g6d0e2c28(iz, fz, table + 68u));\n        vec3 into = vec3(gdd5e229c(fx, table + 64u), gdd5e229c(fy, table + 66u), gdd5e229c(fz, table + 68u));\n        \n        float smear = uintBitsToFloat(D[r + 12u]);\n        float ratio = float(sy) * uintBitsToFloat(D[r + 13u]);\n        float original = 0.0;\n        if (smear != 0.0) {\n            original = ratio * smear + shift.y * f;\n            ratio += shift.y * f / smear;\n        }\n        value += uintBitsToFloat(D[r + 11u]) * g21892039(table, c, into, smear, original, ratio);\n    }\n    return value;\n}\n\nfloat g60d0ffab(float a, float b) {\n    if (a >= 0.0) return pow(a, b);\n    if (b != floor(b)) return uintBitsToFloat(0x7fc00000u);\n    float r = pow(-a, b);\n    return mod(b, 2.0) == 1.0 ? -r : r;\n}\n\n\nfloat gaf1c3733(float v, int type) {\n    return type == 0 ? floor(v) : (type == 1 ? floor(v + 0.5) : (type == 2 ? ceil(v) : (v > 0.0 ? floor(v) : ceil(v))));\n}\n\nfloat g974c4f32(int relative, int range, float fromValue, float factor) {\n    int tile = int(floor(float(relative) / float(range)));\n    int local = relative - tile * range;\n    return fromValue + float((tile & 1) == 0 ? local : range - local) * factor;\n}\n\nfloat gffe76011(float x) {\n    float c = x < -1.0 ? -1.0 : min(x, 1.0);\n    return c / 2.0 - c * c * c / 24.0;\n}\n\nfloat g63fea49a(float t, float a, float b) {\n    return t < 0.0 ? a : (t > 1.0 ? b : g99c33c8e(t, a, b));\n}\n\nfloat gb6fd9ae5(float v, float fromMin, float fromMax, float toMin, float toMax) {\n    return g63fea49a((v - fromMin) / (fromMax - fromMin), toMin, toMax);\n}\n\nfloat gf97324dd(float x, float x1, float dx, float d1, float d2, float y1, float y2) {\n    float t = (x - x1) / dx;\n    float a = d1 * dx - (y2 - y1);\n    float b = -d2 * dx + (y2 - y1);\n    return g99c33c8e(t, y1, y2) + t * (1.0 - t) * g99c33c8e(t, a, b);\n}\n\n"
         );
         if (!this.hostInputs.isEmpty()) {
            var37.append("layout(std430, binding = 4) readonly buffer HostIn { float H[]; };\n");
         }

         var37.append("const int HOST = ")
            .append(this.hostInputs.size())
            .append(";\nconst int HOST_TILE = ")
            .append(1313)
            .append(" * HOST;\nint hostBase = 0;\n");
         var37.append(
            String.format(
               Locale.ROOT,
               "const int MIN_Y = %d;\nconst int MAX_Y = %d;\nconst int STEP = %d;\nconst int MARGIN = %d;\nconst int NODES = %d;\n",
               var3,
               var3 + var4,
               var5,
               var6,
               this.nodeCount
            )
         );
         var37.append("const int CORNERS = ").append(this.fHJjGjbgBs).append(";\nconst bool INTERPOLATED = ").append(!this.fNaOqxRZEW.isEmpty()).append(";\n");
         var37.append("bool cornerKnown[CORNERS];\n");

         for (int var44 : this.fNaOqxRZEW.keySet()) {
            var37.append("float c").append(var44).append("[CORNERS];\n");
         }

         for (CsFjBlYQJR var45 : var27) {
            if (this.mQUopwyfZN(var45)) {
               var37.append("float f").append(this.fpkJZNOSXq.get(var45)).append(";\n");
            }
         }

         var37.append(this.fhtDqrMRkS);
         var37.append("const int INTERPOLATIONS = ").append(this.fNaOqxRZEW.size()).append(";\n");
         var37.append("int gridBase = -1;\nint gridX0;\nint gridZ0;\nint gridSide;\n");
         var37.append("float g02a73db0(int j, int k) {\n    int dx = gX - gridX0;\n    int dz = gZ - gridZ0;\n    int cx = dx >> 2;\n    int cz = dz >> 2;\n")
            .append("    float fx = float(dx & 3) * 0.25;\n    float fz = float(dz & 3) * 0.25;\n")
            .append(
               "    int c00 = cz * gridSide + cx;\n    int c10 = c00 + (fx > 0.0 ? 1 : 0);\n    int c01 = c00 + (fz > 0.0 ? gridSide : 0);\n    int c11 = c01 + (fx > 0.0 ? 1 : 0);\n"
            )
            .append("    float v00 = outFloats[gridBase + (c00 * CORNERS + k) * INTERPOLATIONS + j];\n")
            .append("    float v10 = outFloats[gridBase + (c10 * CORNERS + k) * INTERPOLATIONS + j];\n")
            .append("    float v01 = outFloats[gridBase + (c01 * CORNERS + k) * INTERPOLATIONS + j];\n")
            .append("    float v11 = outFloats[gridBase + (c11 * CORNERS + k) * INTERPOLATIONS + j];\n")
            .append("    return g99c33c8e(fz, g99c33c8e(fx, v00, v10), g99c33c8e(fx, v01, v11));\n}\n");

         for (int var46 : this.fNaOqxRZEW.keySet()) {
            if (this.fFIGASRKgj.get(var46) > 1) {
               var37.append("bool k").append(var46).append("[CORNERS];\n");
            }
         }

         var37.append("void gb08c8ad3(int k) {\n    cornerKnown[k] = true;\n    int y = MIN_Y + k * STEP;\n");
         int var41 = 0;

         for (int var22 : this.fNaOqxRZEW.keySet()) {
            int var23 = this.fFIGASRKgj.get(var22);
            if (var23 > 1) {
               var37.append("    {\n        int lo = k / ")
                  .append(var23)
                  .append(" * ")
                  .append(var23)
                  .append(";\n        int hi = k % ")
                  .append(var23)
                  .append(" == 0 ? lo : min(lo + ")
                  .append(var23)
                  .append(", CORNERS - 1);\n        for (int q = lo; q <= hi; q += ")
                  .append(var23)
                  .append(") {\n            if (!k")
                  .append(var22)
                  .append("[q]) {\n")
                  .append("                k")
                  .append(var22)
                  .append("[q] = true;\n                c")
                  .append(var22)
                  .append("[q] = gridBase >= 0 ? g02a73db0(")
                  .append(var41)
                  .append(", q) : ")
                  .append(this.fNaOqxRZEW.get(var22))
                  .append("(MIN_Y + q * STEP);\n            }\n        }\n    }\n");
            }

            var41++;
         }

         var37.append("    if (gridBase >= 0) {\n");
         var41 = 0;

         for (int var50 : this.fNaOqxRZEW.keySet()) {
            if (this.fFIGASRKgj.get(var50) == 1) {
               var37.append("        c").append(var50).append("[k] = g02a73db0(").append(var41).append(", k);\n");
            }

            var41++;
         }

         var37.append("        return;\n    }\n");
         this.fNaOqxRZEW.forEach((var2x, var3x) -> {
            if (this.fFIGASRKgj.get(var2x) == 1) {
               var37.append("    c").append(var2x).append("[k] = ").append(var3x).append("(y);\n");
            }
         });
         var37.append("}\nvoid ga2af8a1d(int at, int k) {\n");
         var41 = 0;

         for (int var51 : this.fNaOqxRZEW.keySet()) {
            var37.append("    outFloats[at + ").append(var41++).append("] = c").append(var51).append("[k];\n");
         }

         var37.append("}\nvoid g74d4601a() {\n    for (int k = 0; k < CORNERS; k++) {\n        cornerKnown[k] = false;\n");
         this.fNaOqxRZEW.keySet().forEach(var2x -> {
            var37.append("        c").append(var2x).append("[k] = 0.0;\n");
            if (this.fFIGASRKgj.get(var2x) > 1) {
               var37.append("        k").append(var2x).append("[k] = false;\n");
            }
         });
         var37.append("    }\n}\n");
         var37.append(var28);
         var37.append("float g2ee9f0d6(int y) { return ").append(var30).append("(y); }\n");
         var37.append("float g37478cbb() { return ").append(this.mFlcdaZFxy(var25)).append("; }\n");
         var37.append(var34);
         var37.append("const bool CLIMATE = ").append(var9 != null).append(";\n");
         var37.append(var9 != null ? var32.toString() : "const uint TREE = 0u;\nconst int SEA_LEVEL = 0;\nvoid gf20c2835(int y) {\n}\n");
         var37.append(
            "uvec2 g17932123(uvec2 a, uvec2 b) {\n    uint carry;\n    uint lo = uaddCarry(a.y, b.y, carry);\n    return uvec2(a.x + b.x + carry, lo);\n}\n\nbool g3341343b(uvec2 a, uvec2 b) {\n    return a.x < b.x || (a.x == b.x && a.y < b.y);\n}\n\n\nuvec2 g37c2e5ef(uint node) {\n    uvec2 sum = uvec2(0u);\n    for (uint i = 0u; i < 7u; i++) {\n        int lo = int(D[node + 2u + i * 2u]);\n        int hi = int(D[node + 3u + i * 2u]);\n        int t = climateTarget[i];\n        int d = t > hi ? t - hi : max(lo - t, 0);\n        uint sqHi, sqLo;\n        umulExtended(uint(d), uint(d), sqHi, sqLo);\n        sum = g17932123(sum, uvec2(sqHi, sqLo));\n    }\n    return sum;\n}\n\n\nint g918a8dd8(int y) {\n    gf20c2835(y);\n    if ((D[TREE] & 0x80000000u) != 0u) return int(D[TREE] & 0x7FFFFFFFu);\n    uint nodes[16];\n    uint next[16];\n    int sp = 1;\n    nodes[0] = TREE;\n    next[0] = 0u;\n    uvec2 best = uvec2(0xFFFFFFFFu);\n    uint bestLeaf = TREE;\n    while (sp > 0) {\n        uint node = nodes[sp - 1];\n        uint i = next[sp - 1];\n        if (i >= D[node]) {\n            sp--;\n            continue;\n        }\n        next[sp - 1] = i + 1u;\n        uint child = D[node + 1u] + i * 16u;\n        uvec2 distance = g37c2e5ef(child);\n        if (g3341343b(distance, best)) {\n            if ((D[child] & 0x80000000u) != 0u) {\n                best = distance;\n                bestLeaf = child;\n            } else {\n                nodes[sp] = child;\n                next[sp] = 0u;\n                sp++;\n            }\n        }\n    }\n    return int(D[bestLeaf] & 0x7FFFFFFFu);\n}\n\n"
         );
         var37.append(
            "\n\n\nint evaluations;\n\nint surface() {\n    int top = MAX_Y - 1;\n    int estimate = clamp(int(g37478cbb()), MIN_Y, top);\n    int start = min(top, estimate + MARGIN);\n    start = MIN_Y + (start - MIN_Y) / STEP * STEP;\n    int solidY = MIN_Y - 1;\n    int airY = 0x7fffffff;\n    int phase = 0;\n    int y = start;\n    for (int guard = 0; guard < 1024; guard++) {\n        if (INTERPOLATED) {\n            int k = (y - MIN_Y) / STEP;\n            int need = !cornerKnown[k] ? k : (y - MIN_Y != k * STEP && !cornerKnown[k + 1] ? k + 1 : -1);\n            if (need >= 0) {\n                evaluations++;\n                gb08c8ad3(need);\n                continue;\n            }\n        } else {\n            evaluations++;\n        }\n        bool s = g2ee9f0d6(y) > 0.0;\n        if (phase == 0) {\n            if (s) {\n                solidY = y;\n                phase = airY == 0x7fffffff ? 1 : 2;\n            } else {\n                airY = y;\n                if (y - STEP < MIN_Y) return MIN_Y - 1;\n                y -= STEP;\n                continue;\n            }\n        } else if (s) {\n            solidY = y;\n        } else {\n            airY = y;\n            phase = 2;\n        }\n        if (phase == 1) {\n            if (solidY >= top) return top;\n            y = min(top, solidY + STEP);\n        } else {\n            if (airY - solidY <= 1) return solidY;\n            y = (solidY + airY) >> 1;\n        }\n    }\n    return solidY;\n}\n\nvoid main() {\n    int id = int(gl_GlobalInvocationID.x);\n    if (id >= count) return;\n    if (mode == 0) {\n        ivec4 job = jobs[id];\n        gX = job.x;\n        gZ = job.z;\n        hostBase = id * HOST;\n        column();\n        g1bc6e388(job.y, id * NODES);\n    } else if (mode == 4) {\n        \n        \n        ivec4 grid = jobs[pad0 + id / GRID_THREADS];\n        int c = id % GRID_THREADS;\n        if (c >= grid.z * grid.z) return;\n        gX = grid.x + (c % grid.z) * 4;\n        gZ = grid.y + (c / grid.z) * 4;\n        hostBase = (id / GRID_THREADS) * HOST_TILE + (1024 + c) * HOST;\n        column();\n        g74d4601a();\n        gridBase = -1;\n        for (int k = 0; k < CORNERS; k++) {\n            gb08c8ad3(k);\n            ga2af8a1d(grid.w + (c * CORNERS + k) * INTERPOLATIONS, k);\n        }\n    } else {\n        \n        \n        ivec4 tile = jobs[id >> 10];\n        int index = id & 1023;\n        gX = tile.x + (index & 31) * tile.z;\n        gZ = tile.y + (index >> 5) * tile.z;\n        hostBase = (id >> 10) * HOST_TILE + index * HOST;\n        column();\n        g74d4601a();\n        gridBase = -1;\n        if (pad0 > 0 && INTERPOLATIONS > 0) {\n            ivec4 grid = jobs[pad0 + (id >> 10)];\n            gridBase = grid.w;\n            gridX0 = grid.x;\n            gridZ0 = grid.y;\n            gridSide = grid.z;\n        }\n        if (mode == 2) {\n            outInts[tile.w + index] = int(g37478cbb());\n        } else if (mode == 3) {\n            evaluations = 0;\n            surface();\n            outInts[tile.w + index] = evaluations;\n        } else {\n            int top = surface();\n            outInts[tile.w + index] = top;\n            if (CLIMATE) {\n                \n                outInts[tile.w + 1024 + index] = g918a8dd8(((max(top, SEA_LEVEL)) >> 2) << 2);\n            }\n        }\n    }\n}\n"
         );
         this.source = var37.toString();
         this.data = this.fyjfpLhaum.isEmpty() ? new int[]{0} : this.fyjfpLhaum.toIntArray();
      } else {
         throw new UnsupportedOperationException("GPU density: no " + (var1 == null ? "terrain" : "preliminary surface"));
      }
   }

   public static CajPVdwCXO compile(CsFjBlYQJR var0, CsFjBlYQJR var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7) {
      return new CajPVdwCXO(var0, var1, var2, var3, var4, var5, var6, var7, null);
   }

   public static CajPVdwCXO compile(
      CsFjBlYQJR var0, CsFjBlYQJR var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7, CajPVdwCXO.NyaiSIqlKn var8
   ) {
      return new CajPVdwCXO(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private int tree(Object var1) {
      try {
         Object var2 = mEwHlUoLXN(var1, "index");
         Object var3 = mEwHlUoLXN(var2, "root");
         ArrayList var4 = new ArrayList();
         IdentityHashMap var5 = new IdentityHashMap();
         var4.add(var3);
         var5.put(var3, 0);
         int var6 = 0;
         ArrayDeque var7 = new ArrayDeque();
         var7.add(new Object[]{var3, 1});

         while (!var7.isEmpty()) {
            Object[] var8 = (Object[])var7.poll();
            var6 = Math.max(var6, (Integer)var8[1]);
            Object[] var9 = children(var8[0]);
            if (var9 != null) {
               for (Object var13 : var9) {
                  var5.put(var13, var4.size());
                  var4.add(var13);
                  var7.add(new Object[]{var13, (Integer)var8[1] + 1});
               }
            }
         }

         if (var6 > 15) {
            throw new UnsupportedOperationException("GPU density: biome tree " + var6 + " deep");
         }

         int var19 = this.fyjfpLhaum.size();
         IdentityHashMap var20 = new IdentityHashMap();

         for (Object var22 : var4) {
            Object[] var23 = children(var22);
            if (var23 == null) {
               Object var24 = mEwHlUoLXN(var22, "value");
               Integer var14 = (Integer)var20.get(var24);
               if (var14 == null) {
                  var14 = this.biomes.size();
                  var20.put(var24, var14);
                  this.biomes.add(var24);
               }

               this.fyjfpLhaum.add(-2147483648 | var14);
               this.fyjfpLhaum.add(0);
            } else {
               this.fyjfpLhaum.add(var23.length);
               this.fyjfpLhaum.add(var19 + (Integer)var5.get(var23[0]) * 16);
            }

            for (Object var16 : (Object[])mEwHlUoLXN(var22, "parameterSpace")) {
               Parameter var17 = (Parameter)var16;
               this.fyjfpLhaum.add(Math.toIntExact(var17.min()));
               this.fyjfpLhaum.add(Math.toIntExact(var17.max()));
            }
         }

         return var19;
      } catch (ReflectiveOperationException | ClassCastException | ArithmeticException var18) {
         throw new UnsupportedOperationException("GPU density: biome tree unreadable (" + var18 + ")");
      }
   }

   private static Object[] children(Object var0) throws ReflectiveOperationException {
      for (Class var1 = var0.getClass(); var1 != null; var1 = var1.getSuperclass()) {
         try {
            Field var2 = var1.getDeclaredField("children");
            var2.setAccessible(true);
            return (Object[])var2.get(var0);
         } catch (NoSuchFieldException var3) {
         }
      }

      return null;
   }

   private static Object mEwHlUoLXN(Object var0, String var1) throws ReflectiveOperationException {
      for (Class var2 = var0.getClass(); var2 != null; var2 = var2.getSuperclass()) {
         try {
            Field var3 = var2.getDeclaredField(var1);
            var3.setAccessible(true);
            return var3.get(var0);
         } catch (NoSuchFieldException var4) {
         }
      }

      throw new NoSuchFieldException(var1);
   }

   private static int mdvCOSDVsK(int var0, int var1) {
      return var1 == 0 ? var0 : mdvCOSDVsK(var1, var0 % var1);
   }

   private static boolean mLaSFChtLD(CsFjBlYQJR var0) {
      return var0 instanceof CizXnjqYkI.NQiqidfbHk var1 && var1.type() == CizXnjqYkI.NQiqidfbHk.Type.Interpolated;
   }

   private CsFjBlYQJR mBJqrbTUdq(CsFjBlYQJR var1) {
      CsFjBlYQJR var2 = var1;

      while (true) {
         while (!(var2 instanceof CizXnjqYkI.NQiqidfbHk)) {
            if (!(var2 instanceof CXKzuUrItu.NZfFvEjyrF var3)) {
               return var2;
            }

            var2 = var3.wrapped();
         }

         CizXnjqYkI.NQiqidfbHk var4 = (CizXnjqYkI.NQiqidfbHk)var2;
         if (this.fojieghbiP && var4.type() == CizXnjqYkI.NQiqidfbHk.Type.Interpolated) {
            CsFjBlYQJR var5 = this.mBJqrbTUdq(var4.wrapped());
            if (!this.mQUopwyfZN(var5)) {
               return var4;
            }

            var2 = var5;
         } else {
            var2 = var4.wrapped();
         }
      }
   }

   private List<CsFjBlYQJR> children(CsFjBlYQJR var1) {
      ArrayList var2 = new ArrayList();
      switch (var1) {
         case CizXnjqYkI.Ap2 var5:
            var2.add(var5.argument1());
            var2.add(var5.argument2());
            break;
         case CizXnjqYkI.NtuRpfRepB var6:
            var2.add(var6.input());
            break;
         case CizXnjqYkI.NRaXuCmJGC var7:
            var2.add(var7.input());
            break;
         case CizXnjqYkI.NZWcGYfUjS var8:
            var2.add(var8.input());
            break;
         case CizXnjqYkI.NTCQFBdrPB var9:
            var2.add(var9.input());
            var2.add(var9.whenInRange());
            var2.add(var9.whenOutOfRange());
            break;
         case CizXnjqYkI.NcUjqZNwnP var10:
            var2.add(var10.input());
            var2.addAll(var10.functions());
            break;
         case CizXnjqYkI.NYshHgoCVc var11:
            var2.add(var11.shiftX());
            if (var11.shiftY() != null) {
               var2.add(var11.shiftY());
            }

            var2.add(var11.shiftZ());
            break;
         case CizXnjqYkI.NwLjVPZMcL var12:
            var2.add(var12.density());
            var2.add(var12.upperBound());
            break;
         case CizXnjqYkI.NZUwyrlcbW var13:
            var2.add(var13.alpha());
            var2.add(var13.first());
            var2.add(var13.second());
            break;
         case CizXnjqYkI.NkgsbEvyyQ var14:
            var2.add(var14.base());
            var2.add(var14.exponent());
            break;
         case CizXnjqYkI.NJqqYqEVNF var15:
            var2.add(var15.input());
            if (!var15.byOne()) {
               var2.add(var15.multiple());
            }
            break;
         case CizXnjqYkI.NUJIhkdPWM var16:
            var2.add(var16.input());
            break;
         case CizXnjqYkI.NFVawAHbqG var17:
            mQkmEtKnlS(var17.spline(), var2);
            break;
         default:
      }

      var2.replaceAll(this::mBJqrbTUdq);
      return var2;
   }

   private static void mQkmEtKnlS(CubicSpline<?> var0, List<CsFjBlYQJR> var1) {
      if (var0 instanceof Multipoint var2) {
         var1.add(((CizXnjqYkI.NFVawAHbqG.NAyyDntcFD)var2.coordinate()).function());

         for (CubicSpline var4 : var2.values()) {
            mQkmEtKnlS(var4, var1);
         }
      }
   }

   private void visit(CsFjBlYQJR var1) {
      if (!this.fpkJZNOSXq.containsKey(var1)) {
         this.fpkJZNOSXq.put(var1, -1);

         for (CsFjBlYQJR var3 : this.children(var1)) {
            this.visit(var3);
         }

         if (mLaSFChtLD(var1)) {
            this.visit(this.mBJqrbTUdq(((CizXnjqYkI.NQiqidfbHk)var1).wrapped()));
         }

         this.fpkJZNOSXq.put(var1, this.fvuQXdeTDs.size());
         this.fvuQXdeTDs.add(var1);
      }
   }

   private boolean mQUopwyfZN(CsFjBlYQJR var1) {
      Boolean var2 = this.fyPPfwCPBs.get(var1);
      if (var2 == null) {
         CsFjBlYQJR var3 = var1;

         var2 = switch (var3) {
            case CizXnjqYkI.NxxLOreVZm var5 -> true;
            case CizXnjqYkI.BlendAlpha var6 -> true;
            case CizXnjqYkI.BlendOffset var7 -> true;
            case CizXnjqYkI.BeardifierMarker var8 -> true;
            case CizXnjqYkI.NJDiXsXHei var9 -> true;
            case CizXnjqYkI.NITnqLREoL var10 -> true;
            case CizXnjqYkI.NwLjVPZMcL var11 -> true;
            case CizXnjqYkI.NQiqidfbHk var12 -> false;
            case CizXnjqYkI.NVmFyGaewx var13 -> false;
            case CizXnjqYkI.NZjOPLBOXx var22 -> {
               CizXnjqYkI.NZjOPLBOXx var14 = (CizXnjqYkI.NZjOPLBOXx)var3;
               yield var14.source() instanceof DensityFunction var15 && (var15.domainAxes() & 2) == 0;
            }
            case CizXnjqYkI.NOGBIFfdsx var16 -> var16.axis() != 1;
            case CizXnjqYkI.NunzfQaOWS var17 -> var17.yScale() == 0.0;
            case CizXnjqYkI.NYshHgoCVc var18 -> var18.yScale() == 0.0 && this.children(var1).stream().allMatch(this::mQUopwyfZN);
            case CizXnjqYkI.NUJIhkdPWM var19 -> var19.axis() == 1;
            default -> this.children(var1).stream().allMatch(this::mQUopwyfZN);
         };
         this.fyPPfwCPBs.put(var1, var2);
      }

      return var2;
   }

   private static String inline(CsFjBlYQJR var0) {
      return switch (var0) {
         case CizXnjqYkI.NxxLOreVZm var3 -> lit(var3.value());
         case CizXnjqYkI.BlendAlpha var4 -> "1.0";
         case CizXnjqYkI.BlendOffset var5 -> "0.0";
         case CizXnjqYkI.BeardifierMarker var6 -> "0.0";
         default -> null;
      };
   }

   private String mFlcdaZFxy(CsFjBlYQJR var1) {
      String var2 = inline(var1);
      return var2 != null ? var2 : (this.mQUopwyfZN(var1) ? "f" : "t") + this.fpkJZNOSXq.get(var1);
   }

   private String entry(CsFjBlYQJR var1) {
      String var2 = this.fIhyRulZzr.get(var1);
      if (var2 != null) {
         return var2;
      }

      String var3 = "e" + this.fWtqYCdIsS++;
      StringBuilder var4 = new StringBuilder();
      this.mwkwtAjRQK(var1, Collections.newSetFromMap(new IdentityHashMap<>()), var4, "    ");
      this.fhtDqrMRkS.append("float ").append(var3).append("(int y) {\n").append(var4).append("    return ").append(this.mFlcdaZFxy(var1)).append(";\n}\n");
      this.fIhyRulZzr.put(var1, var3);
      return var3;
   }

   private void mwkwtAjRQK(CsFjBlYQJR var1, Set<CsFjBlYQJR> var2, StringBuilder var3, String var4) {
      if (inline(var1) == null && !this.mQUopwyfZN(var1) && !var2.contains(var1)) {
         String var5 = "t" + this.fpkJZNOSXq.get(var1);
         switch (var1) {
            case CizXnjqYkI.NTCQFBdrPB var8:
               CsFjBlYQJR var17 = this.mBJqrbTUdq(var8.input());
               this.mwkwtAjRQK(var17, var2, var3, var4);
               String var19 = this.mFlcdaZFxy(var17);
               var3.append(var4)
                  .append("float ")
                  .append(var5)
                  .append(";\n")
                  .append(var4)
                  .append("if (")
                  .append(var19)
                  .append(" >= ")
                  .append(lit(var8.minInclusive()))
                  .append(" && ")
                  .append(var19)
                  .append(" < ")
                  .append(lit(var8.maxExclusive()))
                  .append(") {\n");
               this.mzDPVOTksN(this.mBJqrbTUdq(var8.whenInRange()), var2, var3, var4, var5 + " = ", "");
               var3.append(var4).append("} else {\n");
               this.mzDPVOTksN(this.mBJqrbTUdq(var8.whenOutOfRange()), var2, var3, var4, var5 + " = ", "");
               var3.append(var4).append("}\n");
               break;
            case CizXnjqYkI.NZUwyrlcbW var9:
               CsFjBlYQJR var18 = this.mBJqrbTUdq(var9.alpha());
               this.mwkwtAjRQK(var18, var2, var3, var4);
               String var22 = this.mFlcdaZFxy(var18);
               CsFjBlYQJR var25 = this.mBJqrbTUdq(var9.first());
               CsFjBlYQJR var26 = this.mBJqrbTUdq(var9.second());
               var3.append(var4).append("float ").append(var5).append(";\n").append(var4).append("if (").append(var22).append(" == 0.0) {\n");
               this.mzDPVOTksN(var25, var2, var3, var4, var5 + " = ", "");
               var3.append(var4).append("} else if (").append(var22).append(" == 1.0) {\n");
               this.mzDPVOTksN(var26, var2, var3, var4, var5 + " = ", "");
               var3.append(var4).append("} else {\n");
               Set var27 = Collections.newSetFromMap(new IdentityHashMap());
               var27.addAll(var2);
               this.mwkwtAjRQK(var25, var27, var3, var4 + "    ");
               this.mwkwtAjRQK(var26, var27, var3, var4 + "    ");
               var3.append(var4)
                  .append("    ")
                  .append(var5)
                  .append(" = g99c33c8e(")
                  .append(var22)
                  .append(", ")
                  .append(this.mFlcdaZFxy(var25))
                  .append(", ")
                  .append(this.mFlcdaZFxy(var26))
                  .append(");\n")
                  .append(var4)
                  .append("}\n");
               break;
            case CizXnjqYkI.Ap2 var10 when var10.type() != CizXnjqYkI.NNnzuPlvkz.Type.ADD && var10.type() != CizXnjqYkI.NNnzuPlvkz.Type.SUB:
               CsFjBlYQJR var21 = this.mBJqrbTUdq(var10.argument1());
               CsFjBlYQJR var24 = this.mBJqrbTUdq(var10.argument2());
               this.mwkwtAjRQK(var21, var2, var3, var4);
               String var13 = this.mFlcdaZFxy(var21);

               String var14 = switch (var10.type()) {
                  case MUL, DIV -> var13 + " == 0.0";
                  case MIN -> Double.isFinite(var24.minValue()) ? var13 + " <= " + lit(var24.minValue()) : "false";
                  case MAX -> Double.isFinite(var24.maxValue()) ? var13 + " >= " + lit(var24.maxValue()) : "false";
                  default -> throw new IllegalStateException();
               };
               boolean var15 = var10.type() == CizXnjqYkI.NNnzuPlvkz.Type.MUL || var10.type() == CizXnjqYkI.NNnzuPlvkz.Type.DIV;
               var3.append(var4)
                  .append("float ")
                  .append(var5)
                  .append(" = ")
                  .append(var15 ? "0.0" : var13)
                  .append(";\n")
                  .append(var4)
                  .append("if (!(")
                  .append(var14)
                  .append(")) {\n");

               String var16 = switch (var10.type()) {
                  case MUL -> var13 + " * ";
                  case DIV -> var13 + " / ";
                  case MIN -> "min(" + var13 + ", ";
                  default -> "max(" + var13 + ", ";
               };
               this.mzDPVOTksN(var24, var2, var3, var4, var5 + " = " + var16, var15 ? "" : ")");
               var3.append(var4).append("}\n");
               break;
            default:
               for (CsFjBlYQJR var12 : this.children(var1)) {
                  this.mwkwtAjRQK(var12, var2, var3, var4);
               }

               StringBuilder var20 = new StringBuilder();
               String var23 = this.mPUnnFwDzR(var1, var20, new IdentityHashMap<>());
               var3.append(var20.toString().replaceAll("(?m)^    ", var4));
               var3.append(var4).append("float ").append(var5).append(" = ").append(var23).append(";\n");
         }

         var2.add(var1);
      }
   }

   private void mzDPVOTksN(CsFjBlYQJR var1, Set<CsFjBlYQJR> var2, StringBuilder var3, String var4, String var5, String var6) {
      Set var7 = Collections.newSetFromMap(new IdentityHashMap());
      var7.addAll(var2);
      this.mwkwtAjRQK(var1, var7, var3, var4 + "    ");
      var3.append(var4).append("    ").append(var5).append(this.mFlcdaZFxy(var1)).append(var6).append(";\n");
   }

   private String mTaoQOgyHJ(List<CsFjBlYQJR> var1) {
      StringBuilder var2 = new StringBuilder();
      IdentityHashMap var3 = new IdentityHashMap();

      for (CsFjBlYQJR var5 : var1) {
         if (!this.mQUopwyfZN(var5) && inline(var5) == null) {
            StringBuilder var6 = new StringBuilder();
            String var7 = this.mPUnnFwDzR(var5, var6, var3);
            var2.append(var6).append("    float t").append(this.fpkJZNOSXq.get(var5)).append(" = ").append(var7).append(";\n");
         }
      }

      return var2.toString();
   }

   private String mfyFcKUgtp(String var1) {
      return var1 + this.fWtqYCdIsS++;
   }

   private String mPUnnFwDzR(CsFjBlYQJR var1, StringBuilder var2, Map<CubicSpline<?>, String> var3) {
      String var4 = this.mQUopwyfZN(var1) ? "0" : "y";
      CsFjBlYQJR var5 = var1;
      byte var6 = 0;

      while (true) {
         String var48;
         switch (SwitchBootstraps.typeSwitch<"typeSwitch",CizXnjqYkI.Ap2,CizXnjqYkI.NtuRpfRepB,CizXnjqYkI.NRaXuCmJGC,CizXnjqYkI.NZWcGYfUjS,CizXnjqYkI.NTCQFBdrPB,CizXnjqYkI.NcUjqZNwnP,CizXnjqYkI.NZUwyrlcbW,CizXnjqYkI.NOGBIFfdsx,CizXnjqYkI.NkgsbEvyyQ,CizXnjqYkI.NJqqYqEVNF,CizXnjqYkI.NUJIhkdPWM,CizXnjqYkI.NunzfQaOWS,CizXnjqYkI.NYshHgoCVc,CizXnjqYkI.NJDiXsXHei,CizXnjqYkI.NITnqLREoL,CizXnjqYkI.NVmFyGaewx,CizXnjqYkI.NQiqidfbHk,CizXnjqYkI.NFVawAHbqG,CizXnjqYkI.NwLjVPZMcL,CizXnjqYkI.NZjOPLBOXx>(
            var5, var6
         )) {
            case 0:
               CizXnjqYkI.Ap2 var7 = (CizXnjqYkI.Ap2)var5;
               String var30 = this.mFlcdaZFxy(this.mBJqrbTUdq(var7.argument1()));
               String var31 = this.mFlcdaZFxy(this.mBJqrbTUdq(var7.argument2()));
               switch (var7.type()) {
                  case MUL:
                     return "(" + var30 + " == 0.0 ? 0.0 : " + var30 + " * " + var31 + ")";
                  case DIV:
                     return "(" + var30 + " == 0.0 ? 0.0 : " + var30 + " / " + var31 + ")";
                  case MIN:
                     return "min(" + var30 + ", " + var31 + ")";
                  case MAX:
                     return "max(" + var30 + ", " + var31 + ")";
                  case ADD:
                     return var30 + " + " + var31;
                  case SUB:
                     return var30 + " - " + var31;
                  default:
                     throw new MatchException(null, null);
               }
            case 1:
               CizXnjqYkI.NtuRpfRepB var8 = (CizXnjqYkI.NtuRpfRepB)var5;
               var48 = this.mFlcdaZFxy(this.mBJqrbTUdq(var8.input()))
                  + (var8.specificType() == CizXnjqYkI.NtuRpfRepB.Type.MUL ? " * " : " + ")
                  + lit(var8.argument());
               break;
            case 2:
               CizXnjqYkI.NRaXuCmJGC var9 = (CizXnjqYkI.NRaXuCmJGC)var5;
               String var32 = this.mFlcdaZFxy(this.mBJqrbTUdq(var9.input()));
               switch (var9.type()) {
                  case ABS:
                     return "abs(" + var32 + ")";
                  case SQUARE:
                     return var32 + " * " + var32;
                  case CUBE:
                     return var32 + " * " + var32 + " * " + var32;
                  case HALF_NEGATIVE:
                     return "(" + var32 + " > 0.0 ? " + var32 + " : " + var32 + " * 0.5)";
                  case QUARTER_NEGATIVE:
                     return "(" + var32 + " > 0.0 ? " + var32 + " : " + var32 + " * 0.25)";
                  case INVERT:
                     return "1.0 / " + var32;
                  case SQUEEZE:
                     return "gffe76011(" + var32 + ")";
                  case SQRT:
                     return "sqrt(" + var32 + ")";
                  case NEGATE:
                     return "-(" + var32 + ")";
                  case LOG:
                     return "log(" + var32 + ")";
                  case SIGN:
                     return "sign(" + var32 + ")";
                  default:
                     throw new MatchException(null, null);
               }
            case 3:
               CizXnjqYkI.NZWcGYfUjS var10 = (CizXnjqYkI.NZWcGYfUjS)var5;
               String var33 = this.mFlcdaZFxy(this.mBJqrbTUdq(var10.input()));
               var48 = "(" + var33 + " < " + lit(var10.minValue()) + " ? " + lit(var10.minValue()) + " : min(" + var33 + ", " + lit(var10.maxValue()) + "))";
               break;
            case 4:
               CizXnjqYkI.NTCQFBdrPB var11 = (CizXnjqYkI.NTCQFBdrPB)var5;
               String var34 = this.mFlcdaZFxy(this.mBJqrbTUdq(var11.input()));
               var48 = "(("
                  + var34
                  + " >= "
                  + lit(var11.minInclusive())
                  + " && "
                  + var34
                  + " < "
                  + lit(var11.maxExclusive())
                  + ") ? "
                  + this.mFlcdaZFxy(this.mBJqrbTUdq(var11.whenInRange()))
                  + " : "
                  + this.mFlcdaZFxy(this.mBJqrbTUdq(var11.whenOutOfRange()))
                  + ")";
               break;
            case 5:
               CizXnjqYkI.NcUjqZNwnP var12 = (CizXnjqYkI.NcUjqZNwnP)var5;
               String var35 = this.mFlcdaZFxy(this.mBJqrbTUdq(var12.input()));
               StringBuilder var37 = new StringBuilder();

               for (int var39 = 0; var39 < var12.thresholds().length; var39++) {
                  var37.append("(")
                     .append(var35)
                     .append(" < ")
                     .append(lit(var12.thresholds()[var39]))
                     .append(") ? ")
                     .append(this.mFlcdaZFxy(this.mBJqrbTUdq(var12.functions().get(var39))))
                     .append(" : ");
               }

               var48 = "(" + var37 + this.mFlcdaZFxy(this.mBJqrbTUdq(var12.functions().getLast())) + ")";
               break;
            case 6:
               CizXnjqYkI.NZUwyrlcbW var13 = (CizXnjqYkI.NZUwyrlcbW)var5;
               String var36 = this.mFlcdaZFxy(this.mBJqrbTUdq(var13.alpha()));
               String var38 = this.mFlcdaZFxy(this.mBJqrbTUdq(var13.first()));
               String var40 = this.mFlcdaZFxy(this.mBJqrbTUdq(var13.second()));
               var48 = "("
                  + var36
                  + " == 0.0 ? "
                  + var38
                  + " : ("
                  + var36
                  + " == 1.0 ? "
                  + var40
                  + " : g99c33c8e("
                  + var36
                  + ", "
                  + var38
                  + ", "
                  + var40
                  + ")))";
               break;
            case 7:
               CizXnjqYkI.NOGBIFfdsx var14 = (CizXnjqYkI.NOGBIFfdsx)var5;
               var48 = this.gradient(var14, var14.axis() == 0 ? "gX" : (var14.axis() == 1 ? "y" : "gZ"));
               break;
            case 8:
               CizXnjqYkI.NkgsbEvyyQ var15 = (CizXnjqYkI.NkgsbEvyyQ)var5;
               var48 = "g60d0ffab(" + this.mFlcdaZFxy(this.mBJqrbTUdq(var15.base())) + ", " + this.mFlcdaZFxy(this.mBJqrbTUdq(var15.exponent())) + ")";
               break;
            case 9:
               CizXnjqYkI.NJqqYqEVNF var16 = (CizXnjqYkI.NJqqYqEVNF)var5;
               String var41 = this.mFlcdaZFxy(this.mBJqrbTUdq(var16.input()));
               if (var16.byOne()) {
                  var48 = "gaf1c3733(" + var41 + ", " + var16.type() + ")";
               } else {
                  String var42 = this.mFlcdaZFxy(this.mBJqrbTUdq(var16.multiple()));
                  var48 = "(" + var42 + " == 0.0 ? " + var41 + " : gaf1c3733(" + var41 + " / " + var42 + ", " + var16.type() + ") * " + var42 + ")";
               }
               break;
            case 10:
               CizXnjqYkI.NUJIhkdPWM var17 = (CizXnjqYkI.NUJIhkdPWM)var5;
               if (var17.axis() != 1) {
                  var6 = 11;
                  continue;
               }

               var48 = this.entry(this.mBJqrbTUdq(var17.input())) + "(" + var17.coordinate() + ")";
               break;
            case 11:
               CizXnjqYkI.NunzfQaOWS var18 = (CizXnjqYkI.NunzfQaOWS)var5;
               var48 = this.fovazsNEVd
                  .computeIfAbsent(
                     var1, var3x -> this.mUgKYvZLxl(var18.noise(), var18.xzScale(), var18.yScale(), var18.xzScale(), "gX", var4, "gZ", 1.0, "vec3(0.0)")
                  );
               break;
            case 12:
               CizXnjqYkI.NYshHgoCVc var19 = (CizXnjqYkI.NYshHgoCVc)var5;
               var48 = this.fovazsNEVd
                  .computeIfAbsent(
                     var1,
                     var3x -> this.mUgKYvZLxl(
                        var19.noise(),
                        var19.xzScale(),
                        var19.yScale(),
                        var19.xzScale(),
                        "gX",
                        var4,
                        "gZ",
                        1.0,
                        "vec3("
                           + this.mFlcdaZFxy(this.mBJqrbTUdq(var19.shiftX()))
                           + ", "
                           + (var19.shiftY() == null ? "0.0" : this.mFlcdaZFxy(this.mBJqrbTUdq(var19.shiftY())))
                           + ", "
                           + this.mFlcdaZFxy(this.mBJqrbTUdq(var19.shiftZ()))
                           + ")"
                     )
                  );
               break;
            case 13:
               CizXnjqYkI.NJDiXsXHei var20 = (CizXnjqYkI.NJDiXsXHei)var5;
               var48 = this.fovazsNEVd.computeIfAbsent(var1, var2x -> this.mUgKYvZLxl(var20.offsetNoise(), 0.25, 0.0, 0.25, "gX", "0", "gZ", 4.0, "vec3(0.0)"));
               break;
            case 14:
               CizXnjqYkI.NITnqLREoL var21 = (CizXnjqYkI.NITnqLREoL)var5;
               var48 = this.fovazsNEVd.computeIfAbsent(var1, var2x -> this.mUgKYvZLxl(var21.offsetNoise(), 0.25, 0.25, 0.0, "gZ", "gX", "0", 4.0, "vec3(0.0)"));
               break;
            case 15:
               CizXnjqYkI.NVmFyGaewx var22 = (CizXnjqYkI.NVmFyGaewx)var5;
               var48 = this.fovazsNEVd
                  .computeIfAbsent(var1, var2x -> this.mUgKYvZLxl(var22.offsetNoise(), 0.25, 0.25, 0.25, "gX", "y", "gZ", 4.0, "vec3(0.0)"));
               break;
            case 16:
               CizXnjqYkI.NQiqidfbHk var23 = (CizXnjqYkI.NQiqidfbHk)var5;
               if (!mLaSFChtLD(var23)) {
                  var6 = 17;
                  continue;
               }

               int var43 = this.fpkJZNOSXq.get(var1);
               if (!this.fNaOqxRZEW.containsKey(var43)) {
                  CsFjBlYQJR var44 = this.mBJqrbTUdq(var23.wrapped());
                  if (this.mQKAsKXatZ(var44, Collections.newSetFromMap(new IdentityHashMap<>()))) {
                     throw new UnsupportedOperationException("GPU density: interpolation nested in interpolation");
                  }

                  if (var23.cellXz() != 4 || var23.cellY() % this.fjRGEdeUkm != 0) {
                     throw new UnsupportedOperationException("GPU density: interpolation cells " + var23.cellXz() + "x" + var23.cellY());
                  }

                  this.fNaOqxRZEW.put(var43, this.entry(var44));
                  this.interpolatedInner.add(var44);
                  int var46 = var23.cellY() / this.fjRGEdeUkm;
                  this.fFIGASRKgj.put(var43, var46);
                  this.fhtDqrMRkS
                     .append("float i")
                     .append(var43)
                     .append("(int y) {\n    int k = (y - MIN_Y) / (STEP * ")
                     .append(var46)
                     .append(") * ")
                     .append(var46)
                     .append(";\n    float t = float(y - MIN_Y - k * STEP) / float(STEP * ")
                     .append(var46)
                     .append(");\n")
                     .append("    return g99c33c8e(t, c")
                     .append(var43)
                     .append("[k], c")
                     .append(var43)
                     .append("[min(k + ")
                     .append(var46)
                     .append(", CORNERS - 1)]);\n}\n");
               }

               var48 = "i" + var43 + "(y)";
               break;
            case 17:
               CizXnjqYkI.NFVawAHbqG var24 = (CizXnjqYkI.NFVawAHbqG)var5;
               var48 = this.mMaWZwlTBk(var24.spline(), var2, var3);
               break;
            case 18:
               CizXnjqYkI.NwLjVPZMcL var25 = (CizXnjqYkI.NwLjVPZMcL)var5;
               String var45 = this.entry(this.mBJqrbTUdq(var25.density()));
               String var47 = this.mfyFcKUgtp("top");
               int var28 = var25.cellHeight();
               int var29 = var25.lowerBound();
               var2.append("    float ")
                  .append(var47)
                  .append(" = ")
                  .append(var29)
                  .append(".0;\n")
                  .append("    {\n        int topY = int(floor(")
                  .append(this.mFlcdaZFxy(this.mBJqrbTUdq(var25.upperBound())))
                  .append(" / ")
                  .append(var28)
                  .append(".0)) * ")
                  .append(var28)
                  .append(";\n")
                  .append("        for (int by = topY; by >= ")
                  .append(var29)
                  .append("; by -= ")
                  .append(var28)
                  .append(") {\n")
                  .append("            if (")
                  .append(var45)
                  .append("(by) > 0.0) { ")
                  .append(var47)
                  .append(" = float(by); break; }\n")
                  .append("        }\n    }\n");
               var48 = var47;
               break;
            case 19:
               CizXnjqYkI.NZjOPLBOXx var26 = (CizXnjqYkI.NZjOPLBOXx)var5;
               if (!this.mQUopwyfZN(var26)) {
                  var6 = 20;
                  continue;
               }

               var48 = "H[hostBase + " + this.fHCSYwAlIs.computeIfAbsent(var26.source(), var2x -> {
                  this.hostInputs.add(var26);
                  return this.hostInputs.size() - 1;
               }) + "]";
               break;
            default:
               throw new UnsupportedOperationException(
                  "GPU density: "
                     + var1.getClass().getName()
                     + (var1 instanceof CizXnjqYkI.NZjOPLBOXx var27 ? " (" + var27.source().getClass().getName() + ")" : "")
               );
         }

         return var48;
      }
   }

   private boolean mQKAsKXatZ(CsFjBlYQJR var1, Set<CsFjBlYQJR> var2) {
      if (!var2.add(var1)) {
         return false;
      }

      if (mLaSFChtLD(var1)) {
         return true;
      }

      for (CsFjBlYQJR var4 : this.children(var1)) {
         if (this.mQKAsKXatZ(var4, var2)) {
            return true;
         }
      }

      return false;
   }

   private int leaf(GradientNoise var1) {
      Integer var2 = this.ffncUCdrSJ.get(var1);
      if (var2 != null) {
         return var2;
      }

      int var3 = this.fyjfpLhaum.size();

      try {
         byte[] var4 = (byte[])mEwHlUoLXN(var1, "perms");

         for (byte var5 = 0; var5 < 256; var5 += 4) {
            this.fyjfpLhaum.add(var4[var5] & 255 | (var4[var5 + 1] & 255) << 8 | (var4[var5 + 2] & 255) << 16 | (var4[var5 + 3] & 255) << 24);
         }

         for (String var8 : new String[]{"offsetX", "offsetY", "offsetZ"}) {
            double var9 = (Double)mEwHlUoLXN(var1, var8);
            double var11 = Math.floor(var9);
            this.fyjfpLhaum.add((int)var11);
            this.fyjfpLhaum.add((int)((long)Math.floor((var9 - var11) * 4.2949673E9F)));
         }
      } catch (ReflectiveOperationException | ClassCastException var13) {
         throw new UnsupportedOperationException("GPU density: perlin noise unreadable (" + var13 + ")");
      }

      this.ffncUCdrSJ.put(var1, var3);
      return var3;
   }

   private void mrxOHnzmXV(double var1) {
      if (var1 >= 0.0 && !(var1 >= 2.1474836E9F)) {
         double var3 = Math.floor(var1);
         double var5 = (var1 - var3) * 4.2949673E9F;
         double var7 = Math.floor(var5);
         this.fyjfpLhaum.add((int)((long)var3));
         this.fyjfpLhaum.add((int)((long)var7));
         this.fyjfpLhaum.add((int)((long)Math.floor((var5 - var7) * 4.2949673E9F)));
      } else {
         throw new UnsupportedOperationException("GPU density: noise scale " + var1);
      }
   }

   private static void layers(Noise var0, double var1, float var3, List<CajPVdwCXO.NipYLjbkXK> var4) {
      if (var0.getClass() == PerlinNoise.class) {
         var4.add(new CajPVdwCXO.NipYLjbkXK((GradientNoise)var0, var1, var3, 0.0));
      } else if (var0.getClass() == SmearedPerlinNoise.class) {
         try {
            var4.add(new CajPVdwCXO.NipYLjbkXK((GradientNoise)var0, var1, var3, (Double)mEwHlUoLXN(var0, "fudgeYScale")));
         } catch (ReflectiveOperationException | ClassCastException var8) {
            throw new UnsupportedOperationException("GPU density: smeared noise unreadable (" + var8 + ")");
         }
      } else {
         if (var0 instanceof NoiseStack) {
            CzTYFtkXNe var5 = new CzTYFtkXNe(var0, "layer");
            Noise[] var6 = var5.layers();
            if (var6 != null) {
               for (int var7 = 0; var7 < var6.length; var7++) {
                  layers(var6[var7], var1 * var5.frequency(var7), var3 * var5.amplitude(var7), var4);
               }

               return;
            }
         }

         throw new UnsupportedOperationException("GPU density: noise " + var0.getClass().getName());
      }
   }

   private String mUgKYvZLxl(CzTYFtkXNe var1, double var2, double var4, double var6, String var8, String var9, String var10, double var11, String var13) {
      ArrayList var14 = new ArrayList();
      layers(var1.noise(), 1.0, 1.0F, var14);

      for (CajPVdwCXO.NipYLjbkXK var16 : var14) {
         this.leaf(var16.noise());
      }

      int var20 = this.fyjfpLhaum.size();

      for (CajPVdwCXO.NipYLjbkXK var17 : var14) {
         double var18 = var17.frequency();
         this.fyjfpLhaum.add(this.ffncUCdrSJ.get(var17.noise()));
         this.mrxOHnzmXV(var2 * var18);
         this.mrxOHnzmXV(var4 * var18);
         this.mrxOHnzmXV(var6 * var18);
         this.fyjfpLhaum.add(Float.floatToRawIntBits((float)var18));
         this.fyjfpLhaum.add(Float.floatToRawIntBits((float)(var17.amplitude() * var11)));
         this.fyjfpLhaum.add(Float.floatToRawIntBits((float)var17.smear()));
         this.fyjfpLhaum.add(Float.floatToRawIntBits(var17.smear() == 0.0 ? 0.0F : (float)(var4 * var18 / var17.smear())));
      }

      return "gffcb651e(" + var20 + "u, " + var14.size() + "u, " + var8 + ", " + var9 + ", " + var10 + ", " + var13 + ")";
   }

   private String gradient(CizXnjqYkI.NOGBIFfdsx var1, String var2) {
      int var3 = var1.to() - var1.from();
      String var4 = "(" + var2 + " - " + var1.from() + ")";

      return switch (var1.tiling()) {
         case 1 -> "("
            + lit(var1.fromValue())
            + " + float("
            + var4
            + " - int(floor(float("
            + var4
            + ") / "
            + var3
            + ".0)) * "
            + var3
            + ") * "
            + lit(var1.factor())
            + ")";
         case 2 -> "g974c4f32(" + var4 + ", " + var3 + ", " + lit(var1.fromValue()) + ", " + lit(var1.factor()) + ")";
         default -> "("
            + lit(var1.fromValue())
            + " + float(clamp("
            + var2
            + ", "
            + Math.min(var1.from(), var1.to())
            + ", "
            + Math.max(var1.from(), var1.to())
            + ") - "
            + var1.from()
            + ") * "
            + lit(var1.factor())
            + ")";
      };
   }

   private String mMaWZwlTBk(CubicSpline<?> var1, StringBuilder var2, Map<CubicSpline<?>, String> var3) {
      if (var1 instanceof Constant var15) {
         return lit(var15.value());
      } else {
         String var4 = (String)var3.get(var1);
         if (var4 != null) {
            return var4;
         }

         Multipoint var5 = (Multipoint)var1;
         ArrayList var6 = new ArrayList();

         for (CubicSpline var8 : var5.values()) {
            var6.add(this.mMaWZwlTBk(var8, var2, var3));
         }

         String var16 = this.mFlcdaZFxy(this.mBJqrbTUdq(((CizXnjqYkI.NFVawAHbqG.NAyyDntcFD)var5.coordinate()).function()));
         float[] var17 = var5.locations();
         float[] var9 = var5.derivatives();
         int var10 = var17.length - 1;
         String var11 = this.mfyFcKUgtp("s");
         var2.append("    float ").append(var11).append(";\n    {\n        float x = ").append(var16).append(";\n");
         var2.append("        if (x < ")
            .append(lit(var17[0]))
            .append(") ")
            .append(var11)
            .append(" = ")
            .append(mENKOYklqG(var17[0], (String)var6.getFirst(), var9[0]))
            .append(";\n");

         for (int var12 = 0; var12 < var10; var12++) {
            float var13 = var17[var12];
            float var14 = var17[var12 + 1];
            var2.append("        else if (x < ")
               .append(lit(var14))
               .append(") ")
               .append(var11)
               .append(" = gf97324dd(x, ")
               .append(lit(var13))
               .append(", ")
               .append(lit(var14 - var13))
               .append(", ")
               .append(lit(var9[var12]))
               .append(", ")
               .append(lit(var9[var12 + 1]))
               .append(", ")
               .append((String)var6.get(var12))
               .append(", ")
               .append((String)var6.get(var12 + 1))
               .append(");\n");
         }

         var2.append("        else ").append(var11).append(" = ").append(mENKOYklqG(var17[var10], (String)var6.get(var10), var9[var10])).append(";\n    }\n");
         var3.put(var1, var11);
         return var11;
      }
   }

   private static String mENKOYklqG(float var0, String var1, float var2) {
      return var2 == 0.0F ? var1 : "(" + var1 + " + " + lit(var2) + " * (x - " + lit(var0) + "))";
   }

   static String lit(double var0) {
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

   private record NipYLjbkXK(GradientNoise noise, double frequency, float amplitude, double smear) {
   }

   public record NyaiSIqlKn(
      CsFjBlYQJR temperature,
      CsFjBlYQJR humidity,
      CsFjBlYQJR continentalness,
      CsFjBlYQJR erosion,
      CsFjBlYQJR depth,
      CsFjBlYQJR weirdness,
      Object parameterList,
      int seaLevel
   ) {
   }
}
