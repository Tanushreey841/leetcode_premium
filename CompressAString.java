import java.util.HashMap;
import java.util.Map;

public class CompressAString {
     public static void AString(String str) {
          // char arr1[] = new char [(str.length() - 1) * 2];
          HashMap<Character, Integer> map = new HashMap<>();
          for (int i = 0; i < str.length(); i++) {
               char ch = str.charAt(i);
               map.put(ch, map.getOrDefault(ch, 0) + 1);
          }
          int index=0;

          StringBuilder b=new StringBuilder();
          for(Map.Entry<Character,Integer>entry:map.entrySet())
          {
               b.append(entry.getKey()).append(entry.getValue());
          }
          System.out.println(b);

     }

     public static void main(String[] args) {
          String str = "aaabbbbbccddddddd";
          AString(str);
     }
}
