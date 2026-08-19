import java.util.HashMap;
import java.util.Map;

public class CheckWhetherTwoStringsHaveTheSameCharacterFrequencies {
     public Boolean TwoStringsHaveTheSameCharacterFrequencies(String str1, String str2) {
          char arr1[] = str1.toCharArray();
          char arr2[] = str2.toCharArray();
          HashMap<Character, Integer> map1 = new HashMap<>();
          HashMap<Character, Integer> map2 = new HashMap<>();
          if (arr1.length != arr2.length) {
               // System.out.println("Two Strings Dont Have  Same Character Frequencies");
               return false;
          }
          for (int i = 0; i < arr1.length; i++) {
               char ch1 = arr1[i];
               map1.put(ch1, map1.getOrDefault(ch1, 0) + 1);

               char ch2 = arr2[i];
               map2.put(ch2, map2.getOrDefault(ch2, 0) + 1);

          }

         
          return map1.equals(map2);

     }

     public static void main(String[] args) {

          String str1 = "abbccddee";
          String str2 = "abbccddee";

          CheckWhetherTwoStringsHaveTheSameCharacterFrequencies c=new CheckWhetherTwoStringsHaveTheSameCharacterFrequencies();
          boolean ans=c.TwoStringsHaveTheSameCharacterFrequencies(str1, str2);

          if(ans==true)
          {
               System.out.println("Two Strings Have The Same Character Frequencies");
          }
          else
          {
               System.out.println("Two Strings Does Not Have The Same Character Frequencies"); 
          }
     }
}
