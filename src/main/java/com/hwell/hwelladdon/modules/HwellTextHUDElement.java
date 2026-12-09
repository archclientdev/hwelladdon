package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import com.hwell.hwelladdon.HwellAddon;
import java.lang.invoke.MethodHandles;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.hud.HudElement;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.hud.HudRenderer;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import net.minecraft.class_1799;
import net.minecraft.class_310;

public class HwellTextHUDElement extends HudElement {
   private final class_310 a;
   public static final HudElementInfo<s> b;
   private final Setting<SettingColor> c;
   private final Setting<Boolean> d;
   private final Setting<Double> e;
   private final Setting<Boolean> f;
   private final SettingGroup g;
   private final Setting<Boolean> h;
   public static final int k = StringDecrypt.c(MethodHandles.lookup().lookupClass(), m ^ 1881142393);
   private static final int[] l;
   private final Setting<Boolean> i;
   private final Setting<SettingColor> j;
   private static final int m = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 210736340);

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void render(HudRenderer var1) {
      int var46 = -931393402;
      int var45 = -2048356840;
      int var44 = -1239511862;
      int var43 = -1643945007;
      int var42 = 649318416;
      int var41 = -975016383;
      int var40 = 1993208429;
      int var39 = -784077099;
      int var38 = 1074454649;
      int var37 = -215647147;
      int var36 = 655695479;
      int var35 = -1539321476;
      int var34 = 1959205375;
      int var33 = 790413355;
      int var30 = k & -2048356840 ^ m ^ 1152322915;
      int var32 = 0;
      int var31 = (var30 | var45) ^ 1435389065;
      var32 = (var30 | var45) ^ -1098562208;

      while (true) {
         switch (var32) {
            case -1965451246:
               var31 ^= var32 ^ 629551114;
               var32 = (var30 | var45) ^ -1557894000;
               break;
            case -689563467:
               var31 ^= var32 ^ -619909608;
               var32 = (var30 | var45) ^ -306710837;
               break;
            case 945711126:
               return;
            case 1802296253:
               if (this.a.field_1724 == null) {
                  var32 = (var30 | var45) ^ 51349096;
               } else {
                  var32 = (var30 | var45) ^ 1596982991;
               }
               break;
            case 1993208397:
               double var2 = (Double)this.e.get();
               double var4 = Double.longBitsToDouble(
                     (
                              400874110378755676L << (var32 ^ var40) >>> (var32 ^ var40) ^ (long)var31 & 4294967295L
                                 | (400874110378755676L >>> (var32 ^ var40) ^ (long)var31 & 4294967295L) << (var32 ^ var40)
                           )
                           - (
                              -7115690180594614770L << (var32 ^ var40) >>> (var32 ^ var40) ^ (long)var31 & 4294967295L
                                 | (-7115690180594614770L >>> (var32 ^ var40) ^ (long)var31 & 4294967295L) << (var32 ^ var40)
                           )
                        ^ (
                           1704816117149732226L << (var32 ^ var40) >>> (var32 ^ var40) ^ (long)var31 & 4294967295L
                              | (1704816117149732226L >>> (var32 ^ var40) ^ (long)var31 & 4294967295L) << (var32 ^ var40)
                        )
                  )
                  * var2;
               double var6 = Double.longBitsToDouble(
                     (
                           8014927551717483355L << (var32 ^ var40) >>> (var32 ^ var40) ^ (long)var31 & 4294967295L
                              | (8014927551717483355L >>> (var32 ^ var40) ^ (long)var31 & 4294967295L) << (var32 ^ var40)
                        )
                        + (
                           -4094676913924552324L << (var32 ^ var40) >>> (var32 ^ var40) ^ (long)var31 & 4294967295L
                              | (-4094676913924552324L >>> (var32 ^ var40) ^ (long)var31 & 4294967295L) << (var32 ^ var40)
                        )
                        - (
                           -4098541865271429621L << (var32 ^ var40) >>> (var32 ^ var40) ^ (long)var31 & 4294967295L
                              | (-4098541865271429621L >>> (var32 ^ var40) ^ (long)var31 & 4294967295L) << (var32 ^ var40)
                        )
                  )
                  * var2;
               double var8 = Double.longBitsToDouble(
                     (
                           8077757217648878210L << (var32 ^ var40) >>> (var32 ^ var40) ^ (long)var31 & 4294967295L
                              | (8077757217648878210L >>> (var32 ^ var40) ^ (long)var31 & 4294967295L) << (var32 ^ var40)
                        )
                        + (
                           2579717021124585190L << (var32 ^ var40) >>> (var32 ^ var40) ^ (long)var31 & 4294967295L
                              | (2579717021124585190L >>> (var32 ^ var40) ^ (long)var31 & 4294967295L) << (var32 ^ var40)
                        )
                        - (
                           229236831051288372L << (var32 ^ var40) >>> (var32 ^ var40) ^ (long)var31 & 4294967295L
                              | (229236831051288372L >>> (var32 ^ var40) ^ (long)var31 & 4294967295L) << (var32 ^ var40)
                        )
                  )
                  * var2;
               int var10 = i((var31 | var32 ^ var37) ^ var32 ^ 1997188235, (var30 | var32 ^ var37) ^ (var31 | var32 ^ var37) ^ var32 ^ -1369371582)
                  ^ i((var31 | var32 ^ var37) ^ var32 ^ 1997188234, (var30 | var32 ^ var37) ^ (var31 | var32 ^ var37) ^ var32 ^ -498744428)
                  ^ i((var31 | var32 ^ var37) ^ var32 ^ 1997188229, (var30 | var32 ^ var37) ^ (var31 | var32 ^ var37) ^ var32 ^ 299273543);
               int var11 = i((var31 | var32 ^ var37) ^ var32 ^ 1997188228, (var30 | var32 ^ var37) ^ (var31 | var32 ^ var37) ^ var32 ^ 211393960)
                  + i((var31 | var32 ^ var37) ^ var32 ^ 1997188231, (var30 | var32 ^ var37) ^ (var31 | var32 ^ var37) ^ var32 ^ -2021164962)
                  + i((var31 | var32 ^ var37) ^ var32 ^ 1997188230, (var30 | var32 ^ var37) ^ (var31 | var32 ^ var37) ^ var32 ^ -907826493);
               if ((Boolean)this.d.get()) {
                  var32 = (var30 | var45) ^ 267899767;
               } else {
                  var32 = (var30 | var45) ^ 1457324738;
               }

               while (true) {
                  switch (var32) {
                     case -2093704161:
                        var31 ^= var32 ^ 296408417;
                        var32 = (var30 | var45) ^ -2088126234;
                        continue;
                     case -1033095216:
                        var31 ^= var32 ^ 25149911;
                        var32 = (var30 | var45) ^ 269217980;
                        continue;
                     case -975016351:
                        double var12 = (double)var10 * var4
                           + (double)(
                                 var10
                                    - (
                                       i((var31 | var32 ^ var38) ^ var32 ^ -701144977, (var30 | var32 ^ var38) ^ (var31 | var32 ^ var38) ^ var32 ^ 1850677614)
                                          - i(
                                             (var31 | var32 ^ var38) ^ var32 ^ -701144978,
                                             (var30 | var32 ^ var38) ^ (var31 | var32 ^ var38) ^ var32 ^ 1585038470
                                          )
                                          - i(
                                             (var31 | var32 ^ var38) ^ var32 ^ -701144979,
                                             (var30 | var32 ^ var38) ^ (var31 | var32 ^ var38) ^ var32 ^ -259657459
                                          )
                                    )
                              )
                              * var6
                           + var8
                              * Double.longBitsToDouble(
                                 -(
                                       6928332735965442009L << (var32 ^ var41) >>> (var32 ^ var41) ^ (long)var31 & 4294967295L
                                          | (6928332735965442009L >>> (var32 ^ var41) ^ (long)var31 & 4294967295L) << (var32 ^ var41)
                                    )
                                    + (
                                       -6906725319316721703L << (var32 ^ var41) >>> (var32 ^ var41) ^ (long)var31 & 4294967295L
                                          | (-6906725319316721703L >>> (var32 ^ var41) ^ (long)var31 & 4294967295L) << (var32 ^ var41)
                                    )
                              );
                        double var14 = (double)var11 * var4
                           + (double)(
                                 var11
                                    - (
                                       i((var31 | var32 ^ var38) ^ var32 ^ -701144980, (var30 | var32 ^ var38) ^ (var31 | var32 ^ var38) ^ var32 ^ 1942113873)
                                          - i(
                                             (var31 | var32 ^ var38) ^ var32 ^ -701144973,
                                             (var30 | var32 ^ var38) ^ (var31 | var32 ^ var38) ^ var32 ^ 1668449111
                                          )
                                          + i(
                                             (var31 | var32 ^ var38) ^ var32 ^ -701144974,
                                             (var30 | var32 ^ var38) ^ (var31 | var32 ^ var38) ^ var32 ^ -1487035023
                                          )
                                    )
                              )
                              * var6
                           + var8
                              * Double.longBitsToDouble(
                                 (
                                       3478391325465306237L << (var32 ^ var41) >>> (var32 ^ var41) ^ (long)var31 & 4294967295L
                                          | (3478391325465306237L >>> (var32 ^ var41) ^ (long)var31 & 4294967295L) << (var32 ^ var41)
                                    )
                                    - (
                                       -3767313444673261691L << (var32 ^ var41) >>> (var32 ^ var41) ^ (long)var31 & 4294967295L
                                          | (-3767313444673261691L >>> (var32 ^ var41) ^ (long)var31 & 4294967295L) << (var32 ^ var41)
                                    )
                                    - (
                                       -1268411409330426522L << (var32 ^ var41) >>> (var32 ^ var41) ^ (long)var31 & 4294967295L
                                          | (-1268411409330426522L >>> (var32 ^ var41) ^ (long)var31 & 4294967295L) << (var32 ^ var41)
                                    )
                              );
                        this.setSize(var12, var14);
                        double var16 = (double)this.x;
                        double var18 = (double)this.y;
                        var1.quad(var16, var18, var12, var14, (Color)this.j.get());
                        double var20 = var18 + var8;
                        if ((Boolean)this.d.get()) {
                           var32 = (var30 | var45) ^ -344732375;
                        } else {
                           var32 = (var30 | var45) ^ 3876484;
                        }

                        label273:
                        while (true) {
                           label258: {
                              int var22;
                              switch (var32) {
                                 case -1560440721:
                                    var22 = i(
                                          (var31 | var32 ^ var36) ^ var32 ^ -1422344517, (var30 | var32 ^ var36) ^ (var31 | var32 ^ var36) ^ var32 ^ 716481744
                                       )
                                       + i((var31 | var32 ^ var36) ^ var32 ^ -1422344518, (var30 | var32 ^ var36) ^ (var31 | var32 ^ var36) ^ var32 ^ 64145925)
                                       - i((var31 | var32 ^ var36) ^ var32 ^ -1422344515, (var30 | var32 ^ var36) ^ (var31 | var32 ^ var36) ^ var32 ^ 381688409);
                                    var32 = (var30 | var45) ^ 1929229661;
                                    break;
                                 case -1328303878:
                                    if (!(Boolean)this.i.get()) {
                                       break label258;
                                    }

                                    var32 = (var30 | var45) ^ -1569569557;
                                    continue;
                                 case -707610535:
                                    var31 ^= var32 ^ 1660885075;
                                    var32 = (var30 | var45) ^ 1698311719;
                                    continue;
                                 case 17896382:
                                    var22 = -(-0);
                                    var32 = (var30 | var45) ^ 1229902271;
                                    break;
                                 case 1050301428:
                                    var31 ^= var32 ^ 606665000;
                                    var32 = (var30 | var45) ^ 1997803186;
                                    continue;
                                 case 1333170199:
                                    return;
                                 case 1702993387:
                                    var31 ^= var32 ^ -115080519;
                                    var32 = (var30 | var45) ^ -1700852022;
                                    continue;
                                 case 2006702646:
                                    var31 ^= var32 ^ 1451535454;
                                    var32 = (var30 | var45) ^ -721908381;
                                 default:
                                    continue;
                              }

                              label257:
                              while (true) {
                                 switch (var32) {
                                    case -1666756766:
                                       var31 ^= var32 ^ -1112000246;
                                       var32 = (var30 | var45) ^ -197213767;
                                       break;
                                    case -1491850368:
                                       var31 ^= var32 ^ -1396210207;
                                       var32 = (var30 | var45) ^ -838700268;
                                       break;
                                    case -896520025:
                                       var20 += var4 + var6;
                                       var32 = (var30 | var45) ^ 3876484;
                                       continue label273;
                                    case 257043363:
                                       var31 ^= var32 ^ 1257356922;
                                       var32 = (var30 | var45) ^ -498724994;
                                       break;
                                    case 468446665:
                                       if (var22
                                          < (
                                             i(
                                                      (var31 | var32 ^ var43) ^ var32 ^ 406709115,
                                                      (var30 | var32 ^ var43) ^ (var31 | var32 ^ var43) ^ var32 ^ 1358687858
                                                   )
                                                   - i(
                                                      (var31 | var32 ^ var43) ^ var32 ^ 406709112,
                                                      (var30 | var32 ^ var43) ^ (var31 | var32 ^ var43) ^ var32 ^ -1594152032
                                                   )
                                                ^ i(
                                                   (var31 | var32 ^ var43) ^ var32 ^ 406709113,
                                                   (var30 | var32 ^ var43) ^ (var31 | var32 ^ var43) ^ var32 ^ 1922132210
                                                )
                                          )) {
                                          var32 = (var30 | var45) ^ -625232514;
                                       } else {
                                          var32 = (var30 | var45) ^ -1658494601;
                                       }
                                       break;
                                    case 567762788:
                                       if (var22
                                          >= i((var31 | var32 ^ var35) ^ var32 ^ 356679, (var30 | var32 ^ var35) ^ (var31 | var32 ^ var35) ^ var32 ^ 38483062)
                                             - i(
                                                (var31 | var32 ^ var35) ^ var32 ^ 356672, (var30 | var32 ^ var35) ^ (var31 | var32 ^ var35) ^ var32 ^ 957315271
                                             )
                                             - i(
                                                (var31 | var32 ^ var35) ^ var32 ^ 356673,
                                                (var30 | var32 ^ var35) ^ (var31 | var32 ^ var35) ^ var32 ^ -1513138523
                                             )) {
                                          break label257;
                                       }

                                       var32 = (var30 | var45) ^ -62586653;
                                       break;
                                    case 699178558:
                                       var31 ^= var32 ^ -96036354;
                                       var32 = (var30 | var45) ^ -1736638397;
                                       break;
                                    case 934252963:
                                       double var47 = var16 + var8 + (double)var22 * (var4 + var6);
                                       class_1799 var48 = this.a.field_1724.method_31548().method_5438(var22);
                                       if ((Boolean)this.h.get()) {
                                          var32 = (var30 | var45) ^ -1702785474;
                                       } else {
                                          var32 = (var30 | var45) ^ 1596511120;
                                       }

                                       while (true) {
                                          label210:
                                          while (true) {
                                             switch (var32) {
                                                case -2123945379:
                                                   if ((Boolean)this.f.get()) {
                                                      var32 = (var30 | var45) ^ 1500007578;
                                                      continue;
                                                   }
                                                   break;
                                                case -2036366936:
                                                   var32 = (var30 | var45) ^ 2132660462;
                                                   continue;
                                                case -1967043251:
                                                   var31 ^= var32 ^ 1890470996;
                                                   var32 = (var30 | var45) ^ 2009248235;
                                                   continue;
                                                case -1937649081:
                                                   var32 = (var30 | var45) ^ -475632447;
                                                   continue;
                                                case -1574228170:
                                                   if (!var48.method_7960()) {
                                                      var32 = (var30 | var45) ^ -100261393;
                                                      continue;
                                                   }
                                                   break label210;
                                                case -1474584533:
                                                   var31 ^= var32 ^ 2056290350;
                                                   var32 = (var30 | var45) ^ 1418638464;
                                                   continue;
                                                case -1426829773:
                                                   var1.quad(
                                                      var47,
                                                      var20,
                                                      var4,
                                                      var4,
                                                      new Color(
                                                         -i(
                                                               (var31 | var32 ^ var33) ^ var32 ^ -1054511029,
                                                               (var30 | var32 ^ var33) ^ (var31 | var32 ^ var33) ^ var32 ^ 523986569
                                                            )
                                                            + i(
                                                               (var31 | var32 ^ var33) ^ var32 ^ -1054511030,
                                                               (var30 | var32 ^ var33) ^ (var31 | var32 ^ var33) ^ var32 ^ 1303524319
                                                            ),
                                                         i(
                                                               (var31 | var32 ^ var33) ^ var32 ^ -1054511027,
                                                               (var30 | var32 ^ var33) ^ (var31 | var32 ^ var33) ^ var32 ^ -1063996351
                                                            )
                                                            - i(
                                                               (var31 | var32 ^ var33) ^ var32 ^ -1054511028,
                                                               (var30 | var32 ^ var33) ^ (var31 | var32 ^ var33) ^ var32 ^ -1001432025
                                                            )
                                                            - i(
                                                               (var31 | var32 ^ var33) ^ var32 ^ -1054511025,
                                                               (var30 | var32 ^ var33) ^ (var31 | var32 ^ var33) ^ var32 ^ -362417237
                                                            ),
                                                         -(
                                                            -i(
                                                               (var31 | var32 ^ var33) ^ var32 ^ -1054511026,
                                                               (var30 | var32 ^ var33) ^ (var31 | var32 ^ var33) ^ var32 ^ -1801818183
                                                            )
                                                         ),
                                                         i(
                                                               (var31 | var32 ^ var33) ^ var32 ^ -1054510991,
                                                               (var30 | var32 ^ var33) ^ (var31 | var32 ^ var33) ^ var32 ^ -778441732
                                                            )
                                                            - i(
                                                               (var31 | var32 ^ var33) ^ var32 ^ -1054510992,
                                                               (var30 | var32 ^ var33) ^ (var31 | var32 ^ var33) ^ var32 ^ 403008333
                                                            )
                                                            + i(
                                                               (var31 | var32 ^ var33) ^ var32 ^ -1054510989,
                                                               (var30 | var32 ^ var33) ^ (var31 | var32 ^ var33) ^ var32 ^ -1945419118
                                                            )
                                                      )
                                                   );
                                                   break;
                                                case -61101681:
                                                   var22++;
                                                   var32 = (var30 | var45) ^ 1929229661;
                                                   continue label257;
                                                case 804241202:
                                                   var32 = (var30 | var45) ^ -434136049;
                                                   continue;
                                                case 871760594:
                                                   var1.item(
                                                      var48,
                                                      (int)var47,
                                                      (int)var20,
                                                      (float)var2,
                                                      (boolean)(-(
                                                         i(
                                                               (var31 | var32 ^ var44) ^ var32 ^ 170138797,
                                                               (var30 | var32 ^ var44) ^ (var31 | var32 ^ var44) ^ var32 ^ 610493043
                                                            )
                                                            ^ i(
                                                               (var31 | var32 ^ var44) ^ var32 ^ 170138796,
                                                               (var30 | var32 ^ var44) ^ (var31 | var32 ^ var44) ^ var32 ^ 1712752158
                                                            )
                                                      ))
                                                   );
                                                   break label210;
                                                case 911208988:
                                                   if (var22 == this.a.field_1724.method_31548().method_67532()) {
                                                      var32 = (var30 | var45) ^ 1400250229;
                                                      continue;
                                                   }
                                                   break;
                                                case 975745202:
                                                   var31 ^= var32 ^ 1555868182;
                                                   var32 = (var30 | var45) ^ 699545426;
                                                   continue;
                                                case 1332220131:
                                                   var32 = (var30 | var45) ^ -1152145923;
                                                   continue;
                                                case 1857698592:
                                                   var1.quad(var47, var20, var4, var4, (Color)this.c.get());
                                                   var32 = (var30 | var45) ^ 1596511120;
                                                default:
                                                   continue;
                                             }

                                             var32 = (var30 | var45) ^ -272552337;
                                          }

                                          var32 = (var30 | var45) ^ 2113027830;
                                       }
                                    case 1221394346:
                                       var31 ^= var32 ^ 1504574231;
                                       var32 = (var30 | var45) ^ 528068218;
                                       break;
                                    case 1301585566:
                                       int var23 = i(
                                             (var31 | var32 ^ var46) ^ var32 ^ 1044689272,
                                             (var30 | var32 ^ var46) ^ (var31 | var32 ^ var46) ^ var32 ^ -84307573
                                          )
                                          ^ i(
                                             (var31 | var32 ^ var46) ^ var32 ^ 1044689273,
                                             (var30 | var32 ^ var46) ^ (var31 | var32 ^ var46) ^ var32 ^ 1855499408
                                          )
                                          ^ i(
                                             (var31 | var32 ^ var46) ^ var32 ^ 1044689270,
                                             (var30 | var32 ^ var46) ^ (var31 | var32 ^ var46) ^ var32 ^ 1095283863
                                          );

                                       label254:
                                       while (true) {
                                          var32 = (var30 | var45) ^ -1047615441;

                                          while (true) {
                                             switch (var32) {
                                                case -1682646664:
                                                   var31 ^= var32 ^ -339223535;
                                                   var32 = (var30 | var45) ^ -2126316016;
                                                   break;
                                                case -706617105:
                                                   if (var23
                                                      < -(
                                                         -i(
                                                            (var31 | var32 ^ 1342795511) ^ var32 ^ -868950078,
                                                            (var30 | var32 ^ 1342795511) ^ (var31 | var32 ^ 1342795511) ^ var32 ^ -1668553452
                                                         )
                                                      )) {
                                                      var32 = (var30 | var45) ^ 1314736037;
                                                   } else {
                                                      var32 = (var30 | var45) ^ 835653068;
                                                   }
                                                   break;
                                                case -467234031:
                                                   var31 ^= var32 ^ 2107571821;
                                                   var32 = (var30 | var45) ^ -1507137718;
                                                   break;
                                                case 342308594:
                                                   var31 ^= var32 ^ 2133469734;
                                                   var32 = (var30 | var45) ^ 556594;
                                                   break;
                                                case 1420517581:
                                                   int var24 = (
                                                         i(
                                                               (var31 | var32 ^ var39) ^ var32 ^ 1030577794,
                                                               (var30 | var32 ^ var39) ^ (var31 | var32 ^ var39) ^ var32 ^ -1826539766
                                                            )
                                                            ^ i(
                                                               (var31 | var32 ^ var39) ^ var32 ^ 1030577795,
                                                               (var30 | var32 ^ var39) ^ (var31 | var32 ^ var39) ^ var32 ^ -2141207422
                                                            )
                                                      )
                                                      - i(
                                                         (var31 | var32 ^ var39) ^ var32 ^ 1030577796,
                                                         (var30 | var32 ^ var39) ^ (var31 | var32 ^ var39) ^ var32 ^ -720514162
                                                      )
                                                      + var22
                                                         * -(
                                                            -i(
                                                               (var31 | var32 ^ var39) ^ var32 ^ 1030577797,
                                                               (var30 | var32 ^ var39) ^ (var31 | var32 ^ var39) ^ var32 ^ -2044288211
                                                            )
                                                         )
                                                      + var23;
                                                   double var25 = var16 + var8 + (double)var23 * (var4 + var6);
                                                   double var27 = var20 + (double)var22 * (var4 + var6);
                                                   class_1799 var29 = this.a.field_1724.method_31548().method_5438(var24);
                                                   if ((Boolean)this.h.get()) {
                                                      var32 = (var30 | var45) ^ 198094370;
                                                   } else {
                                                      var32 = (var30 | var45) ^ -935697672;
                                                   }

                                                   while (true) {
                                                      switch (var32) {
                                                         case -1554293240:
                                                            var1.item(
                                                               var29,
                                                               (int)var25,
                                                               (int)var27,
                                                               (float)var2,
                                                               (boolean)(-i(
                                                                     (var31 | var32 ^ var42) ^ var32 ^ -762834905,
                                                                     (var30 | var32 ^ var42) ^ (var31 | var32 ^ var42) ^ var32 ^ -1854737448
                                                                  )
                                                                  + i(
                                                                     (var31 | var32 ^ var42) ^ var32 ^ -762834906,
                                                                     (var30 | var32 ^ var42) ^ (var31 | var32 ^ var42) ^ var32 ^ -1206032125
                                                                  ))
                                                            );
                                                            break;
                                                         case -1132038615:
                                                            if (!var29.method_7960()) {
                                                               var32 = (var30 | var45) ^ -28448879;
                                                               continue;
                                                            }
                                                            break;
                                                         case -995081597:
                                                            var1.quad(var25, var27, var4, var4, (Color)this.c.get());
                                                            var32 = (var30 | var45) ^ -935697672;
                                                            continue;
                                                         case -567856897:
                                                            var32 = (var30 | var45) ^ 291101790;
                                                            continue;
                                                         case 466682437:
                                                            var23++;
                                                            continue label254;
                                                         case 500431909:
                                                            var31 ^= var32 ^ 19826761;
                                                            var32 = (var30 | var45) ^ 1768941812;
                                                            continue;
                                                         case 732199244:
                                                            var32 = (var30 | var45) ^ 1991426261;
                                                            continue;
                                                         case 1962299228:
                                                            var31 ^= var32 ^ 1932862093;
                                                            var32 = (var30 | var45) ^ -835150696;
                                                         default:
                                                            continue;
                                                      }

                                                      var32 = (var30 | var45) ^ -1591750271;
                                                   }
                                                case 1942190487:
                                                   var22++;
                                                   var32 = (var30 | var45) ^ 1229902271;
                                                   continue label257;
                                             }
                                          }
                                       }
                                 }
                              }
                           }

                           var32 = (var30 | var45) ^ -1335360714;
                        }
                     case -635548246:
                        var32 = (var30 | var45) ^ -1193261026;
                        continue;
                     case -429330473:
                        var11 += 3;
                        break;
                     case 178759990:
                        var31 ^= var32 ^ 1350976862;
                        var32 = (var30 | var45) ^ -1590786302;
                        continue;
                     case 812312651:
                        var32 = (var30 | var45) ^ 864121098;
                        continue;
                     case 1449141819:
                        if ((Boolean)this.i.get()) {
                           var32 = (var30 | var45) ^ -444369258;
                           continue;
                        }
                        break;
                     case 1829361347:
                        var11++;
                        var32 = (var30 | var45) ^ 1457324738;
                        continue;
                     case 1869745782:
                        var31 ^= var32 ^ 678421453;
                        var32 = (var30 | var45) ^ -1564448868;
                        continue;
                     case 1959205343:
                        this.setSize(
                           Double.longBitsToDouble(
                              (
                                    -1289750829810862663L << (var32 ^ var34) >>> (var32 ^ var34) ^ (long)var31 & 4294967295L
                                       | (-1289750829810862663L >>> (var32 ^ var34) ^ (long)var31 & 4294967295L) << (var32 ^ var34)
                                 )
                                 - (
                                    -814979679303064717L << (var32 ^ var34) >>> (var32 ^ var34) ^ (long)var31 & 4294967295L
                                       | (-814979679303064717L >>> (var32 ^ var34) ^ (long)var31 & 4294967295L) << (var32 ^ var34)
                                 )
                                 + (
                                    -6540092016770598693L << (var32 ^ var34) >>> (var32 ^ var34) ^ (long)var31 & 4294967295L
                                       | (-6540092016770598693L >>> (var32 ^ var34) ^ (long)var31 & 4294967295L) << (var32 ^ var34)
                                 )
                           ),
                           Double.longBitsToDouble(
                              (
                                    (
                                          3895607112579422555L << (var32 ^ var34) >>> (var32 ^ var34) ^ (long)var31 & 4294967295L
                                             | (3895607112579422555L >>> (var32 ^ var34) ^ (long)var31 & 4294967295L) << (var32 ^ var34)
                                       )
                                       ^ (
                                          -8818297231786752623L << (var32 ^ var34) >>> (var32 ^ var34) ^ (long)var31 & 4294967295L
                                             | (-8818297231786752623L >>> (var32 ^ var34) ^ (long)var31 & 4294967295L) << (var32 ^ var34)
                                       )
                                 )
                                 - (
                                    1372143804883693099L << (var32 ^ var34) >>> (var32 ^ var34) ^ (long)var31 & 4294967295L
                                       | (1372143804883693099L >>> (var32 ^ var34) ^ (long)var31 & 4294967295L) << (var32 ^ var34)
                                 )
                           )
                        );
                        return;
                     case 1999239489:
                        if (var11 == 0) {
                           var32 = (var30 | var45) ^ -548522005;
                        } else {
                           var32 = (var30 | var45) ^ 394635533;
                        }
                     default:
                        continue;
                  }

                  var32 = (var30 | var45) ^ -1164210005;
               }
         }
      }
   }

   private static int i(int var0, int var1) {
      int var4 = -2055147926;
      int var3 = m ^ 684219330;
      int var2 = l[var0 ^ (var3 | var4) ^ 333008610] ^ var1 ^ var0;
      var2 ^= (var3 | var4) ^ -1108982170;
      var2 ^= (var3 | var4) ^ -1108989171;
      var2 ^= (var3 | var4) ^ -1108977443;
      var2 -= (var3 | var4) ^ -1108989890;
      var2 ^= (var3 | var4) ^ -1108954711;
      var2 += (var3 | var4) ^ -1108985229;
      var2 += (var3 | var4) ^ -1108994465;
      return var2 - ((var3 | var4) ^ -1108999872);
   }

   static {
      int var8 = -1615429375;
      int var7 = 0;
      int var6 = m ^ -1704799429;
      var7 = var8 ^ -733478060;

      while (true) {
         switch (var7) {
            case 1274970709:
               var7 = var8 ^ -454206424;
               break;
            case 1916249115:
               int var2 = (var6 | var7 ^ -310303462) ^ var7 ^ -1230115855 ^ k;
               var6 ^= -1973008369;
               byte[] var0 = "+>\u001a!Ú ³M\u0096HÛP\u0016\u0085ßn¨D\u0006\u0017\u0001å\u0010íj\u008dnÓÏÆú\u0081E(|$SÙ\u009af\u0087s»Í+¹M-O,9.ãÄï\u001fp\u0093ÂÍg:}/\u0087\u0010\u00120K\u0084@n(â\u009dö[ª\u00adsê\u00adÞ\u0093Ð\u0086åä\u0080\u00991`À#\u009e\u001d´S\u0007o\tØV\u009c¢t\u0011ZðýE\u000e\b1¿}\u0085ÖÅ\u0010\u0099)1\u0085\u009f%y\u0082\u0005ã°Ü&\b&èÒY\u001bÿôaSù¦\u0017\u0081E\u0088}\u008a\u0099,b\u008crÆÇ\u0001æËR³\u0005\u009a%]µÓ°\u0011¾@ÝïK¢é\u0087ÓqÑ\u009aËk\u0093\u009b\u0096Bü\u0001K\u0016RRwÃx(7ÏËÕ\u0080ì\u0097¾\u008cÖ:¯J\u0099\u008e\u009f\n\u0015\u0013\u0010ÿö!|æ\u0000ç\u000b ,\u001f\u0007Üç1$å\u001e\u0090W\n¨\u0096y\u0096\\.i\u0091è\u009fÇ¸¹gÊ\u009d¬\u008f\u000f\u0093ÍVÔ\f´Ç´\u0007\u008c:\u00142Së¨\bL¶³ò"
                  .getBytes("ISO-8859-1");
               var6 ^= -102347054;
               int var1 = var0.length / 4;
               var7 = var8 ^ -2072273682;

               while (true) {
                  switch (var7) {
                     case -1846687970:
                        var6 ^= var7 ^ -619919562;
                        var7 = var8 ^ 2108883506;
                        break;
                     case -502955213:
                        byte var3 = 0;
                        var6 ^= -1607805132;
                        int var4 = 0;

                        label55:
                        while (true) {
                           var6 ^= -794303293;
                           int var5 = (var0[var3] & ((var6 | var8) ^ -1614874326)) << ((var6 | var8) ^ -1614874163)
                              | (var0[var3 + 1] & ((var6 | var8) ^ -1614874326)) << ((var6 | var8) ^ -1614874171)
                              | (var0[var3 + 2] & ((var6 | var8) ^ -1614874326)) << ((var6 | var8) ^ -1614874147)
                              | var0[var3 + 3] & ((var6 | var8) ^ -1614874326);
                           var7 = var8 ^ -419029766;

                           while (true) {
                              switch (var7) {
                                 case -699651004:
                                    var6 ^= var7 ^ -857047350;
                                    var7 = var8 ^ -590354674;
                                    break;
                                 case -633261455:
                                    var5 ^= var2;
                                    l[var4] = var5;
                                    var7 = var8 ^ 1241165125;
                                    break;
                                 case 937468023:
                                    var6 ^= var7 ^ 425898138;
                                    var7 = var8 ^ -455551410;
                                    break;
                                 case 1132029455:
                                    var3 += 4;
                                    if (++var4 < var1) {
                                       continue label55;
                                    }

                                    var7 = var8 ^ -1470750346;
                                    break;
                                 case 2024840699:
                                    var6 ^= var7 ^ -1297011786;
                                    var7 = var8 ^ 1173861232;
                                    break;
                                 case 2070828879:
                                    b = new HudElementInfo(
                                       HwellAddon.HUD_GROUP,
                                       "inventory-hud",
                                       "Hiển thị inventory.",
                                       s::new
                                    );
                                    return;
                              }
                           }
                        }
                     case 454266328:
                        l = new int[var1];
                        var7 = var8 ^ 240862751;
                        break;
                     case 466427375:
                        var6 ^= var7 ^ 1212036434;
                        var7 = var8 ^ -2069558055;
                  }
               }
            case 2069617961:
               var6 ^= var7 ^ -483984697;
               var7 = var8 ^ -310303462;
         }
      }
   }

   public HwellTextHUDElement() {
      int var3 = -642723716;
      int var1 = k & -642723716 ^ m ^ 176422754;
      int var2 = (var1 | var3) ^ -1158351844;
      super(b);
      this.a = class_310.method_1551();
      this.g = this.settings.getDefaultGroup();
      this.e = this.g
         .add(
            ((Builder)((Builder)new Builder().name("scale"))
                  .description("Kích thước ô item (1.0 = 16px)."))
               .defaultValue(1.0)
               .range(0.5, 3.0)
               .sliderRange(0.5, 3.0)
               .build()
         );
      this.d = this.g
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("show-hotbar"))
                     .description("Hiển thị hotbar."))
                  .defaultValue(true))
               .build()
         );
      this.i = this.g
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("show-main-inventory"))
                     .description("Hiển thị inventory chính."))
                  .defaultValue(true))
               .build()
         );
      this.f = this.g
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("highlight-selected"))
                     .description("Highlight slot đang cầm."))
                  .defaultValue(true))
               .build()
         );
      this.h = this.g
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("show-slot-background"))
                     .description("Hiển thị nền từng ô."))
                  .defaultValue(true))
               .build()
         );
      this.j = this.g
         .add(
            ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("background-color"))
                  .description("Màu nền tổng."))
               .defaultValue(new SettingColor(0, 0, 0, i((var2 | var3) ^ 1405516321, (var1 | var3) ^ (var2 | var3) ^ 1583261826)))
               .build()
         );
      this.c = this.g
         .add(
            ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("slot-color"))
                  .description("Màu nền từng ô."))
               .defaultValue(
                  new SettingColor(
                     i((var2 | var3) ^ 1405516322, (var1 | var3) ^ (var2 | var3) ^ 667928912),
                     i((var2 | var3) ^ 1405516323, (var1 | var3) ^ (var2 | var3) ^ 523397476),
                     i((var2 | var3) ^ 1405516324, (var1 | var3) ^ (var2 | var3) ^ -1058810535),
                     i((var2 | var3) ^ 1405516325, (var1 | var3) ^ (var2 | var3) ^ -541143254)
                  )
               )
               .build()
         );
   }
}
