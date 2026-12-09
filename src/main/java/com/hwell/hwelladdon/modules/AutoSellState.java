package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import java.lang.invoke.MethodHandles;

public enum AutoSellState {
   PICKUP_COLLECT,
   SELLING,
   SENDING_CMD,
   CLOSING,
   PICKUP_DROP,
   PICKUP_WAIT,
   WAITING_GUI;

   private static final int[] b;
   public static final int a = StringDecrypt.c(MethodHandles.lookup().lookupClass(), h.c ^ 2082859999);
   private static final int c = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), -1951478129);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var2 = 1492253733;
      int var1 = 0;
      int var0 = c ^ -929733734;
      var1 = var2 ^ 902810663;

      while (true) {
         switch (var1) {
            case -1170236170:
               var1 = var2 ^ 331844342;
               break;
            case -1163981522:
               byte var10000 = 0;
               byte var10001 = 0;
               byte[] var10002 = "Ë\u0094Óm©°\u0095>jÏ½\u0098\u0000Á^Ý\u0099:ñ\u0003\u008b³oã§,\u0088çù½âY\u0085Ã\u0098\u0088\u001eæ\u000e\u0011#×\u0014¬ÐÊ\u0096Û«\u0086\u009bâ»Ê:z\u00ad$®\u008e»w\u0001ê\u0096\u0090¸}\u0006\u0006n\fÛ\u0004Àöt\u0011goÄÂQù¬\u000eø\u0092\u0094\u0096@9³ö¨\u0010&*\rJ8N\u0080\u0011\u001eP²\u0000Ù;\u009d4@ÊFã\u0010\u0002º¤o÷\u0013tÿe<Ç3â\u0085âÎ\u0083\u0012\bSV\u001bÏä\u0087Üç*m\u008c\u009e\u00810Q-\nK¦ÇËÝ\u000e¶"
                  .getBytes("ISO-8859-1");

               int var30;
               int var39;
               do {
                  var0 ^= 1878694037;
                  var0 ^= -1938328870;
                  var39 = (var10002[var10001] & 255) << 24;
                  var0 ^= -1495973920;
                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= -573546223;
                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= -1147087284;
                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= -1938440883;
                  var39 |= var10005 | var10006 | var10007;
                  var0 ^= 2094837295;
                  var10005 = (var0 | var2) ^ 1717358066 ^ a;
                  var0 ^= 1714331155;
                  b[var10000] = var39 ^ var10005;
                  var10000 += 1;
                  var30 = var10001 + 4;
                  var10001 += 4;
                  var39 = var10002.length;
                  var0 ^= -1246761085;
               } while (var30 < var39);

               var0 ^= 1727154701;
               SENDING_CMD = new AutoSellState();
               WAITING_GUI = new AutoSellState();
               SELLING = new AutoSellState();
               PICKUP_COLLECT = new AutoSellState();
               PICKUP_WAIT = new AutoSellState();
               PICKUP_DROP = new AutoSellState();
               CLOSING = new AutoSellState();
               return;
            case -1068397232:
               var0 ^= var1 ^ 356523006;
               var1 = var2 ^ -496045813;
               break;
            case 607771968:
               b = new int[(var0 | var1 ^ 2093490533) ^ var1 ^ 1540104453];
               var1 = var2 ^ -1734315659;
               break;
            case 1261860563:
               var0 ^= var1 ^ -71323659;
               var1 = var2 ^ 2093490533;
               break;
            case 1809183449:
               var0 ^= var1 ^ -52999044;
               var1 = var2 ^ -489791277;
               break;
            case 1832792066:
               var1 = var2 ^ 858001148;
         }
      }
   }

   private AutoSellState() {
      int var3 = a & 1117080040 ^ c ^ 1916965214;
      super(var1, var2);
   }

   private static int h(int var0, int var1) {
      int var4 = 1220036398;
      int var3 = c ^ 281702884;
      int var2 = b[var0 ^ (var3 | var4) ^ -1284394604] ^ var1 ^ var0;
      var2 += (var3 | var4) ^ -927424673;
      var2 += (var3 | var4) ^ -927407624;
      var2 -= (var3 | var4) ^ -927430352;
      var2 -= (var3 | var4) ^ -927437203;
      var2 -= (var3 | var4) ^ -927432045;
      return var2 - ((var3 | var4) ^ -927401535);
   }
}
