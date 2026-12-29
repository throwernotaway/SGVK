package mobius.sgvulkanite.mixin;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import mobius.seedgen.core.platform.Loader;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.MethodVisitor;
import org.slf4j.LoggerFactory;

final class CompatLink {
   private static final Map<String, String[]> MODS = new LinkedHashMap<>();
   private static final Pattern TYPE = Pattern.compile("L([A-Za-z0-9_$/]+);");

   private CompatLink() {
   }

   static Map<String, List<String>> check(ClassLoader var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      LinkedHashMap var2 = new LinkedHashMap();

      for (Entry var4 : MODS.entrySet()) {
         if (Loader.IT.isModLoaded(((String[])var4.getValue())[0])) {
            var2.put(((String[])var4.getValue())[1], (String)var4.getKey());
         }
      }

      if (var2.isEmpty()) {
         return var1;
      }

      HashSet var15 = new HashSet();
      HashSet var16 = new HashSet();
      HashMap var5 = new HashMap();
      int[] var6 = new int[]{0};

      try {
         Enumeration var7 = var0.getResources("mobius/sgvulkanite/");

         while (var7.hasMoreElements()) {
            Path var8 = path((URL)var7.nextElement());
            if (var8 != null) {
               try (Stream var9 = Files.walk(var8)) {
                  var9.filter(var0x -> var0x.toString().endsWith(".class")).forEach(var6x -> {
                     try (InputStream var7x = Files.newInputStream(var6x)) {
                        var6[0]++;
                        refs(var7x, var2.keySet(), var15, var16, var5, var8.relativize(var6x).toString());
                     } catch (IOException | RuntimeException var12) {
                     }
                  });
               }
            }
         }
      } catch (IOException | RuntimeException var14) {
         LoggerFactory.getLogger("sgvulkanite").warn("sgvulkanite: could not check the versions of other mods: {}", var14.toString());
         return var1;
      }

      HashMap var17 = new HashMap();

      for (String var20 : var15) {
         if (info(var0, var20, var17) == null) {
            add(var1, var2, var20, "class " + var20.replace('/', '.') + " (used in " + (String)var5.get(var20) + ")");
         }
      }

      for (CompatLink.Member var21 : var16) {
         if (info(var0, var21.owner, var17) != null && !has(var0, var21, var21.owner, var17, new HashSet<>())) {
            add(
               var1,
               var2,
               var21.owner,
               (var21.method ? "method " : "field ")
                  + var21.owner.replace('/', '.')
                  + "."
                  + var21.name
                  + var21.desc
                  + " (used in "
                  + (String)var5.get(var21.owner + "." + var21.name + var21.desc)
                  + ")"
            );
         }
      }

      LoggerFactory.getLogger("sgvulkanite")
         .info(
            "sgvulkanite: checked {} classes against {}: {}",
            new Object[]{var6[0], var2.values(), var1.isEmpty() ? "all there" : var1.keySet() + " missing parts"}
         );
      return var1;
   }

   private static void add(Map<String, List<String>> var0, Map<String, String> var1, String var2, String var3) {
      for (Entry var5 : var1.entrySet()) {
         if (var2.startsWith((String)var5.getKey())) {
            var0.computeIfAbsent((String)var5.getValue(), var0x -> new ArrayList<>()).add(var3);
            return;
         }
      }
   }

   private static Path path(URL var0) {
      try {
         URI var1 = var0.toURI();

         try {
            return Path.of(var1);
         } catch (FileSystemNotFoundException var3) {
            FileSystems.newFileSystem(var1, Map.of());
            return Path.of(var1);
         }
      } catch (Exception var4) {
         return null;
      }
   }

