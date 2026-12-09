package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import com.hwell.hwelladdon.HwellAddon;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Iterator;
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

public class DropInvModule extends Module {
   private static final int[] k;
   private int a;
   private final Setting<Boolean> b;
   private final Setting<Integer> c;
   private final Setting<DropMode> d;
   public static final int j = StringDecrypt.c(MethodHandles.lookup().lookupClass(), l ^ -177042693);
   private final SettingGroup e;
   private final SettingGroup f;
   private final Setting<Integer> g;
   private final Setting<List<class_1792>> h;
   private final Setting<Boolean> i;
   private static final int l = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), -1355773447);

   public DropInvModule() {
      int var3 = 11188623;
      int var1 = j & 11188623 ^ l ^ -1489380126;
      int var2 = (var1 | var3) ^ -1199893975;
      super(
         HwellAddon.HWELLADDON_CUSTOM,
         "hwell-drop-inv",
         "Tự động vứt item được chọn ra ngoài."
      );
      this.f = this.settings.getDefaultGroup();
      this.e = this.settings.createGroup("Safety");
      this.d = this.f
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("drop-mode"))
                     .description(
                        "THROW_ALL: Ném nhiều stack cùng lúc (khuyên dùng).\\"
                     ))
                  .defaultValue(o.THROW_ALL))
               .build()
         );
      this.h = this.f
         .add(
            ((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
                        .name("items"))
                     .description("Danh sách item cần vứt ra ngoài."))
                  .defaultValue(List.of(class_1802.field_8831)))
               .build()
         );
      this.c = this.f
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("items-per-tick"))
                     .description(
                        "Số slot vứt mỗi tick (Chỉ dùng cho THROW_ALL). Để 5-10 để tránh bị kick."
                     ))
                  .defaultValue(5))
               .range(1, k((var2 | var3) ^ -1130008225, (var1 | var3) ^ (var2 | var3) ^ 849913444))
               .sliderRange(1, k((var2 | var3) ^ -1130008226, (var1 | var3) ^ (var2 | var3) ^ 1621594160))
               .build()
         );
      this.b = this.f
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("never-turn-off"))
                     .description(
                        "Không bao giờ tự tắt (chạy ngầm mãi mãi, có item là vứt)."
                     ))
                  .defaultValue(false))
               .build()
         );
      this.g = this.f
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("drop-delay"))
                     .description("Tick chờ giữa các đợt vứt."))
                  .defaultValue(1))
               .range(0, k((var2 | var3) ^ -1130008227, (var1 | var3) ^ (var2 | var3) ^ -1052549929))
               .sliderRange(0, k((var2 | var3) ^ -1130008228, (var1 | var3) ^ (var2 | var3) ^ 109111235))
               .build()
         );
      this.i = this.e
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("turn-off-on-hurt"))
                     .description(
                        "Tự động tắt khi bị đánh (không áp dụng nếu Never Turn Off đang bật)."
                     ))
                  .defaultValue(true))
               .build()
         );
      this.a = 0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @EventHandler
   private void a(Pre var1) {
      int var17 = -1263141252;
      int var16 = 525575402;
      int var15 = 208771307;
      int var14 = 233659259;
      int var13 = -431986990;
      int var12 = -470317936;
      int var11 = 619623866;
      int var10 = 787156977;
      int var7 = j & 208771307 ^ l ^ 963271738;
      int var9 = 0;
      int var8 = (var7 | var15) ^ 1313648308;
      var9 = (var7 | var15) ^ -1465345840;

      while (true) {
         label271:
         while (true) {
            switch (var9) {
               case -1780938949:
                  if (this.mc.field_1724 != null) {
                     var9 = (var7 | var15) ^ -1837001401;
                     continue;
                  }
                  break;
               case -1620144144:
                  if (this.a > 0) {
                     var9 = (var7 | var15) ^ 1832778263;
                  } else {
                     var9 = (var7 | var15) ^ 525442963;
                  }
                  continue;
               case -1544748937:
                  this.toggle();
                  return;
               case -1357510344:
                  var8 ^= var9 ^ -613001737;
                  var9 = (var7 | var15) ^ -1575022565;
                  continue;
               case -1343223124:
                  var9 = (var7 | var15) ^ -1993667305;
                  continue;
               case -1269619337:
                  var8 ^= var9 ^ 1696684530;
                  var9 = (var7 | var15) ^ 504293423;
                  continue;
               case -1269132548:
                  if (this.mc.field_1761 != null) {
                     var9 = (var7 | var15) ^ -1994212708;
                     continue;
                  }
                  break;
               case -833815171:
                  var9 = (var7 | var15) ^ 1395800899;
                  continue;
               case -636153161:
                  return;
               case 501531058:
                  var8 ^= var9 ^ -1031635165;
                  var9 = (var7 | var15) ^ -1633902692;
                  continue;
               case 503642452:
                  class_1703 var2 = this.mc.field_1724.field_7512;
                  if (!var2.method_34255().method_7960()) {
                     var9 = (var7 | var15) ^ -1599766903;
                  } else {
                     var9 = (var7 | var15) ^ -1262865341;
                  }

                  while (true) {
                     switch (var9) {
                        case -1983140952:
                           var8 ^= var9 ^ -1520116204;
                           var9 = (var7 | var15) ^ -1434954430;
                           break;
                        case -1760965975:
                           List var3 = this.g(var2);
                           if (var3.isEmpty()) {
                              var9 = (var7 | var15) ^ 1773750416;
                           } else {
                              var9 = (var7 | var15) ^ -1141481577;
                           }

                           while (true) {
                              label225:
                              while (true) {
                                 int var4;
                                 label194:
                                 switch (var9) {
                                    case -2057604052:
                                       this.a = -(
                                          -k(
                                             (var8 | var9 ^ -1993675577) ^ var9 ^ -302292422,
                                             (var7 | var9 ^ -1993675577) ^ (var8 | var9 ^ -1993675577) ^ var9 ^ -1016291826
                                          )
                                       );
                                       break label225;
                                    case -2037923716:
                                       var8 ^= var9 ^ -1799126844;
                                       var9 = (var7 | var15) ^ 192860195;
                                       continue;
                                    case -1912864635:
                                       if ((Boolean)this.b.get()) {
                                          var9 = (var7 | var15) ^ -703460631;
                                       } else {
                                          var9 = (var7 | var15) ^ 1403073113;
                                       }
                                       continue;
                                    case -1681366106:
                                       this.toggle();
                                       break label225;
                                    case -1402294961:
                                       var8 ^= var9 ^ 1848086898;
                                       var9 = (var7 | var15) ^ -683646510;
                                       continue;
                                    case -1302521098:
                                       var8 ^= var9 ^ -1085708897;
                                       var9 = (var7 | var15) ^ -2093224710;
                                       continue;
                                    case -1102417135:
                                       return;
                                    case -365822407:
                                       var4 = (Integer)var3.get(
                                          k((var8 | var9 ^ var13) ^ var9 ^ 278391350, (var7 | var9 ^ var13) ^ (var8 | var9 ^ var13) ^ var9 ^ 864586706)
                                             + k((var8 | var9 ^ var13) ^ var9 ^ 278391351, (var7 | var9 ^ var13) ^ (var8 | var9 ^ var13) ^ var9 ^ 534716859)
                                             + k((var8 | var9 ^ var13) ^ var9 ^ 278391348, (var7 | var9 ^ var13) ^ (var8 | var9 ^ var13) ^ var9 ^ -221916229)
                                       );
                                       if (!var2.method_34255().method_7960()) {
                                          var9 = (var7 | var15) ^ -242575100;
                                       } else {
                                          var9 = (var7 | var15) ^ -1341747441;
                                       }
                                       break;
                                    case -345795326:
                                       var8 ^= var9 ^ -1209585064;
                                       var9 = (var7 | var15) ^ -1205146681;
                                       continue;
                                    case 27050896:
                                       var4 = k((var8 | var9 ^ var14) ^ var9 ^ 2033628309, (var7 | var9 ^ var14) ^ (var8 | var9 ^ var14) ^ var9 ^ -1410200526)
                                             + k((var8 | var9 ^ var14) ^ var9 ^ 2033628308, (var7 | var9 ^ var14) ^ (var8 | var9 ^ var14) ^ var9 ^ -1693829954)
                                          ^ k((var8 | var9 ^ var14) ^ var9 ^ 2033628307, (var7 | var9 ^ var14) ^ (var8 | var9 ^ var14) ^ var9 ^ -401946571);
                                       Iterator var5 = var3.iterator();
                                       var9 = (var7 | var15) ^ -1358373697;

                                       label184:
                                       while (true) {
                                          label175: {
                                             int var6;
                                             switch (var9) {
                                                case -1890726057:
                                                   var6 = (Integer)var5.next();
                                                   if (var4 >= (Integer)this.c.get()) {
                                                      var9 = (var7 | var15) ^ 851692115;
                                                   } else {
                                                      var9 = (var7 | var15) ^ 804050147;
                                                   }
                                                   break;
                                                case -1837546668:
                                                   var8 ^= var9 ^ -872743284;
                                                   var9 = (var7 | var15) ^ 765685890;
                                                   continue;
                                                case -1781664038:
                                                   var8 ^= var9 ^ 653350146;
                                                   var9 = (var7 | var15) ^ 743588618;
                                                   continue;
                                                case 282259305:
                                                   if (var5.hasNext()) {
                                                      var9 = (var7 | var15) ^ 76930577;
                                                      continue;
                                                   }
                                                   break label175;
                                                case 287562977:
                                                   this.a = (Integer)this.g.get();
                                                   var9 = (var7 | var15) ^ -1632403127;
                                                   break label194;
                                                case 971260410:
                                                   var8 ^= var9 ^ -142749467;
                                                   var9 = (var7 | var15) ^ -1304670020;
                                                default:
                                                   continue;
                                             }

                                             label174:
                                             while (true) {
                                                switch (var9) {
                                                   case 263345592:
                                                      var8 ^= var9 ^ -1054096217;
                                                      var9 = (var7 | var15) ^ 1751550818;
                                                      break;
                                                   case 312298248:
                                                      var8 ^= var9 ^ -2054723633;
                                                      var9 = (var7 | var15) ^ 777233386;
                                                      break;
                                                   case 321010689:
                                                      this.mc
                                                         .field_1761
                                                         .method_2906(
                                                            var2.field_7763,
                                                            var6,
                                                            (
                                                                  k(
                                                                        (var8 | var9 ^ var16) ^ var9 ^ 1804094211,
                                                                        (var7 | var9 ^ var16) ^ (var8 | var9 ^ var16) ^ var9 ^ -1349177633
                                                                     )
                                                                     ^ k(
                                                                        (var8 | var9 ^ var16) ^ var9 ^ 1804094208,
                                                                        (var7 | var9 ^ var16) ^ (var8 | var9 ^ var16) ^ var9 ^ 1391954782
                                                                     )
                                                               )
                                                               + k(
                                                                  (var8 | var9 ^ var16) ^ var9 ^ 1804094209,
                                                                  (var7 | var9 ^ var16) ^ (var8 | var9 ^ var16) ^ var9 ^ 741516420
                                                               ),
                                                            class_1713.field_7795,
                                                            this.mc.field_1724
                                                         );
                                                      var4++;
                                                      var9 = (var7 | var15) ^ -1358373697;
                                                      continue label184;
                                                   case 1427575945:
                                                      break label174;
                                                }
                                             }
                                          }

                                          var9 = (var7 | var15) ^ -1464047311;
                                       }
                                    case 104331339:
                                       var8 ^= var9 ^ 1314336743;
                                       var9 = (var7 | var15) ^ 1022188667;
                                       continue;
                                    case 906973128:
                                       if (this.d.get() == o.THROW_ALL) {
                                          var9 = (var7 | var15) ^ 994469792;
                                       } else {
                                          var9 = (var7 | var15) ^ -1860488540;
                                       }
                                       continue;
                                    case 1422448507:
                                       var8 ^= var9 ^ 1244857862;
                                       var9 = (var7 | var15) ^ -1332895890;
                                       continue;
                                    case 1859169714:
                                       var8 ^= var9 ^ 844368616;
                                       var9 = (var7 | var15) ^ -1497760691;
                                    default:
                                       continue;
                                 }

                                 while (true) {
                                    switch (var9) {
                                       case -1921576732:
                                          var8 ^= var9 ^ -303700619;
                                          var9 = (var7 | var15) ^ -755530864;
                                          break;
                                       case -1547559262:
                                          var8 ^= var9 ^ 8749417;
                                          var9 = (var7 | var15) ^ 1399871375;
                                          break;
                                       case -1195088233:
                                          this.mc
                                             .field_1761
                                             .method_2906(
                                                var2.field_7763,
                                                -(
                                                   k(
                                                         (var8 | var9 ^ var17) ^ var9 ^ 585111435,
                                                         (var7 | var9 ^ var17) ^ (var8 | var9 ^ var17) ^ var9 ^ 1043277860
                                                      )
                                                      - k(
                                                         (var8 | var9 ^ var17) ^ var9 ^ 585111436,
                                                         (var7 | var9 ^ var17) ^ (var8 | var9 ^ var17) ^ var9 ^ 90955508
                                                      )
                                                ),
                                                (
                                                      k(
                                                            (var8 | var9 ^ var17) ^ var9 ^ 585111437,
                                                            (var7 | var9 ^ var17) ^ (var8 | var9 ^ var17) ^ var9 ^ -1547629120
                                                         )
                                                         ^ k(
                                                            (var8 | var9 ^ var17) ^ var9 ^ 585111438,
                                                            (var7 | var9 ^ var17) ^ (var8 | var9 ^ var17) ^ var9 ^ 708666902
                                                         )
                                                   )
                                                   - k(
                                                      (var8 | var9 ^ var17) ^ var9 ^ 585111439,
                                                      (var7 | var9 ^ var17) ^ (var8 | var9 ^ var17) ^ var9 ^ -2092915951
                                                   ),
                                                class_1713.field_7790,
                                                this.mc.field_1724
                                             );
                                          this.a = (Integer)this.g.get();
                                          var9 = (var7 | var15) ^ -1632403127;
                                          break;
                                       case -855963921:
                                          var8 ^= var9 ^ -1402342530;
                                          var9 = (var7 | var15) ^ -2051671684;
                                          break;
                                       case -276423557:
                                          this.mc
                                             .field_1761
                                             .method_2906(
                                                var2.field_7763,
                                                var4,
                                                (
                                                      k(
                                                            (var8 | var9 ^ var12) ^ var9 ^ 1973579116,
                                                            (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ 1947859487
                                                         )
                                                         ^ k(
                                                            (var8 | var9 ^ var12) ^ var9 ^ 1973579117,
                                                            (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ 1838090740
                                                         )
                                                   )
                                                   - k(
                                                      (var8 | var9 ^ var12) ^ var9 ^ 1973579118,
                                                      (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ -450647022
                                                   ),
                                                class_1713.field_7793,
                                                this.mc.field_1724
                                             );
                                          this.a = k(
                                                   (var8 | var9 ^ var12) ^ var9 ^ 1973579119, (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ 1304299063
                                                )
                                                - k((var8 | var9 ^ var12) ^ var9 ^ 1973579112, (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ 24520954)
                                             ^ k((var8 | var9 ^ var12) ^ var9 ^ 1973579113, (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ -831839611);
                                          var9 = (var7 | var15) ^ -1632403127;
                                          break;
                                       case 1845610596:
                                          return;
                                    }
                                 }
                              }

                              var9 = (var7 | var15) ^ -1892907747;
                           }
                        case -1679451070:
                           var8 ^= var9 ^ 1007638626;
                           var9 = (var7 | var15) ^ 367964858;
                           break;
                        case -1646993054:
                           var9 = (var7 | var15) ^ -988402792;
                           break;
                        case -127421325:
                           if (this.d.get() == o.THROW_ALL) {
                              var9 = (var7 | var15) ^ -1500249175;
                           } else {
                              var9 = (var7 | var15) ^ -1262865341;
                           }
                           break;
                        case 681520465:
                           this.a = (
                                 k((var8 | var9 ^ var11) ^ var9 ^ -2127201192, (var7 | var9 ^ var11) ^ (var8 | var9 ^ var11) ^ var9 ^ -1182312033)
                                    ^ k((var8 | var9 ^ var11) ^ var9 ^ -2127201191, (var7 | var9 ^ var11) ^ (var8 | var9 ^ var11) ^ var9 ^ 1199718230)
                              )
                              - k((var8 | var9 ^ var11) ^ var9 ^ -2127201194, (var7 | var9 ^ var11) ^ (var8 | var9 ^ var11) ^ var9 ^ 1729013965);
                           return;
                     }
                  }
               case 572522616:
                  var8 ^= var9 ^ 1493227520;
                  var9 = (var7 | var15) ^ 594896575;
                  continue;
               case 580556570:
                  this.a = this.a
                     - -(
                        k((var8 | var9 ^ var10) ^ var9 ^ 2067047425, (var7 | var9 ^ var10) ^ (var8 | var9 ^ var10) ^ var9 ^ -78333335)
                           - k((var8 | var9 ^ var10) ^ var9 ^ 2067047424, (var7 | var9 ^ var10) ^ (var8 | var9 ^ var10) ^ var9 ^ -38082930)
                     );
                  return;
               case 595556292:
                  if ((Boolean)this.i.get()) {
                     var9 = (var7 | var15) ^ -214080874;
                     continue;
                  }
                  break label271;
               case 1260364993:
                  var8 ^= var9 ^ 495437988;
                  var9 = (var7 | var15) ^ -412840612;
                  continue;
               case 1347184124:
                  var8 ^= var9 ^ 2089976726;
                  var9 = (var7 | var15) ^ 535496945;
                  continue;
               case 1356998047:
                  var9 = (var7 | var15) ^ 1192219065;
                  continue;
               case 1849926824:
                  if (!(Boolean)this.b.get()) {
                     var9 = (var7 | var15) ^ 1838398068;
                     continue;
                  }
                  break label271;
               case 2055097938:
                  if (this.mc.field_1724.field_6235 > 0) {
                     var9 = (var7 | var15) ^ 546659929;
                     continue;
                  }
                  break label271;
               default:
                  continue;
            }

            var9 = (var7 | var15) ^ 1986935594;
         }

         var9 = (var7 | var15) ^ -1838704941;
      }
   }

   public String getInfoString() {
      int var4 = 1393751304;
      int var1 = j & 1393751304 ^ l ^ -256205347;
      int var3 = 0;
      int var2 = (var1 | var4) ^ 1234049404;
      var3 = (var1 | var4) ^ 612028214;

      String var10000;
      label25:
      while (true) {
         switch (var3) {
            case -1293577041:
               var2 ^= var3 ^ 1848739413;
               var3 = (var1 | var4) ^ -1649747219;
               break;
            case -739755880:
               if (this.d.get() == o.THROW_ALL) {
                  var3 = (var1 | var4) ^ 1165452033;
               } else {
                  var3 = (var1 | var4) ^ -1870227938;
               }
               break;
            case 1729388976:
               var2 ^= var3 ^ -1145015478;
               var3 = (var1 | var4) ^ -1614834795;
               break;
            case 1747805243:
               var10000 = "Pickup Drop";
               break label25;
            case 1782066499:
               var10000 = "Fast Drop";
               break label25;
         }
      }

      var2 ^= -1816241033;
      return var10000;
   }

   public void onActivate() {
      int var3 = 2075172629;
      int var1 = j & 2075172629 ^ l ^ 596853436;
      int var2 = (var1 | var3) ^ -149785595;
      HwellAddon.sendJoinMessage(this.mc.field_1724);
      this.a = k((var2 | var3) ^ 1558459159, (var1 | var3) ^ (var2 | var3) ^ 1388491148)
         + k((var2 | var3) ^ 1558459158, (var1 | var3) ^ (var2 | var3) ^ -957960485)
         + k((var2 | var3) ^ 1558459157, (var1 | var3) ^ (var2 | var3) ^ 117608049);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private List<Integer> g(class_1703 var1) {
      int var12 = -360040355;
      int var11 = 741602937;
      int var10 = 21063873;
      int var7 = j & 741602937 ^ l ^ 808625489;
      int var9 = 0;
      int var8 = (var7 | var11) ^ -364489078;
      ArrayList var2 = new ArrayList();
      if (var1 == this.mc.field_1724.field_7498) {
         var9 = (var7 | var11) ^ 1681065538;
      } else {
         var9 = (var7 | var11) ^ -912084066;
      }

      int var3;
      int var4;
      label93:
      while (true) {
         switch (var9) {
            case -1995489919:
               switch (var8) {
                  case -1539303105:
                     var9 = (var7 | var11) ^ -857972743;
                     continue;
                  case -696407823:
                     var9 = (var7 | var11) ^ 1476928475;
                     continue;
                  case 2078355918:
                  default:
                     var9 = (var7 | var11) ^ -425626991;
                     continue;
               }
            case -960901596:
               var3 = k((var8 | var9 ^ var12) ^ var9 ^ 240253972, (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ 365719939)
                  + k((var8 | var9 ^ var12) ^ var9 ^ 240253971, (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ -980230572)
                  + k((var8 | var9 ^ var12) ^ var9 ^ 240253970, (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ 899145959);
               var4 = -k((var8 | var9 ^ var12) ^ var9 ^ 240253969, (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ -496769491)
                  ^ k((var8 | var9 ^ var12) ^ var9 ^ 240253968, (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ 464730692);
               break label93;
            case -789404209:
               var9 = (var7 | var11) ^ 290021571;
               continue;
            case -627405590:
               var8 ^= var9 ^ 2081247069;
            case -174502427:
               var9 = (var7 | var11) ^ -1254833158;
               continue;
            case -253255294:
               var8 ^= var9 ^ 584615582;
               break;
            case 762486456:
               var3 = var1.field_7761.size()
                  - (
                     -k((var8 | var9 ^ var10) ^ var9 ^ -442848109, (var7 | var9 ^ var10) ^ (var8 | var9 ^ var10) ^ var9 ^ 304650209)
                        ^ k((var8 | var9 ^ var10) ^ var9 ^ -442848110, (var7 | var9 ^ var10) ^ (var8 | var9 ^ var10) ^ var9 ^ -281144970)
                  );
               var4 = var1.field_7761.size();
               break label93;
            case 1476982841:
               var8 ^= var9 ^ -438277053;
               var9 = (var7 | var11) ^ -92131233;
               continue;
            case 1681120672:
               var8 ^= var9 ^ -639940134;
               break;
            default:
               continue;
         }

         var9 = (var7 | var11) ^ -322348108;
      }

      var8 ^= 2115064771;
      int var5 = var3;

      label86:
      while (true) {
         var9 = (var7 | var11) ^ 1594356926;

         while (true) {
            switch (var9) {
               case -755470026:
                  var8 ^= var9 ^ 1362066494;
                  var9 = (var7 | var11) ^ 1046394822;
                  break;
               case -641831242:
                  class_1799 var6 = var1.method_7611(var5).method_7677();
                  if (!var6.method_7960()) {
                     var9 = (var7 | var11) ^ 2067596177;
                  } else {
                     var9 = (var7 | var11) ^ -298959972;
                  }

                  while (true) {
                     switch (var9) {
                        case -1276535034:
                           var9 = (var7 | var11) ^ -689777191;
                           continue;
                        case -1214788046:
                           if (((List)this.h.get()).contains(var6.method_7909())) {
                              var9 = (var7 | var11) ^ -1882037891;
                              continue;
                           }
                           break;
                        case -770325017:
                           var8 ^= var9 ^ -177922698;
                           var9 = (var7 | var11) ^ 632298624;
                           continue;
                        case -354866270:
                           var2.add(var5);
                           break;
                        case 428598011:
                           var5++;
                           continue label86;
                        case 1191640554:
                           var9 = (var7 | var11) ^ -1951649719;
                        default:
                           continue;
                     }

                     var9 = (var7 | var11) ^ -298959972;
                  }
               case -201657557:
                  var8 ^= var9 ^ 1456225966;
                  var9 = (var7 | var11) ^ -444231475;
                  break;
               case 40192445:
                  return var2;
               case 1664879301:
                  var8 ^= var9 ^ -512090159;
                  var9 = (var7 | var11) ^ 1528828250;
                  break;
               case 1729883937:
                  if (var5 < var4) {
                     var9 = (var7 | var11) ^ -809431728;
                  } else {
                     var9 = (var7 | var11) ^ -289173683;
                  }
            }
         }
      }
   }

   static {
      int var2 = -1561596000;
      int var1 = 0;
      int var0 = l ^ -910342216;
      var1 = var2 ^ -708978731;

      while (true) {
         switch (var1) {
            case 842969060:
               var0 ^= var1 ^ -650211452;
               var1 = var2 ^ -131763044;
               break;
            case 1523489596:
               byte var10000 = 0;
               byte var10001 = 0;
               var0 ^= -762147758;
               k = new int[(var0 | var2) ^ -150999098];
               var0 ^= 966866387;
               byte[] var10002 = "x\u000e\u001d\u0003*\u0001+V\u008båçÂL&\\Ñ½\u00162\u0019»øn\u000e\u0001ÓA=Ù~\u0097\u0088¨J\u0082%FN\u0016\u000e\u0002j<\u001bâ\u00140\nØ\u008f\u009eZÍ«\u0081îà\u0004r\u009c\u0000PÜö\u009dÜæZ\u0010ØGN8\u0013\u0090w;\u0089\u0013\u0005\u0000Íé\u00854Mu¢^µ½i*\u007f\u008d\u0084î½çHJó\u0018\u001cE\u0080/¾ \n'\u0019'°2:æ\u0002q\u0083¬\u0013m+\u0085\u0014\u0082Yþ\u0099yÀ\u009aÛ¸¯\u0012óä\u0080'qUÈv\u0004eÅXüâ\u008cºOð÷ÅWÉÓ/\u0004q¢z\u0012F\u009a[<ßä\u0086ðÈ(?É\u00933?3ø]\u001c\u008c\u008f8\u001a¢Ì\u009f7PlÕ5§ý\u008d¹\u009dè§½]Ý#ù\u008a¨\u0094\u008dR½þÎÂðÛ\rç\u00adv\u0087H6\u000b4gs\n¤\tÝ\u009e*\u008eªN\u007f\u0007Vw&\u009bþ\fÄ(P6"
                  .getBytes("ISO-8859-1");

               int var32;
               int var41;
               do {
                  var0 ^= -337212452;
                  var0 ^= -2115175476;
                  var41 = (var10002[var10001] & 255) << 24;
                  var0 ^= 869220150;

                  label45:
                  while (true) {
                     switch (var0) {
                        case -1804477940:
                           var0 ^= -1975293342;
                           break label45;
                        case -808506083:
                           var0 ^= -868419539;
                           break;
                        case -255333924:
                        default:
                           var0 ^= -307409118;
                           break label45;
                     }
                  }

                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= -610298771;
                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= 1051802986;
                  var41 |= (var10002[var10001 + 1] & 255) << 16 | var10006 | var10007;
                  var0 ^= 689786631;
                  int var47 = (var0 | var2) ^ 224533169 ^ j;
                  var0 ^= -1468758639;
                  k[var10000] = var41 ^ var47;
                  var10000 += 1;
                  var32 = var10001 + 4;
                  var10001 += 4;
                  var41 = var10002.length;
                  var0 ^= -1212070187;
               } while (var32 < var41);

               var0 ^= -768928887;
               return;
            case 2002139253:
               var1 = var2 ^ -1865072572;
         }
      }
   }

   private static int k(int var0, int var1) {
      int var4 = -169180133;
      int var3 = l ^ -179111123;
      int var2 = k[var0 ^ (var3 | var4) ^ 1387624639] ^ var1 ^ var0;
      var2 -= (var3 | var4) ^ -169156755;
      var2 += (var3 | var4) ^ -169186464;
      var2 ^= (var3 | var4) ^ -169195938;
      var2 ^= (var3 | var4) ^ -169174778;
      var2 -= (var3 | var4) ^ -169190715;
      var2 += (var3 | var4) ^ -169191546;
      var2 ^= (var3 | var4) ^ -169152090;
      var2 -= (var3 | var4) ^ -169188202;
      var2 ^= (var3 | var4) ^ -169212526;
      return var2 ^ (var3 | var4) ^ -169168150;
   }
}
