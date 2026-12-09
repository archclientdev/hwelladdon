package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import com.hwell.hwelladdon.HwellAddon;
import java.lang.invoke.MethodHandles;
import meteordevelopment.meteorclient.events.game.GameLeftEvent;
import meteordevelopment.meteorclient.events.meteor.MouseScrollEvent;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Receive;
import meteordevelopment.meteorclient.events.world.ChunkOcclusionEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_243;
import net.minecraft.class_2724;
import net.minecraft.class_304;
import net.minecraft.class_3532;
import net.minecraft.class_3675;
import net.minecraft.class_5498;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import org.joml.Vector3d;
import org.lwjgl.glfw.GLFW;

public class FreeCamModule extends Module {
   private final Setting<Double> a;
   public final Vector3d b;
   private boolean c;
   private double d;
   private double e;
   public float f;
   private double g;
   private boolean h;
   public final Vector3d i;
   private boolean j;
   public static final int w = StringDecrypt.c(MethodHandles.lookup().lookupClass(), com.hwell.hwelladdon.modules.FreeCamModule.y ^ 190077518);
   private boolean k;
   private boolean l;
   private long m;
   public float n;
   private class_5498 o;
   private boolean p;
   private boolean q;
   private final Setting<Boolean> r;
   public float s;
   private boolean t;
   private static final int[] x;
   public float u;
   private final SettingGroup v;
   private static final int y = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 1239481099);

   @EventHandler
   private void a(Pre var1) {
      int var6 = -1308468434;
      int var5 = 414111372;
      int var2 = w & 414111372 ^ y ^ 1762899902;
      int var4 = 0;
      int var3 = (var2 | var5) ^ -1300008660;
      var4 = (var2 | var5) ^ -1484960359;

      while (true) {
         label76:
         while (true) {
            label74:
            while (true) {
               switch (var4) {
                  case -1940412442:
                     var3 ^= var4 ^ 1387488238;
                     var4 = (var2 | var5) ^ 259306583;
                     continue;
                  case -1920042960:
                     var3 ^= var4 ^ 25856716;
                     var4 = (var2 | var5) ^ -694610396;
                     continue;
                  case -1431532126:
                     this.mc
                        .field_1690
                        .field_1832
                        .method_23481(
                           (boolean)(A((var3 | var4 ^ var6) ^ var4 ^ -407759522, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ -438200761)
                                 + A((var3 | var4 ^ var6) ^ var4 ^ -407759521, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ 1260057658)
                              ^ A((var3 | var4 ^ var6) ^ var4 ^ -407759524, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ 605631131))
                        );
                     break label76;
                  case -1315698186:
                     this.mc.field_1690.method_31043(class_5498.field_26664);
                     break label74;
                  case -1105968564:
                     var3 ^= var4 ^ 1688199052;
                     var4 = (var2 | var5) ^ -1970924026;
                     continue;
                  case -902334268:
                     if (this.q) {
                        var4 = (var2 | var5) ^ -1819767952;
                        continue;
                     }
                     break label76;
                  case -695516246:
                     return;
                  case -402590104:
                     var3 ^= var4 ^ -1889996434;
                     var4 = (var2 | var5) ^ 650185544;
                     continue;
                  case -12649291:
                     if (this.mc.field_1690.method_31044() != class_5498.field_26664) {
                        var4 = (var2 | var5) ^ -1255031951;
                        continue;
                     }
                     break label74;
                  case 258400729:
                     return;
                  case 654774166:
                     var4 = (var2 | var5) ^ 331910969;
                     continue;
                  case 999400173:
                     if (this.mc.field_1690 != null) {
                        var4 = (var2 | var5) ^ 1743500721;
                        continue;
                     }
                     break;
                  case 1202741411:
                     var4 = (var2 | var5) ^ -496085744;
                     continue;
                  case 1249344653:
                     var4 = (var2 | var5) ^ 1934850655;
                     continue;
                  case 1400496635:
                     this.w();
                     if ((Boolean)this.r.get()) {
                        var4 = (var2 | var5) ^ -17237909;
                        continue;
                     }
                     break label76;
                  case 1825459340:
                     var4 = (var2 | var5) ^ 1751907851;
                     continue;
                  case 2122496612:
                     if (this.mc.field_1724 != null) {
                        var4 = (var2 | var5) ^ -1638951074;
                        continue;
                     }
                     break;
                  default:
                     continue;
               }

               var4 = (var2 | var5) ^ 1416728525;
            }

            var4 = (var2 | var5) ^ 1437093915;
         }

         var4 = (var2 | var5) ^ 838795669;
      }
   }

   private static int A(int var0, int var1) {
      int var4 = 1887176650;
      int var3 = y ^ -1807164206;
      int var2 = x[var0 ^ (var3 | var4) ^ -2137057094] ^ var1 ^ var0;
      var2 -= (var3 | var4) ^ 1954428434;
      var2 ^= (var3 | var4) ^ 1954462580;
      var2 ^= (var3 | var4) ^ 1954473628;
      var2 -= (var3 | var4) ^ 1954418445;
      var2 -= (var3 | var4) ^ 1954420169;
      var2 -= (var3 | var4) ^ 1954473156;
      var2 += (var3 | var4) ^ 1954456017;
      return var2 ^ (var3 | var4) ^ 1954426168;
   }

   private void c() {
      int var6 = 111701974;
      int var5 = 1848563410;
      int var4 = 1753659684;
      int var1 = w & 1753659684 ^ y ^ -943965304;
      int var3 = 0;
      int var2 = (var1 | var4) ^ 738795697;
      var3 = (var1 | var4) ^ 2038355473;

      while (true) {
         label71:
         while (true) {
            label65:
            while (true) {
               switch (var3) {
                  case -2112132922:
                     if (this.mc.field_1690 == null) {
                        var3 = (var1 | var4) ^ 1582532721;
                     } else {
                        var3 = (var1 | var4) ^ -1960145491;
                     }
                     continue;
                  case -2007280477:
                     this.mc.execute(this.mc.field_1769::method_3279);
                     break;
                  case -1692930661:
                     this.mc.field_1690.method_42454().method_41748(this.d);
                     this.mc.field_1690.method_42448().method_41748(this.h);
                     class_5498 var10001;
                     if (this.o != null) {
                        var2 ^= -1191782725;
                        var10001 = this.o;
                     } else {
                        var2 ^= -1191782725;
                        var10001 = class_5498.field_26664;
                     }

                     var2 ^= 1508932932;
                     this.mc.field_1690.method_31043(var10001);
                     return;
                  case -1548031900:
                     switch (var2) {
                        case -1082322720:
                           var3 = (var1 | var4) ^ -1020194154;
                           continue;
                        case 459949382:
                           var3 = (var1 | var4) ^ 1076117743;
                           continue;
                        case 1666702254:
                        default:
                           var3 = (var1 | var4) ^ 1288513647;
                           continue;
                     }
                  case -1371687691:
                     var3 = (var1 | var4) ^ -141693628;
                     continue;
                  case -1338826053:
                     var2 ^= var3 ^ 1553050381;
                     var3 = (var1 | var4) ^ -36843231;
                     continue;
                  case -1328213299:
                     return;
                  case -1311558486:
                     var3 = (var1 | var4) ^ -457091972;
                     continue;
                  case -1125667983:
                     var2 ^= var3 ^ -1880691556;
                     break label65;
                  case -184798134:
                     break label71;
                  case 111702006:
                     this.w();
                     this.q = (boolean)((
                           A((var2 | var3 ^ var5) ^ var3 ^ -1986620953, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -705961730)
                              ^ A((var2 | var3 ^ var5) ^ var3 ^ -1986620954, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -1486303613)
                        )
                        - A((var2 | var3 ^ var5) ^ var3 ^ -1986620951, (var1 | var3 ^ var5) ^ (var2 | var3 ^ var5) ^ var3 ^ -115740132));
                     this.b.set(this.i);
                     this.s = this.n;
                     this.u = this.f;
                     this.g = Double.longBitsToDouble(
                        -(
                              -569431787656971563L << (var3 ^ var6) >>> (var3 ^ var6) ^ (long)var2 & 4294967295L
                                 | (-569431787656971563L >>> (var3 ^ var6) ^ (long)var2 & 4294967295L) << (var3 ^ var6)
                           )
                           ^ (
                              -5181664936495151829L << (var3 ^ var6) >>> (var3 ^ var6) ^ (long)var2 & 4294967295L
                                 | (-5181664936495151829L >>> (var3 ^ var6) ^ (long)var2 & 4294967295L) << (var3 ^ var6)
                           )
                     );
                     this.e = Double.longBitsToDouble(
                        -(
                              3034239460635101154L << (var3 ^ var6) >>> (var3 ^ var6) ^ (long)var2 & 4294967295L
                                 | (3034239460635101154L >>> (var3 ^ var6) ^ (long)var2 & 4294967295L) << (var3 ^ var6)
                           )
                           ^ (
                              7643795255860344858L << (var3 ^ var6) >>> (var3 ^ var6) ^ (long)var2 & 4294967295L
                                 | (7643795255860344858L >>> (var3 ^ var6) ^ (long)var2 & 4294967295L) << (var3 ^ var6)
                           )
                     );
                     if (this.mc.field_1769 != null) {
                        var3 = (var1 | var4) ^ -773124846;
                        continue;
                     }
                     break;
                  case 562377110:
                     var2 ^= var3 ^ -736767912;
                     var3 = (var1 | var4) ^ -821843158;
                     continue;
                  case 857444744:
                     var2 ^= var3 ^ -732134007;
                     break label71;
                  case 1072888072:
                     var2 ^= var3 ^ -126469651;
                     break label65;
                  default:
                     continue;
               }

               var3 = (var1 | var4) ^ -807036068;
            }

            var3 = (var1 | var4) ^ -838496947;
         }

         var3 = (var1 | var4) ^ -596881021;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void onActivate() {
      int var9 = -981055134;
      int var8 = 962702341;
      int var7 = -51911353;
      int var6 = 2070105593;
      int var5 = -1670824833;
      int var2 = w & -981055134 ^ y ^ -531822426;
      int var4 = 0;
      int var3 = (var2 | var9) ^ -368981974;
      var4 = (var2 | var9) ^ -251808808;

      while (true) {
         switch (var4) {
            case -1792625293:
               var4 = (var2 | var9) ^ -556475064;
               continue;
            case -1693955308:
               if (this.mc.field_1687 != null) {
                  var4 = (var2 | var9) ^ 1082228380;
                  continue;
               }
               break;
            case -590047525:
               var3 ^= var4 ^ -1298115054;
               var4 = (var2 | var9) ^ 692072072;
               continue;
            case -209050059:
               this.toggle();
               return;
            case -51911321:
               this.d = (Double)this.mc.field_1690.method_42454().method_41753();
               this.h = (Boolean)this.mc.field_1690.method_42448().method_41753();
               this.mc
                  .field_1690
                  .method_42454()
                  .method_41748(
                     Double.longBitsToDouble(
                        (
                              -1025588409762709913L << (var4 ^ var7) >>> (var4 ^ var7) ^ (long)var3 & 4294967295L
                                 | (-1025588409762709913L >>> (var4 ^ var7) ^ (long)var3 & 4294967295L) << (var4 ^ var7)
                           )
                           + (
                              3615874218840790736L << (var4 ^ var7) >>> (var4 ^ var7) ^ (long)var3 & 4294967295L
                                 | (3615874218840790736L >>> (var4 ^ var7) ^ (long)var3 & 4294967295L) << (var4 ^ var7)
                           )
                           - (
                              6179306219822796875L << (var4 ^ var7) >>> (var4 ^ var7) ^ (long)var3 & 4294967295L
                                 | (6179306219822796875L >>> (var4 ^ var7) ^ (long)var3 & 4294967295L) << (var4 ^ var7)
                           )
                     )
                  );
               this.mc
                  .field_1690
                  .method_42448()
                  .method_41748(
                     BooleaCrystalsOptimizerModule.valueOf(
                        (boolean)(-A((var3 | var4 ^ var8) ^ var4 ^ -573544095, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ -1552774445)
                           ^ A((var3 | var4 ^ var8) ^ var4 ^ -573544094, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ 1811952040))
                     )
                  );
               this.n = this.mc.field_1724.method_36454();
               this.f = this.mc.field_1724.method_36455();
               this.o = this.mc.field_1690.method_31044();
               class_243 var1 = this.mc.field_1724.method_33571();
               this.i.set(var1.field_1352, var1.field_1351, var1.field_1350);
               this.b.set(var1.field_1352, var1.field_1351, var1.field_1350);
               this.mc
                  .field_1724
                  .method_18800(
                     Double.longBitsToDouble(
                        (
                              2355409826719033172L << (var4 ^ var7) >>> (var4 ^ var7) ^ (long)var3 & 4294967295L
                                 | (2355409826719033172L >>> (var4 ^ var7) ^ (long)var3 & 4294967295L) << (var4 ^ var7)
                           )
                           + (
                              -2918358722727856133L << (var4 ^ var7) >>> (var4 ^ var7) ^ (long)var3 & 4294967295L
                                 | (-2918358722727856133L >>> (var4 ^ var7) ^ (long)var3 & 4294967295L) << (var4 ^ var7)
                           )
                           + (
                              6214188986365846973L << (var4 ^ var7) >>> (var4 ^ var7) ^ (long)var3 & 4294967295L
                                 | (6214188986365846973L >>> (var4 ^ var7) ^ (long)var3 & 4294967295L) << (var4 ^ var7)
                           )
                     ),
                     Double.longBitsToDouble(
                        (
                              6544216330468362633L << (var4 ^ var7) >>> (var4 ^ var7) ^ (long)var3 & 4294967295L
                                 | (6544216330468362633L >>> (var4 ^ var7) ^ (long)var3 & 4294967295L) << (var4 ^ var7)
                           )
                           + (
                              -7625570266669887368L << (var4 ^ var7) >>> (var4 ^ var7) ^ (long)var3 & 4294967295L
                                 | (-7625570266669887368L >>> (var4 ^ var7) ^ (long)var3 & 4294967295L) << (var4 ^ var7)
                           )
                           - (
                              -9019857625791979787L << (var4 ^ var7) >>> (var4 ^ var7) ^ (long)var3 & 4294967295L
                                 | (-9019857625791979787L >>> (var4 ^ var7) ^ (long)var3 & 4294967295L) << (var4 ^ var7)
                           )
                     ),
                     Double.longBitsToDouble(
                        (
                              -2372964968546027406L << (var4 ^ var7) >>> (var4 ^ var7) ^ (long)var3 & 4294967295L
                                 | (-2372964968546027406L >>> (var4 ^ var7) ^ (long)var3 & 4294967295L) << (var4 ^ var7)
                           )
                           - (
                              218033295428978392L << (var4 ^ var7) >>> (var4 ^ var7) ^ (long)var3 & 4294967295L
                                 | (218033295428978392L >>> (var4 ^ var7) ^ (long)var3 & 4294967295L) << (var4 ^ var7)
                           )
                           - (
                              7655045943274272422L << (var4 ^ var7) >>> (var4 ^ var7) ^ (long)var3 & 4294967295L
                                 | (7655045943274272422L >>> (var4 ^ var7) ^ (long)var3 & 4294967295L) << (var4 ^ var7)
                           )
                     )
                  );
               if (this.o == class_5498.field_26666) {
                  var4 = (var2 | var9) ^ -274335313;
               } else {
                  var4 = (var2 | var9) ^ 2096854679;
               }

               while (true) {
                  switch (var4) {
                     case -1610578652:
                        var4 = (var2 | var9) ^ -10928782;
                        continue;
                     case -1453539976:
                        var3 ^= var4 ^ 1968020052;
                        var4 = (var2 | var9) ^ -1362852298;
                        continue;
                     case 156352607:
                        return;
                     case 684516015:
                        var3 ^= var4 ^ -1417464436;
                        var4 = (var2 | var9) ^ -587854928;
                        continue;
                     case 721352349:
                        this.mc.field_1769.method_3279();
                        break;
                     case 973222464:
                        var4 = (var2 | var9) ^ -1941389582;
                        continue;
                     case 1508865309:
                        this.n = this.n
                           + Float.intBitsToFloat(
                              (
                                    A((var3 | var4 ^ var5) ^ var4 ^ 2027485465, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -239883234)
                                       ^ A((var3 | var4 ^ var5) ^ var4 ^ 2027485470, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -243239890)
                                 )
                                 + A((var3 | var4 ^ var5) ^ var4 ^ 2027485471, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -263068680)
                           );
                        this.f = this.f
                           * Float.intBitsToFloat(
                              A((var3 | var4 ^ var5) ^ var4 ^ 2027485468, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -1266702440)
                                 - A((var3 | var4 ^ var5) ^ var4 ^ 2027485469, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ 1574343756)
                                 + A((var3 | var4 ^ var5) ^ var4 ^ 2027485442, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -2109312369)
                           );
                        var4 = (var2 | var9) ^ 2096854679;
                        continue;
                     case 2070105561:
                        this.mc.field_1690.method_31043(class_5498.field_26664);
                        this.s = this.n;
                        this.u = this.f;
                        this.q = this.mc.field_1724.method_5715();
                        this.m = System.currentTimeMillis();
                        this.g = Double.longBitsToDouble(
                           -(
                                 8168726888123871797L << (var4 ^ var6) >>> (var4 ^ var6) ^ (long)var3 & 4294967295L
                                    | (8168726888123871797L >>> (var4 ^ var6) ^ (long)var3 & 4294967295L) << (var4 ^ var6)
                              )
                              + (
                                 3552537270069113397L << (var4 ^ var6) >>> (var4 ^ var6) ^ (long)var3 & 4294967295L
                                    | (3552537270069113397L >>> (var4 ^ var6) ^ (long)var3 & 4294967295L) << (var4 ^ var6)
                              )
                        );
                        this.e = Double.longBitsToDouble(
                           -(
                              (
                                    7435920690947497185L << (var4 ^ var6) >>> (var4 ^ var6) ^ (long)var3 & 4294967295L
                                       | (7435920690947497185L >>> (var4 ^ var6) ^ (long)var3 & 4294967295L) << (var4 ^ var6)
                                 )
                                 ^ (
                                    2819731072892738785L << (var4 ^ var6) >>> (var4 ^ var6) ^ (long)var3 & 4294967295L
                                       | (2819731072892738785L >>> (var4 ^ var6) ^ (long)var3 & 4294967295L) << (var4 ^ var6)
                                 )
                           )
                        );
                        this.w();
                        if (this.mc.field_1769 != null) {
                           var4 = (var2 | var9) ^ 1973898955;
                           continue;
                        }
                        break;
                     default:
                        continue;
                  }

                  var4 = (var2 | var9) ^ -43308736;
               }
            case 192091815:
               if (this.mc.field_1690 != null) {
                  var4 = (var2 | var9) ^ 158555444;
                  continue;
               }
               break;
            case 626686007:
               HwellAddon.sendJoinMessage(this.mc.field_1724);
               if (this.mc.field_1724 != null) {
                  var4 = (var2 | var9) ^ -264400701;
                  continue;
               }
               break;
            case 630872876:
               var4 = (var2 | var9) ^ 1320124667;
               continue;
            case 1672792880:
               var3 ^= var4 ^ 832877233;
               var4 = (var2 | var9) ^ 640544218;
            default:
               continue;
         }

         var4 = (var2 | var9) ^ -1240268577;
      }
   }

   @EventHandler
   private void d(ChunkOcclusionEvent var1) {
      int var2 = w & -354263069 ^ y ^ 1898105804;
      var1.cancel();
   }

   public static u e() {
      int var0 = w & 1775624421 ^ y ^ -1415977686;
      return (u)Modules.get().get(u.class);
   }

   public double f(float var1) {
      int var2 = w & 122295437 ^ y ^ 1003783806;
      return (double)this.f;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private boolean g(class_304 var1) {
      int var16 = -927711679;
      int var15 = -1035161415;
      int var14 = -171517641;
      int var13 = -2116629707;
      int var12 = 635723064;
      int var11 = 1135430708;
      int var10 = -1695808913;
      int var9 = 1966378822;
      int var8 = -792860966;
      int var5 = w & -2116629707 ^ y ^ 397360800;
      int var7 = 0;
      int var6 = (var5 | var13) ^ 1673330074;
      var7 = (var5 | var13) ^ -1645840407;

      while (true) {
         label133:
         while (true) {
            label129:
            switch (var7) {
               case -1388743970:
                  var7 = (var5 | var13) ^ -463548700;
                  continue;
               case -1032091903:
                  return (boolean)(-(
                     A((var6 | var7 ^ var11) ^ var7 ^ -278122618, (var5 | var7 ^ var11) ^ (var6 | var7 ^ var11) ^ var7 ^ -2057075309)
                        ^ A((var6 | var7 ^ var11) ^ var7 ^ -278122619, (var5 | var7 ^ var11) ^ (var6 | var7 ^ var11) ^ var7 ^ 1791232966)
                  ));
               case -514587998:
                  try {
                     var6 ^= var7 ^ -649181581;
                     var7 = (var5 | var13) ^ -959922134;
                     continue;
                  } catch (Throwable var37) {
                     boolean var66 = false;
                     break;
                  }
               case 976324630:
                  if (var1 != null) {
                     var7 = (var5 | var13) ^ 183405857;
                     continue;
                  }
                  break label133;
               case 1133064475:
                  if (this.mc.method_22683() == null) {
                     break label133;
                  }

                  try {
                     var7 = (var5 | var13) ^ 1183055197;
                     continue;
                  } catch (Throwable var36) {
                     boolean var65 = false;
                     break;
                  }
               case 1582086885:
                  var6 ^= var7 ^ -1023206313;
                  var7 = (var5 | var13) ^ 1705801982;
                  continue;
               case 1629437909:
                  class_306 var2;
                  label119: {
                     try {
                        var2 = class_3675.method_15981(var1.method_1428());
                        if (var2 == null) {
                           var7 = (var5 | var13) ^ 1507547536;
                           break label119;
                        }
                     } catch (Throwable var35) {
                        boolean var10001 = false;
                        break;
                     }

                     try {
                        var7 = (var5 | var13) ^ -830444526;
                     } catch (Throwable var33) {
                        boolean var47 = false;
                        break;
                     }
                  }

                  while (true) {
                     switch (var7) {
                        case -186497933:
                           int var46;
                           try {
                              var46 = (
                                    A((var6 | var7 ^ var9) ^ var7 ^ -1277821698, (var5 | var7 ^ var9) ^ (var6 | var7 ^ var9) ^ var7 ^ -776621208)
                                       ^ A((var6 | var7 ^ var9) ^ var7 ^ -1277821703, (var5 | var7 ^ var9) ^ (var6 | var7 ^ var9) ^ var7 ^ -1790257952)
                                 )
                                 - A((var6 | var7 ^ var9) ^ var7 ^ -1277821704, (var5 | var7 ^ var9) ^ (var6 | var7 ^ var9) ^ var7 ^ 1436456521);
                           } catch (Throwable var31) {
                              boolean var64 = false;
                              break label129;
                           }

                           var6 ^= -1033340046;
                           return (boolean)var46;
                        case -96225730:
                           long var3;
                           label101: {
                              try {
                                 var3 = this.mc.method_22683().method_4490();
                                 if (var2.method_1442() == class_307.field_1672) {
                                    var7 = (var5 | var13) ^ -718423771;
                                    break label101;
                                 }
                              } catch (Throwable var30) {
                                 boolean var50 = false;
                                 break label129;
                              }

                              try {
                                 var7 = (var5 | var13) ^ 415870710;
                              } catch (Throwable var29) {
                                 boolean var51 = false;
                                 break label129;
                              }
                           }

                           int var10000;
                           label92:
                           while (true) {
                              switch (var7) {
                                 case -1540188659:
                                    try {
                                       var10000 = A(
                                             (var6 | var7 ^ var12) ^ var7 ^ -1190847882, (var5 | var7 ^ var12) ^ (var6 | var7 ^ var12) ^ var7 ^ -1546877825
                                          )
                                          + A((var6 | var7 ^ var12) ^ var7 ^ -1190847883, (var5 | var7 ^ var12) ^ (var6 | var7 ^ var12) ^ var7 ^ 712414945)
                                          + A((var6 | var7 ^ var12) ^ var7 ^ -1190847884, (var5 | var7 ^ var12) ^ (var6 | var7 ^ var12) ^ var7 ^ -1065113403);
                                       break;
                                    } catch (Throwable var27) {
                                       boolean var63 = false;
                                       break label129;
                                    }
                                 case -1486388765:
                                    try {
                                       var6 ^= var7 ^ -1025749263;
                                       var7 = (var5 | var13) ^ -1125304667;
                                       continue;
                                    } catch (Throwable var26) {
                                       boolean var62 = false;
                                       break label129;
                                    }
                                 case -1349620139:
                                    try {
                                       var6 ^= var7 ^ -2040746216;
                                       var7 = (var5 | var13) ^ -464681869;
                                       continue;
                                    } catch (Throwable var25) {
                                       boolean var61 = false;
                                       break label129;
                                    }
                                 case -1088532215:
                                    try {
                                       var6 ^= var7 ^ -224560570;
                                       var7 = (var5 | var13) ^ -155397616;
                                       continue;
                                    } catch (Throwable var24) {
                                       boolean var60 = false;
                                       break label129;
                                    }
                                 case -601845221:
                                    try {
                                       var6 ^= var7 ^ -1181000439;
                                       var7 = (var5 | var13) ^ -290125173;
                                       continue;
                                    } catch (Throwable var23) {
                                       boolean var59 = false;
                                       break label129;
                                    }
                                 case 139385381:
                                    try {
                                       var6 ^= var7 ^ 563878760;
                                       var7 = (var5 | var13) ^ 65366514;
                                       continue;
                                    } catch (Throwable var22) {
                                       boolean var58 = false;
                                       break label129;
                                    }
                                 case 456837466:
                                    try {
                                       var10000 = A((var6 | var7 ^ var10) ^ var7 ^ 604848541, (var5 | var7 ^ var10) ^ (var6 | var7 ^ var10) ^ var7 ^ 714743850)
                                          - A((var6 | var7 ^ var10) ^ var7 ^ 604848542, (var5 | var7 ^ var10) ^ (var6 | var7 ^ var10) ^ var7 ^ -1075760499)
                                          - A((var6 | var7 ^ var10) ^ var7 ^ 604848543, (var5 | var7 ^ var10) ^ (var6 | var7 ^ var10) ^ var7 ^ -848676046);
                                       break label92;
                                    } catch (Throwable var21) {
                                       boolean var57 = false;
                                       break label129;
                                    }
                                 case 1134197644:
                                    try {
                                       var10000 = A(
                                             (var6 | var7 ^ var15) ^ var7 ^ 1588459504, (var5 | var7 ^ var15) ^ (var6 | var7 ^ var15) ^ var7 ^ -1054208327
                                          )
                                          + A((var6 | var7 ^ var15) ^ var7 ^ 1588459505, (var5 | var7 ^ var15) ^ (var6 | var7 ^ var15) ^ var7 ^ -1660767314)
                                          - A((var6 | var7 ^ var15) ^ var7 ^ 1588459510, (var5 | var7 ^ var15) ^ (var6 | var7 ^ var15) ^ var7 ^ 806247285);
                                       break;
                                    } catch (Throwable var28) {
                                       boolean var56 = false;
                                       break label129;
                                    }
                                 case 1231222132:
                                    try {
                                       var10000 = A((var6 | var7 ^ var16) ^ var7 ^ 1985314230, (var5 | var7 ^ var16) ^ (var6 | var7 ^ var16) ^ var7 ^ 651532811)
                                             - A((var6 | var7 ^ var16) ^ var7 ^ 1985314231, (var5 | var7 ^ var16) ^ (var6 | var7 ^ var16) ^ var7 ^ -1387034452)
                                          ^ A((var6 | var7 ^ var16) ^ var7 ^ 1985314228, (var5 | var7 ^ var16) ^ (var6 | var7 ^ var16) ^ var7 ^ 767326551);
                                       break label92;
                                    } catch (Throwable var20) {
                                       boolean var55 = false;
                                       break label129;
                                    }
                                 case 1365978607:
                                    try {
                                       if (GLFW.glfwGetKey(var3, var2.method_1444())
                                          == A((var6 | var7 ^ var8) ^ var7 ^ 1683792358, (var5 | var7 ^ var8) ^ (var6 | var7 ^ var8) ^ var7 ^ -809145068)
                                             + A((var6 | var7 ^ var8) ^ var7 ^ 1683792345, (var5 | var7 ^ var8) ^ (var6 | var7 ^ var8) ^ var7 ^ 479565458)
                                             + A((var6 | var7 ^ var8) ^ var7 ^ 1683792344, (var5 | var7 ^ var8) ^ (var6 | var7 ^ var8) ^ var7 ^ -78880994)) {
                                          var7 = (var5 | var13) ^ 140087722;
                                       } else {
                                          var7 = (var5 | var13) ^ -1348917798;
                                       }
                                       continue;
                                    } catch (Throwable var19) {
                                       boolean var54 = false;
                                       break label129;
                                    }
                                 case 1929004762:
                                    try {
                                       var6 ^= var7 ^ -800838578;
                                       var7 = (var5 | var13) ^ -741872131;
                                       continue;
                                    } catch (Throwable var18) {
                                       boolean var53 = false;
                                       break label129;
                                    }
                                 case 1947210242:
                                    try {
                                       if (GLFW.glfwGetMouseButton(var3, var2.method_1444())
                                          == (
                                                A((var6 | var7 ^ var14) ^ var7 ^ 789487304, (var5 | var7 ^ var14) ^ (var6 | var7 ^ var14) ^ var7 ^ 1723402337)
                                                   ^ A(
                                                      (var6 | var7 ^ var14) ^ var7 ^ 789487305,
                                                      (var5 | var7 ^ var14) ^ (var6 | var7 ^ var14) ^ var7 ^ 1074275224
                                                   )
                                             )
                                             + A((var6 | var7 ^ var14) ^ var7 ^ 789487302, (var5 | var7 ^ var14) ^ (var6 | var7 ^ var14) ^ var7 ^ -1647089545)) {
                                          var7 = (var5 | var13) ^ 11566620;
                                       } else {
                                          var7 = (var5 | var13) ^ 2079813092;
                                       }
                                    } catch (Throwable var17) {
                                       boolean var52 = false;
                                       break label129;
                                    }
                                 default:
                                    continue;
                              }

                              var6 ^= 253357416;
                              return (boolean)var10000;
                           }

                           var6 ^= -1360534202;
                           return (boolean)var10000;
                        case -32725393:
                           try {
                              var6 ^= var7 ^ 833558273;
                              var7 = (var5 | var13) ^ 1396030348;
                              break;
                           } catch (Throwable var34) {
                              boolean var49 = false;
                              break label129;
                           }
                        case 1767347181:
                           try {
                              var6 ^= var7 ^ 431208272;
                              var7 = (var5 | var13) ^ 1569999297;
                           } catch (Throwable var32) {
                              boolean var48 = false;
                              break label129;
                           }
                     }
                  }
               default:
                  continue;
            }

            var6 = (var5 | var13) ^ -98769305;
            return (boolean)(-(
               A((var6 | var13) ^ 691969268, (var5 | var13) ^ (var6 | var13) ^ -1373655875)
                  - A((var6 | var13) ^ 691969269, (var5 | var13) ^ (var6 | var13) ^ 907856854)
            ));
         }

         var7 = (var5 | var13) ^ -107264742;
      }
   }

   public void h(double var1, double var3) {
      int var18 = 140586958;
      int var17 = 2018449345;
      int var16 = 315502720;
      int var13 = w & 140586958 ^ y ^ 1508512316;
      int var15 = 0;
      int var14 = (var13 | var18) ^ -76195353;
      var15 = (var13 | var18) ^ -1851086818;

      while (true) {
         switch (var15) {
            case -1824819893:
               var14 ^= var15 ^ -1513912835;
               var15 = (var13 | var18) ^ -81031329;
               break;
            case -1824670824:
               var14 ^= var15 ^ 1031481536;
               var15 = (var13 | var18) ^ 2057400842;
               break;
            case -1824207371:
               this.g = var1;
               this.e = var3;
               return;
            case 315502752:
               double var5 = var1 - this.g;
               double var7 = var3 - this.e;
               this.g = var1;
               this.e = var3;
               double var9 = (Double)this.mc.field_1690.method_42495().method_41753()
                     * Double.longBitsToDouble(
                        (
                                 -8369176290337929928L << (var15 ^ var16) >>> (var15 ^ var16) ^ (long)var14 & 4294967295L
                                    | (-8369176290337929928L >>> (var15 ^ var16) ^ (long)var14 & 4294967295L) << (var15 ^ var16)
                              )
                              - (
                                 6753204337405764602L << (var15 ^ var16) >>> (var15 ^ var16) ^ (long)var14 & 4294967295L
                                    | (6753204337405764602L >>> (var15 ^ var16) ^ (long)var14 & 4294967295L) << (var15 ^ var16)
                              )
                           ^ (
                              3344309122263530463L << (var15 ^ var16) >>> (var15 ^ var16) ^ (long)var14 & 4294967295L
                                 | (3344309122263530463L >>> (var15 ^ var16) ^ (long)var14 & 4294967295L) << (var15 ^ var16)
                           )
                     )
                  + Double.longBitsToDouble(
                     -(
                        (
                              5088467413020750591L << (var15 ^ var16) >>> (var15 ^ var16) ^ (long)var14 & 4294967295L
                                 | (5088467413020750591L >>> (var15 ^ var16) ^ (long)var14 & 4294967295L) << (var15 ^ var16)
                           )
                           - (
                              -8730381206552958139L << (var15 ^ var16) >>> (var15 ^ var16) ^ (long)var14 & 4294967295L
                                 | (-8730381206552958139L >>> (var15 ^ var16) ^ (long)var14 & 4294967295L) << (var15 ^ var16)
                           )
                     )
                  );
               double var11 = var9
                  * var9
                  * var9
                  * Double.longBitsToDouble(
                     -(
                        -(
                           7226050539306882734L << (var15 ^ var16) >>> (var15 ^ var16) ^ (long)var14 & 4294967295L
                              | (7226050539306882734L >>> (var15 ^ var16) ^ (long)var14 & 4294967295L) << (var15 ^ var16)
                        )
                     )
                  );
               this.o(-var5 * var11, -var7 * var11);
               return;
            case 2018449377:
               if (this.g
                  == Double.longBitsToDouble(
                     -(
                        (
                              -963423318488019133L << (var15 ^ var17) >>> (var15 ^ var17) ^ (long)var14 & 4294967295L
                                 | (-963423318488019133L >>> (var15 ^ var17) ^ (long)var14 & 4294967295L) << (var15 ^ var17)
                           )
                           ^ (
                              -5570605737288036541L << (var15 ^ var17) >>> (var15 ^ var17) ^ (long)var14 & 4294967295L
                                 | (-5570605737288036541L >>> (var15 ^ var17) ^ (long)var14 & 4294967295L) << (var15 ^ var17)
                           )
                     )
                  )) {
                  var15 = (var13 | var18) ^ 2060977255;
               } else {
                  var15 = (var13 | var18) ^ 2061421236;
               }
         }
      }
   }

   public double i(float var1) {
      int var2 = w & 695971600 ^ y ^ 592467822;
      return this.i.y;
   }

   public double j(float var1) {
      int var2 = w & -724068368 ^ y ^ -1546749685;
      return this.i.z;
   }

   public double l(float var1) {
      int var2 = w & 188505056 ^ y ^ -1217600684;
      return this.i.x;
   }

   static {
      int var8 = -1514826376;
      int var7 = 0;
      int var6 = y ^ 578873835;
      var7 = var8 ^ -928754213;

      while (true) {
         switch (var7) {
            case -966256121:
               var6 ^= var7 ^ 1708450514;
               var7 = var8 ^ -936769792;
               break;
            case 1829879971:
               var7 = var8 ^ 1675464575;
               break;
            case 1839174264:
               int var2 = (var6 | var7 ^ -936769792) ^ var7 ^ -847450955 ^ w;
               var6 ^= -1677699028;
               byte[] var0 = "æVæí\u007fÊeÎP'%ã¨¸\u0089+\u0012\f9¦ÐL~/3\u0014B\u008c\u0015ÂÊw¦å·jÆ\u008d\f\u0097ö\u0006ï\u008d\u001fÇ0\u0088çøxiëíÒm-¡}\u007f)/XéÈ@flÞs\rç1Ô\u0083±rQ\u0003ÿ<\u0010\u0004ò¶ÃÅ+\u0018#g-hÅã\u009aAD,»\u001fG´ñ¬ÞÙ/m·mØÞµ\rRy\u009a#\tÚ\u0082\u0081Æ¯¡,t\u0087wäÜ9J*²ÅmÒÓ\u0099\u008c}R4yÞý\n?ØdÏjÌµ\u008c§0§\u0015ÝA\u0000\u008dÞ&j\u007fëX®\u009cäùã¯6ä>ÒØV\u0091ÊÑÑêãx\u0010ð\u0011\t4hh\u0005ñ³ÏíÔØ¹cÑ\u0015ÚµÈ\u001ds\u009e\u008cNN\u008fØ!q,¡]ì\u0016d½Sä\u0095l\u009f\u0085Âøê`PUâ\u008ed\u0098&Î\u0094Mßë3Gµ¨\u00918\u009eÆ\u0090\u0081\u0080aí9\bÙ\u009cèSÅr&/d!Jâ¿÷\fJ0\tÓ´G\u0098¾\u0004\u0084ée`ò\u00039&¢WC\u0012Ùâ\n#ñ°×\u0089\u0014û/DQ\u0001S\u0088\u0011tXHI\n\u007f\u0085²hÞO´\u008c«\u0000\u0091T\u008aíL\u0082B¡\u0000þç\u009fäe\u00897\u009e¦Ëö½É\u0083¼\u0003Ø\n\u0002Í0\u008aTP\u009da\u0013SØ©¦\u0080pfw\u008dÅ\u0083i:÷e=\u0011)\u0093ßZæk²Îz\u0080÷#\u0001,Àô¨\u001c\u00adÓ%\u000b ¯¼%\u0083¢'÷\u001eªðÍ\u008eZùÂVÌÑ+ËëzÀ\u009eî\u001cÄ\u001d£»år®¹k;^\u0097þªYÁùæ¶\bí)ï\u0006¼L{X¥ô5&D/5\u0003\u0092±Ç=¿Ç\u009a\u000eN²X\u001c¶Ì\u0092\u0098äÖWk°\u008cøEÈ\b\rmßÌ¸\u009f\u0083Èñé\u0091yÅ®%\u0086A\u009aÁ\u000fE%íò5Cvd\u009fºF¬UÏ\u007fBV\u0006&·À\u0089!HÒ\u001c\u0010}jQ\u0080ÝJôè?\rEôl\u007fJlÓCDe$¬G»?\u0018ÿ\u0080Ä\r´µ\u0083^¥=¼ß )z\u0094\u00ad)"
                  .getBytes("ISO-8859-1");
               var6 ^= -1627938448;
               int var1 = var0.length / 4;
               var7 = var8 ^ 296113382;

               while (true) {
                  switch (var7) {
                     case -1485055289:
                        byte var3 = 0;
                        var6 ^= 71046651;
                        int var4 = 0;

                        label57:
                        while (true) {
                           var6 ^= 1209605131;
                           int var5 = (var0[var3] & ((var6 | var8) ^ -4352124)) << ((var6 | var8) ^ -4352157)
                              | (var0[var3 + 1] & ((var6 | var8) ^ -4352124)) << ((var6 | var8) ^ -4352149)
                              | (var0[var3 + 2] & ((var6 | var8) ^ -4352124)) << ((var6 | var8) ^ -4352141)
                              | var0[var3 + 3] & ((var6 | var8) ^ -4352124);
                           var7 = var8 ^ 1357115140;

                           while (true) {
                              switch (var7) {
                                 case -1478281607:
                                    return;
                                 case -178881924:
                                    var6 ^= var7 ^ -594529883;
                                    var7 = var8 ^ -138047326;
                                    break;
                                 case 340946883:
                                    var3 += 4;
                                    if (++var4 < var1) {
                                       continue label57;
                                    }

                                    var7 = var8 ^ -1910541071;
                                    break;
                                 case 732619145:
                                    var6 ^= var7 ^ -1955145238;
                                    var7 = var8 ^ 39232257;
                                    break;
                                 case 1160613654:
                                    var6 ^= var7 ^ 619894980;
                                    var7 = var8 ^ -1310197061;
                                    break;
                                 case 1383073242:
                                    var5 ^= var2;
                                    x[var4] = var5;
                                    var7 = var8 ^ -526902674;
                              }
                           }
                        }
                     case -1273773666:
                        var6 ^= var7 ^ -1944838935;
                        var7 = var8 ^ -1823590383;
                        break;
                     case -393966057:
                        var6 ^= var7 ^ 1956624074;
                        var7 = var8 ^ 47075263;
                        break;
                     case 922463593:
                        x = new int[var1];
                        var7 = var8 ^ 1295063919;
                  }
               }
         }
      }
   }

   @EventHandler
   private void m(Receive var1) {
      int var5 = 1478437670;
      int var2 = w & 1478437670 ^ y ^ 1260271508;
      int var4 = 0;
      int var3 = (var2 | var5) ^ 1962701508;
      var4 = (var2 | var5) ^ -2072341946;

      while (true) {
         switch (var4) {
            case -291137367:
               return;
            case 189025306:
               var3 ^= var4 ^ 1212157933;
               var4 = (var2 | var5) ^ 366618454;
               break;
            case 1884627896:
               var3 ^= var4 ^ 709351821;
               var4 = (var2 | var5) ^ -1897521786;
               break;
            case 1973002873:
               this.c();
               this.toggle();
               return;
            case 2131045817:
               if (!(var1.packet instanceof class_2724)) {
                  var4 = (var2 | var5) ^ -264506395;
               } else {
                  var4 = (var2 | var5) ^ -1960141753;
               }
         }
      }
   }

   public void o(double var1, double var3) {
      int var7 = 1266341611;
      int var5 = w & 1266341611 ^ y ^ 2007945388;
      int var6 = (var5 | var7) ^ -1498538735;
      this.s = this.n;
      this.u = this.f;
      this.n = class_3532.method_15393(this.n + (float)var1);
      this.f = class_3532.method_15363(
         this.f + (float)var3,
         Float.intBitsToFloat(
            -(
               A((var6 | var7) ^ -1616930642, (var5 | var7) ^ (var6 | var7) ^ 1892340215)
                  - A((var6 | var7) ^ -1616930641, (var5 | var7) ^ (var6 | var7) ^ 1265767469)
            )
         ),
         Float.intBitsToFloat(
            -(
               A((var6 | var7) ^ -1616930644, (var5 | var7) ^ (var6 | var7) ^ 1398183846)
                  ^ A((var6 | var7) ^ -1616930643, (var5 | var7) ^ (var6 | var7) ^ -1735093654)
            )
         )
      );
   }

   public double p(float var1) {
      int var2 = w & -171877064 ^ y ^ -1085898676;
      return (double)this.n;
   }

   private void r() {
      int var8 = -2093465640;
      int var7 = 476082101;
      int var6 = -946743317;
      int var5 = 499964386;
      int var2 = w & 476082101 ^ y ^ -1492125515;
      int var4 = 0;
      int var3 = (var2 | var7) ^ 226657867;
      var4 = (var2 | var7) ^ 1333588790;

      int var10000;
      label131:
      while (true) {
         switch (var4) {
            case -1621602195:
               var10000 = (
                     A((var3 | var4 ^ var8) ^ var4 ^ 1455974529, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ -1391145326)
                        ^ A((var3 | var4 ^ var8) ^ var4 ^ 1455974528, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ -1576228649)
                  )
                  + A((var3 | var4 ^ var8) ^ var4 ^ 1455974535, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ -741878348);
               break label131;
            case -604915618:
               if (!this.y(
                  A((var3 | var4 ^ var6) ^ var4 ^ 838009022, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ -1192985650)
                        + A((var3 | var4 ^ var6) ^ var4 ^ 838009023, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ 699993122)
                     ^ A((var3 | var4 ^ var6) ^ var4 ^ 838009020, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ -1484713595)
               )) {
                  var4 = (var2 | var7) ^ 260938736;
                  continue;
               }
               break;
            case 28096087:
               var10000 = (
                     A((var3 | var4 ^ var5) ^ var4 ^ -935555402, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -200234383)
                        ^ A((var3 | var4 ^ var5) ^ var4 ^ -935555399, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ 326131396)
                  )
                  + A((var3 | var4 ^ var5) ^ var4 ^ -935555400, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -50739229);
               break label131;
            case 283960335:
               var3 ^= var4 ^ 991849385;
               var4 = (var2 | var7) ^ 516802984;
               continue;
            case 529499558:
               var4 = (var2 | var7) ^ -997144671;
               continue;
            case 1344113865:
               if (this.mc.field_1755 == null) {
                  var4 = (var2 | var7) ^ 15661657;
                  continue;
               }
               break;
            case 1654297004:
               var3 ^= var4 ^ 1231560202;
               var4 = (var2 | var7) ^ -2143735918;
            default:
               continue;
         }

         var4 = (var2 | var7) ^ 2113662547;
      }

      var3 ^= 803917479;
      int var1 = var10000;
      int var10001;
      if (var1 != 0 && this.g(this.mc.field_1690.field_1894)) {
         var3 ^= 443077890;
         var10001 = -A((var3 | var7) ^ -401463061, (var2 | var7) ^ (var3 | var7) ^ -1369508873)
            + A((var3 | var7) ^ -401463064, (var2 | var7) ^ (var3 | var7) ^ 1467700465);
      } else {
         var3 ^= 443077890;
         var10001 = A((var3 | var7) ^ -401463063, (var2 | var7) ^ (var3 | var7) ^ -2125143732)
            + A((var3 | var7) ^ -401463146, (var2 | var7) ^ (var3 | var7) ^ -1517011166)
            + A((var3 | var7) ^ -401463145, (var2 | var7) ^ (var3 | var7) ^ 86388556);
      }

      var3 ^= -531252951;
      this.c = (boolean)var10001;
      if (var1 != 0 && this.g(this.mc.field_1690.field_1881)) {
         var3 ^= 172852585;
         var10001 = A((var3 | var7) ^ 168442068, (var2 | var7) ^ (var3 | var7) ^ -1909613863)
            - A((var3 | var7) ^ 168442069, (var2 | var7) ^ (var3 | var7) ^ -627178559)
            - A((var3 | var7) ^ 168442066, (var2 | var7) ^ (var3 | var7) ^ -884859286);
      } else {
         var3 ^= 172852585;
         var10001 = A((var3 | var7) ^ 168442067, (var2 | var7) ^ (var3 | var7) ^ 629612291)
               - A((var3 | var7) ^ 168442064, (var2 | var7) ^ (var3 | var7) ^ 1707023813)
            ^ A((var3 | var7) ^ 168442065, (var2 | var7) ^ (var3 | var7) ^ 879866457);
      }

      var3 ^= -482529115;
      this.p = (boolean)var10001;
      if (var1 != 0 && this.g(this.mc.field_1690.field_1849)) {
         var3 ^= -1717090744;
         var10001 = -A((var3 | var7) ^ 1754278038, (var2 | var7) ^ (var3 | var7) ^ -149616182)
            + A((var3 | var7) ^ 1754278039, (var2 | var7) ^ (var3 | var7) ^ -1822170136);
      } else {
         var3 ^= -1717090744;
         var10001 = -(
            A((var3 | var7) ^ 1754278036, (var2 | var7) ^ (var3 | var7) ^ -1633863928)
               + A((var3 | var7) ^ 1754278037, (var2 | var7) ^ (var3 | var7) ^ 1427872018)
         );
      }

      var3 ^= -575933895;
      this.l = (boolean)var10001;
      if (var1 != 0 && this.g(this.mc.field_1690.field_1913)) {
         var3 ^= 1523428156;
         var10001 = -(
            A((var3 | var7) ^ -342476654, (var2 | var7) ^ (var3 | var7) ^ -929329951)
               - A((var3 | var7) ^ -342476653, (var2 | var7) ^ (var3 | var7) ^ 1652475673)
         );
      } else {
         var3 ^= 1523428156;
         var10001 = A((var3 | var7) ^ -342476656, (var2 | var7) ^ (var3 | var7) ^ 1093803816)
            - A((var3 | var7) ^ -342476655, (var2 | var7) ^ (var3 | var7) ^ -138875184)
            - A((var3 | var7) ^ -342476658, (var2 | var7) ^ (var3 | var7) ^ -722517445);
      }

      var3 ^= -2003833137;
      this.t = (boolean)var10001;
      if (var1 != 0 && this.g(this.mc.field_1690.field_1903)) {
         var3 ^= 246926153;
         var10001 = A((var3 | var7) ^ 1770928269, (var2 | var7) ^ (var3 | var7) ^ -404904518)
            - A((var3 | var7) ^ 1770928270, (var2 | var7) ^ (var3 | var7) ^ -438728884)
            - A((var3 | var7) ^ 1770928271, (var2 | var7) ^ (var3 | var7) ^ 1281712838);
      } else {
         var3 ^= 246926153;
         var10001 = -(
            A((var3 | var7) ^ 1770928264, (var2 | var7) ^ (var3 | var7) ^ 2059441658)
               ^ A((var3 | var7) ^ 1770928265, (var2 | var7) ^ (var3 | var7) ^ 915204446)
         );
      }

      var3 ^= -1847824078;
      this.j = (boolean)var10001;
      if (var1 != 0 && this.g(this.mc.field_1690.field_1832)) {
         var3 ^= 55206157;
         var10001 = -A((var3 | var7) ^ -350738304, (var2 | var7) ^ (var3 | var7) ^ 2104759408)
            - A((var3 | var7) ^ -350738303, (var2 | var7) ^ (var3 | var7) ^ 720866440);
      } else {
         label96:
         while (true) {
            switch (var3) {
               case -2114751869:
                  var3 ^= -620729550;
                  break label96;
               case 49008447:
               default:
                  var3 ^= 863838760;
                  break;
               case 210971307:
                  var3 ^= 55206157;
                  break label96;
            }
         }

         var10001 = A((var3 | var7) ^ -350738290, (var2 | var7) ^ (var3 | var7) ^ 1410202725)
            ^ A((var3 | var7) ^ -350738289, (var2 | var7) ^ (var3 | var7) ^ 1778258097)
            ^ A((var3 | var7) ^ -350738292, (var2 | var7) ^ (var3 | var7) ^ 2082788210);
      }

      var3 ^= 1381431765;
      this.k = (boolean)var10001;
   }

   public void onDeactivate() {
      int var1 = w & -838047308 ^ y ^ 793409203;
      this.c();
      HwellAddon.sendJoinMessage(this.mc.field_1724);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void t() {
      int var24 = 735808013;
      int var23 = -258986402;
      int var22 = -1753122490;
      int var21 = -793104264;
      int var20 = 1684008168;
      int var19 = 1652602421;
      int var18 = -1000564243;
      int var17 = -1304787347;
      int var14 = w & -1304787347 ^ y ^ -959489562;
      int var16 = 0;
      int var15 = (var14 | var17) ^ -729387162;
      var16 = (var14 | var17) ^ -552872341;

      while (true) {
         switch (var16) {
            case -1713304480:
               this.r();
               this.b.set(this.i);
               this.s = this.n;
               this.u = this.f;
               long var1 = System.currentTimeMillis();
               float var3 = (float)(var1 - this.m)
                  / Float.intBitsToFloat(
                     -A((var15 | var16 ^ var24) ^ var16 ^ -629212123, (var14 | var16 ^ var24) ^ (var15 | var16 ^ var24) ^ var16 ^ -267911155)
                        - A((var15 | var16 ^ var24) ^ var16 ^ -629212126, (var14 | var16 ^ var24) ^ (var15 | var16 ^ var24) ^ var16 ^ -2072045160)
                  );
               this.m = var1;
               if (var3
                  > Float.intBitsToFloat(
                     -A((var15 | var16 ^ var24) ^ var16 ^ -629212125, (var14 | var16 ^ var24) ^ (var15 | var16 ^ var24) ^ var16 ^ -242240243)
                        - A((var15 | var16 ^ var24) ^ var16 ^ -629212128, (var14 | var16 ^ var24) ^ (var15 | var16 ^ var24) ^ var16 ^ -1700090284)
                  )) {
                  var16 = (var14 | var17) ^ -1391313049;
               } else {
                  var16 = (var14 | var17) ^ -1762185937;
               }

               while (true) {
                  switch (var16) {
                     case -1836384025:
                        var15 ^= var16 ^ 1388790654;
                        var16 = (var14 | var17) ^ -1808045576;
                        continue;
                     case -1185902816:
                        var16 = (var14 | var17) ^ -1273923618;
                        continue;
                     case -697996667:
                        if (var3
                           < Float.intBitsToFloat(
                              A((var15 | var16 ^ var20) ^ var16 ^ -1673620488, (var14 | var16 ^ var20) ^ (var15 | var16 ^ var20) ^ var16 ^ 1969687027)
                                 - A((var15 | var16 ^ var20) ^ var16 ^ -1673620485, (var14 | var16 ^ var20) ^ (var15 | var16 ^ var20) ^ var16 ^ 1425228935)
                                 + A((var15 | var16 ^ var20) ^ var16 ^ -1673620486, (var14 | var16 ^ var20) ^ (var15 | var16 ^ var20) ^ var16 ^ 247561611)
                           )) {
                           var16 = (var14 | var17) ^ 1340821709;
                           continue;
                        }
                        break;
                     case 633077547:
                        var3 = Float.intBitsToFloat(
                           -(
                              A((var15 | var16 ^ var22) ^ var16 ^ 1713639274, (var14 | var16 ^ var22) ^ (var15 | var16 ^ var22) ^ var16 ^ -1705781397)
                                 ^ A((var15 | var16 ^ var22) ^ var16 ^ 1713639253, (var14 | var16 ^ var22) ^ (var15 | var16 ^ var22) ^ var16 ^ 206055117)
                           )
                        );
                        var16 = (var14 | var17) ^ -1762185937;
                        continue;
                     case 1118480435:
                        var3 = Float.intBitsToFloat(
                           A((var15 | var16 ^ var23) ^ var16 ^ 150032715, (var14 | var16 ^ var23) ^ (var15 | var16 ^ var23) ^ var16 ^ -26405600)
                                 + A((var15 | var16 ^ var23) ^ var16 ^ 150032714, (var14 | var16 ^ var23) ^ (var15 | var16 ^ var23) ^ var16 ^ -1131254307)
                              ^ A((var15 | var16 ^ var23) ^ var16 ^ 150032713, (var14 | var16 ^ var23) ^ (var15 | var16 ^ var23) ^ var16 ^ 1336306222)
                        );
                        break;
                     case 1537859722:
                        var16 = (var14 | var17) ^ -754966330;
                        continue;
                     case 1615655618:
                        var15 ^= var16 ^ -644317235;
                        var16 = (var14 | var17) ^ 551466344;
                        continue;
                     case 1652602389:
                        class_243 var4 = class_243.method_1030(
                           Float.intBitsToFloat(
                              A((var15 | var16 ^ var21) ^ var16 ^ 1755254526, (var14 | var16 ^ var21) ^ (var15 | var16 ^ var21) ^ var16 ^ -2102027105)
                                 + A((var15 | var16 ^ var21) ^ var16 ^ 1755254513, (var14 | var16 ^ var21) ^ (var15 | var16 ^ var21) ^ var16 ^ -2035641156)
                                 + A((var15 | var16 ^ var21) ^ var16 ^ 1755254512, (var14 | var16 ^ var21) ^ (var15 | var16 ^ var21) ^ var16 ^ 1290895290)
                           ),
                           this.n
                        );
                        class_243 var5 = class_243.method_1030(
                           Float.intBitsToFloat(
                              (
                                    A((var15 | var16 ^ var21) ^ var16 ^ 1755254515, (var14 | var16 ^ var21) ^ (var15 | var16 ^ var21) ^ var16 ^ -953586573)
                                       ^ A((var15 | var16 ^ var21) ^ var16 ^ 1755254514, (var14 | var16 ^ var21) ^ (var15 | var16 ^ var21) ^ var16 ^ 1029859095)
                                 )
                                 + A((var15 | var16 ^ var21) ^ var16 ^ 1755254517, (var14 | var16 ^ var21) ^ (var15 | var16 ^ var21) ^ var16 ^ 1706898865)
                           ),
                           this.n
                              + Float.intBitsToFloat(
                                 (
                                       A((var15 | var16 ^ var21) ^ var16 ^ 1755254516, (var14 | var16 ^ var21) ^ (var15 | var16 ^ var21) ^ var16 ^ 1977936762)
                                          ^ A(
                                             (var15 | var16 ^ var21) ^ var16 ^ 1755254519,
                                             (var14 | var16 ^ var21) ^ (var15 | var16 ^ var21) ^ var16 ^ -1218559398
                                          )
                                    )
                                    + A((var15 | var16 ^ var21) ^ var16 ^ 1755254518, (var14 | var16 ^ var21) ^ (var15 | var16 ^ var21) ^ var16 ^ -845828307)
                              )
                        );
                        double var6 = Double.longBitsToDouble(
                           (
                                    9120516127909494915L << (var16 ^ var19) >>> (var16 ^ var19) ^ (long)var15 & 4294967295L
                                       | (9120516127909494915L >>> (var16 ^ var19) ^ (long)var15 & 4294967295L) << (var16 ^ var19)
                                 )
                                 - (
                                    1326819514503270737L << (var16 ^ var19) >>> (var16 ^ var19) ^ (long)var15 & 4294967295L
                                       | (1326819514503270737L >>> (var16 ^ var19) ^ (long)var15 & 4294967295L) << (var16 ^ var19)
                                 )
                              ^ (
                                 -8116258543181911202L << (var16 ^ var19) >>> (var16 ^ var19) ^ (long)var15 & 4294967295L
                                    | (-8116258543181911202L >>> (var16 ^ var19) ^ (long)var15 & 4294967295L) << (var16 ^ var19)
                              )
                        );
                        double var8 = Double.longBitsToDouble(
                           -(
                                 -5247294652468781637L << (var16 ^ var19) >>> (var16 ^ var19) ^ (long)var15 & 4294967295L
                                    | (-5247294652468781637L >>> (var16 ^ var19) ^ (long)var15 & 4294967295L) << (var16 ^ var19)
                              )
                              + (
                                 -5247294652468781637L << (var16 ^ var19) >>> (var16 ^ var19) ^ (long)var15 & 4294967295L
                                    | (-5247294652468781637L >>> (var16 ^ var19) ^ (long)var15 & 4294967295L) << (var16 ^ var19)
                              )
                        );
                        double var10 = Double.longBitsToDouble(
                           -(
                                 -5450561721002589178L << (var16 ^ var19) >>> (var16 ^ var19) ^ (long)var15 & 4294967295L
                                    | (-5450561721002589178L >>> (var16 ^ var19) ^ (long)var15 & 4294967295L) << (var16 ^ var19)
                              )
                              + (
                                 -5450561721002589178L << (var16 ^ var19) >>> (var16 ^ var19) ^ (long)var15 & 4294967295L
                                    | (-5450561721002589178L >>> (var16 ^ var19) ^ (long)var15 & 4294967295L) << (var16 ^ var19)
                              )
                        );
                        double var10000 = (Double)this.a.get()
                           * Double.longBitsToDouble(
                              -(
                                 (
                                       -3083364382721889711L << (var16 ^ var19) >>> (var16 ^ var19) ^ (long)var15 & 4294967295L
                                          | (-3083364382721889711L >>> (var16 ^ var19) ^ (long)var15 & 4294967295L) << (var16 ^ var19)
                                    )
                                    + (
                                       7695050401149277615L << (var16 ^ var19) >>> (var16 ^ var19) ^ (long)var15 & 4294967295L
                                          | (7695050401149277615L >>> (var16 ^ var19) ^ (long)var15 & 4294967295L) << (var16 ^ var19)
                                    )
                              )
                           );
                        double var10001;
                        if (this.g(this.mc.field_1690.field_1867)) {
                           var15 ^= -336358354;
                           var10001 = Double.longBitsToDouble(
                              (
                                       -7634308154329741656L << 32 >>> 32 ^ (long)var15 & 4294967295L
                                          | (-7634308154329741656L >>> 32 ^ (long)var15 & 4294967295L) << 32
                                    )
                                    - (
                                       1556704761932942507L << 32 >>> 32 ^ (long)var15 & 4294967295L
                                          | (1556704761932942507L >>> 32 ^ (long)var15 & 4294967295L) << 32
                                    )
                                 ^ (
                                    -8553806076183926333L << 32 >>> 32 ^ (long)var15 & 4294967295L
                                       | (-8553806076183926333L >>> 32 ^ (long)var15 & 4294967295L) << 32
                                 )
                           );
                        } else {
                           var15 ^= -336358354;
                           var10001 = Double.longBitsToDouble(
                              -(
                                 (
                                       -3494734825691119858L << 32 >>> 32 ^ (long)var15 & 4294967295L
                                          | (-3494734825691119858L >>> 32 ^ (long)var15 & 4294967295L) << 32
                                    )
                                    ^ (
                                       1121454792363638542L << 32 >>> 32 ^ (long)var15 & 4294967295L
                                          | (1121454792363638542L >>> 32 ^ (long)var15 & 4294967295L) << 32
                                    )
                              )
                           );
                        }

                        var15 ^= -107445765;
                        double var12 = var10000 * var10001;
                        if (this.c) {
                           var16 = (var14 | var17) ^ 594123834;
                        } else {
                           var16 = (var14 | var17) ^ -1842963201;
                        }

                        while (true) {
                           label179:
                           while (true) {
                              label177:
                              while (true) {
                                 label171:
                                 while (true) {
                                    label169:
                                    while (true) {
                                       label155:
                                       while (true) {
                                          switch (var16) {
                                             case -1976129136:
                                                var16 = (var14 | var17) ^ -428039817;
                                                continue;
                                             case -1694329020:
                                                var15 ^= var16 ^ 1812515447;
                                                break label169;
                                             case -1654808997:
                                                var15 ^= var16 ^ 1757578897;
                                                var16 = (var14 | var17) ^ 1578640490;
                                                continue;
                                             case -1465648249:
                                                if (this.j) {
                                                   var16 = (var14 | var17) ^ 980303107;
                                                   continue;
                                                }
                                                break label179;
                                             case -1381567473:
                                                var15 ^= var16 ^ 1216685044;
                                                var16 = (var14 | var17) ^ -1797691311;
                                                continue;
                                             case -1229630281:
                                                var16 = (var14 | var17) ^ 854017568;
                                                continue;
                                             case -1213178456:
                                                if (this.p) {
                                                   var16 = (var14 | var17) ^ -299101971;
                                                   continue;
                                                }
                                                break;
                                             case -1153081844:
                                                var8 += var12;
                                                break label179;
                                             case -1025057790:
                                                var16 = (var14 | var17) ^ -317261918;
                                                continue;
                                             case -1000564275:
                                                this.i.x = this.i.x
                                                   + var6
                                                      * (double)var3
                                                      * Double.longBitsToDouble(
                                                         (
                                                               (
                                                                     -1596323461464333019L << (var16 ^ var18) >>> (var16 ^ var18) ^ (long)var15 & 4294967295L
                                                                        | (-1596323461464333019L >>> (var16 ^ var18) ^ (long)var15 & 4294967295L)
                                                                           << (var16 ^ var18)
                                                                  )
                                                                  ^ (
                                                                     1249749827274227704L << (var16 ^ var18) >>> (var16 ^ var18) ^ (long)var15 & 4294967295L
                                                                        | (1249749827274227704L >>> (var16 ^ var18) ^ (long)var15 & 4294967295L)
                                                                           << (var16 ^ var18)
                                                                  )
                                                            )
                                                            - (
                                                               -8777634431968874052L << (var16 ^ var18) >>> (var16 ^ var18) ^ (long)var15 & 4294967295L
                                                                  | (-8777634431968874052L >>> (var16 ^ var18) ^ (long)var15 & 4294967295L) << (var16 ^ var18)
                                                            )
                                                      );
                                                this.i.y = this.i.y
                                                   + var8
                                                      * (double)var3
                                                      * Double.longBitsToDouble(
                                                         -(
                                                               -692975526618659951L << (var16 ^ var18) >>> (var16 ^ var18) ^ (long)var15 & 4294967295L
                                                                  | (-692975526618659951L >>> (var16 ^ var18) ^ (long)var15 & 4294967295L) << (var16 ^ var18)
                                                            )
                                                            - (
                                                               -3924339991342941071L << (var16 ^ var18) >>> (var16 ^ var18) ^ (long)var15 & 4294967295L
                                                                  | (-3924339991342941071L >>> (var16 ^ var18) ^ (long)var15 & 4294967295L) << (var16 ^ var18)
                                                            )
                                                      );
                                                this.i.z = this.i.z
                                                   + var10
                                                      * (double)var3
                                                      * Double.longBitsToDouble(
                                                         (
                                                               -5274732404713765576L << (var16 ^ var18) >>> (var16 ^ var18) ^ (long)var15 & 4294967295L
                                                                  | (-5274732404713765576L >>> (var16 ^ var18) ^ (long)var15 & 4294967295L) << (var16 ^ var18)
                                                            )
                                                            - (
                                                               1248087272732880308L << (var16 ^ var18) >>> (var16 ^ var18) ^ (long)var15 & 4294967295L
                                                                  | (1248087272732880308L >>> (var16 ^ var18) ^ (long)var15 & 4294967295L) << (var16 ^ var18)
                                                            )
                                                            + (
                                                               -2821854187696590051L << (var16 ^ var18) >>> (var16 ^ var18) ^ (long)var15 & 4294967295L
                                                                  | (-2821854187696590051L >>> (var16 ^ var18) ^ (long)var15 & 4294967295L) << (var16 ^ var18)
                                                            )
                                                      );
                                                return;
                                             case -858397970:
                                                var16 = (var14 | var17) ^ 1308525025;
                                                continue;
                                             case -791149210:
                                                switch (var15) {
                                                   case -1536172768:
                                                   default:
                                                      var16 = (var14 | var17) ^ -1978150122;
                                                      continue;
                                                   case -917932462:
                                                      var16 = (var14 | var17) ^ 1840859305;
                                                      continue;
                                                   case 1049841373:
                                                      var16 = (var14 | var17) ^ -1757991173;
                                                      continue;
                                                }
                                             case -707640361:
                                                var16 = (var14 | var17) ^ -2065098521;
                                                continue;
                                             case -691715146:
                                                var16 = (var14 | var17) ^ -2009245259;
                                                continue;
                                             case -144043855:
                                                var6 -= var4.field_1352 * var12;
                                                var10 -= var4.field_1350 * var12;
                                                break;
                                             case 37736962:
                                                if (this.l) {
                                                   var16 = (var14 | var17) ^ 545168475;
                                                   continue;
                                                }
                                                break label155;
                                             case 281509530:
                                                var6 -= var5.field_1352 * var12;
                                                var10 -= var5.field_1350 * var12;
                                                break label177;
                                             case 412602112:
                                                var16 = (var14 | var17) ^ 30527324;
                                                continue;
                                             case 441914734:
                                                var15 ^= var16 ^ -1092057271;
                                                var16 = (var14 | var17) ^ -192672273;
                                                continue;
                                             case 464332879:
                                                var8 -= var12;
                                                break label171;
                                             case 1227848995:
                                                if (this.t) {
                                                   var16 = (var14 | var17) ^ 2089645693;
                                                   continue;
                                                }
                                                break label177;
                                             case 1636626710:
                                                var15 ^= var16 ^ -1529307825;
                                             case 16273651:
                                                var16 = (var14 | var17) ^ 644078219;
                                                continue;
                                             case 1650636732:
                                                if (this.k) {
                                                   var16 = (var14 | var17) ^ 878511087;
                                                   continue;
                                                }
                                                break label171;
                                             case 1688027922:
                                                var15 ^= var16 ^ 1551693480;
                                                var16 = (var14 | var17) ^ 1091273285;
                                                continue;
                                             case 1713749935:
                                                var15 ^= var16 ^ 1831948136;
                                                var16 = (var14 | var17) ^ -1080778034;
                                                continue;
                                             case 1918027530:
                                                var6 += var4.field_1352 * var12;
                                                var10 += var4.field_1350 * var12;
                                                var16 = (var14 | var17) ^ -1842963201;
                                                continue;
                                             case 2091650299:
                                                var15 ^= var16 ^ -1539195147;
                                                break label169;
                                             case 2122745432:
                                                var6 += var5.field_1352 * var12;
                                                var10 += var5.field_1350 * var12;
                                                break label155;
                                             default:
                                                continue;
                                          }

                                          var16 = (var14 | var17) ^ -320025981;
                                       }

                                       var16 = (var14 | var17) ^ -1868668862;
                                    }

                                    var16 = (var14 | var17) ^ 1074695002;
                                 }

                                 var16 = (var14 | var17) ^ -163344610;
                              }

                              var16 = (var14 | var17) ^ 1810252214;
                           }

                           var16 = (var14 | var17) ^ 1528638434;
                        }
                     default:
                        continue;
                  }

                  var16 = (var14 | var17) ^ 1680924426;
               }
            case 29690563:
               var15 ^= var16 ^ 112463666;
               var16 = (var14 | var17) ^ 1868223373;
               break;
            case 699402630:
               if (this.mc.field_1690 == null) {
                  var16 = (var14 | var17) ^ -1466298002;
               } else {
                  var16 = (var14 | var17) ^ -142682834;
               }
               break;
            case 1287997774:
               return;
            case 1579273859:
               var15 ^= var16 ^ 441978872;
               var16 = (var14 | var17) ^ -1166109021;
         }
      }
   }

   public void u(int var1) {
      int var4 = w & 878224104 ^ y ^ 752475466;
      int var5 = (var4 | 878224104) ^ 1022825838;
      double var2 = Math.max(
         Double.longBitsToDouble(
            (5787572454399857013L << 32 >>> 32 ^ (long)var5 & 4294967295L | (5787572454399857013L >>> 32 ^ (long)var5 & 4294967295L) << 32)
                  - (1879792527421462816L << 32 >>> 32 ^ (long)var5 & 4294967295L | (1879792527421462816L >>> 32 ^ (long)var5 & 4294967295L) << 32)
               ^ (-8511188002339560756L << 32 >>> 32 ^ (long)var5 & 4294967295L | (-8511188002339560756L >>> 32 ^ (long)var5 & 4294967295L) << 32)
         ),
         (Double)this.a.get()
            * Double.longBitsToDouble(
               (
                     (-2244132129751023132L << 32 >>> 32 ^ (long)var5 & 4294967295L | (-2244132129751023132L >>> 32 ^ (long)var5 & 4294967295L) << 32)
                        ^ (-2556012245118709331L << 32 >>> 32 ^ (long)var5 & 4294967295L | (-2556012245118709331L >>> 32 ^ (long)var5 & 4294967295L) << 32)
                  )
                  + (-8975735747269457811L << 32 >>> 32 ^ (long)var5 & 4294967295L | (-8975735747269457811L >>> 32 ^ (long)var5 & 4294967295L) << 32)
            )
      );
      this.a
         .set(
            Math.max(
               Double.longBitsToDouble(
                  (-4825120019833503753L << 32 >>> 32 ^ (long)var5 & 4294967295L | (-4825120019833503753L >>> 32 ^ (long)var5 & 4294967295L) << 32)
                     + (7985757492929509317L << 32 >>> 32 ^ (long)var5 & 4294967295L | (7985757492929509317L >>> 32 ^ (long)var5 & 4294967295L) << 32)
                     - (7798906323589624735L << 32 >>> 32 ^ (long)var5 & 4294967295L | (7798906323589624735L >>> 32 ^ (long)var5 & 4294967295L) << 32)
               ),
               Math.min(
                  Double.longBitsToDouble(
                     -(-1696529560524121349L << 32 >>> 32 ^ (long)var5 & 4294967295L | (-1696529560524121349L >>> 32 ^ (long)var5 & 4294967295L) << 32)
                        ^ (6322852277740463363L << 32 >>> 32 ^ (long)var5 & 4294967295L | (6322852277740463363L >>> 32 ^ (long)var5 & 4294967295L) << 32)
                  ),
                  (Double)this.a.get() + (double)var1 * var2
               )
            )
         );
   }

   @EventHandler(
      priority = 100
   )
   private void v(MouseScrollEvent var1) {
      int var7 = -458167787;
      int var6 = -1663542458;
      int var5 = 1905942666;
      int var2 = w & -1663542458 ^ y ^ -2129561178;
      int var4 = 0;
      int var3 = (var2 | var6) ^ 1113050138;
      var4 = (var2 | var6) ^ 1498354138;

      while (true) {
         switch (var4) {
            case -1900945137:
               var3 ^= var4 ^ -1550278381;
               var4 = (var2 | var6) ^ -865756347;
               continue;
            case -510911971:
               return;
            case -458167755:
               if (var1.value
                  != Double.longBitsToDouble(
                     (
                           -4354958826646923661L << (var4 ^ var7) >>> (var4 ^ var7) ^ (long)var3 & 4294967295L
                              | (-4354958826646923661L >>> (var4 ^ var7) ^ (long)var3 & 4294967295L) << (var4 ^ var7)
                        )
                        - (
                           -5208746937850556586L << (var4 ^ var7) >>> (var4 ^ var7) ^ (long)var3 & 4294967295L
                              | (-5208746937850556586L >>> (var4 ^ var7) ^ (long)var3 & 4294967295L) << (var4 ^ var7)
                        )
                        - (
                           842467565242834710L << (var4 ^ var7) >>> (var4 ^ var7) ^ (long)var3 & 4294967295L
                              | (842467565242834710L >>> (var4 ^ var7) ^ (long)var3 & 4294967295L) << (var4 ^ var7)
                        )
                  )) {
                  var4 = (var2 | var6) ^ -550082412;
                  continue;
               }
               break;
            case 1218136954:
               var3 ^= var4 ^ -398661133;
               var4 = (var2 | var6) ^ 1551098354;
               continue;
            case 1657377659:
               var4 = (var2 | var6) ^ -557559704;
               continue;
            case 1664854919:
               if (this.mc.field_1755 == null) {
                  var4 = (var2 | var6) ^ 860756704;
                  continue;
               }
               break;
            case 1905942698:
               int var10001;
               if (var1.value
                  > Double.longBitsToDouble(
                     (
                           4630962112226697238L << (var4 ^ var5) >>> (var4 ^ var5) ^ (long)var3 & 4294967295L
                              | (4630962112226697238L >>> (var4 ^ var5) ^ (long)var3 & 4294967295L) << (var4 ^ var5)
                        )
                        + (
                           -1655937583202492122L << (var4 ^ var5) >>> (var4 ^ var5) ^ (long)var3 & 4294967295L
                              | (-1655937583202492122L >>> (var4 ^ var5) ^ (long)var3 & 4294967295L) << (var4 ^ var5)
                        )
                        + (
                           -2074981997948786981L << (var4 ^ var5) >>> (var4 ^ var5) ^ (long)var3 & 4294967295L
                              | (-2074981997948786981L >>> (var4 ^ var5) ^ (long)var3 & 4294967295L) << (var4 ^ var5)
                        )
                  )) {
                  var3 ^= 1068409796;
                  var10001 = A((var3 | var6) ^ 153000062, (var2 | var6) ^ (var3 | var6) ^ -1764460219)
                     - A((var3 | var6) ^ 153000063, (var2 | var6) ^ (var3 | var6) ^ 1286073582)
                     + A((var3 | var6) ^ 153000060, (var2 | var6) ^ (var3 | var6) ^ 224483595);
               } else {
                  var3 ^= 1068409796;
                  var10001 = A((var3 | var6) ^ 153000061, (var2 | var6) ^ (var3 | var6) ^ -1924944750)
                        + A((var3 | var6) ^ 153000058, (var2 | var6) ^ (var3 | var6) ^ -845569618)
                     ^ A((var3 | var6) ^ 153000059, (var2 | var6) ^ (var3 | var6) ^ 1630165808);
               }

               var3 ^= 13822700;
               this.u(var10001);
               var1.cancel();
               return;
            default:
               continue;
         }

         var4 = (var2 | var6) ^ -177950571;
      }
   }

   private void w() {
      int var5 = 787843916;
      int var4 = 1811210427;
      int var1 = w & 787843916 ^ y ^ -1569756033;
      int var3 = 0;
      int var2 = (var1 | var5) ^ -969199931;
      var3 = (var1 | var5) ^ 893002019;

      while (true) {
         switch (var3) {
            case -1269252304:
               var2 ^= var3 ^ 994968190;
               var3 = (var1 | var5) ^ 2079622283;
               break;
            case -403530473:
               return;
            case 198168159:
               if (this.mc.field_1690 == null) {
                  var3 = (var1 | var5) ^ 529065353;
               } else {
                  var3 = (var1 | var5) ^ -1968353204;
               }
               break;
            case 561842933:
               var2 ^= var3 ^ -1212032693;
               var3 = (var1 | var5) ^ -653823381;
               break;
            case 1157721079:
               this.mc
                  .field_1690
                  .field_1894
                  .method_23481(
                     (boolean)(A((var2 | var3 ^ var4) ^ var3 ^ -836906209, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 967633139)
                           - A((var2 | var3 ^ var4) ^ var3 ^ -836906210, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ -861460869)
                        ^ A((var2 | var3 ^ var4) ^ var3 ^ -836906223, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ -1067269004))
                  );
               this.mc.field_1690.field_1881.method_23481((boolean)(-(-0)));
               this.mc
                  .field_1690
                  .field_1849
                  .method_23481(
                     (boolean)(-(
                        A((var2 | var3 ^ var4) ^ var3 ^ -836906224, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 111561242)
                           + A((var2 | var3 ^ var4) ^ var3 ^ -836906221, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ -476962081)
                     ))
                  );
               this.mc
                  .field_1690
                  .field_1913
                  .method_23481(
                     (boolean)(A((var2 | var3 ^ var4) ^ var3 ^ -836906222, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 1551140681)
                        + A((var2 | var3 ^ var4) ^ var3 ^ -836906219, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ -560081992)
                        - A((var2 | var3 ^ var4) ^ var3 ^ -836906220, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 2024329357))
                  );
               this.mc
                  .field_1690
                  .field_1903
                  .method_23481(
                     (boolean)(A((var2 | var3 ^ var4) ^ var3 ^ -836906217, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ -1294897562)
                        - A((var2 | var3 ^ var4) ^ var3 ^ -836906218, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 1812112215)
                        - A((var2 | var3 ^ var4) ^ var3 ^ -836906007, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ -718332881))
                  );
               this.mc
                  .field_1690
                  .field_1832
                  .method_23481(
                     (boolean)(-(
                        A((var2 | var3 ^ var4) ^ var3 ^ -836906008, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ 311854111)
                           ^ A((var2 | var3 ^ var4) ^ var3 ^ -836906005, (var1 | var3 ^ var4) ^ (var2 | var3 ^ var4) ^ var3 ^ -270081401)
                     ))
                  );
               return;
         }
      }
   }

   public FreeCamModule() {
      int var1 = w & -805053909 ^ y ^ -1340721781;
      super(
         HwellAddon.HWELLADDON_CUSTOM,
         "hwell free cam",
         "Move freely."
      );
      this.v = this.settings.getDefaultGroup();
      this.a = this.v
         .add(
            ((Builder)((Builder)new Builder().name("speed"))
                  .description("Move freely."))
               .defaultValue(0.8)
               .range(0.05, 20.0)
               .sliderRange(0.05, 20.0)
               .build()
         );
      this.r = this.v
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("stay-sneaking"))
                     .description("Keep sneaking if already sneaking."))
                  .defaultValue(true))
               .build()
         );
      this.i = new Vector3d();
      this.b = new Vector3d();
      this.g = -1.0;
      this.e = -1.0;
   }

   private boolean y(int var1) {
      int var8 = 165891605;
      int var7 = -2088567388;
      int var6 = 1196307474;
      int var5 = 153001371;
      int var2 = w & 165891605 ^ y ^ -1029673845;
      int var4 = 0;
      int var3 = (var2 | var8) ^ -817019654;
      var4 = (var2 | var8) ^ -1711205266;

      int var10000;
      label31:
      while (true) {
         switch (var4) {
            case -1973308495:
               var10000 = A((var3 | var4 ^ var7) ^ var4 ^ -1787356638, (var2 | var4 ^ var7) ^ (var3 | var4 ^ var7) ^ var4 ^ 1876485871)
                  + A((var3 | var4 ^ var7) ^ var4 ^ -1787356639, (var2 | var4 ^ var7) ^ (var3 | var4 ^ var7) ^ var4 ^ -1788837400)
                  - A((var3 | var4 ^ var7) ^ var4 ^ -1787356640, (var2 | var4 ^ var7) ^ (var3 | var4 ^ var7) ^ var4 ^ -965047255);
               break label31;
            case -825839752:
               var3 ^= var4 ^ -1854693079;
               var4 = (var2 | var8) ^ -242328220;
               continue;
            case -504431941:
               if (this.mc.method_22683() != null) {
                  var4 = (var2 | var8) ^ -1808864939;
                  continue;
               }
               break;
            case -272562304:
               var4 = (var2 | var8) ^ 2064792923;
               continue;
            case 16634766:
               if (GLFW.glfwGetKey(this.mc.method_22683().method_4490(), var1)
                  == A((var3 | var4 ^ var5) ^ var4 ^ 1241479770, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ 1797789998)
                     + A((var3 | var4 ^ var5) ^ var4 ^ 1241479771, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ 346632824)
                     - A((var3 | var4 ^ var5) ^ var4 ^ 1241479772, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ 1313093045)) {
                  var4 = (var2 | var8) ^ -1255587411;
                  continue;
               }
               break;
            case 1070003505:
               var3 ^= var4 ^ 1618213728;
               var4 = (var2 | var8) ^ 893555922;
               continue;
            case 1319991815:
               var10000 = A((var3 | var4 ^ var6) ^ var4 ^ 1371263881, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ 889683125)
                  + A((var3 | var4 ^ var6) ^ var4 ^ 1371263880, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ -1676643890)
                  - A((var3 | var4 ^ var6) ^ var4 ^ 1371263883, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ -196922972);
               break label31;
            default:
               continue;
         }

         var4 = (var2 | var8) ^ 1143544804;
      }

      var3 ^= 181211045;
      return (boolean)var10000;
   }

   @EventHandler
   private void z(GameLeftEvent var1) {
      int var2 = w & 89606403 ^ y ^ 227495656;
      this.c();
      this.toggle();
   }
}
