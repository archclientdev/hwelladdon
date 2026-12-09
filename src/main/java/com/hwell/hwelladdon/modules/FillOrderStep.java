package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import java.lang.invoke.MethodHandles;

public enum FillOrderStep {
   SUBMIT_CLOSE_FINAL,
   VERIFY_CLICK,
   SUBMIT_CLICK,
   SENDING_CMD,
   FILLING,
   SUBMIT_CLOSE_1,
   LOOP_BACK,
   FINDING_TARGET,
   WAITING_GUI;

   public static final int a = StringDecrypt.c(MethodHandles.lookup().lookupClass(), c ^ -1818805061);
   private static final int[] b;
   // $VF: synthetic field
   private static final FillOrderStep[] $VALUES;
   private static final int c = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 1307506408);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      int var9 = -1682796119;
      int var8 = -901318766;
      int var7 = 0;
      int var6 = c ^ 370627423;
      var7 = var8 ^ 579525135;

      while (true) {
         switch (var7) {
            case -389272163:
               var7 = var8 ^ -1405370007;
               break;
            case 10231996:
               int var2 = (var6 | var7 ^ -891627730) ^ var7 ^ -1951864115 ^ a;
               var6 ^= 881527375;
               byte[] var0 = "´ÃuÑ:èô?éC\u009c§o\u001e\u0019EFP|«e¢&\u0093ï\u0004[õÿ\u008a±[Lf J³}P\u008e«\u0099$;~sÃ¤0Å¨\u0010Ä\u0003%ÝI\u008cÍ\u0088^y§6\u0084+\u001c\r|\u0082¦\nX.½eZO\u0005à\u009bPÄ\u0094eöp¨yøú9ôö®Éàó¯à\u0012ì:|\u0095Ï7¯²YbYOµõTQf\u0081\u0086\u00165\u0080þIü\u001eùv³XN\u0084P\u0016A\u008e\u000b¼ßªõ\u0094\u0096\u000bõPÅèeÛ7\ri\u0080Þ¡G¸tZ'ZI\u00adÃh%ø\u0092lG\u0097ÿyFß\n\rÝ»L\u001c\u00057'ôK)Õnþâ\u008c89*Ô\u0088\u0015ccZ!"
                  .getBytes("ISO-8859-1");
               var6 ^= -1309921586;
               int var1 = var0.length / 4;
               var7 = var8 ^ -1658216543;

               while (true) {
                  switch (var7) {
                     case -871858884:
                        byte var3 = 0;
                        var6 ^= -1406306262;
                        int var4 = 0;

                        label56:
                        while (true) {
                           var6 ^= 1242017599;
                           int var5 = (var0[var3] & ((var6 | var8) ^ -545849524)) << ((var6 | var8) ^ -545849429)
                              | (var0[var3 + 1] & ((var6 | var8) ^ -545849524)) << ((var6 | var8) ^ -545849437)
                              | (var0[var3 + 2] & ((var6 | var8) ^ -545849524)) << ((var6 | var8) ^ -545849413)
                              | var0[var3 + 3] & ((var6 | var8) ^ -545849524);
                           var7 = var8 ^ -807337057;

                           while (true) {
                              switch (var7) {
                                 case -1851649427:
                                    var6 ^= var7 ^ 984850950;
                                    var7 = var8 ^ -1345863066;
                                    break;
                                 case 94893069:
                                    var6 ^= var7 ^ -458101927;
                                    var7 = var8 ^ -449438565;
                                    break;
                                 case 248171820:
                                    var6 ^= var7 ^ 1295725771;
                                    var7 = var8 ^ var9;
                                    break;
                                 case 795929353:
                                    var5 ^= var2;
                                    b[var4] = var5;
                                    var7 = var8 ^ 1541727743;
                                    break;
                                 case 1374971451:
                                    SENDING_CMD = new FillOrderStep();
                                    WAITING_GUI = new FillOrderStep();
                                    FINDING_TARGET = new FillOrderStep();
                                    VERIFY_CLICK = new FillOrderStep();
                                    FILLING = new FillOrderStep();
                                    SUBMIT_CLOSE_1 = new FillOrderStep();
                                    SUBMIT_CLICK = new FillOrderStep();
                                    SUBMIT_CLOSE_FINAL = new FillOrderStep();
                                    LOOP_BACK = new FillOrderStep();
                                    return;
                                 case 1702966772:
                                    var3 += 4;
                                    if (++var4 < var1) {
                                       continue label56;
                                    }

                                    var7 = var8 ^ -997442882;
                              }
                           }
                        }
                     case -849945123:
                        var6 ^= var7 ^ -1525859400;
                        var7 = var8 ^ 105810606;
                        break;
                     case 1466918963:
                        var6 ^= var7 ^ 2108222613;
                        var7 = var8 ^ -1360282375;
                        break;
                     case 1689078635:
                        b = new int[var1];
                        var7 = var8 ^ 118499919;
                  }
               }
            case 1719482107:
               var6 ^= var7 ^ -1812392528;
               var7 = var8 ^ -891627730;
         }
      }
   }

   private FillOrderStep() {
      int var3 = a & -1995041586 ^ c ^ -371926075;
      super(var1, var2);
   }

   private static int j(int var0, int var1) {
      int var4 = 960937415;
      int var3 = c ^ -597206793;
      int var2 = b[var0 ^ (var3 | var4) ^ 2048128263] ^ var1 ^ var0;
      var2 += (var3 | var4) ^ 2035772768;
      var2 -= (var3 | var4) ^ 2035775875;
      var2 += (var3 | var4) ^ 2035785040;
      var2 -= (var3 | var4) ^ 2035787222;
      var2 += (var3 | var4) ^ 2035751818;
      var2 += (var3 | var4) ^ 2035767355;
      return var2 + ((var3 | var4) ^ 2035784985);
   }
}
