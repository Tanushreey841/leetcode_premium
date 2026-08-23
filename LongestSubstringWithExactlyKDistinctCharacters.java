import java.util.HashMap;

public class LongestSubstringWithExactlyKDistinctCharacters {

    public static void longestSubstring(String str, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        char arr[] = str.toCharArray();

        int length = 0;
        int maxLength = 0;
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
            while (!map.isEmpty() && map.size() > k) {
                // bbaaaac

                map.put(arr[j], map.get(arr[j]) - 1);
                if (!map.isEmpty() && map.get(arr[j]) < 1) {
                    map.remove(arr[j]);
                }
                j++;

            }
            if(map.size()==k)
            {

                length = i - j + 1;
                maxLength = Math.max(maxLength, length);
            }

        }
        System.out.println("max length is " + maxLength);

    }

    public static void main(String[] args) {
        String str = "aaaabc";
        int k = 2;
        longestSubstring(str, k);
    }

}
