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
   static final String VOXY_ROUTE = "irisvoxy";
   static final String VOXY12_ROUTE = "irisvoxy12";
   private static final Map<String, Set<String>> ROUTES = new HashMap<>();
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

      HashSet var16 = new HashSet();
      HashSet var17 = new HashSet();
      HashMap var5 = new HashMap();
      HashSet var6 = new HashSet();
      int[] var7 = new int[]{0};

      try {
         Enumeration var8 = var0.getResources("mobius/sgvulkanite/");

         while (var8.hasMoreElements()) {
            Path var9 = path((URL)var8.nextElement());
            if (var9 != null) {
               try (Stream var10 = Files.walk(var9)) {
                  var10.filter(var0x -> var0x.toString().endsWith(".class")).forEach(var7x -> {
                     try (InputStream var8x = Files.newInputStream(var7x)) {
                        var7[0]++;
                        refs(var8x, var2.keySet(), var16, var17, var5, var6, var9.relativize(var7x).toString());
                     } catch (IOException | RuntimeException var13) {
                     }
                  });
               }
            }
         }
      } catch (IOException | RuntimeException var15) {
         LoggerFactory.getLogger("sgvulkanite").warn("sgvulkanite: could not check the versions of other mods: {}", var15.toString());
         return var1;
      }

      HashMap var18 = new HashMap();

      for (String var21 : var16) {
         if (info(var0, var21, var18) == null) {
            add(var1, var2, var21, var21, var6.contains(var21), "class " + var21.replace('/', '.') + " (used in " + (String)var5.get(var21) + ")");
         }
      }

      for (CompatLink.Member var22 : var17) {
         if (info(var0, var22.owner, var18) != null && !has(var0, var22, var22.owner, var18, new HashSet<>())) {
            add(
               var1,
               var2,
               var22.owner,
               var22.owner + "." + var22.name + var22.desc,
               var6.contains(var22.owner + "." + var22.name + var22.desc),
               (var22.method ? "method " : "field ")
                  + var22.owner.replace('/', '.')
                  + "."
                  + var22.name
                  + var22.desc
                  + " (used in "
                  + (String)var5.get(var22.owner + "." + var22.name + var22.desc)
                  + ")"
            );
         }
      }

      LoggerFactory.getLogger("sgvulkanite")
         .info(
            "sgvulkanite: checked {} classes against {}: {}",
            new Object[]{var7[0], var2.values(), var1.isEmpty() ? "all there" : var1.keySet() + " missing parts"}
         );
      return var1;
   }

   private static void add(Map<String, List<String>> var0, Map<String, String> var1, String var2, String var3, boolean var4, String var5) {
      for (Entry var7 : var1.entrySet()) {
         if (var2.startsWith((String)var7.getKey())) {
            if (((String)var7.getValue()).equals("iris") && !var4) {
               for (String var9 : ROUTES.getOrDefault(var3, Set.of("irisvoxy"))) {
                  var0.computeIfAbsent(var9, var0x -> new ArrayList<>()).add(var5);
               }
            } else {
               var0.computeIfAbsent((String)var7.getValue(), var0x -> new ArrayList<>()).add(var5);
            }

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

   private static void refs(
      InputStream var0, Set<String> var1, Set<String> var2, Set<CompatLink.Member> var3, Map<String, String> var4, Set<String> var5, String var6
   ) throws IOException {
      DataInputStream var7 = new DataInputStream(var0);
      if (var7.readInt() == -889275714) {
         var7.readUnsignedShort();
         var7.readUnsignedShort();
         int var8 = var7.readUnsignedShort();
         int[] var9 = new int[var8];
         String[] var10 = new String[var8];
         int[] var11 = new int[var8];
         int[] var12 = new int[var8];

         for (int var13 = 1; var13 < var8; var13++) {
            int var14 = var7.readUnsignedByte();
            var9[var13] = var14;
            switch (var14) {
               case 1:
                  var10[var13] = var7.readUTF();
                  break;
               case 2:
               case 13:
               case 14:
               default:
                  throw new IOException("constant tag " + var14);
               case 3:
               case 4:
                  var7.readInt();
                  break;
               case 5:
               case 6:
                  var7.readLong();
                  var13++;
                  break;
               case 7:
               case 8:
               case 16:
               case 19:
               case 20:
                  var11[var13] = var7.readUnsignedShort();
                  break;
               case 9:
               case 10:
               case 11:
               case 12:
               case 17:
               case 18:
                  var11[var13] = var7.readUnsignedShort();
                  var12[var13] = var7.readUnsignedShort();
                  break;
               case 15:
                  var7.readUnsignedByte();
                  var11[var13] = var7.readUnsignedShort();
            }
         }

         String var20 = var6.replace(".class", "").replace('/', '.');
         String var21 = !var20.startsWith("compat.Voxy") && !var20.startsWith("mixin.iris.Voxy")
            ? (!var20.startsWith("compat.iris12.") && !var20.startsWith("mixin.iris12.") ? null : "irisvoxy12")
            : "irisvoxy";
         boolean var15 = var21 != null;

         for (int var16 = 1; var16 < var8; var16++) {
            if (var9[var16] != 7) {
               if (var9[var16] == 1 && var10[var16].indexOf(76) >= 0 && var10[var16].indexOf(59) > 0) {
                  Matcher var23 = TYPE.matcher(var10[var16]);

                  while (var23.find()) {
                     note(var23.group(1), var1, var2, var4, var20, var15 ? null : var5, var21);
                  }
               } else if (var9[var16] == 9 || var9[var16] == 10 || var9[var16] == 11) {
                  String var22 = var10[var11[var11[var16]]];
                  if (!var22.startsWith("[") && matches(var22, var1)) {
                     String var18 = var10[var11[var12[var16]]];
                     String var19 = var10[var12[var12[var16]]];
                     var3.add(new CompatLink.Member(var22, var18, var19, var9[var16] != 9));
                     var4.putIfAbsent(var22 + "." + var18 + var19, var20);
                     if (var21 != null) {
                        ROUTES.computeIfAbsent(var22 + "." + var18 + var19, var0x -> new HashSet<>()).add(var21);
                     }

                     if (!var15) {
                        var5.add(var22 + "." + var18 + var19);
                     }
                  }
               }
            } else {
               String var17 = var10[var11[var16]];

               while (var17.startsWith("[")) {
                  var17 = var17.substring(1);
               }

               if (var17.startsWith("L") && var17.endsWith(";")) {
                  var17 = var17.substring(1, var17.length() - 1);
               }

               note(var17, var1, var2, var4, var20, var15 ? null : var5, var21);
            }
         }
      }
   }

   private static void note(String var0, Set<String> var1, Set<String> var2, Map<String, String> var3, String var4, Set<String> var5, String var6) {
      if (matches(var0, var1)) {
         var2.add(var0);
         if (var6 != null) {
            ROUTES.computeIfAbsent(var0, var0x -> new HashSet<>()).add(var6);
         }

         var3.putIfAbsent(var0, var4);
         if (var5 != null) {
            var5.add(var0);
         }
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
      MODS.put("sodium", new String[]{"sodium", "net/caffeinemc/mods/sodium/"});
      MODS.put("iris", new String[]{"iris", "net/irisshaders/"});
      MODS.put("vitrail", new String[]{"vitrail", "dev/vitrail/"});
   }

   private record Info(String superName, String[] interfaces, Set<String> members) {
   }

   private record Member(String owner, String name, String desc, boolean method) {
   }
}
