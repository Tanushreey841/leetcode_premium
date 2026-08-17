// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
public class Findsecondlargestelement {
     public Findsecondlargestelement() {
     }
  
     public static void secondlargestelement(int[] var0) {
        int var1 = 0;
        int var2 = 0;
  
        for(int var3 = 0; var3 < var0.length; ++var3) {
           if (var0[var3] > var1) {
              var2 = var1;
              var1 = var0[var3];
           }
  
           if (var0[var3] < var1 && var0[var3] != var1 && var0[var3] > var2) {
              var2 = var0[var3];
           }
        }
  
        System.out.println("max is " + var1 + " smax is " + var2);
     }
  
     public static void main(String[] var0) {
        int[] var1 = new int[]{20, 10, 30};
        secondlargestelement(var1);
     }
  }
  