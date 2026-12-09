package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import java.lang.invoke.MethodHandles;

public enum AutoBuyTarget {
   Obsidian,
   Exp,
   Totem,
   Crystal,
   EnderPearl;

   public static final int a = StringDecrypt.c(MethodHandles.lookup().lookupClass(), A.c ^ -1895863140);
   private static final int[] b;
   private static final int c = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), -1971002241);

   private static int h(int var0, int var1) {
      int var4 = 1590090774;
      int var3 = c ^ 48581226;
      int var2 = b[var0 ^ (var3 | var4) ^ -1333700233] ^ var1 ^ var0;
      var2 += (var3 | var4) ^ -16891970;
      var2 ^= (var3 | var4) ^ -16865416;
      var2 += (var3 | var4) ^ -16878526;
      var2 += (var3 | var4) ^ -16863729;
      var2 ^= (var3 | var4) ^ -16880788;
      var2 -= (var3 | var4) ^ -16858531;
      var2 += (var3 | var4) ^ -16894344;
      var2 -= (var3 | var4) ^ -16864492;
      var2 ^= (var3 | var4) ^ -16896037;
      return var2 + ((var3 | var4) ^ -16891360);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var2 = -1844712069;
      int var1 = 0;
      int var0 = c ^ 2062466247;
      var1 = var2 ^ 273094924;

      while (true) {
         switch (var1) {
            case -2108885897:
               var1 = var2 ^ 2115312901;
               break;
            case -333516674:
               var0 ^= var1 ^ 1626607672;
               var1 = var2 ^ 1840388957;
               break;
            case -4590042:
               byte var10000 = 0;
               byte var10001 = 0;
               var0 ^= 2014649121;
               b = new int[(var0 | var2) ^ -162529825];
               var0 ^= 962114188;
               byte[] var10002 = "ø7yAe\u0004êÜ\u0012\u0098\u0010ÇC²(©~¿ \u008ahóqõì\u008aîÎÒ+\u0085>öc\u0000\u0012p\u0012ª7ò]æ\u009e4\u0081\u0004\u00adËÙÍT\u0018z¢W\bJ\u0094VÍ¼I\u009eot\\ºËÿ7)ÂÄ\u0093$Øk^eT$ù¬´\u0003\u0007dÅ2\u0081\u008d±\u0014±TiÃÀ\u008bæ\f\u0099\t\u008a§(ì\u0000¦É¬\u0016\u0011\u0010\u009e\u0082æiPø\u0090}ÔÇ\nDâ"
                  .getBytes("ISO-8859-1");

               int var32;
               int var41;
               do {
                  var0 ^= -1162844471;
                  var0 ^= -1299364747;
                  var41 = (var10002[var10001] & 255) << 24;
                  var0 ^= -1142904714;
                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= -1492571830;
                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= -1715187844;
                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= 1356320350;
                  var41 |= var10005 | var10006 | var10007;
                  var0 ^= -203657219;
                  var10005 = (var0 | var2) ^ -94171997 ^ a;
                  var0 ^= 348349683;
                  b[var10000] = var41 ^ var10005;
                  var10000 += 1;
                  var32 = var10001 + 4;
                  var10001 += 4;
                  var41 = var10002.length;
                  var0 ^= 987244972;
               } while (var32 < var41);

               var0 ^= 1998930145;
               Totem = new AutoBuyTarget();
               Crystal = new AutoBuyTarget();
               Exp = new AutoBuyTarget();
               Obsidian = new AutoBuyTarget();
               EnderPearl = new AutoBuyTarget();
               return;
         }
      }
   }

   private AutoBuyTarget() {
      int var3 = a & 969184376 ^ c ^ 124778955;
      super(var1, var2);
   }
}
