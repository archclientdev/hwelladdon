package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import com.hwell.hwelladdon.HwellAddon;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Iterator;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Sent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.friends.Friends;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.entity.DamageUtils;
import meteordevelopment.meteorclient.utils.entity.fakeplayer.FakePlayerEntity;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_2868;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2828.class_2831;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public class KillAuraModule extends Module {
   private final Setting<Double> a;
   private final SettingGroup b;
   private static final int[] u;
   private final Setting<Boolean> c;
   private class_1657 d;
   private final Setting<C> e;
   public static final int t = StringDecrypt.c(MethodHandles.lookup().lookupClass(), com.hwell.hwelladdon.modules.KillAuraModule.v ^ 1893071081);
   private final SettingGroup f;
   private static final double g;
   private final Setting<b> h;
   private final Setting<Boolean> i;
   private final Setting<t> j;
   private final Setting<Boolean> k;
   private final SettingGroup l;
   private float m;
   private float n;
   private final SettingGroup o;
   private final Setting<Double> p;
   private final Setting<Boolean> q;
   private boolean r;
   private final Setting<Double> s;
   private static final int v = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 451621475);

   @EventHandler
   private void b(Sent var1) {
      int var8 = -916739071;
      int var7 = 2089073180;
      int var4 = t & 2089073180 ^ v ^ 1541343780;
      int var6 = 0;
      int var5 = (var4 | var7) ^ 1207181674;
      class_2596 var3 = var1.packet;
      if (var3 instanceof class_2828) {
         var6 = (var4 | var7) ^ 459825788;
      } else {
         var6 = (var4 | var7) ^ -1107793551;
      }

      while (true) {
         switch (var6) {
            case -1039347156:
               var5 ^= var6 ^ 1965041520;
               var6 = (var4 | var7) ^ 243482855;
               break;
            case 522215767:
               class_2828 var2 = (class_2828)var3;
               var6 = (var4 | var7) ^ -1066504641;

               while (true) {
                  switch (var6) {
                     case -1509921391:
                        var5 ^= var6 ^ 1198239264;
                        var6 = (var4 | var7) ^ -1490976839;
                        break;
                     case -1243671011:
                        this.n = var2.method_12271(this.n);
                        this.m = var2.method_12270(this.m);
                        this.r = (boolean)(D((var5 | var6 ^ var8) ^ var6 ^ 669339513, (var4 | var6 ^ var8) ^ (var5 | var6 ^ var8) ^ var6 ^ 787144977)
                              - D((var5 | var6 ^ var8) ^ var6 ^ 669339518, (var4 | var6 ^ var8) ^ (var5 | var6 ^ var8) ^ var6 ^ -1966001353)
                           ^ D((var5 | var6 ^ var8) ^ var6 ^ 669339519, (var4 | var6 ^ var8) ^ (var5 | var6 ^ var8) ^ var6 ^ -1141505696));
                        return;
                     case -1080371870:
                        var5 ^= var6 ^ -1652101722;
                        var6 = (var4 | var7) ^ -1097791544;
                        break;
                     case -1050297195:
                        if (!var2.method_36172()) {
                           var6 = (var4 | var7) ^ -638265652;
                        } else {
                           var6 = (var4 | var7) ^ -2125561056;
                        }
                        break;
                     case -657079068:
                        return;
                     case -21350275:
                        var5 ^= var6 ^ 284524991;
                        var6 = (var4 | var7) ^ -903107264;
                  }
               }
            case 1688000801:
               var5 ^= var6 ^ 1137553458;
               var6 = (var4 | var7) ^ 1624562186;
               break;
            case 1903688634:
               return;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void c(class_1657 var1, int var2) {
      int var24 = 621923567;
      int var23 = -638496848;
      int var22 = -395220506;
      int var19 = t & -395220506 ^ v ^ 1414039950;
      int var21 = 0;
      int var20 = (var19 | var22) ^ -189134241;
      class_243 var3 = var1.method_5829().method_1005();
      double[] var4 = this.h(var3);
      if (this.r) {
         var21 = (var19 | var22) ^ -952409520;
      } else {
         var21 = (var19 | var22) ^ -539701016;
      }

      float var10000;
      label165:
      while (true) {
         switch (var21) {
            case 220695902:
               var10000 = this.mc.field_1724.method_36454();
               break label165;
            case 433214935:
               var10000 = this.n;
               break label165;
            case 801901487:
               var20 ^= var21 ^ 1656227740;
               var21 = (var19 | var22) ^ -249218008;
               break;
            case 925088023:
               var20 ^= var21 ^ 2052568356;
               var21 = (var19 | var22) ^ -439294815;
         }
      }

      var20 ^= -1937327446;
      float var5 = var10000;
      if (this.r) {
         var21 = (var19 | var22) ^ -1838961220;
      } else {
         var21 = (var19 | var22) ^ -1135840265;
      }

      label159:
      while (true) {
         switch (var21) {
            case -1194156293:
               var10000 = this.m;
               break label159;
            case 1421548040:
               var20 ^= var21 ^ -1666796509;
               var21 = (var19 | var22) ^ -1872641731;
               break;
            case 2023139522:
               var10000 = this.mc.field_1724.method_36455();
               break label159;
            case 2056569923:
               var20 ^= var21 ^ -1299617176;
               var21 = (var19 | var22) ^ 1344665348;
         }
      }

      var20 ^= -1680423006;
      float var6 = var10000;
      double var7 = class_3532.method_15338(
         var4[-(
               D((var20 | var22) ^ -2083955031, (var19 | var22) ^ (var20 | var22) ^ 1110498837)
                  ^ D((var20 | var22) ^ -2083955032, (var19 | var22) ^ (var20 | var22) ^ 1600516554)
            )]
            - (double)var5
      );
      double var9 = var4[D((var20 | var22) ^ -2083955033, (var19 | var22) ^ (var20 | var22) ^ 312132412)
            + D((var20 | var22) ^ -2083955034, (var19 | var22) ^ (var20 | var22) ^ 247342774)
            + D((var20 | var22) ^ -2083955035, (var19 | var22) ^ (var20 | var22) ^ 1686420713)]
         - (double)var6;
      float var11 = (float)((double)var5 + class_3532.method_15350(var7, -(Double)this.s.get(), (Double)this.s.get()));
      float var12 = (float)class_3532.method_15350(
         (double)var6 + class_3532.method_15350(var9, -(Double)this.p.get(), (Double)this.p.get()),
         Double.longBitsToDouble(
            (7936753696042997212L << 32 >>> 32 ^ (long)var20 & 4294967295L | (7936753696042997212L >>> 32 ^ (long)var20 & 4294967295L) << 32)
               - (-5864623502699180719L << 32 >>> 32 ^ (long)var20 & 4294967295L | (-5864623502699180719L >>> 32 ^ (long)var20 & 4294967295L) << 32)
               - (8171663047454051131L << 32 >>> 32 ^ (long)var20 & 4294967295L | (8171663047454051131L >>> 32 ^ (long)var20 & 4294967295L) << 32)
         ),
         Double.longBitsToDouble(
            (-4178342831726692604L << 32 >>> 32 ^ (long)var20 & 4294967295L | (-4178342831726692604L >>> 32 ^ (long)var20 & 4294967295L) << 32)
                  + (-8001437665263954377L << 32 >>> 32 ^ (long)var20 & 4294967295L | (-8001437665263954377L >>> 32 ^ (long)var20 & 4294967295L) << 32)
               ^ (-6279435164980835701L << 32 >>> 32 ^ (long)var20 & 4294967295L | (-6279435164980835701L >>> 32 ^ (long)var20 & 4294967295L) << 32)
         )
      );
      float var13 = this.mc.field_1724.method_36454();
      float var14 = this.mc.field_1724.method_36455();
      int var15 = this.mc.field_1724.method_31548().method_67532();
      this.q(var11, var12);
      this.n = var11;
      this.m = var12;
      this.r = (boolean)(D((var20 | var22) ^ -2083955036, (var19 | var22) ^ (var20 | var22) ^ 1583533799)
         - D((var20 | var22) ^ -2083955037, (var19 | var22) ^ (var20 | var22) ^ -1150393376)
         + D((var20 | var22) ^ -2083955038, (var19 | var22) ^ (var20 | var22) ^ 437387531));
      this.mc.field_1724.method_36456(var11);
      this.mc.field_1724.method_36457(var12);
      boolean var16 = this.l(var1);
      if (var16) {
         var21 = (var19 | var22) ^ -1226262223;
      } else {
         var21 = (var19 | var22) ^ 20981530;
      }

      while (true) {
         label143:
         while (true) {
            label137:
            while (true) {
               label133:
               while (true) {
                  int var32;
                  switch (var21) {
                     case -2057008919:
                        if (var2 == var15) {
                           break label137;
                        }
                        break label133;
                     case -1719922333:
                        var20 ^= var21 ^ -2141759128;
                        var21 = (var19 | var22) ^ -646492247;
                        continue;
                     case -1468801396:
                        if (this.e.get() == C.Silent) {
                           var21 = (var19 | var22) ^ 285619671;
                           continue;
                        }
                        break label143;
                     case -849304311:
                        var32 = D((var20 | var21 ^ var24) ^ var21 ^ 1521450430, (var19 | var21 ^ var24) ^ (var20 | var21 ^ var24) ^ var21 ^ 1285308080)
                           ^ D((var20 | var21 ^ var24) ^ var21 ^ 1521450429, (var19 | var21 ^ var24) ^ (var20 | var21 ^ var24) ^ var21 ^ 973164198)
                           ^ D((var20 | var21 ^ var24) ^ var21 ^ 1521450428, (var19 | var21 ^ var24) ^ (var20 | var21 ^ var24) ^ var21 ^ 1896459410);
                        break;
                     case -382288989:
                        this.mc.field_1724.method_36456(var13);
                        this.mc.field_1724.method_36457(var14);
                        return;
                     case -373862683:
                        var20 ^= var21 ^ -1982450970;
                        var21 = (var19 | var22) ^ 29479516;
                        continue;
                     case -101622744:
                        var21 = (var19 | var22) ^ -1378434082;
                        continue;
                     case -16943595:
                        var21 = (var19 | var22) ^ -2062372593;
                        continue;
                     case 830482006:
                        var32 = (
                              D((var20 | var21 ^ var23) ^ var21 ^ -1504706818, (var19 | var21 ^ var23) ^ (var20 | var21 ^ var23) ^ var21 ^ -109826206)
                                 ^ D((var20 | var21 ^ var23) ^ var21 ^ -1504706817, (var19 | var21 ^ var23) ^ (var20 | var21 ^ var23) ^ var21 ^ -181143876)
                           )
                           - D((var20 | var21 ^ var23) ^ var21 ^ -1504706848, (var19 | var21 ^ var23) ^ (var20 | var21 ^ var23) ^ var21 ^ 105210517);
                        break;
                     case 1154553872:
                        var20 ^= var21 ^ 1576685595;
                        var21 = (var19 | var22) ^ 630705398;
                        continue;
                     case 1159834145:
                        if (var2 == var15) {
                           break label143;
                        }
                        break label133;
                     case 1237779321:
                        var21 = (var19 | var22) ^ 1838407958;
                        continue;
                     case 1579143374:
                        var20 ^= var21 ^ -217892888;
                        var21 = (var19 | var22) ^ 1082439539;
                        continue;
                     case 1843779824:
                        if (this.e.get() == C.Pick) {
                           var21 = (var19 | var22) ^ -1590662522;
                           continue;
                        }
                        break label137;
                     default:
                        continue;
                  }

                  label110:
                  while (true) {
                     switch (var20) {
                        case -1940749917:
                           var20 ^= 977145309;
                           break;
                        case -1625261248:
                        default:
                           var20 ^= 401181779;
                           break label110;
                        case 977474461:
                           var20 ^= -2125686685;
                           break label110;
                     }
                  }

                  int var17 = var32;
                  if (var17 != 0) {
                     var21 = (var19 | var22) ^ 751454494;
                  } else {
                     var21 = (var19 | var22) ^ 1094147976;
                  }

                  while (true) {
                     switch (var21) {
                        case -1447020937:
                           var20 ^= var21 ^ -1665466055;
                           var21 = (var19 | var22) ^ -1667476893;
                           break;
                        case -1002626847:
                           var21 = (var19 | var22) ^ -1697162298;
                           break;
                        case 1914712633:
                           this.mc.field_1724.field_3944.method_52787(new class_2868(var2));
                           var21 = (var19 | var22) ^ 1094147976;
                           break;
                        case 1953184668:
                           int var18 = this.u();
                           this.mc.field_1761.method_2918(this.mc.field_1724, var1);
                           this.mc.field_1724.method_6104(class_1268.field_5808);
                           this.w(var18);
                           if (var17 != 0) {
                              this.mc.field_1724.field_3944.method_52787(new class_2868(var15));
                           }

                           var21 = (var19 | var22) ^ 20981530;
                           continue label133;
                     }
                  }
               }

               var21 = (var19 | var22) ^ 1904965788;
            }

            var21 = (var19 | var22) ^ -1406766609;
         }

         var21 = (var19 | var22) ^ 369762282;
      }
   }

   @EventHandler
   private void d(Post var1) {
      int var5 = 1285994256;
      int var2 = t & 1285994256 ^ v ^ 810011562;
      int var4 = 0;
      int var3 = (var2 | var5) ^ -1726681285;
      var4 = (var2 | var5) ^ -864640769;

      while (true) {
         switch (var4) {
            case -1600626912:
               if (this.mc.field_1724 != null) {
                  var4 = (var2 | var5) ^ -1084156976;
                  continue;
               }
               break;
            case -745542641:
               var4 = (var2 | var5) ^ 1907711054;
               continue;
            case -739011512:
               var3 ^= var4 ^ -278779888;
               var4 = (var2 | var5) ^ 736732540;
               continue;
            case -704939074:
               var3 ^= var4 ^ -1378505177;
               var4 = (var2 | var5) ^ 1635276335;
               continue;
            case -333028191:
               if (this.mc.field_1687 != null) {
                  var4 = (var2 | var5) ^ -1088590953;
                  continue;
               }
               break;
            case 227977712:
               return;
            case 492544913:
               if (this.mc.field_1761 != null) {
                  var4 = (var2 | var5) ^ 1505926249;
                  continue;
               }
               break;
            case 892101558:
               var4 = (var2 | var5) ^ -2134336642;
               continue;
            case 1191664291:
               this.m();
               return;
            default:
               continue;
         }

         var4 = (var2 | var5) ^ -1189772191;
      }
   }

   public String getInfoString() {
      int var4 = -831099847;
      int var1 = t & -831099847 ^ v ^ 1745767218;
      int var3 = 0;
      int var2 = (var1 | var4) ^ 1078579830;
      var3 = (var1 | var4) ^ 635202956;

      String var10000;
      label25:
      while (true) {
         switch (var3) {
            case -1432245073:
               var10000 = null;
               break label25;
            case -617905165:
               if (this.d == null) {
                  var3 = (var1 | var4) ^ 78808091;
               } else {
                  var3 = (var1 | var4) ^ -1661310870;
               }
               break;
            case -96114076:
               var2 ^= var3 ^ -1063646917;
               var3 = (var1 | var4) ^ 1414939344;
               break;
            case 1005380793:
               var10000 = this.d.method_5477().getString();
               break label25;
            case 1645053461:
               var2 ^= var3 ^ 1490216266;
               var3 = (var1 | var4) ^ -988083514;
         }
      }

      var2 ^= 1122873397;
      return var10000;
   }

   private int f() {
      int var7 = 963006940;
      int var6 = -1996504950;
      int var5 = -1426389505;
      int var2 = t & -1426389505 ^ v ^ 1817032263;
      int var4 = 0;
      int var3 = (var2 | var5) ^ -1369629176;
      int var1 = -D((var3 | var5) ^ -1824289102, (var2 | var5) ^ (var3 | var5) ^ -1522783295)
         + D((var3 | var5) ^ -1824289101, (var2 | var5) ^ (var3 | var5) ^ 844309584);

      label50:
      while (true) {
         var4 = (var2 | var5) ^ -1141512551;

         while (true) {
            switch (var4) {
               case -1818405853:
                  return D((var3 | var4 ^ var7) ^ var4 ^ 98497180, (var2 | var4 ^ var7) ^ (var3 | var4 ^ var7) ^ var4 ^ -922358760)
                        + D((var3 | var4 ^ var7) ^ var4 ^ 98497183, (var2 | var4 ^ var7) ^ (var3 | var4 ^ var7) ^ var4 ^ 487894427)
                     ^ D((var3 | var4 ^ var7) ^ var4 ^ 98497182, (var2 | var4 ^ var7) ^ (var3 | var4 ^ var7) ^ var4 ^ 1210420507);
               case -1607308755:
                  return var1;
               case -1425029354:
                  var3 ^= var4 ^ 243802853;
                  var4 = (var2 | var5) ^ 1768317916;
                  continue;
               case -802156533:
                  var3 ^= var4 ^ -235899627;
               case -362229728:
                  var4 = (var2 | var5) ^ -1417310478;
                  continue;
               case -792647061:
                  var3 ^= var4 ^ -552739057;
                  var4 = (var2 | var5) ^ -302776922;
                  continue;
               case 386452057:
                  if (this.mc.field_1724.method_31548().method_5438(var1).method_31573(class_3489.field_42611)) {
                     var4 = (var2 | var5) ^ -499435147;
                  } else {
                     var4 = (var2 | var5) ^ 278128607;
                  }
                  continue;
               case 415239818:
                  var3 ^= var4 ^ -1030373320;
                  var4 = (var2 | var5) ^ 1523146194;
                  continue;
               case 454037625:
                  var4 = (var2 | var5) ^ -2019732051;
                  continue;
               case 570738037:
                  if (var1
                     < D((var3 | var4 ^ var6) ^ var4 ^ -1320975419, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ 216307719)
                        - D((var3 | var4 ^ var6) ^ var4 ^ -1320975420, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ 1741151259)
                        - D((var3 | var4 ^ var6) ^ var4 ^ -1320975413, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ -1875584044)) {
                     var4 = (var2 | var5) ^ 708451732;
                  } else {
                     var4 = (var2 | var5) ^ 1375006953;
                  }
                  continue;
               case 743110456:
                  var3 ^= var4 ^ -69475760;
                  break;
               case 1036401773:
                  var3 ^= var4 ^ 403440679;
                  break;
               case 1091490150:
                  var3 ^= var4 ^ 1795693640;
                  var4 = (var2 | var5) ^ -654314870;
                  continue;
               case 1367259405:
                  switch (var3) {
                     case -1608237255:
                        var4 = (var2 | var5) ^ -692993849;
                        continue;
                     case -569145036:
                        var4 = (var2 | var5) ^ 717957108;
                        continue;
                     case 1902907837:
                     default:
                        var4 = (var2 | var5) ^ -952300654;
                        continue;
                  }
               case 2103861842:
                  var1++;
                  continue label50;
               default:
                  continue;
            }

            var4 = (var2 | var5) ^ -504682618;
         }
      }
   }

   private double[] h(class_243 var1) {
      int var13 = -1222898661;
      int var11 = t & -1222898661 ^ v ^ 879748716;
      int var12 = (var11 | var13) ^ -536548579;
      class_243 var2 = this.mc.field_1724.method_33571();
      double var3 = var1.field_1352 - var2.field_1352;
      double var5 = var1.field_1351 - var2.field_1351;
      double var7 = var1.field_1350 - var2.field_1350;
      double var9 = Math.sqrt(var3 * var3 + var7 * var7);
      double[] var10000 = new double[-(
         D((var12 | var13) ^ -1839190182, (var11 | var13) ^ (var12 | var13) ^ -1557784227)
            - D((var12 | var13) ^ -1839190181, (var11 | var13) ^ (var12 | var13) ^ 909942862)
      )];
      var10000[D((var12 | var13) ^ -1839190184, (var11 | var13) ^ (var12 | var13) ^ -544684156)
         - D((var12 | var13) ^ -1839190183, (var11 | var13) ^ (var12 | var13) ^ -1771641210)
         + D((var12 | var13) ^ -1839190170, (var11 | var13) ^ (var12 | var13) ^ -454533470)] = Math.toDegrees(Math.atan2(var7, var3))
         - Double.longBitsToDouble(
            (2806733864521620636L << 32 >>> 32 ^ (long)var12 & 4294967295L | (2806733864521620636L >>> 32 ^ (long)var12 & 4294967295L) << 32)
               ^ (-1626855960231288780L << 32 >>> 32 ^ (long)var12 & 4294967295L | (-1626855960231288780L >>> 32 ^ (long)var12 & 4294967295L) << 32)
               ^ (-3453769923067004754L << 32 >>> 32 ^ (long)var12 & 4294967295L | (-3453769923067004754L >>> 32 ^ (long)var12 & 4294967295L) << 32)
         );
      var10000[D((var12 | var13) ^ -1839190169, (var11 | var13) ^ (var12 | var13) ^ 1158190330)
         - D((var12 | var13) ^ -1839190172, (var11 | var13) ^ (var12 | var13) ^ -784432202)
         - D((var12 | var13) ^ -1839190171, (var11 | var13) ^ (var12 | var13) ^ -1328961816)] = -Math.toDegrees(Math.atan2(var5, var9));
      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private class_1657 i() {
      int var7 = -1722652605;
      int var4 = t & -1722652605 ^ v ^ 141079392;
      int var6 = 0;
      int var5 = (var4 | var7) ^ -4162724;
      var6 = (var4 | var7) ^ -1687665513;

      while (true) {
         switch (var6) {
            case 113196736:
               if ((Boolean)this.i.get()) {
                  var6 = (var4 | var7) ^ -1384640724;
                  continue;
               }
               break;
            case 399446294:
               var5 ^= var6 ^ -184589999;
               var6 = (var4 | var7) ^ -2072384844;
               continue;
            case 430870755:
               return this.d;
            case 583253797:
               ArrayList var1 = new ArrayList();
               Iterator var2 = this.mc.field_1687.method_18456().iterator();

               class_1657 var10000;
               label82:
               while (true) {
                  var6 = (var4 | var7) ^ -1384677560;

                  while (true) {
                     switch (var6) {
                        case -1182491409:
                           var10000 = null;
                           break label82;
                        case 269206512:
                           var10000 = (class_1657)var1.getFirst();
                           break label82;
                        case 667028418:
                           class_1657 var3 = (class_1657)var2.next();
                           if (this.B(var3)) {
                              var6 = (var4 | var7) ^ -2118403530;
                           } else {
                              var6 = (var4 | var7) ^ 1659548617;
                           }

                           while (true) {
                              switch (var6) {
                                 case -2119388569:
                                    continue label82;
                                 case -166560801:
                                    var1.add(var3);
                                    var6 = (var4 | var7) ^ 1659548617;
                                    break;
                                 case -12727906:
                                    var5 ^= var6 ^ -2058224857;
                                    var6 = (var4 | var7) ^ 477874224;
                                    break;
                                 case 476889185:
                                    var6 = (var4 | var7) ^ 1808073096;
                              }
                           }
                        case 815793439:
                           var5 ^= var6 ^ -1616872074;
                           var6 = (var4 | var7) ^ -1024857584;
                           break;
                        case 1114091238:
                           var5 ^= var6 ^ -1646044936;
                           var6 = (var4 | var7) ^ 609478328;
                           break;
                        case 1387514445:
                           var5 ^= var6 ^ -804800196;
                           var6 = (var4 | var7) ^ -321377602;
                           break;
                        case 1517733950:
                           var5 ^= var6 ^ -2047721952;
                           var6 = (var4 | var7) ^ -1914914393;
                           break;
                        case 1597935687:
                           if (var2.hasNext()) {
                              var6 = (var4 | var7) ^ -1035459123;
                           } else {
                              var6 = (var4 | var7) ^ -815484902;
                           }
                           break;
                        case 1604280218:
                           var5 ^= var6 ^ -1963780790;
                           var6 = (var4 | var7) ^ -1172999787;
                           break;
                        case 1896829161:
                           var1.sort(this::r);
                           if (var1.isEmpty()) {
                              var6 = (var4 | var7) ^ -542059343;
                           } else {
                              var6 = (var4 | var7) ^ -945704343;
                           }
                     }
                  }
               }

               var5 ^= -1163557599;
               return var10000;
            case 816805243:
               var6 = (var4 | var7) ^ -179850784;
               continue;
            case 993765123:
               var5 ^= var6 ^ -1464985394;
               var6 = (var4 | var7) ^ -1089157774;
               continue;
            case 1754319799:
               if (this.B(this.d)) {
                  var6 = (var4 | var7) ^ -1978111167;
                  continue;
               }
               break;
            default:
               continue;
         }

         var6 = (var4 | var7) ^ -1494426284;
      }
   }

   public void onDeactivate() {
      int var1 = t & 1192027437 ^ v ^ -1233439261;
      this.n();
   }

   static {
      int var2 = 1021086600;
      int var1 = 0;
      int var0 = v ^ 1084688885;
      var1 = var2 ^ -913075573;

      while (true) {
         switch (var1) {
            case -1964414134:
               var0 ^= var1 ^ -1344571962;
               var1 = var2 ^ 72200272;
               break;
            case -1642526454:
               var1 = var2 ^ -274592026;
               break;
            case -1386304175:
               var0 ^= var1 ^ 1290534963;
               var1 = var2 ^ -1564114302;
               break;
            case -746683026:
               var0 ^= var1 ^ -144059624;
               var1 = var2 ^ 1150195251;
               break;
            case -179365629:
               var1 = var2 ^ -1853741351;
               break;
            case 949042136:
               byte var10000 = 0;
               byte var10001 = 0;
               byte[] var10002 = "Mÿ¥¹4§Ô~\u0012M_h3¢Ýãùç@-\"\u0096ú¦m\u0095)çpÀ\u00069Â\u0089®\u00927\u001f\u008b VÊÀWÅÈ{Ï»0ºY²§þiHQ\u009b=\u000bîMgP5\u0011\u0016ûî\u008a\u009cè@\u0091ññ\\»\u0017\u001c\u0019vC\u008bvyÓ\")\u0000\u0082\u0018÷ß\u001bB% ³íÂ\u0017\u008f_S·§hý¨©\u0094¯L\u0006\u0001µôÎ#\u0099S\u0093\u0006´¢SýÕ\u0011\u001e\u0087²Îp\u008d(ðý[ëõ\u009fI{C¡»%¢ÇCÜNÒ:QÅ8\u0016\u007f\u008e!\"\u008báV'2WO¶ ~\u0011u?¦Ë{\u0094¢\u001a¿Á\u00876·\u008b\u0001gSÈp6Y\u0002þö\u0095¼æàu¹þLK\u001b\u001c\u009d*x\u0085c\u008f\u008d¨U\u008d¥\u008f\u009f\u0014°7\u00ad9òªT0ñW©Ö\u0096¥s\u0096«\u009e Ö;åù\u009bÍH<ÙRnÈä\u001a®´Ã\u0019\u001aû\rùÄüÃþ@\bi\u001f*#\u0094¡\u008bÝm`å^\u009cñ7!Ë\u0095ÔT.ê`\u0014\u0093,¢4Æ¶<I´8%f¸\u00adñ\u008b{\u0091Ã\u00043Z\u0019çeï\u008cd\r,,RãÁç#Â}(\r[Í¾§\u0017£Î\u009f{ÿ;µ\bÊ\u0085\u009d\u0016³\u001c<wÔ]ó\u0085[¿k\u00adÑ\u008ag\u0096Ä\u0085\u008dYhç\"\u001aÖÁ\u0013ü\\\u0018\u001bÆ1u-\"¡C²\u0091(;7ÆQ\u0013KQÒ¾\u0012½\u00897¤Ï7Ü\tV\u0095«\u001fÐ¦î\u0089î\u0011X\u0018HW|\u009a\u0011g`EÜk_[´¢\u0017oà)¢¼¡Â\u0082Q÷\u0093\u001aú=\u0089[Ú7E\u0017ð\u0092{^@\u0090ï\t\u0004$½T\u0004º`\u0011'Éõ½(\u0088-Ã%\u001fû\u0010\u0080FÕ=²Þ\u000fí*Ç\u0089\u001b~¡\u0084Å\u0014V\u001c\u0000CçÆUg"
                  .getBytes("ISO-8859-1");

               int var30;
               int var39;
               do {
                  var0 ^= 1573004178;
                  var0 ^= -1002552228;
                  var39 = (var10002[var10001] & 255) << 24;
                  var0 ^= -914530858;
                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= -122341878;
                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= 459011727;
                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= 1263871201;
                  var39 |= var10005 | var10006 | var10007;
                  var0 ^= -968836530;
                  var10005 = (var0 | var2) ^ -1972862606 ^ t;
                  var0 ^= 2127327679;
                  u[var10000] = var39 ^ var10005;
                  var10000 += 1;
                  var30 = var10001 + 4;
                  var10001 += 4;
                  var39 = var10002.length;
                  var0 ^= 1085674893;
               } while (var30 < var39);

               var0 ^= 1931974061;
               g = 1.0E-4;
               return;
            case 2018647483:
               u = new int[(var0 | var1 ^ 1150195251) ^ var1 ^ -978327897];
               var1 = var2 ^ -1237983038;
         }
      }
   }

   private float j() {
      int var6 = -791516821;
      int var5 = 265969014;
      int var4 = -271730396;
      int var1 = t & -271730396 ^ v ^ 608454670;
      int var3 = 0;
      int var2 = (var1 | var4) ^ 1234475551;
      var3 = (var1 | var4) ^ -1178415712;

      float var10000;
      label23:
      while (true) {
         switch (var3) {
            case -535305134:
               var10000 = Float.intBitsToFloat(
                  D((var2 | var3 ^ var5) ^ var3 ^ 1918156289, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -911408009)
                     - D((var2 | var3 ^ var5) ^ var3 ^ 1918156288, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -952500525)
                     + D((var2 | var3 ^ var5) ^ var3 ^ 1918156291, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -719462625)
               );
               break label23;
            case -215037486:
               var2 ^= var3 ^ -731395176;
               var3 = (var1 | var4) ^ -1058002640;
               break;
            case 1059049551:
               var10000 = this.mc
                  .field_1724
                  .method_7261(
                     Float.intBitsToFloat(
                        (
                              D((var2 | var3 ^ var6) ^ var3 ^ -1386444257, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ 1388323941)
                                 ^ D((var2 | var3 ^ var6) ^ var3 ^ -1386444272, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ 64640025)
                           )
                           - D((var2 | var3 ^ var6) ^ var3 ^ -1386444271, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ 422692352)
                     )
                  );
               break label23;
            case 1177367775:
               if (this.mc.field_1724 == null) {
                  var3 = (var1 | var4) ^ -1324964023;
               } else {
                  var3 = (var1 | var4) ^ 213987501;
               }
               break;
            case 1323916854:
               var2 ^= var3 ^ 1772117116;
               var3 = (var1 | var4) ^ 536354093;
         }
      }

      var2 ^= -1406563664;
      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private boolean l(class_1657 var1) {
      int var18 = -1218512083;
      int var17 = -1503513028;
      int var16 = -1400073151;
      int var15 = -949817908;
      int var14 = -2054469202;
      int var13 = -1966623153;
      int var12 = -251355770;
      int var9 = t & -1218512083 ^ v ^ 736236050;
      int var11 = 0;
      int var10 = (var9 | var18) ^ -157286786;
      var11 = (var9 | var18) ^ 992756236;

      while (true) {
         switch (var11) {
            case -1938572957:
               if (this.r) {
                  var11 = (var9 | var18) ^ -619379925;
                  continue;
               }
               break;
            case -451666174:
               if (var1 != null) {
                  var11 = (var9 | var18) ^ 1582331083;
                  continue;
               }
               break;
            case -384856156:
               var11 = (var9 | var18) ^ -1382678259;
               continue;
            case 289197329:
               return (boolean)(D((var10 | var11 ^ var17) ^ var11 ^ -1946250849, (var9 | var11 ^ var17) ^ (var10 | var11 ^ var17) ^ var11 ^ -688645651)
                  + D((var10 | var11 ^ var17) ^ var11 ^ -1946250850, (var9 | var11 ^ var17) ^ (var10 | var11 ^ var17) ^ var11 ^ -1179117527)
                  - D((var10 | var11 ^ var17) ^ var11 ^ -1946250855, (var9 | var11 ^ var17) ^ (var10 | var11 ^ var17) ^ var11 ^ -532571248));
            case 449444450:
               if (this.mc.field_1724 != null) {
                  var11 = (var9 | var18) ^ -300853557;
                  continue;
               }
               break;
            case 626002087:
               var10 ^= var11 ^ -1331160501;
               var11 = (var9 | var18) ^ -1503447426;
               continue;
            case 1498328484:
               var10 ^= var11 ^ -801291319;
               var11 = (var9 | var18) ^ -778551678;
               continue;
            case 1724368365:
               class_243 var2 = this.mc.field_1724.method_33571();
               double var3 = (Double)this.a.get();
               class_238 var5 = var1.method_5829();
               class_243 var6 = var2.method_1019(class_243.method_1030(this.m, this.n).method_1021(var3));
               if (var5.method_1006(var2)) {
                  var11 = (var9 | var18) ^ 881203866;
               } else {
                  var11 = (var9 | var18) ^ 989248591;
               }

               class_243 var10000;
               label116:
               while (true) {
                  switch (var11) {
                     case -2082872843:
                        var10 ^= var11 ^ -1434140117;
                        var11 = (var9 | var18) ^ 700630382;
                        break;
                     case -1918286048:
                        var10 ^= var11 ^ -1527487234;
                        var11 = (var9 | var18) ^ -1265509933;
                        break;
                     case -1633862143:
                        var10000 = var2;
                        break label116;
                     case 63840956:
                        var10000 = (class_243)var5.method_992(var2, var6).orElse(null);
                        break label116;
                  }
               }

               label111:
               while (true) {
                  switch (var10) {
                     case -504444766:
                        var10 ^= 62717103;
                        break label111;
                     case 525034597:
                     default:
                        var10 ^= -1118475732;
                        break;
                     case 609661993:
                        var10 ^= 1804780876;
                        break label111;
                  }
               }

               class_243 var7 = var10000;
               if (var7 == null) {
                  var11 = (var9 | var18) ^ 1890481586;
               } else {
                  var11 = (var9 | var18) ^ -684658854;
               }

               while (true) {
                  switch (var11) {
                     case -2025013055:
                        var10 ^= var11 ^ 634937976;
                        var11 = (var9 | var18) ^ -251290172;
                        break;
                     case -940470563:
                        var10 ^= var11 ^ 1140301390;
                        var11 = (var9 | var18) ^ -1400007677;
                        break;
                     case -800750244:
                        class_3965 var8 = this.mc
                           .field_1687
                           .method_17742(new class_3959(var2, var6, class_3960.field_17558, class_242.field_1348, this.mc.field_1724));
                        if (var8.method_17783() != class_240.field_1333) {
                           var11 = (var9 | var18) ^ 789168974;
                        } else {
                           var11 = (var9 | var18) ^ 1874334452;
                        }

                        label99:
                        while (true) {
                           switch (var11) {
                              case -1739179999:
                                 var11 = (var9 | var18) ^ 1883051651;
                                 break;
                              case -949817876:
                                 if (var2.method_1025(var8.method_17784())
                                       + Double.longBitsToDouble(
                                          (
                                                (
                                                      7563470290046095986L << (var11 ^ var15) >>> (var11 ^ var15) ^ (long)var10 & 4294967295L
                                                         | (7563470290046095986L >>> (var11 ^ var15) ^ (long)var10 & 4294967295L) << (var11 ^ var15)
                                                   )
                                                   ^ (
                                                      4828289840689261740L << (var11 ^ var15) >>> (var11 ^ var15) ^ (long)var10 & 4294967295L
                                                         | (4828289840689261740L >>> (var11 ^ var15) ^ (long)var10 & 4294967295L) << (var11 ^ var15)
                                                   )
                                             )
                                             - (
                                                -5878140643224304458L << (var11 ^ var15) >>> (var11 ^ var15) ^ (long)var10 & 4294967295L
                                                   | (-5878140643224304458L >>> (var11 ^ var15) ^ (long)var10 & 4294967295L) << (var11 ^ var15)
                                             )
                                       )
                                    >= var2.method_1025(var7)) {
                                    var11 = (var9 | var18) ^ 1874334452;
                                 } else {
                                    var11 = (var9 | var18) ^ 1862452308;
                                 }
                                 break;
                              case -664977605:
                                 var10 ^= var11 ^ -291244833;
                                 var11 = (var9 | var18) ^ -2054534676;
                                 break;
                              case -655890021:
                                 var10 ^= var11 ^ -300342657;
                                 var11 = (var9 | var18) ^ -1966688755;
                                 break;
                              case 852865667:
                                 var25 = -D(
                                       (var10 | var11 ^ var14) ^ var11 ^ -1472795136, (var9 | var11 ^ var14) ^ (var10 | var11 ^ var14) ^ var11 ^ -2095813888
                                    )
                                    ^ D((var10 | var11 ^ var14) ^ var11 ^ -1472795133, (var9 | var11 ^ var14) ^ (var10 | var11 ^ var14) ^ var11 ^ -652253383);
                                 break label99;
                              case 1033456994:
                                 var25 = D(
                                          (var10 | var11 ^ var13) ^ var11 ^ -1485172250, (var9 | var11 ^ var13) ^ (var10 | var11 ^ var13) ^ var11 ^ -1075493492
                                       )
                                       - D((var10 | var11 ^ var13) ^ var11 ^ -1485172249, (var9 | var11 ^ var13) ^ (var10 | var11 ^ var13) ^ var11 ^ 562469788)
                                    ^ D((var10 | var11 ^ var13) ^ var11 ^ -1485172256, (var9 | var11 ^ var13) ^ (var10 | var11 ^ var13) ^ var11 ^ 1444770766);
                                 break label99;
                           }
                        }

                        var10 ^= 219678617;
                        return (boolean)var25;
                     case -638604930:
                        if (this.h.get() == com.hwell.hwelladdon.modules.AntiVoidMode.Grim) {
                           var11 = (var9 | var18) ^ 806566830;
                        } else {
                           var11 = (var9 | var18) ^ -316628772;
                        }
                        break;
                     case 466775916:
                        return (boolean)(-(
                           D((var10 | var11 ^ var16) ^ var11 ^ -2127547481, (var9 | var11 ^ var16) ^ (var10 | var11 ^ var16) ^ var11 ^ -569527899)
                              + D((var10 | var11 ^ var16) ^ var11 ^ -2127547484, (var9 | var11 ^ var16) ^ (var10 | var11 ^ var16) ^ var11 ^ -442190448)
                        ));
                     case 1180329643:
                        return (boolean)(D((var10 | var11 ^ var12) ^ var11 ^ -1810285840, (var9 | var11 ^ var12) ^ (var10 | var11 ^ var12) ^ var11 ^ 669936002)
                           - D((var10 | var11 ^ var12) ^ var11 ^ -1810285841, (var9 | var11 ^ var12) ^ (var10 | var11 ^ var12) ^ var11 ^ 1349632999)
                           + D((var10 | var11 ^ var12) ^ var11 ^ -1810285842, (var9 | var11 ^ var12) ^ (var10 | var11 ^ var12) ^ var11 ^ -1092650037));
                     case 1518295987:
                        var10 ^= var11 ^ 820099592;
                        var11 = (var9 | var18) ^ 1729789491;
                        break;
                     case 1617892405:
                        var10 ^= var11 ^ -1441628540;
                        var11 = (var9 | var18) ^ 1857049105;
                  }
               }
            case 1816852548:
               var11 = (var9 | var18) ^ 1380705389;
            default:
               continue;
         }

         var11 = (var9 | var18) ^ -1844448312;
      }
   }

   private void m() {
      int var6 = -511046366;
      int var5 = 783402609;
      int var2 = t & 783402609 ^ v ^ -261316414;
      int var4 = 0;
      int var3 = (var2 | var5) ^ 1098096337;
      var4 = (var2 | var5) ^ 1289166504;

      while (true) {
         switch (var4) {
            case -1574635169:
               if (!this.A()) {
                  var4 = (var2 | var5) ^ 546537228;
               } else {
                  var4 = (var2 | var5) ^ 1420392623;
               }
               break;
            case -1168466088:
               var3 ^= var4 ^ -605316086;
               var4 = (var2 | var5) ^ 420822236;
               break;
            case -1019778239:
               return;
            case -897987144:
               var3 ^= var4 ^ 1583207516;
               var4 = (var2 | var5) ^ 767855798;
               break;
            case -832530181:
               var3 ^= var4 ^ 541901905;
               var4 = (var2 | var5) ^ -1212487560;
               break;
            case -511046398:
               int var1 = this.v(this.d);
               if ((double)this.j()
                     + Double.longBitsToDouble(
                        (
                              4140212359461719878L << (var4 ^ var6) >>> (var4 ^ var6) ^ (long)var3 & 4294967295L
                                 | (4140212359461719878L >>> (var4 ^ var6) ^ (long)var3 & 4294967295L) << (var4 ^ var6)
                           )
                           - (
                              1186609855389279479L << (var4 ^ var6) >>> (var4 ^ var6) ^ (long)var3 & 4294967295L
                                 | (1186609855389279479L >>> (var4 ^ var6) ^ (long)var3 & 4294967295L) << (var4 ^ var6)
                           )
                           - (
                              2560588170148172243L << (var4 ^ var6) >>> (var4 ^ var6) ^ (long)var3 & 4294967295L
                                 | (2560588170148172243L >>> (var4 ^ var6) ^ (long)var3 & 4294967295L) << (var4 ^ var6)
                           )
                     )
                  < Double.longBitsToDouble(
                     -(
                           -3125778574816523977L << (var4 ^ var6) >>> (var4 ^ var6) ^ (long)var3 & 4294967295L
                              | (-3125778574816523977L >>> (var4 ^ var6) ^ (long)var3 & 4294967295L) << (var4 ^ var6)
                        )
                        + (
                           1481403843983493431L << (var4 ^ var6) >>> (var4 ^ var6) ^ (long)var3 & 4294967295L
                              | (1481403843983493431L >>> (var4 ^ var6) ^ (long)var3 & 4294967295L) << (var4 ^ var6)
                        )
                  )) {
                  var4 = (var2 | var5) ^ -771028103;
               } else {
                  var4 = (var2 | var5) ^ 1007083603;
               }

               while (true) {
                  switch (var4) {
                     case -1488694880:
                        this.c(this.d, var1);
                        return;
                     case -1306383121:
                        return;
                     case -755693660:
                        var3 ^= var4 ^ -720553770;
                        var4 = (var2 | var5) ^ 1236776535;
                        break;
                     case 1022946446:
                        var3 ^= var4 ^ 219914306;
                        var4 = (var2 | var5) ^ 1557252888;
                  }
               }
            case -410413677:
               var3 ^= var4 ^ -1814717328;
               var4 = (var2 | var5) ^ 259648245;
               break;
            case -135865557:
               this.d = this.i();
               if (this.d == null) {
                  var4 = (var2 | var5) ^ 613034575;
               } else {
                  var4 = (var2 | var5) ^ 159019620;
               }
               break;
            case 1497960335:
               this.d = null;
               return;
         }
      }
   }

   private void n() {
      int var3 = -2057626629;
      int var1 = t & -2057626629 ^ v ^ -1998252963;
      int var2 = (var1 | var3) ^ 1249430757;
      this.d = null;
      this.n = Float.intBitsToFloat(
         (
               D((var2 | var3) ^ -1295517551, (var1 | var3) ^ (var2 | var3) ^ -294766378)
                  ^ D((var2 | var3) ^ -1295517538, (var1 | var3) ^ (var2 | var3) ^ -20149867)
            )
            - D((var2 | var3) ^ -1295517537, (var1 | var3) ^ (var2 | var3) ^ -1058600108)
      );
      this.m = Float.intBitsToFloat(
         D((var2 | var3) ^ -1295517540, (var1 | var3) ^ (var2 | var3) ^ -662958222)
               - D((var2 | var3) ^ -1295517539, (var1 | var3) ^ (var2 | var3) ^ 1583771751)
            ^ D((var2 | var3) ^ -1295517542, (var1 | var3) ^ (var2 | var3) ^ 2044112825)
      );
      this.r = (boolean)(D((var2 | var3) ^ -1295517541, (var1 | var3) ^ (var2 | var3) ^ 1797564128)
         + D((var2 | var3) ^ -1295517544, (var1 | var3) ^ (var2 | var3) ^ 459788110)
         + D((var2 | var3) ^ -1295517543, (var1 | var3) ^ (var2 | var3) ^ -339311774));
   }

   private double o(class_1657 var1) {
      int var2 = t & 500197128 ^ v ^ -1175726123;
      return x(this.mc.field_1724.method_33571(), var1.method_5829());
   }

   private void q(float var1, float var2) {
      int var3 = t & 769701037 ^ v ^ -466613950;
      this.mc.field_1724.field_3944.method_52787(new class_2831(var1, var2, this.mc.field_1724.method_24828(), this.mc.field_1724.field_5976));
   }

   private int r(class_1657 var1, class_1657 var2) {
      int var7 = 1708672316;
      int var4 = t & 1708672316 ^ v ^ 1177338303;
      int var6 = 0;
      int var5 = (var4 | var7) ^ -897341576;
      var6 = (var4 | var7) ^ -1185955615;

      while (true) {
         int var10000;
         switch (var6) {
            case -1306348910:
               var5 ^= var6 ^ -306227842;
               var6 = (var4 | var7) ^ 1680888589;
               continue;
            case -1166193600:
               var10000 = Double.compare(this.y(var1), this.y(var2));
               break;
            case -1053415294:
               var5 ^= var6 ^ 856475227;
               var6 = (var4 | var7) ^ 1565795417;
               continue;
            case -963345121:
               switch ((t)this.j.get()) {
                  case LowestArmor:
                     var6 = (var4 | var7) ^ -1672458125;
                     continue;
                  case HighestArmor:
                     var6 = (var4 | var7) ^ -839256212;
                     continue;
                  case LowestHealth:
                     var6 = (var4 | var7) ^ 66102347;
                     continue;
                  case ClosestAngle:
                     var6 = (var4 | var7) ^ 257149031;
                     continue;
                  case ClosestDistance:
                     var6 = (var4 | var7) ^ 614809874;
                     continue;
                  default:
                     var6 = (var4 | var7) ^ -1091736196;
                     continue;
               }
            case -477424243:
               var5 ^= var6 ^ -1139346847;
               var6 = (var4 | var7) ^ 1690253516;
               continue;
            case 459570482:
               var10000 = Float.compare(t(var1), t(var2));
               break;
            case 468391667:
               var10000 = Double.compare(this.o(var1), this.o(var2));
               break;
            case 579821991:
               throw new MatchException(null, null);
            case 1016947010:
               var10000 = Integer.compare(var2.method_6096(), var1.method_6096());
               break;
            case 1121770957:
               var10000 = Integer.compare(var1.method_6096(), var2.method_6096());
               break;
            case 1534985452:
               var5 ^= var6 ^ 82043648;
               var6 = (var4 | var7) ^ 1128670396;
               continue;
            case 1887997337:
               var5 ^= var6 ^ 789932661;
               var6 = (var4 | var7) ^ 1023907891;
               continue;
            case 2083250613:
               var5 ^= var6 ^ 599131737;
               var6 = (var4 | var7) ^ -978974274;
            default:
               continue;
         }

         var5 ^= 1508553632;
         int var3 = var10000;
         if (var3 != 0) {
            var6 = (var4 | var7) ^ -964515121;
         } else {
            var6 = (var4 | var7) ^ 1351184803;
         }

         while (true) {
            switch (var6) {
               case -2074851031:
                  var5 ^= var6 ^ -894894291;
                  var6 = (var4 | var7) ^ 1419403973;
                  continue;
               case -1888463586:
                  var10000 = Integer.compare(var1.method_5628(), var2.method_5628());
                  break;
               case -1785608842:
                  var5 ^= var6 ^ -613584014;
                  var6 = (var4 | var7) ^ -257224480;
                  continue;
               case -1185288399:
                  var5 ^= var6 ^ -277862082;
                  var6 = (var4 | var7) ^ 2010579188;
                  continue;
               case -592686130:
                  var3 = Double.compare(this.o(var1), this.o(var2));
                  if (var3 != 0) {
                     var6 = (var4 | var7) ^ -74511145;
                  } else {
                     var6 = (var4 | var7) ^ -364216184;
                  }
                  continue;
               case 135021834:
                  return var3;
               case 725690171:
                  var10000 = var3;
                  break;
               case 793916509:
                  var5 ^= var6 ^ 364441956;
                  var6 = (var4 | var7) ^ -1552476624;
               default:
                  continue;
            }

            var5 ^= -1186857726;
            return var10000;
         }
      }
   }

   private static float t(class_1657 var0) {
      int var1 = t & -276598730 ^ v ^ 908595466;
      return var0.method_6032() + var0.method_6067();
   }

   public KillAuraModule() {
      int var1 = t & 313396272 ^ v ^ -474376972;
      super(
         HwellAddon.HWELLADDON_CUSTOM,
         "Hwell Kill Aura",
         "Thunder-like client-cooldown aura with Grim-safe silent rotation."
      );
      this.b = this.settings.getDefaultGroup();
      this.o = this.settings.createGroup("Targeting");
      this.f = this.settings.createGroup("Rotation");
      this.l = this.settings.createGroup("Pause");
      this.e = this.b
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("weapon-swap"))
                     .description(
                        "none: cầm đồ đang có, pick: cầm đồ ngon nhất, silent: chỉ đổi slot trên server"
                     ))
                  .defaultValue(C.None))
               .build()
         );
      this.c = this.b
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("swap"))
                     .description(
                        "Khi weapon-swap = none: tự đổi sang Sword nếu có"
                     ))
                  .defaultValue(false))
               .build()
         );
      this.h = this.b
         .add(
            ((Builder)((Builder)new Builder().name("raycast-mode"))
                  .defaultValue(com.hwell.hwelladdon.modules.AntiVoidMode.Grim))
               .build()
         );
      this.a = this.o
         .add(
            ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("attack-range"))
               .defaultValue(3.0)
               .range(1.0, 6.0)
               .sliderRange(1.0, 6.0)
               .build()
         );
      this.j = this.o
         .add(
            ((Builder)((Builder)new Builder().name("target-mode"))
                  .defaultValue(com.hwell.hwelladdon.modules.KillAuraPriority.LowestHealth))
               .build()
         );
      this.i = this.o
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("lock-target"))
                  .defaultValue(true))
               .build()
         );
      this.s = this.f
         .add(
            ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("yaw-step"))
               .defaultValue(180.0)
               .range(1.0, 180.0)
               .sliderRange(1.0, 180.0)
               .build()
         );
      this.p = this.f
         .add(
            ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("pitch-step"))
               .defaultValue(90.0)
               .range(1.0, 90.0)
               .sliderRange(1.0, 90.0)
               .build()
         );
      this.k = this.l
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("pause-on-use"))
                  .defaultValue(true))
               .build()
         );
      this.q = this.l
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("pause-on-mine"))
                  .defaultValue(true))
               .build()
         );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private int u() {
      int var9 = -1482115950;
      int var8 = -1928162053;
      int var7 = 1745096845;
      int var4 = t & -1928162053 ^ v ^ -1030813620;
      int var6 = 0;
      int var5 = (var4 | var8) ^ -1958308888;
      var6 = (var4 | var8) ^ -1681896058;

      while (true) {
         switch (var6) {
            case -1801679848:
               var5 ^= var6 ^ -417540239;
               var6 = (var4 | var8) ^ 1242461415;
               continue;
            case -1791170276:
               return -(--1);
            case -1729945116:
               var6 = (var4 | var8) ^ -2104182774;
               continue;
            case -96591596:
               var6 = (var4 | var8) ^ -41330919;
               continue;
            case 582732514:
               if (this.e.get() == C.None) {
                  var6 = (var4 | var8) ^ 1204927519;
                  continue;
               }
               break;
            case 1156763773:
               if ((Boolean)this.c.get()) {
                  var6 = (var4 | var8) ^ 621591791;
                  continue;
               }
               break;
            case 1552215769:
               int var1 = this.mc.field_1724.method_31548().method_67532();
               if (this.mc.field_1724.method_31548().method_5438(var1).method_31573(class_3489.field_42611)) {
                  var6 = (var4 | var8) ^ -997777587;
               } else {
                  var6 = (var4 | var8) ^ 1779697232;
               }

               while (true) {
                  switch (var6) {
                     case -1255760981:
                        var5 ^= var6 ^ -2094032666;
                        var6 = (var4 | var8) ^ -29708897;
                        break;
                     case 464880310:
                        var5 ^= var6 ^ -236695344;
                        var6 = (var4 | var8) ^ -175587950;
                        break;
                     case 554184804:
                        int var2 = this.f();
                        if (var2 >= 0) {
                           var6 = (var4 | var8) ^ 794258624;
                        } else {
                           var6 = (var4 | var8) ^ -45880127;
                        }

                        while (true) {
                           switch (var6) {
                              case -1946771639:
                                 this.mc.field_1724.method_31548().method_61496(var2);
                                 this.mc.field_1724.field_3944.method_52787(new class_2868(var2));
                                 return var1;
                              case -1647466084:
                                 if (var2 == var1) {
                                    var6 = (var4 | var8) ^ -45880127;
                                 } else {
                                    var6 = (var4 | var8) ^ -1360869178;
                                 }
                                 break;
                              case -451509130:
                                 return -(
                                    D((var5 | var6 ^ var7) ^ var6 ^ 1207554200, (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ -1715181331)
                                       - D((var5 | var6 ^ var7) ^ var6 ^ 1207554201, (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ 2092686501)
                                 );
                              case -261754565:
                                 var6 = (var4 | var8) ^ 1124021351;
                                 break;
                              case 577859898:
                                 var5 ^= var6 ^ 558677501;
                                 var6 = (var4 | var8) ^ 975444365;
                                 break;
                              case 1909478717:
                                 var5 ^= var6 ^ -682361376;
                                 var6 = (var4 | var8) ^ 1422131890;
                           }
                        }
                     case 716841065:
                        return -(
                           D((var5 | var6 ^ var9) ^ var6 ^ -634356339, (var4 | var6 ^ var9) ^ (var5 | var6 ^ var9) ^ var6 ^ -557410514)
                              + D((var5 | var6 ^ var9) ^ var6 ^ -634356340, (var4 | var6 ^ var9) ^ (var5 | var6 ^ var9) ^ var6 ^ -794176445)
                        );
                  }
               }
            case 1571169777:
               if (this.mc.field_1724 != null) {
                  var6 = (var4 | var8) ^ -1453282958;
                  continue;
               }
               break;
            case 1985098889:
               var5 ^= var6 ^ 1497601614;
               var6 = (var4 | var8) ^ -2085194974;
            default:
               continue;
         }

         var6 = (var4 | var8) ^ 1269699043;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private int v(class_1657 var1) {
      int var12 = -296519121;
      int var11 = 2129802522;
      int var10 = -622164866;
      int var7 = t & -622164866 ^ v ^ 2068920357;
      int var9 = 0;
      int var8 = (var7 | var10) ^ -1575306552;
      var9 = (var7 | var10) ^ 858641031;

      while (true) {
         switch (var9) {
            case -1997595937:
               var8 ^= var9 ^ 1935859517;
               var9 = (var7 | var10) ^ -971618943;
               break;
            case -1614994321:
               return this.mc.field_1724.method_31548().method_67532();
            case -858558471:
               if (this.e.get() == C.None) {
                  var9 = (var7 | var10) ^ 309610987;
               } else {
                  var9 = (var7 | var10) ^ 1997645729;
               }
               break;
            case -309660523:
               var8 ^= var9 ^ -1412725357;
               var9 = (var7 | var10) ^ 1615042833;
               break;
            case 971569407:
               int var2 = this.mc.field_1724.method_31548().method_67532();
               float var3 = DamageUtils.getAttackDamage(this.mc.field_1724, var1, this.mc.field_1724.method_31548().method_5438(var2));
               int var4 = -(-0);

               label67:
               while (true) {
                  var9 = (var7 | var10) ^ 647456891;

                  while (true) {
                     switch (var9) {
                        case -1762777636:
                           var8 ^= var9 ^ 1359391781;
                           var9 = (var7 | var10) ^ 1541803034;
                           break;
                        case -1541885596:
                           class_1799 var5 = this.mc.field_1724.method_31548().method_5438(var4);
                           float var6 = DamageUtils.getAttackDamage(this.mc.field_1724, var1, var5);
                           if (var6
                              > var3
                                 + Float.intBitsToFloat(
                                    -(
                                       D((var8 | var9 ^ var11) ^ var9 ^ 861601551, (var7 | var9 ^ var11) ^ (var8 | var9 ^ var11) ^ var9 ^ 21114013)
                                          - D((var8 | var9 ^ var11) ^ var9 ^ 861601548, (var7 | var9 ^ var11) ^ (var8 | var9 ^ var11) ^ var9 ^ -1152427850)
                                    )
                                 )) {
                              var9 = (var7 | var10) ^ -349508968;
                           } else {
                              var9 = (var7 | var10) ^ 163076361;
                           }

                           while (true) {
                              switch (var9) {
                                 case -1809055163:
                                    var3 = var6;
                                    var2 = var4;
                                    var9 = (var7 | var10) ^ 163076361;
                                    break;
                                 case -163126153:
                                    var8 ^= var9 ^ -393097456;
                                    var9 = (var7 | var10) ^ -2143679123;
                                    break;
                                 case 349460454:
                                    var9 = (var7 | var10) ^ 1808973627;
                                    break;
                                 case 2143596563:
                                    var4++;
                                    continue label67;
                              }
                           }
                        case -647375611:
                           var8 ^= var9 ^ 5666715;
                           var9 = (var7 | var10) ^ -884522193;
                           break;
                        case -567798937:
                           return var2;
                        case 151189741:
                           var8 ^= var9 ^ 2092743709;
                           var9 = (var7 | var10) ^ 567717401;
                           break;
                        case 884604497:
                           if (var4
                              < (
                                 D((var8 | var9 ^ var12) ^ var9 ^ -1493452356, (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ 1395208455)
                                       + D((var8 | var9 ^ var12) ^ var9 ^ -1493452355, (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ -1417271342)
                                    ^ D((var8 | var9 ^ var12) ^ var9 ^ -1493452358, (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ -1957967626)
                              )) {
                              var9 = (var7 | var10) ^ 1762695330;
                           } else {
                              var9 = (var7 | var10) ^ -151239277;
                           }
                     }
                  }
               }
         }
      }
   }

   private void w(int var1) {
      int var5 = -226528943;
      int var2 = t & -226528943 ^ v ^ 103350890;
      int var4 = 0;
      int var3 = (var2 | var5) ^ -385427503;
      var4 = (var2 | var5) ^ -903144542;

      while (true) {
         switch (var4) {
            case -1808849889:
               this.mc.field_1724.method_31548().method_61496(var1);
               this.mc.field_1724.field_3944.method_52787(new class_2868(var1));
               return;
            case -1594351514:
               return;
            case -768245822:
               var3 ^= var4 ^ 117041896;
               var4 = (var2 | var5) ^ 1510462265;
               break;
            case 11002252:
               var3 ^= var4 ^ -197049649;
               var4 = (var2 | var5) ^ 1859180352;
               break;
            case 819259645:
               if (var1 < 0) {
                  var4 = (var2 | var5) ^ 684362909;
               } else {
                  var4 = (var2 | var5) ^ -94891309;
               }
         }
      }
   }

   static double x(class_243 var0, class_238 var1) {
      int var8 = t & 1902417366 ^ v ^ -1805091708;
      int var9 = (var8 | 1902417366) ^ 1229050284;
      double var2 = Math.max(
         var1.field_1323 - var0.field_1352,
         Math.max(
            Double.longBitsToDouble(
               -(-5579589852863426156L << 32 >>> 32 ^ (long)var9 & 4294967295L | (-5579589852863426156L >>> 32 ^ (long)var9 & 4294967295L) << 32)
                  - (5579589852863426154L << 32 >>> 32 ^ (long)var9 & 4294967295L | (5579589852863426154L >>> 32 ^ (long)var9 & 4294967295L) << 32)
            ),
            var0.field_1352 - var1.field_1320
         )
      );
      double var4 = Math.max(
         var1.field_1322 - var0.field_1351,
         Math.max(
            Double.longBitsToDouble(
               (5399428640522180387L << 32 >>> 32 ^ (long)var9 & 4294967295L | (5399428640522180387L >>> 32 ^ (long)var9 & 4294967295L) << 32)
                  - (8275624602935235550L << 32 >>> 32 ^ (long)var9 & 4294967295L | (8275624602935235550L >>> 32 ^ (long)var9 & 4294967295L) << 32)
                  - (-8687479554991007832L << 32 >>> 32 ^ (long)var9 & 4294967295L | (-8687479554991007832L >>> 32 ^ (long)var9 & 4294967295L) << 32)
            ),
            var0.field_1351 - var1.field_1325
         )
      );
      double var6 = Math.max(
         var1.field_1321 - var0.field_1350,
         Math.max(
            Double.longBitsToDouble(
               -(7519005135545530449L << 32 >>> 32 ^ (long)var9 & 4294967295L | (7519005135545530449L >>> 32 ^ (long)var9 & 4294967295L) << 32)
                  - (-7519005135545530451L << 32 >>> 32 ^ (long)var9 & 4294967295L | (-7519005135545530451L >>> 32 ^ (long)var9 & 4294967295L) << 32)
            ),
            var0.field_1350 - var1.field_1324
         )
      );
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   public void onActivate() {
      int var1 = t & -650641888 ^ v ^ 1033314718;
      HwellAddon.sendJoinMessage(this.mc.field_1724);
      this.n();
   }

   private double y(class_1657 var1) {
      int var12 = 93148562;
      int var9 = t & 93148562 ^ v ^ -1946252572;
      int var11 = 0;
      int var10 = (var9 | var12) ^ 1020432321;
      double[] var2 = this.h(var1.method_5829().method_1005());
      if (this.r) {
         var11 = (var9 | var12) ^ 1963313951;
      } else {
         var11 = (var9 | var12) ^ 1050645955;
      }

      float var10000;
      label55:
      while (true) {
         switch (var11) {
            case -1455240624:
               var10 ^= var11 ^ -1038994285;
               var11 = (var9 | var12) ^ -1216023686;
               break;
            case -489122676:
               var10 ^= var11 ^ -1987548593;
               var11 = (var9 | var12) ^ -175380264;
               break;
            case 542747881:
               var10000 = this.mc.field_1724.method_36454();
               break label55;
            case 1649850187:
               var10000 = this.n;
               break label55;
         }
      }

      var10 ^= -750604862;
      float var3 = var10000;
      if (this.r) {
         var11 = (var9 | var12) ^ -1081419485;
      } else {
         var11 = (var9 | var12) ^ 142708095;
      }

      label49:
      while (true) {
         switch (var11) {
            case -1884638557:
               var10 ^= var11 ^ 1703861732;
               break;
            case -1677512496:
               var10 ^= var11 ^ 494126847;
            case 676824752:
               var11 = (var9 | var12) ^ -1377877393;
               continue;
            case -1621306644:
               var10 ^= var11 ^ -690546637;
               var11 = (var9 | var12) ^ 1554039118;
               continue;
            case -1329200214:
               var10 ^= var11 ^ -112342667;
               break;
            case -1197923853:
               var10000 = this.m;
               break label49;
            case -990068207:
               var11 = (var9 | var12) ^ 793017952;
               continue;
            case -880959779:
               var10000 = this.mc.field_1724.method_36455();
               break label49;
            case 973217276:
               switch (var10) {
                  case -912498850:
                     var11 = (var9 | var12) ^ 199126851;
                     continue;
                  case 320701267:
                  default:
                     var11 = (var9 | var12) ^ 656104505;
                     continue;
                  case 1247665409:
                     var11 = (var9 | var12) ^ 410512688;
               }
            default:
               continue;
         }

         var11 = (var9 | var12) ^ 1394711938;
      }

      var10 ^= 52265045;
      float var4 = var10000;
      double var5 = class_3532.method_15338(
         var2[D((var10 | var12) ^ 808681165, (var9 | var12) ^ (var10 | var12) ^ -748173780)
               - D((var10 | var12) ^ 808681170, (var9 | var12) ^ (var10 | var12) ^ 149386305)
               - D((var10 | var12) ^ 808681171, (var9 | var12) ^ (var10 | var12) ^ -1896969043)]
            - (double)var3
      );
      double var7 = var2[-(
            D((var10 | var12) ^ 808681168, (var9 | var12) ^ (var10 | var12) ^ 1817651491)
               ^ D((var10 | var12) ^ 808681169, (var9 | var12) ^ (var10 | var12) ^ -1306804083)
         )]
         - (double)var4;
      return var5 * var5 + var7 * var7;
   }

   private boolean A() {
      int var10 = 1605245781;
      int var9 = -1739865158;
      int var8 = 1710062083;
      int var7 = 1513951445;
      int var6 = 865216588;
      int var5 = 2007663662;
      int var4 = -2090321080;
      int var1 = t & -1739865158 ^ v ^ -2109731285;
      int var3 = 0;
      int var2 = (var1 | var9) ^ -1201767028;
      var3 = (var1 | var9) ^ 1279243884;

      while (true) {
         label238:
         while (true) {
            label230:
            while (true) {
               label226:
               while (true) {
                  label214:
                  while (true) {
                     label206:
                     while (true) {
                        label188:
                        while (true) {
                           switch (var3) {
                              case -2109259870:
                                 if (this.mc.field_1690.field_1886.method_1434()) {
                                    var3 = (var1 | var9) ^ 2003454134;
                                    continue;
                                 }
                                 break label238;
                              case -2100908354:
                                 var3 = (var1 | var9) ^ 480833628;
                                 continue;
                              case -2094476415:
                                 if (this.mc.field_1724.method_5805()) {
                                    var3 = (var1 | var9) ^ -1621446737;
                                    continue;
                                 }
                                 break;
                              case -1987385173:
                                 var2 ^= var3 ^ -2041356581;
                                 var3 = (var1 | var9) ^ 499588223;
                                 continue;
                              case -1980775991:
                                 var2 ^= var3 ^ 2050755264;
                                 break label206;
                              case -1716018585:
                                 break label226;
                              case -1438624548:
                                 var3 = (var1 | var9) ^ -497806304;
                                 continue;
                              case -1435878749:
                                 if (!this.mc.field_1724.method_7325()) {
                                    var3 = (var1 | var9) ^ -497769053;
                                    continue;
                                 }
                                 break;
                              case -1425750501:
                                 var2 ^= var3 ^ 1030724601;
                                 var3 = (var1 | var9) ^ -1649066568;
                                 continue;
                              case -1411781642:
                                 return (boolean)(D((var2 | var3 ^ var6) ^ var3 ^ 438214476, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ -1286980335)
                                    ^ D((var2 | var3 ^ var6) ^ var3 ^ 438214479, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ -534089522)
                                    ^ D((var2 | var3 ^ var6) ^ var3 ^ 438214478, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ 1061996820));
                              case -1353155022:
                                 if (this.mc.field_1761 != null) {
                                    var3 = (var1 | var9) ^ -2057436165;
                                    continue;
                                 }
                                 break label214;
                              case -1140654646:
                                 var2 ^= var3 ^ -651067628;
                                 var3 = (var1 | var9) ^ 1493833489;
                                 continue;
                              case -1032400017:
                                 return (boolean)(D((var2 | var3 ^ var7) ^ var3 ^ 1912968161, (var1 | var3 ^ var7) ^ (var2 | var3 ^ var7) ^ var3 ^ -842388725)
                                       + D((var2 | var3 ^ var7) ^ var3 ^ 1912968160, (var1 | var3 ^ var7) ^ (var2 | var3 ^ var7) ^ var3 ^ -127702040)
                                    ^ D((var2 | var3 ^ var7) ^ var3 ^ 1912968163, (var1 | var3 ^ var7) ^ (var2 | var3 ^ var7) ^ var3 ^ -1478747287));
                              case -1005054959:
                                 var2 ^= var3 ^ 1017190539;
                                 var3 = (var1 | var9) ^ 1616584460;
                                 continue;
                              case -972022902:
                                 var3 = (var1 | var9) ^ 1863334878;
                                 continue;
                              case -945306024:
                                 var3 = (var1 | var9) ^ -582011528;
                                 continue;
                              case -941238033:
                                 return (boolean)(-(
                                    D((var2 | var3 ^ var10) ^ var3 ^ 1881317480, (var1 | var3 ^ var10) ^ (var2 | var3 ^ var10) ^ var3 ^ 590401601)
                                       + D((var2 | var3 ^ var10) ^ var3 ^ 1881317481, (var1 | var3 ^ var10) ^ (var2 | var3 ^ var10) ^ var3 ^ 945333495)
                                 ));
                              case -850560025:
                                 var2 ^= var3 ^ 1259367570;
                                 break label226;
                              case -758089326:
                                 if (this.mc.field_1724 != null) {
                                    var3 = (var1 | var9) ^ 1497893286;
                                    continue;
                                 }
                                 break label214;
                              case -716909765:
                                 var2 ^= var3 ^ 86470583;
                                 var3 = (var1 | var9) ^ 1665758791;
                                 continue;
                              case -632472269:
                                 switch (var2) {
                                    case -142133100:
                                       var3 = (var1 | var9) ^ 1403171865;
                                       continue;
                                    case 356903335:
                                       var3 = (var1 | var9) ^ 385879607;
                                       continue;
                                    case 694682626:
                                    default:
                                       var3 = (var1 | var9) ^ -506425204;
                                       continue;
                                 }
                              case -583625992:
                                 var3 = (var1 | var9) ^ 834122188;
                                 continue;
                              case -558882266:
                                 if (this.mc.field_1755 == null) {
                                    var3 = (var1 | var9) ^ 883923746;
                                    continue;
                                 }
                                 break label188;
                              case -474200016:
                                 var3 = (var1 | var9) ^ -1303839198;
                                 continue;
                              case -377125048:
                                 var2 ^= var3 ^ 286541364;
                                 var3 = (var1 | var9) ^ 1896777834;
                                 continue;
                              case -346332222:
                                 if (this.mc.method_1562() != null) {
                                    var3 = (var1 | var9) ^ 392505173;
                                    continue;
                                 }
                                 break label214;
                              case -270448748:
                                 return (boolean)(D((var2 | var3 ^ var5) ^ var3 ^ 497423127, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ 186143664)
                                       + D((var2 | var3 ^ var5) ^ var3 ^ 497423124, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ 173582231)
                                    ^ D((var2 | var3 ^ var5) ^ var3 ^ 497423125, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -249822809));
                              case -234884064:
                                 if (this.mc.field_1755 == null) {
                                    var3 = (var1 | var9) ^ 472473920;
                                    continue;
                                 }
                                 break label238;
                              case -39405127:
                                 return (boolean)(D((var2 | var3 ^ var8) ^ var3 ^ 1340202365, (var1 | var3 ^ var8) ^ (var2 | var3 ^ var8) ^ var3 ^ -1885063533)
                                    - D((var2 | var3 ^ var8) ^ var3 ^ 1340202364, (var1 | var3 ^ var8) ^ (var2 | var3 ^ var8) ^ var3 ^ 1377271842)
                                    + D((var2 | var3 ^ var8) ^ var3 ^ 1340202363, (var1 | var3 ^ var8) ^ (var2 | var3 ^ var8) ^ var3 ^ -1369848283));
                              case -21704462:
                                 if ((Boolean)this.q.get()) {
                                    var3 = (var1 | var9) ^ 1493161076;
                                    continue;
                                 }
                                 break label238;
                              case 7305052:
                                 var3 = (var1 | var9) ^ 892740616;
                                 continue;
                              case 28663889:
                                 var3 = (var1 | var9) ^ 881194333;
                                 continue;
                              case 56291910:
                                 if (this.mc.field_1724.method_31549().field_7479) {
                                    var3 = (var1 | var9) ^ 585970228;
                                 } else {
                                    var3 = (var1 | var9) ^ -1721753550;
                                 }
                                 continue;
                              case 126873548:
                                 var2 ^= var3 ^ -1352871961;
                                 var3 = (var1 | var9) ^ -447836180;
                                 continue;
                              case 220719637:
                                 var2 ^= var3 ^ -1932984115;
                                 var3 = (var1 | var9) ^ -2050214132;
                                 continue;
                              case 455342322:
                                 return (boolean)(-D((var2 | var3 ^ var4) ^ var3 ^ -910131126, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ -1624176206)
                                    - D((var2 | var3 ^ var4) ^ var3 ^ -910131123, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 1541026717));
                              case 464636933:
                                 var3 = (var1 | var9) ^ 1974774844;
                                 continue;
                              case 561794454:
                                 var3 = (var1 | var9) ^ 1080028632;
                                 continue;
                              case 609936421:
                                 var2 ^= var3 ^ -1766035119;
                                 var3 = (var1 | var9) ^ 1553538193;
                                 continue;
                              case 672354829:
                                 if (!this.mc.field_1724.method_6113()) {
                                    var3 = (var1 | var9) ^ 904595941;
                                    continue;
                                 }
                                 break;
                              case 749154780:
                                 if (!this.mc.field_1724.method_6115()) {
                                    var3 = (var1 | var9) ^ -1080851864;
                                    continue;
                                 }
                                 break label230;
                              case 1134623366:
                                 if (this.mc.field_1687 != null) {
                                    var3 = (var1 | var9) ^ 1138318598;
                                    continue;
                                 }
                                 break label214;
                              case 2074165266:
                                 if ((Boolean)this.k.get()) {
                                    var3 = (var1 | var9) ^ 2102626254;
                                    continue;
                                 }
                                 break label188;
                              case 2092657245:
                                 var3 = (var1 | var9) ^ -1224958477;
                                 continue;
                              case 2092686302:
                                 if (this.mc.field_1690.field_1904.method_1434()) {
                                    break label230;
                                 }
                                 break label188;
                              case 2134859634:
                                 var2 ^= var3 ^ 305024734;
                                 break label206;
                              default:
                                 continue;
                           }

                           var3 = (var1 | var9) ^ 123235737;
                        }

                        var3 = (var1 | var9) ^ 1526193135;
                     }

                     var3 = (var1 | var9) ^ -1635731294;
                  }

                  var3 = (var1 | var9) ^ -1815599637;
               }

               var3 = (var1 | var9) ^ 1151529677;
            }

            var3 = (var1 | var9) ^ 1269505221;
         }

         var3 = (var1 | var9) ^ -1162531877;
      }
   }

   private static int D(int var0, int var1) {
      int var4 = 1890912600;
      int var3 = v ^ 2110732690;
      int var2 = u[var0 ^ (var3 | var4) ^ 474552998] ^ var1 ^ var0;
      var2 += (var3 | var4) ^ 1911917954;
      var2 ^= (var3 | var4) ^ 1911887486;
      var2 ^= (var3 | var4) ^ 1911902656;
      var2 ^= (var3 | var4) ^ 1911912026;
      var2 += (var3 | var4) ^ 1911939100;
      var2 -= (var3 | var4) ^ 1911903234;
      var2 ^= (var3 | var4) ^ 1911897891;
      return var2 + ((var3 | var4) ^ 1911946441);
   }

   private boolean B(class_1657 var1) {
      int var14 = 1853656583;
      int var13 = -1843775255;
      int var12 = -1290071595;
      int var11 = 1273944523;
      int var10 = 1962074089;
      int var9 = -2052795223;
      int var6 = t & -2052795223 ^ v ^ -1006961018;
      int var8 = 0;
      int var7 = (var6 | var9) ^ 1373906570;
      var8 = (var6 | var9) ^ -145274923;

      while (true) {
         label137:
         while (true) {
            label128:
            while (true) {
               label124:
               while (true) {
                  label120:
                  while (true) {
                     switch (var8) {
                        case -2037865644:
                           var8 = (var6 | var9) ^ 71189585;
                           continue;
                        case -1607641806:
                           var7 ^= var8 ^ -2089984950;
                           var8 = (var6 | var9) ^ 875406677;
                           continue;
                        case -1050513029:
                           double var15 = (Double)this.a.get();
                           double var4 = x(this.mc.field_1724.method_33571(), var1.method_5829());
                           if (var4 <= var15 * var15) {
                              var8 = (var6 | var9) ^ 826861136;
                           } else {
                              var8 = (var6 | var9) ^ -648132956;
                           }

                           int var10000;
                           label87:
                           while (true) {
                              switch (var8) {
                                 case -289597013:
                                    var7 ^= var8 ^ -1492304762;
                                    var8 = (var6 | var9) ^ -381011321;
                                    break;
                                 case 111917407:
                                    var7 ^= var8 ^ 1327209586;
                                    var8 = (var6 | var9) ^ -934603845;
                                    break;
                                 case 398388288:
                                    var10000 = -D((var7 | var8 ^ var13) ^ var8 ^ -1212695865, (var6 | var8 ^ var13) ^ (var7 | var8 ^ var13) ^ var8 ^ 2063772896)
                                       + D((var7 | var8 ^ var13) ^ var8 ^ -1212695864, (var6 | var8 ^ var13) ^ (var7 | var8 ^ var13) ^ var8 ^ 987419362);
                                    break label87;
                                 case 918537596:
                                    var10000 = D((var7 | var8 ^ var12) ^ var8 ^ -1766419464, (var6 | var8 ^ var12) ^ (var7 | var8 ^ var12) ^ var8 ^ -1280049701)
                                       - D((var7 | var8 ^ var12) ^ var8 ^ -1766419463, (var6 | var8 ^ var12) ^ (var7 | var8 ^ var12) ^ var8 ^ 1922636789)
                                       - D((var7 | var8 ^ var12) ^ var8 ^ -1766419462, (var6 | var8 ^ var12) ^ (var7 | var8 ^ var12) ^ var8 ^ 1356586550);
                                    break label87;
                              }
                           }

                           var7 ^= 716506112;
                           return (boolean)var10000;
                        case -1032847126:
                           if (var1.method_5805()) {
                              var8 = (var6 | var9) ^ -562549727;
                              continue;
                           }
                           break label137;
                        case -951153227:
                           var7 ^= var8 ^ 1402160798;
                           var8 = (var6 | var9) ^ -386018126;
                           continue;
                        case -882896343:
                           var7 ^= var8 ^ 160355958;
                           var8 = (var6 | var9) ^ 688192337;
                           continue;
                        case -834007710:
                           return (boolean)(-D((var7 | var8 ^ var11) ^ var8 ^ 638081522, (var6 | var8 ^ var11) ^ (var7 | var8 ^ var11) ^ var8 ^ 1681502414)
                              + D((var7 | var8 ^ var11) ^ var8 ^ 638081523, (var6 | var8 ^ var11) ^ (var7 | var8 ^ var11) ^ var8 ^ -1373376017));
                        case -607405142:
                           if (var1 != this.mc.field_1724) {
                              var8 = (var6 | var9) ^ -362985286;
                              continue;
                           }
                           break label120;
                        case -338142546:
                           return (boolean)((
                                 D((var7 | var8 ^ var14) ^ var8 ^ 433268017, (var6 | var8 ^ var14) ^ (var7 | var8 ^ var14) ^ var8 ^ 1135497161)
                                    ^ D((var7 | var8 ^ var14) ^ var8 ^ 433268018, (var6 | var8 ^ var14) ^ (var7 | var8 ^ var14) ^ var8 ^ -716244723)
                              )
                              - D((var7 | var8 ^ var14) ^ var8 ^ 433268019, (var6 | var8 ^ var14) ^ (var7 | var8 ^ var14) ^ var8 ^ -223247181));
                        case -246019264:
                           return (boolean)(-(
                              D((var7 | var8 ^ var10) ^ var8 ^ 587627743, (var6 | var8 ^ var10) ^ (var7 | var8 ^ var10) ^ var8 ^ -318675299)
                                 ^ D((var7 | var8 ^ var10) ^ var8 ^ 587627736, (var6 | var8 ^ var10) ^ (var7 | var8 ^ var10) ^ var8 ^ 537745796)
                           ));
                        case -183292446:
                           var7 ^= var8 ^ 1556332586;
                           var8 = (var6 | var9) ^ 297792153;
                           continue;
                        case -151976790:
                           if (var1 instanceof FakePlayerEntity) {
                              var8 = (var6 | var9) ^ -1510764651;
                              continue;
                           }
                           break;
                        case -146123555:
                           if (!var1.method_7325()) {
                              var8 = (var6 | var9) ^ 414937678;
                              continue;
                           }
                           break label137;
                        case 13638603:
                           var7 ^= var8 ^ -1937180194;
                           break label124;
                        case 26072026:
                           var8 = (var6 | var9) ^ 683649830;
                           continue;
                        case 120392767:
                           var7 ^= var8 ^ -1210826430;
                           break label128;
                        case 349400322:
                           FakePlayerEntity var2 = (FakePlayerEntity)var1;
                           if (var2.noHit) {
                              var7 ^= 1486094176;
                              return (boolean)(-D((var7 | var9) ^ -632596796, (var6 | var9) ^ (var7 | var9) ^ 699645141)
                                 ^ D((var7 | var9) ^ -632596795, (var6 | var9) ^ (var7 | var9) ^ 1936942284));
                           }
                           break;
                        case 626020206:
                           break label124;
                        case 681752622:
                           if (var1 != null) {
                              var8 = (var6 | var9) ^ 1501387951;
                              continue;
                           }
                           break label120;
                        case 737527161:
                           var8 = (var6 | var9) ^ 782496955;
                           continue;
                        case 894202693:
                           var7 ^= var8 ^ -1345521611;
                           break label128;
                        case 900249409:
                           var7 ^= var8 ^ -2016511038;
                           var8 = (var6 | var9) ^ 495320849;
                           continue;
                        case 923282249:
                           if (!Friends.get().shouldAttack(var1)) {
                              var8 = (var6 | var9) ^ 719770137;
                           } else {
                              var8 = (var6 | var9) ^ 345370066;
                           }
                           continue;
                        case 941614234:
                           var7 ^= var8 ^ 1459289624;
                           var8 = (var6 | var9) ^ 513248896;
                           continue;
                        case 1639079771:
                           switch (var7) {
                              case -2015652792:
                              default:
                                 var8 = (var6 | var9) ^ -551164880;
                                 continue;
                              case -1911432847:
                                 var8 = (var6 | var9) ^ -656870460;
                                 continue;
                              case 1779677650:
                                 var8 = (var6 | var9) ^ -356938562;
                                 continue;
                           }
                        case 2047242350:
                           var8 = (var6 | var9) ^ -886664455;
                        default:
                           continue;
                     }

                     var8 = (var6 | var9) ^ -404087967;
                  }

                  var8 = (var6 | var9) ^ -89804651;
               }

               var8 = (var6 | var9) ^ -1102602080;
            }

            var8 = (var6 | var9) ^ -201311614;
         }

         var8 = (var6 | var9) ^ 2144905929;
      }
   }
}
