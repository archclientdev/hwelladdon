package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import java.lang.invoke.MethodHandles;

public enum PearlMode {
   SWAP_THROW,
   THROW,
   FINISH,
   SWAP_BACK,
   IDLE;

   private static final int[] b;
   public static final int a = StringDecrypt.c(MethodHandles.lookup().lookupClass(), com.hwell.hwelladdon.modules.PearlMode.c ^ 954545605);
   // $VF: synthetic field
   private static final a[] l1IlllI;
   private static final int c = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 1179978933);

   private static int h(int var0, int var1) {
      int var4 = -1327354747;
      int var3 = c ^ -1012781259;
      int var2 = b[var0 ^ (var3 | var4) ^ 1012317254] ^ var1 ^ var0;
      var2 += (var3 | var4) ^ -34993725;
      var2 -= (var3 | var4) ^ -34955136;
      var2 += (var3 | var4) ^ -34936147;
      var2 += (var3 | var4) ^ -34969965;
      var2 ^= (var3 | var4) ^ -34940598;
      var2 ^= (var3 | var4) ^ -34962575;
      var2 -= (var3 | var4) ^ -34994229;
      var2 += (var3 | var4) ^ -34945603;
      return var2 ^ (var3 | var4) ^ -34994110;
   }

   private PearlMode() {
      int var3 = a & -1026656152 ^ c ^ -839616271;
      super(var1, var2);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var8 = 362624420;
      int var7 = 0;
      int var6 = c ^ 1506606253;
      var7 = var8 ^ 1676901419;

      while (true) {
         switch (var7) {
            case -1136784299:
               var6 ^= var7 ^ -559115030;
               var7 = var8 ^ 2048173721;
               break;
            case 1871287101:
               int var2 = (var6 | var7 ^ 2048173721) ^ var7 ^ 785748583 ^ a;
               var6 ^= 54670315;
               byte[] var0 = "ä6«ºG¤\u0089ä\u0093'\u008e5A:n\fx\u0097bÛL\u00adóWâ¸Én¥°\fÆk¸\u009c\bð8ÞÏ]qk\u001cwø?ØÁ}\u0087Øj°5Y\u009c¼ª'nåþÃ\u0016 W¹\u0005bHÎ\u009c\t\u008a\u00894#W_Qf³3ØmÐ[\u009cÉ«²ÜÂØr~\b¢\u0082\u001a$ï?\u008c-Tæ¿\\2F¥ú,è4æ\u0003\u0090"
                  .getBytes("ISO-8859-1");
               var6 ^= -682622083;
               int var1 = var0.length / 4;
               var7 = var8 ^ 1198826569;

               while (true) {
                  switch (var7) {
                     case -1150012648:
                        var6 ^= var7 ^ -1326739602;
                        var7 = var8 ^ 1039808366;
                        break;
                     case -471775832:
                        b = new int[var1];
                        var7 = var8 ^ -1360460100;
                        break;
                     case 677839562:
                        byte var3 = 0;
                        var6 ^= -1108755949;
                        int var4 = 0;

                        label55:
                        while (true) {
                           var6 ^= -256761838;
                           int var5 = (var0[var3] & ((var6 | var8) ^ -709003510)) << ((var6 | var8) ^ -709003283)
                              | (var0[var3 + 1] & ((var6 | var8) ^ -709003510)) << ((var6 | var8) ^ -709003291)
                              | (var0[var3 + 2] & ((var6 | var8) ^ -709003510)) << ((var6 | var8) ^ -709003267)
                              | var0[var3 + 3] & ((var6 | var8) ^ -709003510);
                           var7 = var8 ^ 734178687;

                           while (true) {
                              switch (var7) {
                                 case -2058239371:
                                    var6 ^= var7 ^ 1697908994;
                                    var7 = var8 ^ 778384110;
                                    break;
                                 case -1105187727:
                                    var6 ^= var7 ^ 247272447;
                                    var7 = var8 ^ 1572890219;
                                    break;
                                 case 638693204:
                                    var5 ^= var2;
                                    b[var4] = var5;
                                    var7 = var8 ^ -1865615407;
                                    break;
                                 case 1006110538:
                                    var3 += 4;
                                    if (++var4 < var1) {
                                       continue label55;
                                    }

                                    var7 = var8 ^ -1413670443;
                                    break;
                                 case 1046452443:
                                    var6 ^= var7 ^ 780694462;
                                    var7 = var8 ^ 864852720;
                                    break;
                                 case 1214075855:
                                    IDLE = new PearlMode();
                                    SWAP_THROW = new PearlMode();
                                    THROW = new PearlMode();
                                    SWAP_BACK = new PearlMode();
                                    FINISH = new PearlMode();
                                    return;
                              }
                           }
                        }
                     case 1391038957:
                        var6 ^= var7 ^ -1865249717;
                        var7 = var8 ^ -159617012;
                  }
               }
            case 1986939279:
               var7 = var8 ^ -1448920591;
         }
      }
   }
}
