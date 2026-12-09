package com.hwell.hwelladdon.modules;
import com.hwell.hwelladdon.modules.StringDecrypt;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.lang.invoke.MethodHandles;
import meteordevelopment.meteorclient.commands.Command;
import net.minecraft.class_2172;

public class ExampleModule extends Command {
   private static final int[] b;
   public static final int a = StringDecrypt.c(MethodHandles.lookup().lookupClass(), c ^ 1498250244);
   private static final int c = IntegrityCheck.b(MethodHandles.lookup().lookupClass(), 1755999726);

   private static int k(int var0, int var1) {
      int var4 = -609155694;
      int var3 = c ^ -969132676;
      int var2 = b[var0 ^ (var3 | var4) ^ 1665329436] ^ var1 ^ var0;
      var2 += (var3 | var4) ^ -541348791;
      var2 += (var3 | var4) ^ -541366270;
      var2 -= (var3 | var4) ^ -541384101;
      var2 ^= (var3 | var4) ^ -541360712;
      var2 += (var3 | var4) ^ -541370944;
      return var2 - ((var3 | var4) ^ -541339121);
   }

   static {
      int var2 = 122959319;
      int var1 = 0;
      int var0 = c ^ 1379958034;
      var1 = var2 ^ -1816907956;

      while (true) {
         switch (var1) {
            case -2125626600:
               switch (var0) {
                  case 1104464703:
                     var1 = var2 ^ -1433756705;
                     continue;
                  case 1432904426:
                     var1 = var2 ^ 1210718621;
                     continue;
                  case 1542938412:
                  default:
                     var1 = var2 ^ 1243230116;
                     continue;
               }
            case -1797252453:
               var1 = var2 ^ 1119090618;
               continue;
            case -1377915384:
               var0 ^= var1 ^ -559454324;
            case 1172816493:
               var1 = var2 ^ -2045135153;
               continue;
            case -1310141094:
               byte var10000 = 0;
               var0 ^= -1658030037;
               b = new int[(var0 | var2) ^ -679543328];
               var0 ^= 78613560;
               byte var10001 = 0;
               byte[] var10002 = "8¼Y\u008fÑc2Ôyb\bñ¬¥vÅ[]ñ<>k·íB»\u0098s&\u0090\u001c´ñzó;ûâ%/F\u0017¾}\u0018ò\u0083Ì#Ì¼«)* 8è Í\u008bÕz\u0000\u0006óVÚ\n\u008dò\u0082¿ß}-\u0085¥\u001bSÅ£\u001f3É<Ã|\u009cÉ\n\u0007óÎ\u0018k»9\u0018\u001c\u0099\u008cfpMÓ\u009eh!\u001b~´³rQ\u0088Ó\u0085Û\u001f\u00164I¿\u00ad"
                  .getBytes("ISO-8859-1");

               int var32;
               int var41;
               do {
                  var0 ^= -405482252;
                  var0 ^= -1822184781;
                  var41 = (var10002[var10001] & 255) << 24;
                  var0 ^= 1624500184;
                  int var10005 = (var10002[var10001 + 1] & 255) << 16;
                  var0 ^= -146010764;
                  int var10006 = (var10002[var10001 + 2] & 255) << 8;
                  var0 ^= -100104097;
                  int var10007 = var10002[var10001 + 3] & 255;
                  var0 ^= -1937860180;
                  var41 |= var10005 | var10006 | var10007;
                  var0 ^= -2049257114;
                  var10005 = (var0 | var2) ^ -1734813987 ^ a;
                  var0 ^= 1965902812;
                  b[var10000] = var41 ^ var10005;
                  var10000 += 1;
                  var32 = var10001 + 4;
                  var10001 += 4;
                  var41 = var10002.length;
                  var0 ^= 1705582498;
               } while (var32 < var41);

               var0 ^= 1367448631;
               return;
            case -1061319669:
               var1 = var2 ^ -1229135731;
               continue;
            case 1296964211:
               var0 ^= var1 ^ 1543492635;
               break;
            case 1333668938:
               var0 ^= var1 ^ -282883288;
               break;
            default:
               continue;
         }

         var1 = var2 ^ -940983844;
      }
   }

   public ExampleModule() {
      int var1 = a & -917184596 ^ c ^ -683689465;
      super("example", "Sends a message.", new String[0]);
   }

   public void build(LiteralArgumentBuilder<class_2172> var1) {
      int var2 = a & -229041796 ^ c ^ -798114699;
      var1.executes(
         var1x -> {
            int var4 = 995636985;
            int var2x = a & 995636985 ^ c ^ 1009778986;
            int var3 = (var2x | var4) ^ 570800362;
            this.info(
               "hi",
               new Object[-k((var3 | var4) ^ -2094841550, (var2x | var4) ^ (var3 | var4) ^ 409211027)
                  ^ k((var3 | var4) ^ -2094841547, (var2x | var4) ^ (var3 | var4) ^ 274890231)]
            );
            return k((var3 | var4) ^ -2094841548, (var2x | var4) ^ (var3 | var4) ^ -642959082)
                  + k((var3 | var4) ^ -2094841545, (var2x | var4) ^ (var3 | var4) ^ 1374059772)
               ^ k((var3 | var4) ^ -2094841546, (var2x | var4) ^ (var3 | var4) ^ -858396071);
         }
      );
      var1.then(
         literal("name")
            .then(
               argument("nameArgument", StringArgumentType.word())
                  .executes(
                     var1x -> {
                        int var6 = -1649773219;
                        int var4 = a & -1649773219 ^ c ^ 14133359;
                        int var5 = (var4 | var6) ^ 1109409623;
                        String var2x = StringArgumentType.getString(var1x, "nameArgument");
                        this.info(
                           "hi, " + var2x,
                           new Object[k((var5 | var6) ^ 1662192525, (var4 | var6) ^ (var5 | var6) ^ -752199099)
                              - k((var5 | var6) ^ 1662192524, (var4 | var6) ^ (var5 | var6) ^ -148159783)
                              - k((var5 | var6) ^ 1662192527, (var4 | var6) ^ (var5 | var6) ^ -1243137283)]
                        );
                        return -(-1);
                     }
                  )
            )
      );
   }
}
