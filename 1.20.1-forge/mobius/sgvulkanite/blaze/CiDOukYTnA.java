package mobius.sgvulkanite.blaze;

public enum CiDOukYTnA {
   VERTEX("vertex", ".vsh", 35633),
   FRAGMENT("fragment", ".fsh", 35632);

   private final String name;
   final String extension;
   final int gl;

   CiDOukYTnA(String var3, String var4, int var5) {
      this.name = var3;
      this.extension = var4;
      this.gl = var5;
   }

   public String getName() {
      return this.name;
   }
}
