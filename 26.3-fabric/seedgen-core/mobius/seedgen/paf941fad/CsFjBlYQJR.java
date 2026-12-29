package mobius.seedgen.paf941fad;

public interface CsFjBlYQJR {
   double compute(CsFjBlYQJR.NaKyUZJPwa var1);

   default void fillArray(double[] var1, CsFjBlYQJR.NjKTMFffyj var2) {
      var2.fillAllDirectly(var1, this);
   }

   CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1);

   default CsFjBlYQJR mapAll(final CsFjBlYQJR.NJQplMnzyD var1) {
      final class Recursive implements CsFjBlYQJR.NJQplMnzyD {
         @Override
         public CsFjBlYQJR apply(CsFjBlYQJR var1x) {
            return var1.apply(var1x.mapChildren(this));
         }
      }

      return new Recursive().apply(this);
   }

   double minValue();

   double maxValue();

   interface NJQplMnzyD {
      CsFjBlYQJR apply(CsFjBlYQJR var1);
   }

   record NPPPOhyLJH(int blockX, int blockY, int blockZ) implements CsFjBlYQJR.NaKyUZJPwa {
   }

   interface NaKyUZJPwa {
      int blockX();

      int blockY();

      int blockZ();
   }

   interface NjKTMFffyj {
      CsFjBlYQJR.NaKyUZJPwa forIndex(int var1);

      void fillAllDirectly(double[] var1, CsFjBlYQJR var2);
   }

   interface NuvEnaTAuq extends CsFjBlYQJR {
      @Override
      default CsFjBlYQJR mapChildren(CsFjBlYQJR.NJQplMnzyD var1) {
         return this;
      }
   }
}
