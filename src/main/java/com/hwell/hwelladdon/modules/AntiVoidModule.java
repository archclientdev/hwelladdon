package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import com.hwell.hwelladdon.HwellAddon;
import java.lang.invoke.MethodHandles;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Send;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_243;
import net.minecraft.class_2828;
import net.minecraft.class_2828.class_5911;

public class AntiVoidModule extends Module {
   public static final int f = StringDecrypt.c(MethodHandles.lookup().lookupClass(), com.hwell.hwelladdon.modules.AntiVoidModule.h ^ 557219638);
   private boolean a;
   private static final int[] g;
   private final Setting<Boolean> b;
   private class_243 c;
   private final SettingGroup d;
   private final Setting<Boolean> e;
   private static final int h = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 470053050);

   public void onDeactivate() {
      int var3 = -837664707;
      int var1 = f & -837664707 ^ h ^ 995395694;
      int var2 = (var1 | var3) ^ -517228569;
      this.a = (boolean)(i((var2 | var3) ^ 397000834, (var1 | var3) ^ (var2 | var3) ^ -795697572)
         - i((var2 | var3) ^ 397000835, (var1 | var3) ^ (var2 | var3) ^ 2025416437)
         + i((var2 | var3) ^ 397000832, (var1 | var3) ^ (var2 | var3) ^ -1290382342));
      this.c = null;
   }

   static {
      int var2 = 1062401124;
      int var1 = 0;
      int var0 = h ^ 796697322;
      var1 = var2 ^ -1683054992;

      while (true) {
         switch (var1) {
            case -1528470400:
               byte var10000 = 0;
               byte var10001 = 0;

               label58:
               while (true) {
                  switch (var0) {
                     case 57127931:
                     default:
                        var0 ^= 1289928797;
                        break label58;
                     case 1006083123:
                        var0 ^= 1241896980;
                        break label58;
                     case 1964124406:
                        var0 ^= -1085718901;
                  }
               }

               g = new int[(var0 | var2) ^ 2144860110];
               var0 ^= -1374882051;
               byte[] var10002 = ",'bë¬ê\u009c+±ÁJ\u009dbz\u008f{\nÑ\u0085:\u009a\u0004¢©¹Ä»G4ë\u0088N\u0090\u0094_d\u007fÔ)ZFI\u0007\u008c\u0092\u0019z#\u001dÖk\u0017ý\u0002\b\u000eè\u007f¦²i`®M\u0086iDMR\u0013¥+\u0013\u0018Ð¶ç)Ì÷vÆkâê\u001a\u008duNËÚ4§Â\u0015èh¡\u001bp\u0096\u0088àôO\u0080`%q'F~<üÀ«}\u0085W\u0099¸x\u0095\u0092×\u008fÝ{\u009e1¬V\u009f\u00ad¡¾\u001e³\u001beT~6\u007f\u008e\u0000»ûµÖ/©>s»ß,\u0093ø2"
                  .getBytes("ISO-8859-1");

               while (true) {
                  switch (var0) {
                     case -2142269530:
                     default:
                        var0 ^= -1248525465;
                        continue;
                     case -661079272:
                        var0 ^= 1372579598;
                        break;
                     case -511081125:
                        var0 ^= 68034046;
                  }

                  var0 ^= 56835814;
                  int var34 = (var10002[var10001] & 255) << 24;
                  var0 ^= -1695163829;
                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= 648946566;
                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= 1132822325;
                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= -343906417;
                  var34 |= var10005 | var10006 | var10007;
                  var0 ^= -448779382;
                  var10005 = (var0 | var2) ^ -273297803 ^ f;
                  var0 ^= 12303656;
                  g[var10000] = var34 ^ var10005;
                  var10000 += 1;
                  int var32 = var10001 + 4;
                  var10001 += 4;
                  var34 = var10002.length;
                  var0 ^= -154643251;
                  if (var32 >= var34) {
                     var0 ^= 951171455;
                     return;
                  }
               }
            case -1526961644:
               var1 = var2 ^ 611542567;
               break;
            case 455184963:
               var0 ^= var1 ^ -299063846;
               var1 = var2 ^ -1682468636;
         }
      }
   }

   @EventHandler
   private void a(Post var1) {
      int var14 = 1351486032;
      int var13 = 1804598621;
      int var12 = -178285076;
      int var11 = 751073103;
      int var10 = -2100230725;
      int var9 = -1847794243;
      int var8 = -178416882;
      int var7 = -71448331;
      int var6 = -1901451609;
      int var3 = f & 1804598621 ^ h ^ 1136749007;
      int var5 = 0;
      int var4 = (var3 | var13) ^ 696064227;
      var5 = (var3 | var13) ^ 2108065276;

      while (true) {
         label252:
         while (true) {
            label231:
            while (true) {
               int var2;
               label226: {
                  int var18;
                  label225:
                  while (true) {
                     switch (var5) {
                        case -2038859101:
                           if (this.mc.field_1724 != null) {
                              var5 = (var3 | var13) ^ -2125578667;
                              continue;
                           }
                           break label252;
                        case -1884644508:
                           var4 ^= var5 ^ 366776429;
                           var5 = (var3 | var13) ^ -510517068;
                           continue;
                        case -1776057591:
                           if (this.mc.field_1687 != null) {
                              var5 = (var3 | var13) ^ 428284796;
                              continue;
                           }
                           break label252;
                        case -1630508879:
                           var18 = i((var4 | var5 ^ var12) ^ var5 ^ 971836496, (var3 | var5 ^ var12) ^ (var4 | var5 ^ var12) ^ var5 ^ -621776236)
                              ^ i((var4 | var5 ^ var12) ^ var5 ^ 971836503, (var3 | var5 ^ var12) ^ (var4 | var5 ^ var12) ^ var5 ^ 1825546281)
                              ^ i((var4 | var5 ^ var12) ^ var5 ^ 971836502, (var3 | var5 ^ var12) ^ (var4 | var5 ^ var12) ^ var5 ^ 1435696890);
                           break label225;
                        case -1351453417:
                           var5 = (var3 | var13) ^ -686061520;
                           continue;
                        case -1149272703:
                           var4 ^= var5 ^ 1744211646;
                           var5 = (var3 | var13) ^ 26011583;
                           continue;
                        case -937922556:
                           if ((Boolean)this.e.get()) {
                              var5 = (var3 | var13) ^ 1953850427;
                           } else {
                              var5 = (var3 | var13) ^ 770625337;
                           }
                           continue;
                        case -862452182:
                           var4 ^= var5 ^ 960957331;
                           var5 = (var3 | var13) ^ 1695520750;
                           continue;
                        case -860434160:
                           if (!this.mc.field_1724.method_24828()) {
                              var5 = (var3 | var13) ^ 1084261086;
                           } else {
                              var5 = (var3 | var13) ^ -1608974999;
                           }
                           continue;
                        case -701419418:
                           var4 ^= var5 ^ -979129142;
                           var5 = (var3 | var13) ^ 929640015;
                           continue;
                        case -497490909:
                           var4 ^= var5 ^ 12328306;
                           var5 = (var3 | var13) ^ 868716379;
                           continue;
                        case -450503686:
                           var18 = (
                                 i((var4 | var5 ^ var6) ^ var5 ^ -1037517007, (var3 | var5 ^ var6) ^ (var4 | var5 ^ var6) ^ var5 ^ -1986037847)
                                    ^ i((var4 | var5 ^ var6) ^ var5 ^ -1037517002, (var3 | var5 ^ var6) ^ (var4 | var5 ^ var6) ^ var5 ^ -161709368)
                              )
                              - i((var4 | var5 ^ var6) ^ var5 ^ -1037517001, (var3 | var5 ^ var6) ^ (var4 | var5 ^ var6) ^ var5 ^ -406236972);
                           break;
                        case -379651866:
                           var18 = i((var4 | var5 ^ var10) ^ var5 ^ 1315150850, (var3 | var5 ^ var10) ^ (var4 | var5 ^ var10) ^ var5 ^ -1095870309)
                              - i((var4 | var5 ^ var10) ^ var5 ^ 1315150851, (var3 | var5 ^ var10) ^ (var4 | var5 ^ var10) ^ var5 ^ 1358384512)
                              - i((var4 | var5 ^ var10) ^ var5 ^ 1315150860, (var3 | var5 ^ var10) ^ (var4 | var5 ^ var10) ^ var5 ^ -1454832872);
                           break label225;
                        case -372450388:
                           var4 ^= var5 ^ 471062037;
                           var5 = (var3 | var13) ^ 310446009;
                           continue;
                        case -95217440:
                           var18 = -i((var4 | var5 ^ var9) ^ var5 ^ -581010391, (var3 | var5 ^ var9) ^ (var4 | var5 ^ var9) ^ var5 ^ 1160103129)
                              - i((var4 | var5 ^ var9) ^ var5 ^ -581010390, (var3 | var5 ^ var9) ^ (var4 | var5 ^ var9) ^ var5 ^ -2092685549);
                           break;
                        case 86494472:
                           return;
                        case 441311211:
                           if (!this.mc.field_1724.method_24828()) {
                              var5 = (var3 | var13) ^ 1420659272;
                              continue;
                           }
                           break label231;
                        case 751073135:
                           if (this.mc.field_1724.method_18798().field_1351
                              < Double.longBitsToDouble(
                                 -(
                                       -4002162323269765540L << (var5 ^ var11) >>> (var5 ^ var11) ^ (long)var4 & 4294967295L
                                          | (-4002162323269765540L >>> (var5 ^ var11) ^ (long)var4 & 4294967295L) << (var5 ^ var11)
                                    )
                                    - (
                                       4002162323269765548L << (var5 ^ var11) >>> (var5 ^ var11) ^ (long)var4 & 4294967295L
                                          | (4002162323269765548L >>> (var5 ^ var11) ^ (long)var4 & 4294967295L) << (var5 ^ var11)
                                    )
                              )) {
                              var5 = (var3 | var13) ^ 927463797;
                              continue;
                           }
                           break label231;
                        case 1539768886:
                           var4 ^= var5 ^ -2024869623;
                           var5 = (var3 | var13) ^ 519709861;
                           continue;
                        case 1551901732:
                           var4 ^= var5 ^ 531902968;
                           var5 = (var3 | var13) ^ -17288617;
                           continue;
                        case 2056372490:
                           var5 = (var3 | var13) ^ 1845263446;
                        default:
                           continue;
                     }

                     var4 ^= 303275773;
                     var2 = var18;
                     break label226;
                  }

                  var4 ^= -1298008098;
                  var2 = var18;
               }

               var5 = (var3 | var13) ^ -1977166493;

               while (true) {
                  label178:
                  while (true) {
                     label170:
                     while (true) {
                        label166:
                        while (true) {
                           label158:
                           while (true) {
                              switch (var5) {
                                 case -1875757656:
                                    this.a = (boolean)((
                                          i((var4 | var5 ^ var7) ^ var5 ^ -1551936674, (var3 | var5 ^ var7) ^ (var4 | var5 ^ var7) ^ var5 ^ -1283072652)
                                             ^ i((var4 | var5 ^ var7) ^ var5 ^ -1551936673, (var3 | var5 ^ var7) ^ (var4 | var5 ^ var7) ^ var5 ^ -348189488)
                                       )
                                       + i((var4 | var5 ^ var7) ^ var5 ^ -1551936676, (var3 | var5 ^ var7) ^ (var4 | var5 ^ var7) ^ var5 ^ -20759367));
                                    this.c = null;
                                    break;
                                 case -1553987620:
                                    var5 = (var3 | var13) ^ -291866530;
                                    continue;
                                 case -1304818674:
                                    if (this.a) {
                                       var5 = (var3 | var13) ^ 814086753;
                                    } else {
                                       var5 = (var3 | var13) ^ 493355727;
                                    }
                                    continue;
                                 case -1270207049:
                                    var4 ^= var5 ^ -2028598211;
                                    var5 = (var3 | var13) ^ 1239806801;
                                    continue;
                                 case -1158729887:
                                    this.mc.field_1724.method_23327(this.c.field_1352, this.c.field_1351, this.c.field_1350);
                                    break label166;
                                 case -1021093229:
                                    switch (var4) {
                                       case -789328031:
                                          var5 = (var3 | var13) ^ 179726285;
                                          continue;
                                       case 415714126:
                                       default:
                                          var5 = (var3 | var13) ^ -202473065;
                                          continue;
                                       case 2074980812:
                                          var5 = (var3 | var13) ^ -1145752179;
                                          continue;
                                    }
                                 case -955924680:
                                    this.c = new class_243(
                                       this.mc.field_1724.method_23317(), this.mc.field_1724.method_23318(), this.mc.field_1724.method_23321()
                                    );
                                    this.a = (boolean)(-(-1));
                                    break label158;
                                 case -944874152:
                                    var5 = (var3 | var13) ^ 1020936295;
                                    continue;
                                 case -883292866:
                                    break label170;
                                 case -424149616:
                                    var4 ^= var5 ^ 493258123;
                                    var5 = (var3 | var13) ^ -1649126592;
                                    continue;
                                 case -244737902:
                                    var4 ^= var5 ^ -635144715;
                                    break label178;
                                 case -204500153:
                                    var5 = (var3 | var13) ^ -1059190702;
                                    continue;
                                 case -178416850:
                                    this.mc
                                       .field_1724
                                       .method_18800(
                                          Double.longBitsToDouble(
                                             (
                                                   (
                                                         2773331808089566366L << (var5 ^ var8) >>> (var5 ^ var8) ^ (long)var4 & 4294967295L
                                                            | (2773331808089566366L >>> (var5 ^ var8) ^ (long)var4 & 4294967295L) << (var5 ^ var8)
                                                      )
                                                      ^ (
                                                         2141493328559307770L << (var5 ^ var8) >>> (var5 ^ var8) ^ (long)var4 & 4294967295L
                                                            | (2141493328559307770L >>> (var5 ^ var8) ^ (long)var4 & 4294967295L) << (var5 ^ var8)
                                                      )
                                                )
                                                + (
                                                   2822924541506149321L << (var5 ^ var8) >>> (var5 ^ var8) ^ (long)var4 & 4294967295L
                                                      | (2822924541506149321L >>> (var5 ^ var8) ^ (long)var4 & 4294967295L) << (var5 ^ var8)
                                                )
                                          ),
                                          Double.longBitsToDouble(
                                             -(
                                                (
                                                      1447159655330162316L << (var5 ^ var8) >>> (var5 ^ var8) ^ (long)var4 & 4294967295L
                                                         | (1447159655330162316L >>> (var5 ^ var8) ^ (long)var4 & 4294967295L) << (var5 ^ var8)
                                                   )
                                                   - (
                                                      1447159655330162316L << (var5 ^ var8) >>> (var5 ^ var8) ^ (long)var4 & 4294967295L
                                                         | (1447159655330162316L >>> (var5 ^ var8) ^ (long)var4 & 4294967295L) << (var5 ^ var8)
                                                   )
                                             )
                                          ),
                                          Double.longBitsToDouble(
                                             (
                                                   2591817141822346145L << (var5 ^ var8) >>> (var5 ^ var8) ^ (long)var4 & 4294967295L
                                                      | (2591817141822346145L >>> (var5 ^ var8) ^ (long)var4 & 4294967295L) << (var5 ^ var8)
                                                )
                                                - (
                                                   5017208900756537037L << (var5 ^ var8) >>> (var5 ^ var8) ^ (long)var4 & 4294967295L
                                                      | (5017208900756537037L >>> (var5 ^ var8) ^ (long)var4 & 4294967295L) << (var5 ^ var8)
                                                )
                                                + (
                                                   487105978417045489L << (var5 ^ var8) >>> (var5 ^ var8) ^ (long)var4 & 4294967295L
                                                      | (487105978417045489L >>> (var5 ^ var8) ^ (long)var4 & 4294967295L) << (var5 ^ var8)
                                                )
                                          )
                                       );
                                    if ((Boolean)this.b.get()) {
                                       var5 = (var3 | var13) ^ 135293976;
                                       continue;
                                    }
                                    break;
                                 case 137461448:
                                    var4 ^= var5 ^ -2145361620;
                                    break label178;
                                 case 147118934:
                                    if (var2 != 0) {
                                       var5 = (var3 | var13) ^ -1496213638;
                                       continue;
                                    }
                                    break label158;
                                 case 193484085:
                                    var5 = (var3 | var13) ^ 1093718078;
                                    continue;
                                 case 225756114:
                                    return;
                                 case 356878081:
                                    if (this.c != null) {
                                       var5 = (var3 | var13) ^ -262690198;
                                       continue;
                                    }
                                    break label166;
                                 case 482134904:
                                    if (!this.a) {
                                       var5 = (var3 | var13) ^ 1014080007;
                                       continue;
                                    }
                                    break label158;
                                 case 989984525:
                                    this.mc
                                       .field_1724
                                       .field_3944
                                       .method_52787(
                                          new class_5911(
                                             (boolean)(i(
                                                   (var4 | var5 ^ var14) ^ var5 ^ 139235809, (var3 | var5 ^ var14) ^ (var4 | var5 ^ var14) ^ var5 ^ -75819983
                                                )
                                                + i((var4 | var5 ^ var14) ^ var5 ^ 139235808, (var3 | var5 ^ var14) ^ (var4 | var5 ^ var14) ^ var5 ^ 2142418723)
                                                - i((var4 | var5 ^ var14) ^ var5 ^ 139235839, (var3 | var5 ^ var14) ^ (var4 | var5 ^ var14) ^ var5 ^ -858633152)),
                                             (boolean)((
                                                   i((var4 | var5 ^ var14) ^ var5 ^ 139235838, (var3 | var5 ^ var14) ^ (var4 | var5 ^ var14) ^ var5 ^ 233023414)
                                                      ^ i(
                                                         (var4 | var5 ^ var14) ^ var5 ^ 139235837,
                                                         (var3 | var5 ^ var14) ^ (var4 | var5 ^ var14) ^ var5 ^ 776425627
                                                      )
                                                )
                                                - i(
                                                   (var4 | var5 ^ var14) ^ var5 ^ 139235836, (var3 | var5 ^ var14) ^ (var4 | var5 ^ var14) ^ var5 ^ -1524114681
                                                ))
                                          )
                                       );
                                    break;
                                 case 1080740562:
                                    var4 ^= var5 ^ -907190015;
                                    break label170;
                                 case 1276685484:
                                    var4 ^= var5 ^ -318047868;
                                    var5 = (var3 | var13) ^ -156550003;
                                    continue;
                                 case 1329144167:
                                    var4 ^= var5 ^ 1022969496;
                                    var5 = (var3 | var13) ^ 243428465;
                                    continue;
                                 case 1561225253:
                                    var5 = (var3 | var13) ^ -412928985;
                                    continue;
                                 case 1718332447:
                                    if (var2 == 0) {
                                       var5 = (var3 | var13) ^ -1825359011;
                                       continue;
                                    }
                                    break;
                                 case 1760347138:
                                    var5 = (var3 | var13) ^ 1810746103;
                                    continue;
                                 case 1912154684:
                                    var4 ^= var5 ^ -1221808261;
                                    var5 = (var3 | var13) ^ -216325111;
                                 default:
                                    continue;
                              }

                              var5 = (var3 | var13) ^ -1211673613;
                           }

                           var5 = (var3 | var13) ^ 1335218920;
                        }

                        var5 = (var3 | var13) ^ -1259938248;
                     }

                     var5 = (var3 | var13) ^ 956081612;
                  }

                  var5 = (var3 | var13) ^ 1488976003;
               }
            }

            var5 = (var3 | var13) ^ 303244531;
         }

         var5 = (var3 | var13) ^ -1486890117;
      }
   }

   public AntiVoidModule() {
      int var1 = f & -1090989641 ^ h ^ -1199554940;
      super(
         HwellAddon.HWELLADDON_CUSTOM,
         "hwell-anti-void",
         "Đóng băng vị trí khi rơi, chống rơi vào void, bypass Grim."
      );
      this.d = this.settings.getDefaultGroup();
      this.b = this.d
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("grim-bypass"))
                     .description("Gửi gói tin ground giả để đánh lừa GrimAC."))
                  .defaultValue(true))
               .build()
         );
      this.e = this.d
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("only-when-falling"))
                     .description(
                        "Chỉ kích hoạt khi đang rơi xuống (vận tốc Y < 0)."
                     ))
                  .defaultValue(true))
               .build()
         );
   }

   public String getInfoString() {
      int var4 = 586482757;
      int var1 = f & 586482757 ^ h ^ -599286944;
      int var3 = 0;
      int var2 = (var1 | var4) ^ 1186110423;
      var3 = (var1 | var4) ^ -276157558;

      String var10000;
      label24:
      while (true) {
         switch (var3) {
            case -1923488081:
               var2 ^= var3 ^ -776216752;
               var3 = (var1 | var4) ^ 1603720610;
               break;
            case -931162521:
               if (this.a) {
                  var3 = (var1 | var4) ^ -974898397;
               } else {
                  var3 = (var1 | var4) ^ -1431545022;
               }
               break;
            case -502167858:
               var2 ^= var3 ^ -1091322063;
               var3 = (var1 | var4) ^ 475422428;
               break;
            case 1000596273:
               var10000 = "FROZEN";
               break label24;
            case 2019780687:
               var10000 = null;
               break label24;
         }
      }

      var2 ^= 1280767602;
      return var10000;
   }

   @EventHandler
   private void f(Send var1) {
      int var5 = -341141075;
      int var2 = f & -341141075 ^ h ^ -901491904;
      int var4 = 0;
      int var3 = (var2 | var5) ^ -370160788;
      var4 = (var2 | var5) ^ 33018852;

      while (true) {
         label45:
         while (true) {
            switch (var4) {
               case -1368509734:
                  var3 ^= var4 ^ -1301408319;
                  var4 = (var2 | var5) ^ 456659502;
                  continue;
               case -1067396730:
                  var4 = (var2 | var5) ^ -1426111498;
                  continue;
               case -678127388:
                  switch (var3) {
                     case -2078646135:
                        var4 = (var2 | var5) ^ -762099579;
                        continue;
                     case 303380097:
                        var4 = (var2 | var5) ^ 636469935;
                        continue;
                     case 1969576165:
                     default:
                        var4 = (var2 | var5) ^ -952906632;
                        continue;
                  }
               case -569032894:
                  var3 ^= var4 ^ 1538831040;
                  break;
               case -524095549:
                  return;
               case -154844151:
                  var1.cancel();
                  break label45;
               case -99799543:
                  if (!this.a) {
                     var4 = (var2 | var5) ^ 1209388643;
                  } else {
                     var4 = (var2 | var5) ^ -1504867523;
                  }
                  continue;
               case 597399725:
                  if (var1.packet instanceof class_2828) {
                     var4 = (var2 | var5) ^ -1765497642;
                     continue;
                  }
                  break label45;
               case 694793576:
                  var3 ^= var4 ^ -762947442;
               case -1276169330:
                  var4 = (var2 | var5) ^ 745432329;
                  continue;
               case 1019818389:
                  var3 ^= var4 ^ 993512611;
                  break;
               case 1359330843:
                  return;
               case 1572304592:
                  var3 ^= var4 ^ 1339537993;
                  var4 = (var2 | var5) ^ -664705728;
                  continue;
               case 1832802619:
                  var4 = (var2 | var5) ^ 222280164;
               default:
                  continue;
            }

            var4 = (var2 | var5) ^ 999959659;
         }

         var4 = (var2 | var5) ^ 1435815735;
      }
   }

   public void onActivate() {
      int var1 = f & 15752566 ^ h ^ -1916282743;
      HwellAddon.sendJoinMessage(this.mc.field_1724);
      this.a = (boolean)(-(-0));
      this.c = null;
   }

   private static int i(int var0, int var1) {
      int var4 = 1188032539;
      int var3 = h ^ 34483601;
      int var2 = g[var0 ^ (var3 | var4) ^ 118317732] ^ var1 ^ var0;
      var2 -= (var3 | var4) ^ -538988994;
      var2 -= (var3 | var4) ^ -538978500;
      var2 ^= (var3 | var4) ^ -539005317;
      var2 += (var3 | var4) ^ -539019334;
      var2 -= (var3 | var4) ^ -539015746;
      return var2 ^ (var3 | var4) ^ -539024958;
   }
}
