package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import com.hwell.hwelladdon.HwellAddon;
import java.lang.invoke.MethodHandles;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1713;
import net.minecraft.class_1802;
import net.minecraft.class_304;
import net.minecraft.class_490;

public class AutoTotemBypassModule extends Module {
   public static final int r = StringDecrypt.c(MethodHandles.lookup().lookupClass(), t ^ 1634865647);
   private static final int a;
   private boolean b;
   private static final boolean c;
   private static final boolean d;
   private int e;
   private static final boolean f;
   private static final boolean g;
   private boolean h;
   private final ScheduledExecutorService i;
   private boolean j;
   private int k;
   private static final int[] s;
   private boolean l;
   private int m;
   private boolean n;
   private static final int o;
   private static final int p;
   private static final int q;
   private static final int t = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 1816813432);

   @EventHandler
   private void a(Pre var1) {
      int var5 = -1791025555;
      int var2 = r & -1791025555 ^ t ^ -738693939;
      int var4 = 0;
      int var3 = (var2 | var5) ^ 371891070;
      var4 = (var2 | var5) ^ -793969234;

      while (true) {
         switch (var4) {
            case -1132049528:
               var4 = (var2 | var5) ^ -1988367157;
               continue;
            case -558987067:
               var3 ^= var4 ^ -297451126;
               var4 = (var2 | var5) ^ -35328476;
               continue;
            case 261342017:
               if (this.b) {
                  var4 = (var2 | var5) ^ 1673098599;
                  continue;
               }
               break;
            case 584831179:
               return;
            case 1447350820:
               this.o();
               break;
            default:
               continue;
         }

         var4 = (var2 | var5) ^ 26326570;
      }
   }

   public void onActivate() {
      int var3 = 373795985;
      int var1 = r & 373795985 ^ t ^ -477184189;
      int var2 = (var1 | var3) ^ -58134842;
      HwellAddon.sendJoinMessage(this.mc.field_1724);
      this.l = (boolean)((
            B((var2 | var3) ^ -2131253239, (var1 | var3) ^ (var2 | var3) ^ -2029870661)
               ^ B((var2 | var3) ^ -2131253240, (var1 | var3) ^ (var2 | var3) ^ 1400214210)
         )
         + B((var2 | var3) ^ -2131253237, (var1 | var3) ^ (var2 | var3) ^ 163096813));
      this.j = (boolean)(B((var2 | var3) ^ -2131253238, (var1 | var3) ^ (var2 | var3) ^ 2082681954)
         - B((var2 | var3) ^ -2131253235, (var1 | var3) ^ (var2 | var3) ^ 1969245233)
         - B((var2 | var3) ^ -2131253236, (var1 | var3) ^ (var2 | var3) ^ -613718738));
      this.e = (
            B((var2 | var3) ^ -2131253233, (var1 | var3) ^ (var2 | var3) ^ -863627685)
               ^ B((var2 | var3) ^ -2131253234, (var1 | var3) ^ (var2 | var3) ^ -397824016)
         )
         + B((var2 | var3) ^ -2131253247, (var1 | var3) ^ (var2 | var3) ^ 28053944);
      this.b = (boolean)(B((var2 | var3) ^ -2131253248, (var1 | var3) ^ (var2 | var3) ^ 1849895130)
         ^ B((var2 | var3) ^ -2131253245, (var1 | var3) ^ (var2 | var3) ^ 1795660545)
         ^ B((var2 | var3) ^ -2131253246, (var1 | var3) ^ (var2 | var3) ^ 1183290530));
      this.k = (
            B((var2 | var3) ^ -2131253243, (var1 | var3) ^ (var2 | var3) ^ 870912680)
               ^ B((var2 | var3) ^ -2131253244, (var1 | var3) ^ (var2 | var3) ^ 742839263)
         )
         + B((var2 | var3) ^ -2131253241, (var1 | var3) ^ (var2 | var3) ^ -758240562);
      this.m = B((var2 | var3) ^ -2131253242, (var1 | var3) ^ (var2 | var3) ^ -1934097676)
            + B((var2 | var3) ^ -2131253223, (var1 | var3) ^ (var2 | var3) ^ -1440949539)
         ^ B((var2 | var3) ^ -2131253224, (var1 | var3) ^ (var2 | var3) ^ -1010966590);
      this.n = (boolean)(-(-0));
      this.h = this.m();
   }

   private int e(int var1) {
      int var7 = -128485753;
      int var6 = 1810135080;
      int var5 = -1190257916;
      int var2 = r & 1810135080 ^ t ^ 219652833;
      int var4 = 0;
      int var3 = (var2 | var6) ^ -1101688196;
      var4 = (var2 | var6) ^ -329780735;

      int var10000;
      label24:
      while (true) {
         switch (var4) {
            case -1816981841:
               if (var1
                  < (
                     B((var3 | var4 ^ var7) ^ var4 ^ -280594507, (var2 | var4 ^ var7) ^ (var3 | var4 ^ var7) ^ var4 ^ -577314296)
                        ^ B((var3 | var4 ^ var7) ^ var4 ^ -280594508, (var2 | var4 ^ var7) ^ (var3 | var4 ^ var7) ^ var4 ^ -1982326740)
                        ^ B((var3 | var4 ^ var7) ^ var4 ^ -280594509, (var2 | var4 ^ var7) ^ (var3 | var4 ^ var7) ^ var4 ^ -1898176494)
                  )) {
                  var4 = (var2 | var6) ^ 238427380;
               } else {
                  var4 = (var2 | var6) ^ -598717146;
               }
               break;
            case -1548439160:
               var3 ^= var4 ^ 2067449239;
               var4 = (var2 | var6) ^ 953312327;
               break;
            case -756391124:
               var10000 = var1
                  + B((var3 | var4 ^ var5) ^ var4 ^ 1041571366, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ 1380111232)
                  - B((var3 | var4 ^ var5) ^ var4 ^ 1041571365, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -132631939)
                  + B((var3 | var4 ^ var5) ^ var4 ^ 1041571364, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -497944538);
               break label24;
            case 1194760425:
               var10000 = var1;
               break label24;
            case 1909645402:
               var3 ^= var4 ^ -1453550523;
               var4 = (var2 | var6) ^ -1391550590;
         }
      }

      var3 ^= -488771022;
      return var10000;
   }

   private static int B(int var0, int var1) {
      int var4 = -2054068458;
      int var3 = t ^ 1642943280;
      int var2 = s[var0 ^ (var3 | var4) ^ 1788829869] ^ var1 ^ var0;
      var2 ^= (var3 | var4) ^ -39877071;
      var2 -= (var3 | var4) ^ -39910425;
      var2 ^= (var3 | var4) ^ -39883690;
      var2 ^= (var3 | var4) ^ -39863934;
      var2 ^= (var3 | var4) ^ -39877506;
      var2 += (var3 | var4) ^ -39894889;
      var2 += (var3 | var4) ^ -39883417;
      var2 += (var3 | var4) ^ -39859278;
      return var2 ^ (var3 | var4) ^ -39865363;
   }

   private void g() {
      int var1 = r & -2029403523 ^ t ^ 960950507;
      this.l = (boolean)(-(-1));
      this.i();
   }

   private void i() {
      int var1 = r & -531264670 ^ t ^ 75680412;
      int var2 = (var1 | -531264670) ^ 431604443;
      this.i
         .schedule(
            () -> {
               int var1x = r & -1684591286 ^ t ^ 1649479865;
               this.mc.execute(this::w);
            },
            (-2356804291400761096L << 32 >>> 32 ^ (long)var2 & 4294967295L | (-2356804291400761096L >>> 32 ^ (long)var2 & 4294967295L) << 32)
                  + (3587833574441613694L << 32 >>> 32 ^ (long)var2 & 4294967295L | (3587833574441613694L >>> 32 ^ (long)var2 & 4294967295L) << 32)
               ^ (-1494672313578332402L << 32 >>> 32 ^ (long)var2 & 4294967295L | (-1494672313578332402L >>> 32 ^ (long)var2 & 4294967295L) << 32),
            TimeUnit.MILLISECONDS
         );
      this.i
         .schedule(
            () -> {
               int var1x = r & 1548588865 ^ t ^ 487120290;
               this.mc.execute(this::y);
            },
            -(-(-1888031713539629714L << 32 >>> 32 ^ (long)var2 & 4294967295L | (-1888031713539629714L >>> 32 ^ (long)var2 & 4294967295L) << 32)),
            TimeUnit.MILLISECONDS
         );
   }

   private void k() {
      int var6 = -831662578;
      int var5 = -46173150;
      int var4 = -987057989;
      int var1 = r & -987057989 ^ t ^ 1697965608;
      int var3 = 0;
      int var2 = (var1 | var4) ^ -1145119123;
      var3 = (var1 | var4) ^ -973441946;

      while (true) {
         label41:
         while (true) {
            label39:
            while (true) {
               switch (var3) {
                  case -1286375052:
                     break label41;
                  case -1176486483:
                     var3 = (var1 | var4) ^ -156707254;
                     continue;
                  case -975527401:
                     var2 ^= var3 ^ 966794705;
                     break label39;
                  case -288877036:
                     var2 ^= var3 ^ 217039596;
                     break label41;
                  case 59797570:
                     switch (var2) {
                        case -989080207:
                        default:
                           var3 = (var1 | var4) ^ 943002344;
                           continue;
                        case 381158729:
                           var3 = (var1 | var4) ^ 321365739;
                           continue;
                        case 1179741842:
                           var3 = (var1 | var4) ^ -2095224518;
                           continue;
                     }
                  case 189228725:
                     this.e = (
                           B((var2 | var3 ^ var6) ^ var3 ^ 1530699736, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ 102287572)
                              ^ B((var2 | var3 ^ var6) ^ var3 ^ 1530699737, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ -233604880)
                        )
                        + B((var2 | var3 ^ var6) ^ var3 ^ 1530699738, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ -1814466309);
                     break;
                  case 940950681:
                     this.l = (boolean)(B((var2 | var3 ^ var5) ^ var3 ^ 1752055281, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -1319054261)
                           - B((var2 | var3 ^ var5) ^ var3 ^ 1752055282, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ 1019285004)
                        ^ B((var2 | var3 ^ var5) ^ var3 ^ 1752055283, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ 1361176910));
                     if (this.j) {
                        var3 = (var1 | var4) ^ 1141869906;
                        continue;
                     }
                     break;
                  case 1171418962:
                     return;
                  case 2094330769:
                     var3 = (var1 | var4) ^ -1203904595;
                     continue;
                  case 2129844677:
                     var2 ^= var3 ^ -510830072;
                     break label39;
                  default:
                     continue;
               }

               var3 = (var1 | var4) ^ 1320995211;
            }

            var3 = (var1 | var4) ^ -2126822546;
         }

         var3 = (var1 | var4) ^ -25182019;
      }
   }

   static {
      int var9 = 1030284605;
      int var8 = 629426950;
      int var7 = 0;
      int var6 = t ^ 2089844373;
      var7 = var8 ^ 491771004;

      while (true) {
         switch (var7) {
            case -578678024:
               int var2 = (var6 | var7 ^ -133801474) ^ var7 ^ -1363767560 ^ r;
               var6 ^= 1707796885;
               byte[] var0 = "\u001bçÓ ×¥ÃsC\u009b\u0085\u0085F`\u0019\u001e\u0085lù\u001aO09ÜÀö\u0002/o«ª\u0015Ø$TÇß#aÍQ;d³`?\u009a4w\u0005Kã\fÚUöä¤«¢\u0018º\u009c\n\u000eWöõ-Ï£Y\u0081ó\"Ø0c£Û)Î\u0019%\r\u000eÈYù\u0003\u0012Ü´yÀd\u0010Cù\u008fö\u0003åø6cCyqá¦ß=AdXù;\fIÀ%¯î0)Ñ_\u0098,x¢v__÷©¸y>¸ò0d\u0001p½$@'\u0090=\u00adÅÓW¿\\\u0015\u009dç\f³÷íÌÏtyóz°\u0083\u0099\u0001*º¥\u008a\u0091e\u001d\u0011lIñ~EõØ\u0018\u0011½\u0087\u0014°\u0004\u00190mñj\u009aN\u0001ëÆÔfÈP<\u0097ª]ËzÑL\u009e\u0092\u0015½®XG$GÕ\u0093\u008eP'ö[¶\n}h\n©?a\u008aïóÉa\u001a\u0015d©\u0087æ_\u0097ù=Ø\u0098\u0002kEÉ\u0099SMiàvh)ºc\u0097%§f%mFÏGûC46ÿÔ¡Á*\u0018¥\u0003&m@£«Ì¹3kE`\u0011Ù?U\u001cË_¡w/Ûû¦:çÅ\u0090\u0090É>¸ÒNr\u0093ëô\u0097½Õ¥VO\u008ce¥n@;Ç~035@\f\u008b\u0088\u008e6N\u0007¥kÿ\u009b{\f6\u0084ñÁ\u00952f ¦§Q½\u001b]²ÜÃ§'cÊõ*8Y\t\u0087\u00ad×\u00997ÿG@\u0019¹\u0084Ìm\u0098Ã\u0010¦¾Ç\u001aá\u0003\u009eÇ\u0098\t\u0088'©ëd\u0018§% \tõ\u0097öî[\u008eK\u008e¸°¨Ü\u008b\u0086/\u008e*_\u009e\t\u008e²¹p/à)Ë÷\u0090\u001c\u0014Ñ_áx\u009b\u000fÜNqµ>D\u0013ðÆ\u0094{»ò)?\u009b\u007f0oC¢íVÌð\u0017ÂT·U1ÑÍ\u0088\u0011\bª%¤\fåõÜ¢\u009a¯?7î\u00008Tþ^ÌwÏ7\u000b@È!vFQ\n\u008bLU¶ÂB/<È5çÓê3éiAçØ0½Q¥7_D\u0017¿\u009cÆ\tÙaÅÜ8\u009cÆ\u001ak>Ò\u0019ê~#öÀ\u008b-\u00887·ª\u0080þÞ\\\u0092Ðx±ç[ ÉUúS;Ë\u009c¿6)Ë\u0014w\u0010¥\r\u0001\u009aêÐÇùC\t.®ÿ\u009f&è9A¸´\u0086\u0010±\u001a\u008c¤/\u0089Ùeïf\nÀÍu\u0012ò\u009fY Që"
                  .getBytes("ISO-8859-1");
               var6 ^= 575632531;
               int var1 = var0.length / 4;
               var7 = var8 ^ 872591720;

               while (true) {
                  switch (var7) {
                     case -1699346688:
                        var6 ^= var7 ^ 834998716;
                        var7 = var8 ^ 60809675;
                        break;
                     case 294058606:
                        var6 ^= var7 ^ 2140565567;
                        var7 = var8 ^ 6863009;
                        break;
                     case 636285863:
                        s = new int[var1];
                        var7 = var8 ^ -1087222778;
                        break;
                     case 639347405:
                        byte var3 = 0;
                        var7 = var8 ^ -223587522;

                        while (true) {
                           switch (var7) {
                              case -1915163342:
                                 int var4 = 0;

                                 label71:
                                 while (true) {
                                    var6 ^= -1536977286;
                                    int var5 = (var0[var3] & ((var6 | var8) ^ 764272552)) << ((var6 | var8) ^ 764272463)
                                       | (var0[var3 + 1] & ((var6 | var8) ^ 764272552)) << ((var6 | var8) ^ 764272455)
                                       | (var0[var3 + 2] & ((var6 | var8) ^ 764272552)) << ((var6 | var8) ^ 764272479)
                                       | var0[var3 + 3] & ((var6 | var8) ^ 764272552);
                                    var7 = var8 ^ 1525682305;

                                    while (true) {
                                       switch (var7) {
                                          case -923416018:
                                             var6 ^= var7 ^ 1308124277;
                                             var7 = var8 ^ var9;
                                             break;
                                          case 214517722:
                                             var6 ^= var7 ^ -655597308;
                                             var7 = var8 ^ 1280180638;
                                             break;
                                          case 418164283:
                                             q = B((var6 | var7 ^ var9) ^ var7 ^ -1576319452, var7 ^ var9 ^ (var6 | var7 ^ var9) ^ var7 ^ -82022801);
                                             p = B((var6 | var7 ^ var9) ^ var7 ^ -1576319453, var7 ^ var9 ^ (var6 | var7 ^ var9) ^ var7 ^ -1109737707);
                                             o = B((var6 | var7 ^ var9) ^ var7 ^ -1576319454, var7 ^ var9 ^ (var6 | var7 ^ var9) ^ var7 ^ -513414076);
                                             g = (boolean)B((var6 | var7 ^ var9) ^ var7 ^ -1576319455, var7 ^ var9 ^ (var6 | var7 ^ var9) ^ var7 ^ 1332697752);
                                             f = (boolean)B((var6 | var7 ^ var9) ^ var7 ^ -1576319456, var7 ^ var9 ^ (var6 | var7 ^ var9) ^ var7 ^ -600138919);
                                             d = (boolean)B((var6 | var7 ^ var9) ^ var7 ^ -1576319457, var7 ^ var9 ^ (var6 | var7 ^ var9) ^ var7 ^ 870923847);
                                             c = (boolean)B((var6 | var7 ^ var9) ^ var7 ^ -1576319458, var7 ^ var9 ^ (var6 | var7 ^ var9) ^ var7 ^ 552668180);
                                             a = B((var6 | var7 ^ var9) ^ var7 ^ -1576319459, var7 ^ var9 ^ (var6 | var7 ^ var9) ^ var7 ^ 205762405);
                                             return;
                                          case 1604449535:
                                             var5 ^= var2;
                                             s[var4] = var5;
                                             var7 = var8 ^ 692915420;
                                             break;
                                          case 1774865048:
                                             var3 += 4;
                                             if (++var4 < var1) {
                                                continue label71;
                                             }

                                             var7 = var8 ^ -311328472;
                                             break;
                                          case 2138332039:
                                             var6 ^= var7 ^ 254995235;
                                             var7 = var8 ^ 2049294329;
                                       }
                                    }
                                 }
                              case -914413357:
                                 var6 ^= var7 ^ 683994966;
                                 break;
                              case -619620185:
                                 switch (var6) {
                                    case 1099321347:
                                    default:
                                       var7 = var8 ^ 1629613416;
                                       continue;
                                    case 1817281960:
                                       var7 = var8 ^ -319069227;
                                       continue;
                                    case 2047435136:
                                       var7 = var8 ^ 872780867;
                                       continue;
                                 }
                              case 293723973:
                                 var6 ^= var7 ^ 2118556061;
                              case -685238216:
                                 var7 = var8 ^ -23784543;
                                 continue;
                              case 1151706734:
                                 var6 ^= var7 ^ -816461552;
                                 break;
                              case 1829812463:
                                 var7 = var8 ^ -1470323148;
                              default:
                                 continue;
                           }

                           var7 = var8 ^ 1217721321;
                        }
                  }
               }
            case 691109585:
               var6 ^= var7 ^ -1545219480;
               var7 = var8 ^ -133801474;
               break;
            case 952868730:
               var7 = var8 ^ 213202391;
         }
      }
   }

   private boolean m() {
      int var6 = -242613716;
      int var5 = 950577783;
      int var4 = 1054770136;
      int var1 = r & 1054770136 ^ t ^ -798413289;
      int var3 = 0;
      int var2 = (var1 | var4) ^ -675423656;
      var3 = (var1 | var4) ^ 1109773932;

      int var10000;
      label56:
      while (true) {
         label50:
         while (true) {
            switch (var3) {
               case -1124387436:
                  if (this.mc.field_1724 != null) {
                     var3 = (var1 | var4) ^ -1448771685;
                     continue;
                  }
                  break label50;
               case -977074348:
                  var2 ^= var3 ^ 130962346;
                  break;
               case -816545292:
                  var10000 = -B((var2 | var3 ^ var6) ^ var3 ^ 663373297, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ 445267201)
                     + B((var2 | var3 ^ var6) ^ var3 ^ 663373296, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ -522172774);
                  break label56;
               case -256776356:
                  var2 ^= var3 ^ 1838768505;
               case 1904539324:
                  var3 = (var1 | var4) ^ -1671639206;
                  continue;
               case 108407215:
                  var10000 = (
                        B((var2 | var3 ^ var5) ^ var3 ^ -290919001, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ 1676390932)
                           ^ B((var2 | var3 ^ var5) ^ var3 ^ -290919000, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -357405957)
                     )
                     - B((var2 | var3 ^ var5) ^ var3 ^ -290918999, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -19114099);
                  break label56;
               case 323565132:
                  var2 ^= var3 ^ 1509479609;
                  var3 = (var1 | var4) ^ -123153833;
                  continue;
               case 931674662:
                  var2 ^= var3 ^ 2100943059;
                  break;
               case 1091019268:
                  if (this.mc.field_1724.method_6079().method_31574(class_1802.field_8288)) {
                     var3 = (var1 | var4) ^ -308818508;
                     continue;
                  }
                  break label50;
               case 1300051755:
                  var3 = (var1 | var4) ^ 831158796;
                  continue;
               case 1467712611:
                  var3 = (var1 | var4) ^ -1076274692;
                  continue;
               case 1652700322:
                  switch (var2) {
                     case -1941787568:
                     default:
                        var3 = (var1 | var4) ^ 242162852;
                        continue;
                     case 694362528:
                        var3 = (var1 | var4) ^ -917061154;
                        continue;
                     case 825098952:
                        var3 = (var1 | var4) ^ 991820972;
                  }
               default:
                  continue;
            }

            var3 = (var1 | var4) ^ -1281110829;
         }

         var3 = (var1 | var4) ^ -1889923772;
      }

      var2 ^= -1499060704;
      return (boolean)var10000;
   }

   public String getInfoString() {
      int var4 = -435977446;
      int var1 = r & -435977446 ^ t ^ -2081799662;
      int var3 = 0;
      int var2 = (var1 | var4) ^ -152374650;
      var3 = (var1 | var4) ^ 243170893;

      String var10000;
      label21:
      while (true) {
         switch (var3) {
            case -244979406:
               if (this.m()) {
                  var3 = (var1 | var4) ^ -1048421281;
               } else {
                  var3 = (var1 | var4) ^ 223747388;
               }
               break;
            case -243753922:
               var10000 = "Có Totem";
               break label21;
            case -229799357:
               var2 ^= var3 ^ -1135823312;
               var3 = (var1 | var4) ^ -2063739569;
               break;
            case 1050266400:
               var2 ^= var3 ^ 1889072979;
               var3 = (var1 | var4) ^ 241371969;
               break;
            case 2078687792:
               var10000 = "Thiếu Totem";
               break label21;
         }
      }

      var2 ^= 1368278492;
      return var10000;
   }

   public AutoTotemBypassModule() {
      int var1 = r & -1701567425 ^ t ^ -1521796124;
      super(
         HwellAddon.HWELLADDON_CUSTOM,
         "Hwell auto totem bypass",
         "Tự động đưa Totem vào tay phụ và bổ sung một ô hotbar khi có thể."
      );
      this.i = Executors.newSingleThreadScheduledExecutor(
         var0 -> {
            int var4 = 1744604081;
            int var2 = r & 1744604081 ^ t ^ 1590774844;
            int var3 = (var2 | var4) ^ 969488180;
            Thread var1x = new Thread(var0, "hwell-auto-totem");
            var1x.setDaemon(
               (boolean)(B((var3 | var4) ^ -385898404, (var2 | var4) ^ (var3 | var4) ^ -934592728)
                     + B((var3 | var4) ^ -385898401, (var2 | var4) ^ (var3 | var4) ^ 1868265523)
                  ^ B((var3 | var4) ^ -385898402, (var2 | var4) ^ (var3 | var4) ^ -1019729789))
            );
            return var1x;
         }
      );
   }

   private void o() {
      int var5 = 1995201142;
      int var4 = -406313713;
      int var1 = r & 1995201142 ^ t ^ -71885393;
      int var3 = 0;
      int var2 = (var1 | var5) ^ -1967452814;
      var3 = (var1 | var5) ^ 883759679;

      while (true) {
         switch (var3) {
            case -1859879047:
               this.mc
                  .field_1690
                  .field_1894
                  .method_23481(
                     (boolean)(B((var2 | var3 ^ var4) ^ var3 ^ 1910146769, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ -2131669402)
                        - B((var2 | var3 ^ var4) ^ var3 ^ 1910146768, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ -1010695548)
                        - B((var2 | var3 ^ var4) ^ var3 ^ 1910146771, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 1713496445))
                  );
               this.mc
                  .field_1690
                  .field_1881
                  .method_23481(
                     (boolean)(B((var2 | var3 ^ var4) ^ var3 ^ 1910146770, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 764876665)
                           + B((var2 | var3 ^ var4) ^ var3 ^ 1910146765, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 1011806791)
                        ^ B((var2 | var3 ^ var4) ^ var3 ^ 1910146764, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 837545434))
                  );
               this.mc
                  .field_1690
                  .field_1913
                  .method_23481(
                     (boolean)(B((var2 | var3 ^ var4) ^ var3 ^ 1910146767, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ -933560039)
                        + B((var2 | var3 ^ var4) ^ var3 ^ 1910146766, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 748303452)
                        + B((var2 | var3 ^ var4) ^ var3 ^ 1910146761, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 737819032))
                  );
               this.mc
                  .field_1690
                  .field_1849
                  .method_23481(
                     (boolean)(B((var2 | var3 ^ var4) ^ var3 ^ 1910146760, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ -1858468251)
                        + B((var2 | var3 ^ var4) ^ var3 ^ 1910146763, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 1865224422)
                        - B((var2 | var3 ^ var4) ^ var3 ^ 1910146762, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 1377880272))
                  );
               this.mc
                  .field_1690
                  .field_1903
                  .method_23481(
                     (boolean)(-B((var2 | var3 ^ var4) ^ var3 ^ 1910146757, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ -140513891)
                        - B((var2 | var3 ^ var4) ^ var3 ^ 1910146756, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ -2051685977))
                  );
               this.mc.field_1690.field_1867.method_23481((boolean)(-(-0)));
               return;
            case -1019133495:
               if (this.mc.field_1690 == null) {
                  var3 = (var1 | var5) ^ -1834237962;
               } else {
                  var3 = (var1 | var5) ^ 281735954;
               }
               break;
            case -416896796:
               var2 ^= var3 ^ -1648147884;
               var3 = (var1 | var5) ^ 1724392591;
               break;
            case -66808061:
               return;
            case 1699210240:
               var2 ^= var3 ^ 331271311;
               var3 = (var1 | var5) ^ 199806197;
         }
      }
   }

   private boolean p() {
      int var7 = -1540955629;
      int var6 = -1814401837;
      int var5 = 1402341846;
      int var4 = 801824266;
      int var1 = r & 801824266 ^ t ^ -1009853096;
      int var3 = 0;
      int var2 = (var1 | var4) ^ 1263704438;
      var3 = (var1 | var4) ^ 39208661;

      while (true) {
         switch (var3) {
            case -1947452391:
               return (boolean)((
                     B((var2 | var3 ^ var7) ^ var3 ^ -214514273, (var1 | var3 ^ var7) ^ (var2 | var3 ^ var7) ^ var3 ^ 695041072)
                        ^ B((var2 | var3 ^ var7) ^ var3 ^ -214514274, (var1 | var3 ^ var7) ^ (var2 | var3 ^ var7) ^ var3 ^ 262686008)
                  )
                  + B((var2 | var3 ^ var7) ^ var3 ^ -214514279, (var1 | var3 ^ var7) ^ (var2 | var3 ^ var7) ^ var3 ^ -2094381428));
            case -1872362196:
               var2 ^= var3 ^ -984357079;
               var3 = (var1 | var4) ^ 1947460390;
               continue;
            case -1139756327:
               return (boolean)(-(
                  B((var2 | var3 ^ var6) ^ var3 ^ 1155156523, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ -1872996737)
                     ^ B((var2 | var3 ^ var6) ^ var3 ^ 1155156564, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ 293545822)
               ));
            case -1101938606:
               var2 ^= var3 ^ 436741177;
               break;
            case -1014785551:
               if (this.mc.field_1724.field_7512 != this.mc.field_1724.field_7498) {
                  var3 = (var1 | var4) ^ 5349302;
               } else {
                  var3 = (var1 | var4) ^ -154614663;
               }
               continue;
            case -919775102:
               var3 = (var1 | var4) ^ -2086467357;
               continue;
            case -503633081:
               var2 ^= var3 ^ -774307757;
               var3 = (var1 | var4) ^ 1014777550;
               continue;
            case -39216662:
               if (this.mc.field_1724 == null) {
                  var3 = (var1 | var4) ^ 1872353811;
               } else {
                  var3 = (var1 | var4) ^ 503641208;
               }
               continue;
            case 154606406:
               var2 ^= var3 ^ -877607636;
               var3 = (var1 | var4) ^ 1139764710;
               continue;
            case 341986666:
               switch (var2) {
                  case -2070975139:
                     var3 = (var1 | var4) ^ 1101930349;
                     continue;
                  case -309419408:
                     var3 = (var1 | var4) ^ -553960925;
                     continue;
                  case 2115977611:
                  default:
                     var3 = (var1 | var4) ^ -1189300917;
                     continue;
               }
            case 553968924:
               var2 ^= var3 ^ -1393505444;
            case -5357431:
               var3 = (var1 | var4) ^ -341994923;
               continue;
            case 1189309044:
               var2 ^= var3 ^ -1870616587;
               break;
            case 2086459356:
               return (boolean)(-(
                  B((var2 | var3 ^ var5) ^ var3 ^ -998109395, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ 94296097)
                     + B((var2 | var3 ^ var5) ^ var3 ^ -998109394, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ 260477644)
               ));
            default:
               continue;
         }

         var3 = (var1 | var4) ^ 919766973;
      }
   }

   public void onDeactivate() {
      int var7 = -114350142;
      int var6 = -939572831;
      int var5 = -1009997568;
      int var4 = -954562286;
      int var1 = r & -954562286 ^ t ^ -891045751;
      int var3 = 0;
      int var2 = (var1 | var4) ^ 1056354070;
      var3 = (var1 | var4) ^ -671144123;

      while (true) {
         label46:
         while (true) {
            switch (var3) {
               case -2013811660:
                  var3 = (var1 | var4) ^ -522165683;
                  continue;
               case -1956425204:
                  var2 ^= var3 ^ -1150870563;
                  var3 = (var1 | var4) ^ -741552156;
                  continue;
               case -1703385754:
                  this.mc.execute(() -> {
                     int var4x = 328693258;
                     int var1x = r & 328693258 ^ t ^ -1010840771;
                     int var3x = 0;
                     int var2x = (var1x | var4x) ^ 1251367524;
                     var3x = (var1x | var4x) ^ -1687378946;

                     while (true) {
                        switch (var3x) {
                           case -2110109131:
                              var3x = (var1x | var4x) ^ 647863533;
                              continue;
                           case -1785115696:
                              return;
                           case -704680639:
                              this.mc.field_1724.method_7346();
                              break;
                           case -45980745:
                              if (this.mc.field_1755 instanceof class_490) {
                                 var3x = (var1x | var4x) ^ -1481627519;
                                 continue;
                              }
                              break;
                           case 616730577:
                              var2x ^= var3x ^ -1093728195;
                              var3x = (var1x | var4x) ^ 1313256586;
                              continue;
                           case 1085496484:
                              if (this.mc.field_1724 != null) {
                                 var3x = (var1x | var4x) ^ 1508226415;
                                 continue;
                              }
                              break;
                           case 2087704539:
                              var3x = (var1x | var4x) ^ 237015579;
                           default:
                              continue;
                        }

                        var3x = (var1x | var4x) ^ -14847861;
                     }
                  });
                  break;
               case -898730782:
                  var3 = (var1 | var4) ^ 1298303632;
                  continue;
               case 15059123:
                  this.l = (boolean)(B((var2 | var3 ^ var6) ^ var3 ^ 2015037170, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ 1385728110)
                     + B((var2 | var3 ^ var6) ^ var3 ^ 2015037169, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ 249755750)
                     + B((var2 | var3 ^ var6) ^ var3 ^ 2015037168, (var1 | var3 ^ var6) ^ (var2 | var3 ^ var6) ^ var3 ^ 2056839329));
                  if (this.b) {
                     var3 = (var1 | var4) ^ -1505423884;
                     continue;
                  }
                  break label46;
               case 81141778:
                  this.b = (boolean)(-(
                     B((var2 | var3 ^ var5) ^ var3 ^ 1277996695, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -350940773)
                        ^ B((var2 | var3 ^ var5) ^ var3 ^ 1277996694, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -166681646)
                  ));
                  this.e = -(
                     B((var2 | var3 ^ var5) ^ var3 ^ 1277996693, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -167660608)
                        + B((var2 | var3 ^ var5) ^ var3 ^ 1277996692, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ 201590227)
                  );
                  if (this.j) {
                     var3 = (var1 | var4) ^ 1357726658;
                     continue;
                  }
                  break;
               case 150096156:
                  this.r();
                  break label46;
               case 939167163:
                  if (this.mc.field_1755 instanceof class_490) {
                     var3 = (var1 | var4) ^ 494181140;
                     continue;
                  }
                  break;
               case 1043705552:
                  this.j = (boolean)(B((var2 | var3 ^ var7) ^ var3 ^ 2114937593, (var1 | var3 ^ var7) ^ (var2 | var3 ^ var7) ^ var3 ^ -205365102)
                     + B((var2 | var3 ^ var7) ^ var3 ^ 2114937592, (var1 | var3 ^ var7) ^ (var2 | var3 ^ var7) ^ var3 ^ 452422506)
                     - B((var2 | var3 ^ var7) ^ var3 ^ 2114937595, (var1 | var3 ^ var7) ^ (var2 | var3 ^ var7) ^ var3 ^ -1015042496));
                  return;
               case 1902109186:
                  var3 = (var1 | var4) ^ -538401046;
                  continue;
               case 2067076342:
                  var2 ^= var3 ^ 1945591638;
                  var3 = (var1 | var4) ^ -382779098;
               default:
                  continue;
            }

            var3 = (var1 | var4) ^ -1406141696;
         }

         var3 = (var1 | var4) ^ 1551482362;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void r() {
      int var5 = 615859959;
      int var2 = r & 615859959 ^ t ^ -1563178446;
      int var4 = 0;
      int var3 = (var2 | var5) ^ 603112689;
      var4 = (var2 | var5) ^ -1571131352;

      while (true) {
         label36:
         while (true) {
            switch (var4) {
               case -1214294828:
                  try {
                     class_304.method_1424();
                  } catch (Throwable var8) {
                     boolean var11 = false;
                     break;
                  }

                  var3 ^= -953337210;
                  break label36;
               case 485469911:
                  try {
                     var4 = (var2 | var5) ^ -326503037;
                     continue;
                  } catch (Throwable var7) {
                     boolean var10 = false;
                     break;
                  }
               case 1112601408:
                  var3 ^= var4 ^ -76308662;
                  var4 = (var2 | var5) ^ -1029745854;
                  continue;
               case 1379675004:
                  try {
                     var3 ^= var4 ^ 1973458722;
                     var4 = (var2 | var5) ^ 153782827;
                     continue;
                  } catch (Throwable var6) {
                     boolean var10001 = false;
                     break;
                  }
               case 2083163581:
                  return;
               default:
                  continue;
            }

            var3 = (var2 | var5) ^ -1019002327;
            break;
         }

         var4 = (var2 | var5) ^ -52089409;
      }
   }

   private int s() {
      int var6 = -268292817;
      int var5 = -305604195;
      int var2 = r & -268292817 ^ t ^ 4507833;
      int var4 = 0;
      int var3 = (var2 | var6) ^ 121854074;
      int var1 = B((var3 | var6) ^ 1761011727, (var2 | var6) ^ (var3 | var6) ^ 1306700865)
            + B((var3 | var6) ^ 1761011726, (var2 | var6) ^ (var3 | var6) ^ 1540658409)
         ^ B((var3 | var6) ^ 1761011721, (var2 | var6) ^ (var3 | var6) ^ -933891747);

      label37:
      while (true) {
         var4 = (var2 | var6) ^ 1208599510;

         while (true) {
            switch (var4) {
               case -1329693655:
                  var3 ^= var4 ^ 1760647556;
                  var4 = (var2 | var6) ^ 1136099546;
                  break;
               case -1157611739:
                  if (var1
                     < -(-B((var3 | var4 ^ 1258426890) ^ var4 ^ -608446547, (var2 | var4 ^ 1258426890) ^ (var3 | var4 ^ 1258426890) ^ var4 ^ -1798964611))) {
                     var4 = (var2 | var6) ^ 811842284;
                  } else {
                     var4 = (var2 | var6) ^ -1191354147;
                  }
                  break;
               case -925629165:
                  var3 ^= var4 ^ -2054061944;
                  var4 = (var2 | var6) ^ -852961447;
                  break;
               case -774558071:
                  var3 ^= var4 ^ -672410950;
                  var4 = (var2 | var6) ^ -1946168115;
                  break;
               case 321529006:
                  var3 ^= var4 ^ -2044689256;
                  var4 = (var2 | var6) ^ -1674471407;
                  break;
               case 499840178:
                  return B((var3 | var4 ^ var5) ^ var4 ^ 1936264825, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ 286365540)
                     ^ B((var3 | var4 ^ var5) ^ var4 ^ 1936264824, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -131553655)
                     ^ B((var3 | var4 ^ var5) ^ var4 ^ 1936264823, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -871244488);
               case 899639462:
                  if (this.mc.field_1724.method_31548().method_5438(var1).method_31574(class_1802.field_8288)) {
                     var4 = (var2 | var6) ^ 694325622;
                  } else {
                     var4 = (var2 | var6) ^ -341992623;
                  }
                  break;
               case 1078648610:
                  var3 ^= var4 ^ -565133237;
                  var4 = (var2 | var6) ^ -444773555;
                  break;
               case 1686513646:
                  var1++;
                  continue label37;
               case 1934125874:
                  return var1;
            }
         }
      }
   }

   private int u() {
      int var5 = 1877844738;
      int var4 = -1605624147;
      int var1 = r & 1877844738 ^ t ^ 541998026;
      int var3 = 0;
      int var2 = (var1 | var5) ^ 7592109;
      var3 = (var1 | var5) ^ 792266133;

      while (true) {
         switch (var3) {
            case -2036254140:
               switch (var2) {
                  case 554022777:
                     var3 = (var1 | var5) ^ 421447625;
                     continue;
                  case 739252048:
                     var3 = (var1 | var5) ^ 1404388394;
                     continue;
                  case 2140026634:
                  default:
                     var3 = (var1 | var5) ^ -177820417;
                     continue;
               }
            case -1969536168:
               var2 ^= var3 ^ -1800834498;
               break;
            case -1391840404:
               var3 = (var1 | var5) ^ 1046002786;
               continue;
            case -811483729:
               return B((var2 | var3 ^ var4) ^ var3 ^ 659308826, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 2137289728)
                  + B((var2 | var3 ^ var4) ^ var3 ^ 659308827, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ -841638889)
                  + B((var2 | var3 ^ var4) ^ var3 ^ 659308824, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 742575821);
            case -616130018:
               var2 ^= var3 ^ -569551091;
               var3 = (var1 | var5) ^ -1336126968;
               continue;
            case 742960013:
               var2 ^= var3 ^ 327928721;
            case 2010657869:
               var3 = (var1 | var5) ^ -111356445;
               continue;
            case 1101353925:
               return this.mc.field_1724.field_7512.field_7763;
            case 1355082290:
               if (this.mc.field_1724 == null) {
                  var3 = (var1 | var5) ^ -1531218503;
               } else {
                  var3 = (var1 | var5) ^ 136698858;
               }
               continue;
            case 1726163054:
               var2 ^= var3 ^ 1210344436;
               break;
            default:
               continue;
         }

         var3 = (var1 | var5) ^ -755508021;
      }
   }

   private void v() {
      int var3 = 404968767;
      int var1 = r & 404968767 ^ t ^ 1551426137;
      int var2 = (var1 | var3) ^ -1930242475;
      this.l = (boolean)(B((var2 | var3) ^ 1333489874, (var1 | var3) ^ (var2 | var3) ^ -1486386971)
         ^ B((var2 | var3) ^ 1333489901, (var1 | var3) ^ (var2 | var3) ^ -1256100120)
         ^ B((var2 | var3) ^ 1333489900, (var1 | var3) ^ (var2 | var3) ^ -2086572637));
      this.b = (boolean)(-B((var2 | var3) ^ 1333489903, (var1 | var3) ^ (var2 | var3) ^ -1022973737)
         ^ B((var2 | var3) ^ 1333489902, (var1 | var3) ^ (var2 | var3) ^ -1406701351));
      this.k = (
            B((var2 | var3) ^ 1333489897, (var1 | var3) ^ (var2 | var3) ^ 1234155447)
               ^ B((var2 | var3) ^ 1333489896, (var1 | var3) ^ (var2 | var3) ^ -628665258)
         )
         + B((var2 | var3) ^ 1333489899, (var1 | var3) ^ (var2 | var3) ^ 764176182);
      this.n = (boolean)(B((var2 | var3) ^ 1333489898, (var1 | var3) ^ (var2 | var3) ^ 1571420955)
            + B((var2 | var3) ^ 1333489893, (var1 | var3) ^ (var2 | var3) ^ 79949409)
         ^ B((var2 | var3) ^ 1333489892, (var1 | var3) ^ (var2 | var3) ^ -175181958));
      this.m = B((var2 | var3) ^ 1333489895, (var1 | var3) ^ (var2 | var3) ^ 1851076079)
         - B((var2 | var3) ^ 1333489894, (var1 | var3) ^ (var2 | var3) ^ 1856640980)
         - B((var2 | var3) ^ 1333489889, (var1 | var3) ^ (var2 | var3) ^ -1076512584);
      this.o();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void w() {
      int var6 = -1617194068;
      int var5 = 106495958;
      int var2 = r & -1617194068 ^ t ^ 270659883;
      int var4 = 0;
      int var3 = (var2 | var6) ^ -721381333;
      var4 = (var2 | var6) ^ -659050976;

      label103: {
         label102: {
            label101: {
               label100: {
                  label99:
                  while (true) {
                     switch (var4) {
                        case -1715245958:
                           int var1;
                           try {
                              var1 = this.z();
                              if (var1
                                 == -(
                                    B((var3 | var4 ^ var5) ^ var4 ^ -780602293, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -2012826987)
                                       ^ B((var3 | var4 ^ var5) ^ var4 ^ -780602296, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ 257168204)
                                 )) {
                                 break label100;
                              }
                           } catch (Throwable var21) {
                              boolean var42 = false;
                              break;
                           }

                           try {
                              var3 ^= -1486739650;
                              this.mc
                                 .field_1761
                                 .method_2906(
                                    this.u(),
                                    this.e(var1),
                                    -B((var3 | var6) ^ 1759231009, (var2 | var6) ^ (var3 | var6) ^ 1016661572)
                                       ^ B((var3 | var6) ^ 1759231038, (var2 | var6) ^ (var3 | var6) ^ -467771487),
                                    class_1713.field_7791,
                                    this.mc.field_1724
                                 );
                           } catch (Throwable var20) {
                              boolean var43 = false;
                              break;
                           }

                           var3 ^= 773436578;
                           break label99;
                        case -961513131:
                           try {
                              var4 = (var2 | var6) ^ 1941244938;
                              continue;
                           } catch (Throwable var11) {
                              boolean var41 = false;
                              break;
                           }
                        case -886946702:
                           try {
                              if (!this.p()) {
                                 break label101;
                              }
                           } catch (Throwable var18) {
                              boolean var39 = false;
                              break;
                           }

                           try {
                              var4 = (var2 | var6) ^ -1080419672;
                              continue;
                           } catch (Throwable var7) {
                              boolean var40 = false;
                              break;
                           }
                        case -328287258:
                           try {
                              if (this.mc.field_1761 == null) {
                                 break label103;
                              }
                           } catch (Throwable var17) {
                              boolean var37 = false;
                              break;
                           }

                           try {
                              var4 = (var2 | var6) ^ -1008446777;
                              continue;
                           } catch (Throwable var12) {
                              boolean var38 = false;
                              break;
                           }
                        case -21029168:
                           try {
                              var3 ^= var4 ^ -1548435786;
                              var4 = (var2 | var6) ^ 1425666974;
                              continue;
                           } catch (Throwable var15) {
                              boolean var36 = false;
                              break;
                           }
                        case 541175108:
                           try {
                              var3 ^= var4 ^ 124126388;
                              var4 = (var2 | var6) ^ 102292374;
                              continue;
                           } catch (Throwable var13) {
                              boolean var35 = false;
                              break;
                           }
                        case 690764953:
                           try {
                              if (this.m()) {
                                 break label102;
                              }
                           } catch (Throwable var19) {
                              boolean var33 = false;
                              break;
                           }

                           try {
                              var4 = (var2 | var6) ^ 1633986876;
                              continue;
                           } catch (Throwable var10) {
                              boolean var34 = false;
                              break;
                           }
                        case 754558336:
                           try {
                              var3 ^= var4 ^ 473879788;
                              var4 = (var2 | var6) ^ -583963223;
                              continue;
                           } catch (Throwable var9) {
                              boolean var32 = false;
                              break;
                           }
                        case 1122687557:
                           try {
                              if (this.mc.field_1724 != null) {
                                 var4 = (var2 | var6) ^ 1500237497;
                                 continue;
                              }
                              break label103;
                           } catch (Throwable var16) {
                              boolean var31 = false;
                              break;
                           }
                        case 1198266828:
                           try {
                              var4 = (var2 | var6) ^ -1289612692;
                              continue;
                           } catch (Throwable var8) {
                              boolean var30 = false;
                              break;
                           }
                        case 1547691307:
                           try {
                              var3 ^= var4 ^ -2017641420;
                              var4 = (var2 | var6) ^ -1225290891;
                           } catch (Throwable var14) {
                              boolean var10001 = false;
                              break;
                           }
                        default:
                           continue;
                     }

                     var3 = (var2 | var6) ^ -854414766;
                     break;
                  }

                  var3 ^= -984860161;
                  return;
               }

               var3 ^= 396589809;
               return;
            }

            var3 ^= -1771074066;
            return;
         }

         var3 ^= 1791253106;
         return;
      }

      var3 ^= -581950522;
   }

   private boolean x() {
      int var10 = 66983319;
      int var9 = -492631940;
      int var8 = -256877715;
      int var7 = -235908660;
      int var6 = 1254279252;
      int var5 = -31848808;
      int var2 = r & -256877715 ^ t ^ 391221326;
      int var4 = 0;
      int var3 = (var2 | var8) ^ -975973010;
      var4 = (var2 | var8) ^ -545534381;

      while (true) {
         switch (var4) {
            case -2029689753:
               var3 ^= var4 ^ 926684932;
               var4 = (var2 | var8) ^ 1170230356;
               break;
            case -1330376644:
               var3 ^= var4 ^ -435171962;
               var4 = (var2 | var8) ^ -250051944;
               break;
            case -1166896327:
               int var1 = -(
                  B((var3 | var4 ^ var6) ^ var4 ^ -678760494, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ 419423000)
                     ^ B((var3 | var4 ^ var6) ^ var4 ^ -678760493, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ -84573860)
               );

               label50:
               while (true) {
                  var4 = (var2 | var8) ^ -1017234533;

                  while (true) {
                     switch (var4) {
                        case -1268454316:
                           var3 ^= var4 ^ -1236246388;
                           var4 = (var2 | var8) ^ -308179844;
                           break;
                        case -997508582:
                           var3 ^= var4 ^ 1401774870;
                           var4 = (var2 | var8) ^ -17639988;
                           break;
                        case -212971782:
                           if (var1
                              < B((var3 | var4 ^ var10) ^ var4 ^ -1749608943, (var2 | var4 ^ var10) ^ (var3 | var4 ^ var10) ^ var4 ^ 506814466)
                                 - B((var3 | var4 ^ var10) ^ var4 ^ -1749608944, (var2 | var4 ^ var10) ^ (var3 | var4 ^ var10) ^ var4 ^ -895626012)
                                 + B((var3 | var4 ^ var10) ^ var4 ^ -1749608929, (var2 | var4 ^ var10) ^ (var3 | var4 ^ var10) ^ var4 ^ -447903587)) {
                              var4 = (var2 | var8) ^ -710856689;
                           } else {
                              var4 = (var2 | var8) ^ 993650039;
                           }
                           break;
                        case -89073955:
                           var3 ^= var4 ^ 84681447;
                           var4 = (var2 | var8) ^ -1923196667;
                           break;
                        case 20974241:
                           return (boolean)(-B((var3 | var4 ^ var7) ^ var4 ^ 1656705607, (var2 | var4 ^ var7) ^ (var3 | var4 ^ var7) ^ var4 ^ 706609114)
                              - B((var3 | var4 ^ var7) ^ var4 ^ 1656705600, (var2 | var4 ^ var7) ^ (var3 | var4 ^ var7) ^ var4 ^ -1355012184));
                        case 303256337:
                           return (boolean)(-B((var3 | var4 ^ var9) ^ var4 ^ 1927483253, (var2 | var4 ^ var9) ^ (var3 | var4 ^ var9) ^ var4 ^ 1217166112)
                              ^ B((var3 | var4 ^ var9) ^ var4 ^ 1927483254, (var2 | var4 ^ var9) ^ (var3 | var4 ^ var9) ^ var4 ^ -444068454));
                        case 705949538:
                           var3 ^= var4 ^ 2089709407;
                           var4 = (var2 | var8) ^ -799256641;
                           break;
                        case 804163794:
                           if (this.mc.field_1724.method_31548().method_5438(var1).method_31574(class_1802.field_8288)) {
                              var4 = (var2 | var8) ^ 1272329017;
                           } else {
                              var4 = (var2 | var8) ^ 84019632;
                           }
                           break;
                        case 1022158070:
                           var3 ^= var4 ^ -1781690127;
                           var4 = (var2 | var8) ^ 217878935;
                           break;
                        case 1928103528:
                           var1++;
                           continue label50;
                     }
                  }
               }
            case 246046197:
               return (boolean)(B((var3 | var4 ^ var5) ^ var4 ^ 1699775883, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -1775717641)
                  - B((var3 | var4 ^ var5) ^ var4 ^ 1699775880, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ 1877249767)
                  - B((var3 | var4 ^ var5) ^ var4 ^ 1699775881, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ 303812540));
            case 550048062:
               if (this.mc.field_1724 == null) {
                  var4 = (var2 | var8) ^ 1325846353;
               } else {
                  var4 = (var2 | var8) ^ 2025306890;
               }
         }
      }
   }

   private void y() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: ldc_w 532351380
      // 003: istore 9
      // 005: ldc_w 314596945
      // 008: istore 8
      // 00a: ldc_w -2014689440
      // 00d: istore 7
      // 00f: getstatic com/hwell/hwelladdon/obf/r I
      // 012: ldc_w 532351380
      // 015: iand
      // 016: getstatic com/hwell/hwelladdon/obf/t I
      // 019: ldc_w -1120504470
      // 01c: ixor
      // 01d: ixor
      // 01e: istore 4
      // 020: bipush 0
      // 021: istore 6
      // 023: iload 4
      // 025: iload 9
      // 027: ior
      // 028: ldc_w 953302649
      // 02b: ixor
      // 02c: istore 5
      // 02e: iload 4
      // 030: iload 9
      // 032: ior
      // 033: ldc_w -1303281436
      // 036: ixor
      // 037: istore 6
      // 039: goto 3ad
      // 03c: iload 4
      // 03e: iload 9
      // 040: ior
      // 041: ldc_w 587196593
      // 044: ixor
      // 045: istore 6
      // 047: goto 3ad
      // 04a: iload 5
      // 04c: iload 6
      // 04e: ldc_w 1867492141
      // 051: ixor
      // 052: ixor
      // 053: istore 5
      // 055: iload 4
      // 057: iload 9
      // 059: ior
      // 05a: ldc_w 234495432
      // 05d: ixor
      // 05e: istore 6
      // 060: goto 3ad
      // 063: aload 0
      // 064: getfield com/hwell/hwelladdon/obf/x.mc Lnet/minecraft/class_310;
      // 067: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 06a: ifnull 093
      // 06d: iload 4
      // 06f: iload 9
      // 071: ior
      // 072: ldc_w -629691175
      // 075: ixor
      // 076: istore 6
      // 078: goto 3ad
      // 07b: iload 4
      // 07d: iload 9
      // 07f: ior
      // 080: ldc_w 813303750
      // 083: ixor
      // 084: istore 6
      // 086: goto 3ad
      // 089: aload 0
      // 08a: getfield com/hwell/hwelladdon/obf/x.mc Lnet/minecraft/class_310;
      // 08d: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 090: ifnonnull 0cb
      // 093: iload 4
      // 095: iload 9
      // 097: ior
      // 098: ldc_w -581022798
      // 09b: ixor
      // 09c: istore 6
      // 09e: goto 3ad
      // 0a1: iload 5
      // 0a3: iload 6
      // 0a5: ldc_w -1634949087
      // 0a8: ixor
      // 0a9: ixor
      // 0aa: istore 5
      // 0ac: iload 4
      // 0ae: iload 9
      // 0b0: ior
      // 0b1: ldc_w -825794358
      // 0b4: ixor
      // 0b5: istore 6
      // 0b7: goto 3ad
      // 0ba: aload 0
      // 0bb: invokevirtual com/hwell/hwelladdon/obf/k ()V
      // 0be: iload 5
      // 0c0: ldc_w 1092049302
      // 0c3: ixor
      // 0c4: istore 5
      // 0c6: aload 0
      // 0c7: invokevirtual com/hwell/hwelladdon/obf/k ()V
      // 0ca: return
      // 0cb: iload 4
      // 0cd: iload 9
      // 0cf: ior
      // 0d0: ldc_w -1478072161
      // 0d3: ixor
      // 0d4: istore 6
      // 0d6: goto 3ad
      // 0d9: iload 5
      // 0db: iload 6
      // 0dd: ldc_w 291156465
      // 0e0: ixor
      // 0e1: ixor
      // 0e2: istore 5
      // 0e4: iload 4
      // 0e6: iload 9
      // 0e8: ior
      // 0e9: ldc_w -558233747
      // 0ec: ixor
      // 0ed: istore 6
      // 0ef: goto 3ad
      // 0f2: aload 0
      // 0f3: invokevirtual com/hwell/hwelladdon/obf/p ()Z
      // 0f6: ifne 131
      // 0f9: iload 4
      // 0fb: iload 9
      // 0fd: ior
      // 0fe: ldc_w -42537986
      // 101: ixor
      // 102: istore 6
      // 104: goto 3ad
      // 107: iload 5
      // 109: iload 6
      // 10b: ldc_w -1293889545
      // 10e: ixor
      // 10f: ixor
      // 110: istore 5
      // 112: iload 4
      // 114: iload 9
      // 116: ior
      // 117: ldc_w -687038378
      // 11a: ixor
      // 11b: istore 6
      // 11d: goto 3ad
      // 120: aload 0
      // 121: invokevirtual com/hwell/hwelladdon/obf/k ()V
      // 124: iload 5
      // 126: ldc_w 1727627488
      // 129: ixor
      // 12a: istore 5
      // 12c: aload 0
      // 12d: invokevirtual com/hwell/hwelladdon/obf/k ()V
      // 130: return
      // 131: iload 4
      // 133: iload 9
      // 135: ior
      // 136: ldc_w -256431551
      // 139: ixor
      // 13a: istore 6
      // 13c: goto 3ad
      // 13f: iload 5
      // 141: iload 6
      // 143: ldc_w 1542234060
      // 146: ixor
      // 147: ixor
      // 148: istore 5
      // 14a: iload 4
      // 14c: iload 9
      // 14e: ior
      // 14f: ldc_w -1299940272
      // 152: ixor
      // 153: istore 6
      // 155: goto 3ad
      // 158: iload 5
      // 15a: iload 6
      // 15c: iload 8
      // 15e: ixor
      // 15f: ior
      // 160: iload 6
      // 162: ldc_w -440120868
      // 165: ixor
      // 166: ixor
      // 167: iload 4
      // 169: iload 6
      // 16b: iload 8
      // 16d: ixor
      // 16e: ior
      // 16f: iload 5
      // 171: iload 6
      // 173: iload 8
      // 175: ixor
      // 176: ior
      // 177: iload 6
      // 179: ldc_w -1049813478
      // 17c: ixor
      // 17d: ixor
      // 17e: ixor
      // 17f: invokestatic com/hwell/hwelladdon/obf/x.B (II)I
      // 182: iload 5
      // 184: iload 6
      // 186: iload 8
      // 188: ixor
      // 189: ior
      // 18a: iload 6
      // 18c: ldc_w -440120865
      // 18f: ixor
      // 190: ixor
      // 191: iload 4
      // 193: iload 6
      // 195: iload 8
      // 197: ixor
      // 198: ior
      // 199: iload 5
      // 19b: iload 6
      // 19d: iload 8
      // 19f: ixor
      // 1a0: ior
      // 1a1: iload 6
      // 1a3: ldc_w 329540268
      // 1a6: ixor
      // 1a7: ixor
      // 1a8: ixor
      // 1a9: invokestatic com/hwell/hwelladdon/obf/x.B (II)I
      // 1ac: iadd
      // 1ad: iload 5
      // 1af: iload 6
      // 1b1: iload 8
      // 1b3: ixor
      // 1b4: ior
      // 1b5: iload 6
      // 1b7: ldc_w -440120866
      // 1ba: ixor
      // 1bb: ixor
      // 1bc: iload 4
      // 1be: iload 6
      // 1c0: iload 8
      // 1c2: ixor
      // 1c3: ior
      // 1c4: iload 5
      // 1c6: iload 6
      // 1c8: iload 8
      // 1ca: ixor
      // 1cb: ior
      // 1cc: iload 6
      // 1ce: ldc_w -1943955630
      // 1d1: ixor
      // 1d2: ixor
      // 1d3: ixor
      // 1d4: invokestatic com/hwell/hwelladdon/obf/x.B (II)I
      // 1d7: iadd
      // 1d8: istore 1
      // 1d9: aload 0
      // 1da: getfield com/hwell/hwelladdon/obf/x.mc Lnet/minecraft/class_310;
      // 1dd: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1e0: invokevirtual net/minecraft/class_746.method_31548 ()Lnet/minecraft/class_1661;
      // 1e3: iload 1
      // 1e4: invokevirtual net/minecraft/class_1661.method_5438 (I)Lnet/minecraft/class_1799;
      // 1e7: getstatic net/minecraft/class_1802.field_8288 Lnet/minecraft/class_1792;
      // 1ea: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 1ed: ifeq 228
      // 1f0: iload 4
      // 1f2: iload 9
      // 1f4: ior
      // 1f5: ldc_w -1512743219
      // 1f8: ixor
      // 1f9: istore 6
      // 1fb: goto 430
      // 1fe: iload 5
      // 200: iload 6
      // 202: ldc_w -1712787207
      // 205: ixor
      // 206: ixor
      // 207: istore 5
      // 209: iload 4
      // 20b: iload 9
      // 20d: ior
      // 20e: ldc_w 1192942955
      // 211: ixor
      // 212: istore 6
      // 214: goto 430
      // 217: aload 0
      // 218: invokevirtual com/hwell/hwelladdon/obf/k ()V
      // 21b: iload 5
      // 21d: ldc_w -931957848
      // 220: ixor
      // 221: istore 5
      // 223: aload 0
      // 224: invokevirtual com/hwell/hwelladdon/obf/k ()V
      // 227: return
      // 228: iload 4
      // 22a: iload 9
      // 22c: ior
      // 22d: ldc_w -1751986853
      // 230: ixor
      // 231: istore 6
      // 233: goto 430
      // 236: iload 5
      // 238: iload 6
      // 23a: ldc_w -1295237922
      // 23d: ixor
      // 23e: ixor
      // 23f: istore 5
      // 241: iload 4
      // 243: iload 9
      // 245: ior
      // 246: ldc_w 665740641
      // 249: ixor
      // 24a: istore 6
      // 24c: goto 430
      // 24f: aload 0
      // 250: invokevirtual com/hwell/hwelladdon/obf/s ()I
      // 253: istore 2
      // 254: iload 2
      // 255: iload 5
      // 257: iload 6
      // 259: iload 7
      // 25b: ixor
      // 25c: ior
      // 25d: iload 6
      // 25f: ldc_w -252804592
      // 262: ixor
      // 263: ixor
      // 264: iload 4
      // 266: iload 6
      // 268: iload 7
      // 26a: ixor
      // 26b: ior
      // 26c: iload 5
      // 26e: iload 6
      // 270: iload 7
      // 272: ixor
      // 273: ior
      // 274: iload 6
      // 276: ldc_w 1027073916
      // 279: ixor
      // 27a: ixor
      // 27b: ixor
      // 27c: invokestatic com/hwell/hwelladdon/obf/x.B (II)I
      // 27f: iload 5
      // 281: iload 6
      // 283: iload 7
      // 285: ixor
      // 286: ior
      // 287: iload 6
      // 289: ldc_w -252804591
      // 28c: ixor
      // 28d: ixor
      // 28e: iload 4
      // 290: iload 6
      // 292: iload 7
      // 294: ixor
      // 295: ior
      // 296: iload 5
      // 298: iload 6
      // 29a: iload 7
      // 29c: ixor
      // 29d: ior
      // 29e: iload 6
      // 2a0: ldc_w -497453544
      // 2a3: ixor
      // 2a4: ixor
      // 2a5: ixor
      // 2a6: invokestatic com/hwell/hwelladdon/obf/x.B (II)I
      // 2a9: iadd
      // 2aa: iload 5
      // 2ac: iload 6
      // 2ae: iload 7
      // 2b0: ixor
      // 2b1: ior
      // 2b2: iload 6
      // 2b4: ldc_w -252804590
      // 2b7: ixor
      // 2b8: ixor
      // 2b9: iload 4
      // 2bb: iload 6
      // 2bd: iload 7
      // 2bf: ixor
      // 2c0: ior
      // 2c1: iload 5
      // 2c3: iload 6
      // 2c5: iload 7
      // 2c7: ixor
      // 2c8: ior
      // 2c9: iload 6
      // 2cb: ldc_w 1651686019
      // 2ce: ixor
      // 2cf: ixor
      // 2d0: ixor
      // 2d1: invokestatic com/hwell/hwelladdon/obf/x.B (II)I
      // 2d4: iadd
      // 2d5: if_icmpne 310
      // 2d8: iload 4
      // 2da: iload 9
      // 2dc: ior
      // 2dd: ldc_w 425237712
      // 2e0: ixor
      // 2e1: istore 6
      // 2e3: goto 45c
      // 2e6: iload 5
      // 2e8: iload 6
      // 2ea: ldc_w 388600051
      // 2ed: ixor
      // 2ee: ixor
      // 2ef: istore 5
      // 2f1: iload 4
      // 2f3: iload 9
      // 2f5: ior
      // 2f6: ldc_w -1630923659
      // 2f9: ixor
      // 2fa: istore 6
      // 2fc: goto 45c
      // 2ff: aload 0
      // 300: invokevirtual com/hwell/hwelladdon/obf/k ()V
      // 303: iload 5
      // 305: ldc_w -1400232675
      // 308: ixor
      // 309: istore 5
      // 30b: aload 0
      // 30c: invokevirtual com/hwell/hwelladdon/obf/k ()V
      // 30f: return
      // 310: iload 4
      // 312: iload 9
      // 314: ior
      // 315: ldc_w -1946295374
      // 318: ixor
      // 319: istore 6
      // 31b: goto 45c
      // 31e: iload 5
      // 320: iload 6
      // 322: ldc_w 953838906
      // 325: ixor
      // 326: ixor
      // 327: istore 5
      // 329: iload 4
      // 32b: iload 9
      // 32d: ior
      // 32e: ldc_w -354246694
      // 331: ixor
      // 332: istore 6
      // 334: goto 45c
      // 337: aload 0
      // 338: getfield com/hwell/hwelladdon/obf/x.mc Lnet/minecraft/class_310;
      // 33b: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 33e: aload 0
      // 33f: invokevirtual com/hwell/hwelladdon/obf/x.u ()I
      // 342: iload 2
      // 343: iload 1
      // 344: getstatic net/minecraft/class_1713.field_7791 Lnet/minecraft/class_1713;
      // 347: aload 0
      // 348: getfield com/hwell/hwelladdon/obf/x.mc Lnet/minecraft/class_310;
      // 34b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 34e: invokevirtual net/minecraft/class_636.method_2906 (IIILnet/minecraft/class_1713;Lnet/minecraft/class_1657;)V
      // 351: iload 5
      // 353: ldc_w -1080987169
      // 356: ixor
      // 357: istore 5
      // 359: aload 0
      // 35a: invokevirtual com/hwell/hwelladdon/obf/k ()V
      // 35d: goto 385
      // 360: iload 4
      // 362: iload 9
      // 364: ior
      // 365: ldc_w -23972799
      // 368: ixor
      // 369: istore 5
      // 36b: astore 1
      // 36c: aload 0
      // 36d: invokevirtual com/hwell/hwelladdon/obf/k ()V
      // 370: goto 385
      // 373: iload 4
      // 375: iload 9
      // 377: ior
      // 378: ldc_w 1509229873
      // 37b: ixor
      // 37c: istore 5
      // 37e: astore 3
      // 37f: aload 0
      // 380: invokevirtual com/hwell/hwelladdon/obf/k ()V
      // 383: aload 3
      // 384: athrow
      // 385: iload 4
      // 387: iload 9
      // 389: ior
      // 38a: ldc_w -728716753
      // 38d: ixor
      // 38e: istore 6
      // 390: goto 3ad
      // 393: iload 5
      // 395: iload 6
      // 397: ldc_w -1927000589
      // 39a: ixor
      // 39b: ixor
      // 39c: istore 5
      // 39e: iload 4
      // 3a0: iload 9
      // 3a2: ior
      // 3a3: ldc_w 1914822465
      // 3a6: ixor
      // 3a7: istore 6
      // 3a9: goto 3ad
      // 3ac: return
      // 3ad: iload 6
      // 3af: lookupswitch -2 15 -1887097773 -806 -1660894428 -869 -1308281251 -844 -841026348 -3 226187205 -599 229550961 -883 404308746 -726 1116323947 -680 1330119124 -624 1631923448 -701 1654743079 -782 1703446348 -820 1760791491 -655 1802469818 -28 1899514719 -757
      // 430: iload 6
      // 432: lookupswitch -2 4 -1739501836 -483 -119146754 -539 438990168 -564 678291150 -508
      // 45c: iload 6
      // 45e: lookupswitch -2 4 -1498958011 -376 557137888 -351 872597543 -320 1428010063 -295
   }

   private int z() {
      int var6 = -2122314125;
      int var5 = -547786790;
      int var2 = r & -547786790 ^ t ^ 848119351;
      int var4 = 0;
      int var3 = (var2 | var5) ^ 1411877554;
      int var1 = (
            B((var3 | var5) ^ 1750726795, (var2 | var5) ^ (var3 | var5) ^ 397956254)
               ^ B((var3 | var5) ^ 1750726796, (var2 | var5) ^ (var3 | var5) ^ 1044682627)
         )
         + B((var3 | var5) ^ 1750726797, (var2 | var5) ^ (var3 | var5) ^ 1607625750);

      label39:
      while (true) {
         var4 = (var2 | var5) ^ 899075673;

         while (true) {
            switch (var4) {
               case -998212687:
                  var3 ^= var4 ^ 425296717;
                  var4 = (var2 | var5) ^ -499044311;
                  break;
               case -890654333:
                  var3 ^= var4 ^ -374094884;
                  var4 = (var2 | var5) ^ -1582948749;
                  break;
               case -705604833:
                  var3 ^= var4 ^ -1425762013;
                  var4 = (var2 | var5) ^ -795597484;
                  break;
               case 490622963:
                  return var1;
               case 640266020:
                  if (this.mc.field_1724.method_31548().method_5438(var1).method_31574(class_1802.field_8288)) {
                     var4 = (var2 | var5) ^ 1006568555;
                  } else {
                     var4 = (var2 | var5) ^ -805496791;
                  }
                  break;
               case 803953294:
                  return this.s();
               case 813852659:
                  var3 ^= var4 ^ 1063246892;
                  var4 = (var2 | var5) ^ -1429583705;
                  break;
               case 1437939581:
                  var1++;
                  continue label39;
               case 1591304617:
                  if (var1
                     < B((var3 | var4 ^ var6) ^ var4 ^ 377653538, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ -1681746925)
                        + B((var3 | var4 ^ var6) ^ var4 ^ 377653539, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ -36750628)
                        + B((var3 | var4 ^ var6) ^ var4 ^ 377653548, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ -1677256205)) {
                     var4 = (var2 | var5) ^ -1629730804;
                  } else {
                     var4 = (var2 | var5) ^ 713960645;
                  }
                  break;
               case 1638086614:
                  var3 ^= var4 ^ 1294270038;
                  var4 = (var2 | var5) ^ -648621826;
            }
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @EventHandler
   private void A(Post var1) {
      int var13 = 1354147674;
      int var12 = -849277565;
      int var11 = 1024654300;
      int var10 = -138645390;
      int var9 = 488605831;
      int var8 = -1012119558;
      int var7 = -1874995439;
      int var6 = 2329351;
      int var3 = r & 1354147674 ^ t ^ 403502840;
      int var5 = 0;
      int var4 = (var3 | var13) ^ -1846890214;
      var5 = (var3 | var13) ^ -637268130;

      while (true) {
         label237:
         while (true) {
            label235:
            while (true) {
               label231:
               while (true) {
                  label219:
                  while (true) {
                     label214:
                     while (true) {
                        switch (var5) {
                           case -2077866946:
                              var4 ^= var5 ^ 851929602;
                              var5 = (var3 | var13) ^ 2026794477;
                              continue;
                           case -1963218815:
                              if (this.mc.field_1724 != null) {
                                 var5 = (var3 | var13) ^ -1852458084;
                                 continue;
                              }
                              break label235;
                           case -1826955104:
                              this.n = (boolean)(B((var4 | var5 ^ var8) ^ var5 ^ 1894520859, (var3 | var5 ^ var8) ^ (var4 | var5 ^ var8) ^ var5 ^ 775992510)
                                    + B((var4 | var5 ^ var8) ^ var5 ^ 1894520860, (var3 | var5 ^ var8) ^ (var4 | var5 ^ var8) ^ var5 ^ 1755122717)
                                 ^ B((var4 | var5 ^ var8) ^ var5 ^ 1894520861, (var3 | var5 ^ var8) ^ (var4 | var5 ^ var8) ^ var5 ^ 1798171093));
                              this.i();
                              break label219;
                           case -1785937279:
                              var5 = (var3 | var13) ^ 1029438297;
                              continue;
                           case -1646810407:
                              this.b = (boolean)(-(
                                 B((var4 | var5 ^ var12) ^ var5 ^ 1500076653, (var3 | var5 ^ var12) ^ (var4 | var5 ^ var12) ^ var5 ^ -690058735)
                                    + B((var4 | var5 ^ var12) ^ var5 ^ 1500076654, (var3 | var5 ^ var12) ^ (var4 | var5 ^ var12) ^ var5 ^ 1250526461)
                              ));
                              this.r();
                              break;
                           case -1615513555:
                              var4 ^= var5 ^ 942811051;
                              var5 = (var3 | var13) ^ 497652717;
                              continue;
                           case -1554890191:
                              var5 = (var3 | var13) ^ 125524390;
                              continue;
                           case -1492461784:
                              this.mc.field_1724.method_7346();
                              this.j = (boolean)((
                                    B((var4 | var5 ^ var10) ^ var5 ^ 1207725994, (var3 | var5 ^ var10) ^ (var4 | var5 ^ var10) ^ var5 ^ -51256171)
                                       ^ B((var4 | var5 ^ var10) ^ var5 ^ 1207725997, (var3 | var5 ^ var10) ^ (var4 | var5 ^ var10) ^ var5 ^ -2069838929)
                                 )
                                 + B((var4 | var5 ^ var10) ^ var5 ^ 1207725996, (var3 | var5 ^ var10) ^ (var4 | var5 ^ var10) ^ var5 ^ -2137080392));
                              break label237;
                           case -1064603573:
                              this.m = this.m
                                 - (
                                    B((var4 | var5 ^ var7) ^ var5 ^ -1955297164, (var3 | var5 ^ var7) ^ (var4 | var5 ^ var7) ^ var5 ^ -435809618)
                                       - B((var4 | var5 ^ var7) ^ var5 ^ -1955297163, (var3 | var5 ^ var7) ^ (var4 | var5 ^ var7) ^ var5 ^ -601467733)
                                       + B((var4 | var5 ^ var7) ^ var5 ^ -1955297158, (var3 | var5 ^ var7) ^ (var4 | var5 ^ var7) ^ var5 ^ -825448169)
                                 );
                              break label231;
                           case -1050010557:
                              var5 = (var3 | var13) ^ -1695097325;
                              continue;
                           case -954218640:
                              var5 = (var3 | var13) ^ -1904894121;
                              continue;
                           case -905348660:
                              if (this.mc.field_1761 != null) {
                                 var5 = (var3 | var13) ^ -723917855;
                                 continue;
                              }
                              break label235;
                           case -801768337:
                              var5 = (var3 | var13) ^ 1986862022;
                              continue;
                           case -670942554:
                              var4 ^= var5 ^ 281868294;
                           case -1541888323:
                              var5 = (var3 | var13) ^ -1594393595;
                              continue;
                           case -667553473:
                              var5 = (var3 | var13) ^ -1901229405;
                              continue;
                           case -597885016:
                              var5 = (var3 | var13) ^ -1871390828;
                              continue;
                           case -565039748:
                              if (!this.l) {
                                 var5 = (var3 | var13) ^ -186187422;
                                 continue;
                              }
                              break;
                           case -561366904:
                              if (this.mc.field_1755 instanceof class_490) {
                                 var5 = (var3 | var13) ^ 954417470;
                                 continue;
                              }
                              break label237;
                           case -273764970:
                              var5 = (var3 | var13) ^ 492210178;
                              continue;
                           case -267854886:
                              switch (var4) {
                                 case -1587658713:
                                    var5 = (var3 | var13) ^ 1696253194;
                                    continue;
                                 case 59535573:
                                    var5 = (var3 | var13) ^ 463115561;
                                    continue;
                                 case 721472433:
                                 default:
                                    var5 = (var3 | var13) ^ -1996644999;
                                    continue;
                              }
                           case -111561206:
                              if (this.b) {
                                 var5 = (var3 | var13) ^ 1490482205;
                              } else {
                                 var5 = (var3 | var13) ^ 756187068;
                              }
                              continue;
                           case 134331701:
                              return;
                           case 136926146:
                              var4 ^= var5 ^ -470089878;
                              var5 = (var3 | var13) ^ 6982530;
                              continue;
                           case 304115541:
                              if (this.n) {
                                 var5 = (var3 | var13) ^ -2000005408;
                                 continue;
                              }
                              break;
                           case 373153347:
                              var4 ^= var5 ^ -648227625;
                              var5 = (var3 | var13) ^ 616313774;
                              continue;
                           case 519957845:
                              var5 = (var3 | var13) ^ -853013242;
                              continue;
                           case 551674519:
                              boolean var2 = this.m();
                              if (!var2) {
                                 var5 = (var3 | var13) ^ -902294452;
                              } else {
                                 var5 = (var3 | var13) ^ -892155839;
                              }

                              while (true) {
                                 switch (var5) {
                                    case -2095291269:
                                       if (this.x()) {
                                          var5 = (var3 | var13) ^ -1257883186;
                                       } else {
                                          var5 = (var3 | var13) ^ -892155839;
                                       }
                                       continue;
                                    case -1958491059:
                                       if (!this.x()) {
                                       }
                                       break;
                                    case -1871458991:
                                       if (!var2) {
                                          var5 = (var3 | var13) ^ 1719163268;
                                          continue;
                                       }
                                       break;
                                    case -1708298338:
                                       var4 ^= var5 ^ 2028559475;
                                       var5 = (var3 | var13) ^ -476458514;
                                       continue;
                                    case -1698188397:
                                       var5 = (var3 | var13) ^ 1488163067;
                                       continue;
                                    case -1285130703:
                                       if (this.h) {
                                          var5 = (var3 | var13) ^ 854873558;
                                          continue;
                                       }
                                       break;
                                    case -436625903:
                                       var4 ^= var5 ^ 121482748;
                                       var5 = (var3 | var13) ^ 1444306094;
                                       continue;
                                    case -44709930:
                                       var4 ^= var5 ^ -1318657604;
                                       var5 = (var3 | var13) ^ 484250262;
                                       continue;
                                    case 21358799:
                                       if (!this.l) {
                                          var5 = (var3 | var13) ^ 663444000;
                                          continue;
                                       }
                                       break;
                                    case 115997553:
                                       this.v();
                                       break;
                                    case 139212580:
                                       if (!this.l) {
                                          var5 = (var3 | var13) ^ 1013091182;
                                       } else {
                                          var5 = (var3 | var13) ^ -892155839;
                                       }
                                       continue;
                                    case 914882139:
                                       var5 = (var3 | var13) ^ 1371164432;
                                       continue;
                                    case 1277343049:
                                       this.h = var2;
                                       return;
                                    case 1644950025:
                                       var5 = (var3 | var13) ^ -1064539506;
                                       continue;
                                    case 1822239921:
                                       var5 = (var3 | var13) ^ -740047964;
                                       continue;
                                    case 2004155903:
                                       var5 = (var3 | var13) ^ -608408686;
                                    default:
                                       continue;
                                 }

                                 var5 = (var3 | var13) ^ -1381343223;
                              }
                           case 647150617:
                              if (this.m > 0) {
                                 var5 = (var3 | var13) ^ -1935452041;
                                 continue;
                              }
                              break label231;
                           case 674351666:
                              if (this.e > 0) {
                                 var5 = (var3 | var13) ^ -1085207991;
                                 continue;
                              }
                              break label237;
                           case 779908852:
                              var5 = (var3 | var13) ^ -1008384129;
                              continue;
                           case 904225493:
                              var4 ^= var5 ^ 1004428597;
                              break label214;
                           case 1264923382:
                              var4 ^= var5 ^ -2080098206;
                              break label214;
                           case 1297495090:
                              this.h = this.m();
                              return;
                           case 1302933469:
                              this.e = this.e
                                 - (
                                    -B((var4 | var5 ^ var9) ^ var5 ^ -1386244259, (var3 | var5 ^ var9) ^ (var4 | var5 ^ var9) ^ var5 ^ 151577099)
                                       - B((var4 | var5 ^ var9) ^ var5 ^ -1386244258, (var3 | var5 ^ var9) ^ (var4 | var5 ^ var9) ^ var5 ^ -1947106796)
                                 );
                              if (this.e == 0) {
                                 var5 = (var3 | var13) ^ -206707218;
                                 continue;
                              }
                              break label237;
                           case 1351953501:
                              this.o();
                              this.k = this.k
                                 + B((var4 | var5 ^ var6) ^ var5 ^ -1285303045, (var3 | var5 ^ var6) ^ (var4 | var5 ^ var6) ^ var5 ^ -888068256)
                                 - B((var4 | var5 ^ var6) ^ var5 ^ -1285303046, (var3 | var5 ^ var6) ^ (var4 | var5 ^ var6) ^ var5 ^ -483561066)
                                 + B((var4 | var5 ^ var6) ^ var5 ^ -1285303067, (var3 | var5 ^ var6) ^ (var4 | var5 ^ var6) ^ var5 ^ 765191461);
                              if (!this.n) {
                                 var5 = (var3 | var13) ^ -982293154;
                                 continue;
                              }
                              break label219;
                           case 1374704346:
                              var4 ^= var5 ^ -397312653;
                              var5 = (var3 | var13) ^ 1493048042;
                              continue;
                           case 1468333689:
                              if (this.j) {
                                 var5 = (var3 | var13) ^ -1746902865;
                                 continue;
                              }
                              break label237;
                           case 1534441302:
                              var4 ^= var5 ^ 748272201;
                              var5 = (var3 | var13) ^ 1121962122;
                              continue;
                           case 1746724577:
                              var5 = (var3 | var13) ^ -134909705;
                              continue;
                           case 1839488134:
                              if (this.k
                                 >= -(
                                    B((var4 | var5 ^ var11) ^ var5 ^ -1907186625, (var3 | var5 ^ var11) ^ (var4 | var5 ^ var11) ^ var5 ^ -869630235)
                                       - B((var4 | var5 ^ var11) ^ var5 ^ -1907186628, (var3 | var5 ^ var11) ^ (var4 | var5 ^ var11) ^ var5 ^ -991750386)
                                 )) {
                                 var5 = (var3 | var13) ^ 2122567979;
                                 continue;
                              }
                              break label219;
                           case 1849603713:
                              var4 ^= var5 ^ -2038866150;
                              var5 = (var3 | var13) ^ -1448734251;
                              continue;
                           case 1950585969:
                              if (this.m <= 0) {
                                 var5 = (var3 | var13) ^ 1308773002;
                                 continue;
                              }
                              break;
                           case 2112739427:
                              var4 ^= var5 ^ 187769051;
                              var5 = (var3 | var13) ^ 1881032008;
                           default:
                              continue;
                        }

                        var5 = (var3 | var13) ^ -817192974;
                     }

                     var5 = (var3 | var13) ^ -2134221904;
                  }

                  var5 = (var3 | var13) ^ 193597577;
               }

               var5 = (var3 | var13) ^ 1187150236;
            }

            var5 = (var3 | var13) ^ 17822981;
         }

         var5 = (var3 | var13) ^ 1052840286;
      }
   }
}
