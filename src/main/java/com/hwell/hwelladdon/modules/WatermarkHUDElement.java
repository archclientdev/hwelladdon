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

public class WatermarkHUDElement extends HudElement {
   public static final int j = StringDecrypt.c(MethodHandles.lookup().lookupClass(), l ^ 1864915335);
   private final Setting<SettingColor> a;
   private final Setting<Boolean> b;
   private static final int[] k;
   private final Setting<Double> c;
   public static final HudElementInfo<m> d;
   private final Setting<Boolean> e;
   private final Setting<Boolean> f;
   private final SettingGroup g;
   private final class_310 h;
   private final Setting<Boolean> i;
   private static final int l = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 1395960622);

   private Color a(float var1) {
      int var10 = -1621565813;
      int var9 = 1952775159;
      int var8 = 314685110;
      int var7 = -223853883;
      int var6 = 1284218065;
      int var5 = 93120967;
      int var2 = j & -223853883 ^ l ^ -2037695276;
      int var4 = 0;
      int var3 = (var2 | var7) ^ -562328244;
      var4 = (var2 | var7) ^ 1217373427;

      while (true) {
         switch (var4) {
            case -2033403598:
               if (var1
                  > Float.intBitsToFloat(
                     (
                           j((var3 | var4 ^ var9) ^ var4 ^ -1895375411, (var2 | var4 ^ var9) ^ (var3 | var4 ^ var9) ^ var4 ^ 1425448555)
                              ^ j((var3 | var4 ^ var9) ^ var4 ^ -1895375410, (var2 | var4 ^ var9) ^ (var3 | var4 ^ var9) ^ var4 ^ -794954202)
                        )
                        + j((var3 | var4 ^ var9) ^ var4 ^ -1895375409, (var2 | var4 ^ var9) ^ (var3 | var4 ^ var9) ^ var4 ^ -375072760)
                  )) {
                  var4 = (var2 | var7) ^ 664285864;
               } else {
                  var4 = (var2 | var7) ^ -1571855469;
               }
               continue;
            case -1422068705:
               var3 ^= var4 ^ -911568932;
            case -785102769:
               var4 = (var2 | var7) ^ -212470599;
               continue;
            case -1126896233:
               var4 = (var2 | var7) ^ -1688410455;
               continue;
            case -1104945644:
               if (var1
                  > Float.intBitsToFloat(
                     -(
                        j((var3 | var4 ^ var6) ^ var4 ^ -1292987396, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ -1383985352)
                           ^ j((var3 | var4 ^ var6) ^ var4 ^ -1292987395, (var2 | var4 ^ var6) ^ (var3 | var4 ^ var6) ^ var4 ^ -905098025)
                     )
                  )) {
                  var4 = (var2 | var7) ^ 104311630;
               } else {
                  var4 = (var2 | var7) ^ -1600613419;
               }
               continue;
            case -1096631354:
               var3 ^= var4 ^ 812969597;
               break;
            case -529927053:
               return new Color(
                  j((var3 | var4 ^ var8) ^ var4 ^ -520635003, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ -441333269)
                     + j((var3 | var4 ^ var8) ^ var4 ^ -520635004, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ 480654471)
                     - j((var3 | var4 ^ var8) ^ var4 ^ -520635001, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ -510616063),
                  j((var3 | var4 ^ var8) ^ var4 ^ -520635002, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ -17564921)
                     + j((var3 | var4 ^ var8) ^ var4 ^ -520634951, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ -187657239)
                     - j((var3 | var4 ^ var8) ^ var4 ^ -520634952, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ -1887346475),
                  j((var3 | var4 ^ var8) ^ var4 ^ -520634949, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ -1538555349)
                        - j((var3 | var4 ^ var8) ^ var4 ^ -520634950, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ 1886564905)
                     ^ j((var3 | var4 ^ var8) ^ var4 ^ -520634947, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ 1971022479),
                  j((var3 | var4 ^ var8) ^ var4 ^ -520634948, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ 1813796864)
                     ^ j((var3 | var4 ^ var8) ^ var4 ^ -520634945, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ 1864717171)
                     ^ j((var3 | var4 ^ var8) ^ var4 ^ -520634946, (var2 | var4 ^ var8) ^ (var3 | var4 ^ var8) ^ var4 ^ 30709686)
               );
            case -258223703:
               var3 ^= var4 ^ 1250266597;
               var4 = (var2 | var7) ^ 25743845;
               continue;
            case -148591870:
               return new Color(
                  (
                        j((var3 | var4 ^ var5) ^ var4 ^ -201327904, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ 203405769)
                           ^ j((var3 | var4 ^ var5) ^ var4 ^ -201327903, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -1187521854)
                     )
                     + j((var3 | var4 ^ var5) ^ var4 ^ -201327898, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ 1116561583),
                  j((var3 | var4 ^ var5) ^ var4 ^ -201327897, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -1394676931)
                        - j((var3 | var4 ^ var5) ^ var4 ^ -201327900, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -1904937839)
                     ^ j((var3 | var4 ^ var5) ^ var4 ^ -201327899, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ 2113707104),
                  j((var3 | var4 ^ var5) ^ var4 ^ -201327894, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -103239557)
                     + j((var3 | var4 ^ var5) ^ var4 ^ -201327893, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -367811336)
                     - j((var3 | var4 ^ var5) ^ var4 ^ -201327896, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -1674999179),
                  -j((var3 | var4 ^ var5) ^ var4 ^ -201327895, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ -2078687952)
                     ^ j((var3 | var4 ^ var5) ^ var4 ^ -201327890, (var2 | var4 ^ var5) ^ (var3 | var4 ^ var5) ^ var4 ^ 2009074383)
               );
            case -45624970:
               var3 ^= var4 ^ 2012226689;
               break;
            case 100240990:
               switch (var3) {
                  case -271016780:
                     var4 = (var2 | var7) ^ 1208926497;
                     continue;
                  case 795795293:
                     var4 = (var2 | var7) ^ 1569754872;
                     continue;
                  case 1604971573:
                  default:
                     var4 = (var2 | var7) ^ 199994257;
                     continue;
               }
            case 1424169332:
               var3 ^= var4 ^ 1302296104;
               var4 = (var2 | var7) ^ 382045844;
               continue;
            case 1446308146:
               var3 ^= var4 ^ -1858371027;
               var4 = (var2 | var7) ^ 1885389781;
               continue;
            case 1844485198:
               return new Color(
                  j((var3 | var4 ^ var10) ^ var4 ^ 1751969174, (var2 | var4 ^ var10) ^ (var3 | var4 ^ var10) ^ var4 ^ 2140012699)
                     + j((var3 | var4 ^ var10) ^ var4 ^ 1751969175, (var2 | var4 ^ var10) ^ (var3 | var4 ^ var10) ^ var4 ^ -1717269095)
                     + j((var3 | var4 ^ var10) ^ var4 ^ 1751969172, (var2 | var4 ^ var10) ^ (var3 | var4 ^ var10) ^ var4 ^ 532518573),
                  (
                        j((var3 | var4 ^ var10) ^ var4 ^ 1751969173, (var2 | var4 ^ var10) ^ (var3 | var4 ^ var10) ^ var4 ^ -1778389621)
                           ^ j((var3 | var4 ^ var10) ^ var4 ^ 1751969170, (var2 | var4 ^ var10) ^ (var3 | var4 ^ var10) ^ var4 ^ 1802066252)
                     )
                     + j((var3 | var4 ^ var10) ^ var4 ^ 1751969171, (var2 | var4 ^ var10) ^ (var3 | var4 ^ var10) ^ var4 ^ -490242477),
                  j((var3 | var4 ^ var10) ^ var4 ^ 1751969168, (var2 | var4 ^ var10) ^ (var3 | var4 ^ var10) ^ var4 ^ 1125735382)
                        - j((var3 | var4 ^ var10) ^ var4 ^ 1751969169, (var2 | var4 ^ var10) ^ (var3 | var4 ^ var10) ^ var4 ^ 1496541851)
                     ^ j((var3 | var4 ^ var10) ^ var4 ^ 1751969182, (var2 | var4 ^ var10) ^ (var3 | var4 ^ var10) ^ var4 ^ -1001412212),
                  j((var3 | var4 ^ var10) ^ var4 ^ 1751969183, (var2 | var4 ^ var10) ^ (var3 | var4 ^ var10) ^ var4 ^ -279747698)
                        - j((var3 | var4 ^ var10) ^ var4 ^ 1751969180, (var2 | var4 ^ var10) ^ (var3 | var4 ^ var10) ^ var4 ^ 598765839)
                     ^ j((var3 | var4 ^ var10) ^ var4 ^ 1751969181, (var2 | var4 ^ var10) ^ (var3 | var4 ^ var10) ^ var4 ^ -700328211)
               );
            default:
               continue;
         }

         var4 = (var2 | var7) ^ 1249417072;
      }
   }

   public WatermarkHUDElement() {
      int var3 = 1502137986;
      int var1 = j & 1502137986 ^ l ^ 673340728;
      int var2 = (var1 | var3) ^ 1553628702;
      super(d);
      this.h = class_310.method_1551();
      this.g = this.settings.getDefaultGroup();
      this.c = this.g
         .add(
            ((Builder)((Builder)new Builder().name("scale"))
                  .description("Kích thước ô giáp (1.0 = 16px)."))
               .defaultValue(1.0)
               .range(0.5, 3.0)
               .sliderRange(0.5, 3.0)
               .build()
         );
      this.b = this.g
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("horizontal"))
                     .description("Sắp xếp ngang."))
                  .defaultValue(true))
               .build()
         );
      this.i = this.g
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("show-durability"))
                     .description("Hiển thị % độ bền (phía trên ô)."))
                  .defaultValue(true))
               .build()
         );
      this.e = this.g
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("show-durability-bar"))
                     .description("Hiển thị thanh độ bền."))
                  .defaultValue(true))
               .build()
         );
      this.f = this.g
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("show-slot-background"))
                     .description("Hiển thị nền ô."))
                  .defaultValue(true))
               .build()
         );
      this.a = this.g
         .add(
            ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("slot-color"))
                  .description("Màu nền ô."))
               .defaultValue(
                  new SettingColor(
                     j((var2 | var3) ^ -1951574600, (var1 | var3) ^ (var2 | var3) ^ -319123240),
                     j((var2 | var3) ^ -1951574599, (var1 | var3) ^ (var2 | var3) ^ 2060903224),
                     j((var2 | var3) ^ -1951574598, (var1 | var3) ^ (var2 | var3) ^ 346363211),
                     j((var2 | var3) ^ -1951574597, (var1 | var3) ^ (var2 | var3) ^ 1309684282)
                  )
               )
               .build()
         );
   }

   private static int j(int var0, int var1) {
      int var4 = -718165903;
      int var3 = l ^ 1733836391;
      int var2 = k[var0 ^ (var3 | var4) ^ 21299442] ^ var1 ^ var0;
      var2 += (var3 | var4) ^ -143156900;
      var2 += (var3 | var4) ^ -143163687;
      var2 += (var3 | var4) ^ -143192895;
      var2 -= (var3 | var4) ^ -143161189;
      var2 += (var3 | var4) ^ -143152474;
      var2 += (var3 | var4) ^ -143187041;
      return var2 ^ (var3 | var4) ^ -143196072;
   }

   static {
      int var2 = 449552173;
      int var1 = 0;
      int var0 = l ^ 483995801;
      var1 = var2 ^ -2053514288;

      while (true) {
         switch (var1) {
            case -1978992727:
               byte var10000 = 0;
               byte var10001 = 0;
               var0 ^= 1200868424;
               k = new int[(var0 | var2) ^ -19136594];
               var0 ^= 1400840245;
               byte[] var10002 = "ÐÒbÆv]!(ýúÒÍ)±\u007f^5l\u0097\u0011¸¥\u0012\u009bç:oIèDN~Y¾.\u009dèä3-AÈ%\u0086\u000fËÀ¿\u0003á¢±ûÎ¨ø\u001c\u0097\u001eu§&\u0080ò2¡ú\u0017PÖe¿iÁ\u0088ZSÀÎ-~\u000b»1¼\u008bnü\b·µD¥¿%À\u001ctRõ.ðù±/ÊX\u009a\u0090\u0003\u0014\u008e3ï\u0007ñv\u0099\u0017\u0019§\u008c÷Ï\u0089Ä\u0010:ÝpÑè\u0014×BÅ\u0017\u001b1À|ÔF>ÝV¼`&\u009a\u000f\u0082\rÿ´DÓño©\r\u0000V\u00ad\u009b,%Lõ_Ó<¯êõÖ\u009c\u0093·Ñ\t\u009a.\u0082H6\u0081\u009a*×ø\u0015ÞÌ7½Ýìs¸\u0002½\u0090\u0007G\u008fÕ^A\u0097+¢\u008e`&*\u0010;®d \u0002Î\u0092ñìÈ\r\"Q\u001d\u008at\u000fZ\u00988Ó\u0089ê\u0014±T:{7ÄáaZÞÀ¨ 5^Âºá\b(\u0013íÀ®ö\u00010åÚ\u0094\r\u0007VÊ\u00919\u000eå\u009a\u0087/Í çË\u008e<]6x\u000fÿr¼Úo«Â\u0083\tÁøª:n\u0006s\u000b<û\u0012é\u0011Ö¶c`\röq<\b\u0096ý©Ú¢üØ\u0017\u0017£ïÑ:ûÃn^\u0097½\rù©\u001b!\u001döò\u0019îé8Àì©ê5\\û(b@9T4\u0002\n\u001c{þgµ\u0014\u000e\u0083%\u0089ñ\r\u0004\u0002Í\u001b\r¦ç\u0080\u00809öSiÅf\u0017v;\u009d_ïò%ð\u001e°ï\u0088ñ1$Í\u008dØÄòØj.\u008eÔºýÑ¾¿'\u0012N8â\u007f{^éñ\r`³o¬È|D]tË>x\u0011\u009e\u008eÍ§\u007fY\bÆ\u0013¬£\u0087©\u000f£×\u0083WÐÈ~¢@Eðmhæ/\u009b\reOP(\u000e·ò\u008c¸s\u00939 9ÝÒQåë\u001a\u001fD\u0004\u0085\u0013©ÌYyâIÊrj"
                  .getBytes("ISO-8859-1");

               int var32;
               int var41;
               do {
                  var0 ^= -1845724891;
                  var0 ^= 2063420579;

                  label45:
                  while (true) {
                     switch (var0) {
                        case 1558604949:
                           var0 ^= -257303184;
                           break label45;
                        case 1694365345:
                        default:
                           var0 ^= 1056922105;
                           break label45;
                        case 2076043653:
                           var0 ^= 1195304291;
                     }
                  }

                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= 2115311406;
                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= -1846626705;
                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= -626467833;
                  var41 = (var10002[var10001] & 255) << 24 | var10005 | var10006 | var10007;
                  var0 ^= -507250002;
                  var10005 = (var0 | var2) ^ -276784437 ^ j;
                  var0 ^= -113477332;
                  k[var10000] = var41 ^ var10005;
                  var10000 += 1;
                  var32 = var10001 + 4;
                  var10001 += 4;
                  var41 = var10002.length;
                  var0 ^= 906237490;
               } while (var32 < var41);

               var0 ^= -994475350;
               d = new HudElementInfo(
                  HwellAddon.HUD_GROUP,
                  "armor-hud",
                  "Hiển thị giáp + độ bền.",
                  m::new
               );
               return;
            case -1621998339:
               var1 = var2 ^ -576555388;
               break;
            case -949360215:
               var0 ^= var1 ^ 2022992109;
               var1 = var2 ^ -1866372988;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void render(HudRenderer var1) {
      int var68 = 1364803740;
      int var67 = 1104548972;
      int var66 = 1284082969;
      int var65 = 1030698724;
      int var64 = 1835642885;
      int var63 = -1940899016;
      int var62 = -2129681843;
      int var61 = 738048195;
      int var60 = 159550330;
      int var59 = -846844044;
      int var58 = -930936236;
      int var57 = 1371177336;
      int var56 = 249213045;
      int var55 = 900190194;
      int var54 = 1436208080;
      int var53 = -109371049;
      int var52 = 1306300412;
      int var51 = -541104710;
      int var48 = j & -846844044 ^ l ^ 297665659;
      int var50 = 0;
      int var49 = (var48 | var59) ^ -2070599943;
      var50 = (var48 | var59) ^ -1298365691;

      while (true) {
         switch (var50) {
            case -646054250:
               return;
            case 159550298:
               double var2 = (Double)this.c.get();
               double var4 = Double.longBitsToDouble(
                     -(
                        -(
                           -2789438719097443261L << (var50 ^ var60) >>> (var50 ^ var60) ^ (long)var49 & 4294967295L
                              | (-2789438719097443261L >>> (var50 ^ var60) ^ (long)var49 & 4294967295L) << (var50 ^ var60)
                        )
                     )
                  )
                  * var2;
               double var6 = Double.longBitsToDouble(
                     (
                           (
                                 -1062389413262085226L << (var50 ^ var60) >>> (var50 ^ var60) ^ (long)var49 & 4294967295L
                                    | (-1062389413262085226L >>> (var50 ^ var60) ^ (long)var49 & 4294967295L) << (var50 ^ var60)
                              )
                              ^ (
                                 -6494326139044383527L << (var50 ^ var60) >>> (var50 ^ var60) ^ (long)var49 & 4294967295L
                                    | (-6494326139044383527L >>> (var50 ^ var60) ^ (long)var49 & 4294967295L) << (var50 ^ var60)
                              )
                        )
                        + (
                           8221379400547898610L << (var50 ^ var60) >>> (var50 ^ var60) ^ (long)var49 & 4294967295L
                              | (8221379400547898610L >>> (var50 ^ var60) ^ (long)var49 & 4294967295L) << (var50 ^ var60)
                        )
                  )
                  * var2;
               double var8 = Double.longBitsToDouble(
                     -(
                        (
                              -3407999010316846230L << (var50 ^ var60) >>> (var50 ^ var60) ^ (long)var49 & 4294967295L
                                 | (-3407999010316846230L >>> (var50 ^ var60) ^ (long)var49 & 4294967295L) << (var50 ^ var60)
                           )
                           - (
                              1203687008110541674L << (var50 ^ var60) >>> (var50 ^ var60) ^ (long)var49 & 4294967295L
                                 | (1203687008110541674L >>> (var50 ^ var60) ^ (long)var49 & 4294967295L) << (var50 ^ var60)
                           )
                     )
                  )
                  * var2;
               if ((Boolean)this.i.get()) {
                  var50 = (var48 | var59) ^ -1298640513;
               } else {
                  var50 = (var48 | var59) ^ -1738222197;
               }

               double var10000;
               label238:
               while (true) {
                  switch (var50) {
                     case -29520316:
                        var50 = (var48 | var59) ^ -749887575;
                        continue;
                     case 56038364:
                        var49 ^= var50 ^ -436796687;
                     case 1863286403:
                        var50 = (var48 | var59) ^ -1838416551;
                        continue;
                     case 249213013:
                        var10000 = Double.longBitsToDouble(
                              -(
                                    1830817626353047889L << (var50 ^ var56) >>> (var50 ^ var56) ^ (long)var49 & 4294967295L
                                       | (1830817626353047889L >>> (var50 ^ var56) ^ (long)var49 & 4294967295L) << (var50 ^ var56)
                                 )
                                 ^ (
                                    -6434622345432537431L << (var50 ^ var56) >>> (var50 ^ var56) ^ (long)var49 & 4294967295L
                                       | (-6434622345432537431L >>> (var50 ^ var56) ^ (long)var49 & 4294967295L) << (var50 ^ var56)
                                 )
                           )
                           * var2;
                        break label238;
                     case 482367821:
                        var49 ^= var50 ^ -484757153;
                        break;
                     case 1030698692:
                        var10000 = Double.longBitsToDouble(
                           (
                                 3587666783609896525L << (var50 ^ var65) >>> (var50 ^ var65) ^ (long)var49 & 4294967295L
                                    | (3587666783609896525L >>> (var50 ^ var65) ^ (long)var49 & 4294967295L) << (var50 ^ var65)
                              )
                              - (
                                 -4409949528283116101L << (var50 ^ var65) >>> (var50 ^ var65) ^ (long)var49 & 4294967295L
                                    | (-4409949528283116101L >>> (var50 ^ var65) ^ (long)var49 & 4294967295L) << (var50 ^ var65)
                              )
                              + (
                                 -4181170129112593669L << (var50 ^ var65) >>> (var50 ^ var65) ^ (long)var49 & 4294967295L
                                    | (-4181170129112593669L >>> (var50 ^ var65) ^ (long)var49 & 4294967295L) << (var50 ^ var65)
                              )
                        );
                        break label238;
                     case 1173617271:
                        var49 ^= var50 ^ -395291975;
                        var50 = (var48 | var59) ^ -520611528;
                        continue;
                     case 1341969061:
                        switch (var49) {
                           case -1720062909:
                              var50 = (var48 | var59) ^ -2000682909;
                              continue;
                           case -1556514367:
                              var50 = (var48 | var59) ^ -557827040;
                              continue;
                           case 1224365682:
                           default:
                              var50 = (var48 | var59) ^ -1051232591;
                              continue;
                        }
                     case 1431777183:
                        var49 ^= var50 ^ -120289455;
                        break;
                     default:
                        continue;
                  }

                  var50 = (var48 | var59) ^ 598385080;
               }

               var49 ^= -1411180912;
               double var10 = var10000;
               if ((Boolean)this.b.get()) {
                  var50 = (var48 | var59) ^ -1485802655;
               } else {
                  var50 = (var48 | var59) ^ -1641459011;
               }

               label231:
               while (true) {
                  switch (var50) {
                     case -1673744884:
                        var83 = j((var49 | var50 ^ var57) ^ var50 ^ -1779897417, (var48 | var50 ^ var57) ^ (var49 | var50 ^ var57) ^ var50 ^ 1852367451)
                              - j((var49 | var50 ^ var57) ^ var50 ^ -1779897418, (var48 | var50 ^ var57) ^ (var49 | var50 ^ var57) ^ var50 ^ 1650144775)
                           ^ j((var49 | var50 ^ var57) ^ var50 ^ -1779897419, (var48 | var50 ^ var57) ^ (var49 | var50 ^ var57) ^ var50 ^ 283046094);
                        break label231;
                     case 888999459:
                        var83 = -j((var49 | var50 ^ var53) ^ var50 ^ 1026116507, (var48 | var50 ^ var53) ^ (var49 | var50 ^ var53) ^ var50 ^ -1980784816)
                           ^ j((var49 | var50 ^ var53) ^ var50 ^ 1026116508, (var48 | var50 ^ var53) ^ (var49 | var50 ^ var53) ^ var50 ^ -1803548474);
                        break label231;
                     case 1136557377:
                        var49 ^= var50 ^ 1724241636;
                        var50 = (var48 | var59) ^ -378920481;
                        break;
                     case 2061982877:
                        var49 ^= var50 ^ 1604122424;
                        var50 = (var48 | var59) ^ 1101758960;
                  }
               }

               var49 ^= 719030873;
               int var12 = var83;
               if ((Boolean)this.b.get()) {
                  var50 = (var48 | var59) ^ -857262691;
               } else {
                  var50 = (var48 | var59) ^ 1425451903;
               }

               label225:
               while (true) {
                  switch (var50) {
                     case -1990097789:
                        var49 ^= var50 ^ -74258399;
                        var50 = (var48 | var59) ^ 1166789464;
                        break;
                     case -1742936924:
                        var84 = j((var49 | var50 ^ var54) ^ var50 ^ -2116001380, (var48 | var50 ^ var54) ^ (var49 | var50 ^ var54) ^ var50 ^ -738236294)
                           + j((var49 | var50 ^ var54) ^ var50 ^ -2116001379, (var48 | var50 ^ var54) ^ (var49 | var50 ^ var54) ^ var50 ^ -2030877260)
                           - j((var49 | var50 ^ var54) ^ var50 ^ -2116001378, (var48 | var50 ^ var54) ^ (var49 | var50 ^ var54) ^ var50 ^ -677936871);
                        break label225;
                     case -1594908815:
                        var84 = j((var49 | var50 ^ var64) ^ var50 ^ -1189930428, (var48 | var50 ^ var64) ^ (var49 | var50 ^ var64) ^ var50 ^ -1579566082)
                           - j((var49 | var50 ^ var64) ^ var50 ^ -1189930425, (var48 | var50 ^ var64) ^ (var49 | var50 ^ var64) ^ var50 ^ -1247162653)
                           - j((var49 | var50 ^ var64) ^ var50 ^ -1189930426, (var48 | var50 ^ var64) ^ (var49 | var50 ^ var64) ^ var50 ^ 958728749);
                        break label225;
                     case 292559457:
                        var49 ^= var50 ^ 1669560003;
                        var50 = (var48 | var59) ^ 2105061517;
                  }
               }

               var49 ^= 1462752599;
               int var13 = var84;
               double var14 = (double)var12 * var4
                  + (double)(
                        var12
                           - (
                              (
                                    j((var49 | var59) ^ 198530360, (var48 | var59) ^ (var49 | var59) ^ 1684570210)
                                       ^ j((var49 | var59) ^ 198530367, (var48 | var59) ^ (var49 | var59) ^ 565568275)
                                 )
                                 + j((var49 | var59) ^ 198530366, (var48 | var59) ^ (var49 | var59) ^ -1194665190)
                           )
                     )
                     * var6
                  + var8
                     * Double.longBitsToDouble(
                        (-6191179648186266506L << 32 >>> 32 ^ (long)var49 & 4294967295L | (-6191179648186266506L >>> 32 ^ (long)var49 & 4294967295L) << 32)
                           + (5625858658489855417L << 32 >>> 32 ^ (long)var49 & 4294967295L | (5625858658489855417L >>> 32 ^ (long)var49 & 4294967295L) << 32)
                           + (-8038337893966865435L << 32 >>> 32 ^ (long)var49 & 4294967295L | (-8038337893966865435L >>> 32 ^ (long)var49 & 4294967295L) << 32)
                     );
               double var16 = (double)var13 * var4
                  + (double)(
                        var13
                           - (
                              j((var49 | var59) ^ 198530365, (var48 | var59) ^ (var49 | var59) ^ 1454595911)
                                 - j((var49 | var59) ^ 198530364, (var48 | var59) ^ (var49 | var59) ^ 61495074)
                                 - j((var49 | var59) ^ 198530339, (var48 | var59) ^ (var49 | var59) ^ 1615654602)
                           )
                     )
                     * var6
                  + var8
                     * Double.longBitsToDouble(
                        -(-4552890352596632123L << 32 >>> 32 ^ (long)var49 & 4294967295L | (-4552890352596632123L >>> 32 ^ (long)var49 & 4294967295L) << 32)
                           - (-58795665830755781L << 32 >>> 32 ^ (long)var49 & 4294967295L | (-58795665830755781L >>> 32 ^ (long)var49 & 4294967295L) << 32)
                     )
                  + var10;
               this.setSize(var14, var16);
               double var18 = (double)this.x;
               double var20 = (double)this.y + var10;
               int var22 = j((var49 | var59) ^ 198530338, (var48 | var59) ^ (var49 | var59) ^ 1836108734)
                     - j((var49 | var59) ^ 198530337, (var48 | var59) ^ (var49 | var59) ^ -1193427046)
                  ^ j((var49 | var59) ^ 198530336, (var48 | var59) ^ (var49 | var59) ^ -1244647908);

               label219:
               while (true) {
                  var50 = (var48 | var59) ^ -531694719;

                  while (true) {
                     switch (var50) {
                        case -2141544312:
                           int var23 = -(
                                 j((var49 | var50 ^ var52) ^ var50 ^ -1141430868, (var48 | var50 ^ var52) ^ (var49 | var50 ^ var52) ^ var50 ^ -1942160531)
                                    + j((var49 | var50 ^ var52) ^ var50 ^ -1141430877, (var48 | var50 ^ var52) ^ (var49 | var50 ^ var52) ^ var50 ^ 1812852773)
                              )
                              - var22;
                           class_1799 var24 = this.h.field_1724.method_31548().method_5438(var23);
                           if ((Boolean)this.b.get()) {
                              var50 = (var48 | var59) ^ 994231682;
                           } else {
                              var50 = (var48 | var59) ^ 254146970;
                           }

                           label207:
                           while (true) {
                              switch (var50) {
                                 case -760031642:
                                    var49 ^= var50 ^ 1725482314;
                                    var50 = (var48 | var59) ^ -810654414;
                                    break;
                                 case -585249999:
                                    var85 = var22;
                                    break label207;
                                 case -422188418:
                                    var49 ^= var50 ^ 1388312914;
                                    var50 = (var48 | var59) ^ 9102541;
                                    break;
                                 case 305744590:
                                    var85 = j(
                                             (var49 | var50 ^ var51) ^ var50 ^ 436002796, (var48 | var50 ^ var51) ^ (var49 | var50 ^ var51) ^ var50 ^ 361121749
                                          )
                                          - j(
                                             (var49 | var50 ^ var51) ^ var50 ^ 436002799,
                                             (var48 | var50 ^ var51) ^ (var49 | var50 ^ var51) ^ var50 ^ -1047148340
                                          )
                                       ^ j((var49 | var50 ^ var51) ^ var50 ^ 436002798, (var48 | var50 ^ var51) ^ (var49 | var50 ^ var51) ^ var50 ^ -1875555598);
                                    break label207;
                              }
                           }

                           var49 ^= 1214343748;
                           int var25 = var85;
                           if ((Boolean)this.b.get()) {
                              var50 = (var48 | var59) ^ 1872959673;
                           } else {
                              var50 = (var48 | var59) ^ 828175649;
                           }

                           label201:
                           while (true) {
                              switch (var50) {
                                 case -1305200827:
                                    var49 ^= var50 ^ -1281980340;
                                    var50 = (var48 | var59) ^ -661517604;
                                    break;
                                 case -322184483:
                                    var49 ^= var50 ^ -311859756;
                                    var50 = (var48 | var59) ^ -2103840125;
                                    break;
                                 case 84223264:
                                    var86 = -j(
                                          (var49 | var50 ^ var58) ^ var50 ^ 243359758, (var48 | var50 ^ var58) ^ (var49 | var50 ^ var58) ^ var50 ^ -486116655
                                       )
                                       + j((var49 | var50 ^ var58) ^ var50 ^ 243359759, (var48 | var50 ^ var58) ^ (var49 | var50 ^ var58) ^ var50 ^ -1901126368);
                                    break label201;
                                 case 1594809727:
                                    var86 = var22;
                                    break label201;
                              }
                           }

                           var49 ^= 371661708;
                           int var26 = var86;
                           double var27 = var18 + var8 + (double)var25 * (var4 + var6);
                           double var29 = var20 + var8 + (double)var26 * (var4 + var6);
                           if ((Boolean)this.f.get()) {
                              var50 = (var48 | var59) ^ -1337095296;
                           } else {
                              var50 = (var48 | var59) ^ -1635360327;
                           }

                           while (true) {
                              label188:
                              switch (var50) {
                                 case -1663078424:
                                    var1.item(
                                       var24,
                                       (int)var27,
                                       (int)var29,
                                       (float)var2,
                                       (boolean)(-j(
                                             (var49 | var50 ^ var68) ^ var50 ^ -2022495537,
                                             (var48 | var50 ^ var68) ^ (var49 | var50 ^ var68) ^ var50 ^ 1560851899
                                          )
                                          ^ j(
                                             (var49 | var50 ^ var68) ^ var50 ^ -2022495538,
                                             (var48 | var50 ^ var68) ^ (var49 | var50 ^ var68) ^ var50 ^ 751495689
                                          ))
                                    );
                                    if (var24.method_7963()) {
                                       var50 = (var48 | var59) ^ -1935311639;
                                       continue;
                                    }
                                    break;
                                 case -401244717:
                                    if (!var24.method_7960()) {
                                       var50 = (var48 | var59) ^ -123728612;
                                       continue;
                                    }
                                    break;
                                 case -137498862:
                                    var22++;
                                    continue label219;
                                 case -131997562:
                                    int var31 = var24.method_7936();
                                    int var32 = var24.method_7919();
                                    int var33 = var31 - var32;
                                    float var34 = (float)var33 / (float)var31;
                                    int var35 = (int)(
                                       var34
                                          * Float.intBitsToFloat(
                                             j(
                                                      (var49 | var50 ^ var55) ^ var50 ^ -744168043,
                                                      (var48 | var50 ^ var55) ^ (var49 | var50 ^ var55) ^ var50 ^ 674689196
                                                   )
                                                   - j(
                                                      (var49 | var50 ^ var55) ^ var50 ^ -744168044,
                                                      (var48 | var50 ^ var55) ^ (var49 | var50 ^ var55) ^ var50 ^ 2082650800
                                                   )
                                                ^ j(
                                                   (var49 | var50 ^ var55) ^ var50 ^ -744168041,
                                                   (var48 | var50 ^ var55) ^ (var49 | var50 ^ var55) ^ var50 ^ 1103323249
                                                )
                                          )
                                    );
                                    if ((Boolean)this.e.get()) {
                                       var50 = (var48 | var59) ^ -2085317057;
                                    } else {
                                       var50 = (var48 | var59) ^ -910173302;
                                    }

                                    while (true) {
                                       switch (var50) {
                                          case -2129681811:
                                             String var69 = var35 + "%";
                                             double var37 = Double.longBitsToDouble(
                                                   (
                                                         -3408082739522490436L << (var50 ^ var62) >>> (var50 ^ var62) ^ (long)var49 & 4294967295L
                                                            | (-3408082739522490436L >>> (var50 ^ var62) ^ (long)var49 & 4294967295L) << (var50 ^ var62)
                                                      )
                                                      ^ (
                                                         4320338985852368113L << (var50 ^ var62) >>> (var50 ^ var62) ^ (long)var49 & 4294967295L
                                                            | (4320338985852368113L >>> (var50 ^ var62) ^ (long)var49 & 4294967295L) << (var50 ^ var62)
                                                      )
                                                      ^ (
                                                         4051684939260084501L << (var50 ^ var62) >>> (var50 ^ var62) ^ (long)var49 & 4294967295L
                                                            | (4051684939260084501L >>> (var50 ^ var62) ^ (long)var49 & 4294967295L) << (var50 ^ var62)
                                                      )
                                                )
                                                * var2;
                                             double var39 = var1.textWidth(
                                                   var69,
                                                   (boolean)(-j(
                                                         (var49 | var50 ^ var66) ^ var50 ^ -1700534407,
                                                         (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ 370009062
                                                      )
                                                      + j(
                                                         (var49 | var50 ^ var66) ^ var50 ^ -1700534406,
                                                         (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ -2001974486
                                                      ))
                                                )
                                                * var37;
                                             double var41 = var1.textHeight(
                                                   (boolean)(-j(
                                                         (var49 | var50 ^ var66) ^ var50 ^ -1700534405,
                                                         (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ 483250932
                                                      )
                                                      + j(
                                                         (var49 | var50 ^ var66) ^ var50 ^ -1700534428,
                                                         (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ 1726527422
                                                      ))
                                                )
                                                * var37;
                                             double var43 = var27
                                                + (var4 - var39)
                                                   / Double.longBitsToDouble(
                                                      -(
                                                         -(
                                                            -6008650455631201218L << (var50 ^ var62) >>> (var50 ^ var62) ^ (long)var49 & 4294967295L
                                                               | (-6008650455631201218L >>> (var50 ^ var62) ^ (long)var49 & 4294967295L) << (var50 ^ var62)
                                                         )
                                                      )
                                                   );
                                             double var45 = var29
                                                - var41
                                                - Double.longBitsToDouble(
                                                   -(
                                                         4678255859814189958L << (var50 ^ var62) >>> (var50 ^ var62) ^ (long)var49 & 4294967295L
                                                            | (4678255859814189958L >>> (var50 ^ var62) ^ (long)var49 & 4294967295L) << (var50 ^ var62)
                                                      )
                                                      ^ (
                                                         -66569841386802058L << (var50 ^ var62) >>> (var50 ^ var62) ^ (long)var49 & 4294967295L
                                                            | (-66569841386802058L >>> (var50 ^ var62) ^ (long)var49 & 4294967295L) << (var50 ^ var62)
                                                      )
                                                );
                                             var1.text(
                                                var69,
                                                var43,
                                                var45,
                                                new Color(
                                                   (
                                                         j(
                                                               (var49 | var50 ^ var66) ^ var50 ^ -1700534427,
                                                               (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ -1921853979
                                                            )
                                                            ^ j(
                                                               (var49 | var50 ^ var66) ^ var50 ^ -1700534426,
                                                               (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ -757453511
                                                            )
                                                      )
                                                      - j(
                                                         (var49 | var50 ^ var66) ^ var50 ^ -1700534425,
                                                         (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ -1883205970
                                                      ),
                                                   -j(
                                                         (var49 | var50 ^ var66) ^ var50 ^ -1700534432,
                                                         (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ -30769063
                                                      )
                                                      + j(
                                                         (var49 | var50 ^ var66) ^ var50 ^ -1700534431,
                                                         (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ -1504077146
                                                      ),
                                                   -j(
                                                         (var49 | var50 ^ var66) ^ var50 ^ -1700534430,
                                                         (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ 188088206
                                                      )
                                                      - j(
                                                         (var49 | var50 ^ var66) ^ var50 ^ -1700534429,
                                                         (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ 1005515745
                                                      ),
                                                   j(
                                                         (var49 | var50 ^ var66) ^ var50 ^ -1700534420,
                                                         (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ -1551191196
                                                      )
                                                      + j(
                                                         (var49 | var50 ^ var66) ^ var50 ^ -1700534419,
                                                         (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ 1783869573
                                                      )
                                                      - j(
                                                         (var49 | var50 ^ var66) ^ var50 ^ -1700534418,
                                                         (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ 2090464182
                                                      )
                                                ),
                                                (boolean)(j(
                                                      (var49 | var50 ^ var66) ^ var50 ^ -1700534417,
                                                      (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ -94262177
                                                   )
                                                   - j(
                                                      (var49 | var50 ^ var66) ^ var50 ^ -1700534424,
                                                      (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ 837617067
                                                   )
                                                   - j(
                                                      (var49 | var50 ^ var66) ^ var50 ^ -1700534423,
                                                      (var48 | var50 ^ var66) ^ (var49 | var50 ^ var66) ^ var50 ^ 991781875
                                                   )),
                                                var37
                                             );
                                             break label188;
                                          case -877967254:
                                             if (!(Boolean)this.i.get()) {
                                                break label188;
                                             }

                                             var50 = (var48 | var59) ^ -1607993470;
                                             break;
                                          case 338228342:
                                             var49 ^= var50 ^ 1761981464;
                                             var50 = (var48 | var59) ^ 373057430;
                                             break;
                                          case 1104548940:
                                             double var36 = Double.longBitsToDouble(
                                                   -(
                                                      -(
                                                         -3336678794677076912L << (var50 ^ var67) >>> (var50 ^ var67) ^ (long)var49 & 4294967295L
                                                            | (-3336678794677076912L >>> (var50 ^ var67) ^ (long)var49 & 4294967295L) << (var50 ^ var67)
                                                      )
                                                   )
                                                )
                                                * var2;
                                             double var38 = var29 + var4 - var36;
                                             var1.quad(
                                                var27,
                                                var38,
                                                var4,
                                                var36,
                                                new Color(
                                                   -j(
                                                         (var49 | var50 ^ var63) ^ var50 ^ 1783828828,
                                                         (var48 | var50 ^ var63) ^ (var49 | var50 ^ var63) ^ var50 ^ 1043553867
                                                      )
                                                      ^ j(
                                                         (var49 | var50 ^ var63) ^ var50 ^ 1783828827,
                                                         (var48 | var50 ^ var63) ^ (var49 | var50 ^ var63) ^ var50 ^ -1990654217
                                                      ),
                                                   j(
                                                            (var49 | var50 ^ var63) ^ var50 ^ 1783828826,
                                                            (var48 | var50 ^ var63) ^ (var49 | var50 ^ var63) ^ var50 ^ -161346555
                                                         )
                                                         - j(
                                                            (var49 | var50 ^ var63) ^ var50 ^ 1783828825,
                                                            (var48 | var50 ^ var63) ^ (var49 | var50 ^ var63) ^ var50 ^ 13571803
                                                         )
                                                      ^ j(
                                                         (var49 | var50 ^ var63) ^ var50 ^ 1783828824,
                                                         (var48 | var50 ^ var63) ^ (var49 | var50 ^ var63) ^ var50 ^ 534226010
                                                      ),
                                                   (
                                                         j(
                                                               (var49 | var50 ^ var63) ^ var50 ^ 1783828823,
                                                               (var48 | var50 ^ var63) ^ (var49 | var50 ^ var63) ^ var50 ^ -1806461861
                                                            )
                                                            ^ j(
                                                               (var49 | var50 ^ var63) ^ var50 ^ 1783828822,
                                                               (var48 | var50 ^ var63) ^ (var49 | var50 ^ var63) ^ var50 ^ -666109733
                                                            )
                                                      )
                                                      + j(
                                                         (var49 | var50 ^ var63) ^ var50 ^ 1783828821,
                                                         (var48 | var50 ^ var63) ^ (var49 | var50 ^ var63) ^ var50 ^ 1162859480
                                                      ),
                                                   -j(
                                                         (var49 | var50 ^ var63) ^ var50 ^ 1783828820,
                                                         (var48 | var50 ^ var63) ^ (var49 | var50 ^ var63) ^ var50 ^ 2101705329
                                                      )
                                                      - j(
                                                         (var49 | var50 ^ var63) ^ var50 ^ 1783828819,
                                                         (var48 | var50 ^ var63) ^ (var49 | var50 ^ var63) ^ var50 ^ -276056533
                                                      )
                                                )
                                             );
                                             double var40 = var4 * (double)var34;
                                             if (var40
                                                > Double.longBitsToDouble(
                                                   -(
                                                      (
                                                            -1537275636376977662L << (var50 ^ var67) >>> (var50 ^ var67) ^ (long)var49 & 4294967295L
                                                               | (-1537275636376977662L >>> (var50 ^ var67) ^ (long)var49 & 4294967295L) << (var50 ^ var67)
                                                         )
                                                         + (
                                                            1537275636376977662L << (var50 ^ var67) >>> (var50 ^ var67) ^ (long)var49 & 4294967295L
                                                               | (1537275636376977662L >>> (var50 ^ var67) ^ (long)var49 & 4294967295L) << (var50 ^ var67)
                                                         )
                                                   )
                                                )) {
                                                Color var42 = this.a(var34);
                                                var1.quad(var27, var38, var40, var36, var42);
                                             }

                                             var50 = (var48 | var59) ^ -910173302;
                                             break;
                                          case 1579399619:
                                             var50 = (var48 | var59) ^ -1673446480;
                                             break;
                                          case 2108741758:
                                             var50 = (var48 | var59) ^ 1553501585;
                                       }
                                    }
                                 case 92888451:
                                    var49 ^= var50 ^ 1550871465;
                                    var50 = (var48 | var59) ^ 710590702;
                                    continue;
                                 case 624370400:
                                    var50 = (var48 | var59) ^ 1095254036;
                                    continue;
                                 case 1125207621:
                                    var49 ^= var50 ^ 202923666;
                                    var50 = (var48 | var59) ^ 897733167;
                                    continue;
                                 case 1362252565:
                                    var49 ^= var50 ^ 740234107;
                                    var50 = (var48 | var59) ^ 632737658;
                                    continue;
                                 case 1736464385:
                                    var1.quad(var27, var29, var4, var4, (Color)this.a.get());
                                    var50 = (var48 | var59) ^ -1635360327;
                                    continue;
                                 case 1843045500:
                                    var50 = (var48 | var59) ^ -1172867075;
                                 default:
                                    continue;
                              }

                              var50 = (var48 | var59) ^ -669093249;
                           }
                        case -1742853227:
                           var49 ^= var50 ^ -220194000;
                           var50 = (var48 | var59) ^ 1573752692;
                           continue;
                        case -689818695:
                           switch (var49) {
                              case -2094938451:
                                 var50 = (var48 | var59) ^ -212425960;
                                 continue;
                              case 585433505:
                              default:
                                 var50 = (var48 | var59) ^ -1918900027;
                                 continue;
                              case 1791697188:
                                 var50 = (var48 | var59) ^ -995243352;
                                 continue;
                           }
                        case -428107849:
                           if (var22
                              < j((var49 | var50 ^ var61) ^ var50 ^ -5373423, (var48 | var50 ^ var61) ^ (var49 | var50 ^ var61) ^ var50 ^ 474167763)
                                 + j((var49 | var50 ^ var61) ^ var50 ^ -5373424, (var48 | var50 ^ var61) ^ (var49 | var50 ^ var61) ^ var50 ^ 123668420)
                                 - j((var49 | var50 ^ var61) ^ var50 ^ -5373421, (var48 | var50 ^ var61) ^ (var49 | var50 ^ var61) ^ var50 ^ -275230441)) {
                              var50 = (var48 | var59) ^ 1166607465;
                           } else {
                              var50 = (var48 | var59) ^ 425968956;
                           }
                           continue;
                        case 90096096:
                           var50 = (var48 | var59) ^ -1800938587;
                           continue;
                        case 423290196:
                           var49 ^= var50 ^ -540443364;
                        case -990582080:
                           var50 = (var48 | var59) ^ 192224325;
                           continue;
                        case 784436452:
                           var49 ^= var50 ^ -355310118;
                           break;
                        case 1037685885:
                           var49 ^= var50 ^ -1436999736;
                           var50 = (var48 | var59) ^ 1005369419;
                           continue;
                        case 1227945049:
                           return;
                        case 1342752569:
                           var49 ^= var50 ^ -1959681306;
                           break;
                        default:
                           continue;
                     }

                     var50 = (var48 | var59) ^ -657854948;
                  }
               }
            case 176893330:
               var49 ^= var50 ^ -890189612;
               var50 = (var48 | var59) ^ -736779098;
               break;
            case 219188282:
               var49 ^= var50 ^ 987150768;
               var50 = (var48 | var59) ^ 82497898;
               break;
            case 1863036153:
               if (this.h.field_1724 == null) {
                  var50 = (var48 | var59) ^ -796417082;
               } else {
                  var50 = (var48 | var59) ^ -686030226;
               }
         }
      }
   }
}
