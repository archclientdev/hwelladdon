package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import java.lang.invoke.MethodHandles;

public enum AutoSellMode {
   Pick,
   None,
   Silent;

   // $VF: synthetic field
   private static final C[] lI1l1ll1Il;
   public static final int a = StringDecrypt.c(MethodHandles.lookup().lookupClass(), C.c ^ -1191129789);
   private static final int[] b;
   private static final int c = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), -2308023);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var2 = 167126097;
      int var1 = 0;
      int var0 = c ^ -1833762914;
      var1 = var2 ^ 395938471;

      while (true) {
         switch (var1) {
            case 510635766:
               var1 = var2 ^ 1105761245;
               break;
            case 1083768507:
               byte var10000 = 0;

               label44:
               while (true) {
                  switch (var0) {
                     case 655155409:
                     default:
                        var0 ^= -623903352;
                        break label44;
                     case 684778400:
                        var0 ^= -22276020;
                        break;
                     case 1660692481:
                        var0 ^= 759318428;
                        break label44;
                  }
               }

               b = new int[(var0 | var2) ^ 1342074830];
               var0 ^= -2134698273;
               byte var10001 = 0;
               byte[] var10002 = "\u008b\u008fsÓ\u0010ÔDzG©\u0007vÒB$U\fRF³[k\u008dí\u0000G/*Ø-ñT\u001eâz-ûùà\u0086f\u009fº\u0011ÈÝ\u001aº+\u001c;ºå«pÓ\u009e\u00138\u0098òãéÌ\u007f\n\u0083l¨\u0010RÎls||"
                  .getBytes("ISO-8859-1");

               int var32;
               int var41;
               do {
                  var0 ^= -1304343721;
                  var0 ^= -1885363387;
                  var41 = (var10002[var10001] & 255) << 24;
                  var0 ^= 1505556717;
                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= -1654918638;
                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= -398713798;
                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= -869196408;
                  var41 |= var10005 | var10006 | var10007;
                  var0 ^= -1153843015;
                  var10005 = (var0 | var2) ^ -442048123 ^ a;
                  var0 ^= -1723730537;
                  b[var10000] = var41 ^ var10005;
                  var10000 += 1;
                  var32 = var10001 + 4;
                  var10001 += 4;
                  var41 = var10002.length;
                  var0 ^= -11741583;
               } while (var32 < var41);

               var0 ^= 1575905688;
               None = new AutoSellMode();
               Pick = new AutoSellMode();
               Silent = new AutoSellMode();
               return;
            case 1209972620:
               var0 ^= var1 ^ -2101835253;
               var1 = var2 ^ 1232001770;
         }
      }
   }

   private AutoSellMode() {
      int var3 = a & 455336446 ^ c ^ 1984784220;
      super(var1, var2);
   }

   private static int f(int var0, int var1) {
      int var4 = 1185234004;
      int var3 = c ^ -2056642402;
      int var2 = b[var0 ^ (var3 | var4) ^ -1951869522] ^ var1 ^ var0;
      var2 += (var3 | var4) ^ -5792353;
      var2 -= (var3 | var4) ^ -5825915;
      var2 ^= (var3 | var4) ^ -5825115;
      var2 -= (var3 | var4) ^ -5816932;
      var2 ^= (var3 | var4) ^ -5812990;
      var2 += (var3 | var4) ^ -5824096;
      return var2 ^ (var3 | var4) ^ -5789731;
   }
}
