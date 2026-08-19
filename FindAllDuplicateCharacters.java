import java.util.HashMap;
import java.util.Map;

public class FindAllDuplicateCharacters {
     public static void DuplicateCharacters(String str) {
          char arr[] = str.toCharArray();
          HashMap<Character, Integer> map = new HashMap<>();
          for (int i = 0; i < arr.length; i++) {
               char ch = arr[i];
               map.put(ch, map.getOrDefault(ch, 0) + 1);
          }

          for (Map.Entry<Character, Integer> entry : map.entrySet()) {
               if (entry.getValue() > 1) {
                    System.out.println(entry.getKey() + "--->" + entry.getValue());
               } else {
                    continue;
               }
          }
     }

     public static void main(String[] args) {
          String str = "aaabbbbbbbcdeeff";
          DuplicateCharacters(str);
     }
}
