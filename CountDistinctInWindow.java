import java.util.*;

public class CountDistinctInWindow {

    public static void distinctInWindow(int[] arr, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // First window
        for (int i = 0; i < k; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        System.out.println("Distinct elements in Window 1 = " + map.size());

        // Slide the window
        for (int i = k; i < arr.length; i++) {

            // Element leaving the window
            int outgoing = arr[i - k];

            map.put(outgoing, map.get(outgoing) - 1);

            if (map.get(outgoing) == 0) {
                map.remove(outgoing);
            }

            // Element entering the window
            int incoming = arr[i];

            map.put(incoming, map.getOrDefault(incoming, 0) + 1);

            System.out.println("Distinct elements in Window " + (i - k + 2)
                    + " = " + map.size());
        }
    }

    public static void main(String[] args) {

        int[] arr = {2, 1, 2, 1, 3, 4, 3, 3, 2, 1};
        int k = 3;

        distinctInWindow(arr, k);
    }
}