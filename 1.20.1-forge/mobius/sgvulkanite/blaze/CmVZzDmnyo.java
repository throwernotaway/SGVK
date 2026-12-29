package mobius.sgvulkanite.blaze;

public abstract class CmVZzDmnyo implements AutoCloseable {
   public static final int USAGE_MAP_READ = 1;
   public static final int USAGE_MAP_WRITE = 2;
   public static final int USAGE_HINT_CLIENT_STORAGE = 4;
   public static final int USAGE_COPY_DST = 8;
   public static final int USAGE_COPY_SRC = 16;
   public static final int USAGE_VERTEX = 32;
   public static final int USAGE_INDEX = 64;
   public static final int USAGE_UNIFORM = 128;
   public static final int USAGE_UNIFORM_TEXEL_BUFFER = 256;
   private final int fqHkjeGJqp;
   private final long fjSmsNHzif;

   public CmVZzDmnyo(int var1, long var2) {
      this.fqHkjeGJqp = var1;
      this.fjSmsNHzif = var2;
   }

   public long size() {
      return this.fjSmsNHzif;
   }

   public int usage() {
      return this.fqHkjeGJqp;
   }

   public abstract boolean isClosed();

   @Override
   public abstract void close();

   public CgZkprwoND slice(long var1, long var3) {
      if (var1 >= 0L && var3 >= 0L && var1 + var3 <= this.fjSmsNHzif) {
         return new CgZkprwoND(this, var1, var3);
      } else {
         throw new IllegalArgumentException("slice " + var1 + " + " + var3 + " out of a buffer of " + this.fjSmsNHzif);
      }
   }

   public CgZkprwoND slice() {
      return new CgZkprwoND(this, 0L, this.fjSmsNHzif);
   }
}
