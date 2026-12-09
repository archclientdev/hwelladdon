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
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1268;
import net.minecraft.class_1802;
import net.minecraft.class_2868;
import net.minecraft.class_2886;

public class ExpAnticrashModule extends Module {
   private final Setting<Keybind> a;
   private final SettingGroup b;
   private long c;
   private final Setting<Integer> d;
   public static final int g = StringDecrypt.c(MethodHandles.lookup().lookupClass(), i ^ -1728299826);
   private final Setting<Integer> e;
   private static final int[] h;
   private final Setting<Boolean> f;
   private static final int i = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 1768949150);

   public String getInfoString() {
      int var2 = g & -1496839492 ^ i ^ 455452044;
      String var1 = StrinKeyPearlModule.valueOf(this.e.get());
      return var1 + "x";
   }

   @EventHandler
   private void d(Post var1) {
      int var14 = 1946959358;
      int var13 = 1986502851;
      int var12 = -2106292978;
      int var11 = -1738119874;
      int var10 = -1729159181;
      int var7 = g & -1729159181 ^ i ^ 131137626;
      int var9 = 0;
      int var8 = (var7 | var10) ^ -1238303470;
      var9 = (var7 | var10) ^ -864535194;

      while (true) {
         label214:
         while (true) {
            switch (var9) {
               case -2045101082:
                  var9 = (var7 | var10) ^ -2097819081;
                  continue;
               case -1924590135:
                  if (this.mc.field_1687 != null) {
                     var9 = (var7 | var10) ^ -394226549;
                     continue;
                  }
                  break label214;
               case -1063574646:
                  switch (var8) {
                     case -1760238468:
                        var9 = (var7 | var10) ^ 336998127;
                        continue;
                     case 222075758:
                     default:
                        var9 = (var7 | var10) ^ -200015427;
                        continue;
                     case 1338999525:
                        var9 = (var7 | var10) ^ 261855962;
                        continue;
                  }
               case -303476456:
                  var8 ^= var9 ^ 386643022;
               case -706662448:
                  var9 = (var7 | var10) ^ 962878589;
                  continue;
               case -161159891:
                  var8 ^= var9 ^ -279076363;
                  break;
               case 233537098:
                  var8 ^= var9 ^ 1063240625;
                  break;
               case 293596028:
                  var9 = (var7 | var10) ^ -560031137;
                  continue;
               case 636238668:
                  var9 = (var7 | var10) ^ 1958111806;
                  continue;
               case 660727208:
                  if (this.mc.field_1761 != null) {
                     var9 = (var7 | var10) ^ 740184103;
                     continue;
                  }
                  break label214;
               case 778520354:
                  var8 ^= var9 ^ -271795511;
                  var9 = (var7 | var10) ^ -859642489;
                  continue;
               case 893229680:
                  return;
               case 898056849:
                  if (this.mc.field_1724 != null) {
                     var9 = (var7 | var10) ^ -602716997;
                     continue;
                  }
                  break label214;
               case 2064297408:
                  long var2 = System.currentTimeMillis();
                  if (var2 - this.c < (long)((Integer)this.d.get()).intValue()) {
                     var9 = (var7 | var10) ^ 1444819272;
                  } else {
                     var9 = (var7 | var10) ^ -1836634749;
                  }

                  while (true) {
                     switch (var9) {
                        case -1821749117:
                           var8 ^= var9 ^ 1872543449;
                           var9 = (var7 | var10) ^ 393724103;
                           continue;
                        case -1344188737:
                           var8 ^= var9 ^ 1859297561;
                           var9 = (var7 | var10) ^ -920129409;
                           continue;
                        case -1144143849:
                           var9 = (var7 | var10) ^ -1135397843;
                           continue;
                        case -293028048:
                           int var4 = j((var8 | var9 ^ var13) ^ var9 ^ -1682294541, (var7 | var9 ^ var13) ^ (var8 | var9 ^ var13) ^ var9 ^ -634923008)
                              ^ j((var8 | var9 ^ var13) ^ var9 ^ -1682294542, (var7 | var9 ^ var13) ^ (var8 | var9 ^ var13) ^ var9 ^ 575003038)
                              ^ j((var8 | var9 ^ var13) ^ var9 ^ -1682294539, (var7 | var9 ^ var13) ^ (var8 | var9 ^ var13) ^ var9 ^ 1303718063);
                           int var5 = -(
                              j((var8 | var9 ^ var13) ^ var9 ^ -1682294540, (var7 | var9 ^ var13) ^ (var8 | var9 ^ var13) ^ var9 ^ -681964753)
                                 - j((var8 | var9 ^ var13) ^ var9 ^ -1682294537, (var7 | var9 ^ var13) ^ (var8 | var9 ^ var13) ^ var9 ^ -1296578792)
                           );

                           label194:
                           while (true) {
                              var9 = (var7 | var10) ^ -1977978442;

                              while (true) {
                                 label181:
                                 while (true) {
                                    switch (var9) {
                                       case -2061648254:
                                          this.mc.method_1562().method_52787(new class_2868(var4));
                                          break;
                                       case -2060442321:
                                          var8 ^= var9 ^ 173601005;
                                          var9 = (var7 | var10) ^ 1630725225;
                                          continue;
                                       case -1890944457:
                                          var8 ^= var9 ^ 1562885612;
                                          var9 = (var7 | var10) ^ 157339828;
                                          continue;
                                       case -1731355746:
                                          var5++;
                                          continue label194;
                                       case -1184030863:
                                          int var6 = -(-0);

                                          label160:
                                          while (true) {
                                             var9 = (var7 | var10) ^ -550303284;

                                             while (true) {
                                                label156:
                                                while (true) {
                                                   switch (var9) {
                                                      case -1782790005:
                                                         if ((Boolean)this.f.get()) {
                                                            var9 = (var7 | var10) ^ 756986878;
                                                            continue;
                                                         }
                                                         break;
                                                      case -1521960726:
                                                         var6++;
                                                         continue label160;
                                                      case -723399671:
                                                         var9 = (var7 | var10) ^ 441835838;
                                                         continue;
                                                      case -475357495:
                                                         this.mc.field_1724.method_31548().method_61496(var5);
                                                         if (this.mc.method_1562() != null) {
                                                            var9 = (var7 | var10) ^ -739875202;
                                                            continue;
                                                         }
                                                         break;
                                                      case -320658931:
                                                         this.mc
                                                            .method_1562()
                                                            .method_52787(
                                                               new class_2886(
                                                                  class_1268.field_5808,
                                                                  -j(
                                                                        (var8 | var9 ^ var14) ^ var9 ^ -1194261036,
                                                                        (var7 | var9 ^ var14) ^ (var8 | var9 ^ var14) ^ var9 ^ 1455602406
                                                                     )
                                                                     + j(
                                                                        (var8 | var9 ^ var14) ^ var9 ^ -1194261035,
                                                                        (var7 | var9 ^ var14) ^ (var8 | var9 ^ var14) ^ var9 ^ 493012076
                                                                     ),
                                                                  this.mc.field_1724.method_36454(),
                                                                  this.mc.field_1724.method_36455()
                                                               )
                                                            );
                                                         this.mc.field_1724.method_6104(class_1268.field_5808);
                                                         break label156;
                                                      case -58277314:
                                                         this.c = var2;
                                                         return;
                                                      case 633647317:
                                                         var8 ^= var9 ^ 1509062430;
                                                         var9 = (var7 | var10) ^ -1995515462;
                                                         continue;
                                                      case 650933819:
                                                         var8 ^= var9 ^ -2072885993;
                                                         var9 = (var7 | var10) ^ -1312269784;
                                                         continue;
                                                      case 706288009:
                                                         var9 = (var7 | var10) ^ -1121300113;
                                                         continue;
                                                      case 836025006:
                                                         var8 ^= var9 ^ -279163319;
                                                         var9 = (var7 | var10) ^ 1555547933;
                                                         continue;
                                                      case 1120049936:
                                                         var8 ^= var9 ^ -2020505790;
                                                         var9 = (var7 | var10) ^ 1816377212;
                                                         continue;
                                                      case 1154821784:
                                                         this.mc.method_1562().method_52787(new class_2868(var5));
                                                         break;
                                                      case 1211573727:
                                                         if (var6 < (Integer)this.e.get()) {
                                                            var9 = (var7 | var10) ^ -600060126;
                                                         } else {
                                                            var9 = (var7 | var10) ^ -1153571609;
                                                         }
                                                         continue;
                                                      case 1592244238:
                                                         var8 ^= var9 ^ -1223025315;
                                                         var9 = (var7 | var10) ^ 91864521;
                                                         continue;
                                                      case 1855383555:
                                                         var9 = (var7 | var10) ^ 354180602;
                                                         continue;
                                                      case 1894884941:
                                                         if (this.mc.field_1724.method_6047().method_31574(class_1802.field_8287)) {
                                                            var9 = (var7 | var10) ^ -1754687500;
                                                            continue;
                                                         }
                                                         break label156;
                                                      default:
                                                         continue;
                                                   }

                                                   var9 = (var7 | var10) ^ -1491548167;
                                                }

                                                var9 = (var7 | var10) ^ -936655527;
                                             }
                                          }
                                       case -1077906157:
                                          var5 = this.mc.field_1724.method_31548().method_67532();
                                          this.mc.field_1724.method_31548().method_61496(var4);
                                          if (this.mc.method_1562() != null) {
                                             var9 = (var7 | var10) ^ -396079324;
                                             continue;
                                          }
                                          break;
                                       case -628834569:
                                          var8 ^= var9 ^ -2042576154;
                                          var9 = (var7 | var10) ^ -1512012296;
                                          continue;
                                       case -331985679:
                                          var8 ^= var9 ^ -1326305056;
                                          var9 = (var7 | var10) ^ -1359481533;
                                          continue;
                                       case -329760455:
                                          var8 ^= var9 ^ -1822117050;
                                          var9 = (var7 | var10) ^ 1083334790;
                                          continue;
                                       case -257970365:
                                          return;
                                       case 9009869:
                                          if (var4
                                             == (
                                                j((var8 | var9 ^ var11) ^ var9 ^ 883629329, (var7 | var9 ^ var11) ^ (var8 | var9 ^ var11) ^ var9 ^ 1780058224)
                                                      - j(
                                                         (var8 | var9 ^ var11) ^ var9 ^ 883629330,
                                                         (var7 | var9 ^ var11) ^ (var8 | var9 ^ var11) ^ var9 ^ -1015728515
                                                      )
                                                   ^ j(
                                                      (var8 | var9 ^ var11) ^ var9 ^ 883629331,
                                                      (var7 | var9 ^ var11) ^ (var8 | var9 ^ var11) ^ var9 ^ 802819902
                                                   )
                                             )) {
                                             var9 = (var7 | var10) ^ 1991574976;
                                          } else {
                                             var9 = (var7 | var10) ^ -1293343404;
                                          }
                                          continue;
                                       case 295383251:
                                          var9 = (var7 | var10) ^ 2095235445;
                                          continue;
                                       case 446405373:
                                          if (var5
                                             < -(
                                                j((var8 | var9 ^ var12) ^ var9 ^ 749321531, (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ -1875876544)
                                                   - j(
                                                      (var8 | var9 ^ var12) ^ var9 ^ 749321508,
                                                      (var7 | var9 ^ var12) ^ (var8 | var9 ^ var12) ^ var9 ^ 1879956011
                                                   )
                                             )) {
                                             var9 = (var7 | var10) ^ 595312896;
                                             continue;
                                          }
                                          break label181;
                                       case 1259756195:
                                          var8 ^= var9 ^ 175116218;
                                          var9 = (var7 | var10) ^ 1178536676;
                                          continue;
                                       case 1460177588:
                                          var4 = var5;
                                          break label181;
                                       case 1545599503:
                                          if (this.mc.field_1724.method_31548().method_5438(var5).method_31574(class_1802.field_8287)) {
                                             var9 = (var7 | var10) ^ 365507334;
                                          } else {
                                             var9 = (var7 | var10) ^ 2093963992;
                                          }
                                          continue;
                                       case 1645491339:
                                          var8 ^= var9 ^ -521180081;
                                          var9 = (var7 | var10) ^ -109705926;
                                          continue;
                                       case 1944391233:
                                          var8 ^= var9 ^ -1605785710;
                                          var9 = (var7 | var10) ^ -479927030;
                                       default:
                                          continue;
                                    }

                                    var9 = (var7 | var10) ^ 363282126;
                                 }

                                 var9 = (var7 | var10) ^ -1679078532;
                              }
                           }
                        case 645114262:
                           if (((Keybind)this.a.get()).isSet()) {
                              var9 = (var7 | var10) ^ 1110622176;
                              continue;
                           }
                           break;
                        case 819498888:
                           return;
                        case 1168919514:
                           if (!((Keybind)this.a.get()).isPressed()) {
                              var9 = (var7 | var10) ^ -1544157212;
                              continue;
                           }
                           break;
                        case 1193667469:
                           return;
                        case 1510570003:
                           var8 ^= var9 ^ -996477842;
                           var9 = (var7 | var10) ^ -1092971398;
                           continue;
                        case 1803047540:
                           var8 ^= var9 ^ -1726999154;
                           var9 = (var7 | var10) ^ -544418207;
                        default:
                           continue;
                     }

                     var9 = (var7 | var10) ^ 1788161908;
                  }
               default:
                  continue;
            }

            var9 = (var7 | var10) ^ 2145731601;
         }

         var9 = (var7 | var10) ^ -677889835;
      }
   }

   static {
      int var2 = 1949883740;
      int var1 = 0;
      int var0 = i ^ -29568775;
      var1 = var2 ^ 632398648;

      while (true) {
         switch (var1) {
            case -1816418606:
               byte var10000 = 0;
               byte var10001 = 0;

               label49:
               while (true) {
                  switch (var0) {
                     case -2115982285:
                     default:
                        var0 ^= -257640103;
                        break;
                     case -2017157946:
                        var0 ^= -1510798881;
                        break label49;
                     case -1568324202:
                        var0 ^= -1427422642;
                        break label49;
                  }
               }

               h = new int[(var0 | var2) ^ 1983896952];
               var0 ^= -1723119575;
               byte[] var10002 = "\"\u0089øl}\u001a4^Îø0\u0012ÁJU\u000b¯Fï\"8\u007f§É¨érÄ\u009dõ2³§\u000f\u0086\u0088ÉÛöPØ¹!u-B2ð©¸C\u0095\u0019\ne5|ç©\u0001X Þi¸\u009daV\u0094\bäØ\u008bðq§<)ø\u008d\u0018TÂÂSô¼I:\u000bëÍ5Á¶¨íXú`Ú¹ÿ±¯µ8\u0011QcÑs^g¡S£ýVãå öÅ~sNIdý\u0091U\u008fbpx¯²p\u009a\u0092#ÎàA(â\u001e"
                  .getBytes("ISO-8859-1");

               int var32;
               int var41;
               do {
                  var0 ^= 1623244512;
                  var0 ^= -1019139948;
                  var41 = (var10002[var10001] & 255) << 24;
                  var0 ^= -890282199;
                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= -545174798;
                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= -1633062488;
                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= -476816815;
                  var41 |= var10005 | var10006 | var10007;
                  var0 ^= -660390310;
                  var10005 = (var0 | var2) ^ -555641874 ^ g;
                  var0 ^= 298381708;
                  h[var10000] = var41 ^ var10005;
                  var10000 += 1;
                  var32 = var10001 + 4;
                  var10001 += 4;
                  var41 = var10002.length;
                  var0 ^= 45705088;
               } while (var32 < var41);

               var0 ^= 1971707954;
               return;
            case 1367965284:
               var1 = var2 ^ 596712974;
               break;
            case 1470743378:
               var0 ^= var1 ^ 1353839472;
               var1 = var2 ^ -410813554;
         }
      }
   }

   public ExpAnticrashModule() {
      int var3 = 48970304;
      int var1 = g & 48970304 ^ i ^ 1470588250;
      int var2 = (var1 | var3) ^ 1296102000;
      super(
         HwellAddon.HWELLADDON_CUSTOM,
         "hwell-exp-anticrash",
         "Ném EXP siêu nhanh, tự dò hotbar và chống crash."
      );
      this.b = this.settings.getDefaultGroup();
      this.a = this.b
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("trigger-key"))
                     .description("Phím tắt để ném EXP."))
                  .defaultValue(Keybind.none()))
               .build()
         );
      this.e = this.b
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("amount"))
                     .description("Số lượng bình EXP ném mỗi lần (1-15)."))
                  .defaultValue(1))
               .range(1, j((var2 | var3) ^ -885914782, (var1 | var3) ^ (var2 | var3) ^ -114603661))
               .noSlider()
               .build()
         );
      this.d = this.b
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("delay"))
                     .description("Độ trễ giữa các lần ném (ms) từ 0-100."))
                  .defaultValue(0))
               .range(0, j((var2 | var3) ^ -885914779, (var1 | var3) ^ (var2 | var3) ^ 706766787))
               .noSlider()
               .build()
         );
      this.f = this.b
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("silent-swap"))
                     .description("Giữ nguyên slot trên màn hình (không bị đổi qua lại)."))
                  .defaultValue(true))
               .build()
         );
      this.c = 0L;
   }

   public void onActivate() {
      int var1 = g & 739524443 ^ i ^ 1886169671;
      HwellAddon.sendJoinMessage(this.mc.field_1724);
      this.c = -(-0L);
   }

   private static int j(int var0, int var1) {
      int var4 = -1007440669;
      int var3 = i ^ 939355872;
      int var2 = h[var0 ^ (var3 | var4) ^ 1713522377] ^ var1 ^ var0;
      var2 += (var3 | var4) ^ -872427210;
      var2 ^= (var3 | var4) ^ -872469714;
      var2 += (var3 | var4) ^ -872448629;
      var2 ^= (var3 | var4) ^ -872436791;
      var2 += (var3 | var4) ^ -872458857;
      var2 -= (var3 | var4) ^ -872415271;
      var2 ^= (var3 | var4) ^ -872453970;
      var2 ^= (var3 | var4) ^ -872430304;
      return var2 ^ (var3 | var4) ^ -872426644;
   }
}
