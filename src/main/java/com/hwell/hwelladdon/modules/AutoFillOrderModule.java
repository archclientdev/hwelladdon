package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import com.hwell.hwelladdon.HwellAddon;
import java.lang.invoke.MethodHandles;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_634;

public class AutoFillOrderModule extends Module {
   private static final int a;
   private int b;
   private boolean c;
   private final Setting<Integer> d;
   private final Setting<List<class_1792>> e;
   private w f;
   private final Setting<Boolean> g;
   private final Setting<l> h;
   private final SettingGroup i;
   private int j;
   private static final int k;
   public static final int E = StringDecrypt.c(MethodHandles.lookup().lookupClass(), com.hwell.hwelladdon.modules.AutoFillOrderModule.G ^ 1614678739);
   private static final int[] F;
   private static final int l;
   private int m;
   private final SettingGroup n;
   private final SettingGroup o;
   private final Setting<Boolean> p;
   private int q;
   private final Setting<Integer> r;
   private final Setting<Integer> s;
   private static final int t;
   private int u;
   private static final int v;
   private static final int w;
   private static final int x;
   private static final int y;
   private final Setting<String> z;
   private final Setting<Boolean> A;
   private static final int B;
   private int C;
   private int D;
   private static final int G = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 1808252426);

   private int a() {
      int var3 = 250881232;
      int var1 = E & 250881232 ^ G ^ -1895611638;
      int var2 = (var1 | var3) ^ -2046815606;
      return Math.max(
         -(v((var2 | var3) ^ -260829832, (var1 | var3) ^ (var2 | var3) ^ 627495729) ^ v((var2 | var3) ^ -260829831, (var1 | var3) ^ (var2 | var3) ^ -363888768)),
         (Integer)this.d.get()
            / -(
               v((var2 | var3) ^ -260829830, (var1 | var3) ^ (var2 | var3) ^ -1373349745)
                  ^ v((var2 | var3) ^ -260829829, (var1 | var3) ^ (var2 | var3) ^ 1785859264)
            )
      );
   }

   private void c(String var1) {
      int var7 = 845648816;
      int var6 = -27738821;
      int var3 = E & 845648816 ^ G ^ -1845428158;
      int var5 = 0;
      int var4 = (var3 | var7) ^ -966213025;
      var5 = (var3 | var7) ^ 752941600;

      while (true) {
         switch (var5) {
            case -958559078:
               return;
            case -868274549:
               this.mc
                  .field_1724
                  .method_7353(
                     class_2561.method_43470("§c[hwelladdon] §6" + var1),
                     (boolean)(v((var4 | var5 ^ var6) ^ var5 ^ 2043815061, (var3 | var5 ^ var6) ^ (var4 | var5 ^ var6) ^ var5 ^ -1863767057)
                        + v((var4 | var5 ^ var6) ^ var5 ^ 2043815058, (var3 | var5 ^ var6) ^ (var4 | var5 ^ var6) ^ var5 ^ 1065790010)
                        + v((var4 | var5 ^ var6) ^ var5 ^ 2043815059, (var3 | var5 ^ var6) ^ (var4 | var5 ^ var6) ^ var5 ^ 1725770178))
                  );
               break;
            case 1014783825:
               var5 = (var3 | var7) ^ -1286040208;
               continue;
            case 1401373147:
               if (this.mc.field_1724 != null) {
                  var5 = (var3 | var7) ^ 1125901482;
                  continue;
               }
               break;
            case 2146391758:
               var4 ^= var5 ^ -1643762959;
               var5 = (var3 | var7) ^ -1178978463;
            default:
               continue;
         }

         var5 = (var3 | var7) ^ 8973621;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private int f(class_1703 var1) {
      int var9 = -1309885;
      int var8 = 117076376;
      int var5 = E & 117076376 ^ G ^ -617373825;
      int var7 = 0;
      int var6 = (var5 | var8) ^ 159326268;
      int var2 = var1.field_7761.size()
         - (-v((var6 | var8) ^ 561874543, (var5 | var8) ^ (var6 | var8) ^ 930428469) ^ v((var6 | var8) ^ 561874542, (var5 | var8) ^ (var6 | var8) ^ -282307735));
      int var3 = var2;

      label62:
      while (true) {
         var7 = (var5 | var8) ^ -1264826483;

         while (true) {
            switch (var7) {
               case -1994971538:
                  if (var3 < var1.field_7761.size()) {
                     var7 = (var5 | var8) ^ -1462885010;
                  } else {
                     var7 = (var5 | var8) ^ -405545138;
                  }
                  break;
               case -1909173616:
                  var6 ^= var7 ^ -827898381;
                  var7 = (var5 | var8) ^ 668905486;
                  break;
               case -1838796685:
                  var6 ^= var7 ^ -621113784;
                  var7 = (var5 | var8) ^ -1343401584;
                  break;
               case -1054234448:
                  var6 ^= var7 ^ 2061632545;
                  var7 = (var5 | var8) ^ -538180315;
                  break;
               case -115969317:
                  return -(
                     v((var6 | var7 ^ var9) ^ var7 ^ 695137940, (var5 | var7 ^ var9) ^ (var6 | var7 ^ var9) ^ var7 ^ 156104699)
                        + v((var6 | var7 ^ var9) ^ var7 ^ 695137941, (var5 | var7 ^ var9) ^ (var6 | var7 ^ var9) ^ var7 ^ -1539118399)
                  );
               case 19187696:
                  class_1799 var4 = var1.method_7611(var3).method_7677();
                  if (!var4.method_7960()) {
                     var7 = (var5 | var8) ^ 26926074;
                  } else {
                     var7 = (var5 | var8) ^ 150746583;
                  }

                  while (true) {
                     switch (var7) {
                        case -1524817910:
                           var6 ^= var7 ^ -636453710;
                           var7 = (var5 | var8) ^ -815290425;
                           break;
                        case -393601988:
                           var3++;
                           continue label62;
                        case -375533511:
                           return var3;
                        case 660646916:
                           var7 = (var5 | var8) ^ 1717591487;
                           break;
                        case 772162089:
                           var6 ^= var7 ^ 638184305;
                           var7 = (var5 | var8) ^ -831493182;
                           break;
                        case 1083845185:
                           if (this.r(var4.method_7909())) {
                              var7 = (var5 | var8) ^ -2081990668;
                           } else {
                              var7 = (var5 | var8) ^ 150746583;
                           }
                     }
                  }
            }
         }
      }
   }

   public void onActivate() {
      int var3 = -1231715796;
      int var1 = E & -1231715796 ^ G ^ 1216173451;
      int var2 = (var1 | var3) ^ -1193801366;
      HwellAddon.sendJoinMessage(this.mc.field_1724);
      this.f = com.hwell.hwelladdon.modules.FillOrderStep.SENDING_CMD;
      this.b = v((var2 | var3) ^ -1323891131, (var1 | var3) ^ (var2 | var3) ^ 1097265085)
            - v((var2 | var3) ^ -1323891132, (var1 | var3) ^ (var2 | var3) ^ -1347685447)
         ^ v((var2 | var3) ^ -1323891129, (var1 | var3) ^ (var2 | var3) ^ 1940871591);
      this.q = -(-0);
      this.D = (
            v((var2 | var3) ^ -1323891130, (var1 | var3) ^ (var2 | var3) ^ -1503159489)
               ^ v((var2 | var3) ^ -1323891135, (var1 | var3) ^ (var2 | var3) ^ -2049417283)
         )
         + v((var2 | var3) ^ -1323891136, (var1 | var3) ^ (var2 | var3) ^ 324061565);
      this.j = -(
         v((var2 | var3) ^ -1323891133, (var1 | var3) ^ (var2 | var3) ^ 677020200) - v((var2 | var3) ^ -1323891134, (var1 | var3) ^ (var2 | var3) ^ -150632767)
      );
      this.C = v((var2 | var3) ^ -1323891075, (var1 | var3) ^ (var2 | var3) ^ -827081688)
         - v((var2 | var3) ^ -1323891076, (var1 | var3) ^ (var2 | var3) ^ -1272945231)
         + v((var2 | var3) ^ -1323891073, (var1 | var3) ^ (var2 | var3) ^ -1294571836);
      this.m = -(
         v((var2 | var3) ^ -1323891074, (var1 | var3) ^ (var2 | var3) ^ 1246551374) ^ v((var2 | var3) ^ -1323891079, (var1 | var3) ^ (var2 | var3) ^ 631618317)
      );
      this.u = v((var2 | var3) ^ -1323891080, (var1 | var3) ^ (var2 | var3) ^ -1774302699)
         + v((var2 | var3) ^ -1323891077, (var1 | var3) ^ (var2 | var3) ^ 1343626757)
         + v((var2 | var3) ^ -1323891078, (var1 | var3) ^ (var2 | var3) ^ 1370972696);
      this.c = this.l();
   }

   private int g(class_1703 var1) {
      int var8 = -1731680340;
      int var7 = 1005065908;
      int var4 = E & -1731680340 ^ G ^ -26812788;
      int var6 = 0;
      int var5 = (var4 | var8) ^ 1729323812;
      int var2 = var1.field_7761.size()
         - (
            v((var5 | var8) ^ -262257100, (var4 | var8) ^ (var5 | var8) ^ 78521587)
               - v((var5 | var8) ^ -262257099, (var4 | var8) ^ (var5 | var8) ^ 545410595)
               + v((var5 | var8) ^ -262257098, (var4 | var8) ^ (var5 | var8) ^ 1466529758)
         );
      int var3 = var2;

      label39:
      while (true) {
         var6 = (var4 | var8) ^ 1822906306;

         while (true) {
            switch (var6) {
               case -1647445609:
                  if (var3 < var1.field_7761.size()) {
                     var6 = (var4 | var8) ^ -267299889;
                  } else {
                     var6 = (var4 | var8) ^ -188052786;
                  }
                  break;
               case -1558138600:
                  return -v((var5 | var6 ^ var7) ^ var6 ^ 306964285, (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ 294377128)
                     - v((var5 | var6 ^ var7) ^ var6 ^ 306964282, (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ 1329199538);
               case -1490216009:
                  var3++;
                  continue label39;
               case -866169489:
                  if (var1.method_7611(var3).method_7677().method_7960()) {
                     var6 = (var4 | var8) ^ -99635914;
                  } else {
                     var6 = (var4 | var8) ^ 1283344524;
                  }
                  break;
               case -709771471:
                  var5 ^= var6 ^ -1149372638;
                  var6 = (var4 | var8) ^ 1055058954;
                  break;
               case -177692545:
                  var5 ^= var6 ^ -1674859364;
                  var6 = (var4 | var8) ^ 67243562;
                  break;
               case -141474118:
                  return var3;
               case 1673550475:
                  var5 ^= var6 ^ 1784012525;
                  var6 = (var4 | var8) ^ 1851699463;
                  break;
               case 1776198770:
                  var5 ^= var6 ^ 1850859650;
                  var6 = (var4 | var8) ^ 1435548370;
                  break;
               case 1829076339:
                  var5 ^= var6 ^ 1572061958;
                  var6 = (var4 | var8) ^ 988759717;
            }
         }
      }
   }

   private int i(class_1703 var1) {
      int var9 = 576962676;
      int var8 = -1989915544;
      int var5 = E & -1989915544 ^ G ^ -618299456;
      int var7 = 0;
      int var6 = (var5 | var8) ^ 618057661;
      int var2 = var1.field_7761.size()
         - (
            (
                  v((var6 | var8) ^ -2022396704, (var5 | var8) ^ (var6 | var8) ^ -976245541)
                     ^ v((var6 | var8) ^ -2022396701, (var5 | var8) ^ (var6 | var8) ^ -1023368548)
               )
               - v((var6 | var8) ^ -2022396702, (var5 | var8) ^ (var6 | var8) ^ 2113211033)
         );
      int var3 = -(-0);

      label97:
      while (true) {
         var7 = (var5 | var8) ^ 1172771193;

         while (true) {
            label61:
            switch (var7) {
               case -1879015668:
                  var6 ^= var7 ^ 631551812;
                  var7 = (var5 | var8) ^ -1076521921;
                  continue;
               case -1425568740:
                  if (var3
                     == v((var6 | var7 ^ var9) ^ var7 ^ 779329766, (var5 | var7 ^ var9) ^ (var6 | var7 ^ var9) ^ var7 ^ 1541333980)
                        + v((var6 | var7 ^ var9) ^ var7 ^ 779329767, (var5 | var7 ^ var9) ^ (var6 | var7 ^ var9) ^ var7 ^ 1526955293)
                        + v((var6 | var7 ^ var9) ^ var7 ^ 779329764, (var5 | var7 ^ var9) ^ (var6 | var7 ^ var9) ^ var7 ^ 1324721946)) {
                     var7 = (var5 | var8) ^ -947923134;
                  } else {
                     var7 = (var5 | var8) ^ 1833526595;
                  }
                  continue;
               case -1070744646:
                  var6 ^= var7 ^ -738413087;
                  var7 = (var5 | var8) ^ -1005838924;
                  continue;
               case -405959907:
                  var6 ^= var7 ^ -27506367;
                  var7 = (var5 | var8) ^ 1170946415;
                  continue;
               case -394014848:
                  var6 ^= var7 ^ -1584334296;
                  var7 = (var5 | var8) ^ -2143613577;
                  continue;
               case -391125098:
                  var3++;
                  continue label97;
               case -63328269:
                  break;
               case 313608902:
                  return -(--1);
               case 761254798:
                  if (var3 < var2) {
                     var7 = (var5 | var8) ^ -871554311;
                  } else {
                     var7 = (var5 | var8) ^ 1030005237;
                  }
                  continue;
               case 1634335744:
                  var6 ^= var7 ^ 574227887;
                  var7 = (var5 | var8) ^ 107172581;
                  continue;
               case 1768473421:
                  class_1799 var4 = var1.method_7611(var3).method_7677();
                  if (var4.method_7960()) {
                     break;
                  }

                  var7 = (var5 | var8) ^ 4855433;

                  while (true) {
                     switch (var7) {
                        case -1389442960:
                           var7 = (var5 | var8) ^ -620658317;
                           break;
                        case 799503169:
                           var6 ^= var7 ^ -1278634785;
                           var7 = (var5 | var8) ^ -1015728667;
                           break;
                        case 1846668060:
                           return var3;
                        case 1986355082:
                           if (!this.r(var4.method_7909())) {
                              break label61;
                           }

                           var7 = (var5 | var8) ^ -2101105224;
                     }
                  }
               case 1780156859:
                  var6 ^= var7 ^ 2043283424;
                  var7 = (var5 | var8) ^ 1365078282;
               default:
                  continue;
            }

            var7 = (var5 | var8) ^ 1252611556;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private int j(class_1703 var1) {
      int var12 = 1022184252;
      int var11 = 2021951034;
      int var10 = 947119216;
      int var7 = E & 2021951034 ^ G ^ -1733114512;
      int var9 = 0;
      int var8 = (var7 | var11) ^ 94955983;
      int var2 = var1.field_7761.size()
         - (
            -v((var8 | var11) ^ 1950185004, (var7 | var11) ^ (var8 | var11) ^ -599328619)
               + v((var8 | var11) ^ 1950185003, (var7 | var11) ^ (var8 | var11) ^ -325369065)
         );
      int var3 = (Integer)this.r.get();
      int var4 = -v((var8 | var11) ^ 1950185002, (var7 | var11) ^ (var8 | var11) ^ 1546217472)
         - v((var8 | var11) ^ 1950185001, (var7 | var11) ^ (var8 | var11) ^ 1543797044);
      int var5 = var2;

      label101:
      while (true) {
         var9 = (var7 | var11) ^ -1768413892;

         while (true) {
            switch (var9) {
               case -1953724360:
                  var8 ^= var9 ^ 674481682;
                  var9 = (var7 | var11) ^ 1063291953;
                  continue;
               case -735289840:
                  var8 ^= var9 ^ -1708294127;
                  var9 = (var7 | var11) ^ 473362289;
                  continue;
               case -384840889:
                  var8 ^= var9 ^ -223847880;
                  var9 = (var7 | var11) ^ 845803356;
                  continue;
               case -198417210:
                  var9 = (var7 | var11) ^ 65105630;
                  continue;
               case 104255087:
                  var8 ^= var9 ^ 1913935907;
                  var9 = (var7 | var11) ^ 1413485853;
                  continue;
               case 208745316:
                  break;
               case 735574886:
                  class_1799 var6 = var1.method_7611(var5).method_7677();
                  if (!var6.method_7960()) {
                     var9 = (var7 | var11) ^ 2119990212;
                  } else {
                     var9 = (var7 | var11) ^ 1965864982;
                  }

                  while (true) {
                     switch (var9) {
                        case -1423136017:
                           switch (var8) {
                              case -2127782701:
                                 var9 = (var7 | var11) ^ -1595881478;
                                 continue;
                              case 307171186:
                              default:
                                 var9 = (var7 | var11) ^ 743919935;
                                 continue;
                              case 1599723542:
                                 var9 = (var7 | var11) ^ 1959150493;
                                 continue;
                           }
                        case -1348197298:
                           var9 = (var7 | var11) ^ 1006510973;
                           break;
                        case -675066896:
                           if (!this.r(var6.method_7909())) {
                              var9 = (var7 | var11) ^ 820474987;
                           } else {
                              var9 = (var7 | var11) ^ 1946387804;
                           }
                           break;
                        case -545838719:
                           var8 ^= var9 ^ 1267544676;
                           var9 = (var7 | var11) ^ -725924716;
                           break;
                        case 30119359:
                           var8 ^= var9 ^ -392756476;
                           var9 = (var7 | var11) ^ -1470847605;
                           break;
                        case 180049517:
                           var8 ^= var9 ^ -964616332;
                           var9 = (var7 | var11) ^ 1541290961;
                           break;
                        case 189902310:
                           var8 ^= var9 ^ -502449315;
                           var9 = (var7 | var11) ^ -801912267;
                           break;
                        case 194276135:
                           var9 = (var7 | var11) ^ -725924716;
                           break;
                        case 608818602:
                           var5++;
                           continue label101;
                        case 1110669950:
                           var9 = (var7 | var11) ^ 1965864982;
                           break;
                        case 1147784454:
                           this.mc
                              .field_1761
                              .method_2906(
                                 var1.field_7763,
                                 var5,
                                 v((var8 | var9 ^ var12) ^ var9 ^ -1267797470, (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ -943076700)
                                       + v((var8 | var9 ^ var12) ^ var9 ^ -1267797469, (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ -1503406766)
                                    ^ v((var8 | var9 ^ var12) ^ var9 ^ -1267797468, (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ -119874612),
                                 class_1713.field_7794,
                                 this.mc.field_1724
                              );
                           var4++;
                           var9 = (var7 | var11) ^ 1965864982;
                           break;
                        case 1332779536:
                           var8 ^= var9 ^ -1507062613;
                           var9 = (var7 | var11) ^ 1034195973;
                           break;
                        case 1405140804:
                           var8 ^= var9 ^ -1926151025;
                           var9 = (var7 | var11) ^ -801912267;
                     }
                  }
               case 1089954378:
                  if (this.n(var1)
                     == v((var8 | var9 ^ var10) ^ var9 ^ -1261286105, (var7 | var9 ^ var10) ^ (var8 | var9 ^ var10) ^ var9 ^ 657354611)
                        - v((var8 | var9 ^ var10) ^ var9 ^ -1261286104, (var7 | var9 ^ var10) ^ (var8 | var9 ^ var10) ^ var9 ^ -1760805075)
                        - v((var8 | var9 ^ var10) ^ var9 ^ -1261286103, (var7 | var9 ^ var10) ^ (var8 | var9 ^ var10) ^ var9 ^ 247395039)) {
                     var9 = (var7 | var11) ^ 448493739;
                  } else {
                     var9 = (var7 | var11) ^ 2040602644;
                  }
                  continue;
               case 1308492071:
                  if (var5 < var1.field_7761.size()) {
                     var9 = (var7 | var11) ^ -1950643523;
                     continue;
                  }
                  break;
               case 1671495946:
                  return var4;
               case 1697421008:
                  var8 ^= var9 ^ -963389190;
                  var9 = (var7 | var11) ^ 1944509727;
                  continue;
               case 2088140965:
                  if (var4 < var3) {
                     var9 = (var7 | var11) ^ -199530941;
                     continue;
                  }
                  break;
               default:
                  continue;
            }

            var9 = (var7 | var11) ^ -1413762965;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private boolean k() {
      int var11 = 502295686;
      int var10 = -640568827;
      int var9 = 844560234;
      int var8 = 2144685545;
      int var7 = -592775151;
      int var6 = -127074993;
      int var3 = E & -640568827 ^ G ^ -1124013075;
      int var5 = 0;
      int var4 = (var3 | var10) ^ 662125782;
      var5 = (var3 | var10) ^ 97454380;

      while (true) {
         switch (var5) {
            case -1509621780:
               int var1 = v((var4 | var5 ^ var8) ^ var5 ^ 1968830490, (var3 | var5 ^ var8) ^ (var4 | var5 ^ var8) ^ var5 ^ 84927301)
                  + v((var4 | var5 ^ var8) ^ var5 ^ 1968830491, (var3 | var5 ^ var8) ^ (var4 | var5 ^ var8) ^ var5 ^ -680550578)
                  + v((var4 | var5 ^ var8) ^ var5 ^ 1968830488, (var3 | var5 ^ var8) ^ (var4 | var5 ^ var8) ^ var5 ^ -16528241);

               label74:
               while (true) {
                  var5 = (var3 | var10) ^ -226212446;

                  while (true) {
                     switch (var5) {
                        case -1920201923:
                           var4 ^= var5 ^ -1762319654;
                           var5 = (var3 | var10) ^ -1775410776;
                           break;
                        case -1004413309:
                           if (var1
                              < v((var4 | var5 ^ var11) ^ var5 ^ 928439532, (var3 | var5 ^ var11) ^ (var4 | var5 ^ var11) ^ var5 ^ 2098204226)
                                 + v((var4 | var5 ^ var11) ^ var5 ^ 928439531, (var3 | var5 ^ var11) ^ (var4 | var5 ^ var11) ^ var5 ^ 819419097)
                                 + v((var4 | var5 ^ var11) ^ var5 ^ 928439530, (var3 | var5 ^ var11) ^ (var4 | var5 ^ var11) ^ var5 ^ -321969399)) {
                              var5 = (var3 | var10) ^ 1451096520;
                           } else {
                              var5 = (var3 | var10) ^ -581025537;
                           }
                           break;
                        case 112177674:
                           var4 ^= var5 ^ 1141892953;
                           var5 = (var3 | var10) ^ -95633985;
                           break;
                        case 566054730:
                           return (boolean)(-v((var4 | var5 ^ var6) ^ var5 ^ -789968771, (var3 | var5 ^ var6) ^ (var4 | var5 ^ var6) ^ var5 ^ -225473987)
                              - v((var4 | var5 ^ var6) ^ var5 ^ -789968770, (var3 | var5 ^ var6) ^ (var4 | var5 ^ var6) ^ var5 ^ 1524890213));
                        case 695580503:
                           var4 ^= var5 ^ 136196296;
                           var5 = (var3 | var10) ^ 533736566;
                           break;
                        case 1306301277:
                           class_1799 var2 = this.mc.field_1724.method_31548().method_5438(var1);
                           if (!var2.method_7960()) {
                              var5 = (var3 | var10) ^ 627173831;
                           } else {
                              var5 = (var3 | var10) ^ 38645952;
                           }

                           while (true) {
                              switch (var5) {
                                 case -1896260529:
                                    var4 ^= var5 ^ -1868211312;
                                    var5 = (var3 | var10) ^ 813086618;
                                    break;
                                 case -641973707:
                                    var4 ^= var5 ^ -475075507;
                                    var5 = (var3 | var10) ^ -2138141954;
                                    break;
                                 case -343456401:
                                    return (boolean)(v((var4 | var5 ^ var9) ^ var5 ^ 483674941, (var3 | var5 ^ var9) ^ (var4 | var5 ^ var9) ^ var5 ^ 73851427)
                                       ^ v((var4 | var5 ^ var9) ^ var5 ^ 483674940, (var3 | var5 ^ var9) ^ (var4 | var5 ^ var9) ^ var5 ^ -1734515978)
                                       ^ v((var4 | var5 ^ var9) ^ var5 ^ 483674931, (var3 | var5 ^ var9) ^ (var4 | var5 ^ var9) ^ var5 ^ -841750384));
                                 case -24110286:
                                    var5 = (var3 | var10) ^ -964744629;
                                    break;
                                 case 495900862:
                                    if (this.r(var2.method_7909())) {
                                       var5 = (var3 | var10) ^ 1426632378;
                                    } else {
                                       var5 = (var3 | var10) ^ 38645952;
                                    }
                                    break;
                                 case 1535080459:
                                    var1++;
                                    continue label74;
                              }
                           }
                     }
                  }
               }
            case -1438048436:
               var4 ^= var5 ^ 332437368;
               var5 = (var3 | var10) ^ 2113211673;
               break;
            case -566297639:
               if (this.mc.field_1724 == null) {
                  var5 = (var3 | var10) ^ -2011775439;
               } else {
                  var5 = (var3 | var10) ^ 1907944889;
               }
               break;
            case 91965972:
               return (boolean)(v((var4 | var5 ^ var7) ^ var5 ^ -231995305, (var3 | var5 ^ var7) ^ (var4 | var5 ^ var7) ^ var5 ^ -1272411499)
                     - v((var4 | var5 ^ var7) ^ var5 ^ -231995308, (var3 | var5 ^ var7) ^ (var4 | var5 ^ var7) ^ var5 ^ -501980904)
                  ^ v((var4 | var5 ^ var7) ^ var5 ^ -231995307, (var3 | var5 ^ var7) ^ (var4 | var5 ^ var7) ^ var5 ^ -1162545735));
            case 1407667396:
               var4 ^= var5 ^ -836398792;
               var5 = (var3 | var10) ^ -561334047;
         }
      }
   }

   private boolean l() {
      int var7 = -883184991;
      int var6 = -1380913600;
      int var5 = -262951908;
      int var4 = 1502749596;
      int var1 = E & 1502749596 ^ G ^ -1950045104;
      int var3 = 0;
      int var2 = (var1 | var4) ^ -724726094;
      var3 = (var1 | var4) ^ -731506634;

      while (true) {
         label69:
         while (true) {
            label67:
            while (true) {
               label65:
               while (true) {
                  int var10000;
                  switch (var3) {
                     case -1832285891:
                        var10000 = (
                              v((var2 | var3 ^ var7) ^ var3 ^ -1045379313, (var1 | var3 ^ var7) ^ (var2 | var3 ^ var7) ^ var3 ^ 90544308)
                                 ^ v((var2 | var3 ^ var7) ^ var3 ^ -1045379314, (var1 | var3 ^ var7) ^ (var2 | var3 ^ var7) ^ var3 ^ -1138788344)
                           )
                           + v((var2 | var3 ^ var7) ^ var3 ^ -1045379311, (var1 | var3 ^ var7) ^ (var2 | var3 ^ var7) ^ var3 ^ -1753769555);
                        break;
                     case -1830360242:
                        var2 ^= var3 ^ -648066615;
                        break label65;
                     case -1802798790:
                        break label69;
                     case -1659107674:
                        var2 ^= var3 ^ 817400631;
                        var3 = (var1 | var4) ^ -281104672;
                        continue;
                     case -1646515430:
                        switch (var2) {
                           case -1461906852:
                              var3 = (var1 | var4) ^ 1401734648;
                              continue;
                           case -157417516:
                              var3 = (var1 | var4) ^ -284046189;
                              continue;
                           case 815840371:
                           default:
                              var3 = (var1 | var4) ^ 1506575609;
                              continue;
                        }
                     case -1450098709:
                        if (this.mc.field_1724 == null) {
                           var3 = (var1 | var4) ^ -1006529631;
                        } else {
                           var3 = (var1 | var4) ^ -1014534749;
                        }
                        continue;
                     case -1446932608:
                        var10000 = -(
                           v((var2 | var3 ^ var5) ^ var3 ^ -88555091, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -1396191123)
                              + v((var2 | var3 ^ var5) ^ var3 ^ -88555090, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ 185893258)
                        );
                        break;
                     case -1186424562:
                        if (!this.mc.field_1724.method_6047().method_31574(class_1802.field_8288)) {
                           var3 = (var1 | var4) ^ -377725209;
                           continue;
                        }
                        break label67;
                     case -1175014276:
                        var2 ^= var3 ^ -459362484;
                        var3 = (var1 | var4) ^ -1982469631;
                        continue;
                     case -1099937154:
                        var2 ^= var3 ^ -1080561331;
                        var3 = (var1 | var4) ^ 1600945115;
                        continue;
                     case -413261398:
                        var3 = (var1 | var4) ^ -734615459;
                        continue;
                     case -199045668:
                        return (boolean)(v((var2 | var3 ^ var6) ^ var3 ^ 124948457, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ -922828607)
                           - v((var2 | var3 ^ var6) ^ var3 ^ 124948462, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ -1262230807)
                           + v((var2 | var3 ^ var6) ^ var3 ^ 124948463, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ -2132215766));
                     case 580606982:
                        if (!this.mc.field_1724.method_6079().method_31574(class_1802.field_8288)) {
                           var3 = (var1 | var4) ^ 1515243392;
                           continue;
                        }
                        break label67;
                     case 607888164:
                        var2 ^= var3 ^ -164477225;
                        break label69;
                     case 665313373:
                        var3 = (var1 | var4) ^ -994066733;
                        continue;
                     case 779870757:
                        var2 ^= var3 ^ -2082508876;
                        break label65;
                     default:
                        continue;
                  }

                  while (true) {
                     switch (var2) {
                        case -608203370:
                           var2 ^= 1121045918;
                           return (boolean)var10000;
                        case 91856845:
                        default:
                           var2 ^= 397417851;
                           return (boolean)var10000;
                        case 576787350:
                           var2 ^= -1231952546;
                     }
                  }
               }

               var3 = (var1 | var4) ^ -1700198793;
            }

            var3 = (var1 | var4) ^ -521461381;
         }

         var3 = (var1 | var4) ^ -534049593;
      }
   }

   private int n(class_1703 var1) {
      int var8 = -691573659;
      int var7 = -1564760656;
      int var4 = E & -691573659 ^ G ^ -1616231235;
      int var6 = 0;
      int var5 = (var4 | var8) ^ 1327634682;
      int var2 = var1.field_7761.size()
         - (
            (
                  v((var5 | var8) ^ -244511609, (var4 | var8) ^ (var5 | var8) ^ -1502474934)
                     ^ v((var5 | var8) ^ -244511612, (var4 | var8) ^ (var5 | var8) ^ 822667181)
               )
               + v((var5 | var8) ^ -244511611, (var4 | var8) ^ (var5 | var8) ^ 609355306)
         );
      int var3 = (
            v((var5 | var8) ^ -244511614, (var4 | var8) ^ (var5 | var8) ^ 2057637742)
               ^ v((var5 | var8) ^ -244511613, (var4 | var8) ^ (var5 | var8) ^ -268832443)
         )
         + v((var5 | var8) ^ -244511616, (var4 | var8) ^ (var5 | var8) ^ 1451881871);

      label38:
      while (true) {
         var6 = (var4 | var8) ^ -733067231;

         while (true) {
            switch (var6) {
               case -2041729506:
                  return var3;
               case -1464064102:
                  if (var1.method_7611(var3).method_7677().method_7960()) {
                     var6 = (var4 | var8) ^ -134165109;
                  } else {
                     var6 = (var4 | var8) ^ -1736059624;
                  }
                  break;
               case -1395014612:
                  var3++;
                  continue label38;
               case -526683988:
                  if (var3 < var2) {
                     var6 = (var4 | var8) ^ -1240876811;
                  } else {
                     var6 = (var4 | var8) ^ -2022506487;
                  }
                  break;
               case 248455278:
                  var5 ^= var6 ^ 1449085484;
                  var6 = (var4 | var8) ^ 1887585275;
                  break;
               case 578921924:
                  var5 ^= var6 ^ -619079084;
                  var6 = (var4 | var8) ^ 374644041;
                  break;
               case 1086739728:
                  var5 ^= var6 ^ -588995098;
                  var6 = (var4 | var8) ^ 1584646783;
                  break;
               case 1850358013:
                  var5 ^= var6 ^ 200341403;
                  var6 = (var4 | var8) ^ 1511401929;
                  break;
               case 1908207084:
                  var5 ^= var6 ^ -1203856825;
                  var6 = (var4 | var8) ^ -2102189008;
                  break;
               case 1954335189:
                  return (
                        v((var5 | var6 ^ var7) ^ var6 ^ -1526086322, (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ 2135620973)
                           ^ v((var5 | var6 ^ var7) ^ var6 ^ -1526086287, (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ 1105674238)
                     )
                     - v((var5 | var6 ^ var7) ^ var6 ^ -1526086288, (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ 83009303);
            }
         }
      }
   }

   private static int v(int var0, int var1) {
      int var4 = -862597321;
      int var3 = G ^ 297970328;
      int var2 = F[var0 ^ (var3 | var4) ^ -529187306] ^ var1 ^ var0;
      var2 ^= (var3 | var4) ^ -285758749;
      var2 -= (var3 | var4) ^ -285797531;
      var2 += (var3 | var4) ^ -285756785;
      var2 -= (var3 | var4) ^ -285754539;
      var2 += (var3 | var4) ^ -285745835;
      var2 -= (var3 | var4) ^ -285758895;
      var2 += (var3 | var4) ^ -285778749;
      return var2 ^ (var3 | var4) ^ -285781551;
   }

   public AutoFillOrderModule() {
      int var3 = 385558205;
      int var1 = E & 385558205 ^ G ^ -1076388605;
      int var2 = (var1 | var3) ^ 641695305;
      super(
         HwellAddon.HWELLADDON_CUSTOM,
         "hwell-auto-fill-order",
         "Auto fill order: /order target → tìm item GUI → fill inv → submit."
      );
      this.n = this.settings.getDefaultGroup();
      this.o = this.settings.createGroup("Speed");
      this.i = this.settings.createGroup("Safety");
      this.h = this.n
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("fill-method"))
                     .description(
                        "SHIFT_CLICK: batch QUICK_MOVE (nhanh).\\"
                     ))
                  .defaultValue(com.hwell.hwelladdon.modules.AutoFillMove.SHIFT_CLICK))
               .build()
         );
      this.z = this.n
         .add(
            ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                        .name("target"))
                     .description("Target cho lệnh /order. VD 'sand' → /order sand"))
                  .defaultValue("sand"))
               .build()
         );
      this.e = this.n
         .add(
            ((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
                        .name("items"))
                     .description("Item ID cần dò trong GUI và inv."))
                  .defaultValue(List.of(class_1802.field_8858)))
               .build()
         );
      this.g = this.n
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("continuous"))
                     .description("Bật = chạy mãi.\\"))
                  .defaultValue(true))
               .build()
         );
      this.s = this.n
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                           .name("loop-count"))
                        .description(
                           "Số lần tối đa (1 - 1,000,000). Chỉ dùng khi continuous OFF."
                        ))
                     .defaultValue(v((var2 | var3) ^ 2021236539, (var1 | var3) ^ (var2 | var3) ^ -770929897)))
                  .range(1, v((var2 | var3) ^ 2021236536, (var1 | var3) ^ (var2 | var3) ^ 2066698746))
                  .sliderRange(1, v((var2 | var3) ^ 2021236537, (var1 | var3) ^ (var2 | var3) ^ 1295985110))
                  .noSlider()
                  .visible(
                     () -> {
                        int var6 = -1734786188;
                        int var5 = -1115520761;
                        int var4 = -1801605571;
                        int var1x = E & -1115520761 ^ G ^ 683863866;
                        int var3x = 0;
                        int var2x = (var1x | var5) ^ 1498314375;
                        var3x = (var1x | var5) ^ -1322071701;

                        int var10000;
                        label24:
                        while (true) {
                           switch (var3x) {
                              case -1570918591:
                                 var2x ^= var3x ^ -994010493;
                                 var3x = (var1x | var5) ^ -621279916;
                                 break;
                              case 10168236:
                                 var2x ^= var3x ^ 1711673966;
                                 var3x = (var1x | var5) ^ -688068579;
                                 break;
                              case 622576243:
                                 var10000 = (
                                       v((var2x | var3x ^ var6) ^ var3x ^ -701778202, (var1x | var3x ^ var6) ^ (var2x | var3x ^ var6) ^ var3x ^ 1489156512)
                                          ^ v(
                                             (var2x | var3x ^ var6) ^ var3x ^ -701778207, (var1x | var3x ^ var6) ^ (var2x | var3x ^ var6) ^ var3x ^ -1503679569
                                          )
                                    )
                                    + v((var2x | var3x ^ var6) ^ var3x ^ -701778208, (var1x | var3x ^ var6) ^ (var2x | var3x ^ var6) ^ var3x ^ -2143458827);
                                 break label24;
                              case 689909562:
                                 var10000 = (
                                       v((var2x | var3x ^ var4) ^ var3x ^ -634430550, (var1x | var3x ^ var4) ^ (var2x | var3x ^ var4) ^ var3x ^ 4541368)
                                          ^ v((var2x | var3x ^ var4) ^ var3x ^ -634430549, (var1x | var3x ^ var4) ^ (var2x | var3x ^ var4) ^ var3x ^ -56600328)
                                    )
                                    - v((var2x | var3x ^ var4) ^ var3x ^ -634430556, (var1x | var3x ^ var4) ^ (var2x | var3x ^ var4) ^ var3x ^ 249392425);
                                 break label24;
                              case 1322323532:
                                 if (!(Boolean)this.g.get()) {
                                    var3x = (var1x | var5) ^ 1572759654;
                                 } else {
                                    var3x = (var1x | var5) ^ -8855413;
                                 }
                           }
                        }

                        var2x ^= 433236651;
                        return (boolean)var10000;
                     }
                  ))
               .build()
         );
      this.d = this.o
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("delay"))
                     .description("Delay giữa các thao tác (ms)."))
                  .defaultValue(v((var2 | var3) ^ 2021236534, (var1 | var3) ^ (var2 | var3) ^ 685349167)))
               .range(0, v((var2 | var3) ^ 2021236535, (var1 | var3) ^ (var2 | var3) ^ 1934653581))
               .sliderRange(0, v((var2 | var3) ^ 2021236532, (var1 | var3) ^ (var2 | var3) ^ -997350957))
               .build()
         );
      this.r = this.o
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("stacks-per-tick"))
                     .description("Số stack move mỗi tick."))
                  .defaultValue(v((var2 | var3) ^ 2021236533, (var1 | var3) ^ (var2 | var3) ^ -1135374979)))
               .range(1, v((var2 | var3) ^ 2021236530, (var1 | var3) ^ (var2 | var3) ^ 1837036183))
               .sliderRange(1, v((var2 | var3) ^ 2021236531, (var1 | var3) ^ (var2 | var3) ^ -710582872))
               .build()
         );
      this.A = this.i
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("turn-off-on-hurt"))
                     .description("Tắt khi bị đánh."))
                  .defaultValue(true))
               .build()
         );
      this.p = this.i
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("turn-off-on-totem-pop"))
                     .description("Tắt khi vỡ Totem."))
                  .defaultValue(true))
               .build()
         );
      this.f = com.hwell.hwelladdon.modules.FillOrderStep.SENDING_CMD;
      this.b = 0;
      this.q = 0;
      this.D = 0;
      this.j = 0;
      this.C = 0;
      this.m = 0;
      this.u = -1;
      this.c = false;
   }

   public void onDeactivate() {
      int var4 = -238553410;
      int var1 = E & -238553410 ^ G ^ -1633387953;
      int var3 = 0;
      int var2 = (var1 | var4) ^ -1970457074;
      var3 = (var1 | var4) ^ -2010027437;

      while (true) {
         switch (var3) {
            case -1431783894:
               this.mc.field_1724.method_7346();
               break;
            case 152302685:
               return;
            case 482955450:
               var3 = (var1 | var4) ^ 1534018004;
               continue;
            case 663380788:
               var2 ^= var3 ^ -114015444;
               var3 = (var1 | var4) ^ -120323165;
               continue;
            case 1023124090:
               var3 = (var1 | var4) ^ -1448589122;
               continue;
            case 1483718464:
               if (this.mc.field_1724.field_7512 != this.mc.field_1724.field_7498) {
                  var3 = (var1 | var4) ^ -317806780;
                  continue;
               }
               break;
            case 2046205357:
               this.f = com.hwell.hwelladdon.modules.FillOrderStep.SENDING_CMD;
               if (this.mc.field_1724 != null) {
                  var3 = (var1 | var4) ^ -851683964;
                  continue;
               }
               break;
            default:
               continue;
         }

         var3 = (var1 | var4) ^ -699558710;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private int q(class_1703 var1) {
      int var21 = -867781956;
      int var20 = 1563266503;
      int var19 = -188786317;
      int var18 = -1047941340;
      int var17 = -1563741849;
      int var16 = -432282300;
      int var15 = 395501540;
      int var14 = 1192606280;
      int var13 = -241405479;
      int var12 = -82926535;
      int var11 = 1063370604;
      int var8 = E & -1563741849 ^ G ^ -135433665;
      int var10 = 0;
      int var9 = (var8 | var17) ^ -1974655301;
      class_1799 var2 = this.mc.field_1724.field_7512.method_34255();
      if (var2.method_7960()) {
         var10 = (var8 | var17) ^ 2092392700;
      } else {
         var10 = (var8 | var17) ^ 167809758;
      }

      while (true) {
         switch (var10) {
            case -1597019719:
               var9 ^= var10 ^ 132639803;
               var10 = (var8 | var17) ^ -1002276676;
               break;
            case -696738917:
               var9 ^= var10 ^ 496125775;
               var10 = (var8 | var17) ^ 1428768711;
               break;
            case -1655648:
               int var22 = this.f(var1);
               if (var22
                  == (
                     v((var9 | var10 ^ var20) ^ var10 ^ 445611008, (var8 | var10 ^ var20) ^ (var9 | var10 ^ var20) ^ var10 ^ 996252212)
                           + v((var9 | var10 ^ var20) ^ var10 ^ 445611009, (var8 | var10 ^ var20) ^ (var9 | var10 ^ var20) ^ var10 ^ -1917149687)
                        ^ v((var9 | var10 ^ var20) ^ var10 ^ 445611038, (var8 | var10 ^ var20) ^ (var9 | var10 ^ var20) ^ var10 ^ -1613788542)
                  )) {
                  var10 = (var8 | var17) ^ -2132550130;
               } else {
                  var10 = (var8 | var17) ^ 504996141;
               }

               while (true) {
                  switch (var10) {
                     case -1261020598:
                        var9 ^= var10 ^ 1076437738;
                        var10 = (var8 | var17) ^ -54815885;
                        break;
                     case 707536233:
                        var9 ^= var10 ^ -60040973;
                        var10 = (var8 | var17) ^ -297849020;
                        break;
                     case 1156633635:
                        return -(
                           v((var9 | var10 ^ var16) ^ var10 ^ -174204924, (var8 | var10 ^ var16) ^ (var9 | var10 ^ var16) ^ var10 ^ -323956834)
                              ^ v((var9 | var10 ^ var16) ^ var10 ^ -174204921, (var8 | var10 ^ var16) ^ (var9 | var10 ^ var16) ^ var10 ^ -1839108056)
                        );
                     case 1450469396:
                        this.mc
                           .field_1761
                           .method_2906(
                              var1.field_7763,
                              var22,
                              v((var9 | var10 ^ var19) ^ var10 ^ -416686039, (var8 | var10 ^ var19) ^ (var9 | var10 ^ var19) ^ var10 ^ 970265911)
                                 + v((var9 | var10 ^ var19) ^ var10 ^ -416686034, (var8 | var10 ^ var19) ^ (var9 | var10 ^ var19) ^ var10 ^ -1326992241)
                                 - v((var9 | var10 ^ var19) ^ var10 ^ -416686033, (var8 | var10 ^ var19) ^ (var9 | var10 ^ var19) ^ var10 ^ 909203391),
                              class_1713.field_7790,
                              this.mc.field_1724
                           );
                        this.mc
                           .field_1761
                           .method_2906(
                              var1.field_7763,
                              var22,
                              -v((var9 | var10 ^ var19) ^ var10 ^ -416686036, (var8 | var10 ^ var19) ^ (var9 | var10 ^ var19) ^ var10 ^ 91687763)
                                 - v((var9 | var10 ^ var19) ^ var10 ^ -416686035, (var8 | var10 ^ var19) ^ (var9 | var10 ^ var19) ^ var10 ^ -1463406415),
                              class_1713.field_7793,
                              this.mc.field_1724
                           );
                        this.b = -(
                           v((var9 | var10 ^ var19) ^ var10 ^ -416686046, (var8 | var10 ^ var19) ^ (var9 | var10 ^ var19) ^ var10 ^ 907407554)
                              + v((var9 | var10 ^ var19) ^ var10 ^ -416686045, (var8 | var10 ^ var19) ^ (var9 | var10 ^ var19) ^ var10 ^ 1673560093)
                        );
                        return v((var9 | var10 ^ var19) ^ var10 ^ -416686048, (var8 | var10 ^ var19) ^ (var9 | var10 ^ var19) ^ var10 ^ 1163181531)
                           + v((var9 | var10 ^ var19) ^ var10 ^ -416686047, (var8 | var10 ^ var19) ^ (var9 | var10 ^ var19) ^ var10 ^ -628711342)
                           + v((var9 | var10 ^ var19) ^ var10 ^ -416686042, (var8 | var10 ^ var19) ^ (var9 | var10 ^ var19) ^ var10 ^ -796654970);
                  }
               }
            case 1854768091:
               int var3 = -v((var9 | var10 ^ var21) ^ var10 ^ -941356168, (var8 | var10 ^ var21) ^ (var9 | var10 ^ var21) ^ var10 ^ -397299750)
                  - v((var9 | var10 ^ var21) ^ var10 ^ -941356165, (var8 | var10 ^ var21) ^ (var9 | var10 ^ var21) ^ var10 ^ 1573979377);
               int var4 = (Integer)this.r.get();

               label110:
               while (true) {
                  var10 = (var8 | var17) ^ 1944436950;

                  while (true) {
                     label122: {
                        switch (var10) {
                           case -1817737639:
                              class_1799 var5 = this.mc.field_1724.field_7512.method_34255();
                              if (var5.method_7960()) {
                                 var10 = (var8 | var17) ^ -714203685;
                              } else {
                                 var10 = (var8 | var17) ^ 545335286;
                              }
                              break;
                           case -651543631:
                              var9 ^= var10 ^ 128102299;
                              var10 = (var8 | var17) ^ 1393662548;
                              continue;
                           case -102866637:
                              if (var3 < var4) {
                                 var10 = (var8 | var17) ^ -121715957;
                                 continue;
                              }
                              break label122;
                           case 1270064190:
                              var9 ^= var10 ^ 570784237;
                              var10 = (var8 | var17) ^ -217420231;
                              continue;
                           case 1383151724:
                              var9 ^= var10 ^ 1722625636;
                              var10 = (var8 | var17) ^ 963149118;
                              continue;
                           case 1506121054:
                              return v((var9 | var10 ^ var12) ^ var10 ^ -443001452, (var8 | var10 ^ var12) ^ (var9 | var10 ^ var12) ^ var10 ^ 1128041497)
                                 + v((var9 | var10 ^ var12) ^ var10 ^ -443001451, (var8 | var10 ^ var12) ^ (var9 | var10 ^ var12) ^ var10 ^ -1046157081)
                                 - v((var9 | var10 ^ var12) ^ var10 ^ -443001450, (var8 | var10 ^ var12) ^ (var9 | var10 ^ var12) ^ var10 ^ 1193673172);
                           default:
                              continue;
                        }

                        while (true) {
                           switch (var10) {
                              case -1974543215:
                                 var9 ^= var10 ^ -827755659;
                                 var10 = (var8 | var17) ^ 529929700;
                                 break;
                              case -1252397437:
                                 int var6 = this.n(var1);
                                 if (var6
                                    == -(
                                       v((var9 | var10 ^ var15) ^ var10 ^ 268462754, (var8 | var10 ^ var15) ^ (var9 | var10 ^ var15) ^ var10 ^ -1566683158)
                                          - v((var9 | var10 ^ var15) ^ var10 ^ 268462685, (var8 | var10 ^ var15) ^ (var9 | var10 ^ var15) ^ var10 ^ 782975934)
                                    )) {
                                    var10 = (var8 | var17) ^ 132479908;
                                 } else {
                                    var10 = (var8 | var17) ^ 1593289824;
                                 }

                                 while (true) {
                                    switch (var10) {
                                       case -1389723453:
                                          var9 ^= var10 ^ 836647776;
                                          var10 = (var8 | var17) ^ -913480412;
                                          break;
                                       case -438400209:
                                          this.mc
                                             .field_1761
                                             .method_2906(
                                                var1.field_7763,
                                                var6,
                                                (
                                                      v(
                                                            (var9 | var10 ^ var14) ^ var10 ^ 1287062392,
                                                            (var8 | var10 ^ var14) ^ (var9 | var10 ^ var14) ^ var10 ^ -842196727
                                                         )
                                                         ^ v(
                                                            (var9 | var10 ^ var14) ^ var10 ^ 1287062395,
                                                            (var8 | var10 ^ var14) ^ (var9 | var10 ^ var14) ^ var10 ^ -1852038403
                                                         )
                                                   )
                                                   + v(
                                                      (var9 | var10 ^ var14) ^ var10 ^ 1287062394,
                                                      (var8 | var10 ^ var14) ^ (var9 | var10 ^ var14) ^ var10 ^ 383401003
                                                   ),
                                                class_1713.field_7790,
                                                this.mc.field_1724
                                             );
                                          var3++;
                                          continue label110;
                                       case -197634297:
                                          var9 ^= var10 ^ 1519090369;
                                          var10 = (var8 | var17) ^ 1326542920;
                                          break;
                                       case 1665310275:
                                          int var7 = this.g(var1);
                                          if (var7
                                             != -v(
                                                   (var9 | var10 ^ var18) ^ var10 ^ -634417124,
                                                   (var8 | var10 ^ var18) ^ (var9 | var10 ^ var18) ^ var10 ^ 822974553
                                                )
                                                - v(
                                                   (var9 | var10 ^ var18) ^ var10 ^ -634417121,
                                                   (var8 | var10 ^ var18) ^ (var9 | var10 ^ var18) ^ var10 ^ -1307929247
                                                )) {
                                             var10 = (var8 | var17) ^ 2086197767;
                                          } else {
                                             var10 = (var8 | var17) ^ 425312669;
                                          }

                                          while (true) {
                                             switch (var10) {
                                                case -1649766901:
                                                   return v(
                                                            (var9 | var10 ^ var11) ^ var10 ^ 1623428307,
                                                            (var8 | var10 ^ var11) ^ (var9 | var10 ^ var11) ^ var10 ^ 866778668
                                                         )
                                                         - v(
                                                            (var9 | var10 ^ var11) ^ var10 ^ 1623428306,
                                                            (var8 | var10 ^ var11) ^ (var9 | var10 ^ var11) ^ var10 ^ 2047030592
                                                         )
                                                      ^ v(
                                                         (var9 | var10 ^ var11) ^ var10 ^ 1623428317,
                                                         (var8 | var10 ^ var11) ^ (var9 | var10 ^ var11) ^ var10 ^ 930592464
                                                      );
                                                case -1282000134:
                                                   var9 ^= var10 ^ 1972573720;
                                                   var10 = (var8 | var17) ^ 929396076;
                                                   break;
                                                case -694738592:
                                                   var10 = (var8 | var17) ^ -107430951;
                                                   break;
                                                case 1398227134:
                                                   this.mc
                                                      .field_1761
                                                      .method_2906(
                                                         var1.field_7763,
                                                         var7,
                                                         (
                                                               v(
                                                                     (var9 | var10 ^ var13) ^ var10 ^ -365277469,
                                                                     (var8 | var10 ^ var13) ^ (var9 | var10 ^ var13) ^ var10 ^ -1467514280
                                                                  )
                                                                  ^ v(
                                                                     (var9 | var10 ^ var13) ^ var10 ^ -365277468,
                                                                     (var8 | var10 ^ var13) ^ (var9 | var10 ^ var13) ^ var10 ^ -193412542
                                                                  )
                                                            )
                                                            + v(
                                                               (var9 | var10 ^ var13) ^ var10 ^ -365277467,
                                                               (var8 | var10 ^ var13) ^ (var9 | var10 ^ var13) ^ var10 ^ -1971162871
                                                            ),
                                                         class_1713.field_7790,
                                                         this.mc.field_1724
                                                      );
                                                   var10 = (var8 | var17) ^ 425312669;
                                             }
                                          }
                                    }
                                 }
                              case -287909914:
                                 break label122;
                              case 2141316796:
                                 var9 ^= var10 ^ 1266544820;
                                 var10 = (var8 | var17) ^ 1142500481;
                           }
                        }
                     }

                     var10 = (var8 | var17) ^ -511942823;
                  }
               }
         }
      }
   }

   private boolean r(class_1792 var1) {
      int var2 = E & 429031621 ^ G ^ 2059324089;
      return ((List)this.e.get()).contains(var1);
   }

   static {
      int var2 = -1759817072;
      int var1 = 0;
      int var0 = G ^ -1255512597;
      var1 = var2 ^ -1937230704;

      while (true) {
         switch (var1) {
            case -637094313:
               var0 ^= var1 ^ -1444736789;
               var1 = var2 ^ -1734171866;
               break;
            case 263844278:
               byte var10000 = 0;
               var0 ^= -1881682115;
               F = new int[(var0 | var2) ^ -1220806904];
               var0 ^= 2102664895;
               byte var10001 = 0;
               byte[] var10002 = "^ß\u0086Èn\u000f=ïÉCÓ\u0012òé\u0000\u009a\u0097\u0011D{\"uA!êüöfé}Æâ\u001d\u000fW\u0000\u0087Fn\u0010\u0004×\u0088é´\u0098PÅ4:ä\ryÆ\u009clöÊ\u007f£\u0087õ\u008a\r.X\u0018ËÝ¬\u008eáè\u0087âk¿RlX\u0015hN92Ïì\u008e\bçïùZiÕ\u0013ó>\u0014·P\u0017Ùãpü\u0099ï\u0004\u0016\u007f;\u0018\u0019[yc¬Þâ9Ì/Mæ\u0093+¥¾û\u0013\u0016í\u0006Fæ*÷\u008e\u001d\u008eú_Ïá\u00139\u008bjö\\lD±\bøîqP|·¾ûÎ\u0002jè;\u0018\u0080¶-]{\u0017\u008bü7ïCáù\u007fÑn¦æ\u0089h\u000b¶\"ôÉH\u0001êÜö\u008a\u009bVýÍÞæÚ\u0000î;aùXÊ\u009fo§\u001b\t\u009cyà/ZíÌ]th~ø!¹·h´/\u0019´\u0094}¨ëôÞ|rüâ\u0094\u0018¸sÀÀ3\u000b\u0094\u00991³p\u001bq\u008b9g\u000e¨kê@\u000eÒ?\u0095½hYY\u001ci\u009a\u0012½\u008d«\u0014\u0081\u0097\bå%S\u009dgrÏj¨\u009f\f\u0010G1\u009b4\u001câ\u008b\u001dìrTòd\u0014>åû½ ¡¶¥\u0082PËý¯\u0096»]º)¢´WUr÷\u00058\u009b1ñ5¥B\u0092\u008f¤\u0012éÐ\nù|/S\u008eú\r\u008c\u008a\u008cw#\u000e´¸\u00175À2\u0002¶\u0083\u007f3ðÆ*0Kç\u0010cdÆ\u0097ZY\u0002\u008cV\u0088\u0091Óê·s¨QJôªùãÆ2]ÕÇ\bL°!¸ºë¨Jí\\u\u0083Ð$«¬\u009eõ\u0086ÓFM]|x\u0094\u001e\t1âQ1íu\u001d®`Ã\u009caº½MÞ\u000fZM¤\u0089r¦\u0089+\u001cr\u008dÊ\u009e\u009b\u00936ÌÔ\u007f1N,õ£ä9¢«ß$Ü:X\u0086F1\u000fb¶Yc\u008e¤i)ð¨©.`\u0010+¢U\u001c\u008f£O\u009d¯ß¶\u0017}PUð0û¯Z\u008btþa©Á\u009b¯L3¤¨_\u0013k\u0005ø\u0014]\u0081\u000eéa\u0087\t\u0018Nu\u0086ipöf9\u0086\u009e¨jb\u008aÝÕO¿k®\\ý\u0013éIi÷Ä>fETµÇ\u009eaØ^Z\u0087<»Á¾³ëÄÆ6Iÿ\u001a\u001beÉq±\\4÷kì&¥%U&\u001f0\u0019\u0097Æ)ùe\t´\u0091?\u0007\u00ad\u009eÇ¹ü\u00ad\u008c4ß\u008bàê\u0093Q\u0080\u008a!Â+{\u001c×w\u0095²`\u0018¹\f$s÷Ú\u0093\u0000}9Û\u0084Å¯aáVjå\u0001\u0084\u001c\u0091\u001eZÏ`dx&ç§\t¤\u007f»\u0011n\b6o\u008b·\u0004Ð\u0007\u0017³1J\u001a³WÌa5\u0012\u0087¿¬¥ò4 \u008fcw¸Dv\b¹¥\bô\u0006å!û·¼C3ãÕ\u0098\u009f\u0093\u0086Ô(¹çÑF\u0086\u000e\u001a&sw\u0087ò\u0011\"Ìz¾â?YÛ°£\bE1ô%=Z;G%@\u0004à\u0096SÞ\u008c÷Ù\u0004v¬¦¤\u0088ÌfÊò\u0006u¾Ùí\u0092'!õ~bt\u008c\u0094\u0016\u009bÃzs%y¤\u001a\u0089\u009bB\u0099\u0015\b#ÿ\u0010DJ÷\u0014T\u001c\u009e\u0016Øº,I\u0089ØikÁ\u008d¡ý¨Âº¶Óã\u0000§å\u0090P\u000bO\u008a£Ô]\u0080\u0086\"Q\n\nF±ÓAF×4ëü\u0081&F\u001f¹Û\u001f\u0017CágÇ\u009fv\u001e\u001azl\u001c;·\u0082e\u000fD\u0088ÖÀ\u0000'Züæ0Í r\u001dP¸\u001e¥å\fà)*]\u001a\u0019s~u\u0017=©Ñ`\u0087Äg|\u009d\u0084*\u0012\u008e\u0088\\ÕKp8\u001cc¤C4\u0082\u008cr\u0002\u0006ØsTe\"YvÛÜ&¾\u0094\"\u0005bþbC\u000em\rx!1ö\u001fàãúC"
                  .getBytes("ISO-8859-1");

               int var32;
               int var41;
               do {
                  var0 ^= 1385623225;
                  var0 ^= -1959199066;
                  var41 = (var10002[var10001] & 255) << 24;
                  var0 ^= -525525386;
                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= 1882273687;
                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= 1356617121;
                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= -2044242236;
                  var41 |= var10005 | var10006 | var10007;
                  var0 ^= 248553476;
                  var10005 = (var0 | var2) ^ 139297520 ^ E;
                  var0 ^= 1679186576;
                  F[var10000] = var41 ^ var10005;
                  var10000 += 1;
                  var32 = var10001 + 4;
                  var10001 += 4;
                  var41 = var10002.length;
                  var0 ^= -183517169;
               } while (var32 < var41);

               var0 ^= -189640468;
               B = v((var0 | var2) ^ -1319302429, var2 ^ (var0 | var2) ^ -1531290479);
               y = v((var0 | var2) ^ -1319302430, var2 ^ (var0 | var2) ^ -1841428382);
               x = v((var0 | var2) ^ -1319302427, var2 ^ (var0 | var2) ^ -1000476082);
               w = v((var0 | var2) ^ -1319302428, var2 ^ (var0 | var2) ^ -421327824);
               v = v((var0 | var2) ^ -1319302425, var2 ^ (var0 | var2) ^ 783086138);
               t = v((var0 | var2) ^ -1319302426, var2 ^ (var0 | var2) ^ -221859208);
               l = v((var0 | var2) ^ -1319302423, var2 ^ (var0 | var2) ^ -1638539923);
               k = v((var0 | var2) ^ -1319302424, var2 ^ (var0 | var2) ^ -1324800499);
               a = v((var0 | var2) ^ -1319302421, var2 ^ (var0 | var2) ^ 1893411440);
               return;
            case 462644736:
               var1 = var2 ^ 1293804743;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @EventHandler
   private void u(Pre var1) {
      int var37 = -262463589;
      int var36 = 162031307;
      int var35 = 764914383;
      int var34 = -1200387252;
      int var33 = -1587041700;
      int var32 = 347693955;
      int var31 = 1794892285;
      int var30 = -274274142;
      int var29 = -2084852476;
      int var28 = 1276778159;
      int var27 = 735884619;
      int var26 = -1696560997;
      int var25 = 1294832398;
      int var24 = -76122774;
      int var23 = 1586092161;
      int var22 = 1412449841;
      int var21 = 1209151988;
      int var20 = 754709845;
      int var19 = 553097566;
      int var18 = -198528714;
      int var17 = 632058179;
      int var16 = 1548533920;
      int var15 = -1202468627;
      int var14 = 336048313;
      int var13 = 1179023903;
      int var10 = E & 764914383 ^ G ^ -124689016;
      int var12 = 0;
      int var11 = (var10 | var35) ^ -1272884542;
      var12 = (var10 | var35) ^ 1381190207;

      while (true) {
         label680:
         while (true) {
            switch (var12) {
               case -1974033587:
                  var12 = (var10 | var35) ^ 1523944460;
                  continue;
               case -1960566458:
                  if (this.mc.field_1724.field_6235 > 0) {
                     var12 = (var10 | var35) ^ 1435967701;
                     continue;
                  }
                  break;
               case -1357007316:
                  if (this.mc.field_1687 != null) {
                     var12 = (var10 | var35) ^ 965541708;
                     continue;
                  }
                  break label680;
               case -894445096:
                  var11 ^= var12 ^ 748215802;
                  var12 = (var10 | var35) ^ -842996274;
                  continue;
               case -495514863:
                  boolean var2 = this.l();
                  if ((Boolean)this.p.get()) {
                     var12 = (var10 | var35) ^ -854837400;
                  } else {
                     var12 = (var10 | var35) ^ -345969939;
                  }

                  while (true) {
                     switch (var12) {
                        case -1920970790:
                           class_1703 var3 = this.mc.field_1724.field_7512;
                           if (var3 != this.mc.field_1724.field_7498) {
                              var12 = (var10 | var35) ^ 1942300107;
                           } else {
                              var12 = (var10 | var35) ^ 725613833;
                           }

                           int var10000;
                           label628:
                           while (true) {
                              switch (var12) {
                                 case -1284072375:
                                    var11 ^= var12 ^ 1946920276;
                                    break;
                                 case -739798848:
                                    var11 ^= var12 ^ 1478261598;
                                 case 76026838:
                                    var12 = (var10 | var35) ^ -1034995961;
                                    continue;
                                 case -302458408:
                                    switch (var11) {
                                       case -1573799620:
                                       default:
                                          var12 = (var10 | var35) ^ -61833697;
                                          continue;
                                       case -722131803:
                                          var12 = (var10 | var35) ^ 153966962;
                                          continue;
                                       case 1023474992:
                                          var12 = (var10 | var35) ^ -1665043818;
                                          continue;
                                    }
                                 case 105586564:
                                    var10000 = -v(
                                          (var11 | var12 ^ var27) ^ var12 ^ 897450339, (var10 | var12 ^ var27) ^ (var11 | var12 ^ var27) ^ var12 ^ 936204600
                                       )
                                       + v((var11 | var12 ^ var27) ^ var12 ^ 897450336, (var10 | var12 ^ var27) ^ (var11 | var12 ^ var27) ^ var12 ^ -1323833047);
                                    break label628;
                                 case 647673773:
                                    var11 ^= var12 ^ -943161768;
                                    break;
                                 case 959367500:
                                    var10000 = (
                                          v((var11 | var12 ^ var32) ^ var12 ^ 169596836, (var10 | var12 ^ var32) ^ (var11 | var12 ^ var32) ^ var12 ^ -9407437)
                                             ^ v(
                                                (var11 | var12 ^ var32) ^ var12 ^ 169596837,
                                                (var10 | var12 ^ var32) ^ (var11 | var12 ^ var32) ^ var12 ^ -576508685
                                             )
                                       )
                                       - v((var11 | var12 ^ var32) ^ var12 ^ 169596842, (var10 | var12 ^ var32) ^ (var11 | var12 ^ var32) ^ var12 ^ -746504683);
                                    break label628;
                                 case 1191402087:
                                    var12 = (var10 | var35) ^ 704442715;
                                    continue;
                                 case 1551026964:
                                    var11 ^= var12 ^ -1121975583;
                                    var12 = (var10 | var35) ^ 379135891;
                                 default:
                                    continue;
                              }

                              var12 = (var10 | var35) ^ 1756673208;
                           }

                           var11 ^= -1188880398;
                           int var4 = var10000;

                           var12 = switch (this.f) {
                              case SUBMIT_CLOSE_FINAL -> (var10 | var35) ^ 1867950615;
                              case VERIFY_CLICK -> (var10 | var35) ^ -715985099;
                              case SUBMIT_CLICK -> (var10 | var35) ^ -496419151;
                              case SENDING_CMD -> (var10 | var35) ^ 784856448;
                              case FILLING -> (var10 | var35) ^ 2059078834;
                              case SUBMIT_CLOSE_1 -> (var10 | var35) ^ -1215970882;
                              case LOOP_BACK -> (var10 | var35) ^ 1299642285;
                              case FINDING_TARGET -> (var10 | var35) ^ -144306738;
                              case WAITING_GUI -> (var10 | var35) ^ 1111096249;
                              default -> (var10 | var35) ^ 1273838606;
                           };

                           label612:
                           while (true) {
                              label561: {
                                 int var5;
                                 switch (var12) {
                                    case -2059645814:
                                       var11 ^= var12 ^ -335831372;
                                       var12 = (var10 | var35) ^ 747195542;
                                       continue;
                                    case -2046803747:
                                       var12 = (var10 | var35) ^ 1312445119;
                                       continue;
                                    case -2041032761:
                                       var11 ^= var12 ^ 400557611;
                                       var12 = (var10 | var35) ^ -877297598;
                                       continue;
                                    case -1999945449:
                                       this.c("GUI không đóng sau 40 lần");
                                       this.f = com.hwell.hwelladdon.modules.FillOrderStep.LOOP_BACK;
                                       this.b = this.a();
                                       break label561;
                                    case -1958125454:
                                       var11 ^= var12 ^ -102913631;
                                       var12 = (var10 | var35) ^ 584572238;
                                       continue;
                                    case -1861230033:
                                       var11 ^= var12 ^ -451294383;
                                       var12 = (var10 | var35) ^ -1485000760;
                                       continue;
                                    case -1832377545:
                                       return;
                                    case -1823595717:
                                       this.f = com.hwell.hwelladdon.modules.FillOrderStep.SUBMIT_CLOSE_1;
                                       this.b = this.a();
                                       return;
                                    case -1797515346:
                                       this.b = this.a();
                                       break label561;
                                    case -1780211325:
                                       var5 = this.q(var3);
                                       if (var5
                                          == (
                                             v(
                                                   (var11 | var12 ^ var34) ^ var12 ^ 1693530660,
                                                   (var10 | var12 ^ var34) ^ (var11 | var12 ^ var34) ^ var12 ^ 409572725
                                                )
                                                ^ v(
                                                   (var11 | var12 ^ var34) ^ var12 ^ 1693530663,
                                                   (var10 | var12 ^ var34) ^ (var11 | var12 ^ var34) ^ var12 ^ -678370572
                                                )
                                                ^ v(
                                                   (var11 | var12 ^ var34) ^ var12 ^ 1693530662,
                                                   (var10 | var12 ^ var34) ^ (var11 | var12 ^ var34) ^ var12 ^ -1464412647
                                                )
                                          )) {
                                          var12 = (var10 | var35) ^ -775900799;
                                       } else {
                                          var12 = (var10 | var35) ^ -1453754486;
                                       }
                                       break;
                                    case -1743686914:
                                       if (var4 != 0) {
                                          var12 = (var10 | var35) ^ 1484332661;
                                       } else {
                                          var12 = (var10 | var35) ^ -1443913448;
                                       }
                                       continue;
                                    case -1741541535:
                                       var11 ^= var12 ^ -508348264;
                                       var12 = (var10 | var35) ^ 540416153;
                                       continue;
                                    case -1664015234:
                                       if (var4 == 0) {
                                          var12 = (var10 | var35) ^ 201799774;
                                       } else {
                                          var12 = (var10 | var35) ^ -1613821717;
                                       }
                                       continue;
                                    case -1574895793:
                                       var11 ^= var12 ^ -223504979;
                                       var12 = (var10 | var35) ^ -815568019;
                                       continue;
                                    case -1510822611:
                                       this.mc.field_1724.method_7346();
                                       var12 = (var10 | var35) ^ 467537967;
                                       continue;
                                    case -1481384336:
                                       var11 ^= var12 ^ 2010732232;
                                       var12 = (var10 | var35) ^ 1244820964;
                                       continue;
                                    case -1459730402:
                                       var11 ^= var12 ^ 1362054169;
                                       var12 = (var10 | var35) ^ -1168912548;
                                       continue;
                                    case -1456783546:
                                       var11 ^= var12 ^ 1931880368;
                                       var12 = (var10 | var35) ^ -111791750;
                                       continue;
                                    case -1441945500:
                                       if (var4 == 0) {
                                          var12 = (var10 | var35) ^ 1509400024;
                                       } else {
                                          var12 = (var10 | var35) ^ -1433689515;
                                       }
                                       continue;
                                    case -1388252118:
                                       var12 = (var10 | var35) ^ -1975172110;
                                       continue;
                                    case -1334254028:
                                       var11 ^= var12 ^ -1456165653;
                                       var12 = (var10 | var35) ^ -674942264;
                                       continue;
                                    case -1298858365:
                                       var11 ^= var12 ^ -964503555;
                                       var12 = (var10 | var35) ^ -1150551695;
                                       continue;
                                    case -1187664463:
                                       var5 = this.j(var3);
                                       if (var5 > 0) {
                                          var12 = (var10 | var35) ^ 1667463837;
                                       } else {
                                          var12 = (var10 | var35) ^ 2002850112;
                                       }
                                       break;
                                    case -1131385425:
                                       var11 ^= var12 ^ 1719921725;
                                       var12 = (var10 | var35) ^ 1443889697;
                                       continue;
                                    case -1076254458:
                                       var11 ^= var12 ^ 455949864;
                                       var12 = (var10 | var35) ^ 377901237;
                                       continue;
                                    case -948751857:
                                       if ((Boolean)this.g.get()) {
                                          var12 = (var10 | var35) ^ -1826126992;
                                       } else {
                                          var12 = (var10 | var35) ^ 1280243448;
                                       }
                                       continue;
                                    case -841035666:
                                       var11 ^= var12 ^ 1443929603;
                                       var12 = (var10 | var35) ^ 508098551;
                                       continue;
                                    case -689840219:
                                       this.C = -(
                                          v(
                                                (var11 | var12 ^ var24) ^ var12 ^ 1978979337,
                                                (var10 | var12 ^ var24) ^ (var11 | var12 ^ var24) ^ var12 ^ -160964413
                                             )
                                             - v(
                                                (var11 | var12 ^ var24) ^ var12 ^ 1978979336,
                                                (var10 | var12 ^ var24) ^ (var11 | var12 ^ var24) ^ var12 ^ -328875753
                                             )
                                       );
                                       this.f = com.hwell.hwelladdon.modules.FillOrderStep.SUBMIT_CLOSE_FINAL;
                                       this.b = this.a();
                                       break label561;
                                    case -657333487:
                                       var11 ^= var12 ^ 2091729623;
                                       var12 = (var10 | var35) ^ -657562492;
                                       continue;
                                    case -641917959:
                                       class_634 var54 = this.mc.field_1724.field_3944;
                                       String var9 = (String)this.z.get();
                                       var54.method_45730("order " + var9);
                                       this.f = com.hwell.hwelladdon.modules.FillOrderStep.WAITING_GUI;
                                       this.q = -(
                                          v((var11 | var12 ^ var18) ^ var12 ^ 2057834537, (var10 | var12 ^ var18) ^ (var11 | var12 ^ var18) ^ var12 ^ -93021393)
                                             + v(
                                                (var11 | var12 ^ var18) ^ var12 ^ 2057834536,
                                                (var10 | var12 ^ var18) ^ (var11 | var12 ^ var18) ^ var12 ^ 195887898
                                             )
                                       );
                                       this.j = v(
                                             (var11 | var12 ^ var18) ^ var12 ^ 2057834519,
                                             (var10 | var12 ^ var18) ^ (var11 | var12 ^ var18) ^ var12 ^ 760002628
                                          )
                                          - v(
                                             (var11 | var12 ^ var18) ^ var12 ^ 2057834518,
                                             (var10 | var12 ^ var18) ^ (var11 | var12 ^ var18) ^ var12 ^ -1619625211
                                          )
                                          - v(
                                             (var11 | var12 ^ var18) ^ var12 ^ 2057834517,
                                             (var10 | var12 ^ var18) ^ (var11 | var12 ^ var18) ^ var12 ^ 653629998
                                          );
                                       this.m = v(
                                             (var11 | var12 ^ var18) ^ var12 ^ 2057834516,
                                             (var10 | var12 ^ var18) ^ (var11 | var12 ^ var18) ^ var12 ^ 1437376013
                                          )
                                          + v(
                                             (var11 | var12 ^ var18) ^ var12 ^ 2057834515,
                                             (var10 | var12 ^ var18) ^ (var11 | var12 ^ var18) ^ var12 ^ -1632872915
                                          )
                                          - v(
                                             (var11 | var12 ^ var18) ^ var12 ^ 2057834514,
                                             (var10 | var12 ^ var18) ^ (var11 | var12 ^ var18) ^ var12 ^ 896454438
                                          );
                                       this.b = this.a();
                                       break label561;
                                    case -573786796:
                                       this.b = v(
                                             (var11 | var12 ^ var37) ^ var12 ^ 2128199356,
                                             (var10 | var12 ^ var37) ^ (var11 | var12 ^ var37) ^ var12 ^ -549513240
                                          )
                                          ^ v(
                                             (var11 | var12 ^ var37) ^ var12 ^ 2128199357,
                                             (var10 | var12 ^ var37) ^ (var11 | var12 ^ var37) ^ var12 ^ -2127629115
                                          )
                                          ^ v(
                                             (var11 | var12 ^ var37) ^ var12 ^ 2128199346,
                                             (var10 | var12 ^ var37) ^ (var11 | var12 ^ var37) ^ var12 ^ -1964079129
                                          );
                                       break label561;
                                    case -522943054:
                                       this.toggle();
                                       var12 = (var10 | var35) ^ 1273838606;
                                       continue;
                                    case -469602659:
                                       if (!this.k()) {
                                          var12 = (var10 | var35) ^ -929195622;
                                       } else {
                                          var12 = (var10 | var35) ^ 899930038;
                                       }
                                       continue;
                                    case -416647355:
                                       var11 ^= var12 ^ -809791116;
                                       var12 = (var10 | var35) ^ -389751600;
                                       continue;
                                    case -303829253:
                                       var11 ^= var12 ^ 429527863;
                                       var12 = (var10 | var35) ^ 1868846782;
                                       continue;
                                    case -206975998:
                                       if (this.mc.field_1724.field_7512 != null) {
                                          var12 = (var10 | var35) ^ -1447580158;
                                       } else {
                                          var12 = (var10 | var35) ^ -2036543079;
                                       }
                                       continue;
                                    case -143029669:
                                       if (var4 == 0) {
                                          var12 = (var10 | var35) ^ -1526821203;
                                       } else {
                                          var12 = (var10 | var35) ^ -2012991313;
                                       }
                                       continue;
                                    case -126690281:
                                       if (this.h.get() == com.hwell.hwelladdon.modules.AutoFillMove.SHIFT_CLICK) {
                                          var12 = (var10 | var35) ^ 1618085373;
                                       } else {
                                          var12 = (var10 | var35) ^ -2025216319;
                                       }
                                       continue;
                                    case -85655062:
                                       var11 ^= var12 ^ 1578211012;
                                       var12 = (var10 | var35) ^ 2933874;
                                       continue;
                                    case 24124255:
                                       var11 ^= var12 ^ 238852052;
                                       var12 = (var10 | var35) ^ -2051389765;
                                       continue;
                                    case 54436425:
                                       class_1799 var38 = this.mc.field_1724.field_7512.method_34255();
                                       if (!var38.method_7960()) {
                                          var12 = (var10 | var35) ^ 53955838;
                                       } else {
                                          var12 = (var10 | var35) ^ -1165933943;
                                       }

                                       int var6;
                                       label493:
                                       while (true) {
                                          switch (var12) {
                                             case -1791579050:
                                                var11 ^= var12 ^ -2013536916;
                                                var12 = (var10 | var35) ^ -2120488684;
                                                break;
                                             case -1589740090:
                                                if (this.r(var38.method_7909())) {
                                                   var12 = (var10 | var35) ^ 1463759062;
                                                } else {
                                                   var12 = (var10 | var35) ^ -1165933943;
                                                }
                                                break;
                                             case -1372846133:
                                                var10000 = v(
                                                         (var11 | var12 ^ var29) ^ var12 ^ 1601767737,
                                                         (var10 | var12 ^ var29) ^ (var11 | var12 ^ var29) ^ var12 ^ -1144920638
                                                      )
                                                      + v(
                                                         (var11 | var12 ^ var29) ^ var12 ^ 1601767736,
                                                         (var10 | var12 ^ var29) ^ (var11 | var12 ^ var29) ^ var12 ^ -1406379861
                                                      )
                                                   ^ v(
                                                      (var11 | var12 ^ var29) ^ var12 ^ 1601767739,
                                                      (var10 | var12 ^ var29) ^ (var11 | var12 ^ var29) ^ var12 ^ 1078322544
                                                   );
                                                var11 ^= 614010124;
                                                var6 = var10000;
                                                if (this.u >= 0) {
                                                   var12 = (var10 | var35) ^ -1116341676;
                                                } else {
                                                   var12 = (var10 | var35) ^ -2076040245;
                                                }
                                                break label493;
                                             case 588503428:
                                                var10000 = -(-1);
                                                var11 ^= 614010124;
                                                var6 = var10000;
                                                if (this.u >= 0) {
                                                   var12 = (var10 | var35) ^ -1116341676;
                                                } else {
                                                   var12 = (var10 | var35) ^ -2076040245;
                                                }
                                                break label493;
                                             case 746627617:
                                                var12 = (var10 | var35) ^ -1903586535;
                                                break;
                                             case 2022235657:
                                                var11 ^= var12 ^ 1782951731;
                                                var12 = (var10 | var35) ^ 212088667;
                                          }
                                       }

                                       int var7;
                                       label488:
                                       while (true) {
                                          switch (var12) {
                                             case -1971362341:
                                                var11 ^= var12 ^ -1396388133;
                                                var12 = (var10 | var35) ^ 1584170160;
                                                break;
                                             case -1832774517:
                                                var12 = (var10 | var35) ^ 1637050228;
                                                break;
                                             case -1409954540:
                                                var11 ^= var12 ^ -1924241900;
                                                var12 = (var10 | var35) ^ 1326307102;
                                                break;
                                             case -931309855:
                                                if (var3.method_7611(this.u).method_7677().method_7960()) {
                                                   var12 = (var10 | var35) ^ -1513583868;
                                                } else {
                                                   var12 = (var10 | var35) ^ -2076040245;
                                                }
                                                break;
                                             case -860642846:
                                                var12 = (var10 | var35) ^ -406144962;
                                                break;
                                             case 1311017387:
                                                if (this.u < var3.field_7761.size()) {
                                                   var12 = (var10 | var35) ^ -486256835;
                                                } else {
                                                   var12 = (var10 | var35) ^ -2076040245;
                                                }
                                                break;
                                             case 1622817217:
                                                var10000 = v(
                                                      (var11 | var12 ^ var25) ^ var12 ^ -1815137458,
                                                      (var10 | var12 ^ var25) ^ (var11 | var12 ^ var25) ^ var12 ^ 95954896
                                                   )
                                                   - v(
                                                      (var11 | var12 ^ var25) ^ var12 ^ -1815137459,
                                                      (var10 | var12 ^ var25) ^ (var11 | var12 ^ var25) ^ var12 ^ -2088107149
                                                   )
                                                   - v(
                                                      (var11 | var12 ^ var25) ^ var12 ^ -1815137460,
                                                      (var10 | var12 ^ var25) ^ (var11 | var12 ^ var25) ^ var12 ^ -1885168504
                                                   );
                                                var11 ^= 1632800143;
                                                var7 = var10000;
                                                if (var6 == 0) {
                                                   var12 = (var10 | var35) ^ -1458855577;
                                                } else {
                                                   var12 = (var10 | var35) ^ -529403617;
                                                }
                                                break label488;
                                             case 1910205039:
                                                var10000 = -v(
                                                      (var11 | var12 ^ var16) ^ var12 ^ -2102501218,
                                                      (var10 | var12 ^ var16) ^ (var11 | var12 ^ var16) ^ var12 ^ -1973628721
                                                   )
                                                   + v(
                                                      (var11 | var12 ^ var16) ^ var12 ^ -2102501151,
                                                      (var10 | var12 ^ var16) ^ (var11 | var12 ^ var16) ^ var12 ^ -552118264
                                                   );
                                                var11 ^= 1632800143;
                                                var7 = var10000;
                                                if (var6 == 0) {
                                                   var12 = (var10 | var35) ^ -1458855577;
                                                } else {
                                                   var12 = (var10 | var35) ^ -529403617;
                                                }
                                                break label488;
                                          }
                                       }

                                       label484:
                                       while (true) {
                                          int var8;
                                          switch (var12) {
                                             case -2034479176:
                                                var12 = (var10 | var35) ^ 2122763312;
                                                continue;
                                             case -1973786457:
                                                var11 ^= var12 ^ -1581696745;
                                                var12 = (var10 | var35) ^ -1253688353;
                                                continue;
                                             case -1930428269:
                                                this.m = this.m
                                                   + v(
                                                      (var11 | var12 ^ var33) ^ var12 ^ -1081778374,
                                                      (var10 | var12 ^ var33) ^ (var11 | var12 ^ var33) ^ var12 ^ 68149111
                                                   )
                                                   + v(
                                                      (var11 | var12 ^ var33) ^ var12 ^ -1081778379,
                                                      (var10 | var12 ^ var33) ^ (var11 | var12 ^ var33) ^ var12 ^ 1112345073
                                                   )
                                                   + v(
                                                      (var11 | var12 ^ var33) ^ var12 ^ -1081778380,
                                                      (var10 | var12 ^ var33) ^ (var11 | var12 ^ var33) ^ var12 ^ 43046201
                                                   );
                                                if (this.m
                                                   < (
                                                      v(
                                                            (var11 | var12 ^ var33) ^ var12 ^ -1081778377,
                                                            (var10 | var12 ^ var33) ^ (var11 | var12 ^ var33) ^ var12 ^ 53404303
                                                         )
                                                         ^ v(
                                                            (var11 | var12 ^ var33) ^ var12 ^ -1081778378,
                                                            (var10 | var12 ^ var33) ^ (var11 | var12 ^ var33) ^ var12 ^ 1095251111
                                                         )
                                                         ^ v(
                                                            (var11 | var12 ^ var33) ^ var12 ^ -1081778383,
                                                            (var10 | var12 ^ var33) ^ (var11 | var12 ^ var33) ^ var12 ^ -36609040
                                                         )
                                                   )) {
                                                   var12 = (var10 | var35) ^ 829856878;
                                                } else {
                                                   var12 = (var10 | var35) ^ 1198526408;
                                                }
                                                continue;
                                             case -1782291934:
                                                this.m = v(
                                                      (var11 | var12 ^ var15) ^ var12 ^ 884029592,
                                                      (var10 | var12 ^ var15) ^ (var11 | var12 ^ var15) ^ var12 ^ 943687189
                                                   )
                                                   - v(
                                                      (var11 | var12 ^ var15) ^ var12 ^ 884029593,
                                                      (var10 | var12 ^ var15) ^ (var11 | var12 ^ var15) ^ var12 ^ 166571157
                                                   )
                                                   + v(
                                                      (var11 | var12 ^ var15) ^ var12 ^ 884029594,
                                                      (var10 | var12 ^ var15) ^ (var11 | var12 ^ var15) ^ var12 ^ -340375500
                                                   );
                                                this.f = com.hwell.hwelladdon.modules.FillOrderStep.FILLING;
                                                this.b = this.a();
                                                var12 = (var10 | var35) ^ -1511160200;
                                                continue;
                                             case -1695427328:
                                                var12 = (var10 | var35) ^ 1273838606;
                                                continue label612;
                                             case -1216929196:
                                                this.c("click item thất bại sau 3 lần");
                                                this.m = -(
                                                   v(
                                                         (var11 | var12 ^ var26) ^ var12 ^ 369260797,
                                                         (var10 | var12 ^ var26) ^ (var11 | var12 ^ var26) ^ var12 ^ -844094862
                                                      )
                                                      + v(
                                                         (var11 | var12 ^ var26) ^ var12 ^ 369260786,
                                                         (var10 | var12 ^ var26) ^ (var11 | var12 ^ var26) ^ var12 ^ 327869533
                                                      )
                                                );
                                                this.f = com.hwell.hwelladdon.modules.FillOrderStep.LOOP_BACK;
                                                this.b = this.a();
                                                var12 = (var10 | var35) ^ -1511160200;
                                                continue;
                                             case -809099328:
                                                var11 ^= var12 ^ -200062340;
                                                var12 = (var10 | var35) ^ -1166832387;
                                                continue;
                                             case 515994289:
                                                var11 ^= var12 ^ 528607214;
                                                var12 = (var10 | var35) ^ 1554619537;
                                                continue;
                                             case 619595716:
                                                var11 ^= var12 ^ -1917282847;
                                                var12 = (var10 | var35) ^ -1555567028;
                                                continue;
                                             case 1362174703:
                                                if (var7 != 0) {
                                                   var12 = (var10 | var35) ^ -529403617;
                                                } else {
                                                   var12 = (var10 | var35) ^ 190425371;
                                                }
                                                continue;
                                             case 1757929751:
                                                var11 ^= var12 ^ -96180594;
                                                var12 = (var10 | var35) ^ -1732195189;
                                                continue;
                                             case 1931375182:
                                                var8 = this.i(var3);
                                                if (var8
                                                   != -(
                                                      v(
                                                            (var11 | var12 ^ var23) ^ var12 ^ 1076574461,
                                                            (var10 | var12 ^ var23) ^ (var11 | var12 ^ var23) ^ var12 ^ 1788909279
                                                         )
                                                         ^ v(
                                                            (var11 | var12 ^ var23) ^ var12 ^ 1076574462,
                                                            (var10 | var12 ^ var23) ^ (var11 | var12 ^ var23) ^ var12 ^ -2067453849
                                                         )
                                                   )) {
                                                   var12 = (var10 | var35) ^ -388006763;
                                                } else {
                                                   var12 = (var10 | var35) ^ 1067566268;
                                                }
                                                break;
                                             default:
                                                continue;
                                          }

                                          while (true) {
                                             switch (var12) {
                                                case -949448118:
                                                   var11 ^= var12 ^ -1753428877;
                                                   var12 = (var10 | var35) ^ 1147551247;
                                                   break;
                                                case 23879578:
                                                   this.m = v(
                                                         (var11 | var12 ^ var20) ^ var12 ^ 1650016512,
                                                         (var10 | var12 ^ var20) ^ (var11 | var12 ^ var20) ^ var12 ^ 1344477853
                                                      )
                                                      + v(
                                                         (var11 | var12 ^ var20) ^ var12 ^ 1650016513,
                                                         (var10 | var12 ^ var20) ^ (var11 | var12 ^ var20) ^ var12 ^ 1489331534
                                                      )
                                                      - v(
                                                         (var11 | var12 ^ var20) ^ var12 ^ 1650016514,
                                                         (var10 | var12 ^ var20) ^ (var11 | var12 ^ var20) ^ var12 ^ -85293119
                                                      );
                                                   this.f = com.hwell.hwelladdon.modules.FillOrderStep.FINDING_TARGET;
                                                   this.b = this.a();
                                                   var12 = (var10 | var35) ^ 193794953;
                                                   break;
                                                case 269888099:
                                                   var11 ^= var12 ^ 1073902682;
                                                   var12 = (var10 | var35) ^ 786149701;
                                                   break;
                                                case 607845718:
                                                   var11 ^= var12 ^ -403852887;
                                                   var12 = (var10 | var35) ^ 1385052703;
                                                   break;
                                                case 1808912592:
                                                   this.u = var8;
                                                   this.mc
                                                      .field_1761
                                                      .method_2906(
                                                         var3.field_7763,
                                                         var8,
                                                         v(
                                                               (var11 | var12 ^ var13) ^ var12 ^ 149212753,
                                                               (var10 | var12 ^ var13) ^ (var11 | var12 ^ var13) ^ var12 ^ 1306316091
                                                            )
                                                            + v(
                                                               (var11 | var12 ^ var13) ^ var12 ^ 149212750,
                                                               (var10 | var12 ^ var13) ^ (var11 | var12 ^ var13) ^ var12 ^ -1964946754
                                                            )
                                                            - v(
                                                               (var11 | var12 ^ var13) ^ var12 ^ 149212751,
                                                               (var10 | var12 ^ var13) ^ (var11 | var12 ^ var13) ^ var12 ^ 1626094345
                                                            ),
                                                         class_1713.field_7790,
                                                         this.mc.field_1724
                                                      );
                                                   this.b = -(
                                                      v(
                                                            (var11 | var12 ^ var13) ^ var12 ^ 149212748,
                                                            (var10 | var12 ^ var13) ^ (var11 | var12 ^ var13) ^ var12 ^ 916617580
                                                         )
                                                         - v(
                                                            (var11 | var12 ^ var13) ^ var12 ^ 149212749,
                                                            (var10 | var12 ^ var13) ^ (var11 | var12 ^ var13) ^ var12 ^ 1623948271
                                                         )
                                                   );
                                                   var12 = (var10 | var35) ^ 193794953;
                                                   break;
                                                case 2100942016:
                                                   var12 = (var10 | var35) ^ -1511160200;
                                                   continue label484;
                                             }
                                          }
                                       }
                                    case 56499533:
                                       this.f = com.hwell.hwelladdon.modules.FillOrderStep.LOOP_BACK;
                                       this.b = this.a();
                                       return;
                                    case 138140556:
                                       this.D = this.D
                                          + (
                                             v(
                                                      (var11 | var12 ^ var17) ^ var12 ^ -1422995416,
                                                      (var10 | var12 ^ var17) ^ (var11 | var12 ^ var17) ^ var12 ^ -649246520
                                                   )
                                                   + v(
                                                      (var11 | var12 ^ var17) ^ var12 ^ -1422995415,
                                                      (var10 | var12 ^ var17) ^ (var11 | var12 ^ var17) ^ var12 ^ -140567286
                                                   )
                                                ^ v(
                                                   (var11 | var12 ^ var17) ^ var12 ^ -1422995410,
                                                   (var10 | var12 ^ var17) ^ (var11 | var12 ^ var17) ^ var12 ^ -1151898001
                                                )
                                          );
                                       this.u = -(
                                          v(
                                                (var11 | var12 ^ var17) ^ var12 ^ -1422995409,
                                                (var10 | var12 ^ var17) ^ (var11 | var12 ^ var17) ^ var12 ^ -144765888
                                             )
                                             - v(
                                                (var11 | var12 ^ var17) ^ var12 ^ -1422995412,
                                                (var10 | var12 ^ var17) ^ (var11 | var12 ^ var17) ^ var12 ^ -347780081
                                             )
                                       );
                                       this.m = v(
                                             (var11 | var12 ^ var17) ^ var12 ^ -1422995411,
                                             (var10 | var12 ^ var17) ^ (var11 | var12 ^ var17) ^ var12 ^ -968215434
                                          )
                                          + v(
                                             (var11 | var12 ^ var17) ^ var12 ^ -1422995406,
                                             (var10 | var12 ^ var17) ^ (var11 | var12 ^ var17) ^ var12 ^ -2010555730
                                          )
                                          + v(
                                             (var11 | var12 ^ var17) ^ var12 ^ -1422995405,
                                             (var10 | var12 ^ var17) ^ (var11 | var12 ^ var17) ^ var12 ^ -2065804758
                                          );
                                       this.f = com.hwell.hwelladdon.modules.FillOrderStep.SENDING_CMD;
                                       this.b = this.a();
                                       break label561;
                                    case 224408465:
                                       this.C = (
                                             v(
                                                   (var11 | var12 ^ var19) ^ var12 ^ 2082306091,
                                                   (var10 | var12 ^ var19) ^ (var11 | var12 ^ var19) ^ var12 ^ 798121382
                                                )
                                                ^ v(
                                                   (var11 | var12 ^ var19) ^ var12 ^ 2082306090,
                                                   (var10 | var12 ^ var19) ^ (var11 | var12 ^ var19) ^ var12 ^ 351304632
                                                )
                                          )
                                          - v(
                                             (var11 | var12 ^ var19) ^ var12 ^ 2082306089,
                                             (var10 | var12 ^ var19) ^ (var11 | var12 ^ var19) ^ var12 ^ -212018981
                                          );
                                       this.f = com.hwell.hwelladdon.modules.FillOrderStep.LOOP_BACK;
                                       this.b = this.a();
                                       return;
                                    case 260175430:
                                       if (var4 != 0) {
                                          var12 = (var10 | var35) ^ -2097734923;
                                       } else {
                                          var12 = (var10 | var35) ^ 467537967;
                                       }
                                       continue;
                                    case 318183368:
                                       this.mc.field_1724.method_7346();
                                       this.b = this.a();
                                       return;
                                    case 337171927:
                                       this.f = com.hwell.hwelladdon.modules.FillOrderStep.LOOP_BACK;
                                       this.b = this.a();
                                       return;
                                    case 359530554:
                                       var11 ^= var12 ^ 1172531928;
                                       var12 = (var10 | var35) ^ -226796661;
                                       continue;
                                    case 437533033:
                                       var11 ^= var12 ^ 722790621;
                                       var12 = (var10 | var35) ^ -167054042;
                                       continue;
                                    case 598791809:
                                       var11 ^= var12 ^ -1970479735;
                                       var12 = (var10 | var35) ^ -1124479516;
                                       continue;
                                    case 740038555:
                                       var11 ^= var12 ^ 1296541787;
                                       var12 = (var10 | var35) ^ 1759225325;
                                       continue;
                                    case 798698157:
                                       if (var4 != 0) {
                                          var12 = (var10 | var35) ^ -1871820839;
                                       } else {
                                          var12 = (var10 | var35) ^ -1034682332;
                                       }
                                       continue;
                                    case 838801704:
                                       if (var4 == 0) {
                                          var12 = (var10 | var35) ^ 2122933962;
                                       } else {
                                          var12 = (var10 | var35) ^ 61602116;
                                       }
                                       continue;
                                    case 879361776:
                                       var11 ^= var12 ^ 1307109641;
                                       var12 = (var10 | var35) ^ 1763115399;
                                       continue;
                                    case 959561322:
                                       this.f = com.hwell.hwelladdon.modules.FillOrderStep.FINDING_TARGET;
                                       this.b = this.a();
                                       break label561;
                                    case 962547666:
                                       this.toggle();
                                       return;
                                    case 1087617121:
                                       if ((this.q -= -(-1)) <= 0) {
                                          var12 = (var10 | var35) ^ -1919479408;
                                       } else {
                                          var12 = (var10 | var35) ^ 987360997;
                                       }
                                       continue;
                                    case 1088505032:
                                       var11 ^= var12 ^ -530981744;
                                       var12 = (var10 | var35) ^ -1213817823;
                                       continue;
                                    case 1184952152:
                                       this.f = com.hwell.hwelladdon.modules.FillOrderStep.SUBMIT_CLICK;
                                       this.b = this.a();
                                       var12 = (var10 | var35) ^ 1273838606;
                                       continue;
                                    case 1198279474:
                                       var5 = this.i(var3);
                                       if (var5
                                          != (
                                             -v(
                                                   (var11 | var12 ^ var31) ^ var12 ^ 913904117,
                                                   (var10 | var12 ^ var31) ^ (var11 | var12 ^ var31) ^ var12 ^ 150219662
                                                )
                                                ^ v(
                                                   (var11 | var12 ^ var31) ^ var12 ^ 913904118,
                                                   (var10 | var12 ^ var31) ^ (var11 | var12 ^ var31) ^ var12 ^ -1691242644
                                                )
                                          )) {
                                          var12 = (var10 | var35) ^ -227720824;
                                       } else {
                                          var12 = (var10 | var35) ^ 1829433812;
                                       }
                                       break;
                                    case 1338370850:
                                       var11 ^= var12 ^ 1275113876;
                                       var12 = (var10 | var35) ^ -1769847954;
                                       continue;
                                    case 1363052565:
                                       var11 ^= var12 ^ -1596763237;
                                       var12 = (var10 | var35) ^ 753529746;
                                       continue;
                                    case 1426907757:
                                       var11 ^= var12 ^ -300696382;
                                       var12 = (var10 | var35) ^ -1285109087;
                                       continue;
                                    case 1636678752:
                                       this.mc
                                          .field_1761
                                          .method_2906(
                                             this.mc.field_1724.field_7512.field_7763,
                                             v(
                                                      (var11 | var12 ^ var28) ^ var12 ^ 277915586,
                                                      (var10 | var12 ^ var28) ^ (var11 | var12 ^ var28) ^ var12 ^ -277284391
                                                   )
                                                   + v(
                                                      (var11 | var12 ^ var28) ^ var12 ^ 277915587,
                                                      (var10 | var12 ^ var28) ^ (var11 | var12 ^ var28) ^ var12 ^ -1377639180
                                                   )
                                                ^ v(
                                                   (var11 | var12 ^ var28) ^ var12 ^ 277915584,
                                                   (var10 | var12 ^ var28) ^ (var11 | var12 ^ var28) ^ var12 ^ -644389774
                                                ),
                                             v(
                                                   (var11 | var12 ^ var28) ^ var12 ^ 277915585,
                                                   (var10 | var12 ^ var28) ^ (var11 | var12 ^ var28) ^ var12 ^ -1349082649
                                                )
                                                ^ v(
                                                   (var11 | var12 ^ var28) ^ var12 ^ 277915646,
                                                   (var10 | var12 ^ var28) ^ (var11 | var12 ^ var28) ^ var12 ^ 195317570
                                                )
                                                ^ v(
                                                   (var11 | var12 ^ var28) ^ var12 ^ 277915647,
                                                   (var10 | var12 ^ var28) ^ (var11 | var12 ^ var28) ^ var12 ^ 828108991
                                                ),
                                             class_1713.field_7790,
                                             this.mc.field_1724
                                          );
                                       var12 = (var10 | var35) ^ -2036543079;
                                       continue;
                                    case 1656822130:
                                       var11 ^= var12 ^ -1194589820;
                                       var12 = (var10 | var35) ^ -602004771;
                                       continue;
                                    case 1677269031:
                                       var11 ^= var12 ^ 1778946909;
                                       var12 = (var10 | var35) ^ 384344333;
                                       continue;
                                    case 1683673809:
                                       var11 ^= var12 ^ 644492214;
                                       var12 = (var10 | var35) ^ -1115697688;
                                       continue;
                                    case 1703254843:
                                       this.mc.field_1724.method_7346();
                                       this.C = this.C
                                          - (
                                             v(
                                                   (var11 | var12 ^ var21) ^ var12 ^ -1768910430,
                                                   (var10 | var12 ^ var21) ^ (var11 | var12 ^ var21) ^ var12 ^ -1375242084
                                                )
                                                + v(
                                                   (var11 | var12 ^ var21) ^ var12 ^ -1768910419,
                                                   (var10 | var12 ^ var21) ^ (var11 | var12 ^ var21) ^ var12 ^ 104787257
                                                )
                                                + v(
                                                   (var11 | var12 ^ var21) ^ var12 ^ -1768910420,
                                                   (var10 | var12 ^ var21) ^ (var11 | var12 ^ var21) ^ var12 ^ -259726206
                                                )
                                          );
                                       if (this.C > 0) {
                                          var12 = (var10 | var35) ^ -1658646436;
                                       } else {
                                          var12 = (var10 | var35) ^ -1095234320;
                                       }
                                       continue;
                                    case 1838028134:
                                       var12 = (var10 | var35) ^ 663500115;
                                       continue;
                                    case 1983935239:
                                       var11 ^= var12 ^ 154481718;
                                       var12 = (var10 | var35) ^ 1001339656;
                                       continue;
                                    case 2010050730:
                                       var11 ^= var12 ^ -372179193;
                                       var12 = (var10 | var35) ^ 1027668247;
                                       continue;
                                    case 2041048318:
                                       this.b = v(
                                             (var11 | var12 ^ var22) ^ var12 ^ 414380859, (var10 | var12 ^ var22) ^ (var11 | var12 ^ var22) ^ var12 ^ 762089084
                                          )
                                          + v(
                                             (var11 | var12 ^ var22) ^ var12 ^ 414380860,
                                             (var10 | var12 ^ var22) ^ (var11 | var12 ^ var22) ^ var12 ^ 1897913501
                                          )
                                          + v(
                                             (var11 | var12 ^ var22) ^ var12 ^ 414380861,
                                             (var10 | var12 ^ var22) ^ (var11 | var12 ^ var22) ^ var12 ^ 1076454458
                                          );
                                       return;
                                    default:
                                       continue;
                                 }

                                 label560:
                                 while (true) {
                                    switch (var12) {
                                       case -2031183531:
                                          var11 ^= var12 ^ -580089566;
                                          var12 = (var10 | var35) ^ -542485964;
                                          break;
                                       case -2009323169:
                                          this.f = com.hwell.hwelladdon.modules.FillOrderStep.SUBMIT_CLOSE_1;
                                          this.b = this.a();
                                          var12 = (var10 | var35) ^ 1273838606;
                                          continue label612;
                                       case -1962191591:
                                          var11 ^= var12 ^ -196549128;
                                          var12 = (var10 | var35) ^ -756250037;
                                          break;
                                       case -1258325691:
                                          var11 ^= var12 ^ -2115229828;
                                          var12 = (var10 | var35) ^ 371717289;
                                          break;
                                       case -1131266378:
                                          this.b = this.a();
                                          return;
                                       case -1122799706:
                                          this.c("không có item trong order");
                                          this.j = -(-0);
                                          this.f = com.hwell.hwelladdon.modules.FillOrderStep.LOOP_BACK;
                                          this.b = this.a();
                                          var12 = (var10 | var35) ^ -1531135034;
                                          break;
                                       case -1036959123:
                                          this.u = var5;
                                          this.mc
                                             .field_1761
                                             .method_2906(
                                                var3.field_7763,
                                                var5,
                                                -v(
                                                      (var11 | var12 ^ var30) ^ var12 ^ 862214568,
                                                      (var10 | var12 ^ var30) ^ (var11 | var12 ^ var30) ^ var12 ^ -2078371752
                                                   )
                                                   ^ v(
                                                      (var11 | var12 ^ var30) ^ var12 ^ 862214575,
                                                      (var10 | var12 ^ var30) ^ (var11 | var12 ^ var30) ^ var12 ^ -1523550477
                                                   ),
                                                class_1713.field_7790,
                                                this.mc.field_1724
                                             );
                                          this.j = -v(
                                                (var11 | var12 ^ var30) ^ var12 ^ 862214574,
                                                (var10 | var12 ^ var30) ^ (var11 | var12 ^ var30) ^ var12 ^ -1639191057
                                             )
                                             - v(
                                                (var11 | var12 ^ var30) ^ var12 ^ 862214573,
                                                (var10 | var12 ^ var30) ^ (var11 | var12 ^ var30) ^ var12 ^ 273175094
                                             );
                                          this.f = com.hwell.hwelladdon.modules.FillOrderStep.VERIFY_CLICK;
                                          this.b = -(
                                             v(
                                                   (var11 | var12 ^ var30) ^ var12 ^ 862214572,
                                                   (var10 | var12 ^ var30) ^ (var11 | var12 ^ var30) ^ var12 ^ 240252104
                                                )
                                                + v(
                                                   (var11 | var12 ^ var30) ^ var12 ^ 862214579,
                                                   (var10 | var12 ^ var30) ^ (var11 | var12 ^ var30) ^ var12 ^ -1890939903
                                                )
                                          );
                                          var12 = (var10 | var35) ^ -1531135034;
                                          break;
                                       case -762305670:
                                          this.b = this.a();
                                          return;
                                       case -572870825:
                                          var11 ^= var12 ^ 1477242395;
                                          var12 = (var10 | var35) ^ -309941070;
                                          break;
                                       case -266486549:
                                          this.f = com.hwell.hwelladdon.modules.FillOrderStep.SUBMIT_CLOSE_1;
                                          this.b = this.a();
                                          var12 = (var10 | var35) ^ 1273838606;
                                          continue label612;
                                       case -44342124:
                                          break label560;
                                       case -25731234:
                                          var11 ^= var12 ^ 657092030;
                                          var12 = (var10 | var35) ^ -1826238359;
                                          break;
                                       case 320108413:
                                          var11 ^= var12 ^ 638003524;
                                          var12 = (var10 | var35) ^ -1834712711;
                                          break;
                                       case 608160772:
                                          if (this.j
                                             < (
                                                v(
                                                         (var11 | var12 ^ var36) ^ var12 ^ -982875157,
                                                         (var10 | var12 ^ var36) ^ (var11 | var12 ^ var36) ^ var12 ^ -1458880932
                                                      )
                                                      + v(
                                                         (var11 | var12 ^ var36) ^ var12 ^ -982875160,
                                                         (var10 | var12 ^ var36) ^ (var11 | var12 ^ var36) ^ var12 ^ -1337179516
                                                      )
                                                   ^ v(
                                                      (var11 | var12 ^ var36) ^ var12 ^ -982875159,
                                                      (var10 | var12 ^ var36) ^ (var11 | var12 ^ var36) ^ var12 ^ 138276466
                                                   )
                                             )) {
                                             var12 = (var10 | var35) ^ -1689741414;
                                          } else {
                                             var12 = (var10 | var35) ^ 1017354658;
                                          }
                                          break;
                                       case 965745270:
                                          this.j = this.j
                                             + -v(
                                                (var11 | var12 ^ var14) ^ var12 ^ -926613076,
                                                (var10 | var12 ^ var14) ^ (var11 | var12 ^ var14) ^ var12 ^ -2008043196
                                             )
                                             + v(
                                                (var11 | var12 ^ var14) ^ var12 ^ -926613075,
                                                (var10 | var12 ^ var14) ^ (var11 | var12 ^ var14) ^ var12 ^ 1060780614
                                             );
                                          this.mc
                                             .field_1761
                                             .method_2906(
                                                var3.field_7763,
                                                v(
                                                      (var11 | var12 ^ var14) ^ var12 ^ -926613074,
                                                      (var10 | var12 ^ var14) ^ (var11 | var12 ^ var14) ^ var12 ^ -770566936
                                                   )
                                                   + v(
                                                      (var11 | var12 ^ var14) ^ var12 ^ -926613073,
                                                      (var10 | var12 ^ var14) ^ (var11 | var12 ^ var14) ^ var12 ^ 653580255
                                                   )
                                                   + v(
                                                      (var11 | var12 ^ var14) ^ var12 ^ -926613088,
                                                      (var10 | var12 ^ var14) ^ (var11 | var12 ^ var14) ^ var12 ^ 1274215255
                                                   ),
                                                (
                                                      v(
                                                            (var11 | var12 ^ var14) ^ var12 ^ -926613087,
                                                            (var10 | var12 ^ var14) ^ (var11 | var12 ^ var14) ^ var12 ^ -278894711
                                                         )
                                                         ^ v(
                                                            (var11 | var12 ^ var14) ^ var12 ^ -926613086,
                                                            (var10 | var12 ^ var14) ^ (var11 | var12 ^ var14) ^ var12 ^ 1620611399
                                                         )
                                                   )
                                                   + v(
                                                      (var11 | var12 ^ var14) ^ var12 ^ -926613085,
                                                      (var10 | var12 ^ var14) ^ (var11 | var12 ^ var14) ^ var12 ^ -1376779888
                                                   ),
                                                class_1713.field_7790,
                                                this.mc.field_1724
                                             );
                                          this.b = this.a();
                                          var12 = (var10 | var35) ^ -1531135034;
                                          break;
                                       case 1119690507:
                                          var11 ^= var12 ^ -227016578;
                                          var12 = (var10 | var35) ^ 193471195;
                                          break;
                                       case 1289000002:
                                          var11 ^= var12 ^ -1252732549;
                                          var12 = (var10 | var35) ^ -47723099;
                                          break;
                                       case 1490485151:
                                          var11 ^= var12 ^ -113200807;
                                          var12 = (var10 | var35) ^ -1484011648;
                                    }
                                 }
                              }

                              var12 = (var10 | var35) ^ 1273838606;
                           }
                        case -1880349277:
                           var11 ^= var12 ^ -578641860;
                           var12 = (var10 | var35) ^ -49255449;
                           continue;
                        case -1878780721:
                           if (this.b > 0) {
                              var12 = (var10 | var35) ^ -1228543554;
                           } else {
                              var12 = (var10 | var35) ^ 1303863873;
                           }
                           continue;
                        case -1720580255:
                           var11 ^= var12 ^ 1680350563;
                           var12 = (var10 | var35) ^ 1053666997;
                           continue;
                        case -1703932000:
                           this.c = var2;
                           if (!(Boolean)this.g.get()) {
                              var12 = (var10 | var35) ^ 232949895;
                              continue;
                           }
                           break;
                        case -1085045312:
                           var12 = (var10 | var35) ^ 537739989;
                           continue;
                        case -992541646:
                           var11 ^= var12 ^ 1129258671;
                           var12 = (var10 | var35) ^ -1245191809;
                           continue;
                        case -978248557:
                           this.toggle();
                           return;
                        case -760773320:
                           this.toggle();
                           return;
                        case -535356345:
                           var11 ^= var12 ^ 1472195060;
                           var12 = (var10 | var35) ^ -368643508;
                           continue;
                        case -491005513:
                           var12 = (var10 | var35) ^ -536878815;
                           continue;
                        case -263712770:
                           if (this.c) {
                              var12 = (var10 | var35) ^ -1864078561;
                           } else {
                              var12 = (var10 | var35) ^ -345969939;
                           }
                           continue;
                        case 263891978:
                           if (!var2) {
                              var12 = (var10 | var35) ^ -1604596868;
                           } else {
                              var12 = (var10 | var35) ^ -345969939;
                           }
                           continue;
                        case 293224554:
                           this.b -= -(-1);
                           return;
                        case 293927629:
                           var11 ^= var12 ^ -455695198;
                           var12 = (var10 | var35) ^ -1078724080;
                           continue;
                        case 576022104:
                           var12 = (var10 | var35) ^ 1168557215;
                           continue;
                        case 1481463182:
                           if (this.f == com.hwell.hwelladdon.modules.FillOrderStep.SENDING_CMD) {
                              var12 = (var10 | var35) ^ -811535720;
                              continue;
                           }
                           break;
                        case 1644203166:
                           var11 ^= var12 ^ 750687374;
                           var12 = (var10 | var35) ^ -1573412603;
                           continue;
                        case 1662895170:
                           var12 = (var10 | var35) ^ 2012920657;
                           continue;
                        case 1779509824:
                           if (this.D >= (Integer)this.s.get()) {
                              var12 = (var10 | var35) ^ 1286220445;
                              continue;
                           }
                           break;
                        default:
                           continue;
                     }

                     var12 = (var10 | var35) ^ 1043534866;
                  }
               case 30442724:
                  return;
               case 372969875:
                  var11 ^= var12 ^ -2095328789;
                  var12 = (var10 | var35) ^ 828892231;
                  continue;
               case 516950680:
                  if ((Boolean)this.A.get()) {
                     var12 = (var10 | var35) ^ 1086137391;
                     continue;
                  }
                  break;
               case 792180874:
                  var12 = (var10 | var35) ^ -2136319757;
                  continue;
               case 1737718334:
                  var11 ^= var12 ^ -498151081;
                  var12 = (var10 | var35) ^ 778529339;
                  continue;
               case 1862978288:
                  var12 = (var10 | var35) ^ -1533816935;
                  continue;
               case 1969382099:
                  if (this.mc.field_1761 != null) {
                     var12 = (var10 | var35) ^ 8410709;
                     continue;
                  }
                  break label680;
               case 2048970250:
                  var11 ^= var12 ^ 192510534;
                  var12 = (var10 | var35) ^ 1414572323;
                  continue;
               case 2078754812:
                  this.toggle();
                  return;
               case 2112136416:
                  if (this.mc.field_1724 != null) {
                     var12 = (var10 | var35) ^ -1511961198;
                     continue;
                  }
                  break label680;
               default:
                  continue;
            }

            var12 = (var10 | var35) ^ -451397881;
         }

         var12 = (var10 | var35) ^ 1210356961;
      }
   }
}
