package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import java.lang.invoke.MethodHandles;

public enum AntiVoidMode {
   Visible,
   Grim;

   private static final int[] b;
   public static final int a = StringDecrypt.c(MethodHandles.lookup().lookupClass(), com.hwell.hwelladdon.modules.AntiVoidMode.c ^ 1256218693);
   private static final int c = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), -1836154165);

   private AntiVoidMode() {
      int var3 = a & 1886535448 ^ c ^ -2049966669;
      super(var1, var2);
   }

   private static int d(int var0, int var1) {
      int var4 = -1440936193;
      int var3 = c ^ -1835877520;
      int var2 = b[var0 ^ (var3 | var4) ^ -1824196676] ^ var1 ^ var0;
      var2 ^= (var3 | var4) ^ -1348496466;
      var2 += (var3 | var4) ^ -1348470279;
      var2 -= (var3 | var4) ^ -1348520237;
      var2 ^= (var3 | var4) ^ -1348482060;
      var2 ^= (var3 | var4) ^ -1348469302;
      var2 ^= (var3 | var4) ^ -1348513666;
      var2 -= (var3 | var4) ^ -1348521860;
      var2 += (var3 | var4) ^ -1348484966;
      var2 ^= (var3 | var4) ^ -1348496009;
      return var2 + ((var3 | var4) ^ -1348518830);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var8 = -1398260232;
      int var7 = 0;
      int var6 = c ^ 1235374866;
      var7 = var8 ^ 2017513623;

      while (true) {
         switch (var7) {
            case -722932369:
               var7 = var8 ^ -705149450;
               break;
            case 133180855:
               int var2 = (var6 | var7 ^ -1420292017) ^ var7 ^ 1086382455 ^ a;
               var6 ^= 2024351988;
               byte[] var0 = "Ç\u0081þNr¨!\u008eY\u0017¸\u0083»\u00801Ê<üt\u001aÈ§pÉÐ\u0016T\u0082\u009bãP Qe ë".getBytes("ISO-8859-1");
               var6 ^= -1860701338;
               int var1 = var0.length / 4;
               var7 = var8 ^ 1263744408;

               while (true) {
                  switch (var7) {
                     case -1616188895:
                        byte var3 = 0;
                        var6 ^= 1437750312;
                        int var4 = 0;

                        label53:
                        while (true) {
                           var6 ^= -1360385630;
                           int var5 = (var0[var3] & ((var6 | var8) ^ -1096139519)) << ((var6 | var8) ^ -1096139290)
                              | (var0[var3 + 1] & ((var6 | var8) ^ -1096139519)) << ((var6 | var8) ^ -1096139282)
                              | (var0[var3 + 2] & ((var6 | var8) ^ -1096139519)) << ((var6 | var8) ^ -1096139274)
                              | var0[var3 + 3] & ((var6 | var8) ^ -1096139519);
                           var7 = var8 ^ -1784865771;

                           while (true) {
                              switch (var7) {
                                 case -1067792496:
                                    var5 ^= var2;
                                    b[var4] = var5;
                                    var7 = var8 ^ -1715969237;
                                    break;
                                 case 109410539:
                                    var3 += 4;
                                    if (++var4 < var1) {
                                       continue label53;
                                    }

                                    var7 = var8 ^ -350320193;
                                    break;
                                 case 890265299:
                                    var6 ^= var7 ^ -1763115345;
                                    var7 = var8 ^ -1439873773;
                                    break;
                                 case 949814031:
                                    Grim = new AntiVoidMode();
                                    Visible = new AntiVoidMode();
                                    return;
                                 case 959783405:
                                    var6 ^= var7 ^ 875014195;
                                    var7 = var8 ^ 1827863144;
                                    break;
                                 case 1203156039:
                                    var6 ^= var7 ^ -407557675;
                                    var7 = var8 ^ -1808449801;
                              }
                           }
                        }
                     case -999038335:
                        b = new int[var1];
                        var7 = var8 ^ -2004297333;
                        break;
                     case -402978720:
                        var6 ^= var7 ^ 2005674673;
                        var7 = var8 ^ 1759240057;
                        break;
                     case 606135411:
                        var6 ^= var7 ^ 711631015;
                        var7 = var8 ^ 855824345;
                  }
               }
            case 2035316750:
               var6 ^= var7 ^ -1749124446;
               var7 = var8 ^ -1420292017;
         }
      }
   }
}
