package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import com.hwell.hwelladdon.HwellAddon;
import java.lang.invoke.MethodHandles;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1713;
import net.minecraft.class_2561;

public class AutoBuyShopModule extends Module {
   private final SettingGroup a;
   private final SettingGroup b;
   private static final int[] M;
   private int c;
   private static final int d;
   private final Setting<Integer> e;
   private static final int f;
   private static final int g;
   private final SettingGroup h;
   private final Setting<Integer> i;
   private final Setting<Integer> j;
   private final Setting<Keybind> k;
   private static final int l;
   private final Setting<Keybind> m;
   public static final int L = StringDecrypt.c(MethodHandles.lookup().lookupClass(), com.hwell.hwelladdon.modules.AutoBuyShopModule.N ^ -1588438786);
   private boolean n;
   private final Setting<Integer> o;
   public static boolean p;
   private static final int q;
   private static final int r;
   private final Setting<Integer> s;
   private final SettingGroup t;
   private static final int u;
   private final SettingGroup v;
   private final Setting<String> w;
   private final SettingGroup x;
   private int y;
   private f z;
   private final Setting<Integer> A;
   private j B;
   private static final int C;
   private final Setting<Keybind> D;
   private static final int E;
   private final Setting<Keybind> F;
   private final Setting<E> G;
   private final Queue<j> H;
   private final Setting<Keybind> I;
   private boolean J;
   private final SettingGroup K;
   private static final int N = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 1329375418);

   private boolean b(Keybind var1) {
      int var7 = -1148015319;
      int var6 = -146177618;
      int var5 = 1286445858;
      int var2 = L & 1286445858 ^ N ^ 740174677;
      int var4 = 0;
      int var3 = (var2 | var5) ^ -1476909618;
      var4 = (var2 | var5) ^ -2079440819;

      int var10000;
      label36:
      while (true) {
         switch (var4) {
            case -1905456978:
               var3 ^= var4 ^ -1667770895;
               var4 = (var2 | var5) ^ -463870670;
               continue;
            case -1142678900:
               var10000 = q((var3 | var4 ^ var6) ^ var4 ^ -849104680, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ 1542604300)
                  + q((var3 | var4 ^ var6) ^ var4 ^ -849104679, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ -1099122768)
                  - q((var3 | var4 ^ var6) ^ var4 ^ -849104674, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ -302249332);
               break label36;
            case -608976909:
               if (var1 != null) {
                  var4 = (var2 | var5) ^ 757619289;
                  continue;
               }
               break;
            case -302227673:
               if (var1.isPressed()) {
                  var4 = (var2 | var5) ^ 2038790725;
                  continue;
               }
               break;
            case -146852341:
               var10000 = -(
                  q((var3 | var4 ^ var7) ^ var4 ^ -2118607779, (var2 | var4 ^ var7) ^ (var3 | var4 ^ var7) ^ var4 ^ -1284551105)
                     + q((var3 | var4 ^ var7) ^ var4 ^ -2118607780, (var2 | var4 ^ var7) ^ (var3 | var4 ^ var7) ^ var4 ^ 191311386)
               );
               break label36;
            case 219023045:
               if (var1.isSet()) {
                  var4 = (var2 | var5) ^ 2061711689;
                  continue;
               }
               break;
            case 626968311:
               var4 = (var2 | var5) ^ -1304321895;
               continue;
            case 641238523:
               var3 ^= var4 ^ 885151908;
               var4 = (var2 | var5) ^ -1467823691;
               continue;
            case 1922409959:
               var4 = (var2 | var5) ^ 1387526523;
            default:
               continue;
         }

         var4 = (var2 | var5) ^ -774834416;
      }

      var3 ^= 285382188;
      return (boolean)var10000;
   }

   private void c() {
      int var6 = -580690409;
      int var5 = 2136141565;
      int var2 = L & 2136141565 ^ N ^ 2028933417;
      int var4 = 0;
      int var3 = (var2 | var5) ^ -252362048;
      var4 = (var2 | var5) ^ 1250524965;

      while (true) {
         switch (var4) {
            case -1573801750:
               p = (boolean)((
                     q((var3 | var4 ^ var6) ^ var4 ^ -983930263, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ -406011015)
                        ^ q((var3 | var4 ^ var6) ^ var4 ^ -983930262, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ -1784220460)
                  )
                  + q((var3 | var4 ^ var6) ^ var4 ^ -983930261, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ 2088973506));
               String var1 = ((String)this.w.get()).replace("/", "");
               this.mc.method_1562().method_45730(var1);
               break;
            case -787009938:
               var4 = (var2 | var5) ^ -574136555;
               continue;
            case -374511478:
               var3 ^= var4 ^ 676235565;
               var4 = (var2 | var5) ^ 454755351;
               continue;
            case 897552602:
               if (this.mc.method_1562() != null) {
                  var4 = (var2 | var5) ^ -1360936559;
                  continue;
               }
               break;
            case 1693314024:
               return;
            default:
               continue;
         }

         var4 = (var2 | var5) ^ -1772386443;
      }
   }

   public void onActivate() {
      int var1 = L & 1802019200 ^ N ^ -587883489;
      HwellAddon.sendJoinMessage(this.mc.field_1724);
      this.k();
   }

   static {
      int var9 = 175868992;
      int var8 = -314331830;
      int var7 = 0;
      int var6 = N ^ 723634628;
      var7 = var9 ^ 1694340115;

      while (true) {
         switch (var7) {
            case -578736464:
               var6 ^= var7 ^ 1694151004;
               var7 = var9 ^ 875102090;
               break;
            case 1045656522:
               int var2 = (var6 | var7 ^ 875102090) ^ var7 ^ -1248217699 ^ L;
               var6 ^= 696564945;
               byte[] var0 = "Ô\u0004{\t\u0093ü%ÈWO¸zXWK^\u0007Í£ûY\b8ýks\u0003¤ìHÈØ\u0088\u0088Íêê|X©B\u009fø§.ÅY³\u008f0Çâ=\u0082\u0004$|\u0015Õt¡¿\u0092\u0002\u0002\u0003c\u0011×àZúM\u0098gÿkø\u0010¨I\u0010:6!ÜG\u0086\u0006Æc?¸\u000eøÖ8p³\u001cne\u0013{xeÌÈßó\u0019+ï)Z\u0010\u0017\u009e\u0088æ\u001d¶\u00024Ãã-ç\u007f\u008cø\u008f\u0015åt÷T\u0013Òå\u0001;\u0096\u0081ÚÂ\u0093\u0010\u0012\u0011|JCõ\u00185¤Í\"\u0081èZEE\u000f\u0007\u008b; >I1é¼\u0080hÙ1¤Ex\u0005²+ÃÂ\u008bæØç?Ñ\u0080fu\u009d\u009eñë?¢B\u001d\u0082¬ùêSÆ§ÓÊð\u0010ÆN¦wêûg1 þes\u0017:Ë\u0011áRr\u0082LIm¾*çB 6ô=\u0084b@S\u001d;Æ\u0098øì¥w\u0018\u008fF\u0090ã|´\u008b\n \u008eUh\r\u0086é\u001f=Ú£\u009bë{y\rk\u009d\u008fHßUI\u000f\u001b\u0094ÌË\u001c\u0012Õmí\u0012\n\u0087mðn\u0082¸\u0014²¯\rlßR4\u001eL¡\n(\u001a¦Ç4r\u008c\u008f\rXRn×\u0006\u0089a\u0015\u008d0\u008eýµü£O´d\u001c)W/~e\u001fD£M¶\u0006uì²\u0085âì\u008e'm\u0081ì¢Q\u0080ï/\u000eT^Sãß\u0002ÚIôoÆÆ~\u0081À\u001aµy·\u0010\u001dnã\u0018AD\u0087àÀ\u001b9@`\u0001Ô\u0081\u008f©2vB\u0014×\u000e\u0090[ú\u0080´ks¾£gÊ\u001dÈm\u00966sã+\u0006Wýú\u009cFA\u00809Ë\u00ad7Q\u0097]ÉÍ>½ùmÆÒË\u0091ã\u0016#qL4sÛÇò\u0085\u0017ä\u00ad0ëqì/k9mæ<k\u001b1i¿àû\u0011\u0010Ñó9Þ\u001fy£3×\t\u0010÷\\\u0007\u0094 -ßÎ&\u009aÒä9\u0011R+\u0011j\u0087ÒE`\n{R£ºµ\u0095Ô\u0014\u00963ÜJ8ÿ5w\u009e\u0096Ýh¯¦â\u0093\u0082\u008cèõ\u0095\tj\u009d\u0096O/6$9\u0085DG%"
                  .getBytes("ISO-8859-1");
               var6 ^= -1274938132;
               int var1 = var0.length / 4;
               var7 = var9 ^ 1713781359;

               while (true) {
                  switch (var7) {
                     case 1653664594:
                        M = new int[var1];
                        var7 = var9 ^ 1645449637;
                        break;
                     case 1751653861:
                        var6 ^= var7 ^ 1845503413;
                        var7 = var9 ^ 2044038588;
                        break;
                     case 1818080815:
                        var6 ^= var7 ^ 166819239;
                        var7 = var9 ^ 1760257810;
                        break;
                     case 1940783612:
                        byte var3 = 0;
                        var6 ^= -1898956148;
                        int var4 = 0;

                        label54:
                        while (true) {
                           var6 ^= -141251712;
                           int var5 = (var0[var3] & ((var6 | var9) ^ 1786752693)) << ((var6 | var9) ^ 1786752594)
                              | (var0[var3 + 1] & ((var6 | var9) ^ 1786752693)) << ((var6 | var9) ^ 1786752602)
                              | (var0[var3 + 2] & ((var6 | var9) ^ 1786752693)) << ((var6 | var9) ^ 1786752578)
                              | var0[var3 + 3] & ((var6 | var9) ^ 1786752693);
                           var7 = var9 ^ 1615142957;

                           while (true) {
                              switch (var7) {
                                 case -698459208:
                                    var6 ^= var7 ^ -358765708;
                                    var7 = var9 ^ var8;
                                    break;
                                 case -415751926:
                                    E = q((var6 | var7 ^ var8) ^ var7 ^ -730076816, var7 ^ var8 ^ (var6 | var7 ^ var8) ^ var7 ^ 401458392);
                                    C = q((var6 | var7 ^ var8) ^ var7 ^ -730076813, var7 ^ var8 ^ (var6 | var7 ^ var8) ^ var7 ^ -847559600);
                                    u = q((var6 | var7 ^ var8) ^ var7 ^ -730076814, var7 ^ var8 ^ (var6 | var7 ^ var8) ^ var7 ^ 993980670);
                                    r = q((var6 | var7 ^ var8) ^ var7 ^ -730076803, var7 ^ var8 ^ (var6 | var7 ^ var8) ^ var7 ^ -42388421);
                                    q = q((var6 | var7 ^ var8) ^ var7 ^ -730076804, var7 ^ var8 ^ (var6 | var7 ^ var8) ^ var7 ^ 2025665468);
                                    l = q((var6 | var7 ^ var8) ^ var7 ^ -730076801, var7 ^ var8 ^ (var6 | var7 ^ var8) ^ var7 ^ 1629209269);
                                    g = q((var6 | var7 ^ var8) ^ var7 ^ -730076802, var7 ^ var8 ^ (var6 | var7 ^ var8) ^ var7 ^ -1091485094);
                                    f = q((var6 | var7 ^ var8) ^ var7 ^ -730076807, var7 ^ var8 ^ (var6 | var7 ^ var8) ^ var7 ^ -621504584);
                                    d = q((var6 | var7 ^ var8) ^ var7 ^ -730076808, var7 ^ var8 ^ (var6 | var7 ^ var8) ^ var7 ^ 114893567);
                                    p = false;
                                    return;
                                 case 1288418610:
                                    var6 ^= var7 ^ -2068945581;
                                    var7 = var9 ^ 1929353502;
                                    break;
                                 case 1581972627:
                                    var5 ^= var2;
                                    M[var4] = var5;
                                    var7 = var9 ^ 1185954162;
                                    break;
                                 case 1782492269:
                                    var6 ^= var7 ^ 1439684492;
                                    var7 = var9 ^ 1412526291;
                                    break;
                                 case 2021922142:
                                    var3 += 4;
                                    if (++var4 < var1) {
                                       continue label54;
                                    }

                                    var7 = var9 ^ -601499656;
                              }
                           }
                        }
                  }
               }
            case 1854281811:
               var7 = var9 ^ -671440144;
         }
      }
   }

   private void g() {
      int var5 = -1457373355;
      int var4 = -2097580208;
      int var1 = L & -2097580208 ^ N ^ -940991883;
      int var3 = 0;
      int var2 = (var1 | var4) ^ 2014560797;
      var3 = (var1 | var4) ^ 1412565250;

      while (true) {
         switch (var3) {
            case -288784644:
               this.k();
               if (this.mc.field_1724 != null) {
                  var3 = (var1 | var4) ^ -1310106529;
                  continue;
               }
               break;
            case -23548243:
               return;
            case 185740193:
               var3 = (var1 | var4) ^ -1860157445;
               continue;
            case 735791109:
               this.mc.field_1724.method_7346();
               this.mc
                  .field_1724
                  .method_7353(
                     class_2561.method_43470(
                        "§c[HwellAddon] §6Đã mua thành công AutoShop"
                     ),
                     (boolean)(q((var2 | var3 ^ var5) ^ var3 ^ 1897564822, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -205635454)
                        - q((var2 | var3 ^ var5) ^ var3 ^ 1897564821, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -554782106)
                        - q((var2 | var3 ^ var5) ^ var3 ^ 1897564820, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ 1263832047))
                  );
               break;
            case 1992123036:
               var2 ^= var3 ^ -756768183;
               var3 = (var1 | var4) ^ 1147394387;
            default:
               continue;
         }

         var3 = (var1 | var4) ^ -867822238;
      }
   }

   private void i() {
      int var7 = 1815097819;
      int var6 = -1447716321;
      int var3 = L & -1447716321 ^ N ^ -1551375179;
      int var5 = 0;
      int var4 = (var3 | var6) ^ 399599627;
      A var1 = null;
      int var2 = (
            q((var4 | var6) ^ 1942351642, (var3 | var6) ^ (var4 | var6) ^ 1678468389)
               ^ q((var4 | var6) ^ 1942351643, (var3 | var6) ^ (var4 | var6) ^ 107517496)
         )
         + q((var4 | var6) ^ 1942351640, (var3 | var6) ^ (var4 | var6) ^ 1668022991);
      if (this.b((Keybind)this.I.get())) {
         var5 = (var3 | var6) ^ 912941070;
      } else {
         var5 = (var3 | var6) ^ 772169195;
      }

      label102:
      while (true) {
         switch (var5) {
            case -2079652775:
               var1 = com.hwell.hwelladdon.modules.AutoBuyTarget.EnderPearl;
               var2 = (Integer)this.e.get();
               break label102;
            case -1777304727:
               var4 ^= var5 ^ -1575126804;
               var5 = (var3 | var6) ^ -1930585175;
               break;
            case -1767948214:
               var1 = com.hwell.hwelladdon.modules.AutoBuyTarget.Crystal;
               var2 = (Integer)this.s.get();
               break label102;
            case -1587184001:
               var4 ^= var5 ^ 2010064128;
               var5 = (var3 | var6) ^ 512185045;
               break;
            case -1000366265:
               var4 ^= var5 ^ 1746132528;
               var5 = (var3 | var6) ^ -1205121213;
               break;
            case -958061189:
               if (this.b((Keybind)this.D.get())) {
                  var5 = (var3 | var6) ^ 212192404;
               } else {
                  var5 = (var3 | var6) ^ 971121976;
               }
               break;
            case -875046287:
               var4 ^= var5 ^ 1182074272;
               var5 = (var3 | var6) ^ -1032344617;
               break;
            case -868421035:
               if (this.b((Keybind)this.F.get())) {
                  var5 = (var3 | var6) ^ -167272520;
               } else {
                  var5 = (var3 | var6) ^ 1806549270;
               }
               break;
            case -742660204:
               var4 ^= var5 ^ 620700237;
               var5 = (var3 | var6) ^ 995663620;
               break;
            case -482678614:
               var1 = com.hwell.hwelladdon.modules.AutoBuyTarget.Exp;
               var2 = (Integer)this.A.get();
               break label102;
            case -250054933:
               var4 ^= var5 ^ -1946260253;
               var5 = (var3 | var6) ^ 1797454389;
               break;
            case 196748743:
               var4 ^= var5 ^ 1068967490;
               var5 = (var3 | var6) ^ -1954850154;
               break;
            case 232782996:
               var5 = (var3 | var6) ^ 2042019366;
               break;
            case 1070207400:
               var1 = com.hwell.hwelladdon.modules.AutoBuyTarget.Totem;
               var2 = (Integer)this.j.get();
               break label102;
            case 1167521084:
               if (this.b((Keybind)this.m.get())) {
                  var5 = (var3 | var6) ^ 1557709824;
               } else {
                  var5 = (var3 | var6) ^ -1559125870;
               }
               break;
            case 1588337389:
               var4 ^= var5 ^ -1140112873;
               var5 = (var3 | var6) ^ 830556202;
               break;
            case 1901076950:
               if (!this.b((Keybind)this.k.get())) {
                  break label102;
               }

               var5 = (var3 | var6) ^ -261994773;
               break;
            case 1992745193:
               var1 = com.hwell.hwelladdon.modules.AutoBuyTarget.Obsidian;
               var2 = (Integer)this.o.get();
               break label102;
         }
      }

      var5 = (var3 | var6) ^ 1645456144;

      while (true) {
         label90:
         while (true) {
            switch (var5) {
               case -1795711153:
                  if (var1 != null) {
                     var5 = (var3 | var6) ^ -750052334;
                     continue;
                  }
                  break;
               case -1749911182:
                  this.m(var1, var2);
                  this.J = (boolean)(-(-1));
                  break label90;
               case -1615982225:
                  var4 ^= var5 ^ -235719357;
                  var5 = (var3 | var6) ^ 1766466864;
                  continue;
               case -981095484:
                  this.J = (boolean)(q((var4 | var5 ^ var7) ^ var5 ^ -436059075, (var3 | var5 ^ var7) ^ (var4 | var5 ^ var7) ^ var5 ^ -923378802)
                     + q((var4 | var5 ^ var7) ^ var5 ^ -436059134, (var3 | var5 ^ var7) ^ (var4 | var5 ^ var7) ^ var5 ^ -381618708)
                     + q((var4 | var5 ^ var7) ^ var5 ^ -436059133, (var3 | var5 ^ var7) ^ (var4 | var5 ^ var7) ^ var5 ^ -99654666));
                  break label90;
               case -491140513:
                  var4 ^= var5 ^ 1896196416;
                  var5 = (var3 | var6) ^ -547028510;
                  continue;
               case -260449930:
                  var4 ^= var5 ^ 1673902697;
                  var5 = (var3 | var6) ^ 1779417869;
                  continue;
               case -239728813:
                  var5 = (var3 | var6) ^ 943198651;
                  continue;
               case 584629149:
                  if (var1 == null) {
                     var5 = (var3 | var6) ^ 202095916;
                     continue;
                  }
                  break label90;
               case 787916397:
                  var5 = (var3 | var6) ^ -931456673;
                  continue;
               case 902210336:
                  if (!this.J) {
                     var5 = (var3 | var6) ^ 230974217;
                     continue;
                  }
                  break;
               case 1552000513:
                  return;
               case 1555946135:
                  var4 ^= var5 ^ -360785341;
                  var5 = (var3 | var6) ^ -1589896066;
               default:
                  continue;
            }

            var5 = (var3 | var6) ^ 520384544;
         }

         var5 = (var3 | var6) ^ -1593810712;
      }
   }

   public void onDeactivate() {
      int var4 = 765048193;
      int var1 = L & 765048193 ^ N ^ -1006284494;
      int var3 = 0;
      int var2 = (var1 | var4) ^ 1469534156;
      var3 = (var1 | var4) ^ -466699759;

      while (true) {
         switch (var3) {
            case -894026982:
               var3 = (var1 | var4) ^ -476753763;
               continue;
            case 527649279:
               return;
            case 1111703260:
               var2 ^= var3 ^ 1877733157;
               var3 = (var1 | var4) ^ -1595083258;
               continue;
            case 1538328040:
               this.k();
               if (this.mc.field_1724 != null) {
                  var3 = (var1 | var4) ^ -846886530;
                  continue;
               }
               break;
            case 1544220516:
               this.mc.field_1724.method_7346();
               break;
            case 1914320519:
               var3 = (var1 | var4) ^ -875506983;
               continue;
            case 1951362336:
               if (this.mc.field_1724.field_7512 != this.mc.field_1724.field_7498) {
                  var3 = (var1 | var4) ^ 1965655267;
                  continue;
               }
               break;
            default:
               continue;
         }

         var3 = (var1 | var4) ^ -35880667;
      }
   }

   public AutoBuyShopModule() {
      int var3 = 1258292564;
      int var1 = L & 1258292564 ^ N ^ 1348533351;
      int var2 = (var1 | var3) ^ 1696562188;
      super(
         HwellAddon.HWELLADDON_CUSTOM,
         "hwell-auto-buy-shop",
         "Tự mua đồ bằng phím."
      );
      this.t = this.settings.getDefaultGroup();
      this.x = this.settings.createGroup("Totem");
      this.v = this.settings.createGroup("Crystal");
      this.a = this.settings.createGroup("Exp");
      this.h = this.settings.createGroup("Obsidian");
      this.K = this.settings.createGroup("Ender Pearl");
      this.b = this.settings.createGroup("Delay");
      this.G = this.t
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("click-mode"))
                     .description(
                        "PICKUP = click chuột trái. QUICK_MOVE = shift-click."
                     ))
                  .defaultValue(com.hwell.hwelladdon.modules.InvClickMode.PICKUP))
               .build()
         );
      this.I = this.x
         .add(
            ((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)new meteordevelopment.meteorclient.settings.KeybindSetting.Builder()
                     .name("totem-key"))
                  .defaultValue(Keybind.none()))
               .build()
         );
      this.j = this.x
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("totem-amount"))
                  .defaultValue(1))
               .range(1, q((var2 | var3) ^ -749966673, (var1 | var3) ^ (var2 | var3) ^ -2109548920))
               .noSlider()
               .build()
         );
      this.D = this.v
         .add(
            ((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)new meteordevelopment.meteorclient.settings.KeybindSetting.Builder()
                     .name("crystal-key"))
                  .defaultValue(Keybind.none()))
               .build()
         );
      this.s = this.v
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("crystal-stacks"))
                  .defaultValue(1))
               .range(1, q((var2 | var3) ^ -749966674, (var1 | var3) ^ (var2 | var3) ^ -680881427))
               .noSlider()
               .build()
         );
      this.m = this.a
         .add(
            ((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)new meteordevelopment.meteorclient.settings.KeybindSetting.Builder()
                     .name("exp-key"))
                  .defaultValue(Keybind.none()))
               .build()
         );
      this.A = this.a
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("exp-stacks"))
                  .defaultValue(1))
               .range(1, q((var2 | var3) ^ -749966679, (var1 | var3) ^ (var2 | var3) ^ 210999163))
               .noSlider()
               .build()
         );
      this.F = this.h
         .add(
            ((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)new meteordevelopment.meteorclient.settings.KeybindSetting.Builder()
                     .name("obsidian-key"))
                  .defaultValue(Keybind.none()))
               .build()
         );
      this.o = this.h
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("obsidian-stacks"))
                  .defaultValue(1))
               .range(1, q((var2 | var3) ^ -749966680, (var1 | var3) ^ (var2 | var3) ^ -1002407904))
               .noSlider()
               .build()
         );
      this.k = this.K
         .add(
            ((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)new meteordevelopment.meteorclient.settings.KeybindSetting.Builder()
                     .name("ender-pearl-key"))
                  .defaultValue(Keybind.none()))
               .build()
         );
      this.e = this.K
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("ender-pearl-stacks"))
                  .defaultValue(1))
               .range(1, q((var2 | var3) ^ -749966677, (var1 | var3) ^ (var2 | var3) ^ -1784406948))
               .noSlider()
               .build()
         );
      this.i = this.b
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("action-delay"))
                  .defaultValue(q((var2 | var3) ^ -749966678, (var1 | var3) ^ (var2 | var3) ^ 1922835789)))
               .range(0, q((var2 | var3) ^ -749966683, (var1 | var3) ^ (var2 | var3) ^ 1040925426))
               .noSlider()
               .build()
         );
      this.w = this.b
         .add(
            ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                     .name("shop-command"))
                  .defaultValue("shop open gear"))
               .build()
         );
      this.z = com.hwell.hwelladdon.modules.AutoBuyState.IDLE;
      this.H = new ConcurrentLinkedQueue<>();
   }

   public void k() {
      int var3 = 454263816;
      int var1 = L & 454263816 ^ N ^ -1576437019;
      int var2 = (var1 | var3) ^ -517838927;
      this.z = com.hwell.hwelladdon.modules.AutoBuyState.IDLE;
      p = (boolean)(q((var2 | var3) ^ -1492389169, (var1 | var3) ^ (var2 | var3) ^ -2084790474)
            + q((var2 | var3) ^ -1492389172, (var1 | var3) ^ (var2 | var3) ^ 1936528155)
         ^ q((var2 | var3) ^ -1492389171, (var1 | var3) ^ (var2 | var3) ^ -1681870247));
      this.H.clear();
      this.B = null;
      this.c = q((var2 | var3) ^ -1492389174, (var1 | var3) ^ (var2 | var3) ^ -1148915993)
         - q((var2 | var3) ^ -1492389173, (var1 | var3) ^ (var2 | var3) ^ -1077146462)
         - q((var2 | var3) ^ -1492389176, (var1 | var3) ^ (var2 | var3) ^ 1251684284);
      this.y = -q((var2 | var3) ^ -1492389175, (var1 | var3) ^ (var2 | var3) ^ -985022275)
         ^ q((var2 | var3) ^ -1492389162, (var1 | var3) ^ (var2 | var3) ^ 1648969980);
      this.n = (boolean)(-(
         q((var2 | var3) ^ -1492389161, (var1 | var3) ^ (var2 | var3) ^ -722134839) + q((var2 | var3) ^ -1492389164, (var1 | var3) ^ (var2 | var3) ^ 398152365)
      ));
      this.J = (boolean)(-q((var2 | var3) ^ -1492389163, (var1 | var3) ^ (var2 | var3) ^ 24135726)
         - q((var2 | var3) ^ -1492389166, (var1 | var3) ^ (var2 | var3) ^ -1798130264));
   }

   private static int q(int var0, int var1) {
      int var4 = 207156233;
      int var3 = N ^ 1769122307;
      int var2 = M[var0 ^ (var3 | var4) ^ -2042510928] ^ var1 ^ var0;
      var2 += (var3 | var4) ^ 511264667;
      var2 += (var3 | var4) ^ 511298463;
      var2 += (var3 | var4) ^ 511297209;
      var2 -= (var3 | var4) ^ 511296093;
      var2 ^= (var3 | var4) ^ 511278442;
      var2 -= (var3 | var4) ^ 511309413;
      var2 -= (var3 | var4) ^ 511285474;
      var2 ^= (var3 | var4) ^ 511271286;
      return var2 + ((var3 | var4) ^ 511273001);
   }

   public synchronized void m(A var1, int var2) {
      int var11 = 17660536;
      int var10 = -1865574766;
      int var9 = 1424726591;
      int var8 = 1827007320;
      int var7 = -5837051;
      int var4 = L & 1424726591 ^ N ^ 354364393;
      int var6 = 0;
      int var5 = (var4 | var9) ^ 167875772;
      var6 = (var4 | var9) ^ -805943212;

      while (true) {
         label116:
         while (true) {
            label108:
            while (true) {
               int var10000;
               switch (var6) {
                  case -1858518758:
                     var5 ^= var6 ^ -1864532368;
                     var6 = (var4 | var9) ^ 230527179;
                     continue;
                  case -1420987078:
                     var10000 = q((var5 | var6 ^ var7) ^ var6 ^ -980746685, (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ 390610873)
                        ^ q((var5 | var6 ^ var7) ^ var6 ^ -980746692, (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ 1224443804)
                        ^ q((var5 | var6 ^ var7) ^ var6 ^ -980746691, (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ 240181633);
                     break;
                  case -1324763285:
                     if (this.mc.field_1724 != null) {
                        var6 = (var4 | var9) ^ 2019155322;
                        continue;
                     }
                     break label108;
                  case -1004139347:
                     var10000 = -(
                        q((var5 | var6 ^ var10) ^ var6 ^ -1428060202, (var4 | var6 ^ var10) ^ (var5 | var6 ^ var10) ^ var6 ^ 666542658)
                           - q((var5 | var6 ^ var10) ^ var6 ^ -1428060203, (var4 | var6 ^ var10) ^ (var5 | var6 ^ var10) ^ var6 ^ 1227094982)
                     );
                     break;
                  case -581649760:
                     var5 ^= var6 ^ -1754591328;
                     var6 = (var4 | var9) ^ 1168960264;
                     continue;
                  case -491446875:
                     var5 ^= var6 ^ -1976393541;
                     var6 = (var4 | var9) ^ -1160121454;
                     continue;
                  case -248985216:
                     var5 ^= var6 ^ -1716554594;
                     var6 = (var4 | var9) ^ -709719547;
                     continue;
                  case 2890923:
                     var5 ^= var6 ^ -12166273;
                     var6 = (var4 | var9) ^ 723066744;
                     continue;
                  case 87853514:
                     if (this.mc.method_1562() != null) {
                        var6 = (var4 | var9) ^ 1892132619;
                        continue;
                     }
                     break label108;
                  case 111551045:
                     var6 = (var4 | var9) ^ 2076407541;
                     continue;
                  case 238573620:
                     var6 = (var4 | var9) ^ 1889165350;
                     continue;
                  case 241540889:
                     if (var2 > 0) {
                        var6 = (var4 | var9) ^ -272187867;
                        continue;
                     }
                     break label108;
                  case 995300407:
                     return;
                  case 1441194055:
                     this.B = this.H.poll();
                     this.c = q((var5 | var6 ^ var11) ^ var6 ^ 321211956, (var4 | var6 ^ var11) ^ (var5 | var6 ^ var11) ^ var6 ^ 375741223)
                           - q((var5 | var6 ^ var11) ^ var6 ^ 321211959, (var4 | var6 ^ var11) ^ (var5 | var6 ^ var11) ^ var6 ^ 1320219543)
                        ^ q((var5 | var6 ^ var11) ^ var6 ^ 321211958, (var4 | var6 ^ var11) ^ (var5 | var6 ^ var11) ^ var6 ^ -1830003465);
                     this.y = -q((var5 | var6 ^ var11) ^ var6 ^ 321211961, (var4 | var6 ^ var11) ^ (var5 | var6 ^ var11) ^ var6 ^ -221058721)
                        - q((var5 | var6 ^ var11) ^ var6 ^ 321211960, (var4 | var6 ^ var11) ^ (var5 | var6 ^ var11) ^ var6 ^ -1555161100);
                     this.n = (boolean)(q((var5 | var6 ^ var11) ^ var6 ^ 321211963, (var4 | var6 ^ var11) ^ (var5 | var6 ^ var11) ^ var6 ^ 1523065848)
                        ^ q((var5 | var6 ^ var11) ^ var6 ^ 321211962, (var4 | var6 ^ var11) ^ (var5 | var6 ^ var11) ^ var6 ^ -1393793066)
                        ^ q((var5 | var6 ^ var11) ^ var6 ^ 321211965, (var4 | var6 ^ var11) ^ (var5 | var6 ^ var11) ^ var6 ^ 1407970025));
                     if (this.mc.field_1724.field_7512 != this.mc.field_1724.field_7498) {
                        var6 = (var4 | var9) ^ -1672813926;
                     } else {
                        var6 = (var4 | var9) ^ -1881721153;
                     }
                     continue;
                  case 1601249154:
                     return;
                  case 1787499509:
                     var5 ^= var6 ^ -1627381061;
                     var6 = (var4 | var9) ^ 563011773;
                     continue;
                  case 1933733876:
                     this.H.add(new AutoBuyEntry(var1, var2));
                     if (this.z == com.hwell.hwelladdon.modules.AutoBuyState.IDLE) {
                        var6 = (var4 | var9) ^ 2127815572;
                        continue;
                     }
                     break label116;
                  default:
                     continue;
               }

               var5 ^= -1553082116;
               int var3 = var10000;
               if (var3 != 0) {
                  var6 = (var4 | var9) ^ 1456504724;
               } else {
                  var6 = (var4 | var9) ^ 435739396;
               }

               while (true) {
                  switch (var6) {
                     case -1773030294:
                        var6 = (var4 | var9) ^ 1190235736;
                        continue;
                     case -1458281563:
                        var5 ^= var6 ^ -1148205733;
                        break;
                     case -1365793637:
                        switch (var5) {
                           case -2057023175:
                              var6 = (var4 | var9) ^ -672424806;
                              continue;
                           case 436741550:
                              var6 = (var4 | var9) ^ 460202020;
                              continue;
                           case 1100642015:
                           default:
                              var6 = (var4 | var9) ^ -1670991840;
                              continue;
                        }
                     case -493269217:
                        var5 ^= var6 ^ -702976727;
                        break;
                     case 662361667:
                        this.c();
                        this.z = com.hwell.hwelladdon.modules.AutoBuyState.WAIT_SHOP;
                        break label116;
                     case 940470631:
                        p = (boolean)(q((var5 | var6 ^ var8) ^ var6 ^ -707945821, (var4 | var6 ^ var8) ^ (var5 | var6 ^ var8) ^ var6 ^ -44456198)
                              + q((var5 | var6 ^ var8) ^ var6 ^ -707945822, (var4 | var6 ^ var8) ^ (var5 | var6 ^ var8) ^ var6 ^ 1681585323)
                           ^ q((var5 | var6 ^ var8) ^ var6 ^ -707945819, (var4 | var6 ^ var8) ^ (var5 | var6 ^ var8) ^ var6 ^ -1888028075));
                        this.z = com.hwell.hwelladdon.modules.AutoBuyState.CLICK_ITEM;
                        break label116;
                     case 1704058651:
                        var5 ^= var6 ^ -977627314;
                     case 674201771:
                        var6 = (var4 | var9) ^ -798467164;
                        continue;
                     case 1728521275:
                        var5 ^= var6 ^ 1401357837;
                        var6 = (var4 | var9) ^ 1501899132;
                     default:
                        continue;
                  }

                  var6 = (var4 | var9) ^ -391230635;
               }
            }

            var6 = (var4 | var9) ^ 343207114;
         }

         var6 = (var4 | var9) ^ -1549056609;
      }
   }

   private boolean n(int var1) {
      int var8 = -1330865455;
      int var7 = -870626592;
      int var6 = -1632655794;
      int var3 = L & -1632655794 ^ N ^ -1099657584;
      int var5 = 0;
      int var4 = (var3 | var6) ^ 1937950165;
      var5 = (var3 | var6) ^ -1841524242;

      while (true) {
         label72:
         while (true) {
            label66:
            while (true) {
               class_1713 var10000;
               switch (var5) {
                  case -2035733556:
                     var4 ^= var5 ^ -1326730513;
                     var5 = (var3 | var6) ^ -1924457743;
                     continue;
                  case -1202869718:
                     if (var1 >= 0) {
                        var5 = (var3 | var6) ^ -985879699;
                        continue;
                     }
                     break label72;
                  case -1118189333:
                     if (var1 < this.mc.field_1724.field_7512.field_7761.size()) {
                        var5 = (var3 | var6) ^ 331586020;
                        continue;
                     }
                     break label72;
                  case -1064639500:
                     if (this.G.get() == com.hwell.hwelladdon.modules.InvClickMode.PICKUP) {
                        var5 = (var3 | var6) ^ 516827701;
                     } else {
                        var5 = (var3 | var6) ^ -723705459;
                     }
                     continue;
                  case -1053696918:
                     var4 ^= var5 ^ 413165166;
                     var5 = (var3 | var6) ^ -1456407021;
                     continue;
                  case -868454469:
                     var4 ^= var5 ^ 439821824;
                     var5 = (var3 | var6) ^ 527766955;
                     continue;
                  case 186832850:
                     var4 ^= var5 ^ -759992874;
                     var5 = (var3 | var6) ^ -934941632;
                     continue;
                  case 286686785:
                     var4 ^= var5 ^ -1770338353;
                     var5 = (var3 | var6) ^ 1739742325;
                     continue;
                  case 398072351:
                     var10000 = class_1713.field_7794;
                     break;
                  case 449010994:
                     var5 = (var3 | var6) ^ 1655062196;
                     continue;
                  case 714126565:
                     var4 ^= var5 ^ -1194079082;
                     var5 = (var3 | var6) ^ -235091264;
                     continue;
                  case 771964063:
                     return (boolean)(q((var4 | var5 ^ var8) ^ var5 ^ 142927447, (var3 | var5 ^ var8) ^ (var4 | var5 ^ var8) ^ var5 ^ -927421605)
                        - q((var4 | var5 ^ var8) ^ var5 ^ 142927446, (var3 | var5 ^ var8) ^ (var4 | var5 ^ var8) ^ var5 ^ -923527651)
                        - q((var4 | var5 ^ var8) ^ var5 ^ 142927433, (var3 | var5 ^ var8) ^ (var4 | var5 ^ var8) ^ var5 ^ -702273551));
                  case 1304651697:
                     if (this.mc.field_1724 != null) {
                        var5 = (var3 | var6) ^ -1879014293;
                        continue;
                     }
                     break label66;
                  case 1305499070:
                     if (this.mc.field_1761 != null) {
                        var5 = (var3 | var6) ^ -823556066;
                        continue;
                     }
                     break label66;
                  case 1342140980:
                     var5 = (var3 | var6) ^ -1842371615;
                     continue;
                  case 1387588782:
                     return (boolean)((
                           q((var4 | var5 ^ var7) ^ var5 ^ 1433628393, (var3 | var5 ^ var7) ^ (var4 | var5 ^ var7) ^ var5 ^ 1177568335)
                              ^ q((var4 | var5 ^ var7) ^ var5 ^ 1433628394, (var3 | var5 ^ var7) ^ (var4 | var5 ^ var7) ^ var5 ^ -1036163334)
                        )
                        - q((var4 | var5 ^ var7) ^ var5 ^ 1433628395, (var3 | var5 ^ var7) ^ (var4 | var5 ^ var7) ^ var5 ^ -1218940833));
                  case 1993279564:
                     var10000 = class_1713.field_7790;
                     break;
                  default:
                     continue;
               }

               var4 ^= -670578880;
               class_1713 var2 = var10000;
               this.mc
                  .field_1761
                  .method_2906(
                     this.mc.field_1724.field_7512.field_7763,
                     var1,
                     q((var4 | var6) ^ 1721207762, (var3 | var6) ^ (var4 | var6) ^ 1392919560)
                        + q((var4 | var6) ^ 1721207763, (var3 | var6) ^ (var4 | var6) ^ 1023339301)
                        - q((var4 | var6) ^ 1721207760, (var3 | var6) ^ (var4 | var6) ^ 3756666),
                     var2,
                     this.mc.field_1724
                  );
               return (boolean)(q((var4 | var6) ^ 1721207761, (var3 | var6) ^ (var4 | var6) ^ -772921688)
                  - q((var4 | var6) ^ 1721207774, (var3 | var6) ^ (var4 | var6) ^ 542261289)
                  - q((var4 | var6) ^ 1721207775, (var3 | var6) ^ (var4 | var6) ^ 214078861));
            }

            var5 = (var3 | var6) ^ -177257798;
         }

         var5 = (var3 | var6) ^ 1498865043;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @EventHandler
   private void o(Post var1) {
      int var24 = -267179013;
      int var23 = 1210312092;
      int var22 = -1078647766;
      int var21 = 311406070;
      int var20 = 693547069;
      int var19 = -140559623;
      int var18 = 998654162;
      int var17 = 1225938982;
      int var16 = 612596659;
      int var15 = 148710852;
      int var14 = 1140203781;
      int var13 = -1098939250;
      int var12 = 2122047206;
      int var11 = -2122317846;
      int var10 = 276281087;
      int var9 = -296255897;
      int var8 = 697619331;
      int var7 = 1209759240;
      int var4 = L & 1140203781 ^ N ^ 1156493949;
      int var6 = 0;
      int var5 = (var4 | var14) ^ 2058063282;
      var6 = (var4 | var14) ^ 1644620931;

      while (true) {
         label694:
         while (true) {
            label684:
            while (true) {
               label674:
               while (true) {
                  label664:
                  while (true) {
                     int var10000;
                     switch (var6) {
                        case -2108129238:
                           var5 ^= var6 ^ -1930036847;
                           var6 = (var4 | var14) ^ 1701035328;
                           continue;
                        case -1661630808:
                           var5 ^= var6 ^ 786628684;
                           var6 = (var4 | var14) ^ -1449457160;
                           continue;
                        case -1205544605:
                           var6 = (var4 | var14) ^ 1499605078;
                           continue;
                        case -1140690326:
                           var5 ^= var6 ^ -1747298376;
                           var6 = (var4 | var14) ^ -2038511556;
                           continue;
                        case -1031151889:
                           p = (boolean)((
                                 q((var5 | var6 ^ var11) ^ var6 ^ 491706395, (var4 | var6 ^ var11) ^ (var5 | var6 ^ var11) ^ var6 ^ 565019841)
                                    ^ q((var5 | var6 ^ var11) ^ var6 ^ 491706394, (var4 | var6 ^ var11) ^ (var5 | var6 ^ var11) ^ var6 ^ -1902711491)
                              )
                              + q((var5 | var6 ^ var11) ^ var6 ^ 491706397, (var4 | var6 ^ var11) ^ (var5 | var6 ^ var11) ^ var6 ^ 1945500632));
                           return;
                        case -854465226:
                           var5 ^= var6 ^ 153604141;
                           var6 = (var4 | var14) ^ 1182437972;
                           continue;
                        case -764648369:
                           if (this.z != com.hwell.hwelladdon.modules.AutoBuyState.IDLE) {
                              var6 = (var4 | var14) ^ -1703552539;
                              continue;
                           }
                           break label664;
                        case -511527854:
                           var6 = (var4 | var14) ^ 1289177002;
                           continue;
                        case -492842569:
                           switch (var5) {
                              case -1286969631:
                                 var6 = (var4 | var14) ^ -2011672951;
                                 continue;
                              case 26682569:
                              default:
                                 var6 = (var4 | var14) ^ 138691237;
                                 continue;
                              case 739698570:
                                 var6 = (var4 | var14) ^ 1280901414;
                                 continue;
                           }
                        case -202431682:
                           var5 ^= var6 ^ 180897071;
                           break label694;
                        case -62716625:
                           this.c = this.c
                              + q((var5 | var6 ^ var22) ^ var6 ^ -2087937540, (var4 | var6 ^ var22) ^ (var5 | var6 ^ var22) ^ var6 ^ -1118484994)
                              - q((var5 | var6 ^ var22) ^ var6 ^ -2087937537, (var4 | var6 ^ var22) ^ (var5 | var6 ^ var22) ^ var6 ^ 2088966239)
                              + q((var5 | var6 ^ var22) ^ var6 ^ -2087937538, (var4 | var6 ^ var22) ^ (var5 | var6 ^ var22) ^ var6 ^ 1623155925);
                           return;
                        case -41310837:
                           var10000 = q((var5 | var6 ^ var13) ^ var6 ^ -1840303279, (var4 | var6 ^ var13) ^ (var5 | var6 ^ var13) ^ var6 ^ -1693707408)
                              - q((var5 | var6 ^ var13) ^ var6 ^ -1840303280, (var4 | var6 ^ var13) ^ (var5 | var6 ^ var13) ^ var6 ^ 429319272)
                              - q((var5 | var6 ^ var13) ^ var6 ^ -1840303277, (var4 | var6 ^ var13) ^ (var5 | var6 ^ var13) ^ var6 ^ 1493164578);
                           break;
                        case 198558873:
                           var10000 = -q((var5 | var6 ^ var23) ^ var6 ^ 1678987845, (var4 | var6 ^ var23) ^ (var5 | var6 ^ var23) ^ var6 ^ -780147251)
                              - q((var5 | var6 ^ var23) ^ var6 ^ 1678987844, (var4 | var6 ^ var23) ^ (var5 | var6 ^ var23) ^ var6 ^ 970521425);
                           break;
                        case 435257652:
                           if (this.mc.field_1724 != null) {
                              var6 = (var4 | var14) ^ -1009535788;
                              continue;
                           }
                           break label684;
                        case 444499435:
                           var5 ^= var6 ^ 1351757447;
                           var6 = (var4 | var14) ^ -1182878888;
                           continue;
                        case 513069303:
                           this.i();
                           if (this.z == com.hwell.hwelladdon.modules.AutoBuyState.IDLE) {
                              var6 = (var4 | var14) ^ 1636427868;
                           } else {
                              var6 = (var4 | var14) ^ 359468338;
                           }
                           continue;
                        case 580208097:
                           if (this.mc.field_1687 != null) {
                              var6 = (var4 | var14) ^ -105910883;
                              continue;
                           }
                           break label684;
                        case 632865078:
                           return;
                        case 815147863:
                           if (this.c < (Integer)this.i.get()) {
                              var6 = (var4 | var14) ^ 729834971;
                           } else {
                              var6 = (var4 | var14) ^ -1226405759;
                           }
                           continue;
                        case 924854813:
                           this.k();
                           break label664;
                        case 934177937:
                           var5 ^= var6 ^ -435188388;
                           break label674;
                        case 1032716259:
                           this.c = -q((var5 | var6 ^ var12) ^ var6 ^ 2051239407, (var4 | var6 ^ var12) ^ (var5 | var6 ^ var12) ^ var6 ^ 1985729116)
                              - q((var5 | var6 ^ var12) ^ var6 ^ 2051239406, (var4 | var6 ^ var12) ^ (var5 | var6 ^ var12) ^ var6 ^ 1738601798);
                           if (this.mc.field_1724.field_7512 != this.mc.field_1724.field_7498) {
                              var6 = (var4 | var14) ^ 362389455;
                           } else {
                              var6 = (var4 | var14) ^ -940236835;
                           }
                           continue;
                        case 1226364874:
                           var6 = (var4 | var14) ^ 1582279809;
                           continue;
                        case 1349978220:
                           var5 ^= var6 ^ -1350167660;
                           var6 = (var4 | var14) ^ -2018219880;
                           continue;
                        case 1486267960:
                           break label674;
                        case 1852764792:
                           var5 ^= var6 ^ 1169610666;
                           var6 = (var4 | var14) ^ 1881319726;
                           continue;
                        case 1855611013:
                           var5 ^= var6 ^ 2047429173;
                           var6 = (var4 | var14) ^ 1264666336;
                           continue;
                        case 1941122834:
                           var5 ^= var6 ^ 614805097;
                           break label694;
                        default:
                           continue;
                     }

                     var5 ^= -451108149;
                     int var2 = var10000;
                     if (this.z != com.hwell.hwelladdon.modules.AutoBuyState.WAIT_SHOP) {
                        var6 = (var4 | var14) ^ 1353941842;
                     } else {
                        var6 = (var4 | var14) ^ -1752590515;
                     }

                     while (true) {
                        label613:
                        while (true) {
                           label605:
                           while (true) {
                              label567:
                              while (true) {
                                 label550:
                                 while (true) {
                                    label546:
                                    while (true) {
                                       label529:
                                       while (true) {
                                          label486: {
                                             label485:
                                             while (true) {
                                                switch (var6) {
                                                   case -1992995641:
                                                      if (this.B == null) {
                                                         var6 = (var4 | var14) ^ -2022663528;
                                                      } else {
                                                         var6 = (var4 | var14) ^ 280027376;
                                                      }
                                                      continue;
                                                   case -1921768717:
                                                      if (this.B.a == com.hwell.hwelladdon.modules.AutoBuyTarget.EnderPearl) {
                                                         var6 = (var4 | var14) ^ -1344219380;
                                                      } else {
                                                         var6 = (var4 | var14) ^ -2103399245;
                                                      }
                                                      continue;
                                                   case -1842595639:
                                                      var5 ^= var6 ^ -1284261270;
                                                      var6 = (var4 | var14) ^ 290978959;
                                                      continue;
                                                   case -1754121722:
                                                      this.z = com.hwell.hwelladdon.modules.AutoBuyState.CONFIRM;
                                                      break label567;
                                                   case -1569970038:
                                                      var5 ^= var6 ^ 561824845;
                                                      var6 = (var4 | var14) ^ 1012789364;
                                                      continue;
                                                   case -1547599159:
                                                      this.z = com.hwell.hwelladdon.modules.AutoBuyState.DECIDE;
                                                      break label567;
                                                   case -1409639183:
                                                      var5 ^= var6 ^ 1284113295;
                                                      var6 = (var4 | var14) ^ -1654624028;
                                                      continue;
                                                   case -1381933214:
                                                      var10000 = q(
                                                               (var5 | var6 ^ var9) ^ var6 ^ 2121241417,
                                                               (var4 | var6 ^ var9) ^ (var5 | var6 ^ var9) ^ var6 ^ -1996129029
                                                            )
                                                            - q(
                                                               (var5 | var6 ^ var9) ^ var6 ^ 2121241418,
                                                               (var4 | var6 ^ var9) ^ (var5 | var6 ^ var9) ^ var6 ^ 106993306
                                                            )
                                                         ^ q(
                                                            (var5 | var6 ^ var9) ^ var6 ^ 2121241419,
                                                            (var4 | var6 ^ var9) ^ (var5 | var6 ^ var9) ^ var6 ^ -179066537
                                                         );
                                                      break label485;
                                                   case -1330326783:
                                                      if (this.B == null) {
                                                         break label613;
                                                      }

                                                      var6 = (var4 | var14) ^ 1230359899;
                                                      continue;
                                                   case -1318023430:
                                                      var5 ^= var6 ^ 1442845060;
                                                      var6 = (var4 | var14) ^ 519487177;
                                                      continue;
                                                   case -1276835074:
                                                      if (this.n(
                                                         q(
                                                                  (var5 | var6 ^ var24) ^ var6 ^ 1478672932,
                                                                  (var4 | var6 ^ var24) ^ (var5 | var6 ^ var24) ^ var6 ^ -1261015324
                                                               )
                                                               - q(
                                                                  (var5 | var6 ^ var24) ^ var6 ^ 1478672933,
                                                                  (var4 | var6 ^ var24) ^ (var5 | var6 ^ var24) ^ var6 ^ 1798832542
                                                               )
                                                            ^ q(
                                                               (var5 | var6 ^ var24) ^ var6 ^ 1478672934,
                                                               (var4 | var6 ^ var24) ^ (var5 | var6 ^ var24) ^ var6 ^ -2115447619
                                                            )
                                                      )) {
                                                         var6 = (var4 | var14) ^ 1989057556;
                                                      } else {
                                                         var6 = (var4 | var14) ^ -1355841987;
                                                      }
                                                      continue;
                                                   case -1268179972:
                                                      if ((
                                                            this.y = this.y
                                                               + (
                                                                  -q(
                                                                        (var5 | var6 ^ var19) ^ var6 ^ 1470551999,
                                                                        (var4 | var6 ^ var19) ^ (var5 | var6 ^ var19) ^ var6 ^ -516353343
                                                                     )
                                                                     ^ q(
                                                                        (var5 | var6 ^ var19) ^ var6 ^ 1470551984,
                                                                        (var4 | var6 ^ var19) ^ (var5 | var6 ^ var19) ^ var6 ^ -1557704179
                                                                     )
                                                               )
                                                         )
                                                         > -(
                                                            q(
                                                                  (var5 | var6 ^ var19) ^ var6 ^ 1470551985,
                                                                  (var4 | var6 ^ var19) ^ (var5 | var6 ^ var19) ^ var6 ^ 485078799
                                                               )
                                                               - q(
                                                                  (var5 | var6 ^ var19) ^ var6 ^ 1470551986,
                                                                  (var4 | var6 ^ var19) ^ (var5 | var6 ^ var19) ^ var6 ^ 744523327
                                                               )
                                                         )) {
                                                         var6 = (var4 | var14) ^ 1098665983;
                                                      } else {
                                                         var6 = (var4 | var14) ^ 1812488135;
                                                      }
                                                      continue;
                                                   case -1261485676:
                                                      var5 ^= var6 ^ -1761231058;
                                                      var6 = (var4 | var14) ^ -811698613;
                                                      continue;
                                                   case -1059240455:
                                                      var5 ^= var6 ^ -511522982;
                                                      var6 = (var4 | var14) ^ 678885965;
                                                      continue;
                                                   case -912856202:
                                                      return;
                                                   case -872869600:
                                                      var5 ^= var6 ^ -1085177418;
                                                      var6 = (var4 | var14) ^ 353311455;
                                                      continue;
                                                   case -854878508:
                                                      this.k();
                                                      return;
                                                   case -821436489:
                                                      this.k();
                                                      break label567;
                                                   case -818674689:
                                                      this.k();
                                                      break label567;
                                                   case -807947893:
                                                      this.z = com.hwell.hwelladdon.modules.AutoBuyState.DECIDE;
                                                      return;
                                                   case -785913755:
                                                      var10000 = -(
                                                         -q(
                                                            (var5 | var6 ^ -1831745184) ^ var6 ^ 48833615,
                                                            (var4 | var6 ^ -1831745184) ^ (var5 | var6 ^ -1831745184) ^ var6 ^ 88830502
                                                         )
                                                      );
                                                      break label485;
                                                   case -736642373:
                                                      var5 ^= var6 ^ 1305984943;
                                                      var6 = (var4 | var14) ^ 714006852;
                                                      continue;
                                                   case -724036726:
                                                      var5 ^= var6 ^ -923764259;
                                                      var6 = (var4 | var14) ^ -1258376704;
                                                      continue;
                                                   case -671455018:
                                                      var5 ^= var6 ^ 1568384242;
                                                      var6 = (var4 | var14) ^ -222158480;
                                                      continue;
                                                   case -665523838:
                                                      switch (this.z) {
                                                         case SET_11:
                                                            var6 = (var4 | var14) ^ -1510828974;
                                                            continue;
                                                         case DECIDE:
                                                            var6 = (var4 | var14) ^ -1408432799;
                                                            continue;
                                                         case CLICK_ITEM:
                                                            var6 = (var4 | var14) ^ 563142741;
                                                            continue;
                                                         case IDLE:
                                                            var6 = (var4 | var14) ^ 212367300;
                                                            continue;
                                                         case WAIT_SHOP:
                                                            var6 = (var4 | var14) ^ 433130096;
                                                            continue;
                                                         default:
                                                            break label567;
                                                      }
                                                   case -570033691:
                                                      var5 ^= var6 ^ -1431475853;
                                                      var6 = (var4 | var14) ^ 112073595;
                                                      continue;
                                                   case -426304173:
                                                      this.z = com.hwell.hwelladdon.modules.AutoBuyState.SET_11;
                                                      break label567;
                                                   case -327222534:
                                                      var5 ^= var6 ^ -745583482;
                                                      var6 = (var4 | var14) ^ -1549564875;
                                                      continue;
                                                   case -215823685:
                                                      if (this.B.a == com.hwell.hwelladdon.modules.AutoBuyTarget.Totem) {
                                                         var6 = (var4 | var14) ^ 891324707;
                                                      } else {
                                                         var6 = (var4 | var14) ^ 529686242;
                                                      }
                                                      continue;
                                                   case -111689468:
                                                      var5 ^= var6 ^ 1620558864;
                                                      var6 = (var4 | var14) ^ 1897075860;
                                                      continue;
                                                   case -100512565:
                                                      var5 ^= var6 ^ 876125150;
                                                      var6 = (var4 | var14) ^ -1999263988;
                                                      continue;
                                                   case -74688433:
                                                      var5 ^= var6 ^ -876503318;
                                                      var6 = (var4 | var14) ^ -1224934557;
                                                      continue;
                                                   case -58198225:
                                                      var5 ^= var6 ^ -590171397;
                                                      var6 = (var4 | var14) ^ -1272914884;
                                                      continue;
                                                   case -30968592:
                                                      var5 ^= var6 ^ 6791628;
                                                      var6 = (var4 | var14) ^ 453435551;
                                                      continue;
                                                   case 60626204:
                                                      var5 ^= var6 ^ 583178175;
                                                      var6 = (var4 | var14) ^ -1429174830;
                                                      continue;
                                                   case 182745379:
                                                      var10000 = q(
                                                            (var5 | var6 ^ var17) ^ var6 ^ -785665240,
                                                            (var4 | var6 ^ var17) ^ (var5 | var6 ^ var17) ^ var6 ^ 1110419056
                                                         )
                                                         - q(
                                                            (var5 | var6 ^ var17) ^ var6 ^ -785665065,
                                                            (var4 | var6 ^ var17) ^ (var5 | var6 ^ var17) ^ var6 ^ 1429941937
                                                         )
                                                         - q(
                                                            (var5 | var6 ^ var17) ^ var6 ^ -785665066,
                                                            (var4 | var6 ^ var17) ^ (var5 | var6 ^ var17) ^ var6 ^ 2085418578
                                                         );
                                                      break;
                                                   case 188823458:
                                                      if (!this.n) {
                                                         var6 = (var4 | var14) ^ -804392634;
                                                      } else {
                                                         var6 = (var4 | var14) ^ -897064115;
                                                      }
                                                      continue;
                                                   case 200103693:
                                                      var10000 = q(
                                                            (var5 | var6 ^ var7) ^ var6 ^ -668755166,
                                                            (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ 1326430919
                                                         )
                                                         ^ q(
                                                            (var5 | var6 ^ var7) ^ var6 ^ -668755167,
                                                            (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ 1834665249
                                                         )
                                                         ^ q(
                                                            (var5 | var6 ^ var7) ^ var6 ^ -668755168,
                                                            (var4 | var6 ^ var7) ^ (var5 | var6 ^ var7) ^ var6 ^ 653720193
                                                         );
                                                      break label485;
                                                   case 226095523:
                                                      var5 ^= var6 ^ -2114592139;
                                                      var6 = (var4 | var14) ^ 266793247;
                                                      continue;
                                                   case 281150749:
                                                      var5 ^= var6 ^ 162867546;
                                                      break label529;
                                                   case 343847435:
                                                      var5 ^= var6 ^ 185314381;
                                                      break label529;
                                                   case 398498654:
                                                      this.c();
                                                      break label567;
                                                   case 402600560:
                                                      var5 ^= var6 ^ 1084054620;
                                                      var6 = (var4 | var14) ^ 478295809;
                                                      continue;
                                                   case 461040698:
                                                      return;
                                                   case 465815605:
                                                      var5 ^= var6 ^ 1312186583;
                                                      var6 = (var4 | var14) ^ 1619886477;
                                                      continue;
                                                   case 534792423:
                                                      this.g();
                                                      break label546;
                                                   case 641648964:
                                                      switch (var5) {
                                                         case -1367821210:
                                                            var6 = (var4 | var14) ^ 1563843228;
                                                            continue;
                                                         case -2276435:
                                                            var6 = (var4 | var14) ^ 1871306684;
                                                            continue;
                                                         case 778155888:
                                                         default:
                                                            var6 = (var4 | var14) ^ 1798662314;
                                                            continue;
                                                      }
                                                   case 650196779:
                                                      var5 ^= var6 ^ 1588561164;
                                                      break label605;
                                                   case 725937893:
                                                      var6 = (var4 | var14) ^ 118428814;
                                                      continue;
                                                   case 849518828:
                                                      var6 = (var4 | var14) ^ 450683290;
                                                      continue;
                                                   case 903974336:
                                                      var6 = (var4 | var14) ^ 1815607017;
                                                      continue;
                                                   case 982196808:
                                                      var5 ^= var6 ^ 1844005988;
                                                      var6 = (var4 | var14) ^ -1262260664;
                                                      continue;
                                                   case 1189000683:
                                                      switch (this.B.a) {
                                                         case Obsidian:
                                                            var6 = (var4 | var14) ^ -371501698;
                                                            continue;
                                                         case Exp:
                                                            var6 = (var4 | var14) ^ 734192329;
                                                            continue;
                                                         case Totem:
                                                            var6 = (var4 | var14) ^ 2020243627;
                                                            continue;
                                                         case Crystal:
                                                            var6 = (var4 | var14) ^ 930798791;
                                                            continue;
                                                         case EnderPearl:
                                                            var6 = (var4 | var14) ^ -1154865074;
                                                            continue;
                                                         default:
                                                            var6 = (var4 | var14) ^ -644135619;
                                                            continue;
                                                      }
                                                   case 1202363843:
                                                      throw new MatchException(null, null);
                                                   case 1249888022:
                                                      var6 = (var4 | var14) ^ -884752714;
                                                      continue;
                                                   case 1260877056:
                                                      var5 ^= var6 ^ 808218930;
                                                      var6 = (var4 | var14) ^ 1679238480;
                                                      continue;
                                                   case 1261110465:
                                                      this.B = this.H.poll();
                                                      this.n = (boolean)(-(
                                                         q(
                                                               (var5 | var6 ^ var15) ^ var6 ^ 552360702,
                                                               (var4 | var6 ^ var15) ^ (var5 | var6 ^ var15) ^ var6 ^ -1993269229
                                                            )
                                                            - q(
                                                               (var5 | var6 ^ var15) ^ var6 ^ 552360697,
                                                               (var4 | var6 ^ var15) ^ (var5 | var6 ^ var15) ^ var6 ^ -1204221734
                                                            )
                                                      ));
                                                      this.z = com.hwell.hwelladdon.modules.AutoBuyState.CLICK_ITEM;
                                                      break label546;
                                                   case 1284354416:
                                                      var5 ^= var6 ^ 1842492371;
                                                      var6 = (var4 | var14) ^ -698993963;
                                                      continue;
                                                   case 1322771604:
                                                      var5 ^= var6 ^ -1717952570;
                                                      var6 = (var4 | var14) ^ -326805583;
                                                      continue;
                                                   case 1345687422:
                                                      var5 ^= var6 ^ 1902775773;
                                                      var6 = (var4 | var14) ^ 1880767162;
                                                      continue;
                                                   case 1353903618:
                                                      var5 ^= var6 ^ 733604400;
                                                      var6 = (var4 | var14) ^ 819751286;
                                                      continue;
                                                   case 1366920435:
                                                      var10000 = -q(
                                                            (var5 | var6 ^ var21) ^ var6 ^ -1967765766,
                                                            (var4 | var6 ^ var21) ^ (var5 | var6 ^ var21) ^ var6 ^ 1014109173
                                                         )
                                                         + q(
                                                            (var5 | var6 ^ var21) ^ var6 ^ -1967765767,
                                                            (var4 | var6 ^ var21) ^ (var5 | var6 ^ var21) ^ var6 ^ -201154523
                                                         );
                                                      break;
                                                   case 1401001978:
                                                      var10000 = q(
                                                            (var5 | var6 ^ var10) ^ var6 ^ -2142282788,
                                                            (var4 | var6 ^ var10) ^ (var5 | var6 ^ var10) ^ var6 ^ -1729576301
                                                         )
                                                         ^ q(
                                                            (var5 | var6 ^ var10) ^ var6 ^ -2142282787,
                                                            (var4 | var6 ^ var10) ^ (var5 | var6 ^ var10) ^ var6 ^ -2092428432
                                                         )
                                                         ^ q(
                                                            (var5 | var6 ^ var10) ^ var6 ^ -2142282786,
                                                            (var4 | var6 ^ var10) ^ (var5 | var6 ^ var10) ^ var6 ^ -278433646
                                                         );
                                                      break label485;
                                                   case 1401359214:
                                                      var5 ^= var6 ^ 715647436;
                                                      var6 = (var4 | var14) ^ -1302231359;
                                                      continue;
                                                   case 1516735970:
                                                      break label605;
                                                   case 1626443048:
                                                      if (!this.H.isEmpty()) {
                                                         var6 = (var4 | var14) ^ 725975989;
                                                      } else {
                                                         var6 = (var4 | var14) ^ 818944183;
                                                      }
                                                      continue;
                                                   case 1630243885:
                                                      if (this.B.b <= 0) {
                                                         break label613;
                                                      }

                                                      var6 = (var4 | var14) ^ -2114641540;
                                                      continue;
                                                   case 1646684103:
                                                      var5 ^= var6 ^ 2114850192;
                                                      var6 = (var4 | var14) ^ -938318007;
                                                      continue;
                                                   case 1684353877:
                                                      var5 ^= var6 ^ 1415075705;
                                                      var6 = (var4 | var14) ^ 1890998805;
                                                      continue;
                                                   case 1694618494:
                                                      this.z = com.hwell.hwelladdon.modules.AutoBuyState.CONFIRM;
                                                      break label567;
                                                   case 1735744182:
                                                      if (this.y
                                                            % (
                                                               q(
                                                                        (var5 | var6 ^ var16) ^ var6 ^ -1866802991,
                                                                        (var4 | var6 ^ var16) ^ (var5 | var6 ^ var16) ^ var6 ^ -1487419557
                                                                     )
                                                                     - q(
                                                                        (var5 | var6 ^ var16) ^ var6 ^ -1866802986,
                                                                        (var4 | var6 ^ var16) ^ (var5 | var6 ^ var16) ^ var6 ^ -714237716
                                                                     )
                                                                  ^ q(
                                                                     (var5 | var6 ^ var16) ^ var6 ^ -1866802985,
                                                                     (var4 | var6 ^ var16) ^ (var5 | var6 ^ var16) ^ var6 ^ 1710681490
                                                                  )
                                                            )
                                                         != 0) {
                                                         break label567;
                                                      }

                                                      var6 = (var4 | var14) ^ 1310122103;
                                                      continue;
                                                   case 1784869510:
                                                      this.B.b = this.B.b
                                                         - (
                                                            -q(
                                                                  (var5 | var6 ^ var8) ^ var6 ^ 229451917,
                                                                  (var4 | var6 ^ var8) ^ (var5 | var6 ^ var8) ^ var6 ^ 453438817
                                                               )
                                                               ^ q(
                                                                  (var5 | var6 ^ var8) ^ var6 ^ 229451906,
                                                                  (var4 | var6 ^ var8) ^ (var5 | var6 ^ var8) ^ var6 ^ 234549468
                                                               )
                                                         );
                                                      break label550;
                                                   case 1788907832:
                                                      var10000 = q(
                                                               (var5 | var6 ^ var20) ^ var6 ^ -1183949560,
                                                               (var4 | var6 ^ var20) ^ (var5 | var6 ^ var20) ^ var6 ^ 1624148212
                                                            )
                                                            - q(
                                                               (var5 | var6 ^ var20) ^ var6 ^ -1183949559,
                                                               (var4 | var6 ^ var20) ^ (var5 | var6 ^ var20) ^ var6 ^ -1571053120
                                                            )
                                                         ^ q(
                                                            (var5 | var6 ^ var20) ^ var6 ^ -1183949546,
                                                            (var4 | var6 ^ var20) ^ (var5 | var6 ^ var20) ^ var6 ^ -277759189
                                                         );
                                                      break label485;
                                                   case 1799851335:
                                                      var5 ^= var6 ^ -409301613;
                                                      var6 = (var4 | var14) ^ 1026152540;
                                                      continue;
                                                   case 1861777256:
                                                      this.z = com.hwell.hwelladdon.modules.AutoBuyState.CLICK_ITEM;
                                                      break label567;
                                                   case 1947311272:
                                                      if (this.B != null) {
                                                         var6 = (var4 | var14) ^ 56206485;
                                                         continue;
                                                      }
                                                      break label550;
                                                   case 2002721395:
                                                      var5 ^= var6 ^ -2145421794;
                                                      var6 = (var4 | var14) ^ -159166652;
                                                      continue;
                                                   case 2024720674:
                                                      var6 = (var4 | var14) ^ 295018289;
                                                      continue;
                                                   case 2096658745:
                                                      if (var2 == 0) {
                                                         var6 = (var4 | var14) ^ -2139408904;
                                                      } else {
                                                         var6 = (var4 | var14) ^ -1752590515;
                                                      }
                                                      continue;
                                                   case 2103015116:
                                                      if (var2 != 0) {
                                                         var6 = (var4 | var14) ^ -1341227881;
                                                      } else {
                                                         var6 = (var4 | var14) ^ -818402269;
                                                      }
                                                      continue;
                                                   case 2104162551:
                                                      var5 ^= var6 ^ -305233546;
                                                      var6 = (var4 | var14) ^ -667488386;
                                                   default:
                                                      continue;
                                                }

                                                var5 ^= 1040678510;
                                                int var3 = var10000;
                                                if (this.n(var3)) {
                                                   var6 = (var4 | var14) ^ 1747566128;
                                                } else {
                                                   var6 = (var4 | var14) ^ 970933573;
                                                }
                                                break label486;
                                             }

                                             var5 ^= 1641103826;
                                             int var25 = var10000;
                                             if (this.n(var25)) {
                                                var6 = (var4 | var14) ^ 120687534;
                                             } else {
                                                var6 = (var4 | var14) ^ -1806256204;
                                             }
                                          }

                                          while (true) {
                                             label346:
                                             while (true) {
                                                switch (var6) {
                                                   case -1360913489:
                                                      this.k();
                                                      break;
                                                   case -803509369:
                                                      var5 ^= var6 ^ 196459885;
                                                      var6 = (var4 | var14) ^ 778018479;
                                                      continue;
                                                   case -274605565:
                                                      var5 ^= var6 ^ 1927086952;
                                                      var6 = (var4 | var14) ^ -2094360070;
                                                      continue;
                                                   case -119671731:
                                                      this.k();
                                                      break label346;
                                                   case 333370247:
                                                      var5 ^= var6 ^ -173771680;
                                                      var6 = (var4 | var14) ^ 59182176;
                                                      continue;
                                                   case 1109928178:
                                                      var5 ^= var6 ^ -1538093291;
                                                      var6 = (var4 | var14) ^ -720013800;
                                                      continue;
                                                   case 1290965611:
                                                      this.z = com.hwell.hwelladdon.modules.AutoBuyState.DECIDE;
                                                      break label346;
                                                   case 1351199588:
                                                      var5 ^= var6 ^ -428598380;
                                                      var6 = (var4 | var14) ^ 653064860;
                                                      continue;
                                                   case 1437135640:
                                                   case 1562089259:
                                                      break label567;
                                                   case 2020630999:
                                                      this.n = (boolean)(-(
                                                         q(
                                                               (var5 | var6 ^ var18) ^ var6 ^ 1001812905,
                                                               (var4 | var6 ^ var18) ^ (var5 | var6 ^ var18) ^ var6 ^ -648900773
                                                            )
                                                            ^ q(
                                                               (var5 | var6 ^ var18) ^ var6 ^ 1001812904,
                                                               (var4 | var6 ^ var18) ^ (var5 | var6 ^ var18) ^ var6 ^ 1568268523
                                                            )
                                                      ));
                                                      this.z = com.hwell.hwelladdon.modules.AutoBuyState.CONFIRM;
                                                      break;
                                                   case 2093409817:
                                                      var5 ^= var6 ^ -507887758;
                                                      var6 = (var4 | var14) ^ 923140060;
                                                   default:
                                                      continue;
                                                }

                                                var6 = (var4 | var14) ^ 729728723;
                                             }

                                             var6 = (var4 | var14) ^ -1410595280;
                                          }
                                       }

                                       var6 = (var4 | var14) ^ 831040161;
                                    }

                                    var6 = (var4 | var14) ^ 1614062978;
                                 }

                                 var6 = (var4 | var14) ^ 110990656;
                              }

                              var6 = (var4 | var14) ^ 678455001;
                           }

                           var6 = (var4 | var14) ^ 1573496051;
                        }

                        var6 = (var4 | var14) ^ -2049959609;
                     }
                  }

                  var6 = (var4 | var14) ^ 593611663;
               }

               var6 = (var4 | var14) ^ -1721189376;
            }

            var6 = (var4 | var14) ^ -419239137;
         }

         var6 = (var4 | var14) ^ 854571645;
      }
   }
}
