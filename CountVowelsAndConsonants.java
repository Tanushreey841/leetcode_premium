public class CountVowelsAndConsonants {
     public static void VowelsAndConsonants(String str)
     {
          String strr=str.toUpperCase();
          int vowel=0;
          int consonent=0;
          for(int i=0;i<str.length();i++)
          {
               char ch=strr.charAt(i);
               if(Character.isLetter(ch))
               {
               String vo="AEIOU";
            
               if(vo.contains(String.valueOf(ch)))
               {
                    vowel++;
               }
               else
               {
                    consonent++;
               }
               }
          }

          System.out.println("vowel is "+ vowel);
          System.out.println("consonent is "+ consonent);
     }

     public static void main(String[]args)
     {
     String str="AeIpQro";
     VowelsAndConsonants(str);
     }
}
