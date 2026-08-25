import java.util.*;
public class LongestSubstringWithoutRepeatingCharacters {

     public static void SubstringWithoutRepeatingCharacters(String str)
     {
          HashSet<Character>set=new HashSet<>();

          char arr[]=str.toCharArray();
          
          int j=0;
          int length=0;
          int maxLength=0;
          // String str = "abbcabcdef";
          for(int i=0;i<arr.length;i++)
               {
                  while(set.contains(arr[i]))
                  {
                    j++;
                    set.remove(arr[j]);
                  }
                  set.add(arr[i]);
                  length=i-j+1;
                  maxLength=Math.max(maxLength, length);
                  System.out.println("i to j is "+ i+" "+j);
               }
               System.out.println("max length is "+maxLength);

     }

     public static void main(String[]args)
     {
          // String str="abcdefaabbcc";
          String str = "abbcabcdef";
          SubstringWithoutRepeatingCharacters(str);
     }
}
