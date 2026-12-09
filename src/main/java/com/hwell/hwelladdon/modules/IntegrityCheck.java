package com.hwell.hwelladdon.modules;

import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class IntegrityCheck {
   static Map a = new HashMap();
   private String b;
   private int c;

   static {
      InputStream var0 = I.class.getResourceAsStream("/289084b5-8da0-44cd-aa0b-fa7a02887cff.bin");
      byte[] var1 = var0.readAllBytes();
      byte var2 = 0;

      do {
         byte[] var3 = Arrays.copyOfRange(var1, var2, var2 + 64);
         byte[] var4 = Arrays.copyOfRange(var1, var2 + 64, var2 + 68);
         String var5 = new String(var3).intern();
         a.put(var5, new IntegrityCheck(var5, (var4[0] & 255) << 24 | (var4[1] & 255) << 16 | (var4[2] & 255) << 8 | var4[3] & 255));
         var2 += 68;
      } while (var2 < var1.length);
   }

   IntegrityCheck(String var1, int var2) {
      this.b = var1;
      this.c = var2;
   }

   public static String a(byte[] var0) {
      byte[] var1 = MessageDigest.getInstance("SHA-256").digest(var0);
      StringBuilder var2 = new StringBuilder();
      int var3 = 0;

      do {
         var2.append(String.format("%02x", (byte)(var1[var3] & 255)));
      } while (++var3 < var1.length);

      return var2.toString();
   }

   public static int b(Class var0, int var1) {
      String var2 = var0.getName().replace('.', '/').concat(".class");
      ClassLoader var3 = var0.getClassLoader();
      InputStream var4;
      if (var3 != null) {
         var4 = var3.getResourceAsStream(var2);
      } else {
         var4 = ClassLoader.getSystemResourceAsStream(var2);
      }

      if (var4 == null) {
         return -1;
      } else {
         I var5 = (I)a.get(a(var4.readAllBytes()));
         return var5.c ^ var5.b.hashCode() ^ var1;
      }
   }
}
