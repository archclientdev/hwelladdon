package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import java.lang.invoke.MethodHandles;

public enum AutoBuyState {
   CONFIRM,
   SET_11,
   DECIDE,
   CLICK_ITEM,
   IDLE,
   WAIT_SHOP;

   public static final int a = StringDecrypt.c(MethodHandles.lookup().lookupClass(), f.c ^ -188750249);
   private static final int[] b;
   // $VF: synthetic field
   private static final f[] l1l11ll1Ill;
   private static final int c = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 1915206273);

   private AutoBuyState() {
      int var3 = a & -1288924484 ^ c ^ 517227581;
      super(var1, var2);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var2 = 1615920687;
      int var1 = 0;
      int var0 = c ^ -120633647;
      var1 = var2 ^ 882252633;

      while (true) {
         switch (var1) {
            case -1917981653:
               byte var10000 = 0;
               byte var10001 = 0;
               var0 ^= -1733702235;
               b = new int[(var0 | var2) ^ 1744109194];
               var0 ^= -1750918708;
               byte[] var10002 = "8\u000fK\u0084dð\u008a=\u001e\u007fTH¨d\u0007¯ÍÍä\u001aÍ\u000b!õðìl-ú\u0089 mz2<}«\u0006}¶Ò\u0096\u0017;\u0010Z]·§\bÔù^SÒ\u000b1>²{\u001fÈ·bÃ(\u0094y}/F^\u0089}\u009a\u009anD6\u009e\u001f\u0097ýãà¨+P\u0005¤\u0091¹µlß\u0012¬®\u001cÖÛî\u00889Ó\u0099Ï3kÃ¿\u0019j§T\u0082û®4jmFÔ\u0012\u0080ÙW\u008aÜq´\"\u00197\u0080S\u008bm}WþÐPØÇuÐ\u0019"
                  .getBytes("ISO-8859-1");

               int var32;
               int var41;
               do {
                  var0 ^= -125647346;
                  var0 ^= 1863733340;
                  var41 = (var10002[var10001] & 255) << 24;
                  var0 ^= -1263210228;
                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= -991005865;
                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= 390078475;

                  label45:
                  while (true) {
                     switch (var0) {
                        case -1420300307:
                        default:
                           var0 ^= 559793731;
                           break label45;
                        case 14255980:
                           var0 ^= -1530018309;
                           break label45;
                        case 59259268:
                           var0 ^= 259962654;
                     }
                  }

                  var41 |= var10005 | var10006 | var10002[var10001 + 3] & 255;
                  var0 ^= 1556801712;
                  var10005 = (var0 | var2) ^ -1803912615 ^ a;
                  var0 ^= -1378003419;
                  b[var10000] = var41 ^ var10005;
                  var10000 += 1;
                  var32 = var10001 + 4;
                  var10001 += 4;
                  var41 = var10002.length;
                  var0 ^= -1521201300;
               } while (var32 < var41);

               var0 ^= -1868999328;
               IDLE = new AutoBuyState();
               WAIT_SHOP = new AutoBuyState();
               CLICK_ITEM = new AutoBuyState();
               DECIDE = new AutoBuyState();
               SET_11 = new AutoBuyState();
               CONFIRM = new AutoBuyState();
               return;
            case 904639983:
               var0 ^= var1 ^ 1078471482;
               var1 = var2 ^ -302181884;
               break;
            case 1422321014:
               var1 = var2 ^ 1438337984;
         }
      }
   }

   private static int h(int var0, int var1) {
      int var4 = 639623867;
      int var3 = c ^ 967979685;
      int var2 = b[var0 ^ (var3 | var4) ^ -406040209] ^ var1 ^ var0;
      var2 -= (var3 | var4) ^ 1872726604;
      var2 += (var3 | var4) ^ 1872751612;
      var2 += (var3 | var4) ^ 1872744226;
      var2 -= (var3 | var4) ^ 1872735540;
      var2 ^= (var3 | var4) ^ 1872720048;
      return var2 ^ (var3 | var4) ^ 1872744541;
   }
}
