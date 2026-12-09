package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import com.hwell.hwelladdon.HwellAddon;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_266;
import net.minecraft.class_268;
import net.minecraft.class_269;
import net.minecraft.class_5250;
import net.minecraft.class_5251;

public class FakeScoreboardModule extends Module {
   private final Setting<String> a;
   private static final Object[] B;
   private final Setting<Boolean> b;
   public static final int y = StringDecrypt.c(MethodHandles.lookup().lookupClass(), com.hwell.hwelladdon.modules.FakeScoreboardModule.C ^ -555548009);
   private final SettingGroup c;
   private final Setting<String> d;
   private final Setting<String> e;
   private final Setting<String> f;
   private static final String g;
   private final Setting<Boolean> h;
   private final Setting<String> i;
   private final Setting<Boolean> j;
   private class_266 k;
   private final List<String> l;
   private final Setting<String> m;
   private long n;
   private final Setting<Boolean> o;
   private final Setting<String> p;
   private final Setting<String> q;
   private final Setting<Boolean> r;
   private static final int[] z;
   private final Setting<Boolean> s;
   private static final String t;
   private final Setting<Boolean> u;
   private final SettingGroup v;
   private static final String[] A;
   private class_266 w;
   private final Setting<String> x;
   private static final int C = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), -631643963);

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private List<class_5250> a() {
      int var19 = -796241294;
      int var18 = 503996521;
      int var17 = 621251546;
      int var16 = -23027104;
      int var15 = 1336311564;
      int var14 = 1768827466;
      int var13 = -1401897476;
      int var12 = -2033097263;
      int var9 = y & 1336311564 ^ C ^ -2126727382;
      int var11 = 0;
      int var10 = (var9 | var15) ^ -726948124;
      ArrayList var1 = new ArrayList();
      if ((Boolean)this.u.get()) {
         var11 = (var9 | var15) ^ 1039976362;
      } else {
         var11 = (var9 | var15) ^ 247548084;
      }

      while (true) {
         label151:
         while (true) {
            label141:
            while (true) {
               label139:
               while (true) {
                  label137:
                  while (true) {
                     label135:
                     while (true) {
                        label131:
                        while (true) {
                           label129:
                           while (true) {
                              switch (var11) {
                                 case -2059443616:
                                    var11 = (var9 | var15) ^ 1620267667;
                                    continue;
                                 case -2019654812:
                                    var11 = (var9 | var15) ^ 120672551;
                                    continue;
                                 case -1916722048:
                                    var10 ^= var11 ^ 758280592;
                                    break label129;
                                 case -1679822620:
                                    if ((Boolean)this.s.get()) {
                                       var11 = (var9 | var15) ^ -831628402;
                                       continue;
                                    }
                                    break label135;
                                 case -1624494722:
                                    class_5250 var26 = this.n(
                                       "⚑ ",
                                       -(
                                          s(
                                                (var10 | var11 ^ var19) ^ var11 ^ 1795875455,
                                                (var9 | var11 ^ var19) ^ (var10 | var11 ^ var19) ^ var11 ^ -1186313588
                                             )
                                             - s(
                                                (var10 | var11 ^ var19) ^ var11 ^ 1795875454,
                                                (var9 | var11 ^ var19) ^ (var10 | var11 ^ var19) ^ var11 ^ 1433986678
                                             )
                                       )
                                    );
                                    String var8 = (String)this.f.get();
                                    var1.add(var26.method_10852(this.c("TEAM " + var8)));
                                    break label151;
                                 case -1569337455:
                                    var10 ^= var11 ^ 1310045900;
                                    var11 = (var9 | var15) ^ -2117092172;
                                    continue;
                                 case -1388721760:
                                    var11 = (var9 | var15) ^ -2040642839;
                                    continue;
                                 case -1385569771:
                                    var11 = (var9 | var15) ^ -646501717;
                                    continue;
                                 case -1324950164:
                                    class_5250 var25 = this.n(
                                       "🔑 ",
                                       -s((var10 | var11 ^ var16) ^ var11 ^ -987196680, (var9 | var11 ^ var16) ^ (var10 | var11 ^ var16) ^ var11 ^ -1655431187)
                                          + s(
                                             (var10 | var11 ^ var16) ^ var11 ^ -987196677,
                                             (var9 | var11 ^ var16) ^ (var10 | var11 ^ var16) ^ var11 ^ -745500025
                                          )
                                    );
                                    String var6 = (String)this.q.get();
                                    var1.add(var25.method_10852(this.c("KEY " + var6)));
                                    break;
                                 case -1156394995:
                                    var10 ^= var11 ^ 1698320297;
                                 case 1504848944:
                                    var11 = (var9 | var15) ^ -87628945;
                                    continue;
                                 case -1041743907:
                                    var10 ^= var11 ^ -819342567;
                                    var11 = (var9 | var15) ^ -2138002430;
                                    continue;
                                 case -1035749305:
                                    var11 = (var9 | var15) ^ 919102768;
                                    continue;
                                 case -931136446:
                                    if ((Boolean)this.h.get()) {
                                       var11 = (var9 | var15) ^ 5768469;
                                       continue;
                                    }
                                    break label137;
                                 case -914941219:
                                    class_5250 var24 = this.n(
                                       "$ ",
                                       s((var10 | var11 ^ var12) ^ var11 ^ -1118284381, (var9 | var11 ^ var12) ^ (var10 | var11 ^ var12) ^ var11 ^ -313451332)
                                             + s(
                                                (var10 | var11 ^ var12) ^ var11 ^ -1118284382,
                                                (var9 | var11 ^ var12) ^ (var10 | var11 ^ var12) ^ var11 ^ -1000273669
                                             )
                                          ^ s(
                                             (var10 | var11 ^ var12) ^ var11 ^ -1118284383,
                                             (var9 | var11 ^ var12) ^ (var10 | var11 ^ var12) ^ var11 ^ 1011800902
                                          )
                                    );
                                    String var2 = (String)this.m.get();
                                    var1.add(var24.method_10852(this.c("MONEY " + var2)));
                                    var11 = (var9 | var15) ^ 247548084;
                                    continue;
                                 case -840029898:
                                    var11 = (var9 | var15) ^ 1320788609;
                                    continue;
                                 case -639369532:
                                    if ((Boolean)this.o.get()) {
                                       var11 = (var9 | var15) ^ 1389796856;
                                       continue;
                                    }
                                    break label141;
                                 case -472464656:
                                    class_5250 var23 = this.n(
                                       "★ ",
                                       (
                                             s(
                                                   (var10 | var11 ^ var13) ^ var11 ^ -1750594065,
                                                   (var9 | var11 ^ var13) ^ (var10 | var11 ^ var13) ^ var11 ^ -616377706
                                                )
                                                ^ s(
                                                   (var10 | var11 ^ var13) ^ var11 ^ -1750594072,
                                                   (var9 | var11 ^ var13) ^ (var10 | var11 ^ var13) ^ var11 ^ -895538787
                                                )
                                          )
                                          + s(
                                             (var10 | var11 ^ var13) ^ var11 ^ -1750594071,
                                             (var9 | var11 ^ var13) ^ (var10 | var11 ^ var13) ^ var11 ^ -1628303989
                                          )
                                    );
                                    String var3 = (String)this.a.get();
                                    var1.add(var23.method_10852(this.c("SHARD " + var3)));
                                    break label137;
                                 case -243386535:
                                    var10 ^= var11 ^ -5245897;
                                    var11 = (var9 | var15) ^ 935363503;
                                    continue;
                                 case -124899638:
                                    var1.add(class_2561.method_43470(" "));
                                    break label131;
                                 case -1606920:
                                    var11 = (var9 | var15) ^ 476691741;
                                    continue;
                                 case 4260560:
                                    var10 ^= var11 ^ 1218025230;
                                    var11 = (var9 | var15) ^ -218377273;
                                    continue;
                                 case 91856002:
                                    switch (var10) {
                                       case -1402248161:
                                          var11 = (var9 | var15) ^ -327640693;
                                          continue;
                                       case -911908038:
                                       default:
                                          var11 = (var9 | var15) ^ 1920883565;
                                          continue;
                                       case -597913818:
                                          var11 = (var9 | var15) ^ 1152233440;
                                          continue;
                                    }
                                 case 138296972:
                                    if (var1.isEmpty()) {
                                       var11 = (var9 | var15) ^ 2015493257;
                                       continue;
                                    }
                                    break label131;
                                 case 222604330:
                                    if ((Boolean)this.j.get()) {
                                       var11 = (var9 | var15) ^ 2055216525;
                                       continue;
                                    }
                                    break label151;
                                 case 331867750:
                                    var10 ^= var11 ^ -2064042995;
                                    break label129;
                                 case 650663238:
                                    class_5250 var22 = this.n(
                                       "⏱ ",
                                       s((var10 | var11 ^ var14) ^ var11 ^ -759817584, (var9 | var11 ^ var14) ^ (var10 | var11 ^ var14) ^ var11 ^ -485245904)
                                             + s(
                                                (var10 | var11 ^ var14) ^ var11 ^ -759817577,
                                                (var9 | var11 ^ var14) ^ (var10 | var11 ^ var14) ^ var11 ^ 319268559
                                             )
                                          ^ s(
                                             (var10 | var11 ^ var14) ^ var11 ^ -759817578,
                                             (var9 | var11 ^ var14) ^ (var10 | var11 ^ var14) ^ var11 ^ 1997308585
                                          )
                                    );
                                    String var7 = (String)this.p.get();
                                    var1.add(var22.method_10852(this.c("PLAYED " + var7)));
                                    break label141;
                                 case 835789923:
                                    var11 = (var9 | var15) ^ -1374461816;
                                    continue;
                                 case 893158718:
                                    var10 ^= var11 ^ -1259675522;
                                    var11 = (var9 | var15) ^ 643596585;
                                    continue;
                                 case 1370234725:
                                    class_5250 var21 = this.n(
                                       "☠ ",
                                       -s((var10 | var11 ^ var18) ^ var11 ^ 633589823, (var9 | var11 ^ var18) ^ (var10 | var11 ^ var18) ^ var11 ^ -1011549991)
                                          - s(
                                             (var10 | var11 ^ var18) ^ var11 ^ 633589808, (var9 | var11 ^ var18) ^ (var10 | var11 ^ var18) ^ var11 ^ 1912269593
                                          )
                                    );
                                    String var5 = (String)this.d.get();
                                    var1.add(var21.method_10852(this.c("DEATHS " + var5)));
                                    break label135;
                                 case 1388550329:
                                    var10 ^= var11 ^ 534744929;
                                    var11 = (var9 | var15) ^ -1793160389;
                                    continue;
                                 case 1788998870:
                                    var1.add(
                                       this.n(
                                          (String)this.e.get(),
                                          s(
                                                (var10 | var11 ^ var17) ^ var11 ^ -1362707575,
                                                (var9 | var11 ^ var17) ^ (var10 | var11 ^ var17) ^ var11 ^ 1793394648
                                             )
                                             - s(
                                                (var10 | var11 ^ var17) ^ var11 ^ -1362707576,
                                                (var9 | var11 ^ var17) ^ (var10 | var11 ^ var17) ^ var11 ^ -621573316
                                             )
                                             - s(
                                                (var10 | var11 ^ var17) ^ var11 ^ -1362707573,
                                                (var9 | var11 ^ var17) ^ (var10 | var11 ^ var17) ^ var11 ^ 1015753742
                                             )
                                       )
                                    );
                                    return var1;
                                 case 1819007690:
                                    var10 ^= var11 ^ 1377202522;
                                    var11 = (var9 | var15) ^ -142524063;
                                    continue;
                                 case 1926389494:
                                    var11 = (var9 | var15) ^ 1684049673;
                                    continue;
                                 case 2044804356:
                                    class_5250 var10001 = this.n(
                                       "⚔ ",
                                       -(
                                          -s(
                                             (var10 | var11 ^ 910639624) ^ var11 ^ -1377832369,
                                             (var9 | var11 ^ 910639624) ^ (var10 | var11 ^ 910639624) ^ var11 ^ -1250737590
                                          )
                                       )
                                    );
                                    String var4 = (String)this.x.get();
                                    var1.add(var10001.method_10852(this.c("KILLS " + var4)));
                                    break label139;
                                 case 2121319257:
                                    if ((Boolean)this.b.get()) {
                                       var11 = (var9 | var15) ^ 1384560205;
                                       continue;
                                    }
                                    break label139;
                                 case 2133840879:
                                    if ((Boolean)this.r.get()) {
                                       var11 = (var9 | var15) ^ 844191451;
                                       continue;
                                    }
                                    break;
                                 default:
                                    continue;
                              }

                              var11 = (var9 | var15) ^ -897320237;
                           }

                           var11 = (var9 | var15) ^ -1922227941;
                        }

                        var11 = (var9 | var15) ^ -1384323244;
                     }

                     var11 = (var9 | var15) ^ 1045905456;
                  }

                  var11 = (var9 | var15) ^ 1573564540;
               }

               var11 = (var9 | var15) ^ -1509076003;
            }

            var11 = (var9 | var15) ^ -99011;
         }

         var11 = (var9 | var15) ^ -1814780633;
      }
   }

   private void b() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: ldc_w -1462878633
      // 003: istore 17
      // 005: ldc_w 1088748403
      // 008: istore 16
      // 00a: getstatic com/hwell/hwelladdon/obf/y I
      // 00d: ldc_w -1462878633
      // 010: iand
      // 011: getstatic com/hwell/hwelladdon/obf/v.C I
      // 014: ldc_w -1816039594
      // 017: ixor
      // 018: ixor
      // 019: istore 13
      // 01b: bipush 0
      // 01c: istore 15
      // 01e: iload 13
      // 020: iload 17
      // 022: ior
      // 023: ldc_w -751544775
      // 026: ixor
      // 027: istore 14
      // 029: iload 13
      // 02b: iload 17
      // 02d: ior
      // 02e: ldc_w 1434249942
      // 031: ixor
      // 032: istore 15
      // 034: goto 4d4
      // 037: aload 0
      // 038: getfield com/hwell/hwelladdon/obf/v.mc Lnet/minecraft/class_310;
      // 03b: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 03e: ifnull 067
      // 041: iload 13
      // 043: iload 17
      // 045: ior
      // 046: ldc_w 1777326330
      // 049: ixor
      // 04a: istore 15
      // 04c: goto 4d4
      // 04f: iload 13
      // 051: iload 17
      // 053: ior
      // 054: ldc_w -1075059151
      // 057: ixor
      // 058: istore 15
      // 05a: goto 4d4
      // 05d: aload 0
      // 05e: getfield com/hwell/hwelladdon/obf/v.mc Lnet/minecraft/class_310;
      // 061: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 064: ifnonnull 08f
      // 067: iload 13
      // 069: iload 17
      // 06b: ior
      // 06c: ldc_w -647526102
      // 06f: ixor
      // 070: istore 15
      // 072: goto 4d4
      // 075: iload 14
      // 077: iload 15
      // 079: ldc_w 1897510240
      // 07c: ixor
      // 07d: ixor
      // 07e: istore 14
      // 080: iload 13
      // 082: iload 17
      // 084: ior
      // 085: ldc_w 1321316946
      // 088: ixor
      // 089: istore 15
      // 08b: goto 4d4
      // 08e: return
      // 08f: iload 13
      // 091: iload 17
      // 093: ior
      // 094: ldc_w -1551489822
      // 097: ixor
      // 098: istore 15
      // 09a: goto 4d4
      // 09d: iload 14
      // 09f: iload 15
      // 0a1: ldc_w -1358374505
      // 0a4: ixor
      // 0a5: ixor
      // 0a6: istore 14
      // 0a8: iload 13
      // 0aa: iload 17
      // 0ac: ior
      // 0ad: ldc_w 615064767
      // 0b0: ixor
      // 0b1: istore 15
      // 0b3: goto 4d4
      // 0b6: aload 0
      // 0b7: getfield com/hwell/hwelladdon/obf/v.mc Lnet/minecraft/class_310;
      // 0ba: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0bd: invokevirtual net/minecraft/class_638.method_8428 ()Lnet/minecraft/class_269;
      // 0c0: astore 1
      // 0c1: aload 1
      // 0c2: getstatic net/minecraft/class_8646.field_45157 Lnet/minecraft/class_8646;
      // 0c5: invokevirtual net/minecraft/class_269.method_1189 (Lnet/minecraft/class_8646;)Lnet/minecraft/class_266;
      // 0c8: astore 2
      // 0c9: aload 2
      // 0ca: ifnull 117
      // 0cd: iload 13
      // 0cf: iload 17
      // 0d1: ior
      // 0d2: ldc_w 393081266
      // 0d5: ixor
      // 0d6: istore 15
      // 0d8: goto 56c
      // 0db: iload 13
      // 0dd: iload 17
      // 0df: ior
      // 0e0: ldc_w -1872946035
      // 0e3: ixor
      // 0e4: istore 15
      // 0e6: goto 56c
      // 0e9: ldc_w s$29 Ljava/lang/String; bsm=com/hwell/hwelladdon/obf/o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;II[Ljava/lang/String;)Ljava/lang/String; args=[ -1216822206, -721955962, "ឬ辏卪豾惵哑䡩䖢䩩ᄽ\ude1f\uf88b" ]
      // 0ec: aload 2
      // 0ed: invokevirtual net/minecraft/class_266.method_1113 ()Ljava/lang/String;
      // 0f0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0f3: ifne 117
      // 0f6: iload 13
      // 0f8: iload 17
      // 0fa: ior
      // 0fb: ldc_w -890998757
      // 0fe: ixor
      // 0ff: istore 15
      // 101: goto 56c
      // 104: iload 13
      // 106: iload 17
      // 108: ior
      // 109: ldc_w -1243728941
      // 10c: ixor
      // 10d: istore 15
      // 10f: goto 56c
      // 112: aload 0
      // 113: aload 2
      // 114: putfield com/hwell/hwelladdon/obf/w Lnet/minecraft/class_266;
      // 117: iload 13
      // 119: iload 17
      // 11b: ior
      // 11c: ldc_w 158431738
      // 11f: ixor
      // 120: istore 15
      // 122: goto 56c
      // 125: iload 14
      // 127: iload 15
      // 129: ldc_w -1606193075
      // 12c: ixor
      // 12d: ixor
      // 12e: istore 14
      // 130: iload 13
      // 132: iload 17
      // 134: ior
      // 135: ldc_w 2140202945
      // 138: ixor
      // 139: istore 15
      // 13b: goto 56c
      // 13e: aload 0
      // 13f: aload 1
      // 140: invokevirtual com/hwell/hwelladdon/obf/r (Lnet/minecraft/class_269;)V
      // 143: aload 1
      // 144: ldc_w s$30 Ljava/lang/String; bsm=com/hwell/hwelladdon/obf/i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;II[Ljava/lang/String;)Ljava/lang/String; args=[ -319176460, -806572895, "螭戯䙼내뭛㡷勾ꆐ擵҃入芎" ]
      // 147: invokevirtual net/minecraft/class_269.method_1170 (Ljava/lang/String;)Lnet/minecraft/class_266;
      // 14a: astore 3
      // 14b: aload 3
      // 14c: ifnull 193
      // 14f: iload 13
      // 151: iload 17
      // 153: ior
      // 154: ldc_w -1879092299
      // 157: ixor
      // 158: istore 15
      // 15a: goto 518
      // 15d: iload 14
      // 15f: iload 15
      // 161: ldc_w -325383427
      // 164: ixor
      // 165: ixor
      // 166: istore 14
      // 168: iload 13
      // 16a: iload 17
      // 16c: ior
      // 16d: ldc_w 286524602
      // 170: ixor
      // 171: istore 15
      // 173: goto 518
      // 176: aload 1
      // 177: aload 3
      // 178: invokevirtual net/minecraft/class_269.method_1194 (Lnet/minecraft/class_266;)V
      // 17b: iload 14
      // 17d: ldc_w -1970624609
      // 180: ixor
      // 181: istore 14
      // 183: goto 193
      // 186: iload 13
      // 188: iload 17
      // 18a: ior
      // 18b: ldc_w 1988666107
      // 18e: ixor
      // 18f: istore 14
      // 191: astore 4
      // 193: iload 13
      // 195: iload 17
      // 197: ior
      // 198: ldc_w 1203239206
      // 19b: ixor
      // 19c: istore 15
      // 19e: goto 518
      // 1a1: iload 13
      // 1a3: iload 17
      // 1a5: ior
      // 1a6: ldc_w 80691936
      // 1a9: ixor
      // 1aa: istore 15
      // 1ac: goto 518
      // 1af: iload 14
      // 1b1: lookupswitch 63 3 -1620681684 63 -1412697704 35 1648825182 91
      // 1d4: iload 13
      // 1d6: iload 17
      // 1d8: ior
      // 1d9: ldc_w -1355160130
      // 1dc: ixor
      // 1dd: istore 15
      // 1df: goto 518
      // 1e2: iload 14
      // 1e4: iload 15
      // 1e6: ldc_w -583437119
      // 1e9: ixor
      // 1ea: ixor
      // 1eb: istore 14
      // 1ed: goto 1a1
      // 1f0: iload 13
      // 1f2: iload 17
      // 1f4: ior
      // 1f5: ldc_w -29515290
      // 1f8: ixor
      // 1f9: istore 15
      // 1fb: goto 518
      // 1fe: iload 14
      // 200: iload 15
      // 202: ldc_w -1948438351
      // 205: ixor
      // 206: ixor
      // 207: istore 14
      // 209: goto 228
      // 20c: iload 13
      // 20e: iload 17
      // 210: ior
      // 211: ldc_w 109615534
      // 214: ixor
      // 215: istore 15
      // 217: goto 518
      // 21a: iload 14
      // 21c: iload 15
      // 21e: ldc_w 366603145
      // 221: ixor
      // 222: ixor
      // 223: istore 14
      // 225: goto 228
      // 228: iload 13
      // 22a: iload 17
      // 22c: ior
      // 22d: ldc_w -2041619365
      // 230: ixor
      // 231: istore 15
      // 233: goto 518
      // 236: iload 13
      // 238: iload 17
      // 23a: ior
      // 23b: ldc_w 29637619
      // 23e: ixor
      // 23f: istore 15
      // 241: goto 518
      // 244: aload 0
      // 245: aload 1
      // 246: ldc_w s$31 Ljava/lang/String; bsm=com/hwell/hwelladdon/obf/i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;II[Ljava/lang/String;)Ljava/lang/String; args=[ -2118522543, -704150682, "ﭒꃌ唂ㄶ\uda58奚껢\uebb4ጡ쮣힣뒦" ]
      // 249: getstatic net/minecraft/class_274.field_1468 Lnet/minecraft/class_274;
      // 24c: aload 0
      // 24d: getfield com/hwell/hwelladdon/obf/i Lmeteordevelopment/meteorclient/settings/Setting;
      // 250: invokevirtual meteordevelopment/meteorclient/settings/Setting.get ()Ljava/lang/Object;
      // 253: checkcast java/lang/String
      // 256: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 259: getstatic net/minecraft/class_274$class_275.field_1472 Lnet/minecraft/class_274$class_275;
      // 25c: iload 14
      // 25e: iload 15
      // 260: iload 16
      // 262: ixor
      // 263: ior
      // 264: iload 15
      // 266: ldc_w 1482508987
      // 269: ixor
      // 26a: ixor
      // 26b: iload 13
      // 26d: iload 15
      // 26f: iload 16
      // 271: ixor
      // 272: ior
      // 273: iload 14
      // 275: iload 15
      // 277: iload 16
      // 279: ixor
      // 27a: ior
      // 27b: iload 15
      // 27d: ldc_w -756483125
      // 280: ixor
      // 281: ixor
      // 282: ixor
      // 283: invokestatic com/hwell/hwelladdon/obf/s (II)I
      // 286: ineg
      // 287: iload 14
      // 289: iload 15
      // 28b: iload 16
      // 28d: ixor
      // 28e: ior
      // 28f: iload 15
      // 291: ldc_w 1482508988
      // 294: ixor
      // 295: ixor
      // 296: iload 13
      // 298: iload 15
      // 29a: iload 16
      // 29c: ixor
      // 29d: ior
      // 29e: iload 14
      // 2a0: iload 15
      // 2a2: iload 16
      // 2a4: ixor
      // 2a5: ior
      // 2a6: iload 15
      // 2a8: ldc_w 940639180
      // 2ab: ixor
      // 2ac: ixor
      // 2ad: ixor
      // 2ae: invokestatic com/hwell/hwelladdon/obf/s (II)I
      // 2b1: isub
      // 2b2: getstatic net/minecraft/class_9020.field_47557 Lnet/minecraft/class_9020;
      // 2b5: invokevirtual net/minecraft/class_269.method_1168 (Ljava/lang/String;Lnet/minecraft/class_274;Lnet/minecraft/class_2561;Lnet/minecraft/class_274$class_275;ZLnet/minecraft/class_9022;)Lnet/minecraft/class_266;
      // 2b8: putfield com/hwell/hwelladdon/obf/k Lnet/minecraft/class_266;
      // 2bb: aload 1
      // 2bc: getstatic net/minecraft/class_8646.field_45157 Lnet/minecraft/class_8646;
      // 2bf: aload 0
      // 2c0: getfield com/hwell/hwelladdon/obf/k Lnet/minecraft/class_266;
      // 2c3: invokevirtual net/minecraft/class_269.method_1158 (Lnet/minecraft/class_8646;Lnet/minecraft/class_266;)V
      // 2c6: aload 0
      // 2c7: invokevirtual com/hwell/hwelladdon/obf/a ()Ljava/util/List;
      // 2ca: astore 4
      // 2cc: iload 14
      // 2ce: iload 15
      // 2d0: iload 16
      // 2d2: ixor
      // 2d3: ior
      // 2d4: iload 15
      // 2d6: ldc_w 1482508989
      // 2d9: ixor
      // 2da: ixor
      // 2db: iload 13
      // 2dd: iload 15
      // 2df: iload 16
      // 2e1: ixor
      // 2e2: ior
      // 2e3: iload 14
      // 2e5: iload 15
      // 2e7: iload 16
      // 2e9: ixor
      // 2ea: ior
      // 2eb: iload 15
      // 2ed: ldc_w 2103021454
      // 2f0: ixor
      // 2f1: ixor
      // 2f2: ixor
      // 2f3: invokestatic com/hwell/hwelladdon/obf/s (II)I
      // 2f6: ineg
      // 2f7: iload 14
      // 2f9: iload 15
      // 2fb: iload 16
      // 2fd: ixor
      // 2fe: ior
      // 2ff: iload 15
      // 301: ldc_w 1482508990
      // 304: ixor
      // 305: ixor
      // 306: iload 13
      // 308: iload 15
      // 30a: iload 16
      // 30c: ixor
      // 30d: ior
      // 30e: iload 14
      // 310: iload 15
      // 312: iload 16
      // 314: ixor
      // 315: ior
      // 316: iload 15
      // 318: ldc_w -780379736
      // 31b: ixor
      // 31c: ixor
      // 31d: ixor
      // 31e: invokestatic com/hwell/hwelladdon/obf/s (II)I
      // 321: iadd
      // 322: istore 5
      // 324: iload 13
      // 326: iload 17
      // 328: ior
      // 329: ldc_w -1319374864
      // 32c: ixor
      // 32d: istore 15
      // 32f: goto 499
      // 332: iload 14
      // 334: iload 15
      // 336: ldc_w -1044669136
      // 339: ixor
      // 33a: ixor
      // 33b: istore 14
      // 33d: iload 13
      // 33f: iload 17
      // 341: ior
      // 342: ldc_w 1849691910
      // 345: ixor
      // 346: istore 15
      // 348: goto 499
      // 34b: iload 5
      // 34d: aload 4
      // 34f: invokeinterface java/util/List.size ()I 1
      // 354: if_icmpge 471
      // 357: iload 13
      // 359: iload 17
      // 35b: ior
      // 35c: ldc_w 704040207
      // 35f: ixor
      // 360: istore 15
      // 362: goto 499
      // 365: iload 14
      // 367: iload 15
      // 369: ldc_w -697925097
      // 36c: ixor
      // 36d: ixor
      // 36e: istore 14
      // 370: iload 13
      // 372: iload 17
      // 374: ior
      // 375: ldc_w 163558796
      // 378: ixor
      // 379: istore 15
      // 37b: goto 499
      // 37e: iload 5
      // 380: istore 11
      // 382: new java/lang/StringBuilder
      // 385: dup
      // 386: invokespecial java/lang/StringBuilder.<init> ()V
      // 389: ldc_w s$40 Ljava/lang/String; bsm=com/hwell/hwelladdon/obf/j (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;II[Ljava/lang/String;)Ljava/lang/String; args=[ -1705669327, -577723401, "\ude37\u0013児ƀ떁ᝈ\udfa9\u0a0b俹" ]
      // 38c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 38f: iload 11
      // 391: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 394: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 397: astore 6
      // 399: aload 0
      // 39a: getfield com/hwell/hwelladdon/obf/l Ljava/util/List;
      // 39d: aload 6
      // 39f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 3a4: pop
      // 3a5: aload 1
      // 3a6: aload 6
      // 3a8: invokevirtual net/minecraft/class_269.method_1153 (Ljava/lang/String;)Lnet/minecraft/class_268;
      // 3ab: astore 7
      // 3ad: aload 7
      // 3af: ifnull 3d4
      // 3b2: iload 13
      // 3b4: iload 17
      // 3b6: ior
      // 3b7: ldc_w -1975538030
      // 3ba: ixor
      // 3bb: istore 15
      // 3bd: goto 5a8
      // 3c0: iload 13
      // 3c2: iload 17
      // 3c4: ior
      // 3c5: ldc_w -516889426
      // 3c8: ixor
      // 3c9: istore 15
      // 3cb: goto 5a8
      // 3ce: aload 1
      // 3cf: aload 7
      // 3d1: invokevirtual net/minecraft/class_269.method_1191 (Lnet/minecraft/class_268;)V
      // 3d4: iload 13
      // 3d6: iload 17
      // 3d8: ior
      // 3d9: ldc_w 1323593170
      // 3dc: ixor
      // 3dd: istore 15
      // 3df: goto 5a8
      // 3e2: iload 14
      // 3e4: iload 15
      // 3e6: ldc_w 679128797
      // 3e9: ixor
      // 3ea: ixor
      // 3eb: istore 14
      // 3ed: iload 13
      // 3ef: iload 17
      // 3f1: ior
      // 3f2: ldc_w 2084449982
      // 3f5: ixor
      // 3f6: istore 15
      // 3f8: goto 5a8
      // 3fb: aload 1
      // 3fc: aload 6
      // 3fe: invokevirtual net/minecraft/class_269.method_1171 (Ljava/lang/String;)Lnet/minecraft/class_268;
      // 401: astore 7
      // 403: aload 7
      // 405: aload 4
      // 407: iload 5
      // 409: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 40e: checkcast net/minecraft/class_2561
      // 411: invokevirtual net/minecraft/class_268.method_1138 (Lnet/minecraft/class_2561;)V
      // 414: iload 5
      // 416: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 419: astore 12
      // 41b: new java/lang/StringBuilder
      // 41e: dup
      // 41f: invokespecial java/lang/StringBuilder.<init> ()V
      // 422: ldc_w s$41 Ljava/lang/String; bsm=com/hwell/hwelladdon/obf/i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;II[Ljava/lang/String;)Ljava/lang/String; args=[ 1953205936, 128287878, "蕈" ]
      // 425: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 428: aload 12
      // 42a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 42d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 430: astore 8
      // 432: aload 8
      // 434: invokedynamic method_5820 (Ljava/lang/String;)Lnet/minecraft/class_9015; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/String;, com/hwell/hwelladdon/obf/p (Ljava/lang/String;)Ljava/lang/String;, ()Ljava/lang/String; ]
      // 439: astore 9
      // 43b: aload 1
      // 43c: aload 9
      // 43e: aload 0
      // 43f: getfield com/hwell/hwelladdon/obf/k Lnet/minecraft/class_266;
      // 442: invokevirtual net/minecraft/class_269.method_1155 (Lnet/minecraft/class_9015;Lnet/minecraft/class_266;)V
      // 445: aload 1
      // 446: aload 9
      // 448: aload 0
      // 449: getfield com/hwell/hwelladdon/obf/k Lnet/minecraft/class_266;
      // 44c: invokevirtual net/minecraft/class_269.method_1180 (Lnet/minecraft/class_9015;Lnet/minecraft/class_266;)Lnet/minecraft/class_9014;
      // 44f: astore 10
      // 451: aload 10
      // 453: aload 4
      // 455: invokeinterface java/util/List.size ()I 1
      // 45a: iload 5
      // 45c: isub
      // 45d: invokeinterface net/minecraft/class_9014.method_55410 (I)V 2
      // 462: aload 1
      // 463: aload 8
      // 465: aload 7
      // 467: invokevirtual net/minecraft/class_269.method_1172 (Ljava/lang/String;Lnet/minecraft/class_268;)Z
      // 46a: pop
      // 46b: iinc 5 1
      // 46e: goto 324
      // 471: iload 13
      // 473: iload 17
      // 475: ior
      // 476: ldc_w 464616989
      // 479: ixor
      // 47a: istore 15
      // 47c: goto 499
      // 47f: iload 14
      // 481: iload 15
      // 483: ldc_w -1426381064
      // 486: ixor
      // 487: ixor
      // 488: istore 14
      // 48a: iload 13
      // 48c: iload 17
      // 48e: ior
      // 48f: ldc_w 630458082
      // 492: ixor
      // 493: istore 15
      // 495: goto 499
      // 498: return
      // 499: iload 15
      // 49b: lookupswitch -2 6 -2018577967 -336 -1072155688 -310 -864356299 -3 -531543205 -285 -228622134 -28 1488261415 -361
      // 4d4: iload 15
      // 4d6: lookupswitch -2 7 -2147408339 -1159 -1490072443 -1096 -1131277311 -1183 -850929048 -1056 814315517 -1121 1248385589 -1081 1443174630 -1145
      // 518: iload 15
      // 51a: lookupswitch -2 9 -1369896975 -889 -399850204 -726 -316556233 -875 -278501511 -768 -117769619 -932 399728433 -796 1188502377 -824 1712434530 -957 1872863884 -740
      // 56c: iload 15
      // 56e: lookupswitch -2 6 -1770120938 -1072 -526416083 -1097 -24965275 -1171 587894476 -1130 1546702084 -1116 2041832026 -1157
      // 5a8: iload 15
      // 5aa: lookupswitch -2 4 -1781477271 -431 -1492479227 -456 148773497 -476 1674661957 -490
   }

   private class_5250 c(String var1) {
      int var4 = -1987105620;
      int var2 = y & -1987105620 ^ C ^ -467188166;
      int var3 = (var2 | var4) ^ -1723853250;
      return this.n(
         var1,
         s((var3 | var4) ^ -1806278773, (var2 | var4) ^ (var3 | var4) ^ -1342456051)
            - s((var3 | var4) ^ -1806278780, (var2 | var4) ^ (var3 | var4) ^ -1214560912)
            - s((var3 | var4) ^ -1806278779, (var2 | var4) ^ (var3 | var4) ^ 1750783145)
      );
   }

   public FakeScoreboardModule() {
      int var1 = y & -2063878535 ^ C ^ -2091828315;
      super(
         HwellAddon.HWELLADDON_CUSTOM,
         "hwell-fake-scoreboard",
         "Thay thế bảng điểm bên phải bằng số liệu ảo."
      );
      this.v = this.settings.getDefaultGroup();
      this.c = this.settings.createGroup("Lines");
      this.i = this.v
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("title"))
                     .description("Chữ ở trên cùng bảng."))
                  .defaultValue("KING5HP"))
               .build()
         );
      this.u = this.c
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("money"))
                  .defaultValue(true))
               .build()
         );
      this.m = this.c
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("money-amount"))
                     .defaultValue("28.43M"))
                  .visible(this.u::get))
               .build()
         );
      this.h = this.c
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("shards"))
                  .defaultValue(true))
               .build()
         );
      this.a = this.c
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("shards-amount"))
                     .defaultValue("120"))
                  .visible(this.h::get))
               .build()
         );
      this.b = this.c
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("kills"))
                  .defaultValue(true))
               .build()
         );
      this.x = this.c
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("kills-amount"))
                     .defaultValue("23"))
                  .visible(this.b::get))
               .build()
         );
      this.s = this.c
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("deaths"))
                  .defaultValue(true))
               .build()
         );
      this.d = this.c
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("deaths-amount"))
                     .defaultValue("32"))
                  .visible(this.s::get))
               .build()
         );
      this.r = this.c
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("key"))
                  .defaultValue(true))
               .build()
         );
      this.q = this.c
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("key-amount"))
                     .defaultValue("51m 59s"))
                  .visible(this.r::get))
               .build()
         );
      this.o = this.c
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("playtime"))
                  .defaultValue(true))
               .build()
         );
      this.p = this.c
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("playtime-amount"))
                     .defaultValue("0d 7h"))
                  .visible(this.o::get))
               .build()
         );
      this.j = this.c
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("team"))
                  .defaultValue(true))
               .build()
         );
      this.f = this.c
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("team-amount"))
                     .defaultValue(""))
                  .visible(this.j::get))
               .build()
         );
      this.e = this.v
         .add(
            ((Builder)((Builder)new Builder().name("footer"))
                  .defaultValue("KINGMC.VN (33ms)"))
               .build()
         );
      this.l = new ArrayList<>();
   }

   public void d() {
      int var1 = y & 1715366840 ^ C ^ -63986735;
      int var2 = (var1 | 1715366840) ^ 985575652;
      this.n = -(-3502112384357165513L << 32 >>> 32 ^ (long)var2 & 4294967295L | (-3502112384357165513L >>> 32 ^ (long)var2 & 4294967295L) << 32)
         ^ (3502112384357165513L << 32 >>> 32 ^ (long)var2 & 4294967295L | (3502112384357165513L >>> 32 ^ (long)var2 & 4294967295L) << 32);
   }

   private void f() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: ldc_w -1976810070
      // 003: istore 7
      // 005: getstatic com/hwell/hwelladdon/obf/y I
      // 008: ldc_w -1976810070
      // 00b: iand
      // 00c: getstatic com/hwell/hwelladdon/obf/v.C I
      // 00f: ldc_w -581103841
      // 012: ixor
      // 013: ixor
      // 014: istore 4
      // 016: bipush 0
      // 017: istore 6
      // 019: iload 4
      // 01b: iload 7
      // 01d: ior
      // 01e: ldc_w 65926748
      // 021: ixor
      // 022: istore 5
      // 024: iload 4
      // 026: iload 7
      // 028: ior
      // 029: ldc_w 1360358514
      // 02c: ixor
      // 02d: istore 6
      // 02f: goto 324
      // 032: aload 0
      // 033: getfield com/hwell/hwelladdon/obf/v.mc Lnet/minecraft/class_310;
      // 036: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 039: ifnonnull 072
      // 03c: iload 4
      // 03e: iload 7
      // 040: ior
      // 041: ldc_w -578520036
      // 044: ixor
      // 045: istore 6
      // 047: goto 324
      // 04a: iload 5
      // 04c: iload 6
      // 04e: ldc_w -259035982
      // 051: ixor
      // 052: ixor
      // 053: istore 5
      // 055: iload 4
      // 057: iload 7
      // 059: ior
      // 05a: ldc_w -1332409819
      // 05d: ixor
      // 05e: istore 6
      // 060: goto 324
      // 063: aload 0
      // 064: aconst_null
      // 065: putfield com/hwell/hwelladdon/obf/k Lnet/minecraft/class_266;
      // 068: aload 0
      // 069: getfield com/hwell/hwelladdon/obf/l Ljava/util/List;
      // 06c: invokeinterface java/util/List.clear ()V 1
      // 071: return
      // 072: iload 4
      // 074: iload 7
      // 076: ior
      // 077: ldc_w 1575296160
      // 07a: ixor
      // 07b: istore 6
      // 07d: goto 324
      // 080: iload 4
      // 082: iload 7
      // 084: ior
      // 085: ldc_w 823436600
      // 088: ixor
      // 089: istore 6
      // 08b: goto 324
      // 08e: iload 5
      // 090: lookupswitch 36 3 -1898663718 36 -1408029786 64 -1069661247 92
      // 0b4: iload 4
      // 0b6: iload 7
      // 0b8: ior
      // 0b9: ldc_w -1844913882
      // 0bc: ixor
      // 0bd: istore 6
      // 0bf: goto 324
      // 0c2: iload 5
      // 0c4: iload 6
      // 0c6: ldc_w -83300152
      // 0c9: ixor
      // 0ca: ixor
      // 0cb: istore 5
      // 0cd: goto 080
      // 0d0: iload 4
      // 0d2: iload 7
      // 0d4: ior
      // 0d5: ldc_w 1734558117
      // 0d8: ixor
      // 0d9: istore 6
      // 0db: goto 324
      // 0de: iload 5
      // 0e0: iload 6
      // 0e2: ldc_w -864675777
      // 0e5: ixor
      // 0e6: ixor
      // 0e7: istore 5
      // 0e9: goto 108
      // 0ec: iload 4
      // 0ee: iload 7
      // 0f0: ior
      // 0f1: ldc_w 869554832
      // 0f4: ixor
      // 0f5: istore 6
      // 0f7: goto 324
      // 0fa: iload 5
      // 0fc: iload 6
      // 0fe: ldc_w 945758581
      // 101: ixor
      // 102: ixor
      // 103: istore 5
      // 105: goto 108
      // 108: iload 4
      // 10a: iload 7
      // 10c: ior
      // 10d: ldc_w 1276593984
      // 110: ixor
      // 111: istore 6
      // 113: goto 324
      // 116: iload 4
      // 118: iload 7
      // 11a: ior
      // 11b: ldc_w 668174852
      // 11e: ixor
      // 11f: istore 6
      // 121: goto 324
      // 124: aload 0
      // 125: getfield com/hwell/hwelladdon/obf/v.mc Lnet/minecraft/class_310;
      // 128: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 12b: invokevirtual net/minecraft/class_638.method_8428 ()Lnet/minecraft/class_269;
      // 12e: astore 1
      // 12f: aload 0
      // 130: aload 1
      // 131: invokevirtual com/hwell/hwelladdon/obf/r (Lnet/minecraft/class_269;)V
      // 134: aload 0
      // 135: getfield com/hwell/hwelladdon/obf/k Lnet/minecraft/class_266;
      // 138: ifnull 1ad
      // 13b: iload 4
      // 13d: iload 7
      // 13f: ior
      // 140: ldc_w 879068847
      // 143: ixor
      // 144: istore 6
      // 146: goto 2bd
      // 149: iload 5
      // 14b: iload 6
      // 14d: ldc_w -2118193336
      // 150: ixor
      // 151: ixor
      // 152: istore 5
      // 154: iload 4
      // 156: iload 7
      // 158: ior
      // 159: ldc_w 1358155893
      // 15c: ixor
      // 15d: istore 6
      // 15f: goto 2bd
      // 162: aload 1
      // 163: aload 0
      // 164: getfield com/hwell/hwelladdon/obf/k Lnet/minecraft/class_266;
      // 167: invokevirtual net/minecraft/class_269.method_1194 (Lnet/minecraft/class_266;)V
      // 16a: iload 5
      // 16c: ldc_w 1995052353
      // 16f: ixor
      // 170: istore 5
      // 172: goto 181
      // 175: iload 4
      // 177: iload 7
      // 179: ior
      // 17a: ldc_w 1808388960
      // 17d: ixor
      // 17e: istore 5
      // 180: astore 2
      // 181: iload 4
      // 183: iload 7
      // 185: ior
      // 186: ldc_w 1198519879
      // 189: ixor
      // 18a: istore 6
      // 18c: goto 2bd
      // 18f: iload 5
      // 191: iload 6
      // 193: ldc_w -2074178847
      // 196: ixor
      // 197: ixor
      // 198: istore 5
      // 19a: iload 4
      // 19c: iload 7
      // 19e: ior
      // 19f: ldc_w -399674198
      // 1a2: ixor
      // 1a3: istore 6
      // 1a5: goto 2bd
      // 1a8: aload 0
      // 1a9: aconst_null
      // 1aa: putfield com/hwell/hwelladdon/obf/k Lnet/minecraft/class_266;
      // 1ad: iload 4
      // 1af: iload 7
      // 1b1: ior
      // 1b2: ldc_w 1442550297
      // 1b5: ixor
      // 1b6: istore 6
      // 1b8: goto 2bd
      // 1bb: iload 5
      // 1bd: iload 6
      // 1bf: ldc_w -1117373751
      // 1c2: ixor
      // 1c3: ixor
      // 1c4: istore 5
      // 1c6: iload 4
      // 1c8: iload 7
      // 1ca: ior
      // 1cb: ldc_w -714559990
      // 1ce: ixor
      // 1cf: istore 6
      // 1d1: goto 2bd
      // 1d4: aconst_null
      // 1d5: astore 2
      // 1d6: aload 0
      // 1d7: getfield com/hwell/hwelladdon/obf/w Lnet/minecraft/class_266;
      // 1da: ifnull 24a
      // 1dd: iload 4
      // 1df: iload 7
      // 1e1: ior
      // 1e2: ldc_w 576654302
      // 1e5: ixor
      // 1e6: istore 6
      // 1e8: goto 380
      // 1eb: iload 5
      // 1ed: iload 6
      // 1ef: ldc_w 842547173
      // 1f2: ixor
      // 1f3: ixor
      // 1f4: istore 5
      // 1f6: iload 4
      // 1f8: iload 7
      // 1fa: ior
      // 1fb: ldc_w -274644281
      // 1fe: ixor
      // 1ff: istore 6
      // 201: goto 380
      // 204: aload 1
      // 205: aload 0
      // 206: getfield com/hwell/hwelladdon/obf/w Lnet/minecraft/class_266;
      // 209: invokevirtual net/minecraft/class_266.method_1113 ()Ljava/lang/String;
      // 20c: invokevirtual net/minecraft/class_269.method_1170 (Ljava/lang/String;)Lnet/minecraft/class_266;
      // 20f: ifnull 233
      // 212: iload 4
      // 214: iload 7
      // 216: ior
      // 217: ldc_w -569392667
      // 21a: ixor
      // 21b: istore 6
      // 21d: goto 380
      // 220: iload 4
      // 222: iload 7
      // 224: ior
      // 225: ldc_w -1847927972
      // 228: ixor
      // 229: istore 6
      // 22b: goto 380
      // 22e: aload 0
      // 22f: getfield com/hwell/hwelladdon/obf/w Lnet/minecraft/class_266;
      // 232: astore 2
      // 233: iload 5
      // 235: ldc_w -1080432191
      // 238: ixor
      // 239: istore 5
      // 23b: goto 24a
      // 23e: iload 4
      // 240: iload 7
      // 242: ior
      // 243: ldc_w 1080362774
      // 246: ixor
      // 247: istore 5
      // 249: astore 3
      // 24a: iload 4
      // 24c: iload 7
      // 24e: ior
      // 24f: ldc_w -1454881857
      // 252: ixor
      // 253: istore 6
      // 255: goto 2f8
      // 258: iload 5
      // 25a: iload 6
      // 25c: ldc_w -2044194896
      // 25f: ixor
      // 260: ixor
      // 261: istore 5
      // 263: iload 4
      // 265: iload 7
      // 267: ior
      // 268: ldc_w -243747284
      // 26b: ixor
      // 26c: istore 6
      // 26e: goto 2f8
      // 271: aload 1
      // 272: getstatic net/minecraft/class_8646.field_45157 Lnet/minecraft/class_8646;
      // 275: aload 2
      // 276: invokevirtual net/minecraft/class_269.method_1158 (Lnet/minecraft/class_8646;Lnet/minecraft/class_266;)V
      // 279: iload 5
      // 27b: ldc_w -2121742326
      // 27e: ixor
      // 27f: istore 5
      // 281: goto 290
      // 284: iload 4
      // 286: iload 7
      // 288: ior
      // 289: ldc_w 1098079977
      // 28c: ixor
      // 28d: istore 5
      // 28f: astore 3
      // 290: iload 4
      // 292: iload 7
      // 294: ior
      // 295: ldc_w 477939075
      // 298: ixor
      // 299: istore 6
      // 29b: goto 2f8
      // 29e: iload 5
      // 2a0: iload 6
      // 2a2: ldc_w 1033659071
      // 2a5: ixor
      // 2a6: ixor
      // 2a7: istore 5
      // 2a9: iload 4
      // 2ab: iload 7
      // 2ad: ior
      // 2ae: ldc_w -1542159103
      // 2b1: ixor
      // 2b2: istore 6
      // 2b4: goto 2f8
      // 2b7: aload 0
      // 2b8: aconst_null
      // 2b9: putfield com/hwell/hwelladdon/obf/w Lnet/minecraft/class_266;
      // 2bc: return
      // 2bd: iload 6
      // 2bf: lookupswitch -2 6 -1684317355 -374 -393139267 -304 -100315165 -260 -15921777 -349 1205053776 -279 2056680432 -235
      // 2f8: iload 6
      // 2fa: lookupswitch -2 4 -1283319687 -92 112631365 -162 199907579 -67 1585867734 -137
      // 324: iload 6
      // 326: lookupswitch -2 10 -2010294274 -514 -1674934422 -556 -1628800830 -664 -929194913 -584 -471229766 -528 -233062054 -678 -18108024 -756 527161311 -707 1039533276 -612 1920639462 -732
      // 380: iload 6
      // 382: lookupswitch -2 4 -1918773724 -407 1042548390 -340 1080008509 -382 1911626783 -354
   }

   private static int s(int var0, int var1) {
      int var4 = 62176962;
      int var3 = C ^ 516458871;
      int var2 = z[var0 ^ (var3 | var4) ^ 2087063169] ^ var1 ^ var0;
      var2 ^= (var3 | var4) ^ 1744827319;
      var2 ^= (var3 | var4) ^ 1744795633;
      var2 += (var3 | var4) ^ 1744778353;
      var2 += (var3 | var4) ^ 1744788184;
      var2 ^= (var3 | var4) ^ 1744802347;
      var2 -= (var3 | var4) ^ 1744828794;
      var2 += (var3 | var4) ^ 1744781547;
      var2 -= (var3 | var4) ^ 1744794711;
      var2 ^= (var3 | var4) ^ 1744809566;
      return var2 - ((var3 | var4) ^ 1744795293);
   }

   @EventHandler
   private void l(GameJoinedEvent var1) {
      int var2 = y & -307000633 ^ C ^ -657739518;
      int var3 = (var2 | -307000633) ^ -1753193108;
      this.k = null;
      this.w = null;
      this.l.clear();
      this.n = (2585702586814602979L << 32 >>> 32 ^ (long)var3 & 4294967295L | (2585702586814602979L >>> 32 ^ (long)var3 & 4294967295L) << 32)
         - (-1315543942045921659L << 32 >>> 32 ^ (long)var3 & 4294967295L | (-1315543942045921659L >>> 32 ^ (long)var3 & 4294967295L) << 32)
         - (-4780466173320832079L << 32 >>> 32 ^ (long)var3 & 4294967295L | (-4780466173320832079L >>> 32 ^ (long)var3 & 4294967295L) << 32);
   }

   private class_5250 n(String var1, int var2) {
      int var3 = y & 466831898 ^ C ^ -1485544082;
      return class_2561.method_43470(var1).method_10862(class_2583.field_24360.method_27703(class_5251.method_27717(var2)));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static String t(int var0, int var1, int var2) {
      int var13 = -1807122353;
      int var12 = 0;
      int var11 = C ^ -408752935;
      int var3 = var0 ^ (var11 | var13) ^ -1656130410;
      var12 = var13 ^ 101362555;

      while (true) {
         switch (var12) {
            case -1312559655:
               var11 ^= var12 ^ 1506550642;
            case -1841091788:
               var12 = var13 ^ -631817452;
               continue;
            case -500798593:
               var12 = var13 ^ 1799829814;
               continue;
            case -15812231:
               char[] var4 = A[var3].toCharArray();
               var11 ^= 2043078216;
               StackTraceElement[] var5 = (StackTraceElement[])B[var3];
               var12 = var13 ^ -1547116213;

               while (true) {
                  StackTraceElement[] var6;
                  switch (var12) {
                     case -1821567183:
                        var11 ^= var12 ^ 1431331168;
                        var12 = var13 ^ 1557655375;
                        continue;
                     case -1789669767:
                        if (var5 != null) {
                           var12 = var13 ^ 119838590;
                        } else {
                           var12 = var13 ^ -1491139993;
                        }
                        continue;
                     case -929140992:
                        var6 = var5;
                        var12 = var13 ^ -1313916061;
                        break;
                     case -299482046:
                        var6 = new Throwable().getStackTrace();
                        var12 = var13 ^ -2052535554;
                        break;
                     case 861307432:
                        var11 ^= var12 ^ -336685794;
                        var12 = var13 ^ 2054145037;
                        continue;
                     case 931225860:
                        var11 ^= var12 ^ -68229265;
                        var12 = var13 ^ 18501174;
                     default:
                        continue;
                  }

                  while (true) {
                     switch (var12) {
                        case -1871723328:
                           StackTraceElement var7 = var6[(var11 | var12 ^ 69616783) ^ var12 ^ 757086478];
                           var11 ^= 68081098;
                           int var8 = (var7.getClassName().hashCode() ^ var7.getMethodName().hashCode()) >> ((var11 | var13) ^ -1119246241)
                              ^ (var11 | var13)
                              ^ -1119235953;
                           var11 ^= 796535577;
                           int var9 = 0;

                           label81:
                           while (true) {
                              var11 ^= 220319979;
                              int var10 = var4[var9] - ((var11 | var13) ^ -1621418580);
                              var10 ^= (var11 | var13) ^ -1621384179;
                              var10 ^= (var11 | var13) ^ -1621385763;
                              var10 += (var11 | var13) ^ -1621417826;
                              var10 += (var11 | var13) ^ -1621420831;
                              var10 -= (var11 | var13) ^ -1621395134;
                              var10 -= (var11 | var13) ^ -1621396088;
                              var4[var9] = (char)(var10 ^ var8 ^ var1 ^ var2 >> ((var11 | var13) ^ -1621371921));
                              var12 = var13 ^ 61727049;

                              while (true) {
                                 switch (var12) {
                                    case -1926300914:
                                       var11 ^= var12 ^ -1280269333;
                                       var12 = var13 ^ -20525836;
                                       break;
                                    case -1746640634:
                                       var11 ^= var12 ^ -1537480440;
                                       var12 = var13 ^ -1199927692;
                                       break;
                                    case -1266145881:
                                       var11 ^= var12 ^ -1926859688;
                                       var12 = var13 ^ -1305125180;
                                       break;
                                    case 645717643:
                                       return new String(var4).intern();
                                    case 741543483:
                                       var9++;
                                       var12 = var13 ^ 426212161;
                                       break;
                                    case 1787776187:
                                       if (var9 < var4.length) {
                                          continue label81;
                                       }

                                       var12 = var13 ^ 549561832;
                                 }
                              }
                           }
                        case -470695238:
                           B[var3] = var6;
                           var12 = var13 ^ -1313916061;
                           break;
                        case 299977393:
                           var11 ^= var12 ^ 258223062;
                           var12 = var13 ^ 2008564469;
                           break;
                        case 635878188:
                           var11 ^= var12 ^ 1226439416;
                           var12 = var13 ^ 69616783;
                     }
                  }
               }
            case 615531377:
               var11 ^= var12 ^ 534581770;
               break;
            case 1310636891:
               switch (var11) {
                  case -1660847330:
                  default:
                     var12 = var13 ^ -1325808834;
                     continue;
                  case 974512986:
                     var12 = var13 ^ -1363088;
                     continue;
                  case 1654560249:
                     var12 = var13 ^ 629829014;
                     continue;
               }
            case 1805824831:
               var11 ^= var12 ^ 1351617704;
               break;
            default:
               continue;
         }

         var12 = var13 ^ 1987046192;
      }
   }

   static {
      int var19 = 1536735291;
      int var18 = -1999889713;
      int var17 = 0;
      int var16 = C ^ -2062811910;
      var17 = var19 ^ 938761287;

      while (true) {
         switch (var17) {
            case -176217339:
               var16 ^= var17 ^ -994670561;
               var17 = var19 ^ 1377020662;
               break;
            case 160109261:
               int var10001 = "\t呝㮛뎕⡽ꧼ㦶䦝칢➂\f凵≁ț굫조⮋\uebc1飜퉴틣翭\ue83c".length();
               int var10 = 0;
               int var7 = var10001;

               label192:
               while (true) {
                  switch (var16) {
                     case -1881856812:
                     default:
                        var16 ^= -632377121;
                        break;
                     case -832454617:
                        var16 ^= -762041717;
                        break label192;
                     case 584640922:
                        var16 ^= -1337096757;
                        break label192;
                  }
               }

               int var11 = (var16 | var19) ^ -725795535 ^ y;
               String var6 = "\t呝㮛뎕⡽ꧼ㦶䦝칢➂\f凵≁ț굫조⮋\uebc1飜퉴틣翭\ue83c";
               int var9 = 0;
               String[] var8 = new String[2];

               label187:
               while (true) {
                  var16 ^= -893925079;
                  char var12 = var6.charAt(var10);
                  var16 ^= -688130282;
                  int var14 = 0;
                  var17 = var19 ^ -630802231;

                  while (true) {
                     switch (var17) {
                        case -2114060046:
                           var16 ^= var17 ^ -2108053043;
                           var17 = var19 ^ -2138371625;
                           break;
                        case -1427741882:
                           var16 ^= var17 ^ -477412522;
                           var17 = var19 ^ 65060854;
                           break;
                        case -619466260:
                           var17 = var19 ^ -243344515;
                           break;
                        case 1484261325:
                           char[] var13 = var6.substring(var10 + 1, var10 + 1 + var12).toCharArray();

                           label185:
                           while (true) {
                              var16 ^= -711547246;
                              char var15 = var13[var14];
                              var17 = var19 ^ 468505582;

                              while (true) {
                                 label177:
                                 while (true) {
                                    switch (var17) {
                                       case -2126165559:
                                          int var2 = (var16 | var17 ^ -622988814) ^ var17 ^ -331272684 ^ y;
                                          var16 ^= 1726454705;
                                          byte[] var0 = "+ $Ñ\u008eé\u0001\u00ad¬ù/yy\u008f\u0095á¼c\u008aíçIª²Ú5Zá/§4õe\u0014=\u0097È\\×´\u0087\u0098lÝkÁev\u0012\u0099¢\u0080ÎwÅ\u0005\u008dy\u000bwbKñ\u008có%\u009750b\u0002õ>\u001a]\u009b\f\u0005*1\u0019\u0002{/g\u001bî\u007fË>8ZòS\u0091ùªÅo\u0002a\u0012ßfAÐz¶¬+¸/ä\u008d\u009dÜ\u007fåÄHe\u0093\u0098\u001d Ý\u007f%2\b\u0014ÐÆ]4³\u0094ËÄ·x\u0006ÕÀ&L\u0002\u0012\"ª\u0094m6v÷\fÀk>\u0092Tå2\u008eç\u0089\u009c¥\u001bÊ!_\u0091ö\u0091\u001fNó\u0083\u0016/B\u0081\u008f:\u0092Qyí Gëþ-À5Æ\nv\n¹/?Pí\u001f>BOªáò"
                                             .getBytes("ISO-8859-1");
                                          var16 ^= 1718341526;
                                          int var1 = var0.length / 4;
                                          var17 = var19 ^ -870564653;

                                          while (true) {
                                             switch (var17) {
                                                case -1752922904:
                                                   var16 ^= var17 ^ -83254073;
                                                   var17 = var19 ^ 470414061;
                                                   break;
                                                case -1395410207:
                                                   var16 ^= var17 ^ -337173853;
                                                   var17 = var19 ^ 272846692;
                                                   break;
                                                case 1200704214:
                                                   z = new int[var1];
                                                   var17 = var19 ^ -146079014;
                                                   break;
                                                case 1272706911:
                                                   byte var3 = 0;
                                                   var16 ^= -349101307;
                                                   int var4 = 0;

                                                   label141:
                                                   while (true) {
                                                      var16 ^= 237484391;
                                                      int var5 = (var0[var3] & ((var16 | var19) ^ 1606417152)) << ((var16 | var19) ^ 1606417383)
                                                         | (var0[var3 + 1] & ((var16 | var19) ^ 1606417152)) << ((var16 | var19) ^ 1606417391)
                                                         | (var0[var3 + 2] & ((var16 | var19) ^ 1606417152)) << ((var16 | var19) ^ 1606417399)
                                                         | var0[var3 + 3] & ((var16 | var19) ^ 1606417152);
                                                      var17 = var19 ^ 1003581236;

                                                      while (true) {
                                                         switch (var17) {
                                                            case -2021385746:
                                                               var3 += 4;
                                                               if (++var4 < var1) {
                                                                  continue label141;
                                                               }

                                                               var17 = var19 ^ -1803460432;
                                                               break;
                                                            case -820389749:
                                                               var16 ^= var17 ^ 596360427;
                                                               var17 = var19 ^ var18;
                                                               break;
                                                            case -749427980:
                                                               g = m(
                                                                  t(
                                                                     (var16 | var17 ^ var18) ^ var17 ^ 751735750,
                                                                     (var16 | var17 ^ var18) ^ var17 ^ 751744167,
                                                                     var17 ^ var18 ^ (var16 | var17 ^ var18) ^ var17 ^ -1388460632
                                                                  ),
                                                                  s(
                                                                        (var16 | var17 ^ var18) ^ var17 ^ 928492621,
                                                                        var17 ^ var18 ^ (var16 | var17 ^ var18) ^ var17 ^ 245779808
                                                                     )
                                                                     ^ s(
                                                                        (var16 | var17 ^ var18) ^ var17 ^ 928492622,
                                                                        var17 ^ var18 ^ (var16 | var17 ^ var18) ^ var17 ^ -904213832
                                                                     )
                                                               );
                                                               t = h(
                                                                  t(
                                                                     (var16 | var17 ^ var18) ^ var17 ^ 751735751,
                                                                     (var16 | var17 ^ var18) ^ var17 ^ 751751403,
                                                                     var17 ^ var18 ^ (var16 | var17 ^ var18) ^ var17 ^ 912316791
                                                                  ),
                                                                  s(
                                                                        (var16 | var17 ^ var18) ^ var17 ^ 928492623,
                                                                        var17 ^ var18 ^ (var16 | var17 ^ var18) ^ var17 ^ -853795684
                                                                     )
                                                                     ^ s(
                                                                        (var16 | var17 ^ var18) ^ var17 ^ 928492616,
                                                                        var17 ^ var18 ^ (var16 | var17 ^ var18) ^ var17 ^ 1754984861
                                                                     )
                                                               );
                                                               return;
                                                            case -641225441:
                                                               var5 ^= var2;
                                                               z[var4] = var5;
                                                               var17 = var19 ^ 1204246293;
                                                               break;
                                                            case 476049198:
                                                               var16 ^= var17 ^ -950234971;
                                                               var17 = var19 ^ -602103339;
                                                               break;
                                                            case 1615451919:
                                                               var16 ^= var17 ^ -1251143197;
                                                               var17 = var19 ^ -2107697884;
                                                         }
                                                      }
                                                   }
                                             }
                                          }
                                       case -2030878796:
                                          var16 ^= var17 ^ -1775330569;
                                          var17 = var19 ^ -1404379363;
                                          continue;
                                       case -2003575365:
                                          var13[var14] = (char)((var15 >>> 3 | var15 << (var17 ^ -2003575370)) & (var17 ^ -2003623356) ^ var11);
                                          break;
                                       case -1951678526:
                                          var16 ^= var17 ^ 1107047073;
                                          var17 = var19 ^ -1576527257;
                                          continue;
                                       case -1715396332:
                                          var16 ^= var17 ^ -1458148546;
                                          var17 = var19 ^ -1866914095;
                                          continue;
                                       case -1696157459:
                                          if (var14 % 2 == 0) {
                                             var17 = var19 ^ -1296985999;
                                          } else {
                                             var17 = var19 ^ -801961991;
                                          }
                                          continue;
                                       case -1480897573:
                                          var16 ^= var17 ^ 2025349298;
                                          var17 = var19 ^ 299133472;
                                          continue;
                                       case -1248339340:
                                          var16 ^= var17 ^ -1615206378;
                                          var17 = var19 ^ -1719077088;
                                          continue;
                                       case -1114685212:
                                          var8[var9] = new String(var13);
                                          var17 = var19 ^ -64752672;
                                          continue;
                                       case -1039118565:
                                          var14++;
                                          var17 = var19 ^ -580155505;
                                          continue;
                                       case -938590834:
                                          var16 ^= var17 ^ 1905356586;
                                          var17 = var19 ^ 1089537885;
                                          continue;
                                       case -934897727:
                                          var16 ^= var17 ^ -397087831;
                                          var17 = var19 ^ -434636577;
                                          continue;
                                       case -886989078:
                                          B = new Object[var8.length];
                                          var17 = var19 ^ -1449923500;
                                          continue;
                                       case -670285589:
                                          A = var8;
                                          var17 = var19 ^ -1034315473;
                                          continue;
                                       case -383178678:
                                          var16 ^= var17 ^ 595502377;
                                          var17 = var19 ^ -754227840;
                                          continue;
                                       case -234138513:
                                          var16 ^= var17 ^ 1871187106;
                                          var17 = var19 ^ -622988814;
                                          continue;
                                       case -137205978:
                                          if (var14 < var13.length) {
                                             continue label185;
                                          }

                                          var17 = var19 ^ -1814155270;
                                          continue;
                                       case -107961764:
                                          var13[var14] = (char)((var15 << 3 | var15 >>> (var17 ^ -107961775)) & (var17 ^ -107979357) ^ var11);
                                          break;
                                       case 459915110:
                                          if (var10 < var7) {
                                             continue label187;
                                          }

                                          var17 = var19 ^ 284069196;
                                          continue;
                                       case 697431197:
                                          var16 ^= var17 ^ 966346280;
                                          var17 = var19 ^ 107624841;
                                          continue;
                                       case 755460744:
                                          var16 ^= var17 ^ 1737436714;
                                       case 1081371605:
                                          var17 = var19 ^ 1956418033;
                                          continue;
                                       case 788801994:
                                          switch (var16) {
                                             case -1612317906:
                                                var17 = var19 ^ 535633856;
                                                continue;
                                             case 189352461:
                                                var17 = var19 ^ 1990185651;
                                                continue;
                                             case 924292385:
                                             default:
                                                var17 = var19 ^ 995118209;
                                                continue;
                                          }
                                       case 1061292263:
                                          var17 = var19 ^ -1048704810;
                                          continue;
                                       case 1148561403:
                                          var16 ^= var17 ^ 1632049963;
                                          break label177;
                                       case 1246548507:
                                          var9++;
                                          var17 = var19 ^ 1913212070;
                                          continue;
                                       case 1266038135:
                                          var16 ^= var17 ^ 1891887346;
                                          var17 = var19 ^ -2087388976;
                                          continue;
                                       case 1576174002:
                                          var10 = var10 + var12 + 1;
                                          var17 = var19 ^ -1818851915;
                                          continue;
                                       case 1623782586:
                                          var16 ^= var17 ^ 1741017858;
                                          break label177;
                                       default:
                                          continue;
                                    }

                                    var17 = var19 ^ -300981681;
                                 }

                                 var17 = var19 ^ 1692053724;
                              }
                           }
                     }
                  }
               }
            case 1819075708:
               var17 = var19 ^ -1360553154;
         }
      }
   }

   public void onDeactivate() {
      int var1 = y & 1016217794 ^ C ^ -1839130507;
      this.f();
   }

   @EventHandler
   private void q(Post var1) {
      int var7 = 564351135;
      int var4 = y & 564351135 ^ C ^ -440053354;
      int var6 = 0;
      int var5 = (var4 | var7) ^ 1129901742;
      long var2 = System.currentTimeMillis();
      if (var2 - this.n
         < (
            -(-7501335369935324201L << 32 >>> 32 ^ (long)var5 & 4294967295L | (-7501335369935324201L >>> 32 ^ (long)var5 & 4294967295L) << 32)
               ^ (7501335369935325123L << 32 >>> 32 ^ (long)var5 & 4294967295L | (7501335369935325123L >>> 32 ^ (long)var5 & 4294967295L) << 32)
         )) {
         var6 = (var4 | var7) ^ 1200669216;
      } else {
         var6 = (var4 | var7) ^ 227766036;
      }

      while (true) {
         switch (var6) {
            case -1300973109:
               var5 ^= var6 ^ 1821149240;
               var6 = (var4 | var7) ^ -796407965;
               break;
            case -542065556:
               return;
            case -126413569:
               var5 ^= var6 ^ -1372540127;
               var6 = (var4 | var7) ^ 1616341683;
               break;
            case 1868566972:
               this.n = var2;
               this.b();
               return;
         }
      }
   }

   public void onActivate() {
      int var1 = y & -2054958786 ^ C ^ 1585645273;
      int var2 = (var1 | -2054958786) ^ -838882759;
      HwellAddon.sendJoinMessage(this.mc.field_1724);
      this.n = (4051116849763725011L << 32 >>> 32 ^ (long)var2 & 4294967295L | (4051116849763725011L >>> 32 ^ (long)var2 & 4294967295L) << 32)
            + (8538645086167471051L << 32 >>> 32 ^ (long)var2 & 4294967295L | (8538645086167471051L >>> 32 ^ (long)var2 & 4294967295L) << 32)
         ^ (494075168894633383L << 32 >>> 32 ^ (long)var2 & 4294967295L | (494075168894633383L >>> 32 ^ (long)var2 & 4294967295L) << 32);
      this.b();
   }

   private void r(class_269 var1) {
      int var8 = -621659912;
      int var5 = y & -621659912 ^ C ^ -1486456123;
      int var7 = 0;
      int var6 = (var5 | var8) ^ -1358411788;
      Iterator var2 = this.l.iterator();

      label40:
      while (true) {
         var7 = (var5 | var8) ^ 2053586010;

         while (true) {
            switch (var7) {
               case -2094282332:
                  var6 ^= var7 ^ 130286337;
                  var7 = (var5 | var8) ^ -849784797;
                  break;
               case -1517239904:
                  var6 ^= var7 ^ -516223802;
                  var7 = (var5 | var8) ^ -31173766;
                  break;
               case 313437657:
                  this.l.clear();
                  return;
               case 488552424:
                  var6 ^= var7 ^ -1716385313;
                  var7 = (var5 | var8) ^ -2124899456;
                  break;
               case 567520896:
                  if (var2.hasNext()) {
                     var7 = (var5 | var8) ^ -1024898542;
                  } else {
                     var7 = (var5 | var8) ^ 1557935198;
                  }
                  break;
               case 1588553338:
                  String var3 = (String)var2.next();

                  label29: {
                     try {
                        var6 ^= -587881853;
                        class_268 var4 = var1.method_1153(var3);
                        if (var4 != null) {
                           var1.method_1191(var4);
                        }
                     } catch (Exception var9) {
                        var6 = (var5 | var8) ^ 1583937153;
                        break label29;
                     }

                     var6 ^= -309174105;
                  }

                  var6 ^= -245321355;
                  continue label40;
            }
         }
      }
   }
}
