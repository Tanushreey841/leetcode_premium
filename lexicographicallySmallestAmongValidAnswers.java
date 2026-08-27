import java.util.*;

public class lexicographicallySmallestAmongValidAnswers {
     public static void SmallestAmongValidAnswers(String str) {
          HashMap<Character, Integer> map = new HashMap<>();
          Deque<Character> q = new ArrayDeque<>();
          // first remove duplicate bcacb-> bac,cab,acb
          for (int i = 0; i < str.length(); i++) {
               char ch = str.charAt(i);
               map.put(ch, map.getOrDefault(ch, 0) + 1);
          }
          for (int i = 0; i < str.length(); i++) {
               char ch = str.charAt(i);
               map.put(ch, map.get(ch) - 1);
               if (q.contains(ch)) {
                    continue;
                }
               while (!q.isEmpty() && q.getLast() > ch && map.get(q.getLast()) > 0) {

                   
                         q.removeLast();
                    

               }
               q.addLast(ch);

          }
          System.out.println(q);

     }

     public static void main(String[] args) {
          String str = "bcacb";
          SmallestAmongValidAnswers(str);
     }
}
