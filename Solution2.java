import java.util.HashMap;

public class Solution2 {
    public boolean solu(String str, String k) {
        int count = k.length();
        char arr[] = k.toCharArray();
        char arr1[] = str.toCharArray();
        int length = 0;
        int j = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        for (int i = 0; i < arr1.length; i++) {
            if (map.containsKey(arr1[i])) {
                if (map.get(arr1[i]) > 0) {
                    count--;
                }
                map.put(arr1[i], map.get(arr1[i]) + 1);

            }

            while (i - j + 1 > k.length()) {
                System.out.println("length is " + (i - j + 1));
                System.out.println("j is " + j);
                if (map.containsKey(arr1[j])) {
                    map.put(arr1[j], map.get(arr1[j]) + 1);
                    count++;
                    // AIDBAOOO
                }
                j++;
                System.out.println("j is " + j);

            }
           
            if (count == 0) {
                return true;
            }

        }

        return false;

    }

    public static void main(String[] args) {
        Solution2 s = new Solution2();
        String str = "EIDBAOOO";
        String k = "AB";
        boolean ans = s.solu(str, k);
        if (ans == true) {
            System.out.println("permutation is found");
        } else {
            System.out.println("permutation is not found");

        }
    }
}