package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import com.hwell.hwelladdon.HwellAddon;
import java.lang.invoke.MethodHandles;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.KeybindSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1268;
import net.minecraft.class_1802;
import net.minecraft.class_2868;

public class KeyPearlModule extends Module {
   private boolean a;
   private final SettingGroup b;
   private final Setting<Integer> c;
   public static final int j = StringDecrypt.c(MethodHandles.lookup().lookupClass(), com.hwell.hwelladdon.modules.KeyPearlModule.l ^ 1512375930);
   private final Setting<Keybind> d;
   private int e;
   private final Setting<Boolean> f;
   private int g;
   private static final int[] k;
   private a h;
   private final Setting<Boolean> i;
   private static final int l = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), -1785232332);

   static {
      int var8 = 408271977;
      int var7 = 0;
      int var6 = l ^ 1131479036;
      var7 = var8 ^ -202130250;

      while (true) {
         switch (var7) {
            case -341442337:
               var7 = var8 ^ 1510141197;
               break;
            case 1113018724:
               var6 ^= var7 ^ 2069231775;
               var7 = var8 ^ 1543574045;
               break;
            case 1146400372:
               int var2 = (var6 | var7 ^ 1543574045) ^ var7 ^ 392729405 ^ j;
               var6 ^= 438258102;
               byte[] var0 = "|2\u0095ò·Q+\u0088À]q8ª\t\u008b~²3<'|8¯n\u0090e3È\u0096'nù8`Ú!\u0011ñ\b®SY\u008c,\u0097Y\u0004Èá±\u008a/\u0096Ó®únîÿ\u0011°Ü¯\u0083\u0013É\u0082aEò\u009b\u0012 4\u0086âaiá%²\u0004ãúÀA\u009c¬ïØ\u0015ïX\u0085\u001aVÎ{Æ¢Z\u0082\u0011Ú\u001d\f\u000b©»_\u0006êlúù\u0090a]\f\u0097_þÔ\f\u0094\u009eÓ·nøé\u0015¸¥K\u008fï\u0082ù\u0089V<\nÿ$ð\bB\u000e).«ìú\u0082Y]\u0080\u0011'4G±µëbj\\,Ý\u0013\u0095!V`p?*A¡Þ;ã\u0087ÉçÒQäÕÿgÐ·ýúÁÙ¸\u009aî\u008c\u0006\u008bì\u0080vrª8 A|äÉæ4þÊá},Êë\u001c \u00115»¸\u0099\u008e*ë°¶\u0010\nrY«eÓóï\b\u0094=»,\u000e¸~UdxEbø\u0086× \u0019á\u001cÑh\f\u009e\u009dy\u0097\u009cô\n¹_GKÉV£\n>uPø\u001bËõ\u0090["
                  .getBytes("ISO-8859-1");
               var7 = var8 ^ -716469092;

               while (true) {
                  switch (var7) {
                     case -2020508516:
                        switch (var6) {
                           case -850522790:
                           default:
                              var7 = var8 ^ -664905164;
                              continue;
                           case -561255495:
                              var7 = var8 ^ 241966910;
                              continue;
                           case 1283359602:
                              var7 = var8 ^ 251059476;
                              continue;
                        }
                     case -1072961955:
                        var6 ^= var7 ^ -1699420992;
                     case -853659403:
                        var7 = var8 ^ -1614495499;
                        continue;
                     case -480629757:
                        var7 = var8 ^ -200690446;
                        continue;
                     case -329512805:
                        int var1 = var0.length / 4;
                        var7 = var8 ^ -1813282333;

                        while (true) {
                           switch (var7) {
                              case -1950466678:
                                 var6 ^= var7 ^ 2037602436;
                                 var7 = var8 ^ -1568072350;
                                 break;
                              case -1327756634:
                                 byte var3 = 0;
                                 var6 ^= 43095905;
                                 int var4 = 0;

                                 label71:
                                 while (true) {
                                    var6 ^= 259784505;
                                    int var5 = (var0[var3] & ((var6 | var8) ^ 997588102)) << ((var6 | var8) ^ 997588065)
                                       | (var0[var3 + 1] & ((var6 | var8) ^ 997588102)) << ((var6 | var8) ^ 997588073)
                                       | (var0[var3 + 2] & ((var6 | var8) ^ 997588102)) << ((var6 | var8) ^ 997588081)
                                       | var0[var3 + 3] & ((var6 | var8) ^ 997588102);
                                    var7 = var8 ^ -628296501;

                                    while (true) {
                                       switch (var7) {
                                          case -1025947486:
                                             var6 ^= var7 ^ -940187966;
                                             var7 = var8 ^ -550470151;
                                             break;
                                          case -949632624:
                                             var5 ^= var2;
                                             k[var4] = var5;
                                             var7 = var8 ^ -125014176;
                                             break;
                                          case -822686644:
                                             return;
                                          case -522595575:
                                             var6 ^= var7 ^ -359744944;
                                             var7 = var8 ^ 1891116343;
                                             break;
                                          case 287053639:
                                             var6 ^= var7 ^ -998296791;
                                             var7 = var8 ^ -693931995;
                                             break;
                                          case 1760401758:
                                             var3 += 4;
                                             if (++var4 < var1) {
                                                continue label71;
                                             }

                                             var7 = var8 ^ 155822894;
                                       }
                                    }
                                 }
                              case -1159945973:
                                 k = new int[var1];
                                 var7 = var8 ^ 1681274774;
                                 break;
                              case 2086898687:
                                 var6 ^= var7 ^ 499146742;
                                 var7 = var8 ^ -1467369777;
                           }
                        }
                     case 372876119:
                        var6 ^= var7 ^ 1834177992;
                        break;
                     case 379806077:
                        var6 ^= var7 ^ 1828702440;
                        break;
                     default:
                        continue;
                  }

                  var7 = var8 ^ -82866070;
               }
         }
      }
   }

   private static int j(int var0, int var1) {
      int var4 = -656363235;
      int var3 = l ^ 836228865;
      int var2 = k[var0 ^ (var3 | var4) ^ -1880764850] ^ var1 ^ var0;
      var2 += (var3 | var4) ^ -537799410;
      var2 ^= (var3 | var4) ^ -537818531;
      var2 ^= (var3 | var4) ^ -537841845;
      var2 += (var3 | var4) ^ -537813802;
      var2 -= (var3 | var4) ^ -537824689;
      var2 += (var3 | var4) ^ -537792452;
      var2 -= (var3 | var4) ^ -537841069;
      var2 += (var3 | var4) ^ -537840355;
      var2 ^= (var3 | var4) ^ -537851397;
      return var2 + ((var3 | var4) ^ -537800405);
   }

   public void onActivate() {
      int var3 = -1289940191;
      int var1 = j & -1289940191 ^ l ^ -1839733475;
      int var2 = (var1 | var3) ^ -752591281;
      HwellAddon.sendJoinMessage(this.mc.field_1724);
      this.h = com.hwell.hwelladdon.modules.PearlMode.IDLE;
      this.e = -(
         j((var2 | var3) ^ -1349967320, (var1 | var3) ^ (var2 | var3) ^ -114569539) - j((var2 | var3) ^ -1349967319, (var1 | var3) ^ (var2 | var3) ^ 843608262)
      );
      this.g = (
            j((var2 | var3) ^ -1349967318, (var1 | var3) ^ (var2 | var3) ^ -1269429718)
               ^ j((var2 | var3) ^ -1349967317, (var1 | var3) ^ (var2 | var3) ^ -120195499)
         )
         + j((var2 | var3) ^ -1349967316, (var1 | var3) ^ (var2 | var3) ^ -1834461580);
      this.a = (boolean)(j((var2 | var3) ^ -1349967315, (var1 | var3) ^ (var2 | var3) ^ -1710184783)
            - j((var2 | var3) ^ -1349967314, (var1 | var3) ^ (var2 | var3) ^ 369454010)
         ^ j((var2 | var3) ^ -1349967313, (var1 | var3) ^ (var2 | var3) ^ -262999150));
   }

   public void onDeactivate() {
      int var3 = -1431096364;
      int var1 = j & -1431096364 ^ l ^ -1582265183;
      int var2 = (var1 | var3) ^ -1655373939;
      this.h = com.hwell.hwelladdon.modules.PearlMode.IDLE;
      this.e = j((var2 | var3) ^ -89666897, (var1 | var3) ^ (var2 | var3) ^ 1296201931)
         ^ j((var2 | var3) ^ -89666898, (var1 | var3) ^ (var2 | var3) ^ 775731138)
         ^ j((var2 | var3) ^ -89666899, (var1 | var3) ^ (var2 | var3) ^ -1251543184);
      this.g = j((var2 | var3) ^ -89666900, (var1 | var3) ^ (var2 | var3) ^ -993058888)
         - j((var2 | var3) ^ -89666901, (var1 | var3) ^ (var2 | var3) ^ 1945509641)
         - j((var2 | var3) ^ -89666902, (var1 | var3) ^ (var2 | var3) ^ -89252520);
      this.a = (boolean)(-(
         j((var2 | var3) ^ -89666903, (var1 | var3) ^ (var2 | var3) ^ 2074366521) - j((var2 | var3) ^ -89666904, (var1 | var3) ^ (var2 | var3) ^ -1516895574)
      ));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @EventHandler
   private void f(Post var1) {
      int var20 = -919616047;
      int var19 = 634185528;
      int var18 = -23560360;
      int var17 = -822013252;
      int var16 = -90151933;
      int var15 = -483038530;
      int var14 = 1794025108;
      int var13 = 798087145;
      int var12 = 320877899;
      int var11 = -1276109901;
      int var10 = 247192712;
      int var9 = -1133610378;
      int var6 = j & -483038530 ^ l ^ -1622128717;
      int var8 = 0;
      int var7 = (var6 | var15) ^ -1971150566;
      var8 = (var6 | var15) ^ -1277349882;

      while (true) {
         label311:
         while (true) {
            label306:
            while (true) {
               label290:
               while (true) {
                  int var21;
                  switch (var8) {
                     case -2141148929:
                        if (this.mc.field_1761 != null) {
                           var8 = (var6 | var15) ^ -893162631;
                           continue;
                        }
                        break label306;
                     case -2038045175:
                        var7 ^= var8 ^ 1363458337;
                        var8 = (var6 | var15) ^ 329425994;
                        continue;
                     case -1982084054:
                        this.h = com.hwell.hwelladdon.modules.PearlMode.FINISH;
                        this.e = j((var7 | var8 ^ var14) ^ var8 ^ 649644971, (var6 | var8 ^ var14) ^ (var7 | var8 ^ var14) ^ var8 ^ 374776228)
                           - j((var7 | var8 ^ var14) ^ var8 ^ 649644968, (var6 | var8 ^ var14) ^ (var7 | var8 ^ var14) ^ var8 ^ -65582974)
                           - j((var7 | var8 ^ var14) ^ var8 ^ 649644969, (var6 | var8 ^ var14) ^ (var7 | var8 ^ var14) ^ var8 ^ 53963748);
                        break label311;
                     case -1857094741:
                        switch (this.h) {
                           case THROW:
                              var8 = (var6 | var15) ^ -719067449;
                              continue;
                           case FINISH:
                              var8 = (var6 | var15) ^ 458293223;
                              continue;
                           case SWAP_BACK:
                              var8 = (var6 | var15) ^ -949250161;
                              continue;
                           case IDLE:
                              var8 = (var6 | var15) ^ 1346051996;
                              continue;
                           default:
                              break label311;
                        }
                     case -1832484454:
                        return;
                     case -1699480002:
                        return;
                     case -1682429188:
                        var7 ^= var8 ^ 77225473;
                        var8 = (var6 | var15) ^ -1430913009;
                        continue;
                     case -1615058323:
                        var8 = (var6 | var15) ^ -1125323913;
                        continue;
                     case -1282612189:
                        var8 = (var6 | var15) ^ 238636425;
                        continue;
                     case -1279011540:
                        this.mc.method_1562().method_52787(new class_2868(this.g));
                        break label290;
                     case -861618857:
                        var21 = (Integer)this.c.get()
                           - (
                              j((var7 | var8 ^ var13) ^ var8 ^ 2009968542, (var6 | var8 ^ var13) ^ (var7 | var8 ^ var13) ^ var8 ^ -1108779924)
                                 - j((var7 | var8 ^ var13) ^ var8 ^ 2009968541, (var6 | var8 ^ var13) ^ (var7 | var8 ^ var13) ^ var8 ^ 1635335361)
                                 - j((var7 | var8 ^ var13) ^ var8 ^ 2009968540, (var6 | var8 ^ var13) ^ (var7 | var8 ^ var13) ^ var8 ^ -37507254)
                           );
                        if ((Boolean)this.f.get()) {
                           var8 = (var6 | var15) ^ 519555369;
                        } else {
                           var8 = (var6 | var15) ^ 1533459672;
                        }
                        break;
                     case -565717308:
                        var7 ^= var8 ^ 1008503413;
                        var8 = (var6 | var15) ^ -1933507395;
                        continue;
                     case -478651064:
                        if ((Boolean)this.i.get()) {
                           var8 = (var6 | var15) ^ 2081149394;
                           continue;
                        }
                        break label290;
                     case -309414346:
                        this.h = com.hwell.hwelladdon.modules.PearlMode.IDLE;
                        this.e = -(
                           j((var7 | var8 ^ var10) ^ var8 ^ 1122873770, (var6 | var8 ^ var10) ^ (var7 | var8 ^ var10) ^ var8 ^ 599723572)
                              + j((var7 | var8 ^ var10) ^ var8 ^ 1122873771, (var6 | var8 ^ var10) ^ (var7 | var8 ^ var10) ^ var8 ^ -852621627)
                        );
                        this.g = -j((var7 | var8 ^ var10) ^ var8 ^ 1122873768, (var6 | var8 ^ var10) ^ (var7 | var8 ^ var10) ^ var8 ^ 456190803)
                           ^ j((var7 | var8 ^ var10) ^ var8 ^ 1122873769, (var6 | var8 ^ var10) ^ (var7 | var8 ^ var10) ^ var8 ^ 423402410);
                        this.a = (boolean)(-j((var7 | var8 ^ var10) ^ var8 ^ 1122873774, (var6 | var8 ^ var10) ^ (var7 | var8 ^ var10) ^ var8 ^ -1644999911)
                           ^ j((var7 | var8 ^ var10) ^ var8 ^ 1122873775, (var6 | var8 ^ var10) ^ (var7 | var8 ^ var10) ^ var8 ^ -1260430536));
                        break label311;
                     case -285100535:
                        var7 ^= var8 ^ 53690832;
                        var8 = (var6 | var15) ^ -223707597;
                        continue;
                     case -267034635:
                        this.e = this.e
                           - -(
                              j((var7 | var8 ^ var12) ^ var8 ^ 1261717510, (var6 | var8 ^ var12) ^ (var7 | var8 ^ var12) ^ var8 ^ -1013249297)
                                 + j((var7 | var8 ^ var12) ^ var8 ^ 1261717511, (var6 | var8 ^ var12) ^ (var7 | var8 ^ var12) ^ var8 ^ -150624572)
                           );
                        return;
                     case -139877290:
                        if (this.mc.field_1687 != null) {
                           var8 = (var6 | var15) ^ -959367813;
                           continue;
                        }
                        break label306;
                     case -119077800:
                        var7 ^= var8 ^ 802970402;
                        var8 = (var6 | var15) ^ 789792488;
                        continue;
                     case 241458184:
                        InvUtils.swap(this.g, (boolean)(-(-0)));
                        break label290;
                     case 286256849:
                        var8 = (var6 | var15) ^ 1349791379;
                        continue;
                     case 287147404:
                        if (this.e > 0) {
                           var8 = (var6 | var15) ^ 1697783222;
                        } else {
                           var8 = (var6 | var15) ^ -1866580322;
                        }
                        continue;
                     case 618425392:
                        var7 ^= var8 ^ -335464275;
                        var8 = (var6 | var15) ^ 13608695;
                        continue;
                     case 627494596:
                        var7 ^= var8 ^ -559860186;
                        var8 = (var6 | var15) ^ -1215524308;
                        continue;
                     case 695505094:
                        var8 = (var6 | var15) ^ 337534953;
                        continue;
                     case 741636098:
                        var21 = (Integer)this.c.get()
                           - -(
                              j((var7 | var8 ^ var17) ^ var8 ^ -1952580658, (var6 | var8 ^ var17) ^ (var7 | var8 ^ var17) ^ var8 ^ 912022151)
                                 - j((var7 | var8 ^ var17) ^ var8 ^ -1952580657, (var6 | var8 ^ var17) ^ (var7 | var8 ^ var17) ^ var8 ^ -536741861)
                           );
                        if ((Boolean)this.f.get()) {
                           var8 = (var6 | var15) ^ -1811101546;
                        } else {
                           var8 = (var6 | var15) ^ 2016797843;
                        }
                        break;
                     case 838168982:
                        var7 ^= var8 ^ -1361640085;
                        var8 = (var6 | var15) ^ -304896073;
                        continue;
                     case 915676536:
                        var7 ^= var8 ^ 474993594;
                        var8 = (var6 | var15) ^ -813464643;
                        continue;
                     case 1204000689:
                        var8 = (var6 | var15) ^ 1675055936;
                        continue;
                     case 1222791037:
                        var7 ^= var8 ^ -675267712;
                        var8 = (var6 | var15) ^ -2093853606;
                        continue;
                     case 1224866736:
                        if (this.mc.method_1562() != null) {
                           var8 = (var6 | var15) ^ -222816914;
                           continue;
                        }
                        break label290;
                     case 1349176249:
                        if (this.mc.field_1724 != null) {
                           var8 = (var6 | var15) ^ -1535874034;
                           continue;
                        }
                        break label306;
                     case 1413179795:
                        if (this.h == com.hwell.hwelladdon.modules.PearlMode.IDLE) {
                           var8 = (var6 | var15) ^ 1039150459;
                        } else {
                           var8 = (var6 | var15) ^ 213274038;
                        }
                        continue;
                     case 1444474419:
                        var7 ^= var8 ^ -648910636;
                        var8 = (var6 | var15) ^ 2030306689;
                        continue;
                     case 1599803592:
                        if (this.g
                           != j((var7 | var8 ^ var9) ^ var8 ^ -118488241, (var6 | var8 ^ var9) ^ (var7 | var8 ^ var9) ^ var8 ^ 998078686)
                              + j((var7 | var8 ^ var9) ^ var8 ^ -118488242, (var6 | var8 ^ var9) ^ (var7 | var8 ^ var9) ^ var8 ^ 1168085531)
                              + j((var7 | var8 ^ var9) ^ var8 ^ -118488247, (var6 | var8 ^ var9) ^ (var7 | var8 ^ var9) ^ var8 ^ 1233080932)) {
                           var8 = (var6 | var15) ^ -1420446526;
                           continue;
                        }
                        break label290;
                     case 1601107709:
                        var7 ^= var8 ^ -1749835168;
                        var8 = (var6 | var15) ^ 1785477013;
                        continue;
                     case 1619374053:
                        if ((Boolean)this.f.get()) {
                           var8 = (var6 | var15) ^ 2014302531;
                        } else {
                           var8 = (var6 | var15) ^ -767391191;
                        }
                        continue;
                     case 1870069506:
                        Keybind var2 = (Keybind)this.d.get();
                        if (var2 != null) {
                           var8 = (var6 | var15) ^ -1621005939;
                        } else {
                           var8 = (var6 | var15) ^ -160009619;
                        }

                        int var10000;
                        label220:
                        while (true) {
                           switch (var8) {
                              case -1574917827:
                                 if (var2.isPressed()) {
                                    var8 = (var6 | var15) ^ 1542137006;
                                 } else {
                                    var8 = (var6 | var15) ^ -160009619;
                                 }
                                 break;
                              case -1201873135:
                                 var7 ^= var8 ^ -2063124618;
                                 var8 = (var6 | var15) ^ -31789479;
                                 break;
                              case 194269383:
                                 var10000 = -(-0);
                                 break label220;
                              case 365005266:
                                 var7 ^= var8 ^ 681206197;
                                 var8 = (var6 | var15) ^ -400315528;
                                 break;
                              case 497882598:
                                 var10000 = j((var7 | var8 ^ var18) ^ var8 ^ -1571940836, (var6 | var8 ^ var18) ^ (var7 | var8 ^ var18) ^ var8 ^ -1180603761)
                                       + j((var7 | var8 ^ var18) ^ var8 ^ -1571940835, (var6 | var8 ^ var18) ^ (var7 | var8 ^ var18) ^ var8 ^ -1584195589)
                                    ^ j((var7 | var8 ^ var18) ^ var8 ^ -1571940846, (var6 | var8 ^ var18) ^ (var7 | var8 ^ var18) ^ var8 ^ 694879935);
                                 break label220;
                              case 2094436914:
                                 var8 = (var6 | var15) ^ 1100436098;
                           }
                        }

                        var7 ^= -2083946747;
                        int var3 = var10000;
                        if (var3 != 0) {
                           var8 = (var6 | var15) ^ -112783945;
                        } else {
                           var8 = (var6 | var15) ^ -569095245;
                        }

                        label202:
                        while (true) {
                           switch (var8) {
                              case -1930058173:
                                 this.a = (boolean)var3;
                                 return;
                              case -1806466743:
                                 if (!this.a) {
                                    var8 = (var6 | var15) ^ -671506503;
                                 } else {
                                    var8 = (var6 | var15) ^ -569095245;
                                 }
                                 break;
                              case 451999240:
                                 var8 = (var6 | var15) ^ 2011462390;
                                 break;
                              case 877552646:
                                 var7 ^= var8 ^ 1198649882;
                                 var8 = (var6 | var15) ^ -1284339022;
                                 break;
                              case 1034137612:
                                 var7 ^= var8 ^ 2008619173;
                                 var8 = (var6 | var15) ^ 1866620412;
                                 break;
                              case 1355116813:
                                 int var4 = (Integer)this.c.get()
                                    - (
                                       j((var7 | var8 ^ var11) ^ var8 ^ -1772551, (var6 | var8 ^ var11) ^ (var7 | var8 ^ var11) ^ var8 ^ -1342880278)
                                          ^ j((var7 | var8 ^ var11) ^ var8 ^ -1772550, (var6 | var8 ^ var11) ^ (var7 | var8 ^ var11) ^ var8 ^ -937943043)
                                          ^ j((var7 | var8 ^ var11) ^ var8 ^ -1772549, (var6 | var8 ^ var11) ^ (var7 | var8 ^ var11) ^ var8 ^ 1861112369)
                                    );
                                 if (this.mc.field_1724.method_31548().method_5438(var4).method_7909() != class_1802.field_8634) {
                                    var8 = (var6 | var15) ^ -419667400;
                                 } else {
                                    var8 = (var6 | var15) ^ -2006582086;
                                 }

                                 while (true) {
                                    switch (var8) {
                                       case -956723834:
                                          String var5 = StrinKeyPearlModule.valueOf(this.c.get());
                                          this.info(
                                             "Không có Ender Pearl ở slot "
                                                + var5
                                                + ".",
                                             new Object[-(-0)]
                                          );
                                          this.a = (boolean)(-j(
                                                (var7 | var8 ^ var19) ^ var8 ^ 1767411319, (var6 | var8 ^ var19) ^ (var7 | var8 ^ var19) ^ var8 ^ -1884326340
                                             )
                                             + j((var7 | var8 ^ var19) ^ var8 ^ 1767411318, (var6 | var8 ^ var19) ^ (var7 | var8 ^ var19) ^ var8 ^ -2113371413));
                                          return;
                                       case 88840583:
                                          var7 ^= var8 ^ 1692020879;
                                          var8 = (var6 | var15) ^ 625899065;
                                          break;
                                       case 860062290:
                                          this.g = this.mc.field_1724.method_31548().method_67532();
                                          this.h = com.hwell.hwelladdon.modules.PearlMode.SWAP_THROW;
                                          this.e = -(-0);
                                          var8 = (var6 | var15) ^ -569095245;
                                          continue label202;
                                       case 1808926469:
                                          var7 ^= var8 ^ 418222361;
                                          var8 = (var6 | var15) ^ -789284371;
                                    }
                                 }
                           }
                        }
                     case 1930020129:
                        var7 ^= var8 ^ 868131434;
                        var8 = (var6 | var15) ^ 1928921108;
                        continue;
                     case 2129903089:
                        var7 ^= var8 ^ -894978406;
                        var8 = (var6 | var15) ^ 1903262245;
                     default:
                        continue;
                  }

                  while (true) {
                     label252:
                     while (true) {
                        switch (var8) {
                           case -1685971156:
                              var7 ^= var8 ^ 385870777;
                              var8 = (var6 | var15) ^ -242989913;
                              continue;
                           case -1194244249:
                              var7 ^= var8 ^ 589399224;
                              var8 = (var6 | var15) ^ -845921730;
                              continue;
                           case -303037508:
                              this.mc.method_1562().method_52787(new class_2868(var21));
                              break label252;
                           case -256851492:
                              var8 = (var6 | var15) ^ 239597571;
                              continue;
                           case -46124394:
                              var7 ^= var8 ^ 1722872137;
                              var8 = (var6 | var15) ^ -1788589798;
                              continue;
                           case 238126836:
                              var7 ^= var8 ^ 1123686993;
                              var8 = (var6 | var15) ^ -98372350;
                              continue;
                           case 305381144:
                              InvUtils.swap(var21, (boolean)(-(-0)));
                              break label252;
                           case 429199037:
                              this.mc.field_1724.method_6104(class_1268.field_5808);
                              this.h = com.hwell.hwelladdon.modules.PearlMode.SWAP_BACK;
                              this.e = -(
                                 j((var7 | var8 ^ var16) ^ var8 ^ -1225389767, (var6 | var8 ^ var16) ^ (var7 | var8 ^ var16) ^ var8 ^ 849197509)
                                    - j((var7 | var8 ^ var16) ^ var8 ^ -1225389768, (var6 | var8 ^ var16) ^ (var7 | var8 ^ var16) ^ var8 ^ -306683348)
                              );
                              break label311;
                           case 501234735:
                              if (this.mc.method_1562() != null) {
                                 var8 = (var6 | var15) ^ 319240803;
                                 continue;
                              }
                              break label252;
                           case 706391919:
                              this.h = com.hwell.hwelladdon.modules.PearlMode.THROW;
                              this.e = (
                                    j((var7 | var8 ^ var20) ^ var8 ^ -2055624479, (var6 | var8 ^ var20) ^ (var7 | var8 ^ var20) ^ var8 ^ 984080748)
                                       ^ j((var7 | var8 ^ var20) ^ var8 ^ -2055624480, (var6 | var8 ^ var20) ^ (var7 | var8 ^ var20) ^ var8 ^ 167447147)
                                 )
                                 - j((var7 | var8 ^ var20) ^ var8 ^ -2055624473, (var6 | var8 ^ var20) ^ (var7 | var8 ^ var20) ^ var8 ^ 558339144);
                              break label311;
                           case 774093185:
                              this.mc.field_1761.method_2919(this.mc.field_1724, class_1268.field_5808);
                              break;
                           case 1518586978:
                              var7 ^= var8 ^ -47843787;
                              var8 = (var6 | var15) ^ -911387440;
                              continue;
                           case 1993585317:
                              int var22 = this.mc.field_1724.method_31548().method_67532();
                              this.mc.field_1724.method_31548().method_61496(var21);
                              this.mc.field_1761.method_2919(this.mc.field_1724, class_1268.field_5808);
                              this.mc.field_1724.method_31548().method_61496(var22);
                              break;
                           case 2008757033:
                              var7 ^= var8 ^ -87636036;
                              var8 = (var6 | var15) ^ -27801712;
                           default:
                              continue;
                        }

                        var8 = (var6 | var15) ^ -309953205;
                     }

                     var8 = (var6 | var15) ^ -1187760163;
                  }
               }

               var8 = (var6 | var15) ^ -1126625982;
            }

            var8 = (var6 | var15) ^ -1656469938;
         }

         var8 = (var6 | var15) ^ -1246816884;
      }
   }

   public KeyPearlModule() {
      int var3 = -70868019;
      int var1 = j & -70868019 ^ l ^ -598754065;
      int var2 = (var1 | var3) ^ -622994359;
      super(
         HwellAddon.HWELLADDON_CUSTOM,
         "key-pearl",
         "Ấn phím trigger để ném Ender Pearl (silent switch tức thì)."
      );
      this.b = this.settings.getDefaultGroup();
      this.d = this.b
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("trigger-key"))
                     .description(
                        "Phím để ném pearl (không dùng keybind toggle của Meteor)."
                     ))
                  .defaultValue(Keybind.none()))
               .build()
         );
      this.c = this.b
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("pearl-slot"))
                     .description("Slot hotbar chứa Ender Pearl (1-9)."))
                  .defaultValue(1))
               .range(1, j((var2 | var3) ^ -1411200261, (var1 | var3) ^ (var2 | var3) ^ 858015139))
               .sliderRange(1, j((var2 | var3) ^ -1411200268, (var1 | var3) ^ (var2 | var3) ^ -1920913940))
               .build()
         );
      this.f = this.b
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("silent-switch"))
                     .description(
                        "Đổi slot bằng packet, không hiện trên màn hình."
                     ))
                  .defaultValue(true))
               .build()
         );
      this.i = this.b
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("swap-back"))
                     .description("Quay lại slot ban đầu sau khi ném."))
                  .defaultValue(true))
               .build()
         );
      this.h = com.hwell.hwelladdon.modules.PearlMode.IDLE;
      this.e = 0;
      this.g = -1;
      this.a = false;
   }
}
