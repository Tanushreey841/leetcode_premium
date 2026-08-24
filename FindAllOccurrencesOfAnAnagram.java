import java.util.HashMap;

public class FindAllOccurrencesOfAnAnagram {

     public static void OccurrencesOfAnAnagram(String s, String p) {
          HashMap<Character, Integer> map = new HashMap<>();
          char arr[] = s.toCharArray();
          char arr1[] = p.toCharArray();
          // int length=p.length();
          for (int i = 0; i < arr1.length; i++) {
               map.put(arr1[i], map.getOrDefault(arr1[i], 0) + 1);
          }
          int k = p.length();
          int missing = p.length();
          int left = 0;
          int start = 0;
          for (int right = 0; right < arr.length; right++) {
               // c b a e b a a b c a b c a b c b a c d
               char ch = arr[right];
          
                    if (map.containsKey(ch)) {
                         if (map.get(ch) > 0) {
                              missing--;
                         }
                         map.put(ch, map.get(ch) - 1);
                    }

                    if (right - left + 1 > k) {

                    char leftChar = arr[left];
                    if (map.containsKey(leftChar)) {
                         map.put(leftChar, map.getOrDefault(leftChar, 0) + 1);
                         if (map.get(leftChar) > 0) {
                              missing++;
                         }
                    }
                    left++;
               
               }

               if(right - left + 1==k)
               {
                    if (missing == 0) {
                         String ans = s.substring(left, right+1);
                         System.out.println("ans is " + ans);
                    }
               }
               
          }
     }

     public static void main(String[] args) {
          String s = "cbaebaabcabcabcbacd";
          String p = "abc";
          OccurrencesOfAnAnagram(s, p);
     }
}
