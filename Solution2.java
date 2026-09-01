import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Solution2 {
    public static void Sol(String str, String k) {
        int count = k.length();
        char arr[] = str.toCharArray();
        char arr1[] = k.toCharArray();
        ArrayList<Integer> ans = new ArrayList<>();
        int index = 0;

        int minLength = Integer.MAX_VALUE;
        int length = 0;
        int j = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < arr1.length; i++) {
            map.put(arr1[i], map.getOrDefault(arr1[i], 0) + 1);
        }
        int start = 0;

        for (int i = 0; i < arr.length; i++) {

            // cbaebabacd

                if (map.containsKey(arr[i])) {
                    if (map.get(arr[i]) > 0) {

                        count--;
                    }
                    map.put(arr[i], map.getOrDefault(arr[i], 0) - 1);
                    // cbaebabacd

                }

                
            

            while ((i - j + 1) > k.length()) {
                System.out.println("inside while loop ");
                if (map.containsKey(arr[j])) {
                    System.out.println("count is " + count);
                    map.put(arr[j], map.getOrDefault(arr[j], 0) + 1);
                    if (map.get(arr[j]) > 0) {

                        count++;
                    }
                }
                j++;
            }

            // ---------------------------------------------------------------------

            
            if ((i-j+1)==k.length() && count == 0) {
                ans.add(j);
                index++;
            }

        }
        System.out.println(ans);
    }

    public static void main(String[] args) {
        String str = "cbaebabacdabc";
        String sub = "abc";
        Sol(str, sub);

    }
}
