import java.util.HashMap;

public class FindFirstUniqueCharacter {
     public static void UniqueCharacter(String str) {
          HashMap<Character, Integer> map = new HashMap<>();
          char arr[] = str.toCharArray();
          for (int i = 0; i < arr.length; i++) {
               map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
          }

          for (int i = 0; i < arr.length; i++) 
          {
               if(map.get(arr[i])==1)
               {
                    System.out.println("first unique character is "+arr[i]);
                    break;
               }
          }
     }

     public static void main(String[] args) {
          String str = "aaabbcde";
          UniqueCharacter(str);
     }
}
