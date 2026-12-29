package mobius.sgvulkanite.p9b923859;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.function.LongConsumer;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.net.Replay;
import mobius.sgvulkanite.p07a3b245.CWMLfxCjFb;
import mobius.sgvulkanite.p8d138c6b.CvRHpTQXHG;
import mobius.sgvulkanite.pb2026c75.CZnSWhZpSJ;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.Heightmap.Types;

public final class CeyEwvjmkl {
   static final String fFWbPmtxHI = "normal";
   static final String fgBZdZhVip = "render distance 2";
   static final int fXxBtUfuIy = 3;
   public static final int fVqwIdthCd = 2;

   private CeyEwvjmkl() {
   }

   public static List<CeyEwvjmkl.NFIXMdVOEE> ab() {
      ArrayList var0 = new ArrayList();
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("normal", () -> {}));
      String var1 = System.getProperty("sgvulkanite.perfonly");
      if (var1 == null) {
         var0.addAll(mmBMGaaMoJ());
         var0.add(CeyEwvjmkl.NFIXMdVOEE.of("normal", () -> {}));
         return var0;
      }

      for (int var2 = 0; var2 < 4; var2++) {
         for (CeyEwvjmkl.NFIXMdVOEE var4 : mmBMGaaMoJ()) {
            if (var4.name().contains(var1)) {
               var0.add(var4);
            }
         }

         var0.add(CeyEwvjmkl.NFIXMdVOEE.of("normal", () -> {}));
      }

