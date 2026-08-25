import java.util.HashMap;

class LongestSubstringKDistinct {

    public int longestSubstring(String str, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        char arr[] = str.toCharArray();

        int length = 0;
        int maxLength = 0;
        int j = 0;

        for (int i = 0; i < arr.length; i++) {

            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);

            while (map.size()==k) {

                char leftChar = arr[j];

                map.put(leftChar, map.get(leftChar) - 1);

                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }

                j++;
            }

            length = i - j + 1;
            maxLength = Math.max(length, maxLength);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        LongestSubstringKDistinct s = new LongestSubstringKDistinct();

        String str = "aabbbbbbb";
        int k = 2;

        int Final = s.longestSubstring(str, k);

        System.out.println("Longest substring length is " + Final);
    }
}