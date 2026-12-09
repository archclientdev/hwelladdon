package com.hwell.hwelladdon.modules;

import java.util.HashMap;
import java.util.Map;

public class StringDecrypt {
   private static Map a = new HashMap();
   private static Map b = new HashMap();
   public static Class c;

   private static long a(String var0) {
      long var1 = -3750763034362895579L;

      for (int var3 = 0; var3 < var0.length(); var3++) {
         var1 ^= (long)var0.charAt(var3);
         var1 *= 1099511628211L;
      }

      return var1;
   }

   private static void b() {
      Map var10000 = a;
      a.put(-7730535469262060090L, 1457050821);
      var10000.put(-7730536568773688301L, 506172673);
      var10000.put(-7730537668285316512L, -77769444);
      var10000.put(-7730529971703919035L, -742704875);
      var10000.put(-7730531071215547246L, 797889194);
      var10000.put(-7730532170727175457L, -376782624);
      var10000.put(-7730533270238803668L, -2102623724);
      var10000.put(-7730525573657406191L, -1408601099);
      var10000.put(-7730526673169034402L, 106010088);
      var10000.put(-7730527772680662613L, 1444460224);
      var10000.put(-7730528872192290824L, -1326806227);
      var10000.put(-7730521175610893347L, 1841797205);
      var10000.put(-7730522275122521558L, 377262543);
      var10000.put(-7730523374634149769L, -5488574);
      var10000.put(-7730524474145777980L, -1548908778);
      var10000.put(-7730516777564380503L, 772313224);
      var10000.put(-7730517877076008714L, 265338228);
      var10000.put(-7730518976587636925L, -928245920);
      var10000.put(-7730520076099265136L, 560934462);
      var10000.put(-7730512379517867659L, -1407142290);
      var10000.put(-7730513479029495870L, 1405747379);
      var10000.put(-7730514578541124081L, 788533084);
      var10000.put(-7730515678052752292L, -95792065);
      var10000.put(-7730507981471354815L, 929964498);
      var10000.put(-7730509080982983026L, 1558885533);
      var10000.put(-7730510180494611237L, -28144209);
      var10000.put(-7730570653634162842L, 445445263);
      var10000.put(-7730571753145791053L, 1533657800);
      var10000.put(-7730572852657419264L, -719793556);
      var10000.put(-7730565156076021787L, -400260081);
      var10000.put(-7730566255587649998L, -1171955321);
      var10000.put(-7730567355099278209L, 794916946);
   }

   public static int c(Object var0, int var1) {
      int var10000 = (Integer)a.get(a(((Class)var0).getName())) ^ var1;
      b.put(a(((Class)var0).getName()), var10000);
      return var10000;
   }

   public static int d(Object var0, int var1) {
      StackTraceElement[] var2 = new Throwable().getStackTrace();
      long var3;
      if (var2[2].getClassName().startsWith("java")) {
         var3 = a(var2[7].getClassName());
      } else {
         var3 = a(var2[2].getClassName());
      }

      int var4 = (Integer)a.get(a(((Class)var0).getName())) ^ var1 ^ (Integer)b.get(var3);
      b.put(a(((Class)var0).getName()), var4);
      return var4;
   }

   static {
      b();
   }
}
