package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import com.hwell.hwelladdon.HwellAddon;
import java.lang.invoke.MethodHandles;
import meteordevelopment.meteorclient.events.world.ParticleEvent;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_2398;

public class CrystalsOptimizerModule extends Module {
   private final Setting<Boolean> a;
   private final Setting<Boolean> b;
   public static final int f = StringDecrypt.c(MethodHandles.lookup().lookupClass(), h ^ -1769666258);
   private static final int[] g;
   private final Setting<Boolean> c;
   private final Setting<Boolean> d;
   private final SettingGroup e;
   private static final int h = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), -346857554);

   private static int j(int var0, int var1) {
      int var4 = 260406929;
      int var3 = h ^ 1140145355;
      int var2 = g[var0 ^ (var3 | var4) ^ -480286250] ^ var1 ^ var0;
      var2 -= (var3 | var4) ^ -271212373;
      var2 -= (var3 | var4) ^ -271238039;
      var2 += (var3 | var4) ^ -271198693;
      var2 -= (var3 | var4) ^ -271219537;
      var2 ^= (var3 | var4) ^ -271215313;
      var2 -= (var3 | var4) ^ -271244140;
      var2 += (var3 | var4) ^ -271225156;
      return var2 + ((var3 | var4) ^ -271202607);
   }

   static {
      int var2 = -709932515;
      int var1 = 0;
      int var0 = h ^ -1470528511;
      var1 = var2 ^ 29710410;

      while (true) {
         switch (var1) {
            case -731245993:
               var1 = var2 ^ -165701381;
               break;
            case 598790886:
               var0 ^= var1 ^ -1533832175;
               var1 = var2 ^ -533100971;
               break;
            case 899075144:
               byte var10000 = 0;
               byte var10001 = 0;
               byte[] var10002 = "¡A\u0084@ä\u0013Ñ'@\u0096\u008e\bùÇ×>7ìÓkï\u0000Ié·\u0094\u0080âwÜïK\u0082þý>\u001dæ±\u0085c\u009c½\u0005Y\u009d\u0092\u008a\u0016\u008a:X^\u0007\u0017\u00008í\u0091ÀÁ\u0099f§\u0092s\u0090¬Ø\u0087§\u000e½\u0080\u0004óIä¶é»'Ñ;é|\tÄ\u0015\u0017ä\u000f"
                  .getBytes("ISO-8859-1");
               var0 ^= -1118930920;
               g = new int[(var0 | var2) ^ -37753944];
               var0 ^= -414838693;

               int var32;
               int var41;
               do {
                  var0 ^= -524146747;
                  var0 ^= 53615043;
                  var41 = (var10002[var10001] & 255) << 24;
                  var0 ^= -832065660;
                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= 1901259167;
                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= -2093486711;
                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= -641615221;
                  var41 |= var10005 | var10006 | var10007;
                  var0 ^= -1188472816;
                  var10005 = (var0 | var2) ^ -996885321 ^ f;
                  var0 ^= 749312848;
                  g[var10000] = var41 ^ var10005;
                  var10000 += 1;
                  var32 = var10001 + 4;
                  var10001 += 4;
                  var41 = var10002.length;
                  var0 ^= -1816925089;
               } while (var32 < var41);

               var0 ^= 104723379;
               return;
         }
      }
   }

   public void onActivate() {
      int var1 = f & 1528645220 ^ h ^ 1137343867;
      HwellAddon.sendJoinMessage(this.mc.field_1724);
   }

   @EventHandler
   private void g(ParticleEvent var1) {
      int var5 = 1346116278;
      int var2 = f & 1346116278 ^ h ^ -769970597;
      int var4 = 0;
      int var3 = (var2 | var5) ^ -1996865890;
      var4 = (var2 | var5) ^ -1809145715;

      while (true) {
         label156:
         while (true) {
            label154:
            while (true) {
               label142:
               while (true) {
                  label140:
                  while (true) {
                     label130:
                     while (true) {
                        switch (var4) {
                           case -1935407662:
                              var3 ^= var4 ^ 54123410;
                              break label130;
                           case -1897898704:
                              break label156;
                           case -1755933456:
                              if ((Boolean)this.b.get()) {
                                 var4 = (var2 | var5) ^ 1842611722;
                                 continue;
                              }
                              break label140;
                           case -1744217077:
                              if ((Boolean)this.d.get()) {
                                 var4 = (var2 | var5) ^ 395473565;
                                 continue;
                              }
                              break;
                           case -1576173548:
                              var1.cancel();
                              return;
                           case -1521922711:
                              if (var1.particle == class_2398.field_11221) {
                                 var4 = (var2 | var5) ^ 817629442;
                                 continue;
                              }
                              break label140;
                           case -1242228885:
                              var4 = (var2 | var5) ^ -1631834776;
                              continue;
                           case -1071996218:
                              var3 ^= var4 ^ 1477867366;
                              var4 = (var2 | var5) ^ -1371406673;
                              continue;
                           case -859747783:
                              if (var1.particle == class_2398.field_11203) {
                                 var4 = (var2 | var5) ^ -220257649;
                                 continue;
                              }
                              break label142;
                           case -833516374:
                              return;
                           case -763461360:
                              if ((Boolean)this.a.get()) {
                                 var4 = (var2 | var5) ^ 1816247587;
                                 continue;
                              }
                              break label142;
                           case -665137392:
                              var3 ^= var4 ^ -1344409509;
                              var4 = (var2 | var5) ^ -567083093;
                              continue;
                           case -494710057:
                              var1.cancel();
                              break label154;
                           case -401219790:
                              if (var1.particle == null) {
                                 var4 = (var2 | var5) ^ -1851610966;
                              } else {
                                 var4 = (var2 | var5) ^ 1289864334;
                              }
                              continue;
                           case -308422891:
                              var3 ^= var4 ^ -879312984;
                              var4 = (var2 | var5) ^ -1301351659;
                              continue;
                           case -99959234:
                              if ((Boolean)this.c.get()) {
                                 var4 = (var2 | var5) ^ 520877165;
                                 continue;
                              }
                              break label154;
                           case 276742812:
                              var4 = (var2 | var5) ^ -1325517434;
                              continue;
                           case 300644789:
                              var4 = (var2 | var5) ^ -646565162;
                              continue;
                           case 419465047:
                              var1.cancel();
                              return;
                           case 473813714:
                              switch (var3) {
                                 case -490540666:
                                 default:
                                    var4 = (var2 | var5) ^ -258246035;
                                    continue;
                                 case -66055779:
                                    var4 = (var2 | var5) ^ 555052552;
                                    continue;
                                 case 1502862312:
                                    var4 = (var2 | var5) ^ 1130903345;
                                    continue;
                              }
                           case 572139824:
                              var1.cancel();
                              return;
                           case 656532097:
                              var3 ^= var4 ^ -589255506;
                              var4 = (var2 | var5) ^ -466213964;
                              continue;
                           case 819903281:
                              var3 ^= var4 ^ 1158975513;
                              var4 = (var2 | var5) ^ -345380017;
                              continue;
                           case 862482950:
                              if (var1.particle == class_2398.field_11236) {
                                 var4 = (var2 | var5) ^ -1536839505;
                                 continue;
                              }
                              break;
                           case 934702848:
                              var3 ^= var4 ^ 557756719;
                              var4 = (var2 | var5) ^ 401370531;
                              continue;
                           case 1062684814:
                              var3 ^= var4 ^ 315260970;
                              break label156;
                           case 1283684029:
                              var3 ^= var4 ^ -1695853425;
                              var4 = (var2 | var5) ^ 1579505295;
                              continue;
                           case 1563038135:
                              var3 ^= var4 ^ 2001692735;
                              break label130;
                           case 1664388050:
                              var4 = (var2 | var5) ^ 166776446;
                              continue;
                           case 1806503202:
                              var4 = (var2 | var5) ^ 1331105209;
                              continue;
                           case 1808994844:
                              return;
                           case 1976545729:
                              if (var1.particle == class_2398.field_11251) {
                                 var4 = (var2 | var5) ^ -909481772;
                                 continue;
                              }
                              break label154;
                           case 2057868611:
                              var4 = (var2 | var5) ^ 1698691304;
                              continue;
                           case 2068565065:
                              var3 ^= var4 ^ 1564366279;
                              var4 = (var2 | var5) ^ -2043297407;
                           default:
                              continue;
                        }

                        var4 = (var2 | var5) ^ -1138369159;
                     }

                     var4 = (var2 | var5) ^ 110619388;
                  }

                  var4 = (var2 | var5) ^ 1528732990;
               }

               var4 = (var2 | var5) ^ 125088758;
            }

            var4 = (var2 | var5) ^ 1267273919;
         }

         var4 = (var2 | var5) ^ 1610788205;
      }
   }

   public CrystalsOptimizerModule() {
      int var1 = f & -1503729496 ^ h ^ -435174770;
      super(
         HwellAddon.HWELLADDON_CUSTOM,
         "Hwell CrystalsOptimizer",
         "Tắt particle khi crystal nổ — không khói, không lag."
      );
      this.e = this.settings.getDefaultGroup();
      this.b = this.e
         .add(
            ((Builder)((Builder)((Builder)new Builder()
                        .name("no-explosion-emitter"))
                     .description("Tắt particle vụ nổ lớn (khói crystal)."))
                  .defaultValue(true))
               .build()
         );
      this.d = this.e
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("no-explosion"))
                     .description("Tắt particle vụ nổ nhỏ."))
                  .defaultValue(true))
               .build()
         );
      this.a = this.e
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("no-poof"))
                     .description("Tắt khói trắng."))
                  .defaultValue(true))
               .build()
         );
      this.c = this.e
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("no-smoke"))
                     .description("Tắt khói SMOKE."))
                  .defaultValue(false))
               .build()
         );
   }
}
