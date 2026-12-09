package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import java.lang.invoke.MethodHandles;

public enum AutoSellMove {
   PICKUP_ALL,
   SHIFT_CLICK;

   private static final int[] b;
   public static final int a = StringDecrypt.c(MethodHandles.lookup().lookupClass(), d.c ^ 1507408445);
   private static final int c = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), -378822849);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var2 = 187080181;
      int var1 = 0;
      int var0 = c ^ 440265484;
      var1 = var2 ^ -490235010;

      while (true) {
         switch (var1) {
            case -1911952887:
               byte var10000 = 0;
               byte var10001 = 0;

               label72:
               while (true) {
                  switch (var0) {
                     case -682890662:
                     default:
                        var0 ^= 1395911989;
                        break label72;
                     case -562743139:
                        var0 ^= 732105700;
                        break;
                     case 765186475:
                        var0 ^= -972542637;
                        break label72;
                  }
               }

               b = new int[(var0 | var2) ^ -1887526934];

               label67:
               while (true) {
                  switch (var0) {
                     case -2072508561:
                        var0 ^= -234119898;
                        break label67;
                     case -1052220540:
                     default:
                        var0 ^= 1439106248;
                        break;
                     case -1049673101:
                        var0 ^= 2141299938;
                        break label67;
                  }
               }

               byte[] var10002 = "S7ßãS¨\u0004£±½N2A¢{L`\u0019-\u0000\nY\u009a\u0084ÕßLð\u0091\u0019\u0011\u0097{\u0092\u001b¡/\r¸Ó\u001c9\u0089o§-\u0013*E\u001dñv»aAú\u009eh\u0019'\u0093$P\u001fró\u0016Ïî\u001d\u0006´é\u001f\u001e³N\u009ft½Ù\u0095\u0099¦"
                  .getBytes("ISO-8859-1");

               int var32;
               int var41;
               do {
                  var0 ^= -368321096;
                  var0 ^= -715267671;
                  var41 = (var10002[var10001] & 255) << 24;
                  var0 ^= 442030137;
                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= -1861460845;
                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= 526451474;
                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= -1072199276;
                  var41 |= var10005 | var10006 | var10007;
                  var0 ^= -651968074;
                  var10005 = (var0 | var2) ^ 143683283 ^ a;
                  var0 ^= -1661648212;
                  b[var10000] = var41 ^ var10005;
                  var10000 += 1;
                  var32 = var10001 + 4;
                  var10001 += 4;
                  var41 = var10002.length;
                  var0 ^= 782414119;
               } while (var32 < var41);

               var0 ^= 1797651170;
               SHIFT_CLICK = new AutoSellMove();
               PICKUP_ALL = new AutoSellMove();
               return;
            case -1503290381:
               switch (var0) {
                  case -1296501123:
                     var1 = var2 ^ 1600091894;
                     continue;
                  case -25228806:
                  default:
                     var1 = var2 ^ -835768103;
                     continue;
                  case 1135131550:
                     var1 = var2 ^ -1141833942;
                     continue;
               }
            case -1328127265:
               var0 ^= var1 ^ 607466267;
               break;
            case -989221588:
               var0 ^= var1 ^ -327896809;
               break;
            case -371128693:
               var1 = var2 ^ 372434864;
               continue;
            case 323743252:
               var1 = var2 ^ -2060486660;
               continue;
            case 1417276163:
               var0 ^= var1 ^ 1907703871;
            case 487881285:
               var1 = var2 ^ -1388116474;
            default:
               continue;
         }

         var1 = var2 ^ 409826273;
      }
   }

   private static int f(int var0, int var1) {
      int var4 = 459059632;
      int var3 = c ^ -921046343;
      int var2 = b[var0 ^ (var3 | var4) ^ -1425396838] ^ var1 ^ var0;
      var2 -= (var3 | var4) ^ -1680046029;
      var2 += (var3 | var4) ^ -1680021731;
      var2 -= (var3 | var4) ^ -1680042871;
      var2 ^= (var3 | var4) ^ -1680050228;
      var2 -= (var3 | var4) ^ -1680070921;
      var2 -= (var3 | var4) ^ -1680051567;
      var2 -= (var3 | var4) ^ -1680023860;
      var2 += (var3 | var4) ^ -1680043878;
      var2 += (var3 | var4) ^ -1680024965;
      return var2 + ((var3 | var4) ^ -1680071617);
   }

   private AutoSellMove() {
      int var3 = a & 577633903 ^ c ^ 476606146;
      super(var1, var2);
   }
}
