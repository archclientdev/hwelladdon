package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import java.lang.invoke.MethodHandles;

public enum DropFilter {
   Whitelist,
   Blacklist;

   private static final int[] b;
   public static final int a = StringDecrypt.c(MethodHandles.lookup().lookupClass(), p.c ^ -869532566);
   // $VF: synthetic field
   private static final p[] llI1lIl1lI;
   private static final int c = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), -950581586);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var8 = 2092928917;
      int var7 = 0;
      int var6 = c ^ -2018165692;
      var7 = var8 ^ 626705446;

      while (true) {
         switch (var7) {
            case -1878883833:
               int var2 = (var6 | var7 ^ -323154542) ^ var7 ^ -440925657 ^ a;
               var6 ^= -268668991;
               byte[] var0 = "\u0007\u001e\u0016\bÊ\u0090ù×\u008dÓ³¡\fÇ\u008e\u001aÔ\u0086Z\u0086¦y\u0087k\u00130®´Ö\u0097$l,¨\u008aMì²$i4Ü<.UPJ(&\u009d ¢W\u0098ëÑäÛIqL´ê\u0086\u000eõ<\u0004¡W½Ñ2õ\bëþð\u008b\u0017_!\u0084âùg\u0007\u0091"
                  .getBytes("ISO-8859-1");
               var6 ^= -1507544897;
               int var1 = var0.length / 4;
               var7 = var8 ^ -765403105;

               while (true) {
                  switch (var7) {
                     case -1590957498:
                        b = new int[var1];
                        var7 = var8 ^ 1070492141;
                        break;
                     case -1361088630:
                        var6 ^= var7 ^ 2051235337;
                        var7 = var8 ^ -577477165;
                        break;
                     case -511290041:
                        byte var3 = 0;
                        var6 ^= -567148112;
                        int var4 = 0;

                        label54:
                        while (true) {
                           var6 ^= 1918075509;
                           int var5 = (var0[var3] & ((var6 | var8) ^ 2092941128)) << ((var6 | var8) ^ 2092941231)
                              | (var0[var3 + 1] & ((var6 | var8) ^ 2092941128)) << ((var6 | var8) ^ 2092941223)
                              | (var0[var3 + 2] & ((var6 | var8) ^ 2092941128)) << ((var6 | var8) ^ 2092941247)
                              | var0[var3 + 3] & ((var6 | var8) ^ 2092941128);
                           var7 = var8 ^ 1279773080;

                           while (true) {
                              switch (var7) {
                                 case -2113650933:
                                    var3 += 4;
                                    if (++var4 < var1) {
                                       continue label54;
                                    }

                                    var7 = var8 ^ -1531518513;
                                    break;
                                 case -1891654769:
                                    var5 ^= var2;
                                    b[var4] = var5;
                                    var7 = var8 ^ 1288499647;
                                    break;
                                 case -670470566:
                                    var6 ^= var7 ^ -1976970920;
                                    var7 = var8 ^ 1656255491;
                                    break;
                                 case 503839638:
                                    Whitelist = new DropFilter();
                                    Blacklist = new DropFilter();
                                    return;
                                 case 812875306:
                                    var6 ^= var7 ^ 1404854265;
                                    var7 = var8 ^ -21253986;
                                    break;
                                 case 821577229:
                                    var6 ^= var7 ^ 560260523;
                                    var7 = var8 ^ -209703910;
                              }
                           }
                        }
                     case 1131538040:
                        var6 ^= var7 ^ -1964877519;
                        var7 = var8 ^ -1657152814;
                  }
               }
            case -481211515:
               var6 ^= var7 ^ 761838889;
               var7 = var8 ^ -323154542;
               break;
            case 1508199347:
               var7 = var8 ^ -1611742192;
         }
      }
   }

   private DropFilter() {
      int var3 = a & 57187289 ^ c ^ -2138953046;
      super(var1, var2);
   }

   private static int f(int var0, int var1) {
      int var4 = -1246990169;
      int var3 = c ^ -386126087;
      int var2 = b[var0 ^ (var3 | var4) ^ -2071767642] ^ var1 ^ var0;
      var2 ^= (var3 | var4) ^ -169044578;
      var2 += (var3 | var4) ^ -169024789;
      var2 ^= (var3 | var4) ^ -169027295;
      var2 += (var3 | var4) ^ -169021486;
      var2 += (var3 | var4) ^ -169029170;
      var2 += (var3 | var4) ^ -169057725;
      return var2 + ((var3 | var4) ^ -169020396);
   }
}
