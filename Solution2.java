import java.util.HashMap;

public class Solution2 {
    public static void Sol(String str,String k) {
        int count = k.length();
        char arr[] = str.toCharArray();
        char arr1[] = k.toCharArray();

        int minLength = Integer.MAX_VALUE;
        int length = 0;
        int j = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < arr1.length; i++) {
            map.put(arr1[i], map.getOrDefault(arr1[i], 0) + 1);
        }
        int start = 0;

        for (int i = 0; i < arr.length; i++) {
            if (map.containsKey(arr[i])) {
                if (map.get(arr[i]) > 0) {
                    count--;
                }
                map.put(arr[i], map.get(arr[i]) - 1);
            }

            while (count == 0) {
                length = i - j + 1;
                if (length < minLength) {
                    minLength = length;
                    start = j;
                }

                if (map.containsKey(arr[j])) {
                    map.put(arr[j], map.getOrDefault(arr[j], 0) + 1);
                    // count++;
                    if (map.get(arr[j]) > 0) {
                        count++;
                    }

                }
                j++;

                String ans = str.substring(start, i+1);
            System.out.println("ans is " + ans);
            }

           

            // ADOBECODEBANC
            // String ans = str.substring(start, i+1);
            // System.out.println("ans is " + ans);
        }

    }

    public static void main(String[] args) {
        String str = "ADOBECODEBANCAB";
        String k = "ABC";
        Sol(str,k);

    }
}
