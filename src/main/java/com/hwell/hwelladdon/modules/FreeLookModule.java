package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import com.hwell.hwelladdon.HwellAddon;
import java.lang.invoke.MethodHandles;
import meteordevelopment.meteorclient.events.game.GameLeftEvent;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_3532;
import net.minecraft.class_5498;

public class FreeLookModule extends Module {
   private class_5498 a;
   public float b;
   public static final int j = StringDecrypt.c(MethodHandles.lookup().lookupClass(), l ^ -873417128);
   private double c;
   public float d;
   public float e;
   private static final int[] k;
   private final Setting<Boolean> f;
   private double g;
   public float h;
   private final SettingGroup i;
   private static final int l = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 954473154);

   public static D b() {
      int var0 = j & 800213360 ^ l ^ -1463485706;
      return (D)Modules.get().get(D.class);
   }

   public void d(double var1, double var3) {
      int var7 = -127079795;
      int var5 = j & -127079795 ^ l ^ 965461092;
      int var6 = (var5 | var7) ^ 833415945;
      this.d = this.e;
      this.b = this.h;
      this.e = class_3532.method_15393(this.e + (float)var1);
      this.h = class_3532.method_15363(
         this.h + (float)var3,
         Float.intBitsToFloat(
            m((var6 | var7) ^ 2124942114, (var5 | var7) ^ (var6 | var7) ^ 1708517897)
                  + m((var6 | var7) ^ 2124942113, (var5 | var7) ^ (var6 | var7) ^ 656258133)
               ^ m((var6 | var7) ^ 2124942112, (var5 | var7) ^ (var6 | var7) ^ 815003752)
         ),
         Float.intBitsToFloat(
            (
                  m((var6 | var7) ^ 2124942143, (var5 | var7) ^ (var6 | var7) ^ 1480060578)
                     ^ m((var6 | var7) ^ 2124942142, (var5 | var7) ^ (var6 | var7) ^ 1226950022)
               )
               + m((var6 | var7) ^ 2124942141, (var5 | var7) ^ (var6 | var7) ^ -1983722264)
         )
      );
   }

   public double e(float var1) {
      int var2 = j & -1213925563 ^ l ^ -1167540223;
      return (double)this.e;
   }

   public void onDeactivate() {
      int var1 = j & -2132158801 ^ l ^ -1090859679;
      this.i();
   }

   private static int m(int var0, int var1) {
      int var4 = -1101456981;
      int var3 = l ^ 864433598;
      int var2 = k[var0 ^ (var3 | var4) ^ 990665309] ^ var1 ^ var0;
      var2 ^= (var3 | var4) ^ -1092911411;
      var2 -= (var3 | var4) ^ -1092914585;
      var2 -= (var3 | var4) ^ -1092923787;
      var2 += (var3 | var4) ^ -1092906811;
      var2 ^= (var3 | var4) ^ -1092915873;
      var2 -= (var3 | var4) ^ -1092913656;
      return var2 ^ (var3 | var4) ^ -1092906619;
   }

   public double f(float var1) {
      int var2 = j & 176610257 ^ l ^ 1442023735;
      return (double)this.h;
   }

   public boolean h() {
      int var1 = j & 2090274132 ^ l ^ 1278833820;
      return (Boolean)this.f.get();
   }

   private void i() {
      int var4 = 1611245722;
      int var1 = j & 1611245722 ^ l ^ -546199107;
      int var3 = 0;
      int var2 = (var1 | var4) ^ -487782568;
      var3 = (var1 | var4) ^ -1852761141;

      while (true) {
         switch (var3) {
            case -1318985826:
               return;
            case 1014988801:
               var2 ^= var3 ^ 261366046;
               var3 = (var1 | var4) ^ 1162638656;
               break;
            case 1214890868:
               var2 ^= var3 ^ 1776745507;
               var3 = (var1 | var4) ^ -1910558726;
               break;
            case 1706864917:
               if (this.mc.field_1690 == null) {
                  var3 = (var1 | var4) ^ -934139169;
               } else {
                  var3 = (var1 | var4) ^ -1136367190;
               }
               break;
            case 2050131236:
               class_5498 var10001;
               if (this.a == null) {
                  var2 ^= 1363611186;
                  var10001 = class_5498.field_26664;
               } else {
                  label44:
                  while (true) {
                     switch (var2) {
                        case -1320850294:
                        default:
                           var2 ^= -1264690566;
                           break label44;
                        case 927961809:
                           var2 ^= 1363611186;
                           break label44;
                        case 1416381104:
                           var2 ^= 1072800477;
                     }
                  }

                  var10001 = this.a;
               }

               label38:
               while (true) {
                  switch (var2) {
                     case 1299185675:
                        var2 ^= 870830253;
                        break;
                     case 1491831257:
                        var2 ^= 1836949037;
                        break label38;
                     case 1711840483:
                     default:
                        var2 ^= 1803097474;
                        break label38;
                  }
               }

               this.mc.field_1690.method_31043(var10001);
               this.c = Double.longBitsToDouble(
                  -(2368426202538912830L << 32 >>> 32 ^ (long)var2 & 4294967295L | (2368426202538912830L >>> 32 ^ (long)var2 & 4294967295L) << 32)
                     - (2238756216261104576L << 32 >>> 32 ^ (long)var2 & 4294967295L | (2238756216261104576L >>> 32 ^ (long)var2 & 4294967295L) << 32)
               );
               this.g = Double.longBitsToDouble(
                  -(
                     (-4436414302366462866L << 32 >>> 32 ^ (long)var2 & 4294967295L | (-4436414302366462866L >>> 32 ^ (long)var2 & 4294967295L) << 32)
                        + (9043596721166480272L << 32 >>> 32 ^ (long)var2 & 4294967295L | (9043596721166480272L >>> 32 ^ (long)var2 & 4294967295L) << 32)
                  )
               );
               return;
         }
      }
   }

   public FreeLookModule() {
      int var1 = j & -1886783195 ^ l ^ -1353980211;
      super(
         HwellAddon.HWELLADDON_CUSTOM,
         "hwell free look",
         "Look around without turning the way you walk."
      );
      this.i = this.settings.getDefaultGroup();
      this.f = this.i
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("see-through-walls"))
                     .description("Let the camera pass through blocks."))
                  .defaultValue(false))
               .build()
         );
      this.c = -1.0;
      this.g = -1.0;
   }

   static {
      int var2 = -311177310;
      int var1 = 0;
      int var0 = l ^ 1069595608;
      var1 = var2 ^ 829946828;

      while (true) {
         switch (var1) {
            case -603704210:
               var1 = var2 ^ -1859378501;
               break;
            case -348987172:
               byte var10000 = 0;
               byte var10001 = 0;
               var0 ^= 840207816;
               k = new int[(var0 | var2) ^ -277348355];
               var0 ^= -798933969;
               byte[] var10002 = " \u0004==\u00adñ>¨åYØ¶îçÍî0/¦\u0018í¤~\u0092Q\u009dD¿:7´M\u0011×\u0094ÀÛJ\u0015^°r½¤®¾ÅrïjÃÊè\t¢Ê#ÜX\u0099ÛQ´¢k)oH\u0014k¹äÅ\u0004y¶"
                  .getBytes("ISO-8859-1");

               int var32;
               int var41;
               do {
                  var0 ^= 368556366;
                  var0 ^= 640896665;
                  var41 = (var10002[var10001] & 255) << 24;
                  var0 ^= 735778841;
                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= -936585452;
                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= 923582139;
                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= 417023169;
                  var41 |= var10005 | var10006 | var10007;
                  var0 ^= -1397986716;
                  var10005 = (var0 | var2) ^ -653899061 ^ j;
                  var0 ^= 1905522858;
                  k[var10000] = var41 ^ var10005;
                  var10000 += 1;
                  var32 = var10001 + 4;
                  var10001 += 4;
                  var41 = var10002.length;
                  var0 ^= 584798318;
               } while (var32 < var41);

               var0 ^= 1218687593;
               return;
            case 2086661401:
               var0 ^= var1 ^ -1258626130;
               var1 = var2 ^ 104935294;
         }
      }
   }

   public void onActivate() {
      int var5 = 2081849996;
      int var4 = -1389112453;
      int var1 = j & -1389112453 ^ l ^ -1345051175;
      int var3 = 0;
      int var2 = (var1 | var4) ^ 2118388932;
      var3 = (var1 | var4) ^ -1542845637;

      while (true) {
         label57:
         while (true) {
            label53:
            while (true) {
               switch (var3) {
                  case -2070244593:
                     var2 ^= var3 ^ 633208038;
                     var3 = (var1 | var4) ^ -777685673;
                     continue;
                  case -1861297810:
                     var2 ^= var3 ^ -551371895;
                     break;
                  case -1772168297:
                     if (this.mc.field_1690 != null) {
                        var3 = (var1 | var4) ^ 690578676;
                        continue;
                     }
                     break label53;
                  case -1444420603:
                     this.toggle();
                     return;
                  case -1139494645:
                     var3 = (var1 | var4) ^ 72619006;
                     continue;
                  case -893201205:
                     switch (var2) {
                        case -738723009:
                        default:
                           var3 = (var1 | var4) ^ 1019031189;
                           continue;
                        case 1505254358:
                           var3 = (var1 | var4) ^ -1863631320;
                           continue;
                        case 1806292178:
                           var3 = (var1 | var4) ^ -1340927092;
                           continue;
                     }
                  case -608792428:
                     break label57;
                  case 163183808:
                     HwellAddon.sendJoinMessage(this.mc.field_1724);
                     if (this.mc.field_1724 != null) {
                        var3 = (var1 | var4) ^ -1218465080;
                        continue;
                     }
                     break label53;
                  case 451691827:
                     var3 = (var1 | var4) ^ 1005399148;
                     continue;
                  case 497083511:
                     var2 ^= var3 ^ 1037849591;
                     break;
                  case 1029229011:
                     var2 ^= var3 ^ -236826142;
                     break label57;
                  case 2081850028:
                     this.e = this.mc.field_1724.method_36454();
                     this.h = this.mc.field_1724.method_36455();
                     this.d = this.e;
                     this.b = this.h;
                     this.a = this.mc.field_1690.method_31044();
                     this.mc.field_1690.method_31043(class_5498.field_26665);
                     this.c = Double.longBitsToDouble(
                        -(
                              -2461685234832055857L << (var3 ^ var5) >>> (var3 ^ var5) ^ (long)var2 & 4294967295L
                                 | (-2461685234832055857L >>> (var3 ^ var5) ^ (long)var2 & 4294967295L) << (var3 ^ var5)
                           )
                           ^ (
                              -7072435176311284175L << (var3 ^ var5) >>> (var3 ^ var5) ^ (long)var2 & 4294967295L
                                 | (-7072435176311284175L >>> (var3 ^ var5) ^ (long)var2 & 4294967295L) << (var3 ^ var5)
                           )
                     );
                     this.g = Double.longBitsToDouble(
                        (
                              (
                                    6687242678971256363L << (var3 ^ var5) >>> (var3 ^ var5) ^ (long)var2 & 4294967295L
                                       | (6687242678971256363L >>> (var3 ^ var5) ^ (long)var2 & 4294967295L) << (var3 ^ var5)
                                 )
                                 ^ (
                                    -9044248808797059424L << (var3 ^ var5) >>> (var3 ^ var5) ^ (long)var2 & 4294967295L
                                       | (-9044248808797059424L >>> (var3 ^ var5) ^ (long)var2 & 4294967295L) << (var3 ^ var5)
                                 )
                           )
                           + (
                              -7787023644288326749L << (var3 ^ var5) >>> (var3 ^ var5) ^ (long)var2 & 4294967295L
                                 | (-7787023644288326749L >>> (var3 ^ var5) ^ (long)var2 & 4294967295L) << (var3 ^ var5)
                           )
                     );
                     return;
                  default:
                     continue;
               }

               var3 = (var1 | var4) ^ 296175344;
            }

            var3 = (var1 | var4) ^ 1980065647;
         }

         var3 = (var1 | var4) ^ 1735467824;
      }
   }

   @EventHandler
   private void k(GameLeftEvent var1) {
      int var2 = j & 967369545 ^ l ^ -423078107;
      this.i();
      this.toggle();
   }

   public void l(double var1, double var3) {
      int var18 = -1658217050;
      int var17 = 1846446712;
      int var16 = -2114751216;
      int var13 = j & 1846446712 ^ l ^ -964113055;
      int var15 = 0;
      int var14 = (var13 | var17) ^ -2104778324;
      var15 = (var13 | var17) ^ 1928811518;

      while (true) {
         switch (var15) {
            case -2114751184:
               double var5 = var1 - this.c;
               double var7 = var3 - this.g;
               this.c = var1;
               this.g = var3;
               double var9 = (Double)this.mc.field_1690.method_42495().method_41753()
                     * Double.longBitsToDouble(
                        (
                              1806607255930431919L << (var15 ^ var16) >>> (var15 ^ var16) ^ (long)var14 & 4294967295L
                                 | (1806607255930431919L >>> (var15 ^ var16) ^ (long)var14 & 4294967295L) << (var15 ^ var16)
                           )
                           + (
                              7054104920420938848L << (var15 ^ var16) >>> (var15 ^ var16) ^ (long)var14 & 4294967295L
                                 | (7054104920420938848L >>> (var15 ^ var16) ^ (long)var14 & 4294967295L) << (var15 ^ var16)
                           )
                           - (
                              6666254036393762178L << (var15 ^ var16) >>> (var15 ^ var16) ^ (long)var14 & 4294967295L
                                 | (6666254036393762178L >>> (var15 ^ var16) ^ (long)var14 & 4294967295L) << (var15 ^ var16)
                           )
                     )
                  + Double.longBitsToDouble(
                     -(
                           -2937507396796614493L << (var15 ^ var16) >>> (var15 ^ var16) ^ (long)var14 & 4294967295L
                              | (-2937507396796614493L >>> (var15 ^ var16) ^ (long)var14 & 4294967295L) << (var15 ^ var16)
                        )
                        + (
                           1720760435330799113L << (var15 ^ var16) >>> (var15 ^ var16) ^ (long)var14 & 4294967295L
                              | (1720760435330799113L >>> (var15 ^ var16) ^ (long)var14 & 4294967295L) << (var15 ^ var16)
                        )
                  );
               double var11 = var9
                  * var9
                  * var9
                  * Double.longBitsToDouble(
                     (
                           (
                                 -2575712910653547823L << (var15 ^ var16) >>> (var15 ^ var16) ^ (long)var14 & 4294967295L
                                    | (-2575712910653547823L >>> (var15 ^ var16) ^ (long)var14 & 4294967295L) << (var15 ^ var16)
                              )
                              ^ (
                                 -4797350377721619324L << (var15 ^ var16) >>> (var15 ^ var16) ^ (long)var14 & 4294967295L
                                    | (-4797350377721619324L >>> (var15 ^ var16) ^ (long)var14 & 4294967295L) << (var15 ^ var16)
                              )
                        )
                        + (
                           -4366849794964845931L << (var15 ^ var16) >>> (var15 ^ var16) ^ (long)var14 & 4294967295L
                              | (-4366849794964845931L >>> (var15 ^ var16) ^ (long)var14 & 4294967295L) << (var15 ^ var16)
                        )
                  );
               this.d(-var5 * var11, -var7 * var11);
               return;
            case -1990573900:
               this.c = var1;
               this.g = var3;
               return;
            case -1658217082:
               if (this.c
                  == Double.longBitsToDouble(
                     (
                              -6880536631621742060L << (var15 ^ var18) >>> (var15 ^ var18) ^ (long)var14 & 4294967295L
                                 | (-6880536631621742060L >>> (var15 ^ var18) ^ (long)var14 & 4294967295L) << (var15 ^ var18)
                           )
                           + (
                              -8311122728911151737L << (var15 ^ var18) >>> (var15 ^ var18) ^ (long)var14 & 4294967295L
                                 | (-8311122728911151737L >>> (var15 ^ var18) ^ (long)var14 & 4294967295L) << (var15 ^ var18)
                           )
                        ^ (
                           9040679523800342471L << (var15 ^ var18) >>> (var15 ^ var18) ^ (long)var14 & 4294967295L
                              | (9040679523800342471L >>> (var15 ^ var18) ^ (long)var14 & 4294967295L) << (var15 ^ var18)
                        )
                  )) {
                  var15 = (var13 | var17) ^ 1393779490;
               } else {
                  var15 = (var13 | var17) ^ -249823729;
               }
               break;
            case -1127371430:
               var14 ^= var15 ^ -1591175335;
               var15 = (var13 | var17) ^ 1719963340;
               break;
            case 516239479:
               var14 ^= var15 ^ 1845963933;
               var15 = (var13 | var17) ^ 1848490824;
         }
      }
   }
}
