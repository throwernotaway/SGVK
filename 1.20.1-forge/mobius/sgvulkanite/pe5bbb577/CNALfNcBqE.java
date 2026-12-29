package mobius.sgvulkanite.pe5bbb577;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.function.LongConsumer;
import mobius.sgvulkanite.SGVulkanite;
import mobius.sgvulkanite.compat.vulkanmod.VulkanMod;
import mobius.sgvulkanite.net.Replay;
import mobius.sgvulkanite.p5e399bb6.CwjcJoXDeI;
import mobius.sgvulkanite.p60b7ed69.ChUJOBkqqg;
import mobius.sgvulkanite.p75891403.CgvIbJLwji;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.Heightmap.Types;

public final class CNALfNcBqE {
   static final String fbnFVJsNWe = "normal";
   static final String ftGfQemlGd = "render distance 2";
   static final int fETpSGpbWc = 3;
   public static final int fnOMrxJHak = 2;

   private CNALfNcBqE() {
   }

   public static List<CNALfNcBqE.NGchDGwmwF> ab() {
      ArrayList var0 = new ArrayList();
      var0.add(CNALfNcBqE.NGchDGwmwF.of("normal", () -> {}));
      String var1 = System.getProperty("sgvulkanite.perfonly");
      if (var1 == null) {
         var0.addAll(mZmpslnvES());
         var0.add(CNALfNcBqE.NGchDGwmwF.of("normal", () -> {}));
         return var0;
      }

      for (int var2 = 0; var2 < 4; var2++) {
         for (CNALfNcBqE.NGchDGwmwF var4 : mZmpslnvES()) {
            if (var4.name().contains(var1)) {
               var0.add(var4);
            }
         }

         var0.add(CNALfNcBqE.NGchDGwmwF.of("normal", () -> {}));
      }

      return var0;
   }

