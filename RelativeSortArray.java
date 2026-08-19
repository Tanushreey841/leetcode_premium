import java.util.*;

public class RelativeSortArray {
     public static void SortArray(int arr1[], int arr2[]) {
          HashMap<Integer, Integer> map = new HashMap<>();
          for (int i = 0; i < arr1.length; i++) {
               map.put(arr1[i], map.getOrDefault(arr1[i], 0) + 1);
          }
          int j = 0;
          Arrays.sort(arr1);
          for (int i = 0; i < arr2.length; i++) {
               if (map.containsKey(arr2[i])) {
                    while (map.get(arr2[i]) != 0) {
                         arr1[j] = arr2[i];
                         map.put(arr2[i], map.get(arr2[i]) - 1);
                         j++;
                    }
                    map.remove(arr2[i]);
               }
               // System.out.println(map);
               ArrayList<Integer> list = new ArrayList<>(map.keySet());
               Collections.sort(list);
               // System.out.println(list);
               for (int key : list) {
                    while (map.get(key) > 0) {
                         arr1[j] = key;
                         map.put(key, map.get(key) - 1);
                    }
               }
          }
          System.out.println("array is " + Arrays.toString(arr1));
     }
     public static void main(String[] args) {
          int arr1[] = { 2, 3, 1, 3, 2, 4, 6, 7, 9, 2, 19, 17 };
          int arr2[] = { 2, 1, 4, 3, 9, 6, 19, 20 };
          SortArray(arr1, arr2);
     }
}
