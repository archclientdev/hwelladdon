package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import java.lang.invoke.MethodHandles;

public enum DropMode {
   THROW_ALL,
   PICKUP_ALL;

   public static final int a = StringDecrypt.c(MethodHandles.lookup().lookupClass(), o.c ^ -1263659941);
   private static final int[] b;
   private static final int c = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 2093864336);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var2 = 1130101549;
      int var1 = 0;
      int var0 = c ^ -465459646;
      var1 = var2 ^ 761468662;

      while (true) {
         switch (var1) {
            case -1769763158:
               var0 ^= var1 ^ 1860118894;
            case 1617236202:
               var1 = var2 ^ -55757483;
               continue;
            case -1074344328:
               switch (var0) {
                  case -1829127353:
                  default:
                     var1 = var2 ^ -707234425;
                     continue;
                  case -1697942632:
                     var1 = var2 ^ 725039803;
                     continue;
                  case 259247702:
                     var1 = var2 ^ -1902038879;
                     continue;
               }
            case -839201908:
               var0 ^= var1 ^ 1573788751;
               break;
            case 512568235:
               var1 = var2 ^ 1024416173;
               continue;
            case 1751957910:
               var0 ^= var1 ^ -1719776228;
               break;
            case 1849224667:
               var1 = var2 ^ 591326151;
               continue;
            case 2119475840:
               byte var10000 = 0;
               byte var10001 = 0;
               var0 ^= 466375347;
               b = new int[(var0 | var2) ^ -941884640];
               var0 ^= 1751399713;
               byte[] var10002 = "Hß\u001bÇñ³\u0091ÀÐÑï\u001f\u008f'ïW¸pTLß\u0017¬\u0093\u0019«\u0082\n\u0001\u000f%ß\u008b«ò°\u009a\u0098\u0085-\u008b¸9<\u0090e>:®+Éºæu%Ö¦13\u0095"
                  .getBytes("ISO-8859-1");

               int var32;
               int var41;
               do {
                  var0 ^= 820424365;
                  var0 ^= -1745000070;
                  var41 = (var10002[var10001] & 255) << 24;
                  var0 ^= 1116143161;
                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= 7982000;
                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= -506719889;
                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= 418439427;
                  var41 |= var10005 | var10006 | var10007;
                  var0 ^= 1113347387;
                  var10005 = (var0 | var2) ^ -1146913308 ^ a;
                  var0 ^= -984519356;
                  b[var10000] = var41 ^ var10005;
                  var10000 += 1;
                  var32 = var10001 + 4;
                  var10001 += 4;
                  var41 = var10002.length;
                  var0 ^= -1680524723;
               } while (var32 < var41);

               var0 ^= 1007380454;
               THROW_ALL = new DropMode();
               PICKUP_ALL = new DropMode();
               return;
            default:
               continue;
         }

         var1 = var2 ^ 1574359174;
      }
   }

   private static int d(int var0, int var1) {
      int var4 = 19297507;
      int var3 = c ^ -1866577806;
      int var2 = b[var0 ^ (var3 | var4) ^ -84293127] ^ var1 ^ var0;
      var2 += (var3 | var4) ^ 2075014825;
      var2 ^= (var3 | var4) ^ 2075035347;
      var2 ^= (var3 | var4) ^ 2075058049;
      var2 -= (var3 | var4) ^ 2075057765;
      var2 ^= (var3 | var4) ^ 2075054983;
      var2 ^= (var3 | var4) ^ 2075053706;
      var2 ^= (var3 | var4) ^ 2075042611;
      var2 -= (var3 | var4) ^ 2075005562;
      var2 += (var3 | var4) ^ 2075055640;
      return var2 - ((var3 | var4) ^ 2075057504);
   }

   private DropMode() {
      int var3 = a & -634771512 ^ c ^ 965653556;
      super(var1, var2);
   }
}
