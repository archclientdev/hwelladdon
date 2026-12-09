package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import java.lang.invoke.MethodHandles;

public enum InvClickMode {
   PICKUP,
   QUICK_MOVE;

   public static final int a = StringDecrypt.c(MethodHandles.lookup().lookupClass(), E.c ^ 706574315);
   private static final int[] b;
   private static final int c = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), -893424128);

   private static int f(int var0, int var1) {
      int var4 = -954476493;
      int var3 = c ^ -1374097935;
      int var2 = b[var0 ^ (var3 | var4) ^ 968884012] ^ var1 ^ var0;
      var2 -= (var3 | var4) ^ -543216190;
      var2 -= (var3 | var4) ^ -543223558;
      var2 -= (var3 | var4) ^ -543188926;
      var2 -= (var3 | var4) ^ -543171118;
      var2 += (var3 | var4) ^ -543198150;
      var2 -= (var3 | var4) ^ -543167484;
      return var2 + ((var3 | var4) ^ -543200221);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var2 = 1057286088;
      int var1 = 0;
      int var0 = c ^ 580190444;
      var1 = var2 ^ 1667898209;

      while (true) {
         switch (var1) {
            case -1811425703:
               var0 ^= var1 ^ -856795339;
               var1 = var2 ^ -1706384420;
               break;
            case -1521597420:
               byte var10000 = 0;
               byte var10001 = 0;
               var0 ^= 23463975;
               b = new int[(var0 | var2) ^ -1081147402];
               var0 ^= 888325834;
               byte[] var10002 = "úÛS=ï\u009eTtÜ\u0086f\u0081\u00891Ê\u0085rW^'k\u009d¨ó`í®\u0018\u008b5\u001b_-£Ç\u0094òð\u009br\u008aÝ'\u0013ägëúÌ>b\u0081÷\u009ez="
                  .getBytes("ISO-8859-1");

               int var32;
               label44:
               do {
                  var0 ^= 260465252;
                  var0 ^= -1176086311;
                  int var34 = (var10002[var10001] & 255) << 24;
                  var0 ^= -937853167;
                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= -127788362;
                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= 215366191;
                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= 1302941736;
                  var34 |= var10005 | var10006 | var10007;
                  var0 ^= -1429030240;
                  var10005 = (var0 | var2) ^ -1445950904 ^ a;
                  var0 ^= 1760366923;
                  b[var10000] = var34 ^ var10005;
                  var10000 += 1;
                  var32 = var10001 + 4;
                  var10001 += 4;

                  while (true) {
                     switch (var0) {
                        case -1121517364:
                           var0 ^= 89890550;
                           continue label44;
                        case 1098692592:
                           var0 ^= -1696587584;
                           continue label44;
                        case 2134251912:
                        default:
                           var0 ^= -1245930288;
                     }
                  }
               } while (var32 < var10002.length);

               var0 ^= -327225176;
               PICKUP = new InvClickMode();
               QUICK_MOVE = new InvClickMode();
               return;
            case 1550777513:
               var1 = var2 ^ -1425854063;
         }
      }
   }

   private InvClickMode() {
      int var3 = a & 6322071 ^ c ^ 525076159;
      super(var1, var2);
   }
}
