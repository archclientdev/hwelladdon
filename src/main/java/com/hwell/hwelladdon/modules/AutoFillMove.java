package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import java.lang.invoke.MethodHandles;

public enum AutoFillMove {
   PICKUP_ALL,
   SHIFT_CLICK;

   // $VF: synthetic field
   private static final l[] llIlI;
   private static final int[] b;
   public static final int a = StringDecrypt.c(MethodHandles.lookup().lookupClass(), l.c ^ -1860073046);
   private static final int c = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), -212444238);

   private AutoFillMove() {
      int var3 = a & -1868680823 ^ c ^ -1997903934;
      super(var1, var2);
   }

   private static int f(int var0, int var1) {
      int var4 = -1575025332;
      int var3 = c ^ 432056336;
      int var2 = b[var0 ^ (var3 | var4) ^ 1237764564] ^ var1 ^ var0;
      var2 += (var3 | var4) ^ -1554002500;
      var2 += (var3 | var4) ^ -1554044374;
      var2 += (var3 | var4) ^ -1554008084;
      var2 -= (var3 | var4) ^ -1554017491;
      var2 += (var3 | var4) ^ -1554009955;
      return var2 - ((var3 | var4) ^ -1554003275);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var2 = 66402765;
      int var1 = 0;
      int var0 = c ^ 1342085899;
      var1 = var2 ^ -960910112;

      while (true) {
         switch (var1) {
            case -984836819:
               var1 = var2 ^ 1005685491;
               break;
            case -562562494:
               byte var10000 = 0;
               byte var10001 = 0;
               var0 ^= 1744752076;
               b = new int[(var0 | var2) ^ 1274396648];
               var0 ^= 1420365166;
               byte[] var10002 = "%\u009eóÀ\u0084rÌïd¨þÅ\u0085DòC\u0098yÿæ>\u001aóa±\u0093\u0001Q\"\u0010&ÜÔ¨tG^ÍËóÏòá¿\u001f3él\u0002\u009d\u0080×\u0088*Umú;Ñ¨÷\u009a\u0090\u0097\u0014c\u0098¸Mg©ÙÇ¹Ä\u0000ã{\u0098qeµS2"
                  .getBytes("ISO-8859-1");

               int var32;
               int var41;
               do {
                  var0 ^= -1263570268;
                  var0 ^= -1392605689;
                  var41 = (var10002[var10001] & 255) << 24;
                  var0 ^= -86864672;
                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= -1297212463;

                  label48:
                  while (true) {
                     switch (var0) {
                        case -1171842178:
                           var0 ^= 2050193180;
                           break;
                        case 1323618689:
                        default:
                           var0 ^= -48293368;
                           break label48;
                        case 1959880177:
                           var0 ^= 443616947;
                           break label48;
                     }
                  }

                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= 1095618863;
                  var41 |= var10005 | (var10002[var10001 + 2] & 255) << 8 | var10007;
                  var0 ^= -1713293987;
                  var10005 = (var0 | var2) ^ -1545899415 ^ a;
                  var0 ^= 502396652;
                  b[var10000] = var41 ^ var10005;
                  var10000 += 1;
                  var32 = var10001 + 4;
                  var10001 += 4;
                  var41 = var10002.length;
                  var0 ^= 1752132356;
               } while (var32 < var41);

               var0 ^= 82007303;
               SHIFT_CLICK = new AutoFillMove();
               PICKUP_ALL = new AutoFillMove();
               return;
            case 939832126:
               var0 ^= var1 ^ -521639405;
               var1 = var2 ^ -578632817;
         }
      }
   }
}
