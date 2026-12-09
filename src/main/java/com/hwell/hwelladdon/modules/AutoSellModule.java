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

public class AutoSellModule extends Module {
   private final SettingGroup a;
   private static final int[] z;
   private int b;
   private final Setting<Integer> c;
   private int d;
   private final Setting<Integer> e;
   private final Setting<String> f;
   private final Setting<d> g;
   private final Setting<Boolean> h;
   private boolean i;
   private h j;
   private int k;
   private final Setting<List<class_1792>> l;
   public static final int y = StringDecrypt.c(MethodHandles.lookup().lookupClass(), com.hwell.hwelladdon.modules.AutoSellModule.A ^ -188093592);
   private final Setting<Boolean> m;
   private final Setting<Integer> n;
   private final Setting<Integer> o;
   private final Setting<p> p;
   private final Setting<Integer> q;
   private int r;
   private final Setting<Boolean> s;
   private final Setting<Integer> t;
   private boolean u;
   private final SettingGroup v;
   private final Setting<Boolean> w;
   private final Setting<Integer> x;
   private static final int A = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), -1760164201);

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private int a(class_1703 var1) {
      int var9 = -1796255668;
      int var8 = 546972636;
      int var5 = y & -1796255668 ^ A ^ 1864015096;
      int var7 = 0;
      int var6 = (var5 | var9) ^ -505569046;
      int var2 = var1.field_7761.size()
         - (
            u((var6 | var9) ^ 1726589615, (var5 | var9) ^ (var6 | var9) ^ 762691317)
                  - u((var6 | var9) ^ 1726589614, (var5 | var9) ^ (var6 | var9) ^ 1698578375)
               ^ u((var6 | var9) ^ 1726589613, (var5 | var9) ^ (var6 | var9) ^ 2052686496)
         );
      int var3 = var2;

      label61:
      while (true) {
         var7 = (var5 | var9) ^ -2109549604;

         while (true) {
            switch (var7) {
               case -1267371120:
                  return u((var6 | var7 ^ var8) ^ var7 ^ -1684210882, (var5 | var7 ^ var8) ^ (var6 | var7 ^ var8) ^ var7 ^ -1134932371)
                     - u((var6 | var7 ^ var8) ^ var7 ^ -1684210887, (var5 | var7 ^ var8) ^ (var6 | var7 ^ var8) ^ var7 ^ -1955088779)
                     + u((var6 | var7 ^ var8) ^ var7 ^ -1684210888, (var5 | var7 ^ var8) ^ (var6 | var7 ^ var8) ^ var7 ^ 1484015637);
               case -737361255:
                  var6 ^= var7 ^ -225565620;
                  var7 = (var5 | var9) ^ 1308747468;
                  break;
               case -605122512:
                  class_1799 var4 = var1.method_7611(var3).method_7677();
                  if (!var4.method_7960()) {
                     var7 = (var5 | var9) ^ -742446143;
                  } else {
                     var7 = (var5 | var9) ^ 956918420;
                  }

                  while (true) {
                     switch (var7) {
                        case -1394205592:
                           var6 ^= var7 ^ -751652972;
                           var7 = (var5 | var9) ^ 1603055870;
                           break;
                        case -899430910:
                           var3++;
                           continue label61;
                        case -24960682:
                           var6 ^= var7 ^ -646901365;
                           var7 = (var5 | var9) ^ -2146013420;
                           break;
                        case 368646632:
                           return var3;
                        case 1179671869:
                           var7 = (var5 | var9) ^ -29312413;
                           break;
                        case 1806683295:
                           if (this.k(var4.method_7909())) {
                              var7 = (var5 | var9) ^ 1802262442;
                           } else {
                              var7 = (var5 | var9) ^ 956918420;
                           }
                     }
                  }
               case 135546977:
                  var6 ^= var7 ^ 149389070;
                  var7 = (var5 | var9) ^ 563742060;
                  break;
               case 384641307:
                  if (var3 < var1.field_7761.size()) {
                     var7 = (var5 | var9) ^ 1105441893;
                  } else {
                     var7 = (var5 | var9) ^ -1644478819;
                  }
                  break;
               case 397255968:
                  var6 ^= var7 ^ 1325133833;
                  var7 = (var5 | var9) ^ -2096996377;
            }
         }
      }
   }

   private static int u(int var0, int var1) {
      int var4 = 1106357016;
      int var3 = A ^ 368483910;
      int var2 = z[var0 ^ (var3 | var4) ^ 2045744107] ^ var1 ^ var0;
      var2 += (var3 | var4) ^ -336000217;
      var2 -= (var3 | var4) ^ -335961943;
      var2 += (var3 | var4) ^ -335993126;
      var2 += (var3 | var4) ^ -335950075;
      var2 ^= (var3 | var4) ^ -335955798;
      var2 -= (var3 | var4) ^ -335945849;
      return var2 - ((var3 | var4) ^ -335997574);
   }

   static {
      int var2 = 1289830979;
      int var1 = 0;
      int var0 = A ^ 168394912;
      var1 = var2 ^ -1510506331;

      while (true) {
         switch (var1) {
            case -1778213284:
               byte var10000 = 0;
               byte var10001 = 0;
               var0 ^= -1341973469;
               z = new int[(var0 | var2) ^ 2146262680];
               var0 ^= 187244584;
               byte[] var10002 = "\u008b\u0083\u0081\u0015\u0002\u009bëÚ±©¥x\u0012\u008e(\u0093\u0091\u0099\t\u0016½\u009bo¹h\u008bá[\u0086rÈ\u0013\u0085\u0001gvÒ\u0094ç¯~¦ÑÅ\u009e³\\Kø\u009a\u0094:%*® 3ÊúÍe\u0091ö=ÈO\u0090m\u0090 \u009f\u008c\u008bkÌP@.¯\u0093\rßxÛÞ2¤P\u0084_\u0086\r\u0091\u001b\"2Ð®!ËGêæ<¡L²®\u0087#úÞ\u0015º9uî\u0096)%ö\u001de¸îxË:ÿ\u008b,Úfp¢ê\u0086¥n\u0093}o\u000f\u008bT0\u001fvVüä\u001a\u009bMÇ\\áz\r%\u0082ú\u0000)ÃYÁ®ª\u0098o\u0019LvÇÈv>§\u0093\u008aA\u0015\u00948:¥GÁ\u0019ZCÎjs\u009a\"Üutï\u001c-¹9È\u009f¯\u00adq\u000fÔÛ(\u001a§ÏAPÍ\u008aäöcýrÕ\u0080*\u001e4\u0006)ýú¿\"K5\u008b\u0080áuN\f×\u007f\u008c\u0085\u0000k\u0013\u0095\u001dÌî\u0080t\u0099Ù\u009fL2Ì\n\u009d¾]Ò*+ÉL«É8`\u001c)%ø\f\u009dqr\f\u001dì¢½ªß\u00ad]à\u009aÒT\u000bóô P\u009e÷\u009e1æT\u0095¥fí\u0094\u0019L_\u0097\u0096\u001cé\u0080f\b°\u0017WýU6Â\u0000[n3À×kÙl\u001b\u0004_)\u000b\u0081Oh8R y\u009aYo\u0002éjÞA\u0091\u0018[®\u0094\u000f\u0007}\u0085aüi\u009fÓc\u0084Û\\K\u0012Å Ï¾àM0%ùÚ\u0095¹P/Üº\u009dg\u0098þ\u008dÂ \\õ\u009d¸êá\u001d×à¥}ú@=\u0016\u0088üþ\u0092û,!\u008c¼e\\Qñ\u000b°ãÙét9~só\u0082Y\r\u0081\u0093\u0000;ªÑïVWénrX\u001c\u000eÁasP+\u009e\u0019â\tÃÉ\u0007Q¶?M#\u0089´\u001e\u001fòa\u00ad½46RÚ3\u000e\u0006:wzÂS£»\u0019\u000br\u0002|\u0087X\tåø\u0012Æ\u008e´\u0093B6$ØÑY\u0081KrÞ\u0013³õr<¤¶\u001f§\u0002\u009c\u008c×ÿ®J\u0080vºH\u008b=ù\u0093aþ\u009aÖÚ$çf\u0013Êù\u0006¯ïeª{BÐ|\u0013k®ã³óÂ\u001bý9\u001bøvãÛÝ\u0015\u001f5Æz\u0013\u0013\u000bÇ\u0007¨¢ >\u000fÙÐGÒ\u008e®x\u001a\u0006G?yG·\u0094r\u007f¸çÌ/Æ¨\u001cN¨·\u001abpãà\u0010¦1ýÐ\u0018Óù\u0099C0¡Jz2î2\u008a/³d\u0091\u0089_èI\u009fzö\u008aßD¶CÕ\u0084Ñ÷ê¼Ð:Vf\u0083\u0016>\u009a+\u001e\u009fÕ\u009f´E\u0005#|jH4\u0012á\u0014Ä\u0091\u0095ãupÁÉõÖ\u0012_ËH\u0004<ñ\u001d\f]T\u0006ý3?Ì\u0090uÆ,.PiªP÷\u008dT\u0002\u0006\u0089ØÌtóèB3\u0084+4@\u0006À\"\u0005¿TJpr\u000b Ì±\u001b\u0086\u0000j\u000fýLÓTÇ¤´\u000f\u0006òXùèÐð\u001c ª8%\\h.5@-À!Äð\u008d¯îÏêí®\u0004à\u008d\u0091CïÐA,I°\u0088(\u0019Q¬º¿\u0097<\t]Lè)þ;¹-RxÏî2\u0007%\nÎÁ/Þ£c&o{\u0012h\u0096v\u0014Ñú©r5©À\u0005.UW\u0086Ó{¥©ÈÝ³Ñ\u001d\u0005©\u0019ª\u009f=¸¦¿-\rÍæ\u0011p³{ó\u009bv\u0011¿Çë6üÕ^\u0084£¡\u0089%´\u0014"
                  .getBytes("ISO-8859-1");

               int var32;
               int var41;
               do {
                  var0 ^= 1554081024;
                  var0 ^= 1302901551;
                  var41 = (var10002[var10001] & 255) << 24;
                  var0 ^= 607509317;
                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= -1864276157;
                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= -463829456;
                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= 719754470;
                  var41 |= var10005 | var10006 | var10007;
                  var0 ^= -651049766;
                  var10005 = (var0 | var2) ^ 1167374454 ^ y;
                  var0 ^= -1596765681;
                  z[var10000] = var41 ^ var10005;
                  var10000 += 1;
                  var32 = var10001 + 4;
                  var10001 += 4;
                  var41 = var10002.length;
                  var0 ^= 310638122;
               } while (var32 < var41);

               var0 ^= -716686109;
               return;
            case -384384282:
               var1 = var2 ^ 2046807465;
               break;
            case 891195370:
               var0 ^= var1 ^ 168293652;
               var1 = var2 ^ -622601185;
         }
      }
   }

   public void onDeactivate() {
      int var4 = -1362723170;
      int var1 = y & -1362723170 ^ A ^ 738945954;
      int var3 = 0;
      int var2 = (var1 | var4) ^ 1012935877;
      var3 = (var1 | var4) ^ -814564483;

      while (true) {
         switch (var3) {
            case -1974269582:
               return;
            case -1671634997:
               var2 ^= var3 ^ -942744422;
               var3 = (var1 | var4) ^ 1954936460;
               continue;
            case 531386471:
               var3 = (var1 | var4) ^ -1820662562;
               continue;
            case 832849027:
               this.j = com.hwell.hwelladdon.modules.AutoSellState.SENDING_CMD;
               if (this.mc.field_1724 != null) {
                  var3 = (var1 | var4) ^ -1375764022;
                  continue;
               }
               break;
            case 1395228212:
               var3 = (var1 | var4) ^ -2004528351;
               continue;
            case 1839995680:
               this.mc.field_1724.method_7346();
               break;
            case 1985195231:
               if (this.mc.field_1724.field_7512 != this.mc.field_1724.field_7498) {
                  var3 = (var1 | var4) ^ -512053351;
                  continue;
               }
               break;
            default:
               continue;
         }

         var3 = (var1 | var4) ^ 1653219381;
      }
   }

   private boolean j() {
      int var7 = -573445843;
      int var6 = 395208682;
      int var5 = -100476193;
      int var4 = -1407576428;
      int var1 = y & -1407576428 ^ A ^ 64970337;
      int var3 = 0;
      int var2 = (var1 | var4) ^ 2060310447;
      var3 = (var1 | var4) ^ -1394167552;

      while (true) {
         int var10000;
         label61:
         while (true) {
            label59:
            while (true) {
               switch (var3) {
                  case -2100263280:
                     var2 ^= var3 ^ 901588440;
                     break label59;
                  case -1712307831:
                     var2 ^= var3 ^ 1009188637;
                  case -1022369859:
                     var3 = (var1 | var4) ^ -161641946;
                     continue;
                  case -1615554081:
                     if (!this.mc.field_1724.method_6047().method_31574(class_1802.field_8288)) {
                        var3 = (var1 | var4) ^ -1374849154;
                        continue;
                     }
                     break;
                  case -1329241252:
                     var2 ^= var3 ^ 369097381;
                     var3 = (var1 | var4) ^ -1417512194;
                     continue;
                  case -1147899522:
                     return (boolean)((
                           u((var2 | var3 ^ var6) ^ var3 ^ -2053326243, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ -1583511893)
                              ^ u((var2 | var3 ^ var6) ^ var3 ^ -2053326242, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ -142818963)
                        )
                        - u((var2 | var3 ^ var6) ^ var3 ^ -2053326241, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ -635240098));
                  case -961670553:
                     var2 ^= var3 ^ -248833485;
                     break label59;
                  case 197606547:
                     switch (var2) {
                        case -2024316646:
                        default:
                           var3 = (var1 | var4) ^ 2135568421;
                           continue;
                        case -1696065158:
                           var3 = (var1 | var4) ^ 1684731708;
                           continue;
                        case 592719500:
                           var3 = (var1 | var4) ^ 993305810;
                           continue;
                     }
                  case 837931597:
                     var3 = (var1 | var4) ^ -1617167039;
                     continue;
                  case 1367082933:
                     if (this.mc.field_1724 == null) {
                        var3 = (var1 | var4) ^ -1872549345;
                     } else {
                        var3 = (var1 | var4) ^ 1049979144;
                     }
                     continue;
                  case 1402454475:
                     var2 ^= var3 ^ -156411854;
                     var3 = (var1 | var4) ^ -1940829940;
                     continue;
                  case 1444465739:
                     var10000 = -(
                        u((var2 | var3 ^ var5) ^ var3 ^ 2031415093, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -1860142090)
                           ^ u((var2 | var3 ^ var5) ^ var3 ^ 2031415092, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -2107056178)
                     );
                     break label61;
                  case 1629634281:
                     var3 = (var1 | var4) ^ 1647193962;
                     continue;
                  case 1644252148:
                     if (!this.mc.field_1724.method_6079().method_31574(class_1802.field_8288)) {
                        var3 = (var1 | var4) ^ -1665628068;
                        continue;
                     }
                     break;
                  case 1845075114:
                     var2 ^= var3 ^ 1788893903;
                     var3 = (var1 | var4) ^ 1175373771;
                     continue;
                  case 1909194681:
                     var10000 = -(
                        u((var2 | var3 ^ var7) ^ var3 ^ 1590156485, (var1 | var3 ^ var7) ^ (var2 | var3 ^ var7) ^ var3 ^ -1153334454)
                           + u((var2 | var3 ^ var7) ^ var3 ^ 1590156484, (var1 | var3 ^ var7) ^ (var2 | var3 ^ var7) ^ var3 ^ -1838434279)
                     );
                     break label61;
                  default:
                     continue;
               }

               var3 = (var1 | var4) ^ 1298126313;
            }

            var3 = (var1 | var4) ^ -865377032;
         }

         var2 ^= -1642866357;
         return (boolean)var10000;
      }
   }

   private boolean k(class_1792 var1) {
      int var8 = -69776671;
      int var7 = -1999364728;
      int var6 = -644897653;
      int var3 = y & -1999364728 ^ A ^ -1957658352;
      int var5 = 0;
      int var4 = (var3 | var7) ^ 1858141700;
      List var2 = (List)this.l.get();
      if (this.p.get() == com.hwell.hwelladdon.modules.DropFilter.Whitelist) {
         var5 = (var3 | var7) ^ -728328296;
      } else {
         var5 = (var3 | var7) ^ 996071898;
      }

      while (true) {
         int var10000;
         switch (var5) {
            case -2111381987:
               if (!var2.contains(var1)) {
                  var5 = (var3 | var7) ^ 2053258701;
               } else {
                  var5 = (var3 | var7) ^ 1228076768;
               }
               continue;
            case -2017639919:
               var4 ^= var5 ^ -1919220934;
               var5 = (var3 | var7) ^ -1400584481;
               continue;
            case -1259501252:
               var4 ^= var5 ^ -1093941225;
               var5 = (var3 | var7) ^ -1898174283;
               continue;
            case -964581882:
               var4 ^= var5 ^ -120892258;
               var5 = (var3 | var7) ^ 2147066305;
               continue;
            case 692709444:
               var4 ^= var5 ^ 691928941;
               var5 = (var3 | var7) ^ -689674351;
               continue;
            case 725293133:
               return var2.contains(var1);
            case 1364965635:
               var10000 = -(
                  u((var4 | var5 ^ var6) ^ var5 ^ 1824193069, (var3 | var5 ^ var6) ^ (var4 | var5 ^ var6) ^ var5 ^ -620944916)
                     ^ u((var4 | var5 ^ var6) ^ var5 ^ 1824193068, (var3 | var5 ^ var6) ^ (var4 | var5 ^ var6) ^ var5 ^ 1398499721)
               );
               break;
            case 1929598825:
               var10000 = (
                     u((var4 | var5 ^ var8) ^ var5 ^ 1323439173, (var3 | var5 ^ var8) ^ (var4 | var5 ^ var8) ^ var5 ^ 2041003052)
                        ^ u((var4 | var5 ^ var8) ^ var5 ^ 1323439172, (var3 | var5 ^ var8) ^ (var4 | var5 ^ var8) ^ var5 ^ -662683597)
                  )
                  + u((var4 | var5 ^ var8) ^ var5 ^ 1323439179, (var3 | var5 ^ var8) ^ (var4 | var5 ^ var8) ^ var5 ^ -762000026);
               break;
            default:
               continue;
         }

         var4 ^= -27064368;
         return (boolean)var10000;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private int m(class_1703 var1) {
      int var11 = -866287301;
      int var10 = 612549442;
      int var7 = y & -866287301 ^ A ^ 876655757;
      int var9 = 0;
      int var8 = (var7 | var11) ^ -914755331;
      int var2 = var1.field_7761.size()
         - (
            u((var8 | var11) ^ 1567212535, (var7 | var11) ^ (var8 | var11) ^ 882094660)
               - u((var8 | var11) ^ 1567212532, (var7 | var11) ^ (var8 | var11) ^ -1856195367)
               + u((var8 | var11) ^ 1567212533, (var7 | var11) ^ (var8 | var11) ^ -1798315639)
         );
      int var3 = (Integer)this.n.get();
      int var4 = u((var8 | var11) ^ 1567212530, (var7 | var11) ^ (var8 | var11) ^ -1893931537)
            + u((var8 | var11) ^ 1567212531, (var7 | var11) ^ (var8 | var11) ^ 1639298517)
         ^ u((var8 | var11) ^ 1567212528, (var7 | var11) ^ (var8 | var11) ^ 80683584);
      int var5 = var2;

      label84:
      while (true) {
         var9 = (var7 | var11) ^ -781590685;

         while (true) {
            switch (var9) {
               case -1605236596:
                  return var4;
               case -1540296361:
                  break;
               case -1378292479:
                  class_1799 var6 = var1.method_7611(var5).method_7677();
                  if (!var6.method_7960()) {
                     var9 = (var7 | var11) ^ 614211680;
                  } else {
                     var9 = (var7 | var11) ^ -1732704285;
                  }

                  while (true) {
                     switch (var9) {
                        case -1469608868:
                           var9 = (var7 | var11) ^ -1732704285;
                           break;
                        case -421539736:
                           var5++;
                           continue label84;
                        case -388021639:
                           this.mc
                              .field_1761
                              .method_2906(
                                 var1.field_7763,
                                 var5,
                                 -u((var8 | var9 ^ var10) ^ var9 ^ -1800088308, (var7 | var9 ^ var10) ^ (var8 | var9 ^ var10) ^ var9 ^ 2130661228)
                                    + u((var8 | var9 ^ var10) ^ var9 ^ -1800088205, (var7 | var9 ^ var10) ^ (var8 | var9 ^ var10) ^ var9 ^ 1804999204),
                                 class_1713.field_7794,
                                 this.mc.field_1724
                              );
                           this.k = this.k + var6.method_7947();
                           var4++;
                           var9 = (var7 | var11) ^ -1732704285;
                           break;
                        case -356257893:
                           var8 ^= var9 ^ -718664524;
                           var9 = (var7 | var11) ^ -821497694;
                           break;
                        case 22495065:
                           if (!this.k(var6.method_7909())) {
                              var9 = (var7 | var11) ^ -1299539756;
                           } else {
                              var9 = (var7 | var11) ^ -1789257411;
                           }
                           break;
                        case 1457965080:
                           var8 ^= var9 ^ 2147261629;
                           var9 = (var7 | var11) ^ 679485331;
                           break;
                        case 1527109318:
                           var8 ^= var9 ^ 1693201897;
                           var9 = (var7 | var11) ^ 645959042;
                           break;
                        case 2094356271:
                           var8 ^= var9 ^ 1128051712;
                           var9 = (var7 | var11) ^ 1714963367;
                     }
                  }
               case -1205155708:
                  var8 ^= var9 ^ 1569146411;
                  var9 = (var7 | var11) ^ 1846396791;
                  continue;
               case -872835219:
                  var9 = (var7 | var11) ^ 365892775;
                  continue;
               case -844280670:
                  if (var5 < var1.field_7761.size()) {
                     var9 = (var7 | var11) ^ 94787734;
                     continue;
                  }
                  break;
               case -611263652:
                  if (var4 < var3) {
                     var9 = (var7 | var11) ^ -303624001;
                     continue;
                  }
                  break;
               case 84517282:
                  var8 ^= var9 ^ 473769076;
                  var9 = (var7 | var11) ^ 1669800698;
                  continue;
               case 523636888:
                  var8 ^= var9 ^ -9430312;
                  var9 = (var7 | var11) ^ 66224985;
                  continue;
               case 599318340:
                  var8 ^= var9 ^ -204471177;
                  var9 = (var7 | var11) ^ -155978942;
                  continue;
               case 846670065:
                  var8 ^= var9 ^ -501222462;
                  var9 = (var7 | var11) ^ 1785675436;
                  continue;
               case 955006137:
                  if (this.r(var1) == -(--1)) {
                     var9 = (var7 | var11) ^ -64428278;
                  } else {
                     var9 = (var7 | var11) ^ -883528103;
                  }
               default:
                  continue;
            }

            var9 = (var7 | var11) ^ 1987381119;
         }
      }
   }

   public void onActivate() {
      int var3 = 1200479967;
      int var1 = y & 1200479967 ^ A ^ 557866245;
      int var2 = (var1 | var3) ^ -15877484;
      HwellAddon.sendJoinMessage(this.mc.field_1724);
      this.j = com.hwell.hwelladdon.modules.AutoSellState.SENDING_CMD;
      this.d = u((var2 | var3) ^ -175529105, (var1 | var3) ^ (var2 | var3) ^ 386855438)
            + u((var2 | var3) ^ -175529108, (var1 | var3) ^ (var2 | var3) ^ -2006314988)
         ^ u((var2 | var3) ^ -175529107, (var1 | var3) ^ (var2 | var3) ^ 715344140);
      this.r = (
            u((var2 | var3) ^ -175529110, (var1 | var3) ^ (var2 | var3) ^ 1872045322)
               ^ u((var2 | var3) ^ -175529109, (var1 | var3) ^ (var2 | var3) ^ -251701839)
         )
         - u((var2 | var3) ^ -175529112, (var1 | var3) ^ (var2 | var3) ^ -429829824);
      this.b = u((var2 | var3) ^ -175529111, (var1 | var3) ^ (var2 | var3) ^ -1282738760)
         + u((var2 | var3) ^ -175529114, (var1 | var3) ^ (var2 | var3) ^ -1925503396)
         + u((var2 | var3) ^ -175529113, (var1 | var3) ^ (var2 | var3) ^ 293564417);
      this.u = this.j();
      this.i = (boolean)(u((var2 | var3) ^ -175529116, (var1 | var3) ^ (var2 | var3) ^ -1462809173)
         + u((var2 | var3) ^ -175529115, (var1 | var3) ^ (var2 | var3) ^ 459436096)
         + u((var2 | var3) ^ -175529118, (var1 | var3) ^ (var2 | var3) ^ -1135691909));
      this.k = u((var2 | var3) ^ -175529117, (var1 | var3) ^ (var2 | var3) ^ 1617373163)
            + u((var2 | var3) ^ -175529120, (var1 | var3) ^ (var2 | var3) ^ -2059258465)
         ^ u((var2 | var3) ^ -175529119, (var1 | var3) ^ (var2 | var3) ^ -1399978786);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @EventHandler
   private void n(Pre var1) {
      int var41 = 1609349139;
      int var40 = 335272966;
      int var39 = -1502548599;
      int var38 = -1510628823;
      int var37 = -1359365853;
      int var36 = 492978910;
      int var35 = -365189884;
      int var34 = 1020505086;
      int var33 = 679371617;
      int var32 = -991183282;
      int var31 = -1872203029;
      int var30 = 1974229965;
      int var29 = -1310327812;
      int var28 = 1209793027;
      int var27 = -1895229710;
      int var26 = -1691876647;
      int var25 = -141279670;
      int var24 = -1325026090;
      int var23 = 1410727367;
      int var22 = -299671655;
      int var21 = -226560248;
      int var20 = 1554612330;
      int var19 = 1218378765;
      int var18 = -1233402134;
      int var17 = -1543942258;
      int var16 = -492095797;
      int var15 = 317346473;
      int var14 = 1725677294;
      int var13 = 751519953;
      int var12 = 244799111;
      int var9 = y & -1895229710 ^ A ^ -293580473;
      int var11 = 0;
      int var10 = (var9 | var27) ^ -442717649;
      var11 = (var9 | var27) ^ -938924367;

      while (true) {
         label681:
         while (true) {
            switch (var11) {
               case -1973322473:
                  if ((Boolean)this.m.get()) {
                     var11 = (var9 | var27) ^ -1453159089;
                     continue;
                  }
                  break;
               case -1190542213:
                  var10 ^= var11 ^ 534391863;
                  var11 = (var9 | var27) ^ -142689158;
                  continue;
               case -1020714508:
                  if (this.mc.field_1724.field_6235 > 0) {
                     var11 = (var9 | var27) ^ 651590536;
                     continue;
                  }
                  break;
               case 132278773:
                  var10 ^= var11 ^ -191052339;
                  var11 = (var9 | var27) ^ -988441273;
                  continue;
               case 918368956:
                  var11 = (var9 | var27) ^ 1559666183;
                  continue;
               case 988479605:
                  if (this.mc.field_1761 != null) {
                     var11 = (var9 | var27) ^ -782280506;
                     continue;
                  }
                  break label681;
               case 1317070645:
                  var10 ^= var11 ^ 98694205;
                  var11 = (var9 | var27) ^ 364823268;
                  continue;
               case 1473681730:
                  if (this.mc.field_1724 != null) {
                     var11 = (var9 | var27) ^ -182461613;
                     continue;
                  }
                  break label681;
               case 1523198644:
                  return;
               case 1608248316:
                  boolean var2 = this.j();
                  if ((Boolean)this.s.get()) {
                     var11 = (var9 | var27) ^ 622275382;
                  } else {
                     var11 = (var9 | var27) ^ -159723912;
                  }

                  while (true) {
                     switch (var11) {
                        case -1703023759:
                           var11 = (var9 | var27) ^ 756828493;
                           continue;
                        case -1616340169:
                           if (this.u) {
                              var11 = (var9 | var27) ^ -913738162;
                           } else {
                              var11 = (var9 | var27) ^ -159723912;
                           }
                           continue;
                        case -1611453334:
                           this.u = var2;
                           if (!(Boolean)this.w.get()) {
                              var11 = (var9 | var27) ^ 94524546;
                              continue;
                           }
                           break;
                        case -1413976855:
                           var10 ^= var11 ^ 786527831;
                           var11 = (var9 | var27) ^ -1951702203;
                           continue;
                        case -1391178073:
                           if (!var2) {
                              var11 = (var9 | var27) ^ -897545290;
                           } else {
                              var11 = (var9 | var27) ^ -159723912;
                           }
                           continue;
                        case -1295780162:
                           if (this.r >= (Integer)this.x.get()) {
                              var11 = (var9 | var27) ^ -1233306495;
                              continue;
                           }
                           break;
                        case -1161259835:
                           var11 = (var9 | var27) ^ 7808196;
                           continue;
                        case -975953518:
                           var10 ^= var11 ^ -1927562701;
                           var11 = (var9 | var27) ^ -1579999785;
                           continue;
                        case -318865175:
                           if (this.j == com.hwell.hwelladdon.modules.AutoSellState.SENDING_CMD) {
                              var11 = (var9 | var27) ^ -1985583623;
                              continue;
                           }
                           break;
                        case -262127008:
                           var10 ^= var11 ^ 1261628406;
                           var11 = (var9 | var27) ^ -1949836489;
                           continue;
                        case 230015020:
                           this.toggle();
                           return;
                        case 337142980:
                           class_1703 var3 = this.mc.field_1724.field_7512;
                           if (var3 != this.mc.field_1724.field_7498) {
                              var11 = (var9 | var27) ^ -610614654;
                           } else {
                              var11 = (var9 | var27) ^ 1682099947;
                           }

                           int var10000;
                           label623:
                           while (true) {
                              switch (var11) {
                                 case -618861771:
                                    var10000 = u(
                                          (var10 | var11 ^ var23) ^ var11 ^ -431937170, (var9 | var11 ^ var23) ^ (var10 | var11 ^ var23) ^ var11 ^ 1537868521
                                       )
                                       ^ u((var10 | var11 ^ var23) ^ var11 ^ -431937171, (var9 | var11 ^ var23) ^ (var10 | var11 ^ var23) ^ var11 ^ 102342914)
                                       ^ u((var10 | var11 ^ var23) ^ var11 ^ -431937172, (var9 | var11 ^ var23) ^ (var10 | var11 ^ var23) ^ var11 ^ -1956797026);
                                    break label623;
                                 case -73567976:
                                    var10 ^= var11 ^ -1115124643;
                                    var11 = (var9 | var27) ^ 1153651910;
                                    break;
                                 case 1145404785:
                                    var10 ^= var11 ^ 38830132;
                                    var11 = (var9 | var27) ^ -85128187;
                                    break;
                                 case 1697821686:
                                    var10000 = u(
                                          (var10 | var11 ^ var35) ^ var11 ^ 1483698602, (var9 | var11 ^ var35) ^ (var10 | var11 ^ var35) ^ var11 ^ 727328547
                                       )
                                       + u((var10 | var11 ^ var35) ^ var11 ^ 1483698603, (var9 | var11 ^ var35) ^ (var10 | var11 ^ var35) ^ var11 ^ 152472522)
                                       - u((var10 | var11 ^ var35) ^ var11 ^ 1483698604, (var9 | var11 ^ var35) ^ (var10 | var11 ^ var35) ^ var11 ^ -946345625);
                                    break label623;
                              }
                           }

                           var10 ^= -165566392;
                           int var4 = var10000;

                           var11 = switch (this.j) {
                              case PICKUP_COLLECT -> (var9 | var27) ^ 391496569;
                              case SELLING -> (var9 | var27) ^ -1452102734;
                              case SENDING_CMD -> (var9 | var27) ^ -149672255;
                              case CLOSING -> (var9 | var27) ^ -1532209537;
                              case PICKUP_DROP -> (var9 | var27) ^ -1377230661;
                              case PICKUP_WAIT -> (var9 | var27) ^ 862306813;
                              case WAITING_GUI -> (var9 | var27) ^ -1429614627;
                              default -> (var9 | var27) ^ 522076553;
                           };

                           label607:
                           while (true) {
                              label570: {
                                 int var5;
                                 switch (var11) {
                                    case -2134770054:
                                       var10 ^= var11 ^ 1894268943;
                                       var11 = (var9 | var27) ^ 708733236;
                                       continue;
                                    case -2120335243:
                                       this.i = (boolean)(u(
                                                (var10 | var11 ^ var12) ^ var11 ^ -64754724,
                                                (var9 | var11 ^ var12) ^ (var10 | var11 ^ var12) ^ var11 ^ 1535872481
                                             )
                                             - u(
                                                (var10 | var11 ^ var12) ^ var11 ^ -64754725,
                                                (var9 | var11 ^ var12) ^ (var10 | var11 ^ var12) ^ var11 ^ -901567386
                                             )
                                          ^ u(
                                             (var10 | var11 ^ var12) ^ var11 ^ -64754726,
                                             (var9 | var11 ^ var12) ^ (var10 | var11 ^ var12) ^ var11 ^ -1103805814
                                          ));
                                       this.j = com.hwell.hwelladdon.modules.AutoSellState.CLOSING;
                                       this.d = u(
                                                (var10 | var11 ^ var12) ^ var11 ^ -64754727,
                                                (var9 | var11 ^ var12) ^ (var10 | var11 ^ var12) ^ var11 ^ -1328084147
                                             )
                                             - u(
                                                (var10 | var11 ^ var12) ^ var11 ^ -64754728,
                                                (var9 | var11 ^ var12) ^ (var10 | var11 ^ var12) ^ var11 ^ -889093373
                                             )
                                          ^ u((var10 | var11 ^ var12) ^ var11 ^ -64754729, (var9 | var11 ^ var12) ^ (var10 | var11 ^ var12) ^ var11 ^ 152915124);
                                       return;
                                    case -2068919692:
                                       var10 ^= var11 ^ -1214608806;
                                       var11 = (var9 | var27) ^ -1092485370;
                                       continue;
                                    case -2004190070:
                                       var10 ^= var11 ^ 2013710824;
                                       var11 = (var9 | var27) ^ 553782549;
                                       continue;
                                    case -1864893245:
                                       var10 ^= var11 ^ 937221615;
                                       var11 = (var9 | var27) ^ 53310727;
                                       continue;
                                    case -1804980168:
                                       if (var4 == 0) {
                                          var11 = (var9 | var27) ^ 849910065;
                                       } else {
                                          var11 = (var9 | var27) ^ -117150176;
                                       }
                                       continue;
                                    case -1781098629:
                                       this.toggle();
                                       var11 = (var9 | var27) ^ 522076553;
                                       continue;
                                    case -1757025979:
                                       var11 = (var9 | var27) ^ 507641734;
                                       continue;
                                    case -1713567139:
                                       var10 ^= var11 ^ 255201836;
                                       var11 = (var9 | var27) ^ 1725299570;
                                       continue;
                                    case -1661809932:
                                       this.j = com.hwell.hwelladdon.modules.AutoSellState.CLOSING;
                                       this.d = u(
                                             (var10 | var11 ^ var40) ^ var11 ^ -246830726,
                                             (var9 | var11 ^ var40) ^ (var10 | var11 ^ var40) ^ var11 ^ -1872706552
                                          )
                                          + u(
                                             (var10 | var11 ^ var40) ^ var11 ^ -246830725,
                                             (var9 | var11 ^ var40) ^ (var10 | var11 ^ var40) ^ var11 ^ 1234504363
                                          )
                                          + u(
                                             (var10 | var11 ^ var40) ^ var11 ^ -246830728,
                                             (var9 | var11 ^ var40) ^ (var10 | var11 ^ var40) ^ var11 ^ 1765911351
                                          );
                                       return;
                                    case -1661096056:
                                       var10 ^= var11 ^ 1033727215;
                                       var11 = (var9 | var27) ^ 648981756;
                                       continue;
                                    case -1612092737:
                                       var10 ^= var11 ^ -2102786587;
                                       var11 = (var9 | var27) ^ -1472996229;
                                       continue;
                                    case -1597530497:
                                       this.d = -(-1);
                                       var11 = (var9 | var27) ^ 522076553;
                                       continue;
                                    case -1592459968:
                                       var11 = (var9 | var27) ^ -76666587;
                                       continue;
                                    case -1547543005:
                                       this.j = com.hwell.hwelladdon.modules.AutoSellState.SENDING_CMD;
                                       this.d = (Integer)this.q.get()
                                          + (
                                             u(
                                                      (var10 | var11 ^ var13) ^ var11 ^ -289459055,
                                                      (var9 | var11 ^ var13) ^ (var10 | var11 ^ var13) ^ var11 ^ 1280139265
                                                   )
                                                   - u(
                                                      (var10 | var11 ^ var13) ^ var11 ^ -289459056,
                                                      (var9 | var11 ^ var13) ^ (var10 | var11 ^ var13) ^ var11 ^ -309764715
                                                   )
                                                ^ u(
                                                   (var10 | var11 ^ var13) ^ var11 ^ -289459053,
                                                   (var9 | var11 ^ var13) ^ (var10 | var11 ^ var13) ^ var11 ^ 1408153381
                                                )
                                          );
                                       break label570;
                                    case -1429550948:
                                       if (var4 == 0) {
                                          var11 = (var9 | var27) ^ 1247951814;
                                       } else {
                                          var11 = (var9 | var27) ^ -234947318;
                                       }
                                       continue;
                                    case -1397064178:
                                       var10 ^= var11 ^ 779571822;
                                       var11 = (var9 | var27) ^ -219738395;
                                       continue;
                                    case -1384700222:
                                       var11 = (var9 | var27) ^ 1216223325;
                                       continue;
                                    case -1378998188:
                                       var10 ^= var11 ^ 1150462237;
                                       var11 = (var9 | var27) ^ 144332470;
                                       continue;
                                    case -1291787971:
                                       var10 ^= var11 ^ 33368223;
                                       var11 = (var9 | var27) ^ 1008591312;
                                       continue;
                                    case -1243490617:
                                       return;
                                    case -1213933748:
                                       if (var4 == 0) {
                                          var11 = (var9 | var27) ^ 1678775406;
                                       } else {
                                          var11 = (var9 | var27) ^ 3593548;
                                       }
                                       continue;
                                    case -1183771889:
                                       if ((Boolean)this.w.get()) {
                                          var11 = (var9 | var27) ^ 1736604035;
                                       } else {
                                          var11 = (var9 | var27) ^ -878972995;
                                       }
                                       continue;
                                    case -1092767002:
                                       if (var4 == 0) {
                                          var11 = (var9 | var27) ^ -90655539;
                                       } else {
                                          var11 = (var9 | var27) ^ 1180966558;
                                       }
                                       continue;
                                    case -1077169061:
                                       var11 = (var9 | var27) ^ 2060727539;
                                       continue;
                                    case -946345217:
                                       var5 = -(
                                          u(
                                                (var10 | var11 ^ var19) ^ var11 ^ -889569161,
                                                (var9 | var11 ^ var19) ^ (var10 | var11 ^ var19) ^ var11 ^ -1745987903
                                             )
                                             - u(
                                                (var10 | var11 ^ var19) ^ var11 ^ -889569160,
                                                (var9 | var11 ^ var19) ^ (var10 | var11 ^ var19) ^ var11 ^ -592605916
                                             )
                                       );
                                       var11 = (var9 | var27) ^ 1430749213;
                                       break;
                                    case -869006507:
                                       this.mc.field_1724.method_7346();
                                       var11 = (var9 | var27) ^ 460420487;
                                       continue;
                                    case -856265095:
                                       h var56;
                                       if (this.g.get() == com.hwell.hwelladdon.modules.AutoSellMove.PICKUP_ALL) {
                                          var10 ^= 724591835;
                                          var56 = com.hwell.hwelladdon.modules.AutoSellState.PICKUP_COLLECT;
                                       } else {
                                          var10 ^= 724591835;
                                          var56 = com.hwell.hwelladdon.modules.AutoSellState.SELLING;
                                       }

                                       while (true) {
                                          switch (var10) {
                                             case -2008213825:
                                                var10 ^= -1375498139;
                                                break;
                                             case -1647034600:
                                             default:
                                                var10 ^= 1203125037;
                                                this.j = var56;
                                                this.d = -u((var10 | var27) ^ 1300064878, (var9 | var27) ^ (var10 | var27) ^ 732261878)
                                                   + u((var10 | var27) ^ 1300064879, (var9 | var27) ^ (var10 | var27) ^ -400482778);
                                                break label570;
                                             case -1406619003:
                                                var10 ^= 642668643;
                                                this.j = var56;
                                                this.d = -u((var10 | var27) ^ 1300064878, (var9 | var27) ^ (var10 | var27) ^ 732261878)
                                                   + u((var10 | var27) ^ 1300064879, (var9 | var27) ^ (var10 | var27) ^ -400482778);
                                                break label570;
                                          }
                                       }
                                    case -744450408:
                                       this.r = this.r
                                          + (
                                             -u(
                                                   (var10 | var11 ^ var20) ^ var11 ^ -1629619002,
                                                   (var9 | var11 ^ var20) ^ (var10 | var11 ^ var20) ^ var11 ^ -554506624
                                                )
                                                ^ u(
                                                   (var10 | var11 ^ var20) ^ var11 ^ -1629619001,
                                                   (var9 | var11 ^ var20) ^ (var10 | var11 ^ var20) ^ var11 ^ 1377946375
                                                )
                                          );
                                       this.k = u(
                                             (var10 | var11 ^ var20) ^ var11 ^ -1629619004,
                                             (var9 | var11 ^ var20) ^ (var10 | var11 ^ var20) ^ var11 ^ 1241259322
                                          )
                                          + u(
                                             (var10 | var11 ^ var20) ^ var11 ^ -1629619003,
                                             (var9 | var11 ^ var20) ^ (var10 | var11 ^ var20) ^ var11 ^ -1172477907
                                          )
                                          - u(
                                             (var10 | var11 ^ var20) ^ var11 ^ -1629619006, (var9 | var11 ^ var20) ^ (var10 | var11 ^ var20) ^ var11 ^ 87203512
                                          );
                                       this.mc
                                          .field_1724
                                          .field_3944
                                          .method_45730(
                                             ((String)this.f.get())
                                                .replace("/", "")
                                          );
                                       this.j = com.hwell.hwelladdon.modules.AutoSellState.WAITING_GUI;
                                       this.b = (Integer)this.e.get();
                                       this.d = u(
                                             (var10 | var11 ^ var20) ^ var11 ^ -1629619005,
                                             (var9 | var11 ^ var20) ^ (var10 | var11 ^ var20) ^ var11 ^ 566002111
                                          )
                                          - u(
                                             (var10 | var11 ^ var20) ^ var11 ^ -1629619008,
                                             (var9 | var11 ^ var20) ^ (var10 | var11 ^ var20) ^ var11 ^ 586036349
                                          )
                                          - u(
                                             (var10 | var11 ^ var20) ^ var11 ^ -1629619007,
                                             (var9 | var11 ^ var20) ^ (var10 | var11 ^ var20) ^ var11 ^ -97502799
                                          );
                                       break label570;
                                    case -726495691:
                                       if (var4 != 0) {
                                          var11 = (var9 | var27) ^ 1915464067;
                                       } else {
                                          var11 = (var9 | var27) ^ -1824435155;
                                       }
                                       continue;
                                    case -709000139:
                                       var10 ^= var11 ^ -872914090;
                                       var11 = (var9 | var27) ^ -226648118;
                                       continue;
                                    case -677271634:
                                       switch (var10) {
                                          case -1245836899:
                                             var11 = (var9 | var27) ^ -698142749;
                                             continue;
                                          case 937087657:
                                          default:
                                             var11 = (var9 | var27) ^ 840013735;
                                             continue;
                                          case 1143327937:
                                             var11 = (var9 | var27) ^ -1120989621;
                                             continue;
                                       }
                                    case -671448449:
                                       if (var4 == 0) {
                                          var11 = (var9 | var27) ^ 2147334422;
                                       } else {
                                          var11 = (var9 | var27) ^ -729650822;
                                       }
                                       continue;
                                    case -642014867:
                                       var10 ^= var11 ^ -1478364032;
                                       var11 = (var9 | var27) ^ 1210400140;
                                       continue;
                                    case -616670000:
                                       var10 ^= var11 ^ 937723182;
                                       var11 = (var9 | var27) ^ -734193841;
                                       continue;
                                    case -534640923:
                                       var10 ^= var11 ^ 1861543530;
                                       var11 = (var9 | var27) ^ 1283402091;
                                       continue;
                                    case -452228352:
                                       var5 = this.s(var3);
                                       if (var5 == -(--1)) {
                                          var11 = (var9 | var27) ^ 100840878;
                                          continue;
                                       }

                                       var11 = (var9 | var27) ^ -1480581081;
                                       break;
                                    case -302770576:
                                       var10 ^= var11 ^ -1851888043;
                                       var11 = (var9 | var27) ^ 1395249546;
                                       continue;
                                    case -247944855:
                                       var5 = this.m(var3);
                                       if (var5 > 0) {
                                          var11 = (var9 | var27) ^ -1601538181;
                                       } else {
                                          var11 = (var9 | var27) ^ -1644965694;
                                       }
                                       break;
                                    case -231438734:
                                       if ((Boolean)this.w.get()) {
                                          var11 = (var9 | var27) ^ 1053508275;
                                       } else {
                                          var11 = (var9 | var27) ^ 1180966558;
                                       }
                                       continue;
                                    case -197744916:
                                       if (!this.mc.field_1724.field_7512.method_34255().method_7960()) {
                                          var11 = (var9 | var27) ^ -272509467;
                                       } else {
                                          var11 = (var9 | var27) ^ 100840878;
                                       }
                                       continue;
                                    case -128072080:
                                       var10 ^= var11 ^ -339686219;
                                       var11 = (var9 | var27) ^ -2136583539;
                                       continue;
                                    case -116767615:
                                       if (var4 != 0) {
                                          var11 = (var9 | var27) ^ -1651864605;
                                       } else {
                                          var11 = (var9 | var27) ^ 460420487;
                                       }
                                       continue;
                                    case -70276195:
                                       var10 ^= var11 ^ 708870642;
                                       var11 = (var9 | var27) ^ -1104211934;
                                       continue;
                                    case 39138320:
                                       var11 = (var9 | var27) ^ 1407958182;
                                       continue;
                                    case 47445580:
                                       this.d = (Integer)this.c.get();
                                       return;
                                    case 49168636:
                                       var10 ^= var11 ^ -298542846;
                                       var11 = (var9 | var27) ^ 1058546060;
                                       continue;
                                    case 211741662:
                                       var10 ^= var11 ^ -257419789;
                                       var11 = (var9 | var27) ^ -492282359;
                                       continue;
                                    case 337712171:
                                       this.r = this.r
                                          + (
                                             -u(
                                                   (var10 | var11 ^ var26) ^ var11 ^ 2043557452,
                                                   (var9 | var11 ^ var26) ^ (var10 | var11 ^ var26) ^ var11 ^ -188793247
                                                )
                                                - u(
                                                   (var10 | var11 ^ var26) ^ var11 ^ 2043557453,
                                                   (var9 | var11 ^ var26) ^ (var10 | var11 ^ var26) ^ var11 ^ 316113195
                                                )
                                          );
                                       this.k = (
                                             u(
                                                   (var10 | var11 ^ var26) ^ var11 ^ 2043557454,
                                                   (var9 | var11 ^ var26) ^ (var10 | var11 ^ var26) ^ var11 ^ -1790247950
                                                )
                                                ^ u(
                                                   (var10 | var11 ^ var26) ^ var11 ^ 2043557455,
                                                   (var9 | var11 ^ var26) ^ (var10 | var11 ^ var26) ^ var11 ^ 626941296
                                                )
                                          )
                                          + u(
                                             (var10 | var11 ^ var26) ^ var11 ^ 2043557448,
                                             (var9 | var11 ^ var26) ^ (var10 | var11 ^ var26) ^ var11 ^ 1859605447
                                          );
                                       h var10001;
                                       if (this.g.get() == com.hwell.hwelladdon.modules.AutoSellMove.PICKUP_ALL) {
                                          var10 ^= -1177373798;
                                          var10001 = com.hwell.hwelladdon.modules.AutoSellState.PICKUP_COLLECT;
                                       } else {
                                          var10 ^= -1177373798;
                                          var10001 = com.hwell.hwelladdon.modules.AutoSellState.SELLING;
                                       }

                                       var10 ^= -1623131765;
                                       this.j = var10001;
                                       this.d = u((var10 | var27) ^ 1300064867, (var9 | var27) ^ (var10 | var27) ^ 838070792)
                                          - u((var10 | var27) ^ 1300064864, (var9 | var27) ^ (var10 | var27) ^ -82972775)
                                          - u((var10 | var27) ^ 1300064865, (var9 | var27) ^ (var10 | var27) ^ -1305731972);
                                       break label570;
                                    case 478794997:
                                       if (var4 != 0) {
                                          var11 = (var9 | var27) ^ 538184616;
                                       } else {
                                          var11 = (var9 | var27) ^ 100840878;
                                       }
                                       continue;
                                    case 528084350:
                                       this.j = com.hwell.hwelladdon.modules.AutoSellState.SENDING_CMD;
                                       this.d = (Integer)this.c.get();
                                       var11 = (var9 | var27) ^ 522076553;
                                       continue;
                                    case 557727989:
                                       if (this.i) {
                                          var11 = (var9 | var27) ^ 752836302;
                                       } else {
                                          var11 = (var9 | var27) ^ 52564091;
                                       }
                                       continue;
                                    case 569421777:
                                       this.j = com.hwell.hwelladdon.modules.AutoSellState.CLOSING;
                                       this.d = u(
                                                (var10 | var11 ^ var37) ^ var11 ^ 1823444133,
                                                (var9 | var11 ^ var37) ^ (var10 | var11 ^ var37) ^ var11 ^ 1389199007
                                             )
                                             + u(
                                                (var10 | var11 ^ var37) ^ var11 ^ 1823444130,
                                                (var9 | var11 ^ var37) ^ (var10 | var11 ^ var37) ^ var11 ^ 467228686
                                             )
                                          ^ u(
                                             (var10 | var11 ^ var37) ^ var11 ^ 1823444131, (var9 | var11 ^ var37) ^ (var10 | var11 ^ var37) ^ var11 ^ 415403551
                                          );
                                       return;
                                    case 586199480:
                                       var10 ^= var11 ^ 290396203;
                                       var11 = (var9 | var27) ^ 1216223325;
                                       continue;
                                    case 676520178:
                                       var10 ^= var11 ^ 1671785127;
                                       var11 = (var9 | var27) ^ -1660139073;
                                       continue;
                                    case 842440520:
                                       var10 ^= var11 ^ 1704196140;
                                       var11 = (var9 | var27) ^ 679176383;
                                       continue;
                                    case 890662958:
                                       var10 ^= var11 ^ 573891027;
                                       var11 = (var9 | var27) ^ 1810438431;
                                       continue;
                                    case 917312577:
                                       var10 ^= var11 ^ 641807250;
                                       var11 = (var9 | var27) ^ 1265447366;
                                       continue;
                                    case 938238856:
                                       class_1799 var42 = this.mc.field_1724.field_7512.method_34255();
                                       if (var42.method_7960()) {
                                          var11 = (var9 | var27) ^ 46194747;
                                       } else {
                                          var11 = (var9 | var27) ^ 2121845894;
                                       }

                                       while (true) {
                                          switch (var11) {
                                             case -1658888248:
                                                var10 ^= var11 ^ 538109942;
                                                var11 = (var9 | var27) ^ -1590471939;
                                                break;
                                             case -509119627:
                                                var10 ^= var11 ^ -1421771957;
                                                var11 = (var9 | var27) ^ -1230617464;
                                                break;
                                             case 695860091:
                                                this.j = com.hwell.hwelladdon.modules.AutoSellState.PICKUP_DROP;
                                                this.d = u(
                                                      (var10 | var11 ^ var39) ^ var11 ^ 1678021116,
                                                      (var9 | var11 ^ var39) ^ (var10 | var11 ^ var39) ^ var11 ^ 88350382
                                                   )
                                                   - u(
                                                      (var10 | var11 ^ var39) ^ var11 ^ 1678021119,
                                                      (var9 | var11 ^ var39) ^ (var10 | var11 ^ var39) ^ var11 ^ -1342099215
                                                   )
                                                   + u(
                                                      (var10 | var11 ^ var39) ^ var11 ^ 1678021118,
                                                      (var9 | var11 ^ var39) ^ (var10 | var11 ^ var39) ^ var11 ^ 716023775
                                                   );
                                                var11 = (var9 | var27) ^ 522076553;
                                                continue label607;
                                             case 1055714574:
                                                this.j = com.hwell.hwelladdon.modules.AutoSellState.SELLING;
                                                this.d = u(
                                                      (var10 | var11 ^ var29) ^ var11 ^ 57878390,
                                                      (var9 | var11 ^ var29) ^ (var10 | var11 ^ var29) ^ var11 ^ 1762051902
                                                   )
                                                   + u(
                                                      (var10 | var11 ^ var29) ^ var11 ^ 57878391,
                                                      (var9 | var11 ^ var29) ^ (var10 | var11 ^ var29) ^ var11 ^ 396437682
                                                   )
                                                   + u(
                                                      (var10 | var11 ^ var29) ^ var11 ^ 57878408,
                                                      (var9 | var11 ^ var29) ^ (var10 | var11 ^ var29) ^ var11 ^ 1069811290
                                                   );
                                                return;
                                          }
                                       }
                                    case 997452172:
                                       var10 ^= var11 ^ -122494738;
                                       var11 = (var9 | var27) ^ 890599279;
                                       continue;
                                    case 1237094416:
                                       var10 ^= var11 ^ -1616880458;
                                       var11 = (var9 | var27) ^ 144332470;
                                       continue;
                                    case 1264440969:
                                       var10 ^= var11 ^ -484869097;
                                       var11 = (var9 | var27) ^ -1946244136;
                                       continue;
                                    case 1273145532:
                                       this.j = com.hwell.hwelladdon.modules.AutoSellState.SENDING_CMD;
                                       this.d = u(
                                                (var10 | var11 ^ var32) ^ var11 ^ 111133398,
                                                (var9 | var11 ^ var32) ^ (var10 | var11 ^ var32) ^ var11 ^ -1653046626
                                             )
                                             + u(
                                                (var10 | var11 ^ var32) ^ var11 ^ 111133399,
                                                (var9 | var11 ^ var32) ^ (var10 | var11 ^ var32) ^ var11 ^ -1700122353
                                             )
                                          ^ u(
                                             (var10 | var11 ^ var32) ^ var11 ^ 111133396, (var9 | var11 ^ var32) ^ (var10 | var11 ^ var32) ^ var11 ^ -828899917
                                          );
                                       break label570;
                                    case 1413763150:
                                       var10 ^= var11 ^ 1205426827;
                                       var11 = (var9 | var27) ^ 168372360;
                                       continue;
                                    case 1630161259:
                                       var5 = this.a(var3);
                                       if (var5
                                          == (
                                                u(
                                                      (var10 | var11 ^ var22) ^ var11 ^ 2096177942,
                                                      (var9 | var11 ^ var22) ^ (var10 | var11 ^ var22) ^ var11 ^ 590141881
                                                   )
                                                   ^ u(
                                                      (var10 | var11 ^ var22) ^ var11 ^ 2096177943,
                                                      (var9 | var11 ^ var22) ^ (var10 | var11 ^ var22) ^ var11 ^ -1401419693
                                                   )
                                             )
                                             + u(
                                                (var10 | var11 ^ var22) ^ var11 ^ 2096177936,
                                                (var9 | var11 ^ var22) ^ (var10 | var11 ^ var22) ^ var11 ^ -1286243379
                                             )) {
                                          var11 = (var9 | var27) ^ -2006932724;
                                       } else {
                                          var11 = (var9 | var27) ^ 416028685;
                                       }
                                       break;
                                    case 1689360086:
                                       if (!this.t()) {
                                          var11 = (var9 | var27) ^ -1215471871;
                                       } else {
                                          var11 = (var9 | var27) ^ 1180966558;
                                       }
                                       continue;
                                    case 1699154750:
                                       var11 = (var9 | var27) ^ 1844132225;
                                       continue;
                                    case 1725682131:
                                       var10 ^= var11 ^ -2079571482;
                                       var11 = (var9 | var27) ^ 1860638362;
                                       continue;
                                    case 1758171442:
                                       var10 ^= var11 ^ 118987930;
                                       var11 = (var9 | var27) ^ 196448203;
                                       continue;
                                    case 1832431894:
                                       if (var4 == 0) {
                                          var11 = (var9 | var27) ^ 252199728;
                                       } else {
                                          var11 = (var9 | var27) ^ -300455631;
                                       }
                                       continue;
                                    case 1839341625:
                                       this.j = com.hwell.hwelladdon.modules.AutoSellState.CLOSING;
                                       this.d = u(
                                             (var10 | var11 ^ var16) ^ var11 ^ 1885053521,
                                             (var9 | var11 ^ var16) ^ (var10 | var11 ^ var16) ^ var11 ^ -468833343
                                          )
                                          ^ u(
                                             (var10 | var11 ^ var16) ^ var11 ^ 1885053518,
                                             (var9 | var11 ^ var16) ^ (var10 | var11 ^ var16) ^ var11 ^ 1040038347
                                          )
                                          ^ u(
                                             (var10 | var11 ^ var16) ^ var11 ^ 1885053519,
                                             (var9 | var11 ^ var16) ^ (var10 | var11 ^ var16) ^ var11 ^ -847553386
                                          );
                                       return;
                                    case 1847673593:
                                       var10 ^= var11 ^ -179943056;
                                       var11 = (var9 | var27) ^ -17434984;
                                       continue;
                                    case 1881041430:
                                       var11 = (var9 | var27) ^ -2091488506;
                                       continue;
                                    case 1908987586:
                                       var10 ^= var11 ^ 1008024745;
                                       var11 = (var9 | var27) ^ 1481135372;
                                       continue;
                                    case 2105008634:
                                       if ((
                                             this.b = this.b
                                                - (
                                                   -u(
                                                         (var10 | var11 ^ var21) ^ var11 ^ 1356350106,
                                                         (var9 | var11 ^ var21) ^ (var10 | var11 ^ var21) ^ var11 ^ 262284188
                                                      )
                                                      - u(
                                                         (var10 | var11 ^ var21) ^ var11 ^ 1356350107,
                                                         (var9 | var11 ^ var21) ^ (var10 | var11 ^ var21) ^ var11 ^ -1918954924
                                                      )
                                                )
                                          )
                                          <= 0) {
                                          var11 = (var9 | var27) ^ 1155654435;
                                       } else {
                                          var11 = (var9 | var27) ^ -1657667825;
                                       }
                                    default:
                                       continue;
                                 }

                                 label569:
                                 while (true) {
                                    class_1799 var6;
                                    switch (var11) {
                                       case -2129489466:
                                          this.i = (boolean)(-(-0));
                                          var11 = (var9 | var27) ^ 839775187;
                                          continue;
                                       case -2028754946:
                                          var10 ^= var11 ^ -541743851;
                                          var11 = (var9 | var27) ^ 1529744244;
                                          continue;
                                       case -1646050213:
                                          this.i = (boolean)((
                                                u(
                                                      (var10 | var11 ^ var15) ^ var11 ^ -252787167,
                                                      (var9 | var11 ^ var15) ^ (var10 | var11 ^ var15) ^ var11 ^ 1133362253
                                                   )
                                                   ^ u(
                                                      (var10 | var11 ^ var15) ^ var11 ^ -252787166,
                                                      (var9 | var11 ^ var15) ^ (var10 | var11 ^ var15) ^ var11 ^ 1456223246
                                                   )
                                             )
                                             - u(
                                                (var10 | var11 ^ var15) ^ var11 ^ -252787165,
                                                (var9 | var11 ^ var15) ^ (var10 | var11 ^ var15) ^ var11 ^ 26584348
                                             ));
                                          this.j = com.hwell.hwelladdon.modules.AutoSellState.CLOSING;
                                          this.d = (
                                                u(
                                                      (var10 | var11 ^ var15) ^ var11 ^ -252787156,
                                                      (var9 | var11 ^ var15) ^ (var10 | var11 ^ var15) ^ var11 ^ 1050732314
                                                   )
                                                   ^ u(
                                                      (var10 | var11 ^ var15) ^ var11 ^ -252787155,
                                                      (var9 | var11 ^ var15) ^ (var10 | var11 ^ var15) ^ var11 ^ -859904011
                                                   )
                                             )
                                             - u(
                                                (var10 | var11 ^ var15) ^ var11 ^ -252787154,
                                                (var9 | var11 ^ var15) ^ (var10 | var11 ^ var15) ^ var11 ^ -271507314
                                             );
                                          return;
                                       case -1623993964:
                                          this.i = this.t();
                                          var11 = (var9 | var27) ^ 839775187;
                                          continue;
                                       case -1555421461:
                                          switch (var10) {
                                             case 409843002:
                                             default:
                                                var11 = (var9 | var27) ^ -209363493;
                                                continue;
                                             case 1318388918:
                                                var11 = (var9 | var27) ^ -860944420;
                                                continue;
                                             case 1885972537:
                                                var11 = (var9 | var27) ^ 1745549219;
                                                continue;
                                          }
                                       case -1378726880:
                                          var10 ^= var11 ^ 730423969;
                                          var11 = (var9 | var27) ^ -2134975510;
                                          continue;
                                       case -1277510388:
                                          this.d = (Integer)this.q.get()
                                             + (
                                                u(
                                                      (var10 | var11 ^ var34) ^ var11 ^ -22554710,
                                                      (var9 | var11 ^ var34) ^ (var10 | var11 ^ var34) ^ var11 ^ -333874615
                                                   )
                                                   + u(
                                                      (var10 | var11 ^ var34) ^ var11 ^ -22554709,
                                                      (var9 | var11 ^ var34) ^ (var10 | var11 ^ var34) ^ var11 ^ -828860734
                                                   )
                                                   - u(
                                                      (var10 | var11 ^ var34) ^ var11 ^ -22554712,
                                                      (var9 | var11 ^ var34) ^ (var10 | var11 ^ var34) ^ var11 ^ -1671296752
                                                   )
                                             );
                                          break label569;
                                       case -1263000290:
                                          var10 ^= var11 ^ 673123177;
                                          var11 = (var9 | var27) ^ 738525951;
                                          continue;
                                       case -1087241514:
                                          if (var5 < (Integer)this.n.get()) {
                                             var11 = (var9 | var27) ^ 1190541601;
                                          } else {
                                             var11 = (var9 | var27) ^ 728210157;
                                          }
                                          continue;
                                       case -990792569:
                                          this.mc
                                             .field_1761
                                             .method_2906(var3.field_7763, var5, (Integer)this.t.get(), class_1713.field_7793, this.mc.field_1724);
                                          this.j = com.hwell.hwelladdon.modules.AutoSellState.PICKUP_WAIT;
                                          this.d = (Integer)this.o.get();
                                          break label569;
                                       case -989015839:
                                          var10 ^= var11 ^ -2124918929;
                                          var11 = (var9 | var27) ^ 516763189;
                                          continue;
                                       case -895991826:
                                          var10 ^= var11 ^ -1724917870;
                                          var11 = (var9 | var27) ^ 552451365;
                                          continue;
                                       case -790253855:
                                          this.mc
                                             .field_1761
                                             .method_2906(
                                                var3.field_7763,
                                                var5,
                                                u(
                                                      (var10 | var11 ^ var41) ^ var11 ^ -1917172389,
                                                      (var9 | var11 ^ var41) ^ (var10 | var11 ^ var41) ^ var11 ^ -726235241
                                                   )
                                                   ^ u(
                                                      (var10 | var11 ^ var41) ^ var11 ^ -1917172392,
                                                      (var9 | var11 ^ var41) ^ (var10 | var11 ^ var41) ^ var11 ^ 2037400969
                                                   )
                                                   ^ u(
                                                      (var10 | var11 ^ var41) ^ var11 ^ -1917172391,
                                                      (var9 | var11 ^ var41) ^ (var10 | var11 ^ var41) ^ var11 ^ -849878815
                                                   ),
                                                class_1713.field_7790,
                                                this.mc.field_1724
                                             );
                                          var11 = (var9 | var27) ^ 100840878;
                                          continue label607;
                                       case -651589934:
                                          var10 ^= var11 ^ -843582632;
                                          var11 = (var9 | var27) ^ 1126971443;
                                          continue;
                                       case -588019776:
                                          var6 = this.mc.field_1724.field_7512.method_34255();
                                          if (var6.method_7960()) {
                                             var11 = (var9 | var27) ^ 1024246354;
                                          } else {
                                             var11 = (var9 | var27) ^ -291332775;
                                          }
                                          break;
                                       case -137017264:
                                          var10 ^= var11 ^ 806267517;
                                          var11 = (var9 | var27) ^ 1016437016;
                                          continue;
                                       case 36466481:
                                          var10 ^= var11 ^ 1294484387;
                                          var11 = (var9 | var27) ^ -1288706417;
                                          continue;
                                       case 398400767:
                                          var10 ^= var11 ^ -329189859;
                                          var11 = (var9 | var27) ^ 37551016;
                                          continue;
                                       case 526476313:
                                          this.j = com.hwell.hwelladdon.modules.AutoSellState.CLOSING;
                                          this.d = u(
                                                (var10 | var11 ^ var31) ^ var11 ^ 1377570481,
                                                (var9 | var11 ^ var31) ^ (var10 | var11 ^ var31) ^ var11 ^ -2079951465
                                             )
                                             ^ u(
                                                (var10 | var11 ^ var31) ^ var11 ^ 1377570480,
                                                (var9 | var11 ^ var31) ^ (var10 | var11 ^ var31) ^ var11 ^ -1113345946
                                             )
                                             ^ u(
                                                (var10 | var11 ^ var31) ^ var11 ^ 1377570479,
                                                (var9 | var11 ^ var31) ^ (var10 | var11 ^ var31) ^ var11 ^ 901076802
                                             );
                                          var11 = (var9 | var27) ^ 522076553;
                                          continue label607;
                                       case 577700361:
                                          var11 = (var9 | var27) ^ 15494759;
                                          continue;
                                       case 753949052:
                                          if (this.r(var3)
                                             == -u(
                                                   (var10 | var11 ^ var17) ^ var11 ^ 562795227,
                                                   (var9 | var11 ^ var17) ^ (var10 | var11 ^ var17) ^ var11 ^ 1690422379
                                                )
                                                - u(
                                                   (var10 | var11 ^ var17) ^ var11 ^ 562795226,
                                                   (var9 | var11 ^ var17) ^ (var10 | var11 ^ var17) ^ var11 ^ 275093192
                                                )) {
                                             var11 = (var9 | var27) ^ -1463682675;
                                          } else {
                                             var11 = (var9 | var27) ^ 1523805970;
                                          }
                                          continue;
                                       case 924731006:
                                          var11 = (var9 | var27) ^ 1016437016;
                                          continue;
                                       case 941596628:
                                          var11 = (var9 | var27) ^ 1329205522;
                                          continue;
                                       case 963825688:
                                          this.d = (Integer)this.q.get()
                                             + (
                                                u(
                                                         (var10 | var11 ^ var18) ^ var11 ^ 1690950334,
                                                         (var9 | var11 ^ var18) ^ (var10 | var11 ^ var18) ^ var11 ^ -1786597343
                                                      )
                                                      + u(
                                                         (var10 | var11 ^ var18) ^ var11 ^ 1690950333,
                                                         (var9 | var11 ^ var18) ^ (var10 | var11 ^ var18) ^ var11 ^ -1775292080
                                                      )
                                                   ^ u(
                                                      (var10 | var11 ^ var18) ^ var11 ^ 1690950332,
                                                      (var9 | var11 ^ var18) ^ (var10 | var11 ^ var18) ^ var11 ^ 1967623957
                                                   )
                                             );
                                          return;
                                       case 1062586504:
                                          var10 ^= var11 ^ -1416613508;
                                          var11 = (var9 | var27) ^ -1498583061;
                                          continue;
                                       case 1399896111:
                                          var10 ^= var11 ^ 274768013;
                                          var11 = (var9 | var27) ^ -1112490502;
                                          continue;
                                       case 1817895464:
                                          var10 ^= var11 ^ 672038310;
                                          var11 = (var9 | var27) ^ -1112490502;
                                       default:
                                          continue;
                                    }

                                    while (true) {
                                       switch (var11) {
                                          case -1838459860:
                                             int var7 = this.r(var3);
                                             if (var7
                                                == u(
                                                      (var10 | var11 ^ var36) ^ var11 ^ -810262858,
                                                      (var9 | var11 ^ var36) ^ (var10 | var11 ^ var36) ^ var11 ^ -1732958375
                                                   )
                                                   + u(
                                                      (var10 | var11 ^ var36) ^ var11 ^ -810262857,
                                                      (var9 | var11 ^ var36) ^ (var10 | var11 ^ var36) ^ var11 ^ -1956482878
                                                   )
                                                   + u(
                                                      (var10 | var11 ^ var36) ^ var11 ^ -810262860,
                                                      (var9 | var11 ^ var36) ^ (var10 | var11 ^ var36) ^ var11 ^ 48148958
                                                   )) {
                                                var11 = (var9 | var27) ^ 2087421165;
                                             } else {
                                                var11 = (var9 | var27) ^ 1015466498;
                                             }

                                             while (true) {
                                                switch (var11) {
                                                   case -1554418191:
                                                      var10 ^= var11 ^ -236730572;
                                                      var11 = (var9 | var27) ^ -1255994584;
                                                      break;
                                                   case -474727650:
                                                      var10 ^= var11 ^ -1510652286;
                                                      var11 = (var9 | var27) ^ 1702556364;
                                                      break;
                                                   case -89830081:
                                                      int var43 = this.s(var3);
                                                      if (var43
                                                         != (
                                                            -u(
                                                                  (var10 | var11 ^ var30) ^ var11 ^ -415617366,
                                                                  (var9 | var11 ^ var30) ^ (var10 | var11 ^ var30) ^ var11 ^ -1156532299
                                                               )
                                                               ^ u(
                                                                  (var10 | var11 ^ var30) ^ var11 ^ -415617363,
                                                                  (var9 | var11 ^ var30) ^ (var10 | var11 ^ var30) ^ var11 ^ -1347740074
                                                               )
                                                         )) {
                                                         var11 = (var9 | var27) ^ -275087310;
                                                      } else {
                                                         var11 = (var9 | var27) ^ -1119478174;
                                                      }

                                                      while (true) {
                                                         switch (var11) {
                                                            case -1485343341:
                                                               this.i = (boolean)(-(
                                                                  u(
                                                                        (var10 | var11 ^ var33) ^ var11 ^ -1431636211,
                                                                        (var9 | var11 ^ var33) ^ (var10 | var11 ^ var33) ^ var11 ^ 2035168732
                                                                     )
                                                                     + u(
                                                                        (var10 | var11 ^ var33) ^ var11 ^ -1431636210,
                                                                        (var9 | var11 ^ var33) ^ (var10 | var11 ^ var33) ^ var11 ^ -9688474
                                                                     )
                                                               ));
                                                               this.j = com.hwell.hwelladdon.modules.AutoSellState.CLOSING;
                                                               this.d = u(
                                                                        (var10 | var11 ^ var33) ^ var11 ^ -1431636209,
                                                                        (var9 | var11 ^ var33) ^ (var10 | var11 ^ var33) ^ var11 ^ -1247100307
                                                                     )
                                                                     + u(
                                                                        (var10 | var11 ^ var33) ^ var11 ^ -1431636224,
                                                                        (var9 | var11 ^ var33) ^ (var10 | var11 ^ var33) ^ var11 ^ 621736915
                                                                     )
                                                                  ^ u(
                                                                     (var10 | var11 ^ var33) ^ var11 ^ -1431636223,
                                                                     (var9 | var11 ^ var33) ^ (var10 | var11 ^ var33) ^ var11 ^ 245780367
                                                                  );
                                                               return;
                                                            case 580493713:
                                                               var10 ^= var11 ^ 852644942;
                                                               var11 = (var9 | var27) ^ 950585952;
                                                               break;
                                                            case 1359541707:
                                                               this.mc
                                                                  .field_1761
                                                                  .method_2906(var3.field_7763, var43, -(-0), class_1713.field_7790, this.mc.field_1724);
                                                               var11 = (var9 | var27) ^ -1119478174;
                                                               break;
                                                            case 1883586497:
                                                               var11 = (var9 | var27) ^ -824751560;
                                                         }
                                                      }
                                                   case 721204443:
                                                      int var8 = Math.min(
                                                         u(
                                                               (var10 | var11 ^ var38) ^ var11 ^ 663821902,
                                                               (var9 | var11 ^ var38) ^ (var10 | var11 ^ var38) ^ var11 ^ 2123882604
                                                            )
                                                            - u(
                                                               (var10 | var11 ^ var38) ^ var11 ^ 663821903,
                                                               (var9 | var11 ^ var38) ^ (var10 | var11 ^ var38) ^ var11 ^ 1020618444
                                                            )
                                                            + u(
                                                               (var10 | var11 ^ var38) ^ var11 ^ 663821896,
                                                               (var9 | var11 ^ var38) ^ (var10 | var11 ^ var38) ^ var11 ^ -1935762975
                                                            ),
                                                         var6.method_7947()
                                                      );
                                                      this.mc
                                                         .field_1761
                                                         .method_2906(
                                                            var3.field_7763,
                                                            var7,
                                                            u(
                                                                     (var10 | var11 ^ var38) ^ var11 ^ 663821897,
                                                                     (var9 | var11 ^ var38) ^ (var10 | var11 ^ var38) ^ var11 ^ -144324797
                                                                  )
                                                                  - u(
                                                                     (var10 | var11 ^ var38) ^ var11 ^ 663821898,
                                                                     (var9 | var11 ^ var38) ^ (var10 | var11 ^ var38) ^ var11 ^ -419702093
                                                                  )
                                                               ^ u(
                                                                  (var10 | var11 ^ var38) ^ var11 ^ 663821899,
                                                                  (var9 | var11 ^ var38) ^ (var10 | var11 ^ var38) ^ var11 ^ -1368464327
                                                               ),
                                                            class_1713.field_7790,
                                                            this.mc.field_1724
                                                         );
                                                      this.k += var8;
                                                      var5++;
                                                      var11 = (var9 | var27) ^ 1430749213;
                                                      continue label569;
                                                }
                                             }
                                          case -1563198047:
                                             var10 ^= var11 ^ -550960769;
                                             var11 = (var9 | var27) ^ -415066293;
                                             break;
                                          case -984098764:
                                             var10 ^= var11 ^ -2129532368;
                                             var11 = (var9 | var27) ^ 1980569583;
                                             break;
                                          case -955061007:
                                             this.i = (boolean)(-(
                                                u(
                                                      (var10 | var11 ^ var28) ^ var11 ^ -621162896,
                                                      (var9 | var11 ^ var28) ^ (var10 | var11 ^ var28) ^ var11 ^ 2090592415
                                                   )
                                                   ^ u(
                                                      (var10 | var11 ^ var28) ^ var11 ^ -621162889,
                                                      (var9 | var11 ^ var28) ^ (var10 | var11 ^ var28) ^ var11 ^ 1493648460
                                                   )
                                             ));
                                             this.j = com.hwell.hwelladdon.modules.AutoSellState.CLOSING;
                                             var11 = (var9 | var27) ^ 1518888903;
                                             break;
                                          case -792673126:
                                             var10 ^= var11 ^ -74073659;
                                             var11 = (var9 | var27) ^ 1489851138;
                                             break;
                                          case -372070372:
                                             this.d = (Integer)this.q.get()
                                                + (
                                                   u(
                                                            (var10 | var11 ^ var14) ^ var11 ^ -1266701665,
                                                            (var9 | var11 ^ var14) ^ (var10 | var11 ^ var14) ^ var11 ^ -578555089
                                                         )
                                                         - u(
                                                            (var10 | var11 ^ var14) ^ var11 ^ -1266701668,
                                                            (var9 | var11 ^ var14) ^ (var10 | var11 ^ var14) ^ var11 ^ -1402866618
                                                         )
                                                      ^ u(
                                                         (var10 | var11 ^ var14) ^ var11 ^ -1266701667,
                                                         (var9 | var11 ^ var14) ^ (var10 | var11 ^ var14) ^ var11 ^ -1739614547
                                                      )
                                                );
                                             return;
                                          case -49190813:
                                             var10 ^= var11 ^ -700181188;
                                             var11 = (var9 | var27) ^ -1084212485;
                                             break;
                                          case 549422344:
                                             this.j = com.hwell.hwelladdon.modules.AutoSellState.PICKUP_COLLECT;
                                             var11 = (var9 | var27) ^ 1518888903;
                                             break;
                                          case 1904026282:
                                             var10 ^= var11 ^ 1693322649;
                                             var11 = (var9 | var27) ^ 229960671;
                                             break;
                                          case 2023565496:
                                             if (this.a(var3)
                                                != -(
                                                   u(
                                                         (var10 | var11 ^ var25) ^ var11 ^ 1159881526,
                                                         (var9 | var11 ^ var25) ^ (var10 | var11 ^ var25) ^ var11 ^ 479952173
                                                      )
                                                      - u(
                                                         (var10 | var11 ^ var25) ^ var11 ^ 1159881525,
                                                         (var9 | var11 ^ var25) ^ (var10 | var11 ^ var25) ^ var11 ^ -957952506
                                                      )
                                                )) {
                                                var11 = (var9 | var27) ^ 1657722768;
                                             } else {
                                                var11 = (var9 | var27) ^ 1327463273;
                                             }
                                       }
                                    }
                                 }
                              }

                              var11 = (var9 | var27) ^ 522076553;
                           }
                        case 343202998:
                           if (this.d > 0) {
                              var11 = (var9 | var27) ^ 1510710881;
                           } else {
                              var11 = (var9 | var27) ^ 1874853267;
                           }
                           continue;
                        case 377084426:
                           var10 ^= var11 ^ -795384032;
                           var11 = (var9 | var27) ^ -467163337;
                           continue;
                        case 698516338:
                           var11 = (var9 | var27) ^ 1931558682;
                           continue;
                        case 1041015332:
                           this.d = this.d
                              - (
                                 -u((var10 | var11 ^ var24) ^ var11 ^ 869378426, (var9 | var11 ^ var24) ^ (var10 | var11 ^ var24) ^ var11 ^ 289495883)
                                    + u((var10 | var11 ^ var24) ^ var11 ^ 869378427, (var9 | var11 ^ var24) ^ (var10 | var11 ^ var24) ^ var11 ^ 1222011552)
                              );
                           return;
                        case 1432302661:
                           var10 ^= var11 ^ 1572320691;
                           var11 = (var9 | var27) ^ -1838514209;
                           continue;
                        case 1448528317:
                           var11 = (var9 | var27) ^ 852226388;
                           continue;
                        case 1772450187:
                           var10 ^= var11 ^ 1201690727;
                           var11 = (var9 | var27) ^ 2921369;
                           continue;
                        case 2079856836:
                           this.toggle();
                           return;
                        default:
                           continue;
                     }

                     var11 = (var9 | var27) ^ 879219482;
                  }
               case 1755382665:
                  this.toggle();
                  return;
               case 1790993568:
                  var11 = (var9 | var27) ^ -1523269754;
                  continue;
               case 1870262394:
                  var10 ^= var11 ^ 604192082;
                  var11 = (var9 | var27) ^ -1073458161;
               default:
                  continue;
            }

            var11 = (var9 | var27) ^ -257536119;
         }

         var11 = (var9 | var27) ^ -1740777978;
      }
   }

   private int r(class_1703 var1) {
      int var8 = -1378393239;
      int var7 = 2024588224;
      int var4 = y & -1378393239 ^ A ^ 2035565103;
      int var6 = 0;
      int var5 = (var4 | var8) ^ -1533564032;
      int var2 = var1.field_7761.size()
         - (
            -u((var5 | var8) ^ 1036586919, (var4 | var8) ^ (var5 | var8) ^ -491293357)
               ^ u((var5 | var8) ^ 1036586916, (var4 | var8) ^ (var5 | var8) ^ 998477582)
         );
      int var3 = -(-0);

      label50:
      while (true) {
         var6 = (var4 | var8) ^ -417074113;

         while (true) {
            switch (var6) {
               case -2081080865:
                  if (var1.method_7611(var3).method_7677().method_7960()) {
                     var6 = (var4 | var8) ^ 908496309;
                  } else {
                     var6 = (var4 | var8) ^ -2080099498;
                  }
                  continue;
               case -2031834729:
                  var5 ^= var6 ^ -565253011;
                  var6 = (var4 | var8) ^ 740999860;
                  continue;
               case -1821677834:
                  var5 ^= var6 ^ -632865444;
               case 1224478548:
                  var6 = (var4 | var8) ^ -909508512;
                  continue;
               case -1711704354:
                  var5 ^= var6 ^ -972546509;
                  var6 = (var4 | var8) ^ 1227915276;
                  continue;
               case -1615387265:
                  var5 ^= var6 ^ 1167571641;
                  break;
               case -937560617:
                  if (var3 < var2) {
                     var6 = (var4 | var8) ^ 691753724;
                  } else {
                     var6 = (var4 | var8) ^ -162693534;
                  }
                  continue;
               case -894748480:
                  var6 = (var4 | var8) ^ 1740771004;
                  continue;
               case -713318231:
                  return -(
                     u((var5 | var6 ^ var7) ^ var6 ^ -121982050, (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ -384673724)
                        ^ u((var5 | var6 ^ var7) ^ var6 ^ -121981983, (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ -738574495)
                  );
               case -420512921:
                  return var3;
               case 350932206:
                  var3++;
                  continue label50;
               case 735823933:
                  var5 ^= var6 ^ -2051031952;
                  var6 = (var4 | var8) ^ -1154140283;
                  continue;
               case 1502774537:
                  var5 ^= var6 ^ 851617796;
                  var6 = (var4 | var8) ^ 2057591746;
                  continue;
               case 1695289411:
                  var5 ^= var6 ^ -1815993868;
                  break;
               case 1712716555:
                  switch (var5) {
                     case 126075703:
                     default:
                        var6 = (var4 | var8) ^ 812178964;
                        continue;
                     case 189288683:
                        var6 = (var4 | var8) ^ -892081368;
                        continue;
                     case 1580757560:
                        var6 = (var4 | var8) ^ 1018469789;
                  }
               default:
                  continue;
            }

            var6 = (var4 | var8) ^ 1702151083;
         }
      }
   }

   private int s(class_1703 var1) {
      int var8 = -707288585;
      int var7 = 892325746;
      int var4 = y & -707288585 ^ A ^ 2049339236;
      int var6 = 0;
      int var5 = (var4 | var8) ^ -300325931;
      int var2 = var1.field_7761.size()
         - (
            u((var5 | var8) ^ 1843497927, (var4 | var8) ^ (var5 | var8) ^ -1579360771)
               - u((var5 | var8) ^ 1843497924, (var4 | var8) ^ (var5 | var8) ^ -1699134565)
               - u((var5 | var8) ^ 1843497925, (var4 | var8) ^ (var5 | var8) ^ 1440098642)
         );
      int var3 = var2;

      label37:
      while (true) {
         var6 = (var4 | var8) ^ -2068571381;

         while (true) {
            switch (var6) {
               case -1665787606:
                  var5 ^= var6 ^ 562877716;
                  var6 = (var4 | var8) ^ 809455547;
                  break;
               case -878776100:
                  if (var1.method_7611(var3).method_7677().method_7960()) {
                     var6 = (var4 | var8) ^ 1229565149;
                  } else {
                     var6 = (var4 | var8) ^ -1770752199;
                  }
                  break;
               case -768865564:
                  if (var3 < var1.field_7761.size()) {
                     var6 = (var4 | var8) ^ -1307787699;
                  } else {
                     var6 = (var4 | var8) ^ 718142022;
                  }
                  break;
               case -520589691:
                  return u((var5 | var6 ^ var7) ^ var6 ^ -1926120121, (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ 1807574012)
                        - u((var5 | var6 ^ var7) ^ var6 ^ -1926120122, (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ -1786301209)
                     ^ u((var5 | var6 ^ var7) ^ var6 ^ -1926120123, (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ 966541025);
               case -513315579:
                  var3++;
                  continue label37;
               case -440337844:
                  return var3;
               case -13480015:
                  var5 ^= var6 ^ 629461997;
                  var6 = (var4 | var8) ^ 889707378;
                  break;
               case 1133232846:
                  var5 ^= var6 ^ 541676110;
                  var6 = (var4 | var8) ^ 882432242;
                  break;
               case 1363914492:
                  var5 ^= var6 ^ 1313327747;
                  var6 = (var4 | var8) ^ 131317523;
                  break;
               case 1743981498:
                  var5 ^= var6 ^ 457047877;
                  var6 = (var4 | var8) ^ 509691179;
            }
         }
      }
   }

   public AutoSellModule() {
      int var3 = -510350551;
      int var1 = y & -510350551 ^ A ^ -2088115038;
      int var2 = (var1 | var3) ^ -1508768364;
      super(
         HwellAddon.HWELLADDON_CUSTOM,
         "hwell-auto-sell",
         "Auto sell (SHIFT_CLICK batch hoặc PICKUP_ALL như shift+double-click)."
      );
      this.a = this.settings.getDefaultGroup();
      this.v = this.settings.createGroup("Safety");
      this.g = this.a
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("sell-method"))
                     .description(
                        "SHIFT_CLICK: batch QUICK_MOVE (như Glazed).\\"
                     ))
                  .defaultValue(com.hwell.hwelladdon.modules.AutoSellMove.SHIFT_CLICK))
               .build()
         );
      this.p = this.a
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("mode"))
                     .description(
                        "Whitelist: chỉ bán item trong list.\\"
                     ))
                  .defaultValue(com.hwell.hwelladdon.modules.DropFilter.Whitelist))
               .build()
         );
      this.l = this.a
         .add(
            ((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
                        .name("items"))
                     .description(
                        "Danh sách item cần bán (hoặc cấm bán nếu Blacklist)."
                     ))
                  .defaultValue(List.of(class_1802.field_8831)))
               .build()
         );
      this.n = this.a
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("stacks-per-tick"))
                     .description(
                        "Số stack xử lý mỗi tick.\\"
                     ))
                  .defaultValue(u((var2 | var3) ^ 1774372685, (var1 | var3) ^ (var2 | var3) ^ 42111650)))
               .range(1, u((var2 | var3) ^ 1774372674, (var1 | var3) ^ (var2 | var3) ^ 1112119501))
               .sliderRange(1, u((var2 | var3) ^ 1774372675, (var1 | var3) ^ (var2 | var3) ^ 2098108305))
               .build()
         );
      this.q = this.a
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("delay"))
                     .description("Ticks giữa các batch. 0 = bán liên tục."))
                  .defaultValue(0))
               .range(0, u((var2 | var3) ^ 1774372672, (var1 | var3) ^ (var2 | var3) ^ -1386139166))
               .sliderRange(0, u((var2 | var3) ^ 1774372673, (var1 | var3) ^ (var2 | var3) ^ 1684365570))
               .build()
         );
      this.e = this.a
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("open-delay"))
                     .description("Ticks chờ GUI mở sau khi gõ /sell."))
                  .defaultValue(u((var2 | var3) ^ 1774372678, (var1 | var3) ^ (var2 | var3) ^ 1089980341)))
               .range(1, u((var2 | var3) ^ 1774372679, (var1 | var3) ^ (var2 | var3) ^ -800840435))
               .sliderRange(1, u((var2 | var3) ^ 1774372676, (var1 | var3) ^ (var2 | var3) ^ 73696889))
               .build()
         );
      this.t = this.a
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                           .name("pickup-all-button"))
                        .description(
                           "Button cho PICKUP_ALL. Vanilla=0. Server custom có thể cần 1, 9..."
                        ))
                     .defaultValue(0))
                  .range(0, u((var2 | var3) ^ 1774372677, (var1 | var3) ^ (var2 | var3) ^ 1432365658))
                  .sliderRange(0, u((var2 | var3) ^ 1774372698, (var1 | var3) ^ (var2 | var3) ^ 597903930))
                  .visible(
                     () -> {
                        int var6 = -284864545;
                        int var5 = 265000477;
                        int var4 = -892509429;
                        int var1x = y & 265000477 ^ A ^ 984035286;
                        int var3x = 0;
                        int var2x = (var1x | var5) ^ -620639863;
                        var3x = (var1x | var5) ^ -1495957252;

                        int var10000;
                        label24:
                        while (true) {
                           switch (var3x) {
                              case -2084131926:
                                 var2x ^= var3x ^ 971006410;
                                 var3x = (var1x | var5) ^ 792006237;
                                 break;
                              case -1395606011:
                                 var2x ^= var3x ^ 385250405;
                                 var3x = (var1x | var5) ^ 184361609;
                                 break;
                              case -989399786:
                                 var10000 = -u(
                                       (var2x | var3x ^ var4) ^ var3x ^ -120627321, (var1x | var3x ^ var4) ^ (var2x | var3x ^ var4) ^ var3x ^ 2004549688
                                    )
                                    + u((var2x | var3x ^ var4) ^ var3x ^ -120627272, (var1x | var3x ^ var4) ^ (var2x | var3x ^ var4) ^ var3x ^ 1720248295);
                                 break label24;
                              case -523314750:
                                 var10000 = (
                                       u((var2x | var3x ^ var6) ^ var3x ^ -586714288, (var1x | var3x ^ var6) ^ (var2x | var3x ^ var6) ^ var3x ^ 802515981)
                                          ^ u(
                                             (var2x | var3x ^ var6) ^ var3x ^ -586714287, (var1x | var3x ^ var6) ^ (var2x | var3x ^ var6) ^ var3x ^ -1406704021
                                          )
                                    )
                                    + u((var2x | var3x ^ var6) ^ var3x ^ -586714286, (var1x | var3x ^ var6) ^ (var2x | var3x ^ var6) ^ var3x ^ -463070458);
                                 break label24;
                              case 1764644707:
                                 if (this.g.get() == com.hwell.hwelladdon.modules.AutoSellMove.PICKUP_ALL) {
                                    var3x = (var1x | var5) ^ 1279097909;
                                 } else {
                                    var3x = (var1x | var5) ^ 1663789466;
                                 }
                           }
                        }

                        var2x ^= -1277283059;
                        return (boolean)var10000;
                     }
                  ))
               .build()
         );
      this.o = this.a
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                           .name("pickup-all-sync-ticks"))
                        .description(
                           "Tick chờ server sync cursor sau PICKUP_ALL (mạng lag → 3-5)."
                        ))
                     .defaultValue(2))
                  .range(1, u((var2 | var3) ^ 1774372699, (var1 | var3) ^ (var2 | var3) ^ -918046978))
                  .sliderRange(1, 5)
                  .visible(
                     () -> {
                        int var6 = 2071673732;
                        int var5 = 1227745812;
                        int var4 = 1120470205;
                        int var1x = y & 1227745812 ^ A ^ -1451697091;
                        int var3x = 0;
                        int var2x = (var1x | var5) ^ -1972689883;
                        var3x = (var1x | var5) ^ 636970790;

                        int var10000;
                        label24:
                        while (true) {
                           switch (var3x) {
                              case -1378224342:
                                 var2x ^= var3x ^ 603352758;
                                 var3x = (var1x | var5) ^ 1422590164;
                                 break;
                              case 199552681:
                                 var10000 = u(
                                       (var2x | var3x ^ var4) ^ var3x ^ -1029871306, (var1x | var3x ^ var4) ^ (var2x | var3x ^ var4) ^ var3x ^ -944873301
                                    )
                                    - u((var2x | var3x ^ var4) ^ var3x ^ -1029871305, (var1x | var3x ^ var4) ^ (var2x | var3x ^ var4) ^ var3x ^ 1612154365)
                                    + u((var2x | var3x ^ var4) ^ var3x ^ -1029871312, (var1x | var3x ^ var4) ^ (var2x | var3x ^ var4) ^ var3x ^ 1047472550);
                                 break label24;
                              case 796906821:
                                 var2x ^= var3x ^ -1588572967;
                                 var3x = (var1x | var5) ^ 1836662765;
                                 break;
                              case 844550544:
                                 var10000 = u((var2x | var3x ^ var6) ^ var3x ^ -80783870, (var1x | var3x ^ var6) ^ (var2x | var3x ^ var6) ^ var3x ^ -194071241)
                                    ^ u((var2x | var3x ^ var6) ^ var3x ^ -80783859, (var1x | var3x ^ var6) ^ (var2x | var3x ^ var6) ^ var3x ^ -95501012)
                                    ^ u((var2x | var3x ^ var6) ^ var3x ^ -80783860, (var1x | var3x ^ var6) ^ (var2x | var3x ^ var6) ^ var3x ^ -1580980482);
                                 break label24;
                              case 2061011291:
                                 if (this.g.get() == com.hwell.hwelladdon.modules.AutoSellMove.PICKUP_ALL) {
                                    var3x = (var1x | var5) ^ 1884306232;
                                 } else {
                                    var3x = (var1x | var5) ^ -218752681;
                                 }
                           }
                        }

                        var2x ^= -1920048518;
                        return (boolean)var10000;
                     }
                  ))
               .build()
         );
      this.w = this.a
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("continuous"))
                     .description(
                        "Bật = chạy mãi (chỉ dừng khi hurt/totem/hết item/tắt tay).\\"
                     ))
                  .defaultValue(true))
               .build()
         );
      this.x = this.a
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                           .name("loop-count"))
                        .description("Số lần tối đa gõ /sell (dùng khi continuous OFF)."))
                     .defaultValue(u((var2 | var3) ^ 1774372696, (var1 | var3) ^ (var2 | var3) ^ -1013720225)))
                  .range(1, u((var2 | var3) ^ 1774372697, (var1 | var3) ^ (var2 | var3) ^ 903037253))
                  .sliderRange(1, u((var2 | var3) ^ 1774372702, (var1 | var3) ^ (var2 | var3) ^ -2066018808))
                  .noSlider()
                  .visible(
                     () -> {
                        int var6 = 634768843;
                        int var5 = 1925435256;
                        int var4 = 1950848339;
                        int var1x = y & 634768843 ^ A ^ -151724930;
                        int var3x = 0;
                        int var2x = (var1x | var6) ^ -109593297;
                        var3x = (var1x | var6) ^ 1882244817;

                        int var10000;
                        label23:
                        while (true) {
                           switch (var3x) {
                              case 535938744:
                                 var2x ^= var3x ^ 1807998326;
                                 var3x = (var1x | var6) ^ 2062150984;
                                 break;
                              case 1368545432:
                                 var10000 = u((var2x | var3x ^ var4) ^ var3x ^ 1719396779, (var1x | var3x ^ var4) ^ (var2x | var3x ^ var4) ^ var3x ^ -304446730)
                                    - u((var2x | var3x ^ var4) ^ var3x ^ 1719396776, (var1x | var3x ^ var4) ^ (var2x | var3x ^ var4) ^ var3x ^ 586333565)
                                    + u((var2x | var3x ^ var4) ^ var3x ^ 1719396777, (var1x | var3x ^ var4) ^ (var2x | var3x ^ var4) ^ var3x ^ -1568134173);
                                 break label23;
                              case 1395454586:
                                 var2x ^= var3x ^ 656337332;
                                 var3x = (var1x | var6) ^ 2087565155;
                                 break;
                              case 1461060275:
                                 var10000 = (
                                       u((var2x | var3x ^ var5) ^ var3x ^ 1627370383, (var1x | var3x ^ var5) ^ (var2x | var3x ^ var5) ^ var3x ^ 2081884834)
                                          ^ u((var2x | var3x ^ var5) ^ var3x ^ 1627370382, (var1x | var3x ^ var5) ^ (var2x | var3x ^ var5) ^ var3x ^ 2058155654)
                                    )
                                    + u((var2x | var3x ^ var5) ^ var3x ^ 1627370369, (var1x | var3x ^ var5) ^ (var2x | var3x ^ var5) ^ var3x ^ -167193505);
                                 break label23;
                              case 1573857578:
                                 if (!(Boolean)this.w.get()) {
                                    var3x = (var1x | var6) ^ 839788867;
                                 } else {
                                    var3x = (var1x | var6) ^ 2127764865;
                                 }
                           }
                        }

                        var2x ^= 153801947;
                        return (boolean)var10000;
                     }
                  ))
               .build()
         );
      this.c = this.a
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                           .name("idle-delay"))
                        .description(
                           "Ticks chờ khi không còn item (continuous mode)."
                        ))
                     .defaultValue(u((var2 | var3) ^ 1774372703, (var1 | var3) ^ (var2 | var3) ^ 1035456831)))
                  .range(1, u((var2 | var3) ^ 1774372700, (var1 | var3) ^ (var2 | var3) ^ -639321985))
                  .sliderRange(1, u((var2 | var3) ^ 1774372701, (var1 | var3) ^ (var2 | var3) ^ -1038602243))
                  .visible(this.w::get))
               .build()
         );
      this.m = this.v
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("turn-off-on-hurt"))
                     .description("Tắt khi bị đánh."))
                  .defaultValue(true))
               .build()
         );
      this.s = this.v
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("turn-off-on-totem-pop"))
                     .description("Tắt khi vỡ Totem."))
                  .defaultValue(true))
               .build()
         );
      this.h = this.v
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                           .name("turn-off-no-item"))
                        .description("Tắt khi hết item (khi continuous OFF)."))
                     .defaultValue(true))
                  .visible(
                     () -> {
                        int var6 = 78603634;
                        int var5 = -1058845687;
                        int var4 = 2087441133;
                        int var1x = y & 2087441133 ^ A ^ 364036442;
                        int var3x = 0;
                        int var2x = (var1x | var4) ^ 304588229;
                        var3x = (var1x | var4) ^ 2005531551;

                        int var10000;
                        label23:
                        while (true) {
                           switch (var3x) {
                              case -2006581152:
                                 if (!(Boolean)this.w.get()) {
                                    var3x = (var1x | var4) ^ 131932696;
                                 } else {
                                    var3x = (var1x | var4) ^ -601849671;
                                 }
                                 break;
                              case -1131897116:
                                 var10000 = -u((var2x | var3x ^ var5) ^ var3x ^ -747561524, (var1x | var3x ^ var5) ^ (var2x | var3x ^ var5) ^ var3x ^ 165655768)
                                    - u((var2x | var3x ^ var5) ^ var3x ^ -747561523, (var1x | var3x ^ var5) ^ (var2x | var3x ^ var5) ^ var3x ^ -186399427);
                                 break label23;
                              case -130885145:
                                 var2x ^= var3x ^ -730372032;
                                 var3x = (var1x | var4) ^ -2027205536;
                                 break;
                              case 600800070:
                                 var2x ^= var3x ^ 260754145;
                                 var3x = (var1x | var4) ^ 1130849563;
                                 break;
                              case 2026157983:
                                 var10000 = u((var2x | var3x ^ var6) ^ var3x ^ 389887154, (var1x | var3x ^ var6) ^ (var2x | var3x ^ var6) ^ var3x ^ -1145011591)
                                    - u((var2x | var3x ^ var6) ^ var3x ^ 389887153, (var1x | var3x ^ var6) ^ (var2x | var3x ^ var6) ^ var3x ^ -817273147)
                                    + u((var2x | var3x ^ var6) ^ var3x ^ 389887152, (var1x | var3x ^ var6) ^ (var2x | var3x ^ var6) ^ var3x ^ 1640540422);
                                 break label23;
                           }
                        }

                        var2x ^= -213164087;
                        return (boolean)var10000;
                     }
                  ))
               .build()
         );
      this.f = this.v
         .add(
            ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                        .name("sell-command"))
                     .description("Lệnh mở GUI bán."))
                  .defaultValue("/sell"))
               .build()
         );
      this.j = com.hwell.hwelladdon.modules.AutoSellState.SENDING_CMD;
      this.d = 0;
      this.r = 0;
      this.b = 0;
      this.u = false;
      this.i = false;
      this.k = 0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private boolean t() {
      int var10 = 1154412441;
      int var9 = 532225390;
      int var8 = 1458129318;
      int var7 = -1535547563;
      int var6 = -290744023;
      int var3 = y & -1535547563 ^ A ^ 1884257882;
      int var5 = 0;
      int var4 = (var3 | var7) ^ -2032653100;
      var5 = (var3 | var7) ^ 185028475;

      while (true) {
         switch (var5) {
            case -2087208710:
               var4 ^= var5 ^ 53710862;
               var5 = (var3 | var7) ^ 364485988;
               break;
            case -1518426076:
               if (this.mc.field_1724 == null) {
                  var5 = (var3 | var7) ^ 770596773;
               } else {
                  var5 = (var3 | var7) ^ 1408480864;
               }
               break;
            case -1145013701:
               return (boolean)(-u((var4 | var5 ^ var9) ^ var5 ^ -2052333203, (var3 | var5 ^ var9) ^ (var4 | var5 ^ var9) ^ var5 ^ -75736798)
                  - u((var4 | var5 ^ var9) ^ var5 ^ -2052333204, (var3 | var5 ^ var9) ^ (var4 | var5 ^ var9) ^ var5 ^ 522523531));
            case -41266881:
               var4 ^= var5 ^ -1205534181;
               var5 = (var3 | var7) ^ -458548957;
               break;
            case 1255341692:
               int var1 = (
                     u((var4 | var5 ^ var6) ^ var5 ^ 901479848, (var3 | var5 ^ var6) ^ (var4 | var5 ^ var6) ^ var5 ^ -44548625)
                        ^ u((var4 | var5 ^ var6) ^ var5 ^ 901479849, (var3 | var5 ^ var6) ^ (var4 | var5 ^ var6) ^ var5 ^ 2033701738)
                  )
                  - u((var4 | var5 ^ var6) ^ var5 ^ 901479854, (var3 | var5 ^ var6) ^ (var4 | var5 ^ var6) ^ var5 ^ -1993504328);

               label85:
               while (true) {
                  var5 = (var3 | var7) ^ 1134743754;

                  while (true) {
                     switch (var5) {
                        case -1917688774:
                           var4 ^= var5 ^ -947534727;
                           break;
                        case -1402882795:
                           var4 ^= var5 ^ -1861467999;
                        case -543655298:
                           var5 = (var3 | var7) ^ -1210252605;
                           continue;
                        case -1134891843:
                           var5 = (var3 | var7) ^ 1322151827;
                           continue;
                        case -958160706:
                           var4 ^= var5 ^ -1130549476;
                           var5 = (var3 | var7) ^ 1280251445;
                           continue;
                        case -524842804:
                           return (boolean)(-(
                              u((var4 | var5 ^ var10) ^ var5 ^ -690224351, (var3 | var5 ^ var10) ^ (var4 | var5 ^ var10) ^ var5 ^ -1533980247)
                                 - u((var4 | var5 ^ var10) ^ var5 ^ -690224350, (var3 | var5 ^ var10) ^ (var4 | var5 ^ var10) ^ var5 ^ 1932543519)
                           ));
                        case -499715734:
                           class_1799 var2 = this.mc.field_1724.method_31548().method_5438(var1);
                           if (!var2.method_7960()) {
                              var5 = (var3 | var7) ^ -987423101;
                           } else {
                              var5 = (var3 | var7) ^ 1932774601;
                           }

                           while (true) {
                              switch (var5) {
                                 case -881746362:
                                    if (this.k(var2.method_7909())) {
                                       var5 = (var3 | var7) ^ 1130237106;
                                    } else {
                                       var5 = (var3 | var7) ^ 1932774601;
                                    }
                                    break;
                                 case -582341738:
                                    var4 ^= var5 ^ -73537032;
                                    var5 = (var3 | var7) ^ -1637020742;
                                    break;
                                 case -316150803:
                                    var4 ^= var5 ^ -1069943239;
                                    var5 = (var3 | var7) ^ 1558825388;
                                    break;
                                 case -225431821:
                                    return (boolean)(u(
                                          (var4 | var5 ^ var8) ^ var5 ^ -2038876791, (var3 | var5 ^ var8) ^ (var4 | var5 ^ var8) ^ var5 ^ 1250980186
                                       )
                                       ^ u((var4 | var5 ^ var8) ^ var5 ^ -2038876792, (var3 | var5 ^ var8) ^ (var4 | var5 ^ var8) ^ var5 ^ -1490100192)
                                       ^ u((var4 | var5 ^ var8) ^ var5 ^ -2038876745, (var3 | var5 ^ var8) ^ (var4 | var5 ^ var8) ^ var5 ^ 1816553882));
                                 case 806677733:
                                    var1++;
                                    continue label85;
                                 case 1801255388:
                                    var5 = (var3 | var7) ^ 1695054105;
                              }
                           }
                        case -304400491:
                           var4 ^= var5 ^ -1317897639;
                           var5 = (var3 | var7) ^ -1003328912;
                           continue;
                        case -120753226:
                           var4 ^= var5 ^ -383381463;
                           break;
                        case 430237084:
                           switch (var4) {
                              case 833082723:
                                 var5 = (var3 | var7) ^ 1454675177;
                                 continue;
                              case 913155695:
                                 var5 = (var3 | var7) ^ 35148362;
                                 continue;
                              case 2146513264:
                              default:
                                 var5 = (var3 | var7) ^ 600540005;
                                 continue;
                           }
                        case 1783336239:
                           if (var1
                              < -(
                                 -u((var4 | var5 ^ -835523974) ^ var5 ^ 1302464116, (var3 | var5 ^ -835523974) ^ (var4 | var5 ^ -835523974) ^ var5 ^ 1449455798)
                              )) {
                              var5 = (var3 | var7) ^ 1754941409;
                           } else {
                              var5 = (var3 | var7) ^ 1910611233;
                           }
                        default:
                           continue;
                     }

                     var5 = (var3 | var7) ^ 304286690;
                  }
               }
         }
      }
   }
}
