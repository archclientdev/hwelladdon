package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import java.lang.invoke.MethodHandles;

public enum KillAuraPriority {
   LowestArmor,
   HighestArmor,
   LowestHealth,
   ClosestAngle,
   ClosestDistance;

   private static final int[] b;
   public static final int a = StringDecrypt.c(MethodHandles.lookup().lookupClass(), t.c ^ -1462590935);
   // $VF: synthetic field
   private static final t[] I1ll11ll1;
   private static final int c = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 1975872737);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var8 = 1576420733;
      int var7 = 0;
      int var6 = c ^ 883241283;
      var7 = var8 ^ -682331548;

      while (true) {
         switch (var7) {
            case -1969080551:
               var7 = var8 ^ 1611867424;
               break;
            case 1038442589:
               var6 ^= var7 ^ -526889593;
               var7 = var8 ^ 876628070;
               break;
            case 1773538587:
               int var2 = (var6 | var7 ^ 876628070) ^ var7 ^ -1235858514 ^ a;
               var6 ^= 1072792973;
               byte[] var0 = "\u009d\u0081\u007fË\u001fE\u0001õ\u0000µ\u0093¢Þ\u008f\u0014]Dª@:TýUÅuþ\u0096\r\u000e¥*M¶=71Ø1ýx&yéS\u0015äUFÌq~ÛHnØ\u00147~C\u0095}µ\u0000t0\u0090ï\bTz]i9Òv×óV4??>¡?\b&^\u0089XËäF\u0099Hr\u009ar}\u0091\u009d8~´ñ=úKÖMÑµ6¸\u007fSG£\u008cp\u0003]\u00986ÐÀ\u0082\u0092ôÌ\f¯Ø\u0081è\u0082¡Âöl$cÕ5ããe\u0019rÜ{9ó"
                  .getBytes("ISO-8859-1");
               var6 ^= 1298222751;
               int var1 = var0.length / 4;
               var7 = var8 ^ -705551938;

               while (true) {
                  switch (var7) {
                     case -2078927985:
                        byte var3 = 0;
                        var6 ^= 775891744;
                        int var4 = 0;

                        label57:
                        while (true) {
                           var6 ^= 215036623;
                           int var5 = (var0[var3] & ((var6 | var8) ^ 2146948482)) << ((var6 | var8) ^ 2146948453)
                              | (var0[var3 + 1] & ((var6 | var8) ^ 2146948482)) << ((var6 | var8) ^ 2146948461)
                              | (var0[var3 + 2] & ((var6 | var8) ^ 2146948482)) << ((var6 | var8) ^ 2146948469)
                              | var0[var3 + 3] & ((var6 | var8) ^ 2146948482);
                           var7 = var8 ^ 8845950;

                           while (true) {
                              switch (var7) {
                                 case -1855174305:
                                    LowestHealth = new KillAuraPriority();
                                    ClosestDistance = new KillAuraPriority();
                                    ClosestAngle = new KillAuraPriority();
                                    LowestArmor = new KillAuraPriority();
                                    HighestArmor = new KillAuraPriority();
                                    return;
                                 case 70062286:
                                    var6 ^= var7 ^ 1121754613;
                                    var7 = var8 ^ 1518016060;
                                    break;
                                 case 126702401:
                                    var3 += 4;
                                    if (++var4 < var1) {
                                       continue label57;
                                    }

                                    var7 = var8 ^ 1882654620;
                                    break;
                                 case 767640289:
                                    var6 ^= var7 ^ -614828914;
                                    var7 = var8 ^ -862319582;
                                    break;
                                 case 1567670019:
                                    var6 ^= var7 ^ 391119095;
                                    var7 = var8 ^ 964666279;
                                    break;
                                 case 1686759130:
                                    var5 ^= var2;
                                    b[var4] = var5;
                                    var7 = var8 ^ 1507546547;
                              }
                           }
                        }
                     case -2012977981:
                        var6 ^= var7 ^ -305222272;
                        var7 = var8 ^ 599521459;
                        break;
                     case 1378389713:
                        var6 ^= var7 ^ -1344188953;
                        var7 = var8 ^ -639609102;
                        break;
                     case 2119024078:
                        b = new int[var1];
                        var7 = var8 ^ 266259372;
                  }
               }
         }
      }
   }

   private static int j(int var0, int var1) {
      int var4 = 97309298;
      int var3 = c ^ 1413507947;
      int var2 = b[var0 ^ (var3 | var4) ^ 907838931] ^ var1 ^ var0;
      var2 += (var3 | var4) ^ 1473176948;
      var2 += (var3 | var4) ^ 1473182906;
      var2 += (var3 | var4) ^ 1473151012;
      var2 ^= (var3 | var4) ^ 1473138851;
      var2 ^= (var3 | var4) ^ 1473160042;
      var2 += (var3 | var4) ^ 1473122174;
      return var2 ^ (var3 | var4) ^ 1473128875;
   }

   private KillAuraPriority() {
      int var3 = a & -1762921492 ^ c ^ 1503163200;
      super(var1, var2);
   }
}