   private static void refs(InputStream var0, Set<String> var1, Set<String> var2, Set<CompatLink.Member> var3, Map<String, String> var4, String var5) throws IOException {
      DataInputStream var6 = new DataInputStream(var0);
      if (var6.readInt() == -889275714) {
         var6.readUnsignedShort();
         var6.readUnsignedShort();
         int var7 = var6.readUnsignedShort();
         int[] var8 = new int[var7];
         String[] var9 = new String[var7];
         int[] var10 = new int[var7];
         int[] var11 = new int[var7];

         for (int var12 = 1; var12 < var7; var12++) {
            int var13 = var6.readUnsignedByte();
            var8[var12] = var13;
            switch (var13) {
               case 1:
                  var9[var12] = var6.readUTF();
                  break;
               case 2:
               case 13:
               case 14:
               default:
                  throw new IOException("constant tag " + var13);
               case 3:
               case 4:
                  var6.readInt();
                  break;
               case 5:
               case 6:
                  var6.readLong();
                  var12++;
                  break;
               case 7:
               case 8:
               case 16:
               case 19:
               case 20:
                  var10[var12] = var6.readUnsignedShort();
                  break;
               case 9:
               case 10:
               case 11:
               case 12:
               case 17:
               case 18:
                  var10[var12] = var6.readUnsignedShort();
                  var11[var12] = var6.readUnsignedShort();
                  break;
               case 15:
                  var6.readUnsignedByte();
                  var10[var12] = var6.readUnsignedShort();
            }
         }

         String var17 = var5.replace(".class", "").replace('/', '.');

         for (int var18 = 1; var18 < var7; var18++) {
            if (var8[var18] != 7) {
               if (var8[var18] == 1 && var9[var18].indexOf(76) >= 0 && var9[var18].indexOf(59) > 0) {
                  Matcher var20 = TYPE.matcher(var9[var18]);

                  while (var20.find()) {
                     note(var20.group(1), var1, var2, var4, var17);
                  }
               } else if (var8[var18] == 9 || var8[var18] == 10 || var8[var18] == 11) {
                  String var19 = var9[var10[var10[var18]]];
                  if (!var19.startsWith("[") && matches(var19, var1)) {
                     String var15 = var9[var10[var11[var18]]];
                     String var16 = var9[var11[var11[var18]]];
                     var3.add(new CompatLink.Member(var19, var15, var16, var8[var18] != 9));
                     var4.putIfAbsent(var19 + "." + var15 + var16, var17);
                  }
               }
            } else {
               String var14 = var9[var10[var18]];

               while (var14.startsWith("[")) {
                  var14 = var14.substring(1);
               }

               if (var14.startsWith("L") && var14.endsWith(";")) {
                  var14 = var14.substring(1, var14.length() - 1);
               }

               note(var14, var1, var2, var4, var17);
            }
         }
      }
   }

   private static void note(String var0, Set<String> var1, Set<String> var2, Map<String, String> var3, String var4) {
      if (matches(var0, var1)) {
         var2.add(var0);
         var3.putIfAbsent(var0, var4);
      }
   }

   private static boolean matches(String var0, Set<String> var1) {
      for (String var3 : var1) {
         if (var0.startsWith(var3)) {
            return true;
         }
      }

      return false;
   }

   private static CompatLink.Info info(ClassLoader var0, String var1, Map<String, CompatLink.Info> var2) {
      if (var2.containsKey(var1)) {
         return (CompatLink.Info)var2.get(var1);
      }

      CompatLink.Info var3 = null;

      try (InputStream var4 = !var1.startsWith("java/") && !var1.startsWith("javax/") && !var1.startsWith("jdk/")
            ? var0.getResourceAsStream(var1 + ".class")
            : ClassLoader.getSystemResourceAsStream(var1 + ".class")) {
         if (var4 != null) {
            final HashSet var5 = new HashSet();
            final String[] var6 = new String[1];
            final String[][] var7 = new String[1][];
            new ClassReader(var4).accept(new ClassVisitor(589824) {
               public void visit(int var1, int var2x, String var3x, String var4x, String var5x, String[] var6x) {
                  var6[0] = var5x;
                  var7[0] = var6x == null ? new String[0] : var6x;
               }

               public FieldVisitor visitField(int var1, String var2x, String var3x, String var4x, Object var5x) {
                  var5.add(var2x + var3x);
                  return null;
               }

               public MethodVisitor visitMethod(int var1, String var2x, String var3x, String var4x, String[] var5x) {
                  var5.add(var2x + var3x);
                  return null;
               }
            }, 7);
            var3 = new CompatLink.Info(var6[0], var7[0], var5);
         }
      } catch (IOException | RuntimeException var10) {
         var3 = null;
      }

      var2.put(var1, var3);
      return var3;
   }

   private static boolean has(ClassLoader var0, CompatLink.Member var1, String var2, Map<String, CompatLink.Info> var3, Set<String> var4) {
      if (var2 != null && var4.add(var2)) {
         CompatLink.Info var5 = info(var0, var2, var3);
         if (var5 == null) {
            return true;
         }

         if (var5.members.contains(var1.name + var1.desc)) {
            return true;
         }

         if (var1.name.equals("<init>")) {
            return false;
         }

         if (!var1.method || !var1.desc.startsWith("()") || !var1.name.equals("values") && !var1.name.equals("clone")) {
            if (has(var0, var1, var5.superName, var3, var4)) {
               return true;
            }

            for (String var9 : var5.interfaces) {
               if (has(var0, var1, var9, var3, var4)) {
                  return true;
               }
            }

            return false;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   static {
      MODS.put("sodium", new String[]{"sodium", "me/jellysquid/mods/sodium/"});
      MODS.put("iris", new String[]{"iris", "net/irisshaders/"});
      MODS.put("vulkanmod", new String[]{"vulkanmod", "net/vulkanmod/"});
   }

   private record Info(String superName, String[] interfaces, Set<String> members) {
   }

   private record Member(String owner, String name, String desc, boolean method) {
   }
}
