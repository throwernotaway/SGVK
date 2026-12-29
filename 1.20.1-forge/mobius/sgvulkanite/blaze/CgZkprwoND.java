package mobius.sgvulkanite.blaze;

public record CgZkprwoND(CmVZzDmnyo buffer, long offset, long length) {
   public CgZkprwoND slice(long var1, long var3) {
      if (var1 >= 0L && var3 >= 0L && var1 + var3 <= this.length) {
         return new CgZkprwoND(this.buffer, this.offset + var1, var3);
      } else {
         throw new IllegalArgumentException("slice " + var1 + " + " + var3 + " out of a slice of " + this.length);
      }
   }
}
