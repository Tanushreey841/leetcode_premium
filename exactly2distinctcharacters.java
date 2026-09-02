import java.util.*;

public class exactly2distinctcharacters {
    public int atMostK(String str, int k) {

        char arr[] = str.toCharArray();
        HashSet<Character> set = new HashSet<>();
        HashMap<Character, Integer> map = new HashMap<>();
        int count = 0;
        int j = 0;

        for (int i = 0; i < arr.length; i++) {

            // pqpqs
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
            while (map.size() > k) {
                map.put(arr[j], map.get(arr[j]) - 1);
                if (map.get(arr[j]) == 0) {
                    map.remove(arr[j]);
                }
                j++;
            }
            count = count + (i - j + 1);

        }
        return count;

    }

    public int exactlyK(String str, int k) {
        return atMostK(str, k) - atMostK(str, k - 1);
    }

    public static void main(String[] args) {
        String s = "pqpqs";
        exactly2distinctcharacters e = new exactly2distinctcharacters();
        int k = 1;
        e.atMostK(s, k);

        int ans = e.exactlyK(s, k);
        System.out.println("exactly k is " + ans);

    }
}