      return var0;
   }

   public static List<CeyEwvjmkl.NFIXMdVOEE> water() {
      ArrayList var0 = new ArrayList();
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("normal", () -> {}));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("exact pass times (waits for the gpu at each mark)", () -> CWMLfxCjFb.exact = true));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("exact pass times, water off", () -> {
         CWMLfxCjFb.exact = true;
         CvRHpTQXHG.drawWater = false;
      }));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("exact pass times, water flat color", () -> {
         CWMLfxCjFb.exact = true;
         CvRHpTQXHG.waterTest = 32;
      }));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("water w/o the gpu cull (before)", () -> CvRHpTQXHG.waterCull = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("water one draw a tile (before)", () -> CvRHpTQXHG.waterRefs = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("water w/o biome blend", () -> CvRHpTQXHG.waterTest = 1));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("water w/o smooth light", () -> CvRHpTQXHG.waterTest = 2));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("water flat color (no pixel work)", () -> CvRHpTQXHG.waterTest = 32));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("water vertices only (no pixels)", () -> CvRHpTQXHG.waterTest = 64));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("water draws only (no vertex work)", () -> CvRHpTQXHG.waterTest = 128));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("water off", () -> CvRHpTQXHG.drawWater = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("normal", () -> {}));
      return var0;
   }

   public static List<CeyEwvjmkl.NFIXMdVOEE> mesh() {
      ArrayList var0 = new ArrayList();
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("standing still, no mesh shaders", () -> mCxAJkXrgi(false, false, false, false)));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("standing still, mesh shaders", () -> mCxAJkXrgi(true, true, true, true)));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("standing still, mesh shaders w/o the water", () -> mCxAJkXrgi(true, true, false, true)));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("standing still, mesh shaders w/o the models", () -> mCxAJkXrgi(true, true, true, false)));
      var0.add(moWLkGppyZ("turning, no mesh shaders", false, false, false, false));
      var0.add(moWLkGppyZ("turning, mesh shaders", true, true, true, true));
      var0.add(moWLkGppyZ("turning, mesh shaders w/o the water", true, true, false, true));
      var0.add(moWLkGppyZ("turning, mesh shaders w/o the models", true, true, true, false));
      var0.add(moWLkGppyZ("turning, mesh shaders standing still only", true, false, false, false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("standing still, no mesh shaders", () -> mCxAJkXrgi(false, false, false, false)));
      return var0;
   }

   private static void mCxAJkXrgi(boolean var0, boolean var1, boolean var2, boolean var3) {
      CZnSWhZpSJ.enabled = var0;
      CZnSWhZpSJ.moving = var1;
      CZnSWhZpSJ.water = var2;
      CZnSWhZpSJ.models = var3;
   }

   private static CeyEwvjmkl.NFIXMdVOEE moWLkGppyZ(String var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      CeyEwvjmkl.NFIXMdVOEE var5 = mwTYZPpppi(false);
      return new CeyEwvjmkl.NFIXMdVOEE(var0, 0, var5x -> {
         if (var5x == 0L) {
            mCxAJkXrgi(var1, var2, var3, var4);
         }

         var5.tick().accept(var5x);
      }, var5.done());
   }

   private static List<CeyEwvjmkl.NFIXMdVOEE> mmBMGaaMoJ() {
      ArrayList var0 = new ArrayList();
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("lods off (vanilla only)", () -> CAAbNRWDTB.paused = true));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("lods not drawn (cpu only)", () -> CAAbNRWDTB.drawing = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("per quad culling off", () -> CvRHpTQXHG.gpuCulling = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("biome blend off", () -> CvRHpTQXHG.biomeBlend = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("ambient occlusion off", () -> CvRHpTQXHG.ambientOcclusion = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("edge smoothing off", () -> CvRHpTQXHG.edgeSmoothing = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("smooth light off (finest lods)", () -> CvRHpTQXHG.smoothLight = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("forward shading (no visibility buffer)", () -> CvRHpTQXHG.visibilityBuffer = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("culling every frame (like moving)", () -> CvRHpTQXHG.reuseStill = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("vanilla ao off (screen space everywhere)", () -> CvRHpTQXHG.vanillaAo = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("draw order as walked (not nearest first)", () -> CQcLIIrVsI.fhfmEkoUXs = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("solid pass off (all w/ discard)", () -> CvRHpTQXHG.solidPass = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("model pass off (exact models)", () -> CvRHpTQXHG.drawGeometry = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("model culling off", () -> CvRHpTQXHG.cullModels = false));
      return var0;
   }

   public static List<CeyEwvjmkl.NFIXMdVOEE> full() {
      ArrayList var0 = new ArrayList<>(mmBMGaaMoJ());
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("water off", () -> CvRHpTQXHG.drawWater = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("beacon beams off", () -> CvRHpTQXHG.drawBeams = false));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("block models full (quads everywhere)", () -> {
         CvRHpTQXHG.drawGeometry = true;
         CvRHpTQXHG.modelFarPixels = 0.0F;
      }));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("block models high (3 px)", () -> {
         CvRHpTQXHG.drawGeometry = true;
         CvRHpTQXHG.modelFarPixels = 3.0F;
      }));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("block models low (12 px)", () -> {
         CvRHpTQXHG.drawGeometry = true;
         CvRHpTQXHG.modelFarPixels = 12.0F;
      }));
      var0.add(CeyEwvjmkl.NFIXMdVOEE.of("model smooth light off", () -> CvRHpTQXHG.modelSmoothPixels = 1048576));
      var0.add(mwTYZPpppi(false));
      var0.add(mQwKAsWHfM(false));
      var0.add(mwTYZPpppi(true));
      var0.add(mQwKAsWHfM(true));
      List var1 = mhjybQuRnm(var0);
      IntegratedServer var2 = Replay.local(Minecraft.getInstance());
      if (var2 != null && Minecraft.getInstance().player != null) {
         CeyEwvjmkl.NyePgYxwfH var3 = new CeyEwvjmkl.NyePgYxwfH(var2);
         var1.add(var3.night("night"));
         var1.add(var3.mywjhCSnsG("render distance 2 (the scenes below are measured at this)"));
         var1.add(var3.blocks("576 block entities in the lods (chests, signs, banners, pots, bells, lanterns)", false));
         var1.add(var3.blocks("576 lights in the lods at night (torches, lanterns, glowstone)", true));
         var1.add(CeyEwvjmkl.NFIXMdVOEE.of("normal", () -> {}));
      } else {
         SGVulkanite.LOGGER.info("[perf] full: no singleplayer world here, the scenes (block entities, lights, night) are left out");
      }

      return var1;
   }

   private static List<CeyEwvjmkl.NFIXMdVOEE> mhjybQuRnm(List<CeyEwvjmkl.NFIXMdVOEE> var0) {
      ArrayList var1 = new ArrayList();
      var1.add(CeyEwvjmkl.NFIXMdVOEE.of("normal", () -> {}));

      for (CeyEwvjmkl.NFIXMdVOEE var3 : var0) {
         for (int var4 = 0; var4 < 3; var4++) {
            var1.add(var3);
            var1.add(CeyEwvjmkl.NFIXMdVOEE.of("normal", () -> {}));
         }
      }

      return var1;
   }

   private static CeyEwvjmkl.NFIXMdVOEE mwTYZPpppi(boolean var0) {
      float[] var1 = new float[1];
      return new CeyEwvjmkl.NFIXMdVOEE(var0 ? "turning 90 degrees a second, lods off (vanilla only)" : "turning 90 degrees a second", 0, var2 -> {
         LocalPlayer var4 = Minecraft.getInstance().player;
         if (var4 != null) {
            if (var2 == 0L) {
               var1[0] = var4.getYRot();
               if (var0) {
                  CAAbNRWDTB.paused = true;
               }
            }

            var4.setYRot(var1[0] + (float)var2 * 0.09F);
            var4.setYHeadRot(var4.getYRot());
         }
      }, () -> {
         LocalPlayer var1x = Minecraft.getInstance().player;
         if (var1x != null) {
            var1x.setYRot(var1[0]);
         }
      });
   }

   private static CeyEwvjmkl.NFIXMdVOEE mQwKAsWHfM(boolean var0) {
      double[] var1 = new double[3];
      return new CeyEwvjmkl.NFIXMdVOEE(var0 ? "flying 30 blocks a second, lods off (vanilla only)" : "flying 30 blocks a second", 0, var2 -> {
         LocalPlayer var4 = Minecraft.getInstance().player;
         if (var4 != null) {
            if (var2 == 0L) {
               var1[0] = var4.getX();
               var1[1] = var4.getY();
               var1[2] = var4.getZ();
               if (var0) {
                  CAAbNRWDTB.paused = true;
               }
            }

            double var5 = Math.toRadians(var4.getYRot());
            double var7 = var2 * 0.03;
            var4.setPos(var1[0] - Math.sin(var5) * var7, var1[1], var1[2] + Math.cos(var5) * var7);
            var4.setDeltaMovement(0.0, 0.0, 0.0);
         }
      }, () -> {
         LocalPlayer var1x = Minecraft.getInstance().player;
         if (var1x != null) {
            var1x.setPos(var1[0], var1[1], var1[2]);
         }
      });
   }

   public static List<String> mQFJfGgMxo(List<String> var0, List<Double> var1) {
      ArrayList var2 = new ArrayList();
      LinkedHashMap var3 = new LinkedHashMap();

      for (int var4 = 0; var4 < var0.size(); var4++) {
         String var5 = (String)var0.get(var4);
         if (!var5.equals("normal") && !((Double)var1.get(var4) <= 0.0)) {
            double var6 = -1.0;

            for (int var8 = var4 - 1; var8 >= 0 && !((String)var0.get(var8)).equals("normal"); var8--) {
               if (((String)var0.get(var8)).startsWith("render distance 2")) {
                  var6 = (Double)var1.get(var8);
                  break;
               }
            }

            if (var6 <= 0.0 || var5.startsWith("render distance 2")) {
               double var23 = var4 > 0 && ((String)var0.get(var4 - 1)).equals("normal") ? (Double)var1.get(var4 - 1) : -1.0;
               double var10 = var4 + 1 < var0.size() && ((String)var0.get(var4 + 1)).equals("normal") ? (Double)var1.get(var4 + 1) : -1.0;
               var6 = var23 > 0.0 && var10 > 0.0 ? (var23 + var10) * 0.5 : Math.max(var23, var10);
            }

            if (var6 > 0.0) {
               var3.computeIfAbsent(var5, var0x -> new ArrayList<>()).add(new double[]{(Double)var1.get(var4), var6});
            }
         }
      }

      ArrayList var16 = new ArrayList();
      ArrayList var17 = new ArrayList();

      for (Entry var7 : var3.entrySet()) {
         List var24 = (List)var7.getValue();
         double[] var9 = var24.stream().mapToDouble(var0x -> var0x[0] / var0x[1]).sorted().toArray();
         double var28 = var9.length % 2 == 1 ? var9[var9.length / 2] : (var9[var9.length / 2 - 1] + var9[var9.length / 2]) * 0.5;
         double var12 = var24.stream().mapToDouble(var0x -> var0x[0]).average().orElse(0.0);
         double var14 = var24.stream().mapToDouble(var0x -> var0x[1]).average().orElse(0.0);
         var16.add(new double[]{var28, (var9[var9.length - 1] - var9[0]) * 0.5, var12, var14, var9.length});
         var17.add((String)var7.getKey());
      }

      Integer[] var19 = new Integer[var16.size()];

      for (int var20 = 0; var20 < var19.length; var20++) {
         var19[var20] = var20;
      }

      Arrays.sort(var19, (var1x, var2x) -> Double.compare(((double[])var16.get(var2x))[0], ((double[])var16.get(var1x))[0]));
      Integer[] var21 = var19;
      int var25 = var21.length;

      for (int var26 = 0; var26 < var25; var26++) {
         int var29 = var21[var26];
         double[] var11 = (double[])var16.get(var29);
         String var31 = var11[4] > 1.0 ? String.format(Locale.ROOT, " +-%.0f%%", var11[1] * 100.0) : "";
         var2.add(String.format(Locale.ROOT, "%+5.0f%%%s %s (%.0f fps vs %.0f)", (var11[0] - 1.0) * 100.0, var31, var17.get(var29), var11[2], var11[3]));
      }

      double var22 = Double.MAX_VALUE;
      double var27 = 0.0;

      for (int var30 = 0; var30 < var0.size(); var30++) {
         if (((String)var0.get(var30)).equals("normal") && (Double)var1.get(var30) > 0.0) {
            var22 = Math.min(var22, (Double)var1.get(var30));
            var27 = Math.max(var27, (Double)var1.get(var30));
         }
      }

      if (var27 > 0.0) {
         var2.add(
            String.format(Locale.ROOT, "normal steps %.0f to %.0f fps over the run (each step is held against the normals right next to it)", var22, var27)
         );
      }

      return var2;
   }

   public record NFIXMdVOEE(String name, int settleSeconds, LongConsumer tick, Runnable done) {
      static CeyEwvjmkl.NFIXMdVOEE of(String var0, Runnable var1) {
         return new CeyEwvjmkl.NFIXMdVOEE(var0, 0, var1x -> {
            if (var1x == 0L) {
               var1.run();
            }
         }, () -> {});
      }
   }

   private static final class NyePgYxwfH {
      private final IntegratedServer server;
      private final int fVJCJeOJaR = (Integer)Minecraft.getInstance().options.renderDistance().get();
      private final long fHIZETRHyD;
      private final List<BlockPos> fleJaysdzS = new ArrayList<>();
      private final List<String> fnCMrFAxFh = new ArrayList<>();

      NyePgYxwfH(IntegratedServer var1) {
         this.server = var1;
         this.fHIZETRHyD = Minecraft.getInstance().level == null ? 6000L : Minecraft.getInstance().level.getDefaultClockTime() % 24000L;
      }

      private void mlpjFwBcrT(String var1) {
         this.server.execute(() -> this.server.getCommands().performPrefixedCommand(this.server.createCommandSourceStack().withSuppressedOutput(), var1));
      }

      CeyEwvjmkl.NFIXMdVOEE night(String var1) {
         return new CeyEwvjmkl.NFIXMdVOEE(var1, 3, var1x -> {
            if (var1x == 0L) {
               this.mlpjFwBcrT("time set 18000");
            }
         }, () -> this.mlpjFwBcrT("time set " + this.fHIZETRHyD));
      }

      CeyEwvjmkl.NFIXMdVOEE mywjhCSnsG(String var1) {
         return new CeyEwvjmkl.NFIXMdVOEE(var1, 12, var0 -> {
            if (var0 == 0L) {
               Minecraft.getInstance().options.renderDistance().set(2);
            }
         }, () -> Minecraft.getInstance().options.renderDistance().set(this.fVJCJeOJaR));
      }

      CeyEwvjmkl.NFIXMdVOEE blocks(String var1, boolean var2) {
         String[] var3 = var2
            ? new String[]{"minecraft:torch", "minecraft:lantern", "minecraft:glowstone", "minecraft:sea_lantern"}
            : new String[]{"minecraft:chest", "minecraft:oak_sign", "minecraft:white_banner", "minecraft:decorated_pot", "minecraft:bell", "minecraft:lantern"};
         return new CeyEwvjmkl.NFIXMdVOEE(
            var1,
            24,
            var3x -> {
               Minecraft var5 = Minecraft.getInstance();
               if (var3x == 0L) {
                  var5.options.renderDistance().set(this.fVJCJeOJaR);
                  if (var2) {
                     this.mlpjFwBcrT("time set 18000");
                  }
               } else if (var3x >= 3000L && this.fleJaysdzS.isEmpty() && var5.player != null && var5.level != null) {
                  double var6 = Math.toRadians(var5.player.getYRot());
                  double var8 = -Math.sin(var6);
                  double var10 = Math.cos(var6);

                  for (int var12 = 0; var12 < 24; var12++) {
                     for (int var13 = 0; var13 < 24; var13++) {
                        double var14 = 40 + var12 * 2;
                        double var16 = (var13 - 12) * 2;
                        int var18 = (int)Math.floor(var5.player.getX() + var8 * var14 - var10 * var16);
                        int var19 = (int)Math.floor(var5.player.getZ() + var10 * var14 + var8 * var16);
                        int var20 = var5.level.getHeight(Types.MOTION_BLOCKING_NO_LEAVES, var18, var19);
                        String var21 = var3[(var12 * 24 + var13) % var3.length];
                        this.fleJaysdzS.add(new BlockPos(var18, var20, var19));
                        this.fnCMrFAxFh.add(var21);
                        this.mlpjFwBcrT("setblock " + var18 + " " + var20 + " " + var19 + " " + var21 + " keep");
                     }
                  }
               } else if (var3x >= 9000L && var3x < 9100L) {
                  var5.options.renderDistance().set(2);
               }
            },
            () -> {
               for (int var2x = 0; var2x < this.fleJaysdzS.size(); var2x++) {
                  BlockPos var3x = this.fleJaysdzS.get(var2x);
                  this.mlpjFwBcrT(
                     "execute if block "
                        + var3x.getX()
                        + " "
                        + var3x.getY()
                        + " "
                        + var3x.getZ()
                        + " "
                        + this.fnCMrFAxFh.get(var2x)
                        + " run setblock "
                        + var3x.getX()
                        + " "
                        + var3x.getY()
                        + " "
                        + var3x.getZ()
                        + " minecraft:air"
                  );
               }

               this.fleJaysdzS.clear();
               this.fnCMrFAxFh.clear();
               Minecraft.getInstance().options.renderDistance().set(this.fVJCJeOJaR);
               if (var2) {
                  this.mlpjFwBcrT("time set " + this.fHIZETRHyD);
               }
            }
         );
      }
   }
}
