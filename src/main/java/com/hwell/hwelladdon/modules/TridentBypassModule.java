package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import com.hwell.hwelladdon.HwellAddon;
import java.lang.invoke.MethodHandles;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;

public class TridentBypassModule extends Module {
   public static final int c = StringDecrypt.c(MethodHandles.lookup().lookupClass(), com.hwell.hwelladdon.modules.TridentBypassModule.e ^ 2038286507);
   private final SettingGroup a;
   private static final int[] d;
   public final Setting<Double> b;
   private static final int e = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 2058745149);

   public static e b() {
      int var0 = c & 1415737646 ^ e ^ -1026010399;
      return (e)Modules.get().get(e.class);
   }

   private static int f(int var0, int var1) {
      int var4 = 1978901374;
      int var3 = e ^ -909302839;
      int var2 = d[var0 ^ (var3 | var4) ^ -1379445110] ^ var1 ^ var0;
      var2 += (var3 | var4) ^ -134231445;
      var2 -= (var3 | var4) ^ -134226989;
      var2 ^= (var3 | var4) ^ -134258385;
      var2 -= (var3 | var4) ^ -134240771;
      var2 += (var3 | var4) ^ -134256489;
      var2 -= (var3 | var4) ^ -134272414;
      var2 += (var3 | var4) ^ -134282144;
      var2 += (var3 | var4) ^ -134280898;
      var2 ^= (var3 | var4) ^ -134265746;
      return var2 ^ (var3 | var4) ^ -134275848;
   }

   static {
      int var8 = -1958230091;
      int var7 = 0;
      int var6 = e ^ 1975643460;
      var7 = var8 ^ -555036848;

      while (true) {
         switch (var7) {
            case -1008102742:
               var6 ^= var7 ^ 979439831;
               var7 = var8 ^ 1546136198;
               break;
            case -680530637:
               int var2 = (var6 | var7 ^ 1546136198) ^ var7 ^ -135564480 ^ c;
               var6 ^= -200773740;
               byte[] var0 = "\u0097\u0016\u0015ñüü¢\u0011ã®ý\u000b@\u008b\u0086«EE\u0081t±¸\u008dNMÙ\u001d\u008dÊV.\u007fZ\u001fÿ÷>Z\u000b\u008f"
                  .getBytes("ISO-8859-1");
               var6 ^= -1049164569;
               int var1 = var0.length / 4;
               var7 = var8 ^ 1522765503;

               while (true) {
                  switch (var7) {
                     case -1835519385:
                        byte var3 = 0;
                        var6 ^= -1557133543;
                        int var4 = 0;

                        label57:
                        while (true) {
                           var6 ^= -541720500;
                           int var5 = (var0[var3] & ((var6 | var8) ^ -279972022)) << ((var6 | var8) ^ -279971923)
                              | (var0[var3 + 1] & ((var6 | var8) ^ -279972022)) << ((var6 | var8) ^ -279971931)
                              | (var0[var3 + 2] & ((var6 | var8) ^ -279972022)) << ((var6 | var8) ^ -279971907)
                              | var0[var3 + 3] & ((var6 | var8) ^ -279972022);
                           var7 = var8 ^ -1417505099;

                           while (true) {
                              switch (var7) {
                                 case -1444110883:
                                    var6 ^= var7 ^ -604553996;
                                    var7 = var8 ^ -1394284369;
                                    break;
                                 case 93055358:
                                    return;
                                 case 549802240:
                                    var6 ^= var7 ^ -1922502555;
                                    var7 = var8 ^ -653333893;
                                    break;
                                 case 665005850:
                                    var3 += 4;
                                    if (++var4 < var1) {
                                       continue label57;
                                    }

                                    var7 = var8 ^ -450826517;
                                    break;
                                 case 1380527566:
                                    var5 ^= var2;
                                    d[var4] = var5;
                                    var7 = var8 ^ 581655144;
                                    break;
                                 case 1852254558:
                                    var6 ^= var7 ^ 1424841195;
                                    var7 = var8 ^ -1899221301;
                              }
                           }
                        }
                     case -779859702:
                        var6 ^= var7 ^ 318931727;
                        var7 = var8 ^ 2129946568;
                        break;
                     case -694511179:
                        var6 ^= var7 ^ -1417666537;
                        var7 = var8 ^ 434107858;
                        break;
                     case -172777347:
                        d = new int[var1];
                        var7 = var8 ^ 1574788608;
                  }
               }
            case 1437403365:
               var7 = var8 ^ 1219384607;
         }
      }
   }

   public void onActivate() {
      int var1 = c & 1465578866 ^ e ^ -516288962;
      HwellAddon.sendJoinMessage(this.mc.field_1724);
   }

   public TridentBypassModule() {
      int var1 = c & -1732356686 ^ e ^ -2075754005;
      super(
         HwellAddon.HWELLADDON_CUSTOM,
         "trident bypass",
         "Spam trident nhanh hơn bằng cách giảm thời gian charge."
      );
      this.a = this.settings.getDefaultGroup();
      this.b = this.a
         .add(
            ((Builder)((Builder)new Builder().name("scale"))
                  .description(
                     "Multiplier on the charge time a trident needs before it can be thrown."
                  ))
               .defaultValue(0.4)
               .range(0.0, 1.0)
               .sliderRange(0.0, 1.0)
               .build()
         );
   }
}
