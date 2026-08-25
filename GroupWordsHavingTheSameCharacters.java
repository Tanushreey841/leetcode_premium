import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class GroupWordsHavingTheSameCharacters {
     public static void TheSameCharacters(String words[])
     {
          HashMap<String,ArrayList<String>>map=new HashMap<>();
          for (String word : words) {
          {
               int[] count = new int[26];
               char[] arr = word.toCharArray();
               for(int i=0;i<arr.length;i++)
               {
                    count[arr[i]-'a']++;
               }
               String key=Arrays.toString(count);
               map.putIfAbsent(key,new ArrayList<>());
               map.get(key).add(word);
               System.out.println(new ArrayList<>(map.values()));
          }
     }
     }
     public static void main(String[] args) {
         String arr[]={"eat", "tea", "tan", "ate", "nat", "bat"};
          TheSameCharacters(arr);
     }
}