   public static List<CNALfNcBqE.NGchDGwmwF> water() {
      ArrayList var0 = new ArrayList();
      var0.add(CNALfNcBqE.NGchDGwmwF.of("normal", () -> {}));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("exact pass times (waits for the gpu at each mark)", () -> ChUJOBkqqg.exact = true));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("exact pass times, water off", () -> {
         ChUJOBkqqg.exact = true;
         CwjcJoXDeI.drawWater = false;
      }));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("exact pass times, water flat color", () -> {
         ChUJOBkqqg.exact = true;
         CwjcJoXDeI.waterTest = 32;
      }));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("water w/o the gpu cull (before)", () -> CwjcJoXDeI.waterCull = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("water w/ the opengl gpu cull (new, unchecked)", () -> CgvIbJLwji.waterCullOn = true));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("water one draw a tile (before)", () -> CwjcJoXDeI.waterRefs = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("water w/o biome blend", () -> CwjcJoXDeI.waterTest = 1));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("water w/o smooth light", () -> CwjcJoXDeI.waterTest = 2));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("water flat color (no pixel work)", () -> CwjcJoXDeI.waterTest = 32));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("water vertices only (no pixels)", () -> CwjcJoXDeI.waterTest = 64));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("water draws only (no vertex work)", () -> CwjcJoXDeI.waterTest = 128));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("water off", () -> CwjcJoXDeI.drawWater = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("normal", () -> {}));
      return var0;
   }

   private static List<CNALfNcBqE.NGchDGwmwF> mZmpslnvES() {
      ArrayList var0 = new ArrayList();
      if (VulkanMod.ON) {
         var0.add(CNALfNcBqE.NGchDGwmwF.of("vulkan: indirect draws off (a call each)", () -> VulkanMod.indirectDraws = false));
         var0.add(CNALfNcBqE.NGchDGwmwF.of("vulkan: passes not merged", () -> VulkanMod.mergePasses = false));
         var0.add(CNALfNcBqE.NGchDGwmwF.of("vulkan: vulkanmods pass bound after each of ours", () -> VulkanMod.lazyRebind = false));
      }

      var0.add(CNALfNcBqE.NGchDGwmwF.of("lods off (vanilla only)", () -> CReNmVTXmt.paused = true));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("lods not drawn (cpu only)", () -> CReNmVTXmt.drawing = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("per quad culling off", () -> CwjcJoXDeI.gpuCulling = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("biome blend off", () -> CwjcJoXDeI.biomeBlend = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("ambient occlusion off", () -> CwjcJoXDeI.ambientOcclusion = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("edge smoothing off", () -> CwjcJoXDeI.edgeSmoothing = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("smooth light off (finest lods)", () -> CwjcJoXDeI.smoothLight = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("forward shading (no visibility buffer)", () -> CwjcJoXDeI.visibilityBuffer = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("culling every frame (like moving)", () -> CwjcJoXDeI.reuseStill = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("vanilla ao off (screen space everywhere)", () -> CwjcJoXDeI.vanillaAo = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("draw order as walked (not nearest first)", () -> CutaKGufcl.fFiFXchjCl = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("solid pass off (all w/ discard)", () -> CwjcJoXDeI.solidPass = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("model pass off (exact models)", () -> CwjcJoXDeI.drawGeometry = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("model culling off", () -> CwjcJoXDeI.cullModels = false));
      return var0;
   }

   public static List<CNALfNcBqE.NGchDGwmwF> full() {
      ArrayList var0 = new ArrayList<>(mZmpslnvES());
      var0.add(CNALfNcBqE.NGchDGwmwF.of("water off", () -> CwjcJoXDeI.drawWater = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("beacon beams off", () -> CwjcJoXDeI.drawBeams = false));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("block models full (quads everywhere)", () -> {
         CwjcJoXDeI.drawGeometry = true;
         CwjcJoXDeI.modelFarPixels = 0.0F;
      }));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("block models high (3 px)", () -> {
         CwjcJoXDeI.drawGeometry = true;
         CwjcJoXDeI.modelFarPixels = 3.0F;
      }));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("block models low (12 px)", () -> {
         CwjcJoXDeI.drawGeometry = true;
         CwjcJoXDeI.modelFarPixels = 12.0F;
      }));
      var0.add(CNALfNcBqE.NGchDGwmwF.of("model smooth light off", () -> CwjcJoXDeI.modelSmoothPixels = 1048576));
      var0.add(mLqArRrBQI(false));
      var0.add(mAkgrhKIFj(false));
      var0.add(mLqArRrBQI(true));
      var0.add(mAkgrhKIFj(true));
      List var1 = mgqnnDJlhQ(var0);
      IntegratedServer var2 = Replay.local(Minecraft.m_91087_());
      if (var2 != null && Minecraft.m_91087_().f_91074_ != null) {
         CNALfNcBqE.NyhbzyvYGF var3 = new CNALfNcBqE.NyhbzyvYGF(var2);
         var1.add(var3.night("night"));
         var1.add(var3.mghmDsPLRc("render distance 2 (the scenes below are measured at this)"));
         var1.add(var3.blocks("576 block entities in the lods (chests, signs, banners, pots, bells, lanterns)", false));
         var1.add(var3.blocks("576 lights in the lods at night (torches, lanterns, glowstone)", true));
         var1.add(CNALfNcBqE.NGchDGwmwF.of("normal", () -> {}));
      } else {
         SGVulkanite.LOGGER.info("[perf] full: no singleplayer world here, the scenes (block entities, lights, night) are left out");
      }

      return var1;
   }

   private static List<CNALfNcBqE.NGchDGwmwF> mgqnnDJlhQ(List<CNALfNcBqE.NGchDGwmwF> var0) {
      ArrayList var1 = new ArrayList();
      var1.add(CNALfNcBqE.NGchDGwmwF.of("normal", () -> {}));

      for (CNALfNcBqE.NGchDGwmwF var3 : var0) {
         for (int var4 = 0; var4 < 3; var4++) {
            var1.add(var3);
            var1.add(CNALfNcBqE.NGchDGwmwF.of("normal", () -> {}));
         }
      }

      return var1;
   }

   private static CNALfNcBqE.NGchDGwmwF mLqArRrBQI(boolean var0) {
      float[] var1 = new float[1];
      return new CNALfNcBqE.NGchDGwmwF(var0 ? "turning 90 degrees a second, lods off (vanilla only)" : "turning 90 degrees a second", 0, var2 -> {
         LocalPlayer var4 = Minecraft.m_91087_().f_91074_;
         if (var4 != null) {
            if (var2 == 0L) {
               var1[0] = var4.m_146908_();
               if (var0) {
                  CReNmVTXmt.paused = true;
               }
            }

            var4.m_146922_(var1[0] + (float)var2 * 0.09F);
            var4.m_5616_(var4.m_146908_());
         }
      }, () -> {
         LocalPlayer var1x = Minecraft.m_91087_().f_91074_;
         if (var1x != null) {
            var1x.m_146922_(var1[0]);
         }
      });
   }

   private static CNALfNcBqE.NGchDGwmwF mAkgrhKIFj(boolean var0) {
      double[] var1 = new double[3];
      return new CNALfNcBqE.NGchDGwmwF(var0 ? "flying 30 blocks a second, lods off (vanilla only)" : "flying 30 blocks a second", 0, var2 -> {
         LocalPlayer var4 = Minecraft.m_91087_().f_91074_;
         if (var4 != null) {
            if (var2 == 0L) {
               var1[0] = var4.m_20185_();
               var1[1] = var4.m_20186_();
               var1[2] = var4.m_20189_();
               if (var0) {
                  CReNmVTXmt.paused = true;
               }
            }

            double var5 = Math.toRadians(var4.m_146908_());
            double var7 = var2 * 0.03;
            var4.m_6034_(var1[0] - Math.sin(var5) * var7, var1[1], var1[2] + Math.cos(var5) * var7);
            var4.m_20334_(0.0, 0.0, 0.0);
         }
      }, () -> {
         LocalPlayer var1x = Minecraft.m_91087_().f_91074_;
         if (var1x != null) {
            var1x.m_6034_(var1[0], var1[1], var1[2]);
         }
      });
   }

   public static List<String> mfgBpAsPrk(List<String> var0, List<Double> var1) {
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

   public record NGchDGwmwF(String name, int settleSeconds, LongConsumer tick, Runnable done) {
      static CNALfNcBqE.NGchDGwmwF of(String var0, Runnable var1) {
         return new CNALfNcBqE.NGchDGwmwF(var0, 0, var1x -> {
            if (var1x == 0L) {
               var1.run();
            }
         }, () -> {});
      }
   }

   private static final class NyhbzyvYGF {
      private final IntegratedServer server;
      private final int fBpJHFjfcq = (Integer)Minecraft.m_91087_().f_91066_.m_231984_().m_231551_();
      private final long fkiJvqqGjZ;
      private final List<BlockPos> fhYfzOnMfi = new ArrayList<>();
      private final List<String> fzWyMAuyNL = new ArrayList<>();

      NyhbzyvYGF(IntegratedServer var1) {
         this.server = var1;
         this.fkiJvqqGjZ = Minecraft.m_91087_().f_91073_ == null ? 6000L : Minecraft.m_91087_().f_91073_.m_46468_() % 24000L;
      }

      private void mzfatpehCN(String var1) {
         this.server.execute(() -> this.server.m_129892_().m_230957_(this.server.m_129893_().m_81324_(), var1));
      }

      CNALfNcBqE.NGchDGwmwF night(String var1) {
         return new CNALfNcBqE.NGchDGwmwF(var1, 3, var1x -> {
            if (var1x == 0L) {
               this.mzfatpehCN("time set 18000");
            }
         }, () -> this.mzfatpehCN("time set " + this.fkiJvqqGjZ));
      }

      CNALfNcBqE.NGchDGwmwF mghmDsPLRc(String var1) {
         return new CNALfNcBqE.NGchDGwmwF(var1, 12, var0 -> {
            if (var0 == 0L) {
               Minecraft.m_91087_().f_91066_.m_231984_().m_231514_(2);
            }
         }, () -> Minecraft.m_91087_().f_91066_.m_231984_().m_231514_(this.fBpJHFjfcq));
      }

      CNALfNcBqE.NGchDGwmwF blocks(String var1, boolean var2) {
         String[] var3 = var2
            ? new String[]{"minecraft:torch", "minecraft:lantern", "minecraft:glowstone", "minecraft:sea_lantern"}
            : new String[]{"minecraft:chest", "minecraft:oak_sign", "minecraft:white_banner", "minecraft:decorated_pot", "minecraft:bell", "minecraft:lantern"};
         return new CNALfNcBqE.NGchDGwmwF(
            var1,
            24,
            var3x -> {
               Minecraft var5 = Minecraft.m_91087_();
               if (var3x == 0L) {
                  var5.f_91066_.m_231984_().m_231514_(this.fBpJHFjfcq);
                  if (var2) {
                     this.mzfatpehCN("time set 18000");
                  }
               } else if (var3x >= 3000L && this.fhYfzOnMfi.isEmpty() && var5.f_91074_ != null && var5.f_91073_ != null) {
                  double var6 = Math.toRadians(var5.f_91074_.m_146908_());
                  double var8 = -Math.sin(var6);
                  double var10 = Math.cos(var6);

                  for (int var12 = 0; var12 < 24; var12++) {
                     for (int var13 = 0; var13 < 24; var13++) {
                        double var14 = 40 + var12 * 2;
                        double var16 = (var13 - 12) * 2;
                        int var18 = (int)Math.floor(var5.f_91074_.m_20185_() + var8 * var14 - var10 * var16);
                        int var19 = (int)Math.floor(var5.f_91074_.m_20189_() + var10 * var14 + var8 * var16);
                        int var20 = var5.f_91073_.m_6924_(Types.MOTION_BLOCKING_NO_LEAVES, var18, var19);
                        String var21 = var3[(var12 * 24 + var13) % var3.length];
                        this.fhYfzOnMfi.add(new BlockPos(var18, var20, var19));
                        this.fzWyMAuyNL.add(var21);
                        this.mzfatpehCN("setblock " + var18 + " " + var20 + " " + var19 + " " + var21 + " keep");
                     }
                  }
               } else if (var3x >= 9000L && var3x < 9100L) {
                  var5.f_91066_.m_231984_().m_231514_(2);
               }
            },
            () -> {
               for (int var2x = 0; var2x < this.fhYfzOnMfi.size(); var2x++) {
                  BlockPos var3x = this.fhYfzOnMfi.get(var2x);
                  this.mzfatpehCN(
                     "execute if block "
                        + var3x.m_123341_()
                        + " "
                        + var3x.m_123342_()
                        + " "
                        + var3x.m_123343_()
                        + " "
                        + this.fzWyMAuyNL.get(var2x)
                        + " run setblock "
                        + var3x.m_123341_()
                        + " "
                        + var3x.m_123342_()
                        + " "
                        + var3x.m_123343_()
                        + " minecraft:air"
                  );
               }

               this.fhYfzOnMfi.clear();
               this.fzWyMAuyNL.clear();
               Minecraft.m_91087_().f_91066_.m_231984_().m_231514_(this.fBpJHFjfcq);
               if (var2) {
                  this.mzfatpehCN("time set " + this.fkiJvqqGjZ);
               }
            }
         );
      }
   }
}
